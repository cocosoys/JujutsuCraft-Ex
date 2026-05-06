package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class KeyUseMainSkillOnKeyPressedProcedure {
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
    //   15: aload #7
    //   17: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   20: aconst_null
    //   21: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   24: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   27: dup
    //   28: invokespecial <init> : ()V
    //   31: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   34: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   37: getfield SecondTechnique : Z
    //   40: ifeq -> 71
    //   43: aload #7
    //   45: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   48: aconst_null
    //   49: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   52: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   55: dup
    //   56: invokespecial <init> : ()V
    //   59: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   62: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   65: getfield PlayerCurseTechnique2 : D
    //   68: goto -> 96
    //   71: aload #7
    //   73: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   76: aconst_null
    //   77: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   80: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   83: dup
    //   84: invokespecial <init> : ()V
    //   87: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   90: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   93: getfield PlayerCurseTechnique : D
    //   96: dstore #8
    //   98: dload #8
    //   100: ldc2_w -1.0
    //   103: dcmpl
    //   104: ifne -> 172
    //   107: aload #7
    //   109: instanceof net/minecraft/world/entity/LivingEntity
    //   112: ifeq -> 159
    //   115: aload #7
    //   117: checkcast net/minecraft/world/entity/LivingEntity
    //   120: astore #14
    //   122: aload #14
    //   124: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   127: invokevirtual get : ()Ljava/lang/Object;
    //   130: checkcast net/minecraft/world/effect/MobEffect
    //   133: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   136: ifeq -> 159
    //   139: aload #14
    //   141: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   144: invokevirtual get : ()Ljava/lang/Object;
    //   147: checkcast net/minecraft/world/effect/MobEffect
    //   150: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   153: invokevirtual m_19564_ : ()I
    //   156: goto -> 160
    //   159: iconst_0
    //   160: ifle -> 168
    //   163: bipush #7
    //   165: goto -> 169
    //   168: iconst_1
    //   169: i2d
    //   170: dstore #12
    //   172: dload #8
    //   174: dconst_1
    //   175: dcmpl
    //   176: ifne -> 187
    //   179: ldc2_w 5.0
    //   182: dstore #12
    //   184: goto -> 252
    //   187: dload #8
    //   189: ldc2_w 2.0
    //   192: dcmpl
    //   193: ifne -> 204
    //   196: ldc2_w 5.0
    //   199: dstore #12
    //   201: goto -> 252
    //   204: dload #8
    //   206: ldc2_w 3.0
    //   209: dcmpl
    //   210: ifne -> 221
    //   213: ldc2_w 8.0
    //   216: dstore #12
    //   218: goto -> 252
    //   221: dload #8
    //   223: ldc2_w 4.0
    //   226: dcmpl
    //   227: ifne -> 238
    //   230: ldc2_w 6.0
    //   233: dstore #12
    //   235: goto -> 252
    //   238: dload #8
    //   240: ldc2_w 5.0
    //   243: dcmpl
    //   244: ifne -> 252
    //   247: ldc2_w 10.0
    //   250: dstore #12
    //   252: dload #8
    //   254: ldc2_w 6.0
    //   257: dcmpl
    //   258: ifne -> 269
    //   261: ldc2_w 4.0
    //   264: dstore #12
    //   266: goto -> 334
    //   269: dload #8
    //   271: ldc2_w 7.0
    //   274: dcmpl
    //   275: ifne -> 286
    //   278: ldc2_w 5.0
    //   281: dstore #12
    //   283: goto -> 334
    //   286: dload #8
    //   288: ldc2_w 8.0
    //   291: dcmpl
    //   292: ifne -> 303
    //   295: ldc2_w 7.0
    //   298: dstore #12
    //   300: goto -> 334
    //   303: dload #8
    //   305: ldc2_w 9.0
    //   308: dcmpl
    //   309: ifne -> 320
    //   312: ldc2_w 10.0
    //   315: dstore #12
    //   317: goto -> 334
    //   320: dload #8
    //   322: ldc2_w 10.0
    //   325: dcmpl
    //   326: ifne -> 334
    //   329: ldc2_w 6.0
    //   332: dstore #12
    //   334: dload #8
    //   336: ldc2_w 11.0
    //   339: dcmpl
    //   340: ifne -> 351
    //   343: ldc2_w 15.0
    //   346: dstore #12
    //   348: goto -> 416
    //   351: dload #8
    //   353: ldc2_w 12.0
    //   356: dcmpl
    //   357: ifne -> 368
    //   360: ldc2_w 5.0
    //   363: dstore #12
    //   365: goto -> 416
    //   368: dload #8
    //   370: ldc2_w 13.0
    //   373: dcmpl
    //   374: ifne -> 385
    //   377: ldc2_w 5.0
    //   380: dstore #12
    //   382: goto -> 416
    //   385: dload #8
    //   387: ldc2_w 14.0
    //   390: dcmpl
    //   391: ifne -> 402
    //   394: ldc2_w 6.0
    //   397: dstore #12
    //   399: goto -> 416
    //   402: dload #8
    //   404: ldc2_w 15.0
    //   407: dcmpl
    //   408: ifne -> 416
    //   411: ldc2_w 5.0
    //   414: dstore #12
    //   416: dload #8
    //   418: ldc2_w 16.0
    //   421: dcmpl
    //   422: ifne -> 433
    //   425: ldc2_w 5.0
    //   428: dstore #12
    //   430: goto -> 498
    //   433: dload #8
    //   435: ldc2_w 17.0
    //   438: dcmpl
    //   439: ifne -> 450
    //   442: ldc2_w 6.0
    //   445: dstore #12
    //   447: goto -> 498
    //   450: dload #8
    //   452: ldc2_w 18.0
    //   455: dcmpl
    //   456: ifne -> 467
    //   459: ldc2_w 10.0
    //   462: dstore #12
    //   464: goto -> 498
    //   467: dload #8
    //   469: ldc2_w 19.0
    //   472: dcmpl
    //   473: ifne -> 484
    //   476: ldc2_w 5.0
    //   479: dstore #12
    //   481: goto -> 498
    //   484: dload #8
    //   486: ldc2_w 20.0
    //   489: dcmpl
    //   490: ifne -> 498
    //   493: ldc2_w 5.0
    //   496: dstore #12
    //   498: dload #8
    //   500: ldc2_w 21.0
    //   503: dcmpl
    //   504: ifne -> 515
    //   507: ldc2_w 5.0
    //   510: dstore #12
    //   512: goto -> 580
    //   515: dload #8
    //   517: ldc2_w 22.0
    //   520: dcmpl
    //   521: ifne -> 532
    //   524: ldc2_w 5.0
    //   527: dstore #12
    //   529: goto -> 580
    //   532: dload #8
    //   534: ldc2_w 23.0
    //   537: dcmpl
    //   538: ifne -> 549
    //   541: ldc2_w 6.0
    //   544: dstore #12
    //   546: goto -> 580
    //   549: dload #8
    //   551: ldc2_w 24.0
    //   554: dcmpl
    //   555: ifne -> 566
    //   558: ldc2_w 5.0
    //   561: dstore #12
    //   563: goto -> 580
    //   566: dload #8
    //   568: ldc2_w 25.0
    //   571: dcmpl
    //   572: ifne -> 580
    //   575: ldc2_w 5.0
    //   578: dstore #12
    //   580: dload #8
    //   582: ldc2_w 26.0
    //   585: dcmpl
    //   586: ifne -> 597
    //   589: ldc2_w 11.0
    //   592: dstore #12
    //   594: goto -> 662
    //   597: dload #8
    //   599: ldc2_w 27.0
    //   602: dcmpl
    //   603: ifne -> 614
    //   606: ldc2_w 20.0
    //   609: dstore #12
    //   611: goto -> 662
    //   614: dload #8
    //   616: ldc2_w 28.0
    //   619: dcmpl
    //   620: ifne -> 631
    //   623: ldc2_w 15.0
    //   626: dstore #12
    //   628: goto -> 662
    //   631: dload #8
    //   633: ldc2_w 29.0
    //   636: dcmpl
    //   637: ifne -> 648
    //   640: ldc2_w 6.0
    //   643: dstore #12
    //   645: goto -> 662
    //   648: dload #8
    //   650: ldc2_w 30.0
    //   653: dcmpl
    //   654: ifne -> 662
    //   657: ldc2_w 5.0
    //   660: dstore #12
    //   662: dload #8
    //   664: ldc2_w 31.0
    //   667: dcmpl
    //   668: ifne -> 679
    //   671: ldc2_w 5.0
    //   674: dstore #12
    //   676: goto -> 744
    //   679: dload #8
    //   681: ldc2_w 32.0
    //   684: dcmpl
    //   685: ifne -> 696
    //   688: ldc2_w 5.0
    //   691: dstore #12
    //   693: goto -> 744
    //   696: dload #8
    //   698: ldc2_w 33.0
    //   701: dcmpl
    //   702: ifne -> 713
    //   705: ldc2_w 20.0
    //   708: dstore #12
    //   710: goto -> 744
    //   713: dload #8
    //   715: ldc2_w 34.0
    //   718: dcmpl
    //   719: ifne -> 730
    //   722: ldc2_w 6.0
    //   725: dstore #12
    //   727: goto -> 744
    //   730: dload #8
    //   732: ldc2_w 35.0
    //   735: dcmpl
    //   736: ifne -> 744
    //   739: ldc2_w 5.0
    //   742: dstore #12
    //   744: dload #8
    //   746: ldc2_w 36.0
    //   749: dcmpl
    //   750: ifne -> 761
    //   753: ldc2_w 5.0
    //   756: dstore #12
    //   758: goto -> 826
    //   761: dload #8
    //   763: ldc2_w 37.0
    //   766: dcmpl
    //   767: ifne -> 778
    //   770: ldc2_w 10.0
    //   773: dstore #12
    //   775: goto -> 826
    //   778: dload #8
    //   780: ldc2_w 38.0
    //   783: dcmpl
    //   784: ifne -> 795
    //   787: ldc2_w 10.0
    //   790: dstore #12
    //   792: goto -> 826
    //   795: dload #8
    //   797: ldc2_w 39.0
    //   800: dcmpl
    //   801: ifne -> 812
    //   804: ldc2_w 8.0
    //   807: dstore #12
    //   809: goto -> 826
    //   812: dload #8
    //   814: ldc2_w 40.0
    //   817: dcmpl
    //   818: ifne -> 826
    //   821: ldc2_w 5.0
    //   824: dstore #12
    //   826: dload #8
    //   828: ldc2_w 41.0
    //   831: dcmpl
    //   832: ifne -> 843
    //   835: ldc2_w 10.0
    //   838: dstore #12
    //   840: goto -> 906
    //   843: dload #8
    //   845: ldc2_w 42.0
    //   848: dcmpl
    //   849: ifne -> 858
    //   852: dconst_0
    //   853: dstore #12
    //   855: goto -> 906
    //   858: dload #8
    //   860: ldc2_w 43.0
    //   863: dcmpl
    //   864: ifne -> 875
    //   867: ldc2_w 5.0
    //   870: dstore #12
    //   872: goto -> 906
    //   875: dload #8
    //   877: ldc2_w 44.0
    //   880: dcmpl
    //   881: ifne -> 892
    //   884: ldc2_w 5.0
    //   887: dstore #12
    //   889: goto -> 906
    //   892: dload #8
    //   894: ldc2_w 45.0
    //   897: dcmpl
    //   898: ifne -> 906
    //   901: ldc2_w 5.0
    //   904: dstore #12
    //   906: dload #8
    //   908: ldc2_w 46.0
    //   911: dcmpl
    //   912: ifne -> 923
    //   915: ldc2_w 10.0
    //   918: dstore #12
    //   920: goto -> 988
    //   923: dload #8
    //   925: ldc2_w 47.0
    //   928: dcmpl
    //   929: ifne -> 940
    //   932: ldc2_w 5.0
    //   935: dstore #12
    //   937: goto -> 988
    //   940: dload #8
    //   942: ldc2_w 48.0
    //   945: dcmpl
    //   946: ifne -> 957
    //   949: ldc2_w 5.0
    //   952: dstore #12
    //   954: goto -> 988
    //   957: dload #8
    //   959: ldc2_w 49.0
    //   962: dcmpl
    //   963: ifne -> 974
    //   966: ldc2_w 5.0
    //   969: dstore #12
    //   971: goto -> 988
    //   974: dload #8
    //   976: ldc2_w 50.0
    //   979: dcmpl
    //   980: ifne -> 988
    //   983: ldc2_w 5.0
    //   986: dstore #12
    //   988: iconst_1
    //   989: istore #14
    //   991: aload #7
    //   993: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   996: aconst_null
    //   997: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1000: iload #14
    //   1002: aload #7
    //   1004: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1009: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1012: aload #7
    //   1014: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1017: aconst_null
    //   1018: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1021: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1024: dup
    //   1025: invokespecial <init> : ()V
    //   1028: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1031: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1034: getfield PlayerSelectCurseTechnique : D
    //   1037: dstore #10
    //   1039: dload #12
    //   1041: dstore #14
    //   1043: aload #7
    //   1045: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1048: aconst_null
    //   1049: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1052: dload #14
    //   1054: aload #7
    //   1056: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1061: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1064: iconst_1
    //   1065: istore #14
    //   1067: aload #7
    //   1069: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1072: aconst_null
    //   1073: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1076: iload #14
    //   1078: aload #7
    //   1080: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1085: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1088: aload_0
    //   1089: dload_1
    //   1090: dload_3
    //   1091: dload #5
    //   1093: aload #7
    //   1095: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1098: aload #7
    //   1100: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1103: aconst_null
    //   1104: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1107: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1110: dup
    //   1111: invokespecial <init> : ()V
    //   1114: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1117: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1120: getfield PlayerSelectCurseTechnique : D
    //   1123: dload #12
    //   1125: dcmpl
    //   1126: ifne -> 1139
    //   1129: aload_0
    //   1130: dload_1
    //   1131: dload_3
    //   1132: dload #5
    //   1134: aload #7
    //   1136: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1139: iconst_0
    //   1140: istore #14
    //   1142: aload #7
    //   1144: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1147: aconst_null
    //   1148: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1151: iload #14
    //   1153: aload #7
    //   1155: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1160: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1163: dload #10
    //   1165: dstore #14
    //   1167: aload #7
    //   1169: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1172: aconst_null
    //   1173: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1176: dload #14
    //   1178: aload #7
    //   1180: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1185: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1188: iconst_1
    //   1189: istore #14
    //   1191: aload #7
    //   1193: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1196: aconst_null
    //   1197: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1200: iload #14
    //   1202: aload #7
    //   1204: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1209: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1212: aload_0
    //   1213: dload_1
    //   1214: dload_3
    //   1215: dload #5
    //   1217: aload #7
    //   1219: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1222: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #12	-> 0
    //   #13	-> 5
    //   #14	-> 6
    //   #15	-> 9
    //   #16	-> 12
    //   #17	-> 15
    //   #18	-> 43
    //   #19	-> 71
    //   #20	-> 98
    //   #21	-> 107
    //   #23	-> 172
    //   #24	-> 179
    //   #25	-> 187
    //   #26	-> 196
    //   #27	-> 204
    //   #28	-> 213
    //   #29	-> 221
    //   #30	-> 230
    //   #31	-> 238
    //   #32	-> 247
    //   #34	-> 252
    //   #35	-> 261
    //   #36	-> 269
    //   #37	-> 278
    //   #38	-> 286
    //   #39	-> 295
    //   #40	-> 303
    //   #41	-> 312
    //   #42	-> 320
    //   #43	-> 329
    //   #45	-> 334
    //   #46	-> 343
    //   #47	-> 351
    //   #48	-> 360
    //   #49	-> 368
    //   #50	-> 377
    //   #51	-> 385
    //   #52	-> 394
    //   #53	-> 402
    //   #54	-> 411
    //   #56	-> 416
    //   #57	-> 425
    //   #58	-> 433
    //   #59	-> 442
    //   #60	-> 450
    //   #61	-> 459
    //   #62	-> 467
    //   #63	-> 476
    //   #64	-> 484
    //   #65	-> 493
    //   #67	-> 498
    //   #68	-> 507
    //   #69	-> 515
    //   #70	-> 524
    //   #71	-> 532
    //   #72	-> 541
    //   #73	-> 549
    //   #74	-> 558
    //   #75	-> 566
    //   #76	-> 575
    //   #78	-> 580
    //   #79	-> 589
    //   #80	-> 597
    //   #81	-> 606
    //   #82	-> 614
    //   #83	-> 623
    //   #84	-> 631
    //   #85	-> 640
    //   #86	-> 648
    //   #87	-> 657
    //   #89	-> 662
    //   #90	-> 671
    //   #91	-> 679
    //   #92	-> 688
    //   #93	-> 696
    //   #94	-> 705
    //   #95	-> 713
    //   #96	-> 722
    //   #97	-> 730
    //   #98	-> 739
    //   #100	-> 744
    //   #101	-> 753
    //   #102	-> 761
    //   #103	-> 770
    //   #104	-> 778
    //   #105	-> 787
    //   #106	-> 795
    //   #107	-> 804
    //   #108	-> 812
    //   #109	-> 821
    //   #111	-> 826
    //   #112	-> 835
    //   #113	-> 843
    //   #114	-> 852
    //   #115	-> 858
    //   #116	-> 867
    //   #117	-> 875
    //   #118	-> 884
    //   #119	-> 892
    //   #120	-> 901
    //   #122	-> 906
    //   #123	-> 915
    //   #124	-> 923
    //   #125	-> 932
    //   #126	-> 940
    //   #127	-> 949
    //   #128	-> 957
    //   #129	-> 966
    //   #130	-> 974
    //   #131	-> 983
    //   #134	-> 988
    //   #135	-> 991
    //   #140	-> 1012
    //   #142	-> 1039
    //   #143	-> 1043
    //   #149	-> 1064
    //   #150	-> 1067
    //   #155	-> 1088
    //   #156	-> 1098
    //   #157	-> 1129
    //   #160	-> 1139
    //   #161	-> 1142
    //   #167	-> 1163
    //   #168	-> 1167
    //   #174	-> 1188
    //   #175	-> 1191
    //   #180	-> 1212
    //   #181	-> 1222
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   122	37	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   991	21	14	_setval	Z
    //   1043	21	14	_setval	D
    //   1067	21	14	_setval	Z
    //   1142	21	14	_setval	Z
    //   1167	21	14	_setval	D
    //   1191	21	14	_setval	Z
    //   0	1223	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1223	1	x	D
    //   0	1223	3	y	D
    //   0	1223	5	z	D
    //   0	1223	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1214	8	p_skill1	D
    //   12	1211	10	old_select	D
    //   15	1208	12	select	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\KeyUseMainSkillOnKeyPressedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */