package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SummonTigerFuneralProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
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
    //   30: aload #7
    //   32: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   35: ldc 'cnt1'
    //   37: aload #7
    //   39: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   42: ldc 'cnt1'
    //   44: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   47: dconst_1
    //   48: dadd
    //   49: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   52: aload #7
    //   54: instanceof net/minecraft/world/entity/player/Player
    //   57: ifne -> 108
    //   60: aload #7
    //   62: instanceof net/minecraft/world/entity/LivingEntity
    //   65: ifeq -> 108
    //   68: aload #7
    //   70: checkcast net/minecraft/world/entity/LivingEntity
    //   73: astore #22
    //   75: aload #22
    //   77: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   80: invokevirtual m_5776_ : ()Z
    //   83: ifne -> 108
    //   86: aload #22
    //   88: new net/minecraft/world/effect/MobEffectInstance
    //   91: dup
    //   92: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   95: bipush #10
    //   97: bipush #9
    //   99: iconst_0
    //   100: iconst_0
    //   101: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   104: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   107: pop
    //   108: aload #7
    //   110: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   113: ldc 'cnt1'
    //   115: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   118: dconst_1
    //   119: dcmpl
    //   120: ifne -> 439
    //   123: aload #7
    //   125: invokevirtual m_146908_ : ()F
    //   128: f2d
    //   129: dstore #16
    //   131: aload #7
    //   133: invokevirtual m_146909_ : ()F
    //   136: f2d
    //   137: dstore #18
    //   139: aload_0
    //   140: dload_1
    //   141: dload_3
    //   142: dload #5
    //   144: aload #7
    //   146: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   149: aload #7
    //   151: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   154: ldc 'x_pos'
    //   156: dload_1
    //   157: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   160: aload #7
    //   162: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   165: ldc 'y_pos'
    //   167: dload_3
    //   168: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   171: aload #7
    //   173: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   176: ldc 'z_pos'
    //   178: dload #5
    //   180: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   183: aload #7
    //   185: astore #22
    //   187: aload #22
    //   189: aload #7
    //   191: invokevirtual m_146908_ : ()F
    //   194: invokevirtual m_146922_ : (F)V
    //   197: aload #22
    //   199: fconst_0
    //   200: invokevirtual m_146926_ : (F)V
    //   203: aload #22
    //   205: aload #22
    //   207: invokevirtual m_146908_ : ()F
    //   210: invokevirtual m_5618_ : (F)V
    //   213: aload #22
    //   215: aload #22
    //   217: invokevirtual m_146908_ : ()F
    //   220: invokevirtual m_5616_ : (F)V
    //   223: aload #22
    //   225: aload #22
    //   227: invokevirtual m_146908_ : ()F
    //   230: putfield f_19859_ : F
    //   233: aload #22
    //   235: aload #22
    //   237: invokevirtual m_146909_ : ()F
    //   240: putfield f_19860_ : F
    //   243: aload #22
    //   245: instanceof net/minecraft/world/entity/LivingEntity
    //   248: ifeq -> 278
    //   251: aload #22
    //   253: checkcast net/minecraft/world/entity/LivingEntity
    //   256: astore #23
    //   258: aload #23
    //   260: aload #23
    //   262: invokevirtual m_146908_ : ()F
    //   265: putfield f_20884_ : F
    //   268: aload #23
    //   270: aload #23
    //   272: invokevirtual m_146908_ : ()F
    //   275: putfield f_20886_ : F
    //   278: aload #7
    //   280: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   283: ldc 'x_power'
    //   285: aload #7
    //   287: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   290: getfield f_82479_ : D
    //   293: ldc2_w 0.5
    //   296: dmul
    //   297: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   300: aload #7
    //   302: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   305: ldc 'y_power'
    //   307: aload #7
    //   309: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   312: getfield f_82480_ : D
    //   315: ldc2_w 0.5
    //   318: dmul
    //   319: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   322: aload #7
    //   324: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   327: ldc 'z_power'
    //   329: aload #7
    //   331: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   334: getfield f_82481_ : D
    //   337: ldc2_w 0.5
    //   340: dmul
    //   341: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   344: aload #7
    //   346: astore #22
    //   348: aload #22
    //   350: dload #16
    //   352: d2f
    //   353: invokevirtual m_146922_ : (F)V
    //   356: aload #22
    //   358: dload #18
    //   360: d2f
    //   361: invokevirtual m_146926_ : (F)V
    //   364: aload #22
    //   366: aload #22
    //   368: invokevirtual m_146908_ : ()F
    //   371: invokevirtual m_5618_ : (F)V
    //   374: aload #22
    //   376: aload #22
    //   378: invokevirtual m_146908_ : ()F
    //   381: invokevirtual m_5616_ : (F)V
    //   384: aload #22
    //   386: aload #22
    //   388: invokevirtual m_146908_ : ()F
    //   391: putfield f_19859_ : F
    //   394: aload #22
    //   396: aload #22
    //   398: invokevirtual m_146909_ : ()F
    //   401: putfield f_19860_ : F
    //   404: aload #22
    //   406: instanceof net/minecraft/world/entity/LivingEntity
    //   409: ifeq -> 439
    //   412: aload #22
    //   414: checkcast net/minecraft/world/entity/LivingEntity
    //   417: astore #23
    //   419: aload #23
    //   421: aload #23
    //   423: invokevirtual m_146908_ : ()F
    //   426: putfield f_20884_ : F
    //   429: aload #23
    //   431: aload #23
    //   433: invokevirtual m_146908_ : ()F
    //   436: putfield f_20886_ : F
    //   439: aload #7
    //   441: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   444: ldc 'x_pos'
    //   446: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   449: dstore #10
    //   451: aload #7
    //   453: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   456: ldc 'y_pos'
    //   458: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   461: dstore #12
    //   463: aload #7
    //   465: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   468: ldc 'z_pos'
    //   470: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   473: dstore #14
    //   475: aload #7
    //   477: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   480: ldc 'cnt1'
    //   482: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   485: ldc2_w 10.0
    //   488: dcmpg
    //   489: ifge -> 765
    //   492: aload_0
    //   493: instanceof net/minecraft/server/level/ServerLevel
    //   496: ifeq -> 530
    //   499: aload_0
    //   500: checkcast net/minecraft/server/level/ServerLevel
    //   503: astore #22
    //   505: aload #22
    //   507: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   510: dload #10
    //   512: dload #12
    //   514: dload #14
    //   516: bipush #30
    //   518: ldc2_w 0.5
    //   521: dconst_0
    //   522: ldc2_w 0.5
    //   525: dconst_0
    //   526: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   529: pop
    //   530: aload_0
    //   531: aload #7
    //   533: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   536: ldc 'x_pos'
    //   538: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   541: aload #7
    //   543: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   546: ldc 'x_power'
    //   548: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   551: dadd
    //   552: aload #7
    //   554: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   557: ldc 'y_pos'
    //   559: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   562: aload #7
    //   564: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   567: ldc 'y_power'
    //   569: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   572: dadd
    //   573: aload #7
    //   575: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   578: ldc 'z_pos'
    //   580: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   583: aload #7
    //   585: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   588: ldc 'z_power'
    //   590: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   593: dadd
    //   594: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   597: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   602: invokevirtual m_60815_ : ()Z
    //   605: ifne -> 701
    //   608: aload #7
    //   610: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   613: ldc 'x_pos'
    //   615: aload #7
    //   617: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   620: ldc 'x_pos'
    //   622: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   625: aload #7
    //   627: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   630: ldc 'x_power'
    //   632: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   635: dadd
    //   636: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   639: aload #7
    //   641: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   644: ldc 'y_pos'
    //   646: aload #7
    //   648: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   651: ldc 'y_pos'
    //   653: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   656: aload #7
    //   658: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   661: ldc 'y_power'
    //   663: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   666: dadd
    //   667: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   670: aload #7
    //   672: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   675: ldc 'z_pos'
    //   677: aload #7
    //   679: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   682: ldc 'z_pos'
    //   684: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   687: aload #7
    //   689: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   692: ldc 'z_power'
    //   694: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   697: dadd
    //   698: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   701: aload #7
    //   703: instanceof net/minecraft/world/entity/LivingEntity
    //   706: ifeq -> 756
    //   709: aload #7
    //   711: checkcast net/minecraft/world/entity/LivingEntity
    //   714: astore #22
    //   716: aload #22
    //   718: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   721: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   724: invokevirtual get : ()Ljava/lang/Object;
    //   727: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   730: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   733: ifeq -> 756
    //   736: aload #22
    //   738: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   741: invokevirtual get : ()Ljava/lang/Object;
    //   744: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   747: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   750: ldc2_w 20.0
    //   753: invokevirtual m_22100_ : (D)V
    //   756: aload_0
    //   757: aload #7
    //   759: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   762: goto -> 1735
    //   765: aload #7
    //   767: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   770: ldc 'cnt1'
    //   772: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   775: ldc2_w 15.0
    //   778: dcmpg
    //   779: ifge -> 825
    //   782: aload_0
    //   783: instanceof net/minecraft/server/level/ServerLevel
    //   786: ifeq -> 822
    //   789: aload_0
    //   790: checkcast net/minecraft/server/level/ServerLevel
    //   793: astore #22
    //   795: aload #22
    //   797: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   800: dload #10
    //   802: dload #12
    //   804: dload #14
    //   806: bipush #30
    //   808: ldc2_w 0.5
    //   811: ldc2_w 0.5
    //   814: ldc2_w 0.5
    //   817: dconst_0
    //   818: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   821: pop
    //   822: goto -> 1735
    //   825: aload #7
    //   827: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   830: ldc 'cnt1'
    //   832: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   835: ldc2_w 15.0
    //   838: dcmpl
    //   839: ifne -> 1706
    //   842: aload #7
    //   844: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   847: ldc 'friend_num'
    //   849: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   852: dconst_0
    //   853: dcmpl
    //   854: ifne -> 870
    //   857: aload #7
    //   859: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   862: ldc 'friend_num'
    //   864: invokestatic random : ()D
    //   867: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   870: aload_0
    //   871: instanceof net/minecraft/server/level/ServerLevel
    //   874: ifeq -> 912
    //   877: aload_0
    //   878: checkcast net/minecraft/server/level/ServerLevel
    //   881: astore #22
    //   883: aload #22
    //   885: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   888: dload #10
    //   890: dload #12
    //   892: dload #14
    //   894: bipush #50
    //   896: ldc2_w 0.5
    //   899: ldc2_w 0.5
    //   902: ldc2_w 0.5
    //   905: ldc2_w 0.25
    //   908: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   911: pop
    //   912: aload_0
    //   913: instanceof net/minecraft/server/level/ServerLevel
    //   916: ifeq -> 1655
    //   919: aload_0
    //   920: checkcast net/minecraft/server/level/ServerLevel
    //   923: astore #22
    //   925: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.TIGER_FUNERAL : Lnet/minecraftforge/registries/RegistryObject;
    //   928: invokevirtual get : ()Ljava/lang/Object;
    //   931: checkcast net/minecraft/world/entity/EntityType
    //   934: aload #22
    //   936: aconst_null
    //   937: aconst_null
    //   938: dload #10
    //   940: dload #12
    //   942: dload #14
    //   944: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   947: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   950: iconst_0
    //   951: iconst_0
    //   952: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   955: astore #23
    //   957: aload #23
    //   959: ifnull -> 1655
    //   962: aload #23
    //   964: aload_0
    //   965: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   970: invokeinterface m_188501_ : ()F
    //   975: ldc 360.0
    //   977: fmul
    //   978: invokevirtual m_146922_ : (F)V
    //   981: aload #23
    //   983: astore #24
    //   985: aload #24
    //   987: aload #7
    //   989: invokevirtual m_146908_ : ()F
    //   992: invokevirtual m_146922_ : (F)V
    //   995: aload #24
    //   997: aload #7
    //   999: invokevirtual m_146909_ : ()F
    //   1002: invokevirtual m_146926_ : (F)V
    //   1005: aload #24
    //   1007: aload #24
    //   1009: invokevirtual m_146908_ : ()F
    //   1012: invokevirtual m_5618_ : (F)V
    //   1015: aload #24
    //   1017: aload #24
    //   1019: invokevirtual m_146908_ : ()F
    //   1022: invokevirtual m_5616_ : (F)V
    //   1025: aload #24
    //   1027: aload #24
    //   1029: invokevirtual m_146908_ : ()F
    //   1032: putfield f_19859_ : F
    //   1035: aload #24
    //   1037: aload #24
    //   1039: invokevirtual m_146909_ : ()F
    //   1042: putfield f_19860_ : F
    //   1045: aload #24
    //   1047: instanceof net/minecraft/world/entity/LivingEntity
    //   1050: ifeq -> 1080
    //   1053: aload #24
    //   1055: checkcast net/minecraft/world/entity/LivingEntity
    //   1058: astore #25
    //   1060: aload #25
    //   1062: aload #25
    //   1064: invokevirtual m_146908_ : ()F
    //   1067: putfield f_20884_ : F
    //   1070: aload #25
    //   1072: aload #25
    //   1074: invokevirtual m_146908_ : ()F
    //   1077: putfield f_20886_ : F
    //   1080: aload #23
    //   1082: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1085: ldc 'OWNER_UUID'
    //   1087: aload #7
    //   1089: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1092: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1095: aload #23
    //   1097: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1100: ldc_w 'friend_num2'
    //   1103: aload #7
    //   1105: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1108: ldc 'friend_num'
    //   1110: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1113: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1116: aload #23
    //   1118: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1121: ldc_w 'friend_num_worker'
    //   1124: aload #7
    //   1126: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1129: ldc 'friend_num'
    //   1131: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1134: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1137: aload #7
    //   1139: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1142: ldc_w 'TenShadowsTechnique11'
    //   1145: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1148: dconst_1
    //   1149: dcmpl
    //   1150: ifeq -> 1214
    //   1153: aload #7
    //   1155: instanceof net/minecraft/server/level/ServerPlayer
    //   1158: ifeq -> 1601
    //   1161: aload #7
    //   1163: checkcast net/minecraft/server/level/ServerPlayer
    //   1166: astore #24
    //   1168: aload #24
    //   1170: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1173: instanceof net/minecraft/server/level/ServerLevel
    //   1176: ifeq -> 1601
    //   1179: aload #24
    //   1181: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1184: aload #24
    //   1186: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1189: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1192: new net/minecraft/resources/ResourceLocation
    //   1195: dup
    //   1196: ldc_w 'jujutsucraft:skill_tiger_funeral'
    //   1199: invokespecial <init> : (Ljava/lang/String;)V
    //   1202: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1205: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1208: invokevirtual m_8193_ : ()Z
    //   1211: ifeq -> 1601
    //   1214: aload #23
    //   1216: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1219: ldc 'friend_num'
    //   1221: aload #7
    //   1223: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1226: ldc 'friend_num'
    //   1228: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1231: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1234: aload #23
    //   1236: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1239: ldc_w 'Ambush'
    //   1242: iconst_1
    //   1243: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1246: aload #23
    //   1248: instanceof net/minecraft/world/entity/LivingEntity
    //   1251: ifeq -> 1424
    //   1254: aload #23
    //   1256: checkcast net/minecraft/world/entity/LivingEntity
    //   1259: astore #25
    //   1261: aload #25
    //   1263: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1266: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1269: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1272: ifeq -> 1424
    //   1275: aload #25
    //   1277: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1280: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1283: aload #23
    //   1285: instanceof net/minecraft/world/entity/LivingEntity
    //   1288: ifeq -> 1326
    //   1291: aload #23
    //   1293: checkcast net/minecraft/world/entity/LivingEntity
    //   1296: astore #26
    //   1298: aload #26
    //   1300: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1303: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1306: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1309: ifeq -> 1326
    //   1312: aload #26
    //   1314: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1317: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1320: invokevirtual m_22115_ : ()D
    //   1323: goto -> 1327
    //   1326: dconst_0
    //   1327: aload #7
    //   1329: instanceof net/minecraft/world/entity/LivingEntity
    //   1332: ifeq -> 1370
    //   1335: aload #7
    //   1337: checkcast net/minecraft/world/entity/LivingEntity
    //   1340: astore #27
    //   1342: aload #27
    //   1344: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1347: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1350: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1353: ifeq -> 1370
    //   1356: aload #27
    //   1358: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1361: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1364: invokevirtual m_22115_ : ()D
    //   1367: goto -> 1371
    //   1370: dconst_0
    //   1371: aload #7
    //   1373: instanceof net/minecraft/world/entity/LivingEntity
    //   1376: ifeq -> 1411
    //   1379: aload #7
    //   1381: checkcast net/minecraft/world/entity/LivingEntity
    //   1384: astore #28
    //   1386: aload #28
    //   1388: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1391: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1394: ifeq -> 1411
    //   1397: aload #28
    //   1399: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1402: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1405: invokevirtual m_19564_ : ()I
    //   1408: goto -> 1412
    //   1411: iconst_0
    //   1412: iconst_3
    //   1413: imul
    //   1414: i2d
    //   1415: dadd
    //   1416: ldc2_w 0.5
    //   1419: dmul
    //   1420: dadd
    //   1421: invokevirtual m_22100_ : (D)V
    //   1424: aload #23
    //   1426: instanceof net/minecraft/world/entity/LivingEntity
    //   1429: ifeq -> 1516
    //   1432: aload #23
    //   1434: checkcast net/minecraft/world/entity/LivingEntity
    //   1437: astore #25
    //   1439: aload #25
    //   1441: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1444: invokevirtual m_5776_ : ()Z
    //   1447: ifne -> 1516
    //   1450: aload #25
    //   1452: new net/minecraft/world/effect/MobEffectInstance
    //   1455: dup
    //   1456: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1459: ldc_w 2147483647
    //   1462: aload #7
    //   1464: instanceof net/minecraft/world/entity/LivingEntity
    //   1467: ifeq -> 1502
    //   1470: aload #7
    //   1472: checkcast net/minecraft/world/entity/LivingEntity
    //   1475: astore #26
    //   1477: aload #26
    //   1479: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1482: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1485: ifeq -> 1502
    //   1488: aload #26
    //   1490: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1493: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1496: invokevirtual m_19564_ : ()I
    //   1499: goto -> 1503
    //   1502: iconst_0
    //   1503: iconst_2
    //   1504: invokestatic max : (II)I
    //   1507: iconst_0
    //   1508: iconst_0
    //   1509: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1512: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1515: pop
    //   1516: aload #23
    //   1518: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1521: ldc_w 'Player'
    //   1524: aload #7
    //   1526: instanceof net/minecraft/world/entity/player/Player
    //   1529: ifne -> 1546
    //   1532: aload #7
    //   1534: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1537: ldc_w 'Player'
    //   1540: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1543: ifeq -> 1550
    //   1546: iconst_1
    //   1547: goto -> 1551
    //   1550: iconst_0
    //   1551: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1554: aload #23
    //   1556: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1559: ldc_w 'JujutsuSorcerer'
    //   1562: aload #7
    //   1564: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1567: ldc_w 'JujutsuSorcerer'
    //   1570: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1573: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1576: aload #23
    //   1578: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1581: ldc_w 'CurseUser'
    //   1584: aload #7
    //   1586: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1589: ldc_w 'CurseUser'
    //   1592: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1595: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1598: goto -> 1617
    //   1601: aload #23
    //   1603: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1606: ldc_w 'TARGET_UUID'
    //   1609: aload #7
    //   1611: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1614: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1617: aload #7
    //   1619: instanceof net/minecraft/world/entity/player/Player
    //   1622: ifeq -> 1647
    //   1625: aload #23
    //   1627: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1630: ldc_w 'BaseCursePower'
    //   1633: aload #7
    //   1635: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1638: ldc_w 'cnt10'
    //   1641: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1644: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1647: aload #22
    //   1649: aload #23
    //   1651: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1654: pop
    //   1655: aload #7
    //   1657: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1660: ldc_w 'TenShadowsTechnique11'
    //   1663: ldc2_w -1.0
    //   1666: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1669: iconst_1
    //   1670: istore #22
    //   1672: aload #7
    //   1674: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1677: aconst_null
    //   1678: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1681: iload #22
    //   1683: aload #7
    //   1685: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1690: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1693: aload_0
    //   1694: dload_1
    //   1695: dload_3
    //   1696: dload #5
    //   1698: aload #7
    //   1700: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1703: goto -> 1735
    //   1706: aload #7
    //   1708: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1711: ldc 'cnt1'
    //   1713: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1716: ldc2_w 25.0
    //   1719: dcmpl
    //   1720: ifle -> 1735
    //   1723: aload #7
    //   1725: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1728: ldc_w 'skill'
    //   1731: dconst_0
    //   1732: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1735: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #23	-> 0
    //   #24	-> 5
    //   #25	-> 6
    //   #26	-> 9
    //   #27	-> 12
    //   #28	-> 15
    //   #29	-> 18
    //   #30	-> 21
    //   #31	-> 24
    //   #32	-> 27
    //   #33	-> 30
    //   #34	-> 52
    //   #35	-> 60
    //   #36	-> 86
    //   #38	-> 108
    //   #39	-> 123
    //   #40	-> 131
    //   #41	-> 139
    //   #42	-> 149
    //   #43	-> 160
    //   #44	-> 171
    //   #46	-> 183
    //   #47	-> 187
    //   #48	-> 197
    //   #49	-> 203
    //   #50	-> 213
    //   #51	-> 223
    //   #52	-> 233
    //   #53	-> 243
    //   #54	-> 258
    //   #55	-> 268
    //   #58	-> 278
    //   #59	-> 300
    //   #60	-> 322
    //   #62	-> 344
    //   #63	-> 348
    //   #64	-> 356
    //   #65	-> 364
    //   #66	-> 374
    //   #67	-> 384
    //   #68	-> 394
    //   #69	-> 404
    //   #70	-> 419
    //   #71	-> 429
    //   #75	-> 439
    //   #76	-> 451
    //   #77	-> 463
    //   #78	-> 475
    //   #79	-> 492
    //   #80	-> 505
    //   #81	-> 530
    //   #82	-> 575
    //   #81	-> 594
    //   #82	-> 602
    //   #83	-> 608
    //   #84	-> 639
    //   #85	-> 670
    //   #87	-> 701
    //   #88	-> 736
    //   #89	-> 756
    //   #90	-> 765
    //   #91	-> 782
    //   #92	-> 795
    //   #93	-> 825
    //   #94	-> 842
    //   #95	-> 857
    //   #97	-> 870
    //   #98	-> 883
    //   #99	-> 912
    //   #100	-> 925
    //   #101	-> 957
    //   #102	-> 962
    //   #104	-> 981
    //   #105	-> 985
    //   #106	-> 995
    //   #107	-> 1005
    //   #108	-> 1015
    //   #109	-> 1025
    //   #110	-> 1035
    //   #111	-> 1045
    //   #112	-> 1060
    //   #113	-> 1070
    //   #116	-> 1080
    //   #117	-> 1095
    //   #118	-> 1116
    //   #119	-> 1137
    //   #120	-> 1181
    //   #121	-> 1214
    //   #122	-> 1234
    //   #123	-> 1246
    //   #124	-> 1275
    //   #125	-> 1283
    //   #126	-> 1327
    //   #127	-> 1371
    //   #124	-> 1421
    //   #128	-> 1424
    //   #129	-> 1450
    //   #130	-> 1462
    //   #129	-> 1512
    //   #131	-> 1516
    //   #132	-> 1554
    //   #133	-> 1576
    //   #135	-> 1601
    //   #137	-> 1617
    //   #138	-> 1625
    //   #140	-> 1647
    //   #143	-> 1655
    //   #145	-> 1669
    //   #146	-> 1672
    //   #151	-> 1693
    //   #153	-> 1706
    //   #154	-> 1723
    //   #157	-> 1735
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   75	33	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   258	20	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   187	91	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   419	20	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   348	91	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   505	25	22	_level	Lnet/minecraft/server/level/ServerLevel;
    //   716	40	22	_livingEntity40	Lnet/minecraft/world/entity/LivingEntity;
    //   795	27	22	_level	Lnet/minecraft/server/level/ServerLevel;
    //   883	29	22	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1060	20	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   985	95	24	_ent	Lnet/minecraft/world/entity/Entity;
    //   1168	46	24	_plr61	Lnet/minecraft/server/level/ServerPlayer;
    //   1298	28	26	_livingEntity68	Lnet/minecraft/world/entity/LivingEntity;
    //   1342	28	27	_livingEntity69	Lnet/minecraft/world/entity/LivingEntity;
    //   1386	25	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1261	163	25	_livingEntity72	Lnet/minecraft/world/entity/LivingEntity;
    //   1477	25	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1439	77	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   957	698	23	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   925	730	22	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1672	21	22	_setval	Z
    //   0	1736	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1736	1	x	D
    //   0	1736	3	y	D
    //   0	1736	5	z	D
    //   0	1736	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1727	8	logic_a	Z
    //   12	1724	9	logic_b	Z
    //   15	1721	10	x_pos	D
    //   18	1718	12	y_pos	D
    //   21	1715	14	z_pos	D
    //   24	1712	16	yaw	D
    //   27	1709	18	picth	D
    //   30	1706	20	NUM_SUM	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SummonTigerFuneralProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */