package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillRozetsuShikigami1Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: aconst_null
    //   7: astore #8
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
    //   38: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   41: ldc 'cnt1'
    //   43: aload #7
    //   45: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   48: ldc 'cnt1'
    //   50: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   53: dconst_1
    //   54: dadd
    //   55: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   58: aload #7
    //   60: instanceof net/minecraft/world/entity/LivingEntity
    //   63: ifeq -> 82
    //   66: aload #7
    //   68: checkcast net/minecraft/world/entity/LivingEntity
    //   71: astore #27
    //   73: aload #27
    //   75: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   78: iconst_1
    //   79: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   82: aload #7
    //   84: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   87: ldc 'friend_num'
    //   89: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   92: dconst_0
    //   93: dcmpl
    //   94: ifne -> 110
    //   97: aload #7
    //   99: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   102: ldc 'friend_num'
    //   104: invokestatic random : ()D
    //   107: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   110: aload #7
    //   112: invokevirtual m_146908_ : ()F
    //   115: f2d
    //   116: dstore #19
    //   118: aload #7
    //   120: invokevirtual m_146909_ : ()F
    //   123: f2d
    //   124: dstore #13
    //   126: fconst_1
    //   127: aload #7
    //   129: invokevirtual m_20205_ : ()F
    //   132: fadd
    //   133: f2d
    //   134: dstore #21
    //   136: iconst_0
    //   137: istore #27
    //   139: iload #27
    //   141: iconst_3
    //   142: if_icmpge -> 1105
    //   145: aload #7
    //   147: astore #28
    //   149: aload #28
    //   151: dload #19
    //   153: invokestatic random : ()D
    //   156: ldc2_w 0.5
    //   159: dsub
    //   160: ldc2_w 40.0
    //   163: dmul
    //   164: dadd
    //   165: d2f
    //   166: invokevirtual m_146922_ : (F)V
    //   169: aload #28
    //   171: fconst_0
    //   172: invokevirtual m_146926_ : (F)V
    //   175: aload #28
    //   177: aload #28
    //   179: invokevirtual m_146908_ : ()F
    //   182: invokevirtual m_5618_ : (F)V
    //   185: aload #28
    //   187: aload #28
    //   189: invokevirtual m_146908_ : ()F
    //   192: invokevirtual m_5616_ : (F)V
    //   195: aload #28
    //   197: aload #28
    //   199: invokevirtual m_146908_ : ()F
    //   202: putfield f_19859_ : F
    //   205: aload #28
    //   207: aload #28
    //   209: invokevirtual m_146909_ : ()F
    //   212: putfield f_19860_ : F
    //   215: aload #28
    //   217: instanceof net/minecraft/world/entity/LivingEntity
    //   220: ifeq -> 250
    //   223: aload #28
    //   225: checkcast net/minecraft/world/entity/LivingEntity
    //   228: astore #29
    //   230: aload #29
    //   232: aload #29
    //   234: invokevirtual m_146908_ : ()F
    //   237: putfield f_20884_ : F
    //   240: aload #29
    //   242: aload #29
    //   244: invokevirtual m_146908_ : ()F
    //   247: putfield f_20886_ : F
    //   250: aload #7
    //   252: invokevirtual m_20185_ : ()D
    //   255: aload #7
    //   257: invokevirtual m_146908_ : ()F
    //   260: ldc 90.0
    //   262: fadd
    //   263: f2d
    //   264: invokestatic toRadians : (D)D
    //   267: invokestatic cos : (D)D
    //   270: aload #7
    //   272: invokevirtual m_146909_ : ()F
    //   275: f2d
    //   276: invokestatic toRadians : (D)D
    //   279: invokestatic cos : (D)D
    //   282: dmul
    //   283: dload #21
    //   285: dmul
    //   286: dadd
    //   287: dstore #11
    //   289: aload #7
    //   291: invokevirtual m_20186_ : ()D
    //   294: aload #7
    //   296: invokevirtual m_20206_ : ()F
    //   299: f2d
    //   300: ldc2_w 0.75
    //   303: dmul
    //   304: dadd
    //   305: dload #13
    //   307: invokestatic sin : (D)D
    //   310: ldc2_w -1.0
    //   313: dmul
    //   314: dload #21
    //   316: dmul
    //   317: dadd
    //   318: dstore #15
    //   320: aload #7
    //   322: invokevirtual m_20189_ : ()D
    //   325: aload #7
    //   327: invokevirtual m_146908_ : ()F
    //   330: ldc 90.0
    //   332: fadd
    //   333: f2d
    //   334: invokestatic toRadians : (D)D
    //   337: invokestatic sin : (D)D
    //   340: aload #7
    //   342: invokevirtual m_146909_ : ()F
    //   345: f2d
    //   346: invokestatic toRadians : (D)D
    //   349: invokestatic cos : (D)D
    //   352: dmul
    //   353: dload #21
    //   355: dmul
    //   356: dadd
    //   357: dstore #17
    //   359: aload_0
    //   360: instanceof net/minecraft/server/level/ServerLevel
    //   363: ifeq -> 1017
    //   366: aload_0
    //   367: checkcast net/minecraft/server/level/ServerLevel
    //   370: astore #28
    //   372: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ROZETSU_SHIKIGAMI : Lnet/minecraftforge/registries/RegistryObject;
    //   375: invokevirtual get : ()Ljava/lang/Object;
    //   378: checkcast net/minecraft/world/entity/EntityType
    //   381: aload #28
    //   383: aconst_null
    //   384: aconst_null
    //   385: dload #11
    //   387: dload #15
    //   389: dload #17
    //   391: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   394: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   397: iconst_0
    //   398: iconst_0
    //   399: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   402: astore #29
    //   404: aload #29
    //   406: ifnull -> 1017
    //   409: aload #29
    //   411: aload_0
    //   412: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   417: invokeinterface m_188501_ : ()F
    //   422: ldc 360.0
    //   424: fmul
    //   425: invokevirtual m_146922_ : (F)V
    //   428: aload #29
    //   430: astore #30
    //   432: aload #30
    //   434: aload #7
    //   436: invokevirtual m_146908_ : ()F
    //   439: invokevirtual m_146922_ : (F)V
    //   442: aload #30
    //   444: aload #7
    //   446: invokevirtual m_146909_ : ()F
    //   449: invokevirtual m_146926_ : (F)V
    //   452: aload #30
    //   454: aload #30
    //   456: invokevirtual m_146908_ : ()F
    //   459: invokevirtual m_5618_ : (F)V
    //   462: aload #30
    //   464: aload #30
    //   466: invokevirtual m_146908_ : ()F
    //   469: invokevirtual m_5616_ : (F)V
    //   472: aload #30
    //   474: aload #30
    //   476: invokevirtual m_146908_ : ()F
    //   479: putfield f_19859_ : F
    //   482: aload #30
    //   484: aload #30
    //   486: invokevirtual m_146909_ : ()F
    //   489: putfield f_19860_ : F
    //   492: aload #30
    //   494: instanceof net/minecraft/world/entity/LivingEntity
    //   497: ifeq -> 527
    //   500: aload #30
    //   502: checkcast net/minecraft/world/entity/LivingEntity
    //   505: astore #31
    //   507: aload #31
    //   509: aload #31
    //   511: invokevirtual m_146908_ : ()F
    //   514: putfield f_20884_ : F
    //   517: aload #31
    //   519: aload #31
    //   521: invokevirtual m_146908_ : ()F
    //   524: putfield f_20886_ : F
    //   527: aload #29
    //   529: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   532: ldc 'OWNER_UUID'
    //   534: aload #7
    //   536: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   539: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   542: aload #29
    //   544: instanceof net/minecraft/world/entity/LivingEntity
    //   547: ifeq -> 720
    //   550: aload #29
    //   552: checkcast net/minecraft/world/entity/LivingEntity
    //   555: astore #30
    //   557: aload #30
    //   559: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   562: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   565: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   568: ifeq -> 720
    //   571: aload #30
    //   573: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   576: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   579: aload #29
    //   581: instanceof net/minecraft/world/entity/LivingEntity
    //   584: ifeq -> 622
    //   587: aload #29
    //   589: checkcast net/minecraft/world/entity/LivingEntity
    //   592: astore #31
    //   594: aload #31
    //   596: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   599: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   602: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   605: ifeq -> 622
    //   608: aload #31
    //   610: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   613: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   616: invokevirtual m_22115_ : ()D
    //   619: goto -> 623
    //   622: dconst_0
    //   623: aload #7
    //   625: instanceof net/minecraft/world/entity/LivingEntity
    //   628: ifeq -> 666
    //   631: aload #7
    //   633: checkcast net/minecraft/world/entity/LivingEntity
    //   636: astore #32
    //   638: aload #32
    //   640: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   643: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   646: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   649: ifeq -> 666
    //   652: aload #32
    //   654: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   657: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   660: invokevirtual m_22115_ : ()D
    //   663: goto -> 667
    //   666: dconst_0
    //   667: aload #7
    //   669: instanceof net/minecraft/world/entity/LivingEntity
    //   672: ifeq -> 707
    //   675: aload #7
    //   677: checkcast net/minecraft/world/entity/LivingEntity
    //   680: astore #33
    //   682: aload #33
    //   684: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   687: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   690: ifeq -> 707
    //   693: aload #33
    //   695: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   698: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   701: invokevirtual m_19564_ : ()I
    //   704: goto -> 708
    //   707: iconst_0
    //   708: iconst_3
    //   709: imul
    //   710: i2d
    //   711: dadd
    //   712: ldc2_w 0.5
    //   715: dmul
    //   716: dadd
    //   717: invokevirtual m_22100_ : (D)V
    //   720: aload #29
    //   722: instanceof net/minecraft/world/entity/LivingEntity
    //   725: ifeq -> 811
    //   728: aload #29
    //   730: checkcast net/minecraft/world/entity/LivingEntity
    //   733: astore #30
    //   735: aload #30
    //   737: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   740: invokevirtual m_5776_ : ()Z
    //   743: ifne -> 811
    //   746: aload #30
    //   748: new net/minecraft/world/effect/MobEffectInstance
    //   751: dup
    //   752: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   755: ldc 2147483647
    //   757: aload #7
    //   759: instanceof net/minecraft/world/entity/LivingEntity
    //   762: ifeq -> 797
    //   765: aload #7
    //   767: checkcast net/minecraft/world/entity/LivingEntity
    //   770: astore #31
    //   772: aload #31
    //   774: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   777: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   780: ifeq -> 797
    //   783: aload #31
    //   785: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   788: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   791: invokevirtual m_19564_ : ()I
    //   794: goto -> 798
    //   797: iconst_0
    //   798: iconst_0
    //   799: invokestatic max : (II)I
    //   802: iconst_0
    //   803: iconst_0
    //   804: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   807: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   810: pop
    //   811: aload #29
    //   813: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   816: ldc 'friend_num'
    //   818: aload #7
    //   820: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   823: ldc 'friend_num'
    //   825: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   828: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   831: aload #29
    //   833: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   836: ldc_w 'friend_num_worker'
    //   839: aload #7
    //   841: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   844: ldc 'friend_num'
    //   846: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   849: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   852: aload #29
    //   854: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   857: ldc_w 'Player'
    //   860: aload #7
    //   862: instanceof net/minecraft/world/entity/player/Player
    //   865: ifne -> 882
    //   868: aload #7
    //   870: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   873: ldc_w 'Player'
    //   876: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   879: ifeq -> 886
    //   882: iconst_1
    //   883: goto -> 887
    //   886: iconst_0
    //   887: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   890: aload #29
    //   892: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   895: ldc_w 'JujutsuSorcerer'
    //   898: aload #7
    //   900: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   903: ldc_w 'JujutsuSorcerer'
    //   906: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   909: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   912: aload #29
    //   914: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   917: ldc_w 'CurseUser'
    //   920: aload #7
    //   922: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   925: ldc_w 'CurseUser'
    //   928: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   931: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   934: aload #29
    //   936: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   939: ldc_w 'CursedSpirit'
    //   942: iconst_1
    //   943: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   946: aload #29
    //   948: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   951: ldc_w 'Shikigami'
    //   954: iconst_1
    //   955: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   958: aload #7
    //   960: instanceof net/minecraft/world/entity/player/Player
    //   963: ifeq -> 1009
    //   966: aload #29
    //   968: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   971: ldc_w 'BaseCursePower'
    //   974: aload #7
    //   976: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   979: aconst_null
    //   980: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   983: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   986: dup
    //   987: invokespecial <init> : ()V
    //   990: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   993: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   996: getfield PlayerSelectCurseTechniqueCost : D
    //   999: ldc2_w 0.33
    //   1002: dmul
    //   1003: invokestatic floor : (D)D
    //   1006: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1009: aload #28
    //   1011: aload #29
    //   1013: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1016: pop
    //   1017: aload_0
    //   1018: instanceof net/minecraft/server/level/ServerLevel
    //   1021: ifeq -> 1057
    //   1024: aload_0
    //   1025: checkcast net/minecraft/server/level/ServerLevel
    //   1028: astore #28
    //   1030: aload #28
    //   1032: getstatic net/minecraft/core/particles/ParticleTypes.f_123771_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1035: dload #11
    //   1037: dload #15
    //   1039: dload #17
    //   1041: bipush #15
    //   1043: ldc2_w 0.2
    //   1046: ldc2_w 0.2
    //   1049: ldc2_w 0.2
    //   1052: dconst_0
    //   1053: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1056: pop
    //   1057: aload_0
    //   1058: instanceof net/minecraft/server/level/ServerLevel
    //   1061: ifeq -> 1099
    //   1064: aload_0
    //   1065: checkcast net/minecraft/server/level/ServerLevel
    //   1068: astore #28
    //   1070: aload #28
    //   1072: getstatic net/minecraft/core/particles/ParticleTypes.f_123771_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1075: dload #11
    //   1077: dload #15
    //   1079: dload #17
    //   1081: bipush #15
    //   1083: ldc2_w 0.2
    //   1086: ldc2_w 0.2
    //   1089: ldc2_w 0.2
    //   1092: ldc2_w 0.25
    //   1095: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1098: pop
    //   1099: iinc #27, 1
    //   1102: goto -> 139
    //   1105: aload_0
    //   1106: instanceof net/minecraft/world/level/Level
    //   1109: ifeq -> 1208
    //   1112: aload_0
    //   1113: checkcast net/minecraft/world/level/Level
    //   1116: astore #27
    //   1118: aload #27
    //   1120: invokevirtual m_5776_ : ()Z
    //   1123: ifne -> 1170
    //   1126: aload #27
    //   1128: aconst_null
    //   1129: dload_1
    //   1130: dload_3
    //   1131: dload #5
    //   1133: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1136: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1139: new net/minecraft/resources/ResourceLocation
    //   1142: dup
    //   1143: ldc_w 'entity.ender_dragon.flap'
    //   1146: invokespecial <init> : (Ljava/lang/String;)V
    //   1149: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1154: checkcast net/minecraft/sounds/SoundEvent
    //   1157: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1160: fconst_1
    //   1161: ldc_w 0.5
    //   1164: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1167: goto -> 1208
    //   1170: aload #27
    //   1172: dload_1
    //   1173: dload_3
    //   1174: dload #5
    //   1176: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1179: new net/minecraft/resources/ResourceLocation
    //   1182: dup
    //   1183: ldc_w 'entity.ender_dragon.flap'
    //   1186: invokespecial <init> : (Ljava/lang/String;)V
    //   1189: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1194: checkcast net/minecraft/sounds/SoundEvent
    //   1197: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1200: fconst_1
    //   1201: ldc_w 0.5
    //   1204: iconst_0
    //   1205: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1208: aload #7
    //   1210: astore #27
    //   1212: aload #27
    //   1214: dload #19
    //   1216: d2f
    //   1217: invokevirtual m_146922_ : (F)V
    //   1220: aload #27
    //   1222: dload #13
    //   1224: d2f
    //   1225: invokevirtual m_146926_ : (F)V
    //   1228: aload #27
    //   1230: aload #27
    //   1232: invokevirtual m_146908_ : ()F
    //   1235: invokevirtual m_5618_ : (F)V
    //   1238: aload #27
    //   1240: aload #27
    //   1242: invokevirtual m_146908_ : ()F
    //   1245: invokevirtual m_5616_ : (F)V
    //   1248: aload #27
    //   1250: aload #27
    //   1252: invokevirtual m_146908_ : ()F
    //   1255: putfield f_19859_ : F
    //   1258: aload #27
    //   1260: aload #27
    //   1262: invokevirtual m_146909_ : ()F
    //   1265: putfield f_19860_ : F
    //   1268: aload #27
    //   1270: instanceof net/minecraft/world/entity/LivingEntity
    //   1273: ifeq -> 1303
    //   1276: aload #27
    //   1278: checkcast net/minecraft/world/entity/LivingEntity
    //   1281: astore #28
    //   1283: aload #28
    //   1285: aload #28
    //   1287: invokevirtual m_146908_ : ()F
    //   1290: putfield f_20884_ : F
    //   1293: aload #28
    //   1295: aload #28
    //   1297: invokevirtual m_146908_ : ()F
    //   1300: putfield f_20886_ : F
    //   1303: aload #7
    //   1305: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1308: ldc_w 'skill'
    //   1311: dconst_0
    //   1312: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1315: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #26	-> 0
    //   #27	-> 5
    //   #28	-> 6
    //   #29	-> 9
    //   #30	-> 12
    //   #31	-> 15
    //   #32	-> 18
    //   #33	-> 21
    //   #34	-> 24
    //   #35	-> 27
    //   #36	-> 30
    //   #37	-> 33
    //   #38	-> 36
    //   #39	-> 58
    //   #40	-> 73
    //   #41	-> 82
    //   #42	-> 97
    //   #44	-> 110
    //   #45	-> 118
    //   #46	-> 126
    //   #47	-> 136
    //   #49	-> 145
    //   #50	-> 149
    //   #51	-> 169
    //   #52	-> 175
    //   #53	-> 185
    //   #54	-> 195
    //   #55	-> 205
    //   #56	-> 215
    //   #57	-> 230
    //   #58	-> 240
    //   #61	-> 250
    //   #62	-> 289
    //   #63	-> 320
    //   #64	-> 359
    //   #65	-> 372
    //   #66	-> 404
    //   #67	-> 409
    //   #69	-> 428
    //   #70	-> 432
    //   #71	-> 442
    //   #72	-> 452
    //   #73	-> 462
    //   #74	-> 472
    //   #75	-> 482
    //   #76	-> 492
    //   #77	-> 507
    //   #78	-> 517
    //   #81	-> 527
    //   #82	-> 542
    //   #83	-> 571
    //   #84	-> 579
    //   #85	-> 623
    //   #86	-> 667
    //   #83	-> 717
    //   #87	-> 720
    //   #88	-> 746
    //   #89	-> 757
    //   #88	-> 807
    //   #90	-> 811
    //   #91	-> 831
    //   #92	-> 852
    //   #93	-> 890
    //   #94	-> 912
    //   #95	-> 934
    //   #96	-> 946
    //   #97	-> 958
    //   #98	-> 966
    //   #99	-> 980
    //   #98	-> 1006
    //   #101	-> 1009
    //   #104	-> 1017
    //   #105	-> 1030
    //   #106	-> 1057
    //   #107	-> 1070
    //   #47	-> 1099
    //   #109	-> 1105
    //   #110	-> 1118
    //   #111	-> 1126
    //   #113	-> 1170
    //   #117	-> 1208
    //   #118	-> 1212
    //   #119	-> 1220
    //   #120	-> 1228
    //   #121	-> 1238
    //   #122	-> 1248
    //   #123	-> 1258
    //   #124	-> 1268
    //   #125	-> 1283
    //   #126	-> 1293
    //   #129	-> 1303
    //   #130	-> 1315
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   73	9	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   230	20	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   149	101	28	_ent	Lnet/minecraft/world/entity/Entity;
    //   507	20	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   432	95	30	_ent	Lnet/minecraft/world/entity/Entity;
    //   594	28	31	_livingEntity25	Lnet/minecraft/world/entity/LivingEntity;
    //   638	28	32	_livingEntity26	Lnet/minecraft/world/entity/LivingEntity;
    //   682	25	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   557	163	30	_livingEntity29	Lnet/minecraft/world/entity/LivingEntity;
    //   772	25	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   735	76	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   404	613	29	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   372	645	28	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1030	27	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1070	29	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   139	966	27	index0	I
    //   1118	90	27	_level	Lnet/minecraft/world/level/Level;
    //   1283	20	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1212	91	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	1316	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1316	1	x	D
    //   0	1316	3	y	D
    //   0	1316	5	z	D
    //   0	1316	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1307	8	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	1304	9	mode	D
    //   15	1301	11	x_pos	D
    //   18	1298	13	pitch	D
    //   21	1295	15	y_pos	D
    //   24	1292	17	z_pos	D
    //   27	1289	19	yaw	D
    //   30	1286	21	distance	D
    //   33	1283	23	CNT6	D
    //   36	1280	25	dis	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillRozetsuShikigami1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */