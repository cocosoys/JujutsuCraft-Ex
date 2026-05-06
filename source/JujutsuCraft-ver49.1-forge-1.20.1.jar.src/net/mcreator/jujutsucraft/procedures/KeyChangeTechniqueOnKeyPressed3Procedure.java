package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class KeyChangeTechniqueOnKeyPressed3Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, double playerCT, double playerSelect) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: ldc ''
    //   8: astore #12
    //   10: iconst_0
    //   11: istore #13
    //   13: iconst_0
    //   14: istore #14
    //   16: dconst_0
    //   17: dstore #15
    //   19: dconst_0
    //   20: dstore #17
    //   22: dconst_0
    //   23: dstore #19
    //   25: dload #8
    //   27: dstore #17
    //   29: dload #10
    //   31: dstore #19
    //   33: dload #17
    //   35: ldc2_w 30.0
    //   38: dcmpg
    //   39: ifgt -> 1932
    //   42: ldc '-----'
    //   44: astore #12
    //   46: iconst_0
    //   47: istore #21
    //   49: iload #21
    //   51: bipush #25
    //   53: if_icmpge -> 1912
    //   56: iconst_0
    //   57: istore #13
    //   59: iconst_0
    //   60: istore #14
    //   62: dload #17
    //   64: ldc2_w 21.0
    //   67: dcmpl
    //   68: ifne -> 282
    //   71: dload #19
    //   73: ldc2_w 5.0
    //   76: dcmpl
    //   77: ifne -> 101
    //   80: iconst_1
    //   81: istore #14
    //   83: ldc 'jujutsu.technique.itadori1'
    //   85: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   88: invokevirtual getString : ()Ljava/lang/String;
    //   91: astore #12
    //   93: ldc2_w 50.0
    //   96: dstore #15
    //   98: goto -> 1755
    //   101: dload #19
    //   103: ldc2_w 6.0
    //   106: dcmpl
    //   107: ifne -> 131
    //   110: iconst_1
    //   111: istore #14
    //   113: ldc 'jujutsu.technique.attack9'
    //   115: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   118: invokevirtual getString : ()Ljava/lang/String;
    //   121: astore #12
    //   123: ldc2_w 100.0
    //   126: dstore #15
    //   128: goto -> 1755
    //   131: dload #19
    //   133: ldc2_w 8.0
    //   136: dcmpl
    //   137: ifne -> 158
    //   140: ldc 'jujutsu.technique.dismantle'
    //   142: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   145: invokevirtual getString : ()Ljava/lang/String;
    //   148: astore #12
    //   150: ldc2_w 200.0
    //   153: dstore #15
    //   155: goto -> 1755
    //   158: dload #19
    //   160: ldc2_w 13.0
    //   163: dcmpl
    //   164: ifne -> 185
    //   167: ldc 'advancements.skill_piercing_blood.title'
    //   169: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   172: invokevirtual getString : ()Ljava/lang/String;
    //   175: astore #12
    //   177: ldc2_w 200.0
    //   180: dstore #15
    //   182: goto -> 1755
    //   185: dload #19
    //   187: ldc2_w 14.0
    //   190: dcmpl
    //   191: ifne -> 194
    //   194: dload #19
    //   196: ldc2_w 18.0
    //   199: dcmpl
    //   200: ifne -> 224
    //   203: iconst_1
    //   204: istore #14
    //   206: ldc 'effect.jujutsucraft.deep_concentration'
    //   208: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   211: invokevirtual getString : ()Ljava/lang/String;
    //   214: astore #12
    //   216: ldc2_w 1000.0
    //   219: dstore #15
    //   221: goto -> 1755
    //   224: dload #19
    //   226: ldc2_w 19.0
    //   229: dcmpl
    //   230: ifne -> 255
    //   233: iconst_1
    //   234: istore #13
    //   236: iconst_1
    //   237: istore #14
    //   239: ldc 'effect.sukuna_effect'
    //   241: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   244: invokevirtual getString : ()Ljava/lang/String;
    //   247: astore #12
    //   249: dconst_0
    //   250: dstore #15
    //   252: goto -> 1755
    //   255: dload #19
    //   257: ldc2_w 20.0
    //   260: dcmpl
    //   261: ifne -> 1755
    //   264: ldc 'effect.domain_expansion'
    //   266: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   269: invokevirtual getString : ()Ljava/lang/String;
    //   272: astore #12
    //   274: ldc2_w 1250.0
    //   277: dstore #15
    //   279: goto -> 1755
    //   282: dload #17
    //   284: ldc2_w 22.0
    //   287: dcmpl
    //   288: ifne -> 426
    //   291: dload #19
    //   293: ldc2_w 5.0
    //   296: dcmpl
    //   297: ifne -> 318
    //   300: ldc 'jujutsu.technique.jinichi5'
    //   302: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   305: invokevirtual getString : ()Ljava/lang/String;
    //   308: astore #12
    //   310: ldc2_w 100.0
    //   313: dstore #15
    //   315: goto -> 1755
    //   318: dload #19
    //   320: ldc2_w 7.0
    //   323: dcmpl
    //   324: ifne -> 345
    //   327: ldc 'jujutsu.technique.jinichi7'
    //   329: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   332: invokevirtual getString : ()Ljava/lang/String;
    //   335: astore #12
    //   337: ldc2_w 500.0
    //   340: dstore #15
    //   342: goto -> 1755
    //   345: dload #19
    //   347: ldc2_w 8.0
    //   350: dcmpl
    //   351: ifne -> 372
    //   354: ldc 'jujutsu.technique.jinichi8'
    //   356: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   359: invokevirtual getString : ()Ljava/lang/String;
    //   362: astore #12
    //   364: ldc2_w 200.0
    //   367: dstore #15
    //   369: goto -> 1755
    //   372: dload #19
    //   374: ldc2_w 10.0
    //   377: dcmpl
    //   378: ifne -> 399
    //   381: ldc 'jujutsu.technique.jinichi10'
    //   383: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   386: invokevirtual getString : ()Ljava/lang/String;
    //   389: astore #12
    //   391: ldc2_w 800.0
    //   394: dstore #15
    //   396: goto -> 1755
    //   399: dload #19
    //   401: ldc2_w 20.0
    //   404: dcmpl
    //   405: ifne -> 1755
    //   408: ldc 'effect.domain_expansion'
    //   410: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   413: invokevirtual getString : ()Ljava/lang/String;
    //   416: astore #12
    //   418: ldc2_w 1000.0
    //   421: dstore #15
    //   423: goto -> 1755
    //   426: dload #17
    //   428: ldc2_w 23.0
    //   431: dcmpl
    //   432: ifne -> 600
    //   435: dload #19
    //   437: ldc2_w 4.0
    //   440: dcmpl
    //   441: ifne -> 465
    //   444: iconst_1
    //   445: istore #14
    //   447: ldc 'jujutsu.technique.attack4'
    //   449: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   452: invokevirtual getString : ()Ljava/lang/String;
    //   455: astore #12
    //   457: ldc2_w 50.0
    //   460: dstore #15
    //   462: goto -> 1755
    //   465: dload #19
    //   467: ldc2_w 5.0
    //   470: dcmpl
    //   471: ifne -> 492
    //   474: ldc 'jujutsu.technique.cockroach1'
    //   476: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   479: invokevirtual getString : ()Ljava/lang/String;
    //   482: astore #12
    //   484: ldc2_w 100.0
    //   487: dstore #15
    //   489: goto -> 1755
    //   492: dload #19
    //   494: ldc2_w 6.0
    //   497: dcmpl
    //   498: ifne -> 519
    //   501: ldc 'jujutsu.technique.cockroach2'
    //   503: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   506: invokevirtual getString : ()Ljava/lang/String;
    //   509: astore #12
    //   511: ldc2_w 150.0
    //   514: dstore #15
    //   516: goto -> 1755
    //   519: dload #19
    //   521: ldc2_w 7.0
    //   524: dcmpl
    //   525: ifne -> 546
    //   528: ldc 'jujutsu.technique.cockroach3'
    //   530: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   533: invokevirtual getString : ()Ljava/lang/String;
    //   536: astore #12
    //   538: ldc2_w 250.0
    //   541: dstore #15
    //   543: goto -> 1755
    //   546: dload #19
    //   548: ldc2_w 8.0
    //   551: dcmpl
    //   552: ifne -> 573
    //   555: ldc 'entity.jujutsucraft.earthen_insect_trance'
    //   557: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   560: invokevirtual getString : ()Ljava/lang/String;
    //   563: astore #12
    //   565: ldc2_w 100.0
    //   568: dstore #15
    //   570: goto -> 1755
    //   573: dload #19
    //   575: ldc2_w 20.0
    //   578: dcmpl
    //   579: ifne -> 1755
    //   582: ldc 'effect.domain_expansion'
    //   584: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   587: invokevirtual getString : ()Ljava/lang/String;
    //   590: astore #12
    //   592: ldc2_w 1250.0
    //   595: dstore #15
    //   597: goto -> 1755
    //   600: dload #17
    //   602: ldc2_w 24.0
    //   605: dcmpl
    //   606: ifne -> 761
    //   609: dload #19
    //   611: ldc2_w 5.0
    //   614: dcmpl
    //   615: ifne -> 636
    //   618: ldc 'jujutsu.technique.uraume_5'
    //   620: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   623: invokevirtual getString : ()Ljava/lang/String;
    //   626: astore #12
    //   628: ldc2_w 50.0
    //   631: dstore #15
    //   633: goto -> 1755
    //   636: dload #19
    //   638: ldc2_w 6.0
    //   641: dcmpl
    //   642: ifne -> 663
    //   645: ldc 'jujutsu.technique.uraume_6'
    //   647: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   650: invokevirtual getString : ()Ljava/lang/String;
    //   653: astore #12
    //   655: ldc2_w 120.0
    //   658: dstore #15
    //   660: goto -> 1755
    //   663: dload #19
    //   665: ldc2_w 8.0
    //   668: dcmpl
    //   669: ifne -> 690
    //   672: ldc 'jujutsu.technique.uraume_8'
    //   674: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   677: invokevirtual getString : ()Ljava/lang/String;
    //   680: astore #12
    //   682: ldc2_w 250.0
    //   685: dstore #15
    //   687: goto -> 1755
    //   690: dload #19
    //   692: ldc2_w 9.0
    //   695: dcmpl
    //   696: ifne -> 717
    //   699: ldc 'jujutsu.technique.uraume_9'
    //   701: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   704: invokevirtual getString : ()Ljava/lang/String;
    //   707: astore #12
    //   709: ldc2_w 300.0
    //   712: dstore #15
    //   714: goto -> 1755
    //   717: dload #19
    //   719: ldc2_w 10.0
    //   722: dcmpl
    //   723: ifne -> 734
    //   726: ldc2_w 800.0
    //   729: dstore #15
    //   731: goto -> 1755
    //   734: dload #19
    //   736: ldc2_w 20.0
    //   739: dcmpl
    //   740: ifne -> 1755
    //   743: ldc 'effect.domain_expansion'
    //   745: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   748: invokevirtual getString : ()Ljava/lang/String;
    //   751: astore #12
    //   753: ldc2_w 1250.0
    //   756: dstore #15
    //   758: goto -> 1755
    //   761: dload #17
    //   763: ldc2_w 25.0
    //   766: dcmpl
    //   767: ifne -> 851
    //   770: dload #19
    //   772: ldc2_w 5.0
    //   775: dcmpl
    //   776: ifne -> 797
    //   779: ldc 'entity.jujutsucraft.gravestone_3'
    //   781: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   784: invokevirtual getString : ()Ljava/lang/String;
    //   787: astore #12
    //   789: ldc2_w 100.0
    //   792: dstore #15
    //   794: goto -> 1755
    //   797: dload #19
    //   799: ldc2_w 6.0
    //   802: dcmpl
    //   803: ifne -> 824
    //   806: ldc 'jujutsu.technique.breath'
    //   808: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   811: invokevirtual getString : ()Ljava/lang/String;
    //   814: astore #12
    //   816: ldc2_w 100.0
    //   819: dstore #15
    //   821: goto -> 1755
    //   824: dload #19
    //   826: ldc2_w 20.0
    //   829: dcmpl
    //   830: ifne -> 1755
    //   833: ldc 'effect.domain_expansion'
    //   835: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   838: invokevirtual getString : ()Ljava/lang/String;
    //   841: astore #12
    //   843: ldc2_w 1250.0
    //   846: dstore #15
    //   848: goto -> 1755
    //   851: dload #17
    //   853: ldc2_w 26.0
    //   856: dcmpl
    //   857: ifne -> 1108
    //   860: aload #7
    //   862: instanceof net/minecraft/world/entity/LivingEntity
    //   865: ifeq -> 883
    //   868: aload #7
    //   870: checkcast net/minecraft/world/entity/LivingEntity
    //   873: astore #22
    //   875: aload #22
    //   877: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   880: goto -> 886
    //   883: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   886: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   889: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SWORD_OGI : Lnet/minecraftforge/registries/RegistryObject;
    //   892: invokevirtual get : ()Ljava/lang/Object;
    //   895: if_acmpne -> 922
    //   898: dload #19
    //   900: ldc2_w 5.0
    //   903: dcmpl
    //   904: ifne -> 922
    //   907: ldc 'item.jujutsucraft.blazing_courage'
    //   909: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   912: invokevirtual getString : ()Ljava/lang/String;
    //   915: astore #12
    //   917: ldc2_w 100.0
    //   920: dstore #15
    //   922: dload #19
    //   924: ldc2_w 11.0
    //   927: dcmpl
    //   928: ifne -> 949
    //   931: ldc 'jujutsu.technique.ogi1'
    //   933: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   936: invokevirtual getString : ()Ljava/lang/String;
    //   939: astore #12
    //   941: ldc2_w 100.0
    //   944: dstore #15
    //   946: goto -> 1081
    //   949: dload #19
    //   951: ldc2_w 12.0
    //   954: dcmpl
    //   955: ifne -> 976
    //   958: ldc 'jujutsu.technique.ogi2'
    //   960: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   963: invokevirtual getString : ()Ljava/lang/String;
    //   966: astore #12
    //   968: ldc2_w 50.0
    //   971: dstore #15
    //   973: goto -> 1081
    //   976: dload #19
    //   978: ldc2_w 13.0
    //   981: dcmpl
    //   982: ifne -> 1003
    //   985: ldc 'jujutsu.technique.ogi3'
    //   987: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   990: invokevirtual getString : ()Ljava/lang/String;
    //   993: astore #12
    //   995: ldc2_w 125.0
    //   998: dstore #15
    //   1000: goto -> 1081
    //   1003: dload #19
    //   1005: ldc2_w 14.0
    //   1008: dcmpl
    //   1009: ifne -> 1030
    //   1012: ldc 'jujutsu.technique.ogi4'
    //   1014: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1017: invokevirtual getString : ()Ljava/lang/String;
    //   1020: astore #12
    //   1022: ldc2_w 150.0
    //   1025: dstore #15
    //   1027: goto -> 1081
    //   1030: dload #19
    //   1032: ldc2_w 15.0
    //   1035: dcmpl
    //   1036: ifne -> 1057
    //   1039: ldc 'jujutsu.technique.ogi5'
    //   1041: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1044: invokevirtual getString : ()Ljava/lang/String;
    //   1047: astore #12
    //   1049: ldc2_w 200.0
    //   1052: dstore #15
    //   1054: goto -> 1081
    //   1057: dload #19
    //   1059: ldc2_w 19.0
    //   1062: dcmpl
    //   1063: ifne -> 1081
    //   1066: ldc 'jujutsu.technique.ogi9'
    //   1068: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1071: invokevirtual getString : ()Ljava/lang/String;
    //   1074: astore #12
    //   1076: ldc2_w 800.0
    //   1079: dstore #15
    //   1081: dload #19
    //   1083: ldc2_w 20.0
    //   1086: dcmpl
    //   1087: ifne -> 1755
    //   1090: ldc 'effect.domain_expansion'
    //   1092: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1095: invokevirtual getString : ()Ljava/lang/String;
    //   1098: astore #12
    //   1100: ldc2_w 1250.0
    //   1103: dstore #15
    //   1105: goto -> 1755
    //   1108: dload #17
    //   1110: ldc2_w 27.0
    //   1113: dcmpl
    //   1114: ifne -> 1353
    //   1117: dload #19
    //   1119: ldc2_w 5.0
    //   1122: dcmpl
    //   1123: ifne -> 1145
    //   1126: iconst_1
    //   1127: istore #14
    //   1129: ldc 'item.jujutsucraft.gavel'
    //   1131: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1134: invokevirtual getString : ()Ljava/lang/String;
    //   1137: astore #12
    //   1139: dconst_0
    //   1140: dstore #15
    //   1142: goto -> 1755
    //   1145: dload #19
    //   1147: ldc2_w 6.0
    //   1150: dcmpl
    //   1151: ifne -> 1175
    //   1154: iconst_1
    //   1155: istore #14
    //   1157: ldc 'jujutsu.technique.attack4'
    //   1159: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1162: invokevirtual getString : ()Ljava/lang/String;
    //   1165: astore #12
    //   1167: ldc2_w 50.0
    //   1170: dstore #15
    //   1172: goto -> 1755
    //   1175: dload #19
    //   1177: ldc2_w 7.0
    //   1180: dcmpl
    //   1181: ifne -> 1205
    //   1184: iconst_1
    //   1185: istore #14
    //   1187: ldc 'jujutsu.technique.higuruma1'
    //   1189: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1192: invokevirtual getString : ()Ljava/lang/String;
    //   1195: astore #12
    //   1197: ldc2_w 50.0
    //   1200: dstore #15
    //   1202: goto -> 1755
    //   1205: dload #19
    //   1207: ldc2_w 8.0
    //   1210: dcmpl
    //   1211: ifne -> 1235
    //   1214: iconst_1
    //   1215: istore #14
    //   1217: ldc 'jujutsu.technique.higuruma2'
    //   1219: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1222: invokevirtual getString : ()Ljava/lang/String;
    //   1225: astore #12
    //   1227: ldc2_w 100.0
    //   1230: dstore #15
    //   1232: goto -> 1755
    //   1235: dload #19
    //   1237: ldc2_w 10.0
    //   1240: dcmpl
    //   1241: ifne -> 1265
    //   1244: iconst_1
    //   1245: istore #14
    //   1247: ldc 'jujutsu.technique.attack8'
    //   1249: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1252: invokevirtual getString : ()Ljava/lang/String;
    //   1255: astore #12
    //   1257: ldc2_w 50.0
    //   1260: dstore #15
    //   1262: goto -> 1755
    //   1265: dload #19
    //   1267: ldc2_w 11.0
    //   1270: dcmpl
    //   1271: ifne -> 1295
    //   1274: iconst_1
    //   1275: istore #14
    //   1277: ldc 'jujutsu.technique.higuruma3'
    //   1279: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1282: invokevirtual getString : ()Ljava/lang/String;
    //   1285: astore #12
    //   1287: ldc2_w 200.0
    //   1290: dstore #15
    //   1292: goto -> 1755
    //   1295: dload #19
    //   1297: ldc2_w 19.0
    //   1300: dcmpl
    //   1301: ifne -> 1326
    //   1304: iconst_1
    //   1305: istore #14
    //   1307: iconst_1
    //   1308: istore #13
    //   1310: ldc 'advancements.battle_hiromi_higuruma.title'
    //   1312: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1315: invokevirtual getString : ()Ljava/lang/String;
    //   1318: astore #12
    //   1320: dconst_0
    //   1321: dstore #15
    //   1323: goto -> 1755
    //   1326: dload #19
    //   1328: ldc2_w 20.0
    //   1331: dcmpl
    //   1332: ifne -> 1755
    //   1335: ldc 'jujutsu.technique.higuruma20'
    //   1337: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1340: invokevirtual getString : ()Ljava/lang/String;
    //   1343: astore #12
    //   1345: ldc2_w 1000.0
    //   1348: dstore #15
    //   1350: goto -> 1755
    //   1353: dload #17
    //   1355: ldc2_w 28.0
    //   1358: dcmpl
    //   1359: ifne -> 1416
    //   1362: dload #19
    //   1364: ldc2_w 15.0
    //   1367: dcmpl
    //   1368: ifne -> 1389
    //   1371: ldc 'entity.jujutsucraft.entity_jacobs_ladder_circle'
    //   1373: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1376: invokevirtual getString : ()Ljava/lang/String;
    //   1379: astore #12
    //   1381: ldc2_w 700.0
    //   1384: dstore #15
    //   1386: goto -> 1755
    //   1389: dload #19
    //   1391: ldc2_w 20.0
    //   1394: dcmpl
    //   1395: ifne -> 1755
    //   1398: ldc 'effect.domain_expansion'
    //   1400: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1403: invokevirtual getString : ()Ljava/lang/String;
    //   1406: astore #12
    //   1408: ldc2_w 1000.0
    //   1411: dstore #15
    //   1413: goto -> 1755
    //   1416: dload #17
    //   1418: ldc2_w 29.0
    //   1421: dcmpl
    //   1422: ifne -> 1662
    //   1425: dload #19
    //   1427: ldc2_w 4.0
    //   1430: dcmpl
    //   1431: ifne -> 1455
    //   1434: iconst_1
    //   1435: istore #14
    //   1437: ldc 'jujutsu.technique.flying_kick'
    //   1439: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1442: invokevirtual getString : ()Ljava/lang/String;
    //   1445: astore #12
    //   1447: ldc2_w 100.0
    //   1450: dstore #15
    //   1452: goto -> 1755
    //   1455: dload #19
    //   1457: ldc2_w 5.0
    //   1460: dcmpl
    //   1461: ifne -> 1534
    //   1464: iconst_1
    //   1465: istore #13
    //   1467: ldc 'jujutsu.technique.hakari5'
    //   1469: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1472: invokevirtual getString : ()Ljava/lang/String;
    //   1475: astore #12
    //   1477: aload #7
    //   1479: instanceof net/minecraft/world/entity/LivingEntity
    //   1482: ifeq -> 1526
    //   1485: aload #7
    //   1487: checkcast net/minecraft/world/entity/LivingEntity
    //   1490: astore #22
    //   1492: aload #22
    //   1494: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   1497: invokevirtual get : ()Ljava/lang/Object;
    //   1500: checkcast net/minecraft/world/effect/MobEffect
    //   1503: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1506: ifeq -> 1526
    //   1509: aload #7
    //   1511: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1514: ldc 'Failed'
    //   1516: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1519: ifne -> 1526
    //   1522: iconst_0
    //   1523: goto -> 1528
    //   1526: bipush #50
    //   1528: i2d
    //   1529: dstore #15
    //   1531: goto -> 1755
    //   1534: dload #19
    //   1536: ldc2_w 6.0
    //   1539: dcmpl
    //   1540: ifne -> 1610
    //   1543: ldc 'jujutsu.technique.hakari6'
    //   1545: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1548: invokevirtual getString : ()Ljava/lang/String;
    //   1551: astore #12
    //   1553: aload #7
    //   1555: instanceof net/minecraft/world/entity/LivingEntity
    //   1558: ifeq -> 1602
    //   1561: aload #7
    //   1563: checkcast net/minecraft/world/entity/LivingEntity
    //   1566: astore #22
    //   1568: aload #22
    //   1570: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   1573: invokevirtual get : ()Ljava/lang/Object;
    //   1576: checkcast net/minecraft/world/effect/MobEffect
    //   1579: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1582: ifeq -> 1602
    //   1585: aload #7
    //   1587: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1590: ldc 'Failed'
    //   1592: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1595: ifne -> 1602
    //   1598: iconst_0
    //   1599: goto -> 1604
    //   1602: bipush #50
    //   1604: i2d
    //   1605: dstore #15
    //   1607: goto -> 1755
    //   1610: dload #19
    //   1612: ldc2_w 7.0
    //   1615: dcmpl
    //   1616: ifne -> 1635
    //   1619: ldc 'jujutsu.technique.hakari7'
    //   1621: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1624: invokevirtual getString : ()Ljava/lang/String;
    //   1627: astore #12
    //   1629: dconst_0
    //   1630: dstore #15
    //   1632: goto -> 1755
    //   1635: dload #19
    //   1637: ldc2_w 20.0
    //   1640: dcmpl
    //   1641: ifne -> 1755
    //   1644: ldc 'jujutsu.technique.hakari20'
    //   1646: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1649: invokevirtual getString : ()Ljava/lang/String;
    //   1652: astore #12
    //   1654: ldc2_w 1000.0
    //   1657: dstore #15
    //   1659: goto -> 1755
    //   1662: dload #17
    //   1664: ldc2_w 30.0
    //   1667: dcmpl
    //   1668: ifne -> 1755
    //   1671: dload #19
    //   1673: ldc2_w 5.0
    //   1676: dcmpl
    //   1677: ifne -> 1701
    //   1680: iconst_1
    //   1681: istore #13
    //   1683: ldc 'effect.jujutsucraft.prayer_song'
    //   1685: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1688: invokevirtual getString : ()Ljava/lang/String;
    //   1691: astore #12
    //   1693: ldc2_w 400.0
    //   1696: dstore #15
    //   1698: goto -> 1755
    //   1701: dload #19
    //   1703: ldc2_w 6.0
    //   1706: dcmpl
    //   1707: ifne -> 1731
    //   1710: iconst_1
    //   1711: istore #14
    //   1713: ldc 'jujutsu.technique.attack9'
    //   1715: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1718: invokevirtual getString : ()Ljava/lang/String;
    //   1721: astore #12
    //   1723: ldc2_w 100.0
    //   1726: dstore #15
    //   1728: goto -> 1755
    //   1731: dload #19
    //   1733: ldc2_w 20.0
    //   1736: dcmpl
    //   1737: ifne -> 1755
    //   1740: ldc 'effect.domain_expansion'
    //   1742: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1745: invokevirtual getString : ()Ljava/lang/String;
    //   1748: astore #12
    //   1750: ldc2_w 1000.0
    //   1753: dstore #15
    //   1755: dload #19
    //   1757: dconst_0
    //   1758: dcmpl
    //   1759: iflt -> 1800
    //   1762: dload #19
    //   1764: ldc2_w 2.0
    //   1767: dcmpg
    //   1768: ifgt -> 1800
    //   1771: dload #19
    //   1773: dconst_1
    //   1774: dadd
    //   1775: invokestatic round : (D)J
    //   1778: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   1783: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1786: invokevirtual getString : ()Ljava/lang/String;
    //   1789: astore #12
    //   1791: iconst_1
    //   1792: istore #14
    //   1794: dconst_0
    //   1795: dstore #15
    //   1797: goto -> 1829
    //   1800: dload #19
    //   1802: ldc2_w 21.0
    //   1805: dcmpl
    //   1806: ifne -> 1829
    //   1809: ldc_w 'jujutsu.technique.cancel_domain'
    //   1812: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1815: invokevirtual getString : ()Ljava/lang/String;
    //   1818: astore #12
    //   1820: iconst_1
    //   1821: istore #14
    //   1823: iconst_1
    //   1824: istore #13
    //   1826: dconst_0
    //   1827: dstore #15
    //   1829: aload #12
    //   1831: ldc '-----'
    //   1833: invokevirtual equals : (Ljava/lang/Object;)Z
    //   1836: ifne -> 1860
    //   1839: aload_0
    //   1840: dload_1
    //   1841: dload_3
    //   1842: dload #5
    //   1844: aload #7
    //   1846: dload #17
    //   1848: dload #19
    //   1850: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;DD)Z
    //   1853: ifeq -> 1912
    //   1856: ldc '-----'
    //   1858: astore #12
    //   1860: dload #19
    //   1862: aload #7
    //   1864: invokevirtual m_6144_ : ()Z
    //   1867: ifeq -> 1874
    //   1870: iconst_m1
    //   1871: goto -> 1875
    //   1874: iconst_1
    //   1875: i2d
    //   1876: dadd
    //   1877: dstore #19
    //   1879: dload #19
    //   1881: dconst_0
    //   1882: dcmpg
    //   1883: ifge -> 1894
    //   1886: ldc2_w 21.0
    //   1889: dstore #19
    //   1891: goto -> 1906
    //   1894: dload #19
    //   1896: ldc2_w 21.0
    //   1899: dcmpl
    //   1900: ifle -> 1906
    //   1903: dconst_0
    //   1904: dstore #19
    //   1906: iinc #21, 1
    //   1909: goto -> 49
    //   1912: aload #7
    //   1914: iload #13
    //   1916: iload #14
    //   1918: dload #15
    //   1920: dload #17
    //   1922: dload #19
    //   1924: aload #12
    //   1926: invokestatic execute : (Lnet/minecraft/world/entity/Entity;ZZDDDLjava/lang/String;)V
    //   1929: goto -> 1946
    //   1932: aload_0
    //   1933: dload_1
    //   1934: dload_3
    //   1935: dload #5
    //   1937: aload #7
    //   1939: dload #17
    //   1941: dload #19
    //   1943: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;DD)V
    //   1946: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 5
    //   #16	-> 6
    //   #17	-> 10
    //   #18	-> 13
    //   #19	-> 16
    //   #20	-> 19
    //   #21	-> 22
    //   #22	-> 25
    //   #23	-> 29
    //   #24	-> 33
    //   #25	-> 42
    //   #26	-> 46
    //   #27	-> 56
    //   #28	-> 59
    //   #29	-> 62
    //   #30	-> 71
    //   #31	-> 80
    //   #32	-> 83
    //   #33	-> 93
    //   #34	-> 101
    //   #35	-> 110
    //   #36	-> 113
    //   #37	-> 123
    //   #38	-> 131
    //   #39	-> 140
    //   #40	-> 150
    //   #41	-> 158
    //   #42	-> 167
    //   #43	-> 177
    //   #44	-> 185
    //   #47	-> 194
    //   #48	-> 203
    //   #49	-> 206
    //   #50	-> 216
    //   #51	-> 224
    //   #52	-> 233
    //   #53	-> 236
    //   #54	-> 239
    //   #55	-> 249
    //   #56	-> 255
    //   #57	-> 264
    //   #58	-> 274
    //   #60	-> 282
    //   #61	-> 291
    //   #62	-> 300
    //   #63	-> 310
    //   #64	-> 318
    //   #65	-> 327
    //   #66	-> 337
    //   #67	-> 345
    //   #68	-> 354
    //   #69	-> 364
    //   #70	-> 372
    //   #71	-> 381
    //   #72	-> 391
    //   #73	-> 399
    //   #74	-> 408
    //   #75	-> 418
    //   #77	-> 426
    //   #78	-> 435
    //   #79	-> 444
    //   #80	-> 447
    //   #81	-> 457
    //   #82	-> 465
    //   #83	-> 474
    //   #84	-> 484
    //   #85	-> 492
    //   #86	-> 501
    //   #87	-> 511
    //   #88	-> 519
    //   #89	-> 528
    //   #90	-> 538
    //   #91	-> 546
    //   #92	-> 555
    //   #93	-> 565
    //   #94	-> 573
    //   #95	-> 582
    //   #96	-> 592
    //   #98	-> 600
    //   #99	-> 609
    //   #100	-> 618
    //   #101	-> 628
    //   #102	-> 636
    //   #103	-> 645
    //   #104	-> 655
    //   #105	-> 663
    //   #106	-> 672
    //   #107	-> 682
    //   #108	-> 690
    //   #109	-> 699
    //   #110	-> 709
    //   #111	-> 717
    //   #112	-> 726
    //   #113	-> 734
    //   #114	-> 743
    //   #115	-> 753
    //   #117	-> 761
    //   #118	-> 770
    //   #119	-> 779
    //   #120	-> 789
    //   #121	-> 797
    //   #122	-> 806
    //   #123	-> 816
    //   #124	-> 824
    //   #125	-> 833
    //   #126	-> 843
    //   #128	-> 851
    //   #129	-> 860
    //   #130	-> 898
    //   #131	-> 907
    //   #132	-> 917
    //   #135	-> 922
    //   #136	-> 931
    //   #137	-> 941
    //   #138	-> 949
    //   #139	-> 958
    //   #140	-> 968
    //   #141	-> 976
    //   #142	-> 985
    //   #143	-> 995
    //   #144	-> 1003
    //   #145	-> 1012
    //   #146	-> 1022
    //   #147	-> 1030
    //   #148	-> 1039
    //   #149	-> 1049
    //   #150	-> 1057
    //   #151	-> 1066
    //   #152	-> 1076
    //   #154	-> 1081
    //   #155	-> 1090
    //   #156	-> 1100
    //   #158	-> 1108
    //   #159	-> 1117
    //   #160	-> 1126
    //   #161	-> 1129
    //   #162	-> 1139
    //   #163	-> 1145
    //   #164	-> 1154
    //   #165	-> 1157
    //   #166	-> 1167
    //   #167	-> 1175
    //   #168	-> 1184
    //   #169	-> 1187
    //   #170	-> 1197
    //   #171	-> 1205
    //   #172	-> 1214
    //   #173	-> 1217
    //   #174	-> 1227
    //   #175	-> 1235
    //   #176	-> 1244
    //   #177	-> 1247
    //   #178	-> 1257
    //   #179	-> 1265
    //   #180	-> 1274
    //   #181	-> 1277
    //   #182	-> 1287
    //   #183	-> 1295
    //   #184	-> 1304
    //   #185	-> 1307
    //   #186	-> 1310
    //   #187	-> 1320
    //   #188	-> 1326
    //   #189	-> 1335
    //   #190	-> 1345
    //   #192	-> 1353
    //   #193	-> 1362
    //   #194	-> 1371
    //   #195	-> 1381
    //   #196	-> 1389
    //   #197	-> 1398
    //   #198	-> 1408
    //   #200	-> 1416
    //   #201	-> 1425
    //   #202	-> 1434
    //   #203	-> 1437
    //   #204	-> 1447
    //   #205	-> 1455
    //   #206	-> 1464
    //   #207	-> 1467
    //   #208	-> 1477
    //   #209	-> 1534
    //   #210	-> 1543
    //   #211	-> 1553
    //   #212	-> 1610
    //   #213	-> 1619
    //   #214	-> 1629
    //   #215	-> 1635
    //   #216	-> 1644
    //   #217	-> 1654
    //   #219	-> 1662
    //   #220	-> 1671
    //   #221	-> 1680
    //   #222	-> 1683
    //   #223	-> 1693
    //   #224	-> 1701
    //   #225	-> 1710
    //   #226	-> 1713
    //   #227	-> 1723
    //   #228	-> 1731
    //   #229	-> 1740
    //   #230	-> 1750
    //   #233	-> 1755
    //   #234	-> 1771
    //   #235	-> 1791
    //   #236	-> 1794
    //   #237	-> 1800
    //   #238	-> 1809
    //   #239	-> 1820
    //   #240	-> 1823
    //   #241	-> 1826
    //   #243	-> 1829
    //   #244	-> 1839
    //   #245	-> 1856
    //   #250	-> 1860
    //   #251	-> 1879
    //   #252	-> 1886
    //   #253	-> 1894
    //   #254	-> 1903
    //   #26	-> 1906
    //   #257	-> 1912
    //   #259	-> 1932
    //   #261	-> 1946
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   875	8	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1492	34	22	_livEnt49	Lnet/minecraft/world/entity/LivingEntity;
    //   1568	34	22	_livEnt52	Lnet/minecraft/world/entity/LivingEntity;
    //   49	1863	21	index0	I
    //   0	1947	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1947	1	x	D
    //   0	1947	3	y	D
    //   0	1947	5	z	D
    //   0	1947	7	entity	Lnet/minecraft/world/entity/Entity;
    //   0	1947	8	playerCT	D
    //   0	1947	10	playerSelect	D
    //   10	1937	12	name	Ljava/lang/String;
    //   13	1934	13	p_passive	Z
    //   16	1931	14	p_physical	Z
    //   19	1928	15	cost	D
    //   22	1925	17	p_skill1	D
    //   25	1922	19	p_selectNumber	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\KeyChangeTechniqueOnKeyPressed3Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */