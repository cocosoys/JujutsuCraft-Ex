package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class CeremonialSeaofLightActiveProcedure {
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
    //   15: dconst_0
    //   16: dstore #14
    //   18: dconst_0
    //   19: dstore #16
    //   21: dconst_0
    //   22: dstore #18
    //   24: dconst_0
    //   25: dstore #20
    //   27: dconst_0
    //   28: dstore #22
    //   30: aload_0
    //   31: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   34: getfield DomainExpansionRadius : D
    //   37: ldc2_w 2.0
    //   40: dmul
    //   41: dstore #14
    //   43: aload #7
    //   45: instanceof net/minecraft/world/entity/LivingEntity
    //   48: ifeq -> 96
    //   51: aload #7
    //   53: checkcast net/minecraft/world/entity/LivingEntity
    //   56: astore #24
    //   58: aload #24
    //   60: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   63: invokevirtual get : ()Ljava/lang/Object;
    //   66: checkcast net/minecraft/world/effect/MobEffect
    //   69: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   72: ifeq -> 96
    //   75: aload #24
    //   77: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   80: invokevirtual get : ()Ljava/lang/Object;
    //   83: checkcast net/minecraft/world/effect/MobEffect
    //   86: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   89: invokevirtual m_19557_ : ()I
    //   92: i2d
    //   93: goto -> 97
    //   96: dconst_0
    //   97: dstore #10
    //   99: dload #10
    //   101: ldc2_w 10.0
    //   104: drem
    //   105: dconst_0
    //   106: dcmpl
    //   107: ifne -> 385
    //   110: aload #7
    //   112: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   115: ldc 'onlyLiving'
    //   117: iconst_1
    //   118: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   121: new net/minecraft/world/phys/Vec3
    //   124: dup
    //   125: aload #7
    //   127: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   130: ldc 'x_pos_doma'
    //   132: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   135: aload #7
    //   137: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   140: ldc 'y_pos_doma'
    //   142: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   145: aload #7
    //   147: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   150: ldc 'z_pos_doma'
    //   152: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   155: invokespecial <init> : (DDD)V
    //   158: astore #24
    //   160: aload_0
    //   161: ldc net/minecraft/world/entity/Entity
    //   163: new net/minecraft/world/phys/AABB
    //   166: dup
    //   167: aload #24
    //   169: aload #24
    //   171: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   174: dload #14
    //   176: ldc2_w 2.0
    //   179: ddiv
    //   180: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   183: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   188: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   193: astore #25
    //   195: aload #25
    //   197: invokeinterface iterator : ()Ljava/util/Iterator;
    //   202: astore #26
    //   204: aload #26
    //   206: invokeinterface hasNext : ()Z
    //   211: ifeq -> 374
    //   214: aload #26
    //   216: invokeinterface next : ()Ljava/lang/Object;
    //   221: checkcast net/minecraft/world/entity/Entity
    //   224: astore #27
    //   226: aload #7
    //   228: aload #27
    //   230: if_acmpeq -> 371
    //   233: aload_0
    //   234: aload #7
    //   236: aload #27
    //   238: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   241: ifeq -> 371
    //   244: aload #27
    //   246: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   249: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   252: new net/minecraft/resources/ResourceLocation
    //   255: dup
    //   256: ldc 'jujutsucraft:ranged_ammo'
    //   258: invokespecial <init> : (Ljava/lang/String;)V
    //   261: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   264: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   267: ifne -> 371
    //   270: ldc2_w 20.0
    //   273: dstore #12
    //   275: aload #27
    //   277: instanceof net/minecraft/world/entity/LivingEntity
    //   280: ifeq -> 323
    //   283: aload #27
    //   285: checkcast net/minecraft/world/entity/LivingEntity
    //   288: astore #28
    //   290: aload #28
    //   292: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   295: invokevirtual m_5776_ : ()Z
    //   298: ifne -> 323
    //   301: aload #28
    //   303: new net/minecraft/world/effect/MobEffectInstance
    //   306: dup
    //   307: getstatic net/minecraft/world/effect/MobEffects.f_19613_ : Lnet/minecraft/world/effect/MobEffect;
    //   310: dload #12
    //   312: d2i
    //   313: iconst_4
    //   314: iconst_0
    //   315: iconst_0
    //   316: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   319: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   322: pop
    //   323: aload #27
    //   325: instanceof net/minecraft/world/entity/LivingEntity
    //   328: ifeq -> 371
    //   331: aload #27
    //   333: checkcast net/minecraft/world/entity/LivingEntity
    //   336: astore #28
    //   338: aload #28
    //   340: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   343: invokevirtual m_5776_ : ()Z
    //   346: ifne -> 371
    //   349: aload #28
    //   351: new net/minecraft/world/effect/MobEffectInstance
    //   354: dup
    //   355: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   358: dload #12
    //   360: d2i
    //   361: iconst_2
    //   362: iconst_0
    //   363: iconst_0
    //   364: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   367: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   370: pop
    //   371: goto -> 204
    //   374: aload #7
    //   376: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   379: ldc 'onlyLiving'
    //   381: iconst_0
    //   382: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   385: aload #7
    //   387: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   390: ldc 'Failed'
    //   392: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   395: ifeq -> 449
    //   398: aload #7
    //   400: invokevirtual m_20096_ : ()Z
    //   403: ifeq -> 653
    //   406: aload_0
    //   407: instanceof net/minecraft/server/level/ServerLevel
    //   410: ifeq -> 446
    //   413: aload_0
    //   414: checkcast net/minecraft/server/level/ServerLevel
    //   417: astore #24
    //   419: aload #24
    //   421: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_FLOWER : Lnet/minecraftforge/registries/RegistryObject;
    //   424: invokevirtual get : ()Ljava/lang/Object;
    //   427: checkcast net/minecraft/core/particles/SimpleParticleType
    //   430: dload_1
    //   431: dload_3
    //   432: dload #5
    //   434: bipush #20
    //   436: dconst_1
    //   437: dconst_0
    //   438: dconst_1
    //   439: ldc2_w 0.05
    //   442: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   445: pop
    //   446: goto -> 653
    //   449: ldc2_w 90.0
    //   452: dload #10
    //   454: ldc2_w 4.0
    //   457: drem
    //   458: dmul
    //   459: invokestatic toRadians : (D)D
    //   462: dstore #16
    //   464: ldc2_w 4.0
    //   467: dload #10
    //   469: dmul
    //   470: dload #14
    //   472: ldc2_w 0.5
    //   475: dmul
    //   476: ldc2_w 5.0
    //   479: dsub
    //   480: drem
    //   481: dstore #8
    //   483: iconst_0
    //   484: istore #24
    //   486: iload #24
    //   488: iconst_5
    //   489: if_icmpge -> 653
    //   492: iconst_0
    //   493: istore #25
    //   495: iload #25
    //   497: bipush #72
    //   499: if_icmpge -> 641
    //   502: invokestatic random : ()D
    //   505: ldc2_w 0.9
    //   508: dcmpg
    //   509: ifge -> 515
    //   512: goto -> 635
    //   515: dload #16
    //   517: ldc2_w 10.0
    //   520: invokestatic random : ()D
    //   523: dmul
    //   524: invokestatic toRadians : (D)D
    //   527: dadd
    //   528: dstore #16
    //   530: aload #7
    //   532: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   535: ldc 'x_pos_doma'
    //   537: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   540: dload #16
    //   542: invokestatic cos : (D)D
    //   545: dload #8
    //   547: dmul
    //   548: dadd
    //   549: dstore #18
    //   551: aload #7
    //   553: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   556: ldc 'y_pos_doma'
    //   558: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   561: ldc2_w 0.1
    //   564: dadd
    //   565: dstore #20
    //   567: aload #7
    //   569: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   572: ldc 'z_pos_doma'
    //   574: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   577: dload #16
    //   579: invokestatic sin : (D)D
    //   582: dload #8
    //   584: dmul
    //   585: dadd
    //   586: dstore #22
    //   588: aload_0
    //   589: instanceof net/minecraft/server/level/ServerLevel
    //   592: ifeq -> 635
    //   595: aload_0
    //   596: checkcast net/minecraft/server/level/ServerLevel
    //   599: astore #26
    //   601: aload #26
    //   603: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_FLOWER : Lnet/minecraftforge/registries/RegistryObject;
    //   606: invokevirtual get : ()Ljava/lang/Object;
    //   609: checkcast net/minecraft/core/particles/SimpleParticleType
    //   612: dload #18
    //   614: dload #20
    //   616: dload #22
    //   618: iconst_1
    //   619: ldc2_w 0.2
    //   622: ldc2_w 0.1
    //   625: ldc2_w 0.2
    //   628: ldc2_w 0.01
    //   631: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   634: pop
    //   635: iinc #25, 1
    //   638: goto -> 495
    //   641: dload #8
    //   643: dconst_1
    //   644: dadd
    //   645: dstore #8
    //   647: iinc #24, 1
    //   650: goto -> 486
    //   653: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #24	-> 0
    //   #25	-> 5
    //   #26	-> 6
    //   #27	-> 9
    //   #28	-> 12
    //   #29	-> 15
    //   #30	-> 18
    //   #31	-> 21
    //   #32	-> 24
    //   #33	-> 27
    //   #34	-> 30
    //   #35	-> 43
    //   #36	-> 99
    //   #37	-> 110
    //   #39	-> 121
    //   #40	-> 160
    //   #41	-> 195
    //   #42	-> 226
    //   #43	-> 233
    //   #44	-> 244
    //   #45	-> 270
    //   #46	-> 275
    //   #47	-> 301
    //   #48	-> 323
    //   #49	-> 349
    //   #53	-> 371
    //   #55	-> 374
    //   #57	-> 385
    //   #58	-> 398
    //   #59	-> 406
    //   #60	-> 419
    //   #63	-> 449
    //   #64	-> 464
    //   #65	-> 483
    //   #66	-> 492
    //   #67	-> 502
    //   #68	-> 512
    //   #70	-> 515
    //   #71	-> 530
    //   #72	-> 551
    //   #73	-> 567
    //   #74	-> 588
    //   #75	-> 601
    //   #66	-> 635
    //   #77	-> 641
    //   #65	-> 647
    //   #80	-> 653
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   58	38	24	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   290	33	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   338	33	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   226	145	27	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   160	214	24	_center	Lnet/minecraft/world/phys/Vec3;
    //   195	179	25	_entfound	Ljava/util/List;
    //   419	27	24	_level	Lnet/minecraft/server/level/ServerLevel;
    //   601	34	26	_level	Lnet/minecraft/server/level/ServerLevel;
    //   495	146	25	index1	I
    //   486	167	24	index0	I
    //   0	654	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	654	1	x	D
    //   0	654	3	y	D
    //   0	654	5	z	D
    //   0	654	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	645	8	distance	D
    //   12	642	10	ticks	D
    //   15	639	12	num1	D
    //   18	636	14	range	D
    //   21	633	16	rad1	D
    //   24	630	18	x_pos	D
    //   27	627	20	y_pos	D
    //   30	624	22	z_pos	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   195	179	25	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CeremonialSeaofLightActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */