package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AttackOverheadProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: dconst_0
    //   13: dstore #12
    //   15: dconst_0
    //   16: dstore #14
    //   18: dconst_0
    //   19: dstore #16
    //   21: dconst_0
    //   22: dstore #18
    //   24: dconst_0
    //   25: dstore #20
    //   27: dconst_0
    //   28: dstore #22
    //   30: dconst_0
    //   31: dstore #24
    //   33: dconst_0
    //   34: dstore #26
    //   36: dconst_0
    //   37: dstore #28
    //   39: dconst_0
    //   40: dstore #30
    //   42: dconst_0
    //   43: dstore #32
    //   45: iconst_0
    //   46: istore #34
    //   48: aconst_null
    //   49: astore #35
    //   51: aload #7
    //   53: instanceof net/minecraft/world/entity/LivingEntity
    //   56: ifeq -> 113
    //   59: aload #7
    //   61: checkcast net/minecraft/world/entity/LivingEntity
    //   64: astore #36
    //   66: aload #36
    //   68: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   71: invokevirtual m_5776_ : ()Z
    //   74: ifne -> 113
    //   77: aload #36
    //   79: new net/minecraft/world/effect/MobEffectInstance
    //   82: dup
    //   83: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   86: invokevirtual get : ()Ljava/lang/Object;
    //   89: checkcast net/minecraft/world/effect/MobEffect
    //   92: aload #7
    //   94: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   97: ldc 'COOLDOWN_TICKS'
    //   99: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   102: d2i
    //   103: iconst_0
    //   104: iconst_0
    //   105: iconst_0
    //   106: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   109: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   112: pop
    //   113: aload #7
    //   115: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   118: ldc 'cnt2'
    //   120: aload #7
    //   122: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   125: ldc 'cnt2'
    //   127: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   130: dconst_1
    //   131: dadd
    //   132: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   135: aload #7
    //   137: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   140: dstore #12
    //   142: dconst_1
    //   143: aload #7
    //   145: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   148: ldc 'cnt6'
    //   150: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   153: aload #7
    //   155: instanceof net/minecraft/world/entity/LivingEntity
    //   158: ifeq -> 191
    //   161: aload #7
    //   163: checkcast net/minecraft/world/entity/LivingEntity
    //   166: astore #36
    //   168: aload #36
    //   170: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   173: invokevirtual get : ()Ljava/lang/Object;
    //   176: checkcast net/minecraft/world/effect/MobEffect
    //   179: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   182: ifeq -> 191
    //   185: ldc2_w 0.3
    //   188: goto -> 194
    //   191: ldc2_w 0.2
    //   194: dmul
    //   195: dadd
    //   196: dstore #20
    //   198: aload #7
    //   200: invokevirtual m_20185_ : ()D
    //   203: dstore #14
    //   205: aload #7
    //   207: invokevirtual m_20186_ : ()D
    //   210: aload #7
    //   212: invokevirtual m_20206_ : ()F
    //   215: f2d
    //   216: ldc2_w 0.5
    //   219: dmul
    //   220: dadd
    //   221: dstore #28
    //   223: aload #7
    //   225: invokevirtual m_20189_ : ()D
    //   228: dstore #16
    //   230: aload #7
    //   232: fconst_0
    //   233: putfield f_19789_ : F
    //   236: aload #7
    //   238: instanceof net/minecraft/world/entity/Mob
    //   241: ifeq -> 259
    //   244: aload #7
    //   246: checkcast net/minecraft/world/entity/Mob
    //   249: astore #36
    //   251: aload #36
    //   253: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   256: goto -> 260
    //   259: aconst_null
    //   260: astore #35
    //   262: aload #7
    //   264: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   267: ldc 'cnt1'
    //   269: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   272: dconst_0
    //   273: dcmpl
    //   274: ifne -> 2606
    //   277: aload #7
    //   279: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   282: ldc 'cnt3'
    //   284: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   287: dconst_0
    //   288: dcmpl
    //   289: ifne -> 1371
    //   292: aload #7
    //   294: instanceof net/minecraft/world/entity/LivingEntity
    //   297: ifeq -> 338
    //   300: aload #7
    //   302: checkcast net/minecraft/world/entity/LivingEntity
    //   305: astore #36
    //   307: aload #36
    //   309: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   312: invokevirtual m_5776_ : ()Z
    //   315: ifne -> 338
    //   318: aload #36
    //   320: new net/minecraft/world/effect/MobEffectInstance
    //   323: dup
    //   324: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   327: iconst_5
    //   328: iconst_4
    //   329: iconst_0
    //   330: iconst_0
    //   331: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   334: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   337: pop
    //   338: aload #7
    //   340: instanceof net/minecraft/world/entity/Mob
    //   343: ifeq -> 361
    //   346: aload #7
    //   348: checkcast net/minecraft/world/entity/Mob
    //   351: astore #36
    //   353: aload #36
    //   355: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   358: goto -> 362
    //   361: aconst_null
    //   362: instanceof net/minecraft/world/entity/LivingEntity
    //   365: ifeq -> 504
    //   368: aload #7
    //   370: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   373: ldc 'PRESS_Z'
    //   375: iconst_0
    //   376: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   379: aload #7
    //   381: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   384: dstore #8
    //   386: dload #8
    //   388: dconst_1
    //   389: dcmpl
    //   390: ifle -> 450
    //   393: dload #8
    //   395: ldc2_w 4.0
    //   398: dcmpg
    //   399: ifge -> 450
    //   402: aload #7
    //   404: instanceof net/minecraft/world/entity/Mob
    //   407: ifeq -> 425
    //   410: aload #7
    //   412: checkcast net/minecraft/world/entity/Mob
    //   415: astore #37
    //   417: aload #37
    //   419: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   422: goto -> 426
    //   425: aconst_null
    //   426: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   429: ldc 'skill'
    //   431: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   434: dconst_0
    //   435: dcmpl
    //   436: ifne -> 450
    //   439: aload #7
    //   441: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   444: ldc 'PRESS_Z'
    //   446: iconst_1
    //   447: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   450: aload #7
    //   452: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   455: ldc 'cnt6'
    //   457: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   460: ldc2_w 5.0
    //   463: dcmpl
    //   464: iflt -> 478
    //   467: aload #7
    //   469: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   472: ldc 'PRESS_Z'
    //   474: iconst_0
    //   475: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   478: aload #7
    //   480: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   483: ldc 'cnt5'
    //   485: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   488: dconst_0
    //   489: dcmpl
    //   490: ifle -> 504
    //   493: aload #7
    //   495: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   498: ldc 'PRESS_Z'
    //   500: iconst_0
    //   501: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   504: aload #7
    //   506: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   509: ldc 'cnt6'
    //   511: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   514: ldc2_w 5.0
    //   517: dcmpg
    //   518: ifge -> 622
    //   521: aload #7
    //   523: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   526: ldc 'cnt6'
    //   528: aload #7
    //   530: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   533: ldc 'cnt6'
    //   535: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   538: ldc2_w 0.125
    //   541: dadd
    //   542: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   545: aload #7
    //   547: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   550: ldc 'cnt6'
    //   552: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   555: ldc2_w 5.0
    //   558: dcmpl
    //   559: iflt -> 622
    //   562: aload #7
    //   564: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   567: ldc 'cnt6'
    //   569: ldc2_w 5.0
    //   572: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   575: aload_0
    //   576: instanceof net/minecraft/world/level/Level
    //   579: ifeq -> 622
    //   582: aload_0
    //   583: checkcast net/minecraft/world/level/Level
    //   586: astore #36
    //   588: aload #36
    //   590: invokevirtual m_5776_ : ()Z
    //   593: ifne -> 622
    //   596: aload #36
    //   598: aconst_null
    //   599: dload_1
    //   600: dload_3
    //   601: aload #7
    //   603: invokevirtual m_20206_ : ()F
    //   606: f2d
    //   607: ldc2_w 0.5
    //   610: dmul
    //   611: dadd
    //   612: dload #5
    //   614: fconst_0
    //   615: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   618: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   621: pop
    //   622: aload #7
    //   624: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   627: ldc 'cnt6'
    //   629: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   632: ldc2_w 5.0
    //   635: dcmpl
    //   636: iflt -> 651
    //   639: aload_0
    //   640: aload #7
    //   642: ldc2_w 10.0
    //   645: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   648: goto -> 658
    //   651: aload_0
    //   652: aload #7
    //   654: dconst_0
    //   655: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   658: aload #35
    //   660: instanceof net/minecraft/world/entity/LivingEntity
    //   663: ifeq -> 729
    //   666: aload #35
    //   668: invokevirtual m_20185_ : ()D
    //   671: aload #35
    //   673: invokevirtual m_20186_ : ()D
    //   676: aload #35
    //   678: invokevirtual m_20206_ : ()F
    //   681: f2d
    //   682: ldc2_w 0.5
    //   685: dmul
    //   686: dadd
    //   687: aload #35
    //   689: invokevirtual m_20189_ : ()D
    //   692: aload #7
    //   694: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   697: aload #7
    //   699: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   702: ldc 'yaw'
    //   704: aload #7
    //   706: invokevirtual m_146908_ : ()F
    //   709: f2d
    //   710: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   713: aload #7
    //   715: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   718: ldc 'pitch'
    //   720: aload #7
    //   722: invokevirtual m_146909_ : ()F
    //   725: f2d
    //   726: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   729: aload #7
    //   731: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   734: ldc 'PRESS_Z'
    //   736: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   739: ifne -> 1349
    //   742: aload #7
    //   744: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   747: ldc 'cnt2'
    //   749: dconst_0
    //   750: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   753: aload #7
    //   755: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   758: ldc 'cnt3'
    //   760: dconst_1
    //   761: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   764: aload #7
    //   766: invokevirtual m_146908_ : ()F
    //   769: f2d
    //   770: dstore #18
    //   772: aload #7
    //   774: invokevirtual m_146909_ : ()F
    //   777: f2d
    //   778: dstore #30
    //   780: aload #7
    //   782: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   785: ldc 'skill'
    //   787: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   790: ldc2_w 2712.0
    //   793: dcmpl
    //   794: ifeq -> 831
    //   797: aload #7
    //   799: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   802: ldc 'skill'
    //   804: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   807: ldc2_w 4705.0
    //   810: dcmpl
    //   811: iflt -> 935
    //   814: aload #7
    //   816: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   819: ldc 'skill'
    //   821: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   824: ldc2_w 4750.0
    //   827: dcmpg
    //   828: ifge -> 935
    //   831: aload #7
    //   833: astore #36
    //   835: aload #36
    //   837: dload #18
    //   839: d2f
    //   840: invokevirtual m_146922_ : (F)V
    //   843: aload #36
    //   845: dload #30
    //   847: ldc2_w 90.0
    //   850: invokestatic max : (DD)D
    //   853: d2f
    //   854: invokevirtual m_146926_ : (F)V
    //   857: aload #36
    //   859: aload #36
    //   861: invokevirtual m_146908_ : ()F
    //   864: invokevirtual m_5618_ : (F)V
    //   867: aload #36
    //   869: aload #36
    //   871: invokevirtual m_146908_ : ()F
    //   874: invokevirtual m_5616_ : (F)V
    //   877: aload #36
    //   879: aload #36
    //   881: invokevirtual m_146908_ : ()F
    //   884: putfield f_19859_ : F
    //   887: aload #36
    //   889: aload #36
    //   891: invokevirtual m_146909_ : ()F
    //   894: putfield f_19860_ : F
    //   897: aload #36
    //   899: instanceof net/minecraft/world/entity/LivingEntity
    //   902: ifeq -> 932
    //   905: aload #36
    //   907: checkcast net/minecraft/world/entity/LivingEntity
    //   910: astore #37
    //   912: aload #37
    //   914: aload #37
    //   916: invokevirtual m_146908_ : ()F
    //   919: putfield f_20884_ : F
    //   922: aload #37
    //   924: aload #37
    //   926: invokevirtual m_146908_ : ()F
    //   929: putfield f_20886_ : F
    //   932: goto -> 1148
    //   935: aload #7
    //   937: invokevirtual m_20096_ : ()Z
    //   940: ifeq -> 1047
    //   943: aload #7
    //   945: astore #36
    //   947: aload #36
    //   949: dload #18
    //   951: d2f
    //   952: invokevirtual m_146922_ : (F)V
    //   955: aload #36
    //   957: dload #30
    //   959: ldc2_w 67.5
    //   962: invokestatic max : (DD)D
    //   965: d2f
    //   966: invokevirtual m_146926_ : (F)V
    //   969: aload #36
    //   971: aload #36
    //   973: invokevirtual m_146908_ : ()F
    //   976: invokevirtual m_5618_ : (F)V
    //   979: aload #36
    //   981: aload #36
    //   983: invokevirtual m_146908_ : ()F
    //   986: invokevirtual m_5616_ : (F)V
    //   989: aload #36
    //   991: aload #36
    //   993: invokevirtual m_146908_ : ()F
    //   996: putfield f_19859_ : F
    //   999: aload #36
    //   1001: aload #36
    //   1003: invokevirtual m_146909_ : ()F
    //   1006: putfield f_19860_ : F
    //   1009: aload #36
    //   1011: instanceof net/minecraft/world/entity/LivingEntity
    //   1014: ifeq -> 1044
    //   1017: aload #36
    //   1019: checkcast net/minecraft/world/entity/LivingEntity
    //   1022: astore #37
    //   1024: aload #37
    //   1026: aload #37
    //   1028: invokevirtual m_146908_ : ()F
    //   1031: putfield f_20884_ : F
    //   1034: aload #37
    //   1036: aload #37
    //   1038: invokevirtual m_146908_ : ()F
    //   1041: putfield f_20886_ : F
    //   1044: goto -> 1148
    //   1047: aload #7
    //   1049: astore #36
    //   1051: aload #36
    //   1053: dload #18
    //   1055: d2f
    //   1056: invokevirtual m_146922_ : (F)V
    //   1059: aload #36
    //   1061: dload #30
    //   1063: ldc2_w 67.5
    //   1066: invokestatic max : (DD)D
    //   1069: d2f
    //   1070: invokevirtual m_146926_ : (F)V
    //   1073: aload #36
    //   1075: aload #36
    //   1077: invokevirtual m_146908_ : ()F
    //   1080: invokevirtual m_5618_ : (F)V
    //   1083: aload #36
    //   1085: aload #36
    //   1087: invokevirtual m_146908_ : ()F
    //   1090: invokevirtual m_5616_ : (F)V
    //   1093: aload #36
    //   1095: aload #36
    //   1097: invokevirtual m_146908_ : ()F
    //   1100: putfield f_19859_ : F
    //   1103: aload #36
    //   1105: aload #36
    //   1107: invokevirtual m_146909_ : ()F
    //   1110: putfield f_19860_ : F
    //   1113: aload #36
    //   1115: instanceof net/minecraft/world/entity/LivingEntity
    //   1118: ifeq -> 1148
    //   1121: aload #36
    //   1123: checkcast net/minecraft/world/entity/LivingEntity
    //   1126: astore #37
    //   1128: aload #37
    //   1130: aload #37
    //   1132: invokevirtual m_146908_ : ()F
    //   1135: putfield f_20884_ : F
    //   1138: aload #37
    //   1140: aload #37
    //   1142: invokevirtual m_146908_ : ()F
    //   1145: putfield f_20886_ : F
    //   1148: aload #7
    //   1150: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1153: ldc 'canFly'
    //   1155: iconst_1
    //   1156: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1159: aload #7
    //   1161: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1164: ldc 'x_power'
    //   1166: aload #7
    //   1168: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1171: getfield f_82479_ : D
    //   1174: ldc2_w 3.0
    //   1177: dmul
    //   1178: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1181: aload #7
    //   1183: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1186: ldc 'y_power'
    //   1188: aload #7
    //   1190: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1193: getfield f_82480_ : D
    //   1196: ldc2_w 3.0
    //   1199: dmul
    //   1200: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1203: aload #7
    //   1205: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1208: ldc 'z_power'
    //   1210: aload #7
    //   1212: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1215: getfield f_82481_ : D
    //   1218: ldc2_w 3.0
    //   1221: dmul
    //   1222: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1225: aload #7
    //   1227: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1230: aload #7
    //   1232: astore #36
    //   1234: aload #36
    //   1236: dload #18
    //   1238: d2f
    //   1239: invokevirtual m_146922_ : (F)V
    //   1242: aload #36
    //   1244: dload #30
    //   1246: d2f
    //   1247: invokevirtual m_146926_ : (F)V
    //   1250: aload #36
    //   1252: aload #36
    //   1254: invokevirtual m_146908_ : ()F
    //   1257: invokevirtual m_5618_ : (F)V
    //   1260: aload #36
    //   1262: aload #36
    //   1264: invokevirtual m_146908_ : ()F
    //   1267: invokevirtual m_5616_ : (F)V
    //   1270: aload #36
    //   1272: aload #36
    //   1274: invokevirtual m_146908_ : ()F
    //   1277: putfield f_19859_ : F
    //   1280: aload #36
    //   1282: aload #36
    //   1284: invokevirtual m_146909_ : ()F
    //   1287: putfield f_19860_ : F
    //   1290: aload #36
    //   1292: instanceof net/minecraft/world/entity/LivingEntity
    //   1295: ifeq -> 1325
    //   1298: aload #36
    //   1300: checkcast net/minecraft/world/entity/LivingEntity
    //   1303: astore #37
    //   1305: aload #37
    //   1307: aload #37
    //   1309: invokevirtual m_146908_ : ()F
    //   1312: putfield f_20884_ : F
    //   1315: aload #37
    //   1317: aload #37
    //   1319: invokevirtual m_146908_ : ()F
    //   1322: putfield f_20886_ : F
    //   1325: aload #7
    //   1327: instanceof net/minecraft/world/entity/LivingEntity
    //   1330: ifeq -> 1349
    //   1333: aload #7
    //   1335: checkcast net/minecraft/world/entity/LivingEntity
    //   1338: astore #36
    //   1340: aload #36
    //   1342: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1345: iconst_1
    //   1346: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1349: aload #7
    //   1351: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1354: ldc_w 'Damage'
    //   1357: ldc2_w 4.0
    //   1360: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1363: aload #7
    //   1365: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1368: goto -> 2606
    //   1371: aload #7
    //   1373: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1376: ldc_w 'cnt4'
    //   1379: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1382: dconst_0
    //   1383: dcmpl
    //   1384: ifeq -> 1409
    //   1387: aload #7
    //   1389: instanceof software/bernie/geckolib/animatable/GeoEntity
    //   1392: ifeq -> 1525
    //   1395: aload #7
    //   1397: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Ljava/lang/String;
    //   1400: ldc_w 'empty'
    //   1403: invokevirtual equals : (Ljava/lang/Object;)Z
    //   1406: ifeq -> 1525
    //   1409: aload #7
    //   1411: instanceof net/minecraft/world/entity/LivingEntity
    //   1414: ifeq -> 1464
    //   1417: aload #7
    //   1419: checkcast net/minecraft/world/entity/LivingEntity
    //   1422: astore #36
    //   1424: aload #36
    //   1426: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1429: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1432: invokevirtual get : ()Ljava/lang/Object;
    //   1435: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1438: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1441: ifeq -> 1464
    //   1444: aload #36
    //   1446: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1449: invokevirtual get : ()Ljava/lang/Object;
    //   1452: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1455: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1458: ldc2_w -8.0
    //   1461: invokevirtual m_22100_ : (D)V
    //   1464: aload #7
    //   1466: instanceof net/minecraft/world/entity/LivingEntity
    //   1469: ifeq -> 1519
    //   1472: aload #7
    //   1474: checkcast net/minecraft/world/entity/LivingEntity
    //   1477: astore #36
    //   1479: aload #36
    //   1481: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1484: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1487: invokevirtual get : ()Ljava/lang/Object;
    //   1490: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1493: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1496: ifeq -> 1519
    //   1499: aload #36
    //   1501: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1504: invokevirtual get : ()Ljava/lang/Object;
    //   1507: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1510: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1513: ldc2_w 2.0
    //   1516: invokevirtual m_22100_ : (D)V
    //   1519: aload_0
    //   1520: aload #7
    //   1522: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1525: aload #7
    //   1527: new net/minecraft/world/phys/Vec3
    //   1530: dup
    //   1531: aload #7
    //   1533: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1536: ldc 'x_power'
    //   1538: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1541: ldc2_w 2.0
    //   1544: dmul
    //   1545: aload #7
    //   1547: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1550: ldc 'y_power'
    //   1552: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1555: ldc2_w 2.0
    //   1558: dmul
    //   1559: aload #7
    //   1561: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1564: ldc 'z_power'
    //   1566: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1569: ldc2_w 2.0
    //   1572: dmul
    //   1573: invokespecial <init> : (DDD)V
    //   1576: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1579: aload #7
    //   1581: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1584: invokevirtual m_7096_ : ()D
    //   1587: dstore #26
    //   1589: aload #7
    //   1591: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1594: invokevirtual m_7098_ : ()D
    //   1597: dstore #22
    //   1599: aload #7
    //   1601: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1604: invokevirtual m_7094_ : ()D
    //   1607: dstore #24
    //   1609: dload #26
    //   1611: dload #26
    //   1613: dmul
    //   1614: dload #22
    //   1616: dload #22
    //   1618: dmul
    //   1619: dadd
    //   1620: dload #24
    //   1622: dload #24
    //   1624: dmul
    //   1625: dadd
    //   1626: invokestatic sqrt : (D)D
    //   1629: dstore #8
    //   1631: dload #8
    //   1633: dconst_0
    //   1634: dcmpl
    //   1635: ifeq -> 1659
    //   1638: dload #26
    //   1640: dload #8
    //   1642: ddiv
    //   1643: dstore #26
    //   1645: dload #22
    //   1647: dload #8
    //   1649: ddiv
    //   1650: dstore #22
    //   1652: dload #24
    //   1654: dload #8
    //   1656: ddiv
    //   1657: dstore #24
    //   1659: aload #7
    //   1661: invokevirtual m_20185_ : ()D
    //   1664: dstore #14
    //   1666: aload #7
    //   1668: invokevirtual m_20186_ : ()D
    //   1671: aload #7
    //   1673: invokevirtual m_20206_ : ()F
    //   1676: f2d
    //   1677: ldc2_w 0.5
    //   1680: dmul
    //   1681: dadd
    //   1682: dstore #28
    //   1684: aload #7
    //   1686: invokevirtual m_20189_ : ()D
    //   1689: dstore #16
    //   1691: aload #7
    //   1693: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1696: ldc_w 'x_knockback'
    //   1699: aload #7
    //   1701: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1704: invokevirtual m_7096_ : ()D
    //   1707: ldc2_w 1.1
    //   1710: dmul
    //   1711: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1714: aload #7
    //   1716: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1719: ldc_w 'y_knockback'
    //   1722: aload #7
    //   1724: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1727: invokevirtual m_7098_ : ()D
    //   1730: ldc2_w 1.1
    //   1733: dmul
    //   1734: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1737: aload #7
    //   1739: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1742: ldc_w 'z_knockback'
    //   1745: aload #7
    //   1747: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1750: invokevirtual m_7094_ : ()D
    //   1753: ldc2_w 1.1
    //   1756: dmul
    //   1757: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1760: iconst_0
    //   1761: istore #34
    //   1763: iconst_0
    //   1764: istore #36
    //   1766: iload #36
    //   1768: dload #8
    //   1770: dconst_1
    //   1771: invokestatic max : (DD)D
    //   1774: d2i
    //   1775: if_icmpge -> 2093
    //   1778: aload #7
    //   1780: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1783: ldc_w 'Damage'
    //   1786: ldc2_w 9.0
    //   1789: dload #20
    //   1791: dmul
    //   1792: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1795: aload #7
    //   1797: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1800: ldc_w 'Range'
    //   1803: ldc2_w 3.0
    //   1806: dload #12
    //   1808: dmul
    //   1809: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1812: aload #7
    //   1814: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1817: ldc_w 'knockback'
    //   1820: ldc2_w 0.6
    //   1823: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1826: aload #7
    //   1828: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1831: ldc_w 'effect'
    //   1834: ldc2_w 5.0
    //   1837: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1840: aload #7
    //   1842: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1845: ldc_w 'projectile_type'
    //   1848: dconst_1
    //   1849: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1852: aload #7
    //   1854: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1857: ldc_w 'attack'
    //   1860: iconst_1
    //   1861: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1864: aload_0
    //   1865: dload #14
    //   1867: dload #28
    //   1869: dload #16
    //   1871: aload #7
    //   1873: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1876: new net/minecraft/world/phys/Vec3
    //   1879: dup
    //   1880: dload #14
    //   1882: dload #28
    //   1884: dload #16
    //   1886: invokespecial <init> : (DDD)V
    //   1889: astore #37
    //   1891: aload_0
    //   1892: ldc net/minecraft/world/entity/Entity
    //   1894: new net/minecraft/world/phys/AABB
    //   1897: dup
    //   1898: aload #37
    //   1900: aload #37
    //   1902: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1905: aload #7
    //   1907: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1910: ldc_w 'Range'
    //   1913: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1916: ldc2_w 2.0
    //   1919: ddiv
    //   1920: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1923: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1928: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1933: astore #38
    //   1935: aload #38
    //   1937: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1942: astore #39
    //   1944: aload #39
    //   1946: invokeinterface hasNext : ()Z
    //   1951: ifeq -> 2036
    //   1954: aload #39
    //   1956: invokeinterface next : ()Ljava/lang/Object;
    //   1961: checkcast net/minecraft/world/entity/Entity
    //   1964: astore #40
    //   1966: aload #7
    //   1968: aload #40
    //   1970: if_acmpeq -> 2033
    //   1973: aload #40
    //   1975: instanceof net/minecraft/world/entity/LivingEntity
    //   1978: ifeq -> 2033
    //   1981: aload #40
    //   1983: invokevirtual m_6084_ : ()Z
    //   1986: ifeq -> 2033
    //   1989: aload #40
    //   1991: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1994: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1997: new net/minecraft/resources/ResourceLocation
    //   2000: dup
    //   2001: ldc_w 'forge:ranged_ammo'
    //   2004: invokespecial <init> : (Ljava/lang/String;)V
    //   2007: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2010: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2013: ifne -> 2033
    //   2016: aload_0
    //   2017: aload #7
    //   2019: aload #40
    //   2021: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   2024: ifeq -> 2033
    //   2027: iconst_1
    //   2028: istore #34
    //   2030: goto -> 2036
    //   2033: goto -> 1944
    //   2036: iload #34
    //   2038: ifeq -> 2066
    //   2041: aload #7
    //   2043: new net/minecraft/world/phys/Vec3
    //   2046: dup
    //   2047: dconst_0
    //   2048: aload #7
    //   2050: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2053: invokevirtual m_7098_ : ()D
    //   2056: dconst_0
    //   2057: invokespecial <init> : (DDD)V
    //   2060: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2063: goto -> 2093
    //   2066: dload #14
    //   2068: dload #26
    //   2070: dadd
    //   2071: dstore #14
    //   2073: dload #28
    //   2075: dload #22
    //   2077: dadd
    //   2078: dstore #28
    //   2080: dload #16
    //   2082: dload #24
    //   2084: dadd
    //   2085: dstore #16
    //   2087: iinc #36, 1
    //   2090: goto -> 1766
    //   2093: aload #7
    //   2095: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2098: ldc_w 'x_knockback'
    //   2101: dconst_0
    //   2102: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2105: aload #7
    //   2107: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2110: ldc_w 'y_knockback'
    //   2113: dconst_0
    //   2114: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2117: aload #7
    //   2119: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2122: ldc_w 'z_knockback'
    //   2125: dconst_0
    //   2126: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2129: aload #7
    //   2131: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2134: ldc_w 'attack'
    //   2137: iconst_1
    //   2138: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2141: aload #7
    //   2143: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2146: ldc_w 'cnt8'
    //   2149: aload #7
    //   2151: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2154: ldc_w 'cnt8'
    //   2157: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2160: aload #7
    //   2162: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2165: ldc_w 'Damage'
    //   2168: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2171: invokestatic max : (DD)D
    //   2174: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2177: aload #7
    //   2179: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2182: ldc 'cnt2'
    //   2184: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2187: ldc2_w 2.0
    //   2190: drem
    //   2191: dconst_1
    //   2192: dcmpl
    //   2193: ifne -> 2240
    //   2196: aload #7
    //   2198: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2201: ldc_w 'cnt4'
    //   2204: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2207: dconst_1
    //   2208: dcmpl
    //   2209: iflt -> 2240
    //   2212: aload #7
    //   2214: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2217: ldc_w 'cnt4'
    //   2220: aload #7
    //   2222: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2225: ldc_w 'cnt4'
    //   2228: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2231: dconst_1
    //   2232: dsub
    //   2233: dconst_1
    //   2234: invokestatic max : (DD)D
    //   2237: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2240: aload #7
    //   2242: invokevirtual m_20096_ : ()Z
    //   2245: ifeq -> 2578
    //   2248: aload #7
    //   2250: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2253: ldc 'cnt2'
    //   2255: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2258: ldc2_w 5.0
    //   2261: dcmpl
    //   2262: ifle -> 2578
    //   2265: aload #7
    //   2267: new net/minecraft/world/phys/Vec3
    //   2270: dup
    //   2271: dconst_0
    //   2272: dconst_0
    //   2273: dconst_0
    //   2274: invokespecial <init> : (DDD)V
    //   2277: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2280: aload #7
    //   2282: instanceof net/minecraft/world/entity/LivingEntity
    //   2285: ifeq -> 2304
    //   2288: aload #7
    //   2290: checkcast net/minecraft/world/entity/LivingEntity
    //   2293: astore #36
    //   2295: aload #36
    //   2297: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   2300: iconst_1
    //   2301: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   2304: aload #7
    //   2306: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2309: ldc 'cnt1'
    //   2311: dconst_1
    //   2312: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2315: aload #7
    //   2317: invokevirtual m_146908_ : ()F
    //   2320: ldc_w 90.0
    //   2323: fadd
    //   2324: f2d
    //   2325: invokestatic toRadians : (D)D
    //   2328: dstore #18
    //   2330: dconst_0
    //   2331: invokestatic toRadians : (D)D
    //   2334: dstore #30
    //   2336: fconst_1
    //   2337: aload #7
    //   2339: invokevirtual m_20205_ : ()F
    //   2342: fmul
    //   2343: f2d
    //   2344: dstore #8
    //   2346: aload #7
    //   2348: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2351: ldc_w 'x_pos'
    //   2354: aload #7
    //   2356: invokevirtual m_20185_ : ()D
    //   2359: dload #18
    //   2361: invokestatic cos : (D)D
    //   2364: dload #30
    //   2366: invokestatic cos : (D)D
    //   2369: dmul
    //   2370: dload #8
    //   2372: dmul
    //   2373: dadd
    //   2374: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2377: aload #7
    //   2379: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2382: ldc_w 'y_pos'
    //   2385: aload #7
    //   2387: invokevirtual m_20186_ : ()D
    //   2390: dload #30
    //   2392: invokestatic sin : (D)D
    //   2395: ldc2_w -1.0
    //   2398: dmul
    //   2399: dload #8
    //   2401: dmul
    //   2402: dadd
    //   2403: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2406: aload #7
    //   2408: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2411: ldc_w 'z_pos'
    //   2414: aload #7
    //   2416: invokevirtual m_20189_ : ()D
    //   2419: dload #18
    //   2421: invokestatic sin : (D)D
    //   2424: dload #30
    //   2426: invokestatic cos : (D)D
    //   2429: dmul
    //   2430: dload #8
    //   2432: dmul
    //   2433: dadd
    //   2434: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2437: aload #7
    //   2439: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2442: ldc_w 'cnt4'
    //   2445: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2448: dconst_0
    //   2449: dcmpl
    //   2450: ifeq -> 2461
    //   2453: aload #7
    //   2455: instanceof software/bernie/geckolib/animatable/GeoEntity
    //   2458: ifeq -> 2606
    //   2461: aload #7
    //   2463: instanceof net/minecraft/world/entity/LivingEntity
    //   2466: ifeq -> 2516
    //   2469: aload #7
    //   2471: checkcast net/minecraft/world/entity/LivingEntity
    //   2474: astore #36
    //   2476: aload #36
    //   2478: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2481: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2484: invokevirtual get : ()Ljava/lang/Object;
    //   2487: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2490: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2493: ifeq -> 2516
    //   2496: aload #36
    //   2498: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2501: invokevirtual get : ()Ljava/lang/Object;
    //   2504: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2507: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2510: ldc2_w 4.0
    //   2513: invokevirtual m_22100_ : (D)V
    //   2516: aload #7
    //   2518: instanceof net/minecraft/world/entity/LivingEntity
    //   2521: ifeq -> 2569
    //   2524: aload #7
    //   2526: checkcast net/minecraft/world/entity/LivingEntity
    //   2529: astore #36
    //   2531: aload #36
    //   2533: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2536: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2539: invokevirtual get : ()Ljava/lang/Object;
    //   2542: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2545: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2548: ifeq -> 2569
    //   2551: aload #36
    //   2553: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2556: invokevirtual get : ()Ljava/lang/Object;
    //   2559: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2562: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2565: dconst_0
    //   2566: invokevirtual m_22100_ : (D)V
    //   2569: aload_0
    //   2570: aload #7
    //   2572: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2575: goto -> 2606
    //   2578: aload #7
    //   2580: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2583: ldc 'cnt2'
    //   2585: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2588: ldc2_w 80.0
    //   2591: dcmpl
    //   2592: ifle -> 2606
    //   2595: aload #7
    //   2597: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2600: ldc 'skill'
    //   2602: dconst_0
    //   2603: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2606: aload #7
    //   2608: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2611: ldc 'cnt1'
    //   2613: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2616: dconst_0
    //   2617: dcmpl
    //   2618: ifeq -> 3774
    //   2621: aload #7
    //   2623: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2626: ldc 'cnt1'
    //   2628: aload #7
    //   2630: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2633: ldc 'cnt1'
    //   2635: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2638: dconst_1
    //   2639: dadd
    //   2640: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2643: aload #7
    //   2645: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2648: ldc 'cnt3'
    //   2650: ldc2_w 4.0
    //   2653: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2656: aload #7
    //   2658: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2661: ldc_w 'cnt4'
    //   2664: aload #7
    //   2666: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2669: ldc_w 'cnt4'
    //   2672: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2675: dconst_1
    //   2676: dadd
    //   2677: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2680: aload #7
    //   2682: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2685: ldc_w 'x_pos'
    //   2688: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2691: dstore #14
    //   2693: aload #7
    //   2695: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2698: ldc_w 'y_pos'
    //   2701: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2704: dstore #28
    //   2706: aload #7
    //   2708: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2711: ldc_w 'z_pos'
    //   2714: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2717: dstore #16
    //   2719: aload #7
    //   2721: instanceof net/minecraft/world/entity/LivingEntity
    //   2724: ifeq -> 2766
    //   2727: aload #7
    //   2729: checkcast net/minecraft/world/entity/LivingEntity
    //   2732: astore #36
    //   2734: aload #36
    //   2736: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2739: invokevirtual m_5776_ : ()Z
    //   2742: ifne -> 2766
    //   2745: aload #36
    //   2747: new net/minecraft/world/effect/MobEffectInstance
    //   2750: dup
    //   2751: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   2754: iconst_2
    //   2755: bipush #9
    //   2757: iconst_0
    //   2758: iconst_0
    //   2759: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2762: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2765: pop
    //   2766: aload #7
    //   2768: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2771: ldc_w 'cnt8'
    //   2774: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2777: invokestatic sqrt : (D)D
    //   2780: dconst_1
    //   2781: invokestatic max : (DD)D
    //   2784: dload #12
    //   2786: dmul
    //   2787: dstore #10
    //   2789: aload #7
    //   2791: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2794: ldc_w 'y_knockback'
    //   2797: ldc2_w 0.5
    //   2800: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2803: aload #7
    //   2805: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2808: ldc 'cnt3'
    //   2810: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2813: dconst_1
    //   2814: dcmpl
    //   2815: ifgt -> 2836
    //   2818: aload #7
    //   2820: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2823: ldc_w 'cnt4'
    //   2826: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2829: ldc2_w 15.0
    //   2832: dcmpl
    //   2833: ifle -> 3727
    //   2836: aload #7
    //   2838: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2841: ldc 'cnt1'
    //   2843: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2846: ldc2_w 9.0
    //   2849: dcmpg
    //   2850: ifgt -> 3696
    //   2853: aload #7
    //   2855: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2858: ldc 'cnt1'
    //   2860: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2863: ldc2_w 2.0
    //   2866: dcmpg
    //   2867: ifgt -> 3228
    //   2870: aload #7
    //   2872: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2875: ldc_w 'cnt4'
    //   2878: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2881: dconst_1
    //   2882: dcmpl
    //   2883: ifne -> 3010
    //   2886: aload #7
    //   2888: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2891: ldc 'cnt1'
    //   2893: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2896: ldc2_w 2.0
    //   2899: dcmpg
    //   2900: ifgt -> 3010
    //   2903: aload_0
    //   2904: instanceof net/minecraft/world/level/Level
    //   2907: ifeq -> 3010
    //   2910: aload_0
    //   2911: checkcast net/minecraft/world/level/Level
    //   2914: astore #36
    //   2916: aload #36
    //   2918: invokevirtual m_5776_ : ()Z
    //   2921: ifne -> 2970
    //   2924: aload #36
    //   2926: aconst_null
    //   2927: dload #14
    //   2929: dload #28
    //   2931: dload #16
    //   2933: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2936: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2939: new net/minecraft/resources/ResourceLocation
    //   2942: dup
    //   2943: ldc_w 'entity.zombie.break_wooden_door'
    //   2946: invokespecial <init> : (Ljava/lang/String;)V
    //   2949: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2954: checkcast net/minecraft/sounds/SoundEvent
    //   2957: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2960: dload #10
    //   2962: d2f
    //   2963: fconst_1
    //   2964: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2967: goto -> 3010
    //   2970: aload #36
    //   2972: dload #14
    //   2974: dload #28
    //   2976: dload #16
    //   2978: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2981: new net/minecraft/resources/ResourceLocation
    //   2984: dup
    //   2985: ldc_w 'entity.zombie.break_wooden_door'
    //   2988: invokespecial <init> : (Ljava/lang/String;)V
    //   2991: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2996: checkcast net/minecraft/sounds/SoundEvent
    //   2999: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3002: dload #10
    //   3004: d2f
    //   3005: fconst_1
    //   3006: iconst_0
    //   3007: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3010: aload_0
    //   3011: instanceof net/minecraft/world/level/Level
    //   3014: ifeq -> 3117
    //   3017: aload_0
    //   3018: checkcast net/minecraft/world/level/Level
    //   3021: astore #36
    //   3023: aload #36
    //   3025: invokevirtual m_5776_ : ()Z
    //   3028: ifne -> 3077
    //   3031: aload #36
    //   3033: aconst_null
    //   3034: dload #14
    //   3036: dload #28
    //   3038: dload #16
    //   3040: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3043: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3046: new net/minecraft/resources/ResourceLocation
    //   3049: dup
    //   3050: ldc_w 'entity.generic.explode'
    //   3053: invokespecial <init> : (Ljava/lang/String;)V
    //   3056: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3061: checkcast net/minecraft/sounds/SoundEvent
    //   3064: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3067: dload #10
    //   3069: d2f
    //   3070: fconst_1
    //   3071: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3074: goto -> 3117
    //   3077: aload #36
    //   3079: dload #14
    //   3081: dload #28
    //   3083: dload #16
    //   3085: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3088: new net/minecraft/resources/ResourceLocation
    //   3091: dup
    //   3092: ldc_w 'entity.generic.explode'
    //   3095: invokespecial <init> : (Ljava/lang/String;)V
    //   3098: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3103: checkcast net/minecraft/sounds/SoundEvent
    //   3106: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3109: dload #10
    //   3111: d2f
    //   3112: fconst_1
    //   3113: iconst_0
    //   3114: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3117: aload_0
    //   3118: instanceof net/minecraft/world/level/Level
    //   3121: ifeq -> 3228
    //   3124: aload_0
    //   3125: checkcast net/minecraft/world/level/Level
    //   3128: astore #36
    //   3130: aload #36
    //   3132: invokevirtual m_5776_ : ()Z
    //   3135: ifne -> 3186
    //   3138: aload #36
    //   3140: aconst_null
    //   3141: dload #14
    //   3143: dload #28
    //   3145: dload #16
    //   3147: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3150: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3153: new net/minecraft/resources/ResourceLocation
    //   3156: dup
    //   3157: ldc_w 'entity.generic.explode'
    //   3160: invokespecial <init> : (Ljava/lang/String;)V
    //   3163: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3168: checkcast net/minecraft/sounds/SoundEvent
    //   3171: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3174: dload #10
    //   3176: d2f
    //   3177: ldc_w 0.75
    //   3180: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3183: goto -> 3228
    //   3186: aload #36
    //   3188: dload #14
    //   3190: dload #28
    //   3192: dload #16
    //   3194: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3197: new net/minecraft/resources/ResourceLocation
    //   3200: dup
    //   3201: ldc_w 'entity.generic.explode'
    //   3204: invokespecial <init> : (Ljava/lang/String;)V
    //   3207: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3212: checkcast net/minecraft/sounds/SoundEvent
    //   3215: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3218: dload #10
    //   3220: d2f
    //   3221: ldc_w 0.75
    //   3224: iconst_0
    //   3225: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3228: aload #7
    //   3230: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3233: ldc 'cnt1'
    //   3235: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3238: ldc2_w 2.0
    //   3241: dload #10
    //   3243: dmul
    //   3244: dcmpg
    //   3245: ifgt -> 3623
    //   3248: aload #7
    //   3250: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3253: ldc 'cnt1'
    //   3255: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3258: ldc2_w 2.0
    //   3261: drem
    //   3262: dconst_0
    //   3263: dcmpl
    //   3264: ifne -> 3468
    //   3267: aload #7
    //   3269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3272: ldc 'cnt6'
    //   3274: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3277: dstore #32
    //   3279: aload #7
    //   3281: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3284: ldc 'cnt6'
    //   3286: ldc2_w -1.0
    //   3289: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3292: aload #7
    //   3294: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3297: ldc_w 'Damage'
    //   3300: ldc2_w 13.0
    //   3303: dload #20
    //   3305: dmul
    //   3306: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3309: aload #7
    //   3311: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3314: ldc_w 'knockback'
    //   3317: ldc2_w 0.75
    //   3320: dload #20
    //   3322: dmul
    //   3323: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3326: aload #7
    //   3328: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3331: ldc_w 'Range'
    //   3334: ldc2_w 5.0
    //   3337: dload #12
    //   3339: dmul
    //   3340: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3343: aload #7
    //   3345: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3348: ldc_w 'effect'
    //   3351: ldc2_w 5.0
    //   3354: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3357: aload #7
    //   3359: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3362: ldc_w 'attack'
    //   3365: iconst_1
    //   3366: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3369: aload_0
    //   3370: dload #14
    //   3372: dload #28
    //   3374: dload #16
    //   3376: aload #7
    //   3378: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3381: aload #7
    //   3383: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3386: ldc 'cnt6'
    //   3388: dload #32
    //   3390: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3393: aload #7
    //   3395: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3398: ldc_w 'BlockDamage'
    //   3401: dconst_1
    //   3402: dload #10
    //   3404: dconst_1
    //   3405: dmul
    //   3406: dadd
    //   3407: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3410: aload #7
    //   3412: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3415: ldc_w 'BlockRange'
    //   3418: ldc2_w 0.5
    //   3421: dload #10
    //   3423: dmul
    //   3424: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3427: aload #7
    //   3429: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3432: ldc_w 'knockback'
    //   3435: ldc2_w 0.75
    //   3438: dload #20
    //   3440: dmul
    //   3441: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3444: aload #7
    //   3446: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3449: ldc_w 'noParticle'
    //   3452: iconst_1
    //   3453: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3456: aload_0
    //   3457: dload #14
    //   3459: dload #28
    //   3461: dload #16
    //   3463: aload #7
    //   3465: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3468: iconst_0
    //   3469: istore #36
    //   3471: iload #36
    //   3473: ldc2_w 8.0
    //   3476: dload #12
    //   3478: dmul
    //   3479: d2i
    //   3480: if_icmpge -> 3547
    //   3483: aload_0
    //   3484: dconst_1
    //   3485: ldc2_w 90.0
    //   3488: dconst_0
    //   3489: ldc2_w 2.0
    //   3492: ldc2_w 4.0
    //   3495: dload #14
    //   3497: dload #14
    //   3499: dload #28
    //   3501: dload #28
    //   3503: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   3506: dconst_0
    //   3507: ldc2_w 2.0
    //   3510: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   3513: dadd
    //   3514: dconst_0
    //   3515: dload #16
    //   3517: dload #16
    //   3519: invokestatic random : ()D
    //   3522: ldc2_w 0.75
    //   3525: dcmpg
    //   3526: ifge -> 3535
    //   3529: ldc_w 'minecraft:crit'
    //   3532: goto -> 3538
    //   3535: ldc_w 'minecraft:cloud'
    //   3538: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   3541: iinc #36, 1
    //   3544: goto -> 3471
    //   3547: iconst_0
    //   3548: istore #36
    //   3550: iload #36
    //   3552: ldc2_w 8.0
    //   3555: dload #12
    //   3557: dmul
    //   3558: d2i
    //   3559: if_icmpge -> 3623
    //   3562: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   3565: dconst_0
    //   3566: ldc2_w 2.5
    //   3569: dload #12
    //   3571: dmul
    //   3572: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   3575: dstore #8
    //   3577: aload_0
    //   3578: dconst_1
    //   3579: ldc2_w 90.0
    //   3582: dload #8
    //   3584: dload #8
    //   3586: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   3589: dconst_1
    //   3590: ldc2_w 8.0
    //   3593: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   3596: dload #14
    //   3598: dload #14
    //   3600: dload #28
    //   3602: dload #28
    //   3604: dconst_1
    //   3605: dadd
    //   3606: dconst_0
    //   3607: dload #16
    //   3609: dload #16
    //   3611: ldc_w 'minecraft:crit'
    //   3614: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   3617: iinc #36, 1
    //   3620: goto -> 3550
    //   3623: aload #7
    //   3625: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3628: ldc 'cnt1'
    //   3630: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3633: ldc2_w 5.0
    //   3636: dcmpl
    //   3637: ifne -> 3762
    //   3640: aload #7
    //   3642: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3645: ldc_w 'BlockRange'
    //   3648: dconst_1
    //   3649: dload #10
    //   3651: dmul
    //   3652: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3655: aload #7
    //   3657: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3660: ldc_w 'BlockDamage'
    //   3663: ldc2_w 0.33
    //   3666: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3669: aload #7
    //   3671: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3674: ldc_w 'noParticle'
    //   3677: iconst_1
    //   3678: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3681: aload_0
    //   3682: dload #14
    //   3684: dload #28
    //   3686: dload #16
    //   3688: aload #7
    //   3690: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3693: goto -> 3762
    //   3696: aload #7
    //   3698: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3701: ldc 'cnt1'
    //   3703: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3706: ldc2_w 17.0
    //   3709: dcmpl
    //   3710: ifle -> 3762
    //   3713: aload #7
    //   3715: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3718: ldc 'skill'
    //   3720: dconst_0
    //   3721: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3724: goto -> 3762
    //   3727: aload #7
    //   3729: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3732: ldc 'cnt1'
    //   3734: dconst_0
    //   3735: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3738: aload #7
    //   3740: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3743: ldc 'cnt2'
    //   3745: ldc2_w 5.0
    //   3748: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3751: aload #7
    //   3753: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3756: ldc 'cnt3'
    //   3758: dconst_1
    //   3759: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3762: aload #7
    //   3764: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3767: ldc_w 'y_knockback'
    //   3770: dconst_0
    //   3771: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3774: return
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
    //   #47	-> 45
    //   #48	-> 48
    //   #49	-> 51
    //   #50	-> 77
    //   #51	-> 113
    //   #52	-> 135
    //   #53	-> 142
    //   #54	-> 198
    //   #55	-> 205
    //   #56	-> 223
    //   #57	-> 230
    //   #58	-> 236
    //   #59	-> 262
    //   #60	-> 277
    //   #61	-> 292
    //   #62	-> 318
    //   #63	-> 338
    //   #64	-> 368
    //   #65	-> 379
    //   #66	-> 386
    //   #67	-> 402
    //   #68	-> 439
    //   #71	-> 450
    //   #72	-> 467
    //   #74	-> 478
    //   #75	-> 493
    //   #78	-> 504
    //   #79	-> 521
    //   #80	-> 545
    //   #81	-> 562
    //   #82	-> 575
    //   #83	-> 596
    //   #86	-> 622
    //   #87	-> 639
    //   #89	-> 651
    //   #91	-> 658
    //   #92	-> 666
    //   #93	-> 697
    //   #94	-> 713
    //   #96	-> 729
    //   #97	-> 742
    //   #98	-> 753
    //   #99	-> 764
    //   #100	-> 772
    //   #101	-> 780
    //   #103	-> 831
    //   #104	-> 835
    //   #105	-> 843
    //   #106	-> 857
    //   #107	-> 867
    //   #108	-> 877
    //   #109	-> 887
    //   #110	-> 897
    //   #111	-> 912
    //   #112	-> 922
    //   #114	-> 932
    //   #116	-> 935
    //   #118	-> 943
    //   #119	-> 947
    //   #120	-> 955
    //   #121	-> 969
    //   #122	-> 979
    //   #123	-> 989
    //   #124	-> 999
    //   #125	-> 1009
    //   #126	-> 1024
    //   #127	-> 1034
    //   #129	-> 1044
    //   #132	-> 1047
    //   #133	-> 1051
    //   #134	-> 1059
    //   #135	-> 1073
    //   #136	-> 1083
    //   #137	-> 1093
    //   #138	-> 1103
    //   #139	-> 1113
    //   #140	-> 1128
    //   #141	-> 1138
    //   #146	-> 1148
    //   #147	-> 1159
    //   #148	-> 1181
    //   #149	-> 1203
    //   #150	-> 1225
    //   #152	-> 1230
    //   #153	-> 1234
    //   #154	-> 1242
    //   #155	-> 1250
    //   #156	-> 1260
    //   #157	-> 1270
    //   #158	-> 1280
    //   #159	-> 1290
    //   #160	-> 1305
    //   #161	-> 1315
    //   #164	-> 1325
    //   #165	-> 1340
    //   #167	-> 1349
    //   #168	-> 1363
    //   #170	-> 1371
    //   #171	-> 1409
    //   #172	-> 1444
    //   #173	-> 1464
    //   #174	-> 1499
    //   #175	-> 1519
    //   #177	-> 1525
    //   #178	-> 1579
    //   #179	-> 1589
    //   #180	-> 1599
    //   #181	-> 1609
    //   #182	-> 1631
    //   #183	-> 1638
    //   #184	-> 1645
    //   #185	-> 1652
    //   #187	-> 1659
    //   #188	-> 1666
    //   #189	-> 1684
    //   #190	-> 1691
    //   #191	-> 1714
    //   #192	-> 1737
    //   #193	-> 1760
    //   #194	-> 1763
    //   #195	-> 1778
    //   #196	-> 1795
    //   #197	-> 1812
    //   #198	-> 1826
    //   #199	-> 1840
    //   #200	-> 1852
    //   #201	-> 1864
    //   #203	-> 1876
    //   #204	-> 1891
    //   #205	-> 1935
    //   #206	-> 1966
    //   #207	-> 1973
    //   #208	-> 1981
    //   #209	-> 2016
    //   #210	-> 2027
    //   #211	-> 2030
    //   #216	-> 2033
    //   #218	-> 2036
    //   #219	-> 2041
    //   #220	-> 2063
    //   #222	-> 2066
    //   #223	-> 2073
    //   #224	-> 2080
    //   #194	-> 2087
    //   #226	-> 2093
    //   #227	-> 2105
    //   #228	-> 2117
    //   #229	-> 2129
    //   #230	-> 2141
    //   #231	-> 2177
    //   #232	-> 2196
    //   #233	-> 2212
    //   #236	-> 2240
    //   #237	-> 2265
    //   #238	-> 2280
    //   #239	-> 2295
    //   #240	-> 2304
    //   #241	-> 2315
    //   #242	-> 2330
    //   #243	-> 2336
    //   #244	-> 2346
    //   #245	-> 2377
    //   #246	-> 2406
    //   #247	-> 2437
    //   #248	-> 2461
    //   #249	-> 2496
    //   #250	-> 2516
    //   #251	-> 2551
    //   #252	-> 2569
    //   #255	-> 2578
    //   #256	-> 2595
    //   #261	-> 2606
    //   #262	-> 2621
    //   #263	-> 2643
    //   #264	-> 2656
    //   #265	-> 2680
    //   #266	-> 2693
    //   #267	-> 2706
    //   #268	-> 2719
    //   #269	-> 2745
    //   #270	-> 2766
    //   #271	-> 2789
    //   #272	-> 2803
    //   #273	-> 2836
    //   #274	-> 2853
    //   #275	-> 2870
    //   #276	-> 2903
    //   #277	-> 2916
    //   #278	-> 2924
    //   #280	-> 2970
    //   #284	-> 3010
    //   #285	-> 3023
    //   #286	-> 3031
    //   #288	-> 3077
    //   #291	-> 3117
    //   #292	-> 3130
    //   #293	-> 3138
    //   #295	-> 3186
    //   #299	-> 3228
    //   #300	-> 3248
    //   #301	-> 3267
    //   #302	-> 3279
    //   #303	-> 3292
    //   #304	-> 3309
    //   #305	-> 3326
    //   #306	-> 3343
    //   #307	-> 3357
    //   #308	-> 3369
    //   #309	-> 3381
    //   #310	-> 3393
    //   #311	-> 3410
    //   #312	-> 3427
    //   #313	-> 3444
    //   #314	-> 3456
    //   #316	-> 3468
    //   #317	-> 3483
    //   #316	-> 3541
    //   #319	-> 3547
    //   #320	-> 3562
    //   #321	-> 3577
    //   #319	-> 3617
    //   #324	-> 3623
    //   #325	-> 3640
    //   #326	-> 3655
    //   #327	-> 3669
    //   #328	-> 3681
    //   #331	-> 3696
    //   #332	-> 3713
    //   #336	-> 3727
    //   #337	-> 3738
    //   #338	-> 3751
    //   #340	-> 3762
    //   #342	-> 3774
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   66	47	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   168	23	36	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   251	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   307	31	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   353	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   417	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   588	34	36	_level	Lnet/minecraft/world/level/Level;
    //   912	20	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   835	97	36	_ent	Lnet/minecraft/world/entity/Entity;
    //   1024	20	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   947	97	36	_ent	Lnet/minecraft/world/entity/Entity;
    //   1128	20	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1051	97	36	_ent	Lnet/minecraft/world/entity/Entity;
    //   1305	20	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1234	91	36	_ent	Lnet/minecraft/world/entity/Entity;
    //   1340	9	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1424	40	36	_livingEntity66	Lnet/minecraft/world/entity/LivingEntity;
    //   1479	40	36	_livingEntity67	Lnet/minecraft/world/entity/LivingEntity;
    //   1966	67	40	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1891	145	37	_center	Lnet/minecraft/world/phys/Vec3;
    //   1935	101	38	_entfound	Ljava/util/List;
    //   1766	327	36	index0	I
    //   2295	9	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2476	40	36	_livingEntity125	Lnet/minecraft/world/entity/LivingEntity;
    //   2531	38	36	_livingEntity126	Lnet/minecraft/world/entity/LivingEntity;
    //   2734	32	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2916	94	36	_level	Lnet/minecraft/world/level/Level;
    //   3023	94	36	_level	Lnet/minecraft/world/level/Level;
    //   3130	98	36	_level	Lnet/minecraft/world/level/Level;
    //   3471	76	36	index1	I
    //   3550	73	36	index2	I
    //   0	3775	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3775	1	x	D
    //   0	3775	3	y	D
    //   0	3775	5	z	D
    //   0	3775	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	3766	8	distance	D
    //   12	3763	10	d	D
    //   15	3760	12	range	D
    //   18	3757	14	x_pos	D
    //   21	3754	16	z_pos	D
    //   24	3751	18	yaw	D
    //   27	3748	20	CNT6	D
    //   30	3745	22	y_power	D
    //   33	3742	24	z_power	D
    //   36	3739	26	x_power	D
    //   39	3736	28	y_pos	D
    //   42	3733	30	pitch	D
    //   45	3730	32	old_cnt6	D
    //   48	3727	34	logic_a	Z
    //   51	3724	35	target_entity	Lnet/minecraft/world/entity/Entity;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1935	101	38	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackOverheadProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */