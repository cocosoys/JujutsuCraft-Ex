package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class HighSpeedOnEffectActiveTickProcedure {
  public static void execute(LevelAccessor world, Entity entity, double amplifier) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: aconst_null
    //   6: astore #4
    //   8: iconst_0
    //   9: istore #5
    //   11: iconst_0
    //   12: istore #6
    //   14: iconst_0
    //   15: istore #7
    //   17: iconst_0
    //   18: istore #8
    //   20: dconst_0
    //   21: dstore #9
    //   23: dconst_0
    //   24: dstore #11
    //   26: dconst_0
    //   27: dstore #13
    //   29: dconst_0
    //   30: dstore #15
    //   32: dconst_0
    //   33: dstore #17
    //   35: dconst_0
    //   36: dstore #19
    //   38: dconst_0
    //   39: dstore #21
    //   41: dconst_0
    //   42: dstore #23
    //   44: dconst_0
    //   45: dstore #25
    //   47: dconst_0
    //   48: dstore #27
    //   50: dconst_0
    //   51: dstore #29
    //   53: dconst_0
    //   54: dstore #31
    //   56: dconst_0
    //   57: dstore #33
    //   59: dconst_0
    //   60: dstore #35
    //   62: dload_2
    //   63: dconst_0
    //   64: dcmpl
    //   65: ifle -> 3055
    //   68: aload_1
    //   69: instanceof net/minecraft/world/entity/Mob
    //   72: ifeq -> 89
    //   75: aload_1
    //   76: checkcast net/minecraft/world/entity/Mob
    //   79: astore #37
    //   81: aload #37
    //   83: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   86: goto -> 90
    //   89: aconst_null
    //   90: astore #4
    //   92: aload #4
    //   94: instanceof net/minecraft/world/entity/LivingEntity
    //   97: ifeq -> 3055
    //   100: aload_1
    //   101: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   104: ldc 'cnt_target'
    //   106: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   109: ldc2_w 6.0
    //   112: dcmpl
    //   113: ifle -> 3055
    //   116: aload_1
    //   117: instanceof net/minecraft/world/entity/LivingEntity
    //   120: ifeq -> 146
    //   123: aload_1
    //   124: checkcast net/minecraft/world/entity/LivingEntity
    //   127: astore #37
    //   129: aload #37
    //   131: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   134: invokevirtual get : ()Ljava/lang/Object;
    //   137: checkcast net/minecraft/world/effect/MobEffect
    //   140: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   143: ifne -> 3055
    //   146: aload_1
    //   147: instanceof net/minecraft/world/entity/LivingEntity
    //   150: ifeq -> 176
    //   153: aload_1
    //   154: checkcast net/minecraft/world/entity/LivingEntity
    //   157: astore #38
    //   159: aload #38
    //   161: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   164: invokevirtual get : ()Ljava/lang/Object;
    //   167: checkcast net/minecraft/world/effect/MobEffect
    //   170: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   173: ifne -> 3055
    //   176: aload_1
    //   177: instanceof net/minecraft/world/entity/LivingEntity
    //   180: ifeq -> 206
    //   183: aload_1
    //   184: checkcast net/minecraft/world/entity/LivingEntity
    //   187: astore #39
    //   189: aload #39
    //   191: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STUN : Lnet/minecraftforge/registries/RegistryObject;
    //   194: invokevirtual get : ()Ljava/lang/Object;
    //   197: checkcast net/minecraft/world/effect/MobEffect
    //   200: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   203: ifne -> 3055
    //   206: aload_1
    //   207: instanceof net/minecraft/world/entity/Mob
    //   210: ifeq -> 227
    //   213: aload_1
    //   214: checkcast net/minecraft/world/entity/Mob
    //   217: astore #40
    //   219: aload #40
    //   221: invokevirtual m_21573_ : ()Lnet/minecraft/world/entity/ai/navigation/PathNavigation;
    //   224: invokevirtual m_26573_ : ()V
    //   227: aload_1
    //   228: invokevirtual m_20206_ : ()F
    //   231: f2d
    //   232: dstore #25
    //   234: aload_1
    //   235: invokevirtual m_20205_ : ()F
    //   238: f2d
    //   239: dstore #35
    //   241: aload_1
    //   242: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   245: dstore #15
    //   247: aload_0
    //   248: aload_1
    //   249: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   252: ifeq -> 3008
    //   255: aload #4
    //   257: invokevirtual m_20185_ : ()D
    //   260: dstore #17
    //   262: aload #4
    //   264: invokevirtual m_20186_ : ()D
    //   267: aload #4
    //   269: invokevirtual m_20206_ : ()F
    //   272: f2d
    //   273: ldc2_w 0.75
    //   276: dmul
    //   277: dadd
    //   278: dstore #31
    //   280: aload #4
    //   282: invokevirtual m_20189_ : ()D
    //   285: dstore #19
    //   287: dload #17
    //   289: dload #31
    //   291: dload #19
    //   293: aload_1
    //   294: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   297: aload_1
    //   298: invokevirtual m_146908_ : ()F
    //   301: f2d
    //   302: dstore #21
    //   304: aload_1
    //   305: invokevirtual m_146909_ : ()F
    //   308: f2d
    //   309: dstore #33
    //   311: aload_1
    //   312: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   315: dstore #27
    //   317: aload_1
    //   318: instanceof net/mcreator/jujutsucraft/entity/FushiguroTojiBugEntity
    //   321: ifne -> 340
    //   324: aload_1
    //   325: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
    //   328: ifne -> 340
    //   331: dload #15
    //   333: ldc2_w 1.5
    //   336: dcmpl
    //   337: ifle -> 346
    //   340: iconst_1
    //   341: istore #8
    //   343: goto -> 604
    //   346: aload #4
    //   348: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   351: ldc 'skill'
    //   353: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   356: dconst_0
    //   357: dcmpl
    //   358: ifne -> 480
    //   361: aload #4
    //   363: instanceof net/minecraft/world/entity/LivingEntity
    //   366: ifeq -> 413
    //   369: aload #4
    //   371: checkcast net/minecraft/world/entity/LivingEntity
    //   374: astore #40
    //   376: aload #40
    //   378: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   381: invokevirtual get : ()Ljava/lang/Object;
    //   384: checkcast net/minecraft/world/effect/MobEffect
    //   387: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   390: ifeq -> 413
    //   393: aload #40
    //   395: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   398: invokevirtual get : ()Ljava/lang/Object;
    //   401: checkcast net/minecraft/world/effect/MobEffect
    //   404: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   407: invokevirtual m_19557_ : ()I
    //   410: goto -> 414
    //   413: iconst_0
    //   414: bipush #10
    //   416: if_icmpgt -> 477
    //   419: aload #4
    //   421: instanceof net/minecraft/world/entity/LivingEntity
    //   424: ifeq -> 471
    //   427: aload #4
    //   429: checkcast net/minecraft/world/entity/LivingEntity
    //   432: astore #41
    //   434: aload #41
    //   436: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   439: invokevirtual get : ()Ljava/lang/Object;
    //   442: checkcast net/minecraft/world/effect/MobEffect
    //   445: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   448: ifeq -> 471
    //   451: aload #41
    //   453: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   456: invokevirtual get : ()Ljava/lang/Object;
    //   459: checkcast net/minecraft/world/effect/MobEffect
    //   462: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   465: invokevirtual m_19557_ : ()I
    //   468: goto -> 472
    //   471: iconst_0
    //   472: bipush #10
    //   474: if_icmple -> 480
    //   477: iconst_1
    //   478: istore #8
    //   480: dload #27
    //   482: ldc2_w 32.0
    //   485: dcmpl
    //   486: ifle -> 492
    //   489: iconst_1
    //   490: istore #8
    //   492: aload_1
    //   493: instanceof net/minecraft/world/entity/LivingEntity
    //   496: ifeq -> 530
    //   499: aload_1
    //   500: checkcast net/minecraft/world/entity/LivingEntity
    //   503: astore #40
    //   505: aload #40
    //   507: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   510: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   513: ifeq -> 530
    //   516: aload #40
    //   518: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   521: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   524: invokevirtual m_19564_ : ()I
    //   527: goto -> 531
    //   530: iconst_0
    //   531: i2d
    //   532: ldc2_w 0.5
    //   535: dmul
    //   536: aload #4
    //   538: instanceof net/minecraft/world/entity/LivingEntity
    //   541: ifeq -> 576
    //   544: aload #4
    //   546: checkcast net/minecraft/world/entity/LivingEntity
    //   549: astore #41
    //   551: aload #41
    //   553: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   556: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   559: ifeq -> 576
    //   562: aload #41
    //   564: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   567: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   570: invokevirtual m_19564_ : ()I
    //   573: goto -> 577
    //   576: iconst_0
    //   577: i2d
    //   578: dcmpl
    //   579: iflt -> 585
    //   582: iconst_1
    //   583: istore #8
    //   585: aload_1
    //   586: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   589: ldc 'cnt_backstep'
    //   591: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   594: ldc2_w 10.0
    //   597: dcmpl
    //   598: ifle -> 604
    //   601: iconst_1
    //   602: istore #7
    //   604: iconst_0
    //   605: istore #6
    //   607: iload #8
    //   609: ifeq -> 988
    //   612: iconst_0
    //   613: istore #40
    //   615: iload #40
    //   617: bipush #32
    //   619: if_icmpge -> 988
    //   622: aload_1
    //   623: astore #41
    //   625: aload #41
    //   627: dload #21
    //   629: invokestatic random : ()D
    //   632: ldc2_w 0.5
    //   635: dsub
    //   636: ldc2_w 90.0
    //   639: dmul
    //   640: dload #27
    //   642: ldc2_w 32.0
    //   645: dcmpl
    //   646: ifle -> 672
    //   649: ldc2_w 32.0
    //   652: dload #27
    //   654: ldc2_w 64.0
    //   657: invokestatic min : (DD)D
    //   660: ldc2_w 32.0
    //   663: dsub
    //   664: dsub
    //   665: ldc2_w 32.0
    //   668: ddiv
    //   669: goto -> 684
    //   672: dload #27
    //   674: ldc2_w 32.0
    //   677: invokestatic min : (DD)D
    //   680: ldc2_w 32.0
    //   683: ddiv
    //   684: dmul
    //   685: dadd
    //   686: d2f
    //   687: invokevirtual m_146922_ : (F)V
    //   690: aload #41
    //   692: dload #33
    //   694: d2f
    //   695: invokevirtual m_146926_ : (F)V
    //   698: aload #41
    //   700: aload #41
    //   702: invokevirtual m_146908_ : ()F
    //   705: invokevirtual m_5618_ : (F)V
    //   708: aload #41
    //   710: aload #41
    //   712: invokevirtual m_146908_ : ()F
    //   715: invokevirtual m_5616_ : (F)V
    //   718: aload #41
    //   720: aload #41
    //   722: invokevirtual m_146908_ : ()F
    //   725: putfield f_19859_ : F
    //   728: aload #41
    //   730: aload #41
    //   732: invokevirtual m_146909_ : ()F
    //   735: putfield f_19860_ : F
    //   738: aload #41
    //   740: instanceof net/minecraft/world/entity/LivingEntity
    //   743: ifeq -> 773
    //   746: aload #41
    //   748: checkcast net/minecraft/world/entity/LivingEntity
    //   751: astore #42
    //   753: aload #42
    //   755: aload #42
    //   757: invokevirtual m_146908_ : ()F
    //   760: putfield f_20884_ : F
    //   763: aload #42
    //   765: aload #42
    //   767: invokevirtual m_146908_ : ()F
    //   770: putfield f_20886_ : F
    //   773: iconst_0
    //   774: istore #41
    //   776: iload #41
    //   778: iconst_4
    //   779: if_icmpge -> 974
    //   782: aload_1
    //   783: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   786: new net/minecraft/world/level/ClipContext
    //   789: dup
    //   790: aload_1
    //   791: fconst_1
    //   792: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   795: aload_1
    //   796: fconst_1
    //   797: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   800: aload_1
    //   801: fconst_1
    //   802: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   805: ldc2_w 3.0
    //   808: dload #15
    //   810: dmul
    //   811: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   814: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   817: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   820: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   823: aload_1
    //   824: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   827: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   830: invokevirtual m_6662_ : ()Lnet/minecraft/world/phys/HitResult$Type;
    //   833: getstatic net/minecraft/world/phys/HitResult$Type.BLOCK : Lnet/minecraft/world/phys/HitResult$Type;
    //   836: if_acmpne -> 962
    //   839: aload_1
    //   840: invokevirtual m_146909_ : ()F
    //   843: ldc_w 90.0
    //   846: fcmpl
    //   847: iflt -> 853
    //   850: goto -> 974
    //   853: aload_1
    //   854: astore #42
    //   856: aload #42
    //   858: aload_1
    //   859: invokevirtual m_146908_ : ()F
    //   862: invokevirtual m_146922_ : (F)V
    //   865: aload #42
    //   867: aload_1
    //   868: invokevirtual m_146909_ : ()F
    //   871: ldc_w 10.0
    //   874: fsub
    //   875: ldc_w 90.0
    //   878: invokestatic max : (FF)F
    //   881: invokevirtual m_146926_ : (F)V
    //   884: aload #42
    //   886: aload #42
    //   888: invokevirtual m_146908_ : ()F
    //   891: invokevirtual m_5618_ : (F)V
    //   894: aload #42
    //   896: aload #42
    //   898: invokevirtual m_146908_ : ()F
    //   901: invokevirtual m_5616_ : (F)V
    //   904: aload #42
    //   906: aload #42
    //   908: invokevirtual m_146908_ : ()F
    //   911: putfield f_19859_ : F
    //   914: aload #42
    //   916: aload #42
    //   918: invokevirtual m_146909_ : ()F
    //   921: putfield f_19860_ : F
    //   924: aload #42
    //   926: instanceof net/minecraft/world/entity/LivingEntity
    //   929: ifeq -> 959
    //   932: aload #42
    //   934: checkcast net/minecraft/world/entity/LivingEntity
    //   937: astore #43
    //   939: aload #43
    //   941: aload #43
    //   943: invokevirtual m_146908_ : ()F
    //   946: putfield f_20884_ : F
    //   949: aload #43
    //   951: aload #43
    //   953: invokevirtual m_146908_ : ()F
    //   956: putfield f_20886_ : F
    //   959: goto -> 968
    //   962: iconst_1
    //   963: istore #6
    //   965: goto -> 974
    //   968: iinc #41, 1
    //   971: goto -> 776
    //   974: iload #6
    //   976: ifeq -> 982
    //   979: goto -> 988
    //   982: iinc #40, 1
    //   985: goto -> 615
    //   988: iload #6
    //   990: ifeq -> 998
    //   993: iload #7
    //   995: ifeq -> 1476
    //   998: iconst_0
    //   999: istore #40
    //   1001: iload #40
    //   1003: bipush #32
    //   1005: if_icmpge -> 1476
    //   1008: dload #27
    //   1010: ldc2_w 8.0
    //   1013: dcmpg
    //   1014: ifge -> 1128
    //   1017: aload_1
    //   1018: astore #41
    //   1020: aload #41
    //   1022: dload #21
    //   1024: ldc2_w 180.0
    //   1027: dadd
    //   1028: invokestatic random : ()D
    //   1031: ldc2_w 0.5
    //   1034: dsub
    //   1035: ldc2_w 180.0
    //   1038: dmul
    //   1039: dadd
    //   1040: d2f
    //   1041: invokevirtual m_146922_ : (F)V
    //   1044: aload #41
    //   1046: fconst_0
    //   1047: invokevirtual m_146926_ : (F)V
    //   1050: aload #41
    //   1052: aload #41
    //   1054: invokevirtual m_146908_ : ()F
    //   1057: invokevirtual m_5618_ : (F)V
    //   1060: aload #41
    //   1062: aload #41
    //   1064: invokevirtual m_146908_ : ()F
    //   1067: invokevirtual m_5616_ : (F)V
    //   1070: aload #41
    //   1072: aload #41
    //   1074: invokevirtual m_146908_ : ()F
    //   1077: putfield f_19859_ : F
    //   1080: aload #41
    //   1082: aload #41
    //   1084: invokevirtual m_146909_ : ()F
    //   1087: putfield f_19860_ : F
    //   1090: aload #41
    //   1092: instanceof net/minecraft/world/entity/LivingEntity
    //   1095: ifeq -> 1125
    //   1098: aload #41
    //   1100: checkcast net/minecraft/world/entity/LivingEntity
    //   1103: astore #42
    //   1105: aload #42
    //   1107: aload #42
    //   1109: invokevirtual m_146908_ : ()F
    //   1112: putfield f_20884_ : F
    //   1115: aload #42
    //   1117: aload #42
    //   1119: invokevirtual m_146908_ : ()F
    //   1122: putfield f_20886_ : F
    //   1125: goto -> 1261
    //   1128: aload_1
    //   1129: astore #41
    //   1131: aload #41
    //   1133: dload #21
    //   1135: aload_1
    //   1136: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1139: ldc 'cnt_target'
    //   1141: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1144: ldc2_w 100.0
    //   1147: drem
    //   1148: ldc2_w 50.0
    //   1151: dcmpg
    //   1152: ifge -> 1160
    //   1155: bipush #90
    //   1157: goto -> 1162
    //   1160: bipush #-90
    //   1162: i2d
    //   1163: dadd
    //   1164: invokestatic random : ()D
    //   1167: ldc2_w 0.5
    //   1170: dsub
    //   1171: ldc2_w 90.0
    //   1174: dmul
    //   1175: dadd
    //   1176: d2f
    //   1177: invokevirtual m_146922_ : (F)V
    //   1180: aload #41
    //   1182: fconst_0
    //   1183: invokevirtual m_146926_ : (F)V
    //   1186: aload #41
    //   1188: aload #41
    //   1190: invokevirtual m_146908_ : ()F
    //   1193: invokevirtual m_5618_ : (F)V
    //   1196: aload #41
    //   1198: aload #41
    //   1200: invokevirtual m_146908_ : ()F
    //   1203: invokevirtual m_5616_ : (F)V
    //   1206: aload #41
    //   1208: aload #41
    //   1210: invokevirtual m_146908_ : ()F
    //   1213: putfield f_19859_ : F
    //   1216: aload #41
    //   1218: aload #41
    //   1220: invokevirtual m_146909_ : ()F
    //   1223: putfield f_19860_ : F
    //   1226: aload #41
    //   1228: instanceof net/minecraft/world/entity/LivingEntity
    //   1231: ifeq -> 1261
    //   1234: aload #41
    //   1236: checkcast net/minecraft/world/entity/LivingEntity
    //   1239: astore #42
    //   1241: aload #42
    //   1243: aload #42
    //   1245: invokevirtual m_146908_ : ()F
    //   1248: putfield f_20884_ : F
    //   1251: aload #42
    //   1253: aload #42
    //   1255: invokevirtual m_146908_ : ()F
    //   1258: putfield f_20886_ : F
    //   1261: iconst_0
    //   1262: istore #41
    //   1264: iload #41
    //   1266: iconst_4
    //   1267: if_icmpge -> 1462
    //   1270: aload_1
    //   1271: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1274: new net/minecraft/world/level/ClipContext
    //   1277: dup
    //   1278: aload_1
    //   1279: fconst_1
    //   1280: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1283: aload_1
    //   1284: fconst_1
    //   1285: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1288: aload_1
    //   1289: fconst_1
    //   1290: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1293: ldc2_w 3.0
    //   1296: dload #15
    //   1298: dmul
    //   1299: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1302: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1305: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   1308: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1311: aload_1
    //   1312: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1315: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1318: invokevirtual m_6662_ : ()Lnet/minecraft/world/phys/HitResult$Type;
    //   1321: getstatic net/minecraft/world/phys/HitResult$Type.BLOCK : Lnet/minecraft/world/phys/HitResult$Type;
    //   1324: if_acmpne -> 1450
    //   1327: aload_1
    //   1328: invokevirtual m_146909_ : ()F
    //   1331: ldc_w 90.0
    //   1334: fcmpl
    //   1335: iflt -> 1341
    //   1338: goto -> 1462
    //   1341: aload_1
    //   1342: astore #42
    //   1344: aload #42
    //   1346: aload_1
    //   1347: invokevirtual m_146908_ : ()F
    //   1350: invokevirtual m_146922_ : (F)V
    //   1353: aload #42
    //   1355: aload_1
    //   1356: invokevirtual m_146909_ : ()F
    //   1359: ldc_w 10.0
    //   1362: fsub
    //   1363: ldc_w 90.0
    //   1366: invokestatic max : (FF)F
    //   1369: invokevirtual m_146926_ : (F)V
    //   1372: aload #42
    //   1374: aload #42
    //   1376: invokevirtual m_146908_ : ()F
    //   1379: invokevirtual m_5618_ : (F)V
    //   1382: aload #42
    //   1384: aload #42
    //   1386: invokevirtual m_146908_ : ()F
    //   1389: invokevirtual m_5616_ : (F)V
    //   1392: aload #42
    //   1394: aload #42
    //   1396: invokevirtual m_146908_ : ()F
    //   1399: putfield f_19859_ : F
    //   1402: aload #42
    //   1404: aload #42
    //   1406: invokevirtual m_146909_ : ()F
    //   1409: putfield f_19860_ : F
    //   1412: aload #42
    //   1414: instanceof net/minecraft/world/entity/LivingEntity
    //   1417: ifeq -> 1447
    //   1420: aload #42
    //   1422: checkcast net/minecraft/world/entity/LivingEntity
    //   1425: astore #43
    //   1427: aload #43
    //   1429: aload #43
    //   1431: invokevirtual m_146908_ : ()F
    //   1434: putfield f_20884_ : F
    //   1437: aload #43
    //   1439: aload #43
    //   1441: invokevirtual m_146908_ : ()F
    //   1444: putfield f_20886_ : F
    //   1447: goto -> 1456
    //   1450: iconst_1
    //   1451: istore #6
    //   1453: goto -> 1462
    //   1456: iinc #41, 1
    //   1459: goto -> 1264
    //   1462: iload #6
    //   1464: ifeq -> 1470
    //   1467: goto -> 1476
    //   1470: iinc #40, 1
    //   1473: goto -> 1001
    //   1476: aload_1
    //   1477: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1480: ldc_w 'x_power'
    //   1483: aload_1
    //   1484: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1487: getfield f_82479_ : D
    //   1490: ldc2_w 3.0
    //   1493: dmul
    //   1494: dload #15
    //   1496: dmul
    //   1497: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1500: aload_1
    //   1501: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1504: ldc_w 'y_power'
    //   1507: aload_1
    //   1508: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1511: getfield f_82480_ : D
    //   1514: ldc2_w 3.0
    //   1517: dmul
    //   1518: dload #15
    //   1520: dmul
    //   1521: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1524: aload_1
    //   1525: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1528: ldc_w 'z_power'
    //   1531: aload_1
    //   1532: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1535: getfield f_82481_ : D
    //   1538: ldc2_w 3.0
    //   1541: dmul
    //   1542: dload #15
    //   1544: dmul
    //   1545: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1548: aload_1
    //   1549: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1552: aload_1
    //   1553: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1556: ldc_w 'x_power'
    //   1559: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1562: aload_1
    //   1563: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1566: ldc_w 'x_power'
    //   1569: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1572: dmul
    //   1573: aload_1
    //   1574: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1577: ldc_w 'y_power'
    //   1580: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1583: aload_1
    //   1584: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1587: ldc_w 'y_power'
    //   1590: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1593: dmul
    //   1594: dadd
    //   1595: aload_1
    //   1596: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1599: ldc_w 'z_power'
    //   1602: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1605: aload_1
    //   1606: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1609: ldc_w 'z_power'
    //   1612: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1615: dmul
    //   1616: dadd
    //   1617: invokestatic sqrt : (D)D
    //   1620: dstore #23
    //   1622: dload #23
    //   1624: ldc2_w 2.0
    //   1627: dmul
    //   1628: dstore #23
    //   1630: dload #23
    //   1632: dconst_0
    //   1633: dcmpl
    //   1634: ifle -> 2089
    //   1637: aload_1
    //   1638: iconst_1
    //   1639: invokevirtual m_6858_ : (Z)V
    //   1642: aload_1
    //   1643: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1646: ldc_w 'x_power'
    //   1649: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1652: dload #23
    //   1654: dconst_1
    //   1655: dmul
    //   1656: ddiv
    //   1657: dstore #9
    //   1659: aload_1
    //   1660: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1663: ldc_w 'y_power'
    //   1666: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1669: dload #23
    //   1671: dconst_1
    //   1672: dmul
    //   1673: ddiv
    //   1674: dstore #11
    //   1676: aload_1
    //   1677: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1680: ldc_w 'z_power'
    //   1683: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1686: dload #23
    //   1688: dconst_1
    //   1689: dmul
    //   1690: ddiv
    //   1691: dstore #13
    //   1693: aload_1
    //   1694: invokevirtual m_20185_ : ()D
    //   1697: dstore #17
    //   1699: aload_1
    //   1700: invokevirtual m_20186_ : ()D
    //   1703: dstore #31
    //   1705: aload_1
    //   1706: invokevirtual m_20189_ : ()D
    //   1709: dstore #19
    //   1711: dconst_0
    //   1712: dstore #27
    //   1714: iconst_0
    //   1715: istore #40
    //   1717: iload #40
    //   1719: dload #23
    //   1721: dconst_1
    //   1722: invokestatic max : (DD)D
    //   1725: invokestatic round : (D)J
    //   1728: l2i
    //   1729: if_icmpge -> 1921
    //   1732: dload #27
    //   1734: dconst_1
    //   1735: dadd
    //   1736: dstore #27
    //   1738: iconst_1
    //   1739: istore #6
    //   1741: aload_0
    //   1742: dload #17
    //   1744: dload #9
    //   1746: dadd
    //   1747: dload #31
    //   1749: dload #11
    //   1751: dadd
    //   1752: dload #19
    //   1754: dload #13
    //   1756: dadd
    //   1757: dload #25
    //   1759: dload #35
    //   1761: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   1764: ifne -> 1791
    //   1767: dload #17
    //   1769: dload #9
    //   1771: dadd
    //   1772: dstore #17
    //   1774: dload #31
    //   1776: dload #11
    //   1778: dadd
    //   1779: dstore #31
    //   1781: dload #19
    //   1783: dload #13
    //   1785: dadd
    //   1786: dstore #19
    //   1788: goto -> 1915
    //   1791: dconst_0
    //   1792: dstore #29
    //   1794: iconst_0
    //   1795: istore #6
    //   1797: iconst_0
    //   1798: istore #41
    //   1800: iload #41
    //   1802: dload #27
    //   1804: dconst_1
    //   1805: dmul
    //   1806: invokestatic round : (D)J
    //   1809: l2i
    //   1810: if_icmpge -> 1907
    //   1813: dload #29
    //   1815: dconst_1
    //   1816: dadd
    //   1817: dstore #29
    //   1819: aload_0
    //   1820: dload #17
    //   1822: dload #9
    //   1824: dadd
    //   1825: dload #31
    //   1827: dload #11
    //   1829: dadd
    //   1830: dload #29
    //   1832: dadd
    //   1833: dload #19
    //   1835: dload #13
    //   1837: dadd
    //   1838: dload #25
    //   1840: dload #35
    //   1842: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   1845: ifne -> 1901
    //   1848: aload_0
    //   1849: dload #17
    //   1851: dload #31
    //   1853: dload #11
    //   1855: dadd
    //   1856: dload #29
    //   1858: dadd
    //   1859: dload #19
    //   1861: dload #25
    //   1863: dload #35
    //   1865: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   1868: ifne -> 1901
    //   1871: iconst_1
    //   1872: istore #6
    //   1874: dload #17
    //   1876: dload #9
    //   1878: dadd
    //   1879: dstore #17
    //   1881: dload #31
    //   1883: dload #11
    //   1885: dadd
    //   1886: dload #29
    //   1888: dadd
    //   1889: dstore #31
    //   1891: dload #19
    //   1893: dload #13
    //   1895: dadd
    //   1896: dstore #19
    //   1898: goto -> 1907
    //   1901: iinc #41, 1
    //   1904: goto -> 1800
    //   1907: iload #6
    //   1909: ifne -> 1915
    //   1912: goto -> 1921
    //   1915: iinc #40, 1
    //   1918: goto -> 1717
    //   1921: iload #6
    //   1923: ifne -> 1938
    //   1926: dload #27
    //   1928: dload #23
    //   1930: ldc2_w 0.5
    //   1933: dmul
    //   1934: dcmpl
    //   1935: iflt -> 1954
    //   1938: iconst_0
    //   1939: istore #6
    //   1941: dload #17
    //   1943: dload #31
    //   1945: dload #19
    //   1947: aload_1
    //   1948: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1951: goto -> 1957
    //   1954: iconst_1
    //   1955: istore #6
    //   1957: iload #6
    //   1959: ifeq -> 2089
    //   1962: aload_1
    //   1963: astore #40
    //   1965: aload #40
    //   1967: aload_1
    //   1968: invokevirtual m_146908_ : ()F
    //   1971: ldc_w 180.0
    //   1974: fadd
    //   1975: f2d
    //   1976: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1979: ldc2_w -90.0
    //   1982: ldc2_w 90.0
    //   1985: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1988: dadd
    //   1989: d2f
    //   1990: invokevirtual m_146922_ : (F)V
    //   1993: aload #40
    //   1995: ldc_w -1.0
    //   1998: aload_1
    //   1999: invokevirtual m_146909_ : ()F
    //   2002: fmul
    //   2003: f2d
    //   2004: ldc2_w 22.5
    //   2007: invokestatic max : (DD)D
    //   2010: d2f
    //   2011: invokevirtual m_146926_ : (F)V
    //   2014: aload #40
    //   2016: aload #40
    //   2018: invokevirtual m_146908_ : ()F
    //   2021: invokevirtual m_5618_ : (F)V
    //   2024: aload #40
    //   2026: aload #40
    //   2028: invokevirtual m_146908_ : ()F
    //   2031: invokevirtual m_5616_ : (F)V
    //   2034: aload #40
    //   2036: aload #40
    //   2038: invokevirtual m_146908_ : ()F
    //   2041: putfield f_19859_ : F
    //   2044: aload #40
    //   2046: aload #40
    //   2048: invokevirtual m_146909_ : ()F
    //   2051: putfield f_19860_ : F
    //   2054: aload #40
    //   2056: instanceof net/minecraft/world/entity/LivingEntity
    //   2059: ifeq -> 2089
    //   2062: aload #40
    //   2064: checkcast net/minecraft/world/entity/LivingEntity
    //   2067: astore #41
    //   2069: aload #41
    //   2071: aload #41
    //   2073: invokevirtual m_146908_ : ()F
    //   2076: putfield f_20884_ : F
    //   2079: aload #41
    //   2081: aload #41
    //   2083: invokevirtual m_146908_ : ()F
    //   2086: putfield f_20886_ : F
    //   2089: aload_1
    //   2090: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2093: ldc_w 'x_power'
    //   2096: aload_1
    //   2097: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2100: getfield f_82479_ : D
    //   2103: ldc2_w 3.0
    //   2106: dmul
    //   2107: dload #15
    //   2109: dmul
    //   2110: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2113: aload_1
    //   2114: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2117: ldc_w 'y_power'
    //   2120: aload_1
    //   2121: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2124: getfield f_82480_ : D
    //   2127: ldc2_w 3.0
    //   2130: dmul
    //   2131: dload #15
    //   2133: dmul
    //   2134: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2137: aload_1
    //   2138: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2141: ldc_w 'z_power'
    //   2144: aload_1
    //   2145: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2148: getfield f_82481_ : D
    //   2151: ldc2_w 3.0
    //   2154: dmul
    //   2155: dload #15
    //   2157: dmul
    //   2158: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2161: aload_1
    //   2162: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   2165: aload_1
    //   2166: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2169: ldc_w 'x_power'
    //   2172: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2175: aload_1
    //   2176: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2179: ldc_w 'x_power'
    //   2182: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2185: dmul
    //   2186: aload_1
    //   2187: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2190: ldc_w 'y_power'
    //   2193: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2196: aload_1
    //   2197: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2200: ldc_w 'y_power'
    //   2203: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2206: dmul
    //   2207: dadd
    //   2208: aload_1
    //   2209: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2212: ldc_w 'z_power'
    //   2215: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2218: aload_1
    //   2219: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2222: ldc_w 'z_power'
    //   2225: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2228: dmul
    //   2229: dadd
    //   2230: invokestatic sqrt : (D)D
    //   2233: dstore #23
    //   2235: dload #23
    //   2237: ldc2_w 2.0
    //   2240: dmul
    //   2241: dstore #23
    //   2243: dload #23
    //   2245: dconst_0
    //   2246: dcmpl
    //   2247: ifle -> 2883
    //   2250: aload_1
    //   2251: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2254: ldc_w 'x_power'
    //   2257: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2260: dload #23
    //   2262: dconst_1
    //   2263: dmul
    //   2264: ddiv
    //   2265: dstore #9
    //   2267: aload_1
    //   2268: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2271: ldc_w 'y_power'
    //   2274: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2277: dload #23
    //   2279: dconst_1
    //   2280: dmul
    //   2281: ddiv
    //   2282: dstore #11
    //   2284: aload_1
    //   2285: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2288: ldc_w 'z_power'
    //   2291: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2294: dload #23
    //   2296: dconst_1
    //   2297: dmul
    //   2298: ddiv
    //   2299: dstore #13
    //   2301: iconst_0
    //   2302: istore #40
    //   2304: iload #40
    //   2306: dload #23
    //   2308: dconst_1
    //   2309: dmul
    //   2310: dconst_1
    //   2311: invokestatic max : (DD)D
    //   2314: invokestatic round : (D)J
    //   2317: l2i
    //   2318: if_icmpge -> 2883
    //   2321: aload_1
    //   2322: invokevirtual m_20185_ : ()D
    //   2325: dstore #17
    //   2327: aload_1
    //   2328: invokevirtual m_20186_ : ()D
    //   2331: dstore #31
    //   2333: aload_1
    //   2334: invokevirtual m_20189_ : ()D
    //   2337: dstore #19
    //   2339: iconst_1
    //   2340: istore #6
    //   2342: dconst_0
    //   2343: dstore #29
    //   2345: aload_0
    //   2346: dload #17
    //   2348: dload #9
    //   2350: dadd
    //   2351: dload #31
    //   2353: dload #11
    //   2355: dadd
    //   2356: dload #19
    //   2358: dload #13
    //   2360: dadd
    //   2361: dload #25
    //   2363: dload #35
    //   2365: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2368: ifeq -> 2464
    //   2371: iconst_0
    //   2372: istore #6
    //   2374: iconst_0
    //   2375: istore #41
    //   2377: iload #41
    //   2379: dload #23
    //   2381: dconst_1
    //   2382: dmul
    //   2383: dconst_1
    //   2384: invokestatic max : (DD)D
    //   2387: invokestatic round : (D)J
    //   2390: l2i
    //   2391: if_icmpge -> 2464
    //   2394: dload #29
    //   2396: dconst_1
    //   2397: dadd
    //   2398: dstore #29
    //   2400: aload_0
    //   2401: dload #17
    //   2403: dload #9
    //   2405: dadd
    //   2406: dload #31
    //   2408: dload #11
    //   2410: dadd
    //   2411: dload #29
    //   2413: dadd
    //   2414: dload #19
    //   2416: dload #13
    //   2418: dadd
    //   2419: dload #25
    //   2421: dload #35
    //   2423: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2426: ifne -> 2458
    //   2429: aload_0
    //   2430: dload #17
    //   2432: dload #31
    //   2434: dload #11
    //   2436: dadd
    //   2437: dload #29
    //   2439: dadd
    //   2440: dload #19
    //   2442: dload #25
    //   2444: dload #35
    //   2446: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2449: ifne -> 2458
    //   2452: iconst_1
    //   2453: istore #6
    //   2455: goto -> 2464
    //   2458: iinc #41, 1
    //   2461: goto -> 2377
    //   2464: iload #6
    //   2466: ifeq -> 2883
    //   2469: dload #31
    //   2471: dload #11
    //   2473: dadd
    //   2474: dload #29
    //   2476: dadd
    //   2477: dstore #31
    //   2479: aload_1
    //   2480: astore #41
    //   2482: aload #41
    //   2484: dload #17
    //   2486: dload #31
    //   2488: dload #19
    //   2490: invokevirtual m_6021_ : (DDD)V
    //   2493: aload #41
    //   2495: instanceof net/minecraft/server/level/ServerPlayer
    //   2498: ifeq -> 2532
    //   2501: aload #41
    //   2503: checkcast net/minecraft/server/level/ServerPlayer
    //   2506: astore #42
    //   2508: aload #42
    //   2510: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2513: dload #17
    //   2515: dload #31
    //   2517: dload #19
    //   2519: aload #41
    //   2521: invokevirtual m_146908_ : ()F
    //   2524: aload #41
    //   2526: invokevirtual m_146909_ : ()F
    //   2529: invokevirtual m_9774_ : (DDDFF)V
    //   2532: aload_0
    //   2533: aload_1
    //   2534: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   2537: ifeq -> 2603
    //   2540: dload #31
    //   2542: dload #11
    //   2544: dload #29
    //   2546: dadd
    //   2547: dsub
    //   2548: dstore #31
    //   2550: aload_1
    //   2551: astore #41
    //   2553: aload #41
    //   2555: dload #17
    //   2557: dload #31
    //   2559: dload #19
    //   2561: invokevirtual m_6021_ : (DDD)V
    //   2564: aload #41
    //   2566: instanceof net/minecraft/server/level/ServerPlayer
    //   2569: ifeq -> 2603
    //   2572: aload #41
    //   2574: checkcast net/minecraft/server/level/ServerPlayer
    //   2577: astore #42
    //   2579: aload #42
    //   2581: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2584: dload #17
    //   2586: dload #31
    //   2588: dload #19
    //   2590: aload #41
    //   2592: invokevirtual m_146908_ : ()F
    //   2595: aload #41
    //   2597: invokevirtual m_146909_ : ()F
    //   2600: invokevirtual m_9774_ : (DDDFF)V
    //   2603: dload #19
    //   2605: dload #13
    //   2607: dadd
    //   2608: dstore #19
    //   2610: aload_1
    //   2611: astore #41
    //   2613: aload #41
    //   2615: dload #17
    //   2617: dload #31
    //   2619: dload #19
    //   2621: invokevirtual m_6021_ : (DDD)V
    //   2624: aload #41
    //   2626: instanceof net/minecraft/server/level/ServerPlayer
    //   2629: ifeq -> 2663
    //   2632: aload #41
    //   2634: checkcast net/minecraft/server/level/ServerPlayer
    //   2637: astore #42
    //   2639: aload #42
    //   2641: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2644: dload #17
    //   2646: dload #31
    //   2648: dload #19
    //   2650: aload #41
    //   2652: invokevirtual m_146908_ : ()F
    //   2655: aload #41
    //   2657: invokevirtual m_146909_ : ()F
    //   2660: invokevirtual m_9774_ : (DDDFF)V
    //   2663: aload_0
    //   2664: aload_1
    //   2665: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   2668: ifeq -> 2731
    //   2671: dload #19
    //   2673: dload #13
    //   2675: dsub
    //   2676: dstore #19
    //   2678: aload_1
    //   2679: astore #41
    //   2681: aload #41
    //   2683: dload #17
    //   2685: dload #31
    //   2687: dload #19
    //   2689: invokevirtual m_6021_ : (DDD)V
    //   2692: aload #41
    //   2694: instanceof net/minecraft/server/level/ServerPlayer
    //   2697: ifeq -> 2731
    //   2700: aload #41
    //   2702: checkcast net/minecraft/server/level/ServerPlayer
    //   2705: astore #42
    //   2707: aload #42
    //   2709: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2712: dload #17
    //   2714: dload #31
    //   2716: dload #19
    //   2718: aload #41
    //   2720: invokevirtual m_146908_ : ()F
    //   2723: aload #41
    //   2725: invokevirtual m_146909_ : ()F
    //   2728: invokevirtual m_9774_ : (DDDFF)V
    //   2731: dload #17
    //   2733: dload #9
    //   2735: dadd
    //   2736: dstore #17
    //   2738: aload_1
    //   2739: astore #41
    //   2741: aload #41
    //   2743: dload #17
    //   2745: dload #31
    //   2747: dload #19
    //   2749: invokevirtual m_6021_ : (DDD)V
    //   2752: aload #41
    //   2754: instanceof net/minecraft/server/level/ServerPlayer
    //   2757: ifeq -> 2791
    //   2760: aload #41
    //   2762: checkcast net/minecraft/server/level/ServerPlayer
    //   2765: astore #42
    //   2767: aload #42
    //   2769: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2772: dload #17
    //   2774: dload #31
    //   2776: dload #19
    //   2778: aload #41
    //   2780: invokevirtual m_146908_ : ()F
    //   2783: aload #41
    //   2785: invokevirtual m_146909_ : ()F
    //   2788: invokevirtual m_9774_ : (DDDFF)V
    //   2791: aload_0
    //   2792: aload_1
    //   2793: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   2796: ifeq -> 2859
    //   2799: dload #17
    //   2801: dload #9
    //   2803: dsub
    //   2804: dstore #17
    //   2806: aload_1
    //   2807: astore #41
    //   2809: aload #41
    //   2811: dload #17
    //   2813: dload #31
    //   2815: dload #19
    //   2817: invokevirtual m_6021_ : (DDD)V
    //   2820: aload #41
    //   2822: instanceof net/minecraft/server/level/ServerPlayer
    //   2825: ifeq -> 2859
    //   2828: aload #41
    //   2830: checkcast net/minecraft/server/level/ServerPlayer
    //   2833: astore #42
    //   2835: aload #42
    //   2837: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2840: dload #17
    //   2842: dload #31
    //   2844: dload #19
    //   2846: aload #41
    //   2848: invokevirtual m_146908_ : ()F
    //   2851: aload #41
    //   2853: invokevirtual m_146909_ : ()F
    //   2856: invokevirtual m_9774_ : (DDDFF)V
    //   2859: aload_0
    //   2860: aload_1
    //   2861: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   2864: ldc2_w 3.0
    //   2867: dcmpg
    //   2868: ifge -> 2877
    //   2871: iconst_1
    //   2872: istore #5
    //   2874: goto -> 2883
    //   2877: iinc #40, 1
    //   2880: goto -> 2304
    //   2883: aload_1
    //   2884: invokevirtual m_20096_ : ()Z
    //   2887: ifeq -> 2918
    //   2890: aload_1
    //   2891: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2894: ldc_w 'y_power'
    //   2897: aload_1
    //   2898: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2901: ldc_w 'y_power'
    //   2904: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2907: dconst_0
    //   2908: invokestatic max : (DD)D
    //   2911: ldc2_w 0.05
    //   2914: dadd
    //   2915: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2918: aload_1
    //   2919: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2922: ldc_w 'x_power'
    //   2925: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2928: dstore #9
    //   2930: aload_1
    //   2931: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2934: ldc_w 'y_power'
    //   2937: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2940: dstore #11
    //   2942: aload_1
    //   2943: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2946: ldc_w 'z_power'
    //   2949: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2952: dstore #13
    //   2954: aload_0
    //   2955: aload_1
    //   2956: invokevirtual m_20185_ : ()D
    //   2959: aload_1
    //   2960: invokevirtual m_20186_ : ()D
    //   2963: aload_1
    //   2964: invokevirtual m_20189_ : ()D
    //   2967: aload_1
    //   2968: dload #9
    //   2970: dload #11
    //   2972: dload #13
    //   2974: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;DDD)V
    //   2977: aload_1
    //   2978: new net/minecraft/world/phys/Vec3
    //   2981: dup
    //   2982: dload #9
    //   2984: dload #11
    //   2986: ldc2_w 1.5
    //   2989: dload #15
    //   2991: dmul
    //   2992: invokestatic min : (DD)D
    //   2995: dload #13
    //   2997: invokespecial <init> : (DDD)V
    //   3000: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   3003: aload_1
    //   3004: fconst_0
    //   3005: putfield f_19789_ : F
    //   3008: iload #5
    //   3010: ifeq -> 3055
    //   3013: aload_1
    //   3014: instanceof net/minecraft/world/entity/LivingEntity
    //   3017: ifeq -> 3041
    //   3020: aload_1
    //   3021: checkcast net/minecraft/world/entity/LivingEntity
    //   3024: astore #40
    //   3026: aload #40
    //   3028: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.HIGH_SPEED : Lnet/minecraftforge/registries/RegistryObject;
    //   3031: invokevirtual get : ()Ljava/lang/Object;
    //   3034: checkcast net/minecraft/world/effect/MobEffect
    //   3037: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3040: pop
    //   3041: aload_1
    //   3042: new net/minecraft/world/phys/Vec3
    //   3045: dup
    //   3046: dconst_0
    //   3047: dconst_0
    //   3048: dconst_0
    //   3049: invokespecial <init> : (DDD)V
    //   3052: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   3055: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #21	-> 0
    //   #22	-> 4
    //   #23	-> 5
    //   #24	-> 8
    //   #25	-> 11
    //   #26	-> 14
    //   #27	-> 17
    //   #28	-> 20
    //   #29	-> 23
    //   #30	-> 26
    //   #31	-> 29
    //   #32	-> 32
    //   #33	-> 35
    //   #34	-> 38
    //   #35	-> 41
    //   #36	-> 44
    //   #37	-> 47
    //   #38	-> 50
    //   #39	-> 53
    //   #40	-> 56
    //   #41	-> 59
    //   #42	-> 62
    //   #43	-> 68
    //   #44	-> 92
    //   #45	-> 116
    //   #46	-> 146
    //   #47	-> 206
    //   #48	-> 219
    //   #49	-> 227
    //   #50	-> 234
    //   #51	-> 241
    //   #52	-> 247
    //   #54	-> 255
    //   #55	-> 262
    //   #56	-> 280
    //   #57	-> 287
    //   #58	-> 297
    //   #59	-> 304
    //   #60	-> 311
    //   #61	-> 317
    //   #62	-> 340
    //   #64	-> 346
    //   #65	-> 393
    //   #66	-> 413
    //   #67	-> 419
    //   #68	-> 451
    //   #69	-> 471
    //   #70	-> 477
    //   #72	-> 480
    //   #73	-> 489
    //   #75	-> 492
    //   #76	-> 536
    //   #77	-> 582
    //   #79	-> 585
    //   #80	-> 601
    //   #83	-> 604
    //   #84	-> 607
    //   #85	-> 612
    //   #87	-> 622
    //   #88	-> 625
    //   #89	-> 690
    //   #90	-> 698
    //   #91	-> 708
    //   #92	-> 718
    //   #93	-> 728
    //   #94	-> 738
    //   #95	-> 753
    //   #96	-> 763
    //   #99	-> 773
    //   #100	-> 782
    //   #101	-> 830
    //   #102	-> 839
    //   #103	-> 850
    //   #106	-> 853
    //   #107	-> 856
    //   #108	-> 865
    //   #109	-> 884
    //   #110	-> 894
    //   #111	-> 904
    //   #112	-> 914
    //   #113	-> 924
    //   #114	-> 939
    //   #115	-> 949
    //   #117	-> 959
    //   #119	-> 962
    //   #120	-> 965
    //   #99	-> 968
    //   #123	-> 974
    //   #124	-> 979
    //   #85	-> 982
    //   #128	-> 988
    //   #129	-> 998
    //   #130	-> 1008
    //   #132	-> 1017
    //   #133	-> 1020
    //   #134	-> 1044
    //   #135	-> 1050
    //   #136	-> 1060
    //   #137	-> 1070
    //   #138	-> 1080
    //   #139	-> 1090
    //   #140	-> 1105
    //   #141	-> 1115
    //   #143	-> 1125
    //   #146	-> 1128
    //   #147	-> 1131
    //   #148	-> 1180
    //   #149	-> 1186
    //   #150	-> 1196
    //   #151	-> 1206
    //   #152	-> 1216
    //   #153	-> 1226
    //   #154	-> 1241
    //   #155	-> 1251
    //   #159	-> 1261
    //   #160	-> 1270
    //   #161	-> 1318
    //   #162	-> 1327
    //   #163	-> 1338
    //   #166	-> 1341
    //   #167	-> 1344
    //   #168	-> 1353
    //   #169	-> 1372
    //   #170	-> 1382
    //   #171	-> 1392
    //   #172	-> 1402
    //   #173	-> 1412
    //   #174	-> 1427
    //   #175	-> 1437
    //   #177	-> 1447
    //   #179	-> 1450
    //   #180	-> 1453
    //   #159	-> 1456
    //   #183	-> 1462
    //   #184	-> 1467
    //   #129	-> 1470
    //   #190	-> 1476
    //   #191	-> 1500
    //   #192	-> 1524
    //   #193	-> 1548
    //   #194	-> 1552
    //   #195	-> 1596
    //   #194	-> 1617
    //   #196	-> 1622
    //   #197	-> 1630
    //   #198	-> 1637
    //   #199	-> 1642
    //   #200	-> 1659
    //   #201	-> 1676
    //   #202	-> 1693
    //   #203	-> 1699
    //   #204	-> 1705
    //   #205	-> 1711
    //   #206	-> 1714
    //   #207	-> 1732
    //   #208	-> 1738
    //   #209	-> 1741
    //   #210	-> 1767
    //   #211	-> 1774
    //   #212	-> 1781
    //   #214	-> 1791
    //   #215	-> 1794
    //   #216	-> 1797
    //   #217	-> 1813
    //   #218	-> 1819
    //   #219	-> 1865
    //   #220	-> 1871
    //   #221	-> 1874
    //   #222	-> 1881
    //   #223	-> 1891
    //   #224	-> 1898
    //   #216	-> 1901
    //   #227	-> 1907
    //   #228	-> 1912
    //   #206	-> 1915
    //   #232	-> 1921
    //   #233	-> 1938
    //   #234	-> 1941
    //   #236	-> 1954
    //   #238	-> 1957
    //   #240	-> 1962
    //   #241	-> 1965
    //   #242	-> 1993
    //   #243	-> 2014
    //   #244	-> 2024
    //   #245	-> 2034
    //   #246	-> 2044
    //   #247	-> 2054
    //   #248	-> 2069
    //   #249	-> 2079
    //   #256	-> 2089
    //   #257	-> 2113
    //   #258	-> 2137
    //   #259	-> 2161
    //   #260	-> 2165
    //   #261	-> 2209
    //   #260	-> 2230
    //   #262	-> 2235
    //   #263	-> 2243
    //   #264	-> 2250
    //   #265	-> 2267
    //   #266	-> 2284
    //   #267	-> 2301
    //   #268	-> 2321
    //   #269	-> 2327
    //   #270	-> 2333
    //   #271	-> 2339
    //   #272	-> 2342
    //   #273	-> 2345
    //   #274	-> 2371
    //   #275	-> 2374
    //   #276	-> 2394
    //   #277	-> 2400
    //   #278	-> 2446
    //   #279	-> 2452
    //   #280	-> 2455
    //   #275	-> 2458
    //   #284	-> 2464
    //   #285	-> 2469
    //   #287	-> 2479
    //   #288	-> 2482
    //   #289	-> 2493
    //   #290	-> 2508
    //   #292	-> 2532
    //   #293	-> 2540
    //   #295	-> 2550
    //   #296	-> 2553
    //   #297	-> 2564
    //   #298	-> 2579
    //   #301	-> 2603
    //   #303	-> 2610
    //   #304	-> 2613
    //   #305	-> 2624
    //   #306	-> 2639
    //   #308	-> 2663
    //   #309	-> 2671
    //   #311	-> 2678
    //   #312	-> 2681
    //   #313	-> 2692
    //   #314	-> 2707
    //   #317	-> 2731
    //   #319	-> 2738
    //   #320	-> 2741
    //   #321	-> 2752
    //   #322	-> 2767
    //   #324	-> 2791
    //   #325	-> 2799
    //   #327	-> 2806
    //   #328	-> 2809
    //   #329	-> 2820
    //   #330	-> 2835
    //   #333	-> 2859
    //   #334	-> 2871
    //   #335	-> 2874
    //   #267	-> 2877
    //   #344	-> 2883
    //   #345	-> 2890
    //   #347	-> 2918
    //   #348	-> 2930
    //   #349	-> 2942
    //   #350	-> 2954
    //   #351	-> 2977
    //   #352	-> 3003
    //   #354	-> 3008
    //   #355	-> 3013
    //   #356	-> 3026
    //   #357	-> 3041
    //   #363	-> 3055
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   81	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   129	17	37	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   159	17	38	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   189	17	39	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   219	8	40	_entity	Lnet/minecraft/world/entity/Mob;
    //   376	37	40	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   434	37	41	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   505	25	40	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   551	25	41	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   753	20	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   625	148	41	_ent	Lnet/minecraft/world/entity/Entity;
    //   939	20	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   856	103	42	_ent	Lnet/minecraft/world/entity/Entity;
    //   776	198	41	index1	I
    //   615	373	40	index0	I
    //   1105	20	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1020	105	41	_ent	Lnet/minecraft/world/entity/Entity;
    //   1241	20	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1131	130	41	_ent	Lnet/minecraft/world/entity/Entity;
    //   1427	20	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1344	103	42	_ent	Lnet/minecraft/world/entity/Entity;
    //   1264	198	41	index3	I
    //   1001	475	40	index2	I
    //   1800	107	41	index5	I
    //   1717	204	40	index4	I
    //   2069	20	41	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1965	124	40	_ent	Lnet/minecraft/world/entity/Entity;
    //   2377	87	41	index7	I
    //   2508	24	42	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2482	50	41	_ent	Lnet/minecraft/world/entity/Entity;
    //   2579	24	42	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2553	50	41	_ent	Lnet/minecraft/world/entity/Entity;
    //   2639	24	42	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2613	50	41	_ent	Lnet/minecraft/world/entity/Entity;
    //   2707	24	42	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2681	50	41	_ent	Lnet/minecraft/world/entity/Entity;
    //   2767	24	42	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2741	50	41	_ent	Lnet/minecraft/world/entity/Entity;
    //   2835	24	42	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2809	50	41	_ent	Lnet/minecraft/world/entity/Entity;
    //   2304	579	40	index6	I
    //   3026	15	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	3056	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3056	1	entity	Lnet/minecraft/world/entity/Entity;
    //   0	3056	2	amplifier	D
    //   8	3048	4	target_entity	Lnet/minecraft/world/entity/Entity;
    //   11	3045	5	stopHighSpeed	Z
    //   14	3042	6	logic_a	Z
    //   17	3039	7	move_avoid	Z
    //   20	3036	8	move_attack	Z
    //   23	3033	9	vx	D
    //   26	3030	11	vy	D
    //   29	3027	13	vz	D
    //   32	3024	15	range	D
    //   35	3021	17	x_pos	D
    //   38	3018	19	z_pos	D
    //   41	3015	21	yaw	D
    //   44	3012	23	speed	D
    //   47	3009	25	bbHeight	D
    //   50	3006	27	num1	D
    //   53	3003	29	y_fix	D
    //   56	3000	31	y_pos	D
    //   59	2997	33	pitch	D
    //   62	2994	35	bbWidth	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\HighSpeedOnEffectActiveTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */