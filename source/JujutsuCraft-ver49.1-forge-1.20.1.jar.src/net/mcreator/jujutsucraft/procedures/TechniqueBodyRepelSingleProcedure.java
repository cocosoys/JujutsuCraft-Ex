package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueBodyRepelSingleProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: dconst_0
    //   13: dstore #12
    //   15: dconst_0
    //   16: dstore #14
    //   18: dconst_0
    //   19: dstore #16
    //   21: dconst_0
    //   22: dstore #18
    //   24: dconst_0
    //   25: dstore #20
    //   27: dconst_0
    //   28: dstore #22
    //   30: dconst_0
    //   31: dstore #24
    //   33: iconst_0
    //   34: istore #26
    //   36: iconst_0
    //   37: istore #27
    //   39: aload #7
    //   41: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   44: ldc 'cnt1'
    //   46: aload #7
    //   48: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   51: ldc 'cnt1'
    //   53: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   56: dconst_1
    //   57: dadd
    //   58: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   61: aload #7
    //   63: instanceof net/minecraft/world/entity/LivingEntity
    //   66: ifeq -> 108
    //   69: aload #7
    //   71: checkcast net/minecraft/world/entity/LivingEntity
    //   74: astore #28
    //   76: aload #28
    //   78: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   81: invokevirtual m_5776_ : ()Z
    //   84: ifne -> 108
    //   87: aload #28
    //   89: new net/minecraft/world/effect/MobEffectInstance
    //   92: dup
    //   93: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   96: bipush #10
    //   98: iconst_4
    //   99: iconst_0
    //   100: iconst_0
    //   101: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   104: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   107: pop
    //   108: aload #7
    //   110: instanceof net/minecraft/world/entity/Mob
    //   113: ifeq -> 131
    //   116: aload #7
    //   118: checkcast net/minecraft/world/entity/Mob
    //   121: astore #28
    //   123: aload #28
    //   125: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   128: goto -> 132
    //   131: aconst_null
    //   132: instanceof net/minecraft/world/entity/LivingEntity
    //   135: ifeq -> 186
    //   138: aload #7
    //   140: instanceof net/minecraft/world/entity/LivingEntity
    //   143: ifeq -> 186
    //   146: aload #7
    //   148: checkcast net/minecraft/world/entity/LivingEntity
    //   151: astore #29
    //   153: aload #29
    //   155: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   158: invokevirtual m_5776_ : ()Z
    //   161: ifne -> 186
    //   164: aload #29
    //   166: new net/minecraft/world/effect/MobEffectInstance
    //   169: dup
    //   170: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   173: bipush #10
    //   175: bipush #9
    //   177: iconst_0
    //   178: iconst_0
    //   179: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   182: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   185: pop
    //   186: fconst_2
    //   187: aload #7
    //   189: invokevirtual m_20205_ : ()F
    //   192: fadd
    //   193: f2d
    //   194: dstore #22
    //   196: aload #7
    //   198: invokevirtual m_146908_ : ()F
    //   201: ldc 90.0
    //   203: fadd
    //   204: f2d
    //   205: invokestatic toRadians : (D)D
    //   208: dstore #16
    //   210: aload #7
    //   212: invokevirtual m_146909_ : ()F
    //   215: f2d
    //   216: invokestatic toRadians : (D)D
    //   219: dstore #18
    //   221: aload #7
    //   223: invokevirtual m_20185_ : ()D
    //   226: dload #16
    //   228: invokestatic cos : (D)D
    //   231: dload #18
    //   233: invokestatic cos : (D)D
    //   236: dmul
    //   237: dload #22
    //   239: dmul
    //   240: dadd
    //   241: dstore #8
    //   243: aload #7
    //   245: invokevirtual m_20186_ : ()D
    //   248: aload #7
    //   250: invokevirtual m_20206_ : ()F
    //   253: f2d
    //   254: ldc2_w 0.5
    //   257: dmul
    //   258: dadd
    //   259: dload #18
    //   261: invokestatic sin : (D)D
    //   264: ldc2_w -1.0
    //   267: dmul
    //   268: dload #22
    //   270: dmul
    //   271: dadd
    //   272: dstore #10
    //   274: aload #7
    //   276: invokevirtual m_20189_ : ()D
    //   279: dload #16
    //   281: invokestatic sin : (D)D
    //   284: dload #18
    //   286: invokestatic cos : (D)D
    //   289: dmul
    //   290: dload #22
    //   292: dmul
    //   293: dadd
    //   294: dstore #12
    //   296: aload #7
    //   298: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   301: ldc 'cnt1'
    //   303: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   306: ldc2_w 8.0
    //   309: dcmpg
    //   310: ifge -> 1318
    //   313: aload #7
    //   315: instanceof net/minecraft/world/entity/LivingEntity
    //   318: ifeq -> 375
    //   321: aload #7
    //   323: checkcast net/minecraft/world/entity/LivingEntity
    //   326: astore #28
    //   328: aload #28
    //   330: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   333: invokevirtual m_5776_ : ()Z
    //   336: ifne -> 375
    //   339: aload #28
    //   341: new net/minecraft/world/effect/MobEffectInstance
    //   344: dup
    //   345: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   348: invokevirtual get : ()Ljava/lang/Object;
    //   351: checkcast net/minecraft/world/effect/MobEffect
    //   354: aload #7
    //   356: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   359: ldc 'COOLDOWN_TICKS'
    //   361: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   364: d2i
    //   365: iconst_0
    //   366: iconst_0
    //   367: iconst_0
    //   368: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   371: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   374: pop
    //   375: aload #7
    //   377: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   380: ldc 'cnt1'
    //   382: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   385: ldc2_w 2.0
    //   388: dcmpg
    //   389: ifgt -> 491
    //   392: aload_0
    //   393: instanceof net/minecraft/world/level/Level
    //   396: ifeq -> 491
    //   399: aload_0
    //   400: checkcast net/minecraft/world/level/Level
    //   403: astore #28
    //   405: aload #28
    //   407: invokevirtual m_5776_ : ()Z
    //   410: ifne -> 455
    //   413: aload #28
    //   415: aconst_null
    //   416: dload_1
    //   417: dload_3
    //   418: dload #5
    //   420: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   423: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   426: new net/minecraft/resources/ResourceLocation
    //   429: dup
    //   430: ldc 'entity.wither.shoot'
    //   432: invokespecial <init> : (Ljava/lang/String;)V
    //   435: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   440: checkcast net/minecraft/sounds/SoundEvent
    //   443: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   446: ldc 0.5
    //   448: fconst_1
    //   449: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   452: goto -> 491
    //   455: aload #28
    //   457: dload_1
    //   458: dload_3
    //   459: dload #5
    //   461: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   464: new net/minecraft/resources/ResourceLocation
    //   467: dup
    //   468: ldc 'entity.wither.shoot'
    //   470: invokespecial <init> : (Ljava/lang/String;)V
    //   473: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   478: checkcast net/minecraft/sounds/SoundEvent
    //   481: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   484: ldc 0.5
    //   486: fconst_1
    //   487: iconst_0
    //   488: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   491: aload #7
    //   493: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   496: ldc 'cnt1'
    //   498: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   501: ldc2_w 5.0
    //   504: dcmpg
    //   505: ifgt -> 607
    //   508: aload_0
    //   509: instanceof net/minecraft/world/level/Level
    //   512: ifeq -> 607
    //   515: aload_0
    //   516: checkcast net/minecraft/world/level/Level
    //   519: astore #28
    //   521: aload #28
    //   523: invokevirtual m_5776_ : ()Z
    //   526: ifne -> 571
    //   529: aload #28
    //   531: aconst_null
    //   532: dload_1
    //   533: dload_3
    //   534: dload #5
    //   536: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   539: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   542: new net/minecraft/resources/ResourceLocation
    //   545: dup
    //   546: ldc 'entity.zombie_villager.cure'
    //   548: invokespecial <init> : (Ljava/lang/String;)V
    //   551: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   556: checkcast net/minecraft/sounds/SoundEvent
    //   559: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   562: ldc 1.5
    //   564: fconst_1
    //   565: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   568: goto -> 607
    //   571: aload #28
    //   573: dload_1
    //   574: dload_3
    //   575: dload #5
    //   577: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   580: new net/minecraft/resources/ResourceLocation
    //   583: dup
    //   584: ldc 'entity.zombie_villager.cure'
    //   586: invokespecial <init> : (Ljava/lang/String;)V
    //   589: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   594: checkcast net/minecraft/sounds/SoundEvent
    //   597: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   600: ldc 1.5
    //   602: fconst_1
    //   603: iconst_0
    //   604: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   607: aload_0
    //   608: instanceof net/minecraft/server/level/ServerLevel
    //   611: ifeq -> 646
    //   614: aload_0
    //   615: checkcast net/minecraft/server/level/ServerLevel
    //   618: astore #28
    //   620: aload #28
    //   622: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   625: dload #8
    //   627: dload #10
    //   629: dload #12
    //   631: iconst_3
    //   632: ldc2_w 0.1
    //   635: ldc2_w 0.1
    //   638: ldc2_w 0.1
    //   641: dconst_0
    //   642: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   645: pop
    //   646: aload #7
    //   648: instanceof net/minecraft/world/entity/Mob
    //   651: ifeq -> 669
    //   654: aload #7
    //   656: checkcast net/minecraft/world/entity/Mob
    //   659: astore #28
    //   661: aload #28
    //   663: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   666: goto -> 670
    //   669: aconst_null
    //   670: instanceof net/minecraft/world/entity/LivingEntity
    //   673: ifeq -> 885
    //   676: aload #7
    //   678: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   681: ldc 'PRESS_Z'
    //   683: iconst_0
    //   684: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   687: aload_0
    //   688: aload #7
    //   690: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   693: ldc2_w 8.0
    //   696: dcmpl
    //   697: ifle -> 857
    //   700: aload #7
    //   702: instanceof net/minecraft/world/entity/Mob
    //   705: ifeq -> 723
    //   708: aload #7
    //   710: checkcast net/minecraft/world/entity/Mob
    //   713: astore #29
    //   715: aload #29
    //   717: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   720: goto -> 724
    //   723: aconst_null
    //   724: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   727: ldc 'skill'
    //   729: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   732: dconst_0
    //   733: dcmpl
    //   734: ifeq -> 846
    //   737: aload #7
    //   739: instanceof net/minecraft/world/entity/Mob
    //   742: ifeq -> 760
    //   745: aload #7
    //   747: checkcast net/minecraft/world/entity/Mob
    //   750: astore #30
    //   752: aload #30
    //   754: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   757: goto -> 761
    //   760: aconst_null
    //   761: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   764: ldc 'skill'
    //   766: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   769: dconst_0
    //   770: dcmpl
    //   771: ifeq -> 809
    //   774: aload #7
    //   776: instanceof net/minecraft/world/entity/Mob
    //   779: ifeq -> 797
    //   782: aload #7
    //   784: checkcast net/minecraft/world/entity/Mob
    //   787: astore #31
    //   789: aload #31
    //   791: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   794: goto -> 798
    //   797: aconst_null
    //   798: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   801: ldc 'attack'
    //   803: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   806: ifne -> 846
    //   809: aload #7
    //   811: instanceof net/minecraft/world/entity/Mob
    //   814: ifeq -> 832
    //   817: aload #7
    //   819: checkcast net/minecraft/world/entity/Mob
    //   822: astore #32
    //   824: aload #32
    //   826: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   829: goto -> 833
    //   832: aconst_null
    //   833: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   836: ldc 'Damage'
    //   838: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   841: dconst_0
    //   842: dcmpl
    //   843: ifne -> 857
    //   846: aload #7
    //   848: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   851: ldc 'PRESS_Z'
    //   853: iconst_1
    //   854: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   857: aload #7
    //   859: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   862: ldc 'cnt6'
    //   864: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   867: ldc2_w 5.0
    //   870: dcmpl
    //   871: iflt -> 885
    //   874: aload #7
    //   876: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   879: ldc 'PRESS_Z'
    //   881: iconst_0
    //   882: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   885: aload #7
    //   887: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   890: ldc 'PRESS_Z'
    //   892: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   895: ifeq -> 1257
    //   898: aload #7
    //   900: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   903: ldc 'cnt1'
    //   905: aload #7
    //   907: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   910: ldc 'cnt1'
    //   912: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   915: ldc2_w 6.0
    //   918: invokestatic min : (DD)D
    //   921: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   924: aload #7
    //   926: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   929: ldc 'cnt6'
    //   931: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   934: ldc2_w 5.0
    //   937: dcmpl
    //   938: iflt -> 997
    //   941: aload_0
    //   942: instanceof net/minecraft/server/level/ServerLevel
    //   945: ifeq -> 994
    //   948: aload_0
    //   949: checkcast net/minecraft/server/level/ServerLevel
    //   952: astore #28
    //   954: aload #28
    //   956: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   959: dload #8
    //   961: dload #10
    //   963: dload #12
    //   965: aload #7
    //   967: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   970: ldc 'cnt6'
    //   972: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   975: dconst_1
    //   976: dadd
    //   977: d2i
    //   978: ldc2_w 0.1
    //   981: ldc2_w 0.1
    //   984: ldc2_w 0.1
    //   987: ldc2_w 0.5
    //   990: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   993: pop
    //   994: goto -> 1050
    //   997: aload_0
    //   998: instanceof net/minecraft/server/level/ServerLevel
    //   1001: ifeq -> 1050
    //   1004: aload_0
    //   1005: checkcast net/minecraft/server/level/ServerLevel
    //   1008: astore #28
    //   1010: aload #28
    //   1012: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1015: dload #8
    //   1017: dload #10
    //   1019: dload #12
    //   1021: aload #7
    //   1023: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1026: ldc 'cnt6'
    //   1028: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1031: dconst_1
    //   1032: dadd
    //   1033: d2i
    //   1034: ldc2_w 0.1
    //   1037: ldc2_w 0.1
    //   1040: ldc2_w 0.1
    //   1043: ldc2_w 0.5
    //   1046: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1049: pop
    //   1050: aload #7
    //   1052: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1055: ldc 'cnt6'
    //   1057: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1060: ldc2_w 5.0
    //   1063: dcmpg
    //   1064: ifge -> 1257
    //   1067: aload #7
    //   1069: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1072: ldc 'cnt6'
    //   1074: aload #7
    //   1076: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1079: ldc 'cnt6'
    //   1081: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1084: ldc2_w 0.1
    //   1087: dadd
    //   1088: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1091: aload #7
    //   1093: instanceof net/minecraft/world/entity/player/Player
    //   1096: ifeq -> 1149
    //   1099: aload #7
    //   1101: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1104: aconst_null
    //   1105: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1108: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1111: dup
    //   1112: invokespecial <init> : ()V
    //   1115: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1118: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1121: getfield PlayerCursePowerChange : D
    //   1124: dconst_1
    //   1125: dsub
    //   1126: dstore #28
    //   1128: aload #7
    //   1130: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1133: aconst_null
    //   1134: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1137: dload #28
    //   1139: aload #7
    //   1141: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1146: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1149: aload #7
    //   1151: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1154: ldc 'cnt6'
    //   1156: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1159: ldc2_w 5.0
    //   1162: dcmpl
    //   1163: iflt -> 1257
    //   1166: aload #7
    //   1168: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1171: ldc 'cnt6'
    //   1173: ldc2_w 5.0
    //   1176: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1179: aload_0
    //   1180: instanceof net/minecraft/world/level/Level
    //   1183: ifeq -> 1217
    //   1186: aload_0
    //   1187: checkcast net/minecraft/world/level/Level
    //   1190: astore #28
    //   1192: aload #28
    //   1194: invokevirtual m_5776_ : ()Z
    //   1197: ifne -> 1217
    //   1200: aload #28
    //   1202: aconst_null
    //   1203: dload #8
    //   1205: dload #10
    //   1207: dload #12
    //   1209: fconst_0
    //   1210: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1213: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1216: pop
    //   1217: aload_0
    //   1218: instanceof net/minecraft/server/level/ServerLevel
    //   1221: ifeq -> 1257
    //   1224: aload_0
    //   1225: checkcast net/minecraft/server/level/ServerLevel
    //   1228: astore #28
    //   1230: aload #28
    //   1232: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1235: dload #8
    //   1237: dload #10
    //   1239: dload #12
    //   1241: bipush #20
    //   1243: ldc2_w 0.25
    //   1246: ldc2_w 0.25
    //   1249: ldc2_w 0.25
    //   1252: dconst_1
    //   1253: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1256: pop
    //   1257: aload #7
    //   1259: instanceof net/minecraft/world/entity/LivingEntity
    //   1262: ifeq -> 1312
    //   1265: aload #7
    //   1267: checkcast net/minecraft/world/entity/LivingEntity
    //   1270: astore #28
    //   1272: aload #28
    //   1274: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1277: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1280: invokevirtual get : ()Ljava/lang/Object;
    //   1283: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1286: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1289: ifeq -> 1312
    //   1292: aload #28
    //   1294: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1297: invokevirtual get : ()Ljava/lang/Object;
    //   1300: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1303: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1306: ldc2_w -4.0
    //   1309: invokevirtual m_22100_ : (D)V
    //   1312: aload_0
    //   1313: aload #7
    //   1315: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1318: aload #7
    //   1320: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1323: ldc 'cnt1'
    //   1325: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1328: ldc2_w 8.0
    //   1331: dcmpl
    //   1332: iflt -> 2131
    //   1335: aload_0
    //   1336: instanceof net/minecraft/world/level/Level
    //   1339: ifeq -> 1373
    //   1342: aload_0
    //   1343: checkcast net/minecraft/world/level/Level
    //   1346: astore #28
    //   1348: aload #28
    //   1350: invokevirtual m_5776_ : ()Z
    //   1353: ifne -> 1373
    //   1356: aload #28
    //   1358: aconst_null
    //   1359: dload #8
    //   1361: dload #10
    //   1363: dload #12
    //   1365: fconst_0
    //   1366: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1369: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1372: pop
    //   1373: aload_0
    //   1374: instanceof net/minecraft/server/level/ServerLevel
    //   1377: ifeq -> 1415
    //   1380: aload_0
    //   1381: checkcast net/minecraft/server/level/ServerLevel
    //   1384: astore #28
    //   1386: aload #28
    //   1388: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1391: dload #8
    //   1393: dload #10
    //   1395: dload #12
    //   1397: bipush #8
    //   1399: ldc2_w 0.1
    //   1402: ldc2_w 0.1
    //   1405: ldc2_w 0.1
    //   1408: ldc2_w 0.5
    //   1411: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1414: pop
    //   1415: aload_0
    //   1416: instanceof net/minecraft/server/level/ServerLevel
    //   1419: ifeq -> 1455
    //   1422: aload_0
    //   1423: checkcast net/minecraft/server/level/ServerLevel
    //   1426: astore #28
    //   1428: aload #28
    //   1430: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1433: dload #8
    //   1435: dload #10
    //   1437: dload #12
    //   1439: bipush #8
    //   1441: ldc2_w 0.5
    //   1444: ldc2_w 0.5
    //   1447: ldc2_w 0.5
    //   1450: dconst_1
    //   1451: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1454: pop
    //   1455: aload #7
    //   1457: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1460: ldc 'cnt1'
    //   1462: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1465: ldc2_w 8.0
    //   1468: dcmpl
    //   1469: ifne -> 2103
    //   1472: aload #7
    //   1474: instanceof net/minecraft/world/entity/LivingEntity
    //   1477: ifeq -> 1496
    //   1480: aload #7
    //   1482: checkcast net/minecraft/world/entity/LivingEntity
    //   1485: astore #28
    //   1487: aload #28
    //   1489: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1492: iconst_1
    //   1493: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1496: aload #7
    //   1498: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1501: ldc_w 'x_power'
    //   1504: aload #7
    //   1506: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1509: getfield f_82479_ : D
    //   1512: ldc2_w 3.0
    //   1515: dmul
    //   1516: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1519: aload #7
    //   1521: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1524: ldc_w 'y_power'
    //   1527: aload #7
    //   1529: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1532: getfield f_82480_ : D
    //   1535: ldc2_w 3.0
    //   1538: dmul
    //   1539: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1542: aload #7
    //   1544: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1547: ldc_w 'z_power'
    //   1550: aload #7
    //   1552: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1555: getfield f_82481_ : D
    //   1558: ldc2_w 3.0
    //   1561: dmul
    //   1562: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1565: bipush #80
    //   1567: aload #7
    //   1569: instanceof net/minecraft/world/entity/LivingEntity
    //   1572: ifeq -> 1607
    //   1575: aload #7
    //   1577: checkcast net/minecraft/world/entity/LivingEntity
    //   1580: astore #28
    //   1582: aload #28
    //   1584: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1587: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1590: ifeq -> 1607
    //   1593: aload #28
    //   1595: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1598: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1601: invokevirtual m_19564_ : ()I
    //   1604: goto -> 1608
    //   1607: iconst_0
    //   1608: bipush #16
    //   1610: imul
    //   1611: iadd
    //   1612: i2d
    //   1613: dstore #14
    //   1615: aload_0
    //   1616: instanceof net/minecraft/server/level/ServerLevel
    //   1619: ifeq -> 2103
    //   1622: aload_0
    //   1623: checkcast net/minecraft/server/level/ServerLevel
    //   1626: astore #28
    //   1628: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.BODY_REPEL : Lnet/minecraftforge/registries/RegistryObject;
    //   1631: invokevirtual get : ()Ljava/lang/Object;
    //   1634: checkcast net/minecraft/world/entity/EntityType
    //   1637: aload #28
    //   1639: aconst_null
    //   1640: aconst_null
    //   1641: dload #8
    //   1643: dload #10
    //   1645: dload #12
    //   1647: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1650: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1653: iconst_0
    //   1654: iconst_0
    //   1655: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1658: astore #29
    //   1660: aload #29
    //   1662: ifnull -> 2103
    //   1665: aload #29
    //   1667: aload_0
    //   1668: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1673: invokeinterface m_188501_ : ()F
    //   1678: ldc_w 360.0
    //   1681: fmul
    //   1682: invokevirtual m_146922_ : (F)V
    //   1685: aload #7
    //   1687: aload #29
    //   1689: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1692: aload #29
    //   1694: astore #30
    //   1696: aload #30
    //   1698: aload #7
    //   1700: invokevirtual m_146908_ : ()F
    //   1703: invokevirtual m_146922_ : (F)V
    //   1706: aload #30
    //   1708: aload #7
    //   1710: invokevirtual m_146909_ : ()F
    //   1713: invokevirtual m_146926_ : (F)V
    //   1716: aload #30
    //   1718: aload #30
    //   1720: invokevirtual m_146908_ : ()F
    //   1723: invokevirtual m_5618_ : (F)V
    //   1726: aload #30
    //   1728: aload #30
    //   1730: invokevirtual m_146908_ : ()F
    //   1733: invokevirtual m_5616_ : (F)V
    //   1736: aload #30
    //   1738: aload #30
    //   1740: invokevirtual m_146908_ : ()F
    //   1743: putfield f_19859_ : F
    //   1746: aload #30
    //   1748: aload #30
    //   1750: invokevirtual m_146909_ : ()F
    //   1753: putfield f_19860_ : F
    //   1756: aload #30
    //   1758: instanceof net/minecraft/world/entity/LivingEntity
    //   1761: ifeq -> 1791
    //   1764: aload #30
    //   1766: checkcast net/minecraft/world/entity/LivingEntity
    //   1769: astore #31
    //   1771: aload #31
    //   1773: aload #31
    //   1775: invokevirtual m_146908_ : ()F
    //   1778: putfield f_20884_ : F
    //   1781: aload #31
    //   1783: aload #31
    //   1785: invokevirtual m_146908_ : ()F
    //   1788: putfield f_20886_ : F
    //   1791: aload #29
    //   1793: instanceof net/minecraft/world/entity/LivingEntity
    //   1796: ifeq -> 1833
    //   1799: aload #29
    //   1801: checkcast net/minecraft/world/entity/LivingEntity
    //   1804: astore #30
    //   1806: aload #30
    //   1808: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1811: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1814: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1817: ifeq -> 1833
    //   1820: aload #30
    //   1822: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1825: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1828: dload #14
    //   1830: invokevirtual m_22100_ : (D)V
    //   1833: aload #29
    //   1835: instanceof net/minecraft/world/entity/LivingEntity
    //   1838: ifeq -> 1856
    //   1841: aload #29
    //   1843: checkcast net/minecraft/world/entity/LivingEntity
    //   1846: astore #30
    //   1848: aload #30
    //   1850: dload #14
    //   1852: d2f
    //   1853: invokevirtual m_21153_ : (F)V
    //   1856: aload #29
    //   1858: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1861: ldc_w 'x_power'
    //   1864: aload #7
    //   1866: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1869: ldc_w 'x_power'
    //   1872: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1875: ldc2_w 0.8
    //   1878: dmul
    //   1879: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1882: aload #29
    //   1884: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1887: ldc_w 'y_power'
    //   1890: aload #7
    //   1892: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1895: ldc_w 'y_power'
    //   1898: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1901: ldc2_w 0.8
    //   1904: dmul
    //   1905: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1908: aload #29
    //   1910: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1913: ldc_w 'z_power'
    //   1916: aload #7
    //   1918: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1921: ldc_w 'z_power'
    //   1924: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1927: ldc2_w 0.8
    //   1930: dmul
    //   1931: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1934: aload #29
    //   1936: new net/minecraft/world/phys/Vec3
    //   1939: dup
    //   1940: aload #7
    //   1942: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1945: ldc_w 'x_power'
    //   1948: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1951: ldc2_w 0.8
    //   1954: dmul
    //   1955: aload #7
    //   1957: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1960: ldc_w 'y_power'
    //   1963: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1966: ldc2_w 0.8
    //   1969: dmul
    //   1970: aload #7
    //   1972: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1975: ldc_w 'z_power'
    //   1978: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1981: ldc2_w 0.8
    //   1984: dmul
    //   1985: invokespecial <init> : (DDD)V
    //   1988: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1991: aload #29
    //   1993: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1996: ldc 'cnt6'
    //   1998: aload #7
    //   2000: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2003: ldc 'cnt6'
    //   2005: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2008: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2011: aload #29
    //   2013: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2016: ldc_w 'size'
    //   2019: ldc2_w 2.0
    //   2022: aload #7
    //   2024: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2027: ldc 'cnt6'
    //   2029: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2032: ldc2_w 0.2
    //   2035: dmul
    //   2036: dadd
    //   2037: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2040: aload #29
    //   2042: instanceof net/minecraft/world/entity/LivingEntity
    //   2045: ifeq -> 2095
    //   2048: aload #29
    //   2050: checkcast net/minecraft/world/entity/LivingEntity
    //   2053: astore #30
    //   2055: aload #30
    //   2057: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2060: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2063: invokevirtual get : ()Ljava/lang/Object;
    //   2066: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2069: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2072: ifeq -> 2095
    //   2075: aload #30
    //   2077: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2080: invokevirtual get : ()Ljava/lang/Object;
    //   2083: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2086: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2089: ldc2_w 0.2
    //   2092: invokevirtual m_22100_ : (D)V
    //   2095: aload #28
    //   2097: aload #29
    //   2099: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2102: pop
    //   2103: aload #7
    //   2105: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2108: ldc 'cnt1'
    //   2110: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2113: ldc2_w 12.0
    //   2116: dcmpl
    //   2117: iflt -> 2131
    //   2120: aload #7
    //   2122: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2125: ldc 'skill'
    //   2127: dconst_0
    //   2128: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2131: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #30	-> 0
    //   #31	-> 5
    //   #32	-> 6
    //   #33	-> 9
    //   #34	-> 12
    //   #35	-> 15
    //   #36	-> 18
    //   #37	-> 21
    //   #38	-> 24
    //   #39	-> 27
    //   #40	-> 30
    //   #41	-> 33
    //   #42	-> 36
    //   #43	-> 39
    //   #44	-> 61
    //   #45	-> 87
    //   #46	-> 108
    //   #47	-> 138
    //   #48	-> 164
    //   #50	-> 186
    //   #51	-> 196
    //   #52	-> 210
    //   #53	-> 221
    //   #54	-> 243
    //   #55	-> 274
    //   #56	-> 296
    //   #57	-> 313
    //   #58	-> 339
    //   #59	-> 375
    //   #60	-> 392
    //   #61	-> 405
    //   #62	-> 413
    //   #64	-> 455
    //   #68	-> 491
    //   #69	-> 508
    //   #70	-> 521
    //   #71	-> 529
    //   #73	-> 571
    //   #77	-> 607
    //   #78	-> 620
    //   #79	-> 646
    //   #80	-> 676
    //   #81	-> 687
    //   #82	-> 700
    //   #83	-> 737
    //   #84	-> 774
    //   #85	-> 809
    //   #86	-> 846
    //   #89	-> 857
    //   #90	-> 874
    //   #93	-> 885
    //   #94	-> 898
    //   #95	-> 924
    //   #96	-> 941
    //   #97	-> 954
    //   #99	-> 997
    //   #100	-> 1010
    //   #102	-> 1050
    //   #103	-> 1067
    //   #104	-> 1091
    //   #106	-> 1099
    //   #107	-> 1128
    //   #113	-> 1149
    //   #114	-> 1166
    //   #115	-> 1179
    //   #116	-> 1200
    //   #117	-> 1217
    //   #118	-> 1230
    //   #122	-> 1257
    //   #123	-> 1292
    //   #124	-> 1312
    //   #126	-> 1318
    //   #127	-> 1335
    //   #128	-> 1356
    //   #129	-> 1373
    //   #130	-> 1386
    //   #131	-> 1415
    //   #132	-> 1428
    //   #133	-> 1455
    //   #134	-> 1472
    //   #135	-> 1487
    //   #136	-> 1496
    //   #137	-> 1519
    //   #138	-> 1542
    //   #139	-> 1565
    //   #140	-> 1615
    //   #141	-> 1628
    //   #142	-> 1660
    //   #143	-> 1665
    //   #144	-> 1685
    //   #146	-> 1692
    //   #147	-> 1696
    //   #148	-> 1706
    //   #149	-> 1716
    //   #150	-> 1726
    //   #151	-> 1736
    //   #152	-> 1746
    //   #153	-> 1756
    //   #154	-> 1771
    //   #155	-> 1781
    //   #158	-> 1791
    //   #159	-> 1820
    //   #160	-> 1833
    //   #161	-> 1848
    //   #162	-> 1856
    //   #163	-> 1882
    //   #164	-> 1908
    //   #165	-> 1934
    //   #166	-> 1991
    //   #167	-> 2011
    //   #168	-> 2040
    //   #169	-> 2075
    //   #170	-> 2095
    //   #174	-> 2103
    //   #175	-> 2120
    //   #178	-> 2131
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   76	32	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   123	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   153	33	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   328	47	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   405	86	28	_level	Lnet/minecraft/world/level/Level;
    //   521	86	28	_level	Lnet/minecraft/world/level/Level;
    //   620	26	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   661	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   715	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   752	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   789	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   824	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   954	40	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1010	40	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1128	21	28	_setval	D
    //   1192	25	28	_level	Lnet/minecraft/world/level/Level;
    //   1230	27	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1272	40	28	_livingEntity51	Lnet/minecraft/world/entity/LivingEntity;
    //   1348	25	28	_level	Lnet/minecraft/world/level/Level;
    //   1386	29	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1428	27	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1487	9	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1582	25	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1771	20	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1696	95	30	_ent	Lnet/minecraft/world/entity/Entity;
    //   1806	27	30	_livingEntity71	Lnet/minecraft/world/entity/LivingEntity;
    //   1848	8	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2055	40	30	_livingEntity95	Lnet/minecraft/world/entity/LivingEntity;
    //   1660	443	29	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1628	475	28	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	2132	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2132	1	x	D
    //   0	2132	3	y	D
    //   0	2132	5	z	D
    //   0	2132	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2123	8	x_pos	D
    //   12	2120	10	y_pos	D
    //   15	2117	12	z_pos	D
    //   18	2114	14	HP	D
    //   21	2111	16	yaw	D
    //   24	2108	18	pitch	D
    //   27	2105	20	size	D
    //   30	2102	22	dis	D
    //   33	2099	24	picth	D
    //   36	2096	26	logic_a	Z
    //   39	2093	27	logic_b	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueBodyRepelSingleProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */