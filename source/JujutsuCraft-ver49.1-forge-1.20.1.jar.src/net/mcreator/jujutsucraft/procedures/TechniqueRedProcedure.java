package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueRedProcedure {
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
    //   39: dconst_0
    //   40: dstore #28
    //   42: aload #7
    //   44: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   47: ldc 'cnt1'
    //   49: aload #7
    //   51: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   54: ldc 'cnt1'
    //   56: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   59: dconst_1
    //   60: dadd
    //   61: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   64: aload #7
    //   66: instanceof net/minecraft/world/entity/Mob
    //   69: ifeq -> 87
    //   72: aload #7
    //   74: checkcast net/minecraft/world/entity/Mob
    //   77: astore #30
    //   79: aload #30
    //   81: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   84: goto -> 88
    //   87: aconst_null
    //   88: instanceof net/minecraft/world/entity/LivingEntity
    //   91: ifeq -> 225
    //   94: aload #7
    //   96: instanceof net/minecraft/world/entity/Mob
    //   99: ifeq -> 117
    //   102: aload #7
    //   104: checkcast net/minecraft/world/entity/Mob
    //   107: astore #31
    //   109: aload #31
    //   111: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   114: goto -> 118
    //   117: aconst_null
    //   118: invokevirtual m_20185_ : ()D
    //   121: dstore #10
    //   123: aload #7
    //   125: instanceof net/minecraft/world/entity/Mob
    //   128: ifeq -> 146
    //   131: aload #7
    //   133: checkcast net/minecraft/world/entity/Mob
    //   136: astore #32
    //   138: aload #32
    //   140: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   143: goto -> 147
    //   146: aconst_null
    //   147: invokevirtual m_20186_ : ()D
    //   150: aload #7
    //   152: instanceof net/minecraft/world/entity/Mob
    //   155: ifeq -> 173
    //   158: aload #7
    //   160: checkcast net/minecraft/world/entity/Mob
    //   163: astore #31
    //   165: aload #31
    //   167: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   170: goto -> 174
    //   173: aconst_null
    //   174: invokevirtual m_20206_ : ()F
    //   177: f2d
    //   178: ldc2_w 0.5
    //   181: dmul
    //   182: dadd
    //   183: dstore #12
    //   185: aload #7
    //   187: instanceof net/minecraft/world/entity/Mob
    //   190: ifeq -> 208
    //   193: aload #7
    //   195: checkcast net/minecraft/world/entity/Mob
    //   198: astore #31
    //   200: aload #31
    //   202: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   205: goto -> 209
    //   208: aconst_null
    //   209: invokevirtual m_20189_ : ()D
    //   212: dstore #14
    //   214: dload #10
    //   216: dload #12
    //   218: dload #14
    //   220: aload #7
    //   222: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   225: aload #7
    //   227: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   230: ldc 'x_power'
    //   232: aload #7
    //   234: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   237: getfield f_82479_ : D
    //   240: ldc2_w 3.0
    //   243: dmul
    //   244: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   247: aload #7
    //   249: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   252: ldc 'y_power'
    //   254: aload #7
    //   256: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   259: getfield f_82480_ : D
    //   262: ldc2_w 3.0
    //   265: dmul
    //   266: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   269: aload #7
    //   271: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   274: ldc 'z_power'
    //   276: aload #7
    //   278: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   281: getfield f_82481_ : D
    //   284: ldc2_w 3.0
    //   287: dmul
    //   288: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   291: aload #7
    //   293: invokevirtual m_146908_ : ()F
    //   296: ldc 90.0
    //   298: fadd
    //   299: f2d
    //   300: invokestatic toRadians : (D)D
    //   303: dstore #18
    //   305: aload #7
    //   307: invokevirtual m_146909_ : ()F
    //   310: f2d
    //   311: invokestatic toRadians : (D)D
    //   314: dstore #20
    //   316: aload #7
    //   318: invokevirtual m_20185_ : ()D
    //   321: dload #18
    //   323: invokestatic cos : (D)D
    //   326: dload #20
    //   328: invokestatic cos : (D)D
    //   331: dmul
    //   332: fconst_1
    //   333: aload #7
    //   335: invokevirtual m_20205_ : ()F
    //   338: fadd
    //   339: f2d
    //   340: dmul
    //   341: dadd
    //   342: dstore #10
    //   344: aload #7
    //   346: invokevirtual m_20186_ : ()D
    //   349: aload #7
    //   351: invokevirtual m_20206_ : ()F
    //   354: f2d
    //   355: ldc2_w 0.9
    //   358: dmul
    //   359: dadd
    //   360: dload #20
    //   362: invokestatic sin : (D)D
    //   365: ldc2_w -1.0
    //   368: dmul
    //   369: fconst_1
    //   370: aload #7
    //   372: invokevirtual m_20205_ : ()F
    //   375: fadd
    //   376: f2d
    //   377: dmul
    //   378: dadd
    //   379: dstore #12
    //   381: aload #7
    //   383: invokevirtual m_20189_ : ()D
    //   386: dload #18
    //   388: invokestatic sin : (D)D
    //   391: dload #20
    //   393: invokestatic cos : (D)D
    //   396: dmul
    //   397: fconst_1
    //   398: aload #7
    //   400: invokevirtual m_20205_ : ()F
    //   403: fadd
    //   404: f2d
    //   405: dmul
    //   406: dadd
    //   407: dstore #14
    //   409: aload #7
    //   411: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   414: ldc 'cnt2'
    //   416: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   419: dconst_0
    //   420: dcmpl
    //   421: ifne -> 904
    //   424: aload #7
    //   426: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   429: ldc 'cnt2'
    //   431: dconst_1
    //   432: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   435: aload #7
    //   437: instanceof net/minecraft/world/entity/LivingEntity
    //   440: ifeq -> 483
    //   443: aload #7
    //   445: checkcast net/minecraft/world/entity/LivingEntity
    //   448: astore #30
    //   450: aload #30
    //   452: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   455: invokevirtual m_5776_ : ()Z
    //   458: ifne -> 483
    //   461: aload #30
    //   463: new net/minecraft/world/effect/MobEffectInstance
    //   466: dup
    //   467: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   470: bipush #10
    //   472: bipush #9
    //   474: iconst_0
    //   475: iconst_0
    //   476: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   479: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   482: pop
    //   483: aload #7
    //   485: instanceof net/minecraft/world/entity/LivingEntity
    //   488: ifeq -> 507
    //   491: aload #7
    //   493: checkcast net/minecraft/world/entity/LivingEntity
    //   496: astore #30
    //   498: aload #30
    //   500: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   503: iconst_1
    //   504: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   507: bipush #40
    //   509: aload #7
    //   511: instanceof net/minecraft/world/entity/LivingEntity
    //   514: ifeq -> 549
    //   517: aload #7
    //   519: checkcast net/minecraft/world/entity/LivingEntity
    //   522: astore #30
    //   524: aload #30
    //   526: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   529: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   532: ifeq -> 549
    //   535: aload #30
    //   537: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   540: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   543: invokevirtual m_19564_ : ()I
    //   546: goto -> 550
    //   549: iconst_0
    //   550: bipush #20
    //   552: imul
    //   553: iadd
    //   554: i2d
    //   555: dstore #16
    //   557: aload_0
    //   558: instanceof net/minecraft/server/level/ServerLevel
    //   561: ifeq -> 805
    //   564: aload_0
    //   565: checkcast net/minecraft/server/level/ServerLevel
    //   568: astore #30
    //   570: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.RED : Lnet/minecraftforge/registries/RegistryObject;
    //   573: invokevirtual get : ()Ljava/lang/Object;
    //   576: checkcast net/minecraft/world/entity/EntityType
    //   579: aload #30
    //   581: aconst_null
    //   582: aconst_null
    //   583: dload #10
    //   585: dload #12
    //   587: dload #14
    //   589: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   592: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   595: iconst_0
    //   596: iconst_0
    //   597: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   600: astore #31
    //   602: aload #31
    //   604: ifnull -> 805
    //   607: aload #31
    //   609: aload_0
    //   610: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   615: invokeinterface m_188501_ : ()F
    //   620: ldc 360.0
    //   622: fmul
    //   623: invokevirtual m_146922_ : (F)V
    //   626: aload #7
    //   628: aload #31
    //   630: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   633: aload #31
    //   635: astore #32
    //   637: aload #32
    //   639: aload #7
    //   641: invokevirtual m_146908_ : ()F
    //   644: invokevirtual m_146922_ : (F)V
    //   647: aload #32
    //   649: aload #7
    //   651: invokevirtual m_146909_ : ()F
    //   654: invokevirtual m_146926_ : (F)V
    //   657: aload #32
    //   659: aload #32
    //   661: invokevirtual m_146908_ : ()F
    //   664: invokevirtual m_5618_ : (F)V
    //   667: aload #32
    //   669: aload #32
    //   671: invokevirtual m_146908_ : ()F
    //   674: invokevirtual m_5616_ : (F)V
    //   677: aload #32
    //   679: aload #32
    //   681: invokevirtual m_146908_ : ()F
    //   684: putfield f_19859_ : F
    //   687: aload #32
    //   689: aload #32
    //   691: invokevirtual m_146909_ : ()F
    //   694: putfield f_19860_ : F
    //   697: aload #32
    //   699: instanceof net/minecraft/world/entity/LivingEntity
    //   702: ifeq -> 732
    //   705: aload #32
    //   707: checkcast net/minecraft/world/entity/LivingEntity
    //   710: astore #33
    //   712: aload #33
    //   714: aload #33
    //   716: invokevirtual m_146908_ : ()F
    //   719: putfield f_20884_ : F
    //   722: aload #33
    //   724: aload #33
    //   726: invokevirtual m_146908_ : ()F
    //   729: putfield f_20886_ : F
    //   732: aload #31
    //   734: instanceof net/minecraft/world/entity/LivingEntity
    //   737: ifeq -> 774
    //   740: aload #31
    //   742: checkcast net/minecraft/world/entity/LivingEntity
    //   745: astore #32
    //   747: aload #32
    //   749: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   752: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   755: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   758: ifeq -> 774
    //   761: aload #32
    //   763: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   766: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   769: dload #16
    //   771: invokevirtual m_22100_ : (D)V
    //   774: aload #31
    //   776: instanceof net/minecraft/world/entity/LivingEntity
    //   779: ifeq -> 797
    //   782: aload #31
    //   784: checkcast net/minecraft/world/entity/LivingEntity
    //   787: astore #32
    //   789: aload #32
    //   791: dload #16
    //   793: d2f
    //   794: invokevirtual m_21153_ : (F)V
    //   797: aload #30
    //   799: aload #31
    //   801: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   804: pop
    //   805: aload_0
    //   806: instanceof net/minecraft/world/level/Level
    //   809: ifeq -> 904
    //   812: aload_0
    //   813: checkcast net/minecraft/world/level/Level
    //   816: astore #30
    //   818: aload #30
    //   820: invokevirtual m_5776_ : ()Z
    //   823: ifne -> 868
    //   826: aload #30
    //   828: aconst_null
    //   829: dload_1
    //   830: dload_3
    //   831: dload #5
    //   833: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   836: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   839: new net/minecraft/resources/ResourceLocation
    //   842: dup
    //   843: ldc_w 'jujutsucraft:slow_motion_end'
    //   846: invokespecial <init> : (Ljava/lang/String;)V
    //   849: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   854: checkcast net/minecraft/sounds/SoundEvent
    //   857: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   860: fconst_1
    //   861: fconst_1
    //   862: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   865: goto -> 904
    //   868: aload #30
    //   870: dload_1
    //   871: dload_3
    //   872: dload #5
    //   874: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   877: new net/minecraft/resources/ResourceLocation
    //   880: dup
    //   881: ldc_w 'jujutsucraft:slow_motion_end'
    //   884: invokespecial <init> : (Ljava/lang/String;)V
    //   887: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   892: checkcast net/minecraft/sounds/SoundEvent
    //   895: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   898: fconst_1
    //   899: fconst_1
    //   900: iconst_0
    //   901: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   904: aload #7
    //   906: instanceof net/minecraft/world/entity/LivingEntity
    //   909: ifeq -> 967
    //   912: aload #7
    //   914: checkcast net/minecraft/world/entity/LivingEntity
    //   917: astore #30
    //   919: aload #30
    //   921: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   924: invokevirtual m_5776_ : ()Z
    //   927: ifne -> 967
    //   930: aload #30
    //   932: new net/minecraft/world/effect/MobEffectInstance
    //   935: dup
    //   936: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   939: invokevirtual get : ()Ljava/lang/Object;
    //   942: checkcast net/minecraft/world/effect/MobEffect
    //   945: aload #7
    //   947: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   950: ldc_w 'COOLDOWN_TICKS'
    //   953: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   956: d2i
    //   957: iconst_0
    //   958: iconst_0
    //   959: iconst_0
    //   960: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   963: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   966: pop
    //   967: aload #7
    //   969: instanceof net/minecraft/world/entity/LivingEntity
    //   972: ifeq -> 1013
    //   975: aload #7
    //   977: checkcast net/minecraft/world/entity/LivingEntity
    //   980: astore #30
    //   982: aload #30
    //   984: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   987: invokevirtual m_5776_ : ()Z
    //   990: ifne -> 1013
    //   993: aload #30
    //   995: new net/minecraft/world/effect/MobEffectInstance
    //   998: dup
    //   999: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1002: iconst_5
    //   1003: iconst_4
    //   1004: iconst_0
    //   1005: iconst_0
    //   1006: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1009: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1012: pop
    //   1013: aload #7
    //   1015: instanceof net/minecraft/world/entity/player/Player
    //   1018: ifne -> 1069
    //   1021: aload #7
    //   1023: instanceof net/minecraft/world/entity/LivingEntity
    //   1026: ifeq -> 1069
    //   1029: aload #7
    //   1031: checkcast net/minecraft/world/entity/LivingEntity
    //   1034: astore #30
    //   1036: aload #30
    //   1038: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1041: invokevirtual m_5776_ : ()Z
    //   1044: ifne -> 1069
    //   1047: aload #30
    //   1049: new net/minecraft/world/effect/MobEffectInstance
    //   1052: dup
    //   1053: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1056: bipush #15
    //   1058: bipush #9
    //   1060: iconst_0
    //   1061: iconst_0
    //   1062: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1065: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1068: pop
    //   1069: iconst_0
    //   1070: istore #9
    //   1072: new net/minecraft/world/phys/Vec3
    //   1075: dup
    //   1076: dload #10
    //   1078: dload #12
    //   1080: dload #14
    //   1082: invokespecial <init> : (DDD)V
    //   1085: astore #30
    //   1087: aload_0
    //   1088: ldc net/minecraft/world/entity/Entity
    //   1090: new net/minecraft/world/phys/AABB
    //   1093: dup
    //   1094: aload #30
    //   1096: aload #30
    //   1098: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1101: ldc2_w 16.0
    //   1104: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1107: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1112: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1117: astore #31
    //   1119: aload #31
    //   1121: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1126: astore #32
    //   1128: aload #32
    //   1130: invokeinterface hasNext : ()Z
    //   1135: ifeq -> 1319
    //   1138: aload #32
    //   1140: invokeinterface next : ()Ljava/lang/Object;
    //   1145: checkcast net/minecraft/world/entity/Entity
    //   1148: astore #33
    //   1150: aload #33
    //   1152: instanceof net/mcreator/jujutsucraft/entity/RedEntity
    //   1155: ifeq -> 1316
    //   1158: aload #7
    //   1160: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1163: ldc_w 'NameRanged'
    //   1166: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1169: aload #33
    //   1171: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1174: ldc_w 'NameRanged_ranged'
    //   1177: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1180: dcmpl
    //   1181: ifne -> 1316
    //   1184: iconst_1
    //   1185: istore #9
    //   1187: aload #33
    //   1189: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1192: ldc_w 'cnt6'
    //   1195: aload #33
    //   1197: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1200: ldc_w 'cnt6'
    //   1203: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1206: aload #7
    //   1208: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1211: ldc_w 'cnt6'
    //   1214: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1217: invokestatic max : (DD)D
    //   1220: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1223: aload #33
    //   1225: new net/minecraft/world/phys/Vec3
    //   1228: dup
    //   1229: aload #7
    //   1231: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1234: invokevirtual m_7096_ : ()D
    //   1237: aload #7
    //   1239: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1242: invokevirtual m_7098_ : ()D
    //   1245: aload #7
    //   1247: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1250: invokevirtual m_7094_ : ()D
    //   1253: invokespecial <init> : (DDD)V
    //   1256: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1259: aload #33
    //   1261: astore #34
    //   1263: aload #34
    //   1265: dload #10
    //   1267: dload #12
    //   1269: dload #14
    //   1271: invokevirtual m_6021_ : (DDD)V
    //   1274: aload #34
    //   1276: instanceof net/minecraft/server/level/ServerPlayer
    //   1279: ifeq -> 1313
    //   1282: aload #34
    //   1284: checkcast net/minecraft/server/level/ServerPlayer
    //   1287: astore #35
    //   1289: aload #35
    //   1291: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1294: dload #10
    //   1296: dload #12
    //   1298: dload #14
    //   1300: aload #34
    //   1302: invokevirtual m_146908_ : ()F
    //   1305: aload #34
    //   1307: invokevirtual m_146909_ : ()F
    //   1310: invokevirtual m_9774_ : (DDDFF)V
    //   1313: goto -> 1319
    //   1316: goto -> 1128
    //   1319: aload #7
    //   1321: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1324: ldc 'cnt1'
    //   1326: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1329: ldc2_w 20.0
    //   1332: dcmpl
    //   1333: iflt -> 2219
    //   1336: iload #9
    //   1338: ifeq -> 2219
    //   1341: aload #7
    //   1343: instanceof net/minecraft/world/entity/Mob
    //   1346: ifeq -> 1364
    //   1349: aload #7
    //   1351: checkcast net/minecraft/world/entity/Mob
    //   1354: astore #30
    //   1356: aload #30
    //   1358: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1361: goto -> 1365
    //   1364: aconst_null
    //   1365: instanceof net/minecraft/world/entity/LivingEntity
    //   1368: ifeq -> 1632
    //   1371: aload #7
    //   1373: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1376: ldc_w 'PRESS_Z'
    //   1379: iconst_0
    //   1380: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1383: aload_0
    //   1384: aload #7
    //   1386: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   1389: ldc2_w 8.0
    //   1392: dcmpl
    //   1393: ifle -> 1558
    //   1396: aload #7
    //   1398: instanceof net/minecraft/world/entity/Mob
    //   1401: ifeq -> 1419
    //   1404: aload #7
    //   1406: checkcast net/minecraft/world/entity/Mob
    //   1409: astore #31
    //   1411: aload #31
    //   1413: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1416: goto -> 1420
    //   1419: aconst_null
    //   1420: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1423: ldc_w 'skill'
    //   1426: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1429: dconst_0
    //   1430: dcmpl
    //   1431: ifeq -> 1546
    //   1434: aload #7
    //   1436: instanceof net/minecraft/world/entity/Mob
    //   1439: ifeq -> 1457
    //   1442: aload #7
    //   1444: checkcast net/minecraft/world/entity/Mob
    //   1447: astore #32
    //   1449: aload #32
    //   1451: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1454: goto -> 1458
    //   1457: aconst_null
    //   1458: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1461: ldc_w 'skill'
    //   1464: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1467: dconst_0
    //   1468: dcmpl
    //   1469: ifeq -> 1508
    //   1472: aload #7
    //   1474: instanceof net/minecraft/world/entity/Mob
    //   1477: ifeq -> 1495
    //   1480: aload #7
    //   1482: checkcast net/minecraft/world/entity/Mob
    //   1485: astore #33
    //   1487: aload #33
    //   1489: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1492: goto -> 1496
    //   1495: aconst_null
    //   1496: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1499: ldc_w 'attack'
    //   1502: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1505: ifne -> 1546
    //   1508: aload #7
    //   1510: instanceof net/minecraft/world/entity/Mob
    //   1513: ifeq -> 1531
    //   1516: aload #7
    //   1518: checkcast net/minecraft/world/entity/Mob
    //   1521: astore #34
    //   1523: aload #34
    //   1525: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1528: goto -> 1532
    //   1531: aconst_null
    //   1532: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1535: ldc_w 'Damage'
    //   1538: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1541: dconst_0
    //   1542: dcmpl
    //   1543: ifne -> 1558
    //   1546: aload #7
    //   1548: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1551: ldc_w 'PRESS_Z'
    //   1554: iconst_1
    //   1555: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1558: aload #7
    //   1560: instanceof net/minecraft/world/entity/LivingEntity
    //   1563: ifeq -> 1602
    //   1566: aload #7
    //   1568: checkcast net/minecraft/world/entity/LivingEntity
    //   1571: astore #31
    //   1573: aload #31
    //   1575: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   1578: invokevirtual get : ()Ljava/lang/Object;
    //   1581: checkcast net/minecraft/world/effect/MobEffect
    //   1584: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1587: ifeq -> 1602
    //   1590: aload #7
    //   1592: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1595: ldc_w 'PRESS_Z'
    //   1598: iconst_0
    //   1599: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1602: aload #7
    //   1604: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1607: ldc_w 'cnt6'
    //   1610: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1613: ldc2_w 5.0
    //   1616: dcmpl
    //   1617: iflt -> 1632
    //   1620: aload #7
    //   1622: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1625: ldc_w 'PRESS_Z'
    //   1628: iconst_0
    //   1629: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1632: aload #7
    //   1634: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1637: ldc_w 'PRESS_Z'
    //   1640: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1643: ifeq -> 2219
    //   1646: aload #7
    //   1648: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1651: ldc 'cnt1'
    //   1653: aload #7
    //   1655: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1658: ldc 'cnt1'
    //   1660: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1663: ldc2_w 20.0
    //   1666: invokestatic min : (DD)D
    //   1669: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1672: iconst_0
    //   1673: istore #30
    //   1675: iload #30
    //   1677: iconst_2
    //   1678: if_icmpge -> 1830
    //   1681: aload #7
    //   1683: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1686: ldc_w 'cnt6'
    //   1689: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1692: ldc2_w 5.0
    //   1695: dcmpl
    //   1696: iflt -> 1763
    //   1699: aload_0
    //   1700: dconst_0
    //   1701: dconst_1
    //   1702: dconst_0
    //   1703: ldc2_w 2.0
    //   1706: dload #10
    //   1708: invokestatic random : ()D
    //   1711: ldc2_w 0.5
    //   1714: dsub
    //   1715: ldc2_w 2.0
    //   1718: dmul
    //   1719: dadd
    //   1720: dload #10
    //   1722: dload #12
    //   1724: invokestatic random : ()D
    //   1727: ldc2_w 0.5
    //   1730: dsub
    //   1731: ldc2_w 2.0
    //   1734: dmul
    //   1735: dadd
    //   1736: dload #12
    //   1738: dload #14
    //   1740: invokestatic random : ()D
    //   1743: ldc2_w 0.5
    //   1746: dsub
    //   1747: ldc2_w 2.0
    //   1750: dmul
    //   1751: dadd
    //   1752: dload #14
    //   1754: ldc_w 'minecraft:enchanted_hit'
    //   1757: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1760: goto -> 1824
    //   1763: aload_0
    //   1764: dconst_0
    //   1765: dconst_1
    //   1766: dconst_0
    //   1767: ldc2_w 2.0
    //   1770: dload #10
    //   1772: invokestatic random : ()D
    //   1775: ldc2_w 0.5
    //   1778: dsub
    //   1779: ldc2_w 2.0
    //   1782: dmul
    //   1783: dadd
    //   1784: dload #10
    //   1786: dload #12
    //   1788: invokestatic random : ()D
    //   1791: ldc2_w 0.5
    //   1794: dsub
    //   1795: ldc2_w 2.0
    //   1798: dmul
    //   1799: dadd
    //   1800: dload #12
    //   1802: dload #14
    //   1804: invokestatic random : ()D
    //   1807: ldc2_w 0.5
    //   1810: dsub
    //   1811: ldc2_w 2.0
    //   1814: dmul
    //   1815: dadd
    //   1816: dload #14
    //   1818: ldc_w 'minecraft:crit'
    //   1821: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1824: iinc #30, 1
    //   1827: goto -> 1675
    //   1830: aload #7
    //   1832: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1835: ldc_w 'cnt6'
    //   1838: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1841: ldc2_w 3.0
    //   1844: dcmpg
    //   1845: ifge -> 2046
    //   1848: aload #7
    //   1850: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1853: ldc_w 'cnt5'
    //   1856: aload #7
    //   1858: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1861: ldc_w 'cnt5'
    //   1864: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1867: dconst_1
    //   1868: dadd
    //   1869: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1872: aload #7
    //   1874: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1877: ldc_w 'cnt5'
    //   1880: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1883: ldc2_w 20.0
    //   1886: dcmpl
    //   1887: ifle -> 2219
    //   1890: aload #7
    //   1892: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1895: ldc_w 'cnt5'
    //   1898: dconst_0
    //   1899: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1902: aload #7
    //   1904: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1907: ldc_w 'cnt6'
    //   1910: aload #7
    //   1912: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1915: ldc_w 'cnt6'
    //   1918: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1921: dconst_1
    //   1922: dadd
    //   1923: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1926: aload #7
    //   1928: instanceof net/minecraft/world/entity/player/Player
    //   1931: ifeq -> 1991
    //   1934: aload #7
    //   1936: checkcast net/minecraft/world/entity/player/Player
    //   1939: astore #30
    //   1941: aload #30
    //   1943: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1946: invokevirtual m_5776_ : ()Z
    //   1949: ifne -> 1991
    //   1952: aload #30
    //   1954: aload #7
    //   1956: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1959: ldc_w 'cnt6'
    //   1962: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1965: invokestatic round : (D)J
    //   1968: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   1973: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1976: invokevirtual getString : ()Ljava/lang/String;
    //   1979: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   1984: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1987: iconst_0
    //   1988: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   1991: aload #7
    //   1993: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1996: aconst_null
    //   1997: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   2000: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   2003: dup
    //   2004: invokespecial <init> : ()V
    //   2007: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2010: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   2013: getfield PlayerCursePowerChange : D
    //   2016: ldc2_w 25.0
    //   2019: dsub
    //   2020: dstore #30
    //   2022: aload #7
    //   2024: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   2027: aconst_null
    //   2028: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   2031: dload #30
    //   2033: aload #7
    //   2035: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   2040: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   2043: goto -> 2219
    //   2046: aload #7
    //   2048: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2051: ldc_w 'cnt6'
    //   2054: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2057: ldc2_w 5.0
    //   2060: dcmpg
    //   2061: ifge -> 2219
    //   2064: aload #7
    //   2066: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2069: ldc_w 'cnt6'
    //   2072: ldc2_w 5.0
    //   2075: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2078: aload_0
    //   2079: instanceof net/minecraft/world/level/Level
    //   2082: ifeq -> 2116
    //   2085: aload_0
    //   2086: checkcast net/minecraft/world/level/Level
    //   2089: astore #30
    //   2091: aload #30
    //   2093: invokevirtual m_5776_ : ()Z
    //   2096: ifne -> 2116
    //   2099: aload #30
    //   2101: aconst_null
    //   2102: dload #10
    //   2104: dload #12
    //   2106: dload #14
    //   2108: fconst_0
    //   2109: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   2112: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   2115: pop
    //   2116: aload_0
    //   2117: instanceof net/minecraft/world/level/Level
    //   2120: ifeq -> 2219
    //   2123: aload_0
    //   2124: checkcast net/minecraft/world/level/Level
    //   2127: astore #30
    //   2129: aload #30
    //   2131: invokevirtual m_5776_ : ()Z
    //   2134: ifne -> 2181
    //   2137: aload #30
    //   2139: aconst_null
    //   2140: dload #10
    //   2142: dload #12
    //   2144: dload #14
    //   2146: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2149: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2152: new net/minecraft/resources/ResourceLocation
    //   2155: dup
    //   2156: ldc_w 'jujutsucraft:electric_shock'
    //   2159: invokespecial <init> : (Ljava/lang/String;)V
    //   2162: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2167: checkcast net/minecraft/sounds/SoundEvent
    //   2170: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2173: fconst_1
    //   2174: fconst_1
    //   2175: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2178: goto -> 2219
    //   2181: aload #30
    //   2183: dload #10
    //   2185: dload #12
    //   2187: dload #14
    //   2189: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2192: new net/minecraft/resources/ResourceLocation
    //   2195: dup
    //   2196: ldc_w 'jujutsucraft:electric_shock'
    //   2199: invokespecial <init> : (Ljava/lang/String;)V
    //   2202: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2207: checkcast net/minecraft/sounds/SoundEvent
    //   2210: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2213: fconst_1
    //   2214: fconst_1
    //   2215: iconst_0
    //   2216: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2219: aload #7
    //   2221: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2224: ldc 'cnt1'
    //   2226: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2229: ldc2_w 20.0
    //   2232: dcmpl
    //   2233: ifle -> 2248
    //   2236: aload #7
    //   2238: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2241: ldc_w 'skill'
    //   2244: dconst_0
    //   2245: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2248: aload_0
    //   2249: aload #7
    //   2251: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2254: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #34	-> 0
    //   #35	-> 5
    //   #36	-> 6
    //   #37	-> 9
    //   #38	-> 12
    //   #39	-> 15
    //   #40	-> 18
    //   #41	-> 21
    //   #42	-> 24
    //   #43	-> 27
    //   #44	-> 30
    //   #45	-> 33
    //   #46	-> 36
    //   #47	-> 39
    //   #48	-> 42
    //   #49	-> 64
    //   #50	-> 94
    //   #51	-> 123
    //   #52	-> 185
    //   #53	-> 214
    //   #55	-> 225
    //   #56	-> 247
    //   #57	-> 269
    //   #58	-> 291
    //   #59	-> 305
    //   #60	-> 316
    //   #61	-> 344
    //   #62	-> 381
    //   #63	-> 409
    //   #64	-> 424
    //   #65	-> 435
    //   #66	-> 461
    //   #67	-> 483
    //   #68	-> 498
    //   #69	-> 507
    //   #70	-> 557
    //   #71	-> 570
    //   #72	-> 602
    //   #73	-> 607
    //   #74	-> 626
    //   #76	-> 633
    //   #77	-> 637
    //   #78	-> 647
    //   #79	-> 657
    //   #80	-> 667
    //   #81	-> 677
    //   #82	-> 687
    //   #83	-> 697
    //   #84	-> 712
    //   #85	-> 722
    //   #88	-> 732
    //   #89	-> 761
    //   #90	-> 774
    //   #91	-> 789
    //   #92	-> 797
    //   #95	-> 805
    //   #96	-> 818
    //   #97	-> 826
    //   #99	-> 868
    //   #103	-> 904
    //   #104	-> 930
    //   #105	-> 967
    //   #106	-> 993
    //   #107	-> 1013
    //   #108	-> 1021
    //   #109	-> 1047
    //   #111	-> 1069
    //   #113	-> 1072
    //   #114	-> 1087
    //   #115	-> 1119
    //   #116	-> 1150
    //   #117	-> 1158
    //   #118	-> 1184
    //   #119	-> 1187
    //   #120	-> 1223
    //   #122	-> 1259
    //   #123	-> 1263
    //   #124	-> 1274
    //   #125	-> 1289
    //   #127	-> 1313
    //   #130	-> 1316
    //   #132	-> 1319
    //   #133	-> 1341
    //   #134	-> 1371
    //   #135	-> 1383
    //   #136	-> 1396
    //   #137	-> 1434
    //   #138	-> 1472
    //   #139	-> 1508
    //   #140	-> 1546
    //   #143	-> 1558
    //   #144	-> 1590
    //   #146	-> 1602
    //   #147	-> 1620
    //   #150	-> 1632
    //   #151	-> 1646
    //   #152	-> 1672
    //   #153	-> 1681
    //   #154	-> 1699
    //   #156	-> 1763
    //   #152	-> 1824
    //   #159	-> 1830
    //   #160	-> 1848
    //   #161	-> 1872
    //   #162	-> 1890
    //   #163	-> 1902
    //   #164	-> 1926
    //   #165	-> 1952
    //   #167	-> 1991
    //   #168	-> 2022
    //   #172	-> 2043
    //   #175	-> 2046
    //   #176	-> 2064
    //   #177	-> 2078
    //   #178	-> 2099
    //   #179	-> 2116
    //   #180	-> 2129
    //   #181	-> 2137
    //   #183	-> 2181
    //   #190	-> 2219
    //   #191	-> 2236
    //   #193	-> 2248
    //   #194	-> 2254
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   79	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   109	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   138	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   165	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   200	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   450	33	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   498	9	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   524	25	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   712	20	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   637	95	32	_ent	Lnet/minecraft/world/entity/Entity;
    //   747	27	32	_livingEntity38	Lnet/minecraft/world/entity/LivingEntity;
    //   789	8	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   602	203	31	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   570	235	30	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   818	86	30	_level	Lnet/minecraft/world/level/Level;
    //   919	48	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   982	31	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1036	33	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1289	24	35	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   1263	50	34	_ent	Lnet/minecraft/world/entity/Entity;
    //   1150	166	33	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1087	232	30	_center	Lnet/minecraft/world/phys/Vec3;
    //   1119	200	31	_entfound	Ljava/util/List;
    //   1356	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1411	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1449	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1487	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1523	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1573	29	31	_livEnt73	Lnet/minecraft/world/entity/LivingEntity;
    //   1675	155	30	index0	I
    //   1941	50	30	_player	Lnet/minecraft/world/entity/player/Player;
    //   2022	21	30	_setval	D
    //   2091	25	30	_level	Lnet/minecraft/world/level/Level;
    //   2129	90	30	_level	Lnet/minecraft/world/level/Level;
    //   0	2255	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2255	1	x	D
    //   0	2255	3	y	D
    //   0	2255	5	z	D
    //   0	2255	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2246	8	rotate	Z
    //   12	2243	9	logic_a	Z
    //   15	2240	10	x_pos	D
    //   18	2237	12	y_pos	D
    //   21	2234	14	z_pos	D
    //   24	2231	16	HP	D
    //   27	2228	18	yaw	D
    //   30	2225	20	pitch	D
    //   33	2222	22	y_power	D
    //   36	2219	24	z_power	D
    //   39	2216	26	x_power	D
    //   42	2213	28	range	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1119	200	31	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueRedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */