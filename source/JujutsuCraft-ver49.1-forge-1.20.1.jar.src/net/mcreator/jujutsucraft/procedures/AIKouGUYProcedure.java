package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIKouGUYProcedure {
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
    //   21: aload #7
    //   23: invokevirtual m_6084_ : ()Z
    //   26: ifeq -> 909
    //   29: aload_0
    //   30: dload_1
    //   31: dload_3
    //   32: dload #5
    //   34: aload #7
    //   36: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   39: aload #7
    //   41: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade29Entity
    //   44: ifeq -> 53
    //   47: aload_0
    //   48: aload #7
    //   50: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   53: aload #7
    //   55: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade22Entity
    //   58: ifeq -> 74
    //   61: ldc2_w 8.0
    //   64: dstore #14
    //   66: ldc2_w 2.0
    //   69: dstore #8
    //   71: goto -> 310
    //   74: aload #7
    //   76: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade26Entity
    //   79: ifne -> 90
    //   82: aload #7
    //   84: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade213Entity
    //   87: ifeq -> 101
    //   90: ldc2_w 7.0
    //   93: dstore #14
    //   95: dconst_1
    //   96: dstore #8
    //   98: goto -> 310
    //   101: aload #7
    //   103: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade21Entity
    //   106: ifne -> 181
    //   109: aload #7
    //   111: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade23Entity
    //   114: ifne -> 181
    //   117: aload #7
    //   119: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade24Entity
    //   122: ifne -> 181
    //   125: aload #7
    //   127: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade25Entity
    //   130: ifne -> 181
    //   133: aload #7
    //   135: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade28Entity
    //   138: ifne -> 181
    //   141: aload #7
    //   143: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade29Entity
    //   146: ifne -> 181
    //   149: aload #7
    //   151: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade212Entity
    //   154: ifne -> 181
    //   157: aload #7
    //   159: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade214Entity
    //   162: ifne -> 181
    //   165: aload #7
    //   167: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade215Entity
    //   170: ifne -> 181
    //   173: aload #7
    //   175: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade217Entity
    //   178: ifeq -> 192
    //   181: ldc2_w 6.0
    //   184: dstore #14
    //   186: dconst_1
    //   187: dstore #8
    //   189: goto -> 310
    //   192: aload #7
    //   194: instanceof net/minecraft/world/entity/LivingEntity
    //   197: ifeq -> 246
    //   200: aload #7
    //   202: checkcast net/minecraft/world/entity/LivingEntity
    //   205: astore #18
    //   207: aload #18
    //   209: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   212: invokevirtual m_5776_ : ()Z
    //   215: ifne -> 246
    //   218: aload #18
    //   220: new net/minecraft/world/effect/MobEffectInstance
    //   223: dup
    //   224: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   227: invokevirtual get : ()Ljava/lang/Object;
    //   230: checkcast net/minecraft/world/effect/MobEffect
    //   233: bipush #10
    //   235: bipush #10
    //   237: iconst_0
    //   238: iconst_0
    //   239: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   242: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   245: pop
    //   246: aload #7
    //   248: instanceof net/minecraft/world/entity/LivingEntity
    //   251: ifeq -> 278
    //   254: aload #7
    //   256: checkcast net/minecraft/world/entity/LivingEntity
    //   259: astore #18
    //   261: aload #18
    //   263: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   266: invokevirtual get : ()Ljava/lang/Object;
    //   269: checkcast net/minecraft/world/effect/MobEffect
    //   272: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   275: ifne -> 302
    //   278: aload #7
    //   280: instanceof net/minecraft/world/entity/LivingEntity
    //   283: ifeq -> 302
    //   286: aload #7
    //   288: checkcast net/minecraft/world/entity/LivingEntity
    //   291: astore #19
    //   293: aload #19
    //   295: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   298: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   301: pop
    //   302: ldc2_w 5.0
    //   305: dstore #14
    //   307: dconst_1
    //   308: dstore #8
    //   310: aload #7
    //   312: instanceof net/minecraft/world/entity/LivingEntity
    //   315: ifeq -> 336
    //   318: aload #7
    //   320: checkcast net/minecraft/world/entity/LivingEntity
    //   323: astore #18
    //   325: aload #18
    //   327: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   330: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   333: ifne -> 385
    //   336: aload #7
    //   338: instanceof net/minecraft/world/entity/LivingEntity
    //   341: ifeq -> 385
    //   344: aload #7
    //   346: checkcast net/minecraft/world/entity/LivingEntity
    //   349: astore #19
    //   351: aload #19
    //   353: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   356: invokevirtual m_5776_ : ()Z
    //   359: ifne -> 385
    //   362: aload #19
    //   364: new net/minecraft/world/effect/MobEffectInstance
    //   367: dup
    //   368: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   371: ldc 2147483647
    //   373: dload #14
    //   375: d2i
    //   376: iconst_0
    //   377: iconst_0
    //   378: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   381: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   384: pop
    //   385: aload #7
    //   387: instanceof net/minecraft/world/entity/LivingEntity
    //   390: ifeq -> 411
    //   393: aload #7
    //   395: checkcast net/minecraft/world/entity/LivingEntity
    //   398: astore #18
    //   400: aload #18
    //   402: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   405: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   408: ifne -> 460
    //   411: aload #7
    //   413: instanceof net/minecraft/world/entity/LivingEntity
    //   416: ifeq -> 460
    //   419: aload #7
    //   421: checkcast net/minecraft/world/entity/LivingEntity
    //   424: astore #19
    //   426: aload #19
    //   428: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   431: invokevirtual m_5776_ : ()Z
    //   434: ifne -> 460
    //   437: aload #19
    //   439: new net/minecraft/world/effect/MobEffectInstance
    //   442: dup
    //   443: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   446: ldc 2147483647
    //   448: dload #8
    //   450: d2i
    //   451: iconst_0
    //   452: iconst_0
    //   453: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   456: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   459: pop
    //   460: aload #7
    //   462: instanceof net/minecraft/world/entity/Mob
    //   465: ifeq -> 483
    //   468: aload #7
    //   470: checkcast net/minecraft/world/entity/Mob
    //   473: astore #18
    //   475: aload #18
    //   477: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   480: goto -> 484
    //   483: aconst_null
    //   484: instanceof net/minecraft/world/entity/LivingEntity
    //   487: ifeq -> 898
    //   490: aload #7
    //   492: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   495: ldc 'cnt_x'
    //   497: aload #7
    //   499: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   502: ldc 'cnt_x'
    //   504: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   507: dconst_1
    //   508: dadd
    //   509: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   512: aload #7
    //   514: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   517: ldc 'cnt_x'
    //   519: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   522: ldc2_w 10.0
    //   525: dcmpl
    //   526: ifle -> 909
    //   529: aload #7
    //   531: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   534: ldc 'skill'
    //   536: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   539: dconst_0
    //   540: dcmpl
    //   541: ifne -> 909
    //   544: aload #7
    //   546: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   549: ldc 'cnt_x'
    //   551: dconst_0
    //   552: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   555: aload #7
    //   557: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   560: aload #7
    //   562: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade26Entity
    //   565: ifeq -> 650
    //   568: aload #7
    //   570: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   573: dstore #10
    //   575: aload #7
    //   577: instanceof net/minecraft/world/entity/LivingEntity
    //   580: ifeq -> 607
    //   583: aload #7
    //   585: checkcast net/minecraft/world/entity/LivingEntity
    //   588: astore #19
    //   590: aload #19
    //   592: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   595: invokevirtual get : ()Ljava/lang/Object;
    //   598: checkcast net/minecraft/world/effect/MobEffect
    //   601: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   604: ifne -> 650
    //   607: dload #10
    //   609: ldc2_w 32.0
    //   612: dcmpg
    //   613: ifge -> 650
    //   616: invokestatic random : ()D
    //   619: ldc2_w 0.5
    //   622: dcmpg
    //   623: ifge -> 650
    //   626: aload #7
    //   628: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   631: ldc 'skill'
    //   633: ldc 1615.0
    //   635: invokestatic round : (F)I
    //   638: i2d
    //   639: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   642: dconst_1
    //   643: dstore #12
    //   645: ldc2_w 150.0
    //   648: dstore #16
    //   650: aload #7
    //   652: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   655: ldc 'skill'
    //   657: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   660: dconst_0
    //   661: dcmpl
    //   662: ifeq -> 889
    //   665: dload #12
    //   667: dconst_0
    //   668: dcmpl
    //   669: ifle -> 707
    //   672: aload #7
    //   674: instanceof net/minecraft/world/entity/LivingEntity
    //   677: ifeq -> 715
    //   680: aload #7
    //   682: checkcast net/minecraft/world/entity/LivingEntity
    //   685: astore #19
    //   687: aload #19
    //   689: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   692: invokevirtual get : ()Ljava/lang/Object;
    //   695: checkcast net/minecraft/world/effect/MobEffect
    //   698: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   701: ifne -> 889
    //   704: goto -> 715
    //   707: aload #7
    //   709: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   712: ifeq -> 889
    //   715: aload #7
    //   717: instanceof net/minecraft/world/entity/LivingEntity
    //   720: ifeq -> 768
    //   723: aload #7
    //   725: checkcast net/minecraft/world/entity/LivingEntity
    //   728: astore #20
    //   730: aload #20
    //   732: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   735: invokevirtual m_5776_ : ()Z
    //   738: ifne -> 768
    //   741: aload #20
    //   743: new net/minecraft/world/effect/MobEffectInstance
    //   746: dup
    //   747: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   750: invokevirtual get : ()Ljava/lang/Object;
    //   753: checkcast net/minecraft/world/effect/MobEffect
    //   756: ldc 2147483647
    //   758: iconst_0
    //   759: iconst_0
    //   760: iconst_0
    //   761: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   764: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   767: pop
    //   768: dload #12
    //   770: dconst_0
    //   771: dcmpl
    //   772: ifle -> 832
    //   775: aload #7
    //   777: instanceof net/minecraft/world/entity/LivingEntity
    //   780: ifeq -> 829
    //   783: aload #7
    //   785: checkcast net/minecraft/world/entity/LivingEntity
    //   788: astore #20
    //   790: aload #20
    //   792: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   795: invokevirtual m_5776_ : ()Z
    //   798: ifne -> 829
    //   801: aload #20
    //   803: new net/minecraft/world/effect/MobEffectInstance
    //   806: dup
    //   807: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   810: invokevirtual get : ()Ljava/lang/Object;
    //   813: checkcast net/minecraft/world/effect/MobEffect
    //   816: dload #16
    //   818: d2i
    //   819: iconst_0
    //   820: iconst_0
    //   821: iconst_0
    //   822: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   825: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   828: pop
    //   829: goto -> 909
    //   832: aload #7
    //   834: instanceof net/minecraft/world/entity/LivingEntity
    //   837: ifeq -> 886
    //   840: aload #7
    //   842: checkcast net/minecraft/world/entity/LivingEntity
    //   845: astore #20
    //   847: aload #20
    //   849: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   852: invokevirtual m_5776_ : ()Z
    //   855: ifne -> 886
    //   858: aload #20
    //   860: new net/minecraft/world/effect/MobEffectInstance
    //   863: dup
    //   864: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   867: invokevirtual get : ()Ljava/lang/Object;
    //   870: checkcast net/minecraft/world/effect/MobEffect
    //   873: dload #16
    //   875: d2i
    //   876: iconst_0
    //   877: iconst_0
    //   878: iconst_0
    //   879: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   882: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   885: pop
    //   886: goto -> 909
    //   889: aload_0
    //   890: aload #7
    //   892: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   895: goto -> 909
    //   898: aload #7
    //   900: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   903: ldc 'cnt_x'
    //   905: dconst_0
    //   906: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   909: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #27	-> 0
    //   #28	-> 5
    //   #29	-> 6
    //   #30	-> 9
    //   #31	-> 12
    //   #32	-> 15
    //   #33	-> 18
    //   #34	-> 21
    //   #35	-> 29
    //   #36	-> 39
    //   #37	-> 47
    //   #39	-> 53
    //   #40	-> 61
    //   #41	-> 66
    //   #42	-> 74
    //   #43	-> 90
    //   #44	-> 95
    //   #45	-> 101
    //   #48	-> 181
    //   #49	-> 186
    //   #51	-> 192
    //   #52	-> 218
    //   #53	-> 246
    //   #54	-> 278
    //   #55	-> 293
    //   #57	-> 302
    //   #58	-> 307
    //   #60	-> 310
    //   #61	-> 336
    //   #62	-> 362
    //   #64	-> 385
    //   #65	-> 411
    //   #66	-> 437
    //   #68	-> 460
    //   #69	-> 490
    //   #70	-> 512
    //   #71	-> 544
    //   #72	-> 555
    //   #73	-> 560
    //   #74	-> 568
    //   #75	-> 575
    //   #76	-> 607
    //   #77	-> 626
    //   #78	-> 642
    //   #79	-> 645
    //   #83	-> 650
    //   #84	-> 680
    //   #85	-> 715
    //   #86	-> 741
    //   #87	-> 768
    //   #88	-> 775
    //   #89	-> 801
    //   #91	-> 832
    //   #92	-> 858
    //   #95	-> 889
    //   #99	-> 898
    //   #102	-> 909
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   207	39	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   261	17	18	_livEnt16	Lnet/minecraft/world/entity/LivingEntity;
    //   293	9	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   325	11	18	_livEnt18	Lnet/minecraft/world/entity/LivingEntity;
    //   351	34	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   400	11	18	_livEnt20	Lnet/minecraft/world/entity/LivingEntity;
    //   426	34	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   475	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   590	17	19	_livEnt30	Lnet/minecraft/world/entity/LivingEntity;
    //   687	20	19	_livEnt33	Lnet/minecraft/world/entity/LivingEntity;
    //   730	38	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   790	39	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   847	39	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	910	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	910	1	x	D
    //   0	910	3	y	D
    //   0	910	5	z	D
    //   0	910	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	901	8	lv_resistance	D
    //   12	898	10	distance	D
    //   15	895	12	level	D
    //   18	892	14	lv_strength	D
    //   21	889	16	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIKouGUYProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */