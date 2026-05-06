package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIActiveFlyingProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_2
    //   7: dconst_0
    //   8: dstore #4
    //   10: dconst_0
    //   11: dstore #6
    //   13: dconst_0
    //   14: dstore #8
    //   16: dconst_0
    //   17: dstore #10
    //   19: dconst_0
    //   20: dstore #12
    //   22: dconst_0
    //   23: dstore #14
    //   25: dconst_0
    //   26: dstore #16
    //   28: dconst_0
    //   29: dstore #18
    //   31: dconst_0
    //   32: dstore #20
    //   34: dconst_0
    //   35: dstore #22
    //   37: dconst_0
    //   38: dstore #24
    //   40: iconst_0
    //   41: istore #26
    //   43: iconst_0
    //   44: istore #27
    //   46: iconst_0
    //   47: istore #28
    //   49: aconst_null
    //   50: astore #29
    //   52: aload_1
    //   53: instanceof net/minecraft/world/entity/Mob
    //   56: ifeq -> 73
    //   59: aload_1
    //   60: checkcast net/minecraft/world/entity/Mob
    //   63: astore #30
    //   65: aload #30
    //   67: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   70: goto -> 74
    //   73: aconst_null
    //   74: instanceof net/minecraft/world/entity/LivingEntity
    //   77: ifeq -> 100
    //   80: aload_1
    //   81: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   84: ldc 'cnt_target'
    //   86: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   89: ldc2_w 6.0
    //   92: dcmpl
    //   93: ifle -> 100
    //   96: iconst_1
    //   97: goto -> 101
    //   100: iconst_0
    //   101: istore #26
    //   103: aload_1
    //   104: fconst_0
    //   105: putfield f_19789_ : F
    //   108: aload_1
    //   109: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   112: astore #29
    //   114: aload #29
    //   116: instanceof net/minecraft/world/entity/LivingEntity
    //   119: ifne -> 125
    //   122: aload_1
    //   123: astore #29
    //   125: aload_1
    //   126: instanceof net/minecraft/world/entity/LivingEntity
    //   129: ifeq -> 155
    //   132: aload_1
    //   133: checkcast net/minecraft/world/entity/LivingEntity
    //   136: astore #30
    //   138: aload #30
    //   140: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   143: invokevirtual get : ()Ljava/lang/Object;
    //   146: checkcast net/minecraft/world/effect/MobEffect
    //   149: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   152: ifne -> 298
    //   155: aload_1
    //   156: invokevirtual m_20096_ : ()Z
    //   159: ifne -> 169
    //   162: aload_1
    //   163: invokevirtual m_20069_ : ()Z
    //   166: ifeq -> 223
    //   169: aload_1
    //   170: instanceof net/minecraft/world/entity/LivingEntity
    //   173: ifeq -> 220
    //   176: aload_1
    //   177: checkcast net/minecraft/world/entity/LivingEntity
    //   180: astore #31
    //   182: aload #31
    //   184: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   187: invokevirtual m_5776_ : ()Z
    //   190: ifne -> 220
    //   193: aload #31
    //   195: new net/minecraft/world/effect/MobEffectInstance
    //   198: dup
    //   199: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FLY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   202: invokevirtual get : ()Ljava/lang/Object;
    //   205: checkcast net/minecraft/world/effect/MobEffect
    //   208: bipush #60
    //   210: iconst_0
    //   211: iconst_0
    //   212: iconst_0
    //   213: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   216: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   219: pop
    //   220: goto -> 298
    //   223: aload_1
    //   224: invokevirtual m_20159_ : ()Z
    //   227: ifeq -> 298
    //   230: aload #29
    //   232: invokevirtual m_20096_ : ()Z
    //   235: ifne -> 246
    //   238: aload #29
    //   240: invokevirtual m_20069_ : ()Z
    //   243: ifeq -> 298
    //   246: aload_1
    //   247: instanceof net/minecraft/world/entity/LivingEntity
    //   250: ifeq -> 298
    //   253: aload_1
    //   254: checkcast net/minecraft/world/entity/LivingEntity
    //   257: astore #31
    //   259: aload #31
    //   261: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   264: invokevirtual m_5776_ : ()Z
    //   267: ifne -> 298
    //   270: aload #31
    //   272: new net/minecraft/world/effect/MobEffectInstance
    //   275: dup
    //   276: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FLY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   279: invokevirtual get : ()Ljava/lang/Object;
    //   282: checkcast net/minecraft/world/effect/MobEffect
    //   285: sipush #200
    //   288: iconst_0
    //   289: iconst_0
    //   290: iconst_0
    //   291: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   294: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   297: pop
    //   298: iload #26
    //   300: ifeq -> 2270
    //   303: aload_1
    //   304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   307: ldc 'skill'
    //   309: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   312: dconst_0
    //   313: dcmpl
    //   314: ifne -> 2270
    //   317: aload_1
    //   318: instanceof net/minecraft/world/entity/LivingEntity
    //   321: ifeq -> 2257
    //   324: aload_1
    //   325: checkcast net/minecraft/world/entity/LivingEntity
    //   328: astore #30
    //   330: aload #30
    //   332: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FLY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   335: invokevirtual get : ()Ljava/lang/Object;
    //   338: checkcast net/minecraft/world/effect/MobEffect
    //   341: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   344: ifeq -> 2257
    //   347: aload_1
    //   348: instanceof net/minecraft/world/entity/LivingEntity
    //   351: ifeq -> 393
    //   354: aload_1
    //   355: checkcast net/minecraft/world/entity/LivingEntity
    //   358: astore #31
    //   360: aload #31
    //   362: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   365: invokevirtual m_5776_ : ()Z
    //   368: ifne -> 393
    //   371: aload #31
    //   373: new net/minecraft/world/effect/MobEffectInstance
    //   376: dup
    //   377: getstatic net/minecraft/world/effect/MobEffects.f_19591_ : Lnet/minecraft/world/effect/MobEffect;
    //   380: bipush #20
    //   382: bipush #9
    //   384: iconst_0
    //   385: iconst_0
    //   386: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   389: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   392: pop
    //   393: aload #29
    //   395: instanceof net/minecraft/world/entity/LivingEntity
    //   398: ifeq -> 441
    //   401: aload #29
    //   403: checkcast net/minecraft/world/entity/LivingEntity
    //   406: astore #31
    //   408: aload #31
    //   410: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   413: invokevirtual m_5776_ : ()Z
    //   416: ifne -> 441
    //   419: aload #31
    //   421: new net/minecraft/world/effect/MobEffectInstance
    //   424: dup
    //   425: getstatic net/minecraft/world/effect/MobEffects.f_19591_ : Lnet/minecraft/world/effect/MobEffect;
    //   428: bipush #20
    //   430: bipush #9
    //   432: iconst_0
    //   433: iconst_0
    //   434: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   437: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   440: pop
    //   441: aload_1
    //   442: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   445: dstore_2
    //   446: aload_0
    //   447: aload_1
    //   448: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   451: dstore #4
    //   453: invokestatic random : ()D
    //   456: ldc2_w 0.05
    //   459: dcmpg
    //   460: ifge -> 966
    //   463: aload_1
    //   464: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   467: ldc 'mode_fly'
    //   469: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   472: dstore #22
    //   474: iconst_0
    //   475: istore #28
    //   477: dload_2
    //   478: ldc2_w 24.0
    //   481: dcmpl
    //   482: ifgt -> 642
    //   485: dload_2
    //   486: ldc2_w 6.0
    //   489: dcmpl
    //   490: ifle -> 561
    //   493: aload_1
    //   494: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   497: ifne -> 561
    //   500: aload_1
    //   501: instanceof net/minecraft/world/entity/LivingEntity
    //   504: ifeq -> 550
    //   507: aload_1
    //   508: checkcast net/minecraft/world/entity/LivingEntity
    //   511: astore #31
    //   513: aload #31
    //   515: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   518: invokevirtual get : ()Ljava/lang/Object;
    //   521: checkcast net/minecraft/world/effect/MobEffect
    //   524: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   527: ifeq -> 550
    //   530: aload #31
    //   532: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   535: invokevirtual get : ()Ljava/lang/Object;
    //   538: checkcast net/minecraft/world/effect/MobEffect
    //   541: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   544: invokevirtual m_19557_ : ()I
    //   547: goto -> 551
    //   550: iconst_0
    //   551: bipush #20
    //   553: if_icmple -> 561
    //   556: iload #28
    //   558: ifeq -> 586
    //   561: aload_1
    //   562: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   565: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   568: new net/minecraft/resources/ResourceLocation
    //   571: dup
    //   572: ldc 'jujutsucraft:combat_type'
    //   574: invokespecial <init> : (Ljava/lang/String;)V
    //   577: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   580: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   583: ifeq -> 655
    //   586: aload_1
    //   587: instanceof net/minecraft/world/entity/LivingEntity
    //   590: ifeq -> 636
    //   593: aload_1
    //   594: checkcast net/minecraft/world/entity/LivingEntity
    //   597: astore #32
    //   599: aload #32
    //   601: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   604: invokevirtual get : ()Ljava/lang/Object;
    //   607: checkcast net/minecraft/world/effect/MobEffect
    //   610: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   613: ifeq -> 636
    //   616: aload #32
    //   618: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   621: invokevirtual get : ()Ljava/lang/Object;
    //   624: checkcast net/minecraft/world/effect/MobEffect
    //   627: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   630: invokevirtual m_19557_ : ()I
    //   633: goto -> 637
    //   636: iconst_0
    //   637: bipush #10
    //   639: if_icmpge -> 655
    //   642: aload_1
    //   643: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   646: ldc 'mode_fly'
    //   648: dconst_1
    //   649: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   652: goto -> 881
    //   655: aload_1
    //   656: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   659: ifne -> 687
    //   662: aload_1
    //   663: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   666: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   669: new net/minecraft/resources/ResourceLocation
    //   672: dup
    //   673: ldc 'jujutsucraft:combat_type'
    //   675: invokespecial <init> : (Ljava/lang/String;)V
    //   678: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   681: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   684: ifeq -> 732
    //   687: aload_1
    //   688: instanceof net/minecraft/world/entity/LivingEntity
    //   691: ifeq -> 717
    //   694: aload_1
    //   695: checkcast net/minecraft/world/entity/LivingEntity
    //   698: astore #33
    //   700: aload #33
    //   702: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   705: invokevirtual get : ()Ljava/lang/Object;
    //   708: checkcast net/minecraft/world/effect/MobEffect
    //   711: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   714: ifne -> 732
    //   717: iload #28
    //   719: ifne -> 732
    //   722: invokestatic random : ()D
    //   725: ldc2_w 0.25
    //   728: dcmpg
    //   729: ifge -> 870
    //   732: dload_2
    //   733: ldc2_w 4.0
    //   736: dcmpl
    //   737: ifle -> 855
    //   740: dload_2
    //   741: ldc2_w 16.0
    //   744: dcmpl
    //   745: ifgt -> 793
    //   748: aload_1
    //   749: instanceof net/minecraft/world/entity/Mob
    //   752: ifeq -> 769
    //   755: aload_1
    //   756: checkcast net/minecraft/world/entity/Mob
    //   759: astore #34
    //   761: aload #34
    //   763: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   766: goto -> 770
    //   769: aconst_null
    //   770: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   773: ldc 'skill'
    //   775: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   778: dconst_0
    //   779: dcmpl
    //   780: ifne -> 793
    //   783: invokestatic random : ()D
    //   786: ldc2_w 0.5
    //   789: dcmpg
    //   790: ifge -> 855
    //   793: dload #22
    //   795: ldc2_w -2.0
    //   798: dcmpl
    //   799: ifeq -> 811
    //   802: dload #22
    //   804: ldc2_w -3.0
    //   807: dcmpl
    //   808: ifne -> 825
    //   811: aload_1
    //   812: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   815: ldc 'mode_fly'
    //   817: dload #22
    //   819: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   822: goto -> 881
    //   825: aload_1
    //   826: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   829: ldc 'mode_fly'
    //   831: invokestatic random : ()D
    //   834: ldc2_w 0.5
    //   837: dcmpg
    //   838: ifge -> 846
    //   841: bipush #-2
    //   843: goto -> 848
    //   846: bipush #-3
    //   848: i2d
    //   849: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   852: goto -> 881
    //   855: aload_1
    //   856: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   859: ldc 'mode_fly'
    //   861: ldc2_w -1.0
    //   864: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   867: goto -> 881
    //   870: aload_1
    //   871: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   874: ldc 'mode_fly'
    //   876: dload #22
    //   878: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   881: aload_1
    //   882: instanceof net/minecraft/world/entity/LivingEntity
    //   885: ifeq -> 905
    //   888: aload_1
    //   889: checkcast net/minecraft/world/entity/LivingEntity
    //   892: astore #31
    //   894: aload #31
    //   896: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   899: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   902: ifne -> 930
    //   905: aload_1
    //   906: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   909: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   912: new net/minecraft/resources/ResourceLocation
    //   915: dup
    //   916: ldc 'jujutsucraft:combat_type'
    //   918: invokespecial <init> : (Ljava/lang/String;)V
    //   921: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   924: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   927: ifeq -> 966
    //   930: aload_1
    //   931: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   934: ldc 'mode_fly'
    //   936: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   939: dconst_0
    //   940: dcmpg
    //   941: ifge -> 966
    //   944: aload_1
    //   945: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   948: ldc 'mode_fly'
    //   950: dload #22
    //   952: dconst_0
    //   953: dcmpg
    //   954: ifge -> 961
    //   957: dconst_0
    //   958: goto -> 963
    //   961: dload #22
    //   963: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   966: aload_1
    //   967: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   970: ldc 'mode_fly'
    //   972: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   975: dconst_0
    //   976: dcmpl
    //   977: ifeq -> 2280
    //   980: aload_1
    //   981: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   984: instanceof net/minecraft/world/entity/LivingEntity
    //   987: ifeq -> 998
    //   990: ldc2_w 4.0
    //   993: dstore #24
    //   995: goto -> 1001
    //   998: dconst_1
    //   999: dstore #24
    //   1001: aload_1
    //   1002: instanceof net/minecraft/world/entity/Mob
    //   1005: ifeq -> 1022
    //   1008: aload_1
    //   1009: checkcast net/minecraft/world/entity/Mob
    //   1012: astore #31
    //   1014: aload #31
    //   1016: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1019: goto -> 1023
    //   1022: aconst_null
    //   1023: invokevirtual m_20185_ : ()D
    //   1026: dstore #6
    //   1028: aload_1
    //   1029: instanceof net/minecraft/world/entity/Mob
    //   1032: ifeq -> 1049
    //   1035: aload_1
    //   1036: checkcast net/minecraft/world/entity/Mob
    //   1039: astore #32
    //   1041: aload #32
    //   1043: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1046: goto -> 1050
    //   1049: aconst_null
    //   1050: invokevirtual m_20186_ : ()D
    //   1053: aload_1
    //   1054: instanceof net/minecraft/world/entity/Mob
    //   1057: ifeq -> 1074
    //   1060: aload_1
    //   1061: checkcast net/minecraft/world/entity/Mob
    //   1064: astore #31
    //   1066: aload #31
    //   1068: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1071: goto -> 1075
    //   1074: aconst_null
    //   1075: invokevirtual m_20206_ : ()F
    //   1078: f2d
    //   1079: ldc2_w 0.5
    //   1082: dmul
    //   1083: dadd
    //   1084: dstore #8
    //   1086: aload_1
    //   1087: instanceof net/minecraft/world/entity/Mob
    //   1090: ifeq -> 1107
    //   1093: aload_1
    //   1094: checkcast net/minecraft/world/entity/Mob
    //   1097: astore #31
    //   1099: aload #31
    //   1101: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1104: goto -> 1108
    //   1107: aconst_null
    //   1108: invokevirtual m_20189_ : ()D
    //   1111: dstore #10
    //   1113: dload #6
    //   1115: dload #8
    //   1117: dload #10
    //   1119: aload_1
    //   1120: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1123: aload_1
    //   1124: invokevirtual m_146908_ : ()F
    //   1127: f2d
    //   1128: dstore #18
    //   1130: aload_1
    //   1131: invokevirtual m_146909_ : ()F
    //   1134: f2d
    //   1135: dstore #20
    //   1137: aload_1
    //   1138: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1141: ldc 'mode_fly'
    //   1143: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1146: dconst_0
    //   1147: dcmpl
    //   1148: ifle -> 1412
    //   1151: aload_1
    //   1152: invokevirtual m_20186_ : ()D
    //   1155: aload_1
    //   1156: instanceof net/minecraft/world/entity/Mob
    //   1159: ifeq -> 1176
    //   1162: aload_1
    //   1163: checkcast net/minecraft/world/entity/Mob
    //   1166: astore #33
    //   1168: aload #33
    //   1170: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1173: goto -> 1177
    //   1176: aconst_null
    //   1177: invokevirtual m_20186_ : ()D
    //   1180: dadd
    //   1181: ldc2_w 0.5
    //   1184: dmul
    //   1185: aload_1
    //   1186: invokevirtual m_20185_ : ()D
    //   1189: aload_1
    //   1190: instanceof net/minecraft/world/entity/Mob
    //   1193: ifeq -> 1210
    //   1196: aload_1
    //   1197: checkcast net/minecraft/world/entity/Mob
    //   1200: astore #32
    //   1202: aload #32
    //   1204: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1207: goto -> 1211
    //   1210: aconst_null
    //   1211: invokevirtual m_20185_ : ()D
    //   1214: dsub
    //   1215: ldc2_w 2.0
    //   1218: invokestatic pow : (DD)D
    //   1221: aload_1
    //   1222: invokevirtual m_20189_ : ()D
    //   1225: aload_1
    //   1226: instanceof net/minecraft/world/entity/Mob
    //   1229: ifeq -> 1246
    //   1232: aload_1
    //   1233: checkcast net/minecraft/world/entity/Mob
    //   1236: astore #31
    //   1238: aload #31
    //   1240: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1243: goto -> 1247
    //   1246: aconst_null
    //   1247: invokevirtual m_20189_ : ()D
    //   1250: dsub
    //   1251: ldc2_w 2.0
    //   1254: invokestatic pow : (DD)D
    //   1257: dadd
    //   1258: invokestatic sqrt : (D)D
    //   1261: invokestatic sqrt : (D)D
    //   1264: dadd
    //   1265: dstore #8
    //   1267: dload #6
    //   1269: dload #8
    //   1271: dload #10
    //   1273: aload_1
    //   1274: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1277: aload_1
    //   1278: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1281: getfield f_82479_ : D
    //   1284: ldc2_w 1.25
    //   1287: dload_2
    //   1288: ldc2_w 0.25
    //   1291: dmul
    //   1292: invokestatic min : (DD)D
    //   1295: ldc2_w 0.25
    //   1298: invokestatic max : (DD)D
    //   1301: dmul
    //   1302: dstore #12
    //   1304: aload_1
    //   1305: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1308: getfield f_82480_ : D
    //   1311: ldc2_w 1.25
    //   1314: dload_2
    //   1315: ldc2_w 0.25
    //   1318: dmul
    //   1319: invokestatic min : (DD)D
    //   1322: ldc2_w 0.25
    //   1325: invokestatic max : (DD)D
    //   1328: dmul
    //   1329: dstore #14
    //   1331: aload_1
    //   1332: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1335: getfield f_82481_ : D
    //   1338: ldc2_w 1.25
    //   1341: dload_2
    //   1342: ldc2_w 0.25
    //   1345: dmul
    //   1346: invokestatic min : (DD)D
    //   1349: ldc2_w 0.25
    //   1352: invokestatic max : (DD)D
    //   1355: dmul
    //   1356: dstore #16
    //   1358: dload_2
    //   1359: ldc2_w 4.0
    //   1362: dcmpg
    //   1363: ifge -> 1899
    //   1366: aload_1
    //   1367: invokevirtual m_20186_ : ()D
    //   1370: aload_1
    //   1371: instanceof net/minecraft/world/entity/Mob
    //   1374: ifeq -> 1391
    //   1377: aload_1
    //   1378: checkcast net/minecraft/world/entity/Mob
    //   1381: astore #31
    //   1383: aload #31
    //   1385: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1388: goto -> 1392
    //   1391: aconst_null
    //   1392: invokevirtual m_20186_ : ()D
    //   1395: dcmpl
    //   1396: ifle -> 1899
    //   1399: aload_1
    //   1400: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1403: ldc 'mode_fly'
    //   1405: dconst_0
    //   1406: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1409: goto -> 1899
    //   1412: aload_1
    //   1413: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1416: ldc 'mode_fly'
    //   1418: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1421: dconst_0
    //   1422: dcmpg
    //   1423: ifge -> 1899
    //   1426: aload_1
    //   1427: instanceof net/minecraft/world/entity/LivingEntity
    //   1430: ifeq -> 1471
    //   1433: aload_1
    //   1434: checkcast net/minecraft/world/entity/LivingEntity
    //   1437: astore #31
    //   1439: aload #31
    //   1441: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1444: invokevirtual m_5776_ : ()Z
    //   1447: ifne -> 1471
    //   1450: aload #31
    //   1452: new net/minecraft/world/effect/MobEffectInstance
    //   1455: dup
    //   1456: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1459: bipush #40
    //   1461: iconst_0
    //   1462: iconst_0
    //   1463: iconst_0
    //   1464: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1467: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1470: pop
    //   1471: aload_1
    //   1472: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1475: ldc 'mode_fly'
    //   1477: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1480: ldc2_w -1.0
    //   1483: dcmpl
    //   1484: ifne -> 1615
    //   1487: aload_1
    //   1488: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1491: getfield f_82479_ : D
    //   1494: ldc2_w -1.0
    //   1497: dmul
    //   1498: dstore #12
    //   1500: dload #4
    //   1502: dload_2
    //   1503: ldc2_w 0.75
    //   1506: dmul
    //   1507: ldc2_w 15.0
    //   1510: invokestatic min : (DD)D
    //   1513: ldc2_w 4.0
    //   1516: invokestatic max : (DD)D
    //   1519: dcmpg
    //   1520: ifle -> 1556
    //   1523: aload_1
    //   1524: invokevirtual m_20186_ : ()D
    //   1527: aload_1
    //   1528: instanceof net/minecraft/world/entity/Mob
    //   1531: ifeq -> 1548
    //   1534: aload_1
    //   1535: checkcast net/minecraft/world/entity/Mob
    //   1538: astore #31
    //   1540: aload #31
    //   1542: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1545: goto -> 1549
    //   1548: aconst_null
    //   1549: invokevirtual m_20186_ : ()D
    //   1552: dcmpg
    //   1553: ifgt -> 1560
    //   1556: iconst_1
    //   1557: goto -> 1561
    //   1560: iconst_m1
    //   1561: i2d
    //   1562: dstore #14
    //   1564: aload_1
    //   1565: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1568: getfield f_82481_ : D
    //   1571: ldc2_w -1.0
    //   1574: dmul
    //   1575: dstore #16
    //   1577: dload_2
    //   1578: ldc2_w 16.0
    //   1581: dcmpl
    //   1582: ifle -> 1899
    //   1585: aload_1
    //   1586: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1589: ldc 'mode_fly'
    //   1591: invokestatic random : ()D
    //   1594: ldc2_w 0.5
    //   1597: dcmpg
    //   1598: ifge -> 1606
    //   1601: bipush #-2
    //   1603: goto -> 1608
    //   1606: bipush #-3
    //   1608: i2d
    //   1609: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1612: goto -> 1899
    //   1615: aload_1
    //   1616: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1619: ldc 'mode_fly'
    //   1621: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1624: ldc2_w -2.0
    //   1627: dcmpl
    //   1628: ifeq -> 1647
    //   1631: aload_1
    //   1632: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1635: ldc 'mode_fly'
    //   1637: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1640: ldc2_w -3.0
    //   1643: dcmpl
    //   1644: ifne -> 1899
    //   1647: aload_1
    //   1648: astore #31
    //   1650: aload #31
    //   1652: aload_1
    //   1653: invokevirtual m_146908_ : ()F
    //   1656: f2d
    //   1657: ldc2_w 90.0
    //   1660: invokestatic random : ()D
    //   1663: dload_2
    //   1664: ldc2_w 16.0
    //   1667: dcmpl
    //   1668: ifle -> 1676
    //   1671: bipush #-45
    //   1673: goto -> 1678
    //   1676: bipush #45
    //   1678: i2d
    //   1679: dmul
    //   1680: dadd
    //   1681: aload_1
    //   1682: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1685: ldc 'mode_fly'
    //   1687: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1690: ldc2_w -2.0
    //   1693: dcmpl
    //   1694: ifne -> 1701
    //   1697: iconst_1
    //   1698: goto -> 1702
    //   1701: iconst_m1
    //   1702: i2d
    //   1703: dmul
    //   1704: dadd
    //   1705: d2f
    //   1706: invokevirtual m_146922_ : (F)V
    //   1709: aload #31
    //   1711: aload_1
    //   1712: invokevirtual m_146909_ : ()F
    //   1715: invokevirtual m_146926_ : (F)V
    //   1718: aload #31
    //   1720: aload #31
    //   1722: invokevirtual m_146908_ : ()F
    //   1725: invokevirtual m_5618_ : (F)V
    //   1728: aload #31
    //   1730: aload #31
    //   1732: invokevirtual m_146908_ : ()F
    //   1735: invokevirtual m_5616_ : (F)V
    //   1738: aload #31
    //   1740: aload #31
    //   1742: invokevirtual m_146908_ : ()F
    //   1745: putfield f_19859_ : F
    //   1748: aload #31
    //   1750: aload #31
    //   1752: invokevirtual m_146909_ : ()F
    //   1755: putfield f_19860_ : F
    //   1758: aload #31
    //   1760: instanceof net/minecraft/world/entity/LivingEntity
    //   1763: ifeq -> 1793
    //   1766: aload #31
    //   1768: checkcast net/minecraft/world/entity/LivingEntity
    //   1771: astore #32
    //   1773: aload #32
    //   1775: aload #32
    //   1777: invokevirtual m_146908_ : ()F
    //   1780: putfield f_20884_ : F
    //   1783: aload #32
    //   1785: aload #32
    //   1787: invokevirtual m_146908_ : ()F
    //   1790: putfield f_20886_ : F
    //   1793: aload_1
    //   1794: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1797: getfield f_82479_ : D
    //   1800: dconst_1
    //   1801: dmul
    //   1802: dstore #12
    //   1804: dload #4
    //   1806: dload_2
    //   1807: ldc2_w 0.75
    //   1810: dmul
    //   1811: ldc2_w 15.0
    //   1814: invokestatic min : (DD)D
    //   1817: ldc2_w 4.0
    //   1820: invokestatic max : (DD)D
    //   1823: dcmpg
    //   1824: ifle -> 1860
    //   1827: aload_1
    //   1828: invokevirtual m_20186_ : ()D
    //   1831: aload_1
    //   1832: instanceof net/minecraft/world/entity/Mob
    //   1835: ifeq -> 1852
    //   1838: aload_1
    //   1839: checkcast net/minecraft/world/entity/Mob
    //   1842: astore #31
    //   1844: aload #31
    //   1846: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1849: goto -> 1853
    //   1852: aconst_null
    //   1853: invokevirtual m_20186_ : ()D
    //   1856: dcmpg
    //   1857: ifgt -> 1864
    //   1860: iconst_1
    //   1861: goto -> 1865
    //   1864: iconst_m1
    //   1865: i2d
    //   1866: dstore #14
    //   1868: aload_1
    //   1869: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1872: getfield f_82481_ : D
    //   1875: dconst_1
    //   1876: dmul
    //   1877: dstore #16
    //   1879: dload_2
    //   1880: ldc2_w 4.0
    //   1883: dcmpg
    //   1884: ifge -> 1899
    //   1887: aload_1
    //   1888: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1891: ldc 'mode_fly'
    //   1893: ldc2_w -1.0
    //   1896: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1899: aload_1
    //   1900: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1903: invokevirtual m_7096_ : ()D
    //   1906: ldc2_w 0.1
    //   1909: aload_1
    //   1910: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1913: invokevirtual m_7096_ : ()D
    //   1916: dload #12
    //   1918: dload #24
    //   1920: dmul
    //   1921: dcmpl
    //   1922: ifle -> 1929
    //   1925: iconst_m1
    //   1926: goto -> 1930
    //   1929: iconst_1
    //   1930: i2d
    //   1931: dmul
    //   1932: dload #24
    //   1934: dmul
    //   1935: dadd
    //   1936: dstore #12
    //   1938: aload_1
    //   1939: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1942: invokevirtual m_7098_ : ()D
    //   1945: ldc2_w 0.1
    //   1948: aload_1
    //   1949: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1952: invokevirtual m_7098_ : ()D
    //   1955: dload #14
    //   1957: dload #24
    //   1959: dmul
    //   1960: dcmpl
    //   1961: ifle -> 1968
    //   1964: iconst_m1
    //   1965: goto -> 1969
    //   1968: iconst_1
    //   1969: i2d
    //   1970: dmul
    //   1971: dload #24
    //   1973: dmul
    //   1974: dadd
    //   1975: dstore #14
    //   1977: aload_1
    //   1978: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1981: invokevirtual m_7094_ : ()D
    //   1984: ldc2_w 0.1
    //   1987: aload_1
    //   1988: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1991: invokevirtual m_7094_ : ()D
    //   1994: dload #16
    //   1996: dload #24
    //   1998: dmul
    //   1999: dcmpl
    //   2000: ifle -> 2007
    //   2003: iconst_m1
    //   2004: goto -> 2008
    //   2007: iconst_1
    //   2008: i2d
    //   2009: dmul
    //   2010: dload #24
    //   2012: dmul
    //   2013: dadd
    //   2014: dstore #16
    //   2016: aload_1
    //   2017: new net/minecraft/world/phys/Vec3
    //   2020: dup
    //   2021: dload #12
    //   2023: dload #14
    //   2025: dload #16
    //   2027: invokespecial <init> : (DDD)V
    //   2030: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2033: aload_1
    //   2034: astore #31
    //   2036: aload #31
    //   2038: dload #18
    //   2040: d2f
    //   2041: invokevirtual m_146922_ : (F)V
    //   2044: aload #31
    //   2046: dload #20
    //   2048: d2f
    //   2049: invokevirtual m_146926_ : (F)V
    //   2052: aload #31
    //   2054: aload #31
    //   2056: invokevirtual m_146908_ : ()F
    //   2059: invokevirtual m_5618_ : (F)V
    //   2062: aload #31
    //   2064: aload #31
    //   2066: invokevirtual m_146908_ : ()F
    //   2069: invokevirtual m_5616_ : (F)V
    //   2072: aload #31
    //   2074: aload #31
    //   2076: invokevirtual m_146908_ : ()F
    //   2079: putfield f_19859_ : F
    //   2082: aload #31
    //   2084: aload #31
    //   2086: invokevirtual m_146909_ : ()F
    //   2089: putfield f_19860_ : F
    //   2092: aload #31
    //   2094: instanceof net/minecraft/world/entity/LivingEntity
    //   2097: ifeq -> 2127
    //   2100: aload #31
    //   2102: checkcast net/minecraft/world/entity/LivingEntity
    //   2105: astore #32
    //   2107: aload #32
    //   2109: aload #32
    //   2111: invokevirtual m_146908_ : ()F
    //   2114: putfield f_20884_ : F
    //   2117: aload #32
    //   2119: aload #32
    //   2121: invokevirtual m_146908_ : ()F
    //   2124: putfield f_20886_ : F
    //   2127: aload_1
    //   2128: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   2131: instanceof net/mcreator/jujutsucraft/entity/EntityBroomEntity
    //   2134: ifeq -> 2280
    //   2137: aload_1
    //   2138: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   2141: new net/minecraft/world/phys/Vec3
    //   2144: dup
    //   2145: dload #12
    //   2147: dload #14
    //   2149: dload #16
    //   2151: invokespecial <init> : (DDD)V
    //   2154: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2157: aload_1
    //   2158: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   2161: astore #31
    //   2163: aload #31
    //   2165: dload #18
    //   2167: d2f
    //   2168: invokevirtual m_146922_ : (F)V
    //   2171: aload #31
    //   2173: dload #20
    //   2175: d2f
    //   2176: invokevirtual m_146926_ : (F)V
    //   2179: aload #31
    //   2181: aload #31
    //   2183: invokevirtual m_146908_ : ()F
    //   2186: invokevirtual m_5618_ : (F)V
    //   2189: aload #31
    //   2191: aload #31
    //   2193: invokevirtual m_146908_ : ()F
    //   2196: invokevirtual m_5616_ : (F)V
    //   2199: aload #31
    //   2201: aload #31
    //   2203: invokevirtual m_146908_ : ()F
    //   2206: putfield f_19859_ : F
    //   2209: aload #31
    //   2211: aload #31
    //   2213: invokevirtual m_146909_ : ()F
    //   2216: putfield f_19860_ : F
    //   2219: aload #31
    //   2221: instanceof net/minecraft/world/entity/LivingEntity
    //   2224: ifeq -> 2254
    //   2227: aload #31
    //   2229: checkcast net/minecraft/world/entity/LivingEntity
    //   2232: astore #32
    //   2234: aload #32
    //   2236: aload #32
    //   2238: invokevirtual m_146908_ : ()F
    //   2241: putfield f_20884_ : F
    //   2244: aload #32
    //   2246: aload #32
    //   2248: invokevirtual m_146908_ : ()F
    //   2251: putfield f_20886_ : F
    //   2254: goto -> 2280
    //   2257: aload_1
    //   2258: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2261: ldc 'mode_fly'
    //   2263: dconst_0
    //   2264: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2267: goto -> 2280
    //   2270: aload_1
    //   2271: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2274: ldc 'mode_fly'
    //   2276: dconst_0
    //   2277: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2280: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #19	-> 0
    //   #20	-> 4
    //   #21	-> 5
    //   #22	-> 7
    //   #23	-> 10
    //   #24	-> 13
    //   #25	-> 16
    //   #26	-> 19
    //   #27	-> 22
    //   #28	-> 25
    //   #29	-> 28
    //   #30	-> 31
    //   #31	-> 34
    //   #32	-> 37
    //   #33	-> 40
    //   #34	-> 43
    //   #35	-> 46
    //   #36	-> 49
    //   #37	-> 52
    //   #38	-> 103
    //   #39	-> 108
    //   #40	-> 114
    //   #41	-> 122
    //   #43	-> 125
    //   #44	-> 155
    //   #45	-> 169
    //   #46	-> 193
    //   #47	-> 223
    //   #48	-> 230
    //   #49	-> 246
    //   #50	-> 270
    //   #54	-> 298
    //   #55	-> 317
    //   #56	-> 347
    //   #57	-> 371
    //   #58	-> 393
    //   #59	-> 419
    //   #60	-> 441
    //   #61	-> 446
    //   #62	-> 453
    //   #63	-> 463
    //   #64	-> 474
    //   #65	-> 477
    //   #66	-> 500
    //   #67	-> 562
    //   #68	-> 586
    //   #69	-> 642
    //   #70	-> 655
    //   #71	-> 694
    //   #72	-> 732
    //   #73	-> 793
    //   #74	-> 811
    //   #76	-> 825
    //   #79	-> 855
    //   #82	-> 870
    //   #84	-> 881
    //   #85	-> 930
    //   #86	-> 944
    //   #90	-> 966
    //   #91	-> 980
    //   #92	-> 990
    //   #94	-> 998
    //   #96	-> 1001
    //   #97	-> 1028
    //   #98	-> 1086
    //   #99	-> 1113
    //   #100	-> 1123
    //   #101	-> 1130
    //   #102	-> 1137
    //   #103	-> 1151
    //   #104	-> 1186
    //   #103	-> 1258
    //   #105	-> 1267
    //   #106	-> 1277
    //   #107	-> 1304
    //   #108	-> 1331
    //   #109	-> 1358
    //   #110	-> 1399
    //   #112	-> 1412
    //   #113	-> 1426
    //   #114	-> 1450
    //   #115	-> 1471
    //   #116	-> 1487
    //   #117	-> 1500
    //   #118	-> 1564
    //   #119	-> 1577
    //   #120	-> 1585
    //   #122	-> 1615
    //   #124	-> 1647
    //   #125	-> 1650
    //   #126	-> 1709
    //   #127	-> 1718
    //   #128	-> 1728
    //   #129	-> 1738
    //   #130	-> 1748
    //   #131	-> 1758
    //   #132	-> 1773
    //   #133	-> 1783
    //   #136	-> 1793
    //   #137	-> 1804
    //   #138	-> 1868
    //   #139	-> 1879
    //   #140	-> 1887
    //   #144	-> 1899
    //   #145	-> 1938
    //   #146	-> 1977
    //   #147	-> 2016
    //   #149	-> 2033
    //   #150	-> 2036
    //   #151	-> 2044
    //   #152	-> 2052
    //   #153	-> 2062
    //   #154	-> 2072
    //   #155	-> 2082
    //   #156	-> 2092
    //   #157	-> 2107
    //   #158	-> 2117
    //   #161	-> 2127
    //   #162	-> 2137
    //   #164	-> 2157
    //   #165	-> 2163
    //   #166	-> 2171
    //   #167	-> 2179
    //   #168	-> 2189
    //   #169	-> 2199
    //   #170	-> 2209
    //   #171	-> 2219
    //   #172	-> 2234
    //   #173	-> 2244
    //   #175	-> 2254
    //   #179	-> 2257
    //   #182	-> 2270
    //   #184	-> 2280
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   65	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   138	17	30	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   182	38	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   259	39	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   360	33	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   408	33	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   513	37	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   599	37	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   700	17	33	_livEnt24	Lnet/minecraft/world/entity/LivingEntity;
    //   761	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   894	11	31	_livEnt31	Lnet/minecraft/world/entity/LivingEntity;
    //   1014	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1041	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1066	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1099	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1168	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1202	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1238	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1383	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1439	32	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1540	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1773	20	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1650	143	31	_ent	Lnet/minecraft/world/entity/Entity;
    //   1844	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2107	20	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2036	91	31	_ent	Lnet/minecraft/world/entity/Entity;
    //   2234	20	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2163	91	31	_ent	Lnet/minecraft/world/entity/Entity;
    //   330	1927	30	_livEnt15	Lnet/minecraft/world/entity/LivingEntity;
    //   0	2281	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2281	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2274	2	distance	D
    //   10	2271	4	height	D
    //   13	2268	6	x_pos	D
    //   16	2265	8	y_pos	D
    //   19	2262	10	z_pos	D
    //   22	2259	12	x_power	D
    //   25	2256	14	y_power	D
    //   28	2253	16	z_power	D
    //   31	2250	18	yaw	D
    //   34	2247	20	pitch	D
    //   37	2244	22	old_mode_fly	D
    //   40	2241	24	speed	D
    //   43	2238	26	target	Z
    //   46	2235	27	logic_avoid	Z
    //   49	2232	28	strong_enemy	Z
    //   52	2229	29	entity_b	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIActiveFlyingProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */