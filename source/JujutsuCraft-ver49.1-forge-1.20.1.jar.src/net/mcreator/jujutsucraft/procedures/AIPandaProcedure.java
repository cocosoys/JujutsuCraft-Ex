package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIPandaProcedure {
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
    //   26: ifeq -> 876
    //   29: aload_0
    //   30: dload_1
    //   31: dload_3
    //   32: dload #5
    //   34: aload #7
    //   36: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   39: aload #7
    //   41: instanceof net/mcreator/jujutsucraft/entity/PandaNormalEntity
    //   44: ifeq -> 74
    //   47: aload #7
    //   49: checkcast net/mcreator/jujutsucraft/entity/PandaNormalEntity
    //   52: astore #18
    //   54: aload #18
    //   56: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   59: getstatic net/mcreator/jujutsucraft/entity/PandaNormalEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   62: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   65: checkcast java/lang/Integer
    //   68: invokevirtual intValue : ()I
    //   71: goto -> 75
    //   74: iconst_0
    //   75: iconst_1
    //   76: if_icmpne -> 87
    //   79: ldc2_w 8.0
    //   82: dstore #10
    //   84: goto -> 92
    //   87: ldc2_w 6.0
    //   90: dstore #10
    //   92: aload #7
    //   94: instanceof net/minecraft/world/entity/LivingEntity
    //   97: ifeq -> 118
    //   100: aload #7
    //   102: checkcast net/minecraft/world/entity/LivingEntity
    //   105: astore #18
    //   107: aload #18
    //   109: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   112: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   115: ifne -> 167
    //   118: aload #7
    //   120: instanceof net/minecraft/world/entity/LivingEntity
    //   123: ifeq -> 167
    //   126: aload #7
    //   128: checkcast net/minecraft/world/entity/LivingEntity
    //   131: astore #19
    //   133: aload #19
    //   135: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   138: invokevirtual m_5776_ : ()Z
    //   141: ifne -> 167
    //   144: aload #19
    //   146: new net/minecraft/world/effect/MobEffectInstance
    //   149: dup
    //   150: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   153: ldc 2147483647
    //   155: dload #10
    //   157: d2i
    //   158: iconst_0
    //   159: iconst_0
    //   160: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   163: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   166: pop
    //   167: aload #7
    //   169: instanceof net/minecraft/world/entity/LivingEntity
    //   172: ifeq -> 193
    //   175: aload #7
    //   177: checkcast net/minecraft/world/entity/LivingEntity
    //   180: astore #18
    //   182: aload #18
    //   184: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   187: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   190: ifne -> 240
    //   193: aload #7
    //   195: instanceof net/minecraft/world/entity/LivingEntity
    //   198: ifeq -> 240
    //   201: aload #7
    //   203: checkcast net/minecraft/world/entity/LivingEntity
    //   206: astore #19
    //   208: aload #19
    //   210: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   213: invokevirtual m_5776_ : ()Z
    //   216: ifne -> 240
    //   219: aload #19
    //   221: new net/minecraft/world/effect/MobEffectInstance
    //   224: dup
    //   225: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   228: ldc 2147483647
    //   230: iconst_2
    //   231: iconst_0
    //   232: iconst_0
    //   233: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   236: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   239: pop
    //   240: aload #7
    //   242: instanceof net/minecraft/world/entity/Mob
    //   245: ifeq -> 263
    //   248: aload #7
    //   250: checkcast net/minecraft/world/entity/Mob
    //   253: astore #18
    //   255: aload #18
    //   257: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   260: goto -> 264
    //   263: aconst_null
    //   264: instanceof net/minecraft/world/entity/LivingEntity
    //   267: ifeq -> 865
    //   270: aload #7
    //   272: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   275: ldc 'cnt_x'
    //   277: aload #7
    //   279: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   282: ldc 'cnt_x'
    //   284: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   287: dconst_1
    //   288: dadd
    //   289: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   292: aload #7
    //   294: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   297: ldc 'cnt_x'
    //   299: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   302: ldc2_w 10.0
    //   305: dcmpl
    //   306: ifle -> 876
    //   309: aload #7
    //   311: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   314: ldc 'skill'
    //   316: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   319: dconst_0
    //   320: dcmpl
    //   321: ifne -> 876
    //   324: aload #7
    //   326: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   329: ldc 'cnt_x'
    //   331: dconst_0
    //   332: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   335: aload #7
    //   337: instanceof net/mcreator/jujutsucraft/entity/PandaNormalEntity
    //   340: ifeq -> 370
    //   343: aload #7
    //   345: checkcast net/mcreator/jujutsucraft/entity/PandaNormalEntity
    //   348: astore #19
    //   350: aload #19
    //   352: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   355: getstatic net/mcreator/jujutsucraft/entity/PandaNormalEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   358: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   361: checkcast java/lang/Integer
    //   364: invokevirtual intValue : ()I
    //   367: goto -> 371
    //   370: iconst_0
    //   371: ifne -> 555
    //   374: aload #7
    //   376: instanceof net/minecraft/world/entity/LivingEntity
    //   379: ifeq -> 397
    //   382: aload #7
    //   384: checkcast net/minecraft/world/entity/LivingEntity
    //   387: astore #20
    //   389: aload #20
    //   391: invokevirtual m_21223_ : ()F
    //   394: goto -> 399
    //   397: ldc -1.0
    //   399: f2d
    //   400: aload #7
    //   402: instanceof net/minecraft/world/entity/LivingEntity
    //   405: ifeq -> 423
    //   408: aload #7
    //   410: checkcast net/minecraft/world/entity/LivingEntity
    //   413: astore #21
    //   415: aload #21
    //   417: invokevirtual m_21233_ : ()F
    //   420: goto -> 425
    //   423: ldc -1.0
    //   425: f2d
    //   426: ldc2_w 0.5
    //   429: dmul
    //   430: dcmpg
    //   431: ifge -> 555
    //   434: aload #7
    //   436: instanceof net/mcreator/jujutsucraft/entity/PandaNormalEntity
    //   439: ifeq -> 464
    //   442: aload #7
    //   444: checkcast net/mcreator/jujutsucraft/entity/PandaNormalEntity
    //   447: astore #22
    //   449: aload #22
    //   451: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   454: getstatic net/mcreator/jujutsucraft/entity/PandaNormalEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   457: iconst_1
    //   458: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   461: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   464: aload #7
    //   466: instanceof net/mcreator/jujutsucraft/entity/PandaNormalEntity
    //   469: ifeq -> 486
    //   472: aload #7
    //   474: checkcast net/mcreator/jujutsucraft/entity/PandaNormalEntity
    //   477: astore #22
    //   479: aload #22
    //   481: ldc 'panda_gorilla'
    //   483: invokevirtual setTexture : (Ljava/lang/String;)V
    //   486: aload #7
    //   488: instanceof net/minecraft/world/entity/LivingEntity
    //   491: ifeq -> 531
    //   494: aload #7
    //   496: checkcast net/minecraft/world/entity/LivingEntity
    //   499: astore #22
    //   501: aload #22
    //   503: aload #7
    //   505: instanceof net/minecraft/world/entity/LivingEntity
    //   508: ifeq -> 526
    //   511: aload #7
    //   513: checkcast net/minecraft/world/entity/LivingEntity
    //   516: astore #23
    //   518: aload #23
    //   520: invokevirtual m_21233_ : ()F
    //   523: goto -> 528
    //   526: ldc -1.0
    //   528: invokevirtual m_21153_ : (F)V
    //   531: aload #7
    //   533: instanceof net/minecraft/world/entity/LivingEntity
    //   536: ifeq -> 555
    //   539: aload #7
    //   541: checkcast net/minecraft/world/entity/LivingEntity
    //   544: astore #22
    //   546: aload #22
    //   548: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   551: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   554: pop
    //   555: aload #7
    //   557: instanceof net/minecraft/world/entity/LivingEntity
    //   560: ifeq -> 587
    //   563: aload #7
    //   565: checkcast net/minecraft/world/entity/LivingEntity
    //   568: astore #19
    //   570: aload #19
    //   572: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   575: invokevirtual get : ()Ljava/lang/Object;
    //   578: checkcast net/minecraft/world/effect/MobEffect
    //   581: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   584: ifne -> 658
    //   587: aload #7
    //   589: instanceof net/mcreator/jujutsucraft/entity/PandaNormalEntity
    //   592: ifeq -> 622
    //   595: aload #7
    //   597: checkcast net/mcreator/jujutsucraft/entity/PandaNormalEntity
    //   600: astore #20
    //   602: aload #20
    //   604: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   607: getstatic net/mcreator/jujutsucraft/entity/PandaNormalEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   610: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   613: checkcast java/lang/Integer
    //   616: invokevirtual intValue : ()I
    //   619: goto -> 623
    //   622: iconst_0
    //   623: ifle -> 658
    //   626: dload #12
    //   628: ldc2_w 6.0
    //   631: dcmpg
    //   632: ifge -> 658
    //   635: invokestatic random : ()D
    //   638: ldc2_w 0.15
    //   641: dcmpg
    //   642: ifge -> 658
    //   645: ldc2_w 1606.0
    //   648: dstore #8
    //   650: dconst_1
    //   651: dstore #14
    //   653: ldc2_w 50.0
    //   656: dstore #16
    //   658: dload #8
    //   660: dconst_0
    //   661: dcmpl
    //   662: ifle -> 856
    //   665: aload #7
    //   667: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   670: aload #7
    //   672: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   675: ldc 'skill'
    //   677: dload #8
    //   679: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   682: aload #7
    //   684: instanceof net/minecraft/world/entity/LivingEntity
    //   687: ifeq -> 735
    //   690: aload #7
    //   692: checkcast net/minecraft/world/entity/LivingEntity
    //   695: astore #19
    //   697: aload #19
    //   699: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   702: invokevirtual m_5776_ : ()Z
    //   705: ifne -> 735
    //   708: aload #19
    //   710: new net/minecraft/world/effect/MobEffectInstance
    //   713: dup
    //   714: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   717: invokevirtual get : ()Ljava/lang/Object;
    //   720: checkcast net/minecraft/world/effect/MobEffect
    //   723: ldc 2147483647
    //   725: iconst_0
    //   726: iconst_0
    //   727: iconst_0
    //   728: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   731: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   734: pop
    //   735: dload #14
    //   737: dconst_0
    //   738: dcmpl
    //   739: ifle -> 799
    //   742: aload #7
    //   744: instanceof net/minecraft/world/entity/LivingEntity
    //   747: ifeq -> 796
    //   750: aload #7
    //   752: checkcast net/minecraft/world/entity/LivingEntity
    //   755: astore #19
    //   757: aload #19
    //   759: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   762: invokevirtual m_5776_ : ()Z
    //   765: ifne -> 796
    //   768: aload #19
    //   770: new net/minecraft/world/effect/MobEffectInstance
    //   773: dup
    //   774: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   777: invokevirtual get : ()Ljava/lang/Object;
    //   780: checkcast net/minecraft/world/effect/MobEffect
    //   783: dload #16
    //   785: d2i
    //   786: iconst_0
    //   787: iconst_0
    //   788: iconst_0
    //   789: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   792: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   795: pop
    //   796: goto -> 876
    //   799: aload #7
    //   801: instanceof net/minecraft/world/entity/LivingEntity
    //   804: ifeq -> 853
    //   807: aload #7
    //   809: checkcast net/minecraft/world/entity/LivingEntity
    //   812: astore #19
    //   814: aload #19
    //   816: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   819: invokevirtual m_5776_ : ()Z
    //   822: ifne -> 853
    //   825: aload #19
    //   827: new net/minecraft/world/effect/MobEffectInstance
    //   830: dup
    //   831: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   834: invokevirtual get : ()Ljava/lang/Object;
    //   837: checkcast net/minecraft/world/effect/MobEffect
    //   840: dload #16
    //   842: d2i
    //   843: iconst_0
    //   844: iconst_0
    //   845: iconst_0
    //   846: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   849: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   852: pop
    //   853: goto -> 876
    //   856: aload_0
    //   857: aload #7
    //   859: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   862: goto -> 876
    //   865: aload #7
    //   867: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   870: ldc 'cnt_x'
    //   872: dconst_0
    //   873: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   876: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #15	-> 0
    //   #16	-> 5
    //   #17	-> 6
    //   #18	-> 9
    //   #19	-> 12
    //   #20	-> 15
    //   #21	-> 18
    //   #22	-> 21
    //   #23	-> 29
    //   #24	-> 39
    //   #25	-> 79
    //   #27	-> 87
    //   #29	-> 92
    //   #30	-> 118
    //   #31	-> 144
    //   #33	-> 167
    //   #34	-> 193
    //   #35	-> 219
    //   #37	-> 240
    //   #38	-> 270
    //   #39	-> 292
    //   #40	-> 324
    //   #41	-> 335
    //   #42	-> 374
    //   #43	-> 434
    //   #44	-> 449
    //   #45	-> 464
    //   #46	-> 479
    //   #47	-> 486
    //   #48	-> 501
    //   #49	-> 531
    //   #50	-> 546
    //   #53	-> 555
    //   #54	-> 587
    //   #55	-> 626
    //   #56	-> 645
    //   #57	-> 650
    //   #58	-> 653
    //   #62	-> 658
    //   #63	-> 665
    //   #64	-> 670
    //   #65	-> 682
    //   #66	-> 708
    //   #67	-> 735
    //   #68	-> 742
    //   #69	-> 768
    //   #71	-> 799
    //   #72	-> 825
    //   #75	-> 856
    //   #79	-> 865
    //   #82	-> 876
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   54	20	18	_datEntI	Lnet/mcreator/jujutsucraft/entity/PandaNormalEntity;
    //   107	11	18	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   133	34	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   182	11	18	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   208	32	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   255	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   350	20	19	_datEntI	Lnet/mcreator/jujutsucraft/entity/PandaNormalEntity;
    //   389	8	20	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   415	8	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   449	15	22	_datEntSetI	Lnet/mcreator/jujutsucraft/entity/PandaNormalEntity;
    //   479	7	22	animatable	Lnet/mcreator/jujutsucraft/entity/PandaNormalEntity;
    //   518	8	23	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   501	30	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   546	9	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   570	17	19	_livEnt21	Lnet/minecraft/world/entity/LivingEntity;
    //   602	20	20	_datEntI	Lnet/mcreator/jujutsucraft/entity/PandaNormalEntity;
    //   697	38	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   757	39	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   814	39	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	877	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	877	1	x	D
    //   0	877	3	y	D
    //   0	877	5	z	D
    //   0	877	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	868	8	rnd	D
    //   12	865	10	strength	D
    //   15	862	12	distance	D
    //   18	859	14	level	D
    //   21	856	16	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIPandaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */