package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class Crystal1Procedure {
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
    //   36: dconst_0
    //   37: dstore #27
    //   39: dconst_0
    //   40: dstore #29
    //   42: ldc ''
    //   44: astore #31
    //   46: aload #7
    //   48: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   51: ldc 'cnt1'
    //   53: aload #7
    //   55: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   58: ldc 'cnt1'
    //   60: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   63: dconst_1
    //   64: dadd
    //   65: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   68: aload #7
    //   70: instanceof net/minecraft/world/entity/Mob
    //   73: ifeq -> 91
    //   76: aload #7
    //   78: checkcast net/minecraft/world/entity/Mob
    //   81: astore #32
    //   83: aload #32
    //   85: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   88: goto -> 92
    //   91: aconst_null
    //   92: instanceof net/minecraft/world/entity/LivingEntity
    //   95: ifeq -> 264
    //   98: aload #7
    //   100: instanceof net/minecraft/world/entity/LivingEntity
    //   103: ifeq -> 145
    //   106: aload #7
    //   108: checkcast net/minecraft/world/entity/LivingEntity
    //   111: astore #33
    //   113: aload #33
    //   115: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   118: invokevirtual m_5776_ : ()Z
    //   121: ifne -> 145
    //   124: aload #33
    //   126: new net/minecraft/world/effect/MobEffectInstance
    //   129: dup
    //   130: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   133: iconst_2
    //   134: bipush #9
    //   136: iconst_0
    //   137: iconst_0
    //   138: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   141: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   144: pop
    //   145: aload #7
    //   147: instanceof net/minecraft/world/entity/Mob
    //   150: ifeq -> 168
    //   153: aload #7
    //   155: checkcast net/minecraft/world/entity/Mob
    //   158: astore #33
    //   160: aload #33
    //   162: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   165: goto -> 169
    //   168: aconst_null
    //   169: invokevirtual m_20185_ : ()D
    //   172: aload #7
    //   174: instanceof net/minecraft/world/entity/Mob
    //   177: ifeq -> 195
    //   180: aload #7
    //   182: checkcast net/minecraft/world/entity/Mob
    //   185: astore #34
    //   187: aload #34
    //   189: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   192: goto -> 196
    //   195: aconst_null
    //   196: invokevirtual m_20186_ : ()D
    //   199: aload #7
    //   201: instanceof net/minecraft/world/entity/Mob
    //   204: ifeq -> 222
    //   207: aload #7
    //   209: checkcast net/minecraft/world/entity/Mob
    //   212: astore #33
    //   214: aload #33
    //   216: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   219: goto -> 223
    //   222: aconst_null
    //   223: invokevirtual m_20206_ : ()F
    //   226: f2d
    //   227: ldc2_w 0.5
    //   230: dmul
    //   231: dadd
    //   232: aload #7
    //   234: instanceof net/minecraft/world/entity/Mob
    //   237: ifeq -> 255
    //   240: aload #7
    //   242: checkcast net/minecraft/world/entity/Mob
    //   245: astore #33
    //   247: aload #33
    //   249: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   252: goto -> 256
    //   255: aconst_null
    //   256: invokevirtual m_20189_ : ()D
    //   259: aload #7
    //   261: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   264: aload #7
    //   266: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   269: dstore #29
    //   271: aload #7
    //   273: invokevirtual m_146908_ : ()F
    //   276: ldc 90.0
    //   278: fadd
    //   279: f2d
    //   280: invokestatic toRadians : (D)D
    //   283: dstore #19
    //   285: aload #7
    //   287: invokevirtual m_146909_ : ()F
    //   290: f2d
    //   291: invokestatic toRadians : (D)D
    //   294: dstore #17
    //   296: fconst_0
    //   297: aload #7
    //   299: invokevirtual m_20205_ : ()F
    //   302: fadd
    //   303: f2d
    //   304: dstore #21
    //   306: aload #7
    //   308: invokevirtual m_20185_ : ()D
    //   311: dload #19
    //   313: invokestatic cos : (D)D
    //   316: dload #17
    //   318: invokestatic cos : (D)D
    //   321: dmul
    //   322: dload #21
    //   324: dmul
    //   325: dadd
    //   326: dstore #9
    //   328: aload #7
    //   330: invokevirtual m_20186_ : ()D
    //   333: aload #7
    //   335: invokevirtual m_20206_ : ()F
    //   338: f2d
    //   339: ldc2_w 0.75
    //   342: dmul
    //   343: dadd
    //   344: dload #17
    //   346: invokestatic sin : (D)D
    //   349: ldc2_w -1.0
    //   352: dmul
    //   353: dload #21
    //   355: dmul
    //   356: dadd
    //   357: dstore #11
    //   359: aload #7
    //   361: invokevirtual m_20189_ : ()D
    //   364: dload #19
    //   366: invokestatic sin : (D)D
    //   369: dload #17
    //   371: invokestatic cos : (D)D
    //   374: dmul
    //   375: dload #21
    //   377: dmul
    //   378: dadd
    //   379: dstore #13
    //   381: aload #7
    //   383: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   386: ldc 'cnt1'
    //   388: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   391: ldc2_w 2.0
    //   394: dcmpg
    //   395: ifgt -> 958
    //   398: aload #7
    //   400: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   403: ldc 'cnt1'
    //   405: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   408: dconst_1
    //   409: dcmpl
    //   410: ifne -> 437
    //   413: aload #7
    //   415: instanceof net/minecraft/world/entity/LivingEntity
    //   418: ifeq -> 437
    //   421: aload #7
    //   423: checkcast net/minecraft/world/entity/LivingEntity
    //   426: astore #32
    //   428: aload #32
    //   430: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   433: iconst_1
    //   434: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   437: aload #7
    //   439: instanceof net/minecraft/world/entity/LivingEntity
    //   442: ifeq -> 499
    //   445: aload #7
    //   447: checkcast net/minecraft/world/entity/LivingEntity
    //   450: astore #32
    //   452: aload #32
    //   454: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   457: invokevirtual m_5776_ : ()Z
    //   460: ifne -> 499
    //   463: aload #32
    //   465: new net/minecraft/world/effect/MobEffectInstance
    //   468: dup
    //   469: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   472: invokevirtual get : ()Ljava/lang/Object;
    //   475: checkcast net/minecraft/world/effect/MobEffect
    //   478: aload #7
    //   480: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   483: ldc 'COOLDOWN_TICKS'
    //   485: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   488: d2i
    //   489: iconst_0
    //   490: iconst_0
    //   491: iconst_0
    //   492: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   495: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   498: pop
    //   499: aload #7
    //   501: instanceof net/minecraft/world/entity/Mob
    //   504: ifeq -> 522
    //   507: aload #7
    //   509: checkcast net/minecraft/world/entity/Mob
    //   512: astore #32
    //   514: aload #32
    //   516: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   519: goto -> 523
    //   522: aconst_null
    //   523: instanceof net/minecraft/world/entity/LivingEntity
    //   526: ifeq -> 540
    //   529: aload #7
    //   531: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   534: ldc 'PRESS_Z'
    //   536: iconst_0
    //   537: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   540: aload #7
    //   542: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   545: ldc 'PRESS_Z'
    //   547: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   550: ifeq -> 744
    //   553: aload #7
    //   555: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   558: ldc 'cnt1'
    //   560: aload #7
    //   562: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   565: ldc 'cnt1'
    //   567: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   570: dconst_1
    //   571: invokestatic min : (DD)D
    //   574: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   577: aload #7
    //   579: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   582: ldc 'cnt6'
    //   584: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   587: ldc2_w 5.0
    //   590: dcmpg
    //   591: ifge -> 744
    //   594: aload #7
    //   596: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   599: ldc 'cnt6'
    //   601: aload #7
    //   603: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   606: ldc 'cnt6'
    //   608: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   611: ldc2_w 0.1
    //   614: dadd
    //   615: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   618: aload #7
    //   620: instanceof net/minecraft/world/entity/player/Player
    //   623: ifeq -> 676
    //   626: aload #7
    //   628: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   631: aconst_null
    //   632: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   635: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   638: dup
    //   639: invokespecial <init> : ()V
    //   642: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   645: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   648: getfield PlayerCursePowerChange : D
    //   651: dconst_1
    //   652: dsub
    //   653: dstore #32
    //   655: aload #7
    //   657: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   660: aconst_null
    //   661: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   664: dload #32
    //   666: aload #7
    //   668: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   673: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   676: aload #7
    //   678: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   681: ldc 'cnt6'
    //   683: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   686: ldc2_w 5.0
    //   689: dcmpl
    //   690: iflt -> 744
    //   693: aload #7
    //   695: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   698: ldc 'cnt6'
    //   700: ldc2_w 5.0
    //   703: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   706: aload_0
    //   707: instanceof net/minecraft/world/level/Level
    //   710: ifeq -> 744
    //   713: aload_0
    //   714: checkcast net/minecraft/world/level/Level
    //   717: astore #32
    //   719: aload #32
    //   721: invokevirtual m_5776_ : ()Z
    //   724: ifne -> 744
    //   727: aload #32
    //   729: aconst_null
    //   730: dload #9
    //   732: dload #11
    //   734: dload #13
    //   736: fconst_0
    //   737: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   740: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   743: pop
    //   744: aload #7
    //   746: instanceof net/minecraft/world/entity/LivingEntity
    //   749: ifeq -> 799
    //   752: aload #7
    //   754: checkcast net/minecraft/world/entity/LivingEntity
    //   757: astore #32
    //   759: aload #32
    //   761: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   764: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   767: invokevirtual get : ()Ljava/lang/Object;
    //   770: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   773: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   776: ifeq -> 799
    //   779: aload #32
    //   781: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   784: invokevirtual get : ()Ljava/lang/Object;
    //   787: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   790: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   793: ldc2_w -4.0
    //   796: invokevirtual m_22100_ : (D)V
    //   799: aload_0
    //   800: aload #7
    //   802: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   805: ldc_w 3.0
    //   808: aload #7
    //   810: invokevirtual m_20205_ : ()F
    //   813: fadd
    //   814: f2d
    //   815: dstore #21
    //   817: iconst_0
    //   818: istore #32
    //   820: iload #32
    //   822: ldc2_w 2.0
    //   825: dload #29
    //   827: dmul
    //   828: d2i
    //   829: if_icmpge -> 958
    //   832: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   835: dconst_0
    //   836: ldc2_w 360.0
    //   839: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   842: invokestatic toRadians : (D)D
    //   845: dstore #19
    //   847: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   850: dconst_0
    //   851: ldc2_w 360.0
    //   854: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   857: invokestatic toRadians : (D)D
    //   860: dstore #17
    //   862: aload_0
    //   863: dconst_0
    //   864: dconst_1
    //   865: dconst_0
    //   866: dload #21
    //   868: dload #9
    //   870: dload #19
    //   872: invokestatic cos : (D)D
    //   875: dload #17
    //   877: invokestatic cos : (D)D
    //   880: dmul
    //   881: dload #21
    //   883: dmul
    //   884: dadd
    //   885: dload #9
    //   887: dload #11
    //   889: dload #17
    //   891: invokestatic sin : (D)D
    //   894: ldc2_w -1.0
    //   897: dmul
    //   898: dload #21
    //   900: dmul
    //   901: dadd
    //   902: dload #11
    //   904: dload #13
    //   906: dload #19
    //   908: invokestatic sin : (D)D
    //   911: dload #17
    //   913: invokestatic cos : (D)D
    //   916: dmul
    //   917: dload #21
    //   919: dmul
    //   920: dadd
    //   921: dload #13
    //   923: aload #7
    //   925: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   928: ldc 'cnt6'
    //   930: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   933: ldc2_w 5.0
    //   936: dcmpl
    //   937: iflt -> 946
    //   940: ldc_w 'minecraft:enchanted_hit'
    //   943: goto -> 949
    //   946: ldc_w 'minecraft:crit'
    //   949: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   952: iinc #32, 1
    //   955: goto -> 820
    //   958: aload #7
    //   960: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   963: ldc 'cnt1'
    //   965: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   968: ldc2_w 3.0
    //   971: dcmpl
    //   972: ifne -> 1700
    //   975: bipush #20
    //   977: aload #7
    //   979: instanceof net/minecraft/world/entity/LivingEntity
    //   982: ifeq -> 1017
    //   985: aload #7
    //   987: checkcast net/minecraft/world/entity/LivingEntity
    //   990: astore #32
    //   992: aload #32
    //   994: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   997: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1000: ifeq -> 1017
    //   1003: aload #32
    //   1005: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1008: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1011: invokevirtual m_19564_ : ()I
    //   1014: goto -> 1018
    //   1017: iconst_0
    //   1018: iconst_4
    //   1019: imul
    //   1020: iadd
    //   1021: i2d
    //   1022: dstore #15
    //   1024: aload #7
    //   1026: invokevirtual m_146908_ : ()F
    //   1029: ldc 90.0
    //   1031: fadd
    //   1032: f2d
    //   1033: invokestatic toRadians : (D)D
    //   1036: dstore #19
    //   1038: aload #7
    //   1040: invokevirtual m_146909_ : ()F
    //   1043: f2d
    //   1044: invokestatic toRadians : (D)D
    //   1047: dstore #17
    //   1049: fconst_0
    //   1050: aload #7
    //   1052: invokevirtual m_20205_ : ()F
    //   1055: fadd
    //   1056: f2d
    //   1057: dstore #21
    //   1059: aload #7
    //   1061: invokevirtual m_20185_ : ()D
    //   1064: dload #19
    //   1066: invokestatic cos : (D)D
    //   1069: dload #17
    //   1071: invokestatic cos : (D)D
    //   1074: dmul
    //   1075: dload #21
    //   1077: dmul
    //   1078: dadd
    //   1079: dstore #9
    //   1081: aload #7
    //   1083: invokevirtual m_20186_ : ()D
    //   1086: aload #7
    //   1088: invokevirtual m_20206_ : ()F
    //   1091: f2d
    //   1092: ldc2_w 0.75
    //   1095: dmul
    //   1096: dadd
    //   1097: dload #17
    //   1099: invokestatic sin : (D)D
    //   1102: ldc2_w -1.0
    //   1105: dmul
    //   1106: dload #21
    //   1108: dmul
    //   1109: dadd
    //   1110: dstore #11
    //   1112: aload #7
    //   1114: invokevirtual m_20189_ : ()D
    //   1117: dload #19
    //   1119: invokestatic sin : (D)D
    //   1122: dload #17
    //   1124: invokestatic cos : (D)D
    //   1127: dmul
    //   1128: dload #21
    //   1130: dmul
    //   1131: dadd
    //   1132: dstore #13
    //   1134: ldc2_w 8.0
    //   1137: dstore #23
    //   1139: aload #7
    //   1141: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade112Entity
    //   1144: ifeq -> 1162
    //   1147: aload #7
    //   1149: checkcast net/mcreator/jujutsucraft/entity/CursedSpiritGrade112Entity
    //   1152: astore #32
    //   1154: aload #32
    //   1156: invokevirtual getTexture : ()Ljava/lang/String;
    //   1159: goto -> 1165
    //   1162: ldc_w 'null'
    //   1165: astore #31
    //   1167: aload_0
    //   1168: instanceof net/minecraft/server/level/ServerLevel
    //   1171: ifeq -> 1601
    //   1174: aload_0
    //   1175: checkcast net/minecraft/server/level/ServerLevel
    //   1178: astore #32
    //   1180: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_CRYSTAL : Lnet/minecraftforge/registries/RegistryObject;
    //   1183: invokevirtual get : ()Ljava/lang/Object;
    //   1186: checkcast net/minecraft/world/entity/EntityType
    //   1189: aload #32
    //   1191: aconst_null
    //   1192: aconst_null
    //   1193: dload #9
    //   1195: dload #11
    //   1197: dload #13
    //   1199: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1202: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1205: iconst_0
    //   1206: iconst_0
    //   1207: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1210: astore #33
    //   1212: aload #33
    //   1214: ifnull -> 1601
    //   1217: aload #33
    //   1219: aload_0
    //   1220: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1225: invokeinterface m_188501_ : ()F
    //   1230: ldc_w 360.0
    //   1233: fmul
    //   1234: invokevirtual m_146922_ : (F)V
    //   1237: aload #7
    //   1239: aload #33
    //   1241: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1244: aload #33
    //   1246: astore #34
    //   1248: aload #34
    //   1250: aload #7
    //   1252: invokevirtual m_146908_ : ()F
    //   1255: invokevirtual m_146922_ : (F)V
    //   1258: aload #34
    //   1260: aload #7
    //   1262: invokevirtual m_146909_ : ()F
    //   1265: invokevirtual m_146926_ : (F)V
    //   1268: aload #34
    //   1270: aload #34
    //   1272: invokevirtual m_146908_ : ()F
    //   1275: invokevirtual m_5618_ : (F)V
    //   1278: aload #34
    //   1280: aload #34
    //   1282: invokevirtual m_146908_ : ()F
    //   1285: invokevirtual m_5616_ : (F)V
    //   1288: aload #34
    //   1290: aload #34
    //   1292: invokevirtual m_146908_ : ()F
    //   1295: putfield f_19859_ : F
    //   1298: aload #34
    //   1300: aload #34
    //   1302: invokevirtual m_146909_ : ()F
    //   1305: putfield f_19860_ : F
    //   1308: aload #34
    //   1310: instanceof net/minecraft/world/entity/LivingEntity
    //   1313: ifeq -> 1343
    //   1316: aload #34
    //   1318: checkcast net/minecraft/world/entity/LivingEntity
    //   1321: astore #35
    //   1323: aload #35
    //   1325: aload #35
    //   1327: invokevirtual m_146908_ : ()F
    //   1330: putfield f_20884_ : F
    //   1333: aload #35
    //   1335: aload #35
    //   1337: invokevirtual m_146908_ : ()F
    //   1340: putfield f_20886_ : F
    //   1343: aload #33
    //   1345: instanceof net/minecraft/world/entity/LivingEntity
    //   1348: ifeq -> 1385
    //   1351: aload #33
    //   1353: checkcast net/minecraft/world/entity/LivingEntity
    //   1356: astore #34
    //   1358: aload #34
    //   1360: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1363: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1366: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1369: ifeq -> 1385
    //   1372: aload #34
    //   1374: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1377: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1380: dload #15
    //   1382: invokevirtual m_22100_ : (D)V
    //   1385: aload #33
    //   1387: instanceof net/minecraft/world/entity/LivingEntity
    //   1390: ifeq -> 1408
    //   1393: aload #33
    //   1395: checkcast net/minecraft/world/entity/LivingEntity
    //   1398: astore #34
    //   1400: aload #34
    //   1402: dload #15
    //   1404: d2f
    //   1405: invokevirtual m_21153_ : (F)V
    //   1408: aload #33
    //   1410: instanceof net/minecraft/world/entity/LivingEntity
    //   1413: ifeq -> 1461
    //   1416: aload #33
    //   1418: checkcast net/minecraft/world/entity/LivingEntity
    //   1421: astore #34
    //   1423: aload #34
    //   1425: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1428: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1431: invokevirtual get : ()Ljava/lang/Object;
    //   1434: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1437: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1440: ifeq -> 1461
    //   1443: aload #34
    //   1445: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1448: invokevirtual get : ()Ljava/lang/Object;
    //   1451: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1454: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1457: dconst_1
    //   1458: invokevirtual m_22100_ : (D)V
    //   1461: aload #33
    //   1463: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1466: ldc 'cnt6'
    //   1468: aload #7
    //   1470: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1473: ldc 'cnt6'
    //   1475: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1478: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1481: aload #33
    //   1483: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1486: ldc_w 'x_power'
    //   1489: aload #7
    //   1491: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1494: getfield f_82479_ : D
    //   1497: dload #23
    //   1499: dmul
    //   1500: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1503: aload #33
    //   1505: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1508: ldc_w 'y_power'
    //   1511: aload #7
    //   1513: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1516: getfield f_82480_ : D
    //   1519: dload #23
    //   1521: dmul
    //   1522: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1525: aload #33
    //   1527: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1530: ldc_w 'z_power'
    //   1533: aload #7
    //   1535: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1538: getfield f_82481_ : D
    //   1541: dload #23
    //   1543: dmul
    //   1544: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1547: aload #33
    //   1549: instanceof net/mcreator/jujutsucraft/entity/EntityCrystalEntity
    //   1552: ifeq -> 1563
    //   1555: aload #33
    //   1557: ldc_w 'act1'
    //   1560: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   1563: aload #7
    //   1565: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade112Entity
    //   1568: ifeq -> 1593
    //   1571: aload #33
    //   1573: instanceof net/mcreator/jujutsucraft/entity/EntityCrystalEntity
    //   1576: ifeq -> 1593
    //   1579: aload #33
    //   1581: checkcast net/mcreator/jujutsucraft/entity/EntityCrystalEntity
    //   1584: astore #34
    //   1586: aload #34
    //   1588: aload #31
    //   1590: invokevirtual setTexture : (Ljava/lang/String;)V
    //   1593: aload #32
    //   1595: aload #33
    //   1597: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1600: pop
    //   1601: aload_0
    //   1602: instanceof net/minecraft/world/level/Level
    //   1605: ifeq -> 1700
    //   1608: aload_0
    //   1609: checkcast net/minecraft/world/level/Level
    //   1612: astore #32
    //   1614: aload #32
    //   1616: invokevirtual m_5776_ : ()Z
    //   1619: ifne -> 1664
    //   1622: aload #32
    //   1624: aconst_null
    //   1625: dload_1
    //   1626: dload_3
    //   1627: dload #5
    //   1629: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1632: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1635: new net/minecraft/resources/ResourceLocation
    //   1638: dup
    //   1639: ldc_w 'jujutsucraft:frame_set'
    //   1642: invokespecial <init> : (Ljava/lang/String;)V
    //   1645: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1650: checkcast net/minecraft/sounds/SoundEvent
    //   1653: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1656: fconst_2
    //   1657: fconst_1
    //   1658: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1661: goto -> 1700
    //   1664: aload #32
    //   1666: dload_1
    //   1667: dload_3
    //   1668: dload #5
    //   1670: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1673: new net/minecraft/resources/ResourceLocation
    //   1676: dup
    //   1677: ldc_w 'jujutsucraft:frame_set'
    //   1680: invokespecial <init> : (Ljava/lang/String;)V
    //   1683: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1688: checkcast net/minecraft/sounds/SoundEvent
    //   1691: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1694: fconst_2
    //   1695: fconst_1
    //   1696: iconst_0
    //   1697: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1700: aload #7
    //   1702: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1705: ldc 'cnt1'
    //   1707: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1710: ldc2_w 4.0
    //   1713: dcmpl
    //   1714: iflt -> 1729
    //   1717: aload #7
    //   1719: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1722: ldc_w 'skill'
    //   1725: dconst_0
    //   1726: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1729: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #32	-> 0
    //   #33	-> 5
    //   #34	-> 6
    //   #35	-> 9
    //   #36	-> 12
    //   #37	-> 15
    //   #38	-> 18
    //   #39	-> 21
    //   #40	-> 24
    //   #41	-> 27
    //   #42	-> 30
    //   #43	-> 33
    //   #44	-> 36
    //   #45	-> 39
    //   #46	-> 42
    //   #47	-> 46
    //   #48	-> 68
    //   #49	-> 98
    //   #50	-> 124
    //   #51	-> 145
    //   #52	-> 172
    //   #53	-> 232
    //   #51	-> 261
    //   #55	-> 264
    //   #56	-> 271
    //   #57	-> 285
    //   #58	-> 296
    //   #59	-> 306
    //   #60	-> 328
    //   #61	-> 359
    //   #62	-> 381
    //   #63	-> 398
    //   #64	-> 413
    //   #65	-> 428
    //   #67	-> 437
    //   #68	-> 463
    //   #69	-> 499
    //   #70	-> 529
    //   #72	-> 540
    //   #73	-> 553
    //   #74	-> 577
    //   #75	-> 594
    //   #76	-> 618
    //   #78	-> 626
    //   #79	-> 655
    //   #85	-> 676
    //   #86	-> 693
    //   #87	-> 706
    //   #88	-> 727
    //   #92	-> 744
    //   #93	-> 779
    //   #94	-> 799
    //   #95	-> 805
    //   #96	-> 817
    //   #97	-> 832
    //   #98	-> 847
    //   #99	-> 862
    //   #100	-> 923
    //   #99	-> 949
    //   #96	-> 952
    //   #103	-> 958
    //   #104	-> 975
    //   #105	-> 1024
    //   #106	-> 1038
    //   #107	-> 1049
    //   #108	-> 1059
    //   #109	-> 1081
    //   #110	-> 1112
    //   #111	-> 1134
    //   #112	-> 1139
    //   #113	-> 1167
    //   #114	-> 1180
    //   #115	-> 1212
    //   #116	-> 1217
    //   #117	-> 1237
    //   #119	-> 1244
    //   #120	-> 1248
    //   #121	-> 1258
    //   #122	-> 1268
    //   #123	-> 1278
    //   #124	-> 1288
    //   #125	-> 1298
    //   #126	-> 1308
    //   #127	-> 1323
    //   #128	-> 1333
    //   #131	-> 1343
    //   #132	-> 1372
    //   #133	-> 1385
    //   #134	-> 1400
    //   #135	-> 1408
    //   #136	-> 1443
    //   #137	-> 1461
    //   #138	-> 1481
    //   #139	-> 1503
    //   #140	-> 1525
    //   #141	-> 1547
    //   #142	-> 1555
    //   #144	-> 1563
    //   #145	-> 1571
    //   #146	-> 1586
    //   #148	-> 1593
    //   #151	-> 1601
    //   #152	-> 1614
    //   #153	-> 1622
    //   #155	-> 1664
    //   #159	-> 1700
    //   #160	-> 1717
    //   #162	-> 1729
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   83	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   113	32	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   160	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   187	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   214	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   247	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   428	9	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   452	47	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   514	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   655	21	32	_setval	D
    //   719	25	32	_level	Lnet/minecraft/world/level/Level;
    //   759	40	32	_livingEntity38	Lnet/minecraft/world/entity/LivingEntity;
    //   820	138	32	index0	I
    //   992	25	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1154	8	32	animatable	Lnet/mcreator/jujutsucraft/entity/CursedSpiritGrade112Entity;
    //   1323	20	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1248	95	34	_ent	Lnet/minecraft/world/entity/Entity;
    //   1358	27	34	_livingEntity59	Lnet/minecraft/world/entity/LivingEntity;
    //   1400	8	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1423	38	34	_livingEntity63	Lnet/minecraft/world/entity/LivingEntity;
    //   1586	7	34	animatable	Lnet/mcreator/jujutsucraft/entity/EntityCrystalEntity;
    //   1212	389	33	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1180	421	32	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1614	86	32	_level	Lnet/minecraft/world/level/Level;
    //   0	1730	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1730	1	x	D
    //   0	1730	3	y	D
    //   0	1730	5	z	D
    //   0	1730	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1721	8	logic_a	Z
    //   12	1718	9	x_pos	D
    //   15	1715	11	y_pos	D
    //   18	1712	13	z_pos	D
    //   21	1709	15	HP	D
    //   24	1706	17	pitch	D
    //   27	1703	19	yaw	D
    //   30	1700	21	distance	D
    //   33	1697	23	speed	D
    //   36	1694	25	size	D
    //   39	1691	27	strength	D
    //   42	1688	29	range	D
    //   46	1684	31	stt1	Ljava/lang/String;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Crystal1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */