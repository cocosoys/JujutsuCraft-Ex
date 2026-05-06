package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class MeimeiDomainActiveProcedure {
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
    //   19: aload_0
    //   20: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   23: getfield DomainExpansionRadius : D
    //   26: ldc2_w 2.0
    //   29: dmul
    //   30: dstore #4
    //   32: aload_1
    //   33: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   36: ldc 'Failed'
    //   38: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   41: ifne -> 464
    //   44: aload_1
    //   45: instanceof net/minecraft/world/entity/LivingEntity
    //   48: ifeq -> 94
    //   51: aload_1
    //   52: checkcast net/minecraft/world/entity/LivingEntity
    //   55: astore #12
    //   57: aload #12
    //   59: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   62: invokevirtual get : ()Ljava/lang/Object;
    //   65: checkcast net/minecraft/world/effect/MobEffect
    //   68: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   71: ifeq -> 94
    //   74: aload #12
    //   76: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   79: invokevirtual get : ()Ljava/lang/Object;
    //   82: checkcast net/minecraft/world/effect/MobEffect
    //   85: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   88: invokevirtual m_19557_ : ()I
    //   91: goto -> 95
    //   94: iconst_0
    //   95: bipush #90
    //   97: irem
    //   98: bipush #20
    //   100: if_icmpne -> 464
    //   103: aload_1
    //   104: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   107: ldc 'friend_num'
    //   109: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   112: dconst_0
    //   113: dcmpl
    //   114: ifne -> 129
    //   117: aload_1
    //   118: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   121: ldc 'friend_num'
    //   123: invokestatic random : ()D
    //   126: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   129: iconst_0
    //   130: istore #13
    //   132: iload #13
    //   134: bipush #8
    //   136: if_icmpge -> 464
    //   139: invokestatic random : ()D
    //   142: ldc2_w 0.5
    //   145: dcmpg
    //   146: ifge -> 458
    //   149: invokestatic random : ()D
    //   152: ldc2_w 360.0
    //   155: dmul
    //   156: invokestatic toRadians : (D)D
    //   159: dstore_2
    //   160: aload_1
    //   161: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   164: ldc 'x_pos_doma'
    //   166: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   169: dload_2
    //   170: invokestatic sin : (D)D
    //   173: dload #4
    //   175: ldc2_w 2.0
    //   178: ddiv
    //   179: ldc2_w 4.0
    //   182: dsub
    //   183: dmul
    //   184: dadd
    //   185: invokestatic random : ()D
    //   188: ldc2_w 0.5
    //   191: dmul
    //   192: dadd
    //   193: dstore #6
    //   195: aload_1
    //   196: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   199: ldc 'y_pos_doma'
    //   201: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   204: invokestatic random : ()D
    //   207: ldc2_w 0.5
    //   210: dmul
    //   211: dadd
    //   212: dstore #8
    //   214: aload_1
    //   215: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   218: ldc 'z_pos_doma'
    //   220: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   223: dload_2
    //   224: invokestatic cos : (D)D
    //   227: dload #4
    //   229: ldc2_w 2.0
    //   232: ddiv
    //   233: ldc2_w 4.0
    //   236: dsub
    //   237: dmul
    //   238: dadd
    //   239: invokestatic random : ()D
    //   242: ldc2_w 0.5
    //   245: dmul
    //   246: dadd
    //   247: dstore #10
    //   249: aload_0
    //   250: instanceof net/minecraft/server/level/ServerLevel
    //   253: ifeq -> 458
    //   256: aload_0
    //   257: checkcast net/minecraft/server/level/ServerLevel
    //   260: astore #14
    //   262: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.CROW : Lnet/minecraftforge/registries/RegistryObject;
    //   265: invokevirtual get : ()Ljava/lang/Object;
    //   268: checkcast net/minecraft/world/entity/EntityType
    //   271: aload #14
    //   273: aconst_null
    //   274: aconst_null
    //   275: dload #6
    //   277: dload #8
    //   279: dload #10
    //   281: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   284: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   287: iconst_0
    //   288: iconst_0
    //   289: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   292: astore #15
    //   294: aload #15
    //   296: ifnull -> 458
    //   299: aload #15
    //   301: aload_0
    //   302: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   307: invokeinterface m_188501_ : ()F
    //   312: ldc 360.0
    //   314: fmul
    //   315: invokevirtual m_146922_ : (F)V
    //   318: aload #15
    //   320: instanceof net/mcreator/jujutsucraft/entity/CrowEntity
    //   323: ifeq -> 348
    //   326: aload #15
    //   328: checkcast net/mcreator/jujutsucraft/entity/CrowEntity
    //   331: astore #16
    //   333: aload #16
    //   335: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   338: getstatic net/mcreator/jujutsucraft/entity/CrowEntity.DATA_object : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   341: iconst_1
    //   342: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   345: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   348: aload #15
    //   350: instanceof net/minecraft/world/entity/TamableAnimal
    //   353: ifeq -> 383
    //   356: aload #15
    //   358: checkcast net/minecraft/world/entity/TamableAnimal
    //   361: astore #16
    //   363: aload_1
    //   364: instanceof net/minecraft/world/entity/player/Player
    //   367: ifeq -> 383
    //   370: aload_1
    //   371: checkcast net/minecraft/world/entity/player/Player
    //   374: astore #17
    //   376: aload #16
    //   378: aload #17
    //   380: invokevirtual m_21828_ : (Lnet/minecraft/world/entity/player/Player;)V
    //   383: aload #15
    //   385: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   388: ldc 'OWNER_UUID'
    //   390: aload_1
    //   391: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   394: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   397: aload #15
    //   399: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   402: ldc 'friend_num'
    //   404: aload_1
    //   405: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   408: ldc 'friend_num'
    //   410: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   413: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   416: aload #15
    //   418: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   421: ldc 'Player'
    //   423: aload_1
    //   424: instanceof net/minecraft/world/entity/player/Player
    //   427: ifne -> 442
    //   430: aload_1
    //   431: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   434: ldc 'Player'
    //   436: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   439: ifeq -> 446
    //   442: iconst_1
    //   443: goto -> 447
    //   446: iconst_0
    //   447: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   450: aload #14
    //   452: aload #15
    //   454: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   457: pop
    //   458: iinc #13, 1
    //   461: goto -> 132
    //   464: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #19	-> 0
    //   #20	-> 4
    //   #21	-> 5
    //   #22	-> 7
    //   #23	-> 10
    //   #24	-> 13
    //   #25	-> 16
    //   #26	-> 19
    //   #27	-> 32
    //   #28	-> 44
    //   #29	-> 103
    //   #30	-> 117
    //   #32	-> 129
    //   #33	-> 139
    //   #34	-> 149
    //   #35	-> 160
    //   #36	-> 195
    //   #37	-> 214
    //   #38	-> 249
    //   #39	-> 262
    //   #40	-> 294
    //   #41	-> 299
    //   #42	-> 318
    //   #43	-> 333
    //   #44	-> 348
    //   #45	-> 376
    //   #46	-> 383
    //   #47	-> 397
    //   #48	-> 416
    //   #49	-> 450
    //   #32	-> 458
    //   #56	-> 464
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   57	37	12	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   333	15	16	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/CrowEntity;
    //   363	20	16	_toTame	Lnet/minecraft/world/entity/TamableAnimal;
    //   376	7	17	_owner	Lnet/minecraft/world/entity/player/Player;
    //   294	164	15	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   262	196	14	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   132	332	13	index0	I
    //   0	465	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	465	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	458	2	num1	D
    //   10	455	4	range	D
    //   13	452	6	x_pos	D
    //   16	449	8	y_pos	D
    //   19	446	10	z_pos	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\MeimeiDomainActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */