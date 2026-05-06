package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueBodyRepelProcedure {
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
    //   42: dconst_0
    //   43: dstore #31
    //   45: aload #7
    //   47: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   50: ldc 'cnt1'
    //   52: aload #7
    //   54: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   57: ldc 'cnt1'
    //   59: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   62: dconst_1
    //   63: dadd
    //   64: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   67: aload #7
    //   69: instanceof net/minecraft/world/entity/LivingEntity
    //   72: ifeq -> 114
    //   75: aload #7
    //   77: checkcast net/minecraft/world/entity/LivingEntity
    //   80: astore #33
    //   82: aload #33
    //   84: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   87: invokevirtual m_5776_ : ()Z
    //   90: ifne -> 114
    //   93: aload #33
    //   95: new net/minecraft/world/effect/MobEffectInstance
    //   98: dup
    //   99: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   102: bipush #10
    //   104: iconst_4
    //   105: iconst_0
    //   106: iconst_0
    //   107: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   110: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   113: pop
    //   114: aload #7
    //   116: instanceof net/minecraft/world/entity/Mob
    //   119: ifeq -> 137
    //   122: aload #7
    //   124: checkcast net/minecraft/world/entity/Mob
    //   127: astore #33
    //   129: aload #33
    //   131: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   134: goto -> 138
    //   137: aconst_null
    //   138: instanceof net/minecraft/world/entity/LivingEntity
    //   141: ifeq -> 192
    //   144: aload #7
    //   146: instanceof net/minecraft/world/entity/LivingEntity
    //   149: ifeq -> 192
    //   152: aload #7
    //   154: checkcast net/minecraft/world/entity/LivingEntity
    //   157: astore #34
    //   159: aload #34
    //   161: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   164: invokevirtual m_5776_ : ()Z
    //   167: ifne -> 192
    //   170: aload #34
    //   172: new net/minecraft/world/effect/MobEffectInstance
    //   175: dup
    //   176: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   179: bipush #10
    //   181: bipush #9
    //   183: iconst_0
    //   184: iconst_0
    //   185: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   188: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   191: pop
    //   192: fconst_2
    //   193: aload #7
    //   195: invokevirtual m_20205_ : ()F
    //   198: fadd
    //   199: f2d
    //   200: dstore #23
    //   202: aload #7
    //   204: invokevirtual m_146908_ : ()F
    //   207: ldc 90.0
    //   209: fadd
    //   210: f2d
    //   211: invokestatic toRadians : (D)D
    //   214: dstore #17
    //   216: aload #7
    //   218: invokevirtual m_146909_ : ()F
    //   221: f2d
    //   222: invokestatic toRadians : (D)D
    //   225: dstore #19
    //   227: aload #7
    //   229: invokevirtual m_20185_ : ()D
    //   232: dload #17
    //   234: invokestatic cos : (D)D
    //   237: dload #19
    //   239: invokestatic cos : (D)D
    //   242: dmul
    //   243: dload #23
    //   245: dmul
    //   246: dadd
    //   247: dstore #9
    //   249: aload #7
    //   251: invokevirtual m_20186_ : ()D
    //   254: aload #7
    //   256: invokevirtual m_20206_ : ()F
    //   259: f2d
    //   260: ldc2_w 0.5
    //   263: dmul
    //   264: dadd
    //   265: dload #19
    //   267: invokestatic sin : (D)D
    //   270: ldc2_w -1.0
    //   273: dmul
    //   274: dload #23
    //   276: dmul
    //   277: dadd
    //   278: dstore #11
    //   280: aload #7
    //   282: invokevirtual m_20189_ : ()D
    //   285: dload #17
    //   287: invokestatic sin : (D)D
    //   290: dload #19
    //   292: invokestatic cos : (D)D
    //   295: dmul
    //   296: dload #23
    //   298: dmul
    //   299: dadd
    //   300: dstore #13
    //   302: aload #7
    //   304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   307: ldc 'cnt1'
    //   309: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   312: ldc2_w 15.0
    //   315: dcmpg
    //   316: ifge -> 1324
    //   319: aload #7
    //   321: instanceof net/minecraft/world/entity/LivingEntity
    //   324: ifeq -> 381
    //   327: aload #7
    //   329: checkcast net/minecraft/world/entity/LivingEntity
    //   332: astore #33
    //   334: aload #33
    //   336: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   339: invokevirtual m_5776_ : ()Z
    //   342: ifne -> 381
    //   345: aload #33
    //   347: new net/minecraft/world/effect/MobEffectInstance
    //   350: dup
    //   351: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   354: invokevirtual get : ()Ljava/lang/Object;
    //   357: checkcast net/minecraft/world/effect/MobEffect
    //   360: aload #7
    //   362: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   365: ldc 'COOLDOWN_TICKS'
    //   367: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   370: d2i
    //   371: iconst_0
    //   372: iconst_0
    //   373: iconst_0
    //   374: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   377: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   380: pop
    //   381: aload #7
    //   383: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   386: ldc 'cnt1'
    //   388: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   391: ldc2_w 2.0
    //   394: dcmpg
    //   395: ifgt -> 497
    //   398: aload_0
    //   399: instanceof net/minecraft/world/level/Level
    //   402: ifeq -> 497
    //   405: aload_0
    //   406: checkcast net/minecraft/world/level/Level
    //   409: astore #33
    //   411: aload #33
    //   413: invokevirtual m_5776_ : ()Z
    //   416: ifne -> 461
    //   419: aload #33
    //   421: aconst_null
    //   422: dload_1
    //   423: dload_3
    //   424: dload #5
    //   426: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   429: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   432: new net/minecraft/resources/ResourceLocation
    //   435: dup
    //   436: ldc 'entity.wither.shoot'
    //   438: invokespecial <init> : (Ljava/lang/String;)V
    //   441: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   446: checkcast net/minecraft/sounds/SoundEvent
    //   449: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   452: ldc 0.5
    //   454: fconst_1
    //   455: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   458: goto -> 497
    //   461: aload #33
    //   463: dload_1
    //   464: dload_3
    //   465: dload #5
    //   467: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   470: new net/minecraft/resources/ResourceLocation
    //   473: dup
    //   474: ldc 'entity.wither.shoot'
    //   476: invokespecial <init> : (Ljava/lang/String;)V
    //   479: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   484: checkcast net/minecraft/sounds/SoundEvent
    //   487: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   490: ldc 0.5
    //   492: fconst_1
    //   493: iconst_0
    //   494: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   497: aload #7
    //   499: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   502: ldc 'cnt1'
    //   504: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   507: ldc2_w 5.0
    //   510: dcmpg
    //   511: ifgt -> 613
    //   514: aload_0
    //   515: instanceof net/minecraft/world/level/Level
    //   518: ifeq -> 613
    //   521: aload_0
    //   522: checkcast net/minecraft/world/level/Level
    //   525: astore #33
    //   527: aload #33
    //   529: invokevirtual m_5776_ : ()Z
    //   532: ifne -> 577
    //   535: aload #33
    //   537: aconst_null
    //   538: dload_1
    //   539: dload_3
    //   540: dload #5
    //   542: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   545: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   548: new net/minecraft/resources/ResourceLocation
    //   551: dup
    //   552: ldc 'entity.zombie_villager.cure'
    //   554: invokespecial <init> : (Ljava/lang/String;)V
    //   557: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   562: checkcast net/minecraft/sounds/SoundEvent
    //   565: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   568: ldc 1.5
    //   570: fconst_1
    //   571: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   574: goto -> 613
    //   577: aload #33
    //   579: dload_1
    //   580: dload_3
    //   581: dload #5
    //   583: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   586: new net/minecraft/resources/ResourceLocation
    //   589: dup
    //   590: ldc 'entity.zombie_villager.cure'
    //   592: invokespecial <init> : (Ljava/lang/String;)V
    //   595: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   600: checkcast net/minecraft/sounds/SoundEvent
    //   603: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   606: ldc 1.5
    //   608: fconst_1
    //   609: iconst_0
    //   610: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   613: aload_0
    //   614: instanceof net/minecraft/server/level/ServerLevel
    //   617: ifeq -> 652
    //   620: aload_0
    //   621: checkcast net/minecraft/server/level/ServerLevel
    //   624: astore #33
    //   626: aload #33
    //   628: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   631: dload #9
    //   633: dload #11
    //   635: dload #13
    //   637: iconst_3
    //   638: ldc2_w 0.1
    //   641: ldc2_w 0.1
    //   644: ldc2_w 0.1
    //   647: dconst_0
    //   648: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   651: pop
    //   652: aload #7
    //   654: instanceof net/minecraft/world/entity/Mob
    //   657: ifeq -> 675
    //   660: aload #7
    //   662: checkcast net/minecraft/world/entity/Mob
    //   665: astore #33
    //   667: aload #33
    //   669: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   672: goto -> 676
    //   675: aconst_null
    //   676: instanceof net/minecraft/world/entity/LivingEntity
    //   679: ifeq -> 891
    //   682: aload #7
    //   684: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   687: ldc 'PRESS_Z'
    //   689: iconst_0
    //   690: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   693: aload_0
    //   694: aload #7
    //   696: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   699: ldc2_w 8.0
    //   702: dcmpl
    //   703: ifle -> 863
    //   706: aload #7
    //   708: instanceof net/minecraft/world/entity/Mob
    //   711: ifeq -> 729
    //   714: aload #7
    //   716: checkcast net/minecraft/world/entity/Mob
    //   719: astore #34
    //   721: aload #34
    //   723: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   726: goto -> 730
    //   729: aconst_null
    //   730: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   733: ldc 'skill'
    //   735: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   738: dconst_0
    //   739: dcmpl
    //   740: ifeq -> 852
    //   743: aload #7
    //   745: instanceof net/minecraft/world/entity/Mob
    //   748: ifeq -> 766
    //   751: aload #7
    //   753: checkcast net/minecraft/world/entity/Mob
    //   756: astore #35
    //   758: aload #35
    //   760: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   763: goto -> 767
    //   766: aconst_null
    //   767: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   770: ldc 'skill'
    //   772: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   775: dconst_0
    //   776: dcmpl
    //   777: ifeq -> 815
    //   780: aload #7
    //   782: instanceof net/minecraft/world/entity/Mob
    //   785: ifeq -> 803
    //   788: aload #7
    //   790: checkcast net/minecraft/world/entity/Mob
    //   793: astore #36
    //   795: aload #36
    //   797: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   800: goto -> 804
    //   803: aconst_null
    //   804: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   807: ldc 'attack'
    //   809: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   812: ifne -> 852
    //   815: aload #7
    //   817: instanceof net/minecraft/world/entity/Mob
    //   820: ifeq -> 838
    //   823: aload #7
    //   825: checkcast net/minecraft/world/entity/Mob
    //   828: astore #37
    //   830: aload #37
    //   832: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   835: goto -> 839
    //   838: aconst_null
    //   839: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   842: ldc 'Damage'
    //   844: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   847: dconst_0
    //   848: dcmpl
    //   849: ifne -> 863
    //   852: aload #7
    //   854: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   857: ldc 'PRESS_Z'
    //   859: iconst_1
    //   860: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   863: aload #7
    //   865: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   868: ldc 'cnt6'
    //   870: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   873: ldc2_w 5.0
    //   876: dcmpl
    //   877: iflt -> 891
    //   880: aload #7
    //   882: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   885: ldc 'PRESS_Z'
    //   887: iconst_0
    //   888: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   891: aload #7
    //   893: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   896: ldc 'PRESS_Z'
    //   898: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   901: ifeq -> 1263
    //   904: aload #7
    //   906: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   909: ldc 'cnt1'
    //   911: aload #7
    //   913: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   916: ldc 'cnt1'
    //   918: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   921: ldc2_w 13.0
    //   924: invokestatic min : (DD)D
    //   927: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   930: aload #7
    //   932: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   935: ldc 'cnt6'
    //   937: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   940: ldc2_w 5.0
    //   943: dcmpl
    //   944: iflt -> 1003
    //   947: aload_0
    //   948: instanceof net/minecraft/server/level/ServerLevel
    //   951: ifeq -> 1000
    //   954: aload_0
    //   955: checkcast net/minecraft/server/level/ServerLevel
    //   958: astore #33
    //   960: aload #33
    //   962: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   965: dload #9
    //   967: dload #11
    //   969: dload #13
    //   971: aload #7
    //   973: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   976: ldc 'cnt6'
    //   978: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   981: dconst_1
    //   982: dadd
    //   983: d2i
    //   984: ldc2_w 0.1
    //   987: ldc2_w 0.1
    //   990: ldc2_w 0.1
    //   993: ldc2_w 0.5
    //   996: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   999: pop
    //   1000: goto -> 1056
    //   1003: aload_0
    //   1004: instanceof net/minecraft/server/level/ServerLevel
    //   1007: ifeq -> 1056
    //   1010: aload_0
    //   1011: checkcast net/minecraft/server/level/ServerLevel
    //   1014: astore #33
    //   1016: aload #33
    //   1018: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1021: dload #9
    //   1023: dload #11
    //   1025: dload #13
    //   1027: aload #7
    //   1029: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1032: ldc 'cnt6'
    //   1034: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1037: dconst_1
    //   1038: dadd
    //   1039: d2i
    //   1040: ldc2_w 0.1
    //   1043: ldc2_w 0.1
    //   1046: ldc2_w 0.1
    //   1049: ldc2_w 0.5
    //   1052: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1055: pop
    //   1056: aload #7
    //   1058: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1061: ldc 'cnt6'
    //   1063: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1066: ldc2_w 5.0
    //   1069: dcmpg
    //   1070: ifge -> 1263
    //   1073: aload #7
    //   1075: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1078: ldc 'cnt6'
    //   1080: aload #7
    //   1082: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1085: ldc 'cnt6'
    //   1087: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1090: ldc2_w 0.1
    //   1093: dadd
    //   1094: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1097: aload #7
    //   1099: instanceof net/minecraft/world/entity/player/Player
    //   1102: ifeq -> 1155
    //   1105: aload #7
    //   1107: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1110: aconst_null
    //   1111: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1114: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1117: dup
    //   1118: invokespecial <init> : ()V
    //   1121: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1124: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1127: getfield PlayerCursePowerChange : D
    //   1130: dconst_1
    //   1131: dsub
    //   1132: dstore #33
    //   1134: aload #7
    //   1136: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1139: aconst_null
    //   1140: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1143: dload #33
    //   1145: aload #7
    //   1147: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1152: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1155: aload #7
    //   1157: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1160: ldc 'cnt6'
    //   1162: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1165: ldc2_w 5.0
    //   1168: dcmpl
    //   1169: iflt -> 1263
    //   1172: aload #7
    //   1174: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1177: ldc 'cnt6'
    //   1179: ldc2_w 5.0
    //   1182: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1185: aload_0
    //   1186: instanceof net/minecraft/world/level/Level
    //   1189: ifeq -> 1223
    //   1192: aload_0
    //   1193: checkcast net/minecraft/world/level/Level
    //   1196: astore #33
    //   1198: aload #33
    //   1200: invokevirtual m_5776_ : ()Z
    //   1203: ifne -> 1223
    //   1206: aload #33
    //   1208: aconst_null
    //   1209: dload #9
    //   1211: dload #11
    //   1213: dload #13
    //   1215: fconst_0
    //   1216: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1219: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1222: pop
    //   1223: aload_0
    //   1224: instanceof net/minecraft/server/level/ServerLevel
    //   1227: ifeq -> 1263
    //   1230: aload_0
    //   1231: checkcast net/minecraft/server/level/ServerLevel
    //   1234: astore #33
    //   1236: aload #33
    //   1238: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1241: dload #9
    //   1243: dload #11
    //   1245: dload #13
    //   1247: bipush #20
    //   1249: ldc2_w 0.25
    //   1252: ldc2_w 0.25
    //   1255: ldc2_w 0.25
    //   1258: dconst_1
    //   1259: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1262: pop
    //   1263: aload #7
    //   1265: instanceof net/minecraft/world/entity/LivingEntity
    //   1268: ifeq -> 1318
    //   1271: aload #7
    //   1273: checkcast net/minecraft/world/entity/LivingEntity
    //   1276: astore #33
    //   1278: aload #33
    //   1280: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1283: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1286: invokevirtual get : ()Ljava/lang/Object;
    //   1289: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1292: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1295: ifeq -> 1318
    //   1298: aload #33
    //   1300: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1303: invokevirtual get : ()Ljava/lang/Object;
    //   1306: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1309: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1312: ldc2_w -4.0
    //   1315: invokevirtual m_22100_ : (D)V
    //   1318: aload_0
    //   1319: aload #7
    //   1321: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1324: aload #7
    //   1326: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1329: ldc 'cnt1'
    //   1331: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1334: ldc2_w 15.0
    //   1337: dcmpl
    //   1338: iflt -> 2352
    //   1341: aload #7
    //   1343: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1346: ldc 'cnt1'
    //   1348: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1351: ldc2_w 15.0
    //   1354: dcmpl
    //   1355: ifne -> 1382
    //   1358: aload #7
    //   1360: instanceof net/minecraft/world/entity/LivingEntity
    //   1363: ifeq -> 1382
    //   1366: aload #7
    //   1368: checkcast net/minecraft/world/entity/LivingEntity
    //   1371: astore #33
    //   1373: aload #33
    //   1375: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1378: iconst_1
    //   1379: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1382: aload_0
    //   1383: instanceof net/minecraft/world/level/Level
    //   1386: ifeq -> 1420
    //   1389: aload_0
    //   1390: checkcast net/minecraft/world/level/Level
    //   1393: astore #33
    //   1395: aload #33
    //   1397: invokevirtual m_5776_ : ()Z
    //   1400: ifne -> 1420
    //   1403: aload #33
    //   1405: aconst_null
    //   1406: dload #9
    //   1408: dload #11
    //   1410: dload #13
    //   1412: fconst_0
    //   1413: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1416: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1419: pop
    //   1420: aload_0
    //   1421: instanceof net/minecraft/server/level/ServerLevel
    //   1424: ifeq -> 1462
    //   1427: aload_0
    //   1428: checkcast net/minecraft/server/level/ServerLevel
    //   1431: astore #33
    //   1433: aload #33
    //   1435: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1438: dload #9
    //   1440: dload #11
    //   1442: dload #13
    //   1444: bipush #8
    //   1446: ldc2_w 0.1
    //   1449: ldc2_w 0.1
    //   1452: ldc2_w 0.1
    //   1455: ldc2_w 0.5
    //   1458: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1461: pop
    //   1462: aload_0
    //   1463: instanceof net/minecraft/server/level/ServerLevel
    //   1466: ifeq -> 1502
    //   1469: aload_0
    //   1470: checkcast net/minecraft/server/level/ServerLevel
    //   1473: astore #33
    //   1475: aload #33
    //   1477: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1480: dload #9
    //   1482: dload #11
    //   1484: dload #13
    //   1486: bipush #8
    //   1488: ldc2_w 0.5
    //   1491: ldc2_w 0.5
    //   1494: ldc2_w 0.5
    //   1497: dconst_1
    //   1498: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1501: pop
    //   1502: ldc2_w 3.0
    //   1505: dstore #23
    //   1507: aload #7
    //   1509: invokevirtual m_146908_ : ()F
    //   1512: f2d
    //   1513: dstore #17
    //   1515: aload #7
    //   1517: invokevirtual m_146909_ : ()F
    //   1520: f2d
    //   1521: dstore #19
    //   1523: aload #7
    //   1525: astore #33
    //   1527: aload #33
    //   1529: dload #17
    //   1531: invokestatic random : ()D
    //   1534: ldc2_w 0.5
    //   1537: dsub
    //   1538: ldc2_w 120.0
    //   1541: dmul
    //   1542: dadd
    //   1543: d2f
    //   1544: invokevirtual m_146922_ : (F)V
    //   1547: aload #33
    //   1549: aload #7
    //   1551: invokevirtual m_146909_ : ()F
    //   1554: f2d
    //   1555: invokestatic random : ()D
    //   1558: ldc2_w 45.0
    //   1561: dmul
    //   1562: dsub
    //   1563: invokestatic random : ()D
    //   1566: ldc2_w 10.0
    //   1569: dmul
    //   1570: dadd
    //   1571: d2f
    //   1572: invokevirtual m_146926_ : (F)V
    //   1575: aload #33
    //   1577: aload #33
    //   1579: invokevirtual m_146908_ : ()F
    //   1582: invokevirtual m_5618_ : (F)V
    //   1585: aload #33
    //   1587: aload #33
    //   1589: invokevirtual m_146908_ : ()F
    //   1592: invokevirtual m_5616_ : (F)V
    //   1595: aload #33
    //   1597: aload #33
    //   1599: invokevirtual m_146908_ : ()F
    //   1602: putfield f_19859_ : F
    //   1605: aload #33
    //   1607: aload #33
    //   1609: invokevirtual m_146909_ : ()F
    //   1612: putfield f_19860_ : F
    //   1615: aload #33
    //   1617: instanceof net/minecraft/world/entity/LivingEntity
    //   1620: ifeq -> 1650
    //   1623: aload #33
    //   1625: checkcast net/minecraft/world/entity/LivingEntity
    //   1628: astore #34
    //   1630: aload #34
    //   1632: aload #34
    //   1634: invokevirtual m_146908_ : ()F
    //   1637: putfield f_20884_ : F
    //   1640: aload #34
    //   1642: aload #34
    //   1644: invokevirtual m_146908_ : ()F
    //   1647: putfield f_20886_ : F
    //   1650: aload #7
    //   1652: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1655: ldc_w 'x_power'
    //   1658: aload #7
    //   1660: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1663: getfield f_82479_ : D
    //   1666: ldc2_w 3.0
    //   1669: dmul
    //   1670: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1673: aload #7
    //   1675: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1678: ldc_w 'y_power'
    //   1681: aload #7
    //   1683: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1686: getfield f_82480_ : D
    //   1689: ldc2_w 3.0
    //   1692: dmul
    //   1693: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1696: aload #7
    //   1698: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1701: ldc_w 'z_power'
    //   1704: aload #7
    //   1706: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1709: getfield f_82481_ : D
    //   1712: ldc2_w 3.0
    //   1715: dmul
    //   1716: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1719: bipush #40
    //   1721: aload #7
    //   1723: instanceof net/minecraft/world/entity/LivingEntity
    //   1726: ifeq -> 1761
    //   1729: aload #7
    //   1731: checkcast net/minecraft/world/entity/LivingEntity
    //   1734: astore #33
    //   1736: aload #33
    //   1738: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1741: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1744: ifeq -> 1761
    //   1747: aload #33
    //   1749: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1752: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1755: invokevirtual m_19564_ : ()I
    //   1758: goto -> 1762
    //   1761: iconst_0
    //   1762: bipush #8
    //   1764: imul
    //   1765: iadd
    //   1766: i2d
    //   1767: dstore #15
    //   1769: aload_0
    //   1770: instanceof net/minecraft/server/level/ServerLevel
    //   1773: ifeq -> 2257
    //   1776: aload_0
    //   1777: checkcast net/minecraft/server/level/ServerLevel
    //   1780: astore #33
    //   1782: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.BODY_REPEL : Lnet/minecraftforge/registries/RegistryObject;
    //   1785: invokevirtual get : ()Ljava/lang/Object;
    //   1788: checkcast net/minecraft/world/entity/EntityType
    //   1791: aload #33
    //   1793: aconst_null
    //   1794: aconst_null
    //   1795: dload #9
    //   1797: dload #11
    //   1799: dload #13
    //   1801: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1804: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1807: iconst_0
    //   1808: iconst_0
    //   1809: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1812: astore #34
    //   1814: aload #34
    //   1816: ifnull -> 2257
    //   1819: aload #34
    //   1821: aload_0
    //   1822: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1827: invokeinterface m_188501_ : ()F
    //   1832: ldc_w 360.0
    //   1835: fmul
    //   1836: invokevirtual m_146922_ : (F)V
    //   1839: aload #7
    //   1841: aload #34
    //   1843: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1846: aload #34
    //   1848: astore #35
    //   1850: aload #35
    //   1852: aload #7
    //   1854: invokevirtual m_146908_ : ()F
    //   1857: invokevirtual m_146922_ : (F)V
    //   1860: aload #35
    //   1862: aload #7
    //   1864: invokevirtual m_146909_ : ()F
    //   1867: invokevirtual m_146926_ : (F)V
    //   1870: aload #35
    //   1872: aload #35
    //   1874: invokevirtual m_146908_ : ()F
    //   1877: invokevirtual m_5618_ : (F)V
    //   1880: aload #35
    //   1882: aload #35
    //   1884: invokevirtual m_146908_ : ()F
    //   1887: invokevirtual m_5616_ : (F)V
    //   1890: aload #35
    //   1892: aload #35
    //   1894: invokevirtual m_146908_ : ()F
    //   1897: putfield f_19859_ : F
    //   1900: aload #35
    //   1902: aload #35
    //   1904: invokevirtual m_146909_ : ()F
    //   1907: putfield f_19860_ : F
    //   1910: aload #35
    //   1912: instanceof net/minecraft/world/entity/LivingEntity
    //   1915: ifeq -> 1945
    //   1918: aload #35
    //   1920: checkcast net/minecraft/world/entity/LivingEntity
    //   1923: astore #36
    //   1925: aload #36
    //   1927: aload #36
    //   1929: invokevirtual m_146908_ : ()F
    //   1932: putfield f_20884_ : F
    //   1935: aload #36
    //   1937: aload #36
    //   1939: invokevirtual m_146908_ : ()F
    //   1942: putfield f_20886_ : F
    //   1945: aload #34
    //   1947: instanceof net/minecraft/world/entity/LivingEntity
    //   1950: ifeq -> 1987
    //   1953: aload #34
    //   1955: checkcast net/minecraft/world/entity/LivingEntity
    //   1958: astore #35
    //   1960: aload #35
    //   1962: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1965: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1968: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1971: ifeq -> 1987
    //   1974: aload #35
    //   1976: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1979: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1982: dload #15
    //   1984: invokevirtual m_22100_ : (D)V
    //   1987: aload #34
    //   1989: instanceof net/minecraft/world/entity/LivingEntity
    //   1992: ifeq -> 2010
    //   1995: aload #34
    //   1997: checkcast net/minecraft/world/entity/LivingEntity
    //   2000: astore #35
    //   2002: aload #35
    //   2004: dload #15
    //   2006: d2f
    //   2007: invokevirtual m_21153_ : (F)V
    //   2010: aload #34
    //   2012: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2015: ldc_w 'x_power'
    //   2018: aload #7
    //   2020: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2023: ldc_w 'x_power'
    //   2026: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2029: ldc2_w 0.8
    //   2032: dmul
    //   2033: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2036: aload #34
    //   2038: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2041: ldc_w 'y_power'
    //   2044: aload #7
    //   2046: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2049: ldc_w 'y_power'
    //   2052: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2055: ldc2_w 0.8
    //   2058: dmul
    //   2059: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2062: aload #34
    //   2064: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2067: ldc_w 'z_power'
    //   2070: aload #7
    //   2072: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2075: ldc_w 'z_power'
    //   2078: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2081: ldc2_w 0.8
    //   2084: dmul
    //   2085: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2088: aload #34
    //   2090: new net/minecraft/world/phys/Vec3
    //   2093: dup
    //   2094: aload #7
    //   2096: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2099: ldc_w 'x_power'
    //   2102: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2105: ldc2_w 0.8
    //   2108: dmul
    //   2109: aload #7
    //   2111: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2114: ldc_w 'y_power'
    //   2117: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2120: ldc2_w 0.8
    //   2123: dmul
    //   2124: aload #7
    //   2126: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2129: ldc_w 'z_power'
    //   2132: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2135: ldc2_w 0.8
    //   2138: dmul
    //   2139: invokespecial <init> : (DDD)V
    //   2142: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2145: aload #34
    //   2147: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2150: ldc 'cnt6'
    //   2152: aload #7
    //   2154: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2157: ldc 'cnt6'
    //   2159: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2162: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2165: aload #34
    //   2167: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2170: ldc_w 'size'
    //   2173: ldc2_w 0.9
    //   2176: aload #7
    //   2178: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2181: ldc 'cnt6'
    //   2183: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2186: ldc2_w 0.1
    //   2189: dmul
    //   2190: dadd
    //   2191: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2194: aload #34
    //   2196: instanceof net/minecraft/world/entity/LivingEntity
    //   2199: ifeq -> 2249
    //   2202: aload #34
    //   2204: checkcast net/minecraft/world/entity/LivingEntity
    //   2207: astore #35
    //   2209: aload #35
    //   2211: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2214: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2217: invokevirtual get : ()Ljava/lang/Object;
    //   2220: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2223: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2226: ifeq -> 2249
    //   2229: aload #35
    //   2231: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2234: invokevirtual get : ()Ljava/lang/Object;
    //   2237: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2240: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2243: ldc2_w 0.1
    //   2246: invokevirtual m_22100_ : (D)V
    //   2249: aload #33
    //   2251: aload #34
    //   2253: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2256: pop
    //   2257: aload #7
    //   2259: astore #33
    //   2261: aload #33
    //   2263: dload #17
    //   2265: d2f
    //   2266: invokevirtual m_146922_ : (F)V
    //   2269: aload #33
    //   2271: dload #19
    //   2273: d2f
    //   2274: invokevirtual m_146926_ : (F)V
    //   2277: aload #33
    //   2279: aload #33
    //   2281: invokevirtual m_146908_ : ()F
    //   2284: invokevirtual m_5618_ : (F)V
    //   2287: aload #33
    //   2289: aload #33
    //   2291: invokevirtual m_146908_ : ()F
    //   2294: invokevirtual m_5616_ : (F)V
    //   2297: aload #33
    //   2299: aload #33
    //   2301: invokevirtual m_146908_ : ()F
    //   2304: putfield f_19859_ : F
    //   2307: aload #33
    //   2309: aload #33
    //   2311: invokevirtual m_146909_ : ()F
    //   2314: putfield f_19860_ : F
    //   2317: aload #33
    //   2319: instanceof net/minecraft/world/entity/LivingEntity
    //   2322: ifeq -> 2352
    //   2325: aload #33
    //   2327: checkcast net/minecraft/world/entity/LivingEntity
    //   2330: astore #34
    //   2332: aload #34
    //   2334: aload #34
    //   2336: invokevirtual m_146908_ : ()F
    //   2339: putfield f_20884_ : F
    //   2342: aload #34
    //   2344: aload #34
    //   2346: invokevirtual m_146908_ : ()F
    //   2349: putfield f_20886_ : F
    //   2352: aload #7
    //   2354: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2357: ldc 'cnt1'
    //   2359: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2362: ldc2_w 30.0
    //   2365: dcmpl
    //   2366: ifle -> 2380
    //   2369: aload #7
    //   2371: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2374: ldc 'skill'
    //   2376: dconst_0
    //   2377: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2380: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #30	-> 0
    //   #31	-> 5
    //   #32	-> 6
    //   #33	-> 9
    //   #34	-> 12
    //   #35	-> 15
    //   #36	-> 18
    //   #37	-> 21
    //   #38	-> 24
    //   #39	-> 27
    //   #40	-> 30
    //   #41	-> 33
    //   #42	-> 36
    //   #43	-> 39
    //   #44	-> 42
    //   #45	-> 45
    //   #46	-> 67
    //   #47	-> 93
    //   #48	-> 114
    //   #49	-> 144
    //   #50	-> 170
    //   #52	-> 192
    //   #53	-> 202
    //   #54	-> 216
    //   #55	-> 227
    //   #56	-> 249
    //   #57	-> 280
    //   #58	-> 302
    //   #59	-> 319
    //   #60	-> 345
    //   #61	-> 381
    //   #62	-> 398
    //   #63	-> 411
    //   #64	-> 419
    //   #66	-> 461
    //   #70	-> 497
    //   #71	-> 514
    //   #72	-> 527
    //   #73	-> 535
    //   #75	-> 577
    //   #79	-> 613
    //   #80	-> 626
    //   #81	-> 652
    //   #82	-> 682
    //   #83	-> 693
    //   #84	-> 706
    //   #85	-> 743
    //   #86	-> 780
    //   #87	-> 815
    //   #88	-> 852
    //   #91	-> 863
    //   #92	-> 880
    //   #95	-> 891
    //   #96	-> 904
    //   #97	-> 930
    //   #98	-> 947
    //   #99	-> 960
    //   #101	-> 1003
    //   #102	-> 1016
    //   #104	-> 1056
    //   #105	-> 1073
    //   #106	-> 1097
    //   #108	-> 1105
    //   #109	-> 1134
    //   #115	-> 1155
    //   #116	-> 1172
    //   #117	-> 1185
    //   #118	-> 1206
    //   #119	-> 1223
    //   #120	-> 1236
    //   #124	-> 1263
    //   #125	-> 1298
    //   #126	-> 1318
    //   #128	-> 1324
    //   #129	-> 1341
    //   #130	-> 1358
    //   #131	-> 1373
    //   #133	-> 1382
    //   #134	-> 1403
    //   #135	-> 1420
    //   #136	-> 1433
    //   #137	-> 1462
    //   #138	-> 1475
    //   #139	-> 1502
    //   #140	-> 1507
    //   #141	-> 1515
    //   #143	-> 1523
    //   #144	-> 1527
    //   #145	-> 1547
    //   #146	-> 1575
    //   #147	-> 1585
    //   #148	-> 1595
    //   #149	-> 1605
    //   #150	-> 1615
    //   #151	-> 1630
    //   #152	-> 1640
    //   #155	-> 1650
    //   #156	-> 1673
    //   #157	-> 1696
    //   #158	-> 1719
    //   #159	-> 1769
    //   #160	-> 1782
    //   #161	-> 1814
    //   #162	-> 1819
    //   #163	-> 1839
    //   #165	-> 1846
    //   #166	-> 1850
    //   #167	-> 1860
    //   #168	-> 1870
    //   #169	-> 1880
    //   #170	-> 1890
    //   #171	-> 1900
    //   #172	-> 1910
    //   #173	-> 1925
    //   #174	-> 1935
    //   #177	-> 1945
    //   #178	-> 1974
    //   #179	-> 1987
    //   #180	-> 2002
    //   #181	-> 2010
    //   #182	-> 2036
    //   #183	-> 2062
    //   #184	-> 2088
    //   #185	-> 2145
    //   #186	-> 2165
    //   #187	-> 2194
    //   #188	-> 2229
    //   #189	-> 2249
    //   #193	-> 2257
    //   #194	-> 2261
    //   #195	-> 2269
    //   #196	-> 2277
    //   #197	-> 2287
    //   #198	-> 2297
    //   #199	-> 2307
    //   #200	-> 2317
    //   #201	-> 2332
    //   #202	-> 2342
    //   #206	-> 2352
    //   #207	-> 2369
    //   #209	-> 2380
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   82	32	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   129	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   159	33	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   334	47	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   411	86	33	_level	Lnet/minecraft/world/level/Level;
    //   527	86	33	_level	Lnet/minecraft/world/level/Level;
    //   626	26	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   667	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   721	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   758	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   795	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   830	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   960	40	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1016	40	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1134	21	33	_setval	D
    //   1198	25	33	_level	Lnet/minecraft/world/level/Level;
    //   1236	27	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1278	40	33	_livingEntity51	Lnet/minecraft/world/entity/LivingEntity;
    //   1373	9	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1395	25	33	_level	Lnet/minecraft/world/level/Level;
    //   1433	29	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1475	27	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1630	20	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1527	123	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   1736	25	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1925	20	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1850	95	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   1960	27	35	_livingEntity75	Lnet/minecraft/world/entity/LivingEntity;
    //   2002	8	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2209	40	35	_livingEntity99	Lnet/minecraft/world/entity/LivingEntity;
    //   1814	443	34	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1782	475	33	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2332	20	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2261	91	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	2381	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2381	1	x	D
    //   0	2381	3	y	D
    //   0	2381	5	z	D
    //   0	2381	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2372	8	logic_a	Z
    //   12	2369	9	x_pos	D
    //   15	2366	11	y_pos	D
    //   18	2363	13	z_pos	D
    //   21	2360	15	HP	D
    //   24	2357	17	yaw	D
    //   27	2354	19	pitch	D
    //   30	2351	21	size	D
    //   33	2348	23	dis	D
    //   36	2345	25	y_power	D
    //   39	2342	27	z_power	D
    //   42	2339	29	x_power	D
    //   45	2336	31	speed	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueBodyRepelProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */