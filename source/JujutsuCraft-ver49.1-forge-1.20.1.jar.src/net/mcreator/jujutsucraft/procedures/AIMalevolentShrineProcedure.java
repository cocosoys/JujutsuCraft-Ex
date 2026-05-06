package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIMalevolentShrineProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: aconst_null
    //   10: astore #9
    //   12: dconst_0
    //   13: dstore #10
    //   15: dconst_0
    //   16: dstore #12
    //   18: dconst_0
    //   19: dstore #14
    //   21: dconst_0
    //   22: dstore #16
    //   24: dconst_0
    //   25: dstore #18
    //   27: dconst_0
    //   28: dstore #20
    //   30: dconst_0
    //   31: dstore #22
    //   33: aload #7
    //   35: new net/minecraft/world/phys/Vec3
    //   38: dup
    //   39: dconst_0
    //   40: aload #7
    //   42: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   45: invokevirtual m_7098_ : ()D
    //   48: dconst_0
    //   49: invokestatic min : (DD)D
    //   52: dconst_0
    //   53: invokespecial <init> : (DDD)V
    //   56: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   59: aload #7
    //   61: instanceof net/mcreator/jujutsucraft/entity/EntityMalevolentShrineEntity
    //   64: ifeq -> 828
    //   67: aload #7
    //   69: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   72: ldc 'flag_start'
    //   74: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   77: ifne -> 755
    //   80: aload #7
    //   82: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   85: ldc 'flag_start'
    //   87: iconst_1
    //   88: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   91: aload #7
    //   93: invokevirtual m_146908_ : ()F
    //   96: f2d
    //   97: dstore #16
    //   99: aload #7
    //   101: invokevirtual m_146909_ : ()F
    //   104: f2d
    //   105: dstore #18
    //   107: iconst_0
    //   108: istore #24
    //   110: iload #24
    //   112: bipush #18
    //   114: if_icmpge -> 660
    //   117: aload #7
    //   119: invokevirtual m_20185_ : ()D
    //   122: aload #7
    //   124: invokevirtual m_146908_ : ()F
    //   127: ldc 90.0
    //   129: fadd
    //   130: f2d
    //   131: invokestatic toRadians : (D)D
    //   134: invokestatic cos : (D)D
    //   137: aload #7
    //   139: invokevirtual m_20205_ : ()F
    //   142: f2d
    //   143: ldc2_w 2.5
    //   146: dsub
    //   147: dmul
    //   148: dadd
    //   149: dstore #10
    //   151: aload #7
    //   153: invokevirtual m_20186_ : ()D
    //   156: dstore #12
    //   158: aload #7
    //   160: invokevirtual m_20189_ : ()D
    //   163: aload #7
    //   165: invokevirtual m_146908_ : ()F
    //   168: ldc 90.0
    //   170: fadd
    //   171: f2d
    //   172: invokestatic toRadians : (D)D
    //   175: invokestatic sin : (D)D
    //   178: aload #7
    //   180: invokevirtual m_20205_ : ()F
    //   183: f2d
    //   184: ldc2_w 2.5
    //   187: dsub
    //   188: dmul
    //   189: dadd
    //   190: dstore #14
    //   192: iconst_0
    //   193: istore #25
    //   195: iload #25
    //   197: bipush #100
    //   199: if_icmpge -> 237
    //   202: aload_0
    //   203: dload #10
    //   205: dload #12
    //   207: dconst_1
    //   208: dsub
    //   209: dload #14
    //   211: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   214: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   219: invokevirtual m_60815_ : ()Z
    //   222: ifne -> 237
    //   225: dload #12
    //   227: dconst_1
    //   228: dsub
    //   229: dstore #12
    //   231: iinc #25, 1
    //   234: goto -> 195
    //   237: aload_0
    //   238: instanceof net/minecraft/server/level/ServerLevel
    //   241: ifeq -> 555
    //   244: aload_0
    //   245: checkcast net/minecraft/server/level/ServerLevel
    //   248: astore #25
    //   250: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_SKULL : Lnet/minecraftforge/registries/RegistryObject;
    //   253: invokevirtual get : ()Ljava/lang/Object;
    //   256: checkcast net/minecraft/world/entity/EntityType
    //   259: aload #25
    //   261: aconst_null
    //   262: aconst_null
    //   263: dload #10
    //   265: dload #12
    //   267: dload #14
    //   269: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   272: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   275: iconst_0
    //   276: iconst_0
    //   277: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   280: astore #26
    //   282: aload #26
    //   284: ifnull -> 555
    //   287: aload #26
    //   289: aload_0
    //   290: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   295: invokeinterface m_188501_ : ()F
    //   300: ldc 360.0
    //   302: fmul
    //   303: invokevirtual m_146922_ : (F)V
    //   306: aload #26
    //   308: astore #27
    //   310: aload #27
    //   312: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   315: invokevirtual m_5776_ : ()Z
    //   318: ifne -> 412
    //   321: aload #27
    //   323: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   326: ifnull -> 412
    //   329: aload #27
    //   331: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   334: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   337: new net/minecraft/commands/CommandSourceStack
    //   340: dup
    //   341: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   344: aload #27
    //   346: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   349: aload #27
    //   351: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   354: aload #27
    //   356: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   359: instanceof net/minecraft/server/level/ServerLevel
    //   362: ifeq -> 376
    //   365: aload #27
    //   367: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   370: checkcast net/minecraft/server/level/ServerLevel
    //   373: goto -> 377
    //   376: aconst_null
    //   377: iconst_4
    //   378: aload #27
    //   380: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   383: invokeinterface getString : ()Ljava/lang/String;
    //   388: aload #27
    //   390: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   393: aload #27
    //   395: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   398: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   401: aload #27
    //   403: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   406: ldc 'data merge entity @s {Invulnerable:1b}'
    //   408: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   411: pop
    //   412: aload #26
    //   414: astore #27
    //   416: aload #27
    //   418: aload #7
    //   420: invokevirtual m_146908_ : ()F
    //   423: invokevirtual m_146922_ : (F)V
    //   426: aload #27
    //   428: fconst_0
    //   429: invokevirtual m_146926_ : (F)V
    //   432: aload #27
    //   434: aload #27
    //   436: invokevirtual m_146908_ : ()F
    //   439: invokevirtual m_5618_ : (F)V
    //   442: aload #27
    //   444: aload #27
    //   446: invokevirtual m_146908_ : ()F
    //   449: invokevirtual m_5616_ : (F)V
    //   452: aload #27
    //   454: aload #27
    //   456: invokevirtual m_146908_ : ()F
    //   459: putfield f_19859_ : F
    //   462: aload #27
    //   464: aload #27
    //   466: invokevirtual m_146909_ : ()F
    //   469: putfield f_19860_ : F
    //   472: aload #27
    //   474: instanceof net/minecraft/world/entity/LivingEntity
    //   477: ifeq -> 507
    //   480: aload #27
    //   482: checkcast net/minecraft/world/entity/LivingEntity
    //   485: astore #28
    //   487: aload #28
    //   489: aload #28
    //   491: invokevirtual m_146908_ : ()F
    //   494: putfield f_20884_ : F
    //   497: aload #28
    //   499: aload #28
    //   501: invokevirtual m_146908_ : ()F
    //   504: putfield f_20886_ : F
    //   507: aload #26
    //   509: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   512: ldc 'NameRanged_ranged'
    //   514: aload #7
    //   516: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   519: ldc 'NameRanged_ranged'
    //   521: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   524: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   527: aload #26
    //   529: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   532: ldc 'OWNER_UUID'
    //   534: aload #7
    //   536: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   539: ldc 'OWNER_UUID'
    //   541: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   544: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   547: aload #25
    //   549: aload #26
    //   551: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   554: pop
    //   555: aload #7
    //   557: astore #25
    //   559: aload #25
    //   561: aload #7
    //   563: invokevirtual m_146908_ : ()F
    //   566: ldc_w 20.0
    //   569: fadd
    //   570: invokevirtual m_146922_ : (F)V
    //   573: aload #25
    //   575: fconst_0
    //   576: invokevirtual m_146926_ : (F)V
    //   579: aload #25
    //   581: aload #25
    //   583: invokevirtual m_146908_ : ()F
    //   586: invokevirtual m_5618_ : (F)V
    //   589: aload #25
    //   591: aload #25
    //   593: invokevirtual m_146908_ : ()F
    //   596: invokevirtual m_5616_ : (F)V
    //   599: aload #25
    //   601: aload #25
    //   603: invokevirtual m_146908_ : ()F
    //   606: putfield f_19859_ : F
    //   609: aload #25
    //   611: aload #25
    //   613: invokevirtual m_146909_ : ()F
    //   616: putfield f_19860_ : F
    //   619: aload #25
    //   621: instanceof net/minecraft/world/entity/LivingEntity
    //   624: ifeq -> 654
    //   627: aload #25
    //   629: checkcast net/minecraft/world/entity/LivingEntity
    //   632: astore #26
    //   634: aload #26
    //   636: aload #26
    //   638: invokevirtual m_146908_ : ()F
    //   641: putfield f_20884_ : F
    //   644: aload #26
    //   646: aload #26
    //   648: invokevirtual m_146908_ : ()F
    //   651: putfield f_20886_ : F
    //   654: iinc #24, 1
    //   657: goto -> 110
    //   660: aload #7
    //   662: astore #24
    //   664: aload #24
    //   666: dload #16
    //   668: d2f
    //   669: invokevirtual m_146922_ : (F)V
    //   672: aload #24
    //   674: dload #18
    //   676: d2f
    //   677: invokevirtual m_146926_ : (F)V
    //   680: aload #24
    //   682: aload #24
    //   684: invokevirtual m_146908_ : ()F
    //   687: invokevirtual m_5618_ : (F)V
    //   690: aload #24
    //   692: aload #24
    //   694: invokevirtual m_146908_ : ()F
    //   697: invokevirtual m_5616_ : (F)V
    //   700: aload #24
    //   702: aload #24
    //   704: invokevirtual m_146908_ : ()F
    //   707: putfield f_19859_ : F
    //   710: aload #24
    //   712: aload #24
    //   714: invokevirtual m_146909_ : ()F
    //   717: putfield f_19860_ : F
    //   720: aload #24
    //   722: instanceof net/minecraft/world/entity/LivingEntity
    //   725: ifeq -> 755
    //   728: aload #24
    //   730: checkcast net/minecraft/world/entity/LivingEntity
    //   733: astore #25
    //   735: aload #25
    //   737: aload #25
    //   739: invokevirtual m_146908_ : ()F
    //   742: putfield f_20884_ : F
    //   745: aload #25
    //   747: aload #25
    //   749: invokevirtual m_146908_ : ()F
    //   752: putfield f_20886_ : F
    //   755: aload_0
    //   756: instanceof net/minecraft/server/level/ServerLevel
    //   759: ifeq -> 828
    //   762: aload_0
    //   763: checkcast net/minecraft/server/level/ServerLevel
    //   766: astore #24
    //   768: aload #24
    //   770: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   773: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   776: new net/minecraft/commands/CommandSourceStack
    //   779: dup
    //   780: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   783: new net/minecraft/world/phys/Vec3
    //   786: dup
    //   787: dload_1
    //   788: dload_3
    //   789: dload #5
    //   791: invokespecial <init> : (DDD)V
    //   794: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   797: aload #24
    //   799: iconst_4
    //   800: ldc_w ''
    //   803: ldc_w ''
    //   806: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   809: aload #24
    //   811: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   814: aconst_null
    //   815: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   818: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   821: ldc_w 'particle dust 0.251 0.000 0.000 4 ~ ~ ~ 4 0 4 1 30 force'
    //   824: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   827: pop
    //   828: iconst_0
    //   829: istore #8
    //   831: aload #7
    //   833: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   836: ldc 'NameRanged_ranged'
    //   838: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   841: dconst_0
    //   842: dcmpl
    //   843: ifeq -> 1297
    //   846: aload_0
    //   847: aload #7
    //   849: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   852: ifeq -> 1297
    //   855: aload_0
    //   856: aload #7
    //   858: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   861: ldc 'OWNER_UUID'
    //   863: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   866: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   869: astore #9
    //   871: aload #7
    //   873: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   876: ldc 'NameRanged_ranged'
    //   878: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   881: aload #9
    //   883: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   886: ldc_w 'NameRanged'
    //   889: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   892: dcmpl
    //   893: ifne -> 1297
    //   896: iconst_1
    //   897: istore #8
    //   899: aload #9
    //   901: instanceof net/minecraft/world/entity/LivingEntity
    //   904: ifeq -> 931
    //   907: aload #9
    //   909: checkcast net/minecraft/world/entity/LivingEntity
    //   912: astore #24
    //   914: aload #24
    //   916: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   919: invokevirtual get : ()Ljava/lang/Object;
    //   922: checkcast net/minecraft/world/effect/MobEffect
    //   925: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   928: ifne -> 959
    //   931: aload #9
    //   933: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   936: ldc_w 'select'
    //   939: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   942: dconst_0
    //   943: dcmpl
    //   944: ifne -> 959
    //   947: aload #7
    //   949: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   952: ldc_w 'flag'
    //   955: iconst_1
    //   956: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   959: aload #7
    //   961: instanceof net/mcreator/jujutsucraft/entity/EntityMalevolentShrineEntity
    //   964: ifeq -> 1297
    //   967: aload #9
    //   969: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   972: ldc_w 'brokenBrain'
    //   975: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   978: dconst_1
    //   979: dcmpl
    //   980: iflt -> 1297
    //   983: aload #9
    //   985: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   988: ldc_w 'cnt1'
    //   991: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   994: ldc2_w 45.0
    //   997: dcmpl
    //   998: iflt -> 1297
    //   1001: aload_0
    //   1002: instanceof net/minecraft/server/level/ServerLevel
    //   1005: ifeq -> 1035
    //   1008: aload_0
    //   1009: checkcast net/minecraft/server/level/ServerLevel
    //   1012: astore #24
    //   1014: aload #24
    //   1016: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1019: dload_1
    //   1020: dload_3
    //   1021: dload #5
    //   1023: bipush #100
    //   1025: dconst_1
    //   1026: dconst_1
    //   1027: dconst_1
    //   1028: ldc2_w 0.5
    //   1031: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1034: pop
    //   1035: aload_0
    //   1036: instanceof net/minecraft/server/level/ServerLevel
    //   1039: ifeq -> 1069
    //   1042: aload_0
    //   1043: checkcast net/minecraft/server/level/ServerLevel
    //   1046: astore #24
    //   1048: aload #24
    //   1050: getstatic net/minecraft/core/particles/ParticleTypes.f_123755_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1053: dload_1
    //   1054: dload_3
    //   1055: dload #5
    //   1057: bipush #100
    //   1059: dconst_1
    //   1060: dconst_1
    //   1061: dconst_1
    //   1062: ldc2_w 0.5
    //   1065: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1068: pop
    //   1069: aload #7
    //   1071: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1074: ldc_w 'flag_a'
    //   1077: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1080: ifne -> 1297
    //   1083: aload #7
    //   1085: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1088: ldc_w 'flag_a'
    //   1091: iconst_1
    //   1092: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1095: aload_0
    //   1096: instanceof net/minecraft/world/level/Level
    //   1099: ifeq -> 1194
    //   1102: aload_0
    //   1103: checkcast net/minecraft/world/level/Level
    //   1106: astore #24
    //   1108: aload #24
    //   1110: invokevirtual m_5776_ : ()Z
    //   1113: ifne -> 1158
    //   1116: aload #24
    //   1118: aconst_null
    //   1119: dload_1
    //   1120: dload_3
    //   1121: dload #5
    //   1123: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1126: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1129: new net/minecraft/resources/ResourceLocation
    //   1132: dup
    //   1133: ldc_w 'jujutsucraft:stone_crash'
    //   1136: invokespecial <init> : (Ljava/lang/String;)V
    //   1139: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1144: checkcast net/minecraft/sounds/SoundEvent
    //   1147: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1150: fconst_2
    //   1151: fconst_1
    //   1152: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1155: goto -> 1194
    //   1158: aload #24
    //   1160: dload_1
    //   1161: dload_3
    //   1162: dload #5
    //   1164: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1167: new net/minecraft/resources/ResourceLocation
    //   1170: dup
    //   1171: ldc_w 'jujutsucraft:stone_crash'
    //   1174: invokespecial <init> : (Ljava/lang/String;)V
    //   1177: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1182: checkcast net/minecraft/sounds/SoundEvent
    //   1185: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1188: fconst_2
    //   1189: fconst_1
    //   1190: iconst_0
    //   1191: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1194: aload_0
    //   1195: instanceof net/minecraft/world/level/Level
    //   1198: ifeq -> 1297
    //   1201: aload_0
    //   1202: checkcast net/minecraft/world/level/Level
    //   1205: astore #24
    //   1207: aload #24
    //   1209: invokevirtual m_5776_ : ()Z
    //   1212: ifne -> 1259
    //   1215: aload #24
    //   1217: aconst_null
    //   1218: dload_1
    //   1219: dload_3
    //   1220: dload #5
    //   1222: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1225: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1228: new net/minecraft/resources/ResourceLocation
    //   1231: dup
    //   1232: ldc_w 'block.end_gateway.spawn'
    //   1235: invokespecial <init> : (Ljava/lang/String;)V
    //   1238: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1243: checkcast net/minecraft/sounds/SoundEvent
    //   1246: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1249: fconst_2
    //   1250: ldc_w 0.8
    //   1253: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1256: goto -> 1297
    //   1259: aload #24
    //   1261: dload_1
    //   1262: dload_3
    //   1263: dload #5
    //   1265: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1268: new net/minecraft/resources/ResourceLocation
    //   1271: dup
    //   1272: ldc_w 'block.end_gateway.spawn'
    //   1275: invokespecial <init> : (Ljava/lang/String;)V
    //   1278: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1283: checkcast net/minecraft/sounds/SoundEvent
    //   1286: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1289: fconst_2
    //   1290: ldc_w 0.8
    //   1293: iconst_0
    //   1294: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1297: iload #8
    //   1299: ifne -> 1314
    //   1302: aload #7
    //   1304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1307: ldc_w 'flag'
    //   1310: iconst_1
    //   1311: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1314: aload #7
    //   1316: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1319: ldc_w 'flag'
    //   1322: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1325: ifeq -> 1344
    //   1328: aload #7
    //   1330: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1333: invokevirtual m_5776_ : ()Z
    //   1336: ifne -> 1344
    //   1339: aload #7
    //   1341: invokevirtual m_146870_ : ()V
    //   1344: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #27	-> 0
    //   #28	-> 5
    //   #29	-> 6
    //   #30	-> 9
    //   #31	-> 12
    //   #32	-> 15
    //   #33	-> 18
    //   #34	-> 21
    //   #35	-> 24
    //   #36	-> 27
    //   #37	-> 30
    //   #38	-> 33
    //   #39	-> 59
    //   #40	-> 67
    //   #41	-> 80
    //   #42	-> 91
    //   #43	-> 99
    //   #44	-> 107
    //   #45	-> 117
    //   #46	-> 151
    //   #47	-> 158
    //   #48	-> 192
    //   #49	-> 202
    //   #50	-> 225
    //   #48	-> 231
    //   #55	-> 237
    //   #56	-> 250
    //   #57	-> 282
    //   #58	-> 287
    //   #60	-> 306
    //   #61	-> 310
    //   #62	-> 329
    //   #63	-> 380
    //   #62	-> 408
    //   #67	-> 412
    //   #68	-> 416
    //   #69	-> 426
    //   #70	-> 432
    //   #71	-> 442
    //   #72	-> 452
    //   #73	-> 462
    //   #74	-> 472
    //   #75	-> 487
    //   #76	-> 497
    //   #79	-> 507
    //   #80	-> 527
    //   #81	-> 547
    //   #85	-> 555
    //   #86	-> 559
    //   #87	-> 573
    //   #88	-> 579
    //   #89	-> 589
    //   #90	-> 599
    //   #91	-> 609
    //   #92	-> 619
    //   #93	-> 634
    //   #94	-> 644
    //   #44	-> 654
    //   #99	-> 660
    //   #100	-> 664
    //   #101	-> 672
    //   #102	-> 680
    //   #103	-> 690
    //   #104	-> 700
    //   #105	-> 710
    //   #106	-> 720
    //   #107	-> 735
    //   #108	-> 745
    //   #112	-> 755
    //   #113	-> 768
    //   #116	-> 828
    //   #117	-> 831
    //   #118	-> 846
    //   #119	-> 855
    //   #120	-> 871
    //   #121	-> 896
    //   #122	-> 899
    //   #123	-> 947
    //   #125	-> 959
    //   #126	-> 967
    //   #127	-> 983
    //   #128	-> 1001
    //   #129	-> 1014
    //   #130	-> 1035
    //   #131	-> 1048
    //   #132	-> 1069
    //   #133	-> 1083
    //   #134	-> 1095
    //   #135	-> 1108
    //   #136	-> 1116
    //   #138	-> 1158
    //   #141	-> 1194
    //   #142	-> 1207
    //   #143	-> 1215
    //   #145	-> 1259
    //   #155	-> 1297
    //   #156	-> 1302
    //   #158	-> 1314
    //   #159	-> 1328
    //   #160	-> 1339
    //   #162	-> 1344
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   195	42	25	index1	I
    //   310	102	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   487	20	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   416	91	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   282	273	26	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   250	305	25	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   634	20	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   559	95	25	_ent	Lnet/minecraft/world/entity/Entity;
    //   110	550	24	index0	I
    //   735	20	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   664	91	24	_ent	Lnet/minecraft/world/entity/Entity;
    //   768	60	24	_level	Lnet/minecraft/server/level/ServerLevel;
    //   914	17	24	_livEnt36	Lnet/minecraft/world/entity/LivingEntity;
    //   1014	21	24	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1048	21	24	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1108	86	24	_level	Lnet/minecraft/world/level/Level;
    //   1207	90	24	_level	Lnet/minecraft/world/level/Level;
    //   0	1345	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1345	1	x	D
    //   0	1345	3	y	D
    //   0	1345	5	z	D
    //   0	1345	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1336	8	flag	Z
    //   12	1333	9	entity_a	Lnet/minecraft/world/entity/Entity;
    //   15	1330	10	x_pos	D
    //   18	1327	12	y_pos	D
    //   21	1324	14	z_pos	D
    //   24	1321	16	yaw	D
    //   27	1318	18	pitch	D
    //   30	1315	20	dis	D
    //   33	1312	22	HP	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIMalevolentShrineProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */