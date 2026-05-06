package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillRozetsuShikigamiProcedure {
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
    //   27: aload #7
    //   29: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   32: ldc 'cnt1'
    //   34: aload #7
    //   36: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   39: ldc 'cnt1'
    //   41: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   44: dconst_1
    //   45: dadd
    //   46: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   49: aload #7
    //   51: instanceof net/minecraft/world/entity/player/Player
    //   54: ifeq -> 77
    //   57: aload #7
    //   59: invokevirtual m_6144_ : ()Z
    //   62: ifeq -> 71
    //   65: dconst_1
    //   66: dstore #8
    //   68: goto -> 114
    //   71: dconst_0
    //   72: dstore #8
    //   74: goto -> 114
    //   77: invokestatic random : ()D
    //   80: ldc2_w 0.5
    //   83: dcmpg
    //   84: ifge -> 93
    //   87: dconst_0
    //   88: dstore #8
    //   90: goto -> 114
    //   93: invokestatic random : ()D
    //   96: ldc2_w 0.5
    //   99: dcmpg
    //   100: ifge -> 109
    //   103: dconst_1
    //   104: dstore #8
    //   106: goto -> 114
    //   109: ldc2_w 2.0
    //   112: dstore #8
    //   114: aload #7
    //   116: instanceof net/minecraft/world/entity/LivingEntity
    //   119: ifeq -> 138
    //   122: aload #7
    //   124: checkcast net/minecraft/world/entity/LivingEntity
    //   127: astore #22
    //   129: aload #22
    //   131: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   134: iconst_1
    //   135: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   138: aload #7
    //   140: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   143: ldc 'friend_num'
    //   145: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   148: dconst_0
    //   149: dcmpl
    //   150: ifne -> 166
    //   153: aload #7
    //   155: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   158: ldc 'friend_num'
    //   160: invokestatic random : ()D
    //   163: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   166: aload #7
    //   168: invokevirtual m_146908_ : ()F
    //   171: f2d
    //   172: dstore #18
    //   174: aload #7
    //   176: invokevirtual m_146909_ : ()F
    //   179: f2d
    //   180: dstore #12
    //   182: fconst_1
    //   183: aload #7
    //   185: invokevirtual m_20205_ : ()F
    //   188: fadd
    //   189: f2d
    //   190: dstore #20
    //   192: iconst_0
    //   193: istore #22
    //   195: iload #22
    //   197: iconst_3
    //   198: if_icmpge -> 1395
    //   201: aload #7
    //   203: astore #23
    //   205: aload #23
    //   207: dload #18
    //   209: invokestatic random : ()D
    //   212: ldc2_w 0.5
    //   215: dsub
    //   216: ldc2_w 40.0
    //   219: dmul
    //   220: dadd
    //   221: d2f
    //   222: invokevirtual m_146922_ : (F)V
    //   225: aload #23
    //   227: fconst_0
    //   228: invokevirtual m_146926_ : (F)V
    //   231: aload #23
    //   233: aload #23
    //   235: invokevirtual m_146908_ : ()F
    //   238: invokevirtual m_5618_ : (F)V
    //   241: aload #23
    //   243: aload #23
    //   245: invokevirtual m_146908_ : ()F
    //   248: invokevirtual m_5616_ : (F)V
    //   251: aload #23
    //   253: aload #23
    //   255: invokevirtual m_146908_ : ()F
    //   258: putfield f_19859_ : F
    //   261: aload #23
    //   263: aload #23
    //   265: invokevirtual m_146909_ : ()F
    //   268: putfield f_19860_ : F
    //   271: aload #23
    //   273: instanceof net/minecraft/world/entity/LivingEntity
    //   276: ifeq -> 306
    //   279: aload #23
    //   281: checkcast net/minecraft/world/entity/LivingEntity
    //   284: astore #24
    //   286: aload #24
    //   288: aload #24
    //   290: invokevirtual m_146908_ : ()F
    //   293: putfield f_20884_ : F
    //   296: aload #24
    //   298: aload #24
    //   300: invokevirtual m_146908_ : ()F
    //   303: putfield f_20886_ : F
    //   306: aload #7
    //   308: invokevirtual m_20185_ : ()D
    //   311: aload #7
    //   313: invokevirtual m_146908_ : ()F
    //   316: ldc 90.0
    //   318: fadd
    //   319: f2d
    //   320: invokestatic toRadians : (D)D
    //   323: invokestatic cos : (D)D
    //   326: aload #7
    //   328: invokevirtual m_146909_ : ()F
    //   331: f2d
    //   332: invokestatic toRadians : (D)D
    //   335: invokestatic cos : (D)D
    //   338: dmul
    //   339: dload #20
    //   341: dmul
    //   342: dadd
    //   343: dstore #10
    //   345: aload #7
    //   347: invokevirtual m_20186_ : ()D
    //   350: aload #7
    //   352: invokevirtual m_20206_ : ()F
    //   355: f2d
    //   356: ldc2_w 0.75
    //   359: dmul
    //   360: dadd
    //   361: dload #12
    //   363: invokestatic sin : (D)D
    //   366: ldc2_w -1.0
    //   369: dmul
    //   370: dload #20
    //   372: dmul
    //   373: dadd
    //   374: dstore #14
    //   376: aload #7
    //   378: invokevirtual m_20189_ : ()D
    //   381: aload #7
    //   383: invokevirtual m_146908_ : ()F
    //   386: ldc 90.0
    //   388: fadd
    //   389: f2d
    //   390: invokestatic toRadians : (D)D
    //   393: invokestatic sin : (D)D
    //   396: aload #7
    //   398: invokevirtual m_146909_ : ()F
    //   401: f2d
    //   402: invokestatic toRadians : (D)D
    //   405: invokestatic cos : (D)D
    //   408: dmul
    //   409: dload #20
    //   411: dmul
    //   412: dadd
    //   413: dstore #16
    //   415: dload #8
    //   417: dconst_1
    //   418: dcmpl
    //   419: ifne -> 511
    //   422: aload_0
    //   423: instanceof net/minecraft/server/level/ServerLevel
    //   426: ifeq -> 508
    //   429: aload_0
    //   430: checkcast net/minecraft/server/level/ServerLevel
    //   433: astore #23
    //   435: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ROZETSU_SHIKIGAMI_VESSEL : Lnet/minecraftforge/registries/RegistryObject;
    //   438: invokevirtual get : ()Ljava/lang/Object;
    //   441: checkcast net/minecraft/world/entity/EntityType
    //   444: aload #23
    //   446: dload #10
    //   448: dload #14
    //   450: dload #16
    //   452: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   455: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   458: invokevirtual m_262496_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;)Lnet/minecraft/world/entity/Entity;
    //   461: astore #24
    //   463: aload #24
    //   465: ifnull -> 508
    //   468: aload #24
    //   470: aload #7
    //   472: invokevirtual m_146908_ : ()F
    //   475: invokevirtual m_146922_ : (F)V
    //   478: aload #24
    //   480: aload #7
    //   482: invokevirtual m_146908_ : ()F
    //   485: invokevirtual m_5618_ : (F)V
    //   488: aload #24
    //   490: aload #7
    //   492: invokevirtual m_146908_ : ()F
    //   495: invokevirtual m_5616_ : (F)V
    //   498: aload #24
    //   500: aload #7
    //   502: invokevirtual m_146909_ : ()F
    //   505: invokevirtual m_146926_ : (F)V
    //   508: goto -> 695
    //   511: dload #8
    //   513: ldc2_w 2.0
    //   516: dcmpl
    //   517: ifne -> 609
    //   520: aload_0
    //   521: instanceof net/minecraft/server/level/ServerLevel
    //   524: ifeq -> 606
    //   527: aload_0
    //   528: checkcast net/minecraft/server/level/ServerLevel
    //   531: astore #23
    //   533: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ROZETSU_SHIKIGAMI_VESSEL_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   536: invokevirtual get : ()Ljava/lang/Object;
    //   539: checkcast net/minecraft/world/entity/EntityType
    //   542: aload #23
    //   544: dload #10
    //   546: dload #14
    //   548: dload #16
    //   550: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   553: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   556: invokevirtual m_262496_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;)Lnet/minecraft/world/entity/Entity;
    //   559: astore #24
    //   561: aload #24
    //   563: ifnull -> 606
    //   566: aload #24
    //   568: aload #7
    //   570: invokevirtual m_146908_ : ()F
    //   573: invokevirtual m_146922_ : (F)V
    //   576: aload #24
    //   578: aload #7
    //   580: invokevirtual m_146908_ : ()F
    //   583: invokevirtual m_5618_ : (F)V
    //   586: aload #24
    //   588: aload #7
    //   590: invokevirtual m_146908_ : ()F
    //   593: invokevirtual m_5616_ : (F)V
    //   596: aload #24
    //   598: aload #7
    //   600: invokevirtual m_146909_ : ()F
    //   603: invokevirtual m_146926_ : (F)V
    //   606: goto -> 695
    //   609: aload_0
    //   610: instanceof net/minecraft/server/level/ServerLevel
    //   613: ifeq -> 695
    //   616: aload_0
    //   617: checkcast net/minecraft/server/level/ServerLevel
    //   620: astore #23
    //   622: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ROZETSU_SHIKIGAMI : Lnet/minecraftforge/registries/RegistryObject;
    //   625: invokevirtual get : ()Ljava/lang/Object;
    //   628: checkcast net/minecraft/world/entity/EntityType
    //   631: aload #23
    //   633: dload #10
    //   635: dload #14
    //   637: dload #16
    //   639: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   642: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   645: invokevirtual m_262496_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;)Lnet/minecraft/world/entity/Entity;
    //   648: astore #24
    //   650: aload #24
    //   652: ifnull -> 695
    //   655: aload #24
    //   657: aload #7
    //   659: invokevirtual m_146908_ : ()F
    //   662: invokevirtual m_146922_ : (F)V
    //   665: aload #24
    //   667: aload #7
    //   669: invokevirtual m_146908_ : ()F
    //   672: invokevirtual m_5618_ : (F)V
    //   675: aload #24
    //   677: aload #7
    //   679: invokevirtual m_146908_ : ()F
    //   682: invokevirtual m_5616_ : (F)V
    //   685: aload #24
    //   687: aload #7
    //   689: invokevirtual m_146909_ : ()F
    //   692: invokevirtual m_146926_ : (F)V
    //   695: new net/minecraft/world/phys/Vec3
    //   698: dup
    //   699: dload #10
    //   701: dload #14
    //   703: dload #16
    //   705: invokespecial <init> : (DDD)V
    //   708: astore #23
    //   710: aload_0
    //   711: ldc net/minecraft/world/entity/Entity
    //   713: new net/minecraft/world/phys/AABB
    //   716: dup
    //   717: aload #23
    //   719: aload #23
    //   721: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   724: ldc2_w 0.5
    //   727: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   730: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   735: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   740: astore #24
    //   742: aload #24
    //   744: invokeinterface iterator : ()Ljava/util/Iterator;
    //   749: astore #25
    //   751: aload #25
    //   753: invokeinterface hasNext : ()Z
    //   758: ifeq -> 1297
    //   761: aload #25
    //   763: invokeinterface next : ()Ljava/lang/Object;
    //   768: checkcast net/minecraft/world/entity/Entity
    //   771: astore #26
    //   773: dload #8
    //   775: dconst_0
    //   776: dcmpl
    //   777: ifne -> 788
    //   780: aload #26
    //   782: instanceof net/mcreator/jujutsucraft/entity/RozetsuShikigamiEntity
    //   785: ifne -> 820
    //   788: dload #8
    //   790: dconst_1
    //   791: dcmpl
    //   792: ifne -> 803
    //   795: aload #26
    //   797: instanceof net/mcreator/jujutsucraft/entity/RozetsuShikigamiVesselEntity
    //   800: ifne -> 820
    //   803: dload #8
    //   805: ldc2_w 2.0
    //   808: dcmpl
    //   809: ifne -> 1294
    //   812: aload #26
    //   814: instanceof net/mcreator/jujutsucraft/entity/RozetsuShikigamiVessel2Entity
    //   817: ifeq -> 1294
    //   820: aload #26
    //   822: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   825: ldc 'friend_num'
    //   827: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   830: dconst_0
    //   831: dcmpl
    //   832: ifne -> 1294
    //   835: aload #26
    //   837: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   840: ldc 'OWNER_UUID'
    //   842: aload #7
    //   844: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   847: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   850: dload #8
    //   852: ldc2_w 2.0
    //   855: dcmpl
    //   856: ifne -> 874
    //   859: aload #7
    //   861: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   864: ldc 'SHIKIGAMI_ROZETSU_UUID'
    //   866: aload #26
    //   868: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   871: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   874: aload #26
    //   876: instanceof net/minecraft/world/entity/LivingEntity
    //   879: ifeq -> 1052
    //   882: aload #26
    //   884: checkcast net/minecraft/world/entity/LivingEntity
    //   887: astore #27
    //   889: aload #27
    //   891: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   894: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   897: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   900: ifeq -> 1052
    //   903: aload #27
    //   905: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   908: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   911: aload #26
    //   913: instanceof net/minecraft/world/entity/LivingEntity
    //   916: ifeq -> 954
    //   919: aload #26
    //   921: checkcast net/minecraft/world/entity/LivingEntity
    //   924: astore #28
    //   926: aload #28
    //   928: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   931: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   934: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   937: ifeq -> 954
    //   940: aload #28
    //   942: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   945: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   948: invokevirtual m_22115_ : ()D
    //   951: goto -> 955
    //   954: dconst_0
    //   955: aload #7
    //   957: instanceof net/minecraft/world/entity/LivingEntity
    //   960: ifeq -> 998
    //   963: aload #7
    //   965: checkcast net/minecraft/world/entity/LivingEntity
    //   968: astore #29
    //   970: aload #29
    //   972: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   975: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   978: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   981: ifeq -> 998
    //   984: aload #29
    //   986: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   989: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   992: invokevirtual m_22115_ : ()D
    //   995: goto -> 999
    //   998: dconst_0
    //   999: aload #7
    //   1001: instanceof net/minecraft/world/entity/LivingEntity
    //   1004: ifeq -> 1039
    //   1007: aload #7
    //   1009: checkcast net/minecraft/world/entity/LivingEntity
    //   1012: astore #30
    //   1014: aload #30
    //   1016: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1019: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1022: ifeq -> 1039
    //   1025: aload #30
    //   1027: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1030: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1033: invokevirtual m_19564_ : ()I
    //   1036: goto -> 1040
    //   1039: iconst_0
    //   1040: iconst_3
    //   1041: imul
    //   1042: i2d
    //   1043: dadd
    //   1044: ldc2_w 0.5
    //   1047: dmul
    //   1048: dadd
    //   1049: invokevirtual m_22100_ : (D)V
    //   1052: aload #26
    //   1054: instanceof net/minecraft/world/entity/LivingEntity
    //   1057: ifeq -> 1144
    //   1060: aload #26
    //   1062: checkcast net/minecraft/world/entity/LivingEntity
    //   1065: astore #27
    //   1067: aload #27
    //   1069: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1072: invokevirtual m_5776_ : ()Z
    //   1075: ifne -> 1144
    //   1078: aload #27
    //   1080: new net/minecraft/world/effect/MobEffectInstance
    //   1083: dup
    //   1084: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1087: ldc_w 2147483647
    //   1090: aload #7
    //   1092: instanceof net/minecraft/world/entity/LivingEntity
    //   1095: ifeq -> 1130
    //   1098: aload #7
    //   1100: checkcast net/minecraft/world/entity/LivingEntity
    //   1103: astore #28
    //   1105: aload #28
    //   1107: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1110: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1113: ifeq -> 1130
    //   1116: aload #28
    //   1118: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1121: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1124: invokevirtual m_19564_ : ()I
    //   1127: goto -> 1131
    //   1130: iconst_0
    //   1131: iconst_0
    //   1132: invokestatic max : (II)I
    //   1135: iconst_0
    //   1136: iconst_0
    //   1137: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1140: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1143: pop
    //   1144: aload #26
    //   1146: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1149: ldc 'friend_num'
    //   1151: aload #7
    //   1153: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1156: ldc 'friend_num'
    //   1158: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1161: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1164: aload #26
    //   1166: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1169: ldc_w 'friend_num_worker'
    //   1172: aload #7
    //   1174: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1177: ldc 'friend_num'
    //   1179: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1182: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1185: aload #26
    //   1187: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1190: ldc_w 'Shikigami'
    //   1193: iconst_1
    //   1194: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1197: aload #26
    //   1199: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1202: ldc_w 'Player'
    //   1205: aload #7
    //   1207: instanceof net/minecraft/world/entity/player/Player
    //   1210: ifne -> 1227
    //   1213: aload #7
    //   1215: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1218: ldc_w 'Player'
    //   1221: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1224: ifeq -> 1231
    //   1227: iconst_1
    //   1228: goto -> 1232
    //   1231: iconst_0
    //   1232: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1235: aload #26
    //   1237: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1240: ldc_w 'JujutsuSorcerer'
    //   1243: aload #7
    //   1245: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1248: ldc_w 'JujutsuSorcerer'
    //   1251: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1254: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1257: aload #26
    //   1259: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1262: ldc_w 'CurseUser'
    //   1265: aload #7
    //   1267: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1270: ldc_w 'CurseUser'
    //   1273: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1276: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1279: aload #26
    //   1281: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1284: ldc_w 'CursedSpirit'
    //   1287: iconst_1
    //   1288: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1291: goto -> 1297
    //   1294: goto -> 751
    //   1297: aload_0
    //   1298: instanceof net/minecraft/server/level/ServerLevel
    //   1301: ifeq -> 1337
    //   1304: aload_0
    //   1305: checkcast net/minecraft/server/level/ServerLevel
    //   1308: astore #23
    //   1310: aload #23
    //   1312: getstatic net/minecraft/core/particles/ParticleTypes.f_123771_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1315: dload #10
    //   1317: dload #14
    //   1319: dload #16
    //   1321: bipush #15
    //   1323: ldc2_w 0.2
    //   1326: ldc2_w 0.2
    //   1329: ldc2_w 0.2
    //   1332: dconst_0
    //   1333: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1336: pop
    //   1337: aload_0
    //   1338: instanceof net/minecraft/server/level/ServerLevel
    //   1341: ifeq -> 1379
    //   1344: aload_0
    //   1345: checkcast net/minecraft/server/level/ServerLevel
    //   1348: astore #23
    //   1350: aload #23
    //   1352: getstatic net/minecraft/core/particles/ParticleTypes.f_123771_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1355: dload #10
    //   1357: dload #14
    //   1359: dload #16
    //   1361: bipush #15
    //   1363: ldc2_w 0.2
    //   1366: ldc2_w 0.2
    //   1369: ldc2_w 0.2
    //   1372: ldc2_w 0.25
    //   1375: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1378: pop
    //   1379: dload #8
    //   1381: dconst_0
    //   1382: dcmpl
    //   1383: ifeq -> 1389
    //   1386: goto -> 1395
    //   1389: iinc #22, 1
    //   1392: goto -> 195
    //   1395: aload_0
    //   1396: instanceof net/minecraft/world/level/Level
    //   1399: ifeq -> 1498
    //   1402: aload_0
    //   1403: checkcast net/minecraft/world/level/Level
    //   1406: astore #22
    //   1408: aload #22
    //   1410: invokevirtual m_5776_ : ()Z
    //   1413: ifne -> 1460
    //   1416: aload #22
    //   1418: aconst_null
    //   1419: dload_1
    //   1420: dload_3
    //   1421: dload #5
    //   1423: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1426: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1429: new net/minecraft/resources/ResourceLocation
    //   1432: dup
    //   1433: ldc_w 'entity.ender_dragon.flap'
    //   1436: invokespecial <init> : (Ljava/lang/String;)V
    //   1439: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1444: checkcast net/minecraft/sounds/SoundEvent
    //   1447: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1450: fconst_1
    //   1451: ldc_w 0.5
    //   1454: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1457: goto -> 1498
    //   1460: aload #22
    //   1462: dload_1
    //   1463: dload_3
    //   1464: dload #5
    //   1466: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1469: new net/minecraft/resources/ResourceLocation
    //   1472: dup
    //   1473: ldc_w 'entity.ender_dragon.flap'
    //   1476: invokespecial <init> : (Ljava/lang/String;)V
    //   1479: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1484: checkcast net/minecraft/sounds/SoundEvent
    //   1487: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1490: fconst_1
    //   1491: ldc_w 0.5
    //   1494: iconst_0
    //   1495: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1498: aload #7
    //   1500: astore #22
    //   1502: aload #22
    //   1504: dload #18
    //   1506: d2f
    //   1507: invokevirtual m_146922_ : (F)V
    //   1510: aload #22
    //   1512: dload #12
    //   1514: d2f
    //   1515: invokevirtual m_146926_ : (F)V
    //   1518: aload #22
    //   1520: aload #22
    //   1522: invokevirtual m_146908_ : ()F
    //   1525: invokevirtual m_5618_ : (F)V
    //   1528: aload #22
    //   1530: aload #22
    //   1532: invokevirtual m_146908_ : ()F
    //   1535: invokevirtual m_5616_ : (F)V
    //   1538: aload #22
    //   1540: aload #22
    //   1542: invokevirtual m_146908_ : ()F
    //   1545: putfield f_19859_ : F
    //   1548: aload #22
    //   1550: aload #22
    //   1552: invokevirtual m_146909_ : ()F
    //   1555: putfield f_19860_ : F
    //   1558: aload #22
    //   1560: instanceof net/minecraft/world/entity/LivingEntity
    //   1563: ifeq -> 1593
    //   1566: aload #22
    //   1568: checkcast net/minecraft/world/entity/LivingEntity
    //   1571: astore #23
    //   1573: aload #23
    //   1575: aload #23
    //   1577: invokevirtual m_146908_ : ()F
    //   1580: putfield f_20884_ : F
    //   1583: aload #23
    //   1585: aload #23
    //   1587: invokevirtual m_146908_ : ()F
    //   1590: putfield f_20886_ : F
    //   1593: aload #7
    //   1595: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1598: ldc_w 'skill'
    //   1601: dconst_0
    //   1602: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1605: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #32	-> 0
    //   #33	-> 5
    //   #34	-> 6
    //   #35	-> 9
    //   #36	-> 12
    //   #37	-> 15
    //   #38	-> 18
    //   #39	-> 21
    //   #40	-> 24
    //   #41	-> 27
    //   #42	-> 49
    //   #43	-> 57
    //   #44	-> 65
    //   #46	-> 71
    //   #49	-> 77
    //   #50	-> 87
    //   #52	-> 93
    //   #53	-> 103
    //   #55	-> 109
    //   #59	-> 114
    //   #60	-> 129
    //   #61	-> 138
    //   #62	-> 153
    //   #64	-> 166
    //   #65	-> 174
    //   #66	-> 182
    //   #67	-> 192
    //   #69	-> 201
    //   #70	-> 205
    //   #71	-> 225
    //   #72	-> 231
    //   #73	-> 241
    //   #74	-> 251
    //   #75	-> 261
    //   #76	-> 271
    //   #77	-> 286
    //   #78	-> 296
    //   #81	-> 306
    //   #82	-> 345
    //   #83	-> 376
    //   #84	-> 415
    //   #85	-> 422
    //   #86	-> 435
    //   #87	-> 463
    //   #88	-> 468
    //   #89	-> 478
    //   #90	-> 488
    //   #91	-> 498
    //   #93	-> 508
    //   #94	-> 511
    //   #95	-> 520
    //   #96	-> 533
    //   #97	-> 561
    //   #98	-> 566
    //   #99	-> 576
    //   #100	-> 586
    //   #101	-> 596
    //   #103	-> 606
    //   #105	-> 609
    //   #106	-> 622
    //   #107	-> 650
    //   #108	-> 655
    //   #109	-> 665
    //   #110	-> 675
    //   #111	-> 685
    //   #116	-> 695
    //   #117	-> 710
    //   #118	-> 742
    //   #119	-> 773
    //   #120	-> 820
    //   #121	-> 835
    //   #122	-> 850
    //   #123	-> 859
    //   #125	-> 874
    //   #126	-> 903
    //   #127	-> 911
    //   #128	-> 955
    //   #129	-> 999
    //   #126	-> 1049
    //   #130	-> 1052
    //   #131	-> 1078
    //   #132	-> 1090
    //   #131	-> 1140
    //   #133	-> 1144
    //   #134	-> 1164
    //   #135	-> 1185
    //   #136	-> 1197
    //   #137	-> 1235
    //   #138	-> 1257
    //   #139	-> 1279
    //   #140	-> 1291
    //   #143	-> 1294
    //   #145	-> 1297
    //   #146	-> 1310
    //   #147	-> 1337
    //   #148	-> 1350
    //   #149	-> 1379
    //   #150	-> 1386
    //   #67	-> 1389
    //   #153	-> 1395
    //   #154	-> 1408
    //   #155	-> 1416
    //   #157	-> 1460
    //   #161	-> 1498
    //   #162	-> 1502
    //   #163	-> 1510
    //   #164	-> 1518
    //   #165	-> 1528
    //   #166	-> 1538
    //   #167	-> 1548
    //   #168	-> 1558
    //   #169	-> 1573
    //   #170	-> 1583
    //   #173	-> 1593
    //   #174	-> 1605
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   129	9	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   286	20	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   205	101	23	_ent	Lnet/minecraft/world/entity/Entity;
    //   463	45	24	entityToSpawn	Lnet/minecraft/world/entity/Entity;
    //   435	73	23	_level	Lnet/minecraft/server/level/ServerLevel;
    //   561	45	24	entityToSpawn	Lnet/minecraft/world/entity/Entity;
    //   533	73	23	_level	Lnet/minecraft/server/level/ServerLevel;
    //   650	45	24	entityToSpawn	Lnet/minecraft/world/entity/Entity;
    //   622	73	23	_level	Lnet/minecraft/server/level/ServerLevel;
    //   926	28	28	_livingEntity36	Lnet/minecraft/world/entity/LivingEntity;
    //   970	28	29	_livingEntity37	Lnet/minecraft/world/entity/LivingEntity;
    //   1014	25	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   889	163	27	_livingEntity39	Lnet/minecraft/world/entity/LivingEntity;
    //   1105	25	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1067	77	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   773	521	26	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   710	587	23	_center	Lnet/minecraft/world/phys/Vec3;
    //   742	555	24	_entfound	Ljava/util/List;
    //   1310	27	23	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1350	29	23	_level	Lnet/minecraft/server/level/ServerLevel;
    //   195	1200	22	index0	I
    //   1408	90	22	_level	Lnet/minecraft/world/level/Level;
    //   1573	20	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1502	91	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	1606	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1606	1	x	D
    //   0	1606	3	y	D
    //   0	1606	5	z	D
    //   0	1606	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1597	8	mode	D
    //   12	1594	10	x_pos	D
    //   15	1591	12	pitch	D
    //   18	1588	14	y_pos	D
    //   21	1585	16	z_pos	D
    //   24	1582	18	yaw	D
    //   27	1579	20	distance	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   742	555	24	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillRozetsuShikigamiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */