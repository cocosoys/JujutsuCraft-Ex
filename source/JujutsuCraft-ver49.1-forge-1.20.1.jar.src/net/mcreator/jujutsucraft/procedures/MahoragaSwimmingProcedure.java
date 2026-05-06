package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class MahoragaSwimmingProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: aconst_null
    //   7: astore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: iconst_0
    //   13: istore #10
    //   15: dconst_0
    //   16: dstore #11
    //   18: dconst_0
    //   19: dstore #13
    //   21: dconst_0
    //   22: dstore #15
    //   24: dconst_0
    //   25: dstore #17
    //   27: dconst_0
    //   28: dstore #19
    //   30: dconst_0
    //   31: dstore #21
    //   33: dconst_0
    //   34: dstore #23
    //   36: dconst_0
    //   37: dstore #25
    //   39: dconst_0
    //   40: dstore #27
    //   42: dconst_0
    //   43: dstore #29
    //   45: dconst_0
    //   46: dstore #31
    //   48: dconst_0
    //   49: dstore #33
    //   51: dconst_0
    //   52: dstore #35
    //   54: dconst_0
    //   55: dstore #37
    //   57: dconst_0
    //   58: dstore #39
    //   60: dconst_0
    //   61: dstore #41
    //   63: aload #7
    //   65: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   68: ldc 'cnt10'
    //   70: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   73: dconst_0
    //   74: dcmpl
    //   75: ifne -> 2185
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
    //   113: astore #43
    //   115: aload #43
    //   117: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   120: invokevirtual m_5776_ : ()Z
    //   123: ifne -> 162
    //   126: aload #43
    //   128: new net/minecraft/world/effect/MobEffectInstance
    //   131: dup
    //   132: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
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
    //   162: aload #7
    //   164: fconst_0
    //   165: putfield f_19789_ : F
    //   168: aload #7
    //   170: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   173: dstore #39
    //   175: aload #7
    //   177: invokevirtual m_146908_ : ()F
    //   180: ldc 90.0
    //   182: fadd
    //   183: f2d
    //   184: invokestatic toRadians : (D)D
    //   187: dstore #17
    //   189: aload #7
    //   191: invokevirtual m_146909_ : ()F
    //   194: f2d
    //   195: invokestatic toRadians : (D)D
    //   198: dstore #27
    //   200: ldc 64.0
    //   202: aload #7
    //   204: invokevirtual m_20205_ : ()F
    //   207: fadd
    //   208: f2d
    //   209: dstore #11
    //   211: aload #7
    //   213: invokevirtual m_20185_ : ()D
    //   216: dload #17
    //   218: invokestatic cos : (D)D
    //   221: dload #27
    //   223: invokestatic cos : (D)D
    //   226: dmul
    //   227: dload #11
    //   229: dmul
    //   230: dadd
    //   231: dstore #13
    //   233: aload #7
    //   235: invokevirtual m_20186_ : ()D
    //   238: aload #7
    //   240: invokevirtual m_20206_ : ()F
    //   243: f2d
    //   244: ldc2_w 0.9
    //   247: dmul
    //   248: dadd
    //   249: dload #27
    //   251: invokestatic sin : (D)D
    //   254: ldc2_w -1.0
    //   257: dmul
    //   258: dload #11
    //   260: dmul
    //   261: dadd
    //   262: dstore #29
    //   264: aload #7
    //   266: invokevirtual m_20189_ : ()D
    //   269: dload #17
    //   271: invokestatic sin : (D)D
    //   274: dload #27
    //   276: invokestatic cos : (D)D
    //   279: dmul
    //   280: dload #11
    //   282: dmul
    //   283: dadd
    //   284: dstore #15
    //   286: aload #7
    //   288: instanceof net/minecraft/world/entity/Mob
    //   291: ifeq -> 309
    //   294: aload #7
    //   296: checkcast net/minecraft/world/entity/Mob
    //   299: astore #43
    //   301: aload #43
    //   303: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   306: goto -> 310
    //   309: aconst_null
    //   310: instanceof net/minecraft/world/entity/LivingEntity
    //   313: ifeq -> 435
    //   316: aload #7
    //   318: instanceof net/minecraft/world/entity/Mob
    //   321: ifeq -> 339
    //   324: aload #7
    //   326: checkcast net/minecraft/world/entity/Mob
    //   329: astore #44
    //   331: aload #44
    //   333: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   336: goto -> 340
    //   339: aconst_null
    //   340: invokevirtual m_20185_ : ()D
    //   343: aload #7
    //   345: instanceof net/minecraft/world/entity/Mob
    //   348: ifeq -> 366
    //   351: aload #7
    //   353: checkcast net/minecraft/world/entity/Mob
    //   356: astore #45
    //   358: aload #45
    //   360: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   363: goto -> 367
    //   366: aconst_null
    //   367: invokevirtual m_20186_ : ()D
    //   370: aload #7
    //   372: instanceof net/minecraft/world/entity/Mob
    //   375: ifeq -> 393
    //   378: aload #7
    //   380: checkcast net/minecraft/world/entity/Mob
    //   383: astore #44
    //   385: aload #44
    //   387: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   390: goto -> 394
    //   393: aconst_null
    //   394: invokevirtual m_20206_ : ()F
    //   397: f2d
    //   398: ldc2_w 0.5
    //   401: dmul
    //   402: dadd
    //   403: aload #7
    //   405: instanceof net/minecraft/world/entity/Mob
    //   408: ifeq -> 426
    //   411: aload #7
    //   413: checkcast net/minecraft/world/entity/Mob
    //   416: astore #44
    //   418: aload #44
    //   420: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   423: goto -> 427
    //   426: aconst_null
    //   427: invokevirtual m_20189_ : ()D
    //   430: aload #7
    //   432: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   435: aload #7
    //   437: invokevirtual m_146908_ : ()F
    //   440: ldc 360.0
    //   442: frem
    //   443: f2d
    //   444: dstore #17
    //   446: aload #7
    //   448: invokevirtual m_146909_ : ()F
    //   451: f2d
    //   452: dstore #27
    //   454: aload #7
    //   456: invokevirtual m_20185_ : ()D
    //   459: aload #7
    //   461: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   464: invokevirtual m_7096_ : ()D
    //   467: ldc2_w 32.0
    //   470: dmul
    //   471: dadd
    //   472: aload #7
    //   474: invokevirtual m_20186_ : ()D
    //   477: aload #7
    //   479: invokevirtual m_20206_ : ()F
    //   482: f2d
    //   483: ldc2_w 0.9
    //   486: dmul
    //   487: dadd
    //   488: aload #7
    //   490: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   493: invokevirtual m_7098_ : ()D
    //   496: ldc2_w 32.0
    //   499: dmul
    //   500: dadd
    //   501: aload #7
    //   503: invokevirtual m_20189_ : ()D
    //   506: aload #7
    //   508: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   511: invokevirtual m_7094_ : ()D
    //   514: ldc2_w 32.0
    //   517: dmul
    //   518: dadd
    //   519: aload #7
    //   521: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   524: aload #7
    //   526: astore #43
    //   528: aload #43
    //   530: aload #7
    //   532: invokevirtual m_146908_ : ()F
    //   535: ldc 360.0
    //   537: frem
    //   538: invokevirtual m_146922_ : (F)V
    //   541: aload #43
    //   543: aload #7
    //   545: invokevirtual m_146909_ : ()F
    //   548: invokevirtual m_146926_ : (F)V
    //   551: aload #43
    //   553: aload #43
    //   555: invokevirtual m_146908_ : ()F
    //   558: invokevirtual m_5618_ : (F)V
    //   561: aload #43
    //   563: aload #43
    //   565: invokevirtual m_146908_ : ()F
    //   568: invokevirtual m_5616_ : (F)V
    //   571: aload #43
    //   573: aload #43
    //   575: invokevirtual m_146908_ : ()F
    //   578: putfield f_19859_ : F
    //   581: aload #43
    //   583: aload #43
    //   585: invokevirtual m_146909_ : ()F
    //   588: putfield f_19860_ : F
    //   591: aload #43
    //   593: instanceof net/minecraft/world/entity/LivingEntity
    //   596: ifeq -> 626
    //   599: aload #43
    //   601: checkcast net/minecraft/world/entity/LivingEntity
    //   604: astore #44
    //   606: aload #44
    //   608: aload #44
    //   610: invokevirtual m_146908_ : ()F
    //   613: putfield f_20884_ : F
    //   616: aload #44
    //   618: aload #44
    //   620: invokevirtual m_146908_ : ()F
    //   623: putfield f_20886_ : F
    //   626: aload #7
    //   628: invokevirtual m_146908_ : ()F
    //   631: f2d
    //   632: dload #17
    //   634: dsub
    //   635: dstore #19
    //   637: dload #19
    //   639: ldc2_w 180.0
    //   642: dcmpl
    //   643: iflt -> 655
    //   646: dload #19
    //   648: ldc2_w 360.0
    //   651: dcmpg
    //   652: iflt -> 671
    //   655: dload #19
    //   657: ldc2_w -180.0
    //   660: dcmpl
    //   661: iflt -> 700
    //   664: dload #19
    //   666: dconst_0
    //   667: dcmpg
    //   668: ifge -> 700
    //   671: dload #17
    //   673: ldc2_w 360.0
    //   676: dload #19
    //   678: invokestatic abs : (D)D
    //   681: dsub
    //   682: dload #19
    //   684: invokestatic abs : (D)D
    //   687: invokestatic min : (DD)D
    //   690: ldc2_w 8.0
    //   693: ddiv
    //   694: dsub
    //   695: dstore #17
    //   697: goto -> 726
    //   700: dload #17
    //   702: ldc2_w 360.0
    //   705: dload #19
    //   707: invokestatic abs : (D)D
    //   710: dsub
    //   711: dload #19
    //   713: invokestatic abs : (D)D
    //   716: invokestatic min : (DD)D
    //   719: ldc2_w 8.0
    //   722: ddiv
    //   723: dadd
    //   724: dstore #17
    //   726: aload #7
    //   728: invokevirtual m_146909_ : ()F
    //   731: f2d
    //   732: dload #27
    //   734: dsub
    //   735: invokestatic abs : (D)D
    //   738: dstore #31
    //   740: dload #27
    //   742: aload #7
    //   744: invokevirtual m_146909_ : ()F
    //   747: f2d
    //   748: dcmpl
    //   749: ifle -> 766
    //   752: dload #27
    //   754: dload #31
    //   756: ldc2_w 8.0
    //   759: ddiv
    //   760: dsub
    //   761: dstore #27
    //   763: goto -> 777
    //   766: dload #27
    //   768: dload #31
    //   770: ldc2_w 8.0
    //   773: ddiv
    //   774: dadd
    //   775: dstore #27
    //   777: aload #7
    //   779: astore #43
    //   781: aload #43
    //   783: dload #17
    //   785: d2f
    //   786: invokevirtual m_146922_ : (F)V
    //   789: aload #43
    //   791: dload #27
    //   793: d2f
    //   794: invokevirtual m_146926_ : (F)V
    //   797: aload #43
    //   799: aload #43
    //   801: invokevirtual m_146908_ : ()F
    //   804: invokevirtual m_5618_ : (F)V
    //   807: aload #43
    //   809: aload #43
    //   811: invokevirtual m_146908_ : ()F
    //   814: invokevirtual m_5616_ : (F)V
    //   817: aload #43
    //   819: aload #43
    //   821: invokevirtual m_146908_ : ()F
    //   824: putfield f_19859_ : F
    //   827: aload #43
    //   829: aload #43
    //   831: invokevirtual m_146909_ : ()F
    //   834: putfield f_19860_ : F
    //   837: aload #43
    //   839: instanceof net/minecraft/world/entity/LivingEntity
    //   842: ifeq -> 872
    //   845: aload #43
    //   847: checkcast net/minecraft/world/entity/LivingEntity
    //   850: astore #44
    //   852: aload #44
    //   854: aload #44
    //   856: invokevirtual m_146908_ : ()F
    //   859: putfield f_20884_ : F
    //   862: aload #44
    //   864: aload #44
    //   866: invokevirtual m_146908_ : ()F
    //   869: putfield f_20886_ : F
    //   872: aload #7
    //   874: invokevirtual m_146908_ : ()F
    //   877: ldc 360.0
    //   879: frem
    //   880: f2d
    //   881: dstore #17
    //   883: aload #7
    //   885: invokevirtual m_146909_ : ()F
    //   888: f2d
    //   889: dstore #27
    //   891: aload #7
    //   893: astore #43
    //   895: aload #43
    //   897: dload #17
    //   899: d2f
    //   900: invokevirtual m_146922_ : (F)V
    //   903: aload #43
    //   905: fconst_0
    //   906: invokevirtual m_146926_ : (F)V
    //   909: aload #43
    //   911: aload #43
    //   913: invokevirtual m_146908_ : ()F
    //   916: invokevirtual m_5618_ : (F)V
    //   919: aload #43
    //   921: aload #43
    //   923: invokevirtual m_146908_ : ()F
    //   926: invokevirtual m_5616_ : (F)V
    //   929: aload #43
    //   931: aload #43
    //   933: invokevirtual m_146908_ : ()F
    //   936: putfield f_19859_ : F
    //   939: aload #43
    //   941: aload #43
    //   943: invokevirtual m_146909_ : ()F
    //   946: putfield f_19860_ : F
    //   949: aload #43
    //   951: instanceof net/minecraft/world/entity/LivingEntity
    //   954: ifeq -> 984
    //   957: aload #43
    //   959: checkcast net/minecraft/world/entity/LivingEntity
    //   962: astore #44
    //   964: aload #44
    //   966: aload #44
    //   968: invokevirtual m_146908_ : ()F
    //   971: putfield f_20884_ : F
    //   974: aload #44
    //   976: aload #44
    //   978: invokevirtual m_146908_ : ()F
    //   981: putfield f_20886_ : F
    //   984: aload #7
    //   986: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   989: ldc 'x_power'
    //   991: aload #7
    //   993: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   996: getfield f_82479_ : D
    //   999: ldc2_w 1.5
    //   1002: dmul
    //   1003: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1006: aload #7
    //   1008: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1011: ldc 'y_power'
    //   1013: aload #7
    //   1015: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1018: getfield f_82480_ : D
    //   1021: ldc2_w 1.5
    //   1024: dmul
    //   1025: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1028: aload #7
    //   1030: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1033: ldc 'z_power'
    //   1035: aload #7
    //   1037: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1040: getfield f_82481_ : D
    //   1043: ldc2_w 1.5
    //   1046: dmul
    //   1047: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1050: iconst_0
    //   1051: istore #43
    //   1053: iload #43
    //   1055: ldc2_w 36.0
    //   1058: dload #39
    //   1060: dmul
    //   1061: d2i
    //   1062: if_icmpge -> 1220
    //   1065: aload_0
    //   1066: dconst_1
    //   1067: aload #7
    //   1069: invokevirtual m_146909_ : ()F
    //   1072: f2d
    //   1073: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1076: dconst_0
    //   1077: dconst_1
    //   1078: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1081: dload #39
    //   1083: dmul
    //   1084: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1087: dconst_0
    //   1088: ldc2_w 2.0
    //   1091: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1094: dload #39
    //   1096: dmul
    //   1097: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1100: ldc2_w 8.0
    //   1103: ldc2_w 12.0
    //   1106: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1109: aload #7
    //   1111: invokevirtual m_20185_ : ()D
    //   1114: aload #7
    //   1116: invokevirtual m_20185_ : ()D
    //   1119: aload #7
    //   1121: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1124: ldc 'x_power'
    //   1126: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1129: dload #39
    //   1131: dmul
    //   1132: dsub
    //   1133: aload #7
    //   1135: invokevirtual m_20186_ : ()D
    //   1138: aload #7
    //   1140: invokevirtual m_20206_ : ()F
    //   1143: f2d
    //   1144: ldc2_w 0.5
    //   1147: dmul
    //   1148: dadd
    //   1149: aload #7
    //   1151: invokevirtual m_20186_ : ()D
    //   1154: aload #7
    //   1156: invokevirtual m_20206_ : ()F
    //   1159: f2d
    //   1160: ldc2_w 0.25
    //   1163: dmul
    //   1164: dadd
    //   1165: aload #7
    //   1167: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1170: ldc 'y_power'
    //   1172: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1175: dload #39
    //   1177: dmul
    //   1178: dsub
    //   1179: aload #7
    //   1181: invokevirtual m_146908_ : ()F
    //   1184: f2d
    //   1185: aload #7
    //   1187: invokevirtual m_20189_ : ()D
    //   1190: aload #7
    //   1192: invokevirtual m_20189_ : ()D
    //   1195: aload #7
    //   1197: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1200: ldc 'z_power'
    //   1202: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1205: dload #39
    //   1207: dmul
    //   1208: dsub
    //   1209: ldc 'minecraft:crit'
    //   1211: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   1214: iinc #43, 1
    //   1217: goto -> 1053
    //   1220: aload #7
    //   1222: astore #43
    //   1224: aload #43
    //   1226: dload #17
    //   1228: d2f
    //   1229: invokevirtual m_146922_ : (F)V
    //   1232: aload #43
    //   1234: dload #27
    //   1236: d2f
    //   1237: invokevirtual m_146926_ : (F)V
    //   1240: aload #43
    //   1242: aload #43
    //   1244: invokevirtual m_146908_ : ()F
    //   1247: invokevirtual m_5618_ : (F)V
    //   1250: aload #43
    //   1252: aload #43
    //   1254: invokevirtual m_146908_ : ()F
    //   1257: invokevirtual m_5616_ : (F)V
    //   1260: aload #43
    //   1262: aload #43
    //   1264: invokevirtual m_146908_ : ()F
    //   1267: putfield f_19859_ : F
    //   1270: aload #43
    //   1272: aload #43
    //   1274: invokevirtual m_146909_ : ()F
    //   1277: putfield f_19860_ : F
    //   1280: aload #43
    //   1282: instanceof net/minecraft/world/entity/LivingEntity
    //   1285: ifeq -> 1315
    //   1288: aload #43
    //   1290: checkcast net/minecraft/world/entity/LivingEntity
    //   1293: astore #44
    //   1295: aload #44
    //   1297: aload #44
    //   1299: invokevirtual m_146908_ : ()F
    //   1302: putfield f_20884_ : F
    //   1305: aload #44
    //   1307: aload #44
    //   1309: invokevirtual m_146908_ : ()F
    //   1312: putfield f_20886_ : F
    //   1315: aload #7
    //   1317: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1320: ldc 'x_power'
    //   1322: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1325: dconst_1
    //   1326: dmul
    //   1327: dstore #25
    //   1329: aload #7
    //   1331: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1334: ldc 'y_power'
    //   1336: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1339: dconst_1
    //   1340: dmul
    //   1341: dstore #21
    //   1343: aload #7
    //   1345: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1348: ldc 'z_power'
    //   1350: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1353: dconst_1
    //   1354: dmul
    //   1355: dstore #23
    //   1357: aload #7
    //   1359: new net/minecraft/world/phys/Vec3
    //   1362: dup
    //   1363: dload #25
    //   1365: aload #7
    //   1367: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1370: invokevirtual m_7098_ : ()D
    //   1373: dload #23
    //   1375: invokespecial <init> : (DDD)V
    //   1378: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1381: aload_0
    //   1382: aload #7
    //   1384: invokevirtual m_20185_ : ()D
    //   1387: aload #7
    //   1389: invokevirtual m_20186_ : ()D
    //   1392: aload #7
    //   1394: invokevirtual m_20189_ : ()D
    //   1397: aload #7
    //   1399: dload #25
    //   1401: dload #21
    //   1403: dload #23
    //   1405: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;DDD)V
    //   1408: dload #25
    //   1410: dload #25
    //   1412: dmul
    //   1413: dload #21
    //   1415: dload #21
    //   1417: dmul
    //   1418: dadd
    //   1419: dload #23
    //   1421: dload #23
    //   1423: dmul
    //   1424: dadd
    //   1425: invokestatic sqrt : (D)D
    //   1428: dstore #41
    //   1430: dload #41
    //   1432: dconst_0
    //   1433: dcmpl
    //   1434: ifeq -> 1458
    //   1437: dload #25
    //   1439: dload #41
    //   1441: ddiv
    //   1442: dstore #25
    //   1444: dload #21
    //   1446: dload #41
    //   1448: ddiv
    //   1449: dstore #21
    //   1451: dload #23
    //   1453: dload #41
    //   1455: ddiv
    //   1456: dstore #23
    //   1458: aload #7
    //   1460: instanceof net/minecraft/world/entity/Mob
    //   1463: ifeq -> 1481
    //   1466: aload #7
    //   1468: checkcast net/minecraft/world/entity/Mob
    //   1471: astore #43
    //   1473: aload #43
    //   1475: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1478: goto -> 1482
    //   1481: aconst_null
    //   1482: instanceof net/minecraft/world/entity/LivingEntity
    //   1485: ifeq -> 1524
    //   1488: aload #7
    //   1490: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1493: ldc_w 'PRESS_Z'
    //   1496: iconst_1
    //   1497: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1500: aload #7
    //   1502: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1505: ldc2_w 10.0
    //   1508: dcmpg
    //   1509: ifge -> 1524
    //   1512: aload #7
    //   1514: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1517: ldc_w 'PRESS_Z'
    //   1520: iconst_0
    //   1521: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1524: aload #7
    //   1526: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1529: ldc 'cnt1'
    //   1531: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1534: ldc2_w 30.0
    //   1537: dcmpl
    //   1538: iflt -> 1568
    //   1541: aload #7
    //   1543: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1546: ldc_w 'PRESS_Z'
    //   1549: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1552: ifne -> 1568
    //   1555: aload #7
    //   1557: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1560: ldc 'cnt1'
    //   1562: ldc2_w 60.0
    //   1565: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1568: aload #7
    //   1570: invokevirtual m_20185_ : ()D
    //   1573: dstore #13
    //   1575: aload #7
    //   1577: invokevirtual m_20186_ : ()D
    //   1580: dstore #29
    //   1582: aload #7
    //   1584: invokevirtual m_20189_ : ()D
    //   1587: dstore #15
    //   1589: iconst_0
    //   1590: istore #43
    //   1592: iload #43
    //   1594: dload #41
    //   1596: dconst_1
    //   1597: invokestatic max : (DD)D
    //   1600: d2i
    //   1601: if_icmpge -> 1725
    //   1604: aload #7
    //   1606: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1609: ldc_w 'Damage'
    //   1612: ldc2_w 6.0
    //   1615: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1618: aload #7
    //   1620: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1623: ldc_w 'Range'
    //   1626: ldc2_w 3.0
    //   1629: dload #39
    //   1631: dmul
    //   1632: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1635: aload #7
    //   1637: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1640: ldc_w 'knockback'
    //   1643: ldc2_w 1.5
    //   1646: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1649: aload #7
    //   1651: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1654: ldc_w 'effect'
    //   1657: ldc2_w 5.0
    //   1660: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1663: aload #7
    //   1665: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1668: ldc_w 'attack'
    //   1671: iconst_1
    //   1672: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1675: aload_0
    //   1676: dload #13
    //   1678: dload #29
    //   1680: aload #7
    //   1682: invokevirtual m_20206_ : ()F
    //   1685: f2d
    //   1686: ldc2_w 0.5
    //   1689: dmul
    //   1690: dadd
    //   1691: dload #15
    //   1693: aload #7
    //   1695: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1698: dload #13
    //   1700: dload #25
    //   1702: dadd
    //   1703: dstore #13
    //   1705: dload #29
    //   1707: dload #21
    //   1709: dadd
    //   1710: dstore #29
    //   1712: dload #15
    //   1714: dload #23
    //   1716: dadd
    //   1717: dstore #15
    //   1719: iinc #43, 1
    //   1722: goto -> 1592
    //   1725: aload #7
    //   1727: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1730: ldc_w 'attack'
    //   1733: iconst_1
    //   1734: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1737: aload #7
    //   1739: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1742: ldc 'cnt1'
    //   1744: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1747: ldc2_w 4.0
    //   1750: drem
    //   1751: dconst_1
    //   1752: dcmpl
    //   1753: ifne -> 1983
    //   1756: aload_0
    //   1757: instanceof net/minecraft/world/level/Level
    //   1760: ifeq -> 1871
    //   1763: aload_0
    //   1764: checkcast net/minecraft/world/level/Level
    //   1767: astore #43
    //   1769: aload #43
    //   1771: invokevirtual m_5776_ : ()Z
    //   1774: ifne -> 1827
    //   1777: aload #43
    //   1779: aconst_null
    //   1780: dload_1
    //   1781: dload_3
    //   1782: dload #5
    //   1784: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1787: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1790: new net/minecraft/resources/ResourceLocation
    //   1793: dup
    //   1794: ldc_w 'entity.player.attack.sweep'
    //   1797: invokespecial <init> : (Ljava/lang/String;)V
    //   1800: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1805: checkcast net/minecraft/sounds/SoundEvent
    //   1808: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1811: ldc2_w 2.0
    //   1814: dload #39
    //   1816: dmul
    //   1817: d2f
    //   1818: ldc_w 0.5
    //   1821: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1824: goto -> 1871
    //   1827: aload #43
    //   1829: dload_1
    //   1830: dload_3
    //   1831: dload #5
    //   1833: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1836: new net/minecraft/resources/ResourceLocation
    //   1839: dup
    //   1840: ldc_w 'entity.player.attack.sweep'
    //   1843: invokespecial <init> : (Ljava/lang/String;)V
    //   1846: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1851: checkcast net/minecraft/sounds/SoundEvent
    //   1854: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1857: ldc2_w 2.0
    //   1860: dload #39
    //   1862: dmul
    //   1863: d2f
    //   1864: ldc_w 0.5
    //   1867: iconst_0
    //   1868: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1871: aload #7
    //   1873: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1876: ldc_w 'BlockDamage'
    //   1879: ldc2_w 2.5
    //   1882: ldc2_w 0.25
    //   1885: aload #7
    //   1887: instanceof net/minecraft/world/entity/LivingEntity
    //   1890: ifeq -> 1925
    //   1893: aload #7
    //   1895: checkcast net/minecraft/world/entity/LivingEntity
    //   1898: astore #43
    //   1900: aload #43
    //   1902: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1905: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1908: ifeq -> 1925
    //   1911: aload #43
    //   1913: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1916: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1919: invokevirtual m_19564_ : ()I
    //   1922: goto -> 1926
    //   1925: iconst_0
    //   1926: i2d
    //   1927: dmul
    //   1928: dadd
    //   1929: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1932: aload #7
    //   1934: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1937: ldc_w 'BlockRange'
    //   1940: aload #7
    //   1942: invokevirtual m_20206_ : ()F
    //   1945: aload #7
    //   1947: invokevirtual m_20205_ : ()F
    //   1950: fadd
    //   1951: f2d
    //   1952: ldc2_w 0.5
    //   1955: dmul
    //   1956: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1959: aload #7
    //   1961: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1964: ldc_w 'knockback'
    //   1967: dconst_1
    //   1968: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1971: aload_0
    //   1972: dload #13
    //   1974: dload #29
    //   1976: dload #15
    //   1978: aload #7
    //   1980: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1983: aload #7
    //   1985: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1988: ldc 'cnt1'
    //   1990: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1993: ldc2_w 14.0
    //   1996: drem
    //   1997: dconst_1
    //   1998: dcmpl
    //   1999: ifne -> 2116
    //   2002: aload #7
    //   2004: instanceof net/minecraft/world/entity/LivingEntity
    //   2007: ifeq -> 2057
    //   2010: aload #7
    //   2012: checkcast net/minecraft/world/entity/LivingEntity
    //   2015: astore #43
    //   2017: aload #43
    //   2019: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2022: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2025: invokevirtual get : ()Ljava/lang/Object;
    //   2028: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2031: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2034: ifeq -> 2057
    //   2037: aload #43
    //   2039: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2042: invokevirtual get : ()Ljava/lang/Object;
    //   2045: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2048: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2051: ldc2_w -22.0
    //   2054: invokevirtual m_22100_ : (D)V
    //   2057: aload #7
    //   2059: instanceof net/minecraft/world/entity/LivingEntity
    //   2062: ifeq -> 2110
    //   2065: aload #7
    //   2067: checkcast net/minecraft/world/entity/LivingEntity
    //   2070: astore #43
    //   2072: aload #43
    //   2074: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2077: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2080: invokevirtual get : ()Ljava/lang/Object;
    //   2083: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2086: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2089: ifeq -> 2110
    //   2092: aload #43
    //   2094: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2097: invokevirtual get : ()Ljava/lang/Object;
    //   2100: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2103: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2106: dconst_1
    //   2107: invokevirtual m_22100_ : (D)V
    //   2110: aload_0
    //   2111: aload #7
    //   2113: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2116: aload #7
    //   2118: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
    //   2121: ifeq -> 2132
    //   2124: aload #7
    //   2126: ldc_w 'swim_butterfly'
    //   2129: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   2132: aload #7
    //   2134: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2137: ldc 'cnt1'
    //   2139: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2142: ldc2_w 60.0
    //   2145: dcmpl
    //   2146: iflt -> 2185
    //   2149: aload #7
    //   2151: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2154: ldc 'cnt1'
    //   2156: dconst_0
    //   2157: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2160: aload #7
    //   2162: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2165: ldc_w 'cnt5'
    //   2168: ldc2_w 9.0
    //   2171: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2174: aload #7
    //   2176: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2179: ldc 'cnt10'
    //   2181: dconst_1
    //   2182: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2185: aload #7
    //   2187: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2190: ldc 'cnt10'
    //   2192: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2195: dconst_0
    //   2196: dcmpl
    //   2197: ifeq -> 2210
    //   2200: aload_0
    //   2201: dload_1
    //   2202: dload_3
    //   2203: dload #5
    //   2205: aload #7
    //   2207: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2210: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #25	-> 0
    //   #26	-> 5
    //   #27	-> 6
    //   #28	-> 9
    //   #29	-> 12
    //   #30	-> 15
    //   #31	-> 18
    //   #32	-> 21
    //   #33	-> 24
    //   #34	-> 27
    //   #35	-> 30
    //   #36	-> 33
    //   #37	-> 36
    //   #38	-> 39
    //   #39	-> 42
    //   #40	-> 45
    //   #41	-> 48
    //   #42	-> 51
    //   #43	-> 54
    //   #44	-> 57
    //   #45	-> 60
    //   #46	-> 63
    //   #47	-> 78
    //   #48	-> 100
    //   #49	-> 126
    //   #50	-> 162
    //   #51	-> 168
    //   #52	-> 175
    //   #53	-> 189
    //   #54	-> 200
    //   #55	-> 211
    //   #56	-> 233
    //   #57	-> 264
    //   #58	-> 286
    //   #59	-> 316
    //   #60	-> 343
    //   #61	-> 403
    //   #59	-> 432
    //   #63	-> 435
    //   #64	-> 446
    //   #65	-> 454
    //   #67	-> 524
    //   #68	-> 528
    //   #69	-> 541
    //   #70	-> 551
    //   #71	-> 561
    //   #72	-> 571
    //   #73	-> 581
    //   #74	-> 591
    //   #75	-> 606
    //   #76	-> 616
    //   #79	-> 626
    //   #80	-> 637
    //   #81	-> 671
    //   #83	-> 700
    //   #85	-> 726
    //   #86	-> 740
    //   #87	-> 752
    //   #89	-> 766
    //   #92	-> 777
    //   #93	-> 781
    //   #94	-> 789
    //   #95	-> 797
    //   #96	-> 807
    //   #97	-> 817
    //   #98	-> 827
    //   #99	-> 837
    //   #100	-> 852
    //   #101	-> 862
    //   #104	-> 872
    //   #105	-> 883
    //   #107	-> 891
    //   #108	-> 895
    //   #109	-> 903
    //   #110	-> 909
    //   #111	-> 919
    //   #112	-> 929
    //   #113	-> 939
    //   #114	-> 949
    //   #115	-> 964
    //   #116	-> 974
    //   #119	-> 984
    //   #120	-> 1006
    //   #121	-> 1028
    //   #122	-> 1050
    //   #123	-> 1065
    //   #124	-> 1111
    //   #125	-> 1151
    //   #123	-> 1211
    //   #122	-> 1214
    //   #129	-> 1220
    //   #130	-> 1224
    //   #131	-> 1232
    //   #132	-> 1240
    //   #133	-> 1250
    //   #134	-> 1260
    //   #135	-> 1270
    //   #136	-> 1280
    //   #137	-> 1295
    //   #138	-> 1305
    //   #141	-> 1315
    //   #142	-> 1329
    //   #143	-> 1343
    //   #144	-> 1357
    //   #145	-> 1381
    //   #146	-> 1408
    //   #147	-> 1430
    //   #148	-> 1437
    //   #149	-> 1444
    //   #150	-> 1451
    //   #152	-> 1458
    //   #153	-> 1488
    //   #154	-> 1500
    //   #155	-> 1512
    //   #158	-> 1524
    //   #159	-> 1541
    //   #160	-> 1555
    //   #163	-> 1568
    //   #164	-> 1575
    //   #165	-> 1582
    //   #166	-> 1589
    //   #167	-> 1604
    //   #168	-> 1618
    //   #169	-> 1635
    //   #170	-> 1649
    //   #171	-> 1663
    //   #172	-> 1675
    //   #173	-> 1698
    //   #174	-> 1705
    //   #175	-> 1712
    //   #166	-> 1719
    //   #177	-> 1725
    //   #178	-> 1737
    //   #179	-> 1756
    //   #180	-> 1769
    //   #181	-> 1777
    //   #183	-> 1827
    //   #186	-> 1871
    //   #187	-> 1932
    //   #188	-> 1959
    //   #189	-> 1971
    //   #191	-> 1983
    //   #192	-> 2002
    //   #193	-> 2037
    //   #194	-> 2057
    //   #195	-> 2092
    //   #196	-> 2110
    //   #198	-> 2116
    //   #199	-> 2124
    //   #201	-> 2132
    //   #202	-> 2149
    //   #203	-> 2160
    //   #204	-> 2174
    //   #207	-> 2185
    //   #208	-> 2200
    //   #210	-> 2210
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   115	47	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   301	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   331	8	44	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   358	8	45	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   385	8	44	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   418	8	44	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   606	20	44	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   528	98	43	_ent	Lnet/minecraft/world/entity/Entity;
    //   852	20	44	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   781	91	43	_ent	Lnet/minecraft/world/entity/Entity;
    //   964	20	44	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   895	89	43	_ent	Lnet/minecraft/world/entity/Entity;
    //   1053	167	43	index0	I
    //   1295	20	44	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1224	91	43	_ent	Lnet/minecraft/world/entity/Entity;
    //   1473	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1592	133	43	index1	I
    //   1769	102	43	_level	Lnet/minecraft/world/level/Level;
    //   1900	25	43	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2017	40	43	_livingEntity99	Lnet/minecraft/world/entity/LivingEntity;
    //   2072	38	43	_livingEntity100	Lnet/minecraft/world/entity/LivingEntity;
    //   0	2211	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2211	1	x	D
    //   0	2211	3	y	D
    //   0	2211	5	z	D
    //   0	2211	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2202	8	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	2199	9	logic_a	Z
    //   15	2196	10	garuda	Z
    //   18	2193	11	distance	D
    //   21	2190	13	x_pos	D
    //   24	2187	15	z_pos	D
    //   27	2184	17	yaw	D
    //   30	2181	19	yaw_cal	D
    //   33	2178	21	y_power	D
    //   36	2175	23	z_power	D
    //   39	2172	25	x_power	D
    //   42	2169	27	pitch	D
    //   45	2166	29	y_pos	D
    //   48	2163	31	pitch_cal	D
    //   51	2160	33	old_cnt1	D
    //   54	2157	35	old_skill	D
    //   57	2154	37	CNT6	D
    //   60	2151	39	range	D
    //   63	2148	41	dis	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\MahoragaSwimmingProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */