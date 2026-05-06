package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AttackTodoBlackFlashProcedure {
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
    //   60: aload #7
    //   62: instanceof net/minecraft/world/entity/player/Player
    //   65: istore #9
    //   67: aload #7
    //   69: instanceof net/minecraft/world/entity/LivingEntity
    //   72: ifeq -> 107
    //   75: aload #7
    //   77: checkcast net/minecraft/world/entity/LivingEntity
    //   80: astore #42
    //   82: aload #42
    //   84: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   87: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   90: ifeq -> 107
    //   93: aload #42
    //   95: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   98: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   101: invokevirtual m_19564_ : ()I
    //   104: goto -> 108
    //   107: iconst_0
    //   108: bipush #50
    //   110: invokestatic min : (II)I
    //   113: i2d
    //   114: dstore #24
    //   116: aload #7
    //   118: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   121: dstore #32
    //   123: dload #32
    //   125: dconst_1
    //   126: dload #24
    //   128: ldc2_w 0.025
    //   131: dmul
    //   132: dadd
    //   133: dmul
    //   134: dstore #26
    //   136: aload #7
    //   138: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   141: ldc 'cnt1'
    //   143: aload #7
    //   145: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   148: ldc 'cnt1'
    //   150: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   153: dconst_1
    //   154: dadd
    //   155: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   158: aload #7
    //   160: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   163: ldc 'cnt2'
    //   165: aload #7
    //   167: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   170: ldc 'cnt2'
    //   172: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   175: dconst_1
    //   176: dadd
    //   177: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   180: aload #7
    //   182: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   185: ldc 'cnt6'
    //   187: ldc2_w 99999.0
    //   190: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   193: aload #7
    //   195: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   198: ldc 'cnt1'
    //   200: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   203: ldc2_w 10.0
    //   206: dcmpg
    //   207: ifgt -> 1200
    //   210: aload #7
    //   212: instanceof net/minecraft/world/entity/LivingEntity
    //   215: ifeq -> 272
    //   218: aload #7
    //   220: checkcast net/minecraft/world/entity/LivingEntity
    //   223: astore #42
    //   225: aload #42
    //   227: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   230: invokevirtual m_5776_ : ()Z
    //   233: ifne -> 272
    //   236: aload #42
    //   238: new net/minecraft/world/effect/MobEffectInstance
    //   241: dup
    //   242: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   245: invokevirtual get : ()Ljava/lang/Object;
    //   248: checkcast net/minecraft/world/effect/MobEffect
    //   251: aload #7
    //   253: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   256: ldc 'COOLDOWN_TICKS'
    //   258: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   261: d2i
    //   262: iconst_0
    //   263: iconst_0
    //   264: iconst_0
    //   265: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   268: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   271: pop
    //   272: aload #7
    //   274: instanceof net/minecraft/world/entity/Mob
    //   277: ifeq -> 295
    //   280: aload #7
    //   282: checkcast net/minecraft/world/entity/Mob
    //   285: astore #42
    //   287: aload #42
    //   289: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   292: goto -> 296
    //   295: aconst_null
    //   296: instanceof net/minecraft/world/entity/LivingEntity
    //   299: ifeq -> 471
    //   302: aload #7
    //   304: instanceof net/minecraft/world/entity/Mob
    //   307: ifeq -> 325
    //   310: aload #7
    //   312: checkcast net/minecraft/world/entity/Mob
    //   315: astore #43
    //   317: aload #43
    //   319: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   322: goto -> 326
    //   325: aconst_null
    //   326: invokevirtual m_20185_ : ()D
    //   329: dstore #10
    //   331: aload #7
    //   333: instanceof net/minecraft/world/entity/Mob
    //   336: ifeq -> 354
    //   339: aload #7
    //   341: checkcast net/minecraft/world/entity/Mob
    //   344: astore #44
    //   346: aload #44
    //   348: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   351: goto -> 355
    //   354: aconst_null
    //   355: invokevirtual m_20186_ : ()D
    //   358: aload #7
    //   360: instanceof net/minecraft/world/entity/Mob
    //   363: ifeq -> 381
    //   366: aload #7
    //   368: checkcast net/minecraft/world/entity/Mob
    //   371: astore #43
    //   373: aload #43
    //   375: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   378: goto -> 382
    //   381: aconst_null
    //   382: invokevirtual m_20206_ : ()F
    //   385: f2d
    //   386: ldc2_w 0.5
    //   389: dmul
    //   390: dadd
    //   391: dstore #12
    //   393: aload #7
    //   395: instanceof net/minecraft/world/entity/Mob
    //   398: ifeq -> 416
    //   401: aload #7
    //   403: checkcast net/minecraft/world/entity/Mob
    //   406: astore #43
    //   408: aload #43
    //   410: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   413: goto -> 417
    //   416: aconst_null
    //   417: invokevirtual m_20189_ : ()D
    //   420: dstore #14
    //   422: dload #10
    //   424: dload #12
    //   426: dload #14
    //   428: aload #7
    //   430: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   433: aload #7
    //   435: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   438: ldc 'PRESS_Z'
    //   440: iconst_0
    //   441: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   444: aload #7
    //   446: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   449: dstore #22
    //   451: dload #22
    //   453: ldc2_w 4.0
    //   456: dcmpl
    //   457: ifle -> 471
    //   460: aload #7
    //   462: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   465: ldc 'PRESS_Z'
    //   467: iconst_1
    //   468: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   471: aload #7
    //   473: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   476: ldc 'cnt2'
    //   478: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   481: ldc2_w 200.0
    //   484: dcmpl
    //   485: iflt -> 499
    //   488: aload #7
    //   490: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   493: ldc 'PRESS_Z'
    //   495: iconst_0
    //   496: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   499: aload #7
    //   501: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   504: ldc 'PRESS_Z'
    //   506: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   509: ifeq -> 815
    //   512: aload #7
    //   514: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   517: ldc 'cnt1'
    //   519: aload #7
    //   521: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   524: ldc 'cnt1'
    //   526: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   529: ldc2_w 9.0
    //   532: invokestatic min : (DD)D
    //   535: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   538: aload #7
    //   540: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   543: ldc 'free'
    //   545: iconst_1
    //   546: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   549: aload #7
    //   551: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   554: ldc 'x_power'
    //   556: aload #7
    //   558: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   561: getfield f_82479_ : D
    //   564: ldc2_w 3.0
    //   567: dmul
    //   568: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   571: aload #7
    //   573: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   576: ldc 'y_power'
    //   578: aload #7
    //   580: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   583: getfield f_82480_ : D
    //   586: ldc2_w 3.0
    //   589: dmul
    //   590: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   593: aload #7
    //   595: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   598: ldc 'z_power'
    //   600: aload #7
    //   602: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   605: getfield f_82481_ : D
    //   608: ldc2_w 3.0
    //   611: dmul
    //   612: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   615: aload #7
    //   617: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   620: aload #7
    //   622: invokevirtual m_6144_ : ()Z
    //   625: ifeq -> 703
    //   628: aload #7
    //   630: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   633: ldc 'x_power'
    //   635: aload #7
    //   637: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   640: ldc 'x_power'
    //   642: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   645: ldc2_w 0.1
    //   648: dmul
    //   649: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   652: aload #7
    //   654: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   657: ldc 'y_power'
    //   659: aload #7
    //   661: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   664: ldc 'y_power'
    //   666: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   669: ldc2_w 0.1
    //   672: dmul
    //   673: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   676: aload #7
    //   678: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   681: ldc 'z_power'
    //   683: aload #7
    //   685: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   688: ldc 'z_power'
    //   690: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   693: ldc2_w 0.1
    //   696: dmul
    //   697: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   700: goto -> 775
    //   703: aload #7
    //   705: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   708: ldc 'x_power'
    //   710: aload #7
    //   712: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   715: ldc 'x_power'
    //   717: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   720: ldc2_w 0.2
    //   723: dmul
    //   724: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   727: aload #7
    //   729: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   732: ldc 'y_power'
    //   734: aload #7
    //   736: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   739: ldc 'y_power'
    //   741: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   744: ldc2_w 0.2
    //   747: dmul
    //   748: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   751: aload #7
    //   753: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   756: ldc 'z_power'
    //   758: aload #7
    //   760: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   763: ldc 'z_power'
    //   765: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   768: ldc2_w 0.2
    //   771: dmul
    //   772: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   775: aload #7
    //   777: new net/minecraft/world/phys/Vec3
    //   780: dup
    //   781: aload #7
    //   783: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   786: ldc 'x_power'
    //   788: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   791: aload #7
    //   793: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   796: invokevirtual m_7098_ : ()D
    //   799: aload #7
    //   801: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   804: ldc 'z_power'
    //   806: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   809: invokespecial <init> : (DDD)V
    //   812: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   815: aload_0
    //   816: aload #7
    //   818: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   821: aload #7
    //   823: invokevirtual m_146908_ : ()F
    //   826: f2d
    //   827: dstore #18
    //   829: aload #7
    //   831: invokevirtual m_146909_ : ()F
    //   834: f2d
    //   835: dstore #20
    //   837: aload #7
    //   839: astore #42
    //   841: aload #42
    //   843: dload #18
    //   845: d2f
    //   846: invokevirtual m_146922_ : (F)V
    //   849: aload #42
    //   851: fconst_0
    //   852: invokevirtual m_146926_ : (F)V
    //   855: aload #42
    //   857: aload #42
    //   859: invokevirtual m_146908_ : ()F
    //   862: invokevirtual m_5618_ : (F)V
    //   865: aload #42
    //   867: aload #42
    //   869: invokevirtual m_146908_ : ()F
    //   872: invokevirtual m_5616_ : (F)V
    //   875: aload #42
    //   877: aload #42
    //   879: invokevirtual m_146908_ : ()F
    //   882: putfield f_19859_ : F
    //   885: aload #42
    //   887: aload #42
    //   889: invokevirtual m_146909_ : ()F
    //   892: putfield f_19860_ : F
    //   895: aload #42
    //   897: instanceof net/minecraft/world/entity/LivingEntity
    //   900: ifeq -> 930
    //   903: aload #42
    //   905: checkcast net/minecraft/world/entity/LivingEntity
    //   908: astore #43
    //   910: aload #43
    //   912: aload #43
    //   914: invokevirtual m_146908_ : ()F
    //   917: putfield f_20884_ : F
    //   920: aload #43
    //   922: aload #43
    //   924: invokevirtual m_146908_ : ()F
    //   927: putfield f_20886_ : F
    //   930: aload #7
    //   932: invokevirtual m_20185_ : ()D
    //   935: dstore #10
    //   937: aload #7
    //   939: invokevirtual m_20186_ : ()D
    //   942: aload #7
    //   944: invokevirtual m_20206_ : ()F
    //   947: f2d
    //   948: ldc2_w 0.5
    //   951: dmul
    //   952: dadd
    //   953: dstore #12
    //   955: aload #7
    //   957: invokevirtual m_20189_ : ()D
    //   960: dstore #14
    //   962: aload #7
    //   964: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   967: getfield f_82479_ : D
    //   970: dstore #40
    //   972: aload #7
    //   974: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   977: getfield f_82480_ : D
    //   980: dstore #36
    //   982: aload #7
    //   984: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   987: getfield f_82481_ : D
    //   990: dstore #38
    //   992: aload_0
    //   993: ldc2_w 16.0
    //   996: dload #26
    //   998: dmul
    //   999: aload #7
    //   1001: invokevirtual m_146909_ : ()F
    //   1004: f2d
    //   1005: dconst_1
    //   1006: dload #26
    //   1008: dmul
    //   1009: ldc2_w 1.5
    //   1012: dload #26
    //   1014: dmul
    //   1015: ldc2_w 4.0
    //   1018: dload #10
    //   1020: dload #10
    //   1022: dload #40
    //   1024: dload #26
    //   1026: dmul
    //   1027: dsub
    //   1028: dload #12
    //   1030: dload #12
    //   1032: dload #36
    //   1034: dload #26
    //   1036: dmul
    //   1037: dsub
    //   1038: aload #7
    //   1040: invokevirtual m_146908_ : ()F
    //   1043: f2d
    //   1044: dload #14
    //   1046: dload #14
    //   1048: dload #38
    //   1050: dload #26
    //   1052: dmul
    //   1053: dsub
    //   1054: ldc 'minecraft:enchanted_hit'
    //   1056: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   1059: aload_0
    //   1060: dload #26
    //   1062: dconst_1
    //   1063: dmul
    //   1064: ldc2_w 8.0
    //   1067: dload #26
    //   1069: dmul
    //   1070: ldc2_w 22.5
    //   1073: ldc2_w 4.0
    //   1076: dload #10
    //   1078: dload #10
    //   1080: dload #40
    //   1082: dsub
    //   1083: dload #12
    //   1085: dload #12
    //   1087: dload #36
    //   1089: dsub
    //   1090: dload #14
    //   1092: dload #14
    //   1094: dload #38
    //   1096: dsub
    //   1097: ldc 'minecraft:enchanted_hit'
    //   1099: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1102: aload #7
    //   1104: astore #42
    //   1106: aload #42
    //   1108: dload #18
    //   1110: d2f
    //   1111: invokevirtual m_146922_ : (F)V
    //   1114: aload #42
    //   1116: dload #20
    //   1118: d2f
    //   1119: invokevirtual m_146926_ : (F)V
    //   1122: aload #42
    //   1124: aload #42
    //   1126: invokevirtual m_146908_ : ()F
    //   1129: invokevirtual m_5618_ : (F)V
    //   1132: aload #42
    //   1134: aload #42
    //   1136: invokevirtual m_146908_ : ()F
    //   1139: invokevirtual m_5616_ : (F)V
    //   1142: aload #42
    //   1144: aload #42
    //   1146: invokevirtual m_146908_ : ()F
    //   1149: putfield f_19859_ : F
    //   1152: aload #42
    //   1154: aload #42
    //   1156: invokevirtual m_146909_ : ()F
    //   1159: putfield f_19860_ : F
    //   1162: aload #42
    //   1164: instanceof net/minecraft/world/entity/LivingEntity
    //   1167: ifeq -> 1197
    //   1170: aload #42
    //   1172: checkcast net/minecraft/world/entity/LivingEntity
    //   1175: astore #43
    //   1177: aload #43
    //   1179: aload #43
    //   1181: invokevirtual m_146908_ : ()F
    //   1184: putfield f_20884_ : F
    //   1187: aload #43
    //   1189: aload #43
    //   1191: invokevirtual m_146908_ : ()F
    //   1194: putfield f_20886_ : F
    //   1197: goto -> 2441
    //   1200: aload #7
    //   1202: instanceof net/minecraft/world/entity/Mob
    //   1205: ifeq -> 1223
    //   1208: aload #7
    //   1210: checkcast net/minecraft/world/entity/Mob
    //   1213: astore #42
    //   1215: aload #42
    //   1217: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1220: goto -> 1224
    //   1223: aconst_null
    //   1224: instanceof net/minecraft/world/entity/LivingEntity
    //   1227: ifeq -> 1361
    //   1230: aload #7
    //   1232: instanceof net/minecraft/world/entity/Mob
    //   1235: ifeq -> 1253
    //   1238: aload #7
    //   1240: checkcast net/minecraft/world/entity/Mob
    //   1243: astore #43
    //   1245: aload #43
    //   1247: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1250: goto -> 1254
    //   1253: aconst_null
    //   1254: invokevirtual m_20185_ : ()D
    //   1257: dstore #10
    //   1259: aload #7
    //   1261: instanceof net/minecraft/world/entity/Mob
    //   1264: ifeq -> 1282
    //   1267: aload #7
    //   1269: checkcast net/minecraft/world/entity/Mob
    //   1272: astore #44
    //   1274: aload #44
    //   1276: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1279: goto -> 1283
    //   1282: aconst_null
    //   1283: invokevirtual m_20186_ : ()D
    //   1286: aload #7
    //   1288: instanceof net/minecraft/world/entity/Mob
    //   1291: ifeq -> 1309
    //   1294: aload #7
    //   1296: checkcast net/minecraft/world/entity/Mob
    //   1299: astore #43
    //   1301: aload #43
    //   1303: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1306: goto -> 1310
    //   1309: aconst_null
    //   1310: invokevirtual m_20206_ : ()F
    //   1313: f2d
    //   1314: ldc2_w 0.5
    //   1317: dmul
    //   1318: dadd
    //   1319: dstore #12
    //   1321: aload #7
    //   1323: instanceof net/minecraft/world/entity/Mob
    //   1326: ifeq -> 1344
    //   1329: aload #7
    //   1331: checkcast net/minecraft/world/entity/Mob
    //   1334: astore #43
    //   1336: aload #43
    //   1338: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1341: goto -> 1345
    //   1344: aconst_null
    //   1345: invokevirtual m_20189_ : ()D
    //   1348: dstore #14
    //   1350: dload #10
    //   1352: dload #12
    //   1354: dload #14
    //   1356: aload #7
    //   1358: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1361: aload #7
    //   1363: new net/minecraft/world/phys/Vec3
    //   1366: dup
    //   1367: dconst_0
    //   1368: dconst_0
    //   1369: dconst_0
    //   1370: invokespecial <init> : (DDD)V
    //   1373: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1376: aload #7
    //   1378: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1381: ldc_w 'cnt3'
    //   1384: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1387: dconst_1
    //   1388: dcmpg
    //   1389: ifgt -> 1800
    //   1392: aload #7
    //   1394: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1397: ldc_w 'cnt3'
    //   1400: aload #7
    //   1402: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1405: ldc_w 'cnt3'
    //   1408: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1411: dconst_1
    //   1412: dadd
    //   1413: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1416: aload #7
    //   1418: instanceof net/minecraft/world/entity/LivingEntity
    //   1421: ifeq -> 1440
    //   1424: aload #7
    //   1426: checkcast net/minecraft/world/entity/LivingEntity
    //   1429: astore #42
    //   1431: aload #42
    //   1433: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1436: iconst_1
    //   1437: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1440: aload_0
    //   1441: instanceof net/minecraft/world/level/Level
    //   1444: ifeq -> 1555
    //   1447: aload_0
    //   1448: checkcast net/minecraft/world/level/Level
    //   1451: astore #42
    //   1453: aload #42
    //   1455: invokevirtual m_5776_ : ()Z
    //   1458: ifne -> 1511
    //   1461: aload #42
    //   1463: aconst_null
    //   1464: dload_1
    //   1465: dload_3
    //   1466: dload #5
    //   1468: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1471: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1474: new net/minecraft/resources/ResourceLocation
    //   1477: dup
    //   1478: ldc_w 'entity.wither.shoot'
    //   1481: invokespecial <init> : (Ljava/lang/String;)V
    //   1484: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1489: checkcast net/minecraft/sounds/SoundEvent
    //   1492: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1495: dload #26
    //   1497: ldc2_w 0.5
    //   1500: dmul
    //   1501: d2f
    //   1502: ldc_w 0.5
    //   1505: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1508: goto -> 1555
    //   1511: aload #42
    //   1513: dload_1
    //   1514: dload_3
    //   1515: dload #5
    //   1517: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1520: new net/minecraft/resources/ResourceLocation
    //   1523: dup
    //   1524: ldc_w 'entity.wither.shoot'
    //   1527: invokespecial <init> : (Ljava/lang/String;)V
    //   1530: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1535: checkcast net/minecraft/sounds/SoundEvent
    //   1538: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1541: dload #26
    //   1543: ldc2_w 0.5
    //   1546: dmul
    //   1547: d2f
    //   1548: ldc_w 0.5
    //   1551: iconst_0
    //   1552: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1555: aload_0
    //   1556: instanceof net/minecraft/world/level/Level
    //   1559: ifeq -> 1670
    //   1562: aload_0
    //   1563: checkcast net/minecraft/world/level/Level
    //   1566: astore #42
    //   1568: aload #42
    //   1570: invokevirtual m_5776_ : ()Z
    //   1573: ifne -> 1626
    //   1576: aload #42
    //   1578: aconst_null
    //   1579: dload_1
    //   1580: dload_3
    //   1581: dload #5
    //   1583: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1586: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1589: new net/minecraft/resources/ResourceLocation
    //   1592: dup
    //   1593: ldc_w 'entity.generic.explode'
    //   1596: invokespecial <init> : (Ljava/lang/String;)V
    //   1599: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1604: checkcast net/minecraft/sounds/SoundEvent
    //   1607: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1610: dload #26
    //   1612: ldc2_w 0.5
    //   1615: dmul
    //   1616: d2f
    //   1617: ldc_w 0.5
    //   1620: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1623: goto -> 1670
    //   1626: aload #42
    //   1628: dload_1
    //   1629: dload_3
    //   1630: dload #5
    //   1632: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1635: new net/minecraft/resources/ResourceLocation
    //   1638: dup
    //   1639: ldc_w 'entity.generic.explode'
    //   1642: invokespecial <init> : (Ljava/lang/String;)V
    //   1645: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1650: checkcast net/minecraft/sounds/SoundEvent
    //   1653: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1656: dload #26
    //   1658: ldc2_w 0.5
    //   1661: dmul
    //   1662: d2f
    //   1663: ldc_w 0.5
    //   1666: iconst_0
    //   1667: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1670: aload #7
    //   1672: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1675: ldc_w 'cnt3'
    //   1678: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1681: dconst_1
    //   1682: dcmpg
    //   1683: ifgt -> 1800
    //   1686: aload #7
    //   1688: instanceof net/minecraft/world/entity/LivingEntity
    //   1691: ifeq -> 1741
    //   1694: aload #7
    //   1696: checkcast net/minecraft/world/entity/LivingEntity
    //   1699: astore #42
    //   1701: aload #42
    //   1703: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1706: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1709: invokevirtual get : ()Ljava/lang/Object;
    //   1712: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1715: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1718: ifeq -> 1741
    //   1721: aload #42
    //   1723: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1726: invokevirtual get : ()Ljava/lang/Object;
    //   1729: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1732: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1735: ldc2_w -6.0
    //   1738: invokevirtual m_22100_ : (D)V
    //   1741: aload #7
    //   1743: instanceof net/minecraft/world/entity/LivingEntity
    //   1746: ifeq -> 1794
    //   1749: aload #7
    //   1751: checkcast net/minecraft/world/entity/LivingEntity
    //   1754: astore #42
    //   1756: aload #42
    //   1758: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1761: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1764: invokevirtual get : ()Ljava/lang/Object;
    //   1767: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1770: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1773: ifeq -> 1794
    //   1776: aload #42
    //   1778: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1781: invokevirtual get : ()Ljava/lang/Object;
    //   1784: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1787: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1790: dconst_0
    //   1791: invokevirtual m_22100_ : (D)V
    //   1794: aload_0
    //   1795: aload #7
    //   1797: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1800: ldc2_w 6.0
    //   1803: dload #32
    //   1805: dmul
    //   1806: invokestatic round : (D)J
    //   1809: l2d
    //   1810: dstore #28
    //   1812: aload #7
    //   1814: invokevirtual m_146908_ : ()F
    //   1817: ldc_w 90.0
    //   1820: fadd
    //   1821: f2d
    //   1822: invokestatic toRadians : (D)D
    //   1825: dstore #18
    //   1827: aload #7
    //   1829: invokevirtual m_146909_ : ()F
    //   1832: f2d
    //   1833: invokestatic toRadians : (D)D
    //   1836: dstore #20
    //   1838: dconst_0
    //   1839: dstore #22
    //   1841: iconst_0
    //   1842: istore #42
    //   1844: iload #42
    //   1846: dload #28
    //   1848: d2i
    //   1849: if_icmpge -> 2215
    //   1852: dload #22
    //   1854: dstore #34
    //   1856: aload #7
    //   1858: invokevirtual m_20185_ : ()D
    //   1861: dload #18
    //   1863: invokestatic cos : (D)D
    //   1866: dload #20
    //   1868: invokestatic cos : (D)D
    //   1871: dmul
    //   1872: dload #34
    //   1874: dmul
    //   1875: dadd
    //   1876: dstore #10
    //   1878: aload #7
    //   1880: invokevirtual m_20186_ : ()D
    //   1883: aload #7
    //   1885: invokevirtual m_20206_ : ()F
    //   1888: f2d
    //   1889: ldc2_w 0.5
    //   1892: dmul
    //   1893: dadd
    //   1894: dload #20
    //   1896: invokestatic sin : (D)D
    //   1899: ldc2_w -1.0
    //   1902: dmul
    //   1903: dload #34
    //   1905: dmul
    //   1906: dadd
    //   1907: dstore #12
    //   1909: aload #7
    //   1911: invokevirtual m_20189_ : ()D
    //   1914: dload #18
    //   1916: invokestatic sin : (D)D
    //   1919: dload #20
    //   1921: invokestatic cos : (D)D
    //   1924: dmul
    //   1925: dload #34
    //   1927: dmul
    //   1928: dadd
    //   1929: dstore #14
    //   1931: aload_0
    //   1932: instanceof net/minecraft/server/level/ServerLevel
    //   1935: ifeq -> 1987
    //   1938: aload_0
    //   1939: checkcast net/minecraft/server/level/ServerLevel
    //   1942: astore #43
    //   1944: aload #43
    //   1946: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1949: dload #10
    //   1951: dload #12
    //   1953: dload #14
    //   1955: ldc2_w 2.0
    //   1958: dload #26
    //   1960: dmul
    //   1961: d2i
    //   1962: ldc2_w 0.05
    //   1965: dload #26
    //   1967: dmul
    //   1968: ldc2_w 0.05
    //   1971: dload #26
    //   1973: dmul
    //   1974: ldc2_w 0.05
    //   1977: dload #26
    //   1979: dmul
    //   1980: ldc2_w 0.1
    //   1983: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1986: pop
    //   1987: invokestatic random : ()D
    //   1990: ldc2_w 0.2
    //   1993: dcmpg
    //   1994: ifge -> 2051
    //   1997: aload_0
    //   1998: instanceof net/minecraft/server/level/ServerLevel
    //   2001: ifeq -> 2051
    //   2004: aload_0
    //   2005: checkcast net/minecraft/server/level/ServerLevel
    //   2008: astore #43
    //   2010: aload #43
    //   2012: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2015: dload #10
    //   2017: dload #12
    //   2019: dload #14
    //   2021: dconst_1
    //   2022: dload #26
    //   2024: dmul
    //   2025: d2i
    //   2026: ldc2_w 0.1
    //   2029: dload #26
    //   2031: dmul
    //   2032: ldc2_w 0.1
    //   2035: dload #26
    //   2037: dmul
    //   2038: ldc2_w 0.1
    //   2041: dload #26
    //   2043: dmul
    //   2044: ldc2_w 0.15
    //   2047: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2050: pop
    //   2051: aload #7
    //   2053: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2056: ldc_w 'Damage'
    //   2059: ldc2_w 16.0
    //   2062: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2065: aload #7
    //   2067: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2070: ldc_w 'knockback'
    //   2073: ldc2_w 2.0
    //   2076: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2079: aload #7
    //   2081: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2084: ldc_w 'Range'
    //   2087: ldc2_w 4.0
    //   2090: dload #32
    //   2092: dmul
    //   2093: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2096: aload #7
    //   2098: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2101: ldc_w 'effect'
    //   2104: ldc2_w 5.0
    //   2107: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2110: aload #7
    //   2112: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2115: ldc_w 'projectile_type'
    //   2118: ldc2_w 5.0
    //   2121: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2124: aload #7
    //   2126: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2129: ldc_w 'attack'
    //   2132: iconst_1
    //   2133: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2136: aload_0
    //   2137: dload #10
    //   2139: dload #12
    //   2141: dload #14
    //   2143: aload #7
    //   2145: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2148: aload #7
    //   2150: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2153: ldc_w 'BlockDamage'
    //   2156: ldc2_w 0.2
    //   2159: dload #24
    //   2161: ldc2_w 16.0
    //   2164: ddiv
    //   2165: dadd
    //   2166: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2169: aload #7
    //   2171: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2174: ldc_w 'BlockRange'
    //   2177: ldc2_w 0.75
    //   2180: dload #26
    //   2182: dmul
    //   2183: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2186: aload_0
    //   2187: dload #10
    //   2189: dload #12
    //   2191: dload #14
    //   2193: aload #7
    //   2195: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2198: dload #22
    //   2200: ldc2_w 0.5
    //   2203: dload #32
    //   2205: dmul
    //   2206: dadd
    //   2207: dstore #22
    //   2209: iinc #42, 1
    //   2212: goto -> 1844
    //   2215: aload #7
    //   2217: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2220: getfield f_82479_ : D
    //   2223: dstore #40
    //   2225: aload #7
    //   2227: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2230: getfield f_82480_ : D
    //   2233: dstore #36
    //   2235: aload #7
    //   2237: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2240: getfield f_82481_ : D
    //   2243: dstore #38
    //   2245: aload_0
    //   2246: ldc2_w 36.0
    //   2249: dload #26
    //   2251: dmul
    //   2252: aload #7
    //   2254: invokevirtual m_146909_ : ()F
    //   2257: f2d
    //   2258: dconst_0
    //   2259: dload #26
    //   2261: dmul
    //   2262: ldc2_w 0.1
    //   2265: dload #26
    //   2267: dmul
    //   2268: ldc2_w 8.0
    //   2271: dload #10
    //   2273: dload #10
    //   2275: dload #40
    //   2277: dload #26
    //   2279: dmul
    //   2280: dsub
    //   2281: dload #12
    //   2283: dload #12
    //   2285: dload #36
    //   2287: dload #26
    //   2289: dmul
    //   2290: dsub
    //   2291: aload #7
    //   2293: invokevirtual m_146908_ : ()F
    //   2296: f2d
    //   2297: dload #14
    //   2299: dload #14
    //   2301: dload #38
    //   2303: dload #26
    //   2305: dmul
    //   2306: dsub
    //   2307: ldc 'minecraft:enchanted_hit'
    //   2309: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2312: aload #7
    //   2314: invokevirtual m_20185_ : ()D
    //   2317: dstore #10
    //   2319: aload #7
    //   2321: invokevirtual m_20186_ : ()D
    //   2324: aload #7
    //   2326: invokevirtual m_20206_ : ()F
    //   2329: f2d
    //   2330: ldc2_w 0.5
    //   2333: dmul
    //   2334: dadd
    //   2335: dstore #12
    //   2337: aload #7
    //   2339: invokevirtual m_20189_ : ()D
    //   2342: dstore #14
    //   2344: iconst_0
    //   2345: istore #42
    //   2347: iload #42
    //   2349: ldc2_w 12.0
    //   2352: dload #26
    //   2354: dmul
    //   2355: d2i
    //   2356: if_icmpge -> 2412
    //   2359: aload_0
    //   2360: dload #26
    //   2362: ldc2_w 0.5
    //   2365: dmul
    //   2366: dconst_1
    //   2367: dconst_0
    //   2368: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2371: ldc2_w 4.0
    //   2374: ldc2_w 8.0
    //   2377: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2380: dload #10
    //   2382: dload #10
    //   2384: dload #40
    //   2386: dadd
    //   2387: dload #12
    //   2389: dload #12
    //   2391: dload #36
    //   2393: dadd
    //   2394: dload #14
    //   2396: dload #14
    //   2398: dload #38
    //   2400: dadd
    //   2401: ldc 'minecraft:enchanted_hit'
    //   2403: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   2406: iinc #42, 1
    //   2409: goto -> 2347
    //   2412: aload #7
    //   2414: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2417: ldc 'cnt1'
    //   2419: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2422: ldc2_w 20.0
    //   2425: dcmpl
    //   2426: ifle -> 2441
    //   2429: aload #7
    //   2431: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2434: ldc_w 'skill'
    //   2437: dconst_0
    //   2438: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2441: return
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
    //   #43	-> 45
    //   #44	-> 48
    //   #45	-> 51
    //   #46	-> 54
    //   #47	-> 57
    //   #48	-> 60
    //   #49	-> 67
    //   #50	-> 116
    //   #51	-> 123
    //   #52	-> 136
    //   #53	-> 158
    //   #54	-> 180
    //   #55	-> 193
    //   #56	-> 210
    //   #57	-> 236
    //   #58	-> 272
    //   #59	-> 302
    //   #60	-> 331
    //   #61	-> 393
    //   #62	-> 422
    //   #63	-> 433
    //   #64	-> 444
    //   #65	-> 451
    //   #66	-> 460
    //   #69	-> 471
    //   #70	-> 488
    //   #72	-> 499
    //   #73	-> 512
    //   #74	-> 538
    //   #75	-> 549
    //   #76	-> 571
    //   #77	-> 593
    //   #78	-> 615
    //   #79	-> 620
    //   #80	-> 628
    //   #81	-> 652
    //   #82	-> 676
    //   #84	-> 703
    //   #85	-> 727
    //   #86	-> 751
    //   #88	-> 775
    //   #90	-> 815
    //   #92	-> 821
    //   #93	-> 829
    //   #95	-> 837
    //   #96	-> 841
    //   #97	-> 849
    //   #98	-> 855
    //   #99	-> 865
    //   #100	-> 875
    //   #101	-> 885
    //   #102	-> 895
    //   #103	-> 910
    //   #104	-> 920
    //   #107	-> 930
    //   #108	-> 937
    //   #109	-> 955
    //   #110	-> 962
    //   #111	-> 972
    //   #112	-> 982
    //   #113	-> 992
    //   #115	-> 1059
    //   #117	-> 1102
    //   #118	-> 1106
    //   #119	-> 1114
    //   #120	-> 1122
    //   #121	-> 1132
    //   #122	-> 1142
    //   #123	-> 1152
    //   #124	-> 1162
    //   #125	-> 1177
    //   #126	-> 1187
    //   #128	-> 1197
    //   #131	-> 1200
    //   #132	-> 1230
    //   #133	-> 1259
    //   #134	-> 1321
    //   #135	-> 1350
    //   #137	-> 1361
    //   #138	-> 1376
    //   #139	-> 1392
    //   #140	-> 1416
    //   #141	-> 1431
    //   #142	-> 1440
    //   #143	-> 1453
    //   #144	-> 1461
    //   #146	-> 1511
    //   #149	-> 1555
    //   #150	-> 1568
    //   #151	-> 1576
    //   #153	-> 1626
    //   #156	-> 1670
    //   #157	-> 1686
    //   #158	-> 1721
    //   #159	-> 1741
    //   #160	-> 1776
    //   #161	-> 1794
    //   #164	-> 1800
    //   #165	-> 1812
    //   #166	-> 1827
    //   #167	-> 1838
    //   #168	-> 1841
    //   #169	-> 1852
    //   #170	-> 1856
    //   #171	-> 1878
    //   #172	-> 1909
    //   #173	-> 1931
    //   #174	-> 1944
    //   #175	-> 1987
    //   #176	-> 1997
    //   #177	-> 2010
    //   #179	-> 2051
    //   #180	-> 2065
    //   #181	-> 2079
    //   #182	-> 2096
    //   #183	-> 2110
    //   #184	-> 2124
    //   #185	-> 2136
    //   #186	-> 2148
    //   #187	-> 2169
    //   #188	-> 2186
    //   #189	-> 2198
    //   #168	-> 2209
    //   #192	-> 2215
    //   #193	-> 2225
    //   #194	-> 2235
    //   #195	-> 2245
    //   #197	-> 2312
    //   #198	-> 2319
    //   #199	-> 2337
    //   #200	-> 2344
    //   #201	-> 2359
    //   #200	-> 2406
    //   #204	-> 2412
    //   #205	-> 2429
    //   #208	-> 2441
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   82	25	42	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   225	47	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   287	8	42	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   317	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   346	8	44	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   373	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   408	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   910	20	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   841	89	42	_ent	Lnet/minecraft/world/entity/Entity;
    //   1177	20	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1106	91	42	_ent	Lnet/minecraft/world/entity/Entity;
    //   1215	8	42	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1245	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1274	8	44	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1301	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1336	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1431	9	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1453	102	42	_level	Lnet/minecraft/world/level/Level;
    //   1568	102	42	_level	Lnet/minecraft/world/level/Level;
    //   1701	40	42	_livingEntity82	Lnet/minecraft/world/entity/LivingEntity;
    //   1756	38	42	_livingEntity83	Lnet/minecraft/world/entity/LivingEntity;
    //   1944	43	43	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2010	41	43	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1844	371	42	index0	I
    //   2347	65	42	index1	I
    //   0	2442	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2442	1	x	D
    //   0	2442	3	y	D
    //   0	2442	5	z	D
    //   0	2442	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2433	8	logic_a	Z
    //   12	2430	9	player	Z
    //   15	2427	10	x_pos	D
    //   18	2424	12	y_pos	D
    //   21	2421	14	z_pos	D
    //   24	2418	16	HP	D
    //   27	2415	18	yaw	D
    //   30	2412	20	pitch	D
    //   33	2409	22	dis	D
    //   36	2406	24	strength	D
    //   39	2403	26	range	D
    //   42	2400	28	loop_num	D
    //   45	2397	30	CNT6	D
    //   48	2394	32	entity_size	D
    //   51	2391	34	distance	D
    //   54	2388	36	y_power	D
    //   57	2385	38	z_power	D
    //   60	2382	40	x_power	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackTodoBlackFlashProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */