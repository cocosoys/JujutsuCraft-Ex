package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class AIOrcaProcedure {
  public static void execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_1
    //   7: dconst_0
    //   8: dstore_3
    //   9: dconst_0
    //   10: dstore #5
    //   12: dconst_0
    //   13: dstore #7
    //   15: aload_0
    //   16: invokevirtual m_6084_ : ()Z
    //   19: ifeq -> 3655
    //   22: aload_0
    //   23: instanceof net/minecraft/world/entity/TamableAnimal
    //   26: ifeq -> 43
    //   29: aload_0
    //   30: checkcast net/minecraft/world/entity/TamableAnimal
    //   33: astore #9
    //   35: aload #9
    //   37: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   40: goto -> 44
    //   43: aconst_null
    //   44: instanceof net/minecraft/world/entity/LivingEntity
    //   47: ifeq -> 3655
    //   50: aload_0
    //   51: aload_0
    //   52: instanceof net/minecraft/world/entity/TamableAnimal
    //   55: ifeq -> 72
    //   58: aload_0
    //   59: checkcast net/minecraft/world/entity/TamableAnimal
    //   62: astore #10
    //   64: aload #10
    //   66: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   69: goto -> 73
    //   72: aconst_null
    //   73: invokevirtual m_6144_ : ()Z
    //   76: invokevirtual m_20260_ : (Z)V
    //   79: aload_0
    //   80: aload_0
    //   81: instanceof net/minecraft/world/entity/TamableAnimal
    //   84: ifeq -> 101
    //   87: aload_0
    //   88: checkcast net/minecraft/world/entity/TamableAnimal
    //   91: astore #10
    //   93: aload #10
    //   95: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   98: goto -> 102
    //   101: aconst_null
    //   102: invokevirtual m_20142_ : ()Z
    //   105: invokevirtual m_6858_ : (Z)V
    //   108: aload_0
    //   109: instanceof net/minecraft/world/entity/TamableAnimal
    //   112: ifeq -> 129
    //   115: aload_0
    //   116: checkcast net/minecraft/world/entity/TamableAnimal
    //   119: astore #10
    //   121: aload #10
    //   123: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   126: goto -> 130
    //   129: aconst_null
    //   130: invokevirtual m_6060_ : ()Z
    //   133: ifeq -> 144
    //   136: aload_0
    //   137: iconst_1
    //   138: invokevirtual m_20254_ : (I)V
    //   141: goto -> 148
    //   144: aload_0
    //   145: invokevirtual m_20095_ : ()V
    //   148: aload_0
    //   149: astore #10
    //   151: aload #10
    //   153: instanceof net/minecraft/world/entity/player/Player
    //   156: ifeq -> 243
    //   159: aload #10
    //   161: checkcast net/minecraft/world/entity/player/Player
    //   164: astore #11
    //   166: aload #11
    //   168: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   171: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   174: iconst_3
    //   175: aload_0
    //   176: instanceof net/minecraft/world/entity/TamableAnimal
    //   179: ifeq -> 196
    //   182: aload_0
    //   183: checkcast net/minecraft/world/entity/TamableAnimal
    //   186: astore #14
    //   188: aload #14
    //   190: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   193: goto -> 197
    //   196: aconst_null
    //   197: astore #15
    //   199: aload #15
    //   201: instanceof net/minecraft/world/entity/LivingEntity
    //   204: ifeq -> 225
    //   207: aload #15
    //   209: checkcast net/minecraft/world/entity/LivingEntity
    //   212: astore #13
    //   214: aload #13
    //   216: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   219: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   222: goto -> 228
    //   225: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   228: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   231: pop
    //   232: aload #11
    //   234: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   237: invokevirtual m_6596_ : ()V
    //   240: goto -> 319
    //   243: aload #10
    //   245: instanceof net/minecraft/world/entity/LivingEntity
    //   248: ifeq -> 319
    //   251: aload #10
    //   253: checkcast net/minecraft/world/entity/LivingEntity
    //   256: astore #12
    //   258: aload #12
    //   260: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   263: aload_0
    //   264: instanceof net/minecraft/world/entity/TamableAnimal
    //   267: ifeq -> 284
    //   270: aload_0
    //   271: checkcast net/minecraft/world/entity/TamableAnimal
    //   274: astore #14
    //   276: aload #14
    //   278: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   281: goto -> 285
    //   284: aconst_null
    //   285: astore #15
    //   287: aload #15
    //   289: instanceof net/minecraft/world/entity/LivingEntity
    //   292: ifeq -> 313
    //   295: aload #15
    //   297: checkcast net/minecraft/world/entity/LivingEntity
    //   300: astore #13
    //   302: aload #13
    //   304: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   307: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   310: goto -> 316
    //   313: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   316: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   319: aload_0
    //   320: astore #10
    //   322: aload #10
    //   324: instanceof net/minecraft/world/entity/player/Player
    //   327: ifeq -> 414
    //   330: aload #10
    //   332: checkcast net/minecraft/world/entity/player/Player
    //   335: astore #11
    //   337: aload #11
    //   339: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   342: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   345: iconst_2
    //   346: aload_0
    //   347: instanceof net/minecraft/world/entity/TamableAnimal
    //   350: ifeq -> 367
    //   353: aload_0
    //   354: checkcast net/minecraft/world/entity/TamableAnimal
    //   357: astore #14
    //   359: aload #14
    //   361: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   364: goto -> 368
    //   367: aconst_null
    //   368: astore #15
    //   370: aload #15
    //   372: instanceof net/minecraft/world/entity/LivingEntity
    //   375: ifeq -> 396
    //   378: aload #15
    //   380: checkcast net/minecraft/world/entity/LivingEntity
    //   383: astore #13
    //   385: aload #13
    //   387: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
    //   390: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   393: goto -> 399
    //   396: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   399: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   402: pop
    //   403: aload #11
    //   405: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   408: invokevirtual m_6596_ : ()V
    //   411: goto -> 490
    //   414: aload #10
    //   416: instanceof net/minecraft/world/entity/LivingEntity
    //   419: ifeq -> 490
    //   422: aload #10
    //   424: checkcast net/minecraft/world/entity/LivingEntity
    //   427: astore #12
    //   429: aload #12
    //   431: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
    //   434: aload_0
    //   435: instanceof net/minecraft/world/entity/TamableAnimal
    //   438: ifeq -> 455
    //   441: aload_0
    //   442: checkcast net/minecraft/world/entity/TamableAnimal
    //   445: astore #14
    //   447: aload #14
    //   449: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   452: goto -> 456
    //   455: aconst_null
    //   456: astore #15
    //   458: aload #15
    //   460: instanceof net/minecraft/world/entity/LivingEntity
    //   463: ifeq -> 484
    //   466: aload #15
    //   468: checkcast net/minecraft/world/entity/LivingEntity
    //   471: astore #13
    //   473: aload #13
    //   475: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
    //   478: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   481: goto -> 487
    //   484: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   487: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   490: aload_0
    //   491: astore #10
    //   493: aload #10
    //   495: instanceof net/minecraft/world/entity/player/Player
    //   498: ifeq -> 585
    //   501: aload #10
    //   503: checkcast net/minecraft/world/entity/player/Player
    //   506: astore #11
    //   508: aload #11
    //   510: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   513: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   516: iconst_1
    //   517: aload_0
    //   518: instanceof net/minecraft/world/entity/TamableAnimal
    //   521: ifeq -> 538
    //   524: aload_0
    //   525: checkcast net/minecraft/world/entity/TamableAnimal
    //   528: astore #14
    //   530: aload #14
    //   532: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   535: goto -> 539
    //   538: aconst_null
    //   539: astore #15
    //   541: aload #15
    //   543: instanceof net/minecraft/world/entity/LivingEntity
    //   546: ifeq -> 567
    //   549: aload #15
    //   551: checkcast net/minecraft/world/entity/LivingEntity
    //   554: astore #13
    //   556: aload #13
    //   558: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
    //   561: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   564: goto -> 570
    //   567: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   570: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   573: pop
    //   574: aload #11
    //   576: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   579: invokevirtual m_6596_ : ()V
    //   582: goto -> 661
    //   585: aload #10
    //   587: instanceof net/minecraft/world/entity/LivingEntity
    //   590: ifeq -> 661
    //   593: aload #10
    //   595: checkcast net/minecraft/world/entity/LivingEntity
    //   598: astore #12
    //   600: aload #12
    //   602: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
    //   605: aload_0
    //   606: instanceof net/minecraft/world/entity/TamableAnimal
    //   609: ifeq -> 626
    //   612: aload_0
    //   613: checkcast net/minecraft/world/entity/TamableAnimal
    //   616: astore #14
    //   618: aload #14
    //   620: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   623: goto -> 627
    //   626: aconst_null
    //   627: astore #15
    //   629: aload #15
    //   631: instanceof net/minecraft/world/entity/LivingEntity
    //   634: ifeq -> 655
    //   637: aload #15
    //   639: checkcast net/minecraft/world/entity/LivingEntity
    //   642: astore #13
    //   644: aload #13
    //   646: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
    //   649: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   652: goto -> 658
    //   655: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   658: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   661: aload_0
    //   662: astore #10
    //   664: aload #10
    //   666: instanceof net/minecraft/world/entity/player/Player
    //   669: ifeq -> 756
    //   672: aload #10
    //   674: checkcast net/minecraft/world/entity/player/Player
    //   677: astore #11
    //   679: aload #11
    //   681: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   684: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   687: iconst_0
    //   688: aload_0
    //   689: instanceof net/minecraft/world/entity/TamableAnimal
    //   692: ifeq -> 709
    //   695: aload_0
    //   696: checkcast net/minecraft/world/entity/TamableAnimal
    //   699: astore #14
    //   701: aload #14
    //   703: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   706: goto -> 710
    //   709: aconst_null
    //   710: astore #15
    //   712: aload #15
    //   714: instanceof net/minecraft/world/entity/LivingEntity
    //   717: ifeq -> 738
    //   720: aload #15
    //   722: checkcast net/minecraft/world/entity/LivingEntity
    //   725: astore #13
    //   727: aload #13
    //   729: getstatic net/minecraft/world/entity/EquipmentSlot.FEET : Lnet/minecraft/world/entity/EquipmentSlot;
    //   732: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   735: goto -> 741
    //   738: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   741: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   744: pop
    //   745: aload #11
    //   747: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   750: invokevirtual m_6596_ : ()V
    //   753: goto -> 832
    //   756: aload #10
    //   758: instanceof net/minecraft/world/entity/LivingEntity
    //   761: ifeq -> 832
    //   764: aload #10
    //   766: checkcast net/minecraft/world/entity/LivingEntity
    //   769: astore #12
    //   771: aload #12
    //   773: getstatic net/minecraft/world/entity/EquipmentSlot.FEET : Lnet/minecraft/world/entity/EquipmentSlot;
    //   776: aload_0
    //   777: instanceof net/minecraft/world/entity/TamableAnimal
    //   780: ifeq -> 797
    //   783: aload_0
    //   784: checkcast net/minecraft/world/entity/TamableAnimal
    //   787: astore #14
    //   789: aload #14
    //   791: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   794: goto -> 798
    //   797: aconst_null
    //   798: astore #15
    //   800: aload #15
    //   802: instanceof net/minecraft/world/entity/LivingEntity
    //   805: ifeq -> 826
    //   808: aload #15
    //   810: checkcast net/minecraft/world/entity/LivingEntity
    //   813: astore #13
    //   815: aload #13
    //   817: getstatic net/minecraft/world/entity/EquipmentSlot.FEET : Lnet/minecraft/world/entity/EquipmentSlot;
    //   820: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   823: goto -> 829
    //   826: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   829: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   832: aload_0
    //   833: instanceof net/minecraft/world/entity/LivingEntity
    //   836: ifeq -> 991
    //   839: aload_0
    //   840: checkcast net/minecraft/world/entity/LivingEntity
    //   843: astore #10
    //   845: aload_0
    //   846: instanceof net/minecraft/world/entity/TamableAnimal
    //   849: ifeq -> 866
    //   852: aload_0
    //   853: checkcast net/minecraft/world/entity/TamableAnimal
    //   856: astore #13
    //   858: aload #13
    //   860: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   863: goto -> 867
    //   866: aconst_null
    //   867: astore #14
    //   869: aload #14
    //   871: instanceof net/minecraft/world/entity/LivingEntity
    //   874: ifeq -> 892
    //   877: aload #14
    //   879: checkcast net/minecraft/world/entity/LivingEntity
    //   882: astore #12
    //   884: aload #12
    //   886: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   889: goto -> 895
    //   892: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   895: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   898: astore #11
    //   900: aload #11
    //   902: aload_0
    //   903: instanceof net/minecraft/world/entity/TamableAnimal
    //   906: ifeq -> 923
    //   909: aload_0
    //   910: checkcast net/minecraft/world/entity/TamableAnimal
    //   913: astore #13
    //   915: aload #13
    //   917: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   920: goto -> 924
    //   923: aconst_null
    //   924: astore #14
    //   926: aload #14
    //   928: instanceof net/minecraft/world/entity/LivingEntity
    //   931: ifeq -> 949
    //   934: aload #14
    //   936: checkcast net/minecraft/world/entity/LivingEntity
    //   939: astore #12
    //   941: aload #12
    //   943: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   946: goto -> 952
    //   949: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   952: invokevirtual m_41613_ : ()I
    //   955: invokevirtual m_41764_ : (I)V
    //   958: aload #10
    //   960: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   963: aload #11
    //   965: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   968: aload #10
    //   970: instanceof net/minecraft/world/entity/player/Player
    //   973: ifeq -> 991
    //   976: aload #10
    //   978: checkcast net/minecraft/world/entity/player/Player
    //   981: astore #12
    //   983: aload #12
    //   985: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   988: invokevirtual m_6596_ : ()V
    //   991: aload_0
    //   992: instanceof net/minecraft/world/entity/LivingEntity
    //   995: ifeq -> 1150
    //   998: aload_0
    //   999: checkcast net/minecraft/world/entity/LivingEntity
    //   1002: astore #10
    //   1004: aload_0
    //   1005: instanceof net/minecraft/world/entity/TamableAnimal
    //   1008: ifeq -> 1025
    //   1011: aload_0
    //   1012: checkcast net/minecraft/world/entity/TamableAnimal
    //   1015: astore #13
    //   1017: aload #13
    //   1019: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1022: goto -> 1026
    //   1025: aconst_null
    //   1026: astore #14
    //   1028: aload #14
    //   1030: instanceof net/minecraft/world/entity/LivingEntity
    //   1033: ifeq -> 1051
    //   1036: aload #14
    //   1038: checkcast net/minecraft/world/entity/LivingEntity
    //   1041: astore #12
    //   1043: aload #12
    //   1045: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1048: goto -> 1054
    //   1051: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1054: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1057: astore #11
    //   1059: aload #11
    //   1061: aload_0
    //   1062: instanceof net/minecraft/world/entity/TamableAnimal
    //   1065: ifeq -> 1082
    //   1068: aload_0
    //   1069: checkcast net/minecraft/world/entity/TamableAnimal
    //   1072: astore #13
    //   1074: aload #13
    //   1076: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1079: goto -> 1083
    //   1082: aconst_null
    //   1083: astore #14
    //   1085: aload #14
    //   1087: instanceof net/minecraft/world/entity/LivingEntity
    //   1090: ifeq -> 1108
    //   1093: aload #14
    //   1095: checkcast net/minecraft/world/entity/LivingEntity
    //   1098: astore #12
    //   1100: aload #12
    //   1102: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1105: goto -> 1111
    //   1108: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1111: invokevirtual m_41613_ : ()I
    //   1114: invokevirtual m_41764_ : (I)V
    //   1117: aload #10
    //   1119: getstatic net/minecraft/world/InteractionHand.OFF_HAND : Lnet/minecraft/world/InteractionHand;
    //   1122: aload #11
    //   1124: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   1127: aload #10
    //   1129: instanceof net/minecraft/world/entity/player/Player
    //   1132: ifeq -> 1150
    //   1135: aload #10
    //   1137: checkcast net/minecraft/world/entity/player/Player
    //   1140: astore #12
    //   1142: aload #12
    //   1144: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1147: invokevirtual m_6596_ : ()V
    //   1150: aload_0
    //   1151: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1154: ldc 'PRESS_Z'
    //   1156: aload_0
    //   1157: instanceof net/minecraft/world/entity/TamableAnimal
    //   1160: ifeq -> 1177
    //   1163: aload_0
    //   1164: checkcast net/minecraft/world/entity/TamableAnimal
    //   1167: astore #10
    //   1169: aload #10
    //   1171: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1174: goto -> 1178
    //   1177: aconst_null
    //   1178: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1181: ldc 'PRESS_Z'
    //   1183: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1186: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1189: aload_0
    //   1190: instanceof net/minecraft/world/entity/TamableAnimal
    //   1193: ifeq -> 1210
    //   1196: aload_0
    //   1197: checkcast net/minecraft/world/entity/TamableAnimal
    //   1200: astore #10
    //   1202: aload #10
    //   1204: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1207: goto -> 1211
    //   1210: aconst_null
    //   1211: astore #12
    //   1213: aload #12
    //   1215: instanceof net/minecraft/world/entity/LivingEntity
    //   1218: ifeq -> 1523
    //   1221: aload #12
    //   1223: checkcast net/minecraft/world/entity/LivingEntity
    //   1226: astore #11
    //   1228: aload #11
    //   1230: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1233: invokevirtual get : ()Ljava/lang/Object;
    //   1236: checkcast net/minecraft/world/effect/MobEffect
    //   1239: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1242: ifeq -> 1523
    //   1245: aload_0
    //   1246: instanceof net/minecraft/world/entity/LivingEntity
    //   1249: ifeq -> 1275
    //   1252: aload_0
    //   1253: checkcast net/minecraft/world/entity/LivingEntity
    //   1256: astore #12
    //   1258: aload #12
    //   1260: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1263: invokevirtual get : ()Ljava/lang/Object;
    //   1266: checkcast net/minecraft/world/effect/MobEffect
    //   1269: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1272: ifne -> 1581
    //   1275: aload_0
    //   1276: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1279: ldc 'skill'
    //   1281: aload_0
    //   1282: instanceof net/minecraft/world/entity/TamableAnimal
    //   1285: ifeq -> 1302
    //   1288: aload_0
    //   1289: checkcast net/minecraft/world/entity/TamableAnimal
    //   1292: astore #13
    //   1294: aload #13
    //   1296: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1299: goto -> 1303
    //   1302: aconst_null
    //   1303: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1306: ldc 'skill'
    //   1308: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1311: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1314: aload_0
    //   1315: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1318: aload_0
    //   1319: instanceof net/minecraft/world/entity/LivingEntity
    //   1322: ifeq -> 1520
    //   1325: aload_0
    //   1326: checkcast net/minecraft/world/entity/LivingEntity
    //   1329: astore #13
    //   1331: aload #13
    //   1333: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1336: invokevirtual m_5776_ : ()Z
    //   1339: ifne -> 1520
    //   1342: aload #13
    //   1344: new net/minecraft/world/effect/MobEffectInstance
    //   1347: dup
    //   1348: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1351: invokevirtual get : ()Ljava/lang/Object;
    //   1354: checkcast net/minecraft/world/effect/MobEffect
    //   1357: aload_0
    //   1358: instanceof net/minecraft/world/entity/TamableAnimal
    //   1361: ifeq -> 1378
    //   1364: aload_0
    //   1365: checkcast net/minecraft/world/entity/TamableAnimal
    //   1368: astore #14
    //   1370: aload #14
    //   1372: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1375: goto -> 1379
    //   1378: aconst_null
    //   1379: astore #18
    //   1381: aload #18
    //   1383: instanceof net/minecraft/world/entity/LivingEntity
    //   1386: ifeq -> 1433
    //   1389: aload #18
    //   1391: checkcast net/minecraft/world/entity/LivingEntity
    //   1394: astore #15
    //   1396: aload #15
    //   1398: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1401: invokevirtual get : ()Ljava/lang/Object;
    //   1404: checkcast net/minecraft/world/effect/MobEffect
    //   1407: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1410: ifeq -> 1433
    //   1413: aload #15
    //   1415: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1418: invokevirtual get : ()Ljava/lang/Object;
    //   1421: checkcast net/minecraft/world/effect/MobEffect
    //   1424: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1427: invokevirtual m_19557_ : ()I
    //   1430: goto -> 1434
    //   1433: iconst_0
    //   1434: aload_0
    //   1435: instanceof net/minecraft/world/entity/TamableAnimal
    //   1438: ifeq -> 1455
    //   1441: aload_0
    //   1442: checkcast net/minecraft/world/entity/TamableAnimal
    //   1445: astore #16
    //   1447: aload #16
    //   1449: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1452: goto -> 1456
    //   1455: aconst_null
    //   1456: astore #18
    //   1458: aload #18
    //   1460: instanceof net/minecraft/world/entity/LivingEntity
    //   1463: ifeq -> 1510
    //   1466: aload #18
    //   1468: checkcast net/minecraft/world/entity/LivingEntity
    //   1471: astore #17
    //   1473: aload #17
    //   1475: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1478: invokevirtual get : ()Ljava/lang/Object;
    //   1481: checkcast net/minecraft/world/effect/MobEffect
    //   1484: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1487: ifeq -> 1510
    //   1490: aload #17
    //   1492: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1495: invokevirtual get : ()Ljava/lang/Object;
    //   1498: checkcast net/minecraft/world/effect/MobEffect
    //   1501: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1504: invokevirtual m_19564_ : ()I
    //   1507: goto -> 1511
    //   1510: iconst_0
    //   1511: iconst_0
    //   1512: iconst_0
    //   1513: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1516: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1519: pop
    //   1520: goto -> 1581
    //   1523: aload_0
    //   1524: instanceof net/minecraft/world/entity/LivingEntity
    //   1527: ifeq -> 1581
    //   1530: aload_0
    //   1531: checkcast net/minecraft/world/entity/LivingEntity
    //   1534: astore #12
    //   1536: aload #12
    //   1538: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1541: invokevirtual get : ()Ljava/lang/Object;
    //   1544: checkcast net/minecraft/world/effect/MobEffect
    //   1547: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1550: ifeq -> 1581
    //   1553: aload_0
    //   1554: instanceof net/minecraft/world/entity/LivingEntity
    //   1557: ifeq -> 1581
    //   1560: aload_0
    //   1561: checkcast net/minecraft/world/entity/LivingEntity
    //   1564: astore #13
    //   1566: aload #13
    //   1568: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1571: invokevirtual get : ()Ljava/lang/Object;
    //   1574: checkcast net/minecraft/world/effect/MobEffect
    //   1577: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1580: pop
    //   1581: aload_0
    //   1582: instanceof net/minecraft/world/entity/TamableAnimal
    //   1585: ifeq -> 1602
    //   1588: aload_0
    //   1589: checkcast net/minecraft/world/entity/TamableAnimal
    //   1592: astore #10
    //   1594: aload #10
    //   1596: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1599: goto -> 1603
    //   1602: aconst_null
    //   1603: astore #12
    //   1605: aload #12
    //   1607: instanceof net/minecraft/world/entity/LivingEntity
    //   1610: ifeq -> 1872
    //   1613: aload #12
    //   1615: checkcast net/minecraft/world/entity/LivingEntity
    //   1618: astore #11
    //   1620: aload #11
    //   1622: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1625: invokevirtual get : ()Ljava/lang/Object;
    //   1628: checkcast net/minecraft/world/effect/MobEffect
    //   1631: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1634: ifeq -> 1872
    //   1637: aload_0
    //   1638: instanceof net/minecraft/world/entity/LivingEntity
    //   1641: ifeq -> 1667
    //   1644: aload_0
    //   1645: checkcast net/minecraft/world/entity/LivingEntity
    //   1648: astore #12
    //   1650: aload #12
    //   1652: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1655: invokevirtual get : ()Ljava/lang/Object;
    //   1658: checkcast net/minecraft/world/effect/MobEffect
    //   1661: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1664: ifne -> 1930
    //   1667: aload_0
    //   1668: instanceof net/minecraft/world/entity/LivingEntity
    //   1671: ifeq -> 1869
    //   1674: aload_0
    //   1675: checkcast net/minecraft/world/entity/LivingEntity
    //   1678: astore #13
    //   1680: aload #13
    //   1682: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1685: invokevirtual m_5776_ : ()Z
    //   1688: ifne -> 1869
    //   1691: aload #13
    //   1693: new net/minecraft/world/effect/MobEffectInstance
    //   1696: dup
    //   1697: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1700: invokevirtual get : ()Ljava/lang/Object;
    //   1703: checkcast net/minecraft/world/effect/MobEffect
    //   1706: aload_0
    //   1707: instanceof net/minecraft/world/entity/TamableAnimal
    //   1710: ifeq -> 1727
    //   1713: aload_0
    //   1714: checkcast net/minecraft/world/entity/TamableAnimal
    //   1717: astore #14
    //   1719: aload #14
    //   1721: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1724: goto -> 1728
    //   1727: aconst_null
    //   1728: astore #18
    //   1730: aload #18
    //   1732: instanceof net/minecraft/world/entity/LivingEntity
    //   1735: ifeq -> 1782
    //   1738: aload #18
    //   1740: checkcast net/minecraft/world/entity/LivingEntity
    //   1743: astore #15
    //   1745: aload #15
    //   1747: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1750: invokevirtual get : ()Ljava/lang/Object;
    //   1753: checkcast net/minecraft/world/effect/MobEffect
    //   1756: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1759: ifeq -> 1782
    //   1762: aload #15
    //   1764: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1767: invokevirtual get : ()Ljava/lang/Object;
    //   1770: checkcast net/minecraft/world/effect/MobEffect
    //   1773: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1776: invokevirtual m_19557_ : ()I
    //   1779: goto -> 1783
    //   1782: iconst_0
    //   1783: aload_0
    //   1784: instanceof net/minecraft/world/entity/TamableAnimal
    //   1787: ifeq -> 1804
    //   1790: aload_0
    //   1791: checkcast net/minecraft/world/entity/TamableAnimal
    //   1794: astore #16
    //   1796: aload #16
    //   1798: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1801: goto -> 1805
    //   1804: aconst_null
    //   1805: astore #18
    //   1807: aload #18
    //   1809: instanceof net/minecraft/world/entity/LivingEntity
    //   1812: ifeq -> 1859
    //   1815: aload #18
    //   1817: checkcast net/minecraft/world/entity/LivingEntity
    //   1820: astore #17
    //   1822: aload #17
    //   1824: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1827: invokevirtual get : ()Ljava/lang/Object;
    //   1830: checkcast net/minecraft/world/effect/MobEffect
    //   1833: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1836: ifeq -> 1859
    //   1839: aload #17
    //   1841: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1844: invokevirtual get : ()Ljava/lang/Object;
    //   1847: checkcast net/minecraft/world/effect/MobEffect
    //   1850: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1853: invokevirtual m_19564_ : ()I
    //   1856: goto -> 1860
    //   1859: iconst_0
    //   1860: iconst_0
    //   1861: iconst_0
    //   1862: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1865: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1868: pop
    //   1869: goto -> 1930
    //   1872: aload_0
    //   1873: instanceof net/minecraft/world/entity/LivingEntity
    //   1876: ifeq -> 1930
    //   1879: aload_0
    //   1880: checkcast net/minecraft/world/entity/LivingEntity
    //   1883: astore #12
    //   1885: aload #12
    //   1887: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1890: invokevirtual get : ()Ljava/lang/Object;
    //   1893: checkcast net/minecraft/world/effect/MobEffect
    //   1896: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1899: ifeq -> 1930
    //   1902: aload_0
    //   1903: instanceof net/minecraft/world/entity/LivingEntity
    //   1906: ifeq -> 1930
    //   1909: aload_0
    //   1910: checkcast net/minecraft/world/entity/LivingEntity
    //   1913: astore #13
    //   1915: aload #13
    //   1917: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1920: invokevirtual get : ()Ljava/lang/Object;
    //   1923: checkcast net/minecraft/world/effect/MobEffect
    //   1926: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1929: pop
    //   1930: aload_0
    //   1931: instanceof net/minecraft/world/entity/TamableAnimal
    //   1934: ifeq -> 1951
    //   1937: aload_0
    //   1938: checkcast net/minecraft/world/entity/TamableAnimal
    //   1941: astore #10
    //   1943: aload #10
    //   1945: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1948: goto -> 1952
    //   1951: aconst_null
    //   1952: astore #12
    //   1954: aload #12
    //   1956: instanceof net/minecraft/world/entity/LivingEntity
    //   1959: ifeq -> 2221
    //   1962: aload #12
    //   1964: checkcast net/minecraft/world/entity/LivingEntity
    //   1967: astore #11
    //   1969: aload #11
    //   1971: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   1974: invokevirtual get : ()Ljava/lang/Object;
    //   1977: checkcast net/minecraft/world/effect/MobEffect
    //   1980: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1983: ifeq -> 2221
    //   1986: aload_0
    //   1987: instanceof net/minecraft/world/entity/LivingEntity
    //   1990: ifeq -> 2016
    //   1993: aload_0
    //   1994: checkcast net/minecraft/world/entity/LivingEntity
    //   1997: astore #12
    //   1999: aload #12
    //   2001: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   2004: invokevirtual get : ()Ljava/lang/Object;
    //   2007: checkcast net/minecraft/world/effect/MobEffect
    //   2010: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2013: ifne -> 2279
    //   2016: aload_0
    //   2017: instanceof net/minecraft/world/entity/LivingEntity
    //   2020: ifeq -> 2218
    //   2023: aload_0
    //   2024: checkcast net/minecraft/world/entity/LivingEntity
    //   2027: astore #13
    //   2029: aload #13
    //   2031: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2034: invokevirtual m_5776_ : ()Z
    //   2037: ifne -> 2218
    //   2040: aload #13
    //   2042: new net/minecraft/world/effect/MobEffectInstance
    //   2045: dup
    //   2046: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   2049: invokevirtual get : ()Ljava/lang/Object;
    //   2052: checkcast net/minecraft/world/effect/MobEffect
    //   2055: aload_0
    //   2056: instanceof net/minecraft/world/entity/TamableAnimal
    //   2059: ifeq -> 2076
    //   2062: aload_0
    //   2063: checkcast net/minecraft/world/entity/TamableAnimal
    //   2066: astore #14
    //   2068: aload #14
    //   2070: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2073: goto -> 2077
    //   2076: aconst_null
    //   2077: astore #18
    //   2079: aload #18
    //   2081: instanceof net/minecraft/world/entity/LivingEntity
    //   2084: ifeq -> 2131
    //   2087: aload #18
    //   2089: checkcast net/minecraft/world/entity/LivingEntity
    //   2092: astore #15
    //   2094: aload #15
    //   2096: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   2099: invokevirtual get : ()Ljava/lang/Object;
    //   2102: checkcast net/minecraft/world/effect/MobEffect
    //   2105: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2108: ifeq -> 2131
    //   2111: aload #15
    //   2113: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   2116: invokevirtual get : ()Ljava/lang/Object;
    //   2119: checkcast net/minecraft/world/effect/MobEffect
    //   2122: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2125: invokevirtual m_19557_ : ()I
    //   2128: goto -> 2132
    //   2131: iconst_0
    //   2132: aload_0
    //   2133: instanceof net/minecraft/world/entity/TamableAnimal
    //   2136: ifeq -> 2153
    //   2139: aload_0
    //   2140: checkcast net/minecraft/world/entity/TamableAnimal
    //   2143: astore #16
    //   2145: aload #16
    //   2147: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2150: goto -> 2154
    //   2153: aconst_null
    //   2154: astore #18
    //   2156: aload #18
    //   2158: instanceof net/minecraft/world/entity/LivingEntity
    //   2161: ifeq -> 2208
    //   2164: aload #18
    //   2166: checkcast net/minecraft/world/entity/LivingEntity
    //   2169: astore #17
    //   2171: aload #17
    //   2173: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   2176: invokevirtual get : ()Ljava/lang/Object;
    //   2179: checkcast net/minecraft/world/effect/MobEffect
    //   2182: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2185: ifeq -> 2208
    //   2188: aload #17
    //   2190: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   2193: invokevirtual get : ()Ljava/lang/Object;
    //   2196: checkcast net/minecraft/world/effect/MobEffect
    //   2199: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2202: invokevirtual m_19564_ : ()I
    //   2205: goto -> 2209
    //   2208: iconst_0
    //   2209: iconst_0
    //   2210: iconst_0
    //   2211: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2214: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2217: pop
    //   2218: goto -> 2279
    //   2221: aload_0
    //   2222: instanceof net/minecraft/world/entity/LivingEntity
    //   2225: ifeq -> 2279
    //   2228: aload_0
    //   2229: checkcast net/minecraft/world/entity/LivingEntity
    //   2232: astore #12
    //   2234: aload #12
    //   2236: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   2239: invokevirtual get : ()Ljava/lang/Object;
    //   2242: checkcast net/minecraft/world/effect/MobEffect
    //   2245: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2248: ifeq -> 2279
    //   2251: aload_0
    //   2252: instanceof net/minecraft/world/entity/LivingEntity
    //   2255: ifeq -> 2279
    //   2258: aload_0
    //   2259: checkcast net/minecraft/world/entity/LivingEntity
    //   2262: astore #13
    //   2264: aload #13
    //   2266: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   2269: invokevirtual get : ()Ljava/lang/Object;
    //   2272: checkcast net/minecraft/world/effect/MobEffect
    //   2275: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2278: pop
    //   2279: aload_0
    //   2280: instanceof net/minecraft/world/entity/LivingEntity
    //   2283: ifeq -> 2451
    //   2286: aload_0
    //   2287: checkcast net/minecraft/world/entity/LivingEntity
    //   2290: astore #10
    //   2292: aload #10
    //   2294: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2297: invokevirtual m_5776_ : ()Z
    //   2300: ifne -> 2451
    //   2303: aload #10
    //   2305: new net/minecraft/world/effect/MobEffectInstance
    //   2308: dup
    //   2309: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2312: aload_0
    //   2313: instanceof net/minecraft/world/entity/TamableAnimal
    //   2316: ifeq -> 2333
    //   2319: aload_0
    //   2320: checkcast net/minecraft/world/entity/TamableAnimal
    //   2323: astore #11
    //   2325: aload #11
    //   2327: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2330: goto -> 2334
    //   2333: aconst_null
    //   2334: astore #15
    //   2336: aload #15
    //   2338: instanceof net/minecraft/world/entity/LivingEntity
    //   2341: ifeq -> 2376
    //   2344: aload #15
    //   2346: checkcast net/minecraft/world/entity/LivingEntity
    //   2349: astore #12
    //   2351: aload #12
    //   2353: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2356: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2359: ifeq -> 2376
    //   2362: aload #12
    //   2364: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2367: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2370: invokevirtual m_19557_ : ()I
    //   2373: goto -> 2377
    //   2376: iconst_0
    //   2377: aload_0
    //   2378: instanceof net/minecraft/world/entity/TamableAnimal
    //   2381: ifeq -> 2398
    //   2384: aload_0
    //   2385: checkcast net/minecraft/world/entity/TamableAnimal
    //   2388: astore #13
    //   2390: aload #13
    //   2392: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2395: goto -> 2399
    //   2398: aconst_null
    //   2399: astore #15
    //   2401: aload #15
    //   2403: instanceof net/minecraft/world/entity/LivingEntity
    //   2406: ifeq -> 2441
    //   2409: aload #15
    //   2411: checkcast net/minecraft/world/entity/LivingEntity
    //   2414: astore #14
    //   2416: aload #14
    //   2418: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2421: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2424: ifeq -> 2441
    //   2427: aload #14
    //   2429: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2432: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2435: invokevirtual m_19564_ : ()I
    //   2438: goto -> 2442
    //   2441: iconst_0
    //   2442: iconst_0
    //   2443: iconst_0
    //   2444: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2447: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2450: pop
    //   2451: aload_0
    //   2452: instanceof net/minecraft/world/entity/LivingEntity
    //   2455: ifeq -> 2623
    //   2458: aload_0
    //   2459: checkcast net/minecraft/world/entity/LivingEntity
    //   2462: astore #10
    //   2464: aload #10
    //   2466: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2469: invokevirtual m_5776_ : ()Z
    //   2472: ifne -> 2623
    //   2475: aload #10
    //   2477: new net/minecraft/world/effect/MobEffectInstance
    //   2480: dup
    //   2481: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2484: aload_0
    //   2485: instanceof net/minecraft/world/entity/TamableAnimal
    //   2488: ifeq -> 2505
    //   2491: aload_0
    //   2492: checkcast net/minecraft/world/entity/TamableAnimal
    //   2495: astore #11
    //   2497: aload #11
    //   2499: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2502: goto -> 2506
    //   2505: aconst_null
    //   2506: astore #15
    //   2508: aload #15
    //   2510: instanceof net/minecraft/world/entity/LivingEntity
    //   2513: ifeq -> 2548
    //   2516: aload #15
    //   2518: checkcast net/minecraft/world/entity/LivingEntity
    //   2521: astore #12
    //   2523: aload #12
    //   2525: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2528: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2531: ifeq -> 2548
    //   2534: aload #12
    //   2536: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2539: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2542: invokevirtual m_19557_ : ()I
    //   2545: goto -> 2549
    //   2548: iconst_0
    //   2549: aload_0
    //   2550: instanceof net/minecraft/world/entity/TamableAnimal
    //   2553: ifeq -> 2570
    //   2556: aload_0
    //   2557: checkcast net/minecraft/world/entity/TamableAnimal
    //   2560: astore #13
    //   2562: aload #13
    //   2564: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2567: goto -> 2571
    //   2570: aconst_null
    //   2571: astore #15
    //   2573: aload #15
    //   2575: instanceof net/minecraft/world/entity/LivingEntity
    //   2578: ifeq -> 2613
    //   2581: aload #15
    //   2583: checkcast net/minecraft/world/entity/LivingEntity
    //   2586: astore #14
    //   2588: aload #14
    //   2590: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2593: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2596: ifeq -> 2613
    //   2599: aload #14
    //   2601: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2604: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2607: invokevirtual m_19564_ : ()I
    //   2610: goto -> 2614
    //   2613: iconst_0
    //   2614: iconst_0
    //   2615: iconst_0
    //   2616: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2619: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2622: pop
    //   2623: aload_0
    //   2624: instanceof net/minecraft/world/entity/LivingEntity
    //   2627: ifeq -> 2795
    //   2630: aload_0
    //   2631: checkcast net/minecraft/world/entity/LivingEntity
    //   2634: astore #10
    //   2636: aload #10
    //   2638: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2641: invokevirtual m_5776_ : ()Z
    //   2644: ifne -> 2795
    //   2647: aload #10
    //   2649: new net/minecraft/world/effect/MobEffectInstance
    //   2652: dup
    //   2653: getstatic net/minecraft/world/effect/MobEffects.f_19603_ : Lnet/minecraft/world/effect/MobEffect;
    //   2656: aload_0
    //   2657: instanceof net/minecraft/world/entity/TamableAnimal
    //   2660: ifeq -> 2677
    //   2663: aload_0
    //   2664: checkcast net/minecraft/world/entity/TamableAnimal
    //   2667: astore #11
    //   2669: aload #11
    //   2671: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2674: goto -> 2678
    //   2677: aconst_null
    //   2678: astore #15
    //   2680: aload #15
    //   2682: instanceof net/minecraft/world/entity/LivingEntity
    //   2685: ifeq -> 2720
    //   2688: aload #15
    //   2690: checkcast net/minecraft/world/entity/LivingEntity
    //   2693: astore #12
    //   2695: aload #12
    //   2697: getstatic net/minecraft/world/effect/MobEffects.f_19603_ : Lnet/minecraft/world/effect/MobEffect;
    //   2700: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2703: ifeq -> 2720
    //   2706: aload #12
    //   2708: getstatic net/minecraft/world/effect/MobEffects.f_19603_ : Lnet/minecraft/world/effect/MobEffect;
    //   2711: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2714: invokevirtual m_19557_ : ()I
    //   2717: goto -> 2721
    //   2720: iconst_0
    //   2721: aload_0
    //   2722: instanceof net/minecraft/world/entity/TamableAnimal
    //   2725: ifeq -> 2742
    //   2728: aload_0
    //   2729: checkcast net/minecraft/world/entity/TamableAnimal
    //   2732: astore #13
    //   2734: aload #13
    //   2736: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2739: goto -> 2743
    //   2742: aconst_null
    //   2743: astore #15
    //   2745: aload #15
    //   2747: instanceof net/minecraft/world/entity/LivingEntity
    //   2750: ifeq -> 2785
    //   2753: aload #15
    //   2755: checkcast net/minecraft/world/entity/LivingEntity
    //   2758: astore #14
    //   2760: aload #14
    //   2762: getstatic net/minecraft/world/effect/MobEffects.f_19603_ : Lnet/minecraft/world/effect/MobEffect;
    //   2765: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2768: ifeq -> 2785
    //   2771: aload #14
    //   2773: getstatic net/minecraft/world/effect/MobEffects.f_19603_ : Lnet/minecraft/world/effect/MobEffect;
    //   2776: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2779: invokevirtual m_19564_ : ()I
    //   2782: goto -> 2786
    //   2785: iconst_0
    //   2786: iconst_0
    //   2787: iconst_0
    //   2788: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2791: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2794: pop
    //   2795: aload_0
    //   2796: astore #10
    //   2798: aload #10
    //   2800: aload_0
    //   2801: instanceof net/minecraft/world/entity/TamableAnimal
    //   2804: ifeq -> 2821
    //   2807: aload_0
    //   2808: checkcast net/minecraft/world/entity/TamableAnimal
    //   2811: astore #11
    //   2813: aload #11
    //   2815: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2818: goto -> 2822
    //   2821: aconst_null
    //   2822: invokevirtual m_146908_ : ()F
    //   2825: invokevirtual m_146922_ : (F)V
    //   2828: aload #10
    //   2830: aload_0
    //   2831: instanceof net/minecraft/world/entity/TamableAnimal
    //   2834: ifeq -> 2851
    //   2837: aload_0
    //   2838: checkcast net/minecraft/world/entity/TamableAnimal
    //   2841: astore #11
    //   2843: aload #11
    //   2845: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2848: goto -> 2852
    //   2851: aconst_null
    //   2852: invokevirtual m_146909_ : ()F
    //   2855: invokevirtual m_146926_ : (F)V
    //   2858: aload #10
    //   2860: aload #10
    //   2862: invokevirtual m_146908_ : ()F
    //   2865: invokevirtual m_5618_ : (F)V
    //   2868: aload #10
    //   2870: aload #10
    //   2872: invokevirtual m_146908_ : ()F
    //   2875: invokevirtual m_5616_ : (F)V
    //   2878: aload #10
    //   2880: aload #10
    //   2882: invokevirtual m_146908_ : ()F
    //   2885: putfield f_19859_ : F
    //   2888: aload #10
    //   2890: aload #10
    //   2892: invokevirtual m_146909_ : ()F
    //   2895: putfield f_19860_ : F
    //   2898: aload #10
    //   2900: instanceof net/minecraft/world/entity/LivingEntity
    //   2903: ifeq -> 2933
    //   2906: aload #10
    //   2908: checkcast net/minecraft/world/entity/LivingEntity
    //   2911: astore #11
    //   2913: aload #11
    //   2915: aload #11
    //   2917: invokevirtual m_146908_ : ()F
    //   2920: putfield f_20884_ : F
    //   2923: aload #11
    //   2925: aload #11
    //   2927: invokevirtual m_146908_ : ()F
    //   2930: putfield f_20886_ : F
    //   2933: aload_0
    //   2934: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2937: ldc_w 'check'
    //   2940: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2943: ifeq -> 3266
    //   2946: aload_0
    //   2947: instanceof net/minecraft/world/entity/TamableAnimal
    //   2950: ifeq -> 2967
    //   2953: aload_0
    //   2954: checkcast net/minecraft/world/entity/TamableAnimal
    //   2957: astore #10
    //   2959: aload #10
    //   2961: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2964: goto -> 2968
    //   2967: aconst_null
    //   2968: invokevirtual m_20185_ : ()D
    //   2971: aload_0
    //   2972: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2975: ldc_w 'old_x'
    //   2978: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2981: dsub
    //   2982: dstore_3
    //   2983: aload_0
    //   2984: instanceof net/minecraft/world/entity/TamableAnimal
    //   2987: ifeq -> 3004
    //   2990: aload_0
    //   2991: checkcast net/minecraft/world/entity/TamableAnimal
    //   2994: astore #10
    //   2996: aload #10
    //   2998: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3001: goto -> 3005
    //   3004: aconst_null
    //   3005: invokevirtual m_20186_ : ()D
    //   3008: aload_0
    //   3009: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3012: ldc_w 'old_y'
    //   3015: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3018: dsub
    //   3019: dstore_1
    //   3020: aload_0
    //   3021: instanceof net/minecraft/world/entity/TamableAnimal
    //   3024: ifeq -> 3041
    //   3027: aload_0
    //   3028: checkcast net/minecraft/world/entity/TamableAnimal
    //   3031: astore #10
    //   3033: aload #10
    //   3035: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3038: goto -> 3042
    //   3041: aconst_null
    //   3042: invokevirtual m_20189_ : ()D
    //   3045: aload_0
    //   3046: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3049: ldc_w 'old_z'
    //   3052: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3055: dsub
    //   3056: dstore #5
    //   3058: dload_3
    //   3059: ldc2_w 2.0
    //   3062: invokestatic pow : (DD)D
    //   3065: dload_1
    //   3066: ldc2_w 2.0
    //   3069: invokestatic pow : (DD)D
    //   3072: dadd
    //   3073: dload #5
    //   3075: ldc2_w 2.0
    //   3078: invokestatic pow : (DD)D
    //   3081: dadd
    //   3082: invokestatic sqrt : (D)D
    //   3085: dstore #7
    //   3087: dload #7
    //   3089: ldc2_w 8.0
    //   3092: dcmpl
    //   3093: ifle -> 3365
    //   3096: aload_0
    //   3097: astore #10
    //   3099: aload #10
    //   3101: aload_0
    //   3102: invokevirtual m_20185_ : ()D
    //   3105: dload_3
    //   3106: dadd
    //   3107: aload_0
    //   3108: invokevirtual m_20186_ : ()D
    //   3111: dload_1
    //   3112: dadd
    //   3113: aload_0
    //   3114: invokevirtual m_20189_ : ()D
    //   3117: dload #5
    //   3119: dadd
    //   3120: invokevirtual m_6021_ : (DDD)V
    //   3123: aload #10
    //   3125: instanceof net/minecraft/server/level/ServerPlayer
    //   3128: ifeq -> 3175
    //   3131: aload #10
    //   3133: checkcast net/minecraft/server/level/ServerPlayer
    //   3136: astore #11
    //   3138: aload #11
    //   3140: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   3143: aload_0
    //   3144: invokevirtual m_20185_ : ()D
    //   3147: dload_3
    //   3148: dadd
    //   3149: aload_0
    //   3150: invokevirtual m_20186_ : ()D
    //   3153: dload_1
    //   3154: dadd
    //   3155: aload_0
    //   3156: invokevirtual m_20189_ : ()D
    //   3159: dload #5
    //   3161: dadd
    //   3162: aload #10
    //   3164: invokevirtual m_146908_ : ()F
    //   3167: aload #10
    //   3169: invokevirtual m_146909_ : ()F
    //   3172: invokevirtual m_9774_ : (DDDFF)V
    //   3175: aload_0
    //   3176: instanceof net/minecraft/world/entity/TamableAnimal
    //   3179: ifeq -> 3196
    //   3182: aload_0
    //   3183: checkcast net/minecraft/world/entity/TamableAnimal
    //   3186: astore #10
    //   3188: aload #10
    //   3190: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3193: goto -> 3197
    //   3196: aconst_null
    //   3197: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3200: invokevirtual m_7096_ : ()D
    //   3203: dstore_3
    //   3204: aload_0
    //   3205: instanceof net/minecraft/world/entity/TamableAnimal
    //   3208: ifeq -> 3225
    //   3211: aload_0
    //   3212: checkcast net/minecraft/world/entity/TamableAnimal
    //   3215: astore #10
    //   3217: aload #10
    //   3219: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3222: goto -> 3226
    //   3225: aconst_null
    //   3226: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3229: invokevirtual m_7098_ : ()D
    //   3232: dstore_1
    //   3233: aload_0
    //   3234: instanceof net/minecraft/world/entity/TamableAnimal
    //   3237: ifeq -> 3254
    //   3240: aload_0
    //   3241: checkcast net/minecraft/world/entity/TamableAnimal
    //   3244: astore #10
    //   3246: aload #10
    //   3248: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3251: goto -> 3255
    //   3254: aconst_null
    //   3255: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3258: invokevirtual m_7094_ : ()D
    //   3261: dstore #5
    //   3263: goto -> 3365
    //   3266: aload_0
    //   3267: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3270: ldc_w 'check'
    //   3273: iconst_1
    //   3274: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3277: aload_0
    //   3278: instanceof net/minecraft/world/entity/TamableAnimal
    //   3281: ifeq -> 3298
    //   3284: aload_0
    //   3285: checkcast net/minecraft/world/entity/TamableAnimal
    //   3288: astore #10
    //   3290: aload #10
    //   3292: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3295: goto -> 3299
    //   3298: aconst_null
    //   3299: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3302: invokevirtual m_7096_ : ()D
    //   3305: dstore_3
    //   3306: aload_0
    //   3307: instanceof net/minecraft/world/entity/TamableAnimal
    //   3310: ifeq -> 3327
    //   3313: aload_0
    //   3314: checkcast net/minecraft/world/entity/TamableAnimal
    //   3317: astore #10
    //   3319: aload #10
    //   3321: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3324: goto -> 3328
    //   3327: aconst_null
    //   3328: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3331: invokevirtual m_7098_ : ()D
    //   3334: dstore_1
    //   3335: aload_0
    //   3336: instanceof net/minecraft/world/entity/TamableAnimal
    //   3339: ifeq -> 3356
    //   3342: aload_0
    //   3343: checkcast net/minecraft/world/entity/TamableAnimal
    //   3346: astore #10
    //   3348: aload #10
    //   3350: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3353: goto -> 3357
    //   3356: aconst_null
    //   3357: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3360: invokevirtual m_7094_ : ()D
    //   3363: dstore #5
    //   3365: aload_0
    //   3366: instanceof net/minecraft/world/entity/TamableAnimal
    //   3369: ifeq -> 3386
    //   3372: aload_0
    //   3373: checkcast net/minecraft/world/entity/TamableAnimal
    //   3376: astore #10
    //   3378: aload #10
    //   3380: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3383: goto -> 3387
    //   3386: aconst_null
    //   3387: invokevirtual m_20096_ : ()Z
    //   3390: ifeq -> 3401
    //   3393: aload_0
    //   3394: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3397: invokevirtual m_7098_ : ()D
    //   3400: dstore_1
    //   3401: aload_0
    //   3402: new net/minecraft/world/phys/Vec3
    //   3405: dup
    //   3406: dload_3
    //   3407: dload_1
    //   3408: dload #5
    //   3410: invokespecial <init> : (DDD)V
    //   3413: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   3416: aload_0
    //   3417: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3420: ldc_w 'old_x'
    //   3423: aload_0
    //   3424: instanceof net/minecraft/world/entity/TamableAnimal
    //   3427: ifeq -> 3444
    //   3430: aload_0
    //   3431: checkcast net/minecraft/world/entity/TamableAnimal
    //   3434: astore #10
    //   3436: aload #10
    //   3438: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3441: goto -> 3445
    //   3444: aconst_null
    //   3445: invokevirtual m_20185_ : ()D
    //   3448: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3451: aload_0
    //   3452: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3455: ldc_w 'old_y'
    //   3458: aload_0
    //   3459: instanceof net/minecraft/world/entity/TamableAnimal
    //   3462: ifeq -> 3479
    //   3465: aload_0
    //   3466: checkcast net/minecraft/world/entity/TamableAnimal
    //   3469: astore #10
    //   3471: aload #10
    //   3473: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3476: goto -> 3480
    //   3479: aconst_null
    //   3480: invokevirtual m_20186_ : ()D
    //   3483: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3486: aload_0
    //   3487: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3490: ldc_w 'old_z'
    //   3493: aload_0
    //   3494: instanceof net/minecraft/world/entity/TamableAnimal
    //   3497: ifeq -> 3514
    //   3500: aload_0
    //   3501: checkcast net/minecraft/world/entity/TamableAnimal
    //   3504: astore #10
    //   3506: aload #10
    //   3508: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3511: goto -> 3515
    //   3514: aconst_null
    //   3515: invokevirtual m_20189_ : ()D
    //   3518: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3521: aload_0
    //   3522: instanceof net/minecraft/world/entity/TamableAnimal
    //   3525: ifeq -> 3542
    //   3528: aload_0
    //   3529: checkcast net/minecraft/world/entity/TamableAnimal
    //   3532: astore #10
    //   3534: aload #10
    //   3536: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3539: goto -> 3543
    //   3542: aconst_null
    //   3543: invokevirtual m_6084_ : ()Z
    //   3546: ifne -> 3655
    //   3549: aload_0
    //   3550: astore #11
    //   3552: aload #11
    //   3554: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3557: invokevirtual m_5776_ : ()Z
    //   3560: ifne -> 3655
    //   3563: aload #11
    //   3565: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3568: ifnull -> 3655
    //   3571: aload #11
    //   3573: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3576: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   3579: new net/minecraft/commands/CommandSourceStack
    //   3582: dup
    //   3583: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   3586: aload #11
    //   3588: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3591: aload #11
    //   3593: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   3596: aload #11
    //   3598: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3601: instanceof net/minecraft/server/level/ServerLevel
    //   3604: ifeq -> 3618
    //   3607: aload #11
    //   3609: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3612: checkcast net/minecraft/server/level/ServerLevel
    //   3615: goto -> 3619
    //   3618: aconst_null
    //   3619: iconst_4
    //   3620: aload #11
    //   3622: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   3625: invokeinterface getString : ()Ljava/lang/String;
    //   3630: aload #11
    //   3632: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   3635: aload #11
    //   3637: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3640: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3643: aload #11
    //   3645: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   3648: ldc_w 'kill @s'
    //   3651: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   3654: pop
    //   3655: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #22	-> 0
    //   #23	-> 4
    //   #24	-> 5
    //   #25	-> 7
    //   #26	-> 9
    //   #27	-> 12
    //   #28	-> 15
    //   #29	-> 22
    //   #30	-> 50
    //   #31	-> 79
    //   #32	-> 108
    //   #33	-> 136
    //   #35	-> 144
    //   #38	-> 148
    //   #39	-> 151
    //   #40	-> 166
    //   #41	-> 232
    //   #42	-> 243
    //   #43	-> 258
    //   #47	-> 319
    //   #48	-> 322
    //   #49	-> 337
    //   #50	-> 403
    //   #51	-> 414
    //   #52	-> 429
    //   #53	-> 434
    //   #52	-> 487
    //   #57	-> 490
    //   #58	-> 493
    //   #59	-> 508
    //   #60	-> 574
    //   #61	-> 585
    //   #62	-> 600
    //   #66	-> 661
    //   #67	-> 664
    //   #68	-> 679
    //   #69	-> 745
    //   #70	-> 756
    //   #71	-> 771
    //   #74	-> 832
    //   #75	-> 845
    //   #76	-> 900
    //   #77	-> 958
    //   #78	-> 968
    //   #79	-> 983
    //   #81	-> 991
    //   #82	-> 1004
    //   #83	-> 1059
    //   #84	-> 1117
    //   #85	-> 1127
    //   #86	-> 1142
    //   #88	-> 1150
    //   #89	-> 1189
    //   #90	-> 1245
    //   #91	-> 1275
    //   #92	-> 1314
    //   #93	-> 1318
    //   #94	-> 1342
    //   #95	-> 1357
    //   #96	-> 1413
    //   #97	-> 1433
    //   #98	-> 1434
    //   #99	-> 1490
    //   #100	-> 1510
    //   #94	-> 1516
    //   #104	-> 1523
    //   #105	-> 1553
    //   #106	-> 1566
    //   #109	-> 1581
    //   #110	-> 1637
    //   #111	-> 1667
    //   #112	-> 1691
    //   #113	-> 1706
    //   #114	-> 1762
    //   #115	-> 1782
    //   #116	-> 1783
    //   #117	-> 1839
    //   #118	-> 1859
    //   #112	-> 1865
    //   #122	-> 1872
    //   #123	-> 1902
    //   #124	-> 1915
    //   #127	-> 1930
    //   #128	-> 1986
    //   #129	-> 2016
    //   #130	-> 2040
    //   #131	-> 2055
    //   #132	-> 2111
    //   #133	-> 2131
    //   #134	-> 2132
    //   #135	-> 2188
    //   #136	-> 2208
    //   #130	-> 2214
    //   #140	-> 2221
    //   #141	-> 2251
    //   #142	-> 2264
    //   #145	-> 2279
    //   #146	-> 2303
    //   #147	-> 2312
    //   #148	-> 2377
    //   #146	-> 2447
    //   #150	-> 2451
    //   #151	-> 2475
    //   #152	-> 2484
    //   #153	-> 2534
    //   #154	-> 2548
    //   #155	-> 2549
    //   #156	-> 2599
    //   #157	-> 2613
    //   #151	-> 2619
    //   #159	-> 2623
    //   #160	-> 2647
    //   #161	-> 2656
    //   #162	-> 2721
    //   #160	-> 2791
    //   #164	-> 2795
    //   #165	-> 2798
    //   #166	-> 2828
    //   #167	-> 2858
    //   #168	-> 2868
    //   #169	-> 2878
    //   #170	-> 2888
    //   #171	-> 2898
    //   #172	-> 2913
    //   #173	-> 2923
    //   #176	-> 2933
    //   #177	-> 2946
    //   #178	-> 2983
    //   #179	-> 3020
    //   #180	-> 3058
    //   #181	-> 3087
    //   #183	-> 3096
    //   #184	-> 3099
    //   #185	-> 3123
    //   #186	-> 3138
    //   #188	-> 3175
    //   #189	-> 3204
    //   #190	-> 3233
    //   #193	-> 3266
    //   #194	-> 3277
    //   #195	-> 3306
    //   #196	-> 3335
    //   #198	-> 3365
    //   #199	-> 3393
    //   #201	-> 3401
    //   #202	-> 3416
    //   #203	-> 3451
    //   #204	-> 3486
    //   #205	-> 3521
    //   #207	-> 3549
    //   #208	-> 3552
    //   #209	-> 3571
    //   #210	-> 3622
    //   #209	-> 3651
    //   #216	-> 3655
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   35	8	9	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   64	8	10	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   93	8	10	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   121	8	10	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   188	8	14	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   214	11	13	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   166	77	11	_player	Lnet/minecraft/world/entity/player/Player;
    //   276	8	14	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   302	11	13	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   258	61	12	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   151	168	10	_entity	Lnet/minecraft/world/entity/Entity;
    //   359	8	14	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   385	11	13	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   337	77	11	_player	Lnet/minecraft/world/entity/player/Player;
    //   447	8	14	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   473	11	13	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   429	61	12	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   322	168	10	_entity	Lnet/minecraft/world/entity/Entity;
    //   530	8	14	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   556	11	13	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   508	77	11	_player	Lnet/minecraft/world/entity/player/Player;
    //   618	8	14	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   644	11	13	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   600	61	12	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   493	168	10	_entity	Lnet/minecraft/world/entity/Entity;
    //   701	8	14	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   727	11	13	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   679	77	11	_player	Lnet/minecraft/world/entity/player/Player;
    //   789	8	14	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   815	11	13	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   771	61	12	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   664	168	10	_entity	Lnet/minecraft/world/entity/Entity;
    //   858	8	13	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   884	8	12	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   915	8	13	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   941	8	12	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   983	8	12	_player	Lnet/minecraft/world/entity/player/Player;
    //   900	91	11	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   845	146	10	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1017	8	13	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   1043	8	12	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1074	8	13	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   1100	8	12	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1142	8	12	_player	Lnet/minecraft/world/entity/player/Player;
    //   1059	91	11	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   1004	146	10	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1169	8	10	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   1202	8	10	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   1258	17	12	_livEnt42	Lnet/minecraft/world/entity/LivingEntity;
    //   1294	8	13	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   1370	8	14	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   1396	37	15	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1447	8	16	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   1473	37	17	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1331	189	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1228	295	11	_livEnt41	Lnet/minecraft/world/entity/LivingEntity;
    //   1566	15	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1536	45	12	_livEnt51	Lnet/minecraft/world/entity/LivingEntity;
    //   1594	8	10	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   1650	17	12	_livEnt55	Lnet/minecraft/world/entity/LivingEntity;
    //   1719	8	14	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   1745	37	15	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1796	8	16	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   1822	37	17	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1680	189	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1620	252	11	_livEnt54	Lnet/minecraft/world/entity/LivingEntity;
    //   1915	15	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1885	45	12	_livEnt61	Lnet/minecraft/world/entity/LivingEntity;
    //   1943	8	10	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   1999	17	12	_livEnt65	Lnet/minecraft/world/entity/LivingEntity;
    //   2068	8	14	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   2094	37	15	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2145	8	16	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   2171	37	17	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2029	189	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1969	252	11	_livEnt64	Lnet/minecraft/world/entity/LivingEntity;
    //   2264	15	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2234	45	12	_livEnt71	Lnet/minecraft/world/entity/LivingEntity;
    //   2325	8	11	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   2351	25	12	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2390	8	13	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   2416	25	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2292	159	10	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2497	8	11	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   2523	25	12	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2562	8	13	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   2588	25	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2464	159	10	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2669	8	11	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   2695	25	12	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2734	8	13	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   2760	25	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2636	159	10	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2813	8	11	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   2843	8	11	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   2913	20	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2798	135	10	_ent	Lnet/minecraft/world/entity/Entity;
    //   2959	8	10	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   2996	8	10	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   3033	8	10	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   3138	37	11	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   3099	76	10	_ent	Lnet/minecraft/world/entity/Entity;
    //   3188	8	10	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   3217	8	10	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   3246	8	10	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   3290	8	10	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   3319	8	10	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   3348	8	10	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   3378	8	10	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   3436	8	10	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   3471	8	10	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   3506	8	10	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   3534	8	10	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
    //   3552	103	11	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	3656	0	entity	Lnet/minecraft/world/entity/Entity;
    //   7	3649	1	y_velocity	D
    //   9	3647	3	x_velocity	D
    //   12	3644	5	z_velocity	D
    //   15	3641	7	distance	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIOrcaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */