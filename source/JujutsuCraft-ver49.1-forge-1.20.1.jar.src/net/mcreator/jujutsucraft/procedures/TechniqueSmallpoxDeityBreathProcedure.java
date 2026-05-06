package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueSmallpoxDeityBreathProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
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
    //   36: dconst_0
    //   37: dstore #27
    //   39: dconst_0
    //   40: dstore #29
    //   42: dconst_0
    //   43: dstore #31
    //   45: dconst_0
    //   46: dstore #33
    //   48: dconst_0
    //   49: dstore #35
    //   51: dconst_0
    //   52: dstore #37
    //   54: dconst_0
    //   55: dstore #39
    //   57: dconst_0
    //   58: dstore #41
    //   60: dconst_0
    //   61: dstore #43
    //   63: dconst_0
    //   64: dstore #45
    //   66: dconst_0
    //   67: dstore #47
    //   69: dconst_1
    //   70: aload #7
    //   72: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   75: ldc 'cnt6'
    //   77: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   80: ldc2_w 0.1
    //   83: dmul
    //   84: dadd
    //   85: dstore #27
    //   87: aload #7
    //   89: invokevirtual m_146908_ : ()F
    //   92: ldc 90.0
    //   94: fadd
    //   95: f2d
    //   96: invokestatic toRadians : (D)D
    //   99: dstore #33
    //   101: aload #7
    //   103: invokevirtual m_146909_ : ()F
    //   106: f2d
    //   107: invokestatic toRadians : (D)D
    //   110: dstore #31
    //   112: fconst_1
    //   113: aload #7
    //   115: invokevirtual m_20205_ : ()F
    //   118: fadd
    //   119: f2d
    //   120: dstore #29
    //   122: aload #7
    //   124: invokevirtual m_20185_ : ()D
    //   127: dload #33
    //   129: invokestatic cos : (D)D
    //   132: dload #31
    //   134: invokestatic cos : (D)D
    //   137: dmul
    //   138: dload #29
    //   140: dmul
    //   141: dadd
    //   142: dstore #9
    //   144: aload #7
    //   146: invokevirtual m_20186_ : ()D
    //   149: aload #7
    //   151: invokevirtual m_20206_ : ()F
    //   154: f2d
    //   155: ldc2_w 0.75
    //   158: dmul
    //   159: dadd
    //   160: dload #31
    //   162: invokestatic sin : (D)D
    //   165: ldc2_w -1.0
    //   168: dmul
    //   169: dload #29
    //   171: dmul
    //   172: dadd
    //   173: dstore #11
    //   175: aload #7
    //   177: invokevirtual m_20189_ : ()D
    //   180: dload #33
    //   182: invokestatic sin : (D)D
    //   185: dload #31
    //   187: invokestatic cos : (D)D
    //   190: dmul
    //   191: dload #29
    //   193: dmul
    //   194: dadd
    //   195: dstore #13
    //   197: aload #7
    //   199: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   202: dstore #35
    //   204: aload #7
    //   206: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   209: ldc 'cnt2'
    //   211: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   214: ldc2_w 10.0
    //   217: dcmpg
    //   218: ifge -> 1063
    //   221: aload #7
    //   223: instanceof net/minecraft/world/entity/LivingEntity
    //   226: ifeq -> 276
    //   229: aload #7
    //   231: checkcast net/minecraft/world/entity/LivingEntity
    //   234: astore #49
    //   236: aload #49
    //   238: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   241: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   244: invokevirtual get : ()Ljava/lang/Object;
    //   247: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   250: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   253: ifeq -> 276
    //   256: aload #49
    //   258: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   261: invokevirtual get : ()Ljava/lang/Object;
    //   264: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   267: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   270: ldc2_w -19.0
    //   273: invokevirtual m_22100_ : (D)V
    //   276: aload #7
    //   278: instanceof net/minecraft/world/entity/LivingEntity
    //   281: ifeq -> 329
    //   284: aload #7
    //   286: checkcast net/minecraft/world/entity/LivingEntity
    //   289: astore #49
    //   291: aload #49
    //   293: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   296: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   299: invokevirtual get : ()Ljava/lang/Object;
    //   302: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   305: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   308: ifeq -> 329
    //   311: aload #49
    //   313: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   316: invokevirtual get : ()Ljava/lang/Object;
    //   319: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   322: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   325: dconst_0
    //   326: invokevirtual m_22100_ : (D)V
    //   329: aload_0
    //   330: aload #7
    //   332: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   335: aload #7
    //   337: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   340: ldc 'cnt2'
    //   342: aload #7
    //   344: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   347: ldc 'cnt2'
    //   349: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   352: dconst_1
    //   353: dadd
    //   354: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   357: aload #7
    //   359: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   362: ldc 'cnt2'
    //   364: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   367: dconst_1
    //   368: dcmpl
    //   369: ifne -> 469
    //   372: aload_0
    //   373: instanceof net/minecraft/world/level/Level
    //   376: ifeq -> 469
    //   379: aload_0
    //   380: checkcast net/minecraft/world/level/Level
    //   383: astore #49
    //   385: aload #49
    //   387: invokevirtual m_5776_ : ()Z
    //   390: ifne -> 434
    //   393: aload #49
    //   395: aconst_null
    //   396: dload_1
    //   397: dload_3
    //   398: dload #5
    //   400: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   403: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   406: new net/minecraft/resources/ResourceLocation
    //   409: dup
    //   410: ldc 'entity.player.breath'
    //   412: invokespecial <init> : (Ljava/lang/String;)V
    //   415: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   420: checkcast net/minecraft/sounds/SoundEvent
    //   423: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   426: fconst_2
    //   427: fconst_1
    //   428: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   431: goto -> 469
    //   434: aload #49
    //   436: dload_1
    //   437: dload_3
    //   438: dload #5
    //   440: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   443: new net/minecraft/resources/ResourceLocation
    //   446: dup
    //   447: ldc 'entity.player.breath'
    //   449: invokespecial <init> : (Ljava/lang/String;)V
    //   452: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   457: checkcast net/minecraft/sounds/SoundEvent
    //   460: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   463: fconst_2
    //   464: fconst_1
    //   465: iconst_0
    //   466: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   469: aload #7
    //   471: instanceof net/minecraft/world/entity/LivingEntity
    //   474: ifeq -> 516
    //   477: aload #7
    //   479: checkcast net/minecraft/world/entity/LivingEntity
    //   482: astore #49
    //   484: aload #49
    //   486: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   489: invokevirtual m_5776_ : ()Z
    //   492: ifne -> 516
    //   495: aload #49
    //   497: new net/minecraft/world/effect/MobEffectInstance
    //   500: dup
    //   501: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   504: bipush #10
    //   506: iconst_5
    //   507: iconst_0
    //   508: iconst_0
    //   509: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   512: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   515: pop
    //   516: aload #7
    //   518: instanceof net/minecraft/world/entity/LivingEntity
    //   521: ifeq -> 578
    //   524: aload #7
    //   526: checkcast net/minecraft/world/entity/LivingEntity
    //   529: astore #49
    //   531: aload #49
    //   533: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   536: invokevirtual m_5776_ : ()Z
    //   539: ifne -> 578
    //   542: aload #49
    //   544: new net/minecraft/world/effect/MobEffectInstance
    //   547: dup
    //   548: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   551: invokevirtual get : ()Ljava/lang/Object;
    //   554: checkcast net/minecraft/world/effect/MobEffect
    //   557: aload #7
    //   559: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   562: ldc 'COOLDOWN_TICKS'
    //   564: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   567: d2i
    //   568: iconst_0
    //   569: iconst_0
    //   570: iconst_0
    //   571: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   574: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   577: pop
    //   578: aload #7
    //   580: instanceof net/minecraft/world/entity/Mob
    //   583: ifeq -> 601
    //   586: aload #7
    //   588: checkcast net/minecraft/world/entity/Mob
    //   591: astore #49
    //   593: aload #49
    //   595: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   598: goto -> 602
    //   601: aconst_null
    //   602: instanceof net/minecraft/world/entity/LivingEntity
    //   605: ifeq -> 816
    //   608: aload #7
    //   610: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   613: ldc 'PRESS_Z'
    //   615: iconst_0
    //   616: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   619: aload #7
    //   621: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   624: ldc2_w 8.0
    //   627: dcmpl
    //   628: ifle -> 788
    //   631: aload #7
    //   633: instanceof net/minecraft/world/entity/Mob
    //   636: ifeq -> 654
    //   639: aload #7
    //   641: checkcast net/minecraft/world/entity/Mob
    //   644: astore #50
    //   646: aload #50
    //   648: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   651: goto -> 655
    //   654: aconst_null
    //   655: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   658: ldc 'skill'
    //   660: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   663: dconst_0
    //   664: dcmpl
    //   665: ifeq -> 777
    //   668: aload #7
    //   670: instanceof net/minecraft/world/entity/Mob
    //   673: ifeq -> 691
    //   676: aload #7
    //   678: checkcast net/minecraft/world/entity/Mob
    //   681: astore #51
    //   683: aload #51
    //   685: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   688: goto -> 692
    //   691: aconst_null
    //   692: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   695: ldc 'skill'
    //   697: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   700: dconst_0
    //   701: dcmpl
    //   702: ifeq -> 740
    //   705: aload #7
    //   707: instanceof net/minecraft/world/entity/Mob
    //   710: ifeq -> 728
    //   713: aload #7
    //   715: checkcast net/minecraft/world/entity/Mob
    //   718: astore #52
    //   720: aload #52
    //   722: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   725: goto -> 729
    //   728: aconst_null
    //   729: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   732: ldc 'attack'
    //   734: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   737: ifne -> 777
    //   740: aload #7
    //   742: instanceof net/minecraft/world/entity/Mob
    //   745: ifeq -> 763
    //   748: aload #7
    //   750: checkcast net/minecraft/world/entity/Mob
    //   753: astore #53
    //   755: aload #53
    //   757: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   760: goto -> 764
    //   763: aconst_null
    //   764: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   767: ldc 'Damage'
    //   769: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   772: dconst_0
    //   773: dcmpl
    //   774: ifne -> 788
    //   777: aload #7
    //   779: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   782: ldc 'PRESS_Z'
    //   784: iconst_1
    //   785: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   788: aload #7
    //   790: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   793: ldc 'cnt6'
    //   795: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   798: ldc2_w 5.0
    //   801: dcmpl
    //   802: iflt -> 816
    //   805: aload #7
    //   807: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   810: ldc 'PRESS_Z'
    //   812: iconst_0
    //   813: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   816: aload #7
    //   818: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   821: ldc 'PRESS_Z'
    //   823: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   826: ifeq -> 1024
    //   829: aload #7
    //   831: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   834: ldc 'cnt2'
    //   836: aload #7
    //   838: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   841: ldc 'cnt2'
    //   843: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   846: ldc2_w 8.0
    //   849: invokestatic min : (DD)D
    //   852: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   855: aload #7
    //   857: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   860: ldc 'cnt6'
    //   862: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   865: ldc2_w 5.0
    //   868: dcmpg
    //   869: ifge -> 1024
    //   872: aload #7
    //   874: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   877: ldc 'cnt6'
    //   879: aload #7
    //   881: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   884: ldc 'cnt6'
    //   886: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   889: ldc2_w 0.1
    //   892: dadd
    //   893: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   896: aload #7
    //   898: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   901: ldc 'cnt6'
    //   903: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   906: ldc2_w 5.0
    //   909: dcmpl
    //   910: iflt -> 964
    //   913: aload #7
    //   915: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   918: ldc 'cnt6'
    //   920: ldc2_w 5.0
    //   923: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   926: aload_0
    //   927: instanceof net/minecraft/world/level/Level
    //   930: ifeq -> 964
    //   933: aload_0
    //   934: checkcast net/minecraft/world/level/Level
    //   937: astore #49
    //   939: aload #49
    //   941: invokevirtual m_5776_ : ()Z
    //   944: ifne -> 964
    //   947: aload #49
    //   949: aconst_null
    //   950: dload #9
    //   952: dload #11
    //   954: dload #13
    //   956: fconst_0
    //   957: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   960: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   963: pop
    //   964: aload #7
    //   966: instanceof net/minecraft/world/entity/player/Player
    //   969: ifeq -> 1024
    //   972: aload #7
    //   974: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   977: aconst_null
    //   978: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   981: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   984: dup
    //   985: invokespecial <init> : ()V
    //   988: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   991: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   994: getfield PlayerCursePowerChange : D
    //   997: ldc2_w 2.0
    //   1000: dsub
    //   1001: dstore #49
    //   1003: aload #7
    //   1005: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1008: aconst_null
    //   1009: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1012: dload #49
    //   1014: aload #7
    //   1016: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1021: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1024: aload #7
    //   1026: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1029: ldc 'cnt6'
    //   1031: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1034: ldc2_w 5.0
    //   1037: dcmpl
    //   1038: iflt -> 1053
    //   1041: aload_0
    //   1042: aload #7
    //   1044: ldc2_w 10.0
    //   1047: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   1050: goto -> 2026
    //   1053: aload_0
    //   1054: aload #7
    //   1056: dconst_0
    //   1057: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   1060: goto -> 2026
    //   1063: aload #7
    //   1065: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1068: ldc_w 'cnt1'
    //   1071: aload #7
    //   1073: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1076: ldc_w 'cnt1'
    //   1079: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1082: dconst_1
    //   1083: dadd
    //   1084: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1087: aload #7
    //   1089: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1092: ldc_w 'cnt1'
    //   1095: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1098: dconst_1
    //   1099: dcmpl
    //   1100: ifne -> 1463
    //   1103: aload #7
    //   1105: instanceof net/minecraft/world/entity/LivingEntity
    //   1108: ifeq -> 1158
    //   1111: aload #7
    //   1113: checkcast net/minecraft/world/entity/LivingEntity
    //   1116: astore #49
    //   1118: aload #49
    //   1120: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1123: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1126: invokevirtual get : ()Ljava/lang/Object;
    //   1129: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1132: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1135: ifeq -> 1158
    //   1138: aload #49
    //   1140: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1143: invokevirtual get : ()Ljava/lang/Object;
    //   1146: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1149: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1152: ldc2_w -19.0
    //   1155: invokevirtual m_22100_ : (D)V
    //   1158: aload #7
    //   1160: instanceof net/minecraft/world/entity/LivingEntity
    //   1163: ifeq -> 1211
    //   1166: aload #7
    //   1168: checkcast net/minecraft/world/entity/LivingEntity
    //   1171: astore #49
    //   1173: aload #49
    //   1175: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1178: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1181: invokevirtual get : ()Ljava/lang/Object;
    //   1184: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1187: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1190: ifeq -> 1211
    //   1193: aload #49
    //   1195: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1198: invokevirtual get : ()Ljava/lang/Object;
    //   1201: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1204: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1207: dconst_1
    //   1208: invokevirtual m_22100_ : (D)V
    //   1211: aload_0
    //   1212: aload #7
    //   1214: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1217: aload_0
    //   1218: instanceof net/minecraft/world/level/Level
    //   1221: ifeq -> 1338
    //   1224: aload_0
    //   1225: checkcast net/minecraft/world/level/Level
    //   1228: astore #49
    //   1230: aload #49
    //   1232: invokevirtual m_5776_ : ()Z
    //   1235: ifne -> 1291
    //   1238: aload #49
    //   1240: aconst_null
    //   1241: dload #9
    //   1243: dload #11
    //   1245: dload #13
    //   1247: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1250: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1253: new net/minecraft/resources/ResourceLocation
    //   1256: dup
    //   1257: ldc_w 'ambient.cave'
    //   1260: invokespecial <init> : (Ljava/lang/String;)V
    //   1263: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1268: checkcast net/minecraft/sounds/SoundEvent
    //   1271: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1274: ldc2_w 2.0
    //   1277: dload #35
    //   1279: dmul
    //   1280: dload #27
    //   1282: dmul
    //   1283: d2f
    //   1284: fconst_1
    //   1285: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1288: goto -> 1338
    //   1291: aload #49
    //   1293: dload #9
    //   1295: dload #11
    //   1297: dload #13
    //   1299: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1302: new net/minecraft/resources/ResourceLocation
    //   1305: dup
    //   1306: ldc_w 'ambient.cave'
    //   1309: invokespecial <init> : (Ljava/lang/String;)V
    //   1312: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1317: checkcast net/minecraft/sounds/SoundEvent
    //   1320: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1323: ldc2_w 2.0
    //   1326: dload #35
    //   1328: dmul
    //   1329: dload #27
    //   1331: dmul
    //   1332: d2f
    //   1333: fconst_1
    //   1334: iconst_0
    //   1335: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1338: aload_0
    //   1339: instanceof net/minecraft/world/level/Level
    //   1342: ifeq -> 1463
    //   1345: aload_0
    //   1346: checkcast net/minecraft/world/level/Level
    //   1349: astore #49
    //   1351: aload #49
    //   1353: invokevirtual m_5776_ : ()Z
    //   1356: ifne -> 1414
    //   1359: aload #49
    //   1361: aconst_null
    //   1362: dload #9
    //   1364: dload #11
    //   1366: dload #13
    //   1368: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1371: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1374: new net/minecraft/resources/ResourceLocation
    //   1377: dup
    //   1378: ldc_w 'block.end_portal.spawn'
    //   1381: invokespecial <init> : (Ljava/lang/String;)V
    //   1384: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1389: checkcast net/minecraft/sounds/SoundEvent
    //   1392: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1395: ldc2_w 2.0
    //   1398: dload #35
    //   1400: dmul
    //   1401: dload #27
    //   1403: dmul
    //   1404: d2f
    //   1405: ldc_w 0.9
    //   1408: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1411: goto -> 1463
    //   1414: aload #49
    //   1416: dload #9
    //   1418: dload #11
    //   1420: dload #13
    //   1422: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1425: new net/minecraft/resources/ResourceLocation
    //   1428: dup
    //   1429: ldc_w 'block.end_portal.spawn'
    //   1432: invokespecial <init> : (Ljava/lang/String;)V
    //   1435: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1440: checkcast net/minecraft/sounds/SoundEvent
    //   1443: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1446: ldc2_w 2.0
    //   1449: dload #35
    //   1451: dmul
    //   1452: dload #27
    //   1454: dmul
    //   1455: d2f
    //   1456: ldc_w 0.9
    //   1459: iconst_0
    //   1460: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1463: aload #7
    //   1465: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1468: ldc_w 'x_power'
    //   1471: aload #7
    //   1473: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1476: getfield f_82479_ : D
    //   1479: ldc2_w 3.0
    //   1482: dmul
    //   1483: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1486: aload #7
    //   1488: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1491: ldc_w 'y_power'
    //   1494: aload #7
    //   1496: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1499: getfield f_82480_ : D
    //   1502: ldc2_w 3.0
    //   1505: dmul
    //   1506: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1509: aload #7
    //   1511: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1514: ldc_w 'z_power'
    //   1517: aload #7
    //   1519: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1522: getfield f_82481_ : D
    //   1525: ldc2_w 3.0
    //   1528: dmul
    //   1529: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1532: aload #7
    //   1534: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1537: ldc_w 'x_power'
    //   1540: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1543: dstore #47
    //   1545: aload #7
    //   1547: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1550: ldc_w 'y_power'
    //   1553: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1556: dstore #43
    //   1558: aload #7
    //   1560: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1563: ldc_w 'z_power'
    //   1566: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1569: dstore #45
    //   1571: aload #7
    //   1573: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1576: ldc_w 'yaw'
    //   1579: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1582: ldc2_w 90.0
    //   1585: dadd
    //   1586: invokestatic toRadians : (D)D
    //   1589: dstore #19
    //   1591: dconst_0
    //   1592: dstore #41
    //   1594: ldc2_w 3.0
    //   1597: dstore #15
    //   1599: iconst_0
    //   1600: istore #8
    //   1602: iconst_0
    //   1603: istore #49
    //   1605: iload #49
    //   1607: ldc2_w 20.0
    //   1610: dload #27
    //   1612: dmul
    //   1613: d2i
    //   1614: if_icmpge -> 1835
    //   1617: dload #15
    //   1619: ldc2_w 0.15
    //   1622: dadd
    //   1623: dstore #15
    //   1625: aload #7
    //   1627: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1630: ldc 'Damage'
    //   1632: ldc2_w 13.0
    //   1635: aload #7
    //   1637: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1640: ldc_w 'cnt1'
    //   1643: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1646: ldc2_w 0.05
    //   1649: dmul
    //   1650: dadd
    //   1651: dload #27
    //   1653: dmul
    //   1654: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1657: aload #7
    //   1659: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1662: ldc 'Damage'
    //   1664: aload #7
    //   1666: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1669: ldc 'Damage'
    //   1671: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1674: ldc2_w 0.985
    //   1677: dload #41
    //   1679: invokestatic pow : (DD)D
    //   1682: dmul
    //   1683: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1686: aload #7
    //   1688: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1691: ldc_w 'Range'
    //   1694: dload #15
    //   1696: dload #35
    //   1698: dmul
    //   1699: dload #27
    //   1701: dmul
    //   1702: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1705: aload #7
    //   1707: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1710: ldc_w 'knockback'
    //   1713: ldc2_w 0.5
    //   1716: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1719: aload_0
    //   1720: dload #9
    //   1722: dload #11
    //   1724: dload #13
    //   1726: aload #7
    //   1728: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1731: aload_0
    //   1732: instanceof net/minecraft/server/level/ServerLevel
    //   1735: ifeq -> 1790
    //   1738: aload_0
    //   1739: checkcast net/minecraft/server/level/ServerLevel
    //   1742: astore #50
    //   1744: aload #50
    //   1746: getstatic net/minecraft/core/particles/ParticleTypes.f_123790_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1749: dload #9
    //   1751: dload #11
    //   1753: dload #13
    //   1755: dload #15
    //   1757: ldc2_w 0.25
    //   1760: dmul
    //   1761: invokestatic ceil : (D)D
    //   1764: d2i
    //   1765: dload #15
    //   1767: ldc2_w 0.25
    //   1770: dmul
    //   1771: dload #15
    //   1773: ldc2_w 0.25
    //   1776: dmul
    //   1777: dload #15
    //   1779: ldc2_w 0.25
    //   1782: dmul
    //   1783: ldc2_w 0.25
    //   1786: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1789: pop
    //   1790: dload #9
    //   1792: dload #47
    //   1794: ldc2_w 0.33
    //   1797: dmul
    //   1798: dadd
    //   1799: dstore #9
    //   1801: dload #11
    //   1803: dload #43
    //   1805: ldc2_w 0.33
    //   1808: dmul
    //   1809: dadd
    //   1810: dstore #11
    //   1812: dload #13
    //   1814: dload #45
    //   1816: ldc2_w 0.33
    //   1819: dmul
    //   1820: dadd
    //   1821: dstore #13
    //   1823: dload #41
    //   1825: dconst_1
    //   1826: dadd
    //   1827: dstore #41
    //   1829: iinc #49, 1
    //   1832: goto -> 1605
    //   1835: aload #7
    //   1837: invokevirtual m_146908_ : ()F
    //   1840: ldc 90.0
    //   1842: fadd
    //   1843: f2d
    //   1844: invokestatic toRadians : (D)D
    //   1847: dstore #33
    //   1849: aload #7
    //   1851: invokevirtual m_146909_ : ()F
    //   1854: f2d
    //   1855: invokestatic toRadians : (D)D
    //   1858: dstore #31
    //   1860: ldc2_w 0.5
    //   1863: aload #7
    //   1865: invokevirtual m_20205_ : ()F
    //   1868: f2d
    //   1869: dmul
    //   1870: dstore #29
    //   1872: aload #7
    //   1874: invokevirtual m_20185_ : ()D
    //   1877: dload #33
    //   1879: invokestatic cos : (D)D
    //   1882: dload #31
    //   1884: invokestatic cos : (D)D
    //   1887: dmul
    //   1888: dload #29
    //   1890: dmul
    //   1891: dadd
    //   1892: dstore #9
    //   1894: aload #7
    //   1896: invokevirtual m_20186_ : ()D
    //   1899: aload #7
    //   1901: invokevirtual m_20206_ : ()F
    //   1904: f2d
    //   1905: ldc2_w 0.75
    //   1908: dmul
    //   1909: dadd
    //   1910: dload #31
    //   1912: invokestatic sin : (D)D
    //   1915: ldc2_w -1.0
    //   1918: dmul
    //   1919: dload #29
    //   1921: dmul
    //   1922: dadd
    //   1923: dstore #11
    //   1925: aload #7
    //   1927: invokevirtual m_20189_ : ()D
    //   1930: dload #33
    //   1932: invokestatic sin : (D)D
    //   1935: dload #31
    //   1937: invokestatic cos : (D)D
    //   1940: dmul
    //   1941: dload #29
    //   1943: dmul
    //   1944: dadd
    //   1945: dstore #13
    //   1947: aload_0
    //   1948: dload #35
    //   1950: ldc2_w 0.5
    //   1953: dmul
    //   1954: ldc2_w 12.0
    //   1957: dload #35
    //   1959: dmul
    //   1960: dload #27
    //   1962: dmul
    //   1963: ldc2_w 45.0
    //   1966: dconst_1
    //   1967: dload #27
    //   1969: dmul
    //   1970: dload #9
    //   1972: dload #9
    //   1974: dload #47
    //   1976: dadd
    //   1977: dload #11
    //   1979: dload #11
    //   1981: dload #43
    //   1983: dadd
    //   1984: dload #13
    //   1986: dload #13
    //   1988: dload #45
    //   1990: dadd
    //   1991: ldc_w 'minecraft:cloud'
    //   1994: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1997: aload #7
    //   1999: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2002: ldc_w 'cnt1'
    //   2005: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2008: ldc2_w 16.0
    //   2011: dcmpl
    //   2012: ifle -> 2026
    //   2015: aload #7
    //   2017: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2020: ldc 'skill'
    //   2022: dconst_0
    //   2023: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2026: return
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
    //   #45	-> 54
    //   #46	-> 57
    //   #47	-> 60
    //   #48	-> 63
    //   #49	-> 66
    //   #50	-> 69
    //   #51	-> 87
    //   #52	-> 101
    //   #53	-> 112
    //   #54	-> 122
    //   #55	-> 144
    //   #56	-> 175
    //   #57	-> 197
    //   #58	-> 204
    //   #60	-> 221
    //   #61	-> 256
    //   #62	-> 276
    //   #63	-> 311
    //   #64	-> 329
    //   #66	-> 335
    //   #67	-> 357
    //   #68	-> 372
    //   #69	-> 385
    //   #70	-> 393
    //   #72	-> 434
    //   #76	-> 469
    //   #77	-> 495
    //   #78	-> 516
    //   #79	-> 542
    //   #80	-> 578
    //   #81	-> 608
    //   #82	-> 619
    //   #83	-> 631
    //   #84	-> 668
    //   #85	-> 705
    //   #86	-> 740
    //   #87	-> 777
    //   #90	-> 788
    //   #91	-> 805
    //   #94	-> 816
    //   #95	-> 829
    //   #96	-> 855
    //   #97	-> 872
    //   #98	-> 896
    //   #99	-> 913
    //   #100	-> 926
    //   #101	-> 947
    //   #103	-> 964
    //   #105	-> 972
    //   #106	-> 1003
    //   #114	-> 1024
    //   #115	-> 1041
    //   #117	-> 1053
    //   #120	-> 1063
    //   #121	-> 1087
    //   #123	-> 1103
    //   #124	-> 1138
    //   #125	-> 1158
    //   #126	-> 1193
    //   #127	-> 1211
    //   #129	-> 1217
    //   #130	-> 1230
    //   #131	-> 1238
    //   #133	-> 1291
    //   #136	-> 1338
    //   #137	-> 1351
    //   #138	-> 1359
    //   #140	-> 1414
    //   #144	-> 1463
    //   #145	-> 1486
    //   #146	-> 1509
    //   #147	-> 1532
    //   #148	-> 1545
    //   #149	-> 1558
    //   #150	-> 1571
    //   #151	-> 1591
    //   #152	-> 1594
    //   #153	-> 1599
    //   #154	-> 1602
    //   #155	-> 1617
    //   #156	-> 1625
    //   #157	-> 1657
    //   #158	-> 1686
    //   #159	-> 1705
    //   #160	-> 1719
    //   #161	-> 1731
    //   #162	-> 1744
    //   #163	-> 1790
    //   #164	-> 1801
    //   #165	-> 1812
    //   #166	-> 1823
    //   #154	-> 1829
    //   #168	-> 1835
    //   #169	-> 1849
    //   #170	-> 1860
    //   #171	-> 1872
    //   #172	-> 1894
    //   #173	-> 1925
    //   #174	-> 1947
    //   #175	-> 1997
    //   #176	-> 2015
    //   #179	-> 2026
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   236	40	49	_livingEntity9	Lnet/minecraft/world/entity/LivingEntity;
    //   291	38	49	_livingEntity10	Lnet/minecraft/world/entity/LivingEntity;
    //   385	84	49	_level	Lnet/minecraft/world/level/Level;
    //   484	32	49	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   531	47	49	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   593	8	49	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   646	8	50	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   683	8	51	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   720	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   755	8	53	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   939	25	49	_level	Lnet/minecraft/world/level/Level;
    //   1003	21	49	_setval	D
    //   1118	40	49	_livingEntity46	Lnet/minecraft/world/entity/LivingEntity;
    //   1173	38	49	_livingEntity47	Lnet/minecraft/world/entity/LivingEntity;
    //   1230	108	49	_level	Lnet/minecraft/world/level/Level;
    //   1351	112	49	_level	Lnet/minecraft/world/level/Level;
    //   1744	46	50	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1605	230	49	index0	I
    //   0	2027	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2027	1	x	D
    //   0	2027	3	y	D
    //   0	2027	5	z	D
    //   0	2027	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2018	8	logic_a	Z
    //   12	2015	9	x_pos	D
    //   15	2012	11	y_pos	D
    //   18	2009	13	z_pos	D
    //   21	2006	15	dis	D
    //   24	2003	17	rad	D
    //   27	2000	19	rad_now	D
    //   30	1997	21	Damage	D
    //   33	1994	23	Effect	D
    //   36	1991	25	Knockback	D
    //   39	1988	27	CNT6	D
    //   42	1985	29	distance	D
    //   45	1982	31	pitch	D
    //   48	1979	33	yaw	D
    //   51	1976	35	range	D
    //   54	1973	37	strength	D
    //   57	1970	39	old_skill	D
    //   60	1967	41	loop_num	D
    //   63	1964	43	y_power	D
    //   66	1961	45	z_power	D
    //   69	1958	47	x_power	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueSmallpoxDeityBreathProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */