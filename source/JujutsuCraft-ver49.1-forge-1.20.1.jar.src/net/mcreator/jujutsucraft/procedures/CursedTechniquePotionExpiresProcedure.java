package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class CursedTechniquePotionExpiresProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   12: astore #9
    //   14: dconst_0
    //   15: dstore #10
    //   17: dconst_0
    //   18: dstore #12
    //   20: aload #7
    //   22: instanceof net/minecraft/world/entity/Mob
    //   25: ifeq -> 43
    //   28: aload #7
    //   30: checkcast net/minecraft/world/entity/Mob
    //   33: astore #14
    //   35: aload #14
    //   37: invokevirtual m_21573_ : ()Lnet/minecraft/world/entity/ai/navigation/PathNavigation;
    //   40: invokevirtual m_26573_ : ()V
    //   43: aload #7
    //   45: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   48: ldc 'skill'
    //   50: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   53: dstore #12
    //   55: dload #12
    //   57: dconst_0
    //   58: dcmpl
    //   59: ifne -> 207
    //   62: aload #7
    //   64: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   67: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   70: new net/minecraft/resources/ResourceLocation
    //   73: dup
    //   74: ldc 'forge:ranged_ammo'
    //   76: invokespecial <init> : (Ljava/lang/String;)V
    //   79: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   82: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   85: ifne -> 207
    //   88: aload #7
    //   90: instanceof net/minecraft/world/entity/LivingEntity
    //   93: ifeq -> 143
    //   96: aload #7
    //   98: checkcast net/minecraft/world/entity/LivingEntity
    //   101: astore #14
    //   103: aload #14
    //   105: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   108: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   111: invokevirtual get : ()Ljava/lang/Object;
    //   114: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   117: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   120: ifeq -> 143
    //   123: aload #14
    //   125: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   128: invokevirtual get : ()Ljava/lang/Object;
    //   131: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   134: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   137: ldc2_w -49.0
    //   140: invokevirtual m_22100_ : (D)V
    //   143: aload #7
    //   145: instanceof net/minecraft/world/entity/LivingEntity
    //   148: ifeq -> 196
    //   151: aload #7
    //   153: checkcast net/minecraft/world/entity/LivingEntity
    //   156: astore #14
    //   158: aload #14
    //   160: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   163: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   166: invokevirtual get : ()Ljava/lang/Object;
    //   169: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   172: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   175: ifeq -> 196
    //   178: aload #14
    //   180: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   183: invokevirtual get : ()Ljava/lang/Object;
    //   186: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   189: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   192: dconst_1
    //   193: invokevirtual m_22100_ : (D)V
    //   196: aload_0
    //   197: aload #7
    //   199: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   202: aload #7
    //   204: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   207: aconst_null
    //   208: astore #14
    //   210: aload #7
    //   212: instanceof net/minecraft/world/entity/player/Player
    //   215: ifeq -> 236
    //   218: aload #7
    //   220: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   223: aconst_null
    //   224: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   227: aconst_null
    //   228: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   231: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   234: astore #14
    //   236: aload #7
    //   238: instanceof net/minecraft/world/entity/player/Player
    //   241: ifeq -> 452
    //   244: aload #7
    //   246: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   249: ldc 'attack'
    //   251: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   254: ifeq -> 515
    //   257: aload #14
    //   259: ifnull -> 515
    //   262: aload #7
    //   264: instanceof net/minecraft/world/entity/LivingEntity
    //   267: ifeq -> 285
    //   270: aload #7
    //   272: checkcast net/minecraft/world/entity/LivingEntity
    //   275: astore #15
    //   277: aload #15
    //   279: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   282: goto -> 288
    //   285: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   288: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   291: astore #9
    //   293: aload #14
    //   295: getfield PlayerCursePowerFormer : D
    //   298: ldc2_w 100.0
    //   301: dcmpl
    //   302: iflt -> 515
    //   305: aload #9
    //   307: invokevirtual m_41792_ : ()Z
    //   310: ifeq -> 515
    //   313: aload #14
    //   315: getfield PlayerCursePowerFormer : D
    //   318: aload #14
    //   320: getfield PlayerLevel : D
    //   323: dmul
    //   324: invokestatic sqrt : (D)D
    //   327: ldc2_w 0.1
    //   330: dmul
    //   331: dstore #10
    //   333: aload #9
    //   335: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   338: ldc 'CursePower'
    //   340: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   343: dconst_0
    //   344: dcmpl
    //   345: iflt -> 515
    //   348: aload #9
    //   350: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   353: ldc 'CursePower'
    //   355: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   358: dload #10
    //   360: dcmpg
    //   361: ifge -> 515
    //   364: aload #7
    //   366: instanceof net/minecraft/world/entity/LivingEntity
    //   369: ifeq -> 387
    //   372: aload #7
    //   374: checkcast net/minecraft/world/entity/LivingEntity
    //   377: astore #15
    //   379: aload #15
    //   381: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   384: goto -> 390
    //   387: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   390: astore #9
    //   392: aload #9
    //   394: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   397: ldc 'CursePower'
    //   399: aload #9
    //   401: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   404: ldc 'CursePower'
    //   406: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   409: dload #10
    //   411: ldc2_w 0.01
    //   414: dmul
    //   415: dconst_1
    //   416: aload #7
    //   418: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   421: ldc 'cnt6'
    //   423: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   426: dconst_1
    //   427: dadd
    //   428: ldc2_w 0.2
    //   431: dmul
    //   432: dadd
    //   433: ldc2_w 2.2
    //   436: invokestatic min : (DD)D
    //   439: dmul
    //   440: dadd
    //   441: dload #10
    //   443: invokestatic min : (DD)D
    //   446: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   449: goto -> 515
    //   452: aload #7
    //   454: instanceof net/minecraft/world/entity/LivingEntity
    //   457: ifeq -> 515
    //   460: aload #7
    //   462: checkcast net/minecraft/world/entity/LivingEntity
    //   465: astore #15
    //   467: aload #15
    //   469: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   472: invokevirtual get : ()Ljava/lang/Object;
    //   475: checkcast net/minecraft/world/effect/MobEffect
    //   478: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   481: ifeq -> 515
    //   484: aload #7
    //   486: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   489: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   492: new net/minecraft/resources/ResourceLocation
    //   495: dup
    //   496: ldc 'jujutsucraft:can_use_domain_amplification'
    //   498: invokespecial <init> : (Ljava/lang/String;)V
    //   501: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   504: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   507: ifeq -> 515
    //   510: aload #7
    //   512: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   515: aload #7
    //   517: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   520: aload #7
    //   522: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   525: ldc 'skill'
    //   527: dconst_0
    //   528: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   531: aload #7
    //   533: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   536: ldc 'attack'
    //   538: iconst_0
    //   539: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   542: aload #7
    //   544: instanceof net/minecraft/world/entity/LivingEntity
    //   547: ifeq -> 568
    //   550: aload #7
    //   552: checkcast net/minecraft/world/entity/LivingEntity
    //   555: astore #15
    //   557: aload #15
    //   559: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   562: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   565: goto -> 571
    //   568: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   571: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   574: astore #9
    //   576: aload #9
    //   578: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   581: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   584: invokevirtual get : ()Ljava/lang/Object;
    //   587: if_acmpeq -> 604
    //   590: aload #9
    //   592: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   595: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_BODY_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   598: invokevirtual get : ()Ljava/lang/Object;
    //   601: if_acmpne -> 945
    //   604: aload #7
    //   606: instanceof net/minecraft/world/entity/player/Player
    //   609: ifeq -> 635
    //   612: aload #7
    //   614: checkcast net/minecraft/world/entity/player/Player
    //   617: astore #15
    //   619: aload #15
    //   621: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   624: aload #9
    //   626: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   629: invokevirtual m_41519_ : (Lnet/minecraft/world/item/Item;)Z
    //   632: ifne -> 945
    //   635: aload #7
    //   637: instanceof net/minecraft/world/entity/LivingEntity
    //   640: ifeq -> 945
    //   643: aload #7
    //   645: checkcast net/minecraft/world/entity/LivingEntity
    //   648: astore #16
    //   650: aload #16
    //   652: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   655: invokevirtual get : ()Ljava/lang/Object;
    //   658: checkcast net/minecraft/world/effect/MobEffect
    //   661: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   664: ifeq -> 945
    //   667: aload #7
    //   669: instanceof net/minecraft/world/entity/player/Player
    //   672: ifeq -> 702
    //   675: aload #14
    //   677: getfield PlayerCurseTechnique : D
    //   680: ldc2_w 16.0
    //   683: dcmpl
    //   684: ifeq -> 710
    //   687: aload #14
    //   689: getfield PlayerCurseTechnique2 : D
    //   692: ldc2_w 16.0
    //   695: dcmpl
    //   696: ifne -> 945
    //   699: goto -> 710
    //   702: aload #7
    //   704: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
    //   707: ifeq -> 945
    //   710: new net/minecraft/world/phys/Vec3
    //   713: dup
    //   714: dload_1
    //   715: dload_3
    //   716: dload #5
    //   718: invokespecial <init> : (DDD)V
    //   721: astore #17
    //   723: aload_0
    //   724: ldc net/minecraft/world/entity/Entity
    //   726: new net/minecraft/world/phys/AABB
    //   729: dup
    //   730: aload #17
    //   732: aload #17
    //   734: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   737: aload_0
    //   738: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   741: getfield DomainExpansionRadius : D
    //   744: ldc2_w 2.0
    //   747: dmul
    //   748: ldc2_w 2.0
    //   751: ddiv
    //   752: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   755: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   760: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   765: astore #18
    //   767: aload #18
    //   769: invokeinterface iterator : ()Ljava/util/Iterator;
    //   774: astore #19
    //   776: aload #19
    //   778: invokeinterface hasNext : ()Z
    //   783: ifeq -> 945
    //   786: aload #19
    //   788: invokeinterface next : ()Ljava/lang/Object;
    //   793: checkcast net/minecraft/world/entity/Entity
    //   796: astore #20
    //   798: aload #7
    //   800: aload #20
    //   802: if_acmpeq -> 942
    //   805: aload #20
    //   807: instanceof net/minecraft/world/entity/LivingEntity
    //   810: ifeq -> 942
    //   813: aload #20
    //   815: checkcast net/minecraft/world/entity/LivingEntity
    //   818: astore #21
    //   820: aload #21
    //   822: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   825: invokevirtual get : ()Ljava/lang/Object;
    //   828: checkcast net/minecraft/world/effect/MobEffect
    //   831: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   834: ifeq -> 942
    //   837: aload_0
    //   838: aload #7
    //   840: aload #20
    //   842: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   845: ifeq -> 942
    //   848: aload #9
    //   850: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   853: aload #20
    //   855: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   858: ldc_w 'skill_domain'
    //   861: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   864: invokestatic round : (D)J
    //   867: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   872: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   875: ldc2_w 100.0
    //   878: dcmpl
    //   879: iflt -> 942
    //   882: aload #20
    //   884: instanceof net/minecraft/world/entity/LivingEntity
    //   887: ifeq -> 912
    //   890: aload #20
    //   892: checkcast net/minecraft/world/entity/LivingEntity
    //   895: astore #22
    //   897: aload #22
    //   899: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   902: invokevirtual get : ()Ljava/lang/Object;
    //   905: checkcast net/minecraft/world/effect/MobEffect
    //   908: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   911: pop
    //   912: aload #20
    //   914: instanceof net/minecraft/world/entity/LivingEntity
    //   917: ifeq -> 942
    //   920: aload #20
    //   922: checkcast net/minecraft/world/entity/LivingEntity
    //   925: astore #22
    //   927: aload #22
    //   929: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   932: invokevirtual get : ()Ljava/lang/Object;
    //   935: checkcast net/minecraft/world/effect/MobEffect
    //   938: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   941: pop
    //   942: goto -> 776
    //   945: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #26	-> 0
    //   #27	-> 5
    //   #28	-> 6
    //   #29	-> 9
    //   #30	-> 14
    //   #31	-> 17
    //   #32	-> 20
    //   #33	-> 35
    //   #34	-> 43
    //   #35	-> 55
    //   #36	-> 62
    //   #37	-> 88
    //   #38	-> 123
    //   #39	-> 143
    //   #40	-> 178
    //   #41	-> 196
    //   #42	-> 202
    //   #45	-> 207
    //   #46	-> 210
    //   #47	-> 218
    //   #49	-> 236
    //   #50	-> 244
    //   #51	-> 262
    //   #52	-> 293
    //   #53	-> 313
    //   #54	-> 333
    //   #55	-> 364
    //   #56	-> 392
    //   #61	-> 452
    //   #62	-> 484
    //   #63	-> 510
    //   #67	-> 515
    //   #68	-> 520
    //   #69	-> 531
    //   #70	-> 542
    //   #71	-> 576
    //   #72	-> 612
    //   #73	-> 635
    //   #74	-> 667
    //   #76	-> 710
    //   #77	-> 723
    //   #78	-> 767
    //   #79	-> 798
    //   #80	-> 805
    //   #81	-> 848
    //   #82	-> 882
    //   #83	-> 897
    //   #84	-> 912
    //   #85	-> 927
    //   #89	-> 942
    //   #94	-> 945
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   35	8	14	_entity	Lnet/minecraft/world/entity/Mob;
    //   103	40	14	_livingEntity3	Lnet/minecraft/world/entity/LivingEntity;
    //   158	38	14	_livingEntity4	Lnet/minecraft/world/entity/LivingEntity;
    //   277	8	15	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   379	8	15	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   467	48	15	_livEnt14	Lnet/minecraft/world/entity/LivingEntity;
    //   557	11	15	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   619	16	15	_plrCldCheck21	Lnet/minecraft/world/entity/player/Player;
    //   897	15	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   927	15	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   820	122	21	_livEnt26	Lnet/minecraft/world/entity/LivingEntity;
    //   798	144	20	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   723	222	17	_center	Lnet/minecraft/world/phys/Vec3;
    //   767	178	18	_entfound	Ljava/util/List;
    //   650	295	16	_livEnt22	Lnet/minecraft/world/entity/LivingEntity;
    //   0	946	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	946	1	x	D
    //   0	946	3	y	D
    //   0	946	5	z	D
    //   0	946	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	937	8	logic_a	Z
    //   14	932	9	item_a	Lnet/minecraft/world/item/ItemStack;
    //   17	929	10	num1	D
    //   20	926	12	skill	D
    //   210	736	14	pVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   767	178	18	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniquePotionExpiresProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */