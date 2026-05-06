package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class ChimeraShadowGardenActiveProcedure {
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
    //   39: iconst_0
    //   40: istore #30
    //   42: iconst_0
    //   43: istore #31
    //   45: aload_0
    //   46: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   49: getfield DomainExpansionRadius : D
    //   52: ldc2_w 2.0
    //   55: dmul
    //   56: dstore #14
    //   58: aload #7
    //   60: instanceof net/minecraft/world/entity/LivingEntity
    //   63: ifeq -> 111
    //   66: aload #7
    //   68: checkcast net/minecraft/world/entity/LivingEntity
    //   71: astore #32
    //   73: aload #32
    //   75: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   78: invokevirtual get : ()Ljava/lang/Object;
    //   81: checkcast net/minecraft/world/effect/MobEffect
    //   84: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   87: ifeq -> 111
    //   90: aload #32
    //   92: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   95: invokevirtual get : ()Ljava/lang/Object;
    //   98: checkcast net/minecraft/world/effect/MobEffect
    //   101: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   104: invokevirtual m_19557_ : ()I
    //   107: i2d
    //   108: goto -> 112
    //   111: dconst_0
    //   112: dstore #10
    //   114: aload #7
    //   116: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   119: ldc 'x_pos_doma'
    //   121: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   124: dstore #24
    //   126: aload #7
    //   128: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   131: ldc 'y_pos_doma'
    //   133: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   136: dstore #22
    //   138: aload #7
    //   140: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   143: ldc 'z_pos_doma'
    //   145: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   148: dstore #12
    //   150: aload #7
    //   152: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   155: ldc 'Failed'
    //   157: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   160: ifeq -> 208
    //   163: aload #7
    //   165: invokevirtual m_20096_ : ()Z
    //   168: ifeq -> 380
    //   171: aload_0
    //   172: instanceof net/minecraft/server/level/ServerLevel
    //   175: ifeq -> 205
    //   178: aload_0
    //   179: checkcast net/minecraft/server/level/ServerLevel
    //   182: astore #32
    //   184: aload #32
    //   186: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   189: dload_1
    //   190: dload_3
    //   191: dload #5
    //   193: bipush #20
    //   195: dconst_1
    //   196: dconst_0
    //   197: dconst_1
    //   198: ldc2_w 0.05
    //   201: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   204: pop
    //   205: goto -> 380
    //   208: ldc2_w 90.0
    //   211: dload #10
    //   213: ldc2_w 4.0
    //   216: drem
    //   217: dmul
    //   218: invokestatic toRadians : (D)D
    //   221: dstore #16
    //   223: ldc2_w 4.0
    //   226: dload #10
    //   228: dmul
    //   229: dload #14
    //   231: ldc2_w 0.5
    //   234: dmul
    //   235: ldc2_w 5.0
    //   238: dsub
    //   239: drem
    //   240: dstore #8
    //   242: iconst_0
    //   243: istore #32
    //   245: iload #32
    //   247: iconst_5
    //   248: if_icmpge -> 380
    //   251: iconst_0
    //   252: istore #33
    //   254: iload #33
    //   256: bipush #72
    //   258: if_icmpge -> 368
    //   261: invokestatic random : ()D
    //   264: ldc2_w 0.7
    //   267: dcmpg
    //   268: ifge -> 274
    //   271: goto -> 362
    //   274: dload #16
    //   276: ldc2_w 10.0
    //   279: invokestatic random : ()D
    //   282: dmul
    //   283: invokestatic toRadians : (D)D
    //   286: dadd
    //   287: dstore #16
    //   289: dload #24
    //   291: dload #16
    //   293: invokestatic cos : (D)D
    //   296: dload #8
    //   298: dmul
    //   299: dadd
    //   300: dstore #18
    //   302: dload #22
    //   304: ldc2_w 0.25
    //   307: dadd
    //   308: dstore #28
    //   310: dload #12
    //   312: dload #16
    //   314: invokestatic sin : (D)D
    //   317: dload #8
    //   319: dmul
    //   320: dadd
    //   321: dstore #20
    //   323: aload_0
    //   324: instanceof net/minecraft/server/level/ServerLevel
    //   327: ifeq -> 362
    //   330: aload_0
    //   331: checkcast net/minecraft/server/level/ServerLevel
    //   334: astore #34
    //   336: aload #34
    //   338: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   341: dload #18
    //   343: dload #28
    //   345: dload #20
    //   347: iconst_1
    //   348: ldc2_w 0.2
    //   351: dconst_0
    //   352: ldc2_w 0.2
    //   355: ldc2_w 0.05
    //   358: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   361: pop
    //   362: iinc #33, 1
    //   365: goto -> 254
    //   368: dload #8
    //   370: dconst_1
    //   371: dadd
    //   372: dstore #8
    //   374: iinc #32, 1
    //   377: goto -> 245
    //   380: aload #7
    //   382: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   385: ldc 'friend_num'
    //   387: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   390: dconst_0
    //   391: dcmpl
    //   392: ifne -> 408
    //   395: aload #7
    //   397: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   400: ldc 'friend_num'
    //   402: invokestatic random : ()D
    //   405: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   408: aload #7
    //   410: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   413: ldc 'Failed'
    //   415: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   418: ifne -> 2710
    //   421: iconst_0
    //   422: istore #31
    //   424: new net/minecraft/world/phys/Vec3
    //   427: dup
    //   428: dload #24
    //   430: dload #22
    //   432: dload #12
    //   434: invokespecial <init> : (DDD)V
    //   437: astore #32
    //   439: aload_0
    //   440: ldc net/minecraft/world/entity/Entity
    //   442: new net/minecraft/world/phys/AABB
    //   445: dup
    //   446: aload #32
    //   448: aload #32
    //   450: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   453: dload #14
    //   455: ldc2_w 2.0
    //   458: ddiv
    //   459: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   462: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   467: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   472: astore #33
    //   474: aload #33
    //   476: invokeinterface iterator : ()Ljava/util/Iterator;
    //   481: astore #34
    //   483: aload #34
    //   485: invokeinterface hasNext : ()Z
    //   490: ifeq -> 956
    //   493: aload #34
    //   495: invokeinterface next : ()Ljava/lang/Object;
    //   500: checkcast net/minecraft/world/entity/Entity
    //   503: astore #35
    //   505: aload #7
    //   507: aload #35
    //   509: if_acmpeq -> 953
    //   512: aload_0
    //   513: aload #7
    //   515: aload #35
    //   517: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   520: ifeq -> 953
    //   523: aload #35
    //   525: instanceof net/minecraft/world/entity/LivingEntity
    //   528: ifeq -> 570
    //   531: aload #35
    //   533: checkcast net/minecraft/world/entity/LivingEntity
    //   536: astore #36
    //   538: aload #36
    //   540: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   543: invokevirtual m_5776_ : ()Z
    //   546: ifne -> 570
    //   549: aload #36
    //   551: new net/minecraft/world/effect/MobEffectInstance
    //   554: dup
    //   555: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   558: bipush #10
    //   560: iconst_5
    //   561: iconst_0
    //   562: iconst_0
    //   563: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   566: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   569: pop
    //   570: aload #35
    //   572: instanceof net/minecraft/world/entity/LivingEntity
    //   575: ifeq -> 594
    //   578: aload #35
    //   580: checkcast net/minecraft/world/entity/LivingEntity
    //   583: astore #36
    //   585: aload #36
    //   587: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
    //   590: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   593: pop
    //   594: aload #35
    //   596: instanceof net/minecraft/world/entity/LivingEntity
    //   599: ifeq -> 618
    //   602: aload #35
    //   604: checkcast net/minecraft/world/entity/LivingEntity
    //   607: astore #36
    //   609: aload #36
    //   611: getstatic net/minecraft/world/effect/MobEffects.f_19603_ : Lnet/minecraft/world/effect/MobEffect;
    //   614: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   617: pop
    //   618: aload_0
    //   619: aload #35
    //   621: invokevirtual m_20185_ : ()D
    //   624: aload #35
    //   626: invokevirtual m_20186_ : ()D
    //   629: dconst_0
    //   630: dsub
    //   631: aload #35
    //   633: invokevirtual m_20189_ : ()D
    //   636: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   639: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   644: invokevirtual m_60734_ : ()Lnet/minecraft/world/level/block/Block;
    //   647: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModBlocks.BLOCK_UNIVERSE : Lnet/minecraftforge/registries/RegistryObject;
    //   650: invokevirtual get : ()Ljava/lang/Object;
    //   653: if_acmpeq -> 774
    //   656: aload_0
    //   657: aload #35
    //   659: invokevirtual m_20185_ : ()D
    //   662: aload #35
    //   664: invokevirtual m_20186_ : ()D
    //   667: dconst_1
    //   668: dsub
    //   669: aload #35
    //   671: invokevirtual m_20189_ : ()D
    //   674: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   677: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   682: invokevirtual m_60734_ : ()Lnet/minecraft/world/level/block/Block;
    //   685: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModBlocks.BLOCK_UNIVERSE : Lnet/minecraftforge/registries/RegistryObject;
    //   688: invokevirtual get : ()Ljava/lang/Object;
    //   691: if_acmpeq -> 774
    //   694: aload_0
    //   695: aload #35
    //   697: invokevirtual m_20185_ : ()D
    //   700: aload #35
    //   702: invokevirtual m_20186_ : ()D
    //   705: ldc2_w 2.0
    //   708: dsub
    //   709: aload #35
    //   711: invokevirtual m_20189_ : ()D
    //   714: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   717: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   722: invokevirtual m_60734_ : ()Lnet/minecraft/world/level/block/Block;
    //   725: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModBlocks.BLOCK_UNIVERSE : Lnet/minecraftforge/registries/RegistryObject;
    //   728: invokevirtual get : ()Ljava/lang/Object;
    //   731: if_acmpeq -> 774
    //   734: aload_0
    //   735: aload #35
    //   737: invokevirtual m_20185_ : ()D
    //   740: aload #35
    //   742: invokevirtual m_20186_ : ()D
    //   745: ldc2_w 3.0
    //   748: dsub
    //   749: aload #35
    //   751: invokevirtual m_20189_ : ()D
    //   754: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   757: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   762: invokevirtual m_60734_ : ()Lnet/minecraft/world/level/block/Block;
    //   765: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModBlocks.BLOCK_UNIVERSE : Lnet/minecraftforge/registries/RegistryObject;
    //   768: invokevirtual get : ()Ljava/lang/Object;
    //   771: if_acmpne -> 914
    //   774: aload #35
    //   776: new net/minecraft/world/phys/Vec3
    //   779: dup
    //   780: dconst_0
    //   781: aload #35
    //   783: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   786: invokevirtual m_7098_ : ()D
    //   789: dconst_0
    //   790: invokestatic min : (DD)D
    //   793: dconst_0
    //   794: invokespecial <init> : (DDD)V
    //   797: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   800: aload_0
    //   801: aload #35
    //   803: invokevirtual m_20185_ : ()D
    //   806: aload #35
    //   808: invokevirtual m_20186_ : ()D
    //   811: ldc2_w 0.5
    //   814: dsub
    //   815: aload #35
    //   817: invokevirtual m_20189_ : ()D
    //   820: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   823: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   828: invokevirtual m_60815_ : ()Z
    //   831: ifne -> 914
    //   834: aload #35
    //   836: astore #36
    //   838: aload #36
    //   840: aload #35
    //   842: invokevirtual m_20185_ : ()D
    //   845: aload #35
    //   847: invokevirtual m_20186_ : ()D
    //   850: ldc2_w 0.5
    //   853: dsub
    //   854: aload #35
    //   856: invokevirtual m_20189_ : ()D
    //   859: invokevirtual m_6021_ : (DDD)V
    //   862: aload #36
    //   864: instanceof net/minecraft/server/level/ServerPlayer
    //   867: ifeq -> 914
    //   870: aload #36
    //   872: checkcast net/minecraft/server/level/ServerPlayer
    //   875: astore #37
    //   877: aload #37
    //   879: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   882: aload #35
    //   884: invokevirtual m_20185_ : ()D
    //   887: aload #35
    //   889: invokevirtual m_20186_ : ()D
    //   892: ldc2_w 0.5
    //   895: dsub
    //   896: aload #35
    //   898: invokevirtual m_20189_ : ()D
    //   901: aload #36
    //   903: invokevirtual m_146908_ : ()F
    //   906: aload #36
    //   908: invokevirtual m_146909_ : ()F
    //   911: invokevirtual m_9774_ : (DDDFF)V
    //   914: iload #31
    //   916: ifeq -> 929
    //   919: invokestatic random : ()D
    //   922: ldc2_w 0.5
    //   925: dcmpg
    //   926: ifge -> 953
    //   929: iconst_1
    //   930: istore #31
    //   932: aload #35
    //   934: invokevirtual m_20185_ : ()D
    //   937: dstore #24
    //   939: aload #35
    //   941: invokevirtual m_20186_ : ()D
    //   944: dstore #22
    //   946: aload #35
    //   948: invokevirtual m_20189_ : ()D
    //   951: dstore #12
    //   953: goto -> 483
    //   956: dload #10
    //   958: ldc2_w 40.0
    //   961: drem
    //   962: dconst_0
    //   963: dcmpl
    //   964: ifne -> 2710
    //   967: iconst_0
    //   968: istore #32
    //   970: iload #32
    //   972: iconst_2
    //   973: if_icmpge -> 2710
    //   976: iload #31
    //   978: ifne -> 1055
    //   981: aload #7
    //   983: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   986: ldc 'x_pos_doma'
    //   988: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   991: invokestatic random : ()D
    //   994: ldc2_w 0.5
    //   997: dsub
    //   998: dload #14
    //   1000: dmul
    //   1001: ldc2_w 0.5
    //   1004: dmul
    //   1005: dadd
    //   1006: dstore #24
    //   1008: aload #7
    //   1010: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1013: ldc 'y_pos_doma'
    //   1015: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1018: invokestatic random : ()D
    //   1021: ldc2_w 0.1
    //   1024: dmul
    //   1025: dadd
    //   1026: dstore #22
    //   1028: aload #7
    //   1030: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1033: ldc 'z_pos_doma'
    //   1035: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1038: invokestatic random : ()D
    //   1041: ldc2_w 0.5
    //   1044: dsub
    //   1045: dload #14
    //   1047: dmul
    //   1048: ldc2_w 0.5
    //   1051: dmul
    //   1052: dadd
    //   1053: dstore #12
    //   1055: iconst_0
    //   1056: istore #33
    //   1058: iload #33
    //   1060: sipush #128
    //   1063: if_icmpge -> 1187
    //   1066: dload #24
    //   1068: invokestatic random : ()D
    //   1071: ldc2_w 0.5
    //   1074: dsub
    //   1075: ldc2_w 8.0
    //   1078: dmul
    //   1079: dadd
    //   1080: dstore #18
    //   1082: dload #22
    //   1084: dstore #28
    //   1086: dload #12
    //   1088: invokestatic random : ()D
    //   1091: ldc2_w 0.5
    //   1094: dsub
    //   1095: ldc2_w 8.0
    //   1098: dmul
    //   1099: dadd
    //   1100: dstore #20
    //   1102: dload #18
    //   1104: aload #7
    //   1106: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1109: ldc 'x_pos_doma'
    //   1111: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1114: dsub
    //   1115: ldc2_w 2.0
    //   1118: invokestatic pow : (DD)D
    //   1121: dload #28
    //   1123: aload #7
    //   1125: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1128: ldc 'y_pos_doma'
    //   1130: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1133: dsub
    //   1134: ldc2_w 2.0
    //   1137: invokestatic pow : (DD)D
    //   1140: dadd
    //   1141: dload #20
    //   1143: aload #7
    //   1145: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1148: ldc 'z_pos_doma'
    //   1150: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1153: dsub
    //   1154: ldc2_w 2.0
    //   1157: invokestatic pow : (DD)D
    //   1160: dadd
    //   1161: invokestatic sqrt : (D)D
    //   1164: dload #14
    //   1166: ldc2_w 0.5
    //   1169: dmul
    //   1170: ldc2_w 4.0
    //   1173: dsub
    //   1174: dcmpg
    //   1175: ifge -> 1181
    //   1178: goto -> 1187
    //   1181: iinc #33, 1
    //   1184: goto -> 1058
    //   1187: dload #10
    //   1189: ldc2_w 160.0
    //   1192: drem
    //   1193: dconst_0
    //   1194: dcmpl
    //   1195: ifne -> 1584
    //   1198: dload #24
    //   1200: dstore #18
    //   1202: dload #12
    //   1204: dstore #20
    //   1206: iconst_0
    //   1207: istore #33
    //   1209: iload #33
    //   1211: dload #14
    //   1213: ldc2_w 2.0
    //   1216: ddiv
    //   1217: d2i
    //   1218: if_icmpge -> 1395
    //   1221: dload #28
    //   1223: dconst_1
    //   1224: dadd
    //   1225: dstore #28
    //   1227: aload_0
    //   1228: dload #18
    //   1230: dload #28
    //   1232: dload #20
    //   1234: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1237: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1242: invokevirtual m_60815_ : ()Z
    //   1245: ifne -> 1395
    //   1248: aload_0
    //   1249: dload #18
    //   1251: dload #28
    //   1253: dconst_1
    //   1254: dadd
    //   1255: dload #20
    //   1257: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1260: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1265: invokevirtual m_60815_ : ()Z
    //   1268: ifeq -> 1274
    //   1271: goto -> 1395
    //   1274: aload_0
    //   1275: dload #18
    //   1277: dconst_0
    //   1278: dadd
    //   1279: dload #28
    //   1281: dconst_1
    //   1282: dadd
    //   1283: dload #20
    //   1285: dconst_1
    //   1286: dadd
    //   1287: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1290: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1295: invokevirtual m_60815_ : ()Z
    //   1298: ifne -> 1395
    //   1301: aload_0
    //   1302: dload #18
    //   1304: dconst_1
    //   1305: dadd
    //   1306: dload #28
    //   1308: dconst_1
    //   1309: dadd
    //   1310: dload #20
    //   1312: dconst_0
    //   1313: dadd
    //   1314: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1317: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1322: invokevirtual m_60815_ : ()Z
    //   1325: ifne -> 1395
    //   1328: aload_0
    //   1329: dload #18
    //   1331: dconst_0
    //   1332: dadd
    //   1333: dload #28
    //   1335: dconst_1
    //   1336: dadd
    //   1337: dload #20
    //   1339: ldc2_w -1.0
    //   1342: dadd
    //   1343: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1346: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1351: invokevirtual m_60815_ : ()Z
    //   1354: ifne -> 1395
    //   1357: aload_0
    //   1358: dload #18
    //   1360: ldc2_w -1.0
    //   1363: dadd
    //   1364: dload #28
    //   1366: dconst_1
    //   1367: dadd
    //   1368: dload #20
    //   1370: dconst_0
    //   1371: dadd
    //   1372: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1375: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1380: invokevirtual m_60815_ : ()Z
    //   1383: ifeq -> 1389
    //   1386: goto -> 1395
    //   1389: iinc #33, 1
    //   1392: goto -> 1209
    //   1395: aload_0
    //   1396: instanceof net/minecraft/server/level/ServerLevel
    //   1399: ifeq -> 1578
    //   1402: aload_0
    //   1403: checkcast net/minecraft/server/level/ServerLevel
    //   1406: astore #33
    //   1408: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.MAX_ELEPHANT : Lnet/minecraftforge/registries/RegistryObject;
    //   1411: invokevirtual get : ()Ljava/lang/Object;
    //   1414: checkcast net/minecraft/world/entity/EntityType
    //   1417: aload #33
    //   1419: aconst_null
    //   1420: aconst_null
    //   1421: dload #18
    //   1423: dload #28
    //   1425: dload #20
    //   1427: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1430: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1433: iconst_0
    //   1434: iconst_0
    //   1435: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1438: astore #34
    //   1440: aload #34
    //   1442: ifnull -> 1578
    //   1445: aload #34
    //   1447: aload_0
    //   1448: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1453: invokeinterface m_188501_ : ()F
    //   1458: ldc_w 360.0
    //   1461: fmul
    //   1462: invokevirtual m_146922_ : (F)V
    //   1465: aload #7
    //   1467: aload #34
    //   1469: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1472: aload #34
    //   1474: astore #35
    //   1476: aload #35
    //   1478: invokestatic random : ()D
    //   1481: ldc2_w 360.0
    //   1484: dmul
    //   1485: d2f
    //   1486: invokevirtual m_146922_ : (F)V
    //   1489: aload #35
    //   1491: fconst_0
    //   1492: invokevirtual m_146926_ : (F)V
    //   1495: aload #35
    //   1497: aload #35
    //   1499: invokevirtual m_146908_ : ()F
    //   1502: invokevirtual m_5618_ : (F)V
    //   1505: aload #35
    //   1507: aload #35
    //   1509: invokevirtual m_146908_ : ()F
    //   1512: invokevirtual m_5616_ : (F)V
    //   1515: aload #35
    //   1517: aload #35
    //   1519: invokevirtual m_146908_ : ()F
    //   1522: putfield f_19859_ : F
    //   1525: aload #35
    //   1527: aload #35
    //   1529: invokevirtual m_146909_ : ()F
    //   1532: putfield f_19860_ : F
    //   1535: aload #35
    //   1537: instanceof net/minecraft/world/entity/LivingEntity
    //   1540: ifeq -> 1570
    //   1543: aload #35
    //   1545: checkcast net/minecraft/world/entity/LivingEntity
    //   1548: astore #36
    //   1550: aload #36
    //   1552: aload #36
    //   1554: invokevirtual m_146908_ : ()F
    //   1557: putfield f_20884_ : F
    //   1560: aload #36
    //   1562: aload #36
    //   1564: invokevirtual m_146908_ : ()F
    //   1567: putfield f_20886_ : F
    //   1570: aload #33
    //   1572: aload #34
    //   1574: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1577: pop
    //   1578: iconst_1
    //   1579: istore #30
    //   1581: goto -> 2648
    //   1584: dload #10
    //   1586: ldc2_w 120.0
    //   1589: drem
    //   1590: dconst_0
    //   1591: dcmpl
    //   1592: ifne -> 2106
    //   1595: iconst_0
    //   1596: istore #33
    //   1598: iload #33
    //   1600: sipush #128
    //   1603: if_icmpge -> 1727
    //   1606: dload #18
    //   1608: aload #7
    //   1610: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1613: ldc 'x_pos_doma'
    //   1615: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1618: dsub
    //   1619: ldc2_w 2.0
    //   1622: invokestatic pow : (DD)D
    //   1625: dload #28
    //   1627: aload #7
    //   1629: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1632: ldc 'y_pos_doma'
    //   1634: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1637: dsub
    //   1638: ldc2_w 2.0
    //   1641: invokestatic pow : (DD)D
    //   1644: dadd
    //   1645: dload #20
    //   1647: aload #7
    //   1649: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1652: ldc 'z_pos_doma'
    //   1654: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1657: dsub
    //   1658: ldc2_w 2.0
    //   1661: invokestatic pow : (DD)D
    //   1664: dadd
    //   1665: invokestatic sqrt : (D)D
    //   1668: dload #14
    //   1670: ldc2_w 0.5
    //   1673: dmul
    //   1674: ldc2_w 4.0
    //   1677: dsub
    //   1678: dcmpg
    //   1679: ifge -> 1685
    //   1682: goto -> 1727
    //   1685: dload #24
    //   1687: invokestatic random : ()D
    //   1690: ldc2_w 0.5
    //   1693: dsub
    //   1694: ldc2_w 8.0
    //   1697: dmul
    //   1698: dadd
    //   1699: dstore #18
    //   1701: dload #22
    //   1703: dstore #28
    //   1705: dload #12
    //   1707: invokestatic random : ()D
    //   1710: ldc2_w 0.5
    //   1713: dsub
    //   1714: ldc2_w 8.0
    //   1717: dmul
    //   1718: dadd
    //   1719: dstore #20
    //   1721: iinc #33, 1
    //   1724: goto -> 1598
    //   1727: dload #26
    //   1729: dconst_0
    //   1730: dcmpl
    //   1731: ifne -> 1920
    //   1734: aload_0
    //   1735: instanceof net/minecraft/server/level/ServerLevel
    //   1738: ifeq -> 1917
    //   1741: aload_0
    //   1742: checkcast net/minecraft/server/level/ServerLevel
    //   1745: astore #33
    //   1747: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.DIVINE_DOG_BLACK : Lnet/minecraftforge/registries/RegistryObject;
    //   1750: invokevirtual get : ()Ljava/lang/Object;
    //   1753: checkcast net/minecraft/world/entity/EntityType
    //   1756: aload #33
    //   1758: aconst_null
    //   1759: aconst_null
    //   1760: dload #18
    //   1762: dload #28
    //   1764: dload #20
    //   1766: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1769: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1772: iconst_0
    //   1773: iconst_0
    //   1774: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1777: astore #34
    //   1779: aload #34
    //   1781: ifnull -> 1917
    //   1784: aload #34
    //   1786: aload_0
    //   1787: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1792: invokeinterface m_188501_ : ()F
    //   1797: ldc_w 360.0
    //   1800: fmul
    //   1801: invokevirtual m_146922_ : (F)V
    //   1804: aload #7
    //   1806: aload #34
    //   1808: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1811: aload #34
    //   1813: astore #35
    //   1815: aload #35
    //   1817: invokestatic random : ()D
    //   1820: ldc2_w 360.0
    //   1823: dmul
    //   1824: d2f
    //   1825: invokevirtual m_146922_ : (F)V
    //   1828: aload #35
    //   1830: fconst_0
    //   1831: invokevirtual m_146926_ : (F)V
    //   1834: aload #35
    //   1836: aload #35
    //   1838: invokevirtual m_146908_ : ()F
    //   1841: invokevirtual m_5618_ : (F)V
    //   1844: aload #35
    //   1846: aload #35
    //   1848: invokevirtual m_146908_ : ()F
    //   1851: invokevirtual m_5616_ : (F)V
    //   1854: aload #35
    //   1856: aload #35
    //   1858: invokevirtual m_146908_ : ()F
    //   1861: putfield f_19859_ : F
    //   1864: aload #35
    //   1866: aload #35
    //   1868: invokevirtual m_146909_ : ()F
    //   1871: putfield f_19860_ : F
    //   1874: aload #35
    //   1876: instanceof net/minecraft/world/entity/LivingEntity
    //   1879: ifeq -> 1909
    //   1882: aload #35
    //   1884: checkcast net/minecraft/world/entity/LivingEntity
    //   1887: astore #36
    //   1889: aload #36
    //   1891: aload #36
    //   1893: invokevirtual m_146908_ : ()F
    //   1896: putfield f_20884_ : F
    //   1899: aload #36
    //   1901: aload #36
    //   1903: invokevirtual m_146908_ : ()F
    //   1906: putfield f_20886_ : F
    //   1909: aload #33
    //   1911: aload #34
    //   1913: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1916: pop
    //   1917: goto -> 2648
    //   1920: aload_0
    //   1921: instanceof net/minecraft/server/level/ServerLevel
    //   1924: ifeq -> 2103
    //   1927: aload_0
    //   1928: checkcast net/minecraft/server/level/ServerLevel
    //   1931: astore #33
    //   1933: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.DIVINE_DOG_WHITE : Lnet/minecraftforge/registries/RegistryObject;
    //   1936: invokevirtual get : ()Ljava/lang/Object;
    //   1939: checkcast net/minecraft/world/entity/EntityType
    //   1942: aload #33
    //   1944: aconst_null
    //   1945: aconst_null
    //   1946: dload #18
    //   1948: dload #28
    //   1950: dload #20
    //   1952: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1955: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1958: iconst_0
    //   1959: iconst_0
    //   1960: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1963: astore #34
    //   1965: aload #34
    //   1967: ifnull -> 2103
    //   1970: aload #34
    //   1972: aload_0
    //   1973: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1978: invokeinterface m_188501_ : ()F
    //   1983: ldc_w 360.0
    //   1986: fmul
    //   1987: invokevirtual m_146922_ : (F)V
    //   1990: aload #7
    //   1992: aload #34
    //   1994: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1997: aload #34
    //   1999: astore #35
    //   2001: aload #35
    //   2003: invokestatic random : ()D
    //   2006: ldc2_w 360.0
    //   2009: dmul
    //   2010: d2f
    //   2011: invokevirtual m_146922_ : (F)V
    //   2014: aload #35
    //   2016: fconst_0
    //   2017: invokevirtual m_146926_ : (F)V
    //   2020: aload #35
    //   2022: aload #35
    //   2024: invokevirtual m_146908_ : ()F
    //   2027: invokevirtual m_5618_ : (F)V
    //   2030: aload #35
    //   2032: aload #35
    //   2034: invokevirtual m_146908_ : ()F
    //   2037: invokevirtual m_5616_ : (F)V
    //   2040: aload #35
    //   2042: aload #35
    //   2044: invokevirtual m_146908_ : ()F
    //   2047: putfield f_19859_ : F
    //   2050: aload #35
    //   2052: aload #35
    //   2054: invokevirtual m_146909_ : ()F
    //   2057: putfield f_19860_ : F
    //   2060: aload #35
    //   2062: instanceof net/minecraft/world/entity/LivingEntity
    //   2065: ifeq -> 2095
    //   2068: aload #35
    //   2070: checkcast net/minecraft/world/entity/LivingEntity
    //   2073: astore #36
    //   2075: aload #36
    //   2077: aload #36
    //   2079: invokevirtual m_146908_ : ()F
    //   2082: putfield f_20884_ : F
    //   2085: aload #36
    //   2087: aload #36
    //   2089: invokevirtual m_146908_ : ()F
    //   2092: putfield f_20886_ : F
    //   2095: aload #33
    //   2097: aload #34
    //   2099: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2102: pop
    //   2103: goto -> 2648
    //   2106: dload #10
    //   2108: ldc2_w 80.0
    //   2111: drem
    //   2112: dconst_0
    //   2113: dcmpl
    //   2114: ifne -> 2443
    //   2117: dload #28
    //   2119: ldc2_w 4.0
    //   2122: dadd
    //   2123: dstore #28
    //   2125: iconst_0
    //   2126: istore #33
    //   2128: iload #33
    //   2130: sipush #128
    //   2133: if_icmpge -> 2257
    //   2136: dload #18
    //   2138: aload #7
    //   2140: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2143: ldc 'x_pos_doma'
    //   2145: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2148: dsub
    //   2149: ldc2_w 2.0
    //   2152: invokestatic pow : (DD)D
    //   2155: dload #28
    //   2157: aload #7
    //   2159: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2162: ldc 'y_pos_doma'
    //   2164: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2167: dsub
    //   2168: ldc2_w 2.0
    //   2171: invokestatic pow : (DD)D
    //   2174: dadd
    //   2175: dload #20
    //   2177: aload #7
    //   2179: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2182: ldc 'z_pos_doma'
    //   2184: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2187: dsub
    //   2188: ldc2_w 2.0
    //   2191: invokestatic pow : (DD)D
    //   2194: dadd
    //   2195: invokestatic sqrt : (D)D
    //   2198: dload #14
    //   2200: ldc2_w 0.5
    //   2203: dmul
    //   2204: ldc2_w 4.0
    //   2207: dsub
    //   2208: dcmpg
    //   2209: ifge -> 2215
    //   2212: goto -> 2257
    //   2215: dload #24
    //   2217: invokestatic random : ()D
    //   2220: ldc2_w 0.5
    //   2223: dsub
    //   2224: ldc2_w 8.0
    //   2227: dmul
    //   2228: dadd
    //   2229: dstore #18
    //   2231: dload #22
    //   2233: dstore #28
    //   2235: dload #12
    //   2237: invokestatic random : ()D
    //   2240: ldc2_w 0.5
    //   2243: dsub
    //   2244: ldc2_w 8.0
    //   2247: dmul
    //   2248: dadd
    //   2249: dstore #20
    //   2251: iinc #33, 1
    //   2254: goto -> 2128
    //   2257: aload_0
    //   2258: instanceof net/minecraft/server/level/ServerLevel
    //   2261: ifeq -> 2440
    //   2264: aload_0
    //   2265: checkcast net/minecraft/server/level/ServerLevel
    //   2268: astore #33
    //   2270: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.NUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2273: invokevirtual get : ()Ljava/lang/Object;
    //   2276: checkcast net/minecraft/world/entity/EntityType
    //   2279: aload #33
    //   2281: aconst_null
    //   2282: aconst_null
    //   2283: dload #18
    //   2285: dload #28
    //   2287: dload #20
    //   2289: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2292: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   2295: iconst_0
    //   2296: iconst_0
    //   2297: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   2300: astore #34
    //   2302: aload #34
    //   2304: ifnull -> 2440
    //   2307: aload #34
    //   2309: aload_0
    //   2310: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   2315: invokeinterface m_188501_ : ()F
    //   2320: ldc_w 360.0
    //   2323: fmul
    //   2324: invokevirtual m_146922_ : (F)V
    //   2327: aload #7
    //   2329: aload #34
    //   2331: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   2334: aload #34
    //   2336: astore #35
    //   2338: aload #35
    //   2340: invokestatic random : ()D
    //   2343: ldc2_w 360.0
    //   2346: dmul
    //   2347: d2f
    //   2348: invokevirtual m_146922_ : (F)V
    //   2351: aload #35
    //   2353: fconst_0
    //   2354: invokevirtual m_146926_ : (F)V
    //   2357: aload #35
    //   2359: aload #35
    //   2361: invokevirtual m_146908_ : ()F
    //   2364: invokevirtual m_5618_ : (F)V
    //   2367: aload #35
    //   2369: aload #35
    //   2371: invokevirtual m_146908_ : ()F
    //   2374: invokevirtual m_5616_ : (F)V
    //   2377: aload #35
    //   2379: aload #35
    //   2381: invokevirtual m_146908_ : ()F
    //   2384: putfield f_19859_ : F
    //   2387: aload #35
    //   2389: aload #35
    //   2391: invokevirtual m_146909_ : ()F
    //   2394: putfield f_19860_ : F
    //   2397: aload #35
    //   2399: instanceof net/minecraft/world/entity/LivingEntity
    //   2402: ifeq -> 2432
    //   2405: aload #35
    //   2407: checkcast net/minecraft/world/entity/LivingEntity
    //   2410: astore #36
    //   2412: aload #36
    //   2414: aload #36
    //   2416: invokevirtual m_146908_ : ()F
    //   2419: putfield f_20884_ : F
    //   2422: aload #36
    //   2424: aload #36
    //   2426: invokevirtual m_146908_ : ()F
    //   2429: putfield f_20886_ : F
    //   2432: aload #33
    //   2434: aload #34
    //   2436: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2439: pop
    //   2440: goto -> 2648
    //   2443: dload #10
    //   2445: ldc2_w 40.0
    //   2448: drem
    //   2449: dconst_0
    //   2450: dcmpl
    //   2451: ifne -> 2648
    //   2454: dload #24
    //   2456: dstore #18
    //   2458: dload #12
    //   2460: dstore #20
    //   2462: iconst_1
    //   2463: istore #30
    //   2465: aload_0
    //   2466: instanceof net/minecraft/server/level/ServerLevel
    //   2469: ifeq -> 2648
    //   2472: aload_0
    //   2473: checkcast net/minecraft/server/level/ServerLevel
    //   2476: astore #33
    //   2478: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.TOAD_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2481: invokevirtual get : ()Ljava/lang/Object;
    //   2484: checkcast net/minecraft/world/entity/EntityType
    //   2487: aload #33
    //   2489: aconst_null
    //   2490: aconst_null
    //   2491: dload #18
    //   2493: dload #28
    //   2495: dload #20
    //   2497: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2500: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   2503: iconst_0
    //   2504: iconst_0
    //   2505: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   2508: astore #34
    //   2510: aload #34
    //   2512: ifnull -> 2648
    //   2515: aload #34
    //   2517: aload_0
    //   2518: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   2523: invokeinterface m_188501_ : ()F
    //   2528: ldc_w 360.0
    //   2531: fmul
    //   2532: invokevirtual m_146922_ : (F)V
    //   2535: aload #7
    //   2537: aload #34
    //   2539: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   2542: aload #34
    //   2544: astore #35
    //   2546: aload #35
    //   2548: invokestatic random : ()D
    //   2551: ldc2_w 360.0
    //   2554: dmul
    //   2555: d2f
    //   2556: invokevirtual m_146922_ : (F)V
    //   2559: aload #35
    //   2561: fconst_0
    //   2562: invokevirtual m_146926_ : (F)V
    //   2565: aload #35
    //   2567: aload #35
    //   2569: invokevirtual m_146908_ : ()F
    //   2572: invokevirtual m_5618_ : (F)V
    //   2575: aload #35
    //   2577: aload #35
    //   2579: invokevirtual m_146908_ : ()F
    //   2582: invokevirtual m_5616_ : (F)V
    //   2585: aload #35
    //   2587: aload #35
    //   2589: invokevirtual m_146908_ : ()F
    //   2592: putfield f_19859_ : F
    //   2595: aload #35
    //   2597: aload #35
    //   2599: invokevirtual m_146909_ : ()F
    //   2602: putfield f_19860_ : F
    //   2605: aload #35
    //   2607: instanceof net/minecraft/world/entity/LivingEntity
    //   2610: ifeq -> 2640
    //   2613: aload #35
    //   2615: checkcast net/minecraft/world/entity/LivingEntity
    //   2618: astore #36
    //   2620: aload #36
    //   2622: aload #36
    //   2624: invokevirtual m_146908_ : ()F
    //   2627: putfield f_20884_ : F
    //   2630: aload #36
    //   2632: aload #36
    //   2634: invokevirtual m_146908_ : ()F
    //   2637: putfield f_20886_ : F
    //   2640: aload #33
    //   2642: aload #34
    //   2644: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2647: pop
    //   2648: aload_0
    //   2649: instanceof net/minecraft/server/level/ServerLevel
    //   2652: ifeq -> 2690
    //   2655: aload_0
    //   2656: checkcast net/minecraft/server/level/ServerLevel
    //   2659: astore #33
    //   2661: aload #33
    //   2663: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2666: dload #18
    //   2668: dload #28
    //   2670: dload #20
    //   2672: bipush #20
    //   2674: ldc2_w 0.5
    //   2677: ldc2_w 0.5
    //   2680: ldc2_w 0.5
    //   2683: ldc2_w 0.1
    //   2686: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2689: pop
    //   2690: dload #26
    //   2692: dconst_1
    //   2693: dadd
    //   2694: dstore #26
    //   2696: iload #30
    //   2698: ifeq -> 2704
    //   2701: goto -> 2710
    //   2704: iinc #32, 1
    //   2707: goto -> 970
    //   2710: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #25	-> 0
    //   #26	-> 5
    //   #27	-> 6
    //   #28	-> 9
    //   #29	-> 12
    //   #30	-> 15
    //   #31	-> 18
    //   #32	-> 21
    //   #33	-> 24
    //   #34	-> 27
    //   #35	-> 30
    //   #36	-> 33
    //   #37	-> 36
    //   #38	-> 39
    //   #39	-> 42
    //   #40	-> 45
    //   #41	-> 58
    //   #42	-> 114
    //   #43	-> 126
    //   #44	-> 138
    //   #45	-> 150
    //   #46	-> 163
    //   #47	-> 171
    //   #48	-> 184
    //   #51	-> 208
    //   #52	-> 223
    //   #53	-> 242
    //   #54	-> 251
    //   #55	-> 261
    //   #56	-> 271
    //   #58	-> 274
    //   #59	-> 289
    //   #60	-> 302
    //   #61	-> 310
    //   #62	-> 323
    //   #63	-> 336
    //   #54	-> 362
    //   #65	-> 368
    //   #53	-> 374
    //   #68	-> 380
    //   #69	-> 395
    //   #71	-> 408
    //   #72	-> 421
    //   #74	-> 424
    //   #75	-> 439
    //   #76	-> 474
    //   #77	-> 505
    //   #78	-> 512
    //   #79	-> 523
    //   #80	-> 549
    //   #81	-> 570
    //   #82	-> 585
    //   #83	-> 594
    //   #84	-> 609
    //   #85	-> 618
    //   #86	-> 659
    //   #87	-> 697
    //   #88	-> 737
    //   #89	-> 774
    //   #90	-> 800
    //   #92	-> 834
    //   #93	-> 838
    //   #94	-> 862
    //   #95	-> 877
    //   #99	-> 914
    //   #100	-> 929
    //   #101	-> 932
    //   #102	-> 939
    //   #103	-> 946
    //   #107	-> 953
    //   #109	-> 956
    //   #110	-> 967
    //   #111	-> 976
    //   #112	-> 981
    //   #113	-> 1008
    //   #114	-> 1028
    //   #116	-> 1055
    //   #117	-> 1066
    //   #118	-> 1082
    //   #119	-> 1086
    //   #120	-> 1102
    //   #121	-> 1145
    //   #120	-> 1161
    //   #122	-> 1178
    //   #116	-> 1181
    //   #125	-> 1187
    //   #126	-> 1198
    //   #127	-> 1202
    //   #128	-> 1206
    //   #129	-> 1221
    //   #130	-> 1227
    //   #131	-> 1271
    //   #133	-> 1274
    //   #134	-> 1343
    //   #135	-> 1386
    //   #128	-> 1389
    //   #138	-> 1395
    //   #139	-> 1408
    //   #140	-> 1440
    //   #141	-> 1445
    //   #142	-> 1465
    //   #144	-> 1472
    //   #145	-> 1476
    //   #146	-> 1489
    //   #147	-> 1495
    //   #148	-> 1505
    //   #149	-> 1515
    //   #150	-> 1525
    //   #151	-> 1535
    //   #152	-> 1550
    //   #153	-> 1560
    //   #156	-> 1570
    //   #159	-> 1578
    //   #160	-> 1584
    //   #161	-> 1595
    //   #162	-> 1606
    //   #163	-> 1649
    //   #162	-> 1665
    //   #164	-> 1682
    //   #166	-> 1685
    //   #167	-> 1701
    //   #168	-> 1705
    //   #161	-> 1721
    //   #171	-> 1727
    //   #172	-> 1734
    //   #173	-> 1747
    //   #174	-> 1779
    //   #175	-> 1784
    //   #176	-> 1804
    //   #178	-> 1811
    //   #179	-> 1815
    //   #180	-> 1828
    //   #181	-> 1834
    //   #182	-> 1844
    //   #183	-> 1854
    //   #184	-> 1864
    //   #185	-> 1874
    //   #186	-> 1889
    //   #187	-> 1899
    //   #190	-> 1909
    //   #192	-> 1917
    //   #194	-> 1920
    //   #195	-> 1933
    //   #196	-> 1965
    //   #197	-> 1970
    //   #198	-> 1990
    //   #200	-> 1997
    //   #201	-> 2001
    //   #202	-> 2014
    //   #203	-> 2020
    //   #204	-> 2030
    //   #205	-> 2040
    //   #206	-> 2050
    //   #207	-> 2060
    //   #208	-> 2075
    //   #209	-> 2085
    //   #212	-> 2095
    //   #214	-> 2103
    //   #216	-> 2106
    //   #217	-> 2117
    //   #218	-> 2125
    //   #219	-> 2136
    //   #220	-> 2179
    //   #219	-> 2195
    //   #221	-> 2212
    //   #223	-> 2215
    //   #224	-> 2231
    //   #225	-> 2235
    //   #218	-> 2251
    //   #228	-> 2257
    //   #229	-> 2270
    //   #230	-> 2302
    //   #231	-> 2307
    //   #232	-> 2327
    //   #234	-> 2334
    //   #235	-> 2338
    //   #236	-> 2351
    //   #237	-> 2357
    //   #238	-> 2367
    //   #239	-> 2377
    //   #240	-> 2387
    //   #241	-> 2397
    //   #242	-> 2412
    //   #243	-> 2422
    //   #246	-> 2432
    //   #248	-> 2440
    //   #249	-> 2443
    //   #250	-> 2454
    //   #251	-> 2458
    //   #252	-> 2462
    //   #253	-> 2465
    //   #254	-> 2478
    //   #255	-> 2510
    //   #256	-> 2515
    //   #257	-> 2535
    //   #259	-> 2542
    //   #260	-> 2546
    //   #261	-> 2559
    //   #262	-> 2565
    //   #263	-> 2575
    //   #264	-> 2585
    //   #265	-> 2595
    //   #266	-> 2605
    //   #267	-> 2620
    //   #268	-> 2630
    //   #271	-> 2640
    //   #275	-> 2648
    //   #276	-> 2661
    //   #277	-> 2690
    //   #278	-> 2696
    //   #279	-> 2701
    //   #110	-> 2704
    //   #284	-> 2710
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   73	38	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   184	21	32	_level	Lnet/minecraft/server/level/ServerLevel;
    //   336	26	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   254	114	33	index1	I
    //   245	135	32	index0	I
    //   538	32	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   585	9	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   609	9	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   877	37	37	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   838	76	36	_ent	Lnet/minecraft/world/entity/Entity;
    //   505	448	35	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   439	517	32	_center	Lnet/minecraft/world/phys/Vec3;
    //   474	482	33	_entfound	Ljava/util/List;
    //   1058	129	33	index3	I
    //   1209	186	33	index4	I
    //   1550	20	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1476	94	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   1440	138	34	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1408	170	33	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1598	129	33	index5	I
    //   1889	20	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1815	94	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   1779	138	34	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1747	170	33	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2075	20	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2001	94	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   1965	138	34	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1933	170	33	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2128	129	33	index6	I
    //   2412	20	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2338	94	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   2302	138	34	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   2270	170	33	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2620	20	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2546	94	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   2510	138	34	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   2478	170	33	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2661	29	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   970	1740	32	index2	I
    //   0	2711	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2711	1	x	D
    //   0	2711	3	y	D
    //   0	2711	5	z	D
    //   0	2711	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2702	8	distance	D
    //   12	2699	10	ticks	D
    //   15	2696	12	z_center	D
    //   18	2693	14	range	D
    //   21	2690	16	rad1	D
    //   24	2687	18	x_pos	D
    //   27	2684	20	z_pos	D
    //   30	2681	22	y_center	D
    //   33	2678	24	x_center	D
    //   36	2675	26	loop_num	D
    //   39	2672	28	y_pos	D
    //   42	2669	30	breakLoop	Z
    //   45	2666	31	logic_hit	Z
    // Local variable type table:
    //   start	length	slot	name	signature
    //   474	482	33	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ChimeraShadowGardenActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */