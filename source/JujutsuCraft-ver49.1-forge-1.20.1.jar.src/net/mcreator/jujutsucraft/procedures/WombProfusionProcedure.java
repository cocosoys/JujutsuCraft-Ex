package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class WombProfusionProcedure {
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
    //   33: dconst_0
    //   34: dstore #26
    //   36: dconst_0
    //   37: dstore #28
    //   39: dconst_0
    //   40: dstore #30
    //   42: aload_0
    //   43: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   46: getfield DomainExpansionRadius : D
    //   49: aload #7
    //   51: instanceof net/minecraft/world/entity/LivingEntity
    //   54: ifeq -> 101
    //   57: aload #7
    //   59: checkcast net/minecraft/world/entity/LivingEntity
    //   62: astore #32
    //   64: aload #32
    //   66: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   69: invokevirtual get : ()Ljava/lang/Object;
    //   72: checkcast net/minecraft/world/effect/MobEffect
    //   75: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   78: ifeq -> 101
    //   81: aload #32
    //   83: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   86: invokevirtual get : ()Ljava/lang/Object;
    //   89: checkcast net/minecraft/world/effect/MobEffect
    //   92: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   95: invokevirtual m_19564_ : ()I
    //   98: goto -> 102
    //   101: iconst_0
    //   102: ifle -> 110
    //   105: bipush #18
    //   107: goto -> 111
    //   110: iconst_2
    //   111: i2d
    //   112: dmul
    //   113: dstore #28
    //   115: aload #7
    //   117: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   120: ldc 'x_pos_doma'
    //   122: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   125: dstore #8
    //   127: aload #7
    //   129: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   132: ldc 'y_pos_doma'
    //   134: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   137: dstore #16
    //   139: aload #7
    //   141: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   144: ldc 'z_pos_doma'
    //   146: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   149: dstore #10
    //   151: aload #7
    //   153: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   156: ldc 'select'
    //   158: ldc2_w 18.0
    //   161: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   164: aload_0
    //   165: dload_1
    //   166: dload_3
    //   167: dload #5
    //   169: aload #7
    //   171: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   174: aload #7
    //   176: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   179: ldc 'cnt1'
    //   181: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   184: dconst_0
    //   185: dcmpl
    //   186: ifle -> 1437
    //   189: aload #7
    //   191: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   194: ldc 'cnt1'
    //   196: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   199: dconst_1
    //   200: dcmpl
    //   201: ifne -> 527
    //   204: aload #7
    //   206: instanceof net/minecraft/world/entity/LivingEntity
    //   209: ifeq -> 228
    //   212: aload #7
    //   214: checkcast net/minecraft/world/entity/LivingEntity
    //   217: astore #32
    //   219: aload #32
    //   221: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   224: iconst_1
    //   225: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   228: new net/minecraft/world/phys/Vec3
    //   231: dup
    //   232: dload #8
    //   234: dload #16
    //   236: dload #10
    //   238: invokespecial <init> : (DDD)V
    //   241: astore #32
    //   243: aload_0
    //   244: ldc net/minecraft/world/entity/Entity
    //   246: new net/minecraft/world/phys/AABB
    //   249: dup
    //   250: aload #32
    //   252: aload #32
    //   254: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   257: dload #28
    //   259: ldc2_w 2.0
    //   262: ddiv
    //   263: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   266: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   271: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   276: astore #33
    //   278: aload #33
    //   280: invokeinterface iterator : ()Ljava/util/Iterator;
    //   285: astore #34
    //   287: aload #34
    //   289: invokeinterface hasNext : ()Z
    //   294: ifeq -> 426
    //   297: aload #34
    //   299: invokeinterface next : ()Ljava/lang/Object;
    //   304: checkcast net/minecraft/world/entity/Entity
    //   307: astore #35
    //   309: aload #35
    //   311: instanceof net/minecraft/world/entity/LivingEntity
    //   314: ifeq -> 423
    //   317: aload #35
    //   319: astore #36
    //   321: aload #36
    //   323: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   326: invokevirtual m_5776_ : ()Z
    //   329: ifne -> 423
    //   332: aload #36
    //   334: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   337: ifnull -> 423
    //   340: aload #36
    //   342: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   345: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   348: new net/minecraft/commands/CommandSourceStack
    //   351: dup
    //   352: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   355: aload #36
    //   357: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   360: aload #36
    //   362: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   365: aload #36
    //   367: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   370: instanceof net/minecraft/server/level/ServerLevel
    //   373: ifeq -> 387
    //   376: aload #36
    //   378: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   381: checkcast net/minecraft/server/level/ServerLevel
    //   384: goto -> 388
    //   387: aconst_null
    //   388: iconst_4
    //   389: aload #36
    //   391: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   394: invokeinterface getString : ()Ljava/lang/String;
    //   399: aload #36
    //   401: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   404: aload #36
    //   406: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   409: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   412: aload #36
    //   414: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   417: ldc 'effect give @s blindness 2 0 true'
    //   419: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   422: pop
    //   423: goto -> 287
    //   426: aload_0
    //   427: instanceof net/minecraft/world/level/Level
    //   430: ifeq -> 527
    //   433: aload_0
    //   434: checkcast net/minecraft/world/level/Level
    //   437: astore #32
    //   439: aload #32
    //   441: invokevirtual m_5776_ : ()Z
    //   444: ifne -> 490
    //   447: aload #32
    //   449: aconst_null
    //   450: dload_1
    //   451: dload_3
    //   452: dload #5
    //   454: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   457: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   460: new net/minecraft/resources/ResourceLocation
    //   463: dup
    //   464: ldc 'jujutsucraft:slow_motion_end'
    //   466: invokespecial <init> : (Ljava/lang/String;)V
    //   469: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   474: checkcast net/minecraft/sounds/SoundEvent
    //   477: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   480: ldc_w 3.0
    //   483: fconst_1
    //   484: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   487: goto -> 527
    //   490: aload #32
    //   492: dload_1
    //   493: dload_3
    //   494: dload #5
    //   496: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   499: new net/minecraft/resources/ResourceLocation
    //   502: dup
    //   503: ldc 'jujutsucraft:slow_motion_end'
    //   505: invokespecial <init> : (Ljava/lang/String;)V
    //   508: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   513: checkcast net/minecraft/sounds/SoundEvent
    //   516: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   519: ldc_w 3.0
    //   522: fconst_1
    //   523: iconst_0
    //   524: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   527: aload #7
    //   529: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   532: ldc 'cnt1'
    //   534: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   537: ldc2_w 33.0
    //   540: dcmpl
    //   541: ifle -> 1292
    //   544: aload #7
    //   546: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   549: ldc 'cnt1'
    //   551: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   554: ldc2_w 34.0
    //   557: dcmpl
    //   558: ifne -> 1292
    //   561: aload #7
    //   563: invokevirtual m_146908_ : ()F
    //   566: f2d
    //   567: dstore #24
    //   569: aload #7
    //   571: invokevirtual m_146909_ : ()F
    //   574: f2d
    //   575: dstore #18
    //   577: dload #8
    //   579: dload #16
    //   581: dload #10
    //   583: aload #7
    //   585: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   588: aload #7
    //   590: astore #32
    //   592: aload #32
    //   594: aload #7
    //   596: invokevirtual m_146908_ : ()F
    //   599: invokevirtual m_146922_ : (F)V
    //   602: aload #32
    //   604: fconst_0
    //   605: invokevirtual m_146926_ : (F)V
    //   608: aload #32
    //   610: aload #32
    //   612: invokevirtual m_146908_ : ()F
    //   615: invokevirtual m_5618_ : (F)V
    //   618: aload #32
    //   620: aload #32
    //   622: invokevirtual m_146908_ : ()F
    //   625: invokevirtual m_5616_ : (F)V
    //   628: aload #32
    //   630: aload #32
    //   632: invokevirtual m_146908_ : ()F
    //   635: putfield f_19859_ : F
    //   638: aload #32
    //   640: aload #32
    //   642: invokevirtual m_146909_ : ()F
    //   645: putfield f_19860_ : F
    //   648: aload #32
    //   650: instanceof net/minecraft/world/entity/LivingEntity
    //   653: ifeq -> 683
    //   656: aload #32
    //   658: checkcast net/minecraft/world/entity/LivingEntity
    //   661: astore #33
    //   663: aload #33
    //   665: aload #33
    //   667: invokevirtual m_146908_ : ()F
    //   670: putfield f_20884_ : F
    //   673: aload #33
    //   675: aload #33
    //   677: invokevirtual m_146908_ : ()F
    //   680: putfield f_20886_ : F
    //   683: dload #8
    //   685: dstore #14
    //   687: dload #16
    //   689: dstore #20
    //   691: dload #10
    //   693: dstore #22
    //   695: iconst_0
    //   696: istore #32
    //   698: iload #32
    //   700: bipush #100
    //   702: if_icmpge -> 753
    //   705: aload_0
    //   706: dload #14
    //   708: dload #20
    //   710: dconst_1
    //   711: dsub
    //   712: dload #22
    //   714: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   717: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   722: invokevirtual m_60815_ : ()Z
    //   725: ifne -> 753
    //   728: dload #20
    //   730: dconst_1
    //   731: dsub
    //   732: dstore #20
    //   734: dload #20
    //   736: dconst_0
    //   737: dcmpg
    //   738: ifgt -> 747
    //   741: dconst_0
    //   742: dstore #20
    //   744: goto -> 753
    //   747: iinc #32, 1
    //   750: goto -> 698
    //   753: dload #8
    //   755: aload #7
    //   757: invokevirtual m_146908_ : ()F
    //   760: ldc_w 90.0
    //   763: fadd
    //   764: f2d
    //   765: invokestatic toRadians : (D)D
    //   768: invokestatic cos : (D)D
    //   771: dconst_0
    //   772: invokestatic toRadians : (D)D
    //   775: invokestatic cos : (D)D
    //   778: dmul
    //   779: aload_0
    //   780: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   783: getfield DomainExpansionRadius : D
    //   786: ldc2_w 6.0
    //   789: dsub
    //   790: dmul
    //   791: dsub
    //   792: dstore #14
    //   794: dload #10
    //   796: aload #7
    //   798: invokevirtual m_146908_ : ()F
    //   801: ldc_w 90.0
    //   804: fadd
    //   805: f2d
    //   806: invokestatic toRadians : (D)D
    //   809: invokestatic sin : (D)D
    //   812: dconst_0
    //   813: invokestatic toRadians : (D)D
    //   816: invokestatic cos : (D)D
    //   819: dmul
    //   820: aload_0
    //   821: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   824: getfield DomainExpansionRadius : D
    //   827: ldc2_w 6.0
    //   830: dsub
    //   831: dmul
    //   832: dsub
    //   833: dstore #22
    //   835: aload #7
    //   837: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   840: ldc_w 'NameRanged'
    //   843: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   846: dconst_0
    //   847: dcmpl
    //   848: ifne -> 865
    //   851: aload #7
    //   853: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   856: ldc_w 'NameRanged'
    //   859: invokestatic random : ()D
    //   862: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   865: aload_0
    //   866: instanceof net/minecraft/server/level/ServerLevel
    //   869: ifeq -> 1183
    //   872: aload_0
    //   873: checkcast net/minecraft/server/level/ServerLevel
    //   876: astore #32
    //   878: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_WOMB_PROFUSION : Lnet/minecraftforge/registries/RegistryObject;
    //   881: invokevirtual get : ()Ljava/lang/Object;
    //   884: checkcast net/minecraft/world/entity/EntityType
    //   887: aload #32
    //   889: aconst_null
    //   890: aconst_null
    //   891: dload #14
    //   893: dload #20
    //   895: dload #22
    //   897: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   900: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   903: iconst_0
    //   904: iconst_0
    //   905: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   908: astore #33
    //   910: aload #33
    //   912: ifnull -> 1183
    //   915: aload #33
    //   917: aload_0
    //   918: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   923: invokeinterface m_188501_ : ()F
    //   928: ldc_w 360.0
    //   931: fmul
    //   932: invokevirtual m_146922_ : (F)V
    //   935: aload #33
    //   937: astore #34
    //   939: aload #34
    //   941: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   944: invokevirtual m_5776_ : ()Z
    //   947: ifne -> 1042
    //   950: aload #34
    //   952: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   955: ifnull -> 1042
    //   958: aload #34
    //   960: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   963: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   966: new net/minecraft/commands/CommandSourceStack
    //   969: dup
    //   970: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   973: aload #34
    //   975: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   978: aload #34
    //   980: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   983: aload #34
    //   985: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   988: instanceof net/minecraft/server/level/ServerLevel
    //   991: ifeq -> 1005
    //   994: aload #34
    //   996: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   999: checkcast net/minecraft/server/level/ServerLevel
    //   1002: goto -> 1006
    //   1005: aconst_null
    //   1006: iconst_4
    //   1007: aload #34
    //   1009: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1012: invokeinterface getString : ()Ljava/lang/String;
    //   1017: aload #34
    //   1019: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1022: aload #34
    //   1024: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1027: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1030: aload #34
    //   1032: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1035: ldc_w 'data merge entity @s {Invulnerable:1b}'
    //   1038: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1041: pop
    //   1042: aload #33
    //   1044: astore #34
    //   1046: aload #34
    //   1048: aload #7
    //   1050: invokevirtual m_146908_ : ()F
    //   1053: invokevirtual m_146922_ : (F)V
    //   1056: aload #34
    //   1058: fconst_0
    //   1059: invokevirtual m_146926_ : (F)V
    //   1062: aload #34
    //   1064: aload #34
    //   1066: invokevirtual m_146908_ : ()F
    //   1069: invokevirtual m_5618_ : (F)V
    //   1072: aload #34
    //   1074: aload #34
    //   1076: invokevirtual m_146908_ : ()F
    //   1079: invokevirtual m_5616_ : (F)V
    //   1082: aload #34
    //   1084: aload #34
    //   1086: invokevirtual m_146908_ : ()F
    //   1089: putfield f_19859_ : F
    //   1092: aload #34
    //   1094: aload #34
    //   1096: invokevirtual m_146909_ : ()F
    //   1099: putfield f_19860_ : F
    //   1102: aload #34
    //   1104: instanceof net/minecraft/world/entity/LivingEntity
    //   1107: ifeq -> 1137
    //   1110: aload #34
    //   1112: checkcast net/minecraft/world/entity/LivingEntity
    //   1115: astore #35
    //   1117: aload #35
    //   1119: aload #35
    //   1121: invokevirtual m_146908_ : ()F
    //   1124: putfield f_20884_ : F
    //   1127: aload #35
    //   1129: aload #35
    //   1131: invokevirtual m_146908_ : ()F
    //   1134: putfield f_20886_ : F
    //   1137: aload #33
    //   1139: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1142: ldc_w 'NameRanged_ranged'
    //   1145: aload #7
    //   1147: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1150: ldc_w 'NameRanged'
    //   1153: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1156: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1159: aload #33
    //   1161: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1164: ldc_w 'OWNER_UUID'
    //   1167: aload #7
    //   1169: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1172: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1175: aload #32
    //   1177: aload #33
    //   1179: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1182: pop
    //   1183: aload #7
    //   1185: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1188: ldc 'y_pos_doma'
    //   1190: dload #20
    //   1192: dconst_1
    //   1193: dadd
    //   1194: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1197: aload #7
    //   1199: astore #32
    //   1201: aload #32
    //   1203: dload #24
    //   1205: d2f
    //   1206: invokevirtual m_146922_ : (F)V
    //   1209: aload #32
    //   1211: dload #18
    //   1213: d2f
    //   1214: invokevirtual m_146926_ : (F)V
    //   1217: aload #32
    //   1219: aload #32
    //   1221: invokevirtual m_146908_ : ()F
    //   1224: invokevirtual m_5618_ : (F)V
    //   1227: aload #32
    //   1229: aload #32
    //   1231: invokevirtual m_146908_ : ()F
    //   1234: invokevirtual m_5616_ : (F)V
    //   1237: aload #32
    //   1239: aload #32
    //   1241: invokevirtual m_146908_ : ()F
    //   1244: putfield f_19859_ : F
    //   1247: aload #32
    //   1249: aload #32
    //   1251: invokevirtual m_146909_ : ()F
    //   1254: putfield f_19860_ : F
    //   1257: aload #32
    //   1259: instanceof net/minecraft/world/entity/LivingEntity
    //   1262: ifeq -> 1292
    //   1265: aload #32
    //   1267: checkcast net/minecraft/world/entity/LivingEntity
    //   1270: astore #33
    //   1272: aload #33
    //   1274: aload #33
    //   1276: invokevirtual m_146908_ : ()F
    //   1279: putfield f_20884_ : F
    //   1282: aload #33
    //   1284: aload #33
    //   1286: invokevirtual m_146908_ : ()F
    //   1289: putfield f_20886_ : F
    //   1292: invokestatic random : ()D
    //   1295: ldc2_w 360.0
    //   1298: dmul
    //   1299: invokestatic toRadians : (D)D
    //   1302: dstore #12
    //   1304: aload #7
    //   1306: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1309: ldc 'cnt1'
    //   1311: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1314: dconst_1
    //   1315: dmul
    //   1316: dstore #30
    //   1318: ldc2_w 4.0
    //   1321: invokestatic toRadians : (D)D
    //   1324: dstore #26
    //   1326: iconst_0
    //   1327: istore #32
    //   1329: iload #32
    //   1331: bipush #90
    //   1333: if_icmpge -> 1437
    //   1336: dload #8
    //   1338: dload #12
    //   1340: invokestatic sin : (D)D
    //   1343: dload #30
    //   1345: dmul
    //   1346: dadd
    //   1347: dstore #14
    //   1349: dload #16
    //   1351: dstore #20
    //   1353: dload #10
    //   1355: dload #12
    //   1357: invokestatic cos : (D)D
    //   1360: dload #30
    //   1362: dmul
    //   1363: dadd
    //   1364: dstore #22
    //   1366: invokestatic random : ()D
    //   1369: ldc2_w 0.5
    //   1372: dcmpg
    //   1373: ifge -> 1424
    //   1376: aload_0
    //   1377: instanceof net/minecraft/server/level/ServerLevel
    //   1380: ifeq -> 1424
    //   1383: aload_0
    //   1384: checkcast net/minecraft/server/level/ServerLevel
    //   1387: astore #33
    //   1389: aload #33
    //   1391: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1394: dload #14
    //   1396: dload #20
    //   1398: dload #22
    //   1400: iconst_1
    //   1401: ldc2_w 0.25
    //   1404: dload #30
    //   1406: ldc2_w 10.0
    //   1409: ddiv
    //   1410: ldc2_w 0.25
    //   1413: invokestatic max : (DD)D
    //   1416: ldc2_w 0.25
    //   1419: dconst_0
    //   1420: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1423: pop
    //   1424: dload #12
    //   1426: dload #26
    //   1428: dadd
    //   1429: dstore #12
    //   1431: iinc #32, 1
    //   1434: goto -> 1329
    //   1437: aload_0
    //   1438: aload #7
    //   1440: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1443: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #29	-> 0
    //   #30	-> 5
    //   #31	-> 6
    //   #32	-> 9
    //   #33	-> 12
    //   #34	-> 15
    //   #35	-> 18
    //   #36	-> 21
    //   #37	-> 24
    //   #38	-> 27
    //   #39	-> 30
    //   #40	-> 33
    //   #41	-> 36
    //   #42	-> 39
    //   #44	-> 42
    //   #43	-> 43
    //   #44	-> 49
    //   #45	-> 115
    //   #46	-> 127
    //   #47	-> 139
    //   #48	-> 151
    //   #49	-> 164
    //   #50	-> 174
    //   #51	-> 189
    //   #52	-> 204
    //   #53	-> 219
    //   #55	-> 228
    //   #56	-> 243
    //   #57	-> 278
    //   #58	-> 309
    //   #60	-> 317
    //   #61	-> 321
    //   #62	-> 340
    //   #63	-> 391
    //   #62	-> 419
    //   #67	-> 423
    //   #69	-> 426
    //   #70	-> 439
    //   #71	-> 447
    //   #73	-> 490
    //   #77	-> 527
    //   #78	-> 544
    //   #79	-> 561
    //   #80	-> 569
    //   #81	-> 577
    //   #83	-> 588
    //   #84	-> 592
    //   #85	-> 602
    //   #86	-> 608
    //   #87	-> 618
    //   #88	-> 628
    //   #89	-> 638
    //   #90	-> 648
    //   #91	-> 663
    //   #92	-> 673
    //   #95	-> 683
    //   #96	-> 687
    //   #97	-> 691
    //   #98	-> 695
    //   #99	-> 705
    //   #100	-> 728
    //   #101	-> 734
    //   #102	-> 741
    //   #103	-> 744
    //   #98	-> 747
    //   #109	-> 753
    //   #110	-> 794
    //   #111	-> 835
    //   #112	-> 851
    //   #114	-> 865
    //   #115	-> 878
    //   #116	-> 910
    //   #117	-> 915
    //   #119	-> 935
    //   #120	-> 939
    //   #121	-> 958
    //   #122	-> 1009
    //   #121	-> 1038
    //   #126	-> 1042
    //   #127	-> 1046
    //   #128	-> 1056
    //   #129	-> 1062
    //   #130	-> 1072
    //   #131	-> 1082
    //   #132	-> 1092
    //   #133	-> 1102
    //   #134	-> 1117
    //   #135	-> 1127
    //   #138	-> 1137
    //   #139	-> 1159
    //   #140	-> 1175
    //   #143	-> 1183
    //   #145	-> 1197
    //   #146	-> 1201
    //   #147	-> 1209
    //   #148	-> 1217
    //   #149	-> 1227
    //   #150	-> 1237
    //   #151	-> 1247
    //   #152	-> 1257
    //   #153	-> 1272
    //   #154	-> 1282
    //   #159	-> 1292
    //   #160	-> 1304
    //   #161	-> 1318
    //   #162	-> 1326
    //   #163	-> 1336
    //   #164	-> 1349
    //   #165	-> 1353
    //   #166	-> 1366
    //   #167	-> 1376
    //   #168	-> 1389
    //   #170	-> 1424
    //   #162	-> 1431
    //   #173	-> 1437
    //   #174	-> 1443
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   64	37	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   219	9	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   321	102	36	_ent	Lnet/minecraft/world/entity/Entity;
    //   309	114	35	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   243	183	32	_center	Lnet/minecraft/world/phys/Vec3;
    //   278	148	33	_entfound	Ljava/util/List;
    //   439	88	32	_level	Lnet/minecraft/world/level/Level;
    //   663	20	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   592	91	32	_ent	Lnet/minecraft/world/entity/Entity;
    //   698	55	32	index0	I
    //   939	103	34	_ent	Lnet/minecraft/world/entity/Entity;
    //   1117	20	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1046	91	34	_ent	Lnet/minecraft/world/entity/Entity;
    //   910	273	33	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   878	305	32	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1272	20	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1201	91	32	_ent	Lnet/minecraft/world/entity/Entity;
    //   1389	35	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1329	108	32	index1	I
    //   0	1444	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1444	1	x	D
    //   0	1444	3	y	D
    //   0	1444	5	z	D
    //   0	1444	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1435	8	x_center	D
    //   12	1432	10	z_center	D
    //   15	1429	12	num1	D
    //   18	1426	14	x_pos	D
    //   21	1423	16	y_center	D
    //   24	1420	18	pitch	D
    //   27	1417	20	y_pos	D
    //   30	1414	22	z_pos	D
    //   33	1411	24	yaw	D
    //   36	1408	26	num3	D
    //   39	1405	28	dis	D
    //   42	1402	30	num2	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   278	148	33	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WombProfusionProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */