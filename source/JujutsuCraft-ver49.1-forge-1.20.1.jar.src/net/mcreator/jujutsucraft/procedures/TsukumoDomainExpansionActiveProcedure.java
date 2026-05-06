package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TsukumoDomainExpansionActiveProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: dconst_0
    //   8: dstore_3
    //   9: dconst_0
    //   10: dstore #5
    //   12: dconst_0
    //   13: dstore #7
    //   15: dconst_0
    //   16: dstore #9
    //   18: dconst_0
    //   19: dstore #11
    //   21: dconst_0
    //   22: dstore #13
    //   24: dconst_0
    //   25: dstore #15
    //   27: dconst_0
    //   28: dstore #17
    //   30: dconst_0
    //   31: dstore #19
    //   33: dconst_0
    //   34: dstore #21
    //   36: dconst_0
    //   37: dstore #23
    //   39: dconst_0
    //   40: dstore #25
    //   42: dconst_0
    //   43: dstore #27
    //   45: dconst_0
    //   46: dstore #29
    //   48: aload_0
    //   49: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   52: getfield DomainExpansionRadius : D
    //   55: ldc2_w 2.0
    //   58: dmul
    //   59: dstore #5
    //   61: aload_1
    //   62: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   65: ldc 'x_pos_doma'
    //   67: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   70: dstore #19
    //   72: aload_1
    //   73: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   76: ldc 'y_pos_doma'
    //   78: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   81: dstore #9
    //   83: aload_1
    //   84: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   87: ldc 'z_pos_doma'
    //   89: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   92: dstore_3
    //   93: aload_1
    //   94: instanceof net/minecraft/world/entity/LivingEntity
    //   97: ifeq -> 143
    //   100: aload_1
    //   101: checkcast net/minecraft/world/entity/LivingEntity
    //   104: astore #31
    //   106: aload #31
    //   108: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   111: invokevirtual get : ()Ljava/lang/Object;
    //   114: checkcast net/minecraft/world/effect/MobEffect
    //   117: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   120: ifeq -> 143
    //   123: aload #31
    //   125: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   128: invokevirtual get : ()Ljava/lang/Object;
    //   131: checkcast net/minecraft/world/effect/MobEffect
    //   134: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   137: invokevirtual m_19557_ : ()I
    //   140: goto -> 144
    //   143: iconst_0
    //   144: iconst_5
    //   145: irem
    //   146: ifne -> 683
    //   149: aload_1
    //   150: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   153: ldc 'Failed'
    //   155: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   158: ifne -> 683
    //   161: aload_1
    //   162: instanceof net/minecraft/world/entity/LivingEntity
    //   165: ifeq -> 213
    //   168: aload_1
    //   169: checkcast net/minecraft/world/entity/LivingEntity
    //   172: astore #32
    //   174: aload #32
    //   176: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   179: invokevirtual m_5776_ : ()Z
    //   182: ifne -> 213
    //   185: aload #32
    //   187: new net/minecraft/world/effect/MobEffectInstance
    //   190: dup
    //   191: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   194: invokevirtual get : ()Ljava/lang/Object;
    //   197: checkcast net/minecraft/world/effect/MobEffect
    //   200: bipush #10
    //   202: bipush #11
    //   204: iconst_1
    //   205: iconst_1
    //   206: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   209: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   212: pop
    //   213: new net/minecraft/world/phys/Vec3
    //   216: dup
    //   217: dload #19
    //   219: dload #9
    //   221: dload_3
    //   222: invokespecial <init> : (DDD)V
    //   225: astore #32
    //   227: aload_0
    //   228: ldc net/minecraft/world/entity/Entity
    //   230: new net/minecraft/world/phys/AABB
    //   233: dup
    //   234: aload #32
    //   236: aload #32
    //   238: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   241: dload #5
    //   243: ldc2_w 2.0
    //   246: ddiv
    //   247: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   250: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   255: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   260: astore #33
    //   262: aload #33
    //   264: invokeinterface iterator : ()Ljava/util/Iterator;
    //   269: astore #34
    //   271: aload #34
    //   273: invokeinterface hasNext : ()Z
    //   278: ifeq -> 683
    //   281: aload #34
    //   283: invokeinterface next : ()Ljava/lang/Object;
    //   288: checkcast net/minecraft/world/entity/Entity
    //   291: astore #35
    //   293: aload_1
    //   294: aload #35
    //   296: if_acmpeq -> 680
    //   299: aload_0
    //   300: aload_1
    //   301: aload #35
    //   303: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   306: ifeq -> 680
    //   309: aload #35
    //   311: instanceof net/minecraft/world/entity/LivingEntity
    //   314: ifeq -> 357
    //   317: aload #35
    //   319: checkcast net/minecraft/world/entity/LivingEntity
    //   322: astore #36
    //   324: aload #36
    //   326: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   329: invokevirtual m_5776_ : ()Z
    //   332: ifne -> 357
    //   335: aload #36
    //   337: new net/minecraft/world/effect/MobEffectInstance
    //   340: dup
    //   341: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   344: bipush #20
    //   346: bipush #6
    //   348: iconst_0
    //   349: iconst_0
    //   350: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   353: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   356: pop
    //   357: aload #35
    //   359: invokevirtual m_20185_ : ()D
    //   362: aload #35
    //   364: invokevirtual m_20185_ : ()D
    //   367: dsub
    //   368: dstore #17
    //   370: aload #35
    //   372: invokevirtual m_20186_ : ()D
    //   375: ldc2_w 5.0
    //   378: dsub
    //   379: aload #35
    //   381: invokevirtual m_20186_ : ()D
    //   384: dsub
    //   385: dstore #29
    //   387: aload #35
    //   389: invokevirtual m_20189_ : ()D
    //   392: aload #35
    //   394: invokevirtual m_20189_ : ()D
    //   397: dsub
    //   398: dstore #25
    //   400: dload #17
    //   402: ldc2_w 2.0
    //   405: invokestatic pow : (DD)D
    //   408: dload #29
    //   410: ldc2_w 2.0
    //   413: invokestatic pow : (DD)D
    //   416: dadd
    //   417: dload #25
    //   419: ldc2_w 2.0
    //   422: invokestatic pow : (DD)D
    //   425: dadd
    //   426: invokestatic sqrt : (D)D
    //   429: dstore #15
    //   431: dload #17
    //   433: dload #15
    //   435: ddiv
    //   436: ldc2_w 3.0
    //   439: dmul
    //   440: dstore #17
    //   442: dload #29
    //   444: dload #15
    //   446: ddiv
    //   447: ldc2_w 3.0
    //   450: dmul
    //   451: dstore #29
    //   453: dload #25
    //   455: dload #15
    //   457: ddiv
    //   458: ldc2_w 3.0
    //   461: dmul
    //   462: dstore #25
    //   464: dload #17
    //   466: ldc2_w 1.1
    //   469: dmul
    //   470: aload #35
    //   472: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   475: invokevirtual m_7096_ : ()D
    //   478: dcmpg
    //   479: iflt -> 500
    //   482: dload #17
    //   484: ldc2_w 0.9
    //   487: dmul
    //   488: aload #35
    //   490: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   493: invokevirtual m_7096_ : ()D
    //   496: dcmpl
    //   497: ifle -> 520
    //   500: aload #35
    //   502: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   505: invokevirtual m_7096_ : ()D
    //   508: dload #17
    //   510: ldc2_w 0.1
    //   513: dmul
    //   514: dadd
    //   515: dstore #17
    //   517: goto -> 530
    //   520: aload #35
    //   522: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   525: invokevirtual m_7096_ : ()D
    //   528: dstore #17
    //   530: dload #29
    //   532: ldc2_w 1.1
    //   535: dmul
    //   536: aload #35
    //   538: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   541: invokevirtual m_7098_ : ()D
    //   544: dcmpg
    //   545: iflt -> 566
    //   548: dload #29
    //   550: ldc2_w 0.9
    //   553: dmul
    //   554: aload #35
    //   556: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   559: invokevirtual m_7098_ : ()D
    //   562: dcmpl
    //   563: ifle -> 586
    //   566: aload #35
    //   568: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   571: invokevirtual m_7098_ : ()D
    //   574: dload #29
    //   576: ldc2_w 0.1
    //   579: dmul
    //   580: dadd
    //   581: dstore #29
    //   583: goto -> 596
    //   586: aload #35
    //   588: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   591: invokevirtual m_7098_ : ()D
    //   594: dstore #29
    //   596: dload #25
    //   598: ldc2_w 1.1
    //   601: dmul
    //   602: aload #35
    //   604: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   607: invokevirtual m_7094_ : ()D
    //   610: dcmpg
    //   611: iflt -> 632
    //   614: dload #25
    //   616: ldc2_w 0.9
    //   619: dmul
    //   620: aload #35
    //   622: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   625: invokevirtual m_7094_ : ()D
    //   628: dcmpl
    //   629: ifle -> 652
    //   632: aload #35
    //   634: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   637: invokevirtual m_7094_ : ()D
    //   640: dload #25
    //   642: ldc2_w 0.1
    //   645: dmul
    //   646: dadd
    //   647: dstore #25
    //   649: goto -> 662
    //   652: aload #35
    //   654: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   657: invokevirtual m_7094_ : ()D
    //   660: dstore #25
    //   662: aload #35
    //   664: new net/minecraft/world/phys/Vec3
    //   667: dup
    //   668: dload #17
    //   670: dload #29
    //   672: dload #25
    //   674: invokespecial <init> : (DDD)V
    //   677: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   680: goto -> 271
    //   683: dload #5
    //   685: ldc2_w 0.5
    //   688: dmul
    //   689: ldc2_w 4.0
    //   692: dsub
    //   693: dstore #15
    //   695: invokestatic random : ()D
    //   698: ldc2_w 360.0
    //   701: dmul
    //   702: invokestatic toRadians : (D)D
    //   705: dstore #13
    //   707: invokestatic random : ()D
    //   710: ldc2_w 0.5
    //   713: dsub
    //   714: ldc2_w 180.0
    //   717: dmul
    //   718: invokestatic toRadians : (D)D
    //   721: dstore #23
    //   723: invokestatic random : ()D
    //   726: ldc2_w 0.5
    //   729: dcmpg
    //   730: ifge -> 737
    //   733: iconst_1
    //   734: goto -> 738
    //   737: iconst_0
    //   738: istore_2
    //   739: iconst_0
    //   740: istore #31
    //   742: iload #31
    //   744: bipush #72
    //   746: if_icmpge -> 966
    //   749: invokestatic random : ()D
    //   752: ldc2_w 0.5
    //   755: dcmpg
    //   756: ifge -> 945
    //   759: iload_2
    //   760: ifeq -> 856
    //   763: dload #19
    //   765: dload #21
    //   767: invokestatic cos : (D)D
    //   770: dload #23
    //   772: invokestatic cos : (D)D
    //   775: dload #13
    //   777: invokestatic sin : (D)D
    //   780: dload #23
    //   782: invokestatic sin : (D)D
    //   785: dmul
    //   786: invokestatic abs : (D)D
    //   789: dadd
    //   790: dmul
    //   791: dload #15
    //   793: dmul
    //   794: dadd
    //   795: dstore #7
    //   797: dload #9
    //   799: dload #21
    //   801: invokestatic sin : (D)D
    //   804: dload #23
    //   806: invokestatic sin : (D)D
    //   809: dmul
    //   810: ldc2_w -1.0
    //   813: dmul
    //   814: dload #15
    //   816: dmul
    //   817: dadd
    //   818: dstore #27
    //   820: dload_3
    //   821: dload #21
    //   823: invokestatic sin : (D)D
    //   826: dload #23
    //   828: invokestatic cos : (D)D
    //   831: dload #13
    //   833: invokestatic cos : (D)D
    //   836: dload #23
    //   838: invokestatic sin : (D)D
    //   841: dmul
    //   842: invokestatic abs : (D)D
    //   845: dadd
    //   846: dmul
    //   847: dload #15
    //   849: dmul
    //   850: dadd
    //   851: dstore #11
    //   853: goto -> 906
    //   856: dload #19
    //   858: dload #21
    //   860: invokestatic cos : (D)D
    //   863: dload #23
    //   865: invokestatic cos : (D)D
    //   868: dmul
    //   869: dload #15
    //   871: dmul
    //   872: dadd
    //   873: dstore #7
    //   875: dload #9
    //   877: dload #21
    //   879: invokestatic sin : (D)D
    //   882: dload #15
    //   884: dmul
    //   885: dadd
    //   886: dstore #27
    //   888: dload_3
    //   889: dload #21
    //   891: invokestatic cos : (D)D
    //   894: dload #23
    //   896: invokestatic sin : (D)D
    //   899: dmul
    //   900: dload #15
    //   902: dmul
    //   903: dadd
    //   904: dstore #11
    //   906: aload_0
    //   907: instanceof net/minecraft/server/level/ServerLevel
    //   910: ifeq -> 945
    //   913: aload_0
    //   914: checkcast net/minecraft/server/level/ServerLevel
    //   917: astore #32
    //   919: aload #32
    //   921: getstatic net/minecraft/core/particles/ParticleTypes.f_123760_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   924: dload #7
    //   926: dload #27
    //   928: dload #11
    //   930: iconst_1
    //   931: ldc2_w 0.5
    //   934: ldc2_w 0.5
    //   937: ldc2_w 0.5
    //   940: dconst_0
    //   941: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   944: pop
    //   945: dload #21
    //   947: ldc2_w 10.0
    //   950: invokestatic random : ()D
    //   953: dmul
    //   954: invokestatic toRadians : (D)D
    //   957: dadd
    //   958: dstore #21
    //   960: iinc #31, 1
    //   963: goto -> 742
    //   966: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #20	-> 0
    //   #21	-> 4
    //   #22	-> 5
    //   #23	-> 7
    //   #24	-> 9
    //   #25	-> 12
    //   #26	-> 15
    //   #27	-> 18
    //   #28	-> 21
    //   #29	-> 24
    //   #30	-> 27
    //   #31	-> 30
    //   #32	-> 33
    //   #33	-> 36
    //   #34	-> 39
    //   #35	-> 42
    //   #36	-> 45
    //   #37	-> 48
    //   #38	-> 61
    //   #39	-> 72
    //   #40	-> 83
    //   #41	-> 93
    //   #42	-> 150
    //   #43	-> 161
    //   #44	-> 185
    //   #46	-> 213
    //   #47	-> 227
    //   #48	-> 262
    //   #49	-> 293
    //   #50	-> 299
    //   #51	-> 309
    //   #52	-> 335
    //   #53	-> 357
    //   #54	-> 370
    //   #55	-> 387
    //   #56	-> 400
    //   #57	-> 431
    //   #58	-> 442
    //   #59	-> 453
    //   #60	-> 464
    //   #61	-> 500
    //   #63	-> 520
    //   #65	-> 530
    //   #66	-> 566
    //   #68	-> 586
    //   #70	-> 596
    //   #71	-> 632
    //   #73	-> 652
    //   #75	-> 662
    //   #78	-> 680
    //   #81	-> 683
    //   #82	-> 695
    //   #83	-> 707
    //   #84	-> 723
    //   #85	-> 739
    //   #86	-> 749
    //   #87	-> 759
    //   #88	-> 763
    //   #89	-> 797
    //   #90	-> 820
    //   #92	-> 856
    //   #93	-> 875
    //   #94	-> 888
    //   #96	-> 906
    //   #97	-> 919
    //   #99	-> 945
    //   #85	-> 960
    //   #101	-> 966
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   106	37	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   174	39	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   324	33	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   293	387	35	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   227	456	32	_center	Lnet/minecraft/world/phys/Vec3;
    //   262	421	33	_entfound	Ljava/util/List;
    //   919	26	32	_level	Lnet/minecraft/server/level/ServerLevel;
    //   742	224	31	index0	I
    //   0	967	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	967	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	960	2	logic_a	Z
    //   9	958	3	z_center	D
    //   12	955	5	range	D
    //   15	952	7	x_pos	D
    //   18	949	9	y_center	D
    //   21	946	11	z_pos	D
    //   24	943	13	yaw	D
    //   27	940	15	dis	D
    //   30	937	17	x_knockback	D
    //   33	934	19	x_center	D
    //   36	931	21	rad	D
    //   39	928	23	rad_now	D
    //   42	925	25	z_knockback	D
    //   45	922	27	y_pos	D
    //   48	919	29	y_knockback	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   262	421	33	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TsukumoDomainExpansionActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */