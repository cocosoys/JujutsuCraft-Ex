package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIFushiguroMegumiProcedure {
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
    //   27: iconst_0
    //   28: istore #15
    //   30: dconst_0
    //   31: dstore #16
    //   33: dconst_0
    //   34: dstore #18
    //   36: dconst_0
    //   37: dstore #20
    //   39: dconst_0
    //   40: dstore #22
    //   42: dconst_0
    //   43: dstore #24
    //   45: dconst_0
    //   46: dstore #26
    //   48: dconst_0
    //   49: dstore #28
    //   51: dconst_0
    //   52: dstore #30
    //   54: aload #7
    //   56: invokevirtual m_6084_ : ()Z
    //   59: ifeq -> 2520
    //   62: aload #7
    //   64: instanceof net/mcreator/jujutsucraft/entity/FushiguroMegumiEntity
    //   67: istore #10
    //   69: aload #7
    //   71: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   74: istore #13
    //   76: iload #13
    //   78: ifne -> 380
    //   81: aload_0
    //   82: dload_1
    //   83: dload_3
    //   84: dload #5
    //   86: aload #7
    //   88: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   91: aload #7
    //   93: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   96: ldc 'flag_start'
    //   98: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   101: ifne -> 202
    //   104: aload #7
    //   106: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   109: ldc 'flag_start'
    //   111: iconst_1
    //   112: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   115: aload #7
    //   117: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   120: ldc 'HasWeapon1'
    //   122: iconst_1
    //   123: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   126: ldc2_w 4.0
    //   129: dstore #18
    //   131: iconst_0
    //   132: istore #32
    //   134: iload #32
    //   136: iconst_5
    //   137: if_icmpge -> 171
    //   140: aload #7
    //   142: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   145: dload #18
    //   147: invokestatic round : (D)J
    //   150: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   155: dconst_1
    //   156: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   159: dload #18
    //   161: dconst_1
    //   162: dadd
    //   163: dstore #18
    //   165: iinc #32, 1
    //   168: goto -> 134
    //   171: iload #10
    //   173: ifne -> 202
    //   176: aload #7
    //   178: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   181: ldc 'TenShadowsTechnique1'
    //   183: ldc2_w -2.0
    //   186: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   189: aload #7
    //   191: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   194: ldc 'TenShadowsTechnique5'
    //   196: ldc2_w -2.0
    //   199: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   202: iload #10
    //   204: ifeq -> 220
    //   207: ldc2_w 7.0
    //   210: dstore #22
    //   212: ldc2_w 2.0
    //   215: dstore #16
    //   217: goto -> 230
    //   220: ldc2_w 10.0
    //   223: dstore #22
    //   225: ldc2_w 3.0
    //   228: dstore #16
    //   230: aload #7
    //   232: instanceof net/minecraft/world/entity/LivingEntity
    //   235: ifeq -> 256
    //   238: aload #7
    //   240: checkcast net/minecraft/world/entity/LivingEntity
    //   243: astore #32
    //   245: aload #32
    //   247: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   250: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   253: ifne -> 305
    //   256: aload #7
    //   258: instanceof net/minecraft/world/entity/LivingEntity
    //   261: ifeq -> 305
    //   264: aload #7
    //   266: checkcast net/minecraft/world/entity/LivingEntity
    //   269: astore #33
    //   271: aload #33
    //   273: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   276: invokevirtual m_5776_ : ()Z
    //   279: ifne -> 305
    //   282: aload #33
    //   284: new net/minecraft/world/effect/MobEffectInstance
    //   287: dup
    //   288: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   291: ldc 2147483647
    //   293: dload #22
    //   295: d2i
    //   296: iconst_0
    //   297: iconst_0
    //   298: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   301: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   304: pop
    //   305: aload #7
    //   307: instanceof net/minecraft/world/entity/LivingEntity
    //   310: ifeq -> 331
    //   313: aload #7
    //   315: checkcast net/minecraft/world/entity/LivingEntity
    //   318: astore #32
    //   320: aload #32
    //   322: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   325: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   328: ifne -> 380
    //   331: aload #7
    //   333: instanceof net/minecraft/world/entity/LivingEntity
    //   336: ifeq -> 380
    //   339: aload #7
    //   341: checkcast net/minecraft/world/entity/LivingEntity
    //   344: astore #33
    //   346: aload #33
    //   348: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   351: invokevirtual m_5776_ : ()Z
    //   354: ifne -> 380
    //   357: aload #33
    //   359: new net/minecraft/world/effect/MobEffectInstance
    //   362: dup
    //   363: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   366: ldc 2147483647
    //   368: dload #16
    //   370: d2i
    //   371: iconst_0
    //   372: iconst_0
    //   373: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   376: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   379: pop
    //   380: aload #7
    //   382: instanceof net/minecraft/world/entity/Mob
    //   385: ifeq -> 403
    //   388: aload #7
    //   390: checkcast net/minecraft/world/entity/Mob
    //   393: astore #32
    //   395: aload #32
    //   397: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   400: goto -> 404
    //   403: aconst_null
    //   404: instanceof net/minecraft/world/entity/LivingEntity
    //   407: ifeq -> 2427
    //   410: aload #7
    //   412: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   415: ldc 'cnt_target'
    //   417: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   420: ldc2_w 6.0
    //   423: dcmpl
    //   424: ifle -> 2427
    //   427: aload #7
    //   429: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   432: ldc 'skill'
    //   434: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   437: dconst_0
    //   438: dcmpl
    //   439: ifne -> 2520
    //   442: aload #7
    //   444: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   447: ldc 'cnt_x'
    //   449: aload #7
    //   451: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   454: ldc 'cnt_x'
    //   456: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   459: dconst_1
    //   460: dadd
    //   461: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   464: aload #7
    //   466: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   469: ldc 'cnt_rest'
    //   471: dconst_0
    //   472: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   475: aload #7
    //   477: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   480: ldc 'TenShadowsTechnique14'
    //   482: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   485: iload #13
    //   487: ifeq -> 494
    //   490: iconst_1
    //   491: goto -> 495
    //   494: iconst_0
    //   495: i2d
    //   496: dcmpg
    //   497: ifge -> 506
    //   500: iconst_0
    //   501: istore #8
    //   503: goto -> 797
    //   506: aload #7
    //   508: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   511: ldc 'flag_mahoraga'
    //   513: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   516: istore #8
    //   518: iload #8
    //   520: ifne -> 636
    //   523: aload #7
    //   525: instanceof net/minecraft/world/entity/LivingEntity
    //   528: ifeq -> 563
    //   531: aload #7
    //   533: checkcast net/minecraft/world/entity/LivingEntity
    //   536: astore #35
    //   538: aload #35
    //   540: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   543: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   546: ifeq -> 563
    //   549: aload #35
    //   551: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   554: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   557: invokevirtual m_19564_ : ()I
    //   560: goto -> 564
    //   563: iconst_0
    //   564: iconst_2
    //   565: imul
    //   566: aload #7
    //   568: instanceof net/minecraft/world/entity/Mob
    //   571: ifeq -> 589
    //   574: aload #7
    //   576: checkcast net/minecraft/world/entity/Mob
    //   579: astore #34
    //   581: aload #34
    //   583: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   586: goto -> 590
    //   589: aconst_null
    //   590: astore #36
    //   592: aload #36
    //   594: instanceof net/minecraft/world/entity/LivingEntity
    //   597: ifeq -> 632
    //   600: aload #36
    //   602: checkcast net/minecraft/world/entity/LivingEntity
    //   605: astore #33
    //   607: aload #33
    //   609: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   612: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   615: ifeq -> 632
    //   618: aload #33
    //   620: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   623: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   626: invokevirtual m_19564_ : ()I
    //   629: goto -> 633
    //   632: iconst_0
    //   633: if_icmpgt -> 640
    //   636: iconst_1
    //   637: goto -> 641
    //   640: iconst_0
    //   641: istore #8
    //   643: iload #8
    //   645: ifne -> 713
    //   648: iload #10
    //   650: ifeq -> 717
    //   653: aload #7
    //   655: instanceof net/minecraft/world/entity/LivingEntity
    //   658: ifeq -> 676
    //   661: aload #7
    //   663: checkcast net/minecraft/world/entity/LivingEntity
    //   666: astore #34
    //   668: aload #34
    //   670: invokevirtual m_21223_ : ()F
    //   673: goto -> 678
    //   676: ldc -1.0
    //   678: f2d
    //   679: aload #7
    //   681: instanceof net/minecraft/world/entity/LivingEntity
    //   684: ifeq -> 702
    //   687: aload #7
    //   689: checkcast net/minecraft/world/entity/LivingEntity
    //   692: astore #33
    //   694: aload #33
    //   696: invokevirtual m_21233_ : ()F
    //   699: goto -> 704
    //   702: ldc -1.0
    //   704: f2d
    //   705: ldc2_w 0.25
    //   708: dmul
    //   709: dcmpg
    //   710: ifge -> 717
    //   713: iconst_1
    //   714: goto -> 718
    //   717: iconst_0
    //   718: istore #8
    //   720: iload #8
    //   722: ifne -> 790
    //   725: iload #13
    //   727: ifeq -> 794
    //   730: aload #7
    //   732: instanceof net/minecraft/world/entity/LivingEntity
    //   735: ifeq -> 753
    //   738: aload #7
    //   740: checkcast net/minecraft/world/entity/LivingEntity
    //   743: astore #34
    //   745: aload #34
    //   747: invokevirtual m_21223_ : ()F
    //   750: goto -> 755
    //   753: ldc -1.0
    //   755: f2d
    //   756: aload #7
    //   758: instanceof net/minecraft/world/entity/LivingEntity
    //   761: ifeq -> 779
    //   764: aload #7
    //   766: checkcast net/minecraft/world/entity/LivingEntity
    //   769: astore #33
    //   771: aload #33
    //   773: invokevirtual m_21233_ : ()F
    //   776: goto -> 781
    //   779: ldc -1.0
    //   781: f2d
    //   782: ldc2_w 0.75
    //   785: dmul
    //   786: dcmpg
    //   787: ifge -> 794
    //   790: iconst_1
    //   791: goto -> 795
    //   794: iconst_0
    //   795: istore #8
    //   797: iload #13
    //   799: ifne -> 1033
    //   802: aload #7
    //   804: instanceof net/minecraft/world/entity/LivingEntity
    //   807: ifeq -> 842
    //   810: aload #7
    //   812: checkcast net/minecraft/world/entity/LivingEntity
    //   815: astore #35
    //   817: aload #35
    //   819: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   822: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   825: ifeq -> 842
    //   828: aload #35
    //   830: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   833: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   836: invokevirtual m_19564_ : ()I
    //   839: goto -> 843
    //   842: iconst_0
    //   843: bipush #10
    //   845: isub
    //   846: aload #7
    //   848: instanceof net/minecraft/world/entity/Mob
    //   851: ifeq -> 869
    //   854: aload #7
    //   856: checkcast net/minecraft/world/entity/Mob
    //   859: astore #34
    //   861: aload #34
    //   863: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   866: goto -> 870
    //   869: aconst_null
    //   870: astore #36
    //   872: aload #36
    //   874: instanceof net/minecraft/world/entity/LivingEntity
    //   877: ifeq -> 912
    //   880: aload #36
    //   882: checkcast net/minecraft/world/entity/LivingEntity
    //   885: astore #33
    //   887: aload #33
    //   889: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   892: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   895: ifeq -> 912
    //   898: aload #33
    //   900: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   903: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   906: invokevirtual m_19564_ : ()I
    //   909: goto -> 913
    //   912: iconst_0
    //   913: if_icmpge -> 920
    //   916: iconst_1
    //   917: goto -> 921
    //   920: iconst_0
    //   921: istore #12
    //   923: aload #7
    //   925: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   928: ldc 'flag_domain'
    //   930: aload #7
    //   932: instanceof net/minecraft/world/entity/LivingEntity
    //   935: ifeq -> 953
    //   938: aload #7
    //   940: checkcast net/minecraft/world/entity/LivingEntity
    //   943: astore #34
    //   945: aload #34
    //   947: invokevirtual m_21223_ : ()F
    //   950: goto -> 955
    //   953: ldc -1.0
    //   955: f2d
    //   956: aload #7
    //   958: instanceof net/minecraft/world/entity/LivingEntity
    //   961: ifeq -> 979
    //   964: aload #7
    //   966: checkcast net/minecraft/world/entity/LivingEntity
    //   969: astore #33
    //   971: aload #33
    //   973: invokevirtual m_21233_ : ()F
    //   976: goto -> 981
    //   979: ldc -1.0
    //   981: f2d
    //   982: ldc2_w 0.5
    //   985: dmul
    //   986: dcmpg
    //   987: ifge -> 999
    //   990: iload #12
    //   992: ifeq -> 999
    //   995: iconst_1
    //   996: goto -> 1000
    //   999: iconst_0
    //   1000: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1003: aload_0
    //   1004: dload_1
    //   1005: dload_3
    //   1006: dload #5
    //   1008: aload #7
    //   1010: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   1013: ifeq -> 1030
    //   1016: iload #10
    //   1018: ifne -> 1030
    //   1021: iload #13
    //   1023: ifne -> 1030
    //   1026: iconst_1
    //   1027: goto -> 1031
    //   1030: iconst_0
    //   1031: istore #11
    //   1033: aload #7
    //   1035: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1038: ldc 'cnt_x'
    //   1040: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1043: ldc2_w 10.0
    //   1046: dcmpl
    //   1047: ifle -> 2520
    //   1050: aload #7
    //   1052: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1055: ldc 'skill'
    //   1057: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1060: dconst_0
    //   1061: dcmpl
    //   1062: ifne -> 2520
    //   1065: aload #7
    //   1067: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1070: ldc 'cnt_x'
    //   1072: dconst_0
    //   1073: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1076: aload_0
    //   1077: dload_1
    //   1078: dload_3
    //   1079: dload #5
    //   1081: aload #7
    //   1083: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1086: aload #7
    //   1088: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1091: aload #7
    //   1093: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   1096: ifeq -> 1179
    //   1099: aload #7
    //   1101: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1104: ldc 'NUM_TenShadowsTechnique'
    //   1106: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1109: dconst_0
    //   1110: dcmpl
    //   1111: ifeq -> 1164
    //   1114: aload #7
    //   1116: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1119: ldc 'NUM_TenShadowsTechnique'
    //   1121: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1124: dconst_1
    //   1125: dcmpl
    //   1126: ifne -> 1139
    //   1129: invokestatic random : ()D
    //   1132: ldc2_w 0.75
    //   1135: dcmpl
    //   1136: ifgt -> 1164
    //   1139: aload #7
    //   1141: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1144: ldc 'NUM_TenShadowsTechnique'
    //   1146: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1149: dconst_1
    //   1150: dcmpl
    //   1151: ifle -> 1169
    //   1154: invokestatic random : ()D
    //   1157: ldc2_w 0.95
    //   1160: dcmpl
    //   1161: ifle -> 1169
    //   1164: iload #12
    //   1166: ifne -> 1184
    //   1169: iload #8
    //   1171: ifne -> 1184
    //   1174: iload #13
    //   1176: ifne -> 1184
    //   1179: iload #11
    //   1181: ifeq -> 2261
    //   1184: iload #11
    //   1186: ifeq -> 1213
    //   1189: ldc2_w 20.0
    //   1192: dstore #18
    //   1194: ldc2_w 20.0
    //   1197: dstore #20
    //   1199: aload #7
    //   1201: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1204: ldc 'flag_domain'
    //   1206: iconst_0
    //   1207: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1210: goto -> 1919
    //   1213: iconst_0
    //   1214: istore #33
    //   1216: iload #33
    //   1218: sipush #256
    //   1221: if_icmpge -> 1919
    //   1224: ldc2_w 4.0
    //   1227: invokestatic random : ()D
    //   1230: ldc2_w 16.0
    //   1233: dmul
    //   1234: invokestatic ceil : (D)D
    //   1237: dadd
    //   1238: dstore #18
    //   1240: dload #24
    //   1242: dconst_1
    //   1243: dadd
    //   1244: dstore #24
    //   1246: dload #24
    //   1248: ldc2_w 128.0
    //   1251: dcmpl
    //   1252: ifle -> 1261
    //   1255: iconst_1
    //   1256: istore #14
    //   1258: goto -> 1919
    //   1261: iload #8
    //   1263: ifeq -> 1305
    //   1266: aload #7
    //   1268: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1271: ldc 'TenShadowsTechnique14'
    //   1273: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1276: iload #13
    //   1278: ifeq -> 1285
    //   1281: iconst_1
    //   1282: goto -> 1286
    //   1285: iconst_0
    //   1286: i2d
    //   1287: dcmpl
    //   1288: iflt -> 1299
    //   1291: ldc2_w 18.0
    //   1294: dstore #18
    //   1296: goto -> 1403
    //   1299: iconst_0
    //   1300: istore #8
    //   1302: goto -> 1913
    //   1305: aload #7
    //   1307: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1310: ldc 'flag_agito'
    //   1312: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1315: ifeq -> 1355
    //   1318: aload #7
    //   1320: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1323: ldc 'TenShadowsTechnique13'
    //   1325: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1328: dconst_0
    //   1329: dcmpl
    //   1330: iflt -> 1341
    //   1333: ldc2_w 17.0
    //   1336: dstore #18
    //   1338: goto -> 1403
    //   1341: aload #7
    //   1343: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1346: ldc 'flag_agito'
    //   1348: iconst_0
    //   1349: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1352: goto -> 1913
    //   1355: aload #7
    //   1357: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1360: dload #18
    //   1362: ldc2_w 4.0
    //   1365: dsub
    //   1366: invokestatic round : (D)J
    //   1369: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   1374: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1377: dconst_0
    //   1378: dcmpg
    //   1379: ifgt -> 1403
    //   1382: dload #18
    //   1384: ldc2_w 7.0
    //   1387: dcmpl
    //   1388: ifeq -> 1403
    //   1391: dload #18
    //   1393: ldc2_w 17.0
    //   1396: dcmpl
    //   1397: ifeq -> 1403
    //   1400: goto -> 1913
    //   1403: aload #7
    //   1405: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1408: ldc 'TenShadowsTechnique3'
    //   1410: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1413: dconst_0
    //   1414: dcmpg
    //   1415: ifge -> 1439
    //   1418: dload #18
    //   1420: ldc2_w 5.0
    //   1423: dcmpl
    //   1424: ifeq -> 1913
    //   1427: dload #18
    //   1429: ldc2_w 6.0
    //   1432: dcmpl
    //   1433: ifne -> 1439
    //   1436: goto -> 1913
    //   1439: aload #7
    //   1441: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1444: ldc 'TenShadowsTechnique13'
    //   1446: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1449: dconst_0
    //   1450: dcmpg
    //   1451: ifge -> 1493
    //   1454: dload #18
    //   1456: ldc2_w 8.0
    //   1459: dcmpl
    //   1460: ifeq -> 1913
    //   1463: dload #18
    //   1465: ldc2_w 9.0
    //   1468: dcmpl
    //   1469: ifeq -> 1913
    //   1472: dload #18
    //   1474: ldc2_w 13.0
    //   1477: dcmpl
    //   1478: ifeq -> 1913
    //   1481: dload #18
    //   1483: ldc2_w 15.0
    //   1486: dcmpl
    //   1487: ifne -> 1493
    //   1490: goto -> 1913
    //   1493: dload #18
    //   1495: ldc2_w 5.0
    //   1498: dcmpl
    //   1499: ifeq -> 1511
    //   1502: dload #18
    //   1504: ldc2_w 6.0
    //   1507: dcmpl
    //   1508: ifne -> 1524
    //   1511: ldc2_w 20.0
    //   1514: dstore #20
    //   1516: iload #10
    //   1518: ifne -> 1919
    //   1521: goto -> 1913
    //   1524: dload #18
    //   1526: ldc2_w 7.0
    //   1529: dcmpl
    //   1530: ifne -> 1605
    //   1533: ldc2_w 20.0
    //   1536: dstore #20
    //   1538: aload #7
    //   1540: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1543: ldc 'TenShadowsTechnique1'
    //   1545: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1548: ldc2_w -2.0
    //   1551: dcmpg
    //   1552: ifgt -> 1570
    //   1555: aload #7
    //   1557: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1560: ldc 'TenShadowsTechnique2'
    //   1562: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1565: dconst_0
    //   1566: dcmpl
    //   1567: ifge -> 1919
    //   1570: aload #7
    //   1572: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1575: ldc 'TenShadowsTechnique1'
    //   1577: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1580: dconst_0
    //   1581: dcmpl
    //   1582: iflt -> 1913
    //   1585: aload #7
    //   1587: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1590: ldc 'TenShadowsTechnique2'
    //   1592: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1595: ldc2_w -2.0
    //   1598: dcmpg
    //   1599: ifle -> 1919
    //   1602: goto -> 1913
    //   1605: dload #18
    //   1607: ldc2_w 8.0
    //   1610: dcmpl
    //   1611: ifne -> 1622
    //   1614: ldc2_w 20.0
    //   1617: dstore #20
    //   1619: goto -> 1919
    //   1622: dload #18
    //   1624: ldc2_w 9.0
    //   1627: dcmpl
    //   1628: ifne -> 1639
    //   1631: ldc2_w 20.0
    //   1634: dstore #20
    //   1636: goto -> 1919
    //   1639: dload #18
    //   1641: ldc2_w 10.0
    //   1644: dcmpl
    //   1645: ifne -> 1661
    //   1648: ldc2_w 20.0
    //   1651: dstore #20
    //   1653: iload #13
    //   1655: ifeq -> 1919
    //   1658: goto -> 1913
    //   1661: dload #18
    //   1663: ldc2_w 11.0
    //   1666: dcmpl
    //   1667: ifne -> 1688
    //   1670: ldc2_w 20.0
    //   1673: dstore #20
    //   1675: invokestatic random : ()D
    //   1678: ldc2_w 0.5
    //   1681: dcmpg
    //   1682: ifge -> 1919
    //   1685: goto -> 1913
    //   1688: dload #18
    //   1690: ldc2_w 12.0
    //   1693: dcmpl
    //   1694: ifne -> 1715
    //   1697: ldc2_w 20.0
    //   1700: dstore #20
    //   1702: invokestatic random : ()D
    //   1705: ldc2_w 0.8
    //   1708: dcmpg
    //   1709: ifge -> 1919
    //   1712: goto -> 1913
    //   1715: dload #18
    //   1717: ldc2_w 13.0
    //   1720: dcmpl
    //   1721: ifne -> 1732
    //   1724: ldc2_w 20.0
    //   1727: dstore #20
    //   1729: goto -> 1919
    //   1732: dload #18
    //   1734: ldc2_w 14.0
    //   1737: dcmpl
    //   1738: ifne -> 1749
    //   1741: ldc2_w 20.0
    //   1744: dstore #20
    //   1746: goto -> 1919
    //   1749: dload #18
    //   1751: ldc2_w 15.0
    //   1754: dcmpl
    //   1755: ifne -> 1766
    //   1758: ldc2_w 20.0
    //   1761: dstore #20
    //   1763: goto -> 1919
    //   1766: dload #18
    //   1768: ldc2_w 17.0
    //   1771: dcmpl
    //   1772: ifne -> 1849
    //   1775: ldc2_w 20.0
    //   1778: dstore #20
    //   1780: aload #7
    //   1782: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1785: ldc 'TenShadowsTechnique4'
    //   1787: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1790: dconst_0
    //   1791: dcmpl
    //   1792: ifle -> 1913
    //   1795: aload #7
    //   1797: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1800: ldc 'TenShadowsTechnique5'
    //   1802: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1805: ldc2_w -2.0
    //   1808: dcmpg
    //   1809: ifgt -> 1913
    //   1812: aload #7
    //   1814: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1817: ldc 'TenShadowsTechnique9'
    //   1819: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1822: ldc2_w -2.0
    //   1825: dcmpg
    //   1826: ifgt -> 1913
    //   1829: aload #7
    //   1831: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1834: ldc 'TenShadowsTechnique11'
    //   1836: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1839: ldc2_w -2.0
    //   1842: dcmpg
    //   1843: ifle -> 1919
    //   1846: goto -> 1913
    //   1849: dload #18
    //   1851: ldc2_w 18.0
    //   1854: dcmpl
    //   1855: ifne -> 1876
    //   1858: ldc2_w 20.0
    //   1861: dstore #20
    //   1863: iload #8
    //   1865: ifne -> 1919
    //   1868: iload #13
    //   1870: ifeq -> 1919
    //   1873: goto -> 1913
    //   1876: dload #18
    //   1878: ldc2_w 20.0
    //   1881: dcmpl
    //   1882: ifne -> 1913
    //   1885: ldc2_w 20.0
    //   1888: dstore #20
    //   1890: aload_0
    //   1891: dload_1
    //   1892: dload_3
    //   1893: dload #5
    //   1895: aload #7
    //   1897: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   1900: ifne -> 1913
    //   1903: iload #10
    //   1905: ifne -> 1913
    //   1908: iload #13
    //   1910: ifeq -> 1919
    //   1913: iinc #33, 1
    //   1916: goto -> 1216
    //   1919: iload #14
    //   1921: ifeq -> 1933
    //   1924: aload_0
    //   1925: aload #7
    //   1927: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1930: goto -> 2520
    //   1933: aload #7
    //   1935: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1938: ldc 'cnt_x'
    //   1940: dconst_0
    //   1941: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1944: aload #7
    //   1946: instanceof net/minecraft/world/entity/LivingEntity
    //   1949: ifeq -> 1967
    //   1952: aload #7
    //   1954: checkcast net/minecraft/world/entity/LivingEntity
    //   1957: astore #33
    //   1959: aload #33
    //   1961: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1964: goto -> 1970
    //   1967: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1970: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1973: iload #10
    //   1975: ifeq -> 1990
    //   1978: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SWORD_BLACK : Lnet/minecraftforge/registries/RegistryObject;
    //   1981: invokevirtual get : ()Ljava/lang/Object;
    //   1984: checkcast net/minecraft/world/item/Item
    //   1987: goto -> 1993
    //   1990: getstatic net/minecraft/world/item/Items.f_42383_ : Lnet/minecraft/world/item/Item;
    //   1993: if_acmpne -> 2069
    //   1996: aload #7
    //   1998: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2001: ldc 'HasWeapon1'
    //   2003: iconst_1
    //   2004: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2007: aload #7
    //   2009: instanceof net/minecraft/world/entity/LivingEntity
    //   2012: ifeq -> 2069
    //   2015: aload #7
    //   2017: checkcast net/minecraft/world/entity/LivingEntity
    //   2020: astore #34
    //   2022: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2025: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2028: astore #35
    //   2030: aload #35
    //   2032: iconst_1
    //   2033: invokevirtual m_41764_ : (I)V
    //   2036: aload #34
    //   2038: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   2041: aload #35
    //   2043: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   2046: aload #34
    //   2048: instanceof net/minecraft/world/entity/player/Player
    //   2051: ifeq -> 2069
    //   2054: aload #34
    //   2056: checkcast net/minecraft/world/entity/player/Player
    //   2059: astore #36
    //   2061: aload #36
    //   2063: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   2066: invokevirtual m_6596_ : ()V
    //   2069: aload #7
    //   2071: instanceof net/minecraft/world/entity/LivingEntity
    //   2074: ifeq -> 2131
    //   2077: aload #7
    //   2079: checkcast net/minecraft/world/entity/LivingEntity
    //   2082: astore #33
    //   2084: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2087: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2090: astore #34
    //   2092: aload #34
    //   2094: iconst_1
    //   2095: invokevirtual m_41764_ : (I)V
    //   2098: aload #33
    //   2100: getstatic net/minecraft/world/InteractionHand.OFF_HAND : Lnet/minecraft/world/InteractionHand;
    //   2103: aload #34
    //   2105: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   2108: aload #33
    //   2110: instanceof net/minecraft/world/entity/player/Player
    //   2113: ifeq -> 2131
    //   2116: aload #33
    //   2118: checkcast net/minecraft/world/entity/player/Player
    //   2121: astore #35
    //   2123: aload #35
    //   2125: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   2128: invokevirtual m_6596_ : ()V
    //   2131: aload #7
    //   2133: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2136: ldc 'skill'
    //   2138: ldc2_w 600
    //   2141: dload #18
    //   2143: invokestatic round : (D)J
    //   2146: ladd
    //   2147: l2d
    //   2148: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2151: aload #7
    //   2153: instanceof net/minecraft/world/entity/LivingEntity
    //   2156: ifeq -> 2205
    //   2159: aload #7
    //   2161: checkcast net/minecraft/world/entity/LivingEntity
    //   2164: astore #33
    //   2166: aload #33
    //   2168: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2171: invokevirtual m_5776_ : ()Z
    //   2174: ifne -> 2205
    //   2177: aload #33
    //   2179: new net/minecraft/world/effect/MobEffectInstance
    //   2182: dup
    //   2183: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   2186: invokevirtual get : ()Ljava/lang/Object;
    //   2189: checkcast net/minecraft/world/effect/MobEffect
    //   2192: dload #20
    //   2194: d2i
    //   2195: iconst_0
    //   2196: iconst_0
    //   2197: iconst_0
    //   2198: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2201: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2204: pop
    //   2205: aload #7
    //   2207: instanceof net/minecraft/world/entity/LivingEntity
    //   2210: ifeq -> 2258
    //   2213: aload #7
    //   2215: checkcast net/minecraft/world/entity/LivingEntity
    //   2218: astore #33
    //   2220: aload #33
    //   2222: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2225: invokevirtual m_5776_ : ()Z
    //   2228: ifne -> 2258
    //   2231: aload #33
    //   2233: new net/minecraft/world/effect/MobEffectInstance
    //   2236: dup
    //   2237: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2240: invokevirtual get : ()Ljava/lang/Object;
    //   2243: checkcast net/minecraft/world/effect/MobEffect
    //   2246: ldc 2147483647
    //   2248: iconst_0
    //   2249: iconst_0
    //   2250: iconst_0
    //   2251: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2254: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2257: pop
    //   2258: goto -> 2520
    //   2261: aload_0
    //   2262: aload #7
    //   2264: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2267: iload #13
    //   2269: ifne -> 2520
    //   2272: aload #7
    //   2274: instanceof net/minecraft/world/entity/LivingEntity
    //   2277: ifeq -> 2295
    //   2280: aload #7
    //   2282: checkcast net/minecraft/world/entity/LivingEntity
    //   2285: astore #33
    //   2287: aload #33
    //   2289: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2292: goto -> 2298
    //   2295: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2298: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2301: instanceof net/minecraft/world/item/SwordItem
    //   2304: ifne -> 2520
    //   2307: aload #7
    //   2309: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2312: ldc 'HasWeapon1'
    //   2314: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2317: ifeq -> 2520
    //   2320: aload #7
    //   2322: instanceof net/minecraft/world/entity/LivingEntity
    //   2325: ifeq -> 2413
    //   2328: aload #7
    //   2330: checkcast net/minecraft/world/entity/LivingEntity
    //   2333: astore #34
    //   2335: iload #10
    //   2337: ifeq -> 2359
    //   2340: new net/minecraft/world/item/ItemStack
    //   2343: dup
    //   2344: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SWORD_BLACK : Lnet/minecraftforge/registries/RegistryObject;
    //   2347: invokevirtual get : ()Ljava/lang/Object;
    //   2350: checkcast net/minecraft/world/level/ItemLike
    //   2353: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   2356: goto -> 2369
    //   2359: new net/minecraft/world/item/ItemStack
    //   2362: dup
    //   2363: getstatic net/minecraft/world/item/Items.f_42383_ : Lnet/minecraft/world/item/Item;
    //   2366: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   2369: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2372: astore #35
    //   2374: aload #35
    //   2376: iconst_1
    //   2377: invokevirtual m_41764_ : (I)V
    //   2380: aload #34
    //   2382: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   2385: aload #35
    //   2387: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   2390: aload #34
    //   2392: instanceof net/minecraft/world/entity/player/Player
    //   2395: ifeq -> 2413
    //   2398: aload #34
    //   2400: checkcast net/minecraft/world/entity/player/Player
    //   2403: astore #36
    //   2405: aload #36
    //   2407: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   2410: invokevirtual m_6596_ : ()V
    //   2413: aload #7
    //   2415: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2418: ldc 'HasWeapon1'
    //   2420: iconst_0
    //   2421: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2424: goto -> 2520
    //   2427: aload #7
    //   2429: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2432: ldc 'cnt_x'
    //   2434: dconst_0
    //   2435: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2438: aload #7
    //   2440: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2443: ldc 'cnt_rest'
    //   2445: aload #7
    //   2447: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2450: ldc 'cnt_rest'
    //   2452: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2455: dconst_1
    //   2456: dadd
    //   2457: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2460: aload #7
    //   2462: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2465: ldc 'cnt_rest'
    //   2467: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2470: ldc2_w 120.0
    //   2473: dcmpl
    //   2474: ifle -> 2520
    //   2477: aload #7
    //   2479: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2482: ldc 'cnt_rest'
    //   2484: dconst_0
    //   2485: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2488: aload #7
    //   2490: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2493: ldc 'skill'
    //   2495: dconst_1
    //   2496: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2499: aload_0
    //   2500: dload_1
    //   2501: dload_3
    //   2502: dload #5
    //   2504: aload #7
    //   2506: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2509: aload #7
    //   2511: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2514: ldc 'skill'
    //   2516: dconst_0
    //   2517: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2520: return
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
    //   #41	-> 62
    //   #42	-> 69
    //   #43	-> 76
    //   #44	-> 81
    //   #45	-> 91
    //   #46	-> 104
    //   #47	-> 115
    //   #48	-> 126
    //   #49	-> 131
    //   #50	-> 140
    //   #51	-> 159
    //   #49	-> 165
    //   #53	-> 171
    //   #54	-> 176
    //   #55	-> 189
    //   #58	-> 202
    //   #59	-> 207
    //   #60	-> 212
    //   #62	-> 220
    //   #63	-> 225
    //   #65	-> 230
    //   #66	-> 256
    //   #67	-> 282
    //   #69	-> 305
    //   #70	-> 331
    //   #71	-> 357
    //   #74	-> 380
    //   #75	-> 427
    //   #76	-> 442
    //   #77	-> 464
    //   #78	-> 475
    //   #79	-> 500
    //   #81	-> 506
    //   #82	-> 518
    //   #83	-> 566
    //   #84	-> 618
    //   #85	-> 632
    //   #86	-> 643
    //   #87	-> 720
    //   #89	-> 797
    //   #90	-> 802
    //   #91	-> 846
    //   #92	-> 898
    //   #93	-> 912
    //   #94	-> 923
    //   #95	-> 1003
    //   #97	-> 1033
    //   #98	-> 1065
    //   #99	-> 1076
    //   #100	-> 1086
    //   #101	-> 1091
    //   #102	-> 1141
    //   #103	-> 1184
    //   #104	-> 1189
    //   #105	-> 1194
    //   #106	-> 1199
    //   #108	-> 1213
    //   #109	-> 1224
    //   #110	-> 1240
    //   #111	-> 1246
    //   #112	-> 1255
    //   #113	-> 1258
    //   #115	-> 1261
    //   #116	-> 1266
    //   #117	-> 1291
    //   #119	-> 1299
    //   #120	-> 1302
    //   #122	-> 1305
    //   #123	-> 1318
    //   #124	-> 1333
    //   #126	-> 1341
    //   #127	-> 1352
    //   #129	-> 1355
    //   #130	-> 1382
    //   #131	-> 1400
    //   #134	-> 1403
    //   #135	-> 1418
    //   #136	-> 1436
    //   #139	-> 1439
    //   #140	-> 1454
    //   #141	-> 1490
    //   #144	-> 1493
    //   #145	-> 1511
    //   #146	-> 1516
    //   #147	-> 1521
    //   #149	-> 1524
    //   #150	-> 1533
    //   #151	-> 1538
    //   #152	-> 1572
    //   #153	-> 1602
    //   #155	-> 1605
    //   #156	-> 1614
    //   #157	-> 1622
    //   #158	-> 1631
    //   #159	-> 1639
    //   #160	-> 1648
    //   #161	-> 1653
    //   #162	-> 1658
    //   #165	-> 1661
    //   #166	-> 1670
    //   #167	-> 1675
    //   #168	-> 1685
    //   #170	-> 1688
    //   #171	-> 1697
    //   #172	-> 1702
    //   #173	-> 1712
    //   #175	-> 1715
    //   #176	-> 1724
    //   #177	-> 1732
    //   #178	-> 1741
    //   #179	-> 1749
    //   #180	-> 1758
    //   #181	-> 1766
    //   #182	-> 1775
    //   #183	-> 1780
    //   #184	-> 1814
    //   #185	-> 1846
    //   #187	-> 1849
    //   #188	-> 1858
    //   #189	-> 1863
    //   #190	-> 1873
    //   #192	-> 1876
    //   #193	-> 1885
    //   #194	-> 1890
    //   #108	-> 1913
    //   #204	-> 1919
    //   #205	-> 1924
    //   #207	-> 1933
    //   #208	-> 1944
    //   #209	-> 1996
    //   #210	-> 2007
    //   #211	-> 2022
    //   #212	-> 2030
    //   #213	-> 2036
    //   #214	-> 2046
    //   #215	-> 2061
    //   #218	-> 2069
    //   #219	-> 2084
    //   #220	-> 2092
    //   #221	-> 2098
    //   #222	-> 2108
    //   #223	-> 2123
    //   #225	-> 2131
    //   #226	-> 2151
    //   #227	-> 2177
    //   #228	-> 2205
    //   #229	-> 2231
    //   #232	-> 2261
    //   #233	-> 2267
    //   #234	-> 2272
    //   #235	-> 2307
    //   #236	-> 2320
    //   #237	-> 2335
    //   #238	-> 2374
    //   #239	-> 2380
    //   #240	-> 2390
    //   #241	-> 2405
    //   #243	-> 2413
    //   #251	-> 2427
    //   #252	-> 2438
    //   #253	-> 2460
    //   #254	-> 2477
    //   #255	-> 2488
    //   #256	-> 2499
    //   #257	-> 2509
    //   #261	-> 2520
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   134	37	32	index0	I
    //   245	11	32	_livEnt9	Lnet/minecraft/world/entity/LivingEntity;
    //   271	34	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   320	11	32	_livEnt11	Lnet/minecraft/world/entity/LivingEntity;
    //   346	34	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   395	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   538	25	35	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   581	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   607	25	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   668	8	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   694	8	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   745	8	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   771	8	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   817	25	35	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   861	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   887	25	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   945	8	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   971	8	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1216	703	33	index1	I
    //   1959	8	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2061	8	36	_player	Lnet/minecraft/world/entity/player/Player;
    //   2030	39	35	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   2022	47	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2123	8	35	_player	Lnet/minecraft/world/entity/player/Player;
    //   2092	39	34	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   2084	47	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2166	39	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2220	38	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2287	8	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2405	8	36	_player	Lnet/minecraft/world/entity/player/Player;
    //   2374	39	35	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   2335	78	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	2521	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2521	1	x	D
    //   0	2521	3	y	D
    //   0	2521	5	z	D
    //   0	2521	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2512	8	flagMahorage	Z
    //   12	2509	9	reChange	Z
    //   15	2506	10	young	Z
    //   18	2503	11	domain	Z
    //   21	2500	12	StrongEnemy	Z
    //   24	2497	13	sukuna	Z
    //   27	2494	14	failed	Z
    //   30	2491	15	awaked	Z
    //   33	2488	16	NUM2	D
    //   36	2485	18	rnd	D
    //   39	2482	20	tick	D
    //   42	2479	22	NUM1	D
    //   45	2476	24	count_a	D
    //   48	2473	26	level_strength	D
    //   51	2470	28	level_resistance	D
    //   54	2467	30	level_physical_gifted	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIFushiguroMegumiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */