/*    */ package net.mcreator.jujutsucraft.init;
/*    */ 
/*    */ import net.minecraft.core.particles.ParticleType;
/*    */ import net.minecraft.core.particles.SimpleParticleType;
/*    */ import net.minecraftforge.registries.DeferredRegister;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ import net.minecraftforge.registries.RegistryObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JujutsucraftModParticleTypes
/*    */ {
/* 17 */   public static final DeferredRegister<ParticleType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, "jujutsucraft");
/* 18 */   public static final RegistryObject<SimpleParticleType> PARTICLE_CURSE_POWER_BLUE = REGISTRY.register("particle_curse_power_blue", () -> new SimpleParticleType(true));
/* 19 */   public static final RegistryObject<SimpleParticleType> PARTICLE_CURSE_POWER_ORANGE = REGISTRY.register("particle_curse_power_orange", () -> new SimpleParticleType(true));
/* 20 */   public static final RegistryObject<SimpleParticleType> PARTICLE_CURSE_POWER_RED = REGISTRY.register("particle_curse_power_red", () -> new SimpleParticleType(true));
/* 21 */   public static final RegistryObject<SimpleParticleType> PARTICLE_BLOOD_RED = REGISTRY.register("particle_blood_red", () -> new SimpleParticleType(false));
/* 22 */   public static final RegistryObject<SimpleParticleType> PARTICLE_BLOOD_PURPLE = REGISTRY.register("particle_blood_purple", () -> new SimpleParticleType(false));
/* 23 */   public static final RegistryObject<SimpleParticleType> PARTICLE_SHOCK_HIT = REGISTRY.register("particle_shock_hit", () -> new SimpleParticleType(true));
/* 24 */   public static final RegistryObject<SimpleParticleType> PARTICLE_WATER = REGISTRY.register("particle_water", () -> new SimpleParticleType(true));
/* 25 */   public static final RegistryObject<SimpleParticleType> PARTICLE_BLACK_FLASH_1 = REGISTRY.register("particle_black_flash_1", () -> new SimpleParticleType(true));
/* 26 */   public static final RegistryObject<SimpleParticleType> PARTICLE_FIRE_SPARK = REGISTRY.register("particle_fire_spark", () -> new SimpleParticleType(false));
/* 27 */   public static final RegistryObject<SimpleParticleType> PARTICLE_FANGS = REGISTRY.register("particle_fangs", () -> new SimpleParticleType(true));
/* 28 */   public static final RegistryObject<SimpleParticleType> PARTICLE_CLAWS = REGISTRY.register("particle_claws", () -> new SimpleParticleType(true));
/* 29 */   public static final RegistryObject<SimpleParticleType> PARTICLE_THUNDER_BLUE = REGISTRY.register("particle_thunder_blue", () -> new SimpleParticleType(true));
/* 30 */   public static final RegistryObject<SimpleParticleType> PARTICLE_BROKEN_GLASS = REGISTRY.register("particle_broken_glass", () -> new SimpleParticleType(false));
/* 31 */   public static final RegistryObject<SimpleParticleType> PARTICLE_WATER_2 = REGISTRY.register("particle_water_2", () -> new SimpleParticleType(true));
/* 32 */   public static final RegistryObject<SimpleParticleType> PARTICLE_NANAMI_1 = REGISTRY.register("particle_nanami_1", () -> new SimpleParticleType(true));
/* 33 */   public static final RegistryObject<SimpleParticleType> PARTICLE_NANAMI_2 = REGISTRY.register("particle_nanami_2", () -> new SimpleParticleType(true));
/* 34 */   public static final RegistryObject<SimpleParticleType> PARTICLE_BROKEN_GLASS_SMALL = REGISTRY.register("particle_broken_glass_small", () -> new SimpleParticleType(false));
/* 35 */   public static final RegistryObject<SimpleParticleType> PARTICLE_WI_FI = REGISTRY.register("particle_wi_fi", () -> new SimpleParticleType(true));
/* 36 */   public static final RegistryObject<SimpleParticleType> PARTICLE_MAGMA = REGISTRY.register("particle_magma", () -> new SimpleParticleType(true));
/* 37 */   public static final RegistryObject<SimpleParticleType> PARTICLE_FLOWER = REGISTRY.register("particle_flower", () -> new SimpleParticleType(true));
/* 38 */   public static final RegistryObject<SimpleParticleType> PARTICLE_FLAME = REGISTRY.register("particle_flame", () -> new SimpleParticleType(true));
/* 39 */   public static final RegistryObject<SimpleParticleType> PARTICLE_BIG_SMOKE = REGISTRY.register("particle_big_smoke", () -> new SimpleParticleType(true));
/* 40 */   public static final RegistryObject<SimpleParticleType> PARTICLE_COCKROACH = REGISTRY.register("particle_cockroach", () -> new SimpleParticleType(true));
/* 41 */   public static final RegistryObject<SimpleParticleType> PARTICLE_ICE = REGISTRY.register("particle_ice", () -> new SimpleParticleType(true));
/* 42 */   public static final RegistryObject<SimpleParticleType> PARTICLE_HOLLOW_WICKER_BASKET = REGISTRY.register("particle_hollow_wicker_basket", () -> new SimpleParticleType(false));
/* 43 */   public static final RegistryObject<SimpleParticleType> PARTICLE_BLOOD_2 = REGISTRY.register("particle_blood_2", () -> new SimpleParticleType(true));
/* 44 */   public static final RegistryObject<SimpleParticleType> PARTICLE_SLASH = REGISTRY.register("particle_slash", () -> new SimpleParticleType(false));
/* 45 */   public static final RegistryObject<SimpleParticleType> PARTICLE_UNLIMITED_VOID = REGISTRY.register("particle_unlimited_void", () -> new SimpleParticleType(true));
/* 46 */   public static final RegistryObject<SimpleParticleType> PARTICLE_UNLIMITED_VOID_HOLE = REGISTRY.register("particle_unlimited_void_hole", () -> new SimpleParticleType(true));
/* 47 */   public static final RegistryObject<SimpleParticleType> PARTICLE_CURSE_POWER_GREEN = REGISTRY.register("particle_curse_power_green", () -> new SimpleParticleType(false));
/* 48 */   public static final RegistryObject<SimpleParticleType> PARTICLE_THUNDER_BLUE_MINI = REGISTRY.register("particle_thunder_blue_mini", () -> new SimpleParticleType(true));
/* 49 */   public static final RegistryObject<SimpleParticleType> PARTICLE_LIQUID_METAL = REGISTRY.register("particle_liquid_metal", () -> new SimpleParticleType(false));
/* 50 */   public static final RegistryObject<SimpleParticleType> PARTICLE_WATER_NO_GRAVITY = REGISTRY.register("particle_water_no_gravity", () -> new SimpleParticleType(true));
/* 51 */   public static final RegistryObject<SimpleParticleType> PARTICLE_GRAVITY = REGISTRY.register("particle_gravity", () -> new SimpleParticleType(true));
/* 52 */   public static final RegistryObject<SimpleParticleType> PARTICLE_DISMANTLE_ITADORI = REGISTRY.register("particle_dismantle_itadori", () -> new SimpleParticleType(false));
/* 53 */   public static final RegistryObject<SimpleParticleType> PARTICLE_CURSE_POWER_PURPLE = REGISTRY.register("particle_curse_power_purple", () -> new SimpleParticleType(true));
/* 54 */   public static final RegistryObject<SimpleParticleType> PARTICLE_RED = REGISTRY.register("particle_red", () -> new SimpleParticleType(true));
/* 55 */   public static final RegistryObject<SimpleParticleType> PARTICLE_BLUE = REGISTRY.register("particle_blue", () -> new SimpleParticleType(true));
/* 56 */   public static final RegistryObject<SimpleParticleType> PARTICLE_FLAME_PURPLE = REGISTRY.register("particle_flame_purple", () -> new SimpleParticleType(true));
/* 57 */   public static final RegistryObject<SimpleParticleType> PARTICLE_SLASH_LARGE = REGISTRY.register("particle_slash_large", () -> new SimpleParticleType(false));
/* 58 */   public static final RegistryObject<SimpleParticleType> PARTICLE_CURSE_POWER_WHITE = REGISTRY.register("particle_curse_power_white", () -> new SimpleParticleType(true));
/* 59 */   public static final RegistryObject<SimpleParticleType> PARTICLE_THUNDER_PURPLE = REGISTRY.register("particle_thunder_purple", () -> new SimpleParticleType(true));
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModParticleTypes.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */