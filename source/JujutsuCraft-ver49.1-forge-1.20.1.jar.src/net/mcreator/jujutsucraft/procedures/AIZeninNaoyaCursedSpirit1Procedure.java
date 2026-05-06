package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIZeninNaoyaCursedSpirit1Procedure {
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
    //   33: aload #7
    //   35: invokevirtual m_6084_ : ()Z
    //   38: ifeq -> 2431
    //   41: aload #7
    //   43: instanceof net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   46: ifeq -> 76
    //   49: aload #7
    //   51: checkcast net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   54: astore #25
    //   56: aload #25
    //   58: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   61: getstatic net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   64: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   67: checkcast java/lang/Integer
    //   70: invokevirtual intValue : ()I
    //   73: goto -> 77
    //   76: iconst_0
    //   77: iconst_1
    //   78: if_icmpne -> 536
    //   81: aload #7
    //   83: instanceof net/minecraft/world/entity/LivingEntity
    //   86: ifeq -> 129
    //   89: aload #7
    //   91: checkcast net/minecraft/world/entity/LivingEntity
    //   94: astore #26
    //   96: aload #26
    //   98: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   101: invokevirtual m_5776_ : ()Z
    //   104: ifne -> 129
    //   107: aload #26
    //   109: new net/minecraft/world/effect/MobEffectInstance
    //   112: dup
    //   113: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   116: bipush #10
    //   118: bipush #9
    //   120: iconst_0
    //   121: iconst_0
    //   122: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   125: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   128: pop
    //   129: aload #7
    //   131: checkcast net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   134: invokevirtual getSyncedAnimation : ()Ljava/lang/String;
    //   137: ldc 'transform'
    //   139: invokevirtual equals : (Ljava/lang/Object;)Z
    //   142: ifne -> 160
    //   145: aload #7
    //   147: instanceof net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   150: ifeq -> 160
    //   153: aload #7
    //   155: ldc 'transform'
    //   157: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   160: aload_0
    //   161: aload #7
    //   163: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   166: ldc2_w 24.0
    //   169: dcmpg
    //   170: ifge -> 231
    //   173: aload #7
    //   175: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   178: invokevirtual m_7098_ : ()D
    //   181: ldc2_w 0.74
    //   184: dcmpg
    //   185: ifge -> 246
    //   188: aload #7
    //   190: new net/minecraft/world/phys/Vec3
    //   193: dup
    //   194: aload #7
    //   196: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   199: invokevirtual m_7096_ : ()D
    //   202: aload #7
    //   204: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   207: invokevirtual m_7098_ : ()D
    //   210: ldc2_w 0.2
    //   213: dadd
    //   214: aload #7
    //   216: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   219: invokevirtual m_7094_ : ()D
    //   222: invokespecial <init> : (DDD)V
    //   225: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   228: goto -> 246
    //   231: aload #7
    //   233: new net/minecraft/world/phys/Vec3
    //   236: dup
    //   237: dconst_0
    //   238: dconst_0
    //   239: dconst_0
    //   240: invokespecial <init> : (DDD)V
    //   243: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   246: aload #7
    //   248: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   251: ldc 'cnt_transform'
    //   253: aload #7
    //   255: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   258: ldc 'cnt_transform'
    //   260: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   263: dconst_1
    //   264: dadd
    //   265: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   268: aload #7
    //   270: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   273: ldc 'cnt_transform'
    //   275: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   278: ldc2_w 100.0
    //   281: dcmpl
    //   282: ifle -> 425
    //   285: aload #7
    //   287: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   290: ldc 'cnt_transform'
    //   292: dconst_0
    //   293: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   296: aload #7
    //   298: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   301: aload #7
    //   303: instanceof net/minecraft/world/entity/LivingEntity
    //   306: ifeq -> 325
    //   309: aload #7
    //   311: checkcast net/minecraft/world/entity/LivingEntity
    //   314: astore #26
    //   316: aload #26
    //   318: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   321: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   324: pop
    //   325: aload #7
    //   327: instanceof net/minecraft/world/entity/LivingEntity
    //   330: ifeq -> 370
    //   333: aload #7
    //   335: checkcast net/minecraft/world/entity/LivingEntity
    //   338: astore #26
    //   340: aload #26
    //   342: aload #7
    //   344: instanceof net/minecraft/world/entity/LivingEntity
    //   347: ifeq -> 365
    //   350: aload #7
    //   352: checkcast net/minecraft/world/entity/LivingEntity
    //   355: astore #27
    //   357: aload #27
    //   359: invokevirtual m_21233_ : ()F
    //   362: goto -> 367
    //   365: ldc -1.0
    //   367: invokevirtual m_21153_ : (F)V
    //   370: aload #7
    //   372: instanceof net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   375: ifeq -> 400
    //   378: aload #7
    //   380: checkcast net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   383: astore #26
    //   385: aload #26
    //   387: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   390: getstatic net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   393: iconst_2
    //   394: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   397: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   400: aload #7
    //   402: instanceof net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   405: ifeq -> 422
    //   408: aload #7
    //   410: checkcast net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   413: astore #26
    //   415: aload #26
    //   417: ldc 'naoya_cursed_spirit2'
    //   419: invokevirtual setTexture : (Ljava/lang/String;)V
    //   422: goto -> 2431
    //   425: aload #7
    //   427: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   430: ldc 'cnt_transform'
    //   432: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   435: ldc2_w 40.0
    //   438: dcmpg
    //   439: ifge -> 2431
    //   442: aload_0
    //   443: instanceof net/minecraft/server/level/ServerLevel
    //   446: ifeq -> 533
    //   449: aload_0
    //   450: checkcast net/minecraft/server/level/ServerLevel
    //   453: astore #26
    //   455: aload #26
    //   457: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   460: aload #7
    //   462: invokevirtual m_20185_ : ()D
    //   465: aload #7
    //   467: invokevirtual m_20186_ : ()D
    //   470: aload #7
    //   472: invokevirtual m_20206_ : ()F
    //   475: f2d
    //   476: ldc2_w 0.5
    //   479: dmul
    //   480: dadd
    //   481: aload #7
    //   483: invokevirtual m_20189_ : ()D
    //   486: ldc2_w 5.0
    //   489: aload #7
    //   491: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   494: dmul
    //   495: d2i
    //   496: aload #7
    //   498: invokevirtual m_20205_ : ()F
    //   501: f2d
    //   502: ldc2_w 0.25
    //   505: dmul
    //   506: aload #7
    //   508: invokevirtual m_20206_ : ()F
    //   511: f2d
    //   512: ldc2_w 0.25
    //   515: dmul
    //   516: aload #7
    //   518: invokevirtual m_20205_ : ()F
    //   521: f2d
    //   522: ldc2_w 0.25
    //   525: dmul
    //   526: ldc2_w 0.1
    //   529: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   532: pop
    //   533: goto -> 2431
    //   536: aload #7
    //   538: instanceof net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   541: ifeq -> 571
    //   544: aload #7
    //   546: checkcast net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   549: astore #26
    //   551: aload #26
    //   553: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   556: getstatic net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   559: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   562: checkcast java/lang/Integer
    //   565: invokevirtual intValue : ()I
    //   568: goto -> 572
    //   571: iconst_0
    //   572: ifne -> 825
    //   575: aload #7
    //   577: instanceof net/minecraft/world/entity/LivingEntity
    //   580: ifeq -> 598
    //   583: aload #7
    //   585: checkcast net/minecraft/world/entity/LivingEntity
    //   588: astore #27
    //   590: aload #27
    //   592: invokevirtual m_21223_ : ()F
    //   595: goto -> 600
    //   598: ldc -1.0
    //   600: f2d
    //   601: aload #7
    //   603: instanceof net/minecraft/world/entity/LivingEntity
    //   606: ifeq -> 624
    //   609: aload #7
    //   611: checkcast net/minecraft/world/entity/LivingEntity
    //   614: astore #28
    //   616: aload #28
    //   618: invokevirtual m_21233_ : ()F
    //   621: goto -> 626
    //   624: ldc -1.0
    //   626: f2d
    //   627: ldc2_w 0.5
    //   630: dmul
    //   631: dcmpg
    //   632: ifge -> 825
    //   635: aload #7
    //   637: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   640: ldc 'skill'
    //   642: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   645: dconst_0
    //   646: dcmpl
    //   647: ifne -> 825
    //   650: aload #7
    //   652: instanceof net/minecraft/world/entity/LivingEntity
    //   655: ifeq -> 680
    //   658: aload #7
    //   660: checkcast net/minecraft/world/entity/LivingEntity
    //   663: astore #32
    //   665: aload #32
    //   667: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   670: invokevirtual get : ()Ljava/lang/Object;
    //   673: checkcast net/minecraft/world/effect/MobEffect
    //   676: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   679: pop
    //   680: aload #7
    //   682: instanceof net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   685: ifeq -> 710
    //   688: aload #7
    //   690: checkcast net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   693: astore #32
    //   695: aload #32
    //   697: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   700: getstatic net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   703: iconst_1
    //   704: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   707: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   710: aload #7
    //   712: instanceof net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   715: ifeq -> 725
    //   718: aload #7
    //   720: ldc 'transform'
    //   722: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   725: aload_0
    //   726: instanceof net/minecraft/world/level/Level
    //   729: ifeq -> 822
    //   732: aload_0
    //   733: checkcast net/minecraft/world/level/Level
    //   736: astore #32
    //   738: aload #32
    //   740: invokevirtual m_5776_ : ()Z
    //   743: ifne -> 787
    //   746: aload #32
    //   748: aconst_null
    //   749: dload_1
    //   750: dload_3
    //   751: dload #5
    //   753: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   756: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   759: new net/minecraft/resources/ResourceLocation
    //   762: dup
    //   763: ldc 'entity.wither.death'
    //   765: invokespecial <init> : (Ljava/lang/String;)V
    //   768: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   773: checkcast net/minecraft/sounds/SoundEvent
    //   776: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   779: fconst_1
    //   780: fconst_1
    //   781: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   784: goto -> 822
    //   787: aload #32
    //   789: dload_1
    //   790: dload_3
    //   791: dload #5
    //   793: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   796: new net/minecraft/resources/ResourceLocation
    //   799: dup
    //   800: ldc 'entity.wither.death'
    //   802: invokespecial <init> : (Ljava/lang/String;)V
    //   805: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   810: checkcast net/minecraft/sounds/SoundEvent
    //   813: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   816: fconst_1
    //   817: fconst_1
    //   818: iconst_0
    //   819: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   822: goto -> 2431
    //   825: aload #7
    //   827: instanceof net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   830: ifeq -> 860
    //   833: aload #7
    //   835: checkcast net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   838: astore #29
    //   840: aload #29
    //   842: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   845: getstatic net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   848: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   851: checkcast java/lang/Integer
    //   854: invokevirtual intValue : ()I
    //   857: goto -> 861
    //   860: iconst_0
    //   861: iconst_2
    //   862: if_icmpne -> 1416
    //   865: aload #7
    //   867: instanceof net/minecraft/world/entity/LivingEntity
    //   870: ifeq -> 888
    //   873: aload #7
    //   875: checkcast net/minecraft/world/entity/LivingEntity
    //   878: astore #30
    //   880: aload #30
    //   882: invokevirtual m_21223_ : ()F
    //   885: goto -> 890
    //   888: ldc -1.0
    //   890: f2d
    //   891: aload #7
    //   893: instanceof net/minecraft/world/entity/LivingEntity
    //   896: ifeq -> 914
    //   899: aload #7
    //   901: checkcast net/minecraft/world/entity/LivingEntity
    //   904: astore #31
    //   906: aload #31
    //   908: invokevirtual m_21233_ : ()F
    //   911: goto -> 916
    //   914: ldc -1.0
    //   916: f2d
    //   917: ldc2_w 0.5
    //   920: dmul
    //   921: dcmpg
    //   922: iflt -> 940
    //   925: aload #7
    //   927: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   930: ldc 'cnt_transform'
    //   932: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   935: dconst_0
    //   936: dcmpl
    //   937: ifle -> 1416
    //   940: aload #7
    //   942: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   945: ldc 'skill'
    //   947: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   950: dconst_0
    //   951: dcmpl
    //   952: ifne -> 1416
    //   955: aload #7
    //   957: checkcast net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   960: invokevirtual getSyncedAnimation : ()Ljava/lang/String;
    //   963: ldc_w 'death'
    //   966: invokevirtual equals : (Ljava/lang/Object;)Z
    //   969: ifne -> 988
    //   972: aload #7
    //   974: instanceof net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   977: ifeq -> 988
    //   980: aload #7
    //   982: ldc_w 'death'
    //   985: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   988: aload #7
    //   990: instanceof net/minecraft/world/entity/LivingEntity
    //   993: ifeq -> 1018
    //   996: aload #7
    //   998: checkcast net/minecraft/world/entity/LivingEntity
    //   1001: astore #32
    //   1003: aload #32
    //   1005: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1008: invokevirtual get : ()Ljava/lang/Object;
    //   1011: checkcast net/minecraft/world/effect/MobEffect
    //   1014: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1017: pop
    //   1018: invokestatic random : ()D
    //   1021: ldc2_w 0.3
    //   1024: dcmpg
    //   1025: ifge -> 1127
    //   1028: aload_0
    //   1029: instanceof net/minecraft/world/level/Level
    //   1032: ifeq -> 1127
    //   1035: aload_0
    //   1036: checkcast net/minecraft/world/level/Level
    //   1039: astore #32
    //   1041: aload #32
    //   1043: invokevirtual m_5776_ : ()Z
    //   1046: ifne -> 1091
    //   1049: aload #32
    //   1051: aconst_null
    //   1052: dload_1
    //   1053: dload_3
    //   1054: dload #5
    //   1056: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1059: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1062: new net/minecraft/resources/ResourceLocation
    //   1065: dup
    //   1066: ldc_w 'jujutsucraft:crush'
    //   1069: invokespecial <init> : (Ljava/lang/String;)V
    //   1072: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1077: checkcast net/minecraft/sounds/SoundEvent
    //   1080: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1083: fconst_1
    //   1084: fconst_1
    //   1085: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1088: goto -> 1127
    //   1091: aload #32
    //   1093: dload_1
    //   1094: dload_3
    //   1095: dload #5
    //   1097: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1100: new net/minecraft/resources/ResourceLocation
    //   1103: dup
    //   1104: ldc_w 'jujutsucraft:crush'
    //   1107: invokespecial <init> : (Ljava/lang/String;)V
    //   1110: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1115: checkcast net/minecraft/sounds/SoundEvent
    //   1118: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1121: fconst_1
    //   1122: fconst_1
    //   1123: iconst_0
    //   1124: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1127: aload_0
    //   1128: instanceof net/minecraft/server/level/ServerLevel
    //   1131: ifeq -> 1224
    //   1134: aload_0
    //   1135: checkcast net/minecraft/server/level/ServerLevel
    //   1138: astore #32
    //   1140: aload #32
    //   1142: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BLOOD_PURPLE : Lnet/minecraftforge/registries/RegistryObject;
    //   1145: invokevirtual get : ()Ljava/lang/Object;
    //   1148: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1151: aload #7
    //   1153: invokevirtual m_20185_ : ()D
    //   1156: aload #7
    //   1158: invokevirtual m_20186_ : ()D
    //   1161: aload #7
    //   1163: invokevirtual m_20206_ : ()F
    //   1166: f2d
    //   1167: ldc2_w 0.5
    //   1170: dmul
    //   1171: dadd
    //   1172: aload #7
    //   1174: invokevirtual m_20189_ : ()D
    //   1177: ldc2_w 4.0
    //   1180: aload #7
    //   1182: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1185: dmul
    //   1186: d2i
    //   1187: aload #7
    //   1189: invokevirtual m_20205_ : ()F
    //   1192: f2d
    //   1193: ldc2_w 0.25
    //   1196: dmul
    //   1197: aload #7
    //   1199: invokevirtual m_20206_ : ()F
    //   1202: f2d
    //   1203: ldc2_w 0.25
    //   1206: dmul
    //   1207: aload #7
    //   1209: invokevirtual m_20205_ : ()F
    //   1212: f2d
    //   1213: ldc2_w 0.25
    //   1216: dmul
    //   1217: ldc2_w 0.5
    //   1220: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1223: pop
    //   1224: aload #7
    //   1226: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1229: ldc 'cnt_transform'
    //   1231: aload #7
    //   1233: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1236: ldc 'cnt_transform'
    //   1238: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1241: dconst_1
    //   1242: dadd
    //   1243: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1246: aload #7
    //   1248: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1251: ldc 'cnt_transform'
    //   1253: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1256: ldc2_w 20.0
    //   1259: dcmpl
    //   1260: ifle -> 2431
    //   1263: aload #7
    //   1265: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1268: ldc 'cnt_transform'
    //   1270: dconst_0
    //   1271: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1274: aload #7
    //   1276: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1279: aload #7
    //   1281: instanceof net/minecraft/world/entity/LivingEntity
    //   1284: ifeq -> 1303
    //   1287: aload #7
    //   1289: checkcast net/minecraft/world/entity/LivingEntity
    //   1292: astore #32
    //   1294: aload #32
    //   1296: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1299: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1302: pop
    //   1303: aload #7
    //   1305: instanceof net/minecraft/world/entity/LivingEntity
    //   1308: ifeq -> 1348
    //   1311: aload #7
    //   1313: checkcast net/minecraft/world/entity/LivingEntity
    //   1316: astore #32
    //   1318: aload #32
    //   1320: aload #7
    //   1322: instanceof net/minecraft/world/entity/LivingEntity
    //   1325: ifeq -> 1343
    //   1328: aload #7
    //   1330: checkcast net/minecraft/world/entity/LivingEntity
    //   1333: astore #33
    //   1335: aload #33
    //   1337: invokevirtual m_21233_ : ()F
    //   1340: goto -> 1345
    //   1343: ldc -1.0
    //   1345: invokevirtual m_21153_ : (F)V
    //   1348: aload #7
    //   1350: instanceof net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   1353: ifeq -> 1378
    //   1356: aload #7
    //   1358: checkcast net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   1361: astore #32
    //   1363: aload #32
    //   1365: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1368: getstatic net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1371: iconst_3
    //   1372: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   1375: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   1378: aload #7
    //   1380: instanceof net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   1383: ifeq -> 1401
    //   1386: aload #7
    //   1388: checkcast net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   1391: astore #32
    //   1393: aload #32
    //   1395: ldc_w 'naoya_cursed_spirit3'
    //   1398: invokevirtual setTexture : (Ljava/lang/String;)V
    //   1401: aload #7
    //   1403: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1406: ldc_w 'flag_domain'
    //   1409: iconst_1
    //   1410: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1413: goto -> 2431
    //   1416: aload_0
    //   1417: dload_1
    //   1418: dload_3
    //   1419: dload #5
    //   1421: aload #7
    //   1423: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1426: aload #7
    //   1428: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1431: ldc_w 'cnt_special'
    //   1434: aload #7
    //   1436: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1439: ldc_w 'cnt_special'
    //   1442: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1445: dconst_1
    //   1446: dadd
    //   1447: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1450: aload #7
    //   1452: instanceof net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   1455: ifeq -> 1485
    //   1458: aload #7
    //   1460: checkcast net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   1463: astore #32
    //   1465: aload #32
    //   1467: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1470: getstatic net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1473: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1476: checkcast java/lang/Integer
    //   1479: invokevirtual intValue : ()I
    //   1482: goto -> 1486
    //   1485: iconst_0
    //   1486: iconst_3
    //   1487: if_icmpne -> 1503
    //   1490: ldc2_w 3.0
    //   1493: dstore #13
    //   1495: ldc2_w 16.0
    //   1498: dstore #11
    //   1500: goto -> 1564
    //   1503: aload #7
    //   1505: instanceof net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   1508: ifeq -> 1538
    //   1511: aload #7
    //   1513: checkcast net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity
    //   1516: astore #33
    //   1518: aload #33
    //   1520: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1523: getstatic net/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1526: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1529: checkcast java/lang/Integer
    //   1532: invokevirtual intValue : ()I
    //   1535: goto -> 1539
    //   1538: iconst_0
    //   1539: iconst_2
    //   1540: if_icmpne -> 1556
    //   1543: ldc2_w 2.0
    //   1546: dstore #13
    //   1548: ldc2_w 16.0
    //   1551: dstore #11
    //   1553: goto -> 1564
    //   1556: dconst_1
    //   1557: dstore #13
    //   1559: ldc2_w 14.0
    //   1562: dstore #11
    //   1564: aload #7
    //   1566: instanceof net/minecraft/world/entity/LivingEntity
    //   1569: ifeq -> 1590
    //   1572: aload #7
    //   1574: checkcast net/minecraft/world/entity/LivingEntity
    //   1577: astore #32
    //   1579: aload #32
    //   1581: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1584: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1587: ifne -> 1640
    //   1590: aload #7
    //   1592: instanceof net/minecraft/world/entity/LivingEntity
    //   1595: ifeq -> 1640
    //   1598: aload #7
    //   1600: checkcast net/minecraft/world/entity/LivingEntity
    //   1603: astore #33
    //   1605: aload #33
    //   1607: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1610: invokevirtual m_5776_ : ()Z
    //   1613: ifne -> 1640
    //   1616: aload #33
    //   1618: new net/minecraft/world/effect/MobEffectInstance
    //   1621: dup
    //   1622: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1625: ldc_w 2147483647
    //   1628: dload #11
    //   1630: d2i
    //   1631: iconst_0
    //   1632: iconst_0
    //   1633: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1636: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1639: pop
    //   1640: aload #7
    //   1642: instanceof net/minecraft/world/entity/LivingEntity
    //   1645: ifeq -> 1666
    //   1648: aload #7
    //   1650: checkcast net/minecraft/world/entity/LivingEntity
    //   1653: astore #32
    //   1655: aload #32
    //   1657: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1660: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1663: ifne -> 1714
    //   1666: aload #7
    //   1668: instanceof net/minecraft/world/entity/LivingEntity
    //   1671: ifeq -> 1714
    //   1674: aload #7
    //   1676: checkcast net/minecraft/world/entity/LivingEntity
    //   1679: astore #33
    //   1681: aload #33
    //   1683: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1686: invokevirtual m_5776_ : ()Z
    //   1689: ifne -> 1714
    //   1692: aload #33
    //   1694: new net/minecraft/world/effect/MobEffectInstance
    //   1697: dup
    //   1698: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1701: ldc_w 2147483647
    //   1704: iconst_3
    //   1705: iconst_0
    //   1706: iconst_0
    //   1707: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1710: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1713: pop
    //   1714: aload #7
    //   1716: instanceof net/minecraft/world/entity/Mob
    //   1719: ifeq -> 1737
    //   1722: aload #7
    //   1724: checkcast net/minecraft/world/entity/Mob
    //   1727: astore #32
    //   1729: aload #32
    //   1731: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1734: goto -> 1738
    //   1737: aconst_null
    //   1738: instanceof net/minecraft/world/entity/LivingEntity
    //   1741: ifeq -> 2289
    //   1744: aload #7
    //   1746: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1749: ldc_w 'cnt_target'
    //   1752: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1755: ldc2_w 8.0
    //   1758: dcmpl
    //   1759: ifle -> 2289
    //   1762: aload #7
    //   1764: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1767: ldc_w 'cnt_x'
    //   1770: aload #7
    //   1772: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1775: ldc_w 'cnt_x'
    //   1778: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1781: dconst_1
    //   1782: dadd
    //   1783: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1786: dload #13
    //   1788: ldc2_w 2.0
    //   1791: dcmpl
    //   1792: iflt -> 1848
    //   1795: aload #7
    //   1797: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1800: ldc_w 'cnt_x'
    //   1803: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1806: ldc2_w 5.0
    //   1809: dcmpl
    //   1810: ifne -> 1848
    //   1813: aload #7
    //   1815: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1818: ldc_w 'cnt_special'
    //   1821: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1824: dconst_0
    //   1825: dcmpl
    //   1826: ifle -> 1848
    //   1829: aload #7
    //   1831: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1834: ldc_w 'cnt_special'
    //   1837: ldc2_w -40.0
    //   1840: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1843: aload #7
    //   1845: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1848: aload #7
    //   1850: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1853: ldc_w 'cnt_x'
    //   1856: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1859: ldc2_w 10.0
    //   1862: dcmpl
    //   1863: ifle -> 2301
    //   1866: aload #7
    //   1868: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1871: ldc 'skill'
    //   1873: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1876: dconst_0
    //   1877: dcmpl
    //   1878: ifne -> 2301
    //   1881: aload #7
    //   1883: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1886: ldc_w 'cnt_x'
    //   1889: dconst_0
    //   1890: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1893: dload #13
    //   1895: ldc2_w 3.0
    //   1898: dcmpl
    //   1899: iflt -> 1914
    //   1902: aload_0
    //   1903: dload_1
    //   1904: dload_3
    //   1905: dload #5
    //   1907: aload #7
    //   1909: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   1912: istore #8
    //   1914: iload #8
    //   1916: ifeq -> 1932
    //   1919: ldc2_w 20.0
    //   1922: dstore #15
    //   1924: ldc2_w 20.0
    //   1927: dstore #9
    //   1929: goto -> 2141
    //   1932: aload #7
    //   1934: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   1937: ifeq -> 2141
    //   1940: aload #7
    //   1942: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1945: dstore #17
    //   1947: iconst_0
    //   1948: istore #33
    //   1950: iload #33
    //   1952: sipush #256
    //   1955: if_icmpge -> 2141
    //   1958: ldc2_w 7.0
    //   1961: invokestatic random : ()D
    //   1964: ldc2_w 13.0
    //   1967: dmul
    //   1968: dadd
    //   1969: invokestatic round : (D)J
    //   1972: l2d
    //   1973: dstore #9
    //   1975: dload #9
    //   1977: ldc2_w 7.0
    //   1980: dcmpl
    //   1981: ifne -> 1992
    //   1984: ldc2_w 150.0
    //   1987: dstore #15
    //   1989: goto -> 2141
    //   1992: dload #9
    //   1994: ldc2_w 10.0
    //   1997: dcmpl
    //   1998: ifne -> 2028
    //   2001: ldc2_w 75.0
    //   2004: dstore #15
    //   2006: dload #13
    //   2008: dconst_1
    //   2009: dcmpg
    //   2010: ifgt -> 2016
    //   2013: goto -> 2135
    //   2016: dload #17
    //   2018: ldc2_w 16.0
    //   2021: dcmpl
    //   2022: ifle -> 2141
    //   2025: goto -> 2135
    //   2028: dload #9
    //   2030: ldc2_w 15.0
    //   2033: dcmpl
    //   2034: ifne -> 2064
    //   2037: ldc2_w 240.0
    //   2040: dstore #15
    //   2042: dload #13
    //   2044: ldc2_w 2.0
    //   2047: dcmpg
    //   2048: ifgt -> 2141
    //   2051: invokestatic random : ()D
    //   2054: ldc2_w 0.75
    //   2057: dcmpg
    //   2058: ifge -> 2141
    //   2061: goto -> 2135
    //   2064: dload #9
    //   2066: ldc2_w 16.0
    //   2069: dcmpl
    //   2070: ifne -> 2090
    //   2073: ldc2_w 140.0
    //   2076: dstore #15
    //   2078: dload #13
    //   2080: ldc2_w 3.0
    //   2083: dcmpl
    //   2084: iflt -> 2141
    //   2087: goto -> 2135
    //   2090: dload #9
    //   2092: ldc2_w 20.0
    //   2095: dcmpl
    //   2096: ifne -> 2132
    //   2099: ldc2_w 20.0
    //   2102: dstore #15
    //   2104: dload #13
    //   2106: ldc2_w 2.0
    //   2109: dcmpg
    //   2110: ifgt -> 2116
    //   2113: goto -> 2135
    //   2116: aload_0
    //   2117: dload_1
    //   2118: dload_3
    //   2119: dload #5
    //   2121: aload #7
    //   2123: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   2126: ifeq -> 2141
    //   2129: goto -> 2135
    //   2132: dconst_0
    //   2133: dstore #9
    //   2135: iinc #33, 1
    //   2138: goto -> 1950
    //   2141: dload #9
    //   2143: dconst_0
    //   2144: dcmpl
    //   2145: ifle -> 2280
    //   2148: aload #7
    //   2150: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   2153: aload #7
    //   2155: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2158: ldc 'skill'
    //   2160: ldc2_w 1900.0
    //   2163: dload #9
    //   2165: dadd
    //   2166: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2169: aload #7
    //   2171: instanceof net/minecraft/world/entity/LivingEntity
    //   2174: ifeq -> 2223
    //   2177: aload #7
    //   2179: checkcast net/minecraft/world/entity/LivingEntity
    //   2182: astore #33
    //   2184: aload #33
    //   2186: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2189: invokevirtual m_5776_ : ()Z
    //   2192: ifne -> 2223
    //   2195: aload #33
    //   2197: new net/minecraft/world/effect/MobEffectInstance
    //   2200: dup
    //   2201: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   2204: invokevirtual get : ()Ljava/lang/Object;
    //   2207: checkcast net/minecraft/world/effect/MobEffect
    //   2210: dload #15
    //   2212: d2i
    //   2213: iconst_0
    //   2214: iconst_0
    //   2215: iconst_0
    //   2216: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2219: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2222: pop
    //   2223: aload #7
    //   2225: instanceof net/minecraft/world/entity/LivingEntity
    //   2228: ifeq -> 2277
    //   2231: aload #7
    //   2233: checkcast net/minecraft/world/entity/LivingEntity
    //   2236: astore #33
    //   2238: aload #33
    //   2240: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2243: invokevirtual m_5776_ : ()Z
    //   2246: ifne -> 2277
    //   2249: aload #33
    //   2251: new net/minecraft/world/effect/MobEffectInstance
    //   2254: dup
    //   2255: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2258: invokevirtual get : ()Ljava/lang/Object;
    //   2261: checkcast net/minecraft/world/effect/MobEffect
    //   2264: ldc_w 2147483647
    //   2267: iconst_0
    //   2268: iconst_0
    //   2269: iconst_0
    //   2270: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2273: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2276: pop
    //   2277: goto -> 2301
    //   2280: aload_0
    //   2281: aload #7
    //   2283: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2286: goto -> 2301
    //   2289: aload #7
    //   2291: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2294: ldc_w 'cnt_x'
    //   2297: dconst_0
    //   2298: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2301: dload #13
    //   2303: ldc2_w 2.0
    //   2306: dcmpg
    //   2307: ifgt -> 2431
    //   2310: aload #7
    //   2312: invokevirtual m_20096_ : ()Z
    //   2315: ifne -> 2431
    //   2318: aload #7
    //   2320: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2323: invokevirtual m_7098_ : ()D
    //   2326: ldc2_w -0.26
    //   2329: dcmpg
    //   2330: ifge -> 2376
    //   2333: aload #7
    //   2335: new net/minecraft/world/phys/Vec3
    //   2338: dup
    //   2339: aload #7
    //   2341: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2344: invokevirtual m_7096_ : ()D
    //   2347: aload #7
    //   2349: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2352: invokevirtual m_7098_ : ()D
    //   2355: ldc2_w 0.025
    //   2358: dadd
    //   2359: aload #7
    //   2361: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2364: invokevirtual m_7094_ : ()D
    //   2367: invokespecial <init> : (DDD)V
    //   2370: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2373: goto -> 2431
    //   2376: aload #7
    //   2378: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2381: invokevirtual m_7098_ : ()D
    //   2384: ldc2_w -0.24
    //   2387: dcmpl
    //   2388: ifle -> 2431
    //   2391: aload #7
    //   2393: new net/minecraft/world/phys/Vec3
    //   2396: dup
    //   2397: aload #7
    //   2399: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2402: invokevirtual m_7096_ : ()D
    //   2405: aload #7
    //   2407: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2410: invokevirtual m_7098_ : ()D
    //   2413: ldc2_w 0.025
    //   2416: dsub
    //   2417: aload #7
    //   2419: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2422: invokevirtual m_7094_ : ()D
    //   2425: invokespecial <init> : (DDD)V
    //   2428: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2431: return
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
    //   #38	-> 41
    //   #39	-> 81
    //   #40	-> 107
    //   #41	-> 129
    //   #42	-> 145
    //   #43	-> 153
    //   #46	-> 160
    //   #47	-> 173
    //   #48	-> 188
    //   #51	-> 231
    //   #53	-> 246
    //   #54	-> 268
    //   #55	-> 285
    //   #56	-> 296
    //   #57	-> 301
    //   #58	-> 316
    //   #59	-> 325
    //   #60	-> 340
    //   #61	-> 370
    //   #62	-> 385
    //   #63	-> 400
    //   #64	-> 415
    //   #65	-> 425
    //   #66	-> 442
    //   #67	-> 455
    //   #68	-> 508
    //   #67	-> 529
    //   #71	-> 536
    //   #72	-> 575
    //   #73	-> 650
    //   #74	-> 665
    //   #75	-> 680
    //   #76	-> 695
    //   #77	-> 710
    //   #78	-> 718
    //   #80	-> 725
    //   #81	-> 738
    //   #82	-> 746
    //   #84	-> 787
    //   #87	-> 825
    //   #88	-> 865
    //   #89	-> 942
    //   #90	-> 955
    //   #91	-> 972
    //   #92	-> 980
    //   #95	-> 988
    //   #96	-> 1003
    //   #97	-> 1018
    //   #98	-> 1028
    //   #99	-> 1041
    //   #100	-> 1049
    //   #102	-> 1091
    //   #106	-> 1127
    //   #107	-> 1140
    //   #108	-> 1182
    //   #107	-> 1220
    //   #109	-> 1224
    //   #110	-> 1246
    //   #111	-> 1263
    //   #112	-> 1274
    //   #113	-> 1279
    //   #114	-> 1294
    //   #115	-> 1303
    //   #116	-> 1318
    //   #117	-> 1348
    //   #118	-> 1363
    //   #119	-> 1378
    //   #120	-> 1393
    //   #121	-> 1401
    //   #124	-> 1416
    //   #125	-> 1426
    //   #126	-> 1450
    //   #127	-> 1490
    //   #128	-> 1495
    //   #129	-> 1503
    //   #130	-> 1543
    //   #131	-> 1548
    //   #133	-> 1556
    //   #134	-> 1559
    //   #136	-> 1564
    //   #137	-> 1590
    //   #138	-> 1616
    //   #140	-> 1640
    //   #141	-> 1666
    //   #142	-> 1692
    //   #144	-> 1714
    //   #145	-> 1762
    //   #146	-> 1786
    //   #147	-> 1813
    //   #148	-> 1829
    //   #149	-> 1843
    //   #152	-> 1848
    //   #153	-> 1881
    //   #154	-> 1893
    //   #155	-> 1902
    //   #157	-> 1914
    //   #158	-> 1919
    //   #159	-> 1924
    //   #161	-> 1932
    //   #162	-> 1940
    //   #163	-> 1947
    //   #164	-> 1958
    //   #165	-> 1975
    //   #166	-> 1984
    //   #167	-> 1992
    //   #168	-> 2001
    //   #169	-> 2006
    //   #170	-> 2013
    //   #172	-> 2016
    //   #173	-> 2025
    //   #175	-> 2028
    //   #176	-> 2037
    //   #177	-> 2042
    //   #178	-> 2051
    //   #179	-> 2061
    //   #182	-> 2064
    //   #183	-> 2073
    //   #184	-> 2078
    //   #185	-> 2087
    //   #187	-> 2090
    //   #188	-> 2099
    //   #189	-> 2104
    //   #190	-> 2113
    //   #192	-> 2116
    //   #193	-> 2129
    //   #196	-> 2132
    //   #163	-> 2135
    //   #203	-> 2141
    //   #204	-> 2148
    //   #205	-> 2153
    //   #206	-> 2169
    //   #207	-> 2195
    //   #208	-> 2223
    //   #209	-> 2249
    //   #211	-> 2280
    //   #215	-> 2289
    //   #217	-> 2301
    //   #218	-> 2310
    //   #219	-> 2318
    //   #220	-> 2333
    //   #221	-> 2376
    //   #222	-> 2391
    //   #229	-> 2431
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   56	20	25	_datEntI	Lnet/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity;
    //   96	33	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   316	9	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   357	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   340	30	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   385	15	26	_datEntSetI	Lnet/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity;
    //   415	7	26	animatable	Lnet/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity;
    //   455	78	26	_level	Lnet/minecraft/server/level/ServerLevel;
    //   551	20	26	_datEntI	Lnet/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity;
    //   590	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   616	8	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   665	15	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   695	15	32	_datEntSetI	Lnet/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity;
    //   738	84	32	_level	Lnet/minecraft/world/level/Level;
    //   840	20	29	_datEntI	Lnet/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity;
    //   880	8	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   906	8	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1003	15	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1041	86	32	_level	Lnet/minecraft/world/level/Level;
    //   1140	84	32	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1294	9	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1335	8	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1318	30	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1363	15	32	_datEntSetI	Lnet/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity;
    //   1393	8	32	animatable	Lnet/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity;
    //   1465	20	32	_datEntI	Lnet/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity;
    //   1518	20	33	_datEntI	Lnet/mcreator/jujutsucraft/entity/ZeninNaoyaCursedSpiritEntity;
    //   1579	11	32	_livEnt68	Lnet/minecraft/world/entity/LivingEntity;
    //   1605	35	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1655	11	32	_livEnt70	Lnet/minecraft/world/entity/LivingEntity;
    //   1681	33	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1729	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1950	191	33	index0	I
    //   2184	39	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2238	39	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	2432	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2432	1	x	D
    //   0	2432	3	y	D
    //   0	2432	5	z	D
    //   0	2432	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2423	8	domain	Z
    //   12	2420	9	rnd	D
    //   15	2417	11	level_strength	D
    //   18	2414	13	form	D
    //   21	2411	15	tick	D
    //   24	2408	17	distance	D
    //   27	2405	19	y_pos	D
    //   30	2402	21	CNT6	D
    //   33	2399	23	dis	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIZeninNaoyaCursedSpirit1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */