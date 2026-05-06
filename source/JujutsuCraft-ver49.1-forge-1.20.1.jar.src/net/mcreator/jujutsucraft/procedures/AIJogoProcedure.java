package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIJogoProcedure {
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
    //   18: iconst_0
    //   19: istore #16
    //   21: iconst_0
    //   22: istore #17
    //   24: iconst_0
    //   25: istore #18
    //   27: aload #7
    //   29: invokevirtual m_6084_ : ()Z
    //   32: ifeq -> 1824
    //   35: aload_0
    //   36: dload_1
    //   37: dload_3
    //   38: dload #5
    //   40: aload #7
    //   42: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   45: aload #7
    //   47: instanceof net/minecraft/world/entity/LivingEntity
    //   50: ifeq -> 71
    //   53: aload #7
    //   55: checkcast net/minecraft/world/entity/LivingEntity
    //   58: astore #19
    //   60: aload #19
    //   62: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   65: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   68: ifne -> 119
    //   71: aload #7
    //   73: instanceof net/minecraft/world/entity/LivingEntity
    //   76: ifeq -> 119
    //   79: aload #7
    //   81: checkcast net/minecraft/world/entity/LivingEntity
    //   84: astore #20
    //   86: aload #20
    //   88: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   91: invokevirtual m_5776_ : ()Z
    //   94: ifne -> 119
    //   97: aload #20
    //   99: new net/minecraft/world/effect/MobEffectInstance
    //   102: dup
    //   103: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   106: ldc 2147483647
    //   108: bipush #18
    //   110: iconst_0
    //   111: iconst_0
    //   112: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   115: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   118: pop
    //   119: aload #7
    //   121: instanceof net/minecraft/world/entity/LivingEntity
    //   124: ifeq -> 145
    //   127: aload #7
    //   129: checkcast net/minecraft/world/entity/LivingEntity
    //   132: astore #19
    //   134: aload #19
    //   136: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   139: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   142: ifne -> 192
    //   145: aload #7
    //   147: instanceof net/minecraft/world/entity/LivingEntity
    //   150: ifeq -> 192
    //   153: aload #7
    //   155: checkcast net/minecraft/world/entity/LivingEntity
    //   158: astore #20
    //   160: aload #20
    //   162: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   165: invokevirtual m_5776_ : ()Z
    //   168: ifne -> 192
    //   171: aload #20
    //   173: new net/minecraft/world/effect/MobEffectInstance
    //   176: dup
    //   177: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   180: ldc 2147483647
    //   182: iconst_3
    //   183: iconst_0
    //   184: iconst_0
    //   185: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   188: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   191: pop
    //   192: aload #7
    //   194: instanceof net/minecraft/world/entity/Mob
    //   197: ifeq -> 215
    //   200: aload #7
    //   202: checkcast net/minecraft/world/entity/Mob
    //   205: astore #19
    //   207: aload #19
    //   209: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   212: goto -> 216
    //   215: aconst_null
    //   216: instanceof net/minecraft/world/entity/LivingEntity
    //   219: ifeq -> 1813
    //   222: aload #7
    //   224: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   227: ldc 'cnt_x'
    //   229: aload #7
    //   231: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   234: ldc 'cnt_x'
    //   236: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   239: dconst_1
    //   240: dadd
    //   241: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   244: aload #7
    //   246: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   249: ldc 'cnt_x'
    //   251: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   254: ldc2_w 10.0
    //   257: dcmpl
    //   258: ifle -> 1824
    //   261: aload #7
    //   263: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   266: ldc 'skill'
    //   268: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   271: dconst_0
    //   272: dcmpl
    //   273: ifne -> 1824
    //   276: aload_0
    //   277: dload_1
    //   278: dload_3
    //   279: dload #5
    //   281: aload #7
    //   283: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   286: istore #17
    //   288: aload #7
    //   290: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   293: ldc 'cnt_x'
    //   295: dconst_0
    //   296: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   299: aload #7
    //   301: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   304: aload #7
    //   306: instanceof net/minecraft/world/entity/Mob
    //   309: ifeq -> 327
    //   312: aload #7
    //   314: checkcast net/minecraft/world/entity/Mob
    //   317: astore #20
    //   319: aload #20
    //   321: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   324: goto -> 328
    //   327: aconst_null
    //   328: astore #23
    //   330: aload #23
    //   332: instanceof net/minecraft/world/entity/LivingEntity
    //   335: ifeq -> 621
    //   338: aload #23
    //   340: checkcast net/minecraft/world/entity/LivingEntity
    //   343: astore #21
    //   345: aload #21
    //   347: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   350: invokevirtual get : ()Ljava/lang/Object;
    //   353: checkcast net/minecraft/world/effect/MobEffect
    //   356: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   359: ifeq -> 621
    //   362: aload #7
    //   364: instanceof net/minecraft/world/entity/Mob
    //   367: ifeq -> 385
    //   370: aload #7
    //   372: checkcast net/minecraft/world/entity/Mob
    //   375: astore #22
    //   377: aload #22
    //   379: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   382: goto -> 386
    //   385: aconst_null
    //   386: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   389: ldc 'skill'
    //   391: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   394: ldc2_w 107.0
    //   397: dcmpl
    //   398: ifne -> 621
    //   401: aload #7
    //   403: instanceof net/minecraft/world/entity/LivingEntity
    //   406: ifeq -> 453
    //   409: aload #7
    //   411: checkcast net/minecraft/world/entity/LivingEntity
    //   414: astore #23
    //   416: aload #23
    //   418: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   421: invokevirtual get : ()Ljava/lang/Object;
    //   424: checkcast net/minecraft/world/effect/MobEffect
    //   427: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   430: ifeq -> 453
    //   433: aload #23
    //   435: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   438: invokevirtual get : ()Ljava/lang/Object;
    //   441: checkcast net/minecraft/world/effect/MobEffect
    //   444: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   447: invokevirtual m_19557_ : ()I
    //   450: goto -> 454
    //   453: iconst_0
    //   454: bipush #30
    //   456: if_icmpgt -> 621
    //   459: aload #7
    //   461: instanceof net/minecraft/world/entity/LivingEntity
    //   464: ifeq -> 511
    //   467: aload #7
    //   469: checkcast net/minecraft/world/entity/LivingEntity
    //   472: astore #24
    //   474: aload #24
    //   476: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   479: invokevirtual get : ()Ljava/lang/Object;
    //   482: checkcast net/minecraft/world/effect/MobEffect
    //   485: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   488: ifeq -> 511
    //   491: aload #24
    //   493: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   496: invokevirtual get : ()Ljava/lang/Object;
    //   499: checkcast net/minecraft/world/effect/MobEffect
    //   502: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   505: invokevirtual m_19557_ : ()I
    //   508: goto -> 512
    //   511: iconst_0
    //   512: bipush #30
    //   514: if_icmpgt -> 621
    //   517: aload #7
    //   519: instanceof net/minecraft/world/entity/LivingEntity
    //   522: ifeq -> 565
    //   525: aload #7
    //   527: checkcast net/minecraft/world/entity/LivingEntity
    //   530: astore #25
    //   532: aload #25
    //   534: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   537: invokevirtual m_5776_ : ()Z
    //   540: ifne -> 565
    //   543: aload #25
    //   545: new net/minecraft/world/effect/MobEffectInstance
    //   548: dup
    //   549: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   552: bipush #60
    //   554: bipush #9
    //   556: iconst_0
    //   557: iconst_0
    //   558: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   561: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   564: pop
    //   565: aload #7
    //   567: instanceof net/minecraft/world/entity/LivingEntity
    //   570: ifeq -> 618
    //   573: aload #7
    //   575: checkcast net/minecraft/world/entity/LivingEntity
    //   578: astore #25
    //   580: aload #25
    //   582: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   585: invokevirtual m_5776_ : ()Z
    //   588: ifne -> 618
    //   591: aload #25
    //   593: new net/minecraft/world/effect/MobEffectInstance
    //   596: dup
    //   597: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   600: invokevirtual get : ()Ljava/lang/Object;
    //   603: checkcast net/minecraft/world/effect/MobEffect
    //   606: bipush #15
    //   608: iconst_0
    //   609: iconst_0
    //   610: iconst_0
    //   611: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   614: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   617: pop
    //   618: iconst_1
    //   619: istore #18
    //   621: aload #7
    //   623: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   626: ifeq -> 657
    //   629: invokestatic random : ()D
    //   632: ldc2_w 0.1
    //   635: dcmpl
    //   636: ifgt -> 662
    //   639: aload #7
    //   641: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   644: ldc 'UseCursedTechnique'
    //   646: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   649: ifne -> 662
    //   652: iload #18
    //   654: ifne -> 662
    //   657: iload #17
    //   659: ifeq -> 1804
    //   662: iload #17
    //   664: ifeq -> 680
    //   667: ldc2_w 20.0
    //   670: dstore #10
    //   672: ldc2_w 20.0
    //   675: dstore #8
    //   677: goto -> 1663
    //   680: aload #7
    //   682: instanceof net/minecraft/world/entity/LivingEntity
    //   685: ifeq -> 703
    //   688: aload #7
    //   690: checkcast net/minecraft/world/entity/LivingEntity
    //   693: astore #21
    //   695: aload #21
    //   697: invokevirtual m_21223_ : ()F
    //   700: goto -> 705
    //   703: ldc -1.0
    //   705: aload #7
    //   707: instanceof net/minecraft/world/entity/LivingEntity
    //   710: ifeq -> 728
    //   713: aload #7
    //   715: checkcast net/minecraft/world/entity/LivingEntity
    //   718: astore #20
    //   720: aload #20
    //   722: invokevirtual m_21233_ : ()F
    //   725: goto -> 730
    //   728: ldc -1.0
    //   730: fdiv
    //   731: f2d
    //   732: dstore #12
    //   734: dload #12
    //   736: ldc2_w 0.66
    //   739: dcmpl
    //   740: iflt -> 754
    //   743: aload #7
    //   745: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   748: ldc 'flag1'
    //   750: iconst_0
    //   751: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   754: dload #12
    //   756: ldc2_w 0.33
    //   759: dcmpl
    //   760: iflt -> 774
    //   763: aload #7
    //   765: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   768: ldc 'flag2'
    //   770: iconst_0
    //   771: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   774: aload #7
    //   776: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   779: dstore #14
    //   781: iload #18
    //   783: ifeq -> 799
    //   786: ldc2_w 5.0
    //   789: dstore #8
    //   791: ldc2_w 90.0
    //   794: dstore #10
    //   796: goto -> 1663
    //   799: aload #7
    //   801: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   804: ldc 'flag1'
    //   806: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   809: ifne -> 854
    //   812: dload #12
    //   814: ldc2_w 0.66
    //   817: dcmpg
    //   818: ifge -> 854
    //   821: dload #14
    //   823: ldc2_w 16.0
    //   826: dcmpl
    //   827: ifle -> 854
    //   830: aload #7
    //   832: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   835: ldc 'flag1'
    //   837: iconst_1
    //   838: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   841: ldc2_w 9.0
    //   844: dstore #8
    //   846: ldc2_w 250.0
    //   849: dstore #10
    //   851: goto -> 1663
    //   854: aload #7
    //   856: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   859: ldc 'flag2'
    //   861: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   864: ifne -> 1149
    //   867: dload #12
    //   869: ldc2_w 0.33
    //   872: dcmpg
    //   873: ifge -> 1149
    //   876: dload #14
    //   878: ldc2_w 16.0
    //   881: dcmpg
    //   882: ifge -> 1149
    //   885: aload #7
    //   887: instanceof net/minecraft/world/entity/LivingEntity
    //   890: ifeq -> 917
    //   893: aload #7
    //   895: checkcast net/minecraft/world/entity/LivingEntity
    //   898: astore #20
    //   900: aload #20
    //   902: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   905: invokevirtual get : ()Ljava/lang/Object;
    //   908: checkcast net/minecraft/world/effect/MobEffect
    //   911: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   914: ifne -> 1149
    //   917: aload #7
    //   919: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   922: ldc 'flag2'
    //   924: iconst_1
    //   925: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   928: aload #7
    //   930: instanceof net/minecraft/world/entity/Mob
    //   933: ifeq -> 951
    //   936: aload #7
    //   938: checkcast net/minecraft/world/entity/Mob
    //   941: astore #21
    //   943: aload #21
    //   945: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   948: goto -> 952
    //   951: aconst_null
    //   952: astore #26
    //   954: aload #26
    //   956: instanceof net/minecraft/world/entity/LivingEntity
    //   959: ifeq -> 994
    //   962: aload #26
    //   964: checkcast net/minecraft/world/entity/LivingEntity
    //   967: astore #22
    //   969: aload #22
    //   971: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   974: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   977: ifeq -> 994
    //   980: aload #22
    //   982: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   985: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   988: invokevirtual m_19564_ : ()I
    //   991: goto -> 995
    //   994: iconst_0
    //   995: aload #7
    //   997: instanceof net/minecraft/world/entity/LivingEntity
    //   1000: ifeq -> 1035
    //   1003: aload #7
    //   1005: checkcast net/minecraft/world/entity/LivingEntity
    //   1008: astore #23
    //   1010: aload #23
    //   1012: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1015: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1018: ifeq -> 1035
    //   1021: aload #23
    //   1023: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1026: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1029: invokevirtual m_19564_ : ()I
    //   1032: goto -> 1036
    //   1035: iconst_0
    //   1036: iconst_5
    //   1037: iadd
    //   1038: if_icmplt -> 1112
    //   1041: aload #7
    //   1043: instanceof net/minecraft/world/entity/Mob
    //   1046: ifeq -> 1064
    //   1049: aload #7
    //   1051: checkcast net/minecraft/world/entity/Mob
    //   1054: astore #24
    //   1056: aload #24
    //   1058: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1061: goto -> 1065
    //   1064: aconst_null
    //   1065: astore #26
    //   1067: aload #26
    //   1069: instanceof net/minecraft/world/entity/LivingEntity
    //   1072: ifeq -> 1099
    //   1075: aload #26
    //   1077: checkcast net/minecraft/world/entity/LivingEntity
    //   1080: astore #25
    //   1082: aload #25
    //   1084: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1087: invokevirtual get : ()Ljava/lang/Object;
    //   1090: checkcast net/minecraft/world/effect/MobEffect
    //   1093: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1096: ifne -> 1112
    //   1099: ldc2_w 15.0
    //   1102: dstore #8
    //   1104: ldc2_w 625.0
    //   1107: dstore #10
    //   1109: goto -> 1663
    //   1112: aload #7
    //   1114: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1117: ldc 'flag_domain'
    //   1119: iconst_1
    //   1120: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1123: aload_0
    //   1124: dload_1
    //   1125: dload_3
    //   1126: dload #5
    //   1128: aload #7
    //   1130: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   1133: ifeq -> 1663
    //   1136: ldc2_w 20.0
    //   1139: dstore #10
    //   1141: ldc2_w 20.0
    //   1144: dstore #8
    //   1146: goto -> 1663
    //   1149: iconst_0
    //   1150: istore #21
    //   1152: iload #21
    //   1154: sipush #256
    //   1157: if_icmpge -> 1663
    //   1160: ldc2_w 4
    //   1163: invokestatic random : ()D
    //   1166: ldc2_w 16.0
    //   1169: dmul
    //   1170: invokestatic round : (D)J
    //   1173: ladd
    //   1174: l2d
    //   1175: dstore #8
    //   1177: dload #8
    //   1179: ldc2_w 5.0
    //   1182: dcmpl
    //   1183: ifne -> 1194
    //   1186: ldc2_w 90.0
    //   1189: dstore #10
    //   1191: goto -> 1663
    //   1194: dload #8
    //   1196: ldc2_w 6.0
    //   1199: dcmpl
    //   1200: ifne -> 1229
    //   1203: ldc2_w 60.0
    //   1206: dstore #10
    //   1208: dload #14
    //   1210: ldc2_w 6.0
    //   1213: dcmpg
    //   1214: iflt -> 1657
    //   1217: dload #14
    //   1219: ldc2_w 12.0
    //   1222: dcmpl
    //   1223: ifle -> 1663
    //   1226: goto -> 1657
    //   1229: dload #8
    //   1231: ldc2_w 7.0
    //   1234: dcmpl
    //   1235: ifne -> 1246
    //   1238: ldc2_w 75.0
    //   1241: dstore #10
    //   1243: goto -> 1663
    //   1246: dload #8
    //   1248: ldc2_w 8.0
    //   1251: dcmpl
    //   1252: ifne -> 1263
    //   1255: ldc2_w 75.0
    //   1258: dstore #10
    //   1260: goto -> 1663
    //   1263: dload #8
    //   1265: ldc2_w 9.0
    //   1268: dcmpl
    //   1269: ifne -> 1302
    //   1272: ldc2_w 250.0
    //   1275: dstore #10
    //   1277: invokestatic random : ()D
    //   1280: ldc2_w 0.15
    //   1283: dcmpl
    //   1284: ifle -> 1290
    //   1287: goto -> 1657
    //   1290: dload #14
    //   1292: ldc2_w 16.0
    //   1295: dcmpg
    //   1296: ifge -> 1663
    //   1299: goto -> 1657
    //   1302: dload #8
    //   1304: ldc2_w 10.0
    //   1307: dcmpl
    //   1308: ifne -> 1314
    //   1311: goto -> 1657
    //   1314: dload #8
    //   1316: ldc2_w 15.0
    //   1319: dcmpl
    //   1320: ifne -> 1458
    //   1323: ldc2_w 625.0
    //   1326: dstore #10
    //   1328: aload #7
    //   1330: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1333: ldc 'cnt_target'
    //   1335: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1338: ldc2_w 600.0
    //   1341: dcmpg
    //   1342: ifge -> 1348
    //   1345: goto -> 1657
    //   1348: aload #7
    //   1350: instanceof net/minecraft/world/entity/LivingEntity
    //   1353: ifeq -> 1371
    //   1356: aload #7
    //   1358: checkcast net/minecraft/world/entity/LivingEntity
    //   1361: astore #22
    //   1363: aload #22
    //   1365: invokevirtual m_21223_ : ()F
    //   1368: goto -> 1373
    //   1371: ldc -1.0
    //   1373: aload #7
    //   1375: instanceof net/minecraft/world/entity/LivingEntity
    //   1378: ifeq -> 1396
    //   1381: aload #7
    //   1383: checkcast net/minecraft/world/entity/LivingEntity
    //   1386: astore #23
    //   1388: aload #23
    //   1390: invokevirtual m_21233_ : ()F
    //   1393: goto -> 1398
    //   1396: ldc -1.0
    //   1398: fdiv
    //   1399: f2d
    //   1400: ldc2_w 0.33
    //   1403: dcmpl
    //   1404: ifle -> 1410
    //   1407: goto -> 1657
    //   1410: invokestatic random : ()D
    //   1413: ldc2_w 0.075
    //   1416: dcmpl
    //   1417: ifgt -> 1657
    //   1420: aload #7
    //   1422: instanceof net/minecraft/world/entity/LivingEntity
    //   1425: ifeq -> 1455
    //   1428: aload #7
    //   1430: checkcast net/minecraft/world/entity/LivingEntity
    //   1433: astore #22
    //   1435: aload #22
    //   1437: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   1440: invokevirtual get : ()Ljava/lang/Object;
    //   1443: checkcast net/minecraft/world/effect/MobEffect
    //   1446: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1449: ifeq -> 1455
    //   1452: goto -> 1657
    //   1455: goto -> 1663
    //   1458: dload #8
    //   1460: ldc2_w 20.0
    //   1463: dcmpl
    //   1464: ifne -> 1657
    //   1467: ldc2_w 20.0
    //   1470: dstore #10
    //   1472: aload #7
    //   1474: instanceof net/minecraft/world/entity/Mob
    //   1477: ifeq -> 1495
    //   1480: aload #7
    //   1482: checkcast net/minecraft/world/entity/Mob
    //   1485: astore #22
    //   1487: aload #22
    //   1489: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1492: goto -> 1496
    //   1495: aconst_null
    //   1496: astore #27
    //   1498: aload #27
    //   1500: instanceof net/minecraft/world/entity/LivingEntity
    //   1503: ifeq -> 1644
    //   1506: aload #27
    //   1508: checkcast net/minecraft/world/entity/LivingEntity
    //   1511: astore #23
    //   1513: aload #23
    //   1515: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1518: invokevirtual get : ()Ljava/lang/Object;
    //   1521: checkcast net/minecraft/world/effect/MobEffect
    //   1524: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1527: ifeq -> 1644
    //   1530: aload #7
    //   1532: instanceof net/minecraft/world/entity/Mob
    //   1535: ifeq -> 1553
    //   1538: aload #7
    //   1540: checkcast net/minecraft/world/entity/Mob
    //   1543: astore #24
    //   1545: aload #24
    //   1547: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1550: goto -> 1554
    //   1553: aconst_null
    //   1554: astore #27
    //   1556: aload #27
    //   1558: instanceof net/minecraft/world/entity/LivingEntity
    //   1561: ifeq -> 1596
    //   1564: aload #27
    //   1566: checkcast net/minecraft/world/entity/LivingEntity
    //   1569: astore #25
    //   1571: aload #25
    //   1573: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1576: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1579: ifeq -> 1596
    //   1582: aload #25
    //   1584: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1587: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1590: invokevirtual m_19564_ : ()I
    //   1593: goto -> 1597
    //   1596: iconst_0
    //   1597: aload #7
    //   1599: instanceof net/minecraft/world/entity/LivingEntity
    //   1602: ifeq -> 1637
    //   1605: aload #7
    //   1607: checkcast net/minecraft/world/entity/LivingEntity
    //   1610: astore #26
    //   1612: aload #26
    //   1614: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1617: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1620: ifeq -> 1637
    //   1623: aload #26
    //   1625: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1628: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1631: invokevirtual m_19564_ : ()I
    //   1634: goto -> 1638
    //   1637: iconst_0
    //   1638: if_icmple -> 1644
    //   1641: goto -> 1657
    //   1644: aload_0
    //   1645: dload_1
    //   1646: dload_3
    //   1647: dload #5
    //   1649: aload #7
    //   1651: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   1654: ifeq -> 1663
    //   1657: iinc #21, 1
    //   1660: goto -> 1152
    //   1663: aload #7
    //   1665: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1668: ldc 'skill'
    //   1670: ldc2_w 400.0
    //   1673: dload #8
    //   1675: dadd
    //   1676: invokestatic round : (D)J
    //   1679: l2d
    //   1680: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1683: aload #7
    //   1685: instanceof net/minecraft/world/entity/LivingEntity
    //   1688: ifeq -> 1736
    //   1691: aload #7
    //   1693: checkcast net/minecraft/world/entity/LivingEntity
    //   1696: astore #20
    //   1698: aload #20
    //   1700: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1703: invokevirtual m_5776_ : ()Z
    //   1706: ifne -> 1736
    //   1709: aload #20
    //   1711: new net/minecraft/world/effect/MobEffectInstance
    //   1714: dup
    //   1715: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1718: invokevirtual get : ()Ljava/lang/Object;
    //   1721: checkcast net/minecraft/world/effect/MobEffect
    //   1724: ldc 2147483647
    //   1726: iconst_0
    //   1727: iconst_0
    //   1728: iconst_0
    //   1729: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1732: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1735: pop
    //   1736: aload #7
    //   1738: instanceof net/minecraft/world/entity/LivingEntity
    //   1741: ifeq -> 1790
    //   1744: aload #7
    //   1746: checkcast net/minecraft/world/entity/LivingEntity
    //   1749: astore #20
    //   1751: aload #20
    //   1753: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1756: invokevirtual m_5776_ : ()Z
    //   1759: ifne -> 1790
    //   1762: aload #20
    //   1764: new net/minecraft/world/effect/MobEffectInstance
    //   1767: dup
    //   1768: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1771: invokevirtual get : ()Ljava/lang/Object;
    //   1774: checkcast net/minecraft/world/effect/MobEffect
    //   1777: dload #10
    //   1779: d2i
    //   1780: iconst_0
    //   1781: iconst_0
    //   1782: iconst_0
    //   1783: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1786: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1789: pop
    //   1790: aload #7
    //   1792: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1795: ldc 'UseCursedTechnique'
    //   1797: iconst_0
    //   1798: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1801: goto -> 1824
    //   1804: aload_0
    //   1805: aload #7
    //   1807: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1810: goto -> 1824
    //   1813: aload #7
    //   1815: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1818: ldc 'cnt_x'
    //   1820: dconst_0
    //   1821: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1824: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 5
    //   #16	-> 6
    //   #17	-> 9
    //   #18	-> 12
    //   #19	-> 15
    //   #20	-> 18
    //   #21	-> 21
    //   #22	-> 24
    //   #23	-> 27
    //   #24	-> 35
    //   #25	-> 45
    //   #26	-> 71
    //   #27	-> 97
    //   #29	-> 119
    //   #30	-> 145
    //   #31	-> 171
    //   #33	-> 192
    //   #34	-> 222
    //   #35	-> 244
    //   #36	-> 276
    //   #37	-> 288
    //   #38	-> 299
    //   #39	-> 304
    //   #40	-> 362
    //   #41	-> 401
    //   #42	-> 459
    //   #43	-> 517
    //   #44	-> 543
    //   #45	-> 565
    //   #46	-> 591
    //   #47	-> 618
    //   #50	-> 621
    //   #51	-> 662
    //   #52	-> 667
    //   #53	-> 672
    //   #55	-> 680
    //   #56	-> 734
    //   #57	-> 743
    //   #59	-> 754
    //   #60	-> 763
    //   #62	-> 774
    //   #63	-> 781
    //   #64	-> 786
    //   #65	-> 791
    //   #66	-> 799
    //   #67	-> 830
    //   #68	-> 841
    //   #69	-> 846
    //   #70	-> 854
    //   #71	-> 917
    //   #72	-> 928
    //   #73	-> 980
    //   #74	-> 994
    //   #75	-> 1041
    //   #76	-> 1099
    //   #77	-> 1104
    //   #79	-> 1112
    //   #80	-> 1123
    //   #81	-> 1136
    //   #82	-> 1141
    //   #86	-> 1149
    //   #87	-> 1160
    //   #88	-> 1177
    //   #89	-> 1186
    //   #90	-> 1194
    //   #91	-> 1203
    //   #92	-> 1208
    //   #93	-> 1226
    //   #95	-> 1229
    //   #96	-> 1238
    //   #97	-> 1246
    //   #98	-> 1255
    //   #99	-> 1263
    //   #100	-> 1272
    //   #101	-> 1277
    //   #102	-> 1287
    //   #104	-> 1290
    //   #105	-> 1299
    //   #107	-> 1302
    //   #108	-> 1311
    //   #109	-> 1314
    //   #110	-> 1323
    //   #111	-> 1328
    //   #112	-> 1345
    //   #114	-> 1348
    //   #115	-> 1407
    //   #117	-> 1410
    //   #118	-> 1452
    //   #120	-> 1458
    //   #121	-> 1467
    //   #122	-> 1472
    //   #123	-> 1530
    //   #124	-> 1582
    //   #125	-> 1596
    //   #126	-> 1641
    //   #128	-> 1644
    //   #86	-> 1657
    //   #138	-> 1663
    //   #139	-> 1683
    //   #140	-> 1709
    //   #141	-> 1736
    //   #142	-> 1762
    //   #143	-> 1790
    //   #145	-> 1804
    //   #149	-> 1813
    //   #152	-> 1824
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   60	11	19	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   86	33	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   134	11	19	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   160	32	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   207	8	19	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   319	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   377	8	22	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   416	37	23	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   474	37	24	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   532	33	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   580	38	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   345	276	21	_livEnt13	Lnet/minecraft/world/entity/LivingEntity;
    //   695	8	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   720	8	20	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   900	17	20	_livEnt28	Lnet/minecraft/world/entity/LivingEntity;
    //   943	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   969	25	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1010	25	23	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1056	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1082	17	25	_livEnt34	Lnet/minecraft/world/entity/LivingEntity;
    //   1363	8	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1388	8	23	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1435	20	22	_livEnt39	Lnet/minecraft/world/entity/LivingEntity;
    //   1487	8	22	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1545	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1571	25	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1612	25	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1513	131	23	_livEnt41	Lnet/minecraft/world/entity/LivingEntity;
    //   1152	511	21	index0	I
    //   1698	38	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1751	39	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1825	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1825	1	x	D
    //   0	1825	3	y	D
    //   0	1825	5	z	D
    //   0	1825	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1816	8	rnd	D
    //   12	1813	10	tick	D
    //   15	1810	12	health	D
    //   18	1807	14	distance	D
    //   21	1804	16	infinity	Z
    //   24	1801	17	domain	Z
    //   27	1798	18	flame_battle	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIJogoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */