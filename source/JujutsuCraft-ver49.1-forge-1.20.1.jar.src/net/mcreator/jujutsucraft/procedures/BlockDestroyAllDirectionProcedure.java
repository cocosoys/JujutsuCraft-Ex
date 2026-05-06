package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class BlockDestroyAllDirectionProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: getstatic net/minecraft/world/level/block/Blocks.f_50016_ : Lnet/minecraft/world/level/block/Block;
    //   9: invokevirtual m_49966_ : ()Lnet/minecraft/world/level/block/state/BlockState;
    //   12: astore #8
    //   14: iconst_0
    //   15: istore #9
    //   17: iconst_0
    //   18: istore #10
    //   20: iconst_0
    //   21: istore #11
    //   23: iconst_0
    //   24: istore #12
    //   26: iconst_0
    //   27: istore #13
    //   29: iconst_0
    //   30: istore #14
    //   32: iconst_0
    //   33: istore #15
    //   35: iconst_0
    //   36: istore #16
    //   38: iconst_0
    //   39: istore #17
    //   41: aconst_null
    //   42: astore #18
    //   44: dconst_0
    //   45: dstore #19
    //   47: dconst_0
    //   48: dstore #21
    //   50: dconst_0
    //   51: dstore #23
    //   53: dconst_0
    //   54: dstore #25
    //   56: dconst_0
    //   57: dstore #27
    //   59: dconst_0
    //   60: dstore #29
    //   62: dconst_0
    //   63: dstore #31
    //   65: dconst_0
    //   66: dstore #33
    //   68: dconst_0
    //   69: dstore #35
    //   71: dconst_0
    //   72: dstore #37
    //   74: dconst_0
    //   75: dstore #39
    //   77: dconst_0
    //   78: dstore #41
    //   80: dconst_0
    //   81: dstore #43
    //   83: dconst_0
    //   84: dstore #45
    //   86: ldc ''
    //   88: astore #47
    //   90: ldc ''
    //   92: astore #48
    //   94: aload_0
    //   95: invokeinterface m_6106_ : ()Lnet/minecraft/world/level/storage/LevelData;
    //   100: invokeinterface m_5470_ : ()Lnet/minecraft/world/level/GameRules;
    //   105: getstatic net/minecraft/world/level/GameRules.f_46132_ : Lnet/minecraft/world/level/GameRules$Key;
    //   108: invokevirtual m_46207_ : (Lnet/minecraft/world/level/GameRules$Key;)Z
    //   111: ifeq -> 3249
    //   114: aload_0
    //   115: invokeinterface m_6106_ : ()Lnet/minecraft/world/level/storage/LevelData;
    //   120: invokeinterface m_5470_ : ()Lnet/minecraft/world/level/GameRules;
    //   125: getstatic net/minecraft/world/level/GameRules.f_46136_ : Lnet/minecraft/world/level/GameRules$Key;
    //   128: invokevirtual m_46207_ : (Lnet/minecraft/world/level/GameRules$Key;)Z
    //   131: ifeq -> 167
    //   134: iconst_1
    //   135: istore #16
    //   137: aload_0
    //   138: invokeinterface m_6106_ : ()Lnet/minecraft/world/level/storage/LevelData;
    //   143: invokeinterface m_5470_ : ()Lnet/minecraft/world/level/GameRules;
    //   148: getstatic net/minecraft/world/level/GameRules.f_46136_ : Lnet/minecraft/world/level/GameRules$Key;
    //   151: invokevirtual m_46170_ : (Lnet/minecraft/world/level/GameRules$Key;)Lnet/minecraft/world/level/GameRules$Value;
    //   154: checkcast net/minecraft/world/level/GameRules$BooleanValue
    //   157: iconst_0
    //   158: aload_0
    //   159: invokeinterface m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   164: invokevirtual m_46246_ : (ZLnet/minecraft/server/MinecraftServer;)V
    //   167: iconst_1
    //   168: istore #14
    //   170: aload #7
    //   172: instanceof net/mcreator/jujutsucraft/entity/Gravestone1Entity
    //   175: ifne -> 202
    //   178: aload #7
    //   180: instanceof net/mcreator/jujutsucraft/entity/Gravestone2Entity
    //   183: ifne -> 202
    //   186: aload #7
    //   188: instanceof net/mcreator/jujutsucraft/entity/Gravestone3Entity
    //   191: ifne -> 202
    //   194: aload #7
    //   196: instanceof net/mcreator/jujutsucraft/entity/Gravestone4Entity
    //   199: ifeq -> 205
    //   202: iconst_0
    //   203: istore #14
    //   205: aload #7
    //   207: instanceof net/mcreator/jujutsucraft/entity/RockFragmentEntity
    //   210: ifeq -> 216
    //   213: iconst_0
    //   214: istore #14
    //   216: aload #7
    //   218: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   221: ldc 'effect'
    //   223: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   226: ldc2_w 3.0
    //   229: dcmpl
    //   230: ifne -> 236
    //   233: iconst_1
    //   234: istore #10
    //   236: aload #7
    //   238: instanceof net/minecraft/world/entity/LivingEntity
    //   241: ifeq -> 268
    //   244: aload #7
    //   246: checkcast net/minecraft/world/entity/LivingEntity
    //   249: astore #49
    //   251: aload #49
    //   253: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   256: invokevirtual get : ()Ljava/lang/Object;
    //   259: checkcast net/minecraft/world/effect/MobEffect
    //   262: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   265: ifne -> 326
    //   268: aload #7
    //   270: instanceof net/minecraft/world/entity/LivingEntity
    //   273: ifeq -> 320
    //   276: aload #7
    //   278: checkcast net/minecraft/world/entity/LivingEntity
    //   281: astore #50
    //   283: aload #50
    //   285: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   288: invokevirtual get : ()Ljava/lang/Object;
    //   291: checkcast net/minecraft/world/effect/MobEffect
    //   294: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   297: ifeq -> 320
    //   300: aload #50
    //   302: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   305: invokevirtual get : ()Ljava/lang/Object;
    //   308: checkcast net/minecraft/world/effect/MobEffect
    //   311: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   314: invokevirtual m_19564_ : ()I
    //   317: goto -> 321
    //   320: iconst_0
    //   321: bipush #10
    //   323: if_icmplt -> 329
    //   326: iconst_1
    //   327: istore #9
    //   329: iload #9
    //   331: ifne -> 497
    //   334: aload #7
    //   336: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   339: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   342: new net/minecraft/resources/ResourceLocation
    //   345: dup
    //   346: ldc 'forge:ranged_ammo'
    //   348: invokespecial <init> : (Ljava/lang/String;)V
    //   351: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   354: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   357: ifeq -> 392
    //   360: aload #7
    //   362: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   365: ldc 'OWNER_UUID'
    //   367: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   370: invokevirtual isEmpty : ()Z
    //   373: ifne -> 392
    //   376: aload_0
    //   377: aload #7
    //   379: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   382: ldc 'OWNER_UUID'
    //   384: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   387: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   390: astore #18
    //   392: aload #18
    //   394: instanceof net/minecraft/world/entity/LivingEntity
    //   397: ifne -> 404
    //   400: aload #7
    //   402: astore #18
    //   404: aload #18
    //   406: instanceof net/minecraft/world/entity/LivingEntity
    //   409: ifeq -> 436
    //   412: aload #18
    //   414: checkcast net/minecraft/world/entity/LivingEntity
    //   417: astore #49
    //   419: aload #49
    //   421: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   424: invokevirtual get : ()Ljava/lang/Object;
    //   427: checkcast net/minecraft/world/effect/MobEffect
    //   430: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   433: ifne -> 494
    //   436: aload #18
    //   438: instanceof net/minecraft/world/entity/LivingEntity
    //   441: ifeq -> 488
    //   444: aload #18
    //   446: checkcast net/minecraft/world/entity/LivingEntity
    //   449: astore #50
    //   451: aload #50
    //   453: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   456: invokevirtual get : ()Ljava/lang/Object;
    //   459: checkcast net/minecraft/world/effect/MobEffect
    //   462: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   465: ifeq -> 488
    //   468: aload #50
    //   470: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   473: invokevirtual get : ()Ljava/lang/Object;
    //   476: checkcast net/minecraft/world/effect/MobEffect
    //   479: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   482: invokevirtual m_19564_ : ()I
    //   485: goto -> 489
    //   488: iconst_0
    //   489: bipush #10
    //   491: if_icmplt -> 497
    //   494: iconst_1
    //   495: istore #9
    //   497: iload #9
    //   499: ifeq -> 604
    //   502: aload #7
    //   504: instanceof net/mcreator/jujutsucraft/entity/PurpleEntity
    //   507: ifne -> 590
    //   510: aload #7
    //   512: instanceof net/mcreator/jujutsucraft/entity/FlameArrowEntity
    //   515: ifne -> 590
    //   518: aload #7
    //   520: instanceof net/mcreator/jujutsucraft/entity/ProjectileSlashEntity
    //   523: ifeq -> 566
    //   526: aload #7
    //   528: instanceof net/mcreator/jujutsucraft/entity/ProjectileSlashEntity
    //   531: ifeq -> 561
    //   534: aload #7
    //   536: checkcast net/mcreator/jujutsucraft/entity/ProjectileSlashEntity
    //   539: astore #49
    //   541: aload #49
    //   543: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   546: getstatic net/mcreator/jujutsucraft/entity/ProjectileSlashEntity.DATA_mode : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   549: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   552: checkcast java/lang/Integer
    //   555: invokevirtual intValue : ()I
    //   558: goto -> 562
    //   561: iconst_0
    //   562: iconst_1
    //   563: if_icmpeq -> 590
    //   566: aload #7
    //   568: instanceof net/mcreator/jujutsucraft/entity/PureLoveCannonEntity
    //   571: ifne -> 590
    //   574: aload #7
    //   576: instanceof net/mcreator/jujutsucraft/entity/UzumakiEntity
    //   579: ifne -> 590
    //   582: aload #7
    //   584: instanceof net/mcreator/jujutsucraft/entity/MeteorEntity
    //   587: ifeq -> 593
    //   590: iconst_0
    //   591: istore #9
    //   593: aload #7
    //   595: instanceof net/mcreator/jujutsucraft/entity/BlackHoleEntity
    //   598: ifeq -> 604
    //   601: iconst_0
    //   602: istore #9
    //   604: aload #7
    //   606: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   609: ldc 'knockback'
    //   611: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   614: dstore #29
    //   616: aload #7
    //   618: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   621: ldc 'BlockDamage'
    //   623: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   626: dstore #21
    //   628: aload #7
    //   630: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   633: ldc 'BlockRange'
    //   635: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   638: dstore #45
    //   640: dload #45
    //   642: dconst_1
    //   643: dcmpl
    //   644: iflt -> 656
    //   647: dload #45
    //   649: ldc2_w 2.0
    //   652: dmul
    //   653: goto -> 657
    //   656: dconst_1
    //   657: invokestatic round : (D)J
    //   660: l2d
    //   661: dstore #45
    //   663: aload #7
    //   665: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   668: ldc 'noParticle'
    //   670: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   673: ifne -> 685
    //   676: dload #45
    //   678: ldc2_w 6.0
    //   681: dcmpl
    //   682: iflt -> 690
    //   685: ldc 'replace'
    //   687: goto -> 692
    //   690: ldc 'destroy'
    //   692: astore #47
    //   694: dload_1
    //   695: dload #45
    //   697: ldc2_w 0.5
    //   700: dmul
    //   701: invokestatic floor : (D)D
    //   704: dsub
    //   705: invokestatic round : (D)J
    //   708: l2d
    //   709: dstore #27
    //   711: iconst_0
    //   712: istore #51
    //   714: iload #51
    //   716: dload #45
    //   718: d2i
    //   719: if_icmpge -> 2761
    //   722: dload #27
    //   724: dload_1
    //   725: dsub
    //   726: dstore #19
    //   728: dload #19
    //   730: dload #19
    //   732: dmul
    //   733: dstore #19
    //   735: dload_3
    //   736: dload #45
    //   738: ldc2_w 0.5
    //   741: dmul
    //   742: invokestatic floor : (D)D
    //   745: dsub
    //   746: invokestatic round : (D)J
    //   749: l2d
    //   750: dstore #35
    //   752: iconst_0
    //   753: istore #52
    //   755: iload #52
    //   757: dload #45
    //   759: d2i
    //   760: if_icmpge -> 2749
    //   763: dload #35
    //   765: dload_3
    //   766: dsub
    //   767: dstore #37
    //   769: dload #37
    //   771: dload #37
    //   773: dmul
    //   774: dstore #37
    //   776: dload #5
    //   778: dload #45
    //   780: ldc2_w 0.5
    //   783: dmul
    //   784: invokestatic floor : (D)D
    //   787: dsub
    //   788: invokestatic round : (D)J
    //   791: l2d
    //   792: dstore #41
    //   794: iconst_0
    //   795: istore #53
    //   797: iload #53
    //   799: dload #45
    //   801: d2i
    //   802: if_icmpge -> 2737
    //   805: dload #27
    //   807: dload #35
    //   809: dload #41
    //   811: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   814: astore #49
    //   816: aload_0
    //   817: aload #49
    //   819: invokeinterface m_46859_ : (Lnet/minecraft/core/BlockPos;)Z
    //   824: ifne -> 2725
    //   827: aload_0
    //   828: aload #49
    //   830: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   835: astore #8
    //   837: aload #8
    //   839: aload_0
    //   840: aload #49
    //   842: invokevirtual m_60800_ : (Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)F
    //   845: f2d
    //   846: dstore #43
    //   848: dload #41
    //   850: dload #5
    //   852: dsub
    //   853: dstore #39
    //   855: dload #39
    //   857: dload #39
    //   859: dmul
    //   860: dstore #39
    //   862: dload #19
    //   864: dload #37
    //   866: dadd
    //   867: dload #39
    //   869: dadd
    //   870: dstore #23
    //   872: aload #8
    //   874: new net/minecraft/resources/ResourceLocation
    //   877: dup
    //   878: ldc_w 'minecraft:logs'
    //   881: invokespecial <init> : (Ljava/lang/String;)V
    //   884: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   887: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   890: ifne -> 914
    //   893: aload #8
    //   895: new net/minecraft/resources/ResourceLocation
    //   898: dup
    //   899: ldc_w 'minecraft:planks'
    //   902: invokespecial <init> : (Ljava/lang/String;)V
    //   905: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   908: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   911: ifeq -> 922
    //   914: dload #43
    //   916: ldc2_w 0.5
    //   919: dmul
    //   920: dstore #43
    //   922: iconst_0
    //   923: istore #11
    //   925: aload #8
    //   927: invokevirtual m_60734_ : ()Lnet/minecraft/world/level/block/Block;
    //   930: instanceof net/minecraft/world/level/block/LiquidBlock
    //   933: ifne -> 983
    //   936: aload #8
    //   938: invokevirtual m_60734_ : ()Lnet/minecraft/world/level/block/Block;
    //   941: invokevirtual m_49965_ : ()Lnet/minecraft/world/level/block/state/StateDefinition;
    //   944: ldc_w 'waterlogged'
    //   947: invokevirtual m_61081_ : (Ljava/lang/String;)Lnet/minecraft/world/level/block/state/properties/Property;
    //   950: astore #55
    //   952: aload #55
    //   954: instanceof net/minecraft/world/level/block/state/properties/BooleanProperty
    //   957: ifeq -> 986
    //   960: aload #55
    //   962: checkcast net/minecraft/world/level/block/state/properties/BooleanProperty
    //   965: astore #54
    //   967: aload #8
    //   969: aload #54
    //   971: invokevirtual m_61143_ : (Lnet/minecraft/world/level/block/state/properties/Property;)Ljava/lang/Comparable;
    //   974: checkcast java/lang/Boolean
    //   977: invokevirtual booleanValue : ()Z
    //   980: ifeq -> 986
    //   983: iconst_1
    //   984: istore #11
    //   986: dload #43
    //   988: dconst_0
    //   989: dcmpl
    //   990: iflt -> 1004
    //   993: dload #43
    //   995: dload #21
    //   997: dcmpg
    //   998: ifge -> 1004
    //   1001: iconst_1
    //   1002: istore #11
    //   1004: aload #8
    //   1006: new net/minecraft/resources/ResourceLocation
    //   1009: dup
    //   1010: ldc_w 'jujutsucraft:barrier'
    //   1013: invokespecial <init> : (Ljava/lang/String;)V
    //   1016: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1019: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1022: ifeq -> 1048
    //   1025: iload #9
    //   1027: ifeq -> 1036
    //   1030: iconst_0
    //   1031: istore #11
    //   1033: goto -> 1048
    //   1036: dload #21
    //   1038: ldc2_w 1.5
    //   1041: dcmpl
    //   1042: iflt -> 1048
    //   1045: iconst_1
    //   1046: istore #11
    //   1048: iload #11
    //   1050: ifeq -> 2725
    //   1053: dload #23
    //   1055: dload #45
    //   1057: ldc2_w 0.5
    //   1060: dmul
    //   1061: dconst_1
    //   1062: invokestatic max : (DD)D
    //   1065: dload #45
    //   1067: ldc2_w 0.5
    //   1070: dmul
    //   1071: dconst_1
    //   1072: invokestatic max : (DD)D
    //   1075: dmul
    //   1076: dcmpg
    //   1077: ifgt -> 2725
    //   1080: dload #23
    //   1082: invokestatic sqrt : (D)D
    //   1085: dstore #23
    //   1087: dconst_0
    //   1088: dstore #25
    //   1090: aload_0
    //   1091: aload #49
    //   1093: invokevirtual m_122029_ : ()Lnet/minecraft/core/BlockPos;
    //   1096: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1101: invokevirtual m_60815_ : ()Z
    //   1104: ifne -> 1127
    //   1107: aload_0
    //   1108: aload #49
    //   1110: invokevirtual m_122029_ : ()Lnet/minecraft/core/BlockPos;
    //   1113: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1118: invokevirtual m_60819_ : ()Lnet/minecraft/world/level/material/FluidState;
    //   1121: invokevirtual m_76170_ : ()Z
    //   1124: ifeq -> 1135
    //   1127: dload #25
    //   1129: ldc2_w 2.0
    //   1132: dadd
    //   1133: dstore #25
    //   1135: aload_0
    //   1136: aload #49
    //   1138: invokevirtual m_122024_ : ()Lnet/minecraft/core/BlockPos;
    //   1141: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1146: invokevirtual m_60815_ : ()Z
    //   1149: ifne -> 1172
    //   1152: aload_0
    //   1153: aload #49
    //   1155: invokevirtual m_122024_ : ()Lnet/minecraft/core/BlockPos;
    //   1158: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1163: invokevirtual m_60819_ : ()Lnet/minecraft/world/level/material/FluidState;
    //   1166: invokevirtual m_76170_ : ()Z
    //   1169: ifeq -> 1180
    //   1172: dload #25
    //   1174: ldc2_w 2.0
    //   1177: dadd
    //   1178: dstore #25
    //   1180: aload_0
    //   1181: aload #49
    //   1183: invokevirtual m_122019_ : ()Lnet/minecraft/core/BlockPos;
    //   1186: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1191: invokevirtual m_60815_ : ()Z
    //   1194: ifne -> 1217
    //   1197: aload_0
    //   1198: aload #49
    //   1200: invokevirtual m_122019_ : ()Lnet/minecraft/core/BlockPos;
    //   1203: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1208: invokevirtual m_60819_ : ()Lnet/minecraft/world/level/material/FluidState;
    //   1211: invokevirtual m_76170_ : ()Z
    //   1214: ifeq -> 1225
    //   1217: dload #25
    //   1219: ldc2_w 2.0
    //   1222: dadd
    //   1223: dstore #25
    //   1225: aload_0
    //   1226: aload #49
    //   1228: invokevirtual m_122012_ : ()Lnet/minecraft/core/BlockPos;
    //   1231: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1236: invokevirtual m_60815_ : ()Z
    //   1239: ifne -> 1262
    //   1242: aload_0
    //   1243: aload #49
    //   1245: invokevirtual m_122012_ : ()Lnet/minecraft/core/BlockPos;
    //   1248: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1253: invokevirtual m_60819_ : ()Lnet/minecraft/world/level/material/FluidState;
    //   1256: invokevirtual m_76170_ : ()Z
    //   1259: ifeq -> 1270
    //   1262: dload #25
    //   1264: ldc2_w 2.0
    //   1267: dadd
    //   1268: dstore #25
    //   1270: aload #8
    //   1272: new net/minecraft/resources/ResourceLocation
    //   1275: dup
    //   1276: ldc_w 'jujutsucraft:barrier'
    //   1279: invokespecial <init> : (Ljava/lang/String;)V
    //   1282: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1285: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1288: ifne -> 1377
    //   1291: aload_0
    //   1292: aload #49
    //   1294: invokevirtual m_7494_ : ()Lnet/minecraft/core/BlockPos;
    //   1297: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1302: invokevirtual m_60815_ : ()Z
    //   1305: ifne -> 1328
    //   1308: aload_0
    //   1309: aload #49
    //   1311: invokevirtual m_7494_ : ()Lnet/minecraft/core/BlockPos;
    //   1314: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1319: invokevirtual m_60819_ : ()Lnet/minecraft/world/level/material/FluidState;
    //   1322: invokevirtual m_76170_ : ()Z
    //   1325: ifeq -> 1334
    //   1328: dload #25
    //   1330: dconst_1
    //   1331: dadd
    //   1332: dstore #25
    //   1334: aload_0
    //   1335: aload #49
    //   1337: invokevirtual m_7495_ : ()Lnet/minecraft/core/BlockPos;
    //   1340: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1345: invokevirtual m_60815_ : ()Z
    //   1348: ifne -> 1371
    //   1351: aload_0
    //   1352: aload #49
    //   1354: invokevirtual m_7495_ : ()Lnet/minecraft/core/BlockPos;
    //   1357: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1362: invokevirtual m_60819_ : ()Lnet/minecraft/world/level/material/FluidState;
    //   1365: invokevirtual m_76170_ : ()Z
    //   1368: ifeq -> 1377
    //   1371: dload #25
    //   1373: dconst_1
    //   1374: dadd
    //   1375: dstore #25
    //   1377: aload #8
    //   1379: invokevirtual m_60734_ : ()Lnet/minecraft/world/level/block/Block;
    //   1382: getstatic net/minecraft/world/level/block/Blocks.f_49990_ : Lnet/minecraft/world/level/block/Block;
    //   1385: if_acmpne -> 1523
    //   1388: dload #25
    //   1390: ldc2_w 10.0
    //   1393: dcmpg
    //   1394: ifge -> 1523
    //   1397: dload #29
    //   1399: dconst_0
    //   1400: dcmpl
    //   1401: iflt -> 1467
    //   1404: aload_0
    //   1405: dconst_1
    //   1406: ldc2_w 4.0
    //   1409: ldc2_w 10.0
    //   1412: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1415: ldc2_w 0.5
    //   1418: ldc2_w 5.0
    //   1421: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1424: dload #29
    //   1426: dmul
    //   1427: dload #27
    //   1429: dload #27
    //   1431: dload #27
    //   1433: dadd
    //   1434: dload_1
    //   1435: dsub
    //   1436: dload #35
    //   1438: dload #35
    //   1440: dload #35
    //   1442: dload_3
    //   1443: dsub
    //   1444: invokestatic abs : (D)D
    //   1447: dadd
    //   1448: dload #41
    //   1450: dload #41
    //   1452: dload #41
    //   1454: dadd
    //   1455: dload #5
    //   1457: dsub
    //   1458: ldc_w 'jujutsucraft:particle_water'
    //   1461: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1464: goto -> 1513
    //   1467: dload #29
    //   1469: dconst_0
    //   1470: dcmpg
    //   1471: ifge -> 1513
    //   1474: aload_0
    //   1475: dconst_1
    //   1476: ldc2_w 4.0
    //   1479: ldc2_w 10.0
    //   1482: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1485: ldc2_w 0.05
    //   1488: ldc2_w 0.5
    //   1491: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1494: dload #23
    //   1496: dmul
    //   1497: dload #27
    //   1499: dload_1
    //   1500: dload #35
    //   1502: dload_3
    //   1503: dload #41
    //   1505: dload #5
    //   1507: ldc_w 'jujutsucraft:particle_water'
    //   1510: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1513: dload #29
    //   1515: dconst_1
    //   1516: dcmpl
    //   1517: iflt -> 1523
    //   1520: iconst_1
    //   1521: istore #17
    //   1523: dload #25
    //   1525: ldc2_w 8.0
    //   1528: dcmpg
    //   1529: ifge -> 2725
    //   1532: aload #8
    //   1534: invokevirtual m_60734_ : ()Lnet/minecraft/world/level/block/Block;
    //   1537: instanceof net/minecraft/world/level/block/LiquidBlock
    //   1540: ifne -> 1590
    //   1543: aload #8
    //   1545: invokevirtual m_60734_ : ()Lnet/minecraft/world/level/block/Block;
    //   1548: invokevirtual m_49965_ : ()Lnet/minecraft/world/level/block/state/StateDefinition;
    //   1551: ldc_w 'waterlogged'
    //   1554: invokevirtual m_61081_ : (Ljava/lang/String;)Lnet/minecraft/world/level/block/state/properties/Property;
    //   1557: astore #55
    //   1559: aload #55
    //   1561: instanceof net/minecraft/world/level/block/state/properties/BooleanProperty
    //   1564: ifeq -> 1626
    //   1567: aload #55
    //   1569: checkcast net/minecraft/world/level/block/state/properties/BooleanProperty
    //   1572: astore #54
    //   1574: aload #8
    //   1576: aload #54
    //   1578: invokevirtual m_61143_ : (Lnet/minecraft/world/level/block/state/properties/Property;)Ljava/lang/Comparable;
    //   1581: checkcast java/lang/Boolean
    //   1584: invokevirtual booleanValue : ()Z
    //   1587: ifeq -> 1626
    //   1590: iload #14
    //   1592: ifeq -> 2725
    //   1595: aload_0
    //   1596: invokeinterface m_5776_ : ()Z
    //   1601: ifne -> 1620
    //   1604: aload_0
    //   1605: aload #49
    //   1607: getstatic net/minecraft/world/level/block/Blocks.f_50016_ : Lnet/minecraft/world/level/block/Block;
    //   1610: invokevirtual m_49966_ : ()Lnet/minecraft/world/level/block/state/BlockState;
    //   1613: iconst_3
    //   1614: invokeinterface m_7731_ : (Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;I)Z
    //   1619: pop
    //   1620: iconst_1
    //   1621: istore #17
    //   1623: goto -> 2725
    //   1626: aload #8
    //   1628: new net/minecraft/resources/ResourceLocation
    //   1631: dup
    //   1632: ldc_w 'minecraft:impermeable'
    //   1635: invokespecial <init> : (Ljava/lang/String;)V
    //   1638: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1641: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1644: ifne -> 1761
    //   1647: iload #10
    //   1649: ifeq -> 1761
    //   1652: dload #29
    //   1654: dconst_0
    //   1655: dcmpl
    //   1656: iflt -> 1717
    //   1659: aload_0
    //   1660: dconst_1
    //   1661: dconst_1
    //   1662: ldc2_w 10.0
    //   1665: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1668: ldc2_w 0.5
    //   1671: ldc2_w 5.0
    //   1674: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1677: dload #29
    //   1679: dmul
    //   1680: dload #27
    //   1682: dload #27
    //   1684: dload #27
    //   1686: dadd
    //   1687: dload_1
    //   1688: dsub
    //   1689: dload #35
    //   1691: dload #35
    //   1693: dload #35
    //   1695: dadd
    //   1696: dload_3
    //   1697: dsub
    //   1698: dload #41
    //   1700: dload #41
    //   1702: dload #41
    //   1704: dadd
    //   1705: dload #5
    //   1707: dsub
    //   1708: ldc_w 'jujutsucraft:particle_magma'
    //   1711: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1714: goto -> 1761
    //   1717: dload #29
    //   1719: dconst_0
    //   1720: dcmpg
    //   1721: ifge -> 1761
    //   1724: aload_0
    //   1725: dconst_1
    //   1726: dconst_1
    //   1727: ldc2_w 10.0
    //   1730: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1733: ldc2_w 0.2
    //   1736: ldc2_w 2.0
    //   1739: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1742: dload #23
    //   1744: dmul
    //   1745: dload #27
    //   1747: dload_1
    //   1748: dload #35
    //   1750: dload_3
    //   1751: dload #41
    //   1753: dload #5
    //   1755: ldc_w 'jujutsucraft:particle_magma'
    //   1758: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1761: aload #8
    //   1763: new net/minecraft/resources/ResourceLocation
    //   1766: dup
    //   1767: ldc_w 'minecraft:mineable/pickaxe'
    //   1770: invokespecial <init> : (Ljava/lang/String;)V
    //   1773: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1776: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1779: ifeq -> 1895
    //   1782: dload #29
    //   1784: dconst_0
    //   1785: dcmpl
    //   1786: iflt -> 1845
    //   1789: aload_0
    //   1790: dconst_1
    //   1791: dconst_1
    //   1792: ldc2_w 10.0
    //   1795: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1798: ldc2_w 0.1
    //   1801: dconst_1
    //   1802: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1805: dload #29
    //   1807: dmul
    //   1808: dload #27
    //   1810: dload #27
    //   1812: dload #27
    //   1814: dadd
    //   1815: dload_1
    //   1816: dsub
    //   1817: dload #35
    //   1819: dload #35
    //   1821: dload #35
    //   1823: dadd
    //   1824: dload_3
    //   1825: dsub
    //   1826: dload #41
    //   1828: dload #41
    //   1830: dload #41
    //   1832: dadd
    //   1833: dload #5
    //   1835: dsub
    //   1836: ldc_w 'jujutsucraft:particle_big_smoke'
    //   1839: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1842: goto -> 1889
    //   1845: dload #29
    //   1847: dconst_0
    //   1848: dcmpg
    //   1849: ifge -> 1889
    //   1852: aload_0
    //   1853: dconst_1
    //   1854: dconst_1
    //   1855: ldc2_w 10.0
    //   1858: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1861: ldc2_w 0.01
    //   1864: ldc2_w 0.1
    //   1867: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1870: dload #23
    //   1872: dmul
    //   1873: dload #27
    //   1875: dload_1
    //   1876: dload #35
    //   1878: dload_3
    //   1879: dload #41
    //   1881: dload #5
    //   1883: ldc_w 'jujutsucraft:particle_big_smoke'
    //   1886: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1889: iconst_1
    //   1890: istore #12
    //   1892: goto -> 2080
    //   1895: aload #8
    //   1897: new net/minecraft/resources/ResourceLocation
    //   1900: dup
    //   1901: ldc_w 'minecraft:mineable/axe'
    //   1904: invokespecial <init> : (Ljava/lang/String;)V
    //   1907: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1910: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1913: ifeq -> 1929
    //   1916: dload #43
    //   1918: dconst_0
    //   1919: dcmpl
    //   1920: ifle -> 1929
    //   1923: iconst_1
    //   1924: istore #13
    //   1926: goto -> 2080
    //   1929: aload #8
    //   1931: new net/minecraft/resources/ResourceLocation
    //   1934: dup
    //   1935: ldc_w 'minecraft:impermeable'
    //   1938: invokespecial <init> : (Ljava/lang/String;)V
    //   1941: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1944: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1947: ifne -> 1964
    //   1950: aload #8
    //   1952: invokevirtual m_60734_ : ()Lnet/minecraft/world/level/block/Block;
    //   1955: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModBlocks.JUJUTSU_BARRIER : Lnet/minecraftforge/registries/RegistryObject;
    //   1958: invokevirtual get : ()Ljava/lang/Object;
    //   1961: if_acmpne -> 2080
    //   1964: dload #29
    //   1966: dconst_0
    //   1967: dcmpl
    //   1968: iflt -> 2031
    //   1971: aload_0
    //   1972: dconst_1
    //   1973: ldc2_w 4.0
    //   1976: ldc2_w 10.0
    //   1979: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1982: ldc2_w 0.2
    //   1985: ldc2_w 2.0
    //   1988: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1991: dload #29
    //   1993: dmul
    //   1994: dload #27
    //   1996: dload #27
    //   1998: dload #27
    //   2000: dadd
    //   2001: dload_1
    //   2002: dsub
    //   2003: dload #35
    //   2005: dload #35
    //   2007: dload #35
    //   2009: dadd
    //   2010: dload_3
    //   2011: dsub
    //   2012: dload #41
    //   2014: dload #41
    //   2016: dload #41
    //   2018: dadd
    //   2019: dload #5
    //   2021: dsub
    //   2022: ldc_w 'jujutsucraft:particle_broken_glass_small'
    //   2025: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   2028: goto -> 2077
    //   2031: dload #29
    //   2033: dconst_0
    //   2034: dcmpg
    //   2035: ifge -> 2077
    //   2038: aload_0
    //   2039: dconst_1
    //   2040: ldc2_w 4.0
    //   2043: ldc2_w 10.0
    //   2046: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2049: ldc2_w 0.025
    //   2052: ldc2_w 0.25
    //   2055: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2058: dload #23
    //   2060: dmul
    //   2061: dload #27
    //   2063: dload_1
    //   2064: dload #35
    //   2066: dload_3
    //   2067: dload #41
    //   2069: dload #5
    //   2071: ldc_w 'jujutsucraft:particle_broken_glass_small'
    //   2074: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   2077: iconst_1
    //   2078: istore #15
    //   2080: aload #8
    //   2082: new net/minecraft/resources/ResourceLocation
    //   2085: dup
    //   2086: ldc_w 'jujutsucraft:barrier'
    //   2089: invokespecial <init> : (Ljava/lang/String;)V
    //   2092: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2095: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2098: ifeq -> 2258
    //   2101: aload_0
    //   2102: invokeinterface m_5776_ : ()Z
    //   2107: ifne -> 2283
    //   2110: aload_0
    //   2111: aload #49
    //   2113: invokeinterface m_7702_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/entity/BlockEntity;
    //   2118: astore #50
    //   2120: aload #50
    //   2122: ifnull -> 2139
    //   2125: aload #50
    //   2127: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2130: ldc_w 'old_block'
    //   2133: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   2136: goto -> 2141
    //   2139: ldc ''
    //   2141: astore #48
    //   2143: aload_0
    //   2144: aload #49
    //   2146: getstatic net/minecraftforge/registries/ForgeRegistries.BLOCKS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2149: new net/minecraft/resources/ResourceLocation
    //   2152: dup
    //   2153: ldc_w 'jujutsucraft:domain_hole'
    //   2156: invokespecial <init> : (Ljava/lang/String;)V
    //   2159: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2164: checkcast net/minecraft/world/level/block/Block
    //   2167: invokevirtual m_49966_ : ()Lnet/minecraft/world/level/block/state/BlockState;
    //   2170: iconst_3
    //   2171: invokeinterface m_7731_ : (Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;I)Z
    //   2176: pop
    //   2177: aload_0
    //   2178: aload #49
    //   2180: invokeinterface m_7702_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/entity/BlockEntity;
    //   2185: astore #55
    //   2187: aload #55
    //   2189: ifnull -> 2255
    //   2192: aload #55
    //   2194: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2197: ldc_w 'old_block'
    //   2200: aload #48
    //   2202: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   2205: aload #55
    //   2207: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2210: ldc_w 'old_barrier'
    //   2213: aload #8
    //   2215: invokestatic valueOf : (Ljava/lang/Object;)Ljava/lang/String;
    //   2218: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   2223: ldc_w '}'
    //   2226: ldc ''
    //   2228: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
    //   2231: ldc_w 'Block{'
    //   2234: ldc ''
    //   2236: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
    //   2239: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   2242: aload #55
    //   2244: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2247: ldc_w 'delay_time'
    //   2250: dload #23
    //   2252: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2255: goto -> 2283
    //   2258: aload_0
    //   2259: invokeinterface m_5776_ : ()Z
    //   2264: ifne -> 2283
    //   2267: aload_0
    //   2268: aload #49
    //   2270: getstatic net/minecraft/world/level/block/Blocks.f_50016_ : Lnet/minecraft/world/level/block/Block;
    //   2273: invokevirtual m_49966_ : ()Lnet/minecraft/world/level/block/state/BlockState;
    //   2276: iconst_3
    //   2277: invokeinterface m_7731_ : (Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;I)Z
    //   2282: pop
    //   2283: aload #7
    //   2285: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2288: ldc_w 'ExtinctionBlock'
    //   2291: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2294: ifne -> 2725
    //   2297: dconst_0
    //   2298: dstore #55
    //   2300: iload #10
    //   2302: ifeq -> 2329
    //   2305: invokestatic random : ()D
    //   2308: ldc2_w 0.1
    //   2311: dload #55
    //   2313: dadd
    //   2314: dcmpg
    //   2315: ifge -> 2329
    //   2318: getstatic net/minecraft/world/level/block/Blocks.f_50083_ : Lnet/minecraft/world/level/block/Block;
    //   2321: invokevirtual m_49966_ : ()Lnet/minecraft/world/level/block/state/BlockState;
    //   2324: astore #8
    //   2326: goto -> 2378
    //   2329: aload #8
    //   2331: new net/minecraft/resources/ResourceLocation
    //   2334: dup
    //   2335: ldc_w 'jujutsucraft:barrier'
    //   2338: invokespecial <init> : (Ljava/lang/String;)V
    //   2341: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2344: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2347: ifne -> 2370
    //   2350: invokestatic random : ()D
    //   2353: ldc2_w 0.1
    //   2356: dload #55
    //   2358: dadd
    //   2359: dcmpg
    //   2360: ifge -> 2370
    //   2363: aload #8
    //   2365: astore #8
    //   2367: goto -> 2378
    //   2370: getstatic net/minecraft/world/level/block/Blocks.f_50016_ : Lnet/minecraft/world/level/block/Block;
    //   2373: invokevirtual m_49966_ : ()Lnet/minecraft/world/level/block/state/BlockState;
    //   2376: astore #8
    //   2378: aload #8
    //   2380: invokevirtual m_60795_ : ()Z
    //   2383: ifne -> 2725
    //   2386: aload #8
    //   2388: new net/minecraft/resources/ResourceLocation
    //   2391: dup
    //   2392: ldc_w 'minecraft:impermeable'
    //   2395: invokespecial <init> : (Ljava/lang/String;)V
    //   2398: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2401: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2404: ifne -> 2725
    //   2407: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2410: ldc2_w 0.1
    //   2413: dconst_1
    //   2414: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2417: dload #29
    //   2419: dconst_1
    //   2420: dmul
    //   2421: ldc2_w 3.0
    //   2424: invokestatic min : (DD)D
    //   2427: dmul
    //   2428: dstore #31
    //   2430: aload_0
    //   2431: instanceof net/minecraft/server/level/ServerLevel
    //   2434: ifeq -> 2725
    //   2437: aload_0
    //   2438: checkcast net/minecraft/server/level/ServerLevel
    //   2441: astore #57
    //   2443: getstatic net/minecraft/world/entity/EntityType.f_20450_ : Lnet/minecraft/world/entity/EntityType;
    //   2446: aload #57
    //   2448: invokevirtual m_20615_ : (Lnet/minecraft/world/level/Level;)Lnet/minecraft/world/entity/Entity;
    //   2451: astore #58
    //   2453: aload #58
    //   2455: ifnull -> 2725
    //   2458: aload #58
    //   2460: new net/minecraft/nbt/CompoundTag
    //   2463: dup
    //   2464: invokespecial <init> : ()V
    //   2467: invokevirtual m_20240_ : (Lnet/minecraft/nbt/CompoundTag;)Lnet/minecraft/nbt/CompoundTag;
    //   2470: astore #59
    //   2472: aload #59
    //   2474: ldc_w 'BlockState'
    //   2477: aload #8
    //   2479: invokestatic m_129202_ : (Lnet/minecraft/world/level/block/state/BlockState;)Lnet/minecraft/nbt/CompoundTag;
    //   2482: invokevirtual m_128365_ : (Ljava/lang/String;Lnet/minecraft/nbt/Tag;)Lnet/minecraft/nbt/Tag;
    //   2485: pop
    //   2486: aload #58
    //   2488: aload #59
    //   2490: invokevirtual m_20258_ : (Lnet/minecraft/nbt/CompoundTag;)V
    //   2493: aload #58
    //   2495: dload #27
    //   2497: invokestatic round : (D)J
    //   2500: l2d
    //   2501: ldc2_w 0.5
    //   2504: dadd
    //   2505: dload #35
    //   2507: invokestatic round : (D)J
    //   2510: l2d
    //   2511: dload #41
    //   2513: invokestatic round : (D)J
    //   2516: l2d
    //   2517: ldc2_w 0.5
    //   2520: dadd
    //   2521: invokevirtual m_6034_ : (DDD)V
    //   2524: aload #58
    //   2526: astore #60
    //   2528: aload #60
    //   2530: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2533: invokevirtual m_5776_ : ()Z
    //   2536: ifne -> 2631
    //   2539: aload #60
    //   2541: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2544: ifnull -> 2631
    //   2547: aload #60
    //   2549: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2552: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2555: new net/minecraft/commands/CommandSourceStack
    //   2558: dup
    //   2559: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2562: aload #60
    //   2564: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2567: aload #60
    //   2569: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2572: aload #60
    //   2574: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2577: instanceof net/minecraft/server/level/ServerLevel
    //   2580: ifeq -> 2594
    //   2583: aload #60
    //   2585: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2588: checkcast net/minecraft/server/level/ServerLevel
    //   2591: goto -> 2595
    //   2594: aconst_null
    //   2595: iconst_4
    //   2596: aload #60
    //   2598: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2601: invokeinterface getString : ()Ljava/lang/String;
    //   2606: aload #60
    //   2608: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2611: aload #60
    //   2613: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2616: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2619: aload #60
    //   2621: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2624: ldc_w 'data merge entity @s {Time:560,DropItem:0b,HurtEntities:0b}'
    //   2627: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2630: pop
    //   2631: dload #23
    //   2633: dconst_0
    //   2634: dcmpl
    //   2635: ifeq -> 2717
    //   2638: aload #58
    //   2640: new net/minecraft/world/phys/Vec3
    //   2643: dup
    //   2644: dload #27
    //   2646: dload_1
    //   2647: dsub
    //   2648: dload #23
    //   2650: ddiv
    //   2651: dload #31
    //   2653: dmul
    //   2654: aload #7
    //   2656: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2659: ldc_w 'x_knockback'
    //   2662: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2665: dadd
    //   2666: dload #35
    //   2668: dload_3
    //   2669: dsub
    //   2670: dload #23
    //   2672: ddiv
    //   2673: dload #31
    //   2675: dmul
    //   2676: aload #7
    //   2678: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2681: ldc_w 'y_knockback'
    //   2684: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2687: dadd
    //   2688: dload #41
    //   2690: dload #5
    //   2692: dsub
    //   2693: dload #23
    //   2695: ddiv
    //   2696: dload #31
    //   2698: dmul
    //   2699: aload #7
    //   2701: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2704: ldc_w 'z_knockback'
    //   2707: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2710: dadd
    //   2711: invokespecial <init> : (DDD)V
    //   2714: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2717: aload #57
    //   2719: aload #58
    //   2721: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2724: pop
    //   2725: dload #41
    //   2727: dconst_1
    //   2728: dadd
    //   2729: dstore #41
    //   2731: iinc #53, 1
    //   2734: goto -> 797
    //   2737: dload #35
    //   2739: dconst_1
    //   2740: dadd
    //   2741: dstore #35
    //   2743: iinc #52, 1
    //   2746: goto -> 755
    //   2749: dload #27
    //   2751: dconst_1
    //   2752: dadd
    //   2753: dstore #27
    //   2755: iinc #51, 1
    //   2758: goto -> 714
    //   2761: aload #7
    //   2763: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2766: ldc_w 'noEffect'
    //   2769: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2772: ifne -> 3214
    //   2775: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2778: ldc2_w 0.9
    //   2781: ldc2_w 1.1
    //   2784: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2787: d2f
    //   2788: fstore #51
    //   2790: iload #12
    //   2792: ifeq -> 2896
    //   2795: aload_0
    //   2796: instanceof net/minecraft/world/level/Level
    //   2799: ifeq -> 2896
    //   2802: aload_0
    //   2803: checkcast net/minecraft/world/level/Level
    //   2806: astore #52
    //   2808: aload #52
    //   2810: invokevirtual m_5776_ : ()Z
    //   2813: ifne -> 2859
    //   2816: aload #52
    //   2818: aconst_null
    //   2819: dload_1
    //   2820: dload_3
    //   2821: dload #5
    //   2823: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2826: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2829: new net/minecraft/resources/ResourceLocation
    //   2832: dup
    //   2833: ldc_w 'jujutsucraft:stone_crash'
    //   2836: invokespecial <init> : (Ljava/lang/String;)V
    //   2839: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2844: checkcast net/minecraft/sounds/SoundEvent
    //   2847: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2850: fconst_1
    //   2851: fload #51
    //   2853: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2856: goto -> 2896
    //   2859: aload #52
    //   2861: dload_1
    //   2862: dload_3
    //   2863: dload #5
    //   2865: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2868: new net/minecraft/resources/ResourceLocation
    //   2871: dup
    //   2872: ldc_w 'jujutsucraft:stone_crash'
    //   2875: invokespecial <init> : (Ljava/lang/String;)V
    //   2878: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2883: checkcast net/minecraft/sounds/SoundEvent
    //   2886: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2889: fconst_1
    //   2890: fload #51
    //   2892: iconst_0
    //   2893: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2896: iload #13
    //   2898: ifeq -> 3002
    //   2901: aload_0
    //   2902: instanceof net/minecraft/world/level/Level
    //   2905: ifeq -> 3002
    //   2908: aload_0
    //   2909: checkcast net/minecraft/world/level/Level
    //   2912: astore #52
    //   2914: aload #52
    //   2916: invokevirtual m_5776_ : ()Z
    //   2919: ifne -> 2965
    //   2922: aload #52
    //   2924: aconst_null
    //   2925: dload_1
    //   2926: dload_3
    //   2927: dload #5
    //   2929: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2932: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2935: new net/minecraft/resources/ResourceLocation
    //   2938: dup
    //   2939: ldc_w 'entity.zombie.break_wooden_door'
    //   2942: invokespecial <init> : (Ljava/lang/String;)V
    //   2945: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2950: checkcast net/minecraft/sounds/SoundEvent
    //   2953: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2956: fconst_1
    //   2957: fload #51
    //   2959: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2962: goto -> 3002
    //   2965: aload #52
    //   2967: dload_1
    //   2968: dload_3
    //   2969: dload #5
    //   2971: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2974: new net/minecraft/resources/ResourceLocation
    //   2977: dup
    //   2978: ldc_w 'entity.zombie.break_wooden_door'
    //   2981: invokespecial <init> : (Ljava/lang/String;)V
    //   2984: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2989: checkcast net/minecraft/sounds/SoundEvent
    //   2992: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2995: fconst_1
    //   2996: fload #51
    //   2998: iconst_0
    //   2999: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3002: iload #15
    //   3004: ifeq -> 3108
    //   3007: aload_0
    //   3008: instanceof net/minecraft/world/level/Level
    //   3011: ifeq -> 3108
    //   3014: aload_0
    //   3015: checkcast net/minecraft/world/level/Level
    //   3018: astore #52
    //   3020: aload #52
    //   3022: invokevirtual m_5776_ : ()Z
    //   3025: ifne -> 3071
    //   3028: aload #52
    //   3030: aconst_null
    //   3031: dload_1
    //   3032: dload_3
    //   3033: dload #5
    //   3035: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3038: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3041: new net/minecraft/resources/ResourceLocation
    //   3044: dup
    //   3045: ldc_w 'jujutsucraft:glass_crash'
    //   3048: invokespecial <init> : (Ljava/lang/String;)V
    //   3051: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3056: checkcast net/minecraft/sounds/SoundEvent
    //   3059: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3062: fconst_1
    //   3063: fload #51
    //   3065: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3068: goto -> 3108
    //   3071: aload #52
    //   3073: dload_1
    //   3074: dload_3
    //   3075: dload #5
    //   3077: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3080: new net/minecraft/resources/ResourceLocation
    //   3083: dup
    //   3084: ldc_w 'jujutsucraft:glass_crash'
    //   3087: invokespecial <init> : (Ljava/lang/String;)V
    //   3090: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3095: checkcast net/minecraft/sounds/SoundEvent
    //   3098: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3101: fconst_1
    //   3102: fload #51
    //   3104: iconst_0
    //   3105: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3108: iload #17
    //   3110: ifeq -> 3214
    //   3113: aload_0
    //   3114: instanceof net/minecraft/world/level/Level
    //   3117: ifeq -> 3214
    //   3120: aload_0
    //   3121: checkcast net/minecraft/world/level/Level
    //   3124: astore #52
    //   3126: aload #52
    //   3128: invokevirtual m_5776_ : ()Z
    //   3131: ifne -> 3177
    //   3134: aload #52
    //   3136: aconst_null
    //   3137: dload_1
    //   3138: dload_3
    //   3139: dload #5
    //   3141: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3144: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3147: new net/minecraft/resources/ResourceLocation
    //   3150: dup
    //   3151: ldc_w 'jujutsucraft:water_splash'
    //   3154: invokespecial <init> : (Ljava/lang/String;)V
    //   3157: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3162: checkcast net/minecraft/sounds/SoundEvent
    //   3165: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3168: fconst_1
    //   3169: fload #51
    //   3171: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3174: goto -> 3214
    //   3177: aload #52
    //   3179: dload_1
    //   3180: dload_3
    //   3181: dload #5
    //   3183: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3186: new net/minecraft/resources/ResourceLocation
    //   3189: dup
    //   3190: ldc_w 'jujutsucraft:water_splash'
    //   3193: invokespecial <init> : (Ljava/lang/String;)V
    //   3196: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3201: checkcast net/minecraft/sounds/SoundEvent
    //   3204: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3207: fconst_1
    //   3208: fload #51
    //   3210: iconst_0
    //   3211: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3214: iload #16
    //   3216: ifeq -> 3249
    //   3219: aload_0
    //   3220: invokeinterface m_6106_ : ()Lnet/minecraft/world/level/storage/LevelData;
    //   3225: invokeinterface m_5470_ : ()Lnet/minecraft/world/level/GameRules;
    //   3230: getstatic net/minecraft/world/level/GameRules.f_46136_ : Lnet/minecraft/world/level/GameRules$Key;
    //   3233: invokevirtual m_46170_ : (Lnet/minecraft/world/level/GameRules$Key;)Lnet/minecraft/world/level/GameRules$Value;
    //   3236: checkcast net/minecraft/world/level/GameRules$BooleanValue
    //   3239: iconst_1
    //   3240: aload_0
    //   3241: invokeinterface m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3246: invokevirtual m_46246_ : (ZLnet/minecraft/server/MinecraftServer;)V
    //   3249: aload #7
    //   3251: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3254: ldc 'BlockRange'
    //   3256: dconst_0
    //   3257: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3260: aload #7
    //   3262: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3265: ldc 'BlockDamage'
    //   3267: dconst_0
    //   3268: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3271: aload #7
    //   3273: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3276: ldc 'effect'
    //   3278: dconst_0
    //   3279: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3282: aload #7
    //   3284: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3287: ldc 'noParticle'
    //   3289: iconst_0
    //   3290: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3293: aload #7
    //   3295: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3298: ldc_w 'noEffect'
    //   3301: iconst_0
    //   3302: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3305: aload #7
    //   3307: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3310: ldc_w 'ExtinctionBlock'
    //   3313: iconst_0
    //   3314: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3317: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #48	-> 0
    //   #49	-> 5
    //   #50	-> 6
    //   #51	-> 14
    //   #52	-> 17
    //   #53	-> 20
    //   #54	-> 23
    //   #55	-> 26
    //   #56	-> 29
    //   #57	-> 32
    //   #58	-> 35
    //   #59	-> 38
    //   #60	-> 41
    //   #61	-> 44
    //   #62	-> 47
    //   #63	-> 50
    //   #64	-> 53
    //   #65	-> 56
    //   #66	-> 59
    //   #67	-> 62
    //   #68	-> 65
    //   #69	-> 68
    //   #70	-> 71
    //   #71	-> 74
    //   #72	-> 77
    //   #73	-> 80
    //   #74	-> 83
    //   #75	-> 86
    //   #76	-> 90
    //   #77	-> 94
    //   #78	-> 114
    //   #79	-> 134
    //   #80	-> 137
    //   #82	-> 167
    //   #83	-> 170
    //   #84	-> 202
    //   #86	-> 205
    //   #87	-> 213
    //   #89	-> 216
    //   #90	-> 233
    //   #93	-> 236
    //   #94	-> 268
    //   #95	-> 326
    //   #97	-> 329
    //   #98	-> 334
    //   #99	-> 360
    //   #100	-> 376
    //   #103	-> 392
    //   #104	-> 400
    //   #106	-> 404
    //   #107	-> 436
    //   #108	-> 494
    //   #111	-> 497
    //   #112	-> 502
    //   #113	-> 526
    //   #115	-> 590
    //   #117	-> 593
    //   #118	-> 601
    //   #122	-> 604
    //   #123	-> 616
    //   #124	-> 628
    //   #125	-> 640
    //   #126	-> 663
    //   #129	-> 694
    //   #130	-> 711
    //   #131	-> 722
    //   #132	-> 728
    //   #133	-> 735
    //   #134	-> 752
    //   #135	-> 763
    //   #136	-> 769
    //   #137	-> 776
    //   #138	-> 794
    //   #139	-> 805
    //   #140	-> 816
    //   #141	-> 827
    //   #142	-> 837
    //   #143	-> 848
    //   #144	-> 855
    //   #145	-> 862
    //   #146	-> 872
    //   #147	-> 914
    //   #149	-> 922
    //   #150	-> 925
    //   #151	-> 983
    //   #153	-> 986
    //   #154	-> 1001
    //   #156	-> 1004
    //   #157	-> 1025
    //   #158	-> 1030
    //   #160	-> 1036
    //   #161	-> 1045
    //   #165	-> 1048
    //   #166	-> 1053
    //   #167	-> 1080
    //   #168	-> 1087
    //   #169	-> 1090
    //   #170	-> 1127
    //   #171	-> 1135
    //   #172	-> 1172
    //   #173	-> 1180
    //   #174	-> 1217
    //   #175	-> 1225
    //   #176	-> 1262
    //   #177	-> 1270
    //   #178	-> 1291
    //   #179	-> 1328
    //   #180	-> 1334
    //   #181	-> 1371
    //   #183	-> 1377
    //   #184	-> 1388
    //   #185	-> 1397
    //   #186	-> 1404
    //   #188	-> 1467
    //   #189	-> 1474
    //   #191	-> 1513
    //   #192	-> 1520
    //   #196	-> 1523
    //   #197	-> 1532
    //   #198	-> 1590
    //   #199	-> 1595
    //   #200	-> 1604
    //   #202	-> 1620
    //   #205	-> 1626
    //   #206	-> 1647
    //   #207	-> 1652
    //   #208	-> 1659
    //   #210	-> 1717
    //   #211	-> 1724
    //   #215	-> 1761
    //   #216	-> 1782
    //   #217	-> 1789
    //   #219	-> 1845
    //   #220	-> 1852
    //   #222	-> 1889
    //   #223	-> 1895
    //   #224	-> 1923
    //   #225	-> 1929
    //   #226	-> 1964
    //   #227	-> 1971
    //   #229	-> 2031
    //   #230	-> 2038
    //   #232	-> 2077
    //   #234	-> 2080
    //   #235	-> 2101
    //   #236	-> 2110
    //   #237	-> 2120
    //   #238	-> 2143
    //   #239	-> 2177
    //   #240	-> 2187
    //   #241	-> 2192
    //   #242	-> 2205
    //   #243	-> 2242
    //   #245	-> 2255
    //   #247	-> 2258
    //   #248	-> 2267
    //   #251	-> 2283
    //   #252	-> 2297
    //   #253	-> 2300
    //   #254	-> 2318
    //   #255	-> 2329
    //   #256	-> 2363
    //   #258	-> 2370
    //   #260	-> 2378
    //   #261	-> 2407
    //   #262	-> 2430
    //   #263	-> 2443
    //   #264	-> 2453
    //   #265	-> 2458
    //   #266	-> 2472
    //   #267	-> 2486
    //   #268	-> 2493
    //   #270	-> 2524
    //   #271	-> 2528
    //   #272	-> 2547
    //   #273	-> 2564
    //   #274	-> 2572
    //   #273	-> 2627
    //   #278	-> 2631
    //   #279	-> 2638
    //   #280	-> 2678
    //   #281	-> 2701
    //   #279	-> 2714
    //   #283	-> 2717
    //   #293	-> 2725
    //   #138	-> 2731
    //   #295	-> 2737
    //   #134	-> 2743
    //   #297	-> 2749
    //   #130	-> 2755
    //   #299	-> 2761
    //   #300	-> 2775
    //   #301	-> 2790
    //   #302	-> 2795
    //   #303	-> 2808
    //   #304	-> 2816
    //   #306	-> 2859
    //   #310	-> 2896
    //   #311	-> 2901
    //   #312	-> 2914
    //   #313	-> 2922
    //   #315	-> 2965
    //   #319	-> 3002
    //   #320	-> 3007
    //   #321	-> 3020
    //   #322	-> 3028
    //   #324	-> 3071
    //   #328	-> 3108
    //   #329	-> 3113
    //   #330	-> 3126
    //   #331	-> 3134
    //   #333	-> 3177
    //   #338	-> 3214
    //   #339	-> 3219
    //   #342	-> 3249
    //   #343	-> 3260
    //   #344	-> 3271
    //   #345	-> 3282
    //   #346	-> 3293
    //   #347	-> 3305
    //   #348	-> 3317
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   251	17	49	_livEnt9	Lnet/minecraft/world/entity/LivingEntity;
    //   283	37	50	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   419	17	49	_livEnt16	Lnet/minecraft/world/entity/LivingEntity;
    //   451	37	50	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   541	20	49	_datEntI	Lnet/mcreator/jujutsucraft/entity/ProjectileSlashEntity;
    //   967	16	54	_getbp33	Lnet/minecraft/world/level/block/state/properties/BooleanProperty;
    //   1574	16	54	_getbp39	Lnet/minecraft/world/level/block/state/properties/BooleanProperty;
    //   2187	68	55	newBe	Lnet/minecraft/world/level/block/entity/BlockEntity;
    //   2120	138	50	be	Lnet/minecraft/world/level/block/entity/BlockEntity;
    //   2528	103	60	_ent	Lnet/minecraft/world/entity/Entity;
    //   2472	253	59	_compoundTag	Lnet/minecraft/nbt/CompoundTag;
    //   2453	272	58	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   2443	282	57	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2300	425	55	spawnChance	D
    //   816	1921	49	currentPos	Lnet/minecraft/core/BlockPos;
    //   797	1940	53	index2	I
    //   755	1994	52	index1	I
    //   714	2047	51	index0	I
    //   2808	88	52	_level	Lnet/minecraft/world/level/Level;
    //   2914	88	52	_level	Lnet/minecraft/world/level/Level;
    //   3020	88	52	_level	Lnet/minecraft/world/level/Level;
    //   3126	88	52	_level	Lnet/minecraft/world/level/Level;
    //   2790	424	51	pitch	F
    //   0	3318	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3318	1	x	D
    //   0	3318	3	y	D
    //   0	3318	5	z	D
    //   0	3318	7	entity	Lnet/minecraft/world/entity/Entity;
    //   14	3304	8	block_a	Lnet/minecraft/world/level/block/state/BlockState;
    //   17	3301	9	insideBarrier	Z
    //   20	3298	10	type_flame	Z
    //   23	3295	11	logic_success	Z
    //   26	3292	12	rock	Z
    //   29	3289	13	wood	Z
    //   32	3286	14	logic_water	Z
    //   35	3283	15	glass	Z
    //   38	3280	16	logic_a	Z
    //   41	3277	17	water	Z
    //   44	3274	18	entity_a	Lnet/minecraft/world/entity/Entity;
    //   47	3271	19	x_dis	D
    //   50	3268	21	damage	D
    //   53	3265	23	distance	D
    //   56	3262	25	cnt_x	D
    //   59	3259	27	x_pos	D
    //   62	3256	29	knockback	D
    //   65	3253	31	speed	D
    //   68	3250	33	num1	D
    //   71	3247	35	y_pos	D
    //   74	3244	37	y_dis	D
    //   77	3241	39	z_dis	D
    //   80	3238	41	z_pos	D
    //   83	3235	43	hardness	D
    //   86	3232	45	RANGE	D
    //   90	3228	47	destroy_type	Ljava/lang/String;
    //   94	3224	48	old_block	Ljava/lang/String;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BlockDestroyAllDirectionProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */