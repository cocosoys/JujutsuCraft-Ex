package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class RozetsuDomainExpansionActiveProcedure {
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
    //   34: dconst_0
    //   35: dstore #22
    //   37: aload_0
    //   38: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   41: getfield DomainExpansionRadius : D
    //   44: ldc2_w 2.0
    //   47: dmul
    //   48: dstore #8
    //   50: aload_1
    //   51: instanceof net/minecraft/world/entity/LivingEntity
    //   54: ifeq -> 101
    //   57: aload_1
    //   58: checkcast net/minecraft/world/entity/LivingEntity
    //   61: astore #24
    //   63: aload #24
    //   65: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   68: invokevirtual get : ()Ljava/lang/Object;
    //   71: checkcast net/minecraft/world/effect/MobEffect
    //   74: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   77: ifeq -> 101
    //   80: aload #24
    //   82: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   85: invokevirtual get : ()Ljava/lang/Object;
    //   88: checkcast net/minecraft/world/effect/MobEffect
    //   91: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   94: invokevirtual m_19557_ : ()I
    //   97: i2d
    //   98: goto -> 102
    //   101: dconst_0
    //   102: dstore #4
    //   104: aload_1
    //   105: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   108: ldc 'x_pos_doma'
    //   110: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   113: dstore #18
    //   115: aload_1
    //   116: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   119: ldc 'y_pos_doma'
    //   121: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   124: dstore #22
    //   126: aload_1
    //   127: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   130: ldc 'z_pos_doma'
    //   132: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   135: dstore #20
    //   137: dload #4
    //   139: ldc2_w 10.0
    //   142: drem
    //   143: dconst_0
    //   144: dcmpl
    //   145: ifne -> 455
    //   148: aload_1
    //   149: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   152: ldc 'onlyLiving'
    //   154: iconst_1
    //   155: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   158: new net/minecraft/world/phys/Vec3
    //   161: dup
    //   162: dload #18
    //   164: dload #22
    //   166: dload #20
    //   168: invokespecial <init> : (DDD)V
    //   171: astore #24
    //   173: aload_0
    //   174: ldc net/minecraft/world/entity/Entity
    //   176: new net/minecraft/world/phys/AABB
    //   179: dup
    //   180: aload #24
    //   182: aload #24
    //   184: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   187: dload #8
    //   189: ldc2_w 2.0
    //   192: ddiv
    //   193: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   196: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   201: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   206: astore #25
    //   208: aload #25
    //   210: invokeinterface iterator : ()Ljava/util/Iterator;
    //   215: astore #26
    //   217: aload #26
    //   219: invokeinterface hasNext : ()Z
    //   224: ifeq -> 445
    //   227: aload #26
    //   229: invokeinterface next : ()Ljava/lang/Object;
    //   234: checkcast net/minecraft/world/entity/Entity
    //   237: astore #27
    //   239: aload_1
    //   240: aload #27
    //   242: if_acmpeq -> 442
    //   245: aload_0
    //   246: aload_1
    //   247: aload #27
    //   249: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   252: ifeq -> 442
    //   255: aload #27
    //   257: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   260: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   263: new net/minecraft/resources/ResourceLocation
    //   266: dup
    //   267: ldc 'jujutsucraft:ranged_ammo'
    //   269: invokespecial <init> : (Ljava/lang/String;)V
    //   272: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   275: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   278: ifne -> 442
    //   281: ldc2_w 20.0
    //   284: dstore #6
    //   286: aload #27
    //   288: instanceof net/minecraft/world/entity/LivingEntity
    //   291: ifeq -> 340
    //   294: aload #27
    //   296: checkcast net/minecraft/world/entity/LivingEntity
    //   299: astore #28
    //   301: aload #28
    //   303: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   306: invokevirtual m_5776_ : ()Z
    //   309: ifne -> 340
    //   312: aload #28
    //   314: new net/minecraft/world/effect/MobEffectInstance
    //   317: dup
    //   318: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   321: invokevirtual get : ()Ljava/lang/Object;
    //   324: checkcast net/minecraft/world/effect/MobEffect
    //   327: dload #6
    //   329: d2i
    //   330: iconst_0
    //   331: iconst_0
    //   332: iconst_0
    //   333: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   336: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   339: pop
    //   340: aload #27
    //   342: instanceof net/minecraft/world/entity/LivingEntity
    //   345: ifeq -> 394
    //   348: aload #27
    //   350: checkcast net/minecraft/world/entity/LivingEntity
    //   353: astore #28
    //   355: aload #28
    //   357: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   360: invokevirtual m_5776_ : ()Z
    //   363: ifne -> 394
    //   366: aload #28
    //   368: new net/minecraft/world/effect/MobEffectInstance
    //   371: dup
    //   372: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   375: invokevirtual get : ()Ljava/lang/Object;
    //   378: checkcast net/minecraft/world/effect/MobEffect
    //   381: dload #6
    //   383: d2i
    //   384: iconst_0
    //   385: iconst_0
    //   386: iconst_0
    //   387: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   390: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   393: pop
    //   394: aload #27
    //   396: instanceof net/minecraft/world/entity/LivingEntity
    //   399: ifeq -> 442
    //   402: aload #27
    //   404: checkcast net/minecraft/world/entity/LivingEntity
    //   407: astore #28
    //   409: aload #28
    //   411: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   414: invokevirtual m_5776_ : ()Z
    //   417: ifne -> 442
    //   420: aload #28
    //   422: new net/minecraft/world/effect/MobEffectInstance
    //   425: dup
    //   426: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   429: dload #6
    //   431: d2i
    //   432: iconst_1
    //   433: iconst_0
    //   434: iconst_0
    //   435: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   438: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   441: pop
    //   442: goto -> 217
    //   445: aload_1
    //   446: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   449: ldc 'onlyLiving'
    //   451: iconst_0
    //   452: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   455: aload_1
    //   456: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   459: ldc 'Failed'
    //   461: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   464: ifne -> 630
    //   467: ldc2_w 90.0
    //   470: dload #4
    //   472: ldc2_w 4.0
    //   475: drem
    //   476: dmul
    //   477: invokestatic toRadians : (D)D
    //   480: dstore #10
    //   482: ldc2_w 4.0
    //   485: dload #4
    //   487: dmul
    //   488: dload #8
    //   490: ldc2_w 0.5
    //   493: dmul
    //   494: ldc2_w 5.0
    //   497: dsub
    //   498: drem
    //   499: dstore_2
    //   500: iconst_0
    //   501: istore #24
    //   503: iload #24
    //   505: iconst_4
    //   506: if_icmpge -> 630
    //   509: iconst_0
    //   510: istore #25
    //   512: iload #25
    //   514: bipush #72
    //   516: if_icmpge -> 620
    //   519: invokestatic random : ()D
    //   522: ldc2_w 0.95
    //   525: dcmpg
    //   526: ifge -> 532
    //   529: goto -> 614
    //   532: dload #10
    //   534: ldc2_w 10.0
    //   537: invokestatic random : ()D
    //   540: dmul
    //   541: invokestatic toRadians : (D)D
    //   544: dadd
    //   545: dstore #10
    //   547: dload #18
    //   549: dload #10
    //   551: invokestatic cos : (D)D
    //   554: dload_2
    //   555: dmul
    //   556: dadd
    //   557: dstore #12
    //   559: dload #22
    //   561: ldc2_w 0.1
    //   564: dadd
    //   565: dstore #14
    //   567: dload #20
    //   569: dload #10
    //   571: invokestatic sin : (D)D
    //   574: dload_2
    //   575: dmul
    //   576: dadd
    //   577: dstore #16
    //   579: aload_0
    //   580: instanceof net/minecraft/server/level/ServerLevel
    //   583: ifeq -> 614
    //   586: aload_0
    //   587: checkcast net/minecraft/server/level/ServerLevel
    //   590: astore #26
    //   592: aload #26
    //   594: getstatic net/minecraft/core/particles/ParticleTypes.f_123784_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   597: dload #12
    //   599: dload #14
    //   601: dload #16
    //   603: iconst_1
    //   604: dconst_1
    //   605: dconst_1
    //   606: dconst_1
    //   607: ldc2_w 0.05
    //   610: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   613: pop
    //   614: iinc #25, 1
    //   617: goto -> 512
    //   620: dload_2
    //   621: dconst_1
    //   622: dadd
    //   623: dstore_2
    //   624: iinc #24, 1
    //   627: goto -> 503
    //   630: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #23	-> 0
    //   #24	-> 4
    //   #25	-> 5
    //   #26	-> 7
    //   #27	-> 10
    //   #28	-> 13
    //   #29	-> 16
    //   #30	-> 19
    //   #31	-> 22
    //   #32	-> 25
    //   #33	-> 28
    //   #34	-> 31
    //   #35	-> 34
    //   #36	-> 37
    //   #37	-> 50
    //   #38	-> 104
    //   #39	-> 115
    //   #40	-> 126
    //   #41	-> 137
    //   #42	-> 148
    //   #44	-> 158
    //   #45	-> 173
    //   #46	-> 208
    //   #47	-> 239
    //   #48	-> 245
    //   #49	-> 255
    //   #50	-> 281
    //   #51	-> 286
    //   #52	-> 312
    //   #53	-> 340
    //   #54	-> 366
    //   #55	-> 394
    //   #56	-> 420
    //   #60	-> 442
    //   #62	-> 445
    //   #64	-> 455
    //   #65	-> 467
    //   #66	-> 482
    //   #67	-> 500
    //   #68	-> 509
    //   #69	-> 519
    //   #70	-> 529
    //   #72	-> 532
    //   #73	-> 547
    //   #74	-> 559
    //   #75	-> 567
    //   #76	-> 579
    //   #77	-> 592
    //   #68	-> 614
    //   #79	-> 620
    //   #67	-> 624
    //   #82	-> 630
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   63	38	24	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   301	39	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   355	39	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   409	33	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   239	203	27	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   173	272	24	_center	Lnet/minecraft/world/phys/Vec3;
    //   208	237	25	_entfound	Ljava/util/List;
    //   592	22	26	_level	Lnet/minecraft/server/level/ServerLevel;
    //   512	108	25	index1	I
    //   503	127	24	index0	I
    //   0	631	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	631	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	624	2	distance	D
    //   10	621	4	ticks	D
    //   13	618	6	num1	D
    //   16	615	8	range	D
    //   19	612	10	rad1	D
    //   22	609	12	x_pos	D
    //   25	606	14	y_pos	D
    //   28	603	16	z_pos	D
    //   31	600	18	x_center	D
    //   34	597	20	z_center	D
    //   37	594	22	y_center	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   208	237	25	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\RozetsuDomainExpansionActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */