package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIEntityEyeProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: aconst_null
    //   7: astore #8
    //   9: aconst_null
    //   10: astore #9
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
    //   42: dconst_0
    //   43: dstore #30
    //   45: dconst_0
    //   46: dstore #32
    //   48: dconst_0
    //   49: dstore #34
    //   51: aload #7
    //   53: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   56: dstore #10
    //   58: aload #7
    //   60: invokevirtual m_20206_ : ()F
    //   63: f2d
    //   64: ldc2_w 0.75
    //   67: dmul
    //   68: dstore #18
    //   70: aload #7
    //   72: invokevirtual m_20185_ : ()D
    //   75: dstore #12
    //   77: aload #7
    //   79: invokevirtual m_20186_ : ()D
    //   82: dstore #14
    //   84: aload #7
    //   86: invokevirtual m_20189_ : ()D
    //   89: dstore #16
    //   91: aload_0
    //   92: aload #7
    //   94: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   97: ifeq -> 116
    //   100: aload_0
    //   101: aload #7
    //   103: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   106: ldc 'OWNER_UUID'
    //   108: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   111: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   114: astore #8
    //   116: aload #8
    //   118: instanceof net/minecraft/world/entity/LivingEntity
    //   121: ifne -> 128
    //   124: aload #7
    //   126: astore #8
    //   128: aload_0
    //   129: aload #7
    //   131: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   134: ldc 'TARGET'
    //   136: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   139: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   142: astore #9
    //   144: aload #7
    //   146: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   149: ldc 'cnt_life'
    //   151: aload #7
    //   153: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   156: ldc 'cnt_life'
    //   158: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   161: dconst_1
    //   162: dadd
    //   163: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   166: aload #7
    //   168: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   171: ldc 'cnt_life'
    //   173: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   176: dstore #20
    //   178: aload #7
    //   180: fconst_0
    //   181: putfield f_19789_ : F
    //   184: aload #7
    //   186: new net/minecraft/world/phys/Vec3
    //   189: dup
    //   190: dconst_0
    //   191: dconst_0
    //   192: dconst_0
    //   193: invokespecial <init> : (DDD)V
    //   196: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   199: aload #7
    //   201: dconst_0
    //   202: dconst_0
    //   203: dconst_0
    //   204: invokevirtual m_5997_ : (DDD)V
    //   207: invokestatic random : ()D
    //   210: ldc2_w 0.25
    //   213: dcmpg
    //   214: ifge -> 287
    //   217: aload_0
    //   218: ldc2_w 36.0
    //   221: dload #10
    //   223: dmul
    //   224: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   227: dconst_0
    //   228: ldc2_w 360.0
    //   231: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   234: dconst_0
    //   235: dconst_1
    //   236: ldc2_w 4.0
    //   239: dload #12
    //   241: dload #12
    //   243: dload #14
    //   245: dload #18
    //   247: dadd
    //   248: dload #14
    //   250: dload #18
    //   252: dadd
    //   253: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   256: dconst_0
    //   257: ldc2_w 360.0
    //   260: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   263: dload #16
    //   265: dload #16
    //   267: invokestatic random : ()D
    //   270: ldc2_w 0.5
    //   273: dcmpg
    //   274: ifge -> 282
    //   277: ldc 'enchanted_hit'
    //   279: goto -> 284
    //   282: ldc 'crit'
    //   284: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   287: dload #20
    //   289: ldc2_w 10.0
    //   292: dcmpg
    //   293: ifge -> 683
    //   296: dload #20
    //   298: dconst_1
    //   299: dcmpl
    //   300: ifne -> 622
    //   303: aload_0
    //   304: instanceof net/minecraft/world/level/Level
    //   307: ifeq -> 406
    //   310: aload_0
    //   311: checkcast net/minecraft/world/level/Level
    //   314: astore #36
    //   316: aload #36
    //   318: invokevirtual m_5776_ : ()Z
    //   321: ifne -> 368
    //   324: aload #36
    //   326: aconst_null
    //   327: dload_1
    //   328: dload_3
    //   329: dload #5
    //   331: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   334: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   337: new net/minecraft/resources/ResourceLocation
    //   340: dup
    //   341: ldc 'jujutsucraft:electric_shock'
    //   343: invokespecial <init> : (Ljava/lang/String;)V
    //   346: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   351: checkcast net/minecraft/sounds/SoundEvent
    //   354: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   357: dload #10
    //   359: d2f
    //   360: ldc 0.5
    //   362: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   365: goto -> 406
    //   368: aload #36
    //   370: dload_1
    //   371: dload_3
    //   372: dload #5
    //   374: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   377: new net/minecraft/resources/ResourceLocation
    //   380: dup
    //   381: ldc 'jujutsucraft:electric_shock'
    //   383: invokespecial <init> : (Ljava/lang/String;)V
    //   386: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   391: checkcast net/minecraft/sounds/SoundEvent
    //   394: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   397: dload #10
    //   399: d2f
    //   400: ldc 0.5
    //   402: iconst_0
    //   403: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   406: aload_0
    //   407: instanceof net/minecraft/server/level/ServerLevel
    //   410: ifeq -> 622
    //   413: aload_0
    //   414: checkcast net/minecraft/server/level/ServerLevel
    //   417: astore #36
    //   419: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_IMPACT_WAVE : Lnet/minecraftforge/registries/RegistryObject;
    //   422: invokevirtual get : ()Ljava/lang/Object;
    //   425: checkcast net/minecraft/world/entity/EntityType
    //   428: aload #36
    //   430: aconst_null
    //   431: aconst_null
    //   432: dload #12
    //   434: dload #14
    //   436: dload #16
    //   438: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   441: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   444: iconst_0
    //   445: iconst_0
    //   446: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   449: astore #37
    //   451: aload #37
    //   453: ifnull -> 622
    //   456: aload #37
    //   458: aload_0
    //   459: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   464: invokeinterface m_188501_ : ()F
    //   469: ldc 360.0
    //   471: fmul
    //   472: invokevirtual m_146922_ : (F)V
    //   475: aload #8
    //   477: aload #37
    //   479: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   482: aload #37
    //   484: instanceof net/mcreator/jujutsucraft/entity/EntityImpactWaveEntity
    //   487: ifeq -> 512
    //   490: aload #37
    //   492: checkcast net/mcreator/jujutsucraft/entity/EntityImpactWaveEntity
    //   495: astore #38
    //   497: aload #38
    //   499: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   502: getstatic net/mcreator/jujutsucraft/entity/EntityImpactWaveEntity.DATA_mode : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   505: iconst_2
    //   506: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   509: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   512: aload #37
    //   514: instanceof net/minecraft/world/entity/LivingEntity
    //   517: ifeq -> 567
    //   520: aload #37
    //   522: checkcast net/minecraft/world/entity/LivingEntity
    //   525: astore #38
    //   527: aload #38
    //   529: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   532: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   535: invokevirtual get : ()Ljava/lang/Object;
    //   538: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   541: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   544: ifeq -> 567
    //   547: aload #38
    //   549: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   552: invokevirtual get : ()Ljava/lang/Object;
    //   555: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   558: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   561: ldc2_w 0.1
    //   564: invokevirtual m_22100_ : (D)V
    //   567: aload #37
    //   569: instanceof net/mcreator/jujutsucraft/entity/EntityImpactWaveEntity
    //   572: ifeq -> 590
    //   575: aload #37
    //   577: checkcast net/mcreator/jujutsucraft/entity/EntityImpactWaveEntity
    //   580: astore #38
    //   582: aload #38
    //   584: ldc_w 'hanako_hand'
    //   587: invokevirtual setTexture : (Ljava/lang/String;)V
    //   590: aload #37
    //   592: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   595: ldc_w 'cnt6'
    //   598: aload #7
    //   600: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   603: ldc_w 'cnt6'
    //   606: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   609: dconst_0
    //   610: dsub
    //   611: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   614: aload #36
    //   616: aload #37
    //   618: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   621: pop
    //   622: iconst_0
    //   623: istore #36
    //   625: iload #36
    //   627: bipush #8
    //   629: if_icmpge -> 683
    //   632: aload_0
    //   633: ldc2_w 4.0
    //   636: dload #10
    //   638: dmul
    //   639: ldc2_w 90.0
    //   642: dconst_0
    //   643: dconst_1
    //   644: ldc2_w 4.0
    //   647: dload #12
    //   649: dload #12
    //   651: dload #14
    //   653: dload #14
    //   655: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   658: dconst_0
    //   659: ldc2_w 0.25
    //   662: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   665: dadd
    //   666: dconst_0
    //   667: dload #16
    //   669: dload #16
    //   671: ldc_w 'jujutsucraft:particle_curse_power_red'
    //   674: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   677: iinc #36, 1
    //   680: goto -> 625
    //   683: aload #9
    //   685: instanceof net/minecraft/world/entity/LivingEntity
    //   688: ifeq -> 1856
    //   691: aload #9
    //   693: astore #36
    //   695: aload #36
    //   697: aload #7
    //   699: invokevirtual m_20185_ : ()D
    //   702: aload #7
    //   704: invokevirtual m_20186_ : ()D
    //   707: aload #7
    //   709: invokevirtual m_20189_ : ()D
    //   712: invokevirtual m_6021_ : (DDD)V
    //   715: aload #36
    //   717: instanceof net/minecraft/server/level/ServerPlayer
    //   720: ifeq -> 763
    //   723: aload #36
    //   725: checkcast net/minecraft/server/level/ServerPlayer
    //   728: astore #37
    //   730: aload #37
    //   732: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   735: aload #7
    //   737: invokevirtual m_20185_ : ()D
    //   740: aload #7
    //   742: invokevirtual m_20186_ : ()D
    //   745: aload #7
    //   747: invokevirtual m_20189_ : ()D
    //   750: aload #36
    //   752: invokevirtual m_146908_ : ()F
    //   755: aload #36
    //   757: invokevirtual m_146909_ : ()F
    //   760: invokevirtual m_9774_ : (DDDFF)V
    //   763: dload #20
    //   765: ldc2_w 5.0
    //   768: drem
    //   769: dconst_1
    //   770: dcmpl
    //   771: ifne -> 1145
    //   774: aload #9
    //   776: instanceof net/minecraft/world/entity/LivingEntity
    //   779: ifeq -> 827
    //   782: aload #9
    //   784: checkcast net/minecraft/world/entity/LivingEntity
    //   787: astore #36
    //   789: aload #36
    //   791: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   794: invokevirtual m_5776_ : ()Z
    //   797: ifne -> 827
    //   800: aload #36
    //   802: new net/minecraft/world/effect/MobEffectInstance
    //   805: dup
    //   806: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   809: invokevirtual get : ()Ljava/lang/Object;
    //   812: checkcast net/minecraft/world/effect/MobEffect
    //   815: bipush #10
    //   817: iconst_0
    //   818: iconst_0
    //   819: iconst_0
    //   820: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   823: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   826: pop
    //   827: aload #9
    //   829: instanceof net/minecraft/world/entity/LivingEntity
    //   832: ifeq -> 880
    //   835: aload #9
    //   837: checkcast net/minecraft/world/entity/LivingEntity
    //   840: astore #36
    //   842: aload #36
    //   844: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   847: invokevirtual m_5776_ : ()Z
    //   850: ifne -> 880
    //   853: aload #36
    //   855: new net/minecraft/world/effect/MobEffectInstance
    //   858: dup
    //   859: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   862: invokevirtual get : ()Ljava/lang/Object;
    //   865: checkcast net/minecraft/world/effect/MobEffect
    //   868: bipush #10
    //   870: iconst_1
    //   871: iconst_0
    //   872: iconst_0
    //   873: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   876: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   879: pop
    //   880: aload #9
    //   882: instanceof net/minecraft/world/entity/LivingEntity
    //   885: ifeq -> 933
    //   888: aload #9
    //   890: checkcast net/minecraft/world/entity/LivingEntity
    //   893: astore #36
    //   895: aload #36
    //   897: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   900: invokevirtual m_5776_ : ()Z
    //   903: ifne -> 933
    //   906: aload #36
    //   908: new net/minecraft/world/effect/MobEffectInstance
    //   911: dup
    //   912: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   915: invokevirtual get : ()Ljava/lang/Object;
    //   918: checkcast net/minecraft/world/effect/MobEffect
    //   921: bipush #10
    //   923: iconst_0
    //   924: iconst_0
    //   925: iconst_0
    //   926: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   929: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   932: pop
    //   933: aload #9
    //   935: instanceof net/minecraft/world/entity/LivingEntity
    //   938: ifeq -> 986
    //   941: aload #9
    //   943: checkcast net/minecraft/world/entity/LivingEntity
    //   946: astore #36
    //   948: aload #36
    //   950: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   953: invokevirtual m_5776_ : ()Z
    //   956: ifne -> 986
    //   959: aload #36
    //   961: new net/minecraft/world/effect/MobEffectInstance
    //   964: dup
    //   965: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FLY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   968: invokevirtual get : ()Ljava/lang/Object;
    //   971: checkcast net/minecraft/world/effect/MobEffect
    //   974: bipush #10
    //   976: iconst_0
    //   977: iconst_0
    //   978: iconst_0
    //   979: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   982: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   985: pop
    //   986: aload #9
    //   988: instanceof net/minecraft/world/entity/LivingEntity
    //   991: ifeq -> 1039
    //   994: aload #9
    //   996: checkcast net/minecraft/world/entity/LivingEntity
    //   999: astore #36
    //   1001: aload #36
    //   1003: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1006: invokevirtual m_5776_ : ()Z
    //   1009: ifne -> 1039
    //   1012: aload #36
    //   1014: new net/minecraft/world/effect/MobEffectInstance
    //   1017: dup
    //   1018: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   1021: invokevirtual get : ()Ljava/lang/Object;
    //   1024: checkcast net/minecraft/world/effect/MobEffect
    //   1027: bipush #10
    //   1029: iconst_0
    //   1030: iconst_0
    //   1031: iconst_0
    //   1032: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1035: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1038: pop
    //   1039: aload #9
    //   1041: instanceof net/minecraft/world/entity/LivingEntity
    //   1044: ifeq -> 1092
    //   1047: aload #9
    //   1049: checkcast net/minecraft/world/entity/LivingEntity
    //   1052: astore #36
    //   1054: aload #36
    //   1056: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1059: invokevirtual m_5776_ : ()Z
    //   1062: ifne -> 1092
    //   1065: aload #36
    //   1067: new net/minecraft/world/effect/MobEffectInstance
    //   1070: dup
    //   1071: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   1074: invokevirtual get : ()Ljava/lang/Object;
    //   1077: checkcast net/minecraft/world/effect/MobEffect
    //   1080: bipush #10
    //   1082: iconst_0
    //   1083: iconst_0
    //   1084: iconst_0
    //   1085: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1088: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1091: pop
    //   1092: aload #9
    //   1094: instanceof net/minecraft/world/entity/LivingEntity
    //   1097: ifeq -> 1145
    //   1100: aload #9
    //   1102: checkcast net/minecraft/world/entity/LivingEntity
    //   1105: astore #36
    //   1107: aload #36
    //   1109: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1112: invokevirtual m_5776_ : ()Z
    //   1115: ifne -> 1145
    //   1118: aload #36
    //   1120: new net/minecraft/world/effect/MobEffectInstance
    //   1123: dup
    //   1124: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COLOR : Lnet/minecraftforge/registries/RegistryObject;
    //   1127: invokevirtual get : ()Ljava/lang/Object;
    //   1130: checkcast net/minecraft/world/effect/MobEffect
    //   1133: bipush #10
    //   1135: iconst_1
    //   1136: iconst_0
    //   1137: iconst_0
    //   1138: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1141: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1144: pop
    //   1145: dload #20
    //   1147: ldc2_w 20.0
    //   1150: drem
    //   1151: dconst_1
    //   1152: dcmpl
    //   1153: ifne -> 1856
    //   1156: aload_0
    //   1157: aload #7
    //   1159: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   1162: ifeq -> 1856
    //   1165: aload #8
    //   1167: instanceof net/minecraft/world/entity/LivingEntity
    //   1170: ifeq -> 1856
    //   1173: aload #9
    //   1175: instanceof net/minecraft/world/entity/LivingEntity
    //   1178: ifeq -> 1213
    //   1181: aload #9
    //   1183: checkcast net/minecraft/world/entity/LivingEntity
    //   1186: astore #37
    //   1188: aload #37
    //   1190: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1193: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1196: ifeq -> 1213
    //   1199: aload #37
    //   1201: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1204: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1207: invokevirtual m_19564_ : ()I
    //   1210: goto -> 1214
    //   1213: iconst_0
    //   1214: iconst_4
    //   1215: isub
    //   1216: iconst_0
    //   1217: invokestatic max : (II)I
    //   1220: i2d
    //   1221: ldc2_w 1.2
    //   1224: dmul
    //   1225: aload #8
    //   1227: instanceof net/minecraft/world/entity/LivingEntity
    //   1230: ifeq -> 1265
    //   1233: aload #8
    //   1235: checkcast net/minecraft/world/entity/LivingEntity
    //   1238: astore #36
    //   1240: aload #36
    //   1242: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1245: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1248: ifeq -> 1265
    //   1251: aload #36
    //   1253: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1256: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1259: invokevirtual m_19564_ : ()I
    //   1262: goto -> 1266
    //   1265: iconst_0
    //   1266: iconst_4
    //   1267: isub
    //   1268: iconst_0
    //   1269: invokestatic max : (II)I
    //   1272: i2d
    //   1273: dsub
    //   1274: dstore #22
    //   1276: dload #22
    //   1278: dconst_0
    //   1279: dcmpl
    //   1280: iflt -> 1856
    //   1283: aload #8
    //   1285: instanceof net/minecraft/world/entity/LivingEntity
    //   1288: ifeq -> 1324
    //   1291: aload #8
    //   1293: checkcast net/minecraft/world/entity/LivingEntity
    //   1296: astore #36
    //   1298: aload #36
    //   1300: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1303: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1306: ifeq -> 1324
    //   1309: aload #36
    //   1311: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1314: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1317: invokevirtual m_19564_ : ()I
    //   1320: i2d
    //   1321: goto -> 1325
    //   1324: dconst_0
    //   1325: dstore #32
    //   1327: aload #8
    //   1329: instanceof net/minecraft/world/entity/LivingEntity
    //   1332: ifeq -> 1368
    //   1335: aload #8
    //   1337: checkcast net/minecraft/world/entity/LivingEntity
    //   1340: astore #36
    //   1342: aload #36
    //   1344: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1347: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1350: ifeq -> 1368
    //   1353: aload #36
    //   1355: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1358: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1361: invokevirtual m_19557_ : ()I
    //   1364: i2d
    //   1365: goto -> 1369
    //   1368: dconst_0
    //   1369: dstore #34
    //   1371: aload #8
    //   1373: instanceof net/minecraft/world/entity/LivingEntity
    //   1376: ifeq -> 1395
    //   1379: aload #8
    //   1381: checkcast net/minecraft/world/entity/LivingEntity
    //   1384: astore #36
    //   1386: aload #36
    //   1388: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1391: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1394: pop
    //   1395: aload #8
    //   1397: new net/minecraft/world/damagesource/DamageSource
    //   1400: dup
    //   1401: aload_0
    //   1402: invokeinterface m_9598_ : ()Lnet/minecraft/core/RegistryAccess;
    //   1407: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   1410: invokeinterface m_175515_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry;
    //   1415: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   1418: new net/minecraft/resources/ResourceLocation
    //   1421: dup
    //   1422: ldc_w 'jujutsucraft:damage_curse'
    //   1425: invokespecial <init> : (Ljava/lang/String;)V
    //   1428: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
    //   1431: invokeinterface m_246971_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;
    //   1436: invokespecial <init> : (Lnet/minecraft/core/Holder;)V
    //   1439: ldc2_w 2.5
    //   1442: dload #22
    //   1444: ldc2_w 0.625
    //   1447: dmul
    //   1448: dadd
    //   1449: d2f
    //   1450: invokevirtual m_6469_ : (Lnet/minecraft/world/damagesource/DamageSource;F)Z
    //   1453: pop
    //   1454: aload #8
    //   1456: instanceof net/minecraft/world/entity/LivingEntity
    //   1459: ifeq -> 1504
    //   1462: aload #8
    //   1464: checkcast net/minecraft/world/entity/LivingEntity
    //   1467: astore #36
    //   1469: aload #36
    //   1471: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1474: invokevirtual m_5776_ : ()Z
    //   1477: ifne -> 1504
    //   1480: aload #36
    //   1482: new net/minecraft/world/effect/MobEffectInstance
    //   1485: dup
    //   1486: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1489: dload #34
    //   1491: d2i
    //   1492: dload #32
    //   1494: d2i
    //   1495: iconst_0
    //   1496: iconst_0
    //   1497: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1500: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1503: pop
    //   1504: aload #8
    //   1506: instanceof net/minecraft/world/entity/player/Player
    //   1509: ifeq -> 1520
    //   1512: ldc2_w 5.0
    //   1515: dstore #30
    //   1517: goto -> 1523
    //   1520: dconst_1
    //   1521: dstore #30
    //   1523: aload #7
    //   1525: new net/minecraft/world/damagesource/DamageSource
    //   1528: dup
    //   1529: aload_0
    //   1530: invokeinterface m_9598_ : ()Lnet/minecraft/core/RegistryAccess;
    //   1535: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   1538: invokeinterface m_175515_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry;
    //   1543: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   1546: new net/minecraft/resources/ResourceLocation
    //   1549: dup
    //   1550: ldc_w 'jujutsucraft:damage_curse'
    //   1553: invokespecial <init> : (Ljava/lang/String;)V
    //   1556: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
    //   1559: invokeinterface m_246971_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;
    //   1564: invokespecial <init> : (Lnet/minecraft/core/Holder;)V
    //   1567: ldc2_w 2.5
    //   1570: dload #22
    //   1572: ldc2_w 0.625
    //   1575: dmul
    //   1576: dadd
    //   1577: dload #30
    //   1579: dmul
    //   1580: d2f
    //   1581: invokevirtual m_6469_ : (Lnet/minecraft/world/damagesource/DamageSource;F)Z
    //   1584: pop
    //   1585: aload #8
    //   1587: instanceof net/minecraft/world/entity/LivingEntity
    //   1590: ifeq -> 1608
    //   1593: aload #8
    //   1595: checkcast net/minecraft/world/entity/LivingEntity
    //   1598: astore #36
    //   1600: aload #36
    //   1602: invokevirtual m_21223_ : ()F
    //   1605: goto -> 1611
    //   1608: ldc_w -1.0
    //   1611: f2d
    //   1612: dload #10
    //   1614: dmul
    //   1615: aload #7
    //   1617: instanceof net/minecraft/world/entity/LivingEntity
    //   1620: ifeq -> 1638
    //   1623: aload #7
    //   1625: checkcast net/minecraft/world/entity/LivingEntity
    //   1628: astore #37
    //   1630: aload #37
    //   1632: invokevirtual m_21223_ : ()F
    //   1635: goto -> 1641
    //   1638: ldc_w -1.0
    //   1641: f2d
    //   1642: dcmpg
    //   1643: ifge -> 1812
    //   1646: aload #7
    //   1648: instanceof net/minecraft/world/entity/LivingEntity
    //   1651: ifeq -> 1697
    //   1654: aload #7
    //   1656: checkcast net/minecraft/world/entity/LivingEntity
    //   1659: astore #38
    //   1661: aload #38
    //   1663: aload #8
    //   1665: instanceof net/minecraft/world/entity/LivingEntity
    //   1668: ifeq -> 1686
    //   1671: aload #8
    //   1673: checkcast net/minecraft/world/entity/LivingEntity
    //   1676: astore #39
    //   1678: aload #39
    //   1680: invokevirtual m_21223_ : ()F
    //   1683: goto -> 1689
    //   1686: ldc_w -1.0
    //   1689: f2d
    //   1690: dload #10
    //   1692: dmul
    //   1693: d2f
    //   1694: invokevirtual m_21153_ : (F)V
    //   1697: aload #8
    //   1699: invokevirtual m_6084_ : ()Z
    //   1702: ifne -> 1812
    //   1705: aload #7
    //   1707: astore #38
    //   1709: aload #38
    //   1711: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1714: invokevirtual m_5776_ : ()Z
    //   1717: ifne -> 1812
    //   1720: aload #38
    //   1722: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1725: ifnull -> 1812
    //   1728: aload #38
    //   1730: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1733: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1736: new net/minecraft/commands/CommandSourceStack
    //   1739: dup
    //   1740: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1743: aload #38
    //   1745: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1748: aload #38
    //   1750: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1753: aload #38
    //   1755: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1758: instanceof net/minecraft/server/level/ServerLevel
    //   1761: ifeq -> 1775
    //   1764: aload #38
    //   1766: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1769: checkcast net/minecraft/server/level/ServerLevel
    //   1772: goto -> 1776
    //   1775: aconst_null
    //   1776: iconst_4
    //   1777: aload #38
    //   1779: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1782: invokeinterface getString : ()Ljava/lang/String;
    //   1787: aload #38
    //   1789: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1792: aload #38
    //   1794: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1797: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1800: aload #38
    //   1802: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1805: ldc_w 'kill @s'
    //   1808: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1811: pop
    //   1812: iconst_0
    //   1813: istore #36
    //   1815: iload #36
    //   1817: dload #22
    //   1819: dconst_1
    //   1820: dadd
    //   1821: ldc2_w 10.0
    //   1824: invokestatic min : (DD)D
    //   1827: d2i
    //   1828: if_icmpge -> 1856
    //   1831: aload_0
    //   1832: aload #7
    //   1834: aload #8
    //   1836: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1839: aload #7
    //   1841: invokevirtual m_6084_ : ()Z
    //   1844: ifne -> 1850
    //   1847: goto -> 1856
    //   1850: iinc #36, 1
    //   1853: goto -> 1815
    //   1856: dload #20
    //   1858: ldc2_w 10.0
    //   1861: drem
    //   1862: dconst_1
    //   1863: dcmpl
    //   1864: ifne -> 2001
    //   1867: new net/minecraft/world/phys/Vec3
    //   1870: dup
    //   1871: dload #12
    //   1873: dload #14
    //   1875: dload #16
    //   1877: invokespecial <init> : (DDD)V
    //   1880: astore #36
    //   1882: aload_0
    //   1883: ldc net/minecraft/world/entity/Entity
    //   1885: new net/minecraft/world/phys/AABB
    //   1888: dup
    //   1889: aload #36
    //   1891: aload #36
    //   1893: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1896: ldc2_w 16.0
    //   1899: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1902: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1907: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1912: astore #37
    //   1914: aload #37
    //   1916: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1921: astore #38
    //   1923: aload #38
    //   1925: invokeinterface hasNext : ()Z
    //   1930: ifeq -> 2001
    //   1933: aload #38
    //   1935: invokeinterface next : ()Ljava/lang/Object;
    //   1940: checkcast net/minecraft/world/entity/Entity
    //   1943: astore #39
    //   1945: aload #39
    //   1947: instanceof net/minecraft/world/entity/LivingEntity
    //   1950: ifeq -> 1998
    //   1953: aload #39
    //   1955: checkcast net/minecraft/world/entity/LivingEntity
    //   1958: astore #40
    //   1960: aload #40
    //   1962: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1965: invokevirtual m_5776_ : ()Z
    //   1968: ifne -> 1998
    //   1971: aload #40
    //   1973: new net/minecraft/world/effect/MobEffectInstance
    //   1976: dup
    //   1977: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COLOR : Lnet/minecraftforge/registries/RegistryObject;
    //   1980: invokevirtual get : ()Ljava/lang/Object;
    //   1983: checkcast net/minecraft/world/effect/MobEffect
    //   1986: bipush #15
    //   1988: iconst_1
    //   1989: iconst_0
    //   1990: iconst_0
    //   1991: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1994: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1997: pop
    //   1998: goto -> 1923
    //   2001: iconst_0
    //   2002: istore #36
    //   2004: iload #36
    //   2006: ldc2_w 4.0
    //   2009: dload #10
    //   2011: dmul
    //   2012: d2i
    //   2013: if_icmpge -> 2137
    //   2016: invokestatic random : ()D
    //   2019: ldc2_w 0.2
    //   2022: dcmpg
    //   2023: ifge -> 2080
    //   2026: aload_0
    //   2027: dconst_1
    //   2028: ldc2_w 90.0
    //   2031: dconst_0
    //   2032: dconst_1
    //   2033: ldc2_w 0.5
    //   2036: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2039: dconst_0
    //   2040: ldc2_w 0.25
    //   2043: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2046: dadd
    //   2047: dload #12
    //   2049: dload #12
    //   2051: dload #14
    //   2053: dload #14
    //   2055: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2058: dconst_0
    //   2059: ldc2_w 0.25
    //   2062: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2065: dadd
    //   2066: dconst_0
    //   2067: dload #16
    //   2069: dload #16
    //   2071: ldc_w 'cloud'
    //   2074: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2077: goto -> 2131
    //   2080: aload_0
    //   2081: dconst_1
    //   2082: ldc2_w 90.0
    //   2085: dconst_0
    //   2086: dconst_1
    //   2087: ldc2_w 1.5
    //   2090: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2093: dconst_0
    //   2094: ldc2_w 0.75
    //   2097: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2100: dadd
    //   2101: dload #12
    //   2103: dload #12
    //   2105: dload #14
    //   2107: dload #14
    //   2109: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2112: dconst_0
    //   2113: ldc2_w 0.25
    //   2116: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2119: dadd
    //   2120: dconst_0
    //   2121: dload #16
    //   2123: dload #16
    //   2125: ldc_w 'jujutsucraft:particle_curse_power_red'
    //   2128: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2131: iinc #36, 1
    //   2134: goto -> 2004
    //   2137: dload #20
    //   2139: ldc2_w 20.0
    //   2142: drem
    //   2143: dconst_1
    //   2144: dcmpl
    //   2145: ifne -> 2278
    //   2148: aload #7
    //   2150: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2153: ldc_w 'Damage'
    //   2156: ldc2_w 9.0
    //   2159: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2162: aload #7
    //   2164: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2167: ldc_w 'Range'
    //   2170: ldc2_w 8.0
    //   2173: dload #10
    //   2175: dmul
    //   2176: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2179: aload #7
    //   2181: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2184: ldc_w 'knockback'
    //   2187: ldc2_w 0.5
    //   2190: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2193: aload #7
    //   2195: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2198: ldc_w 'effect'
    //   2201: dconst_0
    //   2202: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2205: aload_0
    //   2206: dload #12
    //   2208: dload #14
    //   2210: dload #18
    //   2212: dadd
    //   2213: dload #16
    //   2215: aload #7
    //   2217: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2220: aload #7
    //   2222: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2225: ldc_w 'BlockRange'
    //   2228: ldc2_w 2.0
    //   2231: dload #10
    //   2233: dmul
    //   2234: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2237: aload #7
    //   2239: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2242: ldc_w 'BlockDamage'
    //   2245: ldc2_w 8.0
    //   2248: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2251: aload #7
    //   2253: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2256: ldc_w 'noParticle'
    //   2259: iconst_1
    //   2260: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2263: aload_0
    //   2264: dload #12
    //   2266: dload #14
    //   2268: dload #18
    //   2270: dadd
    //   2271: dload #16
    //   2273: aload #7
    //   2275: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2278: aload_0
    //   2279: aload #7
    //   2281: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   2284: ifeq -> 2485
    //   2287: aload #8
    //   2289: instanceof net/minecraft/world/entity/LivingEntity
    //   2292: ifeq -> 2592
    //   2295: aload #8
    //   2297: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2300: ldc_w 'skill'
    //   2303: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2306: dconst_0
    //   2307: dcmpg
    //   2308: ifgt -> 2418
    //   2311: aload #7
    //   2313: astore #36
    //   2315: aload #36
    //   2317: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2320: invokevirtual m_5776_ : ()Z
    //   2323: ifne -> 2418
    //   2326: aload #36
    //   2328: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2331: ifnull -> 2418
    //   2334: aload #36
    //   2336: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2339: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2342: new net/minecraft/commands/CommandSourceStack
    //   2345: dup
    //   2346: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2349: aload #36
    //   2351: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2354: aload #36
    //   2356: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2359: aload #36
    //   2361: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2364: instanceof net/minecraft/server/level/ServerLevel
    //   2367: ifeq -> 2381
    //   2370: aload #36
    //   2372: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2375: checkcast net/minecraft/server/level/ServerLevel
    //   2378: goto -> 2382
    //   2381: aconst_null
    //   2382: iconst_4
    //   2383: aload #36
    //   2385: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2388: invokeinterface getString : ()Ljava/lang/String;
    //   2393: aload #36
    //   2395: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2398: aload #36
    //   2400: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2403: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2406: aload #36
    //   2408: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2411: ldc_w 'kill @s'
    //   2414: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2417: pop
    //   2418: aload #7
    //   2420: invokevirtual m_6084_ : ()Z
    //   2423: ifne -> 2454
    //   2426: aload #8
    //   2428: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2431: ldc_w 'skill'
    //   2434: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2437: dconst_0
    //   2438: dcmpl
    //   2439: ifle -> 2454
    //   2442: aload #8
    //   2444: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2447: ldc_w 'skill'
    //   2450: dconst_0
    //   2451: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2454: aload #9
    //   2456: instanceof net/minecraft/world/entity/LivingEntity
    //   2459: ifne -> 2592
    //   2462: aload #8
    //   2464: instanceof net/minecraft/world/entity/player/Player
    //   2467: ifne -> 2592
    //   2470: aload #8
    //   2472: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2475: ldc_w 'skill'
    //   2478: dconst_0
    //   2479: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2482: goto -> 2592
    //   2485: aload #7
    //   2487: astore #36
    //   2489: aload #36
    //   2491: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2494: invokevirtual m_5776_ : ()Z
    //   2497: ifne -> 2592
    //   2500: aload #36
    //   2502: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2505: ifnull -> 2592
    //   2508: aload #36
    //   2510: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2513: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2516: new net/minecraft/commands/CommandSourceStack
    //   2519: dup
    //   2520: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2523: aload #36
    //   2525: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2528: aload #36
    //   2530: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2533: aload #36
    //   2535: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2538: instanceof net/minecraft/server/level/ServerLevel
    //   2541: ifeq -> 2555
    //   2544: aload #36
    //   2546: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2549: checkcast net/minecraft/server/level/ServerLevel
    //   2552: goto -> 2556
    //   2555: aconst_null
    //   2556: iconst_4
    //   2557: aload #36
    //   2559: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2562: invokeinterface getString : ()Ljava/lang/String;
    //   2567: aload #36
    //   2569: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2572: aload #36
    //   2574: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2577: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2580: aload #36
    //   2582: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2585: ldc_w 'kill @s'
    //   2588: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2591: pop
    //   2592: aload #7
    //   2594: instanceof net/mcreator/jujutsucraft/entity/EntityEyeRantaEntity
    //   2597: ifeq -> 2627
    //   2600: aload #7
    //   2602: checkcast net/mcreator/jujutsucraft/entity/EntityEyeRantaEntity
    //   2605: astore #36
    //   2607: aload #36
    //   2609: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   2612: getstatic net/mcreator/jujutsucraft/entity/EntityEyeRantaEntity.DATA_damage1 : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   2615: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   2618: checkcast java/lang/Boolean
    //   2621: invokevirtual booleanValue : ()Z
    //   2624: ifne -> 2742
    //   2627: aload #7
    //   2629: instanceof net/minecraft/world/entity/LivingEntity
    //   2632: ifeq -> 2650
    //   2635: aload #7
    //   2637: checkcast net/minecraft/world/entity/LivingEntity
    //   2640: astore #37
    //   2642: aload #37
    //   2644: invokevirtual m_21223_ : ()F
    //   2647: goto -> 2653
    //   2650: ldc_w -1.0
    //   2653: f2d
    //   2654: aload #7
    //   2656: instanceof net/minecraft/world/entity/LivingEntity
    //   2659: ifeq -> 2677
    //   2662: aload #7
    //   2664: checkcast net/minecraft/world/entity/LivingEntity
    //   2667: astore #38
    //   2669: aload #38
    //   2671: invokevirtual m_21233_ : ()F
    //   2674: goto -> 2680
    //   2677: ldc_w -1.0
    //   2680: f2d
    //   2681: ldc2_w 0.6
    //   2684: dmul
    //   2685: dcmpg
    //   2686: ifge -> 2742
    //   2689: aload #7
    //   2691: instanceof net/mcreator/jujutsucraft/entity/EntityEyeRantaEntity
    //   2694: ifeq -> 2719
    //   2697: aload #7
    //   2699: checkcast net/mcreator/jujutsucraft/entity/EntityEyeRantaEntity
    //   2702: astore #39
    //   2704: aload #39
    //   2706: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   2709: getstatic net/mcreator/jujutsucraft/entity/EntityEyeRantaEntity.DATA_damage1 : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   2712: iconst_1
    //   2713: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   2716: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   2719: aload #7
    //   2721: instanceof net/mcreator/jujutsucraft/entity/EntityEyeRantaEntity
    //   2724: ifeq -> 2742
    //   2727: aload #7
    //   2729: checkcast net/mcreator/jujutsucraft/entity/EntityEyeRantaEntity
    //   2732: astore #39
    //   2734: aload #39
    //   2736: ldc_w 'eye_ranta2'
    //   2739: invokevirtual setTexture : (Ljava/lang/String;)V
    //   2742: aload #7
    //   2744: instanceof net/mcreator/jujutsucraft/entity/EntityEyeRantaEntity
    //   2747: ifeq -> 2777
    //   2750: aload #7
    //   2752: checkcast net/mcreator/jujutsucraft/entity/EntityEyeRantaEntity
    //   2755: astore #36
    //   2757: aload #36
    //   2759: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   2762: getstatic net/mcreator/jujutsucraft/entity/EntityEyeRantaEntity.DATA_damage2 : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   2765: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   2768: checkcast java/lang/Boolean
    //   2771: invokevirtual booleanValue : ()Z
    //   2774: ifne -> 2892
    //   2777: aload #7
    //   2779: instanceof net/minecraft/world/entity/LivingEntity
    //   2782: ifeq -> 2800
    //   2785: aload #7
    //   2787: checkcast net/minecraft/world/entity/LivingEntity
    //   2790: astore #37
    //   2792: aload #37
    //   2794: invokevirtual m_21223_ : ()F
    //   2797: goto -> 2803
    //   2800: ldc_w -1.0
    //   2803: f2d
    //   2804: aload #7
    //   2806: instanceof net/minecraft/world/entity/LivingEntity
    //   2809: ifeq -> 2827
    //   2812: aload #7
    //   2814: checkcast net/minecraft/world/entity/LivingEntity
    //   2817: astore #38
    //   2819: aload #38
    //   2821: invokevirtual m_21233_ : ()F
    //   2824: goto -> 2830
    //   2827: ldc_w -1.0
    //   2830: f2d
    //   2831: ldc2_w 0.3
    //   2834: dmul
    //   2835: dcmpg
    //   2836: ifge -> 2892
    //   2839: aload #7
    //   2841: instanceof net/mcreator/jujutsucraft/entity/EntityEyeRantaEntity
    //   2844: ifeq -> 2869
    //   2847: aload #7
    //   2849: checkcast net/mcreator/jujutsucraft/entity/EntityEyeRantaEntity
    //   2852: astore #39
    //   2854: aload #39
    //   2856: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   2859: getstatic net/mcreator/jujutsucraft/entity/EntityEyeRantaEntity.DATA_damage2 : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   2862: iconst_1
    //   2863: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   2866: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   2869: aload #7
    //   2871: instanceof net/mcreator/jujutsucraft/entity/EntityEyeRantaEntity
    //   2874: ifeq -> 2892
    //   2877: aload #7
    //   2879: checkcast net/mcreator/jujutsucraft/entity/EntityEyeRantaEntity
    //   2882: astore #39
    //   2884: aload #39
    //   2886: ldc_w 'eye_ranta3'
    //   2889: invokevirtual setTexture : (Ljava/lang/String;)V
    //   2892: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #38	-> 0
    //   #39	-> 5
    //   #40	-> 6
    //   #41	-> 9
    //   #42	-> 12
    //   #43	-> 15
    //   #44	-> 18
    //   #45	-> 21
    //   #46	-> 24
    //   #47	-> 27
    //   #48	-> 30
    //   #49	-> 33
    //   #50	-> 36
    //   #51	-> 39
    //   #52	-> 42
    //   #53	-> 45
    //   #54	-> 48
    //   #55	-> 51
    //   #56	-> 58
    //   #57	-> 70
    //   #58	-> 77
    //   #59	-> 84
    //   #60	-> 91
    //   #61	-> 100
    //   #63	-> 116
    //   #64	-> 124
    //   #66	-> 128
    //   #67	-> 144
    //   #68	-> 166
    //   #69	-> 178
    //   #70	-> 184
    //   #71	-> 199
    //   #72	-> 207
    //   #73	-> 217
    //   #74	-> 267
    //   #73	-> 284
    //   #76	-> 287
    //   #77	-> 296
    //   #78	-> 303
    //   #79	-> 316
    //   #80	-> 324
    //   #82	-> 368
    //   #85	-> 406
    //   #86	-> 419
    //   #87	-> 451
    //   #88	-> 456
    //   #89	-> 475
    //   #90	-> 482
    //   #91	-> 497
    //   #92	-> 512
    //   #93	-> 547
    //   #94	-> 567
    //   #95	-> 582
    //   #96	-> 590
    //   #97	-> 614
    //   #101	-> 622
    //   #102	-> 632
    //   #101	-> 677
    //   #105	-> 683
    //   #107	-> 691
    //   #108	-> 695
    //   #109	-> 715
    //   #110	-> 730
    //   #112	-> 763
    //   #113	-> 774
    //   #114	-> 800
    //   #115	-> 827
    //   #116	-> 853
    //   #117	-> 880
    //   #118	-> 906
    //   #119	-> 933
    //   #120	-> 959
    //   #121	-> 986
    //   #122	-> 1012
    //   #123	-> 1039
    //   #124	-> 1065
    //   #125	-> 1092
    //   #126	-> 1118
    //   #128	-> 1145
    //   #129	-> 1156
    //   #130	-> 1165
    //   #131	-> 1173
    //   #132	-> 1225
    //   #133	-> 1276
    //   #134	-> 1283
    //   #135	-> 1327
    //   #136	-> 1371
    //   #137	-> 1386
    //   #138	-> 1395
    //   #140	-> 1454
    //   #141	-> 1480
    //   #142	-> 1504
    //   #143	-> 1512
    //   #145	-> 1520
    //   #147	-> 1523
    //   #149	-> 1585
    //   #150	-> 1646
    //   #151	-> 1661
    //   #152	-> 1697
    //   #154	-> 1705
    //   #155	-> 1709
    //   #156	-> 1728
    //   #157	-> 1753
    //   #156	-> 1808
    //   #162	-> 1812
    //   #163	-> 1831
    //   #164	-> 1839
    //   #165	-> 1847
    //   #162	-> 1850
    //   #173	-> 1856
    //   #175	-> 1867
    //   #176	-> 1882
    //   #177	-> 1914
    //   #178	-> 1945
    //   #179	-> 1971
    //   #180	-> 1998
    //   #183	-> 2001
    //   #184	-> 2016
    //   #185	-> 2026
    //   #187	-> 2080
    //   #183	-> 2131
    //   #191	-> 2137
    //   #192	-> 2148
    //   #193	-> 2162
    //   #194	-> 2179
    //   #195	-> 2193
    //   #196	-> 2205
    //   #197	-> 2220
    //   #198	-> 2237
    //   #199	-> 2251
    //   #200	-> 2263
    //   #202	-> 2278
    //   #203	-> 2287
    //   #204	-> 2295
    //   #206	-> 2311
    //   #207	-> 2315
    //   #208	-> 2334
    //   #209	-> 2385
    //   #208	-> 2414
    //   #213	-> 2418
    //   #214	-> 2426
    //   #215	-> 2442
    //   #218	-> 2454
    //   #219	-> 2462
    //   #220	-> 2470
    //   #226	-> 2485
    //   #227	-> 2489
    //   #228	-> 2508
    //   #229	-> 2559
    //   #228	-> 2588
    //   #233	-> 2592
    //   #234	-> 2627
    //   #235	-> 2689
    //   #236	-> 2704
    //   #237	-> 2719
    //   #238	-> 2734
    //   #241	-> 2742
    //   #242	-> 2777
    //   #243	-> 2839
    //   #244	-> 2854
    //   #245	-> 2869
    //   #246	-> 2884
    //   #249	-> 2892
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   316	90	36	_level	Lnet/minecraft/world/level/Level;
    //   497	15	38	_datEntSetI	Lnet/mcreator/jujutsucraft/entity/EntityImpactWaveEntity;
    //   527	40	38	_livingEntity22	Lnet/minecraft/world/entity/LivingEntity;
    //   582	8	38	animatable	Lnet/mcreator/jujutsucraft/entity/EntityImpactWaveEntity;
    //   451	171	37	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   419	203	36	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   625	58	36	index0	I
    //   730	33	37	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   695	68	36	_ent	Lnet/minecraft/world/entity/Entity;
    //   789	38	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   842	38	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   895	38	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   948	38	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1001	38	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1054	38	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1107	38	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1188	25	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1240	25	36	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1298	26	36	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1342	26	36	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1386	9	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1469	35	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1600	8	36	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1630	8	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1678	8	39	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1661	36	38	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1709	103	38	_ent	Lnet/minecraft/world/entity/Entity;
    //   1815	41	36	index1	I
    //   1960	38	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1945	53	39	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1882	119	36	_center	Lnet/minecraft/world/phys/Vec3;
    //   1914	87	37	_entfound	Ljava/util/List;
    //   2004	133	36	index2	I
    //   2315	103	36	_ent	Lnet/minecraft/world/entity/Entity;
    //   2489	103	36	_ent	Lnet/minecraft/world/entity/Entity;
    //   2607	20	36	_datEntL84	Lnet/mcreator/jujutsucraft/entity/EntityEyeRantaEntity;
    //   2642	8	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2669	8	38	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2704	15	39	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/EntityEyeRantaEntity;
    //   2734	8	39	animatable	Lnet/mcreator/jujutsucraft/entity/EntityEyeRantaEntity;
    //   2757	20	36	_datEntL89	Lnet/mcreator/jujutsucraft/entity/EntityEyeRantaEntity;
    //   2792	8	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2819	8	38	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2854	15	39	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/EntityEyeRantaEntity;
    //   2884	8	39	animatable	Lnet/mcreator/jujutsucraft/entity/EntityEyeRantaEntity;
    //   0	2893	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2893	1	x	D
    //   0	2893	3	y	D
    //   0	2893	5	z	D
    //   0	2893	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2884	8	owner_entity	Lnet/minecraft/world/entity/Entity;
    //   12	2881	9	target_entity	Lnet/minecraft/world/entity/Entity;
    //   15	2878	10	range	D
    //   18	2875	12	x_pos	D
    //   21	2872	14	y_pos	D
    //   24	2869	16	z_pos	D
    //   27	2866	18	height	D
    //   30	2863	20	cnt_life	D
    //   33	2860	22	power	D
    //   36	2857	24	distance	D
    //   39	2854	26	rnd	D
    //   42	2851	28	tick	D
    //   45	2848	30	magnification	D
    //   48	2845	32	old1	D
    //   51	2842	34	old2	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1914	87	37	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIEntityEyeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */