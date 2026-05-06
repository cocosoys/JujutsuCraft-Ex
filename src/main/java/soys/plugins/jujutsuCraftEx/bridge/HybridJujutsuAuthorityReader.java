package soys.plugins.jujutsuCraftEx.bridge;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Optional;
import java.util.logging.Logger;
import org.bukkit.World;
import org.bukkit.entity.Player;
import soys.plugins.jujutsuCraftEx.model.JujutsuMapSnapshot;
import soys.plugins.jujutsuCraftEx.model.JujutsuPlayerSnapshot;
import soys.plugins.jujutsuCraftEx.model.SourceMode;

public final class HybridJujutsuAuthorityReader {
    private final Logger logger;
    private volatile Bindings bindings;
    private volatile boolean resolved;
    private volatile boolean degradedLogged;

    public HybridJujutsuAuthorityReader(Logger logger) {
        this.logger = logger;
    }

    public boolean isAvailable() {
        return resolveBindings().isPresent();
    }

    public Optional<JujutsuPlayerSnapshot> readPlayer(Player player, String authorityNodeId) {
        Optional<Bindings> bindings = resolveBindings();
        if (bindings.isEmpty()) {
            return Optional.empty();
        }

        try {
            long capturedAt = System.currentTimeMillis();
            Object handle = invokeNoArg(player, "getHandle");
            Object playerVariables = extractPlayerVariables(handle, bindings.get());
            if (playerVariables == null) {
                return Optional.empty();
            }

            return Optional.of(new JujutsuPlayerSnapshot(
                    player.getUniqueId(),
                    player.getName(),
                    authorityNodeId,
                    SourceMode.HYBRID_LIVE,
                    0L,
                    capturedAt,
                    0L,
                    JujutsuPlayerSnapshot.SCHEMA_VERSION,
                    readDoubleField(playerVariables, "PlayerCursePower"),
                    readDoubleField(playerVariables, "PlayerCursePowerMAX"),
                    readDoubleField(playerVariables, "PlayerCurseTechnique"),
                    readDoubleField(playerVariables, "PlayerCurseTechnique2"),
                    readDoubleField(playerVariables, "PlayerExperience"),
                    readDoubleField(playerVariables, "PlayerFame"),
                    readDoubleField(playerVariables, "PlayerLevel"),
                    readDoubleField(playerVariables, "PlayerProfession"),
                    readStringField(playerVariables, "PlayerSelectCurseTechniqueName"),
                    readStringField(playerVariables, "OverlayCost"),
                    readStringField(playerVariables, "OverlayCursePower")
            ));
        } catch (Exception exception) {
            logDegraded(exception);
            return Optional.empty();
        }
    }

    public Optional<JujutsuMapSnapshot> readGlobalMapSnapshot(World world, String authorityNodeId) {
        Optional<Bindings> bindings = resolveBindings();
        if (bindings.isEmpty()) {
            return Optional.empty();
        }

        try {
            long capturedAt = System.currentTimeMillis();
            Object handle = invokeNoArg(world, "getHandle");
            Object mapVariables = bindings.get().mapVariablesGetMethod.invoke(null, handle);
            if (mapVariables == null) {
                return Optional.empty();
            }

            return Optional.of(new JujutsuMapSnapshot(
                    JujutsuMapSnapshot.subjectIdFor(authorityNodeId),
                    authorityNodeId,
                    SourceMode.HYBRID_LIVE,
                    0L,
                    capturedAt,
                    0L,
                    JujutsuMapSnapshot.SCHEMA_VERSION,
                    readDoubleField(mapVariables, "DomainExpansionRadius"),
                    readBooleanField(mapVariables, "config_doVanillaMobSpawning")
            ));
        } catch (Exception exception) {
            logDegraded(exception);
            return Optional.empty();
        }
    }

    private Optional<Bindings> resolveBindings() {
        if (resolved) {
            return Optional.ofNullable(bindings);
        }
        synchronized (this) {
            if (resolved) {
                return Optional.ofNullable(bindings);
            }
            try {
                Class<?> outerClass = Class.forName("net.mcreator.jujutsucraft.network.JujutsucraftModVariables");
                Class<?> mapVariablesClass = Class.forName("net.mcreator.jujutsucraft.network.JujutsucraftModVariables$MapVariables");
                Class<?> playerVariablesClass = Class.forName("net.mcreator.jujutsucraft.network.JujutsucraftModVariables$PlayerVariables");
                Class<?> capabilityClass = Class.forName("net.minecraftforge.common.capabilities.Capability");
                Class<?> directionClass = Class.forName("net.minecraft.core.Direction");

                Field capabilityField = outerClass.getField("PLAYER_VARIABLES_CAPABILITY");
                Constructor<?> playerVariablesConstructor = playerVariablesClass.getDeclaredConstructor();
                playerVariablesConstructor.setAccessible(true);
                Method mapVariablesGetMethod = findMethod(mapVariablesClass, "get", 1);

                bindings = new Bindings(
                        capabilityField.get(null),
                        playerVariablesConstructor,
                        mapVariablesGetMethod
                );
            } catch (Exception exception) {
                logger.info("Hybrid JujutsuCraft bridge unavailable: " + exception.getMessage());
                bindings = null;
            }
            resolved = true;
            return Optional.ofNullable(bindings);
        }
    }

    private Object extractPlayerVariables(Object entityHandle, Bindings bindings) throws Exception {
        Method getCapability = findMethod(entityHandle.getClass(), "getCapability", 2);
        Object lazyOptional = getCapability.invoke(entityHandle, bindings.playerVariablesCapability, null);
        if (lazyOptional == null) {
            return null;
        }
        Method orElse = findMethod(lazyOptional.getClass(), "orElse", 1);
        return orElse.invoke(lazyOptional, bindings.playerVariablesConstructor.newInstance());
    }

    private void logDegraded(Exception exception) {
        if (!degradedLogged) {
            logger.warning("JujutsuCraft hybrid bridge degraded: " + exception.getMessage());
            degradedLogged = true;
        }
    }

    private static Object invokeNoArg(Object target, String methodName) throws Exception {
        return target.getClass().getMethod(methodName).invoke(target);
    }

    private static Method findMethod(Class<?> type, String methodName, int parameterCount) throws NoSuchMethodException {
        Class<?> current = type;
        while (current != null) {
            for (Method method : current.getDeclaredMethods()) {
                if (method.getName().equals(methodName) && method.getParameterCount() == parameterCount) {
                    method.setAccessible(true);
                    return method;
                }
            }
            current = current.getSuperclass();
        }
        throw new NoSuchMethodException(type.getName() + "#" + methodName + "/" + parameterCount);
    }

    private static double readDoubleField(Object target, String fieldName) throws Exception {
        Field field = target.getClass().getField(fieldName);
        return field.getDouble(target);
    }

    private static boolean readBooleanField(Object target, String fieldName) throws Exception {
        Field field = target.getClass().getField(fieldName);
        return field.getBoolean(target);
    }

    private static String readStringField(Object target, String fieldName) throws Exception {
        Field field = target.getClass().getField(fieldName);
        Object value = field.get(target);
        return value == null ? "" : String.valueOf(value);
    }

    private record Bindings(
            Object playerVariablesCapability,
            Constructor<?> playerVariablesConstructor,
            Method mapVariablesGetMethod
    ) {}
}
