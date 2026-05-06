package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TakumaInoDomainExpansionActiveProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_2
    //   7: dconst_0
    //   8: dstore #4
    //   10: dconst_0
    //   11: dstore #6
    //   13: dconst_0
    //   14: dstore #8
    //   16: dconst_0
    //   17: dstore #10
    //   19: dconst_0
    //   20: dstore #12
    //   22: dconst_0
    //   23: dstore #14
    //   25: dconst_0
    //   26: dstore #16
    //   28: dconst_0
    //   29: dstore #18
    //   31: dconst_0
    //   32: dstore #20
    //   34: aload_0
    //   35: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   38: getfield DomainExpansionRadius : D
    //   41: ldc2_w 2.0
    //   44: dmul
    //   45: dstore #12
    //   47: aload_1
    //   48: instanceof net/minecraft/world/entity/LivingEntity
    //   51: ifeq -> 98
    //   54: aload_1
    //   55: checkcast net/minecraft/world/entity/LivingEntity
    //   58: astore #22
    //   60: aload #22
    //   62: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   65: invokevirtual get : ()Ljava/lang/Object;
    //   68: checkcast net/minecraft/world/effect/MobEffect
    //   71: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   74: ifeq -> 98
    //   77: aload #22
    //   79: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   82: invokevirtual get : ()Ljava/lang/Object;
    //   85: checkcast net/minecraft/world/effect/MobEffect
    //   88: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   91: invokevirtual m_19557_ : ()I
    //   94: i2d
    //   95: goto -> 99
    //   98: dconst_0
    //   99: dstore #6
    //   101: aload_1
    //   102: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   105: ldc 'Failed'
    //   107: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   110: ifne -> 714
    //   113: dload #6
    //   115: ldc2_w 60.0
    //   118: drem
    //   119: ldc2_w 20.0
    //   122: dcmpl
    //   123: ifne -> 714
    //   126: bipush #40
    //   128: aload_1
    //   129: instanceof net/minecraft/world/entity/LivingEntity
    //   132: ifeq -> 166
    //   135: aload_1
    //   136: checkcast net/minecraft/world/entity/LivingEntity
    //   139: astore #22
    //   141: aload #22
    //   143: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   146: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   149: ifeq -> 166
    //   152: aload #22
    //   154: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   157: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   160: invokevirtual m_19564_ : ()I
    //   163: goto -> 167
    //   166: iconst_0
    //   167: iconst_4
    //   168: imul
    //   169: iadd
    //   170: i2d
    //   171: dstore #8
    //   173: aload_1
    //   174: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   177: ldc 'skill'
    //   179: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   182: dstore_2
    //   183: aload_1
    //   184: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   187: ldc 'COOLDOWN_TICKS'
    //   189: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   192: dstore #14
    //   194: aload_1
    //   195: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   198: ldc 'skill'
    //   200: ldc2_w 4005.0
    //   203: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   206: aload_1
    //   207: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   210: ldc 'COOLDOWN_TICKS'
    //   212: ldc2_w 75.0
    //   215: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   218: iconst_0
    //   219: istore #22
    //   221: iload #22
    //   223: iconst_2
    //   224: if_icmpge -> 693
    //   227: invokestatic random : ()D
    //   230: ldc2_w 0.5
    //   233: dcmpg
    //   234: ifge -> 687
    //   237: invokestatic random : ()D
    //   240: ldc2_w 360.0
    //   243: dmul
    //   244: invokestatic toRadians : (D)D
    //   247: dstore #10
    //   249: aload_1
    //   250: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   253: ldc 'x_pos_doma'
    //   255: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   258: dload #10
    //   260: invokestatic sin : (D)D
    //   263: dload #12
    //   265: ldc2_w 2.0
    //   268: ddiv
    //   269: ldc2_w 4.0
    //   272: dsub
    //   273: dmul
    //   274: dadd
    //   275: dstore #16
    //   277: aload_1
    //   278: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   281: ldc 'y_pos_doma'
    //   283: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   286: dstore #18
    //   288: aload_1
    //   289: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   292: ldc 'z_pos_doma'
    //   294: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   297: dload #10
    //   299: invokestatic cos : (D)D
    //   302: dload #12
    //   304: ldc2_w 2.0
    //   307: ddiv
    //   308: ldc2_w 4.0
    //   311: dsub
    //   312: dmul
    //   313: dadd
    //   314: dstore #20
    //   316: ldc2_w 0.5
    //   319: invokestatic random : ()D
    //   322: dadd
    //   323: dstore #4
    //   325: aload_0
    //   326: instanceof net/minecraft/server/level/ServerLevel
    //   329: ifeq -> 687
    //   332: aload_0
    //   333: checkcast net/minecraft/server/level/ServerLevel
    //   336: astore #23
    //   338: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.KAICHI : Lnet/minecraftforge/registries/RegistryObject;
    //   341: invokevirtual get : ()Ljava/lang/Object;
    //   344: checkcast net/minecraft/world/entity/EntityType
    //   347: aload #23
    //   349: aconst_null
    //   350: aconst_null
    //   351: dload #16
    //   353: dload #18
    //   355: dload #20
    //   357: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   360: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   363: iconst_0
    //   364: iconst_0
    //   365: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   368: astore #24
    //   370: aload #24
    //   372: ifnull -> 687
    //   375: aload #24
    //   377: aload_0
    //   378: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   383: invokeinterface m_188501_ : ()F
    //   388: ldc 360.0
    //   390: fmul
    //   391: invokevirtual m_146922_ : (F)V
    //   394: aload_1
    //   395: aload #24
    //   397: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   400: aload #24
    //   402: astore #25
    //   404: aload #25
    //   406: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   409: invokevirtual m_5776_ : ()Z
    //   412: ifne -> 506
    //   415: aload #25
    //   417: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   420: ifnull -> 506
    //   423: aload #25
    //   425: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   428: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   431: new net/minecraft/commands/CommandSourceStack
    //   434: dup
    //   435: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   438: aload #25
    //   440: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   443: aload #25
    //   445: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   448: aload #25
    //   450: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   453: instanceof net/minecraft/server/level/ServerLevel
    //   456: ifeq -> 470
    //   459: aload #25
    //   461: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   464: checkcast net/minecraft/server/level/ServerLevel
    //   467: goto -> 471
    //   470: aconst_null
    //   471: iconst_4
    //   472: aload #25
    //   474: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   477: invokeinterface getString : ()Ljava/lang/String;
    //   482: aload #25
    //   484: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   487: aload #25
    //   489: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   492: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   495: aload #25
    //   497: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   500: ldc 'data merge entity @s {NoAI:1b}'
    //   502: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   505: pop
    //   506: aload #24
    //   508: astore #25
    //   510: aload #25
    //   512: dload #10
    //   514: invokestatic toDegrees : (D)D
    //   517: d2f
    //   518: invokevirtual m_146922_ : (F)V
    //   521: aload #25
    //   523: fconst_0
    //   524: invokevirtual m_146926_ : (F)V
    //   527: aload #25
    //   529: aload #25
    //   531: invokevirtual m_146908_ : ()F
    //   534: invokevirtual m_5618_ : (F)V
    //   537: aload #25
    //   539: aload #25
    //   541: invokevirtual m_146908_ : ()F
    //   544: invokevirtual m_5616_ : (F)V
    //   547: aload #25
    //   549: aload #25
    //   551: invokevirtual m_146908_ : ()F
    //   554: putfield f_19859_ : F
    //   557: aload #25
    //   559: aload #25
    //   561: invokevirtual m_146909_ : ()F
    //   564: putfield f_19860_ : F
    //   567: aload #25
    //   569: instanceof net/minecraft/world/entity/LivingEntity
    //   572: ifeq -> 602
    //   575: aload #25
    //   577: checkcast net/minecraft/world/entity/LivingEntity
    //   580: astore #26
    //   582: aload #26
    //   584: aload #26
    //   586: invokevirtual m_146908_ : ()F
    //   589: putfield f_20884_ : F
    //   592: aload #26
    //   594: aload #26
    //   596: invokevirtual m_146908_ : ()F
    //   599: putfield f_20886_ : F
    //   602: aload #24
    //   604: instanceof net/minecraft/world/entity/LivingEntity
    //   607: ifeq -> 644
    //   610: aload #24
    //   612: checkcast net/minecraft/world/entity/LivingEntity
    //   615: astore #25
    //   617: aload #25
    //   619: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   622: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   625: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   628: ifeq -> 644
    //   631: aload #25
    //   633: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   636: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   639: dload #8
    //   641: invokevirtual m_22100_ : (D)V
    //   644: aload #24
    //   646: instanceof net/minecraft/world/entity/LivingEntity
    //   649: ifeq -> 667
    //   652: aload #24
    //   654: checkcast net/minecraft/world/entity/LivingEntity
    //   657: astore #25
    //   659: aload #25
    //   661: dload #8
    //   663: d2f
    //   664: invokevirtual m_21153_ : (F)V
    //   667: aload #24
    //   669: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   672: ldc_w 'cnt3'
    //   675: dconst_1
    //   676: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   679: aload #23
    //   681: aload #24
    //   683: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   686: pop
    //   687: iinc #22, 1
    //   690: goto -> 221
    //   693: aload_1
    //   694: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   697: ldc 'skill'
    //   699: dload_2
    //   700: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   703: aload_1
    //   704: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   707: ldc 'COOLDOWN_TICKS'
    //   709: dload #14
    //   711: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   714: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #20	-> 0
    //   #21	-> 4
    //   #22	-> 5
    //   #23	-> 7
    //   #24	-> 10
    //   #25	-> 13
    //   #26	-> 16
    //   #27	-> 19
    //   #28	-> 22
    //   #29	-> 25
    //   #30	-> 28
    //   #31	-> 31
    //   #32	-> 34
    //   #33	-> 47
    //   #34	-> 101
    //   #35	-> 113
    //   #36	-> 126
    //   #37	-> 173
    //   #38	-> 183
    //   #39	-> 194
    //   #40	-> 206
    //   #41	-> 218
    //   #42	-> 227
    //   #43	-> 237
    //   #44	-> 249
    //   #45	-> 277
    //   #46	-> 288
    //   #47	-> 316
    //   #48	-> 325
    //   #49	-> 338
    //   #50	-> 370
    //   #51	-> 375
    //   #52	-> 394
    //   #54	-> 400
    //   #55	-> 404
    //   #56	-> 423
    //   #57	-> 448
    //   #56	-> 502
    //   #61	-> 506
    //   #62	-> 510
    //   #63	-> 521
    //   #64	-> 527
    //   #65	-> 537
    //   #66	-> 547
    //   #67	-> 557
    //   #68	-> 567
    //   #69	-> 582
    //   #70	-> 592
    //   #73	-> 602
    //   #74	-> 631
    //   #75	-> 644
    //   #76	-> 659
    //   #77	-> 667
    //   #78	-> 679
    //   #41	-> 687
    //   #83	-> 693
    //   #84	-> 703
    //   #87	-> 714
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   60	38	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   141	25	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   404	102	25	_ent	Lnet/minecraft/world/entity/Entity;
    //   582	20	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   510	92	25	_ent	Lnet/minecraft/world/entity/Entity;
    //   617	27	25	_livingEntity16	Lnet/minecraft/world/entity/LivingEntity;
    //   659	8	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   370	317	24	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   338	349	23	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   221	472	22	index0	I
    //   0	715	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	715	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	708	2	old_skill	D
    //   10	705	4	size	D
    //   13	702	6	ticks	D
    //   16	699	8	HP	D
    //   19	696	10	num1	D
    //   22	693	12	range	D
    //   25	690	14	old_cooldown	D
    //   28	687	16	x_pos	D
    //   31	684	18	y_pos	D
    //   34	681	20	z_pos	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TakumaInoDomainExpansionActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */