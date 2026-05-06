package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class HarisenEntitySwingsItemProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: aconst_null
    //   13: astore #10
    //   15: dconst_0
    //   16: dstore #11
    //   18: dconst_0
    //   19: dstore #13
    //   21: dconst_0
    //   22: dstore #15
    //   24: dconst_0
    //   25: dstore #17
    //   27: dconst_0
    //   28: dstore #19
    //   30: dconst_0
    //   31: dstore #21
    //   33: aload #7
    //   35: instanceof net/minecraft/world/entity/LivingEntity
    //   38: ifeq -> 828
    //   41: aload #7
    //   43: checkcast net/minecraft/world/entity/LivingEntity
    //   46: astore #23
    //   48: aload #23
    //   50: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   53: invokevirtual get : ()Ljava/lang/Object;
    //   56: checkcast net/minecraft/world/effect/MobEffect
    //   59: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   62: ifeq -> 828
    //   65: aload #7
    //   67: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   70: ldc 'friend_num'
    //   72: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   75: dconst_0
    //   76: dcmpl
    //   77: ifne -> 93
    //   80: aload #7
    //   82: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   85: ldc 'friend_num'
    //   87: invokestatic random : ()D
    //   90: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   93: aload #7
    //   95: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   98: ldc 'NameRanged'
    //   100: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   103: dconst_0
    //   104: dcmpl
    //   105: ifne -> 121
    //   108: aload #7
    //   110: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   113: ldc 'NameRanged'
    //   115: invokestatic random : ()D
    //   118: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   121: iconst_0
    //   122: istore #8
    //   124: new net/minecraft/world/phys/Vec3
    //   127: dup
    //   128: aload #7
    //   130: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   133: new net/minecraft/world/level/ClipContext
    //   136: dup
    //   137: aload #7
    //   139: fconst_1
    //   140: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   143: aload #7
    //   145: fconst_1
    //   146: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   149: aload #7
    //   151: fconst_1
    //   152: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   155: ldc2_w 3.0
    //   158: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   161: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   164: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   167: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   170: aload #7
    //   172: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   175: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   178: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   181: invokevirtual m_123341_ : ()I
    //   184: i2d
    //   185: aload #7
    //   187: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   190: new net/minecraft/world/level/ClipContext
    //   193: dup
    //   194: aload #7
    //   196: fconst_1
    //   197: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   200: aload #7
    //   202: fconst_1
    //   203: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   206: aload #7
    //   208: fconst_1
    //   209: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   212: ldc2_w 3.0
    //   215: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   218: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   221: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   224: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   227: aload #7
    //   229: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   232: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   235: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   238: invokevirtual m_123342_ : ()I
    //   241: i2d
    //   242: aload #7
    //   244: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   247: new net/minecraft/world/level/ClipContext
    //   250: dup
    //   251: aload #7
    //   253: fconst_1
    //   254: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   257: aload #7
    //   259: fconst_1
    //   260: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   263: aload #7
    //   265: fconst_1
    //   266: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   269: ldc2_w 3.0
    //   272: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   275: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   278: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   281: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   284: aload #7
    //   286: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   289: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   292: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   295: invokevirtual m_123343_ : ()I
    //   298: i2d
    //   299: invokespecial <init> : (DDD)V
    //   302: astore #24
    //   304: aload_0
    //   305: ldc net/minecraft/world/entity/Entity
    //   307: new net/minecraft/world/phys/AABB
    //   310: dup
    //   311: aload #24
    //   313: aload #24
    //   315: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   318: ldc 8.0
    //   320: aload #7
    //   322: invokevirtual m_20205_ : ()F
    //   325: fadd
    //   326: f2d
    //   327: ldc2_w 2.0
    //   330: ddiv
    //   331: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   334: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   339: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   344: astore #25
    //   346: aload #25
    //   348: invokeinterface iterator : ()Ljava/util/Iterator;
    //   353: astore #26
    //   355: aload #26
    //   357: invokeinterface hasNext : ()Z
    //   362: ifeq -> 720
    //   365: aload #26
    //   367: invokeinterface next : ()Ljava/lang/Object;
    //   372: checkcast net/minecraft/world/entity/Entity
    //   375: astore #27
    //   377: aload #7
    //   379: aload #27
    //   381: if_acmpeq -> 717
    //   384: aload_0
    //   385: aload #7
    //   387: aload #27
    //   389: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   392: ifeq -> 421
    //   395: aload #27
    //   397: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   400: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   403: new net/minecraft/resources/ResourceLocation
    //   406: dup
    //   407: ldc 'forge:ranged_ammo'
    //   409: invokespecial <init> : (Ljava/lang/String;)V
    //   412: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   415: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   418: ifne -> 453
    //   421: aload #27
    //   423: instanceof net/minecraft/world/entity/projectile/Projectile
    //   426: ifeq -> 447
    //   429: aload #27
    //   431: checkcast net/minecraft/world/entity/projectile/Projectile
    //   434: astore #28
    //   436: aload #28
    //   438: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   441: invokevirtual m_82553_ : ()D
    //   444: goto -> 448
    //   447: dconst_0
    //   448: dconst_0
    //   449: dcmpl
    //   450: ifle -> 717
    //   453: aload #27
    //   455: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   458: ldc 'OWNER_UUID'
    //   460: ldc ''
    //   462: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   465: aload #27
    //   467: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   470: ldc 'friend_num'
    //   472: aload #7
    //   474: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   477: ldc 'friend_num'
    //   479: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   482: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   485: aload #27
    //   487: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   490: ldc 'NameRanged_ranged'
    //   492: aload #7
    //   494: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   497: ldc 'NameRanged'
    //   499: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   502: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   505: aload #27
    //   507: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   510: ldc 'x_power'
    //   512: aload #7
    //   514: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   517: getfield f_82479_ : D
    //   520: ldc2_w 3.0
    //   523: dmul
    //   524: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   527: aload #27
    //   529: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   532: ldc 'y_power'
    //   534: aload #7
    //   536: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   539: getfield f_82480_ : D
    //   542: ldc2_w 3.0
    //   545: dmul
    //   546: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   549: aload #27
    //   551: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   554: ldc_w 'z_power'
    //   557: aload #7
    //   559: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   562: getfield f_82481_ : D
    //   565: ldc2_w 3.0
    //   568: dmul
    //   569: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   572: aload #27
    //   574: new net/minecraft/world/phys/Vec3
    //   577: dup
    //   578: aload #27
    //   580: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   583: ldc 'x_power'
    //   585: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   588: aload #27
    //   590: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   593: ldc 'y_power'
    //   595: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   598: aload #27
    //   600: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   603: ldc_w 'z_power'
    //   606: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   609: invokespecial <init> : (DDD)V
    //   612: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   615: aload #27
    //   617: astore #29
    //   619: aload #29
    //   621: aload #7
    //   623: invokevirtual m_146908_ : ()F
    //   626: invokevirtual m_146922_ : (F)V
    //   629: aload #29
    //   631: aload #7
    //   633: invokevirtual m_146909_ : ()F
    //   636: invokevirtual m_146926_ : (F)V
    //   639: aload #29
    //   641: aload #29
    //   643: invokevirtual m_146908_ : ()F
    //   646: invokevirtual m_5618_ : (F)V
    //   649: aload #29
    //   651: aload #29
    //   653: invokevirtual m_146908_ : ()F
    //   656: invokevirtual m_5616_ : (F)V
    //   659: aload #29
    //   661: aload #29
    //   663: invokevirtual m_146908_ : ()F
    //   666: putfield f_19859_ : F
    //   669: aload #29
    //   671: aload #29
    //   673: invokevirtual m_146909_ : ()F
    //   676: putfield f_19860_ : F
    //   679: aload #29
    //   681: instanceof net/minecraft/world/entity/LivingEntity
    //   684: ifeq -> 714
    //   687: aload #29
    //   689: checkcast net/minecraft/world/entity/LivingEntity
    //   692: astore #30
    //   694: aload #30
    //   696: aload #30
    //   698: invokevirtual m_146908_ : ()F
    //   701: putfield f_20884_ : F
    //   704: aload #30
    //   706: aload #30
    //   708: invokevirtual m_146908_ : ()F
    //   711: putfield f_20886_ : F
    //   714: iconst_1
    //   715: istore #8
    //   717: goto -> 355
    //   720: iload #9
    //   722: ifeq -> 828
    //   725: aload_0
    //   726: instanceof net/minecraft/world/level/Level
    //   729: ifeq -> 828
    //   732: aload_0
    //   733: checkcast net/minecraft/world/level/Level
    //   736: astore #24
    //   738: aload #24
    //   740: invokevirtual m_5776_ : ()Z
    //   743: ifne -> 790
    //   746: aload #24
    //   748: aconst_null
    //   749: dload_1
    //   750: dload_3
    //   751: dload #5
    //   753: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   756: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   759: new net/minecraft/resources/ResourceLocation
    //   762: dup
    //   763: ldc_w 'jujutsucraft:guard_just'
    //   766: invokespecial <init> : (Ljava/lang/String;)V
    //   769: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   774: checkcast net/minecraft/sounds/SoundEvent
    //   777: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   780: ldc_w 0.5
    //   783: fconst_1
    //   784: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   787: goto -> 828
    //   790: aload #24
    //   792: dload_1
    //   793: dload_3
    //   794: dload #5
    //   796: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   799: new net/minecraft/resources/ResourceLocation
    //   802: dup
    //   803: ldc_w 'jujutsucraft:guard_just'
    //   806: invokespecial <init> : (Ljava/lang/String;)V
    //   809: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   814: checkcast net/minecraft/sounds/SoundEvent
    //   817: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   820: ldc_w 0.5
    //   823: fconst_1
    //   824: iconst_0
    //   825: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   828: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #25	-> 0
    //   #26	-> 5
    //   #27	-> 6
    //   #28	-> 9
    //   #29	-> 12
    //   #30	-> 15
    //   #31	-> 18
    //   #32	-> 21
    //   #33	-> 24
    //   #34	-> 27
    //   #35	-> 30
    //   #36	-> 33
    //   #37	-> 65
    //   #38	-> 80
    //   #40	-> 93
    //   #41	-> 108
    //   #43	-> 121
    //   #45	-> 124
    //   #46	-> 130
    //   #47	-> 187
    //   #48	-> 244
    //   #49	-> 304
    //   #50	-> 346
    //   #51	-> 377
    //   #52	-> 384
    //   #53	-> 421
    //   #54	-> 453
    //   #55	-> 465
    //   #56	-> 485
    //   #57	-> 505
    //   #58	-> 527
    //   #59	-> 549
    //   #60	-> 572
    //   #62	-> 615
    //   #63	-> 619
    //   #64	-> 629
    //   #65	-> 639
    //   #66	-> 649
    //   #67	-> 659
    //   #68	-> 669
    //   #69	-> 679
    //   #70	-> 694
    //   #71	-> 704
    //   #74	-> 714
    //   #77	-> 717
    //   #79	-> 720
    //   #80	-> 725
    //   #81	-> 738
    //   #82	-> 746
    //   #84	-> 790
    //   #89	-> 828
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   436	11	28	_projEnt	Lnet/minecraft/world/entity/projectile/Projectile;
    //   694	20	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   619	95	29	_ent	Lnet/minecraft/world/entity/Entity;
    //   377	340	27	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   304	416	24	_center	Lnet/minecraft/world/phys/Vec3;
    //   346	374	25	_entfound	Ljava/util/List;
    //   738	90	24	_level	Lnet/minecraft/world/level/Level;
    //   48	780	23	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   0	829	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	829	1	x	D
    //   0	829	3	y	D
    //   0	829	5	z	D
    //   0	829	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	820	8	logic_a	Z
    //   12	817	9	logic_b	Z
    //   15	814	10	entity_a	Lnet/minecraft/world/entity/Entity;
    //   18	811	11	x_power	D
    //   21	808	13	y_power	D
    //   24	805	15	z_power	D
    //   27	802	17	dis	D
    //   30	799	19	velocity	D
    //   33	796	21	damage	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   346	374	25	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\HarisenEntitySwingsItemProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */