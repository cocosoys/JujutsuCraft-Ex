package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AISLOTProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: ldc ''
    //   7: astore_2
    //   8: iconst_0
    //   9: istore_3
    //   10: iconst_0
    //   11: istore #4
    //   13: iconst_0
    //   14: istore #5
    //   16: aconst_null
    //   17: astore #6
    //   19: aconst_null
    //   20: astore #7
    //   22: aconst_null
    //   23: astore #8
    //   25: aconst_null
    //   26: astore #9
    //   28: dconst_0
    //   29: dstore #10
    //   31: dconst_0
    //   32: dstore #12
    //   34: dconst_0
    //   35: dstore #14
    //   37: dconst_0
    //   38: dstore #16
    //   40: dconst_0
    //   41: dstore #18
    //   43: dconst_0
    //   44: dstore #20
    //   46: dconst_0
    //   47: dstore #22
    //   49: dconst_0
    //   50: dstore #24
    //   52: dconst_0
    //   53: dstore #26
    //   55: aload_0
    //   56: aload_1
    //   57: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   60: ifeq -> 6317
    //   63: aload_0
    //   64: aload_1
    //   65: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   68: ldc 'OWNER_UUID'
    //   70: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   73: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   76: astore #6
    //   78: aload_0
    //   79: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   82: getfield DomainExpansionRadius : D
    //   85: ldc2_w 2.0
    //   88: dmul
    //   89: dstore #18
    //   91: aload_1
    //   92: invokevirtual m_20185_ : ()D
    //   95: dstore #10
    //   97: aload_1
    //   98: invokevirtual m_20186_ : ()D
    //   101: aload_1
    //   102: invokevirtual m_20206_ : ()F
    //   105: f2d
    //   106: ldc2_w 0.5
    //   109: dmul
    //   110: dadd
    //   111: dstore #12
    //   113: aload_1
    //   114: invokevirtual m_20189_ : ()D
    //   117: dstore #14
    //   119: aload_1
    //   120: instanceof net/minecraft/world/entity/LivingEntity
    //   123: ifeq -> 147
    //   126: aload_1
    //   127: checkcast net/minecraft/world/entity/LivingEntity
    //   130: astore #28
    //   132: aload #28
    //   134: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
    //   137: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   140: ifeq -> 147
    //   143: iconst_2
    //   144: goto -> 148
    //   147: iconst_1
    //   148: i2d
    //   149: dstore #22
    //   151: aload #6
    //   153: instanceof net/minecraft/world/entity/LivingEntity
    //   156: ifeq -> 6300
    //   159: aload #6
    //   161: checkcast net/minecraft/world/entity/LivingEntity
    //   164: astore #28
    //   166: aload #28
    //   168: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   171: invokevirtual get : ()Ljava/lang/Object;
    //   174: checkcast net/minecraft/world/effect/MobEffect
    //   177: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   180: ifeq -> 6300
    //   183: aload #6
    //   185: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   188: ldc 'Failed'
    //   190: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   193: ifne -> 6331
    //   196: aload_1
    //   197: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   200: ldc 'cnt1'
    //   202: aload_1
    //   203: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   206: ldc 'cnt1'
    //   208: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   211: dconst_1
    //   212: dadd
    //   213: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   216: aload_0
    //   217: aload #6
    //   219: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   222: ldc 'SLOT1'
    //   224: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   227: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   230: astore #7
    //   232: aload_0
    //   233: aload #6
    //   235: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   238: ldc 'SLOT2'
    //   240: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   243: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   246: astore #8
    //   248: aload_0
    //   249: aload #6
    //   251: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   254: ldc 'SLOT3'
    //   256: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   259: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   262: astore #9
    //   264: aload #7
    //   266: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   269: ifne -> 286
    //   272: aload_1
    //   273: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   276: invokevirtual m_5776_ : ()Z
    //   279: ifne -> 286
    //   282: aload_1
    //   283: invokevirtual m_146870_ : ()V
    //   286: aload #8
    //   288: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   291: ifne -> 308
    //   294: aload_1
    //   295: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   298: invokevirtual m_5776_ : ()Z
    //   301: ifne -> 308
    //   304: aload_1
    //   305: invokevirtual m_146870_ : ()V
    //   308: aload #9
    //   310: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   313: ifne -> 330
    //   316: aload_1
    //   317: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   320: invokevirtual m_5776_ : ()Z
    //   323: ifne -> 330
    //   326: aload_1
    //   327: invokevirtual m_146870_ : ()V
    //   330: aload_1
    //   331: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   334: ifeq -> 361
    //   337: aload_1
    //   338: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   341: astore #29
    //   343: aload #29
    //   345: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   348: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_ANIMATION_NAME : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   351: aload_1
    //   352: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   355: invokevirtual getSyncedAnimation : ()Ljava/lang/String;
    //   358: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   361: aload_1
    //   362: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   365: ifeq -> 391
    //   368: aload_1
    //   369: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   372: astore #29
    //   374: aload #29
    //   376: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   379: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_ANIMATION_NAME : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   382: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   385: checkcast java/lang/String
    //   388: goto -> 393
    //   391: ldc ''
    //   393: ldc 'slot'
    //   395: invokevirtual contains : (Ljava/lang/CharSequence;)Z
    //   398: ifne -> 928
    //   401: aload_1
    //   402: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   405: ifeq -> 434
    //   408: aload_1
    //   409: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   412: astore #30
    //   414: aload #30
    //   416: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   419: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_MODE : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   422: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   425: checkcast java/lang/Integer
    //   428: invokevirtual intValue : ()I
    //   431: goto -> 435
    //   434: iconst_0
    //   435: iconst_1
    //   436: if_icmpne -> 463
    //   439: aload_1
    //   440: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   443: ldc 'cnt1'
    //   445: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   448: ldc2_w 20.0
    //   451: dload #22
    //   453: ddiv
    //   454: dcmpl
    //   455: iflt -> 928
    //   458: iconst_1
    //   459: istore_3
    //   460: goto -> 928
    //   463: aload_1
    //   464: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   467: ifeq -> 496
    //   470: aload_1
    //   471: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   474: astore #31
    //   476: aload #31
    //   478: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   481: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_MODE : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   484: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   487: checkcast java/lang/Integer
    //   490: invokevirtual intValue : ()I
    //   493: goto -> 497
    //   496: iconst_0
    //   497: iconst_2
    //   498: if_icmpne -> 525
    //   501: aload_1
    //   502: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   505: ldc 'cnt1'
    //   507: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   510: ldc2_w 30.0
    //   513: dload #22
    //   515: ddiv
    //   516: dcmpl
    //   517: iflt -> 928
    //   520: iconst_1
    //   521: istore_3
    //   522: goto -> 928
    //   525: aload_1
    //   526: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   529: ifeq -> 558
    //   532: aload_1
    //   533: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   536: astore #32
    //   538: aload #32
    //   540: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   543: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_MODE : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   546: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   549: checkcast java/lang/Integer
    //   552: invokevirtual intValue : ()I
    //   555: goto -> 559
    //   558: iconst_0
    //   559: iconst_3
    //   560: if_icmpne -> 928
    //   563: aload_1
    //   564: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   567: ldc 'cnt1'
    //   569: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   572: ldc2_w 30.0
    //   575: dload #22
    //   577: ddiv
    //   578: dcmpl
    //   579: iflt -> 907
    //   582: aload_0
    //   583: instanceof net/minecraft/server/level/ServerLevel
    //   586: ifeq -> 625
    //   589: aload_0
    //   590: checkcast net/minecraft/server/level/ServerLevel
    //   593: astore #33
    //   595: aload #33
    //   597: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_THUNDER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   600: invokevirtual get : ()Ljava/lang/Object;
    //   603: checkcast net/minecraft/core/particles/SimpleParticleType
    //   606: dload #10
    //   608: dload #12
    //   610: dload #14
    //   612: iconst_5
    //   613: dconst_1
    //   614: ldc2_w 2.0
    //   617: dconst_1
    //   618: ldc2_w 0.5
    //   621: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   624: pop
    //   625: iconst_0
    //   626: istore #33
    //   628: iload #33
    //   630: bipush #72
    //   632: if_icmpge -> 907
    //   635: invokestatic random : ()D
    //   638: ldc2_w 0.2
    //   641: dcmpg
    //   642: ifge -> 886
    //   645: aload_1
    //   646: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   649: ldc 'reach_action'
    //   651: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   654: dconst_1
    //   655: dcmpl
    //   656: ifne -> 769
    //   659: aload_0
    //   660: instanceof net/minecraft/server/level/ServerLevel
    //   663: ifeq -> 766
    //   666: aload_0
    //   667: checkcast net/minecraft/server/level/ServerLevel
    //   670: astore #34
    //   672: aload #34
    //   674: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_THUNDER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   677: invokevirtual get : ()Ljava/lang/Object;
    //   680: checkcast net/minecraft/core/particles/SimpleParticleType
    //   683: aload #6
    //   685: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   688: ldc 'x_pos_doma'
    //   690: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   693: dload #16
    //   695: invokestatic sin : (D)D
    //   698: dload #18
    //   700: ldc2_w 0.5
    //   703: dmul
    //   704: ldc2_w 4.0
    //   707: dsub
    //   708: dmul
    //   709: dadd
    //   710: dload #12
    //   712: invokestatic random : ()D
    //   715: ldc2_w 0.5
    //   718: dsub
    //   719: ldc2_w 5.0
    //   722: dmul
    //   723: dadd
    //   724: aload #6
    //   726: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   729: ldc 'z_pos_doma'
    //   731: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   734: dload #16
    //   736: invokestatic cos : (D)D
    //   739: dload #18
    //   741: ldc2_w 0.5
    //   744: dmul
    //   745: ldc2_w 4.0
    //   748: dsub
    //   749: dmul
    //   750: dadd
    //   751: iconst_1
    //   752: ldc2_w 0.1
    //   755: ldc2_w 0.1
    //   758: ldc2_w 0.1
    //   761: dconst_0
    //   762: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   765: pop
    //   766: goto -> 886
    //   769: aload_1
    //   770: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   773: ldc 'reach_action'
    //   775: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   778: ldc2_w 2.0
    //   781: dcmpl
    //   782: ifne -> 886
    //   785: aload_0
    //   786: instanceof net/minecraft/server/level/ServerLevel
    //   789: ifeq -> 886
    //   792: aload_0
    //   793: checkcast net/minecraft/server/level/ServerLevel
    //   796: astore #34
    //   798: aload #34
    //   800: getstatic net/minecraft/core/particles/ParticleTypes.f_123748_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   803: aload #6
    //   805: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   808: ldc 'x_pos_doma'
    //   810: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   813: dload #16
    //   815: invokestatic sin : (D)D
    //   818: dload #18
    //   820: ldc2_w 0.5
    //   823: dmul
    //   824: ldc2_w 4.0
    //   827: dsub
    //   828: dmul
    //   829: dadd
    //   830: dload #12
    //   832: invokestatic random : ()D
    //   835: ldc2_w 0.5
    //   838: dsub
    //   839: ldc2_w 5.0
    //   842: dmul
    //   843: dadd
    //   844: aload #6
    //   846: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   849: ldc 'z_pos_doma'
    //   851: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   854: dload #16
    //   856: invokestatic cos : (D)D
    //   859: dload #18
    //   861: ldc2_w 0.5
    //   864: dmul
    //   865: ldc2_w 4.0
    //   868: dsub
    //   869: dmul
    //   870: dadd
    //   871: iconst_1
    //   872: ldc2_w 0.1
    //   875: ldc2_w 0.1
    //   878: ldc2_w 0.1
    //   881: dconst_0
    //   882: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   885: pop
    //   886: dload #16
    //   888: ldc2_w 10.0
    //   891: invokestatic random : ()D
    //   894: dmul
    //   895: invokestatic toRadians : (D)D
    //   898: dadd
    //   899: dstore #16
    //   901: iinc #33, 1
    //   904: goto -> 628
    //   907: aload_1
    //   908: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   911: ldc 'cnt1'
    //   913: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   916: ldc2_w 60.0
    //   919: dload #22
    //   921: ddiv
    //   922: dcmpl
    //   923: iflt -> 928
    //   926: iconst_1
    //   927: istore_3
    //   928: iload_3
    //   929: ifeq -> 3323
    //   932: aload_0
    //   933: instanceof net/minecraft/world/level/Level
    //   936: ifeq -> 1037
    //   939: aload_0
    //   940: checkcast net/minecraft/world/level/Level
    //   943: astore #29
    //   945: aload #29
    //   947: invokevirtual m_5776_ : ()Z
    //   950: ifne -> 998
    //   953: aload #29
    //   955: aconst_null
    //   956: dload #10
    //   958: dload #12
    //   960: dload #14
    //   962: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   965: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   968: new net/minecraft/resources/ResourceLocation
    //   971: dup
    //   972: ldc 'entity.firework_rocket.blast'
    //   974: invokespecial <init> : (Ljava/lang/String;)V
    //   977: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   982: checkcast net/minecraft/sounds/SoundEvent
    //   985: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   988: ldc_w 5.0
    //   991: fconst_2
    //   992: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   995: goto -> 1037
    //   998: aload #29
    //   1000: dload #10
    //   1002: dload #12
    //   1004: dload #14
    //   1006: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1009: new net/minecraft/resources/ResourceLocation
    //   1012: dup
    //   1013: ldc 'entity.firework_rocket.blast'
    //   1015: invokespecial <init> : (Ljava/lang/String;)V
    //   1018: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1023: checkcast net/minecraft/sounds/SoundEvent
    //   1026: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1029: ldc_w 5.0
    //   1032: fconst_2
    //   1033: iconst_0
    //   1034: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1037: aload_0
    //   1038: instanceof net/minecraft/world/level/Level
    //   1041: ifeq -> 1144
    //   1044: aload_0
    //   1045: checkcast net/minecraft/world/level/Level
    //   1048: astore #29
    //   1050: aload #29
    //   1052: invokevirtual m_5776_ : ()Z
    //   1055: ifne -> 1104
    //   1058: aload #29
    //   1060: aconst_null
    //   1061: dload #10
    //   1063: dload #12
    //   1065: dload #14
    //   1067: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1070: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1073: new net/minecraft/resources/ResourceLocation
    //   1076: dup
    //   1077: ldc_w 'entity.firework_rocket.blast_far'
    //   1080: invokespecial <init> : (Ljava/lang/String;)V
    //   1083: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1088: checkcast net/minecraft/sounds/SoundEvent
    //   1091: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1094: ldc_w 5.0
    //   1097: fconst_2
    //   1098: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1101: goto -> 1144
    //   1104: aload #29
    //   1106: dload #10
    //   1108: dload #12
    //   1110: dload #14
    //   1112: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1115: new net/minecraft/resources/ResourceLocation
    //   1118: dup
    //   1119: ldc_w 'entity.firework_rocket.blast_far'
    //   1122: invokespecial <init> : (Ljava/lang/String;)V
    //   1125: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1130: checkcast net/minecraft/sounds/SoundEvent
    //   1133: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1136: ldc_w 5.0
    //   1139: fconst_2
    //   1140: iconst_0
    //   1141: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1144: aload_0
    //   1145: instanceof net/minecraft/world/level/Level
    //   1148: ifeq -> 1251
    //   1151: aload_0
    //   1152: checkcast net/minecraft/world/level/Level
    //   1155: astore #29
    //   1157: aload #29
    //   1159: invokevirtual m_5776_ : ()Z
    //   1162: ifne -> 1211
    //   1165: aload #29
    //   1167: aconst_null
    //   1168: dload #10
    //   1170: dload #12
    //   1172: dload #14
    //   1174: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1177: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1180: new net/minecraft/resources/ResourceLocation
    //   1183: dup
    //   1184: ldc_w 'block.anvil.place'
    //   1187: invokespecial <init> : (Ljava/lang/String;)V
    //   1190: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1195: checkcast net/minecraft/sounds/SoundEvent
    //   1198: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1201: ldc_w 5.0
    //   1204: fconst_1
    //   1205: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1208: goto -> 1251
    //   1211: aload #29
    //   1213: dload #10
    //   1215: dload #12
    //   1217: dload #14
    //   1219: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1222: new net/minecraft/resources/ResourceLocation
    //   1225: dup
    //   1226: ldc_w 'block.anvil.place'
    //   1229: invokespecial <init> : (Ljava/lang/String;)V
    //   1232: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1237: checkcast net/minecraft/sounds/SoundEvent
    //   1240: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1243: ldc_w 5.0
    //   1246: fconst_1
    //   1247: iconst_0
    //   1248: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1251: aload_0
    //   1252: instanceof net/minecraft/world/level/Level
    //   1255: ifeq -> 1358
    //   1258: aload_0
    //   1259: checkcast net/minecraft/world/level/Level
    //   1262: astore #29
    //   1264: aload #29
    //   1266: invokevirtual m_5776_ : ()Z
    //   1269: ifne -> 1318
    //   1272: aload #29
    //   1274: aconst_null
    //   1275: dload #10
    //   1277: dload #12
    //   1279: dload #14
    //   1281: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1284: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1287: new net/minecraft/resources/ResourceLocation
    //   1290: dup
    //   1291: ldc_w 'jujutsucraft:gacon'
    //   1294: invokespecial <init> : (Ljava/lang/String;)V
    //   1297: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1302: checkcast net/minecraft/sounds/SoundEvent
    //   1305: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1308: ldc_w 5.0
    //   1311: fconst_2
    //   1312: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1315: goto -> 1358
    //   1318: aload #29
    //   1320: dload #10
    //   1322: dload #12
    //   1324: dload #14
    //   1326: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1329: new net/minecraft/resources/ResourceLocation
    //   1332: dup
    //   1333: ldc_w 'jujutsucraft:gacon'
    //   1336: invokespecial <init> : (Ljava/lang/String;)V
    //   1339: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1344: checkcast net/minecraft/sounds/SoundEvent
    //   1347: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1350: ldc_w 5.0
    //   1353: fconst_2
    //   1354: iconst_0
    //   1355: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1358: aload_0
    //   1359: instanceof net/minecraft/server/level/ServerLevel
    //   1362: ifeq -> 1396
    //   1365: aload_0
    //   1366: checkcast net/minecraft/server/level/ServerLevel
    //   1369: astore #29
    //   1371: aload #29
    //   1373: getstatic net/minecraft/core/particles/ParticleTypes.f_123810_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1376: dload #10
    //   1378: dload #12
    //   1380: dload #14
    //   1382: bipush #25
    //   1384: dconst_1
    //   1385: ldc2_w 2.0
    //   1388: dconst_1
    //   1389: ldc2_w 0.05
    //   1392: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1395: pop
    //   1396: aload_0
    //   1397: instanceof net/minecraft/server/level/ServerLevel
    //   1400: ifeq -> 1434
    //   1403: aload_0
    //   1404: checkcast net/minecraft/server/level/ServerLevel
    //   1407: astore #29
    //   1409: aload #29
    //   1411: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1414: dload #10
    //   1416: dload #12
    //   1418: dload #14
    //   1420: bipush #25
    //   1422: dconst_1
    //   1423: ldc2_w 2.0
    //   1426: dconst_1
    //   1427: ldc2_w 0.05
    //   1430: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1433: pop
    //   1434: aload_1
    //   1435: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   1438: ifeq -> 1467
    //   1441: aload_1
    //   1442: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   1445: astore #29
    //   1447: aload #29
    //   1449: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1452: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_MODE : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1455: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1458: checkcast java/lang/Integer
    //   1461: invokevirtual intValue : ()I
    //   1464: goto -> 1468
    //   1467: iconst_0
    //   1468: iconst_1
    //   1469: if_icmpne -> 1627
    //   1472: invokestatic random : ()D
    //   1475: dstore #16
    //   1477: invokestatic random : ()D
    //   1480: ldc2_w 0.5
    //   1483: dcmpg
    //   1484: ifge -> 1544
    //   1487: dload #16
    //   1489: ldc2_w 0.3
    //   1492: dcmpg
    //   1493: ifge -> 1502
    //   1496: dconst_1
    //   1497: dstore #16
    //   1499: goto -> 1583
    //   1502: dload #16
    //   1504: ldc2_w 0.6
    //   1507: dcmpg
    //   1508: ifge -> 1519
    //   1511: ldc2_w 3.0
    //   1514: dstore #16
    //   1516: goto -> 1583
    //   1519: dload #16
    //   1521: ldc2_w 0.9
    //   1524: dcmpg
    //   1525: ifge -> 1536
    //   1528: ldc2_w 5.0
    //   1531: dstore #16
    //   1533: goto -> 1583
    //   1536: ldc2_w 7.0
    //   1539: dstore #16
    //   1541: goto -> 1583
    //   1544: dload #16
    //   1546: ldc2_w 0.33
    //   1549: dcmpg
    //   1550: ifge -> 1561
    //   1553: ldc2_w 2.0
    //   1556: dstore #16
    //   1558: goto -> 1583
    //   1561: dload #16
    //   1563: ldc2_w 0.66
    //   1566: dcmpg
    //   1567: ifge -> 1578
    //   1570: ldc2_w 4.0
    //   1573: dstore #16
    //   1575: goto -> 1583
    //   1578: ldc2_w 6.0
    //   1581: dstore #16
    //   1583: dload #16
    //   1585: invokestatic round : (D)J
    //   1588: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   1593: astore_2
    //   1594: aload_1
    //   1595: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   1598: ifeq -> 1624
    //   1601: aload_1
    //   1602: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   1605: astore #32
    //   1607: aload #32
    //   1609: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1612: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_NUM : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1615: dload #16
    //   1617: d2i
    //   1618: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   1621: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   1624: goto -> 3311
    //   1627: aload_1
    //   1628: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   1631: ifeq -> 1660
    //   1634: aload_1
    //   1635: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   1638: astore #30
    //   1640: aload #30
    //   1642: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1645: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_MODE : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1648: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1651: checkcast java/lang/Integer
    //   1654: invokevirtual intValue : ()I
    //   1657: goto -> 1661
    //   1660: iconst_0
    //   1661: iconst_2
    //   1662: if_icmpne -> 2920
    //   1665: aload #7
    //   1667: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   1670: ifeq -> 1824
    //   1673: aload #7
    //   1675: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   1678: ifeq -> 1708
    //   1681: aload #7
    //   1683: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   1686: astore #32
    //   1688: aload #32
    //   1690: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1693: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_NUM : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1696: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1699: checkcast java/lang/Integer
    //   1702: invokevirtual intValue : ()I
    //   1705: goto -> 1709
    //   1708: iconst_0
    //   1709: ifle -> 1824
    //   1712: aload #7
    //   1714: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   1717: ifeq -> 1748
    //   1720: aload #7
    //   1722: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   1725: astore #33
    //   1727: aload #33
    //   1729: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1732: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_NUM : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1735: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1738: checkcast java/lang/Integer
    //   1741: invokevirtual intValue : ()I
    //   1744: i2f
    //   1745: goto -> 1749
    //   1748: fconst_0
    //   1749: invokestatic round : (F)I
    //   1752: <illegal opcode> makeConcatWithConstants : (I)Ljava/lang/String;
    //   1757: astore_2
    //   1758: aload_1
    //   1759: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   1762: ifeq -> 1821
    //   1765: aload_1
    //   1766: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   1769: astore #33
    //   1771: aload #33
    //   1773: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1776: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_NUM : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1779: aload #7
    //   1781: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   1784: ifeq -> 1814
    //   1787: aload #7
    //   1789: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   1792: astore #34
    //   1794: aload #34
    //   1796: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1799: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_NUM : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1802: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1805: checkcast java/lang/Integer
    //   1808: invokevirtual intValue : ()I
    //   1811: goto -> 1815
    //   1814: iconst_0
    //   1815: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   1818: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   1821: goto -> 1877
    //   1824: invokestatic random : ()D
    //   1827: ldc2_w 7.0
    //   1830: dmul
    //   1831: invokestatic ceil : (D)D
    //   1834: dstore #16
    //   1836: dload #16
    //   1838: invokestatic round : (D)J
    //   1841: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   1846: astore_2
    //   1847: aload_1
    //   1848: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   1851: ifeq -> 1877
    //   1854: aload_1
    //   1855: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   1858: astore #33
    //   1860: aload #33
    //   1862: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1865: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_NUM : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1868: dload #16
    //   1870: d2i
    //   1871: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   1874: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   1877: aload_1
    //   1878: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   1881: ifeq -> 1910
    //   1884: aload_1
    //   1885: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   1888: astore #32
    //   1890: aload #32
    //   1892: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1895: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_NUM : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1898: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1901: checkcast java/lang/Integer
    //   1904: invokevirtual intValue : ()I
    //   1907: goto -> 1911
    //   1910: iconst_0
    //   1911: aload #7
    //   1913: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   1916: ifeq -> 1946
    //   1919: aload #7
    //   1921: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   1924: astore #33
    //   1926: aload #33
    //   1928: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1931: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_NUM : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1934: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1937: checkcast java/lang/Integer
    //   1940: invokevirtual intValue : ()I
    //   1943: goto -> 1947
    //   1946: iconst_0
    //   1947: if_icmpne -> 3311
    //   1950: new net/minecraft/world/phys/Vec3
    //   1953: dup
    //   1954: aload #6
    //   1956: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1959: ldc 'x_pos_doma'
    //   1961: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1964: aload #6
    //   1966: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1969: ldc_w 'y_pos_doma'
    //   1972: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1975: aload #6
    //   1977: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1980: ldc 'z_pos_doma'
    //   1982: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1985: invokespecial <init> : (DDD)V
    //   1988: astore #34
    //   1990: aload_0
    //   1991: ldc net/minecraft/world/entity/Entity
    //   1993: new net/minecraft/world/phys/AABB
    //   1996: dup
    //   1997: aload #34
    //   1999: aload #34
    //   2001: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   2004: dload #18
    //   2006: ldc2_w 2.0
    //   2009: ddiv
    //   2010: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   2013: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   2018: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   2023: astore #35
    //   2025: aload #35
    //   2027: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2032: astore #36
    //   2034: aload #36
    //   2036: invokeinterface hasNext : ()Z
    //   2041: ifeq -> 2166
    //   2044: aload #36
    //   2046: invokeinterface next : ()Ljava/lang/Object;
    //   2051: checkcast net/minecraft/world/entity/Entity
    //   2054: astore #37
    //   2056: aload #37
    //   2058: astore #38
    //   2060: aload #38
    //   2062: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2065: invokevirtual m_5776_ : ()Z
    //   2068: ifne -> 2163
    //   2071: aload #38
    //   2073: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2076: ifnull -> 2163
    //   2079: aload #38
    //   2081: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2084: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2087: new net/minecraft/commands/CommandSourceStack
    //   2090: dup
    //   2091: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2094: aload #38
    //   2096: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2099: aload #38
    //   2101: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2104: aload #38
    //   2106: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2109: instanceof net/minecraft/server/level/ServerLevel
    //   2112: ifeq -> 2126
    //   2115: aload #38
    //   2117: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2120: checkcast net/minecraft/server/level/ServerLevel
    //   2123: goto -> 2127
    //   2126: aconst_null
    //   2127: iconst_4
    //   2128: aload #38
    //   2130: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2133: invokeinterface getString : ()Ljava/lang/String;
    //   2138: aload #38
    //   2140: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2143: aload #38
    //   2145: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2148: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2151: aload #38
    //   2153: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2156: ldc_w 'title @s actionbar {"text":"REACH","color":"light_purple","bold":true}'
    //   2159: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2162: pop
    //   2163: goto -> 2034
    //   2166: invokestatic random : ()D
    //   2169: ldc2_w 0.3
    //   2172: dcmpg
    //   2173: ifge -> 2550
    //   2176: aload #9
    //   2178: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2181: ldc 'reach_action'
    //   2183: dconst_1
    //   2184: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2187: aload_0
    //   2188: instanceof net/minecraft/world/level/Level
    //   2191: ifeq -> 2334
    //   2194: aload_0
    //   2195: checkcast net/minecraft/world/level/Level
    //   2198: astore #34
    //   2200: aload #34
    //   2202: invokevirtual m_5776_ : ()Z
    //   2205: ifne -> 2274
    //   2208: aload #34
    //   2210: aconst_null
    //   2211: aload #9
    //   2213: invokevirtual m_20185_ : ()D
    //   2216: aload #9
    //   2218: invokevirtual m_20186_ : ()D
    //   2221: aload #9
    //   2223: invokevirtual m_20206_ : ()F
    //   2226: f2d
    //   2227: ldc2_w 0.5
    //   2230: dmul
    //   2231: dadd
    //   2232: aload #9
    //   2234: invokevirtual m_20189_ : ()D
    //   2237: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2240: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2243: new net/minecraft/resources/ResourceLocation
    //   2246: dup
    //   2247: ldc_w 'jujutsucraft:electric_shock'
    //   2250: invokespecial <init> : (Ljava/lang/String;)V
    //   2253: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2258: checkcast net/minecraft/sounds/SoundEvent
    //   2261: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2264: ldc_w 5.0
    //   2267: fconst_1
    //   2268: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2271: goto -> 2334
    //   2274: aload #34
    //   2276: aload #9
    //   2278: invokevirtual m_20185_ : ()D
    //   2281: aload #9
    //   2283: invokevirtual m_20186_ : ()D
    //   2286: aload #9
    //   2288: invokevirtual m_20206_ : ()F
    //   2291: f2d
    //   2292: ldc2_w 0.5
    //   2295: dmul
    //   2296: dadd
    //   2297: aload #9
    //   2299: invokevirtual m_20189_ : ()D
    //   2302: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2305: new net/minecraft/resources/ResourceLocation
    //   2308: dup
    //   2309: ldc_w 'jujutsucraft:electric_shock'
    //   2312: invokespecial <init> : (Ljava/lang/String;)V
    //   2315: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2320: checkcast net/minecraft/sounds/SoundEvent
    //   2323: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2326: ldc_w 5.0
    //   2329: fconst_1
    //   2330: iconst_0
    //   2331: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2334: aload_0
    //   2335: instanceof net/minecraft/world/level/Level
    //   2338: ifeq -> 2481
    //   2341: aload_0
    //   2342: checkcast net/minecraft/world/level/Level
    //   2345: astore #34
    //   2347: aload #34
    //   2349: invokevirtual m_5776_ : ()Z
    //   2352: ifne -> 2421
    //   2355: aload #34
    //   2357: aconst_null
    //   2358: aload #9
    //   2360: invokevirtual m_20185_ : ()D
    //   2363: aload #9
    //   2365: invokevirtual m_20186_ : ()D
    //   2368: aload #9
    //   2370: invokevirtual m_20206_ : ()F
    //   2373: f2d
    //   2374: ldc2_w 0.5
    //   2377: dmul
    //   2378: dadd
    //   2379: aload #9
    //   2381: invokevirtual m_20189_ : ()D
    //   2384: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2387: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2390: new net/minecraft/resources/ResourceLocation
    //   2393: dup
    //   2394: ldc_w 'jujutsucraft:electric_shock'
    //   2397: invokespecial <init> : (Ljava/lang/String;)V
    //   2400: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2405: checkcast net/minecraft/sounds/SoundEvent
    //   2408: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2411: ldc_w 5.0
    //   2414: fconst_1
    //   2415: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2418: goto -> 2481
    //   2421: aload #34
    //   2423: aload #9
    //   2425: invokevirtual m_20185_ : ()D
    //   2428: aload #9
    //   2430: invokevirtual m_20186_ : ()D
    //   2433: aload #9
    //   2435: invokevirtual m_20206_ : ()F
    //   2438: f2d
    //   2439: ldc2_w 0.5
    //   2442: dmul
    //   2443: dadd
    //   2444: aload #9
    //   2446: invokevirtual m_20189_ : ()D
    //   2449: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2452: new net/minecraft/resources/ResourceLocation
    //   2455: dup
    //   2456: ldc_w 'jujutsucraft:electric_shock'
    //   2459: invokespecial <init> : (Ljava/lang/String;)V
    //   2462: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2467: checkcast net/minecraft/sounds/SoundEvent
    //   2470: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2473: ldc_w 5.0
    //   2476: fconst_1
    //   2477: iconst_0
    //   2478: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2481: aload_0
    //   2482: instanceof net/minecraft/server/level/ServerLevel
    //   2485: ifeq -> 2547
    //   2488: aload_0
    //   2489: checkcast net/minecraft/server/level/ServerLevel
    //   2492: astore #34
    //   2494: aload #34
    //   2496: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_THUNDER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2499: invokevirtual get : ()Ljava/lang/Object;
    //   2502: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2505: aload #9
    //   2507: invokevirtual m_20185_ : ()D
    //   2510: aload #9
    //   2512: invokevirtual m_20186_ : ()D
    //   2515: aload #9
    //   2517: invokevirtual m_20206_ : ()F
    //   2520: f2d
    //   2521: ldc2_w 0.5
    //   2524: dmul
    //   2525: dadd
    //   2526: aload #9
    //   2528: invokevirtual m_20189_ : ()D
    //   2531: bipush #50
    //   2533: ldc2_w 2.0
    //   2536: ldc2_w 2.0
    //   2539: ldc2_w 2.0
    //   2542: dconst_1
    //   2543: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2546: pop
    //   2547: goto -> 3311
    //   2550: aload #9
    //   2552: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2555: ldc 'reach_action'
    //   2557: ldc2_w 2.0
    //   2560: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2563: aload_0
    //   2564: instanceof net/minecraft/world/level/Level
    //   2567: ifeq -> 2710
    //   2570: aload_0
    //   2571: checkcast net/minecraft/world/level/Level
    //   2574: astore #34
    //   2576: aload #34
    //   2578: invokevirtual m_5776_ : ()Z
    //   2581: ifne -> 2650
    //   2584: aload #34
    //   2586: aconst_null
    //   2587: aload #9
    //   2589: invokevirtual m_20185_ : ()D
    //   2592: aload #9
    //   2594: invokevirtual m_20186_ : ()D
    //   2597: aload #9
    //   2599: invokevirtual m_20206_ : ()F
    //   2602: f2d
    //   2603: ldc2_w 0.5
    //   2606: dmul
    //   2607: dadd
    //   2608: aload #9
    //   2610: invokevirtual m_20189_ : ()D
    //   2613: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2616: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2619: new net/minecraft/resources/ResourceLocation
    //   2622: dup
    //   2623: ldc_w 'item.totem.use'
    //   2626: invokespecial <init> : (Ljava/lang/String;)V
    //   2629: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2634: checkcast net/minecraft/sounds/SoundEvent
    //   2637: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2640: ldc_w 5.0
    //   2643: fconst_1
    //   2644: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2647: goto -> 2710
    //   2650: aload #34
    //   2652: aload #9
    //   2654: invokevirtual m_20185_ : ()D
    //   2657: aload #9
    //   2659: invokevirtual m_20186_ : ()D
    //   2662: aload #9
    //   2664: invokevirtual m_20206_ : ()F
    //   2667: f2d
    //   2668: ldc2_w 0.5
    //   2671: dmul
    //   2672: dadd
    //   2673: aload #9
    //   2675: invokevirtual m_20189_ : ()D
    //   2678: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2681: new net/minecraft/resources/ResourceLocation
    //   2684: dup
    //   2685: ldc_w 'item.totem.use'
    //   2688: invokespecial <init> : (Ljava/lang/String;)V
    //   2691: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2696: checkcast net/minecraft/sounds/SoundEvent
    //   2699: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2702: ldc_w 5.0
    //   2705: fconst_1
    //   2706: iconst_0
    //   2707: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2710: aload_0
    //   2711: instanceof net/minecraft/world/level/Level
    //   2714: ifeq -> 2857
    //   2717: aload_0
    //   2718: checkcast net/minecraft/world/level/Level
    //   2721: astore #34
    //   2723: aload #34
    //   2725: invokevirtual m_5776_ : ()Z
    //   2728: ifne -> 2797
    //   2731: aload #34
    //   2733: aconst_null
    //   2734: aload #9
    //   2736: invokevirtual m_20185_ : ()D
    //   2739: aload #9
    //   2741: invokevirtual m_20186_ : ()D
    //   2744: aload #9
    //   2746: invokevirtual m_20206_ : ()F
    //   2749: f2d
    //   2750: ldc2_w 0.5
    //   2753: dmul
    //   2754: dadd
    //   2755: aload #9
    //   2757: invokevirtual m_20189_ : ()D
    //   2760: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2763: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2766: new net/minecraft/resources/ResourceLocation
    //   2769: dup
    //   2770: ldc_w 'item.totem.use'
    //   2773: invokespecial <init> : (Ljava/lang/String;)V
    //   2776: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2781: checkcast net/minecraft/sounds/SoundEvent
    //   2784: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2787: ldc_w 5.0
    //   2790: fconst_1
    //   2791: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2794: goto -> 2857
    //   2797: aload #34
    //   2799: aload #9
    //   2801: invokevirtual m_20185_ : ()D
    //   2804: aload #9
    //   2806: invokevirtual m_20186_ : ()D
    //   2809: aload #9
    //   2811: invokevirtual m_20206_ : ()F
    //   2814: f2d
    //   2815: ldc2_w 0.5
    //   2818: dmul
    //   2819: dadd
    //   2820: aload #9
    //   2822: invokevirtual m_20189_ : ()D
    //   2825: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2828: new net/minecraft/resources/ResourceLocation
    //   2831: dup
    //   2832: ldc_w 'item.totem.use'
    //   2835: invokespecial <init> : (Ljava/lang/String;)V
    //   2838: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2843: checkcast net/minecraft/sounds/SoundEvent
    //   2846: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2849: ldc_w 5.0
    //   2852: fconst_1
    //   2853: iconst_0
    //   2854: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2857: aload_0
    //   2858: instanceof net/minecraft/server/level/ServerLevel
    //   2861: ifeq -> 2917
    //   2864: aload_0
    //   2865: checkcast net/minecraft/server/level/ServerLevel
    //   2868: astore #34
    //   2870: aload #34
    //   2872: getstatic net/minecraft/core/particles/ParticleTypes.f_123748_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2875: aload #9
    //   2877: invokevirtual m_20185_ : ()D
    //   2880: aload #9
    //   2882: invokevirtual m_20186_ : ()D
    //   2885: aload #9
    //   2887: invokevirtual m_20206_ : ()F
    //   2890: f2d
    //   2891: ldc2_w 0.5
    //   2894: dmul
    //   2895: dadd
    //   2896: aload #9
    //   2898: invokevirtual m_20189_ : ()D
    //   2901: bipush #50
    //   2903: ldc2_w 2.0
    //   2906: ldc2_w 2.0
    //   2909: ldc2_w 2.0
    //   2912: dconst_1
    //   2913: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2916: pop
    //   2917: goto -> 3311
    //   2920: aload_1
    //   2921: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   2924: ifeq -> 2953
    //   2927: aload_1
    //   2928: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   2931: astore #31
    //   2933: aload #31
    //   2935: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   2938: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_MODE : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   2941: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   2944: checkcast java/lang/Integer
    //   2947: invokevirtual intValue : ()I
    //   2950: goto -> 2954
    //   2953: iconst_0
    //   2954: iconst_3
    //   2955: if_icmpne -> 3311
    //   2958: aload #7
    //   2960: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   2963: ifeq -> 3009
    //   2966: aload #7
    //   2968: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   2971: ifeq -> 3002
    //   2974: aload #7
    //   2976: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   2979: astore #32
    //   2981: aload #32
    //   2983: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   2986: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_NUM : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   2989: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   2992: checkcast java/lang/Integer
    //   2995: invokevirtual intValue : ()I
    //   2998: i2f
    //   2999: goto -> 3003
    //   3002: fconst_0
    //   3003: invokestatic round : (F)I
    //   3006: i2d
    //   3007: dstore #20
    //   3009: aload_1
    //   3010: instanceof net/minecraft/world/entity/LivingEntity
    //   3013: ifeq -> 3047
    //   3016: aload_1
    //   3017: checkcast net/minecraft/world/entity/LivingEntity
    //   3020: astore #32
    //   3022: aload #32
    //   3024: getstatic net/minecraft/world/effect/MobEffects.f_19590_ : Lnet/minecraft/world/effect/MobEffect;
    //   3027: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3030: ifeq -> 3047
    //   3033: aload #32
    //   3035: getstatic net/minecraft/world/effect/MobEffects.f_19590_ : Lnet/minecraft/world/effect/MobEffect;
    //   3038: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   3041: invokevirtual m_19564_ : ()I
    //   3044: goto -> 3048
    //   3047: iconst_0
    //   3048: bipush #9
    //   3050: if_icmplt -> 3074
    //   3053: dload #20
    //   3055: dconst_1
    //   3056: dsub
    //   3057: dstore #16
    //   3059: dload #20
    //   3061: dconst_1
    //   3062: dcmpg
    //   3063: ifge -> 3270
    //   3066: ldc2_w 7.0
    //   3069: dstore #16
    //   3071: goto -> 3270
    //   3074: aload_1
    //   3075: instanceof net/minecraft/world/entity/LivingEntity
    //   3078: ifeq -> 3112
    //   3081: aload_1
    //   3082: checkcast net/minecraft/world/entity/LivingEntity
    //   3085: astore #33
    //   3087: aload #33
    //   3089: getstatic net/minecraft/world/effect/MobEffects.f_19621_ : Lnet/minecraft/world/effect/MobEffect;
    //   3092: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3095: ifeq -> 3112
    //   3098: aload #33
    //   3100: getstatic net/minecraft/world/effect/MobEffects.f_19621_ : Lnet/minecraft/world/effect/MobEffect;
    //   3103: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   3106: invokevirtual m_19564_ : ()I
    //   3109: goto -> 3113
    //   3112: iconst_0
    //   3113: bipush #9
    //   3115: if_icmplt -> 3125
    //   3118: dload #20
    //   3120: dstore #16
    //   3122: goto -> 3270
    //   3125: iconst_0
    //   3126: istore #36
    //   3128: iload #36
    //   3130: aload_1
    //   3131: instanceof net/minecraft/world/entity/LivingEntity
    //   3134: ifeq -> 3200
    //   3137: aload_1
    //   3138: checkcast net/minecraft/world/entity/LivingEntity
    //   3141: astore #34
    //   3143: aload #34
    //   3145: getstatic net/minecraft/world/effect/MobEffects.f_19621_ : Lnet/minecraft/world/effect/MobEffect;
    //   3148: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3151: ifeq -> 3200
    //   3154: aload_1
    //   3155: instanceof net/minecraft/world/entity/LivingEntity
    //   3158: ifeq -> 3192
    //   3161: aload_1
    //   3162: checkcast net/minecraft/world/entity/LivingEntity
    //   3165: astore #35
    //   3167: aload #35
    //   3169: getstatic net/minecraft/world/effect/MobEffects.f_19621_ : Lnet/minecraft/world/effect/MobEffect;
    //   3172: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3175: ifeq -> 3192
    //   3178: aload #35
    //   3180: getstatic net/minecraft/world/effect/MobEffects.f_19621_ : Lnet/minecraft/world/effect/MobEffect;
    //   3183: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   3186: invokevirtual m_19564_ : ()I
    //   3189: goto -> 3193
    //   3192: iconst_0
    //   3193: iconst_1
    //   3194: iadd
    //   3195: iconst_2
    //   3196: imul
    //   3197: goto -> 3201
    //   3200: iconst_2
    //   3201: if_icmpge -> 3270
    //   3204: invokestatic random : ()D
    //   3207: ldc2_w 7.0
    //   3210: dmul
    //   3211: invokestatic ceil : (D)D
    //   3214: dstore #16
    //   3216: dload #16
    //   3218: dload #20
    //   3220: dcmpl
    //   3221: ifeq -> 3251
    //   3224: aload_1
    //   3225: instanceof net/minecraft/world/entity/LivingEntity
    //   3228: ifeq -> 3270
    //   3231: aload_1
    //   3232: checkcast net/minecraft/world/entity/LivingEntity
    //   3235: astore #37
    //   3237: aload #37
    //   3239: getstatic net/minecraft/world/effect/MobEffects.f_19621_ : Lnet/minecraft/world/effect/MobEffect;
    //   3242: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3245: ifeq -> 3270
    //   3248: goto -> 3264
    //   3251: invokestatic random : ()D
    //   3254: ldc2_w 0.15
    //   3257: dcmpg
    //   3258: ifge -> 3264
    //   3261: goto -> 3270
    //   3264: iinc #36, 1
    //   3267: goto -> 3128
    //   3270: dload #16
    //   3272: invokestatic round : (D)J
    //   3275: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   3280: astore_2
    //   3281: aload_1
    //   3282: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   3285: ifeq -> 3311
    //   3288: aload_1
    //   3289: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   3292: astore #32
    //   3294: aload #32
    //   3296: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   3299: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_NUM : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   3302: dload #16
    //   3304: d2i
    //   3305: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   3308: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   3311: aload_1
    //   3312: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   3315: ifeq -> 3323
    //   3318: aload_1
    //   3319: aload_2
    //   3320: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   3323: aload_1
    //   3324: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   3327: ifeq -> 3356
    //   3330: aload_1
    //   3331: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   3334: astore #29
    //   3336: aload #29
    //   3338: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   3341: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_MODE : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   3344: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   3347: checkcast java/lang/Integer
    //   3350: invokevirtual intValue : ()I
    //   3353: goto -> 3357
    //   3356: iconst_0
    //   3357: iconst_3
    //   3358: if_icmpne -> 3708
    //   3361: aload_1
    //   3362: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3365: ldc 'cnt1'
    //   3367: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3370: ldc2_w 80.0
    //   3373: dload #22
    //   3375: ddiv
    //   3376: dcmpl
    //   3377: ifne -> 3708
    //   3380: dconst_0
    //   3381: dstore #16
    //   3383: iconst_0
    //   3384: istore #4
    //   3386: aload #7
    //   3388: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   3391: ifeq -> 3436
    //   3394: aload #7
    //   3396: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   3399: ifeq -> 3430
    //   3402: aload #7
    //   3404: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   3407: astore #30
    //   3409: aload #30
    //   3411: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   3414: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_NUM : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   3417: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   3420: checkcast java/lang/Integer
    //   3423: invokevirtual intValue : ()I
    //   3426: i2d
    //   3427: goto -> 3431
    //   3430: dconst_0
    //   3431: dstore #16
    //   3433: iconst_1
    //   3434: istore #4
    //   3436: iload #4
    //   3438: ifeq -> 3498
    //   3441: iconst_0
    //   3442: istore #4
    //   3444: aload #8
    //   3446: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   3449: ifeq -> 3498
    //   3452: dload #16
    //   3454: aload #8
    //   3456: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   3459: ifeq -> 3489
    //   3462: aload #8
    //   3464: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   3467: astore #30
    //   3469: aload #30
    //   3471: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   3474: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_NUM : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   3477: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   3480: checkcast java/lang/Integer
    //   3483: invokevirtual intValue : ()I
    //   3486: goto -> 3490
    //   3489: iconst_0
    //   3490: i2d
    //   3491: dcmpl
    //   3492: ifne -> 3498
    //   3495: iconst_1
    //   3496: istore #4
    //   3498: iload #4
    //   3500: ifeq -> 3560
    //   3503: iconst_0
    //   3504: istore #4
    //   3506: aload #9
    //   3508: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   3511: ifeq -> 3560
    //   3514: dload #16
    //   3516: aload #9
    //   3518: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   3521: ifeq -> 3551
    //   3524: aload #9
    //   3526: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   3529: astore #30
    //   3531: aload #30
    //   3533: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   3536: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_NUM : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   3539: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   3542: checkcast java/lang/Integer
    //   3545: invokevirtual intValue : ()I
    //   3548: goto -> 3552
    //   3551: iconst_0
    //   3552: i2d
    //   3553: dcmpl
    //   3554: ifne -> 3560
    //   3557: iconst_1
    //   3558: istore #4
    //   3560: iload #4
    //   3562: ifeq -> 3708
    //   3565: aload_0
    //   3566: instanceof net/minecraft/world/level/Level
    //   3569: ifeq -> 3672
    //   3572: aload_0
    //   3573: checkcast net/minecraft/world/level/Level
    //   3576: astore #30
    //   3578: aload #30
    //   3580: invokevirtual m_5776_ : ()Z
    //   3583: ifne -> 3632
    //   3586: aload #30
    //   3588: aconst_null
    //   3589: dload #10
    //   3591: dload #12
    //   3593: dload #14
    //   3595: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3598: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3601: new net/minecraft/resources/ResourceLocation
    //   3604: dup
    //   3605: ldc_w 'jujutsucraft:hakari1'
    //   3608: invokespecial <init> : (Ljava/lang/String;)V
    //   3611: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3616: checkcast net/minecraft/sounds/SoundEvent
    //   3619: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3622: ldc_w 5.0
    //   3625: fconst_1
    //   3626: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3629: goto -> 3672
    //   3632: aload #30
    //   3634: dload #10
    //   3636: dload #12
    //   3638: dload #14
    //   3640: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3643: new net/minecraft/resources/ResourceLocation
    //   3646: dup
    //   3647: ldc_w 'jujutsucraft:hakari1'
    //   3650: invokespecial <init> : (Ljava/lang/String;)V
    //   3653: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3658: checkcast net/minecraft/sounds/SoundEvent
    //   3661: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3664: ldc_w 5.0
    //   3667: fconst_1
    //   3668: iconst_0
    //   3669: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3672: aload #7
    //   3674: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3677: ldc_w 'cnt2'
    //   3680: dconst_1
    //   3681: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3684: aload #8
    //   3686: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3689: ldc_w 'cnt2'
    //   3692: dconst_1
    //   3693: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3696: aload #9
    //   3698: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3701: ldc_w 'cnt2'
    //   3704: dconst_1
    //   3705: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3708: aload_1
    //   3709: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3712: ldc_w 'cnt2'
    //   3715: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3718: dconst_0
    //   3719: dcmpl
    //   3720: ifle -> 4700
    //   3723: aload_1
    //   3724: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3727: ldc_w 'cnt2'
    //   3730: aload_1
    //   3731: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3734: ldc_w 'cnt2'
    //   3737: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3740: dconst_1
    //   3741: dadd
    //   3742: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3745: aload_0
    //   3746: instanceof net/minecraft/server/level/ServerLevel
    //   3749: ifeq -> 3781
    //   3752: aload_0
    //   3753: checkcast net/minecraft/server/level/ServerLevel
    //   3756: astore #29
    //   3758: aload #29
    //   3760: getstatic net/minecraft/core/particles/ParticleTypes.f_123810_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   3763: dload #10
    //   3765: dload #12
    //   3767: dload #14
    //   3769: bipush #10
    //   3771: dconst_1
    //   3772: dconst_1
    //   3773: dconst_1
    //   3774: ldc2_w 0.5
    //   3777: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3780: pop
    //   3781: aload_0
    //   3782: instanceof net/minecraft/server/level/ServerLevel
    //   3785: ifeq -> 3816
    //   3788: aload_0
    //   3789: checkcast net/minecraft/server/level/ServerLevel
    //   3792: astore #29
    //   3794: aload #29
    //   3796: getstatic net/minecraft/core/particles/ParticleTypes.f_123815_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   3799: dload #10
    //   3801: dload #12
    //   3803: dload #14
    //   3805: iconst_1
    //   3806: dconst_1
    //   3807: dconst_1
    //   3808: dconst_1
    //   3809: ldc2_w 0.5
    //   3812: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3815: pop
    //   3816: aload_1
    //   3817: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   3820: ifeq -> 3849
    //   3823: aload_1
    //   3824: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   3827: astore #29
    //   3829: aload #29
    //   3831: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   3834: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_MODE : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   3837: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   3840: checkcast java/lang/Integer
    //   3843: invokevirtual intValue : ()I
    //   3846: goto -> 3850
    //   3849: iconst_0
    //   3850: iconst_3
    //   3851: if_icmpne -> 3960
    //   3854: aload #6
    //   3856: instanceof net/minecraft/world/entity/LivingEntity
    //   3859: ifeq -> 3960
    //   3862: aload #6
    //   3864: checkcast net/minecraft/world/entity/LivingEntity
    //   3867: astore #30
    //   3869: aload #30
    //   3871: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3874: invokevirtual m_5776_ : ()Z
    //   3877: ifne -> 3960
    //   3880: aload #30
    //   3882: new net/minecraft/world/effect/MobEffectInstance
    //   3885: dup
    //   3886: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   3889: invokevirtual get : ()Ljava/lang/Object;
    //   3892: checkcast net/minecraft/world/effect/MobEffect
    //   3895: sipush #1200
    //   3898: aload #6
    //   3900: instanceof net/minecraft/world/entity/LivingEntity
    //   3903: ifeq -> 3950
    //   3906: aload #6
    //   3908: checkcast net/minecraft/world/entity/LivingEntity
    //   3911: astore #31
    //   3913: aload #31
    //   3915: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   3918: invokevirtual get : ()Ljava/lang/Object;
    //   3921: checkcast net/minecraft/world/effect/MobEffect
    //   3924: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3927: ifeq -> 3950
    //   3930: aload #31
    //   3932: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   3935: invokevirtual get : ()Ljava/lang/Object;
    //   3938: checkcast net/minecraft/world/effect/MobEffect
    //   3941: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   3944: invokevirtual m_19564_ : ()I
    //   3947: goto -> 3951
    //   3950: iconst_0
    //   3951: iconst_1
    //   3952: iconst_1
    //   3953: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   3956: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   3959: pop
    //   3960: invokestatic random : ()D
    //   3963: ldc2_w 0.05
    //   3966: dcmpg
    //   3967: ifge -> 4448
    //   3970: aload_0
    //   3971: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   3974: getfield DomainExpansionRadius : D
    //   3977: ldc2_w 2.0
    //   3980: dmul
    //   3981: dstore #18
    //   3983: invokestatic random : ()D
    //   3986: ldc2_w 360.0
    //   3989: dmul
    //   3990: invokestatic toRadians : (D)D
    //   3993: dstore #16
    //   3995: invokestatic random : ()D
    //   3998: dload #18
    //   4000: dmul
    //   4001: dload #18
    //   4003: ldc2_w 2.0
    //   4006: ddiv
    //   4007: dsub
    //   4008: dstore #20
    //   4010: aload #6
    //   4012: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4015: ldc 'x_pos_doma'
    //   4017: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4020: dload #16
    //   4022: invokestatic sin : (D)D
    //   4025: dload #20
    //   4027: dmul
    //   4028: dadd
    //   4029: dstore #10
    //   4031: aload #6
    //   4033: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4036: ldc_w 'y_pos_doma'
    //   4039: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4042: ldc2_w 5.0
    //   4045: dadd
    //   4046: dstore #12
    //   4048: aload #6
    //   4050: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4053: ldc 'z_pos_doma'
    //   4055: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4058: dload #16
    //   4060: invokestatic cos : (D)D
    //   4063: dload #20
    //   4065: dmul
    //   4066: dadd
    //   4067: dstore #14
    //   4069: invokestatic random : ()D
    //   4072: ldc2_w 0.25
    //   4075: dcmpg
    //   4076: ifge -> 4167
    //   4079: aload_0
    //   4080: instanceof net/minecraft/server/level/ServerLevel
    //   4083: ifeq -> 4164
    //   4086: aload_0
    //   4087: checkcast net/minecraft/server/level/ServerLevel
    //   4090: astore #29
    //   4092: aload #29
    //   4094: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4097: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   4100: new net/minecraft/commands/CommandSourceStack
    //   4103: dup
    //   4104: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   4107: new net/minecraft/world/phys/Vec3
    //   4110: dup
    //   4111: dload #10
    //   4113: dload #12
    //   4115: dload #14
    //   4117: invokespecial <init> : (DDD)V
    //   4120: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   4123: aload #29
    //   4125: iconst_4
    //   4126: ldc ''
    //   4128: ldc ''
    //   4130: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   4133: aload #29
    //   4135: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4138: aconst_null
    //   4139: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   4142: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   4145: invokestatic random : ()D
    //   4148: ldc2_w 4.0
    //   4151: dmul
    //   4152: invokestatic round : (D)J
    //   4155: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   4160: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   4163: pop
    //   4164: goto -> 4448
    //   4167: invokestatic random : ()D
    //   4170: ldc2_w 0.25
    //   4173: dcmpg
    //   4174: ifge -> 4265
    //   4177: aload_0
    //   4178: instanceof net/minecraft/server/level/ServerLevel
    //   4181: ifeq -> 4262
    //   4184: aload_0
    //   4185: checkcast net/minecraft/server/level/ServerLevel
    //   4188: astore #29
    //   4190: aload #29
    //   4192: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4195: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   4198: new net/minecraft/commands/CommandSourceStack
    //   4201: dup
    //   4202: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   4205: new net/minecraft/world/phys/Vec3
    //   4208: dup
    //   4209: dload #10
    //   4211: dload #12
    //   4213: dload #14
    //   4215: invokespecial <init> : (DDD)V
    //   4218: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   4221: aload #29
    //   4223: iconst_4
    //   4224: ldc ''
    //   4226: ldc ''
    //   4228: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   4231: aload #29
    //   4233: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4236: aconst_null
    //   4237: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   4240: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   4243: invokestatic random : ()D
    //   4246: ldc2_w 4.0
    //   4249: dmul
    //   4250: invokestatic round : (D)J
    //   4253: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   4258: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   4261: pop
    //   4262: goto -> 4448
    //   4265: invokestatic random : ()D
    //   4268: ldc2_w 0.25
    //   4271: dcmpg
    //   4272: ifge -> 4363
    //   4275: aload_0
    //   4276: instanceof net/minecraft/server/level/ServerLevel
    //   4279: ifeq -> 4360
    //   4282: aload_0
    //   4283: checkcast net/minecraft/server/level/ServerLevel
    //   4286: astore #29
    //   4288: aload #29
    //   4290: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4293: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   4296: new net/minecraft/commands/CommandSourceStack
    //   4299: dup
    //   4300: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   4303: new net/minecraft/world/phys/Vec3
    //   4306: dup
    //   4307: dload #10
    //   4309: dload #12
    //   4311: dload #14
    //   4313: invokespecial <init> : (DDD)V
    //   4316: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   4319: aload #29
    //   4321: iconst_4
    //   4322: ldc ''
    //   4324: ldc ''
    //   4326: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   4329: aload #29
    //   4331: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4334: aconst_null
    //   4335: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   4338: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   4341: invokestatic random : ()D
    //   4344: ldc2_w 4.0
    //   4347: dmul
    //   4348: invokestatic round : (D)J
    //   4351: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   4356: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   4359: pop
    //   4360: goto -> 4448
    //   4363: aload_0
    //   4364: instanceof net/minecraft/server/level/ServerLevel
    //   4367: ifeq -> 4448
    //   4370: aload_0
    //   4371: checkcast net/minecraft/server/level/ServerLevel
    //   4374: astore #29
    //   4376: aload #29
    //   4378: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4381: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   4384: new net/minecraft/commands/CommandSourceStack
    //   4387: dup
    //   4388: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   4391: new net/minecraft/world/phys/Vec3
    //   4394: dup
    //   4395: dload #10
    //   4397: dload #12
    //   4399: dload #14
    //   4401: invokespecial <init> : (DDD)V
    //   4404: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   4407: aload #29
    //   4409: iconst_4
    //   4410: ldc ''
    //   4412: ldc ''
    //   4414: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   4417: aload #29
    //   4419: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4422: aconst_null
    //   4423: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   4426: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   4429: invokestatic random : ()D
    //   4432: ldc2_w 4.0
    //   4435: dmul
    //   4436: invokestatic round : (D)J
    //   4439: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   4444: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   4447: pop
    //   4448: aload_1
    //   4449: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4452: ldc_w 'cnt2'
    //   4455: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4458: ldc2_w 50.0
    //   4461: dcmpl
    //   4462: iflt -> 6331
    //   4465: aload_1
    //   4466: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   4469: ifeq -> 4498
    //   4472: aload_1
    //   4473: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   4476: astore #29
    //   4478: aload #29
    //   4480: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   4483: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_MODE : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   4486: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   4489: checkcast java/lang/Integer
    //   4492: invokevirtual intValue : ()I
    //   4495: goto -> 4499
    //   4498: iconst_0
    //   4499: iconst_3
    //   4500: if_icmpne -> 4683
    //   4503: aload_1
    //   4504: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   4507: ifeq -> 4536
    //   4510: aload_1
    //   4511: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   4514: astore #30
    //   4516: aload #30
    //   4518: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   4521: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_NUM : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   4524: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   4527: checkcast java/lang/Integer
    //   4530: invokevirtual intValue : ()I
    //   4533: goto -> 4537
    //   4536: iconst_0
    //   4537: iconst_2
    //   4538: irem
    //   4539: iconst_1
    //   4540: if_icmpne -> 4560
    //   4543: aload #6
    //   4545: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4548: ldc_w 'mode_hakari'
    //   4551: ldc2_w 2.0
    //   4554: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4557: goto -> 4599
    //   4560: invokestatic random : ()D
    //   4563: ldc2_w 0.5
    //   4566: dcmpg
    //   4567: ifge -> 4585
    //   4570: aload #6
    //   4572: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4575: ldc_w 'mode_hakari'
    //   4578: dconst_1
    //   4579: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4582: goto -> 4599
    //   4585: aload #6
    //   4587: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4590: ldc_w 'mode_hakari'
    //   4593: ldc2_w 40.0
    //   4596: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4599: aload #6
    //   4601: instanceof net/minecraft/world/entity/LivingEntity
    //   4604: ifeq -> 4653
    //   4607: aload #6
    //   4609: checkcast net/minecraft/world/entity/LivingEntity
    //   4612: astore #30
    //   4614: aload #30
    //   4616: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4619: invokevirtual m_5776_ : ()Z
    //   4622: ifne -> 4653
    //   4625: aload #30
    //   4627: new net/minecraft/world/effect/MobEffectInstance
    //   4630: dup
    //   4631: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.JACKPOT : Lnet/minecraftforge/registries/RegistryObject;
    //   4634: invokevirtual get : ()Ljava/lang/Object;
    //   4637: checkcast net/minecraft/world/effect/MobEffect
    //   4640: sipush #1800
    //   4643: iconst_0
    //   4644: iconst_1
    //   4645: iconst_1
    //   4646: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   4649: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   4652: pop
    //   4653: aload #6
    //   4655: instanceof net/minecraft/world/entity/LivingEntity
    //   4658: ifeq -> 4683
    //   4661: aload #6
    //   4663: checkcast net/minecraft/world/entity/LivingEntity
    //   4666: astore #30
    //   4668: aload #30
    //   4670: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   4673: invokevirtual get : ()Ljava/lang/Object;
    //   4676: checkcast net/minecraft/world/effect/MobEffect
    //   4679: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4682: pop
    //   4683: aload_1
    //   4684: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4687: invokevirtual m_5776_ : ()Z
    //   4690: ifne -> 6331
    //   4693: aload_1
    //   4694: invokevirtual m_146870_ : ()V
    //   4697: goto -> 6331
    //   4700: aload_1
    //   4701: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4704: ldc 'cnt1'
    //   4706: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4709: ldc2_w 80.0
    //   4712: dload #22
    //   4714: ddiv
    //   4715: ldc2_w 50.0
    //   4718: invokestatic max : (DD)D
    //   4721: dcmpl
    //   4722: iflt -> 6331
    //   4725: aload_1
    //   4726: instanceof net/minecraft/world/entity/LivingEntity
    //   4729: ifeq -> 4763
    //   4732: aload_1
    //   4733: checkcast net/minecraft/world/entity/LivingEntity
    //   4736: astore #29
    //   4738: aload #29
    //   4740: getstatic net/minecraft/world/effect/MobEffects.f_19590_ : Lnet/minecraft/world/effect/MobEffect;
    //   4743: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4746: ifeq -> 4763
    //   4749: aload #29
    //   4751: getstatic net/minecraft/world/effect/MobEffects.f_19590_ : Lnet/minecraft/world/effect/MobEffect;
    //   4754: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   4757: invokevirtual m_19564_ : ()I
    //   4760: goto -> 4764
    //   4763: iconst_0
    //   4764: bipush #9
    //   4766: if_icmplt -> 6173
    //   4769: invokestatic random : ()D
    //   4772: dconst_0
    //   4773: dcmpl
    //   4774: ifle -> 6173
    //   4777: aload_1
    //   4778: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4781: ldc 'cnt1'
    //   4783: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4786: ldc2_w 100.0
    //   4789: dload #22
    //   4791: ddiv
    //   4792: ldc2_w 50.0
    //   4795: invokestatic max : (DD)D
    //   4798: dcmpl
    //   4799: iflt -> 6331
    //   4802: aload_1
    //   4803: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   4806: ifeq -> 4835
    //   4809: aload_1
    //   4810: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   4813: astore #30
    //   4815: aload #30
    //   4817: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   4820: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_MODE : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   4823: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   4826: checkcast java/lang/Integer
    //   4829: invokevirtual intValue : ()I
    //   4832: goto -> 4836
    //   4835: iconst_0
    //   4836: iconst_3
    //   4837: if_icmpne -> 5201
    //   4840: aload #6
    //   4842: invokevirtual m_6084_ : ()Z
    //   4845: ifeq -> 5201
    //   4848: aload_0
    //   4849: instanceof net/minecraft/world/level/Level
    //   4852: ifeq -> 4991
    //   4855: aload_0
    //   4856: checkcast net/minecraft/world/level/Level
    //   4859: astore #31
    //   4861: aload #31
    //   4863: invokevirtual m_5776_ : ()Z
    //   4866: ifne -> 4933
    //   4869: aload #31
    //   4871: aconst_null
    //   4872: aload #6
    //   4874: invokevirtual m_20185_ : ()D
    //   4877: aload #6
    //   4879: invokevirtual m_20186_ : ()D
    //   4882: aload #6
    //   4884: invokevirtual m_20206_ : ()F
    //   4887: f2d
    //   4888: ldc2_w 0.5
    //   4891: dmul
    //   4892: dadd
    //   4893: aload #6
    //   4895: invokevirtual m_20189_ : ()D
    //   4898: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   4901: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4904: new net/minecraft/resources/ResourceLocation
    //   4907: dup
    //   4908: ldc_w 'jujutsucraft:glass_crash'
    //   4911: invokespecial <init> : (Ljava/lang/String;)V
    //   4914: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4919: checkcast net/minecraft/sounds/SoundEvent
    //   4922: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4925: fconst_1
    //   4926: fconst_1
    //   4927: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   4930: goto -> 4991
    //   4933: aload #31
    //   4935: aload #6
    //   4937: invokevirtual m_20185_ : ()D
    //   4940: aload #6
    //   4942: invokevirtual m_20186_ : ()D
    //   4945: aload #6
    //   4947: invokevirtual m_20206_ : ()F
    //   4950: f2d
    //   4951: ldc2_w 0.5
    //   4954: dmul
    //   4955: dadd
    //   4956: aload #6
    //   4958: invokevirtual m_20189_ : ()D
    //   4961: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4964: new net/minecraft/resources/ResourceLocation
    //   4967: dup
    //   4968: ldc_w 'jujutsucraft:glass_crash'
    //   4971: invokespecial <init> : (Ljava/lang/String;)V
    //   4974: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4979: checkcast net/minecraft/sounds/SoundEvent
    //   4982: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4985: fconst_1
    //   4986: fconst_1
    //   4987: iconst_0
    //   4988: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   4991: aload_0
    //   4992: instanceof net/minecraft/server/level/ServerLevel
    //   4995: ifeq -> 5059
    //   4998: aload_0
    //   4999: checkcast net/minecraft/server/level/ServerLevel
    //   5002: astore #31
    //   5004: aload #31
    //   5006: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BROKEN_GLASS : Lnet/minecraftforge/registries/RegistryObject;
    //   5009: invokevirtual get : ()Ljava/lang/Object;
    //   5012: checkcast net/minecraft/core/particles/SimpleParticleType
    //   5015: aload #6
    //   5017: invokevirtual m_20185_ : ()D
    //   5020: aload #6
    //   5022: invokevirtual m_20186_ : ()D
    //   5025: aload #6
    //   5027: invokevirtual m_20206_ : ()F
    //   5030: f2d
    //   5031: ldc2_w 0.5
    //   5034: dmul
    //   5035: dadd
    //   5036: aload #6
    //   5038: invokevirtual m_20189_ : ()D
    //   5041: bipush #50
    //   5043: ldc2_w 2.0
    //   5046: ldc2_w 2.0
    //   5049: ldc2_w 2.0
    //   5052: ldc2_w 0.25
    //   5055: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   5058: pop
    //   5059: aload_0
    //   5060: instanceof net/minecraft/server/level/ServerLevel
    //   5063: ifeq -> 5121
    //   5066: aload_0
    //   5067: checkcast net/minecraft/server/level/ServerLevel
    //   5070: astore #31
    //   5072: aload #31
    //   5074: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BROKEN_GLASS_SMALL : Lnet/minecraftforge/registries/RegistryObject;
    //   5077: invokevirtual get : ()Ljava/lang/Object;
    //   5080: checkcast net/minecraft/core/particles/SimpleParticleType
    //   5083: aload #6
    //   5085: invokevirtual m_20185_ : ()D
    //   5088: aload #6
    //   5090: invokevirtual m_20186_ : ()D
    //   5093: aload #6
    //   5095: invokevirtual m_20206_ : ()F
    //   5098: f2d
    //   5099: ldc2_w 0.5
    //   5102: dmul
    //   5103: dadd
    //   5104: aload #6
    //   5106: invokevirtual m_20189_ : ()D
    //   5109: bipush #50
    //   5111: dconst_1
    //   5112: dconst_1
    //   5113: dconst_1
    //   5114: ldc2_w 0.25
    //   5117: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   5120: pop
    //   5121: aload #6
    //   5123: instanceof net/minecraft/world/entity/LivingEntity
    //   5126: ifeq -> 5201
    //   5129: aload #6
    //   5131: checkcast net/minecraft/world/entity/LivingEntity
    //   5134: astore #31
    //   5136: aload #31
    //   5138: aload #6
    //   5140: instanceof net/minecraft/world/entity/LivingEntity
    //   5143: ifeq -> 5161
    //   5146: aload #6
    //   5148: checkcast net/minecraft/world/entity/LivingEntity
    //   5151: astore #32
    //   5153: aload #32
    //   5155: invokevirtual m_21223_ : ()F
    //   5158: goto -> 5164
    //   5161: ldc_w -1.0
    //   5164: f2d
    //   5165: aload #6
    //   5167: instanceof net/minecraft/world/entity/LivingEntity
    //   5170: ifeq -> 5188
    //   5173: aload #6
    //   5175: checkcast net/minecraft/world/entity/LivingEntity
    //   5178: astore #33
    //   5180: aload #33
    //   5182: invokevirtual m_21233_ : ()F
    //   5185: goto -> 5191
    //   5188: ldc_w -1.0
    //   5191: f2d
    //   5192: ldc2_w 0.5
    //   5195: dmul
    //   5196: dadd
    //   5197: d2f
    //   5198: invokevirtual m_21153_ : (F)V
    //   5201: aload_0
    //   5202: instanceof net/minecraft/server/level/ServerLevel
    //   5205: ifeq -> 5245
    //   5208: aload_0
    //   5209: checkcast net/minecraft/server/level/ServerLevel
    //   5212: astore #30
    //   5214: aload #30
    //   5216: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BROKEN_GLASS : Lnet/minecraftforge/registries/RegistryObject;
    //   5219: invokevirtual get : ()Ljava/lang/Object;
    //   5222: checkcast net/minecraft/core/particles/SimpleParticleType
    //   5225: dload #10
    //   5227: dload #12
    //   5229: dload #14
    //   5231: bipush #20
    //   5233: dconst_1
    //   5234: ldc2_w 2.0
    //   5237: dconst_1
    //   5238: ldc2_w 0.25
    //   5241: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   5244: pop
    //   5245: aload_0
    //   5246: instanceof net/minecraft/server/level/ServerLevel
    //   5249: ifeq -> 5289
    //   5252: aload_0
    //   5253: checkcast net/minecraft/server/level/ServerLevel
    //   5256: astore #30
    //   5258: aload #30
    //   5260: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BROKEN_GLASS_SMALL : Lnet/minecraftforge/registries/RegistryObject;
    //   5263: invokevirtual get : ()Ljava/lang/Object;
    //   5266: checkcast net/minecraft/core/particles/SimpleParticleType
    //   5269: dload #10
    //   5271: dload #12
    //   5273: dload #14
    //   5275: bipush #40
    //   5277: dconst_1
    //   5278: ldc2_w 2.0
    //   5281: dconst_1
    //   5282: ldc2_w 0.25
    //   5285: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   5288: pop
    //   5289: aload_1
    //   5290: invokevirtual m_20185_ : ()D
    //   5293: dstore #10
    //   5295: aload_1
    //   5296: invokevirtual m_20186_ : ()D
    //   5299: dstore #12
    //   5301: aload_1
    //   5302: invokevirtual m_20189_ : ()D
    //   5305: dstore #14
    //   5307: aload_0
    //   5308: instanceof net/minecraft/world/level/Level
    //   5311: ifeq -> 5414
    //   5314: aload_0
    //   5315: checkcast net/minecraft/world/level/Level
    //   5318: astore #30
    //   5320: aload #30
    //   5322: invokevirtual m_5776_ : ()Z
    //   5325: ifne -> 5374
    //   5328: aload #30
    //   5330: aconst_null
    //   5331: dload #10
    //   5333: dload #12
    //   5335: dload #14
    //   5337: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   5340: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   5343: new net/minecraft/resources/ResourceLocation
    //   5346: dup
    //   5347: ldc_w 'jujutsucraft:glass_crash'
    //   5350: invokespecial <init> : (Ljava/lang/String;)V
    //   5353: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   5358: checkcast net/minecraft/sounds/SoundEvent
    //   5361: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   5364: ldc_w 5.0
    //   5367: fconst_1
    //   5368: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   5371: goto -> 5414
    //   5374: aload #30
    //   5376: dload #10
    //   5378: dload #12
    //   5380: dload #14
    //   5382: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   5385: new net/minecraft/resources/ResourceLocation
    //   5388: dup
    //   5389: ldc_w 'jujutsucraft:glass_crash'
    //   5392: invokespecial <init> : (Ljava/lang/String;)V
    //   5395: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   5400: checkcast net/minecraft/sounds/SoundEvent
    //   5403: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   5406: ldc_w 5.0
    //   5409: fconst_1
    //   5410: iconst_0
    //   5411: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   5414: aload_0
    //   5415: instanceof net/minecraft/world/level/Level
    //   5418: ifeq -> 5521
    //   5421: aload_0
    //   5422: checkcast net/minecraft/world/level/Level
    //   5425: astore #30
    //   5427: aload #30
    //   5429: invokevirtual m_5776_ : ()Z
    //   5432: ifne -> 5481
    //   5435: aload #30
    //   5437: aconst_null
    //   5438: dload #10
    //   5440: dload #12
    //   5442: dload #14
    //   5444: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   5447: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   5450: new net/minecraft/resources/ResourceLocation
    //   5453: dup
    //   5454: ldc_w 'jujutsucraft:gacon'
    //   5457: invokespecial <init> : (Ljava/lang/String;)V
    //   5460: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   5465: checkcast net/minecraft/sounds/SoundEvent
    //   5468: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   5471: ldc_w 5.0
    //   5474: fconst_1
    //   5475: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   5478: goto -> 5521
    //   5481: aload #30
    //   5483: dload #10
    //   5485: dload #12
    //   5487: dload #14
    //   5489: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   5492: new net/minecraft/resources/ResourceLocation
    //   5495: dup
    //   5496: ldc_w 'jujutsucraft:gacon'
    //   5499: invokespecial <init> : (Ljava/lang/String;)V
    //   5502: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   5507: checkcast net/minecraft/sounds/SoundEvent
    //   5510: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   5513: ldc_w 5.0
    //   5516: fconst_1
    //   5517: iconst_0
    //   5518: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   5521: aload_0
    //   5522: instanceof net/minecraft/server/level/ServerLevel
    //   5525: ifeq -> 6156
    //   5528: aload_0
    //   5529: checkcast net/minecraft/server/level/ServerLevel
    //   5532: astore #30
    //   5534: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.SLOT : Lnet/minecraftforge/registries/RegistryObject;
    //   5537: invokevirtual get : ()Ljava/lang/Object;
    //   5540: checkcast net/minecraft/world/entity/EntityType
    //   5543: aload #30
    //   5545: aconst_null
    //   5546: aconst_null
    //   5547: dload #10
    //   5549: dload #12
    //   5551: dload #14
    //   5553: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   5556: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   5559: iconst_0
    //   5560: iconst_0
    //   5561: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   5564: astore #31
    //   5566: aload #31
    //   5568: ifnull -> 6156
    //   5571: aload #31
    //   5573: aload_0
    //   5574: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   5579: invokeinterface m_188501_ : ()F
    //   5584: ldc_w 360.0
    //   5587: fmul
    //   5588: invokevirtual m_146922_ : (F)V
    //   5591: aload #31
    //   5593: astore #32
    //   5595: aload #32
    //   5597: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   5600: invokevirtual m_5776_ : ()Z
    //   5603: ifne -> 5698
    //   5606: aload #32
    //   5608: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   5611: ifnull -> 5698
    //   5614: aload #32
    //   5616: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   5619: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   5622: new net/minecraft/commands/CommandSourceStack
    //   5625: dup
    //   5626: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   5629: aload #32
    //   5631: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   5634: aload #32
    //   5636: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   5639: aload #32
    //   5641: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   5644: instanceof net/minecraft/server/level/ServerLevel
    //   5647: ifeq -> 5661
    //   5650: aload #32
    //   5652: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   5655: checkcast net/minecraft/server/level/ServerLevel
    //   5658: goto -> 5662
    //   5661: aconst_null
    //   5662: iconst_4
    //   5663: aload #32
    //   5665: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   5668: invokeinterface getString : ()Ljava/lang/String;
    //   5673: aload #32
    //   5675: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   5678: aload #32
    //   5680: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   5683: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   5686: aload #32
    //   5688: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   5691: ldc_w 'data merge entity @s {NoAI:1b,Invulnerable:1b}'
    //   5694: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   5697: pop
    //   5698: aload #31
    //   5700: astore #32
    //   5702: aload #32
    //   5704: aload_1
    //   5705: invokevirtual m_146908_ : ()F
    //   5708: invokevirtual m_146922_ : (F)V
    //   5711: aload #32
    //   5713: fconst_0
    //   5714: invokevirtual m_146926_ : (F)V
    //   5717: aload #32
    //   5719: aload #32
    //   5721: invokevirtual m_146908_ : ()F
    //   5724: invokevirtual m_5618_ : (F)V
    //   5727: aload #32
    //   5729: aload #32
    //   5731: invokevirtual m_146908_ : ()F
    //   5734: invokevirtual m_5616_ : (F)V
    //   5737: aload #32
    //   5739: aload #32
    //   5741: invokevirtual m_146908_ : ()F
    //   5744: putfield f_19859_ : F
    //   5747: aload #32
    //   5749: aload #32
    //   5751: invokevirtual m_146909_ : ()F
    //   5754: putfield f_19860_ : F
    //   5757: aload #32
    //   5759: instanceof net/minecraft/world/entity/LivingEntity
    //   5762: ifeq -> 5792
    //   5765: aload #32
    //   5767: checkcast net/minecraft/world/entity/LivingEntity
    //   5770: astore #33
    //   5772: aload #33
    //   5774: aload #33
    //   5776: invokevirtual m_146908_ : ()F
    //   5779: putfield f_20884_ : F
    //   5782: aload #33
    //   5784: aload #33
    //   5786: invokevirtual m_146908_ : ()F
    //   5789: putfield f_20886_ : F
    //   5792: aload #31
    //   5794: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5797: ldc_w 'NameRanged_ranged'
    //   5800: aload_1
    //   5801: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5804: ldc_w 'NameRanged_ranged'
    //   5807: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5810: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   5813: aload #31
    //   5815: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5818: ldc 'cnt1'
    //   5820: ldc2_w -20.0
    //   5823: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   5826: aload #31
    //   5828: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5831: ldc 'OWNER_UUID'
    //   5833: aload_1
    //   5834: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5837: ldc 'OWNER_UUID'
    //   5839: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   5842: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   5845: aload #31
    //   5847: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   5850: ifeq -> 5908
    //   5853: aload #31
    //   5855: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   5858: astore #32
    //   5860: aload #32
    //   5862: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   5865: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_MODE : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   5868: aload_1
    //   5869: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   5872: ifeq -> 5901
    //   5875: aload_1
    //   5876: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   5879: astore #33
    //   5881: aload #33
    //   5883: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   5886: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_MODE : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   5889: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   5892: checkcast java/lang/Integer
    //   5895: invokevirtual intValue : ()I
    //   5898: goto -> 5902
    //   5901: iconst_0
    //   5902: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   5905: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   5908: aload #6
    //   5910: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5913: aload_1
    //   5914: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   5917: ifeq -> 5947
    //   5920: aload_1
    //   5921: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   5924: astore #32
    //   5926: aload #32
    //   5928: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   5931: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_MODE : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   5934: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   5937: checkcast java/lang/Integer
    //   5940: invokevirtual intValue : ()I
    //   5943: i2f
    //   5944: goto -> 5948
    //   5947: fconst_0
    //   5948: invokestatic round : (F)I
    //   5951: <illegal opcode> makeConcatWithConstants : (I)Ljava/lang/String;
    //   5956: aload #31
    //   5958: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   5961: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   5964: aload_1
    //   5965: instanceof net/minecraft/world/entity/LivingEntity
    //   5968: ifeq -> 6002
    //   5971: aload_1
    //   5972: checkcast net/minecraft/world/entity/LivingEntity
    //   5975: astore #32
    //   5977: aload #32
    //   5979: getstatic net/minecraft/world/effect/MobEffects.f_19590_ : Lnet/minecraft/world/effect/MobEffect;
    //   5982: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   5985: ifeq -> 6002
    //   5988: aload #32
    //   5990: getstatic net/minecraft/world/effect/MobEffects.f_19590_ : Lnet/minecraft/world/effect/MobEffect;
    //   5993: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   5996: invokevirtual m_19564_ : ()I
    //   5999: goto -> 6003
    //   6002: iconst_0
    //   6003: bipush #9
    //   6005: if_icmple -> 6099
    //   6008: aload #31
    //   6010: instanceof net/minecraft/world/entity/LivingEntity
    //   6013: ifeq -> 6096
    //   6016: aload #31
    //   6018: checkcast net/minecraft/world/entity/LivingEntity
    //   6021: astore #33
    //   6023: aload #33
    //   6025: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   6028: invokevirtual m_5776_ : ()Z
    //   6031: ifne -> 6096
    //   6034: aload #33
    //   6036: new net/minecraft/world/effect/MobEffectInstance
    //   6039: dup
    //   6040: getstatic net/minecraft/world/effect/MobEffects.f_19590_ : Lnet/minecraft/world/effect/MobEffect;
    //   6043: ldc_w 2147483647
    //   6046: aload_1
    //   6047: instanceof net/minecraft/world/entity/LivingEntity
    //   6050: ifeq -> 6084
    //   6053: aload_1
    //   6054: checkcast net/minecraft/world/entity/LivingEntity
    //   6057: astore #34
    //   6059: aload #34
    //   6061: getstatic net/minecraft/world/effect/MobEffects.f_19590_ : Lnet/minecraft/world/effect/MobEffect;
    //   6064: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   6067: ifeq -> 6084
    //   6070: aload #34
    //   6072: getstatic net/minecraft/world/effect/MobEffects.f_19590_ : Lnet/minecraft/world/effect/MobEffect;
    //   6075: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   6078: invokevirtual m_19564_ : ()I
    //   6081: goto -> 6085
    //   6084: iconst_0
    //   6085: iconst_1
    //   6086: isub
    //   6087: iconst_0
    //   6088: iconst_0
    //   6089: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   6092: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   6095: pop
    //   6096: goto -> 6148
    //   6099: aload #31
    //   6101: instanceof net/minecraft/world/entity/LivingEntity
    //   6104: ifeq -> 6148
    //   6107: aload #31
    //   6109: checkcast net/minecraft/world/entity/LivingEntity
    //   6112: astore #33
    //   6114: aload #33
    //   6116: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   6119: invokevirtual m_5776_ : ()Z
    //   6122: ifne -> 6148
    //   6125: aload #33
    //   6127: new net/minecraft/world/effect/MobEffectInstance
    //   6130: dup
    //   6131: getstatic net/minecraft/world/effect/MobEffects.f_19621_ : Lnet/minecraft/world/effect/MobEffect;
    //   6134: ldc_w 2147483647
    //   6137: bipush #29
    //   6139: iconst_0
    //   6140: iconst_0
    //   6141: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   6144: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   6147: pop
    //   6148: aload #30
    //   6150: aload #31
    //   6152: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   6155: pop
    //   6156: aload_1
    //   6157: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   6160: invokevirtual m_5776_ : ()Z
    //   6163: ifne -> 6331
    //   6166: aload_1
    //   6167: invokevirtual m_146870_ : ()V
    //   6170: goto -> 6331
    //   6173: aload_1
    //   6174: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   6177: ifeq -> 6206
    //   6180: aload_1
    //   6181: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   6184: astore #30
    //   6186: aload #30
    //   6188: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   6191: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_MODE : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   6194: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   6197: checkcast java/lang/Integer
    //   6200: invokevirtual intValue : ()I
    //   6203: goto -> 6207
    //   6206: iconst_0
    //   6207: iconst_3
    //   6208: if_icmpne -> 6283
    //   6211: aload #6
    //   6213: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   6216: ldc_w 'mode_hakari'
    //   6219: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   6222: ldc2_w 10.0
    //   6225: dcmpl
    //   6226: ifle -> 6283
    //   6229: aload #6
    //   6231: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   6234: ldc_w 'mode_hakari'
    //   6237: aload #6
    //   6239: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   6242: ldc_w 'mode_hakari'
    //   6245: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   6248: dconst_1
    //   6249: dsub
    //   6250: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   6253: aload #6
    //   6255: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   6258: ldc_w 'mode_hakari'
    //   6261: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   6264: ldc2_w 10.0
    //   6267: dcmpg
    //   6268: ifgt -> 6283
    //   6271: aload #6
    //   6273: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   6276: ldc_w 'mode_hakari'
    //   6279: dconst_0
    //   6280: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   6283: aload_1
    //   6284: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   6287: invokevirtual m_5776_ : ()Z
    //   6290: ifne -> 6331
    //   6293: aload_1
    //   6294: invokevirtual m_146870_ : ()V
    //   6297: goto -> 6331
    //   6300: aload_1
    //   6301: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   6304: invokevirtual m_5776_ : ()Z
    //   6307: ifne -> 6331
    //   6310: aload_1
    //   6311: invokevirtual m_146870_ : ()V
    //   6314: goto -> 6331
    //   6317: aload_1
    //   6318: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   6321: invokevirtual m_5776_ : ()Z
    //   6324: ifne -> 6331
    //   6327: aload_1
    //   6328: invokevirtual m_146870_ : ()V
    //   6331: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #35	-> 0
    //   #36	-> 4
    //   #37	-> 5
    //   #38	-> 8
    //   #39	-> 10
    //   #40	-> 13
    //   #41	-> 16
    //   #42	-> 19
    //   #43	-> 22
    //   #44	-> 25
    //   #45	-> 28
    //   #46	-> 31
    //   #47	-> 34
    //   #48	-> 37
    //   #49	-> 40
    //   #50	-> 43
    //   #51	-> 46
    //   #52	-> 49
    //   #53	-> 52
    //   #54	-> 55
    //   #55	-> 63
    //   #56	-> 78
    //   #57	-> 91
    //   #58	-> 97
    //   #59	-> 113
    //   #60	-> 119
    //   #61	-> 151
    //   #62	-> 183
    //   #63	-> 196
    //   #64	-> 216
    //   #65	-> 232
    //   #66	-> 248
    //   #67	-> 264
    //   #68	-> 272
    //   #69	-> 282
    //   #71	-> 286
    //   #72	-> 294
    //   #73	-> 304
    //   #75	-> 308
    //   #76	-> 316
    //   #77	-> 326
    //   #79	-> 330
    //   #80	-> 343
    //   #81	-> 361
    //   #82	-> 401
    //   #83	-> 439
    //   #84	-> 458
    //   #86	-> 463
    //   #87	-> 501
    //   #88	-> 520
    //   #90	-> 525
    //   #91	-> 563
    //   #92	-> 582
    //   #93	-> 595
    //   #94	-> 625
    //   #95	-> 635
    //   #96	-> 645
    //   #97	-> 659
    //   #98	-> 672
    //   #99	-> 712
    //   #98	-> 762
    //   #100	-> 769
    //   #101	-> 785
    //   #102	-> 798
    //   #103	-> 846
    //   #102	-> 882
    //   #106	-> 886
    //   #94	-> 901
    //   #109	-> 907
    //   #110	-> 926
    //   #114	-> 928
    //   #115	-> 932
    //   #116	-> 945
    //   #117	-> 953
    //   #119	-> 998
    //   #122	-> 1037
    //   #123	-> 1050
    //   #124	-> 1058
    //   #126	-> 1104
    //   #129	-> 1144
    //   #130	-> 1157
    //   #131	-> 1165
    //   #133	-> 1211
    //   #136	-> 1251
    //   #137	-> 1264
    //   #138	-> 1272
    //   #140	-> 1318
    //   #143	-> 1358
    //   #144	-> 1371
    //   #145	-> 1396
    //   #146	-> 1409
    //   #147	-> 1434
    //   #148	-> 1472
    //   #149	-> 1477
    //   #150	-> 1487
    //   #151	-> 1496
    //   #152	-> 1502
    //   #153	-> 1511
    //   #154	-> 1519
    //   #155	-> 1528
    //   #157	-> 1536
    //   #160	-> 1544
    //   #161	-> 1553
    //   #162	-> 1561
    //   #163	-> 1570
    //   #165	-> 1578
    //   #168	-> 1583
    //   #169	-> 1594
    //   #170	-> 1607
    //   #171	-> 1627
    //   #172	-> 1665
    //   #173	-> 1712
    //   #174	-> 1758
    //   #175	-> 1771
    //   #177	-> 1824
    //   #178	-> 1836
    //   #179	-> 1847
    //   #180	-> 1860
    //   #182	-> 1877
    //   #184	-> 1950
    //   #185	-> 1990
    //   #186	-> 2025
    //   #188	-> 2056
    //   #189	-> 2060
    //   #190	-> 2079
    //   #191	-> 2104
    //   #190	-> 2159
    //   #195	-> 2163
    //   #197	-> 2166
    //   #198	-> 2176
    //   #199	-> 2187
    //   #200	-> 2200
    //   #201	-> 2208
    //   #202	-> 2253
    //   #201	-> 2268
    //   #204	-> 2274
    //   #208	-> 2334
    //   #209	-> 2347
    //   #210	-> 2355
    //   #211	-> 2400
    //   #210	-> 2415
    //   #213	-> 2421
    //   #217	-> 2481
    //   #218	-> 2494
    //   #220	-> 2550
    //   #221	-> 2563
    //   #222	-> 2576
    //   #223	-> 2584
    //   #226	-> 2650
    //   #230	-> 2710
    //   #231	-> 2723
    //   #232	-> 2731
    //   #235	-> 2797
    //   #239	-> 2857
    //   #240	-> 2870
    //   #243	-> 2920
    //   #244	-> 2958
    //   #245	-> 2966
    //   #247	-> 3009
    //   #248	-> 3053
    //   #249	-> 3059
    //   #250	-> 3066
    //   #253	-> 3074
    //   #254	-> 3118
    //   #256	-> 3125
    //   #257	-> 3154
    //   #258	-> 3200
    //   #259	-> 3204
    //   #260	-> 3216
    //   #261	-> 3224
    //   #262	-> 3248
    //   #266	-> 3251
    //   #267	-> 3261
    //   #258	-> 3264
    //   #272	-> 3270
    //   #273	-> 3281
    //   #274	-> 3294
    //   #276	-> 3311
    //   #277	-> 3318
    //   #280	-> 3323
    //   #281	-> 3361
    //   #282	-> 3380
    //   #283	-> 3383
    //   #284	-> 3386
    //   #285	-> 3394
    //   #286	-> 3433
    //   #288	-> 3436
    //   #289	-> 3441
    //   #290	-> 3444
    //   #291	-> 3452
    //   #292	-> 3495
    //   #296	-> 3498
    //   #297	-> 3503
    //   #298	-> 3506
    //   #299	-> 3514
    //   #300	-> 3557
    //   #304	-> 3560
    //   #305	-> 3565
    //   #306	-> 3578
    //   #307	-> 3586
    //   #309	-> 3632
    //   #312	-> 3672
    //   #313	-> 3684
    //   #314	-> 3696
    //   #318	-> 3708
    //   #319	-> 3723
    //   #320	-> 3745
    //   #321	-> 3758
    //   #322	-> 3781
    //   #323	-> 3794
    //   #324	-> 3816
    //   #325	-> 3854
    //   #326	-> 3880
    //   #327	-> 3898
    //   #326	-> 3956
    //   #330	-> 3960
    //   #331	-> 3970
    //   #332	-> 3983
    //   #333	-> 3995
    //   #334	-> 4010
    //   #335	-> 4031
    //   #336	-> 4048
    //   #337	-> 4069
    //   #338	-> 4079
    //   #339	-> 4092
    //   #340	-> 4130
    //   #341	-> 4145
    //   #339	-> 4160
    //   #343	-> 4167
    //   #344	-> 4177
    //   #345	-> 4190
    //   #346	-> 4228
    //   #347	-> 4243
    //   #345	-> 4258
    //   #349	-> 4265
    //   #350	-> 4275
    //   #351	-> 4288
    //   #352	-> 4326
    //   #353	-> 4341
    //   #351	-> 4356
    //   #356	-> 4363
    //   #357	-> 4376
    //   #358	-> 4414
    //   #359	-> 4429
    //   #357	-> 4444
    //   #363	-> 4448
    //   #364	-> 4465
    //   #365	-> 4503
    //   #366	-> 4543
    //   #368	-> 4560
    //   #369	-> 4570
    //   #371	-> 4585
    //   #374	-> 4599
    //   #375	-> 4625
    //   #376	-> 4653
    //   #377	-> 4668
    //   #379	-> 4683
    //   #380	-> 4693
    //   #383	-> 4700
    //   #384	-> 4725
    //   #385	-> 4777
    //   #386	-> 4802
    //   #387	-> 4840
    //   #388	-> 4848
    //   #389	-> 4861
    //   #390	-> 4869
    //   #391	-> 4914
    //   #390	-> 4927
    //   #393	-> 4933
    //   #397	-> 4991
    //   #398	-> 5004
    //   #400	-> 5059
    //   #401	-> 5072
    //   #403	-> 5121
    //   #404	-> 5136
    //   #407	-> 5201
    //   #408	-> 5214
    //   #409	-> 5245
    //   #410	-> 5258
    //   #411	-> 5289
    //   #412	-> 5295
    //   #413	-> 5301
    //   #414	-> 5307
    //   #415	-> 5320
    //   #416	-> 5328
    //   #418	-> 5374
    //   #421	-> 5414
    //   #422	-> 5427
    //   #423	-> 5435
    //   #425	-> 5481
    //   #428	-> 5521
    //   #429	-> 5534
    //   #430	-> 5566
    //   #431	-> 5571
    //   #433	-> 5591
    //   #434	-> 5595
    //   #435	-> 5614
    //   #436	-> 5639
    //   #435	-> 5694
    //   #441	-> 5698
    //   #442	-> 5702
    //   #443	-> 5711
    //   #444	-> 5717
    //   #445	-> 5727
    //   #446	-> 5737
    //   #447	-> 5747
    //   #448	-> 5757
    //   #449	-> 5772
    //   #450	-> 5782
    //   #453	-> 5792
    //   #454	-> 5813
    //   #455	-> 5826
    //   #456	-> 5845
    //   #457	-> 5860
    //   #458	-> 5908
    //   #459	-> 5964
    //   #460	-> 6008
    //   #461	-> 6034
    //   #462	-> 6046
    //   #461	-> 6092
    //   #464	-> 6099
    //   #465	-> 6125
    //   #467	-> 6148
    //   #470	-> 6156
    //   #471	-> 6166
    //   #474	-> 6173
    //   #475	-> 6211
    //   #476	-> 6229
    //   #477	-> 6253
    //   #478	-> 6271
    //   #482	-> 6283
    //   #483	-> 6293
    //   #489	-> 6300
    //   #490	-> 6310
    //   #493	-> 6317
    //   #494	-> 6327
    //   #496	-> 6331
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   132	15	28	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   343	18	29	_datEntSetS	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   374	17	29	_datEntS	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   414	20	30	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   476	20	31	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   538	20	32	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   595	30	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   672	94	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   798	88	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   628	279	33	index0	I
    //   945	92	29	_level	Lnet/minecraft/world/level/Level;
    //   1050	94	29	_level	Lnet/minecraft/world/level/Level;
    //   1157	94	29	_level	Lnet/minecraft/world/level/Level;
    //   1264	94	29	_level	Lnet/minecraft/world/level/Level;
    //   1371	25	29	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1409	25	29	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1447	20	29	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   1607	17	32	_datEntSetI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   1640	20	30	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   1688	20	32	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   1727	21	33	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   1794	20	34	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   1771	50	33	_datEntSetI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   1860	17	33	_datEntSetI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   1890	20	32	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   1926	20	33	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   2060	103	38	_ent	Lnet/minecraft/world/entity/Entity;
    //   2056	107	37	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1990	176	34	_center	Lnet/minecraft/world/phys/Vec3;
    //   2025	141	35	_entfound	Ljava/util/List;
    //   2200	134	34	_level	Lnet/minecraft/world/level/Level;
    //   2347	134	34	_level	Lnet/minecraft/world/level/Level;
    //   2494	53	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2576	134	34	_level	Lnet/minecraft/world/level/Level;
    //   2723	134	34	_level	Lnet/minecraft/world/level/Level;
    //   2870	47	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2933	20	31	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   2981	21	32	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   3022	25	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3087	25	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3167	25	35	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3143	57	34	_livEnt101	Lnet/minecraft/world/entity/LivingEntity;
    //   3237	14	37	_livEnt103	Lnet/minecraft/world/entity/LivingEntity;
    //   3128	142	36	index1	I
    //   3294	17	32	_datEntSetI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   3336	20	29	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   3409	21	30	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   3469	20	30	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   3531	20	30	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   3578	94	30	_level	Lnet/minecraft/world/level/Level;
    //   3758	23	29	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3794	22	29	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3829	20	29	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   3913	37	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3869	91	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   4092	72	29	_level	Lnet/minecraft/server/level/ServerLevel;
    //   4190	72	29	_level	Lnet/minecraft/server/level/ServerLevel;
    //   4288	72	29	_level	Lnet/minecraft/server/level/ServerLevel;
    //   4376	72	29	_level	Lnet/minecraft/server/level/ServerLevel;
    //   4478	20	29	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   4516	20	30	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   4614	39	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   4668	15	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   4738	25	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   4815	20	30	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   4861	130	31	_level	Lnet/minecraft/world/level/Level;
    //   5004	55	31	_level	Lnet/minecraft/server/level/ServerLevel;
    //   5072	49	31	_level	Lnet/minecraft/server/level/ServerLevel;
    //   5153	8	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   5180	8	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   5136	65	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   5214	31	30	_level	Lnet/minecraft/server/level/ServerLevel;
    //   5258	31	30	_level	Lnet/minecraft/server/level/ServerLevel;
    //   5320	94	30	_level	Lnet/minecraft/world/level/Level;
    //   5427	94	30	_level	Lnet/minecraft/world/level/Level;
    //   5595	103	32	_ent	Lnet/minecraft/world/entity/Entity;
    //   5772	20	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   5702	90	32	_ent	Lnet/minecraft/world/entity/Entity;
    //   5881	20	33	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   5860	48	32	_datEntSetI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   5926	21	32	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   5977	25	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   6059	25	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   6023	73	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   6114	34	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   5566	590	31	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   5534	622	30	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   6186	20	30	_datEntI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   166	6134	28	_livEnt7	Lnet/minecraft/world/entity/LivingEntity;
    //   0	6332	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	6332	1	entity	Lnet/minecraft/world/entity/Entity;
    //   8	6324	2	animation	Ljava/lang/String;
    //   10	6322	3	decide	Z
    //   13	6319	4	SUCCESS	Z
    //   16	6316	5	logic_a	Z
    //   19	6313	6	entity_a	Lnet/minecraft/world/entity/Entity;
    //   22	6310	7	entity_1	Lnet/minecraft/world/entity/Entity;
    //   25	6307	8	entity_2	Lnet/minecraft/world/entity/Entity;
    //   28	6304	9	entity_3	Lnet/minecraft/world/entity/Entity;
    //   31	6301	10	x_pos	D
    //   34	6298	12	y_pos	D
    //   37	6295	14	z_pos	D
    //   40	6292	16	num1	D
    //   43	6289	18	range	D
    //   46	6286	20	num2	D
    //   49	6283	22	speed	D
    //   52	6280	24	num3	D
    //   55	6277	26	HP	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   2025	141	35	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AISLOTProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */