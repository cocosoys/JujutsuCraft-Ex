package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class HorizonOfTheCaptivatingSkandhaActiveProcedure {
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
    //   31: aload_0
    //   32: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   35: getfield DomainExpansionRadius : D
    //   38: ldc2_w 2.0
    //   41: dmul
    //   42: dstore #10
    //   44: aload_1
    //   45: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   48: ldc 'Failed'
    //   50: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   53: ifne -> 797
    //   56: aload_1
    //   57: instanceof net/minecraft/world/entity/LivingEntity
    //   60: ifeq -> 106
    //   63: aload_1
    //   64: checkcast net/minecraft/world/entity/LivingEntity
    //   67: astore #20
    //   69: aload #20
    //   71: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   74: invokevirtual get : ()Ljava/lang/Object;
    //   77: checkcast net/minecraft/world/effect/MobEffect
    //   80: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   83: ifeq -> 106
    //   86: aload #20
    //   88: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   91: invokevirtual get : ()Ljava/lang/Object;
    //   94: checkcast net/minecraft/world/effect/MobEffect
    //   97: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   100: invokevirtual m_19557_ : ()I
    //   103: goto -> 107
    //   106: iconst_0
    //   107: bipush #90
    //   109: irem
    //   110: bipush #20
    //   112: if_icmpne -> 797
    //   115: bipush #20
    //   117: aload_1
    //   118: instanceof net/minecraft/world/entity/LivingEntity
    //   121: ifeq -> 155
    //   124: aload_1
    //   125: checkcast net/minecraft/world/entity/LivingEntity
    //   128: astore #21
    //   130: aload #21
    //   132: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   135: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   138: ifeq -> 155
    //   141: aload #21
    //   143: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   146: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   149: invokevirtual m_19564_ : ()I
    //   152: goto -> 156
    //   155: iconst_0
    //   156: iconst_5
    //   157: imul
    //   158: iadd
    //   159: i2d
    //   160: dstore #6
    //   162: aload_1
    //   163: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   166: ldc 'skill'
    //   168: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   171: dstore_2
    //   172: aload_1
    //   173: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   176: ldc 'COOLDOWN_TICKS'
    //   178: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   181: dstore #12
    //   183: aload_1
    //   184: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   187: ldc 'skill'
    //   189: ldc2_w 809.0
    //   192: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   195: aload_1
    //   196: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   199: ldc 'COOLDOWN_TICKS'
    //   201: ldc2_w 125.0
    //   204: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   207: iconst_0
    //   208: istore #21
    //   210: iload #21
    //   212: bipush #8
    //   214: if_icmpge -> 776
    //   217: invokestatic random : ()D
    //   220: ldc2_w 0.5
    //   223: dcmpg
    //   224: ifge -> 770
    //   227: invokestatic random : ()D
    //   230: ldc2_w 360.0
    //   233: dmul
    //   234: invokestatic toRadians : (D)D
    //   237: dstore #8
    //   239: aload_1
    //   240: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   243: ldc 'x_pos_doma'
    //   245: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   248: dload #8
    //   250: invokestatic sin : (D)D
    //   253: dload #10
    //   255: ldc2_w 2.0
    //   258: ddiv
    //   259: ldc2_w 4.0
    //   262: dsub
    //   263: dmul
    //   264: dadd
    //   265: dstore #14
    //   267: aload_1
    //   268: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   271: ldc 'y_pos_doma'
    //   273: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   276: dstore #16
    //   278: aload_1
    //   279: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   282: ldc 'z_pos_doma'
    //   284: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   287: dload #8
    //   289: invokestatic cos : (D)D
    //   292: dload #10
    //   294: ldc2_w 2.0
    //   297: ddiv
    //   298: ldc2_w 4.0
    //   301: dsub
    //   302: dmul
    //   303: dadd
    //   304: dstore #18
    //   306: ldc2_w 0.5
    //   309: invokestatic random : ()D
    //   312: dadd
    //   313: dstore #4
    //   315: aload_0
    //   316: instanceof net/minecraft/server/level/ServerLevel
    //   319: ifeq -> 770
    //   322: aload_0
    //   323: checkcast net/minecraft/server/level/ServerLevel
    //   326: astore #22
    //   328: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.SEA_SERPENT : Lnet/minecraftforge/registries/RegistryObject;
    //   331: invokevirtual get : ()Ljava/lang/Object;
    //   334: checkcast net/minecraft/world/entity/EntityType
    //   337: aload #22
    //   339: aconst_null
    //   340: aconst_null
    //   341: dload #14
    //   343: dload #16
    //   345: dload #18
    //   347: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   350: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   353: iconst_0
    //   354: iconst_0
    //   355: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   358: astore #23
    //   360: aload #23
    //   362: ifnull -> 770
    //   365: aload #23
    //   367: aload_0
    //   368: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   373: invokeinterface m_188501_ : ()F
    //   378: ldc 360.0
    //   380: fmul
    //   381: invokevirtual m_146922_ : (F)V
    //   384: aload_1
    //   385: aload #23
    //   387: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   390: aload #23
    //   392: astore #24
    //   394: aload #24
    //   396: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   399: invokevirtual m_5776_ : ()Z
    //   402: ifne -> 496
    //   405: aload #24
    //   407: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   410: ifnull -> 496
    //   413: aload #24
    //   415: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   418: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   421: new net/minecraft/commands/CommandSourceStack
    //   424: dup
    //   425: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   428: aload #24
    //   430: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   433: aload #24
    //   435: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   438: aload #24
    //   440: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   443: instanceof net/minecraft/server/level/ServerLevel
    //   446: ifeq -> 460
    //   449: aload #24
    //   451: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   454: checkcast net/minecraft/server/level/ServerLevel
    //   457: goto -> 461
    //   460: aconst_null
    //   461: iconst_4
    //   462: aload #24
    //   464: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   467: invokeinterface getString : ()Ljava/lang/String;
    //   472: aload #24
    //   474: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   477: aload #24
    //   479: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   482: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   485: aload #24
    //   487: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   490: ldc 'data merge entity @s {NoAI:1b}'
    //   492: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   495: pop
    //   496: aload #23
    //   498: astore #24
    //   500: aload #24
    //   502: dload #8
    //   504: invokestatic toDegrees : (D)D
    //   507: d2f
    //   508: invokevirtual m_146922_ : (F)V
    //   511: aload #24
    //   513: fconst_0
    //   514: invokevirtual m_146926_ : (F)V
    //   517: aload #24
    //   519: aload #24
    //   521: invokevirtual m_146908_ : ()F
    //   524: invokevirtual m_5618_ : (F)V
    //   527: aload #24
    //   529: aload #24
    //   531: invokevirtual m_146908_ : ()F
    //   534: invokevirtual m_5616_ : (F)V
    //   537: aload #24
    //   539: aload #24
    //   541: invokevirtual m_146908_ : ()F
    //   544: putfield f_19859_ : F
    //   547: aload #24
    //   549: aload #24
    //   551: invokevirtual m_146909_ : ()F
    //   554: putfield f_19860_ : F
    //   557: aload #24
    //   559: instanceof net/minecraft/world/entity/LivingEntity
    //   562: ifeq -> 592
    //   565: aload #24
    //   567: checkcast net/minecraft/world/entity/LivingEntity
    //   570: astore #25
    //   572: aload #25
    //   574: aload #25
    //   576: invokevirtual m_146908_ : ()F
    //   579: putfield f_20884_ : F
    //   582: aload #25
    //   584: aload #25
    //   586: invokevirtual m_146908_ : ()F
    //   589: putfield f_20886_ : F
    //   592: aload #23
    //   594: instanceof net/minecraft/world/entity/LivingEntity
    //   597: ifeq -> 634
    //   600: aload #23
    //   602: checkcast net/minecraft/world/entity/LivingEntity
    //   605: astore #24
    //   607: aload #24
    //   609: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   612: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   615: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   618: ifeq -> 634
    //   621: aload #24
    //   623: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   626: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   629: dload #6
    //   631: invokevirtual m_22100_ : (D)V
    //   634: aload #23
    //   636: instanceof net/minecraft/world/entity/LivingEntity
    //   639: ifeq -> 657
    //   642: aload #23
    //   644: checkcast net/minecraft/world/entity/LivingEntity
    //   647: astore #24
    //   649: aload #24
    //   651: dload #6
    //   653: d2f
    //   654: invokevirtual m_21153_ : (F)V
    //   657: aload #23
    //   659: instanceof net/minecraft/world/entity/LivingEntity
    //   662: ifeq -> 724
    //   665: aload #23
    //   667: checkcast net/minecraft/world/entity/LivingEntity
    //   670: astore #24
    //   672: aload #24
    //   674: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   677: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   680: invokevirtual get : ()Ljava/lang/Object;
    //   683: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   686: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   689: ifeq -> 724
    //   692: aload #24
    //   694: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   697: invokevirtual get : ()Ljava/lang/Object;
    //   700: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   703: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   706: ldc2_w 5.0
    //   709: invokestatic random : ()D
    //   712: ldc2_w 7.5
    //   715: dmul
    //   716: dadd
    //   717: ldc2_w 0.1
    //   720: dmul
    //   721: invokevirtual m_22100_ : (D)V
    //   724: aload #23
    //   726: instanceof net/mcreator/jujutsucraft/entity/SeaSerpentEntity
    //   729: ifeq -> 762
    //   732: aload #23
    //   734: checkcast net/mcreator/jujutsucraft/entity/SeaSerpentEntity
    //   737: astore #24
    //   739: aload #24
    //   741: invokestatic random : ()D
    //   744: ldc2_w 3.0
    //   747: dmul
    //   748: invokestatic ceil : (D)D
    //   751: invokestatic round : (D)J
    //   754: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   759: invokevirtual setTexture : (Ljava/lang/String;)V
    //   762: aload #22
    //   764: aload #23
    //   766: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   769: pop
    //   770: iinc #21, 1
    //   773: goto -> 210
    //   776: aload_1
    //   777: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   780: ldc 'skill'
    //   782: dload_2
    //   783: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   786: aload_1
    //   787: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   790: ldc 'COOLDOWN_TICKS'
    //   792: dload #12
    //   794: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   797: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #22	-> 0
    //   #23	-> 4
    //   #24	-> 5
    //   #25	-> 7
    //   #26	-> 10
    //   #27	-> 13
    //   #28	-> 16
    //   #29	-> 19
    //   #30	-> 22
    //   #31	-> 25
    //   #32	-> 28
    //   #33	-> 31
    //   #34	-> 44
    //   #35	-> 56
    //   #36	-> 115
    //   #37	-> 162
    //   #38	-> 172
    //   #39	-> 183
    //   #40	-> 195
    //   #41	-> 207
    //   #42	-> 217
    //   #43	-> 227
    //   #44	-> 239
    //   #45	-> 267
    //   #46	-> 278
    //   #47	-> 306
    //   #48	-> 315
    //   #49	-> 328
    //   #50	-> 360
    //   #51	-> 365
    //   #52	-> 384
    //   #54	-> 390
    //   #55	-> 394
    //   #56	-> 413
    //   #57	-> 438
    //   #56	-> 492
    //   #61	-> 496
    //   #62	-> 500
    //   #63	-> 511
    //   #64	-> 517
    //   #65	-> 527
    //   #66	-> 537
    //   #67	-> 547
    //   #68	-> 557
    //   #69	-> 572
    //   #70	-> 582
    //   #73	-> 592
    //   #74	-> 621
    //   #75	-> 634
    //   #76	-> 649
    //   #77	-> 657
    //   #78	-> 692
    //   #79	-> 724
    //   #80	-> 739
    //   #81	-> 762
    //   #41	-> 770
    //   #86	-> 776
    //   #87	-> 786
    //   #90	-> 797
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   69	37	20	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   130	25	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   394	102	24	_ent	Lnet/minecraft/world/entity/Entity;
    //   572	20	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   500	92	24	_ent	Lnet/minecraft/world/entity/Entity;
    //   607	27	24	_livingEntity16	Lnet/minecraft/world/entity/LivingEntity;
    //   649	8	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   672	52	24	_livingEntity20	Lnet/minecraft/world/entity/LivingEntity;
    //   739	23	24	animatable	Lnet/mcreator/jujutsucraft/entity/SeaSerpentEntity;
    //   360	410	23	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   328	442	22	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   210	566	21	index0	I
    //   0	798	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	798	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	791	2	old_skill	D
    //   10	788	4	size	D
    //   13	785	6	HP	D
    //   16	782	8	num1	D
    //   19	779	10	range	D
    //   22	776	12	old_cooldown	D
    //   25	773	14	x_pos	D
    //   28	770	16	y_pos	D
    //   31	767	18	z_pos	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\HorizonOfTheCaptivatingSkandhaActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */