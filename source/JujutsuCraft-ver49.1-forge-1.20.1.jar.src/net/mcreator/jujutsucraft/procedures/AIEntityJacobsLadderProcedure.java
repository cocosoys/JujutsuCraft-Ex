package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIEntityJacobsLadderProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: aconst_null
    //   6: astore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: dconst_0
    //   10: dstore #4
    //   12: dconst_0
    //   13: dstore #6
    //   15: dconst_0
    //   16: dstore #8
    //   18: dconst_0
    //   19: dstore #10
    //   21: dconst_0
    //   22: dstore #12
    //   24: dconst_0
    //   25: dstore #14
    //   27: dconst_0
    //   28: dstore #16
    //   30: dconst_0
    //   31: dstore #18
    //   33: dconst_0
    //   34: dstore #20
    //   36: dconst_1
    //   37: aload_1
    //   38: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   41: ldc 'cnt6'
    //   43: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   46: ldc2_w 0.1
    //   49: dmul
    //   50: dadd
    //   51: dstore #4
    //   53: aload_1
    //   54: new net/minecraft/world/phys/Vec3
    //   57: dup
    //   58: dconst_0
    //   59: dconst_0
    //   60: dconst_0
    //   61: invokespecial <init> : (DDD)V
    //   64: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   67: aload_1
    //   68: invokevirtual m_20185_ : ()D
    //   71: dstore #12
    //   73: aload_1
    //   74: invokevirtual m_20186_ : ()D
    //   77: dstore #14
    //   79: aload_1
    //   80: invokevirtual m_20189_ : ()D
    //   83: dstore #16
    //   85: aload_1
    //   86: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   89: ldc 'cnt3'
    //   91: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   94: dconst_0
    //   95: dcmpl
    //   96: ifne -> 799
    //   99: iconst_0
    //   100: istore_3
    //   101: aload_0
    //   102: aload_1
    //   103: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   106: ifeq -> 630
    //   109: aload_0
    //   110: aload_1
    //   111: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   114: ldc 'OWNER_UUID'
    //   116: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   119: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   122: astore_2
    //   123: aload_2
    //   124: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   127: ldc 'skill'
    //   129: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   132: dconst_0
    //   133: dcmpl
    //   134: ifle -> 630
    //   137: aload_2
    //   138: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   141: ldc 'cnt1'
    //   143: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   146: ldc2_w 10.0
    //   149: dcmpg
    //   150: ifgt -> 630
    //   153: iconst_1
    //   154: istore_3
    //   155: aload_1
    //   156: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   159: ldc 'cnt6'
    //   161: aload_1
    //   162: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   165: ldc 'cnt6'
    //   167: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   170: aload_2
    //   171: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   174: ldc 'cnt6'
    //   176: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   179: invokestatic max : (DD)D
    //   182: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   185: aload_1
    //   186: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   189: ldc 'cnt6'
    //   191: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   194: ldc2_w 5.0
    //   197: dcmpl
    //   198: iflt -> 257
    //   201: aload_0
    //   202: instanceof net/minecraft/server/level/ServerLevel
    //   205: ifeq -> 257
    //   208: aload_0
    //   209: checkcast net/minecraft/server/level/ServerLevel
    //   212: astore #22
    //   214: aload #22
    //   216: getstatic net/minecraft/core/particles/ParticleTypes.f_123747_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   219: aload_1
    //   220: invokevirtual m_20185_ : ()D
    //   223: aload_1
    //   224: invokevirtual m_20186_ : ()D
    //   227: aload_1
    //   228: invokevirtual m_20189_ : ()D
    //   231: bipush #10
    //   233: aload_1
    //   234: invokevirtual m_20205_ : ()F
    //   237: f2d
    //   238: ldc2_w 0.1
    //   241: dmul
    //   242: dconst_0
    //   243: aload_1
    //   244: invokevirtual m_20205_ : ()F
    //   247: f2d
    //   248: ldc2_w 0.1
    //   251: dmul
    //   252: dconst_0
    //   253: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   256: pop
    //   257: aload_1
    //   258: instanceof net/minecraft/world/entity/LivingEntity
    //   261: ifeq -> 375
    //   264: aload_1
    //   265: checkcast net/minecraft/world/entity/LivingEntity
    //   268: astore #22
    //   270: aload #22
    //   272: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   275: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   278: invokevirtual get : ()Ljava/lang/Object;
    //   281: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   284: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   287: ifeq -> 375
    //   290: aload #22
    //   292: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   295: invokevirtual get : ()Ljava/lang/Object;
    //   298: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   301: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   304: aload_1
    //   305: instanceof net/minecraft/world/entity/LivingEntity
    //   308: ifeq -> 357
    //   311: aload_1
    //   312: checkcast net/minecraft/world/entity/LivingEntity
    //   315: astore #23
    //   317: aload #23
    //   319: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   322: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   325: invokevirtual get : ()Ljava/lang/Object;
    //   328: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   331: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   334: ifeq -> 357
    //   337: aload #23
    //   339: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   342: invokevirtual get : ()Ljava/lang/Object;
    //   345: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   348: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   351: invokevirtual m_22115_ : ()D
    //   354: goto -> 358
    //   357: dconst_0
    //   358: aload_1
    //   359: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   362: ldc 'cnt6'
    //   364: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   367: dconst_1
    //   368: dadd
    //   369: invokestatic max : (DD)D
    //   372: invokevirtual m_22100_ : (D)V
    //   375: aload_1
    //   376: invokevirtual m_20185_ : ()D
    //   379: dstore #12
    //   381: aload_1
    //   382: invokevirtual m_20186_ : ()D
    //   385: dstore #14
    //   387: aload_1
    //   388: invokevirtual m_20189_ : ()D
    //   391: dstore #16
    //   393: aload_1
    //   394: invokevirtual m_20185_ : ()D
    //   397: aload_2
    //   398: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   401: ldc 'x_pos'
    //   403: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   406: aload_1
    //   407: invokevirtual m_20185_ : ()D
    //   410: dsub
    //   411: invokestatic abs : (D)D
    //   414: ldc2_w 0.25
    //   417: invokestatic min : (DD)D
    //   420: aload_2
    //   421: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   424: ldc 'x_pos'
    //   426: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   429: aload_1
    //   430: invokevirtual m_20185_ : ()D
    //   433: dcmpl
    //   434: ifle -> 441
    //   437: iconst_1
    //   438: goto -> 442
    //   441: iconst_m1
    //   442: i2d
    //   443: dmul
    //   444: dadd
    //   445: dstore #12
    //   447: aload_1
    //   448: invokevirtual m_20186_ : ()D
    //   451: aload_2
    //   452: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   455: ldc 'y_pos'
    //   457: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   460: ldc2_w 16.0
    //   463: dadd
    //   464: ldc2_w 8.0
    //   467: dload #4
    //   469: dmul
    //   470: dadd
    //   471: aload_1
    //   472: invokevirtual m_20186_ : ()D
    //   475: dsub
    //   476: invokestatic abs : (D)D
    //   479: ldc2_w 0.25
    //   482: invokestatic min : (DD)D
    //   485: aload_2
    //   486: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   489: ldc 'y_pos'
    //   491: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   494: ldc2_w 16.0
    //   497: dadd
    //   498: ldc2_w 8.0
    //   501: dload #4
    //   503: dmul
    //   504: dadd
    //   505: aload_1
    //   506: invokevirtual m_20186_ : ()D
    //   509: dcmpl
    //   510: ifle -> 517
    //   513: iconst_1
    //   514: goto -> 518
    //   517: iconst_m1
    //   518: i2d
    //   519: dmul
    //   520: dadd
    //   521: dstore #14
    //   523: aload_1
    //   524: invokevirtual m_20189_ : ()D
    //   527: aload_2
    //   528: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   531: ldc 'z_pos'
    //   533: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   536: aload_1
    //   537: invokevirtual m_20189_ : ()D
    //   540: dsub
    //   541: invokestatic abs : (D)D
    //   544: ldc2_w 0.25
    //   547: invokestatic min : (DD)D
    //   550: aload_2
    //   551: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   554: ldc 'z_pos'
    //   556: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   559: aload_1
    //   560: invokevirtual m_20189_ : ()D
    //   563: dcmpl
    //   564: ifle -> 571
    //   567: iconst_1
    //   568: goto -> 572
    //   571: iconst_m1
    //   572: i2d
    //   573: dmul
    //   574: dadd
    //   575: dstore #16
    //   577: aload_1
    //   578: astore #22
    //   580: aload #22
    //   582: dload #12
    //   584: dload #14
    //   586: dload #16
    //   588: invokevirtual m_6021_ : (DDD)V
    //   591: aload #22
    //   593: instanceof net/minecraft/server/level/ServerPlayer
    //   596: ifeq -> 630
    //   599: aload #22
    //   601: checkcast net/minecraft/server/level/ServerPlayer
    //   604: astore #23
    //   606: aload #23
    //   608: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   611: dload #12
    //   613: dload #14
    //   615: dload #16
    //   617: aload #22
    //   619: invokevirtual m_146908_ : ()F
    //   622: aload #22
    //   624: invokevirtual m_146909_ : ()F
    //   627: invokevirtual m_9774_ : (DDDFF)V
    //   630: iload_3
    //   631: ifne -> 2159
    //   634: aload_1
    //   635: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   638: ldc 'cnt3'
    //   640: dconst_1
    //   641: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   644: aload_1
    //   645: invokevirtual m_20185_ : ()D
    //   648: dstore #12
    //   650: aload_1
    //   651: invokevirtual m_20186_ : ()D
    //   654: dstore #14
    //   656: aload_1
    //   657: invokevirtual m_20189_ : ()D
    //   660: dstore #16
    //   662: aload_1
    //   663: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   666: ldc 'cnt_bullet_hit'
    //   668: ldc2_w 15.0
    //   671: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   674: aload_0
    //   675: aload_1
    //   676: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   679: aload_1
    //   680: invokevirtual m_20185_ : ()D
    //   683: dload #12
    //   685: dcmpl
    //   686: ifne -> 709
    //   689: aload_1
    //   690: invokevirtual m_20186_ : ()D
    //   693: dload #14
    //   695: dcmpl
    //   696: ifne -> 709
    //   699: aload_1
    //   700: invokevirtual m_20189_ : ()D
    //   703: dload #16
    //   705: dcmpl
    //   706: ifeq -> 2159
    //   709: aload_1
    //   710: astore #22
    //   712: aload #22
    //   714: aload_1
    //   715: invokevirtual m_20185_ : ()D
    //   718: aload_1
    //   719: invokevirtual m_20186_ : ()D
    //   722: ldc2_w 16.0
    //   725: dadd
    //   726: ldc2_w 8.0
    //   729: dload #4
    //   731: dmul
    //   732: dadd
    //   733: aload_1
    //   734: invokevirtual m_20189_ : ()D
    //   737: invokevirtual m_6021_ : (DDD)V
    //   740: aload #22
    //   742: instanceof net/minecraft/server/level/ServerPlayer
    //   745: ifeq -> 796
    //   748: aload #22
    //   750: checkcast net/minecraft/server/level/ServerPlayer
    //   753: astore #23
    //   755: aload #23
    //   757: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   760: aload_1
    //   761: invokevirtual m_20185_ : ()D
    //   764: aload_1
    //   765: invokevirtual m_20186_ : ()D
    //   768: ldc2_w 16.0
    //   771: dadd
    //   772: ldc2_w 8.0
    //   775: dload #4
    //   777: dmul
    //   778: dadd
    //   779: aload_1
    //   780: invokevirtual m_20189_ : ()D
    //   783: aload #22
    //   785: invokevirtual m_146908_ : ()F
    //   788: aload #22
    //   790: invokevirtual m_146909_ : ()F
    //   793: invokevirtual m_9774_ : (DDDFF)V
    //   796: goto -> 2159
    //   799: aload_1
    //   800: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   803: ldc 'cnt1'
    //   805: aload_1
    //   806: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   809: ldc 'cnt1'
    //   811: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   814: dconst_1
    //   815: dadd
    //   816: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   819: aload_1
    //   820: invokevirtual m_20205_ : ()F
    //   823: f2d
    //   824: ldc2_w 0.5
    //   827: dmul
    //   828: dstore #10
    //   830: aload_1
    //   831: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   834: ldc 'cnt1'
    //   836: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   839: ldc2_w 10.0
    //   842: dcmpg
    //   843: ifge -> 1410
    //   846: aload_0
    //   847: instanceof net/minecraft/server/level/ServerLevel
    //   850: ifeq -> 885
    //   853: aload_0
    //   854: checkcast net/minecraft/server/level/ServerLevel
    //   857: astore #22
    //   859: aload #22
    //   861: getstatic net/minecraft/core/particles/ParticleTypes.f_123747_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   864: aload_1
    //   865: invokevirtual m_20185_ : ()D
    //   868: aload_1
    //   869: invokevirtual m_20186_ : ()D
    //   872: aload_1
    //   873: invokevirtual m_20189_ : ()D
    //   876: iconst_5
    //   877: dconst_1
    //   878: dconst_1
    //   879: dconst_1
    //   880: dconst_0
    //   881: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   884: pop
    //   885: aload_1
    //   886: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   889: ldc 'cnt1'
    //   891: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   894: ldc2_w 7.0
    //   897: dcmpg
    //   898: ifgt -> 2159
    //   901: iconst_0
    //   902: istore #22
    //   904: iload #22
    //   906: sipush #128
    //   909: if_icmpge -> 947
    //   912: aload_0
    //   913: dload #12
    //   915: dload #14
    //   917: dconst_1
    //   918: dsub
    //   919: dload #16
    //   921: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   924: invokeinterface m_46859_ : (Lnet/minecraft/core/BlockPos;)Z
    //   929: ifne -> 935
    //   932: goto -> 947
    //   935: dload #14
    //   937: dconst_1
    //   938: dsub
    //   939: dstore #14
    //   941: iinc #22, 1
    //   944: goto -> 904
    //   947: dload #14
    //   949: dstore #18
    //   951: iconst_0
    //   952: istore #22
    //   954: iload #22
    //   956: sipush #128
    //   959: if_icmpge -> 1407
    //   962: invokestatic random : ()D
    //   965: ldc2_w 720.0
    //   968: dmul
    //   969: invokestatic toRadians : (D)D
    //   972: dstore #8
    //   974: invokestatic random : ()D
    //   977: ldc2_w 0.5
    //   980: dsub
    //   981: ldc2_w 32.0
    //   984: dmul
    //   985: dload #4
    //   987: dmul
    //   988: dstore #6
    //   990: aload_1
    //   991: invokevirtual m_20185_ : ()D
    //   994: dload #8
    //   996: invokestatic sin : (D)D
    //   999: dload #6
    //   1001: dmul
    //   1002: dadd
    //   1003: dstore #12
    //   1005: aload_1
    //   1006: invokevirtual m_20189_ : ()D
    //   1009: dload #8
    //   1011: invokestatic cos : (D)D
    //   1014: dload #6
    //   1016: dmul
    //   1017: dadd
    //   1018: dstore #16
    //   1020: dload #18
    //   1022: invokestatic random : ()D
    //   1025: aload_1
    //   1026: invokevirtual m_20186_ : ()D
    //   1029: dload #18
    //   1031: dsub
    //   1032: dmul
    //   1033: dadd
    //   1034: dstore #14
    //   1036: aload_0
    //   1037: dload #12
    //   1039: dload #14
    //   1041: dload #16
    //   1043: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1046: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1051: invokevirtual m_60815_ : ()Z
    //   1054: ifne -> 1401
    //   1057: aload_0
    //   1058: instanceof net/minecraft/server/level/ServerLevel
    //   1061: ifeq -> 1356
    //   1064: aload_0
    //   1065: checkcast net/minecraft/server/level/ServerLevel
    //   1068: astore #23
    //   1070: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_JACOBS_LADDER_ANGEL : Lnet/minecraftforge/registries/RegistryObject;
    //   1073: invokevirtual get : ()Ljava/lang/Object;
    //   1076: checkcast net/minecraft/world/entity/EntityType
    //   1079: aload #23
    //   1081: aconst_null
    //   1082: aconst_null
    //   1083: dload #12
    //   1085: dload #14
    //   1087: dload #16
    //   1089: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1092: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1095: iconst_0
    //   1096: iconst_0
    //   1097: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1100: astore #24
    //   1102: aload #24
    //   1104: ifnull -> 1356
    //   1107: aload #24
    //   1109: aload_0
    //   1110: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1115: invokeinterface m_188501_ : ()F
    //   1120: ldc_w 360.0
    //   1123: fmul
    //   1124: invokevirtual m_146922_ : (F)V
    //   1127: aload_1
    //   1128: aload #24
    //   1130: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1133: aload #24
    //   1135: astore #25
    //   1137: aload #25
    //   1139: dload #8
    //   1141: invokestatic toDegrees : (D)D
    //   1144: d2f
    //   1145: invokevirtual m_146922_ : (F)V
    //   1148: aload #25
    //   1150: fconst_0
    //   1151: invokevirtual m_146926_ : (F)V
    //   1154: aload #25
    //   1156: aload #25
    //   1158: invokevirtual m_146908_ : ()F
    //   1161: invokevirtual m_5618_ : (F)V
    //   1164: aload #25
    //   1166: aload #25
    //   1168: invokevirtual m_146908_ : ()F
    //   1171: invokevirtual m_5616_ : (F)V
    //   1174: aload #25
    //   1176: aload #25
    //   1178: invokevirtual m_146908_ : ()F
    //   1181: putfield f_19859_ : F
    //   1184: aload #25
    //   1186: aload #25
    //   1188: invokevirtual m_146909_ : ()F
    //   1191: putfield f_19860_ : F
    //   1194: aload #25
    //   1196: instanceof net/minecraft/world/entity/LivingEntity
    //   1199: ifeq -> 1229
    //   1202: aload #25
    //   1204: checkcast net/minecraft/world/entity/LivingEntity
    //   1207: astore #26
    //   1209: aload #26
    //   1211: aload #26
    //   1213: invokevirtual m_146908_ : ()F
    //   1216: putfield f_20884_ : F
    //   1219: aload #26
    //   1221: aload #26
    //   1223: invokevirtual m_146908_ : ()F
    //   1226: putfield f_20886_ : F
    //   1229: aload #24
    //   1231: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1234: ldc_w 'Damage'
    //   1237: dconst_1
    //   1238: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1241: aload #24
    //   1243: astore #25
    //   1245: aload #25
    //   1247: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1250: invokevirtual m_5776_ : ()Z
    //   1253: ifne -> 1348
    //   1256: aload #25
    //   1258: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1261: ifnull -> 1348
    //   1264: aload #25
    //   1266: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1269: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1272: new net/minecraft/commands/CommandSourceStack
    //   1275: dup
    //   1276: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1279: aload #25
    //   1281: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1284: aload #25
    //   1286: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1289: aload #25
    //   1291: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1294: instanceof net/minecraft/server/level/ServerLevel
    //   1297: ifeq -> 1311
    //   1300: aload #25
    //   1302: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1305: checkcast net/minecraft/server/level/ServerLevel
    //   1308: goto -> 1312
    //   1311: aconst_null
    //   1312: iconst_4
    //   1313: aload #25
    //   1315: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1318: invokeinterface getString : ()Ljava/lang/String;
    //   1323: aload #25
    //   1325: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1328: aload #25
    //   1330: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1333: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1336: aload #25
    //   1338: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1341: ldc_w 'data merge entity @s {Invulnerable:1b}'
    //   1344: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1347: pop
    //   1348: aload #23
    //   1350: aload #24
    //   1352: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1355: pop
    //   1356: aload_0
    //   1357: instanceof net/minecraft/server/level/ServerLevel
    //   1360: ifeq -> 1398
    //   1363: aload_0
    //   1364: checkcast net/minecraft/server/level/ServerLevel
    //   1367: astore #23
    //   1369: aload #23
    //   1371: getstatic net/minecraft/core/particles/ParticleTypes.f_123810_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1374: dload #12
    //   1376: dload #14
    //   1378: dload #16
    //   1380: bipush #15
    //   1382: ldc2_w 0.25
    //   1385: ldc2_w 0.25
    //   1388: ldc2_w 0.25
    //   1391: ldc2_w 0.1
    //   1394: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1397: pop
    //   1398: goto -> 1407
    //   1401: iinc #22, 1
    //   1404: goto -> 954
    //   1407: goto -> 2159
    //   1410: aload_1
    //   1411: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1414: ldc_w 'cnt2'
    //   1417: aload_1
    //   1418: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1421: ldc_w 'cnt2'
    //   1424: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1427: dconst_1
    //   1428: dadd
    //   1429: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1432: aload_1
    //   1433: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1436: ldc_w 'cnt2'
    //   1439: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1442: ldc2_w 25.0
    //   1445: dcmpg
    //   1446: ifge -> 2128
    //   1449: aload_1
    //   1450: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1453: ldc_w 'cnt2'
    //   1456: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1459: dconst_1
    //   1460: aload_1
    //   1461: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1464: ldc 'cnt6'
    //   1466: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1469: dadd
    //   1470: ldc2_w 5.0
    //   1473: invokestatic min : (DD)D
    //   1476: dcmpg
    //   1477: ifgt -> 1734
    //   1480: aload_0
    //   1481: instanceof net/minecraft/world/level/Level
    //   1484: ifeq -> 1607
    //   1487: aload_0
    //   1488: checkcast net/minecraft/world/level/Level
    //   1491: astore #22
    //   1493: aload #22
    //   1495: invokevirtual m_5776_ : ()Z
    //   1498: ifne -> 1557
    //   1501: aload #22
    //   1503: aconst_null
    //   1504: aload_1
    //   1505: invokevirtual m_20185_ : ()D
    //   1508: aload_1
    //   1509: invokevirtual m_20186_ : ()D
    //   1512: aload_1
    //   1513: invokevirtual m_20189_ : ()D
    //   1516: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1519: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1522: new net/minecraft/resources/ResourceLocation
    //   1525: dup
    //   1526: ldc_w 'entity.lightning_bolt.impact'
    //   1529: invokespecial <init> : (Ljava/lang/String;)V
    //   1532: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1537: checkcast net/minecraft/sounds/SoundEvent
    //   1540: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1543: ldc2_w 2.0
    //   1546: dload #4
    //   1548: dmul
    //   1549: d2f
    //   1550: fconst_1
    //   1551: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1554: goto -> 1607
    //   1557: aload #22
    //   1559: aload_1
    //   1560: invokevirtual m_20185_ : ()D
    //   1563: aload_1
    //   1564: invokevirtual m_20186_ : ()D
    //   1567: aload_1
    //   1568: invokevirtual m_20189_ : ()D
    //   1571: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1574: new net/minecraft/resources/ResourceLocation
    //   1577: dup
    //   1578: ldc_w 'entity.lightning_bolt.impact'
    //   1581: invokespecial <init> : (Ljava/lang/String;)V
    //   1584: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1589: checkcast net/minecraft/sounds/SoundEvent
    //   1592: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1595: ldc2_w 2.0
    //   1598: dload #4
    //   1600: dmul
    //   1601: d2f
    //   1602: fconst_1
    //   1603: iconst_0
    //   1604: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1607: aload_0
    //   1608: instanceof net/minecraft/world/level/Level
    //   1611: ifeq -> 1734
    //   1614: aload_0
    //   1615: checkcast net/minecraft/world/level/Level
    //   1618: astore #22
    //   1620: aload #22
    //   1622: invokevirtual m_5776_ : ()Z
    //   1625: ifne -> 1684
    //   1628: aload #22
    //   1630: aconst_null
    //   1631: aload_1
    //   1632: invokevirtual m_20185_ : ()D
    //   1635: aload_1
    //   1636: invokevirtual m_20186_ : ()D
    //   1639: aload_1
    //   1640: invokevirtual m_20189_ : ()D
    //   1643: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1646: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1649: new net/minecraft/resources/ResourceLocation
    //   1652: dup
    //   1653: ldc_w 'entity.lightning_bolt.thunder'
    //   1656: invokespecial <init> : (Ljava/lang/String;)V
    //   1659: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1664: checkcast net/minecraft/sounds/SoundEvent
    //   1667: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1670: ldc2_w 2.0
    //   1673: dload #4
    //   1675: dmul
    //   1676: d2f
    //   1677: fconst_1
    //   1678: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1681: goto -> 1734
    //   1684: aload #22
    //   1686: aload_1
    //   1687: invokevirtual m_20185_ : ()D
    //   1690: aload_1
    //   1691: invokevirtual m_20186_ : ()D
    //   1694: aload_1
    //   1695: invokevirtual m_20189_ : ()D
    //   1698: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1701: new net/minecraft/resources/ResourceLocation
    //   1704: dup
    //   1705: ldc_w 'entity.lightning_bolt.thunder'
    //   1708: invokespecial <init> : (Ljava/lang/String;)V
    //   1711: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1716: checkcast net/minecraft/sounds/SoundEvent
    //   1719: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1722: ldc2_w 2.0
    //   1725: dload #4
    //   1727: dmul
    //   1728: d2f
    //   1729: fconst_1
    //   1730: iconst_0
    //   1731: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1734: dconst_1
    //   1735: dload #4
    //   1737: dmul
    //   1738: dstore #10
    //   1740: iconst_0
    //   1741: istore #22
    //   1743: iload #22
    //   1745: bipush #8
    //   1747: if_icmpge -> 2128
    //   1750: aload_1
    //   1751: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1754: ldc_w 'Damage'
    //   1757: ldc2_w 25.0
    //   1760: aload_1
    //   1761: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1764: ldc_w 'cnt2'
    //   1767: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1770: ldc2_w 0.01
    //   1773: dmul
    //   1774: dadd
    //   1775: dload #4
    //   1777: dmul
    //   1778: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1781: aload_1
    //   1782: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1785: ldc_w 'Range'
    //   1788: ldc2_w 16.0
    //   1791: dload #4
    //   1793: dmul
    //   1794: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1797: aload_1
    //   1798: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1801: ldc_w 'knockback'
    //   1804: ldc2_w 0.25
    //   1807: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1810: aload_1
    //   1811: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1814: ldc_w 'effectConfirm'
    //   1817: ldc2_w 4.0
    //   1820: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1823: aload_1
    //   1824: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1827: ldc_w 'ignore'
    //   1830: iconst_1
    //   1831: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1834: aload_0
    //   1835: dload #12
    //   1837: dload #14
    //   1839: dload #16
    //   1841: aload_1
    //   1842: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1845: iconst_0
    //   1846: istore #23
    //   1848: iload #23
    //   1850: iconst_4
    //   1851: if_icmpge -> 2122
    //   1854: aload_0
    //   1855: instanceof net/minecraft/server/level/ServerLevel
    //   1858: ifeq -> 1981
    //   1861: aload_0
    //   1862: checkcast net/minecraft/server/level/ServerLevel
    //   1865: astore #24
    //   1867: aload #24
    //   1869: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1872: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1875: new net/minecraft/commands/CommandSourceStack
    //   1878: dup
    //   1879: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1882: new net/minecraft/world/phys/Vec3
    //   1885: dup
    //   1886: dload #12
    //   1888: dload #14
    //   1890: dload #16
    //   1892: invokespecial <init> : (DDD)V
    //   1895: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   1898: aload #24
    //   1900: iconst_4
    //   1901: ldc_w ''
    //   1904: ldc_w ''
    //   1907: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1910: aload #24
    //   1912: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1915: aconst_null
    //   1916: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1919: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   1922: dload #10
    //   1924: ldc2_w 0.5
    //   1927: dmul
    //   1928: dload #10
    //   1930: ldc2_w 0.5
    //   1933: dmul
    //   1934: dload #10
    //   1936: ldc2_w 0.5
    //   1939: dmul
    //   1940: ldc2_w 0.25
    //   1943: ldc2_w 0.1
    //   1946: dload #4
    //   1948: dmul
    //   1949: dadd
    //   1950: ldc2_w 20.0
    //   1953: dconst_1
    //   1954: aload_1
    //   1955: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1958: ldc 'cnt6'
    //   1960: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1963: ldc2_w 0.5
    //   1966: dmul
    //   1967: dadd
    //   1968: dmul
    //   1969: invokestatic round : (D)J
    //   1972: <illegal opcode> makeConcatWithConstants : (DDDDJ)Ljava/lang/String;
    //   1977: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1980: pop
    //   1981: aload_0
    //   1982: instanceof net/minecraft/server/level/ServerLevel
    //   1985: ifeq -> 2108
    //   1988: aload_0
    //   1989: checkcast net/minecraft/server/level/ServerLevel
    //   1992: astore #24
    //   1994: aload #24
    //   1996: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1999: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2002: new net/minecraft/commands/CommandSourceStack
    //   2005: dup
    //   2006: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2009: new net/minecraft/world/phys/Vec3
    //   2012: dup
    //   2013: dload #12
    //   2015: dload #14
    //   2017: dload #16
    //   2019: invokespecial <init> : (DDD)V
    //   2022: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   2025: aload #24
    //   2027: iconst_4
    //   2028: ldc_w ''
    //   2031: ldc_w ''
    //   2034: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2037: aload #24
    //   2039: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2042: aconst_null
    //   2043: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2046: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   2049: dload #10
    //   2051: ldc2_w 0.25
    //   2054: dmul
    //   2055: dload #10
    //   2057: ldc2_w 0.25
    //   2060: dmul
    //   2061: dload #10
    //   2063: ldc2_w 0.25
    //   2066: dmul
    //   2067: ldc2_w 0.25
    //   2070: ldc2_w 0.1
    //   2073: dload #4
    //   2075: dmul
    //   2076: dadd
    //   2077: ldc2_w 10.0
    //   2080: dconst_1
    //   2081: aload_1
    //   2082: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2085: ldc 'cnt6'
    //   2087: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2090: ldc2_w 0.5
    //   2093: dmul
    //   2094: dadd
    //   2095: dmul
    //   2096: invokestatic round : (D)J
    //   2099: <illegal opcode> makeConcatWithConstants : (DDDDJ)Ljava/lang/String;
    //   2104: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2107: pop
    //   2108: dload #14
    //   2110: ldc2_w 2.0
    //   2113: dsub
    //   2114: dstore #14
    //   2116: iinc #23, 1
    //   2119: goto -> 1848
    //   2122: iinc #22, 1
    //   2125: goto -> 1743
    //   2128: aload_1
    //   2129: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2132: ldc_w 'cnt2'
    //   2135: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2138: ldc2_w 40.0
    //   2141: dcmpl
    //   2142: ifle -> 2159
    //   2145: aload_1
    //   2146: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2149: invokevirtual m_5776_ : ()Z
    //   2152: ifne -> 2159
    //   2155: aload_1
    //   2156: invokevirtual m_146870_ : ()V
    //   2159: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #27	-> 0
    //   #28	-> 4
    //   #29	-> 5
    //   #30	-> 7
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
    //   #41	-> 53
    //   #42	-> 67
    //   #43	-> 73
    //   #44	-> 79
    //   #45	-> 85
    //   #46	-> 99
    //   #47	-> 101
    //   #48	-> 109
    //   #49	-> 123
    //   #50	-> 153
    //   #51	-> 155
    //   #52	-> 185
    //   #53	-> 201
    //   #54	-> 214
    //   #56	-> 257
    //   #57	-> 290
    //   #58	-> 304
    //   #59	-> 337
    //   #60	-> 357
    //   #58	-> 369
    //   #61	-> 375
    //   #62	-> 381
    //   #63	-> 387
    //   #64	-> 393
    //   #65	-> 447
    //   #66	-> 523
    //   #68	-> 577
    //   #69	-> 580
    //   #70	-> 591
    //   #71	-> 606
    //   #75	-> 630
    //   #76	-> 634
    //   #77	-> 644
    //   #78	-> 650
    //   #79	-> 656
    //   #80	-> 662
    //   #81	-> 674
    //   #82	-> 679
    //   #84	-> 709
    //   #85	-> 712
    //   #86	-> 740
    //   #87	-> 755
    //   #88	-> 796
    //   #92	-> 799
    //   #93	-> 819
    //   #94	-> 830
    //   #95	-> 846
    //   #96	-> 859
    //   #97	-> 885
    //   #98	-> 901
    //   #99	-> 912
    //   #100	-> 932
    //   #102	-> 935
    //   #98	-> 941
    //   #104	-> 947
    //   #105	-> 951
    //   #106	-> 962
    //   #107	-> 974
    //   #108	-> 990
    //   #109	-> 1005
    //   #110	-> 1020
    //   #111	-> 1036
    //   #112	-> 1057
    //   #113	-> 1070
    //   #114	-> 1102
    //   #115	-> 1107
    //   #116	-> 1127
    //   #118	-> 1133
    //   #119	-> 1137
    //   #120	-> 1148
    //   #121	-> 1154
    //   #122	-> 1164
    //   #123	-> 1174
    //   #124	-> 1184
    //   #125	-> 1194
    //   #126	-> 1209
    //   #127	-> 1219
    //   #130	-> 1229
    //   #132	-> 1241
    //   #133	-> 1245
    //   #134	-> 1264
    //   #135	-> 1289
    //   #134	-> 1344
    //   #139	-> 1348
    //   #142	-> 1356
    //   #143	-> 1369
    //   #144	-> 1398
    //   #105	-> 1401
    //   #149	-> 1410
    //   #150	-> 1432
    //   #151	-> 1449
    //   #152	-> 1480
    //   #153	-> 1493
    //   #154	-> 1501
    //   #157	-> 1557
    //   #160	-> 1607
    //   #161	-> 1620
    //   #162	-> 1628
    //   #165	-> 1684
    //   #169	-> 1734
    //   #170	-> 1740
    //   #171	-> 1750
    //   #172	-> 1781
    //   #173	-> 1797
    //   #174	-> 1810
    //   #175	-> 1823
    //   #176	-> 1834
    //   #177	-> 1845
    //   #178	-> 1854
    //   #179	-> 1867
    //   #180	-> 1907
    //   #181	-> 1955
    //   #179	-> 1977
    //   #182	-> 1981
    //   #183	-> 1994
    //   #184	-> 2034
    //   #185	-> 2082
    //   #183	-> 2104
    //   #186	-> 2108
    //   #177	-> 2116
    //   #170	-> 2122
    //   #190	-> 2128
    //   #191	-> 2145
    //   #192	-> 2155
    //   #196	-> 2159
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   214	43	22	_level	Lnet/minecraft/server/level/ServerLevel;
    //   317	40	23	_livingEntity20	Lnet/minecraft/world/entity/LivingEntity;
    //   270	105	22	_livingEntity22	Lnet/minecraft/world/entity/LivingEntity;
    //   606	24	23	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   580	50	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   755	41	23	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   712	84	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   859	26	22	_level	Lnet/minecraft/server/level/ServerLevel;
    //   904	43	22	index0	I
    //   1209	20	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1137	92	25	_ent	Lnet/minecraft/world/entity/Entity;
    //   1245	103	25	_ent	Lnet/minecraft/world/entity/Entity;
    //   1102	254	24	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1070	286	23	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1369	29	23	_level	Lnet/minecraft/server/level/ServerLevel;
    //   954	453	22	index1	I
    //   1493	114	22	_level	Lnet/minecraft/world/level/Level;
    //   1620	114	22	_level	Lnet/minecraft/world/level/Level;
    //   1867	114	24	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1994	114	24	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1848	274	23	index3	I
    //   1743	385	22	index2	I
    //   0	2160	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2160	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2153	2	entity_a	Lnet/minecraft/world/entity/Entity;
    //   9	2151	3	logic_attack	Z
    //   12	2148	4	CNT6	D
    //   15	2145	6	distance	D
    //   18	2142	8	num1	D
    //   21	2139	10	range	D
    //   24	2136	12	x_pos	D
    //   27	2133	14	y_pos	D
    //   30	2130	16	z_pos	D
    //   33	2127	18	y_pos_center	D
    //   36	2124	20	HP	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIEntityJacobsLadderProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */