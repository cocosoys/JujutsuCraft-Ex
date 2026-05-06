package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpirit010Procedure {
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
    //   38: ifeq -> 585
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
    //   168: bipush #18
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
    //   279: ifeq -> 574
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
    //   318: ifle -> 585
    //   321: aload #7
    //   323: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   326: ldc 'skill'
    //   328: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   331: dconst_0
    //   332: dcmpl
    //   333: ifne -> 585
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
    //   366: dload #9
    //   368: ldc2_w 8.0
    //   371: dcmpl
    //   372: ifle -> 565
    //   375: aload #7
    //   377: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   380: ldc 'skill'
    //   382: dload #9
    //   384: invokestatic round : (D)J
    //   387: l2d
    //   388: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   391: aload #7
    //   393: instanceof net/minecraft/world/entity/LivingEntity
    //   396: ifeq -> 444
    //   399: aload #7
    //   401: checkcast net/minecraft/world/entity/LivingEntity
    //   404: astore #26
    //   406: aload #26
    //   408: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   411: invokevirtual m_5776_ : ()Z
    //   414: ifne -> 444
    //   417: aload #26
    //   419: new net/minecraft/world/effect/MobEffectInstance
    //   422: dup
    //   423: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   426: invokevirtual get : ()Ljava/lang/Object;
    //   429: checkcast net/minecraft/world/effect/MobEffect
    //   432: ldc 2147483647
    //   434: iconst_0
    //   435: iconst_0
    //   436: iconst_0
    //   437: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   440: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   443: pop
    //   444: dload #13
    //   446: dconst_0
    //   447: dcmpl
    //   448: ifle -> 508
    //   451: aload #7
    //   453: instanceof net/minecraft/world/entity/LivingEntity
    //   456: ifeq -> 505
    //   459: aload #7
    //   461: checkcast net/minecraft/world/entity/LivingEntity
    //   464: astore #26
    //   466: aload #26
    //   468: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   471: invokevirtual m_5776_ : ()Z
    //   474: ifne -> 505
    //   477: aload #26
    //   479: new net/minecraft/world/effect/MobEffectInstance
    //   482: dup
    //   483: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   486: invokevirtual get : ()Ljava/lang/Object;
    //   489: checkcast net/minecraft/world/effect/MobEffect
    //   492: dload #11
    //   494: d2i
    //   495: iconst_0
    //   496: iconst_0
    //   497: iconst_0
    //   498: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   501: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   504: pop
    //   505: goto -> 585
    //   508: aload #7
    //   510: instanceof net/minecraft/world/entity/LivingEntity
    //   513: ifeq -> 562
    //   516: aload #7
    //   518: checkcast net/minecraft/world/entity/LivingEntity
    //   521: astore #26
    //   523: aload #26
    //   525: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   528: invokevirtual m_5776_ : ()Z
    //   531: ifne -> 562
    //   534: aload #26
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
    //   562: goto -> 585
    //   565: aload_0
    //   566: aload #7
    //   568: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   571: goto -> 585
    //   574: aload #7
    //   576: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   579: ldc 'cnt_x'
    //   581: dconst_0
    //   582: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   585: return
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
    //   #45	-> 375
    //   #46	-> 391
    //   #47	-> 417
    //   #48	-> 444
    //   #49	-> 451
    //   #50	-> 477
    //   #52	-> 508
    //   #53	-> 534
    //   #56	-> 565
    //   #60	-> 574
    //   #63	-> 585
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   56	39	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   120	11	25	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   146	33	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   194	11	25	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   220	32	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   267	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   406	38	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   466	39	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   523	39	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	586	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	586	1	x	D
    //   0	586	3	y	D
    //   0	586	5	z	D
    //   0	586	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	577	8	logicStart	Z
    //   12	574	9	rnd	D
    //   15	571	11	tick	D
    //   18	568	13	level	D
    //   21	565	15	distance	D
    //   24	562	17	pitch	D
    //   27	559	19	pitch_cal	D
    //   30	556	21	yaw	D
    //   33	553	23	yaw_cal	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpirit010Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */