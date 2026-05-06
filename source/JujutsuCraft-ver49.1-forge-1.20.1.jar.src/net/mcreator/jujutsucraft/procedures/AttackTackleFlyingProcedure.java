package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AttackTackleFlyingProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: iconst_0
    //   13: istore #10
    //   15: iconst_0
    //   16: istore #11
    //   18: iconst_0
    //   19: istore #12
    //   21: iconst_0
    //   22: istore #13
    //   24: iconst_0
    //   25: istore #14
    //   27: dconst_0
    //   28: dstore #15
    //   30: dconst_0
    //   31: dstore #17
    //   33: dconst_0
    //   34: dstore #19
    //   36: dconst_0
    //   37: dstore #21
    //   39: dconst_0
    //   40: dstore #23
    //   42: dconst_0
    //   43: dstore #25
    //   45: dconst_0
    //   46: dstore #27
    //   48: dconst_0
    //   49: dstore #29
    //   51: dconst_0
    //   52: dstore #31
    //   54: dconst_0
    //   55: dstore #33
    //   57: dconst_0
    //   58: dstore #35
    //   60: dconst_0
    //   61: dstore #37
    //   63: dconst_0
    //   64: dstore #39
    //   66: dconst_0
    //   67: dstore #41
    //   69: dconst_0
    //   70: dstore #43
    //   72: dconst_0
    //   73: dstore #45
    //   75: dconst_0
    //   76: dstore #47
    //   78: dconst_0
    //   79: dstore #49
    //   81: dconst_0
    //   82: dstore #51
    //   84: aload #7
    //   86: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   89: ldc 'cnt1'
    //   91: aload #7
    //   93: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   96: ldc 'cnt1'
    //   98: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   101: dconst_1
    //   102: dadd
    //   103: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   106: aload #7
    //   108: fconst_0
    //   109: putfield f_19789_ : F
    //   112: aload #7
    //   114: instanceof net/minecraft/world/entity/Mob
    //   117: ifeq -> 135
    //   120: aload #7
    //   122: checkcast net/minecraft/world/entity/Mob
    //   125: astore #53
    //   127: aload #53
    //   129: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   132: goto -> 136
    //   135: aconst_null
    //   136: instanceof net/minecraft/world/entity/LivingEntity
    //   139: istore #11
    //   141: aload #7
    //   143: instanceof net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   146: ifeq -> 250
    //   149: aload #7
    //   151: instanceof net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   154: ifeq -> 184
    //   157: aload #7
    //   159: checkcast net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   162: astore #54
    //   164: aload #54
    //   166: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   169: getstatic net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   172: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   175: checkcast java/lang/Integer
    //   178: invokevirtual intValue : ()I
    //   181: goto -> 185
    //   184: iconst_0
    //   185: ifeq -> 228
    //   188: aload #7
    //   190: instanceof net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   193: ifeq -> 223
    //   196: aload #7
    //   198: checkcast net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   201: astore #53
    //   203: aload #53
    //   205: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   208: getstatic net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   211: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   214: checkcast java/lang/Integer
    //   217: invokevirtual intValue : ()I
    //   220: goto -> 224
    //   223: iconst_0
    //   224: iconst_2
    //   225: if_icmpne -> 232
    //   228: iconst_1
    //   229: goto -> 233
    //   232: iconst_0
    //   233: istore #14
    //   235: aload #7
    //   237: instanceof net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   240: ifeq -> 250
    //   243: aload #7
    //   245: ldc 'fly'
    //   247: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   250: iload #14
    //   252: ifeq -> 261
    //   255: ldc2_w 2.0
    //   258: goto -> 262
    //   261: dconst_1
    //   262: dstore #29
    //   264: aload #7
    //   266: instanceof net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   269: ifeq -> 299
    //   272: aload #7
    //   274: checkcast net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   277: astore #53
    //   279: aload #53
    //   281: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   284: getstatic net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   287: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   290: checkcast java/lang/Integer
    //   293: invokevirtual intValue : ()I
    //   296: goto -> 300
    //   299: iconst_0
    //   300: iconst_2
    //   301: if_icmpne -> 309
    //   304: ldc2_w 3.0
    //   307: dstore #29
    //   309: aload #7
    //   311: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   314: dstore #27
    //   316: aload #7
    //   318: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   321: ldc 'cnt1'
    //   323: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   326: ldc2_w 10.0
    //   329: dcmpl
    //   330: ifle -> 752
    //   333: iload #14
    //   335: ifeq -> 752
    //   338: aload #7
    //   340: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   343: invokevirtual m_7096_ : ()D
    //   346: ldc2_w 2.0
    //   349: invokestatic pow : (DD)D
    //   352: aload #7
    //   354: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   357: invokevirtual m_7098_ : ()D
    //   360: ldc2_w 2.0
    //   363: invokestatic pow : (DD)D
    //   366: dadd
    //   367: aload #7
    //   369: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   372: invokevirtual m_7094_ : ()D
    //   375: ldc2_w 2.0
    //   378: invokestatic pow : (DD)D
    //   381: dadd
    //   382: invokestatic sqrt : (D)D
    //   385: ldc2_w 3.0
    //   388: dcmpl
    //   389: ifle -> 752
    //   392: aload #7
    //   394: invokevirtual m_20185_ : ()D
    //   397: aload #7
    //   399: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   402: ldc 'old_x'
    //   404: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   407: dsub
    //   408: ldc2_w 2.0
    //   411: invokestatic pow : (DD)D
    //   414: aload #7
    //   416: invokevirtual m_20186_ : ()D
    //   419: aload #7
    //   421: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   424: ldc 'old_y'
    //   426: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   429: dsub
    //   430: ldc2_w 2.0
    //   433: invokestatic pow : (DD)D
    //   436: dadd
    //   437: aload #7
    //   439: invokevirtual m_20189_ : ()D
    //   442: aload #7
    //   444: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   447: ldc 'old_z'
    //   449: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   452: dsub
    //   453: ldc2_w 2.0
    //   456: invokestatic pow : (DD)D
    //   459: dadd
    //   460: invokestatic sqrt : (D)D
    //   463: dconst_1
    //   464: dcmpl
    //   465: ifle -> 752
    //   468: aload_0
    //   469: instanceof net/minecraft/world/level/Level
    //   472: ifeq -> 591
    //   475: aload_0
    //   476: checkcast net/minecraft/world/level/Level
    //   479: astore #53
    //   481: aload #53
    //   483: invokevirtual m_5776_ : ()Z
    //   486: ifne -> 543
    //   489: aload #53
    //   491: aconst_null
    //   492: dload_1
    //   493: dload_3
    //   494: aload #7
    //   496: invokevirtual m_20206_ : ()F
    //   499: f2d
    //   500: ldc2_w 0.5
    //   503: dmul
    //   504: dadd
    //   505: dload #5
    //   507: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   510: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   513: new net/minecraft/resources/ResourceLocation
    //   516: dup
    //   517: ldc 'block.end_gateway.spawn'
    //   519: invokespecial <init> : (Ljava/lang/String;)V
    //   522: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   527: checkcast net/minecraft/sounds/SoundEvent
    //   530: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   533: ldc 2.5
    //   535: ldc 0.5
    //   537: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   540: goto -> 591
    //   543: aload #53
    //   545: dload_1
    //   546: dload_3
    //   547: aload #7
    //   549: invokevirtual m_20206_ : ()F
    //   552: f2d
    //   553: ldc2_w 0.5
    //   556: dmul
    //   557: dadd
    //   558: dload #5
    //   560: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   563: new net/minecraft/resources/ResourceLocation
    //   566: dup
    //   567: ldc 'block.end_gateway.spawn'
    //   569: invokespecial <init> : (Ljava/lang/String;)V
    //   572: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   577: checkcast net/minecraft/sounds/SoundEvent
    //   580: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   583: ldc 2.5
    //   585: ldc 0.5
    //   587: iconst_0
    //   588: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   591: aload_0
    //   592: instanceof net/minecraft/server/level/ServerLevel
    //   595: ifeq -> 633
    //   598: aload_0
    //   599: checkcast net/minecraft/server/level/ServerLevel
    //   602: astore #53
    //   604: aload #53
    //   606: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   609: dload_1
    //   610: dload_3
    //   611: aload #7
    //   613: invokevirtual m_20206_ : ()F
    //   616: f2d
    //   617: ldc2_w 0.5
    //   620: dmul
    //   621: dadd
    //   622: dload #5
    //   624: iconst_5
    //   625: dconst_1
    //   626: dconst_1
    //   627: dconst_1
    //   628: dconst_1
    //   629: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   632: pop
    //   633: aload_0
    //   634: instanceof net/minecraft/server/level/ServerLevel
    //   637: ifeq -> 675
    //   640: aload_0
    //   641: checkcast net/minecraft/server/level/ServerLevel
    //   644: astore #53
    //   646: aload #53
    //   648: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   651: dload_1
    //   652: dload_3
    //   653: aload #7
    //   655: invokevirtual m_20206_ : ()F
    //   658: f2d
    //   659: ldc2_w 0.5
    //   662: dmul
    //   663: dadd
    //   664: dload #5
    //   666: iconst_5
    //   667: dconst_1
    //   668: dconst_1
    //   669: dconst_1
    //   670: dconst_1
    //   671: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   674: pop
    //   675: aload #7
    //   677: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   680: ldc 'cnt1'
    //   682: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   685: ldc2_w 2.0
    //   688: drem
    //   689: dconst_1
    //   690: dcmpl
    //   691: ifne -> 752
    //   694: aload #7
    //   696: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   699: ldc 'BlockRange'
    //   701: ldc2_w 8.0
    //   704: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   707: aload #7
    //   709: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   712: ldc 'BlockDamage'
    //   714: ldc2_w 0.33
    //   717: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   720: aload #7
    //   722: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   725: ldc 'noParticle'
    //   727: iconst_1
    //   728: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   731: aload_0
    //   732: dload_1
    //   733: dload_3
    //   734: aload #7
    //   736: invokevirtual m_20206_ : ()F
    //   739: f2d
    //   740: ldc2_w 0.5
    //   743: dmul
    //   744: dadd
    //   745: dload #5
    //   747: aload #7
    //   749: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   752: aload #7
    //   754: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   757: ldc 'cnt1'
    //   759: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   762: ldc2_w 10.0
    //   765: dcmpg
    //   766: ifgt -> 1335
    //   769: aload #7
    //   771: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   774: ldc 'cnt4'
    //   776: invokestatic random : ()D
    //   779: ldc2_w 0.5
    //   782: dcmpg
    //   783: ifge -> 790
    //   786: iconst_1
    //   787: goto -> 791
    //   790: iconst_m1
    //   791: i2d
    //   792: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   795: iload #11
    //   797: ifeq -> 956
    //   800: dload #27
    //   802: ldc2_w 32.0
    //   805: dcmpg
    //   806: ifge -> 943
    //   809: aload #7
    //   811: instanceof net/minecraft/world/entity/Mob
    //   814: ifeq -> 832
    //   817: aload #7
    //   819: checkcast net/minecraft/world/entity/Mob
    //   822: astore #53
    //   824: aload #53
    //   826: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   829: goto -> 833
    //   832: aconst_null
    //   833: invokevirtual m_20185_ : ()D
    //   836: dstore #15
    //   838: aload #7
    //   840: instanceof net/minecraft/world/entity/Mob
    //   843: ifeq -> 861
    //   846: aload #7
    //   848: checkcast net/minecraft/world/entity/Mob
    //   851: astore #54
    //   853: aload #54
    //   855: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   858: goto -> 862
    //   861: aconst_null
    //   862: invokevirtual m_20186_ : ()D
    //   865: aload #7
    //   867: instanceof net/minecraft/world/entity/Mob
    //   870: ifeq -> 888
    //   873: aload #7
    //   875: checkcast net/minecraft/world/entity/Mob
    //   878: astore #53
    //   880: aload #53
    //   882: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   885: goto -> 889
    //   888: aconst_null
    //   889: invokevirtual m_20206_ : ()F
    //   892: f2d
    //   893: ldc2_w 0.9
    //   896: dmul
    //   897: dadd
    //   898: dstore #17
    //   900: aload #7
    //   902: instanceof net/minecraft/world/entity/Mob
    //   905: ifeq -> 923
    //   908: aload #7
    //   910: checkcast net/minecraft/world/entity/Mob
    //   913: astore #53
    //   915: aload #53
    //   917: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   920: goto -> 924
    //   923: aconst_null
    //   924: invokevirtual m_20189_ : ()D
    //   927: dstore #19
    //   929: dload #15
    //   931: dload #17
    //   933: dload #19
    //   935: aload #7
    //   937: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   940: goto -> 956
    //   943: aload #7
    //   945: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   948: ldc 'cnt1'
    //   950: ldc2_w 10.0
    //   953: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   956: aload #7
    //   958: astore #53
    //   960: aload #53
    //   962: aload #7
    //   964: invokevirtual m_146908_ : ()F
    //   967: invokevirtual m_146922_ : (F)V
    //   970: aload #53
    //   972: ldc 45.0
    //   974: invokevirtual m_146926_ : (F)V
    //   977: aload #53
    //   979: aload #53
    //   981: invokevirtual m_146908_ : ()F
    //   984: invokevirtual m_5618_ : (F)V
    //   987: aload #53
    //   989: aload #53
    //   991: invokevirtual m_146908_ : ()F
    //   994: invokevirtual m_5616_ : (F)V
    //   997: aload #53
    //   999: aload #53
    //   1001: invokevirtual m_146908_ : ()F
    //   1004: putfield f_19859_ : F
    //   1007: aload #53
    //   1009: aload #53
    //   1011: invokevirtual m_146909_ : ()F
    //   1014: putfield f_19860_ : F
    //   1017: aload #53
    //   1019: instanceof net/minecraft/world/entity/LivingEntity
    //   1022: ifeq -> 1052
    //   1025: aload #53
    //   1027: checkcast net/minecraft/world/entity/LivingEntity
    //   1030: astore #54
    //   1032: aload #54
    //   1034: aload #54
    //   1036: invokevirtual m_146908_ : ()F
    //   1039: putfield f_20884_ : F
    //   1042: aload #54
    //   1044: aload #54
    //   1046: invokevirtual m_146908_ : ()F
    //   1049: putfield f_20886_ : F
    //   1052: aload #7
    //   1054: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1057: ldc_w 'canFly'
    //   1060: iconst_1
    //   1061: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1064: aload #7
    //   1066: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1069: ldc_w 'x_power'
    //   1072: aload #7
    //   1074: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1077: getfield f_82479_ : D
    //   1080: ldc2_w -3.0
    //   1083: dmul
    //   1084: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1087: aload #7
    //   1089: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1092: ldc_w 'y_power'
    //   1095: aload #7
    //   1097: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1100: getfield f_82480_ : D
    //   1103: ldc2_w -3.0
    //   1106: dmul
    //   1107: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1110: aload #7
    //   1112: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1115: ldc_w 'z_power'
    //   1118: aload #7
    //   1120: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1123: getfield f_82481_ : D
    //   1126: ldc2_w -3.0
    //   1129: dmul
    //   1130: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1133: aload #7
    //   1135: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1138: aload #7
    //   1140: new net/minecraft/world/phys/Vec3
    //   1143: dup
    //   1144: aload #7
    //   1146: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1149: ldc_w 'x_power'
    //   1152: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1155: dload #29
    //   1157: dmul
    //   1158: aload #7
    //   1160: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1163: ldc_w 'y_power'
    //   1166: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1169: dload #29
    //   1171: dmul
    //   1172: aload #7
    //   1174: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1177: ldc_w 'z_power'
    //   1180: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1183: dload #29
    //   1185: dmul
    //   1186: invokespecial <init> : (DDD)V
    //   1189: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1192: ldc_w -16.0
    //   1195: aload #7
    //   1197: invokevirtual m_20205_ : ()F
    //   1200: fsub
    //   1201: f2d
    //   1202: dstore #51
    //   1204: aload #7
    //   1206: invokevirtual m_146908_ : ()F
    //   1209: ldc_w 90.0
    //   1212: fadd
    //   1213: f2d
    //   1214: invokestatic toRadians : (D)D
    //   1217: dstore #21
    //   1219: aload #7
    //   1221: invokevirtual m_146909_ : ()F
    //   1224: f2d
    //   1225: invokestatic toRadians : (D)D
    //   1228: dstore #23
    //   1230: aload #7
    //   1232: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1235: ldc_w 'x_pos'
    //   1238: aload #7
    //   1240: invokevirtual m_20185_ : ()D
    //   1243: dload #21
    //   1245: invokestatic cos : (D)D
    //   1248: dload #23
    //   1250: invokestatic cos : (D)D
    //   1253: dmul
    //   1254: dload #51
    //   1256: dmul
    //   1257: dadd
    //   1258: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1261: aload #7
    //   1263: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1266: ldc_w 'y_pos'
    //   1269: aload #7
    //   1271: invokevirtual m_20186_ : ()D
    //   1274: aload #7
    //   1276: invokevirtual m_20206_ : ()F
    //   1279: f2d
    //   1280: ldc2_w 0.9
    //   1283: dmul
    //   1284: dadd
    //   1285: dload #23
    //   1287: invokestatic sin : (D)D
    //   1290: ldc2_w -1.0
    //   1293: dmul
    //   1294: dload #51
    //   1296: dmul
    //   1297: dadd
    //   1298: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1301: aload #7
    //   1303: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1306: ldc_w 'z_pos'
    //   1309: aload #7
    //   1311: invokevirtual m_20189_ : ()D
    //   1314: dload #21
    //   1316: invokestatic sin : (D)D
    //   1319: dload #23
    //   1321: invokestatic cos : (D)D
    //   1324: dmul
    //   1325: dload #51
    //   1327: dmul
    //   1328: dadd
    //   1329: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1332: goto -> 3338
    //   1335: aload #7
    //   1337: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1340: ldc 'cnt1'
    //   1342: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1345: ldc2_w 50.0
    //   1348: dcmpg
    //   1349: ifgt -> 2173
    //   1352: aload #7
    //   1354: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1357: ldc_w 'cnt2'
    //   1360: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1363: dconst_0
    //   1364: dcmpl
    //   1365: ifne -> 1660
    //   1368: aload #7
    //   1370: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1373: ldc_w 'cnt2'
    //   1376: dconst_1
    //   1377: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1380: aload #7
    //   1382: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1385: ldc_w 'x_pos'
    //   1388: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1391: dstore #15
    //   1393: aload #7
    //   1395: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1398: ldc_w 'y_pos'
    //   1401: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1404: dstore #17
    //   1406: aload #7
    //   1408: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1411: ldc_w 'z_pos'
    //   1414: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1417: dstore #19
    //   1419: dconst_0
    //   1420: dstore #37
    //   1422: iconst_0
    //   1423: istore #53
    //   1425: iload #53
    //   1427: sipush #255
    //   1430: if_icmpge -> 1487
    //   1433: aload_0
    //   1434: dload #15
    //   1436: dload #17
    //   1438: dload #37
    //   1440: dsub
    //   1441: dload #19
    //   1443: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1446: invokeinterface m_46859_ : (Lnet/minecraft/core/BlockPos;)Z
    //   1451: ifne -> 1457
    //   1454: goto -> 1487
    //   1457: dload #17
    //   1459: dload #37
    //   1461: dsub
    //   1462: dconst_0
    //   1463: dcmpg
    //   1464: ifge -> 1475
    //   1467: ldc2_w 255.0
    //   1470: dstore #37
    //   1472: goto -> 1487
    //   1475: dload #37
    //   1477: dconst_1
    //   1478: dadd
    //   1479: dstore #37
    //   1481: iinc #53, 1
    //   1484: goto -> 1425
    //   1487: dload #37
    //   1489: ldc2_w 24.0
    //   1492: dcmpl
    //   1493: ifle -> 1528
    //   1496: aload #7
    //   1498: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1501: ldc_w 'y_pos'
    //   1504: aload #7
    //   1506: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1509: ldc_w 'y_pos'
    //   1512: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1515: dload #37
    //   1517: ldc2_w 24.0
    //   1520: dsub
    //   1521: dsub
    //   1522: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1525: goto -> 1566
    //   1528: dload #37
    //   1530: ldc2_w 16.0
    //   1533: dcmpg
    //   1534: ifge -> 1566
    //   1537: aload #7
    //   1539: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1542: ldc_w 'y_pos'
    //   1545: aload #7
    //   1547: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1550: ldc_w 'y_pos'
    //   1553: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1556: ldc2_w 16.0
    //   1559: dadd
    //   1560: dload #37
    //   1562: dsub
    //   1563: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1566: iload #11
    //   1568: ifeq -> 1660
    //   1571: aload #7
    //   1573: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1576: ldc_w 'y_pos'
    //   1579: aload #7
    //   1581: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1584: ldc_w 'y_pos'
    //   1587: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1590: aload #7
    //   1592: instanceof net/minecraft/world/entity/Mob
    //   1595: ifeq -> 1613
    //   1598: aload #7
    //   1600: checkcast net/minecraft/world/entity/Mob
    //   1603: astore #54
    //   1605: aload #54
    //   1607: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1610: goto -> 1614
    //   1613: aconst_null
    //   1614: invokevirtual m_20186_ : ()D
    //   1617: aload #7
    //   1619: instanceof net/minecraft/world/entity/Mob
    //   1622: ifeq -> 1640
    //   1625: aload #7
    //   1627: checkcast net/minecraft/world/entity/Mob
    //   1630: astore #53
    //   1632: aload #53
    //   1634: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1637: goto -> 1641
    //   1640: aconst_null
    //   1641: invokevirtual m_20206_ : ()F
    //   1644: f2d
    //   1645: ldc2_w 0.9
    //   1648: dmul
    //   1649: dadd
    //   1650: ldc2_w 8.0
    //   1653: dadd
    //   1654: invokestatic max : (DD)D
    //   1657: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1660: iload #14
    //   1662: ifne -> 1691
    //   1665: aload #7
    //   1667: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1670: ldc 'cnt1'
    //   1672: aload #7
    //   1674: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1677: ldc 'cnt1'
    //   1679: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1682: ldc2_w 30.0
    //   1685: invokestatic max : (DD)D
    //   1688: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1691: dload #27
    //   1693: ldc2_w 64.0
    //   1696: dcmpl
    //   1697: ifle -> 1716
    //   1700: aload #7
    //   1702: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1705: ldc 'cnt1'
    //   1707: ldc2_w 50.0
    //   1710: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1713: goto -> 3338
    //   1716: aload #7
    //   1718: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1721: ldc_w 'x_pos'
    //   1724: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1727: aload #7
    //   1729: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1732: ldc_w 'y_pos'
    //   1735: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1738: aload #7
    //   1740: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1743: ldc_w 'z_pos'
    //   1746: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1749: aload #7
    //   1751: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1754: aload #7
    //   1756: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1759: ldc_w 'x_pos'
    //   1762: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1765: aload #7
    //   1767: invokevirtual m_20185_ : ()D
    //   1770: dsub
    //   1771: ldc2_w 2.0
    //   1774: invokestatic pow : (DD)D
    //   1777: aload #7
    //   1779: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1782: ldc_w 'y_pos'
    //   1785: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1788: aload #7
    //   1790: invokevirtual m_20186_ : ()D
    //   1793: aload #7
    //   1795: invokevirtual m_20206_ : ()F
    //   1798: f2d
    //   1799: ldc2_w 0.9
    //   1802: dmul
    //   1803: dadd
    //   1804: dsub
    //   1805: ldc2_w 2.0
    //   1808: invokestatic pow : (DD)D
    //   1811: dadd
    //   1812: aload #7
    //   1814: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1817: ldc_w 'z_pos'
    //   1820: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1823: aload #7
    //   1825: invokevirtual m_20189_ : ()D
    //   1828: dsub
    //   1829: ldc2_w 2.0
    //   1832: invokestatic pow : (DD)D
    //   1835: dadd
    //   1836: invokestatic sqrt : (D)D
    //   1839: dstore #27
    //   1841: aload #7
    //   1843: astore #53
    //   1845: aload #53
    //   1847: aload #7
    //   1849: invokevirtual m_146908_ : ()F
    //   1852: f2d
    //   1853: ldc2_w 100.0
    //   1856: dconst_1
    //   1857: dload #27
    //   1859: ldc2_w 16.0
    //   1862: dsub
    //   1863: dconst_0
    //   1864: invokestatic max : (DD)D
    //   1867: ldc2_w 16.0
    //   1870: invokestatic min : (DD)D
    //   1873: ldc2_w 16.0
    //   1876: ddiv
    //   1877: dsub
    //   1878: dmul
    //   1879: aload #7
    //   1881: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1884: ldc 'cnt4'
    //   1886: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1889: dmul
    //   1890: dadd
    //   1891: d2f
    //   1892: invokevirtual m_146922_ : (F)V
    //   1895: aload #53
    //   1897: aload #7
    //   1899: invokevirtual m_146909_ : ()F
    //   1902: invokevirtual m_146926_ : (F)V
    //   1905: aload #53
    //   1907: aload #53
    //   1909: invokevirtual m_146908_ : ()F
    //   1912: invokevirtual m_5618_ : (F)V
    //   1915: aload #53
    //   1917: aload #53
    //   1919: invokevirtual m_146908_ : ()F
    //   1922: invokevirtual m_5616_ : (F)V
    //   1925: aload #53
    //   1927: aload #53
    //   1929: invokevirtual m_146908_ : ()F
    //   1932: putfield f_19859_ : F
    //   1935: aload #53
    //   1937: aload #53
    //   1939: invokevirtual m_146909_ : ()F
    //   1942: putfield f_19860_ : F
    //   1945: aload #53
    //   1947: instanceof net/minecraft/world/entity/LivingEntity
    //   1950: ifeq -> 1980
    //   1953: aload #53
    //   1955: checkcast net/minecraft/world/entity/LivingEntity
    //   1958: astore #54
    //   1960: aload #54
    //   1962: aload #54
    //   1964: invokevirtual m_146908_ : ()F
    //   1967: putfield f_20884_ : F
    //   1970: aload #54
    //   1972: aload #54
    //   1974: invokevirtual m_146908_ : ()F
    //   1977: putfield f_20886_ : F
    //   1980: ldc_w 64.0
    //   1983: aload #7
    //   1985: invokevirtual m_20205_ : ()F
    //   1988: fadd
    //   1989: f2d
    //   1990: dstore #51
    //   1992: aload #7
    //   1994: invokevirtual m_146908_ : ()F
    //   1997: ldc_w 90.0
    //   2000: fadd
    //   2001: f2d
    //   2002: invokestatic toRadians : (D)D
    //   2005: dstore #21
    //   2007: aload #7
    //   2009: invokevirtual m_146909_ : ()F
    //   2012: f2d
    //   2013: invokestatic toRadians : (D)D
    //   2016: dstore #23
    //   2018: aload #7
    //   2020: invokevirtual m_20185_ : ()D
    //   2023: dload #21
    //   2025: invokestatic cos : (D)D
    //   2028: dload #23
    //   2030: invokestatic cos : (D)D
    //   2033: dmul
    //   2034: dload #51
    //   2036: dmul
    //   2037: dadd
    //   2038: dstore #15
    //   2040: aload #7
    //   2042: invokevirtual m_20186_ : ()D
    //   2045: aload #7
    //   2047: invokevirtual m_20206_ : ()F
    //   2050: f2d
    //   2051: ldc2_w 0.9
    //   2054: dmul
    //   2055: dadd
    //   2056: dload #23
    //   2058: invokestatic sin : (D)D
    //   2061: ldc2_w -1.0
    //   2064: dmul
    //   2065: dload #51
    //   2067: dmul
    //   2068: dadd
    //   2069: dstore #17
    //   2071: aload #7
    //   2073: invokevirtual m_20189_ : ()D
    //   2076: dload #21
    //   2078: invokestatic sin : (D)D
    //   2081: dload #23
    //   2083: invokestatic cos : (D)D
    //   2086: dmul
    //   2087: dload #51
    //   2089: dmul
    //   2090: dadd
    //   2091: dstore #19
    //   2093: aload #7
    //   2095: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2098: ldc_w 'canFly'
    //   2101: iconst_1
    //   2102: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2105: dload #15
    //   2107: dload #17
    //   2109: dload #19
    //   2111: aload #7
    //   2113: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   2116: aload #7
    //   2118: new net/minecraft/world/phys/Vec3
    //   2121: dup
    //   2122: aload #7
    //   2124: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2127: ldc_w 'x_power'
    //   2130: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2133: dload #29
    //   2135: dmul
    //   2136: aload #7
    //   2138: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2141: ldc_w 'y_power'
    //   2144: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2147: dload #29
    //   2149: dmul
    //   2150: aload #7
    //   2152: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2155: ldc_w 'z_power'
    //   2158: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2161: dload #29
    //   2163: dmul
    //   2164: invokespecial <init> : (DDD)V
    //   2167: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2170: goto -> 3338
    //   2173: aload #7
    //   2175: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2178: ldc_w 'cnt2'
    //   2181: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2184: ldc2_w 2.0
    //   2187: dcmpl
    //   2188: ifeq -> 2549
    //   2191: aload #7
    //   2193: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2196: ldc_w 'cnt2'
    //   2199: ldc2_w 2.0
    //   2202: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2205: aload #7
    //   2207: instanceof net/mcreator/jujutsucraft/entity/ShikigamiRikaDhruvEntity
    //   2210: ifeq -> 2285
    //   2213: aload #7
    //   2215: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2218: ldc_w 'x_power'
    //   2221: aload #7
    //   2223: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2226: getfield f_82479_ : D
    //   2229: ldc2_w 1.5
    //   2232: dmul
    //   2233: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2236: aload #7
    //   2238: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2241: ldc_w 'y_power'
    //   2244: aload #7
    //   2246: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2249: getfield f_82480_ : D
    //   2252: ldc2_w 1.5
    //   2255: dmul
    //   2256: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2259: aload #7
    //   2261: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2264: ldc_w 'z_power'
    //   2267: aload #7
    //   2269: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2272: getfield f_82481_ : D
    //   2275: ldc2_w 1.5
    //   2278: dmul
    //   2279: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2282: goto -> 2549
    //   2285: iload #11
    //   2287: ifeq -> 2413
    //   2290: aload #7
    //   2292: instanceof net/minecraft/world/entity/Mob
    //   2295: ifeq -> 2313
    //   2298: aload #7
    //   2300: checkcast net/minecraft/world/entity/Mob
    //   2303: astore #53
    //   2305: aload #53
    //   2307: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2310: goto -> 2314
    //   2313: aconst_null
    //   2314: invokevirtual m_20185_ : ()D
    //   2317: dstore #15
    //   2319: aload #7
    //   2321: instanceof net/minecraft/world/entity/Mob
    //   2324: ifeq -> 2342
    //   2327: aload #7
    //   2329: checkcast net/minecraft/world/entity/Mob
    //   2332: astore #54
    //   2334: aload #54
    //   2336: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2339: goto -> 2343
    //   2342: aconst_null
    //   2343: invokevirtual m_20186_ : ()D
    //   2346: aload #7
    //   2348: instanceof net/minecraft/world/entity/Mob
    //   2351: ifeq -> 2369
    //   2354: aload #7
    //   2356: checkcast net/minecraft/world/entity/Mob
    //   2359: astore #53
    //   2361: aload #53
    //   2363: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2366: goto -> 2370
    //   2369: aconst_null
    //   2370: invokevirtual m_20206_ : ()F
    //   2373: f2d
    //   2374: ldc2_w 0.75
    //   2377: dmul
    //   2378: dadd
    //   2379: dstore #17
    //   2381: aload #7
    //   2383: instanceof net/minecraft/world/entity/Mob
    //   2386: ifeq -> 2404
    //   2389: aload #7
    //   2391: checkcast net/minecraft/world/entity/Mob
    //   2394: astore #53
    //   2396: aload #53
    //   2398: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2401: goto -> 2405
    //   2404: aconst_null
    //   2405: invokevirtual m_20189_ : ()D
    //   2408: dstore #19
    //   2410: goto -> 2526
    //   2413: ldc_w 64.0
    //   2416: aload #7
    //   2418: invokevirtual m_20205_ : ()F
    //   2421: fadd
    //   2422: f2d
    //   2423: dstore #51
    //   2425: aload #7
    //   2427: invokevirtual m_146908_ : ()F
    //   2430: ldc_w 90.0
    //   2433: fadd
    //   2434: f2d
    //   2435: invokestatic toRadians : (D)D
    //   2438: dstore #21
    //   2440: aload #7
    //   2442: invokevirtual m_146909_ : ()F
    //   2445: f2d
    //   2446: invokestatic toRadians : (D)D
    //   2449: dstore #23
    //   2451: aload #7
    //   2453: invokevirtual m_20185_ : ()D
    //   2456: dload #21
    //   2458: invokestatic cos : (D)D
    //   2461: dload #23
    //   2463: invokestatic cos : (D)D
    //   2466: dmul
    //   2467: dload #51
    //   2469: dmul
    //   2470: dadd
    //   2471: dstore #15
    //   2473: aload #7
    //   2475: invokevirtual m_20186_ : ()D
    //   2478: aload #7
    //   2480: invokevirtual m_20206_ : ()F
    //   2483: f2d
    //   2484: ldc2_w 0.9
    //   2487: dmul
    //   2488: dadd
    //   2489: dload #23
    //   2491: invokestatic sin : (D)D
    //   2494: ldc2_w -1.0
    //   2497: dmul
    //   2498: dload #51
    //   2500: dmul
    //   2501: dadd
    //   2502: dstore #17
    //   2504: aload #7
    //   2506: invokevirtual m_20189_ : ()D
    //   2509: dload #21
    //   2511: invokestatic sin : (D)D
    //   2514: dload #23
    //   2516: invokestatic cos : (D)D
    //   2519: dmul
    //   2520: dload #51
    //   2522: dmul
    //   2523: dadd
    //   2524: dstore #19
    //   2526: aload #7
    //   2528: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2531: ldc_w 'canFly'
    //   2534: iconst_1
    //   2535: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2538: dload #15
    //   2540: dload #17
    //   2542: dload #19
    //   2544: aload #7
    //   2546: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   2549: aload #7
    //   2551: new net/minecraft/world/phys/Vec3
    //   2554: dup
    //   2555: aload #7
    //   2557: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2560: ldc_w 'x_power'
    //   2563: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2566: dload #29
    //   2568: dmul
    //   2569: aload #7
    //   2571: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2574: ldc_w 'y_power'
    //   2577: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2580: dload #29
    //   2582: dmul
    //   2583: aload #7
    //   2585: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2588: ldc_w 'z_power'
    //   2591: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2594: dload #29
    //   2596: dmul
    //   2597: invokespecial <init> : (DDD)V
    //   2600: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2603: aload #7
    //   2605: invokevirtual m_20185_ : ()D
    //   2608: aload #7
    //   2610: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2613: ldc_w 'x_power'
    //   2616: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2619: ldc2_w 16.0
    //   2622: dmul
    //   2623: dadd
    //   2624: aload #7
    //   2626: invokevirtual m_20186_ : ()D
    //   2629: aload #7
    //   2631: invokevirtual m_20206_ : ()F
    //   2634: f2d
    //   2635: ldc2_w 0.9
    //   2638: dmul
    //   2639: dadd
    //   2640: aload #7
    //   2642: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2645: ldc_w 'y_power'
    //   2648: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2651: ldc2_w 16.0
    //   2654: dmul
    //   2655: dadd
    //   2656: aload #7
    //   2658: invokevirtual m_20189_ : ()D
    //   2661: aload #7
    //   2663: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2666: ldc_w 'z_power'
    //   2669: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2672: ldc2_w 16.0
    //   2675: dmul
    //   2676: dadd
    //   2677: aload #7
    //   2679: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   2682: aload #7
    //   2684: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2687: ldc 'old_x'
    //   2689: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2692: dstore #15
    //   2694: aload #7
    //   2696: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2699: ldc 'old_y'
    //   2701: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2704: dstore #17
    //   2706: aload #7
    //   2708: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2711: ldc 'old_z'
    //   2713: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2716: dstore #19
    //   2718: dload #15
    //   2720: dload_1
    //   2721: dsub
    //   2722: dstore #31
    //   2724: dload #17
    //   2726: dload_3
    //   2727: dsub
    //   2728: dstore #33
    //   2730: dload #19
    //   2732: dload #5
    //   2734: dsub
    //   2735: dstore #35
    //   2737: dload #31
    //   2739: ldc2_w 2.0
    //   2742: invokestatic pow : (DD)D
    //   2745: dload #33
    //   2747: ldc2_w 2.0
    //   2750: invokestatic pow : (DD)D
    //   2753: dadd
    //   2754: dload #35
    //   2756: ldc2_w 2.0
    //   2759: invokestatic pow : (DD)D
    //   2762: dadd
    //   2763: invokestatic sqrt : (D)D
    //   2766: dstore #27
    //   2768: aload #7
    //   2770: instanceof net/mcreator/jujutsucraft/entity/ShikigamiRikaDhruvEntity
    //   2773: ifeq -> 2823
    //   2776: aload #7
    //   2778: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2781: ldc 'cnt1'
    //   2783: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2786: ldc2_w 80.0
    //   2789: dcmpl
    //   2790: ifle -> 3338
    //   2793: aload #7
    //   2795: new net/minecraft/world/phys/Vec3
    //   2798: dup
    //   2799: dconst_0
    //   2800: dconst_0
    //   2801: dconst_0
    //   2802: invokespecial <init> : (DDD)V
    //   2805: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2808: aload #7
    //   2810: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2813: ldc_w 'skill'
    //   2816: dconst_0
    //   2817: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2820: goto -> 3338
    //   2823: dload #27
    //   2825: dconst_0
    //   2826: dcmpl
    //   2827: ifle -> 3098
    //   2830: dload #31
    //   2832: dload #27
    //   2834: ddiv
    //   2835: dstore #31
    //   2837: dload #33
    //   2839: dload #27
    //   2841: ddiv
    //   2842: dstore #33
    //   2844: dload #35
    //   2846: dload #27
    //   2848: ddiv
    //   2849: dstore #35
    //   2851: aload #7
    //   2853: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2856: ldc_w 'x_knockback'
    //   2859: aload #7
    //   2861: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2864: ldc_w 'x_power'
    //   2867: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2870: dload #29
    //   2872: dmul
    //   2873: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2876: aload #7
    //   2878: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2881: ldc_w 'y_knockback'
    //   2884: ldc2_w 0.5
    //   2887: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2890: aload #7
    //   2892: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2895: ldc_w 'z_knockback'
    //   2898: aload #7
    //   2900: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2903: ldc_w 'z_power'
    //   2906: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2909: dload #29
    //   2911: dmul
    //   2912: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2915: iconst_0
    //   2916: istore #53
    //   2918: iload #53
    //   2920: dload #27
    //   2922: invokestatic round : (D)J
    //   2925: l2i
    //   2926: if_icmpge -> 3062
    //   2929: aload #7
    //   2931: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2934: ldc_w 'Damage'
    //   2937: ldc2_w 16.0
    //   2940: dload #29
    //   2942: ldc2_w 2.0
    //   2945: invokestatic pow : (DD)D
    //   2948: ldc2_w 2.0
    //   2951: dmul
    //   2952: dadd
    //   2953: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2956: aload #7
    //   2958: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2961: ldc_w 'Range'
    //   2964: ldc_w 4.0
    //   2967: aload #7
    //   2969: invokevirtual m_20206_ : ()F
    //   2972: fadd
    //   2973: f2d
    //   2974: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2977: aload #7
    //   2979: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2982: ldc_w 'knockback'
    //   2985: ldc2_w 0.1
    //   2988: dload #29
    //   2990: dmul
    //   2991: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2994: aload #7
    //   2996: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2999: ldc_w 'attack'
    //   3002: iconst_1
    //   3003: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3006: aload_0
    //   3007: dload #15
    //   3009: dload #17
    //   3011: aload #7
    //   3013: invokevirtual m_20206_ : ()F
    //   3016: f2d
    //   3017: ldc2_w 0.5
    //   3020: dmul
    //   3021: dadd
    //   3022: dload #19
    //   3024: aload #7
    //   3026: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3029: dload #15
    //   3031: dload #31
    //   3033: dconst_1
    //   3034: dmul
    //   3035: dadd
    //   3036: dstore #15
    //   3038: dload #17
    //   3040: dload #33
    //   3042: dconst_1
    //   3043: dmul
    //   3044: dadd
    //   3045: dstore #17
    //   3047: dload #19
    //   3049: dload #35
    //   3051: dconst_1
    //   3052: dmul
    //   3053: dadd
    //   3054: dstore #19
    //   3056: iinc #53, 1
    //   3059: goto -> 2918
    //   3062: aload #7
    //   3064: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3067: ldc_w 'x_knockback'
    //   3070: dconst_0
    //   3071: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3074: aload #7
    //   3076: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3079: ldc_w 'y_knockback'
    //   3082: dconst_0
    //   3083: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3086: aload #7
    //   3088: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3091: ldc_w 'z_knockback'
    //   3094: dconst_0
    //   3095: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3098: dload #27
    //   3100: ldc2_w 24.0
    //   3103: dcmpg
    //   3104: ifge -> 3144
    //   3107: aload #7
    //   3109: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3112: ldc_w 'cnt3'
    //   3115: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3118: dconst_0
    //   3119: dcmpl
    //   3120: ifne -> 3144
    //   3123: aload #7
    //   3125: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3128: ldc_w 'cnt3'
    //   3131: aload #7
    //   3133: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3136: ldc 'cnt1'
    //   3138: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3141: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3144: iload #14
    //   3146: ifeq -> 3243
    //   3149: aload #7
    //   3151: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3154: ldc 'cnt1'
    //   3156: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3159: aload #7
    //   3161: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3164: ldc_w 'cnt3'
    //   3167: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3170: ldc2_w 24.0
    //   3173: dload #29
    //   3175: dconst_1
    //   3176: invokestatic max : (DD)D
    //   3179: ddiv
    //   3180: dadd
    //   3181: dcmpl
    //   3182: ifge -> 3213
    //   3185: aload #7
    //   3187: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3190: ldc 'cnt1'
    //   3192: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3195: ldc2_w 80.0
    //   3198: ldc2_w 24.0
    //   3201: dload #29
    //   3203: dconst_1
    //   3204: invokestatic max : (DD)D
    //   3207: ddiv
    //   3208: dadd
    //   3209: dcmpl
    //   3210: ifle -> 3338
    //   3213: aload #7
    //   3215: new net/minecraft/world/phys/Vec3
    //   3218: dup
    //   3219: dconst_0
    //   3220: dconst_0
    //   3221: dconst_0
    //   3222: invokespecial <init> : (DDD)V
    //   3225: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   3228: aload #7
    //   3230: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3233: ldc_w 'skill'
    //   3236: dconst_0
    //   3237: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3240: goto -> 3338
    //   3243: aload #7
    //   3245: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3248: ldc 'cnt1'
    //   3250: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3253: aload #7
    //   3255: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3258: ldc_w 'cnt3'
    //   3261: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3264: ldc2_w 20.0
    //   3267: dadd
    //   3268: ldc2_w 24.0
    //   3271: dload #29
    //   3273: dconst_1
    //   3274: invokestatic max : (DD)D
    //   3277: ddiv
    //   3278: dadd
    //   3279: dcmpl
    //   3280: ifge -> 3311
    //   3283: aload #7
    //   3285: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3288: ldc 'cnt1'
    //   3290: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3293: ldc2_w 115.0
    //   3296: ldc2_w 24.0
    //   3299: dload #29
    //   3301: dconst_1
    //   3302: invokestatic max : (DD)D
    //   3305: ddiv
    //   3306: dadd
    //   3307: dcmpl
    //   3308: ifle -> 3338
    //   3311: aload #7
    //   3313: new net/minecraft/world/phys/Vec3
    //   3316: dup
    //   3317: dconst_0
    //   3318: dconst_0
    //   3319: dconst_0
    //   3320: invokespecial <init> : (DDD)V
    //   3323: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   3326: aload #7
    //   3328: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3331: ldc_w 'skill'
    //   3334: dconst_0
    //   3335: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3338: aload #7
    //   3340: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3343: ldc 'old_x'
    //   3345: dload_1
    //   3346: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3349: aload #7
    //   3351: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3354: ldc 'old_y'
    //   3356: dload_3
    //   3357: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3360: aload #7
    //   3362: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3365: ldc 'old_z'
    //   3367: dload #5
    //   3369: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3372: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #22	-> 0
    //   #23	-> 5
    //   #24	-> 6
    //   #25	-> 9
    //   #26	-> 12
    //   #27	-> 15
    //   #28	-> 18
    //   #29	-> 21
    //   #30	-> 24
    //   #31	-> 27
    //   #32	-> 30
    //   #33	-> 33
    //   #34	-> 36
    //   #35	-> 39
    //   #36	-> 42
    //   #37	-> 45
    //   #38	-> 48
    //   #39	-> 51
    //   #40	-> 54
    //   #41	-> 57
    //   #42	-> 60
    //   #43	-> 63
    //   #44	-> 66
    //   #45	-> 69
    //   #46	-> 72
    //   #47	-> 75
    //   #48	-> 78
    //   #49	-> 81
    //   #50	-> 84
    //   #51	-> 106
    //   #52	-> 112
    //   #53	-> 141
    //   #54	-> 149
    //   #55	-> 188
    //   #56	-> 235
    //   #57	-> 243
    //   #60	-> 250
    //   #61	-> 264
    //   #62	-> 304
    //   #64	-> 309
    //   #65	-> 316
    //   #66	-> 338
    //   #67	-> 392
    //   #68	-> 439
    //   #67	-> 460
    //   #69	-> 468
    //   #70	-> 481
    //   #71	-> 489
    //   #73	-> 543
    //   #76	-> 591
    //   #77	-> 604
    //   #78	-> 633
    //   #79	-> 646
    //   #80	-> 675
    //   #81	-> 694
    //   #82	-> 707
    //   #83	-> 720
    //   #84	-> 731
    //   #89	-> 752
    //   #91	-> 769
    //   #92	-> 795
    //   #93	-> 800
    //   #94	-> 809
    //   #95	-> 838
    //   #96	-> 900
    //   #97	-> 929
    //   #99	-> 943
    //   #103	-> 956
    //   #104	-> 960
    //   #105	-> 970
    //   #106	-> 977
    //   #107	-> 987
    //   #108	-> 997
    //   #109	-> 1007
    //   #110	-> 1017
    //   #111	-> 1032
    //   #112	-> 1042
    //   #115	-> 1052
    //   #116	-> 1064
    //   #117	-> 1087
    //   #118	-> 1110
    //   #119	-> 1133
    //   #120	-> 1138
    //   #121	-> 1192
    //   #122	-> 1204
    //   #123	-> 1219
    //   #124	-> 1230
    //   #125	-> 1261
    //   #126	-> 1301
    //   #128	-> 1335
    //   #129	-> 1352
    //   #130	-> 1368
    //   #131	-> 1380
    //   #132	-> 1393
    //   #133	-> 1406
    //   #134	-> 1419
    //   #135	-> 1422
    //   #136	-> 1433
    //   #137	-> 1454
    //   #138	-> 1457
    //   #139	-> 1467
    //   #140	-> 1472
    //   #142	-> 1475
    //   #135	-> 1481
    //   #144	-> 1487
    //   #145	-> 1496
    //   #146	-> 1528
    //   #147	-> 1537
    //   #149	-> 1566
    //   #150	-> 1571
    //   #151	-> 1590
    //   #150	-> 1654
    //   #154	-> 1660
    //   #155	-> 1665
    //   #157	-> 1691
    //   #158	-> 1700
    //   #160	-> 1716
    //   #161	-> 1754
    //   #162	-> 1814
    //   #161	-> 1836
    //   #164	-> 1841
    //   #165	-> 1845
    //   #166	-> 1895
    //   #167	-> 1905
    //   #168	-> 1915
    //   #169	-> 1925
    //   #170	-> 1935
    //   #171	-> 1945
    //   #172	-> 1960
    //   #173	-> 1970
    //   #176	-> 1980
    //   #177	-> 1992
    //   #178	-> 2007
    //   #179	-> 2018
    //   #180	-> 2040
    //   #181	-> 2071
    //   #182	-> 2093
    //   #183	-> 2105
    //   #184	-> 2116
    //   #187	-> 2173
    //   #188	-> 2191
    //   #189	-> 2205
    //   #190	-> 2213
    //   #191	-> 2236
    //   #192	-> 2259
    //   #194	-> 2285
    //   #195	-> 2290
    //   #196	-> 2319
    //   #197	-> 2381
    //   #199	-> 2413
    //   #200	-> 2425
    //   #201	-> 2440
    //   #202	-> 2451
    //   #203	-> 2473
    //   #204	-> 2504
    //   #206	-> 2526
    //   #207	-> 2538
    //   #210	-> 2549
    //   #211	-> 2603
    //   #212	-> 2658
    //   #211	-> 2679
    //   #213	-> 2682
    //   #214	-> 2694
    //   #215	-> 2706
    //   #216	-> 2718
    //   #217	-> 2724
    //   #218	-> 2730
    //   #219	-> 2737
    //   #220	-> 2768
    //   #221	-> 2776
    //   #222	-> 2793
    //   #223	-> 2808
    //   #226	-> 2823
    //   #227	-> 2830
    //   #228	-> 2837
    //   #229	-> 2844
    //   #230	-> 2851
    //   #231	-> 2876
    //   #232	-> 2890
    //   #233	-> 2915
    //   #234	-> 2929
    //   #235	-> 2956
    //   #236	-> 2977
    //   #237	-> 2994
    //   #238	-> 3006
    //   #239	-> 3029
    //   #240	-> 3038
    //   #241	-> 3047
    //   #233	-> 3056
    //   #243	-> 3062
    //   #244	-> 3074
    //   #245	-> 3086
    //   #247	-> 3098
    //   #248	-> 3107
    //   #249	-> 3123
    //   #252	-> 3144
    //   #253	-> 3149
    //   #254	-> 3213
    //   #255	-> 3228
    //   #258	-> 3243
    //   #259	-> 3311
    //   #260	-> 3326
    //   #265	-> 3338
    //   #266	-> 3349
    //   #267	-> 3360
    //   #268	-> 3372
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   127	8	53	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   164	20	54	_datEntI	Lnet/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity;
    //   203	20	53	_datEntI	Lnet/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity;
    //   279	20	53	_datEntI	Lnet/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity;
    //   481	110	53	_level	Lnet/minecraft/world/level/Level;
    //   604	29	53	_level	Lnet/minecraft/server/level/ServerLevel;
    //   646	29	53	_level	Lnet/minecraft/server/level/ServerLevel;
    //   824	8	53	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   853	8	54	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   880	8	53	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   915	8	53	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1032	20	54	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   960	92	53	_ent	Lnet/minecraft/world/entity/Entity;
    //   1425	62	53	index0	I
    //   1605	8	54	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1632	8	53	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1960	20	54	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1845	135	53	_ent	Lnet/minecraft/world/entity/Entity;
    //   2305	8	53	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2334	8	54	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2361	8	53	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2396	8	53	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2918	144	53	index1	I
    //   0	3373	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3373	1	x	D
    //   0	3373	3	y	D
    //   0	3373	5	z	D
    //   0	3373	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	3364	8	rotate	Z
    //   12	3361	9	berserker	Z
    //   15	3358	10	stop	Z
    //   18	3355	11	targeting	Z
    //   21	3352	12	logic_a	Z
    //   24	3349	13	danger	Z
    //   27	3346	14	projection_sorcery	Z
    //   30	3343	15	x_pos	D
    //   33	3340	17	y_pos	D
    //   36	3337	19	z_pos	D
    //   39	3334	21	yaw	D
    //   42	3331	23	pitch	D
    //   45	3328	25	old_skill	D
    //   48	3325	27	dis	D
    //   51	3322	29	speed	D
    //   54	3319	31	vx	D
    //   57	3316	33	vy	D
    //   60	3313	35	vz	D
    //   63	3310	37	y_fix	D
    //   66	3307	39	rnd	D
    //   69	3304	41	y_fix_height	D
    //   72	3301	43	test_x	D
    //   75	3298	45	test_y	D
    //   78	3295	47	test_z	D
    //   81	3292	49	old_mode	D
    //   84	3289	51	distance	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackTackleFlyingProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */