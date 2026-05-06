package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class CrystalExplosionProcedure {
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
    //   39: dconst_0
    //   40: dstore #25
    //   42: dconst_0
    //   43: dstore #27
    //   45: dconst_0
    //   46: dstore #29
    //   48: dconst_0
    //   49: dstore #31
    //   51: dconst_0
    //   52: dstore #33
    //   54: dconst_0
    //   55: dstore #35
    //   57: ldc ''
    //   59: astore #37
    //   61: aload_1
    //   62: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   65: ldc 'cnt2'
    //   67: aload_1
    //   68: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   71: ldc 'cnt2'
    //   73: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   76: dconst_1
    //   77: dadd
    //   78: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   81: aload_1
    //   82: instanceof net/minecraft/world/entity/LivingEntity
    //   85: ifeq -> 140
    //   88: aload_1
    //   89: checkcast net/minecraft/world/entity/LivingEntity
    //   92: astore #38
    //   94: aload #38
    //   96: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   99: invokevirtual m_5776_ : ()Z
    //   102: ifne -> 140
    //   105: aload #38
    //   107: new net/minecraft/world/effect/MobEffectInstance
    //   110: dup
    //   111: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   114: invokevirtual get : ()Ljava/lang/Object;
    //   117: checkcast net/minecraft/world/effect/MobEffect
    //   120: aload_1
    //   121: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   124: ldc 'COOLDOWN_TICKS'
    //   126: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   129: d2i
    //   130: iconst_0
    //   131: iconst_0
    //   132: iconst_0
    //   133: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   136: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   139: pop
    //   140: aload_1
    //   141: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   144: ldc 'cnt1'
    //   146: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   149: dconst_0
    //   150: dcmpg
    //   151: ifgt -> 949
    //   154: aload_1
    //   155: invokevirtual m_146908_ : ()F
    //   158: ldc 90.0
    //   160: fadd
    //   161: f2d
    //   162: invokestatic toRadians : (D)D
    //   165: dstore #21
    //   167: aload_1
    //   168: invokevirtual m_146909_ : ()F
    //   171: f2d
    //   172: invokestatic toRadians : (D)D
    //   175: dstore #9
    //   177: aload_1
    //   178: invokevirtual m_20185_ : ()D
    //   181: dload #21
    //   183: invokestatic cos : (D)D
    //   186: dload #9
    //   188: invokestatic cos : (D)D
    //   191: dmul
    //   192: ldc2_w 1.5
    //   195: aload_1
    //   196: invokevirtual m_20205_ : ()F
    //   199: f2d
    //   200: dadd
    //   201: dmul
    //   202: dadd
    //   203: dstore #13
    //   205: aload_1
    //   206: invokevirtual m_20186_ : ()D
    //   209: aload_1
    //   210: invokevirtual m_20206_ : ()F
    //   213: f2d
    //   214: ldc2_w 0.6
    //   217: dmul
    //   218: dadd
    //   219: dload #9
    //   221: invokestatic sin : (D)D
    //   224: ldc2_w -1.0
    //   227: dmul
    //   228: ldc2_w 1.5
    //   231: aload_1
    //   232: invokevirtual m_20205_ : ()F
    //   235: f2d
    //   236: dadd
    //   237: dmul
    //   238: dadd
    //   239: dstore #31
    //   241: aload_1
    //   242: invokevirtual m_20189_ : ()D
    //   245: dload #21
    //   247: invokestatic sin : (D)D
    //   250: dload #9
    //   252: invokestatic cos : (D)D
    //   255: dmul
    //   256: ldc2_w 1.5
    //   259: aload_1
    //   260: invokevirtual m_20205_ : ()F
    //   263: f2d
    //   264: dadd
    //   265: dmul
    //   266: dadd
    //   267: dstore #15
    //   269: aload_1
    //   270: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   273: ldc 'cnt6'
    //   275: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   278: ldc2_w 5.0
    //   281: dcmpl
    //   282: iflt -> 329
    //   285: aload_0
    //   286: instanceof net/minecraft/server/level/ServerLevel
    //   289: ifeq -> 326
    //   292: aload_0
    //   293: checkcast net/minecraft/server/level/ServerLevel
    //   296: astore #38
    //   298: aload #38
    //   300: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   303: dload #13
    //   305: dload #31
    //   307: dload #15
    //   309: iconst_2
    //   310: ldc2_w 0.1
    //   313: ldc2_w 0.1
    //   316: ldc2_w 0.1
    //   319: ldc2_w 0.2
    //   322: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   325: pop
    //   326: goto -> 620
    //   329: aload_1
    //   330: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   333: ldc 'cnt6'
    //   335: aload_1
    //   336: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   339: ldc 'cnt6'
    //   341: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   344: ldc2_w 0.1
    //   347: dadd
    //   348: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   351: aload_1
    //   352: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   355: ldc 'cnt6'
    //   357: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   360: ldc2_w 5.0
    //   363: dcmpl
    //   364: iflt -> 525
    //   367: aload_1
    //   368: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   371: ldc 'cnt6'
    //   373: ldc2_w 5.0
    //   376: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   379: aload_0
    //   380: instanceof net/minecraft/server/level/ServerLevel
    //   383: ifeq -> 421
    //   386: aload_0
    //   387: checkcast net/minecraft/server/level/ServerLevel
    //   390: astore #38
    //   392: aload #38
    //   394: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   397: dload #13
    //   399: dload #31
    //   401: dload #15
    //   403: bipush #10
    //   405: ldc2_w 0.1
    //   408: ldc2_w 0.1
    //   411: ldc2_w 0.1
    //   414: ldc2_w 0.5
    //   417: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   420: pop
    //   421: aload_0
    //   422: instanceof net/minecraft/world/level/Level
    //   425: ifeq -> 522
    //   428: aload_0
    //   429: checkcast net/minecraft/world/level/Level
    //   432: astore #38
    //   434: aload #38
    //   436: invokevirtual m_5776_ : ()Z
    //   439: ifne -> 485
    //   442: aload #38
    //   444: aconst_null
    //   445: dload #13
    //   447: dload #31
    //   449: dload #15
    //   451: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   454: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   457: new net/minecraft/resources/ResourceLocation
    //   460: dup
    //   461: ldc 'entity.generic.explode'
    //   463: invokespecial <init> : (Ljava/lang/String;)V
    //   466: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   471: checkcast net/minecraft/sounds/SoundEvent
    //   474: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   477: fconst_1
    //   478: fconst_1
    //   479: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   482: goto -> 522
    //   485: aload #38
    //   487: dload #13
    //   489: dload #31
    //   491: dload #15
    //   493: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   496: new net/minecraft/resources/ResourceLocation
    //   499: dup
    //   500: ldc 'entity.generic.explode'
    //   502: invokespecial <init> : (Ljava/lang/String;)V
    //   505: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   510: checkcast net/minecraft/sounds/SoundEvent
    //   513: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   516: fconst_1
    //   517: fconst_1
    //   518: iconst_0
    //   519: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   522: goto -> 566
    //   525: aload_0
    //   526: instanceof net/minecraft/server/level/ServerLevel
    //   529: ifeq -> 566
    //   532: aload_0
    //   533: checkcast net/minecraft/server/level/ServerLevel
    //   536: astore #38
    //   538: aload #38
    //   540: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   543: dload #13
    //   545: dload #31
    //   547: dload #15
    //   549: iconst_2
    //   550: ldc2_w 0.1
    //   553: ldc2_w 0.1
    //   556: ldc2_w 0.1
    //   559: ldc2_w 0.1
    //   562: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   565: pop
    //   566: aload_1
    //   567: instanceof net/minecraft/world/entity/player/Player
    //   570: ifeq -> 620
    //   573: aload_1
    //   574: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   577: aconst_null
    //   578: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   581: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   584: dup
    //   585: invokespecial <init> : ()V
    //   588: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   591: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   594: getfield PlayerCursePowerChange : D
    //   597: dconst_1
    //   598: dsub
    //   599: dstore #38
    //   601: aload_1
    //   602: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   605: aconst_null
    //   606: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   609: dload #38
    //   611: aload_1
    //   612: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   617: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   620: aload_1
    //   621: instanceof net/minecraft/world/entity/Mob
    //   624: ifeq -> 641
    //   627: aload_1
    //   628: checkcast net/minecraft/world/entity/Mob
    //   631: astore #38
    //   633: aload #38
    //   635: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   638: goto -> 642
    //   641: aconst_null
    //   642: instanceof net/minecraft/world/entity/LivingEntity
    //   645: ifeq -> 848
    //   648: aload_1
    //   649: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   652: ldc 'PRESS_Z'
    //   654: iconst_0
    //   655: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   658: aload_0
    //   659: aload_1
    //   660: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   663: ldc2_w 8.0
    //   666: dcmpl
    //   667: ifle -> 822
    //   670: aload_1
    //   671: instanceof net/minecraft/world/entity/Mob
    //   674: ifeq -> 691
    //   677: aload_1
    //   678: checkcast net/minecraft/world/entity/Mob
    //   681: astore #39
    //   683: aload #39
    //   685: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   688: goto -> 692
    //   691: aconst_null
    //   692: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   695: ldc_w 'skill'
    //   698: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   701: dconst_0
    //   702: dcmpl
    //   703: ifeq -> 812
    //   706: aload_1
    //   707: instanceof net/minecraft/world/entity/Mob
    //   710: ifeq -> 727
    //   713: aload_1
    //   714: checkcast net/minecraft/world/entity/Mob
    //   717: astore #40
    //   719: aload #40
    //   721: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   724: goto -> 728
    //   727: aconst_null
    //   728: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   731: ldc_w 'skill'
    //   734: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   737: dconst_0
    //   738: dcmpl
    //   739: ifeq -> 776
    //   742: aload_1
    //   743: instanceof net/minecraft/world/entity/Mob
    //   746: ifeq -> 763
    //   749: aload_1
    //   750: checkcast net/minecraft/world/entity/Mob
    //   753: astore #41
    //   755: aload #41
    //   757: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   760: goto -> 764
    //   763: aconst_null
    //   764: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   767: ldc_w 'attack'
    //   770: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   773: ifne -> 812
    //   776: aload_1
    //   777: instanceof net/minecraft/world/entity/Mob
    //   780: ifeq -> 797
    //   783: aload_1
    //   784: checkcast net/minecraft/world/entity/Mob
    //   787: astore #42
    //   789: aload #42
    //   791: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   794: goto -> 798
    //   797: aconst_null
    //   798: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   801: ldc_w 'Damage'
    //   804: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   807: dconst_0
    //   808: dcmpl
    //   809: ifne -> 822
    //   812: aload_1
    //   813: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   816: ldc 'PRESS_Z'
    //   818: iconst_1
    //   819: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   822: aload_1
    //   823: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   826: ldc 'cnt6'
    //   828: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   831: ldc2_w 5.0
    //   834: dcmpl
    //   835: iflt -> 848
    //   838: aload_1
    //   839: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   842: ldc 'PRESS_Z'
    //   844: iconst_0
    //   845: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   848: aload_1
    //   849: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   852: ldc 'PRESS_Z'
    //   854: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   857: ifeq -> 885
    //   860: aload_1
    //   861: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   864: ldc 'cnt2'
    //   866: aload_1
    //   867: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   870: ldc 'cnt2'
    //   872: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   875: dconst_0
    //   876: invokestatic min : (DD)D
    //   879: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   882: goto -> 949
    //   885: aload_1
    //   886: instanceof net/minecraft/world/entity/LivingEntity
    //   889: ifeq -> 907
    //   892: aload_1
    //   893: checkcast net/minecraft/world/entity/LivingEntity
    //   896: astore #38
    //   898: aload #38
    //   900: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   903: iconst_1
    //   904: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   907: aload_1
    //   908: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   911: ldc_w 'x_pos'
    //   914: aload_1
    //   915: invokevirtual m_20185_ : ()D
    //   918: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   921: aload_1
    //   922: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   925: ldc_w 'y_pos'
    //   928: aload_1
    //   929: invokevirtual m_20186_ : ()D
    //   932: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   935: aload_1
    //   936: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   939: ldc_w 'z_pos'
    //   942: aload_1
    //   943: invokevirtual m_20189_ : ()D
    //   946: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   949: aload_1
    //   950: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   953: ldc 'cnt2'
    //   955: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   958: dconst_0
    //   959: dcmpl
    //   960: ifle -> 3001
    //   963: aload_1
    //   964: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   967: ldc 'cnt2'
    //   969: ldc2_w -3.0
    //   972: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   975: aload_1
    //   976: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   979: ldc 'cnt1'
    //   981: aload_1
    //   982: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   985: ldc 'cnt1'
    //   987: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   990: dconst_1
    //   991: dadd
    //   992: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   995: aload_1
    //   996: instanceof net/minecraft/world/entity/Mob
    //   999: ifeq -> 1016
    //   1002: aload_1
    //   1003: checkcast net/minecraft/world/entity/Mob
    //   1006: astore #38
    //   1008: aload #38
    //   1010: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1013: goto -> 1017
    //   1016: aconst_null
    //   1017: instanceof net/minecraft/world/entity/LivingEntity
    //   1020: ifeq -> 1138
    //   1023: aload_1
    //   1024: instanceof net/minecraft/world/entity/Mob
    //   1027: ifeq -> 1044
    //   1030: aload_1
    //   1031: checkcast net/minecraft/world/entity/Mob
    //   1034: astore #39
    //   1036: aload #39
    //   1038: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1041: goto -> 1045
    //   1044: aconst_null
    //   1045: invokevirtual m_20185_ : ()D
    //   1048: dstore #5
    //   1050: aload_1
    //   1051: instanceof net/minecraft/world/entity/Mob
    //   1054: ifeq -> 1071
    //   1057: aload_1
    //   1058: checkcast net/minecraft/world/entity/Mob
    //   1061: astore #40
    //   1063: aload #40
    //   1065: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1068: goto -> 1072
    //   1071: aconst_null
    //   1072: invokevirtual m_20186_ : ()D
    //   1075: aload_1
    //   1076: instanceof net/minecraft/world/entity/Mob
    //   1079: ifeq -> 1096
    //   1082: aload_1
    //   1083: checkcast net/minecraft/world/entity/Mob
    //   1086: astore #39
    //   1088: aload #39
    //   1090: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1093: goto -> 1097
    //   1096: aconst_null
    //   1097: invokevirtual m_20206_ : ()F
    //   1100: f2d
    //   1101: ldc2_w 0.5
    //   1104: dmul
    //   1105: dadd
    //   1106: dstore #17
    //   1108: aload_1
    //   1109: instanceof net/minecraft/world/entity/Mob
    //   1112: ifeq -> 1129
    //   1115: aload_1
    //   1116: checkcast net/minecraft/world/entity/Mob
    //   1119: astore #39
    //   1121: aload #39
    //   1123: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1126: goto -> 1130
    //   1129: aconst_null
    //   1130: invokevirtual m_20189_ : ()D
    //   1133: dstore #19
    //   1135: goto -> 1300
    //   1138: aload_1
    //   1139: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1142: new net/minecraft/world/level/ClipContext
    //   1145: dup
    //   1146: aload_1
    //   1147: fconst_1
    //   1148: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1151: aload_1
    //   1152: fconst_1
    //   1153: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1156: aload_1
    //   1157: fconst_1
    //   1158: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1161: ldc2_w 48.0
    //   1164: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1167: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1170: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1173: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1176: aload_1
    //   1177: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1180: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1183: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1186: invokevirtual m_123341_ : ()I
    //   1189: i2d
    //   1190: dstore #5
    //   1192: aload_1
    //   1193: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1196: new net/minecraft/world/level/ClipContext
    //   1199: dup
    //   1200: aload_1
    //   1201: fconst_1
    //   1202: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1205: aload_1
    //   1206: fconst_1
    //   1207: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1210: aload_1
    //   1211: fconst_1
    //   1212: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1215: ldc2_w 48.0
    //   1218: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1221: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1224: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1227: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1230: aload_1
    //   1231: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1234: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1237: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1240: invokevirtual m_123342_ : ()I
    //   1243: i2d
    //   1244: dstore #17
    //   1246: aload_1
    //   1247: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1250: new net/minecraft/world/level/ClipContext
    //   1253: dup
    //   1254: aload_1
    //   1255: fconst_1
    //   1256: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1259: aload_1
    //   1260: fconst_1
    //   1261: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1264: aload_1
    //   1265: fconst_1
    //   1266: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1269: ldc2_w 48.0
    //   1272: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1275: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1278: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1281: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1284: aload_1
    //   1285: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1288: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1291: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1294: invokevirtual m_123343_ : ()I
    //   1297: i2d
    //   1298: dstore #19
    //   1300: dload #5
    //   1302: aload_1
    //   1303: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1306: ldc_w 'x_pos'
    //   1309: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1312: dsub
    //   1313: dstore #29
    //   1315: dload #17
    //   1317: aload_1
    //   1318: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1321: ldc_w 'y_pos'
    //   1324: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1327: dsub
    //   1328: dstore #25
    //   1330: dload #19
    //   1332: aload_1
    //   1333: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1336: ldc_w 'z_pos'
    //   1339: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1342: dsub
    //   1343: dstore #27
    //   1345: dload #29
    //   1347: ldc2_w 2.0
    //   1350: invokestatic pow : (DD)D
    //   1353: dload #25
    //   1355: ldc2_w 2.0
    //   1358: invokestatic pow : (DD)D
    //   1361: dadd
    //   1362: dload #27
    //   1364: ldc2_w 2.0
    //   1367: invokestatic pow : (DD)D
    //   1370: dadd
    //   1371: invokestatic sqrt : (D)D
    //   1374: dstore #7
    //   1376: dload #7
    //   1378: dconst_0
    //   1379: dcmpl
    //   1380: ifle -> 1404
    //   1383: dload #29
    //   1385: dload #7
    //   1387: ddiv
    //   1388: dstore #29
    //   1390: dload #25
    //   1392: dload #7
    //   1394: ddiv
    //   1395: dstore #25
    //   1397: dload #27
    //   1399: dload #7
    //   1401: ddiv
    //   1402: dstore #27
    //   1404: iconst_0
    //   1405: istore #38
    //   1407: iload #38
    //   1409: ldc2_w 5.0
    //   1412: dconst_1
    //   1413: aload_1
    //   1414: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1417: ldc 'cnt6'
    //   1419: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1422: ldc2_w 0.2
    //   1425: dmul
    //   1426: dadd
    //   1427: dmul
    //   1428: d2i
    //   1429: if_icmpge -> 1507
    //   1432: aload_1
    //   1433: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1436: ldc_w 'x_pos'
    //   1439: aload_1
    //   1440: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1443: ldc_w 'x_pos'
    //   1446: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1449: dload #29
    //   1451: dadd
    //   1452: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1455: aload_1
    //   1456: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1459: ldc_w 'y_pos'
    //   1462: aload_1
    //   1463: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1466: ldc_w 'y_pos'
    //   1469: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1472: dload #25
    //   1474: dadd
    //   1475: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1478: aload_1
    //   1479: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1482: ldc_w 'z_pos'
    //   1485: aload_1
    //   1486: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1489: ldc_w 'z_pos'
    //   1492: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1495: dload #27
    //   1497: dadd
    //   1498: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1501: iinc #38, 1
    //   1504: goto -> 1407
    //   1507: aload_0
    //   1508: aload_1
    //   1509: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1512: ldc_w 'x_pos'
    //   1515: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1518: aload_1
    //   1519: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1522: ldc_w 'y_pos'
    //   1525: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1528: aload_1
    //   1529: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1532: ldc_w 'z_pos'
    //   1535: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1538: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1541: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1546: invokevirtual m_60815_ : ()Z
    //   1549: ifne -> 1610
    //   1552: aload_0
    //   1553: aload_1
    //   1554: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1557: ldc_w 'x_pos'
    //   1560: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1563: aload_1
    //   1564: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1567: ldc_w 'y_pos'
    //   1570: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1573: aload_1
    //   1574: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1577: ldc_w 'z_pos'
    //   1580: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1583: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1586: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1591: new net/minecraft/resources/ResourceLocation
    //   1594: dup
    //   1595: ldc_w 'jujutsucraft:barrier'
    //   1598: invokespecial <init> : (Ljava/lang/String;)V
    //   1601: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1604: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1607: ifeq -> 1752
    //   1610: iconst_0
    //   1611: istore #38
    //   1613: iload #38
    //   1615: sipush #255
    //   1618: if_icmpge -> 1752
    //   1621: aload_0
    //   1622: aload_1
    //   1623: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1626: ldc_w 'x_pos'
    //   1629: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1632: aload_1
    //   1633: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1636: ldc_w 'y_pos'
    //   1639: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1642: aload_1
    //   1643: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1646: ldc_w 'z_pos'
    //   1649: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1652: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1655: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1660: invokevirtual m_60815_ : ()Z
    //   1663: ifne -> 1724
    //   1666: aload_0
    //   1667: aload_1
    //   1668: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1671: ldc_w 'x_pos'
    //   1674: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1677: aload_1
    //   1678: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1681: ldc_w 'y_pos'
    //   1684: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1687: aload_1
    //   1688: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1691: ldc_w 'z_pos'
    //   1694: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1697: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1700: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1705: new net/minecraft/resources/ResourceLocation
    //   1708: dup
    //   1709: ldc_w 'jujutsucraft:barrier'
    //   1712: invokespecial <init> : (Ljava/lang/String;)V
    //   1715: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1718: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1721: ifeq -> 1752
    //   1724: aload_1
    //   1725: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1728: ldc_w 'y_pos'
    //   1731: aload_1
    //   1732: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1735: ldc_w 'y_pos'
    //   1738: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1741: dconst_1
    //   1742: dadd
    //   1743: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1746: iinc #38, 1
    //   1749: goto -> 1613
    //   1752: iconst_0
    //   1753: istore #38
    //   1755: iload #38
    //   1757: sipush #255
    //   1760: if_icmpge -> 1937
    //   1763: aload_0
    //   1764: aload_1
    //   1765: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1768: ldc_w 'x_pos'
    //   1771: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1774: aload_1
    //   1775: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1778: ldc_w 'y_pos'
    //   1781: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1784: aload_1
    //   1785: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1788: ldc_w 'z_pos'
    //   1791: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1794: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1797: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1802: invokevirtual m_60815_ : ()Z
    //   1805: ifne -> 1866
    //   1808: aload_0
    //   1809: aload_1
    //   1810: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1813: ldc_w 'x_pos'
    //   1816: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1819: aload_1
    //   1820: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1823: ldc_w 'y_pos'
    //   1826: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1829: aload_1
    //   1830: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1833: ldc_w 'z_pos'
    //   1836: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1839: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1842: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1847: new net/minecraft/resources/ResourceLocation
    //   1850: dup
    //   1851: ldc_w 'jujutsucraft:barrier'
    //   1854: invokespecial <init> : (Ljava/lang/String;)V
    //   1857: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1860: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1863: ifeq -> 1909
    //   1866: aload_1
    //   1867: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1870: ldc_w 'y_pos'
    //   1873: aload_1
    //   1874: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1877: ldc_w 'y_pos'
    //   1880: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1883: ldc2_w 3.5
    //   1886: dconst_1
    //   1887: aload_1
    //   1888: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1891: ldc 'cnt6'
    //   1893: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1896: ldc2_w 0.2
    //   1899: dmul
    //   1900: dadd
    //   1901: dmul
    //   1902: dsub
    //   1903: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1906: goto -> 1937
    //   1909: aload_1
    //   1910: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1913: ldc_w 'y_pos'
    //   1916: aload_1
    //   1917: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1920: ldc_w 'y_pos'
    //   1923: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1926: dconst_1
    //   1927: dsub
    //   1928: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1931: iinc #38, 1
    //   1934: goto -> 1755
    //   1937: ldc2_w 0.1
    //   1940: dstore #33
    //   1942: aload_1
    //   1943: invokevirtual m_146908_ : ()F
    //   1946: f2d
    //   1947: dstore #21
    //   1949: aload_1
    //   1950: invokevirtual m_146909_ : ()F
    //   1953: f2d
    //   1954: dstore #9
    //   1956: aload_1
    //   1957: invokevirtual m_146908_ : ()F
    //   1960: ldc 90.0
    //   1962: fadd
    //   1963: f2d
    //   1964: invokestatic toRadians : (D)D
    //   1967: dstore #35
    //   1969: aload_1
    //   1970: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1973: ldc_w 'x_pos'
    //   1976: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1979: dload #35
    //   1981: invokestatic cos : (D)D
    //   1984: dload #33
    //   1986: dmul
    //   1987: dadd
    //   1988: dstore #13
    //   1990: aload_1
    //   1991: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1994: ldc_w 'y_pos'
    //   1997: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2000: dload #33
    //   2002: ldc2_w 0.17
    //   2005: dmul
    //   2006: dsub
    //   2007: dstore #31
    //   2009: aload_1
    //   2010: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2013: ldc_w 'z_pos'
    //   2016: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2019: dload #35
    //   2021: invokestatic sin : (D)D
    //   2024: dload #33
    //   2026: dmul
    //   2027: dadd
    //   2028: dstore #15
    //   2030: iconst_0
    //   2031: istore_2
    //   2032: aload_1
    //   2033: astore #38
    //   2035: aload #38
    //   2037: dload #35
    //   2039: invokestatic toDegrees : (D)D
    //   2042: ldc2_w 90.0
    //   2045: dsub
    //   2046: d2f
    //   2047: invokevirtual m_146922_ : (F)V
    //   2050: aload #38
    //   2052: ldc_w -60.0
    //   2055: invokevirtual m_146926_ : (F)V
    //   2058: aload #38
    //   2060: aload #38
    //   2062: invokevirtual m_146908_ : ()F
    //   2065: invokevirtual m_5618_ : (F)V
    //   2068: aload #38
    //   2070: aload #38
    //   2072: invokevirtual m_146908_ : ()F
    //   2075: invokevirtual m_5616_ : (F)V
    //   2078: aload #38
    //   2080: aload #38
    //   2082: invokevirtual m_146908_ : ()F
    //   2085: putfield f_19859_ : F
    //   2088: aload #38
    //   2090: aload #38
    //   2092: invokevirtual m_146909_ : ()F
    //   2095: putfield f_19860_ : F
    //   2098: aload #38
    //   2100: instanceof net/minecraft/world/entity/LivingEntity
    //   2103: ifeq -> 2133
    //   2106: aload #38
    //   2108: checkcast net/minecraft/world/entity/LivingEntity
    //   2111: astore #39
    //   2113: aload #39
    //   2115: aload #39
    //   2117: invokevirtual m_146908_ : ()F
    //   2120: putfield f_20884_ : F
    //   2123: aload #39
    //   2125: aload #39
    //   2127: invokevirtual m_146908_ : ()F
    //   2130: putfield f_20886_ : F
    //   2133: aload_1
    //   2134: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2137: ldc_w 'x_power'
    //   2140: aload_1
    //   2141: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2144: getfield f_82479_ : D
    //   2147: ldc2_w 3.0
    //   2150: dmul
    //   2151: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2154: aload_1
    //   2155: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2158: ldc_w 'y_power'
    //   2161: aload_1
    //   2162: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2165: getfield f_82480_ : D
    //   2168: ldc2_w 3.0
    //   2171: dmul
    //   2172: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2175: aload_1
    //   2176: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2179: ldc_w 'z_power'
    //   2182: aload_1
    //   2183: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2186: getfield f_82481_ : D
    //   2189: ldc2_w 3.0
    //   2192: dmul
    //   2193: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2196: aload_1
    //   2197: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2200: ldc_w 'x_power'
    //   2203: aload_1
    //   2204: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2207: ldc_w 'x_power'
    //   2210: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2213: ldc2_w 3.0
    //   2216: ddiv
    //   2217: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2220: aload_1
    //   2221: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2224: ldc_w 'y_power'
    //   2227: aload_1
    //   2228: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2231: ldc_w 'y_power'
    //   2234: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2237: ldc2_w 3.0
    //   2240: ddiv
    //   2241: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2244: aload_1
    //   2245: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2248: ldc_w 'z_power'
    //   2251: aload_1
    //   2252: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2255: ldc_w 'z_power'
    //   2258: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2261: ldc2_w 3.0
    //   2264: ddiv
    //   2265: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2268: aload_1
    //   2269: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade112Entity
    //   2272: ifeq -> 2289
    //   2275: aload_1
    //   2276: checkcast net/mcreator/jujutsucraft/entity/CursedSpiritGrade112Entity
    //   2279: astore #38
    //   2281: aload #38
    //   2283: invokevirtual getTexture : ()Ljava/lang/String;
    //   2286: goto -> 2292
    //   2289: ldc_w 'null'
    //   2292: astore #37
    //   2294: aload_0
    //   2295: instanceof net/minecraft/server/level/ServerLevel
    //   2298: ifeq -> 2880
    //   2301: aload_0
    //   2302: checkcast net/minecraft/server/level/ServerLevel
    //   2305: astore #38
    //   2307: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_CRYSTAL : Lnet/minecraftforge/registries/RegistryObject;
    //   2310: invokevirtual get : ()Ljava/lang/Object;
    //   2313: checkcast net/minecraft/world/entity/EntityType
    //   2316: aload #38
    //   2318: aconst_null
    //   2319: aconst_null
    //   2320: dload #13
    //   2322: dload #31
    //   2324: dload #15
    //   2326: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2329: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   2332: iconst_0
    //   2333: iconst_0
    //   2334: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   2337: astore #39
    //   2339: aload #39
    //   2341: ifnull -> 2880
    //   2344: aload #39
    //   2346: aload_0
    //   2347: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   2352: invokeinterface m_188501_ : ()F
    //   2357: ldc_w 360.0
    //   2360: fmul
    //   2361: invokevirtual m_146922_ : (F)V
    //   2364: aload_1
    //   2365: aload #39
    //   2367: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   2370: aload #39
    //   2372: astore #40
    //   2374: aload #40
    //   2376: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2379: invokevirtual m_5776_ : ()Z
    //   2382: ifne -> 2477
    //   2385: aload #40
    //   2387: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2390: ifnull -> 2477
    //   2393: aload #40
    //   2395: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2398: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2401: new net/minecraft/commands/CommandSourceStack
    //   2404: dup
    //   2405: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2408: aload #40
    //   2410: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2413: aload #40
    //   2415: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2418: aload #40
    //   2420: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2423: instanceof net/minecraft/server/level/ServerLevel
    //   2426: ifeq -> 2440
    //   2429: aload #40
    //   2431: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2434: checkcast net/minecraft/server/level/ServerLevel
    //   2437: goto -> 2441
    //   2440: aconst_null
    //   2441: iconst_4
    //   2442: aload #40
    //   2444: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2447: invokeinterface getString : ()Ljava/lang/String;
    //   2452: aload #40
    //   2454: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2457: aload #40
    //   2459: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2462: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2465: aload #40
    //   2467: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2470: ldc_w 'data merge entity @s {NoAI:1b}'
    //   2473: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2476: pop
    //   2477: aload #39
    //   2479: astore #40
    //   2481: aload #40
    //   2483: aload_1
    //   2484: invokevirtual m_146908_ : ()F
    //   2487: invokevirtual m_146922_ : (F)V
    //   2490: aload #40
    //   2492: aload_1
    //   2493: invokevirtual m_146909_ : ()F
    //   2496: invokevirtual m_146926_ : (F)V
    //   2499: aload #40
    //   2501: aload #40
    //   2503: invokevirtual m_146908_ : ()F
    //   2506: invokevirtual m_5618_ : (F)V
    //   2509: aload #40
    //   2511: aload #40
    //   2513: invokevirtual m_146908_ : ()F
    //   2516: invokevirtual m_5616_ : (F)V
    //   2519: aload #40
    //   2521: aload #40
    //   2523: invokevirtual m_146908_ : ()F
    //   2526: putfield f_19859_ : F
    //   2529: aload #40
    //   2531: aload #40
    //   2533: invokevirtual m_146909_ : ()F
    //   2536: putfield f_19860_ : F
    //   2539: aload #40
    //   2541: instanceof net/minecraft/world/entity/LivingEntity
    //   2544: ifeq -> 2574
    //   2547: aload #40
    //   2549: checkcast net/minecraft/world/entity/LivingEntity
    //   2552: astore #41
    //   2554: aload #41
    //   2556: aload #41
    //   2558: invokevirtual m_146908_ : ()F
    //   2561: putfield f_20884_ : F
    //   2564: aload #41
    //   2566: aload #41
    //   2568: invokevirtual m_146908_ : ()F
    //   2571: putfield f_20886_ : F
    //   2574: aload #39
    //   2576: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2579: ldc 'cnt6'
    //   2581: aload_1
    //   2582: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2585: ldc 'cnt6'
    //   2587: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2590: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2593: aload #39
    //   2595: instanceof net/minecraft/world/entity/LivingEntity
    //   2598: ifeq -> 2679
    //   2601: aload #39
    //   2603: checkcast net/minecraft/world/entity/LivingEntity
    //   2606: astore #40
    //   2608: aload #40
    //   2610: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2613: invokevirtual m_5776_ : ()Z
    //   2616: ifne -> 2679
    //   2619: aload #40
    //   2621: new net/minecraft/world/effect/MobEffectInstance
    //   2624: dup
    //   2625: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2628: ldc_w 2147483647
    //   2631: aload_1
    //   2632: instanceof net/minecraft/world/entity/LivingEntity
    //   2635: ifeq -> 2669
    //   2638: aload_1
    //   2639: checkcast net/minecraft/world/entity/LivingEntity
    //   2642: astore #41
    //   2644: aload #41
    //   2646: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2649: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2652: ifeq -> 2669
    //   2655: aload #41
    //   2657: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2660: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2663: invokevirtual m_19564_ : ()I
    //   2666: goto -> 2670
    //   2669: iconst_0
    //   2670: iconst_0
    //   2671: iconst_0
    //   2672: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2675: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2678: pop
    //   2679: aload #39
    //   2681: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2684: ldc_w 'x_power'
    //   2687: aload_1
    //   2688: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2691: ldc_w 'x_power'
    //   2694: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2697: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2700: aload #39
    //   2702: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2705: ldc_w 'y_power'
    //   2708: aload_1
    //   2709: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2712: ldc_w 'y_power'
    //   2715: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2718: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2721: aload #39
    //   2723: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2726: ldc_w 'z_power'
    //   2729: aload_1
    //   2730: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2733: ldc_w 'z_power'
    //   2736: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2739: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2742: aload #39
    //   2744: instanceof net/minecraft/world/entity/LivingEntity
    //   2747: ifeq -> 2813
    //   2750: aload #39
    //   2752: checkcast net/minecraft/world/entity/LivingEntity
    //   2755: astore #40
    //   2757: aload #40
    //   2759: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2762: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2765: invokevirtual get : ()Ljava/lang/Object;
    //   2768: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2771: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2774: ifeq -> 2813
    //   2777: aload #40
    //   2779: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2782: invokevirtual get : ()Ljava/lang/Object;
    //   2785: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2788: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2791: ldc2_w 2.5
    //   2794: dconst_1
    //   2795: aload_1
    //   2796: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2799: ldc 'cnt6'
    //   2801: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2804: ldc2_w 0.2
    //   2807: dmul
    //   2808: dadd
    //   2809: dmul
    //   2810: invokevirtual m_22100_ : (D)V
    //   2813: aload #39
    //   2815: instanceof net/mcreator/jujutsucraft/entity/EntityCrystalEntity
    //   2818: ifeq -> 2843
    //   2821: aload #39
    //   2823: checkcast net/mcreator/jujutsucraft/entity/EntityCrystalEntity
    //   2826: astore #40
    //   2828: aload #40
    //   2830: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   2833: getstatic net/mcreator/jujutsucraft/entity/EntityCrystalEntity.DATA_mode : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   2836: iconst_1
    //   2837: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   2840: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   2843: aload_1
    //   2844: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade112Entity
    //   2847: ifeq -> 2872
    //   2850: aload #39
    //   2852: instanceof net/mcreator/jujutsucraft/entity/EntityCrystalEntity
    //   2855: ifeq -> 2872
    //   2858: aload #39
    //   2860: checkcast net/mcreator/jujutsucraft/entity/EntityCrystalEntity
    //   2863: astore #40
    //   2865: aload #40
    //   2867: aload #37
    //   2869: invokevirtual setTexture : (Ljava/lang/String;)V
    //   2872: aload #38
    //   2874: aload #39
    //   2876: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2879: pop
    //   2880: aload_1
    //   2881: astore #38
    //   2883: aload #38
    //   2885: dload #21
    //   2887: d2f
    //   2888: invokevirtual m_146922_ : (F)V
    //   2891: aload #38
    //   2893: dload #9
    //   2895: d2f
    //   2896: invokevirtual m_146926_ : (F)V
    //   2899: aload #38
    //   2901: aload #38
    //   2903: invokevirtual m_146908_ : ()F
    //   2906: invokevirtual m_5618_ : (F)V
    //   2909: aload #38
    //   2911: aload #38
    //   2913: invokevirtual m_146908_ : ()F
    //   2916: invokevirtual m_5616_ : (F)V
    //   2919: aload #38
    //   2921: aload #38
    //   2923: invokevirtual m_146908_ : ()F
    //   2926: putfield f_19859_ : F
    //   2929: aload #38
    //   2931: aload #38
    //   2933: invokevirtual m_146909_ : ()F
    //   2936: putfield f_19860_ : F
    //   2939: aload #38
    //   2941: instanceof net/minecraft/world/entity/LivingEntity
    //   2944: ifeq -> 2974
    //   2947: aload #38
    //   2949: checkcast net/minecraft/world/entity/LivingEntity
    //   2952: astore #39
    //   2954: aload #39
    //   2956: aload #39
    //   2958: invokevirtual m_146908_ : ()F
    //   2961: putfield f_20884_ : F
    //   2964: aload #39
    //   2966: aload #39
    //   2968: invokevirtual m_146908_ : ()F
    //   2971: putfield f_20886_ : F
    //   2974: aload_1
    //   2975: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2978: ldc 'cnt1'
    //   2980: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2983: ldc2_w 8.0
    //   2986: dcmpl
    //   2987: ifle -> 3001
    //   2990: aload_1
    //   2991: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2994: ldc_w 'skill'
    //   2997: dconst_0
    //   2998: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3001: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #34	-> 0
    //   #35	-> 4
    //   #36	-> 5
    //   #37	-> 7
    //   #38	-> 9
    //   #39	-> 12
    //   #40	-> 15
    //   #41	-> 18
    //   #42	-> 21
    //   #43	-> 24
    //   #44	-> 27
    //   #45	-> 30
    //   #46	-> 33
    //   #47	-> 36
    //   #48	-> 39
    //   #49	-> 42
    //   #50	-> 45
    //   #51	-> 48
    //   #52	-> 51
    //   #53	-> 54
    //   #54	-> 57
    //   #55	-> 61
    //   #56	-> 81
    //   #57	-> 105
    //   #58	-> 140
    //   #59	-> 154
    //   #60	-> 167
    //   #61	-> 177
    //   #62	-> 205
    //   #63	-> 241
    //   #64	-> 269
    //   #65	-> 285
    //   #66	-> 298
    //   #68	-> 329
    //   #69	-> 351
    //   #70	-> 367
    //   #71	-> 379
    //   #72	-> 392
    //   #73	-> 421
    //   #74	-> 434
    //   #75	-> 442
    //   #77	-> 485
    //   #81	-> 525
    //   #82	-> 538
    //   #84	-> 566
    //   #86	-> 573
    //   #87	-> 601
    //   #94	-> 620
    //   #95	-> 648
    //   #96	-> 658
    //   #97	-> 670
    //   #98	-> 706
    //   #99	-> 742
    //   #100	-> 776
    //   #101	-> 812
    //   #104	-> 822
    //   #105	-> 838
    //   #108	-> 848
    //   #109	-> 860
    //   #111	-> 885
    //   #112	-> 898
    //   #113	-> 907
    //   #114	-> 921
    //   #115	-> 935
    //   #118	-> 949
    //   #119	-> 963
    //   #120	-> 975
    //   #121	-> 995
    //   #122	-> 1023
    //   #123	-> 1050
    //   #124	-> 1108
    //   #126	-> 1138
    //   #127	-> 1192
    //   #128	-> 1246
    //   #130	-> 1300
    //   #131	-> 1315
    //   #132	-> 1330
    //   #133	-> 1345
    //   #134	-> 1376
    //   #135	-> 1383
    //   #136	-> 1390
    //   #137	-> 1397
    //   #139	-> 1404
    //   #140	-> 1432
    //   #141	-> 1455
    //   #142	-> 1478
    //   #139	-> 1501
    //   #144	-> 1507
    //   #145	-> 1554
    //   #146	-> 1601
    //   #147	-> 1610
    //   #148	-> 1621
    //   #149	-> 1668
    //   #150	-> 1715
    //   #151	-> 1724
    //   #147	-> 1746
    //   #157	-> 1752
    //   #158	-> 1763
    //   #159	-> 1810
    //   #160	-> 1857
    //   #161	-> 1866
    //   #162	-> 1906
    //   #164	-> 1909
    //   #157	-> 1931
    //   #166	-> 1937
    //   #167	-> 1942
    //   #168	-> 1949
    //   #169	-> 1956
    //   #170	-> 1969
    //   #171	-> 1990
    //   #172	-> 2009
    //   #173	-> 2030
    //   #175	-> 2032
    //   #176	-> 2035
    //   #177	-> 2050
    //   #178	-> 2058
    //   #179	-> 2068
    //   #180	-> 2078
    //   #181	-> 2088
    //   #182	-> 2098
    //   #183	-> 2113
    //   #184	-> 2123
    //   #187	-> 2133
    //   #188	-> 2154
    //   #189	-> 2175
    //   #190	-> 2196
    //   #191	-> 2220
    //   #192	-> 2244
    //   #193	-> 2268
    //   #194	-> 2294
    //   #195	-> 2307
    //   #196	-> 2339
    //   #197	-> 2344
    //   #198	-> 2364
    //   #200	-> 2370
    //   #201	-> 2374
    //   #202	-> 2393
    //   #203	-> 2444
    //   #202	-> 2473
    //   #207	-> 2477
    //   #208	-> 2481
    //   #209	-> 2490
    //   #210	-> 2499
    //   #211	-> 2509
    //   #212	-> 2519
    //   #213	-> 2529
    //   #214	-> 2539
    //   #215	-> 2554
    //   #216	-> 2564
    //   #219	-> 2574
    //   #220	-> 2593
    //   #221	-> 2619
    //   #222	-> 2631
    //   #221	-> 2675
    //   #223	-> 2679
    //   #224	-> 2700
    //   #225	-> 2721
    //   #226	-> 2742
    //   #227	-> 2777
    //   #228	-> 2813
    //   #229	-> 2828
    //   #230	-> 2843
    //   #231	-> 2850
    //   #232	-> 2865
    //   #234	-> 2872
    //   #238	-> 2880
    //   #239	-> 2883
    //   #240	-> 2891
    //   #241	-> 2899
    //   #242	-> 2909
    //   #243	-> 2919
    //   #244	-> 2929
    //   #245	-> 2939
    //   #246	-> 2954
    //   #247	-> 2964
    //   #250	-> 2974
    //   #251	-> 2990
    //   #254	-> 3001
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   94	46	38	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   298	28	38	_level	Lnet/minecraft/server/level/ServerLevel;
    //   392	29	38	_level	Lnet/minecraft/server/level/ServerLevel;
    //   434	88	38	_level	Lnet/minecraft/world/level/Level;
    //   538	28	38	_level	Lnet/minecraft/server/level/ServerLevel;
    //   601	19	38	_setval	D
    //   633	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   683	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   719	8	40	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   755	8	41	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   789	8	42	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   898	9	38	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1008	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1036	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1063	8	40	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1088	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1121	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1407	100	38	index0	I
    //   1613	139	38	index1	I
    //   1755	182	38	index2	I
    //   2113	20	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2035	98	38	_ent	Lnet/minecraft/world/entity/Entity;
    //   2281	8	38	animatable	Lnet/mcreator/jujutsucraft/entity/CursedSpiritGrade112Entity;
    //   2374	103	40	_ent	Lnet/minecraft/world/entity/Entity;
    //   2554	20	41	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2481	93	40	_ent	Lnet/minecraft/world/entity/Entity;
    //   2644	25	41	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2608	71	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2757	56	40	_livingEntity153	Lnet/minecraft/world/entity/LivingEntity;
    //   2828	15	40	_datEntSetI	Lnet/mcreator/jujutsucraft/entity/EntityCrystalEntity;
    //   2865	7	40	animatable	Lnet/mcreator/jujutsucraft/entity/EntityCrystalEntity;
    //   2339	541	39	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   2307	573	38	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2954	20	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2883	91	38	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	3002	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3002	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2995	2	logic_a	Z
    //   9	2993	3	cnt6	D
    //   12	2990	5	x_target	D
    //   15	2987	7	distance	D
    //   18	2984	9	picth	D
    //   21	2981	11	HP	D
    //   24	2978	13	x_pos	D
    //   27	2975	15	z_pos	D
    //   30	2972	17	y_target	D
    //   33	2969	19	z_target	D
    //   36	2966	21	yaw	D
    //   39	2963	23	speed	D
    //   42	2960	25	y_power	D
    //   45	2957	27	z_power	D
    //   48	2954	29	x_power	D
    //   51	2951	31	y_pos	D
    //   54	2948	33	range	D
    //   57	2945	35	num1	D
    //   61	2941	37	stt1	Ljava/lang/String;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CrystalExplosionProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */