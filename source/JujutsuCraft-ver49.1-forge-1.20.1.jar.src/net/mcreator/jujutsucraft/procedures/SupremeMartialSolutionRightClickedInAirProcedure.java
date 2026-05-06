package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SupremeMartialSolutionRightClickedInAirProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   10: astore_3
    //   11: dconst_0
    //   12: dstore #4
    //   14: dconst_0
    //   15: dstore #6
    //   17: dconst_0
    //   18: dstore #8
    //   20: dconst_0
    //   21: dstore #10
    //   23: aload_1
    //   24: instanceof net/minecraft/world/entity/LivingEntity
    //   27: ifeq -> 44
    //   30: aload_1
    //   31: checkcast net/minecraft/world/entity/LivingEntity
    //   34: astore #12
    //   36: aload #12
    //   38: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   41: goto -> 47
    //   44: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   47: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   50: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SUPREME_MARTIAL_SOLUTION : Lnet/minecraftforge/registries/RegistryObject;
    //   53: invokevirtual get : ()Ljava/lang/Object;
    //   56: if_acmpne -> 112
    //   59: aload_1
    //   60: instanceof net/minecraft/world/entity/LivingEntity
    //   63: ifeq -> 80
    //   66: aload_1
    //   67: checkcast net/minecraft/world/entity/LivingEntity
    //   70: astore #14
    //   72: aload #14
    //   74: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   77: goto -> 83
    //   80: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   83: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   86: astore_3
    //   87: aload_1
    //   88: instanceof net/minecraft/world/entity/LivingEntity
    //   91: ifeq -> 109
    //   94: aload_1
    //   95: checkcast net/minecraft/world/entity/LivingEntity
    //   98: astore #14
    //   100: aload #14
    //   102: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   105: iconst_1
    //   106: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   109: goto -> 198
    //   112: aload_1
    //   113: instanceof net/minecraft/world/entity/LivingEntity
    //   116: ifeq -> 133
    //   119: aload_1
    //   120: checkcast net/minecraft/world/entity/LivingEntity
    //   123: astore #13
    //   125: aload #13
    //   127: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   130: goto -> 136
    //   133: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   136: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   139: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SUPREME_MARTIAL_SOLUTION : Lnet/minecraftforge/registries/RegistryObject;
    //   142: invokevirtual get : ()Ljava/lang/Object;
    //   145: if_acmpne -> 198
    //   148: aload_1
    //   149: instanceof net/minecraft/world/entity/LivingEntity
    //   152: ifeq -> 169
    //   155: aload_1
    //   156: checkcast net/minecraft/world/entity/LivingEntity
    //   159: astore #14
    //   161: aload #14
    //   163: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   166: goto -> 172
    //   169: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   172: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   175: astore_3
    //   176: aload_1
    //   177: instanceof net/minecraft/world/entity/LivingEntity
    //   180: ifeq -> 198
    //   183: aload_1
    //   184: checkcast net/minecraft/world/entity/LivingEntity
    //   187: astore #14
    //   189: aload #14
    //   191: getstatic net/minecraft/world/InteractionHand.OFF_HAND : Lnet/minecraft/world/InteractionHand;
    //   194: iconst_1
    //   195: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   198: aload_3
    //   199: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   202: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SUPREME_MARTIAL_SOLUTION : Lnet/minecraftforge/registries/RegistryObject;
    //   205: invokevirtual get : ()Ljava/lang/Object;
    //   208: if_acmpne -> 858
    //   211: aload_1
    //   212: instanceof net/minecraft/world/entity/player/Player
    //   215: ifeq -> 265
    //   218: aload_1
    //   219: checkcast net/minecraft/world/entity/player/Player
    //   222: astore #12
    //   224: aload #12
    //   226: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   229: getfield f_35937_ : Z
    //   232: ifeq -> 265
    //   235: aload_1
    //   236: instanceof net/minecraft/world/entity/player/Player
    //   239: ifeq -> 262
    //   242: aload_1
    //   243: checkcast net/minecraft/world/entity/player/Player
    //   246: astore #13
    //   248: aload #13
    //   250: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   253: aload_3
    //   254: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   257: bipush #20
    //   259: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   262: goto -> 293
    //   265: aload_1
    //   266: instanceof net/minecraft/world/entity/player/Player
    //   269: ifeq -> 293
    //   272: aload_1
    //   273: checkcast net/minecraft/world/entity/player/Player
    //   276: astore #13
    //   278: aload #13
    //   280: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   283: aload_3
    //   284: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   287: sipush #200
    //   290: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   293: dconst_0
    //   294: dstore #10
    //   296: iconst_0
    //   297: istore #12
    //   299: iload #12
    //   301: bipush #32
    //   303: if_icmpge -> 774
    //   306: aload_1
    //   307: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   310: new net/minecraft/world/level/ClipContext
    //   313: dup
    //   314: aload_1
    //   315: fconst_1
    //   316: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   319: aload_1
    //   320: fconst_1
    //   321: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   324: aload_1
    //   325: fconst_1
    //   326: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   329: dload #10
    //   331: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   334: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   337: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   340: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   343: aload_1
    //   344: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   347: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   350: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   353: invokevirtual m_123341_ : ()I
    //   356: i2d
    //   357: dstore #8
    //   359: aload_1
    //   360: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   363: new net/minecraft/world/level/ClipContext
    //   366: dup
    //   367: aload_1
    //   368: fconst_1
    //   369: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   372: aload_1
    //   373: fconst_1
    //   374: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   377: aload_1
    //   378: fconst_1
    //   379: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   382: dload #10
    //   384: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   387: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   390: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   393: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   396: aload_1
    //   397: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   400: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   403: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   406: invokevirtual m_123342_ : ()I
    //   409: i2d
    //   410: dstore #4
    //   412: aload_1
    //   413: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   416: new net/minecraft/world/level/ClipContext
    //   419: dup
    //   420: aload_1
    //   421: fconst_1
    //   422: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   425: aload_1
    //   426: fconst_1
    //   427: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   430: aload_1
    //   431: fconst_1
    //   432: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   435: dload #10
    //   437: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   440: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   443: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   446: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   449: aload_1
    //   450: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   453: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   456: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   459: invokevirtual m_123343_ : ()I
    //   462: i2d
    //   463: dstore #6
    //   465: iconst_0
    //   466: istore_2
    //   467: new net/minecraft/world/phys/Vec3
    //   470: dup
    //   471: dload #8
    //   473: dload #4
    //   475: dload #6
    //   477: invokespecial <init> : (DDD)V
    //   480: astore #13
    //   482: aload_0
    //   483: ldc net/minecraft/world/entity/Entity
    //   485: new net/minecraft/world/phys/AABB
    //   488: dup
    //   489: aload #13
    //   491: aload #13
    //   493: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   496: ldc2_w 4.0
    //   499: dload #10
    //   501: dadd
    //   502: ldc2_w 16.0
    //   505: invokestatic min : (DD)D
    //   508: ldc2_w 2.0
    //   511: ddiv
    //   512: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   515: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   520: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   525: astore #14
    //   527: aload #14
    //   529: invokeinterface iterator : ()Ljava/util/Iterator;
    //   534: astore #15
    //   536: aload #15
    //   538: invokeinterface hasNext : ()Z
    //   543: ifeq -> 753
    //   546: aload #15
    //   548: invokeinterface next : ()Ljava/lang/Object;
    //   553: checkcast net/minecraft/world/entity/Entity
    //   556: astore #16
    //   558: aload_1
    //   559: aload #16
    //   561: if_acmpeq -> 750
    //   564: aload_0
    //   565: aload_1
    //   566: aload #16
    //   568: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   571: ifeq -> 750
    //   574: iconst_1
    //   575: istore_2
    //   576: aload #16
    //   578: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   581: new net/minecraft/world/level/ClipContext
    //   584: dup
    //   585: aload #16
    //   587: fconst_1
    //   588: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   591: aload #16
    //   593: fconst_1
    //   594: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   597: aload #16
    //   599: fconst_1
    //   600: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   603: dconst_0
    //   604: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   607: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   610: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   613: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   616: aload #16
    //   618: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   621: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   624: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   627: invokevirtual m_123341_ : ()I
    //   630: i2d
    //   631: dstore #8
    //   633: aload #16
    //   635: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   638: new net/minecraft/world/level/ClipContext
    //   641: dup
    //   642: aload #16
    //   644: fconst_1
    //   645: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   648: aload #16
    //   650: fconst_1
    //   651: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   654: aload #16
    //   656: fconst_1
    //   657: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   660: dconst_0
    //   661: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   664: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   667: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   670: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   673: aload #16
    //   675: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   678: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   681: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   684: invokevirtual m_123342_ : ()I
    //   687: i2d
    //   688: dstore #4
    //   690: aload #16
    //   692: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   695: new net/minecraft/world/level/ClipContext
    //   698: dup
    //   699: aload #16
    //   701: fconst_1
    //   702: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   705: aload #16
    //   707: fconst_1
    //   708: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   711: aload #16
    //   713: fconst_1
    //   714: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   717: dconst_0
    //   718: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   721: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   724: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   727: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   730: aload #16
    //   732: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   735: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   738: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   741: invokevirtual m_123343_ : ()I
    //   744: i2d
    //   745: dstore #6
    //   747: goto -> 753
    //   750: goto -> 536
    //   753: iload_2
    //   754: ifeq -> 760
    //   757: goto -> 774
    //   760: dload #10
    //   762: ldc2_w 2.0
    //   765: dadd
    //   766: dstore #10
    //   768: iinc #12, 1
    //   771: goto -> 299
    //   774: aload_0
    //   775: instanceof net/minecraft/server/level/ServerLevel
    //   778: ifeq -> 858
    //   781: aload_0
    //   782: checkcast net/minecraft/server/level/ServerLevel
    //   785: astore #12
    //   787: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.THUNDER_IMPACT : Lnet/minecraftforge/registries/RegistryObject;
    //   790: invokevirtual get : ()Ljava/lang/Object;
    //   793: checkcast net/minecraft/world/entity/EntityType
    //   796: aload #12
    //   798: aconst_null
    //   799: aconst_null
    //   800: dload #8
    //   802: dload #4
    //   804: dload #6
    //   806: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   809: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   812: iconst_0
    //   813: iconst_0
    //   814: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   817: astore #13
    //   819: aload #13
    //   821: ifnull -> 858
    //   824: aload #13
    //   826: aload_0
    //   827: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   832: invokeinterface m_188501_ : ()F
    //   837: ldc_w 360.0
    //   840: fmul
    //   841: invokevirtual m_146922_ : (F)V
    //   844: aload_1
    //   845: aload #13
    //   847: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   850: aload #12
    //   852: aload #13
    //   854: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   857: pop
    //   858: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #23	-> 0
    //   #24	-> 4
    //   #25	-> 5
    //   #26	-> 7
    //   #27	-> 11
    //   #28	-> 14
    //   #29	-> 17
    //   #30	-> 20
    //   #31	-> 23
    //   #32	-> 59
    //   #33	-> 87
    //   #34	-> 100
    //   #35	-> 112
    //   #36	-> 148
    //   #37	-> 176
    //   #38	-> 189
    //   #40	-> 198
    //   #41	-> 211
    //   #42	-> 235
    //   #43	-> 248
    //   #45	-> 265
    //   #46	-> 278
    //   #48	-> 293
    //   #49	-> 296
    //   #50	-> 306
    //   #51	-> 359
    //   #52	-> 412
    //   #53	-> 465
    //   #55	-> 467
    //   #56	-> 482
    //   #57	-> 527
    //   #58	-> 558
    //   #59	-> 564
    //   #60	-> 574
    //   #61	-> 576
    //   #62	-> 588
    //   #63	-> 624
    //   #64	-> 633
    //   #65	-> 645
    //   #66	-> 681
    //   #67	-> 690
    //   #68	-> 702
    //   #69	-> 738
    //   #70	-> 747
    //   #73	-> 750
    //   #75	-> 753
    //   #76	-> 757
    //   #78	-> 760
    //   #49	-> 768
    //   #80	-> 774
    //   #81	-> 787
    //   #82	-> 819
    //   #83	-> 824
    //   #84	-> 844
    //   #85	-> 850
    //   #89	-> 858
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   36	8	12	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   72	8	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   100	9	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   125	8	13	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   161	8	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   189	9	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   248	14	13	_player	Lnet/minecraft/world/entity/player/Player;
    //   224	41	12	_plr	Lnet/minecraft/world/entity/player/Player;
    //   278	15	13	_player	Lnet/minecraft/world/entity/player/Player;
    //   558	192	16	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   482	271	13	_center	Lnet/minecraft/world/phys/Vec3;
    //   527	226	14	_entfound	Ljava/util/List;
    //   299	475	12	index0	I
    //   819	39	13	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   787	71	12	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	859	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	859	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	852	2	logic_a	Z
    //   11	848	3	item_a	Lnet/minecraft/world/item/ItemStack;
    //   14	845	4	y_pos	D
    //   17	842	6	z_pos	D
    //   20	839	8	x_pos	D
    //   23	836	10	dis	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   527	226	14	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SupremeMartialSolutionRightClickedInAirProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */