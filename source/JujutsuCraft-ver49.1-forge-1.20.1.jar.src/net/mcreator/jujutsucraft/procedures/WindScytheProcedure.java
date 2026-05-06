package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class WindScytheProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: dconst_0
    //   13: dstore #12
    //   15: dconst_0
    //   16: dstore #14
    //   18: dconst_0
    //   19: dstore #16
    //   21: dconst_0
    //   22: dstore #18
    //   24: dconst_0
    //   25: dstore #20
    //   27: dconst_0
    //   28: dstore #22
    //   30: dconst_0
    //   31: dstore #24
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
    //   57: invokevirtual m_146908_ : ()F
    //   60: ldc 90.0
    //   62: fadd
    //   63: f2d
    //   64: invokestatic toRadians : (D)D
    //   67: dstore #22
    //   69: aload #7
    //   71: invokevirtual m_146909_ : ()F
    //   74: f2d
    //   75: invokestatic toRadians : (D)D
    //   78: dstore #12
    //   80: aload #7
    //   82: invokevirtual m_20185_ : ()D
    //   85: dload #22
    //   87: invokestatic cos : (D)D
    //   90: dload #12
    //   92: invokestatic cos : (D)D
    //   95: dmul
    //   96: fconst_1
    //   97: aload #7
    //   99: invokevirtual m_20205_ : ()F
    //   102: fadd
    //   103: f2d
    //   104: dmul
    //   105: dadd
    //   106: dstore #16
    //   108: aload #7
    //   110: invokevirtual m_20186_ : ()D
    //   113: aload #7
    //   115: invokevirtual m_20206_ : ()F
    //   118: f2d
    //   119: ldc2_w 0.6
    //   122: dmul
    //   123: dadd
    //   124: dload #12
    //   126: invokestatic sin : (D)D
    //   129: ldc2_w -1.0
    //   132: dmul
    //   133: fconst_1
    //   134: aload #7
    //   136: invokevirtual m_20205_ : ()F
    //   139: fadd
    //   140: f2d
    //   141: dmul
    //   142: dadd
    //   143: dstore #18
    //   145: aload #7
    //   147: invokevirtual m_20189_ : ()D
    //   150: dload #22
    //   152: invokestatic sin : (D)D
    //   155: dload #12
    //   157: invokestatic cos : (D)D
    //   160: dmul
    //   161: fconst_1
    //   162: aload #7
    //   164: invokevirtual m_20205_ : ()F
    //   167: fadd
    //   168: f2d
    //   169: dmul
    //   170: dadd
    //   171: dstore #20
    //   173: dconst_1
    //   174: aload #7
    //   176: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   179: ldc 'cnt6'
    //   181: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   184: ldc2_w 0.1
    //   187: dmul
    //   188: dadd
    //   189: dstore #10
    //   191: aload #7
    //   193: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   196: dstore #24
    //   198: aload #7
    //   200: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   203: ldc 'cnt1'
    //   205: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   208: ldc2_w 10.0
    //   211: dcmpg
    //   212: ifge -> 1207
    //   215: aload #7
    //   217: instanceof net/minecraft/world/entity/LivingEntity
    //   220: ifeq -> 277
    //   223: aload #7
    //   225: checkcast net/minecraft/world/entity/LivingEntity
    //   228: astore #26
    //   230: aload #26
    //   232: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   235: invokevirtual m_5776_ : ()Z
    //   238: ifne -> 277
    //   241: aload #26
    //   243: new net/minecraft/world/effect/MobEffectInstance
    //   246: dup
    //   247: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   250: invokevirtual get : ()Ljava/lang/Object;
    //   253: checkcast net/minecraft/world/effect/MobEffect
    //   256: aload #7
    //   258: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   261: ldc 'COOLDOWN_TICKS'
    //   263: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   266: d2i
    //   267: iconst_0
    //   268: iconst_0
    //   269: iconst_0
    //   270: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   273: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   276: pop
    //   277: aload_0
    //   278: dconst_1
    //   279: dload #24
    //   281: dmul
    //   282: ldc2_w 90.0
    //   285: ldc2_w 0.5
    //   288: dload #24
    //   290: dmul
    //   291: ldc2_w 0.75
    //   294: dload #24
    //   296: dmul
    //   297: dconst_1
    //   298: dload #24
    //   300: dmul
    //   301: aload #7
    //   303: invokevirtual m_20185_ : ()D
    //   306: aload #7
    //   308: invokevirtual m_20185_ : ()D
    //   311: aload #7
    //   313: invokevirtual m_20186_ : ()D
    //   316: aload #7
    //   318: invokevirtual m_20186_ : ()D
    //   321: invokestatic random : ()D
    //   324: dload #24
    //   326: dmul
    //   327: dadd
    //   328: dconst_0
    //   329: aload #7
    //   331: invokevirtual m_20189_ : ()D
    //   334: aload #7
    //   336: invokevirtual m_20189_ : ()D
    //   339: ldc 'cloud'
    //   341: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   344: aload_0
    //   345: dconst_1
    //   346: dload #24
    //   348: dmul
    //   349: ldc2_w 90.0
    //   352: dconst_0
    //   353: dload #24
    //   355: dmul
    //   356: ldc2_w 4.0
    //   359: dload #24
    //   361: dmul
    //   362: dconst_1
    //   363: dload #24
    //   365: dmul
    //   366: aload #7
    //   368: invokevirtual m_20185_ : ()D
    //   371: aload #7
    //   373: invokevirtual m_20185_ : ()D
    //   376: aload #7
    //   378: invokevirtual m_20186_ : ()D
    //   381: aload #7
    //   383: invokevirtual m_20186_ : ()D
    //   386: invokestatic random : ()D
    //   389: dload #24
    //   391: dmul
    //   392: dadd
    //   393: dconst_0
    //   394: aload #7
    //   396: invokevirtual m_20189_ : ()D
    //   399: aload #7
    //   401: invokevirtual m_20189_ : ()D
    //   404: ldc 'cloud'
    //   406: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   409: aload #7
    //   411: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   414: ldc 'cnt1'
    //   416: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   419: dconst_1
    //   420: dcmpl
    //   421: ifne -> 523
    //   424: aload_0
    //   425: instanceof net/minecraft/world/level/Level
    //   428: ifeq -> 523
    //   431: aload_0
    //   432: checkcast net/minecraft/world/level/Level
    //   435: astore #26
    //   437: aload #26
    //   439: invokevirtual m_5776_ : ()Z
    //   442: ifne -> 487
    //   445: aload #26
    //   447: aconst_null
    //   448: dload_1
    //   449: dload_3
    //   450: dload #5
    //   452: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   455: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   458: new net/minecraft/resources/ResourceLocation
    //   461: dup
    //   462: ldc 'entity.wither.shoot'
    //   464: invokespecial <init> : (Ljava/lang/String;)V
    //   467: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   472: checkcast net/minecraft/sounds/SoundEvent
    //   475: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   478: fconst_2
    //   479: ldc 0.9
    //   481: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   484: goto -> 523
    //   487: aload #26
    //   489: dload_1
    //   490: dload_3
    //   491: dload #5
    //   493: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   496: new net/minecraft/resources/ResourceLocation
    //   499: dup
    //   500: ldc 'entity.wither.shoot'
    //   502: invokespecial <init> : (Ljava/lang/String;)V
    //   505: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   510: checkcast net/minecraft/sounds/SoundEvent
    //   513: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   516: fconst_2
    //   517: ldc 0.9
    //   519: iconst_0
    //   520: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   523: aload #7
    //   525: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   528: ldc 'cnt6'
    //   530: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   533: ldc2_w 5.0
    //   536: dcmpl
    //   537: iflt -> 550
    //   540: aload_0
    //   541: aload #7
    //   543: dconst_1
    //   544: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   547: goto -> 557
    //   550: aload_0
    //   551: aload #7
    //   553: dconst_0
    //   554: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   557: aload #7
    //   559: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   562: ldc 'cnt1'
    //   564: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   567: ldc2_w 8.0
    //   570: dcmpl
    //   571: iflt -> 960
    //   574: aload #7
    //   576: instanceof net/minecraft/world/entity/Mob
    //   579: ifeq -> 597
    //   582: aload #7
    //   584: checkcast net/minecraft/world/entity/Mob
    //   587: astore #26
    //   589: aload #26
    //   591: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   594: goto -> 598
    //   597: aconst_null
    //   598: instanceof net/minecraft/world/entity/LivingEntity
    //   601: ifeq -> 812
    //   604: aload #7
    //   606: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   609: ldc 'PRESS_Z'
    //   611: iconst_0
    //   612: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   615: aload #7
    //   617: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   620: ldc2_w 8.0
    //   623: dcmpl
    //   624: ifle -> 784
    //   627: aload #7
    //   629: instanceof net/minecraft/world/entity/Mob
    //   632: ifeq -> 650
    //   635: aload #7
    //   637: checkcast net/minecraft/world/entity/Mob
    //   640: astore #27
    //   642: aload #27
    //   644: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   647: goto -> 651
    //   650: aconst_null
    //   651: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   654: ldc 'skill'
    //   656: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   659: dconst_0
    //   660: dcmpl
    //   661: ifeq -> 773
    //   664: aload #7
    //   666: instanceof net/minecraft/world/entity/Mob
    //   669: ifeq -> 687
    //   672: aload #7
    //   674: checkcast net/minecraft/world/entity/Mob
    //   677: astore #28
    //   679: aload #28
    //   681: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   684: goto -> 688
    //   687: aconst_null
    //   688: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   691: ldc 'skill'
    //   693: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   696: dconst_0
    //   697: dcmpl
    //   698: ifeq -> 736
    //   701: aload #7
    //   703: instanceof net/minecraft/world/entity/Mob
    //   706: ifeq -> 724
    //   709: aload #7
    //   711: checkcast net/minecraft/world/entity/Mob
    //   714: astore #29
    //   716: aload #29
    //   718: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   721: goto -> 725
    //   724: aconst_null
    //   725: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   728: ldc 'attack'
    //   730: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   733: ifne -> 773
    //   736: aload #7
    //   738: instanceof net/minecraft/world/entity/Mob
    //   741: ifeq -> 759
    //   744: aload #7
    //   746: checkcast net/minecraft/world/entity/Mob
    //   749: astore #30
    //   751: aload #30
    //   753: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   756: goto -> 760
    //   759: aconst_null
    //   760: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   763: ldc 'Damage'
    //   765: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   768: dconst_0
    //   769: dcmpl
    //   770: ifne -> 784
    //   773: aload #7
    //   775: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   778: ldc 'PRESS_Z'
    //   780: iconst_1
    //   781: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   784: aload #7
    //   786: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   789: ldc 'cnt6'
    //   791: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   794: ldc2_w 5.0
    //   797: dcmpl
    //   798: iflt -> 812
    //   801: aload #7
    //   803: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   806: ldc 'PRESS_Z'
    //   808: iconst_0
    //   809: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   812: aload #7
    //   814: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   817: ldc 'PRESS_Z'
    //   819: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   822: ifeq -> 960
    //   825: aload #7
    //   827: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   830: ldc 'cnt1'
    //   832: aload #7
    //   834: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   837: ldc 'cnt1'
    //   839: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   842: ldc2_w 8.0
    //   845: invokestatic min : (DD)D
    //   848: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   851: aload #7
    //   853: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   856: ldc 'cnt6'
    //   858: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   861: ldc2_w 5.0
    //   864: dcmpg
    //   865: ifge -> 960
    //   868: aload #7
    //   870: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   873: ldc 'cnt6'
    //   875: aload #7
    //   877: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   880: ldc 'cnt6'
    //   882: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   885: ldc2_w 0.1
    //   888: dadd
    //   889: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   892: aload #7
    //   894: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   897: ldc 'cnt6'
    //   899: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   902: ldc2_w 5.0
    //   905: dcmpl
    //   906: iflt -> 960
    //   909: aload #7
    //   911: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   914: ldc 'cnt6'
    //   916: ldc2_w 5.0
    //   919: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   922: aload_0
    //   923: instanceof net/minecraft/world/level/Level
    //   926: ifeq -> 960
    //   929: aload_0
    //   930: checkcast net/minecraft/world/level/Level
    //   933: astore #26
    //   935: aload #26
    //   937: invokevirtual m_5776_ : ()Z
    //   940: ifne -> 960
    //   943: aload #26
    //   945: aconst_null
    //   946: dload #16
    //   948: dload #18
    //   950: dload #20
    //   952: fconst_0
    //   953: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   956: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   959: pop
    //   960: aload #7
    //   962: instanceof net/minecraft/world/entity/Mob
    //   965: ifeq -> 983
    //   968: aload #7
    //   970: checkcast net/minecraft/world/entity/Mob
    //   973: astore #26
    //   975: aload #26
    //   977: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   980: goto -> 984
    //   983: aconst_null
    //   984: instanceof net/minecraft/world/entity/LivingEntity
    //   987: ifeq -> 2589
    //   990: aload #7
    //   992: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   995: ldc 'cnt1'
    //   997: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1000: ldc2_w 5.0
    //   1003: dcmpg
    //   1004: iflt -> 1041
    //   1007: aload #7
    //   1009: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1012: ldc 'cnt1'
    //   1014: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1017: ldc2_w 5.0
    //   1020: dcmpl
    //   1021: iflt -> 2589
    //   1024: aload #7
    //   1026: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1029: ldc 'cnt6'
    //   1031: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1034: ldc2_w 4.0
    //   1037: dcmpg
    //   1038: ifge -> 2589
    //   1041: aload #7
    //   1043: instanceof net/minecraft/world/entity/Mob
    //   1046: ifeq -> 1064
    //   1049: aload #7
    //   1051: checkcast net/minecraft/world/entity/Mob
    //   1054: astore #27
    //   1056: aload #27
    //   1058: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1061: goto -> 1065
    //   1064: aconst_null
    //   1065: invokevirtual m_20185_ : ()D
    //   1068: dstore #16
    //   1070: aload #7
    //   1072: instanceof net/minecraft/world/entity/Mob
    //   1075: ifeq -> 1093
    //   1078: aload #7
    //   1080: checkcast net/minecraft/world/entity/Mob
    //   1083: astore #28
    //   1085: aload #28
    //   1087: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1090: goto -> 1094
    //   1093: aconst_null
    //   1094: invokevirtual m_20186_ : ()D
    //   1097: aload #7
    //   1099: instanceof net/minecraft/world/entity/Mob
    //   1102: ifeq -> 1120
    //   1105: aload #7
    //   1107: checkcast net/minecraft/world/entity/Mob
    //   1110: astore #27
    //   1112: aload #27
    //   1114: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1117: goto -> 1121
    //   1120: aconst_null
    //   1121: invokevirtual m_20206_ : ()F
    //   1124: f2d
    //   1125: ldc2_w 0.5
    //   1128: dmul
    //   1129: dadd
    //   1130: dstore #18
    //   1132: aload #7
    //   1134: instanceof net/minecraft/world/entity/Mob
    //   1137: ifeq -> 1155
    //   1140: aload #7
    //   1142: checkcast net/minecraft/world/entity/Mob
    //   1145: astore #27
    //   1147: aload #27
    //   1149: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1152: goto -> 1156
    //   1155: aconst_null
    //   1156: invokevirtual m_20189_ : ()D
    //   1159: dstore #20
    //   1161: dload #16
    //   1163: dload #18
    //   1165: dload #20
    //   1167: aload #7
    //   1169: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1172: aload #7
    //   1174: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1177: ldc 'yaw'
    //   1179: aload #7
    //   1181: invokevirtual m_146908_ : ()F
    //   1184: f2d
    //   1185: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1188: aload #7
    //   1190: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1193: ldc 'pitch'
    //   1195: aload #7
    //   1197: invokevirtual m_146909_ : ()F
    //   1200: f2d
    //   1201: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1204: goto -> 2589
    //   1207: aload #7
    //   1209: instanceof net/minecraft/world/entity/Mob
    //   1212: ifeq -> 1230
    //   1215: aload #7
    //   1217: checkcast net/minecraft/world/entity/Mob
    //   1220: astore #26
    //   1222: aload #26
    //   1224: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1227: goto -> 1231
    //   1230: aconst_null
    //   1231: instanceof net/minecraft/world/entity/LivingEntity
    //   1234: ifeq -> 1348
    //   1237: aload #7
    //   1239: astore #27
    //   1241: aload #27
    //   1243: aload #7
    //   1245: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1248: ldc 'yaw'
    //   1250: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1253: d2f
    //   1254: invokevirtual m_146922_ : (F)V
    //   1257: aload #27
    //   1259: aload #7
    //   1261: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1264: ldc 'pitch'
    //   1266: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1269: d2f
    //   1270: invokevirtual m_146926_ : (F)V
    //   1273: aload #27
    //   1275: aload #27
    //   1277: invokevirtual m_146908_ : ()F
    //   1280: invokevirtual m_5618_ : (F)V
    //   1283: aload #27
    //   1285: aload #27
    //   1287: invokevirtual m_146908_ : ()F
    //   1290: invokevirtual m_5616_ : (F)V
    //   1293: aload #27
    //   1295: aload #27
    //   1297: invokevirtual m_146908_ : ()F
    //   1300: putfield f_19859_ : F
    //   1303: aload #27
    //   1305: aload #27
    //   1307: invokevirtual m_146909_ : ()F
    //   1310: putfield f_19860_ : F
    //   1313: aload #27
    //   1315: instanceof net/minecraft/world/entity/LivingEntity
    //   1318: ifeq -> 1348
    //   1321: aload #27
    //   1323: checkcast net/minecraft/world/entity/LivingEntity
    //   1326: astore #28
    //   1328: aload #28
    //   1330: aload #28
    //   1332: invokevirtual m_146908_ : ()F
    //   1335: putfield f_20884_ : F
    //   1338: aload #28
    //   1340: aload #28
    //   1342: invokevirtual m_146908_ : ()F
    //   1345: putfield f_20886_ : F
    //   1348: aload #7
    //   1350: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1353: ldc_w 'cnt3'
    //   1356: aload #7
    //   1358: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1361: ldc_w 'cnt3'
    //   1364: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1367: dconst_1
    //   1368: dadd
    //   1369: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1372: aload #7
    //   1374: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1377: ldc_w 'cnt4'
    //   1380: aload #7
    //   1382: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1385: ldc_w 'cnt4'
    //   1388: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1391: dconst_1
    //   1392: dadd
    //   1393: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1396: aload #7
    //   1398: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1401: ldc_w 'cnt3'
    //   1404: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1407: dconst_1
    //   1408: dcmpl
    //   1409: ifne -> 1563
    //   1412: aload #7
    //   1414: instanceof net/minecraft/world/entity/LivingEntity
    //   1417: ifeq -> 1467
    //   1420: aload #7
    //   1422: checkcast net/minecraft/world/entity/LivingEntity
    //   1425: astore #26
    //   1427: aload #26
    //   1429: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1432: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1435: invokevirtual get : ()Ljava/lang/Object;
    //   1438: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1441: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1444: ifeq -> 1467
    //   1447: aload #26
    //   1449: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1452: invokevirtual get : ()Ljava/lang/Object;
    //   1455: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1458: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1461: ldc2_w -6.0
    //   1464: invokevirtual m_22100_ : (D)V
    //   1467: aload_0
    //   1468: aload #7
    //   1470: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1473: aload #7
    //   1475: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   1478: instanceof net/mcreator/jujutsucraft/entity/EntityBroomEntity
    //   1481: ifeq -> 1539
    //   1484: aload #7
    //   1486: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   1489: instanceof net/mcreator/jujutsucraft/entity/EntityBroomEntity
    //   1492: ifeq -> 1505
    //   1495: aload #7
    //   1497: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   1500: ldc 'attack'
    //   1502: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   1505: aload #7
    //   1507: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   1510: astore #27
    //   1512: aload #27
    //   1514: instanceof net/minecraft/world/entity/LivingEntity
    //   1517: ifeq -> 1536
    //   1520: aload #27
    //   1522: checkcast net/minecraft/world/entity/LivingEntity
    //   1525: astore #26
    //   1527: aload #26
    //   1529: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1532: iconst_1
    //   1533: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1536: goto -> 1563
    //   1539: aload #7
    //   1541: instanceof net/minecraft/world/entity/LivingEntity
    //   1544: ifeq -> 1563
    //   1547: aload #7
    //   1549: checkcast net/minecraft/world/entity/LivingEntity
    //   1552: astore #26
    //   1554: aload #26
    //   1556: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1559: iconst_1
    //   1560: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1563: aload #7
    //   1565: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1568: ldc_w 'cnt3'
    //   1571: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1574: dconst_1
    //   1575: dcmpl
    //   1576: ifne -> 2560
    //   1579: aload #7
    //   1581: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1584: ldc 'cnt6'
    //   1586: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1589: dstore #8
    //   1591: aload_0
    //   1592: instanceof net/minecraft/server/level/ServerLevel
    //   1595: ifeq -> 1657
    //   1598: aload_0
    //   1599: checkcast net/minecraft/server/level/ServerLevel
    //   1602: astore #26
    //   1604: aload #26
    //   1606: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1609: dload #16
    //   1611: dload #18
    //   1613: dload #20
    //   1615: dload #8
    //   1617: ldc2_w 5.0
    //   1620: dmul
    //   1621: d2i
    //   1622: ldc2_w 0.1
    //   1625: dload #8
    //   1627: ldc2_w 0.2
    //   1630: dmul
    //   1631: dadd
    //   1632: ldc2_w 0.1
    //   1635: dload #8
    //   1637: ldc2_w 0.2
    //   1640: dmul
    //   1641: dadd
    //   1642: ldc2_w 0.1
    //   1645: dload #8
    //   1647: ldc2_w 0.2
    //   1650: dmul
    //   1651: dadd
    //   1652: dconst_1
    //   1653: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1656: pop
    //   1657: aload_0
    //   1658: instanceof net/minecraft/world/level/Level
    //   1661: ifeq -> 1762
    //   1664: aload_0
    //   1665: checkcast net/minecraft/world/level/Level
    //   1668: astore #26
    //   1670: aload #26
    //   1672: invokevirtual m_5776_ : ()Z
    //   1675: ifne -> 1723
    //   1678: aload #26
    //   1680: aconst_null
    //   1681: dload_1
    //   1682: dload_3
    //   1683: dload #5
    //   1685: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1688: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1691: new net/minecraft/resources/ResourceLocation
    //   1694: dup
    //   1695: ldc 'entity.wither.shoot'
    //   1697: invokespecial <init> : (Ljava/lang/String;)V
    //   1700: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1705: checkcast net/minecraft/sounds/SoundEvent
    //   1708: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1711: ldc_w 1.2
    //   1714: ldc_w 1.2
    //   1717: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1720: goto -> 1762
    //   1723: aload #26
    //   1725: dload_1
    //   1726: dload_3
    //   1727: dload #5
    //   1729: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1732: new net/minecraft/resources/ResourceLocation
    //   1735: dup
    //   1736: ldc 'entity.wither.shoot'
    //   1738: invokespecial <init> : (Ljava/lang/String;)V
    //   1741: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1746: checkcast net/minecraft/sounds/SoundEvent
    //   1749: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1752: ldc_w 1.2
    //   1755: ldc_w 1.2
    //   1758: iconst_0
    //   1759: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1762: aload_0
    //   1763: instanceof net/minecraft/world/level/Level
    //   1766: ifeq -> 1869
    //   1769: aload_0
    //   1770: checkcast net/minecraft/world/level/Level
    //   1773: astore #26
    //   1775: aload #26
    //   1777: invokevirtual m_5776_ : ()Z
    //   1780: ifne -> 1829
    //   1783: aload #26
    //   1785: aconst_null
    //   1786: dload_1
    //   1787: dload_3
    //   1788: dload #5
    //   1790: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1793: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1796: new net/minecraft/resources/ResourceLocation
    //   1799: dup
    //   1800: ldc_w 'entity.player.attack.sweep'
    //   1803: invokespecial <init> : (Ljava/lang/String;)V
    //   1806: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1811: checkcast net/minecraft/sounds/SoundEvent
    //   1814: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1817: ldc_w 1.2
    //   1820: ldc_w 1.2
    //   1823: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1826: goto -> 1869
    //   1829: aload #26
    //   1831: dload_1
    //   1832: dload_3
    //   1833: dload #5
    //   1835: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1838: new net/minecraft/resources/ResourceLocation
    //   1841: dup
    //   1842: ldc_w 'entity.player.attack.sweep'
    //   1845: invokespecial <init> : (Ljava/lang/String;)V
    //   1848: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1853: checkcast net/minecraft/sounds/SoundEvent
    //   1856: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1859: ldc_w 1.2
    //   1862: ldc_w 1.2
    //   1865: iconst_0
    //   1866: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1869: bipush #20
    //   1871: aload #7
    //   1873: instanceof net/minecraft/world/entity/LivingEntity
    //   1876: ifeq -> 1911
    //   1879: aload #7
    //   1881: checkcast net/minecraft/world/entity/LivingEntity
    //   1884: astore #26
    //   1886: aload #26
    //   1888: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1891: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1894: ifeq -> 1911
    //   1897: aload #26
    //   1899: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1902: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1905: invokevirtual m_19564_ : ()I
    //   1908: goto -> 1912
    //   1911: iconst_0
    //   1912: iconst_5
    //   1913: imul
    //   1914: iadd
    //   1915: i2d
    //   1916: dstore #14
    //   1918: aload_0
    //   1919: instanceof net/minecraft/server/level/ServerLevel
    //   1922: ifeq -> 2490
    //   1925: aload_0
    //   1926: checkcast net/minecraft/server/level/ServerLevel
    //   1929: astore #26
    //   1931: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_SLASH : Lnet/minecraftforge/registries/RegistryObject;
    //   1934: invokevirtual get : ()Ljava/lang/Object;
    //   1937: checkcast net/minecraft/world/entity/EntityType
    //   1940: aload #26
    //   1942: aconst_null
    //   1943: aconst_null
    //   1944: dload #16
    //   1946: dload #18
    //   1948: dload #20
    //   1950: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1953: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1956: iconst_0
    //   1957: iconst_0
    //   1958: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1961: astore #27
    //   1963: aload #27
    //   1965: ifnull -> 2490
    //   1968: aload #27
    //   1970: aload_0
    //   1971: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1976: invokeinterface m_188501_ : ()F
    //   1981: ldc_w 360.0
    //   1984: fmul
    //   1985: invokevirtual m_146922_ : (F)V
    //   1988: aload #7
    //   1990: aload #27
    //   1992: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1995: aload #27
    //   1997: astore #28
    //   1999: aload #28
    //   2001: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2004: invokevirtual m_5776_ : ()Z
    //   2007: ifne -> 2102
    //   2010: aload #28
    //   2012: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2015: ifnull -> 2102
    //   2018: aload #28
    //   2020: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2023: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2026: new net/minecraft/commands/CommandSourceStack
    //   2029: dup
    //   2030: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2033: aload #28
    //   2035: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2038: aload #28
    //   2040: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2043: aload #28
    //   2045: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2048: instanceof net/minecraft/server/level/ServerLevel
    //   2051: ifeq -> 2065
    //   2054: aload #28
    //   2056: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2059: checkcast net/minecraft/server/level/ServerLevel
    //   2062: goto -> 2066
    //   2065: aconst_null
    //   2066: iconst_4
    //   2067: aload #28
    //   2069: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2072: invokeinterface getString : ()Ljava/lang/String;
    //   2077: aload #28
    //   2079: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2082: aload #28
    //   2084: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2087: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2090: aload #28
    //   2092: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2095: ldc_w 'data merge entity @s {NoAI:1b}'
    //   2098: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2101: pop
    //   2102: aload #27
    //   2104: astore #28
    //   2106: aload #28
    //   2108: aload #7
    //   2110: invokevirtual m_146908_ : ()F
    //   2113: invokevirtual m_146922_ : (F)V
    //   2116: aload #28
    //   2118: aload #7
    //   2120: invokevirtual m_146909_ : ()F
    //   2123: invokevirtual m_146926_ : (F)V
    //   2126: aload #28
    //   2128: aload #28
    //   2130: invokevirtual m_146908_ : ()F
    //   2133: invokevirtual m_5618_ : (F)V
    //   2136: aload #28
    //   2138: aload #28
    //   2140: invokevirtual m_146908_ : ()F
    //   2143: invokevirtual m_5616_ : (F)V
    //   2146: aload #28
    //   2148: aload #28
    //   2150: invokevirtual m_146908_ : ()F
    //   2153: putfield f_19859_ : F
    //   2156: aload #28
    //   2158: aload #28
    //   2160: invokevirtual m_146909_ : ()F
    //   2163: putfield f_19860_ : F
    //   2166: aload #28
    //   2168: instanceof net/minecraft/world/entity/LivingEntity
    //   2171: ifeq -> 2201
    //   2174: aload #28
    //   2176: checkcast net/minecraft/world/entity/LivingEntity
    //   2179: astore #29
    //   2181: aload #29
    //   2183: aload #29
    //   2185: invokevirtual m_146908_ : ()F
    //   2188: putfield f_20884_ : F
    //   2191: aload #29
    //   2193: aload #29
    //   2195: invokevirtual m_146908_ : ()F
    //   2198: putfield f_20886_ : F
    //   2201: aload #27
    //   2203: instanceof net/minecraft/world/entity/LivingEntity
    //   2206: ifeq -> 2243
    //   2209: aload #27
    //   2211: checkcast net/minecraft/world/entity/LivingEntity
    //   2214: astore #28
    //   2216: aload #28
    //   2218: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2221: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2224: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2227: ifeq -> 2243
    //   2230: aload #28
    //   2232: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2235: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2238: dload #14
    //   2240: invokevirtual m_22100_ : (D)V
    //   2243: aload #27
    //   2245: instanceof net/minecraft/world/entity/LivingEntity
    //   2248: ifeq -> 2266
    //   2251: aload #27
    //   2253: checkcast net/minecraft/world/entity/LivingEntity
    //   2256: astore #28
    //   2258: aload #28
    //   2260: dload #14
    //   2262: d2f
    //   2263: invokevirtual m_21153_ : (F)V
    //   2266: aload #27
    //   2268: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2271: ldc 'cnt6'
    //   2273: aload #7
    //   2275: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2278: ldc 'cnt6'
    //   2280: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2283: dconst_1
    //   2284: dadd
    //   2285: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2288: aload #27
    //   2290: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2293: ldc_w 'x_power'
    //   2296: aload #7
    //   2298: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2301: getfield f_82479_ : D
    //   2304: ldc2_w 6.0
    //   2307: dmul
    //   2308: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2311: aload #27
    //   2313: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2316: ldc_w 'y_power'
    //   2319: aload #7
    //   2321: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2324: getfield f_82480_ : D
    //   2327: ldc2_w 6.0
    //   2330: dmul
    //   2331: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2334: aload #27
    //   2336: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2339: ldc_w 'z_power'
    //   2342: aload #7
    //   2344: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2347: getfield f_82481_ : D
    //   2350: ldc2_w 6.0
    //   2353: dmul
    //   2354: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2357: aload #27
    //   2359: new net/minecraft/world/phys/Vec3
    //   2362: dup
    //   2363: aload #7
    //   2365: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2368: getfield f_82479_ : D
    //   2371: ldc2_w 6.0
    //   2374: dmul
    //   2375: aload #7
    //   2377: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2380: getfield f_82480_ : D
    //   2383: ldc2_w 6.0
    //   2386: dmul
    //   2387: aload #7
    //   2389: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2392: getfield f_82481_ : D
    //   2395: ldc2_w 6.0
    //   2398: dmul
    //   2399: invokespecial <init> : (DDD)V
    //   2402: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2405: aload #27
    //   2407: instanceof net/minecraft/world/entity/LivingEntity
    //   2410: ifeq -> 2466
    //   2413: aload #27
    //   2415: checkcast net/minecraft/world/entity/LivingEntity
    //   2418: astore #28
    //   2420: aload #28
    //   2422: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2425: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2428: invokevirtual get : ()Ljava/lang/Object;
    //   2431: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2434: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2437: ifeq -> 2466
    //   2440: aload #28
    //   2442: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2445: invokevirtual get : ()Ljava/lang/Object;
    //   2448: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2451: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2454: ldc2_w 2.0
    //   2457: dload #10
    //   2459: dmul
    //   2460: dload #24
    //   2462: dmul
    //   2463: invokevirtual m_22100_ : (D)V
    //   2466: aload #27
    //   2468: instanceof net/mcreator/jujutsucraft/entity/EntitySlashEntity
    //   2471: ifeq -> 2482
    //   2474: aload #27
    //   2476: ldc_w 'vertical1'
    //   2479: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   2482: aload #26
    //   2484: aload #27
    //   2486: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2489: pop
    //   2490: aload #7
    //   2492: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2495: ldc 'Damage'
    //   2497: ldc2_w 9.0
    //   2500: dconst_1
    //   2501: aload #7
    //   2503: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2506: ldc 'cnt6'
    //   2508: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2511: ldc2_w 0.1
    //   2514: dmul
    //   2515: dadd
    //   2516: dmul
    //   2517: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2520: aload #7
    //   2522: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2525: ldc_w 'Range'
    //   2528: ldc2_w 6.0
    //   2531: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2534: aload #7
    //   2536: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2539: ldc_w 'knockback'
    //   2542: ldc2_w 2.0
    //   2545: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2548: aload_0
    //   2549: dload #16
    //   2551: dload #18
    //   2553: dload #20
    //   2555: aload #7
    //   2557: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2560: aload #7
    //   2562: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2565: ldc_w 'cnt3'
    //   2568: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2571: ldc2_w 5.0
    //   2574: dcmpl
    //   2575: ifle -> 2589
    //   2578: aload #7
    //   2580: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2583: ldc 'skill'
    //   2585: dconst_0
    //   2586: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2589: return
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
    //   #44	-> 55
    //   #45	-> 69
    //   #46	-> 80
    //   #47	-> 108
    //   #48	-> 145
    //   #49	-> 173
    //   #50	-> 191
    //   #51	-> 198
    //   #52	-> 215
    //   #53	-> 241
    //   #54	-> 277
    //   #55	-> 344
    //   #56	-> 409
    //   #57	-> 424
    //   #58	-> 437
    //   #59	-> 445
    //   #61	-> 487
    //   #65	-> 523
    //   #66	-> 540
    //   #68	-> 550
    //   #70	-> 557
    //   #71	-> 574
    //   #72	-> 604
    //   #73	-> 615
    //   #74	-> 627
    //   #75	-> 664
    //   #76	-> 701
    //   #77	-> 736
    //   #78	-> 773
    //   #81	-> 784
    //   #82	-> 801
    //   #85	-> 812
    //   #86	-> 825
    //   #87	-> 851
    //   #88	-> 868
    //   #89	-> 892
    //   #90	-> 909
    //   #91	-> 922
    //   #92	-> 943
    //   #97	-> 960
    //   #98	-> 990
    //   #99	-> 1041
    //   #100	-> 1070
    //   #101	-> 1132
    //   #102	-> 1161
    //   #103	-> 1172
    //   #104	-> 1188
    //   #108	-> 1207
    //   #110	-> 1237
    //   #111	-> 1241
    //   #112	-> 1257
    //   #113	-> 1273
    //   #114	-> 1283
    //   #115	-> 1293
    //   #116	-> 1303
    //   #117	-> 1313
    //   #118	-> 1328
    //   #119	-> 1338
    //   #123	-> 1348
    //   #124	-> 1372
    //   #125	-> 1396
    //   #126	-> 1412
    //   #127	-> 1447
    //   #128	-> 1467
    //   #129	-> 1473
    //   #130	-> 1484
    //   #131	-> 1495
    //   #133	-> 1505
    //   #134	-> 1527
    //   #136	-> 1539
    //   #137	-> 1554
    //   #140	-> 1563
    //   #141	-> 1579
    //   #142	-> 1591
    //   #143	-> 1604
    //   #144	-> 1657
    //   #145	-> 1670
    //   #146	-> 1678
    //   #148	-> 1723
    //   #151	-> 1762
    //   #152	-> 1775
    //   #153	-> 1783
    //   #155	-> 1829
    //   #158	-> 1869
    //   #159	-> 1918
    //   #160	-> 1931
    //   #161	-> 1963
    //   #162	-> 1968
    //   #163	-> 1988
    //   #165	-> 1995
    //   #166	-> 1999
    //   #167	-> 2018
    //   #168	-> 2069
    //   #167	-> 2098
    //   #172	-> 2102
    //   #173	-> 2106
    //   #174	-> 2116
    //   #175	-> 2126
    //   #176	-> 2136
    //   #177	-> 2146
    //   #178	-> 2156
    //   #179	-> 2166
    //   #180	-> 2181
    //   #181	-> 2191
    //   #184	-> 2201
    //   #185	-> 2230
    //   #186	-> 2243
    //   #187	-> 2258
    //   #188	-> 2266
    //   #189	-> 2288
    //   #190	-> 2311
    //   #191	-> 2334
    //   #192	-> 2357
    //   #193	-> 2405
    //   #194	-> 2440
    //   #195	-> 2466
    //   #196	-> 2474
    //   #198	-> 2482
    //   #201	-> 2490
    //   #202	-> 2520
    //   #203	-> 2534
    //   #204	-> 2548
    //   #206	-> 2560
    //   #207	-> 2578
    //   #210	-> 2589
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   230	47	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   437	86	26	_level	Lnet/minecraft/world/level/Level;
    //   589	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   642	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   679	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   716	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   751	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   935	25	26	_level	Lnet/minecraft/world/level/Level;
    //   975	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1056	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1085	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1112	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1147	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1222	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1328	20	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1241	107	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   1427	40	26	_livingEntity81	Lnet/minecraft/world/entity/LivingEntity;
    //   1527	9	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1554	9	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1604	53	26	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1670	92	26	_level	Lnet/minecraft/world/level/Level;
    //   1775	94	26	_level	Lnet/minecraft/world/level/Level;
    //   1886	25	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1999	103	28	_ent	Lnet/minecraft/world/entity/Entity;
    //   2181	20	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2106	95	28	_ent	Lnet/minecraft/world/entity/Entity;
    //   2216	27	28	_livingEntity103	Lnet/minecraft/world/entity/LivingEntity;
    //   2258	8	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2420	46	28	_livingEntity124	Lnet/minecraft/world/entity/LivingEntity;
    //   1963	527	27	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1931	559	26	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	2590	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2590	1	x	D
    //   0	2590	3	y	D
    //   0	2590	5	z	D
    //   0	2590	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2581	8	damage	D
    //   12	2578	10	CNT6	D
    //   15	2575	12	picth	D
    //   18	2572	14	HP	D
    //   21	2569	16	x_pos	D
    //   24	2566	18	y_pos	D
    //   27	2563	20	z_pos	D
    //   30	2560	22	yaw	D
    //   33	2557	24	range	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WindScytheProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */