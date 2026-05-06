package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIDomainExpansionEntityProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: getstatic net/minecraft/world/level/block/Blocks.f_50016_ : Lnet/minecraft/world/level/block/Block;
    //   9: invokevirtual m_49966_ : ()Lnet/minecraft/world/level/block/state/BlockState;
    //   12: astore #8
    //   14: dconst_0
    //   15: dstore #9
    //   17: dconst_0
    //   18: dstore #11
    //   20: dconst_0
    //   21: dstore #13
    //   23: dconst_0
    //   24: dstore #15
    //   26: dconst_0
    //   27: dstore #17
    //   29: dconst_0
    //   30: dstore #19
    //   32: dconst_0
    //   33: dstore #21
    //   35: dconst_0
    //   36: dstore #23
    //   38: dconst_0
    //   39: dstore #25
    //   41: dconst_0
    //   42: dstore #27
    //   44: dconst_0
    //   45: dstore #29
    //   47: aload_0
    //   48: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   51: getfield DomainExpansionRadius : D
    //   54: dconst_1
    //   55: dadd
    //   56: invokestatic round : (D)J
    //   59: l2d
    //   60: dstore #13
    //   62: aload #7
    //   64: new net/minecraft/world/phys/Vec3
    //   67: dup
    //   68: dconst_0
    //   69: dconst_0
    //   70: dconst_0
    //   71: invokespecial <init> : (DDD)V
    //   74: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   77: aload #7
    //   79: astore #31
    //   81: aload #31
    //   83: aload #7
    //   85: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   88: ldc 'x_pos'
    //   90: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   93: aload #7
    //   95: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   98: ldc 'y_pos'
    //   100: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   103: aload #7
    //   105: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   108: ldc 'z_pos'
    //   110: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   113: invokevirtual m_6021_ : (DDD)V
    //   116: aload #31
    //   118: instanceof net/minecraft/server/level/ServerPlayer
    //   121: ifeq -> 179
    //   124: aload #31
    //   126: checkcast net/minecraft/server/level/ServerPlayer
    //   129: astore #32
    //   131: aload #32
    //   133: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   136: aload #7
    //   138: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   141: ldc 'x_pos'
    //   143: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   146: aload #7
    //   148: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   151: ldc 'y_pos'
    //   153: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   156: aload #7
    //   158: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   161: ldc 'z_pos'
    //   163: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   166: aload #31
    //   168: invokevirtual m_146908_ : ()F
    //   171: aload #31
    //   173: invokevirtual m_146909_ : ()F
    //   176: invokevirtual m_9774_ : (DDDFF)V
    //   179: aload #7
    //   181: instanceof net/minecraft/world/entity/LivingEntity
    //   184: ifeq -> 226
    //   187: aload #7
    //   189: checkcast net/minecraft/world/entity/LivingEntity
    //   192: astore #31
    //   194: aload #31
    //   196: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   199: invokevirtual m_5776_ : ()Z
    //   202: ifne -> 226
    //   205: aload #31
    //   207: new net/minecraft/world/effect/MobEffectInstance
    //   210: dup
    //   211: getstatic net/minecraft/world/effect/MobEffects.f_19619_ : Lnet/minecraft/world/effect/MobEffect;
    //   214: bipush #60
    //   216: iconst_0
    //   217: iconst_0
    //   218: iconst_0
    //   219: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   222: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   225: pop
    //   226: aload #7
    //   228: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   231: ldc 'Break'
    //   233: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   236: ifne -> 388
    //   239: aload #7
    //   241: instanceof net/minecraft/world/entity/LivingEntity
    //   244: ifeq -> 271
    //   247: aload #7
    //   249: checkcast net/minecraft/world/entity/LivingEntity
    //   252: astore #31
    //   254: aload #31
    //   256: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   259: invokevirtual get : ()Ljava/lang/Object;
    //   262: checkcast net/minecraft/world/effect/MobEffect
    //   265: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   268: ifne -> 334
    //   271: aload #7
    //   273: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   276: ldc 'cnt_life2'
    //   278: aload #7
    //   280: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   283: ldc 'cnt_life2'
    //   285: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   288: dconst_1
    //   289: dadd
    //   290: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   293: aload #7
    //   295: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   298: ldc 'cnt_life2'
    //   300: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   303: ldc2_w 60.0
    //   306: dload #13
    //   308: ldc2_w 2.0
    //   311: dmul
    //   312: ldc2_w 5.0
    //   315: dadd
    //   316: invokestatic max : (DD)D
    //   319: dcmpl
    //   320: ifle -> 334
    //   323: aload #7
    //   325: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   328: ldc 'Break'
    //   330: iconst_1
    //   331: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   334: aload #7
    //   336: instanceof net/minecraft/world/entity/LivingEntity
    //   339: ifeq -> 388
    //   342: aload #7
    //   344: checkcast net/minecraft/world/entity/LivingEntity
    //   347: astore #31
    //   349: aload #31
    //   351: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   354: invokevirtual get : ()Ljava/lang/Object;
    //   357: checkcast net/minecraft/world/effect/MobEffect
    //   360: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   363: ifeq -> 388
    //   366: aload #7
    //   368: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   371: ldc 'Break'
    //   373: iconst_0
    //   374: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   377: aload #7
    //   379: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   382: ldc 'cnt_life2'
    //   384: dconst_0
    //   385: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   388: aload #7
    //   390: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   393: ldc 'Break'
    //   395: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   398: ifeq -> 803
    //   401: aload #7
    //   403: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   406: ldc 'cnt_break'
    //   408: aload #7
    //   410: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   413: ldc 'cnt_break'
    //   415: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   418: dconst_1
    //   419: dadd
    //   420: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   423: dload #13
    //   425: ldc2_w 2.0
    //   428: dmul
    //   429: dconst_1
    //   430: dadd
    //   431: invokestatic round : (D)J
    //   434: l2d
    //   435: dstore #23
    //   437: aload #7
    //   439: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   442: ldc 'cnt_break'
    //   444: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   447: dstore #11
    //   449: dload_3
    //   450: invokestatic round : (D)J
    //   453: lconst_1
    //   454: lsub
    //   455: l2d
    //   456: dstore #25
    //   458: dload_1
    //   459: invokestatic round : (D)J
    //   462: l2d
    //   463: dload #13
    //   465: dsub
    //   466: dstore #15
    //   468: iconst_0
    //   469: istore #31
    //   471: iload #31
    //   473: dload #23
    //   475: d2i
    //   476: if_icmpge -> 759
    //   479: dload #15
    //   481: dload_1
    //   482: invokestatic round : (D)J
    //   485: l2d
    //   486: dsub
    //   487: dstore #9
    //   489: dload #9
    //   491: dload #9
    //   493: dmul
    //   494: dstore #9
    //   496: dload #9
    //   498: dload #11
    //   500: dload #11
    //   502: dmul
    //   503: dcmpg
    //   504: ifgt -> 747
    //   507: dload_3
    //   508: invokestatic round : (D)J
    //   511: l2d
    //   512: dload #13
    //   514: dsub
    //   515: dstore #27
    //   517: iconst_0
    //   518: istore #32
    //   520: iload #32
    //   522: dload #23
    //   524: d2i
    //   525: if_icmpge -> 747
    //   528: dload #27
    //   530: dload_3
    //   531: invokestatic round : (D)J
    //   534: l2d
    //   535: dsub
    //   536: dstore #29
    //   538: dload #29
    //   540: dload #29
    //   542: dmul
    //   543: dstore #29
    //   545: dload #29
    //   547: dload #11
    //   549: dload #11
    //   551: dmul
    //   552: dcmpg
    //   553: ifgt -> 735
    //   556: dload #27
    //   558: ldc2_w -64.0
    //   561: dcmpl
    //   562: iflt -> 735
    //   565: dload #27
    //   567: ldc2_w 319.0
    //   570: dcmpg
    //   571: ifgt -> 735
    //   574: dload #5
    //   576: invokestatic round : (D)J
    //   579: l2d
    //   580: dload #13
    //   582: dsub
    //   583: dstore #19
    //   585: iconst_0
    //   586: istore #33
    //   588: iload #33
    //   590: dload #23
    //   592: d2i
    //   593: if_icmpge -> 735
    //   596: dload #19
    //   598: dload #5
    //   600: invokestatic round : (D)J
    //   603: l2d
    //   604: dsub
    //   605: dstore #17
    //   607: dload #17
    //   609: dload #17
    //   611: dmul
    //   612: dstore #17
    //   614: dload #17
    //   616: dload #11
    //   618: dload #11
    //   620: dmul
    //   621: dcmpg
    //   622: ifgt -> 723
    //   625: dload #9
    //   627: dload #17
    //   629: dadd
    //   630: dload #29
    //   632: dadd
    //   633: dstore #21
    //   635: dload #21
    //   637: dload #13
    //   639: dconst_1
    //   640: dadd
    //   641: dload #13
    //   643: dconst_1
    //   644: dadd
    //   645: dmul
    //   646: dcmpg
    //   647: ifge -> 723
    //   650: dload #21
    //   652: dload #11
    //   654: dload #11
    //   656: dmul
    //   657: dcmpg
    //   658: ifgt -> 723
    //   661: dload #21
    //   663: dload #11
    //   665: dconst_1
    //   666: dsub
    //   667: dload #11
    //   669: dconst_1
    //   670: dsub
    //   671: dmul
    //   672: dcmpl
    //   673: iflt -> 723
    //   676: aload_0
    //   677: dload #15
    //   679: dload #27
    //   681: dload #19
    //   683: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   686: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   691: astore #8
    //   693: aload #8
    //   695: new net/minecraft/resources/ResourceLocation
    //   698: dup
    //   699: ldc 'jujutsucraft:barrier'
    //   701: invokespecial <init> : (Ljava/lang/String;)V
    //   704: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   707: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   710: ifeq -> 723
    //   713: aload_0
    //   714: dload #15
    //   716: dload #27
    //   718: dload #19
    //   720: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDD)V
    //   723: dload #19
    //   725: dconst_1
    //   726: dadd
    //   727: dstore #19
    //   729: iinc #33, 1
    //   732: goto -> 588
    //   735: dload #27
    //   737: dconst_1
    //   738: dadd
    //   739: dstore #27
    //   741: iinc #32, 1
    //   744: goto -> 520
    //   747: dload #15
    //   749: dconst_1
    //   750: dadd
    //   751: dstore #15
    //   753: iinc #31, 1
    //   756: goto -> 471
    //   759: aload #7
    //   761: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   764: ldc 'cnt_break'
    //   766: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   769: dload #13
    //   771: ldc2_w 2.0
    //   774: dmul
    //   775: ldc2_w 2.0
    //   778: dadd
    //   779: invokestatic round : (D)J
    //   782: l2d
    //   783: dcmpl
    //   784: iflt -> 803
    //   787: aload #7
    //   789: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   792: invokevirtual m_5776_ : ()Z
    //   795: ifne -> 803
    //   798: aload #7
    //   800: invokevirtual m_146870_ : ()V
    //   803: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #21	-> 0
    //   #22	-> 5
    //   #23	-> 6
    //   #24	-> 14
    //   #25	-> 17
    //   #26	-> 20
    //   #27	-> 23
    //   #28	-> 26
    //   #29	-> 29
    //   #30	-> 32
    //   #31	-> 35
    //   #32	-> 38
    //   #33	-> 41
    //   #34	-> 44
    //   #35	-> 47
    //   #36	-> 62
    //   #38	-> 77
    //   #39	-> 81
    //   #40	-> 116
    //   #41	-> 131
    //   #43	-> 179
    //   #44	-> 205
    //   #45	-> 226
    //   #46	-> 239
    //   #47	-> 271
    //   #48	-> 293
    //   #49	-> 323
    //   #52	-> 334
    //   #53	-> 366
    //   #54	-> 377
    //   #57	-> 388
    //   #58	-> 401
    //   #59	-> 423
    //   #60	-> 437
    //   #61	-> 449
    //   #62	-> 458
    //   #63	-> 468
    //   #64	-> 479
    //   #65	-> 489
    //   #66	-> 496
    //   #67	-> 507
    //   #68	-> 517
    //   #69	-> 528
    //   #70	-> 538
    //   #71	-> 545
    //   #72	-> 574
    //   #73	-> 585
    //   #74	-> 596
    //   #75	-> 607
    //   #76	-> 614
    //   #77	-> 625
    //   #78	-> 635
    //   #79	-> 650
    //   #80	-> 676
    //   #81	-> 693
    //   #82	-> 713
    //   #87	-> 723
    //   #73	-> 729
    //   #90	-> 735
    //   #68	-> 741
    //   #93	-> 747
    //   #63	-> 753
    //   #95	-> 759
    //   #96	-> 787
    //   #97	-> 798
    //   #100	-> 803
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   131	48	32	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   81	98	31	_ent	Lnet/minecraft/world/entity/Entity;
    //   194	32	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   254	17	31	_livEnt7	Lnet/minecraft/world/entity/LivingEntity;
    //   349	39	31	_livEnt12	Lnet/minecraft/world/entity/LivingEntity;
    //   588	147	33	index2	I
    //   520	227	32	index1	I
    //   471	288	31	index0	I
    //   0	804	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	804	1	x	D
    //   0	804	3	y	D
    //   0	804	5	z	D
    //   0	804	7	entity	Lnet/minecraft/world/entity/Entity;
    //   14	790	8	blockstate1	Lnet/minecraft/world/level/block/state/BlockState;
    //   17	787	9	x_dis	D
    //   20	784	11	cnt2	D
    //   23	781	13	range	D
    //   26	778	15	x_pos	D
    //   29	775	17	z_dis	D
    //   32	772	19	z_pos	D
    //   35	769	21	dis	D
    //   38	766	23	loop_num	D
    //   41	763	25	y_floor	D
    //   44	760	27	y_pos	D
    //   47	757	29	y_dis	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIDomainExpansionEntityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */