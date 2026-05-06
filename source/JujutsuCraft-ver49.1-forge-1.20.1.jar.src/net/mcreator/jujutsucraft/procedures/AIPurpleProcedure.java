package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIPurpleProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: aconst_null
    //   7: astore #8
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
    //   42: dconst_0
    //   43: dstore #29
    //   45: dconst_0
    //   46: dstore #31
    //   48: dconst_0
    //   49: dstore #33
    //   51: aload #7
    //   53: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   56: ldc 'explode'
    //   58: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   61: istore #9
    //   63: dconst_1
    //   64: aload #7
    //   66: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   69: ldc 'cnt6'
    //   71: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   74: ldc2_w 0.1
    //   77: dmul
    //   78: dadd
    //   79: dstore #29
    //   81: aload #7
    //   83: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   86: dstore #13
    //   88: iload #9
    //   90: ifeq -> 127
    //   93: dload #13
    //   95: ldc2_w 3.0
    //   98: dmul
    //   99: dstore #13
    //   101: aload #7
    //   103: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   106: ldc 'cnt3'
    //   108: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   111: dconst_0
    //   112: dcmpl
    //   113: ifne -> 127
    //   116: aload #7
    //   118: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   121: ldc 'cnt3'
    //   123: dconst_1
    //   124: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   127: aload #7
    //   129: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   132: ldc 'NameRanged_ranged'
    //   134: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   137: dconst_0
    //   138: dcmpl
    //   139: ifeq -> 2759
    //   142: aload #7
    //   144: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   147: ldc 'cnt3'
    //   149: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   152: dconst_0
    //   153: dcmpl
    //   154: ifne -> 428
    //   157: iconst_0
    //   158: istore #10
    //   160: aload_0
    //   161: aload #7
    //   163: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   166: ifeq -> 283
    //   169: aload_0
    //   170: aload #7
    //   172: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   175: ldc 'OWNER_UUID'
    //   177: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   180: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   183: astore #8
    //   185: aload #7
    //   187: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   190: ldc 'NameRanged_ranged'
    //   192: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   195: aload #8
    //   197: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   200: ldc 'NameRanged'
    //   202: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   205: dcmpl
    //   206: ifne -> 283
    //   209: iconst_1
    //   210: istore #10
    //   212: aload #7
    //   214: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   217: ldc 'x_power'
    //   219: aload #8
    //   221: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   224: ldc 'x_power'
    //   226: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   229: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   232: aload #7
    //   234: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   237: ldc 'y_power'
    //   239: aload #8
    //   241: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   244: ldc 'y_power'
    //   246: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   249: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   252: aload #7
    //   254: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   257: ldc 'z_power'
    //   259: aload #8
    //   261: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   264: ldc 'z_power'
    //   266: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   269: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   272: aload #7
    //   274: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   277: ldc 'cnt3'
    //   279: dconst_1
    //   280: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   283: invokestatic random : ()D
    //   286: ldc2_w 0.05
    //   289: dcmpg
    //   290: ifge -> 404
    //   293: aload_0
    //   294: instanceof net/minecraft/world/level/Level
    //   297: ifeq -> 404
    //   300: aload_0
    //   301: checkcast net/minecraft/world/level/Level
    //   304: astore #35
    //   306: aload #35
    //   308: invokevirtual m_5776_ : ()Z
    //   311: ifne -> 362
    //   314: aload #35
    //   316: aconst_null
    //   317: dload_1
    //   318: dload_3
    //   319: dload #5
    //   321: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   324: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   327: new net/minecraft/resources/ResourceLocation
    //   330: dup
    //   331: ldc 'jujutsucraft:electric_shock'
    //   333: invokespecial <init> : (Ljava/lang/String;)V
    //   336: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   341: checkcast net/minecraft/sounds/SoundEvent
    //   344: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   347: fconst_2
    //   348: ldc2_w 0.5
    //   351: invokestatic random : ()D
    //   354: dadd
    //   355: d2f
    //   356: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   359: goto -> 404
    //   362: aload #35
    //   364: dload_1
    //   365: dload_3
    //   366: dload #5
    //   368: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   371: new net/minecraft/resources/ResourceLocation
    //   374: dup
    //   375: ldc 'jujutsucraft:electric_shock'
    //   377: invokespecial <init> : (Ljava/lang/String;)V
    //   380: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   385: checkcast net/minecraft/sounds/SoundEvent
    //   388: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   391: fconst_2
    //   392: ldc2_w 0.5
    //   395: invokestatic random : ()D
    //   398: dadd
    //   399: d2f
    //   400: iconst_0
    //   401: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   404: iload #10
    //   406: ifeq -> 417
    //   409: aload #7
    //   411: invokevirtual m_6084_ : ()Z
    //   414: ifne -> 428
    //   417: aload #7
    //   419: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   422: ldc 'cnt3'
    //   424: dconst_1
    //   425: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   428: aload #7
    //   430: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   433: ldc 'cnt3'
    //   435: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   438: dconst_0
    //   439: dcmpl
    //   440: ifeq -> 2759
    //   443: aload #7
    //   445: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   448: ldc 'cnt1'
    //   450: aload #7
    //   452: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   455: ldc 'cnt1'
    //   457: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   460: dconst_1
    //   461: dadd
    //   462: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   465: aload #7
    //   467: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   470: ldc 'cnt1'
    //   472: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   475: ldc2_w 10.0
    //   478: dcmpg
    //   479: ifge -> 1193
    //   482: aload #7
    //   484: new net/minecraft/world/phys/Vec3
    //   487: dup
    //   488: dconst_0
    //   489: dconst_0
    //   490: dconst_0
    //   491: invokespecial <init> : (DDD)V
    //   494: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   497: aload #7
    //   499: instanceof net/minecraft/world/entity/LivingEntity
    //   502: ifeq -> 552
    //   505: aload #7
    //   507: checkcast net/minecraft/world/entity/LivingEntity
    //   510: astore #35
    //   512: aload #35
    //   514: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   517: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   520: invokevirtual get : ()Ljava/lang/Object;
    //   523: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   526: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   529: ifeq -> 552
    //   532: aload #35
    //   534: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   537: invokevirtual get : ()Ljava/lang/Object;
    //   540: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   543: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   546: invokevirtual m_22115_ : ()D
    //   549: goto -> 553
    //   552: dconst_0
    //   553: aload #7
    //   555: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   558: ldc 'size'
    //   560: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   563: dcmpg
    //   564: ifge -> 707
    //   567: aload #7
    //   569: instanceof net/minecraft/world/entity/LivingEntity
    //   572: ifeq -> 707
    //   575: aload #7
    //   577: checkcast net/minecraft/world/entity/LivingEntity
    //   580: astore #36
    //   582: aload #36
    //   584: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   587: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   590: invokevirtual get : ()Ljava/lang/Object;
    //   593: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   596: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   599: ifeq -> 707
    //   602: aload #36
    //   604: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   607: invokevirtual get : ()Ljava/lang/Object;
    //   610: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   613: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   616: aload #7
    //   618: instanceof net/minecraft/world/entity/LivingEntity
    //   621: ifeq -> 671
    //   624: aload #7
    //   626: checkcast net/minecraft/world/entity/LivingEntity
    //   629: astore #37
    //   631: aload #37
    //   633: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   636: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   639: invokevirtual get : ()Ljava/lang/Object;
    //   642: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   645: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   648: ifeq -> 671
    //   651: aload #37
    //   653: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   656: invokevirtual get : ()Ljava/lang/Object;
    //   659: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   662: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   665: invokevirtual m_22115_ : ()D
    //   668: goto -> 672
    //   671: dconst_0
    //   672: aload #7
    //   674: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   677: ldc 'size'
    //   679: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   682: ldc2_w 5.0
    //   685: dsub
    //   686: ldc2_w 0.2
    //   689: dmul
    //   690: dadd
    //   691: aload #7
    //   693: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   696: ldc 'size'
    //   698: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   701: invokestatic min : (DD)D
    //   704: invokevirtual m_22100_ : (D)V
    //   707: iload #9
    //   709: ifeq -> 841
    //   712: aload #7
    //   714: astore #35
    //   716: aload #35
    //   718: aload #7
    //   720: invokevirtual m_20185_ : ()D
    //   723: aload #7
    //   725: invokevirtual m_20186_ : ()D
    //   728: dconst_1
    //   729: dadd
    //   730: aload #7
    //   732: invokevirtual m_20189_ : ()D
    //   735: invokevirtual m_6021_ : (DDD)V
    //   738: aload #35
    //   740: instanceof net/minecraft/server/level/ServerPlayer
    //   743: ifeq -> 788
    //   746: aload #35
    //   748: checkcast net/minecraft/server/level/ServerPlayer
    //   751: astore #36
    //   753: aload #36
    //   755: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   758: aload #7
    //   760: invokevirtual m_20185_ : ()D
    //   763: aload #7
    //   765: invokevirtual m_20186_ : ()D
    //   768: dconst_1
    //   769: dadd
    //   770: aload #7
    //   772: invokevirtual m_20189_ : ()D
    //   775: aload #35
    //   777: invokevirtual m_146908_ : ()F
    //   780: aload #35
    //   782: invokevirtual m_146909_ : ()F
    //   785: invokevirtual m_9774_ : (DDDFF)V
    //   788: aload_0
    //   789: instanceof net/minecraft/server/level/ServerLevel
    //   792: ifeq -> 838
    //   795: aload_0
    //   796: checkcast net/minecraft/server/level/ServerLevel
    //   799: astore #35
    //   801: aload #35
    //   803: getstatic net/minecraft/core/particles/ParticleTypes.f_123747_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   806: aload #7
    //   808: invokevirtual m_20185_ : ()D
    //   811: aload #7
    //   813: invokevirtual m_20186_ : ()D
    //   816: aload #7
    //   818: invokevirtual m_20189_ : ()D
    //   821: dconst_1
    //   822: dload #13
    //   824: dmul
    //   825: d2i
    //   826: dload #13
    //   828: dload #13
    //   830: dload #13
    //   832: dload #13
    //   834: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   837: pop
    //   838: goto -> 2759
    //   841: aload_0
    //   842: aload #7
    //   844: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   847: ifeq -> 2759
    //   850: aload_0
    //   851: aload #7
    //   853: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   856: ldc 'OWNER_UUID'
    //   858: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   861: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   864: astore #8
    //   866: aload #7
    //   868: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   871: ldc 'NameRanged_ranged'
    //   873: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   876: aload #8
    //   878: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   881: ldc 'NameRanged'
    //   883: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   886: dcmpl
    //   887: ifne -> 2759
    //   890: aload #8
    //   892: invokevirtual m_146908_ : ()F
    //   895: ldc 90.0
    //   897: fadd
    //   898: f2d
    //   899: invokestatic toRadians : (D)D
    //   902: dstore #19
    //   904: aload #8
    //   906: invokevirtual m_146909_ : ()F
    //   909: f2d
    //   910: invokestatic toRadians : (D)D
    //   913: dstore #31
    //   915: fconst_2
    //   916: aload #8
    //   918: invokevirtual m_20205_ : ()F
    //   921: fadd
    //   922: f2d
    //   923: aload #7
    //   925: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   928: ldc 'size'
    //   930: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   933: ldc2_w 5.0
    //   936: invokestatic max : (DD)D
    //   939: ldc2_w 0.2
    //   942: dmul
    //   943: dadd
    //   944: ldc2_w 0.75
    //   947: dmul
    //   948: dstore #21
    //   950: aload #7
    //   952: astore #35
    //   954: aload #35
    //   956: aload #8
    //   958: invokevirtual m_20185_ : ()D
    //   961: dload #19
    //   963: invokestatic cos : (D)D
    //   966: dload #31
    //   968: invokestatic cos : (D)D
    //   971: dmul
    //   972: dload #21
    //   974: dmul
    //   975: dadd
    //   976: aload #8
    //   978: invokevirtual m_20186_ : ()D
    //   981: aload #8
    //   983: invokevirtual m_20206_ : ()F
    //   986: f2d
    //   987: ldc2_w 0.5
    //   990: dmul
    //   991: dadd
    //   992: dload #31
    //   994: invokestatic sin : (D)D
    //   997: ldc2_w -1.0
    //   1000: dmul
    //   1001: dload #21
    //   1003: dmul
    //   1004: dadd
    //   1005: aload #8
    //   1007: invokevirtual m_20189_ : ()D
    //   1010: dload #19
    //   1012: invokestatic sin : (D)D
    //   1015: dload #31
    //   1017: invokestatic cos : (D)D
    //   1020: dmul
    //   1021: dload #21
    //   1023: dmul
    //   1024: dadd
    //   1025: invokevirtual m_6021_ : (DDD)V
    //   1028: aload #35
    //   1030: instanceof net/minecraft/server/level/ServerPlayer
    //   1033: ifeq -> 1130
    //   1036: aload #35
    //   1038: checkcast net/minecraft/server/level/ServerPlayer
    //   1041: astore #36
    //   1043: aload #36
    //   1045: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1048: aload #8
    //   1050: invokevirtual m_20185_ : ()D
    //   1053: dload #19
    //   1055: invokestatic cos : (D)D
    //   1058: dload #31
    //   1060: invokestatic cos : (D)D
    //   1063: dmul
    //   1064: dload #21
    //   1066: dmul
    //   1067: dadd
    //   1068: aload #8
    //   1070: invokevirtual m_20186_ : ()D
    //   1073: aload #8
    //   1075: invokevirtual m_20206_ : ()F
    //   1078: f2d
    //   1079: ldc2_w 0.5
    //   1082: dmul
    //   1083: dadd
    //   1084: dload #31
    //   1086: invokestatic sin : (D)D
    //   1089: ldc2_w -1.0
    //   1092: dmul
    //   1093: dload #21
    //   1095: dmul
    //   1096: dadd
    //   1097: aload #8
    //   1099: invokevirtual m_20189_ : ()D
    //   1102: dload #19
    //   1104: invokestatic sin : (D)D
    //   1107: dload #31
    //   1109: invokestatic cos : (D)D
    //   1112: dmul
    //   1113: dload #21
    //   1115: dmul
    //   1116: dadd
    //   1117: aload #35
    //   1119: invokevirtual m_146908_ : ()F
    //   1122: aload #35
    //   1124: invokevirtual m_146909_ : ()F
    //   1127: invokevirtual m_9774_ : (DDDFF)V
    //   1130: aload #7
    //   1132: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1135: ldc 'x_power'
    //   1137: aload #8
    //   1139: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1142: ldc 'x_power'
    //   1144: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1147: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1150: aload #7
    //   1152: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1155: ldc 'y_power'
    //   1157: aload #8
    //   1159: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1162: ldc 'y_power'
    //   1164: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1167: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1170: aload #7
    //   1172: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1175: ldc 'z_power'
    //   1177: aload #8
    //   1179: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1182: ldc 'z_power'
    //   1184: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1187: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1190: goto -> 2759
    //   1193: aload_0
    //   1194: aload #7
    //   1196: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1199: iload #9
    //   1201: ifeq -> 1804
    //   1204: aload #7
    //   1206: instanceof net/minecraft/world/entity/LivingEntity
    //   1209: ifeq -> 1259
    //   1212: aload #7
    //   1214: checkcast net/minecraft/world/entity/LivingEntity
    //   1217: astore #35
    //   1219: aload #35
    //   1221: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1224: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1227: invokevirtual get : ()Ljava/lang/Object;
    //   1230: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1233: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1236: ifeq -> 1259
    //   1239: aload #35
    //   1241: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1244: invokevirtual get : ()Ljava/lang/Object;
    //   1247: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1250: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1253: invokevirtual m_22115_ : ()D
    //   1256: goto -> 1260
    //   1259: dconst_0
    //   1260: ldc2_w 100.0
    //   1263: dcmpg
    //   1264: ifge -> 1385
    //   1267: aload #7
    //   1269: instanceof net/minecraft/world/entity/LivingEntity
    //   1272: ifeq -> 1385
    //   1275: aload #7
    //   1277: checkcast net/minecraft/world/entity/LivingEntity
    //   1280: astore #36
    //   1282: aload #36
    //   1284: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1287: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1290: invokevirtual get : ()Ljava/lang/Object;
    //   1293: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1296: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1299: ifeq -> 1385
    //   1302: aload #36
    //   1304: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1307: invokevirtual get : ()Ljava/lang/Object;
    //   1310: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1313: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1316: aload #7
    //   1318: instanceof net/minecraft/world/entity/LivingEntity
    //   1321: ifeq -> 1371
    //   1324: aload #7
    //   1326: checkcast net/minecraft/world/entity/LivingEntity
    //   1329: astore #37
    //   1331: aload #37
    //   1333: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1336: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1339: invokevirtual get : ()Ljava/lang/Object;
    //   1342: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1345: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1348: ifeq -> 1371
    //   1351: aload #37
    //   1353: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1356: invokevirtual get : ()Ljava/lang/Object;
    //   1359: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1362: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1365: invokevirtual m_22115_ : ()D
    //   1368: goto -> 1372
    //   1371: dconst_0
    //   1372: ldc2_w 10.0
    //   1375: dadd
    //   1376: ldc2_w 100.0
    //   1379: invokestatic min : (DD)D
    //   1382: invokevirtual m_22100_ : (D)V
    //   1385: aload #7
    //   1387: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1390: ldc 'cnt1'
    //   1392: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1395: ldc2_w 10.0
    //   1398: dcmpl
    //   1399: ifne -> 1507
    //   1402: aload_0
    //   1403: instanceof net/minecraft/world/level/Level
    //   1406: ifeq -> 1507
    //   1409: aload_0
    //   1410: checkcast net/minecraft/world/level/Level
    //   1413: astore #35
    //   1415: aload #35
    //   1417: invokevirtual m_5776_ : ()Z
    //   1420: ifne -> 1468
    //   1423: aload #35
    //   1425: aconst_null
    //   1426: dload_1
    //   1427: dload_3
    //   1428: dload #5
    //   1430: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1433: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1436: new net/minecraft/resources/ResourceLocation
    //   1439: dup
    //   1440: ldc 'jujutsucraft:electric_shock'
    //   1442: invokespecial <init> : (Ljava/lang/String;)V
    //   1445: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1450: checkcast net/minecraft/sounds/SoundEvent
    //   1453: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1456: ldc_w 4.0
    //   1459: ldc_w 0.75
    //   1462: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1465: goto -> 1507
    //   1468: aload #35
    //   1470: dload_1
    //   1471: dload_3
    //   1472: dload #5
    //   1474: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1477: new net/minecraft/resources/ResourceLocation
    //   1480: dup
    //   1481: ldc 'jujutsucraft:electric_shock'
    //   1483: invokespecial <init> : (Ljava/lang/String;)V
    //   1486: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1491: checkcast net/minecraft/sounds/SoundEvent
    //   1494: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1497: ldc_w 4.0
    //   1500: ldc_w 0.75
    //   1503: iconst_0
    //   1504: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1507: aload #7
    //   1509: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1512: ldc 'cnt1'
    //   1514: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1517: ldc2_w 4.0
    //   1520: drem
    //   1521: dconst_1
    //   1522: dcmpl
    //   1523: ifne -> 1641
    //   1526: aload_0
    //   1527: instanceof net/minecraft/world/level/Level
    //   1530: ifeq -> 1641
    //   1533: aload_0
    //   1534: checkcast net/minecraft/world/level/Level
    //   1537: astore #35
    //   1539: aload #35
    //   1541: invokevirtual m_5776_ : ()Z
    //   1544: ifne -> 1597
    //   1547: aload #35
    //   1549: aconst_null
    //   1550: dload_1
    //   1551: dload_3
    //   1552: dload #5
    //   1554: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1557: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1560: new net/minecraft/resources/ResourceLocation
    //   1563: dup
    //   1564: ldc 'jujutsucraft:electric_shock'
    //   1566: invokespecial <init> : (Ljava/lang/String;)V
    //   1569: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1574: checkcast net/minecraft/sounds/SoundEvent
    //   1577: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1580: ldc_w 4.0
    //   1583: ldc2_w 0.5
    //   1586: invokestatic random : ()D
    //   1589: dadd
    //   1590: d2f
    //   1591: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1594: goto -> 1641
    //   1597: aload #35
    //   1599: dload_1
    //   1600: dload_3
    //   1601: dload #5
    //   1603: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1606: new net/minecraft/resources/ResourceLocation
    //   1609: dup
    //   1610: ldc 'jujutsucraft:electric_shock'
    //   1612: invokespecial <init> : (Ljava/lang/String;)V
    //   1615: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1620: checkcast net/minecraft/sounds/SoundEvent
    //   1623: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1626: ldc_w 4.0
    //   1629: ldc2_w 0.5
    //   1632: invokestatic random : ()D
    //   1635: dadd
    //   1636: d2f
    //   1637: iconst_0
    //   1638: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1641: aload #7
    //   1643: invokevirtual m_20185_ : ()D
    //   1646: dstore #15
    //   1648: aload #7
    //   1650: invokevirtual m_20186_ : ()D
    //   1653: dstore #33
    //   1655: aload #7
    //   1657: invokevirtual m_20189_ : ()D
    //   1660: dstore #17
    //   1662: iconst_0
    //   1663: istore #35
    //   1665: iload #35
    //   1667: ldc2_w 36.0
    //   1670: dload #13
    //   1672: dmul
    //   1673: d2i
    //   1674: if_icmpge -> 1801
    //   1677: aload_0
    //   1678: dconst_1
    //   1679: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1682: ldc2_w -45.0
    //   1685: ldc2_w 45.0
    //   1688: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1691: invokestatic random : ()D
    //   1694: dmul
    //   1695: invokestatic random : ()D
    //   1698: dmul
    //   1699: invokestatic random : ()D
    //   1702: dmul
    //   1703: dconst_0
    //   1704: dconst_1
    //   1705: ldc2_w 12.0
    //   1708: dload #15
    //   1710: dload #15
    //   1712: dload #33
    //   1714: dload #33
    //   1716: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1719: dconst_0
    //   1720: ldc2_w 360.0
    //   1723: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1726: dload #17
    //   1728: dload #17
    //   1730: ldc_w 'jujutsucraft:particle_thunder_purple'
    //   1733: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   1736: aload_0
    //   1737: dconst_1
    //   1738: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1741: ldc2_w -45.0
    //   1744: ldc2_w 45.0
    //   1747: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1750: invokestatic random : ()D
    //   1753: dmul
    //   1754: invokestatic random : ()D
    //   1757: dmul
    //   1758: invokestatic random : ()D
    //   1761: dmul
    //   1762: dconst_0
    //   1763: dconst_1
    //   1764: ldc2_w 12.0
    //   1767: dload #15
    //   1769: dload #15
    //   1771: dload #33
    //   1773: dload #33
    //   1775: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1778: dconst_0
    //   1779: ldc2_w 360.0
    //   1782: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1785: dload #17
    //   1787: dload #17
    //   1789: ldc_w 'cloud'
    //   1792: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   1795: iinc #35, 1
    //   1798: goto -> 1665
    //   1801: goto -> 1862
    //   1804: aload_0
    //   1805: instanceof net/minecraft/server/level/ServerLevel
    //   1808: ifeq -> 1862
    //   1811: aload_0
    //   1812: checkcast net/minecraft/server/level/ServerLevel
    //   1815: astore #35
    //   1817: aload #35
    //   1819: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_THUNDER_PURPLE : Lnet/minecraftforge/registries/RegistryObject;
    //   1822: invokevirtual get : ()Ljava/lang/Object;
    //   1825: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1828: aload #7
    //   1830: invokevirtual m_20185_ : ()D
    //   1833: aload #7
    //   1835: invokevirtual m_20186_ : ()D
    //   1838: aload #7
    //   1840: invokevirtual m_20189_ : ()D
    //   1843: ldc2_w 5.0
    //   1846: dload #13
    //   1848: dmul
    //   1849: d2i
    //   1850: dload #13
    //   1852: dload #13
    //   1854: dload #13
    //   1856: dload #13
    //   1858: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1861: pop
    //   1862: aload #7
    //   1864: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1867: ldc 'x_power'
    //   1869: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1872: ldc2_w 2.0
    //   1875: dmul
    //   1876: dstore #27
    //   1878: aload #7
    //   1880: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1883: ldc 'y_power'
    //   1885: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1888: ldc2_w 2.0
    //   1891: dmul
    //   1892: dstore #23
    //   1894: aload #7
    //   1896: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1899: ldc 'z_power'
    //   1901: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1904: ldc2_w 2.0
    //   1907: dmul
    //   1908: dstore #25
    //   1910: dload #27
    //   1912: dload #27
    //   1914: dmul
    //   1915: dload #23
    //   1917: dload #23
    //   1919: dmul
    //   1920: dadd
    //   1921: dload #25
    //   1923: dload #25
    //   1925: dmul
    //   1926: dadd
    //   1927: invokestatic sqrt : (D)D
    //   1930: dstore #21
    //   1932: dload #21
    //   1934: dconst_0
    //   1935: dcmpl
    //   1936: ifle -> 1960
    //   1939: dload #27
    //   1941: dload #21
    //   1943: ddiv
    //   1944: dstore #27
    //   1946: dload #23
    //   1948: dload #21
    //   1950: ddiv
    //   1951: dstore #23
    //   1953: dload #25
    //   1955: dload #21
    //   1957: ddiv
    //   1958: dstore #25
    //   1960: ldc2_w 80.0
    //   1963: ldc2_w 0.99
    //   1966: aload #7
    //   1968: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1971: ldc_w 'cnt_life'
    //   1974: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1977: invokestatic pow : (DD)D
    //   1980: dmul
    //   1981: ldc2_w 55.0
    //   1984: invokestatic max : (DD)D
    //   1987: dload #29
    //   1989: dmul
    //   1990: dstore #11
    //   1992: iconst_0
    //   1993: istore #35
    //   1995: iload #35
    //   1997: dload #21
    //   1999: dconst_1
    //   2000: invokestatic max : (DD)D
    //   2003: invokestatic round : (D)J
    //   2006: l2i
    //   2007: if_icmpge -> 2621
    //   2010: aload #7
    //   2012: invokevirtual m_20185_ : ()D
    //   2015: dstore #15
    //   2017: aload #7
    //   2019: invokevirtual m_20186_ : ()D
    //   2022: dstore #33
    //   2024: aload #7
    //   2026: invokevirtual m_20189_ : ()D
    //   2029: dstore #17
    //   2031: iload #9
    //   2033: ifne -> 2178
    //   2036: aload #7
    //   2038: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2041: ldc 'cnt1'
    //   2043: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2046: ldc2_w 12.0
    //   2049: dcmpl
    //   2050: iflt -> 2178
    //   2053: aload_0
    //   2054: invokeinterface m_6106_ : ()Lnet/minecraft/world/level/storage/LevelData;
    //   2059: invokeinterface m_5470_ : ()Lnet/minecraft/world/level/GameRules;
    //   2064: getstatic net/minecraft/world/level/GameRules.f_46132_ : Lnet/minecraft/world/level/GameRules$Key;
    //   2067: invokevirtual m_46207_ : (Lnet/minecraft/world/level/GameRules$Key;)Z
    //   2070: ifeq -> 2140
    //   2073: aload_0
    //   2074: invokeinterface m_6106_ : ()Lnet/minecraft/world/level/storage/LevelData;
    //   2079: invokeinterface m_5470_ : ()Lnet/minecraft/world/level/GameRules;
    //   2084: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModGameRules.JUJUTSUPVP : Lnet/minecraft/world/level/GameRules$Key;
    //   2087: invokevirtual m_46207_ : (Lnet/minecraft/world/level/GameRules$Key;)Z
    //   2090: ifeq -> 2140
    //   2093: aload_0
    //   2094: instanceof net/minecraft/world/level/Level
    //   2097: ifeq -> 2137
    //   2100: aload_0
    //   2101: checkcast net/minecraft/world/level/Level
    //   2104: astore #36
    //   2106: aload #36
    //   2108: invokevirtual m_5776_ : ()Z
    //   2111: ifne -> 2137
    //   2114: aload #36
    //   2116: aconst_null
    //   2117: dload #15
    //   2119: dload #33
    //   2121: dload #17
    //   2123: ldc2_w 2.0
    //   2126: dload #13
    //   2128: dmul
    //   2129: d2f
    //   2130: getstatic net/minecraft/world/level/Level$ExplosionInteraction.MOB : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   2133: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   2136: pop
    //   2137: goto -> 2178
    //   2140: aload_0
    //   2141: instanceof net/minecraft/world/level/Level
    //   2144: ifeq -> 2178
    //   2147: aload_0
    //   2148: checkcast net/minecraft/world/level/Level
    //   2151: astore #36
    //   2153: aload #36
    //   2155: invokevirtual m_5776_ : ()Z
    //   2158: ifne -> 2178
    //   2161: aload #36
    //   2163: aconst_null
    //   2164: dload #15
    //   2166: dload #33
    //   2168: dload #17
    //   2170: fconst_0
    //   2171: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   2174: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   2177: pop
    //   2178: iload #9
    //   2180: ifeq -> 2200
    //   2183: aload #7
    //   2185: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2188: ldc 'cnt1'
    //   2190: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2193: ldc2_w 30.0
    //   2196: dcmpg
    //   2197: ifgt -> 2330
    //   2200: aload #7
    //   2202: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2205: ldc_w 'Damage'
    //   2208: dload #11
    //   2210: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2213: aload #7
    //   2215: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2218: ldc_w 'Range'
    //   2221: ldc2_w 8.0
    //   2224: dload #13
    //   2226: dmul
    //   2227: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2230: iload #9
    //   2232: ifeq -> 2252
    //   2235: aload #7
    //   2237: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2240: ldc_w 'knockback'
    //   2243: ldc2_w 2.0
    //   2246: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2249: goto -> 2287
    //   2252: aload #7
    //   2254: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2257: ldc_w 'knockback'
    //   2260: aload #7
    //   2262: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2265: ldc 'cnt6'
    //   2267: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2270: ldc2_w 2.0
    //   2273: dcmpl
    //   2274: iflt -> 2281
    //   2277: dconst_1
    //   2278: goto -> 2284
    //   2281: ldc2_w 0.1
    //   2284: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2287: aload #7
    //   2289: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2292: ldc_w 'effectConfirm'
    //   2295: ldc2_w 2.0
    //   2298: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2301: iload #9
    //   2303: ifeq -> 2318
    //   2306: aload #7
    //   2308: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2311: ldc_w 'betrayal'
    //   2314: iconst_1
    //   2315: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2318: aload_0
    //   2319: dload #15
    //   2321: dload #33
    //   2323: dload #17
    //   2325: aload #7
    //   2327: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2330: iload #9
    //   2332: ifeq -> 2354
    //   2335: aload #7
    //   2337: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2340: ldc 'cnt1'
    //   2342: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2345: ldc2_w 4.0
    //   2348: drem
    //   2349: dconst_1
    //   2350: dcmpl
    //   2351: ifne -> 2436
    //   2354: aload #7
    //   2356: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2359: ldc_w 'BlockRange'
    //   2362: ldc2_w 3.0
    //   2365: dload #13
    //   2367: dmul
    //   2368: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2371: aload #7
    //   2373: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2376: ldc_w 'BlockDamage'
    //   2379: ldc2_w 18.0
    //   2382: dload #29
    //   2384: dmul
    //   2385: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2388: aload #7
    //   2390: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2393: ldc_w 'noParticle'
    //   2396: iconst_1
    //   2397: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2400: aload #7
    //   2402: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2405: ldc_w 'noEffect'
    //   2408: iconst_1
    //   2409: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2412: aload #7
    //   2414: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2417: ldc_w 'ExtinctionBlock'
    //   2420: iconst_1
    //   2421: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2424: aload_0
    //   2425: dload #15
    //   2427: dload #33
    //   2429: dload #17
    //   2431: aload #7
    //   2433: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2436: iload #9
    //   2438: ifeq -> 2444
    //   2441: goto -> 2621
    //   2444: aload_0
    //   2445: instanceof net/minecraft/server/level/ServerLevel
    //   2448: ifeq -> 2493
    //   2451: aload_0
    //   2452: checkcast net/minecraft/server/level/ServerLevel
    //   2455: astore #36
    //   2457: aload #36
    //   2459: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_THUNDER_PURPLE : Lnet/minecraftforge/registries/RegistryObject;
    //   2462: invokevirtual get : ()Ljava/lang/Object;
    //   2465: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2468: dload #15
    //   2470: dload #33
    //   2472: dload #17
    //   2474: ldc2_w 5.0
    //   2477: dload #13
    //   2479: dmul
    //   2480: d2i
    //   2481: dload #13
    //   2483: dload #13
    //   2485: dload #13
    //   2487: dload #13
    //   2489: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2492: pop
    //   2493: aload #7
    //   2495: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2498: ldc_w 'Stop'
    //   2501: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2504: ifne -> 2600
    //   2507: aload #7
    //   2509: astore #36
    //   2511: aload #36
    //   2513: aload #7
    //   2515: invokevirtual m_20185_ : ()D
    //   2518: dload #27
    //   2520: dadd
    //   2521: aload #7
    //   2523: invokevirtual m_20186_ : ()D
    //   2526: dload #23
    //   2528: dadd
    //   2529: aload #7
    //   2531: invokevirtual m_20189_ : ()D
    //   2534: dload #25
    //   2536: dadd
    //   2537: invokevirtual m_6021_ : (DDD)V
    //   2540: aload #36
    //   2542: instanceof net/minecraft/server/level/ServerPlayer
    //   2545: ifeq -> 2597
    //   2548: aload #36
    //   2550: checkcast net/minecraft/server/level/ServerPlayer
    //   2553: astore #37
    //   2555: aload #37
    //   2557: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2560: aload #7
    //   2562: invokevirtual m_20185_ : ()D
    //   2565: dload #27
    //   2567: dadd
    //   2568: aload #7
    //   2570: invokevirtual m_20186_ : ()D
    //   2573: dload #23
    //   2575: dadd
    //   2576: aload #7
    //   2578: invokevirtual m_20189_ : ()D
    //   2581: dload #25
    //   2583: dadd
    //   2584: aload #36
    //   2586: invokevirtual m_146908_ : ()F
    //   2589: aload #36
    //   2591: invokevirtual m_146909_ : ()F
    //   2594: invokevirtual m_9774_ : (DDDFF)V
    //   2597: goto -> 2615
    //   2600: aload #7
    //   2602: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2605: ldc_w 'Stop'
    //   2608: iconst_0
    //   2609: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2612: goto -> 2621
    //   2615: iinc #35, 1
    //   2618: goto -> 1995
    //   2621: iload #9
    //   2623: ifeq -> 2644
    //   2626: aload #7
    //   2628: new net/minecraft/world/phys/Vec3
    //   2631: dup
    //   2632: dconst_0
    //   2633: dconst_0
    //   2634: dconst_0
    //   2635: invokespecial <init> : (DDD)V
    //   2638: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2641: goto -> 2692
    //   2644: aload #7
    //   2646: new net/minecraft/world/phys/Vec3
    //   2649: dup
    //   2650: aload #7
    //   2652: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2655: ldc 'x_power'
    //   2657: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2660: dconst_1
    //   2661: dmul
    //   2662: aload #7
    //   2664: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2667: ldc 'y_power'
    //   2669: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2672: dconst_1
    //   2673: dmul
    //   2674: aload #7
    //   2676: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2679: ldc 'z_power'
    //   2681: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2684: dconst_1
    //   2685: dmul
    //   2686: invokespecial <init> : (DDD)V
    //   2689: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2692: aload #7
    //   2694: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2697: ldc_w 'cnt_life'
    //   2700: aload #7
    //   2702: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2705: ldc_w 'cnt_life'
    //   2708: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2711: dconst_1
    //   2712: dadd
    //   2713: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2716: aload #7
    //   2718: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2721: ldc 'cnt1'
    //   2723: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2726: iload #9
    //   2728: ifeq -> 2736
    //   2731: bipush #80
    //   2733: goto -> 2738
    //   2736: bipush #30
    //   2738: i2d
    //   2739: dcmpl
    //   2740: iflt -> 2759
    //   2743: aload #7
    //   2745: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2748: invokevirtual m_5776_ : ()Z
    //   2751: ifne -> 2759
    //   2754: aload #7
    //   2756: invokevirtual m_146870_ : ()V
    //   2759: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #27	-> 0
    //   #28	-> 5
    //   #29	-> 6
    //   #30	-> 9
    //   #31	-> 12
    //   #32	-> 15
    //   #33	-> 18
    //   #34	-> 21
    //   #35	-> 24
    //   #36	-> 27
    //   #37	-> 30
    //   #38	-> 33
    //   #39	-> 36
    //   #40	-> 39
    //   #41	-> 42
    //   #42	-> 45
    //   #43	-> 48
    //   #44	-> 51
    //   #45	-> 63
    //   #46	-> 81
    //   #47	-> 88
    //   #48	-> 93
    //   #49	-> 101
    //   #50	-> 116
    //   #53	-> 127
    //   #54	-> 142
    //   #55	-> 157
    //   #56	-> 160
    //   #57	-> 169
    //   #58	-> 185
    //   #59	-> 209
    //   #60	-> 212
    //   #61	-> 232
    //   #62	-> 252
    //   #63	-> 272
    //   #66	-> 283
    //   #67	-> 293
    //   #68	-> 306
    //   #69	-> 314
    //   #71	-> 362
    //   #75	-> 404
    //   #76	-> 417
    //   #79	-> 428
    //   #80	-> 443
    //   #81	-> 465
    //   #82	-> 482
    //   #83	-> 497
    //   #84	-> 532
    //   #85	-> 552
    //   #86	-> 567
    //   #87	-> 602
    //   #88	-> 616
    //   #89	-> 651
    //   #90	-> 671
    //   #88	-> 701
    //   #92	-> 707
    //   #94	-> 712
    //   #95	-> 716
    //   #96	-> 738
    //   #97	-> 753
    //   #99	-> 788
    //   #100	-> 801
    //   #102	-> 841
    //   #103	-> 850
    //   #104	-> 866
    //   #105	-> 890
    //   #106	-> 904
    //   #107	-> 915
    //   #109	-> 950
    //   #110	-> 954
    //   #111	-> 1007
    //   #110	-> 1025
    //   #112	-> 1028
    //   #113	-> 1043
    //   #114	-> 1099
    //   #113	-> 1127
    //   #116	-> 1130
    //   #117	-> 1150
    //   #118	-> 1170
    //   #123	-> 1193
    //   #124	-> 1199
    //   #125	-> 1204
    //   #126	-> 1239
    //   #127	-> 1259
    //   #128	-> 1267
    //   #129	-> 1302
    //   #130	-> 1316
    //   #131	-> 1351
    //   #132	-> 1371
    //   #130	-> 1379
    //   #134	-> 1385
    //   #135	-> 1402
    //   #136	-> 1415
    //   #137	-> 1423
    //   #139	-> 1468
    //   #143	-> 1507
    //   #144	-> 1526
    //   #145	-> 1539
    //   #146	-> 1547
    //   #148	-> 1597
    //   #152	-> 1641
    //   #153	-> 1648
    //   #154	-> 1655
    //   #155	-> 1662
    //   #156	-> 1677
    //   #157	-> 1716
    //   #156	-> 1733
    //   #158	-> 1736
    //   #159	-> 1775
    //   #158	-> 1792
    //   #155	-> 1795
    //   #162	-> 1804
    //   #163	-> 1817
    //   #165	-> 1862
    //   #166	-> 1878
    //   #167	-> 1894
    //   #168	-> 1910
    //   #169	-> 1932
    //   #170	-> 1939
    //   #171	-> 1946
    //   #172	-> 1953
    //   #174	-> 1960
    //   #175	-> 1992
    //   #176	-> 2010
    //   #177	-> 2017
    //   #178	-> 2024
    //   #179	-> 2031
    //   #180	-> 2036
    //   #181	-> 2053
    //   #182	-> 2093
    //   #183	-> 2114
    //   #185	-> 2140
    //   #186	-> 2161
    //   #190	-> 2178
    //   #191	-> 2200
    //   #192	-> 2213
    //   #193	-> 2230
    //   #194	-> 2235
    //   #196	-> 2252
    //   #198	-> 2287
    //   #199	-> 2301
    //   #200	-> 2306
    //   #202	-> 2318
    //   #204	-> 2330
    //   #205	-> 2354
    //   #206	-> 2371
    //   #207	-> 2388
    //   #208	-> 2400
    //   #209	-> 2412
    //   #210	-> 2424
    //   #212	-> 2436
    //   #213	-> 2441
    //   #215	-> 2444
    //   #216	-> 2457
    //   #218	-> 2493
    //   #220	-> 2507
    //   #221	-> 2511
    //   #222	-> 2540
    //   #223	-> 2555
    //   #224	-> 2597
    //   #226	-> 2600
    //   #227	-> 2612
    //   #175	-> 2615
    //   #230	-> 2621
    //   #231	-> 2626
    //   #233	-> 2644
    //   #235	-> 2692
    //   #236	-> 2716
    //   #237	-> 2743
    //   #238	-> 2754
    //   #243	-> 2759
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   306	98	35	_level	Lnet/minecraft/world/level/Level;
    //   512	40	35	_livingEntity25	Lnet/minecraft/world/entity/LivingEntity;
    //   631	40	37	_livingEntity27	Lnet/minecraft/world/entity/LivingEntity;
    //   582	125	36	_livingEntity30	Lnet/minecraft/world/entity/LivingEntity;
    //   753	35	36	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   716	72	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   801	37	35	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1043	87	36	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   954	176	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   1219	40	35	_livingEntity58	Lnet/minecraft/world/entity/LivingEntity;
    //   1331	40	37	_livingEntity59	Lnet/minecraft/world/entity/LivingEntity;
    //   1282	103	36	_livingEntity60	Lnet/minecraft/world/entity/LivingEntity;
    //   1415	92	35	_level	Lnet/minecraft/world/level/Level;
    //   1539	102	35	_level	Lnet/minecraft/world/level/Level;
    //   1665	136	35	index0	I
    //   1817	45	35	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2106	31	36	_level	Lnet/minecraft/world/level/Level;
    //   2153	25	36	_level	Lnet/minecraft/world/level/Level;
    //   2457	36	36	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2555	42	37	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2511	86	36	_ent	Lnet/minecraft/world/entity/Entity;
    //   1995	626	35	index1	I
    //   0	2760	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2760	1	x	D
    //   0	2760	3	y	D
    //   0	2760	5	z	D
    //   0	2760	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2751	8	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	2748	9	big	Z
    //   15	2745	10	logic_attack	Z
    //   18	2742	11	damage	D
    //   21	2739	13	range	D
    //   24	2736	15	x_pos	D
    //   27	2733	17	z_pos	D
    //   30	2730	19	yaw	D
    //   33	2727	21	dis	D
    //   36	2724	23	y_power	D
    //   39	2721	25	z_power	D
    //   42	2718	27	x_power	D
    //   45	2715	29	power	D
    //   48	2712	31	pitch	D
    //   51	2709	33	y_pos	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIPurpleProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */