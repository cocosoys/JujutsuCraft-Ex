package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIChojuroHandProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: dconst_0
    //   13: dstore #10
    //   15: dconst_0
    //   16: dstore #12
    //   18: dconst_0
    //   19: dstore #14
    //   21: dconst_0
    //   22: dstore #16
    //   24: dconst_0
    //   25: dstore #18
    //   27: dconst_0
    //   28: dstore #20
    //   30: dconst_0
    //   31: dstore #22
    //   33: dconst_0
    //   34: dstore #24
    //   36: dconst_0
    //   37: dstore #26
    //   39: dconst_0
    //   40: dstore #28
    //   42: dconst_0
    //   43: dstore #30
    //   45: dconst_0
    //   46: dstore #32
    //   48: dconst_0
    //   49: dstore #34
    //   51: aload #7
    //   53: fconst_0
    //   54: putfield f_19789_ : F
    //   57: aload #7
    //   59: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   62: ldc 'cnt1'
    //   64: aload #7
    //   66: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   69: ldc 'cnt1'
    //   71: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   74: dconst_1
    //   75: dadd
    //   76: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   79: aload #7
    //   81: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   84: ldc 'cnt1'
    //   86: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   89: dconst_1
    //   90: dcmpl
    //   91: ifne -> 277
    //   94: aload #7
    //   96: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   99: ldc 'skill'
    //   101: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   104: ldc2_w 400.0
    //   107: dcmpl
    //   108: iflt -> 277
    //   111: aload #7
    //   113: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   116: ldc 'skill'
    //   118: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   121: ldc2_w 500.0
    //   124: dcmpg
    //   125: ifge -> 277
    //   128: aload #7
    //   130: instanceof net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   133: ifeq -> 150
    //   136: aload #7
    //   138: checkcast net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   141: astore #36
    //   143: aload #36
    //   145: ldc 'ball_maximum'
    //   147: invokevirtual setTexture : (Ljava/lang/String;)V
    //   150: aload #7
    //   152: instanceof net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   155: ifeq -> 180
    //   158: aload #7
    //   160: checkcast net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   163: astore #36
    //   165: aload #36
    //   167: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   170: getstatic net/mcreator/jujutsucraft/entity/EntityHandEntity.DATA_Magma : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   173: iconst_1
    //   174: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   177: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   180: aload_0
    //   181: instanceof net/minecraft/world/level/Level
    //   184: ifeq -> 277
    //   187: aload_0
    //   188: checkcast net/minecraft/world/level/Level
    //   191: astore #36
    //   193: aload #36
    //   195: invokevirtual m_5776_ : ()Z
    //   198: ifne -> 242
    //   201: aload #36
    //   203: aconst_null
    //   204: dload_1
    //   205: dload_3
    //   206: dload #5
    //   208: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   211: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   214: new net/minecraft/resources/ResourceLocation
    //   217: dup
    //   218: ldc 'jujutsucraft:flame_explode'
    //   220: invokespecial <init> : (Ljava/lang/String;)V
    //   223: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   228: checkcast net/minecraft/sounds/SoundEvent
    //   231: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   234: fconst_1
    //   235: fconst_1
    //   236: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   239: goto -> 277
    //   242: aload #36
    //   244: dload_1
    //   245: dload_3
    //   246: dload #5
    //   248: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   251: new net/minecraft/resources/ResourceLocation
    //   254: dup
    //   255: ldc 'jujutsucraft:flame_explode'
    //   257: invokespecial <init> : (Ljava/lang/String;)V
    //   260: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   265: checkcast net/minecraft/sounds/SoundEvent
    //   268: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   271: fconst_1
    //   272: fconst_1
    //   273: iconst_0
    //   274: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   277: iconst_0
    //   278: istore #9
    //   280: dconst_1
    //   281: aload #7
    //   283: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   286: ldc 'cnt6'
    //   288: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   291: ldc2_w 0.1
    //   294: dmul
    //   295: dadd
    //   296: dstore #22
    //   298: fconst_2
    //   299: aload #7
    //   301: invokevirtual m_20206_ : ()F
    //   304: aload #7
    //   306: invokevirtual m_20205_ : ()F
    //   309: fadd
    //   310: fconst_1
    //   311: fmul
    //   312: fadd
    //   313: f2d
    //   314: dstore #12
    //   316: aload #7
    //   318: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   321: ldc 'x_power'
    //   323: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   326: ldc2_w 2.0
    //   329: invokestatic pow : (DD)D
    //   332: aload #7
    //   334: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   337: ldc 'y_power'
    //   339: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   342: ldc2_w 2.0
    //   345: invokestatic pow : (DD)D
    //   348: dadd
    //   349: aload #7
    //   351: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   354: ldc 'z_power'
    //   356: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   359: ldc2_w 2.0
    //   362: invokestatic pow : (DD)D
    //   365: dadd
    //   366: invokestatic sqrt : (D)D
    //   369: dstore #18
    //   371: aload #7
    //   373: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   376: ldc 'y_knockback'
    //   378: ldc2_w 0.5
    //   381: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   384: dload #18
    //   386: dconst_0
    //   387: dcmpl
    //   388: ifle -> 439
    //   391: aload #7
    //   393: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   396: ldc 'x_power'
    //   398: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   401: dload #18
    //   403: ddiv
    //   404: dstore #30
    //   406: aload #7
    //   408: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   411: ldc 'y_power'
    //   413: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   416: dload #18
    //   418: ddiv
    //   419: dstore #24
    //   421: aload #7
    //   423: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   426: ldc 'z_power'
    //   428: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   431: dload #18
    //   433: ddiv
    //   434: dstore #26
    //   436: goto -> 451
    //   439: dconst_1
    //   440: dstore #18
    //   442: dconst_0
    //   443: dstore #30
    //   445: dconst_1
    //   446: dstore #24
    //   448: dconst_0
    //   449: dstore #26
    //   451: aload #7
    //   453: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   456: ldc 'cnt1'
    //   458: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   461: ldc2_w 8.0
    //   464: dcmpg
    //   465: ifge -> 652
    //   468: aload #7
    //   470: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   473: ldc 'cnt1'
    //   475: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   478: dconst_1
    //   479: dcmpl
    //   480: ifne -> 2925
    //   483: aload #7
    //   485: invokevirtual m_20185_ : ()D
    //   488: dstore #14
    //   490: aload #7
    //   492: invokevirtual m_20186_ : ()D
    //   495: dstore #34
    //   497: aload #7
    //   499: invokevirtual m_20189_ : ()D
    //   502: dstore #16
    //   504: iconst_0
    //   505: istore #36
    //   507: iload #36
    //   509: ldc2_w 4.0
    //   512: dload #12
    //   514: ldc2_w 0.5
    //   517: dmul
    //   518: dadd
    //   519: d2i
    //   520: if_icmpge -> 649
    //   523: aload_0
    //   524: dload #14
    //   526: dload #34
    //   528: dload #16
    //   530: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   533: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   538: invokevirtual m_60815_ : ()Z
    //   541: ifeq -> 622
    //   544: aload_0
    //   545: dload #14
    //   547: dload #30
    //   549: dadd
    //   550: dload #34
    //   552: dload #24
    //   554: dadd
    //   555: dload #16
    //   557: dload #26
    //   559: dadd
    //   560: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   563: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   568: invokevirtual m_60815_ : ()Z
    //   571: ifne -> 622
    //   574: aload_0
    //   575: sipush #2001
    //   578: dload #14
    //   580: dload #30
    //   582: dadd
    //   583: dload #34
    //   585: dload #24
    //   587: dadd
    //   588: dload #16
    //   590: dload #26
    //   592: dadd
    //   593: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   596: aload_0
    //   597: dload #14
    //   599: dload #34
    //   601: dload #16
    //   603: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   606: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   611: invokestatic m_49956_ : (Lnet/minecraft/world/level/block/state/BlockState;)I
    //   614: invokeinterface m_46796_ : (ILnet/minecraft/core/BlockPos;I)V
    //   619: goto -> 649
    //   622: dload #14
    //   624: dload #30
    //   626: dadd
    //   627: dstore #14
    //   629: dload #34
    //   631: dload #24
    //   633: dadd
    //   634: dstore #34
    //   636: dload #16
    //   638: dload #26
    //   640: dadd
    //   641: dstore #16
    //   643: iinc #36, 1
    //   646: goto -> 507
    //   649: goto -> 2925
    //   652: aload #7
    //   654: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   657: ldc 'cnt2'
    //   659: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   662: dconst_0
    //   663: dcmpl
    //   664: ifne -> 2488
    //   667: iconst_0
    //   668: istore #8
    //   670: dload #12
    //   672: ldc2_w 18.0
    //   675: dcmpl
    //   676: ifle -> 990
    //   679: aload #7
    //   681: invokevirtual m_20185_ : ()D
    //   684: dstore #14
    //   686: aload #7
    //   688: invokevirtual m_20186_ : ()D
    //   691: dstore #34
    //   693: aload #7
    //   695: invokevirtual m_20189_ : ()D
    //   698: dstore #16
    //   700: iconst_0
    //   701: istore #36
    //   703: iload #36
    //   705: ldc2_w 4.0
    //   708: dload #12
    //   710: ldc2_w 0.5
    //   713: dmul
    //   714: dadd
    //   715: d2i
    //   716: if_icmpge -> 990
    //   719: aload_0
    //   720: dload #14
    //   722: dload #34
    //   724: dload #16
    //   726: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   729: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   734: invokevirtual m_60815_ : ()Z
    //   737: ifne -> 963
    //   740: aload_0
    //   741: dload #14
    //   743: dload #30
    //   745: dsub
    //   746: dload #34
    //   748: dload #24
    //   750: dsub
    //   751: dload #16
    //   753: dload #26
    //   755: dsub
    //   756: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   759: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   764: invokevirtual m_60815_ : ()Z
    //   767: ifeq -> 963
    //   770: aload_0
    //   771: instanceof net/minecraft/server/level/ServerLevel
    //   774: ifeq -> 808
    //   777: aload_0
    //   778: checkcast net/minecraft/server/level/ServerLevel
    //   781: astore #37
    //   783: aload #37
    //   785: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   788: dload #14
    //   790: dload #34
    //   792: dload #16
    //   794: dload #12
    //   796: d2i
    //   797: dload #12
    //   799: dload #12
    //   801: dload #12
    //   803: dconst_1
    //   804: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   807: pop
    //   808: aload #7
    //   810: instanceof net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   813: ifeq -> 884
    //   816: aload #7
    //   818: checkcast net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   821: astore #37
    //   823: aload #37
    //   825: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   828: getstatic net/mcreator/jujutsucraft/entity/EntityHandEntity.DATA_Magma : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   831: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   834: checkcast java/lang/Boolean
    //   837: invokevirtual booleanValue : ()Z
    //   840: ifeq -> 884
    //   843: aload_0
    //   844: instanceof net/minecraft/server/level/ServerLevel
    //   847: ifeq -> 881
    //   850: aload_0
    //   851: checkcast net/minecraft/server/level/ServerLevel
    //   854: astore #38
    //   856: aload #38
    //   858: getstatic net/minecraft/core/particles/ParticleTypes.f_123744_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   861: dload #14
    //   863: dload #34
    //   865: dload #16
    //   867: dload #12
    //   869: d2i
    //   870: dload #12
    //   872: dload #12
    //   874: dload #12
    //   876: dconst_1
    //   877: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   880: pop
    //   881: goto -> 922
    //   884: aload_0
    //   885: instanceof net/minecraft/server/level/ServerLevel
    //   888: ifeq -> 922
    //   891: aload_0
    //   892: checkcast net/minecraft/server/level/ServerLevel
    //   895: astore #38
    //   897: aload #38
    //   899: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   902: dload #14
    //   904: dload #34
    //   906: dload #16
    //   908: dload #12
    //   910: d2i
    //   911: dload #12
    //   913: dload #12
    //   915: dload #12
    //   917: dconst_1
    //   918: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   921: pop
    //   922: aload_0
    //   923: instanceof net/minecraft/world/level/Level
    //   926: ifeq -> 960
    //   929: aload_0
    //   930: checkcast net/minecraft/world/level/Level
    //   933: astore #37
    //   935: aload #37
    //   937: invokevirtual m_5776_ : ()Z
    //   940: ifne -> 960
    //   943: aload #37
    //   945: aconst_null
    //   946: dload #14
    //   948: dload #34
    //   950: dload #16
    //   952: fconst_0
    //   953: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   956: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   959: pop
    //   960: goto -> 990
    //   963: dload #14
    //   965: dload #30
    //   967: dadd
    //   968: dstore #14
    //   970: dload #34
    //   972: dload #24
    //   974: dadd
    //   975: dstore #34
    //   977: dload #16
    //   979: dload #26
    //   981: dadd
    //   982: dstore #16
    //   984: iinc #36, 1
    //   987: goto -> 703
    //   990: iconst_0
    //   991: istore #36
    //   993: iload #36
    //   995: dload #18
    //   997: ldc2_w 3.0
    //   1000: dmul
    //   1001: d2i
    //   1002: if_icmpge -> 1468
    //   1005: aload #7
    //   1007: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1010: ldc 'Damage'
    //   1012: ldc2_w 15.0
    //   1015: dload #22
    //   1017: dmul
    //   1018: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1021: aload #7
    //   1023: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1026: ldc 'knockback'
    //   1028: ldc2_w 0.25
    //   1031: dload #22
    //   1033: ldc2_w 2.0
    //   1036: invokestatic pow : (DD)D
    //   1039: dmul
    //   1040: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1043: aload #7
    //   1045: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1048: ldc 'Range'
    //   1050: dload #12
    //   1052: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1055: aload #7
    //   1057: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1060: ldc 'effect'
    //   1062: aload #7
    //   1064: instanceof net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   1067: ifeq -> 1102
    //   1070: aload #7
    //   1072: checkcast net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   1075: astore #37
    //   1077: aload #37
    //   1079: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1082: getstatic net/mcreator/jujutsucraft/entity/EntityHandEntity.DATA_Magma : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1085: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1088: checkcast java/lang/Boolean
    //   1091: invokevirtual booleanValue : ()Z
    //   1094: ifeq -> 1102
    //   1097: bipush #10
    //   1099: goto -> 1103
    //   1102: iconst_1
    //   1103: i2d
    //   1104: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1107: aload_0
    //   1108: aload #7
    //   1110: invokevirtual m_20185_ : ()D
    //   1113: aload #7
    //   1115: invokevirtual m_20186_ : ()D
    //   1118: aload #7
    //   1120: invokevirtual m_20206_ : ()F
    //   1123: f2d
    //   1124: ldc2_w 0.5
    //   1127: dmul
    //   1128: dadd
    //   1129: aload #7
    //   1131: invokevirtual m_20189_ : ()D
    //   1134: aload #7
    //   1136: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1139: aload #7
    //   1141: astore #37
    //   1143: aload #37
    //   1145: aload #7
    //   1147: invokevirtual m_20185_ : ()D
    //   1150: dload #30
    //   1152: dadd
    //   1153: aload #7
    //   1155: invokevirtual m_20186_ : ()D
    //   1158: dload #24
    //   1160: dadd
    //   1161: aload #7
    //   1163: invokevirtual m_20189_ : ()D
    //   1166: dload #26
    //   1168: dadd
    //   1169: invokevirtual m_6021_ : (DDD)V
    //   1172: aload #37
    //   1174: instanceof net/minecraft/server/level/ServerPlayer
    //   1177: ifeq -> 1229
    //   1180: aload #37
    //   1182: checkcast net/minecraft/server/level/ServerPlayer
    //   1185: astore #38
    //   1187: aload #38
    //   1189: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1192: aload #7
    //   1194: invokevirtual m_20185_ : ()D
    //   1197: dload #30
    //   1199: dadd
    //   1200: aload #7
    //   1202: invokevirtual m_20186_ : ()D
    //   1205: dload #24
    //   1207: dadd
    //   1208: aload #7
    //   1210: invokevirtual m_20189_ : ()D
    //   1213: dload #26
    //   1215: dadd
    //   1216: aload #37
    //   1218: invokevirtual m_146908_ : ()F
    //   1221: aload #37
    //   1223: invokevirtual m_146909_ : ()F
    //   1226: invokevirtual m_9774_ : (DDDFF)V
    //   1229: aload #7
    //   1231: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1234: ldc_w 'movement_amount'
    //   1237: aload #7
    //   1239: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1242: ldc_w 'movement_amount'
    //   1245: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1248: dconst_1
    //   1249: dadd
    //   1250: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1253: aload #7
    //   1255: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1258: ldc_w 'movement_amount'
    //   1261: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1264: dconst_1
    //   1265: dload #12
    //   1267: dmul
    //   1268: dcmpl
    //   1269: iflt -> 1462
    //   1272: aload_0
    //   1273: aload #7
    //   1275: invokevirtual m_20185_ : ()D
    //   1278: aload #7
    //   1280: invokevirtual m_20186_ : ()D
    //   1283: aload #7
    //   1285: invokevirtual m_20189_ : ()D
    //   1288: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1291: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1296: invokevirtual m_60815_ : ()Z
    //   1299: ifne -> 1462
    //   1302: iconst_1
    //   1303: istore #8
    //   1305: aload #7
    //   1307: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1310: ldc_w 'cnt_bullet_hit'
    //   1313: ldc2_w 15.0
    //   1316: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1319: aload_0
    //   1320: aload #7
    //   1322: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1325: aload #7
    //   1327: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1330: ldc 'Damage'
    //   1332: ldc2_w 15.0
    //   1335: dload #22
    //   1337: dmul
    //   1338: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1341: aload #7
    //   1343: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1346: ldc 'knockback'
    //   1348: ldc2_w 0.25
    //   1351: dload #22
    //   1353: ldc2_w 2.0
    //   1356: invokestatic pow : (DD)D
    //   1359: dmul
    //   1360: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1363: aload #7
    //   1365: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1368: ldc 'Range'
    //   1370: dload #12
    //   1372: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1375: aload #7
    //   1377: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1380: ldc 'effect'
    //   1382: aload #7
    //   1384: instanceof net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   1387: ifeq -> 1422
    //   1390: aload #7
    //   1392: checkcast net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   1395: astore #37
    //   1397: aload #37
    //   1399: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1402: getstatic net/mcreator/jujutsucraft/entity/EntityHandEntity.DATA_Magma : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1405: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1408: checkcast java/lang/Boolean
    //   1411: invokevirtual booleanValue : ()Z
    //   1414: ifeq -> 1422
    //   1417: bipush #10
    //   1419: goto -> 1423
    //   1422: iconst_1
    //   1423: i2d
    //   1424: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1427: aload_0
    //   1428: aload #7
    //   1430: invokevirtual m_20185_ : ()D
    //   1433: aload #7
    //   1435: invokevirtual m_20186_ : ()D
    //   1438: aload #7
    //   1440: invokevirtual m_20206_ : ()F
    //   1443: f2d
    //   1444: ldc2_w 0.5
    //   1447: dmul
    //   1448: dadd
    //   1449: aload #7
    //   1451: invokevirtual m_20189_ : ()D
    //   1454: aload #7
    //   1456: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1459: goto -> 1468
    //   1462: iinc #36, 1
    //   1465: goto -> 993
    //   1468: iload #8
    //   1470: ifeq -> 2482
    //   1473: aload #7
    //   1475: instanceof net/minecraft/world/entity/LivingEntity
    //   1478: ifeq -> 1497
    //   1481: aload #7
    //   1483: checkcast net/minecraft/world/entity/LivingEntity
    //   1486: astore #36
    //   1488: aload #36
    //   1490: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1493: iconst_1
    //   1494: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1497: aload #7
    //   1499: invokevirtual m_20185_ : ()D
    //   1502: dstore #14
    //   1504: aload #7
    //   1506: invokevirtual m_20186_ : ()D
    //   1509: dstore #34
    //   1511: aload #7
    //   1513: invokevirtual m_20189_ : ()D
    //   1516: dstore #16
    //   1518: iconst_0
    //   1519: istore #36
    //   1521: iload #36
    //   1523: dload #12
    //   1525: ldc2_w 0.5
    //   1528: dmul
    //   1529: d2i
    //   1530: if_icmpge -> 1822
    //   1533: dload #14
    //   1535: dload #30
    //   1537: dsub
    //   1538: dstore #14
    //   1540: dload #34
    //   1542: dload #24
    //   1544: dsub
    //   1545: dstore #34
    //   1547: dload #16
    //   1549: dload #26
    //   1551: dsub
    //   1552: dstore #16
    //   1554: aload_0
    //   1555: dload #14
    //   1557: dload #34
    //   1559: dload #16
    //   1561: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1564: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1569: invokevirtual m_60815_ : ()Z
    //   1572: ifeq -> 1816
    //   1575: aload_0
    //   1576: instanceof net/minecraft/world/level/Level
    //   1579: ifeq -> 1613
    //   1582: aload_0
    //   1583: checkcast net/minecraft/world/level/Level
    //   1586: astore #37
    //   1588: aload #37
    //   1590: invokevirtual m_5776_ : ()Z
    //   1593: ifne -> 1613
    //   1596: aload #37
    //   1598: aconst_null
    //   1599: dload #14
    //   1601: dload #34
    //   1603: dload #16
    //   1605: fconst_0
    //   1606: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1609: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1612: pop
    //   1613: aload_0
    //   1614: instanceof net/minecraft/server/level/ServerLevel
    //   1617: ifeq -> 1655
    //   1620: aload_0
    //   1621: checkcast net/minecraft/server/level/ServerLevel
    //   1624: astore #37
    //   1626: aload #37
    //   1628: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1631: dload #14
    //   1633: dload #34
    //   1635: dload #16
    //   1637: bipush #8
    //   1639: ldc2_w 0.5
    //   1642: ldc2_w 0.5
    //   1645: ldc2_w 0.5
    //   1648: ldc2_w 0.5
    //   1651: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1654: pop
    //   1655: aload #7
    //   1657: instanceof net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   1660: ifeq -> 1735
    //   1663: aload #7
    //   1665: checkcast net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   1668: astore #37
    //   1670: aload #37
    //   1672: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1675: getstatic net/mcreator/jujutsucraft/entity/EntityHandEntity.DATA_Magma : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1678: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1681: checkcast java/lang/Boolean
    //   1684: invokevirtual booleanValue : ()Z
    //   1687: ifeq -> 1735
    //   1690: aload_0
    //   1691: instanceof net/minecraft/server/level/ServerLevel
    //   1694: ifeq -> 1732
    //   1697: aload_0
    //   1698: checkcast net/minecraft/server/level/ServerLevel
    //   1701: astore #38
    //   1703: aload #38
    //   1705: getstatic net/minecraft/core/particles/ParticleTypes.f_123744_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1708: dload #14
    //   1710: dload #34
    //   1712: dload #16
    //   1714: bipush #8
    //   1716: ldc2_w 0.5
    //   1719: ldc2_w 0.5
    //   1722: ldc2_w 0.5
    //   1725: ldc2_w 0.5
    //   1728: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1731: pop
    //   1732: goto -> 1777
    //   1735: aload_0
    //   1736: instanceof net/minecraft/server/level/ServerLevel
    //   1739: ifeq -> 1777
    //   1742: aload_0
    //   1743: checkcast net/minecraft/server/level/ServerLevel
    //   1746: astore #38
    //   1748: aload #38
    //   1750: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1753: dload #14
    //   1755: dload #34
    //   1757: dload #16
    //   1759: bipush #8
    //   1761: ldc2_w 0.5
    //   1764: ldc2_w 0.5
    //   1767: ldc2_w 0.5
    //   1770: ldc2_w 0.5
    //   1773: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1776: pop
    //   1777: aload_0
    //   1778: sipush #2001
    //   1781: dload #14
    //   1783: dload #34
    //   1785: dload #16
    //   1787: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1790: aload_0
    //   1791: dload #14
    //   1793: dload #34
    //   1795: dload #16
    //   1797: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1800: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1805: invokestatic m_49956_ : (Lnet/minecraft/world/level/block/state/BlockState;)I
    //   1808: invokeinterface m_46796_ : (ILnet/minecraft/core/BlockPos;I)V
    //   1813: goto -> 1822
    //   1816: iinc #36, 1
    //   1819: goto -> 1521
    //   1822: aload #7
    //   1824: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1827: ldc_w 'x_pos'
    //   1830: dload #14
    //   1832: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1835: aload #7
    //   1837: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1840: ldc_w 'y_pos'
    //   1843: dload #34
    //   1845: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1848: aload #7
    //   1850: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1853: ldc_w 'z_pos'
    //   1856: dload #16
    //   1858: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1861: iconst_0
    //   1862: istore #36
    //   1864: iload #36
    //   1866: bipush #10
    //   1868: if_icmpge -> 2471
    //   1871: bipush #40
    //   1873: aload #7
    //   1875: instanceof net/minecraft/world/entity/LivingEntity
    //   1878: ifeq -> 1913
    //   1881: aload #7
    //   1883: checkcast net/minecraft/world/entity/LivingEntity
    //   1886: astore #37
    //   1888: aload #37
    //   1890: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1893: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1896: ifeq -> 1913
    //   1899: aload #37
    //   1901: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1904: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1907: invokevirtual m_19564_ : ()I
    //   1910: goto -> 1914
    //   1913: iconst_0
    //   1914: bipush #8
    //   1916: imul
    //   1917: iadd
    //   1918: i2d
    //   1919: dstore #10
    //   1921: invokestatic random : ()D
    //   1924: ldc2_w 720.0
    //   1927: dmul
    //   1928: invokestatic toRadians : (D)D
    //   1931: dstore #28
    //   1933: dload #12
    //   1935: ldc2_w 0.3
    //   1938: dmul
    //   1939: dstore #20
    //   1941: aload #7
    //   1943: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1946: ldc_w 'x_pos'
    //   1949: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1952: dload #28
    //   1954: invokestatic cos : (D)D
    //   1957: dload #20
    //   1959: dmul
    //   1960: dadd
    //   1961: dstore #14
    //   1963: aload #7
    //   1965: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1968: ldc_w 'y_pos'
    //   1971: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1974: dstore #34
    //   1976: aload #7
    //   1978: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1981: ldc_w 'z_pos'
    //   1984: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1987: dload #28
    //   1989: invokestatic sin : (D)D
    //   1992: dload #20
    //   1994: dmul
    //   1995: dadd
    //   1996: dstore #16
    //   1998: iconst_0
    //   1999: istore #37
    //   2001: iload #37
    //   2003: dload #12
    //   2005: ldc2_w 0.5
    //   2008: dmul
    //   2009: d2i
    //   2010: if_icmpge -> 2081
    //   2013: aload_0
    //   2014: dload #14
    //   2016: dload #34
    //   2018: dload #16
    //   2020: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2023: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   2028: invokevirtual m_60815_ : ()Z
    //   2031: ifeq -> 2043
    //   2034: dload #34
    //   2036: dconst_1
    //   2037: dadd
    //   2038: dstore #34
    //   2040: goto -> 2075
    //   2043: aload_0
    //   2044: dload #14
    //   2046: dload #34
    //   2048: dconst_1
    //   2049: dsub
    //   2050: dload #16
    //   2052: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2055: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   2060: invokevirtual m_60815_ : ()Z
    //   2063: ifeq -> 2069
    //   2066: goto -> 2081
    //   2069: dload #34
    //   2071: dconst_1
    //   2072: dsub
    //   2073: dstore #34
    //   2075: iinc #37, 1
    //   2078: goto -> 2001
    //   2081: aload #7
    //   2083: instanceof net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   2086: ifeq -> 2116
    //   2089: aload #7
    //   2091: checkcast net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   2094: astore #37
    //   2096: aload #37
    //   2098: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   2101: getstatic net/mcreator/jujutsucraft/entity/EntityHandEntity.DATA_Magma : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   2104: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   2107: checkcast java/lang/Boolean
    //   2110: invokevirtual booleanValue : ()Z
    //   2113: ifne -> 2465
    //   2116: aload_0
    //   2117: instanceof net/minecraft/server/level/ServerLevel
    //   2120: ifeq -> 2465
    //   2123: aload_0
    //   2124: checkcast net/minecraft/server/level/ServerLevel
    //   2127: astore #38
    //   2129: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ROCK_FRAGMENT : Lnet/minecraftforge/registries/RegistryObject;
    //   2132: invokevirtual get : ()Ljava/lang/Object;
    //   2135: checkcast net/minecraft/world/entity/EntityType
    //   2138: aload #38
    //   2140: aconst_null
    //   2141: aconst_null
    //   2142: dload #14
    //   2144: dload #34
    //   2146: dload #16
    //   2148: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2151: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   2154: iconst_0
    //   2155: iconst_0
    //   2156: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   2159: astore #39
    //   2161: aload #39
    //   2163: ifnull -> 2465
    //   2166: aload #39
    //   2168: aload_0
    //   2169: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   2174: invokeinterface m_188501_ : ()F
    //   2179: ldc_w 360.0
    //   2182: fmul
    //   2183: invokevirtual m_146922_ : (F)V
    //   2186: aload #7
    //   2188: aload #39
    //   2190: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   2193: aload #39
    //   2195: instanceof net/minecraft/world/entity/LivingEntity
    //   2198: ifeq -> 2235
    //   2201: aload #39
    //   2203: checkcast net/minecraft/world/entity/LivingEntity
    //   2206: astore #40
    //   2208: aload #40
    //   2210: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2213: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2216: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2219: ifeq -> 2235
    //   2222: aload #40
    //   2224: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2227: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2230: dload #10
    //   2232: invokevirtual m_22100_ : (D)V
    //   2235: aload #39
    //   2237: instanceof net/minecraft/world/entity/LivingEntity
    //   2240: ifeq -> 2258
    //   2243: aload #39
    //   2245: checkcast net/minecraft/world/entity/LivingEntity
    //   2248: astore #40
    //   2250: aload #40
    //   2252: dload #10
    //   2254: d2f
    //   2255: invokevirtual m_21153_ : (F)V
    //   2258: aload_0
    //   2259: aload #7
    //   2261: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2264: ldc_w 'OWNER_UUID'
    //   2267: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   2270: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   2273: instanceof net/minecraft/world/entity/LivingEntity
    //   2276: ifeq -> 2335
    //   2279: aload #39
    //   2281: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2284: ldc_w 'OWNER_UUID'
    //   2287: aload #7
    //   2289: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2292: ldc_w 'OWNER_UUID'
    //   2295: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   2298: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   2301: aload #7
    //   2303: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2306: ldc_w 'NameRanged'
    //   2309: dconst_0
    //   2310: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2313: aload #39
    //   2315: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2318: ldc_w 'NameRanged_ranged'
    //   2321: aload #7
    //   2323: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2326: ldc_w 'NameRanged_ranged'
    //   2329: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2332: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2335: aload #39
    //   2337: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2340: ldc 'skill'
    //   2342: aload #7
    //   2344: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2347: ldc 'skill'
    //   2349: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2352: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2355: aload #39
    //   2357: new net/minecraft/world/phys/Vec3
    //   2360: dup
    //   2361: invokestatic random : ()D
    //   2364: ldc2_w 0.5
    //   2367: dsub
    //   2368: ldc2_w 3.0
    //   2371: dmul
    //   2372: invokestatic random : ()D
    //   2375: ldc2_w 1.5
    //   2378: dmul
    //   2379: ldc2_w 0.75
    //   2382: dadd
    //   2383: invokestatic random : ()D
    //   2386: ldc2_w 0.5
    //   2389: dsub
    //   2390: ldc2_w 3.0
    //   2393: dmul
    //   2394: invokespecial <init> : (DDD)V
    //   2397: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2400: aload #39
    //   2402: instanceof net/minecraft/world/entity/LivingEntity
    //   2405: ifeq -> 2457
    //   2408: aload #39
    //   2410: checkcast net/minecraft/world/entity/LivingEntity
    //   2413: astore #40
    //   2415: aload #40
    //   2417: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2420: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2423: invokevirtual get : ()Ljava/lang/Object;
    //   2426: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2429: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2432: ifeq -> 2457
    //   2435: aload #40
    //   2437: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2440: invokevirtual get : ()Ljava/lang/Object;
    //   2443: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2446: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2449: dconst_1
    //   2450: invokestatic random : ()D
    //   2453: dadd
    //   2454: invokevirtual m_22100_ : (D)V
    //   2457: aload #38
    //   2459: aload #39
    //   2461: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2464: pop
    //   2465: iinc #36, 1
    //   2468: goto -> 1864
    //   2471: aload #7
    //   2473: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2476: ldc 'cnt2'
    //   2478: dconst_1
    //   2479: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2482: iconst_1
    //   2483: istore #9
    //   2485: goto -> 2925
    //   2488: aload #7
    //   2490: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2493: ldc 'cnt2'
    //   2495: aload #7
    //   2497: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2500: ldc 'cnt2'
    //   2502: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2505: dconst_1
    //   2506: dadd
    //   2507: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2510: aload #7
    //   2512: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2515: ldc_w 'cnt3'
    //   2518: aload #7
    //   2520: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2523: ldc_w 'cnt3'
    //   2526: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2529: dconst_1
    //   2530: dadd
    //   2531: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2534: aload #7
    //   2536: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2539: ldc_w 'cnt3'
    //   2542: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2545: ldc2_w 120.0
    //   2548: dcmpl
    //   2549: ifle -> 2659
    //   2552: aload #7
    //   2554: astore #36
    //   2556: aload #36
    //   2558: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2561: invokevirtual m_5776_ : ()Z
    //   2564: ifne -> 2659
    //   2567: aload #36
    //   2569: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2572: ifnull -> 2659
    //   2575: aload #36
    //   2577: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2580: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2583: new net/minecraft/commands/CommandSourceStack
    //   2586: dup
    //   2587: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2590: aload #36
    //   2592: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2595: aload #36
    //   2597: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2600: aload #36
    //   2602: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2605: instanceof net/minecraft/server/level/ServerLevel
    //   2608: ifeq -> 2622
    //   2611: aload #36
    //   2613: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2616: checkcast net/minecraft/server/level/ServerLevel
    //   2619: goto -> 2623
    //   2622: aconst_null
    //   2623: iconst_4
    //   2624: aload #36
    //   2626: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2629: invokeinterface getString : ()Ljava/lang/String;
    //   2634: aload #36
    //   2636: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2639: aload #36
    //   2641: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2644: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2647: aload #36
    //   2649: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2652: ldc_w 'kill @s'
    //   2655: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2658: pop
    //   2659: aload #7
    //   2661: instanceof net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   2664: ifeq -> 2925
    //   2667: aload #7
    //   2669: checkcast net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   2672: astore #36
    //   2674: aload #36
    //   2676: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   2679: getstatic net/mcreator/jujutsucraft/entity/EntityHandEntity.DATA_Magma : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   2682: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   2685: checkcast java/lang/Boolean
    //   2688: invokevirtual booleanValue : ()Z
    //   2691: ifeq -> 2925
    //   2694: aload #7
    //   2696: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2699: ldc_w 'cnt3'
    //   2702: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2705: ldc2_w 20.0
    //   2708: dcmpl
    //   2709: ifle -> 2925
    //   2712: aload #7
    //   2714: astore #37
    //   2716: aload #37
    //   2718: aload #7
    //   2720: invokevirtual m_20185_ : ()D
    //   2723: dconst_0
    //   2724: dadd
    //   2725: aload #7
    //   2727: invokevirtual m_20186_ : ()D
    //   2730: ldc2_w 0.5
    //   2733: dsub
    //   2734: aload #7
    //   2736: invokevirtual m_20189_ : ()D
    //   2739: dconst_0
    //   2740: dadd
    //   2741: invokevirtual m_6021_ : (DDD)V
    //   2744: aload #37
    //   2746: instanceof net/minecraft/server/level/ServerPlayer
    //   2749: ifeq -> 2800
    //   2752: aload #37
    //   2754: checkcast net/minecraft/server/level/ServerPlayer
    //   2757: astore #38
    //   2759: aload #38
    //   2761: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2764: aload #7
    //   2766: invokevirtual m_20185_ : ()D
    //   2769: dconst_0
    //   2770: dadd
    //   2771: aload #7
    //   2773: invokevirtual m_20186_ : ()D
    //   2776: ldc2_w 0.5
    //   2779: dsub
    //   2780: aload #7
    //   2782: invokevirtual m_20189_ : ()D
    //   2785: dconst_0
    //   2786: dadd
    //   2787: aload #37
    //   2789: invokevirtual m_146908_ : ()F
    //   2792: aload #37
    //   2794: invokevirtual m_146909_ : ()F
    //   2797: invokevirtual m_9774_ : (DDDFF)V
    //   2800: aload #7
    //   2802: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2805: ldc_w 'cnt3'
    //   2808: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2811: ldc2_w 60.0
    //   2814: dcmpl
    //   2815: ifle -> 2925
    //   2818: aload #7
    //   2820: astore #37
    //   2822: aload #37
    //   2824: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2827: invokevirtual m_5776_ : ()Z
    //   2830: ifne -> 2925
    //   2833: aload #37
    //   2835: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2838: ifnull -> 2925
    //   2841: aload #37
    //   2843: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2846: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2849: new net/minecraft/commands/CommandSourceStack
    //   2852: dup
    //   2853: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2856: aload #37
    //   2858: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2861: aload #37
    //   2863: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2866: aload #37
    //   2868: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2871: instanceof net/minecraft/server/level/ServerLevel
    //   2874: ifeq -> 2888
    //   2877: aload #37
    //   2879: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2882: checkcast net/minecraft/server/level/ServerLevel
    //   2885: goto -> 2889
    //   2888: aconst_null
    //   2889: iconst_4
    //   2890: aload #37
    //   2892: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2895: invokeinterface getString : ()Ljava/lang/String;
    //   2900: aload #37
    //   2902: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2905: aload #37
    //   2907: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2910: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2913: aload #37
    //   2915: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2918: ldc_w 'kill @s'
    //   2921: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2924: pop
    //   2925: aload #7
    //   2927: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2930: ldc_w 'move'
    //   2933: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2936: dconst_0
    //   2937: dcmpl
    //   2938: ifne -> 3215
    //   2941: iload #9
    //   2943: ifeq -> 3215
    //   2946: aload #7
    //   2948: new net/minecraft/world/phys/Vec3
    //   2951: dup
    //   2952: dload #30
    //   2954: dload #24
    //   2956: dload #26
    //   2958: invokespecial <init> : (DDD)V
    //   2961: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2964: aload #7
    //   2966: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2969: ldc 'Damage'
    //   2971: ldc2_w 15.0
    //   2974: dload #22
    //   2976: dmul
    //   2977: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2980: aload #7
    //   2982: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2985: ldc 'effect'
    //   2987: aload #7
    //   2989: instanceof net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   2992: ifeq -> 3027
    //   2995: aload #7
    //   2997: checkcast net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   3000: astore #36
    //   3002: aload #36
    //   3004: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   3007: getstatic net/mcreator/jujutsucraft/entity/EntityHandEntity.DATA_Magma : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   3010: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   3013: checkcast java/lang/Boolean
    //   3016: invokevirtual booleanValue : ()Z
    //   3019: ifeq -> 3027
    //   3022: bipush #10
    //   3024: goto -> 3028
    //   3027: iconst_1
    //   3028: i2d
    //   3029: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3032: aload #7
    //   3034: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3037: ldc 'knockback'
    //   3039: ldc2_w 0.01
    //   3042: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3045: aload #7
    //   3047: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3050: ldc 'Range'
    //   3052: dload #12
    //   3054: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3057: aload_0
    //   3058: aload #7
    //   3060: invokevirtual m_20185_ : ()D
    //   3063: aload #7
    //   3065: invokevirtual m_20186_ : ()D
    //   3068: aload #7
    //   3070: invokevirtual m_20206_ : ()F
    //   3073: f2d
    //   3074: ldc2_w 0.5
    //   3077: dmul
    //   3078: dadd
    //   3079: aload #7
    //   3081: invokevirtual m_20189_ : ()D
    //   3084: aload #7
    //   3086: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3089: aload #7
    //   3091: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3094: ldc_w 'BlockDamage'
    //   3097: ldc2_w 6.0
    //   3100: dload #22
    //   3102: dmul
    //   3103: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3106: aload #7
    //   3108: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3111: ldc_w 'BlockRange'
    //   3114: ldc2_w 0.5
    //   3117: dload #12
    //   3119: dmul
    //   3120: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3123: aload #7
    //   3125: instanceof net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   3128: ifeq -> 3171
    //   3131: aload #7
    //   3133: checkcast net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   3136: astore #36
    //   3138: aload #36
    //   3140: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   3143: getstatic net/mcreator/jujutsucraft/entity/EntityHandEntity.DATA_Magma : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   3146: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   3149: checkcast java/lang/Boolean
    //   3152: invokevirtual booleanValue : ()Z
    //   3155: ifeq -> 3171
    //   3158: aload #7
    //   3160: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3163: ldc 'effect'
    //   3165: ldc2_w 3.0
    //   3168: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3171: aload #7
    //   3173: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3176: ldc_w 'noParticle'
    //   3179: iconst_1
    //   3180: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3183: aload_0
    //   3184: aload #7
    //   3186: invokevirtual m_20185_ : ()D
    //   3189: aload #7
    //   3191: invokevirtual m_20186_ : ()D
    //   3194: aload #7
    //   3196: invokevirtual m_20206_ : ()F
    //   3199: f2d
    //   3200: ldc2_w 0.5
    //   3203: dmul
    //   3204: dadd
    //   3205: aload #7
    //   3207: invokevirtual m_20189_ : ()D
    //   3210: aload #7
    //   3212: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3215: aload #7
    //   3217: invokevirtual m_6084_ : ()Z
    //   3220: ifne -> 3700
    //   3223: aload #7
    //   3225: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   3228: dstore #32
    //   3230: aload #7
    //   3232: invokevirtual m_20185_ : ()D
    //   3235: dstore #14
    //   3237: aload #7
    //   3239: invokevirtual m_20186_ : ()D
    //   3242: aload #7
    //   3244: invokevirtual m_20206_ : ()F
    //   3247: f2d
    //   3248: ldc2_w 0.5
    //   3251: dmul
    //   3252: dadd
    //   3253: dstore #34
    //   3255: aload #7
    //   3257: invokevirtual m_20189_ : ()D
    //   3260: dstore #16
    //   3262: aload_0
    //   3263: sipush #2001
    //   3266: dload #14
    //   3268: dload #34
    //   3270: dload #16
    //   3272: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3275: aload #7
    //   3277: instanceof net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   3280: ifeq -> 3319
    //   3283: aload #7
    //   3285: checkcast net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   3288: astore #36
    //   3290: aload #36
    //   3292: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   3295: getstatic net/mcreator/jujutsucraft/entity/EntityHandEntity.DATA_Magma : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   3298: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   3301: checkcast java/lang/Boolean
    //   3304: invokevirtual booleanValue : ()Z
    //   3307: ifeq -> 3319
    //   3310: getstatic net/minecraft/world/level/block/Blocks.f_50450_ : Lnet/minecraft/world/level/block/Block;
    //   3313: invokevirtual m_49966_ : ()Lnet/minecraft/world/level/block/state/BlockState;
    //   3316: goto -> 3325
    //   3319: getstatic net/minecraft/world/level/block/Blocks.f_50652_ : Lnet/minecraft/world/level/block/Block;
    //   3322: invokevirtual m_49966_ : ()Lnet/minecraft/world/level/block/state/BlockState;
    //   3325: invokestatic m_49956_ : (Lnet/minecraft/world/level/block/state/BlockState;)I
    //   3328: invokeinterface m_46796_ : (ILnet/minecraft/core/BlockPos;I)V
    //   3333: aload #7
    //   3335: invokevirtual m_6084_ : ()Z
    //   3338: ifne -> 3577
    //   3341: aload #7
    //   3343: instanceof net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   3346: ifeq -> 3447
    //   3349: aload #7
    //   3351: checkcast net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   3354: astore #36
    //   3356: aload #36
    //   3358: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   3361: getstatic net/mcreator/jujutsucraft/entity/EntityHandEntity.DATA_Magma : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   3364: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   3367: checkcast java/lang/Boolean
    //   3370: invokevirtual booleanValue : ()Z
    //   3373: ifeq -> 3447
    //   3376: aload_0
    //   3377: instanceof net/minecraft/server/level/ServerLevel
    //   3380: ifeq -> 3444
    //   3383: aload_0
    //   3384: checkcast net/minecraft/server/level/ServerLevel
    //   3387: astore #37
    //   3389: aload #37
    //   3391: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_MAGMA : Lnet/minecraftforge/registries/RegistryObject;
    //   3394: invokevirtual get : ()Ljava/lang/Object;
    //   3397: checkcast net/minecraft/core/particles/SimpleParticleType
    //   3400: dload #14
    //   3402: dload #34
    //   3404: dload #16
    //   3406: ldc2_w 10.0
    //   3409: dload #32
    //   3411: dmul
    //   3412: dload #32
    //   3414: dmul
    //   3415: d2i
    //   3416: ldc2_w 0.25
    //   3419: dload #32
    //   3421: dmul
    //   3422: ldc2_w 0.25
    //   3425: dload #32
    //   3427: dmul
    //   3428: ldc2_w 0.25
    //   3431: dload #32
    //   3433: dmul
    //   3434: ldc2_w 0.25
    //   3437: dload #32
    //   3439: dmul
    //   3440: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3443: pop
    //   3444: goto -> 3509
    //   3447: aload_0
    //   3448: instanceof net/minecraft/server/level/ServerLevel
    //   3451: ifeq -> 3509
    //   3454: aload_0
    //   3455: checkcast net/minecraft/server/level/ServerLevel
    //   3458: astore #37
    //   3460: aload #37
    //   3462: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   3465: dload #14
    //   3467: dload #34
    //   3469: dload #16
    //   3471: ldc2_w 20.0
    //   3474: dload #32
    //   3476: dmul
    //   3477: dload #32
    //   3479: dmul
    //   3480: d2i
    //   3481: ldc2_w 0.25
    //   3484: dload #32
    //   3486: dmul
    //   3487: ldc2_w 0.25
    //   3490: dload #32
    //   3492: dmul
    //   3493: ldc2_w 0.25
    //   3496: dload #32
    //   3498: dmul
    //   3499: ldc2_w 0.25
    //   3502: dload #32
    //   3504: dmul
    //   3505: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3508: pop
    //   3509: aload_0
    //   3510: instanceof net/minecraft/server/level/ServerLevel
    //   3513: ifeq -> 3577
    //   3516: aload_0
    //   3517: checkcast net/minecraft/server/level/ServerLevel
    //   3520: astore #36
    //   3522: aload #36
    //   3524: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BIG_SMOKE : Lnet/minecraftforge/registries/RegistryObject;
    //   3527: invokevirtual get : ()Ljava/lang/Object;
    //   3530: checkcast net/minecraft/core/particles/SimpleParticleType
    //   3533: dload #14
    //   3535: dload #34
    //   3537: dload #16
    //   3539: ldc2_w 20.0
    //   3542: dload #32
    //   3544: dmul
    //   3545: dload #32
    //   3547: dmul
    //   3548: d2i
    //   3549: ldc2_w 0.25
    //   3552: dload #32
    //   3554: dmul
    //   3555: ldc2_w 0.25
    //   3558: dload #32
    //   3560: dmul
    //   3561: ldc2_w 0.25
    //   3564: dload #32
    //   3566: dmul
    //   3567: ldc2_w 0.25
    //   3570: dload #32
    //   3572: dmul
    //   3573: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3576: pop
    //   3577: aload #7
    //   3579: astore #36
    //   3581: aload #36
    //   3583: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3586: invokevirtual m_5776_ : ()Z
    //   3589: ifne -> 3684
    //   3592: aload #36
    //   3594: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3597: ifnull -> 3684
    //   3600: aload #36
    //   3602: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3605: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   3608: new net/minecraft/commands/CommandSourceStack
    //   3611: dup
    //   3612: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   3615: aload #36
    //   3617: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3620: aload #36
    //   3622: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   3625: aload #36
    //   3627: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3630: instanceof net/minecraft/server/level/ServerLevel
    //   3633: ifeq -> 3647
    //   3636: aload #36
    //   3638: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3641: checkcast net/minecraft/server/level/ServerLevel
    //   3644: goto -> 3648
    //   3647: aconst_null
    //   3648: iconst_4
    //   3649: aload #36
    //   3651: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   3654: invokeinterface getString : ()Ljava/lang/String;
    //   3659: aload #36
    //   3661: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   3664: aload #36
    //   3666: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3669: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3672: aload #36
    //   3674: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   3677: ldc_w 'kill @s'
    //   3680: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   3683: pop
    //   3684: aload #7
    //   3686: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3689: invokevirtual m_5776_ : ()Z
    //   3692: ifne -> 3700
    //   3695: aload #7
    //   3697: invokevirtual m_146870_ : ()V
    //   3700: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #33	-> 0
    //   #34	-> 5
    //   #35	-> 6
    //   #36	-> 9
    //   #37	-> 12
    //   #38	-> 15
    //   #39	-> 18
    //   #40	-> 21
    //   #41	-> 24
    //   #42	-> 27
    //   #43	-> 30
    //   #44	-> 33
    //   #45	-> 36
    //   #46	-> 39
    //   #47	-> 42
    //   #48	-> 45
    //   #49	-> 48
    //   #50	-> 51
    //   #51	-> 57
    //   #52	-> 79
    //   #53	-> 94
    //   #54	-> 128
    //   #55	-> 143
    //   #56	-> 150
    //   #57	-> 165
    //   #58	-> 180
    //   #59	-> 193
    //   #60	-> 201
    //   #62	-> 242
    //   #67	-> 277
    //   #68	-> 280
    //   #69	-> 298
    //   #70	-> 316
    //   #71	-> 371
    //   #72	-> 384
    //   #73	-> 391
    //   #74	-> 406
    //   #75	-> 421
    //   #77	-> 439
    //   #78	-> 442
    //   #79	-> 445
    //   #80	-> 448
    //   #82	-> 451
    //   #83	-> 468
    //   #84	-> 483
    //   #85	-> 490
    //   #86	-> 497
    //   #87	-> 504
    //   #88	-> 523
    //   #89	-> 574
    //   #90	-> 619
    //   #92	-> 622
    //   #93	-> 629
    //   #94	-> 636
    //   #87	-> 643
    //   #99	-> 652
    //   #100	-> 667
    //   #101	-> 670
    //   #102	-> 679
    //   #103	-> 686
    //   #104	-> 693
    //   #105	-> 700
    //   #106	-> 719
    //   #107	-> 770
    //   #108	-> 783
    //   #109	-> 808
    //   #110	-> 843
    //   #111	-> 856
    //   #113	-> 884
    //   #114	-> 897
    //   #116	-> 922
    //   #117	-> 943
    //   #118	-> 960
    //   #120	-> 963
    //   #121	-> 970
    //   #122	-> 977
    //   #105	-> 984
    //   #125	-> 990
    //   #126	-> 1005
    //   #127	-> 1021
    //   #128	-> 1043
    //   #129	-> 1055
    //   #130	-> 1107
    //   #132	-> 1139
    //   #133	-> 1143
    //   #134	-> 1172
    //   #135	-> 1187
    //   #137	-> 1229
    //   #138	-> 1253
    //   #139	-> 1272
    //   #140	-> 1302
    //   #141	-> 1305
    //   #142	-> 1319
    //   #143	-> 1325
    //   #144	-> 1341
    //   #145	-> 1363
    //   #146	-> 1375
    //   #147	-> 1427
    //   #148	-> 1459
    //   #125	-> 1462
    //   #152	-> 1468
    //   #153	-> 1473
    //   #154	-> 1488
    //   #155	-> 1497
    //   #156	-> 1504
    //   #157	-> 1511
    //   #158	-> 1518
    //   #159	-> 1533
    //   #160	-> 1540
    //   #161	-> 1547
    //   #162	-> 1554
    //   #163	-> 1575
    //   #164	-> 1596
    //   #165	-> 1613
    //   #166	-> 1626
    //   #167	-> 1655
    //   #168	-> 1690
    //   #169	-> 1703
    //   #171	-> 1735
    //   #172	-> 1748
    //   #174	-> 1777
    //   #175	-> 1813
    //   #158	-> 1816
    //   #178	-> 1822
    //   #179	-> 1835
    //   #180	-> 1848
    //   #181	-> 1861
    //   #182	-> 1871
    //   #183	-> 1921
    //   #184	-> 1933
    //   #185	-> 1941
    //   #186	-> 1963
    //   #187	-> 1976
    //   #188	-> 1998
    //   #189	-> 2013
    //   #190	-> 2034
    //   #192	-> 2043
    //   #193	-> 2066
    //   #195	-> 2069
    //   #188	-> 2075
    //   #199	-> 2081
    //   #200	-> 2116
    //   #201	-> 2129
    //   #202	-> 2161
    //   #203	-> 2166
    //   #204	-> 2186
    //   #205	-> 2193
    //   #206	-> 2222
    //   #207	-> 2235
    //   #208	-> 2250
    //   #209	-> 2258
    //   #210	-> 2279
    //   #211	-> 2301
    //   #212	-> 2313
    //   #214	-> 2335
    //   #215	-> 2355
    //   #216	-> 2400
    //   #217	-> 2435
    //   #218	-> 2457
    //   #181	-> 2465
    //   #223	-> 2471
    //   #225	-> 2482
    //   #227	-> 2488
    //   #228	-> 2510
    //   #229	-> 2534
    //   #231	-> 2552
    //   #232	-> 2556
    //   #233	-> 2575
    //   #234	-> 2626
    //   #233	-> 2655
    //   #238	-> 2659
    //   #239	-> 2694
    //   #241	-> 2712
    //   #242	-> 2716
    //   #243	-> 2744
    //   #244	-> 2759
    //   #246	-> 2800
    //   #248	-> 2818
    //   #249	-> 2822
    //   #250	-> 2841
    //   #251	-> 2892
    //   #250	-> 2921
    //   #259	-> 2925
    //   #260	-> 2941
    //   #261	-> 2946
    //   #262	-> 2964
    //   #263	-> 2980
    //   #264	-> 3032
    //   #265	-> 3045
    //   #266	-> 3057
    //   #267	-> 3089
    //   #268	-> 3106
    //   #269	-> 3123
    //   #270	-> 3158
    //   #272	-> 3171
    //   #273	-> 3183
    //   #276	-> 3215
    //   #277	-> 3223
    //   #278	-> 3230
    //   #279	-> 3237
    //   #280	-> 3255
    //   #281	-> 3262
    //   #282	-> 3275
    //   #281	-> 3328
    //   #283	-> 3333
    //   #284	-> 3341
    //   #285	-> 3376
    //   #286	-> 3389
    //   #289	-> 3447
    //   #290	-> 3460
    //   #292	-> 3509
    //   #293	-> 3522
    //   #297	-> 3577
    //   #298	-> 3581
    //   #299	-> 3600
    //   #300	-> 3651
    //   #299	-> 3680
    //   #303	-> 3684
    //   #304	-> 3695
    //   #306	-> 3700
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   143	7	36	animatable	Lnet/mcreator/jujutsucraft/entity/EntityHandEntity;
    //   165	15	36	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/EntityHandEntity;
    //   193	84	36	_level	Lnet/minecraft/world/level/Level;
    //   507	142	36	index0	I
    //   783	25	37	_level	Lnet/minecraft/server/level/ServerLevel;
    //   856	25	38	_level	Lnet/minecraft/server/level/ServerLevel;
    //   823	61	37	_datEntL35	Lnet/mcreator/jujutsucraft/entity/EntityHandEntity;
    //   897	25	38	_level	Lnet/minecraft/server/level/ServerLevel;
    //   935	25	37	_level	Lnet/minecraft/world/level/Level;
    //   703	287	36	index1	I
    //   1077	25	37	_datEntL42	Lnet/mcreator/jujutsucraft/entity/EntityHandEntity;
    //   1187	42	38	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   1143	86	37	_ent	Lnet/minecraft/world/entity/Entity;
    //   1397	25	37	_datEntL63	Lnet/mcreator/jujutsucraft/entity/EntityHandEntity;
    //   993	475	36	index2	I
    //   1488	9	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1588	25	37	_level	Lnet/minecraft/world/level/Level;
    //   1626	29	37	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1703	29	38	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1670	65	37	_datEntL76	Lnet/mcreator/jujutsucraft/entity/EntityHandEntity;
    //   1748	29	38	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1521	301	36	index3	I
    //   1888	25	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2001	80	37	index5	I
    //   2096	20	37	_datEntL90	Lnet/mcreator/jujutsucraft/entity/EntityHandEntity;
    //   2208	27	40	_livingEntity93	Lnet/minecraft/world/entity/LivingEntity;
    //   2250	8	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2415	42	40	_livingEntity112	Lnet/minecraft/world/entity/LivingEntity;
    //   2161	304	39	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   2129	336	38	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1864	607	36	index4	I
    //   2556	103	36	_ent	Lnet/minecraft/world/entity/Entity;
    //   2759	41	38	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2716	84	37	_ent	Lnet/minecraft/world/entity/Entity;
    //   2822	103	37	_ent	Lnet/minecraft/world/entity/Entity;
    //   2674	251	36	_datEntL121	Lnet/mcreator/jujutsucraft/entity/EntityHandEntity;
    //   3002	25	36	_datEntL132	Lnet/mcreator/jujutsucraft/entity/EntityHandEntity;
    //   3138	33	36	_datEntL142	Lnet/mcreator/jujutsucraft/entity/EntityHandEntity;
    //   3290	29	36	_datEntL154	Lnet/mcreator/jujutsucraft/entity/EntityHandEntity;
    //   3389	55	37	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3356	91	36	_datEntL157	Lnet/mcreator/jujutsucraft/entity/EntityHandEntity;
    //   3460	49	37	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3522	55	36	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3581	103	36	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	3701	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3701	1	x	D
    //   0	3701	3	y	D
    //   0	3701	5	z	D
    //   0	3701	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	3692	8	logic_a	Z
    //   12	3689	9	attack	Z
    //   15	3686	10	HP	D
    //   18	3683	12	range	D
    //   21	3680	14	x_pos	D
    //   24	3677	16	z_pos	D
    //   27	3674	18	speed	D
    //   30	3671	20	dis	D
    //   33	3668	22	CNT6	D
    //   36	3665	24	y_power	D
    //   39	3662	26	z_power	D
    //   42	3659	28	rad	D
    //   45	3656	30	x_power	D
    //   48	3653	32	entity_size	D
    //   51	3650	34	y_pos	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIChojuroHandProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */