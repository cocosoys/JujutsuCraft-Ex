package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class Cockroach1Procedure {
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
    //   39: dconst_0
    //   40: dstore #30
    //   42: dconst_0
    //   43: dstore #32
    //   45: dconst_0
    //   46: dstore #34
    //   48: dconst_0
    //   49: dstore #36
    //   51: dconst_0
    //   52: dstore #38
    //   54: dconst_0
    //   55: dstore #40
    //   57: dconst_0
    //   58: dstore #42
    //   60: dconst_0
    //   61: dstore #44
    //   63: dconst_0
    //   64: dstore #46
    //   66: iconst_0
    //   67: istore #48
    //   69: iconst_0
    //   70: istore #49
    //   72: iconst_0
    //   73: istore #50
    //   75: aload #7
    //   77: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   80: ldc 'cnt1'
    //   82: aload #7
    //   84: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   87: ldc 'cnt1'
    //   89: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   92: dconst_1
    //   93: dadd
    //   94: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   97: aload #7
    //   99: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   102: ldc 'cnt2'
    //   104: aload #7
    //   106: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   109: ldc 'cnt2'
    //   111: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   114: dconst_1
    //   115: dadd
    //   116: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   119: aload #7
    //   121: fconst_0
    //   122: putfield f_19789_ : F
    //   125: aload #7
    //   127: instanceof net/minecraft/world/entity/LivingEntity
    //   130: ifeq -> 172
    //   133: aload #7
    //   135: checkcast net/minecraft/world/entity/LivingEntity
    //   138: astore #51
    //   140: aload #51
    //   142: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   145: invokevirtual m_5776_ : ()Z
    //   148: ifne -> 172
    //   151: aload #51
    //   153: new net/minecraft/world/effect/MobEffectInstance
    //   156: dup
    //   157: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   160: bipush #10
    //   162: iconst_5
    //   163: iconst_0
    //   164: iconst_0
    //   165: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   168: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   171: pop
    //   172: aload #7
    //   174: instanceof net/minecraft/world/entity/LivingEntity
    //   177: ifeq -> 234
    //   180: aload #7
    //   182: checkcast net/minecraft/world/entity/LivingEntity
    //   185: astore #51
    //   187: aload #51
    //   189: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   192: invokevirtual m_5776_ : ()Z
    //   195: ifne -> 234
    //   198: aload #51
    //   200: new net/minecraft/world/effect/MobEffectInstance
    //   203: dup
    //   204: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   207: invokevirtual get : ()Ljava/lang/Object;
    //   210: checkcast net/minecraft/world/effect/MobEffect
    //   213: aload #7
    //   215: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   218: ldc 'COOLDOWN_TICKS'
    //   220: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   223: d2i
    //   224: iconst_0
    //   225: iconst_0
    //   226: iconst_0
    //   227: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   230: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   233: pop
    //   234: aload #7
    //   236: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   239: ldc 'cnt1'
    //   241: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   244: dconst_1
    //   245: dcmpl
    //   246: ifne -> 634
    //   249: aload #7
    //   251: invokevirtual m_146908_ : ()F
    //   254: f2d
    //   255: dstore #16
    //   257: dconst_0
    //   258: dstore #8
    //   260: aload #7
    //   262: invokevirtual m_20185_ : ()D
    //   265: dstore #10
    //   267: aload #7
    //   269: invokevirtual m_20186_ : ()D
    //   272: ldc2_w -6.0
    //   275: dadd
    //   276: dstore #12
    //   278: aload #7
    //   280: invokevirtual m_20189_ : ()D
    //   283: dstore #14
    //   285: bipush #50
    //   287: aload #7
    //   289: instanceof net/minecraft/world/entity/LivingEntity
    //   292: ifeq -> 327
    //   295: aload #7
    //   297: checkcast net/minecraft/world/entity/LivingEntity
    //   300: astore #51
    //   302: aload #51
    //   304: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   307: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   310: ifeq -> 327
    //   313: aload #51
    //   315: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   318: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   321: invokevirtual m_19564_ : ()I
    //   324: goto -> 328
    //   327: iconst_0
    //   328: bipush #10
    //   330: imul
    //   331: iadd
    //   332: i2d
    //   333: dstore #24
    //   335: aload_0
    //   336: instanceof net/minecraft/server/level/ServerLevel
    //   339: ifeq -> 634
    //   342: aload_0
    //   343: checkcast net/minecraft/server/level/ServerLevel
    //   346: astore #51
    //   348: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_TORNADO : Lnet/minecraftforge/registries/RegistryObject;
    //   351: invokevirtual get : ()Ljava/lang/Object;
    //   354: checkcast net/minecraft/world/entity/EntityType
    //   357: aload #51
    //   359: aconst_null
    //   360: aconst_null
    //   361: dload #10
    //   363: dload #12
    //   365: dload #14
    //   367: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   370: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   373: iconst_0
    //   374: iconst_0
    //   375: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   378: astore #52
    //   380: aload #52
    //   382: ifnull -> 634
    //   385: aload #52
    //   387: aload_0
    //   388: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   393: invokeinterface m_188501_ : ()F
    //   398: ldc 360.0
    //   400: fmul
    //   401: invokevirtual m_146922_ : (F)V
    //   404: aload #7
    //   406: aload #52
    //   408: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   411: aload #52
    //   413: astore #53
    //   415: aload #53
    //   417: dload #16
    //   419: d2f
    //   420: invokevirtual m_146922_ : (F)V
    //   423: aload #53
    //   425: dload #8
    //   427: d2f
    //   428: invokevirtual m_146926_ : (F)V
    //   431: aload #53
    //   433: aload #53
    //   435: invokevirtual m_146908_ : ()F
    //   438: invokevirtual m_5618_ : (F)V
    //   441: aload #53
    //   443: aload #53
    //   445: invokevirtual m_146908_ : ()F
    //   448: invokevirtual m_5616_ : (F)V
    //   451: aload #53
    //   453: aload #53
    //   455: invokevirtual m_146908_ : ()F
    //   458: putfield f_19859_ : F
    //   461: aload #53
    //   463: aload #53
    //   465: invokevirtual m_146909_ : ()F
    //   468: putfield f_19860_ : F
    //   471: aload #53
    //   473: instanceof net/minecraft/world/entity/LivingEntity
    //   476: ifeq -> 506
    //   479: aload #53
    //   481: checkcast net/minecraft/world/entity/LivingEntity
    //   484: astore #54
    //   486: aload #54
    //   488: aload #54
    //   490: invokevirtual m_146908_ : ()F
    //   493: putfield f_20884_ : F
    //   496: aload #54
    //   498: aload #54
    //   500: invokevirtual m_146908_ : ()F
    //   503: putfield f_20886_ : F
    //   506: aload #52
    //   508: instanceof net/minecraft/world/entity/LivingEntity
    //   511: ifeq -> 548
    //   514: aload #52
    //   516: checkcast net/minecraft/world/entity/LivingEntity
    //   519: astore #53
    //   521: aload #53
    //   523: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   526: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   529: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   532: ifeq -> 548
    //   535: aload #53
    //   537: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   540: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   543: dload #24
    //   545: invokevirtual m_22100_ : (D)V
    //   548: aload #52
    //   550: instanceof net/minecraft/world/entity/LivingEntity
    //   553: ifeq -> 571
    //   556: aload #52
    //   558: checkcast net/minecraft/world/entity/LivingEntity
    //   561: astore #53
    //   563: aload #53
    //   565: dload #24
    //   567: d2f
    //   568: invokevirtual m_21153_ : (F)V
    //   571: aload #52
    //   573: instanceof net/minecraft/world/entity/LivingEntity
    //   576: ifeq -> 626
    //   579: aload #52
    //   581: checkcast net/minecraft/world/entity/LivingEntity
    //   584: astore #53
    //   586: aload #53
    //   588: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   591: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   594: invokevirtual get : ()Ljava/lang/Object;
    //   597: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   600: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   603: ifeq -> 626
    //   606: aload #53
    //   608: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   611: invokevirtual get : ()Ljava/lang/Object;
    //   614: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   617: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   620: ldc2_w 6.0
    //   623: invokevirtual m_22100_ : (D)V
    //   626: aload #51
    //   628: aload #52
    //   630: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   633: pop
    //   634: aload #7
    //   636: instanceof net/minecraft/world/entity/Mob
    //   639: ifeq -> 657
    //   642: aload #7
    //   644: checkcast net/minecraft/world/entity/Mob
    //   647: astore #51
    //   649: aload #51
    //   651: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   654: goto -> 658
    //   657: aconst_null
    //   658: instanceof net/minecraft/world/entity/LivingEntity
    //   661: ifeq -> 772
    //   664: aload #7
    //   666: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   669: ldc 'PRESS_Z'
    //   671: iconst_1
    //   672: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   675: aload_0
    //   676: aload #7
    //   678: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   681: ldc2_w 12.0
    //   684: dcmpl
    //   685: ifle -> 736
    //   688: aload #7
    //   690: instanceof net/minecraft/world/entity/Mob
    //   693: ifeq -> 711
    //   696: aload #7
    //   698: checkcast net/minecraft/world/entity/Mob
    //   701: astore #52
    //   703: aload #52
    //   705: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   708: goto -> 712
    //   711: aconst_null
    //   712: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   715: ldc 'skill'
    //   717: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   720: dconst_0
    //   721: dcmpl
    //   722: ifne -> 736
    //   725: aload #7
    //   727: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   730: ldc 'PRESS_Z'
    //   732: iconst_0
    //   733: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   736: aload #7
    //   738: instanceof net/minecraft/world/entity/player/Player
    //   741: ifne -> 772
    //   744: aload #7
    //   746: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   749: ldc 'cnt2'
    //   751: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   754: ldc2_w 80.0
    //   757: dcmpl
    //   758: iflt -> 772
    //   761: aload #7
    //   763: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   766: ldc 'PRESS_Z'
    //   768: iconst_0
    //   769: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   772: aload #7
    //   774: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   777: ldc 'PRESS_Z'
    //   779: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   782: ifeq -> 886
    //   785: aload #7
    //   787: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   790: ldc 'cnt1'
    //   792: aload #7
    //   794: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   797: ldc 'cnt1'
    //   799: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   802: ldc2_w 40.0
    //   805: invokestatic min : (DD)D
    //   808: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   811: aload #7
    //   813: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   816: ldc 'cnt2'
    //   818: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   821: ldc2_w 40.0
    //   824: dcmpl
    //   825: iflt -> 886
    //   828: aload #7
    //   830: instanceof net/minecraft/world/entity/player/Player
    //   833: ifeq -> 886
    //   836: aload #7
    //   838: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   841: aconst_null
    //   842: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   845: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   848: dup
    //   849: invokespecial <init> : ()V
    //   852: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   855: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   858: getfield PlayerCursePowerChange : D
    //   861: dconst_1
    //   862: dsub
    //   863: dstore #51
    //   865: aload #7
    //   867: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   870: aconst_null
    //   871: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   874: dload #51
    //   876: aload #7
    //   878: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   883: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   886: dload #46
    //   888: ldc2_w -0.5
    //   891: invokestatic max : (DD)D
    //   894: ldc2_w 0.5
    //   897: invokestatic min : (DD)D
    //   900: dstore #46
    //   902: aload_0
    //   903: aload #7
    //   905: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   908: ldc2_w 6.0
    //   911: dcmpg
    //   912: ifge -> 932
    //   915: aload #7
    //   917: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   920: invokevirtual m_7098_ : ()D
    //   923: ldc2_w 0.1
    //   926: dadd
    //   927: dstore #46
    //   929: goto -> 965
    //   932: aload_0
    //   933: aload #7
    //   935: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   938: ldc2_w 8.0
    //   941: dcmpl
    //   942: ifle -> 962
    //   945: aload #7
    //   947: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   950: invokevirtual m_7098_ : ()D
    //   953: ldc2_w 0.1
    //   956: dsub
    //   957: dstore #46
    //   959: goto -> 965
    //   962: dconst_0
    //   963: dstore #46
    //   965: aload #7
    //   967: instanceof net/minecraft/world/entity/player/Player
    //   970: ifne -> 981
    //   973: aload #7
    //   975: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade12Entity
    //   978: ifeq -> 1014
    //   981: aload #7
    //   983: new net/minecraft/world/phys/Vec3
    //   986: dup
    //   987: aload #7
    //   989: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   992: invokevirtual m_7096_ : ()D
    //   995: dload #46
    //   997: aload #7
    //   999: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1002: invokevirtual m_7094_ : ()D
    //   1005: invokespecial <init> : (DDD)V
    //   1008: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1011: goto -> 1052
    //   1014: aload #7
    //   1016: new net/minecraft/world/phys/Vec3
    //   1019: dup
    //   1020: aload #7
    //   1022: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1025: getfield f_82479_ : D
    //   1028: ldc2_w 0.3
    //   1031: dmul
    //   1032: dload #46
    //   1034: aload #7
    //   1036: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1039: getfield f_82481_ : D
    //   1042: ldc2_w 0.3
    //   1045: dmul
    //   1046: invokespecial <init> : (DDD)V
    //   1049: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1052: aload #7
    //   1054: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1057: ldc_w 'cnt3'
    //   1060: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1063: invokestatic toRadians : (D)D
    //   1066: dstore #30
    //   1068: aload #7
    //   1070: invokevirtual m_20205_ : ()F
    //   1073: f2d
    //   1074: ldc2_w 0.1
    //   1077: aload #7
    //   1079: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1082: ldc 'cnt1'
    //   1084: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1087: dmul
    //   1088: ldc2_w 4.0
    //   1091: invokestatic min : (DD)D
    //   1094: dadd
    //   1095: dstore #26
    //   1097: dload_3
    //   1098: dstore #12
    //   1100: aload #7
    //   1102: instanceof net/minecraft/world/entity/player/Player
    //   1105: ifeq -> 1180
    //   1108: aload #7
    //   1110: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1113: aconst_null
    //   1114: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1117: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1120: dup
    //   1121: invokespecial <init> : ()V
    //   1124: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1127: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1130: getfield PlayerCurseTechnique : D
    //   1133: ldc2_w 23.0
    //   1136: dcmpl
    //   1137: ifeq -> 1172
    //   1140: aload #7
    //   1142: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1145: aconst_null
    //   1146: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1149: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1152: dup
    //   1153: invokespecial <init> : ()V
    //   1156: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1159: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1162: getfield PlayerCurseTechnique2 : D
    //   1165: ldc2_w 23.0
    //   1168: dcmpl
    //   1169: ifne -> 1176
    //   1172: iconst_1
    //   1173: goto -> 1185
    //   1176: iconst_0
    //   1177: goto -> 1185
    //   1180: aload #7
    //   1182: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade04Entity
    //   1185: istore #50
    //   1187: aload #7
    //   1189: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1192: ldc_w 'y_knockback'
    //   1195: ldc2_w 0.2
    //   1198: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1201: iconst_0
    //   1202: istore #51
    //   1204: iload #51
    //   1206: iconst_4
    //   1207: if_icmpge -> 1502
    //   1210: iconst_0
    //   1211: istore #52
    //   1213: iload #52
    //   1215: bipush #15
    //   1217: if_icmpge -> 1407
    //   1220: dload_1
    //   1221: dload #30
    //   1223: invokestatic sin : (D)D
    //   1226: dload #26
    //   1228: dmul
    //   1229: dadd
    //   1230: dstore #10
    //   1232: dload #5
    //   1234: dload #30
    //   1236: invokestatic cos : (D)D
    //   1239: dload #26
    //   1241: dmul
    //   1242: dadd
    //   1243: dstore #14
    //   1245: invokestatic random : ()D
    //   1248: ldc2_w 0.5
    //   1251: dcmpg
    //   1252: ifge -> 1386
    //   1255: iload #50
    //   1257: ifeq -> 1304
    //   1260: aload_0
    //   1261: instanceof net/minecraft/server/level/ServerLevel
    //   1264: ifeq -> 1301
    //   1267: aload_0
    //   1268: checkcast net/minecraft/server/level/ServerLevel
    //   1271: astore #53
    //   1273: aload #53
    //   1275: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_COCKROACH : Lnet/minecraftforge/registries/RegistryObject;
    //   1278: invokevirtual get : ()Ljava/lang/Object;
    //   1281: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1284: dload #10
    //   1286: dload #12
    //   1288: dload #14
    //   1290: iconst_1
    //   1291: dconst_1
    //   1292: dconst_1
    //   1293: dconst_1
    //   1294: ldc2_w 0.1
    //   1297: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1300: pop
    //   1301: goto -> 1386
    //   1304: aload_0
    //   1305: instanceof net/minecraft/server/level/ServerLevel
    //   1308: ifeq -> 1345
    //   1311: aload_0
    //   1312: checkcast net/minecraft/server/level/ServerLevel
    //   1315: astore #53
    //   1317: aload #53
    //   1319: getstatic net/minecraft/core/particles/ParticleTypes.f_123746_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1322: dload #10
    //   1324: dload #12
    //   1326: dload #14
    //   1328: iconst_1
    //   1329: ldc2_w 0.5
    //   1332: ldc2_w 0.5
    //   1335: ldc2_w 0.5
    //   1338: ldc2_w 0.1
    //   1341: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1344: pop
    //   1345: aload_0
    //   1346: instanceof net/minecraft/server/level/ServerLevel
    //   1349: ifeq -> 1386
    //   1352: aload_0
    //   1353: checkcast net/minecraft/server/level/ServerLevel
    //   1356: astore #53
    //   1358: aload #53
    //   1360: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1363: dload #10
    //   1365: dload #12
    //   1367: dload #14
    //   1369: iconst_1
    //   1370: ldc2_w 0.5
    //   1373: ldc2_w 0.5
    //   1376: ldc2_w 0.5
    //   1379: ldc2_w 0.1
    //   1382: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1385: pop
    //   1386: dload #30
    //   1388: invokestatic random : ()D
    //   1391: ldc2_w 10.0
    //   1394: dmul
    //   1395: invokestatic toRadians : (D)D
    //   1398: dadd
    //   1399: dstore #30
    //   1401: iinc #52, 1
    //   1404: goto -> 1213
    //   1407: aload #7
    //   1409: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1412: ldc_w 'BlockRange'
    //   1415: ldc2_w 1.5
    //   1418: dload #26
    //   1420: dadd
    //   1421: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1424: aload #7
    //   1426: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1429: ldc_w 'BlockDamage'
    //   1432: ldc2_w 0.2
    //   1435: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1438: aload #7
    //   1440: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1443: ldc_w 'noEffect'
    //   1446: iconst_1
    //   1447: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1450: aload_0
    //   1451: dload_1
    //   1452: dload_3
    //   1453: dload #5
    //   1455: aload #7
    //   1457: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1460: dload #30
    //   1462: ldc2_w 90.0
    //   1465: invokestatic toRadians : (D)D
    //   1468: dadd
    //   1469: dstore #30
    //   1471: dload #26
    //   1473: aload #7
    //   1475: invokevirtual m_20205_ : ()F
    //   1478: fconst_2
    //   1479: fmul
    //   1480: f2d
    //   1481: dsub
    //   1482: dconst_1
    //   1483: invokestatic max : (DD)D
    //   1486: dstore #26
    //   1488: dload #12
    //   1490: ldc2_w 1.2
    //   1493: dsub
    //   1494: dstore #12
    //   1496: iinc #51, 1
    //   1499: goto -> 1204
    //   1502: aload #7
    //   1504: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1507: ldc_w 'y_knockback'
    //   1510: dconst_0
    //   1511: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1514: aload #7
    //   1516: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1519: ldc_w 'cnt3'
    //   1522: dload #30
    //   1524: invokestatic toDegrees : (D)D
    //   1527: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1530: iload #50
    //   1532: ifeq -> 1737
    //   1535: aload_0
    //   1536: instanceof net/minecraft/world/level/Level
    //   1539: ifeq -> 1634
    //   1542: aload_0
    //   1543: checkcast net/minecraft/world/level/Level
    //   1546: astore #51
    //   1548: aload #51
    //   1550: invokevirtual m_5776_ : ()Z
    //   1553: ifne -> 1598
    //   1556: aload #51
    //   1558: aconst_null
    //   1559: dload_1
    //   1560: dload_3
    //   1561: dload #5
    //   1563: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1566: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1569: new net/minecraft/resources/ResourceLocation
    //   1572: dup
    //   1573: ldc_w 'entity.spider.step'
    //   1576: invokespecial <init> : (Ljava/lang/String;)V
    //   1579: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1584: checkcast net/minecraft/sounds/SoundEvent
    //   1587: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1590: fconst_1
    //   1591: fconst_1
    //   1592: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1595: goto -> 1634
    //   1598: aload #51
    //   1600: dload_1
    //   1601: dload_3
    //   1602: dload #5
    //   1604: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1607: new net/minecraft/resources/ResourceLocation
    //   1610: dup
    //   1611: ldc_w 'entity.spider.step'
    //   1614: invokespecial <init> : (Ljava/lang/String;)V
    //   1617: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1622: checkcast net/minecraft/sounds/SoundEvent
    //   1625: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1628: fconst_1
    //   1629: fconst_1
    //   1630: iconst_0
    //   1631: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1634: aload_0
    //   1635: instanceof net/minecraft/world/level/Level
    //   1638: ifeq -> 1737
    //   1641: aload_0
    //   1642: checkcast net/minecraft/world/level/Level
    //   1645: astore #51
    //   1647: aload #51
    //   1649: invokevirtual m_5776_ : ()Z
    //   1652: ifne -> 1699
    //   1655: aload #51
    //   1657: aconst_null
    //   1658: dload_1
    //   1659: dload_3
    //   1660: dload #5
    //   1662: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1665: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1668: new net/minecraft/resources/ResourceLocation
    //   1671: dup
    //   1672: ldc_w 'entity.wither.shoot'
    //   1675: invokespecial <init> : (Ljava/lang/String;)V
    //   1678: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1683: checkcast net/minecraft/sounds/SoundEvent
    //   1686: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1689: ldc_w 0.2
    //   1692: fconst_1
    //   1693: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1696: goto -> 1737
    //   1699: aload #51
    //   1701: dload_1
    //   1702: dload_3
    //   1703: dload #5
    //   1705: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1708: new net/minecraft/resources/ResourceLocation
    //   1711: dup
    //   1712: ldc_w 'entity.wither.shoot'
    //   1715: invokespecial <init> : (Ljava/lang/String;)V
    //   1718: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1723: checkcast net/minecraft/sounds/SoundEvent
    //   1726: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1729: ldc_w 0.2
    //   1732: fconst_1
    //   1733: iconst_0
    //   1734: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1737: aload #7
    //   1739: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1742: ldc 'cnt2'
    //   1744: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1747: ldc2_w 80.0
    //   1750: dcmpl
    //   1751: ifgt -> 1771
    //   1754: aload #7
    //   1756: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1759: ldc 'cnt1'
    //   1761: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1764: ldc2_w 40.0
    //   1767: dcmpl
    //   1768: ifle -> 1782
    //   1771: aload #7
    //   1773: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1776: ldc 'skill'
    //   1778: dconst_0
    //   1779: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1782: return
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
    //   #54	-> 63
    //   #55	-> 66
    //   #56	-> 69
    //   #57	-> 72
    //   #58	-> 75
    //   #59	-> 97
    //   #60	-> 119
    //   #61	-> 125
    //   #62	-> 151
    //   #63	-> 172
    //   #64	-> 198
    //   #65	-> 234
    //   #66	-> 249
    //   #67	-> 257
    //   #68	-> 260
    //   #69	-> 267
    //   #70	-> 278
    //   #71	-> 285
    //   #72	-> 335
    //   #73	-> 348
    //   #74	-> 380
    //   #75	-> 385
    //   #76	-> 404
    //   #78	-> 411
    //   #79	-> 415
    //   #80	-> 423
    //   #81	-> 431
    //   #82	-> 441
    //   #83	-> 451
    //   #84	-> 461
    //   #85	-> 471
    //   #86	-> 486
    //   #87	-> 496
    //   #90	-> 506
    //   #91	-> 535
    //   #92	-> 548
    //   #93	-> 563
    //   #94	-> 571
    //   #95	-> 606
    //   #96	-> 626
    //   #100	-> 634
    //   #101	-> 664
    //   #102	-> 675
    //   #103	-> 688
    //   #104	-> 725
    //   #107	-> 736
    //   #108	-> 744
    //   #109	-> 761
    //   #113	-> 772
    //   #114	-> 785
    //   #115	-> 811
    //   #116	-> 828
    //   #118	-> 836
    //   #119	-> 865
    //   #127	-> 886
    //   #128	-> 902
    //   #129	-> 915
    //   #130	-> 932
    //   #131	-> 945
    //   #133	-> 962
    //   #135	-> 965
    //   #136	-> 981
    //   #138	-> 1014
    //   #140	-> 1052
    //   #141	-> 1068
    //   #142	-> 1097
    //   #143	-> 1100
    //   #145	-> 1108
    //   #144	-> 1114
    //   #145	-> 1146
    //   #146	-> 1180
    //   #147	-> 1187
    //   #148	-> 1201
    //   #149	-> 1210
    //   #150	-> 1220
    //   #151	-> 1232
    //   #152	-> 1245
    //   #153	-> 1255
    //   #154	-> 1260
    //   #155	-> 1273
    //   #157	-> 1304
    //   #158	-> 1317
    //   #159	-> 1345
    //   #160	-> 1358
    //   #163	-> 1386
    //   #149	-> 1401
    //   #165	-> 1407
    //   #166	-> 1424
    //   #167	-> 1438
    //   #168	-> 1450
    //   #169	-> 1460
    //   #170	-> 1471
    //   #171	-> 1488
    //   #148	-> 1496
    //   #173	-> 1502
    //   #174	-> 1514
    //   #175	-> 1530
    //   #176	-> 1535
    //   #177	-> 1548
    //   #178	-> 1556
    //   #180	-> 1598
    //   #183	-> 1634
    //   #184	-> 1647
    //   #185	-> 1655
    //   #187	-> 1699
    //   #191	-> 1737
    //   #192	-> 1771
    //   #194	-> 1782
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   140	32	51	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   187	47	51	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   302	25	51	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   486	20	54	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   415	91	53	_ent	Lnet/minecraft/world/entity/Entity;
    //   521	27	53	_livingEntity18	Lnet/minecraft/world/entity/LivingEntity;
    //   563	8	53	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   586	40	53	_livingEntity22	Lnet/minecraft/world/entity/LivingEntity;
    //   380	254	52	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   348	286	51	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   649	8	51	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   703	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   865	21	51	_setval	D
    //   1273	28	53	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1317	28	53	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1358	28	53	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1213	194	52	index1	I
    //   1204	298	51	index0	I
    //   1548	86	51	_level	Lnet/minecraft/world/level/Level;
    //   1647	90	51	_level	Lnet/minecraft/world/level/Level;
    //   0	1783	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1783	1	x	D
    //   0	1783	3	y	D
    //   0	1783	5	z	D
    //   0	1783	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1774	8	dis	D
    //   12	1771	10	x_pos	D
    //   15	1768	12	y_pos	D
    //   18	1765	14	z_pos	D
    //   21	1762	16	yaw	D
    //   24	1759	18	picth	D
    //   27	1756	20	yaw2	D
    //   30	1753	22	pitch2	D
    //   33	1750	24	HP	D
    //   36	1747	26	num2	D
    //   39	1744	28	num3	D
    //   42	1741	30	num1	D
    //   45	1738	32	x_power	D
    //   48	1735	34	y_power	D
    //   51	1732	36	z_power	D
    //   54	1729	38	xp2	D
    //   57	1726	40	yp2	D
    //   60	1723	42	zp2	D
    //   63	1720	44	CNT6	D
    //   66	1717	46	y_velocity	D
    //   69	1714	48	logic_a	Z
    //   72	1711	49	pitch	Z
    //   75	1708	50	cockroach	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Cockroach1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */