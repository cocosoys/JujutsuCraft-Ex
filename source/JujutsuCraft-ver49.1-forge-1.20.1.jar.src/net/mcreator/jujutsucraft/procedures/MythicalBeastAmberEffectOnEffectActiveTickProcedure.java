/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class MythicalBeastAmberEffectOnEffectActiveTickProcedure {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload_1
/*    */     //   1: ifnonnull -> 5
/*    */     //   4: return
/*    */     //   5: iconst_0
/*    */     //   6: istore_2
/*    */     //   7: iconst_0
/*    */     //   8: istore_3
/*    */     //   9: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   12: astore #4
/*    */     //   14: dconst_0
/*    */     //   15: dstore #5
/*    */     //   17: dconst_0
/*    */     //   18: dstore #7
/*    */     //   20: aload_1
/*    */     //   21: invokevirtual m_6084_ : ()Z
/*    */     //   24: ifeq -> 1401
/*    */     //   27: aload_1
/*    */     //   28: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   31: ifeq -> 78
/*    */     //   34: aload_1
/*    */     //   35: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   38: astore #9
/*    */     //   40: aload #9
/*    */     //   42: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.MYTHICAL_BEAST_AMBER_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   45: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   48: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   51: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   54: ifeq -> 78
/*    */     //   57: aload #9
/*    */     //   59: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.MYTHICAL_BEAST_AMBER_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   62: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   65: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   68: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   71: invokevirtual m_19557_ : ()I
/*    */     //   74: i2d
/*    */     //   75: goto -> 79
/*    */     //   78: dconst_0
/*    */     //   79: dstore #7
/*    */     //   81: aload_1
/*    */     //   82: instanceof net/mcreator/jujutsucraft/entity/KashimoHajimeEntity
/*    */     //   85: istore_3
/*    */     //   86: aload_1
/*    */     //   87: instanceof net/minecraft/world/entity/player/Player
/*    */     //   90: istore_2
/*    */     //   91: aload_1
/*    */     //   92: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   95: ifeq -> 141
/*    */     //   98: aload_1
/*    */     //   99: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   102: astore #9
/*    */     //   104: aload #9
/*    */     //   106: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   109: invokevirtual m_5776_ : ()Z
/*    */     //   112: ifne -> 141
/*    */     //   115: aload #9
/*    */     //   117: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   120: dup
/*    */     //   121: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   124: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   127: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   130: iconst_5
/*    */     //   131: iconst_0
/*    */     //   132: iconst_0
/*    */     //   133: iconst_0
/*    */     //   134: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   137: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   140: pop
/*    */     //   141: aload_1
/*    */     //   142: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   145: ifeq -> 187
/*    */     //   148: aload_1
/*    */     //   149: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   152: astore #9
/*    */     //   154: aload #9
/*    */     //   156: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   159: invokevirtual m_5776_ : ()Z
/*    */     //   162: ifne -> 187
/*    */     //   165: aload #9
/*    */     //   167: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   170: dup
/*    */     //   171: getstatic net/minecraft/world/effect/MobEffects.f_19611_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   174: sipush #219
/*    */     //   177: iconst_1
/*    */     //   178: iconst_0
/*    */     //   179: iconst_0
/*    */     //   180: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   183: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   186: pop
/*    */     //   187: aload_1
/*    */     //   188: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   191: ifeq -> 237
/*    */     //   194: aload_1
/*    */     //   195: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   198: astore #9
/*    */     //   200: aload #9
/*    */     //   202: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.MYTHICAL_BEAST_AMBER_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   205: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   208: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   211: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   214: ifeq -> 237
/*    */     //   217: aload #9
/*    */     //   219: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.MYTHICAL_BEAST_AMBER_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   222: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   225: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   228: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   231: invokevirtual m_19564_ : ()I
/*    */     //   234: goto -> 238
/*    */     //   237: iconst_0
/*    */     //   238: aload_1
/*    */     //   239: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   242: ifeq -> 276
/*    */     //   245: aload_1
/*    */     //   246: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   249: astore #10
/*    */     //   251: aload #10
/*    */     //   253: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   256: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   259: ifeq -> 276
/*    */     //   262: aload #10
/*    */     //   264: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   267: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   270: invokevirtual m_19564_ : ()I
/*    */     //   273: goto -> 277
/*    */     //   276: iconst_0
/*    */     //   277: if_icmpge -> 398
/*    */     //   280: aload_1
/*    */     //   281: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   284: ifeq -> 308
/*    */     //   287: aload_1
/*    */     //   288: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   291: astore #11
/*    */     //   293: aload #11
/*    */     //   295: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.MYTHICAL_BEAST_AMBER_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   298: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   301: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   304: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   307: pop
/*    */     //   308: aload_1
/*    */     //   309: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   312: ifeq -> 398
/*    */     //   315: aload_1
/*    */     //   316: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   319: astore #11
/*    */     //   321: aload #11
/*    */     //   323: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   326: invokevirtual m_5776_ : ()Z
/*    */     //   329: ifne -> 398
/*    */     //   332: aload #11
/*    */     //   334: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   337: dup
/*    */     //   338: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.MYTHICAL_BEAST_AMBER_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   341: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   344: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   347: dload #7
/*    */     //   349: d2i
/*    */     //   350: aload_1
/*    */     //   351: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   354: ifeq -> 388
/*    */     //   357: aload_1
/*    */     //   358: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   361: astore #12
/*    */     //   363: aload #12
/*    */     //   365: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   368: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   371: ifeq -> 388
/*    */     //   374: aload #12
/*    */     //   376: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   379: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   382: invokevirtual m_19564_ : ()I
/*    */     //   385: goto -> 389
/*    */     //   388: iconst_0
/*    */     //   389: iconst_1
/*    */     //   390: iconst_1
/*    */     //   391: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   394: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   397: pop
/*    */     //   398: iload_2
/*    */     //   399: ifeq -> 432
/*    */     //   402: aload_1
/*    */     //   403: getfield f_19797_ : I
/*    */     //   406: bipush #10
/*    */     //   408: irem
/*    */     //   409: ifne -> 520
/*    */     //   412: aload_1
/*    */     //   413: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   416: aconst_null
/*    */     //   417: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   420: aload_1
/*    */     //   421: <illegal opcode> accept : (Lnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*    */     //   426: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*    */     //   429: goto -> 520
/*    */     //   432: aload_1
/*    */     //   433: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   436: ifeq -> 476
/*    */     //   439: aload_1
/*    */     //   440: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   443: astore #9
/*    */     //   445: aload #9
/*    */     //   447: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   450: invokevirtual m_5776_ : ()Z
/*    */     //   453: ifne -> 476
/*    */     //   456: aload #9
/*    */     //   458: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   461: dup
/*    */     //   462: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   465: iconst_2
/*    */     //   466: iconst_2
/*    */     //   467: iconst_0
/*    */     //   468: iconst_0
/*    */     //   469: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   472: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   475: pop
/*    */     //   476: aload_1
/*    */     //   477: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   480: ifeq -> 520
/*    */     //   483: aload_1
/*    */     //   484: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   487: astore #9
/*    */     //   489: aload #9
/*    */     //   491: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   494: invokevirtual m_5776_ : ()Z
/*    */     //   497: ifne -> 520
/*    */     //   500: aload #9
/*    */     //   502: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   505: dup
/*    */     //   506: getstatic net/minecraft/world/effect/MobEffects.f_19603_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   509: iconst_2
/*    */     //   510: iconst_1
/*    */     //   511: iconst_0
/*    */     //   512: iconst_0
/*    */     //   513: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   516: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   519: pop
/*    */     //   520: iload_2
/*    */     //   521: ifeq -> 943
/*    */     //   524: aload_1
/*    */     //   525: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   528: ifeq -> 548
/*    */     //   531: aload_1
/*    */     //   532: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   535: astore #9
/*    */     //   537: aload #9
/*    */     //   539: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   542: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   545: goto -> 551
/*    */     //   548: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   551: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   554: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MYTHICAL_BEAST_AMBER_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   557: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   560: if_acmpeq -> 1297
/*    */     //   563: new net/minecraft/world/item/ItemStack
/*    */     //   566: dup
/*    */     //   567: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MYTHICAL_BEAST_AMBER_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   570: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   573: checkcast net/minecraft/world/level/ItemLike
/*    */     //   576: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*    */     //   579: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   582: astore #4
/*    */     //   584: new java/util/concurrent/atomic/AtomicReference
/*    */     //   587: dup
/*    */     //   588: invokespecial <init> : ()V
/*    */     //   591: astore #10
/*    */     //   593: aload_1
/*    */     //   594: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   597: aconst_null
/*    */     //   598: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   601: aload #10
/*    */     //   603: dup
/*    */     //   604: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   607: pop
/*    */     //   608: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*    */     //   613: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*    */     //   616: aload #10
/*    */     //   618: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   621: ifnull -> 810
/*    */     //   624: iconst_0
/*    */     //   625: istore #11
/*    */     //   627: iload #11
/*    */     //   629: aload #10
/*    */     //   631: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   634: checkcast net/minecraftforge/items/IItemHandler
/*    */     //   637: invokeinterface getSlots : ()I
/*    */     //   642: if_icmpge -> 810
/*    */     //   645: aload #10
/*    */     //   647: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   650: checkcast net/minecraftforge/items/IItemHandler
/*    */     //   653: iload #11
/*    */     //   655: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
/*    */     //   660: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   663: astore #12
/*    */     //   665: aload #10
/*    */     //   667: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   670: checkcast net/minecraftforge/items/IItemHandler
/*    */     //   673: iload #11
/*    */     //   675: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
/*    */     //   680: astore #12
/*    */     //   682: aload #12
/*    */     //   684: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   687: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MYTHICAL_BEAST_AMBER_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   690: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   693: if_acmpne -> 804
/*    */     //   696: aload #12
/*    */     //   698: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   701: ldc 'hand'
/*    */     //   703: invokevirtual m_128441_ : (Ljava/lang/String;)Z
/*    */     //   706: ifeq -> 722
/*    */     //   709: aload #12
/*    */     //   711: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   714: ldc 'hand'
/*    */     //   716: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   719: ifne -> 804
/*    */     //   722: aload #12
/*    */     //   724: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   727: ldc 'effect_item'
/*    */     //   729: invokevirtual m_128441_ : (Ljava/lang/String;)Z
/*    */     //   732: ifeq -> 804
/*    */     //   735: aload #12
/*    */     //   737: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   740: ldc 'effect_item'
/*    */     //   742: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   745: ifeq -> 804
/*    */     //   748: aload #12
/*    */     //   750: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   753: astore #4
/*    */     //   755: aload_1
/*    */     //   756: instanceof net/minecraft/world/entity/player/Player
/*    */     //   759: ifeq -> 801
/*    */     //   762: aload_1
/*    */     //   763: checkcast net/minecraft/world/entity/player/Player
/*    */     //   766: astore #13
/*    */     //   768: aload #12
/*    */     //   770: astore #14
/*    */     //   772: aload #13
/*    */     //   774: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   777: aload #14
/*    */     //   779: <illegal opcode> test : (Lnet/minecraft/world/item/ItemStack;)Ljava/util/function/Predicate;
/*    */     //   784: aload #12
/*    */     //   786: invokevirtual m_41613_ : ()I
/*    */     //   789: aload #13
/*    */     //   791: getfield f_36095_ : Lnet/minecraft/world/inventory/InventoryMenu;
/*    */     //   794: invokevirtual m_39730_ : ()Lnet/minecraft/world/inventory/CraftingContainer;
/*    */     //   797: invokevirtual m_36022_ : (Ljava/util/function/Predicate;ILnet/minecraft/world/Container;)I
/*    */     //   800: pop
/*    */     //   801: goto -> 810
/*    */     //   804: iinc #11, 1
/*    */     //   807: goto -> 627
/*    */     //   810: aload_1
/*    */     //   811: instanceof net/minecraft/world/entity/player/Player
/*    */     //   814: ifeq -> 871
/*    */     //   817: aload_1
/*    */     //   818: checkcast net/minecraft/world/entity/player/Player
/*    */     //   821: astore #10
/*    */     //   823: aload_1
/*    */     //   824: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   827: ifeq -> 847
/*    */     //   830: aload_1
/*    */     //   831: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   834: astore #12
/*    */     //   836: aload #12
/*    */     //   838: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   841: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   844: goto -> 850
/*    */     //   847: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   850: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   853: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   856: astore #11
/*    */     //   858: aload #11
/*    */     //   860: iconst_1
/*    */     //   861: invokevirtual m_41764_ : (I)V
/*    */     //   864: aload #10
/*    */     //   866: aload #11
/*    */     //   868: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
/*    */     //   871: aload_1
/*    */     //   872: astore #10
/*    */     //   874: aload #10
/*    */     //   876: instanceof net/minecraft/world/entity/player/Player
/*    */     //   879: ifeq -> 915
/*    */     //   882: aload #10
/*    */     //   884: checkcast net/minecraft/world/entity/player/Player
/*    */     //   887: astore #11
/*    */     //   889: aload #11
/*    */     //   891: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   894: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*    */     //   897: iconst_3
/*    */     //   898: aload #4
/*    */     //   900: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*    */     //   903: pop
/*    */     //   904: aload #11
/*    */     //   906: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   909: invokevirtual m_6596_ : ()V
/*    */     //   912: goto -> 940
/*    */     //   915: aload #10
/*    */     //   917: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   920: ifeq -> 940
/*    */     //   923: aload #10
/*    */     //   925: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   928: astore #12
/*    */     //   930: aload #12
/*    */     //   932: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   935: aload #4
/*    */     //   937: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*    */     //   940: goto -> 1297
/*    */     //   943: aload_1
/*    */     //   944: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   947: ifeq -> 964
/*    */     //   950: aload_1
/*    */     //   951: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   954: astore #9
/*    */     //   956: aload #9
/*    */     //   958: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   961: goto -> 967
/*    */     //   964: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   967: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   970: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MYTHICAL_BEAST_AMBER_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   973: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   976: if_acmpeq -> 1052
/*    */     //   979: aload_1
/*    */     //   980: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   983: ifeq -> 1052
/*    */     //   986: aload_1
/*    */     //   987: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   990: astore #10
/*    */     //   992: new net/minecraft/world/item/ItemStack
/*    */     //   995: dup
/*    */     //   996: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MYTHICAL_BEAST_AMBER_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   999: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1002: checkcast net/minecraft/world/level/ItemLike
/*    */     //   1005: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*    */     //   1008: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   1011: astore #11
/*    */     //   1013: aload #11
/*    */     //   1015: iconst_1
/*    */     //   1016: invokevirtual m_41764_ : (I)V
/*    */     //   1019: aload #10
/*    */     //   1021: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
/*    */     //   1024: aload #11
/*    */     //   1026: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
/*    */     //   1029: aload #10
/*    */     //   1031: instanceof net/minecraft/world/entity/player/Player
/*    */     //   1034: ifeq -> 1052
/*    */     //   1037: aload #10
/*    */     //   1039: checkcast net/minecraft/world/entity/player/Player
/*    */     //   1042: astore #12
/*    */     //   1044: aload #12
/*    */     //   1046: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   1049: invokevirtual m_6596_ : ()V
/*    */     //   1052: aload_1
/*    */     //   1053: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1056: ifeq -> 1073
/*    */     //   1059: aload_1
/*    */     //   1060: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1063: astore #9
/*    */     //   1065: aload #9
/*    */     //   1067: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   1070: goto -> 1076
/*    */     //   1073: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   1076: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   1079: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MYTHICAL_BEAST_AMBER_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1082: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1085: if_acmpeq -> 1161
/*    */     //   1088: aload_1
/*    */     //   1089: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1092: ifeq -> 1161
/*    */     //   1095: aload_1
/*    */     //   1096: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1099: astore #10
/*    */     //   1101: new net/minecraft/world/item/ItemStack
/*    */     //   1104: dup
/*    */     //   1105: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MYTHICAL_BEAST_AMBER_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1108: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1111: checkcast net/minecraft/world/level/ItemLike
/*    */     //   1114: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*    */     //   1117: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   1120: astore #11
/*    */     //   1122: aload #11
/*    */     //   1124: iconst_1
/*    */     //   1125: invokevirtual m_41764_ : (I)V
/*    */     //   1128: aload #10
/*    */     //   1130: getstatic net/minecraft/world/InteractionHand.OFF_HAND : Lnet/minecraft/world/InteractionHand;
/*    */     //   1133: aload #11
/*    */     //   1135: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
/*    */     //   1138: aload #10
/*    */     //   1140: instanceof net/minecraft/world/entity/player/Player
/*    */     //   1143: ifeq -> 1161
/*    */     //   1146: aload #10
/*    */     //   1148: checkcast net/minecraft/world/entity/player/Player
/*    */     //   1151: astore #12
/*    */     //   1153: aload #12
/*    */     //   1155: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   1158: invokevirtual m_6596_ : ()V
/*    */     //   1161: aload_1
/*    */     //   1162: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1165: ifeq -> 1185
/*    */     //   1168: aload_1
/*    */     //   1169: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1172: astore #9
/*    */     //   1174: aload #9
/*    */     //   1176: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   1179: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   1182: goto -> 1188
/*    */     //   1185: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   1188: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   1191: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MYTHICAL_BEAST_AMBER_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1194: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1197: if_acmpeq -> 1297
/*    */     //   1200: aload_1
/*    */     //   1201: astore #10
/*    */     //   1203: aload #10
/*    */     //   1205: instanceof net/minecraft/world/entity/player/Player
/*    */     //   1208: ifeq -> 1258
/*    */     //   1211: aload #10
/*    */     //   1213: checkcast net/minecraft/world/entity/player/Player
/*    */     //   1216: astore #11
/*    */     //   1218: aload #11
/*    */     //   1220: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   1223: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*    */     //   1226: iconst_3
/*    */     //   1227: new net/minecraft/world/item/ItemStack
/*    */     //   1230: dup
/*    */     //   1231: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MYTHICAL_BEAST_AMBER_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1234: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1237: checkcast net/minecraft/world/level/ItemLike
/*    */     //   1240: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*    */     //   1243: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*    */     //   1246: pop
/*    */     //   1247: aload #11
/*    */     //   1249: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   1252: invokevirtual m_6596_ : ()V
/*    */     //   1255: goto -> 1297
/*    */     //   1258: aload #10
/*    */     //   1260: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1263: ifeq -> 1297
/*    */     //   1266: aload #10
/*    */     //   1268: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1271: astore #12
/*    */     //   1273: aload #12
/*    */     //   1275: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   1278: new net/minecraft/world/item/ItemStack
/*    */     //   1281: dup
/*    */     //   1282: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MYTHICAL_BEAST_AMBER_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1285: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1288: checkcast net/minecraft/world/level/ItemLike
/*    */     //   1291: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*    */     //   1294: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*    */     //   1297: aload_1
/*    */     //   1298: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1301: ldc_w 'skill'
/*    */     //   1304: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1307: dconst_0
/*    */     //   1308: dcmpl
/*    */     //   1309: ifne -> 1429
/*    */     //   1312: aload_1
/*    */     //   1313: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*    */     //   1316: dstore #5
/*    */     //   1318: aload_0
/*    */     //   1319: dconst_1
/*    */     //   1320: dload #5
/*    */     //   1322: dmul
/*    */     //   1323: ldc2_w 90.0
/*    */     //   1326: ldc2_w 0.5
/*    */     //   1329: dload #5
/*    */     //   1331: dmul
/*    */     //   1332: ldc2_w 0.75
/*    */     //   1335: dload #5
/*    */     //   1337: dmul
/*    */     //   1338: ldc2_w 0.75
/*    */     //   1341: dload #5
/*    */     //   1343: dmul
/*    */     //   1344: aload_1
/*    */     //   1345: invokevirtual m_20185_ : ()D
/*    */     //   1348: aload_1
/*    */     //   1349: invokevirtual m_20185_ : ()D
/*    */     //   1352: aload_1
/*    */     //   1353: invokevirtual m_20186_ : ()D
/*    */     //   1356: aload_1
/*    */     //   1357: invokevirtual m_20186_ : ()D
/*    */     //   1360: invokestatic random : ()D
/*    */     //   1363: dload #5
/*    */     //   1365: dmul
/*    */     //   1366: dadd
/*    */     //   1367: dconst_0
/*    */     //   1368: aload_1
/*    */     //   1369: invokevirtual m_20189_ : ()D
/*    */     //   1372: aload_1
/*    */     //   1373: invokevirtual m_20189_ : ()D
/*    */     //   1376: invokestatic random : ()D
/*    */     //   1379: ldc2_w 0.75
/*    */     //   1382: dcmpg
/*    */     //   1383: ifge -> 1392
/*    */     //   1386: ldc_w 'jujutsucraft:particle_flame_purple'
/*    */     //   1389: goto -> 1395
/*    */     //   1392: ldc_w 'jujutsucraft:particle_thunder_purple'
/*    */     //   1395: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
/*    */     //   1398: goto -> 1429
/*    */     //   1401: aload_1
/*    */     //   1402: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1405: ifeq -> 1429
/*    */     //   1408: aload_1
/*    */     //   1409: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1412: astore #9
/*    */     //   1414: aload #9
/*    */     //   1416: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.MYTHICAL_BEAST_AMBER_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1419: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1422: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1425: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1428: pop
/*    */     //   1429: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #26	-> 0
/*    */     //   #27	-> 4
/*    */     //   #28	-> 5
/*    */     //   #29	-> 7
/*    */     //   #30	-> 9
/*    */     //   #31	-> 14
/*    */     //   #32	-> 17
/*    */     //   #33	-> 20
/*    */     //   #34	-> 27
/*    */     //   #35	-> 81
/*    */     //   #36	-> 86
/*    */     //   #37	-> 91
/*    */     //   #38	-> 115
/*    */     //   #39	-> 141
/*    */     //   #40	-> 165
/*    */     //   #41	-> 187
/*    */     //   #42	-> 217
/*    */     //   #43	-> 237
/*    */     //   #44	-> 280
/*    */     //   #45	-> 293
/*    */     //   #46	-> 308
/*    */     //   #47	-> 332
/*    */     //   #48	-> 350
/*    */     //   #47	-> 394
/*    */     //   #50	-> 398
/*    */     //   #51	-> 402
/*    */     //   #52	-> 412
/*    */     //   #62	-> 432
/*    */     //   #63	-> 456
/*    */     //   #64	-> 476
/*    */     //   #65	-> 500
/*    */     //   #67	-> 520
/*    */     //   #68	-> 524
/*    */     //   #69	-> 563
/*    */     //   #71	-> 584
/*    */     //   #72	-> 593
/*    */     //   #73	-> 616
/*    */     //   #74	-> 624
/*    */     //   #75	-> 645
/*    */     //   #76	-> 665
/*    */     //   #77	-> 682
/*    */     //   #78	-> 696
/*    */     //   #79	-> 722
/*    */     //   #80	-> 748
/*    */     //   #81	-> 755
/*    */     //   #82	-> 768
/*    */     //   #83	-> 772
/*    */     //   #85	-> 801
/*    */     //   #74	-> 804
/*    */     //   #92	-> 810
/*    */     //   #93	-> 823
/*    */     //   #94	-> 858
/*    */     //   #95	-> 864
/*    */     //   #98	-> 871
/*    */     //   #99	-> 874
/*    */     //   #100	-> 889
/*    */     //   #101	-> 904
/*    */     //   #102	-> 915
/*    */     //   #103	-> 930
/*    */     //   #105	-> 940
/*    */     //   #108	-> 943
/*    */     //   #109	-> 979
/*    */     //   #110	-> 992
/*    */     //   #111	-> 1013
/*    */     //   #112	-> 1019
/*    */     //   #113	-> 1029
/*    */     //   #114	-> 1044
/*    */     //   #117	-> 1052
/*    */     //   #118	-> 1088
/*    */     //   #119	-> 1101
/*    */     //   #120	-> 1122
/*    */     //   #121	-> 1128
/*    */     //   #122	-> 1138
/*    */     //   #123	-> 1153
/*    */     //   #126	-> 1161
/*    */     //   #128	-> 1200
/*    */     //   #129	-> 1203
/*    */     //   #130	-> 1218
/*    */     //   #131	-> 1247
/*    */     //   #132	-> 1258
/*    */     //   #133	-> 1273
/*    */     //   #138	-> 1297
/*    */     //   #139	-> 1312
/*    */     //   #140	-> 1318
/*    */     //   #141	-> 1376
/*    */     //   #140	-> 1395
/*    */     //   #144	-> 1401
/*    */     //   #145	-> 1414
/*    */     //   #147	-> 1429
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   40	38	9	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   104	37	9	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   154	33	9	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   200	37	9	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   251	25	10	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   293	15	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   363	25	12	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   321	77	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   445	31	9	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   489	31	9	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   537	11	9	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   772	29	14	_stktoremove	Lnet/minecraft/world/item/ItemStack;
/*    */     //   768	33	13	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   665	139	12	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
/*    */     //   627	183	11	_idx	I
/*    */     //   593	217	10	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
/*    */     //   836	11	12	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   858	13	11	_setstack	Lnet/minecraft/world/item/ItemStack;
/*    */     //   823	48	10	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   889	26	11	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   930	10	12	_living	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   874	66	10	_entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   956	8	9	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1044	8	12	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   1013	39	11	_setstack	Lnet/minecraft/world/item/ItemStack;
/*    */     //   992	60	10	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1065	8	9	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1153	8	12	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   1122	39	11	_setstack	Lnet/minecraft/world/item/ItemStack;
/*    */     //   1101	60	10	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1174	11	9	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1218	40	11	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   1273	24	12	_living	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1203	94	10	_entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   1414	15	9	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   0	1430	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	1430	1	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   7	1423	2	Player	Z
/*    */     //   9	1421	3	kashimo	Z
/*    */     //   14	1416	4	item_a	Lnet/minecraft/world/item/ItemStack;
/*    */     //   17	1413	5	range	D
/*    */     //   20	1410	7	tick	D
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   593	217	10	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\MythicalBeastAmberEffectOnEffectActiveTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */