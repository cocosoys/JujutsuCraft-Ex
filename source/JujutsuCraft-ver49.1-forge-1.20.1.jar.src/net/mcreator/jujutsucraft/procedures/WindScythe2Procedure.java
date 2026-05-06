package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class WindScythe2Procedure {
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
    //   33: dconst_0
    //   34: dstore #26
    //   36: aload #7
    //   38: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   41: ldc 'cnt1'
    //   43: aload #7
    //   45: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   48: ldc 'cnt1'
    //   50: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   53: dconst_1
    //   54: dadd
    //   55: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   58: aload #7
    //   60: invokevirtual m_146908_ : ()F
    //   63: ldc 90.0
    //   65: fadd
    //   66: f2d
    //   67: invokestatic toRadians : (D)D
    //   70: dstore #26
    //   72: aload #7
    //   74: invokevirtual m_146909_ : ()F
    //   77: f2d
    //   78: invokestatic toRadians : (D)D
    //   81: dstore #12
    //   83: aload #7
    //   85: invokevirtual m_20185_ : ()D
    //   88: dload #26
    //   90: invokestatic cos : (D)D
    //   93: dload #12
    //   95: invokestatic cos : (D)D
    //   98: dmul
    //   99: fconst_1
    //   100: aload #7
    //   102: invokevirtual m_20205_ : ()F
    //   105: fadd
    //   106: f2d
    //   107: dmul
    //   108: dadd
    //   109: dstore #18
    //   111: aload #7
    //   113: invokevirtual m_20186_ : ()D
    //   116: aload #7
    //   118: invokevirtual m_20206_ : ()F
    //   121: f2d
    //   122: ldc2_w 0.6
    //   125: dmul
    //   126: dadd
    //   127: dload #12
    //   129: invokestatic sin : (D)D
    //   132: ldc2_w -1.0
    //   135: dmul
    //   136: fconst_1
    //   137: aload #7
    //   139: invokevirtual m_20205_ : ()F
    //   142: fadd
    //   143: f2d
    //   144: dmul
    //   145: dadd
    //   146: dstore #20
    //   148: aload #7
    //   150: invokevirtual m_20189_ : ()D
    //   153: dload #26
    //   155: invokestatic sin : (D)D
    //   158: dload #12
    //   160: invokestatic cos : (D)D
    //   163: dmul
    //   164: fconst_1
    //   165: aload #7
    //   167: invokevirtual m_20205_ : ()F
    //   170: fadd
    //   171: f2d
    //   172: dmul
    //   173: dadd
    //   174: dstore #22
    //   176: dconst_1
    //   177: aload #7
    //   179: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   182: ldc 'cnt6'
    //   184: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   187: ldc2_w 0.1
    //   190: dmul
    //   191: dadd
    //   192: dstore #10
    //   194: aload #7
    //   196: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   199: dstore #16
    //   201: aload #7
    //   203: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   206: ldc 'cnt1'
    //   208: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   211: ldc2_w 10.0
    //   214: dcmpg
    //   215: ifge -> 1210
    //   218: aload #7
    //   220: instanceof net/minecraft/world/entity/LivingEntity
    //   223: ifeq -> 280
    //   226: aload #7
    //   228: checkcast net/minecraft/world/entity/LivingEntity
    //   231: astore #28
    //   233: aload #28
    //   235: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   238: invokevirtual m_5776_ : ()Z
    //   241: ifne -> 280
    //   244: aload #28
    //   246: new net/minecraft/world/effect/MobEffectInstance
    //   249: dup
    //   250: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   253: invokevirtual get : ()Ljava/lang/Object;
    //   256: checkcast net/minecraft/world/effect/MobEffect
    //   259: aload #7
    //   261: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   264: ldc 'COOLDOWN_TICKS'
    //   266: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   269: d2i
    //   270: iconst_0
    //   271: iconst_0
    //   272: iconst_0
    //   273: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   276: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   279: pop
    //   280: aload_0
    //   281: dconst_1
    //   282: dload #16
    //   284: dmul
    //   285: ldc2_w 90.0
    //   288: ldc2_w 0.5
    //   291: dload #16
    //   293: dmul
    //   294: ldc2_w 0.75
    //   297: dload #16
    //   299: dmul
    //   300: dconst_1
    //   301: dload #16
    //   303: dmul
    //   304: aload #7
    //   306: invokevirtual m_20185_ : ()D
    //   309: aload #7
    //   311: invokevirtual m_20185_ : ()D
    //   314: aload #7
    //   316: invokevirtual m_20186_ : ()D
    //   319: aload #7
    //   321: invokevirtual m_20186_ : ()D
    //   324: invokestatic random : ()D
    //   327: dload #16
    //   329: dmul
    //   330: dadd
    //   331: dconst_0
    //   332: aload #7
    //   334: invokevirtual m_20189_ : ()D
    //   337: aload #7
    //   339: invokevirtual m_20189_ : ()D
    //   342: ldc 'cloud'
    //   344: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   347: aload_0
    //   348: dconst_1
    //   349: dload #16
    //   351: dmul
    //   352: ldc2_w 90.0
    //   355: dconst_0
    //   356: dload #16
    //   358: dmul
    //   359: ldc2_w 4.0
    //   362: dload #16
    //   364: dmul
    //   365: dconst_1
    //   366: dload #16
    //   368: dmul
    //   369: aload #7
    //   371: invokevirtual m_20185_ : ()D
    //   374: aload #7
    //   376: invokevirtual m_20185_ : ()D
    //   379: aload #7
    //   381: invokevirtual m_20186_ : ()D
    //   384: aload #7
    //   386: invokevirtual m_20186_ : ()D
    //   389: invokestatic random : ()D
    //   392: dload #16
    //   394: dmul
    //   395: dadd
    //   396: dconst_0
    //   397: aload #7
    //   399: invokevirtual m_20189_ : ()D
    //   402: aload #7
    //   404: invokevirtual m_20189_ : ()D
    //   407: ldc 'cloud'
    //   409: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   412: aload #7
    //   414: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   417: ldc 'cnt1'
    //   419: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   422: dconst_1
    //   423: dcmpl
    //   424: ifne -> 526
    //   427: aload_0
    //   428: instanceof net/minecraft/world/level/Level
    //   431: ifeq -> 526
    //   434: aload_0
    //   435: checkcast net/minecraft/world/level/Level
    //   438: astore #28
    //   440: aload #28
    //   442: invokevirtual m_5776_ : ()Z
    //   445: ifne -> 490
    //   448: aload #28
    //   450: aconst_null
    //   451: dload_1
    //   452: dload_3
    //   453: dload #5
    //   455: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   458: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   461: new net/minecraft/resources/ResourceLocation
    //   464: dup
    //   465: ldc 'entity.wither.shoot'
    //   467: invokespecial <init> : (Ljava/lang/String;)V
    //   470: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   475: checkcast net/minecraft/sounds/SoundEvent
    //   478: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   481: fconst_2
    //   482: ldc 0.9
    //   484: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   487: goto -> 526
    //   490: aload #28
    //   492: dload_1
    //   493: dload_3
    //   494: dload #5
    //   496: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   499: new net/minecraft/resources/ResourceLocation
    //   502: dup
    //   503: ldc 'entity.wither.shoot'
    //   505: invokespecial <init> : (Ljava/lang/String;)V
    //   508: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   513: checkcast net/minecraft/sounds/SoundEvent
    //   516: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   519: fconst_2
    //   520: ldc 0.9
    //   522: iconst_0
    //   523: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   526: aload #7
    //   528: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   531: ldc 'cnt6'
    //   533: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   536: ldc2_w 5.0
    //   539: dcmpl
    //   540: iflt -> 553
    //   543: aload_0
    //   544: aload #7
    //   546: dconst_1
    //   547: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   550: goto -> 560
    //   553: aload_0
    //   554: aload #7
    //   556: dconst_0
    //   557: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   560: aload #7
    //   562: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   565: ldc 'cnt1'
    //   567: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   570: ldc2_w 8.0
    //   573: dcmpl
    //   574: iflt -> 963
    //   577: aload #7
    //   579: instanceof net/minecraft/world/entity/Mob
    //   582: ifeq -> 600
    //   585: aload #7
    //   587: checkcast net/minecraft/world/entity/Mob
    //   590: astore #28
    //   592: aload #28
    //   594: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   597: goto -> 601
    //   600: aconst_null
    //   601: instanceof net/minecraft/world/entity/LivingEntity
    //   604: ifeq -> 815
    //   607: aload #7
    //   609: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   612: ldc 'PRESS_Z'
    //   614: iconst_0
    //   615: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   618: aload #7
    //   620: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   623: ldc2_w 8.0
    //   626: dcmpl
    //   627: ifle -> 787
    //   630: aload #7
    //   632: instanceof net/minecraft/world/entity/Mob
    //   635: ifeq -> 653
    //   638: aload #7
    //   640: checkcast net/minecraft/world/entity/Mob
    //   643: astore #29
    //   645: aload #29
    //   647: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   650: goto -> 654
    //   653: aconst_null
    //   654: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   657: ldc 'skill'
    //   659: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   662: dconst_0
    //   663: dcmpl
    //   664: ifeq -> 776
    //   667: aload #7
    //   669: instanceof net/minecraft/world/entity/Mob
    //   672: ifeq -> 690
    //   675: aload #7
    //   677: checkcast net/minecraft/world/entity/Mob
    //   680: astore #30
    //   682: aload #30
    //   684: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   687: goto -> 691
    //   690: aconst_null
    //   691: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   694: ldc 'skill'
    //   696: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   699: dconst_0
    //   700: dcmpl
    //   701: ifeq -> 739
    //   704: aload #7
    //   706: instanceof net/minecraft/world/entity/Mob
    //   709: ifeq -> 727
    //   712: aload #7
    //   714: checkcast net/minecraft/world/entity/Mob
    //   717: astore #31
    //   719: aload #31
    //   721: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   724: goto -> 728
    //   727: aconst_null
    //   728: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   731: ldc 'attack'
    //   733: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   736: ifne -> 776
    //   739: aload #7
    //   741: instanceof net/minecraft/world/entity/Mob
    //   744: ifeq -> 762
    //   747: aload #7
    //   749: checkcast net/minecraft/world/entity/Mob
    //   752: astore #32
    //   754: aload #32
    //   756: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   759: goto -> 763
    //   762: aconst_null
    //   763: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   766: ldc 'Damage'
    //   768: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   771: dconst_0
    //   772: dcmpl
    //   773: ifne -> 787
    //   776: aload #7
    //   778: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   781: ldc 'PRESS_Z'
    //   783: iconst_1
    //   784: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   787: aload #7
    //   789: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   792: ldc 'cnt6'
    //   794: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   797: ldc2_w 5.0
    //   800: dcmpl
    //   801: iflt -> 815
    //   804: aload #7
    //   806: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   809: ldc 'PRESS_Z'
    //   811: iconst_0
    //   812: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   815: aload #7
    //   817: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   820: ldc 'PRESS_Z'
    //   822: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   825: ifeq -> 963
    //   828: aload #7
    //   830: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   833: ldc 'cnt1'
    //   835: aload #7
    //   837: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   840: ldc 'cnt1'
    //   842: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   845: ldc2_w 8.0
    //   848: invokestatic min : (DD)D
    //   851: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   854: aload #7
    //   856: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   859: ldc 'cnt6'
    //   861: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   864: ldc2_w 5.0
    //   867: dcmpg
    //   868: ifge -> 963
    //   871: aload #7
    //   873: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   876: ldc 'cnt6'
    //   878: aload #7
    //   880: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   883: ldc 'cnt6'
    //   885: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   888: ldc2_w 0.1
    //   891: dadd
    //   892: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   895: aload #7
    //   897: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   900: ldc 'cnt6'
    //   902: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   905: ldc2_w 5.0
    //   908: dcmpl
    //   909: iflt -> 963
    //   912: aload #7
    //   914: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   917: ldc 'cnt6'
    //   919: ldc2_w 5.0
    //   922: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   925: aload_0
    //   926: instanceof net/minecraft/world/level/Level
    //   929: ifeq -> 963
    //   932: aload_0
    //   933: checkcast net/minecraft/world/level/Level
    //   936: astore #28
    //   938: aload #28
    //   940: invokevirtual m_5776_ : ()Z
    //   943: ifne -> 963
    //   946: aload #28
    //   948: aconst_null
    //   949: dload #18
    //   951: dload #20
    //   953: dload #22
    //   955: fconst_0
    //   956: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   959: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   962: pop
    //   963: aload #7
    //   965: instanceof net/minecraft/world/entity/Mob
    //   968: ifeq -> 986
    //   971: aload #7
    //   973: checkcast net/minecraft/world/entity/Mob
    //   976: astore #28
    //   978: aload #28
    //   980: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   983: goto -> 987
    //   986: aconst_null
    //   987: instanceof net/minecraft/world/entity/LivingEntity
    //   990: ifeq -> 2840
    //   993: aload #7
    //   995: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   998: ldc 'cnt1'
    //   1000: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1003: ldc2_w 5.0
    //   1006: dcmpg
    //   1007: iflt -> 1044
    //   1010: aload #7
    //   1012: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1015: ldc 'cnt1'
    //   1017: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1020: ldc2_w 5.0
    //   1023: dcmpl
    //   1024: iflt -> 2840
    //   1027: aload #7
    //   1029: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1032: ldc 'cnt6'
    //   1034: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1037: ldc2_w 4.0
    //   1040: dcmpg
    //   1041: ifge -> 2840
    //   1044: aload #7
    //   1046: instanceof net/minecraft/world/entity/Mob
    //   1049: ifeq -> 1067
    //   1052: aload #7
    //   1054: checkcast net/minecraft/world/entity/Mob
    //   1057: astore #29
    //   1059: aload #29
    //   1061: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1064: goto -> 1068
    //   1067: aconst_null
    //   1068: invokevirtual m_20185_ : ()D
    //   1071: dstore #18
    //   1073: aload #7
    //   1075: instanceof net/minecraft/world/entity/Mob
    //   1078: ifeq -> 1096
    //   1081: aload #7
    //   1083: checkcast net/minecraft/world/entity/Mob
    //   1086: astore #30
    //   1088: aload #30
    //   1090: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1093: goto -> 1097
    //   1096: aconst_null
    //   1097: invokevirtual m_20186_ : ()D
    //   1100: aload #7
    //   1102: instanceof net/minecraft/world/entity/Mob
    //   1105: ifeq -> 1123
    //   1108: aload #7
    //   1110: checkcast net/minecraft/world/entity/Mob
    //   1113: astore #29
    //   1115: aload #29
    //   1117: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1120: goto -> 1124
    //   1123: aconst_null
    //   1124: invokevirtual m_20206_ : ()F
    //   1127: f2d
    //   1128: ldc2_w 0.5
    //   1131: dmul
    //   1132: dadd
    //   1133: dstore #20
    //   1135: aload #7
    //   1137: instanceof net/minecraft/world/entity/Mob
    //   1140: ifeq -> 1158
    //   1143: aload #7
    //   1145: checkcast net/minecraft/world/entity/Mob
    //   1148: astore #29
    //   1150: aload #29
    //   1152: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1155: goto -> 1159
    //   1158: aconst_null
    //   1159: invokevirtual m_20189_ : ()D
    //   1162: dstore #22
    //   1164: dload #18
    //   1166: dload #20
    //   1168: dload #22
    //   1170: aload #7
    //   1172: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1175: aload #7
    //   1177: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1180: ldc 'yaw'
    //   1182: aload #7
    //   1184: invokevirtual m_146908_ : ()F
    //   1187: f2d
    //   1188: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1191: aload #7
    //   1193: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1196: ldc 'pitch'
    //   1198: aload #7
    //   1200: invokevirtual m_146909_ : ()F
    //   1203: f2d
    //   1204: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1207: goto -> 2840
    //   1210: aload #7
    //   1212: instanceof net/minecraft/world/entity/Mob
    //   1215: ifeq -> 1233
    //   1218: aload #7
    //   1220: checkcast net/minecraft/world/entity/Mob
    //   1223: astore #28
    //   1225: aload #28
    //   1227: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1230: goto -> 1234
    //   1233: aconst_null
    //   1234: instanceof net/minecraft/world/entity/LivingEntity
    //   1237: ifeq -> 1351
    //   1240: aload #7
    //   1242: astore #29
    //   1244: aload #29
    //   1246: aload #7
    //   1248: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1251: ldc 'yaw'
    //   1253: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1256: d2f
    //   1257: invokevirtual m_146922_ : (F)V
    //   1260: aload #29
    //   1262: aload #7
    //   1264: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1267: ldc 'pitch'
    //   1269: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1272: d2f
    //   1273: invokevirtual m_146926_ : (F)V
    //   1276: aload #29
    //   1278: aload #29
    //   1280: invokevirtual m_146908_ : ()F
    //   1283: invokevirtual m_5618_ : (F)V
    //   1286: aload #29
    //   1288: aload #29
    //   1290: invokevirtual m_146908_ : ()F
    //   1293: invokevirtual m_5616_ : (F)V
    //   1296: aload #29
    //   1298: aload #29
    //   1300: invokevirtual m_146908_ : ()F
    //   1303: putfield f_19859_ : F
    //   1306: aload #29
    //   1308: aload #29
    //   1310: invokevirtual m_146909_ : ()F
    //   1313: putfield f_19860_ : F
    //   1316: aload #29
    //   1318: instanceof net/minecraft/world/entity/LivingEntity
    //   1321: ifeq -> 1351
    //   1324: aload #29
    //   1326: checkcast net/minecraft/world/entity/LivingEntity
    //   1329: astore #30
    //   1331: aload #30
    //   1333: aload #30
    //   1335: invokevirtual m_146908_ : ()F
    //   1338: putfield f_20884_ : F
    //   1341: aload #30
    //   1343: aload #30
    //   1345: invokevirtual m_146908_ : ()F
    //   1348: putfield f_20886_ : F
    //   1351: aload #7
    //   1353: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1356: ldc_w 'cnt3'
    //   1359: aload #7
    //   1361: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1364: ldc_w 'cnt3'
    //   1367: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1370: dconst_1
    //   1371: dadd
    //   1372: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1375: aload #7
    //   1377: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1380: ldc_w 'cnt4'
    //   1383: aload #7
    //   1385: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1388: ldc_w 'cnt4'
    //   1391: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1394: dconst_1
    //   1395: dadd
    //   1396: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1399: aload #7
    //   1401: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1404: ldc_w 'cnt3'
    //   1407: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1410: dconst_1
    //   1411: dcmpl
    //   1412: ifne -> 1566
    //   1415: aload #7
    //   1417: instanceof net/minecraft/world/entity/LivingEntity
    //   1420: ifeq -> 1470
    //   1423: aload #7
    //   1425: checkcast net/minecraft/world/entity/LivingEntity
    //   1428: astore #28
    //   1430: aload #28
    //   1432: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1435: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1438: invokevirtual get : ()Ljava/lang/Object;
    //   1441: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1444: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1447: ifeq -> 1470
    //   1450: aload #28
    //   1452: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1455: invokevirtual get : ()Ljava/lang/Object;
    //   1458: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1461: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1464: ldc2_w -6.0
    //   1467: invokevirtual m_22100_ : (D)V
    //   1470: aload_0
    //   1471: aload #7
    //   1473: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1476: aload #7
    //   1478: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   1481: instanceof net/mcreator/jujutsucraft/entity/EntityBroomEntity
    //   1484: ifeq -> 1542
    //   1487: aload #7
    //   1489: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   1492: instanceof net/mcreator/jujutsucraft/entity/EntityBroomEntity
    //   1495: ifeq -> 1508
    //   1498: aload #7
    //   1500: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   1503: ldc 'attack'
    //   1505: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   1508: aload #7
    //   1510: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   1513: astore #29
    //   1515: aload #29
    //   1517: instanceof net/minecraft/world/entity/LivingEntity
    //   1520: ifeq -> 1539
    //   1523: aload #29
    //   1525: checkcast net/minecraft/world/entity/LivingEntity
    //   1528: astore #28
    //   1530: aload #28
    //   1532: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1535: iconst_1
    //   1536: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1539: goto -> 1566
    //   1542: aload #7
    //   1544: instanceof net/minecraft/world/entity/LivingEntity
    //   1547: ifeq -> 1566
    //   1550: aload #7
    //   1552: checkcast net/minecraft/world/entity/LivingEntity
    //   1555: astore #28
    //   1557: aload #28
    //   1559: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1562: iconst_1
    //   1563: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1566: aload #7
    //   1568: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1571: ldc_w 'cnt3'
    //   1574: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1577: ldc2_w 10.0
    //   1580: dcmpg
    //   1581: ifgt -> 2811
    //   1584: aload #7
    //   1586: invokevirtual m_146908_ : ()F
    //   1589: f2d
    //   1590: dstore #26
    //   1592: aload #7
    //   1594: invokevirtual m_146909_ : ()F
    //   1597: f2d
    //   1598: dstore #24
    //   1600: aload #7
    //   1602: astore #28
    //   1604: aload #28
    //   1606: dload #26
    //   1608: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1611: ldc2_w -11.25
    //   1614: ldc2_w 11.25
    //   1617: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1620: dadd
    //   1621: d2f
    //   1622: invokevirtual m_146922_ : (F)V
    //   1625: aload #28
    //   1627: dload #24
    //   1629: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1632: ldc2_w -11.25
    //   1635: ldc2_w 11.25
    //   1638: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1641: dadd
    //   1642: d2f
    //   1643: invokevirtual m_146926_ : (F)V
    //   1646: aload #28
    //   1648: aload #28
    //   1650: invokevirtual m_146908_ : ()F
    //   1653: invokevirtual m_5618_ : (F)V
    //   1656: aload #28
    //   1658: aload #28
    //   1660: invokevirtual m_146908_ : ()F
    //   1663: invokevirtual m_5616_ : (F)V
    //   1666: aload #28
    //   1668: aload #28
    //   1670: invokevirtual m_146908_ : ()F
    //   1673: putfield f_19859_ : F
    //   1676: aload #28
    //   1678: aload #28
    //   1680: invokevirtual m_146909_ : ()F
    //   1683: putfield f_19860_ : F
    //   1686: aload #28
    //   1688: instanceof net/minecraft/world/entity/LivingEntity
    //   1691: ifeq -> 1721
    //   1694: aload #28
    //   1696: checkcast net/minecraft/world/entity/LivingEntity
    //   1699: astore #29
    //   1701: aload #29
    //   1703: aload #29
    //   1705: invokevirtual m_146908_ : ()F
    //   1708: putfield f_20884_ : F
    //   1711: aload #29
    //   1713: aload #29
    //   1715: invokevirtual m_146908_ : ()F
    //   1718: putfield f_20886_ : F
    //   1721: aload #7
    //   1723: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1726: ldc 'cnt6'
    //   1728: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1731: dstore #8
    //   1733: bipush #20
    //   1735: aload #7
    //   1737: instanceof net/minecraft/world/entity/LivingEntity
    //   1740: ifeq -> 1775
    //   1743: aload #7
    //   1745: checkcast net/minecraft/world/entity/LivingEntity
    //   1748: astore #28
    //   1750: aload #28
    //   1752: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1755: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1758: ifeq -> 1775
    //   1761: aload #28
    //   1763: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1766: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1769: invokevirtual m_19564_ : ()I
    //   1772: goto -> 1776
    //   1775: iconst_0
    //   1776: iconst_5
    //   1777: imul
    //   1778: iadd
    //   1779: i2d
    //   1780: dstore #14
    //   1782: aload_0
    //   1783: instanceof net/minecraft/server/level/ServerLevel
    //   1786: ifeq -> 1848
    //   1789: aload_0
    //   1790: checkcast net/minecraft/server/level/ServerLevel
    //   1793: astore #28
    //   1795: aload #28
    //   1797: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1800: dload #18
    //   1802: dload #20
    //   1804: dload #22
    //   1806: dload #8
    //   1808: ldc2_w 5.0
    //   1811: dmul
    //   1812: d2i
    //   1813: ldc2_w 0.1
    //   1816: dload #8
    //   1818: ldc2_w 0.2
    //   1821: dmul
    //   1822: dadd
    //   1823: ldc2_w 0.1
    //   1826: dload #8
    //   1828: ldc2_w 0.2
    //   1831: dmul
    //   1832: dadd
    //   1833: ldc2_w 0.1
    //   1836: dload #8
    //   1838: ldc2_w 0.2
    //   1841: dmul
    //   1842: dadd
    //   1843: dconst_1
    //   1844: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1847: pop
    //   1848: aload_0
    //   1849: instanceof net/minecraft/world/level/Level
    //   1852: ifeq -> 1953
    //   1855: aload_0
    //   1856: checkcast net/minecraft/world/level/Level
    //   1859: astore #28
    //   1861: aload #28
    //   1863: invokevirtual m_5776_ : ()Z
    //   1866: ifne -> 1914
    //   1869: aload #28
    //   1871: aconst_null
    //   1872: dload_1
    //   1873: dload_3
    //   1874: dload #5
    //   1876: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1879: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1882: new net/minecraft/resources/ResourceLocation
    //   1885: dup
    //   1886: ldc 'entity.wither.shoot'
    //   1888: invokespecial <init> : (Ljava/lang/String;)V
    //   1891: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1896: checkcast net/minecraft/sounds/SoundEvent
    //   1899: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1902: ldc_w 1.2
    //   1905: ldc_w 1.2
    //   1908: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1911: goto -> 1953
    //   1914: aload #28
    //   1916: dload_1
    //   1917: dload_3
    //   1918: dload #5
    //   1920: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1923: new net/minecraft/resources/ResourceLocation
    //   1926: dup
    //   1927: ldc 'entity.wither.shoot'
    //   1929: invokespecial <init> : (Ljava/lang/String;)V
    //   1932: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1937: checkcast net/minecraft/sounds/SoundEvent
    //   1940: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1943: ldc_w 1.2
    //   1946: ldc_w 1.2
    //   1949: iconst_0
    //   1950: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1953: aload_0
    //   1954: instanceof net/minecraft/world/level/Level
    //   1957: ifeq -> 2060
    //   1960: aload_0
    //   1961: checkcast net/minecraft/world/level/Level
    //   1964: astore #28
    //   1966: aload #28
    //   1968: invokevirtual m_5776_ : ()Z
    //   1971: ifne -> 2020
    //   1974: aload #28
    //   1976: aconst_null
    //   1977: dload_1
    //   1978: dload_3
    //   1979: dload #5
    //   1981: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1984: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1987: new net/minecraft/resources/ResourceLocation
    //   1990: dup
    //   1991: ldc_w 'entity.player.attack.sweep'
    //   1994: invokespecial <init> : (Ljava/lang/String;)V
    //   1997: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2002: checkcast net/minecraft/sounds/SoundEvent
    //   2005: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2008: ldc_w 1.2
    //   2011: ldc_w 1.2
    //   2014: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2017: goto -> 2060
    //   2020: aload #28
    //   2022: dload_1
    //   2023: dload_3
    //   2024: dload #5
    //   2026: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2029: new net/minecraft/resources/ResourceLocation
    //   2032: dup
    //   2033: ldc_w 'entity.player.attack.sweep'
    //   2036: invokespecial <init> : (Ljava/lang/String;)V
    //   2039: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2044: checkcast net/minecraft/sounds/SoundEvent
    //   2047: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2050: ldc_w 1.2
    //   2053: ldc_w 1.2
    //   2056: iconst_0
    //   2057: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2060: aload_0
    //   2061: instanceof net/minecraft/server/level/ServerLevel
    //   2064: ifeq -> 2646
    //   2067: aload_0
    //   2068: checkcast net/minecraft/server/level/ServerLevel
    //   2071: astore #28
    //   2073: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_SLASH : Lnet/minecraftforge/registries/RegistryObject;
    //   2076: invokevirtual get : ()Ljava/lang/Object;
    //   2079: checkcast net/minecraft/world/entity/EntityType
    //   2082: aload #28
    //   2084: aconst_null
    //   2085: aconst_null
    //   2086: dload #18
    //   2088: dload #20
    //   2090: dload #22
    //   2092: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2095: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   2098: iconst_0
    //   2099: iconst_0
    //   2100: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   2103: astore #29
    //   2105: aload #29
    //   2107: ifnull -> 2646
    //   2110: aload #29
    //   2112: aload_0
    //   2113: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   2118: invokeinterface m_188501_ : ()F
    //   2123: ldc_w 360.0
    //   2126: fmul
    //   2127: invokevirtual m_146922_ : (F)V
    //   2130: aload #7
    //   2132: aload #29
    //   2134: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   2137: aload #29
    //   2139: astore #30
    //   2141: aload #30
    //   2143: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2146: invokevirtual m_5776_ : ()Z
    //   2149: ifne -> 2244
    //   2152: aload #30
    //   2154: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2157: ifnull -> 2244
    //   2160: aload #30
    //   2162: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2165: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2168: new net/minecraft/commands/CommandSourceStack
    //   2171: dup
    //   2172: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2175: aload #30
    //   2177: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2180: aload #30
    //   2182: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2185: aload #30
    //   2187: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2190: instanceof net/minecraft/server/level/ServerLevel
    //   2193: ifeq -> 2207
    //   2196: aload #30
    //   2198: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2201: checkcast net/minecraft/server/level/ServerLevel
    //   2204: goto -> 2208
    //   2207: aconst_null
    //   2208: iconst_4
    //   2209: aload #30
    //   2211: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2214: invokeinterface getString : ()Ljava/lang/String;
    //   2219: aload #30
    //   2221: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2224: aload #30
    //   2226: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2229: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2232: aload #30
    //   2234: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2237: ldc_w 'data merge entity @s {NoAI:1b}'
    //   2240: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2243: pop
    //   2244: aload #29
    //   2246: astore #30
    //   2248: aload #30
    //   2250: aload #7
    //   2252: invokevirtual m_146908_ : ()F
    //   2255: invokevirtual m_146922_ : (F)V
    //   2258: aload #30
    //   2260: aload #7
    //   2262: invokevirtual m_146909_ : ()F
    //   2265: invokevirtual m_146926_ : (F)V
    //   2268: aload #30
    //   2270: aload #30
    //   2272: invokevirtual m_146908_ : ()F
    //   2275: invokevirtual m_5618_ : (F)V
    //   2278: aload #30
    //   2280: aload #30
    //   2282: invokevirtual m_146908_ : ()F
    //   2285: invokevirtual m_5616_ : (F)V
    //   2288: aload #30
    //   2290: aload #30
    //   2292: invokevirtual m_146908_ : ()F
    //   2295: putfield f_19859_ : F
    //   2298: aload #30
    //   2300: aload #30
    //   2302: invokevirtual m_146909_ : ()F
    //   2305: putfield f_19860_ : F
    //   2308: aload #30
    //   2310: instanceof net/minecraft/world/entity/LivingEntity
    //   2313: ifeq -> 2343
    //   2316: aload #30
    //   2318: checkcast net/minecraft/world/entity/LivingEntity
    //   2321: astore #31
    //   2323: aload #31
    //   2325: aload #31
    //   2327: invokevirtual m_146908_ : ()F
    //   2330: putfield f_20884_ : F
    //   2333: aload #31
    //   2335: aload #31
    //   2337: invokevirtual m_146908_ : ()F
    //   2340: putfield f_20886_ : F
    //   2343: aload #29
    //   2345: instanceof net/minecraft/world/entity/LivingEntity
    //   2348: ifeq -> 2385
    //   2351: aload #29
    //   2353: checkcast net/minecraft/world/entity/LivingEntity
    //   2356: astore #30
    //   2358: aload #30
    //   2360: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2363: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2366: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2369: ifeq -> 2385
    //   2372: aload #30
    //   2374: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2377: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2380: dload #14
    //   2382: invokevirtual m_22100_ : (D)V
    //   2385: aload #29
    //   2387: instanceof net/minecraft/world/entity/LivingEntity
    //   2390: ifeq -> 2408
    //   2393: aload #29
    //   2395: checkcast net/minecraft/world/entity/LivingEntity
    //   2398: astore #30
    //   2400: aload #30
    //   2402: dload #14
    //   2404: d2f
    //   2405: invokevirtual m_21153_ : (F)V
    //   2408: aload #29
    //   2410: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2413: ldc 'cnt6'
    //   2415: aload #7
    //   2417: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2420: ldc 'cnt6'
    //   2422: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2425: dconst_0
    //   2426: dadd
    //   2427: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2430: aload #29
    //   2432: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2435: ldc_w 'x_power'
    //   2438: aload #7
    //   2440: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2443: getfield f_82479_ : D
    //   2446: ldc2_w 6.0
    //   2449: dmul
    //   2450: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2453: aload #29
    //   2455: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2458: ldc_w 'y_power'
    //   2461: aload #7
    //   2463: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2466: getfield f_82480_ : D
    //   2469: ldc2_w 6.0
    //   2472: dmul
    //   2473: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2476: aload #29
    //   2478: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2481: ldc_w 'z_power'
    //   2484: aload #7
    //   2486: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2489: getfield f_82481_ : D
    //   2492: ldc2_w 6.0
    //   2495: dmul
    //   2496: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2499: aload #29
    //   2501: new net/minecraft/world/phys/Vec3
    //   2504: dup
    //   2505: aload #7
    //   2507: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2510: getfield f_82479_ : D
    //   2513: ldc2_w 6.0
    //   2516: dmul
    //   2517: aload #7
    //   2519: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2522: getfield f_82480_ : D
    //   2525: ldc2_w 6.0
    //   2528: dmul
    //   2529: aload #7
    //   2531: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2534: getfield f_82481_ : D
    //   2537: ldc2_w 6.0
    //   2540: dmul
    //   2541: invokespecial <init> : (DDD)V
    //   2544: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2547: aload #29
    //   2549: instanceof net/minecraft/world/entity/LivingEntity
    //   2552: ifeq -> 2608
    //   2555: aload #29
    //   2557: checkcast net/minecraft/world/entity/LivingEntity
    //   2560: astore #30
    //   2562: aload #30
    //   2564: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2567: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2570: invokevirtual get : ()Ljava/lang/Object;
    //   2573: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2576: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2579: ifeq -> 2608
    //   2582: aload #30
    //   2584: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2587: invokevirtual get : ()Ljava/lang/Object;
    //   2590: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2593: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2596: ldc2_w 1.5
    //   2599: dload #10
    //   2601: dmul
    //   2602: dload #16
    //   2604: dmul
    //   2605: invokevirtual m_22100_ : (D)V
    //   2608: aload #29
    //   2610: instanceof net/mcreator/jujutsucraft/entity/EntitySlashEntity
    //   2613: ifeq -> 2638
    //   2616: aload #29
    //   2618: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2621: iconst_1
    //   2622: iconst_5
    //   2623: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
    //   2626: i2f
    //   2627: invokestatic round : (F)I
    //   2630: <illegal opcode> makeConcatWithConstants : (I)Ljava/lang/String;
    //   2635: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   2638: aload #28
    //   2640: aload #29
    //   2642: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2645: pop
    //   2646: aload #7
    //   2648: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2651: ldc 'Damage'
    //   2653: ldc2_w 9.0
    //   2656: dconst_1
    //   2657: aload #7
    //   2659: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2662: ldc 'cnt6'
    //   2664: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2667: ldc2_w 0.1
    //   2670: dmul
    //   2671: dadd
    //   2672: dmul
    //   2673: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2676: aload #7
    //   2678: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2681: ldc_w 'Range'
    //   2684: ldc2_w 6.0
    //   2687: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2690: aload #7
    //   2692: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2695: ldc_w 'knockback'
    //   2698: ldc2_w 2.0
    //   2701: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2704: aload_0
    //   2705: dload #18
    //   2707: dload #20
    //   2709: dload #22
    //   2711: aload #7
    //   2713: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2716: aload #7
    //   2718: astore #28
    //   2720: aload #28
    //   2722: dload #26
    //   2724: d2f
    //   2725: invokevirtual m_146922_ : (F)V
    //   2728: aload #28
    //   2730: dload #24
    //   2732: d2f
    //   2733: invokevirtual m_146926_ : (F)V
    //   2736: aload #28
    //   2738: aload #28
    //   2740: invokevirtual m_146908_ : ()F
    //   2743: invokevirtual m_5618_ : (F)V
    //   2746: aload #28
    //   2748: aload #28
    //   2750: invokevirtual m_146908_ : ()F
    //   2753: invokevirtual m_5616_ : (F)V
    //   2756: aload #28
    //   2758: aload #28
    //   2760: invokevirtual m_146908_ : ()F
    //   2763: putfield f_19859_ : F
    //   2766: aload #28
    //   2768: aload #28
    //   2770: invokevirtual m_146909_ : ()F
    //   2773: putfield f_19860_ : F
    //   2776: aload #28
    //   2778: instanceof net/minecraft/world/entity/LivingEntity
    //   2781: ifeq -> 2811
    //   2784: aload #28
    //   2786: checkcast net/minecraft/world/entity/LivingEntity
    //   2789: astore #29
    //   2791: aload #29
    //   2793: aload #29
    //   2795: invokevirtual m_146908_ : ()F
    //   2798: putfield f_20884_ : F
    //   2801: aload #29
    //   2803: aload #29
    //   2805: invokevirtual m_146908_ : ()F
    //   2808: putfield f_20886_ : F
    //   2811: aload #7
    //   2813: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2816: ldc_w 'cnt3'
    //   2819: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2822: ldc2_w 15.0
    //   2825: dcmpl
    //   2826: ifle -> 2840
    //   2829: aload #7
    //   2831: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2834: ldc 'skill'
    //   2836: dconst_0
    //   2837: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2840: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #34	-> 0
    //   #35	-> 5
    //   #36	-> 6
    //   #37	-> 9
    //   #38	-> 12
    //   #39	-> 15
    //   #40	-> 18
    //   #41	-> 21
    //   #42	-> 24
    //   #43	-> 27
    //   #44	-> 30
    //   #45	-> 33
    //   #46	-> 36
    //   #47	-> 58
    //   #48	-> 72
    //   #49	-> 83
    //   #50	-> 111
    //   #51	-> 148
    //   #52	-> 176
    //   #53	-> 194
    //   #54	-> 201
    //   #55	-> 218
    //   #56	-> 244
    //   #57	-> 280
    //   #58	-> 347
    //   #59	-> 412
    //   #60	-> 427
    //   #61	-> 440
    //   #62	-> 448
    //   #64	-> 490
    //   #68	-> 526
    //   #69	-> 543
    //   #71	-> 553
    //   #73	-> 560
    //   #74	-> 577
    //   #75	-> 607
    //   #76	-> 618
    //   #77	-> 630
    //   #78	-> 667
    //   #79	-> 704
    //   #80	-> 739
    //   #81	-> 776
    //   #84	-> 787
    //   #85	-> 804
    //   #88	-> 815
    //   #89	-> 828
    //   #90	-> 854
    //   #91	-> 871
    //   #92	-> 895
    //   #93	-> 912
    //   #94	-> 925
    //   #95	-> 946
    //   #100	-> 963
    //   #101	-> 993
    //   #102	-> 1044
    //   #103	-> 1073
    //   #104	-> 1135
    //   #105	-> 1164
    //   #106	-> 1175
    //   #107	-> 1191
    //   #111	-> 1210
    //   #113	-> 1240
    //   #114	-> 1244
    //   #115	-> 1260
    //   #116	-> 1276
    //   #117	-> 1286
    //   #118	-> 1296
    //   #119	-> 1306
    //   #120	-> 1316
    //   #121	-> 1331
    //   #122	-> 1341
    //   #126	-> 1351
    //   #127	-> 1375
    //   #128	-> 1399
    //   #129	-> 1415
    //   #130	-> 1450
    //   #131	-> 1470
    //   #132	-> 1476
    //   #133	-> 1487
    //   #134	-> 1498
    //   #136	-> 1508
    //   #137	-> 1530
    //   #139	-> 1542
    //   #140	-> 1557
    //   #143	-> 1566
    //   #144	-> 1584
    //   #145	-> 1592
    //   #147	-> 1600
    //   #148	-> 1604
    //   #149	-> 1625
    //   #150	-> 1646
    //   #151	-> 1656
    //   #152	-> 1666
    //   #153	-> 1676
    //   #154	-> 1686
    //   #155	-> 1701
    //   #156	-> 1711
    //   #159	-> 1721
    //   #160	-> 1733
    //   #161	-> 1782
    //   #162	-> 1795
    //   #163	-> 1848
    //   #164	-> 1861
    //   #165	-> 1869
    //   #167	-> 1914
    //   #170	-> 1953
    //   #171	-> 1966
    //   #172	-> 1974
    //   #174	-> 2020
    //   #177	-> 2060
    //   #178	-> 2073
    //   #179	-> 2105
    //   #180	-> 2110
    //   #181	-> 2130
    //   #183	-> 2137
    //   #184	-> 2141
    //   #185	-> 2160
    //   #186	-> 2211
    //   #185	-> 2240
    //   #190	-> 2244
    //   #191	-> 2248
    //   #192	-> 2258
    //   #193	-> 2268
    //   #194	-> 2278
    //   #195	-> 2288
    //   #196	-> 2298
    //   #197	-> 2308
    //   #198	-> 2323
    //   #199	-> 2333
    //   #202	-> 2343
    //   #203	-> 2372
    //   #204	-> 2385
    //   #205	-> 2400
    //   #206	-> 2408
    //   #207	-> 2430
    //   #208	-> 2453
    //   #209	-> 2476
    //   #210	-> 2499
    //   #211	-> 2547
    //   #212	-> 2582
    //   #213	-> 2608
    //   #214	-> 2616
    //   #216	-> 2638
    //   #219	-> 2646
    //   #220	-> 2676
    //   #221	-> 2690
    //   #222	-> 2704
    //   #224	-> 2716
    //   #225	-> 2720
    //   #226	-> 2728
    //   #227	-> 2736
    //   #228	-> 2746
    //   #229	-> 2756
    //   #230	-> 2766
    //   #231	-> 2776
    //   #232	-> 2791
    //   #233	-> 2801
    //   #237	-> 2811
    //   #238	-> 2829
    //   #241	-> 2840
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   233	47	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   440	86	28	_level	Lnet/minecraft/world/level/Level;
    //   592	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   645	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   682	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   719	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   754	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   938	25	28	_level	Lnet/minecraft/world/level/Level;
    //   978	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1059	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1088	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1115	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1150	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1225	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1331	20	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1244	107	29	_ent	Lnet/minecraft/world/entity/Entity;
    //   1430	40	28	_livingEntity81	Lnet/minecraft/world/entity/LivingEntity;
    //   1530	9	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1557	9	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1701	20	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1604	117	28	_ent	Lnet/minecraft/world/entity/Entity;
    //   1750	25	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1795	53	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1861	92	28	_level	Lnet/minecraft/world/level/Level;
    //   1966	94	28	_level	Lnet/minecraft/world/level/Level;
    //   2141	103	30	_ent	Lnet/minecraft/world/entity/Entity;
    //   2323	20	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2248	95	30	_ent	Lnet/minecraft/world/entity/Entity;
    //   2358	27	30	_livingEntity108	Lnet/minecraft/world/entity/LivingEntity;
    //   2400	8	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2562	46	30	_livingEntity129	Lnet/minecraft/world/entity/LivingEntity;
    //   2105	541	29	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   2073	573	28	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2791	20	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2720	91	28	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	2841	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2841	1	x	D
    //   0	2841	3	y	D
    //   0	2841	5	z	D
    //   0	2841	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2832	8	damage	D
    //   12	2829	10	CNT6	D
    //   15	2826	12	picth	D
    //   18	2823	14	HP	D
    //   21	2820	16	range	D
    //   24	2817	18	x_pos	D
    //   27	2814	20	y_pos	D
    //   30	2811	22	z_pos	D
    //   33	2808	24	pitch	D
    //   36	2805	26	yaw	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WindScythe2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */