package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIFlameArrowProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: aconst_null
    //   7: astore #8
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
    //   33: dconst_0
    //   34: dstore #24
    //   36: dconst_0
    //   37: dstore #26
    //   39: dconst_0
    //   40: dstore #28
    //   42: dconst_0
    //   43: dstore #30
    //   45: aload #7
    //   47: instanceof net/minecraft/world/entity/LivingEntity
    //   50: ifeq -> 86
    //   53: aload #7
    //   55: checkcast net/minecraft/world/entity/LivingEntity
    //   58: astore #32
    //   60: aload #32
    //   62: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   65: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   68: ifeq -> 86
    //   71: aload #32
    //   73: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   76: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   79: invokevirtual m_19564_ : ()I
    //   82: i2d
    //   83: goto -> 87
    //   86: dconst_0
    //   87: dstore #10
    //   89: dconst_1
    //   90: dstore #18
    //   92: aload #7
    //   94: instanceof net/mcreator/jujutsucraft/entity/FlameArrowEntity
    //   97: ifeq -> 127
    //   100: aload #7
    //   102: checkcast net/mcreator/jujutsucraft/entity/FlameArrowEntity
    //   105: astore #32
    //   107: aload #32
    //   109: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   112: getstatic net/mcreator/jujutsucraft/entity/FlameArrowEntity.DATA_sync : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   115: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   118: checkcast java/lang/Boolean
    //   121: invokevirtual booleanValue : ()Z
    //   124: ifne -> 580
    //   127: aload #7
    //   129: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   132: ldc 'Stop'
    //   134: iconst_0
    //   135: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   138: aload #7
    //   140: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   143: ldc 'cnt1'
    //   145: dconst_0
    //   146: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   149: aload #7
    //   151: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   154: ldc 'cnt2'
    //   156: dconst_0
    //   157: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   160: iconst_0
    //   161: istore #9
    //   163: aload #7
    //   165: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   168: ldc 'NameRanged_ranged'
    //   170: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   173: dconst_0
    //   174: dcmpl
    //   175: ifeq -> 523
    //   178: aload_0
    //   179: aload #7
    //   181: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   184: ifeq -> 523
    //   187: aload_0
    //   188: aload #7
    //   190: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   193: ldc 'OWNER_UUID'
    //   195: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   198: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   201: astore #8
    //   203: aload #7
    //   205: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   208: ldc 'NameRanged_ranged'
    //   210: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   213: aload #8
    //   215: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   218: ldc 'NameRanged'
    //   220: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   223: dcmpl
    //   224: ifne -> 523
    //   227: aload #8
    //   229: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   232: ldc 'skill'
    //   234: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   237: dconst_0
    //   238: dcmpl
    //   239: ifle -> 523
    //   242: aload #8
    //   244: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   247: ldc 'cnt1'
    //   249: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   252: ldc2_w 30.0
    //   255: dcmpg
    //   256: ifgt -> 523
    //   259: iconst_1
    //   260: istore #9
    //   262: aload #7
    //   264: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   267: ldc 'x_power'
    //   269: aload #8
    //   271: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   274: ldc 'x_power'
    //   276: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   279: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   282: aload #7
    //   284: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   287: ldc 'y_power'
    //   289: aload #8
    //   291: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   294: ldc 'y_power'
    //   296: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   299: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   302: aload #7
    //   304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   307: ldc 'z_power'
    //   309: aload #8
    //   311: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   314: ldc 'z_power'
    //   316: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   319: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   322: aload #7
    //   324: astore #33
    //   326: aload #33
    //   328: aload #8
    //   330: invokevirtual m_146908_ : ()F
    //   333: invokevirtual m_146922_ : (F)V
    //   336: aload #33
    //   338: aload #8
    //   340: invokevirtual m_146909_ : ()F
    //   343: invokevirtual m_146926_ : (F)V
    //   346: aload #33
    //   348: aload #33
    //   350: invokevirtual m_146908_ : ()F
    //   353: invokevirtual m_5618_ : (F)V
    //   356: aload #33
    //   358: aload #33
    //   360: invokevirtual m_146908_ : ()F
    //   363: invokevirtual m_5616_ : (F)V
    //   366: aload #33
    //   368: aload #33
    //   370: invokevirtual m_146908_ : ()F
    //   373: putfield f_19859_ : F
    //   376: aload #33
    //   378: aload #33
    //   380: invokevirtual m_146909_ : ()F
    //   383: putfield f_19860_ : F
    //   386: aload #33
    //   388: instanceof net/minecraft/world/entity/LivingEntity
    //   391: ifeq -> 421
    //   394: aload #33
    //   396: checkcast net/minecraft/world/entity/LivingEntity
    //   399: astore #34
    //   401: aload #34
    //   403: aload #34
    //   405: invokevirtual m_146908_ : ()F
    //   408: putfield f_20884_ : F
    //   411: aload #34
    //   413: aload #34
    //   415: invokevirtual m_146908_ : ()F
    //   418: putfield f_20886_ : F
    //   421: aload #7
    //   423: astore #33
    //   425: aload #33
    //   427: aload #8
    //   429: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   432: ldc 'x_pos'
    //   434: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   437: aload #8
    //   439: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   442: ldc 'y_pos'
    //   444: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   447: aload #8
    //   449: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   452: ldc 'z_pos'
    //   454: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   457: invokevirtual m_6021_ : (DDD)V
    //   460: aload #33
    //   462: instanceof net/minecraft/server/level/ServerPlayer
    //   465: ifeq -> 523
    //   468: aload #33
    //   470: checkcast net/minecraft/server/level/ServerPlayer
    //   473: astore #34
    //   475: aload #34
    //   477: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   480: aload #8
    //   482: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   485: ldc 'x_pos'
    //   487: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   490: aload #8
    //   492: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   495: ldc 'y_pos'
    //   497: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   500: aload #8
    //   502: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   505: ldc 'z_pos'
    //   507: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   510: aload #33
    //   512: invokevirtual m_146908_ : ()F
    //   515: aload #33
    //   517: invokevirtual m_146909_ : ()F
    //   520: invokevirtual m_9774_ : (DDDFF)V
    //   523: iload #9
    //   525: ifeq -> 536
    //   528: aload #7
    //   530: invokevirtual m_6084_ : ()Z
    //   533: ifne -> 3715
    //   536: aload #7
    //   538: instanceof net/mcreator/jujutsucraft/entity/FlameArrowEntity
    //   541: ifeq -> 566
    //   544: aload #7
    //   546: checkcast net/mcreator/jujutsucraft/entity/FlameArrowEntity
    //   549: astore #33
    //   551: aload #33
    //   553: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   556: getstatic net/mcreator/jujutsucraft/entity/FlameArrowEntity.DATA_sync : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   559: iconst_1
    //   560: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   563: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   566: aload #7
    //   568: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   571: ldc 'cnt3'
    //   573: dconst_1
    //   574: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   577: goto -> 3715
    //   580: aload #7
    //   582: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   585: ldc 'cnt1'
    //   587: aload #7
    //   589: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   592: ldc 'cnt1'
    //   594: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   597: dconst_1
    //   598: dadd
    //   599: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   602: dload_1
    //   603: aload #7
    //   605: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   608: ldc 'old_x'
    //   610: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   613: dsub
    //   614: dstore #26
    //   616: dload_3
    //   617: aload #7
    //   619: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   622: ldc 'old_y'
    //   624: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   627: dsub
    //   628: dstore #20
    //   630: dload #5
    //   632: aload #7
    //   634: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   637: ldc 'old_z'
    //   639: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   642: dsub
    //   643: dstore #22
    //   645: aload #7
    //   647: instanceof net/mcreator/jujutsucraft/entity/FlameArrowEntity
    //   650: ifeq -> 680
    //   653: aload #7
    //   655: checkcast net/mcreator/jujutsucraft/entity/FlameArrowEntity
    //   658: astore #33
    //   660: aload #33
    //   662: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   665: getstatic net/mcreator/jujutsucraft/entity/FlameArrowEntity.DATA_sync2 : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   668: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   671: checkcast java/lang/Boolean
    //   674: invokevirtual booleanValue : ()Z
    //   677: ifne -> 1685
    //   680: aload #7
    //   682: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   685: ldc 'cnt1'
    //   687: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   690: dconst_1
    //   691: dcmpl
    //   692: ifne -> 981
    //   695: aload_0
    //   696: instanceof net/minecraft/server/level/ServerLevel
    //   699: ifeq -> 735
    //   702: aload_0
    //   703: checkcast net/minecraft/server/level/ServerLevel
    //   706: astore #34
    //   708: aload #34
    //   710: getstatic net/minecraft/core/particles/ParticleTypes.f_123744_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   713: dload_1
    //   714: dload_3
    //   715: dload #5
    //   717: bipush #50
    //   719: ldc2_w 0.3
    //   722: ldc2_w 0.3
    //   725: ldc2_w 0.3
    //   728: ldc2_w 0.5
    //   731: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   734: pop
    //   735: aload_0
    //   736: instanceof net/minecraft/server/level/ServerLevel
    //   739: ifeq -> 775
    //   742: aload_0
    //   743: checkcast net/minecraft/server/level/ServerLevel
    //   746: astore #34
    //   748: aload #34
    //   750: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   753: dload_1
    //   754: dload_3
    //   755: dload #5
    //   757: bipush #50
    //   759: ldc2_w 0.3
    //   762: ldc2_w 0.3
    //   765: ldc2_w 0.3
    //   768: ldc2_w 0.5
    //   771: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   774: pop
    //   775: aload_0
    //   776: instanceof net/minecraft/world/level/Level
    //   779: ifeq -> 876
    //   782: aload_0
    //   783: checkcast net/minecraft/world/level/Level
    //   786: astore #34
    //   788: aload #34
    //   790: invokevirtual m_5776_ : ()Z
    //   793: ifne -> 839
    //   796: aload #34
    //   798: aconst_null
    //   799: dload_1
    //   800: dload_3
    //   801: dload #5
    //   803: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   806: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   809: new net/minecraft/resources/ResourceLocation
    //   812: dup
    //   813: ldc 'entity.blaze.shoot'
    //   815: invokespecial <init> : (Ljava/lang/String;)V
    //   818: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   823: checkcast net/minecraft/sounds/SoundEvent
    //   826: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   829: ldc_w 5.0
    //   832: fconst_1
    //   833: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   836: goto -> 876
    //   839: aload #34
    //   841: dload_1
    //   842: dload_3
    //   843: dload #5
    //   845: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   848: new net/minecraft/resources/ResourceLocation
    //   851: dup
    //   852: ldc 'entity.blaze.shoot'
    //   854: invokespecial <init> : (Ljava/lang/String;)V
    //   857: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   862: checkcast net/minecraft/sounds/SoundEvent
    //   865: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   868: ldc_w 5.0
    //   871: fconst_1
    //   872: iconst_0
    //   873: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   876: aload_0
    //   877: instanceof net/minecraft/world/level/Level
    //   880: ifeq -> 981
    //   883: aload_0
    //   884: checkcast net/minecraft/world/level/Level
    //   887: astore #34
    //   889: aload #34
    //   891: invokevirtual m_5776_ : ()Z
    //   894: ifne -> 942
    //   897: aload #34
    //   899: aconst_null
    //   900: dload_1
    //   901: dload_3
    //   902: dload #5
    //   904: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   907: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   910: new net/minecraft/resources/ResourceLocation
    //   913: dup
    //   914: ldc 'entity.blaze.shoot'
    //   916: invokespecial <init> : (Ljava/lang/String;)V
    //   919: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   924: checkcast net/minecraft/sounds/SoundEvent
    //   927: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   930: ldc_w 5.0
    //   933: ldc_w 0.75
    //   936: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   939: goto -> 981
    //   942: aload #34
    //   944: dload_1
    //   945: dload_3
    //   946: dload #5
    //   948: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   951: new net/minecraft/resources/ResourceLocation
    //   954: dup
    //   955: ldc 'entity.blaze.shoot'
    //   957: invokespecial <init> : (Ljava/lang/String;)V
    //   960: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   965: checkcast net/minecraft/sounds/SoundEvent
    //   968: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   971: ldc_w 5.0
    //   974: ldc_w 0.75
    //   977: iconst_0
    //   978: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   981: aload_0
    //   982: instanceof net/minecraft/server/level/ServerLevel
    //   985: ifeq -> 1020
    //   988: aload_0
    //   989: checkcast net/minecraft/server/level/ServerLevel
    //   992: astore #34
    //   994: aload #34
    //   996: getstatic net/minecraft/core/particles/ParticleTypes.f_123744_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   999: dload_1
    //   1000: dload_3
    //   1001: dload #5
    //   1003: iconst_3
    //   1004: ldc2_w 0.2
    //   1007: ldc2_w 0.2
    //   1010: ldc2_w 0.2
    //   1013: ldc2_w 0.1
    //   1016: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1019: pop
    //   1020: invokestatic random : ()D
    //   1023: ldc2_w 0.05
    //   1026: dcmpg
    //   1027: ifge -> 1069
    //   1030: aload_0
    //   1031: instanceof net/minecraft/server/level/ServerLevel
    //   1034: ifeq -> 1069
    //   1037: aload_0
    //   1038: checkcast net/minecraft/server/level/ServerLevel
    //   1041: astore #34
    //   1043: aload #34
    //   1045: getstatic net/minecraft/core/particles/ParticleTypes.f_123745_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1048: dload_1
    //   1049: dload_3
    //   1050: dload #5
    //   1052: iconst_1
    //   1053: ldc2_w 0.2
    //   1056: ldc2_w 0.2
    //   1059: ldc2_w 0.2
    //   1062: ldc2_w 0.1
    //   1065: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1068: pop
    //   1069: aload #7
    //   1071: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1074: ldc_w 'Damage'
    //   1077: ldc2_w 35.0
    //   1080: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1083: aload #7
    //   1085: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1088: ldc_w 'Range'
    //   1091: ldc2_w 5.0
    //   1094: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1097: aload #7
    //   1099: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1102: ldc_w 'knockback'
    //   1105: ldc2_w 0.5
    //   1108: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1111: aload #7
    //   1113: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1116: ldc_w 'effect'
    //   1119: ldc2_w 3.0
    //   1122: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1125: aload #7
    //   1127: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1130: ldc_w 'effectConfirm'
    //   1133: ldc2_w 2.0
    //   1136: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1139: aload #7
    //   1141: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1144: ldc_w 'ExtinctionBlock'
    //   1147: iconst_1
    //   1148: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1151: aload_0
    //   1152: dload_1
    //   1153: dload_3
    //   1154: dload #5
    //   1156: aload #7
    //   1158: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1161: aload #7
    //   1163: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1166: ldc_w 'ExtinctionBlock'
    //   1169: iconst_0
    //   1170: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1173: dload #26
    //   1175: dload #26
    //   1177: dmul
    //   1178: dload #20
    //   1180: dload #20
    //   1182: dmul
    //   1183: dadd
    //   1184: dload #22
    //   1186: dload #22
    //   1188: dmul
    //   1189: dadd
    //   1190: dconst_1
    //   1191: dcmpg
    //   1192: iflt -> 1203
    //   1195: aload #7
    //   1197: invokevirtual m_5830_ : ()Z
    //   1200: ifeq -> 1220
    //   1203: aload #7
    //   1205: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1208: ldc 'cnt1'
    //   1210: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1213: ldc2_w 5.0
    //   1216: dcmpl
    //   1217: ifgt -> 1245
    //   1220: aload #7
    //   1222: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1225: ldc 'cnt1'
    //   1227: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1230: ldc2_w 60.0
    //   1233: dcmpl
    //   1234: ifgt -> 1245
    //   1237: aload #7
    //   1239: invokevirtual m_6084_ : ()Z
    //   1242: ifne -> 1256
    //   1245: aload #7
    //   1247: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1250: ldc 'cnt2'
    //   1252: dconst_1
    //   1253: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1256: aload #7
    //   1258: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1261: ldc 'cnt2'
    //   1263: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1266: dconst_0
    //   1267: dcmpl
    //   1268: ifle -> 1335
    //   1271: aload #7
    //   1273: instanceof net/mcreator/jujutsucraft/entity/FlameArrowEntity
    //   1276: ifeq -> 1301
    //   1279: aload #7
    //   1281: checkcast net/mcreator/jujutsucraft/entity/FlameArrowEntity
    //   1284: astore #34
    //   1286: aload #34
    //   1288: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1291: getstatic net/mcreator/jujutsucraft/entity/FlameArrowEntity.DATA_sync2 : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1294: iconst_1
    //   1295: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   1298: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   1301: aload #7
    //   1303: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1306: ldc 'x_pos'
    //   1308: dload_1
    //   1309: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1312: aload #7
    //   1314: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1317: ldc 'y_pos'
    //   1319: dload_3
    //   1320: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1323: aload #7
    //   1325: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1328: ldc 'z_pos'
    //   1330: dload #5
    //   1332: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1335: aload #7
    //   1337: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1340: ldc 'Stop'
    //   1342: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1345: ifne -> 1671
    //   1348: iconst_0
    //   1349: istore #34
    //   1351: iload #34
    //   1353: iconst_3
    //   1354: if_icmpge -> 1614
    //   1357: aload #7
    //   1359: astore #35
    //   1361: aload #35
    //   1363: aload #7
    //   1365: invokevirtual m_20185_ : ()D
    //   1368: aload #7
    //   1370: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1373: ldc 'x_power'
    //   1375: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1378: ldc2_w 0.2
    //   1381: dmul
    //   1382: dadd
    //   1383: aload #7
    //   1385: invokevirtual m_20186_ : ()D
    //   1388: aload #7
    //   1390: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1393: ldc 'y_power'
    //   1395: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1398: ldc2_w 0.2
    //   1401: dmul
    //   1402: dadd
    //   1403: aload #7
    //   1405: invokevirtual m_20189_ : ()D
    //   1408: aload #7
    //   1410: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1413: ldc 'z_power'
    //   1415: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1418: ldc2_w 0.2
    //   1421: dmul
    //   1422: dadd
    //   1423: invokevirtual m_6021_ : (DDD)V
    //   1426: aload #35
    //   1428: instanceof net/minecraft/server/level/ServerPlayer
    //   1431: ifeq -> 1519
    //   1434: aload #35
    //   1436: checkcast net/minecraft/server/level/ServerPlayer
    //   1439: astore #36
    //   1441: aload #36
    //   1443: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1446: aload #7
    //   1448: invokevirtual m_20185_ : ()D
    //   1451: aload #7
    //   1453: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1456: ldc 'x_power'
    //   1458: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1461: ldc2_w 0.2
    //   1464: dmul
    //   1465: dadd
    //   1466: aload #7
    //   1468: invokevirtual m_20186_ : ()D
    //   1471: aload #7
    //   1473: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1476: ldc 'y_power'
    //   1478: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1481: ldc2_w 0.2
    //   1484: dmul
    //   1485: dadd
    //   1486: aload #7
    //   1488: invokevirtual m_20189_ : ()D
    //   1491: aload #7
    //   1493: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1496: ldc 'z_power'
    //   1498: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1501: ldc2_w 0.2
    //   1504: dmul
    //   1505: dadd
    //   1506: aload #35
    //   1508: invokevirtual m_146908_ : ()F
    //   1511: aload #35
    //   1513: invokevirtual m_146909_ : ()F
    //   1516: invokevirtual m_9774_ : (DDDFF)V
    //   1519: aload_0
    //   1520: aload #7
    //   1522: invokevirtual m_20185_ : ()D
    //   1525: aload #7
    //   1527: invokevirtual m_20186_ : ()D
    //   1530: aload #7
    //   1532: invokevirtual m_20189_ : ()D
    //   1535: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1538: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1543: invokevirtual m_60815_ : ()Z
    //   1546: ifeq -> 1608
    //   1549: aload #7
    //   1551: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1554: ldc 'cnt2'
    //   1556: dconst_1
    //   1557: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1560: aload #7
    //   1562: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1565: ldc 'x_pos'
    //   1567: aload #7
    //   1569: invokevirtual m_20185_ : ()D
    //   1572: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1575: aload #7
    //   1577: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1580: ldc 'y_pos'
    //   1582: aload #7
    //   1584: invokevirtual m_20186_ : ()D
    //   1587: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1590: aload #7
    //   1592: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1595: ldc 'z_pos'
    //   1597: aload #7
    //   1599: invokevirtual m_20189_ : ()D
    //   1602: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1605: goto -> 1614
    //   1608: iinc #34, 1
    //   1611: goto -> 1351
    //   1614: aload #7
    //   1616: new net/minecraft/world/phys/Vec3
    //   1619: dup
    //   1620: aload #7
    //   1622: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1625: ldc 'x_power'
    //   1627: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1630: dconst_1
    //   1631: dmul
    //   1632: aload #7
    //   1634: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1637: ldc 'y_power'
    //   1639: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1642: dconst_1
    //   1643: dmul
    //   1644: aload #7
    //   1646: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1649: ldc 'z_power'
    //   1651: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1654: dconst_1
    //   1655: dmul
    //   1656: invokespecial <init> : (DDD)V
    //   1659: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1662: aload_0
    //   1663: aload #7
    //   1665: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1668: goto -> 3670
    //   1671: aload #7
    //   1673: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1676: ldc 'Stop'
    //   1678: iconst_1
    //   1679: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1682: goto -> 3670
    //   1685: aload_0
    //   1686: aload #7
    //   1688: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   1691: ifeq -> 1836
    //   1694: aload_0
    //   1695: aload #7
    //   1697: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1700: ldc 'OWNER_UUID'
    //   1702: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1705: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   1708: astore #8
    //   1710: aload #8
    //   1712: instanceof net/minecraft/world/entity/LivingEntity
    //   1715: ifeq -> 1836
    //   1718: aload #8
    //   1720: instanceof net/minecraft/world/entity/LivingEntity
    //   1723: ifeq -> 1770
    //   1726: aload #8
    //   1728: checkcast net/minecraft/world/entity/LivingEntity
    //   1731: astore #34
    //   1733: aload #34
    //   1735: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   1738: invokevirtual get : ()Ljava/lang/Object;
    //   1741: checkcast net/minecraft/world/effect/MobEffect
    //   1744: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1747: ifeq -> 1770
    //   1750: aload #34
    //   1752: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   1755: invokevirtual get : ()Ljava/lang/Object;
    //   1758: checkcast net/minecraft/world/effect/MobEffect
    //   1761: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1764: invokevirtual m_19564_ : ()I
    //   1767: goto -> 1771
    //   1770: iconst_0
    //   1771: ifle -> 1836
    //   1774: aload #8
    //   1776: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1779: ldc_w 'Failed'
    //   1782: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1785: ifne -> 1836
    //   1788: aload #7
    //   1790: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1793: ldc_w 'cnt6'
    //   1796: aload #7
    //   1798: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1801: ldc_w 'cnt6'
    //   1804: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1807: aload #8
    //   1809: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1812: ldc_w 'dust_amount'
    //   1815: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1818: invokestatic max : (DD)D
    //   1821: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1824: aload #8
    //   1826: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1829: ldc_w 'dust_amount'
    //   1832: dconst_0
    //   1833: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1836: aload #7
    //   1838: new net/minecraft/world/phys/Vec3
    //   1841: dup
    //   1842: dconst_0
    //   1843: dconst_0
    //   1844: dconst_0
    //   1845: invokespecial <init> : (DDD)V
    //   1848: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1851: ldc2_w 0.25
    //   1854: aload #7
    //   1856: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1859: ldc_w 'cnt6'
    //   1862: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1865: ldc2_w 75.0
    //   1868: ddiv
    //   1869: dadd
    //   1870: dstore #24
    //   1872: dconst_1
    //   1873: dload #24
    //   1875: ldc2_w 0.1
    //   1878: dmul
    //   1879: dadd
    //   1880: dstore #18
    //   1882: aload #7
    //   1884: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1887: ldc 'cnt2'
    //   1889: aload #7
    //   1891: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1894: ldc 'cnt2'
    //   1896: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1899: dconst_1
    //   1900: dadd
    //   1901: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1904: ldc2_w 16.0
    //   1907: dload #18
    //   1909: dmul
    //   1910: dstore #12
    //   1912: aload #7
    //   1914: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1917: ldc 'x_pos'
    //   1919: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1922: dstore #14
    //   1924: aload #7
    //   1926: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1929: ldc 'z_pos'
    //   1931: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1934: dstore #16
    //   1936: aload #7
    //   1938: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1941: ldc 'y_pos'
    //   1943: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1946: dstore #30
    //   1948: iconst_0
    //   1949: istore #34
    //   1951: iload #34
    //   1953: i2l
    //   1954: ldc2_w 20.0
    //   1957: dload #24
    //   1959: dmul
    //   1960: ldc2_w 20.0
    //   1963: dadd
    //   1964: invokestatic round : (D)J
    //   1967: lcmp
    //   1968: ifge -> 2055
    //   1971: ldc2_w 8.399999999999999
    //   1974: dload #18
    //   1976: dmul
    //   1977: dload #24
    //   1979: ldc2_w 0.25
    //   1982: dadd
    //   1983: dmul
    //   1984: invokestatic random : ()D
    //   1987: dmul
    //   1988: invokestatic random : ()D
    //   1991: dmul
    //   1992: dstore #28
    //   1994: aload_0
    //   1995: dconst_1
    //   1996: ldc2_w 90.0
    //   1999: dload #28
    //   2001: dconst_1
    //   2002: dmul
    //   2003: dload #28
    //   2005: ldc2_w 1.25
    //   2008: dmul
    //   2009: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2012: dconst_0
    //   2013: ldc2_w 12.0
    //   2016: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2019: dconst_1
    //   2020: dload #24
    //   2022: dadd
    //   2023: dmul
    //   2024: dload #14
    //   2026: dload #14
    //   2028: dload #30
    //   2030: dload #28
    //   2032: dsub
    //   2033: dload #30
    //   2035: dload #28
    //   2037: dadd
    //   2038: dconst_0
    //   2039: dload #16
    //   2041: dload #16
    //   2043: ldc_w 'jujutsucraft:particle_flame'
    //   2046: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2049: iinc #34, 1
    //   2052: goto -> 1951
    //   2055: iconst_0
    //   2056: istore #34
    //   2058: iload #34
    //   2060: i2l
    //   2061: ldc2_w 36.0
    //   2064: dconst_1
    //   2065: dload #24
    //   2067: dadd
    //   2068: dmul
    //   2069: invokestatic round : (D)J
    //   2072: lcmp
    //   2073: ifge -> 2243
    //   2076: aload_0
    //   2077: dconst_1
    //   2078: ldc2_w 90.0
    //   2081: dconst_0
    //   2082: ldc2_w 4.0
    //   2085: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2088: ldc2_w 2.0
    //   2091: ldc2_w 2.0
    //   2094: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2097: dconst_1
    //   2098: dload #24
    //   2100: dadd
    //   2101: dmul
    //   2102: dload #14
    //   2104: dload #14
    //   2106: dload #30
    //   2108: dload #30
    //   2110: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2113: dconst_0
    //   2114: dconst_1
    //   2115: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2118: dadd
    //   2119: dconst_0
    //   2120: dload #16
    //   2122: dload #16
    //   2124: invokestatic random : ()D
    //   2127: ldc2_w 0.5
    //   2130: dcmpg
    //   2131: ifge -> 2140
    //   2134: ldc_w 'cloud'
    //   2137: goto -> 2143
    //   2140: ldc_w 'flame'
    //   2143: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2146: dload #24
    //   2148: dconst_1
    //   2149: dcmpl
    //   2150: ifle -> 2237
    //   2153: aload #7
    //   2155: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2158: ldc 'cnt2'
    //   2160: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2163: dload #10
    //   2165: ldc2_w 5.0
    //   2168: dsub
    //   2169: ldc2_w 2.0
    //   2172: dmul
    //   2173: dload #18
    //   2175: dmul
    //   2176: dload #24
    //   2178: dmul
    //   2179: dcmpg
    //   2180: ifge -> 2237
    //   2183: aload_0
    //   2184: dconst_1
    //   2185: ldc2_w 90.0
    //   2188: dconst_0
    //   2189: ldc2_w 4.0
    //   2192: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2195: ldc2_w 4.0
    //   2198: ldc2_w 4.0
    //   2201: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2204: dconst_1
    //   2205: dload #24
    //   2207: dadd
    //   2208: dmul
    //   2209: dload #14
    //   2211: dload #14
    //   2213: dload #30
    //   2215: dload #30
    //   2217: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2220: dconst_0
    //   2221: dconst_1
    //   2222: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2225: dadd
    //   2226: dconst_0
    //   2227: dload #16
    //   2229: dload #16
    //   2231: ldc_w 'jujutsucraft:particle_flame'
    //   2234: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2237: iinc #34, 1
    //   2240: goto -> 2058
    //   2243: dload #24
    //   2245: dconst_1
    //   2246: dcmpl
    //   2247: ifle -> 2360
    //   2250: aload_0
    //   2251: instanceof net/minecraft/server/level/ServerLevel
    //   2254: ifeq -> 2360
    //   2257: aload_0
    //   2258: checkcast net/minecraft/server/level/ServerLevel
    //   2261: astore #34
    //   2263: aload #34
    //   2265: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2268: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2271: new net/minecraft/commands/CommandSourceStack
    //   2274: dup
    //   2275: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2278: new net/minecraft/world/phys/Vec3
    //   2281: dup
    //   2282: dload #14
    //   2284: dload #30
    //   2286: dload #16
    //   2288: invokespecial <init> : (DDD)V
    //   2291: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   2294: aload #34
    //   2296: iconst_4
    //   2297: ldc_w ''
    //   2300: ldc_w ''
    //   2303: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2306: aload #34
    //   2308: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2311: aconst_null
    //   2312: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2315: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   2318: ldc2_w 5.0
    //   2321: dload #24
    //   2323: dmul
    //   2324: ldc2_w 5.0
    //   2327: dload #24
    //   2329: dmul
    //   2330: ldc2_w 5.0
    //   2333: dload #24
    //   2335: dmul
    //   2336: ldc2_w 2.0
    //   2339: dload #24
    //   2341: dmul
    //   2342: ldc2_w 10.0
    //   2345: dload #24
    //   2347: dmul
    //   2348: invokestatic round : (D)J
    //   2351: <illegal opcode> makeConcatWithConstants : (DDDDJ)Ljava/lang/String;
    //   2356: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2359: pop
    //   2360: aload #7
    //   2362: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2365: ldc 'cnt2'
    //   2367: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2370: ldc2_w 15.0
    //   2373: dload #18
    //   2375: dmul
    //   2376: dload #24
    //   2378: dmul
    //   2379: ldc2_w 3.0
    //   2382: dadd
    //   2383: dcmpg
    //   2384: ifge -> 3670
    //   2387: aload #7
    //   2389: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2392: ldc_w 'Damage'
    //   2395: ldc2_w 46.0
    //   2398: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2401: aload #7
    //   2403: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2406: ldc_w 'Range'
    //   2409: ldc2_w 24.0
    //   2412: dload #18
    //   2414: dmul
    //   2415: dload #24
    //   2417: ldc2_w 0.25
    //   2420: dadd
    //   2421: dmul
    //   2422: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2425: aload #7
    //   2427: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2430: ldc_w 'projectile_type'
    //   2433: dconst_1
    //   2434: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2437: aload #7
    //   2439: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2442: ldc_w 'knockback'
    //   2445: ldc2_w 0.5
    //   2448: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2451: aload #7
    //   2453: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2456: ldc_w 'effect'
    //   2459: ldc2_w 3.0
    //   2462: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2465: aload #7
    //   2467: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2470: ldc_w 'ExtinctionBlock'
    //   2473: iconst_1
    //   2474: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2477: aload_0
    //   2478: dload #14
    //   2480: dload #30
    //   2482: dload #16
    //   2484: aload #7
    //   2486: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2489: aload #7
    //   2491: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2494: ldc_w 'ExtinctionBlock'
    //   2497: iconst_0
    //   2498: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2501: aload #7
    //   2503: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2506: ldc 'cnt2'
    //   2508: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2511: ldc2_w 3.0
    //   2514: dload #18
    //   2516: dmul
    //   2517: dload #24
    //   2519: dmul
    //   2520: ldc2_w 3.0
    //   2523: dadd
    //   2524: dcmpg
    //   2525: ifge -> 3254
    //   2528: aload #7
    //   2530: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2533: ldc_w 'cnt5'
    //   2536: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2539: dload #24
    //   2541: ldc2_w 2.0
    //   2544: invokestatic min : (DD)D
    //   2547: dcmpg
    //   2548: ifgt -> 2684
    //   2551: aload #7
    //   2553: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2556: ldc_w 'cnt5'
    //   2559: aload #7
    //   2561: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2564: ldc_w 'cnt5'
    //   2567: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2570: dconst_1
    //   2571: dadd
    //   2572: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2575: aload #7
    //   2577: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2580: ldc_w 'BlockRange'
    //   2583: ldc2_w 18.0
    //   2586: dload #18
    //   2588: dmul
    //   2589: dload #24
    //   2591: ldc2_w 0.25
    //   2594: dadd
    //   2595: dmul
    //   2596: ldc2_w 36.0
    //   2599: invokestatic min : (DD)D
    //   2602: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2605: aload #7
    //   2607: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2610: ldc_w 'BlockDamage'
    //   2613: ldc2_w 24.0
    //   2616: dload #18
    //   2618: dmul
    //   2619: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2622: aload #7
    //   2624: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2627: ldc_w 'effect'
    //   2630: ldc2_w 3.0
    //   2633: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2636: aload #7
    //   2638: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2641: ldc_w 'noParticle'
    //   2644: iconst_1
    //   2645: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2648: aload #7
    //   2650: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2653: ldc_w 'noEffect'
    //   2656: iconst_1
    //   2657: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2660: aload #7
    //   2662: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2665: ldc_w 'ExtinctionBlock'
    //   2668: iconst_1
    //   2669: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2672: aload_0
    //   2673: dload #14
    //   2675: dload #30
    //   2677: dload #16
    //   2679: aload #7
    //   2681: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2684: aload #8
    //   2686: instanceof net/minecraft/world/entity/LivingEntity
    //   2689: ifeq -> 2877
    //   2692: aload #8
    //   2694: instanceof net/minecraft/world/entity/LivingEntity
    //   2697: ifeq -> 2744
    //   2700: aload #8
    //   2702: checkcast net/minecraft/world/entity/LivingEntity
    //   2705: astore #34
    //   2707: aload #34
    //   2709: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   2712: invokevirtual get : ()Ljava/lang/Object;
    //   2715: checkcast net/minecraft/world/effect/MobEffect
    //   2718: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2721: ifeq -> 2744
    //   2724: aload #34
    //   2726: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   2729: invokevirtual get : ()Ljava/lang/Object;
    //   2732: checkcast net/minecraft/world/effect/MobEffect
    //   2735: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2738: invokevirtual m_19564_ : ()I
    //   2741: goto -> 2745
    //   2744: iconst_0
    //   2745: ifle -> 2877
    //   2748: aload #8
    //   2750: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2753: ldc_w 'Failed'
    //   2756: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2759: ifne -> 2877
    //   2762: aload #7
    //   2764: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2767: ldc_w 'Damage'
    //   2770: ldc2_w 46.0
    //   2773: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2776: aload #7
    //   2778: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2781: ldc_w 'Range'
    //   2784: ldc2_w 6.0
    //   2787: aload_0
    //   2788: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   2791: getfield DomainExpansionRadius : D
    //   2794: dmul
    //   2795: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2798: aload #7
    //   2800: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2803: ldc_w 'projectile_type'
    //   2806: dconst_1
    //   2807: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2810: aload #7
    //   2812: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2815: ldc_w 'knockback'
    //   2818: ldc2_w 0.5
    //   2821: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2824: aload #7
    //   2826: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2829: ldc_w 'effect'
    //   2832: ldc2_w 3.0
    //   2835: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2838: aload_0
    //   2839: aload #8
    //   2841: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2844: ldc_w 'x_pos_doma'
    //   2847: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2850: aload #8
    //   2852: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2855: ldc_w 'y_pos_doma'
    //   2858: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2861: aload #8
    //   2863: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2866: ldc_w 'z_pos_doma'
    //   2869: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2872: aload #7
    //   2874: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2877: aload_0
    //   2878: instanceof net/minecraft/world/level/Level
    //   2881: ifeq -> 3000
    //   2884: aload_0
    //   2885: checkcast net/minecraft/world/level/Level
    //   2888: astore #34
    //   2890: aload #34
    //   2892: invokevirtual m_5776_ : ()Z
    //   2895: ifne -> 2952
    //   2898: aload #34
    //   2900: aconst_null
    //   2901: dload #14
    //   2903: dload #30
    //   2905: dload #16
    //   2907: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2910: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2913: new net/minecraft/resources/ResourceLocation
    //   2916: dup
    //   2917: ldc_w 'jujutsucraft:flame_explode'
    //   2920: invokespecial <init> : (Ljava/lang/String;)V
    //   2923: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2928: checkcast net/minecraft/sounds/SoundEvent
    //   2931: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2934: ldc2_w 4.0
    //   2937: dload #24
    //   2939: ldc2_w 0.5
    //   2942: dadd
    //   2943: dmul
    //   2944: d2f
    //   2945: fconst_1
    //   2946: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2949: goto -> 3000
    //   2952: aload #34
    //   2954: dload #14
    //   2956: dload #30
    //   2958: dload #16
    //   2960: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2963: new net/minecraft/resources/ResourceLocation
    //   2966: dup
    //   2967: ldc_w 'jujutsucraft:flame_explode'
    //   2970: invokespecial <init> : (Ljava/lang/String;)V
    //   2973: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2978: checkcast net/minecraft/sounds/SoundEvent
    //   2981: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2984: ldc2_w 4.0
    //   2987: dload #24
    //   2989: ldc2_w 0.5
    //   2992: dadd
    //   2993: dmul
    //   2994: d2f
    //   2995: fconst_1
    //   2996: iconst_0
    //   2997: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3000: aload_0
    //   3001: instanceof net/minecraft/world/level/Level
    //   3004: ifeq -> 3127
    //   3007: aload_0
    //   3008: checkcast net/minecraft/world/level/Level
    //   3011: astore #34
    //   3013: aload #34
    //   3015: invokevirtual m_5776_ : ()Z
    //   3018: ifne -> 3077
    //   3021: aload #34
    //   3023: aconst_null
    //   3024: dload #14
    //   3026: dload #30
    //   3028: dload #16
    //   3030: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3033: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3036: new net/minecraft/resources/ResourceLocation
    //   3039: dup
    //   3040: ldc_w 'jujutsucraft:flame_explode'
    //   3043: invokespecial <init> : (Ljava/lang/String;)V
    //   3046: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3051: checkcast net/minecraft/sounds/SoundEvent
    //   3054: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3057: ldc2_w 4.0
    //   3060: dload #24
    //   3062: ldc2_w 0.5
    //   3065: dadd
    //   3066: dmul
    //   3067: d2f
    //   3068: ldc_w 0.75
    //   3071: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3074: goto -> 3127
    //   3077: aload #34
    //   3079: dload #14
    //   3081: dload #30
    //   3083: dload #16
    //   3085: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3088: new net/minecraft/resources/ResourceLocation
    //   3091: dup
    //   3092: ldc_w 'jujutsucraft:flame_explode'
    //   3095: invokespecial <init> : (Ljava/lang/String;)V
    //   3098: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3103: checkcast net/minecraft/sounds/SoundEvent
    //   3106: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3109: ldc2_w 4.0
    //   3112: dload #24
    //   3114: ldc2_w 0.5
    //   3117: dadd
    //   3118: dmul
    //   3119: d2f
    //   3120: ldc_w 0.75
    //   3123: iconst_0
    //   3124: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3127: aload_0
    //   3128: instanceof net/minecraft/world/level/Level
    //   3131: ifeq -> 3254
    //   3134: aload_0
    //   3135: checkcast net/minecraft/world/level/Level
    //   3138: astore #34
    //   3140: aload #34
    //   3142: invokevirtual m_5776_ : ()Z
    //   3145: ifne -> 3204
    //   3148: aload #34
    //   3150: aconst_null
    //   3151: dload #14
    //   3153: dload #30
    //   3155: dload #16
    //   3157: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3160: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3163: new net/minecraft/resources/ResourceLocation
    //   3166: dup
    //   3167: ldc_w 'jujutsucraft:flame_explode'
    //   3170: invokespecial <init> : (Ljava/lang/String;)V
    //   3173: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3178: checkcast net/minecraft/sounds/SoundEvent
    //   3181: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3184: ldc2_w 4.0
    //   3187: dload #24
    //   3189: ldc2_w 0.5
    //   3192: dadd
    //   3193: dmul
    //   3194: d2f
    //   3195: ldc_w 0.5
    //   3198: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3201: goto -> 3254
    //   3204: aload #34
    //   3206: dload #14
    //   3208: dload #30
    //   3210: dload #16
    //   3212: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3215: new net/minecraft/resources/ResourceLocation
    //   3218: dup
    //   3219: ldc_w 'jujutsucraft:flame_explode'
    //   3222: invokespecial <init> : (Ljava/lang/String;)V
    //   3225: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3230: checkcast net/minecraft/sounds/SoundEvent
    //   3233: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3236: ldc2_w 4.0
    //   3239: dload #24
    //   3241: ldc2_w 0.5
    //   3244: dadd
    //   3245: dmul
    //   3246: d2f
    //   3247: ldc_w 0.5
    //   3250: iconst_0
    //   3251: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3254: aload #7
    //   3256: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3259: ldc 'y_pos'
    //   3261: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3264: aload #7
    //   3266: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3269: ldc 'cnt2'
    //   3271: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3274: ldc2_w 2.0
    //   3277: dsub
    //   3278: ldc2_w 2.0
    //   3281: dmul
    //   3282: dadd
    //   3283: dstore #30
    //   3285: ldc2_w 5.0
    //   3288: dload #18
    //   3290: dmul
    //   3291: dstore #12
    //   3293: aload_0
    //   3294: instanceof net/minecraft/world/level/Level
    //   3297: ifeq -> 3416
    //   3300: aload_0
    //   3301: checkcast net/minecraft/world/level/Level
    //   3304: astore #34
    //   3306: aload #34
    //   3308: invokevirtual m_5776_ : ()Z
    //   3311: ifne -> 3368
    //   3314: aload #34
    //   3316: aconst_null
    //   3317: dload #14
    //   3319: dload #30
    //   3321: dload #16
    //   3323: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3326: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3329: new net/minecraft/resources/ResourceLocation
    //   3332: dup
    //   3333: ldc_w 'block.end_gateway.spawn'
    //   3336: invokespecial <init> : (Ljava/lang/String;)V
    //   3339: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3344: checkcast net/minecraft/sounds/SoundEvent
    //   3347: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3350: ldc2_w 4.0
    //   3353: dload #24
    //   3355: ldc2_w 0.5
    //   3358: dadd
    //   3359: dmul
    //   3360: d2f
    //   3361: fconst_1
    //   3362: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3365: goto -> 3416
    //   3368: aload #34
    //   3370: dload #14
    //   3372: dload #30
    //   3374: dload #16
    //   3376: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3379: new net/minecraft/resources/ResourceLocation
    //   3382: dup
    //   3383: ldc_w 'block.end_gateway.spawn'
    //   3386: invokespecial <init> : (Ljava/lang/String;)V
    //   3389: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3394: checkcast net/minecraft/sounds/SoundEvent
    //   3397: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3400: ldc2_w 4.0
    //   3403: dload #24
    //   3405: ldc2_w 0.5
    //   3408: dadd
    //   3409: dmul
    //   3410: d2f
    //   3411: fconst_1
    //   3412: iconst_0
    //   3413: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3416: aload_0
    //   3417: instanceof net/minecraft/world/level/Level
    //   3420: ifeq -> 3543
    //   3423: aload_0
    //   3424: checkcast net/minecraft/world/level/Level
    //   3427: astore #34
    //   3429: aload #34
    //   3431: invokevirtual m_5776_ : ()Z
    //   3434: ifne -> 3493
    //   3437: aload #34
    //   3439: aconst_null
    //   3440: dload #14
    //   3442: dload #30
    //   3444: dload #16
    //   3446: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3449: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3452: new net/minecraft/resources/ResourceLocation
    //   3455: dup
    //   3456: ldc_w 'block.end_gateway.spawn'
    //   3459: invokespecial <init> : (Ljava/lang/String;)V
    //   3462: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3467: checkcast net/minecraft/sounds/SoundEvent
    //   3470: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3473: ldc2_w 4.0
    //   3476: dload #24
    //   3478: ldc2_w 0.5
    //   3481: dadd
    //   3482: dmul
    //   3483: d2f
    //   3484: ldc_w 0.75
    //   3487: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3490: goto -> 3543
    //   3493: aload #34
    //   3495: dload #14
    //   3497: dload #30
    //   3499: dload #16
    //   3501: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3504: new net/minecraft/resources/ResourceLocation
    //   3507: dup
    //   3508: ldc_w 'block.end_gateway.spawn'
    //   3511: invokespecial <init> : (Ljava/lang/String;)V
    //   3514: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3519: checkcast net/minecraft/sounds/SoundEvent
    //   3522: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3525: ldc2_w 4.0
    //   3528: dload #24
    //   3530: ldc2_w 0.5
    //   3533: dadd
    //   3534: dmul
    //   3535: d2f
    //   3536: ldc_w 0.75
    //   3539: iconst_0
    //   3540: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3543: aload_0
    //   3544: instanceof net/minecraft/world/level/Level
    //   3547: ifeq -> 3670
    //   3550: aload_0
    //   3551: checkcast net/minecraft/world/level/Level
    //   3554: astore #34
    //   3556: aload #34
    //   3558: invokevirtual m_5776_ : ()Z
    //   3561: ifne -> 3620
    //   3564: aload #34
    //   3566: aconst_null
    //   3567: dload #14
    //   3569: dload #30
    //   3571: dload #16
    //   3573: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3576: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3579: new net/minecraft/resources/ResourceLocation
    //   3582: dup
    //   3583: ldc_w 'block.end_gateway.spawn'
    //   3586: invokespecial <init> : (Ljava/lang/String;)V
    //   3589: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3594: checkcast net/minecraft/sounds/SoundEvent
    //   3597: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3600: ldc2_w 4.0
    //   3603: dload #24
    //   3605: ldc2_w 0.5
    //   3608: dadd
    //   3609: dmul
    //   3610: d2f
    //   3611: ldc_w 0.5
    //   3614: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3617: goto -> 3670
    //   3620: aload #34
    //   3622: dload #14
    //   3624: dload #30
    //   3626: dload #16
    //   3628: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3631: new net/minecraft/resources/ResourceLocation
    //   3634: dup
    //   3635: ldc_w 'block.end_gateway.spawn'
    //   3638: invokespecial <init> : (Ljava/lang/String;)V
    //   3641: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3646: checkcast net/minecraft/sounds/SoundEvent
    //   3649: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3652: ldc2_w 4.0
    //   3655: dload #24
    //   3657: ldc2_w 0.5
    //   3660: dadd
    //   3661: dmul
    //   3662: d2f
    //   3663: ldc_w 0.5
    //   3666: iconst_0
    //   3667: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3670: aload #7
    //   3672: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3675: ldc 'cnt2'
    //   3677: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3680: ldc2_w 15.0
    //   3683: dload #10
    //   3685: dconst_1
    //   3686: dmul
    //   3687: dadd
    //   3688: dload #24
    //   3690: ldc2_w 0.5
    //   3693: dadd
    //   3694: dmul
    //   3695: dcmpl
    //   3696: iflt -> 3715
    //   3699: aload #7
    //   3701: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3704: invokevirtual m_5776_ : ()Z
    //   3707: ifne -> 3715
    //   3710: aload #7
    //   3712: invokevirtual m_146870_ : ()V
    //   3715: aload #7
    //   3717: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3720: ldc 'old_x'
    //   3722: dload_1
    //   3723: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3726: aload #7
    //   3728: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3731: ldc 'old_y'
    //   3733: dload_3
    //   3734: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3737: aload #7
    //   3739: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3742: ldc 'old_z'
    //   3744: dload #5
    //   3746: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3749: return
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
    //   #46	-> 89
    //   #47	-> 92
    //   #48	-> 127
    //   #49	-> 138
    //   #50	-> 149
    //   #51	-> 160
    //   #52	-> 163
    //   #53	-> 178
    //   #54	-> 187
    //   #55	-> 203
    //   #56	-> 244
    //   #57	-> 259
    //   #58	-> 262
    //   #59	-> 282
    //   #60	-> 302
    //   #62	-> 322
    //   #63	-> 326
    //   #64	-> 336
    //   #65	-> 346
    //   #66	-> 356
    //   #67	-> 366
    //   #68	-> 376
    //   #69	-> 386
    //   #70	-> 401
    //   #71	-> 411
    //   #75	-> 421
    //   #76	-> 425
    //   #77	-> 460
    //   #78	-> 475
    //   #79	-> 517
    //   #78	-> 520
    //   #84	-> 523
    //   #85	-> 536
    //   #86	-> 551
    //   #87	-> 566
    //   #90	-> 580
    //   #91	-> 602
    //   #92	-> 616
    //   #93	-> 630
    //   #94	-> 645
    //   #95	-> 680
    //   #96	-> 695
    //   #97	-> 708
    //   #98	-> 735
    //   #99	-> 748
    //   #100	-> 775
    //   #101	-> 788
    //   #102	-> 796
    //   #104	-> 839
    //   #107	-> 876
    //   #108	-> 889
    //   #109	-> 897
    //   #111	-> 942
    //   #115	-> 981
    //   #116	-> 994
    //   #117	-> 1020
    //   #118	-> 1030
    //   #119	-> 1043
    //   #121	-> 1069
    //   #122	-> 1083
    //   #123	-> 1097
    //   #124	-> 1111
    //   #125	-> 1125
    //   #126	-> 1139
    //   #127	-> 1151
    //   #128	-> 1161
    //   #129	-> 1173
    //   #130	-> 1245
    //   #132	-> 1256
    //   #133	-> 1271
    //   #134	-> 1286
    //   #135	-> 1301
    //   #136	-> 1312
    //   #137	-> 1323
    //   #139	-> 1335
    //   #140	-> 1348
    //   #142	-> 1357
    //   #143	-> 1361
    //   #144	-> 1405
    //   #143	-> 1423
    //   #145	-> 1426
    //   #146	-> 1441
    //   #147	-> 1488
    //   #146	-> 1516
    //   #149	-> 1519
    //   #150	-> 1549
    //   #151	-> 1560
    //   #152	-> 1575
    //   #153	-> 1590
    //   #154	-> 1605
    //   #140	-> 1608
    //   #157	-> 1614
    //   #158	-> 1662
    //   #160	-> 1671
    //   #163	-> 1685
    //   #164	-> 1694
    //   #165	-> 1710
    //   #166	-> 1718
    //   #167	-> 1776
    //   #168	-> 1788
    //   #169	-> 1824
    //   #173	-> 1836
    //   #174	-> 1851
    //   #175	-> 1872
    //   #176	-> 1882
    //   #177	-> 1904
    //   #178	-> 1912
    //   #179	-> 1924
    //   #180	-> 1936
    //   #181	-> 1948
    //   #182	-> 1971
    //   #183	-> 1994
    //   #181	-> 2049
    //   #186	-> 2055
    //   #187	-> 2076
    //   #188	-> 2124
    //   #187	-> 2143
    //   #189	-> 2146
    //   #190	-> 2153
    //   #191	-> 2183
    //   #186	-> 2237
    //   #196	-> 2243
    //   #197	-> 2250
    //   #198	-> 2263
    //   #199	-> 2303
    //   #200	-> 2348
    //   #198	-> 2356
    //   #202	-> 2360
    //   #203	-> 2387
    //   #204	-> 2401
    //   #205	-> 2425
    //   #206	-> 2437
    //   #207	-> 2451
    //   #208	-> 2465
    //   #209	-> 2477
    //   #210	-> 2489
    //   #211	-> 2501
    //   #212	-> 2528
    //   #213	-> 2551
    //   #214	-> 2575
    //   #215	-> 2605
    //   #216	-> 2622
    //   #217	-> 2636
    //   #218	-> 2648
    //   #219	-> 2660
    //   #220	-> 2672
    //   #222	-> 2684
    //   #223	-> 2692
    //   #224	-> 2750
    //   #225	-> 2762
    //   #226	-> 2776
    //   #227	-> 2798
    //   #228	-> 2810
    //   #229	-> 2824
    //   #230	-> 2838
    //   #233	-> 2877
    //   #234	-> 2890
    //   #235	-> 2898
    //   #237	-> 2952
    //   #240	-> 3000
    //   #241	-> 3013
    //   #242	-> 3021
    //   #245	-> 3077
    //   #248	-> 3127
    //   #249	-> 3140
    //   #250	-> 3148
    //   #253	-> 3204
    //   #257	-> 3254
    //   #258	-> 3285
    //   #259	-> 3293
    //   #260	-> 3306
    //   #261	-> 3314
    //   #263	-> 3368
    //   #266	-> 3416
    //   #267	-> 3429
    //   #268	-> 3437
    //   #271	-> 3493
    //   #274	-> 3543
    //   #275	-> 3556
    //   #276	-> 3564
    //   #278	-> 3620
    //   #283	-> 3670
    //   #284	-> 3699
    //   #285	-> 3710
    //   #288	-> 3715
    //   #289	-> 3726
    //   #290	-> 3737
    //   #291	-> 3749
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   60	26	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   107	20	32	_datEntL1	Lnet/mcreator/jujutsucraft/entity/FlameArrowEntity;
    //   401	20	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   326	95	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   475	48	34	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   425	98	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   551	15	33	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/FlameArrowEntity;
    //   660	20	33	_datEntL33	Lnet/mcreator/jujutsucraft/entity/FlameArrowEntity;
    //   708	27	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   748	27	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   788	88	34	_level	Lnet/minecraft/world/level/Level;
    //   889	92	34	_level	Lnet/minecraft/world/level/Level;
    //   994	26	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1043	26	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1286	15	34	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/FlameArrowEntity;
    //   1441	78	36	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   1361	158	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   1351	263	34	index0	I
    //   1733	37	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1951	104	34	index1	I
    //   2058	185	34	index2	I
    //   2263	97	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2707	37	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2890	110	34	_level	Lnet/minecraft/world/level/Level;
    //   3013	114	34	_level	Lnet/minecraft/world/level/Level;
    //   3140	114	34	_level	Lnet/minecraft/world/level/Level;
    //   3306	110	34	_level	Lnet/minecraft/world/level/Level;
    //   3429	114	34	_level	Lnet/minecraft/world/level/Level;
    //   3556	114	34	_level	Lnet/minecraft/world/level/Level;
    //   1685	1985	33	_datEntL33	Lnet/mcreator/jujutsucraft/entity/FlameArrowEntity;
    //   580	3135	32	_datEntL1	Lnet/mcreator/jujutsucraft/entity/FlameArrowEntity;
    //   0	3750	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3750	1	x	D
    //   0	3750	3	y	D
    //   0	3750	5	z	D
    //   0	3750	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	3741	8	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	3738	9	logic_attack	Z
    //   15	3735	10	strength	D
    //   18	3732	12	range	D
    //   21	3729	14	x_pos	D
    //   24	3726	16	z_pos	D
    //   27	3723	18	CNT6	D
    //   30	3720	20	y_power	D
    //   33	3717	22	z_power	D
    //   36	3714	24	DUST_AMOUNT	D
    //   39	3711	26	x_power	D
    //   42	3708	28	num1	D
    //   45	3705	30	y_pos	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIFlameArrowProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */