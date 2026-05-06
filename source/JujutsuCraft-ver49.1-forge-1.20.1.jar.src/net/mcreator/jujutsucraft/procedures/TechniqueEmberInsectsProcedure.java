package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueEmberInsectsProcedure {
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
    //   54: instanceof net/minecraft/world/entity/LivingEntity
    //   57: ifeq -> 98
    //   60: aload #7
    //   62: checkcast net/minecraft/world/entity/LivingEntity
    //   65: astore #22
    //   67: aload #22
    //   69: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   72: invokevirtual m_5776_ : ()Z
    //   75: ifne -> 98
    //   78: aload #22
    //   80: new net/minecraft/world/effect/MobEffectInstance
    //   83: dup
    //   84: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   87: iconst_5
    //   88: iconst_2
    //   89: iconst_0
    //   90: iconst_0
    //   91: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   94: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   97: pop
    //   98: aload #7
    //   100: instanceof net/minecraft/world/entity/Mob
    //   103: ifeq -> 121
    //   106: aload #7
    //   108: checkcast net/minecraft/world/entity/Mob
    //   111: astore #22
    //   113: aload #22
    //   115: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   118: goto -> 122
    //   121: aconst_null
    //   122: astore #21
    //   124: bipush #10
    //   126: aload #7
    //   128: instanceof net/minecraft/world/entity/LivingEntity
    //   131: ifeq -> 166
    //   134: aload #7
    //   136: checkcast net/minecraft/world/entity/LivingEntity
    //   139: astore #22
    //   141: aload #22
    //   143: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   146: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   149: ifeq -> 166
    //   152: aload #22
    //   154: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   157: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   160: invokevirtual m_19564_ : ()I
    //   163: goto -> 167
    //   166: iconst_0
    //   167: iconst_2
    //   168: imul
    //   169: iadd
    //   170: i2d
    //   171: dstore #15
    //   173: aload #7
    //   175: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   178: ldc 'cnt2'
    //   180: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   183: dconst_0
    //   184: dcmpl
    //   185: ifne -> 244
    //   188: aload #7
    //   190: instanceof net/minecraft/world/entity/player/Player
    //   193: ifeq -> 207
    //   196: aload #7
    //   198: invokevirtual m_6144_ : ()Z
    //   201: ifeq -> 231
    //   204: goto -> 217
    //   207: invokestatic random : ()D
    //   210: ldc2_w 0.5
    //   213: dcmpg
    //   214: ifge -> 231
    //   217: aload #7
    //   219: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   222: ldc 'cnt2'
    //   224: dconst_1
    //   225: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   228: goto -> 244
    //   231: aload #7
    //   233: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   236: ldc 'cnt2'
    //   238: ldc2_w 2.0
    //   241: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   244: aload #21
    //   246: instanceof net/minecraft/world/entity/LivingEntity
    //   249: ifeq -> 419
    //   252: aload #7
    //   254: instanceof net/minecraft/world/entity/LivingEntity
    //   257: ifeq -> 299
    //   260: aload #7
    //   262: checkcast net/minecraft/world/entity/LivingEntity
    //   265: astore #22
    //   267: aload #22
    //   269: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   272: invokevirtual m_5776_ : ()Z
    //   275: ifne -> 299
    //   278: aload #22
    //   280: new net/minecraft/world/effect/MobEffectInstance
    //   283: dup
    //   284: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   287: iconst_5
    //   288: bipush #9
    //   290: iconst_0
    //   291: iconst_0
    //   292: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   295: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   298: pop
    //   299: aload #7
    //   301: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   304: ldc 'PRESS_Z'
    //   306: iconst_0
    //   307: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   310: aload #7
    //   312: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   315: ldc2_w 8.0
    //   318: dcmpl
    //   319: ifle -> 391
    //   322: aload #21
    //   324: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   327: ldc 'skill'
    //   329: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   332: dconst_0
    //   333: dcmpl
    //   334: ifeq -> 380
    //   337: aload #21
    //   339: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   342: ldc 'skill'
    //   344: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   347: dconst_0
    //   348: dcmpl
    //   349: ifeq -> 365
    //   352: aload #21
    //   354: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   357: ldc 'attack'
    //   359: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   362: ifne -> 380
    //   365: aload #21
    //   367: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   370: ldc 'Damage'
    //   372: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   375: dconst_0
    //   376: dcmpl
    //   377: ifne -> 391
    //   380: aload #7
    //   382: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   385: ldc 'PRESS_Z'
    //   387: iconst_1
    //   388: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   391: aload #7
    //   393: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   396: ldc 'cnt6'
    //   398: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   401: ldc2_w 5.0
    //   404: dcmpl
    //   405: iflt -> 419
    //   408: aload #7
    //   410: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   413: ldc 'PRESS_Z'
    //   415: iconst_0
    //   416: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   419: aload #7
    //   421: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   424: ldc 'cnt2'
    //   426: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   429: dconst_1
    //   430: dcmpl
    //   431: ifne -> 1146
    //   434: aload #7
    //   436: instanceof net/minecraft/world/entity/LivingEntity
    //   439: ifeq -> 496
    //   442: aload #7
    //   444: checkcast net/minecraft/world/entity/LivingEntity
    //   447: astore #22
    //   449: aload #22
    //   451: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   454: invokevirtual m_5776_ : ()Z
    //   457: ifne -> 496
    //   460: aload #22
    //   462: new net/minecraft/world/effect/MobEffectInstance
    //   465: dup
    //   466: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   469: invokevirtual get : ()Ljava/lang/Object;
    //   472: checkcast net/minecraft/world/effect/MobEffect
    //   475: aload #7
    //   477: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   480: ldc 'COOLDOWN_TICKS'
    //   482: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   485: d2i
    //   486: iconst_0
    //   487: iconst_0
    //   488: iconst_0
    //   489: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   492: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   495: pop
    //   496: aload #7
    //   498: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   501: ldc 'cnt1'
    //   503: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   506: dconst_0
    //   507: dcmpl
    //   508: ifle -> 1902
    //   511: aload #7
    //   513: instanceof net/minecraft/world/entity/LivingEntity
    //   516: ifeq -> 557
    //   519: aload #7
    //   521: checkcast net/minecraft/world/entity/LivingEntity
    //   524: astore #22
    //   526: aload #22
    //   528: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   531: invokevirtual m_5776_ : ()Z
    //   534: ifne -> 557
    //   537: aload #22
    //   539: new net/minecraft/world/effect/MobEffectInstance
    //   542: dup
    //   543: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   546: iconst_5
    //   547: iconst_5
    //   548: iconst_0
    //   549: iconst_0
    //   550: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   553: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   556: pop
    //   557: aload #7
    //   559: instanceof net/minecraft/world/entity/LivingEntity
    //   562: ifeq -> 581
    //   565: aload #7
    //   567: checkcast net/minecraft/world/entity/LivingEntity
    //   570: astore #22
    //   572: aload #22
    //   574: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   577: iconst_1
    //   578: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   581: aload #7
    //   583: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   586: ldc 'cnt1'
    //   588: ldc2_w -1.0
    //   591: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   594: aload #7
    //   596: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   599: ldc 'cnt3'
    //   601: aload #7
    //   603: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   606: ldc 'cnt3'
    //   608: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   611: dconst_1
    //   612: dadd
    //   613: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   616: aload #7
    //   618: invokevirtual m_146908_ : ()F
    //   621: ldc 90.0
    //   623: fadd
    //   624: f2d
    //   625: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   628: ldc2_w -45.0
    //   631: ldc2_w 45.0
    //   634: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   637: dadd
    //   638: invokestatic toRadians : (D)D
    //   641: dstore #19
    //   643: aload #7
    //   645: invokevirtual m_146909_ : ()F
    //   648: f2d
    //   649: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   652: ldc2_w -45.0
    //   655: dconst_0
    //   656: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   659: dadd
    //   660: invokestatic toRadians : (D)D
    //   663: dstore #17
    //   665: aload #7
    //   667: invokevirtual m_20185_ : ()D
    //   670: dload #19
    //   672: invokestatic cos : (D)D
    //   675: dload #17
    //   677: invokestatic cos : (D)D
    //   680: dmul
    //   681: fconst_1
    //   682: aload #7
    //   684: invokevirtual m_20205_ : ()F
    //   687: fadd
    //   688: f2d
    //   689: dmul
    //   690: dadd
    //   691: dstore #9
    //   693: aload #7
    //   695: invokevirtual m_20186_ : ()D
    //   698: aload #7
    //   700: invokevirtual m_20206_ : ()F
    //   703: f2d
    //   704: ldc2_w 0.5
    //   707: dmul
    //   708: dadd
    //   709: dload #17
    //   711: invokestatic sin : (D)D
    //   714: ldc2_w -1.0
    //   717: dmul
    //   718: fconst_1
    //   719: aload #7
    //   721: invokevirtual m_20205_ : ()F
    //   724: fadd
    //   725: f2d
    //   726: dmul
    //   727: dadd
    //   728: invokestatic random : ()D
    //   731: ldc2_w 0.5
    //   734: dsub
    //   735: ldc2_w 0.1
    //   738: dmul
    //   739: dadd
    //   740: dstore #11
    //   742: aload #7
    //   744: invokevirtual m_20189_ : ()D
    //   747: dload #19
    //   749: invokestatic sin : (D)D
    //   752: dload #17
    //   754: invokestatic cos : (D)D
    //   757: dmul
    //   758: fconst_1
    //   759: aload #7
    //   761: invokevirtual m_20205_ : ()F
    //   764: fadd
    //   765: f2d
    //   766: dmul
    //   767: dadd
    //   768: dstore #13
    //   770: aload_0
    //   771: instanceof net/minecraft/server/level/ServerLevel
    //   774: ifeq -> 1085
    //   777: aload_0
    //   778: checkcast net/minecraft/server/level/ServerLevel
    //   781: astore #22
    //   783: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.EMBER_INSECT : Lnet/minecraftforge/registries/RegistryObject;
    //   786: invokevirtual get : ()Ljava/lang/Object;
    //   789: checkcast net/minecraft/world/entity/EntityType
    //   792: aload #22
    //   794: aconst_null
    //   795: aconst_null
    //   796: dload #9
    //   798: dload #11
    //   800: dload #13
    //   802: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   805: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   808: iconst_0
    //   809: iconst_0
    //   810: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   813: astore #23
    //   815: aload #23
    //   817: ifnull -> 1085
    //   820: aload #23
    //   822: aload_0
    //   823: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   828: invokeinterface m_188501_ : ()F
    //   833: ldc 360.0
    //   835: fmul
    //   836: invokevirtual m_146922_ : (F)V
    //   839: aload #7
    //   841: aload #23
    //   843: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   846: aload #23
    //   848: astore #24
    //   850: aload #24
    //   852: aload #7
    //   854: invokevirtual m_146908_ : ()F
    //   857: invokevirtual m_146922_ : (F)V
    //   860: aload #24
    //   862: aload #7
    //   864: invokevirtual m_146909_ : ()F
    //   867: invokevirtual m_146926_ : (F)V
    //   870: aload #24
    //   872: aload #24
    //   874: invokevirtual m_146908_ : ()F
    //   877: invokevirtual m_5618_ : (F)V
    //   880: aload #24
    //   882: aload #24
    //   884: invokevirtual m_146908_ : ()F
    //   887: invokevirtual m_5616_ : (F)V
    //   890: aload #24
    //   892: aload #24
    //   894: invokevirtual m_146908_ : ()F
    //   897: putfield f_19859_ : F
    //   900: aload #24
    //   902: aload #24
    //   904: invokevirtual m_146909_ : ()F
    //   907: putfield f_19860_ : F
    //   910: aload #24
    //   912: instanceof net/minecraft/world/entity/LivingEntity
    //   915: ifeq -> 945
    //   918: aload #24
    //   920: checkcast net/minecraft/world/entity/LivingEntity
    //   923: astore #25
    //   925: aload #25
    //   927: aload #25
    //   929: invokevirtual m_146908_ : ()F
    //   932: putfield f_20884_ : F
    //   935: aload #25
    //   937: aload #25
    //   939: invokevirtual m_146908_ : ()F
    //   942: putfield f_20886_ : F
    //   945: aload #23
    //   947: instanceof net/minecraft/world/entity/LivingEntity
    //   950: ifeq -> 987
    //   953: aload #23
    //   955: checkcast net/minecraft/world/entity/LivingEntity
    //   958: astore #24
    //   960: aload #24
    //   962: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   965: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   968: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   971: ifeq -> 987
    //   974: aload #24
    //   976: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   979: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   982: dload #15
    //   984: invokevirtual m_22100_ : (D)V
    //   987: aload #23
    //   989: instanceof net/minecraft/world/entity/LivingEntity
    //   992: ifeq -> 1010
    //   995: aload #23
    //   997: checkcast net/minecraft/world/entity/LivingEntity
    //   1000: astore #24
    //   1002: aload #24
    //   1004: dload #15
    //   1006: d2f
    //   1007: invokevirtual m_21153_ : (F)V
    //   1010: aload #23
    //   1012: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1015: ldc_w 'move'
    //   1018: dconst_1
    //   1019: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1022: aload #23
    //   1024: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1027: ldc 'cnt1'
    //   1029: ldc2_w 9.0
    //   1032: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1035: aload #23
    //   1037: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1040: ldc 'cnt6'
    //   1042: ldc2_w -0.5
    //   1045: aload #7
    //   1047: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1050: ldc 'cnt3'
    //   1052: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1055: ldc2_w 0.01
    //   1058: dmul
    //   1059: dadd
    //   1060: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1063: aload #23
    //   1065: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1068: ldc_w 'speed'
    //   1071: ldc2_w 0.5
    //   1074: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1077: aload #22
    //   1079: aload #23
    //   1081: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1084: pop
    //   1085: aload #7
    //   1087: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1090: ldc 'cnt3'
    //   1092: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1095: ldc2_w 8.0
    //   1098: dcmpl
    //   1099: ifle -> 1902
    //   1102: aload #7
    //   1104: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1107: ldc 'PRESS_Z'
    //   1109: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1112: ifeq -> 1132
    //   1115: aload #7
    //   1117: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1120: ldc 'cnt3'
    //   1122: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1125: ldc2_w 30.0
    //   1128: dcmpg
    //   1129: iflt -> 1902
    //   1132: aload #7
    //   1134: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1137: ldc 'skill'
    //   1139: dconst_0
    //   1140: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1143: goto -> 1902
    //   1146: aload #7
    //   1148: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1151: ldc 'cnt1'
    //   1153: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1156: dconst_1
    //   1157: dcmpg
    //   1158: ifgt -> 1408
    //   1161: aload #7
    //   1163: instanceof net/minecraft/world/entity/LivingEntity
    //   1166: ifeq -> 1223
    //   1169: aload #7
    //   1171: checkcast net/minecraft/world/entity/LivingEntity
    //   1174: astore #22
    //   1176: aload #22
    //   1178: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1181: invokevirtual m_5776_ : ()Z
    //   1184: ifne -> 1223
    //   1187: aload #22
    //   1189: new net/minecraft/world/effect/MobEffectInstance
    //   1192: dup
    //   1193: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1196: invokevirtual get : ()Ljava/lang/Object;
    //   1199: checkcast net/minecraft/world/effect/MobEffect
    //   1202: aload #7
    //   1204: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1207: ldc 'COOLDOWN_TICKS'
    //   1209: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1212: d2i
    //   1213: iconst_0
    //   1214: iconst_0
    //   1215: iconst_0
    //   1216: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1219: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1222: pop
    //   1223: aload #7
    //   1225: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1228: ldc 'PRESS_Z'
    //   1230: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1233: ifeq -> 1369
    //   1236: aload #7
    //   1238: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1241: ldc 'cnt1'
    //   1243: aload #7
    //   1245: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1248: ldc 'cnt1'
    //   1250: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1253: dconst_0
    //   1254: invokestatic min : (DD)D
    //   1257: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1260: aload #7
    //   1262: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1265: ldc 'cnt6'
    //   1267: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1270: ldc2_w 5.0
    //   1273: dcmpg
    //   1274: ifge -> 1369
    //   1277: aload #7
    //   1279: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1282: ldc 'cnt6'
    //   1284: aload #7
    //   1286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1289: ldc 'cnt6'
    //   1291: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1294: ldc2_w 0.1
    //   1297: dadd
    //   1298: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1301: aload #7
    //   1303: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1306: ldc 'cnt6'
    //   1308: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1311: ldc2_w 5.0
    //   1314: dcmpl
    //   1315: iflt -> 1369
    //   1318: aload #7
    //   1320: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1323: ldc 'cnt6'
    //   1325: ldc2_w 5.0
    //   1328: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1331: aload_0
    //   1332: instanceof net/minecraft/world/level/Level
    //   1335: ifeq -> 1369
    //   1338: aload_0
    //   1339: checkcast net/minecraft/world/level/Level
    //   1342: astore #22
    //   1344: aload #22
    //   1346: invokevirtual m_5776_ : ()Z
    //   1349: ifne -> 1369
    //   1352: aload #22
    //   1354: aconst_null
    //   1355: dload #9
    //   1357: dload #11
    //   1359: dload #13
    //   1361: fconst_0
    //   1362: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1365: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1368: pop
    //   1369: aload #7
    //   1371: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1374: ldc 'cnt6'
    //   1376: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1379: ldc2_w 5.0
    //   1382: dcmpl
    //   1383: iflt -> 1398
    //   1386: aload_0
    //   1387: aload #7
    //   1389: ldc2_w 10.0
    //   1392: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   1395: goto -> 1902
    //   1398: aload_0
    //   1399: aload #7
    //   1401: dconst_0
    //   1402: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   1405: goto -> 1902
    //   1408: aload #7
    //   1410: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1413: ldc 'cnt1'
    //   1415: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1418: ldc2_w 5.0
    //   1421: ldc2_w 3.0
    //   1424: aload #7
    //   1426: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1429: ldc 'cnt6'
    //   1431: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1434: dmul
    //   1435: dadd
    //   1436: dcmpg
    //   1437: ifgt -> 1867
    //   1440: aload #7
    //   1442: instanceof net/minecraft/world/entity/LivingEntity
    //   1445: ifeq -> 1486
    //   1448: aload #7
    //   1450: checkcast net/minecraft/world/entity/LivingEntity
    //   1453: astore #22
    //   1455: aload #22
    //   1457: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1460: invokevirtual m_5776_ : ()Z
    //   1463: ifne -> 1486
    //   1466: aload #22
    //   1468: new net/minecraft/world/effect/MobEffectInstance
    //   1471: dup
    //   1472: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1475: iconst_5
    //   1476: iconst_5
    //   1477: iconst_0
    //   1478: iconst_0
    //   1479: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1482: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1485: pop
    //   1486: iconst_0
    //   1487: istore #22
    //   1489: iload #22
    //   1491: iconst_2
    //   1492: if_icmpge -> 1864
    //   1495: dload_1
    //   1496: invokestatic random : ()D
    //   1499: ldc2_w 0.5
    //   1502: dsub
    //   1503: ldc2_w 6.0
    //   1506: ldc2_w 3.0
    //   1509: aload #7
    //   1511: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1514: ldc 'cnt6'
    //   1516: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1519: dmul
    //   1520: dadd
    //   1521: dmul
    //   1522: dadd
    //   1523: dstore #9
    //   1525: dload_3
    //   1526: invokestatic random : ()D
    //   1529: ldc2_w 2.0
    //   1532: ldc2_w 3.0
    //   1535: aload #7
    //   1537: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1540: ldc 'cnt6'
    //   1542: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1545: dmul
    //   1546: dadd
    //   1547: dmul
    //   1548: dadd
    //   1549: ldc2_w 1.5
    //   1552: dadd
    //   1553: dstore #11
    //   1555: dload #5
    //   1557: invokestatic random : ()D
    //   1560: ldc2_w 0.5
    //   1563: dsub
    //   1564: ldc2_w 6.0
    //   1567: ldc2_w 3.0
    //   1570: aload #7
    //   1572: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1575: ldc 'cnt6'
    //   1577: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1580: dmul
    //   1581: dadd
    //   1582: dmul
    //   1583: dadd
    //   1584: dstore #13
    //   1586: aload_0
    //   1587: instanceof net/minecraft/server/level/ServerLevel
    //   1590: ifeq -> 1858
    //   1593: aload_0
    //   1594: checkcast net/minecraft/server/level/ServerLevel
    //   1597: astore #23
    //   1599: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.EMBER_INSECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1602: invokevirtual get : ()Ljava/lang/Object;
    //   1605: checkcast net/minecraft/world/entity/EntityType
    //   1608: aload #23
    //   1610: aconst_null
    //   1611: aconst_null
    //   1612: dload #9
    //   1614: dload #11
    //   1616: dload #13
    //   1618: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1621: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1624: iconst_0
    //   1625: iconst_0
    //   1626: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1629: astore #24
    //   1631: aload #24
    //   1633: ifnull -> 1858
    //   1636: aload #24
    //   1638: aload_0
    //   1639: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1644: invokeinterface m_188501_ : ()F
    //   1649: ldc 360.0
    //   1651: fmul
    //   1652: invokevirtual m_146922_ : (F)V
    //   1655: aload #7
    //   1657: aload #24
    //   1659: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1662: aload #24
    //   1664: astore #25
    //   1666: aload #25
    //   1668: aload #7
    //   1670: invokevirtual m_146908_ : ()F
    //   1673: invokevirtual m_146922_ : (F)V
    //   1676: aload #25
    //   1678: aload #7
    //   1680: invokevirtual m_146909_ : ()F
    //   1683: invokevirtual m_146926_ : (F)V
    //   1686: aload #25
    //   1688: aload #25
    //   1690: invokevirtual m_146908_ : ()F
    //   1693: invokevirtual m_5618_ : (F)V
    //   1696: aload #25
    //   1698: aload #25
    //   1700: invokevirtual m_146908_ : ()F
    //   1703: invokevirtual m_5616_ : (F)V
    //   1706: aload #25
    //   1708: aload #25
    //   1710: invokevirtual m_146908_ : ()F
    //   1713: putfield f_19859_ : F
    //   1716: aload #25
    //   1718: aload #25
    //   1720: invokevirtual m_146909_ : ()F
    //   1723: putfield f_19860_ : F
    //   1726: aload #25
    //   1728: instanceof net/minecraft/world/entity/LivingEntity
    //   1731: ifeq -> 1761
    //   1734: aload #25
    //   1736: checkcast net/minecraft/world/entity/LivingEntity
    //   1739: astore #26
    //   1741: aload #26
    //   1743: aload #26
    //   1745: invokevirtual m_146908_ : ()F
    //   1748: putfield f_20884_ : F
    //   1751: aload #26
    //   1753: aload #26
    //   1755: invokevirtual m_146908_ : ()F
    //   1758: putfield f_20886_ : F
    //   1761: aload #24
    //   1763: instanceof net/minecraft/world/entity/LivingEntity
    //   1766: ifeq -> 1803
    //   1769: aload #24
    //   1771: checkcast net/minecraft/world/entity/LivingEntity
    //   1774: astore #25
    //   1776: aload #25
    //   1778: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1781: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1784: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1787: ifeq -> 1803
    //   1790: aload #25
    //   1792: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1795: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1798: dload #15
    //   1800: invokevirtual m_22100_ : (D)V
    //   1803: aload #24
    //   1805: instanceof net/minecraft/world/entity/LivingEntity
    //   1808: ifeq -> 1826
    //   1811: aload #24
    //   1813: checkcast net/minecraft/world/entity/LivingEntity
    //   1816: astore #25
    //   1818: aload #25
    //   1820: dload #15
    //   1822: d2f
    //   1823: invokevirtual m_21153_ : (F)V
    //   1826: aload #24
    //   1828: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1831: ldc 'cnt6'
    //   1833: aload #7
    //   1835: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1838: ldc 'cnt1'
    //   1840: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1843: ldc2_w 0.1
    //   1846: dmul
    //   1847: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1850: aload #23
    //   1852: aload #24
    //   1854: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1857: pop
    //   1858: iinc #22, 1
    //   1861: goto -> 1489
    //   1864: goto -> 1902
    //   1867: aload #7
    //   1869: instanceof net/minecraft/world/entity/LivingEntity
    //   1872: ifeq -> 1891
    //   1875: aload #7
    //   1877: checkcast net/minecraft/world/entity/LivingEntity
    //   1880: astore #22
    //   1882: aload #22
    //   1884: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1887: iconst_1
    //   1888: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1891: aload #7
    //   1893: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1896: ldc 'skill'
    //   1898: dconst_0
    //   1899: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1902: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #24	-> 0
    //   #25	-> 5
    //   #26	-> 6
    //   #27	-> 9
    //   #28	-> 12
    //   #29	-> 15
    //   #30	-> 18
    //   #31	-> 21
    //   #32	-> 24
    //   #33	-> 27
    //   #34	-> 30
    //   #35	-> 52
    //   #36	-> 78
    //   #37	-> 98
    //   #38	-> 124
    //   #39	-> 173
    //   #40	-> 188
    //   #41	-> 217
    //   #43	-> 231
    //   #46	-> 244
    //   #47	-> 252
    //   #48	-> 278
    //   #49	-> 299
    //   #50	-> 310
    //   #51	-> 322
    //   #52	-> 380
    //   #55	-> 391
    //   #56	-> 408
    //   #59	-> 419
    //   #60	-> 434
    //   #61	-> 460
    //   #62	-> 496
    //   #63	-> 511
    //   #64	-> 537
    //   #65	-> 557
    //   #66	-> 572
    //   #67	-> 581
    //   #68	-> 594
    //   #69	-> 616
    //   #70	-> 643
    //   #71	-> 665
    //   #72	-> 693
    //   #73	-> 742
    //   #74	-> 770
    //   #75	-> 783
    //   #76	-> 815
    //   #77	-> 820
    //   #78	-> 839
    //   #80	-> 846
    //   #81	-> 850
    //   #82	-> 860
    //   #83	-> 870
    //   #84	-> 880
    //   #85	-> 890
    //   #86	-> 900
    //   #87	-> 910
    //   #88	-> 925
    //   #89	-> 935
    //   #92	-> 945
    //   #93	-> 974
    //   #94	-> 987
    //   #95	-> 1002
    //   #96	-> 1010
    //   #97	-> 1022
    //   #98	-> 1035
    //   #99	-> 1063
    //   #100	-> 1077
    //   #103	-> 1085
    //   #104	-> 1102
    //   #105	-> 1132
    //   #110	-> 1146
    //   #111	-> 1161
    //   #112	-> 1187
    //   #113	-> 1223
    //   #114	-> 1236
    //   #115	-> 1260
    //   #116	-> 1277
    //   #117	-> 1301
    //   #118	-> 1318
    //   #119	-> 1331
    //   #120	-> 1352
    //   #124	-> 1369
    //   #125	-> 1386
    //   #127	-> 1398
    //   #130	-> 1408
    //   #131	-> 1440
    //   #132	-> 1466
    //   #133	-> 1486
    //   #134	-> 1495
    //   #135	-> 1525
    //   #136	-> 1555
    //   #137	-> 1586
    //   #138	-> 1599
    //   #139	-> 1631
    //   #140	-> 1636
    //   #141	-> 1655
    //   #143	-> 1662
    //   #144	-> 1666
    //   #145	-> 1676
    //   #146	-> 1686
    //   #147	-> 1696
    //   #148	-> 1706
    //   #149	-> 1716
    //   #150	-> 1726
    //   #151	-> 1741
    //   #152	-> 1751
    //   #155	-> 1761
    //   #156	-> 1790
    //   #157	-> 1803
    //   #158	-> 1818
    //   #159	-> 1826
    //   #160	-> 1850
    //   #133	-> 1858
    //   #165	-> 1867
    //   #166	-> 1882
    //   #167	-> 1891
    //   #171	-> 1902
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   67	31	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   113	8	22	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   141	25	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   267	32	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   449	47	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   526	31	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   572	9	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   925	20	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   850	95	24	_ent	Lnet/minecraft/world/entity/Entity;
    //   960	27	24	_livingEntity46	Lnet/minecraft/world/entity/LivingEntity;
    //   1002	8	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   815	270	23	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   783	302	22	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1176	47	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1344	25	22	_level	Lnet/minecraft/world/level/Level;
    //   1455	31	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1741	20	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1666	95	25	_ent	Lnet/minecraft/world/entity/Entity;
    //   1776	27	25	_livingEntity88	Lnet/minecraft/world/entity/LivingEntity;
    //   1818	8	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1631	227	24	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1599	259	23	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1489	375	22	index0	I
    //   1882	9	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1903	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1903	1	x	D
    //   0	1903	3	y	D
    //   0	1903	5	z	D
    //   0	1903	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1894	8	logic_a	Z
    //   12	1891	9	x_pos	D
    //   15	1888	11	y_pos	D
    //   18	1885	13	z_pos	D
    //   21	1882	15	HP	D
    //   24	1879	17	pitch	D
    //   27	1876	19	yaw	D
    //   30	1873	21	target	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueEmberInsectsProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */