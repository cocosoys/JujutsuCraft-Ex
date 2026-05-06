package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class GetoSpawnCurseRandomProcedure {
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
    //   75: aload #7
    //   77: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   80: ldc 'cnt1'
    //   82: aload #7
    //   84: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   87: ldc 'cnt1'
    //   89: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   92: dconst_1
    //   93: dadd
    //   94: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   97: aload #7
    //   99: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   102: ldc 'friend_num'
    //   104: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   107: dconst_0
    //   108: dcmpl
    //   109: ifne -> 125
    //   112: aload #7
    //   114: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   117: ldc 'friend_num'
    //   119: invokestatic random : ()D
    //   122: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   125: aload #7
    //   127: invokevirtual m_146908_ : ()F
    //   130: f2d
    //   131: dstore #25
    //   133: aload #7
    //   135: invokevirtual m_146909_ : ()F
    //   138: f2d
    //   139: dstore #37
    //   141: aload #7
    //   143: instanceof net/minecraft/world/entity/LivingEntity
    //   146: ifeq -> 182
    //   149: aload #7
    //   151: checkcast net/minecraft/world/entity/LivingEntity
    //   154: astore #47
    //   156: aload #47
    //   158: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   161: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   164: ifeq -> 182
    //   167: aload #47
    //   169: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   172: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   175: invokevirtual m_19564_ : ()I
    //   178: i2d
    //   179: goto -> 183
    //   182: dconst_0
    //   183: dstore #17
    //   185: aload #7
    //   187: instanceof net/minecraft/world/entity/player/Player
    //   190: istore #14
    //   192: aload #7
    //   194: instanceof net/mcreator/jujutsucraft/entity/GetoSuguruEntity
    //   197: istore #12
    //   199: aload #7
    //   201: instanceof net/mcreator/jujutsucraft/entity/KenjakuEntity
    //   204: istore #13
    //   206: aload #7
    //   208: instanceof net/minecraft/world/entity/Mob
    //   211: ifeq -> 229
    //   214: aload #7
    //   216: checkcast net/minecraft/world/entity/Mob
    //   219: astore #47
    //   221: aload #47
    //   223: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   226: goto -> 230
    //   229: aconst_null
    //   230: instanceof net/minecraft/world/entity/LivingEntity
    //   233: istore #10
    //   235: iload #10
    //   237: ifeq -> 342
    //   240: aload #7
    //   242: instanceof net/minecraft/world/entity/Mob
    //   245: ifeq -> 263
    //   248: aload #7
    //   250: checkcast net/minecraft/world/entity/Mob
    //   253: astore #48
    //   255: aload #48
    //   257: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   260: goto -> 264
    //   263: aconst_null
    //   264: astore #49
    //   266: aload #49
    //   268: instanceof net/minecraft/world/entity/LivingEntity
    //   271: ifeq -> 306
    //   274: aload #49
    //   276: checkcast net/minecraft/world/entity/LivingEntity
    //   279: astore #47
    //   281: aload #47
    //   283: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   286: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   289: ifeq -> 306
    //   292: aload #47
    //   294: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   297: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   300: invokevirtual m_19564_ : ()I
    //   303: goto -> 307
    //   306: iconst_0
    //   307: i2d
    //   308: dload #17
    //   310: ldc2_w 0.5
    //   313: dmul
    //   314: dcmpl
    //   315: ifge -> 335
    //   318: aload #7
    //   320: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   323: ldc 'cnt_target'
    //   325: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   328: ldc2_w 400.0
    //   331: dcmpl
    //   332: ifle -> 339
    //   335: iconst_1
    //   336: goto -> 340
    //   339: iconst_0
    //   340: istore #11
    //   342: aload #7
    //   344: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   347: ldc 'cnt2'
    //   349: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   352: dconst_0
    //   353: dcmpl
    //   354: ifne -> 2768
    //   357: aload #7
    //   359: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   362: ldc 'cnt2'
    //   364: dconst_1
    //   365: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   368: aload #7
    //   370: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   373: ldc 'skill'
    //   375: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   378: ldc2_w 1815.0
    //   381: dcmpl
    //   382: ifne -> 433
    //   385: aload #7
    //   387: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   390: ldc 'grade03'
    //   392: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   395: dconst_0
    //   396: dcmpl
    //   397: iflt -> 2833
    //   400: aload #7
    //   402: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   405: ldc 'grade03'
    //   407: ldc2_w -1.0
    //   410: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   413: dconst_0
    //   414: dstore #29
    //   416: ldc2_w 3.0
    //   419: dstore #19
    //   421: dconst_1
    //   422: dstore #15
    //   424: dconst_1
    //   425: dstore #27
    //   427: dconst_0
    //   428: dstore #31
    //   430: goto -> 2833
    //   433: new net/minecraft/world/phys/Vec3
    //   436: dup
    //   437: dload_1
    //   438: dload_3
    //   439: dload #5
    //   441: invokespecial <init> : (DDD)V
    //   444: astore #47
    //   446: aload_0
    //   447: ldc net/minecraft/world/entity/Entity
    //   449: new net/minecraft/world/phys/AABB
    //   452: dup
    //   453: aload #47
    //   455: aload #47
    //   457: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   460: ldc2_w 64.0
    //   463: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   466: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   471: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   476: astore #48
    //   478: aload #48
    //   480: invokeinterface iterator : ()Ljava/util/Iterator;
    //   485: astore #49
    //   487: aload #49
    //   489: invokeinterface hasNext : ()Z
    //   494: ifeq -> 643
    //   497: aload #49
    //   499: invokeinterface next : ()Ljava/lang/Object;
    //   504: checkcast net/minecraft/world/entity/Entity
    //   507: astore #50
    //   509: aload #7
    //   511: aload #50
    //   513: if_acmpeq -> 640
    //   516: aload #50
    //   518: instanceof net/mcreator/jujutsucraft/entity/RikaEntity
    //   521: ifne -> 487
    //   524: aload #50
    //   526: instanceof net/mcreator/jujutsucraft/entity/Rika2Entity
    //   529: ifeq -> 535
    //   532: goto -> 487
    //   535: aload #50
    //   537: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   540: ldc 'CursedSpirit'
    //   542: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   545: ifeq -> 640
    //   548: aload #7
    //   550: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   553: ldc 'friend_num'
    //   555: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   558: aload #50
    //   560: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   563: ldc 'friend_num_worker'
    //   565: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   568: dcmpl
    //   569: ifne -> 640
    //   572: aload #50
    //   574: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   577: ldc 'OWNER_UUID'
    //   579: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   582: aload #7
    //   584: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   587: invokevirtual equals : (Ljava/lang/Object;)Z
    //   590: ifeq -> 640
    //   593: dload #43
    //   595: aload #50
    //   597: instanceof net/minecraft/world/entity/LivingEntity
    //   600: ifeq -> 635
    //   603: aload #50
    //   605: checkcast net/minecraft/world/entity/LivingEntity
    //   608: astore #51
    //   610: aload #51
    //   612: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   615: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   618: ifeq -> 635
    //   621: aload #51
    //   623: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   626: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   629: invokevirtual m_19564_ : ()I
    //   632: goto -> 636
    //   635: iconst_0
    //   636: i2d
    //   637: dadd
    //   638: dstore #43
    //   640: goto -> 487
    //   643: dconst_1
    //   644: dstore #31
    //   646: iconst_0
    //   647: istore #8
    //   649: iconst_0
    //   650: istore #9
    //   652: dconst_0
    //   653: dstore #33
    //   655: iconst_0
    //   656: istore #47
    //   658: iload #47
    //   660: bipush #10
    //   662: if_icmpge -> 768
    //   665: dload #33
    //   667: dconst_1
    //   668: dadd
    //   669: dstore #33
    //   671: dload #33
    //   673: ldc2_w 9.0
    //   676: dcmpg
    //   677: ifgt -> 768
    //   680: aload #7
    //   682: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   685: dload #33
    //   687: invokestatic round : (D)J
    //   690: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   695: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   698: dconst_0
    //   699: dcmpl
    //   700: iflt -> 762
    //   703: iload #12
    //   705: ifeq -> 720
    //   708: dload #33
    //   710: ldc2_w 6.0
    //   713: dcmpl
    //   714: ifne -> 756
    //   717: goto -> 762
    //   720: dload #33
    //   722: ldc2_w 3.0
    //   725: dcmpl
    //   726: ifeq -> 762
    //   729: dload #33
    //   731: ldc2_w 9.0
    //   734: dcmpl
    //   735: ifne -> 741
    //   738: goto -> 762
    //   741: iload #13
    //   743: ifeq -> 756
    //   746: dload #33
    //   748: dconst_1
    //   749: dcmpl
    //   750: ifne -> 756
    //   753: goto -> 762
    //   756: iconst_1
    //   757: istore #9
    //   759: goto -> 768
    //   762: iinc #47, 1
    //   765: goto -> 658
    //   768: iload #12
    //   770: ifne -> 903
    //   773: ldc2_w 2.0
    //   776: dstore #33
    //   778: iconst_0
    //   779: istore #47
    //   781: iload #47
    //   783: bipush #10
    //   785: if_icmpge -> 903
    //   788: dload #33
    //   790: dconst_1
    //   791: dadd
    //   792: dstore #33
    //   794: dload #33
    //   796: ldc2_w 8.0
    //   799: dcmpg
    //   800: ifgt -> 903
    //   803: aload #7
    //   805: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   808: dload #33
    //   810: invokestatic round : (D)J
    //   813: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   818: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   821: dconst_0
    //   822: dcmpl
    //   823: iflt -> 897
    //   826: iload #13
    //   828: ifeq -> 852
    //   831: dload #33
    //   833: ldc2_w 3.0
    //   836: dcmpl
    //   837: ifeq -> 897
    //   840: dload #33
    //   842: ldc2_w 8.0
    //   845: dcmpl
    //   846: ifne -> 891
    //   849: goto -> 897
    //   852: dload #33
    //   854: ldc2_w 4.0
    //   857: dcmpl
    //   858: ifeq -> 897
    //   861: dload #33
    //   863: ldc2_w 5.0
    //   866: dcmpl
    //   867: ifeq -> 897
    //   870: dload #33
    //   872: ldc2_w 6.0
    //   875: dcmpl
    //   876: ifeq -> 897
    //   879: dload #33
    //   881: ldc2_w 7.0
    //   884: dcmpl
    //   885: ifne -> 891
    //   888: goto -> 897
    //   891: iconst_1
    //   892: istore #8
    //   894: goto -> 903
    //   897: iinc #47, 1
    //   900: goto -> 781
    //   903: invokestatic random : ()D
    //   906: ldc2_w 0.2
    //   909: dcmpg
    //   910: iflt -> 918
    //   913: iload #11
    //   915: ifeq -> 1045
    //   918: iload #9
    //   920: ifeq -> 1045
    //   923: aload #7
    //   925: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   928: ldc 'num_grade1'
    //   930: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   933: dconst_0
    //   934: dcmpl
    //   935: ifeq -> 963
    //   938: invokestatic random : ()D
    //   941: ldc2_w 0.5
    //   944: aload #7
    //   946: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   949: ldc 'num_grade1'
    //   951: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   954: ldc2_w 0.2
    //   957: dmul
    //   958: dadd
    //   959: dcmpl
    //   960: ifle -> 1045
    //   963: dload #43
    //   965: aload #7
    //   967: instanceof net/minecraft/world/entity/Mob
    //   970: ifeq -> 988
    //   973: aload #7
    //   975: checkcast net/minecraft/world/entity/Mob
    //   978: astore #47
    //   980: aload #47
    //   982: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   985: goto -> 989
    //   988: aconst_null
    //   989: astore #51
    //   991: aload #51
    //   993: instanceof net/minecraft/world/entity/LivingEntity
    //   996: ifeq -> 1031
    //   999: aload #51
    //   1001: checkcast net/minecraft/world/entity/LivingEntity
    //   1004: astore #48
    //   1006: aload #48
    //   1008: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1011: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1014: ifeq -> 1031
    //   1017: aload #48
    //   1019: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1022: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1025: invokevirtual m_19564_ : ()I
    //   1028: goto -> 1032
    //   1031: iconst_0
    //   1032: iconst_1
    //   1033: imul
    //   1034: i2d
    //   1035: dcmpg
    //   1036: ifge -> 1045
    //   1039: dconst_1
    //   1040: dstore #29
    //   1042: goto -> 1210
    //   1045: invokestatic random : ()D
    //   1048: ldc2_w 0.1
    //   1051: dcmpg
    //   1052: iflt -> 1060
    //   1055: iload #11
    //   1057: ifeq -> 1187
    //   1060: iload #8
    //   1062: ifeq -> 1187
    //   1065: aload #7
    //   1067: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1070: ldc 'num_grade0'
    //   1072: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1075: dconst_0
    //   1076: dcmpl
    //   1077: ifeq -> 1105
    //   1080: invokestatic random : ()D
    //   1083: ldc2_w 0.5
    //   1086: aload #7
    //   1088: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1091: ldc 'num_grade0'
    //   1093: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1096: ldc2_w 0.2
    //   1099: dmul
    //   1100: dadd
    //   1101: dcmpl
    //   1102: ifle -> 1187
    //   1105: dload #43
    //   1107: aload #7
    //   1109: instanceof net/minecraft/world/entity/Mob
    //   1112: ifeq -> 1130
    //   1115: aload #7
    //   1117: checkcast net/minecraft/world/entity/Mob
    //   1120: astore #49
    //   1122: aload #49
    //   1124: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1127: goto -> 1131
    //   1130: aconst_null
    //   1131: astore #51
    //   1133: aload #51
    //   1135: instanceof net/minecraft/world/entity/LivingEntity
    //   1138: ifeq -> 1173
    //   1141: aload #51
    //   1143: checkcast net/minecraft/world/entity/LivingEntity
    //   1146: astore #50
    //   1148: aload #50
    //   1150: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1153: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1156: ifeq -> 1173
    //   1159: aload #50
    //   1161: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1164: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1167: invokevirtual m_19564_ : ()I
    //   1170: goto -> 1174
    //   1173: iconst_0
    //   1174: iconst_1
    //   1175: imul
    //   1176: i2d
    //   1177: dcmpg
    //   1178: ifge -> 1187
    //   1181: dconst_0
    //   1182: dstore #29
    //   1184: goto -> 1210
    //   1187: invokestatic random : ()D
    //   1190: ldc2_w 0.3
    //   1193: dcmpg
    //   1194: ifge -> 1205
    //   1197: ldc2_w 2.0
    //   1200: dstore #29
    //   1202: goto -> 1210
    //   1205: ldc2_w 3.0
    //   1208: dstore #29
    //   1210: dload #29
    //   1212: ldc2_w 3.0
    //   1215: dcmpl
    //   1216: ifne -> 1437
    //   1219: iconst_0
    //   1220: istore #47
    //   1222: iload #47
    //   1224: sipush #256
    //   1227: if_icmpge -> 1434
    //   1230: invokestatic random : ()D
    //   1233: ldc2_w 22.0
    //   1236: dmul
    //   1237: invokestatic ceil : (D)D
    //   1240: dstore #19
    //   1242: dload #19
    //   1244: ldc2_w 4.0
    //   1247: dcmpl
    //   1248: ifne -> 1264
    //   1251: ldc2_w 6.0
    //   1254: dstore #15
    //   1256: ldc2_w 2.0
    //   1259: dstore #27
    //   1261: goto -> 1434
    //   1264: dload #19
    //   1266: ldc2_w 6.0
    //   1269: dcmpl
    //   1270: ifeq -> 1300
    //   1273: dload #19
    //   1275: ldc2_w 14.0
    //   1278: dcmpl
    //   1279: ifeq -> 1300
    //   1282: dload #19
    //   1284: ldc2_w 15.0
    //   1287: dcmpl
    //   1288: ifeq -> 1300
    //   1291: dload #19
    //   1293: ldc2_w 17.0
    //   1296: dcmpl
    //   1297: ifne -> 1316
    //   1300: ldc2_w 2.0
    //   1303: dstore #15
    //   1305: dconst_0
    //   1306: dstore #27
    //   1308: ldc2_w 8.0
    //   1311: dstore #31
    //   1313: goto -> 1434
    //   1316: dload #19
    //   1318: ldc2_w 8.0
    //   1321: dcmpl
    //   1322: ifeq -> 1352
    //   1325: dload #19
    //   1327: ldc2_w 10.0
    //   1330: dcmpl
    //   1331: ifeq -> 1352
    //   1334: dload #19
    //   1336: ldc2_w 13.0
    //   1339: dcmpl
    //   1340: ifeq -> 1352
    //   1343: dload #19
    //   1345: ldc2_w 22.0
    //   1348: dcmpl
    //   1349: ifne -> 1363
    //   1352: ldc2_w 2.0
    //   1355: dstore #15
    //   1357: dconst_0
    //   1358: dstore #27
    //   1360: goto -> 1434
    //   1363: dload #19
    //   1365: ldc2_w 11.0
    //   1368: dcmpl
    //   1369: ifeq -> 1381
    //   1372: dload #19
    //   1374: ldc2_w 12.0
    //   1377: dcmpl
    //   1378: ifne -> 1390
    //   1381: dconst_1
    //   1382: dstore #15
    //   1384: dconst_0
    //   1385: dstore #27
    //   1387: goto -> 1434
    //   1390: dload #19
    //   1392: ldc2_w 9.0
    //   1395: dcmpl
    //   1396: ifeq -> 1417
    //   1399: dload #19
    //   1401: ldc2_w 13.0
    //   1404: dcmpl
    //   1405: ifeq -> 1417
    //   1408: dload #19
    //   1410: ldc2_w 18.0
    //   1413: dcmpl
    //   1414: ifne -> 1428
    //   1417: ldc2_w 8.0
    //   1420: dstore #15
    //   1422: dconst_0
    //   1423: dstore #27
    //   1425: goto -> 1434
    //   1428: iinc #47, 1
    //   1431: goto -> 1222
    //   1434: goto -> 2700
    //   1437: dload #29
    //   1439: ldc2_w 2.0
    //   1442: dcmpl
    //   1443: ifne -> 1773
    //   1446: iconst_0
    //   1447: istore #47
    //   1449: iload #47
    //   1451: sipush #256
    //   1454: if_icmpge -> 1770
    //   1457: invokestatic random : ()D
    //   1460: ldc2_w 17.0
    //   1463: dmul
    //   1464: invokestatic ceil : (D)D
    //   1467: dstore #19
    //   1469: dload #19
    //   1471: dconst_1
    //   1472: dcmpl
    //   1473: ifne -> 1485
    //   1476: dconst_1
    //   1477: dstore #15
    //   1479: dconst_0
    //   1480: dstore #27
    //   1482: goto -> 1770
    //   1485: dload #19
    //   1487: ldc2_w 2.0
    //   1490: dcmpl
    //   1491: ifne -> 1497
    //   1494: goto -> 1764
    //   1497: dload #19
    //   1499: ldc2_w 3.0
    //   1502: dcmpl
    //   1503: ifne -> 1515
    //   1506: dconst_1
    //   1507: dstore #15
    //   1509: dconst_0
    //   1510: dstore #27
    //   1512: goto -> 1770
    //   1515: dload #19
    //   1517: ldc2_w 4.0
    //   1520: dcmpl
    //   1521: ifne -> 1540
    //   1524: iload #13
    //   1526: ifeq -> 1540
    //   1529: ldc2_w 2.0
    //   1532: dstore #15
    //   1534: dconst_0
    //   1535: dstore #27
    //   1537: goto -> 1770
    //   1540: dload #19
    //   1542: ldc2_w 5.0
    //   1545: dcmpl
    //   1546: ifne -> 1558
    //   1549: dconst_1
    //   1550: dstore #15
    //   1552: dconst_0
    //   1553: dstore #27
    //   1555: goto -> 1770
    //   1558: dload #19
    //   1560: ldc2_w 6.0
    //   1563: dcmpl
    //   1564: ifne -> 1576
    //   1567: dconst_1
    //   1568: dstore #15
    //   1570: dconst_0
    //   1571: dstore #27
    //   1573: goto -> 1770
    //   1576: dload #19
    //   1578: ldc2_w 7.0
    //   1581: dcmpl
    //   1582: ifne -> 1588
    //   1585: goto -> 1764
    //   1588: dload #19
    //   1590: ldc2_w 8.0
    //   1593: dcmpl
    //   1594: ifne -> 1606
    //   1597: dconst_1
    //   1598: dstore #15
    //   1600: dconst_0
    //   1601: dstore #27
    //   1603: goto -> 1770
    //   1606: dload #19
    //   1608: ldc2_w 9.0
    //   1611: dcmpl
    //   1612: ifne -> 1624
    //   1615: dconst_1
    //   1616: dstore #15
    //   1618: dconst_0
    //   1619: dstore #27
    //   1621: goto -> 1770
    //   1624: dload #19
    //   1626: ldc2_w 10.0
    //   1629: dcmpl
    //   1630: ifne -> 1644
    //   1633: ldc2_w 2.0
    //   1636: dstore #15
    //   1638: dconst_0
    //   1639: dstore #27
    //   1641: goto -> 1770
    //   1644: dload #19
    //   1646: ldc2_w 11.0
    //   1649: dcmpl
    //   1650: ifne -> 1662
    //   1653: dconst_1
    //   1654: dstore #15
    //   1656: dconst_0
    //   1657: dstore #27
    //   1659: goto -> 1770
    //   1662: dload #19
    //   1664: ldc2_w 12.0
    //   1667: dcmpl
    //   1668: ifne -> 1680
    //   1671: dconst_1
    //   1672: dstore #15
    //   1674: dconst_0
    //   1675: dstore #27
    //   1677: goto -> 1770
    //   1680: dload #19
    //   1682: ldc2_w 13.0
    //   1685: dcmpl
    //   1686: ifne -> 1698
    //   1689: dconst_1
    //   1690: dstore #15
    //   1692: dconst_0
    //   1693: dstore #27
    //   1695: goto -> 1770
    //   1698: dload #19
    //   1700: ldc2_w 14.0
    //   1703: dcmpl
    //   1704: ifne -> 1716
    //   1707: dconst_1
    //   1708: dstore #15
    //   1710: dconst_0
    //   1711: dstore #27
    //   1713: goto -> 1770
    //   1716: dload #19
    //   1718: ldc2_w 15.0
    //   1721: dcmpl
    //   1722: ifne -> 1728
    //   1725: goto -> 1764
    //   1728: dload #19
    //   1730: ldc2_w 16.0
    //   1733: dcmpl
    //   1734: ifne -> 1746
    //   1737: dconst_1
    //   1738: dstore #15
    //   1740: dconst_0
    //   1741: dstore #27
    //   1743: goto -> 1770
    //   1746: dload #19
    //   1748: ldc2_w 17.0
    //   1751: dcmpl
    //   1752: ifne -> 1764
    //   1755: dconst_1
    //   1756: dstore #15
    //   1758: dconst_0
    //   1759: dstore #27
    //   1761: goto -> 1770
    //   1764: iinc #47, 1
    //   1767: goto -> 1449
    //   1770: goto -> 2700
    //   1773: dload #29
    //   1775: dconst_1
    //   1776: dcmpl
    //   1777: ifne -> 2256
    //   1780: iconst_0
    //   1781: istore #47
    //   1783: iload #47
    //   1785: sipush #256
    //   1788: if_icmpge -> 2253
    //   1791: invokestatic random : ()D
    //   1794: ldc2_w 9.0
    //   1797: dmul
    //   1798: invokestatic ceil : (D)D
    //   1801: invokestatic round : (D)J
    //   1804: l2d
    //   1805: dstore #19
    //   1807: dload #19
    //   1809: dconst_1
    //   1810: dcmpl
    //   1811: ifne -> 1853
    //   1814: aload #7
    //   1816: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1819: ldc_w 'grade11'
    //   1822: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1825: dconst_0
    //   1826: dcmpl
    //   1827: iflt -> 1853
    //   1830: dconst_1
    //   1831: dstore #15
    //   1833: dconst_0
    //   1834: dstore #27
    //   1836: aload #7
    //   1838: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1841: ldc_w 'grade11'
    //   1844: ldc2_w -1.0
    //   1847: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1850: goto -> 2253
    //   1853: dload #19
    //   1855: ldc2_w 2.0
    //   1858: dcmpl
    //   1859: ifne -> 1901
    //   1862: aload #7
    //   1864: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1867: ldc_w 'grade12'
    //   1870: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1873: dconst_0
    //   1874: dcmpl
    //   1875: iflt -> 1901
    //   1878: dconst_1
    //   1879: dstore #15
    //   1881: dconst_1
    //   1882: dstore #27
    //   1884: aload #7
    //   1886: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1889: ldc_w 'grade12'
    //   1892: ldc2_w -1.0
    //   1895: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1898: goto -> 2253
    //   1901: dload #19
    //   1903: ldc2_w 3.0
    //   1906: dcmpl
    //   1907: ifne -> 1954
    //   1910: aload #7
    //   1912: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1915: ldc_w 'grade13'
    //   1918: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1921: dconst_0
    //   1922: dcmpl
    //   1923: iflt -> 1954
    //   1926: iload #12
    //   1928: ifeq -> 1954
    //   1931: dconst_1
    //   1932: dstore #15
    //   1934: dconst_1
    //   1935: dstore #27
    //   1937: aload #7
    //   1939: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1942: ldc_w 'grade13'
    //   1945: ldc2_w -1.0
    //   1948: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1951: goto -> 2253
    //   1954: dload #19
    //   1956: ldc2_w 4.0
    //   1959: dcmpl
    //   1960: ifne -> 2002
    //   1963: aload #7
    //   1965: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1968: ldc_w 'grade14'
    //   1971: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1974: dconst_0
    //   1975: dcmpl
    //   1976: iflt -> 2002
    //   1979: dconst_1
    //   1980: dstore #15
    //   1982: dconst_1
    //   1983: dstore #27
    //   1985: aload #7
    //   1987: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1990: ldc_w 'grade14'
    //   1993: ldc2_w -1.0
    //   1996: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1999: goto -> 2253
    //   2002: dload #19
    //   2004: ldc2_w 5.0
    //   2007: dcmpl
    //   2008: ifne -> 2050
    //   2011: aload #7
    //   2013: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2016: ldc_w 'grade15'
    //   2019: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2022: dconst_0
    //   2023: dcmpl
    //   2024: iflt -> 2050
    //   2027: dconst_1
    //   2028: dstore #15
    //   2030: dconst_1
    //   2031: dstore #27
    //   2033: aload #7
    //   2035: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2038: ldc_w 'grade15'
    //   2041: ldc2_w -1.0
    //   2044: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2047: goto -> 2253
    //   2050: dload #19
    //   2052: ldc2_w 6.0
    //   2055: dcmpl
    //   2056: ifne -> 2098
    //   2059: aload #7
    //   2061: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2064: ldc_w 'grade16'
    //   2067: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2070: dconst_0
    //   2071: dcmpl
    //   2072: iflt -> 2098
    //   2075: dconst_1
    //   2076: dstore #15
    //   2078: dconst_1
    //   2079: dstore #27
    //   2081: aload #7
    //   2083: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2086: ldc_w 'grade16'
    //   2089: ldc2_w -1.0
    //   2092: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2095: goto -> 2253
    //   2098: dload #19
    //   2100: ldc2_w 7.0
    //   2103: dcmpl
    //   2104: ifne -> 2146
    //   2107: aload #7
    //   2109: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2112: ldc_w 'grade17'
    //   2115: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2118: dconst_0
    //   2119: dcmpl
    //   2120: iflt -> 2146
    //   2123: dconst_1
    //   2124: dstore #15
    //   2126: dconst_1
    //   2127: dstore #27
    //   2129: aload #7
    //   2131: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2134: ldc_w 'grade17'
    //   2137: ldc2_w -1.0
    //   2140: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2143: goto -> 2253
    //   2146: dload #19
    //   2148: ldc2_w 8.0
    //   2151: dcmpl
    //   2152: ifne -> 2194
    //   2155: aload #7
    //   2157: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2160: ldc_w 'grade18'
    //   2163: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2166: dconst_0
    //   2167: dcmpl
    //   2168: iflt -> 2194
    //   2171: dconst_1
    //   2172: dstore #15
    //   2174: dconst_1
    //   2175: dstore #27
    //   2177: aload #7
    //   2179: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2182: ldc_w 'grade18'
    //   2185: ldc2_w -1.0
    //   2188: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2191: goto -> 2253
    //   2194: dload #19
    //   2196: ldc2_w 9.0
    //   2199: dcmpl
    //   2200: ifne -> 2247
    //   2203: aload #7
    //   2205: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2208: ldc_w 'grade19'
    //   2211: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2214: dconst_0
    //   2215: dcmpl
    //   2216: iflt -> 2247
    //   2219: iload #12
    //   2221: ifeq -> 2247
    //   2224: dconst_1
    //   2225: dstore #15
    //   2227: dconst_1
    //   2228: dstore #27
    //   2230: aload #7
    //   2232: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2235: ldc_w 'grade19'
    //   2238: ldc2_w -1.0
    //   2241: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2244: goto -> 2253
    //   2247: iinc #47, 1
    //   2250: goto -> 1783
    //   2253: goto -> 2700
    //   2256: dload #29
    //   2258: dconst_0
    //   2259: dcmpl
    //   2260: ifne -> 2700
    //   2263: iconst_0
    //   2264: istore #47
    //   2266: iload #47
    //   2268: sipush #256
    //   2271: if_icmpge -> 2700
    //   2274: invokestatic random : ()D
    //   2277: ldc2_w 9.0
    //   2280: dmul
    //   2281: invokestatic ceil : (D)D
    //   2284: invokestatic round : (D)J
    //   2287: l2d
    //   2288: dstore #19
    //   2290: dload #19
    //   2292: dconst_1
    //   2293: dcmpl
    //   2294: ifeq -> 2694
    //   2297: dload #19
    //   2299: ldc2_w 2.0
    //   2302: dcmpl
    //   2303: ifeq -> 2694
    //   2306: dload #19
    //   2308: ldc2_w 9.0
    //   2311: dcmpl
    //   2312: ifne -> 2318
    //   2315: goto -> 2694
    //   2318: dload #19
    //   2320: ldc2_w 3.0
    //   2323: dcmpl
    //   2324: ifne -> 2429
    //   2327: aload #7
    //   2329: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2332: ldc 'grade03'
    //   2334: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2337: dconst_0
    //   2338: dcmpl
    //   2339: iflt -> 2429
    //   2342: iload #13
    //   2344: ifne -> 2429
    //   2347: aload #7
    //   2349: instanceof net/minecraft/world/entity/Mob
    //   2352: ifeq -> 2370
    //   2355: aload #7
    //   2357: checkcast net/minecraft/world/entity/Mob
    //   2360: astore #48
    //   2362: aload #48
    //   2364: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2367: goto -> 2371
    //   2370: aconst_null
    //   2371: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaEntity
    //   2374: ifne -> 2429
    //   2377: aload #7
    //   2379: instanceof net/minecraft/world/entity/Mob
    //   2382: ifeq -> 2400
    //   2385: aload #7
    //   2387: checkcast net/minecraft/world/entity/Mob
    //   2390: astore #49
    //   2392: aload #49
    //   2394: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2397: goto -> 2401
    //   2400: aconst_null
    //   2401: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaCullingGameEntity
    //   2404: ifne -> 2429
    //   2407: dconst_1
    //   2408: dstore #15
    //   2410: dconst_1
    //   2411: dstore #27
    //   2413: aload #7
    //   2415: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2418: ldc 'grade03'
    //   2420: ldc2_w -1.0
    //   2423: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2426: goto -> 2700
    //   2429: dload #19
    //   2431: ldc2_w 4.0
    //   2434: dcmpl
    //   2435: ifne -> 2482
    //   2438: aload #7
    //   2440: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2443: ldc_w 'grade04'
    //   2446: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2449: dconst_0
    //   2450: dcmpl
    //   2451: iflt -> 2482
    //   2454: iload #13
    //   2456: ifeq -> 2482
    //   2459: dconst_1
    //   2460: dstore #15
    //   2462: dconst_1
    //   2463: dstore #27
    //   2465: aload #7
    //   2467: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2470: ldc_w 'grade04'
    //   2473: ldc2_w -1.0
    //   2476: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2479: goto -> 2700
    //   2482: dload #19
    //   2484: ldc2_w 5.0
    //   2487: dcmpl
    //   2488: ifne -> 2535
    //   2491: aload #7
    //   2493: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2496: ldc_w 'grade05'
    //   2499: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2502: dconst_0
    //   2503: dcmpl
    //   2504: iflt -> 2535
    //   2507: iload #13
    //   2509: ifeq -> 2535
    //   2512: dconst_1
    //   2513: dstore #15
    //   2515: dconst_1
    //   2516: dstore #27
    //   2518: aload #7
    //   2520: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2523: ldc_w 'grade05'
    //   2526: ldc2_w -1.0
    //   2529: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2532: goto -> 2700
    //   2535: dload #19
    //   2537: ldc2_w 6.0
    //   2540: dcmpl
    //   2541: ifne -> 2588
    //   2544: aload #7
    //   2546: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2549: ldc_w 'grade06'
    //   2552: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2555: dconst_0
    //   2556: dcmpl
    //   2557: iflt -> 2588
    //   2560: iload #13
    //   2562: ifeq -> 2588
    //   2565: dconst_1
    //   2566: dstore #15
    //   2568: dconst_1
    //   2569: dstore #27
    //   2571: aload #7
    //   2573: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2576: ldc_w 'grade06'
    //   2579: ldc2_w -1.0
    //   2582: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2585: goto -> 2700
    //   2588: dload #19
    //   2590: ldc2_w 7.0
    //   2593: dcmpl
    //   2594: ifne -> 2641
    //   2597: aload #7
    //   2599: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2602: ldc_w 'grade07'
    //   2605: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2608: dconst_0
    //   2609: dcmpl
    //   2610: iflt -> 2641
    //   2613: iload #13
    //   2615: ifeq -> 2641
    //   2618: dconst_1
    //   2619: dstore #15
    //   2621: dconst_1
    //   2622: dstore #27
    //   2624: aload #7
    //   2626: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2629: ldc_w 'grade07'
    //   2632: ldc2_w -1.0
    //   2635: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2638: goto -> 2700
    //   2641: dload #19
    //   2643: ldc2_w 8.0
    //   2646: dcmpl
    //   2647: ifne -> 2694
    //   2650: aload #7
    //   2652: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2655: ldc_w 'grade08'
    //   2658: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2661: dconst_0
    //   2662: dcmpl
    //   2663: iflt -> 2694
    //   2666: iload #13
    //   2668: ifne -> 2694
    //   2671: dconst_1
    //   2672: dstore #15
    //   2674: dconst_1
    //   2675: dstore #27
    //   2677: aload #7
    //   2679: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2682: ldc_w 'grade08'
    //   2685: ldc2_w -1.0
    //   2688: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2691: goto -> 2700
    //   2694: iinc #47, 1
    //   2697: goto -> 2266
    //   2700: aload #7
    //   2702: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2705: ldc_w 'cnt3'
    //   2708: dload #29
    //   2710: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2713: aload #7
    //   2715: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2718: ldc_w 'cnt4'
    //   2721: dload #19
    //   2723: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2726: aload #7
    //   2728: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2731: ldc_w 'cnt5'
    //   2734: dload #15
    //   2736: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2739: aload #7
    //   2741: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2744: ldc_w 'cnt7'
    //   2747: dload #27
    //   2749: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2752: aload #7
    //   2754: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2757: ldc_w 'cnt8'
    //   2760: dload #31
    //   2762: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2765: goto -> 2833
    //   2768: aload #7
    //   2770: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2773: ldc_w 'cnt3'
    //   2776: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2779: dstore #29
    //   2781: aload #7
    //   2783: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2786: ldc_w 'cnt4'
    //   2789: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2792: dstore #19
    //   2794: aload #7
    //   2796: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2799: ldc_w 'cnt5'
    //   2802: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2805: dstore #15
    //   2807: aload #7
    //   2809: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2812: ldc_w 'cnt7'
    //   2815: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2818: dstore #27
    //   2820: aload #7
    //   2822: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2825: ldc_w 'cnt8'
    //   2828: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2831: dstore #31
    //   2833: ldc2_w 6.5
    //   2836: dstore #45
    //   2838: iconst_0
    //   2839: istore #47
    //   2841: iload #47
    //   2843: dload #15
    //   2845: invokestatic round : (D)J
    //   2848: l2i
    //   2849: if_icmpge -> 5346
    //   2852: dload #27
    //   2854: dconst_1
    //   2855: dcmpl
    //   2856: ifne -> 3148
    //   2859: aload #7
    //   2861: astore #48
    //   2863: aload #48
    //   2865: dload #25
    //   2867: invokestatic random : ()D
    //   2870: ldc2_w 0.5
    //   2873: dsub
    //   2874: ldc2_w 90.0
    //   2877: dmul
    //   2878: dadd
    //   2879: d2f
    //   2880: invokevirtual m_146922_ : (F)V
    //   2883: aload #48
    //   2885: dload #37
    //   2887: dconst_0
    //   2888: invokestatic min : (DD)D
    //   2891: d2f
    //   2892: invokevirtual m_146926_ : (F)V
    //   2895: aload #48
    //   2897: aload #48
    //   2899: invokevirtual m_146908_ : ()F
    //   2902: invokevirtual m_5618_ : (F)V
    //   2905: aload #48
    //   2907: aload #48
    //   2909: invokevirtual m_146908_ : ()F
    //   2912: invokevirtual m_5616_ : (F)V
    //   2915: aload #48
    //   2917: aload #48
    //   2919: invokevirtual m_146908_ : ()F
    //   2922: putfield f_19859_ : F
    //   2925: aload #48
    //   2927: aload #48
    //   2929: invokevirtual m_146909_ : ()F
    //   2932: putfield f_19860_ : F
    //   2935: aload #48
    //   2937: instanceof net/minecraft/world/entity/LivingEntity
    //   2940: ifeq -> 2970
    //   2943: aload #48
    //   2945: checkcast net/minecraft/world/entity/LivingEntity
    //   2948: astore #49
    //   2950: aload #49
    //   2952: aload #49
    //   2954: invokevirtual m_146908_ : ()F
    //   2957: putfield f_20884_ : F
    //   2960: aload #49
    //   2962: aload #49
    //   2964: invokevirtual m_146908_ : ()F
    //   2967: putfield f_20886_ : F
    //   2970: aload #7
    //   2972: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2975: new net/minecraft/world/level/ClipContext
    //   2978: dup
    //   2979: aload #7
    //   2981: fconst_1
    //   2982: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2985: aload #7
    //   2987: fconst_1
    //   2988: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2991: aload #7
    //   2993: fconst_1
    //   2994: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2997: ldc2_w -4.0
    //   3000: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   3003: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   3006: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   3009: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   3012: aload #7
    //   3014: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   3017: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   3020: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   3023: invokevirtual m_123341_ : ()I
    //   3026: i2d
    //   3027: dstore #21
    //   3029: aload #7
    //   3031: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3034: new net/minecraft/world/level/ClipContext
    //   3037: dup
    //   3038: aload #7
    //   3040: fconst_1
    //   3041: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3044: aload #7
    //   3046: fconst_1
    //   3047: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3050: aload #7
    //   3052: fconst_1
    //   3053: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3056: dconst_0
    //   3057: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   3060: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   3063: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   3066: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   3069: aload #7
    //   3071: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   3074: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   3077: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   3080: invokevirtual m_123342_ : ()I
    //   3083: i2d
    //   3084: dstore #39
    //   3086: aload #7
    //   3088: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3091: new net/minecraft/world/level/ClipContext
    //   3094: dup
    //   3095: aload #7
    //   3097: fconst_1
    //   3098: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3101: aload #7
    //   3103: fconst_1
    //   3104: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3107: aload #7
    //   3109: fconst_1
    //   3110: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3113: ldc2_w -4.0
    //   3116: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   3119: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   3122: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   3125: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   3128: aload #7
    //   3130: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   3133: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   3136: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   3139: invokevirtual m_123343_ : ()I
    //   3142: i2d
    //   3143: dstore #23
    //   3145: goto -> 4180
    //   3148: dload #27
    //   3150: ldc2_w 2.0
    //   3153: dcmpl
    //   3154: ifne -> 3894
    //   3157: iload #10
    //   3159: ifeq -> 3690
    //   3162: aload #7
    //   3164: instanceof net/minecraft/world/entity/Mob
    //   3167: ifeq -> 3185
    //   3170: aload #7
    //   3172: checkcast net/minecraft/world/entity/Mob
    //   3175: astore #52
    //   3177: aload #52
    //   3179: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3182: goto -> 3186
    //   3185: aconst_null
    //   3186: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3189: new net/minecraft/world/level/ClipContext
    //   3192: dup
    //   3193: aload #7
    //   3195: instanceof net/minecraft/world/entity/Mob
    //   3198: ifeq -> 3216
    //   3201: aload #7
    //   3203: checkcast net/minecraft/world/entity/Mob
    //   3206: astore #51
    //   3208: aload #51
    //   3210: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3213: goto -> 3217
    //   3216: aconst_null
    //   3217: fconst_1
    //   3218: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3221: aload #7
    //   3223: instanceof net/minecraft/world/entity/Mob
    //   3226: ifeq -> 3244
    //   3229: aload #7
    //   3231: checkcast net/minecraft/world/entity/Mob
    //   3234: astore #50
    //   3236: aload #50
    //   3238: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3241: goto -> 3245
    //   3244: aconst_null
    //   3245: fconst_1
    //   3246: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3249: aload #7
    //   3251: instanceof net/minecraft/world/entity/Mob
    //   3254: ifeq -> 3272
    //   3257: aload #7
    //   3259: checkcast net/minecraft/world/entity/Mob
    //   3262: astore #49
    //   3264: aload #49
    //   3266: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3269: goto -> 3273
    //   3272: aconst_null
    //   3273: fconst_1
    //   3274: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3277: dconst_0
    //   3278: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   3281: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   3284: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   3287: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   3290: aload #7
    //   3292: instanceof net/minecraft/world/entity/Mob
    //   3295: ifeq -> 3313
    //   3298: aload #7
    //   3300: checkcast net/minecraft/world/entity/Mob
    //   3303: astore #48
    //   3305: aload #48
    //   3307: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3310: goto -> 3314
    //   3313: aconst_null
    //   3314: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   3317: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   3320: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   3323: invokevirtual m_123341_ : ()I
    //   3326: i2d
    //   3327: invokestatic random : ()D
    //   3330: ldc2_w 0.5
    //   3333: dsub
    //   3334: ldc2_w 12.0
    //   3337: dmul
    //   3338: dadd
    //   3339: dstore #21
    //   3341: aload #7
    //   3343: instanceof net/minecraft/world/entity/Mob
    //   3346: ifeq -> 3364
    //   3349: aload #7
    //   3351: checkcast net/minecraft/world/entity/Mob
    //   3354: astore #48
    //   3356: aload #48
    //   3358: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3361: goto -> 3365
    //   3364: aconst_null
    //   3365: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3368: new net/minecraft/world/level/ClipContext
    //   3371: dup
    //   3372: aload #7
    //   3374: instanceof net/minecraft/world/entity/Mob
    //   3377: ifeq -> 3395
    //   3380: aload #7
    //   3382: checkcast net/minecraft/world/entity/Mob
    //   3385: astore #48
    //   3387: aload #48
    //   3389: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3392: goto -> 3396
    //   3395: aconst_null
    //   3396: fconst_1
    //   3397: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3400: aload #7
    //   3402: instanceof net/minecraft/world/entity/Mob
    //   3405: ifeq -> 3423
    //   3408: aload #7
    //   3410: checkcast net/minecraft/world/entity/Mob
    //   3413: astore #48
    //   3415: aload #48
    //   3417: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3420: goto -> 3424
    //   3423: aconst_null
    //   3424: fconst_1
    //   3425: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3428: aload #7
    //   3430: instanceof net/minecraft/world/entity/Mob
    //   3433: ifeq -> 3451
    //   3436: aload #7
    //   3438: checkcast net/minecraft/world/entity/Mob
    //   3441: astore #48
    //   3443: aload #48
    //   3445: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3448: goto -> 3452
    //   3451: aconst_null
    //   3452: fconst_1
    //   3453: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3456: dconst_0
    //   3457: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   3460: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   3463: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   3466: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   3469: aload #7
    //   3471: instanceof net/minecraft/world/entity/Mob
    //   3474: ifeq -> 3492
    //   3477: aload #7
    //   3479: checkcast net/minecraft/world/entity/Mob
    //   3482: astore #48
    //   3484: aload #48
    //   3486: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3489: goto -> 3493
    //   3492: aconst_null
    //   3493: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   3496: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   3499: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   3502: invokevirtual m_123342_ : ()I
    //   3505: i2d
    //   3506: dstore #39
    //   3508: aload #7
    //   3510: instanceof net/minecraft/world/entity/Mob
    //   3513: ifeq -> 3531
    //   3516: aload #7
    //   3518: checkcast net/minecraft/world/entity/Mob
    //   3521: astore #52
    //   3523: aload #52
    //   3525: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3528: goto -> 3532
    //   3531: aconst_null
    //   3532: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3535: new net/minecraft/world/level/ClipContext
    //   3538: dup
    //   3539: aload #7
    //   3541: instanceof net/minecraft/world/entity/Mob
    //   3544: ifeq -> 3562
    //   3547: aload #7
    //   3549: checkcast net/minecraft/world/entity/Mob
    //   3552: astore #51
    //   3554: aload #51
    //   3556: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3559: goto -> 3563
    //   3562: aconst_null
    //   3563: fconst_1
    //   3564: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3567: aload #7
    //   3569: instanceof net/minecraft/world/entity/Mob
    //   3572: ifeq -> 3590
    //   3575: aload #7
    //   3577: checkcast net/minecraft/world/entity/Mob
    //   3580: astore #50
    //   3582: aload #50
    //   3584: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3587: goto -> 3591
    //   3590: aconst_null
    //   3591: fconst_1
    //   3592: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3595: aload #7
    //   3597: instanceof net/minecraft/world/entity/Mob
    //   3600: ifeq -> 3618
    //   3603: aload #7
    //   3605: checkcast net/minecraft/world/entity/Mob
    //   3608: astore #49
    //   3610: aload #49
    //   3612: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3615: goto -> 3619
    //   3618: aconst_null
    //   3619: fconst_1
    //   3620: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3623: dconst_0
    //   3624: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   3627: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   3630: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   3633: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   3636: aload #7
    //   3638: instanceof net/minecraft/world/entity/Mob
    //   3641: ifeq -> 3659
    //   3644: aload #7
    //   3646: checkcast net/minecraft/world/entity/Mob
    //   3649: astore #48
    //   3651: aload #48
    //   3653: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3656: goto -> 3660
    //   3659: aconst_null
    //   3660: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   3663: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   3666: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   3669: invokevirtual m_123343_ : ()I
    //   3672: i2d
    //   3673: invokestatic random : ()D
    //   3676: ldc2_w 0.5
    //   3679: dsub
    //   3680: ldc2_w 12.0
    //   3683: dmul
    //   3684: dadd
    //   3685: dstore #23
    //   3687: goto -> 4180
    //   3690: aload #7
    //   3692: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3695: new net/minecraft/world/level/ClipContext
    //   3698: dup
    //   3699: aload #7
    //   3701: fconst_1
    //   3702: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3705: aload #7
    //   3707: fconst_1
    //   3708: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3711: aload #7
    //   3713: fconst_1
    //   3714: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3717: ldc2_w 48.0
    //   3720: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   3723: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   3726: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   3729: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   3732: aload #7
    //   3734: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   3737: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   3740: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   3743: invokevirtual m_123341_ : ()I
    //   3746: i2d
    //   3747: invokestatic random : ()D
    //   3750: ldc2_w 0.5
    //   3753: dsub
    //   3754: ldc2_w 12.0
    //   3757: dmul
    //   3758: dadd
    //   3759: dstore #21
    //   3761: aload #7
    //   3763: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3766: new net/minecraft/world/level/ClipContext
    //   3769: dup
    //   3770: aload #7
    //   3772: fconst_1
    //   3773: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3776: aload #7
    //   3778: fconst_1
    //   3779: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3782: aload #7
    //   3784: fconst_1
    //   3785: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3788: ldc2_w 48.0
    //   3791: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   3794: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   3797: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   3800: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   3803: aload #7
    //   3805: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   3808: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   3811: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   3814: invokevirtual m_123342_ : ()I
    //   3817: i2d
    //   3818: dstore #39
    //   3820: aload #7
    //   3822: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3825: new net/minecraft/world/level/ClipContext
    //   3828: dup
    //   3829: aload #7
    //   3831: fconst_1
    //   3832: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3835: aload #7
    //   3837: fconst_1
    //   3838: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3841: aload #7
    //   3843: fconst_1
    //   3844: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   3847: ldc2_w 48.0
    //   3850: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   3853: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   3856: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   3859: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   3862: aload #7
    //   3864: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   3867: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   3870: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   3873: invokevirtual m_123343_ : ()I
    //   3876: i2d
    //   3877: invokestatic random : ()D
    //   3880: ldc2_w 0.5
    //   3883: dsub
    //   3884: ldc2_w 12.0
    //   3887: dmul
    //   3888: dadd
    //   3889: dstore #23
    //   3891: goto -> 4180
    //   3894: aload #7
    //   3896: astore #48
    //   3898: aload #48
    //   3900: dload #25
    //   3902: invokestatic random : ()D
    //   3905: ldc2_w 0.5
    //   3908: dsub
    //   3909: ldc2_w 180.0
    //   3912: dmul
    //   3913: dadd
    //   3914: d2f
    //   3915: invokevirtual m_146922_ : (F)V
    //   3918: aload #48
    //   3920: dload #37
    //   3922: dconst_0
    //   3923: invokestatic min : (DD)D
    //   3926: d2f
    //   3927: invokevirtual m_146926_ : (F)V
    //   3930: aload #48
    //   3932: aload #48
    //   3934: invokevirtual m_146908_ : ()F
    //   3937: invokevirtual m_5618_ : (F)V
    //   3940: aload #48
    //   3942: aload #48
    //   3944: invokevirtual m_146908_ : ()F
    //   3947: invokevirtual m_5616_ : (F)V
    //   3950: aload #48
    //   3952: aload #48
    //   3954: invokevirtual m_146908_ : ()F
    //   3957: putfield f_19859_ : F
    //   3960: aload #48
    //   3962: aload #48
    //   3964: invokevirtual m_146909_ : ()F
    //   3967: putfield f_19860_ : F
    //   3970: aload #48
    //   3972: instanceof net/minecraft/world/entity/LivingEntity
    //   3975: ifeq -> 4005
    //   3978: aload #48
    //   3980: checkcast net/minecraft/world/entity/LivingEntity
    //   3983: astore #49
    //   3985: aload #49
    //   3987: aload #49
    //   3989: invokevirtual m_146908_ : ()F
    //   3992: putfield f_20884_ : F
    //   3995: aload #49
    //   3997: aload #49
    //   3999: invokevirtual m_146908_ : ()F
    //   4002: putfield f_20886_ : F
    //   4005: aload #7
    //   4007: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4010: new net/minecraft/world/level/ClipContext
    //   4013: dup
    //   4014: aload #7
    //   4016: fconst_1
    //   4017: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   4020: aload #7
    //   4022: fconst_1
    //   4023: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   4026: aload #7
    //   4028: fconst_1
    //   4029: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   4032: ldc2_w 4.0
    //   4035: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   4038: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   4041: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   4044: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   4047: aload #7
    //   4049: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   4052: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   4055: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   4058: invokevirtual m_123341_ : ()I
    //   4061: i2d
    //   4062: dstore #21
    //   4064: aload #7
    //   4066: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4069: new net/minecraft/world/level/ClipContext
    //   4072: dup
    //   4073: aload #7
    //   4075: fconst_1
    //   4076: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   4079: aload #7
    //   4081: fconst_1
    //   4082: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   4085: aload #7
    //   4087: fconst_1
    //   4088: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   4091: dconst_0
    //   4092: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   4095: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   4098: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   4101: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   4104: aload #7
    //   4106: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   4109: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   4112: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   4115: invokevirtual m_123342_ : ()I
    //   4118: i2d
    //   4119: dstore #39
    //   4121: aload #7
    //   4123: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4126: new net/minecraft/world/level/ClipContext
    //   4129: dup
    //   4130: aload #7
    //   4132: fconst_1
    //   4133: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   4136: aload #7
    //   4138: fconst_1
    //   4139: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   4142: aload #7
    //   4144: fconst_1
    //   4145: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   4148: ldc2_w 4.0
    //   4151: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   4154: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   4157: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   4160: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   4163: aload #7
    //   4165: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   4168: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   4171: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   4174: invokevirtual m_123343_ : ()I
    //   4177: i2d
    //   4178: dstore #23
    //   4180: dload #39
    //   4182: invokestatic random : ()D
    //   4185: ldc2_w 0.1
    //   4188: dmul
    //   4189: dadd
    //   4190: dstore #39
    //   4192: aload_0
    //   4193: instanceof net/minecraft/server/level/ServerLevel
    //   4196: ifeq -> 4279
    //   4199: aload_0
    //   4200: checkcast net/minecraft/server/level/ServerLevel
    //   4203: astore #48
    //   4205: aload #48
    //   4207: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4210: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   4213: new net/minecraft/commands/CommandSourceStack
    //   4216: dup
    //   4217: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   4220: new net/minecraft/world/phys/Vec3
    //   4223: dup
    //   4224: dload #21
    //   4226: dload #39
    //   4228: dload #23
    //   4230: invokespecial <init> : (DDD)V
    //   4233: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   4236: aload #48
    //   4238: iconst_4
    //   4239: ldc_w ''
    //   4242: ldc_w ''
    //   4245: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   4248: aload #48
    //   4250: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4253: aconst_null
    //   4254: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   4257: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   4260: dload #29
    //   4262: invokestatic round : (D)J
    //   4265: dload #19
    //   4267: invokestatic round : (D)J
    //   4270: <illegal opcode> makeConcatWithConstants : (JJ)Ljava/lang/String;
    //   4275: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   4278: pop
    //   4279: aload #7
    //   4281: invokevirtual m_6084_ : ()Z
    //   4284: ifeq -> 5300
    //   4287: aload #7
    //   4289: instanceof net/minecraft/world/entity/LivingEntity
    //   4292: ifeq -> 4359
    //   4295: aload #7
    //   4297: checkcast net/minecraft/world/entity/LivingEntity
    //   4300: astore #49
    //   4302: aload #49
    //   4304: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   4307: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4310: ifeq -> 4359
    //   4313: aload #7
    //   4315: instanceof net/minecraft/world/entity/LivingEntity
    //   4318: ifeq -> 4353
    //   4321: aload #7
    //   4323: checkcast net/minecraft/world/entity/LivingEntity
    //   4326: astore #48
    //   4328: aload #48
    //   4330: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   4333: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4336: ifeq -> 4353
    //   4339: aload #48
    //   4341: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   4344: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   4347: invokevirtual m_19564_ : ()I
    //   4350: goto -> 4354
    //   4353: iconst_0
    //   4354: iconst_1
    //   4355: iadd
    //   4356: goto -> 4360
    //   4359: iconst_0
    //   4360: i2d
    //   4361: dstore #35
    //   4363: new net/minecraft/world/phys/Vec3
    //   4366: dup
    //   4367: dload #21
    //   4369: dload #39
    //   4371: dload #23
    //   4373: invokespecial <init> : (DDD)V
    //   4376: astore #48
    //   4378: aload_0
    //   4379: ldc net/minecraft/world/entity/Entity
    //   4381: new net/minecraft/world/phys/AABB
    //   4384: dup
    //   4385: aload #48
    //   4387: aload #48
    //   4389: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   4392: ldc2_w 0.5
    //   4395: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   4398: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   4403: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   4408: astore #49
    //   4410: aload #49
    //   4412: invokeinterface iterator : ()Ljava/util/Iterator;
    //   4417: astore #50
    //   4419: aload #50
    //   4421: invokeinterface hasNext : ()Z
    //   4426: ifeq -> 5300
    //   4429: aload #50
    //   4431: invokeinterface next : ()Ljava/lang/Object;
    //   4436: checkcast net/minecraft/world/entity/Entity
    //   4439: astore #51
    //   4441: aload #51
    //   4443: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4446: ldc 'friend_num'
    //   4448: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4451: dconst_0
    //   4452: dcmpl
    //   4453: ifne -> 5297
    //   4456: aload #51
    //   4458: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4461: ldc 'OWNER_UUID'
    //   4463: aload #7
    //   4465: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   4468: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   4471: aload #51
    //   4473: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4476: ldc 'friend_num'
    //   4478: aload #7
    //   4480: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4483: ldc 'friend_num'
    //   4485: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4488: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4491: aload #51
    //   4493: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4496: ldc 'friend_num_worker'
    //   4498: aload #7
    //   4500: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4503: ldc 'friend_num'
    //   4505: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4508: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4511: aload #51
    //   4513: astore #52
    //   4515: aload #52
    //   4517: dload #25
    //   4519: d2f
    //   4520: invokevirtual m_146922_ : (F)V
    //   4523: aload #52
    //   4525: dload #37
    //   4527: d2f
    //   4528: invokevirtual m_146926_ : (F)V
    //   4531: aload #52
    //   4533: aload #52
    //   4535: invokevirtual m_146908_ : ()F
    //   4538: invokevirtual m_5618_ : (F)V
    //   4541: aload #52
    //   4543: aload #52
    //   4545: invokevirtual m_146908_ : ()F
    //   4548: invokevirtual m_5616_ : (F)V
    //   4551: aload #52
    //   4553: aload #52
    //   4555: invokevirtual m_146908_ : ()F
    //   4558: putfield f_19859_ : F
    //   4561: aload #52
    //   4563: aload #52
    //   4565: invokevirtual m_146909_ : ()F
    //   4568: putfield f_19860_ : F
    //   4571: aload #52
    //   4573: instanceof net/minecraft/world/entity/LivingEntity
    //   4576: ifeq -> 4606
    //   4579: aload #52
    //   4581: checkcast net/minecraft/world/entity/LivingEntity
    //   4584: astore #53
    //   4586: aload #53
    //   4588: aload #53
    //   4590: invokevirtual m_146908_ : ()F
    //   4593: putfield f_20884_ : F
    //   4596: aload #53
    //   4598: aload #53
    //   4600: invokevirtual m_146908_ : ()F
    //   4603: putfield f_20886_ : F
    //   4606: aload #51
    //   4608: instanceof net/minecraft/world/entity/LivingEntity
    //   4611: ifeq -> 4653
    //   4614: aload #51
    //   4616: checkcast net/minecraft/world/entity/LivingEntity
    //   4619: astore #52
    //   4621: aload #52
    //   4623: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4626: invokevirtual m_5776_ : ()Z
    //   4629: ifne -> 4653
    //   4632: aload #52
    //   4634: new net/minecraft/world/effect/MobEffectInstance
    //   4637: dup
    //   4638: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   4641: iconst_1
    //   4642: bipush #9
    //   4644: iconst_0
    //   4645: iconst_0
    //   4646: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   4649: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   4652: pop
    //   4653: aload #7
    //   4655: instanceof net/minecraft/world/entity/LivingEntity
    //   4658: ifeq -> 4879
    //   4661: aload #7
    //   4663: checkcast net/minecraft/world/entity/LivingEntity
    //   4666: astore #52
    //   4668: aload #52
    //   4670: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   4673: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   4676: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   4679: ifeq -> 4879
    //   4682: dload #29
    //   4684: dconst_0
    //   4685: dcmpl
    //   4686: ifne -> 4697
    //   4689: ldc2_w 13.0
    //   4692: dstore #41
    //   4694: goto -> 4749
    //   4697: dload #29
    //   4699: dconst_1
    //   4700: dcmpl
    //   4701: ifne -> 4712
    //   4704: ldc2_w 10.0
    //   4707: dstore #41
    //   4709: goto -> 4749
    //   4712: dload #29
    //   4714: ldc2_w 2.0
    //   4717: dcmpl
    //   4718: ifne -> 4729
    //   4721: ldc2_w 6.0
    //   4724: dstore #41
    //   4726: goto -> 4749
    //   4729: dload #29
    //   4731: ldc2_w 3.0
    //   4734: dcmpl
    //   4735: ifne -> 4746
    //   4738: ldc2_w 2.0
    //   4741: dstore #41
    //   4743: goto -> 4749
    //   4746: dconst_0
    //   4747: dstore #41
    //   4749: aload #51
    //   4751: instanceof net/minecraft/world/entity/LivingEntity
    //   4754: ifeq -> 4879
    //   4757: aload #51
    //   4759: checkcast net/minecraft/world/entity/LivingEntity
    //   4762: astore #53
    //   4764: aload #53
    //   4766: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   4769: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   4772: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   4775: ifeq -> 4879
    //   4778: aload #53
    //   4780: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   4783: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   4786: aload #51
    //   4788: instanceof net/minecraft/world/entity/LivingEntity
    //   4791: ifeq -> 4829
    //   4794: aload #51
    //   4796: checkcast net/minecraft/world/entity/LivingEntity
    //   4799: astore #54
    //   4801: aload #54
    //   4803: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   4806: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   4809: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   4812: ifeq -> 4829
    //   4815: aload #54
    //   4817: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   4820: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   4823: invokevirtual m_22115_ : ()D
    //   4826: goto -> 4830
    //   4829: dconst_0
    //   4830: dload #35
    //   4832: ldc2_w 3.0
    //   4835: dmul
    //   4836: ldc2_w 0.5
    //   4839: dmul
    //   4840: dload #35
    //   4842: ldc2_w 3.0
    //   4845: dmul
    //   4846: dconst_1
    //   4847: invokestatic max : (DD)D
    //   4850: dload #41
    //   4852: ldc2_w 3.0
    //   4855: dmul
    //   4856: dconst_1
    //   4857: invokestatic max : (DD)D
    //   4860: dsub
    //   4861: dload #35
    //   4863: ldc2_w 3.0
    //   4866: dmul
    //   4867: dconst_1
    //   4868: invokestatic max : (DD)D
    //   4871: ddiv
    //   4872: dmul
    //   4873: invokestatic max : (DD)D
    //   4876: invokevirtual m_22100_ : (D)V
    //   4879: aload #51
    //   4881: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4884: ldc_w 'JujutsuSorcerer'
    //   4887: aload #7
    //   4889: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4892: ldc_w 'JujutsuSorcerer'
    //   4895: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   4898: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   4901: aload #51
    //   4903: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4906: ldc_w 'CurseUser'
    //   4909: aload #7
    //   4911: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4914: ldc_w 'CurseUser'
    //   4917: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   4920: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   4923: aload #51
    //   4925: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4928: ldc_w 'Player'
    //   4931: iload #14
    //   4933: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   4936: aload #51
    //   4938: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade13Entity
    //   4941: ifne -> 4952
    //   4944: aload #51
    //   4946: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade23Entity
    //   4949: ifeq -> 5300
    //   4952: aload #51
    //   4954: aload #51
    //   4956: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   4959: getfield f_82479_ : D
    //   4962: dload #45
    //   4964: dmul
    //   4965: aload #51
    //   4967: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   4970: getfield f_82480_ : D
    //   4973: dload #45
    //   4975: dmul
    //   4976: aload #51
    //   4978: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   4981: getfield f_82481_ : D
    //   4984: dload #45
    //   4986: dmul
    //   4987: invokevirtual m_5997_ : (DDD)V
    //   4990: aload #51
    //   4992: new net/minecraft/world/phys/Vec3
    //   4995: dup
    //   4996: aload #51
    //   4998: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   5001: getfield f_82479_ : D
    //   5004: dload #45
    //   5006: dmul
    //   5007: aload #51
    //   5009: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   5012: getfield f_82480_ : D
    //   5015: dload #45
    //   5017: dmul
    //   5018: aload #51
    //   5020: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   5023: getfield f_82481_ : D
    //   5026: dload #45
    //   5028: dmul
    //   5029: invokespecial <init> : (DDD)V
    //   5032: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   5035: aload #51
    //   5037: instanceof net/minecraft/world/entity/LivingEntity
    //   5040: ifeq -> 5088
    //   5043: aload #51
    //   5045: checkcast net/minecraft/world/entity/LivingEntity
    //   5048: astore #52
    //   5050: aload #52
    //   5052: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   5055: invokevirtual m_5776_ : ()Z
    //   5058: ifne -> 5088
    //   5061: aload #52
    //   5063: new net/minecraft/world/effect/MobEffectInstance
    //   5066: dup
    //   5067: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   5070: invokevirtual get : ()Ljava/lang/Object;
    //   5073: checkcast net/minecraft/world/effect/MobEffect
    //   5076: bipush #50
    //   5078: iconst_0
    //   5079: iconst_0
    //   5080: iconst_0
    //   5081: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   5084: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   5087: pop
    //   5088: aload #51
    //   5090: instanceof net/minecraft/world/entity/LivingEntity
    //   5093: ifeq -> 5142
    //   5096: aload #51
    //   5098: checkcast net/minecraft/world/entity/LivingEntity
    //   5101: astore #52
    //   5103: aload #52
    //   5105: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   5108: invokevirtual m_5776_ : ()Z
    //   5111: ifne -> 5142
    //   5114: aload #52
    //   5116: new net/minecraft/world/effect/MobEffectInstance
    //   5119: dup
    //   5120: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   5123: invokevirtual get : ()Ljava/lang/Object;
    //   5126: checkcast net/minecraft/world/effect/MobEffect
    //   5129: ldc_w 2147483647
    //   5132: iconst_0
    //   5133: iconst_0
    //   5134: iconst_0
    //   5135: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   5138: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   5141: pop
    //   5142: aload #51
    //   5144: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5147: ldc 'skill'
    //   5149: ldc2_w 1706.0
    //   5152: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   5155: aload #51
    //   5157: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5160: ldc 'cnt1'
    //   5162: ldc2_w 6.0
    //   5165: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   5168: aload #51
    //   5170: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5173: ldc_w 'cnt6'
    //   5176: ldc2_w -2.5
    //   5179: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   5182: aload #51
    //   5184: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5187: ldc_w 'yaw'
    //   5190: aload #51
    //   5192: invokevirtual m_146908_ : ()F
    //   5195: f2d
    //   5196: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   5199: aload #51
    //   5201: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5204: ldc_w 'pitch'
    //   5207: aload #51
    //   5209: invokevirtual m_146909_ : ()F
    //   5212: f2d
    //   5213: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   5216: aload #51
    //   5218: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5221: ldc_w 'x_power'
    //   5224: aload #51
    //   5226: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   5229: getfield f_82479_ : D
    //   5232: dload #45
    //   5234: dmul
    //   5235: ldc2_w 0.5
    //   5238: dmul
    //   5239: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   5242: aload #51
    //   5244: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5247: ldc_w 'y_power'
    //   5250: aload #51
    //   5252: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   5255: getfield f_82480_ : D
    //   5258: dload #45
    //   5260: dmul
    //   5261: ldc2_w 0.5
    //   5264: dmul
    //   5265: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   5268: aload #51
    //   5270: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5273: ldc_w 'z_power'
    //   5276: aload #51
    //   5278: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   5281: getfield f_82481_ : D
    //   5284: dload #45
    //   5286: dmul
    //   5287: ldc2_w 0.5
    //   5290: dmul
    //   5291: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   5294: goto -> 5300
    //   5297: goto -> 4419
    //   5300: aload_0
    //   5301: instanceof net/minecraft/server/level/ServerLevel
    //   5304: ifeq -> 5340
    //   5307: aload_0
    //   5308: checkcast net/minecraft/server/level/ServerLevel
    //   5311: astore #48
    //   5313: aload #48
    //   5315: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   5318: dload #21
    //   5320: dload #39
    //   5322: dload #23
    //   5324: bipush #25
    //   5326: ldc2_w 0.5
    //   5329: ldc2_w 0.5
    //   5332: ldc2_w 0.5
    //   5335: dconst_0
    //   5336: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   5339: pop
    //   5340: iinc #47, 1
    //   5343: goto -> 2841
    //   5346: aload #7
    //   5348: astore #47
    //   5350: aload #47
    //   5352: dload #25
    //   5354: d2f
    //   5355: invokevirtual m_146922_ : (F)V
    //   5358: aload #47
    //   5360: dload #37
    //   5362: d2f
    //   5363: invokevirtual m_146926_ : (F)V
    //   5366: aload #47
    //   5368: aload #47
    //   5370: invokevirtual m_146908_ : ()F
    //   5373: invokevirtual m_5618_ : (F)V
    //   5376: aload #47
    //   5378: aload #47
    //   5380: invokevirtual m_146908_ : ()F
    //   5383: invokevirtual m_5616_ : (F)V
    //   5386: aload #47
    //   5388: aload #47
    //   5390: invokevirtual m_146908_ : ()F
    //   5393: putfield f_19859_ : F
    //   5396: aload #47
    //   5398: aload #47
    //   5400: invokevirtual m_146909_ : ()F
    //   5403: putfield f_19860_ : F
    //   5406: aload #47
    //   5408: instanceof net/minecraft/world/entity/LivingEntity
    //   5411: ifeq -> 5441
    //   5414: aload #47
    //   5416: checkcast net/minecraft/world/entity/LivingEntity
    //   5419: astore #48
    //   5421: aload #48
    //   5423: aload #48
    //   5425: invokevirtual m_146908_ : ()F
    //   5428: putfield f_20884_ : F
    //   5431: aload #48
    //   5433: aload #48
    //   5435: invokevirtual m_146908_ : ()F
    //   5438: putfield f_20886_ : F
    //   5441: aload #7
    //   5443: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5446: ldc 'cnt1'
    //   5448: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5451: dload #31
    //   5453: dcmpl
    //   5454: iflt -> 5468
    //   5457: aload #7
    //   5459: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5462: ldc 'skill'
    //   5464: dconst_0
    //   5465: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   5468: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #35	-> 0
    //   #36	-> 5
    //   #37	-> 6
    //   #38	-> 9
    //   #39	-> 12
    //   #40	-> 15
    //   #41	-> 18
    //   #42	-> 21
    //   #43	-> 24
    //   #44	-> 27
    //   #45	-> 30
    //   #46	-> 33
    //   #47	-> 36
    //   #48	-> 39
    //   #49	-> 42
    //   #50	-> 45
    //   #51	-> 48
    //   #52	-> 51
    //   #53	-> 54
    //   #54	-> 57
    //   #55	-> 60
    //   #56	-> 63
    //   #57	-> 66
    //   #58	-> 69
    //   #59	-> 72
    //   #60	-> 75
    //   #61	-> 97
    //   #62	-> 112
    //   #64	-> 125
    //   #65	-> 133
    //   #66	-> 141
    //   #67	-> 185
    //   #68	-> 192
    //   #69	-> 199
    //   #70	-> 206
    //   #71	-> 235
    //   #72	-> 240
    //   #73	-> 292
    //   #74	-> 306
    //   #76	-> 342
    //   #77	-> 357
    //   #78	-> 368
    //   #79	-> 385
    //   #80	-> 400
    //   #81	-> 413
    //   #82	-> 416
    //   #83	-> 421
    //   #84	-> 424
    //   #85	-> 427
    //   #89	-> 433
    //   #90	-> 446
    //   #91	-> 478
    //   #92	-> 509
    //   #93	-> 516
    //   #94	-> 532
    //   #96	-> 535
    //   #97	-> 548
    //   #98	-> 572
    //   #99	-> 593
    //   #104	-> 640
    //   #106	-> 643
    //   #107	-> 646
    //   #108	-> 649
    //   #109	-> 652
    //   #110	-> 655
    //   #111	-> 665
    //   #112	-> 671
    //   #113	-> 680
    //   #114	-> 703
    //   #115	-> 708
    //   #116	-> 717
    //   #119	-> 720
    //   #120	-> 738
    //   #122	-> 741
    //   #123	-> 746
    //   #124	-> 753
    //   #128	-> 756
    //   #129	-> 759
    //   #110	-> 762
    //   #135	-> 768
    //   #136	-> 773
    //   #137	-> 778
    //   #138	-> 788
    //   #139	-> 794
    //   #140	-> 803
    //   #141	-> 826
    //   #142	-> 831
    //   #143	-> 849
    //   #146	-> 852
    //   #147	-> 888
    //   #150	-> 891
    //   #151	-> 894
    //   #137	-> 897
    //   #158	-> 903
    //   #159	-> 965
    //   #160	-> 1017
    //   #161	-> 1031
    //   #162	-> 1039
    //   #163	-> 1045
    //   #164	-> 1107
    //   #165	-> 1159
    //   #166	-> 1173
    //   #167	-> 1181
    //   #168	-> 1187
    //   #169	-> 1197
    //   #171	-> 1205
    //   #173	-> 1210
    //   #174	-> 1219
    //   #175	-> 1230
    //   #176	-> 1242
    //   #177	-> 1251
    //   #178	-> 1256
    //   #179	-> 1264
    //   #180	-> 1300
    //   #181	-> 1305
    //   #182	-> 1308
    //   #183	-> 1316
    //   #184	-> 1352
    //   #185	-> 1357
    //   #186	-> 1363
    //   #187	-> 1381
    //   #188	-> 1384
    //   #189	-> 1390
    //   #190	-> 1417
    //   #191	-> 1422
    //   #174	-> 1428
    //   #197	-> 1437
    //   #198	-> 1446
    //   #199	-> 1457
    //   #200	-> 1469
    //   #201	-> 1476
    //   #202	-> 1479
    //   #203	-> 1485
    //   #204	-> 1494
    //   #205	-> 1497
    //   #206	-> 1506
    //   #207	-> 1509
    //   #208	-> 1515
    //   #209	-> 1529
    //   #210	-> 1534
    //   #211	-> 1540
    //   #212	-> 1549
    //   #213	-> 1552
    //   #214	-> 1558
    //   #215	-> 1567
    //   #216	-> 1570
    //   #217	-> 1576
    //   #218	-> 1585
    //   #219	-> 1588
    //   #220	-> 1597
    //   #221	-> 1600
    //   #222	-> 1606
    //   #223	-> 1615
    //   #224	-> 1618
    //   #226	-> 1624
    //   #227	-> 1633
    //   #228	-> 1638
    //   #229	-> 1644
    //   #230	-> 1653
    //   #231	-> 1656
    //   #232	-> 1662
    //   #233	-> 1671
    //   #234	-> 1674
    //   #235	-> 1680
    //   #236	-> 1689
    //   #237	-> 1692
    //   #238	-> 1698
    //   #239	-> 1707
    //   #240	-> 1710
    //   #241	-> 1716
    //   #242	-> 1725
    //   #243	-> 1728
    //   #244	-> 1737
    //   #245	-> 1740
    //   #246	-> 1746
    //   #247	-> 1755
    //   #248	-> 1758
    //   #198	-> 1764
    //   #255	-> 1773
    //   #256	-> 1780
    //   #257	-> 1791
    //   #258	-> 1807
    //   #259	-> 1830
    //   #260	-> 1833
    //   #261	-> 1836
    //   #262	-> 1853
    //   #263	-> 1878
    //   #264	-> 1881
    //   #265	-> 1884
    //   #266	-> 1901
    //   #267	-> 1931
    //   #268	-> 1934
    //   #269	-> 1937
    //   #270	-> 1954
    //   #271	-> 1979
    //   #272	-> 1982
    //   #273	-> 1985
    //   #274	-> 2002
    //   #275	-> 2027
    //   #276	-> 2030
    //   #277	-> 2033
    //   #279	-> 2050
    //   #280	-> 2075
    //   #281	-> 2078
    //   #282	-> 2081
    //   #283	-> 2098
    //   #284	-> 2123
    //   #285	-> 2126
    //   #286	-> 2129
    //   #287	-> 2146
    //   #288	-> 2171
    //   #289	-> 2174
    //   #290	-> 2177
    //   #291	-> 2194
    //   #292	-> 2224
    //   #293	-> 2227
    //   #294	-> 2230
    //   #256	-> 2247
    //   #301	-> 2256
    //   #302	-> 2263
    //   #303	-> 2274
    //   #304	-> 2290
    //   #305	-> 2315
    //   #307	-> 2318
    //   #308	-> 2377
    //   #309	-> 2407
    //   #310	-> 2410
    //   #311	-> 2413
    //   #312	-> 2429
    //   #313	-> 2459
    //   #314	-> 2462
    //   #315	-> 2465
    //   #316	-> 2482
    //   #317	-> 2512
    //   #318	-> 2515
    //   #319	-> 2518
    //   #321	-> 2535
    //   #322	-> 2565
    //   #323	-> 2568
    //   #324	-> 2571
    //   #325	-> 2588
    //   #326	-> 2618
    //   #327	-> 2621
    //   #328	-> 2624
    //   #329	-> 2641
    //   #330	-> 2671
    //   #331	-> 2674
    //   #332	-> 2677
    //   #302	-> 2694
    //   #340	-> 2700
    //   #341	-> 2713
    //   #342	-> 2726
    //   #343	-> 2739
    //   #344	-> 2752
    //   #347	-> 2768
    //   #348	-> 2781
    //   #349	-> 2794
    //   #350	-> 2807
    //   #351	-> 2820
    //   #353	-> 2833
    //   #354	-> 2838
    //   #355	-> 2852
    //   #357	-> 2859
    //   #358	-> 2863
    //   #359	-> 2883
    //   #360	-> 2895
    //   #361	-> 2905
    //   #362	-> 2915
    //   #363	-> 2925
    //   #364	-> 2935
    //   #365	-> 2950
    //   #366	-> 2960
    //   #369	-> 2970
    //   #370	-> 3029
    //   #371	-> 3086
    //   #372	-> 3148
    //   #373	-> 3157
    //   #374	-> 3162
    //   #375	-> 3193
    //   #376	-> 3221
    //   #377	-> 3290
    //   #375	-> 3317
    //   #378	-> 3320
    //   #379	-> 3341
    //   #380	-> 3372
    //   #381	-> 3400
    //   #382	-> 3469
    //   #380	-> 3496
    //   #383	-> 3499
    //   #384	-> 3508
    //   #385	-> 3539
    //   #386	-> 3567
    //   #387	-> 3636
    //   #385	-> 3663
    //   #388	-> 3666
    //   #390	-> 3690
    //   #391	-> 3747
    //   #392	-> 3761
    //   #393	-> 3820
    //   #394	-> 3877
    //   #398	-> 3894
    //   #399	-> 3898
    //   #400	-> 3918
    //   #401	-> 3930
    //   #402	-> 3940
    //   #403	-> 3950
    //   #404	-> 3960
    //   #405	-> 3970
    //   #406	-> 3985
    //   #407	-> 3995
    //   #410	-> 4005
    //   #411	-> 4064
    //   #412	-> 4121
    //   #414	-> 4180
    //   #415	-> 4192
    //   #416	-> 4205
    //   #417	-> 4262
    //   #416	-> 4275
    //   #418	-> 4279
    //   #419	-> 4287
    //   #420	-> 4313
    //   #421	-> 4359
    //   #423	-> 4363
    //   #424	-> 4378
    //   #425	-> 4410
    //   #426	-> 4441
    //   #427	-> 4456
    //   #428	-> 4471
    //   #429	-> 4491
    //   #431	-> 4511
    //   #432	-> 4515
    //   #433	-> 4523
    //   #434	-> 4531
    //   #435	-> 4541
    //   #436	-> 4551
    //   #437	-> 4561
    //   #438	-> 4571
    //   #439	-> 4586
    //   #440	-> 4596
    //   #443	-> 4606
    //   #444	-> 4632
    //   #445	-> 4653
    //   #446	-> 4682
    //   #447	-> 4689
    //   #448	-> 4697
    //   #449	-> 4704
    //   #450	-> 4712
    //   #451	-> 4721
    //   #452	-> 4729
    //   #453	-> 4738
    //   #455	-> 4746
    //   #457	-> 4749
    //   #458	-> 4778
    //   #459	-> 4786
    //   #460	-> 4815
    //   #461	-> 4829
    //   #459	-> 4873
    //   #463	-> 4879
    //   #464	-> 4901
    //   #465	-> 4923
    //   #466	-> 4936
    //   #467	-> 4952
    //   #468	-> 4990
    //   #469	-> 5035
    //   #470	-> 5061
    //   #471	-> 5088
    //   #472	-> 5114
    //   #473	-> 5142
    //   #474	-> 5155
    //   #475	-> 5168
    //   #476	-> 5182
    //   #477	-> 5199
    //   #478	-> 5216
    //   #479	-> 5242
    //   #480	-> 5268
    //   #484	-> 5297
    //   #487	-> 5300
    //   #488	-> 5313
    //   #354	-> 5340
    //   #491	-> 5346
    //   #492	-> 5350
    //   #493	-> 5358
    //   #494	-> 5366
    //   #495	-> 5376
    //   #496	-> 5386
    //   #497	-> 5396
    //   #498	-> 5406
    //   #499	-> 5421
    //   #500	-> 5431
    //   #503	-> 5441
    //   #504	-> 5457
    //   #506	-> 5468
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   156	26	47	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   221	8	47	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   255	8	48	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   281	25	47	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   610	25	51	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   509	131	50	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   446	197	47	_center	Lnet/minecraft/world/phys/Vec3;
    //   478	165	48	_entfound	Ljava/util/List;
    //   658	110	47	index0	I
    //   781	122	47	index1	I
    //   980	8	47	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1006	25	48	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1122	8	49	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1148	25	50	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1222	212	47	index2	I
    //   1449	321	47	index3	I
    //   1783	470	47	index4	I
    //   2362	8	48	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2392	8	49	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2266	434	47	index5	I
    //   2950	20	49	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2863	107	48	_ent	Lnet/minecraft/world/entity/Entity;
    //   3177	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   3208	8	51	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   3236	8	50	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   3264	8	49	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   3305	8	48	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   3356	8	48	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   3387	8	48	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   3415	8	48	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   3443	8	48	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   3484	8	48	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   3523	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   3554	8	51	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   3582	8	50	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   3610	8	49	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   3651	8	48	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   3985	20	49	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3898	107	48	_ent	Lnet/minecraft/world/entity/Entity;
    //   4205	74	48	_level	Lnet/minecraft/server/level/ServerLevel;
    //   4328	25	48	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   4302	57	49	_livEnt103	Lnet/minecraft/world/entity/LivingEntity;
    //   4586	20	53	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   4515	91	52	_ent	Lnet/minecraft/world/entity/Entity;
    //   4621	32	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   4801	28	54	_livingEntity115	Lnet/minecraft/world/entity/LivingEntity;
    //   4764	115	53	_livingEntity116	Lnet/minecraft/world/entity/LivingEntity;
    //   4668	211	52	_livingEntity114	Lnet/minecraft/world/entity/LivingEntity;
    //   5050	38	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   5103	39	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   4441	856	51	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   4378	922	48	_center	Lnet/minecraft/world/phys/Vec3;
    //   4410	890	49	_entfound	Ljava/util/List;
    //   5313	27	48	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2841	2505	47	index6	I
    //   5421	20	48	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   5350	91	47	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	5469	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	5469	1	x	D
    //   0	5469	3	y	D
    //   0	5469	5	z	D
    //   0	5469	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	5460	8	haveGrade0	Z
    //   12	5457	9	haveGrade1	Z
    //   15	5454	10	target	Z
    //   18	5451	11	strong_enemy	Z
    //   21	5448	12	schoolDays	Z
    //   24	5445	13	Kenjaku	Z
    //   27	5442	14	player	Z
    //   30	5439	15	amount	D
    //   33	5436	17	strength	D
    //   36	5433	19	kind	D
    //   39	5430	21	x_pos	D
    //   42	5427	23	z_pos	D
    //   45	5424	25	yaw	D
    //   48	5421	27	spawnType	D
    //   51	5418	29	grade	D
    //   54	5415	31	loop_num	D
    //   57	5412	33	num1	D
    //   60	5409	35	level_strength	D
    //   63	5406	37	pitch	D
    //   66	5403	39	y_pos	D
    //   69	5400	41	level_strength2	D
    //   72	5397	43	count_spirit	D
    //   75	5394	45	speed	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   478	165	48	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
    //   4410	890	49	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GetoSpawnCurseRandomProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */