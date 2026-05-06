package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIRika3Procedure {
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
    //   27: dconst_0
    //   28: dstore #21
    //   30: dconst_0
    //   31: dstore #23
    //   33: dconst_0
    //   34: dstore #25
    //   36: aconst_null
    //   37: astore #27
    //   39: aconst_null
    //   40: astore #28
    //   42: aload #7
    //   44: instanceof net/mcreator/jujutsucraft/entity/RikaEntity
    //   47: ifeq -> 57
    //   50: aload #7
    //   52: ldc 'pure_love'
    //   54: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   57: aload #7
    //   59: instanceof net/mcreator/jujutsucraft/entity/Rika2Entity
    //   62: ifeq -> 72
    //   65: aload #7
    //   67: ldc 'pure_love'
    //   69: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   72: aload #7
    //   74: instanceof net/minecraft/world/entity/Mob
    //   77: ifeq -> 95
    //   80: aload #7
    //   82: checkcast net/minecraft/world/entity/Mob
    //   85: astore #29
    //   87: aload #29
    //   89: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   92: goto -> 96
    //   95: aconst_null
    //   96: astore #28
    //   98: aload #28
    //   100: instanceof net/minecraft/world/entity/LivingEntity
    //   103: ifeq -> 149
    //   106: aload #28
    //   108: invokevirtual m_20185_ : ()D
    //   111: dstore #17
    //   113: aload #28
    //   115: invokevirtual m_20186_ : ()D
    //   118: aload #28
    //   120: invokevirtual m_20206_ : ()F
    //   123: f2d
    //   124: ldc2_w 0.75
    //   127: dmul
    //   128: dadd
    //   129: dstore #15
    //   131: aload #28
    //   133: invokevirtual m_20189_ : ()D
    //   136: dstore #11
    //   138: dload #17
    //   140: dload #15
    //   142: dload #11
    //   144: aload #7
    //   146: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   149: aload #7
    //   151: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   154: ldc 'friend_num'
    //   156: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   159: dconst_0
    //   160: dcmpl
    //   161: ifeq -> 431
    //   164: aload_0
    //   165: aload #7
    //   167: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   170: ifeq -> 431
    //   173: aload_0
    //   174: aload #7
    //   176: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   179: ldc 'OWNER_UUID'
    //   181: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   184: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   187: astore #27
    //   189: aload #7
    //   191: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   194: ldc 'friend_num'
    //   196: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   199: aload #27
    //   201: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   204: ldc 'friend_num'
    //   206: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   209: dcmpl
    //   210: ifne -> 431
    //   213: aload #27
    //   215: instanceof net/minecraft/world/entity/Mob
    //   218: ifeq -> 236
    //   221: aload #27
    //   223: checkcast net/minecraft/world/entity/Mob
    //   226: astore #29
    //   228: aload #29
    //   230: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   233: goto -> 237
    //   236: aconst_null
    //   237: astore #28
    //   239: aload #28
    //   241: instanceof net/minecraft/world/entity/LivingEntity
    //   244: ifeq -> 293
    //   247: aload #28
    //   249: invokevirtual m_20185_ : ()D
    //   252: dstore #17
    //   254: aload #28
    //   256: invokevirtual m_20186_ : ()D
    //   259: aload #28
    //   261: invokevirtual m_20206_ : ()F
    //   264: f2d
    //   265: ldc2_w 0.75
    //   268: dmul
    //   269: dadd
    //   270: dstore #15
    //   272: aload #28
    //   274: invokevirtual m_20189_ : ()D
    //   277: dstore #11
    //   279: dload #17
    //   281: dload #15
    //   283: dload #11
    //   285: aload #7
    //   287: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   290: goto -> 392
    //   293: aload #7
    //   295: astore #29
    //   297: aload #29
    //   299: aload #27
    //   301: invokevirtual m_146908_ : ()F
    //   304: invokevirtual m_146922_ : (F)V
    //   307: aload #29
    //   309: aload #27
    //   311: invokevirtual m_146909_ : ()F
    //   314: invokevirtual m_146926_ : (F)V
    //   317: aload #29
    //   319: aload #29
    //   321: invokevirtual m_146908_ : ()F
    //   324: invokevirtual m_5618_ : (F)V
    //   327: aload #29
    //   329: aload #29
    //   331: invokevirtual m_146908_ : ()F
    //   334: invokevirtual m_5616_ : (F)V
    //   337: aload #29
    //   339: aload #29
    //   341: invokevirtual m_146908_ : ()F
    //   344: putfield f_19859_ : F
    //   347: aload #29
    //   349: aload #29
    //   351: invokevirtual m_146909_ : ()F
    //   354: putfield f_19860_ : F
    //   357: aload #29
    //   359: instanceof net/minecraft/world/entity/LivingEntity
    //   362: ifeq -> 392
    //   365: aload #29
    //   367: checkcast net/minecraft/world/entity/LivingEntity
    //   370: astore #30
    //   372: aload #30
    //   374: aload #30
    //   376: invokevirtual m_146908_ : ()F
    //   379: putfield f_20884_ : F
    //   382: aload #30
    //   384: aload #30
    //   386: invokevirtual m_146908_ : ()F
    //   389: putfield f_20886_ : F
    //   392: aload #27
    //   394: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   397: ldc 'PRESS_Z'
    //   399: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   402: ifeq -> 431
    //   405: aload #7
    //   407: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   410: ldc 'cnt1'
    //   412: aload #7
    //   414: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   417: ldc 'cnt1'
    //   419: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   422: ldc2_w 78.0
    //   425: invokestatic min : (DD)D
    //   428: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   431: aload #7
    //   433: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   436: ldc 'cnt1'
    //   438: aload #7
    //   440: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   443: ldc 'cnt1'
    //   445: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   448: dconst_1
    //   449: dadd
    //   450: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   453: aload #7
    //   455: instanceof net/minecraft/world/entity/LivingEntity
    //   458: ifeq -> 501
    //   461: aload #7
    //   463: checkcast net/minecraft/world/entity/LivingEntity
    //   466: astore #29
    //   468: aload #29
    //   470: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   473: invokevirtual m_5776_ : ()Z
    //   476: ifne -> 501
    //   479: aload #29
    //   481: new net/minecraft/world/effect/MobEffectInstance
    //   484: dup
    //   485: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   488: bipush #10
    //   490: bipush #20
    //   492: iconst_0
    //   493: iconst_0
    //   494: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   497: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   500: pop
    //   501: aload #7
    //   503: invokevirtual m_146908_ : ()F
    //   506: ldc 90.0
    //   508: fadd
    //   509: f2d
    //   510: invokestatic toRadians : (D)D
    //   513: dstore #23
    //   515: aload #7
    //   517: invokevirtual m_146909_ : ()F
    //   520: f2d
    //   521: invokestatic toRadians : (D)D
    //   524: dstore #21
    //   526: ldc 3.0
    //   528: aload #7
    //   530: invokevirtual m_20205_ : ()F
    //   533: fadd
    //   534: f2d
    //   535: dstore #25
    //   537: aload #7
    //   539: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   542: ldc 'x_pos'
    //   544: aload #7
    //   546: invokevirtual m_20185_ : ()D
    //   549: dload #23
    //   551: invokestatic cos : (D)D
    //   554: dload #21
    //   556: invokestatic cos : (D)D
    //   559: dmul
    //   560: dload #25
    //   562: dmul
    //   563: dadd
    //   564: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   567: aload #7
    //   569: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   572: ldc 'y_pos'
    //   574: aload #7
    //   576: invokevirtual m_20186_ : ()D
    //   579: aload #7
    //   581: invokevirtual m_20206_ : ()F
    //   584: f2d
    //   585: ldc2_w 0.5
    //   588: dmul
    //   589: dadd
    //   590: dload #21
    //   592: invokestatic sin : (D)D
    //   595: ldc2_w -1.0
    //   598: dmul
    //   599: dload #25
    //   601: dmul
    //   602: dadd
    //   603: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   606: aload #7
    //   608: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   611: ldc 'z_pos'
    //   613: aload #7
    //   615: invokevirtual m_20189_ : ()D
    //   618: dload #23
    //   620: invokestatic sin : (D)D
    //   623: dload #21
    //   625: invokestatic cos : (D)D
    //   628: dmul
    //   629: dload #25
    //   631: dmul
    //   632: dadd
    //   633: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   636: aload #7
    //   638: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   641: ldc 'x_pos'
    //   643: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   646: dstore #17
    //   648: aload #7
    //   650: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   653: ldc 'y_pos'
    //   655: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   658: dstore #15
    //   660: aload #7
    //   662: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   665: ldc 'z_pos'
    //   667: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   670: dstore #11
    //   672: aload #7
    //   674: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   677: ldc 'cnt1'
    //   679: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   682: dconst_1
    //   683: dcmpl
    //   684: ifne -> 1450
    //   687: aload #7
    //   689: instanceof net/minecraft/world/entity/LivingEntity
    //   692: ifeq -> 740
    //   695: aload #7
    //   697: checkcast net/minecraft/world/entity/LivingEntity
    //   700: astore #29
    //   702: aload #29
    //   704: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   707: invokevirtual m_5776_ : ()Z
    //   710: ifne -> 740
    //   713: aload #29
    //   715: new net/minecraft/world/effect/MobEffectInstance
    //   718: dup
    //   719: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   722: invokevirtual get : ()Ljava/lang/Object;
    //   725: checkcast net/minecraft/world/effect/MobEffect
    //   728: bipush #100
    //   730: iconst_0
    //   731: iconst_0
    //   732: iconst_0
    //   733: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   736: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   739: pop
    //   740: aload_0
    //   741: instanceof net/minecraft/world/level/Level
    //   744: ifeq -> 837
    //   747: aload_0
    //   748: checkcast net/minecraft/world/level/Level
    //   751: astore #29
    //   753: aload #29
    //   755: invokevirtual m_5776_ : ()Z
    //   758: ifne -> 802
    //   761: aload #29
    //   763: aconst_null
    //   764: dload_1
    //   765: dload_3
    //   766: dload #5
    //   768: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   771: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   774: new net/minecraft/resources/ResourceLocation
    //   777: dup
    //   778: ldc 'jujutsucraft:electric_shock'
    //   780: invokespecial <init> : (Ljava/lang/String;)V
    //   783: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   788: checkcast net/minecraft/sounds/SoundEvent
    //   791: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   794: fconst_1
    //   795: fconst_1
    //   796: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   799: goto -> 837
    //   802: aload #29
    //   804: dload_1
    //   805: dload_3
    //   806: dload #5
    //   808: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   811: new net/minecraft/resources/ResourceLocation
    //   814: dup
    //   815: ldc 'jujutsucraft:electric_shock'
    //   817: invokespecial <init> : (Ljava/lang/String;)V
    //   820: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   825: checkcast net/minecraft/sounds/SoundEvent
    //   828: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   831: fconst_1
    //   832: fconst_1
    //   833: iconst_0
    //   834: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   837: aload #7
    //   839: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   842: ldc 'friend_num'
    //   844: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   847: dconst_0
    //   848: dcmpl
    //   849: ifeq -> 1058
    //   852: aload_0
    //   853: aload #7
    //   855: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   858: ifeq -> 1058
    //   861: aload_0
    //   862: aload #7
    //   864: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   867: ldc 'OWNER_UUID'
    //   869: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   872: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   875: astore #27
    //   877: aload #7
    //   879: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   882: ldc 'friend_num'
    //   884: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   887: aload #27
    //   889: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   892: ldc 'friend_num'
    //   894: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   897: dcmpl
    //   898: ifne -> 1058
    //   901: aload #27
    //   903: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   906: ldc 'NameRanged'
    //   908: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   911: dconst_0
    //   912: dcmpl
    //   913: ifne -> 929
    //   916: aload #27
    //   918: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   921: ldc 'NameRanged'
    //   923: invokestatic random : ()D
    //   926: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   929: aload #7
    //   931: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   934: ldc 'NameRanged'
    //   936: aload #27
    //   938: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   941: ldc 'NameRanged'
    //   943: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   946: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   949: aload #27
    //   951: instanceof net/minecraft/world/entity/LivingEntity
    //   954: ifeq -> 1002
    //   957: aload #27
    //   959: checkcast net/minecraft/world/entity/LivingEntity
    //   962: astore #29
    //   964: aload #29
    //   966: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   969: invokevirtual m_5776_ : ()Z
    //   972: ifne -> 1002
    //   975: aload #29
    //   977: new net/minecraft/world/effect/MobEffectInstance
    //   980: dup
    //   981: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   984: invokevirtual get : ()Ljava/lang/Object;
    //   987: checkcast net/minecraft/world/effect/MobEffect
    //   990: bipush #100
    //   992: iconst_0
    //   993: iconst_0
    //   994: iconst_0
    //   995: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   998: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1001: pop
    //   1002: aload #27
    //   1004: instanceof net/minecraft/world/entity/player/Player
    //   1007: ifne -> 1058
    //   1010: aload #27
    //   1012: instanceof net/minecraft/world/entity/LivingEntity
    //   1015: ifeq -> 1058
    //   1018: aload #27
    //   1020: checkcast net/minecraft/world/entity/LivingEntity
    //   1023: astore #29
    //   1025: aload #29
    //   1027: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1030: invokevirtual m_5776_ : ()Z
    //   1033: ifne -> 1058
    //   1036: aload #29
    //   1038: new net/minecraft/world/effect/MobEffectInstance
    //   1041: dup
    //   1042: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1045: bipush #100
    //   1047: bipush #9
    //   1049: iconst_0
    //   1050: iconst_0
    //   1051: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1054: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1057: pop
    //   1058: sipush #400
    //   1061: aload #7
    //   1063: instanceof net/minecraft/world/entity/LivingEntity
    //   1066: ifeq -> 1101
    //   1069: aload #7
    //   1071: checkcast net/minecraft/world/entity/LivingEntity
    //   1074: astore #29
    //   1076: aload #29
    //   1078: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1081: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1084: ifeq -> 1101
    //   1087: aload #29
    //   1089: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1092: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1095: invokevirtual m_19564_ : ()I
    //   1098: goto -> 1102
    //   1101: iconst_0
    //   1102: bipush #40
    //   1104: imul
    //   1105: iadd
    //   1106: i2d
    //   1107: dstore #19
    //   1109: aload_0
    //   1110: instanceof net/minecraft/server/level/ServerLevel
    //   1113: ifeq -> 1447
    //   1116: aload_0
    //   1117: checkcast net/minecraft/server/level/ServerLevel
    //   1120: astore #29
    //   1122: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.PURE_LOVE_CANNON : Lnet/minecraftforge/registries/RegistryObject;
    //   1125: invokevirtual get : ()Ljava/lang/Object;
    //   1128: checkcast net/minecraft/world/entity/EntityType
    //   1131: aload #29
    //   1133: aconst_null
    //   1134: aconst_null
    //   1135: dload #17
    //   1137: dload #15
    //   1139: dload #11
    //   1141: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1144: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1147: iconst_0
    //   1148: iconst_0
    //   1149: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1152: astore #30
    //   1154: aload #30
    //   1156: ifnull -> 1447
    //   1159: aload #30
    //   1161: aload_0
    //   1162: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1167: invokeinterface m_188501_ : ()F
    //   1172: ldc_w 360.0
    //   1175: fmul
    //   1176: invokevirtual m_146922_ : (F)V
    //   1179: aload #7
    //   1181: aload #30
    //   1183: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1186: aload #30
    //   1188: astore #31
    //   1190: aload #31
    //   1192: aload #7
    //   1194: invokevirtual m_146908_ : ()F
    //   1197: invokevirtual m_146922_ : (F)V
    //   1200: aload #31
    //   1202: aload #7
    //   1204: invokevirtual m_146909_ : ()F
    //   1207: invokevirtual m_146926_ : (F)V
    //   1210: aload #31
    //   1212: aload #31
    //   1214: invokevirtual m_146908_ : ()F
    //   1217: invokevirtual m_5618_ : (F)V
    //   1220: aload #31
    //   1222: aload #31
    //   1224: invokevirtual m_146908_ : ()F
    //   1227: invokevirtual m_5616_ : (F)V
    //   1230: aload #31
    //   1232: aload #31
    //   1234: invokevirtual m_146908_ : ()F
    //   1237: putfield f_19859_ : F
    //   1240: aload #31
    //   1242: aload #31
    //   1244: invokevirtual m_146909_ : ()F
    //   1247: putfield f_19860_ : F
    //   1250: aload #31
    //   1252: instanceof net/minecraft/world/entity/LivingEntity
    //   1255: ifeq -> 1285
    //   1258: aload #31
    //   1260: checkcast net/minecraft/world/entity/LivingEntity
    //   1263: astore #32
    //   1265: aload #32
    //   1267: aload #32
    //   1269: invokevirtual m_146908_ : ()F
    //   1272: putfield f_20884_ : F
    //   1275: aload #32
    //   1277: aload #32
    //   1279: invokevirtual m_146908_ : ()F
    //   1282: putfield f_20886_ : F
    //   1285: aload #30
    //   1287: instanceof net/minecraft/world/entity/LivingEntity
    //   1290: ifeq -> 1352
    //   1293: aload #30
    //   1295: checkcast net/minecraft/world/entity/LivingEntity
    //   1298: astore #31
    //   1300: aload #31
    //   1302: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1305: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1308: invokevirtual get : ()Ljava/lang/Object;
    //   1311: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1314: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1317: ifeq -> 1352
    //   1320: aload #31
    //   1322: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1325: invokevirtual get : ()Ljava/lang/Object;
    //   1328: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1331: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1334: ldc2_w 4.0
    //   1337: aload #7
    //   1339: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1342: dmul
    //   1343: ldc2_w 0.25
    //   1346: invokestatic max : (DD)D
    //   1349: invokevirtual m_22100_ : (D)V
    //   1352: aload #30
    //   1354: instanceof net/minecraft/world/entity/LivingEntity
    //   1357: ifeq -> 1394
    //   1360: aload #30
    //   1362: checkcast net/minecraft/world/entity/LivingEntity
    //   1365: astore #31
    //   1367: aload #31
    //   1369: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1372: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1375: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1378: ifeq -> 1394
    //   1381: aload #31
    //   1383: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1386: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1389: dload #19
    //   1391: invokevirtual m_22100_ : (D)V
    //   1394: aload #30
    //   1396: instanceof net/minecraft/world/entity/LivingEntity
    //   1399: ifeq -> 1417
    //   1402: aload #30
    //   1404: checkcast net/minecraft/world/entity/LivingEntity
    //   1407: astore #31
    //   1409: aload #31
    //   1411: dload #19
    //   1413: d2f
    //   1414: invokevirtual m_21153_ : (F)V
    //   1417: aload #30
    //   1419: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1422: ldc_w 'cnt6'
    //   1425: aload #7
    //   1427: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1430: ldc_w 'cnt6'
    //   1433: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1436: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1439: aload #29
    //   1441: aload #30
    //   1443: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1446: pop
    //   1447: goto -> 1643
    //   1450: aload #7
    //   1452: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1455: ldc 'cnt1'
    //   1457: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1460: ldc2_w 80.0
    //   1463: dcmpg
    //   1464: ifge -> 1643
    //   1467: invokestatic random : ()D
    //   1470: ldc2_w 0.05
    //   1473: dcmpg
    //   1474: ifge -> 1574
    //   1477: aload_0
    //   1478: instanceof net/minecraft/world/level/Level
    //   1481: ifeq -> 1574
    //   1484: aload_0
    //   1485: checkcast net/minecraft/world/level/Level
    //   1488: astore #29
    //   1490: aload #29
    //   1492: invokevirtual m_5776_ : ()Z
    //   1495: ifne -> 1539
    //   1498: aload #29
    //   1500: aconst_null
    //   1501: dload_1
    //   1502: dload_3
    //   1503: dload #5
    //   1505: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1508: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1511: new net/minecraft/resources/ResourceLocation
    //   1514: dup
    //   1515: ldc 'jujutsucraft:electric_shock'
    //   1517: invokespecial <init> : (Ljava/lang/String;)V
    //   1520: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1525: checkcast net/minecraft/sounds/SoundEvent
    //   1528: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1531: fconst_1
    //   1532: fconst_1
    //   1533: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1536: goto -> 1574
    //   1539: aload #29
    //   1541: dload_1
    //   1542: dload_3
    //   1543: dload #5
    //   1545: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1548: new net/minecraft/resources/ResourceLocation
    //   1551: dup
    //   1552: ldc 'jujutsucraft:electric_shock'
    //   1554: invokespecial <init> : (Ljava/lang/String;)V
    //   1557: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1562: checkcast net/minecraft/sounds/SoundEvent
    //   1565: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1568: fconst_1
    //   1569: fconst_1
    //   1570: iconst_0
    //   1571: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1574: aload #7
    //   1576: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1579: ldc_w 'x_power'
    //   1582: aload #7
    //   1584: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1587: getfield f_82479_ : D
    //   1590: ldc2_w 3.0
    //   1593: dmul
    //   1594: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1597: aload #7
    //   1599: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1602: ldc_w 'y_power'
    //   1605: aload #7
    //   1607: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1610: getfield f_82480_ : D
    //   1613: ldc2_w 3.0
    //   1616: dmul
    //   1617: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1620: aload #7
    //   1622: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1625: ldc_w 'z_power'
    //   1628: aload #7
    //   1630: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1633: getfield f_82481_ : D
    //   1636: ldc2_w 3.0
    //   1639: dmul
    //   1640: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1643: aload #7
    //   1645: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1648: ldc 'cnt1'
    //   1650: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1653: ldc2_w 100.0
    //   1656: dcmpl
    //   1657: ifle -> 1700
    //   1660: aload #7
    //   1662: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1665: ldc_w 'friend_num_worker'
    //   1668: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1671: dconst_0
    //   1672: dcmpl
    //   1673: ifeq -> 1688
    //   1676: aload #7
    //   1678: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1681: ldc_w 'despawn_flag'
    //   1684: dconst_1
    //   1685: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1688: aload #7
    //   1690: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1693: ldc_w 'skill'
    //   1696: dconst_0
    //   1697: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1700: return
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
    //   #39	-> 33
    //   #40	-> 36
    //   #41	-> 39
    //   #42	-> 42
    //   #43	-> 50
    //   #45	-> 57
    //   #46	-> 65
    //   #48	-> 72
    //   #49	-> 98
    //   #50	-> 106
    //   #51	-> 113
    //   #52	-> 131
    //   #53	-> 138
    //   #55	-> 149
    //   #56	-> 164
    //   #57	-> 173
    //   #58	-> 189
    //   #59	-> 213
    //   #60	-> 239
    //   #61	-> 247
    //   #62	-> 254
    //   #63	-> 272
    //   #64	-> 279
    //   #67	-> 293
    //   #68	-> 297
    //   #69	-> 307
    //   #70	-> 317
    //   #71	-> 327
    //   #72	-> 337
    //   #73	-> 347
    //   #74	-> 357
    //   #75	-> 372
    //   #76	-> 382
    //   #80	-> 392
    //   #81	-> 405
    //   #86	-> 431
    //   #87	-> 453
    //   #88	-> 479
    //   #89	-> 501
    //   #90	-> 515
    //   #91	-> 526
    //   #92	-> 537
    //   #93	-> 567
    //   #94	-> 606
    //   #95	-> 636
    //   #96	-> 648
    //   #97	-> 660
    //   #98	-> 672
    //   #99	-> 687
    //   #100	-> 713
    //   #101	-> 740
    //   #102	-> 753
    //   #103	-> 761
    //   #105	-> 802
    //   #108	-> 837
    //   #109	-> 852
    //   #110	-> 861
    //   #111	-> 877
    //   #112	-> 901
    //   #113	-> 916
    //   #115	-> 929
    //   #116	-> 949
    //   #117	-> 975
    //   #118	-> 1002
    //   #119	-> 1010
    //   #120	-> 1036
    //   #125	-> 1058
    //   #126	-> 1109
    //   #127	-> 1122
    //   #128	-> 1154
    //   #129	-> 1159
    //   #130	-> 1179
    //   #132	-> 1186
    //   #133	-> 1190
    //   #134	-> 1200
    //   #135	-> 1210
    //   #136	-> 1220
    //   #137	-> 1230
    //   #138	-> 1240
    //   #139	-> 1250
    //   #140	-> 1265
    //   #141	-> 1275
    //   #144	-> 1285
    //   #145	-> 1320
    //   #146	-> 1352
    //   #147	-> 1381
    //   #148	-> 1394
    //   #149	-> 1409
    //   #150	-> 1417
    //   #151	-> 1439
    //   #153	-> 1447
    //   #154	-> 1450
    //   #155	-> 1467
    //   #156	-> 1477
    //   #157	-> 1490
    //   #158	-> 1498
    //   #160	-> 1539
    //   #164	-> 1574
    //   #165	-> 1597
    //   #166	-> 1620
    //   #168	-> 1643
    //   #169	-> 1660
    //   #170	-> 1676
    //   #172	-> 1688
    //   #174	-> 1700
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   87	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   228	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   372	20	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   297	95	29	_ent	Lnet/minecraft/world/entity/Entity;
    //   468	33	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   702	38	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   753	84	29	_level	Lnet/minecraft/world/level/Level;
    //   964	38	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1025	33	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1076	25	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1265	20	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1190	95	31	_ent	Lnet/minecraft/world/entity/Entity;
    //   1300	52	31	_livingEntity63	Lnet/minecraft/world/entity/LivingEntity;
    //   1367	27	31	_livingEntity65	Lnet/minecraft/world/entity/LivingEntity;
    //   1409	8	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1154	293	30	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1122	325	29	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1490	84	29	_level	Lnet/minecraft/world/level/Level;
    //   0	1701	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1701	1	x	D
    //   0	1701	3	y	D
    //   0	1701	5	z	D
    //   0	1701	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1692	8	logic_a	Z
    //   12	1689	9	rnd	D
    //   15	1686	11	z_pos	D
    //   18	1683	13	dis	D
    //   21	1680	15	y_pos	D
    //   24	1677	17	x_pos	D
    //   27	1674	19	HP	D
    //   30	1671	21	pitch	D
    //   33	1668	23	yaw	D
    //   36	1665	25	distance	D
    //   39	1662	27	entity_a	Lnet/minecraft/world/entity/Entity;
    //   42	1659	28	target_entity	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIRika3Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */