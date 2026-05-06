package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class KnockbackProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: dconst_0
    //   13: dstore #12
    //   15: dconst_0
    //   16: dstore #14
    //   18: dconst_0
    //   19: dstore #16
    //   21: dconst_0
    //   22: dstore #18
    //   24: dconst_0
    //   25: dstore #20
    //   27: dconst_0
    //   28: dstore #22
    //   30: dconst_0
    //   31: dstore #24
    //   33: aload #7
    //   35: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   38: ldc 'effect'
    //   40: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   43: dstore #24
    //   45: ldc2_w 1.5
    //   48: dstore #22
    //   50: new net/minecraft/world/phys/Vec3
    //   53: dup
    //   54: dload_1
    //   55: dload_3
    //   56: dload #5
    //   58: invokespecial <init> : (DDD)V
    //   61: astore #26
    //   63: aload_0
    //   64: ldc net/minecraft/world/entity/Entity
    //   66: new net/minecraft/world/phys/AABB
    //   69: dup
    //   70: aload #26
    //   72: aload #26
    //   74: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   77: aload #7
    //   79: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   82: ldc 'Range'
    //   84: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   87: ldc2_w 2.0
    //   90: ddiv
    //   91: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   94: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   99: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   104: astore #27
    //   106: aload #27
    //   108: invokeinterface iterator : ()Ljava/util/Iterator;
    //   113: astore #28
    //   115: aload #28
    //   117: invokeinterface hasNext : ()Z
    //   122: ifeq -> 658
    //   125: aload #28
    //   127: invokeinterface next : ()Ljava/lang/Object;
    //   132: checkcast net/minecraft/world/entity/Entity
    //   135: astore #29
    //   137: aload #7
    //   139: aload #29
    //   141: if_acmpeq -> 655
    //   144: aload #29
    //   146: instanceof net/minecraft/world/entity/LivingEntity
    //   149: ifeq -> 179
    //   152: aload #29
    //   154: checkcast net/minecraft/world/entity/LivingEntity
    //   157: astore #30
    //   159: aload #30
    //   161: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   164: invokevirtual get : ()Ljava/lang/Object;
    //   167: checkcast net/minecraft/world/effect/MobEffect
    //   170: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   173: ifeq -> 179
    //   176: goto -> 115
    //   179: aload #29
    //   181: instanceof net/minecraft/world/entity/LivingEntity
    //   184: ifeq -> 198
    //   187: aload_0
    //   188: aload #7
    //   190: aload #29
    //   192: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   195: ifeq -> 655
    //   198: dload #24
    //   200: dconst_1
    //   201: dcmpl
    //   202: ifne -> 236
    //   205: aload #29
    //   207: invokevirtual m_20185_ : ()D
    //   210: dload_1
    //   211: dsub
    //   212: dstore #8
    //   214: aload #29
    //   216: invokevirtual m_20186_ : ()D
    //   219: dload_3
    //   220: dsub
    //   221: dstore #12
    //   223: aload #29
    //   225: invokevirtual m_20189_ : ()D
    //   228: dload #5
    //   230: dsub
    //   231: dstore #10
    //   233: goto -> 275
    //   236: aload #29
    //   238: invokevirtual m_20185_ : ()D
    //   241: aload #7
    //   243: invokevirtual m_20185_ : ()D
    //   246: dsub
    //   247: dstore #8
    //   249: aload #29
    //   251: invokevirtual m_20186_ : ()D
    //   254: aload #7
    //   256: invokevirtual m_20186_ : ()D
    //   259: dsub
    //   260: dstore #12
    //   262: aload #29
    //   264: invokevirtual m_20189_ : ()D
    //   267: aload #7
    //   269: invokevirtual m_20189_ : ()D
    //   272: dsub
    //   273: dstore #10
    //   275: dload #8
    //   277: dconst_0
    //   278: dcmpl
    //   279: ifne -> 321
    //   282: dload #10
    //   284: dconst_0
    //   285: dcmpl
    //   286: ifne -> 321
    //   289: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   292: dload #12
    //   294: ldc2_w -1.0
    //   297: dmul
    //   298: dload #12
    //   300: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   303: dstore #8
    //   305: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   308: dload #12
    //   310: ldc2_w -1.0
    //   313: dmul
    //   314: dload #12
    //   316: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   319: dstore #10
    //   321: dload #8
    //   323: dload #8
    //   325: dmul
    //   326: dload #12
    //   328: dload #12
    //   330: dmul
    //   331: dadd
    //   332: dload #10
    //   334: dload #10
    //   336: dmul
    //   337: dadd
    //   338: invokestatic sqrt : (D)D
    //   341: dstore #16
    //   343: dload #16
    //   345: dconst_0
    //   346: dcmpl
    //   347: ifeq -> 494
    //   350: aload #7
    //   352: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   355: ldc 'knockback'
    //   357: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   360: ldc2_w 3.0
    //   363: dmul
    //   364: dstore #14
    //   366: dload #8
    //   368: dload #16
    //   370: ddiv
    //   371: dload #14
    //   373: dmul
    //   374: dstore #8
    //   376: dload #12
    //   378: dload #16
    //   380: ddiv
    //   381: dload #14
    //   383: dmul
    //   384: dstore #12
    //   386: dload #10
    //   388: dload #16
    //   390: ddiv
    //   391: dload #14
    //   393: dmul
    //   394: dstore #10
    //   396: dload #12
    //   398: dload #22
    //   400: dcmpl
    //   401: ifle -> 494
    //   404: dload #8
    //   406: dload #8
    //   408: dmul
    //   409: dload #12
    //   411: dload #12
    //   413: dmul
    //   414: dadd
    //   415: dload #10
    //   417: dload #10
    //   419: dmul
    //   420: dadd
    //   421: invokestatic sqrt : (D)D
    //   424: dstore #20
    //   426: dload #8
    //   428: dload #8
    //   430: dmul
    //   431: dload #10
    //   433: dload #10
    //   435: dmul
    //   436: dadd
    //   437: invokestatic sqrt : (D)D
    //   440: dstore #18
    //   442: dload #20
    //   444: dload #20
    //   446: dmul
    //   447: dload #22
    //   449: dload #22
    //   451: dmul
    //   452: dsub
    //   453: invokestatic sqrt : (D)D
    //   456: dstore #14
    //   458: dload #14
    //   460: dload #18
    //   462: dconst_0
    //   463: dcmpl
    //   464: ifeq -> 472
    //   467: dload #18
    //   469: goto -> 473
    //   472: dconst_1
    //   473: ddiv
    //   474: dstore #14
    //   476: dload #8
    //   478: dload #14
    //   480: dmul
    //   481: dstore #8
    //   483: dload #22
    //   485: dstore #12
    //   487: dload #10
    //   489: dload #14
    //   491: dmul
    //   492: dstore #10
    //   494: dload #8
    //   496: aload #7
    //   498: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   501: ldc 'x_knockback'
    //   503: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   506: dadd
    //   507: dstore #8
    //   509: dload #12
    //   511: aload #7
    //   513: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   516: ldc 'y_knockback'
    //   518: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   521: dadd
    //   522: dstore #12
    //   524: dload #10
    //   526: aload #7
    //   528: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   531: ldc 'z_knockback'
    //   533: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   536: dadd
    //   537: dstore #10
    //   539: aload #7
    //   541: instanceof net/minecraft/world/entity/LivingEntity
    //   544: ifeq -> 644
    //   547: aload #7
    //   549: checkcast net/minecraft/world/entity/LivingEntity
    //   552: astore #30
    //   554: aload #30
    //   556: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   559: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22278_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   562: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   565: ifeq -> 644
    //   568: aload #29
    //   570: instanceof net/minecraft/world/entity/LivingEntity
    //   573: ifeq -> 611
    //   576: aload #29
    //   578: checkcast net/minecraft/world/entity/LivingEntity
    //   581: astore #31
    //   583: aload #31
    //   585: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   588: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22278_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   591: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   594: ifeq -> 611
    //   597: aload #31
    //   599: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22278_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   602: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   605: invokevirtual m_22115_ : ()D
    //   608: goto -> 612
    //   611: dconst_0
    //   612: dconst_0
    //   613: invokestatic max : (DD)D
    //   616: dconst_1
    //   617: dadd
    //   618: invokestatic sqrt : (D)D
    //   621: dstore #14
    //   623: dload #8
    //   625: dload #14
    //   627: ddiv
    //   628: dstore #8
    //   630: dload #12
    //   632: dload #14
    //   634: ddiv
    //   635: dstore #12
    //   637: dload #10
    //   639: dload #14
    //   641: ddiv
    //   642: dstore #10
    //   644: aload #29
    //   646: dload #8
    //   648: dload #12
    //   650: dload #10
    //   652: invokestatic execute : (Lnet/minecraft/world/entity/Entity;DDD)V
    //   655: goto -> 115
    //   658: aload #7
    //   660: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   663: ldc 'effect'
    //   665: dconst_0
    //   666: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   669: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #18	-> 0
    //   #19	-> 5
    //   #20	-> 6
    //   #21	-> 9
    //   #22	-> 12
    //   #23	-> 15
    //   #24	-> 18
    //   #25	-> 21
    //   #26	-> 24
    //   #27	-> 27
    //   #28	-> 30
    //   #29	-> 33
    //   #30	-> 45
    //   #32	-> 50
    //   #33	-> 63
    //   #34	-> 106
    //   #35	-> 137
    //   #36	-> 144
    //   #37	-> 176
    //   #39	-> 179
    //   #40	-> 198
    //   #41	-> 205
    //   #42	-> 214
    //   #43	-> 223
    //   #45	-> 236
    //   #46	-> 249
    //   #47	-> 262
    //   #49	-> 275
    //   #50	-> 289
    //   #51	-> 305
    //   #53	-> 321
    //   #54	-> 343
    //   #55	-> 350
    //   #56	-> 366
    //   #57	-> 376
    //   #58	-> 386
    //   #59	-> 396
    //   #60	-> 404
    //   #61	-> 426
    //   #62	-> 442
    //   #63	-> 458
    //   #64	-> 476
    //   #65	-> 483
    //   #66	-> 487
    //   #69	-> 494
    //   #70	-> 509
    //   #71	-> 524
    //   #72	-> 539
    //   #73	-> 568
    //   #74	-> 597
    //   #75	-> 611
    //   #73	-> 613
    //   #76	-> 623
    //   #77	-> 630
    //   #78	-> 637
    //   #80	-> 644
    //   #83	-> 655
    //   #85	-> 658
    //   #86	-> 669
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   159	20	30	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   583	28	31	_livingEntity21	Lnet/minecraft/world/entity/LivingEntity;
    //   554	90	30	_livingEntity20	Lnet/minecraft/world/entity/LivingEntity;
    //   137	518	29	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   63	595	26	_center	Lnet/minecraft/world/phys/Vec3;
    //   106	552	27	_entfound	Ljava/util/List;
    //   0	670	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	670	1	x	D
    //   0	670	3	y	D
    //   0	670	5	z	D
    //   0	670	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	661	8	x_knockback	D
    //   12	658	10	z_knockback	D
    //   15	655	12	y_knockback	D
    //   18	652	14	knockback	D
    //   21	649	16	distance	D
    //   24	646	18	H_original	D
    //   27	643	20	M_original	D
    //   30	640	22	Y_limit	D
    //   33	637	24	effect	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   106	552	27	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\KnockbackProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */