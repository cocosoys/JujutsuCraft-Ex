package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AttackStrongMahitoProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: ldc ''
    //   14: astore #10
    //   16: ldc ''
    //   18: astore #11
    //   20: ldc ''
    //   22: astore #12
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
    //   51: dconst_0
    //   52: dstore #31
    //   54: dconst_0
    //   55: dstore #33
    //   57: dconst_0
    //   58: dstore #35
    //   60: dconst_0
    //   61: dstore #37
    //   63: dconst_0
    //   64: dstore #39
    //   66: dconst_0
    //   67: dstore #41
    //   69: dconst_0
    //   70: dstore #43
    //   72: dconst_0
    //   73: dstore #45
    //   75: dconst_0
    //   76: dstore #47
    //   78: dconst_0
    //   79: dstore #49
    //   81: dconst_0
    //   82: dstore #51
    //   84: dconst_0
    //   85: dstore #53
    //   87: dconst_0
    //   88: dstore #55
    //   90: dconst_0
    //   91: dstore #57
    //   93: aload #7
    //   95: instanceof net/minecraft/world/entity/player/Player
    //   98: istore #9
    //   100: dconst_1
    //   101: aload #7
    //   103: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   106: ldc 'cnt6'
    //   108: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   111: ldc2_w 0.2
    //   114: dmul
    //   115: dadd
    //   116: dstore #33
    //   118: aload #7
    //   120: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   123: ldc 'cnt1'
    //   125: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   128: ldc2_w 7.0
    //   131: dcmpg
    //   132: ifgt -> 704
    //   135: aload #7
    //   137: instanceof net/minecraft/world/entity/LivingEntity
    //   140: ifeq -> 197
    //   143: aload #7
    //   145: checkcast net/minecraft/world/entity/LivingEntity
    //   148: astore #59
    //   150: aload #59
    //   152: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   155: invokevirtual m_5776_ : ()Z
    //   158: ifne -> 197
    //   161: aload #59
    //   163: new net/minecraft/world/effect/MobEffectInstance
    //   166: dup
    //   167: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   170: invokevirtual get : ()Ljava/lang/Object;
    //   173: checkcast net/minecraft/world/effect/MobEffect
    //   176: aload #7
    //   178: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   181: ldc 'COOLDOWN_TICKS'
    //   183: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   186: d2i
    //   187: iconst_0
    //   188: iconst_0
    //   189: iconst_0
    //   190: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   193: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   196: pop
    //   197: aload #7
    //   199: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   202: ldc 'cnt1'
    //   204: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   207: ldc2_w 6.0
    //   210: dcmpl
    //   211: iflt -> 704
    //   214: aload #7
    //   216: instanceof net/minecraft/world/entity/Mob
    //   219: ifeq -> 237
    //   222: aload #7
    //   224: checkcast net/minecraft/world/entity/Mob
    //   227: astore #59
    //   229: aload #59
    //   231: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   234: goto -> 238
    //   237: aconst_null
    //   238: instanceof net/minecraft/world/entity/LivingEntity
    //   241: ifeq -> 355
    //   244: aload #7
    //   246: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   249: ldc 'PRESS_Z'
    //   251: iconst_0
    //   252: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   255: aload_0
    //   256: aload #7
    //   258: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   261: dstore #25
    //   263: dload #25
    //   265: dconst_1
    //   266: dcmpl
    //   267: ifle -> 327
    //   270: dload #25
    //   272: ldc2_w 4.0
    //   275: dcmpg
    //   276: ifge -> 327
    //   279: aload #7
    //   281: instanceof net/minecraft/world/entity/Mob
    //   284: ifeq -> 302
    //   287: aload #7
    //   289: checkcast net/minecraft/world/entity/Mob
    //   292: astore #60
    //   294: aload #60
    //   296: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   299: goto -> 303
    //   302: aconst_null
    //   303: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   306: ldc 'skill'
    //   308: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   311: dconst_0
    //   312: dcmpl
    //   313: ifne -> 327
    //   316: aload #7
    //   318: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   321: ldc 'PRESS_Z'
    //   323: iconst_1
    //   324: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   327: aload #7
    //   329: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   332: ldc 'cnt6'
    //   334: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   337: ldc2_w 5.0
    //   340: dcmpl
    //   341: iflt -> 355
    //   344: aload #7
    //   346: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   349: ldc 'PRESS_Z'
    //   351: iconst_0
    //   352: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   355: aload #7
    //   357: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   360: ldc 'PRESS_Z'
    //   362: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   365: ifeq -> 397
    //   368: aload #7
    //   370: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   373: ldc 'cnt1'
    //   375: aload #7
    //   377: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   380: ldc 'cnt1'
    //   382: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   385: ldc2_w 6.0
    //   388: invokestatic min : (DD)D
    //   391: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   394: goto -> 463
    //   397: aload #7
    //   399: instanceof net/minecraft/world/entity/LivingEntity
    //   402: ifeq -> 463
    //   405: aload #7
    //   407: checkcast net/minecraft/world/entity/LivingEntity
    //   410: astore #59
    //   412: aload #59
    //   414: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   417: invokevirtual m_5776_ : ()Z
    //   420: ifne -> 463
    //   423: aload #59
    //   425: new net/minecraft/world/effect/MobEffectInstance
    //   428: dup
    //   429: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   432: invokevirtual get : ()Ljava/lang/Object;
    //   435: checkcast net/minecraft/world/effect/MobEffect
    //   438: aload #7
    //   440: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   443: ldc 'COOLDOWN_TICKS'
    //   445: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   448: ldc2_w 2.0
    //   451: dmul
    //   452: d2i
    //   453: iconst_0
    //   454: iconst_0
    //   455: iconst_0
    //   456: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   459: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   462: pop
    //   463: aload #7
    //   465: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   468: ldc 'cnt6'
    //   470: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   473: ldc2_w 5.0
    //   476: dcmpl
    //   477: ifle -> 548
    //   480: aload #7
    //   482: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   485: ldc 'cnt6'
    //   487: ldc2_w 5.0
    //   490: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   493: aload_0
    //   494: instanceof net/minecraft/world/level/Level
    //   497: ifeq -> 540
    //   500: aload_0
    //   501: checkcast net/minecraft/world/level/Level
    //   504: astore #59
    //   506: aload #59
    //   508: invokevirtual m_5776_ : ()Z
    //   511: ifne -> 540
    //   514: aload #59
    //   516: aconst_null
    //   517: dload_1
    //   518: dload_3
    //   519: aload #7
    //   521: invokevirtual m_20206_ : ()F
    //   524: f2d
    //   525: ldc2_w 0.5
    //   528: dmul
    //   529: dadd
    //   530: dload #5
    //   532: fconst_0
    //   533: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   536: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   539: pop
    //   540: ldc2_w 0.5
    //   543: dstore #27
    //   545: goto -> 651
    //   548: aload #7
    //   550: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   553: ldc 'cnt6'
    //   555: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   558: ldc2_w 5.0
    //   561: dcmpl
    //   562: ifne -> 573
    //   565: ldc2_w 0.2
    //   568: dstore #27
    //   570: goto -> 651
    //   573: aload #7
    //   575: ldc2_w -1.0
    //   578: invokestatic execute : (Lnet/minecraft/world/entity/Entity;D)V
    //   581: aload #7
    //   583: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   586: ldc 'cnt6'
    //   588: aload #7
    //   590: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   593: ldc 'cnt6'
    //   595: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   598: ldc2_w 0.125
    //   601: dadd
    //   602: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   605: aload #7
    //   607: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   610: ldc 'cnt6'
    //   612: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   615: ldc2_w 5.0
    //   618: dcmpl
    //   619: ifne -> 646
    //   622: aload #7
    //   624: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   627: ldc 'cnt6'
    //   629: aload #7
    //   631: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   634: ldc 'cnt6'
    //   636: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   639: ldc2_w 0.01
    //   642: dadd
    //   643: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   646: ldc2_w 0.1
    //   649: dstore #27
    //   651: aload #7
    //   653: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   656: ldc 'cnt1'
    //   658: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   661: ldc2_w 6.0
    //   664: dcmpl
    //   665: iflt -> 704
    //   668: aload #7
    //   670: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   673: ldc 'cnt6'
    //   675: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   678: ldc2_w 5.0
    //   681: dcmpl
    //   682: iflt -> 697
    //   685: aload_0
    //   686: aload #7
    //   688: ldc2_w 10.0
    //   691: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   694: goto -> 704
    //   697: aload_0
    //   698: aload #7
    //   700: dconst_0
    //   701: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   704: aload #7
    //   706: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   709: ldc 'cnt1'
    //   711: aload #7
    //   713: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   716: ldc 'cnt1'
    //   718: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   721: dconst_1
    //   722: dadd
    //   723: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   726: aload #7
    //   728: instanceof net/minecraft/world/entity/LivingEntity
    //   731: ifeq -> 766
    //   734: aload #7
    //   736: checkcast net/minecraft/world/entity/LivingEntity
    //   739: astore #59
    //   741: aload #59
    //   743: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   746: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   749: ifeq -> 766
    //   752: aload #59
    //   754: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   757: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   760: invokevirtual m_19564_ : ()I
    //   763: goto -> 767
    //   766: iconst_0
    //   767: bipush #50
    //   769: invokestatic min : (II)I
    //   772: i2d
    //   773: dload #33
    //   775: dmul
    //   776: dstore #27
    //   778: aload #7
    //   780: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   783: dconst_1
    //   784: dload #27
    //   786: ldc2_w 0.025
    //   789: dmul
    //   790: dadd
    //   791: dmul
    //   792: dstore #29
    //   794: aload #7
    //   796: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   799: ldc 'cnt1'
    //   801: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   804: ldc2_w 8.0
    //   807: dcmpg
    //   808: ifge -> 860
    //   811: aload #7
    //   813: instanceof net/minecraft/world/entity/LivingEntity
    //   816: ifeq -> 857
    //   819: aload #7
    //   821: checkcast net/minecraft/world/entity/LivingEntity
    //   824: astore #59
    //   826: aload #59
    //   828: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   831: invokevirtual m_5776_ : ()Z
    //   834: ifne -> 857
    //   837: aload #59
    //   839: new net/minecraft/world/effect/MobEffectInstance
    //   842: dup
    //   843: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   846: iconst_5
    //   847: iconst_4
    //   848: iconst_0
    //   849: iconst_0
    //   850: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   853: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   856: pop
    //   857: goto -> 2360
    //   860: aload #7
    //   862: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   865: ldc 'cnt2'
    //   867: aload #7
    //   869: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   872: ldc 'cnt2'
    //   874: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   877: dconst_1
    //   878: dadd
    //   879: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   882: aload #7
    //   884: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   887: ldc 'cnt2'
    //   889: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   892: dconst_1
    //   893: dcmpl
    //   894: ifne -> 1389
    //   897: aload #7
    //   899: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   902: ldc 'cnt5'
    //   904: aload #7
    //   906: invokevirtual m_146908_ : ()F
    //   909: ldc 15.0
    //   911: fadd
    //   912: f2d
    //   913: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   916: aload_0
    //   917: instanceof net/minecraft/world/level/Level
    //   920: ifeq -> 1015
    //   923: aload_0
    //   924: checkcast net/minecraft/world/level/Level
    //   927: astore #59
    //   929: aload #59
    //   931: invokevirtual m_5776_ : ()Z
    //   934: ifne -> 979
    //   937: aload #59
    //   939: aconst_null
    //   940: dload_1
    //   941: dload_3
    //   942: dload #5
    //   944: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   947: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   950: new net/minecraft/resources/ResourceLocation
    //   953: dup
    //   954: ldc 'entity.player.attack.sweep'
    //   956: invokespecial <init> : (Ljava/lang/String;)V
    //   959: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   964: checkcast net/minecraft/sounds/SoundEvent
    //   967: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   970: fconst_2
    //   971: ldc 0.5
    //   973: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   976: goto -> 1015
    //   979: aload #59
    //   981: dload_1
    //   982: dload_3
    //   983: dload #5
    //   985: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   988: new net/minecraft/resources/ResourceLocation
    //   991: dup
    //   992: ldc 'entity.player.attack.sweep'
    //   994: invokespecial <init> : (Ljava/lang/String;)V
    //   997: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1002: checkcast net/minecraft/sounds/SoundEvent
    //   1005: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1008: fconst_2
    //   1009: ldc 0.5
    //   1011: iconst_0
    //   1012: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1015: aload_0
    //   1016: instanceof net/minecraft/world/level/Level
    //   1019: ifeq -> 1114
    //   1022: aload_0
    //   1023: checkcast net/minecraft/world/level/Level
    //   1026: astore #59
    //   1028: aload #59
    //   1030: invokevirtual m_5776_ : ()Z
    //   1033: ifne -> 1078
    //   1036: aload #59
    //   1038: aconst_null
    //   1039: dload_1
    //   1040: dload_3
    //   1041: dload #5
    //   1043: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1046: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1049: new net/minecraft/resources/ResourceLocation
    //   1052: dup
    //   1053: ldc 'entity.player.attack.sweep'
    //   1055: invokespecial <init> : (Ljava/lang/String;)V
    //   1058: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1063: checkcast net/minecraft/sounds/SoundEvent
    //   1066: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1069: fconst_2
    //   1070: ldc 0.75
    //   1072: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1075: goto -> 1114
    //   1078: aload #59
    //   1080: dload_1
    //   1081: dload_3
    //   1082: dload #5
    //   1084: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1087: new net/minecraft/resources/ResourceLocation
    //   1090: dup
    //   1091: ldc 'entity.player.attack.sweep'
    //   1093: invokespecial <init> : (Ljava/lang/String;)V
    //   1096: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1101: checkcast net/minecraft/sounds/SoundEvent
    //   1104: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1107: fconst_2
    //   1108: ldc 0.75
    //   1110: iconst_0
    //   1111: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1114: aload #7
    //   1116: instanceof net/minecraft/world/entity/LivingEntity
    //   1119: ifeq -> 1137
    //   1122: aload #7
    //   1124: checkcast net/minecraft/world/entity/LivingEntity
    //   1127: astore #59
    //   1129: aload #59
    //   1131: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1134: goto -> 1140
    //   1137: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1140: new net/minecraft/resources/ResourceLocation
    //   1143: dup
    //   1144: ldc 'minecraft:swords'
    //   1146: invokespecial <init> : (Ljava/lang/String;)V
    //   1149: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1152: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1155: ifeq -> 1304
    //   1158: aload #7
    //   1160: instanceof net/minecraft/world/entity/LivingEntity
    //   1163: ifeq -> 1181
    //   1166: aload #7
    //   1168: checkcast net/minecraft/world/entity/LivingEntity
    //   1171: astore #60
    //   1173: aload #60
    //   1175: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1178: goto -> 1184
    //   1181: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1184: new net/minecraft/resources/ResourceLocation
    //   1187: dup
    //   1188: ldc_w 'minecraft:pickaxes'
    //   1191: invokespecial <init> : (Ljava/lang/String;)V
    //   1194: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1197: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1200: ifne -> 1304
    //   1203: aload_0
    //   1204: instanceof net/minecraft/world/level/Level
    //   1207: ifeq -> 1304
    //   1210: aload_0
    //   1211: checkcast net/minecraft/world/level/Level
    //   1214: astore #61
    //   1216: aload #61
    //   1218: invokevirtual m_5776_ : ()Z
    //   1221: ifne -> 1267
    //   1224: aload #61
    //   1226: aconst_null
    //   1227: dload_1
    //   1228: dload_3
    //   1229: dload #5
    //   1231: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1234: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1237: new net/minecraft/resources/ResourceLocation
    //   1240: dup
    //   1241: ldc_w 'jujutsucraft:sword_sweep'
    //   1244: invokespecial <init> : (Ljava/lang/String;)V
    //   1247: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1252: checkcast net/minecraft/sounds/SoundEvent
    //   1255: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1258: fconst_1
    //   1259: ldc 0.5
    //   1261: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1264: goto -> 1304
    //   1267: aload #61
    //   1269: dload_1
    //   1270: dload_3
    //   1271: dload #5
    //   1273: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1276: new net/minecraft/resources/ResourceLocation
    //   1279: dup
    //   1280: ldc_w 'jujutsucraft:sword_sweep'
    //   1283: invokespecial <init> : (Ljava/lang/String;)V
    //   1286: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1291: checkcast net/minecraft/sounds/SoundEvent
    //   1294: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1297: fconst_1
    //   1298: ldc 0.5
    //   1300: iconst_0
    //   1301: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1304: aload #7
    //   1306: instanceof net/minecraft/world/entity/LivingEntity
    //   1309: ifeq -> 1328
    //   1312: aload #7
    //   1314: checkcast net/minecraft/world/entity/LivingEntity
    //   1317: astore #59
    //   1319: aload #59
    //   1321: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1324: iconst_1
    //   1325: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1328: aload #7
    //   1330: instanceof net/minecraft/world/entity/LivingEntity
    //   1333: ifeq -> 1383
    //   1336: aload #7
    //   1338: checkcast net/minecraft/world/entity/LivingEntity
    //   1341: astore #59
    //   1343: aload #59
    //   1345: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1348: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1351: invokevirtual get : ()Ljava/lang/Object;
    //   1354: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1357: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1360: ifeq -> 1383
    //   1363: aload #59
    //   1365: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1368: invokevirtual get : ()Ljava/lang/Object;
    //   1371: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1374: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1377: ldc2_w -5.0
    //   1380: invokevirtual m_22100_ : (D)V
    //   1383: aload_0
    //   1384: aload #7
    //   1386: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1389: aload #7
    //   1391: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1394: dstore #29
    //   1396: aload #7
    //   1398: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1401: ldc 'cnt2'
    //   1403: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1406: ldc2_w 4.0
    //   1409: dcmpg
    //   1410: ifge -> 2332
    //   1413: ldc_w '1 1 1 1'
    //   1416: astore #11
    //   1418: ldc_w '0.75 0.75 0.75 1'
    //   1421: astore #12
    //   1423: aload #7
    //   1425: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1428: ldc2_w 0.01
    //   1431: invokestatic max : (DD)D
    //   1434: dstore #39
    //   1436: aload #7
    //   1438: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1441: dstore #47
    //   1443: ldc2_w 1.7
    //   1446: dstore #49
    //   1448: aload #7
    //   1450: invokevirtual m_146909_ : ()F
    //   1453: f2d
    //   1454: invokestatic toRadians : (D)D
    //   1457: dstore #43
    //   1459: aload #7
    //   1461: invokevirtual m_146908_ : ()F
    //   1464: ldc_w 90.0
    //   1467: fadd
    //   1468: f2d
    //   1469: invokestatic toRadians : (D)D
    //   1472: dstore #45
    //   1474: aload #7
    //   1476: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1479: ldc 'cnt6'
    //   1481: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1484: dstore #57
    //   1486: aload #7
    //   1488: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1491: ldc 'cnt6'
    //   1493: ldc2_w -1.0
    //   1496: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1499: iconst_0
    //   1500: istore #59
    //   1502: iload #59
    //   1504: i2l
    //   1505: ldc2_w 10.0
    //   1508: dload #39
    //   1510: dmul
    //   1511: invokestatic round : (D)J
    //   1514: lcmp
    //   1515: ifge -> 2320
    //   1518: aload #7
    //   1520: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1523: ldc 'cnt5'
    //   1525: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1528: aload #7
    //   1530: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1533: ldc_w 'cnt4'
    //   1536: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1539: dadd
    //   1540: invokestatic toRadians : (D)D
    //   1543: dstore #41
    //   1545: dload #49
    //   1547: dstore #25
    //   1549: dconst_0
    //   1550: dstore #35
    //   1552: dconst_0
    //   1553: dstore #37
    //   1555: dload #41
    //   1557: invokestatic cos : (D)D
    //   1560: dload #43
    //   1562: invokestatic cos : (D)D
    //   1565: dload #45
    //   1567: invokestatic sin : (D)D
    //   1570: dload #43
    //   1572: invokestatic sin : (D)D
    //   1575: dmul
    //   1576: invokestatic abs : (D)D
    //   1579: dadd
    //   1580: dmul
    //   1581: dstore #55
    //   1583: aload #7
    //   1585: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1588: ldc_w 'cnt4'
    //   1591: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1594: invokestatic toRadians : (D)D
    //   1597: invokestatic sin : (D)D
    //   1600: dload #43
    //   1602: invokestatic sin : (D)D
    //   1605: dmul
    //   1606: ldc2_w -1.0
    //   1609: dmul
    //   1610: dstore #51
    //   1612: dload #41
    //   1614: invokestatic sin : (D)D
    //   1617: dload #43
    //   1619: invokestatic cos : (D)D
    //   1622: dload #45
    //   1624: invokestatic cos : (D)D
    //   1627: dload #43
    //   1629: invokestatic sin : (D)D
    //   1632: dmul
    //   1633: invokestatic abs : (D)D
    //   1636: dadd
    //   1637: dmul
    //   1638: dstore #53
    //   1640: aload_0
    //   1641: dload #29
    //   1643: ldc2_w 0.1
    //   1646: dmul
    //   1647: ldc2_w 2.0
    //   1650: dload #29
    //   1652: dmul
    //   1653: ldc2_w 5.0
    //   1656: ldc2_w 2.0
    //   1659: aload #7
    //   1661: invokevirtual m_20185_ : ()D
    //   1664: dload #55
    //   1666: dload #25
    //   1668: dmul
    //   1669: dadd
    //   1670: aload #7
    //   1672: invokevirtual m_20185_ : ()D
    //   1675: dload #55
    //   1677: dload #25
    //   1679: dmul
    //   1680: dadd
    //   1681: dload #55
    //   1683: dadd
    //   1684: aload #7
    //   1686: invokevirtual m_20186_ : ()D
    //   1689: aload #7
    //   1691: invokevirtual m_20206_ : ()F
    //   1694: f2d
    //   1695: ldc2_w 0.75
    //   1698: dmul
    //   1699: dadd
    //   1700: dload #51
    //   1702: dload #25
    //   1704: dmul
    //   1705: dadd
    //   1706: aload #7
    //   1708: invokevirtual m_20186_ : ()D
    //   1711: aload #7
    //   1713: invokevirtual m_20206_ : ()F
    //   1716: f2d
    //   1717: ldc2_w 0.75
    //   1720: dmul
    //   1721: dadd
    //   1722: dload #51
    //   1724: dload #25
    //   1726: dmul
    //   1727: dadd
    //   1728: dload #51
    //   1730: dadd
    //   1731: aload #7
    //   1733: invokevirtual m_20189_ : ()D
    //   1736: dload #53
    //   1738: dload #25
    //   1740: dmul
    //   1741: dadd
    //   1742: aload #7
    //   1744: invokevirtual m_20189_ : ()D
    //   1747: dload #53
    //   1749: dload #25
    //   1751: dmul
    //   1752: dadd
    //   1753: dload #53
    //   1755: dadd
    //   1756: ldc_w 'minecraft:cloud'
    //   1759: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1762: iconst_0
    //   1763: istore #60
    //   1765: iload #60
    //   1767: i2l
    //   1768: ldc2_w 20.0
    //   1771: dload #47
    //   1773: dmul
    //   1774: dload #39
    //   1776: dmul
    //   1777: dload #33
    //   1779: dmul
    //   1780: invokestatic round : (D)J
    //   1783: lcmp
    //   1784: ifge -> 2281
    //   1787: aload #7
    //   1789: invokevirtual m_20185_ : ()D
    //   1792: dload #55
    //   1794: dload #25
    //   1796: dmul
    //   1797: dadd
    //   1798: dstore #13
    //   1800: aload #7
    //   1802: invokevirtual m_20186_ : ()D
    //   1805: aload #7
    //   1807: invokevirtual m_20206_ : ()F
    //   1810: f2d
    //   1811: ldc2_w 0.75
    //   1814: dmul
    //   1815: dadd
    //   1816: dload #51
    //   1818: dload #25
    //   1820: dmul
    //   1821: dadd
    //   1822: dstore #15
    //   1824: aload #7
    //   1826: invokevirtual m_20189_ : ()D
    //   1829: dload #53
    //   1831: dload #25
    //   1833: dmul
    //   1834: dadd
    //   1835: dstore #17
    //   1837: dload #35
    //   1839: dconst_1
    //   1840: dadd
    //   1841: dstore #35
    //   1843: dload #37
    //   1845: ldc2_w 0.25
    //   1848: dsub
    //   1849: dstore #37
    //   1851: dload #37
    //   1853: dconst_0
    //   1854: dcmpg
    //   1855: ifgt -> 1961
    //   1858: ldc2_w 0.5
    //   1861: dstore #37
    //   1863: aload #7
    //   1865: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1868: ldc_w 'Damage'
    //   1871: ldc2_w 18.0
    //   1874: dload #33
    //   1876: dmul
    //   1877: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1880: aload #7
    //   1882: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1885: ldc_w 'knockback'
    //   1888: ldc2_w 1.5
    //   1891: dload #33
    //   1893: dmul
    //   1894: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1897: aload #7
    //   1899: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1902: ldc_w 'Range'
    //   1905: ldc2_w 4.0
    //   1908: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1911: aload #7
    //   1913: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1916: ldc_w 'effect'
    //   1919: ldc2_w 5.0
    //   1922: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1925: aload #7
    //   1927: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1930: ldc_w 'projectile_type'
    //   1933: dconst_1
    //   1934: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1937: aload #7
    //   1939: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1942: ldc_w 'attack'
    //   1945: iconst_1
    //   1946: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1949: aload_0
    //   1950: dload #13
    //   1952: dload #15
    //   1954: dload #17
    //   1956: aload #7
    //   1958: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1961: aload_0
    //   1962: dload #13
    //   1964: dload #15
    //   1966: dload #17
    //   1968: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1971: invokeinterface m_46859_ : (Lnet/minecraft/core/BlockPos;)Z
    //   1976: ifne -> 2267
    //   1979: aload_0
    //   1980: instanceof net/minecraft/world/level/Level
    //   1983: ifeq -> 2084
    //   1986: aload_0
    //   1987: checkcast net/minecraft/world/level/Level
    //   1990: astore #61
    //   1992: aload #61
    //   1994: invokevirtual m_5776_ : ()Z
    //   1997: ifne -> 2045
    //   2000: aload #61
    //   2002: aconst_null
    //   2003: dload #13
    //   2005: dload #15
    //   2007: dload #17
    //   2009: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2012: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2015: new net/minecraft/resources/ResourceLocation
    //   2018: dup
    //   2019: ldc_w 'entity.generic.explode'
    //   2022: invokespecial <init> : (Ljava/lang/String;)V
    //   2025: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2030: checkcast net/minecraft/sounds/SoundEvent
    //   2033: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2036: ldc 0.5
    //   2038: fconst_1
    //   2039: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2042: goto -> 2084
    //   2045: aload #61
    //   2047: dload #13
    //   2049: dload #15
    //   2051: dload #17
    //   2053: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2056: new net/minecraft/resources/ResourceLocation
    //   2059: dup
    //   2060: ldc_w 'entity.generic.explode'
    //   2063: invokespecial <init> : (Ljava/lang/String;)V
    //   2066: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2071: checkcast net/minecraft/sounds/SoundEvent
    //   2074: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2077: ldc 0.5
    //   2079: fconst_1
    //   2080: iconst_0
    //   2081: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2084: aload_0
    //   2085: instanceof net/minecraft/server/level/ServerLevel
    //   2088: ifeq -> 2125
    //   2091: aload_0
    //   2092: checkcast net/minecraft/server/level/ServerLevel
    //   2095: astore #61
    //   2097: aload #61
    //   2099: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2102: dload #13
    //   2104: dload #15
    //   2106: dload #17
    //   2108: iconst_4
    //   2109: ldc2_w 0.1
    //   2112: ldc2_w 0.1
    //   2115: ldc2_w 0.1
    //   2118: ldc2_w 0.5
    //   2121: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2124: pop
    //   2125: aload_0
    //   2126: instanceof net/minecraft/server/level/ServerLevel
    //   2129: ifeq -> 2166
    //   2132: aload_0
    //   2133: checkcast net/minecraft/server/level/ServerLevel
    //   2136: astore #61
    //   2138: aload #61
    //   2140: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2143: dload #13
    //   2145: dload #15
    //   2147: dload #17
    //   2149: iconst_4
    //   2150: ldc2_w 0.1
    //   2153: ldc2_w 0.1
    //   2156: ldc2_w 0.1
    //   2159: ldc2_w 0.5
    //   2162: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2165: pop
    //   2166: aload #7
    //   2168: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2171: ldc_w 'BlockDamage'
    //   2174: ldc2_w 2.0
    //   2177: dload #27
    //   2179: ldc2_w 8.0
    //   2182: ddiv
    //   2183: dadd
    //   2184: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2187: aload #7
    //   2189: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2192: ldc_w 'BlockRange'
    //   2195: dconst_1
    //   2196: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2199: iload #8
    //   2201: ifne -> 2222
    //   2204: iconst_1
    //   2205: istore #8
    //   2207: aload #7
    //   2209: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2212: ldc_w 'noEffect'
    //   2215: iconst_0
    //   2216: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2219: goto -> 2234
    //   2222: aload #7
    //   2224: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2227: ldc_w 'noEffect'
    //   2230: iconst_1
    //   2231: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2234: aload_0
    //   2235: dload #13
    //   2237: dload #15
    //   2239: dload #17
    //   2241: aload #7
    //   2243: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2246: aload_0
    //   2247: dload #13
    //   2249: dload #15
    //   2251: dload #17
    //   2253: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2256: invokeinterface m_46859_ : (Lnet/minecraft/core/BlockPos;)Z
    //   2261: ifne -> 2267
    //   2264: goto -> 2281
    //   2267: dload #25
    //   2269: ldc2_w 0.5
    //   2272: dadd
    //   2273: dstore #25
    //   2275: iinc #60, 1
    //   2278: goto -> 1765
    //   2281: aload #7
    //   2283: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2286: ldc_w 'cnt4'
    //   2289: aload #7
    //   2291: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2294: ldc_w 'cnt4'
    //   2297: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2300: invokestatic random : ()D
    //   2303: ldc2_w 10.0
    //   2306: dmul
    //   2307: dload #39
    //   2309: ddiv
    //   2310: dadd
    //   2311: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2314: iinc #59, 1
    //   2317: goto -> 1502
    //   2320: aload #7
    //   2322: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2325: ldc 'cnt6'
    //   2327: dload #57
    //   2329: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2332: aload #7
    //   2334: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2337: ldc 'cnt2'
    //   2339: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2342: ldc2_w 10.0
    //   2345: dcmpl
    //   2346: ifle -> 2360
    //   2349: aload #7
    //   2351: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2354: ldc 'skill'
    //   2356: dconst_0
    //   2357: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2360: aload #7
    //   2362: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2365: ldc_w 'attack'
    //   2368: iconst_1
    //   2369: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2372: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #27	-> 0
    //   #28	-> 5
    //   #29	-> 6
    //   #30	-> 9
    //   #31	-> 12
    //   #32	-> 16
    //   #33	-> 20
    //   #34	-> 24
    //   #35	-> 27
    //   #36	-> 30
    //   #37	-> 33
    //   #38	-> 36
    //   #39	-> 39
    //   #40	-> 42
    //   #41	-> 45
    //   #42	-> 48
    //   #43	-> 51
    //   #44	-> 54
    //   #45	-> 57
    //   #46	-> 60
    //   #47	-> 63
    //   #48	-> 66
    //   #49	-> 69
    //   #50	-> 72
    //   #51	-> 75
    //   #52	-> 78
    //   #53	-> 81
    //   #54	-> 84
    //   #55	-> 87
    //   #56	-> 90
    //   #57	-> 93
    //   #58	-> 100
    //   #59	-> 118
    //   #60	-> 135
    //   #61	-> 161
    //   #62	-> 197
    //   #63	-> 214
    //   #64	-> 244
    //   #65	-> 255
    //   #66	-> 263
    //   #67	-> 279
    //   #68	-> 316
    //   #71	-> 327
    //   #72	-> 344
    //   #75	-> 355
    //   #76	-> 368
    //   #78	-> 397
    //   #79	-> 423
    //   #81	-> 463
    //   #82	-> 480
    //   #83	-> 493
    //   #84	-> 514
    //   #85	-> 540
    //   #86	-> 548
    //   #87	-> 565
    //   #89	-> 573
    //   #90	-> 581
    //   #91	-> 605
    //   #92	-> 622
    //   #94	-> 646
    //   #96	-> 651
    //   #97	-> 668
    //   #98	-> 685
    //   #100	-> 697
    //   #105	-> 704
    //   #106	-> 726
    //   #107	-> 778
    //   #108	-> 794
    //   #109	-> 811
    //   #110	-> 837
    //   #112	-> 860
    //   #113	-> 882
    //   #114	-> 897
    //   #115	-> 916
    //   #116	-> 929
    //   #117	-> 937
    //   #119	-> 979
    //   #122	-> 1015
    //   #123	-> 1028
    //   #124	-> 1036
    //   #126	-> 1078
    //   #129	-> 1114
    //   #130	-> 1158
    //   #131	-> 1203
    //   #132	-> 1216
    //   #133	-> 1224
    //   #135	-> 1267
    //   #139	-> 1304
    //   #140	-> 1319
    //   #141	-> 1328
    //   #142	-> 1363
    //   #143	-> 1383
    //   #145	-> 1389
    //   #146	-> 1396
    //   #147	-> 1413
    //   #148	-> 1418
    //   #149	-> 1423
    //   #150	-> 1436
    //   #151	-> 1443
    //   #152	-> 1448
    //   #153	-> 1459
    //   #154	-> 1474
    //   #155	-> 1486
    //   #156	-> 1499
    //   #157	-> 1518
    //   #158	-> 1545
    //   #159	-> 1549
    //   #160	-> 1552
    //   #161	-> 1555
    //   #162	-> 1583
    //   #163	-> 1612
    //   #164	-> 1640
    //   #165	-> 1708
    //   #164	-> 1759
    //   #166	-> 1762
    //   #167	-> 1787
    //   #168	-> 1800
    //   #169	-> 1824
    //   #170	-> 1837
    //   #171	-> 1843
    //   #172	-> 1851
    //   #173	-> 1858
    //   #174	-> 1863
    //   #175	-> 1880
    //   #176	-> 1897
    //   #177	-> 1911
    //   #178	-> 1925
    //   #179	-> 1937
    //   #180	-> 1949
    //   #182	-> 1961
    //   #183	-> 1979
    //   #184	-> 1992
    //   #185	-> 2000
    //   #187	-> 2045
    //   #190	-> 2084
    //   #191	-> 2097
    //   #192	-> 2125
    //   #193	-> 2138
    //   #194	-> 2166
    //   #195	-> 2187
    //   #196	-> 2199
    //   #197	-> 2204
    //   #198	-> 2207
    //   #200	-> 2222
    //   #202	-> 2234
    //   #203	-> 2246
    //   #204	-> 2264
    //   #207	-> 2267
    //   #166	-> 2275
    //   #209	-> 2281
    //   #156	-> 2314
    //   #211	-> 2320
    //   #213	-> 2332
    //   #214	-> 2349
    //   #217	-> 2360
    //   #218	-> 2372
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   150	47	59	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   229	8	59	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   294	8	60	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   412	51	59	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   506	34	59	_level	Lnet/minecraft/world/level/Level;
    //   741	25	59	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   826	31	59	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   929	86	59	_level	Lnet/minecraft/world/level/Level;
    //   1028	86	59	_level	Lnet/minecraft/world/level/Level;
    //   1129	8	59	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1173	8	60	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1216	88	61	_level	Lnet/minecraft/world/level/Level;
    //   1319	9	59	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1343	40	59	_livingEntity49	Lnet/minecraft/world/entity/LivingEntity;
    //   1992	92	61	_level	Lnet/minecraft/world/level/Level;
    //   2097	28	61	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2138	28	61	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1765	516	60	index1	I
    //   1502	818	59	index0	I
    //   0	2373	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2373	1	x	D
    //   0	2373	3	y	D
    //   0	2373	5	z	D
    //   0	2373	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2364	8	logic_a	Z
    //   12	2361	9	player	Z
    //   16	2357	10	color3	Ljava/lang/String;
    //   20	2353	11	color1	Ljava/lang/String;
    //   24	2349	12	color2	Ljava/lang/String;
    //   27	2346	13	x_pos	D
    //   30	2343	15	y_pos	D
    //   33	2340	17	z_pos	D
    //   36	2337	19	HP	D
    //   39	2334	21	yaw	D
    //   42	2331	23	pitch	D
    //   45	2328	25	dis	D
    //   48	2325	27	strength	D
    //   51	2322	29	range	D
    //   54	2319	31	loop_num	D
    //   57	2316	33	CNT6	D
    //   60	2313	35	count	D
    //   63	2310	37	counter	D
    //   66	2307	39	size	D
    //   69	2304	41	rad	D
    //   72	2301	43	rad_now	D
    //   75	2298	45	yaw_now	D
    //   78	2295	47	attack_reach	D
    //   81	2292	49	dis_start	D
    //   84	2289	51	y_power	D
    //   87	2286	53	z_power	D
    //   90	2283	55	x_power	D
    //   93	2280	57	cnt6_old	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackStrongMahitoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */