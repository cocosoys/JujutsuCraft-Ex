package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpirit011Procedure {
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
    //   24: aload #7
    //   26: invokevirtual m_6084_ : ()Z
    //   29: ifeq -> 651
    //   32: aload #7
    //   34: instanceof net/minecraft/world/entity/LivingEntity
    //   37: ifeq -> 86
    //   40: aload #7
    //   42: checkcast net/minecraft/world/entity/LivingEntity
    //   45: astore #19
    //   47: aload #19
    //   49: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   52: invokevirtual m_5776_ : ()Z
    //   55: ifne -> 86
    //   58: aload #19
    //   60: new net/minecraft/world/effect/MobEffectInstance
    //   63: dup
    //   64: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   67: invokevirtual get : ()Ljava/lang/Object;
    //   70: checkcast net/minecraft/world/effect/MobEffect
    //   73: bipush #20
    //   75: bipush #20
    //   77: iconst_0
    //   78: iconst_0
    //   79: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   82: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   85: pop
    //   86: aload_0
    //   87: dload_1
    //   88: dload_3
    //   89: dload #5
    //   91: aload #7
    //   93: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   96: aload #7
    //   98: instanceof net/minecraft/world/entity/LivingEntity
    //   101: ifeq -> 122
    //   104: aload #7
    //   106: checkcast net/minecraft/world/entity/LivingEntity
    //   109: astore #19
    //   111: aload #19
    //   113: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   116: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   119: ifne -> 170
    //   122: aload #7
    //   124: instanceof net/minecraft/world/entity/LivingEntity
    //   127: ifeq -> 170
    //   130: aload #7
    //   132: checkcast net/minecraft/world/entity/LivingEntity
    //   135: astore #20
    //   137: aload #20
    //   139: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   142: invokevirtual m_5776_ : ()Z
    //   145: ifne -> 170
    //   148: aload #20
    //   150: new net/minecraft/world/effect/MobEffectInstance
    //   153: dup
    //   154: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   157: ldc 2147483647
    //   159: bipush #12
    //   161: iconst_0
    //   162: iconst_0
    //   163: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   166: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   169: pop
    //   170: aload #7
    //   172: instanceof net/minecraft/world/entity/LivingEntity
    //   175: ifeq -> 196
    //   178: aload #7
    //   180: checkcast net/minecraft/world/entity/LivingEntity
    //   183: astore #19
    //   185: aload #19
    //   187: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   190: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   193: ifne -> 243
    //   196: aload #7
    //   198: instanceof net/minecraft/world/entity/LivingEntity
    //   201: ifeq -> 243
    //   204: aload #7
    //   206: checkcast net/minecraft/world/entity/LivingEntity
    //   209: astore #20
    //   211: aload #20
    //   213: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   216: invokevirtual m_5776_ : ()Z
    //   219: ifne -> 243
    //   222: aload #20
    //   224: new net/minecraft/world/effect/MobEffectInstance
    //   227: dup
    //   228: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   231: ldc 2147483647
    //   233: iconst_3
    //   234: iconst_0
    //   235: iconst_0
    //   236: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   239: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   242: pop
    //   243: aload #7
    //   245: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   248: ldc 'skill'
    //   250: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   253: dconst_1
    //   254: dcmpl
    //   255: ifne -> 271
    //   258: aload_0
    //   259: dload_1
    //   260: dload_3
    //   261: dload #5
    //   263: aload #7
    //   265: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   268: goto -> 651
    //   271: aload #7
    //   273: instanceof net/minecraft/world/entity/Mob
    //   276: ifeq -> 294
    //   279: aload #7
    //   281: checkcast net/minecraft/world/entity/Mob
    //   284: astore #19
    //   286: aload #19
    //   288: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   291: goto -> 295
    //   294: aconst_null
    //   295: instanceof net/minecraft/world/entity/LivingEntity
    //   298: ifeq -> 640
    //   301: aload #7
    //   303: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   306: ldc 'cnt_x'
    //   308: aload #7
    //   310: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   313: ldc 'cnt_x'
    //   315: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   318: dconst_1
    //   319: dadd
    //   320: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   323: aload #7
    //   325: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   328: ldc 'cnt_x'
    //   330: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   333: ldc2_w 10.0
    //   336: dcmpl
    //   337: ifle -> 651
    //   340: aload #7
    //   342: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   345: ldc 'skill'
    //   347: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   350: dconst_0
    //   351: dcmpl
    //   352: ifne -> 651
    //   355: aload #7
    //   357: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   360: ldc 'cnt_x'
    //   362: dconst_0
    //   363: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   366: aload #7
    //   368: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   371: aload #7
    //   373: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   376: dstore #9
    //   378: aload #7
    //   380: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   383: istore #8
    //   385: aload_0
    //   386: aload #7
    //   388: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   391: ldc2_w 8.0
    //   394: dcmpl
    //   395: ifgt -> 408
    //   398: invokestatic random : ()D
    //   401: ldc2_w 0.1
    //   404: dcmpg
    //   405: ifge -> 434
    //   408: iload #8
    //   410: ifeq -> 434
    //   413: invokestatic random : ()D
    //   416: ldc2_w 0.1
    //   419: dcmpg
    //   420: ifge -> 434
    //   423: dconst_1
    //   424: dstore #13
    //   426: dconst_0
    //   427: dstore #15
    //   429: ldc2_w 50.0
    //   432: dstore #17
    //   434: dload #13
    //   436: dconst_0
    //   437: dcmpl
    //   438: ifle -> 631
    //   441: aload #7
    //   443: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   446: ldc 'skill'
    //   448: dload #13
    //   450: invokestatic round : (D)J
    //   453: l2d
    //   454: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   457: aload #7
    //   459: instanceof net/minecraft/world/entity/LivingEntity
    //   462: ifeq -> 510
    //   465: aload #7
    //   467: checkcast net/minecraft/world/entity/LivingEntity
    //   470: astore #20
    //   472: aload #20
    //   474: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   477: invokevirtual m_5776_ : ()Z
    //   480: ifne -> 510
    //   483: aload #20
    //   485: new net/minecraft/world/effect/MobEffectInstance
    //   488: dup
    //   489: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   492: invokevirtual get : ()Ljava/lang/Object;
    //   495: checkcast net/minecraft/world/effect/MobEffect
    //   498: ldc 2147483647
    //   500: iconst_0
    //   501: iconst_0
    //   502: iconst_0
    //   503: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   506: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   509: pop
    //   510: dload #11
    //   512: dconst_0
    //   513: dcmpl
    //   514: ifle -> 574
    //   517: aload #7
    //   519: instanceof net/minecraft/world/entity/LivingEntity
    //   522: ifeq -> 571
    //   525: aload #7
    //   527: checkcast net/minecraft/world/entity/LivingEntity
    //   530: astore #20
    //   532: aload #20
    //   534: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   537: invokevirtual m_5776_ : ()Z
    //   540: ifne -> 571
    //   543: aload #20
    //   545: new net/minecraft/world/effect/MobEffectInstance
    //   548: dup
    //   549: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   552: invokevirtual get : ()Ljava/lang/Object;
    //   555: checkcast net/minecraft/world/effect/MobEffect
    //   558: dload #17
    //   560: d2i
    //   561: iconst_0
    //   562: iconst_0
    //   563: iconst_0
    //   564: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   567: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   570: pop
    //   571: goto -> 651
    //   574: aload #7
    //   576: instanceof net/minecraft/world/entity/LivingEntity
    //   579: ifeq -> 628
    //   582: aload #7
    //   584: checkcast net/minecraft/world/entity/LivingEntity
    //   587: astore #20
    //   589: aload #20
    //   591: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   594: invokevirtual m_5776_ : ()Z
    //   597: ifne -> 628
    //   600: aload #20
    //   602: new net/minecraft/world/effect/MobEffectInstance
    //   605: dup
    //   606: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   609: invokevirtual get : ()Ljava/lang/Object;
    //   612: checkcast net/minecraft/world/effect/MobEffect
    //   615: dload #17
    //   617: d2i
    //   618: iconst_0
    //   619: iconst_0
    //   620: iconst_0
    //   621: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   624: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   627: pop
    //   628: goto -> 651
    //   631: aload_0
    //   632: aload #7
    //   634: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   637: goto -> 651
    //   640: aload #7
    //   642: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   645: ldc 'cnt_x'
    //   647: dconst_0
    //   648: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   651: return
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
    //   #23	-> 32
    //   #24	-> 58
    //   #25	-> 86
    //   #26	-> 96
    //   #27	-> 122
    //   #28	-> 148
    //   #30	-> 170
    //   #31	-> 196
    //   #32	-> 222
    //   #34	-> 243
    //   #35	-> 258
    //   #37	-> 271
    //   #38	-> 301
    //   #39	-> 323
    //   #40	-> 355
    //   #41	-> 366
    //   #42	-> 371
    //   #43	-> 378
    //   #44	-> 385
    //   #45	-> 408
    //   #46	-> 423
    //   #47	-> 426
    //   #48	-> 429
    //   #51	-> 434
    //   #52	-> 441
    //   #53	-> 457
    //   #54	-> 483
    //   #55	-> 510
    //   #56	-> 517
    //   #57	-> 543
    //   #59	-> 574
    //   #60	-> 600
    //   #63	-> 631
    //   #67	-> 640
    //   #71	-> 651
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   47	39	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   111	11	19	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   137	33	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   185	11	19	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   211	32	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   286	8	19	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   472	38	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   532	39	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   589	39	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	652	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	652	1	x	D
    //   0	652	3	y	D
    //   0	652	5	z	D
    //   0	652	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	643	8	logicStart	Z
    //   12	640	9	distance	D
    //   15	637	11	level	D
    //   18	634	13	rnd	D
    //   21	631	15	lv	D
    //   24	628	17	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpirit011Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */