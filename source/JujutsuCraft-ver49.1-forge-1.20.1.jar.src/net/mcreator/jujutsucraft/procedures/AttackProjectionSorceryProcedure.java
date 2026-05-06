package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.entity.FrameEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AttackProjectionSorceryProcedure {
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
    //   24: dconst_0
    //   25: dstore #14
    //   27: dconst_0
    //   28: dstore #16
    //   30: dconst_0
    //   31: dstore #18
    //   33: dconst_0
    //   34: dstore #20
    //   36: dconst_0
    //   37: dstore #22
    //   39: dconst_0
    //   40: dstore #24
    //   42: dconst_0
    //   43: dstore #26
    //   45: dconst_0
    //   46: dstore #28
    //   48: dconst_0
    //   49: dstore #30
    //   51: dconst_0
    //   52: dstore #32
    //   54: dconst_0
    //   55: dstore #34
    //   57: dconst_0
    //   58: dstore #36
    //   60: dconst_0
    //   61: dstore #38
    //   63: dconst_0
    //   64: dstore #40
    //   66: dconst_0
    //   67: dstore #42
    //   69: dconst_0
    //   70: dstore #44
    //   72: dconst_0
    //   73: dstore #46
    //   75: dconst_0
    //   76: dstore #48
    //   78: dconst_0
    //   79: dstore #50
    //   81: aload #7
    //   83: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   86: ldc 'cnt8'
    //   88: aload #7
    //   90: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   93: ldc 'cnt8'
    //   95: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   98: dconst_1
    //   99: dadd
    //   100: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   103: aload #7
    //   105: instanceof net/minecraft/world/entity/LivingEntity
    //   108: ifeq -> 155
    //   111: aload #7
    //   113: checkcast net/minecraft/world/entity/LivingEntity
    //   116: astore #52
    //   118: aload #52
    //   120: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   123: invokevirtual m_5776_ : ()Z
    //   126: ifne -> 155
    //   129: aload #52
    //   131: new net/minecraft/world/effect/MobEffectInstance
    //   134: dup
    //   135: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PROJECTION_SORCERY : Lnet/minecraftforge/registries/RegistryObject;
    //   138: invokevirtual get : ()Ljava/lang/Object;
    //   141: checkcast net/minecraft/world/effect/MobEffect
    //   144: iconst_5
    //   145: iconst_0
    //   146: iconst_0
    //   147: iconst_0
    //   148: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   151: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   154: pop
    //   155: aload #7
    //   157: instanceof net/minecraft/world/entity/LivingEntity
    //   160: ifeq -> 207
    //   163: aload #7
    //   165: checkcast net/minecraft/world/entity/LivingEntity
    //   168: astore #52
    //   170: aload #52
    //   172: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   175: invokevirtual m_5776_ : ()Z
    //   178: ifne -> 207
    //   181: aload #52
    //   183: new net/minecraft/world/effect/MobEffectInstance
    //   186: dup
    //   187: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.HIGH_SPEED : Lnet/minecraftforge/registries/RegistryObject;
    //   190: invokevirtual get : ()Ljava/lang/Object;
    //   193: checkcast net/minecraft/world/effect/MobEffect
    //   196: iconst_5
    //   197: iconst_0
    //   198: iconst_0
    //   199: iconst_0
    //   200: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   203: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   206: pop
    //   207: aload #7
    //   209: instanceof net/minecraft/world/entity/Mob
    //   212: ifeq -> 230
    //   215: aload #7
    //   217: checkcast net/minecraft/world/entity/Mob
    //   220: astore #52
    //   222: aload #52
    //   224: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   227: goto -> 231
    //   230: aconst_null
    //   231: instanceof net/minecraft/world/entity/LivingEntity
    //   234: istore #11
    //   236: aload #7
    //   238: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   241: ldc 'cnt7'
    //   243: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   246: ldc2_w 10.0
    //   249: dcmpg
    //   250: ifgt -> 3761
    //   253: iload #11
    //   255: ifeq -> 2244
    //   258: aload #7
    //   260: instanceof net/minecraft/world/entity/Mob
    //   263: ifeq -> 281
    //   266: aload #7
    //   268: checkcast net/minecraft/world/entity/Mob
    //   271: astore #52
    //   273: aload #52
    //   275: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   278: goto -> 282
    //   281: aconst_null
    //   282: invokevirtual m_20185_ : ()D
    //   285: dstore #14
    //   287: aload #7
    //   289: instanceof net/minecraft/world/entity/Mob
    //   292: ifeq -> 310
    //   295: aload #7
    //   297: checkcast net/minecraft/world/entity/Mob
    //   300: astore #52
    //   302: aload #52
    //   304: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   307: goto -> 311
    //   310: aconst_null
    //   311: invokevirtual m_20186_ : ()D
    //   314: dstore #16
    //   316: aload #7
    //   318: instanceof net/minecraft/world/entity/Mob
    //   321: ifeq -> 339
    //   324: aload #7
    //   326: checkcast net/minecraft/world/entity/Mob
    //   329: astore #52
    //   331: aload #52
    //   333: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   336: goto -> 340
    //   339: aconst_null
    //   340: invokevirtual m_20189_ : ()D
    //   343: dstore #18
    //   345: dconst_0
    //   346: dstore #26
    //   348: iconst_0
    //   349: istore #52
    //   351: iload #52
    //   353: sipush #255
    //   356: if_icmpge -> 416
    //   359: aload_0
    //   360: dload #14
    //   362: dload #16
    //   364: dload #26
    //   366: dsub
    //   367: dload #18
    //   369: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   372: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   377: invokevirtual m_60815_ : ()Z
    //   380: ifeq -> 386
    //   383: goto -> 416
    //   386: dload #16
    //   388: dload #26
    //   390: dsub
    //   391: dconst_0
    //   392: dcmpg
    //   393: ifge -> 404
    //   396: ldc2_w 255.0
    //   399: dstore #26
    //   401: goto -> 416
    //   404: dload #26
    //   406: dconst_1
    //   407: dadd
    //   408: dstore #26
    //   410: iinc #52, 1
    //   413: goto -> 351
    //   416: new net/minecraft/world/phys/Vec3
    //   419: dup
    //   420: dload_1
    //   421: dload_3
    //   422: dload #5
    //   424: invokespecial <init> : (DDD)V
    //   427: astore #52
    //   429: aload_0
    //   430: ldc net/minecraft/world/entity/Entity
    //   432: new net/minecraft/world/phys/AABB
    //   435: dup
    //   436: aload #52
    //   438: aload #52
    //   440: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   443: ldc2_w 9.0
    //   446: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   449: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   454: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   459: astore #53
    //   461: aload #53
    //   463: invokeinterface iterator : ()Ljava/util/Iterator;
    //   468: astore #54
    //   470: aload #54
    //   472: invokeinterface hasNext : ()Z
    //   477: ifeq -> 606
    //   480: aload #54
    //   482: invokeinterface next : ()Ljava/lang/Object;
    //   487: checkcast net/minecraft/world/entity/Entity
    //   490: astore #55
    //   492: aload #7
    //   494: aload #55
    //   496: if_acmpeq -> 603
    //   499: aload #55
    //   501: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   504: ldc 'Damage'
    //   506: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   509: dconst_0
    //   510: dcmpl
    //   511: ifle -> 565
    //   514: aload #55
    //   516: invokevirtual m_6084_ : ()Z
    //   519: ifeq -> 565
    //   522: aload #55
    //   524: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   527: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   530: new net/minecraft/resources/ResourceLocation
    //   533: dup
    //   534: ldc 'forge:ranged_ammo'
    //   536: invokespecial <init> : (Ljava/lang/String;)V
    //   539: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   542: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   545: ifeq -> 565
    //   548: aload_0
    //   549: aload #7
    //   551: aload #55
    //   553: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   556: ifeq -> 565
    //   559: iconst_1
    //   560: istore #13
    //   562: goto -> 606
    //   565: aload #55
    //   567: instanceof net/minecraft/world/entity/projectile/Projectile
    //   570: ifeq -> 591
    //   573: aload #55
    //   575: checkcast net/minecraft/world/entity/projectile/Projectile
    //   578: astore #56
    //   580: aload #56
    //   582: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   585: invokevirtual m_82553_ : ()D
    //   588: goto -> 592
    //   591: dconst_0
    //   592: dconst_0
    //   593: dcmpl
    //   594: ifle -> 603
    //   597: iconst_1
    //   598: istore #13
    //   600: goto -> 606
    //   603: goto -> 470
    //   606: aload #7
    //   608: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   611: ldc 'cnt7'
    //   613: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   616: dconst_0
    //   617: dcmpg
    //   618: ifgt -> 2279
    //   621: aload_0
    //   622: aload #7
    //   624: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   627: ifeq -> 2279
    //   630: aload #7
    //   632: instanceof net/minecraft/world/entity/Mob
    //   635: ifeq -> 653
    //   638: aload #7
    //   640: checkcast net/minecraft/world/entity/Mob
    //   643: astore #52
    //   645: aload #52
    //   647: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   650: goto -> 654
    //   653: aconst_null
    //   654: invokevirtual m_20185_ : ()D
    //   657: dstore #14
    //   659: aload #7
    //   661: instanceof net/minecraft/world/entity/Mob
    //   664: ifeq -> 682
    //   667: aload #7
    //   669: checkcast net/minecraft/world/entity/Mob
    //   672: astore #53
    //   674: aload #53
    //   676: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   679: goto -> 683
    //   682: aconst_null
    //   683: invokevirtual m_20186_ : ()D
    //   686: aload #7
    //   688: instanceof net/minecraft/world/entity/Mob
    //   691: ifeq -> 709
    //   694: aload #7
    //   696: checkcast net/minecraft/world/entity/Mob
    //   699: astore #52
    //   701: aload #52
    //   703: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   706: goto -> 710
    //   709: aconst_null
    //   710: invokevirtual m_20206_ : ()F
    //   713: f2d
    //   714: ldc2_w 0.75
    //   717: dmul
    //   718: dadd
    //   719: dstore #16
    //   721: aload #7
    //   723: instanceof net/minecraft/world/entity/Mob
    //   726: ifeq -> 744
    //   729: aload #7
    //   731: checkcast net/minecraft/world/entity/Mob
    //   734: astore #52
    //   736: aload #52
    //   738: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   741: goto -> 745
    //   744: aconst_null
    //   745: invokevirtual m_20189_ : ()D
    //   748: dstore #18
    //   750: dload #14
    //   752: dload #16
    //   754: dload #18
    //   756: aload #7
    //   758: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   761: aload #7
    //   763: invokevirtual m_146908_ : ()F
    //   766: f2d
    //   767: dstore #20
    //   769: aload #7
    //   771: invokevirtual m_146909_ : ()F
    //   774: f2d
    //   775: dstore #22
    //   777: aload #7
    //   779: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   782: dstore #48
    //   784: iconst_0
    //   785: istore #9
    //   787: aload #7
    //   789: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   792: ldc 'cnt7'
    //   794: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   797: dconst_0
    //   798: dcmpl
    //   799: iflt -> 1039
    //   802: aload #7
    //   804: instanceof net/minecraft/world/entity/Mob
    //   807: ifeq -> 825
    //   810: aload #7
    //   812: checkcast net/minecraft/world/entity/Mob
    //   815: astore #52
    //   817: aload #52
    //   819: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   822: goto -> 826
    //   825: aconst_null
    //   826: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   829: ldc_w 'skill'
    //   832: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   835: dconst_0
    //   836: dcmpl
    //   837: ifeq -> 915
    //   840: aload #7
    //   842: instanceof net/minecraft/world/entity/Mob
    //   845: ifeq -> 863
    //   848: aload #7
    //   850: checkcast net/minecraft/world/entity/Mob
    //   853: astore #53
    //   855: aload #53
    //   857: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   860: goto -> 864
    //   863: aconst_null
    //   864: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   867: ldc_w 'skill'
    //   870: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   873: dconst_0
    //   874: dcmpl
    //   875: ifeq -> 918
    //   878: aload #7
    //   880: instanceof net/minecraft/world/entity/Mob
    //   883: ifeq -> 901
    //   886: aload #7
    //   888: checkcast net/minecraft/world/entity/Mob
    //   891: astore #54
    //   893: aload #54
    //   895: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   898: goto -> 902
    //   901: aconst_null
    //   902: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   905: ldc 'Damage'
    //   907: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   910: dconst_0
    //   911: dcmpl
    //   912: ifne -> 918
    //   915: iconst_1
    //   916: istore #9
    //   918: aload #7
    //   920: instanceof net/minecraft/world/entity/LivingEntity
    //   923: ifeq -> 958
    //   926: aload #7
    //   928: checkcast net/minecraft/world/entity/LivingEntity
    //   931: astore #52
    //   933: aload #52
    //   935: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   938: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   941: ifeq -> 958
    //   944: aload #52
    //   946: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   949: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   952: invokevirtual m_19564_ : ()I
    //   955: goto -> 959
    //   958: iconst_0
    //   959: i2d
    //   960: ldc2_w 0.75
    //   963: dmul
    //   964: aload #7
    //   966: instanceof net/minecraft/world/entity/Mob
    //   969: ifeq -> 987
    //   972: aload #7
    //   974: checkcast net/minecraft/world/entity/Mob
    //   977: astore #53
    //   979: aload #53
    //   981: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   984: goto -> 988
    //   987: aconst_null
    //   988: astore #55
    //   990: aload #55
    //   992: instanceof net/minecraft/world/entity/LivingEntity
    //   995: ifeq -> 1030
    //   998: aload #55
    //   1000: checkcast net/minecraft/world/entity/LivingEntity
    //   1003: astore #54
    //   1005: aload #54
    //   1007: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1010: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1013: ifeq -> 1030
    //   1016: aload #54
    //   1018: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1021: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1024: invokevirtual m_19564_ : ()I
    //   1027: goto -> 1031
    //   1030: iconst_0
    //   1031: i2d
    //   1032: dcmpl
    //   1033: ifle -> 1039
    //   1036: iconst_1
    //   1037: istore #9
    //   1039: iload #9
    //   1041: ifne -> 1053
    //   1044: dload #48
    //   1046: ldc2_w 32.0
    //   1049: dcmpl
    //   1050: ifle -> 1215
    //   1053: iload #13
    //   1055: ifne -> 1215
    //   1058: aload #7
    //   1060: astore #52
    //   1062: aload #52
    //   1064: dload #20
    //   1066: invokestatic random : ()D
    //   1069: ldc2_w 0.5
    //   1072: dsub
    //   1073: ldc2_w 90.0
    //   1076: dmul
    //   1077: dload #48
    //   1079: ldc2_w 32.0
    //   1082: invokestatic min : (DD)D
    //   1085: ldc2_w 32.0
    //   1088: ddiv
    //   1089: dmul
    //   1090: dadd
    //   1091: d2f
    //   1092: invokevirtual m_146922_ : (F)V
    //   1095: aload #52
    //   1097: dload #22
    //   1099: d2f
    //   1100: invokevirtual m_146926_ : (F)V
    //   1103: aload #52
    //   1105: aload #52
    //   1107: invokevirtual m_146908_ : ()F
    //   1110: invokevirtual m_5618_ : (F)V
    //   1113: aload #52
    //   1115: aload #52
    //   1117: invokevirtual m_146908_ : ()F
    //   1120: invokevirtual m_5616_ : (F)V
    //   1123: aload #52
    //   1125: aload #52
    //   1127: invokevirtual m_146908_ : ()F
    //   1130: putfield f_19859_ : F
    //   1133: aload #52
    //   1135: aload #52
    //   1137: invokevirtual m_146909_ : ()F
    //   1140: putfield f_19860_ : F
    //   1143: aload #52
    //   1145: instanceof net/minecraft/world/entity/LivingEntity
    //   1148: ifeq -> 1178
    //   1151: aload #52
    //   1153: checkcast net/minecraft/world/entity/LivingEntity
    //   1156: astore #53
    //   1158: aload #53
    //   1160: aload #53
    //   1162: invokevirtual m_146908_ : ()F
    //   1165: putfield f_20884_ : F
    //   1168: aload #53
    //   1170: aload #53
    //   1172: invokevirtual m_146908_ : ()F
    //   1175: putfield f_20886_ : F
    //   1178: aload #7
    //   1180: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1183: ldc 'cnt7'
    //   1185: dload #26
    //   1187: ldc2_w 2.0
    //   1190: dcmpl
    //   1191: ifle -> 1207
    //   1194: dload #26
    //   1196: ldc2_w 16.0
    //   1199: dcmpg
    //   1200: ifge -> 1207
    //   1203: iconst_2
    //   1204: goto -> 1208
    //   1207: iconst_1
    //   1208: i2d
    //   1209: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1212: goto -> 2279
    //   1215: aload #7
    //   1217: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1220: ldc 'cnt7'
    //   1222: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1225: dconst_0
    //   1226: dcmpg
    //   1227: iflt -> 1357
    //   1230: aload #7
    //   1232: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1235: ldc 'cnt8'
    //   1237: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1240: ldc2_w 10.0
    //   1243: dcmpg
    //   1244: iflt -> 1322
    //   1247: aload #7
    //   1249: instanceof net/minecraft/world/entity/Mob
    //   1252: ifeq -> 1270
    //   1255: aload #7
    //   1257: checkcast net/minecraft/world/entity/Mob
    //   1260: astore #52
    //   1262: aload #52
    //   1264: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1267: goto -> 1271
    //   1270: aconst_null
    //   1271: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1274: ldc_w 'skill'
    //   1277: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1280: dconst_0
    //   1281: dcmpl
    //   1282: ifeq -> 1331
    //   1285: aload #7
    //   1287: instanceof net/minecraft/world/entity/Mob
    //   1290: ifeq -> 1308
    //   1293: aload #7
    //   1295: checkcast net/minecraft/world/entity/Mob
    //   1298: astore #53
    //   1300: aload #53
    //   1302: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1305: goto -> 1309
    //   1308: aconst_null
    //   1309: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1312: ldc 'Damage'
    //   1314: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1317: dconst_0
    //   1318: dcmpl
    //   1319: ifle -> 1331
    //   1322: dload #48
    //   1324: ldc2_w 6.0
    //   1327: dcmpg
    //   1328: iflt -> 1357
    //   1331: aload #7
    //   1333: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1336: ldc 'cnt8'
    //   1338: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1341: ldc2_w 5.0
    //   1344: dcmpg
    //   1345: ifge -> 1821
    //   1348: dload #48
    //   1350: ldc2_w 3.0
    //   1353: dcmpg
    //   1354: ifge -> 1821
    //   1357: iconst_0
    //   1358: istore #12
    //   1360: iconst_0
    //   1361: istore #57
    //   1363: iload #57
    //   1365: bipush #64
    //   1367: if_icmpge -> 1647
    //   1370: aload #7
    //   1372: astore #58
    //   1374: aload #58
    //   1376: dload #20
    //   1378: ldc2_w 180.0
    //   1381: dadd
    //   1382: invokestatic random : ()D
    //   1385: ldc2_w 0.5
    //   1388: dsub
    //   1389: ldc2_w 270.0
    //   1392: dmul
    //   1393: dadd
    //   1394: d2f
    //   1395: invokevirtual m_146922_ : (F)V
    //   1398: aload #58
    //   1400: ldc_w -45.0
    //   1403: invokevirtual m_146926_ : (F)V
    //   1406: aload #58
    //   1408: aload #58
    //   1410: invokevirtual m_146908_ : ()F
    //   1413: invokevirtual m_5618_ : (F)V
    //   1416: aload #58
    //   1418: aload #58
    //   1420: invokevirtual m_146908_ : ()F
    //   1423: invokevirtual m_5616_ : (F)V
    //   1426: aload #58
    //   1428: aload #58
    //   1430: invokevirtual m_146908_ : ()F
    //   1433: putfield f_19859_ : F
    //   1436: aload #58
    //   1438: aload #58
    //   1440: invokevirtual m_146909_ : ()F
    //   1443: putfield f_19860_ : F
    //   1446: aload #58
    //   1448: instanceof net/minecraft/world/entity/LivingEntity
    //   1451: ifeq -> 1481
    //   1454: aload #58
    //   1456: checkcast net/minecraft/world/entity/LivingEntity
    //   1459: astore #59
    //   1461: aload #59
    //   1463: aload #59
    //   1465: invokevirtual m_146908_ : ()F
    //   1468: putfield f_20884_ : F
    //   1471: aload #59
    //   1473: aload #59
    //   1475: invokevirtual m_146908_ : ()F
    //   1478: putfield f_20886_ : F
    //   1481: aload #7
    //   1483: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1486: new net/minecraft/world/level/ClipContext
    //   1489: dup
    //   1490: aload #7
    //   1492: fconst_1
    //   1493: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1496: aload #7
    //   1498: fconst_1
    //   1499: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1502: aload #7
    //   1504: fconst_1
    //   1505: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1508: ldc2_w 2.0
    //   1511: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1514: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1517: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   1520: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1523: aload #7
    //   1525: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1528: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1531: invokevirtual m_6662_ : ()Lnet/minecraft/world/phys/HitResult$Type;
    //   1534: getstatic net/minecraft/world/phys/HitResult$Type.BLOCK : Lnet/minecraft/world/phys/HitResult$Type;
    //   1537: if_acmpeq -> 1641
    //   1540: aload #7
    //   1542: astore #58
    //   1544: aload #58
    //   1546: aload #7
    //   1548: invokevirtual m_146908_ : ()F
    //   1551: invokevirtual m_146922_ : (F)V
    //   1554: aload #58
    //   1556: fconst_0
    //   1557: invokevirtual m_146926_ : (F)V
    //   1560: aload #58
    //   1562: aload #58
    //   1564: invokevirtual m_146908_ : ()F
    //   1567: invokevirtual m_5618_ : (F)V
    //   1570: aload #58
    //   1572: aload #58
    //   1574: invokevirtual m_146908_ : ()F
    //   1577: invokevirtual m_5616_ : (F)V
    //   1580: aload #58
    //   1582: aload #58
    //   1584: invokevirtual m_146908_ : ()F
    //   1587: putfield f_19859_ : F
    //   1590: aload #58
    //   1592: aload #58
    //   1594: invokevirtual m_146909_ : ()F
    //   1597: putfield f_19860_ : F
    //   1600: aload #58
    //   1602: instanceof net/minecraft/world/entity/LivingEntity
    //   1605: ifeq -> 1635
    //   1608: aload #58
    //   1610: checkcast net/minecraft/world/entity/LivingEntity
    //   1613: astore #59
    //   1615: aload #59
    //   1617: aload #59
    //   1619: invokevirtual m_146908_ : ()F
    //   1622: putfield f_20884_ : F
    //   1625: aload #59
    //   1627: aload #59
    //   1629: invokevirtual m_146908_ : ()F
    //   1632: putfield f_20886_ : F
    //   1635: iconst_1
    //   1636: istore #12
    //   1638: goto -> 1647
    //   1641: iinc #57, 1
    //   1644: goto -> 1363
    //   1647: iload #12
    //   1649: ifne -> 1807
    //   1652: aload #7
    //   1654: astore #57
    //   1656: aload #57
    //   1658: dload #20
    //   1660: invokestatic random : ()D
    //   1663: ldc2_w 0.5
    //   1666: dsub
    //   1667: ldc2_w 90.0
    //   1670: dmul
    //   1671: dload #48
    //   1673: ldc2_w 32.0
    //   1676: invokestatic min : (DD)D
    //   1679: ldc2_w 32.0
    //   1682: ddiv
    //   1683: dmul
    //   1684: dadd
    //   1685: d2f
    //   1686: invokevirtual m_146922_ : (F)V
    //   1689: aload #57
    //   1691: fconst_0
    //   1692: invokevirtual m_146926_ : (F)V
    //   1695: aload #57
    //   1697: aload #57
    //   1699: invokevirtual m_146908_ : ()F
    //   1702: invokevirtual m_5618_ : (F)V
    //   1705: aload #57
    //   1707: aload #57
    //   1709: invokevirtual m_146908_ : ()F
    //   1712: invokevirtual m_5616_ : (F)V
    //   1715: aload #57
    //   1717: aload #57
    //   1719: invokevirtual m_146908_ : ()F
    //   1722: putfield f_19859_ : F
    //   1725: aload #57
    //   1727: aload #57
    //   1729: invokevirtual m_146909_ : ()F
    //   1732: putfield f_19860_ : F
    //   1735: aload #57
    //   1737: instanceof net/minecraft/world/entity/LivingEntity
    //   1740: ifeq -> 1770
    //   1743: aload #57
    //   1745: checkcast net/minecraft/world/entity/LivingEntity
    //   1748: astore #58
    //   1750: aload #58
    //   1752: aload #58
    //   1754: invokevirtual m_146908_ : ()F
    //   1757: putfield f_20884_ : F
    //   1760: aload #58
    //   1762: aload #58
    //   1764: invokevirtual m_146908_ : ()F
    //   1767: putfield f_20886_ : F
    //   1770: aload #7
    //   1772: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1775: ldc 'cnt7'
    //   1777: dload #26
    //   1779: ldc2_w 2.0
    //   1782: dcmpl
    //   1783: ifle -> 1799
    //   1786: dload #26
    //   1788: ldc2_w 16.0
    //   1791: dcmpg
    //   1792: ifge -> 1799
    //   1795: iconst_2
    //   1796: goto -> 1800
    //   1799: iconst_1
    //   1800: i2d
    //   1801: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1804: goto -> 2279
    //   1807: aload #7
    //   1809: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1812: ldc 'cnt7'
    //   1814: dconst_1
    //   1815: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1818: goto -> 2279
    //   1821: aload #7
    //   1823: instanceof net/minecraft/world/entity/Mob
    //   1826: ifeq -> 1844
    //   1829: aload #7
    //   1831: checkcast net/minecraft/world/entity/Mob
    //   1834: astore #54
    //   1836: aload #54
    //   1838: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1841: goto -> 1845
    //   1844: aconst_null
    //   1845: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1848: ldc_w 'skill'
    //   1851: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1854: dconst_0
    //   1855: dcmpl
    //   1856: ifeq -> 1932
    //   1859: aload #7
    //   1861: instanceof net/minecraft/world/entity/Mob
    //   1864: ifeq -> 1882
    //   1867: aload #7
    //   1869: checkcast net/minecraft/world/entity/Mob
    //   1872: astore #55
    //   1874: aload #55
    //   1876: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1879: goto -> 1883
    //   1882: aconst_null
    //   1883: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1886: ldc 'Damage'
    //   1888: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1891: dconst_0
    //   1892: dcmpl
    //   1893: ifle -> 1932
    //   1896: aload #7
    //   1898: instanceof net/minecraft/world/entity/Mob
    //   1901: ifeq -> 1919
    //   1904: aload #7
    //   1906: checkcast net/minecraft/world/entity/Mob
    //   1909: astore #56
    //   1911: aload #56
    //   1913: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1916: goto -> 1920
    //   1919: aconst_null
    //   1920: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1923: ldc_w 'attack'
    //   1926: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1929: ifeq -> 1949
    //   1932: aload #7
    //   1934: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1937: ldc 'cnt8'
    //   1939: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1942: ldc2_w 10.0
    //   1945: dcmpg
    //   1946: ifge -> 2087
    //   1949: aload #7
    //   1951: astore #57
    //   1953: aload #57
    //   1955: dload #20
    //   1957: invokestatic random : ()D
    //   1960: ldc2_w 0.5
    //   1963: dcmpg
    //   1964: ifge -> 1972
    //   1967: bipush #90
    //   1969: goto -> 1974
    //   1972: bipush #-90
    //   1974: i2d
    //   1975: dadd
    //   1976: invokestatic random : ()D
    //   1979: ldc2_w 0.5
    //   1982: dsub
    //   1983: ldc2_w 90.0
    //   1986: dmul
    //   1987: dadd
    //   1988: d2f
    //   1989: invokevirtual m_146922_ : (F)V
    //   1992: aload #57
    //   1994: fconst_0
    //   1995: invokevirtual m_146926_ : (F)V
    //   1998: aload #57
    //   2000: aload #57
    //   2002: invokevirtual m_146908_ : ()F
    //   2005: invokevirtual m_5618_ : (F)V
    //   2008: aload #57
    //   2010: aload #57
    //   2012: invokevirtual m_146908_ : ()F
    //   2015: invokevirtual m_5616_ : (F)V
    //   2018: aload #57
    //   2020: aload #57
    //   2022: invokevirtual m_146908_ : ()F
    //   2025: putfield f_19859_ : F
    //   2028: aload #57
    //   2030: aload #57
    //   2032: invokevirtual m_146909_ : ()F
    //   2035: putfield f_19860_ : F
    //   2038: aload #57
    //   2040: instanceof net/minecraft/world/entity/LivingEntity
    //   2043: ifeq -> 2073
    //   2046: aload #57
    //   2048: checkcast net/minecraft/world/entity/LivingEntity
    //   2051: astore #58
    //   2053: aload #58
    //   2055: aload #58
    //   2057: invokevirtual m_146908_ : ()F
    //   2060: putfield f_20884_ : F
    //   2063: aload #58
    //   2065: aload #58
    //   2067: invokevirtual m_146908_ : ()F
    //   2070: putfield f_20886_ : F
    //   2073: aload #7
    //   2075: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2078: ldc 'cnt7'
    //   2080: dconst_1
    //   2081: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2084: goto -> 2279
    //   2087: aload #7
    //   2089: astore #57
    //   2091: aload #57
    //   2093: dload #20
    //   2095: invokestatic random : ()D
    //   2098: ldc2_w 0.5
    //   2101: dsub
    //   2102: ldc2_w 90.0
    //   2105: dmul
    //   2106: dload #48
    //   2108: ldc2_w 32.0
    //   2111: invokestatic min : (DD)D
    //   2114: ldc2_w 32.0
    //   2117: ddiv
    //   2118: dmul
    //   2119: dadd
    //   2120: d2f
    //   2121: invokevirtual m_146922_ : (F)V
    //   2124: aload #57
    //   2126: dload #22
    //   2128: d2f
    //   2129: invokevirtual m_146926_ : (F)V
    //   2132: aload #57
    //   2134: aload #57
    //   2136: invokevirtual m_146908_ : ()F
    //   2139: invokevirtual m_5618_ : (F)V
    //   2142: aload #57
    //   2144: aload #57
    //   2146: invokevirtual m_146908_ : ()F
    //   2149: invokevirtual m_5616_ : (F)V
    //   2152: aload #57
    //   2154: aload #57
    //   2156: invokevirtual m_146908_ : ()F
    //   2159: putfield f_19859_ : F
    //   2162: aload #57
    //   2164: aload #57
    //   2166: invokevirtual m_146909_ : ()F
    //   2169: putfield f_19860_ : F
    //   2172: aload #57
    //   2174: instanceof net/minecraft/world/entity/LivingEntity
    //   2177: ifeq -> 2207
    //   2180: aload #57
    //   2182: checkcast net/minecraft/world/entity/LivingEntity
    //   2185: astore #58
    //   2187: aload #58
    //   2189: aload #58
    //   2191: invokevirtual m_146908_ : ()F
    //   2194: putfield f_20884_ : F
    //   2197: aload #58
    //   2199: aload #58
    //   2201: invokevirtual m_146908_ : ()F
    //   2204: putfield f_20886_ : F
    //   2207: aload #7
    //   2209: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2212: ldc 'cnt7'
    //   2214: dload #26
    //   2216: ldc2_w 2.0
    //   2219: dcmpl
    //   2220: ifle -> 2236
    //   2223: dload #26
    //   2225: ldc2_w 16.0
    //   2228: dcmpg
    //   2229: ifge -> 2236
    //   2232: iconst_2
    //   2233: goto -> 2237
    //   2236: iconst_1
    //   2237: i2d
    //   2238: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2241: goto -> 2279
    //   2244: aload #7
    //   2246: instanceof net/minecraft/world/entity/player/Player
    //   2249: ifne -> 2279
    //   2252: aload #7
    //   2254: new net/minecraft/world/phys/Vec3
    //   2257: dup
    //   2258: dconst_0
    //   2259: dconst_0
    //   2260: dconst_0
    //   2261: invokespecial <init> : (DDD)V
    //   2264: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2267: aload #7
    //   2269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2272: ldc_w 'skill'
    //   2275: dconst_0
    //   2276: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2279: aload #7
    //   2281: instanceof net/minecraft/world/entity/LivingEntity
    //   2284: ifeq -> 2303
    //   2287: aload #7
    //   2289: checkcast net/minecraft/world/entity/LivingEntity
    //   2292: astore #52
    //   2294: aload #52
    //   2296: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   2299: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2302: pop
    //   2303: aload #7
    //   2305: fconst_0
    //   2306: putfield f_19789_ : F
    //   2309: aload #7
    //   2311: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2314: ldc_w 'x_power'
    //   2317: aload #7
    //   2319: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2322: getfield f_82479_ : D
    //   2325: ldc2_w 3.0
    //   2328: dmul
    //   2329: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2332: aload #7
    //   2334: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2337: ldc_w 'y_power'
    //   2340: aload #7
    //   2342: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2345: getfield f_82480_ : D
    //   2348: ldc2_w 3.0
    //   2351: dmul
    //   2352: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2355: aload #7
    //   2357: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2360: ldc_w 'z_power'
    //   2363: aload #7
    //   2365: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2368: getfield f_82481_ : D
    //   2371: ldc2_w 3.0
    //   2374: dmul
    //   2375: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2378: aload #7
    //   2380: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   2383: iload #11
    //   2385: ifeq -> 2621
    //   2388: aload #7
    //   2390: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2393: ldc 'cnt7'
    //   2395: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2398: ldc2_w 2.0
    //   2401: dcmpl
    //   2402: ifne -> 2621
    //   2405: dload #26
    //   2407: ldc2_w 2.0
    //   2410: dcmpl
    //   2411: ifle -> 2621
    //   2414: dload #26
    //   2416: ldc2_w 16.0
    //   2419: dcmpg
    //   2420: ifge -> 2621
    //   2423: aload #7
    //   2425: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2428: invokevirtual m_7098_ : ()D
    //   2431: ldc2_w -0.05
    //   2434: dcmpl
    //   2435: iflt -> 2621
    //   2438: aload #7
    //   2440: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2443: ldc_w 'canFly'
    //   2446: iconst_1
    //   2447: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2450: aload #7
    //   2452: instanceof net/minecraft/world/entity/Mob
    //   2455: ifeq -> 2473
    //   2458: aload #7
    //   2460: checkcast net/minecraft/world/entity/Mob
    //   2463: astore #52
    //   2465: aload #52
    //   2467: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2470: goto -> 2474
    //   2473: aconst_null
    //   2474: invokevirtual m_20185_ : ()D
    //   2477: aload #7
    //   2479: instanceof net/minecraft/world/entity/Mob
    //   2482: ifeq -> 2500
    //   2485: aload #7
    //   2487: checkcast net/minecraft/world/entity/Mob
    //   2490: astore #53
    //   2492: aload #53
    //   2494: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2497: goto -> 2501
    //   2500: aconst_null
    //   2501: invokevirtual m_20186_ : ()D
    //   2504: aload #7
    //   2506: instanceof net/minecraft/world/entity/Mob
    //   2509: ifeq -> 2527
    //   2512: aload #7
    //   2514: checkcast net/minecraft/world/entity/Mob
    //   2517: astore #52
    //   2519: aload #52
    //   2521: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2524: goto -> 2528
    //   2527: aconst_null
    //   2528: invokevirtual m_20206_ : ()F
    //   2531: fconst_1
    //   2532: fmul
    //   2533: f2d
    //   2534: dadd
    //   2535: aload #7
    //   2537: instanceof net/minecraft/world/entity/Mob
    //   2540: ifeq -> 2558
    //   2543: aload #7
    //   2545: checkcast net/minecraft/world/entity/Mob
    //   2548: astore #52
    //   2550: aload #52
    //   2552: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2555: goto -> 2559
    //   2558: aconst_null
    //   2559: invokevirtual m_20189_ : ()D
    //   2562: aload #7
    //   2564: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   2567: aload #7
    //   2569: new net/minecraft/world/phys/Vec3
    //   2572: dup
    //   2573: aload #7
    //   2575: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2578: ldc_w 'x_power'
    //   2581: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2584: dconst_1
    //   2585: dmul
    //   2586: aload #7
    //   2588: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2591: ldc_w 'y_power'
    //   2594: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2597: dconst_1
    //   2598: dmul
    //   2599: aload #7
    //   2601: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2604: ldc_w 'z_power'
    //   2607: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2610: dconst_1
    //   2611: dmul
    //   2612: invokespecial <init> : (DDD)V
    //   2615: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2618: goto -> 2778
    //   2621: aload #7
    //   2623: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2626: ldc 'cnt8'
    //   2628: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2631: ldc2_w 100.0
    //   2634: dcmpl
    //   2635: ifle -> 2668
    //   2638: aload #7
    //   2640: new net/minecraft/world/phys/Vec3
    //   2643: dup
    //   2644: dconst_0
    //   2645: dconst_0
    //   2646: dconst_0
    //   2647: invokespecial <init> : (DDD)V
    //   2650: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2653: aload #7
    //   2655: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2658: ldc_w 'skill'
    //   2661: dconst_0
    //   2662: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2665: goto -> 2778
    //   2668: aload_0
    //   2669: aload #7
    //   2671: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   2674: ifeq -> 2778
    //   2677: aload_0
    //   2678: instanceof net/minecraft/server/level/ServerLevel
    //   2681: ifeq -> 2716
    //   2684: aload_0
    //   2685: checkcast net/minecraft/server/level/ServerLevel
    //   2688: astore #52
    //   2690: aload #52
    //   2692: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2695: dload_1
    //   2696: dload_3
    //   2697: dload #5
    //   2699: iconst_2
    //   2700: ldc2_w 0.1
    //   2703: ldc2_w 0.1
    //   2706: ldc2_w 0.1
    //   2709: ldc2_w 0.5
    //   2712: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2715: pop
    //   2716: aload #7
    //   2718: new net/minecraft/world/phys/Vec3
    //   2721: dup
    //   2722: aload #7
    //   2724: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2727: ldc_w 'x_power'
    //   2730: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2733: dconst_1
    //   2734: dmul
    //   2735: aload #7
    //   2737: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2740: ldc_w 'y_power'
    //   2743: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2746: dconst_1
    //   2747: dmul
    //   2748: aload #7
    //   2750: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2753: ldc_w 'z_power'
    //   2756: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2759: dconst_1
    //   2760: dmul
    //   2761: invokespecial <init> : (DDD)V
    //   2764: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2767: aload #7
    //   2769: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2772: ldc 'cnt7'
    //   2774: dconst_0
    //   2775: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2778: aload #7
    //   2780: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2783: invokevirtual m_7096_ : ()D
    //   2786: ldc2_w 2.0
    //   2789: invokestatic pow : (DD)D
    //   2792: aload #7
    //   2794: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2797: invokevirtual m_7098_ : ()D
    //   2800: ldc2_w 2.0
    //   2803: invokestatic pow : (DD)D
    //   2806: dadd
    //   2807: aload #7
    //   2809: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2812: invokevirtual m_7094_ : ()D
    //   2815: ldc2_w 2.0
    //   2818: invokestatic pow : (DD)D
    //   2821: dadd
    //   2822: invokestatic sqrt : (D)D
    //   2825: dstore #28
    //   2827: dload #28
    //   2829: ldc2_w 2.0
    //   2832: dmul
    //   2833: dstore #28
    //   2835: dload #28
    //   2837: dconst_0
    //   2838: dcmpl
    //   2839: ifeq -> 3582
    //   2842: aload #7
    //   2844: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2847: invokevirtual m_7096_ : ()D
    //   2850: dload #28
    //   2852: ddiv
    //   2853: dstore #30
    //   2855: aload #7
    //   2857: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2860: invokevirtual m_7098_ : ()D
    //   2863: dload #28
    //   2865: ddiv
    //   2866: dstore #32
    //   2868: aload #7
    //   2870: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2873: invokevirtual m_7094_ : ()D
    //   2876: dload #28
    //   2878: ddiv
    //   2879: dstore #34
    //   2881: iconst_0
    //   2882: istore #52
    //   2884: iload #52
    //   2886: dload #28
    //   2888: dconst_1
    //   2889: invokestatic max : (DD)D
    //   2892: invokestatic round : (D)J
    //   2895: l2i
    //   2896: if_icmpge -> 3582
    //   2899: aload #7
    //   2901: invokevirtual m_20185_ : ()D
    //   2904: dstore #14
    //   2906: aload #7
    //   2908: invokevirtual m_20186_ : ()D
    //   2911: dstore #16
    //   2913: aload #7
    //   2915: invokevirtual m_20189_ : ()D
    //   2918: dstore #18
    //   2920: aload_0
    //   2921: aload #7
    //   2923: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   2926: ldc2_w 3.0
    //   2929: dcmpg
    //   2930: ifge -> 3060
    //   2933: iconst_1
    //   2934: istore #8
    //   2936: aload #7
    //   2938: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   2941: ldc2_w 3.0
    //   2944: dcmpg
    //   2945: ifge -> 2986
    //   2948: iconst_1
    //   2949: istore #10
    //   2951: aload #7
    //   2953: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2956: ldc_w 'cnt_special'
    //   2959: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2962: dconst_0
    //   2963: dcmpl
    //   2964: ifle -> 2986
    //   2967: aload #7
    //   2969: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2972: ldc_w 'cnt_special'
    //   2975: ldc2_w -60.0
    //   2978: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2981: aload #7
    //   2983: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   2986: iload #11
    //   2988: ifeq -> 3052
    //   2991: aload #7
    //   2993: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2996: ldc 'cnt7'
    //   2998: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3001: ldc2_w 2.0
    //   3004: dcmpl
    //   3005: ifne -> 3052
    //   3008: aload #7
    //   3010: invokevirtual m_20186_ : ()D
    //   3013: aload #7
    //   3015: instanceof net/minecraft/world/entity/Mob
    //   3018: ifeq -> 3036
    //   3021: aload #7
    //   3023: checkcast net/minecraft/world/entity/Mob
    //   3026: astore #53
    //   3028: aload #53
    //   3030: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3033: goto -> 3037
    //   3036: aconst_null
    //   3037: invokevirtual m_20186_ : ()D
    //   3040: dconst_1
    //   3041: dadd
    //   3042: dcmpg
    //   3043: ifgt -> 3052
    //   3046: iconst_0
    //   3047: istore #10
    //   3049: iconst_0
    //   3050: istore #8
    //   3052: iload #8
    //   3054: ifeq -> 3060
    //   3057: goto -> 3582
    //   3060: dload #28
    //   3062: dconst_0
    //   3063: dcmpl
    //   3064: ifne -> 3070
    //   3067: goto -> 3582
    //   3070: iconst_1
    //   3071: istore #12
    //   3073: dconst_0
    //   3074: dstore #40
    //   3076: iconst_0
    //   3077: istore #53
    //   3079: iload #53
    //   3081: aload #7
    //   3083: invokevirtual m_20206_ : ()F
    //   3086: fconst_0
    //   3087: fadd
    //   3088: f2d
    //   3089: invokestatic ceil : (D)D
    //   3092: d2i
    //   3093: if_icmpge -> 3174
    //   3096: aload_0
    //   3097: dload #14
    //   3099: dload #30
    //   3101: dadd
    //   3102: dload #16
    //   3104: dload #32
    //   3106: dadd
    //   3107: dload #40
    //   3109: dadd
    //   3110: dload #18
    //   3112: dload #34
    //   3114: dadd
    //   3115: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3118: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   3123: invokevirtual m_60815_ : ()Z
    //   3126: ifne -> 3156
    //   3129: aload_0
    //   3130: dload #14
    //   3132: dload #16
    //   3134: dload #32
    //   3136: dadd
    //   3137: dload #40
    //   3139: dadd
    //   3140: dload #18
    //   3142: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3145: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   3150: invokevirtual m_60815_ : ()Z
    //   3153: ifeq -> 3162
    //   3156: iconst_0
    //   3157: istore #12
    //   3159: goto -> 3174
    //   3162: dload #40
    //   3164: dconst_1
    //   3165: dadd
    //   3166: dstore #40
    //   3168: iinc #53, 1
    //   3171: goto -> 3079
    //   3174: iload #12
    //   3176: ifeq -> 3203
    //   3179: dload #14
    //   3181: dload #30
    //   3183: dadd
    //   3184: dstore #14
    //   3186: dload #16
    //   3188: dload #32
    //   3190: dadd
    //   3191: dstore #16
    //   3193: dload #18
    //   3195: dload #34
    //   3197: dadd
    //   3198: dstore #18
    //   3200: goto -> 3522
    //   3203: iconst_0
    //   3204: istore #12
    //   3206: dconst_0
    //   3207: dstore #36
    //   3209: iconst_0
    //   3210: istore #53
    //   3212: iload #53
    //   3214: dload #28
    //   3216: ldc2_w 2.0
    //   3219: dmul
    //   3220: dconst_1
    //   3221: invokestatic max : (DD)D
    //   3224: invokestatic round : (D)J
    //   3227: l2i
    //   3228: if_icmpge -> 3474
    //   3231: aload_0
    //   3232: dload #14
    //   3234: dload #30
    //   3236: dadd
    //   3237: dload #16
    //   3239: dload #32
    //   3241: dadd
    //   3242: dload #36
    //   3244: dadd
    //   3245: dload #18
    //   3247: dload #34
    //   3249: dadd
    //   3250: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3253: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   3258: invokevirtual m_60815_ : ()Z
    //   3261: ifeq -> 3313
    //   3264: aload_0
    //   3265: dload #14
    //   3267: dload #16
    //   3269: dload #32
    //   3271: dadd
    //   3272: dload #16
    //   3274: invokestatic max : (DD)D
    //   3277: dload #36
    //   3279: dadd
    //   3280: dload #18
    //   3282: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3285: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   3290: invokevirtual m_60815_ : ()Z
    //   3293: ifeq -> 3302
    //   3296: iconst_0
    //   3297: istore #12
    //   3299: goto -> 3474
    //   3302: dload #36
    //   3304: ldc2_w 0.5
    //   3307: dadd
    //   3308: dstore #36
    //   3310: goto -> 3468
    //   3313: iconst_1
    //   3314: istore #12
    //   3316: dconst_0
    //   3317: dstore #40
    //   3319: iconst_0
    //   3320: istore #54
    //   3322: iload #54
    //   3324: aload #7
    //   3326: invokevirtual m_20206_ : ()F
    //   3329: f2d
    //   3330: invokestatic ceil : (D)D
    //   3333: d2i
    //   3334: if_icmpge -> 3454
    //   3337: aload_0
    //   3338: dload #14
    //   3340: dload #30
    //   3342: dadd
    //   3343: dload #16
    //   3345: dload #32
    //   3347: dadd
    //   3348: dload #36
    //   3350: dadd
    //   3351: dload #40
    //   3353: dadd
    //   3354: dload #18
    //   3356: dload #34
    //   3358: dadd
    //   3359: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3362: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   3367: invokevirtual m_60815_ : ()Z
    //   3370: ifne -> 3436
    //   3373: aload_0
    //   3374: dload #14
    //   3376: dload #16
    //   3378: dload #36
    //   3380: dadd
    //   3381: dload #40
    //   3383: dadd
    //   3384: dload #18
    //   3386: dload #34
    //   3388: dadd
    //   3389: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3392: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   3397: invokevirtual m_60815_ : ()Z
    //   3400: ifne -> 3436
    //   3403: aload_0
    //   3404: dload #14
    //   3406: dload #16
    //   3408: dload #32
    //   3410: dadd
    //   3411: dload #36
    //   3413: dadd
    //   3414: dload #40
    //   3416: dadd
    //   3417: dload #18
    //   3419: dload #34
    //   3421: dadd
    //   3422: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3425: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   3430: invokevirtual m_60815_ : ()Z
    //   3433: ifeq -> 3442
    //   3436: iconst_0
    //   3437: istore #12
    //   3439: goto -> 3454
    //   3442: dload #40
    //   3444: dconst_1
    //   3445: dadd
    //   3446: dstore #40
    //   3448: iinc #54, 1
    //   3451: goto -> 3322
    //   3454: iload #12
    //   3456: ifeq -> 3462
    //   3459: goto -> 3474
    //   3462: dload #36
    //   3464: dconst_1
    //   3465: dadd
    //   3466: dstore #36
    //   3468: iinc #53, 1
    //   3471: goto -> 3212
    //   3474: iload #12
    //   3476: ifeq -> 3506
    //   3479: dload #14
    //   3481: dload #30
    //   3483: dadd
    //   3484: dstore #14
    //   3486: dload #16
    //   3488: dload #32
    //   3490: dadd
    //   3491: dload #36
    //   3493: dadd
    //   3494: dstore #16
    //   3496: dload #18
    //   3498: dload #34
    //   3500: dadd
    //   3501: dstore #18
    //   3503: goto -> 3522
    //   3506: aload #7
    //   3508: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3511: ldc 'cnt7'
    //   3513: ldc2_w -1.0
    //   3516: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3519: goto -> 3582
    //   3522: aload #7
    //   3524: astore #53
    //   3526: aload #53
    //   3528: dload #14
    //   3530: dload #16
    //   3532: dload #18
    //   3534: invokevirtual m_6021_ : (DDD)V
    //   3537: aload #53
    //   3539: instanceof net/minecraft/server/level/ServerPlayer
    //   3542: ifeq -> 3576
    //   3545: aload #53
    //   3547: checkcast net/minecraft/server/level/ServerPlayer
    //   3550: astore #54
    //   3552: aload #54
    //   3554: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   3557: dload #14
    //   3559: dload #16
    //   3561: dload #18
    //   3563: aload #53
    //   3565: invokevirtual m_146908_ : ()F
    //   3568: aload #53
    //   3570: invokevirtual m_146909_ : ()F
    //   3573: invokevirtual m_9774_ : (DDDFF)V
    //   3576: iinc #52, 1
    //   3579: goto -> 2884
    //   3582: iload #8
    //   3584: ifeq -> 3761
    //   3587: aload #7
    //   3589: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3592: ldc_w 'cnt1'
    //   3595: ldc2_w 10.0
    //   3598: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3601: aload_0
    //   3602: ldc_w net/mcreator/jujutsucraft/entity/FrameEntity
    //   3605: new net/minecraft/world/phys/Vec3
    //   3608: dup
    //   3609: dload_1
    //   3610: dload_3
    //   3611: dload #5
    //   3613: invokespecial <init> : (DDD)V
    //   3616: ldc2_w 6.0
    //   3619: ldc2_w 6.0
    //   3622: ldc2_w 6.0
    //   3625: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
    //   3628: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   3633: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   3638: invokeinterface isEmpty : ()Z
    //   3643: ifeq -> 3686
    //   3646: iload #10
    //   3648: ifeq -> 3702
    //   3651: aload #7
    //   3653: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3656: ldc_w 'cnt9'
    //   3659: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3662: ldc2_w 4.0
    //   3665: dcmpl
    //   3666: ifgt -> 3686
    //   3669: aload #7
    //   3671: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3674: ldc 'cnt7'
    //   3676: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3679: ldc2_w 2.0
    //   3682: dcmpl
    //   3683: ifne -> 3702
    //   3686: aload #7
    //   3688: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3691: ldc 'cnt7'
    //   3693: ldc2_w 12.0
    //   3696: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3699: goto -> 3741
    //   3702: aload #7
    //   3704: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3707: ldc 'cnt7'
    //   3709: iload #10
    //   3711: ifne -> 3720
    //   3714: ldc2_w 11
    //   3717: goto -> 3737
    //   3720: ldc2_w 10.0
    //   3723: invokestatic random : ()D
    //   3726: ldc2_w 2.0
    //   3729: dmul
    //   3730: invokestatic ceil : (D)D
    //   3733: dadd
    //   3734: invokestatic round : (D)J
    //   3737: l2d
    //   3738: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3741: iload #10
    //   3743: ifeq -> 3761
    //   3746: aload #7
    //   3748: new net/minecraft/world/phys/Vec3
    //   3751: dup
    //   3752: dconst_0
    //   3753: dconst_0
    //   3754: dconst_0
    //   3755: invokespecial <init> : (DDD)V
    //   3758: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   3761: aload #7
    //   3763: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3766: ldc 'cnt7'
    //   3768: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3771: ldc2_w 10.0
    //   3774: dcmpl
    //   3775: ifle -> 4394
    //   3778: aload #7
    //   3780: instanceof net/minecraft/world/entity/LivingEntity
    //   3783: ifeq -> 3824
    //   3786: aload #7
    //   3788: checkcast net/minecraft/world/entity/LivingEntity
    //   3791: astore #52
    //   3793: aload #52
    //   3795: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3798: invokevirtual m_5776_ : ()Z
    //   3801: ifne -> 3824
    //   3804: aload #52
    //   3806: new net/minecraft/world/effect/MobEffectInstance
    //   3809: dup
    //   3810: getstatic net/minecraft/world/effect/MobEffects.f_19598_ : Lnet/minecraft/world/effect/MobEffect;
    //   3813: iconst_2
    //   3814: iconst_2
    //   3815: iconst_0
    //   3816: iconst_0
    //   3817: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   3820: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   3823: pop
    //   3824: aload #7
    //   3826: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3829: ldc_w 'skill'
    //   3832: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3835: dstore #24
    //   3837: aload #7
    //   3839: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3842: ldc_w 'mode'
    //   3845: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3848: dstore #42
    //   3850: aload #7
    //   3852: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3855: ldc 'cnt8'
    //   3857: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3860: dstore #44
    //   3862: aload #7
    //   3864: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3867: ldc_w 'cnt9'
    //   3870: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3873: dstore #46
    //   3875: iload #11
    //   3877: ifeq -> 4011
    //   3880: aload #7
    //   3882: instanceof net/minecraft/world/entity/Mob
    //   3885: ifeq -> 3903
    //   3888: aload #7
    //   3890: checkcast net/minecraft/world/entity/Mob
    //   3893: astore #52
    //   3895: aload #52
    //   3897: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3900: goto -> 3904
    //   3903: aconst_null
    //   3904: invokevirtual m_20185_ : ()D
    //   3907: dstore #14
    //   3909: aload #7
    //   3911: instanceof net/minecraft/world/entity/Mob
    //   3914: ifeq -> 3932
    //   3917: aload #7
    //   3919: checkcast net/minecraft/world/entity/Mob
    //   3922: astore #53
    //   3924: aload #53
    //   3926: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3929: goto -> 3933
    //   3932: aconst_null
    //   3933: invokevirtual m_20186_ : ()D
    //   3936: aload #7
    //   3938: instanceof net/minecraft/world/entity/Mob
    //   3941: ifeq -> 3959
    //   3944: aload #7
    //   3946: checkcast net/minecraft/world/entity/Mob
    //   3949: astore #52
    //   3951: aload #52
    //   3953: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3956: goto -> 3960
    //   3959: aconst_null
    //   3960: invokevirtual m_20206_ : ()F
    //   3963: f2d
    //   3964: ldc2_w 0.75
    //   3967: dmul
    //   3968: dadd
    //   3969: dstore #16
    //   3971: aload #7
    //   3973: instanceof net/minecraft/world/entity/Mob
    //   3976: ifeq -> 3994
    //   3979: aload #7
    //   3981: checkcast net/minecraft/world/entity/Mob
    //   3984: astore #52
    //   3986: aload #52
    //   3988: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   3991: goto -> 3995
    //   3994: aconst_null
    //   3995: invokevirtual m_20189_ : ()D
    //   3998: dstore #18
    //   4000: dload #14
    //   4002: dload #16
    //   4004: dload #18
    //   4006: aload #7
    //   4008: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   4011: aload #7
    //   4013: instanceof net/minecraft/world/entity/LivingEntity
    //   4016: ifeq -> 4064
    //   4019: aload #7
    //   4021: checkcast net/minecraft/world/entity/LivingEntity
    //   4024: astore #52
    //   4026: aload #52
    //   4028: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   4031: invokevirtual get : ()Ljava/lang/Object;
    //   4034: checkcast net/minecraft/world/effect/MobEffect
    //   4037: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4040: ifeq -> 4064
    //   4043: aload #52
    //   4045: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   4048: invokevirtual get : ()Ljava/lang/Object;
    //   4051: checkcast net/minecraft/world/effect/MobEffect
    //   4054: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   4057: invokevirtual m_19557_ : ()I
    //   4060: i2d
    //   4061: goto -> 4065
    //   4064: dconst_0
    //   4065: dstore #50
    //   4067: aload #7
    //   4069: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4072: ldc 'cnt7'
    //   4074: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4077: ldc2_w 11.0
    //   4080: dcmpl
    //   4081: ifne -> 4097
    //   4084: aload_0
    //   4085: dload_1
    //   4086: dload_3
    //   4087: dload #5
    //   4089: aload #7
    //   4091: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   4094: goto -> 4139
    //   4097: aload #7
    //   4099: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4102: ldc 'cnt7'
    //   4104: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4107: ldc2_w 12.0
    //   4110: dcmpl
    //   4111: ifne -> 4127
    //   4114: aload_0
    //   4115: dload_1
    //   4116: dload_3
    //   4117: dload #5
    //   4119: aload #7
    //   4121: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   4124: goto -> 4139
    //   4127: aload #7
    //   4129: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4132: ldc_w 'skill'
    //   4135: dconst_0
    //   4136: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4139: aload #7
    //   4141: instanceof net/minecraft/world/entity/LivingEntity
    //   4144: ifeq -> 4169
    //   4147: aload #7
    //   4149: checkcast net/minecraft/world/entity/LivingEntity
    //   4152: astore #52
    //   4154: aload #52
    //   4156: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   4159: invokevirtual get : ()Ljava/lang/Object;
    //   4162: checkcast net/minecraft/world/effect/MobEffect
    //   4165: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4168: pop
    //   4169: dload #50
    //   4171: dconst_0
    //   4172: dcmpl
    //   4173: ifle -> 4230
    //   4176: aload #7
    //   4178: instanceof net/minecraft/world/entity/LivingEntity
    //   4181: ifeq -> 4230
    //   4184: aload #7
    //   4186: checkcast net/minecraft/world/entity/LivingEntity
    //   4189: astore #52
    //   4191: aload #52
    //   4193: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4196: invokevirtual m_5776_ : ()Z
    //   4199: ifne -> 4230
    //   4202: aload #52
    //   4204: new net/minecraft/world/effect/MobEffectInstance
    //   4207: dup
    //   4208: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   4211: invokevirtual get : ()Ljava/lang/Object;
    //   4214: checkcast net/minecraft/world/effect/MobEffect
    //   4217: dload #50
    //   4219: d2i
    //   4220: iconst_0
    //   4221: iconst_0
    //   4222: iconst_0
    //   4223: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   4226: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   4229: pop
    //   4230: aload #7
    //   4232: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4235: ldc_w 'skill'
    //   4238: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4241: dconst_0
    //   4242: dcmpl
    //   4243: ifne -> 4382
    //   4246: aload #7
    //   4248: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   4251: aload #7
    //   4253: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4256: ldc_w 'skill'
    //   4259: dload #24
    //   4261: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4264: aload #7
    //   4266: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4269: ldc_w 'mode'
    //   4272: dload #42
    //   4274: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4277: aload #7
    //   4279: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4282: ldc 'cnt8'
    //   4284: dload #44
    //   4286: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4289: aload #7
    //   4291: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4294: ldc_w 'cnt9'
    //   4297: dload #46
    //   4299: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4302: aload #7
    //   4304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4307: ldc_w 'cnt9'
    //   4310: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4313: ldc2_w 4.0
    //   4316: dcmpl
    //   4317: ifle -> 4332
    //   4320: aload #7
    //   4322: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4325: ldc_w 'skill'
    //   4328: dconst_0
    //   4329: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4332: aload #7
    //   4334: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4337: ldc 'cnt8'
    //   4339: aload #7
    //   4341: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4344: ldc 'cnt8'
    //   4346: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4349: ldc2_w 20.0
    //   4352: invokestatic min : (DD)D
    //   4355: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4358: aload #7
    //   4360: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4363: ldc_w 'cnt9'
    //   4366: aload #7
    //   4368: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4371: ldc_w 'cnt9'
    //   4374: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4377: dconst_1
    //   4378: dadd
    //   4379: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4382: aload #7
    //   4384: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4387: ldc_w 'attack'
    //   4390: iconst_1
    //   4391: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   4394: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #30	-> 0
    //   #31	-> 5
    //   #32	-> 6
    //   #33	-> 9
    //   #34	-> 12
    //   #35	-> 15
    //   #36	-> 18
    //   #37	-> 21
    //   #38	-> 24
    //   #39	-> 27
    //   #40	-> 30
    //   #41	-> 33
    //   #42	-> 36
    //   #43	-> 39
    //   #44	-> 42
    //   #45	-> 45
    //   #46	-> 48
    //   #47	-> 51
    //   #48	-> 54
    //   #49	-> 57
    //   #50	-> 60
    //   #51	-> 63
    //   #52	-> 66
    //   #53	-> 69
    //   #54	-> 72
    //   #55	-> 75
    //   #56	-> 78
    //   #57	-> 81
    //   #58	-> 103
    //   #59	-> 129
    //   #60	-> 155
    //   #61	-> 181
    //   #62	-> 207
    //   #63	-> 236
    //   #64	-> 253
    //   #65	-> 258
    //   #66	-> 287
    //   #67	-> 316
    //   #68	-> 345
    //   #69	-> 348
    //   #70	-> 359
    //   #71	-> 383
    //   #72	-> 386
    //   #73	-> 396
    //   #74	-> 401
    //   #76	-> 404
    //   #69	-> 410
    //   #79	-> 416
    //   #80	-> 429
    //   #81	-> 461
    //   #82	-> 492
    //   #83	-> 499
    //   #84	-> 548
    //   #85	-> 559
    //   #86	-> 562
    //   #89	-> 565
    //   #90	-> 597
    //   #91	-> 600
    //   #94	-> 603
    //   #96	-> 606
    //   #97	-> 630
    //   #98	-> 659
    //   #99	-> 721
    //   #100	-> 750
    //   #101	-> 761
    //   #102	-> 769
    //   #103	-> 777
    //   #104	-> 784
    //   #105	-> 787
    //   #106	-> 802
    //   #107	-> 840
    //   #108	-> 878
    //   #109	-> 915
    //   #111	-> 918
    //   #112	-> 964
    //   #113	-> 1016
    //   #114	-> 1030
    //   #115	-> 1036
    //   #118	-> 1039
    //   #120	-> 1058
    //   #121	-> 1062
    //   #122	-> 1095
    //   #123	-> 1103
    //   #124	-> 1113
    //   #125	-> 1123
    //   #126	-> 1133
    //   #127	-> 1143
    //   #128	-> 1158
    //   #129	-> 1168
    //   #132	-> 1178
    //   #134	-> 1215
    //   #135	-> 1285
    //   #136	-> 1357
    //   #137	-> 1360
    //   #139	-> 1370
    //   #140	-> 1374
    //   #141	-> 1398
    //   #142	-> 1406
    //   #143	-> 1416
    //   #144	-> 1426
    //   #145	-> 1436
    //   #146	-> 1446
    //   #147	-> 1461
    //   #148	-> 1471
    //   #151	-> 1481
    //   #152	-> 1531
    //   #154	-> 1540
    //   #155	-> 1544
    //   #156	-> 1554
    //   #157	-> 1560
    //   #158	-> 1570
    //   #159	-> 1580
    //   #160	-> 1590
    //   #161	-> 1600
    //   #162	-> 1615
    //   #163	-> 1625
    //   #166	-> 1635
    //   #167	-> 1638
    //   #137	-> 1641
    //   #170	-> 1647
    //   #172	-> 1652
    //   #173	-> 1656
    //   #174	-> 1689
    //   #175	-> 1695
    //   #176	-> 1705
    //   #177	-> 1715
    //   #178	-> 1725
    //   #179	-> 1735
    //   #180	-> 1750
    //   #181	-> 1760
    //   #184	-> 1770
    //   #186	-> 1807
    //   #188	-> 1821
    //   #189	-> 1859
    //   #190	-> 1896
    //   #192	-> 1949
    //   #193	-> 1953
    //   #194	-> 1992
    //   #195	-> 1998
    //   #196	-> 2008
    //   #197	-> 2018
    //   #198	-> 2028
    //   #199	-> 2038
    //   #200	-> 2053
    //   #201	-> 2063
    //   #204	-> 2073
    //   #207	-> 2087
    //   #208	-> 2091
    //   #209	-> 2124
    //   #210	-> 2132
    //   #211	-> 2142
    //   #212	-> 2152
    //   #213	-> 2162
    //   #214	-> 2172
    //   #215	-> 2187
    //   #216	-> 2197
    //   #219	-> 2207
    //   #224	-> 2244
    //   #225	-> 2252
    //   #226	-> 2267
    //   #229	-> 2279
    //   #230	-> 2294
    //   #231	-> 2303
    //   #232	-> 2309
    //   #233	-> 2332
    //   #234	-> 2355
    //   #235	-> 2378
    //   #236	-> 2383
    //   #237	-> 2438
    //   #238	-> 2450
    //   #239	-> 2477
    //   #240	-> 2535
    //   #238	-> 2564
    //   #241	-> 2567
    //   #243	-> 2621
    //   #244	-> 2638
    //   #245	-> 2653
    //   #247	-> 2668
    //   #248	-> 2677
    //   #249	-> 2690
    //   #250	-> 2716
    //   #251	-> 2767
    //   #255	-> 2778
    //   #256	-> 2827
    //   #257	-> 2835
    //   #258	-> 2842
    //   #259	-> 2855
    //   #260	-> 2868
    //   #261	-> 2881
    //   #262	-> 2899
    //   #263	-> 2906
    //   #264	-> 2913
    //   #265	-> 2920
    //   #266	-> 2933
    //   #267	-> 2936
    //   #268	-> 2948
    //   #269	-> 2951
    //   #270	-> 2967
    //   #271	-> 2981
    //   #274	-> 2986
    //   #275	-> 3008
    //   #276	-> 3046
    //   #277	-> 3049
    //   #280	-> 3052
    //   #281	-> 3057
    //   #284	-> 3060
    //   #285	-> 3067
    //   #287	-> 3070
    //   #288	-> 3073
    //   #289	-> 3076
    //   #290	-> 3096
    //   #291	-> 3156
    //   #292	-> 3159
    //   #294	-> 3162
    //   #289	-> 3168
    //   #297	-> 3174
    //   #298	-> 3179
    //   #299	-> 3186
    //   #300	-> 3193
    //   #302	-> 3203
    //   #303	-> 3206
    //   #304	-> 3209
    //   #305	-> 3231
    //   #306	-> 3264
    //   #307	-> 3296
    //   #308	-> 3299
    //   #310	-> 3302
    //   #312	-> 3313
    //   #313	-> 3316
    //   #314	-> 3319
    //   #315	-> 3337
    //   #316	-> 3389
    //   #317	-> 3422
    //   #318	-> 3436
    //   #319	-> 3439
    //   #321	-> 3442
    //   #314	-> 3448
    //   #324	-> 3454
    //   #325	-> 3459
    //   #327	-> 3462
    //   #304	-> 3468
    //   #330	-> 3474
    //   #331	-> 3479
    //   #332	-> 3486
    //   #333	-> 3496
    //   #335	-> 3506
    //   #336	-> 3519
    //   #340	-> 3522
    //   #341	-> 3526
    //   #342	-> 3537
    //   #343	-> 3552
    //   #261	-> 3576
    //   #347	-> 3582
    //   #348	-> 3587
    //   #349	-> 3601
    //   #350	-> 3686
    //   #352	-> 3702
    //   #354	-> 3741
    //   #355	-> 3746
    //   #359	-> 3761
    //   #360	-> 3778
    //   #361	-> 3804
    //   #362	-> 3824
    //   #363	-> 3837
    //   #364	-> 3850
    //   #365	-> 3862
    //   #366	-> 3875
    //   #367	-> 3880
    //   #368	-> 3909
    //   #369	-> 3971
    //   #370	-> 4000
    //   #372	-> 4011
    //   #373	-> 4067
    //   #374	-> 4084
    //   #375	-> 4097
    //   #376	-> 4114
    //   #378	-> 4127
    //   #380	-> 4139
    //   #381	-> 4154
    //   #382	-> 4169
    //   #383	-> 4176
    //   #384	-> 4202
    //   #386	-> 4230
    //   #387	-> 4246
    //   #388	-> 4251
    //   #389	-> 4264
    //   #390	-> 4277
    //   #391	-> 4289
    //   #392	-> 4302
    //   #393	-> 4320
    //   #395	-> 4332
    //   #396	-> 4358
    //   #398	-> 4382
    //   #400	-> 4394
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   118	37	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   170	37	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   222	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   273	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   302	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   331	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   351	65	52	index0	I
    //   580	11	56	_projEnt	Lnet/minecraft/world/entity/projectile/Projectile;
    //   492	111	55	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   429	177	52	_center	Lnet/minecraft/world/phys/Vec3;
    //   461	145	53	_entfound	Ljava/util/List;
    //   645	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   674	8	53	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   701	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   736	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   817	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   855	8	53	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   893	8	54	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   933	25	52	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   979	8	53	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1005	25	54	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1158	20	53	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1062	116	52	_ent	Lnet/minecraft/world/entity/Entity;
    //   1262	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1300	8	53	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1461	20	59	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1374	107	58	_ent	Lnet/minecraft/world/entity/Entity;
    //   1615	20	59	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1544	91	58	_ent	Lnet/minecraft/world/entity/Entity;
    //   1363	284	57	index1	I
    //   1750	20	58	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1656	114	57	_ent	Lnet/minecraft/world/entity/Entity;
    //   1836	8	54	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1874	8	55	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1911	8	56	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2053	20	58	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1953	120	57	_ent	Lnet/minecraft/world/entity/Entity;
    //   2187	20	58	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2091	116	57	_ent	Lnet/minecraft/world/entity/Entity;
    //   2294	9	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2465	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2492	8	53	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2519	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2550	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2690	26	52	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3028	8	53	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   3079	95	53	index3	I
    //   3322	132	54	index5	I
    //   3212	262	53	index4	I
    //   3552	24	54	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   3526	50	53	_ent	Lnet/minecraft/world/entity/Entity;
    //   2884	698	52	index2	I
    //   3793	31	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3895	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   3924	8	53	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   3951	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   3986	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   4026	38	52	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   4154	15	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   4191	39	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	4395	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	4395	1	x	D
    //   0	4395	3	y	D
    //   0	4395	5	z	D
    //   0	4395	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	4386	8	rotate	Z
    //   12	4383	9	berserker	Z
    //   15	4380	10	stop	Z
    //   18	4377	11	targeting	Z
    //   21	4374	12	logic_a	Z
    //   24	4371	13	danger	Z
    //   27	4368	14	x_pos	D
    //   30	4365	16	y_pos	D
    //   33	4362	18	z_pos	D
    //   36	4359	20	yaw	D
    //   39	4356	22	pitch	D
    //   42	4353	24	old_skill	D
    //   45	4350	26	dis	D
    //   48	4347	28	speed	D
    //   51	4344	30	vx	D
    //   54	4341	32	vy	D
    //   57	4338	34	vz	D
    //   60	4335	36	y_fix	D
    //   63	4332	38	rnd	D
    //   66	4329	40	y_fix_height	D
    //   69	4326	42	old_mode	D
    //   72	4323	44	cnt8	D
    //   75	4320	46	cnt9	D
    //   78	4317	48	dis2	D
    //   81	4314	50	distance	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   461	145	53	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackProjectionSorceryProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */