package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SimpleDomainOnEffectActiveTickProcedure {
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
    //   21: dconst_0
    //   22: dstore #17
    //   24: dconst_0
    //   25: dstore #19
    //   27: dconst_0
    //   28: dstore #21
    //   30: dconst_0
    //   31: dstore #23
    //   33: dconst_0
    //   34: dstore #25
    //   36: aload #7
    //   38: instanceof net/minecraft/world/entity/LivingEntity
    //   41: ifeq -> 88
    //   44: aload #7
    //   46: checkcast net/minecraft/world/entity/LivingEntity
    //   49: astore #27
    //   51: aload #27
    //   53: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   56: invokevirtual get : ()Ljava/lang/Object;
    //   59: checkcast net/minecraft/world/effect/MobEffect
    //   62: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   65: ifeq -> 88
    //   68: aload #27
    //   70: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   73: invokevirtual get : ()Ljava/lang/Object;
    //   76: checkcast net/minecraft/world/effect/MobEffect
    //   79: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   82: invokevirtual m_19564_ : ()I
    //   85: goto -> 89
    //   88: iconst_0
    //   89: ifle -> 919
    //   92: invokestatic execute : ()Z
    //   95: ifeq -> 919
    //   98: aload #7
    //   100: instanceof net/minecraft/world/entity/LivingEntity
    //   103: ifeq -> 150
    //   106: aload #7
    //   108: checkcast net/minecraft/world/entity/LivingEntity
    //   111: astore #28
    //   113: aload #28
    //   115: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   118: invokevirtual get : ()Ljava/lang/Object;
    //   121: checkcast net/minecraft/world/effect/MobEffect
    //   124: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   127: ifeq -> 150
    //   130: aload #28
    //   132: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   135: invokevirtual get : ()Ljava/lang/Object;
    //   138: checkcast net/minecraft/world/effect/MobEffect
    //   141: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   144: invokevirtual m_19557_ : ()I
    //   147: goto -> 151
    //   150: iconst_0
    //   151: iconst_5
    //   152: irem
    //   153: iconst_1
    //   154: if_icmpne -> 167
    //   157: aload_0
    //   158: dload_1
    //   159: dload_3
    //   160: dload #5
    //   162: aload #7
    //   164: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   167: aload #7
    //   169: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   172: ifne -> 206
    //   175: aload #7
    //   177: instanceof net/minecraft/world/entity/LivingEntity
    //   180: ifeq -> 205
    //   183: aload #7
    //   185: checkcast net/minecraft/world/entity/LivingEntity
    //   188: astore #28
    //   190: aload #28
    //   192: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   195: invokevirtual get : ()Ljava/lang/Object;
    //   198: checkcast net/minecraft/world/effect/MobEffect
    //   201: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   204: pop
    //   205: return
    //   206: aload #7
    //   208: instanceof net/minecraft/world/entity/LivingEntity
    //   211: ifeq -> 258
    //   214: aload #7
    //   216: checkcast net/minecraft/world/entity/LivingEntity
    //   219: astore #28
    //   221: aload #28
    //   223: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   226: invokevirtual get : ()Ljava/lang/Object;
    //   229: checkcast net/minecraft/world/effect/MobEffect
    //   232: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   235: ifeq -> 258
    //   238: aload #28
    //   240: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   243: invokevirtual get : ()Ljava/lang/Object;
    //   246: checkcast net/minecraft/world/effect/MobEffect
    //   249: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   252: invokevirtual m_19557_ : ()I
    //   255: goto -> 259
    //   258: iconst_0
    //   259: iconst_2
    //   260: irem
    //   261: iconst_1
    //   262: if_icmpne -> 629
    //   265: aload #7
    //   267: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   270: aconst_null
    //   271: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   274: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   277: dup
    //   278: invokespecial <init> : ()V
    //   281: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   284: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   287: getfield PlayerCurseTechnique : D
    //   290: dstore #15
    //   292: aload #7
    //   294: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   297: aconst_null
    //   298: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   301: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   304: dup
    //   305: invokespecial <init> : ()V
    //   308: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   311: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   314: getfield PlayerCurseTechnique2 : D
    //   317: dstore #25
    //   319: aload #7
    //   321: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   324: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   327: new net/minecraft/resources/ResourceLocation
    //   330: dup
    //   331: ldc 'jujutsucraft:can_use_hollow_wicker_basket'
    //   333: invokespecial <init> : (Ljava/lang/String;)V
    //   336: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   339: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   342: ifne -> 489
    //   345: aload #7
    //   347: instanceof net/minecraft/world/entity/LivingEntity
    //   350: ifeq -> 377
    //   353: aload #7
    //   355: checkcast net/minecraft/world/entity/LivingEntity
    //   358: astore #29
    //   360: aload #29
    //   362: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   365: invokevirtual get : ()Ljava/lang/Object;
    //   368: checkcast net/minecraft/world/effect/MobEffect
    //   371: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   374: ifne -> 489
    //   377: aload #7
    //   379: instanceof net/minecraft/world/entity/player/Player
    //   382: ifeq -> 629
    //   385: dload #15
    //   387: dconst_1
    //   388: dcmpl
    //   389: ifeq -> 489
    //   392: dload #25
    //   394: dconst_1
    //   395: dcmpl
    //   396: ifeq -> 489
    //   399: dload #15
    //   401: ldc2_w 7.0
    //   404: dcmpl
    //   405: ifeq -> 489
    //   408: dload #25
    //   410: ldc2_w 7.0
    //   413: dcmpl
    //   414: ifeq -> 489
    //   417: dload #15
    //   419: ldc2_w 12.0
    //   422: dcmpl
    //   423: ifeq -> 489
    //   426: dload #25
    //   428: ldc2_w 12.0
    //   431: dcmpl
    //   432: ifeq -> 489
    //   435: dload #15
    //   437: ldc2_w 24.0
    //   440: dcmpl
    //   441: ifeq -> 489
    //   444: dload #25
    //   446: ldc2_w 24.0
    //   449: dcmpl
    //   450: ifeq -> 489
    //   453: dload #15
    //   455: ldc2_w 44.0
    //   458: dcmpl
    //   459: ifeq -> 489
    //   462: dload #25
    //   464: ldc2_w 44.0
    //   467: dcmpl
    //   468: ifeq -> 489
    //   471: dload #15
    //   473: ldc2_w 45.0
    //   476: dcmpl
    //   477: ifeq -> 489
    //   480: dload #25
    //   482: ldc2_w 45.0
    //   485: dcmpl
    //   486: ifne -> 629
    //   489: aload #7
    //   491: invokevirtual m_146908_ : ()F
    //   494: ldc 90.0
    //   496: fadd
    //   497: f2d
    //   498: invokestatic toRadians : (D)D
    //   501: dstore #23
    //   503: aload #7
    //   505: invokevirtual m_146909_ : ()F
    //   508: f2d
    //   509: invokestatic toRadians : (D)D
    //   512: dstore #21
    //   514: aload #7
    //   516: invokevirtual m_20185_ : ()D
    //   519: dload #23
    //   521: invokestatic cos : (D)D
    //   524: dload #21
    //   526: invokestatic cos : (D)D
    //   529: dmul
    //   530: ldc -1.0
    //   532: aload #7
    //   534: invokevirtual m_20205_ : ()F
    //   537: fsub
    //   538: f2d
    //   539: dmul
    //   540: dadd
    //   541: dstore #17
    //   543: aload #7
    //   545: invokevirtual m_20186_ : ()D
    //   548: aload #7
    //   550: invokevirtual m_20206_ : ()F
    //   553: f2d
    //   554: ldc2_w 0.5
    //   557: dmul
    //   558: dadd
    //   559: dstore #19
    //   561: aload #7
    //   563: invokevirtual m_20189_ : ()D
    //   566: dload #23
    //   568: invokestatic sin : (D)D
    //   571: dload #21
    //   573: invokestatic cos : (D)D
    //   576: dmul
    //   577: ldc -1.0
    //   579: aload #7
    //   581: invokevirtual m_20205_ : ()F
    //   584: fsub
    //   585: f2d
    //   586: dmul
    //   587: dadd
    //   588: dstore #9
    //   590: aload_0
    //   591: instanceof net/minecraft/server/level/ServerLevel
    //   594: ifeq -> 629
    //   597: aload_0
    //   598: checkcast net/minecraft/server/level/ServerLevel
    //   601: astore #30
    //   603: aload #30
    //   605: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_HOLLOW_WICKER_BASKET : Lnet/minecraftforge/registries/RegistryObject;
    //   608: invokevirtual get : ()Ljava/lang/Object;
    //   611: checkcast net/minecraft/core/particles/SimpleParticleType
    //   614: dload #17
    //   616: dload #19
    //   618: dload #9
    //   620: iconst_0
    //   621: dconst_0
    //   622: dconst_0
    //   623: dconst_0
    //   624: dconst_0
    //   625: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   628: pop
    //   629: aload #7
    //   631: invokevirtual m_20205_ : ()F
    //   634: f2d
    //   635: ldc2_w 0.025
    //   638: aload #7
    //   640: instanceof net/minecraft/world/entity/LivingEntity
    //   643: ifeq -> 690
    //   646: aload #7
    //   648: checkcast net/minecraft/world/entity/LivingEntity
    //   651: astore #28
    //   653: aload #28
    //   655: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   658: invokevirtual get : ()Ljava/lang/Object;
    //   661: checkcast net/minecraft/world/effect/MobEffect
    //   664: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   667: ifeq -> 690
    //   670: aload #28
    //   672: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   675: invokevirtual get : ()Ljava/lang/Object;
    //   678: checkcast net/minecraft/world/effect/MobEffect
    //   681: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   684: invokevirtual m_19557_ : ()I
    //   687: goto -> 691
    //   690: iconst_0
    //   691: i2d
    //   692: dmul
    //   693: dadd
    //   694: dstore #25
    //   696: dload #25
    //   698: aload #7
    //   700: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   703: ldc 'skill'
    //   705: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   708: ldc2_w 3105.0
    //   711: dcmpl
    //   712: ifne -> 721
    //   715: ldc2_w 16.0
    //   718: goto -> 724
    //   721: ldc2_w 4.0
    //   724: invokestatic min : (DD)D
    //   727: dstore #25
    //   729: new net/minecraft/world/phys/Vec3
    //   732: dup
    //   733: dload_1
    //   734: dload_3
    //   735: dload #5
    //   737: invokespecial <init> : (DDD)V
    //   740: astore #28
    //   742: aload_0
    //   743: ldc net/minecraft/world/entity/Entity
    //   745: new net/minecraft/world/phys/AABB
    //   748: dup
    //   749: aload #28
    //   751: aload #28
    //   753: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   756: dload #25
    //   758: ldc2_w 2.0
    //   761: dmul
    //   762: ldc2_w 2.0
    //   765: ddiv
    //   766: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   769: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   774: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   779: astore #29
    //   781: aload #29
    //   783: invokeinterface iterator : ()Ljava/util/Iterator;
    //   788: astore #30
    //   790: aload #30
    //   792: invokeinterface hasNext : ()Z
    //   797: ifeq -> 919
    //   800: aload #30
    //   802: invokeinterface next : ()Ljava/lang/Object;
    //   807: checkcast net/minecraft/world/entity/Entity
    //   810: astore #31
    //   812: aload #7
    //   814: aload #31
    //   816: if_acmpeq -> 916
    //   819: aload #7
    //   821: invokevirtual m_20186_ : ()D
    //   824: aload #7
    //   826: invokevirtual m_20206_ : ()F
    //   829: f2d
    //   830: dadd
    //   831: aload #31
    //   833: invokevirtual m_20186_ : ()D
    //   836: dcmpl
    //   837: iflt -> 916
    //   840: aload #7
    //   842: invokevirtual m_20186_ : ()D
    //   845: aload #31
    //   847: invokevirtual m_20186_ : ()D
    //   850: aload #31
    //   852: invokevirtual m_20206_ : ()F
    //   855: f2d
    //   856: dadd
    //   857: dcmpg
    //   858: ifgt -> 916
    //   861: aload #31
    //   863: instanceof net/minecraft/world/entity/LivingEntity
    //   866: ifeq -> 913
    //   869: aload #31
    //   871: checkcast net/minecraft/world/entity/LivingEntity
    //   874: astore #32
    //   876: aload #32
    //   878: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   881: invokevirtual m_5776_ : ()Z
    //   884: ifne -> 913
    //   887: aload #32
    //   889: new net/minecraft/world/effect/MobEffectInstance
    //   892: dup
    //   893: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   896: invokevirtual get : ()Ljava/lang/Object;
    //   899: checkcast net/minecraft/world/effect/MobEffect
    //   902: iconst_5
    //   903: iconst_0
    //   904: iconst_1
    //   905: iconst_1
    //   906: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   909: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   912: pop
    //   913: goto -> 919
    //   916: goto -> 790
    //   919: return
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
    //   #35	-> 33
    //   #36	-> 36
    //   #37	-> 92
    //   #38	-> 98
    //   #39	-> 157
    //   #41	-> 167
    //   #42	-> 175
    //   #43	-> 190
    //   #44	-> 205
    //   #46	-> 206
    //   #47	-> 265
    //   #48	-> 292
    //   #49	-> 319
    //   #50	-> 353
    //   #52	-> 489
    //   #53	-> 503
    //   #54	-> 514
    //   #55	-> 543
    //   #56	-> 561
    //   #57	-> 590
    //   #58	-> 603
    //   #61	-> 629
    //   #62	-> 696
    //   #64	-> 729
    //   #65	-> 742
    //   #66	-> 781
    //   #67	-> 812
    //   #68	-> 819
    //   #69	-> 861
    //   #70	-> 887
    //   #71	-> 913
    //   #74	-> 916
    //   #78	-> 919
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   51	37	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   113	37	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   190	15	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   221	37	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   360	17	29	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   603	26	30	_level	Lnet/minecraft/server/level/ServerLevel;
    //   653	37	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   876	37	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   812	104	31	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   742	177	28	_center	Lnet/minecraft/world/phys/Vec3;
    //   781	138	29	_entfound	Ljava/util/List;
    //   0	920	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	920	1	x	D
    //   0	920	3	y	D
    //   0	920	5	z	D
    //   0	920	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	911	8	logic_infinity	Z
    //   12	908	9	z_pos	D
    //   15	905	11	num3	D
    //   18	902	13	strength	D
    //   21	899	15	num1	D
    //   24	896	17	x_pos	D
    //   27	893	19	y_pos	D
    //   30	890	21	pitch	D
    //   33	887	23	yaw	D
    //   36	884	25	num2	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   781	138	29	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SimpleDomainOnEffectActiveTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */