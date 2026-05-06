package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueMahitoHand3Procedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: dconst_0
    //   8: dstore_3
    //   9: dconst_0
    //   10: dstore #5
    //   12: dconst_0
    //   13: dstore #7
    //   15: dconst_0
    //   16: dstore #9
    //   18: dconst_0
    //   19: dstore #11
    //   21: dconst_0
    //   22: dstore #13
    //   24: dconst_0
    //   25: dstore #15
    //   27: dconst_0
    //   28: dstore #17
    //   30: dconst_0
    //   31: dstore #19
    //   33: dconst_0
    //   34: dstore #21
    //   36: dconst_0
    //   37: dstore #23
    //   39: aload_1
    //   40: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   43: ldc 'cnt1'
    //   45: aload_1
    //   46: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   49: ldc 'cnt1'
    //   51: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   54: dconst_1
    //   55: dadd
    //   56: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   59: aload_1
    //   60: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   63: ldc 'cnt2'
    //   65: aload_1
    //   66: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   69: ldc 'cnt2'
    //   71: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   74: dconst_1
    //   75: dadd
    //   76: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   79: aload_1
    //   80: instanceof net/minecraft/world/entity/LivingEntity
    //   83: ifeq -> 138
    //   86: aload_1
    //   87: checkcast net/minecraft/world/entity/LivingEntity
    //   90: astore #25
    //   92: aload #25
    //   94: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   97: invokevirtual m_5776_ : ()Z
    //   100: ifne -> 138
    //   103: aload #25
    //   105: new net/minecraft/world/effect/MobEffectInstance
    //   108: dup
    //   109: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   112: invokevirtual get : ()Ljava/lang/Object;
    //   115: checkcast net/minecraft/world/effect/MobEffect
    //   118: aload_1
    //   119: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   122: ldc 'COOLDOWN_TICKS'
    //   124: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   127: d2i
    //   128: iconst_0
    //   129: iconst_0
    //   130: iconst_0
    //   131: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   134: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   137: pop
    //   138: aload_1
    //   139: instanceof net/minecraft/world/entity/LivingEntity
    //   142: ifeq -> 183
    //   145: aload_1
    //   146: checkcast net/minecraft/world/entity/LivingEntity
    //   149: astore #25
    //   151: aload #25
    //   153: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   156: invokevirtual m_5776_ : ()Z
    //   159: ifne -> 183
    //   162: aload #25
    //   164: new net/minecraft/world/effect/MobEffectInstance
    //   167: dup
    //   168: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   171: bipush #10
    //   173: iconst_4
    //   174: iconst_0
    //   175: iconst_0
    //   176: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   179: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   182: pop
    //   183: aload_1
    //   184: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   187: ldc 'cnt2'
    //   189: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   192: ldc2_w 6.0
    //   195: drem
    //   196: dconst_1
    //   197: dcmpl
    //   198: ifne -> 259
    //   201: aload_1
    //   202: instanceof net/minecraft/world/entity/LivingEntity
    //   205: ifeq -> 254
    //   208: aload_1
    //   209: checkcast net/minecraft/world/entity/LivingEntity
    //   212: astore #25
    //   214: aload #25
    //   216: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   219: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   222: invokevirtual get : ()Ljava/lang/Object;
    //   225: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   228: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   231: ifeq -> 254
    //   234: aload #25
    //   236: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   239: invokevirtual get : ()Ljava/lang/Object;
    //   242: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   245: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   248: ldc2_w -8.0
    //   251: invokevirtual m_22100_ : (D)V
    //   254: aload_0
    //   255: aload_1
    //   256: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   259: aload_1
    //   260: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   263: ldc 'cnt1'
    //   265: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   268: dconst_1
    //   269: dcmpl
    //   270: ifne -> 592
    //   273: aload_1
    //   274: instanceof net/minecraft/world/entity/LivingEntity
    //   277: ifeq -> 295
    //   280: aload_1
    //   281: checkcast net/minecraft/world/entity/LivingEntity
    //   284: astore #25
    //   286: aload #25
    //   288: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   291: iconst_1
    //   292: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   295: aload_1
    //   296: invokevirtual m_146908_ : ()F
    //   299: f2d
    //   300: dstore #11
    //   302: aload_1
    //   303: invokevirtual m_146909_ : ()F
    //   306: f2d
    //   307: dstore #13
    //   309: aload_1
    //   310: invokevirtual m_20185_ : ()D
    //   313: dstore_3
    //   314: aload_1
    //   315: invokevirtual m_20186_ : ()D
    //   318: aload_1
    //   319: invokevirtual m_20206_ : ()F
    //   322: fconst_0
    //   323: fmul
    //   324: f2d
    //   325: dadd
    //   326: dstore #5
    //   328: aload_1
    //   329: invokevirtual m_20189_ : ()D
    //   332: dstore #7
    //   334: bipush #50
    //   336: aload_1
    //   337: instanceof net/minecraft/world/entity/LivingEntity
    //   340: ifeq -> 374
    //   343: aload_1
    //   344: checkcast net/minecraft/world/entity/LivingEntity
    //   347: astore #25
    //   349: aload #25
    //   351: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   354: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   357: ifeq -> 374
    //   360: aload #25
    //   362: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   365: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   368: invokevirtual m_19564_ : ()I
    //   371: goto -> 375
    //   374: iconst_0
    //   375: bipush #10
    //   377: imul
    //   378: iadd
    //   379: i2d
    //   380: dstore #9
    //   382: aload_0
    //   383: instanceof net/minecraft/server/level/ServerLevel
    //   386: ifeq -> 592
    //   389: aload_0
    //   390: checkcast net/minecraft/server/level/ServerLevel
    //   393: astore #25
    //   395: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_MAHITO_HAND_3 : Lnet/minecraftforge/registries/RegistryObject;
    //   398: invokevirtual get : ()Ljava/lang/Object;
    //   401: checkcast net/minecraft/world/entity/EntityType
    //   404: aload #25
    //   406: aconst_null
    //   407: aconst_null
    //   408: dload_3
    //   409: dload #5
    //   411: dload #7
    //   413: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   416: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   419: iconst_0
    //   420: iconst_0
    //   421: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   424: astore #26
    //   426: aload #26
    //   428: ifnull -> 592
    //   431: aload #26
    //   433: aload_0
    //   434: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   439: invokeinterface m_188501_ : ()F
    //   444: ldc 360.0
    //   446: fmul
    //   447: invokevirtual m_146922_ : (F)V
    //   450: aload_1
    //   451: aload #26
    //   453: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   456: aload #26
    //   458: instanceof net/minecraft/world/entity/LivingEntity
    //   461: ifeq -> 502
    //   464: aload #26
    //   466: checkcast net/minecraft/world/entity/LivingEntity
    //   469: astore #27
    //   471: aload #27
    //   473: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   476: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   479: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   482: ifeq -> 502
    //   485: aload #27
    //   487: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   490: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   493: dload #9
    //   495: invokestatic round : (D)J
    //   498: l2d
    //   499: invokevirtual m_22100_ : (D)V
    //   502: aload #26
    //   504: instanceof net/minecraft/world/entity/LivingEntity
    //   507: ifeq -> 528
    //   510: aload #26
    //   512: checkcast net/minecraft/world/entity/LivingEntity
    //   515: astore #27
    //   517: aload #27
    //   519: dload #9
    //   521: invokestatic round : (D)J
    //   524: l2f
    //   525: invokevirtual m_21153_ : (F)V
    //   528: aload #26
    //   530: instanceof net/minecraft/world/entity/LivingEntity
    //   533: ifeq -> 584
    //   536: aload #26
    //   538: checkcast net/minecraft/world/entity/LivingEntity
    //   541: astore #27
    //   543: aload #27
    //   545: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   548: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   551: invokevirtual get : ()Ljava/lang/Object;
    //   554: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   557: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   560: ifeq -> 584
    //   563: aload #27
    //   565: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   568: invokevirtual get : ()Ljava/lang/Object;
    //   571: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   574: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   577: aload_1
    //   578: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   581: invokevirtual m_22100_ : (D)V
    //   584: aload #25
    //   586: aload #26
    //   588: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   591: pop
    //   592: aload_1
    //   593: instanceof net/minecraft/world/entity/Mob
    //   596: ifeq -> 613
    //   599: aload_1
    //   600: checkcast net/minecraft/world/entity/Mob
    //   603: astore #25
    //   605: aload #25
    //   607: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   610: goto -> 614
    //   613: aconst_null
    //   614: instanceof net/minecraft/world/entity/LivingEntity
    //   617: ifeq -> 700
    //   620: aload_1
    //   621: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   624: ldc 'PRESS_Z'
    //   626: iconst_0
    //   627: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   630: aload_1
    //   631: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   634: ldc 'cnt2'
    //   636: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   639: ldc2_w 50.0
    //   642: dcmpg
    //   643: ifge -> 659
    //   646: aload_1
    //   647: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   650: ldc 'PRESS_Z'
    //   652: iconst_1
    //   653: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   656: goto -> 717
    //   659: aload_1
    //   660: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   663: ldc 'cnt2'
    //   665: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   668: ldc2_w 80.0
    //   671: dcmpg
    //   672: ifge -> 717
    //   675: aload_0
    //   676: aload_1
    //   677: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   680: ldc2_w 8.0
    //   683: dcmpg
    //   684: ifge -> 717
    //   687: aload_1
    //   688: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   691: ldc 'PRESS_Z'
    //   693: iconst_1
    //   694: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   697: goto -> 717
    //   700: aload_1
    //   701: instanceof net/minecraft/world/entity/player/Player
    //   704: ifne -> 717
    //   707: aload_1
    //   708: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   711: ldc 'PRESS_Z'
    //   713: iconst_0
    //   714: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   717: aload_1
    //   718: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   721: ldc 'PRESS_Z'
    //   723: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   726: ifeq -> 753
    //   729: aload_1
    //   730: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   733: ldc 'cnt1'
    //   735: aload_1
    //   736: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   739: ldc 'cnt1'
    //   741: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   744: ldc2_w 30.0
    //   747: invokestatic min : (DD)D
    //   750: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   753: aload_1
    //   754: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   757: ldc 'cnt1'
    //   759: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   762: ldc2_w 30.0
    //   765: dcmpl
    //   766: ifle -> 865
    //   769: aload_1
    //   770: instanceof net/minecraft/world/entity/player/Player
    //   773: ifeq -> 854
    //   776: aload_1
    //   777: instanceof net/minecraft/world/entity/player/Player
    //   780: ifeq -> 803
    //   783: aload_1
    //   784: checkcast net/minecraft/world/entity/player/Player
    //   787: astore #25
    //   789: aload #25
    //   791: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   794: getfield f_35937_ : Z
    //   797: ifeq -> 803
    //   800: goto -> 854
    //   803: aload_1
    //   804: instanceof net/minecraft/world/entity/LivingEntity
    //   807: ifeq -> 854
    //   810: aload_1
    //   811: checkcast net/minecraft/world/entity/LivingEntity
    //   814: astore #26
    //   816: aload #26
    //   818: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   821: invokevirtual m_5776_ : ()Z
    //   824: ifne -> 854
    //   827: aload #26
    //   829: new net/minecraft/world/effect/MobEffectInstance
    //   832: dup
    //   833: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   836: invokevirtual get : ()Ljava/lang/Object;
    //   839: checkcast net/minecraft/world/effect/MobEffect
    //   842: bipush #80
    //   844: iconst_0
    //   845: iconst_0
    //   846: iconst_0
    //   847: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   850: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   853: pop
    //   854: aload_1
    //   855: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   858: ldc_w 'skill'
    //   861: dconst_0
    //   862: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   865: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #22	-> 0
    //   #23	-> 4
    //   #24	-> 5
    //   #25	-> 7
    //   #26	-> 9
    //   #27	-> 12
    //   #28	-> 15
    //   #29	-> 18
    //   #30	-> 21
    //   #31	-> 24
    //   #32	-> 27
    //   #33	-> 30
    //   #34	-> 33
    //   #35	-> 36
    //   #36	-> 39
    //   #37	-> 59
    //   #38	-> 79
    //   #39	-> 103
    //   #40	-> 138
    //   #41	-> 162
    //   #42	-> 183
    //   #43	-> 201
    //   #44	-> 234
    //   #45	-> 254
    //   #47	-> 259
    //   #48	-> 273
    //   #49	-> 286
    //   #50	-> 295
    //   #51	-> 302
    //   #52	-> 309
    //   #53	-> 314
    //   #54	-> 328
    //   #55	-> 334
    //   #56	-> 382
    //   #57	-> 395
    //   #58	-> 426
    //   #59	-> 431
    //   #60	-> 450
    //   #61	-> 456
    //   #62	-> 485
    //   #63	-> 502
    //   #64	-> 517
    //   #65	-> 528
    //   #66	-> 563
    //   #67	-> 584
    //   #71	-> 592
    //   #72	-> 620
    //   #73	-> 630
    //   #74	-> 646
    //   #75	-> 659
    //   #76	-> 675
    //   #77	-> 687
    //   #81	-> 700
    //   #82	-> 707
    //   #85	-> 717
    //   #86	-> 729
    //   #88	-> 753
    //   #89	-> 769
    //   #90	-> 776
    //   #91	-> 803
    //   #92	-> 827
    //   #95	-> 854
    //   #97	-> 865
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   92	46	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   151	32	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   214	40	25	_livingEntity8	Lnet/minecraft/world/entity/LivingEntity;
    //   286	9	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   349	25	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   471	31	27	_livingEntity20	Lnet/minecraft/world/entity/LivingEntity;
    //   517	11	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   543	41	27	_livingEntity24	Lnet/minecraft/world/entity/LivingEntity;
    //   426	166	26	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   395	197	25	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   605	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   789	14	25	_plr	Lnet/minecraft/world/entity/player/Player;
    //   816	38	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	866	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	866	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	859	2	rotate	Z
    //   9	857	3	x_pos	D
    //   12	854	5	y_pos	D
    //   15	851	7	z_pos	D
    //   18	848	9	HP	D
    //   21	845	11	yaw	D
    //   24	842	13	pitch	D
    //   27	839	15	CNT6	D
    //   30	836	17	distance	D
    //   33	833	19	rad1	D
    //   36	830	21	width	D
    //   39	827	23	picth	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueMahitoHand3Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */