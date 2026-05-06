package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;

public class DeadlySentencingActiveProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   9: astore #8
    //   11: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   14: astore #9
    //   16: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   19: astore #10
    //   21: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   24: astore #11
    //   26: iconst_0
    //   27: istore #12
    //   29: iconst_0
    //   30: istore #13
    //   32: iconst_0
    //   33: istore #14
    //   35: iconst_0
    //   36: istore #15
    //   38: iconst_0
    //   39: istore #16
    //   41: iconst_0
    //   42: istore #17
    //   44: ldc ''
    //   46: astore #18
    //   48: ldc ''
    //   50: astore #19
    //   52: ldc ''
    //   54: astore #20
    //   56: ldc ''
    //   58: astore #21
    //   60: ldc ''
    //   62: astore #22
    //   64: ldc ''
    //   66: astore #23
    //   68: dconst_0
    //   69: dstore #24
    //   71: dconst_0
    //   72: dstore #26
    //   74: dconst_0
    //   75: dstore #28
    //   77: dconst_0
    //   78: dstore #30
    //   80: dconst_0
    //   81: dstore #32
    //   83: dconst_0
    //   84: dstore #34
    //   86: dconst_0
    //   87: dstore #36
    //   89: dconst_0
    //   90: dstore #38
    //   92: dconst_0
    //   93: dstore #40
    //   95: dconst_0
    //   96: dstore #42
    //   98: dconst_0
    //   99: dstore #44
    //   101: dconst_0
    //   102: dstore #46
    //   104: dconst_0
    //   105: dstore #48
    //   107: dconst_0
    //   108: dstore #50
    //   110: dconst_0
    //   111: dstore #52
    //   113: dconst_0
    //   114: dstore #54
    //   116: dconst_0
    //   117: dstore #56
    //   119: dconst_0
    //   120: dstore #58
    //   122: dconst_0
    //   123: dstore #60
    //   125: dconst_0
    //   126: dstore #62
    //   128: aconst_null
    //   129: astore #64
    //   131: aconst_null
    //   132: astore #65
    //   134: aconst_null
    //   135: astore #66
    //   137: aconst_null
    //   138: astore #67
    //   140: aconst_null
    //   141: astore #68
    //   143: aload_0
    //   144: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   147: getfield DomainExpansionRadius : D
    //   150: ldc2_w 2.0
    //   153: dmul
    //   154: dstore #28
    //   156: aload #7
    //   158: instanceof net/minecraft/world/entity/LivingEntity
    //   161: ifeq -> 209
    //   164: aload #7
    //   166: checkcast net/minecraft/world/entity/LivingEntity
    //   169: astore #69
    //   171: aload #69
    //   173: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   176: invokevirtual get : ()Ljava/lang/Object;
    //   179: checkcast net/minecraft/world/effect/MobEffect
    //   182: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   185: ifeq -> 209
    //   188: aload #69
    //   190: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   193: invokevirtual get : ()Ljava/lang/Object;
    //   196: checkcast net/minecraft/world/effect/MobEffect
    //   199: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   202: invokevirtual m_19557_ : ()I
    //   205: i2d
    //   206: goto -> 210
    //   209: dconst_0
    //   210: dstore #34
    //   212: aload #7
    //   214: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   217: ldc 'skill'
    //   219: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   222: dstore #60
    //   224: aload #7
    //   226: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   229: ldc 'cnt_target'
    //   231: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   234: ldc2_w 6.0
    //   237: dcmpl
    //   238: ifle -> 267
    //   241: aload #7
    //   243: instanceof net/minecraft/world/entity/Mob
    //   246: ifeq -> 264
    //   249: aload #7
    //   251: checkcast net/minecraft/world/entity/Mob
    //   254: astore #69
    //   256: aload #69
    //   258: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   261: goto -> 265
    //   264: aconst_null
    //   265: astore #67
    //   267: aload_0
    //   268: aload #7
    //   270: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   273: ldc 'takada_UUID'
    //   275: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   278: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   281: astore #66
    //   283: aload #66
    //   285: instanceof net/mcreator/jujutsucraft/entity/JudgemanEntity
    //   288: ifne -> 836
    //   291: dload #34
    //   293: ldc2_w 20.0
    //   296: drem
    //   297: ldc2_w 10.0
    //   300: dcmpl
    //   301: ifne -> 836
    //   304: aload #7
    //   306: invokevirtual m_146908_ : ()F
    //   309: f2d
    //   310: dstore #46
    //   312: aload #7
    //   314: invokevirtual m_146909_ : ()F
    //   317: f2d
    //   318: dstore #44
    //   320: aload #7
    //   322: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   325: ldc 'x_pos_doma'
    //   327: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   330: aload #7
    //   332: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   335: ldc 'y_pos_doma'
    //   337: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   340: aload #7
    //   342: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   345: ldc 'z_pos_doma'
    //   347: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   350: aload #7
    //   352: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   355: aload #7
    //   357: invokevirtual m_146908_ : ()F
    //   360: ldc 90.0
    //   362: fadd
    //   363: ldc 180.0
    //   365: fadd
    //   366: f2d
    //   367: invokestatic toRadians : (D)D
    //   370: dstore #38
    //   372: aload #7
    //   374: invokevirtual m_20185_ : ()D
    //   377: dload #38
    //   379: invokestatic cos : (D)D
    //   382: ldc 5.0
    //   384: aload #7
    //   386: invokevirtual m_20205_ : ()F
    //   389: fadd
    //   390: f2d
    //   391: dmul
    //   392: dadd
    //   393: dstore #30
    //   395: aload #7
    //   397: invokevirtual m_20186_ : ()D
    //   400: dstore #40
    //   402: aload #7
    //   404: invokevirtual m_20189_ : ()D
    //   407: dload #38
    //   409: invokestatic sin : (D)D
    //   412: ldc 5.0
    //   414: aload #7
    //   416: invokevirtual m_20205_ : ()F
    //   419: fadd
    //   420: f2d
    //   421: dmul
    //   422: dadd
    //   423: dstore #36
    //   425: aload_0
    //   426: instanceof net/minecraft/server/level/ServerLevel
    //   429: ifeq -> 741
    //   432: aload_0
    //   433: checkcast net/minecraft/server/level/ServerLevel
    //   436: astore #69
    //   438: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.JUDGEMAN : Lnet/minecraftforge/registries/RegistryObject;
    //   441: invokevirtual get : ()Ljava/lang/Object;
    //   444: checkcast net/minecraft/world/entity/EntityType
    //   447: aload #69
    //   449: aconst_null
    //   450: aconst_null
    //   451: dload #30
    //   453: dload #40
    //   455: dload #36
    //   457: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   460: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   463: iconst_0
    //   464: iconst_0
    //   465: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   468: astore #70
    //   470: aload #70
    //   472: ifnull -> 741
    //   475: aload #70
    //   477: aload_0
    //   478: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   483: invokeinterface m_188501_ : ()F
    //   488: ldc 360.0
    //   490: fmul
    //   491: invokevirtual m_146922_ : (F)V
    //   494: aload #7
    //   496: aload #70
    //   498: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   501: aload #70
    //   503: astore #71
    //   505: aload #71
    //   507: aload #7
    //   509: invokevirtual m_146908_ : ()F
    //   512: invokevirtual m_146922_ : (F)V
    //   515: aload #71
    //   517: fconst_0
    //   518: invokevirtual m_146926_ : (F)V
    //   521: aload #71
    //   523: aload #71
    //   525: invokevirtual m_146908_ : ()F
    //   528: invokevirtual m_5618_ : (F)V
    //   531: aload #71
    //   533: aload #71
    //   535: invokevirtual m_146908_ : ()F
    //   538: invokevirtual m_5616_ : (F)V
    //   541: aload #71
    //   543: aload #71
    //   545: invokevirtual m_146908_ : ()F
    //   548: putfield f_19859_ : F
    //   551: aload #71
    //   553: aload #71
    //   555: invokevirtual m_146909_ : ()F
    //   558: putfield f_19860_ : F
    //   561: aload #71
    //   563: instanceof net/minecraft/world/entity/LivingEntity
    //   566: ifeq -> 596
    //   569: aload #71
    //   571: checkcast net/minecraft/world/entity/LivingEntity
    //   574: astore #72
    //   576: aload #72
    //   578: aload #72
    //   580: invokevirtual m_146908_ : ()F
    //   583: putfield f_20884_ : F
    //   586: aload #72
    //   588: aload #72
    //   590: invokevirtual m_146908_ : ()F
    //   593: putfield f_20886_ : F
    //   596: aload #7
    //   598: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   601: ldc 'takada_UUID'
    //   603: aload #70
    //   605: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   608: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   611: aload #70
    //   613: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   616: ldc 'domain_entity'
    //   618: iconst_1
    //   619: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   622: aload #70
    //   624: astore #71
    //   626: aload #71
    //   628: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   631: invokevirtual m_5776_ : ()Z
    //   634: ifne -> 729
    //   637: aload #71
    //   639: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   642: ifnull -> 729
    //   645: aload #71
    //   647: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   650: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   653: new net/minecraft/commands/CommandSourceStack
    //   656: dup
    //   657: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   660: aload #71
    //   662: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   665: aload #71
    //   667: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   670: aload #71
    //   672: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   675: instanceof net/minecraft/server/level/ServerLevel
    //   678: ifeq -> 692
    //   681: aload #71
    //   683: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   686: checkcast net/minecraft/server/level/ServerLevel
    //   689: goto -> 693
    //   692: aconst_null
    //   693: iconst_4
    //   694: aload #71
    //   696: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   699: invokeinterface getString : ()Ljava/lang/String;
    //   704: aload #71
    //   706: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   709: aload #71
    //   711: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   714: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   717: aload #71
    //   719: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   722: ldc_w 'data merge entity @s {Invulnerable:1b}'
    //   725: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   728: pop
    //   729: aload #70
    //   731: astore #66
    //   733: aload #69
    //   735: aload #70
    //   737: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   740: pop
    //   741: aload #7
    //   743: astore #69
    //   745: aload #69
    //   747: dload #46
    //   749: d2f
    //   750: invokevirtual m_146922_ : (F)V
    //   753: aload #69
    //   755: dload #44
    //   757: d2f
    //   758: invokevirtual m_146926_ : (F)V
    //   761: aload #69
    //   763: aload #69
    //   765: invokevirtual m_146908_ : ()F
    //   768: invokevirtual m_5618_ : (F)V
    //   771: aload #69
    //   773: aload #69
    //   775: invokevirtual m_146908_ : ()F
    //   778: invokevirtual m_5616_ : (F)V
    //   781: aload #69
    //   783: aload #69
    //   785: invokevirtual m_146908_ : ()F
    //   788: putfield f_19859_ : F
    //   791: aload #69
    //   793: aload #69
    //   795: invokevirtual m_146909_ : ()F
    //   798: putfield f_19860_ : F
    //   801: aload #69
    //   803: instanceof net/minecraft/world/entity/LivingEntity
    //   806: ifeq -> 836
    //   809: aload #69
    //   811: checkcast net/minecraft/world/entity/LivingEntity
    //   814: astore #70
    //   816: aload #70
    //   818: aload #70
    //   820: invokevirtual m_146908_ : ()F
    //   823: putfield f_20884_ : F
    //   826: aload #70
    //   828: aload #70
    //   830: invokevirtual m_146908_ : ()F
    //   833: putfield f_20886_ : F
    //   836: aload #66
    //   838: instanceof net/mcreator/jujutsucraft/entity/JudgemanEntity
    //   841: ifeq -> 1996
    //   844: dload #60
    //   846: ldc2_w 2719.0
    //   849: dcmpl
    //   850: ifeq -> 1866
    //   853: aload #7
    //   855: instanceof net/minecraft/world/entity/LivingEntity
    //   858: ifeq -> 905
    //   861: aload #7
    //   863: checkcast net/minecraft/world/entity/LivingEntity
    //   866: astore #69
    //   868: aload #69
    //   870: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   873: invokevirtual get : ()Ljava/lang/Object;
    //   876: checkcast net/minecraft/world/effect/MobEffect
    //   879: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   882: ifeq -> 905
    //   885: aload #69
    //   887: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   890: invokevirtual get : ()Ljava/lang/Object;
    //   893: checkcast net/minecraft/world/effect/MobEffect
    //   896: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   899: invokevirtual m_19564_ : ()I
    //   902: goto -> 906
    //   905: iconst_0
    //   906: ifle -> 957
    //   909: aload #66
    //   911: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   914: new net/minecraft/world/phys/Vec3
    //   917: dup
    //   918: aload #7
    //   920: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   923: ldc 'x_pos_doma'
    //   925: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   928: aload #7
    //   930: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   933: ldc 'y_pos_doma'
    //   935: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   938: aload #7
    //   940: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   943: ldc 'z_pos_doma'
    //   945: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   948: invokespecial <init> : (DDD)V
    //   951: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   954: goto -> 1342
    //   957: aload #66
    //   959: invokevirtual m_146908_ : ()F
    //   962: ldc 360.0
    //   964: frem
    //   965: f2d
    //   966: dstore #38
    //   968: aload #66
    //   970: astore #70
    //   972: aload #70
    //   974: aload #7
    //   976: invokevirtual m_146908_ : ()F
    //   979: ldc 360.0
    //   981: frem
    //   982: invokevirtual m_146922_ : (F)V
    //   985: aload #70
    //   987: aload #7
    //   989: invokevirtual m_146909_ : ()F
    //   992: invokevirtual m_146926_ : (F)V
    //   995: aload #70
    //   997: aload #70
    //   999: invokevirtual m_146908_ : ()F
    //   1002: invokevirtual m_5618_ : (F)V
    //   1005: aload #70
    //   1007: aload #70
    //   1009: invokevirtual m_146908_ : ()F
    //   1012: invokevirtual m_5616_ : (F)V
    //   1015: aload #70
    //   1017: aload #70
    //   1019: invokevirtual m_146908_ : ()F
    //   1022: putfield f_19859_ : F
    //   1025: aload #70
    //   1027: aload #70
    //   1029: invokevirtual m_146909_ : ()F
    //   1032: putfield f_19860_ : F
    //   1035: aload #70
    //   1037: instanceof net/minecraft/world/entity/LivingEntity
    //   1040: ifeq -> 1070
    //   1043: aload #70
    //   1045: checkcast net/minecraft/world/entity/LivingEntity
    //   1048: astore #71
    //   1050: aload #71
    //   1052: aload #71
    //   1054: invokevirtual m_146908_ : ()F
    //   1057: putfield f_20884_ : F
    //   1060: aload #71
    //   1062: aload #71
    //   1064: invokevirtual m_146908_ : ()F
    //   1067: putfield f_20886_ : F
    //   1070: dload #38
    //   1072: aload #7
    //   1074: invokevirtual m_146908_ : ()F
    //   1077: f2d
    //   1078: dsub
    //   1079: dstore #46
    //   1081: dload #46
    //   1083: invokestatic abs : (D)D
    //   1086: ldc2_w 180.0
    //   1089: dcmpl
    //   1090: ifle -> 1219
    //   1093: aload #66
    //   1095: astore #70
    //   1097: aload #70
    //   1099: dload #38
    //   1101: ldc2_w 8.0
    //   1104: dload #46
    //   1106: invokestatic abs : (D)D
    //   1109: invokestatic min : (DD)D
    //   1112: dload #46
    //   1114: dconst_0
    //   1115: dcmpg
    //   1116: ifge -> 1123
    //   1119: iconst_m1
    //   1120: goto -> 1124
    //   1123: iconst_1
    //   1124: i2d
    //   1125: dmul
    //   1126: dadd
    //   1127: d2f
    //   1128: invokevirtual m_146922_ : (F)V
    //   1131: aload #70
    //   1133: aload #7
    //   1135: invokevirtual m_146909_ : ()F
    //   1138: invokevirtual m_146926_ : (F)V
    //   1141: aload #70
    //   1143: aload #70
    //   1145: invokevirtual m_146908_ : ()F
    //   1148: invokevirtual m_5618_ : (F)V
    //   1151: aload #70
    //   1153: aload #70
    //   1155: invokevirtual m_146908_ : ()F
    //   1158: invokevirtual m_5616_ : (F)V
    //   1161: aload #70
    //   1163: aload #70
    //   1165: invokevirtual m_146908_ : ()F
    //   1168: putfield f_19859_ : F
    //   1171: aload #70
    //   1173: aload #70
    //   1175: invokevirtual m_146909_ : ()F
    //   1178: putfield f_19860_ : F
    //   1181: aload #70
    //   1183: instanceof net/minecraft/world/entity/LivingEntity
    //   1186: ifeq -> 1216
    //   1189: aload #70
    //   1191: checkcast net/minecraft/world/entity/LivingEntity
    //   1194: astore #71
    //   1196: aload #71
    //   1198: aload #71
    //   1200: invokevirtual m_146908_ : ()F
    //   1203: putfield f_20884_ : F
    //   1206: aload #71
    //   1208: aload #71
    //   1210: invokevirtual m_146908_ : ()F
    //   1213: putfield f_20886_ : F
    //   1216: goto -> 1342
    //   1219: aload #66
    //   1221: astore #70
    //   1223: aload #70
    //   1225: dload #38
    //   1227: ldc2_w 8.0
    //   1230: dload #46
    //   1232: invokestatic abs : (D)D
    //   1235: invokestatic min : (DD)D
    //   1238: dload #46
    //   1240: dconst_0
    //   1241: dcmpl
    //   1242: ifle -> 1249
    //   1245: iconst_m1
    //   1246: goto -> 1250
    //   1249: iconst_1
    //   1250: i2d
    //   1251: dmul
    //   1252: dadd
    //   1253: d2f
    //   1254: invokevirtual m_146922_ : (F)V
    //   1257: aload #70
    //   1259: aload #7
    //   1261: invokevirtual m_146909_ : ()F
    //   1264: invokevirtual m_146926_ : (F)V
    //   1267: aload #70
    //   1269: aload #70
    //   1271: invokevirtual m_146908_ : ()F
    //   1274: invokevirtual m_5618_ : (F)V
    //   1277: aload #70
    //   1279: aload #70
    //   1281: invokevirtual m_146908_ : ()F
    //   1284: invokevirtual m_5616_ : (F)V
    //   1287: aload #70
    //   1289: aload #70
    //   1291: invokevirtual m_146908_ : ()F
    //   1294: putfield f_19859_ : F
    //   1297: aload #70
    //   1299: aload #70
    //   1301: invokevirtual m_146909_ : ()F
    //   1304: putfield f_19860_ : F
    //   1307: aload #70
    //   1309: instanceof net/minecraft/world/entity/LivingEntity
    //   1312: ifeq -> 1342
    //   1315: aload #70
    //   1317: checkcast net/minecraft/world/entity/LivingEntity
    //   1320: astore #71
    //   1322: aload #71
    //   1324: aload #71
    //   1326: invokevirtual m_146908_ : ()F
    //   1329: putfield f_20884_ : F
    //   1332: aload #71
    //   1334: aload #71
    //   1336: invokevirtual m_146908_ : ()F
    //   1339: putfield f_20886_ : F
    //   1342: aload #66
    //   1344: invokevirtual m_146908_ : ()F
    //   1347: ldc 90.0
    //   1349: fadd
    //   1350: ldc 180.0
    //   1352: fadd
    //   1353: f2d
    //   1354: invokestatic toRadians : (D)D
    //   1357: dstore #38
    //   1359: aload #7
    //   1361: invokevirtual m_20185_ : ()D
    //   1364: dload #38
    //   1366: invokestatic cos : (D)D
    //   1369: ldc 5.0
    //   1371: aload #7
    //   1373: invokevirtual m_20205_ : ()F
    //   1376: fadd
    //   1377: f2d
    //   1378: dmul
    //   1379: dadd
    //   1380: dstore #30
    //   1382: aload #7
    //   1384: invokevirtual m_20186_ : ()D
    //   1387: dstore #40
    //   1389: aload #7
    //   1391: invokevirtual m_20189_ : ()D
    //   1394: dload #38
    //   1396: invokestatic sin : (D)D
    //   1399: ldc 5.0
    //   1401: aload #7
    //   1403: invokevirtual m_20205_ : ()F
    //   1406: fadd
    //   1407: f2d
    //   1408: dmul
    //   1409: dadd
    //   1410: dstore #36
    //   1412: aload #66
    //   1414: astore #69
    //   1416: aload #69
    //   1418: aload #66
    //   1420: invokevirtual m_20185_ : ()D
    //   1423: ldc2_w 0.5
    //   1426: dload #30
    //   1428: aload #66
    //   1430: invokevirtual m_20185_ : ()D
    //   1433: dsub
    //   1434: invokestatic abs : (D)D
    //   1437: invokestatic min : (DD)D
    //   1440: dload #30
    //   1442: aload #66
    //   1444: invokevirtual m_20185_ : ()D
    //   1447: dcmpl
    //   1448: ifle -> 1455
    //   1451: iconst_1
    //   1452: goto -> 1456
    //   1455: iconst_m1
    //   1456: i2d
    //   1457: dmul
    //   1458: dadd
    //   1459: aload #66
    //   1461: invokevirtual m_20186_ : ()D
    //   1464: ldc2_w 0.5
    //   1467: dload #40
    //   1469: aload #66
    //   1471: invokevirtual m_20186_ : ()D
    //   1474: dsub
    //   1475: invokestatic abs : (D)D
    //   1478: invokestatic min : (DD)D
    //   1481: dload #40
    //   1483: aload #66
    //   1485: invokevirtual m_20186_ : ()D
    //   1488: dcmpl
    //   1489: ifle -> 1496
    //   1492: iconst_1
    //   1493: goto -> 1497
    //   1496: iconst_m1
    //   1497: i2d
    //   1498: dmul
    //   1499: dadd
    //   1500: aload #66
    //   1502: invokevirtual m_20189_ : ()D
    //   1505: ldc2_w 0.5
    //   1508: dload #36
    //   1510: aload #66
    //   1512: invokevirtual m_20189_ : ()D
    //   1515: dsub
    //   1516: invokestatic abs : (D)D
    //   1519: invokestatic min : (DD)D
    //   1522: dload #36
    //   1524: aload #66
    //   1526: invokevirtual m_20189_ : ()D
    //   1529: dcmpl
    //   1530: ifle -> 1537
    //   1533: iconst_1
    //   1534: goto -> 1538
    //   1537: iconst_m1
    //   1538: i2d
    //   1539: dmul
    //   1540: dadd
    //   1541: invokevirtual m_6021_ : (DDD)V
    //   1544: aload #69
    //   1546: instanceof net/minecraft/server/level/ServerPlayer
    //   1549: ifeq -> 1700
    //   1552: aload #69
    //   1554: checkcast net/minecraft/server/level/ServerPlayer
    //   1557: astore #70
    //   1559: aload #70
    //   1561: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1564: aload #66
    //   1566: invokevirtual m_20185_ : ()D
    //   1569: ldc2_w 0.5
    //   1572: dload #30
    //   1574: aload #66
    //   1576: invokevirtual m_20185_ : ()D
    //   1579: dsub
    //   1580: invokestatic abs : (D)D
    //   1583: invokestatic min : (DD)D
    //   1586: dload #30
    //   1588: aload #66
    //   1590: invokevirtual m_20185_ : ()D
    //   1593: dcmpl
    //   1594: ifle -> 1601
    //   1597: iconst_1
    //   1598: goto -> 1602
    //   1601: iconst_m1
    //   1602: i2d
    //   1603: dmul
    //   1604: dadd
    //   1605: aload #66
    //   1607: invokevirtual m_20186_ : ()D
    //   1610: ldc2_w 0.5
    //   1613: dload #40
    //   1615: aload #66
    //   1617: invokevirtual m_20186_ : ()D
    //   1620: dsub
    //   1621: invokestatic abs : (D)D
    //   1624: invokestatic min : (DD)D
    //   1627: dload #40
    //   1629: aload #66
    //   1631: invokevirtual m_20186_ : ()D
    //   1634: dcmpl
    //   1635: ifle -> 1642
    //   1638: iconst_1
    //   1639: goto -> 1643
    //   1642: iconst_m1
    //   1643: i2d
    //   1644: dmul
    //   1645: dadd
    //   1646: aload #66
    //   1648: invokevirtual m_20189_ : ()D
    //   1651: ldc2_w 0.5
    //   1654: dload #36
    //   1656: aload #66
    //   1658: invokevirtual m_20189_ : ()D
    //   1661: dsub
    //   1662: invokestatic abs : (D)D
    //   1665: invokestatic min : (DD)D
    //   1668: dload #36
    //   1670: aload #66
    //   1672: invokevirtual m_20189_ : ()D
    //   1675: dcmpl
    //   1676: ifle -> 1683
    //   1679: iconst_1
    //   1680: goto -> 1684
    //   1683: iconst_m1
    //   1684: i2d
    //   1685: dmul
    //   1686: dadd
    //   1687: aload #69
    //   1689: invokevirtual m_146908_ : ()F
    //   1692: aload #69
    //   1694: invokevirtual m_146909_ : ()F
    //   1697: invokevirtual m_9774_ : (DDDFF)V
    //   1700: dload #60
    //   1702: dconst_0
    //   1703: dcmpl
    //   1704: ifne -> 1866
    //   1707: aload #7
    //   1709: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1712: ldc_w 'Failed'
    //   1715: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1718: ifne -> 1866
    //   1721: aload #7
    //   1723: instanceof net/minecraft/world/entity/LivingEntity
    //   1726: ifeq -> 1773
    //   1729: aload #7
    //   1731: checkcast net/minecraft/world/entity/LivingEntity
    //   1734: astore #69
    //   1736: aload #69
    //   1738: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   1741: invokevirtual get : ()Ljava/lang/Object;
    //   1744: checkcast net/minecraft/world/effect/MobEffect
    //   1747: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1750: ifeq -> 1773
    //   1753: aload #69
    //   1755: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   1758: invokevirtual get : ()Ljava/lang/Object;
    //   1761: checkcast net/minecraft/world/effect/MobEffect
    //   1764: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1767: invokevirtual m_19557_ : ()I
    //   1770: goto -> 1774
    //   1773: iconst_0
    //   1774: sipush #200
    //   1777: if_icmpge -> 1866
    //   1780: aload #7
    //   1782: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1785: aload #7
    //   1787: instanceof net/minecraft/world/entity/LivingEntity
    //   1790: ifeq -> 1839
    //   1793: aload #7
    //   1795: checkcast net/minecraft/world/entity/LivingEntity
    //   1798: astore #70
    //   1800: aload #70
    //   1802: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1805: invokevirtual m_5776_ : ()Z
    //   1808: ifne -> 1839
    //   1811: aload #70
    //   1813: new net/minecraft/world/effect/MobEffectInstance
    //   1816: dup
    //   1817: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1820: invokevirtual get : ()Ljava/lang/Object;
    //   1823: checkcast net/minecraft/world/effect/MobEffect
    //   1826: ldc_w 2147483647
    //   1829: iconst_0
    //   1830: iconst_0
    //   1831: iconst_0
    //   1832: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1835: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1838: pop
    //   1839: aload #7
    //   1841: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1844: ldc 'skill'
    //   1846: ldc2_w 2719.0
    //   1849: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1852: aload #7
    //   1854: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1857: ldc_w 'cnt3'
    //   1860: ldc2_w 20.0
    //   1863: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1866: aload #66
    //   1868: new net/minecraft/world/phys/Vec3
    //   1871: dup
    //   1872: dconst_0
    //   1873: dconst_0
    //   1874: dconst_0
    //   1875: invokespecial <init> : (DDD)V
    //   1878: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1881: aload #7
    //   1883: invokevirtual m_6084_ : ()Z
    //   1886: ifne -> 1996
    //   1889: aload #66
    //   1891: astore #69
    //   1893: aload #69
    //   1895: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1898: invokevirtual m_5776_ : ()Z
    //   1901: ifne -> 1996
    //   1904: aload #69
    //   1906: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1909: ifnull -> 1996
    //   1912: aload #69
    //   1914: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1917: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1920: new net/minecraft/commands/CommandSourceStack
    //   1923: dup
    //   1924: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1927: aload #69
    //   1929: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1932: aload #69
    //   1934: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1937: aload #69
    //   1939: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1942: instanceof net/minecraft/server/level/ServerLevel
    //   1945: ifeq -> 1959
    //   1948: aload #69
    //   1950: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1953: checkcast net/minecraft/server/level/ServerLevel
    //   1956: goto -> 1960
    //   1959: aconst_null
    //   1960: iconst_4
    //   1961: aload #69
    //   1963: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1966: invokeinterface getString : ()Ljava/lang/String;
    //   1971: aload #69
    //   1973: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1976: aload #69
    //   1978: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1981: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1984: aload #69
    //   1986: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1989: ldc_w 'kill @s'
    //   1992: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1995: pop
    //   1996: aload #7
    //   1998: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2001: ldc 'skill'
    //   2003: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2006: dstore #60
    //   2008: aload #7
    //   2010: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2013: ldc_w 'Failed'
    //   2016: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2019: ifeq -> 2031
    //   2022: dload #60
    //   2024: ldc2_w 2719.0
    //   2027: dcmpl
    //   2028: ifne -> 9125
    //   2031: aload #7
    //   2033: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2036: ldc_w 'DomainAttack'
    //   2039: iconst_0
    //   2040: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2043: dload #34
    //   2045: ldc2_w 20.0
    //   2048: drem
    //   2049: ldc2_w 10.0
    //   2052: dcmpl
    //   2053: ifne -> 9113
    //   2056: dload #60
    //   2058: ldc2_w 2719.0
    //   2061: dcmpl
    //   2062: ifne -> 2292
    //   2065: aload #7
    //   2067: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2070: ldc_w 'cnt3'
    //   2073: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2076: ldc2_w 20.0
    //   2079: dcmpl
    //   2080: iflt -> 2292
    //   2083: iconst_1
    //   2084: istore #14
    //   2086: aload #7
    //   2088: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2091: ldc_w 'cnt1'
    //   2094: aload #7
    //   2096: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2099: ldc_w 'cnt1'
    //   2102: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2105: dconst_1
    //   2106: dadd
    //   2107: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2110: aload #7
    //   2112: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2115: ldc_w 'cnt1'
    //   2118: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2121: dconst_1
    //   2122: dcmpl
    //   2123: ifne -> 2292
    //   2126: aload #7
    //   2128: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2131: ldc_w 'x_power'
    //   2134: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2137: ldc2_w 100.0
    //   2140: dcmpl
    //   2141: ifle -> 2205
    //   2144: aload #7
    //   2146: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2149: ldc_w 'x_power'
    //   2152: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2155: ldc2_w 100.0
    //   2158: dsub
    //   2159: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2162: dconst_0
    //   2163: ldc2_w 100.0
    //   2166: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2169: dcmpl
    //   2170: ifle -> 2190
    //   2173: aload #7
    //   2175: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2178: ldc_w 'cnt2'
    //   2181: ldc2_w 2.0
    //   2184: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2187: goto -> 2292
    //   2190: aload #7
    //   2192: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2195: ldc_w 'cnt2'
    //   2198: dconst_0
    //   2199: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2202: goto -> 2292
    //   2205: aload #7
    //   2207: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2210: ldc_w 'x_power'
    //   2213: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2216: dconst_0
    //   2217: dcmpg
    //   2218: ifgt -> 2238
    //   2221: aload #7
    //   2223: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2226: ldc_w 'cnt2'
    //   2229: ldc2_w -1.0
    //   2232: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2235: goto -> 2292
    //   2238: aload #7
    //   2240: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2243: ldc_w 'x_power'
    //   2246: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2249: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2252: dconst_0
    //   2253: ldc2_w 100.0
    //   2256: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2259: dcmpl
    //   2260: ifle -> 2278
    //   2263: aload #7
    //   2265: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2268: ldc_w 'cnt2'
    //   2271: dconst_0
    //   2272: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2275: goto -> 2292
    //   2278: aload #7
    //   2280: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2283: ldc_w 'cnt2'
    //   2286: ldc2_w -1.0
    //   2289: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2292: dconst_0
    //   2293: dstore #38
    //   2295: dconst_0
    //   2296: dstore #46
    //   2298: dconst_0
    //   2299: dstore #44
    //   2301: ldc2_w -1.0
    //   2304: dstore #62
    //   2306: new net/minecraft/world/item/ItemStack
    //   2309: dup
    //   2310: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.EXECUTIONERS_SWORD : Lnet/minecraftforge/registries/RegistryObject;
    //   2313: invokevirtual get : ()Ljava/lang/Object;
    //   2316: checkcast net/minecraft/world/level/ItemLike
    //   2319: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   2322: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2325: astore #11
    //   2327: new net/minecraft/world/phys/Vec3
    //   2330: dup
    //   2331: aload #7
    //   2333: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2336: ldc 'x_pos_doma'
    //   2338: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2341: aload #7
    //   2343: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2346: ldc 'y_pos_doma'
    //   2348: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2351: aload #7
    //   2353: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2356: ldc 'z_pos_doma'
    //   2358: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2361: invokespecial <init> : (DDD)V
    //   2364: astore #69
    //   2366: aload_0
    //   2367: ldc net/minecraft/world/entity/Entity
    //   2369: new net/minecraft/world/phys/AABB
    //   2372: dup
    //   2373: aload #69
    //   2375: aload #69
    //   2377: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   2380: dload #28
    //   2382: ldc2_w 2.0
    //   2385: ddiv
    //   2386: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   2389: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   2394: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   2399: astore #70
    //   2401: aload #70
    //   2403: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2408: astore #71
    //   2410: aload #71
    //   2412: invokeinterface hasNext : ()Z
    //   2417: ifeq -> 5211
    //   2420: aload #71
    //   2422: invokeinterface next : ()Ljava/lang/Object;
    //   2427: checkcast net/minecraft/world/entity/Entity
    //   2430: astore #72
    //   2432: aload #72
    //   2434: instanceof net/mcreator/jujutsucraft/entity/EntityWitnessStandEntity
    //   2437: ifne -> 2516
    //   2440: aload #72
    //   2442: instanceof net/minecraft/world/entity/LivingEntity
    //   2445: ifeq -> 2410
    //   2448: aload #72
    //   2450: invokevirtual m_6084_ : ()Z
    //   2453: ifne -> 2459
    //   2456: goto -> 2410
    //   2459: aload #72
    //   2461: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   2464: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   2467: new net/minecraft/resources/ResourceLocation
    //   2470: dup
    //   2471: ldc_w 'forge:ranged_ammo'
    //   2474: invokespecial <init> : (Ljava/lang/String;)V
    //   2477: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2480: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2483: ifne -> 2410
    //   2486: aload #72
    //   2488: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   2491: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   2494: new net/minecraft/resources/ResourceLocation
    //   2497: dup
    //   2498: ldc_w 'forge:not_living'
    //   2501: invokespecial <init> : (Ljava/lang/String;)V
    //   2504: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2507: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2510: ifeq -> 2516
    //   2513: goto -> 2410
    //   2516: aload #7
    //   2518: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2521: ldc 'x_pos_doma'
    //   2523: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2526: aload #72
    //   2528: invokevirtual m_20185_ : ()D
    //   2531: dsub
    //   2532: dstore #24
    //   2534: aload #7
    //   2536: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2539: ldc 'y_pos_doma'
    //   2541: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2544: aload #72
    //   2546: invokevirtual m_20186_ : ()D
    //   2549: aload #72
    //   2551: invokevirtual m_20206_ : ()F
    //   2554: f2d
    //   2555: ldc2_w 0.5
    //   2558: dmul
    //   2559: dadd
    //   2560: dsub
    //   2561: dstore #42
    //   2563: aload #7
    //   2565: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2568: ldc 'z_pos_doma'
    //   2570: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2573: aload #72
    //   2575: invokevirtual m_20189_ : ()D
    //   2578: dsub
    //   2579: dstore #32
    //   2581: dload #24
    //   2583: dload #24
    //   2585: dmul
    //   2586: dload #42
    //   2588: dload #42
    //   2590: dmul
    //   2591: dadd
    //   2592: dload #32
    //   2594: dload #32
    //   2596: dmul
    //   2597: dadd
    //   2598: dstore #26
    //   2600: dload #26
    //   2602: dload #28
    //   2604: ldc2_w 0.5
    //   2607: dmul
    //   2608: dload #28
    //   2610: dmul
    //   2611: ldc2_w 0.5
    //   2614: dmul
    //   2615: dcmpg
    //   2616: ifge -> 5208
    //   2619: aload #72
    //   2621: instanceof net/mcreator/jujutsucraft/entity/EntityWitnessStandEntity
    //   2624: ifeq -> 2636
    //   2627: dload #46
    //   2629: dconst_1
    //   2630: dadd
    //   2631: dstore #46
    //   2633: goto -> 2410
    //   2636: aload #72
    //   2638: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   2641: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   2644: new net/minecraft/resources/ResourceLocation
    //   2647: dup
    //   2648: ldc_w 'forge:ranged_ammo'
    //   2651: invokespecial <init> : (Ljava/lang/String;)V
    //   2654: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2657: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2660: ifeq -> 2682
    //   2663: aload #72
    //   2665: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2668: invokevirtual m_5776_ : ()Z
    //   2671: ifne -> 2410
    //   2674: aload #72
    //   2676: invokevirtual m_146870_ : ()V
    //   2679: goto -> 2410
    //   2682: aload_0
    //   2683: aload #7
    //   2685: aload #72
    //   2687: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   2690: istore #15
    //   2692: aload_0
    //   2693: aload #7
    //   2695: aload #72
    //   2697: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   2700: istore #16
    //   2702: iload #14
    //   2704: ifeq -> 4199
    //   2707: aload #7
    //   2709: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2712: ldc_w 'cnt1'
    //   2715: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2718: dconst_1
    //   2719: dcmpl
    //   2720: ifne -> 2868
    //   2723: aload #72
    //   2725: astore #73
    //   2727: aload #73
    //   2729: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2732: invokevirtual m_5776_ : ()Z
    //   2735: ifne -> 2865
    //   2738: aload #73
    //   2740: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2743: ifnull -> 2865
    //   2746: aload #73
    //   2748: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2751: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2754: new net/minecraft/commands/CommandSourceStack
    //   2757: dup
    //   2758: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2761: aload #73
    //   2763: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2766: aload #73
    //   2768: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2771: aload #73
    //   2773: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2776: instanceof net/minecraft/server/level/ServerLevel
    //   2779: ifeq -> 2793
    //   2782: aload #73
    //   2784: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2787: checkcast net/minecraft/server/level/ServerLevel
    //   2790: goto -> 2794
    //   2793: aconst_null
    //   2794: iconst_4
    //   2795: aload #73
    //   2797: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2800: invokeinterface getString : ()Ljava/lang/String;
    //   2805: aload #73
    //   2807: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2810: aload #73
    //   2812: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2815: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2818: aload #73
    //   2820: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2823: aload #7
    //   2825: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2828: ldc_w 'cnt2'
    //   2831: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2834: ldc2_w -1.0
    //   2837: dcmpl
    //   2838: ifne -> 2847
    //   2841: ldc_w 'jujutsu.message.higuruma0'
    //   2844: goto -> 2850
    //   2847: ldc_w 'jujutsu.message.higuruma1'
    //   2850: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2853: invokevirtual getString : ()Ljava/lang/String;
    //   2856: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   2861: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2864: pop
    //   2865: goto -> 4199
    //   2868: aload #7
    //   2870: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2873: ldc_w 'cnt1'
    //   2876: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2879: ldc2_w 2.0
    //   2882: dcmpl
    //   2883: ifne -> 3007
    //   2886: aload #72
    //   2888: astore #73
    //   2890: aload #73
    //   2892: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2895: invokevirtual m_5776_ : ()Z
    //   2898: ifne -> 3004
    //   2901: aload #73
    //   2903: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2906: ifnull -> 3004
    //   2909: aload #73
    //   2911: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2914: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2917: new net/minecraft/commands/CommandSourceStack
    //   2920: dup
    //   2921: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2924: aload #73
    //   2926: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2929: aload #73
    //   2931: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2934: aload #73
    //   2936: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2939: instanceof net/minecraft/server/level/ServerLevel
    //   2942: ifeq -> 2956
    //   2945: aload #73
    //   2947: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2950: checkcast net/minecraft/server/level/ServerLevel
    //   2953: goto -> 2957
    //   2956: aconst_null
    //   2957: iconst_4
    //   2958: aload #73
    //   2960: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2963: invokeinterface getString : ()Ljava/lang/String;
    //   2968: aload #73
    //   2970: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2973: aload #73
    //   2975: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2978: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2981: aload #73
    //   2983: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2986: ldc_w 'jujutsu.message.higuruma2'
    //   2989: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2992: invokevirtual getString : ()Ljava/lang/String;
    //   2995: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   3000: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   3003: pop
    //   3004: goto -> 4199
    //   3007: aload #7
    //   3009: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3012: ldc_w 'cnt1'
    //   3015: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3018: ldc2_w 3.0
    //   3021: dcmpl
    //   3022: ifne -> 3146
    //   3025: aload #72
    //   3027: astore #73
    //   3029: aload #73
    //   3031: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3034: invokevirtual m_5776_ : ()Z
    //   3037: ifne -> 3143
    //   3040: aload #73
    //   3042: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3045: ifnull -> 3143
    //   3048: aload #73
    //   3050: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3053: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   3056: new net/minecraft/commands/CommandSourceStack
    //   3059: dup
    //   3060: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   3063: aload #73
    //   3065: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3068: aload #73
    //   3070: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   3073: aload #73
    //   3075: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3078: instanceof net/minecraft/server/level/ServerLevel
    //   3081: ifeq -> 3095
    //   3084: aload #73
    //   3086: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3089: checkcast net/minecraft/server/level/ServerLevel
    //   3092: goto -> 3096
    //   3095: aconst_null
    //   3096: iconst_4
    //   3097: aload #73
    //   3099: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   3102: invokeinterface getString : ()Ljava/lang/String;
    //   3107: aload #73
    //   3109: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   3112: aload #73
    //   3114: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3117: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3120: aload #73
    //   3122: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   3125: ldc_w 'jujutsu.message.higuruma3'
    //   3128: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   3131: invokevirtual getString : ()Ljava/lang/String;
    //   3134: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   3139: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   3142: pop
    //   3143: goto -> 4199
    //   3146: aload #7
    //   3148: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3151: ldc_w 'cnt1'
    //   3154: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3157: ldc2_w 5.0
    //   3160: dcmpl
    //   3161: iflt -> 4199
    //   3164: aload #7
    //   3166: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3169: ldc_w 'cnt2'
    //   3172: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3175: dconst_0
    //   3176: dcmpl
    //   3177: iflt -> 4199
    //   3180: iload #15
    //   3182: ifeq -> 4199
    //   3185: iload #16
    //   3187: ifeq -> 4199
    //   3190: aload #7
    //   3192: aload #72
    //   3194: if_acmpeq -> 4199
    //   3197: aload #7
    //   3199: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3202: ldc_w 'cnt2'
    //   3205: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3208: dconst_0
    //   3209: dcmpl
    //   3210: ifeq -> 3231
    //   3213: aload #7
    //   3215: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3218: ldc_w 'cnt2'
    //   3221: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3224: ldc2_w 2.0
    //   3227: dcmpl
    //   3228: ifne -> 4089
    //   3231: iconst_0
    //   3232: istore #12
    //   3234: iload #12
    //   3236: ifne -> 3843
    //   3239: new java/util/concurrent/atomic/AtomicReference
    //   3242: dup
    //   3243: invokespecial <init> : ()V
    //   3246: astore #73
    //   3248: aload #72
    //   3250: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
    //   3253: aconst_null
    //   3254: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   3257: aload #73
    //   3259: dup
    //   3260: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
    //   3263: pop
    //   3264: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   3269: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   3272: aload #73
    //   3274: invokevirtual get : ()Ljava/lang/Object;
    //   3277: ifnull -> 3843
    //   3280: iconst_0
    //   3281: istore #74
    //   3283: iload #74
    //   3285: aload #73
    //   3287: invokevirtual get : ()Ljava/lang/Object;
    //   3290: checkcast net/minecraftforge/items/IItemHandler
    //   3293: invokeinterface getSlots : ()I
    //   3298: if_icmpge -> 3843
    //   3301: aload #73
    //   3303: invokevirtual get : ()Ljava/lang/Object;
    //   3306: checkcast net/minecraftforge/items/IItemHandler
    //   3309: iload #74
    //   3311: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
    //   3316: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3319: astore #75
    //   3321: aload #75
    //   3323: new net/minecraft/resources/ResourceLocation
    //   3326: dup
    //   3327: ldc_w 'forge:cursed_tool'
    //   3330: invokespecial <init> : (Ljava/lang/String;)V
    //   3333: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   3336: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   3339: ifne -> 3361
    //   3342: aload #75
    //   3344: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3347: ldc_w 'CursePower'
    //   3350: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3353: dconst_0
    //   3354: dcmpl
    //   3355: ifne -> 3361
    //   3358: goto -> 3837
    //   3361: aload #75
    //   3363: new net/minecraft/resources/ResourceLocation
    //   3366: dup
    //   3367: ldc_w 'forge:whip'
    //   3370: invokespecial <init> : (Ljava/lang/String;)V
    //   3373: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   3376: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   3379: ifne -> 3533
    //   3382: aload #75
    //   3384: new net/minecraft/resources/ResourceLocation
    //   3387: dup
    //   3388: ldc_w 'forge:sword'
    //   3391: invokespecial <init> : (Ljava/lang/String;)V
    //   3394: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   3397: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   3400: ifne -> 3533
    //   3403: aload #75
    //   3405: new net/minecraft/resources/ResourceLocation
    //   3408: dup
    //   3409: ldc_w 'forge:spear'
    //   3412: invokespecial <init> : (Ljava/lang/String;)V
    //   3415: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   3418: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   3421: ifne -> 3533
    //   3424: aload #75
    //   3426: new net/minecraft/resources/ResourceLocation
    //   3429: dup
    //   3430: ldc_w 'forge:rifle'
    //   3433: invokespecial <init> : (Ljava/lang/String;)V
    //   3436: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   3439: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   3442: ifne -> 3533
    //   3445: aload #75
    //   3447: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3450: instanceof net/minecraft/world/item/SwordItem
    //   3453: ifne -> 3533
    //   3456: aload #75
    //   3458: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3461: instanceof net/minecraft/world/item/AxeItem
    //   3464: ifne -> 3533
    //   3467: aload #75
    //   3469: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3472: instanceof net/minecraft/world/item/PickaxeItem
    //   3475: ifne -> 3533
    //   3478: aload #75
    //   3480: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3483: instanceof net/minecraft/world/item/ShovelItem
    //   3486: ifne -> 3533
    //   3489: aload #75
    //   3491: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3494: instanceof net/minecraft/world/item/TridentItem
    //   3497: ifne -> 3533
    //   3500: aload #75
    //   3502: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3505: instanceof net/minecraft/world/item/HoeItem
    //   3508: ifne -> 3533
    //   3511: aload #75
    //   3513: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3516: instanceof net/minecraft/world/item/BowItem
    //   3519: ifne -> 3533
    //   3522: aload #75
    //   3524: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3527: instanceof net/minecraft/world/item/CrossbowItem
    //   3530: ifeq -> 3837
    //   3533: iconst_1
    //   3534: istore #12
    //   3536: aload #72
    //   3538: instanceof net/minecraft/world/entity/player/Player
    //   3541: ifeq -> 3787
    //   3544: new net/minecraft/world/item/ItemStack
    //   3547: dup
    //   3548: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.CONFISCATION : Lnet/minecraftforge/registries/RegistryObject;
    //   3551: invokevirtual get : ()Ljava/lang/Object;
    //   3554: checkcast net/minecraft/world/level/ItemLike
    //   3557: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   3560: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3563: astore #10
    //   3565: aload #75
    //   3567: invokevirtual m_41783_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3570: astore #76
    //   3572: aload #76
    //   3574: ifnull -> 3587
    //   3577: aload #10
    //   3579: aload #76
    //   3581: invokevirtual m_6426_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3584: invokevirtual m_41751_ : (Lnet/minecraft/nbt/CompoundTag;)V
    //   3587: aload #10
    //   3589: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3592: ldc_w 'confiscation_item'
    //   3595: getstatic net/minecraftforge/registries/ForgeRegistries.ITEMS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3598: aload #75
    //   3600: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3603: invokeinterface getKey : (Ljava/lang/Object;)Lnet/minecraft/resources/ResourceLocation;
    //   3608: invokevirtual toString : ()Ljava/lang/String;
    //   3611: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   3614: aload #10
    //   3616: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3619: ldc_w 'CursePower_'
    //   3622: aload #75
    //   3624: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3627: ldc_w 'CursePower'
    //   3630: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3633: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3636: aload #10
    //   3638: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3641: ldc_w 'Power_'
    //   3644: aload #75
    //   3646: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3649: ldc_w 'Power'
    //   3652: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3655: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3658: aload #10
    //   3660: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3663: ldc_w 'Reach_'
    //   3666: aload #75
    //   3668: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3671: ldc_w 'Reach'
    //   3674: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3677: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3680: aload #10
    //   3682: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3685: ldc_w 'Range_'
    //   3688: aload #75
    //   3690: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3693: ldc_w 'Range'
    //   3696: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3699: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3702: aload #10
    //   3704: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3707: ldc_w 'Knockback_'
    //   3710: aload #75
    //   3712: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3715: ldc_w 'Knockback'
    //   3718: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3721: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3724: aload #10
    //   3726: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3729: ldc_w 'CursePower'
    //   3732: dconst_0
    //   3733: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3736: aload #10
    //   3738: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3741: ldc_w 'Power'
    //   3744: dconst_0
    //   3745: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3748: aload #10
    //   3750: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3753: ldc_w 'Reach'
    //   3756: dconst_0
    //   3757: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3760: aload #10
    //   3762: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3765: ldc_w 'Range'
    //   3768: dconst_0
    //   3769: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3772: aload #10
    //   3774: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3777: ldc_w 'Knockback'
    //   3780: dconst_0
    //   3781: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3784: goto -> 3795
    //   3787: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3790: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3793: astore #10
    //   3795: iload #74
    //   3797: istore #76
    //   3799: aload #10
    //   3801: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3804: astore #77
    //   3806: aload #77
    //   3808: aload #75
    //   3810: invokevirtual m_41613_ : ()I
    //   3813: invokevirtual m_41764_ : (I)V
    //   3816: aload #72
    //   3818: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
    //   3821: aconst_null
    //   3822: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   3825: iload #76
    //   3827: aload #77
    //   3829: <illegal opcode> accept : (ILnet/minecraft/world/item/ItemStack;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   3834: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   3837: iinc #74, 1
    //   3840: goto -> 3283
    //   3843: aload #72
    //   3845: instanceof net/minecraft/world/entity/player/Player
    //   3848: ifeq -> 3878
    //   3851: aload #72
    //   3853: checkcast net/minecraft/world/entity/player/Player
    //   3856: astore #73
    //   3858: aload #73
    //   3860: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   3863: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.CONFISCATION : Lnet/minecraftforge/registries/RegistryObject;
    //   3866: invokevirtual get : ()Ljava/lang/Object;
    //   3869: checkcast net/minecraft/world/item/Item
    //   3872: sipush #900
    //   3875: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   3878: iload #12
    //   3880: ifne -> 4089
    //   3883: aload #72
    //   3885: instanceof net/minecraft/world/entity/LivingEntity
    //   3888: ifeq -> 3937
    //   3891: aload #72
    //   3893: checkcast net/minecraft/world/entity/LivingEntity
    //   3896: astore #73
    //   3898: aload #73
    //   3900: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3903: invokevirtual m_5776_ : ()Z
    //   3906: ifne -> 3937
    //   3909: aload #73
    //   3911: new net/minecraft/world/effect/MobEffectInstance
    //   3914: dup
    //   3915: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   3918: invokevirtual get : ()Ljava/lang/Object;
    //   3921: checkcast net/minecraft/world/effect/MobEffect
    //   3924: sipush #900
    //   3927: iconst_0
    //   3928: iconst_0
    //   3929: iconst_0
    //   3930: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   3933: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   3936: pop
    //   3937: aload #72
    //   3939: instanceof net/minecraft/world/entity/LivingEntity
    //   3942: ifeq -> 3991
    //   3945: aload #72
    //   3947: checkcast net/minecraft/world/entity/LivingEntity
    //   3950: astore #73
    //   3952: aload #73
    //   3954: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3957: invokevirtual m_5776_ : ()Z
    //   3960: ifne -> 3991
    //   3963: aload #73
    //   3965: new net/minecraft/world/effect/MobEffectInstance
    //   3968: dup
    //   3969: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   3972: invokevirtual get : ()Ljava/lang/Object;
    //   3975: checkcast net/minecraft/world/effect/MobEffect
    //   3978: sipush #900
    //   3981: iconst_0
    //   3982: iconst_0
    //   3983: iconst_0
    //   3984: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   3987: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   3990: pop
    //   3991: aload #72
    //   3993: instanceof net/minecraft/world/entity/LivingEntity
    //   3996: ifeq -> 4089
    //   3999: aload #72
    //   4001: checkcast net/minecraft/world/entity/LivingEntity
    //   4004: astore #73
    //   4006: aload #73
    //   4008: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4011: invokevirtual m_5776_ : ()Z
    //   4014: ifne -> 4089
    //   4017: aload #73
    //   4019: new net/minecraft/world/effect/MobEffectInstance
    //   4022: dup
    //   4023: getstatic net/minecraft/world/effect/MobEffects.f_19613_ : Lnet/minecraft/world/effect/MobEffect;
    //   4026: sipush #900
    //   4029: ldc2_w 2.0
    //   4032: aload #72
    //   4034: instanceof net/minecraft/world/entity/LivingEntity
    //   4037: ifeq -> 4072
    //   4040: aload #72
    //   4042: checkcast net/minecraft/world/entity/LivingEntity
    //   4045: astore #74
    //   4047: aload #74
    //   4049: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   4052: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4055: ifeq -> 4072
    //   4058: aload #74
    //   4060: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   4063: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   4066: invokevirtual m_19564_ : ()I
    //   4069: goto -> 4073
    //   4072: iconst_0
    //   4073: i2d
    //   4074: ldc2_w 0.2
    //   4077: dmul
    //   4078: dadd
    //   4079: d2i
    //   4080: iconst_0
    //   4081: iconst_0
    //   4082: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   4085: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   4088: pop
    //   4089: aload #7
    //   4091: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4094: ldc_w 'cnt2'
    //   4097: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4100: dconst_1
    //   4101: dcmpl
    //   4102: ifeq -> 4123
    //   4105: aload #7
    //   4107: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4110: ldc_w 'cnt2'
    //   4113: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4116: ldc2_w 2.0
    //   4119: dcmpl
    //   4120: ifne -> 4199
    //   4123: dconst_0
    //   4124: dstore #38
    //   4126: iconst_0
    //   4127: istore #73
    //   4129: iload #73
    //   4131: sipush #200
    //   4134: if_icmpge -> 4199
    //   4137: dload #38
    //   4139: dconst_1
    //   4140: dadd
    //   4141: dstore #38
    //   4143: aload #11
    //   4145: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   4148: dload #38
    //   4150: invokestatic round : (D)J
    //   4153: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   4158: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   4161: invokevirtual isEmpty : ()Z
    //   4164: ifeq -> 4193
    //   4167: aload #11
    //   4169: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   4172: dload #38
    //   4174: invokestatic round : (D)J
    //   4177: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   4182: aload #72
    //   4184: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   4187: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   4190: goto -> 4199
    //   4193: iinc #73, 1
    //   4196: goto -> 4129
    //   4199: aload #7
    //   4201: aload #72
    //   4203: if_acmpeq -> 4273
    //   4206: iload #15
    //   4208: ifeq -> 5208
    //   4211: iload #16
    //   4213: ifne -> 4273
    //   4216: aload #7
    //   4218: instanceof net/minecraft/world/entity/LivingEntity
    //   4221: ifeq -> 4268
    //   4224: aload #7
    //   4226: checkcast net/minecraft/world/entity/LivingEntity
    //   4229: astore #73
    //   4231: aload #73
    //   4233: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   4236: invokevirtual get : ()Ljava/lang/Object;
    //   4239: checkcast net/minecraft/world/effect/MobEffect
    //   4242: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4245: ifeq -> 4268
    //   4248: aload #73
    //   4250: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   4253: invokevirtual get : ()Ljava/lang/Object;
    //   4256: checkcast net/minecraft/world/effect/MobEffect
    //   4259: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   4262: invokevirtual m_19564_ : ()I
    //   4265: goto -> 4269
    //   4268: iconst_0
    //   4269: iconst_1
    //   4270: if_icmplt -> 5208
    //   4273: aload #7
    //   4275: aload #72
    //   4277: if_acmpeq -> 4421
    //   4280: aload #67
    //   4282: instanceof net/minecraft/world/entity/LivingEntity
    //   4285: ifeq -> 4301
    //   4288: aload #67
    //   4290: aload #72
    //   4292: if_acmpne -> 4421
    //   4295: iconst_1
    //   4296: istore #17
    //   4298: goto -> 4421
    //   4301: aload_0
    //   4302: aload #72
    //   4304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4307: ldc_w 'OWNER_UUID'
    //   4310: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   4313: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   4316: instanceof net/minecraft/world/entity/LivingEntity
    //   4319: ifne -> 4421
    //   4322: dload #62
    //   4324: aload #72
    //   4326: instanceof net/minecraft/world/entity/LivingEntity
    //   4329: ifeq -> 4364
    //   4332: aload #72
    //   4334: checkcast net/minecraft/world/entity/LivingEntity
    //   4337: astore #74
    //   4339: aload #74
    //   4341: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   4344: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4347: ifeq -> 4364
    //   4350: aload #74
    //   4352: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   4355: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   4358: invokevirtual m_19564_ : ()I
    //   4361: goto -> 4365
    //   4364: iconst_0
    //   4365: i2d
    //   4366: dcmpg
    //   4367: ifge -> 4421
    //   4370: aload #72
    //   4372: instanceof net/minecraft/world/entity/LivingEntity
    //   4375: ifeq -> 4411
    //   4378: aload #72
    //   4380: checkcast net/minecraft/world/entity/LivingEntity
    //   4383: astore #75
    //   4385: aload #75
    //   4387: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   4390: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4393: ifeq -> 4411
    //   4396: aload #75
    //   4398: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   4401: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   4404: invokevirtual m_19564_ : ()I
    //   4407: i2d
    //   4408: goto -> 4412
    //   4411: dconst_0
    //   4412: dstore #62
    //   4414: aload #72
    //   4416: astore #67
    //   4418: iconst_1
    //   4419: istore #17
    //   4421: dload #44
    //   4423: dconst_1
    //   4424: dadd
    //   4425: dstore #44
    //   4427: aload #72
    //   4429: instanceof net/minecraft/world/entity/LivingEntity
    //   4432: ifeq -> 4479
    //   4435: aload #72
    //   4437: checkcast net/minecraft/world/entity/LivingEntity
    //   4440: astore #74
    //   4442: aload #74
    //   4444: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   4447: invokevirtual get : ()Ljava/lang/Object;
    //   4450: checkcast net/minecraft/world/effect/MobEffect
    //   4453: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4456: ifeq -> 4479
    //   4459: aload #74
    //   4461: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   4464: invokevirtual get : ()Ljava/lang/Object;
    //   4467: checkcast net/minecraft/world/effect/MobEffect
    //   4470: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   4473: invokevirtual m_19564_ : ()I
    //   4476: goto -> 4480
    //   4479: iconst_0
    //   4480: iconst_1
    //   4481: if_icmpge -> 4490
    //   4484: dload #38
    //   4486: dconst_1
    //   4487: dadd
    //   4488: dstore #38
    //   4490: dload #60
    //   4492: ldc2_w 2719.0
    //   4495: dcmpl
    //   4496: ifne -> 4502
    //   4499: goto -> 2410
    //   4502: dload #34
    //   4504: ldc2_w 60.0
    //   4507: drem
    //   4508: ldc2_w 50.0
    //   4511: dcmpl
    //   4512: ifeq -> 4518
    //   4515: goto -> 2410
    //   4518: aload #72
    //   4520: instanceof net/minecraft/world/entity/player/Player
    //   4523: ifeq -> 4561
    //   4526: aload #72
    //   4528: instanceof net/minecraft/world/entity/LivingEntity
    //   4531: ifeq -> 2410
    //   4534: aload #72
    //   4536: checkcast net/minecraft/world/entity/LivingEntity
    //   4539: astore #74
    //   4541: aload #74
    //   4543: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   4546: invokevirtual get : ()Ljava/lang/Object;
    //   4549: checkcast net/minecraft/world/effect/MobEffect
    //   4552: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4555: ifne -> 4561
    //   4558: goto -> 2410
    //   4561: aload #72
    //   4563: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4566: ldc_w 'CursedSpirit'
    //   4569: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   4572: ifeq -> 4640
    //   4575: aload #72
    //   4577: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade22Entity
    //   4580: ifne -> 4640
    //   4583: aload #72
    //   4585: instanceof net/mcreator/jujutsucraft/entity/RozetsuEntity
    //   4588: ifne -> 4640
    //   4591: aload #72
    //   4593: instanceof net/minecraft/world/entity/LivingEntity
    //   4596: ifeq -> 4631
    //   4599: aload #72
    //   4601: checkcast net/minecraft/world/entity/LivingEntity
    //   4604: astore #74
    //   4606: aload #74
    //   4608: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   4611: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4614: ifeq -> 4631
    //   4617: aload #74
    //   4619: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   4622: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   4625: invokevirtual m_19564_ : ()I
    //   4628: goto -> 4632
    //   4631: iconst_0
    //   4632: bipush #13
    //   4634: if_icmpge -> 4640
    //   4637: goto -> 2410
    //   4640: aload #72
    //   4642: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4645: ldc_w 'JUDGE_ENTITY'
    //   4648: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   4651: invokevirtual isEmpty : ()Z
    //   4654: ifne -> 5208
    //   4657: aload_0
    //   4658: aload #72
    //   4660: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4663: ldc_w 'JUDGE_ENTITY'
    //   4666: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   4669: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   4672: aload #7
    //   4674: if_acmpne -> 5208
    //   4677: aload #72
    //   4679: instanceof net/minecraft/world/entity/LivingEntity
    //   4682: ifeq -> 4709
    //   4685: aload #72
    //   4687: checkcast net/minecraft/world/entity/LivingEntity
    //   4690: astore #74
    //   4692: aload #74
    //   4694: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   4697: invokevirtual get : ()Ljava/lang/Object;
    //   4700: checkcast net/minecraft/world/effect/MobEffect
    //   4703: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4706: ifne -> 4751
    //   4709: aload #7
    //   4711: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4714: ldc_w 'x_power'
    //   4717: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4720: ldc2_w 100.0
    //   4723: dcmpl
    //   4724: ifle -> 4861
    //   4727: aload #72
    //   4729: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiEntity
    //   4732: ifne -> 4751
    //   4735: aload #72
    //   4737: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiShibuyaEntity
    //   4740: ifne -> 4751
    //   4743: aload #72
    //   4745: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiShinjukuEntity
    //   4748: ifeq -> 4861
    //   4751: aload #72
    //   4753: astore #75
    //   4755: aload #75
    //   4757: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4760: invokevirtual m_5776_ : ()Z
    //   4763: ifne -> 4858
    //   4766: aload #75
    //   4768: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4771: ifnull -> 4858
    //   4774: aload #75
    //   4776: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4779: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   4782: new net/minecraft/commands/CommandSourceStack
    //   4785: dup
    //   4786: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   4789: aload #75
    //   4791: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   4794: aload #75
    //   4796: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   4799: aload #75
    //   4801: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4804: instanceof net/minecraft/server/level/ServerLevel
    //   4807: ifeq -> 4821
    //   4810: aload #75
    //   4812: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4815: checkcast net/minecraft/server/level/ServerLevel
    //   4818: goto -> 4822
    //   4821: aconst_null
    //   4822: iconst_4
    //   4823: aload #75
    //   4825: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   4828: invokeinterface getString : ()Ljava/lang/String;
    //   4833: aload #75
    //   4835: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   4838: aload #75
    //   4840: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4843: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4846: aload #75
    //   4848: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   4851: ldc_w 'judgeman_answer plea_confess'
    //   4854: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   4857: pop
    //   4858: goto -> 2410
    //   4861: invokestatic random : ()D
    //   4864: ldc2_w 0.75
    //   4867: dcmpg
    //   4868: ifge -> 4981
    //   4871: aload #72
    //   4873: astore #74
    //   4875: aload #74
    //   4877: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4880: invokevirtual m_5776_ : ()Z
    //   4883: ifne -> 4978
    //   4886: aload #74
    //   4888: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4891: ifnull -> 4978
    //   4894: aload #74
    //   4896: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4899: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   4902: new net/minecraft/commands/CommandSourceStack
    //   4905: dup
    //   4906: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   4909: aload #74
    //   4911: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   4914: aload #74
    //   4916: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   4919: aload #74
    //   4921: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4924: instanceof net/minecraft/server/level/ServerLevel
    //   4927: ifeq -> 4941
    //   4930: aload #74
    //   4932: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4935: checkcast net/minecraft/server/level/ServerLevel
    //   4938: goto -> 4942
    //   4941: aconst_null
    //   4942: iconst_4
    //   4943: aload #74
    //   4945: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   4948: invokeinterface getString : ()Ljava/lang/String;
    //   4953: aload #74
    //   4955: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   4958: aload #74
    //   4960: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4963: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4966: aload #74
    //   4968: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   4971: ldc_w 'judgeman_answer plea_deny'
    //   4974: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   4977: pop
    //   4978: goto -> 5208
    //   4981: invokestatic random : ()D
    //   4984: ldc2_w 0.5
    //   4987: dcmpg
    //   4988: ifge -> 5101
    //   4991: aload #72
    //   4993: astore #74
    //   4995: aload #74
    //   4997: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   5000: invokevirtual m_5776_ : ()Z
    //   5003: ifne -> 5098
    //   5006: aload #74
    //   5008: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   5011: ifnull -> 5098
    //   5014: aload #74
    //   5016: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   5019: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   5022: new net/minecraft/commands/CommandSourceStack
    //   5025: dup
    //   5026: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   5029: aload #74
    //   5031: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   5034: aload #74
    //   5036: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   5039: aload #74
    //   5041: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   5044: instanceof net/minecraft/server/level/ServerLevel
    //   5047: ifeq -> 5061
    //   5050: aload #74
    //   5052: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   5055: checkcast net/minecraft/server/level/ServerLevel
    //   5058: goto -> 5062
    //   5061: aconst_null
    //   5062: iconst_4
    //   5063: aload #74
    //   5065: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   5068: invokeinterface getString : ()Ljava/lang/String;
    //   5073: aload #74
    //   5075: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   5078: aload #74
    //   5080: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   5083: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   5086: aload #74
    //   5088: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   5091: ldc_w 'judgeman_answer plea_silent'
    //   5094: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   5097: pop
    //   5098: goto -> 5208
    //   5101: aload #72
    //   5103: astore #74
    //   5105: aload #74
    //   5107: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   5110: invokevirtual m_5776_ : ()Z
    //   5113: ifne -> 5208
    //   5116: aload #74
    //   5118: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   5121: ifnull -> 5208
    //   5124: aload #74
    //   5126: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   5129: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   5132: new net/minecraft/commands/CommandSourceStack
    //   5135: dup
    //   5136: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   5139: aload #74
    //   5141: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   5144: aload #74
    //   5146: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   5149: aload #74
    //   5151: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   5154: instanceof net/minecraft/server/level/ServerLevel
    //   5157: ifeq -> 5171
    //   5160: aload #74
    //   5162: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   5165: checkcast net/minecraft/server/level/ServerLevel
    //   5168: goto -> 5172
    //   5171: aconst_null
    //   5172: iconst_4
    //   5173: aload #74
    //   5175: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   5178: invokeinterface getString : ()Ljava/lang/String;
    //   5183: aload #74
    //   5185: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   5188: aload #74
    //   5190: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   5193: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   5196: aload #74
    //   5198: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   5201: ldc_w 'judgeman_answer plea_confess'
    //   5204: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   5207: pop
    //   5208: goto -> 2410
    //   5211: iload #14
    //   5213: ifeq -> 6437
    //   5216: aload #7
    //   5218: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5221: ldc_w 'cnt1'
    //   5224: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5227: dconst_1
    //   5228: dcmpl
    //   5229: ifne -> 5283
    //   5232: aload #7
    //   5234: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5237: ldc_w 'cnt2'
    //   5240: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5243: ldc2_w -1.0
    //   5246: dcmpl
    //   5247: ifeq -> 5266
    //   5250: aload #7
    //   5252: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5255: ldc_w 'cnt2'
    //   5258: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5261: dconst_1
    //   5262: dcmpl
    //   5263: ifne -> 6437
    //   5266: aload #7
    //   5268: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5271: ldc_w 'cnt1'
    //   5274: ldc2_w 3.0
    //   5277: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   5280: goto -> 6437
    //   5283: aload #7
    //   5285: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5288: ldc_w 'cnt1'
    //   5291: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5294: ldc2_w 2.0
    //   5297: dcmpl
    //   5298: ifne -> 5334
    //   5301: aload #7
    //   5303: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5306: ldc_w 'cnt2'
    //   5309: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5312: dconst_0
    //   5313: dcmpl
    //   5314: ifne -> 6437
    //   5317: aload #7
    //   5319: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5322: ldc_w 'cnt1'
    //   5325: ldc2_w 3.0
    //   5328: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   5331: goto -> 6437
    //   5334: aload #7
    //   5336: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5339: ldc_w 'cnt1'
    //   5342: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5345: ldc2_w 3.0
    //   5348: dcmpl
    //   5349: ifne -> 5369
    //   5352: aload #7
    //   5354: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5357: ldc_w 'cnt1'
    //   5360: ldc2_w 3.0
    //   5363: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   5366: goto -> 6437
    //   5369: aload #7
    //   5371: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5374: ldc_w 'cnt1'
    //   5377: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5380: ldc2_w 5.0
    //   5383: dcmpl
    //   5384: iflt -> 6437
    //   5387: aload #7
    //   5389: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5392: ldc_w 'cnt2'
    //   5395: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5398: dconst_1
    //   5399: dcmpl
    //   5400: ifeq -> 5421
    //   5403: aload #7
    //   5405: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5408: ldc_w 'cnt2'
    //   5411: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5414: ldc2_w 2.0
    //   5417: dcmpl
    //   5418: ifne -> 6361
    //   5421: aload #11
    //   5423: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   5426: ldc_w 'OWNER_UUID'
    //   5429: aload #7
    //   5431: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   5434: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   5437: aload #7
    //   5439: instanceof net/minecraft/world/entity/player/Player
    //   5442: ifne -> 5509
    //   5445: aload #7
    //   5447: instanceof net/minecraft/world/entity/LivingEntity
    //   5450: ifeq -> 5506
    //   5453: aload #7
    //   5455: checkcast net/minecraft/world/entity/LivingEntity
    //   5458: astore #69
    //   5460: aload #11
    //   5462: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   5465: astore #70
    //   5467: aload #70
    //   5469: iconst_1
    //   5470: invokevirtual m_41764_ : (I)V
    //   5473: aload #69
    //   5475: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   5478: aload #70
    //   5480: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   5483: aload #69
    //   5485: instanceof net/minecraft/world/entity/player/Player
    //   5488: ifeq -> 5506
    //   5491: aload #69
    //   5493: checkcast net/minecraft/world/entity/player/Player
    //   5496: astore #71
    //   5498: aload #71
    //   5500: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   5503: invokevirtual m_6596_ : ()V
    //   5506: goto -> 5996
    //   5509: aload #7
    //   5511: instanceof net/minecraft/world/entity/LivingEntity
    //   5514: ifeq -> 5532
    //   5517: aload #7
    //   5519: checkcast net/minecraft/world/entity/LivingEntity
    //   5522: astore #69
    //   5524: aload #69
    //   5526: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   5529: goto -> 5535
    //   5532: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   5535: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   5538: astore #8
    //   5540: aload #7
    //   5542: instanceof net/minecraft/world/entity/LivingEntity
    //   5545: ifeq -> 5563
    //   5548: aload #7
    //   5550: checkcast net/minecraft/world/entity/LivingEntity
    //   5553: astore #69
    //   5555: aload #69
    //   5557: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   5560: goto -> 5566
    //   5563: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   5566: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   5569: astore #9
    //   5571: aload #8
    //   5573: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   5576: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL : Lnet/minecraftforge/registries/RegistryObject;
    //   5579: invokevirtual get : ()Ljava/lang/Object;
    //   5582: if_acmpeq -> 5627
    //   5585: aload #8
    //   5587: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   5590: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL_LONG : Lnet/minecraftforge/registries/RegistryObject;
    //   5593: invokevirtual get : ()Ljava/lang/Object;
    //   5596: if_acmpeq -> 5627
    //   5599: aload #8
    //   5601: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   5604: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL_BIG : Lnet/minecraftforge/registries/RegistryObject;
    //   5607: invokevirtual get : ()Ljava/lang/Object;
    //   5610: if_acmpeq -> 5627
    //   5613: aload #8
    //   5615: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   5618: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.EXECUTIONERS_SWORD : Lnet/minecraftforge/registries/RegistryObject;
    //   5621: invokevirtual get : ()Ljava/lang/Object;
    //   5624: if_acmpne -> 5691
    //   5627: aload #7
    //   5629: instanceof net/minecraft/world/entity/LivingEntity
    //   5632: ifeq -> 5688
    //   5635: aload #7
    //   5637: checkcast net/minecraft/world/entity/LivingEntity
    //   5640: astore #69
    //   5642: aload #11
    //   5644: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   5647: astore #70
    //   5649: aload #70
    //   5651: iconst_1
    //   5652: invokevirtual m_41764_ : (I)V
    //   5655: aload #69
    //   5657: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   5660: aload #70
    //   5662: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   5665: aload #69
    //   5667: instanceof net/minecraft/world/entity/player/Player
    //   5670: ifeq -> 5688
    //   5673: aload #69
    //   5675: checkcast net/minecraft/world/entity/player/Player
    //   5678: astore #71
    //   5680: aload #71
    //   5682: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   5685: invokevirtual m_6596_ : ()V
    //   5688: goto -> 5996
    //   5691: aload #9
    //   5693: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   5696: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL : Lnet/minecraftforge/registries/RegistryObject;
    //   5699: invokevirtual get : ()Ljava/lang/Object;
    //   5702: if_acmpeq -> 5747
    //   5705: aload #9
    //   5707: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   5710: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL_LONG : Lnet/minecraftforge/registries/RegistryObject;
    //   5713: invokevirtual get : ()Ljava/lang/Object;
    //   5716: if_acmpeq -> 5747
    //   5719: aload #9
    //   5721: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   5724: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL_BIG : Lnet/minecraftforge/registries/RegistryObject;
    //   5727: invokevirtual get : ()Ljava/lang/Object;
    //   5730: if_acmpeq -> 5747
    //   5733: aload #9
    //   5735: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   5738: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.EXECUTIONERS_SWORD : Lnet/minecraftforge/registries/RegistryObject;
    //   5741: invokevirtual get : ()Ljava/lang/Object;
    //   5744: if_acmpne -> 5811
    //   5747: aload #7
    //   5749: instanceof net/minecraft/world/entity/LivingEntity
    //   5752: ifeq -> 5808
    //   5755: aload #7
    //   5757: checkcast net/minecraft/world/entity/LivingEntity
    //   5760: astore #69
    //   5762: aload #11
    //   5764: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   5767: astore #70
    //   5769: aload #70
    //   5771: iconst_1
    //   5772: invokevirtual m_41764_ : (I)V
    //   5775: aload #69
    //   5777: getstatic net/minecraft/world/InteractionHand.OFF_HAND : Lnet/minecraft/world/InteractionHand;
    //   5780: aload #70
    //   5782: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   5785: aload #69
    //   5787: instanceof net/minecraft/world/entity/player/Player
    //   5790: ifeq -> 5808
    //   5793: aload #69
    //   5795: checkcast net/minecraft/world/entity/player/Player
    //   5798: astore #71
    //   5800: aload #71
    //   5802: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   5805: invokevirtual m_6596_ : ()V
    //   5808: goto -> 5996
    //   5811: new java/util/concurrent/atomic/AtomicReference
    //   5814: dup
    //   5815: invokespecial <init> : ()V
    //   5818: astore #69
    //   5820: aload #7
    //   5822: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
    //   5825: aconst_null
    //   5826: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   5829: aload #69
    //   5831: dup
    //   5832: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
    //   5835: pop
    //   5836: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   5841: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   5844: aload #69
    //   5846: invokevirtual get : ()Ljava/lang/Object;
    //   5849: ifnull -> 5996
    //   5852: iconst_0
    //   5853: istore #70
    //   5855: iload #70
    //   5857: aload #69
    //   5859: invokevirtual get : ()Ljava/lang/Object;
    //   5862: checkcast net/minecraftforge/items/IItemHandler
    //   5865: invokeinterface getSlots : ()I
    //   5870: if_icmpge -> 5996
    //   5873: aload #69
    //   5875: invokevirtual get : ()Ljava/lang/Object;
    //   5878: checkcast net/minecraftforge/items/IItemHandler
    //   5881: iload #70
    //   5883: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
    //   5888: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   5891: astore #71
    //   5893: aload #71
    //   5895: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   5898: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL : Lnet/minecraftforge/registries/RegistryObject;
    //   5901: invokevirtual get : ()Ljava/lang/Object;
    //   5904: if_acmpeq -> 5949
    //   5907: aload #71
    //   5909: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   5912: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL_LONG : Lnet/minecraftforge/registries/RegistryObject;
    //   5915: invokevirtual get : ()Ljava/lang/Object;
    //   5918: if_acmpeq -> 5949
    //   5921: aload #71
    //   5923: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   5926: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL_BIG : Lnet/minecraftforge/registries/RegistryObject;
    //   5929: invokevirtual get : ()Ljava/lang/Object;
    //   5932: if_acmpeq -> 5949
    //   5935: aload #71
    //   5937: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   5940: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.EXECUTIONERS_SWORD : Lnet/minecraftforge/registries/RegistryObject;
    //   5943: invokevirtual get : ()Ljava/lang/Object;
    //   5946: if_acmpne -> 5990
    //   5949: iload #70
    //   5951: istore #72
    //   5953: aload #11
    //   5955: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   5958: astore #73
    //   5960: aload #73
    //   5962: iconst_1
    //   5963: invokevirtual m_41764_ : (I)V
    //   5966: aload #7
    //   5968: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
    //   5971: aconst_null
    //   5972: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   5975: iload #72
    //   5977: aload #73
    //   5979: <illegal opcode> accept : (ILnet/minecraft/world/item/ItemStack;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   5984: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   5987: goto -> 5996
    //   5990: iinc #70, 1
    //   5993: goto -> 5855
    //   5996: aload_0
    //   5997: instanceof net/minecraft/world/level/Level
    //   6000: ifeq -> 6121
    //   6003: aload_0
    //   6004: checkcast net/minecraft/world/level/Level
    //   6007: astore #69
    //   6009: aload #69
    //   6011: invokevirtual m_5776_ : ()Z
    //   6014: ifne -> 6072
    //   6017: aload #69
    //   6019: aconst_null
    //   6020: dload_1
    //   6021: dload_3
    //   6022: aload #7
    //   6024: invokevirtual m_20206_ : ()F
    //   6027: f2d
    //   6028: ldc2_w 0.5
    //   6031: dmul
    //   6032: dadd
    //   6033: dload #5
    //   6035: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   6038: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   6041: new net/minecraft/resources/ResourceLocation
    //   6044: dup
    //   6045: ldc_w 'item.totem.use'
    //   6048: invokespecial <init> : (Ljava/lang/String;)V
    //   6051: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   6056: checkcast net/minecraft/sounds/SoundEvent
    //   6059: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   6062: fconst_2
    //   6063: ldc_w 1.5
    //   6066: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   6069: goto -> 6121
    //   6072: aload #69
    //   6074: dload_1
    //   6075: dload_3
    //   6076: aload #7
    //   6078: invokevirtual m_20206_ : ()F
    //   6081: f2d
    //   6082: ldc2_w 0.5
    //   6085: dmul
    //   6086: dadd
    //   6087: dload #5
    //   6089: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   6092: new net/minecraft/resources/ResourceLocation
    //   6095: dup
    //   6096: ldc_w 'item.totem.use'
    //   6099: invokespecial <init> : (Ljava/lang/String;)V
    //   6102: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   6107: checkcast net/minecraft/sounds/SoundEvent
    //   6110: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   6113: fconst_2
    //   6114: ldc_w 1.5
    //   6117: iconst_0
    //   6118: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   6121: aload_0
    //   6122: instanceof net/minecraft/world/level/Level
    //   6125: ifeq -> 6242
    //   6128: aload_0
    //   6129: checkcast net/minecraft/world/level/Level
    //   6132: astore #69
    //   6134: aload #69
    //   6136: invokevirtual m_5776_ : ()Z
    //   6139: ifne -> 6195
    //   6142: aload #69
    //   6144: aconst_null
    //   6145: dload_1
    //   6146: dload_3
    //   6147: aload #7
    //   6149: invokevirtual m_20206_ : ()F
    //   6152: f2d
    //   6153: ldc2_w 0.5
    //   6156: dmul
    //   6157: dadd
    //   6158: dload #5
    //   6160: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   6163: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   6166: new net/minecraft/resources/ResourceLocation
    //   6169: dup
    //   6170: ldc_w 'jujutsucraft:frame_set'
    //   6173: invokespecial <init> : (Ljava/lang/String;)V
    //   6176: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   6181: checkcast net/minecraft/sounds/SoundEvent
    //   6184: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   6187: fconst_2
    //   6188: fconst_1
    //   6189: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   6192: goto -> 6242
    //   6195: aload #69
    //   6197: dload_1
    //   6198: dload_3
    //   6199: aload #7
    //   6201: invokevirtual m_20206_ : ()F
    //   6204: f2d
    //   6205: ldc2_w 0.5
    //   6208: dmul
    //   6209: dadd
    //   6210: dload #5
    //   6212: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   6215: new net/minecraft/resources/ResourceLocation
    //   6218: dup
    //   6219: ldc_w 'jujutsucraft:frame_set'
    //   6222: invokespecial <init> : (Ljava/lang/String;)V
    //   6225: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   6230: checkcast net/minecraft/sounds/SoundEvent
    //   6233: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   6236: fconst_2
    //   6237: fconst_1
    //   6238: iconst_0
    //   6239: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   6242: aload_0
    //   6243: instanceof net/minecraft/server/level/ServerLevel
    //   6246: ifeq -> 6284
    //   6249: aload_0
    //   6250: checkcast net/minecraft/server/level/ServerLevel
    //   6253: astore #69
    //   6255: aload #69
    //   6257: getstatic net/minecraft/core/particles/ParticleTypes.f_123747_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   6260: dload_1
    //   6261: dload_3
    //   6262: aload #7
    //   6264: invokevirtual m_20206_ : ()F
    //   6267: f2d
    //   6268: ldc2_w 0.5
    //   6271: dmul
    //   6272: dadd
    //   6273: dload #5
    //   6275: iconst_0
    //   6276: dconst_0
    //   6277: dconst_0
    //   6278: dconst_0
    //   6279: dconst_0
    //   6280: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   6283: pop
    //   6284: aload_0
    //   6285: instanceof net/minecraft/server/level/ServerLevel
    //   6288: ifeq -> 6328
    //   6291: aload_0
    //   6292: checkcast net/minecraft/server/level/ServerLevel
    //   6295: astore #69
    //   6297: aload #69
    //   6299: getstatic net/minecraft/core/particles/ParticleTypes.f_123810_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   6302: dload_1
    //   6303: dload_3
    //   6304: aload #7
    //   6306: invokevirtual m_20206_ : ()F
    //   6309: f2d
    //   6310: ldc2_w 0.5
    //   6313: dmul
    //   6314: dadd
    //   6315: dload #5
    //   6317: iconst_5
    //   6318: dconst_0
    //   6319: dconst_0
    //   6320: dconst_0
    //   6321: ldc2_w 0.25
    //   6324: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   6327: pop
    //   6328: aload #7
    //   6330: instanceof net/minecraft/world/entity/player/Player
    //   6333: ifeq -> 6361
    //   6336: aload #7
    //   6338: checkcast net/minecraft/world/entity/player/Player
    //   6341: astore #69
    //   6343: aload #69
    //   6345: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   6348: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.EXECUTIONERS_SWORD : Lnet/minecraftforge/registries/RegistryObject;
    //   6351: invokevirtual get : ()Ljava/lang/Object;
    //   6354: checkcast net/minecraft/world/item/Item
    //   6357: iconst_0
    //   6358: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   6361: aload #7
    //   6363: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   6366: ldc 'skill'
    //   6368: dconst_0
    //   6369: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   6372: aload #7
    //   6374: instanceof net/minecraft/world/entity/LivingEntity
    //   6377: ifeq -> 6402
    //   6380: aload #7
    //   6382: checkcast net/minecraft/world/entity/LivingEntity
    //   6385: astore #69
    //   6387: aload #69
    //   6389: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   6392: invokevirtual get : ()Ljava/lang/Object;
    //   6395: checkcast net/minecraft/world/effect/MobEffect
    //   6398: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   6401: pop
    //   6402: aload_0
    //   6403: dload_1
    //   6404: dload_3
    //   6405: dload #5
    //   6407: aload #7
    //   6409: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   6412: iconst_1
    //   6413: istore #69
    //   6415: aload #7
    //   6417: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   6420: aconst_null
    //   6421: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   6424: iload #69
    //   6426: aload #7
    //   6428: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   6433: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   6436: return
    //   6437: dload #60
    //   6439: ldc2_w 2719.0
    //   6442: dcmpl
    //   6443: ifeq -> 9113
    //   6446: dload #38
    //   6448: ldc2_w 2.0
    //   6451: dcmpl
    //   6452: ifge -> 6471
    //   6455: dload #38
    //   6457: dconst_1
    //   6458: dcmpl
    //   6459: iflt -> 8513
    //   6462: dload #44
    //   6464: ldc2_w 2.0
    //   6467: dcmpl
    //   6468: iflt -> 8513
    //   6471: dload #46
    //   6473: dload #44
    //   6475: dcmpg
    //   6476: ifge -> 8513
    //   6479: iconst_1
    //   6480: istore #13
    //   6482: aload #7
    //   6484: invokevirtual m_146908_ : ()F
    //   6487: f2d
    //   6488: dstore #48
    //   6490: aload #7
    //   6492: invokevirtual m_146909_ : ()F
    //   6495: f2d
    //   6496: dstore #50
    //   6498: aload #7
    //   6500: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   6503: ldc 'x_pos_doma'
    //   6505: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   6508: aload #7
    //   6510: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   6513: ldc 'y_pos_doma'
    //   6515: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   6518: aload #7
    //   6520: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   6523: ldc 'z_pos_doma'
    //   6525: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   6528: aload #7
    //   6530: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   6533: aload #7
    //   6535: invokevirtual m_146908_ : ()F
    //   6538: f2d
    //   6539: dstore #52
    //   6541: ldc2_w 4.0
    //   6544: dload #44
    //   6546: ldc2_w 0.3
    //   6549: dmul
    //   6550: dadd
    //   6551: dload #28
    //   6553: ldc2_w 0.5
    //   6556: dmul
    //   6557: ldc2_w 0.5
    //   6560: dmul
    //   6561: invokestatic min : (DD)D
    //   6564: dstore #58
    //   6566: aload #7
    //   6568: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   6571: ldc 'y_pos_doma'
    //   6573: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   6576: dstore #40
    //   6578: aconst_null
    //   6579: astore #64
    //   6581: new net/minecraft/world/phys/Vec3
    //   6584: dup
    //   6585: aload #7
    //   6587: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   6590: ldc 'x_pos_doma'
    //   6592: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   6595: aload #7
    //   6597: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   6600: ldc 'y_pos_doma'
    //   6602: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   6605: aload #7
    //   6607: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   6610: ldc 'z_pos_doma'
    //   6612: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   6615: invokespecial <init> : (DDD)V
    //   6618: astore #69
    //   6620: aload_0
    //   6621: ldc net/minecraft/world/entity/Entity
    //   6623: new net/minecraft/world/phys/AABB
    //   6626: dup
    //   6627: aload #69
    //   6629: aload #69
    //   6631: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   6634: dload #28
    //   6636: ldc2_w 2.0
    //   6639: ddiv
    //   6640: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   6643: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   6648: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   6653: astore #70
    //   6655: aload #70
    //   6657: invokeinterface iterator : ()Ljava/util/Iterator;
    //   6662: astore #71
    //   6664: aload #71
    //   6666: invokeinterface hasNext : ()Z
    //   6671: ifeq -> 8418
    //   6674: aload #71
    //   6676: invokeinterface next : ()Ljava/lang/Object;
    //   6681: checkcast net/minecraft/world/entity/Entity
    //   6684: astore #72
    //   6686: aload #72
    //   6688: instanceof net/mcreator/jujutsucraft/entity/EntityWitnessStandEntity
    //   6691: ifne -> 6770
    //   6694: aload #72
    //   6696: instanceof net/minecraft/world/entity/LivingEntity
    //   6699: ifeq -> 6664
    //   6702: aload #72
    //   6704: invokevirtual m_6084_ : ()Z
    //   6707: ifne -> 6713
    //   6710: goto -> 6664
    //   6713: aload #72
    //   6715: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   6718: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   6721: new net/minecraft/resources/ResourceLocation
    //   6724: dup
    //   6725: ldc_w 'forge:ranged_ammo'
    //   6728: invokespecial <init> : (Ljava/lang/String;)V
    //   6731: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   6734: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   6737: ifne -> 6664
    //   6740: aload #72
    //   6742: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   6745: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   6748: new net/minecraft/resources/ResourceLocation
    //   6751: dup
    //   6752: ldc_w 'forge:not_living'
    //   6755: invokespecial <init> : (Ljava/lang/String;)V
    //   6758: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   6761: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   6764: ifeq -> 6770
    //   6767: goto -> 6664
    //   6770: aload #7
    //   6772: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   6775: ldc 'x_pos_doma'
    //   6777: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   6780: aload #72
    //   6782: invokevirtual m_20185_ : ()D
    //   6785: dsub
    //   6786: dstore #24
    //   6788: aload #7
    //   6790: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   6793: ldc 'y_pos_doma'
    //   6795: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   6798: aload #72
    //   6800: invokevirtual m_20186_ : ()D
    //   6803: aload #72
    //   6805: invokevirtual m_20206_ : ()F
    //   6808: f2d
    //   6809: ldc2_w 0.5
    //   6812: dmul
    //   6813: dadd
    //   6814: dsub
    //   6815: dstore #42
    //   6817: aload #7
    //   6819: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   6822: ldc 'z_pos_doma'
    //   6824: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   6827: aload #72
    //   6829: invokevirtual m_20189_ : ()D
    //   6832: dsub
    //   6833: dstore #32
    //   6835: dload #24
    //   6837: dload #24
    //   6839: dmul
    //   6840: dload #42
    //   6842: dload #42
    //   6844: dmul
    //   6845: dadd
    //   6846: dload #32
    //   6848: dload #32
    //   6850: dmul
    //   6851: dadd
    //   6852: dstore #26
    //   6854: dload #26
    //   6856: dload #28
    //   6858: ldc2_w 0.5
    //   6861: dmul
    //   6862: dload #28
    //   6864: dmul
    //   6865: ldc2_w 0.5
    //   6868: dmul
    //   6869: dcmpg
    //   6870: ifge -> 8415
    //   6873: aload #72
    //   6875: instanceof net/mcreator/jujutsucraft/entity/EntityWitnessStandEntity
    //   6878: ifeq -> 6900
    //   6881: aload #72
    //   6883: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   6886: invokevirtual m_5776_ : ()Z
    //   6889: ifne -> 6664
    //   6892: aload #72
    //   6894: invokevirtual m_146870_ : ()V
    //   6897: goto -> 6664
    //   6900: aload #7
    //   6902: aload #72
    //   6904: if_acmpeq -> 6986
    //   6907: aload_0
    //   6908: aload #7
    //   6910: aload #72
    //   6912: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   6915: ifeq -> 8415
    //   6918: aload_0
    //   6919: aload #7
    //   6921: aload #72
    //   6923: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   6926: ifne -> 6986
    //   6929: aload #7
    //   6931: instanceof net/minecraft/world/entity/LivingEntity
    //   6934: ifeq -> 6981
    //   6937: aload #7
    //   6939: checkcast net/minecraft/world/entity/LivingEntity
    //   6942: astore #73
    //   6944: aload #73
    //   6946: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   6949: invokevirtual get : ()Ljava/lang/Object;
    //   6952: checkcast net/minecraft/world/effect/MobEffect
    //   6955: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   6958: ifeq -> 6981
    //   6961: aload #73
    //   6963: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   6966: invokevirtual get : ()Ljava/lang/Object;
    //   6969: checkcast net/minecraft/world/effect/MobEffect
    //   6972: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   6975: invokevirtual m_19564_ : ()I
    //   6978: goto -> 6982
    //   6981: iconst_0
    //   6982: iconst_1
    //   6983: if_icmplt -> 8415
    //   6986: aload #7
    //   6988: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   6991: ldc 'x_pos_doma'
    //   6993: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   6996: dload #52
    //   6998: ldc2_w 90.0
    //   7001: dadd
    //   7002: invokestatic toRadians : (D)D
    //   7005: invokestatic cos : (D)D
    //   7008: dload #58
    //   7010: dmul
    //   7011: ldc2_w -1.0
    //   7014: dmul
    //   7015: dadd
    //   7016: dstore #30
    //   7018: aload #7
    //   7020: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   7023: ldc 'z_pos_doma'
    //   7025: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   7028: dload #52
    //   7030: ldc2_w 90.0
    //   7033: dadd
    //   7034: invokestatic toRadians : (D)D
    //   7037: invokestatic sin : (D)D
    //   7040: dload #58
    //   7042: dmul
    //   7043: ldc2_w -1.0
    //   7046: dmul
    //   7047: dadd
    //   7048: dstore #36
    //   7050: aload #64
    //   7052: ifnonnull -> 7066
    //   7055: aload #7
    //   7057: astore #65
    //   7059: aload #72
    //   7061: astore #64
    //   7063: goto -> 7951
    //   7066: aload #7
    //   7068: aload #72
    //   7070: if_acmpne -> 7080
    //   7073: aload #64
    //   7075: astore #65
    //   7077: goto -> 7084
    //   7080: aload #72
    //   7082: astore #65
    //   7084: aload #18
    //   7086: invokevirtual isEmpty : ()Z
    //   7089: ifeq -> 7951
    //   7092: iload #17
    //   7094: ifeq -> 7104
    //   7097: aload #67
    //   7099: aload #65
    //   7101: if_acmpne -> 7951
    //   7104: aload #65
    //   7106: astore #68
    //   7108: new java/text/SimpleDateFormat
    //   7111: dup
    //   7112: ldc_w 'yyyy'
    //   7115: invokespecial <init> : (Ljava/lang/String;)V
    //   7118: invokestatic getInstance : ()Ljava/util/Calendar;
    //   7121: invokevirtual getTime : ()Ljava/util/Date;
    //   7124: invokevirtual format : (Ljava/util/Date;)Ljava/lang/String;
    //   7127: astore #22
    //   7129: new java/text/SimpleDateFormat
    //   7132: dup
    //   7133: ldc_w 'MM'
    //   7136: invokespecial <init> : (Ljava/lang/String;)V
    //   7139: invokestatic getInstance : ()Ljava/util/Calendar;
    //   7142: invokevirtual getTime : ()Ljava/util/Date;
    //   7145: invokevirtual format : (Ljava/util/Date;)Ljava/lang/String;
    //   7148: astore #20
    //   7150: new java/text/SimpleDateFormat
    //   7153: dup
    //   7154: ldc_w 'dd'
    //   7157: invokespecial <init> : (Ljava/lang/String;)V
    //   7160: invokestatic getInstance : ()Ljava/util/Calendar;
    //   7163: invokevirtual getTime : ()Ljava/util/Date;
    //   7166: invokevirtual format : (Ljava/util/Date;)Ljava/lang/String;
    //   7169: astore #19
    //   7171: ldc_w 'jujutsu.message.higuruma_date'
    //   7174: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   7177: invokevirtual getString : ()Ljava/lang/String;
    //   7180: astore #21
    //   7182: aload #21
    //   7184: ldc_w 'yyyy'
    //   7187: ldc_w '■■■■'
    //   7190: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
    //   7193: ldc_w 'MM'
    //   7196: ldc_w '■■'
    //   7199: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
    //   7202: ldc_w 'dd'
    //   7205: ldc_w '■■'
    //   7208: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
    //   7211: astore #21
    //   7213: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   7216: bipush #24
    //   7218: bipush #29
    //   7220: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
    //   7223: i2d
    //   7224: dstore #56
    //   7226: dload #56
    //   7228: ldc2_w 24.0
    //   7231: dcmpl
    //   7232: ifne -> 7273
    //   7235: aload #65
    //   7237: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   7240: ldc_w 'crime3'
    //   7243: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   7246: invokevirtual isEmpty : ()Z
    //   7249: ifne -> 7213
    //   7252: aload #65
    //   7254: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   7257: ldc_w 'crime3'
    //   7260: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   7263: astore #18
    //   7265: ldc2_w 90.0
    //   7268: dstore #54
    //   7270: goto -> 7322
    //   7273: ldc_w 'jujutsu.message.higuruma10'
    //   7276: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   7279: invokevirtual getString : ()Ljava/lang/String;
    //   7282: ldc_w '[guilt]'
    //   7285: dload #56
    //   7287: invokestatic round : (D)J
    //   7290: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   7295: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   7298: invokevirtual getString : ()Ljava/lang/String;
    //   7301: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
    //   7304: ldc_w '[date]'
    //   7307: aload #21
    //   7309: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
    //   7312: astore #18
    //   7314: ldc2_w 90.0
    //   7317: dstore #54
    //   7319: goto -> 7322
    //   7322: aload #65
    //   7324: instanceof net/minecraft/world/entity/player/Player
    //   7327: ifeq -> 7340
    //   7330: invokestatic random : ()D
    //   7333: ldc2_w 0.8
    //   7336: dcmpg
    //   7337: iflt -> 7348
    //   7340: aload #18
    //   7342: invokevirtual isEmpty : ()Z
    //   7345: ifeq -> 7433
    //   7348: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   7351: bipush #16
    //   7353: bipush #24
    //   7355: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
    //   7358: i2d
    //   7359: dstore #56
    //   7361: ldc_w 'jujutsu.message.higuruma10'
    //   7364: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   7367: invokevirtual getString : ()Ljava/lang/String;
    //   7370: ldc_w '[guilt]'
    //   7373: dload #56
    //   7375: invokestatic round : (D)J
    //   7378: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   7383: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   7386: invokevirtual getString : ()Ljava/lang/String;
    //   7389: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
    //   7392: ldc_w '[date]'
    //   7395: aload #21
    //   7397: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
    //   7400: astore #18
    //   7402: dload #56
    //   7404: ldc2_w 24.0
    //   7407: dcmpl
    //   7408: ifeq -> 7420
    //   7411: dload #56
    //   7413: ldc2_w 16.0
    //   7416: dcmpl
    //   7417: ifne -> 7428
    //   7420: ldc2_w 200.0
    //   7423: dstore #54
    //   7425: goto -> 7433
    //   7428: ldc2_w 90.0
    //   7431: dstore #54
    //   7433: aload #65
    //   7435: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   7438: ldc_w 'crime4'
    //   7441: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   7444: invokevirtual isEmpty : ()Z
    //   7447: ifeq -> 7481
    //   7450: aload #65
    //   7452: aload #65
    //   7454: instanceof net/minecraft/world/entity/LivingEntity
    //   7457: ifeq -> 7475
    //   7460: aload #65
    //   7462: checkcast net/minecraft/world/entity/LivingEntity
    //   7465: astore #74
    //   7467: aload #74
    //   7469: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   7472: goto -> 7478
    //   7475: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   7478: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/item/ItemStack;)V
    //   7481: aload #65
    //   7483: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   7486: ldc_w 'crime4'
    //   7489: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   7492: invokevirtual isEmpty : ()Z
    //   7495: ifeq -> 7529
    //   7498: aload #65
    //   7500: aload #65
    //   7502: instanceof net/minecraft/world/entity/LivingEntity
    //   7505: ifeq -> 7523
    //   7508: aload #65
    //   7510: checkcast net/minecraft/world/entity/LivingEntity
    //   7513: astore #74
    //   7515: aload #74
    //   7517: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   7520: goto -> 7526
    //   7523: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   7526: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/item/ItemStack;)V
    //   7529: aload #65
    //   7531: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   7534: ldc_w 'crime4'
    //   7537: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   7540: invokevirtual isEmpty : ()Z
    //   7543: ifeq -> 7678
    //   7546: new java/util/concurrent/atomic/AtomicReference
    //   7549: dup
    //   7550: invokespecial <init> : ()V
    //   7553: astore #74
    //   7555: aload #65
    //   7557: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
    //   7560: aconst_null
    //   7561: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   7564: aload #74
    //   7566: dup
    //   7567: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
    //   7570: pop
    //   7571: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   7576: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   7579: aload #74
    //   7581: invokevirtual get : ()Ljava/lang/Object;
    //   7584: ifnull -> 7678
    //   7587: iconst_0
    //   7588: istore #75
    //   7590: iload #75
    //   7592: aload #74
    //   7594: invokevirtual get : ()Ljava/lang/Object;
    //   7597: checkcast net/minecraftforge/items/IItemHandler
    //   7600: invokeinterface getSlots : ()I
    //   7605: if_icmpge -> 7678
    //   7608: aload #74
    //   7610: invokevirtual get : ()Ljava/lang/Object;
    //   7613: checkcast net/minecraftforge/items/IItemHandler
    //   7616: iload #75
    //   7618: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
    //   7623: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   7626: astore #76
    //   7628: aload #76
    //   7630: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   7633: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   7636: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   7639: if_acmpne -> 7645
    //   7642: goto -> 7672
    //   7645: aload #65
    //   7647: aload #76
    //   7649: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/item/ItemStack;)V
    //   7652: aload #65
    //   7654: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   7657: ldc_w 'crime4'
    //   7660: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   7663: invokevirtual isEmpty : ()Z
    //   7666: ifne -> 7672
    //   7669: goto -> 7678
    //   7672: iinc #75, 1
    //   7675: goto -> 7590
    //   7678: invokestatic random : ()D
    //   7681: aload #65
    //   7683: instanceof net/minecraft/world/entity/player/Player
    //   7686: ifeq -> 7695
    //   7689: ldc2_w 0.33
    //   7692: goto -> 7698
    //   7695: ldc2_w 0.33
    //   7698: dcmpg
    //   7699: ifge -> 7756
    //   7702: aload #65
    //   7704: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   7707: ldc_w 'crime1'
    //   7710: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   7713: invokevirtual isEmpty : ()Z
    //   7716: ifne -> 7756
    //   7719: aload #65
    //   7721: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   7724: ldc_w 'crime1'
    //   7727: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   7730: astore #18
    //   7732: ldc2_w 100.0
    //   7735: aload #65
    //   7737: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   7740: ldc_w 'kill_count'
    //   7743: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   7746: ldc2_w 35.0
    //   7749: dmul
    //   7750: dadd
    //   7751: dstore #54
    //   7753: goto -> 7912
    //   7756: invokestatic random : ()D
    //   7759: aload #65
    //   7761: instanceof net/minecraft/world/entity/player/Player
    //   7764: ifeq -> 7773
    //   7767: ldc2_w 0.15
    //   7770: goto -> 7776
    //   7773: ldc2_w 0.25
    //   7776: dcmpg
    //   7777: ifge -> 7837
    //   7780: aload #65
    //   7782: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   7785: ldc_w 'crime4'
    //   7788: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   7791: invokevirtual isEmpty : ()Z
    //   7794: ifne -> 7837
    //   7797: aload #65
    //   7799: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   7802: ldc_w 'crime4'
    //   7805: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   7808: astore #18
    //   7810: aload #18
    //   7812: ldc_w '§4'
    //   7815: invokevirtual contains : (Ljava/lang/CharSequence;)Z
    //   7818: ifeq -> 7829
    //   7821: ldc2_w 125.0
    //   7824: dstore #54
    //   7826: goto -> 7912
    //   7829: ldc2_w 90.0
    //   7832: dstore #54
    //   7834: goto -> 7912
    //   7837: invokestatic random : ()D
    //   7840: aload #65
    //   7842: instanceof net/minecraft/world/entity/player/Player
    //   7845: ifeq -> 7854
    //   7848: ldc2_w 0.15
    //   7851: goto -> 7857
    //   7854: ldc2_w 0.25
    //   7857: dcmpg
    //   7858: ifge -> 7899
    //   7861: aload #65
    //   7863: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   7866: ldc_w 'crime2'
    //   7869: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   7872: invokevirtual isEmpty : ()Z
    //   7875: ifne -> 7899
    //   7878: aload #65
    //   7880: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   7883: ldc_w 'crime2'
    //   7886: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   7889: astore #18
    //   7891: ldc2_w 90.0
    //   7894: dstore #54
    //   7896: goto -> 7912
    //   7899: invokestatic random : ()D
    //   7902: ldc2_w 0.5
    //   7905: dcmpg
    //   7906: ifge -> 7678
    //   7909: goto -> 7912
    //   7912: aload #18
    //   7914: ldc_w '[name]'
    //   7917: aload #65
    //   7919: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   7922: invokeinterface getString : ()Ljava/lang/String;
    //   7927: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
    //   7930: astore #18
    //   7932: aload #18
    //   7934: ldc_w '[place]'
    //   7937: ldc_w 'text.minecraft'
    //   7940: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   7943: invokevirtual getString : ()Ljava/lang/String;
    //   7946: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
    //   7949: astore #18
    //   7951: aload_0
    //   7952: instanceof net/minecraft/server/level/ServerLevel
    //   7955: ifeq -> 8400
    //   7958: aload_0
    //   7959: checkcast net/minecraft/server/level/ServerLevel
    //   7962: astore #74
    //   7964: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_WITNESS_STAND : Lnet/minecraftforge/registries/RegistryObject;
    //   7967: invokevirtual get : ()Ljava/lang/Object;
    //   7970: checkcast net/minecraft/world/entity/EntityType
    //   7973: aload #74
    //   7975: aconst_null
    //   7976: aconst_null
    //   7977: dload #30
    //   7979: dload #40
    //   7981: dload #36
    //   7983: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   7986: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   7989: iconst_0
    //   7990: iconst_0
    //   7991: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   7994: astore #75
    //   7996: aload #75
    //   7998: ifnull -> 8400
    //   8001: aload #75
    //   8003: aload_0
    //   8004: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   8009: invokeinterface m_188501_ : ()F
    //   8014: ldc 360.0
    //   8016: fmul
    //   8017: invokevirtual m_146922_ : (F)V
    //   8020: aload #7
    //   8022: aload #75
    //   8024: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   8027: aload #75
    //   8029: astore #76
    //   8031: aload #76
    //   8033: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   8036: invokevirtual m_5776_ : ()Z
    //   8039: ifne -> 8134
    //   8042: aload #76
    //   8044: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   8047: ifnull -> 8134
    //   8050: aload #76
    //   8052: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   8055: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   8058: new net/minecraft/commands/CommandSourceStack
    //   8061: dup
    //   8062: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   8065: aload #76
    //   8067: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   8070: aload #76
    //   8072: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   8075: aload #76
    //   8077: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   8080: instanceof net/minecraft/server/level/ServerLevel
    //   8083: ifeq -> 8097
    //   8086: aload #76
    //   8088: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   8091: checkcast net/minecraft/server/level/ServerLevel
    //   8094: goto -> 8098
    //   8097: aconst_null
    //   8098: iconst_4
    //   8099: aload #76
    //   8101: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   8104: invokeinterface getString : ()Ljava/lang/String;
    //   8109: aload #76
    //   8111: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   8114: aload #76
    //   8116: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   8119: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   8122: aload #76
    //   8124: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   8127: ldc_w 'data merge entity @s {Invulnerable:1b,NoAI:1b}'
    //   8130: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   8133: pop
    //   8134: aload #75
    //   8136: astore #76
    //   8138: aload #76
    //   8140: dload #52
    //   8142: d2f
    //   8143: invokevirtual m_146922_ : (F)V
    //   8146: aload #76
    //   8148: fconst_0
    //   8149: invokevirtual m_146926_ : (F)V
    //   8152: aload #76
    //   8154: aload #76
    //   8156: invokevirtual m_146908_ : ()F
    //   8159: invokevirtual m_5618_ : (F)V
    //   8162: aload #76
    //   8164: aload #76
    //   8166: invokevirtual m_146908_ : ()F
    //   8169: invokevirtual m_5616_ : (F)V
    //   8172: aload #76
    //   8174: aload #76
    //   8176: invokevirtual m_146908_ : ()F
    //   8179: putfield f_19859_ : F
    //   8182: aload #76
    //   8184: aload #76
    //   8186: invokevirtual m_146909_ : ()F
    //   8189: putfield f_19860_ : F
    //   8192: aload #76
    //   8194: instanceof net/minecraft/world/entity/LivingEntity
    //   8197: ifeq -> 8227
    //   8200: aload #76
    //   8202: checkcast net/minecraft/world/entity/LivingEntity
    //   8205: astore #77
    //   8207: aload #77
    //   8209: aload #77
    //   8211: invokevirtual m_146908_ : ()F
    //   8214: putfield f_20884_ : F
    //   8217: aload #77
    //   8219: aload #77
    //   8221: invokevirtual m_146908_ : ()F
    //   8224: putfield f_20886_ : F
    //   8227: aload #75
    //   8229: astore #76
    //   8231: aload #76
    //   8233: dload #30
    //   8235: dload #40
    //   8237: dload #36
    //   8239: invokevirtual m_6021_ : (DDD)V
    //   8242: aload #76
    //   8244: instanceof net/minecraft/server/level/ServerPlayer
    //   8247: ifeq -> 8281
    //   8250: aload #76
    //   8252: checkcast net/minecraft/server/level/ServerPlayer
    //   8255: astore #77
    //   8257: aload #77
    //   8259: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   8262: dload #30
    //   8264: dload #40
    //   8266: dload #36
    //   8268: aload #76
    //   8270: invokevirtual m_146908_ : ()F
    //   8273: aload #76
    //   8275: invokevirtual m_146909_ : ()F
    //   8278: invokevirtual m_9774_ : (DDDFF)V
    //   8281: aload #75
    //   8283: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   8286: ldc_w 'TARGET'
    //   8289: aload #65
    //   8291: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   8294: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   8297: aload #65
    //   8299: astore #76
    //   8301: aload #76
    //   8303: aload #75
    //   8305: invokevirtual m_146908_ : ()F
    //   8308: invokevirtual m_146922_ : (F)V
    //   8311: aload #76
    //   8313: fconst_0
    //   8314: invokevirtual m_146926_ : (F)V
    //   8317: aload #76
    //   8319: aload #76
    //   8321: invokevirtual m_146908_ : ()F
    //   8324: invokevirtual m_5618_ : (F)V
    //   8327: aload #76
    //   8329: aload #76
    //   8331: invokevirtual m_146908_ : ()F
    //   8334: invokevirtual m_5616_ : (F)V
    //   8337: aload #76
    //   8339: aload #76
    //   8341: invokevirtual m_146908_ : ()F
    //   8344: putfield f_19859_ : F
    //   8347: aload #76
    //   8349: aload #76
    //   8351: invokevirtual m_146909_ : ()F
    //   8354: putfield f_19860_ : F
    //   8357: aload #76
    //   8359: instanceof net/minecraft/world/entity/LivingEntity
    //   8362: ifeq -> 8392
    //   8365: aload #76
    //   8367: checkcast net/minecraft/world/entity/LivingEntity
    //   8370: astore #77
    //   8372: aload #77
    //   8374: aload #77
    //   8376: invokevirtual m_146908_ : ()F
    //   8379: putfield f_20884_ : F
    //   8382: aload #77
    //   8384: aload #77
    //   8386: invokevirtual m_146908_ : ()F
    //   8389: putfield f_20886_ : F
    //   8392: aload #74
    //   8394: aload #75
    //   8396: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   8399: pop
    //   8400: dload #52
    //   8402: ldc2_w 360.0
    //   8405: dload #44
    //   8407: dconst_1
    //   8408: invokestatic max : (DD)D
    //   8411: ddiv
    //   8412: dadd
    //   8413: dstore #52
    //   8415: goto -> 6664
    //   8418: aload #7
    //   8420: astore #69
    //   8422: aload #69
    //   8424: dload #48
    //   8426: d2f
    //   8427: invokevirtual m_146922_ : (F)V
    //   8430: aload #69
    //   8432: dload #50
    //   8434: d2f
    //   8435: invokevirtual m_146926_ : (F)V
    //   8438: aload #69
    //   8440: aload #69
    //   8442: invokevirtual m_146908_ : ()F
    //   8445: invokevirtual m_5618_ : (F)V
    //   8448: aload #69
    //   8450: aload #69
    //   8452: invokevirtual m_146908_ : ()F
    //   8455: invokevirtual m_5616_ : (F)V
    //   8458: aload #69
    //   8460: aload #69
    //   8462: invokevirtual m_146908_ : ()F
    //   8465: putfield f_19859_ : F
    //   8468: aload #69
    //   8470: aload #69
    //   8472: invokevirtual m_146909_ : ()F
    //   8475: putfield f_19860_ : F
    //   8478: aload #69
    //   8480: instanceof net/minecraft/world/entity/LivingEntity
    //   8483: ifeq -> 8513
    //   8486: aload #69
    //   8488: checkcast net/minecraft/world/entity/LivingEntity
    //   8491: astore #70
    //   8493: aload #70
    //   8495: aload #70
    //   8497: invokevirtual m_146908_ : ()F
    //   8500: putfield f_20884_ : F
    //   8503: aload #70
    //   8505: aload #70
    //   8507: invokevirtual m_146908_ : ()F
    //   8510: putfield f_20886_ : F
    //   8513: iload #13
    //   8515: ifeq -> 9113
    //   8518: aload #18
    //   8520: invokevirtual isEmpty : ()Z
    //   8523: ifne -> 9113
    //   8526: aload #7
    //   8528: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   8531: ldc_w 'x_power'
    //   8534: dload #54
    //   8536: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   8539: ldc_w 'jujutsu.message.higuruma_answer1'
    //   8542: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   8545: invokevirtual getString : ()Ljava/lang/String;
    //   8548: ldc_w 'jujutsu.message.higuruma_answer1_'
    //   8551: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   8554: invokevirtual getString : ()Ljava/lang/String;
    //   8557: ldc_w 'jujutsu.message.higuruma_answer2'
    //   8560: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   8563: invokevirtual getString : ()Ljava/lang/String;
    //   8566: ldc_w 'jujutsu.message.higuruma_answer2_'
    //   8569: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   8572: invokevirtual getString : ()Ljava/lang/String;
    //   8575: ldc_w 'jujutsu.message.higuruma_answer3'
    //   8578: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   8581: invokevirtual getString : ()Ljava/lang/String;
    //   8584: ldc_w 'jujutsu.message.higuruma_answer3_'
    //   8587: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   8590: invokevirtual getString : ()Ljava/lang/String;
    //   8593: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   8598: astore #23
    //   8600: new net/minecraft/world/phys/Vec3
    //   8603: dup
    //   8604: aload #7
    //   8606: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   8609: ldc 'x_pos_doma'
    //   8611: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   8614: aload #7
    //   8616: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   8619: ldc 'y_pos_doma'
    //   8621: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   8624: aload #7
    //   8626: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   8629: ldc 'z_pos_doma'
    //   8631: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   8634: invokespecial <init> : (DDD)V
    //   8637: astore #69
    //   8639: aload_0
    //   8640: ldc net/minecraft/world/entity/Entity
    //   8642: new net/minecraft/world/phys/AABB
    //   8645: dup
    //   8646: aload #69
    //   8648: aload #69
    //   8650: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   8653: dload #28
    //   8655: ldc2_w 2.0
    //   8658: ddiv
    //   8659: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   8662: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   8667: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   8672: astore #70
    //   8674: aload #70
    //   8676: invokeinterface iterator : ()Ljava/util/Iterator;
    //   8681: astore #71
    //   8683: aload #71
    //   8685: invokeinterface hasNext : ()Z
    //   8690: ifeq -> 9113
    //   8693: aload #71
    //   8695: invokeinterface next : ()Ljava/lang/Object;
    //   8700: checkcast net/minecraft/world/entity/Entity
    //   8703: astore #72
    //   8705: aload #7
    //   8707: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   8710: ldc 'x_pos_doma'
    //   8712: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   8715: aload #72
    //   8717: invokevirtual m_20185_ : ()D
    //   8720: dsub
    //   8721: dstore #24
    //   8723: aload #7
    //   8725: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   8728: ldc 'y_pos_doma'
    //   8730: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   8733: aload #72
    //   8735: invokevirtual m_20186_ : ()D
    //   8738: aload #72
    //   8740: invokevirtual m_20206_ : ()F
    //   8743: f2d
    //   8744: ldc2_w 0.5
    //   8747: dmul
    //   8748: dadd
    //   8749: dsub
    //   8750: dstore #42
    //   8752: aload #7
    //   8754: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   8757: ldc 'z_pos_doma'
    //   8759: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   8762: aload #72
    //   8764: invokevirtual m_20189_ : ()D
    //   8767: dsub
    //   8768: dstore #32
    //   8770: dload #24
    //   8772: dload #24
    //   8774: dmul
    //   8775: dload #42
    //   8777: dload #42
    //   8779: dmul
    //   8780: dadd
    //   8781: dload #32
    //   8783: dload #32
    //   8785: dmul
    //   8786: dadd
    //   8787: dstore #26
    //   8789: dload #26
    //   8791: dload #28
    //   8793: ldc2_w 0.5
    //   8796: dmul
    //   8797: dload #28
    //   8799: dmul
    //   8800: ldc2_w 0.5
    //   8803: dmul
    //   8804: dcmpg
    //   8805: ifge -> 9110
    //   8808: aload #72
    //   8810: instanceof net/minecraft/world/entity/player/Player
    //   8813: ifeq -> 9073
    //   8816: aload #72
    //   8818: instanceof net/minecraft/world/entity/player/Player
    //   8821: ifeq -> 8853
    //   8824: aload #72
    //   8826: checkcast net/minecraft/world/entity/player/Player
    //   8829: astore #73
    //   8831: aload #73
    //   8833: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   8836: invokevirtual m_5776_ : ()Z
    //   8839: ifne -> 8853
    //   8842: aload #73
    //   8844: aload #18
    //   8846: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   8849: iconst_0
    //   8850: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   8853: aload #72
    //   8855: astore #73
    //   8857: aload #73
    //   8859: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   8862: invokevirtual m_5776_ : ()Z
    //   8865: ifne -> 8960
    //   8868: aload #73
    //   8870: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   8873: ifnull -> 8960
    //   8876: aload #73
    //   8878: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   8881: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   8884: new net/minecraft/commands/CommandSourceStack
    //   8887: dup
    //   8888: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   8891: aload #73
    //   8893: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   8896: aload #73
    //   8898: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   8901: aload #73
    //   8903: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   8906: instanceof net/minecraft/server/level/ServerLevel
    //   8909: ifeq -> 8923
    //   8912: aload #73
    //   8914: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   8917: checkcast net/minecraft/server/level/ServerLevel
    //   8920: goto -> 8924
    //   8923: aconst_null
    //   8924: iconst_4
    //   8925: aload #73
    //   8927: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   8930: invokeinterface getString : ()Ljava/lang/String;
    //   8935: aload #73
    //   8937: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   8940: aload #73
    //   8942: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   8945: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   8948: aload #73
    //   8950: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   8953: ldc_w 'playsound entity.wither.spawn master @s'
    //   8956: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   8959: pop
    //   8960: aload #72
    //   8962: aload #68
    //   8964: if_acmpne -> 9073
    //   8967: aload #72
    //   8969: astore #73
    //   8971: aload #73
    //   8973: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   8976: invokevirtual m_5776_ : ()Z
    //   8979: ifne -> 9073
    //   8982: aload #73
    //   8984: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   8987: ifnull -> 9073
    //   8990: aload #73
    //   8992: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   8995: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   8998: new net/minecraft/commands/CommandSourceStack
    //   9001: dup
    //   9002: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   9005: aload #73
    //   9007: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   9010: aload #73
    //   9012: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   9015: aload #73
    //   9017: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   9020: instanceof net/minecraft/server/level/ServerLevel
    //   9023: ifeq -> 9037
    //   9026: aload #73
    //   9028: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   9031: checkcast net/minecraft/server/level/ServerLevel
    //   9034: goto -> 9038
    //   9037: aconst_null
    //   9038: iconst_4
    //   9039: aload #73
    //   9041: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   9044: invokeinterface getString : ()Ljava/lang/String;
    //   9049: aload #73
    //   9051: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   9054: aload #73
    //   9056: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   9059: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   9062: aload #73
    //   9064: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   9067: aload #23
    //   9069: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   9072: pop
    //   9073: aload #72
    //   9075: aload #68
    //   9077: if_acmpne -> 9099
    //   9080: aload #72
    //   9082: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   9085: ldc_w 'JUDGE_ENTITY'
    //   9088: aload #7
    //   9090: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   9093: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   9096: goto -> 9110
    //   9099: aload #72
    //   9101: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   9104: ldc_w 'JUDGE_ENTITY'
    //   9107: invokevirtual m_128473_ : (Ljava/lang/String;)V
    //   9110: goto -> 8683
    //   9113: aload #7
    //   9115: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   9118: ldc_w 'DomainAttack'
    //   9121: iconst_0
    //   9122: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   9125: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #64	-> 0
    //   #65	-> 5
    //   #66	-> 6
    //   #67	-> 11
    //   #68	-> 16
    //   #69	-> 21
    //   #70	-> 26
    //   #71	-> 29
    //   #72	-> 32
    //   #73	-> 35
    //   #74	-> 38
    //   #75	-> 41
    //   #76	-> 44
    //   #77	-> 48
    //   #78	-> 52
    //   #79	-> 56
    //   #80	-> 60
    //   #81	-> 64
    //   #82	-> 68
    //   #83	-> 71
    //   #84	-> 74
    //   #85	-> 77
    //   #86	-> 80
    //   #87	-> 83
    //   #88	-> 86
    //   #89	-> 89
    //   #90	-> 92
    //   #91	-> 95
    //   #92	-> 98
    //   #93	-> 101
    //   #94	-> 104
    //   #95	-> 107
    //   #96	-> 110
    //   #97	-> 113
    //   #98	-> 116
    //   #99	-> 119
    //   #100	-> 122
    //   #101	-> 125
    //   #102	-> 128
    //   #103	-> 131
    //   #104	-> 134
    //   #105	-> 137
    //   #106	-> 140
    //   #107	-> 143
    //   #108	-> 156
    //   #109	-> 212
    //   #110	-> 224
    //   #111	-> 241
    //   #113	-> 267
    //   #114	-> 283
    //   #115	-> 304
    //   #116	-> 312
    //   #117	-> 320
    //   #118	-> 355
    //   #119	-> 372
    //   #120	-> 395
    //   #121	-> 402
    //   #122	-> 425
    //   #123	-> 438
    //   #124	-> 470
    //   #125	-> 475
    //   #126	-> 494
    //   #128	-> 501
    //   #129	-> 505
    //   #130	-> 515
    //   #131	-> 521
    //   #132	-> 531
    //   #133	-> 541
    //   #134	-> 551
    //   #135	-> 561
    //   #136	-> 576
    //   #137	-> 586
    //   #140	-> 596
    //   #141	-> 611
    //   #143	-> 622
    //   #144	-> 626
    //   #145	-> 645
    //   #146	-> 696
    //   #145	-> 725
    //   #149	-> 729
    //   #150	-> 733
    //   #154	-> 741
    //   #155	-> 745
    //   #156	-> 753
    //   #157	-> 761
    //   #158	-> 771
    //   #159	-> 781
    //   #160	-> 791
    //   #161	-> 801
    //   #162	-> 816
    //   #163	-> 826
    //   #167	-> 836
    //   #168	-> 844
    //   #169	-> 853
    //   #170	-> 909
    //   #172	-> 957
    //   #174	-> 968
    //   #175	-> 972
    //   #176	-> 985
    //   #177	-> 995
    //   #178	-> 1005
    //   #179	-> 1015
    //   #180	-> 1025
    //   #181	-> 1035
    //   #182	-> 1050
    //   #183	-> 1060
    //   #186	-> 1070
    //   #187	-> 1081
    //   #189	-> 1093
    //   #190	-> 1097
    //   #191	-> 1131
    //   #192	-> 1141
    //   #193	-> 1151
    //   #194	-> 1161
    //   #195	-> 1171
    //   #196	-> 1181
    //   #197	-> 1196
    //   #198	-> 1206
    //   #200	-> 1216
    //   #203	-> 1219
    //   #204	-> 1223
    //   #205	-> 1257
    //   #206	-> 1267
    //   #207	-> 1277
    //   #208	-> 1287
    //   #209	-> 1297
    //   #210	-> 1307
    //   #211	-> 1322
    //   #212	-> 1332
    //   #217	-> 1342
    //   #218	-> 1359
    //   #219	-> 1382
    //   #220	-> 1389
    //   #222	-> 1412
    //   #223	-> 1416
    //   #224	-> 1461
    //   #225	-> 1502
    //   #223	-> 1541
    //   #226	-> 1544
    //   #227	-> 1559
    //   #228	-> 1607
    //   #229	-> 1648
    //   #227	-> 1697
    //   #231	-> 1700
    //   #232	-> 1707
    //   #233	-> 1721
    //   #234	-> 1780
    //   #235	-> 1785
    //   #236	-> 1811
    //   #237	-> 1839
    //   #238	-> 1852
    //   #243	-> 1866
    //   #244	-> 1881
    //   #246	-> 1889
    //   #247	-> 1893
    //   #248	-> 1912
    //   #249	-> 1963
    //   #248	-> 1992
    //   #254	-> 1996
    //   #255	-> 2008
    //   #256	-> 2031
    //   #257	-> 2043
    //   #258	-> 2056
    //   #259	-> 2065
    //   #260	-> 2083
    //   #261	-> 2086
    //   #262	-> 2110
    //   #263	-> 2126
    //   #264	-> 2144
    //   #265	-> 2173
    //   #267	-> 2190
    //   #269	-> 2205
    //   #270	-> 2221
    //   #272	-> 2238
    //   #273	-> 2263
    //   #275	-> 2278
    //   #281	-> 2292
    //   #282	-> 2295
    //   #283	-> 2298
    //   #284	-> 2301
    //   #285	-> 2306
    //   #287	-> 2327
    //   #288	-> 2366
    //   #289	-> 2401
    //   #290	-> 2432
    //   #291	-> 2440
    //   #292	-> 2456
    //   #294	-> 2459
    //   #295	-> 2488
    //   #296	-> 2513
    //   #299	-> 2516
    //   #300	-> 2534
    //   #301	-> 2563
    //   #302	-> 2581
    //   #303	-> 2600
    //   #304	-> 2619
    //   #305	-> 2627
    //   #306	-> 2633
    //   #308	-> 2636
    //   #309	-> 2663
    //   #310	-> 2674
    //   #313	-> 2682
    //   #314	-> 2692
    //   #315	-> 2702
    //   #316	-> 2707
    //   #318	-> 2723
    //   #319	-> 2727
    //   #320	-> 2746
    //   #321	-> 2763
    //   #322	-> 2807
    //   #323	-> 2823
    //   #320	-> 2861
    //   #326	-> 2865
    //   #327	-> 2868
    //   #329	-> 2886
    //   #330	-> 2890
    //   #331	-> 2909
    //   #332	-> 2926
    //   #333	-> 2970
    //   #334	-> 2989
    //   #331	-> 3000
    //   #336	-> 3004
    //   #337	-> 3007
    //   #339	-> 3025
    //   #340	-> 3029
    //   #341	-> 3048
    //   #342	-> 3065
    //   #343	-> 3109
    //   #344	-> 3128
    //   #341	-> 3139
    //   #346	-> 3143
    //   #347	-> 3146
    //   #348	-> 3164
    //   #349	-> 3180
    //   #350	-> 3197
    //   #351	-> 3231
    //   #352	-> 3234
    //   #354	-> 3239
    //   #355	-> 3248
    //   #356	-> 3272
    //   #357	-> 3280
    //   #358	-> 3301
    //   #359	-> 3321
    //   #360	-> 3358
    //   #362	-> 3361
    //   #363	-> 3415
    //   #364	-> 3447
    //   #365	-> 3480
    //   #366	-> 3513
    //   #367	-> 3533
    //   #368	-> 3536
    //   #369	-> 3544
    //   #371	-> 3565
    //   #372	-> 3572
    //   #373	-> 3577
    //   #375	-> 3587
    //   #376	-> 3614
    //   #377	-> 3636
    //   #378	-> 3658
    //   #379	-> 3680
    //   #380	-> 3702
    //   #381	-> 3724
    //   #382	-> 3736
    //   #383	-> 3748
    //   #384	-> 3760
    //   #385	-> 3772
    //   #387	-> 3787
    //   #390	-> 3795
    //   #391	-> 3799
    //   #392	-> 3806
    //   #393	-> 3816
    //   #357	-> 3837
    //   #403	-> 3843
    //   #404	-> 3858
    //   #405	-> 3878
    //   #406	-> 3883
    //   #407	-> 3909
    //   #408	-> 3937
    //   #409	-> 3963
    //   #410	-> 3991
    //   #411	-> 4017
    //   #412	-> 4032
    //   #411	-> 4085
    //   #416	-> 4089
    //   #417	-> 4123
    //   #418	-> 4126
    //   #419	-> 4137
    //   #420	-> 4143
    //   #421	-> 4167
    //   #422	-> 4190
    //   #418	-> 4193
    //   #430	-> 4199
    //   #431	-> 4216
    //   #432	-> 4273
    //   #433	-> 4280
    //   #434	-> 4288
    //   #435	-> 4295
    //   #438	-> 4301
    //   #439	-> 4322
    //   #440	-> 4370
    //   #441	-> 4414
    //   #442	-> 4418
    //   #447	-> 4421
    //   #448	-> 4427
    //   #449	-> 4484
    //   #452	-> 4490
    //   #453	-> 4499
    //   #455	-> 4502
    //   #456	-> 4515
    //   #458	-> 4518
    //   #459	-> 4558
    //   #461	-> 4561
    //   #462	-> 4591
    //   #463	-> 4637
    //   #466	-> 4640
    //   #467	-> 4657
    //   #468	-> 4677
    //   #471	-> 4751
    //   #472	-> 4755
    //   #473	-> 4774
    //   #474	-> 4799
    //   #473	-> 4854
    //   #478	-> 4858
    //   #480	-> 4861
    //   #482	-> 4871
    //   #483	-> 4875
    //   #484	-> 4894
    //   #485	-> 4919
    //   #484	-> 4974
    //   #488	-> 4978
    //   #489	-> 4981
    //   #491	-> 4991
    //   #492	-> 4995
    //   #493	-> 5014
    //   #494	-> 5039
    //   #493	-> 5094
    //   #497	-> 5098
    //   #500	-> 5101
    //   #501	-> 5105
    //   #502	-> 5124
    //   #503	-> 5149
    //   #502	-> 5204
    //   #513	-> 5208
    //   #515	-> 5211
    //   #516	-> 5216
    //   #517	-> 5232
    //   #518	-> 5266
    //   #520	-> 5283
    //   #521	-> 5301
    //   #522	-> 5317
    //   #524	-> 5334
    //   #525	-> 5352
    //   #526	-> 5369
    //   #527	-> 5387
    //   #528	-> 5421
    //   #529	-> 5437
    //   #530	-> 5445
    //   #531	-> 5460
    //   #532	-> 5467
    //   #533	-> 5473
    //   #534	-> 5483
    //   #535	-> 5498
    //   #536	-> 5506
    //   #538	-> 5509
    //   #539	-> 5540
    //   #540	-> 5571
    //   #541	-> 5615
    //   #542	-> 5627
    //   #543	-> 5642
    //   #544	-> 5649
    //   #545	-> 5655
    //   #546	-> 5665
    //   #547	-> 5680
    //   #548	-> 5688
    //   #549	-> 5691
    //   #550	-> 5735
    //   #551	-> 5747
    //   #552	-> 5762
    //   #553	-> 5769
    //   #554	-> 5775
    //   #555	-> 5785
    //   #556	-> 5800
    //   #557	-> 5808
    //   #560	-> 5811
    //   #561	-> 5820
    //   #562	-> 5844
    //   #563	-> 5852
    //   #564	-> 5873
    //   #565	-> 5893
    //   #566	-> 5923
    //   #568	-> 5949
    //   #569	-> 5953
    //   #570	-> 5960
    //   #571	-> 5966
    //   #576	-> 5987
    //   #563	-> 5990
    //   #583	-> 5996
    //   #584	-> 6009
    //   #585	-> 6017
    //   #587	-> 6072
    //   #590	-> 6121
    //   #591	-> 6134
    //   #592	-> 6142
    //   #594	-> 6195
    //   #597	-> 6242
    //   #598	-> 6255
    //   #599	-> 6284
    //   #600	-> 6297
    //   #601	-> 6328
    //   #602	-> 6343
    //   #604	-> 6361
    //   #605	-> 6372
    //   #606	-> 6387
    //   #607	-> 6402
    //   #609	-> 6412
    //   #610	-> 6415
    //   #615	-> 6436
    //   #618	-> 6437
    //   #619	-> 6446
    //   #620	-> 6471
    //   #621	-> 6479
    //   #622	-> 6482
    //   #623	-> 6490
    //   #624	-> 6498
    //   #625	-> 6533
    //   #626	-> 6541
    //   #627	-> 6566
    //   #628	-> 6578
    //   #630	-> 6581
    //   #631	-> 6620
    //   #632	-> 6655
    //   #633	-> 6686
    //   #634	-> 6694
    //   #635	-> 6710
    //   #637	-> 6713
    //   #638	-> 6742
    //   #639	-> 6767
    //   #642	-> 6770
    //   #643	-> 6788
    //   #644	-> 6817
    //   #645	-> 6835
    //   #646	-> 6854
    //   #647	-> 6873
    //   #648	-> 6881
    //   #649	-> 6892
    //   #652	-> 6900
    //   #653	-> 6929
    //   #654	-> 6986
    //   #655	-> 7018
    //   #656	-> 7050
    //   #657	-> 7055
    //   #658	-> 7059
    //   #660	-> 7066
    //   #661	-> 7073
    //   #663	-> 7080
    //   #665	-> 7084
    //   #666	-> 7104
    //   #667	-> 7108
    //   #668	-> 7129
    //   #669	-> 7150
    //   #670	-> 7171
    //   #671	-> 7182
    //   #673	-> 7213
    //   #674	-> 7226
    //   #675	-> 7235
    //   #676	-> 7252
    //   #677	-> 7265
    //   #682	-> 7273
    //   #683	-> 7309
    //   #684	-> 7314
    //   #686	-> 7319
    //   #688	-> 7322
    //   #689	-> 7348
    //   #690	-> 7361
    //   #691	-> 7397
    //   #692	-> 7402
    //   #693	-> 7420
    //   #695	-> 7428
    //   #698	-> 7433
    //   #699	-> 7450
    //   #701	-> 7481
    //   #702	-> 7498
    //   #704	-> 7529
    //   #706	-> 7546
    //   #707	-> 7555
    //   #708	-> 7579
    //   #709	-> 7587
    //   #710	-> 7608
    //   #711	-> 7628
    //   #712	-> 7642
    //   #714	-> 7645
    //   #715	-> 7652
    //   #716	-> 7669
    //   #709	-> 7672
    //   #723	-> 7678
    //   #724	-> 7702
    //   #725	-> 7719
    //   #726	-> 7732
    //   #727	-> 7753
    //   #730	-> 7756
    //   #731	-> 7780
    //   #732	-> 7797
    //   #733	-> 7810
    //   #734	-> 7821
    //   #736	-> 7829
    //   #738	-> 7834
    //   #741	-> 7837
    //   #742	-> 7861
    //   #743	-> 7878
    //   #744	-> 7891
    //   #745	-> 7896
    //   #748	-> 7899
    //   #749	-> 7909
    //   #752	-> 7912
    //   #753	-> 7932
    //   #756	-> 7951
    //   #757	-> 7964
    //   #758	-> 7996
    //   #759	-> 8001
    //   #760	-> 8020
    //   #762	-> 8027
    //   #763	-> 8031
    //   #764	-> 8050
    //   #765	-> 8075
    //   #764	-> 8130
    //   #770	-> 8134
    //   #771	-> 8138
    //   #772	-> 8146
    //   #773	-> 8152
    //   #774	-> 8162
    //   #775	-> 8172
    //   #776	-> 8182
    //   #777	-> 8192
    //   #778	-> 8207
    //   #779	-> 8217
    //   #783	-> 8227
    //   #784	-> 8231
    //   #785	-> 8242
    //   #786	-> 8257
    //   #788	-> 8281
    //   #790	-> 8297
    //   #791	-> 8301
    //   #792	-> 8311
    //   #793	-> 8317
    //   #794	-> 8327
    //   #795	-> 8337
    //   #796	-> 8347
    //   #797	-> 8357
    //   #798	-> 8372
    //   #799	-> 8382
    //   #802	-> 8392
    //   #805	-> 8400
    //   #808	-> 8415
    //   #811	-> 8418
    //   #812	-> 8422
    //   #813	-> 8430
    //   #814	-> 8438
    //   #815	-> 8448
    //   #816	-> 8458
    //   #817	-> 8468
    //   #818	-> 8478
    //   #819	-> 8493
    //   #820	-> 8503
    //   #825	-> 8513
    //   #826	-> 8518
    //   #827	-> 8526
    //   #828	-> 8539
    //   #829	-> 8542
    //   #830	-> 8551
    //   #832	-> 8560
    //   #833	-> 8569
    //   #834	-> 8578
    //   #835	-> 8587
    //   #838	-> 8600
    //   #839	-> 8639
    //   #840	-> 8674
    //   #841	-> 8705
    //   #842	-> 8723
    //   #843	-> 8752
    //   #844	-> 8770
    //   #845	-> 8789
    //   #846	-> 8808
    //   #847	-> 8816
    //   #848	-> 8842
    //   #850	-> 8853
    //   #851	-> 8857
    //   #852	-> 8876
    //   #853	-> 8901
    //   #852	-> 8956
    //   #857	-> 8960
    //   #859	-> 8967
    //   #860	-> 8971
    //   #861	-> 8990
    //   #862	-> 9015
    //   #861	-> 9069
    //   #867	-> 9073
    //   #868	-> 9080
    //   #870	-> 9099
    //   #873	-> 9110
    //   #879	-> 9113
    //   #881	-> 9125
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   171	38	69	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   256	8	69	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   576	20	72	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   505	91	71	_ent	Lnet/minecraft/world/entity/Entity;
    //   626	103	71	_ent	Lnet/minecraft/world/entity/Entity;
    //   470	271	70	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   438	303	69	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   816	20	70	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   745	91	69	_ent	Lnet/minecraft/world/entity/Entity;
    //   868	37	69	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1050	20	71	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   972	98	70	_ent	Lnet/minecraft/world/entity/Entity;
    //   1196	20	71	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1097	119	70	_ent	Lnet/minecraft/world/entity/Entity;
    //   1322	20	71	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1223	119	70	_ent	Lnet/minecraft/world/entity/Entity;
    //   1559	141	70	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   1416	284	69	_ent	Lnet/minecraft/world/entity/Entity;
    //   1736	37	69	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1800	39	70	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1893	103	69	_ent	Lnet/minecraft/world/entity/Entity;
    //   2727	138	73	_ent	Lnet/minecraft/world/entity/Entity;
    //   2890	114	73	_ent	Lnet/minecraft/world/entity/Entity;
    //   3029	114	73	_ent	Lnet/minecraft/world/entity/Entity;
    //   3572	15	76	_nbtTag	Lnet/minecraft/nbt/CompoundTag;
    //   3799	38	76	_slotid	I
    //   3806	31	77	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   3321	516	75	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
    //   3283	560	74	_idx	I
    //   3248	595	73	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
    //   3858	20	73	_player	Lnet/minecraft/world/entity/player/Player;
    //   3898	39	73	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3952	39	73	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   4047	25	74	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   4006	83	73	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   4129	70	73	index0	I
    //   4231	37	73	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   4339	25	74	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   4385	26	75	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   4442	37	74	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   4541	20	74	_livEnt203	Lnet/minecraft/world/entity/LivingEntity;
    //   4606	25	74	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   4692	17	74	_livEnt212	Lnet/minecraft/world/entity/LivingEntity;
    //   4755	103	75	_ent	Lnet/minecraft/world/entity/Entity;
    //   4875	103	74	_ent	Lnet/minecraft/world/entity/Entity;
    //   4995	103	74	_ent	Lnet/minecraft/world/entity/Entity;
    //   5105	103	74	_ent	Lnet/minecraft/world/entity/Entity;
    //   2432	2776	72	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   2366	2845	69	_center	Lnet/minecraft/world/phys/Vec3;
    //   2401	2810	70	_entfound	Ljava/util/List;
    //   5498	8	71	_player	Lnet/minecraft/world/entity/player/Player;
    //   5467	39	70	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   5460	46	69	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   5524	8	69	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   5555	8	69	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   5680	8	71	_player	Lnet/minecraft/world/entity/player/Player;
    //   5649	39	70	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   5642	46	69	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   5800	8	71	_player	Lnet/minecraft/world/entity/player/Player;
    //   5769	39	70	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   5762	46	69	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   5953	34	72	_slotid	I
    //   5960	27	73	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   5893	97	71	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
    //   5855	141	70	_idx	I
    //   5820	176	69	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
    //   6009	112	69	_level	Lnet/minecraft/world/level/Level;
    //   6134	108	69	_level	Lnet/minecraft/world/level/Level;
    //   6255	29	69	_level	Lnet/minecraft/server/level/ServerLevel;
    //   6297	31	69	_level	Lnet/minecraft/server/level/ServerLevel;
    //   6343	18	69	_player	Lnet/minecraft/world/entity/player/Player;
    //   6387	15	69	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   6415	21	69	_setval	Z
    //   6944	37	73	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   7467	8	74	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   7515	8	74	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   7628	44	76	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
    //   7590	88	75	_idx	I
    //   7555	123	74	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
    //   8031	103	76	_ent	Lnet/minecraft/world/entity/Entity;
    //   8207	20	77	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   8138	89	76	_ent	Lnet/minecraft/world/entity/Entity;
    //   8257	24	77	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   8231	50	76	_ent	Lnet/minecraft/world/entity/Entity;
    //   8372	20	77	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   8301	91	76	_ent	Lnet/minecraft/world/entity/Entity;
    //   7996	404	75	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   7964	436	74	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   6686	1729	72	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   6620	1798	69	_center	Lnet/minecraft/world/phys/Vec3;
    //   6655	1763	70	_entfound	Ljava/util/List;
    //   8493	20	70	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   8422	91	69	_ent	Lnet/minecraft/world/entity/Entity;
    //   8831	22	73	_player	Lnet/minecraft/world/entity/player/Player;
    //   8857	103	73	_ent	Lnet/minecraft/world/entity/Entity;
    //   8971	102	73	_ent	Lnet/minecraft/world/entity/Entity;
    //   8705	405	72	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   8639	474	69	_center	Lnet/minecraft/world/phys/Vec3;
    //   8674	439	70	_entfound	Ljava/util/List;
    //   0	9126	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	9126	1	x	D
    //   0	9126	3	y	D
    //   0	9126	5	z	D
    //   0	9126	7	entity	Lnet/minecraft/world/entity/Entity;
    //   11	9115	8	itemMainhand	Lnet/minecraft/world/item/ItemStack;
    //   16	9110	9	itemOffhand	Lnet/minecraft/world/item/ItemStack;
    //   21	9105	10	replace_item	Lnet/minecraft/world/item/ItemStack;
    //   26	9100	11	executioners_sword	Lnet/minecraft/world/item/ItemStack;
    //   29	9097	12	logic_a	Z
    //   32	9094	13	startJudgeman	Z
    //   35	9091	14	update	Z
    //   38	9088	15	logic_hitDomain	Z
    //   41	9085	16	logic_noFriend	Z
    //   44	9082	17	logic_judgeTarget	Z
    //   48	9078	18	guilt_str	Ljava/lang/String;
    //   52	9074	19	dd	Ljava/lang/String;
    //   56	9070	20	MM	Ljava/lang/String;
    //   60	9066	21	pattern	Ljava/lang/String;
    //   64	9062	22	yyyy	Ljava/lang/String;
    //   68	9058	23	tellrawCommand	Ljava/lang/String;
    //   71	9055	24	x_dis	D
    //   74	9052	26	distance	D
    //   77	9049	28	range	D
    //   80	9046	30	x_pos	D
    //   83	9043	32	z_dis	D
    //   86	9040	34	tick	D
    //   89	9037	36	z_pos	D
    //   92	9034	38	num1	D
    //   95	9031	40	y_pos	D
    //   98	9028	42	y_dis	D
    //   101	9025	44	num3	D
    //   104	9022	46	num2	D
    //   107	9019	48	yaw	D
    //   110	9016	50	pitch	D
    //   113	9013	52	num4	D
    //   116	9010	54	guilt_karma	D
    //   119	9007	56	num_guilt	D
    //   122	9004	58	radius	D
    //   125	9001	60	skill	D
    //   128	8998	62	strength_max	D
    //   131	8995	64	entity_first	Lnet/minecraft/world/entity/Entity;
    //   134	8992	65	entity_setStand	Lnet/minecraft/world/entity/Entity;
    //   137	8989	66	entity_judgeman	Lnet/minecraft/world/entity/Entity;
    //   140	8986	67	entity_target	Lnet/minecraft/world/entity/Entity;
    //   143	8983	68	entity_targetJudge	Lnet/minecraft/world/entity/Entity;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   3248	595	73	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
    //   2401	2810	70	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
    //   5820	176	69	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
    //   7555	123	74	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
    //   6655	1763	70	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
    //   8674	439	70	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DeadlySentencingActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */