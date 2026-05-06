package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class OCoolTimeCombatProcedure {
  public static String execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 7
    //   4: ldc ''
    //   6: areturn
    //   7: ldc ''
    //   9: astore_1
    //   10: dconst_0
    //   11: dstore_2
    //   12: aload_0
    //   13: instanceof net/minecraft/world/entity/LivingEntity
    //   16: ifeq -> 62
    //   19: aload_0
    //   20: checkcast net/minecraft/world/entity/LivingEntity
    //   23: astore #4
    //   25: aload #4
    //   27: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   30: invokevirtual get : ()Ljava/lang/Object;
    //   33: checkcast net/minecraft/world/effect/MobEffect
    //   36: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   39: ifeq -> 62
    //   42: aload #4
    //   44: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   47: invokevirtual get : ()Ljava/lang/Object;
    //   50: checkcast net/minecraft/world/effect/MobEffect
    //   53: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   56: invokevirtual m_19557_ : ()I
    //   59: goto -> 63
    //   62: iconst_0
    //   63: i2d
    //   64: ldc2_w 0.1
    //   67: dmul
    //   68: invokestatic ceil : (D)D
    //   71: dstore_2
    //   72: dload_2
    //   73: dconst_0
    //   74: dcmpl
    //   75: ifle -> 90
    //   78: dload_2
    //   79: invokestatic round : (D)J
    //   82: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   87: goto -> 92
    //   90: ldc ''
    //   92: astore_1
    //   93: aload_1
    //   94: areturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #10	-> 0
    //   #11	-> 4
    //   #12	-> 7
    //   #13	-> 10
    //   #14	-> 12
    //   #15	-> 72
    //   #16	-> 93
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   25	37	4	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   0	95	0	entity	Lnet/minecraft/world/entity/Entity;
    //   10	85	1	STR1	Ljava/lang/String;
    //   12	83	2	NUM1	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\OCoolTimeCombatProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */