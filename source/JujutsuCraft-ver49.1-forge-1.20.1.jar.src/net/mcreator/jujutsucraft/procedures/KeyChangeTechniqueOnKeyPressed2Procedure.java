package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class KeyChangeTechniqueOnKeyPressed2Procedure {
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
    //   20: dconst_0
    //   21: dstore #16
    //   23: dconst_0
    //   24: dstore #18
    //   26: dconst_0
    //   27: dstore #20
    //   29: dconst_0
    //   30: dstore #22
    //   32: dconst_0
    //   33: dstore #24
    //   35: dload #8
    //   37: dstore #22
    //   39: dload #10
    //   41: dstore #24
    //   43: dload #22
    //   45: ldc2_w 20.0
    //   48: dcmpg
    //   49: ifgt -> 2662
    //   52: ldc '-----'
    //   54: astore #12
    //   56: iconst_0
    //   57: istore #26
    //   59: iload #26
    //   61: bipush #52
    //   63: if_icmpge -> 2642
    //   66: iconst_0
    //   67: istore #14
    //   69: iconst_0
    //   70: istore #15
    //   72: dload #22
    //   74: ldc2_w 11.0
    //   77: dcmpl
    //   78: ifne -> 225
    //   81: dload #24
    //   83: ldc2_w 5.0
    //   86: dcmpl
    //   87: ifne -> 111
    //   90: iconst_1
    //   91: istore #15
    //   93: ldc2_w 50.0
    //   96: dstore #16
    //   98: ldc 'jujutsu.technique.attack4'
    //   100: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   103: invokevirtual getString : ()Ljava/lang/String;
    //   106: astore #12
    //   108: goto -> 2485
    //   111: dload #24
    //   113: ldc2_w 6.0
    //   116: dcmpl
    //   117: ifne -> 141
    //   120: iconst_1
    //   121: istore #15
    //   123: ldc 'jujutsu.technique.attack9'
    //   125: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   128: invokevirtual getString : ()Ljava/lang/String;
    //   131: astore #12
    //   133: ldc2_w 100.0
    //   136: dstore #16
    //   138: goto -> 2485
    //   141: dload #24
    //   143: ldc2_w 7.0
    //   146: dcmpl
    //   147: ifne -> 171
    //   150: iconst_1
    //   151: istore #15
    //   153: ldc 'jujutsu.technique.attack8'
    //   155: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   158: invokevirtual getString : ()Ljava/lang/String;
    //   161: astore #12
    //   163: ldc2_w 200.0
    //   166: dstore #16
    //   168: goto -> 2485
    //   171: dload #24
    //   173: ldc2_w 15.0
    //   176: dcmpl
    //   177: ifne -> 198
    //   180: ldc 'jujutsu.technique.bird_strike'
    //   182: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   185: invokevirtual getString : ()Ljava/lang/String;
    //   188: astore #12
    //   190: ldc2_w 200.0
    //   193: dstore #16
    //   195: goto -> 2485
    //   198: dload #24
    //   200: ldc2_w 20.0
    //   203: dcmpl
    //   204: ifne -> 2485
    //   207: ldc 'effect.domain_expansion'
    //   209: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   212: invokevirtual getString : ()Ljava/lang/String;
    //   215: astore #12
    //   217: ldc2_w 1250.0
    //   220: dstore #16
    //   222: goto -> 2485
    //   225: dload #22
    //   227: ldc2_w 12.0
    //   230: dcmpl
    //   231: ifne -> 325
    //   234: dload #24
    //   236: ldc2_w 5.0
    //   239: dcmpl
    //   240: ifne -> 266
    //   243: ldc 'jujutsu.technique.granite_blast'
    //   245: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   248: invokevirtual getString : ()Ljava/lang/String;
    //   251: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   256: astore #12
    //   258: ldc2_w 200.0
    //   261: dstore #16
    //   263: goto -> 2485
    //   266: dload #24
    //   268: ldc2_w 6.0
    //   271: dcmpl
    //   272: ifne -> 298
    //   275: ldc 'jujutsu.technique.granite_blast'
    //   277: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   280: invokevirtual getString : ()Ljava/lang/String;
    //   283: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   288: astore #12
    //   290: ldc2_w 300.0
    //   293: dstore #16
    //   295: goto -> 2485
    //   298: dload #24
    //   300: ldc2_w 20.0
    //   303: dcmpl
    //   304: ifne -> 2485
    //   307: ldc 'jujutsu.technique.ishigori_domain'
    //   309: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   312: invokevirtual getString : ()Ljava/lang/String;
    //   315: astore #12
    //   317: ldc2_w 1000.0
    //   320: dstore #16
    //   322: goto -> 2485
    //   325: dload #22
    //   327: ldc2_w 13.0
    //   330: dcmpl
    //   331: ifne -> 478
    //   334: dload #24
    //   336: ldc2_w 5.0
    //   339: dcmpl
    //   340: ifne -> 364
    //   343: iconst_1
    //   344: istore #14
    //   346: ldc 'jujutsu.technique.nanami1'
    //   348: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   351: invokevirtual getString : ()Ljava/lang/String;
    //   354: astore #12
    //   356: ldc2_w 25.0
    //   359: dstore #16
    //   361: goto -> 2485
    //   364: dload #24
    //   366: ldc2_w 6.0
    //   369: dcmpl
    //   370: ifne -> 394
    //   373: iconst_1
    //   374: istore #15
    //   376: ldc2_w 50.0
    //   379: dstore #16
    //   381: ldc 'jujutsu.technique.attack4'
    //   383: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   386: invokevirtual getString : ()Ljava/lang/String;
    //   389: astore #12
    //   391: goto -> 2485
    //   394: dload #24
    //   396: ldc2_w 7.0
    //   399: dcmpl
    //   400: ifne -> 424
    //   403: iconst_1
    //   404: istore #15
    //   406: ldc 'jujutsu.technique.attack9'
    //   408: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   411: invokevirtual getString : ()Ljava/lang/String;
    //   414: astore #12
    //   416: ldc2_w 100.0
    //   419: dstore #16
    //   421: goto -> 2485
    //   424: dload #24
    //   426: ldc2_w 10.0
    //   429: dcmpl
    //   430: ifne -> 451
    //   433: ldc 'jujutsu.technique.nanami2'
    //   435: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   438: invokevirtual getString : ()Ljava/lang/String;
    //   441: astore #12
    //   443: ldc2_w 400.0
    //   446: dstore #16
    //   448: goto -> 2485
    //   451: dload #24
    //   453: ldc2_w 20.0
    //   456: dcmpl
    //   457: ifne -> 2485
    //   460: ldc 'jujutsu.technique.nanami_domain'
    //   462: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   465: invokevirtual getString : ()Ljava/lang/String;
    //   468: astore #12
    //   470: ldc2_w 1000.0
    //   473: dstore #16
    //   475: goto -> 2485
    //   478: dload #22
    //   480: ldc2_w 14.0
    //   483: dcmpl
    //   484: ifne -> 699
    //   487: dload #24
    //   489: ldc2_w 5.0
    //   492: dcmpl
    //   493: ifne -> 514
    //   496: ldc 'jujutsu.technique.hanami1'
    //   498: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   501: invokevirtual getString : ()Ljava/lang/String;
    //   504: astore #12
    //   506: ldc2_w 120.0
    //   509: dstore #16
    //   511: goto -> 2485
    //   514: dload #24
    //   516: ldc2_w 6.0
    //   519: dcmpl
    //   520: ifne -> 541
    //   523: ldc 'jujutsu.technique.hanami2'
    //   525: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   528: invokevirtual getString : ()Ljava/lang/String;
    //   531: astore #12
    //   533: ldc2_w 80.0
    //   536: dstore #16
    //   538: goto -> 2485
    //   541: dload #24
    //   543: ldc2_w 10.0
    //   546: dcmpl
    //   547: ifne -> 568
    //   550: ldc 'jujutsu.technique.hanami10'
    //   552: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   555: invokevirtual getString : ()Ljava/lang/String;
    //   558: astore #12
    //   560: ldc2_w 500.0
    //   563: dstore #16
    //   565: goto -> 2485
    //   568: dload #24
    //   570: ldc2_w 15.0
    //   573: dcmpl
    //   574: ifne -> 672
    //   577: aload #7
    //   579: instanceof net/minecraft/world/entity/LivingEntity
    //   582: ifeq -> 600
    //   585: aload #7
    //   587: checkcast net/minecraft/world/entity/LivingEntity
    //   590: astore #27
    //   592: aload #27
    //   594: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   597: goto -> 603
    //   600: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   603: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   606: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.HANAMI_HAND : Lnet/minecraftforge/registries/RegistryObject;
    //   609: invokevirtual get : ()Ljava/lang/Object;
    //   612: if_acmpeq -> 653
    //   615: aload #7
    //   617: instanceof net/minecraft/world/entity/LivingEntity
    //   620: ifeq -> 638
    //   623: aload #7
    //   625: checkcast net/minecraft/world/entity/LivingEntity
    //   628: astore #28
    //   630: aload #28
    //   632: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   635: goto -> 641
    //   638: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   641: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   644: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.HANAMI_HAND : Lnet/minecraftforge/registries/RegistryObject;
    //   647: invokevirtual get : ()Ljava/lang/Object;
    //   650: if_acmpne -> 672
    //   653: iconst_1
    //   654: istore #14
    //   656: ldc 'jujutsu.technique.hanami15'
    //   658: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   661: invokevirtual getString : ()Ljava/lang/String;
    //   664: astore #12
    //   666: dconst_0
    //   667: dstore #16
    //   669: goto -> 2485
    //   672: dload #24
    //   674: ldc2_w 20.0
    //   677: dcmpl
    //   678: ifne -> 2485
    //   681: ldc 'jujutsu.technique.hanami_domain'
    //   683: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   686: invokevirtual getString : ()Ljava/lang/String;
    //   689: astore #12
    //   691: ldc2_w 1250.0
    //   694: dstore #16
    //   696: goto -> 2485
    //   699: dload #22
    //   701: ldc2_w 15.0
    //   704: dcmpl
    //   705: ifne -> 1060
    //   708: dload #24
    //   710: ldc2_w 3.0
    //   713: dcmpl
    //   714: ifne -> 738
    //   717: iconst_1
    //   718: istore #15
    //   720: ldc 'jujutsu.technique.attack6'
    //   722: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   725: invokevirtual getString : ()Ljava/lang/String;
    //   728: astore #12
    //   730: ldc2_w 50.0
    //   733: dstore #16
    //   735: goto -> 765
    //   738: dload #24
    //   740: ldc2_w 4.0
    //   743: dcmpl
    //   744: ifne -> 765
    //   747: iconst_1
    //   748: istore #15
    //   750: ldc 'jujutsu.technique.attack7'
    //   752: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   755: invokevirtual getString : ()Ljava/lang/String;
    //   758: astore #12
    //   760: ldc2_w 50.0
    //   763: dstore #16
    //   765: dload #24
    //   767: ldc2_w 5.0
    //   770: dcmpl
    //   771: ifne -> 792
    //   774: ldc 'jujutsu.technique.idle_transfiguration'
    //   776: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   779: invokevirtual getString : ()Ljava/lang/String;
    //   782: astore #12
    //   784: ldc2_w 100.0
    //   787: dstore #16
    //   789: goto -> 923
    //   792: dload #24
    //   794: ldc2_w 6.0
    //   797: dcmpl
    //   798: ifne -> 819
    //   801: ldc 'entity.jujutsucraft.entity_mahito_hand_3'
    //   803: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   806: invokevirtual getString : ()Ljava/lang/String;
    //   809: astore #12
    //   811: ldc2_w 100.0
    //   814: dstore #16
    //   816: goto -> 923
    //   819: dload #24
    //   821: ldc2_w 7.0
    //   824: dcmpl
    //   825: ifne -> 846
    //   828: ldc 'jujutsu.technique.mahito7'
    //   830: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   833: invokevirtual getString : ()Ljava/lang/String;
    //   836: astore #12
    //   838: ldc2_w 25.0
    //   841: dstore #16
    //   843: goto -> 923
    //   846: dload #24
    //   848: ldc2_w 8.0
    //   851: dcmpl
    //   852: ifne -> 886
    //   855: ldc 'jujutsu.technique.mahito_soul_multiplicity'
    //   857: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   860: invokevirtual getString : ()Ljava/lang/String;
    //   863: ldc 'jujutsu.technique.mahito_body_repel1'
    //   865: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   868: invokevirtual getString : ()Ljava/lang/String;
    //   871: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   876: astore #12
    //   878: ldc2_w 150.0
    //   881: dstore #16
    //   883: goto -> 923
    //   886: dload #24
    //   888: ldc2_w 9.0
    //   891: dcmpl
    //   892: ifne -> 923
    //   895: ldc 'jujutsu.technique.mahito_soul_multiplicity'
    //   897: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   900: invokevirtual getString : ()Ljava/lang/String;
    //   903: ldc 'jujutsu.technique.mahito_body_repel2'
    //   905: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   908: invokevirtual getString : ()Ljava/lang/String;
    //   911: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   916: astore #12
    //   918: ldc2_w 300.0
    //   921: dstore #16
    //   923: dload #24
    //   925: ldc2_w 10.0
    //   928: dcmpl
    //   929: ifne -> 963
    //   932: ldc 'jujutsu.technique.mahito_soul_multiplicity'
    //   934: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   937: invokevirtual getString : ()Ljava/lang/String;
    //   940: ldc 'entity.jujutsucraft.polymorphic_soul_isomer'
    //   942: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   945: invokevirtual getString : ()Ljava/lang/String;
    //   948: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   953: astore #12
    //   955: ldc2_w 200.0
    //   958: dstore #16
    //   960: goto -> 2485
    //   963: dload #24
    //   965: ldc2_w 15.0
    //   968: dcmpl
    //   969: ifne -> 1003
    //   972: ldc 'jujutsu.technique.mahito_idel_mutation'
    //   974: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   977: invokevirtual getString : ()Ljava/lang/String;
    //   980: ldc 'effect.instant_spirit_bodyof_distorted_killing_effect'
    //   982: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   985: invokevirtual getString : ()Ljava/lang/String;
    //   988: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   993: astore #12
    //   995: ldc2_w 500.0
    //   998: dstore #16
    //   1000: goto -> 2485
    //   1003: dload #24
    //   1005: ldc2_w 16.0
    //   1008: dcmpl
    //   1009: ifne -> 1033
    //   1012: iconst_1
    //   1013: istore #15
    //   1015: ldc 'jujutsu.technique.attack8'
    //   1017: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1020: invokevirtual getString : ()Ljava/lang/String;
    //   1023: astore #12
    //   1025: ldc2_w 200.0
    //   1028: dstore #16
    //   1030: goto -> 2485
    //   1033: dload #24
    //   1035: ldc2_w 20.0
    //   1038: dcmpl
    //   1039: ifne -> 2485
    //   1042: ldc 'jujutsu.technique.mahito_domain'
    //   1044: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1047: invokevirtual getString : ()Ljava/lang/String;
    //   1050: astore #12
    //   1052: ldc2_w 1250.0
    //   1055: dstore #16
    //   1057: goto -> 2485
    //   1060: dload #22
    //   1062: ldc2_w 16.0
    //   1065: dcmpl
    //   1066: ifne -> 1402
    //   1069: dload #24
    //   1071: ldc2_w 4.0
    //   1074: dcmpl
    //   1075: ifne -> 1099
    //   1078: iconst_1
    //   1079: istore #15
    //   1081: ldc2_w 50.0
    //   1084: dstore #16
    //   1086: ldc 'jujutsu.technique.attack4'
    //   1088: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1091: invokevirtual getString : ()Ljava/lang/String;
    //   1094: astore #12
    //   1096: goto -> 2485
    //   1099: dload #24
    //   1101: ldc2_w 5.0
    //   1104: dcmpl
    //   1105: ifne -> 1129
    //   1108: iconst_1
    //   1109: istore #15
    //   1111: ldc 'jujutsu.technique.attack6'
    //   1113: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1116: invokevirtual getString : ()Ljava/lang/String;
    //   1119: astore #12
    //   1121: ldc2_w 50.0
    //   1124: dstore #16
    //   1126: goto -> 2485
    //   1129: dload #24
    //   1131: ldc2_w 6.0
    //   1134: dcmpl
    //   1135: ifne -> 1159
    //   1138: iconst_1
    //   1139: istore #15
    //   1141: ldc 'jujutsu.technique.attack7'
    //   1143: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1146: invokevirtual getString : ()Ljava/lang/String;
    //   1149: astore #12
    //   1151: ldc2_w 50.0
    //   1154: dstore #16
    //   1156: goto -> 2485
    //   1159: dload #24
    //   1161: ldc2_w 7.0
    //   1164: dcmpl
    //   1165: ifne -> 1189
    //   1168: iconst_1
    //   1169: istore #15
    //   1171: ldc 'jujutsu.technique.air_cannon'
    //   1173: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1176: invokevirtual getString : ()Ljava/lang/String;
    //   1179: astore #12
    //   1181: ldc2_w 250.0
    //   1184: dstore #16
    //   1186: goto -> 2485
    //   1189: dload #24
    //   1191: ldc2_w 8.0
    //   1194: dcmpl
    //   1195: ifne -> 1219
    //   1198: iconst_1
    //   1199: istore #15
    //   1201: ldc 'jujutsu.technique.mahoraga8'
    //   1203: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1206: invokevirtual getString : ()Ljava/lang/String;
    //   1209: astore #12
    //   1211: ldc2_w 150.0
    //   1214: dstore #16
    //   1216: goto -> 2485
    //   1219: dload #24
    //   1221: ldc2_w 15.0
    //   1224: dcmpl
    //   1225: ifne -> 1249
    //   1228: iconst_1
    //   1229: istore #15
    //   1231: ldc 'jujutsu.technique.mahoraga15'
    //   1233: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1236: invokevirtual getString : ()Ljava/lang/String;
    //   1239: astore #12
    //   1241: ldc2_w 300.0
    //   1244: dstore #16
    //   1246: goto -> 2485
    //   1249: dload #24
    //   1251: ldc2_w 19.0
    //   1254: dcmpl
    //   1255: ifne -> 2485
    //   1258: aload #7
    //   1260: instanceof net/minecraft/world/entity/LivingEntity
    //   1263: ifeq -> 1284
    //   1266: aload #7
    //   1268: checkcast net/minecraft/world/entity/LivingEntity
    //   1271: astore #27
    //   1273: aload #27
    //   1275: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   1278: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   1281: goto -> 1287
    //   1284: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1287: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1290: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_BODY_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   1293: invokevirtual get : ()Ljava/lang/Object;
    //   1296: if_acmpeq -> 1340
    //   1299: aload #7
    //   1301: instanceof net/minecraft/world/entity/LivingEntity
    //   1304: ifeq -> 1325
    //   1307: aload #7
    //   1309: checkcast net/minecraft/world/entity/LivingEntity
    //   1312: astore #28
    //   1314: aload #28
    //   1316: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   1319: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   1322: goto -> 1328
    //   1325: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1328: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1331: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   1334: invokevirtual get : ()Ljava/lang/Object;
    //   1337: if_acmpne -> 2485
    //   1340: aload #7
    //   1342: instanceof net/minecraft/world/entity/LivingEntity
    //   1345: ifeq -> 1366
    //   1348: aload #7
    //   1350: checkcast net/minecraft/world/entity/LivingEntity
    //   1353: astore #29
    //   1355: aload #29
    //   1357: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   1360: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   1363: goto -> 1369
    //   1366: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1369: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1372: ldc 'skill205'
    //   1374: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1377: ldc2_w 1000.0
    //   1380: dcmpl
    //   1381: iflt -> 2485
    //   1384: ldc 'jujutsu.technique.mahoraga19'
    //   1386: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1389: invokevirtual getString : ()Ljava/lang/String;
    //   1392: astore #12
    //   1394: ldc2_w 500.0
    //   1397: dstore #16
    //   1399: goto -> 2485
    //   1402: dload #22
    //   1404: ldc2_w 17.0
    //   1407: dcmpl
    //   1408: ifne -> 1539
    //   1411: dload #24
    //   1413: ldc2_w 5.0
    //   1416: dcmpl
    //   1417: ifne -> 1428
    //   1420: ldc2_w 50.0
    //   1423: dstore #16
    //   1425: goto -> 2485
    //   1428: dload #24
    //   1430: ldc2_w 6.0
    //   1433: dcmpl
    //   1434: ifne -> 1458
    //   1437: iconst_1
    //   1438: istore #15
    //   1440: ldc 'jujutsu.technique.flying_kick'
    //   1442: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1445: invokevirtual getString : ()Ljava/lang/String;
    //   1448: astore #12
    //   1450: ldc2_w 100.0
    //   1453: dstore #16
    //   1455: goto -> 2485
    //   1458: dload #24
    //   1460: ldc2_w 10.0
    //   1463: dcmpl
    //   1464: ifne -> 1485
    //   1467: ldc 'jujutsu.message.takaba2'
    //   1469: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1472: invokevirtual getString : ()Ljava/lang/String;
    //   1475: astore #12
    //   1477: ldc2_w 500.0
    //   1480: dstore #16
    //   1482: goto -> 2485
    //   1485: dload #24
    //   1487: ldc2_w 15.0
    //   1490: dcmpl
    //   1491: ifne -> 1512
    //   1494: ldc 'jujutsu.message.takaba1'
    //   1496: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1499: invokevirtual getString : ()Ljava/lang/String;
    //   1502: astore #12
    //   1504: ldc2_w 200.0
    //   1507: dstore #16
    //   1509: goto -> 2485
    //   1512: dload #24
    //   1514: ldc2_w 20.0
    //   1517: dcmpl
    //   1518: ifne -> 2485
    //   1521: ldc 'effect.domain_expansion'
    //   1523: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1526: invokevirtual getString : ()Ljava/lang/String;
    //   1529: astore #12
    //   1531: ldc2_w 1000.0
    //   1534: dstore #16
    //   1536: goto -> 2485
    //   1539: dload #22
    //   1541: ldc2_w 18.0
    //   1544: dcmpl
    //   1545: ifne -> 2145
    //   1548: dload #24
    //   1550: ldc2_w 17.0
    //   1553: dcmpl
    //   1554: ifne -> 1602
    //   1557: aload #7
    //   1559: instanceof net/minecraft/world/entity/player/Player
    //   1562: ifeq -> 1602
    //   1565: aload #7
    //   1567: checkcast net/minecraft/world/entity/player/Player
    //   1570: astore #27
    //   1572: aload #27
    //   1574: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   1577: getfield f_35937_ : Z
    //   1580: ifeq -> 1602
    //   1583: ldc_w 'jujutsu.technique.geto_set1'
    //   1586: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1589: invokevirtual getString : ()Ljava/lang/String;
    //   1592: astore #12
    //   1594: ldc2_w 1500.0
    //   1597: dstore #16
    //   1599: goto -> 2485
    //   1602: dload #24
    //   1604: ldc2_w 18.0
    //   1607: dcmpl
    //   1608: ifne -> 1656
    //   1611: aload #7
    //   1613: instanceof net/minecraft/world/entity/player/Player
    //   1616: ifeq -> 1656
    //   1619: aload #7
    //   1621: checkcast net/minecraft/world/entity/player/Player
    //   1624: astore #28
    //   1626: aload #28
    //   1628: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   1631: getfield f_35937_ : Z
    //   1634: ifeq -> 1656
    //   1637: ldc2_w 1750.0
    //   1640: dstore #16
    //   1642: ldc_w 'jujutsu.technique.geto_set2'
    //   1645: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1648: invokevirtual getString : ()Ljava/lang/String;
    //   1651: astore #12
    //   1653: goto -> 2485
    //   1656: dload #24
    //   1658: ldc2_w 19.0
    //   1661: dcmpl
    //   1662: ifne -> 1710
    //   1665: aload #7
    //   1667: instanceof net/minecraft/world/entity/player/Player
    //   1670: ifeq -> 1710
    //   1673: aload #7
    //   1675: checkcast net/minecraft/world/entity/player/Player
    //   1678: astore #29
    //   1680: aload #29
    //   1682: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   1685: getfield f_35937_ : Z
    //   1688: ifeq -> 1710
    //   1691: ldc_w 'jujutsu.technique.geto_set3'
    //   1694: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1697: invokevirtual getString : ()Ljava/lang/String;
    //   1700: astore #12
    //   1702: ldc2_w 2000.0
    //   1705: dstore #16
    //   1707: goto -> 2485
    //   1710: dload #24
    //   1712: ldc2_w 20.0
    //   1715: dcmpl
    //   1716: ifne -> 1738
    //   1719: ldc_w 'entity.jujutsucraft.entity_womb_profusion'
    //   1722: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1725: invokevirtual getString : ()Ljava/lang/String;
    //   1728: astore #12
    //   1730: ldc2_w 1250.0
    //   1733: dstore #16
    //   1735: goto -> 2485
    //   1738: aload #7
    //   1740: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1743: invokevirtual m_46472_ : ()Lnet/minecraft/resources/ResourceKey;
    //   1746: getstatic net/minecraft/core/registries/Registries.f_256858_ : Lnet/minecraft/resources/ResourceKey;
    //   1749: new net/minecraft/resources/ResourceLocation
    //   1752: dup
    //   1753: ldc_w 'jujutsucraft:cursed_spirit_manipulation_dimension'
    //   1756: invokespecial <init> : (Ljava/lang/String;)V
    //   1759: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
    //   1762: if_acmpeq -> 2134
    //   1765: dload #24
    //   1767: ldc2_w 10.0
    //   1770: dcmpl
    //   1771: ifne -> 1797
    //   1774: iconst_1
    //   1775: istore #14
    //   1777: iconst_1
    //   1778: istore #15
    //   1780: ldc_w 'jujutsu.technique.cancel'
    //   1783: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1786: invokevirtual getString : ()Ljava/lang/String;
    //   1789: astore #12
    //   1791: dconst_0
    //   1792: dstore #16
    //   1794: goto -> 2485
    //   1797: dload #24
    //   1799: ldc2_w 11.0
    //   1802: dcmpl
    //   1803: iflt -> 2106
    //   1806: dload #24
    //   1808: ldc2_w 13.0
    //   1811: dcmpg
    //   1812: ifgt -> 2106
    //   1815: iconst_1
    //   1816: istore #14
    //   1818: dconst_0
    //   1819: dstore #18
    //   1821: ldc2_w -1.0
    //   1824: dstore #20
    //   1826: iconst_0
    //   1827: istore #30
    //   1829: iload #30
    //   1831: sipush #10000
    //   1834: if_icmpge -> 2100
    //   1837: dload #18
    //   1839: dconst_1
    //   1840: dadd
    //   1841: dstore #18
    //   1843: dload #18
    //   1845: invokestatic round : (D)J
    //   1848: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   1853: astore #13
    //   1855: aload #7
    //   1857: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1860: aload #13
    //   1862: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1865: dconst_0
    //   1866: dcmpl
    //   1867: ifne -> 1907
    //   1870: dload #24
    //   1872: ldc2_w 11.0
    //   1875: dcmpl
    //   1876: ifne -> 1885
    //   1879: dconst_1
    //   1880: dstore #20
    //   1882: goto -> 2010
    //   1885: dload #24
    //   1887: ldc2_w 13.0
    //   1890: dcmpl
    //   1891: ifne -> 2100
    //   1894: dload #18
    //   1896: dconst_1
    //   1897: dsub
    //   1898: invokestatic round : (D)J
    //   1901: l2d
    //   1902: dstore #20
    //   1904: goto -> 2010
    //   1907: aload #7
    //   1909: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1912: aconst_null
    //   1913: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1916: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1919: dup
    //   1920: invokespecial <init> : ()V
    //   1923: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1926: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1929: getfield PlayerSelectCurseTechniqueName : Ljava/lang/String;
    //   1932: aload #7
    //   1934: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1937: aload #13
    //   1939: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   1944: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1947: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   1952: invokevirtual contains : (Ljava/lang/CharSequence;)Z
    //   1955: ifeq -> 2010
    //   1958: dload #24
    //   1960: ldc2_w 11.0
    //   1963: dcmpl
    //   1964: ifne -> 1980
    //   1967: dload #18
    //   1969: dconst_1
    //   1970: dsub
    //   1971: invokestatic round : (D)J
    //   1974: l2d
    //   1975: dstore #20
    //   1977: goto -> 2010
    //   1980: dload #24
    //   1982: ldc2_w 13.0
    //   1985: dcmpl
    //   1986: ifne -> 2002
    //   1989: dload #18
    //   1991: dconst_1
    //   1992: dadd
    //   1993: invokestatic round : (D)J
    //   1996: l2d
    //   1997: dstore #20
    //   1999: goto -> 2010
    //   2002: dload #18
    //   2004: invokestatic round : (D)J
    //   2007: l2d
    //   2008: dstore #20
    //   2010: dload #20
    //   2012: ldc2_w -1.0
    //   2015: dcmpl
    //   2016: ifeq -> 2094
    //   2019: aload #7
    //   2021: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2024: dload #20
    //   2026: invokestatic round : (D)J
    //   2029: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   2034: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   2037: astore #12
    //   2039: aload #12
    //   2041: ldc ''
    //   2043: invokevirtual equals : (Ljava/lang/Object;)Z
    //   2046: ifeq -> 2056
    //   2049: ldc '-----'
    //   2051: astore #12
    //   2053: goto -> 2100
    //   2056: aload #12
    //   2058: aload #7
    //   2060: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2063: dload #20
    //   2065: invokestatic round : (D)J
    //   2068: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   2073: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2076: invokestatic round : (D)J
    //   2079: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;J)Ljava/lang/String;
    //   2084: astore #12
    //   2086: ldc2_w 12.0
    //   2089: dstore #24
    //   2091: goto -> 2100
    //   2094: iinc #30, 1
    //   2097: goto -> 1829
    //   2100: dconst_0
    //   2101: dstore #16
    //   2103: goto -> 2485
    //   2106: dload #24
    //   2108: ldc2_w 15.0
    //   2111: dcmpl
    //   2112: ifne -> 2485
    //   2115: ldc_w 'jujutsu.technique.uzumaki'
    //   2118: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2121: invokevirtual getString : ()Ljava/lang/String;
    //   2124: astore #12
    //   2126: ldc2_w 300.0
    //   2129: dstore #16
    //   2131: goto -> 2485
    //   2134: iconst_1
    //   2135: istore #15
    //   2137: ldc2_w 10.0
    //   2140: dstore #16
    //   2142: goto -> 2485
    //   2145: dload #22
    //   2147: ldc2_w 19.0
    //   2150: dcmpl
    //   2151: ifne -> 2269
    //   2154: dload #24
    //   2156: ldc2_w 5.0
    //   2159: dcmpl
    //   2160: ifne -> 2185
    //   2163: iconst_1
    //   2164: istore #14
    //   2166: ldc_w 'effect.projection_sorcery'
    //   2169: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2172: invokevirtual getString : ()Ljava/lang/String;
    //   2175: astore #12
    //   2177: ldc2_w 40.0
    //   2180: dstore #16
    //   2182: goto -> 2485
    //   2185: dload #24
    //   2187: ldc2_w 7.0
    //   2190: dcmpl
    //   2191: ifne -> 2213
    //   2194: ldc_w 'jujutsu.technique.top_speed'
    //   2197: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2200: invokevirtual getString : ()Ljava/lang/String;
    //   2203: astore #12
    //   2205: ldc2_w 300.0
    //   2208: dstore #16
    //   2210: goto -> 2485
    //   2213: dload #24
    //   2215: ldc2_w 10.0
    //   2218: dcmpl
    //   2219: ifne -> 2241
    //   2222: ldc_w 'jujutsu.technique.air_explode'
    //   2225: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2228: invokevirtual getString : ()Ljava/lang/String;
    //   2231: astore #12
    //   2233: ldc2_w 125.0
    //   2236: dstore #16
    //   2238: goto -> 2485
    //   2241: dload #24
    //   2243: ldc2_w 20.0
    //   2246: dcmpl
    //   2247: ifne -> 2485
    //   2250: ldc_w 'entity.jujutsucraft.entity_time_cell_moon_palace'
    //   2253: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2256: invokevirtual getString : ()Ljava/lang/String;
    //   2259: astore #12
    //   2261: ldc2_w 1250.0
    //   2264: dstore #16
    //   2266: goto -> 2485
    //   2269: dload #22
    //   2271: ldc2_w 20.0
    //   2274: dcmpl
    //   2275: ifne -> 2485
    //   2278: dload #24
    //   2280: ldc2_w 3.0
    //   2283: dcmpl
    //   2284: ifne -> 2308
    //   2287: iconst_1
    //   2288: istore #15
    //   2290: ldc 'jujutsu.technique.attack7'
    //   2292: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2295: invokevirtual getString : ()Ljava/lang/String;
    //   2298: astore #12
    //   2300: ldc2_w 50.0
    //   2303: dstore #16
    //   2305: goto -> 2485
    //   2308: dload #24
    //   2310: ldc2_w 4.0
    //   2313: dcmpl
    //   2314: ifne -> 2338
    //   2317: iconst_1
    //   2318: istore #15
    //   2320: ldc 'jujutsu.technique.attack4'
    //   2322: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2325: invokevirtual getString : ()Ljava/lang/String;
    //   2328: astore #12
    //   2330: ldc2_w 50.0
    //   2333: dstore #16
    //   2335: goto -> 2485
    //   2338: dload #24
    //   2340: ldc2_w 5.0
    //   2343: dcmpl
    //   2344: ifne -> 2369
    //   2347: iconst_1
    //   2348: istore #14
    //   2350: ldc_w 'jujutsu.technique.boogie_woogie'
    //   2353: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2356: invokevirtual getString : ()Ljava/lang/String;
    //   2359: astore #12
    //   2361: ldc2_w 10.0
    //   2364: dstore #16
    //   2366: goto -> 2485
    //   2369: dload #24
    //   2371: ldc2_w 6.0
    //   2374: dcmpl
    //   2375: ifne -> 2400
    //   2378: iconst_1
    //   2379: istore #15
    //   2381: ldc_w 'jujutsu.technique.todo_lariat'
    //   2384: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2387: invokevirtual getString : ()Ljava/lang/String;
    //   2390: astore #12
    //   2392: ldc2_w 100.0
    //   2395: dstore #16
    //   2397: goto -> 2485
    //   2400: dload #24
    //   2402: ldc2_w 7.0
    //   2405: dcmpl
    //   2406: ifne -> 2430
    //   2409: iconst_1
    //   2410: istore #15
    //   2412: ldc 'jujutsu.technique.attack9'
    //   2414: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2417: invokevirtual getString : ()Ljava/lang/String;
    //   2420: astore #12
    //   2422: ldc2_w 100.0
    //   2425: dstore #16
    //   2427: goto -> 2485
    //   2430: dload #24
    //   2432: ldc2_w 15.0
    //   2435: dcmpl
    //   2436: ifne -> 2461
    //   2439: iconst_1
    //   2440: istore #15
    //   2442: ldc_w 'jujutsu.technique.todo_ultra'
    //   2445: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2448: invokevirtual getString : ()Ljava/lang/String;
    //   2451: astore #12
    //   2453: ldc2_w 600.0
    //   2456: dstore #16
    //   2458: goto -> 2485
    //   2461: dload #24
    //   2463: ldc2_w 20.0
    //   2466: dcmpl
    //   2467: ifne -> 2485
    //   2470: ldc 'effect.domain_expansion'
    //   2472: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2475: invokevirtual getString : ()Ljava/lang/String;
    //   2478: astore #12
    //   2480: ldc2_w 1250.0
    //   2483: dstore #16
    //   2485: dload #24
    //   2487: dconst_0
    //   2488: dcmpl
    //   2489: iflt -> 2530
    //   2492: dload #24
    //   2494: ldc2_w 2.0
    //   2497: dcmpg
    //   2498: ifgt -> 2530
    //   2501: dload #24
    //   2503: dconst_1
    //   2504: dadd
    //   2505: invokestatic round : (D)J
    //   2508: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   2513: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2516: invokevirtual getString : ()Ljava/lang/String;
    //   2519: astore #12
    //   2521: iconst_1
    //   2522: istore #15
    //   2524: dconst_0
    //   2525: dstore #16
    //   2527: goto -> 2559
    //   2530: dload #24
    //   2532: ldc2_w 21.0
    //   2535: dcmpl
    //   2536: ifne -> 2559
    //   2539: ldc_w 'jujutsu.technique.cancel_domain'
    //   2542: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2545: invokevirtual getString : ()Ljava/lang/String;
    //   2548: astore #12
    //   2550: iconst_1
    //   2551: istore #15
    //   2553: iconst_1
    //   2554: istore #14
    //   2556: dconst_0
    //   2557: dstore #16
    //   2559: aload #12
    //   2561: ldc '-----'
    //   2563: invokevirtual equals : (Ljava/lang/Object;)Z
    //   2566: ifne -> 2590
    //   2569: aload_0
    //   2570: dload_1
    //   2571: dload_3
    //   2572: dload #5
    //   2574: aload #7
    //   2576: dload #22
    //   2578: dload #24
    //   2580: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;DD)Z
    //   2583: ifeq -> 2642
    //   2586: ldc '-----'
    //   2588: astore #12
    //   2590: dload #24
    //   2592: aload #7
    //   2594: invokevirtual m_6144_ : ()Z
    //   2597: ifeq -> 2604
    //   2600: iconst_m1
    //   2601: goto -> 2605
    //   2604: iconst_1
    //   2605: i2d
    //   2606: dadd
    //   2607: dstore #24
    //   2609: dload #24
    //   2611: dconst_0
    //   2612: dcmpg
    //   2613: ifge -> 2624
    //   2616: ldc2_w 21.0
    //   2619: dstore #24
    //   2621: goto -> 2636
    //   2624: dload #24
    //   2626: ldc2_w 21.0
    //   2629: dcmpl
    //   2630: ifle -> 2636
    //   2633: dconst_0
    //   2634: dstore #24
    //   2636: iinc #26, 1
    //   2639: goto -> 59
    //   2642: aload #7
    //   2644: iload #14
    //   2646: iload #15
    //   2648: dload #16
    //   2650: dload #22
    //   2652: dload #24
    //   2654: aload #12
    //   2656: invokestatic execute : (Lnet/minecraft/world/entity/Entity;ZZDDDLjava/lang/String;)V
    //   2659: goto -> 2676
    //   2662: aload_0
    //   2663: dload_1
    //   2664: dload_3
    //   2665: dload #5
    //   2667: aload #7
    //   2669: dload #22
    //   2671: dload #24
    //   2673: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;DD)V
    //   2676: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #19	-> 0
    //   #20	-> 5
    //   #21	-> 6
    //   #22	-> 10
    //   #23	-> 14
    //   #24	-> 17
    //   #25	-> 20
    //   #26	-> 23
    //   #27	-> 26
    //   #28	-> 29
    //   #29	-> 32
    //   #30	-> 35
    //   #31	-> 39
    //   #32	-> 43
    //   #33	-> 52
    //   #34	-> 56
    //   #35	-> 66
    //   #36	-> 69
    //   #37	-> 72
    //   #38	-> 81
    //   #39	-> 90
    //   #40	-> 93
    //   #41	-> 98
    //   #42	-> 111
    //   #43	-> 120
    //   #44	-> 123
    //   #45	-> 133
    //   #46	-> 141
    //   #47	-> 150
    //   #48	-> 153
    //   #49	-> 163
    //   #50	-> 171
    //   #51	-> 180
    //   #52	-> 190
    //   #53	-> 198
    //   #54	-> 207
    //   #55	-> 217
    //   #57	-> 225
    //   #58	-> 234
    //   #59	-> 243
    //   #60	-> 258
    //   #61	-> 266
    //   #62	-> 275
    //   #63	-> 290
    //   #64	-> 298
    //   #65	-> 307
    //   #66	-> 317
    //   #68	-> 325
    //   #69	-> 334
    //   #70	-> 343
    //   #71	-> 346
    //   #72	-> 356
    //   #73	-> 364
    //   #74	-> 373
    //   #75	-> 376
    //   #76	-> 381
    //   #77	-> 394
    //   #78	-> 403
    //   #79	-> 406
    //   #80	-> 416
    //   #81	-> 424
    //   #82	-> 433
    //   #83	-> 443
    //   #84	-> 451
    //   #85	-> 460
    //   #86	-> 470
    //   #88	-> 478
    //   #89	-> 487
    //   #90	-> 496
    //   #91	-> 506
    //   #92	-> 514
    //   #93	-> 523
    //   #94	-> 533
    //   #95	-> 541
    //   #96	-> 550
    //   #97	-> 560
    //   #98	-> 568
    //   #99	-> 615
    //   #100	-> 653
    //   #101	-> 656
    //   #102	-> 666
    //   #103	-> 672
    //   #104	-> 681
    //   #105	-> 691
    //   #107	-> 699
    //   #108	-> 708
    //   #109	-> 717
    //   #110	-> 720
    //   #111	-> 730
    //   #112	-> 738
    //   #113	-> 747
    //   #114	-> 750
    //   #115	-> 760
    //   #117	-> 765
    //   #118	-> 774
    //   #119	-> 784
    //   #120	-> 792
    //   #121	-> 801
    //   #122	-> 811
    //   #123	-> 819
    //   #124	-> 828
    //   #125	-> 838
    //   #126	-> 846
    //   #127	-> 855
    //   #128	-> 878
    //   #129	-> 886
    //   #130	-> 895
    //   #131	-> 918
    //   #133	-> 923
    //   #134	-> 932
    //   #135	-> 955
    //   #136	-> 963
    //   #137	-> 972
    //   #138	-> 995
    //   #139	-> 1003
    //   #140	-> 1012
    //   #141	-> 1015
    //   #142	-> 1025
    //   #143	-> 1033
    //   #144	-> 1042
    //   #145	-> 1052
    //   #147	-> 1060
    //   #148	-> 1069
    //   #149	-> 1078
    //   #150	-> 1081
    //   #151	-> 1086
    //   #152	-> 1099
    //   #153	-> 1108
    //   #154	-> 1111
    //   #155	-> 1121
    //   #156	-> 1129
    //   #157	-> 1138
    //   #158	-> 1141
    //   #159	-> 1151
    //   #160	-> 1159
    //   #161	-> 1168
    //   #162	-> 1171
    //   #163	-> 1181
    //   #164	-> 1189
    //   #165	-> 1198
    //   #166	-> 1201
    //   #167	-> 1211
    //   #168	-> 1219
    //   #169	-> 1228
    //   #170	-> 1231
    //   #171	-> 1241
    //   #172	-> 1249
    //   #173	-> 1258
    //   #174	-> 1299
    //   #175	-> 1340
    //   #176	-> 1384
    //   #177	-> 1394
    //   #181	-> 1402
    //   #182	-> 1411
    //   #183	-> 1420
    //   #184	-> 1428
    //   #185	-> 1437
    //   #186	-> 1440
    //   #187	-> 1450
    //   #188	-> 1458
    //   #189	-> 1467
    //   #190	-> 1477
    //   #191	-> 1485
    //   #192	-> 1494
    //   #193	-> 1504
    //   #194	-> 1512
    //   #195	-> 1521
    //   #196	-> 1531
    //   #198	-> 1539
    //   #199	-> 1548
    //   #200	-> 1583
    //   #201	-> 1594
    //   #202	-> 1602
    //   #203	-> 1637
    //   #204	-> 1642
    //   #205	-> 1656
    //   #206	-> 1691
    //   #207	-> 1702
    //   #208	-> 1710
    //   #209	-> 1719
    //   #210	-> 1730
    //   #212	-> 1738
    //   #213	-> 1765
    //   #214	-> 1774
    //   #215	-> 1777
    //   #216	-> 1780
    //   #217	-> 1791
    //   #218	-> 1797
    //   #219	-> 1815
    //   #220	-> 1818
    //   #221	-> 1821
    //   #222	-> 1826
    //   #223	-> 1837
    //   #224	-> 1843
    //   #225	-> 1855
    //   #226	-> 1870
    //   #227	-> 1879
    //   #228	-> 1885
    //   #229	-> 1894
    //   #234	-> 1907
    //   #235	-> 1934
    //   #236	-> 1958
    //   #237	-> 1967
    //   #238	-> 1980
    //   #239	-> 1989
    //   #241	-> 2002
    //   #245	-> 2010
    //   #246	-> 2019
    //   #247	-> 2039
    //   #248	-> 2049
    //   #249	-> 2053
    //   #251	-> 2056
    //   #252	-> 2086
    //   #253	-> 2091
    //   #222	-> 2094
    //   #257	-> 2100
    //   #258	-> 2106
    //   #259	-> 2115
    //   #260	-> 2126
    //   #263	-> 2134
    //   #264	-> 2137
    //   #267	-> 2145
    //   #268	-> 2154
    //   #269	-> 2163
    //   #270	-> 2166
    //   #271	-> 2177
    //   #272	-> 2185
    //   #273	-> 2194
    //   #274	-> 2205
    //   #275	-> 2213
    //   #276	-> 2222
    //   #277	-> 2233
    //   #278	-> 2241
    //   #279	-> 2250
    //   #280	-> 2261
    //   #282	-> 2269
    //   #283	-> 2278
    //   #284	-> 2287
    //   #285	-> 2290
    //   #286	-> 2300
    //   #287	-> 2308
    //   #288	-> 2317
    //   #289	-> 2320
    //   #290	-> 2330
    //   #291	-> 2338
    //   #292	-> 2347
    //   #293	-> 2350
    //   #294	-> 2361
    //   #295	-> 2369
    //   #296	-> 2378
    //   #297	-> 2381
    //   #298	-> 2392
    //   #299	-> 2400
    //   #300	-> 2409
    //   #301	-> 2412
    //   #302	-> 2422
    //   #303	-> 2430
    //   #304	-> 2439
    //   #305	-> 2442
    //   #306	-> 2453
    //   #307	-> 2461
    //   #308	-> 2470
    //   #309	-> 2480
    //   #312	-> 2485
    //   #313	-> 2501
    //   #314	-> 2521
    //   #315	-> 2524
    //   #316	-> 2530
    //   #317	-> 2539
    //   #318	-> 2550
    //   #319	-> 2553
    //   #320	-> 2556
    //   #322	-> 2559
    //   #323	-> 2569
    //   #324	-> 2586
    //   #329	-> 2590
    //   #330	-> 2609
    //   #331	-> 2616
    //   #332	-> 2624
    //   #333	-> 2633
    //   #34	-> 2636
    //   #336	-> 2642
    //   #338	-> 2662
    //   #340	-> 2676
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   592	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   630	8	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1273	11	27	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   1314	11	28	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   1355	11	29	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   1572	30	27	_plr	Lnet/minecraft/world/entity/player/Player;
    //   1626	30	28	_plr	Lnet/minecraft/world/entity/player/Player;
    //   1680	30	29	_plr	Lnet/minecraft/world/entity/player/Player;
    //   1829	271	30	index1	I
    //   59	2583	26	index0	I
    //   0	2677	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2677	1	x	D
    //   0	2677	3	y	D
    //   0	2677	5	z	D
    //   0	2677	7	entity	Lnet/minecraft/world/entity/Entity;
    //   0	2677	8	playerCT	D
    //   0	2677	10	playerSelect	D
    //   10	2667	12	name	Ljava/lang/String;
    //   14	2663	13	STR1	Ljava/lang/String;
    //   17	2660	14	p_passive	Z
    //   20	2657	15	p_physical	Z
    //   23	2654	16	cost	D
    //   26	2651	18	NUM1	D
    //   29	2648	20	NUM2	D
    //   32	2645	22	p_skill1	D
    //   35	2642	24	p_selectNumber	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\KeyChangeTechniqueOnKeyPressed2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */