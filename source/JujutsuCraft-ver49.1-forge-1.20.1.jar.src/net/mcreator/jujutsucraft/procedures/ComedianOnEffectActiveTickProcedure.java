package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class ComedianOnEffectActiveTickProcedure {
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
    //   15: aload #7
    //   17: invokevirtual m_6084_ : ()Z
    //   20: ifeq -> 892
    //   23: aload #7
    //   25: instanceof net/minecraft/world/entity/LivingEntity
    //   28: ifeq -> 75
    //   31: aload #7
    //   33: checkcast net/minecraft/world/entity/LivingEntity
    //   36: astore #14
    //   38: aload #14
    //   40: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   43: invokevirtual get : ()Ljava/lang/Object;
    //   46: checkcast net/minecraft/world/effect/MobEffect
    //   49: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   52: ifeq -> 75
    //   55: aload #14
    //   57: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   60: invokevirtual get : ()Ljava/lang/Object;
    //   63: checkcast net/minecraft/world/effect/MobEffect
    //   66: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   69: invokevirtual m_19564_ : ()I
    //   72: goto -> 76
    //   75: iconst_0
    //   76: ifle -> 892
    //   79: aload #7
    //   81: instanceof net/minecraft/world/entity/LivingEntity
    //   84: ifeq -> 132
    //   87: aload #7
    //   89: checkcast net/minecraft/world/entity/LivingEntity
    //   92: astore #15
    //   94: aload #15
    //   96: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   99: invokevirtual get : ()Ljava/lang/Object;
    //   102: checkcast net/minecraft/world/effect/MobEffect
    //   105: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   108: ifeq -> 132
    //   111: aload #15
    //   113: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   116: invokevirtual get : ()Ljava/lang/Object;
    //   119: checkcast net/minecraft/world/effect/MobEffect
    //   122: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   125: invokevirtual m_19557_ : ()I
    //   128: i2d
    //   129: goto -> 133
    //   132: dconst_0
    //   133: dstore #12
    //   135: dload #12
    //   137: ldc2_w 10.0
    //   140: drem
    //   141: dconst_0
    //   142: dcmpl
    //   143: ifne -> 892
    //   146: aload #7
    //   148: instanceof net/minecraft/world/entity/player/Player
    //   151: ifeq -> 221
    //   154: aload #7
    //   156: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   159: aconst_null
    //   160: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   163: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   166: dup
    //   167: invokespecial <init> : ()V
    //   170: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   173: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   176: getfield PlayerCurseTechnique : D
    //   179: ldc2_w 17.0
    //   182: dcmpl
    //   183: ifeq -> 229
    //   186: aload #7
    //   188: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   191: aconst_null
    //   192: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   195: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   198: dup
    //   199: invokespecial <init> : ()V
    //   202: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   205: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   208: getfield PlayerCurseTechnique2 : D
    //   211: ldc2_w 17.0
    //   214: dcmpl
    //   215: ifne -> 892
    //   218: goto -> 229
    //   221: aload #7
    //   223: instanceof net/mcreator/jujutsucraft/entity/TakabaFumihikoEntity
    //   226: ifeq -> 892
    //   229: aload #7
    //   231: instanceof net/minecraft/world/entity/LivingEntity
    //   234: ifeq -> 261
    //   237: aload #7
    //   239: checkcast net/minecraft/world/entity/LivingEntity
    //   242: astore #15
    //   244: aload #15
    //   246: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   249: invokevirtual get : ()Ljava/lang/Object;
    //   252: checkcast net/minecraft/world/effect/MobEffect
    //   255: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   258: ifne -> 293
    //   261: aload #7
    //   263: instanceof net/minecraft/world/entity/LivingEntity
    //   266: ifeq -> 326
    //   269: aload #7
    //   271: checkcast net/minecraft/world/entity/LivingEntity
    //   274: astore #16
    //   276: aload #16
    //   278: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   281: invokevirtual get : ()Ljava/lang/Object;
    //   284: checkcast net/minecraft/world/effect/MobEffect
    //   287: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   290: ifeq -> 326
    //   293: aload #7
    //   295: instanceof net/minecraft/world/entity/LivingEntity
    //   298: ifeq -> 323
    //   301: aload #7
    //   303: checkcast net/minecraft/world/entity/LivingEntity
    //   306: astore #17
    //   308: aload #17
    //   310: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   313: invokevirtual get : ()Ljava/lang/Object;
    //   316: checkcast net/minecraft/world/effect/MobEffect
    //   319: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   322: pop
    //   323: goto -> 892
    //   326: dload #12
    //   328: ldc2_w 100.0
    //   331: drem
    //   332: dconst_0
    //   333: dcmpl
    //   334: ifne -> 673
    //   337: aload #7
    //   339: instanceof net/minecraft/world/entity/LivingEntity
    //   342: ifeq -> 360
    //   345: aload #7
    //   347: checkcast net/minecraft/world/entity/LivingEntity
    //   350: astore #17
    //   352: aload #17
    //   354: invokevirtual m_21223_ : ()F
    //   357: goto -> 362
    //   360: ldc -1.0
    //   362: f2d
    //   363: aload #7
    //   365: instanceof net/minecraft/world/entity/LivingEntity
    //   368: ifeq -> 386
    //   371: aload #7
    //   373: checkcast net/minecraft/world/entity/LivingEntity
    //   376: astore #18
    //   378: aload #18
    //   380: invokevirtual m_21233_ : ()F
    //   383: goto -> 388
    //   386: ldc -1.0
    //   388: f2d
    //   389: ldc2_w 0.9
    //   392: dmul
    //   393: dcmpg
    //   394: ifgt -> 673
    //   397: aload #7
    //   399: instanceof net/minecraft/world/entity/LivingEntity
    //   402: ifeq -> 450
    //   405: aload #7
    //   407: checkcast net/minecraft/world/entity/LivingEntity
    //   410: astore #19
    //   412: aload #19
    //   414: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   417: invokevirtual get : ()Ljava/lang/Object;
    //   420: checkcast net/minecraft/world/effect/MobEffect
    //   423: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   426: ifeq -> 450
    //   429: aload #19
    //   431: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   434: invokevirtual get : ()Ljava/lang/Object;
    //   437: checkcast net/minecraft/world/effect/MobEffect
    //   440: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   443: invokevirtual m_19564_ : ()I
    //   446: i2d
    //   447: goto -> 451
    //   450: dconst_0
    //   451: dstore #10
    //   453: aload #7
    //   455: instanceof net/minecraft/world/entity/LivingEntity
    //   458: ifeq -> 506
    //   461: aload #7
    //   463: checkcast net/minecraft/world/entity/LivingEntity
    //   466: astore #19
    //   468: aload #19
    //   470: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   473: invokevirtual get : ()Ljava/lang/Object;
    //   476: checkcast net/minecraft/world/effect/MobEffect
    //   479: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   482: ifeq -> 506
    //   485: aload #19
    //   487: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   490: invokevirtual get : ()Ljava/lang/Object;
    //   493: checkcast net/minecraft/world/effect/MobEffect
    //   496: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   499: invokevirtual m_19557_ : ()I
    //   502: i2d
    //   503: goto -> 507
    //   506: dconst_0
    //   507: dstore #8
    //   509: aload #7
    //   511: instanceof net/minecraft/world/entity/LivingEntity
    //   514: ifeq -> 539
    //   517: aload #7
    //   519: checkcast net/minecraft/world/entity/LivingEntity
    //   522: astore #19
    //   524: aload #19
    //   526: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   529: invokevirtual get : ()Ljava/lang/Object;
    //   532: checkcast net/minecraft/world/effect/MobEffect
    //   535: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   538: pop
    //   539: aload #7
    //   541: instanceof net/minecraft/world/entity/LivingEntity
    //   544: ifeq -> 595
    //   547: aload #7
    //   549: checkcast net/minecraft/world/entity/LivingEntity
    //   552: astore #19
    //   554: aload #19
    //   556: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   559: invokevirtual m_5776_ : ()Z
    //   562: ifne -> 595
    //   565: aload #19
    //   567: new net/minecraft/world/effect/MobEffectInstance
    //   570: dup
    //   571: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   574: invokevirtual get : ()Ljava/lang/Object;
    //   577: checkcast net/minecraft/world/effect/MobEffect
    //   580: dload #8
    //   582: d2i
    //   583: dload #10
    //   585: dconst_1
    //   586: dsub
    //   587: d2i
    //   588: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;II)V
    //   591: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   594: pop
    //   595: aload #7
    //   597: instanceof net/minecraft/world/entity/LivingEntity
    //   600: ifeq -> 673
    //   603: aload #7
    //   605: checkcast net/minecraft/world/entity/LivingEntity
    //   608: astore #19
    //   610: aload #19
    //   612: aload #7
    //   614: instanceof net/minecraft/world/entity/LivingEntity
    //   617: ifeq -> 635
    //   620: aload #7
    //   622: checkcast net/minecraft/world/entity/LivingEntity
    //   625: astore #20
    //   627: aload #20
    //   629: invokevirtual m_21223_ : ()F
    //   632: goto -> 637
    //   635: ldc -1.0
    //   637: f2d
    //   638: aload #7
    //   640: instanceof net/minecraft/world/entity/LivingEntity
    //   643: ifeq -> 661
    //   646: aload #7
    //   648: checkcast net/minecraft/world/entity/LivingEntity
    //   651: astore #21
    //   653: aload #21
    //   655: invokevirtual m_21233_ : ()F
    //   658: goto -> 663
    //   661: ldc -1.0
    //   663: f2d
    //   664: ldc2_w 0.1
    //   667: dmul
    //   668: dadd
    //   669: d2f
    //   670: invokevirtual m_21153_ : (F)V
    //   673: dload #12
    //   675: ldc2_w 100.0
    //   678: drem
    //   679: dconst_0
    //   680: dcmpl
    //   681: ifne -> 892
    //   684: new net/minecraft/world/phys/Vec3
    //   687: dup
    //   688: dload_1
    //   689: dload_3
    //   690: dload #5
    //   692: invokespecial <init> : (DDD)V
    //   695: astore #17
    //   697: aload_0
    //   698: ldc net/minecraft/world/entity/Entity
    //   700: new net/minecraft/world/phys/AABB
    //   703: dup
    //   704: aload #17
    //   706: aload #17
    //   708: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   711: ldc2_w 24.0
    //   714: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   717: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   722: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   727: astore #18
    //   729: aload #18
    //   731: invokeinterface iterator : ()Ljava/util/Iterator;
    //   736: astore #19
    //   738: aload #19
    //   740: invokeinterface hasNext : ()Z
    //   745: ifeq -> 892
    //   748: aload #19
    //   750: invokeinterface next : ()Ljava/lang/Object;
    //   755: checkcast net/minecraft/world/entity/Entity
    //   758: astore #20
    //   760: aload #7
    //   762: aload #20
    //   764: if_acmpeq -> 889
    //   767: aload #20
    //   769: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   772: ldc 'CursedSpirit'
    //   774: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   777: ifeq -> 783
    //   780: goto -> 738
    //   783: aload #20
    //   785: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   788: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   791: new net/minecraft/resources/ResourceLocation
    //   794: dup
    //   795: ldc 'forge:not_living'
    //   797: invokespecial <init> : (Ljava/lang/String;)V
    //   800: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   803: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   806: ifne -> 738
    //   809: aload #20
    //   811: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   814: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   817: new net/minecraft/resources/ResourceLocation
    //   820: dup
    //   821: ldc 'forge:ranged_ammo'
    //   823: invokespecial <init> : (Ljava/lang/String;)V
    //   826: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   829: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   832: ifeq -> 838
    //   835: goto -> 738
    //   838: aload #20
    //   840: instanceof net/minecraft/world/entity/LivingEntity
    //   843: ifeq -> 889
    //   846: aload #20
    //   848: checkcast net/minecraft/world/entity/LivingEntity
    //   851: astore #21
    //   853: aload #21
    //   855: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   858: invokevirtual m_5776_ : ()Z
    //   861: ifne -> 889
    //   864: aload #21
    //   866: new net/minecraft/world/effect/MobEffectInstance
    //   869: dup
    //   870: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   873: invokevirtual get : ()Ljava/lang/Object;
    //   876: checkcast net/minecraft/world/effect/MobEffect
    //   879: bipush #120
    //   881: iconst_0
    //   882: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;II)V
    //   885: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   888: pop
    //   889: goto -> 738
    //   892: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #22	-> 0
    //   #23	-> 5
    //   #24	-> 6
    //   #25	-> 9
    //   #26	-> 12
    //   #27	-> 15
    //   #28	-> 23
    //   #29	-> 79
    //   #30	-> 135
    //   #31	-> 146
    //   #32	-> 160
    //   #33	-> 192
    //   #35	-> 229
    //   #36	-> 269
    //   #37	-> 293
    //   #38	-> 308
    //   #40	-> 326
    //   #41	-> 337
    //   #42	-> 397
    //   #43	-> 453
    //   #44	-> 509
    //   #45	-> 524
    //   #46	-> 539
    //   #47	-> 565
    //   #48	-> 595
    //   #49	-> 610
    //   #52	-> 673
    //   #54	-> 684
    //   #55	-> 697
    //   #56	-> 729
    //   #57	-> 760
    //   #58	-> 767
    //   #59	-> 780
    //   #61	-> 783
    //   #62	-> 811
    //   #63	-> 835
    //   #65	-> 838
    //   #66	-> 864
    //   #68	-> 889
    //   #76	-> 892
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   38	37	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   94	38	15	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   244	17	15	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   276	17	16	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   308	15	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   352	8	17	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   378	8	18	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   412	38	19	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   468	38	19	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   524	15	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   554	41	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   627	8	20	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   653	8	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   610	63	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   853	36	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   760	129	20	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   697	195	17	_center	Lnet/minecraft/world/phys/Vec3;
    //   729	163	18	_entfound	Ljava/util/List;
    //   0	893	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	893	1	x	D
    //   0	893	3	y	D
    //   0	893	5	z	D
    //   0	893	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	884	8	NUM2	D
    //   12	881	10	NUM1	D
    //   15	878	12	tick	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   729	163	18	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ComedianOnEffectActiveTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */