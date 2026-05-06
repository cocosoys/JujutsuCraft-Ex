package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIGravestoneProcedure {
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
    //   27: aconst_null
    //   28: astore #21
    //   30: aload #7
    //   32: instanceof net/mcreator/jujutsucraft/entity/EntityUnlimitedVoidEntity
    //   35: ifeq -> 207
    //   38: aload #7
    //   40: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   43: ldc 'cnt_beat'
    //   45: aload #7
    //   47: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   50: ldc 'cnt_beat'
    //   52: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   55: dconst_1
    //   56: dadd
    //   57: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   60: aload #7
    //   62: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   65: ldc 'cnt_beat'
    //   67: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   70: dconst_0
    //   71: dcmpl
    //   72: ifle -> 207
    //   75: aload #7
    //   77: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   80: ldc 'cnt_beat'
    //   82: ldc2_w -5.0
    //   85: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   88: aload_0
    //   89: instanceof net/minecraft/server/level/ServerLevel
    //   92: ifeq -> 147
    //   95: aload_0
    //   96: checkcast net/minecraft/server/level/ServerLevel
    //   99: astore #22
    //   101: aload #22
    //   103: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_UNLIMITED_VOID_HOLE : Lnet/minecraftforge/registries/RegistryObject;
    //   106: invokevirtual get : ()Ljava/lang/Object;
    //   109: checkcast net/minecraft/core/particles/SimpleParticleType
    //   112: aload #7
    //   114: invokevirtual m_20185_ : ()D
    //   117: aload #7
    //   119: invokevirtual m_20186_ : ()D
    //   122: aload #7
    //   124: invokevirtual m_20206_ : ()F
    //   127: f2d
    //   128: ldc2_w 0.5
    //   131: dmul
    //   132: dadd
    //   133: aload #7
    //   135: invokevirtual m_20189_ : ()D
    //   138: iconst_0
    //   139: dconst_0
    //   140: dconst_0
    //   141: dconst_0
    //   142: dconst_0
    //   143: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   146: pop
    //   147: aload_0
    //   148: instanceof net/minecraft/server/level/ServerLevel
    //   151: ifeq -> 207
    //   154: aload_0
    //   155: checkcast net/minecraft/server/level/ServerLevel
    //   158: astore #22
    //   160: aload #22
    //   162: getstatic net/minecraft/core/particles/ParticleTypes.f_123760_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   165: aload #7
    //   167: invokevirtual m_20185_ : ()D
    //   170: aload #7
    //   172: invokevirtual m_20186_ : ()D
    //   175: aload #7
    //   177: invokevirtual m_20206_ : ()F
    //   180: f2d
    //   181: ldc2_w 0.5
    //   184: dmul
    //   185: dadd
    //   186: aload #7
    //   188: invokevirtual m_20189_ : ()D
    //   191: bipush #10
    //   193: ldc2_w 2.0
    //   196: ldc2_w 2.0
    //   199: ldc2_w 2.0
    //   202: dconst_0
    //   203: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   206: pop
    //   207: aload #7
    //   209: instanceof net/mcreator/jujutsucraft/entity/EntityJupiterEntity
    //   212: ifeq -> 323
    //   215: aload #7
    //   217: astore #22
    //   219: aload #22
    //   221: aload #7
    //   223: invokevirtual m_146908_ : ()F
    //   226: f2d
    //   227: ldc2_w 0.5
    //   230: dadd
    //   231: d2f
    //   232: invokevirtual m_146922_ : (F)V
    //   235: aload #22
    //   237: aload #7
    //   239: invokevirtual m_146909_ : ()F
    //   242: invokevirtual m_146926_ : (F)V
    //   245: aload #22
    //   247: aload #22
    //   249: invokevirtual m_146908_ : ()F
    //   252: invokevirtual m_5618_ : (F)V
    //   255: aload #22
    //   257: aload #22
    //   259: invokevirtual m_146908_ : ()F
    //   262: invokevirtual m_5616_ : (F)V
    //   265: aload #22
    //   267: aload #22
    //   269: invokevirtual m_146908_ : ()F
    //   272: putfield f_19859_ : F
    //   275: aload #22
    //   277: aload #22
    //   279: invokevirtual m_146909_ : ()F
    //   282: putfield f_19860_ : F
    //   285: aload #22
    //   287: instanceof net/minecraft/world/entity/LivingEntity
    //   290: ifeq -> 320
    //   293: aload #22
    //   295: checkcast net/minecraft/world/entity/LivingEntity
    //   298: astore #23
    //   300: aload #23
    //   302: aload #23
    //   304: invokevirtual m_146908_ : ()F
    //   307: putfield f_20884_ : F
    //   310: aload #23
    //   312: aload #23
    //   314: invokevirtual m_146908_ : ()F
    //   317: putfield f_20886_ : F
    //   320: goto -> 760
    //   323: aload #7
    //   325: instanceof net/mcreator/jujutsucraft/entity/EntityCockroachEggsEntity
    //   328: ifeq -> 359
    //   331: invokestatic random : ()D
    //   334: ldc2_w 0.025
    //   337: dcmpg
    //   338: ifge -> 760
    //   341: aload #7
    //   343: instanceof net/mcreator/jujutsucraft/entity/EntityCockroachEggsEntity
    //   346: ifeq -> 760
    //   349: aload #7
    //   351: ldc 'shake'
    //   353: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   356: goto -> 760
    //   359: aload #7
    //   361: instanceof net/mcreator/jujutsucraft/entity/EntityHeartEntity
    //   364: ifeq -> 629
    //   367: aload #7
    //   369: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   372: ldc 'cnt_beat'
    //   374: aload #7
    //   376: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   379: ldc 'cnt_beat'
    //   381: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   384: dconst_1
    //   385: dadd
    //   386: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   389: aload #7
    //   391: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   394: ldc 'cnt_beat'
    //   396: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   399: ldc2_w 22.0
    //   402: dcmpl
    //   403: ifle -> 760
    //   406: aload #7
    //   408: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   411: ldc 'cnt_beat'
    //   413: dconst_0
    //   414: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   417: aload #7
    //   419: instanceof net/mcreator/jujutsucraft/entity/EntityHeartEntity
    //   422: ifeq -> 432
    //   425: aload #7
    //   427: ldc 'heart_beat'
    //   429: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   432: aload_0
    //   433: instanceof net/minecraft/world/level/Level
    //   436: ifeq -> 529
    //   439: aload_0
    //   440: checkcast net/minecraft/world/level/Level
    //   443: astore #22
    //   445: aload #22
    //   447: invokevirtual m_5776_ : ()Z
    //   450: ifne -> 494
    //   453: aload #22
    //   455: aconst_null
    //   456: dload_1
    //   457: dload_3
    //   458: dload #5
    //   460: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   463: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   466: new net/minecraft/resources/ResourceLocation
    //   469: dup
    //   470: ldc 'entity.warden.heartbeat'
    //   472: invokespecial <init> : (Ljava/lang/String;)V
    //   475: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   480: checkcast net/minecraft/sounds/SoundEvent
    //   483: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   486: fconst_2
    //   487: fconst_1
    //   488: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   491: goto -> 529
    //   494: aload #22
    //   496: dload_1
    //   497: dload_3
    //   498: dload #5
    //   500: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   503: new net/minecraft/resources/ResourceLocation
    //   506: dup
    //   507: ldc 'entity.warden.heartbeat'
    //   509: invokespecial <init> : (Ljava/lang/String;)V
    //   512: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   517: checkcast net/minecraft/sounds/SoundEvent
    //   520: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   523: fconst_2
    //   524: fconst_1
    //   525: iconst_0
    //   526: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   529: aload_0
    //   530: instanceof net/minecraft/world/level/Level
    //   533: ifeq -> 626
    //   536: aload_0
    //   537: checkcast net/minecraft/world/level/Level
    //   540: astore #22
    //   542: aload #22
    //   544: invokevirtual m_5776_ : ()Z
    //   547: ifne -> 591
    //   550: aload #22
    //   552: aconst_null
    //   553: dload_1
    //   554: dload_3
    //   555: dload #5
    //   557: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   560: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   563: new net/minecraft/resources/ResourceLocation
    //   566: dup
    //   567: ldc 'entity.warden.heartbeat'
    //   569: invokespecial <init> : (Ljava/lang/String;)V
    //   572: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   577: checkcast net/minecraft/sounds/SoundEvent
    //   580: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   583: fconst_2
    //   584: fconst_1
    //   585: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   588: goto -> 626
    //   591: aload #22
    //   593: dload_1
    //   594: dload_3
    //   595: dload #5
    //   597: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   600: new net/minecraft/resources/ResourceLocation
    //   603: dup
    //   604: ldc 'entity.warden.heartbeat'
    //   606: invokespecial <init> : (Ljava/lang/String;)V
    //   609: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   614: checkcast net/minecraft/sounds/SoundEvent
    //   617: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   620: fconst_2
    //   621: fconst_1
    //   622: iconst_0
    //   623: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   626: goto -> 760
    //   629: aload #7
    //   631: instanceof net/mcreator/jujutsucraft/entity/EntityGuillotineEntity
    //   634: ifeq -> 760
    //   637: aload #7
    //   639: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   642: ldc 'y_offset'
    //   644: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   647: dconst_0
    //   648: dcmpg
    //   649: ifge -> 760
    //   652: aload #7
    //   654: astore #22
    //   656: aload #22
    //   658: dload_1
    //   659: dload_3
    //   660: ldc2_w -0.5
    //   663: aload #7
    //   665: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   668: ldc 'y_offset'
    //   670: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   673: invokestatic max : (DD)D
    //   676: dsub
    //   677: dload #5
    //   679: invokevirtual m_6021_ : (DDD)V
    //   682: aload #22
    //   684: instanceof net/minecraft/server/level/ServerPlayer
    //   687: ifeq -> 736
    //   690: aload #22
    //   692: checkcast net/minecraft/server/level/ServerPlayer
    //   695: astore #23
    //   697: aload #23
    //   699: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   702: dload_1
    //   703: dload_3
    //   704: ldc2_w -0.5
    //   707: aload #7
    //   709: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   712: ldc 'y_offset'
    //   714: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   717: invokestatic max : (DD)D
    //   720: dsub
    //   721: dload #5
    //   723: aload #22
    //   725: invokevirtual m_146908_ : ()F
    //   728: aload #22
    //   730: invokevirtual m_146909_ : ()F
    //   733: invokevirtual m_9774_ : (DDDFF)V
    //   736: aload #7
    //   738: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   741: ldc 'y_offset'
    //   743: aload #7
    //   745: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   748: ldc 'y_offset'
    //   750: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   753: ldc2_w 0.5
    //   756: dadd
    //   757: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   760: aload #7
    //   762: new net/minecraft/world/phys/Vec3
    //   765: dup
    //   766: dconst_0
    //   767: dconst_0
    //   768: dconst_0
    //   769: invokespecial <init> : (DDD)V
    //   772: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   775: aload #7
    //   777: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   780: ldc 'NameRanged_ranged'
    //   782: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   785: dconst_0
    //   786: dcmpl
    //   787: ifeq -> 901
    //   790: aload_0
    //   791: aload #7
    //   793: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   796: ifeq -> 901
    //   799: aload_0
    //   800: aload #7
    //   802: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   805: ldc 'OWNER_UUID'
    //   807: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   810: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   813: astore #21
    //   815: aload #7
    //   817: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   820: ldc 'NameRanged_ranged'
    //   822: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   825: aload #21
    //   827: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   830: ldc 'NameRanged'
    //   832: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   835: dcmpl
    //   836: ifne -> 901
    //   839: iconst_1
    //   840: istore #8
    //   842: aload #21
    //   844: instanceof net/minecraft/world/entity/LivingEntity
    //   847: ifeq -> 874
    //   850: aload #21
    //   852: checkcast net/minecraft/world/entity/LivingEntity
    //   855: astore #22
    //   857: aload #22
    //   859: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   862: invokevirtual get : ()Ljava/lang/Object;
    //   865: checkcast net/minecraft/world/effect/MobEffect
    //   868: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   871: ifne -> 901
    //   874: aload #21
    //   876: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   879: ldc 'select'
    //   881: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   884: dconst_0
    //   885: dcmpl
    //   886: ifne -> 901
    //   889: aload #7
    //   891: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   894: ldc_w 'flag'
    //   897: iconst_1
    //   898: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   901: iload #8
    //   903: ifne -> 918
    //   906: aload #7
    //   908: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   911: ldc_w 'flag'
    //   914: iconst_1
    //   915: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   918: aload #7
    //   920: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   923: ldc_w 'flag'
    //   926: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   929: ifeq -> 948
    //   932: aload #7
    //   934: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   937: invokevirtual m_5776_ : ()Z
    //   940: ifne -> 948
    //   943: aload #7
    //   945: invokevirtual m_146870_ : ()V
    //   948: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #28	-> 0
    //   #29	-> 5
    //   #30	-> 6
    //   #31	-> 9
    //   #32	-> 12
    //   #33	-> 15
    //   #34	-> 18
    //   #35	-> 21
    //   #36	-> 24
    //   #37	-> 27
    //   #38	-> 30
    //   #39	-> 38
    //   #40	-> 60
    //   #41	-> 75
    //   #42	-> 88
    //   #43	-> 101
    //   #44	-> 147
    //   #45	-> 160
    //   #48	-> 207
    //   #50	-> 215
    //   #51	-> 219
    //   #52	-> 235
    //   #53	-> 245
    //   #54	-> 255
    //   #55	-> 265
    //   #56	-> 275
    //   #57	-> 285
    //   #58	-> 300
    //   #59	-> 310
    //   #61	-> 320
    //   #62	-> 323
    //   #63	-> 331
    //   #64	-> 341
    //   #65	-> 349
    //   #68	-> 359
    //   #69	-> 367
    //   #70	-> 389
    //   #71	-> 406
    //   #72	-> 417
    //   #73	-> 425
    //   #75	-> 432
    //   #76	-> 445
    //   #77	-> 453
    //   #79	-> 494
    //   #82	-> 529
    //   #83	-> 542
    //   #84	-> 550
    //   #86	-> 591
    //   #90	-> 629
    //   #91	-> 637
    //   #93	-> 652
    //   #94	-> 656
    //   #95	-> 682
    //   #96	-> 697
    //   #98	-> 736
    //   #101	-> 760
    //   #102	-> 775
    //   #103	-> 790
    //   #104	-> 799
    //   #105	-> 815
    //   #106	-> 839
    //   #107	-> 842
    //   #108	-> 889
    //   #113	-> 901
    //   #114	-> 906
    //   #116	-> 918
    //   #117	-> 932
    //   #118	-> 943
    //   #120	-> 948
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   101	46	22	_level	Lnet/minecraft/server/level/ServerLevel;
    //   160	47	22	_level	Lnet/minecraft/server/level/ServerLevel;
    //   300	20	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   219	101	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   445	84	22	_level	Lnet/minecraft/world/level/Level;
    //   542	84	22	_level	Lnet/minecraft/world/level/Level;
    //   697	39	23	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   656	80	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   857	17	22	_livEnt41	Lnet/minecraft/world/entity/LivingEntity;
    //   0	949	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	949	1	x	D
    //   0	949	3	y	D
    //   0	949	5	z	D
    //   0	949	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	940	8	flag	Z
    //   12	937	9	x_pos	D
    //   15	934	11	y_pos	D
    //   18	931	13	z_pos	D
    //   21	928	15	yaw	D
    //   24	925	17	pitch	D
    //   27	922	19	dis	D
    //   30	919	21	entity_a	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIGravestoneProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */