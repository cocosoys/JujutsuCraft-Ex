package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AttackSpeedProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: dconst_0
    //   10: dstore #9
    //   12: dconst_0
    //   13: dstore #11
    //   15: dconst_0
    //   16: dstore #13
    //   18: dconst_0
    //   19: dstore #15
    //   21: dconst_0
    //   22: dstore #17
    //   24: dconst_0
    //   25: dstore #19
    //   27: dconst_0
    //   28: dstore #21
    //   30: dconst_0
    //   31: dstore #23
    //   33: dconst_0
    //   34: dstore #25
    //   36: dconst_0
    //   37: dstore #27
    //   39: dconst_0
    //   40: dstore #29
    //   42: dconst_0
    //   43: dstore #31
    //   45: dconst_0
    //   46: dstore #33
    //   48: dconst_0
    //   49: dstore #35
    //   51: dconst_0
    //   52: dstore #37
    //   54: dconst_0
    //   55: dstore #39
    //   57: aload #7
    //   59: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   62: ldc 'cnt2'
    //   64: aload #7
    //   66: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   69: ldc 'cnt2'
    //   71: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   74: dconst_1
    //   75: dadd
    //   76: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   79: aload #7
    //   81: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
    //   84: ifeq -> 113
    //   87: aload #7
    //   89: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   92: ldc 'cnt6'
    //   94: aload #7
    //   96: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   99: ldc 'cnt6'
    //   101: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   104: ldc2_w 2.5
    //   107: invokestatic max : (DD)D
    //   110: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   113: aload #7
    //   115: instanceof net/minecraft/world/entity/LivingEntity
    //   118: ifeq -> 136
    //   121: aload #7
    //   123: checkcast net/minecraft/world/entity/LivingEntity
    //   126: astore #41
    //   128: aload #41
    //   130: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   133: goto -> 139
    //   136: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   139: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   142: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SWORD_OPTION : Lnet/minecraftforge/registries/RegistryObject;
    //   145: invokevirtual get : ()Ljava/lang/Object;
    //   148: if_acmpeq -> 189
    //   151: aload #7
    //   153: instanceof net/minecraft/world/entity/LivingEntity
    //   156: ifeq -> 174
    //   159: aload #7
    //   161: checkcast net/minecraft/world/entity/LivingEntity
    //   164: astore #42
    //   166: aload #42
    //   168: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   171: goto -> 177
    //   174: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   177: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   180: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SWORD_OPTION : Lnet/minecraftforge/registries/RegistryObject;
    //   183: invokevirtual get : ()Ljava/lang/Object;
    //   186: if_acmpne -> 784
    //   189: aload #7
    //   191: invokevirtual m_146908_ : ()F
    //   194: ldc 90.0
    //   196: fadd
    //   197: f2d
    //   198: invokestatic toRadians : (D)D
    //   201: dstore #23
    //   203: aload #7
    //   205: invokevirtual m_146909_ : ()F
    //   208: f2d
    //   209: invokestatic toRadians : (D)D
    //   212: dstore #17
    //   214: aload #7
    //   216: invokevirtual m_20185_ : ()D
    //   219: dload #23
    //   221: invokestatic cos : (D)D
    //   224: dload #17
    //   226: invokestatic cos : (D)D
    //   229: dmul
    //   230: ldc2_w -1.0
    //   233: dmul
    //   234: aload #7
    //   236: invokevirtual m_20205_ : ()F
    //   239: f2d
    //   240: dmul
    //   241: dadd
    //   242: dstore #15
    //   244: aload #7
    //   246: invokevirtual m_20186_ : ()D
    //   249: aload #7
    //   251: invokevirtual m_20206_ : ()F
    //   254: f2d
    //   255: ldc2_w 0.75
    //   258: dmul
    //   259: dadd
    //   260: dload #17
    //   262: invokestatic sin : (D)D
    //   265: ldc2_w -1.0
    //   268: dmul
    //   269: ldc2_w -1.0
    //   272: dmul
    //   273: aload #7
    //   275: invokevirtual m_20205_ : ()F
    //   278: f2d
    //   279: dmul
    //   280: dadd
    //   281: dstore #19
    //   283: aload #7
    //   285: invokevirtual m_20189_ : ()D
    //   288: dload #23
    //   290: invokestatic sin : (D)D
    //   293: dload #17
    //   295: invokestatic cos : (D)D
    //   298: dmul
    //   299: ldc2_w -1.0
    //   302: dmul
    //   303: aload #7
    //   305: invokevirtual m_20205_ : ()F
    //   308: f2d
    //   309: dmul
    //   310: dadd
    //   311: dstore #21
    //   313: aload #7
    //   315: instanceof net/minecraft/world/entity/LivingEntity
    //   318: ifeq -> 336
    //   321: aload #7
    //   323: checkcast net/minecraft/world/entity/LivingEntity
    //   326: astore #43
    //   328: aload #43
    //   330: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   333: goto -> 339
    //   336: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   339: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   342: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SWORD_OPTION : Lnet/minecraftforge/registries/RegistryObject;
    //   345: invokevirtual get : ()Ljava/lang/Object;
    //   348: if_acmpne -> 425
    //   351: aload #7
    //   353: instanceof net/minecraft/world/entity/LivingEntity
    //   356: ifeq -> 374
    //   359: aload #7
    //   361: checkcast net/minecraft/world/entity/LivingEntity
    //   364: astore #45
    //   366: aload #45
    //   368: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   371: goto -> 377
    //   374: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   377: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   380: instanceof net/mcreator/jujutsucraft/item/SwordOptionItem
    //   383: ifeq -> 534
    //   386: aload #7
    //   388: instanceof net/minecraft/world/entity/LivingEntity
    //   391: ifeq -> 409
    //   394: aload #7
    //   396: checkcast net/minecraft/world/entity/LivingEntity
    //   399: astore #46
    //   401: aload #46
    //   403: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   406: goto -> 412
    //   409: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   412: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   415: ldc 'geckoAnim'
    //   417: ldc 'attack'
    //   419: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   422: goto -> 534
    //   425: aload #7
    //   427: instanceof net/minecraft/world/entity/LivingEntity
    //   430: ifeq -> 448
    //   433: aload #7
    //   435: checkcast net/minecraft/world/entity/LivingEntity
    //   438: astore #44
    //   440: aload #44
    //   442: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   445: goto -> 451
    //   448: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   451: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   454: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SWORD_OPTION : Lnet/minecraftforge/registries/RegistryObject;
    //   457: invokevirtual get : ()Ljava/lang/Object;
    //   460: if_acmpne -> 534
    //   463: aload #7
    //   465: instanceof net/minecraft/world/entity/LivingEntity
    //   468: ifeq -> 486
    //   471: aload #7
    //   473: checkcast net/minecraft/world/entity/LivingEntity
    //   476: astore #45
    //   478: aload #45
    //   480: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   483: goto -> 489
    //   486: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   489: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   492: instanceof net/mcreator/jujutsucraft/item/SwordOptionItem
    //   495: ifeq -> 534
    //   498: aload #7
    //   500: instanceof net/minecraft/world/entity/LivingEntity
    //   503: ifeq -> 521
    //   506: aload #7
    //   508: checkcast net/minecraft/world/entity/LivingEntity
    //   511: astore #46
    //   513: aload #46
    //   515: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   518: goto -> 524
    //   521: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   524: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   527: ldc 'geckoAnim'
    //   529: ldc 'attack'
    //   531: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   534: aload #7
    //   536: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   539: ldc 'cnt6'
    //   541: aload #7
    //   543: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   546: ldc 'cnt6'
    //   548: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   551: ldc2_w 2.5
    //   554: invokestatic max : (DD)D
    //   557: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   560: aload_0
    //   561: instanceof net/minecraft/server/level/ServerLevel
    //   564: ifeq -> 601
    //   567: aload_0
    //   568: checkcast net/minecraft/server/level/ServerLevel
    //   571: astore #43
    //   573: aload #43
    //   575: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   578: dload #15
    //   580: dload #19
    //   582: dload #21
    //   584: iconst_1
    //   585: ldc2_w 0.25
    //   588: ldc2_w 0.25
    //   591: ldc2_w 0.25
    //   594: ldc2_w 0.25
    //   597: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   600: pop
    //   601: aload_0
    //   602: instanceof net/minecraft/server/level/ServerLevel
    //   605: ifeq -> 642
    //   608: aload_0
    //   609: checkcast net/minecraft/server/level/ServerLevel
    //   612: astore #43
    //   614: aload #43
    //   616: getstatic net/minecraft/core/particles/ParticleTypes.f_123744_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   619: dload #15
    //   621: dload #19
    //   623: dload #21
    //   625: iconst_2
    //   626: ldc2_w 0.25
    //   629: ldc2_w 0.25
    //   632: ldc2_w 0.25
    //   635: ldc2_w 0.25
    //   638: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   641: pop
    //   642: aload_0
    //   643: instanceof net/minecraft/server/level/ServerLevel
    //   646: ifeq -> 683
    //   649: aload_0
    //   650: checkcast net/minecraft/server/level/ServerLevel
    //   653: astore #43
    //   655: aload #43
    //   657: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   660: dload #15
    //   662: dload #19
    //   664: dload #21
    //   666: iconst_2
    //   667: ldc2_w 0.25
    //   670: ldc2_w 0.25
    //   673: ldc2_w 0.25
    //   676: ldc2_w 0.25
    //   679: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   682: pop
    //   683: aload_0
    //   684: instanceof net/minecraft/world/level/Level
    //   687: ifeq -> 784
    //   690: aload_0
    //   691: checkcast net/minecraft/world/level/Level
    //   694: astore #43
    //   696: aload #43
    //   698: invokevirtual m_5776_ : ()Z
    //   701: ifne -> 747
    //   704: aload #43
    //   706: aconst_null
    //   707: dload_1
    //   708: dload_3
    //   709: dload #5
    //   711: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   714: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   717: new net/minecraft/resources/ResourceLocation
    //   720: dup
    //   721: ldc 'block.end_gateway.spawn'
    //   723: invokespecial <init> : (Ljava/lang/String;)V
    //   726: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   731: checkcast net/minecraft/sounds/SoundEvent
    //   734: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   737: ldc 0.5
    //   739: ldc 0.5
    //   741: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   744: goto -> 784
    //   747: aload #43
    //   749: dload_1
    //   750: dload_3
    //   751: dload #5
    //   753: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   756: new net/minecraft/resources/ResourceLocation
    //   759: dup
    //   760: ldc 'block.end_gateway.spawn'
    //   762: invokespecial <init> : (Ljava/lang/String;)V
    //   765: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   770: checkcast net/minecraft/sounds/SoundEvent
    //   773: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   776: ldc 0.5
    //   778: ldc 0.5
    //   780: iconst_0
    //   781: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   784: aload #7
    //   786: instanceof net/minecraft/world/entity/Mob
    //   789: ifeq -> 807
    //   792: aload #7
    //   794: checkcast net/minecraft/world/entity/Mob
    //   797: astore #41
    //   799: aload #41
    //   801: invokevirtual m_21573_ : ()Lnet/minecraft/world/entity/ai/navigation/PathNavigation;
    //   804: invokevirtual m_26573_ : ()V
    //   807: aload #7
    //   809: instanceof net/minecraft/world/entity/LivingEntity
    //   812: ifeq -> 847
    //   815: aload #7
    //   817: checkcast net/minecraft/world/entity/LivingEntity
    //   820: astore #41
    //   822: aload #41
    //   824: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   827: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   830: ifeq -> 847
    //   833: aload #41
    //   835: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   838: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   841: invokevirtual m_19564_ : ()I
    //   844: goto -> 848
    //   847: iconst_0
    //   848: bipush #50
    //   850: invokestatic min : (II)I
    //   853: i2d
    //   854: dstore #29
    //   856: aload #7
    //   858: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   861: dconst_1
    //   862: dload #29
    //   864: ldc2_w 0.025
    //   867: dmul
    //   868: dadd
    //   869: dmul
    //   870: dstore #13
    //   872: dconst_1
    //   873: aload #7
    //   875: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   878: ldc 'cnt6'
    //   880: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   883: ldc2_w 0.1
    //   886: dmul
    //   887: dadd
    //   888: dstore #9
    //   890: aload #7
    //   892: invokevirtual m_20185_ : ()D
    //   895: dstore #15
    //   897: aload #7
    //   899: invokevirtual m_20186_ : ()D
    //   902: aload #7
    //   904: invokevirtual m_20206_ : ()F
    //   907: f2d
    //   908: ldc2_w 0.5
    //   911: dmul
    //   912: dadd
    //   913: dstore #19
    //   915: aload #7
    //   917: invokevirtual m_20189_ : ()D
    //   920: dstore #21
    //   922: aload #7
    //   924: fconst_0
    //   925: putfield f_19789_ : F
    //   928: aload #7
    //   930: instanceof net/minecraft/world/entity/Mob
    //   933: ifeq -> 951
    //   936: aload #7
    //   938: checkcast net/minecraft/world/entity/Mob
    //   941: astore #41
    //   943: aload #41
    //   945: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   948: goto -> 952
    //   951: aconst_null
    //   952: instanceof net/minecraft/world/entity/LivingEntity
    //   955: ifeq -> 1087
    //   958: aload #7
    //   960: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   963: ldc_w 'cnt7'
    //   966: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   969: dconst_1
    //   970: dcmpl
    //   971: ifle -> 1087
    //   974: aload #7
    //   976: astore #42
    //   978: aload #42
    //   980: aload #7
    //   982: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   985: ldc_w 'yaw'
    //   988: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   991: d2f
    //   992: invokevirtual m_146922_ : (F)V
    //   995: aload #42
    //   997: aload #7
    //   999: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1002: ldc_w 'pitch'
    //   1005: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1008: d2f
    //   1009: invokevirtual m_146926_ : (F)V
    //   1012: aload #42
    //   1014: aload #42
    //   1016: invokevirtual m_146908_ : ()F
    //   1019: invokevirtual m_5618_ : (F)V
    //   1022: aload #42
    //   1024: aload #42
    //   1026: invokevirtual m_146908_ : ()F
    //   1029: invokevirtual m_5616_ : (F)V
    //   1032: aload #42
    //   1034: aload #42
    //   1036: invokevirtual m_146908_ : ()F
    //   1039: putfield f_19859_ : F
    //   1042: aload #42
    //   1044: aload #42
    //   1046: invokevirtual m_146909_ : ()F
    //   1049: putfield f_19860_ : F
    //   1052: aload #42
    //   1054: instanceof net/minecraft/world/entity/LivingEntity
    //   1057: ifeq -> 1087
    //   1060: aload #42
    //   1062: checkcast net/minecraft/world/entity/LivingEntity
    //   1065: astore #43
    //   1067: aload #43
    //   1069: aload #43
    //   1071: invokevirtual m_146908_ : ()F
    //   1074: putfield f_20884_ : F
    //   1077: aload #43
    //   1079: aload #43
    //   1081: invokevirtual m_146908_ : ()F
    //   1084: putfield f_20886_ : F
    //   1087: aload #7
    //   1089: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1092: ldc_w 'cnt1'
    //   1095: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1098: dconst_0
    //   1099: dcmpl
    //   1100: ifne -> 2978
    //   1103: aload #7
    //   1105: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1108: ldc_w 'cnt7'
    //   1111: aload #7
    //   1113: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1116: ldc_w 'cnt7'
    //   1119: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1122: dconst_1
    //   1123: dadd
    //   1124: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1127: aload #7
    //   1129: instanceof net/minecraft/world/entity/Mob
    //   1132: ifeq -> 1150
    //   1135: aload #7
    //   1137: checkcast net/minecraft/world/entity/Mob
    //   1140: astore #41
    //   1142: aload #41
    //   1144: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1147: goto -> 1151
    //   1150: aconst_null
    //   1151: instanceof net/minecraft/world/entity/LivingEntity
    //   1154: ifeq -> 1330
    //   1157: aload #7
    //   1159: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1162: ldc_w 'cnt7'
    //   1165: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1168: ldc2_w 20.0
    //   1171: drem
    //   1172: dconst_1
    //   1173: dcmpl
    //   1174: ifne -> 1330
    //   1177: aload #7
    //   1179: instanceof net/minecraft/world/entity/Mob
    //   1182: ifeq -> 1200
    //   1185: aload #7
    //   1187: checkcast net/minecraft/world/entity/Mob
    //   1190: astore #42
    //   1192: aload #42
    //   1194: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1197: goto -> 1201
    //   1200: aconst_null
    //   1201: invokevirtual m_20185_ : ()D
    //   1204: aload #7
    //   1206: instanceof net/minecraft/world/entity/Mob
    //   1209: ifeq -> 1227
    //   1212: aload #7
    //   1214: checkcast net/minecraft/world/entity/Mob
    //   1217: astore #43
    //   1219: aload #43
    //   1221: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1224: goto -> 1228
    //   1227: aconst_null
    //   1228: invokevirtual m_20186_ : ()D
    //   1231: aload #7
    //   1233: instanceof net/minecraft/world/entity/Mob
    //   1236: ifeq -> 1254
    //   1239: aload #7
    //   1241: checkcast net/minecraft/world/entity/Mob
    //   1244: astore #42
    //   1246: aload #42
    //   1248: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1251: goto -> 1255
    //   1254: aconst_null
    //   1255: invokevirtual m_20206_ : ()F
    //   1258: f2d
    //   1259: ldc2_w 0.5
    //   1262: dmul
    //   1263: dadd
    //   1264: aload #7
    //   1266: instanceof net/minecraft/world/entity/Mob
    //   1269: ifeq -> 1287
    //   1272: aload #7
    //   1274: checkcast net/minecraft/world/entity/Mob
    //   1277: astore #42
    //   1279: aload #42
    //   1281: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1284: goto -> 1288
    //   1287: aconst_null
    //   1288: invokevirtual m_20189_ : ()D
    //   1291: aload #7
    //   1293: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1296: aload #7
    //   1298: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1301: ldc_w 'yaw'
    //   1304: aload #7
    //   1306: invokevirtual m_146908_ : ()F
    //   1309: f2d
    //   1310: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1313: aload #7
    //   1315: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1318: ldc_w 'pitch'
    //   1321: aload #7
    //   1323: invokevirtual m_146909_ : ()F
    //   1326: f2d
    //   1327: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1330: aload #7
    //   1332: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1335: ldc_w 'cnt3'
    //   1338: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1341: dconst_0
    //   1342: dcmpl
    //   1343: ifne -> 2148
    //   1346: aload #7
    //   1348: instanceof net/minecraft/world/entity/LivingEntity
    //   1351: ifeq -> 1393
    //   1354: aload #7
    //   1356: checkcast net/minecraft/world/entity/LivingEntity
    //   1359: astore #41
    //   1361: aload #41
    //   1363: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1366: invokevirtual m_5776_ : ()Z
    //   1369: ifne -> 1393
    //   1372: aload #41
    //   1374: new net/minecraft/world/effect/MobEffectInstance
    //   1377: dup
    //   1378: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1381: bipush #10
    //   1383: iconst_4
    //   1384: iconst_0
    //   1385: iconst_0
    //   1386: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1389: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1392: pop
    //   1393: aload #7
    //   1395: instanceof net/minecraft/world/entity/LivingEntity
    //   1398: ifeq -> 1456
    //   1401: aload #7
    //   1403: checkcast net/minecraft/world/entity/LivingEntity
    //   1406: astore #41
    //   1408: aload #41
    //   1410: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1413: invokevirtual m_5776_ : ()Z
    //   1416: ifne -> 1456
    //   1419: aload #41
    //   1421: new net/minecraft/world/effect/MobEffectInstance
    //   1424: dup
    //   1425: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1428: invokevirtual get : ()Ljava/lang/Object;
    //   1431: checkcast net/minecraft/world/effect/MobEffect
    //   1434: aload #7
    //   1436: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1439: ldc_w 'COOLDOWN_TICKS'
    //   1442: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1445: d2i
    //   1446: iconst_0
    //   1447: iconst_0
    //   1448: iconst_0
    //   1449: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1452: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1455: pop
    //   1456: aload #7
    //   1458: instanceof net/minecraft/world/entity/Mob
    //   1461: ifeq -> 1479
    //   1464: aload #7
    //   1466: checkcast net/minecraft/world/entity/Mob
    //   1469: astore #41
    //   1471: aload #41
    //   1473: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1476: goto -> 1480
    //   1479: aconst_null
    //   1480: instanceof net/minecraft/world/entity/LivingEntity
    //   1483: ifeq -> 1498
    //   1486: aload #7
    //   1488: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1491: ldc_w 'PRESS_Z'
    //   1494: iconst_0
    //   1495: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1498: aload #7
    //   1500: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1503: ldc 'cnt2'
    //   1505: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1508: ldc2_w 9.0
    //   1511: dcmpl
    //   1512: iflt -> 1750
    //   1515: aload #7
    //   1517: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1520: ldc 'cnt2'
    //   1522: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1525: ldc2_w 10.0
    //   1528: dcmpg
    //   1529: ifgt -> 1750
    //   1532: aload #7
    //   1534: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1537: ldc_w 'PRESS_Z'
    //   1540: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1543: ifeq -> 1572
    //   1546: aload #7
    //   1548: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1551: ldc 'cnt2'
    //   1553: aload #7
    //   1555: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1558: ldc 'cnt2'
    //   1560: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1563: ldc2_w 9.0
    //   1566: invokestatic min : (DD)D
    //   1569: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1572: aload #7
    //   1574: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1577: ldc 'cnt6'
    //   1579: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1582: ldc2_w 5.0
    //   1585: dcmpl
    //   1586: ifle -> 1652
    //   1589: aload #7
    //   1591: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1594: ldc 'cnt6'
    //   1596: ldc2_w 5.0
    //   1599: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1602: aload_0
    //   1603: instanceof net/minecraft/world/level/Level
    //   1606: ifeq -> 1649
    //   1609: aload_0
    //   1610: checkcast net/minecraft/world/level/Level
    //   1613: astore #41
    //   1615: aload #41
    //   1617: invokevirtual m_5776_ : ()Z
    //   1620: ifne -> 1649
    //   1623: aload #41
    //   1625: aconst_null
    //   1626: dload_1
    //   1627: dload_3
    //   1628: aload #7
    //   1630: invokevirtual m_20206_ : ()F
    //   1633: f2d
    //   1634: ldc2_w 0.5
    //   1637: dmul
    //   1638: dadd
    //   1639: dload #5
    //   1641: fconst_0
    //   1642: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1645: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1648: pop
    //   1649: goto -> 1750
    //   1652: aload #7
    //   1654: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1657: ldc 'cnt6'
    //   1659: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1662: ldc2_w 5.0
    //   1665: dcmpl
    //   1666: ifne -> 1685
    //   1669: aload #7
    //   1671: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1674: ldc 'cnt6'
    //   1676: ldc2_w 5.0
    //   1679: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1682: goto -> 1750
    //   1685: aload #7
    //   1687: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1690: ldc 'cnt6'
    //   1692: aload #7
    //   1694: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1697: ldc 'cnt6'
    //   1699: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1702: ldc2_w 0.125
    //   1705: dadd
    //   1706: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1709: aload #7
    //   1711: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1714: ldc 'cnt6'
    //   1716: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1719: ldc2_w 5.0
    //   1722: dcmpl
    //   1723: ifne -> 1750
    //   1726: aload #7
    //   1728: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1731: ldc 'cnt6'
    //   1733: aload #7
    //   1735: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1738: ldc 'cnt6'
    //   1740: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1743: ldc2_w 0.01
    //   1746: dadd
    //   1747: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1750: aload #7
    //   1752: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1755: ldc 'cnt6'
    //   1757: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1760: ldc2_w 5.0
    //   1763: dcmpl
    //   1764: iflt -> 1779
    //   1767: aload_0
    //   1768: aload #7
    //   1770: ldc2_w 10.0
    //   1773: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   1776: goto -> 1786
    //   1779: aload_0
    //   1780: aload #7
    //   1782: dconst_0
    //   1783: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   1786: aload #7
    //   1788: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1791: ldc 'cnt2'
    //   1793: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1796: ldc2_w 10.0
    //   1799: dcmpl
    //   1800: iflt -> 2978
    //   1803: aload #7
    //   1805: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1808: ldc_w 'PRESS_Z'
    //   1811: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1814: ifne -> 2978
    //   1817: aload_0
    //   1818: aload #7
    //   1820: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   1823: ifeq -> 2978
    //   1826: aload #7
    //   1828: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1831: ldc 'cnt2'
    //   1833: dconst_0
    //   1834: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1837: aload #7
    //   1839: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1842: ldc_w 'cnt3'
    //   1845: dconst_1
    //   1846: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1849: aload #7
    //   1851: instanceof net/minecraft/world/entity/LivingEntity
    //   1854: ifeq -> 1873
    //   1857: aload #7
    //   1859: checkcast net/minecraft/world/entity/LivingEntity
    //   1862: astore #41
    //   1864: aload #41
    //   1866: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1869: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1872: pop
    //   1873: aload #7
    //   1875: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1878: ldc_w 'x_power'
    //   1881: aload #7
    //   1883: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1886: getfield f_82479_ : D
    //   1889: ldc2_w 3.0
    //   1892: dmul
    //   1893: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1896: aload #7
    //   1898: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1901: ldc_w 'y_power'
    //   1904: aload #7
    //   1906: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1909: getfield f_82480_ : D
    //   1912: ldc2_w 3.0
    //   1915: dmul
    //   1916: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1919: aload #7
    //   1921: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1924: ldc_w 'z_power'
    //   1927: aload #7
    //   1929: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1932: getfield f_82481_ : D
    //   1935: ldc2_w 3.0
    //   1938: dmul
    //   1939: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1942: aload_0
    //   1943: instanceof net/minecraft/server/level/ServerLevel
    //   1946: ifeq -> 2004
    //   1949: aload_0
    //   1950: checkcast net/minecraft/server/level/ServerLevel
    //   1953: astore #41
    //   1955: aload #41
    //   1957: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1960: aload #7
    //   1962: invokevirtual m_20185_ : ()D
    //   1965: aload #7
    //   1967: invokevirtual m_20186_ : ()D
    //   1970: aload #7
    //   1972: invokevirtual m_20189_ : ()D
    //   1975: ldc2_w 10.0
    //   1978: dload #13
    //   1980: dmul
    //   1981: d2i
    //   1982: dload #13
    //   1984: ldc2_w 0.25
    //   1987: dmul
    //   1988: ldc2_w 0.1
    //   1991: dload #13
    //   1993: ldc2_w 0.25
    //   1996: dmul
    //   1997: ldc2_w 0.5
    //   2000: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2003: pop
    //   2004: aload #7
    //   2006: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
    //   2009: ifeq -> 2031
    //   2012: aload #7
    //   2014: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
    //   2017: ifeq -> 2978
    //   2020: aload #7
    //   2022: ldc_w 'form_attack_speed2'
    //   2025: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   2028: goto -> 2978
    //   2031: aload #7
    //   2033: instanceof net/minecraft/world/entity/LivingEntity
    //   2036: ifeq -> 2086
    //   2039: aload #7
    //   2041: checkcast net/minecraft/world/entity/LivingEntity
    //   2044: astore #41
    //   2046: aload #41
    //   2048: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2051: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2054: invokevirtual get : ()Ljava/lang/Object;
    //   2057: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2060: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2063: ifeq -> 2086
    //   2066: aload #41
    //   2068: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2071: invokevirtual get : ()Ljava/lang/Object;
    //   2074: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2077: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2080: ldc2_w 3.0
    //   2083: invokevirtual m_22100_ : (D)V
    //   2086: aload #7
    //   2088: instanceof net/minecraft/world/entity/LivingEntity
    //   2091: ifeq -> 2139
    //   2094: aload #7
    //   2096: checkcast net/minecraft/world/entity/LivingEntity
    //   2099: astore #41
    //   2101: aload #41
    //   2103: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2106: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2109: invokevirtual get : ()Ljava/lang/Object;
    //   2112: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2115: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2118: ifeq -> 2139
    //   2121: aload #41
    //   2123: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2126: invokevirtual get : ()Ljava/lang/Object;
    //   2129: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2132: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2135: dconst_0
    //   2136: invokevirtual m_22100_ : (D)V
    //   2139: aload_0
    //   2140: aload #7
    //   2142: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2145: goto -> 2978
    //   2148: aload #7
    //   2150: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
    //   2153: ifne -> 2208
    //   2156: aload #7
    //   2158: instanceof net/minecraft/world/entity/LivingEntity
    //   2161: ifeq -> 2208
    //   2164: aload #7
    //   2166: checkcast net/minecraft/world/entity/LivingEntity
    //   2169: astore #41
    //   2171: aload #41
    //   2173: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2176: invokevirtual m_5776_ : ()Z
    //   2179: ifne -> 2208
    //   2182: aload #41
    //   2184: new net/minecraft/world/effect/MobEffectInstance
    //   2187: dup
    //   2188: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.HIGH_SPEED : Lnet/minecraftforge/registries/RegistryObject;
    //   2191: invokevirtual get : ()Ljava/lang/Object;
    //   2194: checkcast net/minecraft/world/effect/MobEffect
    //   2197: iconst_5
    //   2198: iconst_0
    //   2199: iconst_0
    //   2200: iconst_0
    //   2201: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2204: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2207: pop
    //   2208: aload #7
    //   2210: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2213: ldc_w 'x_power'
    //   2216: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2219: ldc2_w 2.0
    //   2222: dmul
    //   2223: dstore #39
    //   2225: aload #7
    //   2227: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2230: ldc_w 'y_power'
    //   2233: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2236: ldc2_w 2.0
    //   2239: dmul
    //   2240: dstore #35
    //   2242: aload #7
    //   2244: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2247: ldc_w 'z_power'
    //   2250: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2253: ldc2_w 2.0
    //   2256: dmul
    //   2257: dstore #37
    //   2259: aload #7
    //   2261: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2264: ldc 'cnt2'
    //   2266: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2269: dconst_1
    //   2270: dcmpl
    //   2271: ifne -> 2288
    //   2274: aload #7
    //   2276: dload #39
    //   2278: dload #35
    //   2280: dload #37
    //   2282: invokestatic execute : (Lnet/minecraft/world/entity/Entity;DDD)V
    //   2285: goto -> 2306
    //   2288: aload #7
    //   2290: new net/minecraft/world/phys/Vec3
    //   2293: dup
    //   2294: dload #39
    //   2296: dload #35
    //   2298: dload #37
    //   2300: invokespecial <init> : (DDD)V
    //   2303: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2306: aload_0
    //   2307: aload #7
    //   2309: invokevirtual m_20185_ : ()D
    //   2312: aload #7
    //   2314: invokevirtual m_20186_ : ()D
    //   2317: aload #7
    //   2319: invokevirtual m_20189_ : ()D
    //   2322: aload #7
    //   2324: dload #39
    //   2326: dload #35
    //   2328: dload #37
    //   2330: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;DDD)V
    //   2333: dload #39
    //   2335: dload #39
    //   2337: dmul
    //   2338: dload #35
    //   2340: dload #35
    //   2342: dmul
    //   2343: dadd
    //   2344: dload #37
    //   2346: dload #37
    //   2348: dmul
    //   2349: dadd
    //   2350: invokestatic sqrt : (D)D
    //   2353: dstore #25
    //   2355: dload #25
    //   2357: dconst_0
    //   2358: dcmpl
    //   2359: ifeq -> 2383
    //   2362: dload #39
    //   2364: dload #25
    //   2366: ddiv
    //   2367: dstore #39
    //   2369: dload #35
    //   2371: dload #25
    //   2373: ddiv
    //   2374: dstore #35
    //   2376: dload #37
    //   2378: dload #25
    //   2380: ddiv
    //   2381: dstore #37
    //   2383: aload #7
    //   2385: invokevirtual m_20185_ : ()D
    //   2388: dstore #15
    //   2390: aload #7
    //   2392: invokevirtual m_20186_ : ()D
    //   2395: dstore #19
    //   2397: aload #7
    //   2399: invokevirtual m_20189_ : ()D
    //   2402: dstore #21
    //   2404: iconst_0
    //   2405: istore #41
    //   2407: iload #41
    //   2409: dload #25
    //   2411: dconst_1
    //   2412: invokestatic max : (DD)D
    //   2415: d2i
    //   2416: if_icmpge -> 2656
    //   2419: aload #7
    //   2421: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2424: ldc_w 'Range'
    //   2427: ldc2_w 4.0
    //   2430: dload #13
    //   2432: dmul
    //   2433: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2436: iload #8
    //   2438: ifne -> 2621
    //   2441: new net/minecraft/world/phys/Vec3
    //   2444: dup
    //   2445: dload #15
    //   2447: dload #19
    //   2449: aload #7
    //   2451: invokevirtual m_20206_ : ()F
    //   2454: f2d
    //   2455: ldc2_w 0.5
    //   2458: dmul
    //   2459: dadd
    //   2460: dload #21
    //   2462: invokespecial <init> : (DDD)V
    //   2465: astore #42
    //   2467: aload_0
    //   2468: ldc net/minecraft/world/entity/Entity
    //   2470: new net/minecraft/world/phys/AABB
    //   2473: dup
    //   2474: aload #42
    //   2476: aload #42
    //   2478: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   2481: aload #7
    //   2483: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2486: ldc_w 'Range'
    //   2489: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2492: ldc2_w 2.0
    //   2495: ddiv
    //   2496: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   2499: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   2504: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   2509: astore #43
    //   2511: aload #43
    //   2513: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2518: astore #44
    //   2520: aload #44
    //   2522: invokeinterface hasNext : ()Z
    //   2527: ifeq -> 2621
    //   2530: aload #44
    //   2532: invokeinterface next : ()Ljava/lang/Object;
    //   2537: checkcast net/minecraft/world/entity/Entity
    //   2540: astore #45
    //   2542: aload #7
    //   2544: aload #45
    //   2546: if_acmpeq -> 2618
    //   2549: aload #45
    //   2551: instanceof net/minecraft/world/entity/LivingEntity
    //   2554: ifeq -> 2618
    //   2557: aload #45
    //   2559: invokevirtual m_6084_ : ()Z
    //   2562: ifeq -> 2618
    //   2565: aload #45
    //   2567: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   2570: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   2573: new net/minecraft/resources/ResourceLocation
    //   2576: dup
    //   2577: ldc_w 'forge:ranged_ammo'
    //   2580: invokespecial <init> : (Ljava/lang/String;)V
    //   2583: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2586: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2589: ifne -> 2618
    //   2592: aload_0
    //   2593: aload #7
    //   2595: aload #45
    //   2597: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   2600: ifeq -> 2618
    //   2603: iconst_1
    //   2604: istore #8
    //   2606: aload #7
    //   2608: aload #45
    //   2610: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)D
    //   2613: dstore #27
    //   2615: goto -> 2621
    //   2618: goto -> 2520
    //   2621: iload #8
    //   2623: ifeq -> 2629
    //   2626: goto -> 2656
    //   2629: dload #15
    //   2631: dload #39
    //   2633: dadd
    //   2634: dstore #15
    //   2636: dload #19
    //   2638: dload #35
    //   2640: dadd
    //   2641: dstore #19
    //   2643: dload #21
    //   2645: dload #37
    //   2647: dadd
    //   2648: dstore #21
    //   2650: iinc #41, 1
    //   2653: goto -> 2407
    //   2656: aload #7
    //   2658: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2661: ldc 'attack'
    //   2663: iconst_1
    //   2664: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2667: iload #8
    //   2669: ifeq -> 2905
    //   2672: dload #27
    //   2674: invokestatic round : (D)J
    //   2677: lconst_1
    //   2678: lcmp
    //   2679: iflt -> 2902
    //   2682: aload #7
    //   2684: invokevirtual m_20185_ : ()D
    //   2687: dstore #15
    //   2689: aload #7
    //   2691: invokevirtual m_20186_ : ()D
    //   2694: dstore #19
    //   2696: aload #7
    //   2698: invokevirtual m_20189_ : ()D
    //   2701: dstore #21
    //   2703: iconst_0
    //   2704: istore #41
    //   2706: iload #41
    //   2708: dload #27
    //   2710: invokestatic round : (D)J
    //   2713: l2i
    //   2714: if_icmpge -> 2848
    //   2717: iconst_1
    //   2718: istore #8
    //   2720: aload_0
    //   2721: dload #15
    //   2723: dload #39
    //   2725: dadd
    //   2726: dload #19
    //   2728: dload #21
    //   2730: aload #7
    //   2732: invokevirtual m_20206_ : ()F
    //   2735: f2d
    //   2736: aload #7
    //   2738: invokevirtual m_20205_ : ()F
    //   2741: f2d
    //   2742: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2745: ifne -> 2758
    //   2748: iconst_0
    //   2749: istore #8
    //   2751: dload #15
    //   2753: dload #39
    //   2755: dadd
    //   2756: dstore #15
    //   2758: aload_0
    //   2759: dload #15
    //   2761: dload #19
    //   2763: dload #35
    //   2765: dadd
    //   2766: dload #21
    //   2768: aload #7
    //   2770: invokevirtual m_20206_ : ()F
    //   2773: f2d
    //   2774: aload #7
    //   2776: invokevirtual m_20205_ : ()F
    //   2779: f2d
    //   2780: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2783: ifne -> 2796
    //   2786: iconst_0
    //   2787: istore #8
    //   2789: dload #19
    //   2791: dload #35
    //   2793: dadd
    //   2794: dstore #19
    //   2796: aload_0
    //   2797: dload #15
    //   2799: dload #19
    //   2801: dload #21
    //   2803: dload #37
    //   2805: dadd
    //   2806: aload #7
    //   2808: invokevirtual m_20206_ : ()F
    //   2811: f2d
    //   2812: aload #7
    //   2814: invokevirtual m_20205_ : ()F
    //   2817: f2d
    //   2818: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2821: ifne -> 2834
    //   2824: iconst_0
    //   2825: istore #8
    //   2827: dload #21
    //   2829: dload #37
    //   2831: dadd
    //   2832: dstore #21
    //   2834: iload #8
    //   2836: ifeq -> 2842
    //   2839: goto -> 2848
    //   2842: iinc #41, 1
    //   2845: goto -> 2706
    //   2848: aload #7
    //   2850: astore #41
    //   2852: aload #41
    //   2854: dload #15
    //   2856: dload #19
    //   2858: dload #21
    //   2860: invokevirtual m_6021_ : (DDD)V
    //   2863: aload #41
    //   2865: instanceof net/minecraft/server/level/ServerPlayer
    //   2868: ifeq -> 2902
    //   2871: aload #41
    //   2873: checkcast net/minecraft/server/level/ServerPlayer
    //   2876: astore #42
    //   2878: aload #42
    //   2880: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2883: dload #15
    //   2885: dload #19
    //   2887: dload #21
    //   2889: aload #41
    //   2891: invokevirtual m_146908_ : ()F
    //   2894: aload #41
    //   2896: invokevirtual m_146909_ : ()F
    //   2899: invokevirtual m_9774_ : (DDDFF)V
    //   2902: iconst_1
    //   2903: istore #8
    //   2905: iload #8
    //   2907: ifne -> 2927
    //   2910: aload #7
    //   2912: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2915: ldc 'cnt2'
    //   2917: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2920: ldc2_w 6.0
    //   2923: dcmpl
    //   2924: ifle -> 2978
    //   2927: aload #7
    //   2929: new net/minecraft/world/phys/Vec3
    //   2932: dup
    //   2933: dconst_0
    //   2934: dconst_0
    //   2935: dconst_0
    //   2936: invokespecial <init> : (DDD)V
    //   2939: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2942: aload #7
    //   2944: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2947: ldc_w 'cnt1'
    //   2950: ldc2_w 8.0
    //   2953: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2956: aload #7
    //   2958: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2961: ldc 'cnt6'
    //   2963: aload #7
    //   2965: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2968: ldc 'cnt6'
    //   2970: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2973: dconst_1
    //   2974: dadd
    //   2975: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2978: aload #7
    //   2980: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2983: ldc_w 'cnt1'
    //   2986: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2989: dconst_0
    //   2990: dcmpl
    //   2991: ifeq -> 3366
    //   2994: aload #7
    //   2996: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2999: ldc_w 'cnt1'
    //   3002: aload #7
    //   3004: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3007: ldc_w 'cnt1'
    //   3010: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3013: dconst_1
    //   3014: dadd
    //   3015: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3018: aload #7
    //   3020: instanceof net/minecraft/world/entity/LivingEntity
    //   3023: ifeq -> 3065
    //   3026: aload #7
    //   3028: checkcast net/minecraft/world/entity/LivingEntity
    //   3031: astore #41
    //   3033: aload #41
    //   3035: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3038: invokevirtual m_5776_ : ()Z
    //   3041: ifne -> 3065
    //   3044: aload #41
    //   3046: new net/minecraft/world/effect/MobEffectInstance
    //   3049: dup
    //   3050: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   3053: iconst_2
    //   3054: bipush #9
    //   3056: iconst_0
    //   3057: iconst_0
    //   3058: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   3061: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   3064: pop
    //   3065: aload #7
    //   3067: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3070: ldc_w 'cnt1'
    //   3073: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3076: dstore #33
    //   3078: aload #7
    //   3080: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3083: ldc 'cnt2'
    //   3085: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3088: dstore #31
    //   3090: aload #7
    //   3092: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3095: ldc_w 'cnt1'
    //   3098: aload #7
    //   3100: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3103: ldc_w 'cnt1'
    //   3106: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3109: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3112: aload #7
    //   3114: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3117: ldc 'cnt2'
    //   3119: dconst_0
    //   3120: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3123: dload #33
    //   3125: ldc2_w 9.0
    //   3128: dcmpl
    //   3129: ifne -> 3156
    //   3132: aload #7
    //   3134: instanceof net/minecraft/world/entity/LivingEntity
    //   3137: ifeq -> 3156
    //   3140: aload #7
    //   3142: checkcast net/minecraft/world/entity/LivingEntity
    //   3145: astore #41
    //   3147: aload #41
    //   3149: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   3152: iconst_1
    //   3153: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   3156: aload #7
    //   3158: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3161: ldc_w 'cnt1'
    //   3164: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3167: ldc2_w 9.0
    //   3170: dcmpl
    //   3171: ifne -> 3311
    //   3174: aload #7
    //   3176: instanceof net/minecraft/world/entity/LivingEntity
    //   3179: ifeq -> 3227
    //   3182: aload #7
    //   3184: checkcast net/minecraft/world/entity/LivingEntity
    //   3187: astore #41
    //   3189: aload #41
    //   3191: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3194: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   3197: invokevirtual get : ()Ljava/lang/Object;
    //   3200: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3203: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3206: ifeq -> 3227
    //   3209: aload #41
    //   3211: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   3214: invokevirtual get : ()Ljava/lang/Object;
    //   3217: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3220: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3223: dconst_1
    //   3224: invokevirtual m_22100_ : (D)V
    //   3227: aload #7
    //   3229: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   3232: ifeq -> 3248
    //   3235: aload_0
    //   3236: dload_1
    //   3237: dload_3
    //   3238: dload #5
    //   3240: aload #7
    //   3242: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3245: goto -> 3258
    //   3248: aload_0
    //   3249: dload_1
    //   3250: dload_3
    //   3251: dload #5
    //   3253: aload #7
    //   3255: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3258: aload #7
    //   3260: instanceof net/minecraft/world/entity/LivingEntity
    //   3263: ifeq -> 3311
    //   3266: aload #7
    //   3268: checkcast net/minecraft/world/entity/LivingEntity
    //   3271: astore #41
    //   3273: aload #41
    //   3275: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3278: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   3281: invokevirtual get : ()Ljava/lang/Object;
    //   3284: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3287: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3290: ifeq -> 3311
    //   3293: aload #41
    //   3295: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   3298: invokevirtual get : ()Ljava/lang/Object;
    //   3301: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3304: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3307: dconst_0
    //   3308: invokevirtual m_22100_ : (D)V
    //   3311: aload #7
    //   3313: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3316: ldc_w 'cnt1'
    //   3319: dload #33
    //   3321: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3324: aload #7
    //   3326: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3329: ldc 'cnt2'
    //   3331: dload #31
    //   3333: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3336: aload #7
    //   3338: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3341: ldc_w 'cnt1'
    //   3344: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3347: ldc2_w 20.0
    //   3350: dcmpl
    //   3351: ifle -> 3366
    //   3354: aload #7
    //   3356: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3359: ldc_w 'skill'
    //   3362: dconst_0
    //   3363: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3366: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #35	-> 0
    //   #36	-> 5
    //   #37	-> 6
    //   #38	-> 9
    //   #39	-> 12
    //   #40	-> 15
    //   #41	-> 18
    //   #42	-> 21
    //   #43	-> 24
    //   #44	-> 27
    //   #45	-> 30
    //   #46	-> 33
    //   #47	-> 36
    //   #48	-> 39
    //   #49	-> 42
    //   #50	-> 45
    //   #51	-> 48
    //   #52	-> 51
    //   #53	-> 54
    //   #54	-> 57
    //   #55	-> 79
    //   #56	-> 87
    //   #58	-> 113
    //   #59	-> 151
    //   #60	-> 189
    //   #61	-> 203
    //   #62	-> 214
    //   #63	-> 244
    //   #64	-> 283
    //   #65	-> 313
    //   #66	-> 351
    //   #67	-> 386
    //   #68	-> 425
    //   #69	-> 463
    //   #70	-> 498
    //   #72	-> 534
    //   #73	-> 560
    //   #74	-> 573
    //   #75	-> 601
    //   #76	-> 614
    //   #77	-> 642
    //   #78	-> 655
    //   #79	-> 683
    //   #80	-> 696
    //   #81	-> 704
    //   #83	-> 747
    //   #87	-> 784
    //   #88	-> 799
    //   #89	-> 807
    //   #90	-> 856
    //   #91	-> 872
    //   #92	-> 890
    //   #93	-> 897
    //   #94	-> 915
    //   #95	-> 922
    //   #96	-> 928
    //   #97	-> 958
    //   #99	-> 974
    //   #100	-> 978
    //   #101	-> 995
    //   #102	-> 1012
    //   #103	-> 1022
    //   #104	-> 1032
    //   #105	-> 1042
    //   #106	-> 1052
    //   #107	-> 1067
    //   #108	-> 1077
    //   #113	-> 1087
    //   #114	-> 1103
    //   #115	-> 1127
    //   #116	-> 1157
    //   #117	-> 1177
    //   #118	-> 1204
    //   #119	-> 1264
    //   #117	-> 1293
    //   #120	-> 1296
    //   #121	-> 1313
    //   #124	-> 1330
    //   #125	-> 1346
    //   #126	-> 1372
    //   #127	-> 1393
    //   #128	-> 1419
    //   #129	-> 1456
    //   #130	-> 1486
    //   #132	-> 1498
    //   #133	-> 1532
    //   #134	-> 1546
    //   #136	-> 1572
    //   #137	-> 1589
    //   #138	-> 1602
    //   #139	-> 1623
    //   #140	-> 1652
    //   #141	-> 1669
    //   #143	-> 1685
    //   #144	-> 1709
    //   #145	-> 1726
    //   #149	-> 1750
    //   #150	-> 1767
    //   #152	-> 1779
    //   #154	-> 1786
    //   #155	-> 1803
    //   #156	-> 1817
    //   #157	-> 1826
    //   #158	-> 1837
    //   #159	-> 1849
    //   #160	-> 1864
    //   #161	-> 1873
    //   #162	-> 1896
    //   #163	-> 1919
    //   #164	-> 1942
    //   #165	-> 1955
    //   #166	-> 2004
    //   #167	-> 2012
    //   #168	-> 2020
    //   #171	-> 2031
    //   #172	-> 2066
    //   #173	-> 2086
    //   #174	-> 2121
    //   #175	-> 2139
    //   #181	-> 2148
    //   #182	-> 2156
    //   #183	-> 2182
    //   #185	-> 2208
    //   #186	-> 2225
    //   #187	-> 2242
    //   #188	-> 2259
    //   #189	-> 2274
    //   #191	-> 2288
    //   #193	-> 2306
    //   #194	-> 2333
    //   #195	-> 2355
    //   #196	-> 2362
    //   #197	-> 2369
    //   #198	-> 2376
    //   #200	-> 2383
    //   #201	-> 2390
    //   #202	-> 2397
    //   #203	-> 2404
    //   #204	-> 2419
    //   #205	-> 2436
    //   #207	-> 2441
    //   #208	-> 2467
    //   #209	-> 2511
    //   #210	-> 2542
    //   #211	-> 2549
    //   #212	-> 2557
    //   #213	-> 2592
    //   #214	-> 2603
    //   #215	-> 2606
    //   #216	-> 2615
    //   #221	-> 2618
    //   #224	-> 2621
    //   #225	-> 2626
    //   #227	-> 2629
    //   #228	-> 2636
    //   #229	-> 2643
    //   #203	-> 2650
    //   #231	-> 2656
    //   #232	-> 2667
    //   #233	-> 2672
    //   #234	-> 2682
    //   #235	-> 2689
    //   #236	-> 2696
    //   #237	-> 2703
    //   #238	-> 2717
    //   #239	-> 2720
    //   #240	-> 2748
    //   #241	-> 2751
    //   #243	-> 2758
    //   #244	-> 2786
    //   #245	-> 2789
    //   #247	-> 2796
    //   #248	-> 2824
    //   #249	-> 2827
    //   #251	-> 2834
    //   #252	-> 2839
    //   #237	-> 2842
    //   #256	-> 2848
    //   #257	-> 2852
    //   #258	-> 2863
    //   #259	-> 2878
    //   #262	-> 2902
    //   #264	-> 2905
    //   #265	-> 2927
    //   #266	-> 2942
    //   #267	-> 2956
    //   #271	-> 2978
    //   #272	-> 2994
    //   #273	-> 3018
    //   #274	-> 3044
    //   #275	-> 3065
    //   #276	-> 3078
    //   #277	-> 3090
    //   #278	-> 3112
    //   #279	-> 3123
    //   #280	-> 3132
    //   #281	-> 3147
    //   #283	-> 3156
    //   #284	-> 3174
    //   #285	-> 3209
    //   #286	-> 3227
    //   #287	-> 3235
    //   #289	-> 3248
    //   #291	-> 3258
    //   #292	-> 3293
    //   #294	-> 3311
    //   #295	-> 3324
    //   #296	-> 3336
    //   #297	-> 3354
    //   #300	-> 3366
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   128	8	41	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   166	8	42	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   328	8	43	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   366	8	45	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   401	8	46	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   440	8	44	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   478	8	45	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   513	8	46	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   573	28	43	_level	Lnet/minecraft/server/level/ServerLevel;
    //   614	28	43	_level	Lnet/minecraft/server/level/ServerLevel;
    //   655	28	43	_level	Lnet/minecraft/server/level/ServerLevel;
    //   696	88	43	_level	Lnet/minecraft/world/level/Level;
    //   799	8	41	_entity	Lnet/minecraft/world/entity/Mob;
    //   822	25	41	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   943	8	41	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1067	20	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   978	109	42	_ent	Lnet/minecraft/world/entity/Entity;
    //   1142	8	41	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1192	8	42	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1219	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1246	8	42	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1279	8	42	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1361	32	41	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1408	48	41	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1471	8	41	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1615	34	41	_level	Lnet/minecraft/world/level/Level;
    //   1864	9	41	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1955	49	41	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2046	40	41	_livingEntity105	Lnet/minecraft/world/entity/LivingEntity;
    //   2101	38	41	_livingEntity106	Lnet/minecraft/world/entity/LivingEntity;
    //   2171	37	41	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2542	76	45	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   2467	154	42	_center	Lnet/minecraft/world/phys/Vec3;
    //   2511	110	43	_entfound	Ljava/util/List;
    //   2407	249	41	index0	I
    //   2706	142	41	index1	I
    //   2878	24	42	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2852	50	41	_ent	Lnet/minecraft/world/entity/Entity;
    //   3033	32	41	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3147	9	41	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3189	38	41	_livingEntity155	Lnet/minecraft/world/entity/LivingEntity;
    //   3273	38	41	_livingEntity156	Lnet/minecraft/world/entity/LivingEntity;
    //   0	3367	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3367	1	x	D
    //   0	3367	3	y	D
    //   0	3367	5	z	D
    //   0	3367	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	3358	8	logic_a	Z
    //   12	3355	9	CNT6	D
    //   15	3352	11	rad_now	D
    //   18	3349	13	range	D
    //   21	3346	15	x_pos	D
    //   24	3343	17	pitch	D
    //   27	3340	19	y_pos	D
    //   30	3337	21	z_pos	D
    //   33	3334	23	yaw	D
    //   36	3331	25	dis	D
    //   39	3328	27	distance	D
    //   42	3325	29	strength	D
    //   45	3322	31	old_cnt2	D
    //   48	3319	33	old_cnt1	D
    //   51	3316	35	y_power	D
    //   54	3313	37	z_power	D
    //   57	3310	39	x_power	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   2511	110	43	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackSpeedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */