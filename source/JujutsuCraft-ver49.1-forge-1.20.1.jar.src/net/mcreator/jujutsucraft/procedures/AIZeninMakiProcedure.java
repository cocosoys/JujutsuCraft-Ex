package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIZeninMakiProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: dconst_0
    //   10: dstore #9
    //   12: dconst_0
    //   13: dstore #11
    //   15: dconst_0
    //   16: dstore #13
    //   18: dconst_0
    //   19: dstore #15
    //   21: aload #7
    //   23: invokevirtual m_6084_ : ()Z
    //   26: ifeq -> 1326
    //   29: aload_0
    //   30: dload_1
    //   31: dload_3
    //   32: dload #5
    //   34: aload #7
    //   36: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   39: aload #7
    //   41: instanceof net/mcreator/jujutsucraft/entity/ZeninMakiCullingGameEntity
    //   44: istore #8
    //   46: iload #8
    //   48: ifeq -> 69
    //   51: ldc2_w 24.0
    //   54: dstore #11
    //   56: ldc2_w 3.0
    //   59: dstore #13
    //   61: ldc2_w 4.0
    //   64: dstore #15
    //   66: goto -> 139
    //   69: ldc2_w 8.0
    //   72: dstore #11
    //   74: ldc2_w 2.0
    //   77: dstore #13
    //   79: dconst_0
    //   80: dstore #15
    //   82: aload #7
    //   84: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   87: ldc 'flag_start'
    //   89: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   92: ifne -> 139
    //   95: aload #7
    //   97: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   100: ldc 'flag_start'
    //   102: iconst_1
    //   103: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   106: aload #7
    //   108: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   111: ldc 'HasWeapon1'
    //   113: iconst_0
    //   114: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   117: aload #7
    //   119: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   122: ldc 'HasWeapon2'
    //   124: iconst_1
    //   125: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   128: aload #7
    //   130: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   133: ldc 'HasWeapon3'
    //   135: iconst_1
    //   136: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   139: aload #7
    //   141: instanceof net/minecraft/world/entity/LivingEntity
    //   144: ifeq -> 165
    //   147: aload #7
    //   149: checkcast net/minecraft/world/entity/LivingEntity
    //   152: astore #17
    //   154: aload #17
    //   156: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   159: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   162: ifne -> 214
    //   165: aload #7
    //   167: instanceof net/minecraft/world/entity/LivingEntity
    //   170: ifeq -> 214
    //   173: aload #7
    //   175: checkcast net/minecraft/world/entity/LivingEntity
    //   178: astore #18
    //   180: aload #18
    //   182: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   185: invokevirtual m_5776_ : ()Z
    //   188: ifne -> 214
    //   191: aload #18
    //   193: new net/minecraft/world/effect/MobEffectInstance
    //   196: dup
    //   197: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   200: ldc 2147483647
    //   202: dload #11
    //   204: d2i
    //   205: iconst_0
    //   206: iconst_0
    //   207: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   210: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   213: pop
    //   214: aload #7
    //   216: instanceof net/minecraft/world/entity/LivingEntity
    //   219: ifeq -> 240
    //   222: aload #7
    //   224: checkcast net/minecraft/world/entity/LivingEntity
    //   227: astore #17
    //   229: aload #17
    //   231: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   234: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   237: ifne -> 289
    //   240: aload #7
    //   242: instanceof net/minecraft/world/entity/LivingEntity
    //   245: ifeq -> 289
    //   248: aload #7
    //   250: checkcast net/minecraft/world/entity/LivingEntity
    //   253: astore #18
    //   255: aload #18
    //   257: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   260: invokevirtual m_5776_ : ()Z
    //   263: ifne -> 289
    //   266: aload #18
    //   268: new net/minecraft/world/effect/MobEffectInstance
    //   271: dup
    //   272: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   275: ldc 2147483647
    //   277: dload #13
    //   279: d2i
    //   280: iconst_0
    //   281: iconst_0
    //   282: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   285: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   288: pop
    //   289: aload #7
    //   291: instanceof net/minecraft/world/entity/LivingEntity
    //   294: ifeq -> 321
    //   297: aload #7
    //   299: checkcast net/minecraft/world/entity/LivingEntity
    //   302: astore #17
    //   304: aload #17
    //   306: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   309: invokevirtual get : ()Ljava/lang/Object;
    //   312: checkcast net/minecraft/world/effect/MobEffect
    //   315: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   318: ifne -> 376
    //   321: aload #7
    //   323: instanceof net/minecraft/world/entity/LivingEntity
    //   326: ifeq -> 376
    //   329: aload #7
    //   331: checkcast net/minecraft/world/entity/LivingEntity
    //   334: astore #18
    //   336: aload #18
    //   338: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   341: invokevirtual m_5776_ : ()Z
    //   344: ifne -> 376
    //   347: aload #18
    //   349: new net/minecraft/world/effect/MobEffectInstance
    //   352: dup
    //   353: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   356: invokevirtual get : ()Ljava/lang/Object;
    //   359: checkcast net/minecraft/world/effect/MobEffect
    //   362: ldc 2147483647
    //   364: dload #15
    //   366: d2i
    //   367: iconst_0
    //   368: iconst_0
    //   369: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   372: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   375: pop
    //   376: aload #7
    //   378: instanceof net/minecraft/world/entity/Mob
    //   381: ifeq -> 399
    //   384: aload #7
    //   386: checkcast net/minecraft/world/entity/Mob
    //   389: astore #17
    //   391: aload #17
    //   393: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   396: goto -> 400
    //   399: aconst_null
    //   400: instanceof net/minecraft/world/entity/LivingEntity
    //   403: ifeq -> 1315
    //   406: aload #7
    //   408: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   411: ldc 'cnt_x'
    //   413: aload #7
    //   415: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   418: ldc 'cnt_x'
    //   420: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   423: dconst_1
    //   424: dadd
    //   425: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   428: aload #7
    //   430: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   433: ldc 'cnt_x'
    //   435: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   438: ldc2_w 10.0
    //   441: dcmpl
    //   442: ifle -> 1326
    //   445: aload #7
    //   447: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   450: ldc 'skill'
    //   452: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   455: dconst_0
    //   456: dcmpl
    //   457: ifne -> 1326
    //   460: aload #7
    //   462: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   465: ldc 'cnt_x'
    //   467: dconst_0
    //   468: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   471: aload #7
    //   473: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   476: aload_0
    //   477: aload #7
    //   479: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   482: iload #8
    //   484: ifne -> 1326
    //   487: aload #7
    //   489: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   492: ldc 'HasWeapon1'
    //   494: aload #7
    //   496: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   499: ldc 'HasWeapon1'
    //   501: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   504: ifne -> 545
    //   507: aload #7
    //   509: instanceof net/minecraft/world/entity/LivingEntity
    //   512: ifeq -> 530
    //   515: aload #7
    //   517: checkcast net/minecraft/world/entity/LivingEntity
    //   520: astore #18
    //   522: aload #18
    //   524: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   527: goto -> 533
    //   530: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   533: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   536: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.NAGINATA : Lnet/minecraftforge/registries/RegistryObject;
    //   539: invokevirtual get : ()Ljava/lang/Object;
    //   542: if_acmpne -> 549
    //   545: iconst_1
    //   546: goto -> 550
    //   549: iconst_0
    //   550: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   553: aload #7
    //   555: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   558: ldc 'HasWeapon2'
    //   560: aload #7
    //   562: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   565: ldc 'HasWeapon2'
    //   567: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   570: ifne -> 611
    //   573: aload #7
    //   575: instanceof net/minecraft/world/entity/LivingEntity
    //   578: ifeq -> 596
    //   581: aload #7
    //   583: checkcast net/minecraft/world/entity/LivingEntity
    //   586: astore #18
    //   588: aload #18
    //   590: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   593: goto -> 599
    //   596: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   599: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   602: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SLAUGHTER_DEMON : Lnet/minecraftforge/registries/RegistryObject;
    //   605: invokevirtual get : ()Ljava/lang/Object;
    //   608: if_acmpne -> 615
    //   611: iconst_1
    //   612: goto -> 616
    //   615: iconst_0
    //   616: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   619: aload #7
    //   621: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   624: ldc 'HasWeapon3'
    //   626: aload #7
    //   628: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   631: ldc 'HasWeapon3'
    //   633: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   636: ifne -> 677
    //   639: aload #7
    //   641: instanceof net/minecraft/world/entity/LivingEntity
    //   644: ifeq -> 662
    //   647: aload #7
    //   649: checkcast net/minecraft/world/entity/LivingEntity
    //   652: astore #18
    //   654: aload #18
    //   656: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   659: goto -> 665
    //   662: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   665: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   668: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.PLAYFUL_CLOUD : Lnet/minecraftforge/registries/RegistryObject;
    //   671: invokevirtual get : ()Ljava/lang/Object;
    //   674: if_acmpne -> 681
    //   677: iconst_1
    //   678: goto -> 682
    //   681: iconst_0
    //   682: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   685: aload #7
    //   687: instanceof net/minecraft/world/entity/LivingEntity
    //   690: ifeq -> 708
    //   693: aload #7
    //   695: checkcast net/minecraft/world/entity/LivingEntity
    //   698: astore #18
    //   700: aload #18
    //   702: invokevirtual m_21223_ : ()F
    //   705: goto -> 710
    //   708: ldc -1.0
    //   710: f2d
    //   711: aload #7
    //   713: instanceof net/minecraft/world/entity/LivingEntity
    //   716: ifeq -> 734
    //   719: aload #7
    //   721: checkcast net/minecraft/world/entity/LivingEntity
    //   724: astore #19
    //   726: aload #19
    //   728: invokevirtual m_21233_ : ()F
    //   731: goto -> 736
    //   734: ldc -1.0
    //   736: f2d
    //   737: ldc2_w 0.5
    //   740: dmul
    //   741: dcmpg
    //   742: ifgt -> 1051
    //   745: aload #7
    //   747: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   750: ldc 'HasWeapon3'
    //   752: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   755: ifeq -> 847
    //   758: aload #7
    //   760: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   763: ldc 'HasWeapon3'
    //   765: iconst_0
    //   766: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   769: aload #7
    //   771: instanceof net/minecraft/world/entity/LivingEntity
    //   774: ifeq -> 844
    //   777: aload #7
    //   779: checkcast net/minecraft/world/entity/LivingEntity
    //   782: astore #20
    //   784: new net/minecraft/world/item/ItemStack
    //   787: dup
    //   788: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.PLAYFUL_CLOUD : Lnet/minecraftforge/registries/RegistryObject;
    //   791: invokevirtual get : ()Ljava/lang/Object;
    //   794: checkcast net/minecraft/world/level/ItemLike
    //   797: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   800: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   803: astore #21
    //   805: aload #21
    //   807: iconst_1
    //   808: invokevirtual m_41764_ : (I)V
    //   811: aload #20
    //   813: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   816: aload #21
    //   818: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   821: aload #20
    //   823: instanceof net/minecraft/world/entity/player/Player
    //   826: ifeq -> 844
    //   829: aload #20
    //   831: checkcast net/minecraft/world/entity/player/Player
    //   834: astore #22
    //   836: aload #22
    //   838: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   841: invokevirtual m_6596_ : ()V
    //   844: goto -> 1326
    //   847: aload #7
    //   849: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   852: ldc 'HasWeapon1'
    //   854: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   857: ifeq -> 949
    //   860: aload #7
    //   862: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   865: ldc 'HasWeapon1'
    //   867: iconst_0
    //   868: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   871: aload #7
    //   873: instanceof net/minecraft/world/entity/LivingEntity
    //   876: ifeq -> 946
    //   879: aload #7
    //   881: checkcast net/minecraft/world/entity/LivingEntity
    //   884: astore #20
    //   886: new net/minecraft/world/item/ItemStack
    //   889: dup
    //   890: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.NAGINATA : Lnet/minecraftforge/registries/RegistryObject;
    //   893: invokevirtual get : ()Ljava/lang/Object;
    //   896: checkcast net/minecraft/world/level/ItemLike
    //   899: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   902: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   905: astore #21
    //   907: aload #21
    //   909: iconst_1
    //   910: invokevirtual m_41764_ : (I)V
    //   913: aload #20
    //   915: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   918: aload #21
    //   920: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   923: aload #20
    //   925: instanceof net/minecraft/world/entity/player/Player
    //   928: ifeq -> 946
    //   931: aload #20
    //   933: checkcast net/minecraft/world/entity/player/Player
    //   936: astore #22
    //   938: aload #22
    //   940: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   943: invokevirtual m_6596_ : ()V
    //   946: goto -> 1326
    //   949: aload #7
    //   951: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   954: ldc 'HasWeapon2'
    //   956: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   959: ifeq -> 1326
    //   962: aload #7
    //   964: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   967: ldc 'HasWeapon2'
    //   969: iconst_0
    //   970: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   973: aload #7
    //   975: instanceof net/minecraft/world/entity/LivingEntity
    //   978: ifeq -> 1048
    //   981: aload #7
    //   983: checkcast net/minecraft/world/entity/LivingEntity
    //   986: astore #20
    //   988: new net/minecraft/world/item/ItemStack
    //   991: dup
    //   992: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SLAUGHTER_DEMON : Lnet/minecraftforge/registries/RegistryObject;
    //   995: invokevirtual get : ()Ljava/lang/Object;
    //   998: checkcast net/minecraft/world/level/ItemLike
    //   1001: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   1004: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1007: astore #21
    //   1009: aload #21
    //   1011: iconst_1
    //   1012: invokevirtual m_41764_ : (I)V
    //   1015: aload #20
    //   1017: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1020: aload #21
    //   1022: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   1025: aload #20
    //   1027: instanceof net/minecraft/world/entity/player/Player
    //   1030: ifeq -> 1048
    //   1033: aload #20
    //   1035: checkcast net/minecraft/world/entity/player/Player
    //   1038: astore #22
    //   1040: aload #22
    //   1042: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1045: invokevirtual m_6596_ : ()V
    //   1048: goto -> 1326
    //   1051: invokestatic random : ()D
    //   1054: ldc2_w 0.5
    //   1057: dcmpl
    //   1058: ifle -> 1326
    //   1061: iconst_0
    //   1062: istore #20
    //   1064: iload #20
    //   1066: iconst_5
    //   1067: if_icmpge -> 1312
    //   1070: invokestatic random : ()D
    //   1073: ldc2_w 2.0
    //   1076: dmul
    //   1077: invokestatic ceil : (D)D
    //   1080: invokestatic round : (D)J
    //   1083: l2d
    //   1084: dstore #9
    //   1086: dload #9
    //   1088: dconst_1
    //   1089: dcmpl
    //   1090: ifne -> 1195
    //   1093: aload #7
    //   1095: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1098: ldc 'HasWeapon1'
    //   1100: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1103: ifeq -> 1306
    //   1106: aload #7
    //   1108: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1111: ldc 'HasWeapon1'
    //   1113: iconst_0
    //   1114: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1117: aload #7
    //   1119: instanceof net/minecraft/world/entity/LivingEntity
    //   1122: ifeq -> 1192
    //   1125: aload #7
    //   1127: checkcast net/minecraft/world/entity/LivingEntity
    //   1130: astore #21
    //   1132: new net/minecraft/world/item/ItemStack
    //   1135: dup
    //   1136: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.NAGINATA : Lnet/minecraftforge/registries/RegistryObject;
    //   1139: invokevirtual get : ()Ljava/lang/Object;
    //   1142: checkcast net/minecraft/world/level/ItemLike
    //   1145: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   1148: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1151: astore #22
    //   1153: aload #22
    //   1155: iconst_1
    //   1156: invokevirtual m_41764_ : (I)V
    //   1159: aload #21
    //   1161: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1164: aload #22
    //   1166: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   1169: aload #21
    //   1171: instanceof net/minecraft/world/entity/player/Player
    //   1174: ifeq -> 1192
    //   1177: aload #21
    //   1179: checkcast net/minecraft/world/entity/player/Player
    //   1182: astore #23
    //   1184: aload #23
    //   1186: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1189: invokevirtual m_6596_ : ()V
    //   1192: goto -> 1312
    //   1195: dload #9
    //   1197: ldc2_w 2.0
    //   1200: dcmpl
    //   1201: ifne -> 1306
    //   1204: aload #7
    //   1206: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1209: ldc 'HasWeapon2'
    //   1211: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1214: ifeq -> 1306
    //   1217: aload #7
    //   1219: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1222: ldc 'HasWeapon2'
    //   1224: iconst_0
    //   1225: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1228: aload #7
    //   1230: instanceof net/minecraft/world/entity/LivingEntity
    //   1233: ifeq -> 1303
    //   1236: aload #7
    //   1238: checkcast net/minecraft/world/entity/LivingEntity
    //   1241: astore #21
    //   1243: new net/minecraft/world/item/ItemStack
    //   1246: dup
    //   1247: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SLAUGHTER_DEMON : Lnet/minecraftforge/registries/RegistryObject;
    //   1250: invokevirtual get : ()Ljava/lang/Object;
    //   1253: checkcast net/minecraft/world/level/ItemLike
    //   1256: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   1259: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1262: astore #22
    //   1264: aload #22
    //   1266: iconst_1
    //   1267: invokevirtual m_41764_ : (I)V
    //   1270: aload #21
    //   1272: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1275: aload #22
    //   1277: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   1280: aload #21
    //   1282: instanceof net/minecraft/world/entity/player/Player
    //   1285: ifeq -> 1303
    //   1288: aload #21
    //   1290: checkcast net/minecraft/world/entity/player/Player
    //   1293: astore #23
    //   1295: aload #23
    //   1297: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1300: invokevirtual m_6596_ : ()V
    //   1303: goto -> 1312
    //   1306: iinc #20, 1
    //   1309: goto -> 1064
    //   1312: goto -> 1326
    //   1315: aload #7
    //   1317: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1320: ldc 'cnt_x'
    //   1322: dconst_0
    //   1323: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1326: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #19	-> 0
    //   #20	-> 5
    //   #21	-> 6
    //   #22	-> 9
    //   #23	-> 12
    //   #24	-> 15
    //   #25	-> 18
    //   #26	-> 21
    //   #27	-> 29
    //   #28	-> 39
    //   #29	-> 46
    //   #30	-> 51
    //   #31	-> 56
    //   #32	-> 61
    //   #34	-> 69
    //   #35	-> 74
    //   #36	-> 79
    //   #37	-> 82
    //   #38	-> 95
    //   #39	-> 106
    //   #40	-> 117
    //   #41	-> 128
    //   #44	-> 139
    //   #45	-> 165
    //   #46	-> 191
    //   #48	-> 214
    //   #49	-> 240
    //   #50	-> 266
    //   #52	-> 289
    //   #53	-> 321
    //   #54	-> 347
    //   #56	-> 376
    //   #57	-> 406
    //   #58	-> 428
    //   #59	-> 460
    //   #60	-> 471
    //   #61	-> 476
    //   #62	-> 482
    //   #63	-> 487
    //   #64	-> 494
    //   #63	-> 550
    //   #65	-> 553
    //   #66	-> 560
    //   #65	-> 616
    //   #67	-> 619
    //   #68	-> 626
    //   #67	-> 682
    //   #69	-> 685
    //   #70	-> 745
    //   #71	-> 758
    //   #72	-> 769
    //   #73	-> 784
    //   #74	-> 805
    //   #75	-> 811
    //   #76	-> 821
    //   #77	-> 836
    //   #78	-> 844
    //   #79	-> 847
    //   #80	-> 860
    //   #81	-> 871
    //   #82	-> 886
    //   #83	-> 907
    //   #84	-> 913
    //   #85	-> 923
    //   #86	-> 938
    //   #87	-> 946
    //   #88	-> 949
    //   #89	-> 962
    //   #90	-> 973
    //   #91	-> 988
    //   #92	-> 1009
    //   #93	-> 1015
    //   #94	-> 1025
    //   #95	-> 1040
    //   #96	-> 1048
    //   #99	-> 1051
    //   #100	-> 1061
    //   #101	-> 1070
    //   #102	-> 1086
    //   #103	-> 1093
    //   #104	-> 1106
    //   #105	-> 1117
    //   #106	-> 1132
    //   #107	-> 1153
    //   #108	-> 1159
    //   #109	-> 1169
    //   #110	-> 1184
    //   #112	-> 1192
    //   #114	-> 1195
    //   #115	-> 1204
    //   #116	-> 1217
    //   #117	-> 1228
    //   #118	-> 1243
    //   #119	-> 1264
    //   #120	-> 1270
    //   #121	-> 1280
    //   #122	-> 1295
    //   #124	-> 1303
    //   #100	-> 1306
    //   #133	-> 1315
    //   #136	-> 1326
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   154	11	17	_livEnt7	Lnet/minecraft/world/entity/LivingEntity;
    //   180	34	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   229	11	17	_livEnt9	Lnet/minecraft/world/entity/LivingEntity;
    //   255	34	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   304	17	17	_livEnt11	Lnet/minecraft/world/entity/LivingEntity;
    //   336	40	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   391	8	17	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   522	8	18	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   588	8	18	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   654	8	18	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   700	8	18	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   726	8	19	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   836	8	22	_player	Lnet/minecraft/world/entity/player/Player;
    //   805	39	21	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   784	60	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   938	8	22	_player	Lnet/minecraft/world/entity/player/Player;
    //   907	39	21	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   886	60	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1040	8	22	_player	Lnet/minecraft/world/entity/player/Player;
    //   1009	39	21	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   988	60	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1184	8	23	_player	Lnet/minecraft/world/entity/player/Player;
    //   1153	39	22	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   1132	60	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1295	8	23	_player	Lnet/minecraft/world/entity/player/Player;
    //   1264	39	22	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   1243	60	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1064	248	20	index0	I
    //   0	1327	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1327	1	x	D
    //   0	1327	3	y	D
    //   0	1327	5	z	D
    //   0	1327	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1318	8	awaked	Z
    //   12	1315	9	rnd	D
    //   15	1312	11	level_strength	D
    //   18	1309	13	level_resistance	D
    //   21	1306	15	level_physical_gifted	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIZeninMakiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */