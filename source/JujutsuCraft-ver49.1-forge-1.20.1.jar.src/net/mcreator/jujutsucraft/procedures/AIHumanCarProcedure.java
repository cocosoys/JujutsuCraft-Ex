package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIHumanCarProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: ldc ''
    //   14: astore #10
    //   16: aconst_null
    //   17: astore #11
    //   19: dconst_0
    //   20: dstore #12
    //   22: dconst_0
    //   23: dstore #14
    //   25: dconst_0
    //   26: dstore #16
    //   28: dconst_0
    //   29: dstore #18
    //   31: dconst_0
    //   32: dstore #20
    //   34: dconst_0
    //   35: dstore #22
    //   37: dconst_0
    //   38: dstore #24
    //   40: dconst_0
    //   41: dstore #26
    //   43: dconst_0
    //   44: dstore #28
    //   46: dconst_0
    //   47: dstore #30
    //   49: dconst_0
    //   50: dstore #32
    //   52: dconst_0
    //   53: dstore #34
    //   55: dconst_0
    //   56: dstore #36
    //   58: dconst_0
    //   59: dstore #38
    //   61: dconst_0
    //   62: dstore #40
    //   64: dconst_0
    //   65: dstore #42
    //   67: dconst_0
    //   68: dstore #44
    //   70: dconst_0
    //   71: dstore #46
    //   73: dconst_0
    //   74: dstore #48
    //   76: aload #7
    //   78: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   81: dstore #44
    //   83: aload #7
    //   85: invokevirtual m_6084_ : ()Z
    //   88: ifeq -> 2194
    //   91: aload #7
    //   93: instanceof net/minecraft/world/entity/LivingEntity
    //   96: ifeq -> 123
    //   99: aload #7
    //   101: checkcast net/minecraft/world/entity/LivingEntity
    //   104: astore #50
    //   106: aload #50
    //   108: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   111: invokevirtual get : ()Ljava/lang/Object;
    //   114: checkcast net/minecraft/world/effect/MobEffect
    //   117: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   120: ifne -> 2709
    //   123: aload #7
    //   125: instanceof net/mcreator/jujutsucraft/entity/TruckEntity
    //   128: ifne -> 139
    //   131: aload #7
    //   133: instanceof net/mcreator/jujutsucraft/entity/CarEntity
    //   136: ifeq -> 168
    //   139: aload #7
    //   141: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   144: ldc 'Shikigami'
    //   146: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   149: ifeq -> 168
    //   152: aload #7
    //   154: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   157: invokevirtual m_5776_ : ()Z
    //   160: ifne -> 168
    //   163: aload #7
    //   165: invokevirtual m_146870_ : ()V
    //   168: aload #7
    //   170: instanceof net/minecraft/world/entity/LivingEntity
    //   173: ifeq -> 192
    //   176: aload #7
    //   178: checkcast net/minecraft/world/entity/LivingEntity
    //   181: astore #51
    //   183: aload #51
    //   185: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   188: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   191: pop
    //   192: aload #7
    //   194: instanceof net/minecraft/world/entity/Mob
    //   197: ifeq -> 215
    //   200: aload #7
    //   202: checkcast net/minecraft/world/entity/Mob
    //   205: astore #51
    //   207: aload #51
    //   209: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   212: goto -> 216
    //   215: aconst_null
    //   216: instanceof net/minecraft/world/entity/LivingEntity
    //   219: ifeq -> 243
    //   222: aload #7
    //   224: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   227: ldc 'cnt_target'
    //   229: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   232: ldc2_w 6.0
    //   235: dcmpl
    //   236: ifle -> 243
    //   239: iconst_1
    //   240: goto -> 244
    //   243: iconst_0
    //   244: istore #8
    //   246: iload #8
    //   248: istore #9
    //   250: iload #9
    //   252: ifeq -> 342
    //   255: aload #7
    //   257: instanceof net/minecraft/world/entity/Mob
    //   260: ifeq -> 278
    //   263: aload #7
    //   265: checkcast net/minecraft/world/entity/Mob
    //   268: astore #51
    //   270: aload #51
    //   272: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   275: goto -> 279
    //   278: aconst_null
    //   279: invokevirtual m_20185_ : ()D
    //   282: dstore #24
    //   284: aload #7
    //   286: instanceof net/minecraft/world/entity/Mob
    //   289: ifeq -> 307
    //   292: aload #7
    //   294: checkcast net/minecraft/world/entity/Mob
    //   297: astore #51
    //   299: aload #51
    //   301: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   304: goto -> 308
    //   307: aconst_null
    //   308: invokevirtual m_20186_ : ()D
    //   311: dstore #26
    //   313: aload #7
    //   315: instanceof net/minecraft/world/entity/Mob
    //   318: ifeq -> 336
    //   321: aload #7
    //   323: checkcast net/minecraft/world/entity/Mob
    //   326: astore #51
    //   328: aload #51
    //   330: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   333: goto -> 337
    //   336: aconst_null
    //   337: invokevirtual m_20189_ : ()D
    //   340: dstore #28
    //   342: aload #7
    //   344: invokevirtual m_20160_ : ()Z
    //   347: ifeq -> 567
    //   350: iconst_1
    //   351: istore #8
    //   353: aload #7
    //   355: invokevirtual m_146895_ : ()Lnet/minecraft/world/entity/Entity;
    //   358: instanceof net/minecraft/world/entity/LivingEntity
    //   361: ifeq -> 567
    //   364: aload #7
    //   366: invokevirtual m_146895_ : ()Lnet/minecraft/world/entity/Entity;
    //   369: instanceof net/minecraft/world/entity/player/Player
    //   372: ifeq -> 392
    //   375: iconst_0
    //   376: istore #9
    //   378: aload #7
    //   380: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   383: ldc 'cnt_target'
    //   385: dconst_0
    //   386: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   389: goto -> 567
    //   392: aload #7
    //   394: invokevirtual m_146895_ : ()Lnet/minecraft/world/entity/Entity;
    //   397: astore #52
    //   399: aload #52
    //   401: instanceof net/minecraft/world/entity/Mob
    //   404: ifeq -> 422
    //   407: aload #52
    //   409: checkcast net/minecraft/world/entity/Mob
    //   412: astore #51
    //   414: aload #51
    //   416: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   419: goto -> 423
    //   422: aconst_null
    //   423: instanceof net/minecraft/world/entity/LivingEntity
    //   426: ifeq -> 567
    //   429: aload #7
    //   431: invokevirtual m_146895_ : ()Lnet/minecraft/world/entity/Entity;
    //   434: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   437: ldc 'cnt_target'
    //   439: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   442: ldc2_w 6.0
    //   445: dcmpl
    //   446: ifle -> 567
    //   449: iconst_1
    //   450: istore #9
    //   452: aload #7
    //   454: invokevirtual m_146895_ : ()Lnet/minecraft/world/entity/Entity;
    //   457: astore #53
    //   459: aload #53
    //   461: instanceof net/minecraft/world/entity/Mob
    //   464: ifeq -> 482
    //   467: aload #53
    //   469: checkcast net/minecraft/world/entity/Mob
    //   472: astore #52
    //   474: aload #52
    //   476: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   479: goto -> 483
    //   482: aconst_null
    //   483: invokevirtual m_20185_ : ()D
    //   486: dstore #24
    //   488: aload #7
    //   490: invokevirtual m_146895_ : ()Lnet/minecraft/world/entity/Entity;
    //   493: astore #53
    //   495: aload #53
    //   497: instanceof net/minecraft/world/entity/Mob
    //   500: ifeq -> 518
    //   503: aload #53
    //   505: checkcast net/minecraft/world/entity/Mob
    //   508: astore #52
    //   510: aload #52
    //   512: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   515: goto -> 519
    //   518: aconst_null
    //   519: invokevirtual m_20186_ : ()D
    //   522: dstore #26
    //   524: aload #7
    //   526: invokevirtual m_146895_ : ()Lnet/minecraft/world/entity/Entity;
    //   529: astore #53
    //   531: aload #53
    //   533: instanceof net/minecraft/world/entity/Mob
    //   536: ifeq -> 554
    //   539: aload #53
    //   541: checkcast net/minecraft/world/entity/Mob
    //   544: astore #52
    //   546: aload #52
    //   548: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   551: goto -> 555
    //   554: aconst_null
    //   555: invokevirtual m_20189_ : ()D
    //   558: dstore #28
    //   560: aload #7
    //   562: invokevirtual m_146895_ : ()Lnet/minecraft/world/entity/Entity;
    //   565: astore #11
    //   567: iload #9
    //   569: ifeq -> 1380
    //   572: aload #7
    //   574: invokevirtual m_20096_ : ()Z
    //   577: ifeq -> 1380
    //   580: aload #7
    //   582: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   585: invokevirtual m_7096_ : ()D
    //   588: aload #7
    //   590: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   593: invokevirtual m_7096_ : ()D
    //   596: dmul
    //   597: aload #7
    //   599: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   602: invokevirtual m_7094_ : ()D
    //   605: aload #7
    //   607: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   610: invokevirtual m_7094_ : ()D
    //   613: dmul
    //   614: dadd
    //   615: invokestatic sqrt : (D)D
    //   618: ldc2_w 72.0
    //   621: dmul
    //   622: invokestatic round : (D)J
    //   625: l2d
    //   626: dstore #18
    //   628: dload #18
    //   630: ldc2_w 0.2
    //   633: dcmpl
    //   634: iflt -> 950
    //   637: aload #7
    //   639: invokevirtual m_146908_ : ()F
    //   642: ldc 360.0
    //   644: frem
    //   645: f2d
    //   646: dstore #32
    //   648: dload #24
    //   650: dload #26
    //   652: dload #28
    //   654: aload #7
    //   656: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   659: aload #7
    //   661: astore #51
    //   663: aload #51
    //   665: aload #7
    //   667: invokevirtual m_146908_ : ()F
    //   670: ldc 360.0
    //   672: frem
    //   673: invokevirtual m_146922_ : (F)V
    //   676: aload #51
    //   678: fconst_0
    //   679: invokevirtual m_146926_ : (F)V
    //   682: aload #51
    //   684: aload #51
    //   686: invokevirtual m_146908_ : ()F
    //   689: invokevirtual m_5618_ : (F)V
    //   692: aload #51
    //   694: aload #51
    //   696: invokevirtual m_146908_ : ()F
    //   699: invokevirtual m_5616_ : (F)V
    //   702: aload #51
    //   704: aload #51
    //   706: invokevirtual m_146908_ : ()F
    //   709: putfield f_19859_ : F
    //   712: aload #51
    //   714: aload #51
    //   716: invokevirtual m_146909_ : ()F
    //   719: putfield f_19860_ : F
    //   722: aload #51
    //   724: instanceof net/minecraft/world/entity/LivingEntity
    //   727: ifeq -> 757
    //   730: aload #51
    //   732: checkcast net/minecraft/world/entity/LivingEntity
    //   735: astore #52
    //   737: aload #52
    //   739: aload #52
    //   741: invokevirtual m_146908_ : ()F
    //   744: putfield f_20884_ : F
    //   747: aload #52
    //   749: aload #52
    //   751: invokevirtual m_146908_ : ()F
    //   754: putfield f_20886_ : F
    //   757: aload #7
    //   759: invokevirtual m_146908_ : ()F
    //   762: f2d
    //   763: dload #32
    //   765: dsub
    //   766: dstore #36
    //   768: dload #36
    //   770: ldc2_w 180.0
    //   773: dcmpl
    //   774: iflt -> 786
    //   777: dload #36
    //   779: ldc2_w 360.0
    //   782: dcmpg
    //   783: iflt -> 802
    //   786: dload #36
    //   788: ldc2_w -180.0
    //   791: dcmpl
    //   792: iflt -> 831
    //   795: dload #36
    //   797: dconst_0
    //   798: dcmpg
    //   799: ifge -> 831
    //   802: dload #32
    //   804: ldc2_w 360.0
    //   807: dload #36
    //   809: invokestatic abs : (D)D
    //   812: dsub
    //   813: dload #36
    //   815: invokestatic abs : (D)D
    //   818: invokestatic min : (DD)D
    //   821: ldc2_w 16.0
    //   824: ddiv
    //   825: dsub
    //   826: dstore #32
    //   828: goto -> 857
    //   831: dload #32
    //   833: ldc2_w 360.0
    //   836: dload #36
    //   838: invokestatic abs : (D)D
    //   841: dsub
    //   842: dload #36
    //   844: invokestatic abs : (D)D
    //   847: invokestatic min : (DD)D
    //   850: ldc2_w 16.0
    //   853: ddiv
    //   854: dadd
    //   855: dstore #32
    //   857: aload #7
    //   859: astore #51
    //   861: aload #51
    //   863: dload #32
    //   865: d2f
    //   866: invokevirtual m_146922_ : (F)V
    //   869: aload #51
    //   871: fconst_0
    //   872: invokevirtual m_146926_ : (F)V
    //   875: aload #51
    //   877: aload #51
    //   879: invokevirtual m_146908_ : ()F
    //   882: invokevirtual m_5618_ : (F)V
    //   885: aload #51
    //   887: aload #51
    //   889: invokevirtual m_146908_ : ()F
    //   892: invokevirtual m_5616_ : (F)V
    //   895: aload #51
    //   897: aload #51
    //   899: invokevirtual m_146908_ : ()F
    //   902: putfield f_19859_ : F
    //   905: aload #51
    //   907: aload #51
    //   909: invokevirtual m_146909_ : ()F
    //   912: putfield f_19860_ : F
    //   915: aload #51
    //   917: instanceof net/minecraft/world/entity/LivingEntity
    //   920: ifeq -> 950
    //   923: aload #51
    //   925: checkcast net/minecraft/world/entity/LivingEntity
    //   928: astore #52
    //   930: aload #52
    //   932: aload #52
    //   934: invokevirtual m_146908_ : ()F
    //   937: putfield f_20884_ : F
    //   940: aload #52
    //   942: aload #52
    //   944: invokevirtual m_146908_ : ()F
    //   947: putfield f_20886_ : F
    //   950: aload #7
    //   952: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   955: ldc 'x_power'
    //   957: aload #7
    //   959: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   962: getfield f_82479_ : D
    //   965: ldc2_w 3.0
    //   968: dmul
    //   969: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   972: aload #7
    //   974: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   977: ldc 'y_power'
    //   979: aload #7
    //   981: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   984: getfield f_82480_ : D
    //   987: ldc2_w 3.0
    //   990: dmul
    //   991: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   994: aload #7
    //   996: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   999: ldc 'z_power'
    //   1001: aload #7
    //   1003: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1006: getfield f_82481_ : D
    //   1009: ldc2_w 3.0
    //   1012: dmul
    //   1013: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1016: aload #7
    //   1018: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1021: invokevirtual m_7096_ : ()D
    //   1024: aload #7
    //   1026: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1029: invokevirtual m_7096_ : ()D
    //   1032: dmul
    //   1033: aload #7
    //   1035: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1038: invokevirtual m_7094_ : ()D
    //   1041: aload #7
    //   1043: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1046: invokevirtual m_7094_ : ()D
    //   1049: dmul
    //   1050: dadd
    //   1051: invokestatic sqrt : (D)D
    //   1054: ldc2_w 0.4
    //   1057: dadd
    //   1058: dstore #42
    //   1060: aload #7
    //   1062: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1065: invokevirtual m_7096_ : ()D
    //   1068: aload #7
    //   1070: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1073: ldc 'x_power'
    //   1075: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1078: ldc2_w 3.0
    //   1081: dmul
    //   1082: dcmpl
    //   1083: ifle -> 1103
    //   1086: aload #7
    //   1088: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1091: invokevirtual m_7096_ : ()D
    //   1094: ldc2_w 0.2
    //   1097: dsub
    //   1098: dstore #12
    //   1100: goto -> 1117
    //   1103: aload #7
    //   1105: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1108: invokevirtual m_7096_ : ()D
    //   1111: ldc2_w 0.2
    //   1114: dadd
    //   1115: dstore #12
    //   1117: aload #7
    //   1119: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1122: invokevirtual m_7094_ : ()D
    //   1125: aload #7
    //   1127: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1130: ldc 'z_power'
    //   1132: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1135: ldc2_w 3.0
    //   1138: dmul
    //   1139: dcmpl
    //   1140: ifle -> 1160
    //   1143: aload #7
    //   1145: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1148: invokevirtual m_7094_ : ()D
    //   1151: ldc2_w 0.2
    //   1154: dsub
    //   1155: dstore #16
    //   1157: goto -> 1174
    //   1160: aload #7
    //   1162: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1165: invokevirtual m_7094_ : ()D
    //   1168: ldc2_w 0.2
    //   1171: dadd
    //   1172: dstore #16
    //   1174: dload #12
    //   1176: ldc2_w 2.0
    //   1179: invokestatic pow : (DD)D
    //   1182: dload #16
    //   1184: ldc2_w 2.0
    //   1187: invokestatic pow : (DD)D
    //   1190: dadd
    //   1191: invokestatic sqrt : (D)D
    //   1194: dstore #40
    //   1196: dload #40
    //   1198: dconst_0
    //   1199: dcmpl
    //   1200: ifle -> 1231
    //   1203: dload #40
    //   1205: dload #42
    //   1207: dcmpg
    //   1208: ifge -> 1231
    //   1211: dload #12
    //   1213: dload #42
    //   1215: dload #40
    //   1217: ddiv
    //   1218: dmul
    //   1219: dstore #12
    //   1221: dload #16
    //   1223: dload #42
    //   1225: dload #40
    //   1227: ddiv
    //   1228: dmul
    //   1229: dstore #16
    //   1231: aload #7
    //   1233: new net/minecraft/world/phys/Vec3
    //   1236: dup
    //   1237: dload #12
    //   1239: aload #7
    //   1241: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1244: invokevirtual m_7098_ : ()D
    //   1247: dload #16
    //   1249: invokespecial <init> : (DDD)V
    //   1252: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1255: aload #11
    //   1257: instanceof net/minecraft/world/entity/LivingEntity
    //   1260: ifeq -> 1380
    //   1263: aload #11
    //   1265: astore #51
    //   1267: aload #51
    //   1269: dload #32
    //   1271: d2f
    //   1272: invokevirtual m_146922_ : (F)V
    //   1275: aload #51
    //   1277: fconst_0
    //   1278: invokevirtual m_146926_ : (F)V
    //   1281: aload #51
    //   1283: aload #51
    //   1285: invokevirtual m_146908_ : ()F
    //   1288: invokevirtual m_5618_ : (F)V
    //   1291: aload #51
    //   1293: aload #51
    //   1295: invokevirtual m_146908_ : ()F
    //   1298: invokevirtual m_5616_ : (F)V
    //   1301: aload #51
    //   1303: aload #51
    //   1305: invokevirtual m_146908_ : ()F
    //   1308: putfield f_19859_ : F
    //   1311: aload #51
    //   1313: aload #51
    //   1315: invokevirtual m_146909_ : ()F
    //   1318: putfield f_19860_ : F
    //   1321: aload #51
    //   1323: instanceof net/minecraft/world/entity/LivingEntity
    //   1326: ifeq -> 1356
    //   1329: aload #51
    //   1331: checkcast net/minecraft/world/entity/LivingEntity
    //   1334: astore #52
    //   1336: aload #52
    //   1338: aload #52
    //   1340: invokevirtual m_146908_ : ()F
    //   1343: putfield f_20884_ : F
    //   1346: aload #52
    //   1348: aload #52
    //   1350: invokevirtual m_146908_ : ()F
    //   1353: putfield f_20886_ : F
    //   1356: aload #11
    //   1358: new net/minecraft/world/phys/Vec3
    //   1361: dup
    //   1362: dload #12
    //   1364: aload #11
    //   1366: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1369: invokevirtual m_7098_ : ()D
    //   1372: dload #16
    //   1374: invokespecial <init> : (DDD)V
    //   1377: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1380: iload #8
    //   1382: ifeq -> 2168
    //   1385: aload #7
    //   1387: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1390: ldc 'cnt_x'
    //   1392: aload #7
    //   1394: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1397: ldc 'cnt_x'
    //   1399: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1402: dconst_1
    //   1403: dadd
    //   1404: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1407: aload #7
    //   1409: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1412: invokevirtual m_7096_ : ()D
    //   1415: aload #7
    //   1417: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1420: invokevirtual m_7096_ : ()D
    //   1423: dmul
    //   1424: aload #7
    //   1426: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1429: invokevirtual m_7094_ : ()D
    //   1432: aload #7
    //   1434: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1437: invokevirtual m_7094_ : ()D
    //   1440: dmul
    //   1441: dadd
    //   1442: invokestatic sqrt : (D)D
    //   1445: ldc2_w 72.0
    //   1448: dmul
    //   1449: invokestatic round : (D)J
    //   1452: l2d
    //   1453: dstore #18
    //   1455: aload #7
    //   1457: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1460: ldc 'old_power'
    //   1462: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1465: dload #18
    //   1467: dsub
    //   1468: ldc2_w 8.0
    //   1471: dcmpl
    //   1472: ifle -> 1635
    //   1475: aload #7
    //   1477: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1480: ldc 'old_power'
    //   1482: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1485: ldc2_w 40.0
    //   1488: dcmpl
    //   1489: ifle -> 1635
    //   1492: aload #7
    //   1494: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1497: ldc 'cnt_x'
    //   1499: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1502: ldc2_w 10.0
    //   1505: dcmpl
    //   1506: ifle -> 1635
    //   1509: aload #7
    //   1511: invokevirtual m_20096_ : ()Z
    //   1514: ifeq -> 1635
    //   1517: aload #7
    //   1519: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1522: ldc 'cnt_x'
    //   1524: dconst_0
    //   1525: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1528: aload_0
    //   1529: instanceof net/minecraft/world/level/Level
    //   1532: ifeq -> 1635
    //   1535: aload_0
    //   1536: checkcast net/minecraft/world/level/Level
    //   1539: astore #51
    //   1541: aload #51
    //   1543: invokevirtual m_5776_ : ()Z
    //   1546: ifne -> 1595
    //   1549: aload #51
    //   1551: aconst_null
    //   1552: dload_1
    //   1553: dload_3
    //   1554: dload #5
    //   1556: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1559: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1562: new net/minecraft/resources/ResourceLocation
    //   1565: dup
    //   1566: ldc_w 'entity.generic.explode'
    //   1569: invokespecial <init> : (Ljava/lang/String;)V
    //   1572: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1577: checkcast net/minecraft/sounds/SoundEvent
    //   1580: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1583: ldc_w 0.5
    //   1586: ldc_w 1.5
    //   1589: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1592: goto -> 1635
    //   1595: aload #51
    //   1597: dload_1
    //   1598: dload_3
    //   1599: dload #5
    //   1601: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1604: new net/minecraft/resources/ResourceLocation
    //   1607: dup
    //   1608: ldc_w 'entity.generic.explode'
    //   1611: invokespecial <init> : (Ljava/lang/String;)V
    //   1614: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1619: checkcast net/minecraft/sounds/SoundEvent
    //   1622: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1625: ldc_w 0.5
    //   1628: ldc_w 1.5
    //   1631: iconst_0
    //   1632: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1635: aload #7
    //   1637: instanceof net/minecraft/world/entity/LivingEntity
    //   1640: ifeq -> 1661
    //   1643: aload #7
    //   1645: checkcast net/minecraft/world/entity/LivingEntity
    //   1648: astore #51
    //   1650: aload #51
    //   1652: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
    //   1655: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1658: ifne -> 1740
    //   1661: dload #18
    //   1663: ldc2_w 4.0
    //   1666: ddiv
    //   1667: ldc2_w 4.0
    //   1670: dsub
    //   1671: invokestatic round : (D)J
    //   1674: l2d
    //   1675: dstore #20
    //   1677: dload #20
    //   1679: ldc2_w 5.0
    //   1682: dcmpl
    //   1683: ifle -> 1691
    //   1686: ldc2_w 5.0
    //   1689: dstore #20
    //   1691: aload #7
    //   1693: instanceof net/minecraft/world/entity/LivingEntity
    //   1696: ifeq -> 1740
    //   1699: aload #7
    //   1701: checkcast net/minecraft/world/entity/LivingEntity
    //   1704: astore #52
    //   1706: aload #52
    //   1708: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1711: invokevirtual m_5776_ : ()Z
    //   1714: ifne -> 1740
    //   1717: aload #52
    //   1719: new net/minecraft/world/effect/MobEffectInstance
    //   1722: dup
    //   1723: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
    //   1726: bipush #10
    //   1728: dload #20
    //   1730: d2i
    //   1731: iconst_0
    //   1732: iconst_0
    //   1733: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1736: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1739: pop
    //   1740: dload #18
    //   1742: dconst_1
    //   1743: dcmpl
    //   1744: ifle -> 2153
    //   1747: aload #7
    //   1749: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1752: ldc_w 'start'
    //   1755: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1758: ifne -> 1872
    //   1761: aload #7
    //   1763: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1766: ldc_w 'start'
    //   1769: iconst_1
    //   1770: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1773: aload_0
    //   1774: instanceof net/minecraft/world/level/Level
    //   1777: ifeq -> 1872
    //   1780: aload_0
    //   1781: checkcast net/minecraft/world/level/Level
    //   1784: astore #51
    //   1786: aload #51
    //   1788: invokevirtual m_5776_ : ()Z
    //   1791: ifne -> 1836
    //   1794: aload #51
    //   1796: aconst_null
    //   1797: dload_1
    //   1798: dload_3
    //   1799: dload #5
    //   1801: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1804: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1807: new net/minecraft/resources/ResourceLocation
    //   1810: dup
    //   1811: ldc_w 'entity.wither.shoot'
    //   1814: invokespecial <init> : (Ljava/lang/String;)V
    //   1817: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1822: checkcast net/minecraft/sounds/SoundEvent
    //   1825: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1828: fconst_1
    //   1829: fconst_1
    //   1830: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1833: goto -> 1872
    //   1836: aload #51
    //   1838: dload_1
    //   1839: dload_3
    //   1840: dload #5
    //   1842: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1845: new net/minecraft/resources/ResourceLocation
    //   1848: dup
    //   1849: ldc_w 'entity.wither.shoot'
    //   1852: invokespecial <init> : (Ljava/lang/String;)V
    //   1855: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1860: checkcast net/minecraft/sounds/SoundEvent
    //   1863: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1866: fconst_1
    //   1867: fconst_1
    //   1868: iconst_0
    //   1869: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1872: aload_0
    //   1873: instanceof net/minecraft/server/level/ServerLevel
    //   1876: ifeq -> 1961
    //   1879: aload_0
    //   1880: checkcast net/minecraft/server/level/ServerLevel
    //   1883: astore #51
    //   1885: aload #51
    //   1887: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1890: aload #7
    //   1892: invokevirtual m_20185_ : ()D
    //   1895: aload #7
    //   1897: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1900: getfield f_82479_ : D
    //   1903: ldc2_w -3.0
    //   1906: dmul
    //   1907: dload #44
    //   1909: dmul
    //   1910: dadd
    //   1911: aload #7
    //   1913: invokevirtual m_20186_ : ()D
    //   1916: ldc2_w 0.3
    //   1919: dload #44
    //   1921: dmul
    //   1922: dadd
    //   1923: aload #7
    //   1925: invokevirtual m_20189_ : ()D
    //   1928: aload #7
    //   1930: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1933: getfield f_82481_ : D
    //   1936: ldc2_w -3.0
    //   1939: dmul
    //   1940: dload #44
    //   1942: dmul
    //   1943: dadd
    //   1944: iconst_1
    //   1945: ldc2_w 0.1
    //   1948: ldc2_w 0.1
    //   1951: ldc2_w 0.1
    //   1954: ldc2_w 0.03
    //   1957: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1960: pop
    //   1961: dconst_0
    //   1962: dstore #30
    //   1964: aload #7
    //   1966: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1969: ldc_w 'x_knockback'
    //   1972: aload #7
    //   1974: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1977: invokevirtual m_7096_ : ()D
    //   1980: ldc2_w 1.5
    //   1983: dmul
    //   1984: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1987: aload #7
    //   1989: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1992: ldc_w 'z_knockback'
    //   1995: aload #7
    //   1997: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2000: invokevirtual m_7094_ : ()D
    //   2003: ldc2_w 1.5
    //   2006: dmul
    //   2007: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2010: aload #7
    //   2012: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2015: ldc_w 'skill'
    //   2018: dconst_1
    //   2019: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2022: aload #7
    //   2024: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2027: ldc_w 'Damage'
    //   2030: dload #18
    //   2032: ldc2_w 0.2
    //   2035: dmul
    //   2036: ldc2_w 24.0
    //   2039: invokestatic min : (DD)D
    //   2042: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2045: aload #7
    //   2047: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2050: ldc_w 'Range'
    //   2053: ldc_w 3.0
    //   2056: aload #7
    //   2058: invokevirtual m_20205_ : ()F
    //   2061: fadd
    //   2062: f2d
    //   2063: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2066: aload #7
    //   2068: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2071: ldc_w 'knockback'
    //   2074: ldc2_w 0.5
    //   2077: dload #18
    //   2079: ldc2_w 0.2
    //   2082: dmul
    //   2083: ldc2_w 4.0
    //   2086: invokestatic min : (DD)D
    //   2089: dadd
    //   2090: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2093: aload #7
    //   2095: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2098: ldc_w 'attack'
    //   2101: iconst_1
    //   2102: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2105: aload_0
    //   2106: aload #7
    //   2108: invokevirtual m_20185_ : ()D
    //   2111: aload #7
    //   2113: invokevirtual m_20186_ : ()D
    //   2116: aload #7
    //   2118: invokevirtual m_20206_ : ()F
    //   2121: f2d
    //   2122: ldc2_w 0.5
    //   2125: dmul
    //   2126: dadd
    //   2127: aload #7
    //   2129: invokevirtual m_20189_ : ()D
    //   2132: aload #7
    //   2134: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2137: aload #7
    //   2139: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2142: ldc_w 'skill'
    //   2145: dload #30
    //   2147: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2150: goto -> 2179
    //   2153: aload #7
    //   2155: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2158: ldc_w 'start'
    //   2161: iconst_0
    //   2162: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2165: goto -> 2179
    //   2168: aload #7
    //   2170: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2173: ldc 'cnt_x'
    //   2175: dconst_0
    //   2176: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2179: aload #7
    //   2181: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2184: ldc 'old_power'
    //   2186: dload #18
    //   2188: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2191: goto -> 2709
    //   2194: aload #7
    //   2196: invokevirtual m_20185_ : ()D
    //   2199: dstore #24
    //   2201: aload #7
    //   2203: invokevirtual m_20186_ : ()D
    //   2206: aload #7
    //   2208: invokevirtual m_20206_ : ()F
    //   2211: f2d
    //   2212: ldc2_w 0.5
    //   2215: dmul
    //   2216: dadd
    //   2217: dstore #26
    //   2219: aload #7
    //   2221: invokevirtual m_20189_ : ()D
    //   2224: dstore #28
    //   2226: aload #7
    //   2228: instanceof net/mcreator/jujutsucraft/entity/HumanCarEntity
    //   2231: ifeq -> 2478
    //   2234: aload_0
    //   2235: instanceof net/minecraft/server/level/ServerLevel
    //   2238: ifeq -> 2326
    //   2241: aload_0
    //   2242: checkcast net/minecraft/server/level/ServerLevel
    //   2245: astore #50
    //   2247: aload #50
    //   2249: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BLOOD_RED : Lnet/minecraftforge/registries/RegistryObject;
    //   2252: invokevirtual get : ()Ljava/lang/Object;
    //   2255: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2258: aload #7
    //   2260: invokevirtual m_20185_ : ()D
    //   2263: aload #7
    //   2265: invokevirtual m_20186_ : ()D
    //   2268: aload #7
    //   2270: invokevirtual m_20206_ : ()F
    //   2273: f2d
    //   2274: ldc2_w 0.5
    //   2277: dmul
    //   2278: dadd
    //   2279: aload #7
    //   2281: invokevirtual m_20189_ : ()D
    //   2284: ldc2_w 2.0
    //   2287: dload #44
    //   2289: dmul
    //   2290: d2i
    //   2291: aload #7
    //   2293: invokevirtual m_20205_ : ()F
    //   2296: f2d
    //   2297: ldc2_w 0.2
    //   2300: dmul
    //   2301: aload #7
    //   2303: invokevirtual m_20206_ : ()F
    //   2306: f2d
    //   2307: ldc2_w 0.2
    //   2310: dmul
    //   2311: aload #7
    //   2313: invokevirtual m_20205_ : ()F
    //   2316: f2d
    //   2317: ldc2_w 0.2
    //   2320: dmul
    //   2321: dconst_1
    //   2322: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2325: pop
    //   2326: aload #7
    //   2328: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2331: ldc_w 'cnt3'
    //   2334: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2337: dconst_0
    //   2338: dcmpl
    //   2339: ifne -> 2709
    //   2342: aload #7
    //   2344: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2347: ldc_w 'cnt3'
    //   2350: dconst_1
    //   2351: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2354: aload_0
    //   2355: instanceof net/minecraft/world/level/Level
    //   2358: ifeq -> 2475
    //   2361: aload_0
    //   2362: checkcast net/minecraft/world/level/Level
    //   2365: astore #50
    //   2367: aload #50
    //   2369: invokevirtual m_5776_ : ()Z
    //   2372: ifne -> 2428
    //   2375: aload #50
    //   2377: aconst_null
    //   2378: dload #24
    //   2380: dload #26
    //   2382: dload #28
    //   2384: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2387: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2390: new net/minecraft/resources/ResourceLocation
    //   2393: dup
    //   2394: ldc_w 'jujutsucraft:crush'
    //   2397: invokespecial <init> : (Ljava/lang/String;)V
    //   2400: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2405: checkcast net/minecraft/sounds/SoundEvent
    //   2408: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2411: ldc_w 0.5
    //   2414: ldc2_w 0.5
    //   2417: invokestatic random : ()D
    //   2420: dadd
    //   2421: d2f
    //   2422: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2425: goto -> 2475
    //   2428: aload #50
    //   2430: dload #24
    //   2432: dload #26
    //   2434: dload #28
    //   2436: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2439: new net/minecraft/resources/ResourceLocation
    //   2442: dup
    //   2443: ldc_w 'jujutsucraft:crush'
    //   2446: invokespecial <init> : (Ljava/lang/String;)V
    //   2449: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2454: checkcast net/minecraft/sounds/SoundEvent
    //   2457: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2460: ldc_w 0.5
    //   2463: ldc2_w 0.5
    //   2466: invokestatic random : ()D
    //   2469: dadd
    //   2470: d2f
    //   2471: iconst_0
    //   2472: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2475: goto -> 2709
    //   2478: aload_0
    //   2479: instanceof net/minecraft/server/level/ServerLevel
    //   2482: ifeq -> 2564
    //   2485: aload_0
    //   2486: checkcast net/minecraft/server/level/ServerLevel
    //   2489: astore #50
    //   2491: aload #50
    //   2493: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2496: aload #7
    //   2498: invokevirtual m_20185_ : ()D
    //   2501: aload #7
    //   2503: invokevirtual m_20186_ : ()D
    //   2506: aload #7
    //   2508: invokevirtual m_20206_ : ()F
    //   2511: f2d
    //   2512: ldc2_w 0.5
    //   2515: dmul
    //   2516: dadd
    //   2517: aload #7
    //   2519: invokevirtual m_20189_ : ()D
    //   2522: ldc2_w 2.0
    //   2525: dload #44
    //   2527: dmul
    //   2528: d2i
    //   2529: aload #7
    //   2531: invokevirtual m_20205_ : ()F
    //   2534: f2d
    //   2535: ldc2_w 0.2
    //   2538: dmul
    //   2539: aload #7
    //   2541: invokevirtual m_20206_ : ()F
    //   2544: f2d
    //   2545: ldc2_w 0.2
    //   2548: dmul
    //   2549: aload #7
    //   2551: invokevirtual m_20205_ : ()F
    //   2554: f2d
    //   2555: ldc2_w 0.2
    //   2558: dmul
    //   2559: dconst_1
    //   2560: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2563: pop
    //   2564: aload #7
    //   2566: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2569: ldc_w 'cnt3'
    //   2572: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2575: dconst_0
    //   2576: dcmpl
    //   2577: ifne -> 2709
    //   2580: aload #7
    //   2582: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2585: ldc_w 'cnt3'
    //   2588: dconst_1
    //   2589: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2592: aload_0
    //   2593: instanceof net/minecraft/world/level/Level
    //   2596: ifeq -> 2709
    //   2599: aload_0
    //   2600: checkcast net/minecraft/world/level/Level
    //   2603: astore #50
    //   2605: aload #50
    //   2607: invokevirtual m_5776_ : ()Z
    //   2610: ifne -> 2664
    //   2613: aload #50
    //   2615: aconst_null
    //   2616: dload #24
    //   2618: dload #26
    //   2620: dload #28
    //   2622: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2625: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2628: new net/minecraft/resources/ResourceLocation
    //   2631: dup
    //   2632: ldc_w 'entity.generic.explode'
    //   2635: invokespecial <init> : (Ljava/lang/String;)V
    //   2638: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2643: checkcast net/minecraft/sounds/SoundEvent
    //   2646: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2649: fconst_1
    //   2650: ldc2_w 0.5
    //   2653: invokestatic random : ()D
    //   2656: dadd
    //   2657: d2f
    //   2658: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2661: goto -> 2709
    //   2664: aload #50
    //   2666: dload #24
    //   2668: dload #26
    //   2670: dload #28
    //   2672: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2675: new net/minecraft/resources/ResourceLocation
    //   2678: dup
    //   2679: ldc_w 'entity.generic.explode'
    //   2682: invokespecial <init> : (Ljava/lang/String;)V
    //   2685: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2690: checkcast net/minecraft/sounds/SoundEvent
    //   2693: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2696: fconst_1
    //   2697: ldc2_w 0.5
    //   2700: invokestatic random : ()D
    //   2703: dadd
    //   2704: d2f
    //   2705: iconst_0
    //   2706: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2709: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #29	-> 0
    //   #30	-> 5
    //   #31	-> 6
    //   #32	-> 9
    //   #33	-> 12
    //   #34	-> 16
    //   #35	-> 19
    //   #36	-> 22
    //   #37	-> 25
    //   #38	-> 28
    //   #39	-> 31
    //   #40	-> 34
    //   #41	-> 37
    //   #42	-> 40
    //   #43	-> 43
    //   #44	-> 46
    //   #45	-> 49
    //   #46	-> 52
    //   #47	-> 55
    //   #48	-> 58
    //   #49	-> 61
    //   #50	-> 64
    //   #51	-> 67
    //   #52	-> 70
    //   #53	-> 73
    //   #54	-> 76
    //   #55	-> 83
    //   #56	-> 91
    //   #57	-> 123
    //   #58	-> 139
    //   #59	-> 152
    //   #60	-> 163
    //   #63	-> 168
    //   #64	-> 183
    //   #65	-> 192
    //   #66	-> 246
    //   #67	-> 250
    //   #68	-> 255
    //   #69	-> 284
    //   #70	-> 313
    //   #72	-> 342
    //   #73	-> 350
    //   #74	-> 353
    //   #75	-> 364
    //   #76	-> 375
    //   #77	-> 378
    //   #79	-> 392
    //   #80	-> 449
    //   #81	-> 452
    //   #82	-> 488
    //   #83	-> 524
    //   #84	-> 560
    //   #89	-> 567
    //   #90	-> 580
    //   #91	-> 628
    //   #92	-> 637
    //   #93	-> 648
    //   #95	-> 659
    //   #96	-> 663
    //   #97	-> 676
    //   #98	-> 682
    //   #99	-> 692
    //   #100	-> 702
    //   #101	-> 712
    //   #102	-> 722
    //   #103	-> 737
    //   #104	-> 747
    //   #107	-> 757
    //   #108	-> 768
    //   #109	-> 802
    //   #111	-> 831
    //   #114	-> 857
    //   #115	-> 861
    //   #116	-> 869
    //   #117	-> 875
    //   #118	-> 885
    //   #119	-> 895
    //   #120	-> 905
    //   #121	-> 915
    //   #122	-> 930
    //   #123	-> 940
    //   #127	-> 950
    //   #128	-> 972
    //   #129	-> 994
    //   #130	-> 1016
    //   #131	-> 1060
    //   #132	-> 1086
    //   #134	-> 1103
    //   #136	-> 1117
    //   #137	-> 1143
    //   #139	-> 1160
    //   #141	-> 1174
    //   #142	-> 1196
    //   #143	-> 1211
    //   #144	-> 1221
    //   #146	-> 1231
    //   #147	-> 1255
    //   #149	-> 1263
    //   #150	-> 1267
    //   #151	-> 1275
    //   #152	-> 1281
    //   #153	-> 1291
    //   #154	-> 1301
    //   #155	-> 1311
    //   #156	-> 1321
    //   #157	-> 1336
    //   #158	-> 1346
    //   #161	-> 1356
    //   #164	-> 1380
    //   #165	-> 1385
    //   #166	-> 1407
    //   #167	-> 1455
    //   #168	-> 1492
    //   #169	-> 1509
    //   #170	-> 1517
    //   #171	-> 1528
    //   #172	-> 1541
    //   #173	-> 1549
    //   #175	-> 1595
    //   #181	-> 1635
    //   #182	-> 1661
    //   #183	-> 1677
    //   #184	-> 1686
    //   #186	-> 1691
    //   #187	-> 1717
    //   #189	-> 1740
    //   #190	-> 1747
    //   #191	-> 1761
    //   #192	-> 1773
    //   #193	-> 1786
    //   #194	-> 1794
    //   #196	-> 1836
    //   #200	-> 1872
    //   #201	-> 1885
    //   #203	-> 1961
    //   #204	-> 1964
    //   #205	-> 1987
    //   #206	-> 2010
    //   #207	-> 2022
    //   #208	-> 2045
    //   #209	-> 2066
    //   #210	-> 2093
    //   #211	-> 2105
    //   #212	-> 2137
    //   #214	-> 2153
    //   #217	-> 2168
    //   #219	-> 2179
    //   #222	-> 2194
    //   #223	-> 2201
    //   #224	-> 2219
    //   #225	-> 2226
    //   #226	-> 2234
    //   #227	-> 2247
    //   #228	-> 2293
    //   #227	-> 2322
    //   #229	-> 2326
    //   #230	-> 2342
    //   #231	-> 2354
    //   #232	-> 2367
    //   #233	-> 2375
    //   #235	-> 2428
    //   #240	-> 2478
    //   #241	-> 2491
    //   #242	-> 2551
    //   #241	-> 2560
    //   #243	-> 2564
    //   #244	-> 2580
    //   #245	-> 2592
    //   #246	-> 2605
    //   #247	-> 2613
    //   #249	-> 2664
    //   #255	-> 2709
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   106	17	50	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   183	9	51	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   207	8	51	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   270	8	51	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   299	8	51	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   328	8	51	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   414	8	51	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   474	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   510	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   546	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   737	20	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   663	94	51	_ent	Lnet/minecraft/world/entity/Entity;
    //   930	20	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   861	89	51	_ent	Lnet/minecraft/world/entity/Entity;
    //   1336	20	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1267	89	51	_ent	Lnet/minecraft/world/entity/Entity;
    //   1541	94	51	_level	Lnet/minecraft/world/level/Level;
    //   1650	11	51	_livEnt83	Lnet/minecraft/world/entity/LivingEntity;
    //   1706	34	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1786	86	51	_level	Lnet/minecraft/world/level/Level;
    //   1885	76	51	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2247	79	50	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2367	108	50	_level	Lnet/minecraft/world/level/Level;
    //   2491	73	50	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2605	104	50	_level	Lnet/minecraft/world/level/Level;
    //   0	2710	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2710	1	x	D
    //   0	2710	3	y	D
    //   0	2710	5	z	D
    //   0	2710	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2701	8	logic_move	Z
    //   12	2698	9	logic_autoMoving	Z
    //   16	2694	10	ridingUUID	Ljava/lang/String;
    //   19	2691	11	entity_a	Lnet/minecraft/world/entity/Entity;
    //   22	2688	12	x_power	D
    //   25	2685	14	y_power	D
    //   28	2682	16	z_power	D
    //   31	2679	18	power	D
    //   34	2676	20	boost	D
    //   37	2673	22	old_power	D
    //   40	2670	24	x_pos	D
    //   43	2667	26	y_pos	D
    //   46	2664	28	z_pos	D
    //   49	2661	30	old_skill	D
    //   52	2658	32	yaw	D
    //   55	2655	34	pitch	D
    //   58	2652	36	yaw_cal	D
    //   61	2649	38	pitch_cal	D
    //   64	2646	40	dis	D
    //   67	2643	42	old_dis	D
    //   70	2640	44	entity_size	D
    //   73	2637	46	distance	D
    //   76	2634	48	CNT6	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIHumanCarProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */