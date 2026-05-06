package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class DomainExpansionTodoActiveProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: aconst_null
    //   8: astore_3
    //   9: dconst_0
    //   10: dstore #4
    //   12: dconst_0
    //   13: dstore #6
    //   15: dconst_0
    //   16: dstore #8
    //   18: dconst_0
    //   19: dstore #10
    //   21: dconst_0
    //   22: dstore #12
    //   24: dconst_0
    //   25: dstore #14
    //   27: dconst_0
    //   28: dstore #16
    //   30: dconst_0
    //   31: dstore #18
    //   33: dconst_0
    //   34: dstore #20
    //   36: dconst_0
    //   37: dstore #22
    //   39: dconst_0
    //   40: dstore #24
    //   42: dconst_0
    //   43: dstore #26
    //   45: aload_0
    //   46: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   49: getfield DomainExpansionRadius : D
    //   52: ldc2_w 2.0
    //   55: dmul
    //   56: dstore #6
    //   58: aload_1
    //   59: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   62: ldc 'x_pos_doma'
    //   64: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   67: dstore #18
    //   69: aload_1
    //   70: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   73: ldc 'y_pos_doma'
    //   75: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   78: dstore #10
    //   80: aload_1
    //   81: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   84: ldc 'z_pos_doma'
    //   86: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   89: dstore #4
    //   91: aload_0
    //   92: aload_1
    //   93: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   96: ldc 'takada_UUID'
    //   98: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   101: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   104: astore_3
    //   105: aload_1
    //   106: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   109: ldc 'Failed'
    //   111: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   114: ifne -> 490
    //   117: aload_1
    //   118: invokevirtual m_146908_ : ()F
    //   121: ldc 90.0
    //   123: fadd
    //   124: f2d
    //   125: ldc2_w 67.5
    //   128: dadd
    //   129: invokestatic toRadians : (D)D
    //   132: dstore #14
    //   134: aload_1
    //   135: invokevirtual m_146909_ : ()F
    //   138: f2d
    //   139: invokestatic toRadians : (D)D
    //   142: dstore #24
    //   144: aload_1
    //   145: invokevirtual m_20185_ : ()D
    //   148: dload #14
    //   150: invokestatic cos : (D)D
    //   153: dload #24
    //   155: invokestatic cos : (D)D
    //   158: dmul
    //   159: ldc2_w 0.5
    //   162: aload_1
    //   163: invokevirtual m_20205_ : ()F
    //   166: f2d
    //   167: dadd
    //   168: dmul
    //   169: dadd
    //   170: dstore #8
    //   172: aload_1
    //   173: invokevirtual m_20186_ : ()D
    //   176: dstore #26
    //   178: aload_1
    //   179: invokevirtual m_20189_ : ()D
    //   182: dload #14
    //   184: invokestatic sin : (D)D
    //   187: dload #24
    //   189: invokestatic cos : (D)D
    //   192: dmul
    //   193: ldc2_w 0.5
    //   196: aload_1
    //   197: invokevirtual m_20205_ : ()F
    //   200: f2d
    //   201: dadd
    //   202: dmul
    //   203: dadd
    //   204: dstore #12
    //   206: aload_3
    //   207: instanceof net/mcreator/jujutsucraft/entity/TakadaEntity
    //   210: ifne -> 490
    //   213: aload_1
    //   214: instanceof net/minecraft/world/entity/LivingEntity
    //   217: ifeq -> 263
    //   220: aload_1
    //   221: checkcast net/minecraft/world/entity/LivingEntity
    //   224: astore #28
    //   226: aload #28
    //   228: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   231: invokevirtual get : ()Ljava/lang/Object;
    //   234: checkcast net/minecraft/world/effect/MobEffect
    //   237: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   240: ifeq -> 263
    //   243: aload #28
    //   245: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   248: invokevirtual get : ()Ljava/lang/Object;
    //   251: checkcast net/minecraft/world/effect/MobEffect
    //   254: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   257: invokevirtual m_19557_ : ()I
    //   260: goto -> 264
    //   263: iconst_0
    //   264: bipush #20
    //   266: irem
    //   267: bipush #10
    //   269: if_icmpne -> 490
    //   272: aload_0
    //   273: instanceof net/minecraft/server/level/ServerLevel
    //   276: ifeq -> 490
    //   279: aload_0
    //   280: checkcast net/minecraft/server/level/ServerLevel
    //   283: astore #29
    //   285: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.TAKADA : Lnet/minecraftforge/registries/RegistryObject;
    //   288: invokevirtual get : ()Ljava/lang/Object;
    //   291: checkcast net/minecraft/world/entity/EntityType
    //   294: aload #29
    //   296: aconst_null
    //   297: aconst_null
    //   298: dload #8
    //   300: dload #26
    //   302: dload #12
    //   304: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   307: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   310: iconst_0
    //   311: iconst_0
    //   312: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   315: astore #30
    //   317: aload #30
    //   319: ifnull -> 490
    //   322: aload #30
    //   324: aload_0
    //   325: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   330: invokeinterface m_188501_ : ()F
    //   335: ldc 360.0
    //   337: fmul
    //   338: invokevirtual m_146922_ : (F)V
    //   341: aload_1
    //   342: aload #30
    //   344: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   347: aload #30
    //   349: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   352: ldc 'domain_entity'
    //   354: iconst_1
    //   355: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   358: aload #30
    //   360: astore #31
    //   362: aload #31
    //   364: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   367: invokevirtual m_5776_ : ()Z
    //   370: ifne -> 465
    //   373: aload #31
    //   375: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   378: ifnull -> 465
    //   381: aload #31
    //   383: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   386: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   389: new net/minecraft/commands/CommandSourceStack
    //   392: dup
    //   393: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   396: aload #31
    //   398: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   401: aload #31
    //   403: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   406: aload #31
    //   408: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   411: instanceof net/minecraft/server/level/ServerLevel
    //   414: ifeq -> 428
    //   417: aload #31
    //   419: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   422: checkcast net/minecraft/server/level/ServerLevel
    //   425: goto -> 429
    //   428: aconst_null
    //   429: iconst_4
    //   430: aload #31
    //   432: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   435: invokeinterface getString : ()Ljava/lang/String;
    //   440: aload #31
    //   442: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   445: aload #31
    //   447: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   450: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   453: aload #31
    //   455: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   458: ldc_w 'data merge entity @s {Invulnerable:1b}'
    //   461: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   464: pop
    //   465: aload_1
    //   466: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   469: ldc 'takada_UUID'
    //   471: aload #30
    //   473: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   476: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   479: aload #30
    //   481: astore_3
    //   482: aload #29
    //   484: aload #30
    //   486: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   489: pop
    //   490: aload_3
    //   491: instanceof net/mcreator/jujutsucraft/entity/TakadaEntity
    //   494: ifeq -> 1862
    //   497: aload_3
    //   498: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   501: ldc_w 'canFly'
    //   504: iconst_1
    //   505: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   508: aload_3
    //   509: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   512: ldc_w 'PRESS_Z'
    //   515: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   518: ifne -> 544
    //   521: aload_3
    //   522: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   525: ldc_w 'PRESS_Z'
    //   528: aload_1
    //   529: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   532: ldc_w 'PRESS_Z'
    //   535: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   538: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   541: goto -> 1221
    //   544: aload_1
    //   545: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   548: ldc_w 'skill'
    //   551: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   554: dconst_0
    //   555: dcmpg
    //   556: ifle -> 580
    //   559: aload_1
    //   560: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   563: ldc_w 'skill'
    //   566: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   569: ldc2_w 100.0
    //   572: drem
    //   573: ldc2_w 2.0
    //   576: dcmpl
    //   577: ifne -> 600
    //   580: aload_3
    //   581: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   584: ldc_w 'PRESS_Z'
    //   587: aload_1
    //   588: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   591: ldc_w 'PRESS_Z'
    //   594: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   597: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   600: aload_3
    //   601: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   604: ldc_w 'skill'
    //   607: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   610: dconst_0
    //   611: dcmpl
    //   612: ifle -> 1221
    //   615: aload_3
    //   616: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   619: ldc_w 'PRESS_Z'
    //   622: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   625: ifne -> 1221
    //   628: new net/minecraft/world/phys/Vec3
    //   631: dup
    //   632: dload #18
    //   634: dload #10
    //   636: dload #4
    //   638: invokespecial <init> : (DDD)V
    //   641: astore #28
    //   643: aload_0
    //   644: ldc net/minecraft/world/entity/Entity
    //   646: new net/minecraft/world/phys/AABB
    //   649: dup
    //   650: aload #28
    //   652: aload #28
    //   654: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   657: dload #6
    //   659: ldc2_w 2.0
    //   662: ddiv
    //   663: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   666: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   671: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   676: astore #29
    //   678: aload #29
    //   680: invokeinterface iterator : ()Ljava/util/Iterator;
    //   685: astore #30
    //   687: aload #30
    //   689: invokeinterface hasNext : ()Z
    //   694: ifeq -> 1170
    //   697: aload #30
    //   699: invokeinterface next : ()Ljava/lang/Object;
    //   704: checkcast net/minecraft/world/entity/Entity
    //   707: astore #31
    //   709: aload_1
    //   710: aload #31
    //   712: if_acmpeq -> 1167
    //   715: aload #31
    //   717: instanceof net/minecraft/world/entity/LivingEntity
    //   720: ifeq -> 1167
    //   723: aload #31
    //   725: invokevirtual m_6084_ : ()Z
    //   728: ifeq -> 1167
    //   731: aload #31
    //   733: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   736: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   739: new net/minecraft/resources/ResourceLocation
    //   742: dup
    //   743: ldc_w 'forge:ranged_ammo'
    //   746: invokespecial <init> : (Ljava/lang/String;)V
    //   749: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   752: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   755: ifne -> 1167
    //   758: aload_0
    //   759: aload_1
    //   760: aload #31
    //   762: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   765: ifeq -> 1167
    //   768: aload_0
    //   769: aload_1
    //   770: aload #31
    //   772: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   775: ifeq -> 1167
    //   778: aload_0
    //   779: instanceof net/minecraft/world/level/Level
    //   782: ifeq -> 893
    //   785: aload_0
    //   786: checkcast net/minecraft/world/level/Level
    //   789: astore #32
    //   791: aload #32
    //   793: invokevirtual m_5776_ : ()Z
    //   796: ifne -> 849
    //   799: aload #32
    //   801: aconst_null
    //   802: aload_3
    //   803: invokevirtual m_20185_ : ()D
    //   806: aload_3
    //   807: invokevirtual m_20186_ : ()D
    //   810: aload_3
    //   811: invokevirtual m_20189_ : ()D
    //   814: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   817: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   820: new net/minecraft/resources/ResourceLocation
    //   823: dup
    //   824: ldc_w 'jujutsucraft:clap'
    //   827: invokespecial <init> : (Ljava/lang/String;)V
    //   830: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   835: checkcast net/minecraft/sounds/SoundEvent
    //   838: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   841: fconst_1
    //   842: fconst_1
    //   843: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   846: goto -> 893
    //   849: aload #32
    //   851: aload_3
    //   852: invokevirtual m_20185_ : ()D
    //   855: aload_3
    //   856: invokevirtual m_20186_ : ()D
    //   859: aload_3
    //   860: invokevirtual m_20189_ : ()D
    //   863: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   866: new net/minecraft/resources/ResourceLocation
    //   869: dup
    //   870: ldc_w 'jujutsucraft:clap'
    //   873: invokespecial <init> : (Ljava/lang/String;)V
    //   876: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   881: checkcast net/minecraft/sounds/SoundEvent
    //   884: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   887: fconst_1
    //   888: fconst_1
    //   889: iconst_0
    //   890: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   893: aload_3
    //   894: astore #32
    //   896: aload #32
    //   898: aload #31
    //   900: invokevirtual m_20185_ : ()D
    //   903: aload_3
    //   904: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   907: getfield f_82479_ : D
    //   910: dsub
    //   911: aload #31
    //   913: invokevirtual m_20186_ : ()D
    //   916: aload_3
    //   917: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   920: getfield f_82480_ : D
    //   923: dsub
    //   924: aload #31
    //   926: invokevirtual m_20189_ : ()D
    //   929: aload_3
    //   930: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   933: getfield f_82481_ : D
    //   936: dsub
    //   937: invokevirtual m_6021_ : (DDD)V
    //   940: aload #32
    //   942: instanceof net/minecraft/server/level/ServerPlayer
    //   945: ifeq -> 1012
    //   948: aload #32
    //   950: checkcast net/minecraft/server/level/ServerPlayer
    //   953: astore #33
    //   955: aload #33
    //   957: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   960: aload #31
    //   962: invokevirtual m_20185_ : ()D
    //   965: aload_3
    //   966: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   969: getfield f_82479_ : D
    //   972: dsub
    //   973: aload #31
    //   975: invokevirtual m_20186_ : ()D
    //   978: aload_3
    //   979: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   982: getfield f_82480_ : D
    //   985: dsub
    //   986: aload #31
    //   988: invokevirtual m_20189_ : ()D
    //   991: aload_3
    //   992: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   995: getfield f_82481_ : D
    //   998: dsub
    //   999: aload #32
    //   1001: invokevirtual m_146908_ : ()F
    //   1004: aload #32
    //   1006: invokevirtual m_146909_ : ()F
    //   1009: invokevirtual m_9774_ : (DDDFF)V
    //   1012: aload_3
    //   1013: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   1016: new net/minecraft/world/phys/Vec3
    //   1019: dup
    //   1020: aload #31
    //   1022: invokevirtual m_20185_ : ()D
    //   1025: aload #31
    //   1027: invokevirtual m_20186_ : ()D
    //   1030: aload #31
    //   1032: invokevirtual m_20206_ : ()F
    //   1035: f2d
    //   1036: ldc2_w 0.5
    //   1039: dmul
    //   1040: dadd
    //   1041: aload #31
    //   1043: invokevirtual m_20189_ : ()D
    //   1046: invokespecial <init> : (DDD)V
    //   1049: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   1052: aload_0
    //   1053: instanceof net/minecraft/world/level/Level
    //   1056: ifeq -> 1167
    //   1059: aload_0
    //   1060: checkcast net/minecraft/world/level/Level
    //   1063: astore #32
    //   1065: aload #32
    //   1067: invokevirtual m_5776_ : ()Z
    //   1070: ifne -> 1123
    //   1073: aload #32
    //   1075: aconst_null
    //   1076: aload_3
    //   1077: invokevirtual m_20185_ : ()D
    //   1080: aload_3
    //   1081: invokevirtual m_20186_ : ()D
    //   1084: aload_3
    //   1085: invokevirtual m_20189_ : ()D
    //   1088: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1091: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1094: new net/minecraft/resources/ResourceLocation
    //   1097: dup
    //   1098: ldc_w 'jujutsucraft:clap'
    //   1101: invokespecial <init> : (Ljava/lang/String;)V
    //   1104: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1109: checkcast net/minecraft/sounds/SoundEvent
    //   1112: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1115: fconst_1
    //   1116: fconst_1
    //   1117: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1120: goto -> 1167
    //   1123: aload #32
    //   1125: aload_3
    //   1126: invokevirtual m_20185_ : ()D
    //   1129: aload_3
    //   1130: invokevirtual m_20186_ : ()D
    //   1133: aload_3
    //   1134: invokevirtual m_20189_ : ()D
    //   1137: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1140: new net/minecraft/resources/ResourceLocation
    //   1143: dup
    //   1144: ldc_w 'jujutsucraft:clap'
    //   1147: invokespecial <init> : (Ljava/lang/String;)V
    //   1150: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1155: checkcast net/minecraft/sounds/SoundEvent
    //   1158: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1161: fconst_1
    //   1162: fconst_1
    //   1163: iconst_0
    //   1164: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1167: goto -> 687
    //   1170: aload_1
    //   1171: instanceof net/minecraft/world/entity/LivingEntity
    //   1174: ifeq -> 1221
    //   1177: aload_1
    //   1178: checkcast net/minecraft/world/entity/LivingEntity
    //   1181: astore #28
    //   1183: aload #28
    //   1185: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1188: invokevirtual m_5776_ : ()Z
    //   1191: ifne -> 1221
    //   1194: aload #28
    //   1196: new net/minecraft/world/effect/MobEffectInstance
    //   1199: dup
    //   1200: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1203: invokevirtual get : ()Ljava/lang/Object;
    //   1206: checkcast net/minecraft/world/effect/MobEffect
    //   1209: bipush #15
    //   1211: iconst_0
    //   1212: iconst_0
    //   1213: iconst_0
    //   1214: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1217: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1220: pop
    //   1221: aload_3
    //   1222: aload_1
    //   1223: invokevirtual m_20142_ : ()Z
    //   1226: invokevirtual m_6858_ : (Z)V
    //   1229: aload_3
    //   1230: aload_1
    //   1231: invokevirtual m_6144_ : ()Z
    //   1234: invokevirtual m_20260_ : (Z)V
    //   1237: aload_3
    //   1238: instanceof net/minecraft/world/entity/LivingEntity
    //   1241: ifeq -> 1322
    //   1244: aload_3
    //   1245: checkcast net/minecraft/world/entity/LivingEntity
    //   1248: astore #28
    //   1250: aload #28
    //   1252: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1255: invokevirtual m_5776_ : ()Z
    //   1258: ifne -> 1322
    //   1261: aload #28
    //   1263: new net/minecraft/world/effect/MobEffectInstance
    //   1266: dup
    //   1267: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1270: bipush #60
    //   1272: aload_1
    //   1273: instanceof net/minecraft/world/entity/LivingEntity
    //   1276: ifeq -> 1310
    //   1279: aload_1
    //   1280: checkcast net/minecraft/world/entity/LivingEntity
    //   1283: astore #29
    //   1285: aload #29
    //   1287: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1290: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1293: ifeq -> 1310
    //   1296: aload #29
    //   1298: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1301: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1304: invokevirtual m_19564_ : ()I
    //   1307: goto -> 1311
    //   1310: iconst_0
    //   1311: iconst_1
    //   1312: imul
    //   1313: iconst_0
    //   1314: iconst_0
    //   1315: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1318: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1321: pop
    //   1322: aload_1
    //   1323: instanceof net/minecraft/world/entity/LivingEntity
    //   1326: ifeq -> 1352
    //   1329: aload_1
    //   1330: checkcast net/minecraft/world/entity/LivingEntity
    //   1333: astore #28
    //   1335: aload #28
    //   1337: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1340: invokevirtual get : ()Ljava/lang/Object;
    //   1343: checkcast net/minecraft/world/effect/MobEffect
    //   1346: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1349: ifne -> 1501
    //   1352: aload_3
    //   1353: astore #29
    //   1355: aload #29
    //   1357: dload #8
    //   1359: dload #26
    //   1361: dload #12
    //   1363: invokevirtual m_6021_ : (DDD)V
    //   1366: aload #29
    //   1368: instanceof net/minecraft/server/level/ServerPlayer
    //   1371: ifeq -> 1405
    //   1374: aload #29
    //   1376: checkcast net/minecraft/server/level/ServerPlayer
    //   1379: astore #30
    //   1381: aload #30
    //   1383: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1386: dload #8
    //   1388: dload #26
    //   1390: dload #12
    //   1392: aload #29
    //   1394: invokevirtual m_146908_ : ()F
    //   1397: aload #29
    //   1399: invokevirtual m_146909_ : ()F
    //   1402: invokevirtual m_9774_ : (DDDFF)V
    //   1405: aload_3
    //   1406: astore #29
    //   1408: aload #29
    //   1410: aload_1
    //   1411: invokevirtual m_146908_ : ()F
    //   1414: invokevirtual m_146922_ : (F)V
    //   1417: aload #29
    //   1419: aload_1
    //   1420: invokevirtual m_146909_ : ()F
    //   1423: invokevirtual m_146926_ : (F)V
    //   1426: aload #29
    //   1428: aload #29
    //   1430: invokevirtual m_146908_ : ()F
    //   1433: invokevirtual m_5618_ : (F)V
    //   1436: aload #29
    //   1438: aload #29
    //   1440: invokevirtual m_146908_ : ()F
    //   1443: invokevirtual m_5616_ : (F)V
    //   1446: aload #29
    //   1448: aload #29
    //   1450: invokevirtual m_146908_ : ()F
    //   1453: putfield f_19859_ : F
    //   1456: aload #29
    //   1458: aload #29
    //   1460: invokevirtual m_146909_ : ()F
    //   1463: putfield f_19860_ : F
    //   1466: aload #29
    //   1468: instanceof net/minecraft/world/entity/LivingEntity
    //   1471: ifeq -> 1501
    //   1474: aload #29
    //   1476: checkcast net/minecraft/world/entity/LivingEntity
    //   1479: astore #30
    //   1481: aload #30
    //   1483: aload #30
    //   1485: invokevirtual m_146908_ : ()F
    //   1488: putfield f_20884_ : F
    //   1491: aload #30
    //   1493: aload #30
    //   1495: invokevirtual m_146908_ : ()F
    //   1498: putfield f_20886_ : F
    //   1501: aload_3
    //   1502: new net/minecraft/world/phys/Vec3
    //   1505: dup
    //   1506: dconst_0
    //   1507: dconst_0
    //   1508: dconst_0
    //   1509: invokespecial <init> : (DDD)V
    //   1512: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1515: aload_1
    //   1516: instanceof net/minecraft/world/entity/LivingEntity
    //   1519: ifeq -> 1749
    //   1522: aload_1
    //   1523: checkcast net/minecraft/world/entity/LivingEntity
    //   1526: astore #28
    //   1528: aload #28
    //   1530: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1533: invokevirtual get : ()Ljava/lang/Object;
    //   1536: checkcast net/minecraft/world/effect/MobEffect
    //   1539: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1542: ifeq -> 1749
    //   1545: aload_3
    //   1546: instanceof net/minecraft/world/entity/LivingEntity
    //   1549: ifeq -> 1575
    //   1552: aload_3
    //   1553: checkcast net/minecraft/world/entity/LivingEntity
    //   1556: astore #29
    //   1558: aload #29
    //   1560: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1563: invokevirtual get : ()Ljava/lang/Object;
    //   1566: checkcast net/minecraft/world/effect/MobEffect
    //   1569: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1572: ifne -> 1749
    //   1575: aload_3
    //   1576: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1579: aload_3
    //   1580: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1583: ldc_w 'skill'
    //   1586: aload_1
    //   1587: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1590: ldc_w 'skill'
    //   1593: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1596: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1599: aload_3
    //   1600: instanceof net/minecraft/world/entity/LivingEntity
    //   1603: ifeq -> 1749
    //   1606: aload_3
    //   1607: checkcast net/minecraft/world/entity/LivingEntity
    //   1610: astore #30
    //   1612: aload #30
    //   1614: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1617: invokevirtual m_5776_ : ()Z
    //   1620: ifne -> 1749
    //   1623: aload #30
    //   1625: new net/minecraft/world/effect/MobEffectInstance
    //   1628: dup
    //   1629: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1632: invokevirtual get : ()Ljava/lang/Object;
    //   1635: checkcast net/minecraft/world/effect/MobEffect
    //   1638: aload_1
    //   1639: instanceof net/minecraft/world/entity/LivingEntity
    //   1642: ifeq -> 1688
    //   1645: aload_1
    //   1646: checkcast net/minecraft/world/entity/LivingEntity
    //   1649: astore #31
    //   1651: aload #31
    //   1653: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1656: invokevirtual get : ()Ljava/lang/Object;
    //   1659: checkcast net/minecraft/world/effect/MobEffect
    //   1662: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1665: ifeq -> 1688
    //   1668: aload #31
    //   1670: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1673: invokevirtual get : ()Ljava/lang/Object;
    //   1676: checkcast net/minecraft/world/effect/MobEffect
    //   1679: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1682: invokevirtual m_19557_ : ()I
    //   1685: goto -> 1689
    //   1688: iconst_0
    //   1689: aload_1
    //   1690: instanceof net/minecraft/world/entity/LivingEntity
    //   1693: ifeq -> 1739
    //   1696: aload_1
    //   1697: checkcast net/minecraft/world/entity/LivingEntity
    //   1700: astore #32
    //   1702: aload #32
    //   1704: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1707: invokevirtual get : ()Ljava/lang/Object;
    //   1710: checkcast net/minecraft/world/effect/MobEffect
    //   1713: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1716: ifeq -> 1739
    //   1719: aload #32
    //   1721: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1724: invokevirtual get : ()Ljava/lang/Object;
    //   1727: checkcast net/minecraft/world/effect/MobEffect
    //   1730: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1733: invokevirtual m_19564_ : ()I
    //   1736: goto -> 1740
    //   1739: iconst_0
    //   1740: iconst_0
    //   1741: iconst_0
    //   1742: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1745: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1748: pop
    //   1749: aload_1
    //   1750: invokevirtual m_6084_ : ()Z
    //   1753: ifne -> 1862
    //   1756: aload_3
    //   1757: astore #28
    //   1759: aload #28
    //   1761: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1764: invokevirtual m_5776_ : ()Z
    //   1767: ifne -> 1862
    //   1770: aload #28
    //   1772: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1775: ifnull -> 1862
    //   1778: aload #28
    //   1780: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1783: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1786: new net/minecraft/commands/CommandSourceStack
    //   1789: dup
    //   1790: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1793: aload #28
    //   1795: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1798: aload #28
    //   1800: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1803: aload #28
    //   1805: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1808: instanceof net/minecraft/server/level/ServerLevel
    //   1811: ifeq -> 1825
    //   1814: aload #28
    //   1816: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1819: checkcast net/minecraft/server/level/ServerLevel
    //   1822: goto -> 1826
    //   1825: aconst_null
    //   1826: iconst_4
    //   1827: aload #28
    //   1829: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1832: invokeinterface getString : ()Ljava/lang/String;
    //   1837: aload #28
    //   1839: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1842: aload #28
    //   1844: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1847: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1850: aload #28
    //   1852: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1855: ldc_w 'kill @s'
    //   1858: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1861: pop
    //   1862: aload_1
    //   1863: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1866: ldc 'Failed'
    //   1868: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1871: ifne -> 2159
    //   1874: dload #6
    //   1876: ldc2_w 0.5
    //   1879: dmul
    //   1880: ldc2_w 4.0
    //   1883: dsub
    //   1884: dstore #16
    //   1886: invokestatic random : ()D
    //   1889: ldc2_w 360.0
    //   1892: dmul
    //   1893: invokestatic toRadians : (D)D
    //   1896: dstore #14
    //   1898: invokestatic random : ()D
    //   1901: ldc2_w 0.5
    //   1904: dsub
    //   1905: ldc2_w 180.0
    //   1908: dmul
    //   1909: invokestatic toRadians : (D)D
    //   1912: dstore #22
    //   1914: invokestatic random : ()D
    //   1917: ldc2_w 0.5
    //   1920: dcmpg
    //   1921: ifge -> 1928
    //   1924: iconst_1
    //   1925: goto -> 1929
    //   1928: iconst_0
    //   1929: istore_2
    //   1930: iconst_0
    //   1931: istore #28
    //   1933: iload #28
    //   1935: bipush #72
    //   1937: if_icmpge -> 2159
    //   1940: invokestatic random : ()D
    //   1943: ldc2_w 0.5
    //   1946: dcmpg
    //   1947: ifge -> 2138
    //   1950: iload_2
    //   1951: ifeq -> 2048
    //   1954: dload #18
    //   1956: dload #20
    //   1958: invokestatic cos : (D)D
    //   1961: dload #22
    //   1963: invokestatic cos : (D)D
    //   1966: dload #14
    //   1968: invokestatic sin : (D)D
    //   1971: dload #22
    //   1973: invokestatic sin : (D)D
    //   1976: dmul
    //   1977: invokestatic abs : (D)D
    //   1980: dadd
    //   1981: dmul
    //   1982: dload #16
    //   1984: dmul
    //   1985: dadd
    //   1986: dstore #8
    //   1988: dload #10
    //   1990: dload #20
    //   1992: invokestatic sin : (D)D
    //   1995: dload #22
    //   1997: invokestatic sin : (D)D
    //   2000: dmul
    //   2001: ldc2_w -1.0
    //   2004: dmul
    //   2005: dload #16
    //   2007: dmul
    //   2008: dadd
    //   2009: dstore #26
    //   2011: dload #4
    //   2013: dload #20
    //   2015: invokestatic sin : (D)D
    //   2018: dload #22
    //   2020: invokestatic cos : (D)D
    //   2023: dload #14
    //   2025: invokestatic cos : (D)D
    //   2028: dload #22
    //   2030: invokestatic sin : (D)D
    //   2033: dmul
    //   2034: invokestatic abs : (D)D
    //   2037: dadd
    //   2038: dmul
    //   2039: dload #16
    //   2041: dmul
    //   2042: dadd
    //   2043: dstore #12
    //   2045: goto -> 2099
    //   2048: dload #18
    //   2050: dload #20
    //   2052: invokestatic cos : (D)D
    //   2055: dload #22
    //   2057: invokestatic cos : (D)D
    //   2060: dmul
    //   2061: dload #16
    //   2063: dmul
    //   2064: dadd
    //   2065: dstore #8
    //   2067: dload #10
    //   2069: dload #20
    //   2071: invokestatic sin : (D)D
    //   2074: dload #16
    //   2076: dmul
    //   2077: dadd
    //   2078: dstore #26
    //   2080: dload #4
    //   2082: dload #20
    //   2084: invokestatic cos : (D)D
    //   2087: dload #22
    //   2089: invokestatic sin : (D)D
    //   2092: dmul
    //   2093: dload #16
    //   2095: dmul
    //   2096: dadd
    //   2097: dstore #12
    //   2099: aload_0
    //   2100: instanceof net/minecraft/server/level/ServerLevel
    //   2103: ifeq -> 2138
    //   2106: aload_0
    //   2107: checkcast net/minecraft/server/level/ServerLevel
    //   2110: astore #29
    //   2112: aload #29
    //   2114: getstatic net/minecraft/core/particles/ParticleTypes.f_123748_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2117: dload #8
    //   2119: dload #26
    //   2121: dload #12
    //   2123: iconst_1
    //   2124: ldc2_w 0.5
    //   2127: ldc2_w 0.5
    //   2130: ldc2_w 0.5
    //   2133: dconst_0
    //   2134: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2137: pop
    //   2138: dload #20
    //   2140: ldc2_w 10.0
    //   2143: invokestatic random : ()D
    //   2146: dmul
    //   2147: invokestatic toRadians : (D)D
    //   2150: dadd
    //   2151: dstore #20
    //   2153: iinc #28, 1
    //   2156: goto -> 1933
    //   2159: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #35	-> 0
    //   #36	-> 4
    //   #37	-> 5
    //   #38	-> 7
    //   #39	-> 9
    //   #40	-> 12
    //   #41	-> 15
    //   #42	-> 18
    //   #43	-> 21
    //   #44	-> 24
    //   #45	-> 27
    //   #46	-> 30
    //   #47	-> 33
    //   #48	-> 36
    //   #49	-> 39
    //   #50	-> 42
    //   #51	-> 45
    //   #52	-> 58
    //   #53	-> 69
    //   #54	-> 80
    //   #55	-> 91
    //   #56	-> 105
    //   #57	-> 117
    //   #58	-> 134
    //   #59	-> 144
    //   #60	-> 172
    //   #61	-> 178
    //   #62	-> 206
    //   #63	-> 213
    //   #64	-> 272
    //   #65	-> 285
    //   #66	-> 317
    //   #67	-> 322
    //   #68	-> 341
    //   #69	-> 347
    //   #71	-> 358
    //   #72	-> 362
    //   #73	-> 381
    //   #74	-> 432
    //   #73	-> 461
    //   #77	-> 465
    //   #78	-> 479
    //   #79	-> 482
    //   #84	-> 490
    //   #85	-> 497
    //   #86	-> 508
    //   #87	-> 521
    //   #89	-> 544
    //   #90	-> 580
    //   #92	-> 600
    //   #93	-> 615
    //   #95	-> 628
    //   #96	-> 643
    //   #97	-> 678
    //   #98	-> 709
    //   #99	-> 715
    //   #100	-> 731
    //   #101	-> 758
    //   #102	-> 778
    //   #103	-> 791
    //   #104	-> 799
    //   #107	-> 849
    //   #112	-> 893
    //   #113	-> 896
    //   #114	-> 940
    //   #115	-> 955
    //   #116	-> 1001
    //   #115	-> 1009
    //   #118	-> 1012
    //   #119	-> 1052
    //   #120	-> 1065
    //   #121	-> 1073
    //   #124	-> 1123
    //   #132	-> 1167
    //   #134	-> 1170
    //   #135	-> 1194
    //   #139	-> 1221
    //   #140	-> 1229
    //   #141	-> 1237
    //   #142	-> 1261
    //   #144	-> 1322
    //   #146	-> 1352
    //   #147	-> 1355
    //   #148	-> 1366
    //   #149	-> 1381
    //   #152	-> 1405
    //   #153	-> 1408
    //   #154	-> 1417
    //   #155	-> 1426
    //   #156	-> 1436
    //   #157	-> 1446
    //   #158	-> 1456
    //   #159	-> 1466
    //   #160	-> 1481
    //   #161	-> 1491
    //   #165	-> 1501
    //   #166	-> 1515
    //   #167	-> 1545
    //   #168	-> 1575
    //   #169	-> 1579
    //   #170	-> 1599
    //   #171	-> 1623
    //   #172	-> 1638
    //   #173	-> 1689
    //   #171	-> 1745
    //   #176	-> 1749
    //   #178	-> 1756
    //   #179	-> 1759
    //   #180	-> 1778
    //   #181	-> 1829
    //   #180	-> 1858
    //   #186	-> 1862
    //   #187	-> 1874
    //   #188	-> 1886
    //   #189	-> 1898
    //   #190	-> 1914
    //   #191	-> 1930
    //   #192	-> 1940
    //   #193	-> 1950
    //   #194	-> 1954
    //   #195	-> 1988
    //   #196	-> 2011
    //   #198	-> 2048
    //   #199	-> 2067
    //   #200	-> 2080
    //   #202	-> 2099
    //   #203	-> 2112
    //   #205	-> 2138
    //   #191	-> 2153
    //   #208	-> 2159
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   226	37	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   362	103	31	_ent	Lnet/minecraft/world/entity/Entity;
    //   317	173	30	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   285	205	29	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   791	102	32	_level	Lnet/minecraft/world/level/Level;
    //   955	57	33	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   896	116	32	_ent	Lnet/minecraft/world/entity/Entity;
    //   1065	102	32	_level	Lnet/minecraft/world/level/Level;
    //   709	458	31	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   643	527	28	_center	Lnet/minecraft/world/phys/Vec3;
    //   678	492	29	_entfound	Ljava/util/List;
    //   1183	38	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1285	25	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1250	72	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1335	17	28	_livEnt68	Lnet/minecraft/world/entity/LivingEntity;
    //   1381	24	30	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   1355	50	29	_ent	Lnet/minecraft/world/entity/Entity;
    //   1481	20	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1408	93	29	_ent	Lnet/minecraft/world/entity/Entity;
    //   1558	17	29	_livEnt75	Lnet/minecraft/world/entity/LivingEntity;
    //   1651	37	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1702	37	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1612	137	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1528	221	28	_livEnt74	Lnet/minecraft/world/entity/LivingEntity;
    //   1759	103	28	_ent	Lnet/minecraft/world/entity/Entity;
    //   2112	26	29	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1933	226	28	index0	I
    //   0	2160	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2160	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2153	2	logic_a	Z
    //   9	2151	3	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	2148	4	z_center	D
    //   15	2145	6	range	D
    //   18	2142	8	x_pos	D
    //   21	2139	10	y_center	D
    //   24	2136	12	z_pos	D
    //   27	2133	14	yaw	D
    //   30	2130	16	dis	D
    //   33	2127	18	x_center	D
    //   36	2124	20	rad	D
    //   39	2121	22	rad_now	D
    //   42	2118	24	pitch	D
    //   45	2115	26	y_pos	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   678	492	29	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DomainExpansionTodoActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */