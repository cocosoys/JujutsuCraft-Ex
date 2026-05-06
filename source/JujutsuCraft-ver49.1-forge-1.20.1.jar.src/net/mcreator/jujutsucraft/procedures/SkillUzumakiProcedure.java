package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillUzumakiProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: ldc ''
    //   8: astore #8
    //   10: dconst_0
    //   11: dstore #9
    //   13: dconst_0
    //   14: dstore #11
    //   16: dconst_0
    //   17: dstore #13
    //   19: dconst_0
    //   20: dstore #15
    //   22: dconst_0
    //   23: dstore #17
    //   25: dconst_0
    //   26: dstore #19
    //   28: dconst_0
    //   29: dstore #21
    //   31: dconst_0
    //   32: dstore #23
    //   34: aconst_null
    //   35: astore #25
    //   37: aload #7
    //   39: instanceof net/minecraft/world/entity/Mob
    //   42: ifeq -> 60
    //   45: aload #7
    //   47: checkcast net/minecraft/world/entity/Mob
    //   50: astore #26
    //   52: aload #26
    //   54: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   57: goto -> 61
    //   60: aconst_null
    //   61: astore #25
    //   63: aload #25
    //   65: instanceof net/minecraft/world/entity/LivingEntity
    //   68: ifeq -> 114
    //   71: aload #25
    //   73: invokevirtual m_20185_ : ()D
    //   76: dstore #15
    //   78: aload #25
    //   80: invokevirtual m_20186_ : ()D
    //   83: aload #25
    //   85: invokevirtual m_20206_ : ()F
    //   88: f2d
    //   89: ldc2_w 0.75
    //   92: dmul
    //   93: dadd
    //   94: dstore #19
    //   96: aload #25
    //   98: invokevirtual m_20189_ : ()D
    //   101: dstore #21
    //   103: dload #15
    //   105: dload #19
    //   107: dload #21
    //   109: aload #7
    //   111: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   114: aload #7
    //   116: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   119: ldc 'cnt9'
    //   121: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   124: ldc2_w 20.0
    //   127: dcmpg
    //   128: ifge -> 322
    //   131: aload #7
    //   133: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   136: ldc 'cnt9'
    //   138: aload #7
    //   140: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   143: ldc 'cnt9'
    //   145: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   148: dconst_1
    //   149: dadd
    //   150: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   153: aload #7
    //   155: instanceof net/minecraft/world/entity/player/Player
    //   158: ifeq -> 190
    //   161: aload #7
    //   163: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   166: ldc 'PRESS_Z'
    //   168: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   171: ifne -> 216
    //   174: aload #7
    //   176: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   179: ldc 'cnt9'
    //   181: ldc2_w 30.0
    //   184: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   187: goto -> 216
    //   190: aload #7
    //   192: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   195: ldc 'uzumaki'
    //   197: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   200: ifne -> 216
    //   203: aload #7
    //   205: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   208: ldc 'cnt9'
    //   210: ldc2_w 30.0
    //   213: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   216: aload #7
    //   218: astore #26
    //   220: aload #26
    //   222: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   225: invokevirtual m_5776_ : ()Z
    //   228: ifne -> 322
    //   231: aload #26
    //   233: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   236: ifnull -> 322
    //   239: aload #26
    //   241: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   244: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   247: new net/minecraft/commands/CommandSourceStack
    //   250: dup
    //   251: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   254: aload #26
    //   256: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   259: aload #26
    //   261: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   264: aload #26
    //   266: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   269: instanceof net/minecraft/server/level/ServerLevel
    //   272: ifeq -> 286
    //   275: aload #26
    //   277: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   280: checkcast net/minecraft/server/level/ServerLevel
    //   283: goto -> 287
    //   286: aconst_null
    //   287: iconst_4
    //   288: aload #26
    //   290: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   293: invokeinterface getString : ()Ljava/lang/String;
    //   298: aload #26
    //   300: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   303: aload #26
    //   305: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   308: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   311: aload #26
    //   313: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   316: ldc 'particle soul ^ ^ ^3 0.1 0.1 0.1 0 2 normal @s'
    //   318: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   321: pop
    //   322: aload #7
    //   324: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   327: ldc 'cnt9'
    //   329: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   332: ldc2_w 30.0
    //   335: dcmpl
    //   336: iflt -> 369
    //   339: aload #7
    //   341: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   344: ldc 'cnt9'
    //   346: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   349: ldc2_w 35.0
    //   352: dcmpg
    //   353: ifge -> 369
    //   356: aload #7
    //   358: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   361: ldc 'skill'
    //   363: ldc2_w 1816.0
    //   366: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   369: aload #7
    //   371: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   374: ldc 'cnt9'
    //   376: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   379: ldc2_w 20.0
    //   382: dcmpl
    //   383: iflt -> 3849
    //   386: aload #7
    //   388: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   391: ldc 'cnt9'
    //   393: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   396: ldc2_w 25.0
    //   399: dcmpg
    //   400: ifge -> 3849
    //   403: aload #7
    //   405: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   408: ldc 'cnt1'
    //   410: aload #7
    //   412: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   415: ldc 'cnt1'
    //   417: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   420: dconst_1
    //   421: dadd
    //   422: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   425: aload #7
    //   427: invokevirtual m_146908_ : ()F
    //   430: ldc 90.0
    //   432: fadd
    //   433: f2d
    //   434: invokestatic toRadians : (D)D
    //   437: dstore #23
    //   439: dconst_0
    //   440: invokestatic toRadians : (D)D
    //   443: dstore #17
    //   445: ldc -3.0
    //   447: aload #7
    //   449: invokevirtual m_20205_ : ()F
    //   452: fsub
    //   453: f2d
    //   454: dstore #9
    //   456: aload #7
    //   458: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   461: ldc 'x_pos'
    //   463: aload #7
    //   465: invokevirtual m_20185_ : ()D
    //   468: dload #23
    //   470: invokestatic cos : (D)D
    //   473: dload #17
    //   475: invokestatic cos : (D)D
    //   478: dmul
    //   479: dload #9
    //   481: dmul
    //   482: dadd
    //   483: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   486: aload #7
    //   488: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   491: ldc 'y_pos'
    //   493: aload #7
    //   495: invokevirtual m_20186_ : ()D
    //   498: aload #7
    //   500: invokevirtual m_20206_ : ()F
    //   503: f2d
    //   504: ldc2_w 0.75
    //   507: dmul
    //   508: dadd
    //   509: dload #17
    //   511: invokestatic sin : (D)D
    //   514: ldc2_w -1.0
    //   517: dmul
    //   518: dload #9
    //   520: dmul
    //   521: dadd
    //   522: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   525: aload #7
    //   527: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   530: ldc 'z_pos'
    //   532: aload #7
    //   534: invokevirtual m_20189_ : ()D
    //   537: dload #23
    //   539: invokestatic sin : (D)D
    //   542: dload #17
    //   544: invokestatic cos : (D)D
    //   547: dmul
    //   548: dload #9
    //   550: dmul
    //   551: dadd
    //   552: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   555: aload #7
    //   557: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   560: ldc 'x_pos'
    //   562: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   565: dstore #15
    //   567: aload #7
    //   569: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   572: ldc 'y_pos'
    //   574: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   577: dstore #19
    //   579: aload #7
    //   581: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   584: ldc 'z_pos'
    //   586: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   589: dstore #21
    //   591: aload #7
    //   593: instanceof net/minecraft/world/entity/LivingEntity
    //   596: ifeq -> 638
    //   599: aload #7
    //   601: checkcast net/minecraft/world/entity/LivingEntity
    //   604: astore #26
    //   606: aload #26
    //   608: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   611: invokevirtual m_5776_ : ()Z
    //   614: ifne -> 638
    //   617: aload #26
    //   619: new net/minecraft/world/effect/MobEffectInstance
    //   622: dup
    //   623: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   626: bipush #20
    //   628: iconst_4
    //   629: iconst_0
    //   630: iconst_0
    //   631: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   634: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   637: pop
    //   638: aload #7
    //   640: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   643: ldc 'cnt1'
    //   645: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   648: ldc2_w 20.0
    //   651: dcmpg
    //   652: ifge -> 1678
    //   655: aload #7
    //   657: instanceof net/minecraft/world/entity/player/Player
    //   660: ifne -> 711
    //   663: aload #7
    //   665: instanceof net/minecraft/world/entity/LivingEntity
    //   668: ifeq -> 711
    //   671: aload #7
    //   673: checkcast net/minecraft/world/entity/LivingEntity
    //   676: astore #26
    //   678: aload #26
    //   680: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   683: invokevirtual m_5776_ : ()Z
    //   686: ifne -> 711
    //   689: aload #26
    //   691: new net/minecraft/world/effect/MobEffectInstance
    //   694: dup
    //   695: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   698: bipush #40
    //   700: bipush #9
    //   702: iconst_0
    //   703: iconst_0
    //   704: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   707: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   710: pop
    //   711: aload #7
    //   713: instanceof net/minecraft/world/entity/LivingEntity
    //   716: ifeq -> 766
    //   719: aload #7
    //   721: checkcast net/minecraft/world/entity/LivingEntity
    //   724: astore #26
    //   726: aload #26
    //   728: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   731: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   734: invokevirtual get : ()Ljava/lang/Object;
    //   737: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   740: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   743: ifeq -> 766
    //   746: aload #26
    //   748: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   751: invokevirtual get : ()Ljava/lang/Object;
    //   754: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   757: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   760: ldc2_w -3.0
    //   763: invokevirtual m_22100_ : (D)V
    //   766: aload_0
    //   767: aload #7
    //   769: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   772: aload #7
    //   774: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   777: ldc 'cnt1'
    //   779: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   782: ldc2_w 19.5
    //   785: ddiv
    //   786: dstore #11
    //   788: aload_0
    //   789: instanceof net/minecraft/server/level/ServerLevel
    //   792: ifeq -> 846
    //   795: aload_0
    //   796: checkcast net/minecraft/server/level/ServerLevel
    //   799: astore #26
    //   801: aload #26
    //   803: getstatic net/minecraft/core/particles/ParticleTypes.f_123746_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   806: dload #15
    //   808: dload #19
    //   810: ldc2_w 2.0
    //   813: dadd
    //   814: dload #21
    //   816: ldc2_w 50.0
    //   819: dload #11
    //   821: dmul
    //   822: d2i
    //   823: ldc2_w 1.5
    //   826: dload #11
    //   828: dmul
    //   829: ldc2_w 1.5
    //   832: dload #11
    //   834: dmul
    //   835: ldc2_w 1.5
    //   838: dload #11
    //   840: dmul
    //   841: dconst_0
    //   842: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   845: pop
    //   846: aload_0
    //   847: instanceof net/minecraft/server/level/ServerLevel
    //   850: ifeq -> 904
    //   853: aload_0
    //   854: checkcast net/minecraft/server/level/ServerLevel
    //   857: astore #26
    //   859: aload #26
    //   861: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   864: dload #15
    //   866: dload #19
    //   868: ldc2_w 2.0
    //   871: dadd
    //   872: dload #21
    //   874: ldc2_w 25.0
    //   877: dload #11
    //   879: dmul
    //   880: d2i
    //   881: ldc2_w 1.5
    //   884: dload #11
    //   886: dmul
    //   887: ldc2_w 1.5
    //   890: dload #11
    //   892: dmul
    //   893: ldc2_w 1.5
    //   896: dload #11
    //   898: dmul
    //   899: dconst_0
    //   900: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   903: pop
    //   904: aload #7
    //   906: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   909: ldc_w 'cnt2'
    //   912: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   915: dconst_0
    //   916: dcmpl
    //   917: ifne -> 3237
    //   920: aload #7
    //   922: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   925: ldc_w 'cnt2'
    //   928: dconst_1
    //   929: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   932: aload #7
    //   934: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   937: aconst_null
    //   938: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   941: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   944: dup
    //   945: invokespecial <init> : ()V
    //   948: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   951: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   954: getfield PlayerCursePowerChange : D
    //   957: ldc2_w 700.0
    //   960: dsub
    //   961: dstore #26
    //   963: aload #7
    //   965: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   968: aconst_null
    //   969: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   972: dload #26
    //   974: aload #7
    //   976: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   981: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   984: aload #7
    //   986: instanceof net/minecraft/world/entity/LivingEntity
    //   989: ifeq -> 1051
    //   992: aload #7
    //   994: checkcast net/minecraft/world/entity/LivingEntity
    //   997: astore #26
    //   999: aload #26
    //   1001: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1004: invokevirtual m_5776_ : ()Z
    //   1007: ifne -> 1051
    //   1010: aload #26
    //   1012: new net/minecraft/world/effect/MobEffectInstance
    //   1015: dup
    //   1016: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1019: invokevirtual get : ()Ljava/lang/Object;
    //   1022: checkcast net/minecraft/world/effect/MobEffect
    //   1025: aload #7
    //   1027: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1030: ldc_w 'COOLDOWN_TICKS'
    //   1033: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1036: ldc2_w 2.0
    //   1039: dmul
    //   1040: d2i
    //   1041: iconst_0
    //   1042: iconst_0
    //   1043: iconst_0
    //   1044: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1047: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1050: pop
    //   1051: aload #7
    //   1053: instanceof net/minecraft/world/entity/LivingEntity
    //   1056: ifeq -> 1104
    //   1059: aload #7
    //   1061: checkcast net/minecraft/world/entity/LivingEntity
    //   1064: astore #26
    //   1066: aload #26
    //   1068: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1071: invokevirtual m_5776_ : ()Z
    //   1074: ifne -> 1104
    //   1077: aload #26
    //   1079: new net/minecraft/world/effect/MobEffectInstance
    //   1082: dup
    //   1083: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   1086: invokevirtual get : ()Ljava/lang/Object;
    //   1089: checkcast net/minecraft/world/effect/MobEffect
    //   1092: bipush #100
    //   1094: iconst_0
    //   1095: iconst_0
    //   1096: iconst_0
    //   1097: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1100: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1103: pop
    //   1104: aload_0
    //   1105: instanceof net/minecraft/world/level/Level
    //   1108: ifeq -> 1207
    //   1111: aload_0
    //   1112: checkcast net/minecraft/world/level/Level
    //   1115: astore #26
    //   1117: aload #26
    //   1119: invokevirtual m_5776_ : ()Z
    //   1122: ifne -> 1169
    //   1125: aload #26
    //   1127: aconst_null
    //   1128: dload_1
    //   1129: dload_3
    //   1130: dload #5
    //   1132: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1135: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1138: new net/minecraft/resources/ResourceLocation
    //   1141: dup
    //   1142: ldc_w 'ambient.cave'
    //   1145: invokespecial <init> : (Ljava/lang/String;)V
    //   1148: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1153: checkcast net/minecraft/sounds/SoundEvent
    //   1156: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1159: fconst_2
    //   1160: ldc_w 0.5
    //   1163: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1166: goto -> 1207
    //   1169: aload #26
    //   1171: dload_1
    //   1172: dload_3
    //   1173: dload #5
    //   1175: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1178: new net/minecraft/resources/ResourceLocation
    //   1181: dup
    //   1182: ldc_w 'ambient.cave'
    //   1185: invokespecial <init> : (Ljava/lang/String;)V
    //   1188: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1193: checkcast net/minecraft/sounds/SoundEvent
    //   1196: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1199: fconst_2
    //   1200: ldc_w 0.5
    //   1203: iconst_0
    //   1204: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1207: aload_0
    //   1208: instanceof net/minecraft/world/level/Level
    //   1211: ifeq -> 1306
    //   1214: aload_0
    //   1215: checkcast net/minecraft/world/level/Level
    //   1218: astore #26
    //   1220: aload #26
    //   1222: invokevirtual m_5776_ : ()Z
    //   1225: ifne -> 1270
    //   1228: aload #26
    //   1230: aconst_null
    //   1231: dload_1
    //   1232: dload_3
    //   1233: dload #5
    //   1235: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1238: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1241: new net/minecraft/resources/ResourceLocation
    //   1244: dup
    //   1245: ldc_w 'jujutsucraft:slow_motion_end'
    //   1248: invokespecial <init> : (Ljava/lang/String;)V
    //   1251: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1256: checkcast net/minecraft/sounds/SoundEvent
    //   1259: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1262: fconst_2
    //   1263: fconst_1
    //   1264: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1267: goto -> 1306
    //   1270: aload #26
    //   1272: dload_1
    //   1273: dload_3
    //   1274: dload #5
    //   1276: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1279: new net/minecraft/resources/ResourceLocation
    //   1282: dup
    //   1283: ldc_w 'jujutsucraft:slow_motion_end'
    //   1286: invokespecial <init> : (Ljava/lang/String;)V
    //   1289: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1294: checkcast net/minecraft/sounds/SoundEvent
    //   1297: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1300: fconst_2
    //   1301: fconst_1
    //   1302: iconst_0
    //   1303: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1306: aload_0
    //   1307: instanceof net/minecraft/world/level/Level
    //   1310: ifeq -> 1409
    //   1313: aload_0
    //   1314: checkcast net/minecraft/world/level/Level
    //   1317: astore #26
    //   1319: aload #26
    //   1321: invokevirtual m_5776_ : ()Z
    //   1324: ifne -> 1371
    //   1327: aload #26
    //   1329: aconst_null
    //   1330: dload_1
    //   1331: dload_3
    //   1332: dload #5
    //   1334: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1337: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1340: new net/minecraft/resources/ResourceLocation
    //   1343: dup
    //   1344: ldc_w 'jujutsucraft:piano_horror'
    //   1347: invokespecial <init> : (Ljava/lang/String;)V
    //   1350: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1355: checkcast net/minecraft/sounds/SoundEvent
    //   1358: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1361: fconst_1
    //   1362: ldc_w 0.25
    //   1365: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1368: goto -> 1409
    //   1371: aload #26
    //   1373: dload_1
    //   1374: dload_3
    //   1375: dload #5
    //   1377: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1380: new net/minecraft/resources/ResourceLocation
    //   1383: dup
    //   1384: ldc_w 'jujutsucraft:piano_horror'
    //   1387: invokespecial <init> : (Ljava/lang/String;)V
    //   1390: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1395: checkcast net/minecraft/sounds/SoundEvent
    //   1398: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1401: fconst_1
    //   1402: ldc_w 0.25
    //   1405: iconst_0
    //   1406: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1409: aload #7
    //   1411: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1414: ldc_w 'friend_num'
    //   1417: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1420: dconst_0
    //   1421: dcmpl
    //   1422: ifeq -> 3237
    //   1425: aload #7
    //   1427: instanceof net/minecraft/world/entity/player/Player
    //   1430: ifne -> 3237
    //   1433: new net/minecraft/world/phys/Vec3
    //   1436: dup
    //   1437: dload_1
    //   1438: dload_3
    //   1439: dload #5
    //   1441: invokespecial <init> : (DDD)V
    //   1444: astore #26
    //   1446: aload_0
    //   1447: ldc net/minecraft/world/entity/Entity
    //   1449: new net/minecraft/world/phys/AABB
    //   1452: dup
    //   1453: aload #26
    //   1455: aload #26
    //   1457: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1460: ldc2_w 256.0
    //   1463: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1466: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1471: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1476: astore #27
    //   1478: aload #27
    //   1480: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1485: astore #28
    //   1487: aload #28
    //   1489: invokeinterface hasNext : ()Z
    //   1494: ifeq -> 1675
    //   1497: aload #28
    //   1499: invokeinterface next : ()Ljava/lang/Object;
    //   1504: checkcast net/minecraft/world/entity/Entity
    //   1507: astore #29
    //   1509: aload #7
    //   1511: aload #29
    //   1513: if_acmpeq -> 1672
    //   1516: aload #29
    //   1518: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1521: ldc_w 'CursedSpirit'
    //   1524: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1527: ifeq -> 1672
    //   1530: aload #29
    //   1532: instanceof net/minecraft/world/entity/player/Player
    //   1535: ifne -> 1672
    //   1538: aload #7
    //   1540: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1543: ldc_w 'friend_num'
    //   1546: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1549: aload #29
    //   1551: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1554: ldc_w 'friend_num_worker'
    //   1557: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1560: dcmpl
    //   1561: ifne -> 1672
    //   1564: aload_0
    //   1565: instanceof net/minecraft/server/level/ServerLevel
    //   1568: ifeq -> 1672
    //   1571: aload_0
    //   1572: checkcast net/minecraft/server/level/ServerLevel
    //   1575: astore #30
    //   1577: aload #30
    //   1579: getstatic net/minecraft/core/particles/ParticleTypes.f_123746_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1582: aload #29
    //   1584: invokevirtual m_20185_ : ()D
    //   1587: aload #29
    //   1589: invokevirtual m_20186_ : ()D
    //   1592: aload #29
    //   1594: invokevirtual m_20206_ : ()F
    //   1597: f2d
    //   1598: ldc2_w 0.5
    //   1601: dmul
    //   1602: dadd
    //   1603: aload #29
    //   1605: invokevirtual m_20189_ : ()D
    //   1608: aload #29
    //   1610: invokevirtual m_20205_ : ()F
    //   1613: fconst_2
    //   1614: fmul
    //   1615: aload #29
    //   1617: invokevirtual m_20206_ : ()F
    //   1620: fconst_2
    //   1621: fmul
    //   1622: fadd
    //   1623: f2d
    //   1624: ldc2_w 2.0
    //   1627: invokestatic pow : (DD)D
    //   1630: ldc2_w 100.0
    //   1633: invokestatic min : (DD)D
    //   1636: d2i
    //   1637: aload #29
    //   1639: invokevirtual m_20205_ : ()F
    //   1642: f2d
    //   1643: ldc2_w 0.5
    //   1646: dmul
    //   1647: aload #29
    //   1649: invokevirtual m_20206_ : ()F
    //   1652: f2d
    //   1653: ldc2_w 0.5
    //   1656: dmul
    //   1657: aload #29
    //   1659: invokevirtual m_20205_ : ()F
    //   1662: f2d
    //   1663: ldc2_w 0.5
    //   1666: dmul
    //   1667: dconst_0
    //   1668: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1671: pop
    //   1672: goto -> 1487
    //   1675: goto -> 3237
    //   1678: aload #7
    //   1680: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1683: ldc_w 'cnt2'
    //   1686: aload #7
    //   1688: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1691: ldc_w 'cnt2'
    //   1694: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1697: dconst_1
    //   1698: dadd
    //   1699: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1702: aload #7
    //   1704: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1707: ldc_w 'cnt3'
    //   1710: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1713: dconst_0
    //   1714: dcmpl
    //   1715: ifne -> 3237
    //   1718: aload #7
    //   1720: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1723: ldc_w 'cnt3'
    //   1726: dconst_1
    //   1727: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1730: aload #7
    //   1732: instanceof net/minecraft/world/entity/player/Player
    //   1735: ifeq -> 2417
    //   1738: dconst_0
    //   1739: dstore #15
    //   1741: dconst_0
    //   1742: dstore #21
    //   1744: aload #7
    //   1746: astore #26
    //   1748: aload #26
    //   1750: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1753: invokevirtual m_5776_ : ()Z
    //   1756: ifne -> 1873
    //   1759: aload #26
    //   1761: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1764: ifnull -> 1873
    //   1767: aload #26
    //   1769: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1772: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1775: new net/minecraft/commands/CommandSourceStack
    //   1778: dup
    //   1779: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1782: aload #26
    //   1784: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1787: aload #26
    //   1789: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1792: aload #26
    //   1794: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1797: instanceof net/minecraft/server/level/ServerLevel
    //   1800: ifeq -> 1814
    //   1803: aload #26
    //   1805: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1808: checkcast net/minecraft/server/level/ServerLevel
    //   1811: goto -> 1815
    //   1814: aconst_null
    //   1815: iconst_4
    //   1816: aload #26
    //   1818: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1821: invokeinterface getString : ()Ljava/lang/String;
    //   1826: aload #26
    //   1828: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1831: aload #26
    //   1833: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1836: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1839: aload #26
    //   1841: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1844: dload #15
    //   1846: invokestatic round : (D)J
    //   1849: dload #21
    //   1851: invokestatic round : (D)J
    //   1854: dload #15
    //   1856: invokestatic round : (D)J
    //   1859: dload #21
    //   1861: invokestatic round : (D)J
    //   1864: <illegal opcode> makeConcatWithConstants : (JJJJ)Ljava/lang/String;
    //   1869: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1872: pop
    //   1873: dconst_0
    //   1874: dstore #11
    //   1876: iconst_0
    //   1877: istore #26
    //   1879: iload #26
    //   1881: sipush #10000
    //   1884: if_icmpge -> 2380
    //   1887: dload #11
    //   1889: dconst_1
    //   1890: dadd
    //   1891: dstore #11
    //   1893: dload #11
    //   1895: invokestatic round : (D)J
    //   1898: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   1903: astore #8
    //   1905: aload #7
    //   1907: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1910: aload #8
    //   1912: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1915: dconst_0
    //   1916: dcmpl
    //   1917: ifne -> 1923
    //   1920: goto -> 2380
    //   1923: aload #7
    //   1925: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1928: aload #8
    //   1930: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1933: dstore #19
    //   1935: aload_0
    //   1936: instanceof net/minecraft/server/level/ServerLevel
    //   1939: ifeq -> 2330
    //   1942: aload_0
    //   1943: checkcast net/minecraft/server/level/ServerLevel
    //   1946: astore #27
    //   1948: aload_0
    //   1949: astore #28
    //   1951: aload #27
    //   1953: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1956: getstatic net/minecraft/core/registries/Registries.f_256858_ : Lnet/minecraft/resources/ResourceKey;
    //   1959: new net/minecraft/resources/ResourceLocation
    //   1962: dup
    //   1963: ldc_w 'jujutsucraft:cursed_spirit_manipulation_dimension'
    //   1966: invokespecial <init> : (Ljava/lang/String;)V
    //   1969: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
    //   1972: invokevirtual m_129880_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/server/level/ServerLevel;
    //   1975: astore_0
    //   1976: aload_0
    //   1977: ifnull -> 2327
    //   1980: new net/minecraft/world/phys/Vec3
    //   1983: dup
    //   1984: dload #15
    //   1986: dload #19
    //   1988: dload #21
    //   1990: invokespecial <init> : (DDD)V
    //   1993: astore #29
    //   1995: aload_0
    //   1996: ldc net/minecraft/world/entity/Entity
    //   1998: new net/minecraft/world/phys/AABB
    //   2001: dup
    //   2002: aload #29
    //   2004: aload #29
    //   2006: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   2009: ldc2_w 0.5
    //   2012: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   2015: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   2020: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   2025: astore #30
    //   2027: aload #30
    //   2029: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2034: astore #31
    //   2036: aload #31
    //   2038: invokeinterface hasNext : ()Z
    //   2043: ifeq -> 2327
    //   2046: aload #31
    //   2048: invokeinterface next : ()Ljava/lang/Object;
    //   2053: checkcast net/minecraft/world/entity/Entity
    //   2056: astore #32
    //   2058: aload #7
    //   2060: aload #32
    //   2062: if_acmpeq -> 2324
    //   2065: aload #7
    //   2067: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2070: aload #8
    //   2072: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   2077: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   2080: aload #32
    //   2082: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2085: invokeinterface getString : ()Ljava/lang/String;
    //   2090: invokevirtual equals : (Ljava/lang/Object;)Z
    //   2093: ifeq -> 2324
    //   2096: aload #32
    //   2098: invokevirtual m_6084_ : ()Z
    //   2101: ifeq -> 2324
    //   2104: aload #7
    //   2106: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2109: ldc_w 'friend_num'
    //   2112: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2115: aload #32
    //   2117: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2120: ldc_w 'friend_num_worker'
    //   2123: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2126: dcmpl
    //   2127: ifne -> 2324
    //   2130: aload #7
    //   2132: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2135: ldc_w 'cnt6'
    //   2138: aload #7
    //   2140: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2143: ldc_w 'cnt6'
    //   2146: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2149: aload #32
    //   2151: instanceof net/minecraft/world/entity/LivingEntity
    //   2154: ifeq -> 2189
    //   2157: aload #32
    //   2159: checkcast net/minecraft/world/entity/LivingEntity
    //   2162: astore #33
    //   2164: aload #33
    //   2166: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2169: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2172: ifeq -> 2189
    //   2175: aload #33
    //   2177: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2180: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2183: invokevirtual m_19564_ : ()I
    //   2186: goto -> 2190
    //   2189: iconst_0
    //   2190: iconst_1
    //   2191: iadd
    //   2192: i2d
    //   2193: ldc2_w 0.1
    //   2196: dmul
    //   2197: dadd
    //   2198: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2201: aload #32
    //   2203: astore #33
    //   2205: aload #33
    //   2207: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2210: invokevirtual m_5776_ : ()Z
    //   2213: ifne -> 2308
    //   2216: aload #33
    //   2218: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2221: ifnull -> 2308
    //   2224: aload #33
    //   2226: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2229: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2232: new net/minecraft/commands/CommandSourceStack
    //   2235: dup
    //   2236: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2239: aload #33
    //   2241: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2244: aload #33
    //   2246: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2249: aload #33
    //   2251: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2254: instanceof net/minecraft/server/level/ServerLevel
    //   2257: ifeq -> 2271
    //   2260: aload #33
    //   2262: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2265: checkcast net/minecraft/server/level/ServerLevel
    //   2268: goto -> 2272
    //   2271: aconst_null
    //   2272: iconst_4
    //   2273: aload #33
    //   2275: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2278: invokeinterface getString : ()Ljava/lang/String;
    //   2283: aload #33
    //   2285: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2288: aload #33
    //   2290: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2293: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2296: aload #33
    //   2298: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2301: ldc_w 'kill @s'
    //   2304: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2307: pop
    //   2308: aload #32
    //   2310: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2313: invokevirtual m_5776_ : ()Z
    //   2316: ifne -> 2324
    //   2319: aload #32
    //   2321: invokevirtual m_146870_ : ()V
    //   2324: goto -> 2036
    //   2327: aload #28
    //   2329: astore_0
    //   2330: aload #7
    //   2332: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2335: aload #8
    //   2337: dconst_0
    //   2338: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2341: aload #7
    //   2343: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2346: aload #8
    //   2348: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   2353: dconst_0
    //   2354: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2357: aload #7
    //   2359: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2362: aload #8
    //   2364: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   2369: ldc ''
    //   2371: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   2374: iinc #26, 1
    //   2377: goto -> 1879
    //   2380: iconst_1
    //   2381: istore #26
    //   2383: aload #7
    //   2385: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   2388: aconst_null
    //   2389: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   2392: iload #26
    //   2394: aload #7
    //   2396: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   2401: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   2404: aload_0
    //   2405: dload_1
    //   2406: dload_3
    //   2407: dload #5
    //   2409: aload #7
    //   2411: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2414: goto -> 2494
    //   2417: aload #7
    //   2419: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2422: ldc_w 'use_uzumaki'
    //   2425: iconst_1
    //   2426: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2429: aload #7
    //   2431: instanceof net/mcreator/jujutsucraft/entity/GetoSuguruCurseUserEntity
    //   2434: ifeq -> 2494
    //   2437: aload #7
    //   2439: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2442: ldc_w 'cnt2'
    //   2445: dconst_0
    //   2446: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2449: aload_0
    //   2450: dload_1
    //   2451: dload_3
    //   2452: dload #5
    //   2454: aload #7
    //   2456: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2459: aload #7
    //   2461: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2464: ldc 'cnt1'
    //   2466: aload #7
    //   2468: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2471: ldc 'cnt1'
    //   2473: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2476: dconst_1
    //   2477: dsub
    //   2478: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2481: aload #7
    //   2483: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2486: ldc 'skill'
    //   2488: ldc2_w 1815.0
    //   2491: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2494: aload #7
    //   2496: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2499: ldc 'x_pos'
    //   2501: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2504: dstore #15
    //   2506: aload #7
    //   2508: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2511: ldc 'y_pos'
    //   2513: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2516: dstore #19
    //   2518: aload #7
    //   2520: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2523: ldc 'z_pos'
    //   2525: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2528: dstore #21
    //   2530: aload #7
    //   2532: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2535: ldc_w 'friend_num'
    //   2538: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2541: dconst_0
    //   2542: dcmpl
    //   2543: ifeq -> 2786
    //   2546: aload #7
    //   2548: instanceof net/minecraft/world/entity/player/Player
    //   2551: ifne -> 2786
    //   2554: new net/minecraft/world/phys/Vec3
    //   2557: dup
    //   2558: dload_1
    //   2559: dload_3
    //   2560: dload #5
    //   2562: invokespecial <init> : (DDD)V
    //   2565: astore #26
    //   2567: aload_0
    //   2568: ldc net/minecraft/world/entity/Entity
    //   2570: new net/minecraft/world/phys/AABB
    //   2573: dup
    //   2574: aload #26
    //   2576: aload #26
    //   2578: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   2581: ldc2_w 256.0
    //   2584: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   2587: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   2592: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   2597: astore #27
    //   2599: aload #27
    //   2601: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2606: astore #28
    //   2608: aload #28
    //   2610: invokeinterface hasNext : ()Z
    //   2615: ifeq -> 2786
    //   2618: aload #28
    //   2620: invokeinterface next : ()Ljava/lang/Object;
    //   2625: checkcast net/minecraft/world/entity/Entity
    //   2628: astore #29
    //   2630: aload #7
    //   2632: aload #29
    //   2634: if_acmpeq -> 2783
    //   2637: aload #29
    //   2639: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade03Entity
    //   2642: ifeq -> 2648
    //   2645: goto -> 2608
    //   2648: aload #29
    //   2650: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2653: ldc_w 'CursedSpirit'
    //   2656: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2659: ifeq -> 2783
    //   2662: aload #29
    //   2664: instanceof net/minecraft/world/entity/player/Player
    //   2667: ifne -> 2783
    //   2670: aload #7
    //   2672: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2675: ldc_w 'friend_num'
    //   2678: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2681: aload #29
    //   2683: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2686: ldc_w 'friend_num_worker'
    //   2689: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2692: dcmpl
    //   2693: ifne -> 2783
    //   2696: aload #7
    //   2698: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2701: ldc_w 'cnt6'
    //   2704: aload #7
    //   2706: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2709: ldc_w 'cnt6'
    //   2712: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2715: aload #29
    //   2717: instanceof net/minecraft/world/entity/LivingEntity
    //   2720: ifeq -> 2755
    //   2723: aload #29
    //   2725: checkcast net/minecraft/world/entity/LivingEntity
    //   2728: astore #30
    //   2730: aload #30
    //   2732: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2735: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2738: ifeq -> 2755
    //   2741: aload #30
    //   2743: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2746: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2749: invokevirtual m_19564_ : ()I
    //   2752: goto -> 2756
    //   2755: iconst_0
    //   2756: iconst_1
    //   2757: iadd
    //   2758: i2d
    //   2759: ldc2_w 0.1
    //   2762: dmul
    //   2763: dadd
    //   2764: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2767: aload #29
    //   2769: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2772: invokevirtual m_5776_ : ()Z
    //   2775: ifne -> 2783
    //   2778: aload #29
    //   2780: invokevirtual m_146870_ : ()V
    //   2783: goto -> 2608
    //   2786: sipush #400
    //   2789: aload #7
    //   2791: instanceof net/minecraft/world/entity/LivingEntity
    //   2794: ifeq -> 2829
    //   2797: aload #7
    //   2799: checkcast net/minecraft/world/entity/LivingEntity
    //   2802: astore #26
    //   2804: aload #26
    //   2806: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2809: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2812: ifeq -> 2829
    //   2815: aload #26
    //   2817: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2820: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2823: invokevirtual m_19564_ : ()I
    //   2826: goto -> 2830
    //   2829: iconst_0
    //   2830: bipush #40
    //   2832: imul
    //   2833: iadd
    //   2834: i2d
    //   2835: dstore #13
    //   2837: aload_0
    //   2838: instanceof net/minecraft/server/level/ServerLevel
    //   2841: ifeq -> 3237
    //   2844: aload_0
    //   2845: checkcast net/minecraft/server/level/ServerLevel
    //   2848: astore #26
    //   2850: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.UZUMAKI : Lnet/minecraftforge/registries/RegistryObject;
    //   2853: invokevirtual get : ()Ljava/lang/Object;
    //   2856: checkcast net/minecraft/world/entity/EntityType
    //   2859: aload #26
    //   2861: aconst_null
    //   2862: aconst_null
    //   2863: dload #15
    //   2865: dload #19
    //   2867: dload #21
    //   2869: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2872: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   2875: iconst_0
    //   2876: iconst_0
    //   2877: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   2880: astore #27
    //   2882: aload #27
    //   2884: ifnull -> 3237
    //   2887: aload #27
    //   2889: aload_0
    //   2890: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   2895: invokeinterface m_188501_ : ()F
    //   2900: ldc_w 360.0
    //   2903: fmul
    //   2904: invokevirtual m_146922_ : (F)V
    //   2907: aload #7
    //   2909: aload #27
    //   2911: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   2914: aload #27
    //   2916: astore #28
    //   2918: aload #28
    //   2920: aload #7
    //   2922: invokevirtual m_146908_ : ()F
    //   2925: invokevirtual m_146922_ : (F)V
    //   2928: aload #28
    //   2930: aload #7
    //   2932: invokevirtual m_146909_ : ()F
    //   2935: invokevirtual m_146926_ : (F)V
    //   2938: aload #28
    //   2940: aload #28
    //   2942: invokevirtual m_146908_ : ()F
    //   2945: invokevirtual m_5618_ : (F)V
    //   2948: aload #28
    //   2950: aload #28
    //   2952: invokevirtual m_146908_ : ()F
    //   2955: invokevirtual m_5616_ : (F)V
    //   2958: aload #28
    //   2960: aload #28
    //   2962: invokevirtual m_146908_ : ()F
    //   2965: putfield f_19859_ : F
    //   2968: aload #28
    //   2970: aload #28
    //   2972: invokevirtual m_146909_ : ()F
    //   2975: putfield f_19860_ : F
    //   2978: aload #28
    //   2980: instanceof net/minecraft/world/entity/LivingEntity
    //   2983: ifeq -> 3013
    //   2986: aload #28
    //   2988: checkcast net/minecraft/world/entity/LivingEntity
    //   2991: astore #29
    //   2993: aload #29
    //   2995: aload #29
    //   2997: invokevirtual m_146908_ : ()F
    //   3000: putfield f_20884_ : F
    //   3003: aload #29
    //   3005: aload #29
    //   3007: invokevirtual m_146908_ : ()F
    //   3010: putfield f_20886_ : F
    //   3013: aload #27
    //   3015: instanceof net/minecraft/world/entity/LivingEntity
    //   3018: ifeq -> 3055
    //   3021: aload #27
    //   3023: checkcast net/minecraft/world/entity/LivingEntity
    //   3026: astore #28
    //   3028: aload #28
    //   3030: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3033: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   3036: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3039: ifeq -> 3055
    //   3042: aload #28
    //   3044: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   3047: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3050: dload #13
    //   3052: invokevirtual m_22100_ : (D)V
    //   3055: aload #27
    //   3057: instanceof net/minecraft/world/entity/LivingEntity
    //   3060: ifeq -> 3078
    //   3063: aload #27
    //   3065: checkcast net/minecraft/world/entity/LivingEntity
    //   3068: astore #28
    //   3070: aload #28
    //   3072: dload #13
    //   3074: d2f
    //   3075: invokevirtual m_21153_ : (F)V
    //   3078: aload #27
    //   3080: instanceof net/minecraft/world/entity/LivingEntity
    //   3083: ifeq -> 3174
    //   3086: aload #27
    //   3088: checkcast net/minecraft/world/entity/LivingEntity
    //   3091: astore #28
    //   3093: aload #28
    //   3095: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3098: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   3101: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3104: ifeq -> 3174
    //   3107: aload #28
    //   3109: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   3112: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3115: aload #27
    //   3117: instanceof net/minecraft/world/entity/LivingEntity
    //   3120: ifeq -> 3158
    //   3123: aload #27
    //   3125: checkcast net/minecraft/world/entity/LivingEntity
    //   3128: astore #29
    //   3130: aload #29
    //   3132: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3135: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   3138: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3141: ifeq -> 3158
    //   3144: aload #29
    //   3146: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   3149: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3152: invokevirtual m_22115_ : ()D
    //   3155: goto -> 3159
    //   3158: dconst_0
    //   3159: aload #7
    //   3161: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3164: ldc_w 'cnt6'
    //   3167: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3170: dadd
    //   3171: invokevirtual m_22100_ : (D)V
    //   3174: aload #27
    //   3176: instanceof net/minecraft/world/entity/LivingEntity
    //   3179: ifeq -> 3229
    //   3182: aload #27
    //   3184: checkcast net/minecraft/world/entity/LivingEntity
    //   3187: astore #28
    //   3189: aload #28
    //   3191: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3194: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   3197: invokevirtual get : ()Ljava/lang/Object;
    //   3200: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3203: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3206: ifeq -> 3229
    //   3209: aload #28
    //   3211: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   3214: invokevirtual get : ()Ljava/lang/Object;
    //   3217: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3220: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3223: ldc2_w 0.1
    //   3226: invokevirtual m_22100_ : (D)V
    //   3229: aload #26
    //   3231: aload #27
    //   3233: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   3236: pop
    //   3237: aload #7
    //   3239: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3242: ldc 'cnt1'
    //   3244: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3247: ldc2_w 80.0
    //   3250: dcmpg
    //   3251: ifge -> 3650
    //   3254: aload #25
    //   3256: instanceof net/minecraft/world/entity/LivingEntity
    //   3259: ifeq -> 3611
    //   3262: aload #7
    //   3264: instanceof net/minecraft/world/entity/LivingEntity
    //   3267: ifeq -> 3310
    //   3270: aload #7
    //   3272: checkcast net/minecraft/world/entity/LivingEntity
    //   3275: astore #26
    //   3277: aload #26
    //   3279: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3282: invokevirtual m_5776_ : ()Z
    //   3285: ifne -> 3310
    //   3288: aload #26
    //   3290: new net/minecraft/world/effect/MobEffectInstance
    //   3293: dup
    //   3294: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   3297: bipush #40
    //   3299: bipush #20
    //   3301: iconst_0
    //   3302: iconst_0
    //   3303: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   3306: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   3309: pop
    //   3310: aload #7
    //   3312: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3315: ldc 'PRESS_Z'
    //   3317: iconst_0
    //   3318: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3321: aload #25
    //   3323: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3326: ldc 'skill'
    //   3328: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3331: ldc2_w 515.0
    //   3334: dcmpl
    //   3335: ifne -> 3383
    //   3338: aload #25
    //   3340: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3343: ldc 'cnt1'
    //   3345: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3348: ldc2_w 80.0
    //   3351: dcmpg
    //   3352: ifge -> 3369
    //   3355: aload #7
    //   3357: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3360: ldc 'PRESS_Z'
    //   3362: iconst_1
    //   3363: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3366: goto -> 3582
    //   3369: aload #7
    //   3371: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3374: ldc 'PRESS_Z'
    //   3376: iconst_0
    //   3377: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3380: goto -> 3582
    //   3383: aload #25
    //   3385: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaEntity
    //   3388: ifeq -> 3477
    //   3391: aload #25
    //   3393: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3396: ldc 'skill'
    //   3398: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3401: dconst_0
    //   3402: dcmpl
    //   3403: ifne -> 3477
    //   3406: aload #25
    //   3408: instanceof net/minecraft/world/entity/LivingEntity
    //   3411: ifeq -> 3446
    //   3414: aload #25
    //   3416: checkcast net/minecraft/world/entity/LivingEntity
    //   3419: astore #26
    //   3421: aload #26
    //   3423: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   3426: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3429: ifeq -> 3446
    //   3432: aload #26
    //   3434: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   3437: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   3440: invokevirtual m_19564_ : ()I
    //   3443: goto -> 3447
    //   3446: iconst_0
    //   3447: bipush #10
    //   3449: if_icmplt -> 3466
    //   3452: aload #7
    //   3454: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3457: ldc 'PRESS_Z'
    //   3459: iconst_1
    //   3460: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3463: goto -> 3477
    //   3466: aload #7
    //   3468: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3471: ldc 'PRESS_Z'
    //   3473: iconst_0
    //   3474: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3477: aload #25
    //   3479: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3482: ldc 'skill'
    //   3484: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3487: dconst_0
    //   3488: dcmpl
    //   3489: ifne -> 3529
    //   3492: aload #7
    //   3494: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   3497: ldc2_w 10.0
    //   3500: dcmpl
    //   3501: iflt -> 3518
    //   3504: aload #7
    //   3506: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3509: ldc 'PRESS_Z'
    //   3511: iconst_1
    //   3512: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3515: goto -> 3529
    //   3518: aload #7
    //   3520: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3523: ldc 'PRESS_Z'
    //   3525: iconst_0
    //   3526: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3529: aload #25
    //   3531: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3534: ldc 'skill'
    //   3536: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3539: dconst_0
    //   3540: dcmpl
    //   3541: ifle -> 3582
    //   3544: aload #25
    //   3546: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3549: ldc 'PRESS_Z'
    //   3551: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   3554: ifeq -> 3571
    //   3557: aload #7
    //   3559: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3562: ldc 'PRESS_Z'
    //   3564: iconst_1
    //   3565: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3568: goto -> 3582
    //   3571: aload #7
    //   3573: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3576: ldc 'PRESS_Z'
    //   3578: iconst_0
    //   3579: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3582: aload #7
    //   3584: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3587: ldc_w 'cnt2'
    //   3590: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3593: ldc2_w 200.0
    //   3596: dcmpl
    //   3597: iflt -> 3611
    //   3600: aload #7
    //   3602: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3605: ldc 'PRESS_Z'
    //   3607: iconst_0
    //   3608: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3611: aload #7
    //   3613: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3616: ldc 'PRESS_Z'
    //   3618: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   3621: ifeq -> 3650
    //   3624: aload #7
    //   3626: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3629: ldc 'cnt1'
    //   3631: aload #7
    //   3633: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3636: ldc 'cnt1'
    //   3638: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3641: ldc2_w 78.0
    //   3644: invokestatic min : (DD)D
    //   3647: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3650: aload #7
    //   3652: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3655: ldc_w 'x_power'
    //   3658: aload #7
    //   3660: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3663: getfield f_82479_ : D
    //   3666: ldc2_w 3.0
    //   3669: dmul
    //   3670: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3673: aload #7
    //   3675: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3678: ldc_w 'y_power'
    //   3681: aload #7
    //   3683: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3686: getfield f_82480_ : D
    //   3689: ldc2_w 3.0
    //   3692: dmul
    //   3693: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3696: aload #7
    //   3698: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3701: ldc_w 'z_power'
    //   3704: aload #7
    //   3706: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3709: getfield f_82481_ : D
    //   3712: ldc2_w 3.0
    //   3715: dmul
    //   3716: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3719: aload #7
    //   3721: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3724: ldc 'cnt1'
    //   3726: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3729: ldc2_w 90.0
    //   3732: dcmpl
    //   3733: ifne -> 3821
    //   3736: aload #7
    //   3738: instanceof net/minecraft/world/entity/LivingEntity
    //   3741: ifeq -> 3760
    //   3744: aload #7
    //   3746: checkcast net/minecraft/world/entity/LivingEntity
    //   3749: astore #26
    //   3751: aload #26
    //   3753: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   3756: iconst_1
    //   3757: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   3760: aload #7
    //   3762: instanceof net/minecraft/world/entity/LivingEntity
    //   3765: ifeq -> 3815
    //   3768: aload #7
    //   3770: checkcast net/minecraft/world/entity/LivingEntity
    //   3773: astore #26
    //   3775: aload #26
    //   3777: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3780: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   3783: invokevirtual get : ()Ljava/lang/Object;
    //   3786: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3789: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3792: ifeq -> 3815
    //   3795: aload #26
    //   3797: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   3800: invokevirtual get : ()Ljava/lang/Object;
    //   3803: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3806: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3809: ldc2_w -7.0
    //   3812: invokevirtual m_22100_ : (D)V
    //   3815: aload_0
    //   3816: aload #7
    //   3818: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   3821: aload #7
    //   3823: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3826: ldc 'cnt1'
    //   3828: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3831: ldc2_w 100.0
    //   3834: dcmpl
    //   3835: ifle -> 3849
    //   3838: aload #7
    //   3840: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3843: ldc 'skill'
    //   3845: dconst_0
    //   3846: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3849: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #40	-> 0
    //   #41	-> 5
    //   #42	-> 6
    //   #43	-> 10
    //   #44	-> 13
    //   #45	-> 16
    //   #46	-> 19
    //   #47	-> 22
    //   #48	-> 25
    //   #49	-> 28
    //   #50	-> 31
    //   #51	-> 34
    //   #52	-> 37
    //   #53	-> 63
    //   #54	-> 71
    //   #55	-> 78
    //   #56	-> 96
    //   #57	-> 103
    //   #59	-> 114
    //   #60	-> 131
    //   #61	-> 153
    //   #62	-> 161
    //   #63	-> 174
    //   #66	-> 190
    //   #67	-> 203
    //   #71	-> 216
    //   #72	-> 220
    //   #73	-> 239
    //   #74	-> 290
    //   #73	-> 318
    //   #78	-> 322
    //   #79	-> 356
    //   #81	-> 369
    //   #82	-> 403
    //   #83	-> 425
    //   #84	-> 439
    //   #85	-> 445
    //   #86	-> 456
    //   #87	-> 486
    //   #88	-> 525
    //   #89	-> 555
    //   #90	-> 567
    //   #91	-> 579
    //   #92	-> 591
    //   #93	-> 617
    //   #94	-> 638
    //   #95	-> 655
    //   #96	-> 663
    //   #97	-> 689
    //   #99	-> 711
    //   #100	-> 746
    //   #101	-> 766
    //   #102	-> 772
    //   #103	-> 788
    //   #104	-> 801
    //   #105	-> 846
    //   #106	-> 859
    //   #107	-> 904
    //   #108	-> 920
    //   #110	-> 932
    //   #111	-> 963
    //   #116	-> 984
    //   #117	-> 1010
    //   #118	-> 1051
    //   #119	-> 1077
    //   #120	-> 1104
    //   #121	-> 1117
    //   #122	-> 1125
    //   #124	-> 1169
    //   #127	-> 1207
    //   #128	-> 1220
    //   #129	-> 1228
    //   #131	-> 1270
    //   #134	-> 1306
    //   #135	-> 1319
    //   #136	-> 1327
    //   #138	-> 1371
    //   #141	-> 1409
    //   #143	-> 1433
    //   #144	-> 1446
    //   #145	-> 1478
    //   #146	-> 1509
    //   #147	-> 1516
    //   #148	-> 1538
    //   #149	-> 1564
    //   #150	-> 1577
    //   #151	-> 1610
    //   #152	-> 1659
    //   #150	-> 1668
    //   #156	-> 1672
    //   #157	-> 1675
    //   #161	-> 1678
    //   #162	-> 1702
    //   #163	-> 1718
    //   #164	-> 1730
    //   #165	-> 1738
    //   #166	-> 1741
    //   #168	-> 1744
    //   #169	-> 1748
    //   #170	-> 1767
    //   #171	-> 1784
    //   #172	-> 1828
    //   #173	-> 1846
    //   #170	-> 1869
    //   #176	-> 1873
    //   #177	-> 1876
    //   #178	-> 1887
    //   #179	-> 1893
    //   #180	-> 1905
    //   #181	-> 1920
    //   #183	-> 1923
    //   #184	-> 1935
    //   #185	-> 1948
    //   #186	-> 1951
    //   #187	-> 1976
    //   #189	-> 1980
    //   #190	-> 1995
    //   #191	-> 2027
    //   #192	-> 2058
    //   #193	-> 2065
    //   #194	-> 2106
    //   #195	-> 2130
    //   #196	-> 2138
    //   #195	-> 2140
    //   #196	-> 2149
    //   #195	-> 2198
    //   #198	-> 2201
    //   #199	-> 2205
    //   #200	-> 2224
    //   #201	-> 2241
    //   #202	-> 2249
    //   #201	-> 2304
    //   #206	-> 2308
    //   #207	-> 2319
    //   #210	-> 2324
    //   #213	-> 2327
    //   #215	-> 2330
    //   #216	-> 2341
    //   #217	-> 2357
    //   #177	-> 2374
    //   #221	-> 2380
    //   #222	-> 2383
    //   #227	-> 2404
    //   #229	-> 2417
    //   #230	-> 2429
    //   #231	-> 2437
    //   #232	-> 2449
    //   #233	-> 2459
    //   #234	-> 2481
    //   #237	-> 2494
    //   #238	-> 2506
    //   #239	-> 2518
    //   #240	-> 2530
    //   #242	-> 2554
    //   #243	-> 2567
    //   #244	-> 2599
    //   #245	-> 2630
    //   #246	-> 2637
    //   #247	-> 2645
    //   #249	-> 2648
    //   #250	-> 2670
    //   #251	-> 2696
    //   #252	-> 2704
    //   #251	-> 2706
    //   #252	-> 2715
    //   #251	-> 2764
    //   #253	-> 2767
    //   #254	-> 2778
    //   #258	-> 2783
    //   #261	-> 2786
    //   #262	-> 2837
    //   #263	-> 2850
    //   #264	-> 2882
    //   #265	-> 2887
    //   #266	-> 2907
    //   #268	-> 2914
    //   #269	-> 2918
    //   #270	-> 2928
    //   #271	-> 2938
    //   #272	-> 2948
    //   #273	-> 2958
    //   #274	-> 2968
    //   #275	-> 2978
    //   #276	-> 2993
    //   #277	-> 3003
    //   #280	-> 3013
    //   #281	-> 3042
    //   #282	-> 3055
    //   #283	-> 3070
    //   #284	-> 3078
    //   #285	-> 3107
    //   #286	-> 3115
    //   #287	-> 3161
    //   #285	-> 3171
    //   #288	-> 3174
    //   #289	-> 3209
    //   #290	-> 3229
    //   #295	-> 3237
    //   #296	-> 3254
    //   #297	-> 3262
    //   #298	-> 3288
    //   #299	-> 3310
    //   #300	-> 3321
    //   #301	-> 3338
    //   #302	-> 3355
    //   #304	-> 3369
    //   #307	-> 3383
    //   #308	-> 3391
    //   #309	-> 3406
    //   #310	-> 3452
    //   #312	-> 3466
    //   #316	-> 3477
    //   #317	-> 3492
    //   #318	-> 3504
    //   #320	-> 3518
    //   #323	-> 3529
    //   #324	-> 3544
    //   #325	-> 3557
    //   #327	-> 3571
    //   #331	-> 3582
    //   #332	-> 3600
    //   #335	-> 3611
    //   #336	-> 3624
    //   #339	-> 3650
    //   #340	-> 3673
    //   #341	-> 3696
    //   #342	-> 3719
    //   #343	-> 3736
    //   #344	-> 3751
    //   #345	-> 3760
    //   #346	-> 3795
    //   #347	-> 3815
    //   #349	-> 3821
    //   #350	-> 3838
    //   #353	-> 3849
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   52	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   220	102	26	_ent	Lnet/minecraft/world/entity/Entity;
    //   606	32	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   678	33	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   726	40	26	_livingEntity38	Lnet/minecraft/world/entity/LivingEntity;
    //   801	45	26	_level	Lnet/minecraft/server/level/ServerLevel;
    //   859	45	26	_level	Lnet/minecraft/server/level/ServerLevel;
    //   963	21	26	_setval	D
    //   999	52	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1066	38	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1117	90	26	_level	Lnet/minecraft/world/level/Level;
    //   1220	86	26	_level	Lnet/minecraft/world/level/Level;
    //   1319	90	26	_level	Lnet/minecraft/world/level/Level;
    //   1577	95	30	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1509	163	29	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1446	229	26	_center	Lnet/minecraft/world/phys/Vec3;
    //   1478	197	27	_entfound	Ljava/util/List;
    //   1748	125	26	_ent	Lnet/minecraft/world/entity/Entity;
    //   2164	25	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2205	103	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   2058	266	32	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1995	332	29	_center	Lnet/minecraft/world/phys/Vec3;
    //   2027	300	30	_entfound	Ljava/util/List;
    //   1951	379	28	_worldorig	Lnet/minecraft/world/level/LevelAccessor;
    //   1948	382	27	_origLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1879	501	26	index0	I
    //   2383	21	26	_setval	Z
    //   2730	25	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2630	153	29	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   2567	219	26	_center	Lnet/minecraft/world/phys/Vec3;
    //   2599	187	27	_entfound	Ljava/util/List;
    //   2804	25	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2993	20	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2918	95	28	_ent	Lnet/minecraft/world/entity/Entity;
    //   3028	27	28	_livingEntity121	Lnet/minecraft/world/entity/LivingEntity;
    //   3070	8	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3130	28	29	_livingEntity125	Lnet/minecraft/world/entity/LivingEntity;
    //   3093	81	28	_livingEntity128	Lnet/minecraft/world/entity/LivingEntity;
    //   3189	40	28	_livingEntity130	Lnet/minecraft/world/entity/LivingEntity;
    //   2882	355	27	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   2850	387	26	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   3277	33	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3421	25	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3751	9	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3775	40	26	_livingEntity165	Lnet/minecraft/world/entity/LivingEntity;
    //   0	3850	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3850	1	x	D
    //   0	3850	3	y	D
    //   0	3850	5	z	D
    //   0	3850	7	entity	Lnet/minecraft/world/entity/Entity;
    //   10	3840	8	STR1	Ljava/lang/String;
    //   13	3837	9	distance	D
    //   16	3834	11	num1	D
    //   19	3831	13	HP	D
    //   22	3828	15	x_pos	D
    //   25	3825	17	pitch	D
    //   28	3822	19	y_pos	D
    //   31	3819	21	z_pos	D
    //   34	3816	23	yaw	D
    //   37	3813	25	target_entity	Lnet/minecraft/world/entity/Entity;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1478	197	27	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
    //   2027	300	30	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
    //   2599	187	27	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillUzumakiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */