package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class StoneThrowingProcedure {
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
    //   39: aload #7
    //   41: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   44: ldc 'cnt1'
    //   46: aload #7
    //   48: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   51: ldc 'cnt1'
    //   53: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   56: dconst_1
    //   57: dadd
    //   58: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   61: aload #7
    //   63: instanceof net/minecraft/world/entity/LivingEntity
    //   66: ifeq -> 108
    //   69: aload #7
    //   71: checkcast net/minecraft/world/entity/LivingEntity
    //   74: astore #29
    //   76: aload #29
    //   78: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   81: invokevirtual m_5776_ : ()Z
    //   84: ifne -> 108
    //   87: aload #29
    //   89: new net/minecraft/world/effect/MobEffectInstance
    //   92: dup
    //   93: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   96: bipush #10
    //   98: iconst_4
    //   99: iconst_0
    //   100: iconst_0
    //   101: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   104: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   107: pop
    //   108: aload #7
    //   110: instanceof net/minecraft/world/entity/Mob
    //   113: ifeq -> 131
    //   116: aload #7
    //   118: checkcast net/minecraft/world/entity/Mob
    //   121: astore #29
    //   123: aload #29
    //   125: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   128: goto -> 132
    //   131: aconst_null
    //   132: instanceof net/minecraft/world/entity/LivingEntity
    //   135: ifeq -> 497
    //   138: aload #7
    //   140: instanceof net/minecraft/world/entity/LivingEntity
    //   143: ifeq -> 186
    //   146: aload #7
    //   148: checkcast net/minecraft/world/entity/LivingEntity
    //   151: astore #30
    //   153: aload #30
    //   155: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   158: invokevirtual m_5776_ : ()Z
    //   161: ifne -> 186
    //   164: aload #30
    //   166: new net/minecraft/world/effect/MobEffectInstance
    //   169: dup
    //   170: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   173: bipush #10
    //   175: bipush #9
    //   177: iconst_0
    //   178: iconst_0
    //   179: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   182: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   185: pop
    //   186: aload #7
    //   188: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   191: ldc 'PRESS_Z'
    //   193: iconst_0
    //   194: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   197: aload #7
    //   199: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   202: ldc2_w 8.0
    //   205: dcmpl
    //   206: ifle -> 366
    //   209: aload #7
    //   211: instanceof net/minecraft/world/entity/Mob
    //   214: ifeq -> 232
    //   217: aload #7
    //   219: checkcast net/minecraft/world/entity/Mob
    //   222: astore #30
    //   224: aload #30
    //   226: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   229: goto -> 233
    //   232: aconst_null
    //   233: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   236: ldc 'skill'
    //   238: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   241: dconst_0
    //   242: dcmpl
    //   243: ifeq -> 355
    //   246: aload #7
    //   248: instanceof net/minecraft/world/entity/Mob
    //   251: ifeq -> 269
    //   254: aload #7
    //   256: checkcast net/minecraft/world/entity/Mob
    //   259: astore #31
    //   261: aload #31
    //   263: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   266: goto -> 270
    //   269: aconst_null
    //   270: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   273: ldc 'skill'
    //   275: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   278: dconst_0
    //   279: dcmpl
    //   280: ifeq -> 318
    //   283: aload #7
    //   285: instanceof net/minecraft/world/entity/Mob
    //   288: ifeq -> 306
    //   291: aload #7
    //   293: checkcast net/minecraft/world/entity/Mob
    //   296: astore #32
    //   298: aload #32
    //   300: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   303: goto -> 307
    //   306: aconst_null
    //   307: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   310: ldc 'attack'
    //   312: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   315: ifne -> 355
    //   318: aload #7
    //   320: instanceof net/minecraft/world/entity/Mob
    //   323: ifeq -> 341
    //   326: aload #7
    //   328: checkcast net/minecraft/world/entity/Mob
    //   331: astore #33
    //   333: aload #33
    //   335: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   338: goto -> 342
    //   341: aconst_null
    //   342: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   345: ldc 'Damage'
    //   347: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   350: dconst_0
    //   351: dcmpl
    //   352: ifne -> 366
    //   355: aload #7
    //   357: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   360: ldc 'PRESS_Z'
    //   362: iconst_1
    //   363: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   366: aload #7
    //   368: instanceof net/minecraft/world/entity/Mob
    //   371: ifeq -> 389
    //   374: aload #7
    //   376: checkcast net/minecraft/world/entity/Mob
    //   379: astore #30
    //   381: aload #30
    //   383: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   386: goto -> 390
    //   389: aconst_null
    //   390: invokevirtual m_20185_ : ()D
    //   393: dstore #9
    //   395: aload #7
    //   397: instanceof net/minecraft/world/entity/Mob
    //   400: ifeq -> 418
    //   403: aload #7
    //   405: checkcast net/minecraft/world/entity/Mob
    //   408: astore #31
    //   410: aload #31
    //   412: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   415: goto -> 419
    //   418: aconst_null
    //   419: invokevirtual m_20186_ : ()D
    //   422: aload #7
    //   424: instanceof net/minecraft/world/entity/Mob
    //   427: ifeq -> 445
    //   430: aload #7
    //   432: checkcast net/minecraft/world/entity/Mob
    //   435: astore #30
    //   437: aload #30
    //   439: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   442: goto -> 446
    //   445: aconst_null
    //   446: invokevirtual m_20206_ : ()F
    //   449: f2d
    //   450: ldc2_w 0.5
    //   453: dmul
    //   454: dadd
    //   455: dstore #11
    //   457: aload #7
    //   459: instanceof net/minecraft/world/entity/Mob
    //   462: ifeq -> 480
    //   465: aload #7
    //   467: checkcast net/minecraft/world/entity/Mob
    //   470: astore #30
    //   472: aload #30
    //   474: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   477: goto -> 481
    //   480: aconst_null
    //   481: invokevirtual m_20189_ : ()D
    //   484: dstore #13
    //   486: dload #9
    //   488: dload #11
    //   490: dload #13
    //   492: aload #7
    //   494: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   497: aload #7
    //   499: instanceof net/minecraft/world/entity/LivingEntity
    //   502: ifeq -> 559
    //   505: aload #7
    //   507: checkcast net/minecraft/world/entity/LivingEntity
    //   510: astore #29
    //   512: aload #29
    //   514: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   517: invokevirtual m_5776_ : ()Z
    //   520: ifne -> 559
    //   523: aload #29
    //   525: new net/minecraft/world/effect/MobEffectInstance
    //   528: dup
    //   529: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   532: invokevirtual get : ()Ljava/lang/Object;
    //   535: checkcast net/minecraft/world/effect/MobEffect
    //   538: aload #7
    //   540: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   543: ldc 'COOLDOWN_TICKS'
    //   545: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   548: d2i
    //   549: iconst_0
    //   550: iconst_0
    //   551: iconst_0
    //   552: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   555: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   558: pop
    //   559: aload #7
    //   561: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   564: ldc 'cnt1'
    //   566: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   569: dconst_0
    //   570: dcmpl
    //   571: ifle -> 1995
    //   574: aload_0
    //   575: instanceof net/minecraft/world/level/Level
    //   578: ifeq -> 673
    //   581: aload_0
    //   582: checkcast net/minecraft/world/level/Level
    //   585: astore #29
    //   587: aload #29
    //   589: invokevirtual m_5776_ : ()Z
    //   592: ifne -> 637
    //   595: aload #29
    //   597: aconst_null
    //   598: dload_1
    //   599: dload_3
    //   600: dload #5
    //   602: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   605: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   608: new net/minecraft/resources/ResourceLocation
    //   611: dup
    //   612: ldc 'entity.wither.shoot'
    //   614: invokespecial <init> : (Ljava/lang/String;)V
    //   617: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   622: checkcast net/minecraft/sounds/SoundEvent
    //   625: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   628: fconst_2
    //   629: ldc 0.75
    //   631: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   634: goto -> 673
    //   637: aload #29
    //   639: dload_1
    //   640: dload_3
    //   641: dload #5
    //   643: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   646: new net/minecraft/resources/ResourceLocation
    //   649: dup
    //   650: ldc 'entity.wither.shoot'
    //   652: invokespecial <init> : (Ljava/lang/String;)V
    //   655: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   660: checkcast net/minecraft/sounds/SoundEvent
    //   663: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   666: fconst_2
    //   667: ldc 0.75
    //   669: iconst_0
    //   670: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   673: aload_0
    //   674: instanceof net/minecraft/world/level/Level
    //   677: ifeq -> 772
    //   680: aload_0
    //   681: checkcast net/minecraft/world/level/Level
    //   684: astore #29
    //   686: aload #29
    //   688: invokevirtual m_5776_ : ()Z
    //   691: ifne -> 736
    //   694: aload #29
    //   696: aconst_null
    //   697: dload_1
    //   698: dload_3
    //   699: dload #5
    //   701: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   704: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   707: new net/minecraft/resources/ResourceLocation
    //   710: dup
    //   711: ldc 'entity.player.attack.sweep'
    //   713: invokespecial <init> : (Ljava/lang/String;)V
    //   716: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   721: checkcast net/minecraft/sounds/SoundEvent
    //   724: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   727: fconst_2
    //   728: ldc 0.5
    //   730: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   733: goto -> 772
    //   736: aload #29
    //   738: dload_1
    //   739: dload_3
    //   740: dload #5
    //   742: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   745: new net/minecraft/resources/ResourceLocation
    //   748: dup
    //   749: ldc 'entity.player.attack.sweep'
    //   751: invokespecial <init> : (Ljava/lang/String;)V
    //   754: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   759: checkcast net/minecraft/sounds/SoundEvent
    //   762: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   765: fconst_2
    //   766: ldc 0.5
    //   768: iconst_0
    //   769: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   772: aload_0
    //   773: instanceof net/minecraft/world/level/Level
    //   776: ifeq -> 871
    //   779: aload_0
    //   780: checkcast net/minecraft/world/level/Level
    //   783: astore #29
    //   785: aload #29
    //   787: invokevirtual m_5776_ : ()Z
    //   790: ifne -> 835
    //   793: aload #29
    //   795: aconst_null
    //   796: dload_1
    //   797: dload_3
    //   798: dload #5
    //   800: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   803: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   806: new net/minecraft/resources/ResourceLocation
    //   809: dup
    //   810: ldc 'entity.player.attack.sweep'
    //   812: invokespecial <init> : (Ljava/lang/String;)V
    //   815: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   820: checkcast net/minecraft/sounds/SoundEvent
    //   823: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   826: fconst_2
    //   827: ldc 0.75
    //   829: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   832: goto -> 871
    //   835: aload #29
    //   837: dload_1
    //   838: dload_3
    //   839: dload #5
    //   841: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   844: new net/minecraft/resources/ResourceLocation
    //   847: dup
    //   848: ldc 'entity.player.attack.sweep'
    //   850: invokespecial <init> : (Ljava/lang/String;)V
    //   853: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   858: checkcast net/minecraft/sounds/SoundEvent
    //   861: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   864: fconst_2
    //   865: ldc 0.75
    //   867: iconst_0
    //   868: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   871: aload #7
    //   873: instanceof net/minecraft/world/entity/LivingEntity
    //   876: ifeq -> 895
    //   879: aload #7
    //   881: checkcast net/minecraft/world/entity/LivingEntity
    //   884: astore #29
    //   886: aload #29
    //   888: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   891: iconst_1
    //   892: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   895: aload #7
    //   897: instanceof net/minecraft/world/entity/LivingEntity
    //   900: ifeq -> 950
    //   903: aload #7
    //   905: checkcast net/minecraft/world/entity/LivingEntity
    //   908: astore #29
    //   910: aload #29
    //   912: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   915: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   918: invokevirtual get : ()Ljava/lang/Object;
    //   921: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   924: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   927: ifeq -> 950
    //   930: aload #29
    //   932: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   935: invokevirtual get : ()Ljava/lang/Object;
    //   938: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   941: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   944: ldc2_w -7.0
    //   947: invokevirtual m_22100_ : (D)V
    //   950: aload_0
    //   951: aload #7
    //   953: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   956: aload #7
    //   958: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   961: ldc 'cnt1'
    //   963: ldc2_w -1.0
    //   966: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   969: aload #7
    //   971: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   974: ldc 'cnt3'
    //   976: aload #7
    //   978: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   981: ldc 'cnt3'
    //   983: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   986: dconst_1
    //   987: dadd
    //   988: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   991: ldc2_w 15.0
    //   994: dstore #15
    //   996: aload #7
    //   998: invokevirtual m_146908_ : ()F
    //   1001: ldc 90.0
    //   1003: fadd
    //   1004: f2d
    //   1005: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1008: ldc2_w -45.0
    //   1011: ldc2_w 45.0
    //   1014: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1017: dadd
    //   1018: invokestatic toRadians : (D)D
    //   1021: dstore #19
    //   1023: aload #7
    //   1025: invokevirtual m_146909_ : ()F
    //   1028: f2d
    //   1029: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1032: ldc2_w -45.0
    //   1035: dconst_0
    //   1036: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1039: dadd
    //   1040: invokestatic toRadians : (D)D
    //   1043: dstore #17
    //   1045: fconst_2
    //   1046: aload #7
    //   1048: invokevirtual m_20205_ : ()F
    //   1051: fadd
    //   1052: f2d
    //   1053: dstore #21
    //   1055: aload #7
    //   1057: invokevirtual m_20185_ : ()D
    //   1060: dload #19
    //   1062: invokestatic cos : (D)D
    //   1065: dload #17
    //   1067: invokestatic cos : (D)D
    //   1070: dmul
    //   1071: dload #21
    //   1073: dmul
    //   1074: dadd
    //   1075: dstore #9
    //   1077: aload #7
    //   1079: invokevirtual m_20186_ : ()D
    //   1082: aload #7
    //   1084: invokevirtual m_20206_ : ()F
    //   1087: f2d
    //   1088: ldc2_w 0.75
    //   1091: dmul
    //   1092: dadd
    //   1093: dload #17
    //   1095: invokestatic sin : (D)D
    //   1098: ldc2_w -1.0
    //   1101: dmul
    //   1102: dload #21
    //   1104: dmul
    //   1105: dadd
    //   1106: dstore #11
    //   1108: aload #7
    //   1110: invokevirtual m_20189_ : ()D
    //   1113: dload #19
    //   1115: invokestatic sin : (D)D
    //   1118: dload #17
    //   1120: invokestatic cos : (D)D
    //   1123: dmul
    //   1124: dload #21
    //   1126: dmul
    //   1127: dadd
    //   1128: dstore #13
    //   1130: ldc2_w 6.5
    //   1133: dstore #23
    //   1135: aload_0
    //   1136: instanceof net/minecraft/server/level/ServerLevel
    //   1139: ifeq -> 1760
    //   1142: aload_0
    //   1143: checkcast net/minecraft/server/level/ServerLevel
    //   1146: astore #29
    //   1148: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.CAR : Lnet/minecraftforge/registries/RegistryObject;
    //   1151: invokevirtual get : ()Ljava/lang/Object;
    //   1154: checkcast net/minecraft/world/entity/EntityType
    //   1157: aload #29
    //   1159: aconst_null
    //   1160: aconst_null
    //   1161: dload #9
    //   1163: dload #11
    //   1165: dload #13
    //   1167: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1170: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1173: iconst_0
    //   1174: iconst_0
    //   1175: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1178: astore #30
    //   1180: aload #30
    //   1182: ifnull -> 1760
    //   1185: aload #30
    //   1187: aload_0
    //   1188: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1193: invokeinterface m_188501_ : ()F
    //   1198: ldc_w 360.0
    //   1201: fmul
    //   1202: invokevirtual m_146922_ : (F)V
    //   1205: aload #7
    //   1207: aload #30
    //   1209: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1212: aload #30
    //   1214: astore #31
    //   1216: aload #31
    //   1218: aload #7
    //   1220: invokevirtual m_146908_ : ()F
    //   1223: invokevirtual m_146922_ : (F)V
    //   1226: aload #31
    //   1228: aload #7
    //   1230: invokevirtual m_146909_ : ()F
    //   1233: invokevirtual m_146926_ : (F)V
    //   1236: aload #31
    //   1238: aload #31
    //   1240: invokevirtual m_146908_ : ()F
    //   1243: invokevirtual m_5618_ : (F)V
    //   1246: aload #31
    //   1248: aload #31
    //   1250: invokevirtual m_146908_ : ()F
    //   1253: invokevirtual m_5616_ : (F)V
    //   1256: aload #31
    //   1258: aload #31
    //   1260: invokevirtual m_146908_ : ()F
    //   1263: putfield f_19859_ : F
    //   1266: aload #31
    //   1268: aload #31
    //   1270: invokevirtual m_146909_ : ()F
    //   1273: putfield f_19860_ : F
    //   1276: aload #31
    //   1278: instanceof net/minecraft/world/entity/LivingEntity
    //   1281: ifeq -> 1311
    //   1284: aload #31
    //   1286: checkcast net/minecraft/world/entity/LivingEntity
    //   1289: astore #32
    //   1291: aload #32
    //   1293: aload #32
    //   1295: invokevirtual m_146908_ : ()F
    //   1298: putfield f_20884_ : F
    //   1301: aload #32
    //   1303: aload #32
    //   1305: invokevirtual m_146908_ : ()F
    //   1308: putfield f_20886_ : F
    //   1311: aload #30
    //   1313: aload #7
    //   1315: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1318: getfield f_82479_ : D
    //   1321: dload #23
    //   1323: dmul
    //   1324: aload #7
    //   1326: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1329: getfield f_82480_ : D
    //   1332: dload #23
    //   1334: dmul
    //   1335: aload #7
    //   1337: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1340: getfield f_82481_ : D
    //   1343: dload #23
    //   1345: dmul
    //   1346: invokevirtual m_5997_ : (DDD)V
    //   1349: aload #30
    //   1351: new net/minecraft/world/phys/Vec3
    //   1354: dup
    //   1355: aload #7
    //   1357: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1360: getfield f_82479_ : D
    //   1363: dload #23
    //   1365: dmul
    //   1366: aload #7
    //   1368: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1371: getfield f_82480_ : D
    //   1374: dload #23
    //   1376: dmul
    //   1377: aload #7
    //   1379: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1382: getfield f_82481_ : D
    //   1385: dload #23
    //   1387: dmul
    //   1388: invokespecial <init> : (DDD)V
    //   1391: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1394: aload #30
    //   1396: instanceof net/minecraft/world/entity/LivingEntity
    //   1399: ifeq -> 1447
    //   1402: aload #30
    //   1404: checkcast net/minecraft/world/entity/LivingEntity
    //   1407: astore #31
    //   1409: aload #31
    //   1411: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1414: invokevirtual m_5776_ : ()Z
    //   1417: ifne -> 1447
    //   1420: aload #31
    //   1422: new net/minecraft/world/effect/MobEffectInstance
    //   1425: dup
    //   1426: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1429: invokevirtual get : ()Ljava/lang/Object;
    //   1432: checkcast net/minecraft/world/effect/MobEffect
    //   1435: bipush #50
    //   1437: iconst_0
    //   1438: iconst_0
    //   1439: iconst_0
    //   1440: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1443: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1446: pop
    //   1447: aload #30
    //   1449: instanceof net/minecraft/world/entity/LivingEntity
    //   1452: ifeq -> 1501
    //   1455: aload #30
    //   1457: checkcast net/minecraft/world/entity/LivingEntity
    //   1460: astore #31
    //   1462: aload #31
    //   1464: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1467: invokevirtual m_5776_ : ()Z
    //   1470: ifne -> 1501
    //   1473: aload #31
    //   1475: new net/minecraft/world/effect/MobEffectInstance
    //   1478: dup
    //   1479: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1482: invokevirtual get : ()Ljava/lang/Object;
    //   1485: checkcast net/minecraft/world/effect/MobEffect
    //   1488: ldc_w 2147483647
    //   1491: iconst_0
    //   1492: iconst_0
    //   1493: iconst_0
    //   1494: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1497: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1500: pop
    //   1501: aload #30
    //   1503: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1506: ldc_w 'Shikigami'
    //   1509: iconst_1
    //   1510: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1513: aload #30
    //   1515: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1518: ldc_w 'canFly'
    //   1521: iconst_1
    //   1522: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1525: aload #30
    //   1527: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1530: ldc 'skill'
    //   1532: ldc2_w 1706.0
    //   1535: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1538: aload #30
    //   1540: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1543: ldc 'cnt1'
    //   1545: ldc2_w 6.0
    //   1548: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1551: aload #30
    //   1553: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1556: ldc_w 'cnt6'
    //   1559: ldc2_w -2.5
    //   1562: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1565: aload #30
    //   1567: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1570: ldc_w 'yaw'
    //   1573: aload #7
    //   1575: invokevirtual m_146908_ : ()F
    //   1578: f2d
    //   1579: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1582: aload #30
    //   1584: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1587: ldc_w 'pitch'
    //   1590: aload #7
    //   1592: invokevirtual m_146909_ : ()F
    //   1595: f2d
    //   1596: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1599: aload #30
    //   1601: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1604: ldc_w 'x_power'
    //   1607: aload #7
    //   1609: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1612: getfield f_82479_ : D
    //   1615: dload #23
    //   1617: dmul
    //   1618: ldc2_w 0.5
    //   1621: dmul
    //   1622: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1625: aload #30
    //   1627: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1630: ldc_w 'y_power'
    //   1633: aload #7
    //   1635: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1638: getfield f_82480_ : D
    //   1641: dload #23
    //   1643: dmul
    //   1644: ldc2_w 0.5
    //   1647: dmul
    //   1648: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1651: aload #30
    //   1653: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1656: ldc_w 'z_power'
    //   1659: aload #7
    //   1661: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1664: getfield f_82481_ : D
    //   1667: dload #23
    //   1669: dmul
    //   1670: ldc2_w 0.5
    //   1673: dmul
    //   1674: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1677: aload #30
    //   1679: instanceof net/minecraft/world/entity/LivingEntity
    //   1682: ifeq -> 1752
    //   1685: aload #30
    //   1687: checkcast net/minecraft/world/entity/LivingEntity
    //   1690: astore #31
    //   1692: new net/minecraft/world/item/ItemStack
    //   1695: dup
    //   1696: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SLAUGHTER_DEMON : Lnet/minecraftforge/registries/RegistryObject;
    //   1699: invokevirtual get : ()Ljava/lang/Object;
    //   1702: checkcast net/minecraft/world/level/ItemLike
    //   1705: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   1708: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1711: astore #32
    //   1713: aload #32
    //   1715: iconst_1
    //   1716: invokevirtual m_41764_ : (I)V
    //   1719: aload #31
    //   1721: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1724: aload #32
    //   1726: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   1729: aload #31
    //   1731: instanceof net/minecraft/world/entity/player/Player
    //   1734: ifeq -> 1752
    //   1737: aload #31
    //   1739: checkcast net/minecraft/world/entity/player/Player
    //   1742: astore #33
    //   1744: aload #33
    //   1746: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1749: invokevirtual m_6596_ : ()V
    //   1752: aload #29
    //   1754: aload #30
    //   1756: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1759: pop
    //   1760: aload #7
    //   1762: instanceof net/minecraft/world/entity/LivingEntity
    //   1765: ifeq -> 1800
    //   1768: aload #7
    //   1770: checkcast net/minecraft/world/entity/LivingEntity
    //   1773: astore #29
    //   1775: aload #29
    //   1777: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1780: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1783: ifeq -> 1800
    //   1786: aload #29
    //   1788: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1791: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1794: invokevirtual m_19564_ : ()I
    //   1797: goto -> 1801
    //   1800: iconst_0
    //   1801: bipush #6
    //   1803: isub
    //   1804: iconst_0
    //   1805: invokestatic max : (II)I
    //   1808: i2d
    //   1809: ldc2_w 0.5
    //   1812: dmul
    //   1813: ldc2_w 15.0
    //   1816: invokestatic min : (DD)D
    //   1819: invokestatic round : (D)J
    //   1822: l2d
    //   1823: dstore #27
    //   1825: aload #7
    //   1827: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1830: ldc 'PRESS_Z'
    //   1832: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1835: ifeq -> 1984
    //   1838: aload #7
    //   1840: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1843: ldc 'cnt3'
    //   1845: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1848: dload #27
    //   1850: dcmpg
    //   1851: ifge -> 1984
    //   1854: aload #7
    //   1856: instanceof net/minecraft/world/entity/player/Player
    //   1859: ifeq -> 1995
    //   1862: aload #7
    //   1864: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1867: aconst_null
    //   1868: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1871: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1874: dup
    //   1875: invokespecial <init> : ()V
    //   1878: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1881: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1884: getfield PlayerCursePowerChange : D
    //   1887: ldc2_w 5.0
    //   1890: dsub
    //   1891: dstore #29
    //   1893: aload #7
    //   1895: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1898: aconst_null
    //   1899: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1902: dload #29
    //   1904: aload #7
    //   1906: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1911: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1914: aload #7
    //   1916: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1919: aconst_null
    //   1920: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1923: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1926: dup
    //   1927: invokespecial <init> : ()V
    //   1930: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1933: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1936: getfield PlayerCursePower : D
    //   1939: aload #7
    //   1941: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1944: aconst_null
    //   1945: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1948: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1951: dup
    //   1952: invokespecial <init> : ()V
    //   1955: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1958: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1961: getfield PlayerCursePowerChange : D
    //   1964: dadd
    //   1965: dconst_0
    //   1966: dcmpg
    //   1967: ifgt -> 1995
    //   1970: aload #7
    //   1972: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1975: ldc 'skill'
    //   1977: dconst_0
    //   1978: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1981: goto -> 1995
    //   1984: aload #7
    //   1986: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1989: ldc 'skill'
    //   1991: dconst_0
    //   1992: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1995: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #32	-> 0
    //   #33	-> 5
    //   #34	-> 6
    //   #35	-> 9
    //   #36	-> 12
    //   #37	-> 15
    //   #38	-> 18
    //   #39	-> 21
    //   #40	-> 24
    //   #41	-> 27
    //   #42	-> 30
    //   #43	-> 33
    //   #44	-> 36
    //   #45	-> 39
    //   #46	-> 61
    //   #47	-> 87
    //   #48	-> 108
    //   #49	-> 138
    //   #50	-> 164
    //   #51	-> 186
    //   #52	-> 197
    //   #53	-> 209
    //   #54	-> 246
    //   #55	-> 283
    //   #56	-> 318
    //   #57	-> 355
    //   #60	-> 366
    //   #61	-> 395
    //   #62	-> 457
    //   #63	-> 486
    //   #65	-> 497
    //   #66	-> 523
    //   #67	-> 559
    //   #68	-> 574
    //   #69	-> 587
    //   #70	-> 595
    //   #72	-> 637
    //   #75	-> 673
    //   #76	-> 686
    //   #77	-> 694
    //   #79	-> 736
    //   #82	-> 772
    //   #83	-> 785
    //   #84	-> 793
    //   #86	-> 835
    //   #89	-> 871
    //   #90	-> 886
    //   #91	-> 895
    //   #92	-> 930
    //   #93	-> 950
    //   #94	-> 956
    //   #95	-> 969
    //   #96	-> 991
    //   #97	-> 996
    //   #98	-> 1023
    //   #99	-> 1045
    //   #100	-> 1055
    //   #101	-> 1077
    //   #102	-> 1108
    //   #103	-> 1130
    //   #104	-> 1135
    //   #105	-> 1148
    //   #106	-> 1180
    //   #107	-> 1185
    //   #108	-> 1205
    //   #110	-> 1212
    //   #111	-> 1216
    //   #112	-> 1226
    //   #113	-> 1236
    //   #114	-> 1246
    //   #115	-> 1256
    //   #116	-> 1266
    //   #117	-> 1276
    //   #118	-> 1291
    //   #119	-> 1301
    //   #122	-> 1311
    //   #123	-> 1349
    //   #124	-> 1394
    //   #125	-> 1420
    //   #126	-> 1447
    //   #127	-> 1473
    //   #128	-> 1501
    //   #129	-> 1513
    //   #130	-> 1525
    //   #131	-> 1538
    //   #132	-> 1551
    //   #133	-> 1565
    //   #134	-> 1582
    //   #135	-> 1599
    //   #136	-> 1625
    //   #137	-> 1651
    //   #138	-> 1677
    //   #139	-> 1692
    //   #140	-> 1713
    //   #141	-> 1719
    //   #142	-> 1729
    //   #143	-> 1744
    //   #145	-> 1752
    //   #148	-> 1760
    //   #149	-> 1825
    //   #150	-> 1854
    //   #152	-> 1862
    //   #153	-> 1893
    //   #158	-> 1914
    //   #159	-> 1945
    //   #160	-> 1970
    //   #164	-> 1984
    //   #167	-> 1995
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   76	32	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   123	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   153	33	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   224	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   261	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   298	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   333	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   381	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   410	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   437	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   472	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   512	47	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   587	86	29	_level	Lnet/minecraft/world/level/Level;
    //   686	86	29	_level	Lnet/minecraft/world/level/Level;
    //   785	86	29	_level	Lnet/minecraft/world/level/Level;
    //   886	9	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   910	40	29	_livingEntity31	Lnet/minecraft/world/entity/LivingEntity;
    //   1291	20	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1216	95	31	_ent	Lnet/minecraft/world/entity/Entity;
    //   1409	38	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1462	39	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1744	8	33	_player	Lnet/minecraft/world/entity/player/Player;
    //   1713	39	32	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   1692	60	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1180	580	30	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1148	612	29	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1775	25	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1893	21	29	_setval	D
    //   0	1996	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1996	1	x	D
    //   0	1996	3	y	D
    //   0	1996	5	z	D
    //   0	1996	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1987	8	logic_a	Z
    //   12	1984	9	x_pos	D
    //   15	1981	11	y_pos	D
    //   18	1978	13	z_pos	D
    //   21	1975	15	HP	D
    //   24	1972	17	pitch	D
    //   27	1969	19	yaw	D
    //   30	1966	21	distance	D
    //   33	1963	23	speed	D
    //   36	1960	25	size	D
    //   39	1957	27	strength	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\StoneThrowingProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */