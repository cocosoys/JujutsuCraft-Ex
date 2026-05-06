package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class FallingBlossomEmotionOnEffectActiveTickProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: aload_1
    //   6: instanceof net/minecraft/world/entity/player/Player
    //   9: ifeq -> 66
    //   12: aload_1
    //   13: getfield f_19797_ : I
    //   16: bipush #10
    //   18: irem
    //   19: ifne -> 66
    //   22: aload_1
    //   23: instanceof net/minecraft/world/entity/LivingEntity
    //   26: ifeq -> 50
    //   29: aload_1
    //   30: checkcast net/minecraft/world/entity/LivingEntity
    //   33: astore_2
    //   34: aload_2
    //   35: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIX_EYES : Lnet/minecraftforge/registries/RegistryObject;
    //   38: invokevirtual get : ()Ljava/lang/Object;
    //   41: checkcast net/minecraft/world/effect/MobEffect
    //   44: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   47: ifne -> 66
    //   50: aload_1
    //   51: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   54: aconst_null
    //   55: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   58: <illegal opcode> accept : ()Lnet/minecraftforge/common/util/NonNullConsumer;
    //   63: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   66: aload_1
    //   67: instanceof net/minecraft/world/entity/LivingEntity
    //   70: ifeq -> 107
    //   73: aload_1
    //   74: checkcast net/minecraft/world/entity/LivingEntity
    //   77: astore_2
    //   78: aload_2
    //   79: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   82: invokevirtual m_5776_ : ()Z
    //   85: ifne -> 107
    //   88: aload_2
    //   89: new net/minecraft/world/effect/MobEffectInstance
    //   92: dup
    //   93: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   96: iconst_3
    //   97: iconst_3
    //   98: iconst_0
    //   99: iconst_0
    //   100: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   103: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   106: pop
    //   107: aload_1
    //   108: instanceof net/minecraft/world/entity/LivingEntity
    //   111: ifeq -> 154
    //   114: aload_1
    //   115: checkcast net/minecraft/world/entity/LivingEntity
    //   118: astore_2
    //   119: aload_2
    //   120: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   123: invokevirtual m_5776_ : ()Z
    //   126: ifne -> 154
    //   129: aload_2
    //   130: new net/minecraft/world/effect/MobEffectInstance
    //   133: dup
    //   134: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   137: invokevirtual get : ()Ljava/lang/Object;
    //   140: checkcast net/minecraft/world/effect/MobEffect
    //   143: iconst_3
    //   144: iconst_0
    //   145: iconst_0
    //   146: iconst_0
    //   147: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   150: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   153: pop
    //   154: aload_1
    //   155: instanceof net/minecraft/world/entity/LivingEntity
    //   158: ifeq -> 201
    //   161: aload_1
    //   162: checkcast net/minecraft/world/entity/LivingEntity
    //   165: astore_2
    //   166: aload_2
    //   167: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   170: invokevirtual m_5776_ : ()Z
    //   173: ifne -> 201
    //   176: aload_2
    //   177: new net/minecraft/world/effect/MobEffectInstance
    //   180: dup
    //   181: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   184: invokevirtual get : ()Ljava/lang/Object;
    //   187: checkcast net/minecraft/world/effect/MobEffect
    //   190: iconst_3
    //   191: iconst_0
    //   192: iconst_0
    //   193: iconst_0
    //   194: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   197: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   200: pop
    //   201: aload_0
    //   202: instanceof net/minecraft/server/level/ServerLevel
    //   205: ifeq -> 286
    //   208: aload_0
    //   209: checkcast net/minecraft/server/level/ServerLevel
    //   212: astore_2
    //   213: aload_2
    //   214: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   217: invokevirtual get : ()Ljava/lang/Object;
    //   220: checkcast net/minecraft/core/particles/SimpleParticleType
    //   223: aload_1
    //   224: invokevirtual m_20185_ : ()D
    //   227: aload_1
    //   228: invokevirtual m_20186_ : ()D
    //   231: aload_1
    //   232: invokevirtual m_20206_ : ()F
    //   235: f2d
    //   236: ldc2_w 0.5
    //   239: dmul
    //   240: dadd
    //   241: aload_1
    //   242: invokevirtual m_20189_ : ()D
    //   245: ldc2_w 4.0
    //   248: aload_1
    //   249: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   252: dmul
    //   253: d2i
    //   254: aload_1
    //   255: invokevirtual m_20205_ : ()F
    //   258: f2d
    //   259: ldc2_w 0.35
    //   262: dmul
    //   263: aload_1
    //   264: invokevirtual m_20206_ : ()F
    //   267: f2d
    //   268: ldc2_w 0.5
    //   271: dmul
    //   272: aload_1
    //   273: invokevirtual m_20205_ : ()F
    //   276: f2d
    //   277: ldc2_w 0.35
    //   280: dmul
    //   281: dconst_0
    //   282: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   285: pop
    //   286: aload_1
    //   287: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   290: ifeq -> 321
    //   293: aload_1
    //   294: instanceof net/minecraft/world/entity/LivingEntity
    //   297: ifeq -> 347
    //   300: aload_1
    //   301: checkcast net/minecraft/world/entity/LivingEntity
    //   304: astore_2
    //   305: aload_2
    //   306: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   309: invokevirtual get : ()Ljava/lang/Object;
    //   312: checkcast net/minecraft/world/effect/MobEffect
    //   315: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   318: ifeq -> 347
    //   321: aload_1
    //   322: instanceof net/minecraft/world/entity/LivingEntity
    //   325: ifeq -> 347
    //   328: aload_1
    //   329: checkcast net/minecraft/world/entity/LivingEntity
    //   332: astore_3
    //   333: aload_3
    //   334: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FALLING_BLOSSOM_EMOTION : Lnet/minecraftforge/registries/RegistryObject;
    //   337: invokevirtual get : ()Ljava/lang/Object;
    //   340: checkcast net/minecraft/world/effect/MobEffect
    //   343: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   346: pop
    //   347: aload_1
    //   348: instanceof net/minecraft/world/entity/LivingEntity
    //   351: ifeq -> 373
    //   354: aload_1
    //   355: checkcast net/minecraft/world/entity/LivingEntity
    //   358: astore_2
    //   359: aload_2
    //   360: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PROJECTION_SORCERY : Lnet/minecraftforge/registries/RegistryObject;
    //   363: invokevirtual get : ()Ljava/lang/Object;
    //   366: checkcast net/minecraft/world/effect/MobEffect
    //   369: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   372: pop
    //   373: aload_1
    //   374: instanceof net/minecraft/world/entity/LivingEntity
    //   377: ifeq -> 399
    //   380: aload_1
    //   381: checkcast net/minecraft/world/entity/LivingEntity
    //   384: astore_2
    //   385: aload_2
    //   386: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   389: invokevirtual get : ()Ljava/lang/Object;
    //   392: checkcast net/minecraft/world/effect/MobEffect
    //   395: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   398: pop
    //   399: aload_1
    //   400: instanceof net/minecraft/world/entity/LivingEntity
    //   403: ifeq -> 425
    //   406: aload_1
    //   407: checkcast net/minecraft/world/entity/LivingEntity
    //   410: astore_2
    //   411: aload_2
    //   412: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   415: invokevirtual get : ()Ljava/lang/Object;
    //   418: checkcast net/minecraft/world/effect/MobEffect
    //   421: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   424: pop
    //   425: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #18	-> 0
    //   #19	-> 4
    //   #20	-> 5
    //   #21	-> 12
    //   #22	-> 22
    //   #23	-> 50
    //   #29	-> 66
    //   #30	-> 88
    //   #31	-> 107
    //   #32	-> 129
    //   #33	-> 154
    //   #34	-> 176
    //   #35	-> 201
    //   #36	-> 213
    //   #37	-> 249
    //   #36	-> 282
    //   #38	-> 286
    //   #39	-> 321
    //   #40	-> 333
    //   #42	-> 347
    //   #43	-> 359
    //   #44	-> 373
    //   #45	-> 385
    //   #46	-> 399
    //   #47	-> 411
    //   #48	-> 425
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   34	16	2	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   78	29	2	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   119	35	2	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   166	35	2	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   213	73	2	_level	Lnet/minecraft/server/level/ServerLevel;
    //   305	16	2	_livEnt13	Lnet/minecraft/world/entity/LivingEntity;
    //   333	14	3	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   359	14	2	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   385	14	2	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   411	14	2	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	426	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	426	1	entity	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\FallingBlossomEmotionOnEffectActiveTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */