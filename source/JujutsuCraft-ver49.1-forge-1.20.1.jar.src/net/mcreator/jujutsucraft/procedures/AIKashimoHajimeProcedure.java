package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIKashimoHajimeProcedure {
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
    //   27: aload #7
    //   29: instanceof net/minecraft/world/entity/Mob
    //   32: ifeq -> 50
    //   35: aload #7
    //   37: checkcast net/minecraft/world/entity/Mob
    //   40: astore #19
    //   42: aload #19
    //   44: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   47: goto -> 51
    //   50: aconst_null
    //   51: astore #10
    //   53: aload #7
    //   55: invokevirtual m_6084_ : ()Z
    //   58: ifeq -> 1147
    //   61: aload_0
    //   62: dload_1
    //   63: dload_3
    //   64: dload #5
    //   66: aload #7
    //   68: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   71: aload #7
    //   73: instanceof net/minecraft/world/entity/LivingEntity
    //   76: ifeq -> 97
    //   79: aload #7
    //   81: checkcast net/minecraft/world/entity/LivingEntity
    //   84: astore #19
    //   86: aload #19
    //   88: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   91: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   94: ifne -> 145
    //   97: aload #7
    //   99: instanceof net/minecraft/world/entity/LivingEntity
    //   102: ifeq -> 145
    //   105: aload #7
    //   107: checkcast net/minecraft/world/entity/LivingEntity
    //   110: astore #20
    //   112: aload #20
    //   114: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   117: invokevirtual m_5776_ : ()Z
    //   120: ifne -> 145
    //   123: aload #20
    //   125: new net/minecraft/world/effect/MobEffectInstance
    //   128: dup
    //   129: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   132: ldc 2147483647
    //   134: bipush #19
    //   136: iconst_0
    //   137: iconst_0
    //   138: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   141: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   144: pop
    //   145: aload #7
    //   147: instanceof net/minecraft/world/entity/LivingEntity
    //   150: ifeq -> 171
    //   153: aload #7
    //   155: checkcast net/minecraft/world/entity/LivingEntity
    //   158: astore #19
    //   160: aload #19
    //   162: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   165: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   168: ifne -> 218
    //   171: aload #7
    //   173: instanceof net/minecraft/world/entity/LivingEntity
    //   176: ifeq -> 218
    //   179: aload #7
    //   181: checkcast net/minecraft/world/entity/LivingEntity
    //   184: astore #20
    //   186: aload #20
    //   188: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   191: invokevirtual m_5776_ : ()Z
    //   194: ifne -> 218
    //   197: aload #20
    //   199: new net/minecraft/world/effect/MobEffectInstance
    //   202: dup
    //   203: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   206: ldc 2147483647
    //   208: iconst_3
    //   209: iconst_0
    //   210: iconst_0
    //   211: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   214: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   217: pop
    //   218: aload #10
    //   220: instanceof net/minecraft/world/entity/LivingEntity
    //   223: ifeq -> 1136
    //   226: aload #7
    //   228: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   231: ldc 'cnt_x'
    //   233: aload #7
    //   235: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   238: ldc 'cnt_x'
    //   240: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   243: dconst_1
    //   244: dadd
    //   245: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   248: aload #7
    //   250: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   253: ldc 'cnt_x'
    //   255: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   258: ldc2_w 10.0
    //   261: dcmpl
    //   262: ifle -> 1147
    //   265: aload #7
    //   267: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   270: ldc 'skill'
    //   272: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   275: dconst_0
    //   276: dcmpl
    //   277: ifne -> 1147
    //   280: aload #7
    //   282: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   285: ldc 'cnt_x'
    //   287: ldc2_w 5.0
    //   290: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   293: aload #7
    //   295: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   298: aload #10
    //   300: instanceof net/minecraft/world/entity/LivingEntity
    //   303: ifeq -> 334
    //   306: aload #10
    //   308: checkcast net/minecraft/world/entity/LivingEntity
    //   311: astore #19
    //   313: aload #19
    //   315: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   318: invokevirtual get : ()Ljava/lang/Object;
    //   321: checkcast net/minecraft/world/effect/MobEffect
    //   324: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   327: ifeq -> 334
    //   330: iconst_1
    //   331: goto -> 335
    //   334: iconst_0
    //   335: istore #8
    //   337: aload #7
    //   339: instanceof net/minecraft/world/entity/LivingEntity
    //   342: ifeq -> 373
    //   345: aload #7
    //   347: checkcast net/minecraft/world/entity/LivingEntity
    //   350: astore #19
    //   352: aload #19
    //   354: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.MYTHICAL_BEAST_AMBER_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   357: invokevirtual get : ()Ljava/lang/Object;
    //   360: checkcast net/minecraft/world/effect/MobEffect
    //   363: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   366: ifeq -> 373
    //   369: iconst_1
    //   370: goto -> 374
    //   373: iconst_0
    //   374: istore #9
    //   376: aload #7
    //   378: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   381: dstore #15
    //   383: iload #9
    //   385: ifeq -> 460
    //   388: aload #7
    //   390: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   393: ifeq -> 460
    //   396: dload #15
    //   398: ldc2_w 16.0
    //   401: dcmpg
    //   402: ifge -> 428
    //   405: invokestatic random : ()D
    //   408: ldc2_w 0.25
    //   411: dcmpg
    //   412: ifge -> 428
    //   415: ldc2_w 16.0
    //   418: dstore #11
    //   420: dconst_0
    //   421: dstore #17
    //   423: ldc2_w 50.0
    //   426: dstore #13
    //   428: dload #15
    //   430: ldc2_w 6.0
    //   433: dcmpl
    //   434: ifle -> 460
    //   437: invokestatic random : ()D
    //   440: ldc2_w 0.25
    //   443: dcmpg
    //   444: ifge -> 460
    //   447: ldc2_w 17.0
    //   450: dstore #11
    //   452: dconst_0
    //   453: dstore #17
    //   455: ldc2_w 125.0
    //   458: dstore #13
    //   460: dload #11
    //   462: dconst_0
    //   463: dcmpl
    //   464: ifne -> 930
    //   467: dload #15
    //   469: ldc2_w 16.0
    //   472: dcmpg
    //   473: ifge -> 499
    //   476: invokestatic random : ()D
    //   479: ldc2_w 0.1
    //   482: dcmpg
    //   483: ifge -> 499
    //   486: ldc2_w 3.0
    //   489: dstore #11
    //   491: dconst_1
    //   492: dstore #17
    //   494: ldc2_w 25.0
    //   497: dstore #13
    //   499: iload #9
    //   501: ifne -> 612
    //   504: iload #8
    //   506: ifne -> 596
    //   509: aload #10
    //   511: instanceof net/minecraft/world/entity/LivingEntity
    //   514: ifeq -> 549
    //   517: aload #10
    //   519: checkcast net/minecraft/world/entity/LivingEntity
    //   522: astore #19
    //   524: aload #19
    //   526: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   529: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   532: ifeq -> 549
    //   535: aload #19
    //   537: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   540: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   543: invokevirtual m_19564_ : ()I
    //   546: goto -> 550
    //   549: iconst_0
    //   550: aload #7
    //   552: instanceof net/minecraft/world/entity/LivingEntity
    //   555: ifeq -> 590
    //   558: aload #7
    //   560: checkcast net/minecraft/world/entity/LivingEntity
    //   563: astore #20
    //   565: aload #20
    //   567: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   570: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   573: ifeq -> 590
    //   576: aload #20
    //   578: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   581: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   584: invokevirtual m_19564_ : ()I
    //   587: goto -> 591
    //   590: iconst_0
    //   591: iconst_2
    //   592: imul
    //   593: if_icmplt -> 612
    //   596: ldc2_w 15.0
    //   599: dstore #11
    //   601: dconst_1
    //   602: dstore #17
    //   604: ldc2_w 10.0
    //   607: dstore #13
    //   609: goto -> 930
    //   612: aload #7
    //   614: instanceof net/minecraft/world/entity/LivingEntity
    //   617: ifeq -> 644
    //   620: aload #7
    //   622: checkcast net/minecraft/world/entity/LivingEntity
    //   625: astore #21
    //   627: aload #21
    //   629: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   632: invokevirtual get : ()Ljava/lang/Object;
    //   635: checkcast net/minecraft/world/effect/MobEffect
    //   638: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   641: ifne -> 784
    //   644: aload #7
    //   646: instanceof net/minecraft/world/entity/LivingEntity
    //   649: ifeq -> 667
    //   652: aload #7
    //   654: checkcast net/minecraft/world/entity/LivingEntity
    //   657: astore #22
    //   659: aload #22
    //   661: invokevirtual m_21223_ : ()F
    //   664: goto -> 669
    //   667: ldc -1.0
    //   669: f2d
    //   670: aload #7
    //   672: instanceof net/minecraft/world/entity/LivingEntity
    //   675: ifeq -> 693
    //   678: aload #7
    //   680: checkcast net/minecraft/world/entity/LivingEntity
    //   683: astore #23
    //   685: aload #23
    //   687: invokevirtual m_21233_ : ()F
    //   690: goto -> 695
    //   693: ldc -1.0
    //   695: f2d
    //   696: ldc2_w 0.5
    //   699: dmul
    //   700: dcmpg
    //   701: iflt -> 768
    //   704: aload #10
    //   706: instanceof net/minecraft/world/entity/LivingEntity
    //   709: ifeq -> 784
    //   712: aload #10
    //   714: checkcast net/minecraft/world/entity/LivingEntity
    //   717: astore #24
    //   719: aload #24
    //   721: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   724: invokevirtual get : ()Ljava/lang/Object;
    //   727: checkcast net/minecraft/world/effect/MobEffect
    //   730: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   733: ifeq -> 784
    //   736: aload #10
    //   738: instanceof net/minecraft/world/entity/LivingEntity
    //   741: ifeq -> 768
    //   744: aload #10
    //   746: checkcast net/minecraft/world/entity/LivingEntity
    //   749: astore #25
    //   751: aload #25
    //   753: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   756: invokevirtual get : ()Ljava/lang/Object;
    //   759: checkcast net/minecraft/world/effect/MobEffect
    //   762: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   765: ifne -> 784
    //   768: ldc2_w 10.0
    //   771: dstore #11
    //   773: dconst_1
    //   774: dstore #17
    //   776: ldc2_w 10.0
    //   779: dstore #13
    //   781: goto -> 930
    //   784: aload #7
    //   786: instanceof net/minecraft/world/entity/LivingEntity
    //   789: ifeq -> 816
    //   792: aload #7
    //   794: checkcast net/minecraft/world/entity/LivingEntity
    //   797: astore #26
    //   799: aload #26
    //   801: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   804: invokevirtual get : ()Ljava/lang/Object;
    //   807: checkcast net/minecraft/world/effect/MobEffect
    //   810: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   813: ifne -> 930
    //   816: aload #10
    //   818: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   821: ldc 'Thunder'
    //   823: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   826: ldc2_w 5.0
    //   829: dcmpl
    //   830: ifge -> 841
    //   833: aload #7
    //   835: invokevirtual m_20069_ : ()Z
    //   838: ifeq -> 860
    //   841: invokestatic random : ()D
    //   844: ldc2_w 0.5
    //   847: dcmpl
    //   848: ifgt -> 877
    //   851: dload #15
    //   853: ldc2_w 6.0
    //   856: dcmpl
    //   857: ifgt -> 877
    //   860: aload #10
    //   862: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   865: ldc 'Thunder'
    //   867: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   870: ldc2_w 15.0
    //   873: dcmpl
    //   874: iflt -> 930
    //   877: aload #10
    //   879: instanceof net/mcreator/jujutsucraft/entity/HakariKinjiEntity
    //   882: ifeq -> 917
    //   885: aload #10
    //   887: instanceof net/minecraft/world/entity/LivingEntity
    //   890: ifeq -> 917
    //   893: aload #10
    //   895: checkcast net/minecraft/world/entity/LivingEntity
    //   898: astore #27
    //   900: aload #27
    //   902: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   905: invokevirtual get : ()Ljava/lang/Object;
    //   908: checkcast net/minecraft/world/effect/MobEffect
    //   911: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   914: ifne -> 930
    //   917: ldc2_w 5.0
    //   920: dstore #11
    //   922: dconst_1
    //   923: dstore #17
    //   925: ldc2_w 10.0
    //   928: dstore #13
    //   930: dload #11
    //   932: dconst_0
    //   933: dcmpl
    //   934: ifle -> 1127
    //   937: aload #7
    //   939: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   942: ldc 'skill'
    //   944: ldc2_w 700.0
    //   947: dload #11
    //   949: dadd
    //   950: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   953: dload #17
    //   955: dconst_0
    //   956: dcmpl
    //   957: ifle -> 1017
    //   960: aload #7
    //   962: instanceof net/minecraft/world/entity/LivingEntity
    //   965: ifeq -> 1014
    //   968: aload #7
    //   970: checkcast net/minecraft/world/entity/LivingEntity
    //   973: astore #19
    //   975: aload #19
    //   977: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   980: invokevirtual m_5776_ : ()Z
    //   983: ifne -> 1014
    //   986: aload #19
    //   988: new net/minecraft/world/effect/MobEffectInstance
    //   991: dup
    //   992: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   995: invokevirtual get : ()Ljava/lang/Object;
    //   998: checkcast net/minecraft/world/effect/MobEffect
    //   1001: dload #13
    //   1003: d2i
    //   1004: iconst_0
    //   1005: iconst_0
    //   1006: iconst_0
    //   1007: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1010: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1013: pop
    //   1014: goto -> 1071
    //   1017: aload #7
    //   1019: instanceof net/minecraft/world/entity/LivingEntity
    //   1022: ifeq -> 1071
    //   1025: aload #7
    //   1027: checkcast net/minecraft/world/entity/LivingEntity
    //   1030: astore #19
    //   1032: aload #19
    //   1034: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1037: invokevirtual m_5776_ : ()Z
    //   1040: ifne -> 1071
    //   1043: aload #19
    //   1045: new net/minecraft/world/effect/MobEffectInstance
    //   1048: dup
    //   1049: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1052: invokevirtual get : ()Ljava/lang/Object;
    //   1055: checkcast net/minecraft/world/effect/MobEffect
    //   1058: dload #13
    //   1060: d2i
    //   1061: iconst_0
    //   1062: iconst_0
    //   1063: iconst_0
    //   1064: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1067: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1070: pop
    //   1071: aload #7
    //   1073: instanceof net/minecraft/world/entity/LivingEntity
    //   1076: ifeq -> 1124
    //   1079: aload #7
    //   1081: checkcast net/minecraft/world/entity/LivingEntity
    //   1084: astore #19
    //   1086: aload #19
    //   1088: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1091: invokevirtual m_5776_ : ()Z
    //   1094: ifne -> 1124
    //   1097: aload #19
    //   1099: new net/minecraft/world/effect/MobEffectInstance
    //   1102: dup
    //   1103: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1106: invokevirtual get : ()Ljava/lang/Object;
    //   1109: checkcast net/minecraft/world/effect/MobEffect
    //   1112: ldc 2147483647
    //   1114: iconst_0
    //   1115: iconst_0
    //   1116: iconst_0
    //   1117: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1120: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1123: pop
    //   1124: goto -> 1147
    //   1127: aload_0
    //   1128: aload #7
    //   1130: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1133: goto -> 1147
    //   1136: aload #7
    //   1138: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1141: ldc 'cnt_x'
    //   1143: dconst_0
    //   1144: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1147: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #15	-> 0
    //   #16	-> 5
    //   #17	-> 6
    //   #18	-> 9
    //   #19	-> 12
    //   #20	-> 15
    //   #21	-> 18
    //   #22	-> 21
    //   #23	-> 24
    //   #24	-> 27
    //   #25	-> 53
    //   #26	-> 61
    //   #27	-> 71
    //   #28	-> 97
    //   #29	-> 123
    //   #31	-> 145
    //   #32	-> 171
    //   #33	-> 197
    //   #35	-> 218
    //   #36	-> 226
    //   #37	-> 248
    //   #38	-> 280
    //   #39	-> 293
    //   #40	-> 298
    //   #41	-> 337
    //   #42	-> 376
    //   #43	-> 383
    //   #44	-> 388
    //   #45	-> 396
    //   #46	-> 405
    //   #47	-> 415
    //   #48	-> 420
    //   #49	-> 423
    //   #52	-> 428
    //   #53	-> 437
    //   #54	-> 447
    //   #55	-> 452
    //   #56	-> 455
    //   #61	-> 460
    //   #62	-> 467
    //   #63	-> 476
    //   #64	-> 486
    //   #65	-> 491
    //   #66	-> 494
    //   #69	-> 499
    //   #70	-> 535
    //   #71	-> 549
    //   #72	-> 596
    //   #73	-> 601
    //   #74	-> 604
    //   #75	-> 612
    //   #76	-> 644
    //   #77	-> 724
    //   #78	-> 768
    //   #79	-> 773
    //   #80	-> 776
    //   #81	-> 784
    //   #82	-> 818
    //   #83	-> 893
    //   #84	-> 917
    //   #85	-> 922
    //   #86	-> 925
    //   #89	-> 930
    //   #90	-> 937
    //   #91	-> 953
    //   #92	-> 960
    //   #93	-> 986
    //   #95	-> 1017
    //   #96	-> 1043
    //   #98	-> 1071
    //   #99	-> 1097
    //   #101	-> 1127
    //   #105	-> 1136
    //   #108	-> 1147
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   42	8	19	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   86	11	19	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   112	33	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   160	11	19	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   186	32	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   313	21	19	_livEnt12	Lnet/minecraft/world/entity/LivingEntity;
    //   352	21	19	_livEnt13	Lnet/minecraft/world/entity/LivingEntity;
    //   524	25	19	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   565	25	20	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   627	17	21	_livEnt16	Lnet/minecraft/world/entity/LivingEntity;
    //   659	8	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   685	8	23	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   719	49	24	_livEnt19	Lnet/minecraft/world/entity/LivingEntity;
    //   751	17	25	_livEnt20	Lnet/minecraft/world/entity/LivingEntity;
    //   799	17	26	_livEnt21	Lnet/minecraft/world/entity/LivingEntity;
    //   900	17	27	_livEnt26	Lnet/minecraft/world/entity/LivingEntity;
    //   975	39	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1032	39	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1086	38	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1148	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1148	1	x	D
    //   0	1148	3	y	D
    //   0	1148	5	z	D
    //   0	1148	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1139	8	vsSukuna	Z
    //   12	1136	9	MythicalBeastAmber	Z
    //   15	1133	10	target_entity	Lnet/minecraft/world/entity/Entity;
    //   18	1130	11	rnd	D
    //   21	1127	13	tick	D
    //   24	1124	15	distance	D
    //   27	1121	17	level	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIKashimoHajimeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */