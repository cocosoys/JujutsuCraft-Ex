package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SummonRabbitEscapeProcedure {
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
    //   33: aload #7
    //   35: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   38: ldc 'cnt1'
    //   40: aload #7
    //   42: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   45: ldc 'cnt1'
    //   47: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   50: dconst_1
    //   51: dadd
    //   52: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   55: aload #7
    //   57: instanceof net/minecraft/world/entity/player/Player
    //   60: ifne -> 111
    //   63: aload #7
    //   65: instanceof net/minecraft/world/entity/LivingEntity
    //   68: ifeq -> 111
    //   71: aload #7
    //   73: checkcast net/minecraft/world/entity/LivingEntity
    //   76: astore #24
    //   78: aload #24
    //   80: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   83: invokevirtual m_5776_ : ()Z
    //   86: ifne -> 111
    //   89: aload #24
    //   91: new net/minecraft/world/effect/MobEffectInstance
    //   94: dup
    //   95: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   98: bipush #10
    //   100: bipush #9
    //   102: iconst_0
    //   103: iconst_0
    //   104: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   107: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   110: pop
    //   111: aload #7
    //   113: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   116: ldc 'cnt1'
    //   118: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   121: dconst_1
    //   122: dcmpl
    //   123: ifne -> 149
    //   126: aload #7
    //   128: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   131: ldc 'cnt4'
    //   133: ldc2_w 0.025
    //   136: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   139: aload_0
    //   140: dload_1
    //   141: dload_3
    //   142: dload #5
    //   144: aload #7
    //   146: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   149: aload #7
    //   151: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   154: ldc 'cnt1'
    //   156: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   159: ldc2_w 15.0
    //   162: dcmpg
    //   163: ifge -> 227
    //   166: aload #7
    //   168: instanceof net/minecraft/world/entity/LivingEntity
    //   171: ifeq -> 221
    //   174: aload #7
    //   176: checkcast net/minecraft/world/entity/LivingEntity
    //   179: astore #24
    //   181: aload #24
    //   183: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   186: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   189: invokevirtual get : ()Ljava/lang/Object;
    //   192: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   195: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   198: ifeq -> 221
    //   201: aload #24
    //   203: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   206: invokevirtual get : ()Ljava/lang/Object;
    //   209: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   212: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   215: ldc2_w 20.0
    //   218: invokevirtual m_22100_ : (D)V
    //   221: aload_0
    //   222: aload #7
    //   224: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   227: aload #7
    //   229: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   232: ldc 'cnt1'
    //   234: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   237: ldc2_w 5.0
    //   240: dcmpl
    //   241: ifle -> 1434
    //   244: aload #7
    //   246: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   249: ldc 'cnt1'
    //   251: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   254: ldc2_w 26.0
    //   257: dcmpg
    //   258: ifge -> 1434
    //   261: aload #7
    //   263: invokevirtual m_146908_ : ()F
    //   266: f2d
    //   267: dstore #16
    //   269: aload #7
    //   271: invokevirtual m_146909_ : ()F
    //   274: f2d
    //   275: dstore #18
    //   277: aload #7
    //   279: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   282: ldc 'friend_num'
    //   284: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   287: dconst_0
    //   288: dcmpl
    //   289: ifne -> 305
    //   292: aload #7
    //   294: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   297: ldc 'friend_num'
    //   299: invokestatic random : ()D
    //   302: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   305: iconst_0
    //   306: istore #24
    //   308: iload #24
    //   310: iconst_2
    //   311: if_icmpge -> 1274
    //   314: aload #7
    //   316: astore #25
    //   318: aload #25
    //   320: dload #16
    //   322: invokestatic random : ()D
    //   325: ldc2_w 180.0
    //   328: dmul
    //   329: dadd
    //   330: ldc2_w 90.0
    //   333: dsub
    //   334: d2f
    //   335: invokevirtual m_146922_ : (F)V
    //   338: aload #25
    //   340: invokestatic random : ()D
    //   343: ldc2_w 22.5
    //   346: dmul
    //   347: ldc2_w 11.25
    //   350: dsub
    //   351: d2f
    //   352: invokevirtual m_146926_ : (F)V
    //   355: aload #25
    //   357: aload #25
    //   359: invokevirtual m_146908_ : ()F
    //   362: invokevirtual m_5618_ : (F)V
    //   365: aload #25
    //   367: aload #25
    //   369: invokevirtual m_146908_ : ()F
    //   372: invokevirtual m_5616_ : (F)V
    //   375: aload #25
    //   377: aload #25
    //   379: invokevirtual m_146908_ : ()F
    //   382: putfield f_19859_ : F
    //   385: aload #25
    //   387: aload #25
    //   389: invokevirtual m_146909_ : ()F
    //   392: putfield f_19860_ : F
    //   395: aload #25
    //   397: instanceof net/minecraft/world/entity/LivingEntity
    //   400: ifeq -> 430
    //   403: aload #25
    //   405: checkcast net/minecraft/world/entity/LivingEntity
    //   408: astore #26
    //   410: aload #26
    //   412: aload #26
    //   414: invokevirtual m_146908_ : ()F
    //   417: putfield f_20884_ : F
    //   420: aload #26
    //   422: aload #26
    //   424: invokevirtual m_146908_ : ()F
    //   427: putfield f_20886_ : F
    //   430: dconst_1
    //   431: invokestatic random : ()D
    //   434: ldc2_w 5.0
    //   437: dmul
    //   438: dadd
    //   439: dstore #22
    //   441: aload #7
    //   443: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   446: new net/minecraft/world/level/ClipContext
    //   449: dup
    //   450: aload #7
    //   452: fconst_1
    //   453: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   456: aload #7
    //   458: fconst_1
    //   459: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   462: aload #7
    //   464: fconst_1
    //   465: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   468: dload #22
    //   470: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   473: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   476: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   479: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   482: aload #7
    //   484: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   487: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   490: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   493: invokevirtual m_123341_ : ()I
    //   496: i2d
    //   497: invokestatic random : ()D
    //   500: dadd
    //   501: ldc2_w 0.5
    //   504: dsub
    //   505: dstore #10
    //   507: aload #7
    //   509: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   512: new net/minecraft/world/level/ClipContext
    //   515: dup
    //   516: aload #7
    //   518: fconst_1
    //   519: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   522: aload #7
    //   524: fconst_1
    //   525: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   528: aload #7
    //   530: fconst_1
    //   531: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   534: dload #22
    //   536: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   539: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   542: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   545: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   548: aload #7
    //   550: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   553: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   556: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   559: invokevirtual m_123342_ : ()I
    //   562: i2d
    //   563: invokestatic random : ()D
    //   566: dadd
    //   567: ldc2_w 0.5
    //   570: dsub
    //   571: dstore #12
    //   573: aload #7
    //   575: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   578: new net/minecraft/world/level/ClipContext
    //   581: dup
    //   582: aload #7
    //   584: fconst_1
    //   585: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   588: aload #7
    //   590: fconst_1
    //   591: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   594: aload #7
    //   596: fconst_1
    //   597: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   600: dload #22
    //   602: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   605: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   608: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   611: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   614: aload #7
    //   616: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   619: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   622: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   625: invokevirtual m_123343_ : ()I
    //   628: i2d
    //   629: invokestatic random : ()D
    //   632: dadd
    //   633: ldc2_w 0.5
    //   636: dsub
    //   637: dstore #14
    //   639: aload_0
    //   640: instanceof net/minecraft/server/level/ServerLevel
    //   643: ifeq -> 679
    //   646: aload_0
    //   647: checkcast net/minecraft/server/level/ServerLevel
    //   650: astore #25
    //   652: aload #25
    //   654: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   657: dload #10
    //   659: dload #12
    //   661: dload #14
    //   663: bipush #10
    //   665: ldc2_w 0.25
    //   668: ldc2_w 0.25
    //   671: ldc2_w 0.25
    //   674: dconst_0
    //   675: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   678: pop
    //   679: aload_0
    //   680: instanceof net/minecraft/world/level/Level
    //   683: ifeq -> 782
    //   686: aload_0
    //   687: checkcast net/minecraft/world/level/Level
    //   690: astore #25
    //   692: aload #25
    //   694: invokevirtual m_5776_ : ()Z
    //   697: ifne -> 744
    //   700: aload #25
    //   702: aconst_null
    //   703: dload #10
    //   705: dload #12
    //   707: dload #14
    //   709: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   712: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   715: new net/minecraft/resources/ResourceLocation
    //   718: dup
    //   719: ldc_w 'entity.item.pickup'
    //   722: invokespecial <init> : (Ljava/lang/String;)V
    //   725: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   730: checkcast net/minecraft/sounds/SoundEvent
    //   733: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   736: fconst_1
    //   737: fconst_1
    //   738: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   741: goto -> 782
    //   744: aload #25
    //   746: dload #10
    //   748: dload #12
    //   750: dload #14
    //   752: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   755: new net/minecraft/resources/ResourceLocation
    //   758: dup
    //   759: ldc_w 'entity.item.pickup'
    //   762: invokespecial <init> : (Ljava/lang/String;)V
    //   765: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   770: checkcast net/minecraft/sounds/SoundEvent
    //   773: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   776: fconst_1
    //   777: fconst_1
    //   778: iconst_0
    //   779: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   782: aload_0
    //   783: instanceof net/minecraft/server/level/ServerLevel
    //   786: ifeq -> 1268
    //   789: aload_0
    //   790: checkcast net/minecraft/server/level/ServerLevel
    //   793: astore #25
    //   795: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.RABBIT_ESCAPE : Lnet/minecraftforge/registries/RegistryObject;
    //   798: invokevirtual get : ()Ljava/lang/Object;
    //   801: checkcast net/minecraft/world/entity/EntityType
    //   804: aload #25
    //   806: aconst_null
    //   807: aconst_null
    //   808: dload #10
    //   810: dload #12
    //   812: dload #14
    //   814: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   817: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   820: iconst_0
    //   821: iconst_0
    //   822: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   825: astore #26
    //   827: aload #26
    //   829: ifnull -> 1268
    //   832: aload #26
    //   834: aload_0
    //   835: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   840: invokeinterface m_188501_ : ()F
    //   845: ldc_w 360.0
    //   848: fmul
    //   849: invokevirtual m_146922_ : (F)V
    //   852: aload #26
    //   854: astore #27
    //   856: aload #27
    //   858: aload #7
    //   860: invokevirtual m_146908_ : ()F
    //   863: invokevirtual m_146922_ : (F)V
    //   866: aload #27
    //   868: aload #7
    //   870: invokevirtual m_146909_ : ()F
    //   873: invokevirtual m_146926_ : (F)V
    //   876: aload #27
    //   878: aload #27
    //   880: invokevirtual m_146908_ : ()F
    //   883: invokevirtual m_5618_ : (F)V
    //   886: aload #27
    //   888: aload #27
    //   890: invokevirtual m_146908_ : ()F
    //   893: invokevirtual m_5616_ : (F)V
    //   896: aload #27
    //   898: aload #27
    //   900: invokevirtual m_146908_ : ()F
    //   903: putfield f_19859_ : F
    //   906: aload #27
    //   908: aload #27
    //   910: invokevirtual m_146909_ : ()F
    //   913: putfield f_19860_ : F
    //   916: aload #27
    //   918: instanceof net/minecraft/world/entity/LivingEntity
    //   921: ifeq -> 951
    //   924: aload #27
    //   926: checkcast net/minecraft/world/entity/LivingEntity
    //   929: astore #28
    //   931: aload #28
    //   933: aload #28
    //   935: invokevirtual m_146908_ : ()F
    //   938: putfield f_20884_ : F
    //   941: aload #28
    //   943: aload #28
    //   945: invokevirtual m_146908_ : ()F
    //   948: putfield f_20886_ : F
    //   951: aload #26
    //   953: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   956: ldc_w 'OWNER_UUID'
    //   959: aload #7
    //   961: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   964: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   967: aload #26
    //   969: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   972: ldc_w 'friend_num2'
    //   975: aload #7
    //   977: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   980: ldc 'friend_num'
    //   982: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   985: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   988: aload #7
    //   990: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   993: ldc_w 'TenShadowsTechnique8'
    //   996: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   999: dconst_1
    //   1000: dcmpl
    //   1001: ifeq -> 1065
    //   1004: aload #7
    //   1006: instanceof net/minecraft/server/level/ServerPlayer
    //   1009: ifeq -> 1182
    //   1012: aload #7
    //   1014: checkcast net/minecraft/server/level/ServerPlayer
    //   1017: astore #27
    //   1019: aload #27
    //   1021: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1024: instanceof net/minecraft/server/level/ServerLevel
    //   1027: ifeq -> 1182
    //   1030: aload #27
    //   1032: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1035: aload #27
    //   1037: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1040: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1043: new net/minecraft/resources/ResourceLocation
    //   1046: dup
    //   1047: ldc_w 'jujutsucraft:skill_rabbit_escape'
    //   1050: invokespecial <init> : (Ljava/lang/String;)V
    //   1053: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1056: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1059: invokevirtual m_8193_ : ()Z
    //   1062: ifeq -> 1182
    //   1065: aload #26
    //   1067: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1070: ldc 'friend_num'
    //   1072: aload #7
    //   1074: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1077: ldc 'friend_num'
    //   1079: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1082: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1085: aload #26
    //   1087: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1090: ldc_w 'Ambush'
    //   1093: iconst_1
    //   1094: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1097: aload #26
    //   1099: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1102: ldc_w 'Player'
    //   1105: aload #7
    //   1107: instanceof net/minecraft/world/entity/player/Player
    //   1110: ifne -> 1127
    //   1113: aload #7
    //   1115: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1118: ldc_w 'Player'
    //   1121: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1124: ifeq -> 1131
    //   1127: iconst_1
    //   1128: goto -> 1132
    //   1131: iconst_0
    //   1132: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1135: aload #26
    //   1137: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1140: ldc_w 'JujutsuSorcerer'
    //   1143: aload #7
    //   1145: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1148: ldc_w 'JujutsuSorcerer'
    //   1151: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1154: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1157: aload #26
    //   1159: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1162: ldc_w 'CurseUser'
    //   1165: aload #7
    //   1167: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1170: ldc_w 'CurseUser'
    //   1173: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1176: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1179: goto -> 1219
    //   1182: aload #26
    //   1184: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1187: ldc_w 'TARGET_UUID'
    //   1190: aload #7
    //   1192: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1195: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1198: aload #26
    //   1200: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1203: ldc_w 'friend_num_worker'
    //   1206: aload #7
    //   1208: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1211: ldc 'friend_num'
    //   1213: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1216: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1219: aload #7
    //   1221: instanceof net/minecraft/world/entity/player/Player
    //   1224: ifeq -> 1260
    //   1227: aload #26
    //   1229: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1232: ldc_w 'BaseCursePower'
    //   1235: aload #7
    //   1237: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1240: ldc_w 'cnt10'
    //   1243: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1246: ldc2_w 40.0
    //   1249: ddiv
    //   1250: invokestatic floor : (D)D
    //   1253: dconst_1
    //   1254: invokestatic max : (DD)D
    //   1257: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1260: aload #25
    //   1262: aload #26
    //   1264: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1267: pop
    //   1268: iinc #24, 1
    //   1271: goto -> 308
    //   1274: aload #7
    //   1276: astore #24
    //   1278: aload #24
    //   1280: dload #16
    //   1282: d2f
    //   1283: invokevirtual m_146922_ : (F)V
    //   1286: aload #24
    //   1288: dload #18
    //   1290: d2f
    //   1291: invokevirtual m_146926_ : (F)V
    //   1294: aload #24
    //   1296: aload #24
    //   1298: invokevirtual m_146908_ : ()F
    //   1301: invokevirtual m_5618_ : (F)V
    //   1304: aload #24
    //   1306: aload #24
    //   1308: invokevirtual m_146908_ : ()F
    //   1311: invokevirtual m_5616_ : (F)V
    //   1314: aload #24
    //   1316: aload #24
    //   1318: invokevirtual m_146908_ : ()F
    //   1321: putfield f_19859_ : F
    //   1324: aload #24
    //   1326: aload #24
    //   1328: invokevirtual m_146909_ : ()F
    //   1331: putfield f_19860_ : F
    //   1334: aload #24
    //   1336: instanceof net/minecraft/world/entity/LivingEntity
    //   1339: ifeq -> 1369
    //   1342: aload #24
    //   1344: checkcast net/minecraft/world/entity/LivingEntity
    //   1347: astore #25
    //   1349: aload #25
    //   1351: aload #25
    //   1353: invokevirtual m_146908_ : ()F
    //   1356: putfield f_20884_ : F
    //   1359: aload #25
    //   1361: aload #25
    //   1363: invokevirtual m_146908_ : ()F
    //   1366: putfield f_20886_ : F
    //   1369: aload #7
    //   1371: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1374: ldc 'cnt1'
    //   1376: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1379: ldc2_w 25.0
    //   1382: dcmpl
    //   1383: iflt -> 1434
    //   1386: aload #7
    //   1388: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1391: ldc_w 'TenShadowsTechnique8'
    //   1394: ldc2_w -1.0
    //   1397: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1400: iconst_1
    //   1401: istore #24
    //   1403: aload #7
    //   1405: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1408: aconst_null
    //   1409: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1412: iload #24
    //   1414: aload #7
    //   1416: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1421: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1424: aload_0
    //   1425: dload_1
    //   1426: dload_3
    //   1427: dload #5
    //   1429: aload #7
    //   1431: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1434: aload #7
    //   1436: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1439: ldc 'cnt1'
    //   1441: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1444: ldc2_w 35.0
    //   1447: dcmpl
    //   1448: ifle -> 1618
    //   1451: aload #7
    //   1453: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1456: ldc_w 'skill'
    //   1459: dconst_0
    //   1460: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1463: new net/minecraft/world/phys/Vec3
    //   1466: dup
    //   1467: dload_1
    //   1468: dload_3
    //   1469: dload #5
    //   1471: invokespecial <init> : (DDD)V
    //   1474: astore #24
    //   1476: aload_0
    //   1477: ldc net/minecraft/world/entity/Entity
    //   1479: new net/minecraft/world/phys/AABB
    //   1482: dup
    //   1483: aload #24
    //   1485: aload #24
    //   1487: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1490: ldc2_w 16.0
    //   1493: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1496: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1501: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1506: astore #25
    //   1508: aload #25
    //   1510: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1515: astore #26
    //   1517: aload #26
    //   1519: invokeinterface hasNext : ()Z
    //   1524: ifeq -> 1618
    //   1527: aload #26
    //   1529: invokeinterface next : ()Ljava/lang/Object;
    //   1534: checkcast net/minecraft/world/entity/Entity
    //   1537: astore #27
    //   1539: aload #27
    //   1541: instanceof net/mcreator/jujutsucraft/entity/HoshiKiraraEntity
    //   1544: ifeq -> 1615
    //   1547: aload #27
    //   1549: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   1552: new net/minecraft/world/phys/Vec3
    //   1555: dup
    //   1556: dload_1
    //   1557: dload_3
    //   1558: dload #5
    //   1560: invokespecial <init> : (DDD)V
    //   1563: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   1566: aload_0
    //   1567: instanceof net/minecraft/server/level/ServerLevel
    //   1570: ifeq -> 1615
    //   1573: aload_0
    //   1574: checkcast net/minecraft/server/level/ServerLevel
    //   1577: astore #28
    //   1579: aload #28
    //   1581: getstatic net/minecraft/core/particles/ParticleTypes.f_123750_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1584: aload #27
    //   1586: invokevirtual m_20185_ : ()D
    //   1589: aload #27
    //   1591: invokevirtual m_20186_ : ()D
    //   1594: aload #27
    //   1596: invokevirtual m_20206_ : ()F
    //   1599: f2d
    //   1600: dadd
    //   1601: aload #27
    //   1603: invokevirtual m_20189_ : ()D
    //   1606: iconst_1
    //   1607: dconst_0
    //   1608: dconst_0
    //   1609: dconst_0
    //   1610: dconst_0
    //   1611: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1614: pop
    //   1615: goto -> 1517
    //   1618: return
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
    //   #45	-> 55
    //   #46	-> 63
    //   #47	-> 89
    //   #49	-> 111
    //   #50	-> 126
    //   #51	-> 139
    //   #53	-> 149
    //   #54	-> 166
    //   #55	-> 201
    //   #56	-> 221
    //   #58	-> 227
    //   #59	-> 261
    //   #60	-> 269
    //   #61	-> 277
    //   #62	-> 292
    //   #64	-> 305
    //   #66	-> 314
    //   #67	-> 318
    //   #68	-> 338
    //   #69	-> 355
    //   #70	-> 365
    //   #71	-> 375
    //   #72	-> 385
    //   #73	-> 395
    //   #74	-> 410
    //   #75	-> 420
    //   #78	-> 430
    //   #79	-> 441
    //   #80	-> 497
    //   #81	-> 507
    //   #82	-> 563
    //   #83	-> 573
    //   #84	-> 629
    //   #85	-> 639
    //   #86	-> 652
    //   #87	-> 679
    //   #88	-> 692
    //   #89	-> 700
    //   #91	-> 744
    //   #94	-> 782
    //   #95	-> 795
    //   #96	-> 827
    //   #97	-> 832
    //   #99	-> 852
    //   #100	-> 856
    //   #101	-> 866
    //   #102	-> 876
    //   #103	-> 886
    //   #104	-> 896
    //   #105	-> 906
    //   #106	-> 916
    //   #107	-> 931
    //   #108	-> 941
    //   #111	-> 951
    //   #112	-> 967
    //   #113	-> 988
    //   #114	-> 1032
    //   #115	-> 1065
    //   #116	-> 1085
    //   #117	-> 1097
    //   #118	-> 1135
    //   #119	-> 1157
    //   #121	-> 1182
    //   #122	-> 1198
    //   #124	-> 1219
    //   #125	-> 1227
    //   #127	-> 1260
    //   #64	-> 1268
    //   #132	-> 1274
    //   #133	-> 1278
    //   #134	-> 1286
    //   #135	-> 1294
    //   #136	-> 1304
    //   #137	-> 1314
    //   #138	-> 1324
    //   #139	-> 1334
    //   #140	-> 1349
    //   #141	-> 1359
    //   #144	-> 1369
    //   #145	-> 1386
    //   #147	-> 1400
    //   #148	-> 1403
    //   #153	-> 1424
    //   #156	-> 1434
    //   #157	-> 1451
    //   #159	-> 1463
    //   #160	-> 1476
    //   #161	-> 1508
    //   #162	-> 1539
    //   #163	-> 1547
    //   #164	-> 1566
    //   #165	-> 1579
    //   #167	-> 1615
    //   #170	-> 1618
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   78	33	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   181	40	24	_livingEntity7	Lnet/minecraft/world/entity/LivingEntity;
    //   410	20	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   318	112	25	_ent	Lnet/minecraft/world/entity/Entity;
    //   652	27	25	_level	Lnet/minecraft/server/level/ServerLevel;
    //   692	90	25	_level	Lnet/minecraft/world/level/Level;
    //   931	20	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   856	95	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   1019	46	27	_plr31	Lnet/minecraft/server/level/ServerPlayer;
    //   827	441	26	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   795	473	25	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   308	966	24	index0	I
    //   1349	20	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1278	91	24	_ent	Lnet/minecraft/world/entity/Entity;
    //   1403	21	24	_setval	Z
    //   1579	36	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1539	76	27	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1476	142	24	_center	Lnet/minecraft/world/phys/Vec3;
    //   1508	110	25	_entfound	Ljava/util/List;
    //   0	1619	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1619	1	x	D
    //   0	1619	3	y	D
    //   0	1619	5	z	D
    //   0	1619	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1610	8	logic_a	Z
    //   12	1607	9	logic_b	Z
    //   15	1604	10	x_pos	D
    //   18	1601	12	y_pos	D
    //   21	1598	14	z_pos	D
    //   24	1595	16	yaw	D
    //   27	1592	18	picth	D
    //   30	1589	20	NUM_SUM	D
    //   33	1586	22	dis	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1508	110	25	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SummonRabbitEscapeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */