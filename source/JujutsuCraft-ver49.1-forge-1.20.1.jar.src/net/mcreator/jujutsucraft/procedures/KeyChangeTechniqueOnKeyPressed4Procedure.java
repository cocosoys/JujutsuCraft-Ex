package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class KeyChangeTechniqueOnKeyPressed4Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, double playerCT, double playerSelect) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: ldc ''
    //   8: astore #12
    //   10: ldc ''
    //   12: astore #13
    //   14: iconst_0
    //   15: istore #14
    //   17: iconst_0
    //   18: istore #15
    //   20: iconst_0
    //   21: istore #16
    //   23: dconst_0
    //   24: dstore #17
    //   26: dconst_0
    //   27: dstore #19
    //   29: dconst_0
    //   30: dstore #21
    //   32: dconst_0
    //   33: dstore #23
    //   35: dconst_0
    //   36: dstore #25
    //   38: dconst_0
    //   39: dstore #27
    //   41: dconst_0
    //   42: dstore #29
    //   44: dload #8
    //   46: dstore #27
    //   48: dload #10
    //   50: dstore #29
    //   52: dload #27
    //   54: ldc2_w 40.0
    //   57: dcmpg
    //   58: ifgt -> 1529
    //   61: ldc '-----'
    //   63: astore #12
    //   65: iconst_0
    //   66: istore #31
    //   68: iload #31
    //   70: bipush #25
    //   72: if_icmpge -> 1509
    //   75: iconst_0
    //   76: istore #15
    //   78: iconst_0
    //   79: istore #16
    //   81: dload #27
    //   83: ldc2_w 31.0
    //   86: dcmpl
    //   87: ifne -> 150
    //   90: dload #29
    //   92: ldc2_w 5.0
    //   95: dcmpl
    //   96: ifne -> 120
    //   99: iconst_1
    //   100: istore #16
    //   102: ldc 'jujutsu.technique.kusakabe1'
    //   104: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   107: invokevirtual getString : ()Ljava/lang/String;
    //   110: astore #12
    //   112: ldc2_w 200.0
    //   115: dstore #17
    //   117: goto -> 1353
    //   120: dload #29
    //   122: ldc2_w 7.0
    //   125: dcmpl
    //   126: ifne -> 1353
    //   129: iconst_1
    //   130: istore #16
    //   132: ldc 'jujutsu.technique.kusakabe3'
    //   134: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   137: invokevirtual getString : ()Ljava/lang/String;
    //   140: astore #12
    //   142: ldc2_w 200.0
    //   145: dstore #17
    //   147: goto -> 1353
    //   150: dload #27
    //   152: ldc2_w 32.0
    //   155: dcmpl
    //   156: ifne -> 240
    //   159: dload #29
    //   161: ldc2_w 5.0
    //   164: dcmpl
    //   165: ifne -> 186
    //   168: ldc 'jujutsu.technique.chojuro1'
    //   170: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   173: invokevirtual getString : ()Ljava/lang/String;
    //   176: astore #12
    //   178: ldc2_w 120.0
    //   181: dstore #17
    //   183: goto -> 1353
    //   186: dload #29
    //   188: ldc2_w 9.0
    //   191: dcmpl
    //   192: ifne -> 213
    //   195: ldc 'jujutsu.technique.chojuro2'
    //   197: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   200: invokevirtual getString : ()Ljava/lang/String;
    //   203: astore #12
    //   205: ldc2_w 350.0
    //   208: dstore #17
    //   210: goto -> 1353
    //   213: dload #29
    //   215: ldc2_w 20.0
    //   218: dcmpl
    //   219: ifne -> 1353
    //   222: ldc 'effect.domain_expansion'
    //   224: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   227: invokevirtual getString : ()Ljava/lang/String;
    //   230: astore #12
    //   232: ldc2_w 1000.0
    //   235: dstore #17
    //   237: goto -> 1353
    //   240: dload #27
    //   242: ldc2_w 33.0
    //   245: dcmpl
    //   246: ifne -> 357
    //   249: dload #29
    //   251: ldc2_w 6.0
    //   254: dcmpl
    //   255: ifne -> 276
    //   258: ldc 'jujutsu.technique.yaga6'
    //   260: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   263: invokevirtual getString : ()Ljava/lang/String;
    //   266: astore #12
    //   268: ldc2_w 100.0
    //   271: dstore #17
    //   273: goto -> 1353
    //   276: dload #29
    //   278: ldc2_w 10.0
    //   281: dcmpl
    //   282: ifne -> 303
    //   285: ldc 'jujutsu.technique.yaga10'
    //   287: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   290: invokevirtual getString : ()Ljava/lang/String;
    //   293: astore #12
    //   295: ldc2_w 250.0
    //   298: dstore #17
    //   300: goto -> 1353
    //   303: dload #29
    //   305: ldc2_w 15.0
    //   308: dcmpl
    //   309: ifne -> 330
    //   312: ldc 'jujutsu.technique.yaga15'
    //   314: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   317: invokevirtual getString : ()Ljava/lang/String;
    //   320: astore #12
    //   322: ldc2_w 500.0
    //   325: dstore #17
    //   327: goto -> 1353
    //   330: dload #29
    //   332: ldc2_w 20.0
    //   335: dcmpl
    //   336: ifne -> 1353
    //   339: ldc 'effect.domain_expansion'
    //   341: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   344: invokevirtual getString : ()Ljava/lang/String;
    //   347: astore #12
    //   349: ldc2_w 1000.0
    //   352: dstore #17
    //   354: goto -> 1353
    //   357: dload #27
    //   359: ldc2_w 34.0
    //   362: dcmpl
    //   363: ifne -> 438
    //   366: dload #29
    //   368: ldc2_w 5.0
    //   371: dcmpl
    //   372: ifne -> 375
    //   375: dload #29
    //   377: ldc2_w 6.0
    //   380: dcmpl
    //   381: ifne -> 402
    //   384: ldc 'jujutsu.technique.kugisaki2'
    //   386: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   389: invokevirtual getString : ()Ljava/lang/String;
    //   392: astore #12
    //   394: ldc2_w 100.0
    //   397: dstore #17
    //   399: goto -> 1353
    //   402: dload #29
    //   404: ldc2_w 7.0
    //   407: dcmpl
    //   408: ifne -> 411
    //   411: dload #29
    //   413: ldc2_w 20.0
    //   416: dcmpl
    //   417: ifne -> 1353
    //   420: ldc 'effect.domain_expansion'
    //   422: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   425: invokevirtual getString : ()Ljava/lang/String;
    //   428: astore #12
    //   430: ldc2_w 1000.0
    //   433: dstore #17
    //   435: goto -> 1353
    //   438: dload #27
    //   440: ldc2_w 35.0
    //   443: dcmpl
    //   444: ifne -> 501
    //   447: dload #29
    //   449: ldc2_w 5.0
    //   452: dcmpl
    //   453: ifne -> 474
    //   456: ldc 'entity.jujutsucraft.moon_dregs'
    //   458: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   461: invokevirtual getString : ()Ljava/lang/String;
    //   464: astore #12
    //   466: ldc2_w 250.0
    //   469: dstore #17
    //   471: goto -> 1353
    //   474: dload #29
    //   476: ldc2_w 20.0
    //   479: dcmpl
    //   480: ifne -> 1353
    //   483: ldc 'effect.domain_expansion'
    //   485: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   488: invokevirtual getString : ()Ljava/lang/String;
    //   491: astore #12
    //   493: ldc2_w 1250.0
    //   496: dstore #17
    //   498: goto -> 1353
    //   501: dload #27
    //   503: ldc2_w 36.0
    //   506: dcmpl
    //   507: ifne -> 618
    //   510: dload #29
    //   512: ldc2_w 5.0
    //   515: dcmpl
    //   516: ifne -> 537
    //   519: ldc 'jujutsu.technique.nishimiya1'
    //   521: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   524: invokevirtual getString : ()Ljava/lang/String;
    //   527: astore #12
    //   529: ldc2_w 50.0
    //   532: dstore #17
    //   534: goto -> 1353
    //   537: dload #29
    //   539: ldc2_w 6.0
    //   542: dcmpl
    //   543: ifne -> 564
    //   546: ldc 'jujutsu.technique.nishimiya2'
    //   548: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   551: invokevirtual getString : ()Ljava/lang/String;
    //   554: astore #12
    //   556: ldc2_w 120.0
    //   559: dstore #17
    //   561: goto -> 1353
    //   564: dload #29
    //   566: ldc2_w 10.0
    //   569: dcmpl
    //   570: ifne -> 591
    //   573: ldc 'jujutsu.technique.nishimiya3'
    //   575: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   578: invokevirtual getString : ()Ljava/lang/String;
    //   581: astore #12
    //   583: ldc2_w 400.0
    //   586: dstore #17
    //   588: goto -> 1353
    //   591: dload #29
    //   593: ldc2_w 20.0
    //   596: dcmpl
    //   597: ifne -> 1353
    //   600: ldc 'effect.domain_expansion'
    //   602: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   605: invokevirtual getString : ()Ljava/lang/String;
    //   608: astore #12
    //   610: ldc2_w 1250.0
    //   613: dstore #17
    //   615: goto -> 1353
    //   618: dload #27
    //   620: ldc2_w 37.0
    //   623: dcmpl
    //   624: ifne -> 739
    //   627: dload #29
    //   629: ldc2_w 5.0
    //   632: dcmpl
    //   633: ifne -> 654
    //   636: ldc 'entity.jujutsucraft.shikigami_heterocephalus_glaber'
    //   638: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   641: invokevirtual getString : ()Ljava/lang/String;
    //   644: astore #12
    //   646: ldc2_w 500.0
    //   649: dstore #17
    //   651: goto -> 1353
    //   654: dload #29
    //   656: ldc2_w 6.0
    //   659: dcmpl
    //   660: ifne -> 681
    //   663: ldc 'entity.jujutsucraft.shikigami_pterosaur'
    //   665: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   668: invokevirtual getString : ()Ljava/lang/String;
    //   671: astore #12
    //   673: ldc2_w 500.0
    //   676: dstore #17
    //   678: goto -> 1353
    //   681: dload #29
    //   683: ldc2_w 10.0
    //   686: dcmpl
    //   687: ifne -> 712
    //   690: iconst_1
    //   691: istore #15
    //   693: iconst_1
    //   694: istore #16
    //   696: ldc 'jujutsu.technique.cancel'
    //   698: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   701: invokevirtual getString : ()Ljava/lang/String;
    //   704: astore #12
    //   706: dconst_0
    //   707: dstore #17
    //   709: goto -> 1353
    //   712: dload #29
    //   714: ldc2_w 20.0
    //   717: dcmpl
    //   718: ifne -> 1353
    //   721: ldc 'effect.domain_expansion'
    //   723: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   726: invokevirtual getString : ()Ljava/lang/String;
    //   729: astore #12
    //   731: ldc2_w 1000.0
    //   734: dstore #17
    //   736: goto -> 1353
    //   739: dload #27
    //   741: ldc2_w 38.0
    //   744: dcmpl
    //   745: ifne -> 802
    //   748: dload #29
    //   750: ldc2_w 10.0
    //   753: dcmpl
    //   754: ifne -> 775
    //   757: ldc 'jujutsu.technique.uro10'
    //   759: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   762: invokevirtual getString : ()Ljava/lang/String;
    //   765: astore #12
    //   767: ldc2_w 200.0
    //   770: dstore #17
    //   772: goto -> 1353
    //   775: dload #29
    //   777: ldc2_w 20.0
    //   780: dcmpl
    //   781: ifne -> 1353
    //   784: ldc 'effect.domain_expansion'
    //   786: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   789: invokevirtual getString : ()Ljava/lang/String;
    //   792: astore #12
    //   794: ldc2_w 1000.0
    //   797: dstore #17
    //   799: goto -> 1353
    //   802: dload #27
    //   804: ldc2_w 39.0
    //   807: dcmpl
    //   808: ifne -> 1206
    //   811: dload #29
    //   813: ldc2_w 5.0
    //   816: dcmpl
    //   817: ifne -> 841
    //   820: iconst_1
    //   821: istore #16
    //   823: ldc 'jujutsu.technique.attack7'
    //   825: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   828: invokevirtual getString : ()Ljava/lang/String;
    //   831: astore #12
    //   833: ldc2_w 50.0
    //   836: dstore #17
    //   838: goto -> 898
    //   841: dload #29
    //   843: ldc2_w 6.0
    //   846: dcmpl
    //   847: ifne -> 871
    //   850: iconst_1
    //   851: istore #16
    //   853: ldc 'jujutsu.technique.attack6'
    //   855: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   858: invokevirtual getString : ()Ljava/lang/String;
    //   861: astore #12
    //   863: ldc2_w 50.0
    //   866: dstore #17
    //   868: goto -> 898
    //   871: dload #29
    //   873: ldc2_w 7.0
    //   876: dcmpl
    //   877: ifne -> 898
    //   880: iconst_1
    //   881: istore #16
    //   883: ldc 'jujutsu.technique.attack4'
    //   885: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   888: invokevirtual getString : ()Ljava/lang/String;
    //   891: astore #12
    //   893: ldc2_w 50.0
    //   896: dstore #17
    //   898: dload #29
    //   900: ldc2_w 8.0
    //   903: dcmpl
    //   904: ifne -> 925
    //   907: ldc2_w 10.0
    //   910: dstore #17
    //   912: ldc 'jujutsu.technique.yorozu9'
    //   914: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   917: invokevirtual getString : ()Ljava/lang/String;
    //   920: astore #12
    //   922: goto -> 1353
    //   925: dload #29
    //   927: ldc2_w 9.0
    //   930: dcmpl
    //   931: ifne -> 952
    //   934: ldc2_w 25.0
    //   937: dstore #17
    //   939: ldc 'jujutsu.technique.yorozu10'
    //   941: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   944: invokevirtual getString : ()Ljava/lang/String;
    //   947: astore #12
    //   949: goto -> 1353
    //   952: dload #29
    //   954: ldc2_w 12.0
    //   957: dcmpl
    //   958: ifne -> 1020
    //   961: aload_0
    //   962: aload #7
    //   964: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   967: ifeq -> 1002
    //   970: iconst_1
    //   971: istore #16
    //   973: ldc 'jujutsu.technique.yorozu8'
    //   975: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   978: invokevirtual getString : ()Ljava/lang/String;
    //   981: ldc 'jujutsu.message.cancel'
    //   983: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   986: invokevirtual getString : ()Ljava/lang/String;
    //   989: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   994: astore #12
    //   996: dconst_0
    //   997: dstore #17
    //   999: goto -> 1353
    //   1002: ldc 'jujutsu.technique.yorozu8'
    //   1004: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1007: invokevirtual getString : ()Ljava/lang/String;
    //   1010: astore #12
    //   1012: ldc2_w 400.0
    //   1015: dstore #17
    //   1017: goto -> 1353
    //   1020: dload #29
    //   1022: ldc2_w 14.0
    //   1025: dcmpl
    //   1026: ifne -> 1111
    //   1029: aload #7
    //   1031: instanceof net/minecraft/world/entity/LivingEntity
    //   1034: ifeq -> 1093
    //   1037: aload #7
    //   1039: checkcast net/minecraft/world/entity/LivingEntity
    //   1042: astore #32
    //   1044: aload #32
    //   1046: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSECT_ARMOR_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1049: invokevirtual get : ()Ljava/lang/Object;
    //   1052: checkcast net/minecraft/world/effect/MobEffect
    //   1055: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1058: ifeq -> 1093
    //   1061: iconst_1
    //   1062: istore #16
    //   1064: ldc 'item.jujutsucraft.insect_armor_chestplate'
    //   1066: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1069: invokevirtual getString : ()Ljava/lang/String;
    //   1072: ldc 'jujutsu.message.cancel'
    //   1074: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1077: invokevirtual getString : ()Ljava/lang/String;
    //   1080: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   1085: astore #12
    //   1087: dconst_0
    //   1088: dstore #17
    //   1090: goto -> 1353
    //   1093: ldc 'item.jujutsucraft.insect_armor_chestplate'
    //   1095: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1098: invokevirtual getString : ()Ljava/lang/String;
    //   1101: astore #12
    //   1103: ldc2_w 1200.0
    //   1106: dstore #17
    //   1108: goto -> 1353
    //   1111: dload #29
    //   1113: ldc2_w 15.0
    //   1116: dcmpl
    //   1117: ifne -> 1179
    //   1120: aload_0
    //   1121: aload #7
    //   1123: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   1126: ifeq -> 1161
    //   1129: iconst_1
    //   1130: istore #16
    //   1132: ldc 'entity.jujutsucraft.true_sphere'
    //   1134: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1137: invokevirtual getString : ()Ljava/lang/String;
    //   1140: ldc 'jujutsu.message.cancel'
    //   1142: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1145: invokevirtual getString : ()Ljava/lang/String;
    //   1148: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   1153: astore #12
    //   1155: dconst_0
    //   1156: dstore #17
    //   1158: goto -> 1353
    //   1161: ldc 'entity.jujutsucraft.true_sphere'
    //   1163: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1166: invokevirtual getString : ()Ljava/lang/String;
    //   1169: astore #12
    //   1171: ldc2_w 1500.0
    //   1174: dstore #17
    //   1176: goto -> 1353
    //   1179: dload #29
    //   1181: ldc2_w 20.0
    //   1184: dcmpl
    //   1185: ifne -> 1353
    //   1188: ldc 'jujutsu.technique.yorozu20'
    //   1190: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1193: invokevirtual getString : ()Ljava/lang/String;
    //   1196: astore #12
    //   1198: ldc2_w 1000.0
    //   1201: dstore #17
    //   1203: goto -> 1353
    //   1206: dload #27
    //   1208: ldc2_w 40.0
    //   1211: dcmpl
    //   1212: ifne -> 1353
    //   1215: dload #29
    //   1217: ldc2_w 5.0
    //   1220: dcmpl
    //   1221: ifne -> 1242
    //   1224: ldc 'jujutsu.technique.ino1'
    //   1226: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1229: invokevirtual getString : ()Ljava/lang/String;
    //   1232: astore #12
    //   1234: ldc2_w 150.0
    //   1237: dstore #17
    //   1239: goto -> 1353
    //   1242: dload #29
    //   1244: ldc2_w 6.0
    //   1247: dcmpl
    //   1248: ifne -> 1272
    //   1251: iconst_1
    //   1252: istore #15
    //   1254: ldc 'jujutsu.technique.ino2'
    //   1256: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1259: invokevirtual getString : ()Ljava/lang/String;
    //   1262: astore #12
    //   1264: ldc2_w 250.0
    //   1267: dstore #17
    //   1269: goto -> 1353
    //   1272: dload #29
    //   1274: ldc2_w 7.0
    //   1277: dcmpl
    //   1278: ifne -> 1302
    //   1281: iconst_1
    //   1282: istore #15
    //   1284: ldc 'jujutsu.technique.ino3'
    //   1286: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1289: invokevirtual getString : ()Ljava/lang/String;
    //   1292: astore #12
    //   1294: ldc2_w 250.0
    //   1297: dstore #17
    //   1299: goto -> 1353
    //   1302: dload #29
    //   1304: ldc2_w 8.0
    //   1307: dcmpl
    //   1308: ifne -> 1329
    //   1311: ldc 'jujutsu.technique.ino4'
    //   1313: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1316: invokevirtual getString : ()Ljava/lang/String;
    //   1319: astore #12
    //   1321: ldc2_w 800.0
    //   1324: dstore #17
    //   1326: goto -> 1353
    //   1329: dload #29
    //   1331: ldc2_w 20.0
    //   1334: dcmpl
    //   1335: ifne -> 1353
    //   1338: ldc 'effect.domain_expansion'
    //   1340: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1343: invokevirtual getString : ()Ljava/lang/String;
    //   1346: astore #12
    //   1348: ldc2_w 1250.0
    //   1351: dstore #17
    //   1353: dload #29
    //   1355: dconst_0
    //   1356: dcmpl
    //   1357: iflt -> 1398
    //   1360: dload #29
    //   1362: ldc2_w 2.0
    //   1365: dcmpg
    //   1366: ifgt -> 1398
    //   1369: dload #29
    //   1371: dconst_1
    //   1372: dadd
    //   1373: invokestatic round : (D)J
    //   1376: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   1381: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1384: invokevirtual getString : ()Ljava/lang/String;
    //   1387: astore #12
    //   1389: iconst_1
    //   1390: istore #16
    //   1392: dconst_0
    //   1393: dstore #17
    //   1395: goto -> 1426
    //   1398: dload #29
    //   1400: ldc2_w 21.0
    //   1403: dcmpl
    //   1404: ifne -> 1426
    //   1407: ldc 'jujutsu.technique.cancel_domain'
    //   1409: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1412: invokevirtual getString : ()Ljava/lang/String;
    //   1415: astore #12
    //   1417: iconst_1
    //   1418: istore #16
    //   1420: iconst_1
    //   1421: istore #15
    //   1423: dconst_0
    //   1424: dstore #17
    //   1426: aload #12
    //   1428: ldc '-----'
    //   1430: invokevirtual equals : (Ljava/lang/Object;)Z
    //   1433: ifne -> 1457
    //   1436: aload_0
    //   1437: dload_1
    //   1438: dload_3
    //   1439: dload #5
    //   1441: aload #7
    //   1443: dload #27
    //   1445: dload #29
    //   1447: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;DD)Z
    //   1450: ifeq -> 1509
    //   1453: ldc '-----'
    //   1455: astore #12
    //   1457: dload #29
    //   1459: aload #7
    //   1461: invokevirtual m_6144_ : ()Z
    //   1464: ifeq -> 1471
    //   1467: iconst_m1
    //   1468: goto -> 1472
    //   1471: iconst_1
    //   1472: i2d
    //   1473: dadd
    //   1474: dstore #29
    //   1476: dload #29
    //   1478: dconst_0
    //   1479: dcmpg
    //   1480: ifge -> 1491
    //   1483: ldc2_w 21.0
    //   1486: dstore #29
    //   1488: goto -> 1503
    //   1491: dload #29
    //   1493: ldc2_w 21.0
    //   1496: dcmpl
    //   1497: ifle -> 1503
    //   1500: dconst_0
    //   1501: dstore #29
    //   1503: iinc #31, 1
    //   1506: goto -> 68
    //   1509: aload #7
    //   1511: iload #15
    //   1513: iload #16
    //   1515: dload #17
    //   1517: dload #27
    //   1519: dload #29
    //   1521: aload #12
    //   1523: invokestatic execute : (Lnet/minecraft/world/entity/Entity;ZZDDDLjava/lang/String;)V
    //   1526: goto -> 1543
    //   1529: aload_0
    //   1530: dload_1
    //   1531: dload_3
    //   1532: dload #5
    //   1534: aload #7
    //   1536: dload #27
    //   1538: dload #29
    //   1540: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;DD)V
    //   1543: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #12	-> 0
    //   #13	-> 5
    //   #14	-> 6
    //   #15	-> 10
    //   #16	-> 14
    //   #17	-> 17
    //   #18	-> 20
    //   #19	-> 23
    //   #20	-> 26
    //   #21	-> 29
    //   #22	-> 32
    //   #23	-> 35
    //   #24	-> 38
    //   #25	-> 41
    //   #26	-> 44
    //   #27	-> 48
    //   #28	-> 52
    //   #29	-> 61
    //   #30	-> 65
    //   #31	-> 75
    //   #32	-> 78
    //   #33	-> 81
    //   #34	-> 90
    //   #35	-> 99
    //   #36	-> 102
    //   #37	-> 112
    //   #38	-> 120
    //   #39	-> 129
    //   #40	-> 132
    //   #41	-> 142
    //   #43	-> 150
    //   #44	-> 159
    //   #45	-> 168
    //   #46	-> 178
    //   #47	-> 186
    //   #48	-> 195
    //   #49	-> 205
    //   #50	-> 213
    //   #51	-> 222
    //   #52	-> 232
    //   #54	-> 240
    //   #55	-> 249
    //   #56	-> 258
    //   #57	-> 268
    //   #58	-> 276
    //   #59	-> 285
    //   #60	-> 295
    //   #61	-> 303
    //   #62	-> 312
    //   #63	-> 322
    //   #64	-> 330
    //   #65	-> 339
    //   #66	-> 349
    //   #68	-> 357
    //   #69	-> 366
    //   #73	-> 375
    //   #74	-> 384
    //   #75	-> 394
    //   #76	-> 402
    //   #79	-> 411
    //   #80	-> 420
    //   #81	-> 430
    //   #83	-> 438
    //   #84	-> 447
    //   #85	-> 456
    //   #86	-> 466
    //   #87	-> 474
    //   #88	-> 483
    //   #89	-> 493
    //   #91	-> 501
    //   #92	-> 510
    //   #93	-> 519
    //   #94	-> 529
    //   #95	-> 537
    //   #96	-> 546
    //   #97	-> 556
    //   #98	-> 564
    //   #99	-> 573
    //   #100	-> 583
    //   #101	-> 591
    //   #102	-> 600
    //   #103	-> 610
    //   #105	-> 618
    //   #106	-> 627
    //   #107	-> 636
    //   #108	-> 646
    //   #109	-> 654
    //   #110	-> 663
    //   #111	-> 673
    //   #112	-> 681
    //   #113	-> 690
    //   #114	-> 693
    //   #115	-> 696
    //   #116	-> 706
    //   #117	-> 712
    //   #118	-> 721
    //   #119	-> 731
    //   #121	-> 739
    //   #122	-> 748
    //   #123	-> 757
    //   #124	-> 767
    //   #125	-> 775
    //   #126	-> 784
    //   #127	-> 794
    //   #129	-> 802
    //   #130	-> 811
    //   #131	-> 820
    //   #132	-> 823
    //   #133	-> 833
    //   #134	-> 841
    //   #135	-> 850
    //   #136	-> 853
    //   #137	-> 863
    //   #138	-> 871
    //   #139	-> 880
    //   #140	-> 883
    //   #141	-> 893
    //   #143	-> 898
    //   #144	-> 907
    //   #145	-> 912
    //   #146	-> 925
    //   #147	-> 934
    //   #148	-> 939
    //   #149	-> 952
    //   #150	-> 961
    //   #151	-> 970
    //   #152	-> 973
    //   #153	-> 996
    //   #155	-> 1002
    //   #156	-> 1012
    //   #158	-> 1020
    //   #159	-> 1029
    //   #160	-> 1061
    //   #161	-> 1064
    //   #162	-> 1087
    //   #164	-> 1093
    //   #165	-> 1103
    //   #167	-> 1111
    //   #168	-> 1120
    //   #169	-> 1129
    //   #170	-> 1132
    //   #171	-> 1155
    //   #173	-> 1161
    //   #174	-> 1171
    //   #176	-> 1179
    //   #177	-> 1188
    //   #178	-> 1198
    //   #180	-> 1206
    //   #181	-> 1215
    //   #182	-> 1224
    //   #183	-> 1234
    //   #184	-> 1242
    //   #185	-> 1251
    //   #186	-> 1254
    //   #187	-> 1264
    //   #188	-> 1272
    //   #189	-> 1281
    //   #190	-> 1284
    //   #191	-> 1294
    //   #192	-> 1302
    //   #193	-> 1311
    //   #194	-> 1321
    //   #195	-> 1329
    //   #196	-> 1338
    //   #197	-> 1348
    //   #200	-> 1353
    //   #201	-> 1369
    //   #202	-> 1389
    //   #203	-> 1392
    //   #204	-> 1398
    //   #205	-> 1407
    //   #206	-> 1417
    //   #207	-> 1420
    //   #208	-> 1423
    //   #210	-> 1426
    //   #211	-> 1436
    //   #212	-> 1453
    //   #217	-> 1457
    //   #218	-> 1476
    //   #219	-> 1483
    //   #220	-> 1491
    //   #221	-> 1500
    //   #30	-> 1503
    //   #224	-> 1509
    //   #226	-> 1529
    //   #228	-> 1543
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   1044	49	32	_livEnt33	Lnet/minecraft/world/entity/LivingEntity;
    //   68	1441	31	index0	I
    //   0	1544	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1544	1	x	D
    //   0	1544	3	y	D
    //   0	1544	5	z	D
    //   0	1544	7	entity	Lnet/minecraft/world/entity/Entity;
    //   0	1544	8	playerCT	D
    //   0	1544	10	playerSelect	D
    //   10	1534	12	name	Ljava/lang/String;
    //   14	1530	13	STR1	Ljava/lang/String;
    //   17	1527	14	reChange	Z
    //   20	1524	15	p_passive	Z
    //   23	1521	16	p_physical	Z
    //   26	1518	17	cost	D
    //   29	1515	19	old_select	D
    //   32	1512	21	PlayerCurseTechnique	D
    //   35	1509	23	NUM1	D
    //   38	1506	25	NUM2	D
    //   41	1503	27	p_skill1	D
    //   44	1500	29	p_selectNumber	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\KeyChangeTechniqueOnKeyPressed4Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */