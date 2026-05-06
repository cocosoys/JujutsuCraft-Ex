package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class BulletDomainHit2Procedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: dconst_0
    //   10: dstore #4
    //   12: dconst_0
    //   13: dstore #6
    //   15: dconst_0
    //   16: dstore #8
    //   18: dconst_0
    //   19: dstore #10
    //   21: dconst_0
    //   22: dstore #12
    //   24: aconst_null
    //   25: astore #14
    //   27: aload_1
    //   28: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   31: ldc 'cnt_bullet_hit'
    //   33: aload_1
    //   34: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   37: ldc 'cnt_bullet_hit'
    //   39: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   42: dconst_1
    //   43: dadd
    //   44: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   47: aload_1
    //   48: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   51: ldc 'cnt_bullet_hit'
    //   53: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   56: dconst_1
    //   57: dcmpl
    //   58: ifle -> 582
    //   61: aload_1
    //   62: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   65: ldc 'cnt_bullet_hit'
    //   67: ldc2_w -15.0
    //   70: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   73: aload_1
    //   74: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   77: ldc 'NameRanged_ranged'
    //   79: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   82: dconst_0
    //   83: dcmpl
    //   84: ifeq -> 582
    //   87: aload_0
    //   88: aload_1
    //   89: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   92: ifeq -> 582
    //   95: aload_0
    //   96: aload_1
    //   97: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   100: ldc 'OWNER_UUID'
    //   102: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   105: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   108: astore #14
    //   110: aload_1
    //   111: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   114: ldc 'NameRanged_ranged'
    //   116: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   119: aload #14
    //   121: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   124: ldc 'NameRanged'
    //   126: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   129: dcmpl
    //   130: ifne -> 582
    //   133: aload #14
    //   135: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   138: ldc 'Failed'
    //   140: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   143: ifne -> 582
    //   146: aload #14
    //   148: instanceof net/minecraft/world/entity/LivingEntity
    //   151: ifeq -> 582
    //   154: aload #14
    //   156: checkcast net/minecraft/world/entity/LivingEntity
    //   159: astore #15
    //   161: aload #15
    //   163: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   166: invokevirtual get : ()Ljava/lang/Object;
    //   169: checkcast net/minecraft/world/effect/MobEffect
    //   172: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   175: ifeq -> 582
    //   178: new net/minecraft/world/phys/Vec3
    //   181: dup
    //   182: aload #14
    //   184: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   187: ldc 'x_pos_doma'
    //   189: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   192: aload #14
    //   194: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   197: ldc 'y_pos_doma'
    //   199: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   202: aload #14
    //   204: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   207: ldc 'z_pos_doma'
    //   209: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   212: invokespecial <init> : (DDD)V
    //   215: astore #16
    //   217: aload_0
    //   218: ldc net/minecraft/world/entity/Entity
    //   220: new net/minecraft/world/phys/AABB
    //   223: dup
    //   224: aload #16
    //   226: aload #16
    //   228: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   231: aload_0
    //   232: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   235: getfield DomainExpansionRadius : D
    //   238: aload #14
    //   240: instanceof net/minecraft/world/entity/LivingEntity
    //   243: ifeq -> 290
    //   246: aload #14
    //   248: checkcast net/minecraft/world/entity/LivingEntity
    //   251: astore #18
    //   253: aload #18
    //   255: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   258: invokevirtual get : ()Ljava/lang/Object;
    //   261: checkcast net/minecraft/world/effect/MobEffect
    //   264: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   267: ifeq -> 290
    //   270: aload #18
    //   272: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   275: invokevirtual get : ()Ljava/lang/Object;
    //   278: checkcast net/minecraft/world/effect/MobEffect
    //   281: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   284: invokevirtual m_19564_ : ()I
    //   287: goto -> 291
    //   290: iconst_0
    //   291: ifle -> 299
    //   294: bipush #6
    //   296: goto -> 300
    //   299: iconst_2
    //   300: i2d
    //   301: dmul
    //   302: ldc2_w 2.0
    //   305: ddiv
    //   306: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   309: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   314: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   319: astore #17
    //   321: aload #17
    //   323: invokeinterface iterator : ()Ljava/util/Iterator;
    //   328: astore #18
    //   330: aload #18
    //   332: invokeinterface hasNext : ()Z
    //   337: ifeq -> 582
    //   340: aload #18
    //   342: invokeinterface next : ()Ljava/lang/Object;
    //   347: checkcast net/minecraft/world/entity/Entity
    //   350: astore #19
    //   352: aload_1
    //   353: aload #19
    //   355: if_acmpeq -> 579
    //   358: aload_0
    //   359: aload_1
    //   360: aload #19
    //   362: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   365: ifeq -> 579
    //   368: aload_0
    //   369: aload_1
    //   370: aload #19
    //   372: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   375: ifeq -> 579
    //   378: aload #19
    //   380: invokevirtual m_20185_ : ()D
    //   383: aload #19
    //   385: invokevirtual m_20205_ : ()F
    //   388: f2d
    //   389: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   392: ldc2_w -0.5
    //   395: ldc2_w 0.5
    //   398: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   401: dmul
    //   402: dadd
    //   403: dstore #4
    //   405: aload #19
    //   407: invokevirtual m_20186_ : ()D
    //   410: aload #19
    //   412: invokevirtual m_20206_ : ()F
    //   415: f2d
    //   416: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   419: dconst_0
    //   420: dconst_1
    //   421: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   424: dmul
    //   425: dadd
    //   426: dstore #6
    //   428: aload #19
    //   430: invokevirtual m_20189_ : ()D
    //   433: aload #19
    //   435: invokevirtual m_20205_ : ()F
    //   438: f2d
    //   439: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   442: ldc2_w -0.5
    //   445: ldc2_w 0.5
    //   448: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   451: dmul
    //   452: dadd
    //   453: dstore #8
    //   455: aload_1
    //   456: astore #20
    //   458: aload #20
    //   460: dload #4
    //   462: aload_1
    //   463: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   466: invokevirtual m_7096_ : ()D
    //   469: dsub
    //   470: dload #6
    //   472: aload_1
    //   473: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   476: invokevirtual m_7098_ : ()D
    //   479: dsub
    //   480: dload #8
    //   482: aload_1
    //   483: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   486: invokevirtual m_7094_ : ()D
    //   489: dsub
    //   490: invokevirtual m_6021_ : (DDD)V
    //   493: aload #20
    //   495: instanceof net/minecraft/server/level/ServerPlayer
    //   498: ifeq -> 556
    //   501: aload #20
    //   503: checkcast net/minecraft/server/level/ServerPlayer
    //   506: astore #21
    //   508: aload #21
    //   510: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   513: dload #4
    //   515: aload_1
    //   516: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   519: invokevirtual m_7096_ : ()D
    //   522: dsub
    //   523: dload #6
    //   525: aload_1
    //   526: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   529: invokevirtual m_7098_ : ()D
    //   532: dsub
    //   533: dload #8
    //   535: aload_1
    //   536: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   539: invokevirtual m_7094_ : ()D
    //   542: dsub
    //   543: aload #20
    //   545: invokevirtual m_146908_ : ()F
    //   548: aload #20
    //   550: invokevirtual m_146909_ : ()F
    //   553: invokevirtual m_9774_ : (DDDFF)V
    //   556: aload_1
    //   557: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   560: new net/minecraft/world/phys/Vec3
    //   563: dup
    //   564: dload #4
    //   566: dload #6
    //   568: dload #8
    //   570: invokespecial <init> : (DDD)V
    //   573: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   576: goto -> 582
    //   579: goto -> 330
    //   582: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #20	-> 0
    //   #21	-> 4
    //   #22	-> 5
    //   #23	-> 7
    //   #24	-> 9
    //   #25	-> 12
    //   #26	-> 15
    //   #27	-> 18
    //   #28	-> 21
    //   #29	-> 24
    //   #30	-> 27
    //   #31	-> 47
    //   #32	-> 61
    //   #33	-> 73
    //   #34	-> 87
    //   #35	-> 95
    //   #36	-> 110
    //   #37	-> 146
    //   #39	-> 178
    //   #40	-> 217
    //   #44	-> 231
    //   #40	-> 232
    //   #41	-> 238
    //   #42	-> 294
    //   #43	-> 299
    //   #40	-> 306
    //   #45	-> 321
    //   #46	-> 352
    //   #47	-> 358
    //   #48	-> 378
    //   #49	-> 405
    //   #50	-> 428
    //   #52	-> 455
    //   #53	-> 458
    //   #54	-> 493
    //   #55	-> 508
    //   #57	-> 556
    //   #58	-> 576
    //   #61	-> 579
    //   #68	-> 582
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   253	37	18	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   508	48	21	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   458	98	20	_ent	Lnet/minecraft/world/entity/Entity;
    //   352	227	19	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   217	365	16	_center	Lnet/minecraft/world/phys/Vec3;
    //   321	261	17	_entfound	Ljava/util/List;
    //   161	421	15	_livEnt10	Lnet/minecraft/world/entity/LivingEntity;
    //   0	583	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	583	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	576	2	logic_a	Z
    //   9	574	3	logic_b	Z
    //   12	571	4	x_pos	D
    //   15	568	6	y_pos	D
    //   18	565	8	z_pos	D
    //   21	562	10	range	D
    //   24	559	12	dis	D
    //   27	556	14	entity_a	Lnet/minecraft/world/entity/Entity;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   321	261	17	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BulletDomainHit2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */