package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueExplodeProcedure {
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
    //   27: dconst_0
    //   28: dstore #22
    //   30: dconst_0
    //   31: dstore #24
    //   33: dconst_0
    //   34: dstore #26
    //   36: dconst_0
    //   37: dstore #28
    //   39: dconst_0
    //   40: dstore #30
    //   42: dconst_0
    //   43: dstore #32
    //   45: aload #7
    //   47: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   50: dstore #20
    //   52: aload #7
    //   54: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   57: ldc 'cnt1'
    //   59: aload #7
    //   61: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   64: ldc 'cnt1'
    //   66: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   69: dconst_1
    //   70: dadd
    //   71: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   74: aload #7
    //   76: instanceof net/minecraft/world/entity/Mob
    //   79: ifeq -> 97
    //   82: aload #7
    //   84: checkcast net/minecraft/world/entity/Mob
    //   87: astore #34
    //   89: aload #34
    //   91: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   94: goto -> 98
    //   97: aconst_null
    //   98: instanceof net/minecraft/world/entity/LivingEntity
    //   101: ifeq -> 346
    //   104: aload #7
    //   106: instanceof net/minecraft/world/entity/Mob
    //   109: ifeq -> 127
    //   112: aload #7
    //   114: checkcast net/minecraft/world/entity/Mob
    //   117: astore #35
    //   119: aload #35
    //   121: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   124: goto -> 128
    //   127: aconst_null
    //   128: invokevirtual m_20185_ : ()D
    //   131: dstore #10
    //   133: aload #7
    //   135: instanceof net/minecraft/world/entity/Mob
    //   138: ifeq -> 156
    //   141: aload #7
    //   143: checkcast net/minecraft/world/entity/Mob
    //   146: astore #36
    //   148: aload #36
    //   150: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   153: goto -> 157
    //   156: aconst_null
    //   157: invokevirtual m_20186_ : ()D
    //   160: aload #7
    //   162: instanceof net/minecraft/world/entity/Mob
    //   165: ifeq -> 183
    //   168: aload #7
    //   170: checkcast net/minecraft/world/entity/Mob
    //   173: astore #35
    //   175: aload #35
    //   177: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   180: goto -> 184
    //   183: aconst_null
    //   184: invokevirtual m_20206_ : ()F
    //   187: f2d
    //   188: ldc2_w 0.5
    //   191: dmul
    //   192: dadd
    //   193: dstore #12
    //   195: aload #7
    //   197: instanceof net/minecraft/world/entity/Mob
    //   200: ifeq -> 218
    //   203: aload #7
    //   205: checkcast net/minecraft/world/entity/Mob
    //   208: astore #35
    //   210: aload #35
    //   212: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   215: goto -> 219
    //   218: aconst_null
    //   219: invokevirtual m_20189_ : ()D
    //   222: dstore #8
    //   224: dload #10
    //   226: dload #12
    //   228: dload #8
    //   230: aload #7
    //   232: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   235: aload #7
    //   237: astore #35
    //   239: aload #35
    //   241: aload #7
    //   243: invokevirtual m_146908_ : ()F
    //   246: invokevirtual m_146922_ : (F)V
    //   249: aload #35
    //   251: aload #7
    //   253: invokevirtual m_146909_ : ()F
    //   256: fconst_0
    //   257: invokestatic max : (FF)F
    //   260: f2d
    //   261: ldc2_w 22.5
    //   264: invokestatic min : (DD)D
    //   267: d2f
    //   268: invokevirtual m_146926_ : (F)V
    //   271: aload #35
    //   273: aload #35
    //   275: invokevirtual m_146908_ : ()F
    //   278: invokevirtual m_5618_ : (F)V
    //   281: aload #35
    //   283: aload #35
    //   285: invokevirtual m_146908_ : ()F
    //   288: invokevirtual m_5616_ : (F)V
    //   291: aload #35
    //   293: aload #35
    //   295: invokevirtual m_146908_ : ()F
    //   298: putfield f_19859_ : F
    //   301: aload #35
    //   303: aload #35
    //   305: invokevirtual m_146909_ : ()F
    //   308: putfield f_19860_ : F
    //   311: aload #35
    //   313: instanceof net/minecraft/world/entity/LivingEntity
    //   316: ifeq -> 346
    //   319: aload #35
    //   321: checkcast net/minecraft/world/entity/LivingEntity
    //   324: astore #36
    //   326: aload #36
    //   328: aload #36
    //   330: invokevirtual m_146908_ : ()F
    //   333: putfield f_20884_ : F
    //   336: aload #36
    //   338: aload #36
    //   340: invokevirtual m_146908_ : ()F
    //   343: putfield f_20886_ : F
    //   346: dconst_1
    //   347: aload #7
    //   349: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   352: ldc 'cnt6'
    //   354: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   357: ldc2_w 0.1
    //   360: dmul
    //   361: dadd
    //   362: dstore #16
    //   364: aload #7
    //   366: invokevirtual m_146908_ : ()F
    //   369: ldc 90.0
    //   371: fadd
    //   372: f2d
    //   373: invokestatic toRadians : (D)D
    //   376: dstore #24
    //   378: aload #7
    //   380: invokevirtual m_146909_ : ()F
    //   383: f2d
    //   384: invokestatic toRadians : (D)D
    //   387: dstore #22
    //   389: ldc2_w 0.5
    //   392: aload #7
    //   394: invokevirtual m_20205_ : ()F
    //   397: f2d
    //   398: dmul
    //   399: dstore #14
    //   401: aload #7
    //   403: invokevirtual m_20185_ : ()D
    //   406: dload #24
    //   408: invokestatic cos : (D)D
    //   411: dload #22
    //   413: invokestatic cos : (D)D
    //   416: dmul
    //   417: dload #14
    //   419: dmul
    //   420: dadd
    //   421: dstore #10
    //   423: aload #7
    //   425: invokevirtual m_20186_ : ()D
    //   428: aload #7
    //   430: invokevirtual m_20206_ : ()F
    //   433: f2d
    //   434: ldc2_w 0.6
    //   437: dmul
    //   438: dadd
    //   439: dload #22
    //   441: invokestatic sin : (D)D
    //   444: ldc2_w -1.0
    //   447: dmul
    //   448: dload #14
    //   450: dmul
    //   451: dadd
    //   452: dstore #12
    //   454: aload #7
    //   456: invokevirtual m_20189_ : ()D
    //   459: dload #24
    //   461: invokestatic sin : (D)D
    //   464: dload #22
    //   466: invokestatic cos : (D)D
    //   469: dmul
    //   470: dload #14
    //   472: dmul
    //   473: dadd
    //   474: dstore #8
    //   476: aload #7
    //   478: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   481: ldc 'cnt1'
    //   483: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   486: ldc2_w 10.0
    //   489: dcmpg
    //   490: ifge -> 1606
    //   493: aload #7
    //   495: instanceof net/minecraft/world/entity/LivingEntity
    //   498: ifeq -> 555
    //   501: aload #7
    //   503: checkcast net/minecraft/world/entity/LivingEntity
    //   506: astore #34
    //   508: aload #34
    //   510: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   513: invokevirtual m_5776_ : ()Z
    //   516: ifne -> 555
    //   519: aload #34
    //   521: new net/minecraft/world/effect/MobEffectInstance
    //   524: dup
    //   525: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   528: invokevirtual get : ()Ljava/lang/Object;
    //   531: checkcast net/minecraft/world/effect/MobEffect
    //   534: aload #7
    //   536: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   539: ldc 'COOLDOWN_TICKS'
    //   541: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   544: d2i
    //   545: iconst_0
    //   546: iconst_0
    //   547: iconst_0
    //   548: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   551: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   554: pop
    //   555: aload #7
    //   557: instanceof net/minecraft/world/entity/LivingEntity
    //   560: ifeq -> 603
    //   563: aload #7
    //   565: checkcast net/minecraft/world/entity/LivingEntity
    //   568: astore #34
    //   570: aload #34
    //   572: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   575: invokevirtual m_5776_ : ()Z
    //   578: ifne -> 603
    //   581: aload #34
    //   583: new net/minecraft/world/effect/MobEffectInstance
    //   586: dup
    //   587: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   590: bipush #20
    //   592: bipush #6
    //   594: iconst_0
    //   595: iconst_0
    //   596: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   599: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   602: pop
    //   603: aload #7
    //   605: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   608: ldc 'x_pos'
    //   610: dload #10
    //   612: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   615: aload #7
    //   617: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   620: ldc 'y_pos'
    //   622: dload #12
    //   624: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   627: aload #7
    //   629: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   632: ldc 'z_pos'
    //   634: dload #8
    //   636: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   639: aload #7
    //   641: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   644: ldc 'cnt1'
    //   646: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   649: dconst_1
    //   650: dcmpl
    //   651: ifne -> 753
    //   654: aload_0
    //   655: instanceof net/minecraft/world/level/Level
    //   658: ifeq -> 753
    //   661: aload_0
    //   662: checkcast net/minecraft/world/level/Level
    //   665: astore #34
    //   667: aload #34
    //   669: invokevirtual m_5776_ : ()Z
    //   672: ifne -> 717
    //   675: aload #34
    //   677: aconst_null
    //   678: dload_1
    //   679: dload_3
    //   680: dload #5
    //   682: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   685: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   688: new net/minecraft/resources/ResourceLocation
    //   691: dup
    //   692: ldc 'entity.player.breath'
    //   694: invokespecial <init> : (Ljava/lang/String;)V
    //   697: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   702: checkcast net/minecraft/sounds/SoundEvent
    //   705: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   708: fconst_2
    //   709: ldc 0.8
    //   711: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   714: goto -> 753
    //   717: aload #34
    //   719: dload_1
    //   720: dload_3
    //   721: dload #5
    //   723: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   726: new net/minecraft/resources/ResourceLocation
    //   729: dup
    //   730: ldc 'entity.player.breath'
    //   732: invokespecial <init> : (Ljava/lang/String;)V
    //   735: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   740: checkcast net/minecraft/sounds/SoundEvent
    //   743: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   746: fconst_2
    //   747: ldc 0.8
    //   749: iconst_0
    //   750: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   753: aload #7
    //   755: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   758: ldc 'cnt6'
    //   760: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   763: ldc2_w 5.0
    //   766: dcmpl
    //   767: iflt -> 827
    //   770: aload_0
    //   771: instanceof net/minecraft/server/level/ServerLevel
    //   774: ifeq -> 824
    //   777: aload_0
    //   778: checkcast net/minecraft/server/level/ServerLevel
    //   781: astore #34
    //   783: aload #34
    //   785: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   788: dload #10
    //   790: dload #12
    //   792: dload #8
    //   794: dconst_1
    //   795: dload #20
    //   797: dmul
    //   798: d2i
    //   799: ldc2_w 0.5
    //   802: dload #20
    //   804: dmul
    //   805: ldc2_w 0.5
    //   808: dload #20
    //   810: dmul
    //   811: ldc2_w 0.5
    //   814: dload #20
    //   816: dmul
    //   817: ldc2_w 0.1
    //   820: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   823: pop
    //   824: goto -> 881
    //   827: aload_0
    //   828: instanceof net/minecraft/server/level/ServerLevel
    //   831: ifeq -> 881
    //   834: aload_0
    //   835: checkcast net/minecraft/server/level/ServerLevel
    //   838: astore #34
    //   840: aload #34
    //   842: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   845: dload #10
    //   847: dload #12
    //   849: dload #8
    //   851: dconst_1
    //   852: dload #20
    //   854: dmul
    //   855: d2i
    //   856: ldc2_w 0.1
    //   859: dload #20
    //   861: dmul
    //   862: ldc2_w 0.1
    //   865: dload #20
    //   867: dmul
    //   868: ldc2_w 0.1
    //   871: dload #20
    //   873: dmul
    //   874: ldc2_w 0.1
    //   877: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   880: pop
    //   881: aload #7
    //   883: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   886: ldc 'cnt1'
    //   888: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   891: ldc2_w 8.0
    //   894: dcmpl
    //   895: iflt -> 1420
    //   898: aload #7
    //   900: instanceof net/minecraft/world/entity/Mob
    //   903: ifeq -> 921
    //   906: aload #7
    //   908: checkcast net/minecraft/world/entity/Mob
    //   911: astore #34
    //   913: aload #34
    //   915: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   918: goto -> 922
    //   921: aconst_null
    //   922: instanceof net/minecraft/world/entity/LivingEntity
    //   925: ifeq -> 1151
    //   928: aload #7
    //   930: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   933: ldc_w 'PRESS_Z'
    //   936: iconst_0
    //   937: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   940: aload #7
    //   942: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   945: ldc2_w 8.0
    //   948: dcmpl
    //   949: ifle -> 1114
    //   952: aload #7
    //   954: instanceof net/minecraft/world/entity/Mob
    //   957: ifeq -> 975
    //   960: aload #7
    //   962: checkcast net/minecraft/world/entity/Mob
    //   965: astore #35
    //   967: aload #35
    //   969: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   972: goto -> 976
    //   975: aconst_null
    //   976: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   979: ldc_w 'skill'
    //   982: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   985: dconst_0
    //   986: dcmpl
    //   987: ifeq -> 1102
    //   990: aload #7
    //   992: instanceof net/minecraft/world/entity/Mob
    //   995: ifeq -> 1013
    //   998: aload #7
    //   1000: checkcast net/minecraft/world/entity/Mob
    //   1003: astore #36
    //   1005: aload #36
    //   1007: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1010: goto -> 1014
    //   1013: aconst_null
    //   1014: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1017: ldc_w 'skill'
    //   1020: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1023: dconst_0
    //   1024: dcmpl
    //   1025: ifeq -> 1064
    //   1028: aload #7
    //   1030: instanceof net/minecraft/world/entity/Mob
    //   1033: ifeq -> 1051
    //   1036: aload #7
    //   1038: checkcast net/minecraft/world/entity/Mob
    //   1041: astore #37
    //   1043: aload #37
    //   1045: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1048: goto -> 1052
    //   1051: aconst_null
    //   1052: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1055: ldc_w 'attack'
    //   1058: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1061: ifne -> 1102
    //   1064: aload #7
    //   1066: instanceof net/minecraft/world/entity/Mob
    //   1069: ifeq -> 1087
    //   1072: aload #7
    //   1074: checkcast net/minecraft/world/entity/Mob
    //   1077: astore #38
    //   1079: aload #38
    //   1081: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1084: goto -> 1088
    //   1087: aconst_null
    //   1088: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1091: ldc_w 'Damage'
    //   1094: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1097: dconst_0
    //   1098: dcmpl
    //   1099: ifne -> 1114
    //   1102: aload #7
    //   1104: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1107: ldc_w 'PRESS_Z'
    //   1110: iconst_1
    //   1111: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1114: aload #7
    //   1116: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1119: ldc 'cnt6'
    //   1121: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1124: ldc2_w 5.0
    //   1127: dcmpl
    //   1128: ifge -> 1139
    //   1131: aload #7
    //   1133: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
    //   1136: ifeq -> 1151
    //   1139: aload #7
    //   1141: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1144: ldc_w 'PRESS_Z'
    //   1147: iconst_0
    //   1148: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1151: aload #7
    //   1153: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1156: ldc_w 'PRESS_Z'
    //   1159: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1162: ifeq -> 1420
    //   1165: aload #7
    //   1167: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1170: ldc 'cnt1'
    //   1172: aload #7
    //   1174: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1177: ldc 'cnt1'
    //   1179: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1182: ldc2_w 8.0
    //   1185: invokestatic min : (DD)D
    //   1188: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1191: aload #7
    //   1193: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1196: ldc 'cnt6'
    //   1198: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1201: ldc2_w 5.0
    //   1204: dcmpl
    //   1205: ifle -> 1262
    //   1208: aload_0
    //   1209: instanceof net/minecraft/world/level/Level
    //   1212: ifeq -> 1246
    //   1215: aload_0
    //   1216: checkcast net/minecraft/world/level/Level
    //   1219: astore #34
    //   1221: aload #34
    //   1223: invokevirtual m_5776_ : ()Z
    //   1226: ifne -> 1246
    //   1229: aload #34
    //   1231: aconst_null
    //   1232: dload #10
    //   1234: dload #12
    //   1236: dload #8
    //   1238: fconst_0
    //   1239: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1242: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1245: pop
    //   1246: aload #7
    //   1248: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1251: ldc 'cnt6'
    //   1253: ldc2_w 5.0
    //   1256: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1259: goto -> 1420
    //   1262: aload #7
    //   1264: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1267: ldc 'cnt6'
    //   1269: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1272: ldc2_w 5.0
    //   1275: dcmpl
    //   1276: ifne -> 1295
    //   1279: aload #7
    //   1281: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1284: ldc 'cnt6'
    //   1286: ldc2_w 5.0
    //   1289: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1292: goto -> 1420
    //   1295: aload #7
    //   1297: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1300: ldc 'cnt6'
    //   1302: aload #7
    //   1304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1307: ldc 'cnt6'
    //   1309: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1312: ldc2_w 0.1
    //   1315: dadd
    //   1316: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1319: aload #7
    //   1321: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1324: ldc 'cnt6'
    //   1326: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1329: ldc2_w 5.0
    //   1332: dcmpl
    //   1333: ifne -> 1360
    //   1336: aload #7
    //   1338: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1341: ldc 'cnt6'
    //   1343: aload #7
    //   1345: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1348: ldc 'cnt6'
    //   1350: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1353: ldc2_w 0.01
    //   1356: dadd
    //   1357: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1360: aload #7
    //   1362: instanceof net/minecraft/world/entity/player/Player
    //   1365: ifeq -> 1420
    //   1368: aload #7
    //   1370: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1373: aconst_null
    //   1374: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1377: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1380: dup
    //   1381: invokespecial <init> : ()V
    //   1384: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1387: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1390: getfield PlayerCursePowerChange : D
    //   1393: ldc2_w 2.0
    //   1396: dsub
    //   1397: dstore #34
    //   1399: aload #7
    //   1401: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1404: aconst_null
    //   1405: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1408: dload #34
    //   1410: aload #7
    //   1412: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1417: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1420: aload #7
    //   1422: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1425: ldc_w 'x_power'
    //   1428: aload #7
    //   1430: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1433: getfield f_82479_ : D
    //   1436: ldc2_w 3.0
    //   1439: dmul
    //   1440: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1443: aload #7
    //   1445: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1448: ldc_w 'y_power'
    //   1451: aload #7
    //   1453: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1456: getfield f_82480_ : D
    //   1459: ldc2_w 3.0
    //   1462: dmul
    //   1463: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1466: aload #7
    //   1468: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1471: ldc_w 'z_power'
    //   1474: aload #7
    //   1476: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1479: getfield f_82481_ : D
    //   1482: ldc2_w 3.0
    //   1485: dmul
    //   1486: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1489: aload #7
    //   1491: instanceof net/minecraft/world/entity/LivingEntity
    //   1494: ifeq -> 1544
    //   1497: aload #7
    //   1499: checkcast net/minecraft/world/entity/LivingEntity
    //   1502: astore #34
    //   1504: aload #34
    //   1506: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1509: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1512: invokevirtual get : ()Ljava/lang/Object;
    //   1515: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1518: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1521: ifeq -> 1544
    //   1524: aload #34
    //   1526: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1529: invokevirtual get : ()Ljava/lang/Object;
    //   1532: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1535: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1538: ldc2_w -19.0
    //   1541: invokevirtual m_22100_ : (D)V
    //   1544: aload #7
    //   1546: instanceof net/minecraft/world/entity/LivingEntity
    //   1549: ifeq -> 1597
    //   1552: aload #7
    //   1554: checkcast net/minecraft/world/entity/LivingEntity
    //   1557: astore #34
    //   1559: aload #34
    //   1561: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1564: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1567: invokevirtual get : ()Ljava/lang/Object;
    //   1570: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1573: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1576: ifeq -> 1597
    //   1579: aload #34
    //   1581: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1584: invokevirtual get : ()Ljava/lang/Object;
    //   1587: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1590: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1593: dconst_0
    //   1594: invokevirtual m_22100_ : (D)V
    //   1597: aload_0
    //   1598: aload #7
    //   1600: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1603: goto -> 3238
    //   1606: aload #7
    //   1608: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1611: ldc_w 'cnt2'
    //   1614: aload #7
    //   1616: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1619: ldc_w 'cnt2'
    //   1622: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1625: dconst_1
    //   1626: dadd
    //   1627: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1630: aload #7
    //   1632: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1635: ldc_w 'cnt2'
    //   1638: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1641: dconst_1
    //   1642: dcmpl
    //   1643: ifne -> 2065
    //   1646: aload_0
    //   1647: instanceof net/minecraft/world/level/Level
    //   1650: ifeq -> 1745
    //   1653: aload_0
    //   1654: checkcast net/minecraft/world/level/Level
    //   1657: astore #34
    //   1659: aload #34
    //   1661: invokevirtual m_5776_ : ()Z
    //   1664: ifne -> 1709
    //   1667: aload #34
    //   1669: aconst_null
    //   1670: dload_1
    //   1671: dload_3
    //   1672: dload #5
    //   1674: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1677: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1680: new net/minecraft/resources/ResourceLocation
    //   1683: dup
    //   1684: ldc_w 'block.end_gateway.spawn'
    //   1687: invokespecial <init> : (Ljava/lang/String;)V
    //   1690: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1695: checkcast net/minecraft/sounds/SoundEvent
    //   1698: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1701: fconst_2
    //   1702: fconst_1
    //   1703: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1706: goto -> 1745
    //   1709: aload #34
    //   1711: dload_1
    //   1712: dload_3
    //   1713: dload #5
    //   1715: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1718: new net/minecraft/resources/ResourceLocation
    //   1721: dup
    //   1722: ldc_w 'block.end_gateway.spawn'
    //   1725: invokespecial <init> : (Ljava/lang/String;)V
    //   1728: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1733: checkcast net/minecraft/sounds/SoundEvent
    //   1736: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1739: fconst_2
    //   1740: fconst_1
    //   1741: iconst_0
    //   1742: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1745: aload_0
    //   1746: instanceof net/minecraft/world/level/Level
    //   1749: ifeq -> 1848
    //   1752: aload_0
    //   1753: checkcast net/minecraft/world/level/Level
    //   1756: astore #34
    //   1758: aload #34
    //   1760: invokevirtual m_5776_ : ()Z
    //   1763: ifne -> 1810
    //   1766: aload #34
    //   1768: aconst_null
    //   1769: dload_1
    //   1770: dload_3
    //   1771: dload #5
    //   1773: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1776: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1779: new net/minecraft/resources/ResourceLocation
    //   1782: dup
    //   1783: ldc_w 'block.end_gateway.spawn'
    //   1786: invokespecial <init> : (Ljava/lang/String;)V
    //   1789: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1794: checkcast net/minecraft/sounds/SoundEvent
    //   1797: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1800: fconst_2
    //   1801: ldc_w 0.75
    //   1804: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1807: goto -> 1848
    //   1810: aload #34
    //   1812: dload_1
    //   1813: dload_3
    //   1814: dload #5
    //   1816: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1819: new net/minecraft/resources/ResourceLocation
    //   1822: dup
    //   1823: ldc_w 'block.end_gateway.spawn'
    //   1826: invokespecial <init> : (Ljava/lang/String;)V
    //   1829: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1834: checkcast net/minecraft/sounds/SoundEvent
    //   1837: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1840: fconst_2
    //   1841: ldc_w 0.75
    //   1844: iconst_0
    //   1845: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1848: aload_0
    //   1849: instanceof net/minecraft/world/level/Level
    //   1852: ifeq -> 1951
    //   1855: aload_0
    //   1856: checkcast net/minecraft/world/level/Level
    //   1859: astore #34
    //   1861: aload #34
    //   1863: invokevirtual m_5776_ : ()Z
    //   1866: ifne -> 1913
    //   1869: aload #34
    //   1871: aconst_null
    //   1872: dload_1
    //   1873: dload_3
    //   1874: dload #5
    //   1876: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1879: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1882: new net/minecraft/resources/ResourceLocation
    //   1885: dup
    //   1886: ldc_w 'block.end_gateway.spawn'
    //   1889: invokespecial <init> : (Ljava/lang/String;)V
    //   1892: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1897: checkcast net/minecraft/sounds/SoundEvent
    //   1900: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1903: fconst_2
    //   1904: ldc_w 0.5
    //   1907: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1910: goto -> 1951
    //   1913: aload #34
    //   1915: dload_1
    //   1916: dload_3
    //   1917: dload #5
    //   1919: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1922: new net/minecraft/resources/ResourceLocation
    //   1925: dup
    //   1926: ldc_w 'block.end_gateway.spawn'
    //   1929: invokespecial <init> : (Ljava/lang/String;)V
    //   1932: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1937: checkcast net/minecraft/sounds/SoundEvent
    //   1940: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1943: fconst_2
    //   1944: ldc_w 0.5
    //   1947: iconst_0
    //   1948: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1951: aload #7
    //   1953: instanceof net/minecraft/world/entity/LivingEntity
    //   1956: ifeq -> 2006
    //   1959: aload #7
    //   1961: checkcast net/minecraft/world/entity/LivingEntity
    //   1964: astore #34
    //   1966: aload #34
    //   1968: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1971: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1974: invokevirtual get : ()Ljava/lang/Object;
    //   1977: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1980: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1983: ifeq -> 2006
    //   1986: aload #34
    //   1988: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1991: invokevirtual get : ()Ljava/lang/Object;
    //   1994: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1997: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2000: ldc2_w -19.0
    //   2003: invokevirtual m_22100_ : (D)V
    //   2006: aload #7
    //   2008: instanceof net/minecraft/world/entity/LivingEntity
    //   2011: ifeq -> 2059
    //   2014: aload #7
    //   2016: checkcast net/minecraft/world/entity/LivingEntity
    //   2019: astore #34
    //   2021: aload #34
    //   2023: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2026: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2029: invokevirtual get : ()Ljava/lang/Object;
    //   2032: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2035: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2038: ifeq -> 2059
    //   2041: aload #34
    //   2043: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2046: invokevirtual get : ()Ljava/lang/Object;
    //   2049: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2052: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2055: dconst_1
    //   2056: invokevirtual m_22100_ : (D)V
    //   2059: aload_0
    //   2060: aload #7
    //   2062: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2065: aload #7
    //   2067: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2070: ldc_w 'cnt2'
    //   2073: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2076: ldc2_w 3.0
    //   2079: dcmpl
    //   2080: ifne -> 2155
    //   2083: aload #7
    //   2085: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2088: ldc_w 'knockback'
    //   2091: ldc2_w 2.0
    //   2094: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2097: aload #7
    //   2099: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2102: ldc_w 'BlockRange'
    //   2105: ldc2_w 16.0
    //   2108: dload #16
    //   2110: dmul
    //   2111: dload #20
    //   2113: dmul
    //   2114: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2117: aload #7
    //   2119: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2122: ldc_w 'BlockDamage'
    //   2125: ldc2_w 0.33
    //   2128: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2131: aload #7
    //   2133: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2136: ldc_w 'noParticle'
    //   2139: iconst_1
    //   2140: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2143: aload_0
    //   2144: dload #10
    //   2146: dload #12
    //   2148: dload #8
    //   2150: aload #7
    //   2152: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2155: aload #7
    //   2157: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2160: ldc_w 'cnt2'
    //   2163: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2166: ldc2_w 15.0
    //   2169: dcmpg
    //   2170: ifge -> 2269
    //   2173: iconst_0
    //   2174: istore #34
    //   2176: iload #34
    //   2178: ldc2_w 15.0
    //   2181: dload #20
    //   2183: dmul
    //   2184: d2i
    //   2185: if_icmpge -> 2269
    //   2188: aload_0
    //   2189: dload #20
    //   2191: ldc2_w 0.1
    //   2194: dmul
    //   2195: dconst_1
    //   2196: ldc2_w 25.0
    //   2199: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2202: dconst_0
    //   2203: ldc2_w 8.0
    //   2206: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2209: dload #10
    //   2211: dload #10
    //   2213: aload #7
    //   2215: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2218: ldc_w 'x_power'
    //   2221: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2224: dadd
    //   2225: dload #12
    //   2227: dload #12
    //   2229: aload #7
    //   2231: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2234: ldc_w 'y_power'
    //   2237: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2240: dadd
    //   2241: dload #8
    //   2243: dload #8
    //   2245: aload #7
    //   2247: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2250: ldc_w 'z_power'
    //   2253: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2256: dadd
    //   2257: ldc_w 'minecraft:cloud'
    //   2260: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   2263: iinc #34, 1
    //   2266: goto -> 2176
    //   2269: aload #7
    //   2271: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2274: ldc_w 'cnt2'
    //   2277: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2280: ldc2_w 9.0
    //   2283: dcmpg
    //   2284: ifge -> 2910
    //   2287: iconst_0
    //   2288: istore #34
    //   2290: iload #34
    //   2292: iconst_3
    //   2293: if_icmpge -> 2748
    //   2296: aload #7
    //   2298: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2301: ldc 'x_pos'
    //   2303: aload #7
    //   2305: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2308: ldc 'x_pos'
    //   2310: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2313: aload #7
    //   2315: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2318: ldc_w 'x_power'
    //   2321: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2324: ldc2_w 0.5
    //   2327: dmul
    //   2328: dadd
    //   2329: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2332: aload #7
    //   2334: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2337: ldc 'y_pos'
    //   2339: aload #7
    //   2341: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2344: ldc 'y_pos'
    //   2346: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2349: aload #7
    //   2351: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2354: ldc_w 'y_power'
    //   2357: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2360: ldc2_w 0.5
    //   2363: dmul
    //   2364: dadd
    //   2365: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2368: aload #7
    //   2370: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2373: ldc 'z_pos'
    //   2375: aload #7
    //   2377: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2380: ldc 'z_pos'
    //   2382: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2385: aload #7
    //   2387: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2390: ldc_w 'z_power'
    //   2393: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2396: ldc2_w 0.5
    //   2399: dmul
    //   2400: dadd
    //   2401: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2404: aload #7
    //   2406: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2409: ldc 'x_pos'
    //   2411: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2414: dstore #10
    //   2416: aload #7
    //   2418: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2421: ldc 'y_pos'
    //   2423: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2426: dstore #12
    //   2428: aload #7
    //   2430: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2433: ldc 'z_pos'
    //   2435: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2438: dstore #8
    //   2440: aload #7
    //   2442: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2445: ldc_w 'Damage'
    //   2448: ldc2_w 18.0
    //   2451: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2454: aload #7
    //   2456: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2459: ldc_w 'cnt3'
    //   2462: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2465: dconst_0
    //   2466: dcmpl
    //   2467: ifle -> 2560
    //   2470: iconst_0
    //   2471: istore #35
    //   2473: iload #35
    //   2475: aload #7
    //   2477: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2480: ldc_w 'cnt3'
    //   2483: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2486: invokestatic round : (D)J
    //   2489: l2i
    //   2490: if_icmpge -> 2560
    //   2493: aload #7
    //   2495: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2498: ldc_w 'Damage'
    //   2501: aload #7
    //   2503: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2506: ldc_w 'Damage'
    //   2509: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2512: ldc2_w 0.9
    //   2515: dmul
    //   2516: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2519: aload #7
    //   2521: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2524: ldc_w 'Damage'
    //   2527: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2530: ldc2_w 10.0
    //   2533: dcmpg
    //   2534: ifge -> 2554
    //   2537: aload #7
    //   2539: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2542: ldc_w 'Damage'
    //   2545: ldc2_w 10.0
    //   2548: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2551: goto -> 2560
    //   2554: iinc #35, 1
    //   2557: goto -> 2473
    //   2560: aload #7
    //   2562: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2565: ldc_w 'Damage'
    //   2568: aload #7
    //   2570: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2573: ldc_w 'Damage'
    //   2576: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2579: dload #16
    //   2581: dmul
    //   2582: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2585: aload #7
    //   2587: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2590: ldc_w 'cnt3'
    //   2593: aload #7
    //   2595: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2598: ldc_w 'cnt3'
    //   2601: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2604: ldc2_w 0.5
    //   2607: dadd
    //   2608: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2611: aload #7
    //   2613: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2616: ldc_w 'Range'
    //   2619: ldc2_w 10.0
    //   2622: dload #16
    //   2624: dmul
    //   2625: dload #20
    //   2627: dmul
    //   2628: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2631: aload #7
    //   2633: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2636: ldc_w 'knockback'
    //   2639: ldc2_w 2.0
    //   2642: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2645: aload_0
    //   2646: dload #10
    //   2648: dload #12
    //   2650: dload #8
    //   2652: aload #7
    //   2654: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2657: aload #7
    //   2659: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2662: ldc_w 'BlockRange'
    //   2665: ldc2_w 4.0
    //   2668: dload #16
    //   2670: dmul
    //   2671: dload #20
    //   2673: dmul
    //   2674: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2677: aload #7
    //   2679: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2682: ldc_w 'BlockDamage'
    //   2685: ldc2_w 4.0
    //   2688: dload #16
    //   2690: dmul
    //   2691: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2694: aload #7
    //   2696: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2699: ldc_w 'noParticle'
    //   2702: iconst_1
    //   2703: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2706: aload #7
    //   2708: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2711: ldc_w 'noEffect'
    //   2714: iconst_1
    //   2715: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2718: aload_0
    //   2719: dload #10
    //   2721: dload #12
    //   2723: dload #8
    //   2725: aload #7
    //   2727: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2730: aload #7
    //   2732: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2735: ldc_w 'noEffect'
    //   2738: iconst_1
    //   2739: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2742: iinc #34, 1
    //   2745: goto -> 2290
    //   2748: aload #7
    //   2750: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2753: ldc_w 'BlockRange'
    //   2756: ldc2_w 10.0
    //   2759: dload #20
    //   2761: dmul
    //   2762: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2765: aload #7
    //   2767: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2770: ldc_w 'BlockDamage'
    //   2773: ldc2_w 0.33
    //   2776: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2779: aload #7
    //   2781: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2784: ldc_w 'noParticle'
    //   2787: iconst_1
    //   2788: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2791: aload_0
    //   2792: dload #10
    //   2794: dload #12
    //   2796: dload #8
    //   2798: aload #7
    //   2800: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2803: aload_0
    //   2804: instanceof net/minecraft/world/level/Level
    //   2807: ifeq -> 2910
    //   2810: aload_0
    //   2811: checkcast net/minecraft/world/level/Level
    //   2814: astore #34
    //   2816: aload #34
    //   2818: invokevirtual m_5776_ : ()Z
    //   2821: ifne -> 2870
    //   2824: aload #34
    //   2826: aconst_null
    //   2827: dload #10
    //   2829: dload #12
    //   2831: dload #8
    //   2833: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2836: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2839: new net/minecraft/resources/ResourceLocation
    //   2842: dup
    //   2843: ldc_w 'entity.player.attack.sweep'
    //   2846: invokespecial <init> : (Ljava/lang/String;)V
    //   2849: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2854: checkcast net/minecraft/sounds/SoundEvent
    //   2857: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2860: fconst_2
    //   2861: ldc_w 0.5
    //   2864: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2867: goto -> 2910
    //   2870: aload #34
    //   2872: dload #10
    //   2874: dload #12
    //   2876: dload #8
    //   2878: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2881: new net/minecraft/resources/ResourceLocation
    //   2884: dup
    //   2885: ldc_w 'entity.player.attack.sweep'
    //   2888: invokespecial <init> : (Ljava/lang/String;)V
    //   2891: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2896: checkcast net/minecraft/sounds/SoundEvent
    //   2899: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2902: fconst_2
    //   2903: ldc_w 0.5
    //   2906: iconst_0
    //   2907: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2910: aload #7
    //   2912: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2915: ldc_w 'cnt2'
    //   2918: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2921: ldc2_w 6.0
    //   2924: dcmpg
    //   2925: ifge -> 3208
    //   2928: aload #7
    //   2930: invokevirtual m_146908_ : ()F
    //   2933: ldc 90.0
    //   2935: fadd
    //   2936: f2d
    //   2937: invokestatic toRadians : (D)D
    //   2940: dstore #24
    //   2942: aload #7
    //   2944: invokevirtual m_146909_ : ()F
    //   2947: f2d
    //   2948: invokestatic toRadians : (D)D
    //   2951: dstore #22
    //   2953: ldc2_w 0.5
    //   2956: aload #7
    //   2958: invokevirtual m_20205_ : ()F
    //   2961: f2d
    //   2962: dmul
    //   2963: dstore #14
    //   2965: aload #7
    //   2967: invokevirtual m_20185_ : ()D
    //   2970: dload #24
    //   2972: invokestatic cos : (D)D
    //   2975: dload #22
    //   2977: invokestatic cos : (D)D
    //   2980: dmul
    //   2981: dload #14
    //   2983: dmul
    //   2984: dadd
    //   2985: dstore #10
    //   2987: aload #7
    //   2989: invokevirtual m_20186_ : ()D
    //   2992: aload #7
    //   2994: invokevirtual m_20206_ : ()F
    //   2997: f2d
    //   2998: ldc2_w 0.75
    //   3001: dmul
    //   3002: dadd
    //   3003: dload #22
    //   3005: invokestatic sin : (D)D
    //   3008: ldc2_w -1.0
    //   3011: dmul
    //   3012: dload #14
    //   3014: dmul
    //   3015: dadd
    //   3016: dstore #12
    //   3018: aload #7
    //   3020: invokevirtual m_20189_ : ()D
    //   3023: dload #24
    //   3025: invokestatic sin : (D)D
    //   3028: dload #22
    //   3030: invokestatic cos : (D)D
    //   3033: dmul
    //   3034: dload #14
    //   3036: dmul
    //   3037: dadd
    //   3038: dstore #8
    //   3040: aload #7
    //   3042: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3045: ldc_w 'Damage'
    //   3048: ldc2_w 18.0
    //   3051: dload #16
    //   3053: dmul
    //   3054: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3057: aload #7
    //   3059: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3062: ldc_w 'Range'
    //   3065: ldc2_w 16.0
    //   3068: dload #16
    //   3070: dmul
    //   3071: dload #20
    //   3073: dmul
    //   3074: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3077: aload #7
    //   3079: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3082: ldc_w 'knockback'
    //   3085: ldc2_w 2.0
    //   3088: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3091: aload_0
    //   3092: dload #10
    //   3094: dload #12
    //   3096: dload #8
    //   3098: aload #7
    //   3100: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3103: aload #7
    //   3105: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3108: ldc_w 'Range'
    //   3111: ldc2_w 16.0
    //   3114: dload #16
    //   3116: dmul
    //   3117: dload #20
    //   3119: dmul
    //   3120: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3123: aload #7
    //   3125: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3128: ldc_w 'knockback'
    //   3131: ldc2_w 2.0
    //   3134: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3137: aload_0
    //   3138: dload #10
    //   3140: dload #12
    //   3142: dload #8
    //   3144: aload #7
    //   3146: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3149: aload_0
    //   3150: instanceof net/minecraft/server/level/ServerLevel
    //   3153: ifeq -> 3208
    //   3156: aload_0
    //   3157: checkcast net/minecraft/server/level/ServerLevel
    //   3160: astore #34
    //   3162: aload #34
    //   3164: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   3167: dload #10
    //   3169: dload #12
    //   3171: dload #8
    //   3173: ldc2_w 10.0
    //   3176: dload #16
    //   3178: dmul
    //   3179: dload #20
    //   3181: dmul
    //   3182: d2i
    //   3183: ldc2_w 0.1
    //   3186: dload #20
    //   3188: dmul
    //   3189: ldc2_w 0.1
    //   3192: dload #20
    //   3194: dmul
    //   3195: ldc2_w 0.1
    //   3198: dload #20
    //   3200: dmul
    //   3201: ldc2_w 5.0
    //   3204: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3207: pop
    //   3208: aload #7
    //   3210: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3213: ldc_w 'cnt2'
    //   3216: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3219: ldc2_w 25.0
    //   3222: dcmpl
    //   3223: ifle -> 3238
    //   3226: aload #7
    //   3228: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3231: ldc_w 'skill'
    //   3234: dconst_0
    //   3235: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3238: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #28	-> 0
    //   #29	-> 5
    //   #30	-> 6
    //   #31	-> 9
    //   #32	-> 12
    //   #33	-> 15
    //   #34	-> 18
    //   #35	-> 21
    //   #36	-> 24
    //   #37	-> 27
    //   #38	-> 30
    //   #39	-> 33
    //   #40	-> 36
    //   #41	-> 39
    //   #42	-> 42
    //   #43	-> 45
    //   #44	-> 52
    //   #45	-> 74
    //   #46	-> 104
    //   #47	-> 133
    //   #48	-> 195
    //   #49	-> 224
    //   #51	-> 235
    //   #52	-> 239
    //   #53	-> 249
    //   #54	-> 271
    //   #55	-> 281
    //   #56	-> 291
    //   #57	-> 301
    //   #58	-> 311
    //   #59	-> 326
    //   #60	-> 336
    //   #64	-> 346
    //   #65	-> 364
    //   #66	-> 378
    //   #67	-> 389
    //   #68	-> 401
    //   #69	-> 423
    //   #70	-> 454
    //   #71	-> 476
    //   #72	-> 493
    //   #73	-> 519
    //   #74	-> 555
    //   #75	-> 581
    //   #76	-> 603
    //   #77	-> 615
    //   #78	-> 627
    //   #79	-> 639
    //   #80	-> 654
    //   #81	-> 667
    //   #82	-> 675
    //   #84	-> 717
    //   #88	-> 753
    //   #89	-> 770
    //   #90	-> 783
    //   #92	-> 827
    //   #93	-> 840
    //   #95	-> 881
    //   #96	-> 898
    //   #97	-> 928
    //   #98	-> 940
    //   #99	-> 952
    //   #100	-> 990
    //   #101	-> 1028
    //   #102	-> 1064
    //   #103	-> 1102
    //   #106	-> 1114
    //   #107	-> 1139
    //   #110	-> 1151
    //   #111	-> 1165
    //   #112	-> 1191
    //   #113	-> 1208
    //   #114	-> 1229
    //   #115	-> 1246
    //   #116	-> 1262
    //   #117	-> 1279
    //   #119	-> 1295
    //   #120	-> 1319
    //   #121	-> 1336
    //   #123	-> 1360
    //   #125	-> 1368
    //   #126	-> 1399
    //   #135	-> 1420
    //   #136	-> 1443
    //   #137	-> 1466
    //   #139	-> 1489
    //   #140	-> 1524
    //   #141	-> 1544
    //   #142	-> 1579
    //   #143	-> 1597
    //   #146	-> 1606
    //   #147	-> 1630
    //   #148	-> 1646
    //   #149	-> 1659
    //   #150	-> 1667
    //   #152	-> 1709
    //   #155	-> 1745
    //   #156	-> 1758
    //   #157	-> 1766
    //   #159	-> 1810
    //   #162	-> 1848
    //   #163	-> 1861
    //   #164	-> 1869
    //   #166	-> 1913
    //   #170	-> 1951
    //   #171	-> 1986
    //   #172	-> 2006
    //   #173	-> 2041
    //   #174	-> 2059
    //   #177	-> 2065
    //   #178	-> 2083
    //   #179	-> 2097
    //   #180	-> 2117
    //   #181	-> 2131
    //   #182	-> 2143
    //   #184	-> 2155
    //   #185	-> 2173
    //   #186	-> 2188
    //   #187	-> 2231
    //   #186	-> 2260
    //   #185	-> 2263
    //   #190	-> 2269
    //   #191	-> 2287
    //   #192	-> 2296
    //   #193	-> 2332
    //   #194	-> 2368
    //   #195	-> 2404
    //   #196	-> 2416
    //   #197	-> 2428
    //   #198	-> 2440
    //   #199	-> 2454
    //   #200	-> 2470
    //   #201	-> 2493
    //   #202	-> 2519
    //   #203	-> 2537
    //   #204	-> 2551
    //   #200	-> 2554
    //   #208	-> 2560
    //   #209	-> 2585
    //   #210	-> 2611
    //   #211	-> 2631
    //   #212	-> 2645
    //   #213	-> 2657
    //   #214	-> 2677
    //   #215	-> 2694
    //   #216	-> 2706
    //   #217	-> 2718
    //   #218	-> 2730
    //   #191	-> 2742
    //   #220	-> 2748
    //   #221	-> 2765
    //   #222	-> 2779
    //   #223	-> 2791
    //   #224	-> 2803
    //   #225	-> 2816
    //   #226	-> 2824
    //   #228	-> 2870
    //   #232	-> 2910
    //   #233	-> 2928
    //   #234	-> 2942
    //   #235	-> 2953
    //   #236	-> 2965
    //   #237	-> 2987
    //   #238	-> 3018
    //   #239	-> 3040
    //   #240	-> 3057
    //   #241	-> 3077
    //   #242	-> 3091
    //   #243	-> 3103
    //   #244	-> 3123
    //   #245	-> 3137
    //   #246	-> 3149
    //   #247	-> 3162
    //   #249	-> 3208
    //   #250	-> 3226
    //   #253	-> 3238
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   89	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   119	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   148	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   175	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   210	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   326	20	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   239	107	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   508	47	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   570	33	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   667	86	34	_level	Lnet/minecraft/world/level/Level;
    //   783	41	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   840	41	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   913	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   967	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1005	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1043	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1079	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1221	25	34	_level	Lnet/minecraft/world/level/Level;
    //   1399	21	34	_setval	D
    //   1504	40	34	_livingEntity71	Lnet/minecraft/world/entity/LivingEntity;
    //   1559	38	34	_livingEntity72	Lnet/minecraft/world/entity/LivingEntity;
    //   1659	86	34	_level	Lnet/minecraft/world/level/Level;
    //   1758	90	34	_level	Lnet/minecraft/world/level/Level;
    //   1861	90	34	_level	Lnet/minecraft/world/level/Level;
    //   1966	40	34	_livingEntity79	Lnet/minecraft/world/entity/LivingEntity;
    //   2021	38	34	_livingEntity80	Lnet/minecraft/world/entity/LivingEntity;
    //   2176	93	34	index0	I
    //   2473	87	35	index2	I
    //   2290	458	34	index1	I
    //   2816	94	34	_level	Lnet/minecraft/world/level/Level;
    //   3162	46	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   0	3239	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3239	1	x	D
    //   0	3239	3	y	D
    //   0	3239	5	z	D
    //   0	3239	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	3230	8	z_pos	D
    //   12	3227	10	x_pos	D
    //   15	3224	12	y_pos	D
    //   18	3221	14	distance	D
    //   21	3218	16	CNT6	D
    //   24	3215	18	power	D
    //   27	3212	20	entity_size	D
    //   30	3209	22	pitch	D
    //   33	3206	24	yaw	D
    //   36	3203	26	y_power	D
    //   39	3200	28	z_power	D
    //   42	3197	30	x_power	D
    //   45	3194	32	range	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueExplodeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */