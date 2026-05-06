package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class JackpotOnEffectActiveTickProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_2
    //   7: dconst_0
    //   8: dstore #4
    //   10: aload_1
    //   11: invokevirtual m_6084_ : ()Z
    //   14: ifeq -> 677
    //   17: aload_1
    //   18: instanceof net/minecraft/world/entity/LivingEntity
    //   21: ifeq -> 68
    //   24: aload_1
    //   25: checkcast net/minecraft/world/entity/LivingEntity
    //   28: astore #6
    //   30: aload #6
    //   32: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.JACKPOT : Lnet/minecraftforge/registries/RegistryObject;
    //   35: invokevirtual get : ()Ljava/lang/Object;
    //   38: checkcast net/minecraft/world/effect/MobEffect
    //   41: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   44: ifeq -> 68
    //   47: aload #6
    //   49: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.JACKPOT : Lnet/minecraftforge/registries/RegistryObject;
    //   52: invokevirtual get : ()Ljava/lang/Object;
    //   55: checkcast net/minecraft/world/effect/MobEffect
    //   58: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   61: invokevirtual m_19564_ : ()I
    //   64: i2d
    //   65: goto -> 69
    //   68: dconst_0
    //   69: dstore_2
    //   70: aload_1
    //   71: instanceof net/minecraft/world/entity/LivingEntity
    //   74: ifeq -> 121
    //   77: aload_1
    //   78: checkcast net/minecraft/world/entity/LivingEntity
    //   81: astore #6
    //   83: aload #6
    //   85: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.JACKPOT : Lnet/minecraftforge/registries/RegistryObject;
    //   88: invokevirtual get : ()Ljava/lang/Object;
    //   91: checkcast net/minecraft/world/effect/MobEffect
    //   94: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   97: ifeq -> 121
    //   100: aload #6
    //   102: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.JACKPOT : Lnet/minecraftforge/registries/RegistryObject;
    //   105: invokevirtual get : ()Ljava/lang/Object;
    //   108: checkcast net/minecraft/world/effect/MobEffect
    //   111: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   114: invokevirtual m_19557_ : ()I
    //   117: i2d
    //   118: goto -> 122
    //   121: dconst_0
    //   122: dstore #4
    //   124: aload_1
    //   125: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   128: ldc 'PRESS_M'
    //   130: iconst_0
    //   131: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   134: aload_1
    //   135: instanceof net/minecraft/world/entity/LivingEntity
    //   138: ifeq -> 189
    //   141: aload_1
    //   142: checkcast net/minecraft/world/entity/LivingEntity
    //   145: astore #6
    //   147: aload #6
    //   149: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   152: invokevirtual m_5776_ : ()Z
    //   155: ifne -> 189
    //   158: aload #6
    //   160: new net/minecraft/world/effect/MobEffectInstance
    //   163: dup
    //   164: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   167: invokevirtual get : ()Ljava/lang/Object;
    //   170: checkcast net/minecraft/world/effect/MobEffect
    //   173: iconst_2
    //   174: ldc2_w 5.0
    //   177: dload_2
    //   178: dadd
    //   179: d2i
    //   180: iconst_0
    //   181: iconst_0
    //   182: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   185: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   188: pop
    //   189: aload_1
    //   190: instanceof net/minecraft/world/entity/LivingEntity
    //   193: ifeq -> 233
    //   196: aload_1
    //   197: checkcast net/minecraft/world/entity/LivingEntity
    //   200: astore #6
    //   202: aload #6
    //   204: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   207: invokevirtual m_5776_ : ()Z
    //   210: ifne -> 233
    //   213: aload #6
    //   215: new net/minecraft/world/effect/MobEffectInstance
    //   218: dup
    //   219: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
    //   222: iconst_2
    //   223: iconst_2
    //   224: iconst_0
    //   225: iconst_0
    //   226: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   229: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   232: pop
    //   233: aload_0
    //   234: instanceof net/minecraft/server/level/ServerLevel
    //   237: ifeq -> 314
    //   240: aload_0
    //   241: checkcast net/minecraft/server/level/ServerLevel
    //   244: astore #6
    //   246: aload #6
    //   248: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_GREEN : Lnet/minecraftforge/registries/RegistryObject;
    //   251: invokevirtual get : ()Ljava/lang/Object;
    //   254: checkcast net/minecraft/core/particles/SimpleParticleType
    //   257: aload_1
    //   258: invokevirtual m_20185_ : ()D
    //   261: aload_1
    //   262: invokevirtual m_20186_ : ()D
    //   265: aload_1
    //   266: invokevirtual m_20206_ : ()F
    //   269: f2d
    //   270: ldc2_w 0.25
    //   273: dmul
    //   274: dadd
    //   275: aload_1
    //   276: invokevirtual m_20189_ : ()D
    //   279: iconst_2
    //   280: aload_1
    //   281: invokevirtual m_20205_ : ()F
    //   284: f2d
    //   285: ldc2_w 0.25
    //   288: dmul
    //   289: aload_1
    //   290: invokevirtual m_20206_ : ()F
    //   293: f2d
    //   294: ldc2_w 0.25
    //   297: dmul
    //   298: aload_1
    //   299: invokevirtual m_20205_ : ()F
    //   302: f2d
    //   303: ldc2_w 0.25
    //   306: dmul
    //   307: ldc2_w 0.5
    //   310: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   313: pop
    //   314: invokestatic random : ()D
    //   317: ldc2_w 0.2
    //   320: dcmpg
    //   321: ifge -> 393
    //   324: aload_0
    //   325: instanceof net/minecraft/server/level/ServerLevel
    //   328: ifeq -> 393
    //   331: aload_0
    //   332: checkcast net/minecraft/server/level/ServerLevel
    //   335: astore #6
    //   337: aload #6
    //   339: getstatic net/minecraft/core/particles/ParticleTypes.f_123758_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   342: aload_1
    //   343: invokevirtual m_20185_ : ()D
    //   346: aload_1
    //   347: invokevirtual m_20186_ : ()D
    //   350: aload_1
    //   351: invokevirtual m_20206_ : ()F
    //   354: f2d
    //   355: ldc2_w 0.75
    //   358: dmul
    //   359: dadd
    //   360: aload_1
    //   361: invokevirtual m_20189_ : ()D
    //   364: iconst_1
    //   365: aload_1
    //   366: invokevirtual m_20205_ : ()F
    //   369: fconst_2
    //   370: fmul
    //   371: f2d
    //   372: aload_1
    //   373: invokevirtual m_20206_ : ()F
    //   376: fconst_1
    //   377: fmul
    //   378: f2d
    //   379: aload_1
    //   380: invokevirtual m_20205_ : ()F
    //   383: fconst_2
    //   384: fmul
    //   385: f2d
    //   386: ldc2_w 0.5
    //   389: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   392: pop
    //   393: aload_1
    //   394: invokevirtual m_20142_ : ()Z
    //   397: ifeq -> 677
    //   400: aload_1
    //   401: invokevirtual m_20096_ : ()Z
    //   404: ifeq -> 677
    //   407: aload_1
    //   408: invokevirtual m_6144_ : ()Z
    //   411: ifne -> 677
    //   414: aload_1
    //   415: instanceof net/minecraft/world/entity/LivingEntity
    //   418: ifeq -> 438
    //   421: aload_1
    //   422: checkcast net/minecraft/world/entity/LivingEntity
    //   425: astore #6
    //   427: aload #6
    //   429: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   432: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   435: ifne -> 677
    //   438: aload_0
    //   439: instanceof net/minecraft/server/level/ServerLevel
    //   442: ifeq -> 501
    //   445: aload_0
    //   446: checkcast net/minecraft/server/level/ServerLevel
    //   449: astore #7
    //   451: aload #7
    //   453: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   456: aload_1
    //   457: invokevirtual m_20185_ : ()D
    //   460: aload_1
    //   461: invokevirtual m_20186_ : ()D
    //   464: aload_1
    //   465: invokevirtual m_20189_ : ()D
    //   468: iconst_1
    //   469: aload_1
    //   470: invokevirtual m_20205_ : ()F
    //   473: f2d
    //   474: ldc2_w 0.1
    //   477: dmul
    //   478: aload_1
    //   479: invokevirtual m_20206_ : ()F
    //   482: fconst_0
    //   483: fmul
    //   484: f2d
    //   485: aload_1
    //   486: invokevirtual m_20205_ : ()F
    //   489: f2d
    //   490: ldc2_w 0.1
    //   493: dmul
    //   494: ldc2_w 0.5
    //   497: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   500: pop
    //   501: aload_0
    //   502: instanceof net/minecraft/server/level/ServerLevel
    //   505: ifeq -> 564
    //   508: aload_0
    //   509: checkcast net/minecraft/server/level/ServerLevel
    //   512: astore #7
    //   514: aload #7
    //   516: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   519: aload_1
    //   520: invokevirtual m_20185_ : ()D
    //   523: aload_1
    //   524: invokevirtual m_20186_ : ()D
    //   527: aload_1
    //   528: invokevirtual m_20189_ : ()D
    //   531: iconst_1
    //   532: aload_1
    //   533: invokevirtual m_20205_ : ()F
    //   536: f2d
    //   537: ldc2_w 0.1
    //   540: dmul
    //   541: aload_1
    //   542: invokevirtual m_20206_ : ()F
    //   545: fconst_0
    //   546: fmul
    //   547: f2d
    //   548: aload_1
    //   549: invokevirtual m_20205_ : ()F
    //   552: f2d
    //   553: ldc2_w 0.1
    //   556: dmul
    //   557: ldc2_w 0.25
    //   560: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   563: pop
    //   564: aload_0
    //   565: instanceof net/minecraft/world/level/Level
    //   568: ifeq -> 677
    //   571: aload_0
    //   572: checkcast net/minecraft/world/level/Level
    //   575: astore #7
    //   577: aload #7
    //   579: invokevirtual m_5776_ : ()Z
    //   582: ifne -> 634
    //   585: aload #7
    //   587: aconst_null
    //   588: aload_1
    //   589: invokevirtual m_20185_ : ()D
    //   592: aload_1
    //   593: invokevirtual m_20186_ : ()D
    //   596: aload_1
    //   597: invokevirtual m_20189_ : ()D
    //   600: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   603: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   606: new net/minecraft/resources/ResourceLocation
    //   609: dup
    //   610: ldc 'entity.generic.explode'
    //   612: invokespecial <init> : (Ljava/lang/String;)V
    //   615: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   620: checkcast net/minecraft/sounds/SoundEvent
    //   623: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   626: fconst_1
    //   627: fconst_1
    //   628: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   631: goto -> 677
    //   634: aload #7
    //   636: aload_1
    //   637: invokevirtual m_20185_ : ()D
    //   640: aload_1
    //   641: invokevirtual m_20186_ : ()D
    //   644: aload_1
    //   645: invokevirtual m_20189_ : ()D
    //   648: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   651: new net/minecraft/resources/ResourceLocation
    //   654: dup
    //   655: ldc 'entity.generic.explode'
    //   657: invokespecial <init> : (Ljava/lang/String;)V
    //   660: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   665: checkcast net/minecraft/sounds/SoundEvent
    //   668: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   671: fconst_1
    //   672: fconst_1
    //   673: iconst_0
    //   674: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   677: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #23	-> 0
    //   #24	-> 4
    //   #25	-> 5
    //   #26	-> 7
    //   #27	-> 10
    //   #28	-> 17
    //   #29	-> 70
    //   #30	-> 124
    //   #31	-> 134
    //   #32	-> 158
    //   #33	-> 189
    //   #34	-> 213
    //   #35	-> 233
    //   #36	-> 246
    //   #37	-> 290
    //   #36	-> 310
    //   #38	-> 314
    //   #39	-> 324
    //   #40	-> 337
    //   #42	-> 393
    //   #43	-> 438
    //   #44	-> 451
    //   #45	-> 501
    //   #46	-> 514
    //   #47	-> 564
    //   #48	-> 577
    //   #49	-> 585
    //   #51	-> 634
    //   #56	-> 677
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   30	38	6	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   83	38	6	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   147	42	6	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   202	31	6	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   246	68	6	_level	Lnet/minecraft/server/level/ServerLevel;
    //   337	56	6	_level	Lnet/minecraft/server/level/ServerLevel;
    //   427	11	6	_livEnt25	Lnet/minecraft/world/entity/LivingEntity;
    //   451	50	7	_level	Lnet/minecraft/server/level/ServerLevel;
    //   514	50	7	_level	Lnet/minecraft/server/level/ServerLevel;
    //   577	100	7	_level	Lnet/minecraft/world/level/Level;
    //   0	678	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	678	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	671	2	level	D
    //   10	668	4	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\JackpotOnEffectActiveTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */