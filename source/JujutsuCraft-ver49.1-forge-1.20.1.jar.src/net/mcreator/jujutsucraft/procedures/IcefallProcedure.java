package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class IcefallProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: iconst_0
    //   10: istore #4
    //   12: dconst_0
    //   13: dstore #5
    //   15: dconst_0
    //   16: dstore #7
    //   18: dconst_0
    //   19: dstore #9
    //   21: dconst_0
    //   22: dstore #11
    //   24: dconst_0
    //   25: dstore #13
    //   27: dconst_0
    //   28: dstore #15
    //   30: dconst_0
    //   31: dstore #17
    //   33: dconst_0
    //   34: dstore #19
    //   36: dconst_0
    //   37: dstore #21
    //   39: dconst_0
    //   40: dstore #23
    //   42: dconst_0
    //   43: dstore #25
    //   45: dconst_0
    //   46: dstore #27
    //   48: dconst_0
    //   49: dstore #29
    //   51: aload_1
    //   52: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   55: ldc 'cnt1'
    //   57: aload_1
    //   58: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   61: ldc 'cnt1'
    //   63: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   66: dconst_1
    //   67: dadd
    //   68: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   71: aload_1
    //   72: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   75: ldc 'cnt5'
    //   77: aload_1
    //   78: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   81: ldc 'cnt5'
    //   83: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   86: dconst_1
    //   87: dadd
    //   88: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   91: aload_1
    //   92: instanceof net/minecraft/world/entity/LivingEntity
    //   95: ifeq -> 136
    //   98: aload_1
    //   99: checkcast net/minecraft/world/entity/LivingEntity
    //   102: astore #31
    //   104: aload #31
    //   106: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   109: invokevirtual m_5776_ : ()Z
    //   112: ifne -> 136
    //   115: aload #31
    //   117: new net/minecraft/world/effect/MobEffectInstance
    //   120: dup
    //   121: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   124: bipush #10
    //   126: iconst_5
    //   127: iconst_0
    //   128: iconst_0
    //   129: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   132: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   135: pop
    //   136: aload_1
    //   137: instanceof net/minecraft/world/entity/LivingEntity
    //   140: ifeq -> 195
    //   143: aload_1
    //   144: checkcast net/minecraft/world/entity/LivingEntity
    //   147: astore #31
    //   149: aload #31
    //   151: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   154: invokevirtual m_5776_ : ()Z
    //   157: ifne -> 195
    //   160: aload #31
    //   162: new net/minecraft/world/effect/MobEffectInstance
    //   165: dup
    //   166: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   169: invokevirtual get : ()Ljava/lang/Object;
    //   172: checkcast net/minecraft/world/effect/MobEffect
    //   175: aload_1
    //   176: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   179: ldc 'COOLDOWN_TICKS'
    //   181: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   184: d2i
    //   185: iconst_0
    //   186: iconst_0
    //   187: iconst_0
    //   188: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   191: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   194: pop
    //   195: aload_1
    //   196: invokevirtual m_146908_ : ()F
    //   199: ldc 90.0
    //   201: fadd
    //   202: f2d
    //   203: invokestatic toRadians : (D)D
    //   206: dstore #11
    //   208: aload_1
    //   209: invokevirtual m_146909_ : ()F
    //   212: f2d
    //   213: invokestatic toRadians : (D)D
    //   216: dstore #13
    //   218: aload_1
    //   219: invokevirtual m_20185_ : ()D
    //   222: dstore #5
    //   224: aload_1
    //   225: invokevirtual m_20186_ : ()D
    //   228: dstore #7
    //   230: aload_1
    //   231: invokevirtual m_20189_ : ()D
    //   234: dstore #9
    //   236: aload_1
    //   237: instanceof net/minecraft/world/entity/Mob
    //   240: ifeq -> 257
    //   243: aload_1
    //   244: checkcast net/minecraft/world/entity/Mob
    //   247: astore #31
    //   249: aload #31
    //   251: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   254: goto -> 258
    //   257: aconst_null
    //   258: instanceof net/minecraft/world/entity/LivingEntity
    //   261: ifeq -> 409
    //   264: aload_1
    //   265: instanceof net/minecraft/world/entity/LivingEntity
    //   268: ifeq -> 310
    //   271: aload_1
    //   272: checkcast net/minecraft/world/entity/LivingEntity
    //   275: astore #32
    //   277: aload #32
    //   279: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   282: invokevirtual m_5776_ : ()Z
    //   285: ifne -> 310
    //   288: aload #32
    //   290: new net/minecraft/world/effect/MobEffectInstance
    //   293: dup
    //   294: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   297: bipush #10
    //   299: bipush #9
    //   301: iconst_0
    //   302: iconst_0
    //   303: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   306: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   309: pop
    //   310: aload_1
    //   311: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   314: new net/minecraft/world/phys/Vec3
    //   317: dup
    //   318: aload_1
    //   319: instanceof net/minecraft/world/entity/Mob
    //   322: ifeq -> 339
    //   325: aload_1
    //   326: checkcast net/minecraft/world/entity/Mob
    //   329: astore #32
    //   331: aload #32
    //   333: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   336: goto -> 340
    //   339: aconst_null
    //   340: invokevirtual m_20185_ : ()D
    //   343: aload_1
    //   344: instanceof net/minecraft/world/entity/Mob
    //   347: ifeq -> 364
    //   350: aload_1
    //   351: checkcast net/minecraft/world/entity/Mob
    //   354: astore #32
    //   356: aload #32
    //   358: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   361: goto -> 365
    //   364: aconst_null
    //   365: invokevirtual m_20186_ : ()D
    //   368: aload_1
    //   369: invokevirtual m_20206_ : ()F
    //   372: f2d
    //   373: ldc2_w 0.5
    //   376: dmul
    //   377: dadd
    //   378: aload_1
    //   379: instanceof net/minecraft/world/entity/Mob
    //   382: ifeq -> 399
    //   385: aload_1
    //   386: checkcast net/minecraft/world/entity/Mob
    //   389: astore #32
    //   391: aload #32
    //   393: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   396: goto -> 400
    //   399: aconst_null
    //   400: invokevirtual m_20189_ : ()D
    //   403: invokespecial <init> : (DDD)V
    //   406: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   409: aload_1
    //   410: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   413: ldc 'cnt1'
    //   415: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   418: ldc2_w 20.0
    //   421: dcmpg
    //   422: ifge -> 2005
    //   425: aload_1
    //   426: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   429: ldc 'cnt1'
    //   431: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   434: dconst_1
    //   435: dcmpl
    //   436: ifne -> 564
    //   439: aload_1
    //   440: instanceof net/minecraft/world/entity/LivingEntity
    //   443: ifeq -> 461
    //   446: aload_1
    //   447: checkcast net/minecraft/world/entity/LivingEntity
    //   450: astore #31
    //   452: aload #31
    //   454: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   457: iconst_1
    //   458: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   461: aload_0
    //   462: instanceof net/minecraft/world/level/Level
    //   465: ifeq -> 564
    //   468: aload_0
    //   469: checkcast net/minecraft/world/level/Level
    //   472: astore #31
    //   474: aload #31
    //   476: invokevirtual m_5776_ : ()Z
    //   479: ifne -> 526
    //   482: aload #31
    //   484: aconst_null
    //   485: dload #5
    //   487: dload #7
    //   489: dload #9
    //   491: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   494: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   497: new net/minecraft/resources/ResourceLocation
    //   500: dup
    //   501: ldc 'jujutsucraft:ice_generate'
    //   503: invokespecial <init> : (Ljava/lang/String;)V
    //   506: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   511: checkcast net/minecraft/sounds/SoundEvent
    //   514: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   517: ldc 0.5
    //   519: fconst_1
    //   520: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   523: goto -> 564
    //   526: aload #31
    //   528: dload #5
    //   530: dload #7
    //   532: dload #9
    //   534: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   537: new net/minecraft/resources/ResourceLocation
    //   540: dup
    //   541: ldc 'jujutsucraft:ice_generate'
    //   543: invokespecial <init> : (Ljava/lang/String;)V
    //   546: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   551: checkcast net/minecraft/sounds/SoundEvent
    //   554: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   557: ldc 0.5
    //   559: fconst_1
    //   560: iconst_0
    //   561: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   564: aload_0
    //   565: instanceof net/minecraft/server/level/ServerLevel
    //   568: ifeq -> 610
    //   571: aload_0
    //   572: checkcast net/minecraft/server/level/ServerLevel
    //   575: astore #31
    //   577: aload #31
    //   579: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_ICE : Lnet/minecraftforge/registries/RegistryObject;
    //   582: invokevirtual get : ()Ljava/lang/Object;
    //   585: checkcast net/minecraft/core/particles/SimpleParticleType
    //   588: dload #5
    //   590: dload #7
    //   592: dload #9
    //   594: bipush #10
    //   596: ldc2_w 5.0
    //   599: ldc2_w 0.1
    //   602: ldc2_w 5.0
    //   605: dconst_0
    //   606: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   609: pop
    //   610: aload_0
    //   611: instanceof net/minecraft/server/level/ServerLevel
    //   614: ifeq -> 649
    //   617: aload_0
    //   618: checkcast net/minecraft/server/level/ServerLevel
    //   621: astore #31
    //   623: aload #31
    //   625: getstatic net/minecraft/core/particles/ParticleTypes.f_123815_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   628: dload #5
    //   630: dload #7
    //   632: dload #9
    //   634: iconst_2
    //   635: ldc2_w 5.0
    //   638: ldc2_w 0.1
    //   641: ldc2_w 5.0
    //   644: dconst_0
    //   645: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   648: pop
    //   649: aload_0
    //   650: instanceof net/minecraft/server/level/ServerLevel
    //   653: ifeq -> 696
    //   656: aload_0
    //   657: checkcast net/minecraft/server/level/ServerLevel
    //   660: astore #31
    //   662: aload #31
    //   664: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_ICE : Lnet/minecraftforge/registries/RegistryObject;
    //   667: invokevirtual get : ()Ljava/lang/Object;
    //   670: checkcast net/minecraft/core/particles/SimpleParticleType
    //   673: dload #5
    //   675: dload #7
    //   677: dload #9
    //   679: iconst_5
    //   680: ldc2_w 0.1
    //   683: ldc2_w 0.1
    //   686: ldc2_w 0.1
    //   689: ldc2_w 2.0
    //   692: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   695: pop
    //   696: aload_0
    //   697: instanceof net/minecraft/server/level/ServerLevel
    //   700: ifeq -> 735
    //   703: aload_0
    //   704: checkcast net/minecraft/server/level/ServerLevel
    //   707: astore #31
    //   709: aload #31
    //   711: getstatic net/minecraft/core/particles/ParticleTypes.f_123815_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   714: dload #5
    //   716: dload #7
    //   718: dload #9
    //   720: iconst_1
    //   721: ldc2_w 0.1
    //   724: ldc2_w 0.1
    //   727: ldc2_w 0.1
    //   730: dconst_1
    //   731: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   734: pop
    //   735: aload_1
    //   736: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   739: ldc 'cnt1'
    //   741: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   744: ldc2_w 18.0
    //   747: dcmpl
    //   748: iflt -> 1067
    //   751: aload_1
    //   752: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   755: ldc 'cnt5'
    //   757: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   760: ldc2_w 60.0
    //   763: dcmpg
    //   764: ifge -> 1067
    //   767: aload_1
    //   768: instanceof net/minecraft/world/entity/Mob
    //   771: ifeq -> 788
    //   774: aload_1
    //   775: checkcast net/minecraft/world/entity/Mob
    //   778: astore #31
    //   780: aload #31
    //   782: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   785: goto -> 789
    //   788: aconst_null
    //   789: instanceof net/minecraft/world/entity/LivingEntity
    //   792: ifeq -> 975
    //   795: aload_1
    //   796: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   799: ldc 'PRESS_Z'
    //   801: iconst_0
    //   802: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   805: aload_1
    //   806: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   809: ldc2_w 5.0
    //   812: dcmpg
    //   813: iflt -> 827
    //   816: aload_1
    //   817: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   820: ldc2_w 16.0
    //   823: dcmpl
    //   824: ifle -> 975
    //   827: aload_1
    //   828: instanceof net/minecraft/world/entity/Mob
    //   831: ifeq -> 848
    //   834: aload_1
    //   835: checkcast net/minecraft/world/entity/Mob
    //   838: astore #32
    //   840: aload #32
    //   842: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   845: goto -> 849
    //   848: aconst_null
    //   849: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   852: ldc 'skill'
    //   854: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   857: dconst_0
    //   858: dcmpl
    //   859: ifeq -> 965
    //   862: aload_1
    //   863: instanceof net/minecraft/world/entity/Mob
    //   866: ifeq -> 883
    //   869: aload_1
    //   870: checkcast net/minecraft/world/entity/Mob
    //   873: astore #33
    //   875: aload #33
    //   877: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   880: goto -> 884
    //   883: aconst_null
    //   884: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   887: ldc 'skill'
    //   889: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   892: dconst_0
    //   893: dcmpl
    //   894: ifeq -> 930
    //   897: aload_1
    //   898: instanceof net/minecraft/world/entity/Mob
    //   901: ifeq -> 918
    //   904: aload_1
    //   905: checkcast net/minecraft/world/entity/Mob
    //   908: astore #34
    //   910: aload #34
    //   912: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   915: goto -> 919
    //   918: aconst_null
    //   919: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   922: ldc 'attack'
    //   924: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   927: ifne -> 965
    //   930: aload_1
    //   931: instanceof net/minecraft/world/entity/Mob
    //   934: ifeq -> 951
    //   937: aload_1
    //   938: checkcast net/minecraft/world/entity/Mob
    //   941: astore #35
    //   943: aload #35
    //   945: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   948: goto -> 952
    //   951: aconst_null
    //   952: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   955: ldc 'Damage'
    //   957: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   960: dconst_0
    //   961: dcmpl
    //   962: ifne -> 975
    //   965: aload_1
    //   966: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   969: ldc 'PRESS_Z'
    //   971: iconst_1
    //   972: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   975: aload_1
    //   976: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   979: ldc 'PRESS_Z'
    //   981: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   984: ifeq -> 1011
    //   987: aload_1
    //   988: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   991: ldc 'cnt1'
    //   993: aload_1
    //   994: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   997: ldc 'cnt1'
    //   999: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1002: ldc2_w 18.0
    //   1005: invokestatic min : (DD)D
    //   1008: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1011: aload_1
    //   1012: instanceof net/minecraft/world/entity/player/Player
    //   1015: ifeq -> 1067
    //   1018: aload_1
    //   1019: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1022: aconst_null
    //   1023: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1026: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1029: dup
    //   1030: invokespecial <init> : ()V
    //   1033: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1036: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1039: getfield PlayerCursePowerChange : D
    //   1042: ldc2_w 3.0
    //   1045: dsub
    //   1046: dstore #31
    //   1048: aload_1
    //   1049: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1052: aconst_null
    //   1053: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1056: dload #31
    //   1058: aload_1
    //   1059: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1064: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1067: aload_1
    //   1068: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1071: ldc 'Damage'
    //   1073: ldc2_w 3.0
    //   1076: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1079: aload_1
    //   1080: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1083: ldc_w 'Range'
    //   1086: ldc2_w 24.0
    //   1089: aload_1
    //   1090: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1093: ldc 'cnt5'
    //   1095: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1098: ldc2_w 2.0
    //   1101: dmul
    //   1102: invokestatic min : (DD)D
    //   1105: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1108: aload_1
    //   1109: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1112: ldc_w 'knockback'
    //   1115: ldc2_w 0.01
    //   1118: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1121: aload_1
    //   1122: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1125: ldc_w 'effect'
    //   1128: ldc2_w 14.0
    //   1131: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1134: aload_0
    //   1135: dload #5
    //   1137: dload #7
    //   1139: dload #9
    //   1141: aload_1
    //   1142: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1145: aload_1
    //   1146: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1149: ldc 'Damage'
    //   1151: ldc2_w 6.0
    //   1154: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1157: aload_1
    //   1158: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1161: ldc_w 'Range'
    //   1164: ldc2_w 12.0
    //   1167: aload_1
    //   1168: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1171: ldc 'cnt5'
    //   1173: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1176: ldc2_w 2.0
    //   1179: dmul
    //   1180: invokestatic min : (DD)D
    //   1183: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1186: aload_1
    //   1187: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1190: ldc_w 'knockback'
    //   1193: ldc2_w 0.01
    //   1196: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1199: aload_1
    //   1200: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1203: ldc_w 'effect'
    //   1206: ldc2_w 14.0
    //   1209: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1212: aload_0
    //   1213: dload #5
    //   1215: dload #7
    //   1217: dload #9
    //   1219: aload_1
    //   1220: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1223: aload_1
    //   1224: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1227: ldc_w 'BlockRange'
    //   1230: ldc2_w 12.0
    //   1233: aload_1
    //   1234: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1237: ldc 'cnt5'
    //   1239: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1242: dconst_1
    //   1243: dmul
    //   1244: invokestatic min : (DD)D
    //   1247: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1250: aload_0
    //   1251: dload #5
    //   1253: dload #7
    //   1255: dload #9
    //   1257: aload_1
    //   1258: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1261: aload_1
    //   1262: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1265: ldc 'cnt5'
    //   1267: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1270: ldc2_w 2.0
    //   1273: drem
    //   1274: dconst_1
    //   1275: dcmpl
    //   1276: ifne -> 1960
    //   1279: aload_1
    //   1280: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1283: ldc 'cnt5'
    //   1285: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1288: ldc2_w 20.0
    //   1291: dcmpg
    //   1292: ifge -> 1960
    //   1295: ldc2_w 16.0
    //   1298: ldc2_w 6.0
    //   1301: aload_1
    //   1302: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1305: ldc 'cnt5'
    //   1307: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1310: ldc2_w 2.0
    //   1313: dmul
    //   1314: dadd
    //   1315: invokestatic min : (DD)D
    //   1318: dstore #17
    //   1320: aload_1
    //   1321: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1324: ldc 'cnt5'
    //   1326: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1329: ldc2_w 20.0
    //   1332: dmul
    //   1333: invokestatic toRadians : (D)D
    //   1336: dstore #15
    //   1338: dload #5
    //   1340: dload #15
    //   1342: invokestatic cos : (D)D
    //   1345: dload #17
    //   1347: dmul
    //   1348: dadd
    //   1349: dstore #5
    //   1351: dload #9
    //   1353: dload #15
    //   1355: invokestatic sin : (D)D
    //   1358: dload #17
    //   1360: dmul
    //   1361: dadd
    //   1362: dstore #9
    //   1364: iconst_0
    //   1365: istore #31
    //   1367: iload #31
    //   1369: dload #17
    //   1371: d2i
    //   1372: if_icmpge -> 1464
    //   1375: aload_0
    //   1376: dload #5
    //   1378: dload #7
    //   1380: dload #9
    //   1382: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1385: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1390: invokevirtual m_60815_ : ()Z
    //   1393: ifeq -> 1405
    //   1396: dload #7
    //   1398: dconst_1
    //   1399: dadd
    //   1400: dstore #7
    //   1402: goto -> 1458
    //   1405: aload_0
    //   1406: dload #5
    //   1408: dload #7
    //   1410: dload #9
    //   1412: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1415: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1420: invokevirtual m_60815_ : ()Z
    //   1423: ifne -> 1458
    //   1426: aload_0
    //   1427: dload #5
    //   1429: dload #7
    //   1431: dconst_1
    //   1432: dsub
    //   1433: dload #9
    //   1435: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1438: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1443: invokevirtual m_60815_ : ()Z
    //   1446: ifeq -> 1452
    //   1449: goto -> 1464
    //   1452: dload #7
    //   1454: dconst_1
    //   1455: dsub
    //   1456: dstore #7
    //   1458: iinc #31, 1
    //   1461: goto -> 1367
    //   1464: bipush #20
    //   1466: aload_1
    //   1467: instanceof net/minecraft/world/entity/LivingEntity
    //   1470: ifeq -> 1504
    //   1473: aload_1
    //   1474: checkcast net/minecraft/world/entity/LivingEntity
    //   1477: astore #31
    //   1479: aload #31
    //   1481: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1484: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1487: ifeq -> 1504
    //   1490: aload #31
    //   1492: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1495: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1498: invokevirtual m_19564_ : ()I
    //   1501: goto -> 1505
    //   1504: iconst_0
    //   1505: iconst_4
    //   1506: imul
    //   1507: iadd
    //   1508: i2d
    //   1509: dstore #27
    //   1511: aload_0
    //   1512: instanceof net/minecraft/server/level/ServerLevel
    //   1515: ifeq -> 1960
    //   1518: aload_0
    //   1519: checkcast net/minecraft/server/level/ServerLevel
    //   1522: astore #31
    //   1524: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ICE_SPEAR_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1527: invokevirtual get : ()Ljava/lang/Object;
    //   1530: checkcast net/minecraft/world/entity/EntityType
    //   1533: aload #31
    //   1535: aconst_null
    //   1536: aconst_null
    //   1537: dload #5
    //   1539: dload #7
    //   1541: dload #9
    //   1543: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1546: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1549: iconst_0
    //   1550: iconst_0
    //   1551: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1554: astore #32
    //   1556: aload #32
    //   1558: ifnull -> 1960
    //   1561: aload #32
    //   1563: aload_0
    //   1564: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1569: invokeinterface m_188501_ : ()F
    //   1574: ldc_w 360.0
    //   1577: fmul
    //   1578: invokevirtual m_146922_ : (F)V
    //   1581: aload_1
    //   1582: aload #32
    //   1584: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1587: aload #32
    //   1589: astore #33
    //   1591: aload #33
    //   1593: dload #15
    //   1595: ldc2_w 90.0
    //   1598: dadd
    //   1599: invokestatic toDegrees : (D)D
    //   1602: d2f
    //   1603: invokevirtual m_146922_ : (F)V
    //   1606: aload #33
    //   1608: ldc_w -45.0
    //   1611: invokevirtual m_146926_ : (F)V
    //   1614: aload #33
    //   1616: aload #33
    //   1618: invokevirtual m_146908_ : ()F
    //   1621: invokevirtual m_5618_ : (F)V
    //   1624: aload #33
    //   1626: aload #33
    //   1628: invokevirtual m_146908_ : ()F
    //   1631: invokevirtual m_5616_ : (F)V
    //   1634: aload #33
    //   1636: aload #33
    //   1638: invokevirtual m_146908_ : ()F
    //   1641: putfield f_19859_ : F
    //   1644: aload #33
    //   1646: aload #33
    //   1648: invokevirtual m_146909_ : ()F
    //   1651: putfield f_19860_ : F
    //   1654: aload #33
    //   1656: instanceof net/minecraft/world/entity/LivingEntity
    //   1659: ifeq -> 1689
    //   1662: aload #33
    //   1664: checkcast net/minecraft/world/entity/LivingEntity
    //   1667: astore #34
    //   1669: aload #34
    //   1671: aload #34
    //   1673: invokevirtual m_146908_ : ()F
    //   1676: putfield f_20884_ : F
    //   1679: aload #34
    //   1681: aload #34
    //   1683: invokevirtual m_146908_ : ()F
    //   1686: putfield f_20886_ : F
    //   1689: aload #32
    //   1691: instanceof net/minecraft/world/entity/LivingEntity
    //   1694: ifeq -> 1731
    //   1697: aload #32
    //   1699: checkcast net/minecraft/world/entity/LivingEntity
    //   1702: astore #33
    //   1704: aload #33
    //   1706: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1709: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1712: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1715: ifeq -> 1731
    //   1718: aload #33
    //   1720: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1723: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1726: dload #27
    //   1728: invokevirtual m_22100_ : (D)V
    //   1731: aload #32
    //   1733: instanceof net/minecraft/world/entity/LivingEntity
    //   1736: ifeq -> 1754
    //   1739: aload #32
    //   1741: checkcast net/minecraft/world/entity/LivingEntity
    //   1744: astore #33
    //   1746: aload #33
    //   1748: dload #27
    //   1750: d2f
    //   1751: invokevirtual m_21153_ : (F)V
    //   1754: aload #32
    //   1756: instanceof net/minecraft/world/entity/LivingEntity
    //   1759: ifeq -> 1809
    //   1762: aload #32
    //   1764: checkcast net/minecraft/world/entity/LivingEntity
    //   1767: astore #33
    //   1769: aload #33
    //   1771: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1774: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1777: invokevirtual get : ()Ljava/lang/Object;
    //   1780: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1783: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1786: ifeq -> 1809
    //   1789: aload #33
    //   1791: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1794: invokevirtual get : ()Ljava/lang/Object;
    //   1797: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1800: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1803: ldc2_w 0.1
    //   1806: invokevirtual m_22100_ : (D)V
    //   1809: aload #32
    //   1811: astore #33
    //   1813: aload #33
    //   1815: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1818: invokevirtual m_5776_ : ()Z
    //   1821: ifne -> 1916
    //   1824: aload #33
    //   1826: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1829: ifnull -> 1916
    //   1832: aload #33
    //   1834: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1837: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1840: new net/minecraft/commands/CommandSourceStack
    //   1843: dup
    //   1844: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1847: aload #33
    //   1849: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1852: aload #33
    //   1854: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1857: aload #33
    //   1859: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1862: instanceof net/minecraft/server/level/ServerLevel
    //   1865: ifeq -> 1879
    //   1868: aload #33
    //   1870: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1873: checkcast net/minecraft/server/level/ServerLevel
    //   1876: goto -> 1880
    //   1879: aconst_null
    //   1880: iconst_4
    //   1881: aload #33
    //   1883: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1886: invokeinterface getString : ()Ljava/lang/String;
    //   1891: aload #33
    //   1893: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1896: aload #33
    //   1898: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1901: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1904: aload #33
    //   1906: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1909: ldc_w 'data merge entity @s {NoAI:1b}'
    //   1912: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1915: pop
    //   1916: aload #32
    //   1918: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1921: ldc_w 'y_power'
    //   1924: dconst_1
    //   1925: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1928: aload #32
    //   1930: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1933: ldc_w 'move'
    //   1936: dconst_0
    //   1937: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1940: aload #32
    //   1942: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1945: ldc_w 'cnt6'
    //   1948: dconst_0
    //   1949: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1952: aload #31
    //   1954: aload #32
    //   1956: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1959: pop
    //   1960: aload_1
    //   1961: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1964: ldc_w 'x_pos'
    //   1967: aload_1
    //   1968: invokevirtual m_20185_ : ()D
    //   1971: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1974: aload_1
    //   1975: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1978: ldc_w 'y_pos'
    //   1981: aload_1
    //   1982: invokevirtual m_20186_ : ()D
    //   1985: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1988: aload_1
    //   1989: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1992: ldc_w 'z_pos'
    //   1995: aload_1
    //   1996: invokevirtual m_20189_ : ()D
    //   1999: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2002: goto -> 3621
    //   2005: aload_1
    //   2006: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2009: ldc_w 'cnt2'
    //   2012: aload_1
    //   2013: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2016: ldc_w 'cnt2'
    //   2019: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2022: dconst_1
    //   2023: dadd
    //   2024: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2027: aload_1
    //   2028: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2031: ldc_w 'cnt2'
    //   2034: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2037: dconst_1
    //   2038: dcmpl
    //   2039: ifne -> 2688
    //   2042: aload_1
    //   2043: instanceof net/minecraft/world/entity/LivingEntity
    //   2046: ifeq -> 2064
    //   2049: aload_1
    //   2050: checkcast net/minecraft/world/entity/LivingEntity
    //   2053: astore #31
    //   2055: aload #31
    //   2057: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   2060: iconst_1
    //   2061: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   2064: aload_0
    //   2065: instanceof net/minecraft/world/level/Level
    //   2068: ifeq -> 2165
    //   2071: aload_0
    //   2072: checkcast net/minecraft/world/level/Level
    //   2075: astore #31
    //   2077: aload #31
    //   2079: invokevirtual m_5776_ : ()Z
    //   2082: ifne -> 2128
    //   2085: aload #31
    //   2087: aconst_null
    //   2088: dload #5
    //   2090: dload #7
    //   2092: dload #9
    //   2094: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2097: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2100: new net/minecraft/resources/ResourceLocation
    //   2103: dup
    //   2104: ldc 'jujutsucraft:ice_generate'
    //   2106: invokespecial <init> : (Ljava/lang/String;)V
    //   2109: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2114: checkcast net/minecraft/sounds/SoundEvent
    //   2117: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2120: fconst_1
    //   2121: fconst_1
    //   2122: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2125: goto -> 2165
    //   2128: aload #31
    //   2130: dload #5
    //   2132: dload #7
    //   2134: dload #9
    //   2136: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2139: new net/minecraft/resources/ResourceLocation
    //   2142: dup
    //   2143: ldc 'jujutsucraft:ice_generate'
    //   2145: invokespecial <init> : (Ljava/lang/String;)V
    //   2148: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2153: checkcast net/minecraft/sounds/SoundEvent
    //   2156: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2159: fconst_1
    //   2160: fconst_1
    //   2161: iconst_0
    //   2162: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2165: aload_0
    //   2166: instanceof net/minecraft/world/level/Level
    //   2169: ifeq -> 2268
    //   2172: aload_0
    //   2173: checkcast net/minecraft/world/level/Level
    //   2176: astore #31
    //   2178: aload #31
    //   2180: invokevirtual m_5776_ : ()Z
    //   2183: ifne -> 2230
    //   2186: aload #31
    //   2188: aconst_null
    //   2189: dload #5
    //   2191: dload #7
    //   2193: dload #9
    //   2195: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2198: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2201: new net/minecraft/resources/ResourceLocation
    //   2204: dup
    //   2205: ldc_w 'jujutsucraft:sword_sweep'
    //   2208: invokespecial <init> : (Ljava/lang/String;)V
    //   2211: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2216: checkcast net/minecraft/sounds/SoundEvent
    //   2219: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2222: fconst_1
    //   2223: fconst_1
    //   2224: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2227: goto -> 2268
    //   2230: aload #31
    //   2232: dload #5
    //   2234: dload #7
    //   2236: dload #9
    //   2238: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2241: new net/minecraft/resources/ResourceLocation
    //   2244: dup
    //   2245: ldc_w 'jujutsucraft:sword_sweep'
    //   2248: invokespecial <init> : (Ljava/lang/String;)V
    //   2251: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2256: checkcast net/minecraft/sounds/SoundEvent
    //   2259: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2262: fconst_1
    //   2263: fconst_1
    //   2264: iconst_0
    //   2265: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2268: aload_1
    //   2269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2272: ldc_w 'cnt3'
    //   2275: aload_1
    //   2276: invokevirtual m_146908_ : ()F
    //   2279: f2d
    //   2280: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2283: ldc2_w 6.0
    //   2286: dstore #29
    //   2288: iconst_0
    //   2289: istore #4
    //   2291: iconst_0
    //   2292: istore #31
    //   2294: iload #31
    //   2296: bipush #8
    //   2298: if_icmpge -> 2652
    //   2301: aload_1
    //   2302: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2305: new net/minecraft/world/level/ClipContext
    //   2308: dup
    //   2309: aload_1
    //   2310: fconst_1
    //   2311: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2314: aload_1
    //   2315: fconst_1
    //   2316: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2319: aload_1
    //   2320: fconst_1
    //   2321: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2324: dload #29
    //   2326: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2329: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2332: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   2335: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2338: aload_1
    //   2339: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2342: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2345: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2348: invokevirtual m_123341_ : ()I
    //   2351: i2d
    //   2352: dstore #5
    //   2354: aload_1
    //   2355: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2358: new net/minecraft/world/level/ClipContext
    //   2361: dup
    //   2362: aload_1
    //   2363: fconst_1
    //   2364: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2367: aload_1
    //   2368: fconst_1
    //   2369: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2372: aload_1
    //   2373: fconst_1
    //   2374: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2377: dload #29
    //   2379: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2382: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2385: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   2388: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2391: aload_1
    //   2392: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2395: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2398: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2401: invokevirtual m_123342_ : ()I
    //   2404: i2d
    //   2405: dstore #7
    //   2407: aload_1
    //   2408: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2411: new net/minecraft/world/level/ClipContext
    //   2414: dup
    //   2415: aload_1
    //   2416: fconst_1
    //   2417: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2420: aload_1
    //   2421: fconst_1
    //   2422: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2425: aload_1
    //   2426: fconst_1
    //   2427: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2430: dload #29
    //   2432: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2435: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2438: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   2441: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2444: aload_1
    //   2445: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2448: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2451: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2454: invokevirtual m_123343_ : ()I
    //   2457: i2d
    //   2458: dstore #9
    //   2460: new net/minecraft/world/phys/Vec3
    //   2463: dup
    //   2464: dload #5
    //   2466: dload #7
    //   2468: dload #9
    //   2470: invokespecial <init> : (DDD)V
    //   2473: astore #32
    //   2475: aload_0
    //   2476: ldc net/minecraft/world/entity/Entity
    //   2478: new net/minecraft/world/phys/AABB
    //   2481: dup
    //   2482: aload #32
    //   2484: aload #32
    //   2486: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   2489: ldc2_w 6.0
    //   2492: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   2495: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   2500: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   2505: astore #33
    //   2507: aload #33
    //   2509: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2514: astore #34
    //   2516: aload #34
    //   2518: invokeinterface hasNext : ()Z
    //   2523: ifeq -> 2630
    //   2526: aload #34
    //   2528: invokeinterface next : ()Ljava/lang/Object;
    //   2533: checkcast net/minecraft/world/entity/Entity
    //   2536: astore #35
    //   2538: aload_1
    //   2539: aload #35
    //   2541: if_acmpeq -> 2627
    //   2544: aload #35
    //   2546: instanceof net/minecraft/world/entity/LivingEntity
    //   2549: ifeq -> 2627
    //   2552: aload #35
    //   2554: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   2557: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   2560: new net/minecraft/resources/ResourceLocation
    //   2563: dup
    //   2564: ldc_w 'forge:ranged_ammo'
    //   2567: invokespecial <init> : (Ljava/lang/String;)V
    //   2570: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2573: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2576: ifne -> 2627
    //   2579: aload_0
    //   2580: aload_1
    //   2581: aload #35
    //   2583: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   2586: ifeq -> 2627
    //   2589: iconst_1
    //   2590: istore #4
    //   2592: aload #35
    //   2594: invokevirtual m_20185_ : ()D
    //   2597: dstore #5
    //   2599: aload #35
    //   2601: invokevirtual m_20186_ : ()D
    //   2604: aload #35
    //   2606: invokevirtual m_20206_ : ()F
    //   2609: f2d
    //   2610: ldc2_w 0.5
    //   2613: dmul
    //   2614: dadd
    //   2615: dstore #7
    //   2617: aload #35
    //   2619: invokevirtual m_20189_ : ()D
    //   2622: dstore #9
    //   2624: goto -> 2630
    //   2627: goto -> 2516
    //   2630: iload #4
    //   2632: ifeq -> 2638
    //   2635: goto -> 2652
    //   2638: dload #29
    //   2640: ldc2_w 6.0
    //   2643: dadd
    //   2644: dstore #29
    //   2646: iinc #31, 1
    //   2649: goto -> 2294
    //   2652: aload_1
    //   2653: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2656: ldc_w 'x_power'
    //   2659: dload #5
    //   2661: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2664: aload_1
    //   2665: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2668: ldc_w 'y_power'
    //   2671: dload #7
    //   2673: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2676: aload_1
    //   2677: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2680: ldc_w 'z_power'
    //   2683: dload #9
    //   2685: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2688: aload_1
    //   2689: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2692: ldc_w 'cnt2'
    //   2695: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2698: ldc2_w 15.0
    //   2701: dcmpg
    //   2702: ifgt -> 2937
    //   2705: aload_1
    //   2706: invokevirtual m_20205_ : ()F
    //   2709: ldc_w 4.0
    //   2712: fadd
    //   2713: f2d
    //   2714: dstore #19
    //   2716: iconst_0
    //   2717: istore #31
    //   2719: iload #31
    //   2721: bipush #12
    //   2723: if_icmpge -> 2937
    //   2726: aload_1
    //   2727: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2730: ldc_w 'cnt3'
    //   2733: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2736: invokestatic toRadians : (D)D
    //   2739: dstore #15
    //   2741: aload_1
    //   2742: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2745: ldc_w 'x_pos'
    //   2748: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2751: dload #15
    //   2753: invokestatic sin : (D)D
    //   2756: dload #19
    //   2758: dmul
    //   2759: dadd
    //   2760: dstore #5
    //   2762: aload_1
    //   2763: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2766: ldc_w 'y_pos'
    //   2769: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2772: dstore #7
    //   2774: aload_1
    //   2775: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2778: ldc_w 'z_pos'
    //   2781: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2784: dload #15
    //   2786: invokestatic cos : (D)D
    //   2789: dload #19
    //   2791: dmul
    //   2792: dadd
    //   2793: dstore #9
    //   2795: aload_0
    //   2796: instanceof net/minecraft/server/level/ServerLevel
    //   2799: ifeq -> 2834
    //   2802: aload_0
    //   2803: checkcast net/minecraft/server/level/ServerLevel
    //   2806: astore #32
    //   2808: aload #32
    //   2810: getstatic net/minecraft/core/particles/ParticleTypes.f_123815_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2813: dload #5
    //   2815: dload #7
    //   2817: dload #9
    //   2819: iconst_1
    //   2820: ldc2_w 0.25
    //   2823: ldc2_w 0.25
    //   2826: ldc2_w 0.25
    //   2829: dconst_0
    //   2830: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2833: pop
    //   2834: aload_0
    //   2835: instanceof net/minecraft/server/level/ServerLevel
    //   2838: ifeq -> 2879
    //   2841: aload_0
    //   2842: checkcast net/minecraft/server/level/ServerLevel
    //   2845: astore #32
    //   2847: aload #32
    //   2849: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_ICE : Lnet/minecraftforge/registries/RegistryObject;
    //   2852: invokevirtual get : ()Ljava/lang/Object;
    //   2855: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2858: dload #5
    //   2860: dload #7
    //   2862: dload #9
    //   2864: iconst_1
    //   2865: ldc2_w 0.25
    //   2868: ldc2_w 0.25
    //   2871: ldc2_w 0.25
    //   2874: dconst_0
    //   2875: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2878: pop
    //   2879: aload_1
    //   2880: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2883: ldc_w 'cnt3'
    //   2886: aload_1
    //   2887: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2890: ldc_w 'cnt3'
    //   2893: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2896: ldc2_w 10.0
    //   2899: invokestatic random : ()D
    //   2902: dmul
    //   2903: dadd
    //   2904: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2907: aload_1
    //   2908: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2911: ldc_w 'y_pos'
    //   2914: aload_1
    //   2915: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2918: ldc_w 'y_pos'
    //   2921: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2924: ldc2_w 0.1
    //   2927: dadd
    //   2928: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2931: iinc #31, 1
    //   2934: goto -> 2719
    //   2937: aload_1
    //   2938: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2941: ldc_w 'cnt2'
    //   2944: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2947: ldc2_w 10.0
    //   2950: dcmpl
    //   2951: iflt -> 3621
    //   2954: aload_1
    //   2955: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2958: ldc_w 'cnt4'
    //   2961: aload_1
    //   2962: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2965: ldc_w 'cnt4'
    //   2968: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2971: dconst_1
    //   2972: dadd
    //   2973: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2976: iconst_0
    //   2977: istore #31
    //   2979: iload #31
    //   2981: iconst_2
    //   2982: if_icmpge -> 3594
    //   2985: ldc2_w 720.0
    //   2988: invokestatic random : ()D
    //   2991: dmul
    //   2992: invokestatic toRadians : (D)D
    //   2995: dstore #15
    //   2997: ldc2_w 10.0
    //   3000: invokestatic random : ()D
    //   3003: dmul
    //   3004: dstore #19
    //   3006: aload_1
    //   3007: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3010: ldc_w 'x_power'
    //   3013: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3016: dload #15
    //   3018: invokestatic sin : (D)D
    //   3021: dload #19
    //   3023: dmul
    //   3024: dadd
    //   3025: dstore #5
    //   3027: aload_1
    //   3028: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3031: ldc_w 'y_power'
    //   3034: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3037: dstore #7
    //   3039: aload_1
    //   3040: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3043: ldc_w 'z_power'
    //   3046: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3049: dload #15
    //   3051: invokestatic cos : (D)D
    //   3054: dload #19
    //   3056: dmul
    //   3057: dadd
    //   3058: dstore #9
    //   3060: aload_0
    //   3061: dload #5
    //   3063: dload #7
    //   3065: dload #9
    //   3067: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3070: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   3075: invokevirtual m_60815_ : ()Z
    //   3078: ifeq -> 3127
    //   3081: iconst_0
    //   3082: istore #32
    //   3084: iload #32
    //   3086: bipush #16
    //   3088: if_icmpge -> 3127
    //   3091: dload #7
    //   3093: dconst_1
    //   3094: dadd
    //   3095: dstore #7
    //   3097: aload_0
    //   3098: dload #5
    //   3100: dload #7
    //   3102: dload #9
    //   3104: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3107: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   3112: invokevirtual m_60815_ : ()Z
    //   3115: ifne -> 3121
    //   3118: goto -> 3127
    //   3121: iinc #32, 1
    //   3124: goto -> 3084
    //   3127: iconst_0
    //   3128: istore #32
    //   3130: iload #32
    //   3132: bipush #16
    //   3134: if_icmpge -> 3172
    //   3137: aload_0
    //   3138: dload #5
    //   3140: dload #7
    //   3142: dconst_1
    //   3143: dadd
    //   3144: dload #9
    //   3146: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3149: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   3154: invokevirtual m_60815_ : ()Z
    //   3157: ifne -> 3172
    //   3160: dload #7
    //   3162: dconst_1
    //   3163: dadd
    //   3164: dstore #7
    //   3166: iinc #32, 1
    //   3169: goto -> 3130
    //   3172: bipush #80
    //   3174: aload_1
    //   3175: instanceof net/minecraft/world/entity/LivingEntity
    //   3178: ifeq -> 3212
    //   3181: aload_1
    //   3182: checkcast net/minecraft/world/entity/LivingEntity
    //   3185: astore #32
    //   3187: aload #32
    //   3189: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   3192: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3195: ifeq -> 3212
    //   3198: aload #32
    //   3200: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   3203: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   3206: invokevirtual m_19564_ : ()I
    //   3209: goto -> 3213
    //   3212: iconst_0
    //   3213: bipush #16
    //   3215: imul
    //   3216: iadd
    //   3217: i2d
    //   3218: dstore #27
    //   3220: aload_0
    //   3221: instanceof net/minecraft/server/level/ServerLevel
    //   3224: ifeq -> 3549
    //   3227: aload_0
    //   3228: checkcast net/minecraft/server/level/ServerLevel
    //   3231: astore #32
    //   3233: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ICE_SPEAR : Lnet/minecraftforge/registries/RegistryObject;
    //   3236: invokevirtual get : ()Ljava/lang/Object;
    //   3239: checkcast net/minecraft/world/entity/EntityType
    //   3242: aload #32
    //   3244: aconst_null
    //   3245: aconst_null
    //   3246: dload #5
    //   3248: dload #7
    //   3250: dload #9
    //   3252: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3255: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   3258: iconst_0
    //   3259: iconst_0
    //   3260: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   3263: astore #33
    //   3265: aload #33
    //   3267: ifnull -> 3549
    //   3270: aload #33
    //   3272: aload_0
    //   3273: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   3278: invokeinterface m_188501_ : ()F
    //   3283: ldc_w 360.0
    //   3286: fmul
    //   3287: invokevirtual m_146922_ : (F)V
    //   3290: aload_1
    //   3291: aload #33
    //   3293: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   3296: aload #33
    //   3298: astore #34
    //   3300: aload #34
    //   3302: aload_1
    //   3303: invokevirtual m_146908_ : ()F
    //   3306: invokevirtual m_146922_ : (F)V
    //   3309: aload #34
    //   3311: aload_1
    //   3312: invokevirtual m_146909_ : ()F
    //   3315: invokevirtual m_146926_ : (F)V
    //   3318: aload #34
    //   3320: aload #34
    //   3322: invokevirtual m_146908_ : ()F
    //   3325: invokevirtual m_5618_ : (F)V
    //   3328: aload #34
    //   3330: aload #34
    //   3332: invokevirtual m_146908_ : ()F
    //   3335: invokevirtual m_5616_ : (F)V
    //   3338: aload #34
    //   3340: aload #34
    //   3342: invokevirtual m_146908_ : ()F
    //   3345: putfield f_19859_ : F
    //   3348: aload #34
    //   3350: aload #34
    //   3352: invokevirtual m_146909_ : ()F
    //   3355: putfield f_19860_ : F
    //   3358: aload #34
    //   3360: instanceof net/minecraft/world/entity/LivingEntity
    //   3363: ifeq -> 3393
    //   3366: aload #34
    //   3368: checkcast net/minecraft/world/entity/LivingEntity
    //   3371: astore #35
    //   3373: aload #35
    //   3375: aload #35
    //   3377: invokevirtual m_146908_ : ()F
    //   3380: putfield f_20884_ : F
    //   3383: aload #35
    //   3385: aload #35
    //   3387: invokevirtual m_146908_ : ()F
    //   3390: putfield f_20886_ : F
    //   3393: aload #33
    //   3395: instanceof net/minecraft/world/entity/LivingEntity
    //   3398: ifeq -> 3435
    //   3401: aload #33
    //   3403: checkcast net/minecraft/world/entity/LivingEntity
    //   3406: astore #34
    //   3408: aload #34
    //   3410: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3413: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   3416: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3419: ifeq -> 3435
    //   3422: aload #34
    //   3424: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   3427: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3430: dload #27
    //   3432: invokevirtual m_22100_ : (D)V
    //   3435: aload #33
    //   3437: instanceof net/minecraft/world/entity/LivingEntity
    //   3440: ifeq -> 3458
    //   3443: aload #33
    //   3445: checkcast net/minecraft/world/entity/LivingEntity
    //   3448: astore #34
    //   3450: aload #34
    //   3452: dload #27
    //   3454: d2f
    //   3455: invokevirtual m_21153_ : (F)V
    //   3458: aload #33
    //   3460: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3463: ldc_w 'move'
    //   3466: dconst_0
    //   3467: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3470: aload #33
    //   3472: instanceof net/minecraft/world/entity/LivingEntity
    //   3475: ifeq -> 3525
    //   3478: aload #33
    //   3480: checkcast net/minecraft/world/entity/LivingEntity
    //   3483: astore #34
    //   3485: aload #34
    //   3487: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3490: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   3493: invokevirtual get : ()Ljava/lang/Object;
    //   3496: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3499: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3502: ifeq -> 3525
    //   3505: aload #34
    //   3507: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   3510: invokevirtual get : ()Ljava/lang/Object;
    //   3513: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3516: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3519: ldc2_w 3.0
    //   3522: invokevirtual m_22100_ : (D)V
    //   3525: aload #33
    //   3527: instanceof net/mcreator/jujutsucraft/entity/IceSpearEntity
    //   3530: ifeq -> 3541
    //   3533: aload #33
    //   3535: ldc_w 'fall'
    //   3538: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   3541: aload #32
    //   3543: aload #33
    //   3545: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   3548: pop
    //   3549: aload_0
    //   3550: instanceof net/minecraft/server/level/ServerLevel
    //   3553: ifeq -> 3588
    //   3556: aload_0
    //   3557: checkcast net/minecraft/server/level/ServerLevel
    //   3560: astore #32
    //   3562: aload #32
    //   3564: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_ICE : Lnet/minecraftforge/registries/RegistryObject;
    //   3567: invokevirtual get : ()Ljava/lang/Object;
    //   3570: checkcast net/minecraft/core/particles/SimpleParticleType
    //   3573: dload #5
    //   3575: dload #7
    //   3577: dload #9
    //   3579: iconst_4
    //   3580: dconst_1
    //   3581: dconst_1
    //   3582: dconst_1
    //   3583: dconst_0
    //   3584: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3587: pop
    //   3588: iinc #31, 1
    //   3591: goto -> 2979
    //   3594: aload_1
    //   3595: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3598: ldc_w 'cnt4'
    //   3601: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3604: ldc2_w 12.0
    //   3607: dcmpl
    //   3608: ifle -> 3621
    //   3611: aload_1
    //   3612: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3615: ldc 'skill'
    //   3617: dconst_0
    //   3618: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3621: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #42	-> 0
    //   #43	-> 4
    //   #44	-> 5
    //   #45	-> 7
    //   #46	-> 9
    //   #47	-> 12
    //   #48	-> 15
    //   #49	-> 18
    //   #50	-> 21
    //   #51	-> 24
    //   #52	-> 27
    //   #53	-> 30
    //   #54	-> 33
    //   #55	-> 36
    //   #56	-> 39
    //   #57	-> 42
    //   #58	-> 45
    //   #59	-> 48
    //   #60	-> 51
    //   #61	-> 71
    //   #62	-> 91
    //   #63	-> 115
    //   #64	-> 136
    //   #65	-> 160
    //   #66	-> 195
    //   #67	-> 208
    //   #68	-> 218
    //   #69	-> 224
    //   #70	-> 230
    //   #71	-> 236
    //   #72	-> 264
    //   #73	-> 288
    //   #74	-> 310
    //   #75	-> 343
    //   #74	-> 406
    //   #77	-> 409
    //   #78	-> 425
    //   #79	-> 439
    //   #80	-> 452
    //   #81	-> 461
    //   #82	-> 474
    //   #83	-> 482
    //   #85	-> 526
    //   #89	-> 564
    //   #90	-> 577
    //   #91	-> 610
    //   #92	-> 623
    //   #93	-> 649
    //   #94	-> 662
    //   #95	-> 696
    //   #96	-> 709
    //   #97	-> 735
    //   #98	-> 767
    //   #99	-> 795
    //   #100	-> 805
    //   #101	-> 827
    //   #102	-> 862
    //   #103	-> 897
    //   #104	-> 930
    //   #105	-> 965
    //   #109	-> 975
    //   #110	-> 987
    //   #112	-> 1011
    //   #114	-> 1018
    //   #115	-> 1048
    //   #122	-> 1067
    //   #123	-> 1079
    //   #124	-> 1108
    //   #125	-> 1121
    //   #126	-> 1134
    //   #127	-> 1145
    //   #128	-> 1157
    //   #129	-> 1186
    //   #130	-> 1199
    //   #131	-> 1212
    //   #132	-> 1223
    //   #133	-> 1250
    //   #134	-> 1261
    //   #135	-> 1295
    //   #136	-> 1320
    //   #137	-> 1338
    //   #138	-> 1351
    //   #139	-> 1364
    //   #140	-> 1375
    //   #141	-> 1396
    //   #142	-> 1405
    //   #143	-> 1426
    //   #144	-> 1449
    //   #146	-> 1452
    //   #139	-> 1458
    //   #150	-> 1464
    //   #151	-> 1511
    //   #152	-> 1524
    //   #153	-> 1556
    //   #154	-> 1561
    //   #155	-> 1581
    //   #157	-> 1587
    //   #158	-> 1591
    //   #159	-> 1606
    //   #160	-> 1614
    //   #161	-> 1624
    //   #162	-> 1634
    //   #163	-> 1644
    //   #164	-> 1654
    //   #165	-> 1669
    //   #166	-> 1679
    //   #169	-> 1689
    //   #170	-> 1718
    //   #171	-> 1731
    //   #172	-> 1746
    //   #173	-> 1754
    //   #174	-> 1789
    //   #176	-> 1809
    //   #177	-> 1813
    //   #178	-> 1832
    //   #179	-> 1883
    //   #178	-> 1912
    //   #182	-> 1916
    //   #183	-> 1928
    //   #184	-> 1940
    //   #185	-> 1952
    //   #189	-> 1960
    //   #190	-> 1974
    //   #191	-> 1988
    //   #193	-> 2005
    //   #194	-> 2027
    //   #195	-> 2042
    //   #196	-> 2055
    //   #197	-> 2064
    //   #198	-> 2077
    //   #199	-> 2085
    //   #201	-> 2128
    //   #204	-> 2165
    //   #205	-> 2178
    //   #206	-> 2186
    //   #208	-> 2230
    //   #211	-> 2268
    //   #212	-> 2283
    //   #213	-> 2288
    //   #214	-> 2291
    //   #215	-> 2301
    //   #216	-> 2354
    //   #217	-> 2407
    //   #219	-> 2460
    //   #220	-> 2475
    //   #221	-> 2507
    //   #222	-> 2538
    //   #223	-> 2544
    //   #224	-> 2579
    //   #225	-> 2589
    //   #226	-> 2592
    //   #227	-> 2599
    //   #228	-> 2617
    //   #229	-> 2624
    //   #233	-> 2627
    //   #235	-> 2630
    //   #236	-> 2635
    //   #238	-> 2638
    //   #214	-> 2646
    //   #240	-> 2652
    //   #241	-> 2664
    //   #242	-> 2676
    //   #244	-> 2688
    //   #245	-> 2705
    //   #246	-> 2716
    //   #247	-> 2726
    //   #248	-> 2741
    //   #249	-> 2762
    //   #250	-> 2774
    //   #251	-> 2795
    //   #252	-> 2808
    //   #253	-> 2834
    //   #254	-> 2847
    //   #255	-> 2879
    //   #256	-> 2907
    //   #246	-> 2931
    //   #259	-> 2937
    //   #260	-> 2954
    //   #261	-> 2976
    //   #262	-> 2985
    //   #263	-> 2997
    //   #264	-> 3006
    //   #265	-> 3027
    //   #266	-> 3039
    //   #267	-> 3060
    //   #268	-> 3081
    //   #269	-> 3091
    //   #270	-> 3097
    //   #271	-> 3118
    //   #268	-> 3121
    //   #275	-> 3127
    //   #276	-> 3137
    //   #277	-> 3160
    //   #275	-> 3166
    //   #282	-> 3172
    //   #283	-> 3220
    //   #284	-> 3233
    //   #285	-> 3265
    //   #286	-> 3270
    //   #287	-> 3290
    //   #289	-> 3296
    //   #290	-> 3300
    //   #291	-> 3309
    //   #292	-> 3318
    //   #293	-> 3328
    //   #294	-> 3338
    //   #295	-> 3348
    //   #296	-> 3358
    //   #297	-> 3373
    //   #298	-> 3383
    //   #301	-> 3393
    //   #302	-> 3422
    //   #303	-> 3435
    //   #304	-> 3450
    //   #305	-> 3458
    //   #306	-> 3470
    //   #307	-> 3505
    //   #308	-> 3525
    //   #309	-> 3533
    //   #311	-> 3541
    //   #314	-> 3549
    //   #315	-> 3562
    //   #261	-> 3588
    //   #317	-> 3594
    //   #318	-> 3611
    //   #322	-> 3621
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   104	32	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   149	46	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   249	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   277	33	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   331	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   356	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   391	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   452	9	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   474	90	31	_level	Lnet/minecraft/world/level/Level;
    //   577	33	31	_level	Lnet/minecraft/server/level/ServerLevel;
    //   623	26	31	_level	Lnet/minecraft/server/level/ServerLevel;
    //   662	34	31	_level	Lnet/minecraft/server/level/ServerLevel;
    //   709	26	31	_level	Lnet/minecraft/server/level/ServerLevel;
    //   780	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   840	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   875	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   910	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   943	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1048	19	31	_setval	D
    //   1367	97	31	index0	I
    //   1479	25	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1669	20	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1591	98	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   1704	27	33	_livingEntity73	Lnet/minecraft/world/entity/LivingEntity;
    //   1746	8	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1769	40	33	_livingEntity77	Lnet/minecraft/world/entity/LivingEntity;
    //   1813	103	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   1556	404	32	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1524	436	31	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2055	9	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2077	88	31	_level	Lnet/minecraft/world/level/Level;
    //   2178	90	31	_level	Lnet/minecraft/world/level/Level;
    //   2538	89	35	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   2475	155	32	_center	Lnet/minecraft/world/phys/Vec3;
    //   2507	123	33	_entfound	Ljava/util/List;
    //   2294	358	31	index1	I
    //   2808	26	32	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2847	32	32	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2719	218	31	index2	I
    //   3084	43	32	index4	I
    //   3130	42	32	index5	I
    //   3187	25	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3373	20	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3300	93	34	_ent	Lnet/minecraft/world/entity/Entity;
    //   3408	27	34	_livingEntity143	Lnet/minecraft/world/entity/LivingEntity;
    //   3450	8	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3485	40	34	_livingEntity149	Lnet/minecraft/world/entity/LivingEntity;
    //   3265	284	33	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   3233	316	32	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   3562	26	32	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2979	615	31	index3	I
    //   0	3622	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3622	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	3615	2	logic_a	Z
    //   9	3613	3	logic_b	Z
    //   12	3610	4	SUCCESS	Z
    //   15	3607	5	x_pos	D
    //   18	3604	7	y_pos	D
    //   21	3601	9	z_pos	D
    //   24	3598	11	yaw	D
    //   27	3595	13	picth	D
    //   30	3592	15	num1	D
    //   33	3589	17	range	D
    //   36	3586	19	num2	D
    //   39	3583	21	num3	D
    //   42	3580	23	CNT6	D
    //   45	3577	25	range_2	D
    //   48	3574	27	HP	D
    //   51	3571	29	dis	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   2507	123	33	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\IcefallProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */