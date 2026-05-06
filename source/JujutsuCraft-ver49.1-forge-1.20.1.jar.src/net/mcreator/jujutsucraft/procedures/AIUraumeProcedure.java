package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIUraumeProcedure {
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
    //   21: aload #7
    //   23: invokevirtual m_6084_ : ()Z
    //   26: ifeq -> 596
    //   29: aload_0
    //   30: dload_1
    //   31: dload_3
    //   32: dload #5
    //   34: aload #7
    //   36: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   39: aload #7
    //   41: instanceof net/minecraft/world/entity/LivingEntity
    //   44: ifeq -> 65
    //   47: aload #7
    //   49: checkcast net/minecraft/world/entity/LivingEntity
    //   52: astore #17
    //   54: aload #17
    //   56: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   59: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   62: ifne -> 113
    //   65: aload #7
    //   67: instanceof net/minecraft/world/entity/LivingEntity
    //   70: ifeq -> 113
    //   73: aload #7
    //   75: checkcast net/minecraft/world/entity/LivingEntity
    //   78: astore #18
    //   80: aload #18
    //   82: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   85: invokevirtual m_5776_ : ()Z
    //   88: ifne -> 113
    //   91: aload #18
    //   93: new net/minecraft/world/effect/MobEffectInstance
    //   96: dup
    //   97: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   100: ldc 2147483647
    //   102: bipush #17
    //   104: iconst_0
    //   105: iconst_0
    //   106: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   109: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   112: pop
    //   113: aload #7
    //   115: instanceof net/minecraft/world/entity/LivingEntity
    //   118: ifeq -> 139
    //   121: aload #7
    //   123: checkcast net/minecraft/world/entity/LivingEntity
    //   126: astore #17
    //   128: aload #17
    //   130: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   133: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   136: ifne -> 186
    //   139: aload #7
    //   141: instanceof net/minecraft/world/entity/LivingEntity
    //   144: ifeq -> 186
    //   147: aload #7
    //   149: checkcast net/minecraft/world/entity/LivingEntity
    //   152: astore #18
    //   154: aload #18
    //   156: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   159: invokevirtual m_5776_ : ()Z
    //   162: ifne -> 186
    //   165: aload #18
    //   167: new net/minecraft/world/effect/MobEffectInstance
    //   170: dup
    //   171: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   174: ldc 2147483647
    //   176: iconst_3
    //   177: iconst_0
    //   178: iconst_0
    //   179: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   182: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   185: pop
    //   186: aload #7
    //   188: instanceof net/minecraft/world/entity/Mob
    //   191: ifeq -> 209
    //   194: aload #7
    //   196: checkcast net/minecraft/world/entity/Mob
    //   199: astore #17
    //   201: aload #17
    //   203: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   206: goto -> 210
    //   209: aconst_null
    //   210: instanceof net/minecraft/world/entity/LivingEntity
    //   213: ifeq -> 585
    //   216: aload #7
    //   218: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   221: ldc 'cnt_x'
    //   223: aload #7
    //   225: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   228: ldc 'cnt_x'
    //   230: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   233: dconst_1
    //   234: dadd
    //   235: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   238: aload #7
    //   240: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   243: ldc 'cnt_x'
    //   245: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   248: ldc2_w 10.0
    //   251: dcmpl
    //   252: ifle -> 596
    //   255: aload #7
    //   257: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   260: ldc 'skill'
    //   262: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   265: dconst_0
    //   266: dcmpl
    //   267: ifne -> 596
    //   270: aload #7
    //   272: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   275: ldc 'cnt_x'
    //   277: dconst_0
    //   278: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   281: aload #7
    //   283: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   286: aload #7
    //   288: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   291: ifeq -> 576
    //   294: invokestatic random : ()D
    //   297: ldc2_w 0.3
    //   300: dcmpl
    //   301: ifgt -> 317
    //   304: aload #7
    //   306: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   309: ldc 'UseCursedTechnique'
    //   311: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   314: ifeq -> 576
    //   317: aload #7
    //   319: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   322: dstore #15
    //   324: iconst_0
    //   325: istore #18
    //   327: iload #18
    //   329: sipush #256
    //   332: if_icmpge -> 435
    //   335: ldc2_w 4
    //   338: invokestatic random : ()D
    //   341: ldc2_w 16.0
    //   344: dmul
    //   345: invokestatic round : (D)J
    //   348: ladd
    //   349: l2d
    //   350: dstore #9
    //   352: dload #9
    //   354: ldc2_w 5.0
    //   357: dcmpl
    //   358: ifne -> 369
    //   361: ldc2_w 25.0
    //   364: dstore #11
    //   366: goto -> 435
    //   369: dload #9
    //   371: ldc2_w 6.0
    //   374: dcmpl
    //   375: ifne -> 386
    //   378: ldc2_w 60.0
    //   381: dstore #11
    //   383: goto -> 435
    //   386: dload #9
    //   388: ldc2_w 8.0
    //   391: dcmpl
    //   392: ifne -> 412
    //   395: ldc2_w 125.0
    //   398: dstore #11
    //   400: dload #15
    //   402: ldc2_w 5.0
    //   405: dcmpg
    //   406: ifge -> 435
    //   409: goto -> 429
    //   412: dload #9
    //   414: ldc2_w 9.0
    //   417: dcmpl
    //   418: ifne -> 429
    //   421: ldc2_w 150.0
    //   424: dstore #11
    //   426: goto -> 435
    //   429: iinc #18, 1
    //   432: goto -> 327
    //   435: aload #7
    //   437: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   440: ldc 'skill'
    //   442: ldc2_w 2400.0
    //   445: dload #9
    //   447: dadd
    //   448: invokestatic round : (D)J
    //   451: l2d
    //   452: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   455: aload #7
    //   457: instanceof net/minecraft/world/entity/LivingEntity
    //   460: ifeq -> 508
    //   463: aload #7
    //   465: checkcast net/minecraft/world/entity/LivingEntity
    //   468: astore #18
    //   470: aload #18
    //   472: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   475: invokevirtual m_5776_ : ()Z
    //   478: ifne -> 508
    //   481: aload #18
    //   483: new net/minecraft/world/effect/MobEffectInstance
    //   486: dup
    //   487: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   490: invokevirtual get : ()Ljava/lang/Object;
    //   493: checkcast net/minecraft/world/effect/MobEffect
    //   496: ldc 2147483647
    //   498: iconst_0
    //   499: iconst_0
    //   500: iconst_0
    //   501: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   504: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   507: pop
    //   508: aload #7
    //   510: instanceof net/minecraft/world/entity/LivingEntity
    //   513: ifeq -> 562
    //   516: aload #7
    //   518: checkcast net/minecraft/world/entity/LivingEntity
    //   521: astore #18
    //   523: aload #18
    //   525: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   528: invokevirtual m_5776_ : ()Z
    //   531: ifne -> 562
    //   534: aload #18
    //   536: new net/minecraft/world/effect/MobEffectInstance
    //   539: dup
    //   540: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   543: invokevirtual get : ()Ljava/lang/Object;
    //   546: checkcast net/minecraft/world/effect/MobEffect
    //   549: dload #11
    //   551: d2i
    //   552: iconst_0
    //   553: iconst_0
    //   554: iconst_0
    //   555: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   558: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   561: pop
    //   562: aload #7
    //   564: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   567: ldc 'UseCursedTechnique'
    //   569: iconst_0
    //   570: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   573: goto -> 596
    //   576: aload_0
    //   577: aload #7
    //   579: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   582: goto -> 596
    //   585: aload #7
    //   587: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   590: ldc 'cnt_x'
    //   592: dconst_0
    //   593: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   596: return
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
    //   #24	-> 65
    //   #25	-> 91
    //   #27	-> 113
    //   #28	-> 139
    //   #29	-> 165
    //   #31	-> 186
    //   #32	-> 216
    //   #33	-> 238
    //   #34	-> 270
    //   #35	-> 281
    //   #36	-> 286
    //   #37	-> 317
    //   #38	-> 324
    //   #39	-> 335
    //   #40	-> 352
    //   #41	-> 361
    //   #42	-> 369
    //   #43	-> 378
    //   #44	-> 386
    //   #45	-> 395
    //   #46	-> 400
    //   #47	-> 409
    //   #49	-> 412
    //   #50	-> 421
    //   #38	-> 429
    //   #56	-> 435
    //   #57	-> 455
    //   #58	-> 481
    //   #59	-> 508
    //   #60	-> 534
    //   #61	-> 562
    //   #63	-> 576
    //   #67	-> 585
    //   #70	-> 596
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   54	11	17	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   80	33	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   128	11	17	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   154	32	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   201	8	17	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   327	108	18	index0	I
    //   470	38	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   523	39	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	597	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	597	1	x	D
    //   0	597	3	y	D
    //   0	597	5	z	D
    //   0	597	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	588	8	domain	Z
    //   12	585	9	rnd	D
    //   15	582	11	tick	D
    //   18	579	13	health	D
    //   21	576	15	distance	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIUraumeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */