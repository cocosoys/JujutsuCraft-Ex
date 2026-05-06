package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class ThinIceBreakerProcedure {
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
    //   48: dconst_0
    //   49: dstore #34
    //   51: dconst_0
    //   52: dstore #36
    //   54: dconst_0
    //   55: dstore #38
    //   57: dconst_0
    //   58: dstore #40
    //   60: dconst_0
    //   61: dstore #42
    //   63: dconst_0
    //   64: dstore #44
    //   66: dconst_0
    //   67: dstore #46
    //   69: aload #7
    //   71: instanceof net/minecraft/world/entity/player/Player
    //   74: istore #9
    //   76: dconst_1
    //   77: dconst_1
    //   78: aload #7
    //   80: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   83: ldc 'cnt6'
    //   85: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   88: ldc2_w 0.1
    //   91: dmul
    //   92: dadd
    //   93: dmul
    //   94: dstore #30
    //   96: aload #7
    //   98: instanceof net/minecraft/world/entity/LivingEntity
    //   101: ifeq -> 136
    //   104: aload #7
    //   106: checkcast net/minecraft/world/entity/LivingEntity
    //   109: astore #48
    //   111: aload #48
    //   113: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   116: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   119: ifeq -> 136
    //   122: aload #48
    //   124: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   127: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   130: invokevirtual m_19564_ : ()I
    //   133: goto -> 137
    //   136: iconst_0
    //   137: bipush #50
    //   139: invokestatic min : (II)I
    //   142: i2d
    //   143: dstore #24
    //   145: aload #7
    //   147: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   150: dconst_1
    //   151: dload #24
    //   153: ldc2_w 0.025
    //   156: dmul
    //   157: dadd
    //   158: dmul
    //   159: dstore #26
    //   161: aload #7
    //   163: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   166: ldc 'cnt1'
    //   168: aload #7
    //   170: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   173: ldc 'cnt1'
    //   175: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   178: dconst_1
    //   179: dadd
    //   180: invokestatic round : (D)J
    //   183: l2d
    //   184: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   187: aload #7
    //   189: instanceof net/minecraft/world/entity/LivingEntity
    //   192: ifeq -> 249
    //   195: aload #7
    //   197: checkcast net/minecraft/world/entity/LivingEntity
    //   200: astore #48
    //   202: aload #48
    //   204: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   207: invokevirtual m_5776_ : ()Z
    //   210: ifne -> 249
    //   213: aload #48
    //   215: new net/minecraft/world/effect/MobEffectInstance
    //   218: dup
    //   219: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   222: invokevirtual get : ()Ljava/lang/Object;
    //   225: checkcast net/minecraft/world/effect/MobEffect
    //   228: aload #7
    //   230: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   233: ldc 'COOLDOWN_TICKS'
    //   235: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   238: d2i
    //   239: iconst_0
    //   240: iconst_0
    //   241: iconst_0
    //   242: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   245: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   248: pop
    //   249: aload #7
    //   251: instanceof net/minecraft/world/entity/Mob
    //   254: ifeq -> 272
    //   257: aload #7
    //   259: checkcast net/minecraft/world/entity/Mob
    //   262: astore #48
    //   264: aload #48
    //   266: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   269: goto -> 273
    //   272: aconst_null
    //   273: instanceof net/minecraft/world/entity/LivingEntity
    //   276: ifeq -> 410
    //   279: aload #7
    //   281: instanceof net/minecraft/world/entity/Mob
    //   284: ifeq -> 302
    //   287: aload #7
    //   289: checkcast net/minecraft/world/entity/Mob
    //   292: astore #49
    //   294: aload #49
    //   296: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   299: goto -> 303
    //   302: aconst_null
    //   303: invokevirtual m_20185_ : ()D
    //   306: dstore #10
    //   308: aload #7
    //   310: instanceof net/minecraft/world/entity/Mob
    //   313: ifeq -> 331
    //   316: aload #7
    //   318: checkcast net/minecraft/world/entity/Mob
    //   321: astore #50
    //   323: aload #50
    //   325: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   328: goto -> 332
    //   331: aconst_null
    //   332: invokevirtual m_20186_ : ()D
    //   335: aload #7
    //   337: instanceof net/minecraft/world/entity/Mob
    //   340: ifeq -> 358
    //   343: aload #7
    //   345: checkcast net/minecraft/world/entity/Mob
    //   348: astore #49
    //   350: aload #49
    //   352: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   355: goto -> 359
    //   358: aconst_null
    //   359: invokevirtual m_20206_ : ()F
    //   362: f2d
    //   363: ldc2_w 0.5
    //   366: dmul
    //   367: dadd
    //   368: dstore #12
    //   370: aload #7
    //   372: instanceof net/minecraft/world/entity/Mob
    //   375: ifeq -> 393
    //   378: aload #7
    //   380: checkcast net/minecraft/world/entity/Mob
    //   383: astore #49
    //   385: aload #49
    //   387: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   390: goto -> 394
    //   393: aconst_null
    //   394: invokevirtual m_20189_ : ()D
    //   397: dstore #14
    //   399: dload #10
    //   401: dload #12
    //   403: dload #14
    //   405: aload #7
    //   407: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   410: aload #7
    //   412: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   415: ldc 'cnt1'
    //   417: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   420: ldc2_w 10.0
    //   423: dcmpg
    //   424: ifgt -> 1319
    //   427: aload #7
    //   429: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   432: dstore #22
    //   434: aload #7
    //   436: instanceof net/minecraft/world/entity/Mob
    //   439: ifeq -> 457
    //   442: aload #7
    //   444: checkcast net/minecraft/world/entity/Mob
    //   447: astore #48
    //   449: aload #48
    //   451: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   454: goto -> 458
    //   457: aconst_null
    //   458: instanceof net/minecraft/world/entity/LivingEntity
    //   461: ifeq -> 670
    //   464: aload #7
    //   466: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   469: ldc 'PRESS_Z'
    //   471: iconst_0
    //   472: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   475: dload #22
    //   477: ldc2_w 3.0
    //   480: dcmpg
    //   481: ifge -> 535
    //   484: aload #7
    //   486: instanceof net/minecraft/world/entity/Mob
    //   489: ifeq -> 507
    //   492: aload #7
    //   494: checkcast net/minecraft/world/entity/Mob
    //   497: astore #49
    //   499: aload #49
    //   501: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   504: goto -> 508
    //   507: aconst_null
    //   508: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   511: ldc 'skill'
    //   513: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   516: dconst_0
    //   517: dcmpl
    //   518: ifne -> 642
    //   521: aload #7
    //   523: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   526: ldc 'PRESS_Z'
    //   528: iconst_1
    //   529: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   532: goto -> 642
    //   535: aload #7
    //   537: instanceof net/mcreator/jujutsucraft/entity/UroTakakoEntity
    //   540: ifne -> 617
    //   543: aload #7
    //   545: instanceof net/minecraft/world/entity/Mob
    //   548: ifeq -> 566
    //   551: aload #7
    //   553: checkcast net/minecraft/world/entity/Mob
    //   556: astore #49
    //   558: aload #49
    //   560: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   563: goto -> 567
    //   566: aconst_null
    //   567: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   570: ldc 'skill'
    //   572: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   575: dconst_0
    //   576: dcmpl
    //   577: ifeq -> 617
    //   580: aload #7
    //   582: instanceof net/minecraft/world/entity/Mob
    //   585: ifeq -> 603
    //   588: aload #7
    //   590: checkcast net/minecraft/world/entity/Mob
    //   593: astore #50
    //   595: aload #50
    //   597: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   600: goto -> 604
    //   603: aconst_null
    //   604: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   607: ldc 'Damage'
    //   609: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   612: dconst_0
    //   613: dcmpl
    //   614: ifne -> 631
    //   617: aload #7
    //   619: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   622: ldc 'PRESS_Z'
    //   624: iconst_1
    //   625: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   628: goto -> 642
    //   631: aload #7
    //   633: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   636: ldc 'PRESS_Z'
    //   638: iconst_0
    //   639: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   642: aload #7
    //   644: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   647: ldc 'cnt6'
    //   649: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   652: ldc2_w 5.0
    //   655: dcmpl
    //   656: iflt -> 670
    //   659: aload #7
    //   661: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   664: ldc 'PRESS_Z'
    //   666: iconst_0
    //   667: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   670: aload #7
    //   672: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   675: ldc 'cnt6'
    //   677: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   680: ldc2_w 5.0
    //   683: dcmpl
    //   684: ifle -> 703
    //   687: aload #7
    //   689: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   692: ldc 'cnt6'
    //   694: ldc2_w 5.0
    //   697: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   700: goto -> 808
    //   703: aload #7
    //   705: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   708: ldc 'cnt6'
    //   710: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   713: ldc2_w 5.0
    //   716: dcmpg
    //   717: ifge -> 808
    //   720: aload #7
    //   722: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   725: ldc 'cnt6'
    //   727: aload #7
    //   729: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   732: ldc 'cnt6'
    //   734: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   737: ldc2_w 0.1
    //   740: dadd
    //   741: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   744: aload #7
    //   746: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   749: ldc 'cnt6'
    //   751: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   754: ldc2_w 5.0
    //   757: dcmpl
    //   758: iflt -> 808
    //   761: aload_0
    //   762: instanceof net/minecraft/world/level/Level
    //   765: ifeq -> 808
    //   768: aload_0
    //   769: checkcast net/minecraft/world/level/Level
    //   772: astore #48
    //   774: aload #48
    //   776: invokevirtual m_5776_ : ()Z
    //   779: ifne -> 808
    //   782: aload #48
    //   784: aconst_null
    //   785: dload_1
    //   786: dload_3
    //   787: aload #7
    //   789: invokevirtual m_20206_ : ()F
    //   792: f2d
    //   793: ldc2_w 0.5
    //   796: dmul
    //   797: dadd
    //   798: dload #5
    //   800: fconst_0
    //   801: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   804: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   807: pop
    //   808: aload #7
    //   810: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   813: ldc 'PRESS_Z'
    //   815: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   818: ifeq -> 881
    //   821: aload #7
    //   823: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   826: ldc 'cnt6'
    //   828: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   831: ldc2_w 5.0
    //   834: dcmpl
    //   835: iflt -> 848
    //   838: aload_0
    //   839: aload #7
    //   841: dconst_1
    //   842: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   845: goto -> 855
    //   848: aload_0
    //   849: aload #7
    //   851: dconst_0
    //   852: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   855: aload #7
    //   857: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   860: ldc 'cnt1'
    //   862: aload #7
    //   864: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   867: ldc 'cnt1'
    //   869: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   872: ldc2_w 9.0
    //   875: invokestatic min : (DD)D
    //   878: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   881: aload #7
    //   883: instanceof net/minecraft/world/entity/player/Player
    //   886: ifeq -> 956
    //   889: aload #7
    //   891: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   894: aconst_null
    //   895: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   898: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   901: dup
    //   902: invokespecial <init> : ()V
    //   905: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   908: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   911: getfield PlayerCurseTechnique : D
    //   914: ldc2_w 38.0
    //   917: dcmpl
    //   918: ifeq -> 964
    //   921: aload #7
    //   923: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   926: aconst_null
    //   927: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   930: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   933: dup
    //   934: invokespecial <init> : ()V
    //   937: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   940: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   943: getfield PlayerCurseTechnique2 : D
    //   946: ldc2_w 38.0
    //   949: dcmpl
    //   950: ifne -> 1258
    //   953: goto -> 964
    //   956: aload #7
    //   958: instanceof net/mcreator/jujutsucraft/entity/UroTakakoEntity
    //   961: ifeq -> 1258
    //   964: aload #7
    //   966: instanceof net/minecraft/world/entity/player/Player
    //   969: ifeq -> 983
    //   972: aload #7
    //   974: invokevirtual m_6144_ : ()Z
    //   977: ifeq -> 1055
    //   980: goto -> 992
    //   983: dload #22
    //   985: ldc2_w 3.0
    //   988: dcmpg
    //   989: ifge -> 1055
    //   992: aload #7
    //   994: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   997: ldc 'x_power'
    //   999: aload #7
    //   1001: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1004: getfield f_82479_ : D
    //   1007: dconst_0
    //   1008: dmul
    //   1009: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1012: aload #7
    //   1014: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1017: ldc 'y_power'
    //   1019: aload #7
    //   1021: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1024: getfield f_82480_ : D
    //   1027: dconst_0
    //   1028: dmul
    //   1029: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1032: aload #7
    //   1034: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1037: ldc 'z_power'
    //   1039: aload #7
    //   1041: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1044: getfield f_82481_ : D
    //   1047: dconst_0
    //   1048: dmul
    //   1049: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1052: goto -> 1121
    //   1055: aload #7
    //   1057: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1060: ldc 'x_power'
    //   1062: aload #7
    //   1064: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1067: getfield f_82479_ : D
    //   1070: ldc2_w 0.75
    //   1073: dmul
    //   1074: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1077: aload #7
    //   1079: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1082: ldc 'y_power'
    //   1084: aload #7
    //   1086: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1089: getfield f_82480_ : D
    //   1092: ldc2_w 0.75
    //   1095: dmul
    //   1096: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1099: aload #7
    //   1101: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1104: ldc 'z_power'
    //   1106: aload #7
    //   1108: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1111: getfield f_82481_ : D
    //   1114: ldc2_w 0.75
    //   1117: dmul
    //   1118: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1121: aload #7
    //   1123: new net/minecraft/world/phys/Vec3
    //   1126: dup
    //   1127: aload #7
    //   1129: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1132: ldc 'x_power'
    //   1134: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1137: aload #7
    //   1139: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1142: ldc 'y_power'
    //   1144: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1147: aload #7
    //   1149: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1152: ldc 'z_power'
    //   1154: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1157: invokespecial <init> : (DDD)V
    //   1160: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1163: aload #7
    //   1165: instanceof net/minecraft/world/entity/player/Player
    //   1168: ifeq -> 1258
    //   1171: aload #7
    //   1173: instanceof net/minecraft/world/entity/LivingEntity
    //   1176: ifeq -> 1197
    //   1179: aload #7
    //   1181: checkcast net/minecraft/world/entity/LivingEntity
    //   1184: astore #48
    //   1186: aload #48
    //   1188: getstatic net/minecraft/world/effect/MobEffects.f_19591_ : Lnet/minecraft/world/effect/MobEffect;
    //   1191: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1194: ifne -> 1258
    //   1197: aload #7
    //   1199: instanceof net/minecraft/world/entity/LivingEntity
    //   1202: ifeq -> 1252
    //   1205: aload #7
    //   1207: checkcast net/minecraft/world/entity/LivingEntity
    //   1210: astore #49
    //   1212: aload #49
    //   1214: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1217: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1220: invokevirtual get : ()Ljava/lang/Object;
    //   1223: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1226: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1229: ifeq -> 1252
    //   1232: aload #49
    //   1234: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1237: invokevirtual get : ()Ljava/lang/Object;
    //   1240: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1243: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1246: ldc2_w -18.0
    //   1249: invokevirtual m_22100_ : (D)V
    //   1252: aload_0
    //   1253: aload #7
    //   1255: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1258: aload #7
    //   1260: instanceof net/minecraft/world/entity/LivingEntity
    //   1263: ifeq -> 1310
    //   1266: aload #7
    //   1268: checkcast net/minecraft/world/entity/LivingEntity
    //   1271: astore #48
    //   1273: aload #48
    //   1275: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1278: invokevirtual m_5776_ : ()Z
    //   1281: ifne -> 1310
    //   1284: aload #48
    //   1286: new net/minecraft/world/effect/MobEffectInstance
    //   1289: dup
    //   1290: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   1293: invokevirtual get : ()Ljava/lang/Object;
    //   1296: checkcast net/minecraft/world/effect/MobEffect
    //   1299: iconst_5
    //   1300: iconst_0
    //   1301: iconst_0
    //   1302: iconst_0
    //   1303: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1306: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1309: pop
    //   1310: aload_0
    //   1311: aload #7
    //   1313: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1316: goto -> 2810
    //   1319: aload #7
    //   1321: new net/minecraft/world/phys/Vec3
    //   1324: dup
    //   1325: dconst_0
    //   1326: dconst_0
    //   1327: dconst_0
    //   1328: invokespecial <init> : (DDD)V
    //   1331: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1334: aload #7
    //   1336: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1339: ldc_w 'cnt3'
    //   1342: aload #7
    //   1344: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1347: ldc_w 'cnt3'
    //   1350: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1353: dconst_1
    //   1354: dadd
    //   1355: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1358: aload #7
    //   1360: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1363: ldc_w 'cnt3'
    //   1366: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1369: dconst_1
    //   1370: dcmpg
    //   1371: ifgt -> 2042
    //   1374: aload #7
    //   1376: instanceof net/minecraft/world/entity/LivingEntity
    //   1379: ifeq -> 1398
    //   1382: aload #7
    //   1384: checkcast net/minecraft/world/entity/LivingEntity
    //   1387: astore #48
    //   1389: aload #48
    //   1391: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1394: iconst_1
    //   1395: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1398: aload #7
    //   1400: instanceof net/minecraft/world/entity/LivingEntity
    //   1403: ifeq -> 1453
    //   1406: aload #7
    //   1408: checkcast net/minecraft/world/entity/LivingEntity
    //   1411: astore #48
    //   1413: aload #48
    //   1415: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1418: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1421: invokevirtual get : ()Ljava/lang/Object;
    //   1424: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1427: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1430: ifeq -> 1453
    //   1433: aload #48
    //   1435: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1438: invokevirtual get : ()Ljava/lang/Object;
    //   1441: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1444: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1447: ldc2_w -7.0
    //   1450: invokevirtual m_22100_ : (D)V
    //   1453: aload_0
    //   1454: aload #7
    //   1456: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1459: aload #7
    //   1461: invokevirtual m_146908_ : ()F
    //   1464: ldc_w 90.0
    //   1467: fadd
    //   1468: f2d
    //   1469: invokestatic toRadians : (D)D
    //   1472: dstore #18
    //   1474: aload #7
    //   1476: invokevirtual m_146909_ : ()F
    //   1479: f2d
    //   1480: invokestatic toRadians : (D)D
    //   1483: dstore #20
    //   1485: aload #7
    //   1487: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1490: ldc_w 'x_pos'
    //   1493: aload #7
    //   1495: invokevirtual m_20185_ : ()D
    //   1498: dload #18
    //   1500: invokestatic cos : (D)D
    //   1503: dload #20
    //   1505: invokestatic cos : (D)D
    //   1508: dmul
    //   1509: fconst_2
    //   1510: aload #7
    //   1512: invokevirtual m_20205_ : ()F
    //   1515: fadd
    //   1516: f2d
    //   1517: dmul
    //   1518: dadd
    //   1519: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1522: aload #7
    //   1524: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1527: ldc_w 'y_pos'
    //   1530: aload #7
    //   1532: invokevirtual m_20186_ : ()D
    //   1535: aload #7
    //   1537: invokevirtual m_20206_ : ()F
    //   1540: f2d
    //   1541: ldc2_w 0.75
    //   1544: dmul
    //   1545: dadd
    //   1546: dload #20
    //   1548: invokestatic sin : (D)D
    //   1551: ldc2_w -1.0
    //   1554: dmul
    //   1555: fconst_2
    //   1556: aload #7
    //   1558: invokevirtual m_20205_ : ()F
    //   1561: fadd
    //   1562: f2d
    //   1563: dmul
    //   1564: dadd
    //   1565: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1568: aload #7
    //   1570: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1573: ldc_w 'z_pos'
    //   1576: aload #7
    //   1578: invokevirtual m_20189_ : ()D
    //   1581: dload #18
    //   1583: invokestatic sin : (D)D
    //   1586: dload #20
    //   1588: invokestatic cos : (D)D
    //   1591: dmul
    //   1592: fconst_2
    //   1593: aload #7
    //   1595: invokevirtual m_20205_ : ()F
    //   1598: fadd
    //   1599: f2d
    //   1600: dmul
    //   1601: dadd
    //   1602: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1605: aload_0
    //   1606: instanceof net/minecraft/server/level/ServerLevel
    //   1609: ifeq -> 2042
    //   1612: aload_0
    //   1613: checkcast net/minecraft/server/level/ServerLevel
    //   1616: astore #48
    //   1618: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_CRACK : Lnet/minecraftforge/registries/RegistryObject;
    //   1621: invokevirtual get : ()Ljava/lang/Object;
    //   1624: checkcast net/minecraft/world/entity/EntityType
    //   1627: aload #48
    //   1629: aconst_null
    //   1630: aconst_null
    //   1631: aload #7
    //   1633: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1636: ldc_w 'x_pos'
    //   1639: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1642: aload #7
    //   1644: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1647: ldc_w 'y_pos'
    //   1650: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1653: aload #7
    //   1655: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1658: ldc_w 'z_pos'
    //   1661: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1664: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1667: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1670: iconst_0
    //   1671: iconst_0
    //   1672: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1675: astore #49
    //   1677: aload #49
    //   1679: ifnull -> 2042
    //   1682: aload #49
    //   1684: aload_0
    //   1685: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1690: invokeinterface m_188501_ : ()F
    //   1695: ldc_w 360.0
    //   1698: fmul
    //   1699: invokevirtual m_146922_ : (F)V
    //   1702: aload #7
    //   1704: aload #49
    //   1706: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1709: aload #49
    //   1711: astore #50
    //   1713: aload #50
    //   1715: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1718: invokevirtual m_5776_ : ()Z
    //   1721: ifne -> 1816
    //   1724: aload #50
    //   1726: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1729: ifnull -> 1816
    //   1732: aload #50
    //   1734: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1737: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1740: new net/minecraft/commands/CommandSourceStack
    //   1743: dup
    //   1744: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1747: aload #50
    //   1749: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1752: aload #50
    //   1754: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1757: aload #50
    //   1759: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1762: instanceof net/minecraft/server/level/ServerLevel
    //   1765: ifeq -> 1779
    //   1768: aload #50
    //   1770: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1773: checkcast net/minecraft/server/level/ServerLevel
    //   1776: goto -> 1780
    //   1779: aconst_null
    //   1780: iconst_4
    //   1781: aload #50
    //   1783: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1786: invokeinterface getString : ()Ljava/lang/String;
    //   1791: aload #50
    //   1793: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1796: aload #50
    //   1798: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1801: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1804: aload #50
    //   1806: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1809: ldc_w 'data merge entity @s {Invulnerable:1b,NoAI:1b}'
    //   1812: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1815: pop
    //   1816: aload #49
    //   1818: astore #50
    //   1820: aload #50
    //   1822: aload #7
    //   1824: invokevirtual m_146908_ : ()F
    //   1827: invokevirtual m_146922_ : (F)V
    //   1830: aload #50
    //   1832: aload #7
    //   1834: invokevirtual m_146909_ : ()F
    //   1837: invokevirtual m_146926_ : (F)V
    //   1840: aload #50
    //   1842: aload #50
    //   1844: invokevirtual m_146908_ : ()F
    //   1847: invokevirtual m_5618_ : (F)V
    //   1850: aload #50
    //   1852: aload #50
    //   1854: invokevirtual m_146908_ : ()F
    //   1857: invokevirtual m_5616_ : (F)V
    //   1860: aload #50
    //   1862: aload #50
    //   1864: invokevirtual m_146908_ : ()F
    //   1867: putfield f_19859_ : F
    //   1870: aload #50
    //   1872: aload #50
    //   1874: invokevirtual m_146909_ : ()F
    //   1877: putfield f_19860_ : F
    //   1880: aload #50
    //   1882: instanceof net/minecraft/world/entity/LivingEntity
    //   1885: ifeq -> 1915
    //   1888: aload #50
    //   1890: checkcast net/minecraft/world/entity/LivingEntity
    //   1893: astore #51
    //   1895: aload #51
    //   1897: aload #51
    //   1899: invokevirtual m_146908_ : ()F
    //   1902: putfield f_20884_ : F
    //   1905: aload #51
    //   1907: aload #51
    //   1909: invokevirtual m_146908_ : ()F
    //   1912: putfield f_20886_ : F
    //   1915: aload #49
    //   1917: instanceof net/minecraft/world/entity/LivingEntity
    //   1920: ifeq -> 1981
    //   1923: aload #49
    //   1925: checkcast net/minecraft/world/entity/LivingEntity
    //   1928: astore #50
    //   1930: aload #50
    //   1932: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1935: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1938: invokevirtual get : ()Ljava/lang/Object;
    //   1941: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1944: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1947: ifeq -> 1981
    //   1950: aload #50
    //   1952: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1955: invokevirtual get : ()Ljava/lang/Object;
    //   1958: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1961: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1964: aload #7
    //   1966: invokevirtual m_20206_ : ()F
    //   1969: aload #7
    //   1971: invokevirtual m_20205_ : ()F
    //   1974: fadd
    //   1975: fconst_2
    //   1976: fmul
    //   1977: f2d
    //   1978: invokevirtual m_22100_ : (D)V
    //   1981: aload #49
    //   1983: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1986: ldc 'cnt6'
    //   1988: aload #7
    //   1990: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1993: ldc 'cnt6'
    //   1995: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1998: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2001: aload #7
    //   2003: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2006: ldc 'cnt6'
    //   2008: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2011: ldc2_w 2.5
    //   2014: dcmpl
    //   2015: iflt -> 2034
    //   2018: aload #49
    //   2020: instanceof net/mcreator/jujutsucraft/entity/EntityCrackEntity
    //   2023: ifeq -> 2034
    //   2026: aload #49
    //   2028: ldc_w 'attack'
    //   2031: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   2034: aload #48
    //   2036: aload #49
    //   2038: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2041: pop
    //   2042: aload #7
    //   2044: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2047: ldc_w 'x_pos'
    //   2050: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2053: dstore #10
    //   2055: aload #7
    //   2057: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2060: ldc_w 'y_pos'
    //   2063: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2066: dstore #12
    //   2068: aload #7
    //   2070: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2073: ldc_w 'z_pos'
    //   2076: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2079: dstore #14
    //   2081: aload #7
    //   2083: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2086: ldc_w 'cnt3'
    //   2089: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2092: ldc2_w 0.5
    //   2095: aload #7
    //   2097: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2100: ldc 'cnt6'
    //   2102: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2105: ldc2_w 0.5
    //   2108: dmul
    //   2109: dadd
    //   2110: dcmpg
    //   2111: ifgt -> 2551
    //   2114: aload_0
    //   2115: instanceof net/minecraft/world/level/Level
    //   2118: ifeq -> 2225
    //   2121: aload_0
    //   2122: checkcast net/minecraft/world/level/Level
    //   2125: astore #48
    //   2127: aload #48
    //   2129: invokevirtual m_5776_ : ()Z
    //   2132: ifne -> 2183
    //   2135: aload #48
    //   2137: aconst_null
    //   2138: dload #10
    //   2140: dload #12
    //   2142: dload #14
    //   2144: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2147: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2150: new net/minecraft/resources/ResourceLocation
    //   2153: dup
    //   2154: ldc_w 'entity.generic.explode'
    //   2157: invokespecial <init> : (Ljava/lang/String;)V
    //   2160: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2165: checkcast net/minecraft/sounds/SoundEvent
    //   2168: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2171: dload #26
    //   2173: dconst_1
    //   2174: dmul
    //   2175: d2f
    //   2176: fconst_1
    //   2177: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2180: goto -> 2225
    //   2183: aload #48
    //   2185: dload #10
    //   2187: dload #12
    //   2189: dload #14
    //   2191: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2194: new net/minecraft/resources/ResourceLocation
    //   2197: dup
    //   2198: ldc_w 'entity.generic.explode'
    //   2201: invokespecial <init> : (Ljava/lang/String;)V
    //   2204: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2209: checkcast net/minecraft/sounds/SoundEvent
    //   2212: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2215: dload #26
    //   2217: dconst_1
    //   2218: dmul
    //   2219: d2f
    //   2220: fconst_1
    //   2221: iconst_0
    //   2222: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2225: aload_0
    //   2226: instanceof net/minecraft/world/level/Level
    //   2229: ifeq -> 2336
    //   2232: aload_0
    //   2233: checkcast net/minecraft/world/level/Level
    //   2236: astore #48
    //   2238: aload #48
    //   2240: invokevirtual m_5776_ : ()Z
    //   2243: ifne -> 2294
    //   2246: aload #48
    //   2248: aconst_null
    //   2249: dload #10
    //   2251: dload #12
    //   2253: dload #14
    //   2255: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2258: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2261: new net/minecraft/resources/ResourceLocation
    //   2264: dup
    //   2265: ldc_w 'jujutsucraft:glass_crash'
    //   2268: invokespecial <init> : (Ljava/lang/String;)V
    //   2271: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2276: checkcast net/minecraft/sounds/SoundEvent
    //   2279: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2282: dload #26
    //   2284: dconst_1
    //   2285: dmul
    //   2286: d2f
    //   2287: fconst_2
    //   2288: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2291: goto -> 2336
    //   2294: aload #48
    //   2296: dload #10
    //   2298: dload #12
    //   2300: dload #14
    //   2302: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2305: new net/minecraft/resources/ResourceLocation
    //   2308: dup
    //   2309: ldc_w 'jujutsucraft:glass_crash'
    //   2312: invokespecial <init> : (Ljava/lang/String;)V
    //   2315: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2320: checkcast net/minecraft/sounds/SoundEvent
    //   2323: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2326: dload #26
    //   2328: dconst_1
    //   2329: dmul
    //   2330: d2f
    //   2331: fconst_2
    //   2332: iconst_0
    //   2333: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2336: aload_0
    //   2337: instanceof net/minecraft/server/level/ServerLevel
    //   2340: ifeq -> 2392
    //   2343: aload_0
    //   2344: checkcast net/minecraft/server/level/ServerLevel
    //   2347: astore #48
    //   2349: aload #48
    //   2351: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BROKEN_GLASS : Lnet/minecraftforge/registries/RegistryObject;
    //   2354: invokevirtual get : ()Ljava/lang/Object;
    //   2357: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2360: dload #10
    //   2362: dload #12
    //   2364: dload #14
    //   2366: ldc2_w 50.0
    //   2369: dload #30
    //   2371: dmul
    //   2372: d2i
    //   2373: ldc2_w 0.25
    //   2376: ldc2_w 0.25
    //   2379: ldc2_w 0.25
    //   2382: ldc2_w 2.0
    //   2385: dload #30
    //   2387: dmul
    //   2388: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2391: pop
    //   2392: aload #7
    //   2394: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2397: ldc 'Damage'
    //   2399: ldc2_w 18.0
    //   2402: dload #30
    //   2404: dmul
    //   2405: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2408: aload #7
    //   2410: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2413: ldc_w 'knockback'
    //   2416: ldc2_w 3.0
    //   2419: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2422: aload #7
    //   2424: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2427: ldc_w 'Range'
    //   2430: ldc2_w 5.0
    //   2433: dload #30
    //   2435: dmul
    //   2436: aload #7
    //   2438: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   2441: dmul
    //   2442: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2445: aload #7
    //   2447: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2450: ldc_w 'projectile_type'
    //   2453: ldc2_w 5.0
    //   2456: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2459: aload #7
    //   2461: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2464: ldc_w 'ignore'
    //   2467: iconst_1
    //   2468: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2471: aload_0
    //   2472: dload #10
    //   2474: dload #12
    //   2476: dload #14
    //   2478: aload #7
    //   2480: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2483: aload #7
    //   2485: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2488: ldc_w 'BlockDamage'
    //   2491: ldc2_w 2.0
    //   2494: dload #24
    //   2496: ldc2_w 16.0
    //   2499: ddiv
    //   2500: dadd
    //   2501: dload #30
    //   2503: dmul
    //   2504: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2507: aload #7
    //   2509: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2512: ldc_w 'BlockRange'
    //   2515: ldc2_w 4.0
    //   2518: dload #26
    //   2520: dmul
    //   2521: dload #30
    //   2523: dmul
    //   2524: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2527: aload #7
    //   2529: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2532: ldc_w 'noParticle'
    //   2535: iconst_1
    //   2536: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2539: aload_0
    //   2540: dload #10
    //   2542: dload #12
    //   2544: dload #14
    //   2546: aload #7
    //   2548: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2551: aload #7
    //   2553: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2556: ldc 'cnt1'
    //   2558: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2561: ldc2_w 20.0
    //   2564: dcmpl
    //   2565: ifne -> 2782
    //   2568: aload_0
    //   2569: instanceof net/minecraft/world/level/Level
    //   2572: ifeq -> 2675
    //   2575: aload_0
    //   2576: checkcast net/minecraft/world/level/Level
    //   2579: astore #48
    //   2581: aload #48
    //   2583: invokevirtual m_5776_ : ()Z
    //   2586: ifne -> 2635
    //   2589: aload #48
    //   2591: aconst_null
    //   2592: dload_1
    //   2593: dload_3
    //   2594: dload #5
    //   2596: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2599: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2602: new net/minecraft/resources/ResourceLocation
    //   2605: dup
    //   2606: ldc_w 'entity.lightning_bolt.thunder'
    //   2609: invokespecial <init> : (Ljava/lang/String;)V
    //   2612: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2617: checkcast net/minecraft/sounds/SoundEvent
    //   2620: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2623: dload #30
    //   2625: d2f
    //   2626: ldc_w 1.25
    //   2629: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2632: goto -> 2675
    //   2635: aload #48
    //   2637: dload_1
    //   2638: dload_3
    //   2639: dload #5
    //   2641: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2644: new net/minecraft/resources/ResourceLocation
    //   2647: dup
    //   2648: ldc_w 'entity.lightning_bolt.thunder'
    //   2651: invokespecial <init> : (Ljava/lang/String;)V
    //   2654: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2659: checkcast net/minecraft/sounds/SoundEvent
    //   2662: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2665: dload #30
    //   2667: d2f
    //   2668: ldc_w 1.25
    //   2671: iconst_0
    //   2672: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2675: aload_0
    //   2676: instanceof net/minecraft/world/level/Level
    //   2679: ifeq -> 2782
    //   2682: aload_0
    //   2683: checkcast net/minecraft/world/level/Level
    //   2686: astore #48
    //   2688: aload #48
    //   2690: invokevirtual m_5776_ : ()Z
    //   2693: ifne -> 2742
    //   2696: aload #48
    //   2698: aconst_null
    //   2699: dload_1
    //   2700: dload_3
    //   2701: dload #5
    //   2703: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2706: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2709: new net/minecraft/resources/ResourceLocation
    //   2712: dup
    //   2713: ldc_w 'entity.lightning_bolt.impact'
    //   2716: invokespecial <init> : (Ljava/lang/String;)V
    //   2719: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2724: checkcast net/minecraft/sounds/SoundEvent
    //   2727: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2730: dload #30
    //   2732: d2f
    //   2733: ldc_w 1.25
    //   2736: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2739: goto -> 2782
    //   2742: aload #48
    //   2744: dload_1
    //   2745: dload_3
    //   2746: dload #5
    //   2748: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2751: new net/minecraft/resources/ResourceLocation
    //   2754: dup
    //   2755: ldc_w 'entity.lightning_bolt.impact'
    //   2758: invokespecial <init> : (Ljava/lang/String;)V
    //   2761: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2766: checkcast net/minecraft/sounds/SoundEvent
    //   2769: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2772: dload #30
    //   2774: d2f
    //   2775: ldc_w 1.25
    //   2778: iconst_0
    //   2779: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2782: aload #7
    //   2784: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2787: ldc 'cnt1'
    //   2789: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2792: ldc2_w 20.0
    //   2795: dcmpl
    //   2796: ifle -> 2810
    //   2799: aload #7
    //   2801: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2804: ldc 'skill'
    //   2806: dconst_0
    //   2807: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2810: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #34	-> 0
    //   #35	-> 5
    //   #36	-> 6
    //   #37	-> 9
    //   #38	-> 12
    //   #39	-> 15
    //   #40	-> 18
    //   #41	-> 21
    //   #42	-> 24
    //   #43	-> 27
    //   #44	-> 30
    //   #45	-> 33
    //   #46	-> 36
    //   #47	-> 39
    //   #48	-> 42
    //   #49	-> 45
    //   #50	-> 48
    //   #51	-> 51
    //   #52	-> 54
    //   #53	-> 57
    //   #54	-> 60
    //   #55	-> 63
    //   #56	-> 66
    //   #57	-> 69
    //   #58	-> 76
    //   #59	-> 96
    //   #60	-> 145
    //   #61	-> 161
    //   #62	-> 187
    //   #63	-> 213
    //   #64	-> 249
    //   #65	-> 279
    //   #66	-> 308
    //   #67	-> 370
    //   #68	-> 399
    //   #70	-> 410
    //   #71	-> 427
    //   #72	-> 434
    //   #73	-> 464
    //   #74	-> 475
    //   #75	-> 484
    //   #76	-> 521
    //   #79	-> 535
    //   #80	-> 580
    //   #81	-> 617
    //   #83	-> 631
    //   #86	-> 642
    //   #87	-> 659
    //   #90	-> 670
    //   #91	-> 687
    //   #92	-> 703
    //   #93	-> 720
    //   #94	-> 744
    //   #95	-> 761
    //   #96	-> 782
    //   #99	-> 808
    //   #100	-> 821
    //   #101	-> 838
    //   #103	-> 848
    //   #105	-> 855
    //   #107	-> 881
    //   #108	-> 895
    //   #109	-> 927
    //   #111	-> 964
    //   #112	-> 992
    //   #113	-> 1012
    //   #114	-> 1032
    //   #116	-> 1055
    //   #117	-> 1077
    //   #118	-> 1099
    //   #120	-> 1121
    //   #121	-> 1163
    //   #122	-> 1171
    //   #123	-> 1197
    //   #124	-> 1232
    //   #125	-> 1252
    //   #129	-> 1258
    //   #130	-> 1284
    //   #131	-> 1310
    //   #133	-> 1319
    //   #134	-> 1334
    //   #135	-> 1358
    //   #136	-> 1374
    //   #137	-> 1389
    //   #138	-> 1398
    //   #139	-> 1433
    //   #140	-> 1453
    //   #141	-> 1459
    //   #142	-> 1474
    //   #143	-> 1485
    //   #144	-> 1522
    //   #145	-> 1568
    //   #146	-> 1605
    //   #147	-> 1618
    //   #148	-> 1633
    //   #147	-> 1672
    //   #149	-> 1677
    //   #150	-> 1682
    //   #151	-> 1702
    //   #153	-> 1709
    //   #154	-> 1713
    //   #155	-> 1732
    //   #156	-> 1783
    //   #155	-> 1812
    //   #160	-> 1816
    //   #161	-> 1820
    //   #162	-> 1830
    //   #163	-> 1840
    //   #164	-> 1850
    //   #165	-> 1860
    //   #166	-> 1870
    //   #167	-> 1880
    //   #168	-> 1895
    //   #169	-> 1905
    //   #172	-> 1915
    //   #173	-> 1950
    //   #174	-> 1981
    //   #175	-> 2001
    //   #176	-> 2018
    //   #177	-> 2026
    //   #180	-> 2034
    //   #184	-> 2042
    //   #185	-> 2055
    //   #186	-> 2068
    //   #187	-> 2081
    //   #188	-> 2114
    //   #189	-> 2127
    //   #190	-> 2135
    //   #192	-> 2183
    //   #195	-> 2225
    //   #196	-> 2238
    //   #197	-> 2246
    //   #199	-> 2294
    //   #202	-> 2336
    //   #203	-> 2349
    //   #204	-> 2392
    //   #205	-> 2408
    //   #206	-> 2422
    //   #207	-> 2445
    //   #208	-> 2459
    //   #209	-> 2471
    //   #210	-> 2483
    //   #211	-> 2507
    //   #212	-> 2527
    //   #213	-> 2539
    //   #215	-> 2551
    //   #216	-> 2568
    //   #217	-> 2581
    //   #218	-> 2589
    //   #220	-> 2635
    //   #223	-> 2675
    //   #224	-> 2688
    //   #225	-> 2696
    //   #227	-> 2742
    //   #231	-> 2782
    //   #232	-> 2799
    //   #235	-> 2810
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   111	25	48	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   202	47	48	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   264	8	48	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   294	8	49	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   323	8	50	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   350	8	49	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   385	8	49	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   449	8	48	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   499	8	49	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   558	8	49	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   595	8	50	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   774	34	48	_level	Lnet/minecraft/world/level/Level;
    //   1186	11	48	_livEnt66	Lnet/minecraft/world/entity/LivingEntity;
    //   1212	40	49	_livingEntity67	Lnet/minecraft/world/entity/LivingEntity;
    //   1273	37	48	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1389	9	48	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1413	40	48	_livingEntity74	Lnet/minecraft/world/entity/LivingEntity;
    //   1713	103	50	_ent	Lnet/minecraft/world/entity/Entity;
    //   1895	20	51	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1820	95	50	_ent	Lnet/minecraft/world/entity/Entity;
    //   1930	51	50	_livingEntity100	Lnet/minecraft/world/entity/LivingEntity;
    //   1677	365	49	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1618	424	48	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2127	98	48	_level	Lnet/minecraft/world/level/Level;
    //   2238	98	48	_level	Lnet/minecraft/world/level/Level;
    //   2349	43	48	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2581	94	48	_level	Lnet/minecraft/world/level/Level;
    //   2688	94	48	_level	Lnet/minecraft/world/level/Level;
    //   0	2811	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2811	1	x	D
    //   0	2811	3	y	D
    //   0	2811	5	z	D
    //   0	2811	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2802	8	logic_a	Z
    //   12	2799	9	player	Z
    //   15	2796	10	x_pos	D
    //   18	2793	12	y_pos	D
    //   21	2790	14	z_pos	D
    //   24	2787	16	HP	D
    //   27	2784	18	yaw	D
    //   30	2781	20	pitch	D
    //   33	2778	22	dis	D
    //   36	2775	24	strength	D
    //   39	2772	26	range	D
    //   42	2769	28	loop_num	D
    //   45	2766	30	CNT6	D
    //   48	2763	32	rad_now	D
    //   51	2760	34	num1	D
    //   54	2757	36	num3	D
    //   57	2754	38	soundPitch	D
    //   60	2751	40	num2	D
    //   63	2748	42	x_center	D
    //   66	2745	44	y_center	D
    //   69	2742	46	z_center	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ThinIceBreakerProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */