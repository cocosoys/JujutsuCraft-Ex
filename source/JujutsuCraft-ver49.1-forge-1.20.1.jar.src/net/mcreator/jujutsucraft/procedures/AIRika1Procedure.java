package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIRika1Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: aconst_null
    //   13: astore #10
    //   15: dconst_0
    //   16: dstore #11
    //   18: dconst_0
    //   19: dstore #13
    //   21: dconst_0
    //   22: dstore #15
    //   24: dconst_0
    //   25: dstore #17
    //   27: dconst_0
    //   28: dstore #19
    //   30: dconst_0
    //   31: dstore #21
    //   33: dconst_0
    //   34: dstore #23
    //   36: dconst_0
    //   37: dstore #25
    //   39: dconst_0
    //   40: dstore #27
    //   42: dconst_0
    //   43: dstore #29
    //   45: dconst_0
    //   46: dstore #31
    //   48: dconst_0
    //   49: dstore #33
    //   51: dconst_0
    //   52: dstore #35
    //   54: aload #7
    //   56: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   59: ldc 'cnt1'
    //   61: aload #7
    //   63: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   66: ldc 'cnt1'
    //   68: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   71: dconst_1
    //   72: dadd
    //   73: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   76: aload #7
    //   78: instanceof net/mcreator/jujutsucraft/entity/GarudaEntity
    //   81: istore #9
    //   83: aload #7
    //   85: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   88: ldc 'cnt1'
    //   90: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   93: dconst_1
    //   94: dcmpl
    //   95: ifne -> 300
    //   98: iload #9
    //   100: ifeq -> 203
    //   103: aload_0
    //   104: instanceof net/minecraft/world/level/Level
    //   107: ifeq -> 200
    //   110: aload_0
    //   111: checkcast net/minecraft/world/level/Level
    //   114: astore #37
    //   116: aload #37
    //   118: invokevirtual m_5776_ : ()Z
    //   121: ifne -> 165
    //   124: aload #37
    //   126: aconst_null
    //   127: dload_1
    //   128: dload_3
    //   129: dload #5
    //   131: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   134: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   137: new net/minecraft/resources/ResourceLocation
    //   140: dup
    //   141: ldc 'entity.wither.shoot'
    //   143: invokespecial <init> : (Ljava/lang/String;)V
    //   146: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   151: checkcast net/minecraft/sounds/SoundEvent
    //   154: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   157: fconst_2
    //   158: fconst_1
    //   159: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   162: goto -> 200
    //   165: aload #37
    //   167: dload_1
    //   168: dload_3
    //   169: dload #5
    //   171: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   174: new net/minecraft/resources/ResourceLocation
    //   177: dup
    //   178: ldc 'entity.wither.shoot'
    //   180: invokespecial <init> : (Ljava/lang/String;)V
    //   183: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   188: checkcast net/minecraft/sounds/SoundEvent
    //   191: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   194: fconst_2
    //   195: fconst_1
    //   196: iconst_0
    //   197: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   200: goto -> 300
    //   203: aload_0
    //   204: instanceof net/minecraft/world/level/Level
    //   207: ifeq -> 300
    //   210: aload_0
    //   211: checkcast net/minecraft/world/level/Level
    //   214: astore #37
    //   216: aload #37
    //   218: invokevirtual m_5776_ : ()Z
    //   221: ifne -> 265
    //   224: aload #37
    //   226: aconst_null
    //   227: dload_1
    //   228: dload_3
    //   229: dload #5
    //   231: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   234: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   237: new net/minecraft/resources/ResourceLocation
    //   240: dup
    //   241: ldc 'jujutsucraft:slow_motion_end'
    //   243: invokespecial <init> : (Ljava/lang/String;)V
    //   246: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   251: checkcast net/minecraft/sounds/SoundEvent
    //   254: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   257: fconst_2
    //   258: fconst_1
    //   259: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   262: goto -> 300
    //   265: aload #37
    //   267: dload_1
    //   268: dload_3
    //   269: dload #5
    //   271: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   274: new net/minecraft/resources/ResourceLocation
    //   277: dup
    //   278: ldc 'jujutsucraft:slow_motion_end'
    //   280: invokespecial <init> : (Ljava/lang/String;)V
    //   283: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   288: checkcast net/minecraft/sounds/SoundEvent
    //   291: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   294: fconst_2
    //   295: fconst_1
    //   296: iconst_0
    //   297: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   300: aload #7
    //   302: fconst_0
    //   303: putfield f_19789_ : F
    //   306: iconst_0
    //   307: istore #8
    //   309: aload #7
    //   311: invokevirtual m_146908_ : ()F
    //   314: ldc 90.0
    //   316: fadd
    //   317: f2d
    //   318: invokestatic toRadians : (D)D
    //   321: dstore #19
    //   323: aload #7
    //   325: invokevirtual m_146909_ : ()F
    //   328: f2d
    //   329: invokestatic toRadians : (D)D
    //   332: dstore #21
    //   334: ldc 64.0
    //   336: aload #7
    //   338: invokevirtual m_20205_ : ()F
    //   341: fadd
    //   342: f2d
    //   343: dstore #35
    //   345: aload #7
    //   347: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   350: ldc 'friend_num'
    //   352: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   355: dconst_0
    //   356: dcmpl
    //   357: ifeq -> 868
    //   360: aload_0
    //   361: aload #7
    //   363: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   366: ifeq -> 651
    //   369: aload_0
    //   370: aload #7
    //   372: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   375: ldc 'OWNER_UUID'
    //   377: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   380: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   383: astore #10
    //   385: aload #7
    //   387: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   390: ldc 'friend_num'
    //   392: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   395: aload #10
    //   397: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   400: ldc 'friend_num'
    //   402: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   405: dcmpl
    //   406: ifne -> 651
    //   409: aload #10
    //   411: invokevirtual m_20185_ : ()D
    //   414: dload #19
    //   416: invokestatic cos : (D)D
    //   419: dload #21
    //   421: invokestatic cos : (D)D
    //   424: dmul
    //   425: dload #35
    //   427: dmul
    //   428: dadd
    //   429: dstore #11
    //   431: aload #10
    //   433: invokevirtual m_20186_ : ()D
    //   436: aload #10
    //   438: invokevirtual m_20206_ : ()F
    //   441: f2d
    //   442: ldc2_w 0.9
    //   445: dmul
    //   446: dadd
    //   447: dload #21
    //   449: invokestatic sin : (D)D
    //   452: ldc2_w -1.0
    //   455: dmul
    //   456: dload #35
    //   458: dmul
    //   459: dadd
    //   460: dstore #13
    //   462: aload #10
    //   464: invokevirtual m_20189_ : ()D
    //   467: dload #19
    //   469: invokestatic sin : (D)D
    //   472: dload #21
    //   474: invokestatic cos : (D)D
    //   477: dmul
    //   478: dload #35
    //   480: dmul
    //   481: dadd
    //   482: dstore #15
    //   484: aload #10
    //   486: instanceof net/minecraft/world/entity/Mob
    //   489: ifeq -> 507
    //   492: aload #10
    //   494: checkcast net/minecraft/world/entity/Mob
    //   497: astore #37
    //   499: aload #37
    //   501: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   504: goto -> 508
    //   507: aconst_null
    //   508: instanceof net/minecraft/world/entity/LivingEntity
    //   511: ifeq -> 651
    //   514: aload #10
    //   516: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   519: ldc 'cnt_target'
    //   521: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   524: ldc2_w 6.0
    //   527: dcmpl
    //   528: ifle -> 651
    //   531: aload #10
    //   533: instanceof net/minecraft/world/entity/Mob
    //   536: ifeq -> 554
    //   539: aload #10
    //   541: checkcast net/minecraft/world/entity/Mob
    //   544: astore #38
    //   546: aload #38
    //   548: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   551: goto -> 555
    //   554: aconst_null
    //   555: invokevirtual m_20185_ : ()D
    //   558: dstore #11
    //   560: aload #10
    //   562: instanceof net/minecraft/world/entity/Mob
    //   565: ifeq -> 583
    //   568: aload #10
    //   570: checkcast net/minecraft/world/entity/Mob
    //   573: astore #39
    //   575: aload #39
    //   577: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   580: goto -> 584
    //   583: aconst_null
    //   584: invokevirtual m_20186_ : ()D
    //   587: aload #10
    //   589: instanceof net/minecraft/world/entity/Mob
    //   592: ifeq -> 610
    //   595: aload #10
    //   597: checkcast net/minecraft/world/entity/Mob
    //   600: astore #38
    //   602: aload #38
    //   604: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   607: goto -> 611
    //   610: aconst_null
    //   611: invokevirtual m_20206_ : ()F
    //   614: f2d
    //   615: ldc2_w 0.5
    //   618: dmul
    //   619: dadd
    //   620: dstore #13
    //   622: aload #10
    //   624: instanceof net/minecraft/world/entity/Mob
    //   627: ifeq -> 645
    //   630: aload #10
    //   632: checkcast net/minecraft/world/entity/Mob
    //   635: astore #38
    //   637: aload #38
    //   639: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   642: goto -> 646
    //   645: aconst_null
    //   646: invokevirtual m_20189_ : ()D
    //   649: dstore #15
    //   651: new net/minecraft/world/phys/Vec3
    //   654: dup
    //   655: dload_1
    //   656: dload_3
    //   657: dload #5
    //   659: invokespecial <init> : (DDD)V
    //   662: astore #37
    //   664: aload_0
    //   665: ldc net/minecraft/world/entity/Entity
    //   667: new net/minecraft/world/phys/AABB
    //   670: dup
    //   671: aload #37
    //   673: aload #37
    //   675: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   678: ldc2_w 16.0
    //   681: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   684: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   689: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   694: astore #38
    //   696: aload #38
    //   698: invokeinterface iterator : ()Ljava/util/Iterator;
    //   703: astore #39
    //   705: aload #39
    //   707: invokeinterface hasNext : ()Z
    //   712: ifeq -> 865
    //   715: aload #39
    //   717: invokeinterface next : ()Ljava/lang/Object;
    //   722: checkcast net/minecraft/world/entity/Entity
    //   725: astore #40
    //   727: aload #7
    //   729: aload #40
    //   731: if_acmpeq -> 862
    //   734: aload #40
    //   736: instanceof net/minecraft/world/entity/Mob
    //   739: ifeq -> 757
    //   742: aload #40
    //   744: checkcast net/minecraft/world/entity/Mob
    //   747: astore #41
    //   749: aload #41
    //   751: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   754: goto -> 758
    //   757: aconst_null
    //   758: instanceof net/minecraft/world/entity/LivingEntity
    //   761: ifeq -> 862
    //   764: aload #40
    //   766: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   769: ldc 'cnt_target'
    //   771: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   774: ldc2_w 6.0
    //   777: dcmpl
    //   778: ifle -> 862
    //   781: aload #40
    //   783: instanceof net/minecraft/world/entity/Mob
    //   786: ifeq -> 804
    //   789: aload #40
    //   791: checkcast net/minecraft/world/entity/Mob
    //   794: astore #42
    //   796: aload #42
    //   798: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   801: goto -> 805
    //   804: aconst_null
    //   805: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   808: ldc 'friend_num'
    //   810: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   813: aload #7
    //   815: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   818: ldc 'friend_num'
    //   820: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   823: dcmpl
    //   824: ifne -> 862
    //   827: aload #40
    //   829: invokevirtual m_20185_ : ()D
    //   832: dstore #11
    //   834: aload #40
    //   836: invokevirtual m_20186_ : ()D
    //   839: aload #40
    //   841: invokevirtual m_20206_ : ()F
    //   844: f2d
    //   845: ldc2_w 0.5
    //   848: dmul
    //   849: dadd
    //   850: dstore #13
    //   852: aload #40
    //   854: invokevirtual m_20189_ : ()D
    //   857: dstore #15
    //   859: goto -> 865
    //   862: goto -> 705
    //   865: goto -> 1122
    //   868: aload #7
    //   870: invokevirtual m_20185_ : ()D
    //   873: dload #19
    //   875: invokestatic cos : (D)D
    //   878: dload #21
    //   880: invokestatic cos : (D)D
    //   883: dmul
    //   884: dload #35
    //   886: dmul
    //   887: dadd
    //   888: dstore #11
    //   890: aload #7
    //   892: invokevirtual m_20186_ : ()D
    //   895: aload #7
    //   897: invokevirtual m_20206_ : ()F
    //   900: f2d
    //   901: ldc2_w 0.9
    //   904: dmul
    //   905: dadd
    //   906: dload #21
    //   908: invokestatic sin : (D)D
    //   911: ldc2_w -1.0
    //   914: dmul
    //   915: dload #35
    //   917: dmul
    //   918: dadd
    //   919: dstore #13
    //   921: aload #7
    //   923: invokevirtual m_20189_ : ()D
    //   926: dload #19
    //   928: invokestatic sin : (D)D
    //   931: dload #21
    //   933: invokestatic cos : (D)D
    //   936: dmul
    //   937: dload #35
    //   939: dmul
    //   940: dadd
    //   941: dstore #15
    //   943: aload #7
    //   945: instanceof net/minecraft/world/entity/Mob
    //   948: ifeq -> 966
    //   951: aload #7
    //   953: checkcast net/minecraft/world/entity/Mob
    //   956: astore #37
    //   958: aload #37
    //   960: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   963: goto -> 967
    //   966: aconst_null
    //   967: instanceof net/minecraft/world/entity/LivingEntity
    //   970: ifeq -> 1122
    //   973: aload #7
    //   975: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   978: ldc2_w 16.0
    //   981: dcmpl
    //   982: ifgt -> 1002
    //   985: aload #7
    //   987: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   990: ldc 'cnt1'
    //   992: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   995: ldc2_w 20.0
    //   998: dcmpl
    //   999: ifle -> 1122
    //   1002: aload #7
    //   1004: instanceof net/minecraft/world/entity/Mob
    //   1007: ifeq -> 1025
    //   1010: aload #7
    //   1012: checkcast net/minecraft/world/entity/Mob
    //   1015: astore #38
    //   1017: aload #38
    //   1019: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1022: goto -> 1026
    //   1025: aconst_null
    //   1026: invokevirtual m_20185_ : ()D
    //   1029: dstore #11
    //   1031: aload #7
    //   1033: instanceof net/minecraft/world/entity/Mob
    //   1036: ifeq -> 1054
    //   1039: aload #7
    //   1041: checkcast net/minecraft/world/entity/Mob
    //   1044: astore #39
    //   1046: aload #39
    //   1048: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1051: goto -> 1055
    //   1054: aconst_null
    //   1055: invokevirtual m_20186_ : ()D
    //   1058: aload #7
    //   1060: instanceof net/minecraft/world/entity/Mob
    //   1063: ifeq -> 1081
    //   1066: aload #7
    //   1068: checkcast net/minecraft/world/entity/Mob
    //   1071: astore #38
    //   1073: aload #38
    //   1075: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1078: goto -> 1082
    //   1081: aconst_null
    //   1082: invokevirtual m_20206_ : ()F
    //   1085: f2d
    //   1086: ldc2_w 0.5
    //   1089: dmul
    //   1090: dadd
    //   1091: dstore #13
    //   1093: aload #7
    //   1095: instanceof net/minecraft/world/entity/Mob
    //   1098: ifeq -> 1116
    //   1101: aload #7
    //   1103: checkcast net/minecraft/world/entity/Mob
    //   1106: astore #38
    //   1108: aload #38
    //   1110: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1113: goto -> 1117
    //   1116: aconst_null
    //   1117: invokevirtual m_20189_ : ()D
    //   1120: dstore #15
    //   1122: aload #7
    //   1124: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1127: ldc 'canFly'
    //   1129: iconst_1
    //   1130: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1133: dload #11
    //   1135: dload #13
    //   1137: dload #15
    //   1139: aload #7
    //   1141: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1144: aload #7
    //   1146: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1149: ldc 'cnt1'
    //   1151: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1154: dconst_1
    //   1155: dcmpl
    //   1156: ifne -> 1260
    //   1159: iload #9
    //   1161: ifeq -> 1209
    //   1164: aload #7
    //   1166: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1169: ldc 'x_power'
    //   1171: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1174: dconst_1
    //   1175: dmul
    //   1176: dstore #23
    //   1178: aload #7
    //   1180: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1183: ldc 'y_power'
    //   1185: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1188: dconst_1
    //   1189: dmul
    //   1190: dstore #25
    //   1192: aload #7
    //   1194: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1197: ldc 'z_power'
    //   1199: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1202: dconst_1
    //   1203: dmul
    //   1204: dstore #27
    //   1206: goto -> 1431
    //   1209: aload #7
    //   1211: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1214: ldc 'x_power'
    //   1216: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1219: ldc2_w 0.5
    //   1222: dmul
    //   1223: dstore #23
    //   1225: aload #7
    //   1227: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1230: ldc 'y_power'
    //   1232: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1235: ldc2_w 0.5
    //   1238: dmul
    //   1239: dstore #25
    //   1241: aload #7
    //   1243: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1246: ldc 'z_power'
    //   1248: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1251: ldc2_w 0.5
    //   1254: dmul
    //   1255: dstore #27
    //   1257: goto -> 1431
    //   1260: aload #7
    //   1262: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1265: invokevirtual m_7096_ : ()D
    //   1268: aload #7
    //   1270: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1273: ldc 'x_power'
    //   1275: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1278: ldc2_w 0.5
    //   1281: dmul
    //   1282: dcmpl
    //   1283: ifle -> 1303
    //   1286: aload #7
    //   1288: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1291: invokevirtual m_7096_ : ()D
    //   1294: ldc2_w 0.125
    //   1297: dsub
    //   1298: dstore #23
    //   1300: goto -> 1317
    //   1303: aload #7
    //   1305: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1308: invokevirtual m_7096_ : ()D
    //   1311: ldc2_w 0.125
    //   1314: dadd
    //   1315: dstore #23
    //   1317: aload #7
    //   1319: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1322: invokevirtual m_7098_ : ()D
    //   1325: aload #7
    //   1327: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1330: ldc 'y_power'
    //   1332: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1335: ldc2_w 0.5
    //   1338: dmul
    //   1339: dcmpl
    //   1340: ifle -> 1360
    //   1343: aload #7
    //   1345: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1348: invokevirtual m_7098_ : ()D
    //   1351: ldc2_w 0.125
    //   1354: dsub
    //   1355: dstore #25
    //   1357: goto -> 1374
    //   1360: aload #7
    //   1362: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1365: invokevirtual m_7098_ : ()D
    //   1368: ldc2_w 0.125
    //   1371: dadd
    //   1372: dstore #25
    //   1374: aload #7
    //   1376: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1379: invokevirtual m_7094_ : ()D
    //   1382: aload #7
    //   1384: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1387: ldc 'z_power'
    //   1389: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1392: ldc2_w 0.5
    //   1395: dmul
    //   1396: dcmpl
    //   1397: ifle -> 1417
    //   1400: aload #7
    //   1402: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1405: invokevirtual m_7094_ : ()D
    //   1408: ldc2_w 0.125
    //   1411: dsub
    //   1412: dstore #27
    //   1414: goto -> 1431
    //   1417: aload #7
    //   1419: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1422: invokevirtual m_7094_ : ()D
    //   1425: ldc2_w 0.125
    //   1428: dadd
    //   1429: dstore #27
    //   1431: aload #7
    //   1433: new net/minecraft/world/phys/Vec3
    //   1436: dup
    //   1437: dload #23
    //   1439: dload #25
    //   1441: dload #27
    //   1443: invokespecial <init> : (DDD)V
    //   1446: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1449: aload #7
    //   1451: invokevirtual m_146908_ : ()F
    //   1454: ldc_w 360.0
    //   1457: frem
    //   1458: f2d
    //   1459: dstore #19
    //   1461: aload #7
    //   1463: invokevirtual m_146909_ : ()F
    //   1466: f2d
    //   1467: dstore #21
    //   1469: aload #7
    //   1471: invokevirtual m_20185_ : ()D
    //   1474: aload #7
    //   1476: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1479: invokevirtual m_7096_ : ()D
    //   1482: ldc2_w 32.0
    //   1485: dmul
    //   1486: dadd
    //   1487: aload #7
    //   1489: invokevirtual m_20186_ : ()D
    //   1492: aload #7
    //   1494: invokevirtual m_20206_ : ()F
    //   1497: f2d
    //   1498: ldc2_w 0.9
    //   1501: dmul
    //   1502: dadd
    //   1503: aload #7
    //   1505: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1508: invokevirtual m_7098_ : ()D
    //   1511: ldc2_w 32.0
    //   1514: dmul
    //   1515: dadd
    //   1516: aload #7
    //   1518: invokevirtual m_20189_ : ()D
    //   1521: aload #7
    //   1523: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1526: invokevirtual m_7094_ : ()D
    //   1529: ldc2_w 32.0
    //   1532: dmul
    //   1533: dadd
    //   1534: aload #7
    //   1536: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1539: aload #7
    //   1541: astore #37
    //   1543: aload #37
    //   1545: aload #7
    //   1547: invokevirtual m_146908_ : ()F
    //   1550: ldc_w 360.0
    //   1553: frem
    //   1554: invokevirtual m_146922_ : (F)V
    //   1557: aload #37
    //   1559: aload #7
    //   1561: invokevirtual m_146909_ : ()F
    //   1564: invokevirtual m_146926_ : (F)V
    //   1567: aload #37
    //   1569: aload #37
    //   1571: invokevirtual m_146908_ : ()F
    //   1574: invokevirtual m_5618_ : (F)V
    //   1577: aload #37
    //   1579: aload #37
    //   1581: invokevirtual m_146908_ : ()F
    //   1584: invokevirtual m_5616_ : (F)V
    //   1587: aload #37
    //   1589: aload #37
    //   1591: invokevirtual m_146908_ : ()F
    //   1594: putfield f_19859_ : F
    //   1597: aload #37
    //   1599: aload #37
    //   1601: invokevirtual m_146909_ : ()F
    //   1604: putfield f_19860_ : F
    //   1607: aload #37
    //   1609: instanceof net/minecraft/world/entity/LivingEntity
    //   1612: ifeq -> 1642
    //   1615: aload #37
    //   1617: checkcast net/minecraft/world/entity/LivingEntity
    //   1620: astore #38
    //   1622: aload #38
    //   1624: aload #38
    //   1626: invokevirtual m_146908_ : ()F
    //   1629: putfield f_20884_ : F
    //   1632: aload #38
    //   1634: aload #38
    //   1636: invokevirtual m_146908_ : ()F
    //   1639: putfield f_20886_ : F
    //   1642: aload #7
    //   1644: invokevirtual m_146908_ : ()F
    //   1647: f2d
    //   1648: dload #19
    //   1650: dsub
    //   1651: dstore #31
    //   1653: dload #31
    //   1655: ldc2_w 180.0
    //   1658: dcmpl
    //   1659: iflt -> 1671
    //   1662: dload #31
    //   1664: ldc2_w 360.0
    //   1667: dcmpg
    //   1668: iflt -> 1687
    //   1671: dload #31
    //   1673: ldc2_w -180.0
    //   1676: dcmpl
    //   1677: iflt -> 1716
    //   1680: dload #31
    //   1682: dconst_0
    //   1683: dcmpg
    //   1684: ifge -> 1716
    //   1687: dload #19
    //   1689: ldc2_w 360.0
    //   1692: dload #31
    //   1694: invokestatic abs : (D)D
    //   1697: dsub
    //   1698: dload #31
    //   1700: invokestatic abs : (D)D
    //   1703: invokestatic min : (DD)D
    //   1706: ldc2_w 5.0
    //   1709: ddiv
    //   1710: dsub
    //   1711: dstore #19
    //   1713: goto -> 1742
    //   1716: dload #19
    //   1718: ldc2_w 360.0
    //   1721: dload #31
    //   1723: invokestatic abs : (D)D
    //   1726: dsub
    //   1727: dload #31
    //   1729: invokestatic abs : (D)D
    //   1732: invokestatic min : (DD)D
    //   1735: ldc2_w 5.0
    //   1738: ddiv
    //   1739: dadd
    //   1740: dstore #19
    //   1742: aload #7
    //   1744: invokevirtual m_146909_ : ()F
    //   1747: f2d
    //   1748: dload #21
    //   1750: dsub
    //   1751: invokestatic abs : (D)D
    //   1754: dstore #33
    //   1756: dload #21
    //   1758: aload #7
    //   1760: invokevirtual m_146909_ : ()F
    //   1763: f2d
    //   1764: dcmpl
    //   1765: ifle -> 1782
    //   1768: dload #21
    //   1770: dload #33
    //   1772: ldc2_w 5.0
    //   1775: ddiv
    //   1776: dsub
    //   1777: dstore #21
    //   1779: goto -> 1793
    //   1782: dload #21
    //   1784: dload #33
    //   1786: ldc2_w 5.0
    //   1789: ddiv
    //   1790: dadd
    //   1791: dstore #21
    //   1793: aload #7
    //   1795: astore #37
    //   1797: aload #37
    //   1799: dload #19
    //   1801: d2f
    //   1802: invokevirtual m_146922_ : (F)V
    //   1805: aload #37
    //   1807: dload #21
    //   1809: d2f
    //   1810: invokevirtual m_146926_ : (F)V
    //   1813: aload #37
    //   1815: aload #37
    //   1817: invokevirtual m_146908_ : ()F
    //   1820: invokevirtual m_5618_ : (F)V
    //   1823: aload #37
    //   1825: aload #37
    //   1827: invokevirtual m_146908_ : ()F
    //   1830: invokevirtual m_5616_ : (F)V
    //   1833: aload #37
    //   1835: aload #37
    //   1837: invokevirtual m_146908_ : ()F
    //   1840: putfield f_19859_ : F
    //   1843: aload #37
    //   1845: aload #37
    //   1847: invokevirtual m_146909_ : ()F
    //   1850: putfield f_19860_ : F
    //   1853: aload #37
    //   1855: instanceof net/minecraft/world/entity/LivingEntity
    //   1858: ifeq -> 1888
    //   1861: aload #37
    //   1863: checkcast net/minecraft/world/entity/LivingEntity
    //   1866: astore #38
    //   1868: aload #38
    //   1870: aload #38
    //   1872: invokevirtual m_146908_ : ()F
    //   1875: putfield f_20884_ : F
    //   1878: aload #38
    //   1880: aload #38
    //   1882: invokevirtual m_146908_ : ()F
    //   1885: putfield f_20886_ : F
    //   1888: aload #7
    //   1890: invokevirtual m_20185_ : ()D
    //   1893: dstore #11
    //   1895: aload #7
    //   1897: invokevirtual m_20186_ : ()D
    //   1900: aload #7
    //   1902: invokevirtual m_20206_ : ()F
    //   1905: f2d
    //   1906: ldc2_w 0.5
    //   1909: dmul
    //   1910: dadd
    //   1911: dstore #13
    //   1913: aload #7
    //   1915: invokevirtual m_20189_ : ()D
    //   1918: dstore #15
    //   1920: iload #9
    //   1922: ifne -> 2004
    //   1925: aload #7
    //   1927: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1930: ldc 'cnt1'
    //   1932: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1935: ldc2_w 25.0
    //   1938: dcmpg
    //   1939: ifge -> 1973
    //   1942: aload #7
    //   1944: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1947: ldc_w 'Damage'
    //   1950: ldc2_w 12.0
    //   1953: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1956: aload #7
    //   1958: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1961: ldc_w 'knockback'
    //   1964: ldc2_w 0.75
    //   1967: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1970: goto -> 2080
    //   1973: aload #7
    //   1975: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1978: ldc_w 'Damage'
    //   1981: ldc2_w 13.0
    //   1984: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1987: aload #7
    //   1989: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1992: ldc_w 'knockback'
    //   1995: ldc2_w 1.5
    //   1998: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2001: goto -> 2080
    //   2004: aload #7
    //   2006: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2009: ldc 'cnt1'
    //   2011: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2014: ldc2_w 10.0
    //   2017: dcmpg
    //   2018: ifge -> 2052
    //   2021: aload #7
    //   2023: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2026: ldc_w 'Damage'
    //   2029: ldc2_w 6.5
    //   2032: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2035: aload #7
    //   2037: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2040: ldc_w 'knockback'
    //   2043: ldc2_w 0.75
    //   2046: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2049: goto -> 2080
    //   2052: aload #7
    //   2054: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2057: ldc_w 'Damage'
    //   2060: ldc2_w 9.0
    //   2063: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2066: aload #7
    //   2068: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2071: ldc_w 'knockback'
    //   2074: ldc2_w 1.5
    //   2077: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2080: aload #7
    //   2082: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2085: ldc_w 'Range'
    //   2088: aload #7
    //   2090: invokevirtual m_20206_ : ()F
    //   2093: aload #7
    //   2095: invokevirtual m_20205_ : ()F
    //   2098: fadd
    //   2099: f2d
    //   2100: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2103: aload #7
    //   2105: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2108: ldc_w 'effect'
    //   2111: ldc2_w 5.0
    //   2114: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2117: aload #7
    //   2119: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2122: ldc_w 'swing'
    //   2125: iconst_1
    //   2126: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2129: aload #7
    //   2131: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2134: ldc_w 'attack'
    //   2137: iconst_1
    //   2138: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2141: aload_0
    //   2142: dload #11
    //   2144: dload #13
    //   2146: dload #15
    //   2148: aload #7
    //   2150: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2153: aload #7
    //   2155: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2158: ldc_w 'BlockDamage'
    //   2161: ldc2_w 2.5
    //   2164: ldc2_w 0.25
    //   2167: aload #7
    //   2169: instanceof net/minecraft/world/entity/LivingEntity
    //   2172: ifeq -> 2207
    //   2175: aload #7
    //   2177: checkcast net/minecraft/world/entity/LivingEntity
    //   2180: astore #37
    //   2182: aload #37
    //   2184: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2187: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2190: ifeq -> 2207
    //   2193: aload #37
    //   2195: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2198: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2201: invokevirtual m_19564_ : ()I
    //   2204: goto -> 2208
    //   2207: iconst_0
    //   2208: i2d
    //   2209: dmul
    //   2210: dadd
    //   2211: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2214: aload #7
    //   2216: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2219: ldc_w 'BlockRange'
    //   2222: aload #7
    //   2224: invokevirtual m_20206_ : ()F
    //   2227: aload #7
    //   2229: invokevirtual m_20205_ : ()F
    //   2232: fadd
    //   2233: fconst_2
    //   2234: fdiv
    //   2235: f2d
    //   2236: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2239: aload_0
    //   2240: dload #11
    //   2242: dload #13
    //   2244: dload #15
    //   2246: aload #7
    //   2248: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2251: aload #7
    //   2253: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2256: ldc 'cnt1'
    //   2258: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2261: iload #9
    //   2263: ifeq -> 2270
    //   2266: iconst_5
    //   2267: goto -> 2272
    //   2270: bipush #20
    //   2272: i2d
    //   2273: dcmpg
    //   2274: ifgt -> 2371
    //   2277: aload #7
    //   2279: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2282: ldc 'cnt1'
    //   2284: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2287: ldc2_w 5.0
    //   2290: drem
    //   2291: dconst_1
    //   2292: dcmpl
    //   2293: ifne -> 2371
    //   2296: aload #7
    //   2298: instanceof software/bernie/geckolib/animatable/GeoEntity
    //   2301: ifne -> 2312
    //   2304: aload #7
    //   2306: instanceof net/minecraft/world/entity/player/Player
    //   2309: ifeq -> 2371
    //   2312: aload #7
    //   2314: instanceof net/minecraft/world/entity/LivingEntity
    //   2317: ifeq -> 2365
    //   2320: aload #7
    //   2322: checkcast net/minecraft/world/entity/LivingEntity
    //   2325: astore #37
    //   2327: aload #37
    //   2329: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2332: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2335: invokevirtual get : ()Ljava/lang/Object;
    //   2338: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2341: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2344: ifeq -> 2365
    //   2347: aload #37
    //   2349: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2352: invokevirtual get : ()Ljava/lang/Object;
    //   2355: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2358: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2361: dconst_1
    //   2362: invokevirtual m_22100_ : (D)V
    //   2365: aload_0
    //   2366: aload #7
    //   2368: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2371: aload #7
    //   2373: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2376: ldc 'cnt1'
    //   2378: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2381: iload #9
    //   2383: ifeq -> 2391
    //   2386: bipush #15
    //   2388: goto -> 2393
    //   2391: bipush #30
    //   2393: i2d
    //   2394: dcmpl
    //   2395: ifle -> 3612
    //   2398: aload_0
    //   2399: aload #7
    //   2401: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   2404: ifeq -> 3600
    //   2407: aload_0
    //   2408: aload #7
    //   2410: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2413: ldc 'OWNER_UUID'
    //   2415: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   2418: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   2421: astore #10
    //   2423: aload #7
    //   2425: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2428: ldc 'friend_num'
    //   2430: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2433: dconst_0
    //   2434: dcmpl
    //   2435: ifeq -> 3600
    //   2438: aload #7
    //   2440: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2443: ldc 'friend_num'
    //   2445: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2448: aload #10
    //   2450: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2453: ldc 'friend_num'
    //   2455: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2458: dcmpl
    //   2459: ifne -> 3600
    //   2462: iload #9
    //   2464: ifne -> 3081
    //   2467: aload_0
    //   2468: instanceof net/minecraft/server/level/ServerLevel
    //   2471: ifeq -> 2503
    //   2474: aload_0
    //   2475: checkcast net/minecraft/server/level/ServerLevel
    //   2478: astore #37
    //   2480: aload #37
    //   2482: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2485: dload #11
    //   2487: dload #13
    //   2489: dload #15
    //   2491: bipush #50
    //   2493: dconst_1
    //   2494: dconst_1
    //   2495: dconst_1
    //   2496: ldc2_w 0.5
    //   2499: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2502: pop
    //   2503: aload #7
    //   2505: astore #37
    //   2507: aload #37
    //   2509: aload #10
    //   2511: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2514: new net/minecraft/world/level/ClipContext
    //   2517: dup
    //   2518: aload #10
    //   2520: fconst_1
    //   2521: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2524: aload #10
    //   2526: fconst_1
    //   2527: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2530: aload #10
    //   2532: fconst_1
    //   2533: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2536: ldc2_w -6.0
    //   2539: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2542: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2545: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   2548: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2551: aload #10
    //   2553: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2556: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2559: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2562: invokevirtual m_123341_ : ()I
    //   2565: i2d
    //   2566: aload #10
    //   2568: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2571: new net/minecraft/world/level/ClipContext
    //   2574: dup
    //   2575: aload #10
    //   2577: fconst_1
    //   2578: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2581: aload #10
    //   2583: fconst_1
    //   2584: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2587: aload #10
    //   2589: fconst_1
    //   2590: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2593: ldc2_w -6.0
    //   2596: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2599: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2602: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   2605: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2608: aload #10
    //   2610: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2613: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2616: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2619: invokevirtual m_123342_ : ()I
    //   2622: i2d
    //   2623: aload #10
    //   2625: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2628: new net/minecraft/world/level/ClipContext
    //   2631: dup
    //   2632: aload #10
    //   2634: fconst_1
    //   2635: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2638: aload #10
    //   2640: fconst_1
    //   2641: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2644: aload #10
    //   2646: fconst_1
    //   2647: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2650: ldc2_w -6.0
    //   2653: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2656: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2659: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   2662: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2665: aload #10
    //   2667: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2670: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2673: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2676: invokevirtual m_123343_ : ()I
    //   2679: i2d
    //   2680: invokevirtual m_6021_ : (DDD)V
    //   2683: aload #37
    //   2685: instanceof net/minecraft/server/level/ServerPlayer
    //   2688: ifeq -> 2887
    //   2691: aload #37
    //   2693: checkcast net/minecraft/server/level/ServerPlayer
    //   2696: astore #38
    //   2698: aload #38
    //   2700: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2703: aload #10
    //   2705: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2708: new net/minecraft/world/level/ClipContext
    //   2711: dup
    //   2712: aload #10
    //   2714: fconst_1
    //   2715: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2718: aload #10
    //   2720: fconst_1
    //   2721: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2724: aload #10
    //   2726: fconst_1
    //   2727: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2730: ldc2_w -6.0
    //   2733: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2736: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2739: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   2742: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2745: aload #10
    //   2747: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2750: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2753: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2756: invokevirtual m_123341_ : ()I
    //   2759: i2d
    //   2760: aload #10
    //   2762: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2765: new net/minecraft/world/level/ClipContext
    //   2768: dup
    //   2769: aload #10
    //   2771: fconst_1
    //   2772: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2775: aload #10
    //   2777: fconst_1
    //   2778: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2781: aload #10
    //   2783: fconst_1
    //   2784: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2787: ldc2_w -6.0
    //   2790: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2793: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2796: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   2799: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2802: aload #10
    //   2804: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2807: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2810: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2813: invokevirtual m_123342_ : ()I
    //   2816: i2d
    //   2817: aload #10
    //   2819: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2822: new net/minecraft/world/level/ClipContext
    //   2825: dup
    //   2826: aload #10
    //   2828: fconst_1
    //   2829: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2832: aload #10
    //   2834: fconst_1
    //   2835: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2838: aload #10
    //   2840: fconst_1
    //   2841: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2844: ldc2_w -6.0
    //   2847: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2850: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2853: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   2856: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2859: aload #10
    //   2861: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2864: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2867: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2870: invokevirtual m_123343_ : ()I
    //   2873: i2d
    //   2874: aload #37
    //   2876: invokevirtual m_146908_ : ()F
    //   2879: aload #37
    //   2881: invokevirtual m_146909_ : ()F
    //   2884: invokevirtual m_9774_ : (DDDFF)V
    //   2887: aload #7
    //   2889: new net/minecraft/world/phys/Vec3
    //   2892: dup
    //   2893: aload #10
    //   2895: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2898: invokevirtual m_7096_ : ()D
    //   2901: aload #10
    //   2903: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2906: invokevirtual m_7098_ : ()D
    //   2909: aload #10
    //   2911: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2914: invokevirtual m_7094_ : ()D
    //   2917: invokespecial <init> : (DDD)V
    //   2920: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2923: aload #7
    //   2925: astore #37
    //   2927: aload #37
    //   2929: aload #10
    //   2931: invokevirtual m_146908_ : ()F
    //   2934: invokevirtual m_146922_ : (F)V
    //   2937: aload #37
    //   2939: aload #10
    //   2941: invokevirtual m_146909_ : ()F
    //   2944: invokevirtual m_146926_ : (F)V
    //   2947: aload #37
    //   2949: aload #37
    //   2951: invokevirtual m_146908_ : ()F
    //   2954: invokevirtual m_5618_ : (F)V
    //   2957: aload #37
    //   2959: aload #37
    //   2961: invokevirtual m_146908_ : ()F
    //   2964: invokevirtual m_5616_ : (F)V
    //   2967: aload #37
    //   2969: aload #37
    //   2971: invokevirtual m_146908_ : ()F
    //   2974: putfield f_19859_ : F
    //   2977: aload #37
    //   2979: aload #37
    //   2981: invokevirtual m_146909_ : ()F
    //   2984: putfield f_19860_ : F
    //   2987: aload #37
    //   2989: instanceof net/minecraft/world/entity/LivingEntity
    //   2992: ifeq -> 3022
    //   2995: aload #37
    //   2997: checkcast net/minecraft/world/entity/LivingEntity
    //   3000: astore #38
    //   3002: aload #38
    //   3004: aload #38
    //   3006: invokevirtual m_146908_ : ()F
    //   3009: putfield f_20884_ : F
    //   3012: aload #38
    //   3014: aload #38
    //   3016: invokevirtual m_146908_ : ()F
    //   3019: putfield f_20886_ : F
    //   3022: aload_0
    //   3023: instanceof net/minecraft/server/level/ServerLevel
    //   3026: ifeq -> 3078
    //   3029: aload_0
    //   3030: checkcast net/minecraft/server/level/ServerLevel
    //   3033: astore #37
    //   3035: aload #37
    //   3037: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   3040: aload #7
    //   3042: invokevirtual m_20185_ : ()D
    //   3045: aload #7
    //   3047: invokevirtual m_20186_ : ()D
    //   3050: aload #7
    //   3052: invokevirtual m_20206_ : ()F
    //   3055: f2d
    //   3056: ldc2_w 0.5
    //   3059: dmul
    //   3060: dadd
    //   3061: aload #7
    //   3063: invokevirtual m_20189_ : ()D
    //   3066: bipush #50
    //   3068: dconst_1
    //   3069: dconst_1
    //   3070: dconst_1
    //   3071: ldc2_w 0.5
    //   3074: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3077: pop
    //   3078: goto -> 3600
    //   3081: aload #7
    //   3083: astore #37
    //   3085: aload #37
    //   3087: aload #10
    //   3089: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3092: new net/minecraft/world/level/ClipContext
    //   3095: dup
    //   3096: aload #10
    //   3098: fconst_1
    //   3099: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3102: aload #10
    //   3104: fconst_1
    //   3105: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3108: aload #10
    //   3110: fconst_1
    //   3111: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3114: ldc2_w -1.0
    //   3117: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   3120: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   3123: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   3126: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   3129: aload #10
    //   3131: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   3134: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   3137: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   3140: invokevirtual m_123341_ : ()I
    //   3143: i2d
    //   3144: aload #10
    //   3146: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3149: new net/minecraft/world/level/ClipContext
    //   3152: dup
    //   3153: aload #10
    //   3155: fconst_1
    //   3156: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3159: aload #10
    //   3161: fconst_1
    //   3162: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3165: aload #10
    //   3167: fconst_1
    //   3168: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3171: ldc2_w -1.0
    //   3174: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   3177: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   3180: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   3183: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   3186: aload #10
    //   3188: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   3191: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   3194: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   3197: invokevirtual m_123342_ : ()I
    //   3200: i2d
    //   3201: aload #10
    //   3203: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3206: new net/minecraft/world/level/ClipContext
    //   3209: dup
    //   3210: aload #10
    //   3212: fconst_1
    //   3213: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3216: aload #10
    //   3218: fconst_1
    //   3219: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3222: aload #10
    //   3224: fconst_1
    //   3225: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3228: ldc2_w -1.0
    //   3231: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   3234: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   3237: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   3240: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   3243: aload #10
    //   3245: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   3248: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   3251: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   3254: invokevirtual m_123343_ : ()I
    //   3257: i2d
    //   3258: invokevirtual m_6021_ : (DDD)V
    //   3261: aload #37
    //   3263: instanceof net/minecraft/server/level/ServerPlayer
    //   3266: ifeq -> 3465
    //   3269: aload #37
    //   3271: checkcast net/minecraft/server/level/ServerPlayer
    //   3274: astore #38
    //   3276: aload #38
    //   3278: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   3281: aload #10
    //   3283: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3286: new net/minecraft/world/level/ClipContext
    //   3289: dup
    //   3290: aload #10
    //   3292: fconst_1
    //   3293: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3296: aload #10
    //   3298: fconst_1
    //   3299: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3302: aload #10
    //   3304: fconst_1
    //   3305: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3308: ldc2_w -1.0
    //   3311: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   3314: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   3317: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   3320: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   3323: aload #10
    //   3325: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   3328: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   3331: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   3334: invokevirtual m_123341_ : ()I
    //   3337: i2d
    //   3338: aload #10
    //   3340: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3343: new net/minecraft/world/level/ClipContext
    //   3346: dup
    //   3347: aload #10
    //   3349: fconst_1
    //   3350: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3353: aload #10
    //   3355: fconst_1
    //   3356: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3359: aload #10
    //   3361: fconst_1
    //   3362: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3365: ldc2_w -1.0
    //   3368: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   3371: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   3374: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   3377: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   3380: aload #10
    //   3382: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   3385: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   3388: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   3391: invokevirtual m_123342_ : ()I
    //   3394: i2d
    //   3395: aload #10
    //   3397: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3400: new net/minecraft/world/level/ClipContext
    //   3403: dup
    //   3404: aload #10
    //   3406: fconst_1
    //   3407: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3410: aload #10
    //   3412: fconst_1
    //   3413: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3416: aload #10
    //   3418: fconst_1
    //   3419: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3422: ldc2_w -1.0
    //   3425: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   3428: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   3431: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   3434: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   3437: aload #10
    //   3439: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   3442: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   3445: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   3448: invokevirtual m_123343_ : ()I
    //   3451: i2d
    //   3452: aload #37
    //   3454: invokevirtual m_146908_ : ()F
    //   3457: aload #37
    //   3459: invokevirtual m_146909_ : ()F
    //   3462: invokevirtual m_9774_ : (DDDFF)V
    //   3465: aload #7
    //   3467: new net/minecraft/world/phys/Vec3
    //   3470: dup
    //   3471: aload #10
    //   3473: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3476: invokevirtual m_7096_ : ()D
    //   3479: aload #10
    //   3481: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3484: invokevirtual m_7098_ : ()D
    //   3487: aload #10
    //   3489: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3492: invokevirtual m_7094_ : ()D
    //   3495: invokespecial <init> : (DDD)V
    //   3498: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   3501: aload #7
    //   3503: astore #37
    //   3505: aload #37
    //   3507: aload #10
    //   3509: invokevirtual m_146908_ : ()F
    //   3512: invokevirtual m_146922_ : (F)V
    //   3515: aload #37
    //   3517: aload #10
    //   3519: invokevirtual m_146909_ : ()F
    //   3522: invokevirtual m_146926_ : (F)V
    //   3525: aload #37
    //   3527: aload #37
    //   3529: invokevirtual m_146908_ : ()F
    //   3532: invokevirtual m_5618_ : (F)V
    //   3535: aload #37
    //   3537: aload #37
    //   3539: invokevirtual m_146908_ : ()F
    //   3542: invokevirtual m_5616_ : (F)V
    //   3545: aload #37
    //   3547: aload #37
    //   3549: invokevirtual m_146908_ : ()F
    //   3552: putfield f_19859_ : F
    //   3555: aload #37
    //   3557: aload #37
    //   3559: invokevirtual m_146909_ : ()F
    //   3562: putfield f_19860_ : F
    //   3565: aload #37
    //   3567: instanceof net/minecraft/world/entity/LivingEntity
    //   3570: ifeq -> 3600
    //   3573: aload #37
    //   3575: checkcast net/minecraft/world/entity/LivingEntity
    //   3578: astore #38
    //   3580: aload #38
    //   3582: aload #38
    //   3584: invokevirtual m_146908_ : ()F
    //   3587: putfield f_20884_ : F
    //   3590: aload #38
    //   3592: aload #38
    //   3594: invokevirtual m_146908_ : ()F
    //   3597: putfield f_20886_ : F
    //   3600: aload #7
    //   3602: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3605: ldc_w 'skill'
    //   3608: dconst_0
    //   3609: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3612: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #31	-> 0
    //   #32	-> 5
    //   #33	-> 6
    //   #34	-> 9
    //   #35	-> 12
    //   #36	-> 15
    //   #37	-> 18
    //   #38	-> 21
    //   #39	-> 24
    //   #40	-> 27
    //   #41	-> 30
    //   #42	-> 33
    //   #43	-> 36
    //   #44	-> 39
    //   #45	-> 42
    //   #46	-> 45
    //   #47	-> 48
    //   #48	-> 51
    //   #49	-> 54
    //   #50	-> 76
    //   #51	-> 83
    //   #52	-> 98
    //   #53	-> 103
    //   #54	-> 116
    //   #55	-> 124
    //   #57	-> 165
    //   #61	-> 203
    //   #62	-> 216
    //   #63	-> 224
    //   #65	-> 265
    //   #70	-> 300
    //   #71	-> 306
    //   #72	-> 309
    //   #73	-> 323
    //   #74	-> 334
    //   #75	-> 345
    //   #76	-> 360
    //   #77	-> 369
    //   #78	-> 385
    //   #79	-> 409
    //   #80	-> 431
    //   #81	-> 462
    //   #82	-> 484
    //   #83	-> 531
    //   #84	-> 560
    //   #85	-> 622
    //   #90	-> 651
    //   #91	-> 664
    //   #92	-> 696
    //   #93	-> 727
    //   #94	-> 734
    //   #95	-> 781
    //   #96	-> 827
    //   #97	-> 834
    //   #98	-> 852
    //   #99	-> 859
    //   #103	-> 862
    //   #104	-> 865
    //   #106	-> 868
    //   #107	-> 890
    //   #108	-> 921
    //   #109	-> 943
    //   #110	-> 973
    //   #111	-> 1002
    //   #112	-> 1031
    //   #113	-> 1093
    //   #117	-> 1122
    //   #118	-> 1133
    //   #119	-> 1144
    //   #120	-> 1159
    //   #121	-> 1164
    //   #122	-> 1178
    //   #123	-> 1192
    //   #125	-> 1209
    //   #126	-> 1225
    //   #127	-> 1241
    //   #130	-> 1260
    //   #131	-> 1286
    //   #133	-> 1303
    //   #135	-> 1317
    //   #136	-> 1343
    //   #138	-> 1360
    //   #140	-> 1374
    //   #141	-> 1400
    //   #143	-> 1417
    //   #146	-> 1431
    //   #147	-> 1449
    //   #148	-> 1461
    //   #149	-> 1469
    //   #151	-> 1539
    //   #152	-> 1543
    //   #153	-> 1557
    //   #154	-> 1567
    //   #155	-> 1577
    //   #156	-> 1587
    //   #157	-> 1597
    //   #158	-> 1607
    //   #159	-> 1622
    //   #160	-> 1632
    //   #163	-> 1642
    //   #164	-> 1653
    //   #165	-> 1687
    //   #167	-> 1716
    //   #169	-> 1742
    //   #170	-> 1756
    //   #171	-> 1768
    //   #173	-> 1782
    //   #176	-> 1793
    //   #177	-> 1797
    //   #178	-> 1805
    //   #179	-> 1813
    //   #180	-> 1823
    //   #181	-> 1833
    //   #182	-> 1843
    //   #183	-> 1853
    //   #184	-> 1868
    //   #185	-> 1878
    //   #188	-> 1888
    //   #189	-> 1895
    //   #190	-> 1913
    //   #191	-> 1920
    //   #192	-> 1925
    //   #193	-> 1942
    //   #194	-> 1956
    //   #196	-> 1973
    //   #197	-> 1987
    //   #200	-> 2004
    //   #201	-> 2021
    //   #202	-> 2035
    //   #204	-> 2052
    //   #205	-> 2066
    //   #208	-> 2080
    //   #209	-> 2103
    //   #210	-> 2117
    //   #211	-> 2129
    //   #212	-> 2141
    //   #213	-> 2153
    //   #214	-> 2214
    //   #215	-> 2239
    //   #216	-> 2251
    //   #217	-> 2277
    //   #218	-> 2296
    //   #219	-> 2312
    //   #220	-> 2347
    //   #221	-> 2365
    //   #225	-> 2371
    //   #226	-> 2398
    //   #227	-> 2407
    //   #228	-> 2423
    //   #229	-> 2462
    //   #230	-> 2467
    //   #231	-> 2480
    //   #233	-> 2503
    //   #234	-> 2507
    //   #235	-> 2511
    //   #236	-> 2559
    //   #237	-> 2568
    //   #238	-> 2616
    //   #239	-> 2625
    //   #240	-> 2673
    //   #234	-> 2680
    //   #241	-> 2683
    //   #242	-> 2698
    //   #243	-> 2705
    //   #244	-> 2753
    //   #245	-> 2762
    //   #246	-> 2810
    //   #247	-> 2819
    //   #248	-> 2867
    //   #249	-> 2876
    //   #242	-> 2884
    //   #251	-> 2887
    //   #253	-> 2923
    //   #254	-> 2927
    //   #255	-> 2937
    //   #256	-> 2947
    //   #257	-> 2957
    //   #258	-> 2967
    //   #259	-> 2977
    //   #260	-> 2987
    //   #261	-> 3002
    //   #262	-> 3012
    //   #265	-> 3022
    //   #266	-> 3035
    //   #269	-> 3081
    //   #270	-> 3085
    //   #271	-> 3089
    //   #272	-> 3137
    //   #273	-> 3146
    //   #274	-> 3194
    //   #275	-> 3203
    //   #276	-> 3251
    //   #270	-> 3258
    //   #277	-> 3261
    //   #278	-> 3276
    //   #279	-> 3283
    //   #280	-> 3331
    //   #281	-> 3340
    //   #282	-> 3388
    //   #283	-> 3397
    //   #284	-> 3445
    //   #285	-> 3454
    //   #278	-> 3462
    //   #287	-> 3465
    //   #289	-> 3501
    //   #290	-> 3505
    //   #291	-> 3515
    //   #292	-> 3525
    //   #293	-> 3535
    //   #294	-> 3545
    //   #295	-> 3555
    //   #296	-> 3565
    //   #297	-> 3580
    //   #298	-> 3590
    //   #304	-> 3600
    //   #306	-> 3612
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   116	84	37	_level	Lnet/minecraft/world/level/Level;
    //   216	84	37	_level	Lnet/minecraft/world/level/Level;
    //   499	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   546	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   575	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   602	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   637	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   749	8	41	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   796	8	42	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   727	135	40	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   664	201	37	_center	Lnet/minecraft/world/phys/Vec3;
    //   696	169	38	_entfound	Ljava/util/List;
    //   958	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1017	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1046	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1073	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1108	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1622	20	38	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1543	99	37	_ent	Lnet/minecraft/world/entity/Entity;
    //   1868	20	38	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1797	91	37	_ent	Lnet/minecraft/world/entity/Entity;
    //   2182	25	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2327	38	37	_livingEntity123	Lnet/minecraft/world/entity/LivingEntity;
    //   2480	23	37	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2698	189	38	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2507	380	37	_ent	Lnet/minecraft/world/entity/Entity;
    //   3002	20	38	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2927	95	37	_ent	Lnet/minecraft/world/entity/Entity;
    //   3035	43	37	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3276	189	38	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   3085	380	37	_ent	Lnet/minecraft/world/entity/Entity;
    //   3580	20	38	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3505	95	37	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	3613	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3613	1	x	D
    //   0	3613	3	y	D
    //   0	3613	5	z	D
    //   0	3613	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	3604	8	logic_a	Z
    //   12	3601	9	garuda	Z
    //   15	3598	10	entity_a	Lnet/minecraft/world/entity/Entity;
    //   18	3595	11	x_pos	D
    //   21	3592	13	y_pos	D
    //   24	3589	15	z_pos	D
    //   27	3586	17	HP	D
    //   30	3583	19	yaw	D
    //   33	3580	21	pitch	D
    //   36	3577	23	x_power	D
    //   39	3574	25	y_power	D
    //   42	3571	27	z_power	D
    //   45	3568	29	dis	D
    //   48	3565	31	yaw_cal	D
    //   51	3562	33	pitch_cal	D
    //   54	3559	35	distance	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   696	169	38	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIRika1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */