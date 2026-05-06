package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICrystalExplodeProcedure {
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
    //   39: aload #7
    //   41: fconst_0
    //   42: putfield f_19789_ : F
    //   45: aload #7
    //   47: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   50: ldc 'cnt1'
    //   52: aload #7
    //   54: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   57: ldc 'cnt1'
    //   59: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   62: dconst_1
    //   63: dadd
    //   64: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   67: dconst_1
    //   68: aload #7
    //   70: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   73: ldc 'cnt6'
    //   75: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   78: ldc2_w 0.1
    //   81: dmul
    //   82: dadd
    //   83: dstore #10
    //   85: fconst_2
    //   86: aload #7
    //   88: invokevirtual m_20206_ : ()F
    //   91: aload #7
    //   93: invokevirtual m_20205_ : ()F
    //   96: fadd
    //   97: fconst_1
    //   98: fmul
    //   99: fadd
    //   100: f2d
    //   101: dstore #18
    //   103: aload #7
    //   105: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   108: ldc 'x_power'
    //   110: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   113: ldc2_w 2.0
    //   116: invokestatic pow : (DD)D
    //   119: aload #7
    //   121: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   124: ldc 'y_power'
    //   126: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   129: ldc2_w 2.0
    //   132: invokestatic pow : (DD)D
    //   135: dadd
    //   136: aload #7
    //   138: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   141: ldc 'z_power'
    //   143: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   146: ldc2_w 2.0
    //   149: invokestatic pow : (DD)D
    //   152: dadd
    //   153: invokestatic sqrt : (D)D
    //   156: dstore #26
    //   158: dload #26
    //   160: dconst_0
    //   161: dcmpl
    //   162: ifle -> 213
    //   165: aload #7
    //   167: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   170: ldc 'x_power'
    //   172: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   175: dload #26
    //   177: ddiv
    //   178: dstore #16
    //   180: aload #7
    //   182: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   185: ldc 'y_power'
    //   187: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   190: dload #26
    //   192: ddiv
    //   193: dstore #12
    //   195: aload #7
    //   197: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   200: ldc 'z_power'
    //   202: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   205: dload #26
    //   207: ddiv
    //   208: dstore #14
    //   210: goto -> 225
    //   213: dconst_1
    //   214: dstore #26
    //   216: dconst_0
    //   217: dstore #16
    //   219: dconst_1
    //   220: dstore #12
    //   222: dconst_0
    //   223: dstore #14
    //   225: aload #7
    //   227: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   230: ldc 'cnt1'
    //   232: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   235: ldc2_w 8.0
    //   238: dcmpg
    //   239: ifge -> 426
    //   242: aload #7
    //   244: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   247: ldc 'cnt1'
    //   249: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   252: dconst_1
    //   253: dcmpl
    //   254: ifne -> 2560
    //   257: aload #7
    //   259: invokevirtual m_20185_ : ()D
    //   262: dstore #20
    //   264: aload #7
    //   266: invokevirtual m_20186_ : ()D
    //   269: dstore #22
    //   271: aload #7
    //   273: invokevirtual m_20189_ : ()D
    //   276: dstore #24
    //   278: iconst_0
    //   279: istore #28
    //   281: iload #28
    //   283: ldc2_w 4.0
    //   286: dload #18
    //   288: ldc2_w 0.5
    //   291: dmul
    //   292: dadd
    //   293: d2i
    //   294: if_icmpge -> 423
    //   297: aload_0
    //   298: dload #20
    //   300: dload #22
    //   302: dload #24
    //   304: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   307: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   312: invokevirtual m_60815_ : ()Z
    //   315: ifeq -> 396
    //   318: aload_0
    //   319: dload #20
    //   321: dload #16
    //   323: dadd
    //   324: dload #22
    //   326: dload #12
    //   328: dadd
    //   329: dload #24
    //   331: dload #14
    //   333: dadd
    //   334: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   337: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   342: invokevirtual m_60815_ : ()Z
    //   345: ifne -> 396
    //   348: aload_0
    //   349: sipush #2001
    //   352: dload #20
    //   354: dload #16
    //   356: dadd
    //   357: dload #22
    //   359: dload #12
    //   361: dadd
    //   362: dload #24
    //   364: dload #14
    //   366: dadd
    //   367: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   370: aload_0
    //   371: dload #20
    //   373: dload #22
    //   375: dload #24
    //   377: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   380: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   385: invokestatic m_49956_ : (Lnet/minecraft/world/level/block/state/BlockState;)I
    //   388: invokeinterface m_46796_ : (ILnet/minecraft/core/BlockPos;I)V
    //   393: goto -> 423
    //   396: dload #20
    //   398: dload #16
    //   400: dadd
    //   401: dstore #20
    //   403: dload #22
    //   405: dload #12
    //   407: dadd
    //   408: dstore #22
    //   410: dload #24
    //   412: dload #14
    //   414: dadd
    //   415: dstore #24
    //   417: iinc #28, 1
    //   420: goto -> 281
    //   423: goto -> 2560
    //   426: aload #7
    //   428: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   431: ldc 'cnt2'
    //   433: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   436: dconst_0
    //   437: dcmpl
    //   438: ifne -> 1479
    //   441: iconst_0
    //   442: istore #9
    //   444: dload #18
    //   446: ldc2_w 18.0
    //   449: dcmpl
    //   450: ifle -> 688
    //   453: aload #7
    //   455: invokevirtual m_20185_ : ()D
    //   458: dstore #20
    //   460: aload #7
    //   462: invokevirtual m_20186_ : ()D
    //   465: dstore #22
    //   467: aload #7
    //   469: invokevirtual m_20189_ : ()D
    //   472: dstore #24
    //   474: iconst_0
    //   475: istore #28
    //   477: iload #28
    //   479: ldc2_w 4.0
    //   482: dload #18
    //   484: ldc2_w 0.5
    //   487: dmul
    //   488: dadd
    //   489: d2i
    //   490: if_icmpge -> 688
    //   493: aload_0
    //   494: dload #20
    //   496: dload #22
    //   498: dload #24
    //   500: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   503: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   508: invokevirtual m_60815_ : ()Z
    //   511: ifne -> 661
    //   514: aload_0
    //   515: dload #20
    //   517: dload #16
    //   519: dsub
    //   520: dload #22
    //   522: dload #12
    //   524: dsub
    //   525: dload #24
    //   527: dload #14
    //   529: dsub
    //   530: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   533: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   538: invokevirtual m_60815_ : ()Z
    //   541: ifeq -> 661
    //   544: aload_0
    //   545: instanceof net/minecraft/server/level/ServerLevel
    //   548: ifeq -> 582
    //   551: aload_0
    //   552: checkcast net/minecraft/server/level/ServerLevel
    //   555: astore #29
    //   557: aload #29
    //   559: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   562: dload #20
    //   564: dload #22
    //   566: dload #24
    //   568: dload #18
    //   570: d2i
    //   571: dload #18
    //   573: dload #18
    //   575: dload #18
    //   577: dconst_1
    //   578: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   581: pop
    //   582: aload_0
    //   583: instanceof net/minecraft/server/level/ServerLevel
    //   586: ifeq -> 620
    //   589: aload_0
    //   590: checkcast net/minecraft/server/level/ServerLevel
    //   593: astore #29
    //   595: aload #29
    //   597: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   600: dload #20
    //   602: dload #22
    //   604: dload #24
    //   606: dload #18
    //   608: d2i
    //   609: dload #18
    //   611: dload #18
    //   613: dload #18
    //   615: dconst_1
    //   616: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   619: pop
    //   620: aload_0
    //   621: instanceof net/minecraft/world/level/Level
    //   624: ifeq -> 658
    //   627: aload_0
    //   628: checkcast net/minecraft/world/level/Level
    //   631: astore #29
    //   633: aload #29
    //   635: invokevirtual m_5776_ : ()Z
    //   638: ifne -> 658
    //   641: aload #29
    //   643: aconst_null
    //   644: dload #20
    //   646: dload #22
    //   648: dload #24
    //   650: fconst_0
    //   651: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   654: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   657: pop
    //   658: goto -> 688
    //   661: dload #20
    //   663: dload #16
    //   665: dadd
    //   666: dstore #20
    //   668: dload #22
    //   670: dload #12
    //   672: dadd
    //   673: dstore #22
    //   675: dload #24
    //   677: dload #14
    //   679: dadd
    //   680: dstore #24
    //   682: iinc #28, 1
    //   685: goto -> 477
    //   688: iconst_0
    //   689: istore #28
    //   691: iload #28
    //   693: dload #26
    //   695: ldc2_w 3.0
    //   698: dmul
    //   699: dconst_1
    //   700: invokestatic max : (DD)D
    //   703: d2i
    //   704: if_icmpge -> 1212
    //   707: aload #7
    //   709: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   712: ldc 'Damage'
    //   714: ldc2_w 15.0
    //   717: dload #10
    //   719: dmul
    //   720: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   723: aload #7
    //   725: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   728: ldc 'knockback'
    //   730: ldc2_w 0.25
    //   733: dload #10
    //   735: ldc2_w 2.0
    //   738: invokestatic pow : (DD)D
    //   741: dmul
    //   742: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   745: aload #7
    //   747: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   750: ldc 'Range'
    //   752: dload #18
    //   754: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   757: aload_0
    //   758: aload #7
    //   760: invokevirtual m_20185_ : ()D
    //   763: aload #7
    //   765: invokevirtual m_20186_ : ()D
    //   768: aload #7
    //   770: invokevirtual m_20206_ : ()F
    //   773: f2d
    //   774: ldc2_w 0.5
    //   777: dmul
    //   778: dadd
    //   779: aload #7
    //   781: invokevirtual m_20189_ : ()D
    //   784: aload #7
    //   786: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   789: aload #7
    //   791: astore #29
    //   793: aload #29
    //   795: aload #7
    //   797: invokevirtual m_20185_ : ()D
    //   800: dload #16
    //   802: dadd
    //   803: aload #7
    //   805: invokevirtual m_20186_ : ()D
    //   808: dload #12
    //   810: dadd
    //   811: aload #7
    //   813: invokevirtual m_20189_ : ()D
    //   816: dload #14
    //   818: dadd
    //   819: invokevirtual m_6021_ : (DDD)V
    //   822: aload #29
    //   824: instanceof net/minecraft/server/level/ServerPlayer
    //   827: ifeq -> 879
    //   830: aload #29
    //   832: checkcast net/minecraft/server/level/ServerPlayer
    //   835: astore #30
    //   837: aload #30
    //   839: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   842: aload #7
    //   844: invokevirtual m_20185_ : ()D
    //   847: dload #16
    //   849: dadd
    //   850: aload #7
    //   852: invokevirtual m_20186_ : ()D
    //   855: dload #12
    //   857: dadd
    //   858: aload #7
    //   860: invokevirtual m_20189_ : ()D
    //   863: dload #14
    //   865: dadd
    //   866: aload #29
    //   868: invokevirtual m_146908_ : ()F
    //   871: aload #29
    //   873: invokevirtual m_146909_ : ()F
    //   876: invokevirtual m_9774_ : (DDDFF)V
    //   879: aload #7
    //   881: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   884: ldc 'movement_amount'
    //   886: aload #7
    //   888: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   891: ldc 'movement_amount'
    //   893: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   896: dconst_1
    //   897: dadd
    //   898: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   901: aload #7
    //   903: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   906: ldc 'movement_amount'
    //   908: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   911: ldc2_w 0.4
    //   914: dload #18
    //   916: dmul
    //   917: dcmpl
    //   918: iflt -> 1206
    //   921: aload_0
    //   922: aload #7
    //   924: invokevirtual m_20185_ : ()D
    //   927: aload #7
    //   929: invokevirtual m_20186_ : ()D
    //   932: aload #7
    //   934: invokevirtual m_20189_ : ()D
    //   937: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   940: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   945: invokevirtual m_60815_ : ()Z
    //   948: ifne -> 1206
    //   951: iconst_1
    //   952: istore #9
    //   954: aload #7
    //   956: instanceof net/minecraft/world/entity/LivingEntity
    //   959: ifeq -> 1009
    //   962: aload #7
    //   964: checkcast net/minecraft/world/entity/LivingEntity
    //   967: astore #29
    //   969: aload #29
    //   971: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   974: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   977: invokevirtual get : ()Ljava/lang/Object;
    //   980: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   983: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   986: ifeq -> 1009
    //   989: aload #29
    //   991: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   994: invokevirtual get : ()Ljava/lang/Object;
    //   997: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1000: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1003: invokevirtual m_22115_ : ()D
    //   1006: goto -> 1010
    //   1009: dconst_0
    //   1010: dconst_1
    //   1011: dconst_1
    //   1012: aload #7
    //   1014: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1017: ldc 'cnt6'
    //   1019: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1022: ldc2_w 0.2
    //   1025: dmul
    //   1026: dadd
    //   1027: dmul
    //   1028: dcmpg
    //   1029: ifge -> 1102
    //   1032: aload #7
    //   1034: instanceof net/minecraft/world/entity/LivingEntity
    //   1037: ifeq -> 1102
    //   1040: aload #7
    //   1042: checkcast net/minecraft/world/entity/LivingEntity
    //   1045: astore #30
    //   1047: aload #30
    //   1049: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1052: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1055: invokevirtual get : ()Ljava/lang/Object;
    //   1058: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1061: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1064: ifeq -> 1102
    //   1067: aload #30
    //   1069: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1072: invokevirtual get : ()Ljava/lang/Object;
    //   1075: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1078: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1081: dconst_1
    //   1082: dconst_1
    //   1083: aload #7
    //   1085: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1088: ldc 'cnt6'
    //   1090: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1093: ldc2_w 0.2
    //   1096: dmul
    //   1097: dadd
    //   1098: dmul
    //   1099: invokevirtual m_22100_ : (D)V
    //   1102: aload #7
    //   1104: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1107: ldc 'cnt_bullet_hit'
    //   1109: ldc2_w 15.0
    //   1112: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1115: aload_0
    //   1116: aload #7
    //   1118: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1121: aload #7
    //   1123: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1126: ldc 'Damage'
    //   1128: ldc2_w 15.0
    //   1131: dload #10
    //   1133: dmul
    //   1134: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1137: aload #7
    //   1139: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1142: ldc 'knockback'
    //   1144: ldc2_w 0.25
    //   1147: dload #10
    //   1149: ldc2_w 2.0
    //   1152: invokestatic pow : (DD)D
    //   1155: dmul
    //   1156: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1159: aload #7
    //   1161: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1164: ldc 'Range'
    //   1166: dload #18
    //   1168: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1171: aload_0
    //   1172: aload #7
    //   1174: invokevirtual m_20185_ : ()D
    //   1177: aload #7
    //   1179: invokevirtual m_20186_ : ()D
    //   1182: aload #7
    //   1184: invokevirtual m_20206_ : ()F
    //   1187: f2d
    //   1188: ldc2_w 0.5
    //   1191: dmul
    //   1192: dadd
    //   1193: aload #7
    //   1195: invokevirtual m_20189_ : ()D
    //   1198: aload #7
    //   1200: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1203: goto -> 1212
    //   1206: iinc #28, 1
    //   1209: goto -> 691
    //   1212: iload #9
    //   1214: ifeq -> 1473
    //   1217: aload #7
    //   1219: invokevirtual m_20185_ : ()D
    //   1222: dstore #20
    //   1224: aload #7
    //   1226: invokevirtual m_20186_ : ()D
    //   1229: dstore #22
    //   1231: aload #7
    //   1233: invokevirtual m_20189_ : ()D
    //   1236: dstore #24
    //   1238: iconst_0
    //   1239: istore #28
    //   1241: iload #28
    //   1243: dload #18
    //   1245: ldc2_w 0.5
    //   1248: dmul
    //   1249: d2i
    //   1250: if_icmpge -> 1462
    //   1253: dload #20
    //   1255: dload #16
    //   1257: dsub
    //   1258: dstore #20
    //   1260: dload #22
    //   1262: dload #12
    //   1264: dsub
    //   1265: dstore #22
    //   1267: dload #24
    //   1269: dload #14
    //   1271: dsub
    //   1272: dstore #24
    //   1274: aload_0
    //   1275: dload #20
    //   1277: dload #22
    //   1279: dload #24
    //   1281: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1284: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1289: invokevirtual m_60815_ : ()Z
    //   1292: ifeq -> 1456
    //   1295: aload_0
    //   1296: instanceof net/minecraft/world/level/Level
    //   1299: ifeq -> 1333
    //   1302: aload_0
    //   1303: checkcast net/minecraft/world/level/Level
    //   1306: astore #29
    //   1308: aload #29
    //   1310: invokevirtual m_5776_ : ()Z
    //   1313: ifne -> 1333
    //   1316: aload #29
    //   1318: aconst_null
    //   1319: dload #20
    //   1321: dload #22
    //   1323: dload #24
    //   1325: fconst_0
    //   1326: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1329: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1332: pop
    //   1333: aload_0
    //   1334: instanceof net/minecraft/server/level/ServerLevel
    //   1337: ifeq -> 1375
    //   1340: aload_0
    //   1341: checkcast net/minecraft/server/level/ServerLevel
    //   1344: astore #29
    //   1346: aload #29
    //   1348: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1351: dload #20
    //   1353: dload #22
    //   1355: dload #24
    //   1357: bipush #8
    //   1359: ldc2_w 0.5
    //   1362: ldc2_w 0.5
    //   1365: ldc2_w 0.5
    //   1368: ldc2_w 0.5
    //   1371: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1374: pop
    //   1375: aload_0
    //   1376: instanceof net/minecraft/server/level/ServerLevel
    //   1379: ifeq -> 1417
    //   1382: aload_0
    //   1383: checkcast net/minecraft/server/level/ServerLevel
    //   1386: astore #29
    //   1388: aload #29
    //   1390: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1393: dload #20
    //   1395: dload #22
    //   1397: dload #24
    //   1399: bipush #8
    //   1401: ldc2_w 0.5
    //   1404: ldc2_w 0.5
    //   1407: ldc2_w 0.5
    //   1410: ldc2_w 0.5
    //   1413: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1416: pop
    //   1417: aload_0
    //   1418: sipush #2001
    //   1421: dload #20
    //   1423: dload #22
    //   1425: dload #24
    //   1427: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1430: aload_0
    //   1431: dload #20
    //   1433: dload #22
    //   1435: dload #24
    //   1437: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1440: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1445: invokestatic m_49956_ : (Lnet/minecraft/world/level/block/state/BlockState;)I
    //   1448: invokeinterface m_46796_ : (ILnet/minecraft/core/BlockPos;I)V
    //   1453: goto -> 1462
    //   1456: iinc #28, 1
    //   1459: goto -> 1241
    //   1462: aload #7
    //   1464: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1467: ldc 'cnt2'
    //   1469: dconst_1
    //   1470: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1473: iconst_1
    //   1474: istore #8
    //   1476: goto -> 2560
    //   1479: aload #7
    //   1481: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1484: ldc 'cnt2'
    //   1486: aload #7
    //   1488: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1491: ldc 'cnt2'
    //   1493: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1496: dconst_1
    //   1497: dadd
    //   1498: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1501: aload #7
    //   1503: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1506: ldc 'cnt3'
    //   1508: aload #7
    //   1510: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1513: ldc 'cnt3'
    //   1515: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1518: dconst_1
    //   1519: dadd
    //   1520: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1523: aload #7
    //   1525: invokevirtual m_6084_ : ()Z
    //   1528: ifne -> 1557
    //   1531: aload #7
    //   1533: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1536: ldc 'cnt3'
    //   1538: aload #7
    //   1540: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1543: ldc 'cnt3'
    //   1545: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1548: ldc2_w 30.0
    //   1551: invokestatic max : (DD)D
    //   1554: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1557: dconst_1
    //   1558: aload #7
    //   1560: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1563: dadd
    //   1564: dload #10
    //   1566: dmul
    //   1567: dstore #18
    //   1569: aload #7
    //   1571: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1574: ldc 'cnt3'
    //   1576: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1579: ldc2_w 30.0
    //   1582: dcmpl
    //   1583: iflt -> 2560
    //   1586: aload #7
    //   1588: instanceof net/minecraft/world/entity/LivingEntity
    //   1591: ifeq -> 1633
    //   1594: aload #7
    //   1596: checkcast net/minecraft/world/entity/LivingEntity
    //   1599: astore #28
    //   1601: aload #28
    //   1603: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1606: invokevirtual m_5776_ : ()Z
    //   1609: ifne -> 1633
    //   1612: aload #28
    //   1614: new net/minecraft/world/effect/MobEffectInstance
    //   1617: dup
    //   1618: getstatic net/minecraft/world/effect/MobEffects.f_19609_ : Lnet/minecraft/world/effect/MobEffect;
    //   1621: bipush #10
    //   1623: iconst_0
    //   1624: iconst_0
    //   1625: iconst_0
    //   1626: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1629: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1632: pop
    //   1633: aload #7
    //   1635: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1638: ldc 'cnt3'
    //   1640: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1643: ldc2_w 30.0
    //   1646: dcmpl
    //   1647: ifne -> 2436
    //   1650: aload #7
    //   1652: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1655: ldc_w 'BlockDamage'
    //   1658: ldc2_w 6.0
    //   1661: dload #10
    //   1663: dmul
    //   1664: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1667: aload #7
    //   1669: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1672: ldc_w 'BlockRange'
    //   1675: ldc2_w 3.5
    //   1678: dload #18
    //   1680: dmul
    //   1681: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1684: aload #7
    //   1686: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1689: ldc_w 'noParticle'
    //   1692: iconst_1
    //   1693: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1696: aload_0
    //   1697: dload_1
    //   1698: dload_3
    //   1699: dload #5
    //   1701: aload #7
    //   1703: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1706: aload #7
    //   1708: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1711: ldc 'Damage'
    //   1713: ldc2_w 18.0
    //   1716: dload #10
    //   1718: dmul
    //   1719: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1722: aload #7
    //   1724: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1727: ldc 'knockback'
    //   1729: ldc2_w 0.5
    //   1732: dload #10
    //   1734: dmul
    //   1735: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1738: aload #7
    //   1740: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1743: ldc 'Range'
    //   1745: ldc2_w 7.0
    //   1748: dload #18
    //   1750: dmul
    //   1751: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1754: aload_0
    //   1755: dload_1
    //   1756: dload_3
    //   1757: dload #5
    //   1759: aload #7
    //   1761: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1764: aload_0
    //   1765: instanceof net/minecraft/world/level/Level
    //   1768: ifeq -> 1879
    //   1771: aload_0
    //   1772: checkcast net/minecraft/world/level/Level
    //   1775: astore #28
    //   1777: aload #28
    //   1779: invokevirtual m_5776_ : ()Z
    //   1782: ifne -> 1835
    //   1785: aload #28
    //   1787: aconst_null
    //   1788: dload_1
    //   1789: dload_3
    //   1790: dload #5
    //   1792: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1795: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1798: new net/minecraft/resources/ResourceLocation
    //   1801: dup
    //   1802: ldc_w 'entity.generic.explode'
    //   1805: invokespecial <init> : (Ljava/lang/String;)V
    //   1808: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1813: checkcast net/minecraft/sounds/SoundEvent
    //   1816: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1819: ldc2_w 2.0
    //   1822: dload #10
    //   1824: dmul
    //   1825: d2f
    //   1826: ldc_w 0.8
    //   1829: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1832: goto -> 1879
    //   1835: aload #28
    //   1837: dload_1
    //   1838: dload_3
    //   1839: dload #5
    //   1841: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1844: new net/minecraft/resources/ResourceLocation
    //   1847: dup
    //   1848: ldc_w 'entity.generic.explode'
    //   1851: invokespecial <init> : (Ljava/lang/String;)V
    //   1854: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1859: checkcast net/minecraft/sounds/SoundEvent
    //   1862: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1865: ldc2_w 2.0
    //   1868: dload #10
    //   1870: dmul
    //   1871: d2f
    //   1872: ldc_w 0.8
    //   1875: iconst_0
    //   1876: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1879: aload_0
    //   1880: instanceof net/minecraft/world/level/Level
    //   1883: ifeq -> 1994
    //   1886: aload_0
    //   1887: checkcast net/minecraft/world/level/Level
    //   1890: astore #28
    //   1892: aload #28
    //   1894: invokevirtual m_5776_ : ()Z
    //   1897: ifne -> 1950
    //   1900: aload #28
    //   1902: aconst_null
    //   1903: dload_1
    //   1904: dload_3
    //   1905: dload #5
    //   1907: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1910: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1913: new net/minecraft/resources/ResourceLocation
    //   1916: dup
    //   1917: ldc_w 'entity.generic.explode'
    //   1920: invokespecial <init> : (Ljava/lang/String;)V
    //   1923: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1928: checkcast net/minecraft/sounds/SoundEvent
    //   1931: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1934: ldc2_w 2.0
    //   1937: dload #10
    //   1939: dmul
    //   1940: d2f
    //   1941: ldc_w 0.9
    //   1944: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1947: goto -> 1994
    //   1950: aload #28
    //   1952: dload_1
    //   1953: dload_3
    //   1954: dload #5
    //   1956: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1959: new net/minecraft/resources/ResourceLocation
    //   1962: dup
    //   1963: ldc_w 'entity.generic.explode'
    //   1966: invokespecial <init> : (Ljava/lang/String;)V
    //   1969: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1974: checkcast net/minecraft/sounds/SoundEvent
    //   1977: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1980: ldc2_w 2.0
    //   1983: dload #10
    //   1985: dmul
    //   1986: d2f
    //   1987: ldc_w 0.9
    //   1990: iconst_0
    //   1991: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1994: aload_0
    //   1995: instanceof net/minecraft/world/level/Level
    //   1998: ifeq -> 2105
    //   2001: aload_0
    //   2002: checkcast net/minecraft/world/level/Level
    //   2005: astore #28
    //   2007: aload #28
    //   2009: invokevirtual m_5776_ : ()Z
    //   2012: ifne -> 2063
    //   2015: aload #28
    //   2017: aconst_null
    //   2018: dload_1
    //   2019: dload_3
    //   2020: dload #5
    //   2022: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2025: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2028: new net/minecraft/resources/ResourceLocation
    //   2031: dup
    //   2032: ldc_w 'entity.generic.explode'
    //   2035: invokespecial <init> : (Ljava/lang/String;)V
    //   2038: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2043: checkcast net/minecraft/sounds/SoundEvent
    //   2046: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2049: ldc2_w 2.0
    //   2052: dload #10
    //   2054: dmul
    //   2055: d2f
    //   2056: fconst_1
    //   2057: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2060: goto -> 2105
    //   2063: aload #28
    //   2065: dload_1
    //   2066: dload_3
    //   2067: dload #5
    //   2069: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2072: new net/minecraft/resources/ResourceLocation
    //   2075: dup
    //   2076: ldc_w 'entity.generic.explode'
    //   2079: invokespecial <init> : (Ljava/lang/String;)V
    //   2082: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2087: checkcast net/minecraft/sounds/SoundEvent
    //   2090: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2093: ldc2_w 2.0
    //   2096: dload #10
    //   2098: dmul
    //   2099: d2f
    //   2100: fconst_1
    //   2101: iconst_0
    //   2102: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2105: aload_0
    //   2106: instanceof net/minecraft/server/level/ServerLevel
    //   2109: ifeq -> 2214
    //   2112: aload_0
    //   2113: checkcast net/minecraft/server/level/ServerLevel
    //   2116: astore #28
    //   2118: aload #28
    //   2120: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2123: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2126: new net/minecraft/commands/CommandSourceStack
    //   2129: dup
    //   2130: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2133: new net/minecraft/world/phys/Vec3
    //   2136: dup
    //   2137: dload_1
    //   2138: dload_3
    //   2139: dload #5
    //   2141: invokespecial <init> : (DDD)V
    //   2144: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   2147: aload #28
    //   2149: iconst_4
    //   2150: ldc_w ''
    //   2153: ldc_w ''
    //   2156: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2159: aload #28
    //   2161: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2164: aconst_null
    //   2165: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2168: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   2171: dload #18
    //   2173: ldc2_w 2.0
    //   2176: dmul
    //   2177: dload #18
    //   2179: ldc2_w 2.0
    //   2182: dmul
    //   2183: dload #18
    //   2185: ldc2_w 2.0
    //   2188: dmul
    //   2189: dconst_1
    //   2190: dload #10
    //   2192: dmul
    //   2193: ldc2_w 20.0
    //   2196: dload #10
    //   2198: dmul
    //   2199: dload #18
    //   2201: dmul
    //   2202: invokestatic round : (D)J
    //   2205: <illegal opcode> makeConcatWithConstants : (DDDDJ)Ljava/lang/String;
    //   2210: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2213: pop
    //   2214: aload_0
    //   2215: instanceof net/minecraft/server/level/ServerLevel
    //   2218: ifeq -> 2325
    //   2221: aload_0
    //   2222: checkcast net/minecraft/server/level/ServerLevel
    //   2225: astore #28
    //   2227: aload #28
    //   2229: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2232: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2235: new net/minecraft/commands/CommandSourceStack
    //   2238: dup
    //   2239: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2242: new net/minecraft/world/phys/Vec3
    //   2245: dup
    //   2246: dload_1
    //   2247: dload_3
    //   2248: dload #5
    //   2250: invokespecial <init> : (DDD)V
    //   2253: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   2256: aload #28
    //   2258: iconst_4
    //   2259: ldc_w ''
    //   2262: ldc_w ''
    //   2265: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2268: aload #28
    //   2270: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2273: aconst_null
    //   2274: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2277: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   2280: dload #18
    //   2282: ldc2_w 0.1
    //   2285: dmul
    //   2286: dload #18
    //   2288: ldc2_w 0.1
    //   2291: dmul
    //   2292: dload #18
    //   2294: ldc2_w 0.1
    //   2297: dmul
    //   2298: ldc2_w 1.25
    //   2301: dload #10
    //   2303: dmul
    //   2304: ldc2_w 15.0
    //   2307: dload #10
    //   2309: dmul
    //   2310: dload #18
    //   2312: dmul
    //   2313: invokestatic round : (D)J
    //   2316: <illegal opcode> makeConcatWithConstants : (DDDDJ)Ljava/lang/String;
    //   2321: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2324: pop
    //   2325: aload_0
    //   2326: instanceof net/minecraft/server/level/ServerLevel
    //   2329: ifeq -> 2436
    //   2332: aload_0
    //   2333: checkcast net/minecraft/server/level/ServerLevel
    //   2336: astore #28
    //   2338: aload #28
    //   2340: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2343: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2346: new net/minecraft/commands/CommandSourceStack
    //   2349: dup
    //   2350: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2353: new net/minecraft/world/phys/Vec3
    //   2356: dup
    //   2357: dload_1
    //   2358: dload_3
    //   2359: dload #5
    //   2361: invokespecial <init> : (DDD)V
    //   2364: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   2367: aload #28
    //   2369: iconst_4
    //   2370: ldc_w ''
    //   2373: ldc_w ''
    //   2376: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2379: aload #28
    //   2381: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2384: aconst_null
    //   2385: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2388: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   2391: dload #18
    //   2393: ldc2_w 0.1
    //   2396: dmul
    //   2397: dload #18
    //   2399: ldc2_w 0.1
    //   2402: dmul
    //   2403: dload #18
    //   2405: ldc2_w 0.1
    //   2408: dmul
    //   2409: ldc2_w 1.25
    //   2412: dload #10
    //   2414: dmul
    //   2415: ldc2_w 15.0
    //   2418: dload #10
    //   2420: dmul
    //   2421: dload #18
    //   2423: dmul
    //   2424: invokestatic round : (D)J
    //   2427: <illegal opcode> makeConcatWithConstants : (DDDDJ)Ljava/lang/String;
    //   2432: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2435: pop
    //   2436: aload #7
    //   2438: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2441: ldc 'cnt3'
    //   2443: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2446: ldc2_w 30.0
    //   2449: dcmpl
    //   2450: iflt -> 2560
    //   2453: aload #7
    //   2455: astore #28
    //   2457: aload #28
    //   2459: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2462: invokevirtual m_5776_ : ()Z
    //   2465: ifne -> 2560
    //   2468: aload #28
    //   2470: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2473: ifnull -> 2560
    //   2476: aload #28
    //   2478: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2481: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2484: new net/minecraft/commands/CommandSourceStack
    //   2487: dup
    //   2488: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2491: aload #28
    //   2493: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2496: aload #28
    //   2498: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2501: aload #28
    //   2503: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2506: instanceof net/minecraft/server/level/ServerLevel
    //   2509: ifeq -> 2523
    //   2512: aload #28
    //   2514: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2517: checkcast net/minecraft/server/level/ServerLevel
    //   2520: goto -> 2524
    //   2523: aconst_null
    //   2524: iconst_4
    //   2525: aload #28
    //   2527: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2530: invokeinterface getString : ()Ljava/lang/String;
    //   2535: aload #28
    //   2537: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2540: aload #28
    //   2542: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2545: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2548: aload #28
    //   2550: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2553: ldc_w 'kill @s'
    //   2556: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2559: pop
    //   2560: iload #8
    //   2562: ifeq -> 2654
    //   2565: aload #7
    //   2567: new net/minecraft/world/phys/Vec3
    //   2570: dup
    //   2571: dload #16
    //   2573: dload #12
    //   2575: dload #14
    //   2577: invokespecial <init> : (DDD)V
    //   2580: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2583: aload #7
    //   2585: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2588: ldc 'Damage'
    //   2590: ldc2_w 15.0
    //   2593: dload #10
    //   2595: dmul
    //   2596: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2599: aload #7
    //   2601: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2604: ldc 'knockback'
    //   2606: dconst_1
    //   2607: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2610: aload #7
    //   2612: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2615: ldc 'Range'
    //   2617: dload #18
    //   2619: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2622: aload_0
    //   2623: aload #7
    //   2625: invokevirtual m_20185_ : ()D
    //   2628: aload #7
    //   2630: invokevirtual m_20186_ : ()D
    //   2633: aload #7
    //   2635: invokevirtual m_20206_ : ()F
    //   2638: f2d
    //   2639: ldc2_w 0.5
    //   2642: dmul
    //   2643: dadd
    //   2644: aload #7
    //   2646: invokevirtual m_20189_ : ()D
    //   2649: aload #7
    //   2651: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2654: return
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
    //   #42	-> 45
    //   #43	-> 67
    //   #44	-> 85
    //   #45	-> 103
    //   #46	-> 158
    //   #47	-> 165
    //   #48	-> 180
    //   #49	-> 195
    //   #51	-> 213
    //   #52	-> 216
    //   #53	-> 219
    //   #54	-> 222
    //   #56	-> 225
    //   #57	-> 242
    //   #58	-> 257
    //   #59	-> 264
    //   #60	-> 271
    //   #61	-> 278
    //   #62	-> 297
    //   #63	-> 348
    //   #64	-> 393
    //   #66	-> 396
    //   #67	-> 403
    //   #68	-> 410
    //   #61	-> 417
    //   #73	-> 426
    //   #74	-> 441
    //   #75	-> 444
    //   #76	-> 453
    //   #77	-> 460
    //   #78	-> 467
    //   #79	-> 474
    //   #80	-> 493
    //   #81	-> 544
    //   #82	-> 557
    //   #83	-> 582
    //   #84	-> 595
    //   #85	-> 620
    //   #86	-> 641
    //   #87	-> 658
    //   #89	-> 661
    //   #90	-> 668
    //   #91	-> 675
    //   #79	-> 682
    //   #94	-> 688
    //   #95	-> 707
    //   #96	-> 723
    //   #97	-> 745
    //   #98	-> 757
    //   #100	-> 789
    //   #101	-> 793
    //   #102	-> 822
    //   #103	-> 837
    //   #105	-> 879
    //   #106	-> 901
    //   #107	-> 921
    //   #108	-> 951
    //   #109	-> 954
    //   #110	-> 989
    //   #111	-> 1009
    //   #112	-> 1032
    //   #113	-> 1067
    //   #115	-> 1102
    //   #116	-> 1115
    //   #117	-> 1121
    //   #118	-> 1137
    //   #119	-> 1159
    //   #120	-> 1171
    //   #121	-> 1203
    //   #94	-> 1206
    //   #125	-> 1212
    //   #126	-> 1217
    //   #127	-> 1224
    //   #128	-> 1231
    //   #129	-> 1238
    //   #130	-> 1253
    //   #131	-> 1260
    //   #132	-> 1267
    //   #133	-> 1274
    //   #134	-> 1295
    //   #135	-> 1316
    //   #136	-> 1333
    //   #137	-> 1346
    //   #138	-> 1375
    //   #139	-> 1388
    //   #140	-> 1417
    //   #141	-> 1453
    //   #129	-> 1456
    //   #144	-> 1462
    //   #146	-> 1473
    //   #148	-> 1479
    //   #149	-> 1501
    //   #150	-> 1523
    //   #151	-> 1531
    //   #153	-> 1557
    //   #154	-> 1569
    //   #155	-> 1586
    //   #156	-> 1612
    //   #157	-> 1633
    //   #158	-> 1650
    //   #159	-> 1667
    //   #160	-> 1684
    //   #161	-> 1696
    //   #162	-> 1706
    //   #163	-> 1722
    //   #164	-> 1738
    //   #165	-> 1754
    //   #166	-> 1764
    //   #167	-> 1777
    //   #168	-> 1785
    //   #170	-> 1835
    //   #173	-> 1879
    //   #174	-> 1892
    //   #175	-> 1900
    //   #177	-> 1950
    //   #180	-> 1994
    //   #181	-> 2007
    //   #182	-> 2015
    //   #184	-> 2063
    //   #187	-> 2105
    //   #188	-> 2118
    //   #189	-> 2202
    //   #188	-> 2210
    //   #190	-> 2214
    //   #191	-> 2227
    //   #192	-> 2313
    //   #191	-> 2321
    //   #193	-> 2325
    //   #194	-> 2338
    //   #195	-> 2424
    //   #194	-> 2432
    //   #197	-> 2436
    //   #199	-> 2453
    //   #200	-> 2457
    //   #201	-> 2476
    //   #202	-> 2527
    //   #201	-> 2556
    //   #209	-> 2560
    //   #210	-> 2565
    //   #211	-> 2583
    //   #212	-> 2599
    //   #213	-> 2610
    //   #214	-> 2622
    //   #216	-> 2654
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   281	142	28	index0	I
    //   557	25	29	_level	Lnet/minecraft/server/level/ServerLevel;
    //   595	25	29	_level	Lnet/minecraft/server/level/ServerLevel;
    //   633	25	29	_level	Lnet/minecraft/world/level/Level;
    //   477	211	28	index1	I
    //   837	42	30	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   793	86	29	_ent	Lnet/minecraft/world/entity/Entity;
    //   969	40	29	_livingEntity48	Lnet/minecraft/world/entity/LivingEntity;
    //   1047	55	30	_livingEntity51	Lnet/minecraft/world/entity/LivingEntity;
    //   691	521	28	index2	I
    //   1308	25	29	_level	Lnet/minecraft/world/level/Level;
    //   1346	29	29	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1388	29	29	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1241	221	28	index3	I
    //   1601	32	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1777	102	28	_level	Lnet/minecraft/world/level/Level;
    //   1892	102	28	_level	Lnet/minecraft/world/level/Level;
    //   2007	98	28	_level	Lnet/minecraft/world/level/Level;
    //   2118	96	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2227	98	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2338	98	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2457	103	28	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	2655	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2655	1	x	D
    //   0	2655	3	y	D
    //   0	2655	5	z	D
    //   0	2655	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2646	8	attack	Z
    //   12	2643	9	logic_a	Z
    //   15	2640	10	CNT6	D
    //   18	2637	12	y_power	D
    //   21	2634	14	z_power	D
    //   24	2631	16	x_power	D
    //   27	2628	18	range	D
    //   30	2625	20	x_pos	D
    //   33	2622	22	y_pos	D
    //   36	2619	24	z_pos	D
    //   39	2616	26	speed	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICrystalExplodeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */