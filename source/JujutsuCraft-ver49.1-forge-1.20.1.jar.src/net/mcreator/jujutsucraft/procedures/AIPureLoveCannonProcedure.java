package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIPureLoveCannonProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: aconst_null
    //   7: astore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: iconst_0
    //   13: istore #10
    //   15: iconst_0
    //   16: istore #11
    //   18: dconst_0
    //   19: dstore #12
    //   21: dconst_0
    //   22: dstore #14
    //   24: dconst_0
    //   25: dstore #16
    //   27: dconst_0
    //   28: dstore #18
    //   30: dconst_0
    //   31: dstore #20
    //   33: dconst_0
    //   34: dstore #22
    //   36: dconst_0
    //   37: dstore #24
    //   39: dconst_0
    //   40: dstore #26
    //   42: dconst_0
    //   43: dstore #28
    //   45: dconst_0
    //   46: dstore #30
    //   48: dconst_0
    //   49: dstore #32
    //   51: dconst_0
    //   52: dstore #34
    //   54: dconst_0
    //   55: dstore #36
    //   57: dconst_0
    //   58: dstore #38
    //   60: dconst_0
    //   61: dstore #40
    //   63: aload_0
    //   64: instanceof net/minecraft/server/level/ServerLevel
    //   67: ifeq -> 102
    //   70: aload_0
    //   71: checkcast net/minecraft/server/level/ServerLevel
    //   74: astore #42
    //   76: aload #42
    //   78: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_FIRE_SPARK : Lnet/minecraftforge/registries/RegistryObject;
    //   81: invokevirtual get : ()Ljava/lang/Object;
    //   84: checkcast net/minecraft/core/particles/SimpleParticleType
    //   87: dload_1
    //   88: dload_3
    //   89: dload #5
    //   91: iconst_1
    //   92: dconst_1
    //   93: dconst_1
    //   94: dconst_1
    //   95: ldc2_w 2.0
    //   98: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   101: pop
    //   102: aload_0
    //   103: instanceof net/minecraft/server/level/ServerLevel
    //   106: ifeq -> 140
    //   109: aload_0
    //   110: checkcast net/minecraft/server/level/ServerLevel
    //   113: astore #42
    //   115: aload #42
    //   117: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_THUNDER_PURPLE : Lnet/minecraftforge/registries/RegistryObject;
    //   120: invokevirtual get : ()Ljava/lang/Object;
    //   123: checkcast net/minecraft/core/particles/SimpleParticleType
    //   126: dload_1
    //   127: dload_3
    //   128: dload #5
    //   130: bipush #6
    //   132: dconst_1
    //   133: dconst_1
    //   134: dconst_1
    //   135: dconst_1
    //   136: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   139: pop
    //   140: aload #7
    //   142: instanceof net/mcreator/jujutsucraft/entity/PureLoveCannonEntity
    //   145: ifeq -> 175
    //   148: aload #7
    //   150: checkcast net/mcreator/jujutsucraft/entity/PureLoveCannonEntity
    //   153: astore #42
    //   155: aload #42
    //   157: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   160: getstatic net/mcreator/jujutsucraft/entity/PureLoveCannonEntity.DATA_move : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   163: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   166: checkcast java/lang/Boolean
    //   169: invokevirtual booleanValue : ()Z
    //   172: ifne -> 1190
    //   175: iconst_0
    //   176: istore #9
    //   178: aload #7
    //   180: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   183: ldc 'Stop'
    //   185: iconst_0
    //   186: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   189: aload #7
    //   191: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   194: ldc 'NameRanged_ranged'
    //   196: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   199: dconst_0
    //   200: dcmpl
    //   201: ifeq -> 545
    //   204: aload_0
    //   205: aload #7
    //   207: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   210: ifeq -> 545
    //   213: aload_0
    //   214: aload #7
    //   216: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   219: ldc 'OWNER_UUID'
    //   221: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   224: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   227: astore #8
    //   229: aload #7
    //   231: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   234: ldc 'NameRanged_ranged'
    //   236: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   239: aload #8
    //   241: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   244: ldc 'NameRanged'
    //   246: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   249: dcmpl
    //   250: ifne -> 545
    //   253: aload #8
    //   255: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   258: ldc 'skill'
    //   260: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   263: dconst_0
    //   264: dcmpl
    //   265: ifeq -> 545
    //   268: aload #8
    //   270: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   273: ldc 'cnt1'
    //   275: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   278: ldc2_w 80.0
    //   281: dcmpg
    //   282: ifge -> 545
    //   285: iconst_1
    //   286: istore #9
    //   288: aload #7
    //   290: astore #43
    //   292: aload #43
    //   294: aload #8
    //   296: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   299: ldc 'x_pos'
    //   301: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   304: aload #8
    //   306: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   309: ldc 'y_pos'
    //   311: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   314: aload #8
    //   316: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   319: ldc 'z_pos'
    //   321: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   324: invokevirtual m_6021_ : (DDD)V
    //   327: aload #43
    //   329: instanceof net/minecraft/server/level/ServerPlayer
    //   332: ifeq -> 390
    //   335: aload #43
    //   337: checkcast net/minecraft/server/level/ServerPlayer
    //   340: astore #44
    //   342: aload #44
    //   344: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   347: aload #8
    //   349: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   352: ldc 'x_pos'
    //   354: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   357: aload #8
    //   359: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   362: ldc 'y_pos'
    //   364: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   367: aload #8
    //   369: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   372: ldc 'z_pos'
    //   374: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   377: aload #43
    //   379: invokevirtual m_146908_ : ()F
    //   382: aload #43
    //   384: invokevirtual m_146909_ : ()F
    //   387: invokevirtual m_9774_ : (DDDFF)V
    //   390: aload #7
    //   392: astore #43
    //   394: aload #43
    //   396: aload #8
    //   398: invokevirtual m_146908_ : ()F
    //   401: invokevirtual m_146922_ : (F)V
    //   404: aload #43
    //   406: fconst_0
    //   407: invokevirtual m_146926_ : (F)V
    //   410: aload #43
    //   412: aload #43
    //   414: invokevirtual m_146908_ : ()F
    //   417: invokevirtual m_5618_ : (F)V
    //   420: aload #43
    //   422: aload #43
    //   424: invokevirtual m_146908_ : ()F
    //   427: invokevirtual m_5616_ : (F)V
    //   430: aload #43
    //   432: aload #43
    //   434: invokevirtual m_146908_ : ()F
    //   437: putfield f_19859_ : F
    //   440: aload #43
    //   442: aload #43
    //   444: invokevirtual m_146909_ : ()F
    //   447: putfield f_19860_ : F
    //   450: aload #43
    //   452: instanceof net/minecraft/world/entity/LivingEntity
    //   455: ifeq -> 485
    //   458: aload #43
    //   460: checkcast net/minecraft/world/entity/LivingEntity
    //   463: astore #44
    //   465: aload #44
    //   467: aload #44
    //   469: invokevirtual m_146908_ : ()F
    //   472: putfield f_20884_ : F
    //   475: aload #44
    //   477: aload #44
    //   479: invokevirtual m_146908_ : ()F
    //   482: putfield f_20886_ : F
    //   485: aload #7
    //   487: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   490: ldc 'x_power'
    //   492: aload #8
    //   494: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   497: ldc 'x_power'
    //   499: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   502: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   505: aload #7
    //   507: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   510: ldc 'y_power'
    //   512: aload #8
    //   514: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   517: ldc 'y_power'
    //   519: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   522: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   525: aload #7
    //   527: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   530: ldc 'z_power'
    //   532: aload #8
    //   534: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   537: ldc 'z_power'
    //   539: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   542: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   545: invokestatic random : ()D
    //   548: ldc2_w 0.05
    //   551: dcmpg
    //   552: ifge -> 666
    //   555: aload_0
    //   556: instanceof net/minecraft/world/level/Level
    //   559: ifeq -> 666
    //   562: aload_0
    //   563: checkcast net/minecraft/world/level/Level
    //   566: astore #43
    //   568: aload #43
    //   570: invokevirtual m_5776_ : ()Z
    //   573: ifne -> 624
    //   576: aload #43
    //   578: aconst_null
    //   579: dload_1
    //   580: dload_3
    //   581: dload #5
    //   583: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   586: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   589: new net/minecraft/resources/ResourceLocation
    //   592: dup
    //   593: ldc 'jujutsucraft:electric_shock'
    //   595: invokespecial <init> : (Ljava/lang/String;)V
    //   598: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   603: checkcast net/minecraft/sounds/SoundEvent
    //   606: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   609: fconst_2
    //   610: ldc2_w 0.5
    //   613: invokestatic random : ()D
    //   616: dadd
    //   617: d2f
    //   618: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   621: goto -> 666
    //   624: aload #43
    //   626: dload_1
    //   627: dload_3
    //   628: dload #5
    //   630: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   633: new net/minecraft/resources/ResourceLocation
    //   636: dup
    //   637: ldc 'jujutsucraft:electric_shock'
    //   639: invokespecial <init> : (Ljava/lang/String;)V
    //   642: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   647: checkcast net/minecraft/sounds/SoundEvent
    //   650: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   653: fconst_2
    //   654: ldc2_w 0.5
    //   657: invokestatic random : ()D
    //   660: dadd
    //   661: d2f
    //   662: iconst_0
    //   663: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   666: invokestatic random : ()D
    //   669: ldc2_w 0.5
    //   672: dcmpg
    //   673: ifge -> 775
    //   676: aload_0
    //   677: instanceof net/minecraft/world/level/Level
    //   680: ifeq -> 775
    //   683: aload_0
    //   684: checkcast net/minecraft/world/level/Level
    //   687: astore #43
    //   689: aload #43
    //   691: invokevirtual m_5776_ : ()Z
    //   694: ifne -> 739
    //   697: aload #43
    //   699: aconst_null
    //   700: dload_1
    //   701: dload_3
    //   702: dload #5
    //   704: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   707: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   710: new net/minecraft/resources/ResourceLocation
    //   713: dup
    //   714: ldc 'block.end_gateway.spawn'
    //   716: invokespecial <init> : (Ljava/lang/String;)V
    //   719: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   724: checkcast net/minecraft/sounds/SoundEvent
    //   727: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   730: fconst_1
    //   731: ldc 0.5
    //   733: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   736: goto -> 775
    //   739: aload #43
    //   741: dload_1
    //   742: dload_3
    //   743: dload #5
    //   745: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   748: new net/minecraft/resources/ResourceLocation
    //   751: dup
    //   752: ldc 'block.end_gateway.spawn'
    //   754: invokespecial <init> : (Ljava/lang/String;)V
    //   757: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   762: checkcast net/minecraft/sounds/SoundEvent
    //   765: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   768: fconst_1
    //   769: ldc 0.5
    //   771: iconst_0
    //   772: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   775: aload #7
    //   777: new net/minecraft/world/phys/Vec3
    //   780: dup
    //   781: dconst_0
    //   782: dconst_0
    //   783: dconst_0
    //   784: invokespecial <init> : (DDD)V
    //   787: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   790: aload #7
    //   792: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   795: ldc 'Stop'
    //   797: iconst_0
    //   798: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   801: aload #7
    //   803: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   806: ldc 'cnt1'
    //   808: dconst_0
    //   809: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   812: aload #7
    //   814: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   817: ldc 'cnt2'
    //   819: dconst_0
    //   820: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   823: ldc2_w -200.0
    //   826: invokestatic random : ()D
    //   829: dsub
    //   830: dstore #32
    //   832: iload #9
    //   834: ifeq -> 845
    //   837: aload #7
    //   839: invokevirtual m_6084_ : ()Z
    //   842: ifne -> 917
    //   845: aload_0
    //   846: instanceof net/minecraft/server/level/ServerLevel
    //   849: ifeq -> 917
    //   852: aload_0
    //   853: checkcast net/minecraft/server/level/ServerLevel
    //   856: astore #43
    //   858: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.CROW : Lnet/minecraftforge/registries/RegistryObject;
    //   861: invokevirtual get : ()Ljava/lang/Object;
    //   864: checkcast net/minecraft/world/entity/EntityType
    //   867: aload #43
    //   869: aload #7
    //   871: invokevirtual m_20185_ : ()D
    //   874: dload #32
    //   876: aload #7
    //   878: invokevirtual m_20189_ : ()D
    //   881: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   884: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   887: invokevirtual m_262496_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;)Lnet/minecraft/world/entity/Entity;
    //   890: astore #44
    //   892: aload #44
    //   894: ifnull -> 917
    //   897: aload #44
    //   899: aload_0
    //   900: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   905: invokeinterface m_188501_ : ()F
    //   910: ldc_w 360.0
    //   913: fmul
    //   914: invokevirtual m_146922_ : (F)V
    //   917: iconst_0
    //   918: istore #11
    //   920: new net/minecraft/world/phys/Vec3
    //   923: dup
    //   924: aload #7
    //   926: invokevirtual m_20185_ : ()D
    //   929: dload #32
    //   931: aload #7
    //   933: invokevirtual m_20189_ : ()D
    //   936: invokespecial <init> : (DDD)V
    //   939: astore #43
    //   941: aload_0
    //   942: ldc net/minecraft/world/entity/Entity
    //   944: new net/minecraft/world/phys/AABB
    //   947: dup
    //   948: aload #43
    //   950: aload #43
    //   952: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   955: ldc2_w 0.5
    //   958: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   961: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   966: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   971: astore #44
    //   973: aload #44
    //   975: invokeinterface iterator : ()Ljava/util/Iterator;
    //   980: astore #45
    //   982: aload #45
    //   984: invokeinterface hasNext : ()Z
    //   989: ifeq -> 1152
    //   992: aload #45
    //   994: invokeinterface next : ()Ljava/lang/Object;
    //   999: checkcast net/minecraft/world/entity/Entity
    //   1002: astore #46
    //   1004: aload #46
    //   1006: instanceof net/mcreator/jujutsucraft/entity/CrowEntity
    //   1009: ifeq -> 1149
    //   1012: aload #46
    //   1014: invokevirtual m_6084_ : ()Z
    //   1017: ifeq -> 1149
    //   1020: aload #46
    //   1022: astore #47
    //   1024: aload #47
    //   1026: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1029: invokevirtual m_5776_ : ()Z
    //   1032: ifne -> 1127
    //   1035: aload #47
    //   1037: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1040: ifnull -> 1127
    //   1043: aload #47
    //   1045: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1048: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1051: new net/minecraft/commands/CommandSourceStack
    //   1054: dup
    //   1055: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1058: aload #47
    //   1060: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1063: aload #47
    //   1065: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1068: aload #47
    //   1070: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1073: instanceof net/minecraft/server/level/ServerLevel
    //   1076: ifeq -> 1090
    //   1079: aload #47
    //   1081: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1084: checkcast net/minecraft/server/level/ServerLevel
    //   1087: goto -> 1091
    //   1090: aconst_null
    //   1091: iconst_4
    //   1092: aload #47
    //   1094: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1097: invokeinterface getString : ()Ljava/lang/String;
    //   1102: aload #47
    //   1104: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1107: aload #47
    //   1109: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1112: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1115: aload #47
    //   1117: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1120: ldc_w 'kill @s'
    //   1123: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1126: pop
    //   1127: aload #46
    //   1129: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1132: invokevirtual m_5776_ : ()Z
    //   1135: ifne -> 1143
    //   1138: aload #46
    //   1140: invokevirtual m_146870_ : ()V
    //   1143: iconst_1
    //   1144: istore #11
    //   1146: goto -> 1152
    //   1149: goto -> 982
    //   1152: iload #11
    //   1154: ifeq -> 2872
    //   1157: aload #7
    //   1159: instanceof net/mcreator/jujutsucraft/entity/PureLoveCannonEntity
    //   1162: ifeq -> 1187
    //   1165: aload #7
    //   1167: checkcast net/mcreator/jujutsucraft/entity/PureLoveCannonEntity
    //   1170: astore #43
    //   1172: aload #43
    //   1174: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1177: getstatic net/mcreator/jujutsucraft/entity/PureLoveCannonEntity.DATA_move : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1180: iconst_1
    //   1181: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   1184: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   1187: goto -> 2872
    //   1190: aload #7
    //   1192: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1195: ldc 'cnt1'
    //   1197: aload #7
    //   1199: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1202: ldc 'cnt1'
    //   1204: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1207: dconst_1
    //   1208: dadd
    //   1209: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1212: aload #7
    //   1214: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1217: ldc 'cnt2'
    //   1219: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1222: dconst_0
    //   1223: dcmpl
    //   1224: ifne -> 2011
    //   1227: aload #7
    //   1229: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1232: ldc 'cnt1'
    //   1234: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1237: ldc2_w 12.0
    //   1240: dcmpl
    //   1241: ifle -> 1601
    //   1244: aload #7
    //   1246: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1249: ldc 'cnt1'
    //   1251: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1254: ldc2_w 13.0
    //   1257: dcmpl
    //   1258: ifne -> 1533
    //   1261: aload_0
    //   1262: instanceof net/minecraft/world/level/Level
    //   1265: ifeq -> 1362
    //   1268: aload_0
    //   1269: checkcast net/minecraft/world/level/Level
    //   1272: astore #43
    //   1274: aload #43
    //   1276: invokevirtual m_5776_ : ()Z
    //   1279: ifne -> 1325
    //   1282: aload #43
    //   1284: aconst_null
    //   1285: dload_1
    //   1286: dload_3
    //   1287: dload #5
    //   1289: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1292: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1295: new net/minecraft/resources/ResourceLocation
    //   1298: dup
    //   1299: ldc 'block.end_gateway.spawn'
    //   1301: invokespecial <init> : (Ljava/lang/String;)V
    //   1304: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1309: checkcast net/minecraft/sounds/SoundEvent
    //   1312: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1315: fconst_2
    //   1316: ldc_w 0.75
    //   1319: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1322: goto -> 1362
    //   1325: aload #43
    //   1327: dload_1
    //   1328: dload_3
    //   1329: dload #5
    //   1331: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1334: new net/minecraft/resources/ResourceLocation
    //   1337: dup
    //   1338: ldc 'block.end_gateway.spawn'
    //   1340: invokespecial <init> : (Ljava/lang/String;)V
    //   1343: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1348: checkcast net/minecraft/sounds/SoundEvent
    //   1351: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1354: fconst_2
    //   1355: ldc_w 0.75
    //   1358: iconst_0
    //   1359: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1362: aload_0
    //   1363: instanceof net/minecraft/world/level/Level
    //   1366: ifeq -> 1459
    //   1369: aload_0
    //   1370: checkcast net/minecraft/world/level/Level
    //   1373: astore #43
    //   1375: aload #43
    //   1377: invokevirtual m_5776_ : ()Z
    //   1380: ifne -> 1424
    //   1383: aload #43
    //   1385: aconst_null
    //   1386: dload_1
    //   1387: dload_3
    //   1388: dload #5
    //   1390: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1393: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1396: new net/minecraft/resources/ResourceLocation
    //   1399: dup
    //   1400: ldc 'block.end_gateway.spawn'
    //   1402: invokespecial <init> : (Ljava/lang/String;)V
    //   1405: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1410: checkcast net/minecraft/sounds/SoundEvent
    //   1413: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1416: fconst_2
    //   1417: fconst_1
    //   1418: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1421: goto -> 1459
    //   1424: aload #43
    //   1426: dload_1
    //   1427: dload_3
    //   1428: dload #5
    //   1430: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1433: new net/minecraft/resources/ResourceLocation
    //   1436: dup
    //   1437: ldc 'block.end_gateway.spawn'
    //   1439: invokespecial <init> : (Ljava/lang/String;)V
    //   1442: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1447: checkcast net/minecraft/sounds/SoundEvent
    //   1450: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1453: fconst_2
    //   1454: fconst_1
    //   1455: iconst_0
    //   1456: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1459: aload_0
    //   1460: instanceof net/minecraft/server/level/ServerLevel
    //   1463: ifeq -> 1499
    //   1466: aload_0
    //   1467: checkcast net/minecraft/server/level/ServerLevel
    //   1470: astore #43
    //   1472: aload #43
    //   1474: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1477: dload_1
    //   1478: dload_3
    //   1479: dload #5
    //   1481: bipush #20
    //   1483: ldc2_w 0.3
    //   1486: ldc2_w 0.3
    //   1489: ldc2_w 0.3
    //   1492: ldc2_w 2.0
    //   1495: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1498: pop
    //   1499: aload_0
    //   1500: instanceof net/minecraft/server/level/ServerLevel
    //   1503: ifeq -> 1533
    //   1506: aload_0
    //   1507: checkcast net/minecraft/server/level/ServerLevel
    //   1510: astore #43
    //   1512: aload #43
    //   1514: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1517: dload_1
    //   1518: dload_3
    //   1519: dload #5
    //   1521: bipush #40
    //   1523: dconst_1
    //   1524: dconst_1
    //   1525: dconst_1
    //   1526: ldc2_w 0.5
    //   1529: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1532: pop
    //   1533: aload_0
    //   1534: instanceof net/minecraft/server/level/ServerLevel
    //   1537: ifeq -> 1567
    //   1540: aload_0
    //   1541: checkcast net/minecraft/server/level/ServerLevel
    //   1544: astore #43
    //   1546: aload #43
    //   1548: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1551: dload_1
    //   1552: dload_3
    //   1553: dload #5
    //   1555: bipush #10
    //   1557: dconst_1
    //   1558: dconst_1
    //   1559: dconst_1
    //   1560: ldc2_w 0.5
    //   1563: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1566: pop
    //   1567: aload_0
    //   1568: instanceof net/minecraft/server/level/ServerLevel
    //   1571: ifeq -> 1601
    //   1574: aload_0
    //   1575: checkcast net/minecraft/server/level/ServerLevel
    //   1578: astore #43
    //   1580: aload #43
    //   1582: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1585: dload_1
    //   1586: dload_3
    //   1587: dload #5
    //   1589: bipush #20
    //   1591: dconst_1
    //   1592: dconst_1
    //   1593: dconst_1
    //   1594: ldc2_w 0.5
    //   1597: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1600: pop
    //   1601: aload #7
    //   1603: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1606: invokevirtual m_7096_ : ()D
    //   1609: ldc2_w 2.0
    //   1612: invokestatic pow : (DD)D
    //   1615: aload #7
    //   1617: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1620: invokevirtual m_7098_ : ()D
    //   1623: ldc2_w 2.0
    //   1626: invokestatic pow : (DD)D
    //   1629: dadd
    //   1630: aload #7
    //   1632: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1635: invokevirtual m_7094_ : ()D
    //   1638: ldc2_w 2.0
    //   1641: invokestatic pow : (DD)D
    //   1644: dadd
    //   1645: invokestatic sqrt : (D)D
    //   1648: ldc2_w 0.5
    //   1651: dcmpg
    //   1652: ifge -> 1672
    //   1655: aload #7
    //   1657: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1660: ldc 'cnt1'
    //   1662: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1665: ldc2_w 12.0
    //   1668: dcmpl
    //   1669: ifgt -> 1697
    //   1672: aload #7
    //   1674: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1677: ldc 'cnt1'
    //   1679: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1682: ldc2_w 50.0
    //   1685: dcmpl
    //   1686: ifgt -> 1697
    //   1689: aload #7
    //   1691: invokevirtual m_6084_ : ()Z
    //   1694: ifne -> 1708
    //   1697: aload #7
    //   1699: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1702: ldc 'cnt2'
    //   1704: dconst_1
    //   1705: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1708: aload #7
    //   1710: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1713: ldc 'cnt2'
    //   1715: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1718: dconst_0
    //   1719: dcmpl
    //   1720: ifle -> 1794
    //   1723: aload #7
    //   1725: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1728: ldc 'x_pos'
    //   1730: aload #7
    //   1732: invokevirtual m_20185_ : ()D
    //   1735: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1738: aload #7
    //   1740: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1743: ldc 'y_pos'
    //   1745: aload #7
    //   1747: invokevirtual m_20186_ : ()D
    //   1750: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1753: aload #7
    //   1755: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1758: ldc 'z_pos'
    //   1760: aload #7
    //   1762: invokevirtual m_20189_ : ()D
    //   1765: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1768: aload #7
    //   1770: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1773: ldc_w 'flag_start'
    //   1776: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1779: ifne -> 1794
    //   1782: aload #7
    //   1784: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1787: ldc_w 'flag_start'
    //   1790: iconst_1
    //   1791: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1794: aload #7
    //   1796: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1799: ldc 'cnt1'
    //   1801: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1804: ldc2_w 10.0
    //   1807: dcmpl
    //   1808: ifle -> 1916
    //   1811: aload #7
    //   1813: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1816: ldc 'Stop'
    //   1818: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1821: ifne -> 1887
    //   1824: aload #7
    //   1826: new net/minecraft/world/phys/Vec3
    //   1829: dup
    //   1830: aload #7
    //   1832: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1835: ldc 'x_power'
    //   1837: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1840: ldc2_w 0.5
    //   1843: dmul
    //   1844: aload #7
    //   1846: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1849: ldc 'y_power'
    //   1851: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1854: ldc2_w 0.5
    //   1857: dmul
    //   1858: aload #7
    //   1860: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1863: ldc 'z_power'
    //   1865: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1868: ldc2_w 0.5
    //   1871: dmul
    //   1872: invokespecial <init> : (DDD)V
    //   1875: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1878: aload_0
    //   1879: aload #7
    //   1881: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1884: goto -> 1931
    //   1887: aload #7
    //   1889: new net/minecraft/world/phys/Vec3
    //   1892: dup
    //   1893: dconst_0
    //   1894: dconst_0
    //   1895: dconst_0
    //   1896: invokespecial <init> : (DDD)V
    //   1899: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1902: aload #7
    //   1904: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1907: ldc 'Stop'
    //   1909: iconst_1
    //   1910: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1913: goto -> 1931
    //   1916: aload #7
    //   1918: new net/minecraft/world/phys/Vec3
    //   1921: dup
    //   1922: dconst_0
    //   1923: dconst_0
    //   1924: dconst_0
    //   1925: invokespecial <init> : (DDD)V
    //   1928: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1931: aload #7
    //   1933: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1936: ldc_w 'Damage'
    //   1939: ldc2_w 52.0
    //   1942: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1945: aload #7
    //   1947: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1950: ldc_w 'Range'
    //   1953: ldc2_w 12.0
    //   1956: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1959: aload #7
    //   1961: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1964: ldc_w 'knockback'
    //   1967: ldc2_w 2.0
    //   1970: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1973: aload #7
    //   1975: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1978: ldc_w 'effectConfirm'
    //   1981: ldc2_w 2.0
    //   1984: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1987: aload_0
    //   1988: aload #7
    //   1990: invokevirtual m_20185_ : ()D
    //   1993: aload #7
    //   1995: invokevirtual m_20186_ : ()D
    //   1998: aload #7
    //   2000: invokevirtual m_20189_ : ()D
    //   2003: aload #7
    //   2005: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2008: goto -> 2839
    //   2011: aload #7
    //   2013: new net/minecraft/world/phys/Vec3
    //   2016: dup
    //   2017: dconst_0
    //   2018: dconst_0
    //   2019: dconst_0
    //   2020: invokespecial <init> : (DDD)V
    //   2023: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2026: aload #7
    //   2028: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2031: ldc 'cnt2'
    //   2033: aload #7
    //   2035: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2038: ldc 'cnt2'
    //   2040: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2043: dconst_1
    //   2044: dadd
    //   2045: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2048: aload #7
    //   2050: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2053: ldc 'x_pos'
    //   2055: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2058: dstore #12
    //   2060: aload #7
    //   2062: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2065: ldc 'y_pos'
    //   2067: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2070: aload #7
    //   2072: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2075: ldc 'cnt2'
    //   2077: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2080: ldc2_w 2.0
    //   2083: dsub
    //   2084: ldc2_w 2.0
    //   2087: dmul
    //   2088: dadd
    //   2089: dstore #14
    //   2091: aload #7
    //   2093: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2096: ldc 'z_pos'
    //   2098: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2101: dstore #16
    //   2103: aload_0
    //   2104: instanceof net/minecraft/server/level/ServerLevel
    //   2107: ifeq -> 2178
    //   2110: aload_0
    //   2111: checkcast net/minecraft/server/level/ServerLevel
    //   2114: astore #43
    //   2116: aload #43
    //   2118: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2121: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2124: new net/minecraft/commands/CommandSourceStack
    //   2127: dup
    //   2128: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2131: new net/minecraft/world/phys/Vec3
    //   2134: dup
    //   2135: dload #12
    //   2137: dload #14
    //   2139: dload #16
    //   2141: invokespecial <init> : (DDD)V
    //   2144: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   2147: aload #43
    //   2149: iconst_4
    //   2150: ldc_w ''
    //   2153: ldc_w ''
    //   2156: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2159: aload #43
    //   2161: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2164: aconst_null
    //   2165: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2168: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   2171: ldc_w 'particle jujutsucraft:particle_thunder_purprle ~ ~ ~ 8 8 8 2 150 force'
    //   2174: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2177: pop
    //   2178: aload_0
    //   2179: instanceof net/minecraft/server/level/ServerLevel
    //   2182: ifeq -> 2253
    //   2185: aload_0
    //   2186: checkcast net/minecraft/server/level/ServerLevel
    //   2189: astore #43
    //   2191: aload #43
    //   2193: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2196: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2199: new net/minecraft/commands/CommandSourceStack
    //   2202: dup
    //   2203: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2206: new net/minecraft/world/phys/Vec3
    //   2209: dup
    //   2210: dload #12
    //   2212: dload #14
    //   2214: dload #16
    //   2216: invokespecial <init> : (DDD)V
    //   2219: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   2222: aload #43
    //   2224: iconst_4
    //   2225: ldc_w ''
    //   2228: ldc_w ''
    //   2231: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2234: aload #43
    //   2236: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2239: aconst_null
    //   2240: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2243: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   2246: ldc_w 'particle minecraft:explosion ~ ~ ~ 8 8 8 1 150 force'
    //   2249: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2252: pop
    //   2253: aload #7
    //   2255: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2258: ldc 'cnt2'
    //   2260: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2263: ldc2_w 15.0
    //   2266: dcmpg
    //   2267: ifge -> 2556
    //   2270: aload #7
    //   2272: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2275: ldc_w 'Damage'
    //   2278: ldc2_w 52.0
    //   2281: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2284: aload #7
    //   2286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2289: ldc_w 'Range'
    //   2292: ldc2_w 24.0
    //   2295: aload #7
    //   2297: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   2300: dmul
    //   2301: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2304: aload #7
    //   2306: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2309: ldc_w 'knockback'
    //   2312: ldc2_w 2.0
    //   2315: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2318: aload #7
    //   2320: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2323: ldc_w 'effectConfirm'
    //   2326: ldc2_w 2.0
    //   2329: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2332: aload_0
    //   2333: dload #12
    //   2335: dload #14
    //   2337: dload #16
    //   2339: aload #7
    //   2341: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2344: aload_0
    //   2345: instanceof net/minecraft/world/level/Level
    //   2348: ifeq -> 2449
    //   2351: aload_0
    //   2352: checkcast net/minecraft/world/level/Level
    //   2355: astore #43
    //   2357: aload #43
    //   2359: invokevirtual m_5776_ : ()Z
    //   2362: ifne -> 2410
    //   2365: aload #43
    //   2367: aconst_null
    //   2368: dload #12
    //   2370: dload #14
    //   2372: dload #16
    //   2374: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2377: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2380: new net/minecraft/resources/ResourceLocation
    //   2383: dup
    //   2384: ldc 'block.end_gateway.spawn'
    //   2386: invokespecial <init> : (Ljava/lang/String;)V
    //   2389: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2394: checkcast net/minecraft/sounds/SoundEvent
    //   2397: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2400: ldc_w 5.0
    //   2403: fconst_1
    //   2404: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2407: goto -> 2449
    //   2410: aload #43
    //   2412: dload #12
    //   2414: dload #14
    //   2416: dload #16
    //   2418: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2421: new net/minecraft/resources/ResourceLocation
    //   2424: dup
    //   2425: ldc 'block.end_gateway.spawn'
    //   2427: invokespecial <init> : (Ljava/lang/String;)V
    //   2430: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2435: checkcast net/minecraft/sounds/SoundEvent
    //   2438: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2441: ldc_w 5.0
    //   2444: fconst_1
    //   2445: iconst_0
    //   2446: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2449: aload_0
    //   2450: instanceof net/minecraft/world/level/Level
    //   2453: ifeq -> 2556
    //   2456: aload_0
    //   2457: checkcast net/minecraft/world/level/Level
    //   2460: astore #43
    //   2462: aload #43
    //   2464: invokevirtual m_5776_ : ()Z
    //   2467: ifne -> 2516
    //   2470: aload #43
    //   2472: aconst_null
    //   2473: dload #12
    //   2475: dload #14
    //   2477: dload #16
    //   2479: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2482: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2485: new net/minecraft/resources/ResourceLocation
    //   2488: dup
    //   2489: ldc 'block.end_gateway.spawn'
    //   2491: invokespecial <init> : (Ljava/lang/String;)V
    //   2494: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2499: checkcast net/minecraft/sounds/SoundEvent
    //   2502: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2505: ldc_w 5.0
    //   2508: ldc 0.5
    //   2510: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2513: goto -> 2556
    //   2516: aload #43
    //   2518: dload #12
    //   2520: dload #14
    //   2522: dload #16
    //   2524: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2527: new net/minecraft/resources/ResourceLocation
    //   2530: dup
    //   2531: ldc 'block.end_gateway.spawn'
    //   2533: invokespecial <init> : (Ljava/lang/String;)V
    //   2536: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2541: checkcast net/minecraft/sounds/SoundEvent
    //   2544: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2547: ldc_w 5.0
    //   2550: ldc 0.5
    //   2552: iconst_0
    //   2553: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2556: aload #7
    //   2558: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2561: ldc 'cnt2'
    //   2563: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2566: ldc2_w 3.0
    //   2569: dcmpg
    //   2570: ifge -> 2839
    //   2573: aload #7
    //   2575: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2578: ldc_w 'BlockRange'
    //   2581: ldc2_w 24.0
    //   2584: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2587: aload #7
    //   2589: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2592: ldc_w 'BlockDamage'
    //   2595: ldc2_w 18.0
    //   2598: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2601: aload #7
    //   2603: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2606: ldc_w 'noParticle'
    //   2609: iconst_1
    //   2610: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2613: aload_0
    //   2614: dload #12
    //   2616: dload #14
    //   2618: dload #16
    //   2620: aload #7
    //   2622: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2625: aload_0
    //   2626: instanceof net/minecraft/world/level/Level
    //   2629: ifeq -> 2730
    //   2632: aload_0
    //   2633: checkcast net/minecraft/world/level/Level
    //   2636: astore #43
    //   2638: aload #43
    //   2640: invokevirtual m_5776_ : ()Z
    //   2643: ifne -> 2691
    //   2646: aload #43
    //   2648: aconst_null
    //   2649: dload #12
    //   2651: dload #14
    //   2653: dload #16
    //   2655: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2658: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2661: new net/minecraft/resources/ResourceLocation
    //   2664: dup
    //   2665: ldc 'block.end_gateway.spawn'
    //   2667: invokespecial <init> : (Ljava/lang/String;)V
    //   2670: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2675: checkcast net/minecraft/sounds/SoundEvent
    //   2678: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2681: ldc_w 5.0
    //   2684: fconst_1
    //   2685: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2688: goto -> 2730
    //   2691: aload #43
    //   2693: dload #12
    //   2695: dload #14
    //   2697: dload #16
    //   2699: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2702: new net/minecraft/resources/ResourceLocation
    //   2705: dup
    //   2706: ldc 'block.end_gateway.spawn'
    //   2708: invokespecial <init> : (Ljava/lang/String;)V
    //   2711: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2716: checkcast net/minecraft/sounds/SoundEvent
    //   2719: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2722: ldc_w 5.0
    //   2725: fconst_1
    //   2726: iconst_0
    //   2727: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2730: aload_0
    //   2731: instanceof net/minecraft/world/level/Level
    //   2734: ifeq -> 2839
    //   2737: aload_0
    //   2738: checkcast net/minecraft/world/level/Level
    //   2741: astore #43
    //   2743: aload #43
    //   2745: invokevirtual m_5776_ : ()Z
    //   2748: ifne -> 2798
    //   2751: aload #43
    //   2753: aconst_null
    //   2754: dload #12
    //   2756: dload #14
    //   2758: dload #16
    //   2760: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2763: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2766: new net/minecraft/resources/ResourceLocation
    //   2769: dup
    //   2770: ldc 'block.end_gateway.spawn'
    //   2772: invokespecial <init> : (Ljava/lang/String;)V
    //   2775: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2780: checkcast net/minecraft/sounds/SoundEvent
    //   2783: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2786: ldc_w 5.0
    //   2789: ldc_w 0.75
    //   2792: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2795: goto -> 2839
    //   2798: aload #43
    //   2800: dload #12
    //   2802: dload #14
    //   2804: dload #16
    //   2806: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2809: new net/minecraft/resources/ResourceLocation
    //   2812: dup
    //   2813: ldc 'block.end_gateway.spawn'
    //   2815: invokespecial <init> : (Ljava/lang/String;)V
    //   2818: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2823: checkcast net/minecraft/sounds/SoundEvent
    //   2826: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2829: ldc_w 5.0
    //   2832: ldc_w 0.75
    //   2835: iconst_0
    //   2836: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2839: aload #7
    //   2841: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2844: ldc 'cnt2'
    //   2846: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2849: ldc2_w 30.0
    //   2852: dcmpl
    //   2853: ifle -> 2872
    //   2856: aload #7
    //   2858: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2861: invokevirtual m_5776_ : ()Z
    //   2864: ifne -> 2872
    //   2867: aload #7
    //   2869: invokevirtual m_146870_ : ()V
    //   2872: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #33	-> 0
    //   #34	-> 5
    //   #35	-> 6
    //   #36	-> 9
    //   #37	-> 12
    //   #38	-> 15
    //   #39	-> 18
    //   #40	-> 21
    //   #41	-> 24
    //   #42	-> 27
    //   #43	-> 30
    //   #44	-> 33
    //   #45	-> 36
    //   #46	-> 39
    //   #47	-> 42
    //   #48	-> 45
    //   #49	-> 48
    //   #50	-> 51
    //   #51	-> 54
    //   #52	-> 57
    //   #53	-> 60
    //   #54	-> 63
    //   #55	-> 76
    //   #56	-> 102
    //   #57	-> 115
    //   #58	-> 140
    //   #59	-> 175
    //   #60	-> 178
    //   #61	-> 189
    //   #62	-> 204
    //   #63	-> 213
    //   #64	-> 229
    //   #65	-> 253
    //   #66	-> 285
    //   #68	-> 288
    //   #69	-> 292
    //   #70	-> 327
    //   #71	-> 342
    //   #72	-> 384
    //   #71	-> 387
    //   #75	-> 390
    //   #76	-> 394
    //   #77	-> 404
    //   #78	-> 410
    //   #79	-> 420
    //   #80	-> 430
    //   #81	-> 440
    //   #82	-> 450
    //   #83	-> 465
    //   #84	-> 475
    //   #87	-> 485
    //   #88	-> 505
    //   #89	-> 525
    //   #94	-> 545
    //   #95	-> 555
    //   #96	-> 568
    //   #97	-> 576
    //   #99	-> 624
    //   #103	-> 666
    //   #104	-> 676
    //   #105	-> 689
    //   #106	-> 697
    //   #108	-> 739
    //   #112	-> 775
    //   #113	-> 790
    //   #114	-> 801
    //   #115	-> 812
    //   #116	-> 823
    //   #117	-> 832
    //   #118	-> 845
    //   #119	-> 858
    //   #120	-> 892
    //   #121	-> 897
    //   #125	-> 917
    //   #127	-> 920
    //   #128	-> 941
    //   #129	-> 973
    //   #130	-> 1004
    //   #131	-> 1012
    //   #133	-> 1020
    //   #134	-> 1024
    //   #135	-> 1043
    //   #136	-> 1094
    //   #135	-> 1123
    //   #139	-> 1127
    //   #140	-> 1138
    //   #141	-> 1143
    //   #142	-> 1146
    //   #145	-> 1149
    //   #147	-> 1152
    //   #148	-> 1157
    //   #149	-> 1172
    //   #152	-> 1190
    //   #153	-> 1212
    //   #154	-> 1227
    //   #155	-> 1244
    //   #156	-> 1261
    //   #157	-> 1274
    //   #158	-> 1282
    //   #160	-> 1325
    //   #163	-> 1362
    //   #164	-> 1375
    //   #165	-> 1383
    //   #167	-> 1424
    //   #170	-> 1459
    //   #171	-> 1472
    //   #172	-> 1499
    //   #173	-> 1512
    //   #175	-> 1533
    //   #176	-> 1546
    //   #177	-> 1567
    //   #178	-> 1580
    //   #180	-> 1601
    //   #181	-> 1674
    //   #182	-> 1697
    //   #184	-> 1708
    //   #185	-> 1723
    //   #186	-> 1738
    //   #187	-> 1753
    //   #188	-> 1768
    //   #189	-> 1782
    //   #192	-> 1794
    //   #193	-> 1811
    //   #194	-> 1824
    //   #195	-> 1878
    //   #197	-> 1887
    //   #198	-> 1902
    //   #201	-> 1916
    //   #203	-> 1931
    //   #204	-> 1945
    //   #205	-> 1959
    //   #206	-> 1973
    //   #207	-> 1987
    //   #209	-> 2011
    //   #210	-> 2026
    //   #211	-> 2048
    //   #212	-> 2060
    //   #213	-> 2091
    //   #214	-> 2103
    //   #215	-> 2116
    //   #217	-> 2178
    //   #218	-> 2191
    //   #220	-> 2253
    //   #221	-> 2270
    //   #222	-> 2284
    //   #223	-> 2304
    //   #224	-> 2318
    //   #225	-> 2332
    //   #226	-> 2344
    //   #227	-> 2357
    //   #228	-> 2365
    //   #230	-> 2410
    //   #233	-> 2449
    //   #234	-> 2462
    //   #235	-> 2470
    //   #237	-> 2516
    //   #241	-> 2556
    //   #242	-> 2573
    //   #243	-> 2587
    //   #244	-> 2601
    //   #245	-> 2613
    //   #246	-> 2625
    //   #247	-> 2638
    //   #248	-> 2646
    //   #250	-> 2691
    //   #253	-> 2730
    //   #254	-> 2743
    //   #255	-> 2751
    //   #257	-> 2798
    //   #262	-> 2839
    //   #263	-> 2856
    //   #264	-> 2867
    //   #267	-> 2872
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   76	26	42	_level	Lnet/minecraft/server/level/ServerLevel;
    //   115	25	42	_level	Lnet/minecraft/server/level/ServerLevel;
    //   155	20	42	_datEntL2	Lnet/mcreator/jujutsucraft/entity/PureLoveCannonEntity;
    //   342	48	44	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   292	98	43	_ent	Lnet/minecraft/world/entity/Entity;
    //   465	20	44	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   394	91	43	_ent	Lnet/minecraft/world/entity/Entity;
    //   568	98	43	_level	Lnet/minecraft/world/level/Level;
    //   689	86	43	_level	Lnet/minecraft/world/level/Level;
    //   892	25	44	entityToSpawn	Lnet/minecraft/world/entity/Entity;
    //   858	59	43	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1024	103	47	_ent	Lnet/minecraft/world/entity/Entity;
    //   1004	145	46	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   941	211	43	_center	Lnet/minecraft/world/phys/Vec3;
    //   973	179	44	_entfound	Ljava/util/List;
    //   1172	15	43	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/PureLoveCannonEntity;
    //   1274	88	43	_level	Lnet/minecraft/world/level/Level;
    //   1375	84	43	_level	Lnet/minecraft/world/level/Level;
    //   1472	27	43	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1512	21	43	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1546	21	43	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1580	21	43	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2116	62	43	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2191	62	43	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2357	92	43	_level	Lnet/minecraft/world/level/Level;
    //   2462	94	43	_level	Lnet/minecraft/world/level/Level;
    //   2638	92	43	_level	Lnet/minecraft/world/level/Level;
    //   2743	96	43	_level	Lnet/minecraft/world/level/Level;
    //   1190	1682	42	_datEntL2	Lnet/mcreator/jujutsucraft/entity/PureLoveCannonEntity;
    //   0	2873	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2873	1	x	D
    //   0	2873	3	y	D
    //   0	2873	5	z	D
    //   0	2873	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2864	8	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	2861	9	logic_attack	Z
    //   15	2858	10	type	Z
    //   18	2855	11	reChange	Z
    //   21	2852	12	x_pos	D
    //   24	2849	14	y_pos	D
    //   27	2846	16	z_pos	D
    //   30	2843	18	rad	D
    //   33	2840	20	tsuki7_mode	D
    //   36	2837	22	range	D
    //   39	2834	24	cnt1_local	D
    //   42	2831	26	rad_now	D
    //   45	2828	28	dis	D
    //   48	2825	30	cnt2	D
    //   51	2822	32	NUM1	D
    //   54	2819	34	damage	D
    //   57	2816	36	CNT6	D
    //   60	2813	38	picth	D
    //   63	2810	40	yaw	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   973	179	44	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIPureLoveCannonProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */