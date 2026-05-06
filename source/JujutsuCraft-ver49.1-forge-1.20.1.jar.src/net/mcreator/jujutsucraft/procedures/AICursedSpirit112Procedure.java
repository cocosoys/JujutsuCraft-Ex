package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpirit112Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: dconst_0
    //   10: dstore #9
    //   12: dconst_0
    //   13: dstore #11
    //   15: dconst_0
    //   16: dstore #13
    //   18: dconst_0
    //   19: dstore #15
    //   21: dconst_0
    //   22: dstore #17
    //   24: dconst_0
    //   25: dstore #19
    //   27: dconst_0
    //   28: dstore #21
    //   30: dconst_0
    //   31: dstore #23
    //   33: aload #7
    //   35: invokevirtual m_6084_ : ()Z
    //   38: ifeq -> 880
    //   41: aload_0
    //   42: dload_1
    //   43: dload_3
    //   44: dload #5
    //   46: aload #7
    //   48: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   51: aload #7
    //   53: instanceof net/minecraft/world/entity/LivingEntity
    //   56: ifeq -> 77
    //   59: aload #7
    //   61: checkcast net/minecraft/world/entity/LivingEntity
    //   64: astore #25
    //   66: aload #25
    //   68: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   71: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   74: ifne -> 125
    //   77: aload #7
    //   79: instanceof net/minecraft/world/entity/LivingEntity
    //   82: ifeq -> 125
    //   85: aload #7
    //   87: checkcast net/minecraft/world/entity/LivingEntity
    //   90: astore #26
    //   92: aload #26
    //   94: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   97: invokevirtual m_5776_ : ()Z
    //   100: ifne -> 125
    //   103: aload #26
    //   105: new net/minecraft/world/effect/MobEffectInstance
    //   108: dup
    //   109: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   112: ldc 2147483647
    //   114: bipush #9
    //   116: iconst_0
    //   117: iconst_0
    //   118: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   121: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   124: pop
    //   125: aload #7
    //   127: instanceof net/minecraft/world/entity/LivingEntity
    //   130: ifeq -> 151
    //   133: aload #7
    //   135: checkcast net/minecraft/world/entity/LivingEntity
    //   138: astore #25
    //   140: aload #25
    //   142: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   145: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   148: ifne -> 198
    //   151: aload #7
    //   153: instanceof net/minecraft/world/entity/LivingEntity
    //   156: ifeq -> 198
    //   159: aload #7
    //   161: checkcast net/minecraft/world/entity/LivingEntity
    //   164: astore #26
    //   166: aload #26
    //   168: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   171: invokevirtual m_5776_ : ()Z
    //   174: ifne -> 198
    //   177: aload #26
    //   179: new net/minecraft/world/effect/MobEffectInstance
    //   182: dup
    //   183: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   186: ldc 2147483647
    //   188: iconst_2
    //   189: iconst_0
    //   190: iconst_0
    //   191: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   194: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   197: pop
    //   198: aload #7
    //   200: instanceof net/minecraft/world/entity/Mob
    //   203: ifeq -> 221
    //   206: aload #7
    //   208: checkcast net/minecraft/world/entity/Mob
    //   211: astore #25
    //   213: aload #25
    //   215: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   218: goto -> 222
    //   221: aconst_null
    //   222: instanceof net/minecraft/world/entity/LivingEntity
    //   225: ifeq -> 869
    //   228: aload #7
    //   230: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   233: ldc 'cnt_target'
    //   235: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   238: ldc2_w 6.0
    //   241: dcmpl
    //   242: ifle -> 869
    //   245: aload #7
    //   247: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   250: ldc 'cnt_x'
    //   252: aload #7
    //   254: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   257: ldc 'cnt_x'
    //   259: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   262: dconst_1
    //   263: dadd
    //   264: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   267: aload #7
    //   269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   272: ldc 'cnt_x'
    //   274: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   277: ldc2_w 10.0
    //   280: dcmpl
    //   281: ifle -> 880
    //   284: aload #7
    //   286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   289: ldc 'skill'
    //   291: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   294: dconst_0
    //   295: dcmpl
    //   296: ifne -> 880
    //   299: aload #7
    //   301: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   304: ldc 'cnt_x'
    //   306: dconst_0
    //   307: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   310: aload #7
    //   312: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   315: aload_0
    //   316: aload #7
    //   318: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   321: dstore #15
    //   323: aload #7
    //   325: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   328: istore #8
    //   330: aload #7
    //   332: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   335: ifne -> 370
    //   338: invokestatic random : ()D
    //   341: ldc2_w 0.5
    //   344: dcmpg
    //   345: ifge -> 370
    //   348: dload #15
    //   350: ldc2_w 32.0
    //   353: dcmpg
    //   354: ifge -> 370
    //   357: dconst_1
    //   358: dstore #13
    //   360: ldc2_w 4705.0
    //   363: dstore #9
    //   365: ldc2_w 50.0
    //   368: dstore #11
    //   370: iload #8
    //   372: ifeq -> 664
    //   375: invokestatic random : ()D
    //   378: ldc2_w 0.75
    //   381: dcmpg
    //   382: ifge -> 416
    //   385: dload #15
    //   387: ldc2_w 8.0
    //   390: dcmpl
    //   391: ifle -> 416
    //   394: dload #15
    //   396: ldc2_w 32.0
    //   399: dcmpg
    //   400: ifge -> 416
    //   403: dconst_0
    //   404: dstore #13
    //   406: ldc2_w 4706.0
    //   409: dstore #9
    //   411: ldc2_w 25.0
    //   414: dstore #11
    //   416: invokestatic random : ()D
    //   419: ldc2_w 0.5
    //   422: dcmpg
    //   423: ifge -> 457
    //   426: dload #15
    //   428: ldc2_w 4.0
    //   431: dcmpl
    //   432: ifle -> 457
    //   435: dload #15
    //   437: ldc2_w 32.0
    //   440: dcmpg
    //   441: ifge -> 457
    //   444: dconst_0
    //   445: dstore #13
    //   447: ldc2_w 4707.0
    //   450: dstore #9
    //   452: ldc2_w 50.0
    //   455: dstore #11
    //   457: invokestatic random : ()D
    //   460: ldc2_w 0.25
    //   463: dcmpg
    //   464: ifge -> 489
    //   467: dload #15
    //   469: ldc2_w 32.0
    //   472: dcmpg
    //   473: ifge -> 489
    //   476: dconst_0
    //   477: dstore #13
    //   479: ldc2_w 4708.0
    //   482: dstore #9
    //   484: ldc2_w 200.0
    //   487: dstore #11
    //   489: invokestatic random : ()D
    //   492: ldc2_w 0.3
    //   495: dcmpg
    //   496: ifge -> 521
    //   499: dload #15
    //   501: ldc2_w 32.0
    //   504: dcmpg
    //   505: ifge -> 521
    //   508: dconst_0
    //   509: dstore #13
    //   511: ldc2_w 4709.0
    //   514: dstore #9
    //   516: ldc2_w 150.0
    //   519: dstore #11
    //   521: invokestatic random : ()D
    //   524: ldc2_w 0.3
    //   527: dcmpg
    //   528: ifge -> 553
    //   531: dload #15
    //   533: ldc2_w 12.0
    //   536: dcmpg
    //   537: ifge -> 553
    //   540: dconst_0
    //   541: dstore #13
    //   543: ldc2_w 4710.0
    //   546: dstore #9
    //   548: ldc2_w 50.0
    //   551: dstore #11
    //   553: aload #7
    //   555: instanceof net/minecraft/world/entity/LivingEntity
    //   558: ifeq -> 576
    //   561: aload #7
    //   563: checkcast net/minecraft/world/entity/LivingEntity
    //   566: astore #26
    //   568: aload #26
    //   570: invokevirtual m_21223_ : ()F
    //   573: goto -> 578
    //   576: ldc -1.0
    //   578: f2d
    //   579: aload #7
    //   581: instanceof net/minecraft/world/entity/LivingEntity
    //   584: ifeq -> 602
    //   587: aload #7
    //   589: checkcast net/minecraft/world/entity/LivingEntity
    //   592: astore #27
    //   594: aload #27
    //   596: invokevirtual m_21233_ : ()F
    //   599: goto -> 604
    //   602: ldc -1.0
    //   604: f2d
    //   605: ldc2_w 0.25
    //   608: dmul
    //   609: dcmpg
    //   610: ifgt -> 653
    //   613: aload #7
    //   615: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   618: ldc 'flag1'
    //   620: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   623: ifne -> 664
    //   626: aload #7
    //   628: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   631: ldc 'flag1'
    //   633: iconst_1
    //   634: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   637: dconst_0
    //   638: dstore #13
    //   640: ldc2_w 4715.0
    //   643: dstore #9
    //   645: ldc2_w 250.0
    //   648: dstore #11
    //   650: goto -> 664
    //   653: aload #7
    //   655: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   658: ldc 'flag1'
    //   660: iconst_0
    //   661: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   664: dload #9
    //   666: dconst_0
    //   667: dcmpl
    //   668: ifle -> 860
    //   671: aload #7
    //   673: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   676: ldc 'skill'
    //   678: dload #9
    //   680: invokestatic round : (D)J
    //   683: l2d
    //   684: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   687: dload #13
    //   689: dconst_0
    //   690: dcmpl
    //   691: ifle -> 750
    //   694: aload #7
    //   696: instanceof net/minecraft/world/entity/LivingEntity
    //   699: ifeq -> 747
    //   702: aload #7
    //   704: checkcast net/minecraft/world/entity/LivingEntity
    //   707: astore #26
    //   709: aload #26
    //   711: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   714: invokevirtual m_5776_ : ()Z
    //   717: ifne -> 747
    //   720: aload #26
    //   722: new net/minecraft/world/effect/MobEffectInstance
    //   725: dup
    //   726: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   729: invokevirtual get : ()Ljava/lang/Object;
    //   732: checkcast net/minecraft/world/effect/MobEffect
    //   735: ldc 2147483647
    //   737: iconst_0
    //   738: iconst_0
    //   739: iconst_0
    //   740: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   743: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   746: pop
    //   747: goto -> 804
    //   750: aload #7
    //   752: instanceof net/minecraft/world/entity/LivingEntity
    //   755: ifeq -> 804
    //   758: aload #7
    //   760: checkcast net/minecraft/world/entity/LivingEntity
    //   763: astore #26
    //   765: aload #26
    //   767: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   770: invokevirtual m_5776_ : ()Z
    //   773: ifne -> 804
    //   776: aload #26
    //   778: new net/minecraft/world/effect/MobEffectInstance
    //   781: dup
    //   782: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   785: invokevirtual get : ()Ljava/lang/Object;
    //   788: checkcast net/minecraft/world/effect/MobEffect
    //   791: dload #11
    //   793: d2i
    //   794: iconst_0
    //   795: iconst_0
    //   796: iconst_0
    //   797: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   800: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   803: pop
    //   804: aload #7
    //   806: instanceof net/minecraft/world/entity/LivingEntity
    //   809: ifeq -> 857
    //   812: aload #7
    //   814: checkcast net/minecraft/world/entity/LivingEntity
    //   817: astore #26
    //   819: aload #26
    //   821: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   824: invokevirtual m_5776_ : ()Z
    //   827: ifne -> 857
    //   830: aload #26
    //   832: new net/minecraft/world/effect/MobEffectInstance
    //   835: dup
    //   836: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   839: invokevirtual get : ()Ljava/lang/Object;
    //   842: checkcast net/minecraft/world/effect/MobEffect
    //   845: ldc 2147483647
    //   847: iconst_0
    //   848: iconst_0
    //   849: iconst_0
    //   850: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   853: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   856: pop
    //   857: goto -> 880
    //   860: aload_0
    //   861: aload #7
    //   863: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   866: goto -> 880
    //   869: aload #7
    //   871: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   874: ldc 'cnt_x'
    //   876: dconst_0
    //   877: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   880: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 5
    //   #16	-> 6
    //   #17	-> 9
    //   #18	-> 12
    //   #19	-> 15
    //   #20	-> 18
    //   #21	-> 21
    //   #22	-> 24
    //   #23	-> 27
    //   #24	-> 30
    //   #25	-> 33
    //   #26	-> 41
    //   #27	-> 51
    //   #28	-> 77
    //   #29	-> 103
    //   #31	-> 125
    //   #32	-> 151
    //   #33	-> 177
    //   #35	-> 198
    //   #36	-> 245
    //   #37	-> 267
    //   #38	-> 299
    //   #39	-> 310
    //   #40	-> 315
    //   #41	-> 323
    //   #42	-> 330
    //   #43	-> 338
    //   #44	-> 357
    //   #45	-> 360
    //   #46	-> 365
    //   #49	-> 370
    //   #50	-> 375
    //   #51	-> 403
    //   #52	-> 406
    //   #53	-> 411
    //   #55	-> 416
    //   #56	-> 444
    //   #57	-> 447
    //   #58	-> 452
    //   #60	-> 457
    //   #61	-> 476
    //   #62	-> 479
    //   #63	-> 484
    //   #65	-> 489
    //   #66	-> 508
    //   #67	-> 511
    //   #68	-> 516
    //   #70	-> 521
    //   #71	-> 540
    //   #72	-> 543
    //   #73	-> 548
    //   #75	-> 553
    //   #76	-> 613
    //   #77	-> 626
    //   #78	-> 637
    //   #79	-> 640
    //   #80	-> 645
    //   #83	-> 653
    //   #86	-> 664
    //   #87	-> 671
    //   #88	-> 687
    //   #89	-> 694
    //   #90	-> 720
    //   #92	-> 750
    //   #93	-> 776
    //   #95	-> 804
    //   #96	-> 830
    //   #98	-> 860
    //   #102	-> 869
    //   #105	-> 880
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   66	11	25	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   92	33	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   140	11	25	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   166	32	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   213	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   568	8	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   594	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   709	38	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   765	39	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   819	38	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	881	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	881	1	x	D
    //   0	881	3	y	D
    //   0	881	5	z	D
    //   0	881	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	872	8	logicStart	Z
    //   12	869	9	rnd	D
    //   15	866	11	tick	D
    //   18	863	13	level	D
    //   21	860	15	distance	D
    //   24	857	17	pitch	D
    //   27	854	19	pitch_cal	D
    //   30	851	21	yaw	D
    //   33	848	23	yaw_cal	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpirit112Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */