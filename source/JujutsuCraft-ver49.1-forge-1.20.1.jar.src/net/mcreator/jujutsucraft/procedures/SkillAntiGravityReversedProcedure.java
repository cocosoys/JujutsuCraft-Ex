package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillAntiGravityReversedProcedure {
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
    //   30: aload_1
    //   31: instanceof net/minecraft/world/entity/LivingEntity
    //   34: ifeq -> 68
    //   37: aload_1
    //   38: checkcast net/minecraft/world/entity/LivingEntity
    //   41: astore #19
    //   43: aload #19
    //   45: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   48: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   51: ifeq -> 68
    //   54: aload #19
    //   56: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   59: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   62: invokevirtual m_19564_ : ()I
    //   65: goto -> 69
    //   68: iconst_0
    //   69: bipush #50
    //   71: invokestatic min : (II)I
    //   74: i2d
    //   75: dstore #5
    //   77: aload_1
    //   78: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   81: dstore #7
    //   83: dconst_1
    //   84: aload_1
    //   85: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   88: ldc 'cnt6'
    //   90: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   93: ldc2_w 0.1
    //   96: dmul
    //   97: dadd
    //   98: dstore_3
    //   99: aload_1
    //   100: invokevirtual m_20205_ : ()F
    //   103: f2d
    //   104: ldc2_w 3.0
    //   107: dload #7
    //   109: dmul
    //   110: dadd
    //   111: dstore #17
    //   113: aload_1
    //   114: invokevirtual m_20185_ : ()D
    //   117: dstore #9
    //   119: aload_1
    //   120: invokevirtual m_20186_ : ()D
    //   123: dstore #11
    //   125: aload_1
    //   126: invokevirtual m_20189_ : ()D
    //   129: dstore #13
    //   131: aload_1
    //   132: instanceof net/minecraft/world/entity/Mob
    //   135: ifeq -> 152
    //   138: aload_1
    //   139: checkcast net/minecraft/world/entity/Mob
    //   142: astore #19
    //   144: aload #19
    //   146: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   149: goto -> 153
    //   152: aconst_null
    //   153: instanceof net/minecraft/world/entity/LivingEntity
    //   156: ifeq -> 269
    //   159: aload_1
    //   160: instanceof net/minecraft/world/entity/Mob
    //   163: ifeq -> 180
    //   166: aload_1
    //   167: checkcast net/minecraft/world/entity/Mob
    //   170: astore #20
    //   172: aload #20
    //   174: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   177: goto -> 181
    //   180: aconst_null
    //   181: invokevirtual m_20185_ : ()D
    //   184: aload_1
    //   185: instanceof net/minecraft/world/entity/Mob
    //   188: ifeq -> 205
    //   191: aload_1
    //   192: checkcast net/minecraft/world/entity/Mob
    //   195: astore #21
    //   197: aload #21
    //   199: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   202: goto -> 206
    //   205: aconst_null
    //   206: invokevirtual m_20186_ : ()D
    //   209: aload_1
    //   210: instanceof net/minecraft/world/entity/Mob
    //   213: ifeq -> 230
    //   216: aload_1
    //   217: checkcast net/minecraft/world/entity/Mob
    //   220: astore #20
    //   222: aload #20
    //   224: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   227: goto -> 231
    //   230: aconst_null
    //   231: invokevirtual m_20206_ : ()F
    //   234: f2d
    //   235: ldc2_w 0.5
    //   238: dmul
    //   239: dadd
    //   240: aload_1
    //   241: instanceof net/minecraft/world/entity/Mob
    //   244: ifeq -> 261
    //   247: aload_1
    //   248: checkcast net/minecraft/world/entity/Mob
    //   251: astore #20
    //   253: aload #20
    //   255: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   258: goto -> 262
    //   261: aconst_null
    //   262: invokevirtual m_20189_ : ()D
    //   265: aload_1
    //   266: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   269: aload_1
    //   270: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   273: ldc 'cnt1'
    //   275: aload_1
    //   276: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   279: ldc 'cnt1'
    //   281: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   284: dconst_1
    //   285: dadd
    //   286: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   289: aload_1
    //   290: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   293: ldc 'cnt2'
    //   295: aload_1
    //   296: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   299: ldc 'cnt2'
    //   301: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   304: dconst_1
    //   305: dadd
    //   306: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   309: aload_1
    //   310: instanceof net/minecraft/world/entity/LivingEntity
    //   313: ifeq -> 368
    //   316: aload_1
    //   317: checkcast net/minecraft/world/entity/LivingEntity
    //   320: astore #19
    //   322: aload #19
    //   324: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   327: invokevirtual m_5776_ : ()Z
    //   330: ifne -> 368
    //   333: aload #19
    //   335: new net/minecraft/world/effect/MobEffectInstance
    //   338: dup
    //   339: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   342: invokevirtual get : ()Ljava/lang/Object;
    //   345: checkcast net/minecraft/world/effect/MobEffect
    //   348: aload_1
    //   349: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   352: ldc 'COOLDOWN_TICKS'
    //   354: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   357: d2i
    //   358: iconst_0
    //   359: iconst_0
    //   360: iconst_0
    //   361: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   364: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   367: pop
    //   368: aload_1
    //   369: new net/minecraft/world/phys/Vec3
    //   372: dup
    //   373: dconst_0
    //   374: aload_1
    //   375: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   378: invokevirtual m_7098_ : ()D
    //   381: dconst_0
    //   382: invokestatic min : (DD)D
    //   385: dconst_0
    //   386: invokespecial <init> : (DDD)V
    //   389: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   392: aload_1
    //   393: instanceof net/minecraft/world/entity/LivingEntity
    //   396: ifeq -> 438
    //   399: aload_1
    //   400: checkcast net/minecraft/world/entity/LivingEntity
    //   403: astore #19
    //   405: aload #19
    //   407: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   410: invokevirtual m_5776_ : ()Z
    //   413: ifne -> 438
    //   416: aload #19
    //   418: new net/minecraft/world/effect/MobEffectInstance
    //   421: dup
    //   422: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   425: bipush #10
    //   427: bipush #9
    //   429: iconst_0
    //   430: iconst_0
    //   431: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   434: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   437: pop
    //   438: aload_1
    //   439: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   442: ldc 'cnt1'
    //   444: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   447: dconst_1
    //   448: dcmpl
    //   449: ifne -> 831
    //   452: aload_0
    //   453: instanceof net/minecraft/world/level/Level
    //   456: ifeq -> 555
    //   459: aload_0
    //   460: checkcast net/minecraft/world/level/Level
    //   463: astore #19
    //   465: aload #19
    //   467: invokevirtual m_5776_ : ()Z
    //   470: ifne -> 517
    //   473: aload #19
    //   475: aconst_null
    //   476: dload #9
    //   478: dload #11
    //   480: dload #13
    //   482: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   485: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   488: new net/minecraft/resources/ResourceLocation
    //   491: dup
    //   492: ldc 'jujutsucraft:gravity'
    //   494: invokespecial <init> : (Ljava/lang/String;)V
    //   497: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   502: checkcast net/minecraft/sounds/SoundEvent
    //   505: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   508: fconst_1
    //   509: ldc 0.5
    //   511: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   514: goto -> 555
    //   517: aload #19
    //   519: dload #9
    //   521: dload #11
    //   523: dload #13
    //   525: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   528: new net/minecraft/resources/ResourceLocation
    //   531: dup
    //   532: ldc 'jujutsucraft:gravity'
    //   534: invokespecial <init> : (Ljava/lang/String;)V
    //   537: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   542: checkcast net/minecraft/sounds/SoundEvent
    //   545: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   548: fconst_1
    //   549: ldc 0.5
    //   551: iconst_0
    //   552: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   555: aload_0
    //   556: instanceof net/minecraft/server/level/ServerLevel
    //   559: ifeq -> 607
    //   562: aload_0
    //   563: checkcast net/minecraft/server/level/ServerLevel
    //   566: astore #19
    //   568: aload #19
    //   570: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   573: dload #9
    //   575: dload #11
    //   577: dload #13
    //   579: ldc2_w 20.0
    //   582: dload_3
    //   583: dmul
    //   584: d2i
    //   585: dload #7
    //   587: ldc2_w 2.5
    //   590: dmul
    //   591: ldc2_w 0.1
    //   594: dload #7
    //   596: ldc2_w 2.5
    //   599: dmul
    //   600: ldc2_w 0.6
    //   603: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   606: pop
    //   607: aload_0
    //   608: instanceof net/minecraft/world/level/Level
    //   611: ifeq -> 718
    //   614: aload_0
    //   615: checkcast net/minecraft/world/level/Level
    //   618: astore #19
    //   620: aload #19
    //   622: invokevirtual m_5776_ : ()Z
    //   625: ifne -> 676
    //   628: aload #19
    //   630: aconst_null
    //   631: dload #9
    //   633: dload #11
    //   635: dload #13
    //   637: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   640: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   643: new net/minecraft/resources/ResourceLocation
    //   646: dup
    //   647: ldc 'entity.generic.explode'
    //   649: invokespecial <init> : (Ljava/lang/String;)V
    //   652: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   657: checkcast net/minecraft/sounds/SoundEvent
    //   660: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   663: ldc2_w 2.0
    //   666: dload_3
    //   667: dmul
    //   668: d2f
    //   669: fconst_1
    //   670: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   673: goto -> 718
    //   676: aload #19
    //   678: dload #9
    //   680: dload #11
    //   682: dload #13
    //   684: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   687: new net/minecraft/resources/ResourceLocation
    //   690: dup
    //   691: ldc 'entity.generic.explode'
    //   693: invokespecial <init> : (Ljava/lang/String;)V
    //   696: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   701: checkcast net/minecraft/sounds/SoundEvent
    //   704: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   707: ldc2_w 2.0
    //   710: dload_3
    //   711: dmul
    //   712: d2f
    //   713: fconst_1
    //   714: iconst_0
    //   715: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   718: aload_0
    //   719: instanceof net/minecraft/world/level/Level
    //   722: ifeq -> 831
    //   725: aload_0
    //   726: checkcast net/minecraft/world/level/Level
    //   729: astore #19
    //   731: aload #19
    //   733: invokevirtual m_5776_ : ()Z
    //   736: ifne -> 788
    //   739: aload #19
    //   741: aconst_null
    //   742: dload #9
    //   744: dload #11
    //   746: dload #13
    //   748: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   751: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   754: new net/minecraft/resources/ResourceLocation
    //   757: dup
    //   758: ldc 'entity.generic.explode'
    //   760: invokespecial <init> : (Ljava/lang/String;)V
    //   763: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   768: checkcast net/minecraft/sounds/SoundEvent
    //   771: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   774: ldc2_w 2.0
    //   777: dload_3
    //   778: dmul
    //   779: d2f
    //   780: ldc 1.25
    //   782: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   785: goto -> 831
    //   788: aload #19
    //   790: dload #9
    //   792: dload #11
    //   794: dload #13
    //   796: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   799: new net/minecraft/resources/ResourceLocation
    //   802: dup
    //   803: ldc 'entity.generic.explode'
    //   805: invokespecial <init> : (Ljava/lang/String;)V
    //   808: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   813: checkcast net/minecraft/sounds/SoundEvent
    //   816: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   819: ldc2_w 2.0
    //   822: dload_3
    //   823: dmul
    //   824: d2f
    //   825: ldc 1.25
    //   827: iconst_0
    //   828: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   831: aload_1
    //   832: instanceof net/minecraft/world/entity/Mob
    //   835: ifeq -> 852
    //   838: aload_1
    //   839: checkcast net/minecraft/world/entity/Mob
    //   842: astore #19
    //   844: aload #19
    //   846: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   849: goto -> 853
    //   852: aconst_null
    //   853: instanceof net/minecraft/world/entity/LivingEntity
    //   856: ifeq -> 895
    //   859: aload_1
    //   860: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   863: ldc 'PRESS_Z'
    //   865: iconst_1
    //   866: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   869: aload_0
    //   870: aload_1
    //   871: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   874: dstore #17
    //   876: dload #17
    //   878: ldc2_w 10.0
    //   881: dcmpl
    //   882: ifle -> 895
    //   885: aload_1
    //   886: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   889: ldc 'PRESS_Z'
    //   891: iconst_0
    //   892: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   895: aload_1
    //   896: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   899: ldc 'PRESS_Z'
    //   901: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   904: ifeq -> 931
    //   907: aload_1
    //   908: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   911: ldc 'cnt1'
    //   913: aload_1
    //   914: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   917: ldc 'cnt1'
    //   919: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   922: ldc2_w 20.0
    //   925: invokestatic min : (DD)D
    //   928: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   931: aload_1
    //   932: instanceof net/minecraft/world/entity/player/Player
    //   935: ifeq -> 987
    //   938: aload_1
    //   939: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   942: aconst_null
    //   943: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   946: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   949: dup
    //   950: invokespecial <init> : ()V
    //   953: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   956: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   959: getfield PlayerCursePowerChange : D
    //   962: ldc2_w 2.0
    //   965: dsub
    //   966: dstore #19
    //   968: aload_1
    //   969: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   972: aconst_null
    //   973: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   976: dload #19
    //   978: aload_1
    //   979: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   984: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   987: aload_1
    //   988: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   991: ldc_w 'x_knockback'
    //   994: dconst_0
    //   995: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   998: aload_1
    //   999: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1002: ldc_w 'y_knockback'
    //   1005: ldc2_w -0.75
    //   1008: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1011: aload_1
    //   1012: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1015: ldc_w 'z_knockback'
    //   1018: dconst_0
    //   1019: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1022: dload #11
    //   1024: ldc_w 6.0
    //   1027: aload_1
    //   1028: invokevirtual m_20205_ : ()F
    //   1031: fadd
    //   1032: f2d
    //   1033: dload #7
    //   1035: dmul
    //   1036: ldc2_w 1.5
    //   1039: dmul
    //   1040: dadd
    //   1041: dstore #11
    //   1043: iconst_0
    //   1044: istore #19
    //   1046: iload #19
    //   1048: bipush #6
    //   1050: if_icmpge -> 1368
    //   1053: aload_0
    //   1054: instanceof net/minecraft/server/level/ServerLevel
    //   1057: ifeq -> 1164
    //   1060: aload_0
    //   1061: checkcast net/minecraft/server/level/ServerLevel
    //   1064: astore #20
    //   1066: aload #20
    //   1068: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1071: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1074: new net/minecraft/commands/CommandSourceStack
    //   1077: dup
    //   1078: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1081: new net/minecraft/world/phys/Vec3
    //   1084: dup
    //   1085: dload #9
    //   1087: dload #11
    //   1089: ldc2_w 6.0
    //   1092: dload #7
    //   1094: dmul
    //   1095: dadd
    //   1096: dload #13
    //   1098: invokespecial <init> : (DDD)V
    //   1101: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   1104: aload #20
    //   1106: iconst_4
    //   1107: ldc_w ''
    //   1110: ldc_w ''
    //   1113: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1116: aload #20
    //   1118: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1121: aconst_null
    //   1122: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1125: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   1128: dload #7
    //   1130: ldc2_w 2.5
    //   1133: dmul
    //   1134: dload #7
    //   1136: ldc2_w 2.5
    //   1139: dmul
    //   1140: dload #7
    //   1142: ldc2_w 2.5
    //   1145: dmul
    //   1146: ldc2_w 4.0
    //   1149: dload #7
    //   1151: dmul
    //   1152: invokestatic round : (D)J
    //   1155: <illegal opcode> makeConcatWithConstants : (DDDJ)Ljava/lang/String;
    //   1160: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1163: pop
    //   1164: aload_1
    //   1165: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1168: ldc_w 'Damage'
    //   1171: ldc2_w 3.0
    //   1174: aload_1
    //   1175: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1178: ldc 'cnt2'
    //   1180: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1183: ldc2_w 0.01
    //   1186: dmul
    //   1187: dadd
    //   1188: dload_3
    //   1189: dmul
    //   1190: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1193: aload_1
    //   1194: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1197: ldc_w 'knockback'
    //   1200: ldc2_w 0.001
    //   1203: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1206: aload_1
    //   1207: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1210: ldc_w 'Range'
    //   1213: ldc_w 6.0
    //   1216: aload_1
    //   1217: invokevirtual m_20205_ : ()F
    //   1220: fadd
    //   1221: f2d
    //   1222: dload #7
    //   1224: dmul
    //   1225: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1228: aload_1
    //   1229: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1232: ldc_w 'effect'
    //   1235: ldc2_w 17.0
    //   1238: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1241: aload_0
    //   1242: dload #9
    //   1244: dload #11
    //   1246: dload #13
    //   1248: aload_1
    //   1249: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1252: aload_1
    //   1253: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1256: ldc_w 'effect'
    //   1259: ldc2_w -1.0
    //   1262: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1265: aload_0
    //   1266: dload #9
    //   1268: dload #11
    //   1270: dload #13
    //   1272: aload_1
    //   1273: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1276: invokestatic random : ()D
    //   1279: ldc2_w 0.1
    //   1282: dcmpg
    //   1283: ifge -> 1341
    //   1286: aload_1
    //   1287: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1290: ldc_w 'BlockDamage'
    //   1293: ldc2_w 2.0
    //   1296: dload #5
    //   1298: ldc2_w 16.0
    //   1301: ddiv
    //   1302: dadd
    //   1303: dload_3
    //   1304: dmul
    //   1305: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1308: aload_1
    //   1309: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1312: ldc_w 'BlockRange'
    //   1315: ldc_w 6.0
    //   1318: aload_1
    //   1319: invokevirtual m_20205_ : ()F
    //   1322: fadd
    //   1323: f2d
    //   1324: dload #7
    //   1326: dmul
    //   1327: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1330: aload_0
    //   1331: dload #9
    //   1333: dload #11
    //   1335: dload #13
    //   1337: aload_1
    //   1338: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1341: dload #11
    //   1343: ldc_w 6.0
    //   1346: aload_1
    //   1347: invokevirtual m_20205_ : ()F
    //   1350: fadd
    //   1351: f2d
    //   1352: dload #7
    //   1354: dmul
    //   1355: ldc2_w 0.5
    //   1358: dmul
    //   1359: dsub
    //   1360: dstore #11
    //   1362: iinc #19, 1
    //   1365: goto -> 1046
    //   1368: aload_0
    //   1369: dload #9
    //   1371: dload #11
    //   1373: dload #13
    //   1375: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1378: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1383: invokevirtual m_60815_ : ()Z
    //   1386: ifeq -> 1444
    //   1389: aload_0
    //   1390: instanceof net/minecraft/server/level/ServerLevel
    //   1393: ifeq -> 1444
    //   1396: aload_0
    //   1397: checkcast net/minecraft/server/level/ServerLevel
    //   1400: astore #19
    //   1402: aload #19
    //   1404: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1407: dload #9
    //   1409: dload #11
    //   1411: dload #13
    //   1413: ldc2_w 12.0
    //   1416: dload_3
    //   1417: dmul
    //   1418: d2i
    //   1419: dload #7
    //   1421: ldc2_w 2.5
    //   1424: dmul
    //   1425: dload #7
    //   1427: dconst_0
    //   1428: dmul
    //   1429: dload #7
    //   1431: ldc2_w 2.5
    //   1434: dmul
    //   1435: ldc2_w 0.2
    //   1438: dload_3
    //   1439: dmul
    //   1440: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1443: pop
    //   1444: aload_1
    //   1445: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1448: ldc_w 'x_knockback'
    //   1451: dconst_0
    //   1452: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1455: aload_1
    //   1456: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1459: ldc_w 'y_knockback'
    //   1462: dconst_0
    //   1463: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1466: aload_1
    //   1467: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1470: ldc_w 'z_knockback'
    //   1473: dconst_0
    //   1474: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1477: aload_1
    //   1478: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1481: ldc_w 'Damage'
    //   1484: ldc2_w 18.0
    //   1487: dload_3
    //   1488: dmul
    //   1489: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1492: aload_1
    //   1493: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1496: aload_1
    //   1497: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1500: ldc 'cnt2'
    //   1502: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1505: ldc2_w 120.0
    //   1508: dcmpl
    //   1509: ifgt -> 1528
    //   1512: aload_1
    //   1513: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1516: ldc 'cnt1'
    //   1518: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1521: ldc2_w 20.0
    //   1524: dcmpl
    //   1525: ifle -> 1539
    //   1528: aload_1
    //   1529: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1532: ldc_w 'skill'
    //   1535: dconst_0
    //   1536: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1539: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #29	-> 0
    //   #30	-> 4
    //   #31	-> 5
    //   #32	-> 7
    //   #33	-> 9
    //   #34	-> 12
    //   #35	-> 15
    //   #36	-> 18
    //   #37	-> 21
    //   #38	-> 24
    //   #39	-> 27
    //   #40	-> 30
    //   #41	-> 77
    //   #42	-> 83
    //   #43	-> 99
    //   #44	-> 113
    //   #45	-> 119
    //   #46	-> 125
    //   #47	-> 131
    //   #48	-> 159
    //   #49	-> 184
    //   #50	-> 240
    //   #48	-> 266
    //   #52	-> 269
    //   #53	-> 289
    //   #54	-> 309
    //   #55	-> 333
    //   #56	-> 368
    //   #57	-> 392
    //   #58	-> 416
    //   #59	-> 438
    //   #60	-> 452
    //   #61	-> 465
    //   #62	-> 473
    //   #64	-> 517
    //   #67	-> 555
    //   #68	-> 568
    //   #69	-> 607
    //   #70	-> 620
    //   #71	-> 628
    //   #73	-> 676
    //   #76	-> 718
    //   #77	-> 731
    //   #78	-> 739
    //   #80	-> 788
    //   #84	-> 831
    //   #85	-> 859
    //   #86	-> 869
    //   #87	-> 876
    //   #88	-> 885
    //   #91	-> 895
    //   #92	-> 907
    //   #94	-> 931
    //   #96	-> 938
    //   #97	-> 968
    //   #103	-> 987
    //   #104	-> 998
    //   #105	-> 1011
    //   #106	-> 1022
    //   #107	-> 1043
    //   #108	-> 1053
    //   #109	-> 1066
    //   #110	-> 1113
    //   #111	-> 1152
    //   #109	-> 1160
    //   #112	-> 1164
    //   #113	-> 1193
    //   #114	-> 1206
    //   #115	-> 1228
    //   #116	-> 1241
    //   #117	-> 1252
    //   #118	-> 1265
    //   #119	-> 1276
    //   #120	-> 1286
    //   #121	-> 1308
    //   #122	-> 1330
    //   #124	-> 1341
    //   #107	-> 1362
    //   #126	-> 1368
    //   #127	-> 1389
    //   #128	-> 1402
    //   #130	-> 1444
    //   #131	-> 1455
    //   #132	-> 1466
    //   #133	-> 1477
    //   #134	-> 1492
    //   #135	-> 1496
    //   #136	-> 1528
    //   #138	-> 1539
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   43	25	19	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   144	8	19	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   172	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   197	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   222	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   253	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   322	46	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   405	33	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   465	90	19	_level	Lnet/minecraft/world/level/Level;
    //   568	39	19	_level	Lnet/minecraft/server/level/ServerLevel;
    //   620	98	19	_level	Lnet/minecraft/world/level/Level;
    //   731	100	19	_level	Lnet/minecraft/world/level/Level;
    //   844	8	19	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   968	19	19	_setval	D
    //   1066	98	20	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1046	322	19	index0	I
    //   1402	42	19	_level	Lnet/minecraft/server/level/ServerLevel;
    //   0	1540	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1540	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1533	2	logic_a	Z
    //   9	1531	3	CNT6	D
    //   12	1528	5	strength	D
    //   15	1525	7	range	D
    //   18	1522	9	x_pos	D
    //   21	1519	11	y_pos	D
    //   24	1516	13	z_pos	D
    //   27	1513	15	yaw	D
    //   30	1510	17	dis	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillAntiGravityReversedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */