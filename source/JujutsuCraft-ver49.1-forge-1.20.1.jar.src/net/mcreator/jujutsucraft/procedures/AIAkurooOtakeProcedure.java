package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIAkurooOtakeProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: dconst_0
    //   13: dstore #10
    //   15: dconst_0
    //   16: dstore #12
    //   18: dconst_0
    //   19: dstore #14
    //   21: dconst_0
    //   22: dstore #16
    //   24: dconst_0
    //   25: dstore #18
    //   27: dconst_0
    //   28: dstore #20
    //   30: aload #7
    //   32: invokevirtual m_6084_ : ()Z
    //   35: ifeq -> 871
    //   38: aload_0
    //   39: dload_1
    //   40: dload_3
    //   41: dload #5
    //   43: aload #7
    //   45: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   48: aload #7
    //   50: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade08Entity
    //   53: ifeq -> 110
    //   56: aload #7
    //   58: instanceof net/minecraft/world/entity/LivingEntity
    //   61: ifeq -> 110
    //   64: aload #7
    //   66: checkcast net/minecraft/world/entity/LivingEntity
    //   69: astore #22
    //   71: aload #22
    //   73: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   76: invokevirtual m_5776_ : ()Z
    //   79: ifne -> 110
    //   82: aload #22
    //   84: new net/minecraft/world/effect/MobEffectInstance
    //   87: dup
    //   88: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   91: invokevirtual get : ()Ljava/lang/Object;
    //   94: checkcast net/minecraft/world/effect/MobEffect
    //   97: bipush #60
    //   99: bipush #9
    //   101: iconst_0
    //   102: iconst_0
    //   103: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   106: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   109: pop
    //   110: aload #7
    //   112: instanceof net/minecraft/world/entity/LivingEntity
    //   115: ifeq -> 136
    //   118: aload #7
    //   120: checkcast net/minecraft/world/entity/LivingEntity
    //   123: astore #22
    //   125: aload #22
    //   127: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   130: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   133: ifne -> 316
    //   136: aload #7
    //   138: aload #7
    //   140: invokevirtual getStepHeight : ()F
    //   143: fconst_2
    //   144: invokestatic max : (FF)F
    //   147: invokevirtual m_274367_ : (F)V
    //   150: aload #7
    //   152: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade08Entity
    //   155: ifeq -> 209
    //   158: aload #7
    //   160: instanceof net/minecraft/world/entity/LivingEntity
    //   163: ifeq -> 206
    //   166: aload #7
    //   168: checkcast net/minecraft/world/entity/LivingEntity
    //   171: astore #23
    //   173: aload #23
    //   175: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   178: invokevirtual m_5776_ : ()Z
    //   181: ifne -> 206
    //   184: aload #23
    //   186: new net/minecraft/world/effect/MobEffectInstance
    //   189: dup
    //   190: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   193: ldc 2147483647
    //   195: bipush #11
    //   197: iconst_0
    //   198: iconst_0
    //   199: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   202: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   205: pop
    //   206: goto -> 316
    //   209: aload #7
    //   211: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade06Entity
    //   214: ifeq -> 268
    //   217: aload #7
    //   219: instanceof net/minecraft/world/entity/LivingEntity
    //   222: ifeq -> 265
    //   225: aload #7
    //   227: checkcast net/minecraft/world/entity/LivingEntity
    //   230: astore #23
    //   232: aload #23
    //   234: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   237: invokevirtual m_5776_ : ()Z
    //   240: ifne -> 265
    //   243: aload #23
    //   245: new net/minecraft/world/effect/MobEffectInstance
    //   248: dup
    //   249: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   252: ldc 2147483647
    //   254: bipush #13
    //   256: iconst_0
    //   257: iconst_0
    //   258: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   261: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   264: pop
    //   265: goto -> 316
    //   268: aload #7
    //   270: instanceof net/minecraft/world/entity/LivingEntity
    //   273: ifeq -> 316
    //   276: aload #7
    //   278: checkcast net/minecraft/world/entity/LivingEntity
    //   281: astore #23
    //   283: aload #23
    //   285: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   288: invokevirtual m_5776_ : ()Z
    //   291: ifne -> 316
    //   294: aload #23
    //   296: new net/minecraft/world/effect/MobEffectInstance
    //   299: dup
    //   300: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   303: ldc 2147483647
    //   305: bipush #12
    //   307: iconst_0
    //   308: iconst_0
    //   309: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   312: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   315: pop
    //   316: aload #7
    //   318: instanceof net/minecraft/world/entity/LivingEntity
    //   321: ifeq -> 342
    //   324: aload #7
    //   326: checkcast net/minecraft/world/entity/LivingEntity
    //   329: astore #22
    //   331: aload #22
    //   333: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   336: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   339: ifne -> 389
    //   342: aload #7
    //   344: instanceof net/minecraft/world/entity/LivingEntity
    //   347: ifeq -> 389
    //   350: aload #7
    //   352: checkcast net/minecraft/world/entity/LivingEntity
    //   355: astore #23
    //   357: aload #23
    //   359: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   362: invokevirtual m_5776_ : ()Z
    //   365: ifne -> 389
    //   368: aload #23
    //   370: new net/minecraft/world/effect/MobEffectInstance
    //   373: dup
    //   374: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   377: ldc 2147483647
    //   379: iconst_3
    //   380: iconst_0
    //   381: iconst_0
    //   382: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   385: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   388: pop
    //   389: aload #7
    //   391: instanceof net/minecraft/world/entity/Mob
    //   394: ifeq -> 412
    //   397: aload #7
    //   399: checkcast net/minecraft/world/entity/Mob
    //   402: astore #22
    //   404: aload #22
    //   406: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   409: goto -> 413
    //   412: aconst_null
    //   413: instanceof net/minecraft/world/entity/LivingEntity
    //   416: ifeq -> 860
    //   419: aload #7
    //   421: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   424: ldc 'cnt_x'
    //   426: aload #7
    //   428: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   431: ldc 'cnt_x'
    //   433: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   436: dconst_1
    //   437: dadd
    //   438: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   441: aload #7
    //   443: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   446: ldc 'cnt_x'
    //   448: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   451: ldc2_w 10.0
    //   454: dcmpl
    //   455: ifle -> 871
    //   458: aload #7
    //   460: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   463: ldc 'skill'
    //   465: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   468: dconst_0
    //   469: dcmpl
    //   470: ifne -> 871
    //   473: aload #7
    //   475: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   478: ldc 'cnt_x'
    //   480: dconst_0
    //   481: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   484: aload #7
    //   486: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   489: aload #7
    //   491: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   494: dstore #16
    //   496: aload #7
    //   498: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   501: istore #9
    //   503: aload #7
    //   505: instanceof net/minecraft/world/entity/LivingEntity
    //   508: ifeq -> 535
    //   511: aload #7
    //   513: checkcast net/minecraft/world/entity/LivingEntity
    //   516: astore #23
    //   518: aload #23
    //   520: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   523: invokevirtual get : ()Ljava/lang/Object;
    //   526: checkcast net/minecraft/world/effect/MobEffect
    //   529: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   532: ifne -> 567
    //   535: dload #16
    //   537: ldc2_w 12.0
    //   540: dcmpg
    //   541: ifge -> 567
    //   544: invokestatic random : ()D
    //   547: ldc2_w 0.15
    //   550: dcmpg
    //   551: ifge -> 567
    //   554: ldc2_w 1516.0
    //   557: dstore #10
    //   559: dconst_1
    //   560: dstore #20
    //   562: ldc2_w 100.0
    //   565: dstore #12
    //   567: iload #9
    //   569: ifeq -> 652
    //   572: dload #16
    //   574: ldc2_w 32.0
    //   577: dcmpg
    //   578: ifge -> 652
    //   581: invokestatic random : ()D
    //   584: ldc2_w 0.2
    //   587: dcmpg
    //   588: ifge -> 652
    //   591: aload #7
    //   593: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade06Entity
    //   596: ifeq -> 631
    //   599: invokestatic random : ()D
    //   602: ldc2_w 0.5
    //   605: dcmpg
    //   606: ifge -> 615
    //   609: ldc2_w 730.0
    //   612: goto -> 618
    //   615: ldc2_w 731.0
    //   618: dstore #10
    //   620: dconst_0
    //   621: dstore #20
    //   623: ldc2_w 75.0
    //   626: dstore #12
    //   628: goto -> 652
    //   631: aload #7
    //   633: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade08Entity
    //   636: ifeq -> 652
    //   639: ldc2_w 2530.0
    //   642: dstore #10
    //   644: dconst_0
    //   645: dstore #20
    //   647: ldc2_w 75.0
    //   650: dstore #12
    //   652: dload #10
    //   654: ldc2_w 8.0
    //   657: dcmpl
    //   658: ifle -> 851
    //   661: aload #7
    //   663: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   666: ldc 'skill'
    //   668: dload #10
    //   670: invokestatic round : (D)J
    //   673: l2d
    //   674: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   677: aload #7
    //   679: instanceof net/minecraft/world/entity/LivingEntity
    //   682: ifeq -> 730
    //   685: aload #7
    //   687: checkcast net/minecraft/world/entity/LivingEntity
    //   690: astore #23
    //   692: aload #23
    //   694: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   697: invokevirtual m_5776_ : ()Z
    //   700: ifne -> 730
    //   703: aload #23
    //   705: new net/minecraft/world/effect/MobEffectInstance
    //   708: dup
    //   709: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   712: invokevirtual get : ()Ljava/lang/Object;
    //   715: checkcast net/minecraft/world/effect/MobEffect
    //   718: ldc 2147483647
    //   720: iconst_0
    //   721: iconst_0
    //   722: iconst_0
    //   723: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   726: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   729: pop
    //   730: dload #20
    //   732: dconst_0
    //   733: dcmpl
    //   734: ifle -> 794
    //   737: aload #7
    //   739: instanceof net/minecraft/world/entity/LivingEntity
    //   742: ifeq -> 791
    //   745: aload #7
    //   747: checkcast net/minecraft/world/entity/LivingEntity
    //   750: astore #23
    //   752: aload #23
    //   754: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   757: invokevirtual m_5776_ : ()Z
    //   760: ifne -> 791
    //   763: aload #23
    //   765: new net/minecraft/world/effect/MobEffectInstance
    //   768: dup
    //   769: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   772: invokevirtual get : ()Ljava/lang/Object;
    //   775: checkcast net/minecraft/world/effect/MobEffect
    //   778: dload #12
    //   780: d2i
    //   781: iconst_0
    //   782: iconst_0
    //   783: iconst_0
    //   784: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   787: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   790: pop
    //   791: goto -> 871
    //   794: aload #7
    //   796: instanceof net/minecraft/world/entity/LivingEntity
    //   799: ifeq -> 848
    //   802: aload #7
    //   804: checkcast net/minecraft/world/entity/LivingEntity
    //   807: astore #23
    //   809: aload #23
    //   811: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   814: invokevirtual m_5776_ : ()Z
    //   817: ifne -> 848
    //   820: aload #23
    //   822: new net/minecraft/world/effect/MobEffectInstance
    //   825: dup
    //   826: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   829: invokevirtual get : ()Ljava/lang/Object;
    //   832: checkcast net/minecraft/world/effect/MobEffect
    //   835: dload #12
    //   837: d2i
    //   838: iconst_0
    //   839: iconst_0
    //   840: iconst_0
    //   841: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   844: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   847: pop
    //   848: goto -> 871
    //   851: aload_0
    //   852: aload #7
    //   854: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   857: goto -> 871
    //   860: aload #7
    //   862: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   865: ldc 'cnt_x'
    //   867: dconst_0
    //   868: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   871: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #16	-> 0
    //   #17	-> 5
    //   #18	-> 6
    //   #19	-> 9
    //   #20	-> 12
    //   #21	-> 15
    //   #22	-> 18
    //   #23	-> 21
    //   #24	-> 24
    //   #25	-> 27
    //   #26	-> 30
    //   #27	-> 38
    //   #28	-> 48
    //   #29	-> 56
    //   #30	-> 82
    //   #32	-> 110
    //   #33	-> 136
    //   #34	-> 150
    //   #35	-> 158
    //   #36	-> 184
    //   #37	-> 209
    //   #38	-> 217
    //   #39	-> 243
    //   #41	-> 268
    //   #42	-> 294
    //   #45	-> 316
    //   #46	-> 342
    //   #47	-> 368
    //   #49	-> 389
    //   #50	-> 419
    //   #51	-> 441
    //   #52	-> 473
    //   #53	-> 484
    //   #54	-> 489
    //   #55	-> 496
    //   #56	-> 503
    //   #57	-> 554
    //   #58	-> 559
    //   #59	-> 562
    //   #61	-> 567
    //   #62	-> 591
    //   #63	-> 599
    //   #64	-> 620
    //   #65	-> 623
    //   #66	-> 631
    //   #67	-> 639
    //   #68	-> 644
    //   #69	-> 647
    //   #72	-> 652
    //   #73	-> 661
    //   #74	-> 677
    //   #75	-> 703
    //   #76	-> 730
    //   #77	-> 737
    //   #78	-> 763
    //   #80	-> 794
    //   #81	-> 820
    //   #84	-> 851
    //   #88	-> 860
    //   #91	-> 871
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   71	39	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   125	11	22	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   173	33	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   232	33	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   283	33	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   331	11	22	_livEnt11	Lnet/minecraft/world/entity/LivingEntity;
    //   357	32	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   404	8	22	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   518	17	23	_livEnt20	Lnet/minecraft/world/entity/LivingEntity;
    //   692	38	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   752	39	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   809	39	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	872	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	872	1	x	D
    //   0	872	3	y	D
    //   0	872	5	z	D
    //   0	872	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	863	8	tamamo_no_mae	Z
    //   12	860	9	logicStart	Z
    //   15	857	10	rnd	D
    //   18	854	12	tick	D
    //   21	851	14	lv	D
    //   24	848	16	distance	D
    //   27	845	18	skill_num	D
    //   30	842	20	level	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIAkurooOtakeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */