package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpirit015Procedure {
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
    //   27: aload #7
    //   29: invokevirtual m_6084_ : ()Z
    //   32: ifeq -> 696
    //   35: aload_0
    //   36: dload_1
    //   37: dload_3
    //   38: dload #5
    //   40: aload #7
    //   42: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   45: aload #7
    //   47: instanceof net/minecraft/world/entity/LivingEntity
    //   50: ifeq -> 71
    //   53: aload #7
    //   55: checkcast net/minecraft/world/entity/LivingEntity
    //   58: astore #20
    //   60: aload #20
    //   62: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   65: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   68: ifne -> 119
    //   71: aload #7
    //   73: instanceof net/minecraft/world/entity/LivingEntity
    //   76: ifeq -> 119
    //   79: aload #7
    //   81: checkcast net/minecraft/world/entity/LivingEntity
    //   84: astore #21
    //   86: aload #21
    //   88: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   91: invokevirtual m_5776_ : ()Z
    //   94: ifne -> 119
    //   97: aload #21
    //   99: new net/minecraft/world/effect/MobEffectInstance
    //   102: dup
    //   103: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   106: ldc 2147483647
    //   108: bipush #12
    //   110: iconst_0
    //   111: iconst_0
    //   112: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   115: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   118: pop
    //   119: aload #7
    //   121: instanceof net/minecraft/world/entity/LivingEntity
    //   124: ifeq -> 145
    //   127: aload #7
    //   129: checkcast net/minecraft/world/entity/LivingEntity
    //   132: astore #20
    //   134: aload #20
    //   136: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   139: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   142: ifne -> 192
    //   145: aload #7
    //   147: instanceof net/minecraft/world/entity/LivingEntity
    //   150: ifeq -> 192
    //   153: aload #7
    //   155: checkcast net/minecraft/world/entity/LivingEntity
    //   158: astore #21
    //   160: aload #21
    //   162: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   165: invokevirtual m_5776_ : ()Z
    //   168: ifne -> 192
    //   171: aload #21
    //   173: new net/minecraft/world/effect/MobEffectInstance
    //   176: dup
    //   177: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   180: ldc 2147483647
    //   182: iconst_3
    //   183: iconst_0
    //   184: iconst_0
    //   185: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   188: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   191: pop
    //   192: aload #7
    //   194: instanceof net/minecraft/world/entity/Mob
    //   197: ifeq -> 215
    //   200: aload #7
    //   202: checkcast net/minecraft/world/entity/Mob
    //   205: astore #20
    //   207: aload #20
    //   209: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   212: goto -> 216
    //   215: aconst_null
    //   216: instanceof net/minecraft/world/entity/LivingEntity
    //   219: ifeq -> 685
    //   222: aload #7
    //   224: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   227: ldc 'cnt_x'
    //   229: aload #7
    //   231: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   234: ldc 'cnt_x'
    //   236: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   239: dconst_1
    //   240: dadd
    //   241: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   244: aload #7
    //   246: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   249: ldc 'cnt_x'
    //   251: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   254: ldc2_w 10.0
    //   257: dcmpl
    //   258: ifle -> 696
    //   261: aload #7
    //   263: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   266: ldc 'skill'
    //   268: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   271: dconst_0
    //   272: dcmpl
    //   273: ifne -> 696
    //   276: aload #7
    //   278: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   281: ldc 'cnt_x'
    //   283: dconst_0
    //   284: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   287: aload #7
    //   289: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   292: aload #7
    //   294: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   297: dstore #10
    //   299: aload #7
    //   301: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   304: istore #8
    //   306: iload #8
    //   308: ifeq -> 479
    //   311: invokestatic random : ()D
    //   314: ldc2_w 0.5
    //   317: dcmpg
    //   318: ifge -> 394
    //   321: aload_0
    //   322: dload_1
    //   323: dload_3
    //   324: dload #5
    //   326: aload #7
    //   328: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   331: istore #9
    //   333: invokestatic random : ()D
    //   336: ldc2_w 0.75
    //   339: dcmpg
    //   340: ifge -> 362
    //   343: dload #10
    //   345: ldc2_w 8.0
    //   348: dcmpl
    //   349: ifle -> 362
    //   352: ldc2_w 1005.0
    //   355: dstore #14
    //   357: ldc2_w 60.0
    //   360: dstore #18
    //   362: invokestatic random : ()D
    //   365: ldc2_w 0.25
    //   368: dcmpg
    //   369: ifge -> 479
    //   372: dload #10
    //   374: ldc2_w 5.0
    //   377: dcmpl
    //   378: ifle -> 479
    //   381: ldc2_w 1007.0
    //   384: dstore #14
    //   386: ldc2_w 100.0
    //   389: dstore #18
    //   391: goto -> 479
    //   394: invokestatic random : ()D
    //   397: ldc2_w 0.75
    //   400: dcmpg
    //   401: ifge -> 423
    //   404: dload #10
    //   406: ldc2_w 8.0
    //   409: dcmpl
    //   410: ifle -> 423
    //   413: ldc2_w 3605.0
    //   416: dstore #14
    //   418: ldc2_w 25.0
    //   421: dstore #18
    //   423: invokestatic random : ()D
    //   426: ldc2_w 0.5
    //   429: dcmpg
    //   430: ifge -> 452
    //   433: dload #10
    //   435: ldc2_w 4.0
    //   438: dcmpl
    //   439: ifle -> 452
    //   442: ldc2_w 3606.0
    //   445: dstore #14
    //   447: ldc2_w 60.0
    //   450: dstore #18
    //   452: invokestatic random : ()D
    //   455: ldc2_w 0.25
    //   458: dcmpg
    //   459: ifge -> 479
    //   462: dload #10
    //   464: dconst_0
    //   465: dcmpl
    //   466: ifle -> 479
    //   469: ldc2_w 3610.0
    //   472: dstore #14
    //   474: ldc2_w 200.0
    //   477: dstore #18
    //   479: dload #14
    //   481: dconst_0
    //   482: dcmpl
    //   483: ifle -> 676
    //   486: aload #7
    //   488: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   491: ldc 'skill'
    //   493: dload #14
    //   495: invokestatic round : (D)J
    //   498: l2d
    //   499: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   502: aload #7
    //   504: instanceof net/minecraft/world/entity/LivingEntity
    //   507: ifeq -> 555
    //   510: aload #7
    //   512: checkcast net/minecraft/world/entity/LivingEntity
    //   515: astore #21
    //   517: aload #21
    //   519: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   522: invokevirtual m_5776_ : ()Z
    //   525: ifne -> 555
    //   528: aload #21
    //   530: new net/minecraft/world/effect/MobEffectInstance
    //   533: dup
    //   534: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   537: invokevirtual get : ()Ljava/lang/Object;
    //   540: checkcast net/minecraft/world/effect/MobEffect
    //   543: ldc 2147483647
    //   545: iconst_0
    //   546: iconst_0
    //   547: iconst_0
    //   548: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   551: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   554: pop
    //   555: dload #12
    //   557: dconst_0
    //   558: dcmpl
    //   559: ifle -> 619
    //   562: aload #7
    //   564: instanceof net/minecraft/world/entity/LivingEntity
    //   567: ifeq -> 616
    //   570: aload #7
    //   572: checkcast net/minecraft/world/entity/LivingEntity
    //   575: astore #21
    //   577: aload #21
    //   579: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   582: invokevirtual m_5776_ : ()Z
    //   585: ifne -> 616
    //   588: aload #21
    //   590: new net/minecraft/world/effect/MobEffectInstance
    //   593: dup
    //   594: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   597: invokevirtual get : ()Ljava/lang/Object;
    //   600: checkcast net/minecraft/world/effect/MobEffect
    //   603: dload #18
    //   605: d2i
    //   606: iconst_0
    //   607: iconst_0
    //   608: iconst_0
    //   609: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   612: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   615: pop
    //   616: goto -> 696
    //   619: aload #7
    //   621: instanceof net/minecraft/world/entity/LivingEntity
    //   624: ifeq -> 673
    //   627: aload #7
    //   629: checkcast net/minecraft/world/entity/LivingEntity
    //   632: astore #21
    //   634: aload #21
    //   636: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   639: invokevirtual m_5776_ : ()Z
    //   642: ifne -> 673
    //   645: aload #21
    //   647: new net/minecraft/world/effect/MobEffectInstance
    //   650: dup
    //   651: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   654: invokevirtual get : ()Ljava/lang/Object;
    //   657: checkcast net/minecraft/world/effect/MobEffect
    //   660: dload #18
    //   662: d2i
    //   663: iconst_0
    //   664: iconst_0
    //   665: iconst_0
    //   666: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   669: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   672: pop
    //   673: goto -> 696
    //   676: aload_0
    //   677: aload #7
    //   679: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   682: goto -> 696
    //   685: aload #7
    //   687: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   690: ldc 'cnt_x'
    //   692: dconst_0
    //   693: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   696: return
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
    //   #24	-> 35
    //   #25	-> 45
    //   #26	-> 71
    //   #27	-> 97
    //   #29	-> 119
    //   #30	-> 145
    //   #31	-> 171
    //   #33	-> 192
    //   #34	-> 222
    //   #35	-> 244
    //   #36	-> 276
    //   #37	-> 287
    //   #38	-> 292
    //   #39	-> 299
    //   #40	-> 306
    //   #41	-> 311
    //   #42	-> 321
    //   #43	-> 333
    //   #44	-> 352
    //   #45	-> 357
    //   #47	-> 362
    //   #48	-> 381
    //   #49	-> 386
    //   #52	-> 394
    //   #53	-> 413
    //   #54	-> 418
    //   #56	-> 423
    //   #57	-> 442
    //   #58	-> 447
    //   #60	-> 452
    //   #61	-> 469
    //   #62	-> 474
    //   #66	-> 479
    //   #67	-> 486
    //   #68	-> 502
    //   #69	-> 528
    //   #70	-> 555
    //   #71	-> 562
    //   #72	-> 588
    //   #74	-> 619
    //   #75	-> 645
    //   #78	-> 676
    //   #82	-> 685
    //   #85	-> 696
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   60	11	20	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   86	33	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   134	11	20	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   160	32	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   207	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   517	38	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   577	39	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   634	39	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	697	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	697	1	x	D
    //   0	697	3	y	D
    //   0	697	5	z	D
    //   0	697	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	688	8	logicStart	Z
    //   12	685	9	blood_ball	Z
    //   15	682	10	distance	D
    //   18	679	12	level	D
    //   21	676	14	rnd	D
    //   24	673	16	lv	D
    //   27	670	18	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpirit015Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */