/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class TechniqueGaruda1Procedure {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload_1
/*    */     //   1: ifnonnull -> 5
/*    */     //   4: return
/*    */     //   5: dconst_0
/*    */     //   6: dstore_2
/*    */     //   7: dconst_0
/*    */     //   8: dstore #4
/*    */     //   10: dconst_0
/*    */     //   11: dstore #6
/*    */     //   13: dconst_0
/*    */     //   14: dstore #8
/*    */     //   16: dconst_0
/*    */     //   17: dstore #10
/*    */     //   19: dconst_0
/*    */     //   20: dstore #12
/*    */     //   22: dconst_0
/*    */     //   23: dstore #14
/*    */     //   25: iconst_0
/*    */     //   26: istore #16
/*    */     //   28: iconst_0
/*    */     //   29: istore #17
/*    */     //   31: iconst_0
/*    */     //   32: istore #18
/*    */     //   34: aconst_null
/*    */     //   35: astore #19
/*    */     //   37: aload_1
/*    */     //   38: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   41: ldc 'cnt1'
/*    */     //   43: aload_1
/*    */     //   44: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   47: ldc 'cnt1'
/*    */     //   49: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   52: dconst_1
/*    */     //   53: dadd
/*    */     //   54: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   57: aload_1
/*    */     //   58: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   61: ldc 'cnt1'
/*    */     //   63: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   66: dconst_1
/*    */     //   67: dcmpl
/*    */     //   68: ifne -> 94
/*    */     //   71: aload_1
/*    */     //   72: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   75: ldc 'cnt4'
/*    */     //   77: aload_0
/*    */     //   78: aload_1
/*    */     //   79: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   82: ifeq -> 89
/*    */     //   85: iconst_1
/*    */     //   86: goto -> 90
/*    */     //   89: iconst_0
/*    */     //   90: i2d
/*    */     //   91: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   94: aload_1
/*    */     //   95: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   98: ldc 'cnt4'
/*    */     //   100: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   103: dconst_1
/*    */     //   104: dcmpl
/*    */     //   105: ifne -> 192
/*    */     //   108: aload_1
/*    */     //   109: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   112: ldc 'friend_num'
/*    */     //   114: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   117: dconst_0
/*    */     //   118: dcmpl
/*    */     //   119: ifeq -> 179
/*    */     //   122: aload_0
/*    */     //   123: aload_1
/*    */     //   124: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   127: ldc 'GARUDA_UUID'
/*    */     //   129: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   132: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
/*    */     //   135: astore #19
/*    */     //   137: aload #19
/*    */     //   139: instanceof net/mcreator/jujutsucraft/entity/GarudaEntity
/*    */     //   142: ifeq -> 179
/*    */     //   145: aload_1
/*    */     //   146: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   149: ldc 'friend_num'
/*    */     //   151: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   154: aload #19
/*    */     //   156: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   159: ldc 'friend_num'
/*    */     //   161: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   164: dcmpl
/*    */     //   165: ifne -> 179
/*    */     //   168: aload #19
/*    */     //   170: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   173: ldc 'flag_attack'
/*    */     //   175: iconst_1
/*    */     //   176: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   179: aload_1
/*    */     //   180: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   183: ldc 'skill'
/*    */     //   185: dconst_0
/*    */     //   186: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   189: goto -> 1123
/*    */     //   192: aload_1
/*    */     //   193: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   196: ifeq -> 213
/*    */     //   199: aload_1
/*    */     //   200: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   203: astore #20
/*    */     //   205: aload #20
/*    */     //   207: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   210: goto -> 216
/*    */     //   213: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   216: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   219: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GARUDA_ITEM : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   222: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   225: if_acmpeq -> 264
/*    */     //   228: aload_1
/*    */     //   229: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   232: ifeq -> 249
/*    */     //   235: aload_1
/*    */     //   236: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   239: astore #21
/*    */     //   241: aload #21
/*    */     //   243: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   246: goto -> 252
/*    */     //   249: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   252: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   255: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GARUDA_ITEM_BALL : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   258: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   261: if_acmpne -> 327
/*    */     //   264: aload_1
/*    */     //   265: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   268: ifeq -> 324
/*    */     //   271: aload_1
/*    */     //   272: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   275: astore #24
/*    */     //   277: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   280: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   283: astore #25
/*    */     //   285: aload #25
/*    */     //   287: iconst_1
/*    */     //   288: invokevirtual m_41764_ : (I)V
/*    */     //   291: aload #24
/*    */     //   293: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
/*    */     //   296: aload #25
/*    */     //   298: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
/*    */     //   301: aload #24
/*    */     //   303: instanceof net/minecraft/world/entity/player/Player
/*    */     //   306: ifeq -> 324
/*    */     //   309: aload #24
/*    */     //   311: checkcast net/minecraft/world/entity/player/Player
/*    */     //   314: astore #26
/*    */     //   316: aload #26
/*    */     //   318: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   321: invokevirtual m_6596_ : ()V
/*    */     //   324: goto -> 522
/*    */     //   327: aload_1
/*    */     //   328: instanceof net/minecraft/world/entity/player/Player
/*    */     //   331: ifeq -> 426
/*    */     //   334: aload_1
/*    */     //   335: checkcast net/minecraft/world/entity/player/Player
/*    */     //   338: astore #22
/*    */     //   340: aload #22
/*    */     //   342: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   345: new net/minecraft/world/item/ItemStack
/*    */     //   348: dup
/*    */     //   349: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GARUDA_ITEM : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   352: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   355: checkcast net/minecraft/world/level/ItemLike
/*    */     //   358: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*    */     //   361: invokevirtual m_36063_ : (Lnet/minecraft/world/item/ItemStack;)Z
/*    */     //   364: ifeq -> 426
/*    */     //   367: aload_1
/*    */     //   368: instanceof net/minecraft/world/entity/player/Player
/*    */     //   371: ifeq -> 423
/*    */     //   374: aload_1
/*    */     //   375: checkcast net/minecraft/world/entity/player/Player
/*    */     //   378: astore #24
/*    */     //   380: new net/minecraft/world/item/ItemStack
/*    */     //   383: dup
/*    */     //   384: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GARUDA_ITEM : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   387: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   390: checkcast net/minecraft/world/level/ItemLike
/*    */     //   393: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*    */     //   396: astore #25
/*    */     //   398: aload #24
/*    */     //   400: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   403: aload #25
/*    */     //   405: <illegal opcode> test : (Lnet/minecraft/world/item/ItemStack;)Ljava/util/function/Predicate;
/*    */     //   410: iconst_1
/*    */     //   411: aload #24
/*    */     //   413: getfield f_36095_ : Lnet/minecraft/world/inventory/InventoryMenu;
/*    */     //   416: invokevirtual m_39730_ : ()Lnet/minecraft/world/inventory/CraftingContainer;
/*    */     //   419: invokevirtual m_36022_ : (Ljava/util/function/Predicate;ILnet/minecraft/world/Container;)I
/*    */     //   422: pop
/*    */     //   423: goto -> 522
/*    */     //   426: aload_1
/*    */     //   427: instanceof net/minecraft/world/entity/player/Player
/*    */     //   430: ifeq -> 522
/*    */     //   433: aload_1
/*    */     //   434: checkcast net/minecraft/world/entity/player/Player
/*    */     //   437: astore #23
/*    */     //   439: aload #23
/*    */     //   441: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   444: new net/minecraft/world/item/ItemStack
/*    */     //   447: dup
/*    */     //   448: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GARUDA_ITEM_BALL : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   451: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   454: checkcast net/minecraft/world/level/ItemLike
/*    */     //   457: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*    */     //   460: invokevirtual m_36063_ : (Lnet/minecraft/world/item/ItemStack;)Z
/*    */     //   463: ifeq -> 522
/*    */     //   466: aload_1
/*    */     //   467: instanceof net/minecraft/world/entity/player/Player
/*    */     //   470: ifeq -> 522
/*    */     //   473: aload_1
/*    */     //   474: checkcast net/minecraft/world/entity/player/Player
/*    */     //   477: astore #24
/*    */     //   479: new net/minecraft/world/item/ItemStack
/*    */     //   482: dup
/*    */     //   483: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GARUDA_ITEM_BALL : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   486: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   489: checkcast net/minecraft/world/level/ItemLike
/*    */     //   492: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*    */     //   495: astore #25
/*    */     //   497: aload #24
/*    */     //   499: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   502: aload #25
/*    */     //   504: <illegal opcode> test : (Lnet/minecraft/world/item/ItemStack;)Ljava/util/function/Predicate;
/*    */     //   509: iconst_1
/*    */     //   510: aload #24
/*    */     //   512: getfield f_36095_ : Lnet/minecraft/world/inventory/InventoryMenu;
/*    */     //   515: invokevirtual m_39730_ : ()Lnet/minecraft/world/inventory/CraftingContainer;
/*    */     //   518: invokevirtual m_36022_ : (Ljava/util/function/Predicate;ILnet/minecraft/world/Container;)I
/*    */     //   521: pop
/*    */     //   522: aload_1
/*    */     //   523: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   526: new net/minecraft/world/level/ClipContext
/*    */     //   529: dup
/*    */     //   530: aload_1
/*    */     //   531: fconst_1
/*    */     //   532: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   535: aload_1
/*    */     //   536: fconst_1
/*    */     //   537: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   540: aload_1
/*    */     //   541: fconst_1
/*    */     //   542: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   545: ldc2_w -1.0
/*    */     //   548: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*    */     //   551: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*    */     //   554: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*    */     //   557: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*    */     //   560: aload_1
/*    */     //   561: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   564: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*    */     //   567: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*    */     //   570: invokevirtual m_123341_ : ()I
/*    */     //   573: i2d
/*    */     //   574: dstore #4
/*    */     //   576: aload_1
/*    */     //   577: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   580: new net/minecraft/world/level/ClipContext
/*    */     //   583: dup
/*    */     //   584: aload_1
/*    */     //   585: fconst_1
/*    */     //   586: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   589: aload_1
/*    */     //   590: fconst_1
/*    */     //   591: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   594: aload_1
/*    */     //   595: fconst_1
/*    */     //   596: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   599: ldc2_w -1.0
/*    */     //   602: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*    */     //   605: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*    */     //   608: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*    */     //   611: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*    */     //   614: aload_1
/*    */     //   615: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   618: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*    */     //   621: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*    */     //   624: invokevirtual m_123342_ : ()I
/*    */     //   627: i2d
/*    */     //   628: dstore #6
/*    */     //   630: aload_1
/*    */     //   631: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   634: new net/minecraft/world/level/ClipContext
/*    */     //   637: dup
/*    */     //   638: aload_1
/*    */     //   639: fconst_1
/*    */     //   640: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   643: aload_1
/*    */     //   644: fconst_1
/*    */     //   645: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   648: aload_1
/*    */     //   649: fconst_1
/*    */     //   650: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   653: ldc2_w -1.0
/*    */     //   656: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*    */     //   659: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*    */     //   662: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*    */     //   665: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*    */     //   668: aload_1
/*    */     //   669: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   672: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*    */     //   675: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*    */     //   678: invokevirtual m_123343_ : ()I
/*    */     //   681: i2d
/*    */     //   682: dstore #8
/*    */     //   684: aload_1
/*    */     //   685: invokevirtual m_146908_ : ()F
/*    */     //   688: f2d
/*    */     //   689: dstore #10
/*    */     //   691: dconst_0
/*    */     //   692: dstore #12
/*    */     //   694: aload_1
/*    */     //   695: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   698: ldc 'friend_num'
/*    */     //   700: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   703: dconst_0
/*    */     //   704: dcmpl
/*    */     //   705: ifne -> 720
/*    */     //   708: aload_1
/*    */     //   709: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   712: ldc 'friend_num'
/*    */     //   714: invokestatic random : ()D
/*    */     //   717: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   720: aload_0
/*    */     //   721: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   724: ifeq -> 1113
/*    */     //   727: aload_0
/*    */     //   728: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   731: astore #20
/*    */     //   733: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.GARUDA : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   736: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   739: checkcast net/minecraft/world/entity/EntityType
/*    */     //   742: aload #20
/*    */     //   744: aconst_null
/*    */     //   745: aconst_null
/*    */     //   746: dload #4
/*    */     //   748: dload #6
/*    */     //   750: dload #8
/*    */     //   752: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*    */     //   755: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
/*    */     //   758: iconst_0
/*    */     //   759: iconst_0
/*    */     //   760: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
/*    */     //   763: astore #21
/*    */     //   765: aload #21
/*    */     //   767: ifnull -> 1113
/*    */     //   770: aload #21
/*    */     //   772: aload_0
/*    */     //   773: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
/*    */     //   778: invokeinterface m_188501_ : ()F
/*    */     //   783: ldc_w 360.0
/*    */     //   786: fmul
/*    */     //   787: invokevirtual m_146922_ : (F)V
/*    */     //   790: aload #21
/*    */     //   792: astore #22
/*    */     //   794: aload #22
/*    */     //   796: dload #10
/*    */     //   798: d2f
/*    */     //   799: invokevirtual m_146922_ : (F)V
/*    */     //   802: aload #22
/*    */     //   804: dload #12
/*    */     //   806: d2f
/*    */     //   807: invokevirtual m_146926_ : (F)V
/*    */     //   810: aload #22
/*    */     //   812: aload #22
/*    */     //   814: invokevirtual m_146908_ : ()F
/*    */     //   817: invokevirtual m_5618_ : (F)V
/*    */     //   820: aload #22
/*    */     //   822: aload #22
/*    */     //   824: invokevirtual m_146908_ : ()F
/*    */     //   827: invokevirtual m_5616_ : (F)V
/*    */     //   830: aload #22
/*    */     //   832: aload #22
/*    */     //   834: invokevirtual m_146908_ : ()F
/*    */     //   837: putfield f_19859_ : F
/*    */     //   840: aload #22
/*    */     //   842: aload #22
/*    */     //   844: invokevirtual m_146909_ : ()F
/*    */     //   847: putfield f_19860_ : F
/*    */     //   850: aload #22
/*    */     //   852: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   855: ifeq -> 885
/*    */     //   858: aload #22
/*    */     //   860: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   863: astore #23
/*    */     //   865: aload #23
/*    */     //   867: aload #23
/*    */     //   869: invokevirtual m_146908_ : ()F
/*    */     //   872: putfield f_20884_ : F
/*    */     //   875: aload #23
/*    */     //   877: aload #23
/*    */     //   879: invokevirtual m_146908_ : ()F
/*    */     //   882: putfield f_20886_ : F
/*    */     //   885: aload_1
/*    */     //   886: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   889: ldc 'GARUDA_UUID'
/*    */     //   891: aload #21
/*    */     //   893: invokevirtual m_20149_ : ()Ljava/lang/String;
/*    */     //   896: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*    */     //   899: aload #21
/*    */     //   901: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   904: ldc_w 'OWNER_UUID'
/*    */     //   907: aload_1
/*    */     //   908: invokevirtual m_20149_ : ()Ljava/lang/String;
/*    */     //   911: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*    */     //   914: aload #21
/*    */     //   916: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   919: ldc 'friend_num'
/*    */     //   921: aload_1
/*    */     //   922: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   925: ldc 'friend_num'
/*    */     //   927: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   930: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   933: aload #21
/*    */     //   935: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   938: ldc_w 'friend_num_worker'
/*    */     //   941: aload_1
/*    */     //   942: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   945: ldc 'friend_num'
/*    */     //   947: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   950: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   953: aload #21
/*    */     //   955: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   958: ldc_w 'Strength'
/*    */     //   961: aload_1
/*    */     //   962: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   965: ifeq -> 1000
/*    */     //   968: aload_1
/*    */     //   969: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   972: astore #22
/*    */     //   974: aload #22
/*    */     //   976: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   979: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   982: ifeq -> 1000
/*    */     //   985: aload #22
/*    */     //   987: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   990: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   993: invokevirtual m_19564_ : ()I
/*    */     //   996: i2d
/*    */     //   997: goto -> 1001
/*    */     //   1000: dconst_0
/*    */     //   1001: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1004: aload #21
/*    */     //   1006: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1009: ldc_w 'JujutsuSorcerer'
/*    */     //   1012: aload_1
/*    */     //   1013: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1016: ldc_w 'JujutsuSorcerer'
/*    */     //   1019: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   1022: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   1025: aload #21
/*    */     //   1027: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1030: ldc_w 'CurseUser'
/*    */     //   1033: aload_1
/*    */     //   1034: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1037: ldc_w 'CurseUser'
/*    */     //   1040: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   1043: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   1046: aload #21
/*    */     //   1048: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1051: ldc_w 'Player'
/*    */     //   1054: aload_1
/*    */     //   1055: instanceof net/minecraft/world/entity/player/Player
/*    */     //   1058: ifne -> 1074
/*    */     //   1061: aload_1
/*    */     //   1062: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1065: ldc_w 'Player'
/*    */     //   1068: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   1071: ifeq -> 1078
/*    */     //   1074: iconst_1
/*    */     //   1075: goto -> 1079
/*    */     //   1078: iconst_0
/*    */     //   1079: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   1082: aload #21
/*    */     //   1084: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1087: ldc_w 'Shikigami'
/*    */     //   1090: iconst_1
/*    */     //   1091: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   1094: aload #21
/*    */     //   1096: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1099: ldc 'skill'
/*    */     //   1101: dconst_1
/*    */     //   1102: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1105: aload #20
/*    */     //   1107: aload #21
/*    */     //   1109: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   1112: pop
/*    */     //   1113: aload_1
/*    */     //   1114: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1117: ldc 'skill'
/*    */     //   1119: dconst_0
/*    */     //   1120: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1123: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #21	-> 0
/*    */     //   #22	-> 4
/*    */     //   #23	-> 5
/*    */     //   #24	-> 7
/*    */     //   #25	-> 10
/*    */     //   #26	-> 13
/*    */     //   #27	-> 16
/*    */     //   #28	-> 19
/*    */     //   #29	-> 22
/*    */     //   #30	-> 25
/*    */     //   #31	-> 28
/*    */     //   #32	-> 31
/*    */     //   #33	-> 34
/*    */     //   #34	-> 37
/*    */     //   #35	-> 57
/*    */     //   #36	-> 71
/*    */     //   #38	-> 94
/*    */     //   #39	-> 108
/*    */     //   #40	-> 122
/*    */     //   #41	-> 137
/*    */     //   #42	-> 145
/*    */     //   #43	-> 168
/*    */     //   #47	-> 179
/*    */     //   #49	-> 192
/*    */     //   #50	-> 228
/*    */     //   #51	-> 264
/*    */     //   #52	-> 277
/*    */     //   #53	-> 285
/*    */     //   #54	-> 291
/*    */     //   #55	-> 301
/*    */     //   #56	-> 316
/*    */     //   #57	-> 324
/*    */     //   #58	-> 327
/*    */     //   #59	-> 367
/*    */     //   #60	-> 380
/*    */     //   #61	-> 398
/*    */     //   #62	-> 423
/*    */     //   #63	-> 426
/*    */     //   #64	-> 466
/*    */     //   #65	-> 479
/*    */     //   #66	-> 497
/*    */     //   #69	-> 522
/*    */     //   #70	-> 576
/*    */     //   #71	-> 630
/*    */     //   #72	-> 684
/*    */     //   #73	-> 691
/*    */     //   #74	-> 694
/*    */     //   #75	-> 708
/*    */     //   #77	-> 720
/*    */     //   #78	-> 733
/*    */     //   #79	-> 765
/*    */     //   #80	-> 770
/*    */     //   #82	-> 790
/*    */     //   #83	-> 794
/*    */     //   #84	-> 802
/*    */     //   #85	-> 810
/*    */     //   #86	-> 820
/*    */     //   #87	-> 830
/*    */     //   #88	-> 840
/*    */     //   #89	-> 850
/*    */     //   #90	-> 865
/*    */     //   #91	-> 875
/*    */     //   #94	-> 885
/*    */     //   #95	-> 899
/*    */     //   #96	-> 914
/*    */     //   #97	-> 933
/*    */     //   #98	-> 953
/*    */     //   #99	-> 1004
/*    */     //   #100	-> 1025
/*    */     //   #101	-> 1046
/*    */     //   #102	-> 1082
/*    */     //   #103	-> 1094
/*    */     //   #104	-> 1105
/*    */     //   #107	-> 1113
/*    */     //   #109	-> 1123
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   205	8	20	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   241	8	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   316	8	26	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   285	39	25	_setstack	Lnet/minecraft/world/item/ItemStack;
/*    */     //   277	47	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   398	25	25	_stktoremove	Lnet/minecraft/world/item/ItemStack;
/*    */     //   380	43	24	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   340	86	22	_playerHasItem	Lnet/minecraft/world/entity/player/Player;
/*    */     //   497	25	25	_stktoremove	Lnet/minecraft/world/item/ItemStack;
/*    */     //   479	43	24	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   439	83	23	_playerHasItem	Lnet/minecraft/world/entity/player/Player;
/*    */     //   865	20	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   794	91	22	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   974	26	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   765	348	21	entityinstance	Lnet/minecraft/world/entity/Entity;
/*    */     //   733	380	20	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
/*    */     //   0	1124	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	1124	1	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   7	1117	2	dis	D
/*    */     //   10	1114	4	x_pos	D
/*    */     //   13	1111	6	y_pos	D
/*    */     //   16	1108	8	z_pos	D
/*    */     //   19	1105	10	yaw	D
/*    */     //   22	1102	12	picth	D
/*    */     //   25	1099	14	HP	D
/*    */     //   28	1096	16	logic_a	Z
/*    */     //   31	1093	17	noControl	Z
/*    */     //   34	1090	18	summon	Z
/*    */     //   37	1087	19	entity_rika	Lnet/minecraft/world/entity/Entity;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueGaruda1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */