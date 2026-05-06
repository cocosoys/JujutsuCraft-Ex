package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class WhenEntityDieProcedure {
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
    //   27: ldc ''
    //   29: astore #22
    //   31: ldc ''
    //   33: astore #23
    //   35: ldc ''
    //   37: astore #24
    //   39: ldc ''
    //   41: astore #25
    //   43: aconst_null
    //   44: astore #26
    //   46: iconst_0
    //   47: istore #27
    //   49: iconst_0
    //   50: istore #28
    //   52: iconst_0
    //   53: istore #29
    //   55: aload #7
    //   57: ldc 'empty'
    //   59: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   62: aload #7
    //   64: instanceof net/minecraft/world/entity/Mob
    //   67: ifeq -> 85
    //   70: aload #7
    //   72: checkcast net/minecraft/world/entity/Mob
    //   75: astore #30
    //   77: aload #30
    //   79: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   82: goto -> 86
    //   85: aconst_null
    //   86: astore #26
    //   88: aload #7
    //   90: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   93: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   96: new net/minecraft/resources/ResourceLocation
    //   99: dup
    //   100: ldc 'forge:ranged_ammo'
    //   102: invokespecial <init> : (Ljava/lang/String;)V
    //   105: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   108: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   111: ifne -> 3069
    //   114: aload #7
    //   116: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   119: ldc 'Shikigami'
    //   121: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   124: ifne -> 3069
    //   127: aload #7
    //   129: instanceof net/minecraft/world/entity/player/Player
    //   132: ifeq -> 322
    //   135: new net/minecraft/world/phys/Vec3
    //   138: dup
    //   139: dload_1
    //   140: dload_3
    //   141: dload #5
    //   143: invokespecial <init> : (DDD)V
    //   146: astore #30
    //   148: aload_0
    //   149: ldc net/minecraft/world/entity/Entity
    //   151: new net/minecraft/world/phys/AABB
    //   154: dup
    //   155: aload #30
    //   157: aload #30
    //   159: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   162: ldc2_w 40.0
    //   165: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   168: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   173: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   178: astore #31
    //   180: aload #31
    //   182: invokeinterface iterator : ()Ljava/util/Iterator;
    //   187: astore #32
    //   189: aload #32
    //   191: invokeinterface hasNext : ()Z
    //   196: ifeq -> 322
    //   199: aload #32
    //   201: invokeinterface next : ()Ljava/lang/Object;
    //   206: checkcast net/minecraft/world/entity/Entity
    //   209: astore #33
    //   211: aload #33
    //   213: instanceof net/minecraft/world/entity/Mob
    //   216: ifeq -> 234
    //   219: aload #33
    //   221: checkcast net/minecraft/world/entity/Mob
    //   224: astore #34
    //   226: aload #34
    //   228: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   231: goto -> 235
    //   234: aconst_null
    //   235: aload #7
    //   237: if_acmpne -> 319
    //   240: dconst_1
    //   241: dstore #20
    //   243: iconst_0
    //   244: istore #35
    //   246: iload #35
    //   248: sipush #128
    //   251: if_icmpge -> 319
    //   254: dload #20
    //   256: invokestatic round : (D)J
    //   259: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   264: astore #25
    //   266: aload #33
    //   268: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   271: aload #25
    //   273: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   276: ldc ''
    //   278: invokevirtual equals : (Ljava/lang/Object;)Z
    //   281: ifeq -> 307
    //   284: aload #33
    //   286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   289: aload #25
    //   291: aload #7
    //   293: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   296: invokeinterface getString : ()Ljava/lang/String;
    //   301: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   304: goto -> 319
    //   307: dload #20
    //   309: dconst_1
    //   310: dadd
    //   311: dstore #20
    //   313: iinc #35, 1
    //   316: goto -> 246
    //   319: goto -> 189
    //   322: aload #26
    //   324: instanceof net/minecraft/world/entity/LivingEntity
    //   327: ifeq -> 3069
    //   330: aload #7
    //   332: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   335: ldc 'cnt_target'
    //   337: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   340: ldc2_w 3.0
    //   343: dcmpl
    //   344: ifle -> 3069
    //   347: aload #7
    //   349: instanceof net/minecraft/world/entity/LivingEntity
    //   352: ifeq -> 388
    //   355: aload #7
    //   357: checkcast net/minecraft/world/entity/LivingEntity
    //   360: astore #30
    //   362: aload #30
    //   364: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   367: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   370: ifeq -> 388
    //   373: aload #30
    //   375: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   378: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   381: invokevirtual m_19564_ : ()I
    //   384: i2d
    //   385: goto -> 389
    //   388: dconst_0
    //   389: dstore #14
    //   391: dload #14
    //   393: dconst_1
    //   394: dadd
    //   395: dload #14
    //   397: dconst_1
    //   398: dadd
    //   399: dmul
    //   400: dconst_1
    //   401: dadd
    //   402: dstore #10
    //   404: aload #7
    //   406: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   409: ldc 'CursedSpirit'
    //   411: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   414: ifeq -> 433
    //   417: ldc 'jujutsu.message.kill1_1'
    //   419: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   422: invokevirtual getString : ()Ljava/lang/String;
    //   425: astore #22
    //   427: iconst_1
    //   428: istore #27
    //   430: goto -> 509
    //   433: aload #7
    //   435: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   438: ldc 'CurseUser'
    //   440: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   443: ifeq -> 459
    //   446: ldc 'jujutsu.message.kill1_2'
    //   448: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   451: invokevirtual getString : ()Ljava/lang/String;
    //   454: astore #22
    //   456: goto -> 509
    //   459: aload #7
    //   461: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   464: ldc 'JujutsuSorcerer'
    //   466: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   469: ifeq -> 485
    //   472: ldc 'jujutsu.message.kill1_3'
    //   474: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   477: invokevirtual getString : ()Ljava/lang/String;
    //   480: astore #22
    //   482: goto -> 509
    //   485: aload #7
    //   487: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   490: ldc 'jjkChara'
    //   492: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   495: ifeq -> 505
    //   498: ldc ' '
    //   500: astore #22
    //   502: goto -> 509
    //   505: ldc ''
    //   507: astore #22
    //   509: aload #22
    //   511: ldc ''
    //   513: invokevirtual equals : (Ljava/lang/Object;)Z
    //   516: ifne -> 3069
    //   519: aconst_null
    //   520: astore #30
    //   522: new net/minecraft/world/phys/Vec3
    //   525: dup
    //   526: dload_1
    //   527: dload_3
    //   528: dload #5
    //   530: invokespecial <init> : (DDD)V
    //   533: astore #31
    //   535: aload_0
    //   536: ldc net/minecraft/world/entity/Entity
    //   538: new net/minecraft/world/phys/AABB
    //   541: dup
    //   542: aload #31
    //   544: aload #31
    //   546: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   549: ldc2_w 32.0
    //   552: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   555: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   560: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   565: astore #32
    //   567: aload #32
    //   569: invokeinterface iterator : ()Ljava/util/Iterator;
    //   574: astore #33
    //   576: aload #33
    //   578: invokeinterface hasNext : ()Z
    //   583: ifeq -> 3069
    //   586: aload #33
    //   588: invokeinterface next : ()Ljava/lang/Object;
    //   593: checkcast net/minecraft/world/entity/Entity
    //   596: astore #34
    //   598: aload #34
    //   600: instanceof net/minecraft/world/entity/player/Player
    //   603: ifne -> 609
    //   606: goto -> 576
    //   609: aload #34
    //   611: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   614: aconst_null
    //   615: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   618: aconst_null
    //   619: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   622: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   625: astore #30
    //   627: iconst_1
    //   628: istore #29
    //   630: aload #34
    //   632: instanceof net/minecraft/server/level/ServerPlayer
    //   635: ifeq -> 680
    //   638: aload #34
    //   640: checkcast net/minecraft/server/level/ServerPlayer
    //   643: astore #35
    //   645: aload #35
    //   647: getfield f_8941_ : Lnet/minecraft/server/level/ServerPlayerGameMode;
    //   650: invokevirtual m_9290_ : ()Lnet/minecraft/world/level/GameType;
    //   653: getstatic net/minecraft/world/level/GameType.SURVIVAL : Lnet/minecraft/world/level/GameType;
    //   656: if_acmpeq -> 673
    //   659: aload #35
    //   661: getfield f_8941_ : Lnet/minecraft/server/level/ServerPlayerGameMode;
    //   664: invokevirtual m_9290_ : ()Lnet/minecraft/world/level/GameType;
    //   667: getstatic net/minecraft/world/level/GameType.ADVENTURE : Lnet/minecraft/world/level/GameType;
    //   670: if_acmpne -> 677
    //   673: iconst_1
    //   674: goto -> 678
    //   677: iconst_0
    //   678: istore #29
    //   680: iload #29
    //   682: ifne -> 688
    //   685: goto -> 576
    //   688: aload #34
    //   690: instanceof net/minecraft/world/entity/LivingEntity
    //   693: ifeq -> 723
    //   696: aload #34
    //   698: checkcast net/minecraft/world/entity/LivingEntity
    //   701: astore #35
    //   703: aload #35
    //   705: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   708: invokevirtual get : ()Ljava/lang/Object;
    //   711: checkcast net/minecraft/world/effect/MobEffect
    //   714: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   717: ifeq -> 723
    //   720: goto -> 576
    //   723: aload #34
    //   725: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   728: ldc 'JujutsuSorcerer'
    //   730: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   733: ifeq -> 749
    //   736: aload #26
    //   738: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   741: ldc 'JujutsuSorcerer'
    //   743: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   746: ifne -> 826
    //   749: aload #34
    //   751: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   754: ldc 'CurseUser'
    //   756: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   759: ifeq -> 775
    //   762: aload #26
    //   764: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   767: ldc 'CurseUser'
    //   769: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   772: ifne -> 826
    //   775: aload #34
    //   777: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   780: ldc 'CursedSpirit'
    //   782: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   785: ifeq -> 801
    //   788: aload #26
    //   790: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   793: ldc 'CursedSpirit'
    //   795: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   798: ifne -> 826
    //   801: aload #26
    //   803: instanceof net/minecraft/world/entity/player/Player
    //   806: ifne -> 826
    //   809: aload #26
    //   811: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   814: ldc_w 'Player'
    //   817: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   820: ifne -> 826
    //   823: goto -> 576
    //   826: aload #7
    //   828: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   831: ldc_w 'friend_num'
    //   834: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   837: dconst_0
    //   838: dcmpl
    //   839: ifeq -> 871
    //   842: aload #7
    //   844: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   847: ldc_w 'friend_num'
    //   850: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   853: aload #34
    //   855: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   858: ldc_w 'friend_num'
    //   861: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   864: dcmpl
    //   865: ifne -> 871
    //   868: goto -> 576
    //   871: iconst_0
    //   872: istore #28
    //   874: dconst_1
    //   875: dstore #20
    //   877: iconst_0
    //   878: istore #35
    //   880: iload #35
    //   882: sipush #128
    //   885: if_icmpge -> 957
    //   888: aload #7
    //   890: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   893: dload #20
    //   895: invokestatic round : (D)J
    //   898: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   903: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   906: astore #25
    //   908: aload #25
    //   910: ldc ''
    //   912: invokevirtual equals : (Ljava/lang/Object;)Z
    //   915: ifeq -> 921
    //   918: goto -> 957
    //   921: aload #25
    //   923: aload #34
    //   925: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   928: invokeinterface getString : ()Ljava/lang/String;
    //   933: invokevirtual equals : (Ljava/lang/Object;)Z
    //   936: ifeq -> 945
    //   939: iconst_1
    //   940: istore #28
    //   942: goto -> 957
    //   945: dload #20
    //   947: dconst_1
    //   948: dadd
    //   949: dstore #20
    //   951: iinc #35, 1
    //   954: goto -> 880
    //   957: iload #28
    //   959: ifeq -> 965
    //   962: goto -> 576
    //   965: aload #26
    //   967: aload #34
    //   969: if_acmpeq -> 1036
    //   972: aload #26
    //   974: instanceof net/minecraft/world/entity/player/Player
    //   977: ifne -> 1036
    //   980: aload #26
    //   982: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   985: ldc_w 'Player'
    //   988: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   991: ifne -> 1036
    //   994: aload #26
    //   996: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   999: ldc_w 'friend_num'
    //   1002: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1005: dconst_0
    //   1006: dcmpl
    //   1007: ifeq -> 1675
    //   1010: aload #26
    //   1012: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1015: ldc_w 'friend_num'
    //   1018: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1021: aload #34
    //   1023: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1026: ldc_w 'friend_num'
    //   1029: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1032: dcmpl
    //   1033: ifne -> 1675
    //   1036: ldc_w '[MVP]'
    //   1039: astore #24
    //   1041: dload #10
    //   1043: dstore #8
    //   1045: aload #30
    //   1047: aload #30
    //   1049: getfield PlayerExperience : D
    //   1052: dload #14
    //   1054: invokestatic max : (DD)D
    //   1057: putfield PlayerExperience : D
    //   1060: iload #27
    //   1062: ifeq -> 1651
    //   1065: dload #14
    //   1067: ldc2_w 10.0
    //   1070: dcmpl
    //   1071: iflt -> 1185
    //   1074: aload #34
    //   1076: instanceof net/minecraft/server/level/ServerPlayer
    //   1079: ifeq -> 1182
    //   1082: aload #34
    //   1084: checkcast net/minecraft/server/level/ServerPlayer
    //   1087: astore #35
    //   1089: aload #35
    //   1091: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1094: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1097: new net/minecraft/resources/ResourceLocation
    //   1100: dup
    //   1101: ldc_w 'jujutsucraft:fame_special'
    //   1104: invokespecial <init> : (Ljava/lang/String;)V
    //   1107: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1110: astore #36
    //   1112: aload #35
    //   1114: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1117: aload #36
    //   1119: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1122: astore #37
    //   1124: aload #37
    //   1126: invokevirtual m_8193_ : ()Z
    //   1129: ifne -> 1182
    //   1132: aload #37
    //   1134: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   1137: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1142: astore #38
    //   1144: aload #38
    //   1146: invokeinterface hasNext : ()Z
    //   1151: ifeq -> 1182
    //   1154: aload #38
    //   1156: invokeinterface next : ()Ljava/lang/Object;
    //   1161: checkcast java/lang/String
    //   1164: astore #39
    //   1166: aload #35
    //   1168: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1171: aload #36
    //   1173: aload #39
    //   1175: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   1178: pop
    //   1179: goto -> 1144
    //   1182: goto -> 1651
    //   1185: dload #14
    //   1187: ldc2_w 8.0
    //   1190: dcmpl
    //   1191: iflt -> 1305
    //   1194: aload #34
    //   1196: instanceof net/minecraft/server/level/ServerPlayer
    //   1199: ifeq -> 1302
    //   1202: aload #34
    //   1204: checkcast net/minecraft/server/level/ServerPlayer
    //   1207: astore #35
    //   1209: aload #35
    //   1211: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1214: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1217: new net/minecraft/resources/ResourceLocation
    //   1220: dup
    //   1221: ldc_w 'jujutsucraft:fame_1'
    //   1224: invokespecial <init> : (Ljava/lang/String;)V
    //   1227: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1230: astore #36
    //   1232: aload #35
    //   1234: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1237: aload #36
    //   1239: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1242: astore #37
    //   1244: aload #37
    //   1246: invokevirtual m_8193_ : ()Z
    //   1249: ifne -> 1302
    //   1252: aload #37
    //   1254: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   1257: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1262: astore #38
    //   1264: aload #38
    //   1266: invokeinterface hasNext : ()Z
    //   1271: ifeq -> 1302
    //   1274: aload #38
    //   1276: invokeinterface next : ()Ljava/lang/Object;
    //   1281: checkcast java/lang/String
    //   1284: astore #39
    //   1286: aload #35
    //   1288: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1291: aload #36
    //   1293: aload #39
    //   1295: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   1298: pop
    //   1299: goto -> 1264
    //   1302: goto -> 1651
    //   1305: dload #14
    //   1307: ldc2_w 5.0
    //   1310: dcmpl
    //   1311: iflt -> 1425
    //   1314: aload #34
    //   1316: instanceof net/minecraft/server/level/ServerPlayer
    //   1319: ifeq -> 1422
    //   1322: aload #34
    //   1324: checkcast net/minecraft/server/level/ServerPlayer
    //   1327: astore #35
    //   1329: aload #35
    //   1331: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1334: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1337: new net/minecraft/resources/ResourceLocation
    //   1340: dup
    //   1341: ldc_w 'jujutsucraft:fame_2'
    //   1344: invokespecial <init> : (Ljava/lang/String;)V
    //   1347: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1350: astore #36
    //   1352: aload #35
    //   1354: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1357: aload #36
    //   1359: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1362: astore #37
    //   1364: aload #37
    //   1366: invokevirtual m_8193_ : ()Z
    //   1369: ifne -> 1422
    //   1372: aload #37
    //   1374: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   1377: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1382: astore #38
    //   1384: aload #38
    //   1386: invokeinterface hasNext : ()Z
    //   1391: ifeq -> 1422
    //   1394: aload #38
    //   1396: invokeinterface next : ()Ljava/lang/Object;
    //   1401: checkcast java/lang/String
    //   1404: astore #39
    //   1406: aload #35
    //   1408: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1411: aload #36
    //   1413: aload #39
    //   1415: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   1418: pop
    //   1419: goto -> 1384
    //   1422: goto -> 1651
    //   1425: dload #14
    //   1427: dconst_1
    //   1428: dcmpl
    //   1429: iflt -> 1543
    //   1432: aload #34
    //   1434: instanceof net/minecraft/server/level/ServerPlayer
    //   1437: ifeq -> 1540
    //   1440: aload #34
    //   1442: checkcast net/minecraft/server/level/ServerPlayer
    //   1445: astore #35
    //   1447: aload #35
    //   1449: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1452: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1455: new net/minecraft/resources/ResourceLocation
    //   1458: dup
    //   1459: ldc_w 'jujutsucraft:fame_3'
    //   1462: invokespecial <init> : (Ljava/lang/String;)V
    //   1465: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1468: astore #36
    //   1470: aload #35
    //   1472: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1475: aload #36
    //   1477: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1480: astore #37
    //   1482: aload #37
    //   1484: invokevirtual m_8193_ : ()Z
    //   1487: ifne -> 1540
    //   1490: aload #37
    //   1492: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   1495: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1500: astore #38
    //   1502: aload #38
    //   1504: invokeinterface hasNext : ()Z
    //   1509: ifeq -> 1540
    //   1512: aload #38
    //   1514: invokeinterface next : ()Ljava/lang/Object;
    //   1519: checkcast java/lang/String
    //   1522: astore #39
    //   1524: aload #35
    //   1526: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1529: aload #36
    //   1531: aload #39
    //   1533: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   1536: pop
    //   1537: goto -> 1502
    //   1540: goto -> 1651
    //   1543: aload #34
    //   1545: instanceof net/minecraft/server/level/ServerPlayer
    //   1548: ifeq -> 1651
    //   1551: aload #34
    //   1553: checkcast net/minecraft/server/level/ServerPlayer
    //   1556: astore #35
    //   1558: aload #35
    //   1560: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1563: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1566: new net/minecraft/resources/ResourceLocation
    //   1569: dup
    //   1570: ldc_w 'jujutsucraft:fame_4'
    //   1573: invokespecial <init> : (Ljava/lang/String;)V
    //   1576: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1579: astore #36
    //   1581: aload #35
    //   1583: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1586: aload #36
    //   1588: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1591: astore #37
    //   1593: aload #37
    //   1595: invokevirtual m_8193_ : ()Z
    //   1598: ifne -> 1651
    //   1601: aload #37
    //   1603: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   1606: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1611: astore #38
    //   1613: aload #38
    //   1615: invokeinterface hasNext : ()Z
    //   1620: ifeq -> 1651
    //   1623: aload #38
    //   1625: invokeinterface next : ()Ljava/lang/Object;
    //   1630: checkcast java/lang/String
    //   1633: astore #39
    //   1635: aload #35
    //   1637: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1640: aload #36
    //   1642: aload #39
    //   1644: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   1647: pop
    //   1648: goto -> 1613
    //   1651: aload #7
    //   1653: aload #34
    //   1655: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1658: aload #7
    //   1660: aload #34
    //   1662: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1665: aload #7
    //   1667: aload #34
    //   1669: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1672: goto -> 1691
    //   1675: ldc ''
    //   1677: astore #24
    //   1679: dload #10
    //   1681: ldc2_w 10.0
    //   1684: ddiv
    //   1685: invokestatic round : (D)J
    //   1688: l2d
    //   1689: dstore #8
    //   1691: aload_0
    //   1692: invokeinterface m_6106_ : ()Lnet/minecraft/world/level/storage/LevelData;
    //   1697: invokeinterface m_5470_ : ()Lnet/minecraft/world/level/GameRules;
    //   1702: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModGameRules.JUJUTSU_GAIN_FAME : Lnet/minecraft/world/level/GameRules$Key;
    //   1705: invokevirtual m_46207_ : (Lnet/minecraft/world/level/GameRules$Key;)Z
    //   1708: ifeq -> 3059
    //   1711: aload #30
    //   1713: dup
    //   1714: getfield PlayerFame : D
    //   1717: dload #8
    //   1719: dadd
    //   1720: putfield PlayerFame : D
    //   1723: aload #34
    //   1725: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1728: ldc 'CursedSpirit'
    //   1730: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1733: ifeq -> 1773
    //   1736: aload #22
    //   1738: ldc_w 'jujutsu.message.kill4'
    //   1741: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1744: invokevirtual getString : ()Ljava/lang/String;
    //   1747: ldc_w '[point]'
    //   1750: dload #8
    //   1752: invokestatic round : (D)J
    //   1755: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   1760: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
    //   1763: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   1768: astore #23
    //   1770: goto -> 1807
    //   1773: aload #22
    //   1775: ldc_w 'jujutsu.message.kill3'
    //   1778: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1781: invokevirtual getString : ()Ljava/lang/String;
    //   1784: ldc_w '[point]'
    //   1787: dload #8
    //   1789: invokestatic round : (D)J
    //   1792: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   1797: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
    //   1800: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   1805: astore #23
    //   1807: aload #34
    //   1809: instanceof net/minecraft/world/entity/player/Player
    //   1812: ifeq -> 1851
    //   1815: aload #34
    //   1817: checkcast net/minecraft/world/entity/player/Player
    //   1820: astore #35
    //   1822: aload #35
    //   1824: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1827: invokevirtual m_5776_ : ()Z
    //   1830: ifne -> 1851
    //   1833: aload #35
    //   1835: aload #24
    //   1837: aload #23
    //   1839: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   1844: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1847: iconst_0
    //   1848: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   1851: aload #34
    //   1853: instanceof net/minecraft/server/level/ServerPlayer
    //   1856: ifeq -> 1920
    //   1859: aload #34
    //   1861: checkcast net/minecraft/server/level/ServerPlayer
    //   1864: astore #35
    //   1866: aload #35
    //   1868: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1871: instanceof net/minecraft/server/level/ServerLevel
    //   1874: ifeq -> 1920
    //   1877: aload #35
    //   1879: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1882: aload #35
    //   1884: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1887: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1890: new net/minecraft/resources/ResourceLocation
    //   1893: dup
    //   1894: ldc_w 'jujutsucraft:fame_special'
    //   1897: invokespecial <init> : (Ljava/lang/String;)V
    //   1900: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1903: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1906: invokevirtual m_8193_ : ()Z
    //   1909: ifeq -> 1920
    //   1912: ldc2_w 10.0
    //   1915: dstore #16
    //   1917: goto -> 2124
    //   1920: aload #34
    //   1922: instanceof net/minecraft/server/level/ServerPlayer
    //   1925: ifeq -> 1989
    //   1928: aload #34
    //   1930: checkcast net/minecraft/server/level/ServerPlayer
    //   1933: astore #36
    //   1935: aload #36
    //   1937: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1940: instanceof net/minecraft/server/level/ServerLevel
    //   1943: ifeq -> 1989
    //   1946: aload #36
    //   1948: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1951: aload #36
    //   1953: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1956: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1959: new net/minecraft/resources/ResourceLocation
    //   1962: dup
    //   1963: ldc_w 'jujutsucraft:fame_1'
    //   1966: invokespecial <init> : (Ljava/lang/String;)V
    //   1969: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1972: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1975: invokevirtual m_8193_ : ()Z
    //   1978: ifeq -> 1989
    //   1981: ldc2_w 8.0
    //   1984: dstore #16
    //   1986: goto -> 2124
    //   1989: aload #34
    //   1991: instanceof net/minecraft/server/level/ServerPlayer
    //   1994: ifeq -> 2058
    //   1997: aload #34
    //   1999: checkcast net/minecraft/server/level/ServerPlayer
    //   2002: astore #37
    //   2004: aload #37
    //   2006: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2009: instanceof net/minecraft/server/level/ServerLevel
    //   2012: ifeq -> 2058
    //   2015: aload #37
    //   2017: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2020: aload #37
    //   2022: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2025: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2028: new net/minecraft/resources/ResourceLocation
    //   2031: dup
    //   2032: ldc_w 'jujutsucraft:fame_2'
    //   2035: invokespecial <init> : (Ljava/lang/String;)V
    //   2038: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2041: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2044: invokevirtual m_8193_ : ()Z
    //   2047: ifeq -> 2058
    //   2050: ldc2_w 6.0
    //   2053: dstore #16
    //   2055: goto -> 2124
    //   2058: aload #34
    //   2060: instanceof net/minecraft/server/level/ServerPlayer
    //   2063: ifeq -> 2124
    //   2066: aload #34
    //   2068: checkcast net/minecraft/server/level/ServerPlayer
    //   2071: astore #38
    //   2073: aload #38
    //   2075: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2078: instanceof net/minecraft/server/level/ServerLevel
    //   2081: ifeq -> 2124
    //   2084: aload #38
    //   2086: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2089: aload #38
    //   2091: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2094: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2097: new net/minecraft/resources/ResourceLocation
    //   2100: dup
    //   2101: ldc_w 'jujutsucraft:fame_3'
    //   2104: invokespecial <init> : (Ljava/lang/String;)V
    //   2107: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2110: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2113: invokevirtual m_8193_ : ()Z
    //   2116: ifeq -> 2124
    //   2119: ldc2_w 4.0
    //   2122: dstore #16
    //   2124: aload_0
    //   2125: invokeinterface m_6106_ : ()Lnet/minecraft/world/level/storage/LevelData;
    //   2130: invokeinterface m_5470_ : ()Lnet/minecraft/world/level/GameRules;
    //   2135: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModGameRules.JUJUTSUUPGRADEDIFFICULTY : Lnet/minecraft/world/level/GameRules$Key;
    //   2138: invokevirtual m_46215_ : (Lnet/minecraft/world/level/GameRules$Key;)I
    //   2141: i2d
    //   2142: dstore #18
    //   2144: aload #30
    //   2146: getfield PlayerFame : D
    //   2149: ldc2_w 4000.0
    //   2152: dload #18
    //   2154: dmul
    //   2155: dcmpl
    //   2156: iflt -> 2279
    //   2159: dload #16
    //   2161: ldc2_w 10.0
    //   2164: dcmpl
    //   2165: iflt -> 2279
    //   2168: aload #34
    //   2170: instanceof net/minecraft/server/level/ServerPlayer
    //   2173: ifeq -> 2276
    //   2176: aload #34
    //   2178: checkcast net/minecraft/server/level/ServerPlayer
    //   2181: astore #35
    //   2183: aload #35
    //   2185: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2188: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2191: new net/minecraft/resources/ResourceLocation
    //   2194: dup
    //   2195: ldc_w 'jujutsucraft:sorcerer_grade_special'
    //   2198: invokespecial <init> : (Ljava/lang/String;)V
    //   2201: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2204: astore #36
    //   2206: aload #35
    //   2208: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2211: aload #36
    //   2213: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2216: astore #37
    //   2218: aload #37
    //   2220: invokevirtual m_8193_ : ()Z
    //   2223: ifne -> 2276
    //   2226: aload #37
    //   2228: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   2231: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2236: astore #38
    //   2238: aload #38
    //   2240: invokeinterface hasNext : ()Z
    //   2245: ifeq -> 2276
    //   2248: aload #38
    //   2250: invokeinterface next : ()Ljava/lang/Object;
    //   2255: checkcast java/lang/String
    //   2258: astore #39
    //   2260: aload #35
    //   2262: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2265: aload #36
    //   2267: aload #39
    //   2269: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   2272: pop
    //   2273: goto -> 2238
    //   2276: goto -> 3059
    //   2279: aload #30
    //   2281: getfield PlayerFame : D
    //   2284: ldc2_w 2750.0
    //   2287: dload #18
    //   2289: dmul
    //   2290: dcmpl
    //   2291: iflt -> 2414
    //   2294: dload #16
    //   2296: ldc2_w 8.0
    //   2299: dcmpl
    //   2300: iflt -> 2414
    //   2303: aload #34
    //   2305: instanceof net/minecraft/server/level/ServerPlayer
    //   2308: ifeq -> 2411
    //   2311: aload #34
    //   2313: checkcast net/minecraft/server/level/ServerPlayer
    //   2316: astore #35
    //   2318: aload #35
    //   2320: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2323: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2326: new net/minecraft/resources/ResourceLocation
    //   2329: dup
    //   2330: ldc_w 'jujutsucraft:sorcerer_grade_1'
    //   2333: invokespecial <init> : (Ljava/lang/String;)V
    //   2336: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2339: astore #36
    //   2341: aload #35
    //   2343: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2346: aload #36
    //   2348: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2351: astore #37
    //   2353: aload #37
    //   2355: invokevirtual m_8193_ : ()Z
    //   2358: ifne -> 2411
    //   2361: aload #37
    //   2363: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   2366: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2371: astore #38
    //   2373: aload #38
    //   2375: invokeinterface hasNext : ()Z
    //   2380: ifeq -> 2411
    //   2383: aload #38
    //   2385: invokeinterface next : ()Ljava/lang/Object;
    //   2390: checkcast java/lang/String
    //   2393: astore #39
    //   2395: aload #35
    //   2397: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2400: aload #36
    //   2402: aload #39
    //   2404: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   2407: pop
    //   2408: goto -> 2373
    //   2411: goto -> 3059
    //   2414: aload #30
    //   2416: getfield PlayerFame : D
    //   2419: ldc2_w 1750.0
    //   2422: dload #18
    //   2424: dmul
    //   2425: dcmpl
    //   2426: iflt -> 2540
    //   2429: aload #34
    //   2431: instanceof net/minecraft/server/level/ServerPlayer
    //   2434: ifeq -> 2537
    //   2437: aload #34
    //   2439: checkcast net/minecraft/server/level/ServerPlayer
    //   2442: astore #35
    //   2444: aload #35
    //   2446: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2449: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2452: new net/minecraft/resources/ResourceLocation
    //   2455: dup
    //   2456: ldc_w 'jujutsucraft:sorcerer_grade_1_semi'
    //   2459: invokespecial <init> : (Ljava/lang/String;)V
    //   2462: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2465: astore #36
    //   2467: aload #35
    //   2469: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2472: aload #36
    //   2474: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2477: astore #37
    //   2479: aload #37
    //   2481: invokevirtual m_8193_ : ()Z
    //   2484: ifne -> 2537
    //   2487: aload #37
    //   2489: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   2492: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2497: astore #38
    //   2499: aload #38
    //   2501: invokeinterface hasNext : ()Z
    //   2506: ifeq -> 2537
    //   2509: aload #38
    //   2511: invokeinterface next : ()Ljava/lang/Object;
    //   2516: checkcast java/lang/String
    //   2519: astore #39
    //   2521: aload #35
    //   2523: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2526: aload #36
    //   2528: aload #39
    //   2530: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   2533: pop
    //   2534: goto -> 2499
    //   2537: goto -> 3059
    //   2540: aload #30
    //   2542: getfield PlayerFame : D
    //   2545: ldc2_w 1000.0
    //   2548: dload #18
    //   2550: dmul
    //   2551: dcmpl
    //   2552: iflt -> 2675
    //   2555: dload #16
    //   2557: ldc2_w 6.0
    //   2560: dcmpl
    //   2561: iflt -> 2675
    //   2564: aload #34
    //   2566: instanceof net/minecraft/server/level/ServerPlayer
    //   2569: ifeq -> 2672
    //   2572: aload #34
    //   2574: checkcast net/minecraft/server/level/ServerPlayer
    //   2577: astore #35
    //   2579: aload #35
    //   2581: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2584: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2587: new net/minecraft/resources/ResourceLocation
    //   2590: dup
    //   2591: ldc_w 'jujutsucraft:sorcerer_grade_2'
    //   2594: invokespecial <init> : (Ljava/lang/String;)V
    //   2597: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2600: astore #36
    //   2602: aload #35
    //   2604: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2607: aload #36
    //   2609: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2612: astore #37
    //   2614: aload #37
    //   2616: invokevirtual m_8193_ : ()Z
    //   2619: ifne -> 2672
    //   2622: aload #37
    //   2624: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   2627: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2632: astore #38
    //   2634: aload #38
    //   2636: invokeinterface hasNext : ()Z
    //   2641: ifeq -> 2672
    //   2644: aload #38
    //   2646: invokeinterface next : ()Ljava/lang/Object;
    //   2651: checkcast java/lang/String
    //   2654: astore #39
    //   2656: aload #35
    //   2658: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2661: aload #36
    //   2663: aload #39
    //   2665: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   2668: pop
    //   2669: goto -> 2634
    //   2672: goto -> 3059
    //   2675: aload #30
    //   2677: getfield PlayerFame : D
    //   2680: ldc2_w 500.0
    //   2683: dload #18
    //   2685: dmul
    //   2686: dcmpl
    //   2687: iflt -> 2801
    //   2690: aload #34
    //   2692: instanceof net/minecraft/server/level/ServerPlayer
    //   2695: ifeq -> 2798
    //   2698: aload #34
    //   2700: checkcast net/minecraft/server/level/ServerPlayer
    //   2703: astore #35
    //   2705: aload #35
    //   2707: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2710: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2713: new net/minecraft/resources/ResourceLocation
    //   2716: dup
    //   2717: ldc_w 'jujutsucraft:sorcerer_grade_2_semi'
    //   2720: invokespecial <init> : (Ljava/lang/String;)V
    //   2723: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2726: astore #36
    //   2728: aload #35
    //   2730: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2733: aload #36
    //   2735: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2738: astore #37
    //   2740: aload #37
    //   2742: invokevirtual m_8193_ : ()Z
    //   2745: ifne -> 2798
    //   2748: aload #37
    //   2750: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   2753: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2758: astore #38
    //   2760: aload #38
    //   2762: invokeinterface hasNext : ()Z
    //   2767: ifeq -> 2798
    //   2770: aload #38
    //   2772: invokeinterface next : ()Ljava/lang/Object;
    //   2777: checkcast java/lang/String
    //   2780: astore #39
    //   2782: aload #35
    //   2784: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2787: aload #36
    //   2789: aload #39
    //   2791: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   2794: pop
    //   2795: goto -> 2760
    //   2798: goto -> 3059
    //   2801: aload #30
    //   2803: getfield PlayerFame : D
    //   2806: ldc2_w 200.0
    //   2809: dload #18
    //   2811: dmul
    //   2812: dcmpl
    //   2813: iflt -> 2936
    //   2816: dload #16
    //   2818: ldc2_w 4.0
    //   2821: dcmpl
    //   2822: iflt -> 2936
    //   2825: aload #34
    //   2827: instanceof net/minecraft/server/level/ServerPlayer
    //   2830: ifeq -> 2933
    //   2833: aload #34
    //   2835: checkcast net/minecraft/server/level/ServerPlayer
    //   2838: astore #35
    //   2840: aload #35
    //   2842: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2845: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2848: new net/minecraft/resources/ResourceLocation
    //   2851: dup
    //   2852: ldc_w 'jujutsucraft:sorcerer_grade_3'
    //   2855: invokespecial <init> : (Ljava/lang/String;)V
    //   2858: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2861: astore #36
    //   2863: aload #35
    //   2865: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2868: aload #36
    //   2870: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2873: astore #37
    //   2875: aload #37
    //   2877: invokevirtual m_8193_ : ()Z
    //   2880: ifne -> 2933
    //   2883: aload #37
    //   2885: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   2888: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2893: astore #38
    //   2895: aload #38
    //   2897: invokeinterface hasNext : ()Z
    //   2902: ifeq -> 2933
    //   2905: aload #38
    //   2907: invokeinterface next : ()Ljava/lang/Object;
    //   2912: checkcast java/lang/String
    //   2915: astore #39
    //   2917: aload #35
    //   2919: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2922: aload #36
    //   2924: aload #39
    //   2926: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   2929: pop
    //   2930: goto -> 2895
    //   2933: goto -> 3059
    //   2936: aload #30
    //   2938: getfield PlayerFame : D
    //   2941: ldc2_w 50.0
    //   2944: dload #18
    //   2946: dmul
    //   2947: dcmpl
    //   2948: iflt -> 3059
    //   2951: aload #34
    //   2953: instanceof net/minecraft/server/level/ServerPlayer
    //   2956: ifeq -> 3059
    //   2959: aload #34
    //   2961: checkcast net/minecraft/server/level/ServerPlayer
    //   2964: astore #35
    //   2966: aload #35
    //   2968: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2971: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2974: new net/minecraft/resources/ResourceLocation
    //   2977: dup
    //   2978: ldc_w 'jujutsucraft:sorcerer_grade_4'
    //   2981: invokespecial <init> : (Ljava/lang/String;)V
    //   2984: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2987: astore #36
    //   2989: aload #35
    //   2991: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2994: aload #36
    //   2996: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2999: astore #37
    //   3001: aload #37
    //   3003: invokevirtual m_8193_ : ()Z
    //   3006: ifne -> 3059
    //   3009: aload #37
    //   3011: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   3014: invokeinterface iterator : ()Ljava/util/Iterator;
    //   3019: astore #38
    //   3021: aload #38
    //   3023: invokeinterface hasNext : ()Z
    //   3028: ifeq -> 3059
    //   3031: aload #38
    //   3033: invokeinterface next : ()Ljava/lang/Object;
    //   3038: checkcast java/lang/String
    //   3041: astore #39
    //   3043: aload #35
    //   3045: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   3048: aload #36
    //   3050: aload #39
    //   3052: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   3055: pop
    //   3056: goto -> 3021
    //   3059: aload #30
    //   3061: aload #34
    //   3063: invokevirtual syncPlayerVariables : (Lnet/minecraft/world/entity/Entity;)V
    //   3066: goto -> 576
    //   3069: return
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
    //   #40	-> 31
    //   #41	-> 35
    //   #42	-> 39
    //   #43	-> 43
    //   #44	-> 46
    //   #45	-> 49
    //   #46	-> 52
    //   #47	-> 55
    //   #48	-> 62
    //   #49	-> 88
    //   #50	-> 127
    //   #52	-> 135
    //   #53	-> 148
    //   #54	-> 180
    //   #55	-> 211
    //   #56	-> 240
    //   #57	-> 243
    //   #58	-> 254
    //   #59	-> 266
    //   #60	-> 284
    //   #61	-> 304
    //   #63	-> 307
    //   #57	-> 313
    //   #66	-> 319
    //   #69	-> 322
    //   #70	-> 347
    //   #71	-> 391
    //   #72	-> 404
    //   #73	-> 417
    //   #74	-> 427
    //   #75	-> 433
    //   #76	-> 446
    //   #77	-> 459
    //   #78	-> 472
    //   #79	-> 485
    //   #80	-> 498
    //   #82	-> 505
    //   #84	-> 509
    //   #85	-> 519
    //   #87	-> 522
    //   #88	-> 535
    //   #89	-> 567
    //   #90	-> 598
    //   #91	-> 606
    //   #93	-> 609
    //   #94	-> 627
    //   #95	-> 630
    //   #96	-> 645
    //   #98	-> 680
    //   #99	-> 685
    //   #101	-> 688
    //   #102	-> 720
    //   #104	-> 723
    //   #105	-> 751
    //   #106	-> 777
    //   #107	-> 811
    //   #108	-> 823
    //   #110	-> 826
    //   #111	-> 868
    //   #113	-> 871
    //   #114	-> 874
    //   #115	-> 877
    //   #116	-> 888
    //   #117	-> 908
    //   #118	-> 918
    //   #119	-> 921
    //   #120	-> 939
    //   #121	-> 942
    //   #123	-> 945
    //   #115	-> 951
    //   #125	-> 957
    //   #126	-> 962
    //   #128	-> 965
    //   #129	-> 996
    //   #130	-> 1036
    //   #131	-> 1041
    //   #132	-> 1045
    //   #133	-> 1060
    //   #134	-> 1065
    //   #135	-> 1074
    //   #136	-> 1089
    //   #137	-> 1112
    //   #138	-> 1124
    //   #139	-> 1132
    //   #140	-> 1166
    //   #142	-> 1182
    //   #143	-> 1185
    //   #144	-> 1194
    //   #145	-> 1209
    //   #146	-> 1232
    //   #147	-> 1244
    //   #148	-> 1252
    //   #149	-> 1286
    //   #151	-> 1302
    //   #152	-> 1305
    //   #153	-> 1314
    //   #154	-> 1329
    //   #155	-> 1352
    //   #156	-> 1364
    //   #157	-> 1372
    //   #158	-> 1406
    //   #160	-> 1422
    //   #161	-> 1425
    //   #162	-> 1432
    //   #163	-> 1447
    //   #164	-> 1470
    //   #165	-> 1482
    //   #166	-> 1490
    //   #167	-> 1524
    //   #169	-> 1540
    //   #171	-> 1543
    //   #172	-> 1558
    //   #173	-> 1581
    //   #174	-> 1593
    //   #175	-> 1601
    //   #176	-> 1635
    //   #181	-> 1651
    //   #182	-> 1658
    //   #183	-> 1665
    //   #185	-> 1675
    //   #186	-> 1679
    //   #188	-> 1691
    //   #189	-> 1711
    //   #190	-> 1723
    //   #191	-> 1736
    //   #193	-> 1773
    //   #195	-> 1807
    //   #196	-> 1833
    //   #197	-> 1851
    //   #198	-> 1879
    //   #199	-> 1912
    //   #200	-> 1920
    //   #201	-> 1948
    //   #202	-> 1981
    //   #203	-> 1989
    //   #204	-> 2017
    //   #205	-> 2050
    //   #206	-> 2058
    //   #207	-> 2086
    //   #208	-> 2119
    //   #210	-> 2124
    //   #211	-> 2144
    //   #212	-> 2168
    //   #213	-> 2183
    //   #214	-> 2206
    //   #215	-> 2218
    //   #216	-> 2226
    //   #217	-> 2260
    //   #219	-> 2276
    //   #220	-> 2279
    //   #221	-> 2303
    //   #222	-> 2318
    //   #223	-> 2341
    //   #224	-> 2353
    //   #225	-> 2361
    //   #226	-> 2395
    //   #228	-> 2411
    //   #229	-> 2414
    //   #230	-> 2429
    //   #231	-> 2444
    //   #232	-> 2467
    //   #233	-> 2479
    //   #234	-> 2487
    //   #235	-> 2521
    //   #237	-> 2537
    //   #238	-> 2540
    //   #239	-> 2564
    //   #240	-> 2579
    //   #241	-> 2602
    //   #242	-> 2614
    //   #243	-> 2622
    //   #244	-> 2656
    //   #246	-> 2672
    //   #247	-> 2675
    //   #248	-> 2690
    //   #249	-> 2705
    //   #250	-> 2728
    //   #251	-> 2740
    //   #252	-> 2748
    //   #253	-> 2782
    //   #255	-> 2798
    //   #256	-> 2801
    //   #257	-> 2825
    //   #258	-> 2840
    //   #259	-> 2863
    //   #260	-> 2875
    //   #261	-> 2883
    //   #262	-> 2917
    //   #264	-> 2933
    //   #265	-> 2936
    //   #266	-> 2951
    //   #267	-> 2966
    //   #268	-> 2989
    //   #269	-> 3001
    //   #270	-> 3009
    //   #271	-> 3043
    //   #276	-> 3059
    //   #277	-> 3066
    //   #282	-> 3069
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   77	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   226	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   246	73	35	index0	I
    //   211	108	33	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   148	174	30	_center	Lnet/minecraft/world/phys/Vec3;
    //   180	142	31	_entfound	Ljava/util/List;
    //   362	26	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   645	35	35	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   703	20	35	_livEnt21	Lnet/minecraft/world/entity/LivingEntity;
    //   880	77	35	index1	I
    //   1166	13	39	criteria	Ljava/lang/String;
    //   1112	70	36	_adv	Lnet/minecraft/advancements/Advancement;
    //   1124	58	37	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   1089	93	35	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   1286	13	39	criteria	Ljava/lang/String;
    //   1232	70	36	_adv	Lnet/minecraft/advancements/Advancement;
    //   1244	58	37	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   1209	93	35	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   1406	13	39	criteria	Ljava/lang/String;
    //   1352	70	36	_adv	Lnet/minecraft/advancements/Advancement;
    //   1364	58	37	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   1329	93	35	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   1524	13	39	criteria	Ljava/lang/String;
    //   1470	70	36	_adv	Lnet/minecraft/advancements/Advancement;
    //   1482	58	37	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   1447	93	35	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   1635	13	39	criteria	Ljava/lang/String;
    //   1581	70	36	_adv	Lnet/minecraft/advancements/Advancement;
    //   1593	58	37	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   1558	93	35	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   1822	29	35	_player	Lnet/minecraft/world/entity/player/Player;
    //   1866	54	35	_plr51	Lnet/minecraft/server/level/ServerPlayer;
    //   1935	54	36	_plr52	Lnet/minecraft/server/level/ServerPlayer;
    //   2004	54	37	_plr53	Lnet/minecraft/server/level/ServerPlayer;
    //   2073	51	38	_plr54	Lnet/minecraft/server/level/ServerPlayer;
    //   2260	13	39	criteria	Ljava/lang/String;
    //   2206	70	36	_adv	Lnet/minecraft/advancements/Advancement;
    //   2218	58	37	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   2183	93	35	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   2395	13	39	criteria	Ljava/lang/String;
    //   2341	70	36	_adv	Lnet/minecraft/advancements/Advancement;
    //   2353	58	37	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   2318	93	35	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   2521	13	39	criteria	Ljava/lang/String;
    //   2467	70	36	_adv	Lnet/minecraft/advancements/Advancement;
    //   2479	58	37	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   2444	93	35	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   2656	13	39	criteria	Ljava/lang/String;
    //   2602	70	36	_adv	Lnet/minecraft/advancements/Advancement;
    //   2614	58	37	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   2579	93	35	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   2782	13	39	criteria	Ljava/lang/String;
    //   2728	70	36	_adv	Lnet/minecraft/advancements/Advancement;
    //   2740	58	37	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   2705	93	35	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   2917	13	39	criteria	Ljava/lang/String;
    //   2863	70	36	_adv	Lnet/minecraft/advancements/Advancement;
    //   2875	58	37	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   2840	93	35	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   3043	13	39	criteria	Ljava/lang/String;
    //   2989	70	36	_adv	Lnet/minecraft/advancements/Advancement;
    //   3001	58	37	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   2966	93	35	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   598	2468	34	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   535	2534	31	_center	Lnet/minecraft/world/phys/Vec3;
    //   567	2502	32	_entfound	Ljava/util/List;
    //   522	2547	30	playerVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
    //   0	3070	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3070	1	x	D
    //   0	3070	3	y	D
    //   0	3070	5	z	D
    //   0	3070	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	3061	8	fame	D
    //   12	3058	10	fame_base	D
    //   15	3055	12	EntityType	D
    //   18	3052	14	level_strength	D
    //   21	3049	16	FameGrade	D
    //   24	3046	18	difficulty	D
    //   27	3043	20	NUM1	D
    //   31	3039	22	target_jp	Ljava/lang/String;
    //   35	3035	23	message	Ljava/lang/String;
    //   39	3031	24	MVP_Message	Ljava/lang/String;
    //   43	3027	25	str1	Ljava/lang/String;
    //   46	3024	26	target_entity	Lnet/minecraft/world/entity/Entity;
    //   49	3021	27	killCurse	Z
    //   52	3018	28	logic_a	Z
    //   55	3015	29	isValidGamemode	Z
    // Local variable type table:
    //   start	length	slot	name	signature
    //   180	142	31	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
    //   567	2502	32	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WhenEntityDieProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */