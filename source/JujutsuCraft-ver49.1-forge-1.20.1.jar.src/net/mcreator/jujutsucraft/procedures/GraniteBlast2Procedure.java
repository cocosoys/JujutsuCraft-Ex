package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class GraniteBlast2Procedure {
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
    //   48: aload #7
    //   50: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   53: ldc 'cnt1'
    //   55: aload #7
    //   57: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   60: ldc 'cnt1'
    //   62: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   65: dconst_1
    //   66: dadd
    //   67: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   70: aload #7
    //   72: instanceof net/minecraft/world/entity/LivingEntity
    //   75: ifeq -> 117
    //   78: aload #7
    //   80: checkcast net/minecraft/world/entity/LivingEntity
    //   83: astore #35
    //   85: aload #35
    //   87: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   90: invokevirtual m_5776_ : ()Z
    //   93: ifne -> 117
    //   96: aload #35
    //   98: new net/minecraft/world/effect/MobEffectInstance
    //   101: dup
    //   102: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   105: bipush #10
    //   107: iconst_5
    //   108: iconst_0
    //   109: iconst_0
    //   110: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   113: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   116: pop
    //   117: aload #7
    //   119: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   122: dstore #33
    //   124: aload #7
    //   126: invokevirtual m_146908_ : ()F
    //   129: ldc 90.0
    //   131: fadd
    //   132: f2d
    //   133: invokestatic toRadians : (D)D
    //   136: dstore #17
    //   138: aload #7
    //   140: invokevirtual m_146909_ : ()F
    //   143: f2d
    //   144: invokestatic toRadians : (D)D
    //   147: dstore #25
    //   149: aload #7
    //   151: invokevirtual m_20185_ : ()D
    //   154: dload #17
    //   156: invokestatic cos : (D)D
    //   159: dload #25
    //   161: invokestatic cos : (D)D
    //   164: dmul
    //   165: fconst_1
    //   166: aload #7
    //   168: invokevirtual m_20205_ : ()F
    //   171: fadd
    //   172: f2d
    //   173: dmul
    //   174: dadd
    //   175: dstore #9
    //   177: aload #7
    //   179: invokevirtual m_20186_ : ()D
    //   182: aload #7
    //   184: invokevirtual m_20206_ : ()F
    //   187: f2d
    //   188: ldc2_w 1.1
    //   191: dmul
    //   192: dadd
    //   193: dload #25
    //   195: invokestatic sin : (D)D
    //   198: ldc2_w -1.0
    //   201: dmul
    //   202: fconst_1
    //   203: aload #7
    //   205: invokevirtual m_20205_ : ()F
    //   208: fadd
    //   209: f2d
    //   210: dmul
    //   211: dadd
    //   212: dstore #11
    //   214: aload #7
    //   216: invokevirtual m_20189_ : ()D
    //   219: dload #17
    //   221: invokestatic sin : (D)D
    //   224: dload #25
    //   226: invokestatic cos : (D)D
    //   229: dmul
    //   230: fconst_1
    //   231: aload #7
    //   233: invokevirtual m_20205_ : ()F
    //   236: fadd
    //   237: f2d
    //   238: dmul
    //   239: dadd
    //   240: dstore #13
    //   242: dconst_1
    //   243: aload #7
    //   245: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   248: ldc 'cnt6'
    //   250: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   253: ldc2_w 0.1
    //   256: dmul
    //   257: dadd
    //   258: dstore #21
    //   260: aload #7
    //   262: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   265: ldc 'cnt1'
    //   267: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   270: ldc2_w 10.0
    //   273: dcmpg
    //   274: ifge -> 1267
    //   277: aload #7
    //   279: instanceof net/minecraft/world/entity/LivingEntity
    //   282: ifeq -> 339
    //   285: aload #7
    //   287: checkcast net/minecraft/world/entity/LivingEntity
    //   290: astore #35
    //   292: aload #35
    //   294: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   297: invokevirtual m_5776_ : ()Z
    //   300: ifne -> 339
    //   303: aload #35
    //   305: new net/minecraft/world/effect/MobEffectInstance
    //   308: dup
    //   309: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   312: invokevirtual get : ()Ljava/lang/Object;
    //   315: checkcast net/minecraft/world/effect/MobEffect
    //   318: aload #7
    //   320: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   323: ldc 'COOLDOWN_TICKS'
    //   325: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   328: d2i
    //   329: iconst_0
    //   330: iconst_0
    //   331: iconst_0
    //   332: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   335: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   338: pop
    //   339: aload #7
    //   341: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   344: ldc 'cnt1'
    //   346: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   349: dconst_1
    //   350: dcmpl
    //   351: ifne -> 451
    //   354: aload_0
    //   355: instanceof net/minecraft/world/level/Level
    //   358: ifeq -> 451
    //   361: aload_0
    //   362: checkcast net/minecraft/world/level/Level
    //   365: astore #35
    //   367: aload #35
    //   369: invokevirtual m_5776_ : ()Z
    //   372: ifne -> 416
    //   375: aload #35
    //   377: aconst_null
    //   378: dload_1
    //   379: dload_3
    //   380: dload #5
    //   382: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   385: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   388: new net/minecraft/resources/ResourceLocation
    //   391: dup
    //   392: ldc 'entity.wither.shoot'
    //   394: invokespecial <init> : (Ljava/lang/String;)V
    //   397: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   402: checkcast net/minecraft/sounds/SoundEvent
    //   405: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   408: fconst_1
    //   409: fconst_1
    //   410: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   413: goto -> 451
    //   416: aload #35
    //   418: dload_1
    //   419: dload_3
    //   420: dload #5
    //   422: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   425: new net/minecraft/resources/ResourceLocation
    //   428: dup
    //   429: ldc 'entity.wither.shoot'
    //   431: invokespecial <init> : (Ljava/lang/String;)V
    //   434: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   439: checkcast net/minecraft/sounds/SoundEvent
    //   442: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   445: fconst_1
    //   446: fconst_1
    //   447: iconst_0
    //   448: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   451: aload #7
    //   453: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   456: ldc 'cnt6'
    //   458: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   461: ldc2_w 5.0
    //   464: dcmpl
    //   465: iflt -> 516
    //   468: aload_0
    //   469: instanceof net/minecraft/server/level/ServerLevel
    //   472: ifeq -> 513
    //   475: aload_0
    //   476: checkcast net/minecraft/server/level/ServerLevel
    //   479: astore #35
    //   481: aload #35
    //   483: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   486: dload #9
    //   488: dload #11
    //   490: dload #13
    //   492: dconst_1
    //   493: dload #21
    //   495: dadd
    //   496: d2i
    //   497: ldc2_w 0.05
    //   500: ldc2_w 0.05
    //   503: ldc2_w 0.05
    //   506: ldc2_w 0.05
    //   509: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   512: pop
    //   513: goto -> 561
    //   516: aload_0
    //   517: instanceof net/minecraft/server/level/ServerLevel
    //   520: ifeq -> 561
    //   523: aload_0
    //   524: checkcast net/minecraft/server/level/ServerLevel
    //   527: astore #35
    //   529: aload #35
    //   531: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   534: dload #9
    //   536: dload #11
    //   538: dload #13
    //   540: dconst_1
    //   541: dload #21
    //   543: dadd
    //   544: d2i
    //   545: ldc2_w 0.05
    //   548: ldc2_w 0.05
    //   551: ldc2_w 0.05
    //   554: ldc2_w 0.05
    //   557: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   560: pop
    //   561: aload #7
    //   563: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   566: ldc 'cnt1'
    //   568: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   571: ldc2_w 8.0
    //   574: dcmpl
    //   575: iflt -> 1032
    //   578: aload #7
    //   580: instanceof net/minecraft/world/entity/Mob
    //   583: ifeq -> 601
    //   586: aload #7
    //   588: checkcast net/minecraft/world/entity/Mob
    //   591: astore #35
    //   593: aload #35
    //   595: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   598: goto -> 602
    //   601: aconst_null
    //   602: instanceof net/minecraft/world/entity/LivingEntity
    //   605: ifeq -> 816
    //   608: aload #7
    //   610: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   613: ldc 'PRESS_Z'
    //   615: iconst_0
    //   616: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   619: aload #7
    //   621: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   624: ldc2_w 8.0
    //   627: dcmpl
    //   628: ifle -> 788
    //   631: aload #7
    //   633: instanceof net/minecraft/world/entity/Mob
    //   636: ifeq -> 654
    //   639: aload #7
    //   641: checkcast net/minecraft/world/entity/Mob
    //   644: astore #36
    //   646: aload #36
    //   648: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   651: goto -> 655
    //   654: aconst_null
    //   655: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   658: ldc 'skill'
    //   660: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   663: dconst_0
    //   664: dcmpl
    //   665: ifeq -> 777
    //   668: aload #7
    //   670: instanceof net/minecraft/world/entity/Mob
    //   673: ifeq -> 691
    //   676: aload #7
    //   678: checkcast net/minecraft/world/entity/Mob
    //   681: astore #37
    //   683: aload #37
    //   685: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   688: goto -> 692
    //   691: aconst_null
    //   692: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   695: ldc 'skill'
    //   697: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   700: dconst_0
    //   701: dcmpl
    //   702: ifeq -> 740
    //   705: aload #7
    //   707: instanceof net/minecraft/world/entity/Mob
    //   710: ifeq -> 728
    //   713: aload #7
    //   715: checkcast net/minecraft/world/entity/Mob
    //   718: astore #38
    //   720: aload #38
    //   722: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   725: goto -> 729
    //   728: aconst_null
    //   729: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   732: ldc 'attack'
    //   734: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   737: ifne -> 777
    //   740: aload #7
    //   742: instanceof net/minecraft/world/entity/Mob
    //   745: ifeq -> 763
    //   748: aload #7
    //   750: checkcast net/minecraft/world/entity/Mob
    //   753: astore #39
    //   755: aload #39
    //   757: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   760: goto -> 764
    //   763: aconst_null
    //   764: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   767: ldc 'Damage'
    //   769: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   772: dconst_0
    //   773: dcmpl
    //   774: ifne -> 788
    //   777: aload #7
    //   779: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   782: ldc 'PRESS_Z'
    //   784: iconst_1
    //   785: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   788: aload #7
    //   790: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   793: ldc 'cnt6'
    //   795: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   798: ldc2_w 5.0
    //   801: dcmpl
    //   802: iflt -> 816
    //   805: aload #7
    //   807: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   810: ldc 'PRESS_Z'
    //   812: iconst_0
    //   813: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   816: aload #7
    //   818: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   821: ldc 'PRESS_Z'
    //   823: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   826: ifeq -> 1032
    //   829: aload #7
    //   831: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   834: ldc 'cnt1'
    //   836: aload #7
    //   838: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   841: ldc 'cnt1'
    //   843: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   846: ldc2_w 8.0
    //   849: invokestatic min : (DD)D
    //   852: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   855: aload #7
    //   857: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   860: ldc 'cnt6'
    //   862: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   865: ldc2_w 5.0
    //   868: dcmpl
    //   869: ifle -> 926
    //   872: aload_0
    //   873: instanceof net/minecraft/world/level/Level
    //   876: ifeq -> 910
    //   879: aload_0
    //   880: checkcast net/minecraft/world/level/Level
    //   883: astore #35
    //   885: aload #35
    //   887: invokevirtual m_5776_ : ()Z
    //   890: ifne -> 910
    //   893: aload #35
    //   895: aconst_null
    //   896: dload #9
    //   898: dload #11
    //   900: dload #13
    //   902: fconst_0
    //   903: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   906: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   909: pop
    //   910: aload #7
    //   912: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   915: ldc 'cnt6'
    //   917: ldc2_w 5.0
    //   920: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   923: goto -> 1032
    //   926: aload #7
    //   928: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   931: ldc 'cnt6'
    //   933: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   936: ldc2_w 5.0
    //   939: dcmpl
    //   940: ifne -> 959
    //   943: aload #7
    //   945: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   948: ldc 'cnt6'
    //   950: ldc2_w 5.0
    //   953: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   956: goto -> 1032
    //   959: aload #7
    //   961: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   964: ldc 'cnt6'
    //   966: aload #7
    //   968: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   971: ldc 'cnt6'
    //   973: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   976: ldc2_w 0.1
    //   979: dadd
    //   980: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   983: aload #7
    //   985: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   988: ldc 'cnt6'
    //   990: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   993: ldc2_w 5.0
    //   996: dcmpl
    //   997: ifne -> 1024
    //   1000: aload #7
    //   1002: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1005: ldc 'cnt6'
    //   1007: aload #7
    //   1009: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1012: ldc 'cnt6'
    //   1014: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1017: ldc2_w 0.01
    //   1020: dadd
    //   1021: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1024: aload #7
    //   1026: ldc2_w -2.0
    //   1029: invokestatic execute : (Lnet/minecraft/world/entity/Entity;D)V
    //   1032: aload #7
    //   1034: instanceof net/minecraft/world/entity/Mob
    //   1037: ifeq -> 1055
    //   1040: aload #7
    //   1042: checkcast net/minecraft/world/entity/Mob
    //   1045: astore #35
    //   1047: aload #35
    //   1049: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1052: goto -> 1056
    //   1055: aconst_null
    //   1056: instanceof net/minecraft/world/entity/LivingEntity
    //   1059: ifeq -> 2723
    //   1062: aload #7
    //   1064: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1067: ldc 'cnt1'
    //   1069: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1072: ldc2_w 5.0
    //   1075: dcmpg
    //   1076: iflt -> 1113
    //   1079: aload #7
    //   1081: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1084: ldc 'cnt1'
    //   1086: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1089: ldc2_w 5.0
    //   1092: dcmpl
    //   1093: iflt -> 2723
    //   1096: aload #7
    //   1098: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1101: ldc 'cnt6'
    //   1103: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1106: ldc2_w 4.0
    //   1109: dcmpg
    //   1110: ifge -> 2723
    //   1113: aload #7
    //   1115: instanceof net/minecraft/world/entity/Mob
    //   1118: ifeq -> 1136
    //   1121: aload #7
    //   1123: checkcast net/minecraft/world/entity/Mob
    //   1126: astore #36
    //   1128: aload #36
    //   1130: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1133: goto -> 1137
    //   1136: aconst_null
    //   1137: invokevirtual m_20185_ : ()D
    //   1140: aload #7
    //   1142: instanceof net/minecraft/world/entity/Mob
    //   1145: ifeq -> 1163
    //   1148: aload #7
    //   1150: checkcast net/minecraft/world/entity/Mob
    //   1153: astore #37
    //   1155: aload #37
    //   1157: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1160: goto -> 1164
    //   1163: aconst_null
    //   1164: invokevirtual m_20186_ : ()D
    //   1167: aload #7
    //   1169: instanceof net/minecraft/world/entity/Mob
    //   1172: ifeq -> 1190
    //   1175: aload #7
    //   1177: checkcast net/minecraft/world/entity/Mob
    //   1180: astore #36
    //   1182: aload #36
    //   1184: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1187: goto -> 1191
    //   1190: aconst_null
    //   1191: invokevirtual m_20206_ : ()F
    //   1194: f2d
    //   1195: ldc2_w 0.5
    //   1198: dmul
    //   1199: dadd
    //   1200: aload #7
    //   1202: instanceof net/minecraft/world/entity/Mob
    //   1205: ifeq -> 1223
    //   1208: aload #7
    //   1210: checkcast net/minecraft/world/entity/Mob
    //   1213: astore #36
    //   1215: aload #36
    //   1217: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1220: goto -> 1224
    //   1223: aconst_null
    //   1224: invokevirtual m_20189_ : ()D
    //   1227: aload #7
    //   1229: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1232: aload #7
    //   1234: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1237: ldc 'yaw'
    //   1239: aload #7
    //   1241: invokevirtual m_146908_ : ()F
    //   1244: f2d
    //   1245: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1248: aload #7
    //   1250: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1253: ldc 'pitch'
    //   1255: aload #7
    //   1257: invokevirtual m_146909_ : ()F
    //   1260: f2d
    //   1261: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1264: goto -> 2723
    //   1267: aload #7
    //   1269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1272: ldc 'cnt3'
    //   1274: aload #7
    //   1276: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1279: ldc 'cnt3'
    //   1281: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1284: dconst_1
    //   1285: dadd
    //   1286: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1289: aload #7
    //   1291: instanceof net/minecraft/world/entity/Mob
    //   1294: ifeq -> 1312
    //   1297: aload #7
    //   1299: checkcast net/minecraft/world/entity/Mob
    //   1302: astore #35
    //   1304: aload #35
    //   1306: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1309: goto -> 1313
    //   1312: aconst_null
    //   1313: instanceof net/minecraft/world/entity/LivingEntity
    //   1316: ifeq -> 1430
    //   1319: aload #7
    //   1321: astore #36
    //   1323: aload #36
    //   1325: aload #7
    //   1327: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1330: ldc 'yaw'
    //   1332: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1335: d2f
    //   1336: invokevirtual m_146922_ : (F)V
    //   1339: aload #36
    //   1341: aload #7
    //   1343: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1346: ldc 'pitch'
    //   1348: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1351: d2f
    //   1352: invokevirtual m_146926_ : (F)V
    //   1355: aload #36
    //   1357: aload #36
    //   1359: invokevirtual m_146908_ : ()F
    //   1362: invokevirtual m_5618_ : (F)V
    //   1365: aload #36
    //   1367: aload #36
    //   1369: invokevirtual m_146908_ : ()F
    //   1372: invokevirtual m_5616_ : (F)V
    //   1375: aload #36
    //   1377: aload #36
    //   1379: invokevirtual m_146908_ : ()F
    //   1382: putfield f_19859_ : F
    //   1385: aload #36
    //   1387: aload #36
    //   1389: invokevirtual m_146909_ : ()F
    //   1392: putfield f_19860_ : F
    //   1395: aload #36
    //   1397: instanceof net/minecraft/world/entity/LivingEntity
    //   1400: ifeq -> 1430
    //   1403: aload #36
    //   1405: checkcast net/minecraft/world/entity/LivingEntity
    //   1408: astore #37
    //   1410: aload #37
    //   1412: aload #37
    //   1414: invokevirtual m_146908_ : ()F
    //   1417: putfield f_20884_ : F
    //   1420: aload #37
    //   1422: aload #37
    //   1424: invokevirtual m_146908_ : ()F
    //   1427: putfield f_20886_ : F
    //   1430: aload #7
    //   1432: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1435: ldc 'cnt3'
    //   1437: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1440: dconst_0
    //   1441: dcmpl
    //   1442: ifle -> 2694
    //   1445: aload #7
    //   1447: instanceof net/minecraft/world/entity/Mob
    //   1450: ifeq -> 1468
    //   1453: aload #7
    //   1455: checkcast net/minecraft/world/entity/Mob
    //   1458: astore #35
    //   1460: aload #35
    //   1462: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1465: goto -> 1469
    //   1468: aconst_null
    //   1469: instanceof net/minecraft/world/entity/LivingEntity
    //   1472: ifeq -> 1626
    //   1475: aload #7
    //   1477: instanceof net/minecraft/world/entity/Mob
    //   1480: ifeq -> 1498
    //   1483: aload #7
    //   1485: checkcast net/minecraft/world/entity/Mob
    //   1488: astore #36
    //   1490: aload #36
    //   1492: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1495: goto -> 1499
    //   1498: aconst_null
    //   1499: invokevirtual m_20185_ : ()D
    //   1502: aload #7
    //   1504: instanceof net/minecraft/world/entity/Mob
    //   1507: ifeq -> 1525
    //   1510: aload #7
    //   1512: checkcast net/minecraft/world/entity/Mob
    //   1515: astore #37
    //   1517: aload #37
    //   1519: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1522: goto -> 1526
    //   1525: aconst_null
    //   1526: invokevirtual m_20186_ : ()D
    //   1529: aload #7
    //   1531: instanceof net/minecraft/world/entity/Mob
    //   1534: ifeq -> 1552
    //   1537: aload #7
    //   1539: checkcast net/minecraft/world/entity/Mob
    //   1542: astore #36
    //   1544: aload #36
    //   1546: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1549: goto -> 1553
    //   1552: aconst_null
    //   1553: invokevirtual m_20206_ : ()F
    //   1556: f2d
    //   1557: ldc2_w 0.5
    //   1560: dmul
    //   1561: dadd
    //   1562: aload #7
    //   1564: instanceof net/minecraft/world/entity/Mob
    //   1567: ifeq -> 1585
    //   1570: aload #7
    //   1572: checkcast net/minecraft/world/entity/Mob
    //   1575: astore #36
    //   1577: aload #36
    //   1579: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1582: goto -> 1586
    //   1585: aconst_null
    //   1586: invokevirtual m_20189_ : ()D
    //   1589: aload #7
    //   1591: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1594: aload #7
    //   1596: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1599: ldc 'yaw'
    //   1601: aload #7
    //   1603: invokevirtual m_146908_ : ()F
    //   1606: f2d
    //   1607: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1610: aload #7
    //   1612: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1615: ldc 'pitch'
    //   1617: aload #7
    //   1619: invokevirtual m_146909_ : ()F
    //   1622: f2d
    //   1623: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1626: aload #7
    //   1628: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1631: ldc 'cnt3'
    //   1633: ldc2_w -5.0
    //   1636: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1639: aload #7
    //   1641: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1644: ldc_w 'cnt4'
    //   1647: aload #7
    //   1649: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1652: ldc_w 'cnt4'
    //   1655: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1658: dconst_1
    //   1659: dadd
    //   1660: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1663: aload #7
    //   1665: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1668: ldc 'cnt6'
    //   1670: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1673: dstore #23
    //   1675: aload_0
    //   1676: instanceof net/minecraft/server/level/ServerLevel
    //   1679: ifeq -> 1741
    //   1682: aload_0
    //   1683: checkcast net/minecraft/server/level/ServerLevel
    //   1686: astore #35
    //   1688: aload #35
    //   1690: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1693: dload #9
    //   1695: dload #11
    //   1697: dload #13
    //   1699: dload #23
    //   1701: ldc2_w 5.0
    //   1704: dmul
    //   1705: d2i
    //   1706: ldc2_w 0.1
    //   1709: dload #23
    //   1711: ldc2_w 0.2
    //   1714: dmul
    //   1715: dadd
    //   1716: ldc2_w 0.1
    //   1719: dload #23
    //   1721: ldc2_w 0.2
    //   1724: dmul
    //   1725: dadd
    //   1726: ldc2_w 0.1
    //   1729: dload #23
    //   1731: ldc2_w 0.2
    //   1734: dmul
    //   1735: dadd
    //   1736: dconst_1
    //   1737: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1740: pop
    //   1741: ldc2_w 0.8
    //   1744: dstore #25
    //   1746: iconst_0
    //   1747: istore #35
    //   1749: iload #35
    //   1751: dload #23
    //   1753: dconst_1
    //   1754: dadd
    //   1755: invokestatic round : (D)J
    //   1758: l2i
    //   1759: if_icmpge -> 1883
    //   1762: aload_0
    //   1763: instanceof net/minecraft/world/level/Level
    //   1766: ifeq -> 1869
    //   1769: aload_0
    //   1770: checkcast net/minecraft/world/level/Level
    //   1773: astore #36
    //   1775: aload #36
    //   1777: invokevirtual m_5776_ : ()Z
    //   1780: ifne -> 1829
    //   1783: aload #36
    //   1785: aconst_null
    //   1786: dload_1
    //   1787: dload_3
    //   1788: dload #5
    //   1790: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1793: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1796: new net/minecraft/resources/ResourceLocation
    //   1799: dup
    //   1800: ldc_w 'entity.generic.explode'
    //   1803: invokespecial <init> : (Ljava/lang/String;)V
    //   1806: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1811: checkcast net/minecraft/sounds/SoundEvent
    //   1814: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1817: ldc_w 1.2
    //   1820: dload #25
    //   1822: d2f
    //   1823: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1826: goto -> 1869
    //   1829: aload #36
    //   1831: dload_1
    //   1832: dload_3
    //   1833: dload #5
    //   1835: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1838: new net/minecraft/resources/ResourceLocation
    //   1841: dup
    //   1842: ldc_w 'entity.generic.explode'
    //   1845: invokespecial <init> : (Ljava/lang/String;)V
    //   1848: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1853: checkcast net/minecraft/sounds/SoundEvent
    //   1856: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1859: ldc_w 1.2
    //   1862: dload #25
    //   1864: d2f
    //   1865: iconst_0
    //   1866: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1869: dload #25
    //   1871: ldc2_w 0.1
    //   1874: dsub
    //   1875: dstore #25
    //   1877: iinc #35, 1
    //   1880: goto -> 1749
    //   1883: bipush #100
    //   1885: aload #7
    //   1887: instanceof net/minecraft/world/entity/LivingEntity
    //   1890: ifeq -> 1925
    //   1893: aload #7
    //   1895: checkcast net/minecraft/world/entity/LivingEntity
    //   1898: astore #35
    //   1900: aload #35
    //   1902: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1905: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1908: ifeq -> 1925
    //   1911: aload #35
    //   1913: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1916: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1919: invokevirtual m_19564_ : ()I
    //   1922: goto -> 1926
    //   1925: iconst_0
    //   1926: bipush #10
    //   1928: imul
    //   1929: iadd
    //   1930: i2d
    //   1931: dstore #15
    //   1933: aload_0
    //   1934: instanceof net/minecraft/server/level/ServerLevel
    //   1937: ifeq -> 2439
    //   1940: aload_0
    //   1941: checkcast net/minecraft/server/level/ServerLevel
    //   1944: astore #35
    //   1946: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENERGY_BALL_WHITE : Lnet/minecraftforge/registries/RegistryObject;
    //   1949: invokevirtual get : ()Ljava/lang/Object;
    //   1952: checkcast net/minecraft/world/entity/EntityType
    //   1955: aload #35
    //   1957: aconst_null
    //   1958: aconst_null
    //   1959: dload #9
    //   1961: dload #11
    //   1963: dload #13
    //   1965: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1968: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1971: iconst_0
    //   1972: iconst_0
    //   1973: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1976: astore #36
    //   1978: aload #36
    //   1980: ifnull -> 2439
    //   1983: aload #36
    //   1985: aload_0
    //   1986: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1991: invokeinterface m_188501_ : ()F
    //   1996: ldc_w 360.0
    //   1999: fmul
    //   2000: invokevirtual m_146922_ : (F)V
    //   2003: aload #7
    //   2005: aload #36
    //   2007: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   2010: aload #36
    //   2012: astore #37
    //   2014: aload #37
    //   2016: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2019: invokevirtual m_5776_ : ()Z
    //   2022: ifne -> 2117
    //   2025: aload #37
    //   2027: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2030: ifnull -> 2117
    //   2033: aload #37
    //   2035: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2038: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2041: new net/minecraft/commands/CommandSourceStack
    //   2044: dup
    //   2045: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2048: aload #37
    //   2050: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2053: aload #37
    //   2055: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2058: aload #37
    //   2060: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2063: instanceof net/minecraft/server/level/ServerLevel
    //   2066: ifeq -> 2080
    //   2069: aload #37
    //   2071: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2074: checkcast net/minecraft/server/level/ServerLevel
    //   2077: goto -> 2081
    //   2080: aconst_null
    //   2081: iconst_4
    //   2082: aload #37
    //   2084: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2087: invokeinterface getString : ()Ljava/lang/String;
    //   2092: aload #37
    //   2094: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2097: aload #37
    //   2099: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2102: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2105: aload #37
    //   2107: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2110: ldc_w 'data merge entity @s {NoAI:1b}'
    //   2113: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2116: pop
    //   2117: aload #36
    //   2119: astore #37
    //   2121: aload #37
    //   2123: aload #7
    //   2125: invokevirtual m_146908_ : ()F
    //   2128: invokevirtual m_146922_ : (F)V
    //   2131: aload #37
    //   2133: aload #7
    //   2135: invokevirtual m_146909_ : ()F
    //   2138: invokevirtual m_146926_ : (F)V
    //   2141: aload #37
    //   2143: aload #37
    //   2145: invokevirtual m_146908_ : ()F
    //   2148: invokevirtual m_5618_ : (F)V
    //   2151: aload #37
    //   2153: aload #37
    //   2155: invokevirtual m_146908_ : ()F
    //   2158: invokevirtual m_5616_ : (F)V
    //   2161: aload #37
    //   2163: aload #37
    //   2165: invokevirtual m_146908_ : ()F
    //   2168: putfield f_19859_ : F
    //   2171: aload #37
    //   2173: aload #37
    //   2175: invokevirtual m_146909_ : ()F
    //   2178: putfield f_19860_ : F
    //   2181: aload #37
    //   2183: instanceof net/minecraft/world/entity/LivingEntity
    //   2186: ifeq -> 2216
    //   2189: aload #37
    //   2191: checkcast net/minecraft/world/entity/LivingEntity
    //   2194: astore #38
    //   2196: aload #38
    //   2198: aload #38
    //   2200: invokevirtual m_146908_ : ()F
    //   2203: putfield f_20884_ : F
    //   2206: aload #38
    //   2208: aload #38
    //   2210: invokevirtual m_146908_ : ()F
    //   2213: putfield f_20886_ : F
    //   2216: aload #36
    //   2218: instanceof net/minecraft/world/entity/LivingEntity
    //   2221: ifeq -> 2258
    //   2224: aload #36
    //   2226: checkcast net/minecraft/world/entity/LivingEntity
    //   2229: astore #37
    //   2231: aload #37
    //   2233: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2236: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2239: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2242: ifeq -> 2258
    //   2245: aload #37
    //   2247: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2250: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2253: dload #15
    //   2255: invokevirtual m_22100_ : (D)V
    //   2258: aload #36
    //   2260: instanceof net/minecraft/world/entity/LivingEntity
    //   2263: ifeq -> 2281
    //   2266: aload #36
    //   2268: checkcast net/minecraft/world/entity/LivingEntity
    //   2271: astore #37
    //   2273: aload #37
    //   2275: dload #15
    //   2277: d2f
    //   2278: invokevirtual m_21153_ : (F)V
    //   2281: aload #36
    //   2283: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2286: ldc 'cnt3'
    //   2288: dconst_1
    //   2289: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2292: aload #36
    //   2294: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2297: ldc 'cnt6'
    //   2299: aload #7
    //   2301: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2304: ldc 'cnt6'
    //   2306: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2309: dconst_1
    //   2310: dmul
    //   2311: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2314: aload #36
    //   2316: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2319: ldc_w 'x_power'
    //   2322: aload #7
    //   2324: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2327: getfield f_82479_ : D
    //   2330: ldc2_w 3.75
    //   2333: dmul
    //   2334: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2337: aload #36
    //   2339: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2342: ldc_w 'y_power'
    //   2345: aload #7
    //   2347: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2350: getfield f_82480_ : D
    //   2353: ldc2_w 3.75
    //   2356: dmul
    //   2357: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2360: aload #36
    //   2362: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2365: ldc_w 'z_power'
    //   2368: aload #7
    //   2370: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2373: getfield f_82481_ : D
    //   2376: ldc2_w 3.75
    //   2379: dmul
    //   2380: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2383: aload #36
    //   2385: new net/minecraft/world/phys/Vec3
    //   2388: dup
    //   2389: aload #7
    //   2391: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2394: getfield f_82479_ : D
    //   2397: ldc2_w 3.75
    //   2400: dmul
    //   2401: aload #7
    //   2403: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2406: getfield f_82480_ : D
    //   2409: ldc2_w 3.75
    //   2412: dmul
    //   2413: aload #7
    //   2415: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2418: getfield f_82481_ : D
    //   2421: ldc2_w 3.75
    //   2424: dmul
    //   2425: invokespecial <init> : (DDD)V
    //   2428: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2431: aload #35
    //   2433: aload #36
    //   2435: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2438: pop
    //   2439: aload #7
    //   2441: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2444: ldc 'Damage'
    //   2446: ldc2_w 18.0
    //   2449: dconst_1
    //   2450: aload #7
    //   2452: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2455: ldc 'cnt6'
    //   2457: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2460: ldc2_w 0.1
    //   2463: dmul
    //   2464: dadd
    //   2465: dmul
    //   2466: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2469: aload #7
    //   2471: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2474: ldc_w 'Range'
    //   2477: ldc2_w 4.0
    //   2480: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2483: aload #7
    //   2485: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2488: ldc_w 'knockback'
    //   2491: ldc2_w 2.0
    //   2494: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2497: aload_0
    //   2498: dload #9
    //   2500: dload #11
    //   2502: dload #13
    //   2504: aload #7
    //   2506: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2509: iconst_0
    //   2510: istore #35
    //   2512: iload #35
    //   2514: ldc2_w 18.0
    //   2517: dload #33
    //   2519: dmul
    //   2520: d2i
    //   2521: if_icmpge -> 2650
    //   2524: aload_0
    //   2525: dconst_1
    //   2526: ldc2_w 90.0
    //   2529: dconst_0
    //   2530: ldc2_w 2.0
    //   2533: ldc2_w 8.0
    //   2536: aload #7
    //   2538: invokevirtual m_20185_ : ()D
    //   2541: aload #7
    //   2543: invokevirtual m_20185_ : ()D
    //   2546: aload #7
    //   2548: invokevirtual m_20186_ : ()D
    //   2551: aload #7
    //   2553: invokevirtual m_20186_ : ()D
    //   2556: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2559: dconst_0
    //   2560: ldc2_w 0.25
    //   2563: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2566: dadd
    //   2567: dconst_0
    //   2568: aload #7
    //   2570: invokevirtual m_20189_ : ()D
    //   2573: aload #7
    //   2575: invokevirtual m_20189_ : ()D
    //   2578: ldc_w 'minecraft:crit'
    //   2581: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2584: aload_0
    //   2585: dconst_1
    //   2586: ldc2_w 90.0
    //   2589: dconst_0
    //   2590: ldc2_w 2.0
    //   2593: ldc2_w 4.0
    //   2596: aload #7
    //   2598: invokevirtual m_20185_ : ()D
    //   2601: aload #7
    //   2603: invokevirtual m_20185_ : ()D
    //   2606: aload #7
    //   2608: invokevirtual m_20186_ : ()D
    //   2611: aload #7
    //   2613: invokevirtual m_20186_ : ()D
    //   2616: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2619: dconst_0
    //   2620: ldc2_w 0.25
    //   2623: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2626: dadd
    //   2627: dconst_0
    //   2628: aload #7
    //   2630: invokevirtual m_20189_ : ()D
    //   2633: aload #7
    //   2635: invokevirtual m_20189_ : ()D
    //   2638: ldc_w 'minecraft:cloud'
    //   2641: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2644: iinc #35, 1
    //   2647: goto -> 2512
    //   2650: aload_0
    //   2651: ldc2_w 36.0
    //   2654: dload #33
    //   2656: dmul
    //   2657: aload #7
    //   2659: invokevirtual m_146909_ : ()F
    //   2662: f2d
    //   2663: dconst_0
    //   2664: ldc2_w 2.0
    //   2667: ldc2_w 8.0
    //   2670: dload #9
    //   2672: dload #9
    //   2674: dload #11
    //   2676: dload #11
    //   2678: aload #7
    //   2680: invokevirtual m_146908_ : ()F
    //   2683: f2d
    //   2684: dload #13
    //   2686: dload #13
    //   2688: ldc_w 'minecraft:crit'
    //   2691: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2694: aload #7
    //   2696: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2699: ldc_w 'cnt4'
    //   2702: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2705: ldc2_w 4.0
    //   2708: dcmpl
    //   2709: ifle -> 2723
    //   2712: aload #7
    //   2714: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2717: ldc 'skill'
    //   2719: dconst_0
    //   2720: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2723: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #30	-> 0
    //   #31	-> 5
    //   #32	-> 6
    //   #33	-> 9
    //   #34	-> 12
    //   #35	-> 15
    //   #36	-> 18
    //   #37	-> 21
    //   #38	-> 24
    //   #39	-> 27
    //   #40	-> 30
    //   #41	-> 33
    //   #42	-> 36
    //   #43	-> 39
    //   #44	-> 42
    //   #45	-> 45
    //   #46	-> 48
    //   #47	-> 70
    //   #48	-> 96
    //   #49	-> 117
    //   #50	-> 124
    //   #51	-> 138
    //   #52	-> 149
    //   #53	-> 177
    //   #54	-> 214
    //   #55	-> 242
    //   #56	-> 260
    //   #57	-> 277
    //   #58	-> 303
    //   #59	-> 339
    //   #60	-> 354
    //   #61	-> 367
    //   #62	-> 375
    //   #64	-> 416
    //   #68	-> 451
    //   #69	-> 468
    //   #70	-> 481
    //   #72	-> 516
    //   #73	-> 529
    //   #75	-> 561
    //   #76	-> 578
    //   #77	-> 608
    //   #78	-> 619
    //   #79	-> 631
    //   #80	-> 668
    //   #81	-> 705
    //   #82	-> 740
    //   #83	-> 777
    //   #86	-> 788
    //   #87	-> 805
    //   #90	-> 816
    //   #91	-> 829
    //   #92	-> 855
    //   #93	-> 872
    //   #94	-> 893
    //   #95	-> 910
    //   #96	-> 926
    //   #97	-> 943
    //   #99	-> 959
    //   #100	-> 983
    //   #101	-> 1000
    //   #103	-> 1024
    //   #107	-> 1032
    //   #108	-> 1062
    //   #109	-> 1113
    //   #110	-> 1140
    //   #111	-> 1200
    //   #109	-> 1229
    //   #112	-> 1232
    //   #113	-> 1248
    //   #117	-> 1267
    //   #118	-> 1289
    //   #120	-> 1319
    //   #121	-> 1323
    //   #122	-> 1339
    //   #123	-> 1355
    //   #124	-> 1365
    //   #125	-> 1375
    //   #126	-> 1385
    //   #127	-> 1395
    //   #128	-> 1410
    //   #129	-> 1420
    //   #133	-> 1430
    //   #134	-> 1445
    //   #135	-> 1475
    //   #136	-> 1502
    //   #137	-> 1562
    //   #135	-> 1591
    //   #138	-> 1594
    //   #139	-> 1610
    //   #141	-> 1626
    //   #142	-> 1639
    //   #143	-> 1663
    //   #144	-> 1675
    //   #145	-> 1688
    //   #146	-> 1741
    //   #147	-> 1746
    //   #148	-> 1762
    //   #149	-> 1775
    //   #150	-> 1783
    //   #152	-> 1829
    //   #155	-> 1869
    //   #147	-> 1877
    //   #157	-> 1883
    //   #158	-> 1933
    //   #159	-> 1946
    //   #160	-> 1978
    //   #161	-> 1983
    //   #162	-> 2003
    //   #164	-> 2010
    //   #165	-> 2014
    //   #166	-> 2033
    //   #167	-> 2084
    //   #166	-> 2113
    //   #171	-> 2117
    //   #172	-> 2121
    //   #173	-> 2131
    //   #174	-> 2141
    //   #175	-> 2151
    //   #176	-> 2161
    //   #177	-> 2171
    //   #178	-> 2181
    //   #179	-> 2196
    //   #180	-> 2206
    //   #183	-> 2216
    //   #184	-> 2245
    //   #185	-> 2258
    //   #186	-> 2273
    //   #187	-> 2281
    //   #188	-> 2292
    //   #189	-> 2314
    //   #190	-> 2337
    //   #191	-> 2360
    //   #192	-> 2383
    //   #193	-> 2431
    //   #196	-> 2439
    //   #197	-> 2469
    //   #198	-> 2483
    //   #199	-> 2497
    //   #200	-> 2509
    //   #201	-> 2524
    //   #202	-> 2584
    //   #200	-> 2644
    //   #204	-> 2650
    //   #206	-> 2694
    //   #207	-> 2712
    //   #210	-> 2723
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   85	32	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   292	47	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   367	84	35	_level	Lnet/minecraft/world/level/Level;
    //   481	32	35	_level	Lnet/minecraft/server/level/ServerLevel;
    //   529	32	35	_level	Lnet/minecraft/server/level/ServerLevel;
    //   593	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   646	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   683	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   720	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   755	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   885	25	35	_level	Lnet/minecraft/world/level/Level;
    //   1047	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1128	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1155	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1182	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1215	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1304	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1410	20	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1323	107	36	_ent	Lnet/minecraft/world/entity/Entity;
    //   1460	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1490	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1517	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1544	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1577	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1688	53	35	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1775	94	36	_level	Lnet/minecraft/world/level/Level;
    //   1749	134	35	index0	I
    //   1900	25	35	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2014	103	37	_ent	Lnet/minecraft/world/entity/Entity;
    //   2196	20	38	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2121	95	37	_ent	Lnet/minecraft/world/entity/Entity;
    //   2231	27	37	_livingEntity103	Lnet/minecraft/world/entity/LivingEntity;
    //   2273	8	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1978	461	36	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1946	493	35	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2512	138	35	index1	I
    //   0	2724	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2724	1	x	D
    //   0	2724	3	y	D
    //   0	2724	5	z	D
    //   0	2724	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2715	8	rotate	Z
    //   12	2712	9	x_pos	D
    //   15	2709	11	y_pos	D
    //   18	2706	13	z_pos	D
    //   21	2703	15	HP	D
    //   24	2700	17	yaw	D
    //   27	2697	19	pitch	D
    //   30	2694	21	CNT6	D
    //   33	2691	23	damage	D
    //   36	2688	25	picth	D
    //   39	2685	27	y_power	D
    //   42	2682	29	z_power	D
    //   45	2679	31	x_power	D
    //   48	2676	33	range	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GraniteBlast2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */