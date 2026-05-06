package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class HollowPurpleProcedure {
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
    //   30: dconst_0
    //   31: dstore #22
    //   33: dconst_0
    //   34: dstore #24
    //   36: dconst_0
    //   37: dstore #26
    //   39: dconst_0
    //   40: dstore #28
    //   42: dconst_0
    //   43: dstore #30
    //   45: dconst_0
    //   46: dstore #32
    //   48: aload #7
    //   50: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   53: dstore #32
    //   55: aload #7
    //   57: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   60: ldc 'cnt1'
    //   62: aload #7
    //   64: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   67: ldc 'cnt1'
    //   69: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   72: dconst_1
    //   73: dadd
    //   74: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   77: aload #7
    //   79: instanceof net/minecraft/world/entity/LivingEntity
    //   82: ifeq -> 139
    //   85: aload #7
    //   87: checkcast net/minecraft/world/entity/LivingEntity
    //   90: astore #34
    //   92: aload #34
    //   94: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   97: invokevirtual m_5776_ : ()Z
    //   100: ifne -> 139
    //   103: aload #34
    //   105: new net/minecraft/world/effect/MobEffectInstance
    //   108: dup
    //   109: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   112: invokevirtual get : ()Ljava/lang/Object;
    //   115: checkcast net/minecraft/world/effect/MobEffect
    //   118: aload #7
    //   120: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   123: ldc 'COOLDOWN_TICKS'
    //   125: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   128: d2i
    //   129: iconst_0
    //   130: iconst_0
    //   131: iconst_0
    //   132: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   135: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   138: pop
    //   139: aload #7
    //   141: instanceof net/minecraft/world/entity/Mob
    //   144: ifeq -> 162
    //   147: aload #7
    //   149: checkcast net/minecraft/world/entity/Mob
    //   152: astore #34
    //   154: aload #34
    //   156: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   159: goto -> 163
    //   162: aconst_null
    //   163: instanceof net/minecraft/world/entity/LivingEntity
    //   166: ifeq -> 288
    //   169: aload #7
    //   171: instanceof net/minecraft/world/entity/Mob
    //   174: ifeq -> 192
    //   177: aload #7
    //   179: checkcast net/minecraft/world/entity/Mob
    //   182: astore #35
    //   184: aload #35
    //   186: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   189: goto -> 193
    //   192: aconst_null
    //   193: invokevirtual m_20185_ : ()D
    //   196: aload #7
    //   198: instanceof net/minecraft/world/entity/Mob
    //   201: ifeq -> 219
    //   204: aload #7
    //   206: checkcast net/minecraft/world/entity/Mob
    //   209: astore #36
    //   211: aload #36
    //   213: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   216: goto -> 220
    //   219: aconst_null
    //   220: invokevirtual m_20186_ : ()D
    //   223: aload #7
    //   225: instanceof net/minecraft/world/entity/Mob
    //   228: ifeq -> 246
    //   231: aload #7
    //   233: checkcast net/minecraft/world/entity/Mob
    //   236: astore #35
    //   238: aload #35
    //   240: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   243: goto -> 247
    //   246: aconst_null
    //   247: invokevirtual m_20206_ : ()F
    //   250: f2d
    //   251: ldc2_w 0.5
    //   254: dmul
    //   255: dadd
    //   256: aload #7
    //   258: instanceof net/minecraft/world/entity/Mob
    //   261: ifeq -> 279
    //   264: aload #7
    //   266: checkcast net/minecraft/world/entity/Mob
    //   269: astore #35
    //   271: aload #35
    //   273: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   276: goto -> 280
    //   279: aconst_null
    //   280: invokevirtual m_20189_ : ()D
    //   283: aload #7
    //   285: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   288: aload #7
    //   290: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   293: ldc 'x_power'
    //   295: aload #7
    //   297: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   300: getfield f_82479_ : D
    //   303: ldc2_w 3.0
    //   306: dmul
    //   307: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   310: aload #7
    //   312: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   315: ldc 'y_power'
    //   317: aload #7
    //   319: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   322: getfield f_82480_ : D
    //   325: ldc2_w 3.0
    //   328: dmul
    //   329: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   332: aload #7
    //   334: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   337: ldc 'z_power'
    //   339: aload #7
    //   341: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   344: getfield f_82481_ : D
    //   347: ldc2_w 3.0
    //   350: dmul
    //   351: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   354: aload #7
    //   356: instanceof net/minecraft/world/entity/LivingEntity
    //   359: ifeq -> 401
    //   362: aload #7
    //   364: checkcast net/minecraft/world/entity/LivingEntity
    //   367: astore #34
    //   369: aload #34
    //   371: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   374: invokevirtual m_5776_ : ()Z
    //   377: ifne -> 401
    //   380: aload #34
    //   382: new net/minecraft/world/effect/MobEffectInstance
    //   385: dup
    //   386: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   389: iconst_3
    //   390: bipush #9
    //   392: iconst_0
    //   393: iconst_0
    //   394: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   397: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   400: pop
    //   401: aload #7
    //   403: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   406: ldc 'cnt1'
    //   408: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   411: dconst_1
    //   412: dcmpl
    //   413: ifne -> 1561
    //   416: bipush #40
    //   418: aload #7
    //   420: instanceof net/minecraft/world/entity/LivingEntity
    //   423: ifeq -> 458
    //   426: aload #7
    //   428: checkcast net/minecraft/world/entity/LivingEntity
    //   431: astore #34
    //   433: aload #34
    //   435: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   438: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   441: ifeq -> 458
    //   444: aload #34
    //   446: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   449: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   452: invokevirtual m_19564_ : ()I
    //   455: goto -> 459
    //   458: iconst_0
    //   459: bipush #20
    //   461: imul
    //   462: iadd
    //   463: i2d
    //   464: dstore #20
    //   466: aload #7
    //   468: invokevirtual m_146909_ : ()F
    //   471: f2d
    //   472: invokestatic toRadians : (D)D
    //   475: dstore #28
    //   477: aload #7
    //   479: invokevirtual m_146908_ : ()F
    //   482: ldc 90.0
    //   484: fadd
    //   485: ldc 40.0
    //   487: fsub
    //   488: f2d
    //   489: invokestatic toRadians : (D)D
    //   492: dstore #26
    //   494: fconst_2
    //   495: aload #7
    //   497: invokevirtual m_20205_ : ()F
    //   500: fadd
    //   501: f2d
    //   502: dstore #30
    //   504: aload #7
    //   506: invokevirtual m_20185_ : ()D
    //   509: dload #26
    //   511: invokestatic cos : (D)D
    //   514: dload #28
    //   516: invokestatic cos : (D)D
    //   519: dmul
    //   520: dload #30
    //   522: dmul
    //   523: dadd
    //   524: dstore #18
    //   526: aload #7
    //   528: invokevirtual m_20186_ : ()D
    //   531: aload #7
    //   533: invokevirtual m_20206_ : ()F
    //   536: f2d
    //   537: ldc2_w 0.75
    //   540: dmul
    //   541: dadd
    //   542: dload #28
    //   544: invokestatic sin : (D)D
    //   547: ldc2_w -1.0
    //   550: dmul
    //   551: dload #30
    //   553: dmul
    //   554: dadd
    //   555: dstore #16
    //   557: aload #7
    //   559: invokevirtual m_20189_ : ()D
    //   562: dload #26
    //   564: invokestatic sin : (D)D
    //   567: dload #28
    //   569: invokestatic cos : (D)D
    //   572: dmul
    //   573: dload #30
    //   575: dmul
    //   576: dadd
    //   577: dstore #12
    //   579: aload_0
    //   580: instanceof net/minecraft/server/level/ServerLevel
    //   583: ifeq -> 1019
    //   586: aload_0
    //   587: checkcast net/minecraft/server/level/ServerLevel
    //   590: astore #34
    //   592: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.RED : Lnet/minecraftforge/registries/RegistryObject;
    //   595: invokevirtual get : ()Ljava/lang/Object;
    //   598: checkcast net/minecraft/world/entity/EntityType
    //   601: aload #34
    //   603: aconst_null
    //   604: aconst_null
    //   605: dload #18
    //   607: dload #16
    //   609: dload #12
    //   611: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   614: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   617: iconst_0
    //   618: iconst_0
    //   619: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   622: astore #35
    //   624: aload #35
    //   626: ifnull -> 1019
    //   629: aload #35
    //   631: aload_0
    //   632: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   637: invokeinterface m_188501_ : ()F
    //   642: ldc 360.0
    //   644: fmul
    //   645: invokevirtual m_146922_ : (F)V
    //   648: aload #7
    //   650: aload #35
    //   652: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   655: aload #35
    //   657: astore #36
    //   659: aload #36
    //   661: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   664: invokevirtual m_5776_ : ()Z
    //   667: ifne -> 762
    //   670: aload #36
    //   672: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   675: ifnull -> 762
    //   678: aload #36
    //   680: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   683: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   686: new net/minecraft/commands/CommandSourceStack
    //   689: dup
    //   690: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   693: aload #36
    //   695: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   698: aload #36
    //   700: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   703: aload #36
    //   705: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   708: instanceof net/minecraft/server/level/ServerLevel
    //   711: ifeq -> 725
    //   714: aload #36
    //   716: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   719: checkcast net/minecraft/server/level/ServerLevel
    //   722: goto -> 726
    //   725: aconst_null
    //   726: iconst_4
    //   727: aload #36
    //   729: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   732: invokeinterface getString : ()Ljava/lang/String;
    //   737: aload #36
    //   739: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   742: aload #36
    //   744: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   747: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   750: aload #36
    //   752: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   755: ldc_w 'data merge entity @s {Invulnerable:1b}'
    //   758: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   761: pop
    //   762: aload #35
    //   764: astore #36
    //   766: aload #36
    //   768: aload #7
    //   770: invokevirtual m_146908_ : ()F
    //   773: invokevirtual m_146922_ : (F)V
    //   776: aload #36
    //   778: aload #7
    //   780: invokevirtual m_146909_ : ()F
    //   783: invokevirtual m_146926_ : (F)V
    //   786: aload #36
    //   788: aload #36
    //   790: invokevirtual m_146908_ : ()F
    //   793: invokevirtual m_5618_ : (F)V
    //   796: aload #36
    //   798: aload #36
    //   800: invokevirtual m_146908_ : ()F
    //   803: invokevirtual m_5616_ : (F)V
    //   806: aload #36
    //   808: aload #36
    //   810: invokevirtual m_146908_ : ()F
    //   813: putfield f_19859_ : F
    //   816: aload #36
    //   818: aload #36
    //   820: invokevirtual m_146909_ : ()F
    //   823: putfield f_19860_ : F
    //   826: aload #36
    //   828: instanceof net/minecraft/world/entity/LivingEntity
    //   831: ifeq -> 861
    //   834: aload #36
    //   836: checkcast net/minecraft/world/entity/LivingEntity
    //   839: astore #37
    //   841: aload #37
    //   843: aload #37
    //   845: invokevirtual m_146908_ : ()F
    //   848: putfield f_20884_ : F
    //   851: aload #37
    //   853: aload #37
    //   855: invokevirtual m_146908_ : ()F
    //   858: putfield f_20886_ : F
    //   861: aload #35
    //   863: instanceof net/minecraft/world/entity/LivingEntity
    //   866: ifeq -> 903
    //   869: aload #35
    //   871: checkcast net/minecraft/world/entity/LivingEntity
    //   874: astore #36
    //   876: aload #36
    //   878: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   881: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   884: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   887: ifeq -> 903
    //   890: aload #36
    //   892: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   895: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   898: dload #20
    //   900: invokevirtual m_22100_ : (D)V
    //   903: aload #35
    //   905: instanceof net/minecraft/world/entity/LivingEntity
    //   908: ifeq -> 926
    //   911: aload #35
    //   913: checkcast net/minecraft/world/entity/LivingEntity
    //   916: astore #36
    //   918: aload #36
    //   920: dload #20
    //   922: d2f
    //   923: invokevirtual m_21153_ : (F)V
    //   926: aload #35
    //   928: instanceof net/minecraft/world/entity/LivingEntity
    //   931: ifeq -> 981
    //   934: aload #35
    //   936: checkcast net/minecraft/world/entity/LivingEntity
    //   939: astore #36
    //   941: aload #36
    //   943: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   946: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   949: invokevirtual get : ()Ljava/lang/Object;
    //   952: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   955: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   958: ifeq -> 981
    //   961: aload #36
    //   963: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   966: invokevirtual get : ()Ljava/lang/Object;
    //   969: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   972: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   975: ldc2_w 2.0
    //   978: invokevirtual m_22100_ : (D)V
    //   981: aload #35
    //   983: instanceof net/mcreator/jujutsucraft/entity/RedEntity
    //   986: ifeq -> 1011
    //   989: aload #35
    //   991: checkcast net/mcreator/jujutsucraft/entity/RedEntity
    //   994: astore #36
    //   996: aload #36
    //   998: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1001: getstatic net/mcreator/jujutsucraft/entity/RedEntity.DATA_flag_purple : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1004: iconst_1
    //   1005: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   1008: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   1011: aload #34
    //   1013: aload #35
    //   1015: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1018: pop
    //   1019: aload #7
    //   1021: invokevirtual m_146908_ : ()F
    //   1024: ldc 90.0
    //   1026: fadd
    //   1027: ldc 40.0
    //   1029: fadd
    //   1030: f2d
    //   1031: invokestatic toRadians : (D)D
    //   1034: dstore #26
    //   1036: fconst_2
    //   1037: aload #7
    //   1039: invokevirtual m_20205_ : ()F
    //   1042: fadd
    //   1043: f2d
    //   1044: dstore #30
    //   1046: aload #7
    //   1048: invokevirtual m_20185_ : ()D
    //   1051: dload #26
    //   1053: invokestatic cos : (D)D
    //   1056: dload #28
    //   1058: invokestatic cos : (D)D
    //   1061: dmul
    //   1062: dload #30
    //   1064: dmul
    //   1065: dadd
    //   1066: dstore #18
    //   1068: aload #7
    //   1070: invokevirtual m_20186_ : ()D
    //   1073: aload #7
    //   1075: invokevirtual m_20206_ : ()F
    //   1078: f2d
    //   1079: ldc2_w 0.75
    //   1082: dmul
    //   1083: dadd
    //   1084: dload #28
    //   1086: invokestatic sin : (D)D
    //   1089: ldc2_w -1.0
    //   1092: dmul
    //   1093: dload #30
    //   1095: dmul
    //   1096: dadd
    //   1097: dstore #16
    //   1099: aload #7
    //   1101: invokevirtual m_20189_ : ()D
    //   1104: dload #26
    //   1106: invokestatic sin : (D)D
    //   1109: dload #28
    //   1111: invokestatic cos : (D)D
    //   1114: dmul
    //   1115: dload #30
    //   1117: dmul
    //   1118: dadd
    //   1119: dstore #12
    //   1121: aload_0
    //   1122: instanceof net/minecraft/server/level/ServerLevel
    //   1125: ifeq -> 1561
    //   1128: aload_0
    //   1129: checkcast net/minecraft/server/level/ServerLevel
    //   1132: astore #34
    //   1134: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1137: invokevirtual get : ()Ljava/lang/Object;
    //   1140: checkcast net/minecraft/world/entity/EntityType
    //   1143: aload #34
    //   1145: aconst_null
    //   1146: aconst_null
    //   1147: dload #18
    //   1149: dload #16
    //   1151: dload #12
    //   1153: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1156: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1159: iconst_0
    //   1160: iconst_0
    //   1161: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1164: astore #35
    //   1166: aload #35
    //   1168: ifnull -> 1561
    //   1171: aload #35
    //   1173: aload_0
    //   1174: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1179: invokeinterface m_188501_ : ()F
    //   1184: ldc 360.0
    //   1186: fmul
    //   1187: invokevirtual m_146922_ : (F)V
    //   1190: aload #7
    //   1192: aload #35
    //   1194: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1197: aload #35
    //   1199: astore #36
    //   1201: aload #36
    //   1203: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1206: invokevirtual m_5776_ : ()Z
    //   1209: ifne -> 1304
    //   1212: aload #36
    //   1214: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1217: ifnull -> 1304
    //   1220: aload #36
    //   1222: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1225: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1228: new net/minecraft/commands/CommandSourceStack
    //   1231: dup
    //   1232: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1235: aload #36
    //   1237: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1240: aload #36
    //   1242: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1245: aload #36
    //   1247: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1250: instanceof net/minecraft/server/level/ServerLevel
    //   1253: ifeq -> 1267
    //   1256: aload #36
    //   1258: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1261: checkcast net/minecraft/server/level/ServerLevel
    //   1264: goto -> 1268
    //   1267: aconst_null
    //   1268: iconst_4
    //   1269: aload #36
    //   1271: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1274: invokeinterface getString : ()Ljava/lang/String;
    //   1279: aload #36
    //   1281: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1284: aload #36
    //   1286: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1289: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1292: aload #36
    //   1294: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1297: ldc_w 'data merge entity @s {Invulnerable:1b}'
    //   1300: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1303: pop
    //   1304: aload #35
    //   1306: astore #36
    //   1308: aload #36
    //   1310: aload #7
    //   1312: invokevirtual m_146908_ : ()F
    //   1315: invokevirtual m_146922_ : (F)V
    //   1318: aload #36
    //   1320: aload #7
    //   1322: invokevirtual m_146909_ : ()F
    //   1325: invokevirtual m_146926_ : (F)V
    //   1328: aload #36
    //   1330: aload #36
    //   1332: invokevirtual m_146908_ : ()F
    //   1335: invokevirtual m_5618_ : (F)V
    //   1338: aload #36
    //   1340: aload #36
    //   1342: invokevirtual m_146908_ : ()F
    //   1345: invokevirtual m_5616_ : (F)V
    //   1348: aload #36
    //   1350: aload #36
    //   1352: invokevirtual m_146908_ : ()F
    //   1355: putfield f_19859_ : F
    //   1358: aload #36
    //   1360: aload #36
    //   1362: invokevirtual m_146909_ : ()F
    //   1365: putfield f_19860_ : F
    //   1368: aload #36
    //   1370: instanceof net/minecraft/world/entity/LivingEntity
    //   1373: ifeq -> 1403
    //   1376: aload #36
    //   1378: checkcast net/minecraft/world/entity/LivingEntity
    //   1381: astore #37
    //   1383: aload #37
    //   1385: aload #37
    //   1387: invokevirtual m_146908_ : ()F
    //   1390: putfield f_20884_ : F
    //   1393: aload #37
    //   1395: aload #37
    //   1397: invokevirtual m_146908_ : ()F
    //   1400: putfield f_20886_ : F
    //   1403: aload #35
    //   1405: instanceof net/minecraft/world/entity/LivingEntity
    //   1408: ifeq -> 1445
    //   1411: aload #35
    //   1413: checkcast net/minecraft/world/entity/LivingEntity
    //   1416: astore #36
    //   1418: aload #36
    //   1420: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1423: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1426: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1429: ifeq -> 1445
    //   1432: aload #36
    //   1434: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1437: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1440: dload #20
    //   1442: invokevirtual m_22100_ : (D)V
    //   1445: aload #35
    //   1447: instanceof net/minecraft/world/entity/LivingEntity
    //   1450: ifeq -> 1468
    //   1453: aload #35
    //   1455: checkcast net/minecraft/world/entity/LivingEntity
    //   1458: astore #36
    //   1460: aload #36
    //   1462: dload #20
    //   1464: d2f
    //   1465: invokevirtual m_21153_ : (F)V
    //   1468: aload #35
    //   1470: instanceof net/minecraft/world/entity/LivingEntity
    //   1473: ifeq -> 1523
    //   1476: aload #35
    //   1478: checkcast net/minecraft/world/entity/LivingEntity
    //   1481: astore #36
    //   1483: aload #36
    //   1485: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1488: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1491: invokevirtual get : ()Ljava/lang/Object;
    //   1494: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1497: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1500: ifeq -> 1523
    //   1503: aload #36
    //   1505: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1508: invokevirtual get : ()Ljava/lang/Object;
    //   1511: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1514: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1517: ldc2_w 2.0
    //   1520: invokevirtual m_22100_ : (D)V
    //   1523: aload #35
    //   1525: instanceof net/mcreator/jujutsucraft/entity/BlueEntity
    //   1528: ifeq -> 1553
    //   1531: aload #35
    //   1533: checkcast net/mcreator/jujutsucraft/entity/BlueEntity
    //   1536: astore #36
    //   1538: aload #36
    //   1540: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1543: getstatic net/mcreator/jujutsucraft/entity/BlueEntity.DATA_flag_purple : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1546: iconst_1
    //   1547: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   1550: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   1553: aload #34
    //   1555: aload #35
    //   1557: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1560: pop
    //   1561: aload #7
    //   1563: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1566: ldc 'cnt1'
    //   1568: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1571: ldc2_w 20.0
    //   1574: dcmpg
    //   1575: ifgt -> 1708
    //   1578: aload #7
    //   1580: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1583: ldc_w 'cnt4'
    //   1586: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1589: dconst_0
    //   1590: dcmpl
    //   1591: ifne -> 1708
    //   1594: aload #7
    //   1596: instanceof net/minecraft/world/entity/LivingEntity
    //   1599: ifeq -> 1649
    //   1602: aload #7
    //   1604: checkcast net/minecraft/world/entity/LivingEntity
    //   1607: astore #34
    //   1609: aload #34
    //   1611: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1614: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1617: invokevirtual get : ()Ljava/lang/Object;
    //   1620: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1623: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1626: ifeq -> 1649
    //   1629: aload #34
    //   1631: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1634: invokevirtual get : ()Ljava/lang/Object;
    //   1637: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1640: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1643: ldc2_w 20.0
    //   1646: invokevirtual m_22100_ : (D)V
    //   1649: aload #7
    //   1651: instanceof net/minecraft/world/entity/LivingEntity
    //   1654: ifeq -> 1702
    //   1657: aload #7
    //   1659: checkcast net/minecraft/world/entity/LivingEntity
    //   1662: astore #34
    //   1664: aload #34
    //   1666: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1669: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1672: invokevirtual get : ()Ljava/lang/Object;
    //   1675: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1678: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1681: ifeq -> 1702
    //   1684: aload #34
    //   1686: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1689: invokevirtual get : ()Ljava/lang/Object;
    //   1692: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1695: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1698: dconst_0
    //   1699: invokevirtual m_22100_ : (D)V
    //   1702: aload_0
    //   1703: aload #7
    //   1705: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1708: aload #7
    //   1710: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1713: ldc 'cnt1'
    //   1715: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1718: ldc2_w 10.0
    //   1721: dcmpg
    //   1722: ifgt -> 2223
    //   1725: new net/minecraft/world/phys/Vec3
    //   1728: dup
    //   1729: dload_1
    //   1730: dload_3
    //   1731: dload #5
    //   1733: invokespecial <init> : (DDD)V
    //   1736: astore #34
    //   1738: aload_0
    //   1739: ldc net/minecraft/world/entity/Entity
    //   1741: new net/minecraft/world/phys/AABB
    //   1744: dup
    //   1745: aload #34
    //   1747: aload #34
    //   1749: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1752: ldc2_w 24.0
    //   1755: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1758: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1763: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1768: astore #35
    //   1770: aload #35
    //   1772: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1777: astore #36
    //   1779: aload #36
    //   1781: invokeinterface hasNext : ()Z
    //   1786: ifeq -> 2164
    //   1789: aload #36
    //   1791: invokeinterface next : ()Ljava/lang/Object;
    //   1796: checkcast net/minecraft/world/entity/Entity
    //   1799: astore #37
    //   1801: aload #7
    //   1803: aload #37
    //   1805: if_acmpeq -> 2161
    //   1808: aload #7
    //   1810: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1813: ldc_w 'NameRanged'
    //   1816: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1819: aload #37
    //   1821: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1824: ldc_w 'NameRanged_ranged'
    //   1827: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1830: dcmpl
    //   1831: ifne -> 2161
    //   1834: aload #37
    //   1836: instanceof net/mcreator/jujutsucraft/entity/RedEntity
    //   1839: ifeq -> 1869
    //   1842: aload #37
    //   1844: checkcast net/mcreator/jujutsucraft/entity/RedEntity
    //   1847: astore #38
    //   1849: aload #38
    //   1851: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1854: getstatic net/mcreator/jujutsucraft/entity/RedEntity.DATA_flag_purple : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1857: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1860: checkcast java/lang/Boolean
    //   1863: invokevirtual booleanValue : ()Z
    //   1866: ifne -> 1904
    //   1869: aload #37
    //   1871: instanceof net/mcreator/jujutsucraft/entity/BlueEntity
    //   1874: ifeq -> 2161
    //   1877: aload #37
    //   1879: checkcast net/mcreator/jujutsucraft/entity/BlueEntity
    //   1882: astore #39
    //   1884: aload #39
    //   1886: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1889: getstatic net/mcreator/jujutsucraft/entity/BlueEntity.DATA_flag_purple : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1892: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1895: checkcast java/lang/Boolean
    //   1898: invokevirtual booleanValue : ()Z
    //   1901: ifeq -> 2161
    //   1904: iconst_1
    //   1905: istore #8
    //   1907: aload #37
    //   1909: instanceof net/mcreator/jujutsucraft/entity/RedEntity
    //   1912: ifeq -> 1955
    //   1915: aload #7
    //   1917: invokevirtual m_146908_ : ()F
    //   1920: ldc 90.0
    //   1922: fadd
    //   1923: f2d
    //   1924: ldc2_w 40.0
    //   1927: aload #7
    //   1929: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1932: ldc 'cnt1'
    //   1934: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1937: ldc2_w 4.0
    //   1940: dmul
    //   1941: dsub
    //   1942: dconst_0
    //   1943: invokestatic max : (DD)D
    //   1946: dadd
    //   1947: invokestatic toRadians : (D)D
    //   1950: dstore #26
    //   1952: goto -> 2006
    //   1955: aload #37
    //   1957: instanceof net/mcreator/jujutsucraft/entity/BlueEntity
    //   1960: ifeq -> 2003
    //   1963: aload #7
    //   1965: invokevirtual m_146908_ : ()F
    //   1968: ldc 90.0
    //   1970: fadd
    //   1971: f2d
    //   1972: ldc2_w 40.0
    //   1975: aload #7
    //   1977: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1980: ldc 'cnt1'
    //   1982: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1985: ldc2_w 4.0
    //   1988: dmul
    //   1989: dsub
    //   1990: dconst_0
    //   1991: invokestatic max : (DD)D
    //   1994: dadd
    //   1995: invokestatic toRadians : (D)D
    //   1998: dstore #26
    //   2000: goto -> 2006
    //   2003: iconst_0
    //   2004: istore #8
    //   2006: iload #8
    //   2008: ifeq -> 2161
    //   2011: aload #7
    //   2013: invokevirtual m_146909_ : ()F
    //   2016: f2d
    //   2017: invokestatic toRadians : (D)D
    //   2020: dstore #28
    //   2022: fconst_1
    //   2023: aload #7
    //   2025: invokevirtual m_20205_ : ()F
    //   2028: fadd
    //   2029: f2d
    //   2030: dstore #30
    //   2032: aload #7
    //   2034: invokevirtual m_20185_ : ()D
    //   2037: dload #26
    //   2039: invokestatic cos : (D)D
    //   2042: dload #28
    //   2044: invokestatic cos : (D)D
    //   2047: dmul
    //   2048: dload #30
    //   2050: dmul
    //   2051: dadd
    //   2052: dstore #18
    //   2054: aload #7
    //   2056: invokevirtual m_20186_ : ()D
    //   2059: aload #7
    //   2061: invokevirtual m_20206_ : ()F
    //   2064: f2d
    //   2065: ldc2_w 0.75
    //   2068: dmul
    //   2069: dadd
    //   2070: dload #28
    //   2072: invokestatic sin : (D)D
    //   2075: ldc2_w -1.0
    //   2078: dmul
    //   2079: dload #30
    //   2081: dmul
    //   2082: dadd
    //   2083: dstore #16
    //   2085: aload #7
    //   2087: invokevirtual m_20189_ : ()D
    //   2090: dload #26
    //   2092: invokestatic sin : (D)D
    //   2095: dload #28
    //   2097: invokestatic cos : (D)D
    //   2100: dmul
    //   2101: dload #30
    //   2103: dmul
    //   2104: dadd
    //   2105: dstore #12
    //   2107: aload #37
    //   2109: astore #40
    //   2111: aload #40
    //   2113: dload #18
    //   2115: dload #16
    //   2117: dload #12
    //   2119: invokevirtual m_6021_ : (DDD)V
    //   2122: aload #40
    //   2124: instanceof net/minecraft/server/level/ServerPlayer
    //   2127: ifeq -> 2161
    //   2130: aload #40
    //   2132: checkcast net/minecraft/server/level/ServerPlayer
    //   2135: astore #41
    //   2137: aload #41
    //   2139: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2142: dload #18
    //   2144: dload #16
    //   2146: dload #12
    //   2148: aload #40
    //   2150: invokevirtual m_146908_ : ()F
    //   2153: aload #40
    //   2155: invokevirtual m_146909_ : ()F
    //   2158: invokevirtual m_9774_ : (DDDFF)V
    //   2161: goto -> 1779
    //   2164: aload #7
    //   2166: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2169: ldc 'cnt1'
    //   2171: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2174: ldc2_w 10.0
    //   2177: dcmpl
    //   2178: ifne -> 5362
    //   2181: aload_0
    //   2182: instanceof net/minecraft/server/level/ServerLevel
    //   2185: ifeq -> 2220
    //   2188: aload_0
    //   2189: checkcast net/minecraft/server/level/ServerLevel
    //   2192: astore #34
    //   2194: aload #34
    //   2196: getstatic net/minecraft/core/particles/ParticleTypes.f_123747_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2199: dload #18
    //   2201: dload #16
    //   2203: dload #12
    //   2205: iconst_5
    //   2206: ldc2_w 0.25
    //   2209: ldc2_w 0.25
    //   2212: ldc2_w 0.25
    //   2215: dconst_0
    //   2216: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2219: pop
    //   2220: goto -> 5362
    //   2223: aload #7
    //   2225: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2228: ldc 'cnt1'
    //   2230: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2233: ldc2_w 20.0
    //   2236: dcmpg
    //   2237: ifgt -> 3914
    //   2240: aload #7
    //   2242: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2245: ldc 'cnt1'
    //   2247: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2250: ldc2_w 19.0
    //   2253: dcmpl
    //   2254: iflt -> 5362
    //   2257: aload #7
    //   2259: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2262: ldc_w 'cnt4'
    //   2265: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2268: dconst_0
    //   2269: dcmpl
    //   2270: ifle -> 2802
    //   2273: aload #7
    //   2275: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2278: ldc_w 'cnt6'
    //   2281: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2284: dconst_0
    //   2285: dcmpl
    //   2286: iflt -> 2802
    //   2289: iconst_0
    //   2290: istore #34
    //   2292: iload #34
    //   2294: ldc2_w 2.0
    //   2297: dload #32
    //   2299: dmul
    //   2300: d2i
    //   2301: if_icmpge -> 2401
    //   2304: aload_0
    //   2305: dconst_1
    //   2306: ldc2_w 90.0
    //   2309: ldc2_w 0.5
    //   2312: dload #32
    //   2314: dmul
    //   2315: ldc2_w 0.75
    //   2318: dload #32
    //   2320: dmul
    //   2321: ldc2_w 4.0
    //   2324: dload #32
    //   2326: dmul
    //   2327: aload #7
    //   2329: invokevirtual m_20185_ : ()D
    //   2332: aload #7
    //   2334: invokevirtual m_20185_ : ()D
    //   2337: aload #7
    //   2339: invokevirtual m_20186_ : ()D
    //   2342: aload #7
    //   2344: invokevirtual m_20186_ : ()D
    //   2347: invokestatic random : ()D
    //   2350: dload #32
    //   2352: dmul
    //   2353: dadd
    //   2354: dconst_0
    //   2355: aload #7
    //   2357: invokevirtual m_20189_ : ()D
    //   2360: aload #7
    //   2362: invokevirtual m_20189_ : ()D
    //   2365: aload #7
    //   2367: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2370: ldc_w 'cnt6'
    //   2373: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2376: ldc2_w 6.0
    //   2379: dcmpl
    //   2380: iflt -> 2389
    //   2383: ldc_w 'enchanted_hit'
    //   2386: goto -> 2392
    //   2389: ldc_w 'crit'
    //   2392: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2395: iinc #34, 1
    //   2398: goto -> 2292
    //   2401: iconst_0
    //   2402: istore #34
    //   2404: iload #34
    //   2406: ldc2_w 2.0
    //   2409: dload #32
    //   2411: dmul
    //   2412: d2i
    //   2413: if_icmpge -> 2487
    //   2416: aload_0
    //   2417: dconst_1
    //   2418: ldc2_w 90.0
    //   2421: ldc2_w 2.0
    //   2424: dload #32
    //   2426: dmul
    //   2427: ldc2_w 8.0
    //   2430: dload #32
    //   2432: dmul
    //   2433: dconst_1
    //   2434: dload #32
    //   2436: dmul
    //   2437: aload #7
    //   2439: invokevirtual m_20185_ : ()D
    //   2442: aload #7
    //   2444: invokevirtual m_20185_ : ()D
    //   2447: aload #7
    //   2449: invokevirtual m_20186_ : ()D
    //   2452: aload #7
    //   2454: invokevirtual m_20186_ : ()D
    //   2457: invokestatic random : ()D
    //   2460: dload #32
    //   2462: dmul
    //   2463: dadd
    //   2464: dconst_0
    //   2465: aload #7
    //   2467: invokevirtual m_20189_ : ()D
    //   2470: aload #7
    //   2472: invokevirtual m_20189_ : ()D
    //   2475: ldc_w 'cloud'
    //   2478: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2481: iinc #34, 1
    //   2484: goto -> 2404
    //   2487: aload #7
    //   2489: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2492: ldc_w 'cnt6'
    //   2495: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2498: ldc2_w 5.0
    //   2501: dcmpl
    //   2502: iflt -> 2802
    //   2505: invokestatic random : ()D
    //   2508: ldc2_w 0.1
    //   2511: dcmpg
    //   2512: ifge -> 2802
    //   2515: aload_0
    //   2516: instanceof net/minecraft/world/level/Level
    //   2519: ifeq -> 2614
    //   2522: aload_0
    //   2523: checkcast net/minecraft/world/level/Level
    //   2526: astore #34
    //   2528: aload #34
    //   2530: invokevirtual m_5776_ : ()Z
    //   2533: ifne -> 2578
    //   2536: aload #34
    //   2538: aconst_null
    //   2539: dload_1
    //   2540: dload_3
    //   2541: dload #5
    //   2543: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2546: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2549: new net/minecraft/resources/ResourceLocation
    //   2552: dup
    //   2553: ldc_w 'jujutsucraft:electric_shock'
    //   2556: invokespecial <init> : (Ljava/lang/String;)V
    //   2559: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2564: checkcast net/minecraft/sounds/SoundEvent
    //   2567: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2570: fconst_1
    //   2571: fconst_1
    //   2572: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2575: goto -> 2614
    //   2578: aload #34
    //   2580: dload_1
    //   2581: dload_3
    //   2582: dload #5
    //   2584: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2587: new net/minecraft/resources/ResourceLocation
    //   2590: dup
    //   2591: ldc_w 'jujutsucraft:electric_shock'
    //   2594: invokespecial <init> : (Ljava/lang/String;)V
    //   2597: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2602: checkcast net/minecraft/sounds/SoundEvent
    //   2605: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2608: fconst_1
    //   2609: fconst_1
    //   2610: iconst_0
    //   2611: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2614: iconst_0
    //   2615: istore #34
    //   2617: iload #34
    //   2619: ldc2_w 4.0
    //   2622: dload #32
    //   2624: dmul
    //   2625: d2i
    //   2626: if_icmpge -> 2707
    //   2629: aload_0
    //   2630: dconst_1
    //   2631: ldc2_w 90.0
    //   2634: dconst_0
    //   2635: dload #32
    //   2637: dmul
    //   2638: ldc2_w 8.0
    //   2641: dload #32
    //   2643: dmul
    //   2644: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2647: dconst_0
    //   2648: ldc2_w 2.0
    //   2651: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2654: dload #32
    //   2656: dmul
    //   2657: aload #7
    //   2659: invokevirtual m_20185_ : ()D
    //   2662: aload #7
    //   2664: invokevirtual m_20185_ : ()D
    //   2667: aload #7
    //   2669: invokevirtual m_20186_ : ()D
    //   2672: aload #7
    //   2674: invokevirtual m_20186_ : ()D
    //   2677: invokestatic random : ()D
    //   2680: dload #32
    //   2682: dmul
    //   2683: dadd
    //   2684: dconst_0
    //   2685: aload #7
    //   2687: invokevirtual m_20189_ : ()D
    //   2690: aload #7
    //   2692: invokevirtual m_20189_ : ()D
    //   2695: ldc_w 'jujutsucraft:particle_thunder_purple'
    //   2698: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2701: iinc #34, 1
    //   2704: goto -> 2617
    //   2707: iconst_0
    //   2708: istore #34
    //   2710: iload #34
    //   2712: ldc2_w 4.0
    //   2715: dload #32
    //   2717: dmul
    //   2718: d2i
    //   2719: if_icmpge -> 2802
    //   2722: aload_0
    //   2723: dconst_1
    //   2724: ldc2_w 90.0
    //   2727: ldc2_w 0.5
    //   2730: dload #32
    //   2732: dmul
    //   2733: ldc2_w 0.75
    //   2736: dload #32
    //   2738: dmul
    //   2739: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2742: dconst_0
    //   2743: ldc2_w 2.0
    //   2746: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2749: dload #32
    //   2751: dmul
    //   2752: aload #7
    //   2754: invokevirtual m_20185_ : ()D
    //   2757: aload #7
    //   2759: invokevirtual m_20185_ : ()D
    //   2762: aload #7
    //   2764: invokevirtual m_20186_ : ()D
    //   2767: aload #7
    //   2769: invokevirtual m_20186_ : ()D
    //   2772: invokestatic random : ()D
    //   2775: dload #32
    //   2777: dmul
    //   2778: dadd
    //   2779: dconst_0
    //   2780: aload #7
    //   2782: invokevirtual m_20189_ : ()D
    //   2785: aload #7
    //   2787: invokevirtual m_20189_ : ()D
    //   2790: ldc_w 'jujutsucraft:particle_thunder_purple'
    //   2793: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2796: iinc #34, 1
    //   2799: goto -> 2710
    //   2802: aload #7
    //   2804: instanceof net/minecraft/world/entity/Mob
    //   2807: ifeq -> 2825
    //   2810: aload #7
    //   2812: checkcast net/minecraft/world/entity/Mob
    //   2815: astore #34
    //   2817: aload #34
    //   2819: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2822: goto -> 2826
    //   2825: aconst_null
    //   2826: instanceof net/minecraft/world/entity/LivingEntity
    //   2829: ifeq -> 3098
    //   2832: aload #7
    //   2834: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2837: ldc_w 'PRESS_Z'
    //   2840: iconst_0
    //   2841: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2844: aload_0
    //   2845: aload #7
    //   2847: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   2850: ldc2_w 12.0
    //   2853: dcmpl
    //   2854: ifle -> 3048
    //   2857: aload #7
    //   2859: instanceof net/minecraft/world/entity/Mob
    //   2862: ifeq -> 2880
    //   2865: aload #7
    //   2867: checkcast net/minecraft/world/entity/Mob
    //   2870: astore #35
    //   2872: aload #35
    //   2874: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2877: goto -> 2881
    //   2880: aconst_null
    //   2881: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2884: ldc_w 'skill'
    //   2887: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2890: dconst_0
    //   2891: dcmpl
    //   2892: ifeq -> 3007
    //   2895: aload #7
    //   2897: instanceof net/minecraft/world/entity/Mob
    //   2900: ifeq -> 2918
    //   2903: aload #7
    //   2905: checkcast net/minecraft/world/entity/Mob
    //   2908: astore #36
    //   2910: aload #36
    //   2912: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2915: goto -> 2919
    //   2918: aconst_null
    //   2919: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2922: ldc_w 'skill'
    //   2925: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2928: dconst_0
    //   2929: dcmpl
    //   2930: ifeq -> 2969
    //   2933: aload #7
    //   2935: instanceof net/minecraft/world/entity/Mob
    //   2938: ifeq -> 2956
    //   2941: aload #7
    //   2943: checkcast net/minecraft/world/entity/Mob
    //   2946: astore #37
    //   2948: aload #37
    //   2950: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2953: goto -> 2957
    //   2956: aconst_null
    //   2957: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2960: ldc_w 'attack'
    //   2963: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2966: ifne -> 3007
    //   2969: aload #7
    //   2971: instanceof net/minecraft/world/entity/Mob
    //   2974: ifeq -> 2992
    //   2977: aload #7
    //   2979: checkcast net/minecraft/world/entity/Mob
    //   2982: astore #38
    //   2984: aload #38
    //   2986: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2989: goto -> 2993
    //   2992: aconst_null
    //   2993: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2996: ldc_w 'Damage'
    //   2999: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3002: dconst_0
    //   3003: dcmpl
    //   3004: ifne -> 3048
    //   3007: aload #7
    //   3009: instanceof net/minecraft/world/entity/Mob
    //   3012: ifeq -> 3030
    //   3015: aload #7
    //   3017: checkcast net/minecraft/world/entity/Mob
    //   3020: astore #39
    //   3022: aload #39
    //   3024: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3027: goto -> 3031
    //   3030: aconst_null
    //   3031: aload #7
    //   3033: if_acmpeq -> 3048
    //   3036: aload #7
    //   3038: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3041: ldc_w 'PRESS_Z'
    //   3044: iconst_1
    //   3045: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3048: aload #7
    //   3050: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruEntity
    //   3053: ifne -> 3068
    //   3056: aload #7
    //   3058: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3061: ldc_w 'PRESS_Z'
    //   3064: iconst_0
    //   3065: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3068: aload #7
    //   3070: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3073: ldc_w 'cnt6'
    //   3076: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3079: ldc2_w 5.0
    //   3082: dcmpl
    //   3083: iflt -> 3098
    //   3086: aload #7
    //   3088: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3091: ldc_w 'PRESS_Z'
    //   3094: iconst_0
    //   3095: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3098: aload #7
    //   3100: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3103: ldc_w 'PRESS_Z'
    //   3106: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   3109: ifeq -> 5362
    //   3112: aload #7
    //   3114: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3117: ldc 'cnt1'
    //   3119: ldc2_w 19.0
    //   3122: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3125: aload #7
    //   3127: instanceof net/minecraft/world/entity/LivingEntity
    //   3130: ifeq -> 3172
    //   3133: aload #7
    //   3135: checkcast net/minecraft/world/entity/LivingEntity
    //   3138: astore #34
    //   3140: aload #34
    //   3142: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3145: invokevirtual m_5776_ : ()Z
    //   3148: ifne -> 3172
    //   3151: aload #34
    //   3153: new net/minecraft/world/effect/MobEffectInstance
    //   3156: dup
    //   3157: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   3160: bipush #9
    //   3162: iconst_5
    //   3163: iconst_0
    //   3164: iconst_0
    //   3165: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   3168: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   3171: pop
    //   3172: aload #7
    //   3174: invokevirtual m_146908_ : ()F
    //   3177: ldc 90.0
    //   3179: fadd
    //   3180: f2d
    //   3181: invokestatic toRadians : (D)D
    //   3184: dstore #26
    //   3186: aload #7
    //   3188: invokevirtual m_146909_ : ()F
    //   3191: f2d
    //   3192: invokestatic toRadians : (D)D
    //   3195: dstore #28
    //   3197: ldc2_w 1.5
    //   3200: aload #7
    //   3202: invokevirtual m_20205_ : ()F
    //   3205: f2d
    //   3206: dadd
    //   3207: dstore #30
    //   3209: aload #7
    //   3211: invokevirtual m_20185_ : ()D
    //   3214: dload #26
    //   3216: invokestatic cos : (D)D
    //   3219: dload #28
    //   3221: invokestatic cos : (D)D
    //   3224: dmul
    //   3225: dload #30
    //   3227: dmul
    //   3228: dadd
    //   3229: dstore #18
    //   3231: aload #7
    //   3233: invokevirtual m_20186_ : ()D
    //   3236: aload #7
    //   3238: invokevirtual m_20206_ : ()F
    //   3241: f2d
    //   3242: ldc2_w 0.75
    //   3245: dmul
    //   3246: dadd
    //   3247: dload #28
    //   3249: invokestatic sin : (D)D
    //   3252: ldc2_w -1.0
    //   3255: dmul
    //   3256: dload #30
    //   3258: dmul
    //   3259: dadd
    //   3260: dstore #16
    //   3262: aload #7
    //   3264: invokevirtual m_20189_ : ()D
    //   3267: dload #26
    //   3269: invokestatic sin : (D)D
    //   3272: dload #28
    //   3274: invokestatic cos : (D)D
    //   3277: dmul
    //   3278: dload #30
    //   3280: dmul
    //   3281: dadd
    //   3282: dstore #12
    //   3284: aload #7
    //   3286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3289: ldc_w 'cnt6'
    //   3292: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3295: ldc2_w 6.0
    //   3298: dcmpl
    //   3299: iflt -> 3312
    //   3302: aload_0
    //   3303: aload #7
    //   3305: dconst_1
    //   3306: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   3309: goto -> 3319
    //   3312: aload_0
    //   3313: aload #7
    //   3315: dconst_0
    //   3316: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   3319: aload #7
    //   3321: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3324: ldc_w 'cnt6'
    //   3327: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3330: ldc2_w 4.0
    //   3333: dcmpg
    //   3334: ifge -> 3682
    //   3337: aload #7
    //   3339: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3342: ldc_w 'cnt5'
    //   3345: aload #7
    //   3347: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3350: ldc_w 'cnt5'
    //   3353: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3356: dconst_1
    //   3357: dadd
    //   3358: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3361: aload #7
    //   3363: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3366: ldc_w 'cnt5'
    //   3369: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3372: ldc2_w 20.0
    //   3375: dcmpl
    //   3376: ifle -> 3682
    //   3379: aload #7
    //   3381: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3384: ldc_w 'cnt4'
    //   3387: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3390: dconst_0
    //   3391: dcmpl
    //   3392: ifne -> 3521
    //   3395: aload #7
    //   3397: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3400: ldc_w 'cnt4'
    //   3403: dconst_1
    //   3404: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3407: aload #7
    //   3409: instanceof net/minecraft/world/entity/LivingEntity
    //   3412: ifeq -> 3462
    //   3415: aload #7
    //   3417: checkcast net/minecraft/world/entity/LivingEntity
    //   3420: astore #34
    //   3422: aload #34
    //   3424: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3427: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   3430: invokevirtual get : ()Ljava/lang/Object;
    //   3433: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3436: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3439: ifeq -> 3462
    //   3442: aload #34
    //   3444: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   3447: invokevirtual get : ()Ljava/lang/Object;
    //   3450: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3453: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3456: ldc2_w 215.0
    //   3459: invokevirtual m_22100_ : (D)V
    //   3462: aload #7
    //   3464: instanceof net/minecraft/world/entity/LivingEntity
    //   3467: ifeq -> 3515
    //   3470: aload #7
    //   3472: checkcast net/minecraft/world/entity/LivingEntity
    //   3475: astore #34
    //   3477: aload #34
    //   3479: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3482: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   3485: invokevirtual get : ()Ljava/lang/Object;
    //   3488: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3491: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3494: ifeq -> 3515
    //   3497: aload #34
    //   3499: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   3502: invokevirtual get : ()Ljava/lang/Object;
    //   3505: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3508: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3511: dconst_0
    //   3512: invokevirtual m_22100_ : (D)V
    //   3515: aload_0
    //   3516: aload #7
    //   3518: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   3521: aload #7
    //   3523: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3526: ldc_w 'cnt5'
    //   3529: dconst_0
    //   3530: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3533: aload #7
    //   3535: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3538: ldc_w 'cnt6'
    //   3541: aload #7
    //   3543: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3546: ldc_w 'cnt6'
    //   3549: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3552: dconst_1
    //   3553: dadd
    //   3554: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3557: aload #7
    //   3559: instanceof net/minecraft/world/entity/player/Player
    //   3562: ifeq -> 3622
    //   3565: aload #7
    //   3567: checkcast net/minecraft/world/entity/player/Player
    //   3570: astore #34
    //   3572: aload #34
    //   3574: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3577: invokevirtual m_5776_ : ()Z
    //   3580: ifne -> 3622
    //   3583: aload #34
    //   3585: aload #7
    //   3587: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3590: ldc_w 'cnt6'
    //   3593: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3596: invokestatic round : (D)J
    //   3599: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   3604: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   3607: invokevirtual getString : ()Ljava/lang/String;
    //   3610: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   3615: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   3618: iconst_0
    //   3619: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   3622: aload #7
    //   3624: instanceof net/minecraft/world/entity/player/Player
    //   3627: ifeq -> 3682
    //   3630: aload #7
    //   3632: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   3635: aconst_null
    //   3636: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   3639: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   3642: dup
    //   3643: invokespecial <init> : ()V
    //   3646: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   3649: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   3652: getfield PlayerCursePowerChange : D
    //   3655: ldc2_w 50.0
    //   3658: dsub
    //   3659: dstore #34
    //   3661: aload #7
    //   3663: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   3666: aconst_null
    //   3667: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   3670: dload #34
    //   3672: aload #7
    //   3674: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   3679: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   3682: aload #7
    //   3684: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3687: ldc_w 'cnt6'
    //   3690: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3693: ldc2_w 4.0
    //   3696: dcmpl
    //   3697: iflt -> 5362
    //   3700: aload #7
    //   3702: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3705: ldc_w 'cnt6'
    //   3708: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3711: ldc2_w 6.0
    //   3714: dcmpg
    //   3715: ifge -> 5362
    //   3718: aload #7
    //   3720: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3723: ldc_w 'cnt6'
    //   3726: ldc2_w 6.0
    //   3729: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3732: aload_0
    //   3733: instanceof net/minecraft/world/level/Level
    //   3736: ifeq -> 3770
    //   3739: aload_0
    //   3740: checkcast net/minecraft/world/level/Level
    //   3743: astore #34
    //   3745: aload #34
    //   3747: invokevirtual m_5776_ : ()Z
    //   3750: ifne -> 3770
    //   3753: aload #34
    //   3755: aconst_null
    //   3756: dload #18
    //   3758: dload #16
    //   3760: dload #12
    //   3762: fconst_0
    //   3763: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   3766: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   3769: pop
    //   3770: aload_0
    //   3771: instanceof net/minecraft/server/level/ServerLevel
    //   3774: ifeq -> 3812
    //   3777: aload_0
    //   3778: checkcast net/minecraft/server/level/ServerLevel
    //   3781: astore #34
    //   3783: aload #34
    //   3785: getstatic net/minecraft/core/particles/ParticleTypes.f_123747_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   3788: dload #18
    //   3790: dload #16
    //   3792: dload #12
    //   3794: bipush #10
    //   3796: ldc2_w 0.25
    //   3799: ldc2_w 0.25
    //   3802: ldc2_w 0.25
    //   3805: ldc2_w 1.5
    //   3808: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3811: pop
    //   3812: aload_0
    //   3813: instanceof net/minecraft/world/level/Level
    //   3816: ifeq -> 3911
    //   3819: aload_0
    //   3820: checkcast net/minecraft/world/level/Level
    //   3823: astore #34
    //   3825: aload #34
    //   3827: invokevirtual m_5776_ : ()Z
    //   3830: ifne -> 3875
    //   3833: aload #34
    //   3835: aconst_null
    //   3836: dload_1
    //   3837: dload_3
    //   3838: dload #5
    //   3840: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3843: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3846: new net/minecraft/resources/ResourceLocation
    //   3849: dup
    //   3850: ldc_w 'jujutsucraft:electric_shock'
    //   3853: invokespecial <init> : (Ljava/lang/String;)V
    //   3856: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3861: checkcast net/minecraft/sounds/SoundEvent
    //   3864: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3867: fconst_2
    //   3868: fconst_1
    //   3869: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3872: goto -> 3911
    //   3875: aload #34
    //   3877: dload_1
    //   3878: dload_3
    //   3879: dload #5
    //   3881: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3884: new net/minecraft/resources/ResourceLocation
    //   3887: dup
    //   3888: ldc_w 'jujutsucraft:electric_shock'
    //   3891: invokespecial <init> : (Ljava/lang/String;)V
    //   3894: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3899: checkcast net/minecraft/sounds/SoundEvent
    //   3902: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3905: fconst_2
    //   3906: fconst_1
    //   3907: iconst_0
    //   3908: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3911: goto -> 5362
    //   3914: aload #7
    //   3916: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3919: ldc_w 'cnt2'
    //   3922: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3925: dconst_0
    //   3926: dcmpl
    //   3927: ifne -> 4066
    //   3930: aload #7
    //   3932: instanceof net/minecraft/world/entity/player/Player
    //   3935: ifeq -> 3967
    //   3938: aload #7
    //   3940: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3943: ldc_w 'cnt6'
    //   3946: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3949: ldc2_w 6.0
    //   3952: dcmpl
    //   3953: iflt -> 4054
    //   3956: aload #7
    //   3958: invokevirtual m_6144_ : ()Z
    //   3961: ifeq -> 4054
    //   3964: goto -> 4037
    //   3967: aload #7
    //   3969: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruEntity
    //   3972: ifeq -> 4054
    //   3975: aload #7
    //   3977: instanceof net/minecraft/world/entity/LivingEntity
    //   3980: ifeq -> 3998
    //   3983: aload #7
    //   3985: checkcast net/minecraft/world/entity/LivingEntity
    //   3988: astore #34
    //   3990: aload #34
    //   3992: invokevirtual m_21223_ : ()F
    //   3995: goto -> 4001
    //   3998: ldc_w -1.0
    //   4001: f2d
    //   4002: aload #7
    //   4004: instanceof net/minecraft/world/entity/LivingEntity
    //   4007: ifeq -> 4025
    //   4010: aload #7
    //   4012: checkcast net/minecraft/world/entity/LivingEntity
    //   4015: astore #35
    //   4017: aload #35
    //   4019: invokevirtual m_21233_ : ()F
    //   4022: goto -> 4028
    //   4025: ldc_w -1.0
    //   4028: f2d
    //   4029: ldc2_w 0.4
    //   4032: dmul
    //   4033: dcmpg
    //   4034: ifge -> 4054
    //   4037: aload #7
    //   4039: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4042: ldc_w 'cnt2'
    //   4045: ldc2_w 2.0
    //   4048: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4051: goto -> 4066
    //   4054: aload #7
    //   4056: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4059: ldc_w 'cnt2'
    //   4062: dconst_1
    //   4063: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4066: aload #7
    //   4068: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4071: ldc_w 'cnt2'
    //   4074: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4077: dconst_1
    //   4078: dcmpl
    //   4079: ifne -> 4236
    //   4082: aload #7
    //   4084: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4087: ldc 'cnt1'
    //   4089: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4092: ldc2_w 21.0
    //   4095: dcmpl
    //   4096: ifne -> 4213
    //   4099: aload #7
    //   4101: instanceof net/minecraft/world/entity/LivingEntity
    //   4104: ifeq -> 4154
    //   4107: aload #7
    //   4109: checkcast net/minecraft/world/entity/LivingEntity
    //   4112: astore #34
    //   4114: aload #34
    //   4116: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   4119: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   4122: invokevirtual get : ()Ljava/lang/Object;
    //   4125: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   4128: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   4131: ifeq -> 4154
    //   4134: aload #34
    //   4136: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   4139: invokevirtual get : ()Ljava/lang/Object;
    //   4142: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   4145: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   4148: ldc2_w 215.0
    //   4151: invokevirtual m_22100_ : (D)V
    //   4154: aload #7
    //   4156: instanceof net/minecraft/world/entity/LivingEntity
    //   4159: ifeq -> 4207
    //   4162: aload #7
    //   4164: checkcast net/minecraft/world/entity/LivingEntity
    //   4167: astore #34
    //   4169: aload #34
    //   4171: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   4174: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   4177: invokevirtual get : ()Ljava/lang/Object;
    //   4180: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   4183: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   4186: ifeq -> 4207
    //   4189: aload #34
    //   4191: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   4194: invokevirtual get : ()Ljava/lang/Object;
    //   4197: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   4200: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   4203: dconst_1
    //   4204: invokevirtual m_22100_ : (D)V
    //   4207: aload_0
    //   4208: aload #7
    //   4210: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   4213: aload #7
    //   4215: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4218: ldc 'cnt1'
    //   4220: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4223: ldc2_w 28.0
    //   4226: dcmpl
    //   4227: ifne -> 4370
    //   4230: iconst_1
    //   4231: istore #8
    //   4233: goto -> 4370
    //   4236: aload #7
    //   4238: instanceof net/minecraft/world/entity/LivingEntity
    //   4241: ifeq -> 4291
    //   4244: aload #7
    //   4246: checkcast net/minecraft/world/entity/LivingEntity
    //   4249: astore #34
    //   4251: aload #34
    //   4253: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   4256: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   4259: invokevirtual get : ()Ljava/lang/Object;
    //   4262: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   4265: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   4268: ifeq -> 4291
    //   4271: aload #34
    //   4273: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   4276: invokevirtual get : ()Ljava/lang/Object;
    //   4279: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   4282: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   4285: ldc2_w 2015.0
    //   4288: invokevirtual m_22100_ : (D)V
    //   4291: aload #7
    //   4293: instanceof net/minecraft/world/entity/LivingEntity
    //   4296: ifeq -> 4344
    //   4299: aload #7
    //   4301: checkcast net/minecraft/world/entity/LivingEntity
    //   4304: astore #34
    //   4306: aload #34
    //   4308: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   4311: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   4314: invokevirtual get : ()Ljava/lang/Object;
    //   4317: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   4320: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   4323: ifeq -> 4344
    //   4326: aload #34
    //   4328: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   4331: invokevirtual get : ()Ljava/lang/Object;
    //   4334: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   4337: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   4340: dconst_0
    //   4341: invokevirtual m_22100_ : (D)V
    //   4344: aload_0
    //   4345: aload #7
    //   4347: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   4350: aload #7
    //   4352: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4355: ldc 'cnt1'
    //   4357: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4360: ldc2_w 21.0
    //   4363: dcmpl
    //   4364: ifne -> 4370
    //   4367: iconst_1
    //   4368: istore #8
    //   4370: iload #8
    //   4372: ifeq -> 5333
    //   4375: aload #7
    //   4377: invokevirtual m_146908_ : ()F
    //   4380: ldc 90.0
    //   4382: fadd
    //   4383: f2d
    //   4384: invokestatic toRadians : (D)D
    //   4387: dstore #26
    //   4389: aload #7
    //   4391: invokevirtual m_146909_ : ()F
    //   4394: f2d
    //   4395: invokestatic toRadians : (D)D
    //   4398: dstore #28
    //   4400: ldc2_w 1.5
    //   4403: aload #7
    //   4405: invokevirtual m_20205_ : ()F
    //   4408: f2d
    //   4409: dadd
    //   4410: dstore #30
    //   4412: aload #7
    //   4414: invokevirtual m_20185_ : ()D
    //   4417: dload #26
    //   4419: invokestatic cos : (D)D
    //   4422: dload #28
    //   4424: invokestatic cos : (D)D
    //   4427: dmul
    //   4428: dload #30
    //   4430: dmul
    //   4431: dadd
    //   4432: dstore #18
    //   4434: aload #7
    //   4436: invokevirtual m_20186_ : ()D
    //   4439: aload #7
    //   4441: invokevirtual m_20206_ : ()F
    //   4444: f2d
    //   4445: ldc2_w 0.75
    //   4448: dmul
    //   4449: dadd
    //   4450: dload #28
    //   4452: invokestatic sin : (D)D
    //   4455: ldc2_w -1.0
    //   4458: dmul
    //   4459: dload #30
    //   4461: dmul
    //   4462: dadd
    //   4463: dstore #16
    //   4465: aload #7
    //   4467: invokevirtual m_20189_ : ()D
    //   4470: dload #26
    //   4472: invokestatic sin : (D)D
    //   4475: dload #28
    //   4477: invokestatic cos : (D)D
    //   4480: dmul
    //   4481: dload #30
    //   4483: dmul
    //   4484: dadd
    //   4485: dstore #12
    //   4487: sipush #400
    //   4490: aload #7
    //   4492: instanceof net/minecraft/world/entity/LivingEntity
    //   4495: ifeq -> 4530
    //   4498: aload #7
    //   4500: checkcast net/minecraft/world/entity/LivingEntity
    //   4503: astore #34
    //   4505: aload #34
    //   4507: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   4510: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4513: ifeq -> 4530
    //   4516: aload #34
    //   4518: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   4521: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   4524: invokevirtual m_19564_ : ()I
    //   4527: goto -> 4531
    //   4530: iconst_0
    //   4531: bipush #40
    //   4533: imul
    //   4534: iadd
    //   4535: i2d
    //   4536: dstore #20
    //   4538: aload_0
    //   4539: instanceof net/minecraft/server/level/ServerLevel
    //   4542: ifeq -> 5333
    //   4545: aload_0
    //   4546: checkcast net/minecraft/server/level/ServerLevel
    //   4549: astore #34
    //   4551: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.PURPLE : Lnet/minecraftforge/registries/RegistryObject;
    //   4554: invokevirtual get : ()Ljava/lang/Object;
    //   4557: checkcast net/minecraft/world/entity/EntityType
    //   4560: aload #34
    //   4562: aconst_null
    //   4563: aconst_null
    //   4564: dload #18
    //   4566: dload #16
    //   4568: dload #12
    //   4570: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   4573: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   4576: iconst_0
    //   4577: iconst_0
    //   4578: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   4581: astore #35
    //   4583: aload #35
    //   4585: ifnull -> 5333
    //   4588: aload #35
    //   4590: aload_0
    //   4591: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   4596: invokeinterface m_188501_ : ()F
    //   4601: ldc 360.0
    //   4603: fmul
    //   4604: invokevirtual m_146922_ : (F)V
    //   4607: aload #7
    //   4609: aload #35
    //   4611: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   4614: aload #35
    //   4616: astore #36
    //   4618: aload #36
    //   4620: aload #7
    //   4622: invokevirtual m_146908_ : ()F
    //   4625: invokevirtual m_146922_ : (F)V
    //   4628: aload #36
    //   4630: aload #7
    //   4632: invokevirtual m_146909_ : ()F
    //   4635: invokevirtual m_146926_ : (F)V
    //   4638: aload #36
    //   4640: aload #36
    //   4642: invokevirtual m_146908_ : ()F
    //   4645: invokevirtual m_5618_ : (F)V
    //   4648: aload #36
    //   4650: aload #36
    //   4652: invokevirtual m_146908_ : ()F
    //   4655: invokevirtual m_5616_ : (F)V
    //   4658: aload #36
    //   4660: aload #36
    //   4662: invokevirtual m_146908_ : ()F
    //   4665: putfield f_19859_ : F
    //   4668: aload #36
    //   4670: aload #36
    //   4672: invokevirtual m_146909_ : ()F
    //   4675: putfield f_19860_ : F
    //   4678: aload #36
    //   4680: instanceof net/minecraft/world/entity/LivingEntity
    //   4683: ifeq -> 4713
    //   4686: aload #36
    //   4688: checkcast net/minecraft/world/entity/LivingEntity
    //   4691: astore #37
    //   4693: aload #37
    //   4695: aload #37
    //   4697: invokevirtual m_146908_ : ()F
    //   4700: putfield f_20884_ : F
    //   4703: aload #37
    //   4705: aload #37
    //   4707: invokevirtual m_146908_ : ()F
    //   4710: putfield f_20886_ : F
    //   4713: aload #35
    //   4715: instanceof net/minecraft/world/entity/LivingEntity
    //   4718: ifeq -> 4755
    //   4721: aload #35
    //   4723: checkcast net/minecraft/world/entity/LivingEntity
    //   4726: astore #36
    //   4728: aload #36
    //   4730: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   4733: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   4736: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   4739: ifeq -> 4755
    //   4742: aload #36
    //   4744: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   4747: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   4750: dload #20
    //   4752: invokevirtual m_22100_ : (D)V
    //   4755: aload #35
    //   4757: instanceof net/minecraft/world/entity/LivingEntity
    //   4760: ifeq -> 4778
    //   4763: aload #35
    //   4765: checkcast net/minecraft/world/entity/LivingEntity
    //   4768: astore #36
    //   4770: aload #36
    //   4772: dload #20
    //   4774: d2f
    //   4775: invokevirtual m_21153_ : (F)V
    //   4778: aload #35
    //   4780: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4783: ldc_w 'cnt6'
    //   4786: aload #7
    //   4788: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4791: ldc_w 'cnt6'
    //   4794: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4797: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4800: aload #7
    //   4802: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4805: ldc_w 'cnt6'
    //   4808: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4811: ldc2_w 4.0
    //   4814: dcmpl
    //   4815: iflt -> 4910
    //   4818: aload #35
    //   4820: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4823: ldc_w 'size'
    //   4826: ldc2_w 8.0
    //   4829: ldc2_w 0.5
    //   4832: aload #7
    //   4834: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4837: ldc_w 'cnt6'
    //   4840: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4843: ldc2_w 0.5
    //   4846: dmul
    //   4847: dadd
    //   4848: dmul
    //   4849: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4852: aload #35
    //   4854: instanceof net/minecraft/world/entity/LivingEntity
    //   4857: ifeq -> 4907
    //   4860: aload #35
    //   4862: checkcast net/minecraft/world/entity/LivingEntity
    //   4865: astore #36
    //   4867: aload #36
    //   4869: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   4872: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   4875: invokevirtual get : ()Ljava/lang/Object;
    //   4878: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   4881: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   4884: ifeq -> 4907
    //   4887: aload #36
    //   4889: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   4892: invokevirtual get : ()Ljava/lang/Object;
    //   4895: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   4898: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   4901: ldc2_w 5.0
    //   4904: invokevirtual m_22100_ : (D)V
    //   4907: goto -> 4999
    //   4910: aload #35
    //   4912: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4915: ldc_w 'size'
    //   4918: ldc2_w 8.0
    //   4921: ldc2_w 0.5
    //   4924: aload #7
    //   4926: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4929: ldc_w 'cnt6'
    //   4932: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4935: ldc2_w 0.2
    //   4938: dmul
    //   4939: dadd
    //   4940: dmul
    //   4941: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4944: aload #35
    //   4946: instanceof net/minecraft/world/entity/LivingEntity
    //   4949: ifeq -> 4999
    //   4952: aload #35
    //   4954: checkcast net/minecraft/world/entity/LivingEntity
    //   4957: astore #36
    //   4959: aload #36
    //   4961: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   4964: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   4967: invokevirtual get : ()Ljava/lang/Object;
    //   4970: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   4973: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   4976: ifeq -> 4999
    //   4979: aload #36
    //   4981: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   4984: invokevirtual get : ()Ljava/lang/Object;
    //   4987: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   4990: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   4993: ldc2_w 5.0
    //   4996: invokevirtual m_22100_ : (D)V
    //   4999: aload #7
    //   5001: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5004: ldc_w 'cnt2'
    //   5007: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5010: ldc2_w 2.0
    //   5013: dcmpl
    //   5014: ifne -> 5158
    //   5017: aload #35
    //   5019: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5022: ldc_w 'size'
    //   5025: ldc2_w 5.0
    //   5028: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   5031: aload #35
    //   5033: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5036: ldc_w 'cnt6'
    //   5039: aload #7
    //   5041: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5044: ldc_w 'cnt6'
    //   5047: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5050: ldc2_w 4.0
    //   5053: dsub
    //   5054: ldc2_w 2.0
    //   5057: invokestatic max : (DD)D
    //   5060: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   5063: aload #35
    //   5065: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5068: ldc_w 'OWNER_UUID'
    //   5071: ldc_w ''
    //   5074: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   5077: aload #35
    //   5079: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5082: ldc_w 'explode'
    //   5085: iconst_1
    //   5086: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   5089: aload #35
    //   5091: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5094: ldc_w 'betrayal'
    //   5097: iconst_1
    //   5098: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   5101: aload #7
    //   5103: invokevirtual m_20185_ : ()D
    //   5106: dstore #18
    //   5108: aload #7
    //   5110: invokevirtual m_20186_ : ()D
    //   5113: ldc2_w 2.0
    //   5116: dadd
    //   5117: aload #7
    //   5119: invokevirtual m_20206_ : ()F
    //   5122: f2d
    //   5123: dadd
    //   5124: aload #35
    //   5126: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5129: ldc_w 'size'
    //   5132: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5135: ldc2_w 5.0
    //   5138: invokestatic max : (DD)D
    //   5141: ldc2_w 0.2
    //   5144: dmul
    //   5145: dadd
    //   5146: dstore #16
    //   5148: aload #7
    //   5150: invokevirtual m_20189_ : ()D
    //   5153: dstore #12
    //   5155: goto -> 5271
    //   5158: ldc2_w 2.0
    //   5161: aload #7
    //   5163: invokevirtual m_20205_ : ()F
    //   5166: f2d
    //   5167: aload #35
    //   5169: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5172: ldc_w 'size'
    //   5175: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5178: ldc2_w 5.0
    //   5181: invokestatic max : (DD)D
    //   5184: ldc2_w 0.2
    //   5187: dmul
    //   5188: dadd
    //   5189: ldc2_w 0.75
    //   5192: dmul
    //   5193: dadd
    //   5194: dstore #30
    //   5196: aload #7
    //   5198: invokevirtual m_20185_ : ()D
    //   5201: dload #26
    //   5203: invokestatic cos : (D)D
    //   5206: dload #28
    //   5208: invokestatic cos : (D)D
    //   5211: dmul
    //   5212: dload #30
    //   5214: dmul
    //   5215: dadd
    //   5216: dstore #18
    //   5218: aload #7
    //   5220: invokevirtual m_20186_ : ()D
    //   5223: aload #7
    //   5225: invokevirtual m_20206_ : ()F
    //   5228: f2d
    //   5229: ldc2_w 0.75
    //   5232: dmul
    //   5233: dadd
    //   5234: dload #28
    //   5236: invokestatic sin : (D)D
    //   5239: ldc2_w -1.0
    //   5242: dmul
    //   5243: dload #30
    //   5245: dmul
    //   5246: dadd
    //   5247: dstore #16
    //   5249: aload #7
    //   5251: invokevirtual m_20189_ : ()D
    //   5254: dload #26
    //   5256: invokestatic sin : (D)D
    //   5259: dload #28
    //   5261: invokestatic cos : (D)D
    //   5264: dmul
    //   5265: dload #30
    //   5267: dmul
    //   5268: dadd
    //   5269: dstore #12
    //   5271: aload #35
    //   5273: astore #36
    //   5275: aload #36
    //   5277: dload #18
    //   5279: dload #16
    //   5281: dload #12
    //   5283: invokevirtual m_6021_ : (DDD)V
    //   5286: aload #36
    //   5288: instanceof net/minecraft/server/level/ServerPlayer
    //   5291: ifeq -> 5325
    //   5294: aload #36
    //   5296: checkcast net/minecraft/server/level/ServerPlayer
    //   5299: astore #37
    //   5301: aload #37
    //   5303: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   5306: dload #18
    //   5308: dload #16
    //   5310: dload #12
    //   5312: aload #36
    //   5314: invokevirtual m_146908_ : ()F
    //   5317: aload #36
    //   5319: invokevirtual m_146909_ : ()F
    //   5322: invokevirtual m_9774_ : (DDDFF)V
    //   5325: aload #34
    //   5327: aload #35
    //   5329: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   5332: pop
    //   5333: aload #7
    //   5335: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5338: ldc 'cnt1'
    //   5340: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5343: ldc2_w 66.0
    //   5346: dcmpl
    //   5347: ifle -> 5362
    //   5350: aload #7
    //   5352: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5355: ldc_w 'skill'
    //   5358: dconst_0
    //   5359: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   5362: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #41	-> 0
    //   #42	-> 5
    //   #43	-> 6
    //   #44	-> 9
    //   #45	-> 12
    //   #46	-> 15
    //   #47	-> 18
    //   #48	-> 21
    //   #49	-> 24
    //   #50	-> 27
    //   #51	-> 30
    //   #52	-> 33
    //   #53	-> 36
    //   #54	-> 39
    //   #55	-> 42
    //   #56	-> 45
    //   #57	-> 48
    //   #58	-> 55
    //   #59	-> 77
    //   #60	-> 103
    //   #61	-> 139
    //   #62	-> 169
    //   #63	-> 196
    //   #64	-> 256
    //   #62	-> 285
    //   #66	-> 288
    //   #67	-> 310
    //   #68	-> 332
    //   #69	-> 354
    //   #70	-> 380
    //   #71	-> 401
    //   #72	-> 416
    //   #73	-> 466
    //   #74	-> 477
    //   #75	-> 494
    //   #76	-> 504
    //   #77	-> 526
    //   #78	-> 557
    //   #79	-> 579
    //   #80	-> 592
    //   #81	-> 624
    //   #82	-> 629
    //   #83	-> 648
    //   #85	-> 655
    //   #86	-> 659
    //   #87	-> 678
    //   #88	-> 729
    //   #87	-> 758
    //   #92	-> 762
    //   #93	-> 766
    //   #94	-> 776
    //   #95	-> 786
    //   #96	-> 796
    //   #97	-> 806
    //   #98	-> 816
    //   #99	-> 826
    //   #100	-> 841
    //   #101	-> 851
    //   #104	-> 861
    //   #105	-> 890
    //   #106	-> 903
    //   #107	-> 918
    //   #108	-> 926
    //   #109	-> 961
    //   #110	-> 981
    //   #111	-> 996
    //   #112	-> 1011
    //   #115	-> 1019
    //   #116	-> 1036
    //   #117	-> 1046
    //   #118	-> 1068
    //   #119	-> 1099
    //   #120	-> 1121
    //   #121	-> 1134
    //   #122	-> 1166
    //   #123	-> 1171
    //   #124	-> 1190
    //   #126	-> 1197
    //   #127	-> 1201
    //   #128	-> 1220
    //   #129	-> 1271
    //   #128	-> 1300
    //   #133	-> 1304
    //   #134	-> 1308
    //   #135	-> 1318
    //   #136	-> 1328
    //   #137	-> 1338
    //   #138	-> 1348
    //   #139	-> 1358
    //   #140	-> 1368
    //   #141	-> 1383
    //   #142	-> 1393
    //   #145	-> 1403
    //   #146	-> 1432
    //   #147	-> 1445
    //   #148	-> 1460
    //   #149	-> 1468
    //   #150	-> 1503
    //   #151	-> 1523
    //   #152	-> 1538
    //   #153	-> 1553
    //   #157	-> 1561
    //   #158	-> 1594
    //   #159	-> 1629
    //   #160	-> 1649
    //   #161	-> 1684
    //   #162	-> 1702
    //   #164	-> 1708
    //   #166	-> 1725
    //   #167	-> 1738
    //   #168	-> 1770
    //   #169	-> 1801
    //   #170	-> 1808
    //   #171	-> 1834
    //   #172	-> 1877
    //   #173	-> 1904
    //   #174	-> 1907
    //   #175	-> 1915
    //   #176	-> 1955
    //   #177	-> 1963
    //   #179	-> 2003
    //   #181	-> 2006
    //   #182	-> 2011
    //   #183	-> 2022
    //   #184	-> 2032
    //   #185	-> 2054
    //   #186	-> 2085
    //   #188	-> 2107
    //   #189	-> 2111
    //   #190	-> 2122
    //   #191	-> 2137
    //   #197	-> 2161
    //   #199	-> 2164
    //   #200	-> 2181
    //   #201	-> 2194
    //   #204	-> 2223
    //   #205	-> 2240
    //   #206	-> 2257
    //   #207	-> 2273
    //   #208	-> 2289
    //   #209	-> 2304
    //   #210	-> 2365
    //   #209	-> 2392
    //   #208	-> 2395
    //   #212	-> 2401
    //   #213	-> 2416
    //   #212	-> 2481
    //   #215	-> 2487
    //   #216	-> 2505
    //   #217	-> 2515
    //   #218	-> 2528
    //   #219	-> 2536
    //   #221	-> 2578
    //   #224	-> 2614
    //   #225	-> 2629
    //   #226	-> 2674
    //   #225	-> 2698
    //   #224	-> 2701
    //   #228	-> 2707
    //   #229	-> 2722
    //   #230	-> 2769
    //   #229	-> 2793
    //   #228	-> 2796
    //   #236	-> 2802
    //   #237	-> 2832
    //   #238	-> 2844
    //   #239	-> 2857
    //   #240	-> 2895
    //   #241	-> 2933
    //   #242	-> 2969
    //   #243	-> 3007
    //   #244	-> 3036
    //   #248	-> 3048
    //   #249	-> 3056
    //   #251	-> 3068
    //   #252	-> 3086
    //   #255	-> 3098
    //   #256	-> 3112
    //   #257	-> 3125
    //   #258	-> 3151
    //   #259	-> 3172
    //   #260	-> 3186
    //   #261	-> 3197
    //   #262	-> 3209
    //   #263	-> 3231
    //   #264	-> 3262
    //   #265	-> 3284
    //   #266	-> 3302
    //   #268	-> 3312
    //   #270	-> 3319
    //   #271	-> 3337
    //   #272	-> 3361
    //   #273	-> 3379
    //   #274	-> 3395
    //   #275	-> 3407
    //   #276	-> 3442
    //   #277	-> 3462
    //   #278	-> 3497
    //   #279	-> 3515
    //   #281	-> 3521
    //   #282	-> 3533
    //   #283	-> 3557
    //   #284	-> 3583
    //   #285	-> 3622
    //   #287	-> 3630
    //   #288	-> 3661
    //   #296	-> 3682
    //   #297	-> 3700
    //   #298	-> 3718
    //   #299	-> 3732
    //   #300	-> 3753
    //   #301	-> 3770
    //   #302	-> 3783
    //   #303	-> 3812
    //   #304	-> 3825
    //   #305	-> 3833
    //   #307	-> 3875
    //   #315	-> 3914
    //   #316	-> 3930
    //   #317	-> 3940
    //   #318	-> 3975
    //   #319	-> 4037
    //   #321	-> 4054
    //   #324	-> 4066
    //   #325	-> 4082
    //   #326	-> 4099
    //   #327	-> 4134
    //   #328	-> 4154
    //   #329	-> 4189
    //   #330	-> 4207
    //   #332	-> 4213
    //   #333	-> 4230
    //   #336	-> 4236
    //   #337	-> 4271
    //   #338	-> 4291
    //   #339	-> 4326
    //   #340	-> 4344
    //   #341	-> 4350
    //   #342	-> 4367
    //   #345	-> 4370
    //   #346	-> 4375
    //   #347	-> 4389
    //   #348	-> 4400
    //   #349	-> 4412
    //   #350	-> 4434
    //   #351	-> 4465
    //   #352	-> 4487
    //   #353	-> 4538
    //   #354	-> 4551
    //   #355	-> 4583
    //   #356	-> 4588
    //   #357	-> 4607
    //   #359	-> 4614
    //   #360	-> 4618
    //   #361	-> 4628
    //   #362	-> 4638
    //   #363	-> 4648
    //   #364	-> 4658
    //   #365	-> 4668
    //   #366	-> 4678
    //   #367	-> 4693
    //   #368	-> 4703
    //   #371	-> 4713
    //   #372	-> 4742
    //   #373	-> 4755
    //   #374	-> 4770
    //   #375	-> 4778
    //   #376	-> 4800
    //   #377	-> 4818
    //   #378	-> 4852
    //   #379	-> 4887
    //   #381	-> 4910
    //   #382	-> 4944
    //   #383	-> 4979
    //   #385	-> 4999
    //   #386	-> 5017
    //   #387	-> 5031
    //   #388	-> 5063
    //   #389	-> 5077
    //   #390	-> 5089
    //   #391	-> 5101
    //   #392	-> 5108
    //   #393	-> 5148
    //   #395	-> 5158
    //   #396	-> 5196
    //   #397	-> 5218
    //   #398	-> 5249
    //   #401	-> 5271
    //   #402	-> 5275
    //   #403	-> 5286
    //   #404	-> 5301
    //   #406	-> 5325
    //   #410	-> 5333
    //   #411	-> 5350
    //   #415	-> 5362
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   92	47	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   154	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   184	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   211	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   238	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   271	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   369	32	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   433	25	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   659	103	36	_ent	Lnet/minecraft/world/entity/Entity;
    //   841	20	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   766	95	36	_ent	Lnet/minecraft/world/entity/Entity;
    //   876	27	36	_livingEntity38	Lnet/minecraft/world/entity/LivingEntity;
    //   918	8	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   941	40	36	_livingEntity42	Lnet/minecraft/world/entity/LivingEntity;
    //   996	15	36	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/RedEntity;
    //   624	395	35	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   592	427	34	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1201	103	36	_ent	Lnet/minecraft/world/entity/Entity;
    //   1383	20	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1308	95	36	_ent	Lnet/minecraft/world/entity/Entity;
    //   1418	27	36	_livingEntity60	Lnet/minecraft/world/entity/LivingEntity;
    //   1460	8	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1483	40	36	_livingEntity64	Lnet/minecraft/world/entity/LivingEntity;
    //   1538	15	36	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/BlueEntity;
    //   1166	395	35	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1134	427	34	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1609	40	34	_livingEntity70	Lnet/minecraft/world/entity/LivingEntity;
    //   1664	38	34	_livingEntity71	Lnet/minecraft/world/entity/LivingEntity;
    //   1849	20	38	_datEntL76	Lnet/mcreator/jujutsucraft/entity/RedEntity;
    //   1884	20	39	_datEntL77	Lnet/mcreator/jujutsucraft/entity/BlueEntity;
    //   2137	24	41	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2111	50	40	_ent	Lnet/minecraft/world/entity/Entity;
    //   1801	360	37	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1738	426	34	_center	Lnet/minecraft/world/phys/Vec3;
    //   1770	394	35	_entfound	Ljava/util/List;
    //   2194	26	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2292	109	34	index0	I
    //   2404	83	34	index1	I
    //   2528	86	34	_level	Lnet/minecraft/world/level/Level;
    //   2617	90	34	index2	I
    //   2710	92	34	index3	I
    //   2817	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2872	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2910	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2948	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2984	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   3022	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   3140	32	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3422	40	34	_livingEntity162	Lnet/minecraft/world/entity/LivingEntity;
    //   3477	38	34	_livingEntity163	Lnet/minecraft/world/entity/LivingEntity;
    //   3572	50	34	_player	Lnet/minecraft/world/entity/player/Player;
    //   3661	21	34	_setval	D
    //   3745	25	34	_level	Lnet/minecraft/world/level/Level;
    //   3783	29	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3825	86	34	_level	Lnet/minecraft/world/level/Level;
    //   3990	8	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   4017	8	35	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   4114	40	34	_livingEntity188	Lnet/minecraft/world/entity/LivingEntity;
    //   4169	38	34	_livingEntity189	Lnet/minecraft/world/entity/LivingEntity;
    //   4251	40	34	_livingEntity191	Lnet/minecraft/world/entity/LivingEntity;
    //   4306	38	34	_livingEntity192	Lnet/minecraft/world/entity/LivingEntity;
    //   4505	25	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   4693	20	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   4618	95	36	_ent	Lnet/minecraft/world/entity/Entity;
    //   4728	27	36	_livingEntity208	Lnet/minecraft/world/entity/LivingEntity;
    //   4770	8	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   4867	40	36	_livingEntity219	Lnet/minecraft/world/entity/LivingEntity;
    //   4959	40	36	_livingEntity224	Lnet/minecraft/world/entity/LivingEntity;
    //   5301	24	37	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   5275	50	36	_ent	Lnet/minecraft/world/entity/Entity;
    //   4583	750	35	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   4551	782	34	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	5363	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	5363	1	x	D
    //   0	5363	3	y	D
    //   0	5363	5	z	D
    //   0	5363	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	5354	8	logic_a	Z
    //   12	5351	9	big	Z
    //   15	5348	10	rnd	D
    //   18	5345	12	z_pos	D
    //   21	5342	14	dis	D
    //   24	5339	16	y_pos	D
    //   27	5336	18	x_pos	D
    //   30	5333	20	HP	D
    //   33	5330	22	rad	D
    //   36	5327	24	rad_now	D
    //   39	5324	26	yaw	D
    //   42	5321	28	pitch	D
    //   45	5318	30	distance	D
    //   48	5315	32	range	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1770	394	35	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\HollowPurpleProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */