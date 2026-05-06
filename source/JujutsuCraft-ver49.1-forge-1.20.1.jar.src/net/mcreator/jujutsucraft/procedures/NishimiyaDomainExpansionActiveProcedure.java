package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class NishimiyaDomainExpansionActiveProcedure {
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
    //   35: aload_0
    //   36: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   39: getfield DomainExpansionRadius : D
    //   42: ldc2_w 2.0
    //   45: dmul
    //   46: dstore #9
    //   48: aload_1
    //   49: instanceof net/minecraft/world/entity/LivingEntity
    //   52: ifeq -> 99
    //   55: aload_1
    //   56: checkcast net/minecraft/world/entity/LivingEntity
    //   59: astore #21
    //   61: aload #21
    //   63: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   66: invokevirtual get : ()Ljava/lang/Object;
    //   69: checkcast net/minecraft/world/effect/MobEffect
    //   72: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   75: ifeq -> 99
    //   78: aload #21
    //   80: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   83: invokevirtual get : ()Ljava/lang/Object;
    //   86: checkcast net/minecraft/world/effect/MobEffect
    //   89: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   92: invokevirtual m_19557_ : ()I
    //   95: i2d
    //   96: goto -> 100
    //   99: dconst_0
    //   100: dstore_3
    //   101: aload_1
    //   102: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   105: ldc 'Failed'
    //   107: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   110: ifne -> 1296
    //   113: dload_3
    //   114: ldc2_w 60.0
    //   117: drem
    //   118: ldc2_w 20.0
    //   121: dcmpl
    //   122: ifne -> 1296
    //   125: bipush #40
    //   127: aload_1
    //   128: instanceof net/minecraft/world/entity/LivingEntity
    //   131: ifeq -> 165
    //   134: aload_1
    //   135: checkcast net/minecraft/world/entity/LivingEntity
    //   138: astore #21
    //   140: aload #21
    //   142: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   145: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   148: ifeq -> 165
    //   151: aload #21
    //   153: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   156: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   159: invokevirtual m_19564_ : ()I
    //   162: goto -> 166
    //   165: iconst_0
    //   166: iconst_4
    //   167: imul
    //   168: iadd
    //   169: i2d
    //   170: dstore #5
    //   172: iconst_0
    //   173: istore #21
    //   175: iload #21
    //   177: bipush #8
    //   179: if_icmpge -> 1296
    //   182: invokestatic random : ()D
    //   185: ldc2_w 0.5
    //   188: dcmpg
    //   189: ifge -> 1290
    //   192: new java/util/concurrent/atomic/AtomicReference
    //   195: dup
    //   196: invokespecial <init> : ()V
    //   199: astore #22
    //   201: aload_1
    //   202: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
    //   205: aconst_null
    //   206: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   209: aload #22
    //   211: dup
    //   212: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
    //   215: pop
    //   216: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   221: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   224: aload #22
    //   226: invokevirtual get : ()Ljava/lang/Object;
    //   229: ifnull -> 299
    //   232: iconst_0
    //   233: istore #23
    //   235: iload #23
    //   237: aload #22
    //   239: invokevirtual get : ()Ljava/lang/Object;
    //   242: checkcast net/minecraftforge/items/IItemHandler
    //   245: invokeinterface getSlots : ()I
    //   250: if_icmpge -> 299
    //   253: aload #22
    //   255: invokevirtual get : ()Ljava/lang/Object;
    //   258: checkcast net/minecraftforge/items/IItemHandler
    //   261: iload #23
    //   263: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
    //   268: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   271: astore #24
    //   273: aload #24
    //   275: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   278: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   281: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   284: if_acmpeq -> 293
    //   287: dload #19
    //   289: dconst_1
    //   290: dadd
    //   291: dstore #19
    //   293: iinc #23, 1
    //   296: goto -> 235
    //   299: dload #19
    //   301: dconst_0
    //   302: dcmpl
    //   303: ifle -> 433
    //   306: invokestatic random : ()D
    //   309: dload #19
    //   311: dmul
    //   312: invokestatic ceil : (D)D
    //   315: dstore #7
    //   317: dconst_0
    //   318: dstore #19
    //   320: new java/util/concurrent/atomic/AtomicReference
    //   323: dup
    //   324: invokespecial <init> : ()V
    //   327: astore #22
    //   329: aload_1
    //   330: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
    //   333: aconst_null
    //   334: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   337: aload #22
    //   339: dup
    //   340: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
    //   343: pop
    //   344: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   349: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   352: aload #22
    //   354: invokevirtual get : ()Ljava/lang/Object;
    //   357: ifnull -> 430
    //   360: iconst_0
    //   361: istore #23
    //   363: iload #23
    //   365: aload #22
    //   367: invokevirtual get : ()Ljava/lang/Object;
    //   370: checkcast net/minecraftforge/items/IItemHandler
    //   373: invokeinterface getSlots : ()I
    //   378: if_icmpge -> 430
    //   381: aload #22
    //   383: invokevirtual get : ()Ljava/lang/Object;
    //   386: checkcast net/minecraftforge/items/IItemHandler
    //   389: iload #23
    //   391: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
    //   396: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   399: astore #24
    //   401: dload #19
    //   403: dconst_1
    //   404: dadd
    //   405: dstore #19
    //   407: dload #19
    //   409: dload #7
    //   411: dcmpl
    //   412: iflt -> 424
    //   415: aload #24
    //   417: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   420: astore_2
    //   421: goto -> 430
    //   424: iinc #23, 1
    //   427: goto -> 363
    //   430: goto -> 703
    //   433: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   436: iconst_1
    //   437: bipush #10
    //   439: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
    //   442: i2d
    //   443: dstore #11
    //   445: dload #11
    //   447: dconst_1
    //   448: dcmpl
    //   449: ifne -> 469
    //   452: new net/minecraft/world/item/ItemStack
    //   455: dup
    //   456: getstatic net/minecraft/world/item/Items.f_42430_ : Lnet/minecraft/world/item/Item;
    //   459: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   462: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   465: astore_2
    //   466: goto -> 703
    //   469: dload #11
    //   471: ldc2_w 2.0
    //   474: dcmpl
    //   475: ifne -> 495
    //   478: new net/minecraft/world/item/ItemStack
    //   481: dup
    //   482: getstatic net/minecraft/world/item/Items.f_42434_ : Lnet/minecraft/world/item/Item;
    //   485: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   488: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   491: astore_2
    //   492: goto -> 703
    //   495: dload #11
    //   497: ldc2_w 3.0
    //   500: dcmpl
    //   501: ifne -> 521
    //   504: new net/minecraft/world/item/ItemStack
    //   507: dup
    //   508: getstatic net/minecraft/world/item/Items.f_42433_ : Lnet/minecraft/world/item/Item;
    //   511: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   514: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   517: astore_2
    //   518: goto -> 703
    //   521: dload #11
    //   523: ldc2_w 4.0
    //   526: dcmpl
    //   527: ifne -> 547
    //   530: new net/minecraft/world/item/ItemStack
    //   533: dup
    //   534: getstatic net/minecraft/world/item/Items.f_42614_ : Lnet/minecraft/world/item/Item;
    //   537: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   540: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   543: astore_2
    //   544: goto -> 703
    //   547: dload #11
    //   549: ldc2_w 5.0
    //   552: dcmpl
    //   553: ifne -> 573
    //   556: new net/minecraft/world/item/ItemStack
    //   559: dup
    //   560: getstatic net/minecraft/world/item/Items.f_42590_ : Lnet/minecraft/world/item/Item;
    //   563: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   566: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   569: astore_2
    //   570: goto -> 703
    //   573: dload #11
    //   575: ldc2_w 6.0
    //   578: dcmpl
    //   579: ifne -> 599
    //   582: new net/minecraft/world/item/ItemStack
    //   585: dup
    //   586: getstatic net/minecraft/world/item/Items.f_151049_ : Lnet/minecraft/world/item/Item;
    //   589: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   592: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   595: astore_2
    //   596: goto -> 703
    //   599: dload #11
    //   601: ldc2_w 7.0
    //   604: dcmpl
    //   605: ifne -> 631
    //   608: new net/minecraft/world/item/ItemStack
    //   611: dup
    //   612: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.BROOM : Lnet/minecraftforge/registries/RegistryObject;
    //   615: invokevirtual get : ()Ljava/lang/Object;
    //   618: checkcast net/minecraft/world/level/ItemLike
    //   621: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   624: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   627: astore_2
    //   628: goto -> 703
    //   631: dload #11
    //   633: ldc2_w 8.0
    //   636: dcmpl
    //   637: ifne -> 657
    //   640: new net/minecraft/world/item/ItemStack
    //   643: dup
    //   644: getstatic net/minecraft/world/level/block/Blocks.f_50310_ : Lnet/minecraft/world/level/block/Block;
    //   647: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   650: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   653: astore_2
    //   654: goto -> 703
    //   657: dload #11
    //   659: ldc2_w 9.0
    //   662: dcmpl
    //   663: ifne -> 683
    //   666: new net/minecraft/world/item/ItemStack
    //   669: dup
    //   670: getstatic net/minecraft/world/item/Items.f_42544_ : Lnet/minecraft/world/item/Item;
    //   673: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   676: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   679: astore_2
    //   680: goto -> 703
    //   683: new net/minecraft/world/item/ItemStack
    //   686: dup
    //   687: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.KNIFE : Lnet/minecraftforge/registries/RegistryObject;
    //   690: invokevirtual get : ()Ljava/lang/Object;
    //   693: checkcast net/minecraft/world/level/ItemLike
    //   696: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   699: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   702: astore_2
    //   703: invokestatic random : ()D
    //   706: ldc2_w 360.0
    //   709: dmul
    //   710: invokestatic toRadians : (D)D
    //   713: dstore #7
    //   715: aload_1
    //   716: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   719: ldc 'x_pos_doma'
    //   721: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   724: dload #7
    //   726: invokestatic sin : (D)D
    //   729: dload #9
    //   731: ldc2_w 2.0
    //   734: ddiv
    //   735: ldc2_w 4.0
    //   738: dsub
    //   739: dmul
    //   740: dadd
    //   741: dstore #13
    //   743: aload_1
    //   744: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   747: ldc_w 'y_pos_doma'
    //   750: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   753: dstore #15
    //   755: aload_1
    //   756: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   759: ldc_w 'z_pos_doma'
    //   762: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   765: dload #7
    //   767: invokestatic cos : (D)D
    //   770: dload #9
    //   772: ldc2_w 2.0
    //   775: ddiv
    //   776: ldc2_w 4.0
    //   779: dsub
    //   780: dmul
    //   781: dadd
    //   782: dstore #17
    //   784: aload_0
    //   785: instanceof net/minecraft/server/level/ServerLevel
    //   788: ifeq -> 1290
    //   791: aload_0
    //   792: checkcast net/minecraft/server/level/ServerLevel
    //   795: astore #22
    //   797: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ROZETSU_SHIKIGAMI : Lnet/minecraftforge/registries/RegistryObject;
    //   800: invokevirtual get : ()Ljava/lang/Object;
    //   803: checkcast net/minecraft/world/entity/EntityType
    //   806: aload #22
    //   808: aconst_null
    //   809: aconst_null
    //   810: dload #13
    //   812: dload #15
    //   814: dload #17
    //   816: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   819: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   822: iconst_0
    //   823: iconst_0
    //   824: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   827: astore #23
    //   829: aload #23
    //   831: ifnull -> 1290
    //   834: aload #23
    //   836: aload_0
    //   837: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   842: invokeinterface m_188501_ : ()F
    //   847: ldc_w 360.0
    //   850: fmul
    //   851: invokevirtual m_146922_ : (F)V
    //   854: aload #23
    //   856: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   859: ldc_w 'OWNER_UUID'
    //   862: aload_1
    //   863: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   866: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   869: aload #23
    //   871: instanceof net/minecraft/world/entity/LivingEntity
    //   874: ifeq -> 912
    //   877: aload #23
    //   879: checkcast net/minecraft/world/entity/LivingEntity
    //   882: astore #24
    //   884: aload #24
    //   886: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   889: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   892: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   895: ifeq -> 912
    //   898: aload #24
    //   900: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   903: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   906: ldc2_w 20.0
    //   909: invokevirtual m_22100_ : (D)V
    //   912: aload #23
    //   914: instanceof net/minecraft/world/entity/LivingEntity
    //   917: ifeq -> 1086
    //   920: aload #23
    //   922: checkcast net/minecraft/world/entity/LivingEntity
    //   925: astore #24
    //   927: aload #24
    //   929: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   932: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   935: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   938: ifeq -> 1086
    //   941: aload #24
    //   943: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   946: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   949: aload #23
    //   951: instanceof net/minecraft/world/entity/LivingEntity
    //   954: ifeq -> 992
    //   957: aload #23
    //   959: checkcast net/minecraft/world/entity/LivingEntity
    //   962: astore #25
    //   964: aload #25
    //   966: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   969: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   972: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   975: ifeq -> 992
    //   978: aload #25
    //   980: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   983: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   986: invokevirtual m_22115_ : ()D
    //   989: goto -> 993
    //   992: dconst_0
    //   993: aload_1
    //   994: instanceof net/minecraft/world/entity/LivingEntity
    //   997: ifeq -> 1034
    //   1000: aload_1
    //   1001: checkcast net/minecraft/world/entity/LivingEntity
    //   1004: astore #26
    //   1006: aload #26
    //   1008: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1011: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1014: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1017: ifeq -> 1034
    //   1020: aload #26
    //   1022: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1025: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1028: invokevirtual m_22115_ : ()D
    //   1031: goto -> 1035
    //   1034: dconst_0
    //   1035: aload_1
    //   1036: instanceof net/minecraft/world/entity/LivingEntity
    //   1039: ifeq -> 1073
    //   1042: aload_1
    //   1043: checkcast net/minecraft/world/entity/LivingEntity
    //   1046: astore #27
    //   1048: aload #27
    //   1050: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1053: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1056: ifeq -> 1073
    //   1059: aload #27
    //   1061: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1064: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1067: invokevirtual m_19564_ : ()I
    //   1070: goto -> 1074
    //   1073: iconst_0
    //   1074: iconst_3
    //   1075: imul
    //   1076: i2d
    //   1077: dadd
    //   1078: ldc2_w 0.5
    //   1081: dmul
    //   1082: dadd
    //   1083: invokevirtual m_22100_ : (D)V
    //   1086: aload #23
    //   1088: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1091: ldc_w 'friend_num'
    //   1094: aload_1
    //   1095: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1098: ldc_w 'friend_num'
    //   1101: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1104: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1107: aload #23
    //   1109: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1112: ldc_w 'friend_num_worker'
    //   1115: aload_1
    //   1116: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1119: ldc_w 'friend_num'
    //   1122: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1125: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1128: aload #23
    //   1130: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1133: ldc_w 'Player'
    //   1136: aload_1
    //   1137: instanceof net/minecraft/world/entity/player/Player
    //   1140: ifne -> 1156
    //   1143: aload_1
    //   1144: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1147: ldc_w 'Player'
    //   1150: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1153: ifeq -> 1160
    //   1156: iconst_1
    //   1157: goto -> 1161
    //   1160: iconst_0
    //   1161: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1164: aload #23
    //   1166: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1169: ldc_w 'Shikigami'
    //   1172: iconst_1
    //   1173: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1176: aload #23
    //   1178: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1181: ldc_w 'domain_entity'
    //   1184: iconst_1
    //   1185: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1188: aload #23
    //   1190: instanceof net/mcreator/jujutsucraft/entity/RozetsuShikigamiEntity
    //   1193: ifeq -> 1211
    //   1196: aload #23
    //   1198: checkcast net/mcreator/jujutsucraft/entity/RozetsuShikigamiEntity
    //   1201: astore #24
    //   1203: aload #24
    //   1205: ldc_w 'clear'
    //   1208: invokevirtual setTexture : (Ljava/lang/String;)V
    //   1211: aload #23
    //   1213: instanceof net/minecraft/world/entity/LivingEntity
    //   1216: ifeq -> 1271
    //   1219: aload #23
    //   1221: checkcast net/minecraft/world/entity/LivingEntity
    //   1224: astore #24
    //   1226: aload_2
    //   1227: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1230: astore #25
    //   1232: aload #25
    //   1234: iconst_1
    //   1235: invokevirtual m_41764_ : (I)V
    //   1238: aload #24
    //   1240: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1243: aload #25
    //   1245: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   1248: aload #24
    //   1250: instanceof net/minecraft/world/entity/player/Player
    //   1253: ifeq -> 1271
    //   1256: aload #24
    //   1258: checkcast net/minecraft/world/entity/player/Player
    //   1261: astore #26
    //   1263: aload #26
    //   1265: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1268: invokevirtual m_6596_ : ()V
    //   1271: aload #23
    //   1273: ldc_w ''
    //   1276: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1279: invokevirtual m_6593_ : (Lnet/minecraft/network/chat/Component;)V
    //   1282: aload #22
    //   1284: aload #23
    //   1286: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1289: pop
    //   1290: iinc #21, 1
    //   1293: goto -> 175
    //   1296: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #33	-> 0
    //   #34	-> 4
    //   #35	-> 5
    //   #36	-> 9
    //   #37	-> 11
    //   #38	-> 14
    //   #39	-> 17
    //   #40	-> 20
    //   #41	-> 23
    //   #42	-> 26
    //   #43	-> 29
    //   #44	-> 32
    //   #45	-> 35
    //   #46	-> 48
    //   #47	-> 101
    //   #48	-> 113
    //   #49	-> 125
    //   #50	-> 172
    //   #51	-> 182
    //   #53	-> 192
    //   #54	-> 201
    //   #55	-> 224
    //   #56	-> 232
    //   #57	-> 253
    //   #58	-> 273
    //   #59	-> 287
    //   #56	-> 293
    //   #64	-> 299
    //   #65	-> 306
    //   #66	-> 317
    //   #68	-> 320
    //   #69	-> 329
    //   #70	-> 352
    //   #71	-> 360
    //   #72	-> 381
    //   #73	-> 401
    //   #74	-> 407
    //   #75	-> 415
    //   #76	-> 421
    //   #71	-> 424
    //   #80	-> 430
    //   #82	-> 433
    //   #83	-> 445
    //   #84	-> 452
    //   #85	-> 469
    //   #86	-> 478
    //   #87	-> 495
    //   #88	-> 504
    //   #89	-> 521
    //   #90	-> 530
    //   #91	-> 547
    //   #92	-> 556
    //   #93	-> 573
    //   #94	-> 582
    //   #95	-> 599
    //   #96	-> 608
    //   #97	-> 631
    //   #98	-> 640
    //   #99	-> 657
    //   #100	-> 666
    //   #102	-> 683
    //   #105	-> 703
    //   #106	-> 715
    //   #107	-> 743
    //   #108	-> 755
    //   #109	-> 784
    //   #110	-> 797
    //   #111	-> 829
    //   #112	-> 834
    //   #113	-> 854
    //   #114	-> 869
    //   #115	-> 898
    //   #116	-> 912
    //   #117	-> 941
    //   #118	-> 978
    //   #119	-> 992
    //   #120	-> 993
    //   #121	-> 1035
    //   #117	-> 1083
    //   #122	-> 1086
    //   #123	-> 1107
    //   #124	-> 1128
    //   #125	-> 1164
    //   #126	-> 1176
    //   #127	-> 1188
    //   #128	-> 1203
    //   #129	-> 1211
    //   #130	-> 1226
    //   #131	-> 1232
    //   #132	-> 1238
    //   #133	-> 1248
    //   #134	-> 1263
    //   #136	-> 1271
    //   #137	-> 1282
    //   #50	-> 1290
    //   #144	-> 1296
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   61	38	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   140	25	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   273	20	24	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
    //   235	64	23	_idx	I
    //   201	98	22	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
    //   401	23	24	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
    //   363	67	23	_idx	I
    //   329	101	22	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
    //   884	28	24	_livingEntity17	Lnet/minecraft/world/entity/LivingEntity;
    //   964	28	25	_livingEntity19	Lnet/minecraft/world/entity/LivingEntity;
    //   1006	28	26	_livingEntity20	Lnet/minecraft/world/entity/LivingEntity;
    //   1048	25	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   927	159	24	_livingEntity23	Lnet/minecraft/world/entity/LivingEntity;
    //   1203	8	24	animatable	Lnet/mcreator/jujutsucraft/entity/RozetsuShikigamiEntity;
    //   1263	8	26	_player	Lnet/minecraft/world/entity/player/Player;
    //   1232	39	25	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   1226	45	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   829	461	23	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   797	493	22	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   175	1121	21	index0	I
    //   0	1297	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1297	1	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1288	2	item_a	Lnet/minecraft/world/item/ItemStack;
    //   11	1286	3	ticks	D
    //   14	1283	5	HP	D
    //   17	1280	7	num1	D
    //   20	1277	9	range	D
    //   23	1274	11	rnd	D
    //   26	1271	13	x_pos	D
    //   29	1268	15	y_pos	D
    //   32	1265	17	z_pos	D
    //   35	1262	19	num2	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   201	98	22	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
    //   329	101	22	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\NishimiyaDomainExpansionActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */