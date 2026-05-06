package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIYorozuProcedure {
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
    //   26: ifeq -> 851
    //   29: aload_0
    //   30: dload_1
    //   31: dload_3
    //   32: dload #5
    //   34: aload #7
    //   36: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   39: aload #7
    //   41: instanceof net/minecraft/world/entity/LivingEntity
    //   44: ifeq -> 77
    //   47: aload #7
    //   49: checkcast net/minecraft/world/entity/LivingEntity
    //   52: astore #18
    //   54: aload #18
    //   56: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSECT_ARMOR_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   59: invokevirtual get : ()Ljava/lang/Object;
    //   62: checkcast net/minecraft/world/effect/MobEffect
    //   65: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   68: ifeq -> 77
    //   71: aload_0
    //   72: aload #7
    //   74: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   77: aload #7
    //   79: instanceof net/minecraft/world/entity/LivingEntity
    //   82: ifeq -> 103
    //   85: aload #7
    //   87: checkcast net/minecraft/world/entity/LivingEntity
    //   90: astore #18
    //   92: aload #18
    //   94: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   97: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   100: ifne -> 151
    //   103: aload #7
    //   105: instanceof net/minecraft/world/entity/LivingEntity
    //   108: ifeq -> 151
    //   111: aload #7
    //   113: checkcast net/minecraft/world/entity/LivingEntity
    //   116: astore #19
    //   118: aload #19
    //   120: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   123: invokevirtual m_5776_ : ()Z
    //   126: ifne -> 151
    //   129: aload #19
    //   131: new net/minecraft/world/effect/MobEffectInstance
    //   134: dup
    //   135: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   138: ldc 2147483647
    //   140: bipush #19
    //   142: iconst_0
    //   143: iconst_0
    //   144: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   147: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   150: pop
    //   151: aload #7
    //   153: instanceof net/minecraft/world/entity/LivingEntity
    //   156: ifeq -> 177
    //   159: aload #7
    //   161: checkcast net/minecraft/world/entity/LivingEntity
    //   164: astore #18
    //   166: aload #18
    //   168: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   171: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   174: ifne -> 224
    //   177: aload #7
    //   179: instanceof net/minecraft/world/entity/LivingEntity
    //   182: ifeq -> 224
    //   185: aload #7
    //   187: checkcast net/minecraft/world/entity/LivingEntity
    //   190: astore #19
    //   192: aload #19
    //   194: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   197: invokevirtual m_5776_ : ()Z
    //   200: ifne -> 224
    //   203: aload #19
    //   205: new net/minecraft/world/effect/MobEffectInstance
    //   208: dup
    //   209: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   212: ldc 2147483647
    //   214: iconst_3
    //   215: iconst_0
    //   216: iconst_0
    //   217: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   220: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   223: pop
    //   224: aload #7
    //   226: instanceof net/minecraft/world/entity/Mob
    //   229: ifeq -> 247
    //   232: aload #7
    //   234: checkcast net/minecraft/world/entity/Mob
    //   237: astore #18
    //   239: aload #18
    //   241: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   244: goto -> 248
    //   247: aconst_null
    //   248: instanceof net/minecraft/world/entity/LivingEntity
    //   251: ifeq -> 840
    //   254: aload #7
    //   256: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   259: ldc 'cnt_x'
    //   261: aload #7
    //   263: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   266: ldc 'cnt_x'
    //   268: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   271: dconst_1
    //   272: dadd
    //   273: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   276: aload #7
    //   278: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   281: ldc 'cnt_x'
    //   283: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   286: ldc2_w 10.0
    //   289: dcmpl
    //   290: ifle -> 851
    //   293: aload #7
    //   295: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   298: ldc 'skill'
    //   300: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   303: dconst_0
    //   304: dcmpl
    //   305: ifne -> 851
    //   308: aload #7
    //   310: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   313: ldc 'cnt_x'
    //   315: dconst_0
    //   316: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   319: aload #7
    //   321: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   324: aload #7
    //   326: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   329: dstore #12
    //   331: dconst_0
    //   332: dstore #8
    //   334: dconst_0
    //   335: dstore #14
    //   337: dconst_0
    //   338: dstore #10
    //   340: aload #7
    //   342: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   345: ifeq -> 585
    //   348: aload #7
    //   350: instanceof net/minecraft/world/entity/LivingEntity
    //   353: ifeq -> 380
    //   356: aload #7
    //   358: checkcast net/minecraft/world/entity/LivingEntity
    //   361: astore #19
    //   363: aload #19
    //   365: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSECT_ARMOR_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   368: invokevirtual get : ()Ljava/lang/Object;
    //   371: checkcast net/minecraft/world/effect/MobEffect
    //   374: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   377: ifne -> 410
    //   380: aload #7
    //   382: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   385: ldc 'cnt_target'
    //   387: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   390: ldc2_w 200.0
    //   393: dcmpl
    //   394: ifle -> 410
    //   397: dconst_0
    //   398: dstore #14
    //   400: ldc2_w 14.0
    //   403: dstore #8
    //   405: ldc2_w 20.0
    //   408: dstore #10
    //   410: aload_0
    //   411: aload #7
    //   413: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   416: ifne -> 502
    //   419: aload #7
    //   421: instanceof net/minecraft/world/entity/LivingEntity
    //   424: ifeq -> 442
    //   427: aload #7
    //   429: checkcast net/minecraft/world/entity/LivingEntity
    //   432: astore #19
    //   434: aload #19
    //   436: invokevirtual m_21223_ : ()F
    //   439: goto -> 444
    //   442: ldc -1.0
    //   444: f2d
    //   445: aload #7
    //   447: instanceof net/minecraft/world/entity/LivingEntity
    //   450: ifeq -> 468
    //   453: aload #7
    //   455: checkcast net/minecraft/world/entity/LivingEntity
    //   458: astore #20
    //   460: aload #20
    //   462: invokevirtual m_21233_ : ()F
    //   465: goto -> 470
    //   468: ldc -1.0
    //   470: f2d
    //   471: ldc2_w 0.5
    //   474: dmul
    //   475: dcmpg
    //   476: ifge -> 502
    //   479: invokestatic random : ()D
    //   482: ldc2_w 0.5
    //   485: dcmpg
    //   486: ifge -> 502
    //   489: dconst_0
    //   490: dstore #14
    //   492: ldc2_w 15.0
    //   495: dstore #8
    //   497: ldc2_w 20.0
    //   500: dstore #10
    //   502: invokestatic random : ()D
    //   505: ldc2_w 0.25
    //   508: dcmpg
    //   509: ifge -> 585
    //   512: aload_0
    //   513: aload #7
    //   515: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   518: ifne -> 537
    //   521: dconst_0
    //   522: dstore #14
    //   524: ldc2_w 12.0
    //   527: dstore #8
    //   529: ldc2_w 20.0
    //   532: dstore #10
    //   534: goto -> 585
    //   537: dload #12
    //   539: ldc2_w 6.0
    //   542: dcmpl
    //   543: ifle -> 585
    //   546: invokestatic random : ()D
    //   549: ldc2_w 0.5
    //   552: dcmpg
    //   553: ifge -> 572
    //   556: dconst_0
    //   557: dstore #14
    //   559: ldc2_w 8.0
    //   562: dstore #8
    //   564: ldc2_w 10.0
    //   567: dstore #10
    //   569: goto -> 585
    //   572: dconst_0
    //   573: dstore #14
    //   575: ldc2_w 9.0
    //   578: dstore #8
    //   580: ldc2_w 25.0
    //   583: dstore #10
    //   585: aload_0
    //   586: dload_1
    //   587: dload_3
    //   588: dload #5
    //   590: aload #7
    //   592: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   595: ifne -> 621
    //   598: aload_0
    //   599: dload_1
    //   600: dload_3
    //   601: dload #5
    //   603: aload #7
    //   605: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   608: ifne -> 634
    //   611: invokestatic random : ()D
    //   614: ldc2_w 0.1
    //   617: dcmpg
    //   618: ifge -> 634
    //   621: dconst_0
    //   622: dstore #14
    //   624: ldc2_w 20.0
    //   627: dstore #8
    //   629: ldc2_w 20.0
    //   632: dstore #10
    //   634: dload #8
    //   636: dconst_0
    //   637: dcmpl
    //   638: ifle -> 831
    //   641: aload #7
    //   643: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   646: ldc 'skill'
    //   648: ldc2_w 3900.0
    //   651: dload #8
    //   653: dadd
    //   654: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   657: dload #14
    //   659: dconst_0
    //   660: dcmpl
    //   661: ifle -> 721
    //   664: aload #7
    //   666: instanceof net/minecraft/world/entity/LivingEntity
    //   669: ifeq -> 718
    //   672: aload #7
    //   674: checkcast net/minecraft/world/entity/LivingEntity
    //   677: astore #19
    //   679: aload #19
    //   681: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   684: invokevirtual m_5776_ : ()Z
    //   687: ifne -> 718
    //   690: aload #19
    //   692: new net/minecraft/world/effect/MobEffectInstance
    //   695: dup
    //   696: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   699: invokevirtual get : ()Ljava/lang/Object;
    //   702: checkcast net/minecraft/world/effect/MobEffect
    //   705: dload #10
    //   707: d2i
    //   708: iconst_0
    //   709: iconst_0
    //   710: iconst_0
    //   711: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   714: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   717: pop
    //   718: goto -> 775
    //   721: aload #7
    //   723: instanceof net/minecraft/world/entity/LivingEntity
    //   726: ifeq -> 775
    //   729: aload #7
    //   731: checkcast net/minecraft/world/entity/LivingEntity
    //   734: astore #19
    //   736: aload #19
    //   738: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   741: invokevirtual m_5776_ : ()Z
    //   744: ifne -> 775
    //   747: aload #19
    //   749: new net/minecraft/world/effect/MobEffectInstance
    //   752: dup
    //   753: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   756: invokevirtual get : ()Ljava/lang/Object;
    //   759: checkcast net/minecraft/world/effect/MobEffect
    //   762: dload #10
    //   764: d2i
    //   765: iconst_0
    //   766: iconst_0
    //   767: iconst_0
    //   768: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   771: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   774: pop
    //   775: aload #7
    //   777: instanceof net/minecraft/world/entity/LivingEntity
    //   780: ifeq -> 828
    //   783: aload #7
    //   785: checkcast net/minecraft/world/entity/LivingEntity
    //   788: astore #19
    //   790: aload #19
    //   792: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   795: invokevirtual m_5776_ : ()Z
    //   798: ifne -> 828
    //   801: aload #19
    //   803: new net/minecraft/world/effect/MobEffectInstance
    //   806: dup
    //   807: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   810: invokevirtual get : ()Ljava/lang/Object;
    //   813: checkcast net/minecraft/world/effect/MobEffect
    //   816: ldc 2147483647
    //   818: iconst_0
    //   819: iconst_0
    //   820: iconst_0
    //   821: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   824: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   827: pop
    //   828: goto -> 851
    //   831: aload_0
    //   832: aload #7
    //   834: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   837: goto -> 851
    //   840: aload #7
    //   842: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   845: ldc 'cnt_x'
    //   847: dconst_0
    //   848: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   851: return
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
    //   #22	-> 29
    //   #23	-> 39
    //   #24	-> 71
    //   #26	-> 77
    //   #27	-> 103
    //   #28	-> 129
    //   #30	-> 151
    //   #31	-> 177
    //   #32	-> 203
    //   #34	-> 224
    //   #35	-> 254
    //   #36	-> 276
    //   #37	-> 308
    //   #38	-> 319
    //   #39	-> 324
    //   #40	-> 331
    //   #41	-> 334
    //   #42	-> 337
    //   #43	-> 340
    //   #44	-> 348
    //   #45	-> 380
    //   #46	-> 397
    //   #47	-> 400
    //   #48	-> 405
    //   #51	-> 410
    //   #52	-> 419
    //   #53	-> 479
    //   #54	-> 489
    //   #55	-> 492
    //   #56	-> 497
    //   #60	-> 502
    //   #61	-> 512
    //   #62	-> 521
    //   #63	-> 524
    //   #64	-> 529
    //   #66	-> 537
    //   #67	-> 546
    //   #68	-> 556
    //   #69	-> 559
    //   #70	-> 564
    //   #72	-> 572
    //   #73	-> 575
    //   #74	-> 580
    //   #80	-> 585
    //   #81	-> 621
    //   #82	-> 624
    //   #83	-> 629
    //   #85	-> 634
    //   #86	-> 641
    //   #87	-> 657
    //   #88	-> 664
    //   #89	-> 690
    //   #91	-> 721
    //   #92	-> 747
    //   #94	-> 775
    //   #95	-> 801
    //   #97	-> 831
    //   #101	-> 840
    //   #104	-> 851
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   54	23	18	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   92	11	18	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   118	33	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   166	11	18	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   192	32	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   239	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   363	17	19	_livEnt13	Lnet/minecraft/world/entity/LivingEntity;
    //   434	8	19	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   460	8	20	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   679	39	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   736	39	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   790	38	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	852	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	852	1	x	D
    //   0	852	3	y	D
    //   0	852	5	z	D
    //   0	852	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	843	8	rnd	D
    //   12	840	10	tick	D
    //   15	837	12	distance	D
    //   18	834	14	level	D
    //   21	831	16	NUM2	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIYorozuProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */