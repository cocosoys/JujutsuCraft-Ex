package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIRoundDeerProcedure {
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
    //   15: aload #7
    //   17: invokevirtual m_6084_ : ()Z
    //   20: ifeq -> 660
    //   23: aload_0
    //   24: dload_1
    //   25: dload_3
    //   26: dload #5
    //   28: aload #7
    //   30: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   33: aload_0
    //   34: aload #7
    //   36: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   39: ldc2_w 4
    //   42: aload #7
    //   44: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   47: ldc 'Strength'
    //   49: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   52: ldc2_w 0.5
    //   55: dmul
    //   56: invokestatic round : (D)J
    //   59: ladd
    //   60: l2d
    //   61: dstore #12
    //   63: dload #12
    //   65: aload #7
    //   67: instanceof net/minecraft/world/entity/LivingEntity
    //   70: ifeq -> 108
    //   73: aload #7
    //   75: checkcast net/minecraft/world/entity/LivingEntity
    //   78: astore #14
    //   80: aload #14
    //   82: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   85: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   88: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   91: ifeq -> 108
    //   94: aload #14
    //   96: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   99: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   102: invokevirtual m_22115_ : ()D
    //   105: goto -> 109
    //   108: dconst_0
    //   109: ldc2_w 3.0
    //   112: dmul
    //   113: dadd
    //   114: ldc2_w 4.0
    //   117: ddiv
    //   118: ldc2_w 3.0
    //   121: invokestatic min : (DD)D
    //   124: invokestatic floor : (D)D
    //   127: invokestatic round : (D)J
    //   130: l2d
    //   131: dstore #8
    //   133: ldc2_w -60.0
    //   136: dstore #10
    //   138: aload #7
    //   140: instanceof net/minecraft/world/entity/LivingEntity
    //   143: ifeq -> 164
    //   146: aload #7
    //   148: checkcast net/minecraft/world/entity/LivingEntity
    //   151: astore #14
    //   153: aload #14
    //   155: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   158: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   161: ifne -> 213
    //   164: aload #7
    //   166: instanceof net/minecraft/world/entity/LivingEntity
    //   169: ifeq -> 213
    //   172: aload #7
    //   174: checkcast net/minecraft/world/entity/LivingEntity
    //   177: astore #15
    //   179: aload #15
    //   181: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   184: invokevirtual m_5776_ : ()Z
    //   187: ifne -> 213
    //   190: aload #15
    //   192: new net/minecraft/world/effect/MobEffectInstance
    //   195: dup
    //   196: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   199: ldc 2147483647
    //   201: dload #12
    //   203: d2i
    //   204: iconst_0
    //   205: iconst_0
    //   206: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   209: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   212: pop
    //   213: aload #7
    //   215: instanceof net/minecraft/world/entity/LivingEntity
    //   218: ifeq -> 253
    //   221: aload #7
    //   223: checkcast net/minecraft/world/entity/LivingEntity
    //   226: astore #14
    //   228: aload #14
    //   230: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   233: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   236: ifeq -> 253
    //   239: aload #14
    //   241: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   244: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   247: invokevirtual m_19564_ : ()I
    //   250: goto -> 254
    //   253: iconst_0
    //   254: i2d
    //   255: dload #8
    //   257: dcmpg
    //   258: ifge -> 310
    //   261: aload #7
    //   263: instanceof net/minecraft/world/entity/LivingEntity
    //   266: ifeq -> 310
    //   269: aload #7
    //   271: checkcast net/minecraft/world/entity/LivingEntity
    //   274: astore #15
    //   276: aload #15
    //   278: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   281: invokevirtual m_5776_ : ()Z
    //   284: ifne -> 310
    //   287: aload #15
    //   289: new net/minecraft/world/effect/MobEffectInstance
    //   292: dup
    //   293: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   296: ldc 2147483647
    //   298: dload #8
    //   300: d2i
    //   301: iconst_0
    //   302: iconst_0
    //   303: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   306: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   309: pop
    //   310: aload #7
    //   312: instanceof net/minecraft/world/entity/Mob
    //   315: ifeq -> 333
    //   318: aload #7
    //   320: checkcast net/minecraft/world/entity/Mob
    //   323: astore #14
    //   325: aload #14
    //   327: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   330: goto -> 334
    //   333: aconst_null
    //   334: instanceof net/minecraft/world/entity/LivingEntity
    //   337: ifeq -> 591
    //   340: aload #7
    //   342: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   345: ldc 'cnt_x'
    //   347: aload #7
    //   349: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   352: ldc 'cnt_x'
    //   354: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   357: dconst_1
    //   358: dadd
    //   359: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   362: aload #7
    //   364: instanceof net/minecraft/world/entity/Mob
    //   367: ifeq -> 385
    //   370: aload #7
    //   372: checkcast net/minecraft/world/entity/Mob
    //   375: astore #15
    //   377: aload #15
    //   379: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   382: goto -> 386
    //   385: aconst_null
    //   386: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   389: ldc 'CursedSpirit'
    //   391: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   394: ifne -> 448
    //   397: aload #7
    //   399: instanceof net/minecraft/world/entity/LivingEntity
    //   402: ifeq -> 445
    //   405: aload #7
    //   407: checkcast net/minecraft/world/entity/LivingEntity
    //   410: astore #16
    //   412: aload #16
    //   414: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   417: invokevirtual m_5776_ : ()Z
    //   420: ifne -> 445
    //   423: aload #16
    //   425: new net/minecraft/world/effect/MobEffectInstance
    //   428: dup
    //   429: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   432: bipush #20
    //   434: bipush #9
    //   436: iconst_0
    //   437: iconst_0
    //   438: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   441: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   444: pop
    //   445: goto -> 602
    //   448: aload #7
    //   450: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   453: ldc 'friend_num'
    //   455: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   458: dconst_0
    //   459: dcmpl
    //   460: ifeq -> 602
    //   463: new java/util/ArrayList
    //   466: dup
    //   467: aload_0
    //   468: invokeinterface m_6907_ : ()Ljava/util/List;
    //   473: invokespecial <init> : (Ljava/util/Collection;)V
    //   476: invokevirtual iterator : ()Ljava/util/Iterator;
    //   479: astore #16
    //   481: aload #16
    //   483: invokeinterface hasNext : ()Z
    //   488: ifeq -> 588
    //   491: aload #16
    //   493: invokeinterface next : ()Ljava/lang/Object;
    //   498: checkcast net/minecraft/world/entity/Entity
    //   501: astore #17
    //   503: aload #7
    //   505: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   508: ldc 'friend_num'
    //   510: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   513: aload #17
    //   515: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   518: ldc 'friend_num'
    //   520: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   523: dcmpl
    //   524: ifne -> 585
    //   527: aload #17
    //   529: invokevirtual m_6144_ : ()Z
    //   532: ifeq -> 588
    //   535: aload #7
    //   537: instanceof net/minecraft/world/entity/LivingEntity
    //   540: ifeq -> 582
    //   543: aload #7
    //   545: checkcast net/minecraft/world/entity/LivingEntity
    //   548: astore #18
    //   550: aload #18
    //   552: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   555: invokevirtual m_5776_ : ()Z
    //   558: ifne -> 582
    //   561: aload #18
    //   563: new net/minecraft/world/effect/MobEffectInstance
    //   566: dup
    //   567: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   570: iconst_5
    //   571: bipush #9
    //   573: iconst_0
    //   574: iconst_0
    //   575: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   578: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   581: pop
    //   582: goto -> 588
    //   585: goto -> 481
    //   588: goto -> 602
    //   591: aload #7
    //   593: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   596: ldc 'cnt_x'
    //   598: dconst_0
    //   599: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   602: aload #7
    //   604: instanceof net/minecraft/world/entity/LivingEntity
    //   607: ifeq -> 660
    //   610: aload #7
    //   612: checkcast net/minecraft/world/entity/LivingEntity
    //   615: astore #14
    //   617: aload #14
    //   619: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   622: invokevirtual get : ()Ljava/lang/Object;
    //   625: checkcast net/minecraft/world/effect/MobEffect
    //   628: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   631: ifeq -> 660
    //   634: aload #7
    //   636: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   639: ldc 'BaseCursePower'
    //   641: aload #7
    //   643: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   646: ldc 'BaseCursePower'
    //   648: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   651: dconst_1
    //   652: dsub
    //   653: dconst_0
    //   654: invokestatic max : (DD)D
    //   657: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   660: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #17	-> 0
    //   #18	-> 5
    //   #19	-> 6
    //   #20	-> 9
    //   #21	-> 12
    //   #22	-> 15
    //   #23	-> 23
    //   #24	-> 33
    //   #25	-> 39
    //   #27	-> 63
    //   #26	-> 124
    //   #28	-> 133
    //   #29	-> 138
    //   #30	-> 164
    //   #31	-> 190
    //   #33	-> 213
    //   #34	-> 261
    //   #35	-> 287
    //   #37	-> 310
    //   #38	-> 340
    //   #39	-> 362
    //   #40	-> 397
    //   #41	-> 423
    //   #43	-> 448
    //   #44	-> 463
    //   #45	-> 503
    //   #46	-> 527
    //   #47	-> 535
    //   #48	-> 561
    //   #52	-> 585
    //   #56	-> 591
    //   #58	-> 602
    //   #59	-> 634
    //   #62	-> 660
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   80	28	14	_livingEntity2	Lnet/minecraft/world/entity/LivingEntity;
    //   153	11	14	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   179	34	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   228	25	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   276	34	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   325	8	14	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   377	8	15	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   412	33	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   550	32	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   503	82	17	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   617	43	14	_livEnt21	Lnet/minecraft/world/entity/LivingEntity;
    //   0	661	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	661	1	x	D
    //   0	661	3	y	D
    //   0	661	5	z	D
    //   0	661	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	652	8	NUM2	D
    //   12	649	10	NUM3	D
    //   15	646	12	NUM1	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIRoundDeerProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */