package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIEightHandledSwrodDivergentSilaDivineGeneralMahoragaProcedure {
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
    //   27: iconst_0
    //   28: istore #22
    //   30: iconst_0
    //   31: istore #23
    //   33: aload #7
    //   35: invokevirtual m_6084_ : ()Z
    //   38: ifeq -> 1384
    //   41: aload_0
    //   42: dload_1
    //   43: dload_3
    //   44: dload #5
    //   46: aload #7
    //   48: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   51: aload_0
    //   52: aload #7
    //   54: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   57: aload #7
    //   59: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   62: ldc 'KnockbackFix'
    //   64: ldc2_w 2.0
    //   67: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   70: ldc2_w 23
    //   73: aload #7
    //   75: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   78: ldc 'Strength'
    //   80: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   83: ldc2_w 0.25
    //   86: dmul
    //   87: invokestatic round : (D)J
    //   90: ladd
    //   91: l2d
    //   92: dstore #12
    //   94: dload #12
    //   96: ldc2_w 4.0
    //   99: ddiv
    //   100: invokestatic floor : (D)D
    //   103: ldc2_w 3.0
    //   106: invokestatic min : (DD)D
    //   109: dstore #10
    //   111: aload #7
    //   113: instanceof net/minecraft/world/entity/LivingEntity
    //   116: ifeq -> 137
    //   119: aload #7
    //   121: checkcast net/minecraft/world/entity/LivingEntity
    //   124: astore #24
    //   126: aload #24
    //   128: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   131: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   134: ifne -> 186
    //   137: aload #7
    //   139: instanceof net/minecraft/world/entity/LivingEntity
    //   142: ifeq -> 186
    //   145: aload #7
    //   147: checkcast net/minecraft/world/entity/LivingEntity
    //   150: astore #25
    //   152: aload #25
    //   154: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   157: invokevirtual m_5776_ : ()Z
    //   160: ifne -> 186
    //   163: aload #25
    //   165: new net/minecraft/world/effect/MobEffectInstance
    //   168: dup
    //   169: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   172: ldc 2147483647
    //   174: dload #12
    //   176: d2i
    //   177: iconst_0
    //   178: iconst_0
    //   179: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   182: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   185: pop
    //   186: aload #7
    //   188: instanceof net/minecraft/world/entity/LivingEntity
    //   191: ifeq -> 212
    //   194: aload #7
    //   196: checkcast net/minecraft/world/entity/LivingEntity
    //   199: astore #24
    //   201: aload #24
    //   203: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   206: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   209: ifne -> 261
    //   212: aload #7
    //   214: instanceof net/minecraft/world/entity/LivingEntity
    //   217: ifeq -> 261
    //   220: aload #7
    //   222: checkcast net/minecraft/world/entity/LivingEntity
    //   225: astore #25
    //   227: aload #25
    //   229: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   232: invokevirtual m_5776_ : ()Z
    //   235: ifne -> 261
    //   238: aload #25
    //   240: new net/minecraft/world/effect/MobEffectInstance
    //   243: dup
    //   244: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   247: ldc 2147483647
    //   249: dload #10
    //   251: d2i
    //   252: iconst_0
    //   253: iconst_0
    //   254: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   257: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   260: pop
    //   261: aload #7
    //   263: instanceof net/minecraft/world/entity/Mob
    //   266: ifeq -> 284
    //   269: aload #7
    //   271: checkcast net/minecraft/world/entity/Mob
    //   274: astore #24
    //   276: aload #24
    //   278: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   281: goto -> 285
    //   284: aconst_null
    //   285: instanceof net/minecraft/world/entity/LivingEntity
    //   288: ifeq -> 1373
    //   291: aload #7
    //   293: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   296: ldc 'cnt_x'
    //   298: aload #7
    //   300: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   303: ldc 'cnt_x'
    //   305: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   308: dconst_1
    //   309: dadd
    //   310: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   313: aload #7
    //   315: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   318: ldc 'cnt_x'
    //   320: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   323: ldc2_w 10.0
    //   326: dcmpl
    //   327: ifle -> 1384
    //   330: aload #7
    //   332: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   335: ldc 'skill'
    //   337: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   340: dconst_0
    //   341: dcmpl
    //   342: ifne -> 1384
    //   345: aload #7
    //   347: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   350: ldc 'cnt_x'
    //   352: dconst_0
    //   353: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   356: aload #7
    //   358: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   361: aload #7
    //   363: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   366: dstore #20
    //   368: aload #7
    //   370: instanceof net/minecraft/world/entity/LivingEntity
    //   373: ifeq -> 400
    //   376: aload #7
    //   378: checkcast net/minecraft/world/entity/LivingEntity
    //   381: astore #25
    //   383: aload #25
    //   385: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   388: invokevirtual get : ()Ljava/lang/Object;
    //   391: checkcast net/minecraft/world/effect/MobEffect
    //   394: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   397: ifne -> 630
    //   400: dload #20
    //   402: ldc2_w 24.0
    //   405: dcmpg
    //   406: ifge -> 443
    //   409: invokestatic random : ()D
    //   412: ldc2_w 0.5
    //   415: dcmpg
    //   416: ifge -> 443
    //   419: aload #7
    //   421: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   424: ldc 'skill'
    //   426: ldc 1601.0
    //   428: invokestatic round : (F)I
    //   431: i2d
    //   432: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   435: dconst_1
    //   436: dstore #18
    //   438: ldc2_w 20.0
    //   441: dstore #14
    //   443: dload #20
    //   445: ldc2_w 48.0
    //   448: dcmpg
    //   449: ifge -> 489
    //   452: invokestatic random : ()D
    //   455: ldc2_w 0.25
    //   458: dcmpg
    //   459: ifge -> 489
    //   462: aload #7
    //   464: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   467: ldc 'skill'
    //   469: ldc 1607.0
    //   471: invokestatic round : (F)I
    //   474: i2d
    //   475: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   478: dconst_1
    //   479: dstore #18
    //   481: ldc2_w 125.0
    //   484: dstore #14
    //   486: goto -> 532
    //   489: dload #20
    //   491: ldc2_w 8.0
    //   494: dcmpl
    //   495: ifle -> 532
    //   498: invokestatic random : ()D
    //   501: ldc2_w 0.25
    //   504: dcmpg
    //   505: ifge -> 532
    //   508: aload #7
    //   510: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   513: ldc 'skill'
    //   515: ldc 1608.0
    //   517: invokestatic round : (F)I
    //   520: i2d
    //   521: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   524: dconst_1
    //   525: dstore #18
    //   527: ldc2_w 75.0
    //   530: dstore #14
    //   532: aload #7
    //   534: invokevirtual m_20069_ : ()Z
    //   537: ifeq -> 553
    //   540: invokestatic random : ()D
    //   543: ldc2_w 0.75
    //   546: dcmpg
    //   547: ifge -> 587
    //   550: goto -> 563
    //   553: invokestatic random : ()D
    //   556: ldc2_w 0.15
    //   559: dcmpg
    //   560: ifge -> 587
    //   563: aload #7
    //   565: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   568: ldc 'skill'
    //   570: ldc 1609.0
    //   572: invokestatic round : (F)I
    //   575: i2d
    //   576: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   579: dconst_1
    //   580: dstore #18
    //   582: ldc2_w 150.0
    //   585: dstore #14
    //   587: dload #20
    //   589: ldc2_w 24.0
    //   592: dcmpg
    //   593: ifge -> 630
    //   596: invokestatic random : ()D
    //   599: ldc2_w 0.1
    //   602: dcmpg
    //   603: ifge -> 630
    //   606: aload #7
    //   608: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   611: ldc 'skill'
    //   613: ldc 1615.0
    //   615: invokestatic round : (F)I
    //   618: i2d
    //   619: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   622: dconst_1
    //   623: dstore #18
    //   625: ldc2_w 150.0
    //   628: dstore #14
    //   630: aload #7
    //   632: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   635: ifeq -> 808
    //   638: iconst_0
    //   639: istore #23
    //   641: aload #7
    //   643: instanceof net/minecraft/world/entity/LivingEntity
    //   646: ifeq -> 667
    //   649: aload #7
    //   651: checkcast net/minecraft/world/entity/LivingEntity
    //   654: astore #25
    //   656: aload #25
    //   658: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   661: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   664: goto -> 670
    //   667: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   670: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   673: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   676: invokevirtual get : ()Ljava/lang/Object;
    //   679: if_acmpeq -> 723
    //   682: aload #7
    //   684: instanceof net/minecraft/world/entity/LivingEntity
    //   687: ifeq -> 708
    //   690: aload #7
    //   692: checkcast net/minecraft/world/entity/LivingEntity
    //   695: astore #26
    //   697: aload #26
    //   699: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   702: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   705: goto -> 711
    //   708: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   711: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   714: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_BODY_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   717: invokevirtual get : ()Ljava/lang/Object;
    //   720: if_acmpne -> 770
    //   723: aload #7
    //   725: instanceof net/minecraft/world/entity/LivingEntity
    //   728: ifeq -> 749
    //   731: aload #7
    //   733: checkcast net/minecraft/world/entity/LivingEntity
    //   736: astore #27
    //   738: aload #27
    //   740: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   743: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   746: goto -> 752
    //   749: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   752: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   755: ldc 'skill205'
    //   757: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   760: ldc2_w 1000.0
    //   763: dcmpl
    //   764: iflt -> 770
    //   767: iconst_1
    //   768: istore #23
    //   770: iload #23
    //   772: ifeq -> 808
    //   775: dload #20
    //   777: ldc2_w 40.0
    //   780: dcmpg
    //   781: ifge -> 808
    //   784: aload #7
    //   786: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   789: ldc 'skill'
    //   791: ldc 1619.0
    //   793: invokestatic round : (F)I
    //   796: i2d
    //   797: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   800: dconst_0
    //   801: dstore #18
    //   803: ldc2_w 250.0
    //   806: dstore #14
    //   808: aload #7
    //   810: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   813: ldc 'skill'
    //   815: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   818: dconst_0
    //   819: dcmpl
    //   820: ifeq -> 1055
    //   823: dload #18
    //   825: dconst_0
    //   826: dcmpl
    //   827: ifle -> 865
    //   830: aload #7
    //   832: instanceof net/minecraft/world/entity/LivingEntity
    //   835: ifeq -> 873
    //   838: aload #7
    //   840: checkcast net/minecraft/world/entity/LivingEntity
    //   843: astore #25
    //   845: aload #25
    //   847: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   850: invokevirtual get : ()Ljava/lang/Object;
    //   853: checkcast net/minecraft/world/effect/MobEffect
    //   856: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   859: ifne -> 1055
    //   862: goto -> 873
    //   865: aload #7
    //   867: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   870: ifeq -> 1055
    //   873: aload #7
    //   875: instanceof net/minecraft/world/entity/LivingEntity
    //   878: ifeq -> 926
    //   881: aload #7
    //   883: checkcast net/minecraft/world/entity/LivingEntity
    //   886: astore #26
    //   888: aload #26
    //   890: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   893: invokevirtual m_5776_ : ()Z
    //   896: ifne -> 926
    //   899: aload #26
    //   901: new net/minecraft/world/effect/MobEffectInstance
    //   904: dup
    //   905: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   908: invokevirtual get : ()Ljava/lang/Object;
    //   911: checkcast net/minecraft/world/effect/MobEffect
    //   914: ldc 2147483647
    //   916: iconst_0
    //   917: iconst_0
    //   918: iconst_0
    //   919: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   922: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   925: pop
    //   926: dload #18
    //   928: dconst_0
    //   929: dcmpl
    //   930: ifle -> 993
    //   933: dconst_1
    //   934: dstore #16
    //   936: aload #7
    //   938: instanceof net/minecraft/world/entity/LivingEntity
    //   941: ifeq -> 990
    //   944: aload #7
    //   946: checkcast net/minecraft/world/entity/LivingEntity
    //   949: astore #26
    //   951: aload #26
    //   953: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   956: invokevirtual m_5776_ : ()Z
    //   959: ifne -> 990
    //   962: aload #26
    //   964: new net/minecraft/world/effect/MobEffectInstance
    //   967: dup
    //   968: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   971: invokevirtual get : ()Ljava/lang/Object;
    //   974: checkcast net/minecraft/world/effect/MobEffect
    //   977: dload #14
    //   979: d2i
    //   980: iconst_0
    //   981: iconst_0
    //   982: iconst_0
    //   983: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   986: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   989: pop
    //   990: goto -> 1138
    //   993: ldc2_w 2.0
    //   996: dstore #16
    //   998: aload #7
    //   1000: instanceof net/minecraft/world/entity/LivingEntity
    //   1003: ifeq -> 1052
    //   1006: aload #7
    //   1008: checkcast net/minecraft/world/entity/LivingEntity
    //   1011: astore #26
    //   1013: aload #26
    //   1015: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1018: invokevirtual m_5776_ : ()Z
    //   1021: ifne -> 1052
    //   1024: aload #26
    //   1026: new net/minecraft/world/effect/MobEffectInstance
    //   1029: dup
    //   1030: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1033: invokevirtual get : ()Ljava/lang/Object;
    //   1036: checkcast net/minecraft/world/effect/MobEffect
    //   1039: dload #14
    //   1041: d2i
    //   1042: iconst_0
    //   1043: iconst_0
    //   1044: iconst_0
    //   1045: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1048: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1051: pop
    //   1052: goto -> 1138
    //   1055: aload_0
    //   1056: aload #7
    //   1058: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1061: aload #7
    //   1063: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1066: ldc 'skill'
    //   1068: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1071: dconst_0
    //   1072: dcmpl
    //   1073: ifeq -> 1138
    //   1076: aload #7
    //   1078: instanceof net/minecraft/world/entity/Mob
    //   1081: ifeq -> 1099
    //   1084: aload #7
    //   1086: checkcast net/minecraft/world/entity/Mob
    //   1089: astore #26
    //   1091: aload #26
    //   1093: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1096: goto -> 1100
    //   1099: aconst_null
    //   1100: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1103: ldc 'CursedSpirit'
    //   1105: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1108: ifeq -> 1119
    //   1111: ldc2_w 2.0
    //   1114: dstore #16
    //   1116: goto -> 1138
    //   1119: invokestatic random : ()D
    //   1122: ldc2_w 0.5
    //   1125: dcmpg
    //   1126: ifge -> 1135
    //   1129: ldc2_w 2.0
    //   1132: goto -> 1136
    //   1135: dconst_1
    //   1136: dstore #16
    //   1138: dload #16
    //   1140: dconst_1
    //   1141: dcmpl
    //   1142: ifne -> 1248
    //   1145: aload #7
    //   1147: instanceof net/minecraft/world/entity/LivingEntity
    //   1150: ifeq -> 1168
    //   1153: aload #7
    //   1155: checkcast net/minecraft/world/entity/LivingEntity
    //   1158: astore #25
    //   1160: aload #25
    //   1162: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1165: goto -> 1171
    //   1168: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1171: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1174: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SWORD_OF_EXTERMINATION : Lnet/minecraftforge/registries/RegistryObject;
    //   1177: invokevirtual get : ()Ljava/lang/Object;
    //   1180: if_acmpne -> 1384
    //   1183: aload #7
    //   1185: instanceof net/minecraft/world/entity/LivingEntity
    //   1188: ifeq -> 1245
    //   1191: aload #7
    //   1193: checkcast net/minecraft/world/entity/LivingEntity
    //   1196: astore #26
    //   1198: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1201: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1204: astore #27
    //   1206: aload #27
    //   1208: iconst_1
    //   1209: invokevirtual m_41764_ : (I)V
    //   1212: aload #26
    //   1214: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1217: aload #27
    //   1219: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   1222: aload #26
    //   1224: instanceof net/minecraft/world/entity/player/Player
    //   1227: ifeq -> 1245
    //   1230: aload #26
    //   1232: checkcast net/minecraft/world/entity/player/Player
    //   1235: astore #28
    //   1237: aload #28
    //   1239: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1242: invokevirtual m_6596_ : ()V
    //   1245: goto -> 1384
    //   1248: dload #16
    //   1250: ldc2_w 2.0
    //   1253: dcmpl
    //   1254: ifne -> 1384
    //   1257: aload #7
    //   1259: instanceof net/minecraft/world/entity/LivingEntity
    //   1262: ifeq -> 1280
    //   1265: aload #7
    //   1267: checkcast net/minecraft/world/entity/LivingEntity
    //   1270: astore #25
    //   1272: aload #25
    //   1274: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1277: goto -> 1283
    //   1280: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1283: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1286: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SWORD_OF_EXTERMINATION : Lnet/minecraftforge/registries/RegistryObject;
    //   1289: invokevirtual get : ()Ljava/lang/Object;
    //   1292: if_acmpeq -> 1384
    //   1295: aload #7
    //   1297: instanceof net/minecraft/world/entity/LivingEntity
    //   1300: ifeq -> 1370
    //   1303: aload #7
    //   1305: checkcast net/minecraft/world/entity/LivingEntity
    //   1308: astore #26
    //   1310: new net/minecraft/world/item/ItemStack
    //   1313: dup
    //   1314: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SWORD_OF_EXTERMINATION : Lnet/minecraftforge/registries/RegistryObject;
    //   1317: invokevirtual get : ()Ljava/lang/Object;
    //   1320: checkcast net/minecraft/world/level/ItemLike
    //   1323: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   1326: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1329: astore #27
    //   1331: aload #27
    //   1333: iconst_1
    //   1334: invokevirtual m_41764_ : (I)V
    //   1337: aload #26
    //   1339: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1342: aload #27
    //   1344: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   1347: aload #26
    //   1349: instanceof net/minecraft/world/entity/player/Player
    //   1352: ifeq -> 1370
    //   1355: aload #26
    //   1357: checkcast net/minecraft/world/entity/player/Player
    //   1360: astore #28
    //   1362: aload #28
    //   1364: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1367: invokevirtual m_6596_ : ()V
    //   1370: goto -> 1384
    //   1373: aload #7
    //   1375: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1378: ldc 'cnt_x'
    //   1380: dconst_0
    //   1381: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1384: aload #7
    //   1386: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1389: ldc 'skill'
    //   1391: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1394: aload #7
    //   1396: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1399: ldc_w 'old_skill'
    //   1402: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1405: dcmpl
    //   1406: ifeq -> 1668
    //   1409: aload #7
    //   1411: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1414: ldc 'skill'
    //   1416: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1419: ldc2_w 1609.0
    //   1422: dcmpl
    //   1423: ifne -> 1538
    //   1426: aload #7
    //   1428: instanceof net/minecraft/world/entity/LivingEntity
    //   1431: ifeq -> 1538
    //   1434: aload #7
    //   1436: checkcast net/minecraft/world/entity/LivingEntity
    //   1439: astore #24
    //   1441: aload #24
    //   1443: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1446: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1449: invokevirtual get : ()Ljava/lang/Object;
    //   1452: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1455: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1458: ifeq -> 1538
    //   1461: aload #24
    //   1463: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1466: invokevirtual get : ()Ljava/lang/Object;
    //   1469: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1472: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1475: aload #7
    //   1477: instanceof net/minecraft/world/entity/LivingEntity
    //   1480: ifeq -> 1530
    //   1483: aload #7
    //   1485: checkcast net/minecraft/world/entity/LivingEntity
    //   1488: astore #25
    //   1490: aload #25
    //   1492: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1495: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1498: invokevirtual get : ()Ljava/lang/Object;
    //   1501: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1504: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1507: ifeq -> 1530
    //   1510: aload #25
    //   1512: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1515: invokevirtual get : ()Ljava/lang/Object;
    //   1518: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1521: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1524: invokevirtual m_22115_ : ()D
    //   1527: goto -> 1531
    //   1530: dconst_0
    //   1531: ldc2_w 2.0
    //   1534: dadd
    //   1535: invokevirtual m_22100_ : (D)V
    //   1538: aload #7
    //   1540: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1543: ldc_w 'old_skill'
    //   1546: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1549: ldc2_w 1609.0
    //   1552: dcmpl
    //   1553: ifne -> 1668
    //   1556: aload #7
    //   1558: instanceof net/minecraft/world/entity/LivingEntity
    //   1561: ifeq -> 1668
    //   1564: aload #7
    //   1566: checkcast net/minecraft/world/entity/LivingEntity
    //   1569: astore #24
    //   1571: aload #24
    //   1573: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1576: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1579: invokevirtual get : ()Ljava/lang/Object;
    //   1582: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1585: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1588: ifeq -> 1668
    //   1591: aload #24
    //   1593: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1596: invokevirtual get : ()Ljava/lang/Object;
    //   1599: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1602: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1605: aload #7
    //   1607: instanceof net/minecraft/world/entity/LivingEntity
    //   1610: ifeq -> 1660
    //   1613: aload #7
    //   1615: checkcast net/minecraft/world/entity/LivingEntity
    //   1618: astore #25
    //   1620: aload #25
    //   1622: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1625: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1628: invokevirtual get : ()Ljava/lang/Object;
    //   1631: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1634: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1637: ifeq -> 1660
    //   1640: aload #25
    //   1642: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1645: invokevirtual get : ()Ljava/lang/Object;
    //   1648: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1651: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1654: invokevirtual m_22115_ : ()D
    //   1657: goto -> 1661
    //   1660: dconst_0
    //   1661: ldc2_w 2.0
    //   1664: dsub
    //   1665: invokevirtual m_22100_ : (D)V
    //   1668: aload #7
    //   1670: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1673: ldc_w 'old_skill'
    //   1676: aload #7
    //   1678: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1681: ldc 'skill'
    //   1683: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1686: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1689: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #20	-> 0
    //   #21	-> 5
    //   #22	-> 6
    //   #23	-> 9
    //   #24	-> 12
    //   #25	-> 15
    //   #26	-> 18
    //   #27	-> 21
    //   #28	-> 24
    //   #29	-> 27
    //   #30	-> 30
    //   #31	-> 33
    //   #32	-> 41
    //   #33	-> 51
    //   #34	-> 57
    //   #35	-> 70
    //   #36	-> 94
    //   #37	-> 111
    //   #38	-> 137
    //   #39	-> 163
    //   #41	-> 186
    //   #42	-> 212
    //   #43	-> 238
    //   #45	-> 261
    //   #46	-> 291
    //   #47	-> 313
    //   #48	-> 345
    //   #49	-> 356
    //   #50	-> 361
    //   #51	-> 368
    //   #52	-> 400
    //   #53	-> 419
    //   #54	-> 435
    //   #55	-> 438
    //   #57	-> 443
    //   #58	-> 462
    //   #59	-> 478
    //   #60	-> 481
    //   #61	-> 489
    //   #62	-> 508
    //   #63	-> 524
    //   #64	-> 527
    //   #66	-> 532
    //   #67	-> 563
    //   #68	-> 579
    //   #69	-> 582
    //   #71	-> 587
    //   #72	-> 606
    //   #73	-> 622
    //   #74	-> 625
    //   #77	-> 630
    //   #78	-> 638
    //   #79	-> 641
    //   #80	-> 682
    //   #81	-> 723
    //   #82	-> 767
    //   #85	-> 770
    //   #86	-> 784
    //   #87	-> 800
    //   #88	-> 803
    //   #91	-> 808
    //   #92	-> 838
    //   #93	-> 873
    //   #94	-> 899
    //   #95	-> 926
    //   #96	-> 933
    //   #97	-> 936
    //   #98	-> 962
    //   #100	-> 993
    //   #101	-> 998
    //   #102	-> 1024
    //   #105	-> 1055
    //   #106	-> 1061
    //   #107	-> 1076
    //   #108	-> 1111
    //   #110	-> 1119
    //   #114	-> 1138
    //   #115	-> 1145
    //   #116	-> 1183
    //   #117	-> 1198
    //   #118	-> 1206
    //   #119	-> 1212
    //   #120	-> 1222
    //   #121	-> 1237
    //   #122	-> 1245
    //   #124	-> 1248
    //   #125	-> 1257
    //   #126	-> 1295
    //   #127	-> 1310
    //   #128	-> 1331
    //   #129	-> 1337
    //   #130	-> 1347
    //   #131	-> 1362
    //   #132	-> 1370
    //   #137	-> 1373
    //   #140	-> 1384
    //   #141	-> 1409
    //   #142	-> 1426
    //   #143	-> 1461
    //   #144	-> 1475
    //   #145	-> 1510
    //   #146	-> 1530
    //   #144	-> 1535
    //   #148	-> 1538
    //   #149	-> 1556
    //   #150	-> 1591
    //   #151	-> 1605
    //   #152	-> 1640
    //   #153	-> 1660
    //   #151	-> 1665
    //   #156	-> 1668
    //   #157	-> 1689
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   126	11	24	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   152	34	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   201	11	24	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   227	34	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   276	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   383	17	25	_livEnt14	Lnet/minecraft/world/entity/LivingEntity;
    //   656	11	25	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   697	11	26	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   738	11	27	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   845	20	25	_livEnt29	Lnet/minecraft/world/entity/LivingEntity;
    //   888	38	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   951	39	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1013	39	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1091	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1160	8	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1237	8	28	_player	Lnet/minecraft/world/entity/player/Player;
    //   1206	39	27	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   1198	47	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1272	8	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1362	8	28	_player	Lnet/minecraft/world/entity/player/Player;
    //   1331	39	27	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   1310	60	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1490	40	25	_livingEntity47	Lnet/minecraft/world/entity/LivingEntity;
    //   1441	97	24	_livingEntity48	Lnet/minecraft/world/entity/LivingEntity;
    //   1620	40	25	_livingEntity50	Lnet/minecraft/world/entity/LivingEntity;
    //   1571	97	24	_livingEntity51	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1690	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1690	1	x	D
    //   0	1690	3	y	D
    //   0	1690	5	z	D
    //   0	1690	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1681	8	rnd	D
    //   12	1678	10	NUM2	D
    //   15	1675	12	NUM1	D
    //   18	1672	14	tick	D
    //   21	1669	16	setItem	D
    //   24	1666	18	level	D
    //   27	1663	20	distance	D
    //   30	1660	22	StrongEnemy	Z
    //   33	1657	23	cut_the_world	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIEightHandledSwrodDivergentSilaDivineGeneralMahoragaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */