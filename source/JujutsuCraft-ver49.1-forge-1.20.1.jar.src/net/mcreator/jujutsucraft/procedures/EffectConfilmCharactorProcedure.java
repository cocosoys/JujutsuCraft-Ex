package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class EffectConfilmCharactorProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity entityiterator) {
    // Byte code:
    //   0: aload #7
    //   2: ifnull -> 10
    //   5: aload #8
    //   7: ifnonnull -> 11
    //   10: return
    //   11: aconst_null
    //   12: astore #9
    //   14: aconst_null
    //   15: astore #10
    //   17: ldc ''
    //   19: astore #11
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
    //   45: dconst_0
    //   46: dstore #28
    //   48: dconst_0
    //   49: dstore #30
    //   51: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   54: astore #32
    //   56: aload #8
    //   58: astore #9
    //   60: aload #9
    //   62: instanceof net/minecraft/world/entity/LivingEntity
    //   65: ifne -> 69
    //   68: return
    //   69: aload #9
    //   71: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   74: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   77: new net/minecraft/resources/ResourceLocation
    //   80: dup
    //   81: ldc 'jujutsucraft:ten_shadows_technique'
    //   83: invokespecial <init> : (Ljava/lang/String;)V
    //   86: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   89: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   92: ifeq -> 210
    //   95: aload #9
    //   97: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   100: ldc 'Ambush'
    //   102: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   105: ifne -> 210
    //   108: aload #7
    //   110: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   113: ldc 'friend_num'
    //   115: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   118: aload #9
    //   120: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   123: ldc 'friend_num2'
    //   125: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   128: dcmpl
    //   129: ifeq -> 210
    //   132: aload #7
    //   134: instanceof net/minecraft/world/entity/player/Player
    //   137: ifeq -> 173
    //   140: aload #7
    //   142: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   145: aconst_null
    //   146: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   149: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   152: dup
    //   153: invokespecial <init> : ()V
    //   156: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   159: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   162: getfield PlayerCursePower : D
    //   165: dconst_0
    //   166: dcmpl
    //   167: ifeq -> 210
    //   170: goto -> 199
    //   173: aload #7
    //   175: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   178: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   181: new net/minecraft/resources/ResourceLocation
    //   184: dup
    //   185: ldc 'forge:no_curse_power'
    //   187: invokespecial <init> : (Ljava/lang/String;)V
    //   190: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   193: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   196: ifne -> 210
    //   199: aload #9
    //   201: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   204: ldc 'failed_adjustment'
    //   206: iconst_1
    //   207: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   210: aload_0
    //   211: aload #7
    //   213: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   216: ldc 'OWNER_UUID'
    //   218: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   221: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   224: astore #10
    //   226: aload #7
    //   228: instanceof net/minecraft/world/entity/LivingEntity
    //   231: ifeq -> 258
    //   234: aload #7
    //   236: checkcast net/minecraft/world/entity/LivingEntity
    //   239: astore #33
    //   241: aload #33
    //   243: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   246: invokevirtual get : ()Ljava/lang/Object;
    //   249: checkcast net/minecraft/world/effect/MobEffect
    //   252: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   255: ifne -> 298
    //   258: aload #10
    //   260: instanceof net/minecraft/world/entity/LivingEntity
    //   263: ifeq -> 505
    //   266: aload #10
    //   268: instanceof net/minecraft/world/entity/LivingEntity
    //   271: ifeq -> 505
    //   274: aload #10
    //   276: checkcast net/minecraft/world/entity/LivingEntity
    //   279: astore #34
    //   281: aload #34
    //   283: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   286: invokevirtual get : ()Ljava/lang/Object;
    //   289: checkcast net/minecraft/world/effect/MobEffect
    //   292: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   295: ifeq -> 505
    //   298: aload #9
    //   300: instanceof net/minecraft/world/entity/LivingEntity
    //   303: ifeq -> 328
    //   306: aload #9
    //   308: checkcast net/minecraft/world/entity/LivingEntity
    //   311: astore #35
    //   313: aload #35
    //   315: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   318: invokevirtual get : ()Ljava/lang/Object;
    //   321: checkcast net/minecraft/world/effect/MobEffect
    //   324: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   327: pop
    //   328: aload #7
    //   330: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   333: ldc 'ignore'
    //   335: iconst_1
    //   336: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   339: aload #7
    //   341: instanceof net/mcreator/jujutsucraft/entity/TruckEntity
    //   344: ifeq -> 505
    //   347: aload #9
    //   349: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   352: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   355: new net/minecraft/resources/ResourceLocation
    //   358: dup
    //   359: ldc 'forge:not_living'
    //   361: invokespecial <init> : (Ljava/lang/String;)V
    //   364: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   367: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   370: ifne -> 399
    //   373: aload #9
    //   375: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   378: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   381: new net/minecraft/resources/ResourceLocation
    //   384: dup
    //   385: ldc 'forge:ranged_ammo'
    //   387: invokespecial <init> : (Ljava/lang/String;)V
    //   390: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   393: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   396: ifeq -> 505
    //   399: aload #9
    //   401: astore #35
    //   403: aload #35
    //   405: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   408: invokevirtual m_5776_ : ()Z
    //   411: ifne -> 505
    //   414: aload #35
    //   416: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   419: ifnull -> 505
    //   422: aload #35
    //   424: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   427: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   430: new net/minecraft/commands/CommandSourceStack
    //   433: dup
    //   434: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   437: aload #35
    //   439: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   442: aload #35
    //   444: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   447: aload #35
    //   449: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   452: instanceof net/minecraft/server/level/ServerLevel
    //   455: ifeq -> 469
    //   458: aload #35
    //   460: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   463: checkcast net/minecraft/server/level/ServerLevel
    //   466: goto -> 470
    //   469: aconst_null
    //   470: iconst_4
    //   471: aload #35
    //   473: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   476: invokeinterface getString : ()Ljava/lang/String;
    //   481: aload #35
    //   483: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   486: aload #35
    //   488: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   491: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   494: aload #35
    //   496: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   499: ldc 'kill @s'
    //   501: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   504: pop
    //   505: aload #7
    //   507: instanceof net/mcreator/jujutsucraft/entity/PurpleEntity
    //   510: ifeq -> 556
    //   513: aload #7
    //   515: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   518: ldc 'explode'
    //   520: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   523: ifeq -> 556
    //   526: aload #9
    //   528: instanceof net/minecraft/world/entity/LivingEntity
    //   531: ifeq -> 556
    //   534: aload #9
    //   536: checkcast net/minecraft/world/entity/LivingEntity
    //   539: astore #33
    //   541: aload #33
    //   543: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   546: invokevirtual get : ()Ljava/lang/Object;
    //   549: checkcast net/minecraft/world/effect/MobEffect
    //   552: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   555: pop
    //   556: aload #9
    //   558: instanceof net/minecraft/world/entity/LivingEntity
    //   561: ifeq -> 1041
    //   564: aload #9
    //   566: checkcast net/minecraft/world/entity/LivingEntity
    //   569: astore #33
    //   571: aload #33
    //   573: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   576: invokevirtual get : ()Ljava/lang/Object;
    //   579: checkcast net/minecraft/world/effect/MobEffect
    //   582: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   585: ifeq -> 1041
    //   588: aload #7
    //   590: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   593: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   596: new net/minecraft/resources/ResourceLocation
    //   599: dup
    //   600: ldc 'forge:ranged_ammo'
    //   602: invokespecial <init> : (Ljava/lang/String;)V
    //   605: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   608: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   611: ifne -> 629
    //   614: aload #7
    //   616: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   619: ldc 'NameRanged_ranged'
    //   621: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   624: dconst_0
    //   625: dcmpl
    //   626: ifeq -> 655
    //   629: aload #7
    //   631: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   634: ldc 'Stop'
    //   636: iconst_1
    //   637: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   640: aload #7
    //   642: new net/minecraft/world/phys/Vec3
    //   645: dup
    //   646: dconst_0
    //   647: dconst_0
    //   648: dconst_0
    //   649: invokespecial <init> : (DDD)V
    //   652: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   655: aload #7
    //   657: instanceof net/minecraft/world/entity/LivingEntity
    //   660: ifeq -> 1041
    //   663: aload #7
    //   665: checkcast net/minecraft/world/entity/LivingEntity
    //   668: astore #34
    //   670: aload #34
    //   672: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   675: invokevirtual get : ()Ljava/lang/Object;
    //   678: checkcast net/minecraft/world/effect/MobEffect
    //   681: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   684: ifeq -> 1041
    //   687: aload #7
    //   689: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   692: ldc 'attack'
    //   694: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   697: ifeq -> 1041
    //   700: aload #7
    //   702: instanceof net/minecraft/world/entity/LivingEntity
    //   705: ifeq -> 753
    //   708: aload #7
    //   710: checkcast net/minecraft/world/entity/LivingEntity
    //   713: astore #35
    //   715: aload #35
    //   717: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   720: invokevirtual get : ()Ljava/lang/Object;
    //   723: checkcast net/minecraft/world/effect/MobEffect
    //   726: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   729: ifeq -> 753
    //   732: aload #35
    //   734: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   737: invokevirtual get : ()Ljava/lang/Object;
    //   740: checkcast net/minecraft/world/effect/MobEffect
    //   743: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   746: invokevirtual m_19564_ : ()I
    //   749: i2d
    //   750: goto -> 754
    //   753: dconst_0
    //   754: dstore #24
    //   756: aload #9
    //   758: instanceof net/minecraft/world/entity/LivingEntity
    //   761: ifeq -> 809
    //   764: aload #9
    //   766: checkcast net/minecraft/world/entity/LivingEntity
    //   769: astore #35
    //   771: aload #35
    //   773: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   776: invokevirtual get : ()Ljava/lang/Object;
    //   779: checkcast net/minecraft/world/effect/MobEffect
    //   782: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   785: ifeq -> 809
    //   788: aload #35
    //   790: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   793: invokevirtual get : ()Ljava/lang/Object;
    //   796: checkcast net/minecraft/world/effect/MobEffect
    //   799: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   802: invokevirtual m_19564_ : ()I
    //   805: i2d
    //   806: goto -> 810
    //   809: dconst_0
    //   810: dstore #18
    //   812: aload #9
    //   814: instanceof net/minecraft/world/entity/LivingEntity
    //   817: ifeq -> 865
    //   820: aload #9
    //   822: checkcast net/minecraft/world/entity/LivingEntity
    //   825: astore #35
    //   827: aload #35
    //   829: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   832: invokevirtual get : ()Ljava/lang/Object;
    //   835: checkcast net/minecraft/world/effect/MobEffect
    //   838: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   841: ifeq -> 865
    //   844: aload #35
    //   846: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   849: invokevirtual get : ()Ljava/lang/Object;
    //   852: checkcast net/minecraft/world/effect/MobEffect
    //   855: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   858: invokevirtual m_19557_ : ()I
    //   861: i2d
    //   862: goto -> 866
    //   865: dconst_0
    //   866: dstore #20
    //   868: dload #18
    //   870: dload #24
    //   872: ldc2_w 8.0
    //   875: dadd
    //   876: ldc2_w 8.0
    //   879: ddiv
    //   880: invokestatic ceil : (D)D
    //   883: dsub
    //   884: invokestatic round : (D)J
    //   887: l2d
    //   888: dstore #18
    //   890: dload #24
    //   892: dload #24
    //   894: ldc2_w 8.0
    //   897: dadd
    //   898: ldc2_w 8.0
    //   901: ddiv
    //   902: invokestatic ceil : (D)D
    //   905: dsub
    //   906: invokestatic round : (D)J
    //   909: l2d
    //   910: dstore #24
    //   912: aload #9
    //   914: instanceof net/minecraft/world/entity/LivingEntity
    //   917: ifeq -> 942
    //   920: aload #9
    //   922: checkcast net/minecraft/world/entity/LivingEntity
    //   925: astore #35
    //   927: aload #35
    //   929: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   932: invokevirtual get : ()Ljava/lang/Object;
    //   935: checkcast net/minecraft/world/effect/MobEffect
    //   938: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   941: pop
    //   942: dload #18
    //   944: dconst_0
    //   945: dcmpl
    //   946: iflt -> 1003
    //   949: aload #9
    //   951: instanceof net/minecraft/world/entity/LivingEntity
    //   954: ifeq -> 1003
    //   957: aload #9
    //   959: checkcast net/minecraft/world/entity/LivingEntity
    //   962: astore #35
    //   964: aload #35
    //   966: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   969: invokevirtual m_5776_ : ()Z
    //   972: ifne -> 1003
    //   975: aload #35
    //   977: new net/minecraft/world/effect/MobEffectInstance
    //   980: dup
    //   981: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   984: invokevirtual get : ()Ljava/lang/Object;
    //   987: checkcast net/minecraft/world/effect/MobEffect
    //   990: dload #20
    //   992: d2i
    //   993: dload #18
    //   995: d2i
    //   996: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;II)V
    //   999: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1002: pop
    //   1003: aload_0
    //   1004: instanceof net/minecraft/server/level/ServerLevel
    //   1007: ifeq -> 1041
    //   1010: aload_0
    //   1011: checkcast net/minecraft/server/level/ServerLevel
    //   1014: astore #35
    //   1016: aload #35
    //   1018: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1021: dload_1
    //   1022: dload_3
    //   1023: dload #5
    //   1025: bipush #10
    //   1027: ldc2_w 0.5
    //   1030: ldc2_w 0.5
    //   1033: ldc2_w 0.5
    //   1036: dconst_1
    //   1037: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1040: pop
    //   1041: aload #7
    //   1043: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1046: ldc_w 'skill'
    //   1049: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1052: ldc2_w 100.0
    //   1055: dcmpl
    //   1056: ifle -> 1670
    //   1059: aload #9
    //   1061: instanceof net/minecraft/world/entity/LivingEntity
    //   1064: ifeq -> 1085
    //   1067: aload #9
    //   1069: checkcast net/minecraft/world/entity/LivingEntity
    //   1072: astore #33
    //   1074: aload #33
    //   1076: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   1079: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   1082: goto -> 1088
    //   1085: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1088: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1091: astore #32
    //   1093: aload #32
    //   1095: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1098: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   1101: invokevirtual get : ()Ljava/lang/Object;
    //   1104: if_acmpeq -> 1121
    //   1107: aload #32
    //   1109: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1112: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_BODY_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   1115: invokevirtual get : ()Ljava/lang/Object;
    //   1118: if_acmpne -> 1670
    //   1121: aload #7
    //   1123: instanceof net/minecraft/world/entity/player/Player
    //   1126: ifeq -> 1152
    //   1129: aload #7
    //   1131: checkcast net/minecraft/world/entity/player/Player
    //   1134: astore #33
    //   1136: aload #33
    //   1138: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   1141: aload #32
    //   1143: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1146: invokevirtual m_41519_ : (Lnet/minecraft/world/item/Item;)Z
    //   1149: ifne -> 1670
    //   1152: aload #9
    //   1154: instanceof net/minecraft/world/entity/player/Player
    //   1157: ifeq -> 1197
    //   1160: aload #9
    //   1162: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1165: aconst_null
    //   1166: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1169: aconst_null
    //   1170: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1173: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1176: astore #34
    //   1178: aload #34
    //   1180: ifnull -> 1197
    //   1183: aload #34
    //   1185: getfield PlayerCurseTechnique : D
    //   1188: dstore #28
    //   1190: aload #34
    //   1192: getfield PlayerCurseTechnique2 : D
    //   1195: dstore #30
    //   1197: aload #9
    //   1199: instanceof net/minecraft/world/entity/player/Player
    //   1202: ifeq -> 1226
    //   1205: dload #28
    //   1207: ldc2_w 16.0
    //   1210: dcmpl
    //   1211: ifeq -> 1242
    //   1214: dload #30
    //   1216: ldc2_w 16.0
    //   1219: dcmpl
    //   1220: ifne -> 1670
    //   1223: goto -> 1242
    //   1226: aload #9
    //   1228: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
    //   1231: ifne -> 1242
    //   1234: aload #9
    //   1236: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade010Entity
    //   1239: ifeq -> 1670
    //   1242: aload #7
    //   1244: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1247: ldc_w 'skill'
    //   1250: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1253: invokestatic round : (D)J
    //   1256: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   1261: astore #11
    //   1263: aload #32
    //   1265: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1268: aload #11
    //   1270: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1273: ldc2_w 100.0
    //   1276: dcmpl
    //   1277: iflt -> 1670
    //   1280: aload #9
    //   1282: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1285: ldc_w 'skill'
    //   1288: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1291: dstore #14
    //   1293: aload #9
    //   1295: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1298: ldc_w 'Damage'
    //   1301: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1304: dstore #22
    //   1306: aload #9
    //   1308: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1311: ldc_w 'skill'
    //   1314: dconst_0
    //   1315: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1318: aload #9
    //   1320: instanceof net/minecraft/world/entity/LivingEntity
    //   1323: ifeq -> 1390
    //   1326: aload #9
    //   1328: checkcast net/minecraft/world/entity/LivingEntity
    //   1331: astore #34
    //   1333: aload #34
    //   1335: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1338: invokevirtual m_5776_ : ()Z
    //   1341: ifne -> 1390
    //   1344: aload #34
    //   1346: new net/minecraft/world/effect/MobEffectInstance
    //   1349: dup
    //   1350: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   1353: invokevirtual get : ()Ljava/lang/Object;
    //   1356: checkcast net/minecraft/world/effect/MobEffect
    //   1359: iconst_1
    //   1360: aload #32
    //   1362: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1365: aload #11
    //   1367: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1370: ldc2_w 100.0
    //   1373: ddiv
    //   1374: invokestatic floor : (D)D
    //   1377: invokestatic round : (D)J
    //   1380: l2i
    //   1381: iconst_0
    //   1382: iconst_0
    //   1383: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1386: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1389: pop
    //   1390: aload #9
    //   1392: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1395: ldc_w 'skill'
    //   1398: dload #14
    //   1400: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1403: aload #9
    //   1405: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1408: ldc_w 'Damage'
    //   1411: aload #9
    //   1413: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1416: ldc_w 'Damage'
    //   1419: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1422: dload #22
    //   1424: invokestatic max : (DD)D
    //   1427: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1430: aload #9
    //   1432: instanceof net/minecraft/world/entity/LivingEntity
    //   1435: ifeq -> 1454
    //   1438: aload #9
    //   1440: checkcast net/minecraft/world/entity/LivingEntity
    //   1443: astore #34
    //   1445: aload #34
    //   1447: invokevirtual m_21223_ : ()F
    //   1450: f2d
    //   1451: goto -> 1457
    //   1454: ldc2_w -1.0
    //   1457: dstore #16
    //   1459: aload #9
    //   1461: new net/minecraft/world/damagesource/DamageSource
    //   1464: dup
    //   1465: aload_0
    //   1466: invokeinterface m_9598_ : ()Lnet/minecraft/core/RegistryAccess;
    //   1471: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   1474: invokeinterface m_175515_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry;
    //   1479: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   1482: new net/minecraft/resources/ResourceLocation
    //   1485: dup
    //   1486: ldc_w 'jujutsucraft:damage_combat'
    //   1489: invokespecial <init> : (Ljava/lang/String;)V
    //   1492: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
    //   1495: invokeinterface m_246971_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;
    //   1500: invokespecial <init> : (Lnet/minecraft/core/Holder;)V
    //   1503: ldc_w 0.01
    //   1506: invokevirtual m_6469_ : (Lnet/minecraft/world/damagesource/DamageSource;F)Z
    //   1509: pop
    //   1510: dload #16
    //   1512: aload #9
    //   1514: instanceof net/minecraft/world/entity/LivingEntity
    //   1517: ifeq -> 1535
    //   1520: aload #9
    //   1522: checkcast net/minecraft/world/entity/LivingEntity
    //   1525: astore #34
    //   1527: aload #34
    //   1529: invokevirtual m_21223_ : ()F
    //   1532: goto -> 1538
    //   1535: ldc_w -1.0
    //   1538: f2d
    //   1539: dcmpl
    //   1540: ifeq -> 1670
    //   1543: aload #9
    //   1545: instanceof net/minecraft/world/entity/LivingEntity
    //   1548: ifeq -> 1567
    //   1551: aload #9
    //   1553: checkcast net/minecraft/world/entity/LivingEntity
    //   1556: astore #35
    //   1558: aload #35
    //   1560: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1563: iconst_1
    //   1564: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1567: aload_0
    //   1568: instanceof net/minecraft/world/level/Level
    //   1571: ifeq -> 1670
    //   1574: aload_0
    //   1575: checkcast net/minecraft/world/level/Level
    //   1578: astore #35
    //   1580: aload #35
    //   1582: invokevirtual m_5776_ : ()Z
    //   1585: ifne -> 1632
    //   1588: aload #35
    //   1590: aconst_null
    //   1591: dload_1
    //   1592: dload_3
    //   1593: dload #5
    //   1595: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1598: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1601: new net/minecraft/resources/ResourceLocation
    //   1604: dup
    //   1605: ldc_w 'jujutsucraft:guard_just'
    //   1608: invokespecial <init> : (Ljava/lang/String;)V
    //   1611: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1616: checkcast net/minecraft/sounds/SoundEvent
    //   1619: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1622: ldc_w 0.3
    //   1625: fconst_1
    //   1626: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1629: goto -> 1670
    //   1632: aload #35
    //   1634: dload_1
    //   1635: dload_3
    //   1636: dload #5
    //   1638: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1641: new net/minecraft/resources/ResourceLocation
    //   1644: dup
    //   1645: ldc_w 'jujutsucraft:guard_just'
    //   1648: invokespecial <init> : (Ljava/lang/String;)V
    //   1651: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1656: checkcast net/minecraft/sounds/SoundEvent
    //   1659: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1662: ldc_w 0.3
    //   1665: fconst_1
    //   1666: iconst_0
    //   1667: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1670: aload #9
    //   1672: instanceof net/minecraft/world/entity/LivingEntity
    //   1675: ifeq -> 1710
    //   1678: aload #9
    //   1680: checkcast net/minecraft/world/entity/LivingEntity
    //   1683: astore #33
    //   1685: aload #33
    //   1687: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1690: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1693: ifeq -> 1710
    //   1696: aload #33
    //   1698: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1701: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1704: invokevirtual m_19564_ : ()I
    //   1707: goto -> 1711
    //   1710: iconst_0
    //   1711: iconst_3
    //   1712: if_icmpgt -> 2479
    //   1715: aload #9
    //   1717: instanceof net/minecraft/world/entity/player/Player
    //   1720: ifne -> 2479
    //   1723: aload #7
    //   1725: instanceof net/minecraft/world/entity/LivingEntity
    //   1728: ifeq -> 1764
    //   1731: aload #7
    //   1733: checkcast net/minecraft/world/entity/LivingEntity
    //   1736: astore #34
    //   1738: aload #34
    //   1740: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1743: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1746: ifeq -> 1764
    //   1749: aload #34
    //   1751: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1754: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1757: invokevirtual m_19564_ : ()I
    //   1760: i2d
    //   1761: goto -> 1765
    //   1764: dconst_0
    //   1765: dstore #26
    //   1767: aload #9
    //   1769: instanceof net/minecraft/world/entity/LivingEntity
    //   1772: ifeq -> 1808
    //   1775: aload #9
    //   1777: checkcast net/minecraft/world/entity/LivingEntity
    //   1780: astore #34
    //   1782: aload #34
    //   1784: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1787: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1790: ifeq -> 1808
    //   1793: aload #34
    //   1795: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1798: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1801: invokevirtual m_19564_ : ()I
    //   1804: i2d
    //   1805: goto -> 1809
    //   1808: dconst_0
    //   1809: dstore #12
    //   1811: aload #7
    //   1813: instanceof net/minecraft/world/entity/LivingEntity
    //   1816: ifeq -> 1893
    //   1819: aload #7
    //   1821: checkcast net/minecraft/world/entity/LivingEntity
    //   1824: astore #34
    //   1826: aload #34
    //   1828: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1831: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1834: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1837: ifeq -> 1893
    //   1840: dload #26
    //   1842: aload #7
    //   1844: instanceof net/minecraft/world/entity/LivingEntity
    //   1847: ifeq -> 1885
    //   1850: aload #7
    //   1852: checkcast net/minecraft/world/entity/LivingEntity
    //   1855: astore #35
    //   1857: aload #35
    //   1859: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1862: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1865: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1868: ifeq -> 1885
    //   1871: aload #35
    //   1873: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1876: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1879: invokevirtual m_22115_ : ()D
    //   1882: goto -> 1886
    //   1885: dconst_0
    //   1886: ldc2_w 0.333
    //   1889: dmul
    //   1890: dadd
    //   1891: dstore #26
    //   1893: aload #7
    //   1895: instanceof net/minecraft/world/entity/LivingEntity
    //   1898: ifeq -> 1975
    //   1901: aload #7
    //   1903: checkcast net/minecraft/world/entity/LivingEntity
    //   1906: astore #34
    //   1908: aload #34
    //   1910: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1913: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1916: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1919: ifeq -> 1975
    //   1922: dload #12
    //   1924: aload #9
    //   1926: instanceof net/minecraft/world/entity/LivingEntity
    //   1929: ifeq -> 1967
    //   1932: aload #9
    //   1934: checkcast net/minecraft/world/entity/LivingEntity
    //   1937: astore #35
    //   1939: aload #35
    //   1941: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1944: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1947: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1950: ifeq -> 1967
    //   1953: aload #35
    //   1955: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1958: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1961: invokevirtual m_22115_ : ()D
    //   1964: goto -> 1968
    //   1967: dconst_0
    //   1968: ldc2_w 0.333
    //   1971: dmul
    //   1972: dadd
    //   1973: dstore #12
    //   1975: dload #26
    //   1977: dload #12
    //   1979: ldc2_w 2.0
    //   1982: dadd
    //   1983: dcmpl
    //   1984: iflt -> 2479
    //   1987: aload #7
    //   1989: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1992: ldc 'ignore'
    //   1994: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1997: ifne -> 2035
    //   2000: dload #12
    //   2002: dconst_1
    //   2003: dadd
    //   2004: aload #9
    //   2006: instanceof net/minecraft/world/entity/LivingEntity
    //   2009: ifeq -> 2027
    //   2012: aload #9
    //   2014: checkcast net/minecraft/world/entity/LivingEntity
    //   2017: astore #34
    //   2019: aload #34
    //   2021: invokevirtual m_21230_ : ()I
    //   2024: goto -> 2028
    //   2027: iconst_0
    //   2028: bipush #60
    //   2030: idiv
    //   2031: i2d
    //   2032: dadd
    //   2033: dstore #12
    //   2035: aload #9
    //   2037: instanceof net/minecraft/world/entity/LivingEntity
    //   2040: ifeq -> 2067
    //   2043: aload #9
    //   2045: checkcast net/minecraft/world/entity/LivingEntity
    //   2048: astore #34
    //   2050: aload #34
    //   2052: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   2055: invokevirtual get : ()Ljava/lang/Object;
    //   2058: checkcast net/minecraft/world/effect/MobEffect
    //   2061: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2064: ifne -> 2096
    //   2067: aload #9
    //   2069: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2072: ldc 'attack'
    //   2074: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2077: ifeq -> 2104
    //   2080: aload #9
    //   2082: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2085: ldc_w 'Damage'
    //   2088: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2091: dconst_0
    //   2092: dcmpl
    //   2093: ifle -> 2104
    //   2096: ldc2_w 6.0
    //   2099: dstore #24
    //   2101: goto -> 2109
    //   2104: ldc2_w 3.0
    //   2107: dstore #24
    //   2109: dload #24
    //   2111: dconst_1
    //   2112: dload #12
    //   2114: ldc2_w 0.33
    //   2117: dmul
    //   2118: dadd
    //   2119: dmul
    //   2120: dstore #24
    //   2122: aload #7
    //   2124: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2127: ldc_w 'Damage'
    //   2130: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2133: dload #24
    //   2135: ldc2_w 10.0
    //   2138: dmul
    //   2139: dcmpl
    //   2140: iflt -> 2299
    //   2143: aload #9
    //   2145: instanceof net/minecraft/world/entity/LivingEntity
    //   2148: ifeq -> 2167
    //   2151: aload #9
    //   2153: checkcast net/minecraft/world/entity/LivingEntity
    //   2156: astore #34
    //   2158: aload #34
    //   2160: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2163: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2166: pop
    //   2167: aload #9
    //   2169: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   2172: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   2175: new net/minecraft/resources/ResourceLocation
    //   2178: dup
    //   2179: ldc 'forge:ranged_ammo'
    //   2181: invokespecial <init> : (Ljava/lang/String;)V
    //   2184: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2187: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2190: ifeq -> 2299
    //   2193: aload #9
    //   2195: astore #34
    //   2197: aload #34
    //   2199: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2202: invokevirtual m_5776_ : ()Z
    //   2205: ifne -> 2299
    //   2208: aload #34
    //   2210: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2213: ifnull -> 2299
    //   2216: aload #34
    //   2218: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2221: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2224: new net/minecraft/commands/CommandSourceStack
    //   2227: dup
    //   2228: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2231: aload #34
    //   2233: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2236: aload #34
    //   2238: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2241: aload #34
    //   2243: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2246: instanceof net/minecraft/server/level/ServerLevel
    //   2249: ifeq -> 2263
    //   2252: aload #34
    //   2254: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2257: checkcast net/minecraft/server/level/ServerLevel
    //   2260: goto -> 2264
    //   2263: aconst_null
    //   2264: iconst_4
    //   2265: aload #34
    //   2267: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2270: invokeinterface getString : ()Ljava/lang/String;
    //   2275: aload #34
    //   2277: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2280: aload #34
    //   2282: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2285: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2288: aload #34
    //   2290: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2293: ldc 'kill @s'
    //   2295: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2298: pop
    //   2299: dload #26
    //   2301: dload #12
    //   2303: ldc2_w 2.0
    //   2306: dmul
    //   2307: dcmpl
    //   2308: iflt -> 2479
    //   2311: dload #26
    //   2313: dload #12
    //   2315: ldc2_w 10.0
    //   2318: dadd
    //   2319: dcmpl
    //   2320: iflt -> 2479
    //   2323: aload #9
    //   2325: instanceof net/minecraft/world/entity/LivingEntity
    //   2328: ifeq -> 2347
    //   2331: aload #9
    //   2333: checkcast net/minecraft/world/entity/LivingEntity
    //   2336: astore #34
    //   2338: aload #34
    //   2340: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2343: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2346: pop
    //   2347: aload #9
    //   2349: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   2352: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   2355: new net/minecraft/resources/ResourceLocation
    //   2358: dup
    //   2359: ldc 'forge:ranged_ammo'
    //   2361: invokespecial <init> : (Ljava/lang/String;)V
    //   2364: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2367: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2370: ifeq -> 2479
    //   2373: aload #9
    //   2375: astore #34
    //   2377: aload #34
    //   2379: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2382: invokevirtual m_5776_ : ()Z
    //   2385: ifne -> 2479
    //   2388: aload #34
    //   2390: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2393: ifnull -> 2479
    //   2396: aload #34
    //   2398: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2401: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2404: new net/minecraft/commands/CommandSourceStack
    //   2407: dup
    //   2408: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2411: aload #34
    //   2413: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2416: aload #34
    //   2418: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2421: aload #34
    //   2423: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2426: instanceof net/minecraft/server/level/ServerLevel
    //   2429: ifeq -> 2443
    //   2432: aload #34
    //   2434: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2437: checkcast net/minecraft/server/level/ServerLevel
    //   2440: goto -> 2444
    //   2443: aconst_null
    //   2444: iconst_4
    //   2445: aload #34
    //   2447: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2450: invokeinterface getString : ()Ljava/lang/String;
    //   2455: aload #34
    //   2457: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2460: aload #34
    //   2462: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2465: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2468: aload #34
    //   2470: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2473: ldc 'kill @s'
    //   2475: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2478: pop
    //   2479: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #39	-> 0
    //   #40	-> 10
    //   #41	-> 11
    //   #42	-> 14
    //   #43	-> 17
    //   #44	-> 21
    //   #45	-> 24
    //   #46	-> 27
    //   #47	-> 30
    //   #48	-> 33
    //   #49	-> 36
    //   #50	-> 39
    //   #51	-> 42
    //   #52	-> 45
    //   #53	-> 48
    //   #54	-> 51
    //   #55	-> 56
    //   #56	-> 60
    //   #57	-> 68
    //   #59	-> 69
    //   #60	-> 108
    //   #61	-> 132
    //   #62	-> 146
    //   #63	-> 175
    //   #64	-> 199
    //   #68	-> 210
    //   #69	-> 226
    //   #70	-> 274
    //   #71	-> 298
    //   #72	-> 313
    //   #73	-> 328
    //   #74	-> 339
    //   #75	-> 347
    //   #77	-> 399
    //   #78	-> 403
    //   #79	-> 422
    //   #80	-> 473
    //   #79	-> 501
    //   #86	-> 505
    //   #87	-> 513
    //   #88	-> 526
    //   #89	-> 541
    //   #92	-> 556
    //   #93	-> 588
    //   #94	-> 629
    //   #95	-> 640
    //   #97	-> 655
    //   #98	-> 700
    //   #99	-> 756
    //   #100	-> 812
    //   #101	-> 868
    //   #102	-> 890
    //   #103	-> 912
    //   #104	-> 927
    //   #105	-> 942
    //   #106	-> 949
    //   #107	-> 975
    //   #109	-> 1003
    //   #110	-> 1016
    //   #113	-> 1041
    //   #114	-> 1059
    //   #115	-> 1093
    //   #116	-> 1121
    //   #117	-> 1152
    //   #118	-> 1160
    //   #119	-> 1178
    //   #120	-> 1183
    //   #121	-> 1190
    //   #124	-> 1197
    //   #125	-> 1242
    //   #126	-> 1263
    //   #127	-> 1280
    //   #128	-> 1293
    //   #129	-> 1306
    //   #130	-> 1318
    //   #131	-> 1344
    //   #132	-> 1390
    //   #133	-> 1403
    //   #134	-> 1430
    //   #135	-> 1459
    //   #137	-> 1510
    //   #138	-> 1543
    //   #139	-> 1558
    //   #140	-> 1567
    //   #141	-> 1580
    //   #142	-> 1588
    //   #144	-> 1632
    //   #153	-> 1670
    //   #154	-> 1723
    //   #155	-> 1767
    //   #156	-> 1811
    //   #158	-> 1840
    //   #160	-> 1893
    //   #162	-> 1922
    //   #164	-> 1975
    //   #165	-> 1987
    //   #166	-> 2000
    //   #168	-> 2035
    //   #169	-> 2096
    //   #171	-> 2104
    //   #173	-> 2109
    //   #174	-> 2122
    //   #175	-> 2143
    //   #176	-> 2158
    //   #177	-> 2167
    //   #179	-> 2193
    //   #180	-> 2197
    //   #181	-> 2216
    //   #182	-> 2267
    //   #181	-> 2295
    //   #187	-> 2299
    //   #188	-> 2323
    //   #189	-> 2338
    //   #190	-> 2347
    //   #192	-> 2373
    //   #193	-> 2377
    //   #194	-> 2396
    //   #195	-> 2447
    //   #194	-> 2475
    //   #202	-> 2479
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   241	17	33	_livEnt10	Lnet/minecraft/world/entity/LivingEntity;
    //   281	17	34	_livEnt12	Lnet/minecraft/world/entity/LivingEntity;
    //   313	15	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   403	102	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   541	15	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   715	38	35	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   771	38	35	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   827	38	35	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   927	15	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   964	39	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1016	25	35	_level	Lnet/minecraft/server/level/ServerLevel;
    //   670	371	34	_livEnt27	Lnet/minecraft/world/entity/LivingEntity;
    //   571	470	33	_livEnt22	Lnet/minecraft/world/entity/LivingEntity;
    //   1074	11	33	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   1136	16	33	_plrCldCheck39	Lnet/minecraft/world/entity/player/Player;
    //   1178	19	34	pVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
    //   1333	57	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1445	9	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1527	8	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1558	9	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1580	90	35	_level	Lnet/minecraft/world/level/Level;
    //   1685	25	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1738	26	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1782	26	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1857	28	35	_livingEntity65	Lnet/minecraft/world/entity/LivingEntity;
    //   1826	67	34	_livingEntity64	Lnet/minecraft/world/entity/LivingEntity;
    //   1939	28	35	_livingEntity67	Lnet/minecraft/world/entity/LivingEntity;
    //   1908	67	34	_livingEntity66	Lnet/minecraft/world/entity/LivingEntity;
    //   2019	8	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2050	17	34	_livEnt70	Lnet/minecraft/world/entity/LivingEntity;
    //   2158	9	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2197	102	34	_ent	Lnet/minecraft/world/entity/Entity;
    //   2338	9	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2377	102	34	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	2480	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2480	1	x	D
    //   0	2480	3	y	D
    //   0	2480	5	z	D
    //   0	2480	7	entity	Lnet/minecraft/world/entity/Entity;
    //   0	2480	8	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   14	2466	9	entity_a	Lnet/minecraft/world/entity/Entity;
    //   17	2463	10	entity_b	Lnet/minecraft/world/entity/Entity;
    //   21	2459	11	STR1	Ljava/lang/String;
    //   24	2456	12	strength_lv_iterator	D
    //   27	2453	14	old_skill	D
    //   30	2450	16	old_health	D
    //   33	2447	18	NUM2	D
    //   36	2444	20	NUM3	D
    //   39	2441	22	old_damage	D
    //   42	2438	24	NUM1	D
    //   45	2435	26	strength_lv	D
    //   48	2432	28	T1	D
    //   51	2429	30	T2	D
    //   56	2424	32	equipment_item	Lnet/minecraft/world/item/ItemStack;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EffectConfilmCharactorProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */