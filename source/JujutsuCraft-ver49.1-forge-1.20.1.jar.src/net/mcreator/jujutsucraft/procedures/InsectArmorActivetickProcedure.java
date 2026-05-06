/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class InsectArmorActivetickProcedure {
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
/*     */     //   47: aconst_null
/*     */     //   48: astore #27
/*     */     //   50: aload_1
/*     */     //   51: instanceof net/minecraft/world/entity/player/Player
/*     */     //   54: istore_2
/*     */     //   55: aload_1
/*     */     //   56: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   59: ifeq -> 106
/*     */     //   62: aload_1
/*     */     //   63: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   66: astore #28
/*     */     //   68: aload #28
/*     */     //   70: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSECT_ARMOR_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   73: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   76: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   79: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   82: ifeq -> 106
/*     */     //   85: aload #28
/*     */     //   87: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSECT_ARMOR_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   90: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   93: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   96: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   99: invokevirtual m_19557_ : ()I
/*     */     //   102: i2d
/*     */     //   103: goto -> 107
/*     */     //   106: dconst_0
/*     */     //   107: dstore #25
/*     */     //   109: dload #25
/*     */     //   111: ldc2_w 10.0
/*     */     //   114: drem
/*     */     //   115: dconst_0
/*     */     //   116: dcmpl
/*     */     //   117: ifne -> 1870
/*     */     //   120: iload_2
/*     */     //   121: ifeq -> 1462
/*     */     //   124: aload_1
/*     */     //   125: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   128: ifeq -> 148
/*     */     //   131: aload_1
/*     */     //   132: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   135: astore #28
/*     */     //   137: aload #28
/*     */     //   139: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   142: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   145: goto -> 151
/*     */     //   148: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   151: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   154: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INSECT_ARMOR_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   157: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   160: if_acmpeq -> 569
/*     */     //   163: new net/minecraft/world/item/ItemStack
/*     */     //   166: dup
/*     */     //   167: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INSECT_ARMOR_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   170: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   173: checkcast net/minecraft/world/level/ItemLike
/*     */     //   176: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*     */     //   179: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   182: astore #4
/*     */     //   184: aload #4
/*     */     //   186: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   189: ldc 'effect_item'
/*     */     //   191: iconst_1
/*     */     //   192: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   195: aload_1
/*     */     //   196: instanceof net/minecraft/world/entity/player/Player
/*     */     //   199: ifeq -> 256
/*     */     //   202: aload_1
/*     */     //   203: checkcast net/minecraft/world/entity/player/Player
/*     */     //   206: astore #29
/*     */     //   208: aload_1
/*     */     //   209: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   212: ifeq -> 232
/*     */     //   215: aload_1
/*     */     //   216: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   219: astore #31
/*     */     //   221: aload #31
/*     */     //   223: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   226: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   229: goto -> 235
/*     */     //   232: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   235: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   238: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   241: astore #30
/*     */     //   243: aload #30
/*     */     //   245: iconst_1
/*     */     //   246: invokevirtual m_41764_ : (I)V
/*     */     //   249: aload #29
/*     */     //   251: aload #30
/*     */     //   253: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   256: aload_1
/*     */     //   257: astore #29
/*     */     //   259: aload #29
/*     */     //   261: instanceof net/minecraft/world/entity/player/Player
/*     */     //   264: ifeq -> 303
/*     */     //   267: aload #29
/*     */     //   269: checkcast net/minecraft/world/entity/player/Player
/*     */     //   272: astore #30
/*     */     //   274: aload #30
/*     */     //   276: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   279: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*     */     //   282: iconst_3
/*     */     //   283: aload #4
/*     */     //   285: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   288: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*     */     //   291: pop
/*     */     //   292: aload #30
/*     */     //   294: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   297: invokevirtual m_6596_ : ()V
/*     */     //   300: goto -> 331
/*     */     //   303: aload #29
/*     */     //   305: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   308: ifeq -> 331
/*     */     //   311: aload #29
/*     */     //   313: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   316: astore #31
/*     */     //   318: aload #31
/*     */     //   320: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   323: aload #4
/*     */     //   325: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   328: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   331: new java/util/concurrent/atomic/AtomicReference
/*     */     //   334: dup
/*     */     //   335: invokespecial <init> : ()V
/*     */     //   338: astore #29
/*     */     //   340: aload_1
/*     */     //   341: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   344: aconst_null
/*     */     //   345: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   348: aload #29
/*     */     //   350: dup
/*     */     //   351: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   354: pop
/*     */     //   355: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*     */     //   360: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*     */     //   363: aload #29
/*     */     //   365: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   368: ifnull -> 569
/*     */     //   371: iconst_0
/*     */     //   372: istore #30
/*     */     //   374: iload #30
/*     */     //   376: aload #29
/*     */     //   378: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   381: checkcast net/minecraftforge/items/IItemHandler
/*     */     //   384: invokeinterface getSlots : ()I
/*     */     //   389: if_icmpge -> 569
/*     */     //   392: aload #29
/*     */     //   394: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   397: checkcast net/minecraftforge/items/IItemHandler
/*     */     //   400: iload #30
/*     */     //   402: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
/*     */     //   407: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   410: astore #31
/*     */     //   412: aload #29
/*     */     //   414: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   417: checkcast net/minecraftforge/items/IItemHandler
/*     */     //   420: iload #30
/*     */     //   422: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
/*     */     //   427: astore #31
/*     */     //   429: aload #31
/*     */     //   431: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   434: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INSECT_ARMOR_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   437: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   440: if_acmpne -> 563
/*     */     //   443: aload_1
/*     */     //   444: astore #32
/*     */     //   446: aload #32
/*     */     //   448: instanceof net/minecraft/world/entity/player/Player
/*     */     //   451: ifeq -> 490
/*     */     //   454: aload #32
/*     */     //   456: checkcast net/minecraft/world/entity/player/Player
/*     */     //   459: astore #33
/*     */     //   461: aload #33
/*     */     //   463: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   466: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*     */     //   469: iconst_3
/*     */     //   470: aload #31
/*     */     //   472: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   475: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*     */     //   478: pop
/*     */     //   479: aload #33
/*     */     //   481: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   484: invokevirtual m_6596_ : ()V
/*     */     //   487: goto -> 518
/*     */     //   490: aload #32
/*     */     //   492: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   495: ifeq -> 518
/*     */     //   498: aload #32
/*     */     //   500: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   503: astore #34
/*     */     //   505: aload #34
/*     */     //   507: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   510: aload #31
/*     */     //   512: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   515: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   518: aload_1
/*     */     //   519: instanceof net/minecraft/world/entity/player/Player
/*     */     //   522: ifeq -> 560
/*     */     //   525: aload_1
/*     */     //   526: checkcast net/minecraft/world/entity/player/Player
/*     */     //   529: astore #32
/*     */     //   531: aload #31
/*     */     //   533: astore #33
/*     */     //   535: aload #32
/*     */     //   537: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   540: aload #33
/*     */     //   542: <illegal opcode> test : (Lnet/minecraft/world/item/ItemStack;)Ljava/util/function/Predicate;
/*     */     //   547: iconst_1
/*     */     //   548: aload #32
/*     */     //   550: getfield f_36095_ : Lnet/minecraft/world/inventory/InventoryMenu;
/*     */     //   553: invokevirtual m_39730_ : ()Lnet/minecraft/world/inventory/CraftingContainer;
/*     */     //   556: invokevirtual m_36022_ : (Ljava/util/function/Predicate;ILnet/minecraft/world/Container;)I
/*     */     //   559: pop
/*     */     //   560: goto -> 569
/*     */     //   563: iinc #30, 1
/*     */     //   566: goto -> 374
/*     */     //   569: aload_1
/*     */     //   570: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   573: ifeq -> 593
/*     */     //   576: aload_1
/*     */     //   577: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   580: astore #28
/*     */     //   582: aload #28
/*     */     //   584: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   587: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   590: goto -> 596
/*     */     //   593: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   596: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   599: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INSECT_ARMOR_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   602: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   605: if_acmpeq -> 1014
/*     */     //   608: new net/minecraft/world/item/ItemStack
/*     */     //   611: dup
/*     */     //   612: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INSECT_ARMOR_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   615: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   618: checkcast net/minecraft/world/level/ItemLike
/*     */     //   621: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*     */     //   624: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   627: astore #4
/*     */     //   629: aload #4
/*     */     //   631: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   634: ldc 'effect_item'
/*     */     //   636: iconst_1
/*     */     //   637: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   640: aload_1
/*     */     //   641: instanceof net/minecraft/world/entity/player/Player
/*     */     //   644: ifeq -> 701
/*     */     //   647: aload_1
/*     */     //   648: checkcast net/minecraft/world/entity/player/Player
/*     */     //   651: astore #29
/*     */     //   653: aload_1
/*     */     //   654: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   657: ifeq -> 677
/*     */     //   660: aload_1
/*     */     //   661: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   664: astore #31
/*     */     //   666: aload #31
/*     */     //   668: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   671: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   674: goto -> 680
/*     */     //   677: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   680: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   683: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   686: astore #30
/*     */     //   688: aload #30
/*     */     //   690: iconst_1
/*     */     //   691: invokevirtual m_41764_ : (I)V
/*     */     //   694: aload #29
/*     */     //   696: aload #30
/*     */     //   698: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   701: aload_1
/*     */     //   702: astore #29
/*     */     //   704: aload #29
/*     */     //   706: instanceof net/minecraft/world/entity/player/Player
/*     */     //   709: ifeq -> 748
/*     */     //   712: aload #29
/*     */     //   714: checkcast net/minecraft/world/entity/player/Player
/*     */     //   717: astore #30
/*     */     //   719: aload #30
/*     */     //   721: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   724: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*     */     //   727: iconst_2
/*     */     //   728: aload #4
/*     */     //   730: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   733: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*     */     //   736: pop
/*     */     //   737: aload #30
/*     */     //   739: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   742: invokevirtual m_6596_ : ()V
/*     */     //   745: goto -> 776
/*     */     //   748: aload #29
/*     */     //   750: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   753: ifeq -> 776
/*     */     //   756: aload #29
/*     */     //   758: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   761: astore #31
/*     */     //   763: aload #31
/*     */     //   765: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   768: aload #4
/*     */     //   770: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   773: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   776: new java/util/concurrent/atomic/AtomicReference
/*     */     //   779: dup
/*     */     //   780: invokespecial <init> : ()V
/*     */     //   783: astore #29
/*     */     //   785: aload_1
/*     */     //   786: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   789: aconst_null
/*     */     //   790: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   793: aload #29
/*     */     //   795: dup
/*     */     //   796: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   799: pop
/*     */     //   800: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*     */     //   805: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*     */     //   808: aload #29
/*     */     //   810: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   813: ifnull -> 1014
/*     */     //   816: iconst_0
/*     */     //   817: istore #30
/*     */     //   819: iload #30
/*     */     //   821: aload #29
/*     */     //   823: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   826: checkcast net/minecraftforge/items/IItemHandler
/*     */     //   829: invokeinterface getSlots : ()I
/*     */     //   834: if_icmpge -> 1014
/*     */     //   837: aload #29
/*     */     //   839: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   842: checkcast net/minecraftforge/items/IItemHandler
/*     */     //   845: iload #30
/*     */     //   847: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
/*     */     //   852: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   855: astore #31
/*     */     //   857: aload #29
/*     */     //   859: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   862: checkcast net/minecraftforge/items/IItemHandler
/*     */     //   865: iload #30
/*     */     //   867: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
/*     */     //   872: astore #31
/*     */     //   874: aload #31
/*     */     //   876: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   879: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INSECT_ARMOR_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   882: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   885: if_acmpne -> 1008
/*     */     //   888: aload_1
/*     */     //   889: astore #32
/*     */     //   891: aload #32
/*     */     //   893: instanceof net/minecraft/world/entity/player/Player
/*     */     //   896: ifeq -> 935
/*     */     //   899: aload #32
/*     */     //   901: checkcast net/minecraft/world/entity/player/Player
/*     */     //   904: astore #33
/*     */     //   906: aload #33
/*     */     //   908: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   911: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*     */     //   914: iconst_2
/*     */     //   915: aload #31
/*     */     //   917: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   920: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*     */     //   923: pop
/*     */     //   924: aload #33
/*     */     //   926: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   929: invokevirtual m_6596_ : ()V
/*     */     //   932: goto -> 963
/*     */     //   935: aload #32
/*     */     //   937: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   940: ifeq -> 963
/*     */     //   943: aload #32
/*     */     //   945: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   948: astore #34
/*     */     //   950: aload #34
/*     */     //   952: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   955: aload #31
/*     */     //   957: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   960: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   963: aload_1
/*     */     //   964: instanceof net/minecraft/world/entity/player/Player
/*     */     //   967: ifeq -> 1005
/*     */     //   970: aload_1
/*     */     //   971: checkcast net/minecraft/world/entity/player/Player
/*     */     //   974: astore #32
/*     */     //   976: aload #31
/*     */     //   978: astore #33
/*     */     //   980: aload #32
/*     */     //   982: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   985: aload #33
/*     */     //   987: <illegal opcode> test : (Lnet/minecraft/world/item/ItemStack;)Ljava/util/function/Predicate;
/*     */     //   992: iconst_1
/*     */     //   993: aload #32
/*     */     //   995: getfield f_36095_ : Lnet/minecraft/world/inventory/InventoryMenu;
/*     */     //   998: invokevirtual m_39730_ : ()Lnet/minecraft/world/inventory/CraftingContainer;
/*     */     //   1001: invokevirtual m_36022_ : (Ljava/util/function/Predicate;ILnet/minecraft/world/Container;)I
/*     */     //   1004: pop
/*     */     //   1005: goto -> 1014
/*     */     //   1008: iinc #30, 1
/*     */     //   1011: goto -> 819
/*     */     //   1014: aload_1
/*     */     //   1015: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1018: ifeq -> 1038
/*     */     //   1021: aload_1
/*     */     //   1022: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1025: astore #28
/*     */     //   1027: aload #28
/*     */     //   1029: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   1032: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   1035: goto -> 1041
/*     */     //   1038: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   1041: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1044: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INSECT_ARMOR_LEGGINGS : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1047: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1050: if_acmpeq -> 1870
/*     */     //   1053: new net/minecraft/world/item/ItemStack
/*     */     //   1056: dup
/*     */     //   1057: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INSECT_ARMOR_LEGGINGS : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1060: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1063: checkcast net/minecraft/world/level/ItemLike
/*     */     //   1066: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*     */     //   1069: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1072: astore #4
/*     */     //   1074: aload #4
/*     */     //   1076: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1079: ldc 'effect_item'
/*     */     //   1081: iconst_1
/*     */     //   1082: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   1085: aload_1
/*     */     //   1086: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1089: ifeq -> 1146
/*     */     //   1092: aload_1
/*     */     //   1093: checkcast net/minecraft/world/entity/player/Player
/*     */     //   1096: astore #29
/*     */     //   1098: aload_1
/*     */     //   1099: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1102: ifeq -> 1122
/*     */     //   1105: aload_1
/*     */     //   1106: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1109: astore #31
/*     */     //   1111: aload #31
/*     */     //   1113: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   1116: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   1119: goto -> 1125
/*     */     //   1122: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   1125: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1128: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1131: astore #30
/*     */     //   1133: aload #30
/*     */     //   1135: iconst_1
/*     */     //   1136: invokevirtual m_41764_ : (I)V
/*     */     //   1139: aload #29
/*     */     //   1141: aload #30
/*     */     //   1143: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   1146: aload_1
/*     */     //   1147: astore #29
/*     */     //   1149: aload #29
/*     */     //   1151: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1154: ifeq -> 1193
/*     */     //   1157: aload #29
/*     */     //   1159: checkcast net/minecraft/world/entity/player/Player
/*     */     //   1162: astore #30
/*     */     //   1164: aload #30
/*     */     //   1166: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1169: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*     */     //   1172: iconst_1
/*     */     //   1173: aload #4
/*     */     //   1175: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1178: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*     */     //   1181: pop
/*     */     //   1182: aload #30
/*     */     //   1184: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1187: invokevirtual m_6596_ : ()V
/*     */     //   1190: goto -> 1221
/*     */     //   1193: aload #29
/*     */     //   1195: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1198: ifeq -> 1221
/*     */     //   1201: aload #29
/*     */     //   1203: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1206: astore #31
/*     */     //   1208: aload #31
/*     */     //   1210: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   1213: aload #4
/*     */     //   1215: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1218: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   1221: new java/util/concurrent/atomic/AtomicReference
/*     */     //   1224: dup
/*     */     //   1225: invokespecial <init> : ()V
/*     */     //   1228: astore #29
/*     */     //   1230: aload_1
/*     */     //   1231: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   1234: aconst_null
/*     */     //   1235: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   1238: aload #29
/*     */     //   1240: dup
/*     */     //   1241: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   1244: pop
/*     */     //   1245: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*     */     //   1250: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*     */     //   1253: aload #29
/*     */     //   1255: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1258: ifnull -> 1459
/*     */     //   1261: iconst_0
/*     */     //   1262: istore #30
/*     */     //   1264: iload #30
/*     */     //   1266: aload #29
/*     */     //   1268: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1271: checkcast net/minecraftforge/items/IItemHandler
/*     */     //   1274: invokeinterface getSlots : ()I
/*     */     //   1279: if_icmpge -> 1459
/*     */     //   1282: aload #29
/*     */     //   1284: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1287: checkcast net/minecraftforge/items/IItemHandler
/*     */     //   1290: iload #30
/*     */     //   1292: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
/*     */     //   1297: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1300: astore #31
/*     */     //   1302: aload #29
/*     */     //   1304: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1307: checkcast net/minecraftforge/items/IItemHandler
/*     */     //   1310: iload #30
/*     */     //   1312: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
/*     */     //   1317: astore #31
/*     */     //   1319: aload #31
/*     */     //   1321: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1324: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INSECT_ARMOR_LEGGINGS : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1327: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1330: if_acmpne -> 1453
/*     */     //   1333: aload_1
/*     */     //   1334: astore #32
/*     */     //   1336: aload #32
/*     */     //   1338: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1341: ifeq -> 1380
/*     */     //   1344: aload #32
/*     */     //   1346: checkcast net/minecraft/world/entity/player/Player
/*     */     //   1349: astore #33
/*     */     //   1351: aload #33
/*     */     //   1353: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1356: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*     */     //   1359: iconst_1
/*     */     //   1360: aload #31
/*     */     //   1362: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1365: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*     */     //   1368: pop
/*     */     //   1369: aload #33
/*     */     //   1371: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1374: invokevirtual m_6596_ : ()V
/*     */     //   1377: goto -> 1408
/*     */     //   1380: aload #32
/*     */     //   1382: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1385: ifeq -> 1408
/*     */     //   1388: aload #32
/*     */     //   1390: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1393: astore #34
/*     */     //   1395: aload #34
/*     */     //   1397: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   1400: aload #31
/*     */     //   1402: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1405: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   1408: aload_1
/*     */     //   1409: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1412: ifeq -> 1450
/*     */     //   1415: aload_1
/*     */     //   1416: checkcast net/minecraft/world/entity/player/Player
/*     */     //   1419: astore #32
/*     */     //   1421: aload #31
/*     */     //   1423: astore #33
/*     */     //   1425: aload #32
/*     */     //   1427: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1430: aload #33
/*     */     //   1432: <illegal opcode> test : (Lnet/minecraft/world/item/ItemStack;)Ljava/util/function/Predicate;
/*     */     //   1437: iconst_1
/*     */     //   1438: aload #32
/*     */     //   1440: getfield f_36095_ : Lnet/minecraft/world/inventory/InventoryMenu;
/*     */     //   1443: invokevirtual m_39730_ : ()Lnet/minecraft/world/inventory/CraftingContainer;
/*     */     //   1446: invokevirtual m_36022_ : (Ljava/util/function/Predicate;ILnet/minecraft/world/Container;)I
/*     */     //   1449: pop
/*     */     //   1450: goto -> 1459
/*     */     //   1453: iinc #30, 1
/*     */     //   1456: goto -> 1264
/*     */     //   1459: goto -> 1870
/*     */     //   1462: aload_1
/*     */     //   1463: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1466: ifeq -> 1486
/*     */     //   1469: aload_1
/*     */     //   1470: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1473: astore #28
/*     */     //   1475: aload #28
/*     */     //   1477: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   1480: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   1483: goto -> 1489
/*     */     //   1486: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   1489: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1492: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INSECT_ARMOR_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1495: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1498: if_acmpeq -> 1598
/*     */     //   1501: aload_1
/*     */     //   1502: astore #29
/*     */     //   1504: aload #29
/*     */     //   1506: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1509: ifeq -> 1559
/*     */     //   1512: aload #29
/*     */     //   1514: checkcast net/minecraft/world/entity/player/Player
/*     */     //   1517: astore #30
/*     */     //   1519: aload #30
/*     */     //   1521: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1524: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*     */     //   1527: iconst_3
/*     */     //   1528: new net/minecraft/world/item/ItemStack
/*     */     //   1531: dup
/*     */     //   1532: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INSECT_ARMOR_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1535: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1538: checkcast net/minecraft/world/level/ItemLike
/*     */     //   1541: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*     */     //   1544: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*     */     //   1547: pop
/*     */     //   1548: aload #30
/*     */     //   1550: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1553: invokevirtual m_6596_ : ()V
/*     */     //   1556: goto -> 1598
/*     */     //   1559: aload #29
/*     */     //   1561: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1564: ifeq -> 1598
/*     */     //   1567: aload #29
/*     */     //   1569: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1572: astore #31
/*     */     //   1574: aload #31
/*     */     //   1576: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   1579: new net/minecraft/world/item/ItemStack
/*     */     //   1582: dup
/*     */     //   1583: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INSECT_ARMOR_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1586: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1589: checkcast net/minecraft/world/level/ItemLike
/*     */     //   1592: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*     */     //   1595: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   1598: aload_1
/*     */     //   1599: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1602: ifeq -> 1622
/*     */     //   1605: aload_1
/*     */     //   1606: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1609: astore #28
/*     */     //   1611: aload #28
/*     */     //   1613: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   1616: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   1619: goto -> 1625
/*     */     //   1622: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   1625: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1628: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INSECT_ARMOR_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1631: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1634: if_acmpeq -> 1734
/*     */     //   1637: aload_1
/*     */     //   1638: astore #29
/*     */     //   1640: aload #29
/*     */     //   1642: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1645: ifeq -> 1695
/*     */     //   1648: aload #29
/*     */     //   1650: checkcast net/minecraft/world/entity/player/Player
/*     */     //   1653: astore #30
/*     */     //   1655: aload #30
/*     */     //   1657: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1660: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*     */     //   1663: iconst_2
/*     */     //   1664: new net/minecraft/world/item/ItemStack
/*     */     //   1667: dup
/*     */     //   1668: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INSECT_ARMOR_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1671: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1674: checkcast net/minecraft/world/level/ItemLike
/*     */     //   1677: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*     */     //   1680: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*     */     //   1683: pop
/*     */     //   1684: aload #30
/*     */     //   1686: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1689: invokevirtual m_6596_ : ()V
/*     */     //   1692: goto -> 1734
/*     */     //   1695: aload #29
/*     */     //   1697: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1700: ifeq -> 1734
/*     */     //   1703: aload #29
/*     */     //   1705: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1708: astore #31
/*     */     //   1710: aload #31
/*     */     //   1712: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   1715: new net/minecraft/world/item/ItemStack
/*     */     //   1718: dup
/*     */     //   1719: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INSECT_ARMOR_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1722: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1725: checkcast net/minecraft/world/level/ItemLike
/*     */     //   1728: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*     */     //   1731: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   1734: aload_1
/*     */     //   1735: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1738: ifeq -> 1758
/*     */     //   1741: aload_1
/*     */     //   1742: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1745: astore #28
/*     */     //   1747: aload #28
/*     */     //   1749: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   1752: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   1755: goto -> 1761
/*     */     //   1758: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   1761: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1764: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INSECT_ARMOR_LEGGINGS : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1767: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1770: if_acmpeq -> 1870
/*     */     //   1773: aload_1
/*     */     //   1774: astore #29
/*     */     //   1776: aload #29
/*     */     //   1778: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1781: ifeq -> 1831
/*     */     //   1784: aload #29
/*     */     //   1786: checkcast net/minecraft/world/entity/player/Player
/*     */     //   1789: astore #30
/*     */     //   1791: aload #30
/*     */     //   1793: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1796: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*     */     //   1799: iconst_1
/*     */     //   1800: new net/minecraft/world/item/ItemStack
/*     */     //   1803: dup
/*     */     //   1804: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INSECT_ARMOR_LEGGINGS : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1807: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1810: checkcast net/minecraft/world/level/ItemLike
/*     */     //   1813: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*     */     //   1816: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*     */     //   1819: pop
/*     */     //   1820: aload #30
/*     */     //   1822: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1825: invokevirtual m_6596_ : ()V
/*     */     //   1828: goto -> 1870
/*     */     //   1831: aload #29
/*     */     //   1833: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1836: ifeq -> 1870
/*     */     //   1839: aload #29
/*     */     //   1841: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1844: astore #31
/*     */     //   1846: aload #31
/*     */     //   1848: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   1851: new net/minecraft/world/item/ItemStack
/*     */     //   1854: dup
/*     */     //   1855: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INSECT_ARMOR_LEGGINGS : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1858: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1861: checkcast net/minecraft/world/level/ItemLike
/*     */     //   1864: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*     */     //   1867: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   1870: aload_1
/*     */     //   1871: invokevirtual m_6084_ : ()Z
/*     */     //   1874: ifne -> 1908
/*     */     //   1877: aload_1
/*     */     //   1878: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1881: ifeq -> 1905
/*     */     //   1884: aload_1
/*     */     //   1885: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1888: astore #28
/*     */     //   1890: aload #28
/*     */     //   1892: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSECT_ARMOR_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1895: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1898: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   1901: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   1904: pop
/*     */     //   1905: goto -> 2312
/*     */     //   1908: aload_1
/*     */     //   1909: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1912: ifeq -> 1938
/*     */     //   1915: aload_1
/*     */     //   1916: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1919: astore #28
/*     */     //   1921: aload #28
/*     */     //   1923: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1926: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1929: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   1932: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   1935: ifne -> 2026
/*     */     //   1938: aload_1
/*     */     //   1939: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1942: ifeq -> 1982
/*     */     //   1945: aload_1
/*     */     //   1946: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1949: astore #29
/*     */     //   1951: aload #29
/*     */     //   1953: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1956: invokevirtual m_5776_ : ()Z
/*     */     //   1959: ifne -> 1982
/*     */     //   1962: aload #29
/*     */     //   1964: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   1967: dup
/*     */     //   1968: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   1971: iconst_2
/*     */     //   1972: iconst_2
/*     */     //   1973: iconst_0
/*     */     //   1974: iconst_0
/*     */     //   1975: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   1978: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   1981: pop
/*     */     //   1982: aload_1
/*     */     //   1983: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1986: ifeq -> 2026
/*     */     //   1989: aload_1
/*     */     //   1990: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1993: astore #29
/*     */     //   1995: aload #29
/*     */     //   1997: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2000: invokevirtual m_5776_ : ()Z
/*     */     //   2003: ifne -> 2026
/*     */     //   2006: aload #29
/*     */     //   2008: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   2011: dup
/*     */     //   2012: getstatic net/minecraft/world/effect/MobEffects.f_19603_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   2015: iconst_2
/*     */     //   2016: iconst_1
/*     */     //   2017: iconst_0
/*     */     //   2018: iconst_0
/*     */     //   2019: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   2022: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   2025: pop
/*     */     //   2026: dload #25
/*     */     //   2028: ldc2_w 10.0
/*     */     //   2031: drem
/*     */     //   2032: dconst_0
/*     */     //   2033: dcmpl
/*     */     //   2034: ifne -> 2312
/*     */     //   2037: aload_1
/*     */     //   2038: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2041: ifeq -> 2087
/*     */     //   2044: aload_1
/*     */     //   2045: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2048: astore #28
/*     */     //   2050: aload #28
/*     */     //   2052: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSECT_ARMOR_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2055: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2058: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2061: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2064: ifeq -> 2087
/*     */     //   2067: aload #28
/*     */     //   2069: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSECT_ARMOR_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2072: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2075: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2078: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   2081: invokevirtual m_19564_ : ()I
/*     */     //   2084: goto -> 2088
/*     */     //   2087: iconst_0
/*     */     //   2088: aload_1
/*     */     //   2089: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2092: ifeq -> 2126
/*     */     //   2095: aload_1
/*     */     //   2096: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2099: astore #29
/*     */     //   2101: aload #29
/*     */     //   2103: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   2106: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2109: ifeq -> 2126
/*     */     //   2112: aload #29
/*     */     //   2114: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   2117: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   2120: invokevirtual m_19564_ : ()I
/*     */     //   2123: goto -> 2127
/*     */     //   2126: iconst_0
/*     */     //   2127: if_icmpge -> 2248
/*     */     //   2130: aload_1
/*     */     //   2131: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2134: ifeq -> 2158
/*     */     //   2137: aload_1
/*     */     //   2138: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2141: astore #30
/*     */     //   2143: aload #30
/*     */     //   2145: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSECT_ARMOR_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2148: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2151: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2154: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2157: pop
/*     */     //   2158: aload_1
/*     */     //   2159: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2162: ifeq -> 2248
/*     */     //   2165: aload_1
/*     */     //   2166: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2169: astore #30
/*     */     //   2171: aload #30
/*     */     //   2173: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2176: invokevirtual m_5776_ : ()Z
/*     */     //   2179: ifne -> 2248
/*     */     //   2182: aload #30
/*     */     //   2184: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   2187: dup
/*     */     //   2188: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSECT_ARMOR_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2191: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2194: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2197: dload #25
/*     */     //   2199: d2i
/*     */     //   2200: aload_1
/*     */     //   2201: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2204: ifeq -> 2238
/*     */     //   2207: aload_1
/*     */     //   2208: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2211: astore #31
/*     */     //   2213: aload #31
/*     */     //   2215: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   2218: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2221: ifeq -> 2238
/*     */     //   2224: aload #31
/*     */     //   2226: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   2229: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   2232: invokevirtual m_19564_ : ()I
/*     */     //   2235: goto -> 2239
/*     */     //   2238: iconst_0
/*     */     //   2239: iconst_1
/*     */     //   2240: iconst_1
/*     */     //   2241: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   2244: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   2247: pop
/*     */     //   2248: aload_1
/*     */     //   2249: instanceof net/minecraft/world/entity/player/Player
/*     */     //   2252: ifeq -> 2312
/*     */     //   2255: aload_1
/*     */     //   2256: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   2259: aconst_null
/*     */     //   2260: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   2263: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   2266: dup
/*     */     //   2267: invokespecial <init> : ()V
/*     */     //   2270: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   2273: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   2276: getfield PlayerCursePower : D
/*     */     //   2279: dconst_1
/*     */     //   2280: dcmpg
/*     */     //   2281: ifge -> 2312
/*     */     //   2284: aload_1
/*     */     //   2285: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2288: ifeq -> 2312
/*     */     //   2291: aload_1
/*     */     //   2292: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2295: astore #28
/*     */     //   2297: aload #28
/*     */     //   2299: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSECT_ARMOR_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2302: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2305: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2308: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2311: pop
/*     */     //   2312: aload_1
/*     */     //   2313: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2316: ldc_w 'canFly'
/*     */     //   2319: iconst_1
/*     */     //   2320: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   2323: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #24	-> 0
/*     */     //   #25	-> 4
/*     */     //   #26	-> 5
/*     */     //   #27	-> 7
/*     */     //   #28	-> 9
/*     */     //   #29	-> 14
/*     */     //   #30	-> 17
/*     */     //   #31	-> 20
/*     */     //   #32	-> 23
/*     */     //   #33	-> 26
/*     */     //   #34	-> 29
/*     */     //   #35	-> 32
/*     */     //   #36	-> 35
/*     */     //   #37	-> 38
/*     */     //   #38	-> 41
/*     */     //   #39	-> 44
/*     */     //   #40	-> 47
/*     */     //   #41	-> 50
/*     */     //   #42	-> 55
/*     */     //   #43	-> 109
/*     */     //   #44	-> 120
/*     */     //   #45	-> 124
/*     */     //   #46	-> 163
/*     */     //   #47	-> 184
/*     */     //   #48	-> 195
/*     */     //   #49	-> 208
/*     */     //   #50	-> 243
/*     */     //   #51	-> 249
/*     */     //   #54	-> 256
/*     */     //   #55	-> 259
/*     */     //   #56	-> 274
/*     */     //   #57	-> 292
/*     */     //   #58	-> 303
/*     */     //   #59	-> 318
/*     */     //   #63	-> 331
/*     */     //   #64	-> 340
/*     */     //   #65	-> 363
/*     */     //   #66	-> 371
/*     */     //   #67	-> 392
/*     */     //   #68	-> 412
/*     */     //   #69	-> 429
/*     */     //   #71	-> 443
/*     */     //   #72	-> 446
/*     */     //   #73	-> 461
/*     */     //   #74	-> 479
/*     */     //   #75	-> 490
/*     */     //   #76	-> 505
/*     */     //   #79	-> 518
/*     */     //   #80	-> 531
/*     */     //   #81	-> 535
/*     */     //   #83	-> 560
/*     */     //   #66	-> 563
/*     */     //   #89	-> 569
/*     */     //   #90	-> 608
/*     */     //   #91	-> 629
/*     */     //   #92	-> 640
/*     */     //   #93	-> 653
/*     */     //   #94	-> 688
/*     */     //   #95	-> 694
/*     */     //   #98	-> 701
/*     */     //   #99	-> 704
/*     */     //   #100	-> 719
/*     */     //   #101	-> 737
/*     */     //   #102	-> 748
/*     */     //   #103	-> 763
/*     */     //   #107	-> 776
/*     */     //   #108	-> 785
/*     */     //   #109	-> 808
/*     */     //   #110	-> 816
/*     */     //   #111	-> 837
/*     */     //   #112	-> 857
/*     */     //   #113	-> 874
/*     */     //   #115	-> 888
/*     */     //   #116	-> 891
/*     */     //   #117	-> 906
/*     */     //   #118	-> 924
/*     */     //   #119	-> 935
/*     */     //   #120	-> 950
/*     */     //   #123	-> 963
/*     */     //   #124	-> 976
/*     */     //   #125	-> 980
/*     */     //   #127	-> 1005
/*     */     //   #110	-> 1008
/*     */     //   #133	-> 1014
/*     */     //   #134	-> 1053
/*     */     //   #135	-> 1074
/*     */     //   #136	-> 1085
/*     */     //   #137	-> 1098
/*     */     //   #138	-> 1133
/*     */     //   #139	-> 1139
/*     */     //   #142	-> 1146
/*     */     //   #143	-> 1149
/*     */     //   #144	-> 1164
/*     */     //   #145	-> 1182
/*     */     //   #146	-> 1193
/*     */     //   #147	-> 1208
/*     */     //   #151	-> 1221
/*     */     //   #152	-> 1230
/*     */     //   #153	-> 1253
/*     */     //   #154	-> 1261
/*     */     //   #155	-> 1282
/*     */     //   #156	-> 1302
/*     */     //   #157	-> 1319
/*     */     //   #159	-> 1333
/*     */     //   #160	-> 1336
/*     */     //   #161	-> 1351
/*     */     //   #162	-> 1369
/*     */     //   #163	-> 1380
/*     */     //   #164	-> 1395
/*     */     //   #167	-> 1408
/*     */     //   #168	-> 1421
/*     */     //   #169	-> 1425
/*     */     //   #171	-> 1450
/*     */     //   #154	-> 1453
/*     */     //   #175	-> 1459
/*     */     //   #178	-> 1462
/*     */     //   #180	-> 1501
/*     */     //   #181	-> 1504
/*     */     //   #182	-> 1519
/*     */     //   #183	-> 1548
/*     */     //   #184	-> 1559
/*     */     //   #185	-> 1574
/*     */     //   #189	-> 1598
/*     */     //   #191	-> 1637
/*     */     //   #192	-> 1640
/*     */     //   #193	-> 1655
/*     */     //   #194	-> 1684
/*     */     //   #195	-> 1695
/*     */     //   #196	-> 1710
/*     */     //   #200	-> 1734
/*     */     //   #202	-> 1773
/*     */     //   #203	-> 1776
/*     */     //   #204	-> 1791
/*     */     //   #205	-> 1820
/*     */     //   #206	-> 1831
/*     */     //   #207	-> 1846
/*     */     //   #213	-> 1870
/*     */     //   #214	-> 1877
/*     */     //   #215	-> 1890
/*     */     //   #217	-> 1908
/*     */     //   #218	-> 1938
/*     */     //   #219	-> 1962
/*     */     //   #220	-> 1982
/*     */     //   #221	-> 2006
/*     */     //   #223	-> 2026
/*     */     //   #224	-> 2037
/*     */     //   #225	-> 2067
/*     */     //   #226	-> 2087
/*     */     //   #227	-> 2130
/*     */     //   #228	-> 2143
/*     */     //   #229	-> 2158
/*     */     //   #230	-> 2182
/*     */     //   #231	-> 2200
/*     */     //   #230	-> 2244
/*     */     //   #233	-> 2248
/*     */     //   #234	-> 2255
/*     */     //   #235	-> 2284
/*     */     //   #236	-> 2297
/*     */     //   #241	-> 2312
/*     */     //   #242	-> 2323
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   68	38	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   137	11	28	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   221	11	31	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   243	13	30	_setstack	Lnet/minecraft/world/item/ItemStack;
/*     */     //   208	48	29	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   274	29	30	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   318	13	31	_living	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   259	72	29	_entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   461	29	33	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   505	13	34	_living	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   446	72	32	_entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   535	25	33	_stktoremove	Lnet/minecraft/world/item/ItemStack;
/*     */     //   531	29	32	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   412	151	31	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
/*     */     //   374	195	30	_idx	I
/*     */     //   340	229	29	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
/*     */     //   582	11	28	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   666	11	31	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   688	13	30	_setstack	Lnet/minecraft/world/item/ItemStack;
/*     */     //   653	48	29	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   719	29	30	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   763	13	31	_living	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   704	72	29	_entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   906	29	33	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   950	13	34	_living	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   891	72	32	_entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   980	25	33	_stktoremove	Lnet/minecraft/world/item/ItemStack;
/*     */     //   976	29	32	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   857	151	31	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
/*     */     //   819	195	30	_idx	I
/*     */     //   785	229	29	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
/*     */     //   1027	11	28	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1111	11	31	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1133	13	30	_setstack	Lnet/minecraft/world/item/ItemStack;
/*     */     //   1098	48	29	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1164	29	30	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1208	13	31	_living	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1149	72	29	_entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   1351	29	33	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1395	13	34	_living	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1336	72	32	_entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   1425	25	33	_stktoremove	Lnet/minecraft/world/item/ItemStack;
/*     */     //   1421	29	32	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1302	151	31	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
/*     */     //   1264	195	30	_idx	I
/*     */     //   1230	229	29	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
/*     */     //   1475	11	28	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1519	40	30	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1574	24	31	_living	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1504	94	29	_entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   1611	11	28	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1655	40	30	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1710	24	31	_living	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1640	94	29	_entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   1747	11	28	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1791	40	30	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1846	24	31	_living	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1776	94	29	_entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   1890	15	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1921	17	28	_livEnt61	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1951	31	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1995	31	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2050	37	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2101	25	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2143	15	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2213	25	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2171	77	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2297	15	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   0	2324	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*     */     //   0	2324	1	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   7	2317	2	Player	Z
/*     */     //   9	2315	3	kashimo	Z
/*     */     //   14	2310	4	item_a	Lnet/minecraft/world/item/ItemStack;
/*     */     //   17	2307	5	amount	D
/*     */     //   20	2304	7	x_pos	D
/*     */     //   23	2301	9	z_pos	D
/*     */     //   26	2298	11	yaw	D
/*     */     //   29	2295	13	yaw_fix	D
/*     */     //   32	2292	15	loop_num	D
/*     */     //   35	2289	17	width	D
/*     */     //   38	2286	19	pitch	D
/*     */     //   41	2283	21	y_pos	D
/*     */     //   44	2280	23	height	D
/*     */     //   47	2277	25	tick	D
/*     */     //   50	2274	27	entity_a	Lnet/minecraft/world/entity/Entity;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   340	229	29	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
/*     */     //   785	229	29	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
/*     */     //   1230	229	29	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\InsectArmorActivetickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */