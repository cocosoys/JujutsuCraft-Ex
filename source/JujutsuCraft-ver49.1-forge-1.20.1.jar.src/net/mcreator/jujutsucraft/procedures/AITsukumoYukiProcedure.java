package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AITsukumoYukiProcedure {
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
    //   21: iconst_0
    //   22: istore #18
    //   24: iconst_0
    //   25: istore #19
    //   27: iconst_0
    //   28: istore #20
    //   30: iconst_0
    //   31: istore #21
    //   33: aconst_null
    //   34: astore #22
    //   36: aload #7
    //   38: invokevirtual m_6084_ : ()Z
    //   41: ifeq -> 1735
    //   44: aload #7
    //   46: instanceof net/minecraft/world/entity/Mob
    //   49: ifeq -> 67
    //   52: aload #7
    //   54: checkcast net/minecraft/world/entity/Mob
    //   57: astore #23
    //   59: aload #23
    //   61: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   64: goto -> 68
    //   67: aconst_null
    //   68: instanceof net/minecraft/world/entity/LivingEntity
    //   71: ifeq -> 246
    //   74: aload #7
    //   76: instanceof net/minecraft/world/entity/Mob
    //   79: ifeq -> 97
    //   82: aload #7
    //   84: checkcast net/minecraft/world/entity/Mob
    //   87: astore #24
    //   89: aload #24
    //   91: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   94: goto -> 98
    //   97: aconst_null
    //   98: astore #27
    //   100: aload #27
    //   102: instanceof net/minecraft/world/entity/LivingEntity
    //   105: ifeq -> 140
    //   108: aload #27
    //   110: checkcast net/minecraft/world/entity/LivingEntity
    //   113: astore #25
    //   115: aload #25
    //   117: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   120: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   123: ifeq -> 140
    //   126: aload #25
    //   128: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   131: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   134: invokevirtual m_19564_ : ()I
    //   137: goto -> 141
    //   140: iconst_0
    //   141: i2d
    //   142: ldc2_w 0.75
    //   145: dmul
    //   146: aload #7
    //   148: instanceof net/minecraft/world/entity/LivingEntity
    //   151: ifeq -> 186
    //   154: aload #7
    //   156: checkcast net/minecraft/world/entity/LivingEntity
    //   159: astore #26
    //   161: aload #26
    //   163: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   166: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   169: ifeq -> 186
    //   172: aload #26
    //   174: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   177: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   180: invokevirtual m_19564_ : ()I
    //   183: goto -> 187
    //   186: iconst_0
    //   187: i2d
    //   188: dcmpg
    //   189: ifgt -> 246
    //   192: aload #7
    //   194: instanceof net/minecraft/world/entity/LivingEntity
    //   197: ifeq -> 246
    //   200: aload #7
    //   202: checkcast net/minecraft/world/entity/LivingEntity
    //   205: astore #27
    //   207: aload #27
    //   209: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   212: invokevirtual m_5776_ : ()Z
    //   215: ifne -> 246
    //   218: aload #27
    //   220: new net/minecraft/world/effect/MobEffectInstance
    //   223: dup
    //   224: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   227: invokevirtual get : ()Ljava/lang/Object;
    //   230: checkcast net/minecraft/world/effect/MobEffect
    //   233: bipush #10
    //   235: bipush #9
    //   237: iconst_0
    //   238: iconst_0
    //   239: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   242: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   245: pop
    //   246: aload_0
    //   247: dload_1
    //   248: dload_3
    //   249: dload #5
    //   251: aload #7
    //   253: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   256: aload #7
    //   258: instanceof net/minecraft/world/entity/LivingEntity
    //   261: ifeq -> 282
    //   264: aload #7
    //   266: checkcast net/minecraft/world/entity/LivingEntity
    //   269: astore #23
    //   271: aload #23
    //   273: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   276: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   279: ifne -> 330
    //   282: aload #7
    //   284: instanceof net/minecraft/world/entity/LivingEntity
    //   287: ifeq -> 330
    //   290: aload #7
    //   292: checkcast net/minecraft/world/entity/LivingEntity
    //   295: astore #24
    //   297: aload #24
    //   299: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   302: invokevirtual m_5776_ : ()Z
    //   305: ifne -> 330
    //   308: aload #24
    //   310: new net/minecraft/world/effect/MobEffectInstance
    //   313: dup
    //   314: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   317: ldc 2147483647
    //   319: bipush #18
    //   321: iconst_0
    //   322: iconst_0
    //   323: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   326: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   329: pop
    //   330: aload #7
    //   332: instanceof net/minecraft/world/entity/LivingEntity
    //   335: ifeq -> 356
    //   338: aload #7
    //   340: checkcast net/minecraft/world/entity/LivingEntity
    //   343: astore #23
    //   345: aload #23
    //   347: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   350: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   353: ifne -> 403
    //   356: aload #7
    //   358: instanceof net/minecraft/world/entity/LivingEntity
    //   361: ifeq -> 403
    //   364: aload #7
    //   366: checkcast net/minecraft/world/entity/LivingEntity
    //   369: astore #24
    //   371: aload #24
    //   373: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   376: invokevirtual m_5776_ : ()Z
    //   379: ifne -> 403
    //   382: aload #24
    //   384: new net/minecraft/world/effect/MobEffectInstance
    //   387: dup
    //   388: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   391: ldc 2147483647
    //   393: iconst_3
    //   394: iconst_0
    //   395: iconst_0
    //   396: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   399: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   402: pop
    //   403: aload #7
    //   405: instanceof net/minecraft/world/entity/Mob
    //   408: ifeq -> 426
    //   411: aload #7
    //   413: checkcast net/minecraft/world/entity/Mob
    //   416: astore #23
    //   418: aload #23
    //   420: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   423: goto -> 427
    //   426: aconst_null
    //   427: instanceof net/minecraft/world/entity/LivingEntity
    //   430: ifeq -> 1724
    //   433: aload #7
    //   435: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   438: ldc 'cnt_x'
    //   440: aload #7
    //   442: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   445: ldc 'cnt_x'
    //   447: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   450: dconst_1
    //   451: dadd
    //   452: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   455: aload #7
    //   457: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   460: ldc 'cnt_x'
    //   462: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   465: ldc2_w 10.0
    //   468: dcmpl
    //   469: ifle -> 1735
    //   472: aload #7
    //   474: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   477: ldc 'skill'
    //   479: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   482: dconst_0
    //   483: dcmpl
    //   484: ifne -> 1735
    //   487: aload #7
    //   489: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   492: ldc 'cnt_x'
    //   494: dconst_0
    //   495: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   498: aload #7
    //   500: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   503: aload #7
    //   505: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   508: ifeq -> 565
    //   511: aload #7
    //   513: instanceof net/minecraft/world/entity/LivingEntity
    //   516: ifeq -> 565
    //   519: aload #7
    //   521: checkcast net/minecraft/world/entity/LivingEntity
    //   524: astore #24
    //   526: aload #24
    //   528: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   531: invokevirtual m_5776_ : ()Z
    //   534: ifne -> 565
    //   537: aload #24
    //   539: new net/minecraft/world/effect/MobEffectInstance
    //   542: dup
    //   543: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   546: invokevirtual get : ()Ljava/lang/Object;
    //   549: checkcast net/minecraft/world/effect/MobEffect
    //   552: ldc 2147483647
    //   554: bipush #9
    //   556: iconst_0
    //   557: iconst_0
    //   558: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   561: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   564: pop
    //   565: aload_0
    //   566: aload #7
    //   568: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   571: istore #18
    //   573: aload #7
    //   575: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   578: istore #19
    //   580: aload_0
    //   581: dload_1
    //   582: dload_3
    //   583: dload #5
    //   585: aload #7
    //   587: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   590: istore #20
    //   592: aload #7
    //   594: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   597: dstore #14
    //   599: aload #7
    //   601: instanceof net/minecraft/world/entity/LivingEntity
    //   604: ifeq -> 631
    //   607: aload #7
    //   609: checkcast net/minecraft/world/entity/LivingEntity
    //   612: astore #24
    //   614: aload #24
    //   616: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   619: invokevirtual get : ()Ljava/lang/Object;
    //   622: checkcast net/minecraft/world/effect/MobEffect
    //   625: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   628: ifne -> 722
    //   631: aload #7
    //   633: instanceof net/minecraft/world/entity/Mob
    //   636: ifeq -> 654
    //   639: aload #7
    //   641: checkcast net/minecraft/world/entity/Mob
    //   644: astore #25
    //   646: aload #25
    //   648: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   651: goto -> 655
    //   654: aconst_null
    //   655: astore #27
    //   657: aload #27
    //   659: instanceof net/minecraft/world/entity/Mob
    //   662: ifeq -> 680
    //   665: aload #27
    //   667: checkcast net/minecraft/world/entity/Mob
    //   670: astore #26
    //   672: aload #26
    //   674: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   677: goto -> 681
    //   680: aconst_null
    //   681: instanceof net/mcreator/jujutsucraft/entity/GarudaEntity
    //   684: ifne -> 706
    //   687: invokestatic random : ()D
    //   690: ldc2_w 0.15
    //   693: dcmpg
    //   694: ifge -> 722
    //   697: dload #14
    //   699: ldc2_w 8.0
    //   702: dcmpg
    //   703: ifge -> 722
    //   706: ldc2_w 4.0
    //   709: dstore #8
    //   711: dconst_1
    //   712: dstore #12
    //   714: ldc2_w 50.0
    //   717: dstore #10
    //   719: goto -> 1241
    //   722: iload #19
    //   724: ifeq -> 742
    //   727: invokestatic random : ()D
    //   730: ldc2_w 0.75
    //   733: dcmpl
    //   734: ifgt -> 747
    //   737: iload #18
    //   739: ifeq -> 747
    //   742: iload #20
    //   744: ifeq -> 1241
    //   747: iload #20
    //   749: ifeq -> 768
    //   752: dconst_0
    //   753: dstore #12
    //   755: ldc2_w 20.0
    //   758: dstore #10
    //   760: ldc2_w 20.0
    //   763: dstore #8
    //   765: goto -> 1241
    //   768: iload #18
    //   770: ifne -> 794
    //   773: iload #19
    //   775: ifeq -> 794
    //   778: ldc2_w 6.0
    //   781: dstore #8
    //   783: dconst_0
    //   784: dstore #12
    //   786: ldc2_w 38.0
    //   789: dstore #10
    //   791: goto -> 1241
    //   794: aload #7
    //   796: instanceof net/minecraft/world/entity/LivingEntity
    //   799: ifeq -> 817
    //   802: aload #7
    //   804: checkcast net/minecraft/world/entity/LivingEntity
    //   807: astore #28
    //   809: aload #28
    //   811: invokevirtual m_21223_ : ()F
    //   814: goto -> 819
    //   817: ldc -1.0
    //   819: aload #7
    //   821: instanceof net/minecraft/world/entity/LivingEntity
    //   824: ifeq -> 842
    //   827: aload #7
    //   829: checkcast net/minecraft/world/entity/LivingEntity
    //   832: astore #27
    //   834: aload #27
    //   836: invokevirtual m_21233_ : ()F
    //   839: goto -> 844
    //   842: ldc -1.0
    //   844: fdiv
    //   845: f2d
    //   846: dstore #16
    //   848: dload #16
    //   850: ldc2_w 0.3
    //   853: dcmpl
    //   854: iflt -> 868
    //   857: aload #7
    //   859: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   862: ldc 'flag1'
    //   864: iconst_0
    //   865: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   868: aload #7
    //   870: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   873: ldc 'flag1'
    //   875: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   878: ifne -> 1039
    //   881: dload #16
    //   883: ldc2_w 0.3
    //   886: dcmpg
    //   887: ifge -> 1039
    //   890: dload #14
    //   892: ldc2_w 32.0
    //   895: dcmpg
    //   896: ifge -> 1039
    //   899: aload #7
    //   901: instanceof net/minecraft/world/entity/LivingEntity
    //   904: ifeq -> 939
    //   907: aload #7
    //   909: checkcast net/minecraft/world/entity/LivingEntity
    //   912: astore #27
    //   914: aload #27
    //   916: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   919: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   922: ifeq -> 939
    //   925: aload #27
    //   927: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   930: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   933: invokevirtual m_19564_ : ()I
    //   936: goto -> 940
    //   939: iconst_0
    //   940: i2d
    //   941: ldc2_w 0.75
    //   944: dmul
    //   945: aload #7
    //   947: instanceof net/minecraft/world/entity/Mob
    //   950: ifeq -> 968
    //   953: aload #7
    //   955: checkcast net/minecraft/world/entity/Mob
    //   958: astore #28
    //   960: aload #28
    //   962: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   965: goto -> 969
    //   968: aconst_null
    //   969: astore #30
    //   971: aload #30
    //   973: instanceof net/minecraft/world/entity/LivingEntity
    //   976: ifeq -> 1011
    //   979: aload #30
    //   981: checkcast net/minecraft/world/entity/LivingEntity
    //   984: astore #29
    //   986: aload #29
    //   988: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   991: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   994: ifeq -> 1011
    //   997: aload #29
    //   999: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1002: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1005: invokevirtual m_19564_ : ()I
    //   1008: goto -> 1012
    //   1011: iconst_0
    //   1012: i2d
    //   1013: dcmpg
    //   1014: ifgt -> 1039
    //   1017: aload #7
    //   1019: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1022: ldc 'flag1'
    //   1024: iconst_1
    //   1025: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1028: dconst_0
    //   1029: dstore #12
    //   1031: ldc2_w 10.0
    //   1034: dstore #8
    //   1036: dconst_0
    //   1037: dstore #10
    //   1039: dload #8
    //   1041: dconst_0
    //   1042: dcmpl
    //   1043: ifne -> 1241
    //   1046: iconst_0
    //   1047: istore #27
    //   1049: iload #27
    //   1051: bipush #64
    //   1053: if_icmpge -> 1241
    //   1056: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1059: iconst_5
    //   1060: bipush #7
    //   1062: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
    //   1065: i2d
    //   1066: dstore #8
    //   1068: dload #8
    //   1070: ldc2_w 7.0
    //   1073: dcmpl
    //   1074: ifne -> 1082
    //   1077: ldc2_w 20.0
    //   1080: dstore #8
    //   1082: dload #8
    //   1084: ldc2_w 5.0
    //   1087: dcmpl
    //   1088: ifne -> 1129
    //   1091: iload #19
    //   1093: ifeq -> 1129
    //   1096: dconst_0
    //   1097: dstore #12
    //   1099: ldc2_w 250.0
    //   1102: dstore #10
    //   1104: invokestatic random : ()D
    //   1107: ldc2_w 0.66
    //   1110: dcmpg
    //   1111: ifge -> 1117
    //   1114: goto -> 1235
    //   1117: dload #14
    //   1119: ldc2_w 6.0
    //   1122: dcmpg
    //   1123: ifge -> 1241
    //   1126: goto -> 1235
    //   1129: dload #8
    //   1131: ldc2_w 6.0
    //   1134: dcmpl
    //   1135: ifne -> 1154
    //   1138: iload #19
    //   1140: ifeq -> 1154
    //   1143: dconst_0
    //   1144: dstore #12
    //   1146: ldc2_w 38.0
    //   1149: dstore #10
    //   1151: goto -> 1241
    //   1154: dload #8
    //   1156: ldc2_w 20.0
    //   1159: dcmpl
    //   1160: ifne -> 1232
    //   1163: dconst_0
    //   1164: dstore #12
    //   1166: ldc2_w 20.0
    //   1169: dstore #10
    //   1171: invokestatic random : ()D
    //   1174: ldc2_w 0.075
    //   1177: dcmpl
    //   1178: ifgt -> 1235
    //   1181: aload #7
    //   1183: instanceof net/minecraft/world/entity/LivingEntity
    //   1186: ifeq -> 1216
    //   1189: aload #7
    //   1191: checkcast net/minecraft/world/entity/LivingEntity
    //   1194: astore #28
    //   1196: aload #28
    //   1198: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   1201: invokevirtual get : ()Ljava/lang/Object;
    //   1204: checkcast net/minecraft/world/effect/MobEffect
    //   1207: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1210: ifeq -> 1216
    //   1213: goto -> 1235
    //   1216: aload_0
    //   1217: dload_1
    //   1218: dload_3
    //   1219: dload #5
    //   1221: aload #7
    //   1223: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   1226: ifeq -> 1241
    //   1229: goto -> 1235
    //   1232: dconst_0
    //   1233: dstore #8
    //   1235: iinc #27, 1
    //   1238: goto -> 1049
    //   1241: dload #8
    //   1243: dconst_0
    //   1244: dcmpl
    //   1245: ifle -> 1715
    //   1248: aload #7
    //   1250: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1253: ldc 'skill'
    //   1255: ldc2_w 900.0
    //   1258: dload #8
    //   1260: dadd
    //   1261: invokestatic round : (D)J
    //   1264: l2d
    //   1265: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1268: aload #7
    //   1270: instanceof net/minecraft/world/entity/LivingEntity
    //   1273: ifeq -> 1321
    //   1276: aload #7
    //   1278: checkcast net/minecraft/world/entity/LivingEntity
    //   1281: astore #24
    //   1283: aload #24
    //   1285: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1288: invokevirtual m_5776_ : ()Z
    //   1291: ifne -> 1321
    //   1294: aload #24
    //   1296: new net/minecraft/world/effect/MobEffectInstance
    //   1299: dup
    //   1300: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1303: invokevirtual get : ()Ljava/lang/Object;
    //   1306: checkcast net/minecraft/world/effect/MobEffect
    //   1309: ldc 2147483647
    //   1311: iconst_0
    //   1312: iconst_0
    //   1313: iconst_0
    //   1314: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1317: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1320: pop
    //   1321: dload #12
    //   1323: dconst_0
    //   1324: dcmpl
    //   1325: ifle -> 1385
    //   1328: aload #7
    //   1330: instanceof net/minecraft/world/entity/LivingEntity
    //   1333: ifeq -> 1382
    //   1336: aload #7
    //   1338: checkcast net/minecraft/world/entity/LivingEntity
    //   1341: astore #24
    //   1343: aload #24
    //   1345: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1348: invokevirtual m_5776_ : ()Z
    //   1351: ifne -> 1382
    //   1354: aload #24
    //   1356: new net/minecraft/world/effect/MobEffectInstance
    //   1359: dup
    //   1360: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1363: invokevirtual get : ()Ljava/lang/Object;
    //   1366: checkcast net/minecraft/world/effect/MobEffect
    //   1369: dload #10
    //   1371: d2i
    //   1372: iconst_0
    //   1373: iconst_0
    //   1374: iconst_0
    //   1375: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1378: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1381: pop
    //   1382: goto -> 1439
    //   1385: aload #7
    //   1387: instanceof net/minecraft/world/entity/LivingEntity
    //   1390: ifeq -> 1439
    //   1393: aload #7
    //   1395: checkcast net/minecraft/world/entity/LivingEntity
    //   1398: astore #24
    //   1400: aload #24
    //   1402: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1405: invokevirtual m_5776_ : ()Z
    //   1408: ifne -> 1439
    //   1411: aload #24
    //   1413: new net/minecraft/world/effect/MobEffectInstance
    //   1416: dup
    //   1417: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1420: invokevirtual get : ()Ljava/lang/Object;
    //   1423: checkcast net/minecraft/world/effect/MobEffect
    //   1426: dload #10
    //   1428: d2i
    //   1429: iconst_0
    //   1430: iconst_0
    //   1431: iconst_0
    //   1432: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1435: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1438: pop
    //   1439: dload #8
    //   1441: ldc2_w 4.0
    //   1444: dcmpl
    //   1445: ifeq -> 1457
    //   1448: dload #8
    //   1450: ldc2_w 5.0
    //   1453: dcmpl
    //   1454: ifne -> 1544
    //   1457: aload #7
    //   1459: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1462: ldc 'friend_num'
    //   1464: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1467: dconst_0
    //   1468: dcmpl
    //   1469: ifeq -> 1544
    //   1472: aload_0
    //   1473: aload #7
    //   1475: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1478: ldc 'GARUDA_UUID'
    //   1480: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1483: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   1486: astore #22
    //   1488: aload #22
    //   1490: instanceof net/mcreator/jujutsucraft/entity/GarudaEntity
    //   1493: ifne -> 1504
    //   1496: aload #22
    //   1498: instanceof net/mcreator/jujutsucraft/entity/GarudaBallEntity
    //   1501: ifeq -> 1544
    //   1504: aload #7
    //   1506: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1509: ldc 'friend_num'
    //   1511: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1514: aload #22
    //   1516: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1519: ldc 'friend_num'
    //   1521: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1524: dcmpl
    //   1525: ifne -> 1544
    //   1528: aload #22
    //   1530: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1533: invokevirtual m_5776_ : ()Z
    //   1536: ifne -> 1544
    //   1539: aload #22
    //   1541: invokevirtual m_146870_ : ()V
    //   1544: dload #8
    //   1546: ldc2_w 4.0
    //   1549: dcmpl
    //   1550: ifne -> 1628
    //   1553: aload #7
    //   1555: instanceof net/minecraft/world/entity/LivingEntity
    //   1558: ifeq -> 1628
    //   1561: aload #7
    //   1563: checkcast net/minecraft/world/entity/LivingEntity
    //   1566: astore #24
    //   1568: new net/minecraft/world/item/ItemStack
    //   1571: dup
    //   1572: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GARUDA_ITEM : Lnet/minecraftforge/registries/RegistryObject;
    //   1575: invokevirtual get : ()Ljava/lang/Object;
    //   1578: checkcast net/minecraft/world/level/ItemLike
    //   1581: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   1584: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1587: astore #25
    //   1589: aload #25
    //   1591: iconst_1
    //   1592: invokevirtual m_41764_ : (I)V
    //   1595: aload #24
    //   1597: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1600: aload #25
    //   1602: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   1605: aload #24
    //   1607: instanceof net/minecraft/world/entity/player/Player
    //   1610: ifeq -> 1628
    //   1613: aload #24
    //   1615: checkcast net/minecraft/world/entity/player/Player
    //   1618: astore #26
    //   1620: aload #26
    //   1622: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1625: invokevirtual m_6596_ : ()V
    //   1628: dload #8
    //   1630: ldc2_w 5.0
    //   1633: dcmpl
    //   1634: ifne -> 1735
    //   1637: aload #7
    //   1639: instanceof net/minecraft/world/entity/LivingEntity
    //   1642: ifeq -> 1712
    //   1645: aload #7
    //   1647: checkcast net/minecraft/world/entity/LivingEntity
    //   1650: astore #24
    //   1652: new net/minecraft/world/item/ItemStack
    //   1655: dup
    //   1656: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GARUDA_ITEM_BALL : Lnet/minecraftforge/registries/RegistryObject;
    //   1659: invokevirtual get : ()Ljava/lang/Object;
    //   1662: checkcast net/minecraft/world/level/ItemLike
    //   1665: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   1668: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1671: astore #25
    //   1673: aload #25
    //   1675: iconst_1
    //   1676: invokevirtual m_41764_ : (I)V
    //   1679: aload #24
    //   1681: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1684: aload #25
    //   1686: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   1689: aload #24
    //   1691: instanceof net/minecraft/world/entity/player/Player
    //   1694: ifeq -> 1712
    //   1697: aload #24
    //   1699: checkcast net/minecraft/world/entity/player/Player
    //   1702: astore #26
    //   1704: aload #26
    //   1706: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1709: invokevirtual m_6596_ : ()V
    //   1712: goto -> 1735
    //   1715: aload_0
    //   1716: aload #7
    //   1718: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1721: goto -> 1735
    //   1724: aload #7
    //   1726: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1729: ldc 'cnt_x'
    //   1731: dconst_0
    //   1732: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1735: return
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
    //   #35	-> 44
    //   #36	-> 74
    //   #37	-> 146
    //   #38	-> 192
    //   #39	-> 218
    //   #42	-> 246
    //   #43	-> 256
    //   #44	-> 282
    //   #45	-> 308
    //   #47	-> 330
    //   #48	-> 356
    //   #49	-> 382
    //   #51	-> 403
    //   #52	-> 433
    //   #53	-> 455
    //   #54	-> 487
    //   #55	-> 498
    //   #56	-> 503
    //   #57	-> 511
    //   #58	-> 537
    //   #60	-> 565
    //   #61	-> 573
    //   #62	-> 580
    //   #63	-> 592
    //   #64	-> 599
    //   #65	-> 631
    //   #66	-> 706
    //   #67	-> 711
    //   #68	-> 714
    //   #69	-> 722
    //   #70	-> 747
    //   #71	-> 752
    //   #72	-> 755
    //   #73	-> 760
    //   #74	-> 768
    //   #75	-> 778
    //   #76	-> 783
    //   #77	-> 786
    //   #79	-> 794
    //   #80	-> 848
    //   #81	-> 857
    //   #83	-> 868
    //   #84	-> 881
    //   #85	-> 899
    //   #86	-> 945
    //   #87	-> 997
    //   #88	-> 1011
    //   #89	-> 1017
    //   #90	-> 1028
    //   #91	-> 1031
    //   #92	-> 1036
    //   #95	-> 1039
    //   #96	-> 1046
    //   #97	-> 1056
    //   #98	-> 1068
    //   #99	-> 1077
    //   #101	-> 1082
    //   #102	-> 1096
    //   #103	-> 1099
    //   #104	-> 1104
    //   #105	-> 1114
    //   #107	-> 1117
    //   #108	-> 1126
    //   #110	-> 1129
    //   #111	-> 1143
    //   #112	-> 1146
    //   #113	-> 1154
    //   #114	-> 1163
    //   #115	-> 1166
    //   #116	-> 1171
    //   #117	-> 1213
    //   #119	-> 1216
    //   #120	-> 1229
    //   #123	-> 1232
    //   #96	-> 1235
    //   #131	-> 1241
    //   #132	-> 1248
    //   #133	-> 1268
    //   #134	-> 1294
    //   #135	-> 1321
    //   #136	-> 1328
    //   #137	-> 1354
    //   #139	-> 1385
    //   #140	-> 1411
    //   #143	-> 1439
    //   #144	-> 1457
    //   #145	-> 1472
    //   #146	-> 1488
    //   #147	-> 1504
    //   #148	-> 1528
    //   #149	-> 1539
    //   #154	-> 1544
    //   #155	-> 1553
    //   #156	-> 1568
    //   #157	-> 1589
    //   #158	-> 1595
    //   #159	-> 1605
    //   #160	-> 1620
    //   #163	-> 1628
    //   #164	-> 1637
    //   #165	-> 1652
    //   #166	-> 1673
    //   #167	-> 1679
    //   #168	-> 1689
    //   #169	-> 1704
    //   #170	-> 1712
    //   #174	-> 1715
    //   #178	-> 1724
    //   #181	-> 1735
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   59	8	23	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   89	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   115	25	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   161	25	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   207	39	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   271	11	23	_livEnt7	Lnet/minecraft/world/entity/LivingEntity;
    //   297	33	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   345	11	23	_livEnt9	Lnet/minecraft/world/entity/LivingEntity;
    //   371	32	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   418	8	23	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   526	39	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   614	17	24	_livEnt19	Lnet/minecraft/world/entity/LivingEntity;
    //   646	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   672	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   809	8	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   834	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   914	25	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   960	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   986	25	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1196	20	28	_livEnt32	Lnet/minecraft/world/entity/LivingEntity;
    //   1049	192	27	index0	I
    //   1283	38	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1343	39	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1400	39	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1620	8	26	_player	Lnet/minecraft/world/entity/player/Player;
    //   1589	39	25	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   1568	60	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1704	8	26	_player	Lnet/minecraft/world/entity/player/Player;
    //   1673	39	25	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   1652	60	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1736	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1736	1	x	D
    //   0	1736	3	y	D
    //   0	1736	5	z	D
    //   0	1736	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1727	8	rnd	D
    //   12	1724	10	tick	D
    //   15	1721	12	level	D
    //   18	1718	14	distance	D
    //   21	1715	16	health	D
    //   24	1712	18	logic_a	Z
    //   27	1709	19	logic_start	Z
    //   30	1706	20	domain	Z
    //   33	1703	21	adult	Z
    //   36	1700	22	entity_rika	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AITsukumoYukiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */