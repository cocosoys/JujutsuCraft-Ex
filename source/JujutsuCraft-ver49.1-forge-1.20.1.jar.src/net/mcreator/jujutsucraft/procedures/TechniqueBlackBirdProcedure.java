package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueBlackBirdProcedure {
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
    //   21: aload #7
    //   23: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   26: ldc 'cnt1'
    //   28: aload #7
    //   30: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   33: ldc 'cnt1'
    //   35: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   38: dconst_1
    //   39: dadd
    //   40: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   43: aload #7
    //   45: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   48: ldc 'cnt2'
    //   50: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   53: dconst_0
    //   54: dcmpl
    //   55: ifne -> 891
    //   58: aload #7
    //   60: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   63: ldc 'cnt1'
    //   65: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   68: dconst_0
    //   69: dcmpl
    //   70: ifle -> 903
    //   73: aload #7
    //   75: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   78: ldc 'cnt1'
    //   80: ldc2_w -20.0
    //   83: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   86: aload #7
    //   88: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   91: ldc 'cnt3'
    //   93: aload #7
    //   95: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   98: ldc 'cnt3'
    //   100: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   103: dconst_1
    //   104: dadd
    //   105: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   108: aload #7
    //   110: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   113: ldc 'friend_num'
    //   115: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   118: dconst_0
    //   119: dcmpl
    //   120: ifne -> 136
    //   123: aload #7
    //   125: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   128: ldc 'friend_num'
    //   130: invokestatic random : ()D
    //   133: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   136: aload #7
    //   138: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   141: ldc 'NameRanged'
    //   143: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   146: dconst_0
    //   147: dcmpl
    //   148: ifne -> 164
    //   151: aload #7
    //   153: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   156: ldc 'NameRanged'
    //   158: invokestatic random : ()D
    //   161: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   164: new net/minecraft/world/phys/Vec3
    //   167: dup
    //   168: dload_1
    //   169: dload_3
    //   170: dload #5
    //   172: invokespecial <init> : (DDD)V
    //   175: astore #17
    //   177: aload_0
    //   178: ldc net/minecraft/world/entity/Entity
    //   180: new net/minecraft/world/phys/AABB
    //   183: dup
    //   184: aload #17
    //   186: aload #17
    //   188: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   191: ldc2_w 32.0
    //   194: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   197: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   202: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   207: astore #18
    //   209: aload #18
    //   211: invokeinterface iterator : ()Ljava/util/Iterator;
    //   216: astore #19
    //   218: aload #19
    //   220: invokeinterface hasNext : ()Z
    //   225: ifeq -> 476
    //   228: aload #19
    //   230: invokeinterface next : ()Ljava/lang/Object;
    //   235: checkcast net/minecraft/world/entity/Entity
    //   238: astore #20
    //   240: aload #7
    //   242: aload #20
    //   244: if_acmpeq -> 473
    //   247: aload #20
    //   249: instanceof net/mcreator/jujutsucraft/entity/CrowEntity
    //   252: ifeq -> 473
    //   255: aload #20
    //   257: invokevirtual m_6084_ : ()Z
    //   260: ifeq -> 473
    //   263: aload #20
    //   265: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   268: ldc 'NameRanged_ranged'
    //   270: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   273: dconst_0
    //   274: dcmpl
    //   275: ifne -> 473
    //   278: iconst_1
    //   279: istore #8
    //   281: aload #20
    //   283: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   286: ldc 'OWNER_UUID'
    //   288: aload #7
    //   290: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   293: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   296: aload #20
    //   298: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   301: ldc 'friend_num'
    //   303: aload #7
    //   305: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   308: ldc 'friend_num'
    //   310: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   313: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   316: aload #20
    //   318: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   321: ldc 'NameRanged_ranged'
    //   323: aload #7
    //   325: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   328: ldc 'NameRanged'
    //   330: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   333: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   336: aload #20
    //   338: instanceof net/minecraft/world/entity/LivingEntity
    //   341: ifeq -> 423
    //   344: aload #20
    //   346: checkcast net/minecraft/world/entity/LivingEntity
    //   349: astore #21
    //   351: aload #21
    //   353: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   356: invokevirtual m_5776_ : ()Z
    //   359: ifne -> 423
    //   362: aload #21
    //   364: new net/minecraft/world/effect/MobEffectInstance
    //   367: dup
    //   368: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   371: ldc 2147483647
    //   373: aload #7
    //   375: instanceof net/minecraft/world/entity/LivingEntity
    //   378: ifeq -> 413
    //   381: aload #7
    //   383: checkcast net/minecraft/world/entity/LivingEntity
    //   386: astore #22
    //   388: aload #22
    //   390: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   393: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   396: ifeq -> 413
    //   399: aload #22
    //   401: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   404: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   407: invokevirtual m_19564_ : ()I
    //   410: goto -> 414
    //   413: iconst_0
    //   414: iconst_0
    //   415: iconst_0
    //   416: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   419: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   422: pop
    //   423: aload #20
    //   425: instanceof net/minecraft/world/entity/LivingEntity
    //   428: ifeq -> 470
    //   431: aload #20
    //   433: checkcast net/minecraft/world/entity/LivingEntity
    //   436: astore #21
    //   438: aload #21
    //   440: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   443: invokevirtual m_5776_ : ()Z
    //   446: ifne -> 470
    //   449: aload #21
    //   451: new net/minecraft/world/effect/MobEffectInstance
    //   454: dup
    //   455: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   458: ldc 2147483647
    //   460: iconst_5
    //   461: iconst_0
    //   462: iconst_0
    //   463: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   466: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   469: pop
    //   470: goto -> 476
    //   473: goto -> 218
    //   476: iload #8
    //   478: ifeq -> 563
    //   481: aload #7
    //   483: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   486: ldc 'cnt1'
    //   488: dconst_0
    //   489: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   492: aload #7
    //   494: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   497: ldc 'cnt2'
    //   499: dconst_1
    //   500: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   503: aload #7
    //   505: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   508: ldc 'cnt3'
    //   510: dconst_0
    //   511: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   514: aload #7
    //   516: instanceof net/minecraft/world/entity/LivingEntity
    //   519: ifeq -> 560
    //   522: aload #7
    //   524: checkcast net/minecraft/world/entity/LivingEntity
    //   527: astore #17
    //   529: aload #17
    //   531: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   534: invokevirtual m_5776_ : ()Z
    //   537: ifne -> 560
    //   540: aload #17
    //   542: new net/minecraft/world/effect/MobEffectInstance
    //   545: dup
    //   546: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   549: iconst_5
    //   550: iconst_1
    //   551: iconst_0
    //   552: iconst_0
    //   553: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   556: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   559: pop
    //   560: goto -> 903
    //   563: aload #7
    //   565: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   568: aconst_null
    //   569: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   572: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   575: dup
    //   576: invokespecial <init> : ()V
    //   579: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   582: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   585: getfield PlayerCursePowerChange : D
    //   588: aload #7
    //   590: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   593: aconst_null
    //   594: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   597: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   600: dup
    //   601: invokespecial <init> : ()V
    //   604: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   607: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   610: getfield PlayerSelectCurseTechniqueCost : D
    //   613: dadd
    //   614: dstore #17
    //   616: aload #7
    //   618: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   621: aconst_null
    //   622: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   625: dload #17
    //   627: aload #7
    //   629: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   634: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   637: aload #7
    //   639: instanceof net/minecraft/world/entity/player/Player
    //   642: ifeq -> 680
    //   645: aload #7
    //   647: checkcast net/minecraft/world/entity/player/Player
    //   650: astore #17
    //   652: aload #17
    //   654: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   657: invokevirtual m_5776_ : ()Z
    //   660: ifne -> 680
    //   663: aload #17
    //   665: ldc 'jujutsu.message.crow2'
    //   667: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   670: invokevirtual getString : ()Ljava/lang/String;
    //   673: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   676: iconst_0
    //   677: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   680: aload #7
    //   682: astore #17
    //   684: aload #17
    //   686: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   689: invokevirtual m_5776_ : ()Z
    //   692: ifne -> 787
    //   695: aload #17
    //   697: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   700: ifnull -> 787
    //   703: aload #17
    //   705: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   708: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   711: new net/minecraft/commands/CommandSourceStack
    //   714: dup
    //   715: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   718: aload #17
    //   720: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   723: aload #17
    //   725: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   728: aload #17
    //   730: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   733: instanceof net/minecraft/server/level/ServerLevel
    //   736: ifeq -> 750
    //   739: aload #17
    //   741: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   744: checkcast net/minecraft/server/level/ServerLevel
    //   747: goto -> 751
    //   750: aconst_null
    //   751: iconst_4
    //   752: aload #17
    //   754: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   757: invokeinterface getString : ()Ljava/lang/String;
    //   762: aload #17
    //   764: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   767: aload #17
    //   769: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   772: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   775: aload #17
    //   777: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   780: ldc_w 'playsound ui.button.click master @s'
    //   783: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   786: pop
    //   787: aload #7
    //   789: instanceof net/minecraft/world/entity/LivingEntity
    //   792: ifeq -> 866
    //   795: aload #7
    //   797: checkcast net/minecraft/world/entity/LivingEntity
    //   800: astore #17
    //   802: aload #17
    //   804: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   807: invokevirtual m_5776_ : ()Z
    //   810: ifne -> 866
    //   813: aload #17
    //   815: new net/minecraft/world/effect/MobEffectInstance
    //   818: dup
    //   819: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   822: invokevirtual get : ()Ljava/lang/Object;
    //   825: checkcast net/minecraft/world/effect/MobEffect
    //   828: aload #7
    //   830: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   833: aconst_null
    //   834: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   837: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   840: dup
    //   841: invokespecial <init> : ()V
    //   844: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   847: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   850: getfield PlayerCursePowerFormer : D
    //   853: dconst_1
    //   854: dmul
    //   855: d2i
    //   856: iconst_0
    //   857: iconst_0
    //   858: iconst_0
    //   859: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   862: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   865: pop
    //   866: aload_0
    //   867: dload_1
    //   868: dload_3
    //   869: dload #5
    //   871: aload #7
    //   873: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   876: aload #7
    //   878: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   881: ldc_w 'skill'
    //   884: dconst_0
    //   885: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   888: goto -> 903
    //   891: aload #7
    //   893: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   896: ldc_w 'skill'
    //   899: dconst_0
    //   900: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   903: return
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
    //   #32	-> 43
    //   #33	-> 58
    //   #34	-> 73
    //   #35	-> 86
    //   #36	-> 108
    //   #37	-> 123
    //   #39	-> 136
    //   #40	-> 151
    //   #43	-> 164
    //   #44	-> 177
    //   #45	-> 209
    //   #46	-> 240
    //   #47	-> 247
    //   #48	-> 263
    //   #49	-> 278
    //   #50	-> 281
    //   #51	-> 296
    //   #52	-> 316
    //   #53	-> 336
    //   #54	-> 362
    //   #55	-> 373
    //   #54	-> 419
    //   #56	-> 423
    //   #57	-> 449
    //   #58	-> 470
    //   #62	-> 473
    //   #64	-> 476
    //   #65	-> 481
    //   #66	-> 492
    //   #67	-> 503
    //   #68	-> 514
    //   #69	-> 540
    //   #72	-> 563
    //   #73	-> 594
    //   #74	-> 616
    //   #79	-> 637
    //   #80	-> 663
    //   #82	-> 680
    //   #83	-> 684
    //   #84	-> 703
    //   #85	-> 754
    //   #84	-> 783
    //   #88	-> 787
    //   #89	-> 813
    //   #90	-> 834
    //   #89	-> 862
    //   #91	-> 866
    //   #92	-> 876
    //   #96	-> 891
    //   #98	-> 903
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   388	25	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   351	72	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   438	32	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   240	233	20	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   177	299	17	_center	Lnet/minecraft/world/phys/Vec3;
    //   209	267	18	_entfound	Ljava/util/List;
    //   529	31	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   616	21	17	_setval	D
    //   652	28	17	_player	Lnet/minecraft/world/entity/player/Player;
    //   684	103	17	_ent	Lnet/minecraft/world/entity/Entity;
    //   802	64	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	904	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	904	1	x	D
    //   0	904	3	y	D
    //   0	904	5	z	D
    //   0	904	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	895	8	logic_a	Z
    //   12	892	9	x_pos	D
    //   15	889	11	y_pos	D
    //   18	886	13	z_pos	D
    //   21	883	15	loop_num	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   209	267	18	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueBlackBirdProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */