package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillRozetsuShikigami3Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: aconst_null
    //   7: astore #8
    //   9: dconst_0
    //   10: dstore #9
    //   12: dconst_0
    //   13: dstore #11
    //   15: dconst_0
    //   16: dstore #13
    //   18: dconst_0
    //   19: dstore #15
    //   21: dconst_0
    //   22: dstore #17
    //   24: dconst_0
    //   25: dstore #19
    //   27: dconst_0
    //   28: dstore #21
    //   30: dconst_0
    //   31: dstore #23
    //   33: dconst_0
    //   34: dstore #25
    //   36: aload #7
    //   38: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   41: ldc 'cnt1'
    //   43: aload #7
    //   45: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   48: ldc 'cnt1'
    //   50: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   53: dconst_1
    //   54: dadd
    //   55: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   58: aload #7
    //   60: instanceof net/minecraft/world/entity/LivingEntity
    //   63: ifeq -> 82
    //   66: aload #7
    //   68: checkcast net/minecraft/world/entity/LivingEntity
    //   71: astore #27
    //   73: aload #27
    //   75: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   78: iconst_1
    //   79: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   82: aload #7
    //   84: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   87: ldc 'friend_num'
    //   89: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   92: dconst_0
    //   93: dcmpl
    //   94: ifne -> 110
    //   97: aload #7
    //   99: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   102: ldc 'friend_num'
    //   104: invokestatic random : ()D
    //   107: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   110: aload #7
    //   112: invokevirtual m_146908_ : ()F
    //   115: f2d
    //   116: dstore #19
    //   118: aload #7
    //   120: invokevirtual m_146909_ : ()F
    //   123: f2d
    //   124: dstore #13
    //   126: fconst_1
    //   127: aload #7
    //   129: invokevirtual m_20205_ : ()F
    //   132: fadd
    //   133: f2d
    //   134: dstore #21
    //   136: aload #7
    //   138: invokevirtual m_20185_ : ()D
    //   141: aload #7
    //   143: invokevirtual m_146908_ : ()F
    //   146: ldc 90.0
    //   148: fadd
    //   149: f2d
    //   150: invokestatic toRadians : (D)D
    //   153: invokestatic cos : (D)D
    //   156: aload #7
    //   158: invokevirtual m_146909_ : ()F
    //   161: f2d
    //   162: invokestatic toRadians : (D)D
    //   165: invokestatic cos : (D)D
    //   168: dmul
    //   169: dload #21
    //   171: dmul
    //   172: dadd
    //   173: dstore #11
    //   175: aload #7
    //   177: invokevirtual m_20186_ : ()D
    //   180: aload #7
    //   182: invokevirtual m_20206_ : ()F
    //   185: f2d
    //   186: ldc2_w 0.75
    //   189: dmul
    //   190: dadd
    //   191: dload #13
    //   193: invokestatic sin : (D)D
    //   196: ldc2_w -1.0
    //   199: dmul
    //   200: dload #21
    //   202: dmul
    //   203: dadd
    //   204: dstore #15
    //   206: aload #7
    //   208: invokevirtual m_20189_ : ()D
    //   211: aload #7
    //   213: invokevirtual m_146908_ : ()F
    //   216: ldc 90.0
    //   218: fadd
    //   219: f2d
    //   220: invokestatic toRadians : (D)D
    //   223: invokestatic sin : (D)D
    //   226: aload #7
    //   228: invokevirtual m_146909_ : ()F
    //   231: f2d
    //   232: invokestatic toRadians : (D)D
    //   235: invokestatic cos : (D)D
    //   238: dmul
    //   239: dload #21
    //   241: dmul
    //   242: dadd
    //   243: dstore #17
    //   245: aload_0
    //   246: instanceof net/minecraft/server/level/ServerLevel
    //   249: ifeq -> 911
    //   252: aload_0
    //   253: checkcast net/minecraft/server/level/ServerLevel
    //   256: astore #27
    //   258: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ROZETSU_SHIKIGAMI_VESSEL_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   261: invokevirtual get : ()Ljava/lang/Object;
    //   264: checkcast net/minecraft/world/entity/EntityType
    //   267: aload #27
    //   269: aconst_null
    //   270: aconst_null
    //   271: dload #11
    //   273: dload #15
    //   275: dload #17
    //   277: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   280: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   283: iconst_0
    //   284: iconst_0
    //   285: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   288: astore #28
    //   290: aload #28
    //   292: ifnull -> 911
    //   295: aload #28
    //   297: aload_0
    //   298: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   303: invokeinterface m_188501_ : ()F
    //   308: ldc 360.0
    //   310: fmul
    //   311: invokevirtual m_146922_ : (F)V
    //   314: aload #28
    //   316: astore #29
    //   318: aload #29
    //   320: aload #7
    //   322: invokevirtual m_146908_ : ()F
    //   325: invokevirtual m_146922_ : (F)V
    //   328: aload #29
    //   330: aload #7
    //   332: invokevirtual m_146909_ : ()F
    //   335: invokevirtual m_146926_ : (F)V
    //   338: aload #29
    //   340: aload #29
    //   342: invokevirtual m_146908_ : ()F
    //   345: invokevirtual m_5618_ : (F)V
    //   348: aload #29
    //   350: aload #29
    //   352: invokevirtual m_146908_ : ()F
    //   355: invokevirtual m_5616_ : (F)V
    //   358: aload #29
    //   360: aload #29
    //   362: invokevirtual m_146908_ : ()F
    //   365: putfield f_19859_ : F
    //   368: aload #29
    //   370: aload #29
    //   372: invokevirtual m_146909_ : ()F
    //   375: putfield f_19860_ : F
    //   378: aload #29
    //   380: instanceof net/minecraft/world/entity/LivingEntity
    //   383: ifeq -> 413
    //   386: aload #29
    //   388: checkcast net/minecraft/world/entity/LivingEntity
    //   391: astore #30
    //   393: aload #30
    //   395: aload #30
    //   397: invokevirtual m_146908_ : ()F
    //   400: putfield f_20884_ : F
    //   403: aload #30
    //   405: aload #30
    //   407: invokevirtual m_146908_ : ()F
    //   410: putfield f_20886_ : F
    //   413: aload #28
    //   415: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   418: ldc 'OWNER_UUID'
    //   420: aload #7
    //   422: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   425: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   428: aload #7
    //   430: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   433: ldc 'SHIKIGAMI_ROZETSU_UUID'
    //   435: aload #28
    //   437: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   440: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   443: aload #28
    //   445: instanceof net/minecraft/world/entity/LivingEntity
    //   448: ifeq -> 621
    //   451: aload #28
    //   453: checkcast net/minecraft/world/entity/LivingEntity
    //   456: astore #29
    //   458: aload #29
    //   460: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   463: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   466: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   469: ifeq -> 621
    //   472: aload #29
    //   474: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   477: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   480: aload #28
    //   482: instanceof net/minecraft/world/entity/LivingEntity
    //   485: ifeq -> 523
    //   488: aload #28
    //   490: checkcast net/minecraft/world/entity/LivingEntity
    //   493: astore #30
    //   495: aload #30
    //   497: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   500: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   503: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   506: ifeq -> 523
    //   509: aload #30
    //   511: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   514: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   517: invokevirtual m_22115_ : ()D
    //   520: goto -> 524
    //   523: dconst_0
    //   524: aload #7
    //   526: instanceof net/minecraft/world/entity/LivingEntity
    //   529: ifeq -> 567
    //   532: aload #7
    //   534: checkcast net/minecraft/world/entity/LivingEntity
    //   537: astore #31
    //   539: aload #31
    //   541: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   544: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   547: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   550: ifeq -> 567
    //   553: aload #31
    //   555: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   558: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   561: invokevirtual m_22115_ : ()D
    //   564: goto -> 568
    //   567: dconst_0
    //   568: aload #7
    //   570: instanceof net/minecraft/world/entity/LivingEntity
    //   573: ifeq -> 608
    //   576: aload #7
    //   578: checkcast net/minecraft/world/entity/LivingEntity
    //   581: astore #32
    //   583: aload #32
    //   585: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   588: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   591: ifeq -> 608
    //   594: aload #32
    //   596: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   599: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   602: invokevirtual m_19564_ : ()I
    //   605: goto -> 609
    //   608: iconst_0
    //   609: iconst_3
    //   610: imul
    //   611: i2d
    //   612: dadd
    //   613: ldc2_w 0.5
    //   616: dmul
    //   617: dadd
    //   618: invokevirtual m_22100_ : (D)V
    //   621: aload #28
    //   623: instanceof net/minecraft/world/entity/LivingEntity
    //   626: ifeq -> 712
    //   629: aload #28
    //   631: checkcast net/minecraft/world/entity/LivingEntity
    //   634: astore #29
    //   636: aload #29
    //   638: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   641: invokevirtual m_5776_ : ()Z
    //   644: ifne -> 712
    //   647: aload #29
    //   649: new net/minecraft/world/effect/MobEffectInstance
    //   652: dup
    //   653: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   656: ldc 2147483647
    //   658: aload #7
    //   660: instanceof net/minecraft/world/entity/LivingEntity
    //   663: ifeq -> 698
    //   666: aload #7
    //   668: checkcast net/minecraft/world/entity/LivingEntity
    //   671: astore #30
    //   673: aload #30
    //   675: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   678: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   681: ifeq -> 698
    //   684: aload #30
    //   686: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   689: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   692: invokevirtual m_19564_ : ()I
    //   695: goto -> 699
    //   698: iconst_0
    //   699: iconst_0
    //   700: invokestatic max : (II)I
    //   703: iconst_0
    //   704: iconst_0
    //   705: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   708: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   711: pop
    //   712: aload #28
    //   714: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   717: ldc 'friend_num'
    //   719: aload #7
    //   721: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   724: ldc 'friend_num'
    //   726: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   729: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   732: aload #28
    //   734: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   737: ldc_w 'friend_num_worker'
    //   740: aload #7
    //   742: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   745: ldc 'friend_num'
    //   747: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   750: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   753: aload #28
    //   755: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   758: ldc_w 'Player'
    //   761: aload #7
    //   763: instanceof net/minecraft/world/entity/player/Player
    //   766: ifne -> 783
    //   769: aload #7
    //   771: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   774: ldc_w 'Player'
    //   777: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   780: ifeq -> 787
    //   783: iconst_1
    //   784: goto -> 788
    //   787: iconst_0
    //   788: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   791: aload #28
    //   793: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   796: ldc_w 'JujutsuSorcerer'
    //   799: aload #7
    //   801: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   804: ldc_w 'JujutsuSorcerer'
    //   807: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   810: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   813: aload #28
    //   815: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   818: ldc_w 'CurseUser'
    //   821: aload #7
    //   823: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   826: ldc_w 'CurseUser'
    //   829: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   832: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   835: aload #28
    //   837: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   840: ldc_w 'CursedSpirit'
    //   843: iconst_1
    //   844: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   847: aload #28
    //   849: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   852: ldc_w 'Shikigami'
    //   855: iconst_1
    //   856: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   859: aload #7
    //   861: instanceof net/minecraft/world/entity/player/Player
    //   864: ifeq -> 903
    //   867: aload #28
    //   869: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   872: ldc_w 'BaseCursePower'
    //   875: aload #7
    //   877: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   880: aconst_null
    //   881: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   884: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   887: dup
    //   888: invokespecial <init> : ()V
    //   891: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   894: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   897: getfield PlayerSelectCurseTechniqueCost : D
    //   900: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   903: aload #27
    //   905: aload #28
    //   907: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   910: pop
    //   911: aload_0
    //   912: instanceof net/minecraft/server/level/ServerLevel
    //   915: ifeq -> 951
    //   918: aload_0
    //   919: checkcast net/minecraft/server/level/ServerLevel
    //   922: astore #27
    //   924: aload #27
    //   926: getstatic net/minecraft/core/particles/ParticleTypes.f_123771_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   929: dload #11
    //   931: dload #15
    //   933: dload #17
    //   935: bipush #15
    //   937: ldc2_w 0.2
    //   940: ldc2_w 0.2
    //   943: ldc2_w 0.2
    //   946: dconst_0
    //   947: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   950: pop
    //   951: aload_0
    //   952: instanceof net/minecraft/server/level/ServerLevel
    //   955: ifeq -> 993
    //   958: aload_0
    //   959: checkcast net/minecraft/server/level/ServerLevel
    //   962: astore #27
    //   964: aload #27
    //   966: getstatic net/minecraft/core/particles/ParticleTypes.f_123771_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   969: dload #11
    //   971: dload #15
    //   973: dload #17
    //   975: bipush #15
    //   977: ldc2_w 0.2
    //   980: ldc2_w 0.2
    //   983: ldc2_w 0.2
    //   986: ldc2_w 0.25
    //   989: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   992: pop
    //   993: aload_0
    //   994: instanceof net/minecraft/world/level/Level
    //   997: ifeq -> 1096
    //   1000: aload_0
    //   1001: checkcast net/minecraft/world/level/Level
    //   1004: astore #27
    //   1006: aload #27
    //   1008: invokevirtual m_5776_ : ()Z
    //   1011: ifne -> 1058
    //   1014: aload #27
    //   1016: aconst_null
    //   1017: dload_1
    //   1018: dload_3
    //   1019: dload #5
    //   1021: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1024: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1027: new net/minecraft/resources/ResourceLocation
    //   1030: dup
    //   1031: ldc_w 'entity.ender_dragon.flap'
    //   1034: invokespecial <init> : (Ljava/lang/String;)V
    //   1037: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1042: checkcast net/minecraft/sounds/SoundEvent
    //   1045: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1048: fconst_1
    //   1049: ldc_w 0.5
    //   1052: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1055: goto -> 1096
    //   1058: aload #27
    //   1060: dload_1
    //   1061: dload_3
    //   1062: dload #5
    //   1064: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1067: new net/minecraft/resources/ResourceLocation
    //   1070: dup
    //   1071: ldc_w 'entity.ender_dragon.flap'
    //   1074: invokespecial <init> : (Ljava/lang/String;)V
    //   1077: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1082: checkcast net/minecraft/sounds/SoundEvent
    //   1085: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1088: fconst_1
    //   1089: ldc_w 0.5
    //   1092: iconst_0
    //   1093: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1096: aload #7
    //   1098: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1101: ldc_w 'skill'
    //   1104: dconst_0
    //   1105: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1108: iconst_1
    //   1109: istore #27
    //   1111: aload #7
    //   1113: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1116: aconst_null
    //   1117: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1120: iload #27
    //   1122: aload #7
    //   1124: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1129: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1132: aload_0
    //   1133: dload_1
    //   1134: dload_3
    //   1135: dload #5
    //   1137: aload #7
    //   1139: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1142: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #26	-> 0
    //   #27	-> 5
    //   #28	-> 6
    //   #29	-> 9
    //   #30	-> 12
    //   #31	-> 15
    //   #32	-> 18
    //   #33	-> 21
    //   #34	-> 24
    //   #35	-> 27
    //   #36	-> 30
    //   #37	-> 33
    //   #38	-> 36
    //   #39	-> 58
    //   #40	-> 73
    //   #41	-> 82
    //   #42	-> 97
    //   #44	-> 110
    //   #45	-> 118
    //   #46	-> 126
    //   #47	-> 136
    //   #48	-> 175
    //   #49	-> 206
    //   #50	-> 245
    //   #51	-> 258
    //   #52	-> 290
    //   #53	-> 295
    //   #55	-> 314
    //   #56	-> 318
    //   #57	-> 328
    //   #58	-> 338
    //   #59	-> 348
    //   #60	-> 358
    //   #61	-> 368
    //   #62	-> 378
    //   #63	-> 393
    //   #64	-> 403
    //   #67	-> 413
    //   #68	-> 428
    //   #69	-> 443
    //   #70	-> 472
    //   #71	-> 480
    //   #72	-> 524
    //   #73	-> 568
    //   #71	-> 618
    //   #74	-> 621
    //   #75	-> 647
    //   #76	-> 658
    //   #75	-> 708
    //   #77	-> 712
    //   #78	-> 732
    //   #79	-> 753
    //   #80	-> 791
    //   #81	-> 813
    //   #82	-> 835
    //   #83	-> 847
    //   #84	-> 859
    //   #85	-> 867
    //   #86	-> 881
    //   #85	-> 900
    //   #88	-> 903
    //   #91	-> 911
    //   #92	-> 924
    //   #93	-> 951
    //   #94	-> 964
    //   #95	-> 993
    //   #96	-> 1006
    //   #97	-> 1014
    //   #99	-> 1058
    //   #102	-> 1096
    //   #104	-> 1108
    //   #105	-> 1111
    //   #110	-> 1132
    //   #111	-> 1142
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   73	9	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   393	20	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   318	95	29	_ent	Lnet/minecraft/world/entity/Entity;
    //   495	28	30	_livingEntity27	Lnet/minecraft/world/entity/LivingEntity;
    //   539	28	31	_livingEntity28	Lnet/minecraft/world/entity/LivingEntity;
    //   583	25	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   458	163	29	_livingEntity31	Lnet/minecraft/world/entity/LivingEntity;
    //   673	25	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   636	76	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   290	621	28	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   258	653	27	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   924	27	27	_level	Lnet/minecraft/server/level/ServerLevel;
    //   964	29	27	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1006	90	27	_level	Lnet/minecraft/world/level/Level;
    //   1111	21	27	_setval	Z
    //   0	1143	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1143	1	x	D
    //   0	1143	3	y	D
    //   0	1143	5	z	D
    //   0	1143	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1134	8	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	1131	9	mode	D
    //   15	1128	11	x_pos	D
    //   18	1125	13	pitch	D
    //   21	1122	15	y_pos	D
    //   24	1119	17	z_pos	D
    //   27	1116	19	yaw	D
    //   30	1113	21	distance	D
    //   33	1110	23	CNT6	D
    //   36	1107	25	dis	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillRozetsuShikigami3Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */