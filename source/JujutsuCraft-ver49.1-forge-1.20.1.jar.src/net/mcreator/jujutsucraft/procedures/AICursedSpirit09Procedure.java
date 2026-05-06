package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpirit09Procedure {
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
    //   38: ifeq -> 650
    //   41: aload #7
    //   43: instanceof net/minecraft/world/entity/LivingEntity
    //   46: ifeq -> 95
    //   49: aload #7
    //   51: checkcast net/minecraft/world/entity/LivingEntity
    //   54: astore #25
    //   56: aload #25
    //   58: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   61: invokevirtual m_5776_ : ()Z
    //   64: ifne -> 95
    //   67: aload #25
    //   69: new net/minecraft/world/effect/MobEffectInstance
    //   72: dup
    //   73: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   76: invokevirtual get : ()Ljava/lang/Object;
    //   79: checkcast net/minecraft/world/effect/MobEffect
    //   82: bipush #20
    //   84: bipush #20
    //   86: iconst_0
    //   87: iconst_0
    //   88: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   91: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   94: pop
    //   95: aload_0
    //   96: dload_1
    //   97: dload_3
    //   98: dload #5
    //   100: aload #7
    //   102: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   105: aload #7
    //   107: instanceof net/minecraft/world/entity/LivingEntity
    //   110: ifeq -> 131
    //   113: aload #7
    //   115: checkcast net/minecraft/world/entity/LivingEntity
    //   118: astore #25
    //   120: aload #25
    //   122: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   125: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   128: ifne -> 179
    //   131: aload #7
    //   133: instanceof net/minecraft/world/entity/LivingEntity
    //   136: ifeq -> 179
    //   139: aload #7
    //   141: checkcast net/minecraft/world/entity/LivingEntity
    //   144: astore #26
    //   146: aload #26
    //   148: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   151: invokevirtual m_5776_ : ()Z
    //   154: ifne -> 179
    //   157: aload #26
    //   159: new net/minecraft/world/effect/MobEffectInstance
    //   162: dup
    //   163: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   166: ldc 2147483647
    //   168: bipush #12
    //   170: iconst_0
    //   171: iconst_0
    //   172: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   175: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   178: pop
    //   179: aload #7
    //   181: instanceof net/minecraft/world/entity/LivingEntity
    //   184: ifeq -> 205
    //   187: aload #7
    //   189: checkcast net/minecraft/world/entity/LivingEntity
    //   192: astore #25
    //   194: aload #25
    //   196: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   199: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   202: ifne -> 252
    //   205: aload #7
    //   207: instanceof net/minecraft/world/entity/LivingEntity
    //   210: ifeq -> 252
    //   213: aload #7
    //   215: checkcast net/minecraft/world/entity/LivingEntity
    //   218: astore #26
    //   220: aload #26
    //   222: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   225: invokevirtual m_5776_ : ()Z
    //   228: ifne -> 252
    //   231: aload #26
    //   233: new net/minecraft/world/effect/MobEffectInstance
    //   236: dup
    //   237: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   240: ldc 2147483647
    //   242: iconst_3
    //   243: iconst_0
    //   244: iconst_0
    //   245: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   248: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   251: pop
    //   252: aload #7
    //   254: instanceof net/minecraft/world/entity/Mob
    //   257: ifeq -> 275
    //   260: aload #7
    //   262: checkcast net/minecraft/world/entity/Mob
    //   265: astore #25
    //   267: aload #25
    //   269: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   272: goto -> 276
    //   275: aconst_null
    //   276: instanceof net/minecraft/world/entity/LivingEntity
    //   279: ifeq -> 639
    //   282: aload #7
    //   284: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   287: ldc 'cnt_x'
    //   289: aload #7
    //   291: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   294: ldc 'cnt_x'
    //   296: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   299: dconst_1
    //   300: dadd
    //   301: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   304: aload #7
    //   306: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   309: ldc 'cnt_x'
    //   311: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   314: ldc2_w 10.0
    //   317: dcmpl
    //   318: ifle -> 650
    //   321: aload #7
    //   323: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   326: ldc 'skill'
    //   328: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   331: dconst_0
    //   332: dcmpl
    //   333: ifne -> 650
    //   336: aload #7
    //   338: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   341: ldc 'cnt_x'
    //   343: dconst_0
    //   344: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   347: aload #7
    //   349: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   352: aload #7
    //   354: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   357: dstore #15
    //   359: aload #7
    //   361: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   364: istore #8
    //   366: iload #8
    //   368: ifeq -> 394
    //   371: invokestatic random : ()D
    //   374: ldc2_w 0.2
    //   377: dcmpg
    //   378: ifge -> 394
    //   381: ldc2_w 2330.0
    //   384: dstore #9
    //   386: dconst_0
    //   387: dstore #13
    //   389: ldc2_w 75.0
    //   392: dstore #11
    //   394: iload #8
    //   396: ifeq -> 431
    //   399: invokestatic random : ()D
    //   402: ldc2_w 0.2
    //   405: dcmpg
    //   406: ifge -> 431
    //   409: dload #15
    //   411: ldc2_w 12.0
    //   414: dcmpg
    //   415: ifge -> 431
    //   418: ldc2_w 2331.0
    //   421: dstore #9
    //   423: dconst_0
    //   424: dstore #13
    //   426: ldc2_w 75.0
    //   429: dstore #11
    //   431: dload #9
    //   433: ldc2_w 8.0
    //   436: dcmpl
    //   437: ifle -> 630
    //   440: aload #7
    //   442: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   445: ldc 'skill'
    //   447: dload #9
    //   449: invokestatic round : (D)J
    //   452: l2d
    //   453: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   456: aload #7
    //   458: instanceof net/minecraft/world/entity/LivingEntity
    //   461: ifeq -> 509
    //   464: aload #7
    //   466: checkcast net/minecraft/world/entity/LivingEntity
    //   469: astore #26
    //   471: aload #26
    //   473: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   476: invokevirtual m_5776_ : ()Z
    //   479: ifne -> 509
    //   482: aload #26
    //   484: new net/minecraft/world/effect/MobEffectInstance
    //   487: dup
    //   488: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   491: invokevirtual get : ()Ljava/lang/Object;
    //   494: checkcast net/minecraft/world/effect/MobEffect
    //   497: ldc 2147483647
    //   499: iconst_0
    //   500: iconst_0
    //   501: iconst_0
    //   502: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   505: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   508: pop
    //   509: dload #13
    //   511: dconst_0
    //   512: dcmpl
    //   513: ifle -> 573
    //   516: aload #7
    //   518: instanceof net/minecraft/world/entity/LivingEntity
    //   521: ifeq -> 570
    //   524: aload #7
    //   526: checkcast net/minecraft/world/entity/LivingEntity
    //   529: astore #26
    //   531: aload #26
    //   533: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   536: invokevirtual m_5776_ : ()Z
    //   539: ifne -> 570
    //   542: aload #26
    //   544: new net/minecraft/world/effect/MobEffectInstance
    //   547: dup
    //   548: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   551: invokevirtual get : ()Ljava/lang/Object;
    //   554: checkcast net/minecraft/world/effect/MobEffect
    //   557: dload #11
    //   559: d2i
    //   560: iconst_0
    //   561: iconst_0
    //   562: iconst_0
    //   563: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   566: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   569: pop
    //   570: goto -> 650
    //   573: aload #7
    //   575: instanceof net/minecraft/world/entity/LivingEntity
    //   578: ifeq -> 627
    //   581: aload #7
    //   583: checkcast net/minecraft/world/entity/LivingEntity
    //   586: astore #26
    //   588: aload #26
    //   590: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   593: invokevirtual m_5776_ : ()Z
    //   596: ifne -> 627
    //   599: aload #26
    //   601: new net/minecraft/world/effect/MobEffectInstance
    //   604: dup
    //   605: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   608: invokevirtual get : ()Ljava/lang/Object;
    //   611: checkcast net/minecraft/world/effect/MobEffect
    //   614: dload #11
    //   616: d2i
    //   617: iconst_0
    //   618: iconst_0
    //   619: iconst_0
    //   620: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   623: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   626: pop
    //   627: goto -> 650
    //   630: aload_0
    //   631: aload #7
    //   633: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   636: goto -> 650
    //   639: aload #7
    //   641: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   644: ldc 'cnt_x'
    //   646: dconst_0
    //   647: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   650: return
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
    //   #27	-> 67
    //   #28	-> 95
    //   #29	-> 105
    //   #30	-> 131
    //   #31	-> 157
    //   #33	-> 179
    //   #34	-> 205
    //   #35	-> 231
    //   #37	-> 252
    //   #38	-> 282
    //   #39	-> 304
    //   #40	-> 336
    //   #41	-> 347
    //   #42	-> 352
    //   #43	-> 359
    //   #44	-> 366
    //   #45	-> 381
    //   #46	-> 386
    //   #47	-> 389
    //   #49	-> 394
    //   #50	-> 418
    //   #51	-> 423
    //   #52	-> 426
    //   #54	-> 431
    //   #55	-> 440
    //   #56	-> 456
    //   #57	-> 482
    //   #58	-> 509
    //   #59	-> 516
    //   #60	-> 542
    //   #62	-> 573
    //   #63	-> 599
    //   #66	-> 630
    //   #70	-> 639
    //   #73	-> 650
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   56	39	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   120	11	25	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   146	33	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   194	11	25	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   220	32	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   267	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   471	38	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   531	39	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   588	39	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	651	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	651	1	x	D
    //   0	651	3	y	D
    //   0	651	5	z	D
    //   0	651	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	642	8	logicStart	Z
    //   12	639	9	rnd	D
    //   15	636	11	tick	D
    //   18	633	13	level	D
    //   21	630	15	distance	D
    //   24	627	17	pitch	D
    //   27	624	19	pitch_cal	D
    //   30	621	21	yaw	D
    //   33	618	23	yaw_cal	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpirit09Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */