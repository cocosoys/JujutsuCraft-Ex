package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpiritGrade110Procedure {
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
    //   38: ifeq -> 723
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
    //   114: bipush #8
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
    //   225: ifeq -> 712
    //   228: aload #7
    //   230: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   233: ldc 'cnt_target'
    //   235: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   238: ldc2_w 6.0
    //   241: dcmpl
    //   242: ifle -> 712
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
    //   281: ifle -> 723
    //   284: aload #7
    //   286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   289: ldc 'skill'
    //   291: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   294: dconst_0
    //   295: dcmpl
    //   296: ifne -> 723
    //   299: aload #7
    //   301: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   304: ldc 'cnt_x'
    //   306: dconst_0
    //   307: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   310: aload #7
    //   312: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   315: aload #7
    //   317: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   320: istore #8
    //   322: aload #7
    //   324: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   327: dstore #15
    //   329: iload #8
    //   331: ifeq -> 486
    //   334: dload #15
    //   336: ldc2_w 3.0
    //   339: dcmpl
    //   340: ifle -> 486
    //   343: invokestatic random : ()D
    //   346: ldc2_w 0.25
    //   349: dcmpg
    //   350: ifge -> 486
    //   353: dconst_0
    //   354: dstore #13
    //   356: ldc2_w 60.0
    //   359: dstore #11
    //   361: aload #7
    //   363: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   366: ldc 'skill'
    //   368: ldc2_w 1005.0
    //   371: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   374: aload #7
    //   376: instanceof net/minecraft/world/entity/LivingEntity
    //   379: ifeq -> 427
    //   382: aload #7
    //   384: checkcast net/minecraft/world/entity/LivingEntity
    //   387: astore #28
    //   389: aload #28
    //   391: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   394: invokevirtual m_5776_ : ()Z
    //   397: ifne -> 427
    //   400: aload #28
    //   402: new net/minecraft/world/effect/MobEffectInstance
    //   405: dup
    //   406: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   409: invokevirtual get : ()Ljava/lang/Object;
    //   412: checkcast net/minecraft/world/effect/MobEffect
    //   415: ldc 2147483647
    //   417: iconst_0
    //   418: iconst_0
    //   419: iconst_0
    //   420: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   423: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   426: pop
    //   427: aload #7
    //   429: instanceof net/minecraft/world/entity/LivingEntity
    //   432: ifeq -> 483
    //   435: aload #7
    //   437: checkcast net/minecraft/world/entity/LivingEntity
    //   440: astore #28
    //   442: aload #28
    //   444: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   447: invokevirtual m_5776_ : ()Z
    //   450: ifne -> 483
    //   453: aload #28
    //   455: new net/minecraft/world/effect/MobEffectInstance
    //   458: dup
    //   459: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   462: invokevirtual get : ()Ljava/lang/Object;
    //   465: checkcast net/minecraft/world/effect/MobEffect
    //   468: dload #11
    //   470: d2i
    //   471: dload #13
    //   473: d2i
    //   474: iconst_0
    //   475: iconst_0
    //   476: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   479: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   482: pop
    //   483: goto -> 723
    //   486: iload #8
    //   488: ifeq -> 703
    //   491: dload #15
    //   493: ldc2_w 32.0
    //   496: dcmpg
    //   497: ifge -> 703
    //   500: invokestatic random : ()D
    //   503: ldc2_w 0.25
    //   506: dcmpg
    //   507: ifge -> 703
    //   510: aload #7
    //   512: instanceof net/minecraft/world/entity/LivingEntity
    //   515: ifeq -> 533
    //   518: aload #7
    //   520: checkcast net/minecraft/world/entity/LivingEntity
    //   523: astore #26
    //   525: aload #26
    //   527: invokevirtual m_21223_ : ()F
    //   530: goto -> 535
    //   533: ldc -1.0
    //   535: f2d
    //   536: aload #7
    //   538: instanceof net/minecraft/world/entity/LivingEntity
    //   541: ifeq -> 559
    //   544: aload #7
    //   546: checkcast net/minecraft/world/entity/LivingEntity
    //   549: astore #27
    //   551: aload #27
    //   553: invokevirtual m_21233_ : ()F
    //   556: goto -> 561
    //   559: ldc -1.0
    //   561: f2d
    //   562: ldc2_w 0.75
    //   565: dmul
    //   566: dcmpg
    //   567: ifge -> 703
    //   570: dconst_0
    //   571: dstore #13
    //   573: ldc2_w 200.0
    //   576: dstore #11
    //   578: aload #7
    //   580: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   583: ldc 'skill'
    //   585: ldc2_w 1016.0
    //   588: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   591: aload #7
    //   593: instanceof net/minecraft/world/entity/LivingEntity
    //   596: ifeq -> 644
    //   599: aload #7
    //   601: checkcast net/minecraft/world/entity/LivingEntity
    //   604: astore #28
    //   606: aload #28
    //   608: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   611: invokevirtual m_5776_ : ()Z
    //   614: ifne -> 644
    //   617: aload #28
    //   619: new net/minecraft/world/effect/MobEffectInstance
    //   622: dup
    //   623: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   626: invokevirtual get : ()Ljava/lang/Object;
    //   629: checkcast net/minecraft/world/effect/MobEffect
    //   632: ldc 2147483647
    //   634: iconst_0
    //   635: iconst_0
    //   636: iconst_0
    //   637: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   640: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   643: pop
    //   644: aload #7
    //   646: instanceof net/minecraft/world/entity/LivingEntity
    //   649: ifeq -> 700
    //   652: aload #7
    //   654: checkcast net/minecraft/world/entity/LivingEntity
    //   657: astore #28
    //   659: aload #28
    //   661: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   664: invokevirtual m_5776_ : ()Z
    //   667: ifne -> 700
    //   670: aload #28
    //   672: new net/minecraft/world/effect/MobEffectInstance
    //   675: dup
    //   676: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   679: invokevirtual get : ()Ljava/lang/Object;
    //   682: checkcast net/minecraft/world/effect/MobEffect
    //   685: dload #11
    //   687: d2i
    //   688: dload #13
    //   690: d2i
    //   691: iconst_0
    //   692: iconst_0
    //   693: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   696: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   699: pop
    //   700: goto -> 723
    //   703: aload_0
    //   704: aload #7
    //   706: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   709: goto -> 723
    //   712: aload #7
    //   714: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   717: ldc 'cnt_x'
    //   719: dconst_0
    //   720: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   723: return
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
    //   #41	-> 322
    //   #42	-> 329
    //   #43	-> 353
    //   #44	-> 356
    //   #45	-> 361
    //   #46	-> 374
    //   #47	-> 400
    //   #48	-> 427
    //   #49	-> 453
    //   #50	-> 486
    //   #51	-> 570
    //   #52	-> 573
    //   #53	-> 578
    //   #54	-> 591
    //   #55	-> 617
    //   #56	-> 644
    //   #57	-> 670
    //   #59	-> 703
    //   #63	-> 712
    //   #66	-> 723
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   66	11	25	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   92	33	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   140	11	25	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   166	32	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   213	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   389	38	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   442	41	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   525	8	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   551	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   606	38	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   659	41	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	724	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	724	1	x	D
    //   0	724	3	y	D
    //   0	724	5	z	D
    //   0	724	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	715	8	logicStart	Z
    //   12	712	9	rnd	D
    //   15	709	11	tick	D
    //   18	706	13	level	D
    //   21	703	15	distance	D
    //   24	700	17	pitch	D
    //   27	697	19	pitch_cal	D
    //   30	694	21	yaw	D
    //   33	691	23	yaw_cal	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpiritGrade110Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */