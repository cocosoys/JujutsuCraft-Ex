/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class InstantSpiritBodyofDistortedKillingEffectOnEffectActiveTickProcedure {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*     */     // Byte code:
/*     */     //   0: aload_1
/*     */     //   1: ifnonnull -> 5
/*     */     //   4: return
/*     */     //   5: iconst_0
/*     */     //   6: istore_2
/*     */     //   7: iconst_0
/*     */     //   8: istore_3
/*     */     //   9: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   12: astore #4
/*     */     //   14: dconst_0
/*     */     //   15: dstore #5
/*     */     //   17: dconst_0
/*     */     //   18: dstore #7
/*     */     //   20: dconst_0
/*     */     //   21: dstore #9
/*     */     //   23: dconst_0
/*     */     //   24: dstore #11
/*     */     //   26: dconst_0
/*     */     //   27: dstore #13
/*     */     //   29: dconst_0
/*     */     //   30: dstore #15
/*     */     //   32: dconst_0
/*     */     //   33: dstore #17
/*     */     //   35: dconst_0
/*     */     //   36: dstore #19
/*     */     //   38: dconst_0
/*     */     //   39: dstore #21
/*     */     //   41: dconst_0
/*     */     //   42: dstore #23
/*     */     //   44: dconst_0
/*     */     //   45: dstore #25
/*     */     //   47: aload_1
/*     */     //   48: instanceof net/minecraft/world/entity/player/Player
/*     */     //   51: istore_2
/*     */     //   52: aload_1
/*     */     //   53: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   56: ifeq -> 103
/*     */     //   59: aload_1
/*     */     //   60: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   63: astore #27
/*     */     //   65: aload #27
/*     */     //   67: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   70: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   73: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   76: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   79: ifeq -> 103
/*     */     //   82: aload #27
/*     */     //   84: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   87: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   90: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   93: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   96: invokevirtual m_19557_ : ()I
/*     */     //   99: i2d
/*     */     //   100: goto -> 104
/*     */     //   103: dconst_0
/*     */     //   104: dstore #25
/*     */     //   106: iload_2
/*     */     //   107: ifeq -> 1397
/*     */     //   110: aload_1
/*     */     //   111: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   114: ifeq -> 134
/*     */     //   117: aload_1
/*     */     //   118: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   121: astore #27
/*     */     //   123: aload #27
/*     */     //   125: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   128: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   131: goto -> 137
/*     */     //   134: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   137: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   140: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   143: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   146: if_acmpeq -> 538
/*     */     //   149: new net/minecraft/world/item/ItemStack
/*     */     //   152: dup
/*     */     //   153: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   156: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   159: checkcast net/minecraft/world/level/ItemLike
/*     */     //   162: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*     */     //   165: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   168: astore #4
/*     */     //   170: aload #4
/*     */     //   172: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   175: ldc 'effect_item'
/*     */     //   177: iconst_1
/*     */     //   178: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   181: aload_1
/*     */     //   182: instanceof net/minecraft/world/entity/player/Player
/*     */     //   185: ifeq -> 242
/*     */     //   188: aload_1
/*     */     //   189: checkcast net/minecraft/world/entity/player/Player
/*     */     //   192: astore #28
/*     */     //   194: aload_1
/*     */     //   195: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   198: ifeq -> 218
/*     */     //   201: aload_1
/*     */     //   202: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   205: astore #30
/*     */     //   207: aload #30
/*     */     //   209: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   212: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   215: goto -> 221
/*     */     //   218: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   221: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   224: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   227: astore #29
/*     */     //   229: aload #29
/*     */     //   231: iconst_1
/*     */     //   232: invokevirtual m_41764_ : (I)V
/*     */     //   235: aload #28
/*     */     //   237: aload #29
/*     */     //   239: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   242: aload_1
/*     */     //   243: astore #28
/*     */     //   245: aload #28
/*     */     //   247: instanceof net/minecraft/world/entity/player/Player
/*     */     //   250: ifeq -> 289
/*     */     //   253: aload #28
/*     */     //   255: checkcast net/minecraft/world/entity/player/Player
/*     */     //   258: astore #29
/*     */     //   260: aload #29
/*     */     //   262: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   265: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*     */     //   268: iconst_3
/*     */     //   269: aload #4
/*     */     //   271: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   274: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*     */     //   277: pop
/*     */     //   278: aload #29
/*     */     //   280: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   283: invokevirtual m_6596_ : ()V
/*     */     //   286: goto -> 317
/*     */     //   289: aload #28
/*     */     //   291: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   294: ifeq -> 317
/*     */     //   297: aload #28
/*     */     //   299: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   302: astore #30
/*     */     //   304: aload #30
/*     */     //   306: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   309: aload #4
/*     */     //   311: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   314: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   317: new java/util/concurrent/atomic/AtomicReference
/*     */     //   320: dup
/*     */     //   321: invokespecial <init> : ()V
/*     */     //   324: astore #28
/*     */     //   326: aload_1
/*     */     //   327: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   330: aconst_null
/*     */     //   331: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   334: aload #28
/*     */     //   336: dup
/*     */     //   337: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   340: pop
/*     */     //   341: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*     */     //   346: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*     */     //   349: aload #28
/*     */     //   351: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   354: ifnull -> 538
/*     */     //   357: iconst_0
/*     */     //   358: istore #29
/*     */     //   360: iload #29
/*     */     //   362: aload #28
/*     */     //   364: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   367: checkcast net/minecraftforge/items/IItemHandler
/*     */     //   370: invokeinterface getSlots : ()I
/*     */     //   375: if_icmpge -> 538
/*     */     //   378: aload #28
/*     */     //   380: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   383: checkcast net/minecraftforge/items/IItemHandler
/*     */     //   386: iload #29
/*     */     //   388: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
/*     */     //   393: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   396: astore #30
/*     */     //   398: aload #30
/*     */     //   400: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   403: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   406: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   409: if_acmpne -> 532
/*     */     //   412: aload_1
/*     */     //   413: astore #31
/*     */     //   415: aload #31
/*     */     //   417: instanceof net/minecraft/world/entity/player/Player
/*     */     //   420: ifeq -> 459
/*     */     //   423: aload #31
/*     */     //   425: checkcast net/minecraft/world/entity/player/Player
/*     */     //   428: astore #32
/*     */     //   430: aload #32
/*     */     //   432: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   435: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*     */     //   438: iconst_3
/*     */     //   439: aload #30
/*     */     //   441: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   444: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*     */     //   447: pop
/*     */     //   448: aload #32
/*     */     //   450: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   453: invokevirtual m_6596_ : ()V
/*     */     //   456: goto -> 487
/*     */     //   459: aload #31
/*     */     //   461: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   464: ifeq -> 487
/*     */     //   467: aload #31
/*     */     //   469: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   472: astore #33
/*     */     //   474: aload #33
/*     */     //   476: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   479: aload #30
/*     */     //   481: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   484: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   487: aload_1
/*     */     //   488: instanceof net/minecraft/world/entity/player/Player
/*     */     //   491: ifeq -> 529
/*     */     //   494: aload_1
/*     */     //   495: checkcast net/minecraft/world/entity/player/Player
/*     */     //   498: astore #31
/*     */     //   500: aload #30
/*     */     //   502: astore #32
/*     */     //   504: aload #31
/*     */     //   506: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   509: aload #32
/*     */     //   511: <illegal opcode> test : (Lnet/minecraft/world/item/ItemStack;)Ljava/util/function/Predicate;
/*     */     //   516: iconst_1
/*     */     //   517: aload #31
/*     */     //   519: getfield f_36095_ : Lnet/minecraft/world/inventory/InventoryMenu;
/*     */     //   522: invokevirtual m_39730_ : ()Lnet/minecraft/world/inventory/CraftingContainer;
/*     */     //   525: invokevirtual m_36022_ : (Ljava/util/function/Predicate;ILnet/minecraft/world/Container;)I
/*     */     //   528: pop
/*     */     //   529: goto -> 538
/*     */     //   532: iinc #29, 1
/*     */     //   535: goto -> 360
/*     */     //   538: aload_1
/*     */     //   539: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   542: ifeq -> 562
/*     */     //   545: aload_1
/*     */     //   546: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   549: astore #27
/*     */     //   551: aload #27
/*     */     //   553: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   556: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   559: goto -> 565
/*     */     //   562: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   565: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   568: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   571: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   574: if_acmpeq -> 966
/*     */     //   577: new net/minecraft/world/item/ItemStack
/*     */     //   580: dup
/*     */     //   581: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   584: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   587: checkcast net/minecraft/world/level/ItemLike
/*     */     //   590: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*     */     //   593: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   596: astore #4
/*     */     //   598: aload #4
/*     */     //   600: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   603: ldc 'effect_item'
/*     */     //   605: iconst_1
/*     */     //   606: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   609: aload_1
/*     */     //   610: instanceof net/minecraft/world/entity/player/Player
/*     */     //   613: ifeq -> 670
/*     */     //   616: aload_1
/*     */     //   617: checkcast net/minecraft/world/entity/player/Player
/*     */     //   620: astore #28
/*     */     //   622: aload_1
/*     */     //   623: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   626: ifeq -> 646
/*     */     //   629: aload_1
/*     */     //   630: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   633: astore #30
/*     */     //   635: aload #30
/*     */     //   637: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   640: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   643: goto -> 649
/*     */     //   646: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   649: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   652: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   655: astore #29
/*     */     //   657: aload #29
/*     */     //   659: iconst_1
/*     */     //   660: invokevirtual m_41764_ : (I)V
/*     */     //   663: aload #28
/*     */     //   665: aload #29
/*     */     //   667: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   670: aload_1
/*     */     //   671: astore #28
/*     */     //   673: aload #28
/*     */     //   675: instanceof net/minecraft/world/entity/player/Player
/*     */     //   678: ifeq -> 717
/*     */     //   681: aload #28
/*     */     //   683: checkcast net/minecraft/world/entity/player/Player
/*     */     //   686: astore #29
/*     */     //   688: aload #29
/*     */     //   690: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   693: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*     */     //   696: iconst_2
/*     */     //   697: aload #4
/*     */     //   699: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   702: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*     */     //   705: pop
/*     */     //   706: aload #29
/*     */     //   708: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   711: invokevirtual m_6596_ : ()V
/*     */     //   714: goto -> 745
/*     */     //   717: aload #28
/*     */     //   719: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   722: ifeq -> 745
/*     */     //   725: aload #28
/*     */     //   727: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   730: astore #30
/*     */     //   732: aload #30
/*     */     //   734: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   737: aload #4
/*     */     //   739: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   742: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   745: new java/util/concurrent/atomic/AtomicReference
/*     */     //   748: dup
/*     */     //   749: invokespecial <init> : ()V
/*     */     //   752: astore #28
/*     */     //   754: aload_1
/*     */     //   755: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   758: aconst_null
/*     */     //   759: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   762: aload #28
/*     */     //   764: dup
/*     */     //   765: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   768: pop
/*     */     //   769: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*     */     //   774: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*     */     //   777: aload #28
/*     */     //   779: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   782: ifnull -> 966
/*     */     //   785: iconst_0
/*     */     //   786: istore #29
/*     */     //   788: iload #29
/*     */     //   790: aload #28
/*     */     //   792: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   795: checkcast net/minecraftforge/items/IItemHandler
/*     */     //   798: invokeinterface getSlots : ()I
/*     */     //   803: if_icmpge -> 966
/*     */     //   806: aload #28
/*     */     //   808: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   811: checkcast net/minecraftforge/items/IItemHandler
/*     */     //   814: iload #29
/*     */     //   816: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
/*     */     //   821: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   824: astore #30
/*     */     //   826: aload #30
/*     */     //   828: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   831: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   834: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   837: if_acmpne -> 960
/*     */     //   840: aload_1
/*     */     //   841: astore #31
/*     */     //   843: aload #31
/*     */     //   845: instanceof net/minecraft/world/entity/player/Player
/*     */     //   848: ifeq -> 887
/*     */     //   851: aload #31
/*     */     //   853: checkcast net/minecraft/world/entity/player/Player
/*     */     //   856: astore #32
/*     */     //   858: aload #32
/*     */     //   860: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   863: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*     */     //   866: iconst_2
/*     */     //   867: aload #30
/*     */     //   869: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   872: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*     */     //   875: pop
/*     */     //   876: aload #32
/*     */     //   878: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   881: invokevirtual m_6596_ : ()V
/*     */     //   884: goto -> 915
/*     */     //   887: aload #31
/*     */     //   889: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   892: ifeq -> 915
/*     */     //   895: aload #31
/*     */     //   897: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   900: astore #33
/*     */     //   902: aload #33
/*     */     //   904: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   907: aload #30
/*     */     //   909: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   912: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   915: aload_1
/*     */     //   916: instanceof net/minecraft/world/entity/player/Player
/*     */     //   919: ifeq -> 957
/*     */     //   922: aload_1
/*     */     //   923: checkcast net/minecraft/world/entity/player/Player
/*     */     //   926: astore #31
/*     */     //   928: aload #30
/*     */     //   930: astore #32
/*     */     //   932: aload #31
/*     */     //   934: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   937: aload #32
/*     */     //   939: <illegal opcode> test : (Lnet/minecraft/world/item/ItemStack;)Ljava/util/function/Predicate;
/*     */     //   944: iconst_1
/*     */     //   945: aload #31
/*     */     //   947: getfield f_36095_ : Lnet/minecraft/world/inventory/InventoryMenu;
/*     */     //   950: invokevirtual m_39730_ : ()Lnet/minecraft/world/inventory/CraftingContainer;
/*     */     //   953: invokevirtual m_36022_ : (Ljava/util/function/Predicate;ILnet/minecraft/world/Container;)I
/*     */     //   956: pop
/*     */     //   957: goto -> 966
/*     */     //   960: iinc #29, 1
/*     */     //   963: goto -> 788
/*     */     //   966: aload_1
/*     */     //   967: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   970: ifeq -> 990
/*     */     //   973: aload_1
/*     */     //   974: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   977: astore #27
/*     */     //   979: aload #27
/*     */     //   981: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   984: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   987: goto -> 993
/*     */     //   990: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   993: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   996: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_LEGGINGS : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   999: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1002: if_acmpeq -> 1805
/*     */     //   1005: new net/minecraft/world/item/ItemStack
/*     */     //   1008: dup
/*     */     //   1009: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_LEGGINGS : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1012: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1015: checkcast net/minecraft/world/level/ItemLike
/*     */     //   1018: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*     */     //   1021: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1024: astore #4
/*     */     //   1026: aload #4
/*     */     //   1028: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1031: ldc 'effect_item'
/*     */     //   1033: iconst_1
/*     */     //   1034: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   1037: aload_1
/*     */     //   1038: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1041: ifeq -> 1098
/*     */     //   1044: aload_1
/*     */     //   1045: checkcast net/minecraft/world/entity/player/Player
/*     */     //   1048: astore #28
/*     */     //   1050: aload_1
/*     */     //   1051: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1054: ifeq -> 1074
/*     */     //   1057: aload_1
/*     */     //   1058: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1061: astore #30
/*     */     //   1063: aload #30
/*     */     //   1065: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   1068: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   1071: goto -> 1077
/*     */     //   1074: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   1077: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1080: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1083: astore #29
/*     */     //   1085: aload #29
/*     */     //   1087: iconst_1
/*     */     //   1088: invokevirtual m_41764_ : (I)V
/*     */     //   1091: aload #28
/*     */     //   1093: aload #29
/*     */     //   1095: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   1098: aload_1
/*     */     //   1099: astore #28
/*     */     //   1101: aload #28
/*     */     //   1103: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1106: ifeq -> 1145
/*     */     //   1109: aload #28
/*     */     //   1111: checkcast net/minecraft/world/entity/player/Player
/*     */     //   1114: astore #29
/*     */     //   1116: aload #29
/*     */     //   1118: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1121: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*     */     //   1124: iconst_1
/*     */     //   1125: aload #4
/*     */     //   1127: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1130: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*     */     //   1133: pop
/*     */     //   1134: aload #29
/*     */     //   1136: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1139: invokevirtual m_6596_ : ()V
/*     */     //   1142: goto -> 1173
/*     */     //   1145: aload #28
/*     */     //   1147: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1150: ifeq -> 1173
/*     */     //   1153: aload #28
/*     */     //   1155: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1158: astore #30
/*     */     //   1160: aload #30
/*     */     //   1162: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   1165: aload #4
/*     */     //   1167: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1170: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   1173: new java/util/concurrent/atomic/AtomicReference
/*     */     //   1176: dup
/*     */     //   1177: invokespecial <init> : ()V
/*     */     //   1180: astore #28
/*     */     //   1182: aload_1
/*     */     //   1183: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   1186: aconst_null
/*     */     //   1187: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   1190: aload #28
/*     */     //   1192: dup
/*     */     //   1193: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   1196: pop
/*     */     //   1197: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*     */     //   1202: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*     */     //   1205: aload #28
/*     */     //   1207: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1210: ifnull -> 1394
/*     */     //   1213: iconst_0
/*     */     //   1214: istore #29
/*     */     //   1216: iload #29
/*     */     //   1218: aload #28
/*     */     //   1220: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1223: checkcast net/minecraftforge/items/IItemHandler
/*     */     //   1226: invokeinterface getSlots : ()I
/*     */     //   1231: if_icmpge -> 1394
/*     */     //   1234: aload #28
/*     */     //   1236: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1239: checkcast net/minecraftforge/items/IItemHandler
/*     */     //   1242: iload #29
/*     */     //   1244: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
/*     */     //   1249: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1252: astore #30
/*     */     //   1254: aload #30
/*     */     //   1256: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1259: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_LEGGINGS : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1262: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1265: if_acmpne -> 1388
/*     */     //   1268: aload_1
/*     */     //   1269: astore #31
/*     */     //   1271: aload #31
/*     */     //   1273: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1276: ifeq -> 1315
/*     */     //   1279: aload #31
/*     */     //   1281: checkcast net/minecraft/world/entity/player/Player
/*     */     //   1284: astore #32
/*     */     //   1286: aload #32
/*     */     //   1288: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1291: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*     */     //   1294: iconst_1
/*     */     //   1295: aload #30
/*     */     //   1297: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1300: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*     */     //   1303: pop
/*     */     //   1304: aload #32
/*     */     //   1306: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1309: invokevirtual m_6596_ : ()V
/*     */     //   1312: goto -> 1343
/*     */     //   1315: aload #31
/*     */     //   1317: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1320: ifeq -> 1343
/*     */     //   1323: aload #31
/*     */     //   1325: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1328: astore #33
/*     */     //   1330: aload #33
/*     */     //   1332: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   1335: aload #30
/*     */     //   1337: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1340: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   1343: aload_1
/*     */     //   1344: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1347: ifeq -> 1385
/*     */     //   1350: aload_1
/*     */     //   1351: checkcast net/minecraft/world/entity/player/Player
/*     */     //   1354: astore #31
/*     */     //   1356: aload #30
/*     */     //   1358: astore #32
/*     */     //   1360: aload #31
/*     */     //   1362: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1365: aload #32
/*     */     //   1367: <illegal opcode> test : (Lnet/minecraft/world/item/ItemStack;)Ljava/util/function/Predicate;
/*     */     //   1372: iconst_1
/*     */     //   1373: aload #31
/*     */     //   1375: getfield f_36095_ : Lnet/minecraft/world/inventory/InventoryMenu;
/*     */     //   1378: invokevirtual m_39730_ : ()Lnet/minecraft/world/inventory/CraftingContainer;
/*     */     //   1381: invokevirtual m_36022_ : (Ljava/util/function/Predicate;ILnet/minecraft/world/Container;)I
/*     */     //   1384: pop
/*     */     //   1385: goto -> 1394
/*     */     //   1388: iinc #29, 1
/*     */     //   1391: goto -> 1216
/*     */     //   1394: goto -> 1805
/*     */     //   1397: aload_1
/*     */     //   1398: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1401: ifeq -> 1421
/*     */     //   1404: aload_1
/*     */     //   1405: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1408: astore #27
/*     */     //   1410: aload #27
/*     */     //   1412: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   1415: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   1418: goto -> 1424
/*     */     //   1421: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   1424: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1427: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1430: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1433: if_acmpeq -> 1533
/*     */     //   1436: aload_1
/*     */     //   1437: astore #28
/*     */     //   1439: aload #28
/*     */     //   1441: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1444: ifeq -> 1494
/*     */     //   1447: aload #28
/*     */     //   1449: checkcast net/minecraft/world/entity/player/Player
/*     */     //   1452: astore #29
/*     */     //   1454: aload #29
/*     */     //   1456: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1459: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*     */     //   1462: iconst_3
/*     */     //   1463: new net/minecraft/world/item/ItemStack
/*     */     //   1466: dup
/*     */     //   1467: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1470: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1473: checkcast net/minecraft/world/level/ItemLike
/*     */     //   1476: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*     */     //   1479: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*     */     //   1482: pop
/*     */     //   1483: aload #29
/*     */     //   1485: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1488: invokevirtual m_6596_ : ()V
/*     */     //   1491: goto -> 1533
/*     */     //   1494: aload #28
/*     */     //   1496: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1499: ifeq -> 1533
/*     */     //   1502: aload #28
/*     */     //   1504: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1507: astore #30
/*     */     //   1509: aload #30
/*     */     //   1511: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   1514: new net/minecraft/world/item/ItemStack
/*     */     //   1517: dup
/*     */     //   1518: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1521: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1524: checkcast net/minecraft/world/level/ItemLike
/*     */     //   1527: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*     */     //   1530: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   1533: aload_1
/*     */     //   1534: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1537: ifeq -> 1557
/*     */     //   1540: aload_1
/*     */     //   1541: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1544: astore #27
/*     */     //   1546: aload #27
/*     */     //   1548: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   1551: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   1554: goto -> 1560
/*     */     //   1557: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   1560: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1563: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1566: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1569: if_acmpeq -> 1669
/*     */     //   1572: aload_1
/*     */     //   1573: astore #28
/*     */     //   1575: aload #28
/*     */     //   1577: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1580: ifeq -> 1630
/*     */     //   1583: aload #28
/*     */     //   1585: checkcast net/minecraft/world/entity/player/Player
/*     */     //   1588: astore #29
/*     */     //   1590: aload #29
/*     */     //   1592: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1595: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*     */     //   1598: iconst_2
/*     */     //   1599: new net/minecraft/world/item/ItemStack
/*     */     //   1602: dup
/*     */     //   1603: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1606: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1609: checkcast net/minecraft/world/level/ItemLike
/*     */     //   1612: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*     */     //   1615: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*     */     //   1618: pop
/*     */     //   1619: aload #29
/*     */     //   1621: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1624: invokevirtual m_6596_ : ()V
/*     */     //   1627: goto -> 1669
/*     */     //   1630: aload #28
/*     */     //   1632: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1635: ifeq -> 1669
/*     */     //   1638: aload #28
/*     */     //   1640: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1643: astore #30
/*     */     //   1645: aload #30
/*     */     //   1647: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   1650: new net/minecraft/world/item/ItemStack
/*     */     //   1653: dup
/*     */     //   1654: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1657: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1660: checkcast net/minecraft/world/level/ItemLike
/*     */     //   1663: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*     */     //   1666: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   1669: aload_1
/*     */     //   1670: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1673: ifeq -> 1693
/*     */     //   1676: aload_1
/*     */     //   1677: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1680: astore #27
/*     */     //   1682: aload #27
/*     */     //   1684: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   1687: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   1690: goto -> 1696
/*     */     //   1693: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   1696: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1699: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_LEGGINGS : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1702: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1705: if_acmpeq -> 1805
/*     */     //   1708: aload_1
/*     */     //   1709: astore #28
/*     */     //   1711: aload #28
/*     */     //   1713: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1716: ifeq -> 1766
/*     */     //   1719: aload #28
/*     */     //   1721: checkcast net/minecraft/world/entity/player/Player
/*     */     //   1724: astore #29
/*     */     //   1726: aload #29
/*     */     //   1728: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1731: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*     */     //   1734: iconst_1
/*     */     //   1735: new net/minecraft/world/item/ItemStack
/*     */     //   1738: dup
/*     */     //   1739: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_LEGGINGS : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1742: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1745: checkcast net/minecraft/world/level/ItemLike
/*     */     //   1748: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*     */     //   1751: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*     */     //   1754: pop
/*     */     //   1755: aload #29
/*     */     //   1757: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1760: invokevirtual m_6596_ : ()V
/*     */     //   1763: goto -> 1805
/*     */     //   1766: aload #28
/*     */     //   1768: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1771: ifeq -> 1805
/*     */     //   1774: aload #28
/*     */     //   1776: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1779: astore #30
/*     */     //   1781: aload #30
/*     */     //   1783: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   1786: new net/minecraft/world/item/ItemStack
/*     */     //   1789: dup
/*     */     //   1790: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_LEGGINGS : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1793: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1796: checkcast net/minecraft/world/level/ItemLike
/*     */     //   1799: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*     */     //   1802: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   1805: aload_1
/*     */     //   1806: invokevirtual m_6084_ : ()Z
/*     */     //   1809: ifne -> 1843
/*     */     //   1812: aload_1
/*     */     //   1813: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1816: ifeq -> 1840
/*     */     //   1819: aload_1
/*     */     //   1820: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1823: astore #27
/*     */     //   1825: aload #27
/*     */     //   1827: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1830: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1833: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   1836: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   1839: pop
/*     */     //   1840: goto -> 2172
/*     */     //   1843: aload_1
/*     */     //   1844: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1847: ifeq -> 1893
/*     */     //   1850: aload_1
/*     */     //   1851: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1854: astore #27
/*     */     //   1856: aload #27
/*     */     //   1858: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1861: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1864: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   1867: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   1870: ifeq -> 1893
/*     */     //   1873: aload #27
/*     */     //   1875: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1878: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1881: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   1884: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   1887: invokevirtual m_19564_ : ()I
/*     */     //   1890: goto -> 1894
/*     */     //   1893: iconst_0
/*     */     //   1894: aload_1
/*     */     //   1895: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1898: ifeq -> 1932
/*     */     //   1901: aload_1
/*     */     //   1902: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1905: astore #28
/*     */     //   1907: aload #28
/*     */     //   1909: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   1912: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   1915: ifeq -> 1932
/*     */     //   1918: aload #28
/*     */     //   1920: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   1923: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   1926: invokevirtual m_19564_ : ()I
/*     */     //   1929: goto -> 1933
/*     */     //   1932: iconst_0
/*     */     //   1933: if_icmpge -> 2054
/*     */     //   1936: aload_1
/*     */     //   1937: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1940: ifeq -> 1964
/*     */     //   1943: aload_1
/*     */     //   1944: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1947: astore #29
/*     */     //   1949: aload #29
/*     */     //   1951: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1954: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1957: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   1960: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   1963: pop
/*     */     //   1964: aload_1
/*     */     //   1965: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1968: ifeq -> 2054
/*     */     //   1971: aload_1
/*     */     //   1972: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1975: astore #29
/*     */     //   1977: aload #29
/*     */     //   1979: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1982: invokevirtual m_5776_ : ()Z
/*     */     //   1985: ifne -> 2054
/*     */     //   1988: aload #29
/*     */     //   1990: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   1993: dup
/*     */     //   1994: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1997: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2000: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2003: dload #25
/*     */     //   2005: d2i
/*     */     //   2006: aload_1
/*     */     //   2007: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2010: ifeq -> 2044
/*     */     //   2013: aload_1
/*     */     //   2014: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2017: astore #30
/*     */     //   2019: aload #30
/*     */     //   2021: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   2024: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2027: ifeq -> 2044
/*     */     //   2030: aload #30
/*     */     //   2032: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   2035: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   2038: invokevirtual m_19564_ : ()I
/*     */     //   2041: goto -> 2045
/*     */     //   2044: iconst_0
/*     */     //   2045: iconst_1
/*     */     //   2046: iconst_1
/*     */     //   2047: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   2050: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   2053: pop
/*     */     //   2054: aload_1
/*     */     //   2055: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2058: ifeq -> 2084
/*     */     //   2061: aload_1
/*     */     //   2062: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2065: astore #27
/*     */     //   2067: aload #27
/*     */     //   2069: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2072: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2075: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2078: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2081: ifne -> 2172
/*     */     //   2084: aload_1
/*     */     //   2085: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2088: ifeq -> 2128
/*     */     //   2091: aload_1
/*     */     //   2092: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2095: astore #28
/*     */     //   2097: aload #28
/*     */     //   2099: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2102: invokevirtual m_5776_ : ()Z
/*     */     //   2105: ifne -> 2128
/*     */     //   2108: aload #28
/*     */     //   2110: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   2113: dup
/*     */     //   2114: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   2117: iconst_2
/*     */     //   2118: iconst_2
/*     */     //   2119: iconst_0
/*     */     //   2120: iconst_0
/*     */     //   2121: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   2124: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   2127: pop
/*     */     //   2128: aload_1
/*     */     //   2129: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2132: ifeq -> 2172
/*     */     //   2135: aload_1
/*     */     //   2136: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2139: astore #28
/*     */     //   2141: aload #28
/*     */     //   2143: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2146: invokevirtual m_5776_ : ()Z
/*     */     //   2149: ifne -> 2172
/*     */     //   2152: aload #28
/*     */     //   2154: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   2157: dup
/*     */     //   2158: getstatic net/minecraft/world/effect/MobEffects.f_19603_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   2161: iconst_2
/*     */     //   2162: iconst_1
/*     */     //   2163: iconst_0
/*     */     //   2164: iconst_0
/*     */     //   2165: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   2168: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   2171: pop
/*     */     //   2172: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #23	-> 0
/*     */     //   #24	-> 4
/*     */     //   #25	-> 5
/*     */     //   #26	-> 7
/*     */     //   #27	-> 9
/*     */     //   #28	-> 14
/*     */     //   #29	-> 17
/*     */     //   #30	-> 20
/*     */     //   #31	-> 23
/*     */     //   #32	-> 26
/*     */     //   #33	-> 29
/*     */     //   #34	-> 32
/*     */     //   #35	-> 35
/*     */     //   #36	-> 38
/*     */     //   #37	-> 41
/*     */     //   #38	-> 44
/*     */     //   #39	-> 47
/*     */     //   #40	-> 52
/*     */     //   #41	-> 82
/*     */     //   #42	-> 103
/*     */     //   #43	-> 106
/*     */     //   #44	-> 110
/*     */     //   #45	-> 149
/*     */     //   #46	-> 170
/*     */     //   #47	-> 181
/*     */     //   #48	-> 194
/*     */     //   #49	-> 229
/*     */     //   #50	-> 235
/*     */     //   #53	-> 242
/*     */     //   #54	-> 245
/*     */     //   #55	-> 260
/*     */     //   #56	-> 278
/*     */     //   #57	-> 289
/*     */     //   #58	-> 304
/*     */     //   #62	-> 317
/*     */     //   #63	-> 326
/*     */     //   #64	-> 349
/*     */     //   #65	-> 357
/*     */     //   #66	-> 378
/*     */     //   #67	-> 398
/*     */     //   #69	-> 412
/*     */     //   #70	-> 415
/*     */     //   #71	-> 430
/*     */     //   #72	-> 448
/*     */     //   #73	-> 459
/*     */     //   #74	-> 474
/*     */     //   #77	-> 487
/*     */     //   #78	-> 500
/*     */     //   #79	-> 504
/*     */     //   #81	-> 529
/*     */     //   #65	-> 532
/*     */     //   #87	-> 538
/*     */     //   #88	-> 577
/*     */     //   #89	-> 598
/*     */     //   #90	-> 609
/*     */     //   #91	-> 622
/*     */     //   #92	-> 657
/*     */     //   #93	-> 663
/*     */     //   #96	-> 670
/*     */     //   #97	-> 673
/*     */     //   #98	-> 688
/*     */     //   #99	-> 706
/*     */     //   #100	-> 717
/*     */     //   #101	-> 732
/*     */     //   #105	-> 745
/*     */     //   #106	-> 754
/*     */     //   #107	-> 777
/*     */     //   #108	-> 785
/*     */     //   #109	-> 806
/*     */     //   #110	-> 826
/*     */     //   #112	-> 840
/*     */     //   #113	-> 843
/*     */     //   #114	-> 858
/*     */     //   #115	-> 876
/*     */     //   #116	-> 887
/*     */     //   #117	-> 902
/*     */     //   #120	-> 915
/*     */     //   #121	-> 928
/*     */     //   #122	-> 932
/*     */     //   #124	-> 957
/*     */     //   #108	-> 960
/*     */     //   #130	-> 966
/*     */     //   #131	-> 1005
/*     */     //   #132	-> 1026
/*     */     //   #133	-> 1037
/*     */     //   #134	-> 1050
/*     */     //   #135	-> 1085
/*     */     //   #136	-> 1091
/*     */     //   #139	-> 1098
/*     */     //   #140	-> 1101
/*     */     //   #141	-> 1116
/*     */     //   #142	-> 1134
/*     */     //   #143	-> 1145
/*     */     //   #144	-> 1160
/*     */     //   #148	-> 1173
/*     */     //   #149	-> 1182
/*     */     //   #150	-> 1205
/*     */     //   #151	-> 1213
/*     */     //   #152	-> 1234
/*     */     //   #153	-> 1254
/*     */     //   #155	-> 1268
/*     */     //   #156	-> 1271
/*     */     //   #157	-> 1286
/*     */     //   #158	-> 1304
/*     */     //   #159	-> 1315
/*     */     //   #160	-> 1330
/*     */     //   #163	-> 1343
/*     */     //   #164	-> 1356
/*     */     //   #165	-> 1360
/*     */     //   #167	-> 1385
/*     */     //   #151	-> 1388
/*     */     //   #171	-> 1394
/*     */     //   #174	-> 1397
/*     */     //   #176	-> 1436
/*     */     //   #177	-> 1439
/*     */     //   #178	-> 1454
/*     */     //   #179	-> 1483
/*     */     //   #180	-> 1494
/*     */     //   #181	-> 1509
/*     */     //   #185	-> 1533
/*     */     //   #187	-> 1572
/*     */     //   #188	-> 1575
/*     */     //   #189	-> 1590
/*     */     //   #190	-> 1619
/*     */     //   #191	-> 1630
/*     */     //   #192	-> 1645
/*     */     //   #196	-> 1669
/*     */     //   #198	-> 1708
/*     */     //   #199	-> 1711
/*     */     //   #200	-> 1726
/*     */     //   #201	-> 1755
/*     */     //   #202	-> 1766
/*     */     //   #203	-> 1781
/*     */     //   #208	-> 1805
/*     */     //   #209	-> 1812
/*     */     //   #210	-> 1825
/*     */     //   #212	-> 1843
/*     */     //   #213	-> 1873
/*     */     //   #214	-> 1893
/*     */     //   #215	-> 1936
/*     */     //   #216	-> 1949
/*     */     //   #217	-> 1964
/*     */     //   #218	-> 1988
/*     */     //   #219	-> 2006
/*     */     //   #218	-> 2050
/*     */     //   #221	-> 2054
/*     */     //   #222	-> 2084
/*     */     //   #223	-> 2108
/*     */     //   #224	-> 2128
/*     */     //   #225	-> 2152
/*     */     //   #228	-> 2172
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   65	38	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   123	11	27	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   207	11	30	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   229	13	29	_setstack	Lnet/minecraft/world/item/ItemStack;
/*     */     //   194	48	28	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   260	29	29	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   304	13	30	_living	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   245	72	28	_entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   430	29	32	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   474	13	33	_living	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   415	72	31	_entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   504	25	32	_stktoremove	Lnet/minecraft/world/item/ItemStack;
/*     */     //   500	29	31	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   398	134	30	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
/*     */     //   360	178	29	_idx	I
/*     */     //   326	212	28	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
/*     */     //   551	11	27	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   635	11	30	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   657	13	29	_setstack	Lnet/minecraft/world/item/ItemStack;
/*     */     //   622	48	28	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   688	29	29	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   732	13	30	_living	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   673	72	28	_entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   858	29	32	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   902	13	33	_living	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   843	72	31	_entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   932	25	32	_stktoremove	Lnet/minecraft/world/item/ItemStack;
/*     */     //   928	29	31	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   826	134	30	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
/*     */     //   788	178	29	_idx	I
/*     */     //   754	212	28	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
/*     */     //   979	11	27	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1063	11	30	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1085	13	29	_setstack	Lnet/minecraft/world/item/ItemStack;
/*     */     //   1050	48	28	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1116	29	29	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1160	13	30	_living	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1101	72	28	_entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   1286	29	32	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1330	13	33	_living	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1271	72	31	_entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   1360	25	32	_stktoremove	Lnet/minecraft/world/item/ItemStack;
/*     */     //   1356	29	31	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1254	134	30	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
/*     */     //   1216	178	29	_idx	I
/*     */     //   1182	212	28	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
/*     */     //   1410	11	27	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1454	40	29	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1509	24	30	_living	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1439	94	28	_entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   1546	11	27	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1590	40	29	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1645	24	30	_living	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1575	94	28	_entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   1682	11	27	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1726	40	29	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1781	24	30	_living	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1711	94	28	_entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   1825	15	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1856	37	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1907	25	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1949	15	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2019	25	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1977	77	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2067	17	27	_livEnt66	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2097	31	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2141	31	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   0	2173	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*     */     //   0	2173	1	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   7	2166	2	Player	Z
/*     */     //   9	2164	3	kashimo	Z
/*     */     //   14	2159	4	item_a	Lnet/minecraft/world/item/ItemStack;
/*     */     //   17	2156	5	amount	D
/*     */     //   20	2153	7	x_pos	D
/*     */     //   23	2150	9	z_pos	D
/*     */     //   26	2147	11	yaw	D
/*     */     //   29	2144	13	yaw_fix	D
/*     */     //   32	2141	15	loop_num	D
/*     */     //   35	2138	17	width	D
/*     */     //   38	2135	19	pitch	D
/*     */     //   41	2132	21	y_pos	D
/*     */     //   44	2129	23	height	D
/*     */     //   47	2126	25	tick	D
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   326	212	28	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
/*     */     //   754	212	28	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
/*     */     //   1182	212	28	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\InstantSpiritBodyofDistortedKillingEffectOnEffectActiveTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */