package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIMeteorProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: aconst_null
    //   10: astore #9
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
    //   51: dconst_0
    //   52: dstore #36
    //   54: dconst_0
    //   55: dstore #38
    //   57: dconst_0
    //   58: dstore #40
    //   60: aload #7
    //   62: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   65: ldc2_w 2.0
    //   68: dmul
    //   69: dstore #32
    //   71: dconst_1
    //   72: aload #7
    //   74: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   77: ldc 'cnt6'
    //   79: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   82: ldc2_w 0.1
    //   85: dmul
    //   86: dadd
    //   87: dstore #24
    //   89: aload #7
    //   91: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   94: ldc 'cnt_life'
    //   96: aload #7
    //   98: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   101: ldc 'cnt_life'
    //   103: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   106: dconst_1
    //   107: dadd
    //   108: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   111: aload #7
    //   113: fconst_0
    //   114: putfield f_19789_ : F
    //   117: aload_0
    //   118: aload #7
    //   120: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   123: ldc 'OWNER_UUID'
    //   125: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   128: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   131: astore #9
    //   133: aload #7
    //   135: instanceof net/mcreator/jujutsucraft/entity/MeteorEntity
    //   138: ifeq -> 168
    //   141: aload #7
    //   143: checkcast net/mcreator/jujutsucraft/entity/MeteorEntity
    //   146: astore #42
    //   148: aload #42
    //   150: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   153: getstatic net/mcreator/jujutsucraft/entity/MeteorEntity.DATA_mode : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   156: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   159: checkcast java/lang/Integer
    //   162: invokevirtual intValue : ()I
    //   165: goto -> 169
    //   168: iconst_0
    //   169: ifne -> 2206
    //   172: aload #7
    //   174: astore #43
    //   176: aload #43
    //   178: aload #7
    //   180: invokevirtual m_146908_ : ()F
    //   183: f2d
    //   184: ldc2_w 22.5
    //   187: dadd
    //   188: d2f
    //   189: invokevirtual m_146922_ : (F)V
    //   192: aload #43
    //   194: fconst_0
    //   195: invokevirtual m_146926_ : (F)V
    //   198: aload #43
    //   200: aload #43
    //   202: invokevirtual m_146908_ : ()F
    //   205: invokevirtual m_5618_ : (F)V
    //   208: aload #43
    //   210: aload #43
    //   212: invokevirtual m_146908_ : ()F
    //   215: invokevirtual m_5616_ : (F)V
    //   218: aload #43
    //   220: aload #43
    //   222: invokevirtual m_146908_ : ()F
    //   225: putfield f_19859_ : F
    //   228: aload #43
    //   230: aload #43
    //   232: invokevirtual m_146909_ : ()F
    //   235: putfield f_19860_ : F
    //   238: aload #43
    //   240: instanceof net/minecraft/world/entity/LivingEntity
    //   243: ifeq -> 273
    //   246: aload #43
    //   248: checkcast net/minecraft/world/entity/LivingEntity
    //   251: astore #44
    //   253: aload #44
    //   255: aload #44
    //   257: invokevirtual m_146908_ : ()F
    //   260: putfield f_20884_ : F
    //   263: aload #44
    //   265: aload #44
    //   267: invokevirtual m_146908_ : ()F
    //   270: putfield f_20886_ : F
    //   273: aload #7
    //   275: instanceof net/minecraft/world/entity/LivingEntity
    //   278: ifeq -> 328
    //   281: aload #7
    //   283: checkcast net/minecraft/world/entity/LivingEntity
    //   286: astore #43
    //   288: aload #43
    //   290: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   293: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   296: invokevirtual get : ()Ljava/lang/Object;
    //   299: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   302: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   305: ifeq -> 328
    //   308: aload #43
    //   310: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   313: invokevirtual get : ()Ljava/lang/Object;
    //   316: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   319: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   322: invokevirtual m_22115_ : ()D
    //   325: goto -> 329
    //   328: dconst_0
    //   329: dconst_1
    //   330: dcmpg
    //   331: ifge -> 450
    //   334: aload #7
    //   336: instanceof net/minecraft/world/entity/LivingEntity
    //   339: ifeq -> 450
    //   342: aload #7
    //   344: checkcast net/minecraft/world/entity/LivingEntity
    //   347: astore #44
    //   349: aload #44
    //   351: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   354: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   357: invokevirtual get : ()Ljava/lang/Object;
    //   360: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   363: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   366: ifeq -> 450
    //   369: aload #44
    //   371: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   374: invokevirtual get : ()Ljava/lang/Object;
    //   377: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   380: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   383: aload #7
    //   385: instanceof net/minecraft/world/entity/LivingEntity
    //   388: ifeq -> 438
    //   391: aload #7
    //   393: checkcast net/minecraft/world/entity/LivingEntity
    //   396: astore #45
    //   398: aload #45
    //   400: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   403: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   406: invokevirtual get : ()Ljava/lang/Object;
    //   409: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   412: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   415: ifeq -> 438
    //   418: aload #45
    //   420: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   423: invokevirtual get : ()Ljava/lang/Object;
    //   426: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   429: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   432: invokevirtual m_22115_ : ()D
    //   435: goto -> 439
    //   438: dconst_0
    //   439: ldc2_w 0.01
    //   442: dadd
    //   443: dconst_1
    //   444: invokestatic min : (DD)D
    //   447: invokevirtual m_22100_ : (D)V
    //   450: iconst_1
    //   451: istore #8
    //   453: aload #7
    //   455: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   458: ldc 'x_power'
    //   460: dconst_0
    //   461: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   464: aload #7
    //   466: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   469: ldc 'y_power'
    //   471: ldc2_w -1.5
    //   474: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   477: aload #7
    //   479: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   482: ldc 'z_power'
    //   484: dconst_0
    //   485: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   488: aload #7
    //   490: new net/minecraft/world/phys/Vec3
    //   493: dup
    //   494: dconst_0
    //   495: dconst_0
    //   496: dconst_0
    //   497: invokespecial <init> : (DDD)V
    //   500: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   503: aload #9
    //   505: instanceof net/minecraft/world/entity/LivingEntity
    //   508: ifeq -> 1229
    //   511: aload #7
    //   513: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   516: ldc 'NameRanged_ranged'
    //   518: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   521: dconst_0
    //   522: dcmpl
    //   523: ifeq -> 1223
    //   526: aload #9
    //   528: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   531: ldc 'NameRanged'
    //   533: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   536: aload #7
    //   538: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   541: ldc 'NameRanged_ranged'
    //   543: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   546: dcmpl
    //   547: ifne -> 1223
    //   550: aload #9
    //   552: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   555: ldc 'skill'
    //   557: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   560: ldc2_w 415.0
    //   563: dcmpl
    //   564: ifne -> 1217
    //   567: aload #7
    //   569: astore #43
    //   571: aload #43
    //   573: aload #9
    //   575: invokevirtual m_20185_ : ()D
    //   578: dconst_0
    //   579: dadd
    //   580: aload #9
    //   582: invokevirtual m_20186_ : ()D
    //   585: aload #9
    //   587: invokevirtual m_20206_ : ()F
    //   590: fconst_1
    //   591: fmul
    //   592: f2d
    //   593: dadd
    //   594: aload #7
    //   596: invokevirtual m_20206_ : ()F
    //   599: fconst_1
    //   600: fmul
    //   601: f2d
    //   602: dadd
    //   603: ldc2_w 3.0
    //   606: dadd
    //   607: aload #9
    //   609: invokevirtual m_20189_ : ()D
    //   612: dconst_0
    //   613: dadd
    //   614: invokevirtual m_6021_ : (DDD)V
    //   617: aload #43
    //   619: instanceof net/minecraft/server/level/ServerPlayer
    //   622: ifeq -> 691
    //   625: aload #43
    //   627: checkcast net/minecraft/server/level/ServerPlayer
    //   630: astore #44
    //   632: aload #44
    //   634: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   637: aload #9
    //   639: invokevirtual m_20185_ : ()D
    //   642: dconst_0
    //   643: dadd
    //   644: aload #9
    //   646: invokevirtual m_20186_ : ()D
    //   649: aload #9
    //   651: invokevirtual m_20206_ : ()F
    //   654: fconst_1
    //   655: fmul
    //   656: f2d
    //   657: dadd
    //   658: aload #7
    //   660: invokevirtual m_20206_ : ()F
    //   663: fconst_1
    //   664: fmul
    //   665: f2d
    //   666: dadd
    //   667: ldc2_w 3.0
    //   670: dadd
    //   671: aload #9
    //   673: invokevirtual m_20189_ : ()D
    //   676: dconst_0
    //   677: dadd
    //   678: aload #43
    //   680: invokevirtual m_146908_ : ()F
    //   683: aload #43
    //   685: invokevirtual m_146909_ : ()F
    //   688: invokevirtual m_9774_ : (DDDFF)V
    //   691: aload #7
    //   693: astore #43
    //   695: aload #43
    //   697: aload #9
    //   699: invokevirtual m_146908_ : ()F
    //   702: invokevirtual m_146922_ : (F)V
    //   705: aload #43
    //   707: aload #9
    //   709: invokevirtual m_146909_ : ()F
    //   712: invokevirtual m_146926_ : (F)V
    //   715: aload #43
    //   717: aload #43
    //   719: invokevirtual m_146908_ : ()F
    //   722: invokevirtual m_5618_ : (F)V
    //   725: aload #43
    //   727: aload #43
    //   729: invokevirtual m_146908_ : ()F
    //   732: invokevirtual m_5616_ : (F)V
    //   735: aload #43
    //   737: aload #43
    //   739: invokevirtual m_146908_ : ()F
    //   742: putfield f_19859_ : F
    //   745: aload #43
    //   747: aload #43
    //   749: invokevirtual m_146909_ : ()F
    //   752: putfield f_19860_ : F
    //   755: aload #43
    //   757: instanceof net/minecraft/world/entity/LivingEntity
    //   760: ifeq -> 790
    //   763: aload #43
    //   765: checkcast net/minecraft/world/entity/LivingEntity
    //   768: astore #44
    //   770: aload #44
    //   772: aload #44
    //   774: invokevirtual m_146908_ : ()F
    //   777: putfield f_20884_ : F
    //   780: aload #44
    //   782: aload #44
    //   784: invokevirtual m_146908_ : ()F
    //   787: putfield f_20886_ : F
    //   790: aload #9
    //   792: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   795: ldc 'cnt1'
    //   797: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   800: ldc2_w 100.0
    //   803: dcmpl
    //   804: ifle -> 1232
    //   807: iconst_0
    //   808: istore #8
    //   810: aload #9
    //   812: instanceof net/minecraft/world/entity/Mob
    //   815: ifeq -> 833
    //   818: aload #9
    //   820: checkcast net/minecraft/world/entity/Mob
    //   823: astore #43
    //   825: aload #43
    //   827: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   830: goto -> 834
    //   833: aconst_null
    //   834: instanceof net/minecraft/world/entity/LivingEntity
    //   837: ifeq -> 936
    //   840: aload #9
    //   842: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   845: new net/minecraft/world/phys/Vec3
    //   848: dup
    //   849: aload #9
    //   851: instanceof net/minecraft/world/entity/Mob
    //   854: ifeq -> 872
    //   857: aload #9
    //   859: checkcast net/minecraft/world/entity/Mob
    //   862: astore #44
    //   864: aload #44
    //   866: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   869: goto -> 873
    //   872: aconst_null
    //   873: invokevirtual m_20185_ : ()D
    //   876: aload #9
    //   878: instanceof net/minecraft/world/entity/Mob
    //   881: ifeq -> 899
    //   884: aload #9
    //   886: checkcast net/minecraft/world/entity/Mob
    //   889: astore #44
    //   891: aload #44
    //   893: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   896: goto -> 900
    //   899: aconst_null
    //   900: invokevirtual m_20186_ : ()D
    //   903: aload #9
    //   905: instanceof net/minecraft/world/entity/Mob
    //   908: ifeq -> 926
    //   911: aload #9
    //   913: checkcast net/minecraft/world/entity/Mob
    //   916: astore #44
    //   918: aload #44
    //   920: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   923: goto -> 927
    //   926: aconst_null
    //   927: invokevirtual m_20189_ : ()D
    //   930: invokespecial <init> : (DDD)V
    //   933: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   936: aload #9
    //   938: invokevirtual m_146908_ : ()F
    //   941: f2d
    //   942: dstore #18
    //   944: aload #9
    //   946: invokevirtual m_146909_ : ()F
    //   949: f2d
    //   950: dstore #36
    //   952: aload #9
    //   954: astore #43
    //   956: aload #43
    //   958: dload #18
    //   960: d2f
    //   961: invokevirtual m_146922_ : (F)V
    //   964: aload #43
    //   966: dload #36
    //   968: ldc2_w 67.5
    //   971: invokestatic max : (DD)D
    //   974: d2f
    //   975: invokevirtual m_146926_ : (F)V
    //   978: aload #43
    //   980: aload #43
    //   982: invokevirtual m_146908_ : ()F
    //   985: invokevirtual m_5618_ : (F)V
    //   988: aload #43
    //   990: aload #43
    //   992: invokevirtual m_146908_ : ()F
    //   995: invokevirtual m_5616_ : (F)V
    //   998: aload #43
    //   1000: aload #43
    //   1002: invokevirtual m_146908_ : ()F
    //   1005: putfield f_19859_ : F
    //   1008: aload #43
    //   1010: aload #43
    //   1012: invokevirtual m_146909_ : ()F
    //   1015: putfield f_19860_ : F
    //   1018: aload #43
    //   1020: instanceof net/minecraft/world/entity/LivingEntity
    //   1023: ifeq -> 1053
    //   1026: aload #43
    //   1028: checkcast net/minecraft/world/entity/LivingEntity
    //   1031: astore #44
    //   1033: aload #44
    //   1035: aload #44
    //   1037: invokevirtual m_146908_ : ()F
    //   1040: putfield f_20884_ : F
    //   1043: aload #44
    //   1045: aload #44
    //   1047: invokevirtual m_146908_ : ()F
    //   1050: putfield f_20886_ : F
    //   1053: aload #7
    //   1055: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1058: ldc 'x_power'
    //   1060: aload #9
    //   1062: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1065: getfield f_82479_ : D
    //   1068: ldc2_w 1.5
    //   1071: dmul
    //   1072: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1075: aload #7
    //   1077: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1080: ldc 'y_power'
    //   1082: aload #9
    //   1084: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1087: getfield f_82480_ : D
    //   1090: ldc2_w 1.5
    //   1093: dmul
    //   1094: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1097: aload #7
    //   1099: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1102: ldc 'z_power'
    //   1104: aload #9
    //   1106: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1109: getfield f_82481_ : D
    //   1112: ldc2_w 1.5
    //   1115: dmul
    //   1116: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1119: aload #9
    //   1121: astore #43
    //   1123: aload #43
    //   1125: dload #18
    //   1127: d2f
    //   1128: invokevirtual m_146922_ : (F)V
    //   1131: aload #43
    //   1133: dload #36
    //   1135: d2f
    //   1136: invokevirtual m_146926_ : (F)V
    //   1139: aload #43
    //   1141: aload #43
    //   1143: invokevirtual m_146908_ : ()F
    //   1146: invokevirtual m_5618_ : (F)V
    //   1149: aload #43
    //   1151: aload #43
    //   1153: invokevirtual m_146908_ : ()F
    //   1156: invokevirtual m_5616_ : (F)V
    //   1159: aload #43
    //   1161: aload #43
    //   1163: invokevirtual m_146908_ : ()F
    //   1166: putfield f_19859_ : F
    //   1169: aload #43
    //   1171: aload #43
    //   1173: invokevirtual m_146909_ : ()F
    //   1176: putfield f_19860_ : F
    //   1179: aload #43
    //   1181: instanceof net/minecraft/world/entity/LivingEntity
    //   1184: ifeq -> 1214
    //   1187: aload #43
    //   1189: checkcast net/minecraft/world/entity/LivingEntity
    //   1192: astore #44
    //   1194: aload #44
    //   1196: aload #44
    //   1198: invokevirtual m_146908_ : ()F
    //   1201: putfield f_20884_ : F
    //   1204: aload #44
    //   1206: aload #44
    //   1208: invokevirtual m_146908_ : ()F
    //   1211: putfield f_20886_ : F
    //   1214: goto -> 1232
    //   1217: iconst_0
    //   1218: istore #8
    //   1220: goto -> 1232
    //   1223: iconst_0
    //   1224: istore #8
    //   1226: goto -> 1232
    //   1229: iconst_0
    //   1230: istore #8
    //   1232: iload #8
    //   1234: ifne -> 1297
    //   1237: aload #7
    //   1239: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1242: ldc 'cnt_life'
    //   1244: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1247: ldc2_w 60.0
    //   1250: dcmpl
    //   1251: ifle -> 1297
    //   1254: aload #7
    //   1256: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1259: ldc 'cnt_life'
    //   1261: ldc2_w 100.0
    //   1264: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1267: aload #7
    //   1269: instanceof net/mcreator/jujutsucraft/entity/MeteorEntity
    //   1272: ifeq -> 1297
    //   1275: aload #7
    //   1277: checkcast net/mcreator/jujutsucraft/entity/MeteorEntity
    //   1280: astore #43
    //   1282: aload #43
    //   1284: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1287: getstatic net/mcreator/jujutsucraft/entity/MeteorEntity.DATA_mode : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1290: iconst_1
    //   1291: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   1294: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   1297: aload #7
    //   1299: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1302: ldc 'cnt_life'
    //   1304: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1307: ldc2_w 5.0
    //   1310: drem
    //   1311: dconst_1
    //   1312: dcmpl
    //   1313: ifne -> 1394
    //   1316: aload #7
    //   1318: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1321: ldc_w 'BlockRange'
    //   1324: ldc2_w 24.0
    //   1327: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1330: aload #7
    //   1332: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1335: ldc_w 'BlockDamage'
    //   1338: ldc2_w 15.0
    //   1341: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1344: aload #7
    //   1346: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1349: ldc_w 'knockback'
    //   1352: ldc2_w -1.0
    //   1355: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1358: aload #7
    //   1360: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1363: ldc_w 'effect'
    //   1366: ldc2_w 3.0
    //   1369: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1372: aload #7
    //   1374: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1377: ldc_w 'noParticle'
    //   1380: iconst_1
    //   1381: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1384: aload_0
    //   1385: dload_1
    //   1386: dload_3
    //   1387: dload #5
    //   1389: aload #7
    //   1391: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1394: new net/minecraft/world/phys/Vec3
    //   1397: dup
    //   1398: dload_1
    //   1399: dload_3
    //   1400: dload #5
    //   1402: invokespecial <init> : (DDD)V
    //   1405: astore #43
    //   1407: aload_0
    //   1408: ldc net/minecraft/world/entity/Entity
    //   1410: new net/minecraft/world/phys/AABB
    //   1413: dup
    //   1414: aload #43
    //   1416: aload #43
    //   1418: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1421: ldc2_w 24.0
    //   1424: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1427: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1432: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1437: astore #44
    //   1439: aload #44
    //   1441: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1446: astore #45
    //   1448: aload #45
    //   1450: invokeinterface hasNext : ()Z
    //   1455: ifeq -> 1626
    //   1458: aload #45
    //   1460: invokeinterface next : ()Ljava/lang/Object;
    //   1465: checkcast net/minecraft/world/entity/Entity
    //   1468: astore #46
    //   1470: aload #7
    //   1472: aload #46
    //   1474: if_acmpeq -> 1623
    //   1477: aload #46
    //   1479: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1482: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1485: new net/minecraft/resources/ResourceLocation
    //   1488: dup
    //   1489: ldc_w 'forge:no_living'
    //   1492: invokespecial <init> : (Ljava/lang/String;)V
    //   1495: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1498: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1501: ifeq -> 1623
    //   1504: aload #46
    //   1506: invokevirtual m_20185_ : ()D
    //   1509: aload #7
    //   1511: invokevirtual m_20185_ : ()D
    //   1514: dsub
    //   1515: dstore #22
    //   1517: aload #46
    //   1519: invokevirtual m_20186_ : ()D
    //   1522: aload #7
    //   1524: invokevirtual m_20186_ : ()D
    //   1527: dsub
    //   1528: dstore #40
    //   1530: aload #46
    //   1532: invokevirtual m_20189_ : ()D
    //   1535: aload #7
    //   1537: invokevirtual m_20189_ : ()D
    //   1540: dsub
    //   1541: dstore #34
    //   1543: dload #22
    //   1545: dload #22
    //   1547: dmul
    //   1548: dload #40
    //   1550: dload #40
    //   1552: dmul
    //   1553: dadd
    //   1554: dload #34
    //   1556: dload #34
    //   1558: dmul
    //   1559: dadd
    //   1560: invokestatic sqrt : (D)D
    //   1563: dstore #20
    //   1565: dload #20
    //   1567: dconst_0
    //   1568: dcmpl
    //   1569: ifeq -> 1605
    //   1572: dload #22
    //   1574: dload #20
    //   1576: ddiv
    //   1577: ldc2_w 3.0
    //   1580: dmul
    //   1581: dstore #22
    //   1583: dload #40
    //   1585: dload #20
    //   1587: ddiv
    //   1588: ldc2_w 3.0
    //   1591: dmul
    //   1592: dstore #40
    //   1594: dload #34
    //   1596: dload #20
    //   1598: ddiv
    //   1599: ldc2_w 3.0
    //   1602: dmul
    //   1603: dstore #34
    //   1605: aload #46
    //   1607: new net/minecraft/world/phys/Vec3
    //   1610: dup
    //   1611: dload #22
    //   1613: dload #40
    //   1615: dload #34
    //   1617: invokespecial <init> : (DDD)V
    //   1620: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1623: goto -> 1448
    //   1626: iconst_0
    //   1627: istore #43
    //   1629: iload #43
    //   1631: ldc_w 4.0
    //   1634: aload #7
    //   1636: invokevirtual m_20206_ : ()F
    //   1639: fmul
    //   1640: f2i
    //   1641: if_icmpge -> 1916
    //   1644: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1647: dconst_0
    //   1648: ldc2_w 360.0
    //   1651: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1654: invokestatic toRadians : (D)D
    //   1657: dstore #18
    //   1659: aload #7
    //   1661: invokevirtual m_146909_ : ()F
    //   1664: f2d
    //   1665: invokestatic toRadians : (D)D
    //   1668: dstore #36
    //   1670: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1673: ldc2_w 0.5
    //   1676: dconst_1
    //   1677: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1680: dstore #10
    //   1682: aload #7
    //   1684: invokevirtual m_20185_ : ()D
    //   1687: dload #18
    //   1689: invokestatic cos : (D)D
    //   1692: dload #36
    //   1694: invokestatic cos : (D)D
    //   1697: dmul
    //   1698: dload #10
    //   1700: dmul
    //   1701: aload #7
    //   1703: invokevirtual m_20205_ : ()F
    //   1706: f2d
    //   1707: dmul
    //   1708: dadd
    //   1709: dstore #12
    //   1711: aload #7
    //   1713: invokevirtual m_20186_ : ()D
    //   1716: ldc2_w 0.5
    //   1719: aload #7
    //   1721: invokevirtual m_20206_ : ()F
    //   1724: f2d
    //   1725: dmul
    //   1726: dadd
    //   1727: dload #36
    //   1729: invokestatic sin : (D)D
    //   1732: ldc2_w -1.0
    //   1735: dmul
    //   1736: dload #10
    //   1738: dmul
    //   1739: aload #7
    //   1741: invokevirtual m_20205_ : ()F
    //   1744: f2d
    //   1745: dmul
    //   1746: dadd
    //   1747: dstore #38
    //   1749: aload #7
    //   1751: invokevirtual m_20189_ : ()D
    //   1754: dload #18
    //   1756: invokestatic sin : (D)D
    //   1759: dload #36
    //   1761: invokestatic cos : (D)D
    //   1764: dmul
    //   1765: dload #10
    //   1767: dmul
    //   1768: aload #7
    //   1770: invokevirtual m_20205_ : ()F
    //   1773: f2d
    //   1774: dmul
    //   1775: dadd
    //   1776: dstore #14
    //   1778: dload #38
    //   1780: dload #10
    //   1782: ldc2_w 0.5
    //   1785: dsub
    //   1786: ldc2_w 2.0
    //   1789: dmul
    //   1790: aload #7
    //   1792: invokevirtual m_20206_ : ()F
    //   1795: f2d
    //   1796: dmul
    //   1797: dsub
    //   1798: dstore #38
    //   1800: aload_0
    //   1801: aload #7
    //   1803: invokevirtual m_20205_ : ()F
    //   1806: f2d
    //   1807: ldc2_w 0.25
    //   1810: dmul
    //   1811: dconst_1
    //   1812: dconst_0
    //   1813: dconst_1
    //   1814: dload #12
    //   1816: dload #12
    //   1818: dload #18
    //   1820: ldc2_w 90.0
    //   1823: invokestatic toRadians : (D)D
    //   1826: dadd
    //   1827: invokestatic cos : (D)D
    //   1830: dload #36
    //   1832: invokestatic cos : (D)D
    //   1835: dmul
    //   1836: dload #10
    //   1838: dmul
    //   1839: aload #7
    //   1841: invokevirtual m_20205_ : ()F
    //   1844: f2d
    //   1845: dmul
    //   1846: dadd
    //   1847: dload #38
    //   1849: dload #38
    //   1851: dload #36
    //   1853: invokestatic sin : (D)D
    //   1856: ldc2_w -1.0
    //   1859: dmul
    //   1860: dload #10
    //   1862: dmul
    //   1863: aload #7
    //   1865: invokevirtual m_20205_ : ()F
    //   1868: f2d
    //   1869: dmul
    //   1870: dadd
    //   1871: dload #14
    //   1873: dload #14
    //   1875: dload #18
    //   1877: ldc2_w 90.0
    //   1880: invokestatic toRadians : (D)D
    //   1883: dadd
    //   1884: invokestatic sin : (D)D
    //   1887: dload #36
    //   1889: invokestatic cos : (D)D
    //   1892: dmul
    //   1893: dload #10
    //   1895: dmul
    //   1896: aload #7
    //   1898: invokevirtual m_20205_ : ()F
    //   1901: f2d
    //   1902: dmul
    //   1903: dadd
    //   1904: ldc_w 'minecraft:flame'
    //   1907: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1910: iinc #43, 1
    //   1913: goto -> 1629
    //   1916: iconst_0
    //   1917: istore #43
    //   1919: iload #43
    //   1921: ldc_w 4.0
    //   1924: aload #7
    //   1926: invokevirtual m_20206_ : ()F
    //   1929: fmul
    //   1930: f2i
    //   1931: if_icmpge -> 2206
    //   1934: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1937: dconst_0
    //   1938: ldc2_w 360.0
    //   1941: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1944: invokestatic toRadians : (D)D
    //   1947: dstore #18
    //   1949: aload #7
    //   1951: invokevirtual m_146909_ : ()F
    //   1954: f2d
    //   1955: invokestatic toRadians : (D)D
    //   1958: dstore #36
    //   1960: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1963: ldc2_w 0.5
    //   1966: dconst_1
    //   1967: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1970: dstore #10
    //   1972: aload #7
    //   1974: invokevirtual m_20185_ : ()D
    //   1977: dload #18
    //   1979: invokestatic cos : (D)D
    //   1982: dload #36
    //   1984: invokestatic cos : (D)D
    //   1987: dmul
    //   1988: dload #10
    //   1990: dmul
    //   1991: aload #7
    //   1993: invokevirtual m_20205_ : ()F
    //   1996: f2d
    //   1997: dmul
    //   1998: dadd
    //   1999: dstore #12
    //   2001: aload #7
    //   2003: invokevirtual m_20186_ : ()D
    //   2006: ldc2_w 0.5
    //   2009: aload #7
    //   2011: invokevirtual m_20206_ : ()F
    //   2014: f2d
    //   2015: dmul
    //   2016: dsub
    //   2017: dload #36
    //   2019: invokestatic sin : (D)D
    //   2022: ldc2_w -1.0
    //   2025: dmul
    //   2026: dload #10
    //   2028: dmul
    //   2029: aload #7
    //   2031: invokevirtual m_20205_ : ()F
    //   2034: f2d
    //   2035: dmul
    //   2036: dadd
    //   2037: dstore #38
    //   2039: aload #7
    //   2041: invokevirtual m_20189_ : ()D
    //   2044: dload #18
    //   2046: invokestatic sin : (D)D
    //   2049: dload #36
    //   2051: invokestatic cos : (D)D
    //   2054: dmul
    //   2055: dload #10
    //   2057: dmul
    //   2058: aload #7
    //   2060: invokevirtual m_20205_ : ()F
    //   2063: f2d
    //   2064: dmul
    //   2065: dadd
    //   2066: dstore #14
    //   2068: dload #38
    //   2070: dload #10
    //   2072: ldc2_w 0.5
    //   2075: dsub
    //   2076: ldc2_w 2.0
    //   2079: dmul
    //   2080: aload #7
    //   2082: invokevirtual m_20206_ : ()F
    //   2085: f2d
    //   2086: dmul
    //   2087: dadd
    //   2088: dstore #38
    //   2090: aload_0
    //   2091: aload #7
    //   2093: invokevirtual m_20205_ : ()F
    //   2096: f2d
    //   2097: ldc2_w 0.25
    //   2100: dmul
    //   2101: dconst_1
    //   2102: dconst_0
    //   2103: dconst_1
    //   2104: dload #12
    //   2106: dload #12
    //   2108: dload #18
    //   2110: ldc2_w 90.0
    //   2113: invokestatic toRadians : (D)D
    //   2116: dadd
    //   2117: invokestatic cos : (D)D
    //   2120: dload #36
    //   2122: invokestatic cos : (D)D
    //   2125: dmul
    //   2126: dload #10
    //   2128: dmul
    //   2129: aload #7
    //   2131: invokevirtual m_20205_ : ()F
    //   2134: f2d
    //   2135: dmul
    //   2136: dadd
    //   2137: dload #38
    //   2139: dload #38
    //   2141: dload #36
    //   2143: invokestatic sin : (D)D
    //   2146: ldc2_w -1.0
    //   2149: dmul
    //   2150: dload #10
    //   2152: dmul
    //   2153: aload #7
    //   2155: invokevirtual m_20205_ : ()F
    //   2158: f2d
    //   2159: dmul
    //   2160: dadd
    //   2161: dload #14
    //   2163: dload #14
    //   2165: dload #18
    //   2167: ldc2_w 90.0
    //   2170: invokestatic toRadians : (D)D
    //   2173: dadd
    //   2174: invokestatic sin : (D)D
    //   2177: dload #36
    //   2179: invokestatic cos : (D)D
    //   2182: dmul
    //   2183: dload #10
    //   2185: dmul
    //   2186: aload #7
    //   2188: invokevirtual m_20205_ : ()F
    //   2191: f2d
    //   2192: dmul
    //   2193: dadd
    //   2194: ldc_w 'minecraft:flame'
    //   2197: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   2200: iinc #43, 1
    //   2203: goto -> 1919
    //   2206: aload #7
    //   2208: instanceof net/mcreator/jujutsucraft/entity/MeteorEntity
    //   2211: ifeq -> 2241
    //   2214: aload #7
    //   2216: checkcast net/mcreator/jujutsucraft/entity/MeteorEntity
    //   2219: astore #42
    //   2221: aload #42
    //   2223: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   2226: getstatic net/mcreator/jujutsucraft/entity/MeteorEntity.DATA_mode : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   2229: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   2232: checkcast java/lang/Integer
    //   2235: invokevirtual intValue : ()I
    //   2238: goto -> 2242
    //   2241: iconst_0
    //   2242: ifeq -> 5099
    //   2245: ldc2_w 22.5
    //   2248: aload #7
    //   2250: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2253: ldc 'cnt_life'
    //   2255: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2258: ldc2_w 100.0
    //   2261: dsub
    //   2262: dsub
    //   2263: dconst_0
    //   2264: dcmpl
    //   2265: ifle -> 2388
    //   2268: aload #7
    //   2270: astore #43
    //   2272: aload #43
    //   2274: aload #7
    //   2276: invokevirtual m_146908_ : ()F
    //   2279: f2d
    //   2280: dconst_0
    //   2281: ldc2_w 22.5
    //   2284: aload #7
    //   2286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2289: ldc 'cnt_life'
    //   2291: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2294: ldc2_w 100.0
    //   2297: dsub
    //   2298: dsub
    //   2299: invokestatic max : (DD)D
    //   2302: dadd
    //   2303: d2f
    //   2304: invokevirtual m_146922_ : (F)V
    //   2307: aload #43
    //   2309: fconst_0
    //   2310: invokevirtual m_146926_ : (F)V
    //   2313: aload #43
    //   2315: aload #43
    //   2317: invokevirtual m_146908_ : ()F
    //   2320: invokevirtual m_5618_ : (F)V
    //   2323: aload #43
    //   2325: aload #43
    //   2327: invokevirtual m_146908_ : ()F
    //   2330: invokevirtual m_5616_ : (F)V
    //   2333: aload #43
    //   2335: aload #43
    //   2337: invokevirtual m_146908_ : ()F
    //   2340: putfield f_19859_ : F
    //   2343: aload #43
    //   2345: aload #43
    //   2347: invokevirtual m_146909_ : ()F
    //   2350: putfield f_19860_ : F
    //   2353: aload #43
    //   2355: instanceof net/minecraft/world/entity/LivingEntity
    //   2358: ifeq -> 2388
    //   2361: aload #43
    //   2363: checkcast net/minecraft/world/entity/LivingEntity
    //   2366: astore #44
    //   2368: aload #44
    //   2370: aload #44
    //   2372: invokevirtual m_146908_ : ()F
    //   2375: putfield f_20884_ : F
    //   2378: aload #44
    //   2380: aload #44
    //   2382: invokevirtual m_146908_ : ()F
    //   2385: putfield f_20886_ : F
    //   2388: aload #7
    //   2390: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2393: ldc 'x_power'
    //   2395: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2398: dstore #30
    //   2400: aload #7
    //   2402: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2405: ldc 'y_power'
    //   2407: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2410: dstore #26
    //   2412: aload #7
    //   2414: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2417: ldc 'z_power'
    //   2419: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2422: dstore #28
    //   2424: aload #7
    //   2426: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2429: ldc 'cnt_life'
    //   2431: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2434: ldc2_w 200.0
    //   2437: dcmpg
    //   2438: ifge -> 3172
    //   2441: aload #7
    //   2443: new net/minecraft/world/phys/Vec3
    //   2446: dup
    //   2447: dload #30
    //   2449: dload #26
    //   2451: dload #28
    //   2453: invokespecial <init> : (DDD)V
    //   2456: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2459: dload #30
    //   2461: dload #30
    //   2463: dmul
    //   2464: dload #26
    //   2466: dload #26
    //   2468: dmul
    //   2469: dadd
    //   2470: dload #28
    //   2472: dload #28
    //   2474: dmul
    //   2475: dadd
    //   2476: invokestatic sqrt : (D)D
    //   2479: dstore #20
    //   2481: dload #20
    //   2483: dconst_1
    //   2484: dcmpl
    //   2485: ifle -> 2512
    //   2488: dload #30
    //   2490: dload #20
    //   2492: ddiv
    //   2493: dstore #30
    //   2495: dload #26
    //   2497: dload #20
    //   2499: ddiv
    //   2500: dstore #26
    //   2502: dload #28
    //   2504: dload #20
    //   2506: ddiv
    //   2507: dstore #28
    //   2509: goto -> 2515
    //   2512: dconst_1
    //   2513: dstore #20
    //   2515: aload #7
    //   2517: invokevirtual m_20185_ : ()D
    //   2520: dstore #12
    //   2522: aload #7
    //   2524: invokevirtual m_20186_ : ()D
    //   2527: dstore #38
    //   2529: aload #7
    //   2531: invokevirtual m_20189_ : ()D
    //   2534: dstore #14
    //   2536: iconst_0
    //   2537: istore #43
    //   2539: iload #43
    //   2541: dload #20
    //   2543: invokestatic round : (D)J
    //   2546: l2i
    //   2547: if_icmpge -> 2970
    //   2550: dload #16
    //   2552: dconst_1
    //   2553: dadd
    //   2554: dstore #16
    //   2556: dload #16
    //   2558: dconst_0
    //   2559: dcmpl
    //   2560: ifle -> 2661
    //   2563: ldc2_w 3.0
    //   2566: dload #32
    //   2568: dmul
    //   2569: ldc2_w -0.5
    //   2572: dmul
    //   2573: dstore #16
    //   2575: aload #7
    //   2577: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2580: ldc_w 'Damage'
    //   2583: ldc2_w 50.0
    //   2586: dload #24
    //   2588: dmul
    //   2589: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2592: aload #7
    //   2594: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2597: ldc_w 'Range'
    //   2600: ldc2_w 3.0
    //   2603: dload #32
    //   2605: dmul
    //   2606: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2609: aload #7
    //   2611: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2614: ldc_w 'knockback'
    //   2617: ldc2_w 2.0
    //   2620: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2623: aload #7
    //   2625: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2628: ldc_w 'effect'
    //   2631: ldc2_w 3.0
    //   2634: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2637: aload #7
    //   2639: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2642: ldc_w 'attack'
    //   2645: iconst_0
    //   2646: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2649: aload_0
    //   2650: dload #12
    //   2652: dload #38
    //   2654: dload #14
    //   2656: aload #7
    //   2658: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2661: aload #7
    //   2663: invokevirtual m_5830_ : ()Z
    //   2666: ifne -> 2712
    //   2669: aload_0
    //   2670: aload #7
    //   2672: invokevirtual m_20185_ : ()D
    //   2675: dload #30
    //   2677: dadd
    //   2678: aload #7
    //   2680: invokevirtual m_20186_ : ()D
    //   2683: dload #26
    //   2685: dadd
    //   2686: aload #7
    //   2688: invokevirtual m_20189_ : ()D
    //   2691: dload #28
    //   2693: dadd
    //   2694: aload #7
    //   2696: invokevirtual m_20206_ : ()F
    //   2699: f2d
    //   2700: aload #7
    //   2702: invokevirtual m_20205_ : ()F
    //   2705: f2d
    //   2706: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2709: ifeq -> 2874
    //   2712: aload #7
    //   2714: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2717: ldc_w 'BlockRange'
    //   2720: ldc2_w 2.0
    //   2723: dload #32
    //   2725: dmul
    //   2726: ldc2_w 24.0
    //   2729: invokestatic min : (DD)D
    //   2732: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2735: aload #7
    //   2737: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2740: ldc_w 'BlockDamage'
    //   2743: ldc2_w 15.0
    //   2746: dload #24
    //   2748: dmul
    //   2749: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2752: aload #7
    //   2754: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2757: ldc_w 'effect'
    //   2760: ldc2_w 3.0
    //   2763: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2766: aload #7
    //   2768: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2771: ldc_w 'noParticle'
    //   2774: iconst_1
    //   2775: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2778: aload #7
    //   2780: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2783: ldc_w 'noEffect'
    //   2786: iconst_1
    //   2787: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2790: aload_0
    //   2791: aload #7
    //   2793: invokevirtual m_20185_ : ()D
    //   2796: dload #30
    //   2798: dadd
    //   2799: aload #7
    //   2801: invokevirtual m_20186_ : ()D
    //   2804: dload #26
    //   2806: dadd
    //   2807: aload #7
    //   2809: invokevirtual m_20189_ : ()D
    //   2812: dload #28
    //   2814: dadd
    //   2815: aload #7
    //   2817: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2820: aload_0
    //   2821: aload #7
    //   2823: invokevirtual m_20185_ : ()D
    //   2826: dload #30
    //   2828: dadd
    //   2829: aload #7
    //   2831: invokevirtual m_20186_ : ()D
    //   2834: dload #26
    //   2836: dadd
    //   2837: aload #7
    //   2839: invokevirtual m_20189_ : ()D
    //   2842: dload #28
    //   2844: dadd
    //   2845: aload #7
    //   2847: invokevirtual m_20206_ : ()F
    //   2850: f2d
    //   2851: ldc2_w 0.5
    //   2854: dmul
    //   2855: aload #7
    //   2857: invokevirtual m_20205_ : ()F
    //   2860: f2d
    //   2861: ldc2_w 0.5
    //   2864: dmul
    //   2865: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2868: ifeq -> 2964
    //   2871: goto -> 2970
    //   2874: aload #7
    //   2876: astore #44
    //   2878: aload #44
    //   2880: aload #7
    //   2882: invokevirtual m_20185_ : ()D
    //   2885: dload #30
    //   2887: dadd
    //   2888: aload #7
    //   2890: invokevirtual m_20186_ : ()D
    //   2893: dload #26
    //   2895: dadd
    //   2896: aload #7
    //   2898: invokevirtual m_20189_ : ()D
    //   2901: dload #28
    //   2903: dadd
    //   2904: invokevirtual m_6021_ : (DDD)V
    //   2907: aload #44
    //   2909: instanceof net/minecraft/server/level/ServerPlayer
    //   2912: ifeq -> 2964
    //   2915: aload #44
    //   2917: checkcast net/minecraft/server/level/ServerPlayer
    //   2920: astore #45
    //   2922: aload #45
    //   2924: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2927: aload #7
    //   2929: invokevirtual m_20185_ : ()D
    //   2932: dload #30
    //   2934: dadd
    //   2935: aload #7
    //   2937: invokevirtual m_20186_ : ()D
    //   2940: dload #26
    //   2942: dadd
    //   2943: aload #7
    //   2945: invokevirtual m_20189_ : ()D
    //   2948: dload #28
    //   2950: dadd
    //   2951: aload #44
    //   2953: invokevirtual m_146908_ : ()F
    //   2956: aload #44
    //   2958: invokevirtual m_146909_ : ()F
    //   2961: invokevirtual m_9774_ : (DDDFF)V
    //   2964: iinc #43, 1
    //   2967: goto -> 2539
    //   2970: aload #7
    //   2972: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2975: ldc_w 'Damage'
    //   2978: ldc2_w 50.0
    //   2981: dload #24
    //   2983: dmul
    //   2984: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2987: aload #7
    //   2989: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2992: ldc_w 'Range'
    //   2995: ldc2_w 3.0
    //   2998: dload #32
    //   3000: dmul
    //   3001: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3004: aload #7
    //   3006: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3009: ldc_w 'knockback'
    //   3012: ldc2_w 2.0
    //   3015: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3018: aload #7
    //   3020: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3023: ldc_w 'effect'
    //   3026: ldc2_w 3.0
    //   3029: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3032: aload #7
    //   3034: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3037: ldc_w 'attack'
    //   3040: iconst_0
    //   3041: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3044: aload_0
    //   3045: dload #12
    //   3047: dload #38
    //   3049: dload #14
    //   3051: aload #7
    //   3053: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3056: iconst_0
    //   3057: istore #43
    //   3059: iload #43
    //   3061: bipush #36
    //   3063: if_icmpge -> 3172
    //   3066: aload_0
    //   3067: dconst_1
    //   3068: ldc2_w 90.0
    //   3071: dconst_0
    //   3072: ldc2_w 4.0
    //   3075: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   3078: ldc2_w 4.0
    //   3081: ldc2_w 4.0
    //   3084: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   3087: dload #12
    //   3089: dload #12
    //   3091: dload #38
    //   3093: dload #38
    //   3095: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   3098: dconst_0
    //   3099: dconst_1
    //   3100: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   3103: dadd
    //   3104: dconst_0
    //   3105: dload #14
    //   3107: dload #14
    //   3109: ldc_w 'flame'
    //   3112: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   3115: aload_0
    //   3116: dconst_1
    //   3117: ldc2_w 90.0
    //   3120: dconst_0
    //   3121: dconst_1
    //   3122: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   3125: ldc2_w 2.0
    //   3128: ldc2_w 4.0
    //   3131: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   3134: dload #12
    //   3136: dload #12
    //   3138: dload #38
    //   3140: dload #38
    //   3142: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   3145: ldc2_w 0.05
    //   3148: ldc2_w 0.25
    //   3151: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   3154: dadd
    //   3155: dconst_0
    //   3156: dload #14
    //   3158: dload #14
    //   3160: ldc_w 'jujutsucraft:particle_flame'
    //   3163: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   3166: iinc #43, 1
    //   3169: goto -> 3059
    //   3172: aload #7
    //   3174: invokevirtual m_5830_ : ()Z
    //   3177: ifne -> 3248
    //   3180: aload_0
    //   3181: aload #7
    //   3183: invokevirtual m_20185_ : ()D
    //   3186: dload #30
    //   3188: dadd
    //   3189: aload #7
    //   3191: invokevirtual m_20186_ : ()D
    //   3194: dload #26
    //   3196: dadd
    //   3197: aload #7
    //   3199: invokevirtual m_20189_ : ()D
    //   3202: dload #28
    //   3204: dadd
    //   3205: aload #7
    //   3207: invokevirtual m_20206_ : ()F
    //   3210: f2d
    //   3211: aload #7
    //   3213: invokevirtual m_20205_ : ()F
    //   3216: f2d
    //   3217: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   3220: ifne -> 3248
    //   3223: aload #7
    //   3225: invokevirtual m_6084_ : ()Z
    //   3228: ifeq -> 3248
    //   3231: aload #7
    //   3233: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3236: ldc 'cnt_life'
    //   3238: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3241: ldc2_w 200.0
    //   3244: dcmpl
    //   3245: iflt -> 5099
    //   3248: aload #7
    //   3250: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3253: ldc 'cnt_life'
    //   3255: aload #7
    //   3257: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3260: ldc 'cnt_life'
    //   3262: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3265: ldc2_w 200.0
    //   3268: invokestatic max : (DD)D
    //   3271: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3274: aload #7
    //   3276: invokevirtual m_20205_ : ()F
    //   3279: f2d
    //   3280: ldc2_w 0.5
    //   3283: dmul
    //   3284: dstore #10
    //   3286: aload #7
    //   3288: invokevirtual m_20185_ : ()D
    //   3291: dload #30
    //   3293: dload #10
    //   3295: dmul
    //   3296: dadd
    //   3297: dstore #12
    //   3299: aload #7
    //   3301: invokevirtual m_20186_ : ()D
    //   3304: dload #26
    //   3306: dload #10
    //   3308: dmul
    //   3309: dadd
    //   3310: dstore #38
    //   3312: aload #7
    //   3314: invokevirtual m_20189_ : ()D
    //   3317: dload #28
    //   3319: dload #10
    //   3321: dmul
    //   3322: dadd
    //   3323: dstore #14
    //   3325: aload #7
    //   3327: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3330: ldc 'cnt_life'
    //   3332: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3335: ldc2_w 240.0
    //   3338: dcmpg
    //   3339: ifge -> 5066
    //   3342: aload_0
    //   3343: instanceof net/minecraft/server/level/ServerLevel
    //   3346: ifeq -> 3395
    //   3349: aload_0
    //   3350: checkcast net/minecraft/server/level/ServerLevel
    //   3353: astore #43
    //   3355: aload #43
    //   3357: getstatic net/minecraft/core/particles/ParticleTypes.f_123744_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   3360: dload #12
    //   3362: dload #38
    //   3364: dload #14
    //   3366: ldc2_w 8.0
    //   3369: dload #24
    //   3371: dmul
    //   3372: dload #32
    //   3374: dmul
    //   3375: d2i
    //   3376: dconst_1
    //   3377: dload #32
    //   3379: dmul
    //   3380: dconst_1
    //   3381: dload #32
    //   3383: dmul
    //   3384: dconst_1
    //   3385: dload #32
    //   3387: dmul
    //   3388: ldc2_w 2.0
    //   3391: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3394: pop
    //   3395: aload_0
    //   3396: instanceof net/minecraft/server/level/ServerLevel
    //   3399: ifeq -> 3454
    //   3402: aload_0
    //   3403: checkcast net/minecraft/server/level/ServerLevel
    //   3406: astore #43
    //   3408: aload #43
    //   3410: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_FLAME : Lnet/minecraftforge/registries/RegistryObject;
    //   3413: invokevirtual get : ()Ljava/lang/Object;
    //   3416: checkcast net/minecraft/core/particles/SimpleParticleType
    //   3419: dload #12
    //   3421: dload #38
    //   3423: dload #14
    //   3425: ldc2_w 8.0
    //   3428: dload #24
    //   3430: dmul
    //   3431: dload #32
    //   3433: dmul
    //   3434: d2i
    //   3435: dconst_1
    //   3436: dload #32
    //   3438: dmul
    //   3439: dconst_1
    //   3440: dload #32
    //   3442: dmul
    //   3443: dconst_1
    //   3444: dload #32
    //   3446: dmul
    //   3447: ldc2_w 2.0
    //   3450: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3453: pop
    //   3454: aload #7
    //   3456: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3459: ldc 'cnt_life'
    //   3461: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3464: ldc2_w 10.0
    //   3467: drem
    //   3468: dconst_0
    //   3469: dcmpl
    //   3470: ifne -> 3566
    //   3473: aload #7
    //   3475: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3478: ldc_w 'BlockRange'
    //   3481: ldc2_w 3.0
    //   3484: dload #32
    //   3486: dmul
    //   3487: ldc2_w 32.0
    //   3490: invokestatic min : (DD)D
    //   3493: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3496: aload #7
    //   3498: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3501: ldc_w 'BlockDamage'
    //   3504: ldc2_w 20.0
    //   3507: dload #24
    //   3509: dmul
    //   3510: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3513: aload #7
    //   3515: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3518: ldc_w 'effect'
    //   3521: ldc2_w 3.0
    //   3524: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3527: aload #7
    //   3529: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3532: ldc_w 'noParticle'
    //   3535: iconst_1
    //   3536: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3539: aload #7
    //   3541: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3544: ldc_w 'noEffect'
    //   3547: iconst_1
    //   3548: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3551: aload_0
    //   3552: dload #12
    //   3554: dload #38
    //   3556: dload #14
    //   3558: aload #7
    //   3560: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3563: goto -> 3745
    //   3566: aload #7
    //   3568: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3571: ldc 'cnt_life'
    //   3573: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3576: ldc2_w 208.0
    //   3579: dcmpg
    //   3580: ifgt -> 3745
    //   3583: aload #7
    //   3585: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3588: ldc_w 'BlockRange'
    //   3591: ldc2_w 2.0
    //   3594: dload #32
    //   3596: dmul
    //   3597: ldc2_w 24.0
    //   3600: invokestatic min : (DD)D
    //   3603: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3606: aload #7
    //   3608: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3611: ldc_w 'BlockDamage'
    //   3614: ldc2_w 20.0
    //   3617: dload #24
    //   3619: dmul
    //   3620: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3623: aload #7
    //   3625: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3628: ldc_w 'effect'
    //   3631: ldc2_w 3.0
    //   3634: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3637: aload #7
    //   3639: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3642: ldc_w 'noParticle'
    //   3645: iconst_1
    //   3646: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3649: aload #7
    //   3651: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3654: ldc_w 'noEffect'
    //   3657: iconst_1
    //   3658: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3661: aload_0
    //   3662: dload #12
    //   3664: aload #7
    //   3666: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3669: ldc 'cnt_life'
    //   3671: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3674: ldc2_w 45.0
    //   3677: dmul
    //   3678: invokestatic toRadians : (D)D
    //   3681: invokestatic sin : (D)D
    //   3684: dconst_1
    //   3685: dmul
    //   3686: ldc2_w 3.0
    //   3689: dload #32
    //   3691: dmul
    //   3692: ldc2_w 32.0
    //   3695: invokestatic min : (DD)D
    //   3698: dmul
    //   3699: dadd
    //   3700: dload #38
    //   3702: dload #14
    //   3704: aload #7
    //   3706: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3709: ldc 'cnt_life'
    //   3711: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3714: ldc2_w 45.0
    //   3717: dmul
    //   3718: invokestatic toRadians : (D)D
    //   3721: invokestatic cos : (D)D
    //   3724: dconst_1
    //   3725: dmul
    //   3726: ldc2_w 3.0
    //   3729: dload #32
    //   3731: dmul
    //   3732: ldc2_w 32.0
    //   3735: invokestatic min : (DD)D
    //   3738: dmul
    //   3739: dadd
    //   3740: aload #7
    //   3742: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3745: aload #7
    //   3747: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3750: ldc 'cnt_life'
    //   3752: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3755: ldc2_w 10.0
    //   3758: drem
    //   3759: dconst_0
    //   3760: dcmpl
    //   3761: ifne -> 4963
    //   3764: aload #7
    //   3766: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3769: ldc 'cnt_life'
    //   3771: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3774: ldc2_w 200.0
    //   3777: dcmpl
    //   3778: ifne -> 4886
    //   3781: aload_0
    //   3782: instanceof net/minecraft/server/level/ServerLevel
    //   3785: ifeq -> 3840
    //   3788: aload_0
    //   3789: checkcast net/minecraft/server/level/ServerLevel
    //   3792: astore #43
    //   3794: aload #43
    //   3796: getstatic net/minecraft/core/particles/ParticleTypes.f_123747_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   3799: dload #12
    //   3801: dload #38
    //   3803: dload #14
    //   3805: ldc2_w 20.0
    //   3808: dload #24
    //   3810: dmul
    //   3811: dload #32
    //   3813: dmul
    //   3814: d2i
    //   3815: ldc2_w 2.0
    //   3818: dload #32
    //   3820: dmul
    //   3821: ldc2_w 2.0
    //   3824: dload #32
    //   3826: dmul
    //   3827: ldc2_w 2.0
    //   3830: dload #32
    //   3832: dmul
    //   3833: ldc2_w 2.0
    //   3836: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3839: pop
    //   3840: aload_0
    //   3841: instanceof net/minecraft/server/level/ServerLevel
    //   3844: ifeq -> 3899
    //   3847: aload_0
    //   3848: checkcast net/minecraft/server/level/ServerLevel
    //   3851: astore #43
    //   3853: aload #43
    //   3855: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_FLAME : Lnet/minecraftforge/registries/RegistryObject;
    //   3858: invokevirtual get : ()Ljava/lang/Object;
    //   3861: checkcast net/minecraft/core/particles/SimpleParticleType
    //   3864: dload #12
    //   3866: dload #38
    //   3868: dload #14
    //   3870: ldc2_w 40.0
    //   3873: dload #24
    //   3875: dmul
    //   3876: dload #32
    //   3878: dmul
    //   3879: d2i
    //   3880: dconst_1
    //   3881: dload #32
    //   3883: dmul
    //   3884: dconst_1
    //   3885: dload #32
    //   3887: dmul
    //   3888: dconst_1
    //   3889: dload #32
    //   3891: dmul
    //   3892: ldc2_w 4.0
    //   3895: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3898: pop
    //   3899: aload_0
    //   3900: instanceof net/minecraft/world/level/Level
    //   3903: ifeq -> 4006
    //   3906: aload_0
    //   3907: checkcast net/minecraft/world/level/Level
    //   3910: astore #43
    //   3912: aload #43
    //   3914: invokevirtual m_5776_ : ()Z
    //   3917: ifne -> 3966
    //   3920: aload #43
    //   3922: aconst_null
    //   3923: dload #12
    //   3925: dload #38
    //   3927: dload #14
    //   3929: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3932: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3935: new net/minecraft/resources/ResourceLocation
    //   3938: dup
    //   3939: ldc_w 'entity.lightning_bolt.impact'
    //   3942: invokespecial <init> : (Ljava/lang/String;)V
    //   3945: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3950: checkcast net/minecraft/sounds/SoundEvent
    //   3953: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3956: ldc_w 5.0
    //   3959: fconst_1
    //   3960: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3963: goto -> 4006
    //   3966: aload #43
    //   3968: dload #12
    //   3970: dload #38
    //   3972: dload #14
    //   3974: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3977: new net/minecraft/resources/ResourceLocation
    //   3980: dup
    //   3981: ldc_w 'entity.lightning_bolt.impact'
    //   3984: invokespecial <init> : (Ljava/lang/String;)V
    //   3987: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3992: checkcast net/minecraft/sounds/SoundEvent
    //   3995: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3998: ldc_w 5.0
    //   4001: fconst_1
    //   4002: iconst_0
    //   4003: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   4006: aload_0
    //   4007: instanceof net/minecraft/world/level/Level
    //   4010: ifeq -> 4117
    //   4013: aload_0
    //   4014: checkcast net/minecraft/world/level/Level
    //   4017: astore #43
    //   4019: aload #43
    //   4021: invokevirtual m_5776_ : ()Z
    //   4024: ifne -> 4075
    //   4027: aload #43
    //   4029: aconst_null
    //   4030: dload #12
    //   4032: dload #38
    //   4034: dload #14
    //   4036: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   4039: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4042: new net/minecraft/resources/ResourceLocation
    //   4045: dup
    //   4046: ldc_w 'entity.lightning_bolt.impact'
    //   4049: invokespecial <init> : (Ljava/lang/String;)V
    //   4052: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4057: checkcast net/minecraft/sounds/SoundEvent
    //   4060: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4063: ldc_w 5.0
    //   4066: ldc_w 0.8
    //   4069: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   4072: goto -> 4117
    //   4075: aload #43
    //   4077: dload #12
    //   4079: dload #38
    //   4081: dload #14
    //   4083: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4086: new net/minecraft/resources/ResourceLocation
    //   4089: dup
    //   4090: ldc_w 'entity.lightning_bolt.impact'
    //   4093: invokespecial <init> : (Ljava/lang/String;)V
    //   4096: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4101: checkcast net/minecraft/sounds/SoundEvent
    //   4104: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4107: ldc_w 5.0
    //   4110: ldc_w 0.8
    //   4113: iconst_0
    //   4114: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   4117: aload_0
    //   4118: instanceof net/minecraft/world/level/Level
    //   4121: ifeq -> 4228
    //   4124: aload_0
    //   4125: checkcast net/minecraft/world/level/Level
    //   4128: astore #43
    //   4130: aload #43
    //   4132: invokevirtual m_5776_ : ()Z
    //   4135: ifne -> 4186
    //   4138: aload #43
    //   4140: aconst_null
    //   4141: dload #12
    //   4143: dload #38
    //   4145: dload #14
    //   4147: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   4150: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4153: new net/minecraft/resources/ResourceLocation
    //   4156: dup
    //   4157: ldc_w 'entity.lightning_bolt.impact'
    //   4160: invokespecial <init> : (Ljava/lang/String;)V
    //   4163: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4168: checkcast net/minecraft/sounds/SoundEvent
    //   4171: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4174: ldc_w 5.0
    //   4177: ldc_w 0.9
    //   4180: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   4183: goto -> 4228
    //   4186: aload #43
    //   4188: dload #12
    //   4190: dload #38
    //   4192: dload #14
    //   4194: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4197: new net/minecraft/resources/ResourceLocation
    //   4200: dup
    //   4201: ldc_w 'entity.lightning_bolt.impact'
    //   4204: invokespecial <init> : (Ljava/lang/String;)V
    //   4207: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4212: checkcast net/minecraft/sounds/SoundEvent
    //   4215: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4218: ldc_w 5.0
    //   4221: ldc_w 0.9
    //   4224: iconst_0
    //   4225: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   4228: aload_0
    //   4229: instanceof net/minecraft/world/level/Level
    //   4232: ifeq -> 4335
    //   4235: aload_0
    //   4236: checkcast net/minecraft/world/level/Level
    //   4239: astore #43
    //   4241: aload #43
    //   4243: invokevirtual m_5776_ : ()Z
    //   4246: ifne -> 4295
    //   4249: aload #43
    //   4251: aconst_null
    //   4252: dload #12
    //   4254: dload #38
    //   4256: dload #14
    //   4258: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   4261: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4264: new net/minecraft/resources/ResourceLocation
    //   4267: dup
    //   4268: ldc_w 'jujutsucraft:flame_explode'
    //   4271: invokespecial <init> : (Ljava/lang/String;)V
    //   4274: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4279: checkcast net/minecraft/sounds/SoundEvent
    //   4282: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4285: ldc_w 5.0
    //   4288: fconst_1
    //   4289: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   4292: goto -> 4335
    //   4295: aload #43
    //   4297: dload #12
    //   4299: dload #38
    //   4301: dload #14
    //   4303: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4306: new net/minecraft/resources/ResourceLocation
    //   4309: dup
    //   4310: ldc_w 'jujutsucraft:flame_explode'
    //   4313: invokespecial <init> : (Ljava/lang/String;)V
    //   4316: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4321: checkcast net/minecraft/sounds/SoundEvent
    //   4324: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4327: ldc_w 5.0
    //   4330: fconst_1
    //   4331: iconst_0
    //   4332: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   4335: aload_0
    //   4336: instanceof net/minecraft/world/level/Level
    //   4339: ifeq -> 4446
    //   4342: aload_0
    //   4343: checkcast net/minecraft/world/level/Level
    //   4346: astore #43
    //   4348: aload #43
    //   4350: invokevirtual m_5776_ : ()Z
    //   4353: ifne -> 4404
    //   4356: aload #43
    //   4358: aconst_null
    //   4359: dload #12
    //   4361: dload #38
    //   4363: dload #14
    //   4365: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   4368: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4371: new net/minecraft/resources/ResourceLocation
    //   4374: dup
    //   4375: ldc_w 'jujutsucraft:flame_explode'
    //   4378: invokespecial <init> : (Ljava/lang/String;)V
    //   4381: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4386: checkcast net/minecraft/sounds/SoundEvent
    //   4389: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4392: ldc_w 5.0
    //   4395: ldc_w 0.9
    //   4398: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   4401: goto -> 4446
    //   4404: aload #43
    //   4406: dload #12
    //   4408: dload #38
    //   4410: dload #14
    //   4412: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4415: new net/minecraft/resources/ResourceLocation
    //   4418: dup
    //   4419: ldc_w 'jujutsucraft:flame_explode'
    //   4422: invokespecial <init> : (Ljava/lang/String;)V
    //   4425: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4430: checkcast net/minecraft/sounds/SoundEvent
    //   4433: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4436: ldc_w 5.0
    //   4439: ldc_w 0.9
    //   4442: iconst_0
    //   4443: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   4446: aload_0
    //   4447: instanceof net/minecraft/world/level/Level
    //   4450: ifeq -> 4557
    //   4453: aload_0
    //   4454: checkcast net/minecraft/world/level/Level
    //   4457: astore #43
    //   4459: aload #43
    //   4461: invokevirtual m_5776_ : ()Z
    //   4464: ifne -> 4515
    //   4467: aload #43
    //   4469: aconst_null
    //   4470: dload #12
    //   4472: dload #38
    //   4474: dload #14
    //   4476: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   4479: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4482: new net/minecraft/resources/ResourceLocation
    //   4485: dup
    //   4486: ldc_w 'jujutsucraft:flame_explode'
    //   4489: invokespecial <init> : (Ljava/lang/String;)V
    //   4492: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4497: checkcast net/minecraft/sounds/SoundEvent
    //   4500: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4503: ldc_w 5.0
    //   4506: ldc_w 0.8
    //   4509: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   4512: goto -> 4557
    //   4515: aload #43
    //   4517: dload #12
    //   4519: dload #38
    //   4521: dload #14
    //   4523: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4526: new net/minecraft/resources/ResourceLocation
    //   4529: dup
    //   4530: ldc_w 'jujutsucraft:flame_explode'
    //   4533: invokespecial <init> : (Ljava/lang/String;)V
    //   4536: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4541: checkcast net/minecraft/sounds/SoundEvent
    //   4544: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4547: ldc_w 5.0
    //   4550: ldc_w 0.8
    //   4553: iconst_0
    //   4554: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   4557: aload_0
    //   4558: instanceof net/minecraft/world/level/Level
    //   4561: ifeq -> 4664
    //   4564: aload_0
    //   4565: checkcast net/minecraft/world/level/Level
    //   4568: astore #43
    //   4570: aload #43
    //   4572: invokevirtual m_5776_ : ()Z
    //   4575: ifne -> 4624
    //   4578: aload #43
    //   4580: aconst_null
    //   4581: dload #12
    //   4583: dload #38
    //   4585: dload #14
    //   4587: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   4590: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4593: new net/minecraft/resources/ResourceLocation
    //   4596: dup
    //   4597: ldc_w 'entity.lightning_bolt.thunder'
    //   4600: invokespecial <init> : (Ljava/lang/String;)V
    //   4603: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4608: checkcast net/minecraft/sounds/SoundEvent
    //   4611: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4614: ldc_w 5.0
    //   4617: fconst_1
    //   4618: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   4621: goto -> 4664
    //   4624: aload #43
    //   4626: dload #12
    //   4628: dload #38
    //   4630: dload #14
    //   4632: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4635: new net/minecraft/resources/ResourceLocation
    //   4638: dup
    //   4639: ldc_w 'entity.lightning_bolt.thunder'
    //   4642: invokespecial <init> : (Ljava/lang/String;)V
    //   4645: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4650: checkcast net/minecraft/sounds/SoundEvent
    //   4653: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4656: ldc_w 5.0
    //   4659: fconst_1
    //   4660: iconst_0
    //   4661: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   4664: aload_0
    //   4665: instanceof net/minecraft/world/level/Level
    //   4668: ifeq -> 4775
    //   4671: aload_0
    //   4672: checkcast net/minecraft/world/level/Level
    //   4675: astore #43
    //   4677: aload #43
    //   4679: invokevirtual m_5776_ : ()Z
    //   4682: ifne -> 4733
    //   4685: aload #43
    //   4687: aconst_null
    //   4688: dload #12
    //   4690: dload #38
    //   4692: dload #14
    //   4694: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   4697: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4700: new net/minecraft/resources/ResourceLocation
    //   4703: dup
    //   4704: ldc_w 'entity.lightning_bolt.thunder'
    //   4707: invokespecial <init> : (Ljava/lang/String;)V
    //   4710: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4715: checkcast net/minecraft/sounds/SoundEvent
    //   4718: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4721: ldc_w 5.0
    //   4724: ldc_w 0.9
    //   4727: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   4730: goto -> 4775
    //   4733: aload #43
    //   4735: dload #12
    //   4737: dload #38
    //   4739: dload #14
    //   4741: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4744: new net/minecraft/resources/ResourceLocation
    //   4747: dup
    //   4748: ldc_w 'entity.lightning_bolt.thunder'
    //   4751: invokespecial <init> : (Ljava/lang/String;)V
    //   4754: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4759: checkcast net/minecraft/sounds/SoundEvent
    //   4762: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4765: ldc_w 5.0
    //   4768: ldc_w 0.9
    //   4771: iconst_0
    //   4772: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   4775: aload_0
    //   4776: instanceof net/minecraft/world/level/Level
    //   4779: ifeq -> 4886
    //   4782: aload_0
    //   4783: checkcast net/minecraft/world/level/Level
    //   4786: astore #43
    //   4788: aload #43
    //   4790: invokevirtual m_5776_ : ()Z
    //   4793: ifne -> 4844
    //   4796: aload #43
    //   4798: aconst_null
    //   4799: dload #12
    //   4801: dload #38
    //   4803: dload #14
    //   4805: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   4808: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4811: new net/minecraft/resources/ResourceLocation
    //   4814: dup
    //   4815: ldc_w 'entity.lightning_bolt.thunder'
    //   4818: invokespecial <init> : (Ljava/lang/String;)V
    //   4821: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4826: checkcast net/minecraft/sounds/SoundEvent
    //   4829: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4832: ldc_w 5.0
    //   4835: ldc_w 0.8
    //   4838: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   4841: goto -> 4886
    //   4844: aload #43
    //   4846: dload #12
    //   4848: dload #38
    //   4850: dload #14
    //   4852: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4855: new net/minecraft/resources/ResourceLocation
    //   4858: dup
    //   4859: ldc_w 'entity.lightning_bolt.thunder'
    //   4862: invokespecial <init> : (Ljava/lang/String;)V
    //   4865: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4870: checkcast net/minecraft/sounds/SoundEvent
    //   4873: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4876: ldc_w 5.0
    //   4879: ldc_w 0.8
    //   4882: iconst_0
    //   4883: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   4886: aload #7
    //   4888: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4891: ldc_w 'Damage'
    //   4894: ldc2_w 70.0
    //   4897: dload #24
    //   4899: dmul
    //   4900: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4903: aload #7
    //   4905: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4908: ldc_w 'knockback'
    //   4911: ldc2_w 2.0
    //   4914: dload #24
    //   4916: dmul
    //   4917: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4920: aload #7
    //   4922: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4925: ldc_w 'Range'
    //   4928: ldc2_w 6.0
    //   4931: dload #32
    //   4933: dmul
    //   4934: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4937: aload #7
    //   4939: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4942: ldc_w 'effect'
    //   4945: ldc2_w 3.0
    //   4948: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4951: aload_0
    //   4952: dload #12
    //   4954: dload #38
    //   4956: dload #14
    //   4958: aload #7
    //   4960: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   4963: aload #7
    //   4965: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4968: ldc 'cnt_life'
    //   4970: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4973: ldc2_w 208.0
    //   4976: dcmpg
    //   4977: ifgt -> 5066
    //   4980: aload #7
    //   4982: invokevirtual m_20185_ : ()D
    //   4985: dstore #12
    //   4987: aload #7
    //   4989: invokevirtual m_20186_ : ()D
    //   4992: dstore #38
    //   4994: aload #7
    //   4996: invokevirtual m_20189_ : ()D
    //   4999: dstore #14
    //   5001: iconst_0
    //   5002: istore #43
    //   5004: iload #43
    //   5006: bipush #36
    //   5008: if_icmpge -> 5066
    //   5011: aload_0
    //   5012: dconst_1
    //   5013: ldc2_w 90.0
    //   5016: dconst_0
    //   5017: ldc2_w 4.0
    //   5020: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   5023: ldc2_w 8.0
    //   5026: ldc2_w 16.0
    //   5029: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   5032: dload #12
    //   5034: dload #12
    //   5036: dload #38
    //   5038: dload #38
    //   5040: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   5043: dconst_0
    //   5044: dconst_1
    //   5045: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   5048: dadd
    //   5049: dconst_0
    //   5050: dload #14
    //   5052: dload #14
    //   5054: ldc_w 'jujutsucraft:particle_flame'
    //   5057: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   5060: iinc #43, 1
    //   5063: goto -> 5004
    //   5066: aload #7
    //   5068: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5071: ldc 'cnt_life'
    //   5073: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5076: ldc2_w 260.0
    //   5079: dcmpl
    //   5080: ifle -> 5099
    //   5083: aload #7
    //   5085: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   5088: invokevirtual m_5776_ : ()Z
    //   5091: ifne -> 5099
    //   5094: aload #7
    //   5096: invokevirtual m_146870_ : ()V
    //   5099: return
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
    //   #51	-> 54
    //   #52	-> 57
    //   #53	-> 60
    //   #54	-> 71
    //   #55	-> 89
    //   #56	-> 111
    //   #57	-> 117
    //   #58	-> 133
    //   #60	-> 172
    //   #61	-> 176
    //   #62	-> 192
    //   #63	-> 198
    //   #64	-> 208
    //   #65	-> 218
    //   #66	-> 228
    //   #67	-> 238
    //   #68	-> 253
    //   #69	-> 263
    //   #72	-> 273
    //   #73	-> 334
    //   #74	-> 369
    //   #75	-> 383
    //   #74	-> 444
    //   #79	-> 450
    //   #80	-> 453
    //   #81	-> 464
    //   #82	-> 477
    //   #83	-> 488
    //   #84	-> 503
    //   #85	-> 511
    //   #86	-> 550
    //   #88	-> 567
    //   #89	-> 571
    //   #90	-> 617
    //   #91	-> 632
    //   #94	-> 691
    //   #95	-> 695
    //   #96	-> 705
    //   #97	-> 715
    //   #98	-> 725
    //   #99	-> 735
    //   #100	-> 745
    //   #101	-> 755
    //   #102	-> 770
    //   #103	-> 780
    //   #106	-> 790
    //   #107	-> 807
    //   #108	-> 810
    //   #109	-> 840
    //   #110	-> 876
    //   #109	-> 933
    //   #112	-> 936
    //   #113	-> 944
    //   #115	-> 952
    //   #116	-> 956
    //   #117	-> 964
    //   #118	-> 978
    //   #119	-> 988
    //   #120	-> 998
    //   #121	-> 1008
    //   #122	-> 1018
    //   #123	-> 1033
    //   #124	-> 1043
    //   #127	-> 1053
    //   #128	-> 1075
    //   #129	-> 1097
    //   #131	-> 1119
    //   #132	-> 1123
    //   #133	-> 1131
    //   #134	-> 1139
    //   #135	-> 1149
    //   #136	-> 1159
    //   #137	-> 1169
    //   #138	-> 1179
    //   #139	-> 1194
    //   #140	-> 1204
    //   #142	-> 1214
    //   #145	-> 1217
    //   #148	-> 1223
    //   #151	-> 1229
    //   #153	-> 1232
    //   #154	-> 1237
    //   #155	-> 1254
    //   #156	-> 1267
    //   #157	-> 1282
    //   #160	-> 1297
    //   #161	-> 1316
    //   #162	-> 1330
    //   #163	-> 1344
    //   #164	-> 1358
    //   #165	-> 1372
    //   #166	-> 1384
    //   #169	-> 1394
    //   #170	-> 1407
    //   #171	-> 1439
    //   #172	-> 1470
    //   #173	-> 1477
    //   #174	-> 1504
    //   #175	-> 1517
    //   #176	-> 1530
    //   #177	-> 1543
    //   #178	-> 1565
    //   #179	-> 1572
    //   #180	-> 1583
    //   #181	-> 1594
    //   #183	-> 1605
    //   #186	-> 1623
    //   #189	-> 1626
    //   #190	-> 1644
    //   #191	-> 1659
    //   #192	-> 1670
    //   #193	-> 1682
    //   #194	-> 1711
    //   #195	-> 1749
    //   #196	-> 1778
    //   #197	-> 1800
    //   #198	-> 1853
    //   #197	-> 1907
    //   #189	-> 1910
    //   #200	-> 1916
    //   #201	-> 1934
    //   #202	-> 1949
    //   #203	-> 1960
    //   #204	-> 1972
    //   #205	-> 2001
    //   #206	-> 2039
    //   #207	-> 2068
    //   #208	-> 2090
    //   #209	-> 2143
    //   #208	-> 2197
    //   #200	-> 2200
    //   #213	-> 2206
    //   #214	-> 2245
    //   #216	-> 2268
    //   #217	-> 2272
    //   #218	-> 2307
    //   #219	-> 2313
    //   #220	-> 2323
    //   #221	-> 2333
    //   #222	-> 2343
    //   #223	-> 2353
    //   #224	-> 2368
    //   #225	-> 2378
    //   #229	-> 2388
    //   #230	-> 2400
    //   #231	-> 2412
    //   #232	-> 2424
    //   #233	-> 2441
    //   #234	-> 2459
    //   #235	-> 2481
    //   #236	-> 2488
    //   #237	-> 2495
    //   #238	-> 2502
    //   #240	-> 2512
    //   #242	-> 2515
    //   #243	-> 2522
    //   #244	-> 2529
    //   #245	-> 2536
    //   #246	-> 2550
    //   #247	-> 2556
    //   #248	-> 2563
    //   #249	-> 2575
    //   #250	-> 2592
    //   #251	-> 2609
    //   #252	-> 2623
    //   #253	-> 2637
    //   #254	-> 2649
    //   #256	-> 2661
    //   #257	-> 2712
    //   #258	-> 2735
    //   #259	-> 2752
    //   #260	-> 2766
    //   #261	-> 2778
    //   #262	-> 2790
    //   #263	-> 2820
    //   #264	-> 2871
    //   #268	-> 2874
    //   #269	-> 2878
    //   #270	-> 2907
    //   #271	-> 2922
    //   #245	-> 2964
    //   #275	-> 2970
    //   #276	-> 2987
    //   #277	-> 3004
    //   #278	-> 3018
    //   #279	-> 3032
    //   #280	-> 3044
    //   #281	-> 3056
    //   #282	-> 3066
    //   #283	-> 3115
    //   #281	-> 3166
    //   #287	-> 3172
    //   #288	-> 3233
    //   #289	-> 3248
    //   #290	-> 3274
    //   #291	-> 3286
    //   #292	-> 3299
    //   #293	-> 3312
    //   #294	-> 3325
    //   #295	-> 3342
    //   #296	-> 3355
    //   #297	-> 3395
    //   #298	-> 3408
    //   #299	-> 3454
    //   #300	-> 3473
    //   #301	-> 3496
    //   #302	-> 3513
    //   #303	-> 3527
    //   #304	-> 3539
    //   #305	-> 3551
    //   #307	-> 3566
    //   #308	-> 3583
    //   #309	-> 3606
    //   #310	-> 3623
    //   #311	-> 3637
    //   #312	-> 3649
    //   #313	-> 3661
    //   #314	-> 3706
    //   #313	-> 3742
    //   #317	-> 3745
    //   #318	-> 3764
    //   #319	-> 3781
    //   #320	-> 3794
    //   #321	-> 3840
    //   #322	-> 3853
    //   #323	-> 3899
    //   #324	-> 3912
    //   #325	-> 3920
    //   #327	-> 3966
    //   #330	-> 4006
    //   #331	-> 4019
    //   #332	-> 4027
    //   #334	-> 4075
    //   #337	-> 4117
    //   #338	-> 4130
    //   #339	-> 4138
    //   #341	-> 4186
    //   #344	-> 4228
    //   #345	-> 4241
    //   #346	-> 4249
    //   #348	-> 4295
    //   #351	-> 4335
    //   #352	-> 4348
    //   #353	-> 4356
    //   #355	-> 4404
    //   #358	-> 4446
    //   #359	-> 4459
    //   #360	-> 4467
    //   #362	-> 4515
    //   #365	-> 4557
    //   #366	-> 4570
    //   #367	-> 4578
    //   #369	-> 4624
    //   #372	-> 4664
    //   #373	-> 4677
    //   #374	-> 4685
    //   #376	-> 4733
    //   #379	-> 4775
    //   #380	-> 4788
    //   #381	-> 4796
    //   #383	-> 4844
    //   #387	-> 4886
    //   #388	-> 4903
    //   #389	-> 4920
    //   #390	-> 4937
    //   #391	-> 4951
    //   #393	-> 4963
    //   #394	-> 4980
    //   #395	-> 4987
    //   #396	-> 4994
    //   #397	-> 5001
    //   #398	-> 5011
    //   #397	-> 5060
    //   #403	-> 5066
    //   #404	-> 5083
    //   #405	-> 5094
    //   #409	-> 5099
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   148	20	42	_datEntI	Lnet/mcreator/jujutsucraft/entity/MeteorEntity;
    //   253	20	44	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   176	97	43	_ent	Lnet/minecraft/world/entity/Entity;
    //   288	40	43	_livingEntity9	Lnet/minecraft/world/entity/LivingEntity;
    //   398	40	45	_livingEntity10	Lnet/minecraft/world/entity/LivingEntity;
    //   349	101	44	_livingEntity11	Lnet/minecraft/world/entity/LivingEntity;
    //   632	59	44	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   571	120	43	_ent	Lnet/minecraft/world/entity/Entity;
    //   770	20	44	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   695	95	43	_ent	Lnet/minecraft/world/entity/Entity;
    //   825	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   864	8	44	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   891	8	44	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   918	8	44	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1033	20	44	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   956	97	43	_ent	Lnet/minecraft/world/entity/Entity;
    //   1194	20	44	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1123	91	43	_ent	Lnet/minecraft/world/entity/Entity;
    //   1282	15	43	_datEntSetI	Lnet/mcreator/jujutsucraft/entity/MeteorEntity;
    //   1470	153	46	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1407	219	43	_center	Lnet/minecraft/world/phys/Vec3;
    //   1439	187	44	_entfound	Ljava/util/List;
    //   1629	287	43	index0	I
    //   1919	287	43	index1	I
    //   2221	20	42	_datEntI	Lnet/mcreator/jujutsucraft/entity/MeteorEntity;
    //   2368	20	44	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2272	116	43	_ent	Lnet/minecraft/world/entity/Entity;
    //   2922	42	45	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2878	86	44	_ent	Lnet/minecraft/world/entity/Entity;
    //   2539	431	43	index2	I
    //   3059	113	43	index3	I
    //   3355	40	43	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3408	46	43	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3794	46	43	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3853	46	43	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3912	94	43	_level	Lnet/minecraft/world/level/Level;
    //   4019	98	43	_level	Lnet/minecraft/world/level/Level;
    //   4130	98	43	_level	Lnet/minecraft/world/level/Level;
    //   4241	94	43	_level	Lnet/minecraft/world/level/Level;
    //   4348	98	43	_level	Lnet/minecraft/world/level/Level;
    //   4459	98	43	_level	Lnet/minecraft/world/level/Level;
    //   4570	94	43	_level	Lnet/minecraft/world/level/Level;
    //   4677	98	43	_level	Lnet/minecraft/world/level/Level;
    //   4788	98	43	_level	Lnet/minecraft/world/level/Level;
    //   5004	62	43	index4	I
    //   0	5100	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	5100	1	x	D
    //   0	5100	3	y	D
    //   0	5100	5	z	D
    //   0	5100	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	5091	8	logic_a	Z
    //   12	5088	9	entity_a	Lnet/minecraft/world/entity/Entity;
    //   15	5085	10	distance	D
    //   18	5082	12	x_pos	D
    //   21	5079	14	z_pos	D
    //   24	5076	16	num_a	D
    //   27	5073	18	yaw	D
    //   30	5070	20	dis	D
    //   33	5067	22	x_knockback	D
    //   36	5064	24	CNT6	D
    //   39	5061	26	y_power	D
    //   42	5058	28	z_power	D
    //   45	5055	30	x_power	D
    //   48	5052	32	entity_size	D
    //   51	5049	34	z_knockback	D
    //   54	5046	36	pitch	D
    //   57	5043	38	y_pos	D
    //   60	5040	40	y_knockback	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1439	187	44	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIMeteorProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */