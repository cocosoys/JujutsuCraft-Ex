package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SummonRoundDeerProcedure {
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
    //   762: goto -> 1729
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
    //   822: goto -> 1729
    //   825: aload #7
    //   827: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   830: ldc 'cnt1'
    //   832: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   835: ldc2_w 15.0
    //   838: dcmpl
    //   839: ifne -> 1700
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
    //   874: ifeq -> 906
    //   877: aload_0
    //   878: checkcast net/minecraft/server/level/ServerLevel
    //   881: astore #22
    //   883: aload #22
    //   885: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   888: dload #10
    //   890: dload #12
    //   892: dload #14
    //   894: bipush #50
    //   896: dconst_1
    //   897: dconst_1
    //   898: dconst_1
    //   899: ldc2_w 0.25
    //   902: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   905: pop
    //   906: aload_0
    //   907: instanceof net/minecraft/server/level/ServerLevel
    //   910: ifeq -> 1649
    //   913: aload_0
    //   914: checkcast net/minecraft/server/level/ServerLevel
    //   917: astore #22
    //   919: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ROUND_DEER : Lnet/minecraftforge/registries/RegistryObject;
    //   922: invokevirtual get : ()Ljava/lang/Object;
    //   925: checkcast net/minecraft/world/entity/EntityType
    //   928: aload #22
    //   930: aconst_null
    //   931: aconst_null
    //   932: dload #10
    //   934: dload #12
    //   936: dload #14
    //   938: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   941: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   944: iconst_0
    //   945: iconst_0
    //   946: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   949: astore #23
    //   951: aload #23
    //   953: ifnull -> 1649
    //   956: aload #23
    //   958: aload_0
    //   959: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   964: invokeinterface m_188501_ : ()F
    //   969: ldc 360.0
    //   971: fmul
    //   972: invokevirtual m_146922_ : (F)V
    //   975: aload #23
    //   977: astore #24
    //   979: aload #24
    //   981: aload #7
    //   983: invokevirtual m_146908_ : ()F
    //   986: invokevirtual m_146922_ : (F)V
    //   989: aload #24
    //   991: aload #7
    //   993: invokevirtual m_146909_ : ()F
    //   996: invokevirtual m_146926_ : (F)V
    //   999: aload #24
    //   1001: aload #24
    //   1003: invokevirtual m_146908_ : ()F
    //   1006: invokevirtual m_5618_ : (F)V
    //   1009: aload #24
    //   1011: aload #24
    //   1013: invokevirtual m_146908_ : ()F
    //   1016: invokevirtual m_5616_ : (F)V
    //   1019: aload #24
    //   1021: aload #24
    //   1023: invokevirtual m_146908_ : ()F
    //   1026: putfield f_19859_ : F
    //   1029: aload #24
    //   1031: aload #24
    //   1033: invokevirtual m_146909_ : ()F
    //   1036: putfield f_19860_ : F
    //   1039: aload #24
    //   1041: instanceof net/minecraft/world/entity/LivingEntity
    //   1044: ifeq -> 1074
    //   1047: aload #24
    //   1049: checkcast net/minecraft/world/entity/LivingEntity
    //   1052: astore #25
    //   1054: aload #25
    //   1056: aload #25
    //   1058: invokevirtual m_146908_ : ()F
    //   1061: putfield f_20884_ : F
    //   1064: aload #25
    //   1066: aload #25
    //   1068: invokevirtual m_146908_ : ()F
    //   1071: putfield f_20886_ : F
    //   1074: aload #23
    //   1076: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1079: ldc 'OWNER_UUID'
    //   1081: aload #7
    //   1083: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1086: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1089: aload #23
    //   1091: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1094: ldc_w 'friend_num2'
    //   1097: aload #7
    //   1099: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1102: ldc 'friend_num'
    //   1104: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1107: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1110: aload #23
    //   1112: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1115: ldc_w 'friend_num_worker'
    //   1118: aload #7
    //   1120: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1123: ldc 'friend_num'
    //   1125: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1128: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1131: aload #7
    //   1133: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1136: ldc_w 'TenShadowsTechnique9'
    //   1139: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1142: dconst_1
    //   1143: dcmpl
    //   1144: ifeq -> 1208
    //   1147: aload #7
    //   1149: instanceof net/minecraft/server/level/ServerPlayer
    //   1152: ifeq -> 1595
    //   1155: aload #7
    //   1157: checkcast net/minecraft/server/level/ServerPlayer
    //   1160: astore #24
    //   1162: aload #24
    //   1164: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1167: instanceof net/minecraft/server/level/ServerLevel
    //   1170: ifeq -> 1595
    //   1173: aload #24
    //   1175: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1178: aload #24
    //   1180: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1183: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1186: new net/minecraft/resources/ResourceLocation
    //   1189: dup
    //   1190: ldc_w 'jujutsucraft:skill_round_deer'
    //   1193: invokespecial <init> : (Ljava/lang/String;)V
    //   1196: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1199: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1202: invokevirtual m_8193_ : ()Z
    //   1205: ifeq -> 1595
    //   1208: aload #23
    //   1210: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1213: ldc 'friend_num'
    //   1215: aload #7
    //   1217: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1220: ldc 'friend_num'
    //   1222: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1225: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1228: aload #23
    //   1230: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1233: ldc_w 'Ambush'
    //   1236: iconst_1
    //   1237: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1240: aload #23
    //   1242: instanceof net/minecraft/world/entity/LivingEntity
    //   1245: ifeq -> 1418
    //   1248: aload #23
    //   1250: checkcast net/minecraft/world/entity/LivingEntity
    //   1253: astore #25
    //   1255: aload #25
    //   1257: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1260: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1263: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1266: ifeq -> 1418
    //   1269: aload #25
    //   1271: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1274: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1277: aload #23
    //   1279: instanceof net/minecraft/world/entity/LivingEntity
    //   1282: ifeq -> 1320
    //   1285: aload #23
    //   1287: checkcast net/minecraft/world/entity/LivingEntity
    //   1290: astore #26
    //   1292: aload #26
    //   1294: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1297: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1300: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1303: ifeq -> 1320
    //   1306: aload #26
    //   1308: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1311: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1314: invokevirtual m_22115_ : ()D
    //   1317: goto -> 1321
    //   1320: dconst_0
    //   1321: aload #7
    //   1323: instanceof net/minecraft/world/entity/LivingEntity
    //   1326: ifeq -> 1364
    //   1329: aload #7
    //   1331: checkcast net/minecraft/world/entity/LivingEntity
    //   1334: astore #27
    //   1336: aload #27
    //   1338: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1341: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1344: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1347: ifeq -> 1364
    //   1350: aload #27
    //   1352: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1355: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1358: invokevirtual m_22115_ : ()D
    //   1361: goto -> 1365
    //   1364: dconst_0
    //   1365: aload #7
    //   1367: instanceof net/minecraft/world/entity/LivingEntity
    //   1370: ifeq -> 1405
    //   1373: aload #7
    //   1375: checkcast net/minecraft/world/entity/LivingEntity
    //   1378: astore #28
    //   1380: aload #28
    //   1382: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1385: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1388: ifeq -> 1405
    //   1391: aload #28
    //   1393: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1396: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1399: invokevirtual m_19564_ : ()I
    //   1402: goto -> 1406
    //   1405: iconst_0
    //   1406: iconst_3
    //   1407: imul
    //   1408: i2d
    //   1409: dadd
    //   1410: ldc2_w 0.5
    //   1413: dmul
    //   1414: dadd
    //   1415: invokevirtual m_22100_ : (D)V
    //   1418: aload #23
    //   1420: instanceof net/minecraft/world/entity/LivingEntity
    //   1423: ifeq -> 1510
    //   1426: aload #23
    //   1428: checkcast net/minecraft/world/entity/LivingEntity
    //   1431: astore #25
    //   1433: aload #25
    //   1435: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1438: invokevirtual m_5776_ : ()Z
    //   1441: ifne -> 1510
    //   1444: aload #25
    //   1446: new net/minecraft/world/effect/MobEffectInstance
    //   1449: dup
    //   1450: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1453: ldc_w 2147483647
    //   1456: aload #7
    //   1458: instanceof net/minecraft/world/entity/LivingEntity
    //   1461: ifeq -> 1496
    //   1464: aload #7
    //   1466: checkcast net/minecraft/world/entity/LivingEntity
    //   1469: astore #26
    //   1471: aload #26
    //   1473: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1476: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1479: ifeq -> 1496
    //   1482: aload #26
    //   1484: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1487: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1490: invokevirtual m_19564_ : ()I
    //   1493: goto -> 1497
    //   1496: iconst_0
    //   1497: iconst_2
    //   1498: invokestatic max : (II)I
    //   1501: iconst_0
    //   1502: iconst_0
    //   1503: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1506: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1509: pop
    //   1510: aload #23
    //   1512: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1515: ldc_w 'Player'
    //   1518: aload #7
    //   1520: instanceof net/minecraft/world/entity/player/Player
    //   1523: ifne -> 1540
    //   1526: aload #7
    //   1528: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1531: ldc_w 'Player'
    //   1534: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1537: ifeq -> 1544
    //   1540: iconst_1
    //   1541: goto -> 1545
    //   1544: iconst_0
    //   1545: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1548: aload #23
    //   1550: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1553: ldc_w 'JujutsuSorcerer'
    //   1556: aload #7
    //   1558: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1561: ldc_w 'JujutsuSorcerer'
    //   1564: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1567: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1570: aload #23
    //   1572: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1575: ldc_w 'CurseUser'
    //   1578: aload #7
    //   1580: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1583: ldc_w 'CurseUser'
    //   1586: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1589: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1592: goto -> 1611
    //   1595: aload #23
    //   1597: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1600: ldc_w 'TARGET_UUID'
    //   1603: aload #7
    //   1605: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1608: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1611: aload #7
    //   1613: instanceof net/minecraft/world/entity/player/Player
    //   1616: ifeq -> 1641
    //   1619: aload #23
    //   1621: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1624: ldc_w 'BaseCursePower'
    //   1627: aload #7
    //   1629: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1632: ldc_w 'cnt10'
    //   1635: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1638: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1641: aload #22
    //   1643: aload #23
    //   1645: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1648: pop
    //   1649: aload #7
    //   1651: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1654: ldc_w 'TenShadowsTechnique9'
    //   1657: ldc2_w -1.0
    //   1660: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1663: iconst_1
    //   1664: istore #22
    //   1666: aload #7
    //   1668: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1671: aconst_null
    //   1672: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1675: iload #22
    //   1677: aload #7
    //   1679: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1684: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1687: aload_0
    //   1688: dload_1
    //   1689: dload_3
    //   1690: dload #5
    //   1692: aload #7
    //   1694: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1697: goto -> 1729
    //   1700: aload #7
    //   1702: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1705: ldc 'cnt1'
    //   1707: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1710: ldc2_w 25.0
    //   1713: dcmpl
    //   1714: ifle -> 1729
    //   1717: aload #7
    //   1719: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1722: ldc_w 'skill'
    //   1725: dconst_0
    //   1726: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1729: return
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
    //   #99	-> 906
    //   #100	-> 919
    //   #101	-> 951
    //   #102	-> 956
    //   #104	-> 975
    //   #105	-> 979
    //   #106	-> 989
    //   #107	-> 999
    //   #108	-> 1009
    //   #109	-> 1019
    //   #110	-> 1029
    //   #111	-> 1039
    //   #112	-> 1054
    //   #113	-> 1064
    //   #116	-> 1074
    //   #117	-> 1089
    //   #118	-> 1110
    //   #119	-> 1131
    //   #120	-> 1175
    //   #121	-> 1208
    //   #122	-> 1228
    //   #123	-> 1240
    //   #124	-> 1269
    //   #125	-> 1277
    //   #126	-> 1321
    //   #127	-> 1365
    //   #124	-> 1415
    //   #128	-> 1418
    //   #129	-> 1444
    //   #130	-> 1456
    //   #129	-> 1506
    //   #131	-> 1510
    //   #132	-> 1548
    //   #133	-> 1570
    //   #135	-> 1595
    //   #137	-> 1611
    //   #138	-> 1619
    //   #140	-> 1641
    //   #143	-> 1649
    //   #145	-> 1663
    //   #146	-> 1666
    //   #151	-> 1687
    //   #153	-> 1700
    //   #154	-> 1717
    //   #157	-> 1729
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
    //   883	23	22	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1054	20	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   979	95	24	_ent	Lnet/minecraft/world/entity/Entity;
    //   1162	46	24	_plr61	Lnet/minecraft/server/level/ServerPlayer;
    //   1292	28	26	_livingEntity68	Lnet/minecraft/world/entity/LivingEntity;
    //   1336	28	27	_livingEntity69	Lnet/minecraft/world/entity/LivingEntity;
    //   1380	25	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1255	163	25	_livingEntity72	Lnet/minecraft/world/entity/LivingEntity;
    //   1471	25	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1433	77	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   951	698	23	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   919	730	22	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1666	21	22	_setval	Z
    //   0	1730	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1730	1	x	D
    //   0	1730	3	y	D
    //   0	1730	5	z	D
    //   0	1730	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1721	8	logic_a	Z
    //   12	1718	9	logic_b	Z
    //   15	1715	10	x_pos	D
    //   18	1712	12	y_pos	D
    //   21	1709	14	z_pos	D
    //   24	1706	16	yaw	D
    //   27	1703	18	picth	D
    //   30	1700	20	NUM_SUM	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SummonRoundDeerProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */