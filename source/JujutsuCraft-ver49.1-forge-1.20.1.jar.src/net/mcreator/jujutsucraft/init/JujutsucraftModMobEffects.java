/*     */ package net.mcreator.jujutsucraft.init;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.potion.AttackingMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.BrainDamageMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.CancelCursedTechniqueMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.ColorMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.ComedianMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.ConvergenceMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.CooldownTimeBackStepMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.CooldownTimeCombatMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.CooldownTimeGuardMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.CooldownTimeMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.CooldownTimeSimpleDomainMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.CursedPoisonMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.CursedTechniqueMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.DamageEffectMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.DeathPaintingBloodMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.DeepConcentrationMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.DomainAmplificationMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.DomainExpansionMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.DoubleJumpEffectMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.EffectInfinityMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.EffectKirinMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.EffectReikiMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.FallingBlossomEmotionMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.FatigueMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.FlyEffectMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.GuardMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.HighSpeedMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.IgnoreGuardMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.InsectArmorTechniqueMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.InstantSpiritBodyofDistortedKillingEffectMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.JackpotMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.MythicalBeastAmberEffectMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.NeutralizationMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.PhysicalGiftedEffectMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.PrayerSongMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.ProjectionSorceryMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.ReverseCursedTechniqueMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.ScaleChangeMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.SimpleDomainMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.SixEyesMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.SpecialMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.StarRageMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.StunMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.SukunaEffectMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.UnstableMobEffect;
/*     */ import net.mcreator.jujutsucraft.potion.ZoneMobEffect;
/*     */ import net.minecraft.world.effect.MobEffect;
/*     */ import net.minecraftforge.registries.DeferredRegister;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ import net.minecraftforge.registries.RegistryObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JujutsucraftModMobEffects
/*     */ {
/*  62 */   public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, "jujutsucraft");
/*  63 */   public static final RegistryObject<MobEffect> CURSED_TECHNIQUE = REGISTRY.register("cursed_technique", () -> new CursedTechniqueMobEffect());
/*  64 */   public static final RegistryObject<MobEffect> INFINITY_EFFECT = REGISTRY.register("infinity_effect", () -> new EffectInfinityMobEffect());
/*  65 */   public static final RegistryObject<MobEffect> DOMAIN_EXPANSION = REGISTRY.register("domain_expansion", () -> new DomainExpansionMobEffect());
/*  66 */   public static final RegistryObject<MobEffect> NEUTRALIZATION = REGISTRY.register("neutralization", () -> new NeutralizationMobEffect());
/*  67 */   public static final RegistryObject<MobEffect> COOLDOWN_TIME = REGISTRY.register("cooldown_time", () -> new CooldownTimeMobEffect());
/*  68 */   public static final RegistryObject<MobEffect> ZONE = REGISTRY.register("zone", () -> new ZoneMobEffect());
/*  69 */   public static final RegistryObject<MobEffect> SIMPLE_DOMAIN = REGISTRY.register("simple_domain", () -> new SimpleDomainMobEffect());
/*  70 */   public static final RegistryObject<MobEffect> PHYSICAL_GIFTED_EFFECT = REGISTRY.register("physical_gifted_effect", () -> new PhysicalGiftedEffectMobEffect());
/*  71 */   public static final RegistryObject<MobEffect> CANCEL_CURSED_TECHNIQUE = REGISTRY.register("cancel_cursed_technique", () -> new CancelCursedTechniqueMobEffect());
/*  72 */   public static final RegistryObject<MobEffect> SIX_EYES = REGISTRY.register("six_eyes", () -> new SixEyesMobEffect());
/*  73 */   public static final RegistryObject<MobEffect> GUARD = REGISTRY.register("guard", () -> new GuardMobEffect());
/*  74 */   public static final RegistryObject<MobEffect> SPECIAL = REGISTRY.register("special", () -> new SpecialMobEffect());
/*  75 */   public static final RegistryObject<MobEffect> PROJECTION_SORCERY = REGISTRY.register("projection_sorcery", () -> new ProjectionSorceryMobEffect());
/*  76 */   public static final RegistryObject<MobEffect> CONVERGENCE = REGISTRY.register("convergence", () -> new ConvergenceMobEffect());
/*  77 */   public static final RegistryObject<MobEffect> STAR_RAGE = REGISTRY.register("star_rage", () -> new StarRageMobEffect());
/*  78 */   public static final RegistryObject<MobEffect> DEATH_PAINTING_BLOOD = REGISTRY.register("death_painting_blood", () -> new DeathPaintingBloodMobEffect());
/*  79 */   public static final RegistryObject<MobEffect> REVERSE_CURSED_TECHNIQUE = REGISTRY.register("reverse_cursed_technique", () -> new ReverseCursedTechniqueMobEffect());
/*  80 */   public static final RegistryObject<MobEffect> DOMAIN_AMPLIFICATION = REGISTRY.register("domain_amplification", () -> new DomainAmplificationMobEffect());
/*  81 */   public static final RegistryObject<MobEffect> UNSTABLE = REGISTRY.register("unstable", () -> new UnstableMobEffect());
/*  82 */   public static final RegistryObject<MobEffect> COOLDOWN_TIME_BACK_STEP = REGISTRY.register("cooldown_time_back_step", () -> new CooldownTimeBackStepMobEffect());
/*  83 */   public static final RegistryObject<MobEffect> COOLDOWN_TIME_SIMPLE_DOMAIN = REGISTRY.register("cooldown_time_simple_domain", () -> new CooldownTimeSimpleDomainMobEffect());
/*  84 */   public static final RegistryObject<MobEffect> COMEDIAN = REGISTRY.register("comedian", () -> new ComedianMobEffect());
/*  85 */   public static final RegistryObject<MobEffect> SCALE_CHANGE = REGISTRY.register("scale_change", () -> new ScaleChangeMobEffect());
/*  86 */   public static final RegistryObject<MobEffect> SUKUNA_EFFECT = REGISTRY.register("sukuna_effect", () -> new SukunaEffectMobEffect());
/*  87 */   public static final RegistryObject<MobEffect> MYTHICAL_BEAST_AMBER_EFFECT = REGISTRY.register("mythical_beast_amber_effect", () -> new MythicalBeastAmberEffectMobEffect());
/*  88 */   public static final RegistryObject<MobEffect> INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_EFFECT = REGISTRY.register("instant_spirit_bodyof_distorted_killing_effect", () -> new InstantSpiritBodyofDistortedKillingEffectMobEffect());
/*  89 */   public static final RegistryObject<MobEffect> FALLING_BLOSSOM_EMOTION = REGISTRY.register("falling_blossom_emotion", () -> new FallingBlossomEmotionMobEffect());
/*  90 */   public static final RegistryObject<MobEffect> COOLDOWN_TIME_COMBAT = REGISTRY.register("cooldown_time_combat", () -> new CooldownTimeCombatMobEffect());
/*  91 */   public static final RegistryObject<MobEffect> FLY_EFFECT = REGISTRY.register("fly_effect", () -> new FlyEffectMobEffect());
/*  92 */   public static final RegistryObject<MobEffect> DOUBLE_JUMP_EFFECT = REGISTRY.register("double_jump_effect", () -> new DoubleJumpEffectMobEffect());
/*  93 */   public static final RegistryObject<MobEffect> JACKPOT = REGISTRY.register("jackpot", () -> new JackpotMobEffect());
/*  94 */   public static final RegistryObject<MobEffect> PRAYER_SONG = REGISTRY.register("prayer_song", () -> new PrayerSongMobEffect());
/*  95 */   public static final RegistryObject<MobEffect> INSECT_ARMOR_TECHNIQUE = REGISTRY.register("insect_armor_technique", () -> new InsectArmorTechniqueMobEffect());
/*  96 */   public static final RegistryObject<MobEffect> CURSED_POISON = REGISTRY.register("cursed_poison", () -> new CursedPoisonMobEffect());
/*  97 */   public static final RegistryObject<MobEffect> FATIGUE = REGISTRY.register("fatigue", () -> new FatigueMobEffect());
/*  98 */   public static final RegistryObject<MobEffect> BRAIN_DAMAGE = REGISTRY.register("brain_damage", () -> new BrainDamageMobEffect());
/*  99 */   public static final RegistryObject<MobEffect> DAMAGE_EFFECT = REGISTRY.register("damage_effect", () -> new DamageEffectMobEffect());
/* 100 */   public static final RegistryObject<MobEffect> EFFECT_KIRIN = REGISTRY.register("effect_kirin", () -> new EffectKirinMobEffect());
/* 101 */   public static final RegistryObject<MobEffect> EFFECT_REIKI = REGISTRY.register("effect_reiki", () -> new EffectReikiMobEffect());
/* 102 */   public static final RegistryObject<MobEffect> HIGH_SPEED = REGISTRY.register("high_speed", () -> new HighSpeedMobEffect());
/* 103 */   public static final RegistryObject<MobEffect> IGNORE_GUARD = REGISTRY.register("ignore_guard", () -> new IgnoreGuardMobEffect());
/* 104 */   public static final RegistryObject<MobEffect> DEEP_CONCENTRATION = REGISTRY.register("deep_concentration", () -> new DeepConcentrationMobEffect());
/* 105 */   public static final RegistryObject<MobEffect> COOLDOWN_TIME_GUARD = REGISTRY.register("cooldown_time_guard", () -> new CooldownTimeGuardMobEffect());
/* 106 */   public static final RegistryObject<MobEffect> STUN = REGISTRY.register("stun", () -> new StunMobEffect());
/* 107 */   public static final RegistryObject<MobEffect> ATTACKING = REGISTRY.register("attacking", () -> new AttackingMobEffect());
/* 108 */   public static final RegistryObject<MobEffect> COLOR = REGISTRY.register("color", () -> new ColorMobEffect());
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModMobEffects.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */