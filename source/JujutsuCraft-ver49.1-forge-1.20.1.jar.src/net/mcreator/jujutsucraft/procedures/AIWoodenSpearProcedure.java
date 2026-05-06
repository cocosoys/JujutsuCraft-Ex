package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIWoodenSpearProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: iconst_0
    //   13: istore #10
    //   15: dconst_0
    //   16: dstore #11
    //   18: dconst_0
    //   19: dstore #13
    //   21: dconst_0
    //   22: dstore #15
    //   24: dconst_0
    //   25: dstore #17
    //   27: dconst_0
    //   28: dstore #19
    //   30: dconst_0
    //   31: dstore #21
    //   33: dconst_0
    //   34: dstore #23
    //   36: dconst_0
    //   37: dstore #25
    //   39: dconst_0
    //   40: dstore #27
    //   42: aload #7
    //   44: fconst_0
    //   45: putfield f_19789_ : F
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
    //   72: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   75: ldc 'cnt1'
    //   77: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   80: dconst_1
    //   81: dcmpl
    //   82: ifne -> 90
    //   85: aload #7
    //   87: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   90: aload #7
    //   92: instanceof net/mcreator/jujutsucraft/entity/IceSpearEntity
    //   95: ifne -> 106
    //   98: aload #7
    //   100: instanceof net/mcreator/jujutsucraft/entity/IceSpear2Entity
    //   103: ifeq -> 110
    //   106: iconst_1
    //   107: goto -> 111
    //   110: iconst_0
    //   111: istore #10
    //   113: dconst_1
    //   114: aload #7
    //   116: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   119: ldc 'cnt6'
    //   121: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   124: ldc2_w 0.1
    //   127: dmul
    //   128: dadd
    //   129: dstore #11
    //   131: fconst_2
    //   132: aload #7
    //   134: invokevirtual m_20206_ : ()F
    //   137: aload #7
    //   139: invokevirtual m_20205_ : ()F
    //   142: fadd
    //   143: fconst_1
    //   144: fmul
    //   145: fadd
    //   146: f2d
    //   147: dstore #19
    //   149: iconst_0
    //   150: istore #8
    //   152: aload #7
    //   154: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   157: ldc 'x_power'
    //   159: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   162: ldc2_w 2.0
    //   165: invokestatic pow : (DD)D
    //   168: aload #7
    //   170: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   173: ldc 'y_power'
    //   175: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   178: ldc2_w 2.0
    //   181: invokestatic pow : (DD)D
    //   184: dadd
    //   185: aload #7
    //   187: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   190: ldc 'z_power'
    //   192: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   195: ldc2_w 2.0
    //   198: invokestatic pow : (DD)D
    //   201: dadd
    //   202: invokestatic sqrt : (D)D
    //   205: dstore #27
    //   207: dload #27
    //   209: dconst_0
    //   210: dcmpl
    //   211: ifle -> 262
    //   214: aload #7
    //   216: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   219: ldc 'x_power'
    //   221: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   224: dload #27
    //   226: ddiv
    //   227: dstore #17
    //   229: aload #7
    //   231: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   234: ldc 'y_power'
    //   236: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   239: dload #27
    //   241: ddiv
    //   242: dstore #13
    //   244: aload #7
    //   246: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   249: ldc 'z_power'
    //   251: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   254: dload #27
    //   256: ddiv
    //   257: dstore #15
    //   259: goto -> 274
    //   262: dconst_1
    //   263: dstore #27
    //   265: dconst_0
    //   266: dstore #17
    //   268: dconst_1
    //   269: dstore #13
    //   271: dconst_0
    //   272: dstore #15
    //   274: aload #7
    //   276: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   279: ldc 'cnt1'
    //   281: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   284: ldc2_w 8.0
    //   287: dcmpg
    //   288: ifge -> 480
    //   291: aload #7
    //   293: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   296: ldc 'cnt1'
    //   298: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   301: dconst_1
    //   302: dcmpl
    //   303: ifne -> 2119
    //   306: iload #10
    //   308: ifne -> 2119
    //   311: aload #7
    //   313: invokevirtual m_20185_ : ()D
    //   316: dstore #21
    //   318: aload #7
    //   320: invokevirtual m_20186_ : ()D
    //   323: dstore #23
    //   325: aload #7
    //   327: invokevirtual m_20189_ : ()D
    //   330: dstore #25
    //   332: iconst_0
    //   333: istore #29
    //   335: iload #29
    //   337: ldc2_w 4.0
    //   340: dload #19
    //   342: ldc2_w 0.5
    //   345: dmul
    //   346: dadd
    //   347: d2i
    //   348: if_icmpge -> 477
    //   351: aload_0
    //   352: dload #21
    //   354: dload #23
    //   356: dload #25
    //   358: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   361: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   366: invokevirtual m_60815_ : ()Z
    //   369: ifeq -> 450
    //   372: aload_0
    //   373: dload #21
    //   375: dload #17
    //   377: dadd
    //   378: dload #23
    //   380: dload #13
    //   382: dadd
    //   383: dload #25
    //   385: dload #15
    //   387: dadd
    //   388: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   391: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   396: invokevirtual m_60815_ : ()Z
    //   399: ifne -> 450
    //   402: aload_0
    //   403: sipush #2001
    //   406: dload #21
    //   408: dload #17
    //   410: dadd
    //   411: dload #23
    //   413: dload #13
    //   415: dadd
    //   416: dload #25
    //   418: dload #15
    //   420: dadd
    //   421: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   424: aload_0
    //   425: dload #21
    //   427: dload #23
    //   429: dload #25
    //   431: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   434: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   439: invokestatic m_49956_ : (Lnet/minecraft/world/level/block/state/BlockState;)I
    //   442: invokeinterface m_46796_ : (ILnet/minecraft/core/BlockPos;I)V
    //   447: goto -> 477
    //   450: dload #21
    //   452: dload #17
    //   454: dadd
    //   455: dstore #21
    //   457: dload #23
    //   459: dload #13
    //   461: dadd
    //   462: dstore #23
    //   464: dload #25
    //   466: dload #15
    //   468: dadd
    //   469: dstore #25
    //   471: iinc #29, 1
    //   474: goto -> 335
    //   477: goto -> 2119
    //   480: aload #7
    //   482: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   485: ldc 'cnt2'
    //   487: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   490: dconst_0
    //   491: dcmpl
    //   492: ifne -> 1786
    //   495: iconst_0
    //   496: istore #9
    //   498: iload #10
    //   500: ifne -> 747
    //   503: dload #19
    //   505: ldc2_w 18.0
    //   508: dcmpl
    //   509: ifle -> 747
    //   512: aload #7
    //   514: invokevirtual m_20185_ : ()D
    //   517: dstore #21
    //   519: aload #7
    //   521: invokevirtual m_20186_ : ()D
    //   524: dstore #23
    //   526: aload #7
    //   528: invokevirtual m_20189_ : ()D
    //   531: dstore #25
    //   533: iconst_0
    //   534: istore #29
    //   536: iload #29
    //   538: ldc2_w 4.0
    //   541: dload #19
    //   543: ldc2_w 0.5
    //   546: dmul
    //   547: dadd
    //   548: d2i
    //   549: if_icmpge -> 747
    //   552: aload_0
    //   553: dload #21
    //   555: dload #23
    //   557: dload #25
    //   559: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   562: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   567: invokevirtual m_60815_ : ()Z
    //   570: ifne -> 720
    //   573: aload_0
    //   574: dload #21
    //   576: dload #17
    //   578: dsub
    //   579: dload #23
    //   581: dload #13
    //   583: dsub
    //   584: dload #25
    //   586: dload #15
    //   588: dsub
    //   589: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   592: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   597: invokevirtual m_60815_ : ()Z
    //   600: ifeq -> 720
    //   603: aload_0
    //   604: instanceof net/minecraft/server/level/ServerLevel
    //   607: ifeq -> 641
    //   610: aload_0
    //   611: checkcast net/minecraft/server/level/ServerLevel
    //   614: astore #30
    //   616: aload #30
    //   618: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   621: dload #21
    //   623: dload #23
    //   625: dload #25
    //   627: dload #19
    //   629: d2i
    //   630: dload #19
    //   632: dload #19
    //   634: dload #19
    //   636: dconst_1
    //   637: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   640: pop
    //   641: aload_0
    //   642: instanceof net/minecraft/server/level/ServerLevel
    //   645: ifeq -> 679
    //   648: aload_0
    //   649: checkcast net/minecraft/server/level/ServerLevel
    //   652: astore #30
    //   654: aload #30
    //   656: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   659: dload #21
    //   661: dload #23
    //   663: dload #25
    //   665: dload #19
    //   667: d2i
    //   668: dload #19
    //   670: dload #19
    //   672: dload #19
    //   674: dconst_1
    //   675: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   678: pop
    //   679: aload_0
    //   680: instanceof net/minecraft/world/level/Level
    //   683: ifeq -> 717
    //   686: aload_0
    //   687: checkcast net/minecraft/world/level/Level
    //   690: astore #30
    //   692: aload #30
    //   694: invokevirtual m_5776_ : ()Z
    //   697: ifne -> 717
    //   700: aload #30
    //   702: aconst_null
    //   703: dload #21
    //   705: dload #23
    //   707: dload #25
    //   709: fconst_0
    //   710: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   713: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   716: pop
    //   717: goto -> 747
    //   720: dload #21
    //   722: dload #17
    //   724: dadd
    //   725: dstore #21
    //   727: dload #23
    //   729: dload #13
    //   731: dadd
    //   732: dstore #23
    //   734: dload #25
    //   736: dload #15
    //   738: dadd
    //   739: dstore #25
    //   741: iinc #29, 1
    //   744: goto -> 536
    //   747: iconst_0
    //   748: istore #29
    //   750: iload #29
    //   752: dload #27
    //   754: ldc2_w 3.0
    //   757: dmul
    //   758: dconst_1
    //   759: invokestatic max : (DD)D
    //   762: d2i
    //   763: if_icmpge -> 1352
    //   766: aload #7
    //   768: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   771: ldc 'Damage'
    //   773: ldc2_w 15.0
    //   776: dload #11
    //   778: dmul
    //   779: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   782: aload #7
    //   784: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   787: ldc 'knockback'
    //   789: iload #10
    //   791: ifeq -> 800
    //   794: ldc2_w 0.01
    //   797: goto -> 812
    //   800: ldc2_w 0.25
    //   803: dload #11
    //   805: ldc2_w 2.0
    //   808: invokestatic pow : (DD)D
    //   811: dmul
    //   812: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   815: aload #7
    //   817: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   820: ldc 'Range'
    //   822: dload #19
    //   824: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   827: aload #7
    //   829: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   832: ldc 'effect'
    //   834: iload #10
    //   836: ifeq -> 844
    //   839: bipush #14
    //   841: goto -> 845
    //   844: iconst_1
    //   845: i2d
    //   846: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   849: aload_0
    //   850: aload #7
    //   852: invokevirtual m_20185_ : ()D
    //   855: aload #7
    //   857: invokevirtual m_20186_ : ()D
    //   860: aload #7
    //   862: invokevirtual m_20206_ : ()F
    //   865: f2d
    //   866: ldc2_w 0.5
    //   869: dmul
    //   870: dadd
    //   871: aload #7
    //   873: invokevirtual m_20189_ : ()D
    //   876: aload #7
    //   878: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   881: iload #10
    //   883: ifne -> 976
    //   886: aload #7
    //   888: astore #30
    //   890: aload #30
    //   892: aload #7
    //   894: invokevirtual m_20185_ : ()D
    //   897: dload #17
    //   899: dadd
    //   900: aload #7
    //   902: invokevirtual m_20186_ : ()D
    //   905: dload #13
    //   907: dadd
    //   908: aload #7
    //   910: invokevirtual m_20189_ : ()D
    //   913: dload #15
    //   915: dadd
    //   916: invokevirtual m_6021_ : (DDD)V
    //   919: aload #30
    //   921: instanceof net/minecraft/server/level/ServerPlayer
    //   924: ifeq -> 976
    //   927: aload #30
    //   929: checkcast net/minecraft/server/level/ServerPlayer
    //   932: astore #31
    //   934: aload #31
    //   936: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   939: aload #7
    //   941: invokevirtual m_20185_ : ()D
    //   944: dload #17
    //   946: dadd
    //   947: aload #7
    //   949: invokevirtual m_20186_ : ()D
    //   952: dload #13
    //   954: dadd
    //   955: aload #7
    //   957: invokevirtual m_20189_ : ()D
    //   960: dload #15
    //   962: dadd
    //   963: aload #30
    //   965: invokevirtual m_146908_ : ()F
    //   968: aload #30
    //   970: invokevirtual m_146909_ : ()F
    //   973: invokevirtual m_9774_ : (DDDFF)V
    //   976: aload #7
    //   978: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   981: ldc 'movement_amount'
    //   983: aload #7
    //   985: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   988: ldc 'movement_amount'
    //   990: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   993: dconst_1
    //   994: dadd
    //   995: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   998: aload #7
    //   1000: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1003: ldc 'movement_amount'
    //   1005: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1008: ldc2_w 0.4
    //   1011: dload #19
    //   1013: dmul
    //   1014: dcmpl
    //   1015: ifge -> 1023
    //   1018: iload #10
    //   1020: ifeq -> 1346
    //   1023: aload_0
    //   1024: aload #7
    //   1026: invokevirtual m_20185_ : ()D
    //   1029: aload #7
    //   1031: invokevirtual m_20186_ : ()D
    //   1034: aload #7
    //   1036: invokevirtual m_20189_ : ()D
    //   1039: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1042: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1047: invokevirtual m_60815_ : ()Z
    //   1050: ifeq -> 1058
    //   1053: iload #10
    //   1055: ifeq -> 1346
    //   1058: iconst_1
    //   1059: istore #9
    //   1061: aload #7
    //   1063: instanceof net/minecraft/world/entity/LivingEntity
    //   1066: ifeq -> 1116
    //   1069: aload #7
    //   1071: checkcast net/minecraft/world/entity/LivingEntity
    //   1074: astore #30
    //   1076: aload #30
    //   1078: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1081: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1084: invokevirtual get : ()Ljava/lang/Object;
    //   1087: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1090: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1093: ifeq -> 1116
    //   1096: aload #30
    //   1098: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1101: invokevirtual get : ()Ljava/lang/Object;
    //   1104: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1107: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1110: invokevirtual m_22115_ : ()D
    //   1113: goto -> 1117
    //   1116: dconst_0
    //   1117: dconst_1
    //   1118: dconst_1
    //   1119: aload #7
    //   1121: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1124: ldc 'cnt6'
    //   1126: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1129: ldc2_w 0.2
    //   1132: dmul
    //   1133: dadd
    //   1134: dmul
    //   1135: dcmpg
    //   1136: ifge -> 1209
    //   1139: aload #7
    //   1141: instanceof net/minecraft/world/entity/LivingEntity
    //   1144: ifeq -> 1209
    //   1147: aload #7
    //   1149: checkcast net/minecraft/world/entity/LivingEntity
    //   1152: astore #31
    //   1154: aload #31
    //   1156: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1159: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1162: invokevirtual get : ()Ljava/lang/Object;
    //   1165: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1168: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1171: ifeq -> 1209
    //   1174: aload #31
    //   1176: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1179: invokevirtual get : ()Ljava/lang/Object;
    //   1182: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1185: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1188: dconst_1
    //   1189: dconst_1
    //   1190: aload #7
    //   1192: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1195: ldc 'cnt6'
    //   1197: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1200: ldc2_w 0.2
    //   1203: dmul
    //   1204: dadd
    //   1205: dmul
    //   1206: invokevirtual m_22100_ : (D)V
    //   1209: aload #7
    //   1211: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1214: ldc 'cnt_bullet_hit'
    //   1216: ldc2_w 15.0
    //   1219: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1222: aload_0
    //   1223: aload #7
    //   1225: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1228: aload #7
    //   1230: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1233: ldc 'Damage'
    //   1235: ldc2_w 15.0
    //   1238: dload #11
    //   1240: dmul
    //   1241: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1244: aload #7
    //   1246: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1249: ldc 'knockback'
    //   1251: iload #10
    //   1253: ifeq -> 1262
    //   1256: ldc2_w 0.01
    //   1259: goto -> 1274
    //   1262: ldc2_w 0.25
    //   1265: dload #11
    //   1267: ldc2_w 2.0
    //   1270: invokestatic pow : (DD)D
    //   1273: dmul
    //   1274: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1277: aload #7
    //   1279: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1282: ldc 'Range'
    //   1284: dload #19
    //   1286: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1289: aload #7
    //   1291: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1294: ldc 'effect'
    //   1296: iload #10
    //   1298: ifeq -> 1306
    //   1301: bipush #14
    //   1303: goto -> 1307
    //   1306: iconst_1
    //   1307: i2d
    //   1308: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1311: aload_0
    //   1312: aload #7
    //   1314: invokevirtual m_20185_ : ()D
    //   1317: aload #7
    //   1319: invokevirtual m_20186_ : ()D
    //   1322: aload #7
    //   1324: invokevirtual m_20206_ : ()F
    //   1327: f2d
    //   1328: ldc2_w 0.5
    //   1331: dmul
    //   1332: dadd
    //   1333: aload #7
    //   1335: invokevirtual m_20189_ : ()D
    //   1338: aload #7
    //   1340: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1343: goto -> 1352
    //   1346: iinc #29, 1
    //   1349: goto -> 750
    //   1352: iload #9
    //   1354: ifeq -> 1780
    //   1357: aload #7
    //   1359: invokevirtual m_20185_ : ()D
    //   1362: dstore #21
    //   1364: aload #7
    //   1366: invokevirtual m_20186_ : ()D
    //   1369: dstore #23
    //   1371: aload #7
    //   1373: invokevirtual m_20189_ : ()D
    //   1376: dstore #25
    //   1378: iload #10
    //   1380: ifeq -> 1545
    //   1383: aload_0
    //   1384: instanceof net/minecraft/world/level/Level
    //   1387: ifeq -> 1494
    //   1390: aload_0
    //   1391: checkcast net/minecraft/world/level/Level
    //   1394: astore #29
    //   1396: aload #29
    //   1398: invokevirtual m_5776_ : ()Z
    //   1401: ifne -> 1452
    //   1404: aload #29
    //   1406: aconst_null
    //   1407: dload #21
    //   1409: dload #23
    //   1411: dload #25
    //   1413: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1416: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1419: new net/minecraft/resources/ResourceLocation
    //   1422: dup
    //   1423: ldc_w 'jujutsucraft:ice_generate'
    //   1426: invokespecial <init> : (Ljava/lang/String;)V
    //   1429: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1434: checkcast net/minecraft/sounds/SoundEvent
    //   1437: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1440: ldc_w 0.4
    //   1443: ldc_w 1.1
    //   1446: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1449: goto -> 1494
    //   1452: aload #29
    //   1454: dload #21
    //   1456: dload #23
    //   1458: dload #25
    //   1460: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1463: new net/minecraft/resources/ResourceLocation
    //   1466: dup
    //   1467: ldc_w 'jujutsucraft:ice_generate'
    //   1470: invokespecial <init> : (Ljava/lang/String;)V
    //   1473: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1478: checkcast net/minecraft/sounds/SoundEvent
    //   1481: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1484: ldc_w 0.4
    //   1487: ldc_w 1.1
    //   1490: iconst_0
    //   1491: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1494: aload_0
    //   1495: instanceof net/minecraft/server/level/ServerLevel
    //   1498: ifeq -> 1542
    //   1501: aload_0
    //   1502: checkcast net/minecraft/server/level/ServerLevel
    //   1505: astore #29
    //   1507: aload #29
    //   1509: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_ICE : Lnet/minecraftforge/registries/RegistryObject;
    //   1512: invokevirtual get : ()Ljava/lang/Object;
    //   1515: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1518: dload #21
    //   1520: dload #23
    //   1522: dload #25
    //   1524: bipush #8
    //   1526: ldc2_w 0.5
    //   1529: ldc2_w 0.5
    //   1532: ldc2_w 0.5
    //   1535: ldc2_w 0.5
    //   1538: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1541: pop
    //   1542: goto -> 1769
    //   1545: iconst_0
    //   1546: istore #29
    //   1548: iload #29
    //   1550: dload #19
    //   1552: ldc2_w 0.5
    //   1555: dmul
    //   1556: d2i
    //   1557: if_icmpge -> 1769
    //   1560: dload #21
    //   1562: dload #17
    //   1564: dsub
    //   1565: dstore #21
    //   1567: dload #23
    //   1569: dload #13
    //   1571: dsub
    //   1572: dstore #23
    //   1574: dload #25
    //   1576: dload #15
    //   1578: dsub
    //   1579: dstore #25
    //   1581: aload_0
    //   1582: dload #21
    //   1584: dload #23
    //   1586: dload #25
    //   1588: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1591: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1596: invokevirtual m_60815_ : ()Z
    //   1599: ifeq -> 1763
    //   1602: aload_0
    //   1603: instanceof net/minecraft/world/level/Level
    //   1606: ifeq -> 1640
    //   1609: aload_0
    //   1610: checkcast net/minecraft/world/level/Level
    //   1613: astore #30
    //   1615: aload #30
    //   1617: invokevirtual m_5776_ : ()Z
    //   1620: ifne -> 1640
    //   1623: aload #30
    //   1625: aconst_null
    //   1626: dload #21
    //   1628: dload #23
    //   1630: dload #25
    //   1632: fconst_0
    //   1633: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1636: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1639: pop
    //   1640: aload_0
    //   1641: instanceof net/minecraft/server/level/ServerLevel
    //   1644: ifeq -> 1682
    //   1647: aload_0
    //   1648: checkcast net/minecraft/server/level/ServerLevel
    //   1651: astore #30
    //   1653: aload #30
    //   1655: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1658: dload #21
    //   1660: dload #23
    //   1662: dload #25
    //   1664: bipush #8
    //   1666: ldc2_w 0.5
    //   1669: ldc2_w 0.5
    //   1672: ldc2_w 0.5
    //   1675: ldc2_w 0.5
    //   1678: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1681: pop
    //   1682: aload_0
    //   1683: instanceof net/minecraft/server/level/ServerLevel
    //   1686: ifeq -> 1724
    //   1689: aload_0
    //   1690: checkcast net/minecraft/server/level/ServerLevel
    //   1693: astore #30
    //   1695: aload #30
    //   1697: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1700: dload #21
    //   1702: dload #23
    //   1704: dload #25
    //   1706: bipush #8
    //   1708: ldc2_w 0.5
    //   1711: ldc2_w 0.5
    //   1714: ldc2_w 0.5
    //   1717: ldc2_w 0.5
    //   1720: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1723: pop
    //   1724: aload_0
    //   1725: sipush #2001
    //   1728: dload #21
    //   1730: dload #23
    //   1732: dload #25
    //   1734: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1737: aload_0
    //   1738: dload #21
    //   1740: dload #23
    //   1742: dload #25
    //   1744: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1747: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1752: invokestatic m_49956_ : (Lnet/minecraft/world/level/block/state/BlockState;)I
    //   1755: invokeinterface m_46796_ : (ILnet/minecraft/core/BlockPos;I)V
    //   1760: goto -> 1769
    //   1763: iinc #29, 1
    //   1766: goto -> 1548
    //   1769: aload #7
    //   1771: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1774: ldc 'cnt2'
    //   1776: dconst_1
    //   1777: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1780: iconst_1
    //   1781: istore #8
    //   1783: goto -> 2119
    //   1786: aload #7
    //   1788: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1791: ldc 'cnt2'
    //   1793: aload #7
    //   1795: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1798: ldc 'cnt2'
    //   1800: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1803: dconst_1
    //   1804: dadd
    //   1805: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1808: aload #7
    //   1810: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1813: ldc_w 'cnt3'
    //   1816: aload #7
    //   1818: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1821: ldc_w 'cnt3'
    //   1824: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1827: dconst_1
    //   1828: dadd
    //   1829: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1832: aload #7
    //   1834: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1837: ldc_w 'move'
    //   1840: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1843: dconst_0
    //   1844: dcmpl
    //   1845: ifne -> 2109
    //   1848: iload #10
    //   1850: ifeq -> 1981
    //   1853: aload #7
    //   1855: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1858: ldc_w 'cnt3'
    //   1861: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1864: ldc2_w 20.0
    //   1867: dcmpl
    //   1868: ifle -> 2119
    //   1871: aload #7
    //   1873: astore #29
    //   1875: aload #29
    //   1877: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1880: invokevirtual m_5776_ : ()Z
    //   1883: ifne -> 1978
    //   1886: aload #29
    //   1888: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1891: ifnull -> 1978
    //   1894: aload #29
    //   1896: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1899: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1902: new net/minecraft/commands/CommandSourceStack
    //   1905: dup
    //   1906: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1909: aload #29
    //   1911: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1914: aload #29
    //   1916: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1919: aload #29
    //   1921: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1924: instanceof net/minecraft/server/level/ServerLevel
    //   1927: ifeq -> 1941
    //   1930: aload #29
    //   1932: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1935: checkcast net/minecraft/server/level/ServerLevel
    //   1938: goto -> 1942
    //   1941: aconst_null
    //   1942: iconst_4
    //   1943: aload #29
    //   1945: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1948: invokeinterface getString : ()Ljava/lang/String;
    //   1953: aload #29
    //   1955: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1958: aload #29
    //   1960: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1963: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1966: aload #29
    //   1968: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1971: ldc_w 'kill @s'
    //   1974: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1977: pop
    //   1978: goto -> 2119
    //   1981: aload #7
    //   1983: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1986: ldc_w 'cnt3'
    //   1989: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1992: ldc2_w 60.0
    //   1995: dcmpl
    //   1996: ifle -> 2119
    //   1999: aload #7
    //   2001: astore #29
    //   2003: aload #29
    //   2005: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2008: invokevirtual m_5776_ : ()Z
    //   2011: ifne -> 2106
    //   2014: aload #29
    //   2016: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2019: ifnull -> 2106
    //   2022: aload #29
    //   2024: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2027: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2030: new net/minecraft/commands/CommandSourceStack
    //   2033: dup
    //   2034: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2037: aload #29
    //   2039: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2042: aload #29
    //   2044: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2047: aload #29
    //   2049: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2052: instanceof net/minecraft/server/level/ServerLevel
    //   2055: ifeq -> 2069
    //   2058: aload #29
    //   2060: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2063: checkcast net/minecraft/server/level/ServerLevel
    //   2066: goto -> 2070
    //   2069: aconst_null
    //   2070: iconst_4
    //   2071: aload #29
    //   2073: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2076: invokeinterface getString : ()Ljava/lang/String;
    //   2081: aload #29
    //   2083: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2086: aload #29
    //   2088: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2091: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2094: aload #29
    //   2096: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2099: ldc_w 'kill @s'
    //   2102: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2105: pop
    //   2106: goto -> 2119
    //   2109: aload_0
    //   2110: dload_1
    //   2111: dload_3
    //   2112: dload #5
    //   2114: aload #7
    //   2116: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2119: aload #7
    //   2121: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2124: ldc_w 'move'
    //   2127: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2130: dconst_0
    //   2131: dcmpl
    //   2132: ifne -> 2372
    //   2135: iload #8
    //   2137: ifeq -> 2262
    //   2140: aload #7
    //   2142: new net/minecraft/world/phys/Vec3
    //   2145: dup
    //   2146: dload #17
    //   2148: dload #13
    //   2150: dload #15
    //   2152: invokespecial <init> : (DDD)V
    //   2155: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2158: aload #7
    //   2160: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2163: ldc 'Damage'
    //   2165: ldc2_w 15.0
    //   2168: dload #11
    //   2170: dmul
    //   2171: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2174: aload #7
    //   2176: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2179: ldc 'effect'
    //   2181: iload #10
    //   2183: ifeq -> 2191
    //   2186: bipush #14
    //   2188: goto -> 2192
    //   2191: iconst_1
    //   2192: i2d
    //   2193: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2196: aload #7
    //   2198: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2201: ldc 'knockback'
    //   2203: iload #10
    //   2205: ifeq -> 2212
    //   2208: dconst_1
    //   2209: goto -> 2215
    //   2212: ldc2_w 0.01
    //   2215: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2218: aload #7
    //   2220: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2223: ldc 'Range'
    //   2225: dload #19
    //   2227: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2230: aload_0
    //   2231: aload #7
    //   2233: invokevirtual m_20185_ : ()D
    //   2236: aload #7
    //   2238: invokevirtual m_20186_ : ()D
    //   2241: aload #7
    //   2243: invokevirtual m_20206_ : ()F
    //   2246: f2d
    //   2247: ldc2_w 0.5
    //   2250: dmul
    //   2251: dadd
    //   2252: aload #7
    //   2254: invokevirtual m_20189_ : ()D
    //   2257: aload #7
    //   2259: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2262: iload #10
    //   2264: ifeq -> 2372
    //   2267: aload #7
    //   2269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2272: ldc 'cnt1'
    //   2274: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2277: ldc2_w 20.0
    //   2280: drem
    //   2281: ldc2_w 10.0
    //   2284: dcmpl
    //   2285: ifne -> 2372
    //   2288: aload #7
    //   2290: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2293: ldc 'Damage'
    //   2295: dconst_1
    //   2296: dload #11
    //   2298: dmul
    //   2299: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2302: aload #7
    //   2304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2307: ldc 'Range'
    //   2309: dload #19
    //   2311: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2314: aload #7
    //   2316: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2319: ldc 'knockback'
    //   2321: ldc2_w 0.01
    //   2324: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2327: aload #7
    //   2329: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2332: ldc 'effect'
    //   2334: ldc2_w 14.0
    //   2337: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2340: aload_0
    //   2341: aload #7
    //   2343: invokevirtual m_20185_ : ()D
    //   2346: aload #7
    //   2348: invokevirtual m_20186_ : ()D
    //   2351: aload #7
    //   2353: invokevirtual m_20206_ : ()F
    //   2356: f2d
    //   2357: ldc2_w 0.5
    //   2360: dmul
    //   2361: dadd
    //   2362: aload #7
    //   2364: invokevirtual m_20189_ : ()D
    //   2367: aload #7
    //   2369: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2372: iload #10
    //   2374: ifne -> 2457
    //   2377: aload #7
    //   2379: invokevirtual m_6084_ : ()Z
    //   2382: ifne -> 2555
    //   2385: aload_0
    //   2386: sipush #2001
    //   2389: dload_1
    //   2390: dload_3
    //   2391: aload #7
    //   2393: invokevirtual m_20206_ : ()F
    //   2396: f2d
    //   2397: ldc2_w 0.5
    //   2400: dmul
    //   2401: dadd
    //   2402: dload #5
    //   2404: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2407: aload #7
    //   2409: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   2412: ifeq -> 2424
    //   2415: getstatic net/minecraft/world/level/block/Blocks.f_50652_ : Lnet/minecraft/world/level/block/Block;
    //   2418: invokevirtual m_49966_ : ()Lnet/minecraft/world/level/block/state/BlockState;
    //   2421: goto -> 2430
    //   2424: getstatic net/minecraft/world/level/block/Blocks.f_50011_ : Lnet/minecraft/world/level/block/Block;
    //   2427: invokevirtual m_49966_ : ()Lnet/minecraft/world/level/block/state/BlockState;
    //   2430: invokestatic m_49956_ : (Lnet/minecraft/world/level/block/state/BlockState;)I
    //   2433: invokeinterface m_46796_ : (ILnet/minecraft/core/BlockPos;I)V
    //   2438: aload #7
    //   2440: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2443: invokevirtual m_5776_ : ()Z
    //   2446: ifne -> 2555
    //   2449: aload #7
    //   2451: invokevirtual m_146870_ : ()V
    //   2454: goto -> 2555
    //   2457: invokestatic random : ()D
    //   2460: ldc2_w 0.5
    //   2463: dcmpg
    //   2464: ifge -> 2510
    //   2467: aload_0
    //   2468: instanceof net/minecraft/server/level/ServerLevel
    //   2471: ifeq -> 2510
    //   2474: aload_0
    //   2475: checkcast net/minecraft/server/level/ServerLevel
    //   2478: astore #29
    //   2480: aload #29
    //   2482: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_ICE : Lnet/minecraftforge/registries/RegistryObject;
    //   2485: invokevirtual get : ()Ljava/lang/Object;
    //   2488: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2491: dload_1
    //   2492: dload_3
    //   2493: dload #5
    //   2495: iconst_1
    //   2496: ldc2_w 1.5
    //   2499: ldc2_w 0.25
    //   2502: ldc2_w 1.5
    //   2505: dconst_0
    //   2506: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2509: pop
    //   2510: invokestatic random : ()D
    //   2513: ldc2_w 0.1
    //   2516: dcmpg
    //   2517: ifge -> 2555
    //   2520: aload_0
    //   2521: instanceof net/minecraft/server/level/ServerLevel
    //   2524: ifeq -> 2555
    //   2527: aload_0
    //   2528: checkcast net/minecraft/server/level/ServerLevel
    //   2531: astore #29
    //   2533: aload #29
    //   2535: getstatic net/minecraft/core/particles/ParticleTypes.f_123815_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2538: dload_1
    //   2539: dload_3
    //   2540: dload #5
    //   2542: iconst_1
    //   2543: ldc2_w 1.5
    //   2546: dconst_1
    //   2547: ldc2_w 1.5
    //   2550: dconst_0
    //   2551: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2554: pop
    //   2555: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #29	-> 0
    //   #30	-> 5
    //   #31	-> 6
    //   #32	-> 9
    //   #33	-> 12
    //   #34	-> 15
    //   #35	-> 18
    //   #36	-> 21
    //   #37	-> 24
    //   #38	-> 27
    //   #39	-> 30
    //   #40	-> 33
    //   #41	-> 36
    //   #42	-> 39
    //   #43	-> 42
    //   #44	-> 48
    //   #45	-> 70
    //   #46	-> 85
    //   #48	-> 90
    //   #49	-> 113
    //   #50	-> 131
    //   #51	-> 149
    //   #52	-> 152
    //   #53	-> 207
    //   #54	-> 214
    //   #55	-> 229
    //   #56	-> 244
    //   #58	-> 262
    //   #59	-> 265
    //   #60	-> 268
    //   #61	-> 271
    //   #63	-> 274
    //   #64	-> 291
    //   #65	-> 306
    //   #66	-> 311
    //   #67	-> 318
    //   #68	-> 325
    //   #69	-> 332
    //   #70	-> 351
    //   #71	-> 402
    //   #72	-> 447
    //   #74	-> 450
    //   #75	-> 457
    //   #76	-> 464
    //   #69	-> 471
    //   #82	-> 480
    //   #83	-> 495
    //   #84	-> 498
    //   #85	-> 503
    //   #86	-> 512
    //   #87	-> 519
    //   #88	-> 526
    //   #89	-> 533
    //   #90	-> 552
    //   #91	-> 603
    //   #92	-> 616
    //   #93	-> 641
    //   #94	-> 654
    //   #95	-> 679
    //   #96	-> 700
    //   #97	-> 717
    //   #99	-> 720
    //   #100	-> 727
    //   #101	-> 734
    //   #89	-> 741
    //   #105	-> 747
    //   #106	-> 766
    //   #107	-> 782
    //   #108	-> 815
    //   #109	-> 827
    //   #110	-> 849
    //   #111	-> 881
    //   #113	-> 886
    //   #114	-> 890
    //   #115	-> 919
    //   #116	-> 934
    //   #119	-> 976
    //   #120	-> 998
    //   #121	-> 1023
    //   #122	-> 1058
    //   #123	-> 1061
    //   #124	-> 1096
    //   #125	-> 1116
    //   #126	-> 1139
    //   #127	-> 1174
    //   #129	-> 1209
    //   #130	-> 1222
    //   #131	-> 1228
    //   #132	-> 1244
    //   #133	-> 1277
    //   #134	-> 1289
    //   #135	-> 1311
    //   #136	-> 1343
    //   #105	-> 1346
    //   #140	-> 1352
    //   #141	-> 1357
    //   #142	-> 1364
    //   #143	-> 1371
    //   #144	-> 1378
    //   #145	-> 1383
    //   #146	-> 1396
    //   #147	-> 1404
    //   #149	-> 1452
    //   #152	-> 1494
    //   #153	-> 1507
    //   #155	-> 1545
    //   #156	-> 1560
    //   #157	-> 1567
    //   #158	-> 1574
    //   #159	-> 1581
    //   #160	-> 1602
    //   #161	-> 1623
    //   #162	-> 1640
    //   #163	-> 1653
    //   #164	-> 1682
    //   #165	-> 1695
    //   #166	-> 1724
    //   #167	-> 1760
    //   #155	-> 1763
    //   #171	-> 1769
    //   #173	-> 1780
    //   #175	-> 1786
    //   #176	-> 1808
    //   #177	-> 1832
    //   #178	-> 1848
    //   #179	-> 1853
    //   #181	-> 1871
    //   #182	-> 1875
    //   #183	-> 1894
    //   #184	-> 1945
    //   #183	-> 1974
    //   #186	-> 1978
    //   #189	-> 1981
    //   #191	-> 1999
    //   #192	-> 2003
    //   #193	-> 2022
    //   #194	-> 2073
    //   #193	-> 2102
    //   #196	-> 2106
    //   #200	-> 2109
    //   #204	-> 2119
    //   #205	-> 2135
    //   #206	-> 2140
    //   #207	-> 2158
    //   #208	-> 2174
    //   #209	-> 2196
    //   #210	-> 2218
    //   #211	-> 2230
    //   #213	-> 2262
    //   #214	-> 2267
    //   #215	-> 2288
    //   #216	-> 2302
    //   #217	-> 2314
    //   #218	-> 2327
    //   #219	-> 2340
    //   #223	-> 2372
    //   #224	-> 2377
    //   #225	-> 2385
    //   #226	-> 2438
    //   #227	-> 2449
    //   #230	-> 2457
    //   #231	-> 2467
    //   #232	-> 2480
    //   #234	-> 2510
    //   #235	-> 2520
    //   #236	-> 2533
    //   #239	-> 2555
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   335	142	29	index0	I
    //   616	25	30	_level	Lnet/minecraft/server/level/ServerLevel;
    //   654	25	30	_level	Lnet/minecraft/server/level/ServerLevel;
    //   692	25	30	_level	Lnet/minecraft/world/level/Level;
    //   536	211	29	index1	I
    //   934	42	31	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   890	86	30	_ent	Lnet/minecraft/world/entity/Entity;
    //   1076	40	30	_livingEntity52	Lnet/minecraft/world/entity/LivingEntity;
    //   1154	55	31	_livingEntity55	Lnet/minecraft/world/entity/LivingEntity;
    //   750	602	29	index2	I
    //   1396	98	29	_level	Lnet/minecraft/world/level/Level;
    //   1507	35	29	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1615	25	30	_level	Lnet/minecraft/world/level/Level;
    //   1653	29	30	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1695	29	30	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1548	221	29	index3	I
    //   1875	103	29	_ent	Lnet/minecraft/world/entity/Entity;
    //   2003	103	29	_ent	Lnet/minecraft/world/entity/Entity;
    //   2480	30	29	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2533	22	29	_level	Lnet/minecraft/server/level/ServerLevel;
    //   0	2556	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2556	1	x	D
    //   0	2556	3	y	D
    //   0	2556	5	z	D
    //   0	2556	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2547	8	attack	Z
    //   12	2544	9	logic_a	Z
    //   15	2541	10	ice	Z
    //   18	2538	11	CNT6	D
    //   21	2535	13	y_power	D
    //   24	2532	15	z_power	D
    //   27	2529	17	x_power	D
    //   30	2526	19	range	D
    //   33	2523	21	x_pos	D
    //   36	2520	23	y_pos	D
    //   39	2517	25	z_pos	D
    //   42	2514	27	speed	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIWoodenSpearProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */