package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class Crystal3Procedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: dconst_0
    //   8: dstore_3
    //   9: dconst_0
    //   10: dstore #5
    //   12: dconst_0
    //   13: dstore #7
    //   15: dconst_0
    //   16: dstore #9
    //   18: dconst_0
    //   19: dstore #11
    //   21: dconst_0
    //   22: dstore #13
    //   24: dconst_0
    //   25: dstore #15
    //   27: dconst_0
    //   28: dstore #17
    //   30: dconst_0
    //   31: dstore #19
    //   33: dconst_0
    //   34: dstore #21
    //   36: dconst_0
    //   37: dstore #23
    //   39: dconst_0
    //   40: dstore #25
    //   42: dconst_0
    //   43: dstore #27
    //   45: dconst_0
    //   46: dstore #29
    //   48: dconst_0
    //   49: dstore #31
    //   51: dconst_0
    //   52: dstore #33
    //   54: aconst_null
    //   55: astore #35
    //   57: ldc ''
    //   59: astore #36
    //   61: aload_1
    //   62: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   65: ldc 'cnt2'
    //   67: aload_1
    //   68: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   71: ldc 'cnt2'
    //   73: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   76: dconst_1
    //   77: dadd
    //   78: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   81: aload_1
    //   82: instanceof net/minecraft/world/entity/LivingEntity
    //   85: ifeq -> 140
    //   88: aload_1
    //   89: checkcast net/minecraft/world/entity/LivingEntity
    //   92: astore #37
    //   94: aload #37
    //   96: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   99: invokevirtual m_5776_ : ()Z
    //   102: ifne -> 140
    //   105: aload #37
    //   107: new net/minecraft/world/effect/MobEffectInstance
    //   110: dup
    //   111: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   114: invokevirtual get : ()Ljava/lang/Object;
    //   117: checkcast net/minecraft/world/effect/MobEffect
    //   120: aload_1
    //   121: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   124: ldc 'COOLDOWN_TICKS'
    //   126: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   129: d2i
    //   130: iconst_0
    //   131: iconst_0
    //   132: iconst_0
    //   133: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   136: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   139: pop
    //   140: dconst_1
    //   141: aload_1
    //   142: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   145: ldc 'cnt6'
    //   147: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   150: ldc2_w 0.1
    //   153: dmul
    //   154: dadd
    //   155: dstore_3
    //   156: aload_1
    //   157: instanceof net/minecraft/world/entity/Mob
    //   160: ifeq -> 177
    //   163: aload_1
    //   164: checkcast net/minecraft/world/entity/Mob
    //   167: astore #37
    //   169: aload #37
    //   171: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   174: goto -> 178
    //   177: aconst_null
    //   178: astore #35
    //   180: aload #35
    //   182: instanceof net/minecraft/world/entity/LivingEntity
    //   185: ifeq -> 218
    //   188: aload #35
    //   190: invokevirtual m_20185_ : ()D
    //   193: aload #35
    //   195: invokevirtual m_20186_ : ()D
    //   198: aload #35
    //   200: invokevirtual m_20206_ : ()F
    //   203: f2d
    //   204: ldc2_w 0.5
    //   207: dmul
    //   208: dadd
    //   209: aload #35
    //   211: invokevirtual m_20189_ : ()D
    //   214: aload_1
    //   215: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   218: aload_1
    //   219: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   222: ldc 'cnt1'
    //   224: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   227: dconst_0
    //   228: dcmpg
    //   229: ifgt -> 1088
    //   232: aload_1
    //   233: invokevirtual m_146908_ : ()F
    //   236: ldc 90.0
    //   238: fadd
    //   239: f2d
    //   240: invokestatic toRadians : (D)D
    //   243: dstore #21
    //   245: aload_1
    //   246: invokevirtual m_146909_ : ()F
    //   249: f2d
    //   250: invokestatic toRadians : (D)D
    //   253: dstore #9
    //   255: aload_1
    //   256: invokevirtual m_20185_ : ()D
    //   259: dload #21
    //   261: invokestatic cos : (D)D
    //   264: dload #9
    //   266: invokestatic cos : (D)D
    //   269: dmul
    //   270: ldc2_w 1.5
    //   273: aload_1
    //   274: invokevirtual m_20205_ : ()F
    //   277: f2d
    //   278: dadd
    //   279: dmul
    //   280: dadd
    //   281: dstore #13
    //   283: aload_1
    //   284: invokevirtual m_20186_ : ()D
    //   287: aload_1
    //   288: invokevirtual m_20206_ : ()F
    //   291: f2d
    //   292: ldc2_w 0.6
    //   295: dmul
    //   296: dadd
    //   297: dload #9
    //   299: invokestatic sin : (D)D
    //   302: ldc2_w -1.0
    //   305: dmul
    //   306: ldc2_w 1.5
    //   309: aload_1
    //   310: invokevirtual m_20205_ : ()F
    //   313: f2d
    //   314: dadd
    //   315: dmul
    //   316: dadd
    //   317: dstore #31
    //   319: aload_1
    //   320: invokevirtual m_20189_ : ()D
    //   323: dload #21
    //   325: invokestatic sin : (D)D
    //   328: dload #9
    //   330: invokestatic cos : (D)D
    //   333: dmul
    //   334: ldc2_w 1.5
    //   337: aload_1
    //   338: invokevirtual m_20205_ : ()F
    //   341: f2d
    //   342: dadd
    //   343: dmul
    //   344: dadd
    //   345: dstore #15
    //   347: aload_1
    //   348: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   351: ldc 'cnt6'
    //   353: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   356: ldc2_w 5.0
    //   359: dcmpl
    //   360: iflt -> 407
    //   363: aload_0
    //   364: instanceof net/minecraft/server/level/ServerLevel
    //   367: ifeq -> 404
    //   370: aload_0
    //   371: checkcast net/minecraft/server/level/ServerLevel
    //   374: astore #37
    //   376: aload #37
    //   378: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   381: dload #13
    //   383: dload #31
    //   385: dload #15
    //   387: iconst_2
    //   388: ldc2_w 0.1
    //   391: ldc2_w 0.1
    //   394: ldc2_w 0.1
    //   397: ldc2_w 0.2
    //   400: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   403: pop
    //   404: goto -> 746
    //   407: aload_1
    //   408: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   411: ldc 'cnt6'
    //   413: aload_1
    //   414: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   417: ldc 'cnt6'
    //   419: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   422: ldc2_w 0.1
    //   425: dadd
    //   426: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   429: aload_1
    //   430: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   433: ldc 'cnt6'
    //   435: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   438: ldc2_w 5.0
    //   441: dcmpl
    //   442: iflt -> 603
    //   445: aload_1
    //   446: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   449: ldc 'cnt6'
    //   451: ldc2_w 5.0
    //   454: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   457: aload_0
    //   458: instanceof net/minecraft/server/level/ServerLevel
    //   461: ifeq -> 499
    //   464: aload_0
    //   465: checkcast net/minecraft/server/level/ServerLevel
    //   468: astore #37
    //   470: aload #37
    //   472: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   475: dload #13
    //   477: dload #31
    //   479: dload #15
    //   481: bipush #10
    //   483: ldc2_w 0.1
    //   486: ldc2_w 0.1
    //   489: ldc2_w 0.1
    //   492: ldc2_w 0.5
    //   495: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   498: pop
    //   499: aload_0
    //   500: instanceof net/minecraft/world/level/Level
    //   503: ifeq -> 600
    //   506: aload_0
    //   507: checkcast net/minecraft/world/level/Level
    //   510: astore #37
    //   512: aload #37
    //   514: invokevirtual m_5776_ : ()Z
    //   517: ifne -> 563
    //   520: aload #37
    //   522: aconst_null
    //   523: dload #13
    //   525: dload #31
    //   527: dload #15
    //   529: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   532: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   535: new net/minecraft/resources/ResourceLocation
    //   538: dup
    //   539: ldc 'entity.generic.explode'
    //   541: invokespecial <init> : (Ljava/lang/String;)V
    //   544: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   549: checkcast net/minecraft/sounds/SoundEvent
    //   552: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   555: fconst_1
    //   556: fconst_1
    //   557: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   560: goto -> 600
    //   563: aload #37
    //   565: dload #13
    //   567: dload #31
    //   569: dload #15
    //   571: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   574: new net/minecraft/resources/ResourceLocation
    //   577: dup
    //   578: ldc 'entity.generic.explode'
    //   580: invokespecial <init> : (Ljava/lang/String;)V
    //   583: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   588: checkcast net/minecraft/sounds/SoundEvent
    //   591: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   594: fconst_1
    //   595: fconst_1
    //   596: iconst_0
    //   597: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   600: goto -> 644
    //   603: aload_0
    //   604: instanceof net/minecraft/server/level/ServerLevel
    //   607: ifeq -> 644
    //   610: aload_0
    //   611: checkcast net/minecraft/server/level/ServerLevel
    //   614: astore #37
    //   616: aload #37
    //   618: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   621: dload #13
    //   623: dload #31
    //   625: dload #15
    //   627: iconst_2
    //   628: ldc2_w 0.1
    //   631: ldc2_w 0.1
    //   634: ldc2_w 0.1
    //   637: ldc2_w 0.1
    //   640: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   643: pop
    //   644: aload_1
    //   645: instanceof net/minecraft/world/entity/player/Player
    //   648: ifeq -> 701
    //   651: aload_1
    //   652: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   655: aconst_null
    //   656: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   659: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   662: dup
    //   663: invokespecial <init> : ()V
    //   666: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   669: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   672: getfield PlayerCursePowerChange : D
    //   675: dconst_1
    //   676: dsub
    //   677: dstore #37
    //   679: aload_1
    //   680: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   683: aconst_null
    //   684: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   687: dload #37
    //   689: aload_1
    //   690: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   695: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   698: goto -> 746
    //   701: aload_1
    //   702: instanceof net/minecraft/world/entity/LivingEntity
    //   705: ifeq -> 746
    //   708: aload_1
    //   709: checkcast net/minecraft/world/entity/LivingEntity
    //   712: astore #37
    //   714: aload #37
    //   716: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   719: invokevirtual m_5776_ : ()Z
    //   722: ifne -> 746
    //   725: aload #37
    //   727: new net/minecraft/world/effect/MobEffectInstance
    //   730: dup
    //   731: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   734: bipush #10
    //   736: iconst_4
    //   737: iconst_0
    //   738: iconst_0
    //   739: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   742: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   745: pop
    //   746: aload #35
    //   748: instanceof net/minecraft/world/entity/LivingEntity
    //   751: ifeq -> 877
    //   754: aload_1
    //   755: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   758: ldc_w 'PRESS_Z'
    //   761: iconst_0
    //   762: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   765: aload_0
    //   766: aload_1
    //   767: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   770: ldc2_w 8.0
    //   773: dcmpl
    //   774: ifle -> 850
    //   777: aload #35
    //   779: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   782: ldc_w 'skill'
    //   785: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   788: dconst_0
    //   789: dcmpl
    //   790: ifeq -> 839
    //   793: aload #35
    //   795: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   798: ldc_w 'skill'
    //   801: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   804: dconst_0
    //   805: dcmpl
    //   806: ifeq -> 823
    //   809: aload #35
    //   811: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   814: ldc_w 'attack'
    //   817: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   820: ifne -> 839
    //   823: aload #35
    //   825: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   828: ldc_w 'Damage'
    //   831: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   834: dconst_0
    //   835: dcmpl
    //   836: ifne -> 850
    //   839: aload_1
    //   840: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   843: ldc_w 'PRESS_Z'
    //   846: iconst_1
    //   847: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   850: aload_1
    //   851: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   854: ldc 'cnt6'
    //   856: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   859: ldc2_w 5.0
    //   862: dcmpl
    //   863: iflt -> 877
    //   866: aload_1
    //   867: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   870: ldc_w 'PRESS_Z'
    //   873: iconst_0
    //   874: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   877: aload_1
    //   878: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   881: ldc_w 'PRESS_Z'
    //   884: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   887: ifeq -> 915
    //   890: aload_1
    //   891: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   894: ldc 'cnt2'
    //   896: aload_1
    //   897: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   900: ldc 'cnt2'
    //   902: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   905: dconst_0
    //   906: invokestatic min : (DD)D
    //   909: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   912: goto -> 1088
    //   915: aload_1
    //   916: instanceof net/minecraft/world/entity/LivingEntity
    //   919: ifeq -> 937
    //   922: aload_1
    //   923: checkcast net/minecraft/world/entity/LivingEntity
    //   926: astore #37
    //   928: aload #37
    //   930: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   933: iconst_1
    //   934: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   937: aload_1
    //   938: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   941: ldc_w 'x_pos'
    //   944: aload_1
    //   945: invokevirtual m_20185_ : ()D
    //   948: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   951: aload_1
    //   952: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   955: ldc_w 'y_pos'
    //   958: aload_1
    //   959: invokevirtual m_20186_ : ()D
    //   962: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   965: aload_1
    //   966: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   969: ldc_w 'z_pos'
    //   972: aload_1
    //   973: invokevirtual m_20189_ : ()D
    //   976: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   979: aload_1
    //   980: instanceof net/minecraft/world/entity/LivingEntity
    //   983: ifeq -> 1032
    //   986: aload_1
    //   987: checkcast net/minecraft/world/entity/LivingEntity
    //   990: astore #37
    //   992: aload #37
    //   994: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   997: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1000: invokevirtual get : ()Ljava/lang/Object;
    //   1003: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1006: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1009: ifeq -> 1032
    //   1012: aload #37
    //   1014: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1017: invokevirtual get : ()Ljava/lang/Object;
    //   1020: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1023: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1026: ldc2_w 4.0
    //   1029: invokevirtual m_22100_ : (D)V
    //   1032: aload_1
    //   1033: instanceof net/minecraft/world/entity/LivingEntity
    //   1036: ifeq -> 1083
    //   1039: aload_1
    //   1040: checkcast net/minecraft/world/entity/LivingEntity
    //   1043: astore #37
    //   1045: aload #37
    //   1047: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1050: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1053: invokevirtual get : ()Ljava/lang/Object;
    //   1056: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1059: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1062: ifeq -> 1083
    //   1065: aload #37
    //   1067: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1070: invokevirtual get : ()Ljava/lang/Object;
    //   1073: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1076: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1079: dconst_0
    //   1080: invokevirtual m_22100_ : (D)V
    //   1083: aload_0
    //   1084: aload_1
    //   1085: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1088: aload_1
    //   1089: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1092: ldc 'cnt2'
    //   1094: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1097: dconst_0
    //   1098: dcmpl
    //   1099: ifle -> 2245
    //   1102: aload_1
    //   1103: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1106: ldc 'cnt2'
    //   1108: dconst_0
    //   1109: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1112: aload_1
    //   1113: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1116: ldc 'cnt1'
    //   1118: aload_1
    //   1119: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1122: ldc 'cnt1'
    //   1124: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1127: dconst_1
    //   1128: dadd
    //   1129: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1132: ldc2_w 6.0
    //   1135: dstore #33
    //   1137: iconst_0
    //   1138: istore #37
    //   1140: iload #37
    //   1142: bipush #8
    //   1144: if_icmpge -> 1488
    //   1147: aload_1
    //   1148: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1151: new net/minecraft/world/level/ClipContext
    //   1154: dup
    //   1155: aload_1
    //   1156: fconst_1
    //   1157: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1160: aload_1
    //   1161: fconst_1
    //   1162: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1165: aload_1
    //   1166: fconst_1
    //   1167: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1170: dload #33
    //   1172: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1175: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1178: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   1181: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1184: aload_1
    //   1185: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1188: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1191: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1194: invokevirtual m_123341_ : ()I
    //   1197: i2d
    //   1198: dstore #13
    //   1200: aload_1
    //   1201: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1204: new net/minecraft/world/level/ClipContext
    //   1207: dup
    //   1208: aload_1
    //   1209: fconst_1
    //   1210: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1213: aload_1
    //   1214: fconst_1
    //   1215: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1218: aload_1
    //   1219: fconst_1
    //   1220: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1223: dload #33
    //   1225: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1228: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1231: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   1234: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1237: aload_1
    //   1238: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1241: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1244: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1247: invokevirtual m_123342_ : ()I
    //   1250: i2d
    //   1251: dstore #31
    //   1253: aload_1
    //   1254: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1257: new net/minecraft/world/level/ClipContext
    //   1260: dup
    //   1261: aload_1
    //   1262: fconst_1
    //   1263: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1266: aload_1
    //   1267: fconst_1
    //   1268: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1271: aload_1
    //   1272: fconst_1
    //   1273: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1276: dload #33
    //   1278: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1281: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1284: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   1287: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1290: aload_1
    //   1291: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1294: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1297: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1300: invokevirtual m_123343_ : ()I
    //   1303: i2d
    //   1304: dstore #15
    //   1306: new net/minecraft/world/phys/Vec3
    //   1309: dup
    //   1310: dload #13
    //   1312: dload #31
    //   1314: dload #15
    //   1316: invokespecial <init> : (DDD)V
    //   1319: astore #38
    //   1321: aload_0
    //   1322: ldc net/minecraft/world/entity/Entity
    //   1324: new net/minecraft/world/phys/AABB
    //   1327: dup
    //   1328: aload #38
    //   1330: aload #38
    //   1332: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1335: ldc2_w 6.0
    //   1338: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1341: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1346: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1351: astore #39
    //   1353: aload #39
    //   1355: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1360: astore #40
    //   1362: aload #40
    //   1364: invokeinterface hasNext : ()Z
    //   1369: ifeq -> 1467
    //   1372: aload #40
    //   1374: invokeinterface next : ()Ljava/lang/Object;
    //   1379: checkcast net/minecraft/world/entity/Entity
    //   1382: astore #41
    //   1384: aload_1
    //   1385: aload #41
    //   1387: if_acmpeq -> 1464
    //   1390: aload_0
    //   1391: aload_1
    //   1392: aload #41
    //   1394: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1397: ifeq -> 1464
    //   1400: aload #41
    //   1402: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1405: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1408: new net/minecraft/resources/ResourceLocation
    //   1411: dup
    //   1412: ldc_w 'forge:ranged_ammo'
    //   1415: invokespecial <init> : (Ljava/lang/String;)V
    //   1418: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1421: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1424: ifne -> 1464
    //   1427: iconst_1
    //   1428: istore_2
    //   1429: aload #41
    //   1431: invokevirtual m_20185_ : ()D
    //   1434: dstore #13
    //   1436: aload #41
    //   1438: invokevirtual m_20186_ : ()D
    //   1441: aload #41
    //   1443: invokevirtual m_20206_ : ()F
    //   1446: f2d
    //   1447: ldc2_w 0.5
    //   1450: dmul
    //   1451: dadd
    //   1452: dstore #31
    //   1454: aload #41
    //   1456: invokevirtual m_20189_ : ()D
    //   1459: dstore #15
    //   1461: goto -> 1467
    //   1464: goto -> 1362
    //   1467: iload_2
    //   1468: ifeq -> 1474
    //   1471: goto -> 1488
    //   1474: dload #33
    //   1476: ldc2_w 6.0
    //   1479: dadd
    //   1480: dstore #33
    //   1482: iinc #37, 1
    //   1485: goto -> 1140
    //   1488: aload_1
    //   1489: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1492: ldc_w 'x_pos'
    //   1495: dload #13
    //   1497: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1500: aload_1
    //   1501: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1504: ldc_w 'y_pos'
    //   1507: dload #31
    //   1509: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1512: aload_1
    //   1513: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1516: ldc_w 'z_pos'
    //   1519: dload #15
    //   1521: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1524: bipush #20
    //   1526: aload_1
    //   1527: instanceof net/minecraft/world/entity/LivingEntity
    //   1530: ifeq -> 1564
    //   1533: aload_1
    //   1534: checkcast net/minecraft/world/entity/LivingEntity
    //   1537: astore #37
    //   1539: aload #37
    //   1541: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1544: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1547: ifeq -> 1564
    //   1550: aload #37
    //   1552: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1555: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1558: invokevirtual m_19564_ : ()I
    //   1561: goto -> 1565
    //   1564: iconst_0
    //   1565: iconst_4
    //   1566: imul
    //   1567: iadd
    //   1568: i2d
    //   1569: dstore #11
    //   1571: ldc2_w 6.5
    //   1574: dconst_1
    //   1575: aload_1
    //   1576: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1579: ldc 'cnt6'
    //   1581: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1584: ldc2_w 0.1
    //   1587: dmul
    //   1588: dadd
    //   1589: dmul
    //   1590: dstore #23
    //   1592: iconst_0
    //   1593: istore #37
    //   1595: iload #37
    //   1597: iconst_1
    //   1598: if_icmpge -> 2115
    //   1601: aload_1
    //   1602: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1605: ldc_w 'x_pos'
    //   1608: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1611: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1614: ldc2_w -8.0
    //   1617: ldc2_w 8.0
    //   1620: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1623: dadd
    //   1624: dstore #13
    //   1626: aload_1
    //   1627: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1630: ldc_w 'y_pos'
    //   1633: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1636: ldc2_w 16.0
    //   1639: dadd
    //   1640: dstore #31
    //   1642: aload_1
    //   1643: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1646: ldc_w 'z_pos'
    //   1649: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1652: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1655: ldc2_w -8.0
    //   1658: ldc2_w 8.0
    //   1661: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1664: dadd
    //   1665: dstore #15
    //   1667: aload_1
    //   1668: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade112Entity
    //   1671: ifeq -> 1688
    //   1674: aload_1
    //   1675: checkcast net/mcreator/jujutsucraft/entity/CursedSpiritGrade112Entity
    //   1678: astore #38
    //   1680: aload #38
    //   1682: invokevirtual getTexture : ()Ljava/lang/String;
    //   1685: goto -> 1691
    //   1688: ldc_w 'null'
    //   1691: astore #36
    //   1693: aload_0
    //   1694: instanceof net/minecraft/server/level/ServerLevel
    //   1697: ifeq -> 2109
    //   1700: aload_0
    //   1701: checkcast net/minecraft/server/level/ServerLevel
    //   1704: astore #38
    //   1706: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_CRYSTAL : Lnet/minecraftforge/registries/RegistryObject;
    //   1709: invokevirtual get : ()Ljava/lang/Object;
    //   1712: checkcast net/minecraft/world/entity/EntityType
    //   1715: aload #38
    //   1717: aconst_null
    //   1718: aconst_null
    //   1719: dload #13
    //   1721: dload #31
    //   1723: dload #15
    //   1725: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1728: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1731: iconst_0
    //   1732: iconst_0
    //   1733: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1736: astore #39
    //   1738: aload #39
    //   1740: ifnull -> 2109
    //   1743: aload #39
    //   1745: aload_0
    //   1746: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1751: invokeinterface m_188501_ : ()F
    //   1756: ldc_w 360.0
    //   1759: fmul
    //   1760: invokevirtual m_146922_ : (F)V
    //   1763: aload_1
    //   1764: aload #39
    //   1766: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1769: aload #39
    //   1771: astore #40
    //   1773: aload #40
    //   1775: aload_1
    //   1776: invokevirtual m_146908_ : ()F
    //   1779: invokevirtual m_146922_ : (F)V
    //   1782: aload #40
    //   1784: aload_1
    //   1785: invokevirtual m_146909_ : ()F
    //   1788: invokevirtual m_146926_ : (F)V
    //   1791: aload #40
    //   1793: aload #40
    //   1795: invokevirtual m_146908_ : ()F
    //   1798: invokevirtual m_5618_ : (F)V
    //   1801: aload #40
    //   1803: aload #40
    //   1805: invokevirtual m_146908_ : ()F
    //   1808: invokevirtual m_5616_ : (F)V
    //   1811: aload #40
    //   1813: aload #40
    //   1815: invokevirtual m_146908_ : ()F
    //   1818: putfield f_19859_ : F
    //   1821: aload #40
    //   1823: aload #40
    //   1825: invokevirtual m_146909_ : ()F
    //   1828: putfield f_19860_ : F
    //   1831: aload #40
    //   1833: instanceof net/minecraft/world/entity/LivingEntity
    //   1836: ifeq -> 1866
    //   1839: aload #40
    //   1841: checkcast net/minecraft/world/entity/LivingEntity
    //   1844: astore #41
    //   1846: aload #41
    //   1848: aload #41
    //   1850: invokevirtual m_146908_ : ()F
    //   1853: putfield f_20884_ : F
    //   1856: aload #41
    //   1858: aload #41
    //   1860: invokevirtual m_146908_ : ()F
    //   1863: putfield f_20886_ : F
    //   1866: aload #39
    //   1868: instanceof net/minecraft/world/entity/LivingEntity
    //   1871: ifeq -> 1908
    //   1874: aload #39
    //   1876: checkcast net/minecraft/world/entity/LivingEntity
    //   1879: astore #40
    //   1881: aload #40
    //   1883: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1886: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1889: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1892: ifeq -> 1908
    //   1895: aload #40
    //   1897: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1900: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1903: dload #11
    //   1905: invokevirtual m_22100_ : (D)V
    //   1908: aload #39
    //   1910: instanceof net/minecraft/world/entity/LivingEntity
    //   1913: ifeq -> 1931
    //   1916: aload #39
    //   1918: checkcast net/minecraft/world/entity/LivingEntity
    //   1921: astore #40
    //   1923: aload #40
    //   1925: dload #11
    //   1927: d2f
    //   1928: invokevirtual m_21153_ : (F)V
    //   1931: aload #39
    //   1933: instanceof net/minecraft/world/entity/LivingEntity
    //   1936: ifeq -> 1986
    //   1939: aload #39
    //   1941: checkcast net/minecraft/world/entity/LivingEntity
    //   1944: astore #40
    //   1946: aload #40
    //   1948: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1951: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1954: invokevirtual get : ()Ljava/lang/Object;
    //   1957: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1960: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1963: ifeq -> 1986
    //   1966: aload #40
    //   1968: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1971: invokevirtual get : ()Ljava/lang/Object;
    //   1974: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1977: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1980: ldc2_w 4.0
    //   1983: invokevirtual m_22100_ : (D)V
    //   1986: aload #39
    //   1988: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1991: ldc 'cnt6'
    //   1993: ldc2_w 5.0
    //   1996: aload_1
    //   1997: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2000: ldc 'cnt6'
    //   2002: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2005: dadd
    //   2006: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2009: aload #39
    //   2011: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2014: ldc_w 'x_power'
    //   2017: dconst_0
    //   2018: dload #23
    //   2020: dmul
    //   2021: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2024: aload #39
    //   2026: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2029: ldc_w 'y_power'
    //   2032: ldc2_w -1.0
    //   2035: dload #23
    //   2037: dmul
    //   2038: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2041: aload #39
    //   2043: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2046: ldc_w 'z_power'
    //   2049: dconst_0
    //   2050: dload #23
    //   2052: dmul
    //   2053: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2056: aload #39
    //   2058: instanceof net/mcreator/jujutsucraft/entity/EntityCrystalEntity
    //   2061: ifeq -> 2072
    //   2064: aload #39
    //   2066: ldc_w 'fall'
    //   2069: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   2072: aload_1
    //   2073: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade112Entity
    //   2076: ifeq -> 2101
    //   2079: aload #39
    //   2081: instanceof net/mcreator/jujutsucraft/entity/EntityCrystalEntity
    //   2084: ifeq -> 2101
    //   2087: aload #39
    //   2089: checkcast net/mcreator/jujutsucraft/entity/EntityCrystalEntity
    //   2092: astore #40
    //   2094: aload #40
    //   2096: aload #36
    //   2098: invokevirtual setTexture : (Ljava/lang/String;)V
    //   2101: aload #38
    //   2103: aload #39
    //   2105: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2108: pop
    //   2109: iinc #37, 1
    //   2112: goto -> 1595
    //   2115: aload_0
    //   2116: instanceof net/minecraft/world/level/Level
    //   2119: ifeq -> 2218
    //   2122: aload_0
    //   2123: checkcast net/minecraft/world/level/Level
    //   2126: astore #37
    //   2128: aload #37
    //   2130: invokevirtual m_5776_ : ()Z
    //   2133: ifne -> 2180
    //   2136: aload #37
    //   2138: aconst_null
    //   2139: dload #13
    //   2141: dload #31
    //   2143: dload #15
    //   2145: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2148: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2151: new net/minecraft/resources/ResourceLocation
    //   2154: dup
    //   2155: ldc_w 'jujutsucraft:frame_set'
    //   2158: invokespecial <init> : (Ljava/lang/String;)V
    //   2161: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2166: checkcast net/minecraft/sounds/SoundEvent
    //   2169: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2172: fconst_2
    //   2173: fconst_1
    //   2174: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2177: goto -> 2218
    //   2180: aload #37
    //   2182: dload #13
    //   2184: dload #31
    //   2186: dload #15
    //   2188: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2191: new net/minecraft/resources/ResourceLocation
    //   2194: dup
    //   2195: ldc_w 'jujutsucraft:frame_set'
    //   2198: invokespecial <init> : (Ljava/lang/String;)V
    //   2201: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2206: checkcast net/minecraft/sounds/SoundEvent
    //   2209: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2212: fconst_2
    //   2213: fconst_1
    //   2214: iconst_0
    //   2215: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2218: aload_1
    //   2219: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2222: ldc 'cnt1'
    //   2224: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2227: ldc2_w 25.0
    //   2230: dcmpl
    //   2231: ifle -> 2245
    //   2234: aload_1
    //   2235: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2238: ldc_w 'skill'
    //   2241: dconst_0
    //   2242: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2245: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #40	-> 0
    //   #41	-> 4
    //   #42	-> 5
    //   #43	-> 7
    //   #44	-> 9
    //   #45	-> 12
    //   #46	-> 15
    //   #47	-> 18
    //   #48	-> 21
    //   #49	-> 24
    //   #50	-> 27
    //   #51	-> 30
    //   #52	-> 33
    //   #53	-> 36
    //   #54	-> 39
    //   #55	-> 42
    //   #56	-> 45
    //   #57	-> 48
    //   #58	-> 51
    //   #59	-> 54
    //   #60	-> 57
    //   #61	-> 61
    //   #62	-> 81
    //   #63	-> 105
    //   #64	-> 140
    //   #65	-> 156
    //   #66	-> 180
    //   #67	-> 188
    //   #69	-> 218
    //   #70	-> 232
    //   #71	-> 245
    //   #72	-> 255
    //   #73	-> 283
    //   #74	-> 319
    //   #75	-> 347
    //   #76	-> 363
    //   #77	-> 376
    //   #79	-> 407
    //   #80	-> 429
    //   #81	-> 445
    //   #82	-> 457
    //   #83	-> 470
    //   #84	-> 499
    //   #85	-> 512
    //   #86	-> 520
    //   #88	-> 563
    //   #92	-> 603
    //   #93	-> 616
    //   #95	-> 644
    //   #97	-> 651
    //   #98	-> 679
    //   #102	-> 698
    //   #104	-> 701
    //   #105	-> 725
    //   #108	-> 746
    //   #109	-> 754
    //   #110	-> 765
    //   #111	-> 777
    //   #112	-> 825
    //   #113	-> 839
    //   #116	-> 850
    //   #117	-> 866
    //   #120	-> 877
    //   #121	-> 890
    //   #123	-> 915
    //   #124	-> 928
    //   #125	-> 937
    //   #126	-> 951
    //   #127	-> 965
    //   #128	-> 979
    //   #129	-> 1012
    //   #130	-> 1032
    //   #131	-> 1065
    //   #132	-> 1083
    //   #135	-> 1088
    //   #136	-> 1102
    //   #137	-> 1112
    //   #138	-> 1132
    //   #139	-> 1137
    //   #140	-> 1147
    //   #141	-> 1200
    //   #142	-> 1253
    //   #144	-> 1306
    //   #145	-> 1321
    //   #146	-> 1353
    //   #147	-> 1384
    //   #148	-> 1390
    //   #149	-> 1427
    //   #150	-> 1429
    //   #151	-> 1436
    //   #152	-> 1454
    //   #153	-> 1461
    //   #156	-> 1464
    //   #158	-> 1467
    //   #159	-> 1471
    //   #161	-> 1474
    //   #139	-> 1482
    //   #163	-> 1488
    //   #164	-> 1500
    //   #165	-> 1512
    //   #166	-> 1524
    //   #167	-> 1571
    //   #168	-> 1592
    //   #169	-> 1601
    //   #170	-> 1626
    //   #171	-> 1642
    //   #173	-> 1667
    //   #174	-> 1693
    //   #175	-> 1706
    //   #176	-> 1738
    //   #177	-> 1743
    //   #178	-> 1763
    //   #180	-> 1769
    //   #181	-> 1773
    //   #182	-> 1782
    //   #183	-> 1791
    //   #184	-> 1801
    //   #185	-> 1811
    //   #186	-> 1821
    //   #187	-> 1831
    //   #188	-> 1846
    //   #189	-> 1856
    //   #192	-> 1866
    //   #193	-> 1895
    //   #194	-> 1908
    //   #195	-> 1923
    //   #196	-> 1931
    //   #197	-> 1966
    //   #198	-> 1986
    //   #199	-> 2009
    //   #200	-> 2024
    //   #201	-> 2041
    //   #202	-> 2056
    //   #203	-> 2064
    //   #205	-> 2072
    //   #206	-> 2079
    //   #207	-> 2094
    //   #209	-> 2101
    //   #168	-> 2109
    //   #214	-> 2115
    //   #215	-> 2128
    //   #216	-> 2136
    //   #218	-> 2180
    //   #221	-> 2218
    //   #222	-> 2234
    //   #225	-> 2245
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   94	46	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   169	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   376	28	37	_level	Lnet/minecraft/server/level/ServerLevel;
    //   470	29	37	_level	Lnet/minecraft/server/level/ServerLevel;
    //   512	88	37	_level	Lnet/minecraft/world/level/Level;
    //   616	28	37	_level	Lnet/minecraft/server/level/ServerLevel;
    //   679	19	37	_setval	D
    //   714	32	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   928	9	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   992	40	37	_livingEntity51	Lnet/minecraft/world/entity/LivingEntity;
    //   1045	38	37	_livingEntity52	Lnet/minecraft/world/entity/LivingEntity;
    //   1384	80	41	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1321	146	38	_center	Lnet/minecraft/world/phys/Vec3;
    //   1353	114	39	_entfound	Ljava/util/List;
    //   1140	348	37	index0	I
    //   1539	25	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1680	8	38	animatable	Lnet/mcreator/jujutsucraft/entity/CursedSpiritGrade112Entity;
    //   1846	20	41	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1773	93	40	_ent	Lnet/minecraft/world/entity/Entity;
    //   1881	27	40	_livingEntity84	Lnet/minecraft/world/entity/LivingEntity;
    //   1923	8	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1946	40	40	_livingEntity88	Lnet/minecraft/world/entity/LivingEntity;
    //   2094	7	40	animatable	Lnet/mcreator/jujutsucraft/entity/EntityCrystalEntity;
    //   1738	371	39	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1706	403	38	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1595	520	37	index1	I
    //   2128	90	37	_level	Lnet/minecraft/world/level/Level;
    //   0	2246	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2246	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2239	2	SUCCESS	Z
    //   9	2237	3	cnt6	D
    //   12	2234	5	x_target	D
    //   15	2231	7	distance	D
    //   18	2228	9	picth	D
    //   21	2225	11	HP	D
    //   24	2222	13	x_pos	D
    //   27	2219	15	z_pos	D
    //   30	2216	17	y_target	D
    //   33	2213	19	z_target	D
    //   36	2210	21	yaw	D
    //   39	2207	23	speed	D
    //   42	2204	25	y_power	D
    //   45	2201	27	z_power	D
    //   48	2198	29	x_power	D
    //   51	2195	31	y_pos	D
    //   54	2192	33	dis	D
    //   57	2189	35	target_entity	Lnet/minecraft/world/entity/Entity;
    //   61	2185	36	stt1	Ljava/lang/String;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1353	114	39	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Crystal3Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */