package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class KeyChangeTechniqueOnKeyPressedProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: ldc ''
    //   8: astore #8
    //   10: iconst_0
    //   11: istore #9
    //   13: iconst_0
    //   14: istore #10
    //   16: dconst_0
    //   17: dstore #11
    //   19: dconst_0
    //   20: dstore #13
    //   22: dconst_0
    //   23: dstore #15
    //   25: aload #7
    //   27: instanceof net/minecraft/world/entity/player/Player
    //   30: ifeq -> 3445
    //   33: aload #7
    //   35: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   38: aconst_null
    //   39: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   42: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   45: dup
    //   46: invokespecial <init> : ()V
    //   49: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   52: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   55: astore #17
    //   57: aload #17
    //   59: getfield SecondTechnique : Z
    //   62: ifeq -> 73
    //   65: aload #17
    //   67: getfield PlayerCurseTechnique2 : D
    //   70: goto -> 78
    //   73: aload #17
    //   75: getfield PlayerCurseTechnique : D
    //   78: dstore #13
    //   80: aload #17
    //   82: getfield PlayerSelectCurseTechnique : D
    //   85: dstore #15
    //   87: aload #17
    //   89: getfield noChangeTechnique : Z
    //   92: ifne -> 114
    //   95: dload #15
    //   97: aload #7
    //   99: invokevirtual m_6144_ : ()Z
    //   102: ifeq -> 109
    //   105: iconst_m1
    //   106: goto -> 110
    //   109: iconst_1
    //   110: i2d
    //   111: dadd
    //   112: dstore #15
    //   114: dload #13
    //   116: ldc2_w 10.0
    //   119: dcmpg
    //   120: ifgt -> 3431
    //   123: ldc '-----'
    //   125: astore #8
    //   127: iconst_0
    //   128: istore #18
    //   130: iload #18
    //   132: bipush #25
    //   134: if_icmpge -> 3411
    //   137: iconst_0
    //   138: istore #9
    //   140: iconst_0
    //   141: istore #10
    //   143: dload #13
    //   145: ldc2_w -1.0
    //   148: dcmpl
    //   149: ifne -> 236
    //   152: dload #15
    //   154: ldc2_w 5.0
    //   157: dcmpl
    //   158: ifne -> 180
    //   161: iconst_1
    //   162: istore #10
    //   164: dconst_0
    //   165: dstore #11
    //   167: ldc 'jujutsu.technique.attack7'
    //   169: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   172: invokevirtual getString : ()Ljava/lang/String;
    //   175: astore #8
    //   177: goto -> 3254
    //   180: dload #15
    //   182: ldc2_w 6.0
    //   185: dcmpl
    //   186: ifne -> 208
    //   189: iconst_1
    //   190: istore #10
    //   192: dconst_0
    //   193: dstore #11
    //   195: ldc 'jujutsu.technique.attack4'
    //   197: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   200: invokevirtual getString : ()Ljava/lang/String;
    //   203: astore #8
    //   205: goto -> 3254
    //   208: dload #15
    //   210: ldc2_w 7.0
    //   213: dcmpl
    //   214: ifne -> 3254
    //   217: iconst_1
    //   218: istore #10
    //   220: dconst_0
    //   221: dstore #11
    //   223: ldc 'jujutsu.technique.attack5'
    //   225: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   228: invokevirtual getString : ()Ljava/lang/String;
    //   231: astore #8
    //   233: goto -> 3254
    //   236: dload #13
    //   238: dconst_1
    //   239: dcmpl
    //   240: ifne -> 438
    //   243: dload #15
    //   245: ldc2_w 5.0
    //   248: dcmpl
    //   249: ifne -> 270
    //   252: ldc 'jujutsu.technique.dismantle'
    //   254: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   257: invokevirtual getString : ()Ljava/lang/String;
    //   260: astore #8
    //   262: ldc2_w 100.0
    //   265: dstore #11
    //   267: goto -> 348
    //   270: dload #15
    //   272: ldc2_w 6.0
    //   275: dcmpl
    //   276: ifne -> 297
    //   279: ldc 'jujutsu.technique.cleave'
    //   281: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   284: invokevirtual getString : ()Ljava/lang/String;
    //   287: astore #8
    //   289: ldc2_w 200.0
    //   292: dstore #11
    //   294: goto -> 348
    //   297: dload #15
    //   299: ldc2_w 7.0
    //   302: dcmpl
    //   303: ifne -> 324
    //   306: ldc 'jujutsu.technique.open'
    //   308: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   311: invokevirtual getString : ()Ljava/lang/String;
    //   314: astore #8
    //   316: ldc2_w 500.0
    //   319: dstore #11
    //   321: goto -> 348
    //   324: dload #15
    //   326: ldc2_w 20.0
    //   329: dcmpl
    //   330: ifne -> 348
    //   333: ldc 'jujutsu.technique.malevolent_shrine'
    //   335: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   338: invokevirtual getString : ()Ljava/lang/String;
    //   341: astore #8
    //   343: ldc2_w 1250.0
    //   346: dstore #11
    //   348: dload #15
    //   350: ldc2_w 11.0
    //   353: dcmpl
    //   354: ifne -> 378
    //   357: iconst_1
    //   358: istore #10
    //   360: ldc 'jujutsu.technique.dismantle1'
    //   362: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   365: invokevirtual getString : ()Ljava/lang/String;
    //   368: astore #8
    //   370: ldc2_w 100.0
    //   373: dstore #11
    //   375: goto -> 3254
    //   378: dload #15
    //   380: ldc2_w 12.0
    //   383: dcmpl
    //   384: ifne -> 408
    //   387: iconst_1
    //   388: istore #10
    //   390: ldc 'jujutsu.technique.dismantle2'
    //   392: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   395: invokevirtual getString : ()Ljava/lang/String;
    //   398: astore #8
    //   400: ldc2_w 100.0
    //   403: dstore #11
    //   405: goto -> 3254
    //   408: dload #15
    //   410: ldc2_w 13.0
    //   413: dcmpl
    //   414: ifne -> 3254
    //   417: iconst_1
    //   418: istore #10
    //   420: ldc 'jujutsu.technique.dismantle3'
    //   422: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   425: invokevirtual getString : ()Ljava/lang/String;
    //   428: astore #8
    //   430: ldc2_w 100.0
    //   433: dstore #11
    //   435: goto -> 3254
    //   438: dload #13
    //   440: ldc2_w 2.0
    //   443: dcmpl
    //   444: ifne -> 610
    //   447: dload #15
    //   449: ldc2_w 5.0
    //   452: dcmpl
    //   453: ifne -> 475
    //   456: iconst_1
    //   457: istore #9
    //   459: ldc 'jujutsu.technique.infinity'
    //   461: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   464: invokevirtual getString : ()Ljava/lang/String;
    //   467: astore #8
    //   469: dconst_0
    //   470: dstore #11
    //   472: goto -> 3254
    //   475: dload #15
    //   477: ldc2_w 6.0
    //   480: dcmpl
    //   481: ifne -> 502
    //   484: ldc 'jujutsu.technique.blue'
    //   486: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   489: invokevirtual getString : ()Ljava/lang/String;
    //   492: astore #8
    //   494: ldc2_w 200.0
    //   497: dstore #11
    //   499: goto -> 3254
    //   502: dload #15
    //   504: ldc2_w 7.0
    //   507: dcmpl
    //   508: ifne -> 529
    //   511: ldc 'jujutsu.technique.red'
    //   513: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   516: invokevirtual getString : ()Ljava/lang/String;
    //   519: astore #8
    //   521: ldc2_w 500.0
    //   524: dstore #11
    //   526: goto -> 3254
    //   529: dload #15
    //   531: ldc2_w 8.0
    //   534: dcmpl
    //   535: ifne -> 556
    //   538: ldc 'jujutsu.technique.gojo1'
    //   540: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   543: invokevirtual getString : ()Ljava/lang/String;
    //   546: astore #8
    //   548: ldc2_w 200.0
    //   551: dstore #11
    //   553: goto -> 3254
    //   556: dload #15
    //   558: ldc2_w 15.0
    //   561: dcmpl
    //   562: ifne -> 583
    //   565: ldc 'jujutsu.technique.purple'
    //   567: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   570: invokevirtual getString : ()Ljava/lang/String;
    //   573: astore #8
    //   575: ldc2_w 1000.0
    //   578: dstore #11
    //   580: goto -> 3254
    //   583: dload #15
    //   585: ldc2_w 20.0
    //   588: dcmpl
    //   589: ifne -> 3254
    //   592: ldc 'jujutsu.technique.unlimited_void'
    //   594: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   597: invokevirtual getString : ()Ljava/lang/String;
    //   600: astore #8
    //   602: ldc2_w 1250.0
    //   605: dstore #11
    //   607: goto -> 3254
    //   610: dload #13
    //   612: ldc2_w 3.0
    //   615: dcmpl
    //   616: ifne -> 790
    //   619: dload #15
    //   621: ldc2_w 4.0
    //   624: dcmpl
    //   625: ifne -> 628
    //   628: dload #15
    //   630: ldc2_w 5.0
    //   633: dcmpl
    //   634: ifne -> 655
    //   637: ldc 'jujutsu.technique.explode'
    //   639: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   642: invokevirtual getString : ()Ljava/lang/String;
    //   645: astore #8
    //   647: ldc2_w 400.0
    //   650: dstore #11
    //   652: goto -> 3254
    //   655: dload #15
    //   657: ldc2_w 6.0
    //   660: dcmpl
    //   661: ifne -> 682
    //   664: ldc 'jujutsu.technique.get_crushed'
    //   666: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   669: invokevirtual getString : ()Ljava/lang/String;
    //   672: astore #8
    //   674: ldc2_w 250.0
    //   677: dstore #11
    //   679: goto -> 3254
    //   682: dload #15
    //   684: ldc2_w 7.0
    //   687: dcmpl
    //   688: ifne -> 709
    //   691: ldc 'jujutsu.technique.crumble_away'
    //   693: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   696: invokevirtual getString : ()Ljava/lang/String;
    //   699: astore #8
    //   701: ldc2_w 500.0
    //   704: dstore #11
    //   706: goto -> 3254
    //   709: dload #15
    //   711: ldc2_w 8.0
    //   714: dcmpl
    //   715: ifne -> 736
    //   718: ldc 'jujutsu.technique.dont_move'
    //   720: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   723: invokevirtual getString : ()Ljava/lang/String;
    //   726: astore #8
    //   728: ldc2_w 150.0
    //   731: dstore #11
    //   733: goto -> 3254
    //   736: dload #15
    //   738: ldc2_w 9.0
    //   741: dcmpl
    //   742: ifne -> 763
    //   745: ldc 'jujutsu.technique.blast_away'
    //   747: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   750: invokevirtual getString : ()Ljava/lang/String;
    //   753: astore #8
    //   755: ldc2_w 300.0
    //   758: dstore #11
    //   760: goto -> 3254
    //   763: dload #15
    //   765: ldc2_w 20.0
    //   768: dcmpl
    //   769: ifne -> 3254
    //   772: ldc 'effect.domain_expansion'
    //   774: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   777: invokevirtual getString : ()Ljava/lang/String;
    //   780: astore #8
    //   782: ldc2_w 1000.0
    //   785: dstore #11
    //   787: goto -> 3254
    //   790: dload #13
    //   792: ldc2_w 4.0
    //   795: dcmpl
    //   796: ifne -> 988
    //   799: dload #15
    //   801: ldc2_w 5.0
    //   804: dcmpl
    //   805: ifne -> 826
    //   808: ldc 'jujutsu.technique.flame_fire'
    //   810: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   813: invokevirtual getString : ()Ljava/lang/String;
    //   816: astore #8
    //   818: ldc2_w 180.0
    //   821: dstore #11
    //   823: goto -> 3254
    //   826: dload #15
    //   828: ldc2_w 6.0
    //   831: dcmpl
    //   832: ifne -> 853
    //   835: ldc 'jujutsu.technique.flame_fire2'
    //   837: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   840: invokevirtual getString : ()Ljava/lang/String;
    //   843: astore #8
    //   845: ldc2_w 120.0
    //   848: dstore #11
    //   850: goto -> 3254
    //   853: dload #15
    //   855: ldc2_w 7.0
    //   858: dcmpl
    //   859: ifne -> 880
    //   862: ldc 'jujutsu.technique.ember_insects'
    //   864: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   867: invokevirtual getString : ()Ljava/lang/String;
    //   870: astore #8
    //   872: ldc2_w 150.0
    //   875: dstore #11
    //   877: goto -> 3254
    //   880: dload #15
    //   882: ldc2_w 8.0
    //   885: dcmpl
    //   886: ifne -> 907
    //   889: ldc 'jujutsu.technique.flame_fire3'
    //   891: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   894: invokevirtual getString : ()Ljava/lang/String;
    //   897: astore #8
    //   899: ldc2_w 150.0
    //   902: dstore #11
    //   904: goto -> 3254
    //   907: dload #15
    //   909: ldc2_w 9.0
    //   912: dcmpl
    //   913: ifne -> 934
    //   916: ldc 'jujutsu.technique.flame_fire4'
    //   918: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   921: invokevirtual getString : ()Ljava/lang/String;
    //   924: astore #8
    //   926: ldc2_w 500.0
    //   929: dstore #11
    //   931: goto -> 3254
    //   934: dload #15
    //   936: ldc2_w 15.0
    //   939: dcmpl
    //   940: ifne -> 961
    //   943: ldc 'jujutsu.technique.meteor'
    //   945: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   948: invokevirtual getString : ()Ljava/lang/String;
    //   951: astore #8
    //   953: ldc2_w 1250.0
    //   956: dstore #11
    //   958: goto -> 3254
    //   961: dload #15
    //   963: ldc2_w 20.0
    //   966: dcmpl
    //   967: ifne -> 3254
    //   970: ldc 'jujutsu.technique.coffinofthe_iron_mountain'
    //   972: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   975: invokevirtual getString : ()Ljava/lang/String;
    //   978: astore #8
    //   980: ldc2_w 1250.0
    //   983: dstore #11
    //   985: goto -> 3254
    //   988: dload #13
    //   990: ldc2_w 5.0
    //   993: dcmpl
    //   994: ifne -> 1284
    //   997: dload #15
    //   999: ldc2_w 3.0
    //   1002: dcmpl
    //   1003: ifne -> 1027
    //   1006: iconst_1
    //   1007: istore #10
    //   1009: ldc 'jujutsu.technique.attack6'
    //   1011: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1014: invokevirtual getString : ()Ljava/lang/String;
    //   1017: astore #8
    //   1019: ldc2_w 50.0
    //   1022: dstore #11
    //   1024: goto -> 3254
    //   1027: dload #15
    //   1029: ldc2_w 5.0
    //   1032: dcmpl
    //   1033: ifne -> 1054
    //   1036: ldc 'jujutsu.technique.copy1'
    //   1038: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1041: invokevirtual getString : ()Ljava/lang/String;
    //   1044: astore #8
    //   1046: ldc2_w 500.0
    //   1049: dstore #11
    //   1051: goto -> 3254
    //   1054: dload #15
    //   1056: ldc2_w 6.0
    //   1059: dcmpl
    //   1060: ifne -> 1081
    //   1063: ldc 'advancements.skill_copy_dhruv_lakdawalla.title'
    //   1065: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1068: invokevirtual getString : ()Ljava/lang/String;
    //   1071: astore #8
    //   1073: ldc2_w 300.0
    //   1076: dstore #11
    //   1078: goto -> 3254
    //   1081: dload #15
    //   1083: ldc2_w 7.0
    //   1086: dcmpl
    //   1087: ifne -> 1108
    //   1090: ldc 'advancements.skill_copy_takako_uro.title'
    //   1092: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1095: invokevirtual getString : ()Ljava/lang/String;
    //   1098: astore #8
    //   1100: ldc2_w 200.0
    //   1103: dstore #11
    //   1105: goto -> 3254
    //   1108: dload #15
    //   1110: ldc2_w 10.0
    //   1113: dcmpl
    //   1114: ifne -> 1200
    //   1117: aload #7
    //   1119: instanceof net/minecraft/server/level/ServerPlayer
    //   1122: ifeq -> 1182
    //   1125: aload #7
    //   1127: checkcast net/minecraft/server/level/ServerPlayer
    //   1130: astore #19
    //   1132: aload #19
    //   1134: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1137: instanceof net/minecraft/server/level/ServerLevel
    //   1140: ifeq -> 1182
    //   1143: aload #19
    //   1145: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1148: aload #19
    //   1150: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1153: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1156: new net/minecraft/resources/ResourceLocation
    //   1159: dup
    //   1160: ldc 'jujutsucraft:skill_curseis_lifted'
    //   1162: invokespecial <init> : (Ljava/lang/String;)V
    //   1165: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1168: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1171: invokevirtual m_8193_ : ()Z
    //   1174: ifeq -> 1182
    //   1177: ldc 'entity.jujutsucraft.rika_2'
    //   1179: goto -> 1184
    //   1182: ldc 'entity.jujutsucraft.rika'
    //   1184: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1187: invokevirtual getString : ()Ljava/lang/String;
    //   1190: astore #8
    //   1192: ldc2_w 150.0
    //   1195: dstore #11
    //   1197: goto -> 3254
    //   1200: dload #15
    //   1202: ldc2_w 15.0
    //   1205: dcmpl
    //   1206: ifne -> 1227
    //   1209: ldc 'entity.jujutsucraft.pure_love_cannon'
    //   1211: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1214: invokevirtual getString : ()Ljava/lang/String;
    //   1217: astore #8
    //   1219: ldc2_w 1000.0
    //   1222: dstore #11
    //   1224: goto -> 3254
    //   1227: dload #15
    //   1229: ldc2_w 19.0
    //   1232: dcmpl
    //   1233: ifne -> 1256
    //   1236: iconst_1
    //   1237: istore #10
    //   1239: ldc_w 'jujutsu.technique.rika2'
    //   1242: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1245: invokevirtual getString : ()Ljava/lang/String;
    //   1248: astore #8
    //   1250: dconst_0
    //   1251: dstore #11
    //   1253: goto -> 3254
    //   1256: dload #15
    //   1258: ldc2_w 20.0
    //   1261: dcmpl
    //   1262: ifne -> 3254
    //   1265: ldc_w 'jujutsu.technique.okkotsu20'
    //   1268: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1271: invokevirtual getString : ()Ljava/lang/String;
    //   1274: astore #8
    //   1276: ldc2_w 1250.0
    //   1279: dstore #11
    //   1281: goto -> 3254
    //   1284: dload #13
    //   1286: ldc2_w 6.0
    //   1289: dcmpl
    //   1290: ifne -> 2306
    //   1293: dload #15
    //   1295: ldc2_w 4.0
    //   1298: dcmpl
    //   1299: ifne -> 1325
    //   1302: iconst_1
    //   1303: istore #9
    //   1305: iconst_1
    //   1306: istore #10
    //   1308: ldc_w 'jujutsu.technique.cancel'
    //   1311: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1314: invokevirtual getString : ()Ljava/lang/String;
    //   1317: astore #8
    //   1319: dconst_0
    //   1320: dstore #11
    //   1322: goto -> 1604
    //   1325: dload #15
    //   1327: ldc2_w 5.0
    //   1330: dcmpl
    //   1331: ifne -> 1353
    //   1334: ldc_w 'entity.jujutsucraft.divine_dog_white'
    //   1337: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1340: invokevirtual getString : ()Ljava/lang/String;
    //   1343: astore #8
    //   1345: ldc2_w 100.0
    //   1348: dstore #11
    //   1350: goto -> 1604
    //   1353: dload #15
    //   1355: ldc2_w 6.0
    //   1358: dcmpl
    //   1359: ifne -> 1381
    //   1362: ldc_w 'entity.jujutsucraft.divine_dog_black'
    //   1365: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1368: invokevirtual getString : ()Ljava/lang/String;
    //   1371: astore #8
    //   1373: ldc2_w 100.0
    //   1376: dstore #11
    //   1378: goto -> 1604
    //   1381: dload #15
    //   1383: ldc2_w 8.0
    //   1386: dcmpl
    //   1387: ifne -> 1523
    //   1390: aload #7
    //   1392: invokevirtual m_6144_ : ()Z
    //   1395: ifeq -> 1504
    //   1398: aload #7
    //   1400: instanceof net/minecraft/server/level/ServerPlayer
    //   1403: ifeq -> 1459
    //   1406: aload #7
    //   1408: checkcast net/minecraft/server/level/ServerPlayer
    //   1411: astore #19
    //   1413: aload #19
    //   1415: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1418: instanceof net/minecraft/server/level/ServerLevel
    //   1421: ifeq -> 1459
    //   1424: aload #19
    //   1426: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1429: aload #19
    //   1431: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1434: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1437: new net/minecraft/resources/ResourceLocation
    //   1440: dup
    //   1441: ldc_w 'jujutsucraft:skill_nue_titan'
    //   1444: invokespecial <init> : (Ljava/lang/String;)V
    //   1447: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1450: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1453: invokevirtual m_8193_ : ()Z
    //   1456: ifne -> 1485
    //   1459: aload #7
    //   1461: instanceof net/minecraft/world/entity/player/Player
    //   1464: ifeq -> 1504
    //   1467: aload #7
    //   1469: checkcast net/minecraft/world/entity/player/Player
    //   1472: astore #20
    //   1474: aload #20
    //   1476: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   1479: getfield f_35937_ : Z
    //   1482: ifeq -> 1504
    //   1485: ldc_w 'entity.jujutsucraft.nue_totality'
    //   1488: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1491: invokevirtual getString : ()Ljava/lang/String;
    //   1494: astore #8
    //   1496: ldc2_w 500.0
    //   1499: dstore #11
    //   1501: goto -> 1604
    //   1504: ldc_w 'entity.jujutsucraft.nue'
    //   1507: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1510: invokevirtual getString : ()Ljava/lang/String;
    //   1513: astore #8
    //   1515: ldc2_w 250.0
    //   1518: dstore #11
    //   1520: goto -> 1604
    //   1523: dload #15
    //   1525: ldc2_w 9.0
    //   1528: dcmpl
    //   1529: ifne -> 1551
    //   1532: ldc_w 'entity.jujutsucraft.great_serpent'
    //   1535: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1538: invokevirtual getString : ()Ljava/lang/String;
    //   1541: astore #8
    //   1543: ldc2_w 300.0
    //   1546: dstore #11
    //   1548: goto -> 1604
    //   1551: dload #15
    //   1553: ldc2_w 10.0
    //   1556: dcmpl
    //   1557: ifne -> 1579
    //   1560: ldc_w 'entity.jujutsucraft.toad'
    //   1563: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1566: invokevirtual getString : ()Ljava/lang/String;
    //   1569: astore #8
    //   1571: ldc2_w 150.0
    //   1574: dstore #11
    //   1576: goto -> 1604
    //   1579: dload #15
    //   1581: ldc2_w 7.0
    //   1584: dcmpl
    //   1585: ifne -> 1604
    //   1588: ldc_w 'entity.jujutsucraft.divine_dog_totality'
    //   1591: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1594: invokevirtual getString : ()Ljava/lang/String;
    //   1597: astore #8
    //   1599: ldc2_w 400.0
    //   1602: dstore #11
    //   1604: dload #15
    //   1606: ldc2_w 11.0
    //   1609: dcmpl
    //   1610: ifne -> 1839
    //   1613: aload #7
    //   1615: invokevirtual m_6144_ : ()Z
    //   1618: ifeq -> 1820
    //   1621: aload #7
    //   1623: instanceof net/minecraft/server/level/ServerPlayer
    //   1626: ifeq -> 1698
    //   1629: aload #7
    //   1631: checkcast net/minecraft/server/level/ServerPlayer
    //   1634: astore #19
    //   1636: aload #19
    //   1638: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1641: instanceof net/minecraft/server/level/ServerLevel
    //   1644: ifeq -> 1698
    //   1647: aload #19
    //   1649: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1652: aload #19
    //   1654: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1657: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1660: new net/minecraft/resources/ResourceLocation
    //   1663: dup
    //   1664: ldc_w 'jujutsucraft:skill_max_elephant'
    //   1667: invokespecial <init> : (Ljava/lang/String;)V
    //   1670: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1673: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1676: invokevirtual m_8193_ : ()Z
    //   1679: ifeq -> 1698
    //   1682: aload #7
    //   1684: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1687: ldc_w 'TenShadowsTechnique7'
    //   1690: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1693: dconst_0
    //   1694: dcmpl
    //   1695: ifge -> 1714
    //   1698: aload #7
    //   1700: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1703: ldc_w 'TenShadowsTechnique7'
    //   1706: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1709: dconst_0
    //   1710: dcmpl
    //   1711: ifle -> 1775
    //   1714: aload #7
    //   1716: instanceof net/minecraft/server/level/ServerPlayer
    //   1719: ifeq -> 1775
    //   1722: aload #7
    //   1724: checkcast net/minecraft/server/level/ServerPlayer
    //   1727: astore #20
    //   1729: aload #20
    //   1731: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1734: instanceof net/minecraft/server/level/ServerLevel
    //   1737: ifeq -> 1775
    //   1740: aload #20
    //   1742: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1745: aload #20
    //   1747: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1750: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1753: new net/minecraft/resources/ResourceLocation
    //   1756: dup
    //   1757: ldc_w 'jujutsucraft:skill_max_elephant_piercing_blood'
    //   1760: invokespecial <init> : (Ljava/lang/String;)V
    //   1763: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1766: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1769: invokevirtual m_8193_ : ()Z
    //   1772: ifne -> 1801
    //   1775: aload #7
    //   1777: instanceof net/minecraft/world/entity/player/Player
    //   1780: ifeq -> 1820
    //   1783: aload #7
    //   1785: checkcast net/minecraft/world/entity/player/Player
    //   1788: astore #21
    //   1790: aload #21
    //   1792: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   1795: getfield f_35937_ : Z
    //   1798: ifeq -> 1820
    //   1801: ldc_w 'jujutsu.technique.choso3'
    //   1804: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1807: invokevirtual getString : ()Ljava/lang/String;
    //   1810: astore #8
    //   1812: ldc2_w 200.0
    //   1815: dstore #11
    //   1817: goto -> 3254
    //   1820: ldc_w 'entity.jujutsucraft.max_elephant'
    //   1823: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1826: invokevirtual getString : ()Ljava/lang/String;
    //   1829: astore #8
    //   1831: ldc2_w 750.0
    //   1834: dstore #11
    //   1836: goto -> 3254
    //   1839: dload #15
    //   1841: ldc2_w 12.0
    //   1844: dcmpl
    //   1845: ifne -> 1867
    //   1848: ldc_w 'entity.jujutsucraft.rabbit_escape'
    //   1851: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1854: invokevirtual getString : ()Ljava/lang/String;
    //   1857: astore #8
    //   1859: ldc2_w 125.0
    //   1862: dstore #11
    //   1864: goto -> 3254
    //   1867: dload #15
    //   1869: ldc2_w 13.0
    //   1872: dcmpl
    //   1873: ifne -> 1895
    //   1876: ldc_w 'entity.jujutsucraft.round_deer'
    //   1879: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1882: invokevirtual getString : ()Ljava/lang/String;
    //   1885: astore #8
    //   1887: ldc2_w 600.0
    //   1890: dstore #11
    //   1892: goto -> 3254
    //   1895: dload #15
    //   1897: ldc2_w 14.0
    //   1900: dcmpl
    //   1901: ifne -> 1923
    //   1904: ldc_w 'entity.jujutsucraft.piercing_ox'
    //   1907: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1910: invokevirtual getString : ()Ljava/lang/String;
    //   1913: astore #8
    //   1915: ldc2_w 400.0
    //   1918: dstore #11
    //   1920: goto -> 3254
    //   1923: dload #15
    //   1925: ldc2_w 15.0
    //   1928: dcmpl
    //   1929: ifne -> 1951
    //   1932: ldc_w 'entity.jujutsucraft.tiger_funeral'
    //   1935: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1938: invokevirtual getString : ()Ljava/lang/String;
    //   1941: astore #8
    //   1943: ldc2_w 400.0
    //   1946: dstore #11
    //   1948: goto -> 3254
    //   1951: dload #15
    //   1953: ldc2_w 17.0
    //   1956: dcmpl
    //   1957: ifne -> 1979
    //   1960: ldc_w 'entity.jujutsucraft.merged_beast_agito'
    //   1963: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1966: invokevirtual getString : ()Ljava/lang/String;
    //   1969: astore #8
    //   1971: ldc2_w 600.0
    //   1974: dstore #11
    //   1976: goto -> 3254
    //   1979: dload #15
    //   1981: ldc2_w 18.0
    //   1984: dcmpl
    //   1985: ifne -> 2278
    //   1988: aload #7
    //   1990: instanceof net/minecraft/world/entity/LivingEntity
    //   1993: ifeq -> 2014
    //   1996: aload #7
    //   1998: checkcast net/minecraft/world/entity/LivingEntity
    //   2001: astore #19
    //   2003: aload #19
    //   2005: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2008: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2011: goto -> 2017
    //   2014: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2017: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2020: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   2023: invokevirtual get : ()Ljava/lang/Object;
    //   2026: if_acmpne -> 2049
    //   2029: iconst_1
    //   2030: istore #9
    //   2032: ldc_w 'entity.jujutsucraft.eight_handled_sword_divergent_sila_divine_general_mahoraga'
    //   2035: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2038: invokevirtual getString : ()Ljava/lang/String;
    //   2041: astore #8
    //   2043: dconst_0
    //   2044: dstore #11
    //   2046: goto -> 3254
    //   2049: aload #7
    //   2051: invokevirtual m_6144_ : ()Z
    //   2054: ifeq -> 2259
    //   2057: aload #7
    //   2059: instanceof net/minecraft/server/level/ServerPlayer
    //   2062: ifeq -> 2134
    //   2065: aload #7
    //   2067: checkcast net/minecraft/server/level/ServerPlayer
    //   2070: astore #20
    //   2072: aload #20
    //   2074: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2077: instanceof net/minecraft/server/level/ServerLevel
    //   2080: ifeq -> 2134
    //   2083: aload #20
    //   2085: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2088: aload #20
    //   2090: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2093: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2096: new net/minecraft/resources/ResourceLocation
    //   2099: dup
    //   2100: ldc_w 'jujutsucraft:skill_mahoraga'
    //   2103: invokespecial <init> : (Ljava/lang/String;)V
    //   2106: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2109: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2112: invokevirtual m_8193_ : ()Z
    //   2115: ifeq -> 2134
    //   2118: aload #7
    //   2120: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2123: ldc_w 'TenShadowsTechnique14'
    //   2126: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2129: dconst_0
    //   2130: dcmpl
    //   2131: ifge -> 2150
    //   2134: aload #7
    //   2136: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2139: ldc_w 'TenShadowsTechnique14'
    //   2142: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2145: dconst_0
    //   2146: dcmpl
    //   2147: ifle -> 2211
    //   2150: aload #7
    //   2152: instanceof net/minecraft/server/level/ServerPlayer
    //   2155: ifeq -> 2211
    //   2158: aload #7
    //   2160: checkcast net/minecraft/server/level/ServerPlayer
    //   2163: astore #21
    //   2165: aload #21
    //   2167: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2170: instanceof net/minecraft/server/level/ServerLevel
    //   2173: ifeq -> 2211
    //   2176: aload #21
    //   2178: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2181: aload #21
    //   2183: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2186: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2189: new net/minecraft/resources/ResourceLocation
    //   2192: dup
    //   2193: ldc_w 'jujutsucraft:skill_mahoraga_wheel'
    //   2196: invokespecial <init> : (Ljava/lang/String;)V
    //   2199: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2202: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2205: invokevirtual m_8193_ : ()Z
    //   2208: ifne -> 2237
    //   2211: aload #7
    //   2213: instanceof net/minecraft/world/entity/player/Player
    //   2216: ifeq -> 2259
    //   2219: aload #7
    //   2221: checkcast net/minecraft/world/entity/player/Player
    //   2224: astore #22
    //   2226: aload #22
    //   2228: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   2231: getfield f_35937_ : Z
    //   2234: ifeq -> 2259
    //   2237: iconst_1
    //   2238: istore #9
    //   2240: ldc_w 'item.jujutsucraft.mahoraga_wheel_helmet'
    //   2243: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2246: invokevirtual getString : ()Ljava/lang/String;
    //   2249: astore #8
    //   2251: ldc2_w 1000.0
    //   2254: dstore #11
    //   2256: goto -> 3254
    //   2259: ldc_w 'entity.jujutsucraft.eight_handled_sword_divergent_sila_divine_general_mahoraga'
    //   2262: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2265: invokevirtual getString : ()Ljava/lang/String;
    //   2268: astore #8
    //   2270: ldc2_w 1000.0
    //   2273: dstore #11
    //   2275: goto -> 3254
    //   2278: dload #15
    //   2280: ldc2_w 20.0
    //   2283: dcmpl
    //   2284: ifne -> 3254
    //   2287: ldc_w 'jujutsu.technique.chimera_shadow_garden'
    //   2290: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2293: invokevirtual getString : ()Ljava/lang/String;
    //   2296: astore #8
    //   2298: ldc2_w 1250.0
    //   2301: dstore #11
    //   2303: goto -> 3254
    //   2306: dload #13
    //   2308: ldc2_w 7.0
    //   2311: dcmpl
    //   2312: ifne -> 2581
    //   2315: dload #15
    //   2317: ldc2_w 3.0
    //   2320: dcmpl
    //   2321: ifne -> 2346
    //   2324: iconst_1
    //   2325: istore #10
    //   2327: ldc2_w 50.0
    //   2330: dstore #11
    //   2332: ldc_w 'jujutsu.technique.kick'
    //   2335: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2338: invokevirtual getString : ()Ljava/lang/String;
    //   2341: astore #8
    //   2343: goto -> 2470
    //   2346: dload #15
    //   2348: ldc2_w 4.0
    //   2351: dcmpl
    //   2352: ifne -> 2376
    //   2355: iconst_1
    //   2356: istore #10
    //   2358: ldc2_w 50.0
    //   2361: dstore #11
    //   2363: ldc 'jujutsu.technique.attack4'
    //   2365: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2368: invokevirtual getString : ()Ljava/lang/String;
    //   2371: astore #8
    //   2373: goto -> 2470
    //   2376: dload #15
    //   2378: ldc2_w 5.0
    //   2381: dcmpl
    //   2382: ifne -> 2410
    //   2385: iconst_1
    //   2386: istore #10
    //   2388: iconst_1
    //   2389: istore #9
    //   2391: ldc_w 'jujutsu.technique.kashimo1'
    //   2394: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2397: invokevirtual getString : ()Ljava/lang/String;
    //   2400: astore #8
    //   2402: ldc2_w 200.0
    //   2405: dstore #11
    //   2407: goto -> 2470
    //   2410: dload #15
    //   2412: ldc2_w 10.0
    //   2415: dcmpl
    //   2416: ifne -> 2444
    //   2419: iconst_1
    //   2420: istore #9
    //   2422: iconst_1
    //   2423: istore #10
    //   2425: ldc_w 'jujutsu.technique.kashimo2'
    //   2428: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2431: invokevirtual getString : ()Ljava/lang/String;
    //   2434: astore #8
    //   2436: ldc2_w 100.0
    //   2439: dstore #11
    //   2441: goto -> 2470
    //   2444: dload #15
    //   2446: ldc2_w 15.0
    //   2449: dcmpl
    //   2450: ifne -> 2470
    //   2453: iconst_1
    //   2454: istore #9
    //   2456: ldc_w 'effect.mythical_beast_amber_effect'
    //   2459: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2462: invokevirtual getString : ()Ljava/lang/String;
    //   2465: astore #8
    //   2467: dconst_0
    //   2468: dstore #11
    //   2470: dload #15
    //   2472: ldc2_w 16.0
    //   2475: dcmpl
    //   2476: ifne -> 2498
    //   2479: ldc_w 'jujutsu.technique.kashimo_ah'
    //   2482: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2485: invokevirtual getString : ()Ljava/lang/String;
    //   2488: astore #8
    //   2490: ldc2_w 100.0
    //   2493: dstore #11
    //   2495: goto -> 2554
    //   2498: dload #15
    //   2500: ldc2_w 17.0
    //   2503: dcmpl
    //   2504: ifne -> 2526
    //   2507: ldc_w 'jujutsu.technique.kashimo_energy_wave'
    //   2510: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2513: invokevirtual getString : ()Ljava/lang/String;
    //   2516: astore #8
    //   2518: ldc2_w 250.0
    //   2521: dstore #11
    //   2523: goto -> 2554
    //   2526: dload #15
    //   2528: ldc2_w 19.0
    //   2531: dcmpl
    //   2532: ifne -> 2554
    //   2535: iconst_1
    //   2536: istore #10
    //   2538: ldc_w 'jujutsu.technique.flying_kick'
    //   2541: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2544: invokevirtual getString : ()Ljava/lang/String;
    //   2547: astore #8
    //   2549: ldc2_w 400.0
    //   2552: dstore #11
    //   2554: dload #15
    //   2556: ldc2_w 20.0
    //   2559: dcmpl
    //   2560: ifne -> 3254
    //   2563: ldc 'effect.domain_expansion'
    //   2565: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2568: invokevirtual getString : ()Ljava/lang/String;
    //   2571: astore #8
    //   2573: ldc2_w 1250.0
    //   2576: dstore #11
    //   2578: goto -> 3254
    //   2581: dload #13
    //   2583: ldc2_w 8.0
    //   2586: dcmpl
    //   2587: ifne -> 2758
    //   2590: dload #15
    //   2592: ldc2_w 5.0
    //   2595: dcmpl
    //   2596: ifne -> 2618
    //   2599: ldc_w 'jujutsu.technique.dagon1'
    //   2602: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2605: invokevirtual getString : ()Ljava/lang/String;
    //   2608: astore #8
    //   2610: ldc2_w 100.0
    //   2613: dstore #11
    //   2615: goto -> 3254
    //   2618: dload #15
    //   2620: ldc2_w 6.0
    //   2623: dcmpl
    //   2624: ifne -> 2646
    //   2627: ldc_w 'jujutsu.technique.dagon2'
    //   2630: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2633: invokevirtual getString : ()Ljava/lang/String;
    //   2636: astore #8
    //   2638: ldc2_w 150.0
    //   2641: dstore #11
    //   2643: goto -> 3254
    //   2646: dload #15
    //   2648: ldc2_w 7.0
    //   2651: dcmpl
    //   2652: ifne -> 2674
    //   2655: ldc_w 'jujutsu.technique.dagon3'
    //   2658: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2661: invokevirtual getString : ()Ljava/lang/String;
    //   2664: astore #8
    //   2666: ldc2_w 150.0
    //   2669: dstore #11
    //   2671: goto -> 3254
    //   2674: dload #15
    //   2676: ldc2_w 9.0
    //   2679: dcmpl
    //   2680: ifne -> 2702
    //   2683: ldc_w 'jujutsu.technique.dagon5'
    //   2686: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2689: invokevirtual getString : ()Ljava/lang/String;
    //   2692: astore #8
    //   2694: ldc2_w 250.0
    //   2697: dstore #11
    //   2699: goto -> 3254
    //   2702: dload #15
    //   2704: ldc2_w 10.0
    //   2707: dcmpl
    //   2708: ifne -> 2730
    //   2711: ldc_w 'entity.jujutsucraft.bathynomus_giganteus'
    //   2714: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2717: invokevirtual getString : ()Ljava/lang/String;
    //   2720: astore #8
    //   2722: ldc2_w 400.0
    //   2725: dstore #11
    //   2727: goto -> 3254
    //   2730: dload #15
    //   2732: ldc2_w 20.0
    //   2735: dcmpl
    //   2736: ifne -> 3254
    //   2739: ldc_w 'jujutsu.technique.dagon20'
    //   2742: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2745: invokevirtual getString : ()Ljava/lang/String;
    //   2748: astore #8
    //   2750: ldc2_w 1250.0
    //   2753: dstore #11
    //   2755: goto -> 3254
    //   2758: dload #13
    //   2760: ldc2_w 9.0
    //   2763: dcmpl
    //   2764: ifne -> 2986
    //   2767: dload #15
    //   2769: ldc2_w 4.0
    //   2772: dcmpl
    //   2773: ifne -> 2835
    //   2776: aload #7
    //   2778: instanceof net/minecraft/world/entity/LivingEntity
    //   2781: ifeq -> 2799
    //   2784: aload #7
    //   2786: checkcast net/minecraft/world/entity/LivingEntity
    //   2789: astore #19
    //   2791: aload #19
    //   2793: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2796: goto -> 2802
    //   2799: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2802: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2805: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GARUDA_ITEM : Lnet/minecraftforge/registries/RegistryObject;
    //   2808: invokevirtual get : ()Ljava/lang/Object;
    //   2811: if_acmpne -> 2835
    //   2814: iconst_1
    //   2815: istore #10
    //   2817: ldc 'jujutsu.technique.attack7'
    //   2819: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2822: invokevirtual getString : ()Ljava/lang/String;
    //   2825: astore #8
    //   2827: ldc2_w 50.0
    //   2830: dstore #11
    //   2832: goto -> 3254
    //   2835: dload #15
    //   2837: ldc2_w 5.0
    //   2840: dcmpl
    //   2841: ifne -> 2901
    //   2844: aload #7
    //   2846: instanceof net/minecraft/world/entity/LivingEntity
    //   2849: ifeq -> 2867
    //   2852: aload #7
    //   2854: checkcast net/minecraft/world/entity/LivingEntity
    //   2857: astore #20
    //   2859: aload #20
    //   2861: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2864: goto -> 2870
    //   2867: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2870: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2873: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GARUDA_ITEM_BALL : Lnet/minecraftforge/registries/RegistryObject;
    //   2876: invokevirtual get : ()Ljava/lang/Object;
    //   2879: if_acmpne -> 2901
    //   2882: ldc_w 'jujutsu.technique.shoot'
    //   2885: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2888: invokevirtual getString : ()Ljava/lang/String;
    //   2891: astore #8
    //   2893: ldc2_w 500.0
    //   2896: dstore #11
    //   2898: goto -> 3254
    //   2901: dload #15
    //   2903: ldc2_w 6.0
    //   2906: dcmpl
    //   2907: ifne -> 2929
    //   2910: ldc_w 'entity.jujutsucraft.garuda'
    //   2913: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2916: invokevirtual getString : ()Ljava/lang/String;
    //   2919: astore #8
    //   2921: ldc2_w 75.0
    //   2924: dstore #11
    //   2926: goto -> 3254
    //   2929: dload #15
    //   2931: ldc2_w 10.0
    //   2934: dcmpl
    //   2935: ifne -> 2958
    //   2938: iconst_1
    //   2939: istore #9
    //   2941: ldc_w 'effect.star_rage'
    //   2944: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2947: invokevirtual getString : ()Ljava/lang/String;
    //   2950: astore #8
    //   2952: dconst_0
    //   2953: dstore #11
    //   2955: goto -> 3254
    //   2958: dload #15
    //   2960: ldc2_w 20.0
    //   2963: dcmpl
    //   2964: ifne -> 3254
    //   2967: ldc_w 'jujutsu.technique.tsukumo_domain'
    //   2970: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2973: invokevirtual getString : ()Ljava/lang/String;
    //   2976: astore #8
    //   2978: ldc2_w 1250.0
    //   2981: dstore #11
    //   2983: goto -> 3254
    //   2986: dload #13
    //   2988: ldc2_w 10.0
    //   2991: dcmpl
    //   2992: ifne -> 3254
    //   2995: dload #15
    //   2997: ldc2_w 5.0
    //   3000: dcmpl
    //   3001: ifne -> 3023
    //   3004: ldc_w 'jujutsu.technique.choso1'
    //   3007: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   3010: invokevirtual getString : ()Ljava/lang/String;
    //   3013: astore #8
    //   3015: ldc2_w 120.0
    //   3018: dstore #11
    //   3020: goto -> 3254
    //   3023: dload #15
    //   3025: ldc2_w 6.0
    //   3028: dcmpl
    //   3029: ifne -> 3051
    //   3032: ldc_w 'jujutsu.technique.choso2'
    //   3035: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   3038: invokevirtual getString : ()Ljava/lang/String;
    //   3041: astore #8
    //   3043: ldc2_w 25.0
    //   3046: dstore #11
    //   3048: goto -> 3254
    //   3051: dload #15
    //   3053: ldc2_w 7.0
    //   3056: dcmpl
    //   3057: ifne -> 3079
    //   3060: ldc_w 'jujutsu.technique.choso3'
    //   3063: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   3066: invokevirtual getString : ()Ljava/lang/String;
    //   3069: astore #8
    //   3071: ldc2_w 200.0
    //   3074: dstore #11
    //   3076: goto -> 3254
    //   3079: dload #15
    //   3081: ldc2_w 8.0
    //   3084: dcmpl
    //   3085: ifne -> 3107
    //   3088: ldc_w 'jujutsu.technique.choso4'
    //   3091: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   3094: invokevirtual getString : ()Ljava/lang/String;
    //   3097: astore #8
    //   3099: ldc2_w 100.0
    //   3102: dstore #11
    //   3104: goto -> 3254
    //   3107: dload #15
    //   3109: ldc2_w 9.0
    //   3112: dcmpl
    //   3113: ifne -> 3174
    //   3116: iconst_1
    //   3117: istore #9
    //   3119: ldc_w 'jujutsu.technique.choso5'
    //   3122: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   3125: invokevirtual getString : ()Ljava/lang/String;
    //   3128: astore #8
    //   3130: aload #7
    //   3132: instanceof net/minecraft/world/entity/LivingEntity
    //   3135: ifeq -> 3162
    //   3138: aload #7
    //   3140: checkcast net/minecraft/world/entity/LivingEntity
    //   3143: astore #19
    //   3145: aload #19
    //   3147: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD : Lnet/minecraftforge/registries/RegistryObject;
    //   3150: invokevirtual get : ()Ljava/lang/Object;
    //   3153: checkcast net/minecraft/world/effect/MobEffect
    //   3156: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3159: ifne -> 3167
    //   3162: bipush #100
    //   3164: goto -> 3168
    //   3167: iconst_0
    //   3168: i2d
    //   3169: dstore #11
    //   3171: goto -> 3254
    //   3174: dload #15
    //   3176: ldc2_w 16.0
    //   3179: dcmpl
    //   3180: ifne -> 3202
    //   3183: ldc_w 'jujutsu.technique.choso6'
    //   3186: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   3189: invokevirtual getString : ()Ljava/lang/String;
    //   3192: astore #8
    //   3194: ldc2_w 400.0
    //   3197: dstore #11
    //   3199: goto -> 3254
    //   3202: dload #15
    //   3204: ldc2_w 18.0
    //   3207: dcmpl
    //   3208: ifne -> 3230
    //   3211: ldc_w 'item.jujutsucraft.wing_king_chestplate'
    //   3214: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   3217: invokevirtual getString : ()Ljava/lang/String;
    //   3220: astore #8
    //   3222: ldc2_w 150.0
    //   3225: dstore #11
    //   3227: goto -> 3254
    //   3230: dload #15
    //   3232: ldc2_w 20.0
    //   3235: dcmpl
    //   3236: ifne -> 3254
    //   3239: ldc 'effect.domain_expansion'
    //   3241: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   3244: invokevirtual getString : ()Ljava/lang/String;
    //   3247: astore #8
    //   3249: ldc2_w 1250.0
    //   3252: dstore #11
    //   3254: dload #15
    //   3256: dconst_0
    //   3257: dcmpl
    //   3258: iflt -> 3299
    //   3261: dload #15
    //   3263: ldc2_w 2.0
    //   3266: dcmpg
    //   3267: ifgt -> 3299
    //   3270: dload #15
    //   3272: dconst_1
    //   3273: dadd
    //   3274: invokestatic round : (D)J
    //   3277: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   3282: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   3285: invokevirtual getString : ()Ljava/lang/String;
    //   3288: astore #8
    //   3290: iconst_1
    //   3291: istore #10
    //   3293: dconst_0
    //   3294: dstore #11
    //   3296: goto -> 3328
    //   3299: dload #15
    //   3301: ldc2_w 21.0
    //   3304: dcmpl
    //   3305: ifne -> 3328
    //   3308: ldc_w 'jujutsu.technique.cancel_domain'
    //   3311: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   3314: invokevirtual getString : ()Ljava/lang/String;
    //   3317: astore #8
    //   3319: iconst_1
    //   3320: istore #10
    //   3322: iconst_1
    //   3323: istore #9
    //   3325: dconst_0
    //   3326: dstore #11
    //   3328: aload #8
    //   3330: ldc '-----'
    //   3332: invokevirtual equals : (Ljava/lang/Object;)Z
    //   3335: ifne -> 3359
    //   3338: aload_0
    //   3339: dload_1
    //   3340: dload_3
    //   3341: dload #5
    //   3343: aload #7
    //   3345: dload #13
    //   3347: dload #15
    //   3349: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;DD)Z
    //   3352: ifeq -> 3411
    //   3355: ldc '-----'
    //   3357: astore #8
    //   3359: dload #15
    //   3361: aload #7
    //   3363: invokevirtual m_6144_ : ()Z
    //   3366: ifeq -> 3373
    //   3369: iconst_m1
    //   3370: goto -> 3374
    //   3373: iconst_1
    //   3374: i2d
    //   3375: dadd
    //   3376: dstore #15
    //   3378: dload #15
    //   3380: dconst_0
    //   3381: dcmpg
    //   3382: ifge -> 3393
    //   3385: ldc2_w 21.0
    //   3388: dstore #15
    //   3390: goto -> 3405
    //   3393: dload #15
    //   3395: ldc2_w 21.0
    //   3398: dcmpl
    //   3399: ifle -> 3405
    //   3402: dconst_0
    //   3403: dstore #15
    //   3405: iinc #18, 1
    //   3408: goto -> 130
    //   3411: aload #7
    //   3413: iload #9
    //   3415: iload #10
    //   3417: dload #11
    //   3419: dload #13
    //   3421: dload #15
    //   3423: aload #8
    //   3425: invokestatic execute : (Lnet/minecraft/world/entity/Entity;ZZDDDLjava/lang/String;)V
    //   3428: goto -> 3445
    //   3431: aload_0
    //   3432: dload_1
    //   3433: dload_3
    //   3434: dload #5
    //   3436: aload #7
    //   3438: dload #13
    //   3440: dload #15
    //   3442: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;DD)V
    //   3445: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #20	-> 0
    //   #21	-> 5
    //   #22	-> 6
    //   #23	-> 10
    //   #24	-> 13
    //   #25	-> 16
    //   #26	-> 19
    //   #27	-> 22
    //   #28	-> 25
    //   #29	-> 33
    //   #30	-> 57
    //   #31	-> 80
    //   #32	-> 87
    //   #33	-> 95
    //   #35	-> 114
    //   #36	-> 123
    //   #37	-> 127
    //   #38	-> 137
    //   #39	-> 140
    //   #40	-> 143
    //   #41	-> 152
    //   #42	-> 161
    //   #43	-> 164
    //   #44	-> 167
    //   #45	-> 180
    //   #46	-> 189
    //   #47	-> 192
    //   #48	-> 195
    //   #49	-> 208
    //   #50	-> 217
    //   #51	-> 220
    //   #52	-> 223
    //   #54	-> 236
    //   #55	-> 243
    //   #56	-> 252
    //   #57	-> 262
    //   #58	-> 270
    //   #59	-> 279
    //   #60	-> 289
    //   #61	-> 297
    //   #62	-> 306
    //   #63	-> 316
    //   #64	-> 324
    //   #65	-> 333
    //   #66	-> 343
    //   #68	-> 348
    //   #69	-> 357
    //   #70	-> 360
    //   #71	-> 370
    //   #72	-> 378
    //   #73	-> 387
    //   #74	-> 390
    //   #75	-> 400
    //   #76	-> 408
    //   #77	-> 417
    //   #78	-> 420
    //   #79	-> 430
    //   #81	-> 438
    //   #82	-> 447
    //   #83	-> 456
    //   #84	-> 459
    //   #85	-> 469
    //   #86	-> 475
    //   #87	-> 484
    //   #88	-> 494
    //   #89	-> 502
    //   #90	-> 511
    //   #91	-> 521
    //   #92	-> 529
    //   #93	-> 538
    //   #94	-> 548
    //   #95	-> 556
    //   #96	-> 565
    //   #97	-> 575
    //   #98	-> 583
    //   #99	-> 592
    //   #100	-> 602
    //   #102	-> 610
    //   #103	-> 619
    //   #108	-> 628
    //   #109	-> 637
    //   #110	-> 647
    //   #111	-> 655
    //   #112	-> 664
    //   #113	-> 674
    //   #114	-> 682
    //   #115	-> 691
    //   #116	-> 701
    //   #117	-> 709
    //   #118	-> 718
    //   #119	-> 728
    //   #120	-> 736
    //   #121	-> 745
    //   #122	-> 755
    //   #123	-> 763
    //   #124	-> 772
    //   #125	-> 782
    //   #127	-> 790
    //   #128	-> 799
    //   #129	-> 808
    //   #130	-> 818
    //   #131	-> 826
    //   #132	-> 835
    //   #133	-> 845
    //   #134	-> 853
    //   #135	-> 862
    //   #136	-> 872
    //   #137	-> 880
    //   #138	-> 889
    //   #139	-> 899
    //   #140	-> 907
    //   #141	-> 916
    //   #142	-> 926
    //   #143	-> 934
    //   #144	-> 943
    //   #145	-> 953
    //   #146	-> 961
    //   #147	-> 970
    //   #148	-> 980
    //   #150	-> 988
    //   #151	-> 997
    //   #152	-> 1006
    //   #153	-> 1009
    //   #154	-> 1019
    //   #155	-> 1027
    //   #156	-> 1036
    //   #157	-> 1046
    //   #158	-> 1054
    //   #159	-> 1063
    //   #160	-> 1073
    //   #161	-> 1081
    //   #162	-> 1090
    //   #163	-> 1100
    //   #164	-> 1108
    //   #166	-> 1117
    //   #165	-> 1125
    //   #166	-> 1145
    //   #167	-> 1177
    //   #168	-> 1182
    //   #165	-> 1184
    //   #169	-> 1187
    //   #170	-> 1192
    //   #171	-> 1200
    //   #172	-> 1209
    //   #173	-> 1219
    //   #174	-> 1227
    //   #175	-> 1236
    //   #176	-> 1239
    //   #177	-> 1250
    //   #178	-> 1256
    //   #179	-> 1265
    //   #180	-> 1276
    //   #182	-> 1284
    //   #183	-> 1293
    //   #184	-> 1302
    //   #185	-> 1305
    //   #186	-> 1308
    //   #187	-> 1319
    //   #188	-> 1325
    //   #189	-> 1334
    //   #190	-> 1345
    //   #191	-> 1353
    //   #192	-> 1362
    //   #193	-> 1373
    //   #194	-> 1381
    //   #195	-> 1390
    //   #196	-> 1426
    //   #197	-> 1467
    //   #198	-> 1485
    //   #199	-> 1496
    //   #201	-> 1504
    //   #202	-> 1515
    //   #204	-> 1523
    //   #205	-> 1532
    //   #206	-> 1543
    //   #207	-> 1551
    //   #208	-> 1560
    //   #209	-> 1571
    //   #211	-> 1579
    //   #212	-> 1588
    //   #213	-> 1599
    //   #216	-> 1604
    //   #217	-> 1613
    //   #218	-> 1649
    //   #219	-> 1684
    //   #220	-> 1731
    //   #221	-> 1742
    //   #222	-> 1783
    //   #223	-> 1801
    //   #224	-> 1812
    //   #226	-> 1820
    //   #227	-> 1831
    //   #229	-> 1839
    //   #230	-> 1848
    //   #231	-> 1859
    //   #232	-> 1867
    //   #233	-> 1876
    //   #234	-> 1887
    //   #235	-> 1895
    //   #236	-> 1904
    //   #237	-> 1915
    //   #238	-> 1923
    //   #239	-> 1932
    //   #240	-> 1943
    //   #241	-> 1951
    //   #242	-> 1960
    //   #243	-> 1971
    //   #244	-> 1979
    //   #245	-> 1988
    //   #246	-> 2029
    //   #247	-> 2032
    //   #248	-> 2043
    //   #249	-> 2049
    //   #250	-> 2085
    //   #251	-> 2120
    //   #252	-> 2167
    //   #253	-> 2219
    //   #254	-> 2237
    //   #255	-> 2240
    //   #256	-> 2251
    //   #258	-> 2259
    //   #259	-> 2270
    //   #261	-> 2278
    //   #262	-> 2287
    //   #263	-> 2298
    //   #265	-> 2306
    //   #266	-> 2315
    //   #267	-> 2324
    //   #268	-> 2327
    //   #269	-> 2332
    //   #270	-> 2346
    //   #271	-> 2355
    //   #272	-> 2358
    //   #273	-> 2363
    //   #274	-> 2376
    //   #275	-> 2385
    //   #276	-> 2388
    //   #277	-> 2391
    //   #278	-> 2402
    //   #279	-> 2410
    //   #280	-> 2419
    //   #281	-> 2422
    //   #282	-> 2425
    //   #283	-> 2436
    //   #284	-> 2444
    //   #285	-> 2453
    //   #286	-> 2456
    //   #287	-> 2467
    //   #289	-> 2470
    //   #290	-> 2479
    //   #291	-> 2490
    //   #292	-> 2498
    //   #293	-> 2507
    //   #294	-> 2518
    //   #295	-> 2526
    //   #296	-> 2535
    //   #297	-> 2538
    //   #298	-> 2549
    //   #300	-> 2554
    //   #301	-> 2563
    //   #302	-> 2573
    //   #304	-> 2581
    //   #305	-> 2590
    //   #306	-> 2599
    //   #307	-> 2610
    //   #308	-> 2618
    //   #309	-> 2627
    //   #310	-> 2638
    //   #311	-> 2646
    //   #312	-> 2655
    //   #313	-> 2666
    //   #314	-> 2674
    //   #315	-> 2683
    //   #316	-> 2694
    //   #317	-> 2702
    //   #318	-> 2711
    //   #319	-> 2722
    //   #320	-> 2730
    //   #321	-> 2739
    //   #322	-> 2750
    //   #324	-> 2758
    //   #325	-> 2767
    //   #326	-> 2814
    //   #327	-> 2817
    //   #328	-> 2827
    //   #329	-> 2835
    //   #330	-> 2882
    //   #331	-> 2893
    //   #332	-> 2901
    //   #333	-> 2910
    //   #334	-> 2921
    //   #335	-> 2929
    //   #336	-> 2938
    //   #337	-> 2941
    //   #338	-> 2952
    //   #339	-> 2958
    //   #340	-> 2967
    //   #341	-> 2978
    //   #343	-> 2986
    //   #344	-> 2995
    //   #345	-> 3004
    //   #346	-> 3015
    //   #347	-> 3023
    //   #348	-> 3032
    //   #349	-> 3043
    //   #350	-> 3051
    //   #351	-> 3060
    //   #352	-> 3071
    //   #353	-> 3079
    //   #354	-> 3088
    //   #355	-> 3099
    //   #356	-> 3107
    //   #357	-> 3116
    //   #358	-> 3119
    //   #359	-> 3130
    //   #360	-> 3174
    //   #361	-> 3183
    //   #362	-> 3194
    //   #363	-> 3202
    //   #364	-> 3211
    //   #365	-> 3222
    //   #366	-> 3230
    //   #367	-> 3239
    //   #368	-> 3249
    //   #371	-> 3254
    //   #372	-> 3270
    //   #373	-> 3290
    //   #374	-> 3293
    //   #375	-> 3299
    //   #376	-> 3308
    //   #377	-> 3319
    //   #378	-> 3322
    //   #379	-> 3325
    //   #381	-> 3328
    //   #382	-> 3338
    //   #383	-> 3355
    //   #388	-> 3359
    //   #389	-> 3378
    //   #390	-> 3385
    //   #391	-> 3393
    //   #392	-> 3402
    //   #37	-> 3405
    //   #395	-> 3411
    //   #397	-> 3431
    //   #400	-> 3445
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   1132	50	19	_plr36	Lnet/minecraft/server/level/ServerPlayer;
    //   1413	46	19	_plr45	Lnet/minecraft/server/level/ServerPlayer;
    //   1474	11	20	_plr	Lnet/minecraft/world/entity/player/Player;
    //   1636	62	19	_plr53	Lnet/minecraft/server/level/ServerPlayer;
    //   1729	46	20	_plr56	Lnet/minecraft/server/level/ServerPlayer;
    //   1790	11	21	_plr	Lnet/minecraft/world/entity/player/Player;
    //   2003	11	19	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2072	62	20	_plr69	Lnet/minecraft/server/level/ServerPlayer;
    //   2165	46	21	_plr72	Lnet/minecraft/server/level/ServerPlayer;
    //   2226	11	22	_plr	Lnet/minecraft/world/entity/player/Player;
    //   2791	8	19	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2859	8	20	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3145	17	19	_livEnt106	Lnet/minecraft/world/entity/LivingEntity;
    //   3167	1	19	_livEnt106	Lnet/minecraft/world/entity/LivingEntity;
    //   130	3281	18	index0	I
    //   57	3388	17	playerVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
    //   0	3446	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3446	1	x	D
    //   0	3446	3	y	D
    //   0	3446	5	z	D
    //   0	3446	7	entity	Lnet/minecraft/world/entity/Entity;
    //   10	3436	8	name	Ljava/lang/String;
    //   13	3433	9	p_passive	Z
    //   16	3430	10	p_physical	Z
    //   19	3427	11	cost	D
    //   22	3424	13	p_skill1	D
    //   25	3421	15	p_selectNumber	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\KeyChangeTechniqueOnKeyPressedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */