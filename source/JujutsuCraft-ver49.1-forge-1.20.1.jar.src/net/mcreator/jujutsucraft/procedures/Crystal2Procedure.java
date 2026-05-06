package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class Crystal2Procedure {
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
    //   42: ldc ''
    //   44: astore #31
    //   46: aload #7
    //   48: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   51: ldc 'cnt1'
    //   53: aload #7
    //   55: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   58: ldc 'cnt1'
    //   60: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   63: dconst_1
    //   64: dadd
    //   65: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   68: aload #7
    //   70: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   73: ldc 'cnt2'
    //   75: aload #7
    //   77: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   80: ldc 'cnt2'
    //   82: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   85: dconst_1
    //   86: dadd
    //   87: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   90: aload #7
    //   92: instanceof net/minecraft/world/entity/LivingEntity
    //   95: ifeq -> 137
    //   98: aload #7
    //   100: checkcast net/minecraft/world/entity/LivingEntity
    //   103: astore #32
    //   105: aload #32
    //   107: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   110: invokevirtual m_5776_ : ()Z
    //   113: ifne -> 137
    //   116: aload #32
    //   118: new net/minecraft/world/effect/MobEffectInstance
    //   121: dup
    //   122: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   125: bipush #10
    //   127: iconst_4
    //   128: iconst_0
    //   129: iconst_0
    //   130: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   133: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   136: pop
    //   137: aload #7
    //   139: instanceof net/minecraft/world/entity/LivingEntity
    //   142: ifeq -> 199
    //   145: aload #7
    //   147: checkcast net/minecraft/world/entity/LivingEntity
    //   150: astore #32
    //   152: aload #32
    //   154: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   157: invokevirtual m_5776_ : ()Z
    //   160: ifne -> 199
    //   163: aload #32
    //   165: new net/minecraft/world/effect/MobEffectInstance
    //   168: dup
    //   169: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   172: invokevirtual get : ()Ljava/lang/Object;
    //   175: checkcast net/minecraft/world/effect/MobEffect
    //   178: aload #7
    //   180: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   183: ldc 'COOLDOWN_TICKS'
    //   185: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   188: d2i
    //   189: iconst_0
    //   190: iconst_0
    //   191: iconst_0
    //   192: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   195: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   198: pop
    //   199: aload #7
    //   201: instanceof net/minecraft/world/entity/Mob
    //   204: ifeq -> 222
    //   207: aload #7
    //   209: checkcast net/minecraft/world/entity/Mob
    //   212: astore #32
    //   214: aload #32
    //   216: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   219: goto -> 223
    //   222: aconst_null
    //   223: instanceof net/minecraft/world/entity/LivingEntity
    //   226: ifeq -> 588
    //   229: aload #7
    //   231: instanceof net/minecraft/world/entity/LivingEntity
    //   234: ifeq -> 277
    //   237: aload #7
    //   239: checkcast net/minecraft/world/entity/LivingEntity
    //   242: astore #33
    //   244: aload #33
    //   246: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   249: invokevirtual m_5776_ : ()Z
    //   252: ifne -> 277
    //   255: aload #33
    //   257: new net/minecraft/world/effect/MobEffectInstance
    //   260: dup
    //   261: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   264: bipush #10
    //   266: bipush #9
    //   268: iconst_0
    //   269: iconst_0
    //   270: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   273: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   276: pop
    //   277: aload #7
    //   279: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   282: ldc 'PRESS_Z'
    //   284: iconst_0
    //   285: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   288: aload #7
    //   290: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   293: ldc2_w 8.0
    //   296: dcmpl
    //   297: ifle -> 457
    //   300: aload #7
    //   302: instanceof net/minecraft/world/entity/Mob
    //   305: ifeq -> 323
    //   308: aload #7
    //   310: checkcast net/minecraft/world/entity/Mob
    //   313: astore #33
    //   315: aload #33
    //   317: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   320: goto -> 324
    //   323: aconst_null
    //   324: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   327: ldc 'skill'
    //   329: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   332: dconst_0
    //   333: dcmpl
    //   334: ifeq -> 446
    //   337: aload #7
    //   339: instanceof net/minecraft/world/entity/Mob
    //   342: ifeq -> 360
    //   345: aload #7
    //   347: checkcast net/minecraft/world/entity/Mob
    //   350: astore #34
    //   352: aload #34
    //   354: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   357: goto -> 361
    //   360: aconst_null
    //   361: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   364: ldc 'skill'
    //   366: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   369: dconst_0
    //   370: dcmpl
    //   371: ifeq -> 409
    //   374: aload #7
    //   376: instanceof net/minecraft/world/entity/Mob
    //   379: ifeq -> 397
    //   382: aload #7
    //   384: checkcast net/minecraft/world/entity/Mob
    //   387: astore #35
    //   389: aload #35
    //   391: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   394: goto -> 398
    //   397: aconst_null
    //   398: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   401: ldc 'attack'
    //   403: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   406: ifne -> 446
    //   409: aload #7
    //   411: instanceof net/minecraft/world/entity/Mob
    //   414: ifeq -> 432
    //   417: aload #7
    //   419: checkcast net/minecraft/world/entity/Mob
    //   422: astore #36
    //   424: aload #36
    //   426: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   429: goto -> 433
    //   432: aconst_null
    //   433: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   436: ldc 'Damage'
    //   438: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   441: dconst_0
    //   442: dcmpl
    //   443: ifne -> 457
    //   446: aload #7
    //   448: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   451: ldc 'PRESS_Z'
    //   453: iconst_1
    //   454: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   457: aload #7
    //   459: instanceof net/minecraft/world/entity/Mob
    //   462: ifeq -> 480
    //   465: aload #7
    //   467: checkcast net/minecraft/world/entity/Mob
    //   470: astore #33
    //   472: aload #33
    //   474: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   477: goto -> 481
    //   480: aconst_null
    //   481: invokevirtual m_20185_ : ()D
    //   484: dstore #9
    //   486: aload #7
    //   488: instanceof net/minecraft/world/entity/Mob
    //   491: ifeq -> 509
    //   494: aload #7
    //   496: checkcast net/minecraft/world/entity/Mob
    //   499: astore #34
    //   501: aload #34
    //   503: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   506: goto -> 510
    //   509: aconst_null
    //   510: invokevirtual m_20186_ : ()D
    //   513: aload #7
    //   515: instanceof net/minecraft/world/entity/Mob
    //   518: ifeq -> 536
    //   521: aload #7
    //   523: checkcast net/minecraft/world/entity/Mob
    //   526: astore #33
    //   528: aload #33
    //   530: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   533: goto -> 537
    //   536: aconst_null
    //   537: invokevirtual m_20206_ : ()F
    //   540: f2d
    //   541: ldc2_w 0.5
    //   544: dmul
    //   545: dadd
    //   546: dstore #11
    //   548: aload #7
    //   550: instanceof net/minecraft/world/entity/Mob
    //   553: ifeq -> 571
    //   556: aload #7
    //   558: checkcast net/minecraft/world/entity/Mob
    //   561: astore #33
    //   563: aload #33
    //   565: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   568: goto -> 572
    //   571: aconst_null
    //   572: invokevirtual m_20189_ : ()D
    //   575: dstore #13
    //   577: dload #9
    //   579: dload #11
    //   581: dload #13
    //   583: aload #7
    //   585: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   588: aload #7
    //   590: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   593: ldc 'cnt2'
    //   595: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   598: dconst_1
    //   599: dcmpl
    //   600: ifne -> 688
    //   603: aload #7
    //   605: instanceof net/minecraft/world/entity/LivingEntity
    //   608: ifeq -> 627
    //   611: aload #7
    //   613: checkcast net/minecraft/world/entity/LivingEntity
    //   616: astore #32
    //   618: aload #32
    //   620: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   623: iconst_1
    //   624: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   627: aload #7
    //   629: instanceof net/minecraft/world/entity/LivingEntity
    //   632: ifeq -> 682
    //   635: aload #7
    //   637: checkcast net/minecraft/world/entity/LivingEntity
    //   640: astore #32
    //   642: aload #32
    //   644: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   647: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   650: invokevirtual get : ()Ljava/lang/Object;
    //   653: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   656: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   659: ifeq -> 682
    //   662: aload #32
    //   664: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   667: invokevirtual get : ()Ljava/lang/Object;
    //   670: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   673: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   676: ldc2_w -7.0
    //   679: invokevirtual m_22100_ : (D)V
    //   682: aload_0
    //   683: aload #7
    //   685: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   688: aload #7
    //   690: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   693: ldc 'cnt1'
    //   695: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   698: dconst_0
    //   699: dcmpl
    //   700: ifle -> 1685
    //   703: aload_0
    //   704: instanceof net/minecraft/world/level/Level
    //   707: ifeq -> 800
    //   710: aload_0
    //   711: checkcast net/minecraft/world/level/Level
    //   714: astore #32
    //   716: aload #32
    //   718: invokevirtual m_5776_ : ()Z
    //   721: ifne -> 765
    //   724: aload #32
    //   726: aconst_null
    //   727: dload_1
    //   728: dload_3
    //   729: dload #5
    //   731: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   734: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   737: new net/minecraft/resources/ResourceLocation
    //   740: dup
    //   741: ldc 'jujutsucraft:frame_set'
    //   743: invokespecial <init> : (Ljava/lang/String;)V
    //   746: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   751: checkcast net/minecraft/sounds/SoundEvent
    //   754: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   757: fconst_2
    //   758: fconst_1
    //   759: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   762: goto -> 800
    //   765: aload #32
    //   767: dload_1
    //   768: dload_3
    //   769: dload #5
    //   771: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   774: new net/minecraft/resources/ResourceLocation
    //   777: dup
    //   778: ldc 'jujutsucraft:frame_set'
    //   780: invokespecial <init> : (Ljava/lang/String;)V
    //   783: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   788: checkcast net/minecraft/sounds/SoundEvent
    //   791: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   794: fconst_2
    //   795: fconst_1
    //   796: iconst_0
    //   797: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   800: aload #7
    //   802: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   805: ldc 'cnt1'
    //   807: ldc2_w -1.0
    //   810: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   813: aload #7
    //   815: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   818: ldc 'cnt3'
    //   820: aload #7
    //   822: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   825: ldc 'cnt3'
    //   827: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   830: dconst_1
    //   831: dadd
    //   832: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   835: ldc2_w 25.0
    //   838: dstore #15
    //   840: aload #7
    //   842: invokevirtual m_146908_ : ()F
    //   845: ldc 90.0
    //   847: fadd
    //   848: invokestatic random : ()D
    //   851: ldc2_w 0.5
    //   854: dcmpg
    //   855: ifge -> 863
    //   858: bipush #-90
    //   860: goto -> 865
    //   863: bipush #90
    //   865: i2f
    //   866: fadd
    //   867: f2d
    //   868: invokestatic toRadians : (D)D
    //   871: dstore #19
    //   873: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   876: ldc2_w -90.0
    //   879: dconst_0
    //   880: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   883: invokestatic toRadians : (D)D
    //   886: dstore #17
    //   888: fconst_2
    //   889: aload #7
    //   891: invokevirtual m_20205_ : ()F
    //   894: fadd
    //   895: f2d
    //   896: dstore #21
    //   898: aload #7
    //   900: invokevirtual m_20185_ : ()D
    //   903: dload #19
    //   905: invokestatic cos : (D)D
    //   908: dload #17
    //   910: invokestatic cos : (D)D
    //   913: dmul
    //   914: dload #21
    //   916: dmul
    //   917: dadd
    //   918: dstore #9
    //   920: aload #7
    //   922: invokevirtual m_20186_ : ()D
    //   925: aload #7
    //   927: invokevirtual m_20206_ : ()F
    //   930: f2d
    //   931: ldc2_w 0.75
    //   934: dmul
    //   935: dadd
    //   936: dload #17
    //   938: invokestatic sin : (D)D
    //   941: ldc2_w -1.0
    //   944: dmul
    //   945: dload #21
    //   947: dmul
    //   948: dadd
    //   949: dstore #11
    //   951: aload #7
    //   953: invokevirtual m_20189_ : ()D
    //   956: dload #19
    //   958: invokestatic sin : (D)D
    //   961: dload #17
    //   963: invokestatic cos : (D)D
    //   966: dmul
    //   967: dload #21
    //   969: dmul
    //   970: dadd
    //   971: dstore #13
    //   973: ldc2_w 6.5
    //   976: dstore #23
    //   978: aload #7
    //   980: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade112Entity
    //   983: ifeq -> 1001
    //   986: aload #7
    //   988: checkcast net/mcreator/jujutsucraft/entity/CursedSpiritGrade112Entity
    //   991: astore #32
    //   993: aload #32
    //   995: invokevirtual getTexture : ()Ljava/lang/String;
    //   998: goto -> 1004
    //   1001: ldc_w 'null'
    //   1004: astore #31
    //   1006: aload_0
    //   1007: instanceof net/minecraft/server/level/ServerLevel
    //   1010: ifeq -> 1436
    //   1013: aload_0
    //   1014: checkcast net/minecraft/server/level/ServerLevel
    //   1017: astore #32
    //   1019: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_CRYSTAL : Lnet/minecraftforge/registries/RegistryObject;
    //   1022: invokevirtual get : ()Ljava/lang/Object;
    //   1025: checkcast net/minecraft/world/entity/EntityType
    //   1028: aload #32
    //   1030: aconst_null
    //   1031: aconst_null
    //   1032: dload #9
    //   1034: dload #11
    //   1036: dload #13
    //   1038: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1041: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1044: iconst_0
    //   1045: iconst_0
    //   1046: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1049: astore #33
    //   1051: aload #33
    //   1053: ifnull -> 1436
    //   1056: aload #33
    //   1058: aload_0
    //   1059: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1064: invokeinterface m_188501_ : ()F
    //   1069: ldc_w 360.0
    //   1072: fmul
    //   1073: invokevirtual m_146922_ : (F)V
    //   1076: aload #7
    //   1078: aload #33
    //   1080: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1083: aload #33
    //   1085: astore #34
    //   1087: aload #34
    //   1089: aload #7
    //   1091: invokevirtual m_146908_ : ()F
    //   1094: invokevirtual m_146922_ : (F)V
    //   1097: aload #34
    //   1099: aload #7
    //   1101: invokevirtual m_146909_ : ()F
    //   1104: invokevirtual m_146926_ : (F)V
    //   1107: aload #34
    //   1109: aload #34
    //   1111: invokevirtual m_146908_ : ()F
    //   1114: invokevirtual m_5618_ : (F)V
    //   1117: aload #34
    //   1119: aload #34
    //   1121: invokevirtual m_146908_ : ()F
    //   1124: invokevirtual m_5616_ : (F)V
    //   1127: aload #34
    //   1129: aload #34
    //   1131: invokevirtual m_146908_ : ()F
    //   1134: putfield f_19859_ : F
    //   1137: aload #34
    //   1139: aload #34
    //   1141: invokevirtual m_146909_ : ()F
    //   1144: putfield f_19860_ : F
    //   1147: aload #34
    //   1149: instanceof net/minecraft/world/entity/LivingEntity
    //   1152: ifeq -> 1182
    //   1155: aload #34
    //   1157: checkcast net/minecraft/world/entity/LivingEntity
    //   1160: astore #35
    //   1162: aload #35
    //   1164: aload #35
    //   1166: invokevirtual m_146908_ : ()F
    //   1169: putfield f_20884_ : F
    //   1172: aload #35
    //   1174: aload #35
    //   1176: invokevirtual m_146908_ : ()F
    //   1179: putfield f_20886_ : F
    //   1182: aload #33
    //   1184: instanceof net/minecraft/world/entity/LivingEntity
    //   1187: ifeq -> 1224
    //   1190: aload #33
    //   1192: checkcast net/minecraft/world/entity/LivingEntity
    //   1195: astore #34
    //   1197: aload #34
    //   1199: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1202: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1205: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1208: ifeq -> 1224
    //   1211: aload #34
    //   1213: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1216: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1219: dload #15
    //   1221: invokevirtual m_22100_ : (D)V
    //   1224: aload #33
    //   1226: instanceof net/minecraft/world/entity/LivingEntity
    //   1229: ifeq -> 1247
    //   1232: aload #33
    //   1234: checkcast net/minecraft/world/entity/LivingEntity
    //   1237: astore #34
    //   1239: aload #34
    //   1241: dload #15
    //   1243: d2f
    //   1244: invokevirtual m_21153_ : (F)V
    //   1247: aload #33
    //   1249: instanceof net/minecraft/world/entity/LivingEntity
    //   1252: ifeq -> 1302
    //   1255: aload #33
    //   1257: checkcast net/minecraft/world/entity/LivingEntity
    //   1260: astore #34
    //   1262: aload #34
    //   1264: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1267: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1270: invokevirtual get : ()Ljava/lang/Object;
    //   1273: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1276: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1279: ifeq -> 1302
    //   1282: aload #34
    //   1284: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1287: invokevirtual get : ()Ljava/lang/Object;
    //   1290: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1293: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1296: ldc2_w 2.0
    //   1299: invokevirtual m_22100_ : (D)V
    //   1302: aload #33
    //   1304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1307: ldc_w 'cnt6'
    //   1310: ldc2_w -1.0
    //   1313: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1316: aload #33
    //   1318: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1321: ldc_w 'x_power'
    //   1324: aload #7
    //   1326: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1329: getfield f_82479_ : D
    //   1332: dload #23
    //   1334: dmul
    //   1335: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1338: aload #33
    //   1340: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1343: ldc_w 'y_power'
    //   1346: aload #7
    //   1348: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1351: getfield f_82480_ : D
    //   1354: dload #23
    //   1356: dmul
    //   1357: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1360: aload #33
    //   1362: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1365: ldc_w 'z_power'
    //   1368: aload #7
    //   1370: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1373: getfield f_82481_ : D
    //   1376: dload #23
    //   1378: dmul
    //   1379: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1382: aload #33
    //   1384: instanceof net/mcreator/jujutsucraft/entity/EntityCrystalEntity
    //   1387: ifeq -> 1398
    //   1390: aload #33
    //   1392: ldc_w 'act1'
    //   1395: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   1398: aload #7
    //   1400: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade112Entity
    //   1403: ifeq -> 1428
    //   1406: aload #33
    //   1408: instanceof net/mcreator/jujutsucraft/entity/EntityCrystalEntity
    //   1411: ifeq -> 1428
    //   1414: aload #33
    //   1416: checkcast net/mcreator/jujutsucraft/entity/EntityCrystalEntity
    //   1419: astore #34
    //   1421: aload #34
    //   1423: aload #31
    //   1425: invokevirtual setTexture : (Ljava/lang/String;)V
    //   1428: aload #32
    //   1430: aload #33
    //   1432: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1435: pop
    //   1436: aload #7
    //   1438: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1441: ldc 'cnt3'
    //   1443: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1446: ldc2_w 4.0
    //   1449: dcmpl
    //   1450: ifle -> 1685
    //   1453: ldc2_w 8.0
    //   1456: aload #7
    //   1458: instanceof net/minecraft/world/entity/LivingEntity
    //   1461: ifeq -> 1496
    //   1464: aload #7
    //   1466: checkcast net/minecraft/world/entity/LivingEntity
    //   1469: astore #32
    //   1471: aload #32
    //   1473: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1476: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1479: ifeq -> 1496
    //   1482: aload #32
    //   1484: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1487: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1490: invokevirtual m_19564_ : ()I
    //   1493: goto -> 1497
    //   1496: iconst_0
    //   1497: i2d
    //   1498: ldc2_w 0.25
    //   1501: dmul
    //   1502: dadd
    //   1503: ldc2_w 15.0
    //   1506: invokestatic min : (DD)D
    //   1509: invokestatic round : (D)J
    //   1512: l2d
    //   1513: dstore #27
    //   1515: aload #7
    //   1517: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1520: ldc 'PRESS_Z'
    //   1522: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1525: ifeq -> 1674
    //   1528: aload #7
    //   1530: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1533: ldc 'cnt3'
    //   1535: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1538: dload #27
    //   1540: dcmpg
    //   1541: ifge -> 1674
    //   1544: aload #7
    //   1546: instanceof net/minecraft/world/entity/player/Player
    //   1549: ifeq -> 1685
    //   1552: aload #7
    //   1554: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1557: aconst_null
    //   1558: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1561: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1564: dup
    //   1565: invokespecial <init> : ()V
    //   1568: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1571: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1574: getfield PlayerCursePowerChange : D
    //   1577: ldc2_w 5.0
    //   1580: dsub
    //   1581: dstore #32
    //   1583: aload #7
    //   1585: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1588: aconst_null
    //   1589: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1592: dload #32
    //   1594: aload #7
    //   1596: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1601: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1604: aload #7
    //   1606: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1609: aconst_null
    //   1610: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1613: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1616: dup
    //   1617: invokespecial <init> : ()V
    //   1620: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1623: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1626: getfield PlayerCursePower : D
    //   1629: aload #7
    //   1631: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1634: aconst_null
    //   1635: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1638: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1641: dup
    //   1642: invokespecial <init> : ()V
    //   1645: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1648: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1651: getfield PlayerCursePowerChange : D
    //   1654: dadd
    //   1655: dconst_0
    //   1656: dcmpg
    //   1657: ifgt -> 1685
    //   1660: aload #7
    //   1662: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1665: ldc 'skill'
    //   1667: dconst_0
    //   1668: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1671: goto -> 1685
    //   1674: aload #7
    //   1676: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1679: ldc 'skill'
    //   1681: dconst_0
    //   1682: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1685: return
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
    //   #46	-> 42
    //   #47	-> 46
    //   #48	-> 68
    //   #49	-> 90
    //   #50	-> 116
    //   #51	-> 137
    //   #52	-> 163
    //   #53	-> 199
    //   #54	-> 229
    //   #55	-> 255
    //   #56	-> 277
    //   #57	-> 288
    //   #58	-> 300
    //   #59	-> 337
    //   #60	-> 374
    //   #61	-> 409
    //   #62	-> 446
    //   #65	-> 457
    //   #66	-> 486
    //   #67	-> 548
    //   #68	-> 577
    //   #70	-> 588
    //   #71	-> 603
    //   #72	-> 618
    //   #73	-> 627
    //   #74	-> 662
    //   #75	-> 682
    //   #77	-> 688
    //   #78	-> 703
    //   #79	-> 716
    //   #80	-> 724
    //   #82	-> 765
    //   #85	-> 800
    //   #86	-> 813
    //   #87	-> 835
    //   #88	-> 840
    //   #89	-> 873
    //   #90	-> 888
    //   #91	-> 898
    //   #92	-> 920
    //   #93	-> 951
    //   #94	-> 973
    //   #95	-> 978
    //   #96	-> 1006
    //   #97	-> 1019
    //   #98	-> 1051
    //   #99	-> 1056
    //   #100	-> 1076
    //   #102	-> 1083
    //   #103	-> 1087
    //   #104	-> 1097
    //   #105	-> 1107
    //   #106	-> 1117
    //   #107	-> 1127
    //   #108	-> 1137
    //   #109	-> 1147
    //   #110	-> 1162
    //   #111	-> 1172
    //   #114	-> 1182
    //   #115	-> 1211
    //   #116	-> 1224
    //   #117	-> 1239
    //   #118	-> 1247
    //   #119	-> 1282
    //   #120	-> 1302
    //   #121	-> 1316
    //   #122	-> 1338
    //   #123	-> 1360
    //   #124	-> 1382
    //   #125	-> 1390
    //   #127	-> 1398
    //   #128	-> 1406
    //   #129	-> 1421
    //   #131	-> 1428
    //   #134	-> 1436
    //   #135	-> 1453
    //   #136	-> 1515
    //   #137	-> 1544
    //   #139	-> 1552
    //   #140	-> 1583
    //   #145	-> 1604
    //   #146	-> 1635
    //   #147	-> 1660
    //   #151	-> 1674
    //   #155	-> 1685
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   105	32	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   152	47	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   214	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   244	33	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   315	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   352	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   389	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   424	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   472	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   501	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   528	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   563	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   618	9	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   642	40	32	_livingEntity30	Lnet/minecraft/world/entity/LivingEntity;
    //   716	84	32	_level	Lnet/minecraft/world/level/Level;
    //   993	8	32	animatable	Lnet/mcreator/jujutsucraft/entity/CursedSpiritGrade112Entity;
    //   1162	20	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1087	95	34	_ent	Lnet/minecraft/world/entity/Entity;
    //   1197	27	34	_livingEntity50	Lnet/minecraft/world/entity/LivingEntity;
    //   1239	8	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1262	40	34	_livingEntity54	Lnet/minecraft/world/entity/LivingEntity;
    //   1421	7	34	animatable	Lnet/mcreator/jujutsucraft/entity/EntityCrystalEntity;
    //   1051	385	33	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1019	417	32	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1471	25	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1583	21	32	_setval	D
    //   0	1686	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1686	1	x	D
    //   0	1686	3	y	D
    //   0	1686	5	z	D
    //   0	1686	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1677	8	logic_a	Z
    //   12	1674	9	x_pos	D
    //   15	1671	11	y_pos	D
    //   18	1668	13	z_pos	D
    //   21	1665	15	HP	D
    //   24	1662	17	pitch	D
    //   27	1659	19	yaw	D
    //   30	1656	21	distance	D
    //   33	1653	23	speed	D
    //   36	1650	25	size	D
    //   39	1647	27	strength	D
    //   42	1644	29	range	D
    //   46	1640	31	stt1	Ljava/lang/String;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Crystal2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */