package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueOgi4Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: iconst_0
    //   13: istore #10
    //   15: iconst_0
    //   16: istore #11
    //   18: dconst_0
    //   19: dstore #12
    //   21: dconst_0
    //   22: dstore #14
    //   24: dconst_0
    //   25: dstore #16
    //   27: dconst_0
    //   28: dstore #18
    //   30: dconst_0
    //   31: dstore #20
    //   33: dconst_0
    //   34: dstore #22
    //   36: dconst_0
    //   37: dstore #24
    //   39: dconst_0
    //   40: dstore #26
    //   42: dconst_0
    //   43: dstore #28
    //   45: dconst_0
    //   46: dstore #30
    //   48: dconst_0
    //   49: dstore #32
    //   51: dconst_0
    //   52: dstore #34
    //   54: dconst_0
    //   55: dstore #36
    //   57: dconst_0
    //   58: dstore #38
    //   60: dconst_0
    //   61: dstore #40
    //   63: dconst_0
    //   64: dstore #42
    //   66: dconst_0
    //   67: dstore #44
    //   69: dconst_0
    //   70: dstore #46
    //   72: dconst_0
    //   73: dstore #48
    //   75: dconst_0
    //   76: dstore #50
    //   78: aload #7
    //   80: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   83: ldc 'cnt1'
    //   85: aload #7
    //   87: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   90: ldc 'cnt1'
    //   92: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   95: dconst_1
    //   96: dadd
    //   97: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   100: aload #7
    //   102: instanceof net/minecraft/world/entity/LivingEntity
    //   105: ifeq -> 162
    //   108: aload #7
    //   110: checkcast net/minecraft/world/entity/LivingEntity
    //   113: astore #52
    //   115: aload #52
    //   117: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   120: invokevirtual m_5776_ : ()Z
    //   123: ifne -> 162
    //   126: aload #52
    //   128: new net/minecraft/world/effect/MobEffectInstance
    //   131: dup
    //   132: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   135: invokevirtual get : ()Ljava/lang/Object;
    //   138: checkcast net/minecraft/world/effect/MobEffect
    //   141: aload #7
    //   143: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   146: ldc 'COOLDOWN_TICKS'
    //   148: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   151: d2i
    //   152: iconst_0
    //   153: iconst_0
    //   154: iconst_0
    //   155: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   158: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   161: pop
    //   162: dconst_1
    //   163: aload #7
    //   165: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   168: ldc 'cnt6'
    //   170: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   173: ldc2_w 0.1
    //   176: dmul
    //   177: dadd
    //   178: dstore #42
    //   180: aload #7
    //   182: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   185: dconst_1
    //   186: aload #7
    //   188: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   191: ldc 'cnt10'
    //   193: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   196: dadd
    //   197: dmul
    //   198: dstore #50
    //   200: aload #7
    //   202: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   205: ldc 'cnt1'
    //   207: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   210: dconst_1
    //   211: dcmpg
    //   212: ifgt -> 997
    //   215: aload #7
    //   217: instanceof net/minecraft/world/entity/LivingEntity
    //   220: ifeq -> 261
    //   223: aload #7
    //   225: checkcast net/minecraft/world/entity/LivingEntity
    //   228: astore #52
    //   230: aload #52
    //   232: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   235: invokevirtual m_5776_ : ()Z
    //   238: ifne -> 261
    //   241: aload #52
    //   243: new net/minecraft/world/effect/MobEffectInstance
    //   246: dup
    //   247: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   250: iconst_2
    //   251: iconst_5
    //   252: iconst_0
    //   253: iconst_0
    //   254: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   257: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   260: pop
    //   261: aload #7
    //   263: invokevirtual m_20185_ : ()D
    //   266: dstore #18
    //   268: aload #7
    //   270: invokevirtual m_20186_ : ()D
    //   273: aload #7
    //   275: invokevirtual m_20206_ : ()F
    //   278: f2d
    //   279: ldc2_w 0.5
    //   282: dmul
    //   283: dadd
    //   284: dstore #20
    //   286: aload #7
    //   288: invokevirtual m_20189_ : ()D
    //   291: dstore #22
    //   293: aload #7
    //   295: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   298: ldc 'cnt1'
    //   300: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   303: dconst_1
    //   304: dcmpg
    //   305: ifgt -> 546
    //   308: aload #7
    //   310: instanceof net/minecraft/world/entity/Mob
    //   313: ifeq -> 331
    //   316: aload #7
    //   318: checkcast net/minecraft/world/entity/Mob
    //   321: astore #52
    //   323: aload #52
    //   325: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   328: goto -> 332
    //   331: aconst_null
    //   332: instanceof net/minecraft/world/entity/LivingEntity
    //   335: ifeq -> 546
    //   338: aload #7
    //   340: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   343: ldc 'PRESS_Z'
    //   345: iconst_0
    //   346: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   349: aload #7
    //   351: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   354: ldc2_w 12.0
    //   357: dcmpl
    //   358: ifle -> 518
    //   361: aload #7
    //   363: instanceof net/minecraft/world/entity/Mob
    //   366: ifeq -> 384
    //   369: aload #7
    //   371: checkcast net/minecraft/world/entity/Mob
    //   374: astore #53
    //   376: aload #53
    //   378: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   381: goto -> 385
    //   384: aconst_null
    //   385: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   388: ldc 'skill'
    //   390: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   393: dconst_0
    //   394: dcmpl
    //   395: ifeq -> 507
    //   398: aload #7
    //   400: instanceof net/minecraft/world/entity/Mob
    //   403: ifeq -> 421
    //   406: aload #7
    //   408: checkcast net/minecraft/world/entity/Mob
    //   411: astore #54
    //   413: aload #54
    //   415: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   418: goto -> 422
    //   421: aconst_null
    //   422: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   425: ldc 'skill'
    //   427: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   430: dconst_0
    //   431: dcmpl
    //   432: ifeq -> 470
    //   435: aload #7
    //   437: instanceof net/minecraft/world/entity/Mob
    //   440: ifeq -> 458
    //   443: aload #7
    //   445: checkcast net/minecraft/world/entity/Mob
    //   448: astore #55
    //   450: aload #55
    //   452: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   455: goto -> 459
    //   458: aconst_null
    //   459: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   462: ldc 'attack'
    //   464: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   467: ifne -> 507
    //   470: aload #7
    //   472: instanceof net/minecraft/world/entity/Mob
    //   475: ifeq -> 493
    //   478: aload #7
    //   480: checkcast net/minecraft/world/entity/Mob
    //   483: astore #56
    //   485: aload #56
    //   487: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   490: goto -> 494
    //   493: aconst_null
    //   494: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   497: ldc 'Damage'
    //   499: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   502: dconst_0
    //   503: dcmpl
    //   504: ifne -> 518
    //   507: aload #7
    //   509: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   512: ldc 'PRESS_Z'
    //   514: iconst_1
    //   515: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   518: aload #7
    //   520: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   523: ldc 'cnt6'
    //   525: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   528: ldc2_w 5.0
    //   531: dcmpl
    //   532: iflt -> 546
    //   535: aload #7
    //   537: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   540: ldc 'PRESS_Z'
    //   542: iconst_0
    //   543: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   546: aload #7
    //   548: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   551: ldc 'PRESS_Z'
    //   553: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   556: ifeq -> 583
    //   559: aload #7
    //   561: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   564: ldc 'cnt1'
    //   566: aload #7
    //   568: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   571: ldc 'cnt1'
    //   573: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   576: dconst_0
    //   577: invokestatic min : (DD)D
    //   580: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   583: aload #7
    //   585: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   588: ldc 'cnt1'
    //   590: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   593: dconst_0
    //   594: dcmpl
    //   595: ifne -> 997
    //   598: aload #7
    //   600: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   603: ldc 'cnt6'
    //   605: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   608: ldc2_w 5.0
    //   611: dcmpg
    //   612: ifge -> 702
    //   615: aload #7
    //   617: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   620: ldc 'cnt6'
    //   622: aload #7
    //   624: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   627: ldc 'cnt6'
    //   629: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   632: ldc2_w 0.1
    //   635: dadd
    //   636: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   639: aload #7
    //   641: instanceof net/minecraft/world/entity/player/Player
    //   644: ifeq -> 827
    //   647: aload #7
    //   649: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   652: aconst_null
    //   653: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   656: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   659: dup
    //   660: invokespecial <init> : ()V
    //   663: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   666: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   669: getfield PlayerCursePowerChange : D
    //   672: ldc2_w 2.0
    //   675: dsub
    //   676: dstore #52
    //   678: aload #7
    //   680: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   683: aconst_null
    //   684: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   687: dload #52
    //   689: aload #7
    //   691: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   696: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   699: goto -> 827
    //   702: aload #7
    //   704: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   707: ldc 'cnt6'
    //   709: ldc2_w 5.0
    //   712: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   715: aload #7
    //   717: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   720: ldc 'cnt7'
    //   722: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   725: dconst_0
    //   726: dcmpl
    //   727: ifne -> 827
    //   730: aload #7
    //   732: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   735: ldc 'cnt7'
    //   737: dconst_1
    //   738: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   741: aload_0
    //   742: instanceof net/minecraft/world/level/Level
    //   745: ifeq -> 779
    //   748: aload_0
    //   749: checkcast net/minecraft/world/level/Level
    //   752: astore #52
    //   754: aload #52
    //   756: invokevirtual m_5776_ : ()Z
    //   759: ifne -> 779
    //   762: aload #52
    //   764: aconst_null
    //   765: dload #18
    //   767: dload #20
    //   769: dload #22
    //   771: fconst_0
    //   772: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   775: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   778: pop
    //   779: aload_0
    //   780: instanceof net/minecraft/server/level/ServerLevel
    //   783: ifeq -> 827
    //   786: aload_0
    //   787: checkcast net/minecraft/server/level/ServerLevel
    //   790: astore #52
    //   792: aload #52
    //   794: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   797: invokevirtual get : ()Ljava/lang/Object;
    //   800: checkcast net/minecraft/core/particles/SimpleParticleType
    //   803: dload #18
    //   805: dload #20
    //   807: dload #22
    //   809: bipush #20
    //   811: ldc2_w 0.5
    //   814: ldc2_w 0.5
    //   817: ldc2_w 0.5
    //   820: ldc2_w 0.5
    //   823: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   826: pop
    //   827: aload #7
    //   829: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   832: ldc 'cnt6'
    //   834: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   837: ldc2_w 5.0
    //   840: dcmpl
    //   841: iflt -> 944
    //   844: aload_0
    //   845: instanceof net/minecraft/server/level/ServerLevel
    //   848: ifeq -> 894
    //   851: aload_0
    //   852: checkcast net/minecraft/server/level/ServerLevel
    //   855: astore #52
    //   857: aload #52
    //   859: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   862: invokevirtual get : ()Ljava/lang/Object;
    //   865: checkcast net/minecraft/core/particles/SimpleParticleType
    //   868: dload #18
    //   870: aload #7
    //   872: invokevirtual m_20186_ : ()D
    //   875: dload #22
    //   877: iconst_5
    //   878: ldc2_w 0.25
    //   881: ldc2_w 0.1
    //   884: ldc2_w 0.25
    //   887: ldc2_w 0.5
    //   890: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   893: pop
    //   894: aload_0
    //   895: instanceof net/minecraft/server/level/ServerLevel
    //   898: ifeq -> 944
    //   901: aload_0
    //   902: checkcast net/minecraft/server/level/ServerLevel
    //   905: astore #52
    //   907: aload #52
    //   909: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   912: invokevirtual get : ()Ljava/lang/Object;
    //   915: checkcast net/minecraft/core/particles/SimpleParticleType
    //   918: dload #18
    //   920: aload #7
    //   922: invokevirtual m_20186_ : ()D
    //   925: dload #22
    //   927: iconst_2
    //   928: ldc2_w 0.25
    //   931: ldc2_w 0.1
    //   934: ldc2_w 0.25
    //   937: ldc2_w 0.5
    //   940: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   943: pop
    //   944: aload_0
    //   945: instanceof net/minecraft/server/level/ServerLevel
    //   948: ifeq -> 997
    //   951: aload_0
    //   952: checkcast net/minecraft/server/level/ServerLevel
    //   955: astore #52
    //   957: aload #52
    //   959: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   962: invokevirtual get : ()Ljava/lang/Object;
    //   965: checkcast net/minecraft/core/particles/SimpleParticleType
    //   968: dload #18
    //   970: aload #7
    //   972: invokevirtual m_20186_ : ()D
    //   975: dload #22
    //   977: iconst_5
    //   978: ldc2_w 0.25
    //   981: ldc2_w 0.25
    //   984: ldc2_w 0.25
    //   987: dload #42
    //   989: ldc2_w 0.1
    //   992: dmul
    //   993: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   996: pop
    //   997: aload #7
    //   999: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1002: ldc 'cnt1'
    //   1004: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1007: dconst_1
    //   1008: dcmpl
    //   1009: iflt -> 2362
    //   1012: aload #7
    //   1014: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1017: ldc 'cnt1'
    //   1019: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1022: dconst_1
    //   1023: dcmpl
    //   1024: ifne -> 1145
    //   1027: aload_0
    //   1028: instanceof net/minecraft/world/level/Level
    //   1031: ifeq -> 1124
    //   1034: aload_0
    //   1035: checkcast net/minecraft/world/level/Level
    //   1038: astore #52
    //   1040: aload #52
    //   1042: invokevirtual m_5776_ : ()Z
    //   1045: ifne -> 1089
    //   1048: aload #52
    //   1050: aconst_null
    //   1051: dload_1
    //   1052: dload_3
    //   1053: dload #5
    //   1055: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1058: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1061: new net/minecraft/resources/ResourceLocation
    //   1064: dup
    //   1065: ldc 'entity.blaze.shoot'
    //   1067: invokespecial <init> : (Ljava/lang/String;)V
    //   1070: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1075: checkcast net/minecraft/sounds/SoundEvent
    //   1078: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1081: fconst_1
    //   1082: fconst_1
    //   1083: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1086: goto -> 1124
    //   1089: aload #52
    //   1091: dload_1
    //   1092: dload_3
    //   1093: dload #5
    //   1095: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1098: new net/minecraft/resources/ResourceLocation
    //   1101: dup
    //   1102: ldc 'entity.blaze.shoot'
    //   1104: invokespecial <init> : (Ljava/lang/String;)V
    //   1107: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1112: checkcast net/minecraft/sounds/SoundEvent
    //   1115: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1118: fconst_1
    //   1119: fconst_1
    //   1120: iconst_0
    //   1121: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1124: aload #7
    //   1126: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1129: ldc_w 'cnt4'
    //   1132: aload #7
    //   1134: invokevirtual m_146908_ : ()F
    //   1137: ldc_w 45.0
    //   1140: fadd
    //   1141: f2d
    //   1142: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1145: aload #7
    //   1147: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1150: ldc 'cnt1'
    //   1152: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1155: ldc2_w 22.0
    //   1158: dcmpg
    //   1159: ifge -> 2093
    //   1162: aload #7
    //   1164: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1167: ldc 'cnt1'
    //   1169: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1172: ldc2_w 5.0
    //   1175: drem
    //   1176: dconst_1
    //   1177: dcmpl
    //   1178: ifne -> 1295
    //   1181: aload #7
    //   1183: instanceof net/minecraft/world/entity/LivingEntity
    //   1186: ifeq -> 1236
    //   1189: aload #7
    //   1191: checkcast net/minecraft/world/entity/LivingEntity
    //   1194: astore #52
    //   1196: aload #52
    //   1198: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1201: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1204: invokevirtual get : ()Ljava/lang/Object;
    //   1207: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1210: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1213: ifeq -> 1236
    //   1216: aload #52
    //   1218: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1221: invokevirtual get : ()Ljava/lang/Object;
    //   1224: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1227: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1230: ldc2_w -8.0
    //   1233: invokevirtual m_22100_ : (D)V
    //   1236: aload #7
    //   1238: instanceof net/minecraft/world/entity/LivingEntity
    //   1241: ifeq -> 1289
    //   1244: aload #7
    //   1246: checkcast net/minecraft/world/entity/LivingEntity
    //   1249: astore #52
    //   1251: aload #52
    //   1253: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1256: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1259: invokevirtual get : ()Ljava/lang/Object;
    //   1262: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1265: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1268: ifeq -> 1289
    //   1271: aload #52
    //   1273: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1276: invokevirtual get : ()Ljava/lang/Object;
    //   1279: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1282: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1285: dconst_1
    //   1286: invokevirtual m_22100_ : (D)V
    //   1289: aload_0
    //   1290: aload #7
    //   1292: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1295: aload #7
    //   1297: instanceof net/minecraft/world/entity/LivingEntity
    //   1300: ifeq -> 1319
    //   1303: aload #7
    //   1305: checkcast net/minecraft/world/entity/LivingEntity
    //   1308: astore #52
    //   1310: aload #52
    //   1312: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1315: iconst_1
    //   1316: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1319: iconst_0
    //   1320: istore #52
    //   1322: iload #52
    //   1324: bipush #6
    //   1326: if_icmpge -> 2093
    //   1329: aload #7
    //   1331: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1334: ldc_w 'cnt4'
    //   1337: aload #7
    //   1339: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1342: ldc_w 'cnt4'
    //   1345: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1348: invokestatic random : ()D
    //   1351: ldc2_w 20.0
    //   1354: dmul
    //   1355: dadd
    //   1356: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1359: aload #7
    //   1361: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1364: ldc_w 'cnt4'
    //   1367: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1370: invokestatic toRadians : (D)D
    //   1373: dstore #14
    //   1375: iconst_0
    //   1376: istore #53
    //   1378: iload #53
    //   1380: iconst_2
    //   1381: if_icmpge -> 2087
    //   1384: dload_3
    //   1385: aload #7
    //   1387: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1390: ldc 'cnt1'
    //   1392: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1395: ldc2_w 0.14
    //   1398: dmul
    //   1399: dadd
    //   1400: ldc2_w 0.4
    //   1403: dadd
    //   1404: dstore #20
    //   1406: iload #10
    //   1408: ifeq -> 1531
    //   1411: ldc2_w 2.0
    //   1414: aload #7
    //   1416: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1419: ldc 'cnt1'
    //   1421: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1424: ldc2_w 0.25
    //   1427: dmul
    //   1428: invokestatic min : (DD)D
    //   1431: dstore #12
    //   1433: dload_1
    //   1434: dload #14
    //   1436: invokestatic cos : (D)D
    //   1439: dload #12
    //   1441: dmul
    //   1442: dadd
    //   1443: dstore #18
    //   1445: dload #5
    //   1447: dload #14
    //   1449: invokestatic sin : (D)D
    //   1452: dload #12
    //   1454: dmul
    //   1455: dadd
    //   1456: dstore #22
    //   1458: aload_0
    //   1459: dload #50
    //   1461: ldc2_w 0.25
    //   1464: dmul
    //   1465: ldc2_w 4.0
    //   1468: dload #50
    //   1470: dmul
    //   1471: ldc2_w 5.0
    //   1474: ldc2_w 2.0
    //   1477: dload #50
    //   1479: dmul
    //   1480: dload_1
    //   1481: dload #14
    //   1483: invokestatic cos : (D)D
    //   1486: dadd
    //   1487: dload_1
    //   1488: dload #14
    //   1490: invokestatic cos : (D)D
    //   1493: ldc2_w 4.0
    //   1496: dmul
    //   1497: dadd
    //   1498: dload #20
    //   1500: dload #20
    //   1502: dload #5
    //   1504: dload #14
    //   1506: invokestatic sin : (D)D
    //   1509: dadd
    //   1510: dload #5
    //   1512: dload #14
    //   1514: invokestatic sin : (D)D
    //   1517: ldc2_w 4.0
    //   1520: dmul
    //   1521: dadd
    //   1522: ldc_w 'jujutsucraft:particle_curse_power_blue'
    //   1525: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1528: goto -> 1648
    //   1531: ldc2_w 4.0
    //   1534: aload #7
    //   1536: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1539: ldc 'cnt1'
    //   1541: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1544: ldc2_w 0.33
    //   1547: dmul
    //   1548: invokestatic min : (DD)D
    //   1551: dstore #12
    //   1553: dload_1
    //   1554: dload #14
    //   1556: invokestatic sin : (D)D
    //   1559: dload #12
    //   1561: dmul
    //   1562: dadd
    //   1563: dstore #18
    //   1565: dload #5
    //   1567: dload #14
    //   1569: invokestatic cos : (D)D
    //   1572: dload #12
    //   1574: dmul
    //   1575: dadd
    //   1576: dstore #22
    //   1578: aload_0
    //   1579: dload #50
    //   1581: ldc2_w 0.25
    //   1584: dmul
    //   1585: ldc2_w 4.0
    //   1588: dload #50
    //   1590: dmul
    //   1591: ldc2_w 5.0
    //   1594: ldc2_w 2.0
    //   1597: dload #50
    //   1599: dmul
    //   1600: dload_1
    //   1601: dload #14
    //   1603: invokestatic sin : (D)D
    //   1606: dadd
    //   1607: dload_1
    //   1608: dload #14
    //   1610: invokestatic sin : (D)D
    //   1613: ldc2_w 4.0
    //   1616: dmul
    //   1617: dadd
    //   1618: dload #20
    //   1620: dload #20
    //   1622: dload #5
    //   1624: dload #14
    //   1626: invokestatic cos : (D)D
    //   1629: dadd
    //   1630: dload #5
    //   1632: dload #14
    //   1634: invokestatic cos : (D)D
    //   1637: ldc2_w 4.0
    //   1640: dmul
    //   1641: dadd
    //   1642: ldc_w 'jujutsucraft:particle_curse_power_blue'
    //   1645: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1648: aload #7
    //   1650: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1653: ldc 'Damage'
    //   1655: ldc2_w 17.0
    //   1658: dload #42
    //   1660: dmul
    //   1661: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1664: aload #7
    //   1666: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1669: ldc_w 'Range'
    //   1672: ldc2_w 4.0
    //   1675: dload #50
    //   1677: dmul
    //   1678: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1681: aload #7
    //   1683: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1686: ldc_w 'effect'
    //   1689: ldc2_w 5.0
    //   1692: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1695: aload #7
    //   1697: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1700: ldc_w 'knockback'
    //   1703: dconst_1
    //   1704: dload #42
    //   1706: dmul
    //   1707: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1710: aload #7
    //   1712: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1715: ldc_w 'projectile_type'
    //   1718: ldc2_w 2.0
    //   1721: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1724: aload #7
    //   1726: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1729: ldc 'attack'
    //   1731: iconst_1
    //   1732: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1735: aload_0
    //   1736: dload #18
    //   1738: dload #20
    //   1740: dload #22
    //   1742: aload #7
    //   1744: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1747: aload_0
    //   1748: dload #18
    //   1750: dload #20
    //   1752: dload #22
    //   1754: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1757: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1762: invokevirtual m_60815_ : ()Z
    //   1765: ifeq -> 2069
    //   1768: aload #7
    //   1770: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1773: ldc_w 'BlockDamage'
    //   1776: ldc2_w 0.25
    //   1779: aload #7
    //   1781: instanceof net/minecraft/world/entity/LivingEntity
    //   1784: ifeq -> 1819
    //   1787: aload #7
    //   1789: checkcast net/minecraft/world/entity/LivingEntity
    //   1792: astore #54
    //   1794: aload #54
    //   1796: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1799: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1802: ifeq -> 1819
    //   1805: aload #54
    //   1807: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1810: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1813: invokevirtual m_19564_ : ()I
    //   1816: goto -> 1820
    //   1819: iconst_0
    //   1820: i2d
    //   1821: ldc2_w 0.5
    //   1824: dmul
    //   1825: dadd
    //   1826: dload #42
    //   1828: dmul
    //   1829: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1832: aload #7
    //   1834: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1837: ldc_w 'BlockRange'
    //   1840: ldc2_w 2.0
    //   1843: dload #50
    //   1845: dmul
    //   1846: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1849: aload #7
    //   1851: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1854: ldc_w 'noEffect'
    //   1857: iconst_1
    //   1858: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1861: aload_0
    //   1862: dload #18
    //   1864: dload #20
    //   1866: dload #22
    //   1868: aload #7
    //   1870: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1873: aload_0
    //   1874: instanceof net/minecraft/server/level/ServerLevel
    //   1877: ifeq -> 1921
    //   1880: aload_0
    //   1881: checkcast net/minecraft/server/level/ServerLevel
    //   1884: astore #54
    //   1886: aload #54
    //   1888: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1891: invokevirtual get : ()Ljava/lang/Object;
    //   1894: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1897: dload #18
    //   1899: dload #20
    //   1901: dload #22
    //   1903: bipush #15
    //   1905: ldc2_w 0.3
    //   1908: ldc2_w 0.3
    //   1911: ldc2_w 0.3
    //   1914: ldc2_w 0.5
    //   1917: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1920: pop
    //   1921: aload_0
    //   1922: instanceof net/minecraft/server/level/ServerLevel
    //   1925: ifeq -> 1962
    //   1928: aload_0
    //   1929: checkcast net/minecraft/server/level/ServerLevel
    //   1932: astore #54
    //   1934: aload #54
    //   1936: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1939: dload #18
    //   1941: dload #20
    //   1943: dload #22
    //   1945: iconst_4
    //   1946: ldc2_w 0.3
    //   1949: ldc2_w 0.3
    //   1952: ldc2_w 0.3
    //   1955: ldc2_w 0.5
    //   1958: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1961: pop
    //   1962: aload_0
    //   1963: instanceof net/minecraft/world/level/Level
    //   1966: ifeq -> 2069
    //   1969: aload_0
    //   1970: checkcast net/minecraft/world/level/Level
    //   1973: astore #54
    //   1975: aload #54
    //   1977: invokevirtual m_5776_ : ()Z
    //   1980: ifne -> 2029
    //   1983: aload #54
    //   1985: aconst_null
    //   1986: dload #18
    //   1988: dload #20
    //   1990: dload #22
    //   1992: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1995: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1998: new net/minecraft/resources/ResourceLocation
    //   2001: dup
    //   2002: ldc_w 'block.end_gateway.spawn'
    //   2005: invokespecial <init> : (Ljava/lang/String;)V
    //   2008: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2013: checkcast net/minecraft/sounds/SoundEvent
    //   2016: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2019: ldc_w 0.3
    //   2022: fconst_1
    //   2023: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2026: goto -> 2069
    //   2029: aload #54
    //   2031: dload #18
    //   2033: dload #20
    //   2035: dload #22
    //   2037: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2040: new net/minecraft/resources/ResourceLocation
    //   2043: dup
    //   2044: ldc_w 'block.end_gateway.spawn'
    //   2047: invokespecial <init> : (Ljava/lang/String;)V
    //   2050: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2055: checkcast net/minecraft/sounds/SoundEvent
    //   2058: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2061: ldc_w 0.3
    //   2064: fconst_1
    //   2065: iconst_0
    //   2066: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2069: iload #10
    //   2071: ifne -> 2078
    //   2074: iconst_1
    //   2075: goto -> 2079
    //   2078: iconst_0
    //   2079: istore #10
    //   2081: iinc #53, 1
    //   2084: goto -> 1378
    //   2087: iinc #52, 1
    //   2090: goto -> 1322
    //   2093: aload #7
    //   2095: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2098: ldc 'cnt1'
    //   2100: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2103: ldc2_w 22.0
    //   2106: dcmpl
    //   2107: ifne -> 2323
    //   2110: aload_0
    //   2111: instanceof net/minecraft/world/level/Level
    //   2114: ifeq -> 2209
    //   2117: aload_0
    //   2118: checkcast net/minecraft/world/level/Level
    //   2121: astore #52
    //   2123: aload #52
    //   2125: invokevirtual m_5776_ : ()Z
    //   2128: ifne -> 2173
    //   2131: aload #52
    //   2133: aconst_null
    //   2134: dload_1
    //   2135: dload_3
    //   2136: dload #5
    //   2138: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2141: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2144: new net/minecraft/resources/ResourceLocation
    //   2147: dup
    //   2148: ldc_w 'jujutsucraft:sword_sweep'
    //   2151: invokespecial <init> : (Ljava/lang/String;)V
    //   2154: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2159: checkcast net/minecraft/sounds/SoundEvent
    //   2162: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2165: fconst_1
    //   2166: fconst_1
    //   2167: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2170: goto -> 2209
    //   2173: aload #52
    //   2175: dload_1
    //   2176: dload_3
    //   2177: dload #5
    //   2179: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2182: new net/minecraft/resources/ResourceLocation
    //   2185: dup
    //   2186: ldc_w 'jujutsucraft:sword_sweep'
    //   2189: invokespecial <init> : (Ljava/lang/String;)V
    //   2192: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2197: checkcast net/minecraft/sounds/SoundEvent
    //   2200: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2203: fconst_1
    //   2204: fconst_1
    //   2205: iconst_0
    //   2206: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2209: aload #7
    //   2211: instanceof net/minecraft/world/entity/LivingEntity
    //   2214: ifeq -> 2264
    //   2217: aload #7
    //   2219: checkcast net/minecraft/world/entity/LivingEntity
    //   2222: astore #52
    //   2224: aload #52
    //   2226: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2229: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2232: invokevirtual get : ()Ljava/lang/Object;
    //   2235: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2238: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2241: ifeq -> 2264
    //   2244: aload #52
    //   2246: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2249: invokevirtual get : ()Ljava/lang/Object;
    //   2252: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2255: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2258: ldc2_w -5.0
    //   2261: invokevirtual m_22100_ : (D)V
    //   2264: aload #7
    //   2266: instanceof net/minecraft/world/entity/LivingEntity
    //   2269: ifeq -> 2317
    //   2272: aload #7
    //   2274: checkcast net/minecraft/world/entity/LivingEntity
    //   2277: astore #52
    //   2279: aload #52
    //   2281: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2284: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2287: invokevirtual get : ()Ljava/lang/Object;
    //   2290: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2293: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2296: ifeq -> 2317
    //   2299: aload #52
    //   2301: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2304: invokevirtual get : ()Ljava/lang/Object;
    //   2307: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2310: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2313: dconst_0
    //   2314: invokevirtual m_22100_ : (D)V
    //   2317: aload_0
    //   2318: aload #7
    //   2320: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2323: aload #7
    //   2325: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2328: ldc 'cnt1'
    //   2330: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2333: ldc2_w 26.0
    //   2336: dcmpl
    //   2337: ifle -> 2351
    //   2340: aload #7
    //   2342: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2345: ldc 'skill'
    //   2347: dconst_0
    //   2348: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2351: aload #7
    //   2353: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2356: ldc 'attack'
    //   2358: iconst_1
    //   2359: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2362: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #28	-> 0
    //   #29	-> 5
    //   #30	-> 6
    //   #31	-> 9
    //   #32	-> 12
    //   #33	-> 15
    //   #34	-> 18
    //   #35	-> 21
    //   #36	-> 24
    //   #37	-> 27
    //   #38	-> 30
    //   #39	-> 33
    //   #40	-> 36
    //   #41	-> 39
    //   #42	-> 42
    //   #43	-> 45
    //   #44	-> 48
    //   #45	-> 51
    //   #46	-> 54
    //   #47	-> 57
    //   #48	-> 60
    //   #49	-> 63
    //   #50	-> 66
    //   #51	-> 69
    //   #52	-> 72
    //   #53	-> 75
    //   #54	-> 78
    //   #55	-> 100
    //   #56	-> 126
    //   #57	-> 162
    //   #58	-> 180
    //   #59	-> 200
    //   #60	-> 215
    //   #61	-> 241
    //   #62	-> 261
    //   #63	-> 268
    //   #64	-> 286
    //   #65	-> 293
    //   #66	-> 308
    //   #67	-> 338
    //   #68	-> 349
    //   #69	-> 361
    //   #70	-> 398
    //   #71	-> 435
    //   #72	-> 470
    //   #73	-> 507
    //   #76	-> 518
    //   #77	-> 535
    //   #81	-> 546
    //   #82	-> 559
    //   #84	-> 583
    //   #85	-> 598
    //   #86	-> 615
    //   #87	-> 639
    //   #89	-> 647
    //   #90	-> 678
    //   #94	-> 699
    //   #97	-> 702
    //   #98	-> 715
    //   #99	-> 730
    //   #100	-> 741
    //   #101	-> 762
    //   #102	-> 779
    //   #103	-> 792
    //   #106	-> 827
    //   #107	-> 844
    //   #108	-> 857
    //   #109	-> 894
    //   #110	-> 907
    //   #112	-> 944
    //   #113	-> 957
    //   #116	-> 997
    //   #117	-> 1012
    //   #118	-> 1027
    //   #119	-> 1040
    //   #120	-> 1048
    //   #122	-> 1089
    //   #125	-> 1124
    //   #127	-> 1145
    //   #128	-> 1162
    //   #129	-> 1181
    //   #130	-> 1216
    //   #131	-> 1236
    //   #132	-> 1271
    //   #133	-> 1289
    //   #135	-> 1295
    //   #136	-> 1310
    //   #137	-> 1319
    //   #138	-> 1329
    //   #139	-> 1359
    //   #140	-> 1375
    //   #141	-> 1384
    //   #142	-> 1406
    //   #143	-> 1411
    //   #144	-> 1433
    //   #145	-> 1445
    //   #146	-> 1458
    //   #148	-> 1531
    //   #149	-> 1553
    //   #150	-> 1565
    //   #151	-> 1578
    //   #153	-> 1648
    //   #154	-> 1664
    //   #155	-> 1681
    //   #156	-> 1695
    //   #157	-> 1710
    //   #158	-> 1724
    //   #159	-> 1735
    //   #160	-> 1747
    //   #161	-> 1768
    //   #162	-> 1776
    //   #161	-> 1829
    //   #163	-> 1832
    //   #164	-> 1849
    //   #165	-> 1861
    //   #166	-> 1873
    //   #167	-> 1886
    //   #168	-> 1921
    //   #169	-> 1934
    //   #170	-> 1962
    //   #171	-> 1975
    //   #172	-> 1983
    //   #174	-> 2029
    //   #178	-> 2069
    //   #140	-> 2081
    //   #137	-> 2087
    //   #182	-> 2093
    //   #183	-> 2110
    //   #184	-> 2123
    //   #185	-> 2131
    //   #187	-> 2173
    //   #190	-> 2209
    //   #191	-> 2244
    //   #192	-> 2264
    //   #193	-> 2299
    //   #194	-> 2317
    //   #196	-> 2323
    //   #197	-> 2340
    //   #199	-> 2351
    //   #201	-> 2362
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   115	47	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   230	31	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   323	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   376	8	53	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   413	8	54	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   450	8	55	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   485	8	56	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   678	21	52	_setval	D
    //   754	25	52	_level	Lnet/minecraft/world/level/Level;
    //   792	35	52	_level	Lnet/minecraft/server/level/ServerLevel;
    //   857	37	52	_level	Lnet/minecraft/server/level/ServerLevel;
    //   907	37	52	_level	Lnet/minecraft/server/level/ServerLevel;
    //   957	40	52	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1040	84	52	_level	Lnet/minecraft/world/level/Level;
    //   1196	40	52	_livingEntity54	Lnet/minecraft/world/entity/LivingEntity;
    //   1251	38	52	_livingEntity55	Lnet/minecraft/world/entity/LivingEntity;
    //   1310	9	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1794	25	54	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1886	35	54	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1934	28	54	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1975	94	54	_level	Lnet/minecraft/world/level/Level;
    //   1378	709	53	index1	I
    //   1322	771	52	index0	I
    //   2123	86	52	_level	Lnet/minecraft/world/level/Level;
    //   2224	40	52	_livingEntity79	Lnet/minecraft/world/entity/LivingEntity;
    //   2279	38	52	_livingEntity80	Lnet/minecraft/world/entity/LivingEntity;
    //   0	2363	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2363	1	x	D
    //   0	2363	3	y	D
    //   0	2363	5	z	D
    //   0	2363	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2354	8	power	Z
    //   12	2351	9	mode_speed	Z
    //   15	2348	10	type	Z
    //   18	2345	11	logic_a	Z
    //   21	2342	12	dis	D
    //   24	2339	14	rad	D
    //   27	2336	16	tsuki7_mode	D
    //   30	2333	18	x_pos	D
    //   33	2330	20	y_pos	D
    //   36	2327	22	z_pos	D
    //   39	2324	24	x_pos2	D
    //   42	2321	26	y_pos2	D
    //   45	2318	28	z_pos2	D
    //   48	2315	30	rad_now	D
    //   51	2312	32	yaw_now	D
    //   54	2309	34	x_center	D
    //   57	2306	36	y_center	D
    //   60	2303	38	z_center	D
    //   63	2300	40	y_fix	D
    //   66	2297	42	CNT6	D
    //   69	2294	44	y_power	D
    //   72	2291	46	z_power	D
    //   75	2288	48	x_power	D
    //   78	2285	50	range	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueOgi4Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */