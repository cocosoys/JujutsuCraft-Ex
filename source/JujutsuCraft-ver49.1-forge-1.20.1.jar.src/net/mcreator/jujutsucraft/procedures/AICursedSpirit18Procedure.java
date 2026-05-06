package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpirit18Procedure {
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
    //   38: ifeq -> 622
    //   41: aload_0
    //   42: dload_1
    //   43: dload_3
    //   44: dload #5
    //   46: aload #7
    //   48: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   51: aload #7
    //   53: instanceof net/minecraft/world/entity/LivingEntity
    //   56: ifeq -> 105
    //   59: aload #7
    //   61: checkcast net/minecraft/world/entity/LivingEntity
    //   64: astore #25
    //   66: aload #25
    //   68: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   71: invokevirtual m_5776_ : ()Z
    //   74: ifne -> 105
    //   77: aload #25
    //   79: new net/minecraft/world/effect/MobEffectInstance
    //   82: dup
    //   83: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   86: invokevirtual get : ()Ljava/lang/Object;
    //   89: checkcast net/minecraft/world/effect/MobEffect
    //   92: bipush #20
    //   94: bipush #20
    //   96: iconst_0
    //   97: iconst_0
    //   98: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   101: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   104: pop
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
    //   168: bipush #9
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
    //   242: iconst_2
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
    //   279: ifeq -> 611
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
    //   318: ifle -> 622
    //   321: aload #7
    //   323: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   326: ldc 'skill'
    //   328: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   331: dconst_0
    //   332: dcmpl
    //   333: ifne -> 622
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
    //   368: ifeq -> 403
    //   371: dload #15
    //   373: ldc2_w 8.0
    //   376: dcmpl
    //   377: ifle -> 403
    //   380: invokestatic random : ()D
    //   383: ldc2_w 0.25
    //   386: dcmpg
    //   387: ifge -> 403
    //   390: ldc2_w 154.0
    //   393: dstore #9
    //   395: dconst_0
    //   396: dstore #13
    //   398: ldc2_w 75.0
    //   401: dstore #11
    //   403: dload #9
    //   405: ldc2_w 8.0
    //   408: dcmpl
    //   409: ifle -> 602
    //   412: aload #7
    //   414: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   417: ldc 'skill'
    //   419: dload #9
    //   421: invokestatic round : (D)J
    //   424: l2d
    //   425: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   428: aload #7
    //   430: instanceof net/minecraft/world/entity/LivingEntity
    //   433: ifeq -> 481
    //   436: aload #7
    //   438: checkcast net/minecraft/world/entity/LivingEntity
    //   441: astore #26
    //   443: aload #26
    //   445: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   448: invokevirtual m_5776_ : ()Z
    //   451: ifne -> 481
    //   454: aload #26
    //   456: new net/minecraft/world/effect/MobEffectInstance
    //   459: dup
    //   460: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   463: invokevirtual get : ()Ljava/lang/Object;
    //   466: checkcast net/minecraft/world/effect/MobEffect
    //   469: ldc 2147483647
    //   471: iconst_0
    //   472: iconst_0
    //   473: iconst_0
    //   474: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   477: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   480: pop
    //   481: dload #13
    //   483: dconst_0
    //   484: dcmpl
    //   485: ifle -> 545
    //   488: aload #7
    //   490: instanceof net/minecraft/world/entity/LivingEntity
    //   493: ifeq -> 542
    //   496: aload #7
    //   498: checkcast net/minecraft/world/entity/LivingEntity
    //   501: astore #26
    //   503: aload #26
    //   505: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   508: invokevirtual m_5776_ : ()Z
    //   511: ifne -> 542
    //   514: aload #26
    //   516: new net/minecraft/world/effect/MobEffectInstance
    //   519: dup
    //   520: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   523: invokevirtual get : ()Ljava/lang/Object;
    //   526: checkcast net/minecraft/world/effect/MobEffect
    //   529: dload #11
    //   531: d2i
    //   532: iconst_0
    //   533: iconst_0
    //   534: iconst_0
    //   535: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   538: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   541: pop
    //   542: goto -> 622
    //   545: aload #7
    //   547: instanceof net/minecraft/world/entity/LivingEntity
    //   550: ifeq -> 599
    //   553: aload #7
    //   555: checkcast net/minecraft/world/entity/LivingEntity
    //   558: astore #26
    //   560: aload #26
    //   562: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   565: invokevirtual m_5776_ : ()Z
    //   568: ifne -> 599
    //   571: aload #26
    //   573: new net/minecraft/world/effect/MobEffectInstance
    //   576: dup
    //   577: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   580: invokevirtual get : ()Ljava/lang/Object;
    //   583: checkcast net/minecraft/world/effect/MobEffect
    //   586: dload #11
    //   588: d2i
    //   589: iconst_0
    //   590: iconst_0
    //   591: iconst_0
    //   592: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   595: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   598: pop
    //   599: goto -> 622
    //   602: aload_0
    //   603: aload #7
    //   605: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   608: goto -> 622
    //   611: aload #7
    //   613: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   616: ldc 'cnt_x'
    //   618: dconst_0
    //   619: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   622: return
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
    //   #45	-> 390
    //   #46	-> 395
    //   #47	-> 398
    //   #49	-> 403
    //   #50	-> 412
    //   #51	-> 428
    //   #52	-> 454
    //   #53	-> 481
    //   #54	-> 488
    //   #55	-> 514
    //   #57	-> 545
    //   #58	-> 571
    //   #61	-> 602
    //   #65	-> 611
    //   #68	-> 622
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   66	39	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   120	11	25	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   146	33	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   194	11	25	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   220	32	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   267	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   443	38	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   503	39	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   560	39	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	623	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	623	1	x	D
    //   0	623	3	y	D
    //   0	623	5	z	D
    //   0	623	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	614	8	logicStart	Z
    //   12	611	9	rnd	D
    //   15	608	11	tick	D
    //   18	605	13	level	D
    //   21	602	15	distance	D
    //   24	599	17	pitch	D
    //   27	596	19	pitch_cal	D
    //   30	593	21	yaw	D
    //   33	590	23	yaw_cal	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpirit18Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */