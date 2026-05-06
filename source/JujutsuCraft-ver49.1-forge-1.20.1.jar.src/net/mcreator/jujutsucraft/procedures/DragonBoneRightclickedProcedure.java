package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class DragonBoneRightclickedProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   8: astore_2
    //   9: dconst_0
    //   10: dstore_3
    //   11: dconst_0
    //   12: dstore #5
    //   14: dconst_0
    //   15: dstore #7
    //   17: dconst_0
    //   18: dstore #9
    //   20: dconst_0
    //   21: dstore #11
    //   23: dconst_0
    //   24: dstore #13
    //   26: dconst_0
    //   27: dstore #15
    //   29: dconst_0
    //   30: dstore #17
    //   32: dconst_0
    //   33: dstore #19
    //   35: dconst_0
    //   36: dstore #21
    //   38: dconst_0
    //   39: dstore #23
    //   41: dconst_0
    //   42: dstore #25
    //   44: dconst_0
    //   45: dstore #27
    //   47: dconst_0
    //   48: dstore #29
    //   50: aconst_null
    //   51: astore #31
    //   53: aload_1
    //   54: instanceof net/minecraft/world/entity/LivingEntity
    //   57: ifeq -> 74
    //   60: aload_1
    //   61: checkcast net/minecraft/world/entity/LivingEntity
    //   64: astore #32
    //   66: aload #32
    //   68: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   71: goto -> 77
    //   74: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   77: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   80: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DRAGON_BONE : Lnet/minecraftforge/registries/RegistryObject;
    //   83: invokevirtual get : ()Ljava/lang/Object;
    //   86: if_acmpne -> 281
    //   89: aload_1
    //   90: instanceof net/minecraft/world/entity/LivingEntity
    //   93: ifeq -> 110
    //   96: aload_1
    //   97: checkcast net/minecraft/world/entity/LivingEntity
    //   100: astore #34
    //   102: aload #34
    //   104: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   107: goto -> 113
    //   110: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   113: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   116: ldc 'power_energy'
    //   118: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   121: dstore #15
    //   123: dload #15
    //   125: ldc2_w 5.0
    //   128: dcmpl
    //   129: iflt -> 506
    //   132: aload_1
    //   133: instanceof net/minecraft/world/entity/LivingEntity
    //   136: ifeq -> 153
    //   139: aload_1
    //   140: checkcast net/minecraft/world/entity/LivingEntity
    //   143: astore #34
    //   145: aload #34
    //   147: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   150: goto -> 156
    //   153: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   156: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   159: ldc 'power_energy'
    //   161: dconst_0
    //   162: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   165: aload_1
    //   166: instanceof net/minecraft/world/entity/LivingEntity
    //   169: ifeq -> 186
    //   172: aload_1
    //   173: checkcast net/minecraft/world/entity/LivingEntity
    //   176: astore #34
    //   178: aload #34
    //   180: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   183: goto -> 189
    //   186: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   189: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   192: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   195: astore_2
    //   196: aload_1
    //   197: instanceof net/minecraft/world/entity/LivingEntity
    //   200: ifeq -> 256
    //   203: aload_1
    //   204: checkcast net/minecraft/world/entity/LivingEntity
    //   207: astore #34
    //   209: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   212: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   215: astore #35
    //   217: aload #35
    //   219: iconst_1
    //   220: invokevirtual m_41764_ : (I)V
    //   223: aload #34
    //   225: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   228: aload #35
    //   230: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   233: aload #34
    //   235: instanceof net/minecraft/world/entity/player/Player
    //   238: ifeq -> 256
    //   241: aload #34
    //   243: checkcast net/minecraft/world/entity/player/Player
    //   246: astore #36
    //   248: aload #36
    //   250: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   253: invokevirtual m_6596_ : ()V
    //   256: aload_1
    //   257: instanceof net/minecraft/world/entity/LivingEntity
    //   260: ifeq -> 278
    //   263: aload_1
    //   264: checkcast net/minecraft/world/entity/LivingEntity
    //   267: astore #34
    //   269: aload #34
    //   271: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   274: iconst_1
    //   275: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   278: goto -> 506
    //   281: aload_1
    //   282: instanceof net/minecraft/world/entity/LivingEntity
    //   285: ifeq -> 302
    //   288: aload_1
    //   289: checkcast net/minecraft/world/entity/LivingEntity
    //   292: astore #33
    //   294: aload #33
    //   296: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   299: goto -> 305
    //   302: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   305: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   308: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DRAGON_BONE : Lnet/minecraftforge/registries/RegistryObject;
    //   311: invokevirtual get : ()Ljava/lang/Object;
    //   314: if_acmpne -> 506
    //   317: aload_1
    //   318: instanceof net/minecraft/world/entity/LivingEntity
    //   321: ifeq -> 338
    //   324: aload_1
    //   325: checkcast net/minecraft/world/entity/LivingEntity
    //   328: astore #34
    //   330: aload #34
    //   332: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   335: goto -> 341
    //   338: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   341: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   344: ldc 'power_energy'
    //   346: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   349: dstore #15
    //   351: dload #15
    //   353: ldc2_w 5.0
    //   356: dcmpl
    //   357: iflt -> 506
    //   360: aload_1
    //   361: instanceof net/minecraft/world/entity/LivingEntity
    //   364: ifeq -> 381
    //   367: aload_1
    //   368: checkcast net/minecraft/world/entity/LivingEntity
    //   371: astore #34
    //   373: aload #34
    //   375: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   378: goto -> 384
    //   381: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   384: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   387: ldc 'power_energy'
    //   389: dconst_0
    //   390: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   393: aload_1
    //   394: instanceof net/minecraft/world/entity/LivingEntity
    //   397: ifeq -> 414
    //   400: aload_1
    //   401: checkcast net/minecraft/world/entity/LivingEntity
    //   404: astore #34
    //   406: aload #34
    //   408: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   411: goto -> 417
    //   414: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   417: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   420: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   423: astore_2
    //   424: aload_1
    //   425: instanceof net/minecraft/world/entity/LivingEntity
    //   428: ifeq -> 484
    //   431: aload_1
    //   432: checkcast net/minecraft/world/entity/LivingEntity
    //   435: astore #34
    //   437: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   440: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   443: astore #35
    //   445: aload #35
    //   447: iconst_1
    //   448: invokevirtual m_41764_ : (I)V
    //   451: aload #34
    //   453: getstatic net/minecraft/world/InteractionHand.OFF_HAND : Lnet/minecraft/world/InteractionHand;
    //   456: aload #35
    //   458: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   461: aload #34
    //   463: instanceof net/minecraft/world/entity/player/Player
    //   466: ifeq -> 484
    //   469: aload #34
    //   471: checkcast net/minecraft/world/entity/player/Player
    //   474: astore #36
    //   476: aload #36
    //   478: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   481: invokevirtual m_6596_ : ()V
    //   484: aload_1
    //   485: instanceof net/minecraft/world/entity/LivingEntity
    //   488: ifeq -> 506
    //   491: aload_1
    //   492: checkcast net/minecraft/world/entity/LivingEntity
    //   495: astore #34
    //   497: aload #34
    //   499: getstatic net/minecraft/world/InteractionHand.OFF_HAND : Lnet/minecraft/world/InteractionHand;
    //   502: iconst_1
    //   503: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   506: aload_2
    //   507: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   510: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DRAGON_BONE : Lnet/minecraftforge/registries/RegistryObject;
    //   513: invokevirtual get : ()Ljava/lang/Object;
    //   516: if_acmpne -> 1706
    //   519: aload_1
    //   520: instanceof net/minecraft/world/entity/Mob
    //   523: ifeq -> 540
    //   526: aload_1
    //   527: checkcast net/minecraft/world/entity/Mob
    //   530: astore #32
    //   532: aload #32
    //   534: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   537: goto -> 541
    //   540: aconst_null
    //   541: astore #31
    //   543: aload #31
    //   545: instanceof net/minecraft/world/entity/LivingEntity
    //   548: ifeq -> 581
    //   551: aload #31
    //   553: invokevirtual m_20185_ : ()D
    //   556: aload #31
    //   558: invokevirtual m_20186_ : ()D
    //   561: aload #31
    //   563: invokevirtual m_20206_ : ()F
    //   566: f2d
    //   567: ldc2_w 0.5
    //   570: dmul
    //   571: dadd
    //   572: aload #31
    //   574: invokevirtual m_20189_ : ()D
    //   577: aload_1
    //   578: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   581: aload_1
    //   582: instanceof net/minecraft/world/entity/LivingEntity
    //   585: ifeq -> 634
    //   588: aload_1
    //   589: checkcast net/minecraft/world/entity/LivingEntity
    //   592: astore #32
    //   594: aload #32
    //   596: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   599: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   602: invokevirtual get : ()Ljava/lang/Object;
    //   605: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   608: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   611: ifeq -> 634
    //   614: aload #32
    //   616: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   619: invokevirtual get : ()Ljava/lang/Object;
    //   622: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   625: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   628: ldc2_w -5.0
    //   631: invokevirtual m_22100_ : (D)V
    //   634: aload_1
    //   635: instanceof net/minecraft/world/entity/LivingEntity
    //   638: ifeq -> 693
    //   641: aload_1
    //   642: checkcast net/minecraft/world/entity/LivingEntity
    //   645: astore #32
    //   647: aload #32
    //   649: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   652: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   655: invokevirtual get : ()Ljava/lang/Object;
    //   658: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   661: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   664: ifeq -> 693
    //   667: aload #32
    //   669: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   672: invokevirtual get : ()Ljava/lang/Object;
    //   675: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   678: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   681: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   684: iconst_0
    //   685: iconst_1
    //   686: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
    //   689: i2d
    //   690: invokevirtual m_22100_ : (D)V
    //   693: aload_0
    //   694: aload_1
    //   695: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   698: aload_1
    //   699: instanceof net/minecraft/world/entity/player/Player
    //   702: ifeq -> 759
    //   705: aload_1
    //   706: checkcast net/minecraft/world/entity/player/Player
    //   709: astore #32
    //   711: aload #32
    //   713: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   716: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DRAGON_BONE : Lnet/minecraftforge/registries/RegistryObject;
    //   719: invokevirtual get : ()Ljava/lang/Object;
    //   722: checkcast net/minecraft/world/item/Item
    //   725: aload_1
    //   726: instanceof net/minecraft/world/entity/player/Player
    //   729: ifeq -> 754
    //   732: aload_1
    //   733: checkcast net/minecraft/world/entity/player/Player
    //   736: astore #33
    //   738: aload #33
    //   740: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   743: getfield f_35937_ : Z
    //   746: ifeq -> 754
    //   749: bipush #20
    //   751: goto -> 756
    //   754: bipush #20
    //   756: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   759: aload_1
    //   760: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   763: ldc 'skill'
    //   765: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   768: dstore_3
    //   769: aload_1
    //   770: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   773: ldc 'skill'
    //   775: dconst_1
    //   776: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   779: aload_1
    //   780: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   783: dstore #29
    //   785: aload_1
    //   786: invokevirtual m_146908_ : ()F
    //   789: ldc 90.0
    //   791: fadd
    //   792: f2d
    //   793: invokestatic toRadians : (D)D
    //   796: dstore #11
    //   798: aload_1
    //   799: invokevirtual m_146909_ : ()F
    //   802: f2d
    //   803: invokestatic toRadians : (D)D
    //   806: dstore #25
    //   808: fconst_1
    //   809: aload_1
    //   810: invokevirtual m_20205_ : ()F
    //   813: fadd
    //   814: f2d
    //   815: dstore #5
    //   817: aload_1
    //   818: invokevirtual m_20185_ : ()D
    //   821: dload #11
    //   823: invokestatic cos : (D)D
    //   826: dload #25
    //   828: invokestatic cos : (D)D
    //   831: dmul
    //   832: dload #5
    //   834: dmul
    //   835: dadd
    //   836: dstore #7
    //   838: aload_1
    //   839: invokevirtual m_20186_ : ()D
    //   842: aload_1
    //   843: invokevirtual m_20206_ : ()F
    //   846: f2d
    //   847: ldc2_w 0.75
    //   850: dmul
    //   851: dadd
    //   852: dload #25
    //   854: invokestatic sin : (D)D
    //   857: ldc2_w -1.0
    //   860: dmul
    //   861: dload #5
    //   863: dmul
    //   864: dadd
    //   865: dstore #27
    //   867: aload_1
    //   868: invokevirtual m_20189_ : ()D
    //   871: dload #11
    //   873: invokestatic sin : (D)D
    //   876: dload #25
    //   878: invokestatic cos : (D)D
    //   881: dmul
    //   882: dload #5
    //   884: dmul
    //   885: dadd
    //   886: dstore #9
    //   888: aload_1
    //   889: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   892: getfield f_82479_ : D
    //   895: ldc2_w 5.0
    //   898: dmul
    //   899: dstore #21
    //   901: aload_1
    //   902: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   905: getfield f_82480_ : D
    //   908: ldc2_w 5.0
    //   911: dmul
    //   912: dstore #17
    //   914: aload_1
    //   915: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   918: getfield f_82481_ : D
    //   921: ldc2_w 5.0
    //   924: dmul
    //   925: dstore #19
    //   927: aload_0
    //   928: instanceof net/minecraft/server/level/ServerLevel
    //   931: ifeq -> 1262
    //   934: aload_0
    //   935: checkcast net/minecraft/server/level/ServerLevel
    //   938: astore #32
    //   940: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.THROWING_ITEM : Lnet/minecraftforge/registries/RegistryObject;
    //   943: invokevirtual get : ()Ljava/lang/Object;
    //   946: checkcast net/minecraft/world/entity/EntityType
    //   949: aload #32
    //   951: aconst_null
    //   952: aconst_null
    //   953: dload #7
    //   955: dload #27
    //   957: dload #9
    //   959: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   962: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   965: iconst_0
    //   966: iconst_0
    //   967: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   970: astore #33
    //   972: aload #33
    //   974: ifnull -> 1262
    //   977: aload #33
    //   979: aload_0
    //   980: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   985: invokeinterface m_188501_ : ()F
    //   990: ldc_w 360.0
    //   993: fmul
    //   994: invokevirtual m_146922_ : (F)V
    //   997: aload_1
    //   998: aload #33
    //   1000: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1003: aload #33
    //   1005: astore #34
    //   1007: aload #34
    //   1009: aload_1
    //   1010: invokevirtual m_146908_ : ()F
    //   1013: invokevirtual m_146922_ : (F)V
    //   1016: aload #34
    //   1018: aload_1
    //   1019: invokevirtual m_146909_ : ()F
    //   1022: invokevirtual m_146926_ : (F)V
    //   1025: aload #34
    //   1027: aload #34
    //   1029: invokevirtual m_146908_ : ()F
    //   1032: invokevirtual m_5618_ : (F)V
    //   1035: aload #34
    //   1037: aload #34
    //   1039: invokevirtual m_146908_ : ()F
    //   1042: invokevirtual m_5616_ : (F)V
    //   1045: aload #34
    //   1047: aload #34
    //   1049: invokevirtual m_146908_ : ()F
    //   1052: putfield f_19859_ : F
    //   1055: aload #34
    //   1057: aload #34
    //   1059: invokevirtual m_146909_ : ()F
    //   1062: putfield f_19860_ : F
    //   1065: aload #34
    //   1067: instanceof net/minecraft/world/entity/LivingEntity
    //   1070: ifeq -> 1100
    //   1073: aload #34
    //   1075: checkcast net/minecraft/world/entity/LivingEntity
    //   1078: astore #35
    //   1080: aload #35
    //   1082: aload #35
    //   1084: invokevirtual m_146908_ : ()F
    //   1087: putfield f_20884_ : F
    //   1090: aload #35
    //   1092: aload #35
    //   1094: invokevirtual m_146908_ : ()F
    //   1097: putfield f_20886_ : F
    //   1100: aload #33
    //   1102: instanceof net/mcreator/jujutsucraft/entity/ThrowingItemEntity
    //   1105: ifeq -> 1116
    //   1108: aload #33
    //   1110: ldc_w 'rotation1'
    //   1113: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   1116: aload #33
    //   1118: new net/minecraft/world/phys/Vec3
    //   1121: dup
    //   1122: dload #21
    //   1124: dload #17
    //   1126: dload #19
    //   1128: invokespecial <init> : (DDD)V
    //   1131: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1134: aload #33
    //   1136: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1139: ldc_w 'x_power'
    //   1142: dload #21
    //   1144: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1147: aload #33
    //   1149: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1152: ldc_w 'y_power'
    //   1155: dload #17
    //   1157: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1160: aload #33
    //   1162: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1165: ldc_w 'z_power'
    //   1168: dload #19
    //   1170: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1173: aload #33
    //   1175: instanceof net/minecraft/world/entity/LivingEntity
    //   1178: ifeq -> 1233
    //   1181: aload #33
    //   1183: checkcast net/minecraft/world/entity/LivingEntity
    //   1186: astore #34
    //   1188: aload_2
    //   1189: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1192: astore #35
    //   1194: aload #35
    //   1196: iconst_1
    //   1197: invokevirtual m_41764_ : (I)V
    //   1200: aload #34
    //   1202: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1205: aload #35
    //   1207: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   1210: aload #34
    //   1212: instanceof net/minecraft/world/entity/player/Player
    //   1215: ifeq -> 1233
    //   1218: aload #34
    //   1220: checkcast net/minecraft/world/entity/player/Player
    //   1223: astore #36
    //   1225: aload #36
    //   1227: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1230: invokevirtual m_6596_ : ()V
    //   1233: aload #33
    //   1235: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1238: ldc_w 'cnt6'
    //   1241: ldc2_w 2.5
    //   1244: ldc2_w 0.25
    //   1247: dload #15
    //   1249: dmul
    //   1250: dadd
    //   1251: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1254: aload #32
    //   1256: aload #33
    //   1258: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1261: pop
    //   1262: aload_0
    //   1263: ldc2_w 18.0
    //   1266: dload #15
    //   1268: ldc2_w 3.0
    //   1271: dmul
    //   1272: dadd
    //   1273: aload_1
    //   1274: invokevirtual m_146909_ : ()F
    //   1277: f2d
    //   1278: dconst_0
    //   1279: ldc2_w 30.0
    //   1282: ldc2_w 8.0
    //   1285: dload #7
    //   1287: dload #7
    //   1289: dload #21
    //   1291: dsub
    //   1292: dload #27
    //   1294: dload #27
    //   1296: dload #17
    //   1298: dsub
    //   1299: aload_1
    //   1300: invokevirtual m_146908_ : ()F
    //   1303: f2d
    //   1304: dload #9
    //   1306: dload #9
    //   1308: dload #19
    //   1310: dsub
    //   1311: ldc_w 'crit'
    //   1314: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   1317: aload_0
    //   1318: instanceof net/minecraft/world/level/Level
    //   1321: ifeq -> 1420
    //   1324: aload_0
    //   1325: checkcast net/minecraft/world/level/Level
    //   1328: astore #32
    //   1330: aload #32
    //   1332: invokevirtual m_5776_ : ()Z
    //   1335: ifne -> 1382
    //   1338: aload #32
    //   1340: aconst_null
    //   1341: dload #7
    //   1343: dload #27
    //   1345: dload #9
    //   1347: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1350: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1353: new net/minecraft/resources/ResourceLocation
    //   1356: dup
    //   1357: ldc_w 'entity.wither.shoot'
    //   1360: invokespecial <init> : (Ljava/lang/String;)V
    //   1363: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1368: checkcast net/minecraft/sounds/SoundEvent
    //   1371: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1374: fconst_2
    //   1375: fconst_1
    //   1376: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1379: goto -> 1420
    //   1382: aload #32
    //   1384: dload #7
    //   1386: dload #27
    //   1388: dload #9
    //   1390: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1393: new net/minecraft/resources/ResourceLocation
    //   1396: dup
    //   1397: ldc_w 'entity.wither.shoot'
    //   1400: invokespecial <init> : (Ljava/lang/String;)V
    //   1403: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1408: checkcast net/minecraft/sounds/SoundEvent
    //   1411: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1414: fconst_2
    //   1415: fconst_1
    //   1416: iconst_0
    //   1417: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1420: dload #15
    //   1422: ldc2_w 7.5
    //   1425: dcmpl
    //   1426: iflt -> 1696
    //   1429: aload_0
    //   1430: instanceof net/minecraft/world/level/Level
    //   1433: ifeq -> 1536
    //   1436: aload_0
    //   1437: checkcast net/minecraft/world/level/Level
    //   1440: astore #32
    //   1442: aload #32
    //   1444: invokevirtual m_5776_ : ()Z
    //   1447: ifne -> 1496
    //   1450: aload #32
    //   1452: aconst_null
    //   1453: dload #7
    //   1455: dload #27
    //   1457: dload #9
    //   1459: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1462: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1465: new net/minecraft/resources/ResourceLocation
    //   1468: dup
    //   1469: ldc_w 'entity.wither.shoot'
    //   1472: invokespecial <init> : (Ljava/lang/String;)V
    //   1475: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1480: checkcast net/minecraft/sounds/SoundEvent
    //   1483: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1486: fconst_2
    //   1487: ldc_w 0.75
    //   1490: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1493: goto -> 1536
    //   1496: aload #32
    //   1498: dload #7
    //   1500: dload #27
    //   1502: dload #9
    //   1504: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1507: new net/minecraft/resources/ResourceLocation
    //   1510: dup
    //   1511: ldc_w 'entity.wither.shoot'
    //   1514: invokespecial <init> : (Ljava/lang/String;)V
    //   1517: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1522: checkcast net/minecraft/sounds/SoundEvent
    //   1525: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1528: fconst_2
    //   1529: ldc_w 0.75
    //   1532: iconst_0
    //   1533: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1536: dload #15
    //   1538: ldc2_w 10.0
    //   1541: dcmpl
    //   1542: iflt -> 1696
    //   1545: aload_0
    //   1546: instanceof net/minecraft/world/level/Level
    //   1549: ifeq -> 1648
    //   1552: aload_0
    //   1553: checkcast net/minecraft/world/level/Level
    //   1556: astore #32
    //   1558: aload #32
    //   1560: invokevirtual m_5776_ : ()Z
    //   1563: ifne -> 1610
    //   1566: aload #32
    //   1568: aconst_null
    //   1569: dload #7
    //   1571: dload #27
    //   1573: dload #9
    //   1575: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1578: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1581: new net/minecraft/resources/ResourceLocation
    //   1584: dup
    //   1585: ldc_w 'entity.generic.explode'
    //   1588: invokespecial <init> : (Ljava/lang/String;)V
    //   1591: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1596: checkcast net/minecraft/sounds/SoundEvent
    //   1599: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1602: fconst_2
    //   1603: fconst_1
    //   1604: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1607: goto -> 1648
    //   1610: aload #32
    //   1612: dload #7
    //   1614: dload #27
    //   1616: dload #9
    //   1618: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1621: new net/minecraft/resources/ResourceLocation
    //   1624: dup
    //   1625: ldc_w 'entity.generic.explode'
    //   1628: invokespecial <init> : (Ljava/lang/String;)V
    //   1631: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1636: checkcast net/minecraft/sounds/SoundEvent
    //   1639: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1642: fconst_2
    //   1643: fconst_1
    //   1644: iconst_0
    //   1645: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1648: aload_0
    //   1649: ldc2_w 18.0
    //   1652: aload_1
    //   1653: invokevirtual m_146909_ : ()F
    //   1656: f2d
    //   1657: dconst_0
    //   1658: ldc2_w 10.0
    //   1661: ldc2_w 4.0
    //   1664: dload #7
    //   1666: dload #7
    //   1668: dload #21
    //   1670: dsub
    //   1671: dload #27
    //   1673: dload #27
    //   1675: dload #17
    //   1677: dsub
    //   1678: aload_1
    //   1679: invokevirtual m_146908_ : ()F
    //   1682: f2d
    //   1683: dload #9
    //   1685: dload #9
    //   1687: dload #19
    //   1689: dsub
    //   1690: ldc_w 'cloud'
    //   1693: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   1696: aload_1
    //   1697: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1700: ldc 'skill'
    //   1702: dload_3
    //   1703: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1706: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #29	-> 0
    //   #30	-> 4
    //   #31	-> 5
    //   #32	-> 9
    //   #33	-> 11
    //   #34	-> 14
    //   #35	-> 17
    //   #36	-> 20
    //   #37	-> 23
    //   #38	-> 26
    //   #39	-> 29
    //   #40	-> 32
    //   #41	-> 35
    //   #42	-> 38
    //   #43	-> 41
    //   #44	-> 44
    //   #45	-> 47
    //   #46	-> 50
    //   #47	-> 53
    //   #48	-> 89
    //   #49	-> 123
    //   #50	-> 132
    //   #51	-> 165
    //   #52	-> 196
    //   #53	-> 209
    //   #54	-> 217
    //   #55	-> 223
    //   #56	-> 233
    //   #57	-> 248
    //   #59	-> 256
    //   #60	-> 269
    //   #62	-> 281
    //   #63	-> 317
    //   #64	-> 351
    //   #65	-> 360
    //   #66	-> 393
    //   #67	-> 424
    //   #68	-> 437
    //   #69	-> 445
    //   #70	-> 451
    //   #71	-> 461
    //   #72	-> 476
    //   #74	-> 484
    //   #75	-> 497
    //   #78	-> 506
    //   #79	-> 519
    //   #80	-> 543
    //   #81	-> 551
    //   #83	-> 581
    //   #84	-> 614
    //   #85	-> 634
    //   #86	-> 667
    //   #87	-> 693
    //   #88	-> 698
    //   #89	-> 711
    //   #90	-> 759
    //   #91	-> 769
    //   #92	-> 779
    //   #93	-> 785
    //   #94	-> 798
    //   #95	-> 808
    //   #96	-> 817
    //   #97	-> 838
    //   #98	-> 867
    //   #99	-> 888
    //   #100	-> 901
    //   #101	-> 914
    //   #102	-> 927
    //   #103	-> 940
    //   #104	-> 972
    //   #105	-> 977
    //   #106	-> 997
    //   #108	-> 1003
    //   #109	-> 1007
    //   #110	-> 1016
    //   #111	-> 1025
    //   #112	-> 1035
    //   #113	-> 1045
    //   #114	-> 1055
    //   #115	-> 1065
    //   #116	-> 1080
    //   #117	-> 1090
    //   #120	-> 1100
    //   #121	-> 1108
    //   #123	-> 1116
    //   #124	-> 1134
    //   #125	-> 1147
    //   #126	-> 1160
    //   #127	-> 1173
    //   #128	-> 1188
    //   #129	-> 1194
    //   #130	-> 1200
    //   #131	-> 1210
    //   #132	-> 1225
    //   #134	-> 1233
    //   #135	-> 1254
    //   #138	-> 1262
    //   #139	-> 1317
    //   #140	-> 1330
    //   #141	-> 1338
    //   #143	-> 1382
    //   #146	-> 1420
    //   #147	-> 1429
    //   #148	-> 1442
    //   #149	-> 1450
    //   #151	-> 1496
    //   #154	-> 1536
    //   #155	-> 1545
    //   #156	-> 1558
    //   #157	-> 1566
    //   #159	-> 1610
    //   #162	-> 1648
    //   #165	-> 1696
    //   #167	-> 1706
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   66	8	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   102	8	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   145	8	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   178	8	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   248	8	36	_player	Lnet/minecraft/world/entity/player/Player;
    //   217	39	35	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   209	47	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   269	9	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   294	8	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   330	8	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   373	8	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   406	8	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   476	8	36	_player	Lnet/minecraft/world/entity/player/Player;
    //   445	39	35	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   437	47	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   497	9	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   532	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   594	40	32	_livingEntity29	Lnet/minecraft/world/entity/LivingEntity;
    //   647	46	32	_livingEntity31	Lnet/minecraft/world/entity/LivingEntity;
    //   738	16	33	_plr	Lnet/minecraft/world/entity/player/Player;
    //   711	48	32	_player	Lnet/minecraft/world/entity/player/Player;
    //   1080	20	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1007	93	34	_ent	Lnet/minecraft/world/entity/Entity;
    //   1225	8	36	_player	Lnet/minecraft/world/entity/player/Player;
    //   1194	39	35	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   1188	45	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   972	290	33	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   940	322	32	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1330	90	32	_level	Lnet/minecraft/world/level/Level;
    //   1442	94	32	_level	Lnet/minecraft/world/level/Level;
    //   1558	90	32	_level	Lnet/minecraft/world/level/Level;
    //   0	1707	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1707	1	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1698	2	item_a	Lnet/minecraft/world/item/ItemStack;
    //   11	1696	3	old_skill	D
    //   14	1693	5	distance	D
    //   17	1690	7	x_pos	D
    //   20	1687	9	z_pos	D
    //   23	1684	11	yaw	D
    //   26	1681	13	dis	D
    //   29	1678	15	CNT6	D
    //   32	1675	17	y_power	D
    //   35	1672	19	z_power	D
    //   38	1669	21	x_power	D
    //   41	1666	23	entity_size	D
    //   44	1663	25	pitch	D
    //   47	1660	27	y_pos	D
    //   50	1657	29	range	D
    //   53	1654	31	target_entity	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DragonBoneRightclickedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */