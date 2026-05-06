package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class CoffinoftheIronMountainActiveProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_2
    //   7: dconst_0
    //   8: dstore #4
    //   10: dconst_0
    //   11: dstore #6
    //   13: dconst_0
    //   14: dstore #8
    //   16: dconst_0
    //   17: dstore #10
    //   19: dconst_0
    //   20: dstore #12
    //   22: dconst_0
    //   23: dstore #14
    //   25: dconst_0
    //   26: dstore #16
    //   28: dconst_0
    //   29: dstore #18
    //   31: dconst_0
    //   32: dstore #20
    //   34: dconst_0
    //   35: dstore #22
    //   37: dconst_0
    //   38: dstore #24
    //   40: dconst_0
    //   41: dstore #26
    //   43: aload_0
    //   44: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   47: getfield DomainExpansionRadius : D
    //   50: ldc2_w 2.0
    //   53: dmul
    //   54: dstore #6
    //   56: aload_1
    //   57: instanceof net/minecraft/world/entity/LivingEntity
    //   60: ifeq -> 107
    //   63: aload_1
    //   64: checkcast net/minecraft/world/entity/LivingEntity
    //   67: astore #28
    //   69: aload #28
    //   71: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   74: invokevirtual get : ()Ljava/lang/Object;
    //   77: checkcast net/minecraft/world/effect/MobEffect
    //   80: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   83: ifeq -> 107
    //   86: aload #28
    //   88: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   91: invokevirtual get : ()Ljava/lang/Object;
    //   94: checkcast net/minecraft/world/effect/MobEffect
    //   97: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   100: invokevirtual m_19557_ : ()I
    //   103: i2d
    //   104: goto -> 108
    //   107: dconst_0
    //   108: dstore #12
    //   110: aload_1
    //   111: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   114: ldc 'x_pos_doma'
    //   116: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   119: dstore #18
    //   121: aload_1
    //   122: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   125: ldc 'y_pos_doma'
    //   127: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   130: dstore #14
    //   132: aload_1
    //   133: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   136: ldc 'z_pos_doma'
    //   138: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   141: dstore #4
    //   143: dload #12
    //   145: ldc2_w 10.0
    //   148: drem
    //   149: dconst_0
    //   150: dcmpl
    //   151: ifeq -> 166
    //   154: aload_1
    //   155: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   158: ldc 'StartDomainAttack'
    //   160: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   163: ifeq -> 673
    //   166: aload_0
    //   167: instanceof net/minecraft/server/level/ServerLevel
    //   170: ifeq -> 217
    //   173: aload_0
    //   174: checkcast net/minecraft/server/level/ServerLevel
    //   177: astore #28
    //   179: aload #28
    //   181: getstatic net/minecraft/core/particles/ParticleTypes.f_123744_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   184: dload #18
    //   186: dload #14
    //   188: dload #4
    //   190: bipush #15
    //   192: dload #6
    //   194: ldc2_w 0.25
    //   197: dmul
    //   198: dload #6
    //   200: ldc2_w 0.25
    //   203: dmul
    //   204: dload #6
    //   206: ldc2_w 0.25
    //   209: dmul
    //   210: ldc2_w 0.1
    //   213: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   216: pop
    //   217: aload_0
    //   218: instanceof net/minecraft/server/level/ServerLevel
    //   221: ifeq -> 268
    //   224: aload_0
    //   225: checkcast net/minecraft/server/level/ServerLevel
    //   228: astore #28
    //   230: aload #28
    //   232: getstatic net/minecraft/core/particles/ParticleTypes.f_123784_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   235: dload #18
    //   237: dload #14
    //   239: dload #4
    //   241: bipush #40
    //   243: dload #6
    //   245: ldc2_w 0.25
    //   248: dmul
    //   249: dload #6
    //   251: ldc2_w 0.25
    //   254: dmul
    //   255: dload #6
    //   257: ldc2_w 0.25
    //   260: dmul
    //   261: ldc2_w 0.1
    //   264: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   267: pop
    //   268: invokestatic random : ()D
    //   271: ldc2_w 0.5
    //   274: dcmpg
    //   275: ifge -> 488
    //   278: invokestatic random : ()D
    //   281: ldc2_w 360.0
    //   284: dmul
    //   285: invokestatic toRadians : (D)D
    //   288: dstore #20
    //   290: invokestatic random : ()D
    //   293: dload #6
    //   295: dmul
    //   296: dload #6
    //   298: ldc2_w 2.0
    //   301: ddiv
    //   302: dsub
    //   303: dstore #26
    //   305: dload #18
    //   307: dload #20
    //   309: invokestatic sin : (D)D
    //   312: dload #26
    //   314: dmul
    //   315: dadd
    //   316: dstore #10
    //   318: dload #14
    //   320: dstore #22
    //   322: dload #4
    //   324: dload #20
    //   326: invokestatic cos : (D)D
    //   329: dload #26
    //   331: dmul
    //   332: dadd
    //   333: dstore #16
    //   335: aload_0
    //   336: instanceof net/minecraft/world/level/Level
    //   339: ifeq -> 438
    //   342: aload_0
    //   343: checkcast net/minecraft/world/level/Level
    //   346: astore #28
    //   348: aload #28
    //   350: invokevirtual m_5776_ : ()Z
    //   353: ifne -> 400
    //   356: aload #28
    //   358: aconst_null
    //   359: dload #10
    //   361: dload #22
    //   363: dload #16
    //   365: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   368: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   371: new net/minecraft/resources/ResourceLocation
    //   374: dup
    //   375: ldc 'jujutsucraft:flame_explode'
    //   377: invokespecial <init> : (Ljava/lang/String;)V
    //   380: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   385: checkcast net/minecraft/sounds/SoundEvent
    //   388: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   391: ldc 0.25
    //   393: fconst_1
    //   394: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   397: goto -> 438
    //   400: aload #28
    //   402: dload #10
    //   404: dload #22
    //   406: dload #16
    //   408: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   411: new net/minecraft/resources/ResourceLocation
    //   414: dup
    //   415: ldc 'jujutsucraft:flame_explode'
    //   417: invokespecial <init> : (Ljava/lang/String;)V
    //   420: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   425: checkcast net/minecraft/sounds/SoundEvent
    //   428: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   431: ldc 0.25
    //   433: fconst_1
    //   434: iconst_0
    //   435: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   438: invokestatic random : ()D
    //   441: ldc2_w 0.3
    //   444: dcmpg
    //   445: ifge -> 488
    //   448: aload_0
    //   449: instanceof net/minecraft/server/level/ServerLevel
    //   452: ifeq -> 488
    //   455: aload_0
    //   456: checkcast net/minecraft/server/level/ServerLevel
    //   459: astore #28
    //   461: aload #28
    //   463: getstatic net/minecraft/core/particles/ParticleTypes.f_123756_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   466: dload #10
    //   468: dload #22
    //   470: dload #16
    //   472: bipush #30
    //   474: ldc2_w 0.25
    //   477: ldc2_w 4.0
    //   480: ldc2_w 0.25
    //   483: dconst_0
    //   484: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   487: pop
    //   488: dload #12
    //   490: ldc2_w 20.0
    //   493: drem
    //   494: dconst_0
    //   495: dcmpl
    //   496: ifeq -> 511
    //   499: aload_1
    //   500: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   503: ldc 'StartDomainAttack'
    //   505: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   508: ifeq -> 673
    //   511: aload_1
    //   512: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   515: ldc 'StartDomainAttack'
    //   517: iconst_0
    //   518: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   521: aload_1
    //   522: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   525: ldc 'skill'
    //   527: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   530: dstore_2
    //   531: aload_1
    //   532: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   535: ldc 'COOLDOWN_TICKS'
    //   537: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   540: dstore #8
    //   542: aload_1
    //   543: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   546: ldc 'COOLDOWN_TICKS'
    //   548: ldc2_w 60.0
    //   551: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   554: aload_1
    //   555: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   558: ldc 'skill'
    //   560: ldc2_w 406.0
    //   563: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   566: aload_1
    //   567: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   570: ldc 'Damage'
    //   572: ldc2_w 9.0
    //   575: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   578: aload_1
    //   579: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   582: ldc 'Range'
    //   584: dload #6
    //   586: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   589: aload_1
    //   590: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   593: ldc 'effect'
    //   595: ldc2_w 6.0
    //   598: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   601: aload_1
    //   602: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   605: ldc 'knockback'
    //   607: dconst_0
    //   608: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   611: aload_1
    //   612: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   615: ldc 'swing'
    //   617: iconst_0
    //   618: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   621: aload_1
    //   622: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   625: ldc 'attack'
    //   627: iconst_0
    //   628: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   631: aload_1
    //   632: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   635: ldc 'DomainAttack'
    //   637: iconst_1
    //   638: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   641: aload_0
    //   642: dload #18
    //   644: dload #14
    //   646: dload #4
    //   648: aload_1
    //   649: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   652: aload_1
    //   653: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   656: ldc 'skill'
    //   658: dload_2
    //   659: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   662: aload_1
    //   663: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   666: ldc 'COOLDOWN_TICKS'
    //   668: dload #8
    //   670: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   673: dload #12
    //   675: ldc2_w 5.0
    //   678: drem
    //   679: dconst_0
    //   680: dcmpl
    //   681: ifne -> 841
    //   684: dload #12
    //   686: ldc2_w 10.0
    //   689: drem
    //   690: dconst_0
    //   691: dcmpl
    //   692: ifne -> 841
    //   695: invokestatic random : ()D
    //   698: ldc2_w 720.0
    //   701: dmul
    //   702: invokestatic toRadians : (D)D
    //   705: dstore #20
    //   707: dload #18
    //   709: dload #20
    //   711: invokestatic sin : (D)D
    //   714: dload #6
    //   716: ldc2_w 2.0
    //   719: ddiv
    //   720: ldc2_w 5.0
    //   723: dsub
    //   724: dmul
    //   725: dadd
    //   726: dstore #10
    //   728: dload #14
    //   730: dstore #22
    //   732: dload #4
    //   734: dload #20
    //   736: invokestatic cos : (D)D
    //   739: dload #6
    //   741: ldc2_w 2.0
    //   744: ddiv
    //   745: ldc2_w 5.0
    //   748: dsub
    //   749: dmul
    //   750: dadd
    //   751: dstore #16
    //   753: aload_0
    //   754: instanceof net/minecraft/server/level/ServerLevel
    //   757: ifeq -> 795
    //   760: aload_0
    //   761: checkcast net/minecraft/server/level/ServerLevel
    //   764: astore #28
    //   766: aload #28
    //   768: getstatic net/minecraft/core/particles/ParticleTypes.f_123756_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   771: dload #10
    //   773: dload #22
    //   775: dload #16
    //   777: bipush #20
    //   779: ldc2_w 0.1
    //   782: ldc2_w 4.0
    //   785: ldc2_w 0.1
    //   788: ldc2_w 0.1
    //   791: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   794: pop
    //   795: aload_0
    //   796: instanceof net/minecraft/server/level/ServerLevel
    //   799: ifeq -> 841
    //   802: aload_0
    //   803: checkcast net/minecraft/server/level/ServerLevel
    //   806: astore #28
    //   808: aload #28
    //   810: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_MAGMA : Lnet/minecraftforge/registries/RegistryObject;
    //   813: invokevirtual get : ()Ljava/lang/Object;
    //   816: checkcast net/minecraft/core/particles/SimpleParticleType
    //   819: dload #10
    //   821: dload #22
    //   823: dload #16
    //   825: bipush #40
    //   827: ldc2_w 0.1
    //   830: ldc2_w 4.0
    //   833: ldc2_w 0.1
    //   836: dconst_1
    //   837: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   840: pop
    //   841: aload_1
    //   842: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   845: ldc 'cnt2_forDomain'
    //   847: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   850: ldc2_w 20.0
    //   853: dcmpl
    //   854: ifle -> 867
    //   857: aload_1
    //   858: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   861: ldc 'cnt2_forDomain'
    //   863: dconst_0
    //   864: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   867: aload_1
    //   868: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   871: ldc 'cnt1_forDomain'
    //   873: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   876: dstore #20
    //   878: aload_1
    //   879: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   882: ldc 'cnt2_forDomain'
    //   884: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   887: dstore #26
    //   889: iconst_0
    //   890: istore #28
    //   892: iload #28
    //   894: bipush #40
    //   896: if_icmpge -> 1142
    //   899: dload #20
    //   901: dstore #24
    //   903: iconst_0
    //   904: istore #29
    //   906: iload #29
    //   908: iconst_4
    //   909: if_icmpge -> 1074
    //   912: dload #18
    //   914: dload #20
    //   916: invokestatic sin : (D)D
    //   919: dload #26
    //   921: dmul
    //   922: dadd
    //   923: dstore #10
    //   925: dload #14
    //   927: dconst_0
    //   928: dadd
    //   929: dstore #22
    //   931: dload #4
    //   933: dload #20
    //   935: invokestatic cos : (D)D
    //   938: dload #26
    //   940: dmul
    //   941: dadd
    //   942: dstore #16
    //   944: invokestatic random : ()D
    //   947: ldc2_w 0.25
    //   950: dload #26
    //   952: dload #6
    //   954: ldc2_w 0.5
    //   957: dmul
    //   958: ddiv
    //   959: dadd
    //   960: dcmpg
    //   961: ifge -> 999
    //   964: aload_0
    //   965: instanceof net/minecraft/server/level/ServerLevel
    //   968: ifeq -> 999
    //   971: aload_0
    //   972: checkcast net/minecraft/server/level/ServerLevel
    //   975: astore #30
    //   977: aload #30
    //   979: getstatic net/minecraft/core/particles/ParticleTypes.f_123744_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   982: dload #10
    //   984: dload #22
    //   986: dload #16
    //   988: iconst_1
    //   989: dconst_0
    //   990: ldc2_w 0.05
    //   993: dconst_0
    //   994: dconst_0
    //   995: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   998: pop
    //   999: dload #26
    //   1001: ldc2_w 0.1
    //   1004: dadd
    //   1005: dload #6
    //   1007: ldc2_w 0.5
    //   1010: dmul
    //   1011: dcmpl
    //   1012: ifle -> 1057
    //   1015: aload_0
    //   1016: instanceof net/minecraft/server/level/ServerLevel
    //   1019: ifeq -> 1057
    //   1022: aload_0
    //   1023: checkcast net/minecraft/server/level/ServerLevel
    //   1026: astore #30
    //   1028: aload #30
    //   1030: getstatic net/minecraft/core/particles/ParticleTypes.f_123744_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1033: dload #10
    //   1035: dload #22
    //   1037: dload #16
    //   1039: bipush #20
    //   1041: ldc2_w 0.1
    //   1044: ldc2_w 4.0
    //   1047: ldc2_w 0.1
    //   1050: ldc2_w 0.1
    //   1053: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1056: pop
    //   1057: dload #20
    //   1059: ldc2_w 90.0
    //   1062: invokestatic toRadians : (D)D
    //   1065: dadd
    //   1066: dstore #20
    //   1068: iinc #29, 1
    //   1071: goto -> 906
    //   1074: dload #24
    //   1076: dstore #20
    //   1078: dload #20
    //   1080: invokestatic random : ()D
    //   1083: ldc2_w 0.5
    //   1086: dsub
    //   1087: ldc2_w 10.0
    //   1090: dmul
    //   1091: invokestatic toRadians : (D)D
    //   1094: dadd
    //   1095: dstore #20
    //   1097: dload #26
    //   1099: ldc2_w 0.1
    //   1102: dadd
    //   1103: dstore #26
    //   1105: dload #26
    //   1107: dload #6
    //   1109: ldc2_w 0.5
    //   1112: dmul
    //   1113: ldc2_w 4.0
    //   1116: dsub
    //   1117: dcmpl
    //   1118: ifle -> 1136
    //   1121: invokestatic random : ()D
    //   1124: ldc2_w 720.0
    //   1127: dmul
    //   1128: invokestatic toRadians : (D)D
    //   1131: dstore #20
    //   1133: dconst_0
    //   1134: dstore #26
    //   1136: iinc #28, 1
    //   1139: goto -> 892
    //   1142: aload_1
    //   1143: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1146: ldc 'cnt1_forDomain'
    //   1148: dload #20
    //   1150: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1153: aload_1
    //   1154: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1157: ldc 'cnt2_forDomain'
    //   1159: dload #26
    //   1161: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1164: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #22	-> 0
    //   #23	-> 4
    //   #24	-> 5
    //   #25	-> 7
    //   #26	-> 10
    //   #27	-> 13
    //   #28	-> 16
    //   #29	-> 19
    //   #30	-> 22
    //   #31	-> 25
    //   #32	-> 28
    //   #33	-> 31
    //   #34	-> 34
    //   #35	-> 37
    //   #36	-> 40
    //   #37	-> 43
    //   #38	-> 56
    //   #39	-> 110
    //   #40	-> 121
    //   #41	-> 132
    //   #42	-> 143
    //   #43	-> 166
    //   #44	-> 179
    //   #45	-> 217
    //   #46	-> 230
    //   #47	-> 268
    //   #48	-> 278
    //   #49	-> 290
    //   #50	-> 305
    //   #51	-> 318
    //   #52	-> 322
    //   #53	-> 335
    //   #54	-> 348
    //   #55	-> 356
    //   #57	-> 400
    //   #60	-> 438
    //   #61	-> 448
    //   #62	-> 461
    //   #65	-> 488
    //   #66	-> 511
    //   #67	-> 521
    //   #68	-> 531
    //   #69	-> 542
    //   #70	-> 554
    //   #71	-> 566
    //   #72	-> 578
    //   #73	-> 589
    //   #74	-> 601
    //   #75	-> 611
    //   #76	-> 621
    //   #77	-> 631
    //   #78	-> 641
    //   #79	-> 652
    //   #80	-> 662
    //   #83	-> 673
    //   #84	-> 684
    //   #85	-> 695
    //   #86	-> 707
    //   #87	-> 728
    //   #88	-> 732
    //   #89	-> 753
    //   #90	-> 766
    //   #91	-> 795
    //   #92	-> 808
    //   #95	-> 841
    //   #96	-> 857
    //   #98	-> 867
    //   #99	-> 878
    //   #100	-> 889
    //   #101	-> 899
    //   #102	-> 903
    //   #103	-> 912
    //   #104	-> 925
    //   #105	-> 931
    //   #106	-> 944
    //   #107	-> 964
    //   #108	-> 977
    //   #110	-> 999
    //   #111	-> 1015
    //   #112	-> 1028
    //   #114	-> 1057
    //   #102	-> 1068
    //   #116	-> 1074
    //   #117	-> 1078
    //   #118	-> 1097
    //   #119	-> 1105
    //   #120	-> 1121
    //   #121	-> 1133
    //   #100	-> 1136
    //   #124	-> 1142
    //   #125	-> 1153
    //   #126	-> 1164
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   69	38	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   179	38	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   230	38	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   348	90	28	_level	Lnet/minecraft/world/level/Level;
    //   461	27	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   766	29	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   808	33	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   977	22	30	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1028	29	30	_level	Lnet/minecraft/server/level/ServerLevel;
    //   906	168	29	index1	I
    //   892	250	28	index0	I
    //   0	1165	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1165	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1158	2	old_skill	D
    //   10	1155	4	z_center	D
    //   13	1152	6	range	D
    //   16	1149	8	old_cooldown	D
    //   19	1146	10	x_pos	D
    //   22	1143	12	tick	D
    //   25	1140	14	y_center	D
    //   28	1137	16	z_pos	D
    //   31	1134	18	x_center	D
    //   34	1131	20	num1	D
    //   37	1128	22	y_pos	D
    //   40	1125	24	num3	D
    //   43	1122	26	num2	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CoffinoftheIronMountainActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */