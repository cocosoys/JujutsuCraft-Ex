package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class DamageEffectProcedureProcedure {
  public static void execute(LevelAccessor world, Entity entity, Entity entityiterator, double damage_amount) {
    // Byte code:
    //   0: aload_1
    //   1: ifnull -> 8
    //   4: aload_2
    //   5: ifnonnull -> 9
    //   8: return
    //   9: iconst_0
    //   10: istore #5
    //   12: iconst_0
    //   13: istore #6
    //   15: iconst_0
    //   16: istore #7
    //   18: iconst_0
    //   19: istore #8
    //   21: iconst_0
    //   22: istore #9
    //   24: dconst_0
    //   25: dstore #10
    //   27: dconst_0
    //   28: dstore #12
    //   30: dconst_0
    //   31: dstore #14
    //   33: dconst_0
    //   34: dstore #16
    //   36: dconst_0
    //   37: dstore #18
    //   39: dconst_0
    //   40: dstore #20
    //   42: aload_2
    //   43: instanceof net/minecraft/world/entity/LivingEntity
    //   46: ifeq -> 72
    //   49: aload_2
    //   50: checkcast net/minecraft/world/entity/LivingEntity
    //   53: astore #22
    //   55: aload #22
    //   57: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   60: invokevirtual get : ()Ljava/lang/Object;
    //   63: checkcast net/minecraft/world/effect/MobEffect
    //   66: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   69: ifne -> 112
    //   72: aload_2
    //   73: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   76: ldc 'skill'
    //   78: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   81: dconst_0
    //   82: dcmpl
    //   83: ifeq -> 116
    //   86: aload_2
    //   87: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   90: ldc 'Damage'
    //   92: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   95: dconst_0
    //   96: dcmpl
    //   97: ifle -> 116
    //   100: aload_2
    //   101: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   104: ldc 'attack'
    //   106: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   109: ifeq -> 116
    //   112: iconst_1
    //   113: goto -> 117
    //   116: iconst_0
    //   117: istore #6
    //   119: aload_1
    //   120: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   123: istore #8
    //   125: aload_2
    //   126: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   129: istore #9
    //   131: aload_2
    //   132: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   135: istore #7
    //   137: dconst_1
    //   138: dload_3
    //   139: ldc2_w 20.0
    //   142: dsub
    //   143: ldc2_w 40.0
    //   146: ddiv
    //   147: dadd
    //   148: ldc2_w 4.0
    //   151: invokestatic min : (DD)D
    //   154: invokestatic round : (D)J
    //   157: l2d
    //   158: dstore #10
    //   160: aload_2
    //   161: invokevirtual m_20185_ : ()D
    //   164: dstore #14
    //   166: aload_2
    //   167: invokevirtual m_20186_ : ()D
    //   170: dstore #16
    //   172: aload_2
    //   173: invokevirtual m_20189_ : ()D
    //   176: dstore #18
    //   178: iconst_0
    //   179: istore #22
    //   181: iload #22
    //   183: dload #10
    //   185: d2i
    //   186: if_icmpge -> 955
    //   189: iload #8
    //   191: ifeq -> 575
    //   194: iload #9
    //   196: ifeq -> 326
    //   199: iload #6
    //   201: ifeq -> 326
    //   204: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   207: ldc2_w 0.9
    //   210: ldc2_w 1.1
    //   213: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   216: dstore #20
    //   218: aload_0
    //   219: instanceof net/minecraft/world/level/Level
    //   222: ifeq -> 323
    //   225: aload_0
    //   226: checkcast net/minecraft/world/level/Level
    //   229: astore #23
    //   231: aload #23
    //   233: invokevirtual m_5776_ : ()Z
    //   236: ifne -> 284
    //   239: aload #23
    //   241: aconst_null
    //   242: dload #14
    //   244: dload #16
    //   246: dload #18
    //   248: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   251: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   254: new net/minecraft/resources/ResourceLocation
    //   257: dup
    //   258: ldc 'jujutsucraft:guard_sword'
    //   260: invokespecial <init> : (Ljava/lang/String;)V
    //   263: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   268: checkcast net/minecraft/sounds/SoundEvent
    //   271: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   274: fconst_1
    //   275: dload #20
    //   277: d2f
    //   278: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   281: goto -> 323
    //   284: aload #23
    //   286: dload #14
    //   288: dload #16
    //   290: dload #18
    //   292: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   295: new net/minecraft/resources/ResourceLocation
    //   298: dup
    //   299: ldc 'jujutsucraft:guard_sword'
    //   301: invokespecial <init> : (Ljava/lang/String;)V
    //   304: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   309: checkcast net/minecraft/sounds/SoundEvent
    //   312: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   315: fconst_1
    //   316: dload #20
    //   318: d2f
    //   319: iconst_0
    //   320: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   323: goto -> 949
    //   326: iload #7
    //   328: ifeq -> 451
    //   331: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   334: dconst_1
    //   335: ldc2_w 1.2
    //   338: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   341: dstore #20
    //   343: aload_0
    //   344: instanceof net/minecraft/world/level/Level
    //   347: ifeq -> 448
    //   350: aload_0
    //   351: checkcast net/minecraft/world/level/Level
    //   354: astore #23
    //   356: aload #23
    //   358: invokevirtual m_5776_ : ()Z
    //   361: ifne -> 409
    //   364: aload #23
    //   366: aconst_null
    //   367: dload #14
    //   369: dload #16
    //   371: dload #18
    //   373: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   376: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   379: new net/minecraft/resources/ResourceLocation
    //   382: dup
    //   383: ldc 'block.anvil.place'
    //   385: invokespecial <init> : (Ljava/lang/String;)V
    //   388: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   393: checkcast net/minecraft/sounds/SoundEvent
    //   396: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   399: fconst_1
    //   400: dload #20
    //   402: d2f
    //   403: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   406: goto -> 448
    //   409: aload #23
    //   411: dload #14
    //   413: dload #16
    //   415: dload #18
    //   417: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   420: new net/minecraft/resources/ResourceLocation
    //   423: dup
    //   424: ldc 'block.anvil.place'
    //   426: invokespecial <init> : (Ljava/lang/String;)V
    //   429: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   434: checkcast net/minecraft/sounds/SoundEvent
    //   437: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   440: fconst_1
    //   441: dload #20
    //   443: d2f
    //   444: iconst_0
    //   445: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   448: goto -> 949
    //   451: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   454: ldc2_w 0.75
    //   457: ldc2_w 1.25
    //   460: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   463: dstore #20
    //   465: aload_0
    //   466: instanceof net/minecraft/world/level/Level
    //   469: ifeq -> 572
    //   472: aload_0
    //   473: checkcast net/minecraft/world/level/Level
    //   476: astore #23
    //   478: aload #23
    //   480: invokevirtual m_5776_ : ()Z
    //   483: ifne -> 532
    //   486: aload #23
    //   488: aconst_null
    //   489: dload #14
    //   491: dload #16
    //   493: dload #18
    //   495: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   498: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   501: new net/minecraft/resources/ResourceLocation
    //   504: dup
    //   505: ldc 'jujutsucraft:crush'
    //   507: invokespecial <init> : (Ljava/lang/String;)V
    //   510: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   515: checkcast net/minecraft/sounds/SoundEvent
    //   518: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   521: ldc 0.5
    //   523: dload #20
    //   525: d2f
    //   526: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   529: goto -> 572
    //   532: aload #23
    //   534: dload #14
    //   536: dload #16
    //   538: dload #18
    //   540: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   543: new net/minecraft/resources/ResourceLocation
    //   546: dup
    //   547: ldc 'jujutsucraft:crush'
    //   549: invokespecial <init> : (Ljava/lang/String;)V
    //   552: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   557: checkcast net/minecraft/sounds/SoundEvent
    //   560: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   563: ldc 0.5
    //   565: dload #20
    //   567: d2f
    //   568: iconst_0
    //   569: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   572: goto -> 949
    //   575: iload #9
    //   577: ifeq -> 707
    //   580: iload #6
    //   582: ifeq -> 707
    //   585: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   588: ldc2_w 1.25
    //   591: ldc2_w 1.5
    //   594: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   597: dstore #20
    //   599: aload_0
    //   600: instanceof net/minecraft/world/level/Level
    //   603: ifeq -> 704
    //   606: aload_0
    //   607: checkcast net/minecraft/world/level/Level
    //   610: astore #23
    //   612: aload #23
    //   614: invokevirtual m_5776_ : ()Z
    //   617: ifne -> 665
    //   620: aload #23
    //   622: aconst_null
    //   623: dload #14
    //   625: dload #16
    //   627: dload #18
    //   629: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   632: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   635: new net/minecraft/resources/ResourceLocation
    //   638: dup
    //   639: ldc 'jujutsucraft:strong_hit'
    //   641: invokespecial <init> : (Ljava/lang/String;)V
    //   644: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   649: checkcast net/minecraft/sounds/SoundEvent
    //   652: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   655: fconst_1
    //   656: dload #20
    //   658: d2f
    //   659: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   662: goto -> 704
    //   665: aload #23
    //   667: dload #14
    //   669: dload #16
    //   671: dload #18
    //   673: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   676: new net/minecraft/resources/ResourceLocation
    //   679: dup
    //   680: ldc 'jujutsucraft:strong_hit'
    //   682: invokespecial <init> : (Ljava/lang/String;)V
    //   685: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   690: checkcast net/minecraft/sounds/SoundEvent
    //   693: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   696: fconst_1
    //   697: dload #20
    //   699: d2f
    //   700: iconst_0
    //   701: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   704: goto -> 949
    //   707: iload #7
    //   709: ifeq -> 832
    //   712: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   715: ldc2_w 0.8
    //   718: dconst_1
    //   719: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   722: dstore #20
    //   724: aload_0
    //   725: instanceof net/minecraft/world/level/Level
    //   728: ifeq -> 829
    //   731: aload_0
    //   732: checkcast net/minecraft/world/level/Level
    //   735: astore #23
    //   737: aload #23
    //   739: invokevirtual m_5776_ : ()Z
    //   742: ifne -> 790
    //   745: aload #23
    //   747: aconst_null
    //   748: dload #14
    //   750: dload #16
    //   752: dload #18
    //   754: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   757: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   760: new net/minecraft/resources/ResourceLocation
    //   763: dup
    //   764: ldc 'block.anvil.place'
    //   766: invokespecial <init> : (Ljava/lang/String;)V
    //   769: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   774: checkcast net/minecraft/sounds/SoundEvent
    //   777: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   780: fconst_1
    //   781: dload #20
    //   783: d2f
    //   784: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   787: goto -> 829
    //   790: aload #23
    //   792: dload #14
    //   794: dload #16
    //   796: dload #18
    //   798: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   801: new net/minecraft/resources/ResourceLocation
    //   804: dup
    //   805: ldc 'block.anvil.place'
    //   807: invokespecial <init> : (Ljava/lang/String;)V
    //   810: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   815: checkcast net/minecraft/sounds/SoundEvent
    //   818: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   821: fconst_1
    //   822: dload #20
    //   824: d2f
    //   825: iconst_0
    //   826: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   829: goto -> 949
    //   832: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   835: ldc2_w 0.5
    //   838: dconst_1
    //   839: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   842: dstore #20
    //   844: aload_0
    //   845: instanceof net/minecraft/world/level/Level
    //   848: ifeq -> 949
    //   851: aload_0
    //   852: checkcast net/minecraft/world/level/Level
    //   855: astore #23
    //   857: aload #23
    //   859: invokevirtual m_5776_ : ()Z
    //   862: ifne -> 910
    //   865: aload #23
    //   867: aconst_null
    //   868: dload #14
    //   870: dload #16
    //   872: dload #18
    //   874: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   877: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   880: new net/minecraft/resources/ResourceLocation
    //   883: dup
    //   884: ldc 'jujutsucraft:strong_hit'
    //   886: invokespecial <init> : (Ljava/lang/String;)V
    //   889: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   894: checkcast net/minecraft/sounds/SoundEvent
    //   897: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   900: fconst_1
    //   901: dload #20
    //   903: d2f
    //   904: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   907: goto -> 949
    //   910: aload #23
    //   912: dload #14
    //   914: dload #16
    //   916: dload #18
    //   918: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   921: new net/minecraft/resources/ResourceLocation
    //   924: dup
    //   925: ldc 'jujutsucraft:strong_hit'
    //   927: invokespecial <init> : (Ljava/lang/String;)V
    //   930: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   935: checkcast net/minecraft/sounds/SoundEvent
    //   938: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   941: fconst_1
    //   942: dload #20
    //   944: d2f
    //   945: iconst_0
    //   946: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   949: iinc #22, 1
    //   952: goto -> 181
    //   955: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #19	-> 0
    //   #20	-> 8
    //   #21	-> 9
    //   #22	-> 12
    //   #23	-> 15
    //   #24	-> 18
    //   #25	-> 21
    //   #26	-> 24
    //   #27	-> 27
    //   #28	-> 30
    //   #29	-> 33
    //   #30	-> 36
    //   #31	-> 39
    //   #33	-> 42
    //   #32	-> 49
    //   #33	-> 73
    //   #34	-> 119
    //   #35	-> 125
    //   #36	-> 131
    //   #37	-> 137
    //   #38	-> 160
    //   #39	-> 166
    //   #40	-> 172
    //   #41	-> 178
    //   #42	-> 189
    //   #43	-> 194
    //   #44	-> 204
    //   #45	-> 218
    //   #46	-> 231
    //   #47	-> 239
    //   #49	-> 284
    //   #52	-> 326
    //   #53	-> 331
    //   #54	-> 343
    //   #55	-> 356
    //   #56	-> 364
    //   #58	-> 409
    //   #62	-> 451
    //   #63	-> 465
    //   #64	-> 478
    //   #65	-> 486
    //   #67	-> 532
    //   #72	-> 575
    //   #73	-> 585
    //   #74	-> 599
    //   #75	-> 612
    //   #76	-> 620
    //   #78	-> 665
    //   #81	-> 707
    //   #82	-> 712
    //   #83	-> 724
    //   #84	-> 737
    //   #85	-> 745
    //   #87	-> 790
    //   #91	-> 832
    //   #92	-> 844
    //   #93	-> 857
    //   #94	-> 865
    //   #96	-> 910
    //   #41	-> 949
    //   #102	-> 955
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   55	17	22	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   231	92	23	_level	Lnet/minecraft/world/level/Level;
    //   356	92	23	_level	Lnet/minecraft/world/level/Level;
    //   478	94	23	_level	Lnet/minecraft/world/level/Level;
    //   612	92	23	_level	Lnet/minecraft/world/level/Level;
    //   737	92	23	_level	Lnet/minecraft/world/level/Level;
    //   857	92	23	_level	Lnet/minecraft/world/level/Level;
    //   181	774	22	index0	I
    //   0	956	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	956	1	entity	Lnet/minecraft/world/entity/Entity;
    //   0	956	2	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   0	956	3	damage_amount	D
    //   12	944	5	entity_sword	Z
    //   15	941	6	guard	Z
    //   18	938	7	iron_body	Z
    //   21	935	8	iron_attack	Z
    //   24	932	9	iron_guard	Z
    //   27	929	10	num1	D
    //   30	926	12	num2	D
    //   33	923	14	x_pos	D
    //   36	920	16	y_pos	D
    //   39	917	18	z_pos	D
    //   42	914	20	soundPitch	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DamageEffectProcedureProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */