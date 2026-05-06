package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class RangeAttackProcedure {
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
    //   15: iconst_0
    //   16: istore #11
    //   18: iconst_0
    //   19: istore #12
    //   21: iconst_0
    //   22: istore #13
    //   24: iconst_0
    //   25: istore #14
    //   27: iconst_0
    //   28: istore #15
    //   30: iconst_0
    //   31: istore #16
    //   33: dconst_0
    //   34: dstore #17
    //   36: dconst_0
    //   37: dstore #19
    //   39: dconst_0
    //   40: dstore #21
    //   42: dconst_0
    //   43: dstore #23
    //   45: dconst_0
    //   46: dstore #25
    //   48: dconst_0
    //   49: dstore #27
    //   51: dconst_0
    //   52: dstore #29
    //   54: dconst_0
    //   55: dstore #31
    //   57: dconst_0
    //   58: dstore #33
    //   60: dconst_0
    //   61: dstore #35
    //   63: dconst_0
    //   64: dstore #37
    //   66: dconst_0
    //   67: dstore #39
    //   69: dconst_0
    //   70: dstore #41
    //   72: dconst_0
    //   73: dstore #43
    //   75: dconst_0
    //   76: dstore #45
    //   78: dconst_0
    //   79: dstore #47
    //   81: dconst_0
    //   82: dstore #49
    //   84: aconst_null
    //   85: astore #51
    //   87: aload #7
    //   89: instanceof net/minecraft/world/entity/player/Player
    //   92: ifeq -> 113
    //   95: aload #7
    //   97: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   100: aconst_null
    //   101: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   104: aconst_null
    //   105: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   108: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   111: astore #51
    //   113: aload #7
    //   115: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   118: ldc 'Damage'
    //   120: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   123: ldc2_w 9.0
    //   126: dcmpl
    //   127: iflt -> 134
    //   130: iconst_1
    //   131: goto -> 135
    //   134: iconst_0
    //   135: istore #15
    //   137: aload #7
    //   139: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   142: ldc 'Damage'
    //   144: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   147: ldc2_w 24.0
    //   150: dcmpl
    //   151: iflt -> 158
    //   154: iconst_1
    //   155: goto -> 159
    //   158: iconst_0
    //   159: istore #13
    //   161: aload #7
    //   163: instanceof net/minecraft/world/entity/LivingEntity
    //   166: ifeq -> 222
    //   169: aload #7
    //   171: checkcast net/minecraft/world/entity/LivingEntity
    //   174: astore #52
    //   176: aload #52
    //   178: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   181: invokevirtual m_5776_ : ()Z
    //   184: ifne -> 222
    //   187: aload #52
    //   189: new net/minecraft/world/effect/MobEffectInstance
    //   192: dup
    //   193: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ATTACKING : Lnet/minecraftforge/registries/RegistryObject;
    //   196: invokevirtual get : ()Ljava/lang/Object;
    //   199: checkcast net/minecraft/world/effect/MobEffect
    //   202: iconst_5
    //   203: iload #13
    //   205: ifeq -> 212
    //   208: iconst_1
    //   209: goto -> 213
    //   212: iconst_0
    //   213: iconst_0
    //   214: iconst_0
    //   215: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   218: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   221: pop
    //   222: aload #7
    //   224: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   227: aload #7
    //   229: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   232: ldc 'Damage'
    //   234: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   237: dstore #31
    //   239: aload #7
    //   241: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   244: ldc 'KnockbackFix'
    //   246: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   249: dconst_0
    //   250: dcmpl
    //   251: ifeq -> 351
    //   254: aload #7
    //   256: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   259: ldc 'attack'
    //   261: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   264: ifeq -> 351
    //   267: aload #7
    //   269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   272: ldc 'knockback'
    //   274: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   277: dconst_1
    //   278: dcmpl
    //   279: iflt -> 351
    //   282: aload #7
    //   284: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   287: ldc 'knockback'
    //   289: aload #7
    //   291: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   294: ldc 'knockback'
    //   296: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   299: dconst_1
    //   300: aload #7
    //   302: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   305: ldc 'cnt6'
    //   307: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   310: ldc2_w 0.2
    //   313: dmul
    //   314: aload #7
    //   316: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   319: ldc 'cnt5'
    //   321: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   324: ldc2_w 0.005
    //   327: dmul
    //   328: invokestatic max : (DD)D
    //   331: dconst_1
    //   332: invokestatic min : (DD)D
    //   335: aload #7
    //   337: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   340: ldc 'KnockbackFix'
    //   342: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   345: dmul
    //   346: dadd
    //   347: dmul
    //   348: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   351: iconst_0
    //   352: istore #12
    //   354: iload #15
    //   356: ifeq -> 1010
    //   359: aload #7
    //   361: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   364: ldc 'attack'
    //   366: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   369: ifeq -> 1010
    //   372: aload #7
    //   374: instanceof net/minecraft/world/entity/player/Player
    //   377: ifeq -> 395
    //   380: aload #51
    //   382: getfield PlayerCursePowerFormer : D
    //   385: ldc2_w 150.0
    //   388: dcmpl
    //   389: ifle -> 1010
    //   392: goto -> 421
    //   395: aload #7
    //   397: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   400: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   403: new net/minecraft/resources/ResourceLocation
    //   406: dup
    //   407: ldc 'forge:black_flash_able'
    //   409: invokespecial <init> : (Ljava/lang/String;)V
    //   412: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   415: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   418: ifeq -> 1010
    //   421: aload #7
    //   423: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   426: ldc 'skill'
    //   428: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   431: ldc2_w 2105.0
    //   434: dcmpl
    //   435: ifeq -> 1010
    //   438: aload #7
    //   440: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   443: ldc 'cnt6'
    //   445: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   448: dconst_0
    //   449: dcmpl
    //   450: iflt -> 1010
    //   453: dconst_1
    //   454: dstore #25
    //   456: aload #7
    //   458: instanceof net/minecraft/world/entity/LivingEntity
    //   461: ifeq -> 551
    //   464: aload #7
    //   466: checkcast net/minecraft/world/entity/LivingEntity
    //   469: astore #52
    //   471: aload #52
    //   473: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   476: invokevirtual get : ()Ljava/lang/Object;
    //   479: checkcast net/minecraft/world/effect/MobEffect
    //   482: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   485: ifeq -> 551
    //   488: dload #25
    //   490: ldc2_w 2.0
    //   493: dadd
    //   494: aload #7
    //   496: instanceof net/minecraft/world/entity/LivingEntity
    //   499: ifeq -> 546
    //   502: aload #7
    //   504: checkcast net/minecraft/world/entity/LivingEntity
    //   507: astore #53
    //   509: aload #53
    //   511: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   514: invokevirtual get : ()Ljava/lang/Object;
    //   517: checkcast net/minecraft/world/effect/MobEffect
    //   520: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   523: ifeq -> 546
    //   526: aload #53
    //   528: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   531: invokevirtual get : ()Ljava/lang/Object;
    //   534: checkcast net/minecraft/world/effect/MobEffect
    //   537: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   540: invokevirtual m_19564_ : ()I
    //   543: goto -> 547
    //   546: iconst_0
    //   547: i2d
    //   548: dadd
    //   549: dstore #25
    //   551: aload #7
    //   553: instanceof net/minecraft/world/entity/LivingEntity
    //   556: ifeq -> 650
    //   559: aload #7
    //   561: checkcast net/minecraft/world/entity/LivingEntity
    //   564: astore #52
    //   566: aload #52
    //   568: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEEP_CONCENTRATION : Lnet/minecraftforge/registries/RegistryObject;
    //   571: invokevirtual get : ()Ljava/lang/Object;
    //   574: checkcast net/minecraft/world/effect/MobEffect
    //   577: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   580: ifeq -> 650
    //   583: dload #25
    //   585: ldc2_w 75.0
    //   588: dadd
    //   589: iconst_5
    //   590: aload #7
    //   592: instanceof net/minecraft/world/entity/LivingEntity
    //   595: ifeq -> 642
    //   598: aload #7
    //   600: checkcast net/minecraft/world/entity/LivingEntity
    //   603: astore #53
    //   605: aload #53
    //   607: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEEP_CONCENTRATION : Lnet/minecraftforge/registries/RegistryObject;
    //   610: invokevirtual get : ()Ljava/lang/Object;
    //   613: checkcast net/minecraft/world/effect/MobEffect
    //   616: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   619: ifeq -> 642
    //   622: aload #53
    //   624: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEEP_CONCENTRATION : Lnet/minecraftforge/registries/RegistryObject;
    //   627: invokevirtual get : ()Ljava/lang/Object;
    //   630: checkcast net/minecraft/world/effect/MobEffect
    //   633: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   636: invokevirtual m_19564_ : ()I
    //   639: goto -> 643
    //   642: iconst_0
    //   643: iconst_1
    //   644: iadd
    //   645: imul
    //   646: i2d
    //   647: dadd
    //   648: dstore #25
    //   650: aload #7
    //   652: instanceof net/minecraft/world/entity/player/Player
    //   655: ifeq -> 721
    //   658: aload #7
    //   660: instanceof net/minecraft/server/level/ServerPlayer
    //   663: ifeq -> 753
    //   666: aload #7
    //   668: checkcast net/minecraft/server/level/ServerPlayer
    //   671: astore #52
    //   673: aload #52
    //   675: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   678: instanceof net/minecraft/server/level/ServerLevel
    //   681: ifeq -> 753
    //   684: aload #52
    //   686: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   689: aload #52
    //   691: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   694: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   697: new net/minecraft/resources/ResourceLocation
    //   700: dup
    //   701: ldc 'jujutsucraft:black_flash'
    //   703: invokespecial <init> : (Ljava/lang/String;)V
    //   706: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   709: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   712: invokevirtual m_8193_ : ()Z
    //   715: ifeq -> 753
    //   718: goto -> 747
    //   721: aload #7
    //   723: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   726: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   729: new net/minecraft/resources/ResourceLocation
    //   732: dup
    //   733: ldc 'forge:black_flash_able'
    //   735: invokespecial <init> : (Ljava/lang/String;)V
    //   738: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   741: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   744: ifeq -> 753
    //   747: dload #25
    //   749: dconst_1
    //   750: dadd
    //   751: dstore #25
    //   753: aload #7
    //   755: instanceof net/minecraft/world/entity/LivingEntity
    //   758: ifeq -> 805
    //   761: aload #7
    //   763: checkcast net/minecraft/world/entity/LivingEntity
    //   766: astore #52
    //   768: aload #52
    //   770: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SPECIAL : Lnet/minecraftforge/registries/RegistryObject;
    //   773: invokevirtual get : ()Ljava/lang/Object;
    //   776: checkcast net/minecraft/world/effect/MobEffect
    //   779: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   782: ifeq -> 805
    //   785: aload #52
    //   787: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SPECIAL : Lnet/minecraftforge/registries/RegistryObject;
    //   790: invokevirtual get : ()Ljava/lang/Object;
    //   793: checkcast net/minecraft/world/effect/MobEffect
    //   796: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   799: invokevirtual m_19564_ : ()I
    //   802: goto -> 806
    //   805: iconst_0
    //   806: ifle -> 817
    //   809: dload #25
    //   811: ldc2_w 5.0
    //   814: dadd
    //   815: dstore #25
    //   817: aload #7
    //   819: instanceof net/minecraft/world/entity/player/Player
    //   822: ifeq -> 852
    //   825: aload #51
    //   827: getfield PlayerCurseTechnique : D
    //   830: ldc2_w 21.0
    //   833: dcmpl
    //   834: ifeq -> 876
    //   837: aload #51
    //   839: getfield PlayerCurseTechnique2 : D
    //   842: ldc2_w 21.0
    //   845: dcmpl
    //   846: ifne -> 884
    //   849: goto -> 876
    //   852: aload #7
    //   854: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiEntity
    //   857: ifne -> 876
    //   860: aload #7
    //   862: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiShibuyaEntity
    //   865: ifne -> 876
    //   868: aload #7
    //   870: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiShinjukuEntity
    //   873: ifeq -> 884
    //   876: dload #25
    //   878: ldc2_w 3.0
    //   881: dadd
    //   882: dstore #25
    //   884: dload #25
    //   886: fconst_1
    //   887: aload #7
    //   889: instanceof net/minecraft/world/entity/LivingEntity
    //   892: ifeq -> 910
    //   895: aload #7
    //   897: checkcast net/minecraft/world/entity/LivingEntity
    //   900: astore #53
    //   902: aload #53
    //   904: invokevirtual m_21223_ : ()F
    //   907: goto -> 913
    //   910: ldc_w -1.0
    //   913: fconst_1
    //   914: invokestatic max : (FF)F
    //   917: aload #7
    //   919: instanceof net/minecraft/world/entity/LivingEntity
    //   922: ifeq -> 940
    //   925: aload #7
    //   927: checkcast net/minecraft/world/entity/LivingEntity
    //   930: astore #52
    //   932: aload #52
    //   934: invokevirtual m_21233_ : ()F
    //   937: goto -> 943
    //   940: ldc_w -1.0
    //   943: fconst_1
    //   944: invokestatic max : (FF)F
    //   947: fdiv
    //   948: fsub
    //   949: fconst_2
    //   950: fmul
    //   951: f2d
    //   952: dadd
    //   953: dstore #25
    //   955: dload #25
    //   957: aload #7
    //   959: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   962: ldc 'cnt6'
    //   964: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   967: ldc2_w 2.0
    //   970: dmul
    //   971: dadd
    //   972: dstore #25
    //   974: iconst_0
    //   975: istore #52
    //   977: iload #52
    //   979: dload #25
    //   981: invokestatic round : (D)J
    //   984: l2i
    //   985: if_icmpge -> 1010
    //   988: invokestatic random : ()D
    //   991: ldc2_w 0.998
    //   994: dcmpl
    //   995: ifle -> 1004
    //   998: iconst_1
    //   999: istore #12
    //   1001: goto -> 1010
    //   1004: iinc #52, 1
    //   1007: goto -> 977
    //   1010: aload #7
    //   1012: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1015: ldc_w 'OWNER_UUID'
    //   1018: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1021: invokevirtual isEmpty : ()Z
    //   1024: ifne -> 1044
    //   1027: aload_0
    //   1028: aload #7
    //   1030: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1033: ldc_w 'OWNER_UUID'
    //   1036: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1039: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   1042: astore #8
    //   1044: aload #8
    //   1046: instanceof net/minecraft/world/entity/LivingEntity
    //   1049: ifne -> 1056
    //   1052: aload #7
    //   1054: astore #8
    //   1056: dload_1
    //   1057: dstore #19
    //   1059: dload_3
    //   1060: dstore #29
    //   1062: dload #5
    //   1064: dstore #37
    //   1066: aload #7
    //   1068: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1071: ldc_w 'Range'
    //   1074: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1077: dstore #17
    //   1079: ldc2_w 1.5
    //   1082: dstore #49
    //   1084: iconst_0
    //   1085: istore #52
    //   1087: iload #52
    //   1089: iconst_2
    //   1090: if_icmpge -> 3992
    //   1093: new net/minecraft/world/phys/Vec3
    //   1096: dup
    //   1097: dload #19
    //   1099: dload #29
    //   1101: dload #37
    //   1103: invokespecial <init> : (DDD)V
    //   1106: astore #53
    //   1108: aload_0
    //   1109: ldc net/minecraft/world/entity/Entity
    //   1111: new net/minecraft/world/phys/AABB
    //   1114: dup
    //   1115: aload #53
    //   1117: aload #53
    //   1119: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1122: dload #17
    //   1124: ldc2_w 2.0
    //   1127: ddiv
    //   1128: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1131: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1136: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1141: astore #54
    //   1143: aload #54
    //   1145: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1150: astore #55
    //   1152: aload #55
    //   1154: invokeinterface hasNext : ()Z
    //   1159: ifeq -> 3789
    //   1162: aload #55
    //   1164: invokeinterface next : ()Ljava/lang/Object;
    //   1169: checkcast net/minecraft/world/entity/Entity
    //   1172: astore #56
    //   1174: iconst_0
    //   1175: istore #10
    //   1177: iconst_0
    //   1178: istore #14
    //   1180: aload #7
    //   1182: aload #56
    //   1184: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1187: istore #11
    //   1189: aload #7
    //   1191: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1194: ldc 'knockback'
    //   1196: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1199: dstore #21
    //   1201: aload #7
    //   1203: aload #56
    //   1205: if_acmpne -> 1213
    //   1208: iload #11
    //   1210: ifeq -> 3786
    //   1213: aload #56
    //   1215: instanceof net/minecraft/world/entity/LivingEntity
    //   1218: ifne -> 1345
    //   1221: aload #7
    //   1223: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1226: ldc_w 'ExtinctionBlock'
    //   1229: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1232: ifeq -> 1345
    //   1235: aload #56
    //   1237: astore #57
    //   1239: aload #57
    //   1241: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1244: invokevirtual m_5776_ : ()Z
    //   1247: ifne -> 1342
    //   1250: aload #57
    //   1252: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1255: ifnull -> 1342
    //   1258: aload #57
    //   1260: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1263: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1266: new net/minecraft/commands/CommandSourceStack
    //   1269: dup
    //   1270: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1273: aload #57
    //   1275: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1278: aload #57
    //   1280: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1283: aload #57
    //   1285: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1288: instanceof net/minecraft/server/level/ServerLevel
    //   1291: ifeq -> 1305
    //   1294: aload #57
    //   1296: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1299: checkcast net/minecraft/server/level/ServerLevel
    //   1302: goto -> 1306
    //   1305: aconst_null
    //   1306: iconst_4
    //   1307: aload #57
    //   1309: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1312: invokeinterface getString : ()Ljava/lang/String;
    //   1317: aload #57
    //   1319: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1322: aload #57
    //   1324: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1327: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1330: aload #57
    //   1332: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1335: ldc_w 'kill @s'
    //   1338: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1341: pop
    //   1342: goto -> 1152
    //   1345: aload_0
    //   1346: aload #7
    //   1348: aload #56
    //   1350: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1353: ifne -> 1361
    //   1356: iload #11
    //   1358: ifeq -> 2713
    //   1361: aload_0
    //   1362: dload_1
    //   1363: dload_3
    //   1364: dload #5
    //   1366: aload #7
    //   1368: aload #56
    //   1370: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1373: dload #31
    //   1375: dstore #39
    //   1377: iload #12
    //   1379: ifeq -> 1539
    //   1382: aload #56
    //   1384: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1387: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1390: new net/minecraft/resources/ResourceLocation
    //   1393: dup
    //   1394: ldc_w 'forge:ranged_ammo'
    //   1397: invokespecial <init> : (Ljava/lang/String;)V
    //   1400: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1403: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1406: ifne -> 1539
    //   1409: aload #56
    //   1411: instanceof net/minecraft/world/entity/LivingEntity
    //   1414: ifeq -> 1433
    //   1417: aload #56
    //   1419: checkcast net/minecraft/world/entity/LivingEntity
    //   1422: astore #57
    //   1424: aload #57
    //   1426: invokevirtual m_21223_ : ()F
    //   1429: f2d
    //   1430: goto -> 1436
    //   1433: ldc2_w -1.0
    //   1436: dstore #35
    //   1438: aload #56
    //   1440: new net/minecraft/world/damagesource/DamageSource
    //   1443: dup
    //   1444: aload_0
    //   1445: invokeinterface m_9598_ : ()Lnet/minecraft/core/RegistryAccess;
    //   1450: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   1453: invokeinterface m_175515_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry;
    //   1458: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   1461: new net/minecraft/resources/ResourceLocation
    //   1464: dup
    //   1465: ldc_w 'jujutsucraft:damage_combat'
    //   1468: invokespecial <init> : (Ljava/lang/String;)V
    //   1471: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
    //   1474: invokeinterface m_246971_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;
    //   1479: invokespecial <init> : (Lnet/minecraft/core/Holder;)V
    //   1482: ldc_w 0.1
    //   1485: invokevirtual m_6469_ : (Lnet/minecraft/world/damagesource/DamageSource;F)Z
    //   1488: pop
    //   1489: aload #56
    //   1491: instanceof net/minecraft/world/entity/LivingEntity
    //   1494: ifeq -> 1512
    //   1497: aload #56
    //   1499: checkcast net/minecraft/world/entity/LivingEntity
    //   1502: astore #57
    //   1504: aload #57
    //   1506: invokevirtual m_21223_ : ()F
    //   1509: goto -> 1515
    //   1512: ldc_w -1.0
    //   1515: f2d
    //   1516: dload #35
    //   1518: dcmpg
    //   1519: ifge -> 1536
    //   1522: dload #39
    //   1524: ldc2_w 4.0
    //   1527: dmul
    //   1528: dstore #39
    //   1530: iconst_1
    //   1531: istore #13
    //   1533: goto -> 1539
    //   1536: iconst_0
    //   1537: istore #12
    //   1539: dload #39
    //   1541: dstore #25
    //   1543: dload #39
    //   1545: dstore #33
    //   1547: aload #56
    //   1549: aload #7
    //   1551: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1554: ifeq -> 1665
    //   1557: iconst_1
    //   1558: istore #10
    //   1560: dload #25
    //   1562: aload #56
    //   1564: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1567: ldc 'Damage'
    //   1569: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1572: dsub
    //   1573: dconst_0
    //   1574: invokestatic max : (DD)D
    //   1577: dstore #25
    //   1579: aload #56
    //   1581: instanceof net/minecraft/world/entity/LivingEntity
    //   1584: ifeq -> 1611
    //   1587: aload #56
    //   1589: checkcast net/minecraft/world/entity/LivingEntity
    //   1592: astore #57
    //   1594: aload #57
    //   1596: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   1599: invokevirtual get : ()Ljava/lang/Object;
    //   1602: checkcast net/minecraft/world/effect/MobEffect
    //   1605: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1608: ifne -> 1638
    //   1611: aload #56
    //   1613: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1616: ldc_w 'guard'
    //   1619: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1622: ifne -> 1638
    //   1625: aload #56
    //   1627: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1630: ldc 'attack'
    //   1632: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1635: ifeq -> 1665
    //   1638: dload #21
    //   1640: dload #33
    //   1642: dconst_0
    //   1643: dcmpl
    //   1644: ifne -> 1651
    //   1647: dconst_1
    //   1648: goto -> 1662
    //   1651: dload #25
    //   1653: dload #33
    //   1655: ddiv
    //   1656: ldc2_w 0.1
    //   1659: invokestatic max : (DD)D
    //   1662: dmul
    //   1663: dstore #21
    //   1665: dload #39
    //   1667: aload_0
    //   1668: aload #7
    //   1670: aload #56
    //   1672: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)D
    //   1675: dmul
    //   1676: dstore #39
    //   1678: dload #39
    //   1680: invokestatic execute : ()D
    //   1683: dmul
    //   1684: dstore #39
    //   1686: dload #39
    //   1688: dconst_0
    //   1689: dcmpl
    //   1690: ifle -> 2631
    //   1693: aload #56
    //   1695: instanceof net/minecraft/world/entity/LivingEntity
    //   1698: ifeq -> 1717
    //   1701: aload #56
    //   1703: checkcast net/minecraft/world/entity/LivingEntity
    //   1706: astore #57
    //   1708: aload #57
    //   1710: invokevirtual m_21223_ : ()F
    //   1713: f2d
    //   1714: goto -> 1720
    //   1717: ldc2_w -1.0
    //   1720: dstore #35
    //   1722: aload #56
    //   1724: new net/minecraft/world/damagesource/DamageSource
    //   1727: dup
    //   1728: aload_0
    //   1729: invokeinterface m_9598_ : ()Lnet/minecraft/core/RegistryAccess;
    //   1734: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   1737: invokeinterface m_175515_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry;
    //   1742: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   1745: new net/minecraft/resources/ResourceLocation
    //   1748: dup
    //   1749: ldc_w 'jujutsucraft:damage_curse'
    //   1752: invokespecial <init> : (Ljava/lang/String;)V
    //   1755: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
    //   1758: invokeinterface m_246971_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;
    //   1763: aload #7
    //   1765: invokespecial <init> : (Lnet/minecraft/core/Holder;Lnet/minecraft/world/entity/Entity;)V
    //   1768: dload #39
    //   1770: d2f
    //   1771: invokevirtual m_6469_ : (Lnet/minecraft/world/damagesource/DamageSource;F)Z
    //   1774: pop
    //   1775: aload #56
    //   1777: instanceof net/minecraft/world/entity/LivingEntity
    //   1780: ifeq -> 1798
    //   1783: aload #56
    //   1785: checkcast net/minecraft/world/entity/LivingEntity
    //   1788: astore #57
    //   1790: aload #57
    //   1792: invokevirtual m_21223_ : ()F
    //   1795: goto -> 1801
    //   1798: ldc_w -1.0
    //   1801: f2d
    //   1802: dload #35
    //   1804: dcmpl
    //   1805: ifeq -> 2631
    //   1808: iconst_1
    //   1809: istore #14
    //   1811: aload_0
    //   1812: dload_1
    //   1813: dload_3
    //   1814: dload #5
    //   1816: aload #7
    //   1818: aload #56
    //   1820: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1823: iload #12
    //   1825: ifeq -> 2628
    //   1828: iconst_0
    //   1829: istore #12
    //   1831: aload #7
    //   1833: instanceof net/minecraft/world/entity/player/Player
    //   1836: ifeq -> 1908
    //   1839: aload_0
    //   1840: invokeinterface m_6106_ : ()Lnet/minecraft/world/level/storage/LevelData;
    //   1845: invokeinterface m_5470_ : ()Lnet/minecraft/world/level/GameRules;
    //   1850: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModGameRules.JUJUTSU_GAIN_FAME : Lnet/minecraft/world/level/GameRules$Key;
    //   1853: invokevirtual m_46207_ : (Lnet/minecraft/world/level/GameRules$Key;)Z
    //   1856: ifeq -> 1908
    //   1859: aload #51
    //   1861: aload #51
    //   1863: getfield PlayerFame : D
    //   1866: ldc2_w 200.0
    //   1869: dadd
    //   1870: putfield PlayerFame : D
    //   1873: aload #51
    //   1875: aload #51
    //   1877: getfield PlayerExperience : D
    //   1880: ldc2_w 200.0
    //   1883: dadd
    //   1884: putfield PlayerExperience : D
    //   1887: aload #51
    //   1889: aload #51
    //   1891: getfield PlayerTechniqueUsedNumber : D
    //   1894: ldc2_w 2500.0
    //   1897: dadd
    //   1898: putfield PlayerTechniqueUsedNumber : D
    //   1901: aload #51
    //   1903: aload #7
    //   1905: invokevirtual syncPlayerVariables : (Lnet/minecraft/world/entity/Entity;)V
    //   1908: aload_0
    //   1909: instanceof net/minecraft/server/level/ServerLevel
    //   1912: ifeq -> 1983
    //   1915: aload_0
    //   1916: checkcast net/minecraft/server/level/ServerLevel
    //   1919: astore #58
    //   1921: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_BLACK_FLASH : Lnet/minecraftforge/registries/RegistryObject;
    //   1924: invokevirtual get : ()Ljava/lang/Object;
    //   1927: checkcast net/minecraft/world/entity/EntityType
    //   1930: aload #58
    //   1932: aload #56
    //   1934: invokevirtual m_20185_ : ()D
    //   1937: aload #56
    //   1939: invokevirtual m_20186_ : ()D
    //   1942: aload #56
    //   1944: invokevirtual m_20189_ : ()D
    //   1947: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1950: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1953: invokevirtual m_262496_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;)Lnet/minecraft/world/entity/Entity;
    //   1956: astore #59
    //   1958: aload #59
    //   1960: ifnull -> 1983
    //   1963: aload #59
    //   1965: aload_0
    //   1966: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1971: invokeinterface m_188501_ : ()F
    //   1976: ldc_w 360.0
    //   1979: fmul
    //   1980: invokevirtual m_146922_ : (F)V
    //   1983: aload #7
    //   1985: instanceof net/minecraft/world/entity/LivingEntity
    //   1988: ifeq -> 2037
    //   1991: aload #7
    //   1993: checkcast net/minecraft/world/entity/LivingEntity
    //   1996: astore #58
    //   1998: aload #58
    //   2000: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2003: invokevirtual m_5776_ : ()Z
    //   2006: ifne -> 2037
    //   2009: aload #58
    //   2011: new net/minecraft/world/effect/MobEffectInstance
    //   2014: dup
    //   2015: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   2018: invokevirtual get : ()Ljava/lang/Object;
    //   2021: checkcast net/minecraft/world/effect/MobEffect
    //   2024: sipush #6000
    //   2027: iconst_0
    //   2028: iconst_1
    //   2029: iconst_1
    //   2030: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2033: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2036: pop
    //   2037: aload #7
    //   2039: instanceof net/minecraft/world/entity/LivingEntity
    //   2042: ifeq -> 2279
    //   2045: aload #7
    //   2047: checkcast net/minecraft/world/entity/LivingEntity
    //   2050: astore #58
    //   2052: aload #58
    //   2054: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FATIGUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2057: invokevirtual get : ()Ljava/lang/Object;
    //   2060: checkcast net/minecraft/world/effect/MobEffect
    //   2063: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2066: ifeq -> 2279
    //   2069: aload #7
    //   2071: instanceof net/minecraft/world/entity/LivingEntity
    //   2074: ifeq -> 2121
    //   2077: aload #7
    //   2079: checkcast net/minecraft/world/entity/LivingEntity
    //   2082: astore #59
    //   2084: aload #59
    //   2086: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FATIGUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2089: invokevirtual get : ()Ljava/lang/Object;
    //   2092: checkcast net/minecraft/world/effect/MobEffect
    //   2095: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2098: ifeq -> 2121
    //   2101: aload #59
    //   2103: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FATIGUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2106: invokevirtual get : ()Ljava/lang/Object;
    //   2109: checkcast net/minecraft/world/effect/MobEffect
    //   2112: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2115: invokevirtual m_19564_ : ()I
    //   2118: goto -> 2122
    //   2121: iconst_0
    //   2122: iconst_0
    //   2123: invokestatic max : (II)I
    //   2126: i2d
    //   2127: dstore #25
    //   2129: aload #7
    //   2131: instanceof net/minecraft/world/entity/LivingEntity
    //   2134: ifeq -> 2181
    //   2137: aload #7
    //   2139: checkcast net/minecraft/world/entity/LivingEntity
    //   2142: astore #59
    //   2144: aload #59
    //   2146: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FATIGUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2149: invokevirtual get : ()Ljava/lang/Object;
    //   2152: checkcast net/minecraft/world/effect/MobEffect
    //   2155: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2158: ifeq -> 2181
    //   2161: aload #59
    //   2163: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FATIGUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2166: invokevirtual get : ()Ljava/lang/Object;
    //   2169: checkcast net/minecraft/world/effect/MobEffect
    //   2172: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2175: invokevirtual m_19557_ : ()I
    //   2178: goto -> 2182
    //   2181: iconst_0
    //   2182: sipush #2000
    //   2185: isub
    //   2186: iconst_0
    //   2187: invokestatic max : (II)I
    //   2190: i2d
    //   2191: dstore #33
    //   2193: aload #7
    //   2195: instanceof net/minecraft/world/entity/LivingEntity
    //   2198: ifeq -> 2223
    //   2201: aload #7
    //   2203: checkcast net/minecraft/world/entity/LivingEntity
    //   2206: astore #59
    //   2208: aload #59
    //   2210: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FATIGUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2213: invokevirtual get : ()Ljava/lang/Object;
    //   2216: checkcast net/minecraft/world/effect/MobEffect
    //   2219: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2222: pop
    //   2223: aload #7
    //   2225: instanceof net/minecraft/world/entity/LivingEntity
    //   2228: ifeq -> 2279
    //   2231: aload #7
    //   2233: checkcast net/minecraft/world/entity/LivingEntity
    //   2236: astore #59
    //   2238: aload #59
    //   2240: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2243: invokevirtual m_5776_ : ()Z
    //   2246: ifne -> 2279
    //   2249: aload #59
    //   2251: new net/minecraft/world/effect/MobEffectInstance
    //   2254: dup
    //   2255: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FATIGUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2258: invokevirtual get : ()Ljava/lang/Object;
    //   2261: checkcast net/minecraft/world/effect/MobEffect
    //   2264: dload #33
    //   2266: d2i
    //   2267: dload #25
    //   2269: d2i
    //   2270: iconst_0
    //   2271: iconst_0
    //   2272: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2275: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2278: pop
    //   2279: aload #7
    //   2281: instanceof net/minecraft/world/entity/LivingEntity
    //   2284: ifeq -> 2521
    //   2287: aload #7
    //   2289: checkcast net/minecraft/world/entity/LivingEntity
    //   2292: astore #58
    //   2294: aload #58
    //   2296: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.BRAIN_DAMAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   2299: invokevirtual get : ()Ljava/lang/Object;
    //   2302: checkcast net/minecraft/world/effect/MobEffect
    //   2305: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2308: ifeq -> 2521
    //   2311: aload #7
    //   2313: instanceof net/minecraft/world/entity/LivingEntity
    //   2316: ifeq -> 2363
    //   2319: aload #7
    //   2321: checkcast net/minecraft/world/entity/LivingEntity
    //   2324: astore #59
    //   2326: aload #59
    //   2328: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.BRAIN_DAMAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   2331: invokevirtual get : ()Ljava/lang/Object;
    //   2334: checkcast net/minecraft/world/effect/MobEffect
    //   2337: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2340: ifeq -> 2363
    //   2343: aload #59
    //   2345: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.BRAIN_DAMAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   2348: invokevirtual get : ()Ljava/lang/Object;
    //   2351: checkcast net/minecraft/world/effect/MobEffect
    //   2354: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2357: invokevirtual m_19564_ : ()I
    //   2360: goto -> 2364
    //   2363: iconst_0
    //   2364: iconst_0
    //   2365: invokestatic max : (II)I
    //   2368: i2d
    //   2369: dstore #25
    //   2371: aload #7
    //   2373: instanceof net/minecraft/world/entity/LivingEntity
    //   2376: ifeq -> 2423
    //   2379: aload #7
    //   2381: checkcast net/minecraft/world/entity/LivingEntity
    //   2384: astore #59
    //   2386: aload #59
    //   2388: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.BRAIN_DAMAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   2391: invokevirtual get : ()Ljava/lang/Object;
    //   2394: checkcast net/minecraft/world/effect/MobEffect
    //   2397: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2400: ifeq -> 2423
    //   2403: aload #59
    //   2405: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.BRAIN_DAMAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   2408: invokevirtual get : ()Ljava/lang/Object;
    //   2411: checkcast net/minecraft/world/effect/MobEffect
    //   2414: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2417: invokevirtual m_19557_ : ()I
    //   2420: goto -> 2424
    //   2423: iconst_0
    //   2424: sipush #2000
    //   2427: isub
    //   2428: iconst_0
    //   2429: invokestatic max : (II)I
    //   2432: i2d
    //   2433: dstore #33
    //   2435: aload #7
    //   2437: instanceof net/minecraft/world/entity/LivingEntity
    //   2440: ifeq -> 2465
    //   2443: aload #7
    //   2445: checkcast net/minecraft/world/entity/LivingEntity
    //   2448: astore #59
    //   2450: aload #59
    //   2452: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.BRAIN_DAMAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   2455: invokevirtual get : ()Ljava/lang/Object;
    //   2458: checkcast net/minecraft/world/effect/MobEffect
    //   2461: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2464: pop
    //   2465: aload #7
    //   2467: instanceof net/minecraft/world/entity/LivingEntity
    //   2470: ifeq -> 2521
    //   2473: aload #7
    //   2475: checkcast net/minecraft/world/entity/LivingEntity
    //   2478: astore #59
    //   2480: aload #59
    //   2482: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2485: invokevirtual m_5776_ : ()Z
    //   2488: ifne -> 2521
    //   2491: aload #59
    //   2493: new net/minecraft/world/effect/MobEffectInstance
    //   2496: dup
    //   2497: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.BRAIN_DAMAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   2500: invokevirtual get : ()Ljava/lang/Object;
    //   2503: checkcast net/minecraft/world/effect/MobEffect
    //   2506: dload #33
    //   2508: d2i
    //   2509: dload #25
    //   2511: d2i
    //   2512: iconst_0
    //   2513: iconst_0
    //   2514: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2517: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2520: pop
    //   2521: aload #7
    //   2523: instanceof net/minecraft/server/level/ServerPlayer
    //   2526: ifeq -> 2628
    //   2529: aload #7
    //   2531: checkcast net/minecraft/server/level/ServerPlayer
    //   2534: astore #58
    //   2536: aload #58
    //   2538: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2541: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2544: new net/minecraft/resources/ResourceLocation
    //   2547: dup
    //   2548: ldc 'jujutsucraft:black_flash'
    //   2550: invokespecial <init> : (Ljava/lang/String;)V
    //   2553: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2556: astore #59
    //   2558: aload #58
    //   2560: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2563: aload #59
    //   2565: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2568: astore #60
    //   2570: aload #60
    //   2572: invokevirtual m_8193_ : ()Z
    //   2575: ifne -> 2628
    //   2578: aload #60
    //   2580: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   2583: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2588: astore #61
    //   2590: aload #61
    //   2592: invokeinterface hasNext : ()Z
    //   2597: ifeq -> 2628
    //   2600: aload #61
    //   2602: invokeinterface next : ()Ljava/lang/Object;
    //   2607: checkcast java/lang/String
    //   2610: astore #62
    //   2612: aload #58
    //   2614: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2617: aload #59
    //   2619: aload #62
    //   2621: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   2624: pop
    //   2625: goto -> 2590
    //   2628: iconst_1
    //   2629: istore #16
    //   2631: aload #7
    //   2633: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   2636: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   2639: new net/minecraft/resources/ResourceLocation
    //   2642: dup
    //   2643: ldc_w 'forge:ranged_ammo'
    //   2646: invokespecial <init> : (Ljava/lang/String;)V
    //   2649: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2652: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2655: ifeq -> 2713
    //   2658: aload #7
    //   2660: invokevirtual m_6084_ : ()Z
    //   2663: ifeq -> 2713
    //   2666: aload #56
    //   2668: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   2671: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   2674: new net/minecraft/resources/ResourceLocation
    //   2677: dup
    //   2678: ldc_w 'forge:ranged_ammo'
    //   2681: invokespecial <init> : (Ljava/lang/String;)V
    //   2684: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2687: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2690: ifeq -> 2713
    //   2693: aload #56
    //   2695: invokevirtual m_6084_ : ()Z
    //   2698: ifeq -> 2713
    //   2701: aload #7
    //   2703: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2706: ldc_w 'Stop'
    //   2709: iconst_1
    //   2710: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2713: aload #56
    //   2715: instanceof net/minecraft/world/entity/projectile/Projectile
    //   2718: ifeq -> 2739
    //   2721: aload #56
    //   2723: checkcast net/minecraft/world/entity/projectile/Projectile
    //   2726: astore #57
    //   2728: aload #57
    //   2730: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2733: invokevirtual m_82553_ : ()D
    //   2736: goto -> 2740
    //   2739: dconst_0
    //   2740: dconst_0
    //   2741: dcmpl
    //   2742: ifle -> 2791
    //   2745: aload #7
    //   2747: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2750: ldc_w 'projectile_type'
    //   2753: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2756: dconst_0
    //   2757: dcmpl
    //   2758: ifeq -> 2791
    //   2761: aload #56
    //   2763: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2766: ldc 'Damage'
    //   2768: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2771: aload #7
    //   2773: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2776: ldc 'Damage'
    //   2778: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2781: dcmpg
    //   2782: ifge -> 2791
    //   2785: iconst_1
    //   2786: istore #16
    //   2788: iconst_1
    //   2789: istore #14
    //   2791: aload #7
    //   2793: aload #56
    //   2795: if_acmpeq -> 3786
    //   2798: iload #14
    //   2800: ifeq -> 3786
    //   2803: dload #21
    //   2805: dconst_0
    //   2806: dcmpl
    //   2807: ifle -> 3786
    //   2810: aload #56
    //   2812: invokevirtual m_20185_ : ()D
    //   2815: aload #7
    //   2817: invokevirtual m_20185_ : ()D
    //   2820: dsub
    //   2821: dstore #23
    //   2823: aload #56
    //   2825: invokevirtual m_20186_ : ()D
    //   2828: aload #7
    //   2830: invokevirtual m_20186_ : ()D
    //   2833: dsub
    //   2834: dstore #41
    //   2836: aload #56
    //   2838: invokevirtual m_20189_ : ()D
    //   2841: aload #7
    //   2843: invokevirtual m_20189_ : ()D
    //   2846: dsub
    //   2847: dstore #27
    //   2849: aload #56
    //   2851: invokevirtual m_20096_ : ()Z
    //   2854: ifeq -> 2864
    //   2857: dload #41
    //   2859: invokestatic abs : (D)D
    //   2862: dstore #41
    //   2864: dload #23
    //   2866: dconst_0
    //   2867: dcmpl
    //   2868: ifne -> 2910
    //   2871: dload #27
    //   2873: dconst_0
    //   2874: dcmpl
    //   2875: ifne -> 2910
    //   2878: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2881: dload #41
    //   2883: ldc2_w -1.0
    //   2886: dmul
    //   2887: dload #41
    //   2889: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2892: dstore #23
    //   2894: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2897: dload #41
    //   2899: ldc2_w -1.0
    //   2902: dmul
    //   2903: dload #41
    //   2905: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2908: dstore #27
    //   2910: dload #23
    //   2912: dload #23
    //   2914: dmul
    //   2915: dload #41
    //   2917: dload #41
    //   2919: dmul
    //   2920: dadd
    //   2921: dload #27
    //   2923: dload #27
    //   2925: dmul
    //   2926: dadd
    //   2927: invokestatic sqrt : (D)D
    //   2930: dstore #43
    //   2932: dload #43
    //   2934: dconst_0
    //   2935: dcmpl
    //   2936: ifeq -> 3786
    //   2939: dload #21
    //   2941: ldc2_w 3.0
    //   2944: dmul
    //   2945: dstore #21
    //   2947: dload #23
    //   2949: dload #43
    //   2951: ddiv
    //   2952: dload #21
    //   2954: dmul
    //   2955: dstore #23
    //   2957: dload #41
    //   2959: dload #43
    //   2961: ddiv
    //   2962: dload #21
    //   2964: dmul
    //   2965: dstore #41
    //   2967: dload #27
    //   2969: dload #43
    //   2971: ddiv
    //   2972: dload #21
    //   2974: dmul
    //   2975: dstore #27
    //   2977: dload #41
    //   2979: dload #49
    //   2981: dcmpl
    //   2982: ifle -> 3075
    //   2985: dload #23
    //   2987: dload #23
    //   2989: dmul
    //   2990: dload #41
    //   2992: dload #41
    //   2994: dmul
    //   2995: dadd
    //   2996: dload #27
    //   2998: dload #27
    //   3000: dmul
    //   3001: dadd
    //   3002: invokestatic sqrt : (D)D
    //   3005: dstore #47
    //   3007: dload #23
    //   3009: dload #23
    //   3011: dmul
    //   3012: dload #27
    //   3014: dload #27
    //   3016: dmul
    //   3017: dadd
    //   3018: invokestatic sqrt : (D)D
    //   3021: dstore #45
    //   3023: dload #47
    //   3025: dload #47
    //   3027: dmul
    //   3028: dload #49
    //   3030: dload #49
    //   3032: dmul
    //   3033: dsub
    //   3034: invokestatic sqrt : (D)D
    //   3037: dstore #21
    //   3039: dload #21
    //   3041: dload #45
    //   3043: dconst_0
    //   3044: dcmpl
    //   3045: ifeq -> 3053
    //   3048: dload #45
    //   3050: goto -> 3054
    //   3053: dconst_1
    //   3054: ddiv
    //   3055: dstore #21
    //   3057: dload #23
    //   3059: dload #21
    //   3061: dmul
    //   3062: dstore #23
    //   3064: dload #49
    //   3066: dstore #41
    //   3068: dload #27
    //   3070: dload #21
    //   3072: dmul
    //   3073: dstore #27
    //   3075: aload_0
    //   3076: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   3079: getfield BlastGame : Z
    //   3082: ifeq -> 3540
    //   3085: ldc_w 4.0
    //   3088: fconst_1
    //   3089: aload #56
    //   3091: instanceof net/minecraft/world/entity/LivingEntity
    //   3094: ifeq -> 3112
    //   3097: aload #56
    //   3099: checkcast net/minecraft/world/entity/LivingEntity
    //   3102: astore #58
    //   3104: aload #58
    //   3106: invokevirtual m_21223_ : ()F
    //   3109: goto -> 3115
    //   3112: ldc_w -1.0
    //   3115: fconst_1
    //   3116: invokestatic max : (FF)F
    //   3119: aload #56
    //   3121: instanceof net/minecraft/world/entity/LivingEntity
    //   3124: ifeq -> 3142
    //   3127: aload #56
    //   3129: checkcast net/minecraft/world/entity/LivingEntity
    //   3132: astore #57
    //   3134: aload #57
    //   3136: invokevirtual m_21233_ : ()F
    //   3139: goto -> 3145
    //   3142: ldc_w -1.0
    //   3145: fconst_1
    //   3146: invokestatic max : (FF)F
    //   3149: fdiv
    //   3150: fsub
    //   3151: fmul
    //   3152: f2d
    //   3153: dstore #21
    //   3155: dload #23
    //   3157: dload #21
    //   3159: dmul
    //   3160: dstore #23
    //   3162: dload #41
    //   3164: dload #21
    //   3166: dmul
    //   3167: dstore #41
    //   3169: dload #27
    //   3171: dload #21
    //   3173: dmul
    //   3174: dstore #27
    //   3176: aload #56
    //   3178: instanceof net/minecraft/world/entity/LivingEntity
    //   3181: ifeq -> 3228
    //   3184: aload #56
    //   3186: checkcast net/minecraft/world/entity/LivingEntity
    //   3189: astore #57
    //   3191: aload #57
    //   3193: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   3196: invokevirtual get : ()Ljava/lang/Object;
    //   3199: checkcast net/minecraft/world/effect/MobEffect
    //   3202: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3205: ifeq -> 3228
    //   3208: aload #57
    //   3210: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   3213: invokevirtual get : ()Ljava/lang/Object;
    //   3216: checkcast net/minecraft/world/effect/MobEffect
    //   3219: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   3222: invokevirtual m_19564_ : ()I
    //   3225: goto -> 3229
    //   3228: iconst_0
    //   3229: iconst_1
    //   3230: if_icmpge -> 3540
    //   3233: dload #23
    //   3235: dload #23
    //   3237: dmul
    //   3238: dload #41
    //   3240: dload #41
    //   3242: dmul
    //   3243: dadd
    //   3244: dload #27
    //   3246: dload #27
    //   3248: dmul
    //   3249: dadd
    //   3250: ldc2_w 100.0
    //   3253: dcmpl
    //   3254: ifle -> 3540
    //   3257: aload_0
    //   3258: instanceof net/minecraft/server/level/ServerLevel
    //   3261: ifeq -> 3325
    //   3264: aload_0
    //   3265: checkcast net/minecraft/server/level/ServerLevel
    //   3268: astore #58
    //   3270: aload #58
    //   3272: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BLACK_FLASH_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   3275: invokevirtual get : ()Ljava/lang/Object;
    //   3278: checkcast net/minecraft/core/particles/SimpleParticleType
    //   3281: aload #56
    //   3283: invokevirtual m_20185_ : ()D
    //   3286: aload #56
    //   3288: invokevirtual m_20186_ : ()D
    //   3291: aload #56
    //   3293: invokevirtual m_20206_ : ()F
    //   3296: f2d
    //   3297: ldc2_w 0.5
    //   3300: dmul
    //   3301: dadd
    //   3302: aload #56
    //   3304: invokevirtual m_20189_ : ()D
    //   3307: bipush #50
    //   3309: ldc2_w 2.0
    //   3312: ldc2_w 2.0
    //   3315: ldc2_w 2.0
    //   3318: ldc2_w 2.0
    //   3321: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3324: pop
    //   3325: aload_0
    //   3326: instanceof net/minecraft/server/level/ServerLevel
    //   3329: ifeq -> 3393
    //   3332: aload_0
    //   3333: checkcast net/minecraft/server/level/ServerLevel
    //   3336: astore #58
    //   3338: aload #58
    //   3340: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BROKEN_GLASS_SMALL : Lnet/minecraftforge/registries/RegistryObject;
    //   3343: invokevirtual get : ()Ljava/lang/Object;
    //   3346: checkcast net/minecraft/core/particles/SimpleParticleType
    //   3349: aload #56
    //   3351: invokevirtual m_20185_ : ()D
    //   3354: aload #56
    //   3356: invokevirtual m_20186_ : ()D
    //   3359: aload #56
    //   3361: invokevirtual m_20206_ : ()F
    //   3364: f2d
    //   3365: ldc2_w 0.5
    //   3368: dmul
    //   3369: dadd
    //   3370: aload #56
    //   3372: invokevirtual m_20189_ : ()D
    //   3375: bipush #50
    //   3377: ldc2_w 2.0
    //   3380: ldc2_w 2.0
    //   3383: ldc2_w 2.0
    //   3386: ldc2_w 2.0
    //   3389: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3392: pop
    //   3393: aload_0
    //   3394: instanceof net/minecraft/world/level/Level
    //   3397: ifeq -> 3540
    //   3400: aload_0
    //   3401: checkcast net/minecraft/world/level/Level
    //   3404: astore #58
    //   3406: aload #58
    //   3408: invokevirtual m_5776_ : ()Z
    //   3411: ifne -> 3480
    //   3414: aload #58
    //   3416: aconst_null
    //   3417: aload #56
    //   3419: invokevirtual m_20185_ : ()D
    //   3422: aload #56
    //   3424: invokevirtual m_20186_ : ()D
    //   3427: aload #56
    //   3429: invokevirtual m_20206_ : ()F
    //   3432: f2d
    //   3433: ldc2_w 0.5
    //   3436: dmul
    //   3437: dadd
    //   3438: aload #56
    //   3440: invokevirtual m_20189_ : ()D
    //   3443: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3446: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3449: new net/minecraft/resources/ResourceLocation
    //   3452: dup
    //   3453: ldc_w 'jujutsucraft:critical'
    //   3456: invokespecial <init> : (Ljava/lang/String;)V
    //   3459: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3464: checkcast net/minecraft/sounds/SoundEvent
    //   3467: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3470: ldc_w 4.0
    //   3473: fconst_1
    //   3474: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3477: goto -> 3540
    //   3480: aload #58
    //   3482: aload #56
    //   3484: invokevirtual m_20185_ : ()D
    //   3487: aload #56
    //   3489: invokevirtual m_20186_ : ()D
    //   3492: aload #56
    //   3494: invokevirtual m_20206_ : ()F
    //   3497: f2d
    //   3498: ldc2_w 0.5
    //   3501: dmul
    //   3502: dadd
    //   3503: aload #56
    //   3505: invokevirtual m_20189_ : ()D
    //   3508: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3511: new net/minecraft/resources/ResourceLocation
    //   3514: dup
    //   3515: ldc_w 'jujutsucraft:critical'
    //   3518: invokespecial <init> : (Ljava/lang/String;)V
    //   3521: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3526: checkcast net/minecraft/sounds/SoundEvent
    //   3529: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3532: ldc_w 4.0
    //   3535: fconst_1
    //   3536: iconst_0
    //   3537: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3540: dload #23
    //   3542: aload #7
    //   3544: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3547: ldc_w 'x_knockback'
    //   3550: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3553: dadd
    //   3554: dstore #23
    //   3556: dload #41
    //   3558: aload #7
    //   3560: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3563: ldc_w 'y_knockback'
    //   3566: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3569: dadd
    //   3570: dstore #41
    //   3572: dload #27
    //   3574: aload #7
    //   3576: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3579: ldc_w 'z_knockback'
    //   3582: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3585: dadd
    //   3586: dstore #27
    //   3588: aload #7
    //   3590: instanceof net/minecraft/world/entity/LivingEntity
    //   3593: ifeq -> 3693
    //   3596: aload #7
    //   3598: checkcast net/minecraft/world/entity/LivingEntity
    //   3601: astore #57
    //   3603: aload #57
    //   3605: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3608: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22278_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   3611: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3614: ifeq -> 3693
    //   3617: aload #56
    //   3619: instanceof net/minecraft/world/entity/LivingEntity
    //   3622: ifeq -> 3660
    //   3625: aload #56
    //   3627: checkcast net/minecraft/world/entity/LivingEntity
    //   3630: astore #58
    //   3632: aload #58
    //   3634: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3637: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22278_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   3640: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3643: ifeq -> 3660
    //   3646: aload #58
    //   3648: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22278_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   3651: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3654: invokevirtual m_22115_ : ()D
    //   3657: goto -> 3661
    //   3660: dconst_0
    //   3661: dconst_0
    //   3662: invokestatic max : (DD)D
    //   3665: dconst_1
    //   3666: dadd
    //   3667: invokestatic sqrt : (D)D
    //   3670: dstore #21
    //   3672: dload #23
    //   3674: dload #21
    //   3676: ddiv
    //   3677: dstore #23
    //   3679: dload #41
    //   3681: dload #21
    //   3683: ddiv
    //   3684: dstore #41
    //   3686: dload #27
    //   3688: dload #21
    //   3690: ddiv
    //   3691: dstore #27
    //   3693: aload #56
    //   3695: new net/minecraft/world/phys/Vec3
    //   3698: dup
    //   3699: dload #23
    //   3701: dload #41
    //   3703: dload #27
    //   3705: invokespecial <init> : (DDD)V
    //   3708: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   3711: aload #56
    //   3713: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3716: ldc_w 'old_x_position'
    //   3719: aload #56
    //   3721: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3724: ldc_w 'old_x_position'
    //   3727: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3730: dload #23
    //   3732: dsub
    //   3733: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3736: aload #56
    //   3738: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3741: ldc_w 'old_y_position'
    //   3744: aload #56
    //   3746: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3749: ldc_w 'old_y_position'
    //   3752: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3755: dload #41
    //   3757: dsub
    //   3758: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3761: aload #56
    //   3763: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3766: ldc_w 'old_z_position'
    //   3769: aload #56
    //   3771: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3774: ldc_w 'old_z_position'
    //   3777: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3780: dload #27
    //   3782: dsub
    //   3783: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3786: goto -> 1152
    //   3789: aload #7
    //   3791: instanceof net/minecraft/world/entity/LivingEntity
    //   3794: ifeq -> 3992
    //   3797: aload #7
    //   3799: checkcast net/minecraft/world/entity/LivingEntity
    //   3802: astore #53
    //   3804: aload #53
    //   3806: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   3809: invokevirtual get : ()Ljava/lang/Object;
    //   3812: checkcast net/minecraft/world/effect/MobEffect
    //   3815: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3818: ifeq -> 3992
    //   3821: aload #7
    //   3823: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3826: ldc_w 'Failed'
    //   3829: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   3832: ifne -> 3992
    //   3835: aload #7
    //   3837: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3840: ldc 'attack'
    //   3842: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   3845: ifne -> 3992
    //   3848: aload #7
    //   3850: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3853: ldc_w 'DomainAttack'
    //   3856: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   3859: ifne -> 3992
    //   3862: aload #7
    //   3864: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3867: ldc_w 'x_pos_doma'
    //   3870: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3873: dstore #19
    //   3875: aload #7
    //   3877: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3880: ldc_w 'y_pos_doma'
    //   3883: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3886: dstore #29
    //   3888: aload #7
    //   3890: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3893: ldc_w 'z_pos_doma'
    //   3896: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3899: dstore #37
    //   3901: aload_0
    //   3902: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   3905: getfield DomainExpansionRadius : D
    //   3908: aload #7
    //   3910: instanceof net/minecraft/world/entity/LivingEntity
    //   3913: ifeq -> 3960
    //   3916: aload #7
    //   3918: checkcast net/minecraft/world/entity/LivingEntity
    //   3921: astore #54
    //   3923: aload #54
    //   3925: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   3928: invokevirtual get : ()Ljava/lang/Object;
    //   3931: checkcast net/minecraft/world/effect/MobEffect
    //   3934: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3937: ifeq -> 3960
    //   3940: aload #54
    //   3942: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   3945: invokevirtual get : ()Ljava/lang/Object;
    //   3948: checkcast net/minecraft/world/effect/MobEffect
    //   3951: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   3954: invokevirtual m_19564_ : ()I
    //   3957: goto -> 3961
    //   3960: iconst_0
    //   3961: ifle -> 3969
    //   3964: bipush #6
    //   3966: goto -> 3970
    //   3969: iconst_2
    //   3970: i2d
    //   3971: dmul
    //   3972: dstore #17
    //   3974: aload #7
    //   3976: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3979: ldc_w 'DomainAttack'
    //   3982: iconst_1
    //   3983: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3986: iinc #52, 1
    //   3989: goto -> 1087
    //   3992: aload #7
    //   3994: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3997: ldc_w 'effect'
    //   4000: dconst_0
    //   4001: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4004: aload #7
    //   4006: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4009: ldc_w 'effectConfirm'
    //   4012: dconst_0
    //   4013: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4016: aload #7
    //   4018: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4021: ldc_w 'projectile_type'
    //   4024: dconst_0
    //   4025: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4028: aload #7
    //   4030: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4033: ldc 'attack'
    //   4035: iconst_0
    //   4036: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   4039: aload #7
    //   4041: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4044: ldc_w 'ignore'
    //   4047: iconst_0
    //   4048: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   4051: aload #7
    //   4053: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4056: ldc_w 'DomainAttack'
    //   4059: iconst_0
    //   4060: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   4063: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #46	-> 0
    //   #47	-> 5
    //   #48	-> 6
    //   #49	-> 9
    //   #50	-> 12
    //   #51	-> 15
    //   #52	-> 18
    //   #53	-> 21
    //   #54	-> 24
    //   #55	-> 27
    //   #56	-> 30
    //   #57	-> 33
    //   #58	-> 36
    //   #59	-> 39
    //   #60	-> 42
    //   #61	-> 45
    //   #62	-> 48
    //   #63	-> 51
    //   #64	-> 54
    //   #65	-> 57
    //   #66	-> 60
    //   #67	-> 63
    //   #68	-> 66
    //   #69	-> 69
    //   #70	-> 72
    //   #71	-> 75
    //   #72	-> 78
    //   #73	-> 81
    //   #74	-> 84
    //   #75	-> 87
    //   #76	-> 95
    //   #78	-> 113
    //   #79	-> 137
    //   #80	-> 161
    //   #81	-> 187
    //   #82	-> 222
    //   #83	-> 227
    //   #84	-> 239
    //   #85	-> 254
    //   #86	-> 282
    //   #87	-> 302
    //   #86	-> 348
    //   #90	-> 351
    //   #91	-> 354
    //   #92	-> 359
    //   #93	-> 421
    //   #94	-> 453
    //   #95	-> 456
    //   #96	-> 488
    //   #98	-> 551
    //   #100	-> 583
    //   #102	-> 650
    //   #103	-> 666
    //   #104	-> 686
    //   #105	-> 723
    //   #106	-> 747
    //   #108	-> 753
    //   #109	-> 809
    //   #111	-> 817
    //   #114	-> 876
    //   #116	-> 884
    //   #117	-> 955
    //   #118	-> 974
    //   #119	-> 988
    //   #120	-> 998
    //   #121	-> 1001
    //   #118	-> 1004
    //   #127	-> 1010
    //   #128	-> 1027
    //   #130	-> 1044
    //   #131	-> 1052
    //   #133	-> 1056
    //   #134	-> 1059
    //   #135	-> 1062
    //   #136	-> 1066
    //   #137	-> 1079
    //   #138	-> 1084
    //   #140	-> 1093
    //   #141	-> 1108
    //   #142	-> 1143
    //   #143	-> 1174
    //   #144	-> 1177
    //   #145	-> 1180
    //   #146	-> 1189
    //   #147	-> 1201
    //   #148	-> 1213
    //   #149	-> 1221
    //   #151	-> 1235
    //   #152	-> 1239
    //   #153	-> 1258
    //   #154	-> 1283
    //   #153	-> 1338
    //   #157	-> 1342
    //   #160	-> 1345
    //   #161	-> 1361
    //   #162	-> 1373
    //   #163	-> 1377
    //   #164	-> 1409
    //   #165	-> 1438
    //   #167	-> 1489
    //   #168	-> 1522
    //   #169	-> 1530
    //   #171	-> 1536
    //   #174	-> 1539
    //   #175	-> 1543
    //   #176	-> 1547
    //   #177	-> 1557
    //   #178	-> 1560
    //   #179	-> 1579
    //   #180	-> 1627
    //   #181	-> 1638
    //   #184	-> 1665
    //   #185	-> 1678
    //   #186	-> 1686
    //   #187	-> 1693
    //   #188	-> 1722
    //   #189	-> 1729
    //   #188	-> 1771
    //   #191	-> 1775
    //   #192	-> 1808
    //   #193	-> 1811
    //   #194	-> 1823
    //   #195	-> 1828
    //   #196	-> 1831
    //   #197	-> 1839
    //   #198	-> 1859
    //   #199	-> 1873
    //   #200	-> 1887
    //   #201	-> 1901
    //   #204	-> 1908
    //   #205	-> 1921
    //   #206	-> 1958
    //   #207	-> 1963
    //   #210	-> 1983
    //   #211	-> 2009
    //   #212	-> 2037
    //   #213	-> 2069
    //   #214	-> 2129
    //   #216	-> 2193
    //   #217	-> 2208
    //   #218	-> 2223
    //   #219	-> 2249
    //   #221	-> 2279
    //   #223	-> 2311
    //   #222	-> 2365
    //   #225	-> 2371
    //   #227	-> 2435
    //   #228	-> 2450
    //   #229	-> 2465
    //   #230	-> 2491
    //   #232	-> 2521
    //   #233	-> 2536
    //   #234	-> 2558
    //   #235	-> 2570
    //   #236	-> 2578
    //   #237	-> 2612
    //   #241	-> 2628
    //   #244	-> 2631
    //   #245	-> 2668
    //   #246	-> 2701
    //   #249	-> 2713
    //   #250	-> 2745
    //   #251	-> 2761
    //   #252	-> 2785
    //   #253	-> 2788
    //   #257	-> 2791
    //   #258	-> 2798
    //   #259	-> 2810
    //   #260	-> 2823
    //   #261	-> 2836
    //   #262	-> 2849
    //   #263	-> 2857
    //   #265	-> 2864
    //   #266	-> 2878
    //   #267	-> 2894
    //   #269	-> 2910
    //   #270	-> 2932
    //   #271	-> 2939
    //   #272	-> 2947
    //   #273	-> 2957
    //   #274	-> 2967
    //   #275	-> 2977
    //   #276	-> 2985
    //   #277	-> 3007
    //   #278	-> 3023
    //   #279	-> 3039
    //   #280	-> 3057
    //   #281	-> 3064
    //   #282	-> 3068
    //   #284	-> 3075
    //   #285	-> 3085
    //   #286	-> 3155
    //   #287	-> 3162
    //   #288	-> 3169
    //   #289	-> 3176
    //   #290	-> 3233
    //   #291	-> 3257
    //   #292	-> 3270
    //   #293	-> 3304
    //   #292	-> 3321
    //   #294	-> 3325
    //   #295	-> 3338
    //   #296	-> 3372
    //   #295	-> 3389
    //   #297	-> 3393
    //   #298	-> 3406
    //   #299	-> 3414
    //   #300	-> 3459
    //   #299	-> 3474
    //   #302	-> 3480
    //   #303	-> 3521
    //   #302	-> 3537
    //   #309	-> 3540
    //   #310	-> 3556
    //   #311	-> 3572
    //   #312	-> 3588
    //   #313	-> 3617
    //   #314	-> 3646
    //   #315	-> 3660
    //   #313	-> 3662
    //   #316	-> 3672
    //   #317	-> 3679
    //   #318	-> 3686
    //   #320	-> 3693
    //   #321	-> 3711
    //   #322	-> 3736
    //   #323	-> 3761
    //   #328	-> 3786
    //   #330	-> 3789
    //   #331	-> 3850
    //   #332	-> 3862
    //   #333	-> 3875
    //   #334	-> 3888
    //   #336	-> 3901
    //   #335	-> 3902
    //   #336	-> 3908
    //   #337	-> 3974
    //   #138	-> 3986
    //   #342	-> 3992
    //   #343	-> 4004
    //   #344	-> 4016
    //   #345	-> 4028
    //   #346	-> 4039
    //   #347	-> 4051
    //   #348	-> 4063
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   176	46	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   509	37	53	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   471	80	52	_livEnt17	Lnet/minecraft/world/entity/LivingEntity;
    //   605	37	53	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   566	84	52	_livEnt19	Lnet/minecraft/world/entity/LivingEntity;
    //   673	48	52	_plr22	Lnet/minecraft/server/level/ServerPlayer;
    //   768	37	52	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   902	8	53	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   932	8	52	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   977	33	52	index0	I
    //   1239	103	57	_ent	Lnet/minecraft/world/entity/Entity;
    //   1424	9	57	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1504	8	57	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1594	17	57	_livEnt48	Lnet/minecraft/world/entity/LivingEntity;
    //   1708	9	57	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1790	8	57	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1958	25	59	entityToSpawn	Lnet/minecraft/world/entity/Entity;
    //   1921	62	58	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1998	39	58	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2084	37	59	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2144	37	59	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2208	15	59	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2238	41	59	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2052	227	58	_livEnt62	Lnet/minecraft/world/entity/LivingEntity;
    //   2326	37	59	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2386	37	59	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2450	15	59	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2480	41	59	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2294	227	58	_livEnt67	Lnet/minecraft/world/entity/LivingEntity;
    //   2612	13	62	criteria	Ljava/lang/String;
    //   2558	70	59	_adv	Lnet/minecraft/advancements/Advancement;
    //   2570	58	60	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   2536	92	58	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   2728	11	57	_projEnt	Lnet/minecraft/world/entity/projectile/Projectile;
    //   3104	8	58	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3134	8	57	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3191	37	57	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3270	55	58	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3338	55	58	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3406	134	58	_level	Lnet/minecraft/world/level/Level;
    //   3632	28	58	_livingEntity114	Lnet/minecraft/world/entity/LivingEntity;
    //   3603	90	57	_livingEntity113	Lnet/minecraft/world/entity/LivingEntity;
    //   1174	2612	56	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1108	2681	53	_center	Lnet/minecraft/world/phys/Vec3;
    //   1143	2646	54	_entfound	Ljava/util/List;
    //   3923	37	54	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3804	182	53	_livEnt123	Lnet/minecraft/world/entity/LivingEntity;
    //   1087	2905	52	index1	I
    //   0	4064	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	4064	1	x	D
    //   0	4064	3	y	D
    //   0	4064	5	z	D
    //   0	4064	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	4055	8	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	4052	9	logicDamageEffect	Z
    //   15	4049	10	guard	Z
    //   18	4046	11	betrayal	Z
    //   21	4043	12	BlackFlash	Z
    //   24	4040	13	highPower	Z
    //   27	4037	14	logic_knockback	Z
    //   30	4034	15	blackflashable	Z
    //   33	4031	16	logic_swing	Z
    //   36	4028	17	range	D
    //   39	4025	19	x_pos	D
    //   42	4022	21	knockback	D
    //   45	4019	23	x_knockback	D
    //   48	4016	25	num1	D
    //   51	4013	27	z_knockback	D
    //   54	4010	29	y_pos	D
    //   57	4007	31	damage_source_player	D
    //   60	4004	33	num2	D
    //   63	4001	35	old_health	D
    //   66	3998	37	z_pos	D
    //   69	3995	39	damage_sorce	D
    //   72	3992	41	y_knockback	D
    //   75	3989	43	distance	D
    //   78	3986	45	H_original	D
    //   81	3983	47	M_original	D
    //   84	3980	49	Y_limit	D
    //   87	3977	51	pVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1143	2646	54	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\RangeAttackProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */