package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillRozetsuShikigami2Procedure {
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
    //   249: ifeq -> 895
    //   252: aload_0
    //   253: checkcast net/minecraft/server/level/ServerLevel
    //   256: astore #27
    //   258: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ROZETSU_SHIKIGAMI_VESSEL : Lnet/minecraftforge/registries/RegistryObject;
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
    //   292: ifnull -> 895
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
    //   428: aload #28
    //   430: instanceof net/minecraft/world/entity/LivingEntity
    //   433: ifeq -> 606
    //   436: aload #28
    //   438: checkcast net/minecraft/world/entity/LivingEntity
    //   441: astore #29
    //   443: aload #29
    //   445: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   448: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   451: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   454: ifeq -> 606
    //   457: aload #29
    //   459: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   462: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   465: aload #28
    //   467: instanceof net/minecraft/world/entity/LivingEntity
    //   470: ifeq -> 508
    //   473: aload #28
    //   475: checkcast net/minecraft/world/entity/LivingEntity
    //   478: astore #30
    //   480: aload #30
    //   482: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   485: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   488: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   491: ifeq -> 508
    //   494: aload #30
    //   496: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   499: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   502: invokevirtual m_22115_ : ()D
    //   505: goto -> 509
    //   508: dconst_0
    //   509: aload #7
    //   511: instanceof net/minecraft/world/entity/LivingEntity
    //   514: ifeq -> 552
    //   517: aload #7
    //   519: checkcast net/minecraft/world/entity/LivingEntity
    //   522: astore #31
    //   524: aload #31
    //   526: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   529: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   532: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   535: ifeq -> 552
    //   538: aload #31
    //   540: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   543: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   546: invokevirtual m_22115_ : ()D
    //   549: goto -> 553
    //   552: dconst_0
    //   553: aload #7
    //   555: instanceof net/minecraft/world/entity/LivingEntity
    //   558: ifeq -> 593
    //   561: aload #7
    //   563: checkcast net/minecraft/world/entity/LivingEntity
    //   566: astore #32
    //   568: aload #32
    //   570: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   573: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   576: ifeq -> 593
    //   579: aload #32
    //   581: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   584: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   587: invokevirtual m_19564_ : ()I
    //   590: goto -> 594
    //   593: iconst_0
    //   594: iconst_3
    //   595: imul
    //   596: i2d
    //   597: dadd
    //   598: ldc2_w 0.5
    //   601: dmul
    //   602: dadd
    //   603: invokevirtual m_22100_ : (D)V
    //   606: aload #28
    //   608: instanceof net/minecraft/world/entity/LivingEntity
    //   611: ifeq -> 697
    //   614: aload #28
    //   616: checkcast net/minecraft/world/entity/LivingEntity
    //   619: astore #29
    //   621: aload #29
    //   623: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   626: invokevirtual m_5776_ : ()Z
    //   629: ifne -> 697
    //   632: aload #29
    //   634: new net/minecraft/world/effect/MobEffectInstance
    //   637: dup
    //   638: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   641: ldc 2147483647
    //   643: aload #7
    //   645: instanceof net/minecraft/world/entity/LivingEntity
    //   648: ifeq -> 683
    //   651: aload #7
    //   653: checkcast net/minecraft/world/entity/LivingEntity
    //   656: astore #30
    //   658: aload #30
    //   660: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   663: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   666: ifeq -> 683
    //   669: aload #30
    //   671: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   674: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   677: invokevirtual m_19564_ : ()I
    //   680: goto -> 684
    //   683: iconst_0
    //   684: iconst_0
    //   685: invokestatic max : (II)I
    //   688: iconst_0
    //   689: iconst_0
    //   690: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   693: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   696: pop
    //   697: aload #28
    //   699: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   702: ldc 'friend_num'
    //   704: aload #7
    //   706: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   709: ldc 'friend_num'
    //   711: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   714: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   717: aload #28
    //   719: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   722: ldc 'friend_num_worker'
    //   724: aload #7
    //   726: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   729: ldc 'friend_num'
    //   731: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   734: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   737: aload #28
    //   739: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   742: ldc_w 'Player'
    //   745: aload #7
    //   747: instanceof net/minecraft/world/entity/player/Player
    //   750: ifne -> 767
    //   753: aload #7
    //   755: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   758: ldc_w 'Player'
    //   761: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   764: ifeq -> 771
    //   767: iconst_1
    //   768: goto -> 772
    //   771: iconst_0
    //   772: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   775: aload #28
    //   777: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   780: ldc_w 'JujutsuSorcerer'
    //   783: aload #7
    //   785: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   788: ldc_w 'JujutsuSorcerer'
    //   791: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   794: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   797: aload #28
    //   799: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   802: ldc_w 'CurseUser'
    //   805: aload #7
    //   807: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   810: ldc_w 'CurseUser'
    //   813: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   816: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   819: aload #28
    //   821: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   824: ldc_w 'CursedSpirit'
    //   827: iconst_1
    //   828: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   831: aload #28
    //   833: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   836: ldc_w 'Shikigami'
    //   839: iconst_1
    //   840: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   843: aload #7
    //   845: instanceof net/minecraft/world/entity/player/Player
    //   848: ifeq -> 887
    //   851: aload #28
    //   853: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   856: ldc_w 'BaseCursePower'
    //   859: aload #7
    //   861: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   864: aconst_null
    //   865: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   868: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   871: dup
    //   872: invokespecial <init> : ()V
    //   875: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   878: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   881: getfield PlayerSelectCurseTechniqueCost : D
    //   884: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   887: aload #27
    //   889: aload #28
    //   891: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   894: pop
    //   895: aload_0
    //   896: instanceof net/minecraft/server/level/ServerLevel
    //   899: ifeq -> 935
    //   902: aload_0
    //   903: checkcast net/minecraft/server/level/ServerLevel
    //   906: astore #27
    //   908: aload #27
    //   910: getstatic net/minecraft/core/particles/ParticleTypes.f_123771_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   913: dload #11
    //   915: dload #15
    //   917: dload #17
    //   919: bipush #15
    //   921: ldc2_w 0.2
    //   924: ldc2_w 0.2
    //   927: ldc2_w 0.2
    //   930: dconst_0
    //   931: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   934: pop
    //   935: aload_0
    //   936: instanceof net/minecraft/server/level/ServerLevel
    //   939: ifeq -> 977
    //   942: aload_0
    //   943: checkcast net/minecraft/server/level/ServerLevel
    //   946: astore #27
    //   948: aload #27
    //   950: getstatic net/minecraft/core/particles/ParticleTypes.f_123771_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   953: dload #11
    //   955: dload #15
    //   957: dload #17
    //   959: bipush #15
    //   961: ldc2_w 0.2
    //   964: ldc2_w 0.2
    //   967: ldc2_w 0.2
    //   970: ldc2_w 0.25
    //   973: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   976: pop
    //   977: aload_0
    //   978: instanceof net/minecraft/world/level/Level
    //   981: ifeq -> 1080
    //   984: aload_0
    //   985: checkcast net/minecraft/world/level/Level
    //   988: astore #27
    //   990: aload #27
    //   992: invokevirtual m_5776_ : ()Z
    //   995: ifne -> 1042
    //   998: aload #27
    //   1000: aconst_null
    //   1001: dload_1
    //   1002: dload_3
    //   1003: dload #5
    //   1005: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1008: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1011: new net/minecraft/resources/ResourceLocation
    //   1014: dup
    //   1015: ldc_w 'entity.ender_dragon.flap'
    //   1018: invokespecial <init> : (Ljava/lang/String;)V
    //   1021: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1026: checkcast net/minecraft/sounds/SoundEvent
    //   1029: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1032: fconst_1
    //   1033: ldc_w 0.5
    //   1036: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1039: goto -> 1080
    //   1042: aload #27
    //   1044: dload_1
    //   1045: dload_3
    //   1046: dload #5
    //   1048: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1051: new net/minecraft/resources/ResourceLocation
    //   1054: dup
    //   1055: ldc_w 'entity.ender_dragon.flap'
    //   1058: invokespecial <init> : (Ljava/lang/String;)V
    //   1061: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1066: checkcast net/minecraft/sounds/SoundEvent
    //   1069: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1072: fconst_1
    //   1073: ldc_w 0.5
    //   1076: iconst_0
    //   1077: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1080: aload #7
    //   1082: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1085: ldc_w 'skill'
    //   1088: dconst_0
    //   1089: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1092: return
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
    //   #69	-> 457
    //   #70	-> 465
    //   #71	-> 509
    //   #72	-> 553
    //   #70	-> 603
    //   #73	-> 606
    //   #74	-> 632
    //   #75	-> 643
    //   #74	-> 693
    //   #76	-> 697
    //   #77	-> 717
    //   #78	-> 737
    //   #79	-> 775
    //   #80	-> 797
    //   #81	-> 819
    //   #82	-> 831
    //   #83	-> 843
    //   #84	-> 851
    //   #85	-> 865
    //   #84	-> 884
    //   #87	-> 887
    //   #90	-> 895
    //   #91	-> 908
    //   #92	-> 935
    //   #93	-> 948
    //   #94	-> 977
    //   #95	-> 990
    //   #96	-> 998
    //   #98	-> 1042
    //   #101	-> 1080
    //   #102	-> 1092
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   73	9	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   393	20	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   318	95	29	_ent	Lnet/minecraft/world/entity/Entity;
    //   480	28	30	_livingEntity24	Lnet/minecraft/world/entity/LivingEntity;
    //   524	28	31	_livingEntity25	Lnet/minecraft/world/entity/LivingEntity;
    //   568	25	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   443	163	29	_livingEntity28	Lnet/minecraft/world/entity/LivingEntity;
    //   658	25	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   621	76	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   290	605	28	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   258	637	27	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   908	27	27	_level	Lnet/minecraft/server/level/ServerLevel;
    //   948	29	27	_level	Lnet/minecraft/server/level/ServerLevel;
    //   990	90	27	_level	Lnet/minecraft/world/level/Level;
    //   0	1093	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1093	1	x	D
    //   0	1093	3	y	D
    //   0	1093	5	z	D
    //   0	1093	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1084	8	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	1081	9	mode	D
    //   15	1078	11	x_pos	D
    //   18	1075	13	pitch	D
    //   21	1072	15	y_pos	D
    //   24	1069	17	z_pos	D
    //   27	1066	19	yaw	D
    //   30	1063	21	distance	D
    //   33	1060	23	CNT6	D
    //   36	1057	25	dis	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillRozetsuShikigami2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */