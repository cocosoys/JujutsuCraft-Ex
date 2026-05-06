package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class ItadoriDomainActiveProcedure {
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
    //   28: aload_0
    //   29: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   32: getfield DomainExpansionRadius : D
    //   35: ldc2_w 2.0
    //   38: dmul
    //   39: dstore #6
    //   41: aload_1
    //   42: instanceof net/minecraft/world/entity/LivingEntity
    //   45: ifeq -> 92
    //   48: aload_1
    //   49: checkcast net/minecraft/world/entity/LivingEntity
    //   52: astore #18
    //   54: aload #18
    //   56: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   59: invokevirtual get : ()Ljava/lang/Object;
    //   62: checkcast net/minecraft/world/effect/MobEffect
    //   65: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   68: ifeq -> 92
    //   71: aload #18
    //   73: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   76: invokevirtual get : ()Ljava/lang/Object;
    //   79: checkcast net/minecraft/world/effect/MobEffect
    //   82: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   85: invokevirtual m_19557_ : ()I
    //   88: i2d
    //   89: goto -> 93
    //   92: dconst_0
    //   93: dstore #4
    //   95: dload #4
    //   97: ldc2_w 20.0
    //   100: drem
    //   101: ldc2_w 5.0
    //   104: dcmpg
    //   105: ifle -> 120
    //   108: aload_1
    //   109: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   112: ldc 'StartDomainAttack'
    //   114: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   117: ifeq -> 300
    //   120: aload_1
    //   121: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   124: ldc 'StartDomainAttack'
    //   126: iconst_0
    //   127: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   130: aload_1
    //   131: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   134: ldc 'skill'
    //   136: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   139: dstore_2
    //   140: aload_1
    //   141: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   144: ldc 'COOLDOWN_TICKS'
    //   146: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   149: dstore #8
    //   151: aload_1
    //   152: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   155: ldc 'COOLDOWN_TICKS'
    //   157: ldc2_w 60.0
    //   160: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   163: aload_1
    //   164: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   167: ldc 'skill'
    //   169: ldc2_w 2108.0
    //   172: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   175: aload_1
    //   176: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   179: ldc 'Damage'
    //   181: ldc2_w 15.0
    //   184: dload #4
    //   186: ldc2_w 20.0
    //   189: drem
    //   190: dadd
    //   191: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   194: aload_1
    //   195: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   198: ldc 'Range'
    //   200: dload #6
    //   202: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   205: aload_1
    //   206: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   209: ldc 'effect'
    //   211: ldc2_w 4.0
    //   214: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   217: aload_1
    //   218: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   221: ldc 'swing'
    //   223: iconst_0
    //   224: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   227: aload_1
    //   228: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   231: ldc 'attack'
    //   233: iconst_0
    //   234: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   237: aload_1
    //   238: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   241: ldc 'DomainAttack'
    //   243: iconst_1
    //   244: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   247: aload_0
    //   248: aload_1
    //   249: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   252: ldc 'x_pos_doma'
    //   254: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   257: aload_1
    //   258: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   261: ldc 'y_pos_doma'
    //   263: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   266: aload_1
    //   267: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   270: ldc 'z_pos_doma'
    //   272: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   275: aload_1
    //   276: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   279: aload_1
    //   280: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   283: ldc 'skill'
    //   285: dload_2
    //   286: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   289: aload_1
    //   290: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   293: ldc 'COOLDOWN_TICKS'
    //   295: dload #8
    //   297: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   300: aload_1
    //   301: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   304: ldc 'Failed'
    //   306: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   309: ifne -> 652
    //   312: aload_1
    //   313: instanceof net/minecraft/world/entity/LivingEntity
    //   316: ifeq -> 362
    //   319: aload_1
    //   320: checkcast net/minecraft/world/entity/LivingEntity
    //   323: astore #18
    //   325: aload #18
    //   327: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   330: invokevirtual get : ()Ljava/lang/Object;
    //   333: checkcast net/minecraft/world/effect/MobEffect
    //   336: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   339: ifeq -> 362
    //   342: aload #18
    //   344: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   347: invokevirtual get : ()Ljava/lang/Object;
    //   350: checkcast net/minecraft/world/effect/MobEffect
    //   353: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   356: invokevirtual m_19557_ : ()I
    //   359: goto -> 363
    //   362: iconst_0
    //   363: bipush #90
    //   365: irem
    //   366: bipush #20
    //   368: if_icmpne -> 652
    //   371: aload_1
    //   372: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   375: ldc 'friend_num'
    //   377: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   380: dconst_0
    //   381: dcmpl
    //   382: ifne -> 397
    //   385: aload_1
    //   386: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   389: ldc 'friend_num'
    //   391: invokestatic random : ()D
    //   394: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   397: iconst_0
    //   398: istore #19
    //   400: iload #19
    //   402: bipush #8
    //   404: if_icmpge -> 652
    //   407: invokestatic random : ()D
    //   410: ldc2_w 0.5
    //   413: dcmpg
    //   414: ifge -> 646
    //   417: invokestatic random : ()D
    //   420: ldc2_w 360.0
    //   423: dmul
    //   424: invokestatic toRadians : (D)D
    //   427: dstore #10
    //   429: aload_1
    //   430: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   433: ldc 'x_pos_doma'
    //   435: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   438: dload #10
    //   440: invokestatic sin : (D)D
    //   443: dload #6
    //   445: ldc2_w 2.0
    //   448: ddiv
    //   449: ldc2_w 4.0
    //   452: dsub
    //   453: dmul
    //   454: dadd
    //   455: invokestatic random : ()D
    //   458: ldc2_w 0.5
    //   461: dmul
    //   462: dadd
    //   463: dstore #12
    //   465: aload_1
    //   466: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   469: ldc 'y_pos_doma'
    //   471: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   474: invokestatic random : ()D
    //   477: ldc2_w 0.5
    //   480: dmul
    //   481: dadd
    //   482: dstore #14
    //   484: aload_1
    //   485: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   488: ldc 'z_pos_doma'
    //   490: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   493: dload #10
    //   495: invokestatic cos : (D)D
    //   498: dload #6
    //   500: ldc2_w 2.0
    //   503: ddiv
    //   504: ldc2_w 4.0
    //   507: dsub
    //   508: dmul
    //   509: dadd
    //   510: invokestatic random : ()D
    //   513: ldc2_w 0.5
    //   516: dmul
    //   517: dadd
    //   518: dstore #16
    //   520: aload_0
    //   521: instanceof net/minecraft/server/level/ServerLevel
    //   524: ifeq -> 646
    //   527: aload_0
    //   528: checkcast net/minecraft/server/level/ServerLevel
    //   531: astore #20
    //   533: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.CROW : Lnet/minecraftforge/registries/RegistryObject;
    //   536: invokevirtual get : ()Ljava/lang/Object;
    //   539: checkcast net/minecraft/world/entity/EntityType
    //   542: aload #20
    //   544: aconst_null
    //   545: aconst_null
    //   546: dload #12
    //   548: dload #14
    //   550: dload #16
    //   552: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   555: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   558: iconst_0
    //   559: iconst_0
    //   560: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   563: astore #21
    //   565: aload #21
    //   567: ifnull -> 646
    //   570: aload #21
    //   572: aload_0
    //   573: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   578: invokeinterface m_188501_ : ()F
    //   583: ldc 360.0
    //   585: fmul
    //   586: invokevirtual m_146922_ : (F)V
    //   589: aload #21
    //   591: instanceof net/mcreator/jujutsucraft/entity/CrowEntity
    //   594: ifeq -> 619
    //   597: aload #21
    //   599: checkcast net/mcreator/jujutsucraft/entity/CrowEntity
    //   602: astore #22
    //   604: aload #22
    //   606: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   609: getstatic net/mcreator/jujutsucraft/entity/CrowEntity.DATA_object : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   612: iconst_1
    //   613: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   616: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   619: aload #21
    //   621: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   624: ldc 'friend_num'
    //   626: aload_1
    //   627: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   630: ldc 'friend_num'
    //   632: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   635: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   638: aload #20
    //   640: aload #21
    //   642: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   645: pop
    //   646: iinc #19, 1
    //   649: goto -> 400
    //   652: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #17	-> 0
    //   #18	-> 4
    //   #19	-> 5
    //   #20	-> 7
    //   #21	-> 10
    //   #22	-> 13
    //   #23	-> 16
    //   #24	-> 19
    //   #25	-> 22
    //   #26	-> 25
    //   #27	-> 28
    //   #28	-> 41
    //   #29	-> 95
    //   #30	-> 120
    //   #31	-> 130
    //   #32	-> 140
    //   #33	-> 151
    //   #34	-> 163
    //   #35	-> 175
    //   #36	-> 194
    //   #37	-> 205
    //   #38	-> 217
    //   #39	-> 227
    //   #40	-> 237
    //   #41	-> 247
    //   #42	-> 279
    //   #43	-> 289
    //   #45	-> 300
    //   #46	-> 312
    //   #47	-> 371
    //   #48	-> 385
    //   #50	-> 397
    //   #51	-> 407
    //   #52	-> 417
    //   #53	-> 429
    //   #54	-> 465
    //   #55	-> 484
    //   #56	-> 520
    //   #57	-> 533
    //   #58	-> 565
    //   #59	-> 570
    //   #60	-> 589
    //   #61	-> 604
    //   #62	-> 619
    //   #63	-> 638
    //   #50	-> 646
    //   #70	-> 652
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   54	38	18	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   325	37	18	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   604	15	22	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/CrowEntity;
    //   565	81	21	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   533	113	20	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   400	252	19	index0	I
    //   0	653	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	653	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	646	2	old_skill	D
    //   10	643	4	ticks	D
    //   13	640	6	range	D
    //   16	637	8	old_cooldown	D
    //   19	634	10	num1	D
    //   22	631	12	x_pos	D
    //   25	628	14	y_pos	D
    //   28	625	16	z_pos	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ItadoriDomainActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */