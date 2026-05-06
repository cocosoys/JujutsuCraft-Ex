package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class ProjectionSorceryEffectStartedappliedProcedure {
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
    //   18: aload #7
    //   20: invokevirtual m_6084_ : ()Z
    //   23: ifeq -> 982
    //   26: aload #7
    //   28: instanceof net/mcreator/jujutsucraft/entity/ZeninNaobitoEntity
    //   31: ifne -> 982
    //   34: aload #7
    //   36: instanceof net/mcreator/jujutsucraft/entity/ZeninNaoyaEntity
    //   39: ifne -> 982
    //   42: aload #7
    //   44: instanceof net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   47: ifne -> 982
    //   50: aload #7
    //   52: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   55: ldc 'select'
    //   57: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   60: dconst_0
    //   61: dcmpl
    //   62: ifne -> 258
    //   65: aload #7
    //   67: instanceof net/minecraft/world/entity/LivingEntity
    //   70: ifeq -> 97
    //   73: aload #7
    //   75: checkcast net/minecraft/world/entity/LivingEntity
    //   78: astore #16
    //   80: aload #16
    //   82: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   85: invokevirtual get : ()Ljava/lang/Object;
    //   88: checkcast net/minecraft/world/effect/MobEffect
    //   91: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   94: ifne -> 162
    //   97: aload #7
    //   99: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   102: ldc 'skill'
    //   104: ldc2_w -1000.0
    //   107: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   110: aload #7
    //   112: instanceof net/minecraft/world/entity/LivingEntity
    //   115: ifeq -> 162
    //   118: aload #7
    //   120: checkcast net/minecraft/world/entity/LivingEntity
    //   123: astore #17
    //   125: aload #17
    //   127: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   130: invokevirtual m_5776_ : ()Z
    //   133: ifne -> 162
    //   136: aload #17
    //   138: new net/minecraft/world/effect/MobEffectInstance
    //   141: dup
    //   142: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   145: invokevirtual get : ()Ljava/lang/Object;
    //   148: checkcast net/minecraft/world/effect/MobEffect
    //   151: iconst_1
    //   152: iconst_0
    //   153: iconst_0
    //   154: iconst_0
    //   155: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   158: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   161: pop
    //   162: aload #7
    //   164: instanceof net/minecraft/world/entity/LivingEntity
    //   167: ifeq -> 192
    //   170: aload #7
    //   172: checkcast net/minecraft/world/entity/LivingEntity
    //   175: astore #16
    //   177: aload #16
    //   179: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   182: invokevirtual get : ()Ljava/lang/Object;
    //   185: checkcast net/minecraft/world/effect/MobEffect
    //   188: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   191: pop
    //   192: aload #7
    //   194: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   197: ldc 'skill'
    //   199: ldc2_w -1000.0
    //   202: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   205: aload #7
    //   207: instanceof net/minecraft/world/entity/LivingEntity
    //   210: ifeq -> 258
    //   213: aload #7
    //   215: checkcast net/minecraft/world/entity/LivingEntity
    //   218: astore #16
    //   220: aload #16
    //   222: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   225: invokevirtual m_5776_ : ()Z
    //   228: ifne -> 258
    //   231: aload #16
    //   233: new net/minecraft/world/effect/MobEffectInstance
    //   236: dup
    //   237: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   240: invokevirtual get : ()Ljava/lang/Object;
    //   243: checkcast net/minecraft/world/effect/MobEffect
    //   246: bipush #20
    //   248: iconst_0
    //   249: iconst_0
    //   250: iconst_0
    //   251: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   254: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   257: pop
    //   258: aload #7
    //   260: instanceof net/minecraft/world/entity/LivingEntity
    //   263: ifeq -> 311
    //   266: aload #7
    //   268: checkcast net/minecraft/world/entity/LivingEntity
    //   271: astore #16
    //   273: aload #16
    //   275: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   278: invokevirtual m_5776_ : ()Z
    //   281: ifne -> 311
    //   284: aload #16
    //   286: new net/minecraft/world/effect/MobEffectInstance
    //   289: dup
    //   290: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   293: invokevirtual get : ()Ljava/lang/Object;
    //   296: checkcast net/minecraft/world/effect/MobEffect
    //   299: bipush #20
    //   301: iconst_0
    //   302: iconst_0
    //   303: iconst_0
    //   304: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   307: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   310: pop
    //   311: aload #7
    //   313: instanceof net/minecraft/world/entity/LivingEntity
    //   316: ifeq -> 364
    //   319: aload #7
    //   321: checkcast net/minecraft/world/entity/LivingEntity
    //   324: astore #16
    //   326: aload #16
    //   328: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   331: invokevirtual m_5776_ : ()Z
    //   334: ifne -> 364
    //   337: aload #16
    //   339: new net/minecraft/world/effect/MobEffectInstance
    //   342: dup
    //   343: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   346: invokevirtual get : ()Ljava/lang/Object;
    //   349: checkcast net/minecraft/world/effect/MobEffect
    //   352: bipush #20
    //   354: iconst_0
    //   355: iconst_0
    //   356: iconst_0
    //   357: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   360: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   363: pop
    //   364: aload #7
    //   366: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   369: ldc 'NameRanged'
    //   371: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   374: dconst_0
    //   375: dcmpl
    //   376: ifne -> 392
    //   379: aload #7
    //   381: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   384: ldc 'NameRanged'
    //   386: invokestatic random : ()D
    //   389: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   392: aload_0
    //   393: instanceof net/minecraft/world/level/Level
    //   396: ifeq -> 489
    //   399: aload_0
    //   400: checkcast net/minecraft/world/level/Level
    //   403: astore #16
    //   405: aload #16
    //   407: invokevirtual m_5776_ : ()Z
    //   410: ifne -> 454
    //   413: aload #16
    //   415: aconst_null
    //   416: dload_1
    //   417: dload_3
    //   418: dload #5
    //   420: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   423: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   426: new net/minecraft/resources/ResourceLocation
    //   429: dup
    //   430: ldc 'jujutsucraft:frame_set'
    //   432: invokespecial <init> : (Ljava/lang/String;)V
    //   435: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   440: checkcast net/minecraft/sounds/SoundEvent
    //   443: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   446: fconst_1
    //   447: fconst_1
    //   448: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   451: goto -> 489
    //   454: aload #16
    //   456: dload_1
    //   457: dload_3
    //   458: dload #5
    //   460: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   463: new net/minecraft/resources/ResourceLocation
    //   466: dup
    //   467: ldc 'jujutsucraft:frame_set'
    //   469: invokespecial <init> : (Ljava/lang/String;)V
    //   472: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   477: checkcast net/minecraft/sounds/SoundEvent
    //   480: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   483: fconst_1
    //   484: fconst_1
    //   485: iconst_0
    //   486: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   489: aload #7
    //   491: invokevirtual m_20185_ : ()D
    //   494: dstore #12
    //   496: aload #7
    //   498: invokevirtual m_20186_ : ()D
    //   501: ldc2_w 0.75
    //   504: dadd
    //   505: dstore #10
    //   507: aload #7
    //   509: invokevirtual m_20189_ : ()D
    //   512: dstore #8
    //   514: aload_0
    //   515: instanceof net/minecraft/server/level/ServerLevel
    //   518: ifeq -> 895
    //   521: aload_0
    //   522: checkcast net/minecraft/server/level/ServerLevel
    //   525: astore #16
    //   527: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.FRAME : Lnet/minecraftforge/registries/RegistryObject;
    //   530: invokevirtual get : ()Ljava/lang/Object;
    //   533: checkcast net/minecraft/world/entity/EntityType
    //   536: aload #16
    //   538: aconst_null
    //   539: aconst_null
    //   540: dload #12
    //   542: dload #10
    //   544: dload #8
    //   546: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   549: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   552: iconst_0
    //   553: iconst_0
    //   554: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   557: astore #17
    //   559: aload #17
    //   561: ifnull -> 895
    //   564: aload #17
    //   566: aload_0
    //   567: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   572: invokeinterface m_188501_ : ()F
    //   577: ldc 360.0
    //   579: fmul
    //   580: invokevirtual m_146922_ : (F)V
    //   583: aload #17
    //   585: astore #18
    //   587: aload #18
    //   589: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   592: invokevirtual m_5776_ : ()Z
    //   595: ifne -> 689
    //   598: aload #18
    //   600: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   603: ifnull -> 689
    //   606: aload #18
    //   608: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   611: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   614: new net/minecraft/commands/CommandSourceStack
    //   617: dup
    //   618: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   621: aload #18
    //   623: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   626: aload #18
    //   628: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   631: aload #18
    //   633: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   636: instanceof net/minecraft/server/level/ServerLevel
    //   639: ifeq -> 653
    //   642: aload #18
    //   644: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   647: checkcast net/minecraft/server/level/ServerLevel
    //   650: goto -> 654
    //   653: aconst_null
    //   654: iconst_4
    //   655: aload #18
    //   657: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   660: invokeinterface getString : ()Ljava/lang/String;
    //   665: aload #18
    //   667: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   670: aload #18
    //   672: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   675: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   678: aload #18
    //   680: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   683: ldc 'data merge entity @s {NoAI:1b}'
    //   685: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   688: pop
    //   689: aload #17
    //   691: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   694: ldc 'NameRanged_ranged'
    //   696: aload #7
    //   698: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   701: ldc 'NameRanged'
    //   703: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   706: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   709: aload #17
    //   711: astore #18
    //   713: aload #18
    //   715: aload #7
    //   717: invokevirtual m_146908_ : ()F
    //   720: invokevirtual m_146922_ : (F)V
    //   723: aload #18
    //   725: aload #7
    //   727: invokevirtual m_146909_ : ()F
    //   730: invokevirtual m_146926_ : (F)V
    //   733: aload #18
    //   735: aload #18
    //   737: invokevirtual m_146908_ : ()F
    //   740: invokevirtual m_5618_ : (F)V
    //   743: aload #18
    //   745: aload #18
    //   747: invokevirtual m_146908_ : ()F
    //   750: invokevirtual m_5616_ : (F)V
    //   753: aload #18
    //   755: aload #18
    //   757: invokevirtual m_146908_ : ()F
    //   760: putfield f_19859_ : F
    //   763: aload #18
    //   765: aload #18
    //   767: invokevirtual m_146909_ : ()F
    //   770: putfield f_19860_ : F
    //   773: aload #18
    //   775: instanceof net/minecraft/world/entity/LivingEntity
    //   778: ifeq -> 808
    //   781: aload #18
    //   783: checkcast net/minecraft/world/entity/LivingEntity
    //   786: astore #19
    //   788: aload #19
    //   790: aload #19
    //   792: invokevirtual m_146908_ : ()F
    //   795: putfield f_20884_ : F
    //   798: aload #19
    //   800: aload #19
    //   802: invokevirtual m_146908_ : ()F
    //   805: putfield f_20886_ : F
    //   808: aload #17
    //   810: instanceof net/minecraft/world/entity/LivingEntity
    //   813: ifeq -> 855
    //   816: aload #17
    //   818: checkcast net/minecraft/world/entity/LivingEntity
    //   821: astore #18
    //   823: aload #18
    //   825: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   828: invokevirtual m_5776_ : ()Z
    //   831: ifne -> 855
    //   834: aload #18
    //   836: new net/minecraft/world/effect/MobEffectInstance
    //   839: dup
    //   840: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   843: iconst_2
    //   844: bipush #9
    //   846: iconst_0
    //   847: iconst_0
    //   848: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   851: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   854: pop
    //   855: aload #17
    //   857: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   860: ldc_w 'FREEZE_UUID'
    //   863: aload #7
    //   865: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   868: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   871: aload #17
    //   873: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   876: ldc_w 'OWNER_UUID'
    //   879: aload #7
    //   881: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   884: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   887: aload #16
    //   889: aload #17
    //   891: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   894: pop
    //   895: aload #7
    //   897: new net/minecraft/world/phys/Vec3
    //   900: dup
    //   901: dconst_0
    //   902: dconst_0
    //   903: dconst_0
    //   904: invokespecial <init> : (DDD)V
    //   907: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   910: aload #7
    //   912: astore #16
    //   914: aload #16
    //   916: aload #7
    //   918: invokevirtual m_20185_ : ()D
    //   921: aload #7
    //   923: invokevirtual m_20186_ : ()D
    //   926: aload #7
    //   928: invokevirtual m_20189_ : ()D
    //   931: invokevirtual m_6021_ : (DDD)V
    //   934: aload #16
    //   936: instanceof net/minecraft/server/level/ServerPlayer
    //   939: ifeq -> 982
    //   942: aload #16
    //   944: checkcast net/minecraft/server/level/ServerPlayer
    //   947: astore #17
    //   949: aload #17
    //   951: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   954: aload #7
    //   956: invokevirtual m_20185_ : ()D
    //   959: aload #7
    //   961: invokevirtual m_20186_ : ()D
    //   964: aload #7
    //   966: invokevirtual m_20189_ : ()D
    //   969: aload #16
    //   971: invokevirtual m_146908_ : ()F
    //   974: aload #16
    //   976: invokevirtual m_146909_ : ()F
    //   979: invokevirtual m_9774_ : (DDDFF)V
    //   982: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #29	-> 0
    //   #30	-> 5
    //   #31	-> 6
    //   #32	-> 9
    //   #33	-> 12
    //   #34	-> 15
    //   #35	-> 18
    //   #36	-> 26
    //   #37	-> 50
    //   #38	-> 65
    //   #39	-> 97
    //   #40	-> 110
    //   #41	-> 136
    //   #43	-> 162
    //   #44	-> 177
    //   #45	-> 192
    //   #46	-> 205
    //   #47	-> 231
    //   #49	-> 258
    //   #50	-> 284
    //   #51	-> 311
    //   #52	-> 337
    //   #53	-> 364
    //   #54	-> 379
    //   #56	-> 392
    //   #57	-> 405
    //   #58	-> 413
    //   #60	-> 454
    //   #63	-> 489
    //   #64	-> 496
    //   #65	-> 507
    //   #66	-> 514
    //   #67	-> 527
    //   #68	-> 559
    //   #69	-> 564
    //   #71	-> 583
    //   #72	-> 587
    //   #73	-> 606
    //   #74	-> 657
    //   #73	-> 685
    //   #77	-> 689
    //   #79	-> 709
    //   #80	-> 713
    //   #81	-> 723
    //   #82	-> 733
    //   #83	-> 743
    //   #84	-> 753
    //   #85	-> 763
    //   #86	-> 773
    //   #87	-> 788
    //   #88	-> 798
    //   #91	-> 808
    //   #92	-> 834
    //   #93	-> 855
    //   #94	-> 871
    //   #95	-> 887
    //   #98	-> 895
    //   #100	-> 910
    //   #101	-> 914
    //   #102	-> 934
    //   #103	-> 949
    //   #107	-> 982
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   80	17	16	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   125	37	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   177	15	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   220	38	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   273	38	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   326	38	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   405	84	16	_level	Lnet/minecraft/world/level/Level;
    //   587	102	18	_ent	Lnet/minecraft/world/entity/Entity;
    //   788	20	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   713	95	18	_ent	Lnet/minecraft/world/entity/Entity;
    //   823	32	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   559	336	17	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   527	368	16	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   949	33	17	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   914	68	16	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	983	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	983	1	x	D
    //   0	983	3	y	D
    //   0	983	5	z	D
    //   0	983	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	974	8	z_pos	D
    //   12	971	10	y_pos	D
    //   15	968	12	x_pos	D
    //   18	965	14	HP	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ProjectionSorceryEffectStartedappliedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */