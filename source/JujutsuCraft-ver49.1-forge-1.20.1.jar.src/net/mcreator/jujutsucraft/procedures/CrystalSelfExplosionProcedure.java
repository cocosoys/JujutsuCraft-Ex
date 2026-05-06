package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class CrystalSelfExplosionProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: ldc ''
    //   7: astore_2
    //   8: dconst_0
    //   9: dstore_3
    //   10: dconst_0
    //   11: dstore #5
    //   13: dconst_0
    //   14: dstore #7
    //   16: dconst_0
    //   17: dstore #9
    //   19: dconst_0
    //   20: dstore #11
    //   22: dconst_0
    //   23: dstore #13
    //   25: dconst_0
    //   26: dstore #15
    //   28: dconst_0
    //   29: dstore #17
    //   31: dconst_0
    //   32: dstore #19
    //   34: dconst_0
    //   35: dstore #21
    //   37: dconst_0
    //   38: dstore #23
    //   40: dconst_0
    //   41: dstore #25
    //   43: dconst_0
    //   44: dstore #27
    //   46: dconst_0
    //   47: dstore #29
    //   49: dconst_0
    //   50: dstore #31
    //   52: dconst_0
    //   53: dstore #33
    //   55: dconst_0
    //   56: dstore #35
    //   58: dconst_0
    //   59: dstore #37
    //   61: aload_1
    //   62: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   65: ldc 'cnt1'
    //   67: aload_1
    //   68: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   71: ldc 'cnt1'
    //   73: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   76: dconst_1
    //   77: dadd
    //   78: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   81: aload_1
    //   82: instanceof net/minecraft/world/entity/LivingEntity
    //   85: ifeq -> 126
    //   88: aload_1
    //   89: checkcast net/minecraft/world/entity/LivingEntity
    //   92: astore #39
    //   94: aload #39
    //   96: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   99: invokevirtual m_5776_ : ()Z
    //   102: ifne -> 126
    //   105: aload #39
    //   107: new net/minecraft/world/effect/MobEffectInstance
    //   110: dup
    //   111: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   114: iconst_2
    //   115: bipush #9
    //   117: iconst_0
    //   118: iconst_0
    //   119: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   122: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   125: pop
    //   126: aload_1
    //   127: instanceof net/minecraft/world/entity/LivingEntity
    //   130: ifeq -> 176
    //   133: aload_1
    //   134: checkcast net/minecraft/world/entity/LivingEntity
    //   137: astore #39
    //   139: aload #39
    //   141: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   144: invokevirtual m_5776_ : ()Z
    //   147: ifne -> 176
    //   150: aload #39
    //   152: new net/minecraft/world/effect/MobEffectInstance
    //   155: dup
    //   156: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ATTACKING : Lnet/minecraftforge/registries/RegistryObject;
    //   159: invokevirtual get : ()Ljava/lang/Object;
    //   162: checkcast net/minecraft/world/effect/MobEffect
    //   165: iconst_5
    //   166: iconst_0
    //   167: iconst_0
    //   168: iconst_0
    //   169: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   172: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   175: pop
    //   176: aload_1
    //   177: invokevirtual m_20185_ : ()D
    //   180: dstore #13
    //   182: aload_1
    //   183: invokevirtual m_20186_ : ()D
    //   186: aload_1
    //   187: invokevirtual m_20206_ : ()F
    //   190: f2d
    //   191: ldc2_w 0.5
    //   194: dmul
    //   195: dadd
    //   196: dstore #31
    //   198: aload_1
    //   199: invokevirtual m_20189_ : ()D
    //   202: dstore #15
    //   204: aload_1
    //   205: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   208: dstore #33
    //   210: aload_1
    //   211: instanceof net/minecraft/world/entity/Mob
    //   214: ifeq -> 231
    //   217: aload_1
    //   218: checkcast net/minecraft/world/entity/Mob
    //   221: astore #39
    //   223: aload #39
    //   225: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   228: goto -> 232
    //   231: aconst_null
    //   232: instanceof net/minecraft/world/entity/LivingEntity
    //   235: ifeq -> 276
    //   238: aload_1
    //   239: instanceof net/minecraft/world/entity/Mob
    //   242: ifeq -> 259
    //   245: aload_1
    //   246: checkcast net/minecraft/world/entity/Mob
    //   249: astore #40
    //   251: aload #40
    //   253: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   256: goto -> 260
    //   259: aconst_null
    //   260: invokevirtual m_6084_ : ()Z
    //   263: ifeq -> 276
    //   266: aload_1
    //   267: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   270: ldc 'PRESS_Z'
    //   272: iconst_1
    //   273: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   276: aload_1
    //   277: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   280: ldc 'cnt1'
    //   282: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   285: ldc2_w 20.0
    //   288: dcmpg
    //   289: ifgt -> 828
    //   292: aload_1
    //   293: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   296: ldc 'cnt1'
    //   298: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   301: dconst_1
    //   302: dcmpg
    //   303: ifgt -> 417
    //   306: aload_0
    //   307: instanceof net/minecraft/world/level/Level
    //   310: ifeq -> 417
    //   313: aload_0
    //   314: checkcast net/minecraft/world/level/Level
    //   317: astore #39
    //   319: aload #39
    //   321: invokevirtual m_5776_ : ()Z
    //   324: ifne -> 375
    //   327: aload #39
    //   329: aconst_null
    //   330: dload #13
    //   332: dload #31
    //   334: dload #15
    //   336: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   339: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   342: new net/minecraft/resources/ResourceLocation
    //   345: dup
    //   346: ldc 'block.fire.extinguish'
    //   348: invokespecial <init> : (Ljava/lang/String;)V
    //   351: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   356: checkcast net/minecraft/sounds/SoundEvent
    //   359: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   362: dconst_1
    //   363: dload #33
    //   365: dmul
    //   366: d2f
    //   367: ldc 0.5
    //   369: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   372: goto -> 417
    //   375: aload #39
    //   377: dload #13
    //   379: dload #31
    //   381: dload #15
    //   383: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   386: new net/minecraft/resources/ResourceLocation
    //   389: dup
    //   390: ldc 'block.fire.extinguish'
    //   392: invokespecial <init> : (Ljava/lang/String;)V
    //   395: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   400: checkcast net/minecraft/sounds/SoundEvent
    //   403: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   406: dconst_1
    //   407: dload #33
    //   409: dmul
    //   410: d2f
    //   411: ldc 0.5
    //   413: iconst_0
    //   414: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   417: aload_1
    //   418: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   421: ldc 'Damage'
    //   423: ldc2_w 6.0
    //   426: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   429: aload_1
    //   430: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   433: aload_1
    //   434: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   437: ldc 'PRESS_Z'
    //   439: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   442: ifeq -> 566
    //   445: ldc2_w 20.0
    //   448: aload_1
    //   449: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   452: ldc 'cnt1'
    //   454: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   457: dsub
    //   458: ldc2_w 0.25
    //   461: dmul
    //   462: invokestatic round : (D)J
    //   465: l2d
    //   466: dstore #37
    //   468: ldc 'jujutsu.message.long_press'
    //   470: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   473: invokevirtual getString : ()Ljava/lang/String;
    //   476: astore_2
    //   477: iconst_0
    //   478: istore #39
    //   480: iload #39
    //   482: dload #37
    //   484: d2i
    //   485: if_icmpge -> 529
    //   488: aload_2
    //   489: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   494: astore_2
    //   495: aload_1
    //   496: invokevirtual m_20185_ : ()D
    //   499: dstore #13
    //   501: aload_1
    //   502: invokevirtual m_20186_ : ()D
    //   505: aload_1
    //   506: invokevirtual m_20206_ : ()F
    //   509: f2d
    //   510: ldc2_w 0.5
    //   513: dmul
    //   514: dadd
    //   515: dstore #31
    //   517: aload_1
    //   518: invokevirtual m_20189_ : ()D
    //   521: dstore #15
    //   523: iinc #39, 1
    //   526: goto -> 480
    //   529: aload_1
    //   530: instanceof net/minecraft/world/entity/player/Player
    //   533: ifeq -> 563
    //   536: aload_1
    //   537: checkcast net/minecraft/world/entity/player/Player
    //   540: astore #39
    //   542: aload #39
    //   544: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   547: invokevirtual m_5776_ : ()Z
    //   550: ifne -> 563
    //   553: aload #39
    //   555: aload_2
    //   556: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   559: iconst_1
    //   560: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   563: goto -> 696
    //   566: aload_1
    //   567: instanceof net/minecraft/world/entity/player/Player
    //   570: ifeq -> 601
    //   573: aload_1
    //   574: checkcast net/minecraft/world/entity/player/Player
    //   577: astore #39
    //   579: aload #39
    //   581: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   584: invokevirtual m_5776_ : ()Z
    //   587: ifne -> 601
    //   590: aload #39
    //   592: ldc ''
    //   594: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   597: iconst_1
    //   598: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   601: aload_1
    //   602: instanceof net/minecraft/world/entity/LivingEntity
    //   605: ifeq -> 629
    //   608: aload_1
    //   609: checkcast net/minecraft/world/entity/LivingEntity
    //   612: astore #39
    //   614: aload #39
    //   616: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   619: invokevirtual get : ()Ljava/lang/Object;
    //   622: checkcast net/minecraft/world/effect/MobEffect
    //   625: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   628: pop
    //   629: aload_1
    //   630: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   633: aconst_null
    //   634: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   637: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   640: dup
    //   641: invokespecial <init> : ()V
    //   644: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   647: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   650: getfield PlayerCursePowerChange : D
    //   653: aload_1
    //   654: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   657: ldc_w 'used_technique_cost'
    //   660: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   663: dadd
    //   664: dstore #39
    //   666: aload_1
    //   667: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   670: aconst_null
    //   671: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   674: dload #39
    //   676: aload_1
    //   677: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   682: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   685: aload_1
    //   686: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   689: ldc_w 'skill'
    //   692: dconst_0
    //   693: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   696: ldc_w 3.0
    //   699: aload_1
    //   700: invokevirtual m_20205_ : ()F
    //   703: fadd
    //   704: f2d
    //   705: dstore #7
    //   707: iconst_0
    //   708: istore #39
    //   710: iload #39
    //   712: ldc2_w 8.0
    //   715: dload #33
    //   717: dmul
    //   718: d2i
    //   719: if_icmpge -> 825
    //   722: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   725: dconst_0
    //   726: ldc2_w 360.0
    //   729: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   732: invokestatic toRadians : (D)D
    //   735: dstore #21
    //   737: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   740: dconst_0
    //   741: ldc2_w 360.0
    //   744: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   747: invokestatic toRadians : (D)D
    //   750: dstore #35
    //   752: aload_0
    //   753: dconst_0
    //   754: dconst_1
    //   755: dconst_0
    //   756: dload #7
    //   758: dload #13
    //   760: dload #21
    //   762: invokestatic cos : (D)D
    //   765: dload #35
    //   767: invokestatic cos : (D)D
    //   770: dmul
    //   771: dload #7
    //   773: dmul
    //   774: dadd
    //   775: dload #13
    //   777: dload #31
    //   779: dload #35
    //   781: invokestatic sin : (D)D
    //   784: ldc2_w -1.0
    //   787: dmul
    //   788: dload #7
    //   790: dmul
    //   791: dadd
    //   792: dload #31
    //   794: dload #15
    //   796: dload #21
    //   798: invokestatic sin : (D)D
    //   801: dload #35
    //   803: invokestatic cos : (D)D
    //   806: dmul
    //   807: dload #7
    //   809: dmul
    //   810: dadd
    //   811: dload #15
    //   813: ldc_w 'minecraft:crit'
    //   816: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   819: iinc #39, 1
    //   822: goto -> 710
    //   825: goto -> 2272
    //   828: aload_1
    //   829: new net/minecraft/world/phys/Vec3
    //   832: dup
    //   833: dconst_0
    //   834: dconst_0
    //   835: dconst_0
    //   836: invokespecial <init> : (DDD)V
    //   839: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   842: dconst_1
    //   843: aload_1
    //   844: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   847: ldc_w 'cnt6'
    //   850: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   853: ldc2_w 0.1
    //   856: dmul
    //   857: dadd
    //   858: dstore_3
    //   859: dconst_1
    //   860: aload_1
    //   861: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   864: dadd
    //   865: dload_3
    //   866: dmul
    //   867: dstore #33
    //   869: ldc2_w 40.0
    //   872: dstore #11
    //   874: aload_1
    //   875: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   878: ldc 'cnt1'
    //   880: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   883: ldc2_w 35.0
    //   886: dcmpg
    //   887: ifgt -> 2245
    //   890: aload_1
    //   891: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   894: ldc 'cnt1'
    //   896: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   899: ldc2_w 21.0
    //   902: dcmpg
    //   903: ifgt -> 1671
    //   906: aload_1
    //   907: instanceof net/minecraft/world/entity/player/Player
    //   910: ifeq -> 941
    //   913: aload_1
    //   914: checkcast net/minecraft/world/entity/player/Player
    //   917: astore #39
    //   919: aload #39
    //   921: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   924: invokevirtual m_5776_ : ()Z
    //   927: ifne -> 941
    //   930: aload #39
    //   932: ldc ''
    //   934: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   937: iconst_1
    //   938: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   941: aload_0
    //   942: instanceof net/minecraft/world/level/Level
    //   945: ifeq -> 1058
    //   948: aload_0
    //   949: checkcast net/minecraft/world/level/Level
    //   952: astore #39
    //   954: aload #39
    //   956: invokevirtual m_5776_ : ()Z
    //   959: ifne -> 1013
    //   962: aload #39
    //   964: aconst_null
    //   965: dload #13
    //   967: dload #31
    //   969: dload #15
    //   971: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   974: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   977: new net/minecraft/resources/ResourceLocation
    //   980: dup
    //   981: ldc_w 'block.end_gateway.spawn'
    //   984: invokespecial <init> : (Ljava/lang/String;)V
    //   987: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   992: checkcast net/minecraft/sounds/SoundEvent
    //   995: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   998: ldc2_w 2.0
    //   1001: dload_3
    //   1002: dmul
    //   1003: d2f
    //   1004: ldc_w 0.8
    //   1007: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1010: goto -> 1058
    //   1013: aload #39
    //   1015: dload #13
    //   1017: dload #31
    //   1019: dload #15
    //   1021: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1024: new net/minecraft/resources/ResourceLocation
    //   1027: dup
    //   1028: ldc_w 'block.end_gateway.spawn'
    //   1031: invokespecial <init> : (Ljava/lang/String;)V
    //   1034: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1039: checkcast net/minecraft/sounds/SoundEvent
    //   1042: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1045: ldc2_w 2.0
    //   1048: dload_3
    //   1049: dmul
    //   1050: d2f
    //   1051: ldc_w 0.8
    //   1054: iconst_0
    //   1055: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1058: aload_0
    //   1059: instanceof net/minecraft/world/level/Level
    //   1062: ifeq -> 1175
    //   1065: aload_0
    //   1066: checkcast net/minecraft/world/level/Level
    //   1069: astore #39
    //   1071: aload #39
    //   1073: invokevirtual m_5776_ : ()Z
    //   1076: ifne -> 1130
    //   1079: aload #39
    //   1081: aconst_null
    //   1082: dload #13
    //   1084: dload #31
    //   1086: dload #15
    //   1088: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1091: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1094: new net/minecraft/resources/ResourceLocation
    //   1097: dup
    //   1098: ldc_w 'jujutsucraft:flame_explode'
    //   1101: invokespecial <init> : (Ljava/lang/String;)V
    //   1104: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1109: checkcast net/minecraft/sounds/SoundEvent
    //   1112: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1115: ldc2_w 2.0
    //   1118: dload_3
    //   1119: dmul
    //   1120: d2f
    //   1121: ldc_w 0.8
    //   1124: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1127: goto -> 1175
    //   1130: aload #39
    //   1132: dload #13
    //   1134: dload #31
    //   1136: dload #15
    //   1138: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1141: new net/minecraft/resources/ResourceLocation
    //   1144: dup
    //   1145: ldc_w 'jujutsucraft:flame_explode'
    //   1148: invokespecial <init> : (Ljava/lang/String;)V
    //   1151: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1156: checkcast net/minecraft/sounds/SoundEvent
    //   1159: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1162: ldc2_w 2.0
    //   1165: dload_3
    //   1166: dmul
    //   1167: d2f
    //   1168: ldc_w 0.8
    //   1171: iconst_0
    //   1172: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1175: aload_0
    //   1176: instanceof net/minecraft/server/level/ServerLevel
    //   1179: ifeq -> 1524
    //   1182: aload_0
    //   1183: checkcast net/minecraft/server/level/ServerLevel
    //   1186: astore #39
    //   1188: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_IMPACT_WAVE : Lnet/minecraftforge/registries/RegistryObject;
    //   1191: invokevirtual get : ()Ljava/lang/Object;
    //   1194: checkcast net/minecraft/world/entity/EntityType
    //   1197: aload #39
    //   1199: aconst_null
    //   1200: aconst_null
    //   1201: dload #13
    //   1203: dload #31
    //   1205: dload #15
    //   1207: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1210: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1213: iconst_0
    //   1214: iconst_0
    //   1215: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1218: astore #40
    //   1220: aload #40
    //   1222: ifnull -> 1524
    //   1225: aload #40
    //   1227: aload_0
    //   1228: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1233: invokeinterface m_188501_ : ()F
    //   1238: ldc_w 360.0
    //   1241: fmul
    //   1242: invokevirtual m_146922_ : (F)V
    //   1245: aload_1
    //   1246: aload #40
    //   1248: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1251: aload #40
    //   1253: astore #41
    //   1255: aload #41
    //   1257: aload_1
    //   1258: invokevirtual m_146908_ : ()F
    //   1261: invokevirtual m_146922_ : (F)V
    //   1264: aload #41
    //   1266: aload_1
    //   1267: invokevirtual m_146909_ : ()F
    //   1270: invokevirtual m_146926_ : (F)V
    //   1273: aload #41
    //   1275: aload #41
    //   1277: invokevirtual m_146908_ : ()F
    //   1280: invokevirtual m_5618_ : (F)V
    //   1283: aload #41
    //   1285: aload #41
    //   1287: invokevirtual m_146908_ : ()F
    //   1290: invokevirtual m_5616_ : (F)V
    //   1293: aload #41
    //   1295: aload #41
    //   1297: invokevirtual m_146908_ : ()F
    //   1300: putfield f_19859_ : F
    //   1303: aload #41
    //   1305: aload #41
    //   1307: invokevirtual m_146909_ : ()F
    //   1310: putfield f_19860_ : F
    //   1313: aload #41
    //   1315: instanceof net/minecraft/world/entity/LivingEntity
    //   1318: ifeq -> 1348
    //   1321: aload #41
    //   1323: checkcast net/minecraft/world/entity/LivingEntity
    //   1326: astore #42
    //   1328: aload #42
    //   1330: aload #42
    //   1332: invokevirtual m_146908_ : ()F
    //   1335: putfield f_20884_ : F
    //   1338: aload #42
    //   1340: aload #42
    //   1342: invokevirtual m_146908_ : ()F
    //   1345: putfield f_20886_ : F
    //   1348: aload #40
    //   1350: instanceof net/minecraft/world/entity/LivingEntity
    //   1353: ifeq -> 1390
    //   1356: aload #40
    //   1358: checkcast net/minecraft/world/entity/LivingEntity
    //   1361: astore #41
    //   1363: aload #41
    //   1365: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1368: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1371: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1374: ifeq -> 1390
    //   1377: aload #41
    //   1379: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1382: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1385: dload #11
    //   1387: invokevirtual m_22100_ : (D)V
    //   1390: aload #40
    //   1392: instanceof net/minecraft/world/entity/LivingEntity
    //   1395: ifeq -> 1413
    //   1398: aload #40
    //   1400: checkcast net/minecraft/world/entity/LivingEntity
    //   1403: astore #41
    //   1405: aload #41
    //   1407: dload #11
    //   1409: d2f
    //   1410: invokevirtual m_21153_ : (F)V
    //   1413: aload #40
    //   1415: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1418: ldc_w 'cnt6'
    //   1421: ldc2_w 10.0
    //   1424: aload_1
    //   1425: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1428: ldc_w 'cnt6'
    //   1431: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1434: dadd
    //   1435: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1438: aload #40
    //   1440: instanceof net/minecraft/world/entity/LivingEntity
    //   1443: ifeq -> 1493
    //   1446: aload #40
    //   1448: checkcast net/minecraft/world/entity/LivingEntity
    //   1451: astore #41
    //   1453: aload #41
    //   1455: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1458: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1461: invokevirtual get : ()Ljava/lang/Object;
    //   1464: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1467: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1470: ifeq -> 1493
    //   1473: aload #41
    //   1475: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1478: invokevirtual get : ()Ljava/lang/Object;
    //   1481: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1484: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1487: ldc2_w 0.1
    //   1490: invokevirtual m_22100_ : (D)V
    //   1493: aload #40
    //   1495: instanceof net/mcreator/jujutsucraft/entity/EntityImpactWaveEntity
    //   1498: ifeq -> 1516
    //   1501: aload #40
    //   1503: checkcast net/mcreator/jujutsucraft/entity/EntityImpactWaveEntity
    //   1506: astore #41
    //   1508: aload #41
    //   1510: ldc_w 'flame_tiger'
    //   1513: invokevirtual setTexture : (Ljava/lang/String;)V
    //   1516: aload #39
    //   1518: aload #40
    //   1520: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1523: pop
    //   1524: aload_1
    //   1525: new net/minecraft/world/damagesource/DamageSource
    //   1528: dup
    //   1529: aload_0
    //   1530: invokeinterface m_9598_ : ()Lnet/minecraft/core/RegistryAccess;
    //   1535: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   1538: invokeinterface m_175515_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry;
    //   1543: getstatic net/minecraft/world/damagesource/DamageTypes.f_268433_ : Lnet/minecraft/resources/ResourceKey;
    //   1546: invokeinterface m_246971_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;
    //   1551: invokespecial <init> : (Lnet/minecraft/core/Holder;)V
    //   1554: aload_1
    //   1555: instanceof net/minecraft/world/entity/LivingEntity
    //   1558: ifeq -> 1575
    //   1561: aload_1
    //   1562: checkcast net/minecraft/world/entity/LivingEntity
    //   1565: astore #41
    //   1567: aload #41
    //   1569: invokevirtual m_21223_ : ()F
    //   1572: goto -> 1578
    //   1575: ldc_w -1.0
    //   1578: f2d
    //   1579: ldc2_w 0.99
    //   1582: dmul
    //   1583: aload_1
    //   1584: instanceof net/minecraft/world/entity/LivingEntity
    //   1587: ifeq -> 1664
    //   1590: aload_1
    //   1591: checkcast net/minecraft/world/entity/LivingEntity
    //   1594: astore #40
    //   1596: aload #40
    //   1598: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1601: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1604: ifeq -> 1664
    //   1607: ldc2_w 5.0
    //   1610: iconst_5
    //   1611: iconst_1
    //   1612: aload_1
    //   1613: instanceof net/minecraft/world/entity/LivingEntity
    //   1616: ifeq -> 1650
    //   1619: aload_1
    //   1620: checkcast net/minecraft/world/entity/LivingEntity
    //   1623: astore #39
    //   1625: aload #39
    //   1627: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1630: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1633: ifeq -> 1650
    //   1636: aload #39
    //   1638: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1641: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1644: invokevirtual m_19564_ : ()I
    //   1647: goto -> 1651
    //   1650: iconst_0
    //   1651: iadd
    //   1652: isub
    //   1653: i2d
    //   1654: ldc2_w 0.1
    //   1657: invokestatic max : (DD)D
    //   1660: ddiv
    //   1661: goto -> 1665
    //   1664: dconst_1
    //   1665: dmul
    //   1666: d2f
    //   1667: invokevirtual m_6469_ : (Lnet/minecraft/world/damagesource/DamageSource;F)Z
    //   1670: pop
    //   1671: aload_1
    //   1672: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1675: ldc 'cnt1'
    //   1677: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1680: ldc2_w 4.0
    //   1683: drem
    //   1684: dconst_1
    //   1685: dcmpl
    //   1686: ifne -> 1798
    //   1689: aload_1
    //   1690: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1693: ldc_w 'BlockDamage'
    //   1696: ldc2_w 6.0
    //   1699: dload_3
    //   1700: dmul
    //   1701: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1704: aload_1
    //   1705: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1708: ldc_w 'BlockRange'
    //   1711: ldc2_w 12.0
    //   1714: dload #33
    //   1716: dmul
    //   1717: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1720: aload_1
    //   1721: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1724: ldc_w 'noParticle'
    //   1727: iconst_1
    //   1728: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1731: aload_0
    //   1732: dload #13
    //   1734: dload #31
    //   1736: dload #15
    //   1738: aload_1
    //   1739: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1742: aload_1
    //   1743: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1746: ldc 'Damage'
    //   1748: ldc2_w 50.0
    //   1751: dload_3
    //   1752: dmul
    //   1753: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1756: aload_1
    //   1757: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1760: ldc_w 'knockback'
    //   1763: ldc2_w 0.5
    //   1766: dload_3
    //   1767: dmul
    //   1768: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1771: aload_1
    //   1772: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1775: ldc_w 'Range'
    //   1778: ldc2_w 24.0
    //   1781: dload #33
    //   1783: dmul
    //   1784: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1787: aload_0
    //   1788: dload #13
    //   1790: dload #31
    //   1792: dload #15
    //   1794: aload_1
    //   1795: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1798: ldc2_w 2.0
    //   1801: aload_1
    //   1802: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1805: ldc_w 'cnt6'
    //   1808: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1811: ldc2_w 0.1
    //   1814: dmul
    //   1815: dadd
    //   1816: dstore_3
    //   1817: aload_0
    //   1818: instanceof net/minecraft/server/level/ServerLevel
    //   1821: ifeq -> 1924
    //   1824: aload_0
    //   1825: checkcast net/minecraft/server/level/ServerLevel
    //   1828: astore #39
    //   1830: aload #39
    //   1832: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1835: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1838: new net/minecraft/commands/CommandSourceStack
    //   1841: dup
    //   1842: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1845: new net/minecraft/world/phys/Vec3
    //   1848: dup
    //   1849: dload #13
    //   1851: dload #31
    //   1853: dload #15
    //   1855: invokespecial <init> : (DDD)V
    //   1858: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   1861: aload #39
    //   1863: iconst_4
    //   1864: ldc ''
    //   1866: ldc ''
    //   1868: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1871: aload #39
    //   1873: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1876: aconst_null
    //   1877: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1880: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   1883: dload #33
    //   1885: ldc2_w 2.0
    //   1888: dmul
    //   1889: dload #33
    //   1891: ldc2_w 2.0
    //   1894: dmul
    //   1895: dload #33
    //   1897: ldc2_w 2.0
    //   1900: dmul
    //   1901: dconst_1
    //   1902: dload_3
    //   1903: dmul
    //   1904: ldc2_w 10.0
    //   1907: dload_3
    //   1908: dmul
    //   1909: dload #33
    //   1911: dmul
    //   1912: invokestatic round : (D)J
    //   1915: <illegal opcode> makeConcatWithConstants : (DDDDJ)Ljava/lang/String;
    //   1920: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1923: pop
    //   1924: aload_0
    //   1925: instanceof net/minecraft/server/level/ServerLevel
    //   1928: ifeq -> 2031
    //   1931: aload_0
    //   1932: checkcast net/minecraft/server/level/ServerLevel
    //   1935: astore #39
    //   1937: aload #39
    //   1939: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1942: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1945: new net/minecraft/commands/CommandSourceStack
    //   1948: dup
    //   1949: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1952: new net/minecraft/world/phys/Vec3
    //   1955: dup
    //   1956: dload #13
    //   1958: dload #31
    //   1960: dload #15
    //   1962: invokespecial <init> : (DDD)V
    //   1965: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   1968: aload #39
    //   1970: iconst_4
    //   1971: ldc ''
    //   1973: ldc ''
    //   1975: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1978: aload #39
    //   1980: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1983: aconst_null
    //   1984: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1987: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   1990: dload #33
    //   1992: ldc2_w 0.1
    //   1995: dmul
    //   1996: dload #33
    //   1998: ldc2_w 0.1
    //   2001: dmul
    //   2002: dload #33
    //   2004: ldc2_w 0.1
    //   2007: dmul
    //   2008: dconst_1
    //   2009: dload_3
    //   2010: dmul
    //   2011: ldc2_w 4.0
    //   2014: dload_3
    //   2015: dmul
    //   2016: dload #33
    //   2018: dmul
    //   2019: invokestatic round : (D)J
    //   2022: <illegal opcode> makeConcatWithConstants : (DDDDJ)Ljava/lang/String;
    //   2027: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2030: pop
    //   2031: aload_0
    //   2032: instanceof net/minecraft/server/level/ServerLevel
    //   2035: ifeq -> 2138
    //   2038: aload_0
    //   2039: checkcast net/minecraft/server/level/ServerLevel
    //   2042: astore #39
    //   2044: aload #39
    //   2046: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2049: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2052: new net/minecraft/commands/CommandSourceStack
    //   2055: dup
    //   2056: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2059: new net/minecraft/world/phys/Vec3
    //   2062: dup
    //   2063: dload #13
    //   2065: dload #31
    //   2067: dload #15
    //   2069: invokespecial <init> : (DDD)V
    //   2072: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   2075: aload #39
    //   2077: iconst_4
    //   2078: ldc ''
    //   2080: ldc ''
    //   2082: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2085: aload #39
    //   2087: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2090: aconst_null
    //   2091: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2094: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   2097: dload #33
    //   2099: ldc2_w 0.1
    //   2102: dmul
    //   2103: dload #33
    //   2105: ldc2_w 0.1
    //   2108: dmul
    //   2109: dload #33
    //   2111: ldc2_w 0.1
    //   2114: dmul
    //   2115: dconst_1
    //   2116: dload_3
    //   2117: dmul
    //   2118: ldc2_w 10.0
    //   2121: dload_3
    //   2122: dmul
    //   2123: dload #33
    //   2125: dmul
    //   2126: invokestatic round : (D)J
    //   2129: <illegal opcode> makeConcatWithConstants : (DDDDJ)Ljava/lang/String;
    //   2134: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2137: pop
    //   2138: aload_0
    //   2139: instanceof net/minecraft/server/level/ServerLevel
    //   2142: ifeq -> 2245
    //   2145: aload_0
    //   2146: checkcast net/minecraft/server/level/ServerLevel
    //   2149: astore #39
    //   2151: aload #39
    //   2153: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2156: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2159: new net/minecraft/commands/CommandSourceStack
    //   2162: dup
    //   2163: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2166: new net/minecraft/world/phys/Vec3
    //   2169: dup
    //   2170: dload #13
    //   2172: dload #31
    //   2174: dload #15
    //   2176: invokespecial <init> : (DDD)V
    //   2179: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   2182: aload #39
    //   2184: iconst_4
    //   2185: ldc ''
    //   2187: ldc ''
    //   2189: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2192: aload #39
    //   2194: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2197: aconst_null
    //   2198: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2201: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   2204: dload #33
    //   2206: ldc2_w 0.1
    //   2209: dmul
    //   2210: dload #33
    //   2212: ldc2_w 0.1
    //   2215: dmul
    //   2216: dload #33
    //   2218: ldc2_w 0.1
    //   2221: dmul
    //   2222: dconst_1
    //   2223: dload_3
    //   2224: dmul
    //   2225: ldc2_w 10.0
    //   2228: dload_3
    //   2229: dmul
    //   2230: dload #33
    //   2232: dmul
    //   2233: invokestatic round : (D)J
    //   2236: <illegal opcode> makeConcatWithConstants : (DDDDJ)Ljava/lang/String;
    //   2241: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2244: pop
    //   2245: aload_1
    //   2246: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2249: ldc 'cnt1'
    //   2251: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2254: ldc2_w 45.0
    //   2257: dcmpl
    //   2258: iflt -> 2272
    //   2261: aload_1
    //   2262: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2265: ldc_w 'skill'
    //   2268: dconst_0
    //   2269: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2272: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #38	-> 0
    //   #39	-> 4
    //   #40	-> 5
    //   #41	-> 8
    //   #42	-> 10
    //   #43	-> 13
    //   #44	-> 16
    //   #45	-> 19
    //   #46	-> 22
    //   #47	-> 25
    //   #48	-> 28
    //   #49	-> 31
    //   #50	-> 34
    //   #51	-> 37
    //   #52	-> 40
    //   #53	-> 43
    //   #54	-> 46
    //   #55	-> 49
    //   #56	-> 52
    //   #57	-> 55
    //   #58	-> 58
    //   #59	-> 61
    //   #60	-> 81
    //   #61	-> 105
    //   #62	-> 126
    //   #63	-> 150
    //   #64	-> 176
    //   #65	-> 182
    //   #66	-> 198
    //   #67	-> 204
    //   #68	-> 210
    //   #69	-> 238
    //   #70	-> 266
    //   #73	-> 276
    //   #74	-> 292
    //   #75	-> 306
    //   #76	-> 319
    //   #77	-> 327
    //   #79	-> 375
    //   #83	-> 417
    //   #84	-> 429
    //   #85	-> 433
    //   #86	-> 445
    //   #87	-> 468
    //   #88	-> 477
    //   #89	-> 488
    //   #90	-> 495
    //   #91	-> 501
    //   #92	-> 517
    //   #88	-> 523
    //   #94	-> 529
    //   #95	-> 553
    //   #97	-> 566
    //   #98	-> 590
    //   #99	-> 601
    //   #100	-> 614
    //   #102	-> 629
    //   #103	-> 654
    //   #104	-> 666
    //   #109	-> 685
    //   #111	-> 696
    //   #112	-> 707
    //   #113	-> 722
    //   #114	-> 737
    //   #115	-> 752
    //   #112	-> 819
    //   #119	-> 828
    //   #120	-> 842
    //   #121	-> 859
    //   #122	-> 869
    //   #123	-> 874
    //   #124	-> 890
    //   #125	-> 906
    //   #126	-> 930
    //   #127	-> 941
    //   #128	-> 954
    //   #129	-> 962
    //   #131	-> 1013
    //   #134	-> 1058
    //   #135	-> 1071
    //   #136	-> 1079
    //   #138	-> 1130
    //   #141	-> 1175
    //   #142	-> 1188
    //   #143	-> 1220
    //   #144	-> 1225
    //   #145	-> 1245
    //   #147	-> 1251
    //   #148	-> 1255
    //   #149	-> 1264
    //   #150	-> 1273
    //   #151	-> 1283
    //   #152	-> 1293
    //   #153	-> 1303
    //   #154	-> 1313
    //   #155	-> 1328
    //   #156	-> 1338
    //   #159	-> 1348
    //   #160	-> 1377
    //   #161	-> 1390
    //   #162	-> 1405
    //   #163	-> 1413
    //   #164	-> 1438
    //   #165	-> 1473
    //   #166	-> 1493
    //   #167	-> 1508
    //   #168	-> 1516
    //   #171	-> 1524
    //   #172	-> 1554
    //   #173	-> 1583
    //   #174	-> 1607
    //   #175	-> 1664
    //   #171	-> 1667
    //   #177	-> 1671
    //   #178	-> 1689
    //   #179	-> 1704
    //   #180	-> 1720
    //   #181	-> 1731
    //   #182	-> 1742
    //   #183	-> 1756
    //   #184	-> 1771
    //   #185	-> 1787
    //   #187	-> 1798
    //   #188	-> 1817
    //   #189	-> 1830
    //   #190	-> 1912
    //   #189	-> 1920
    //   #191	-> 1924
    //   #192	-> 1937
    //   #193	-> 2019
    //   #192	-> 2027
    //   #194	-> 2031
    //   #195	-> 2044
    //   #196	-> 2126
    //   #195	-> 2134
    //   #197	-> 2138
    //   #198	-> 2151
    //   #199	-> 2233
    //   #198	-> 2241
    //   #201	-> 2245
    //   #202	-> 2261
    //   #205	-> 2272
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   94	32	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   139	37	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   223	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   251	8	40	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   319	98	39	_level	Lnet/minecraft/world/level/Level;
    //   480	49	39	index0	I
    //   542	21	39	_player	Lnet/minecraft/world/entity/player/Player;
    //   579	22	39	_player	Lnet/minecraft/world/entity/player/Player;
    //   614	15	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   666	19	39	_setval	D
    //   710	115	39	index1	I
    //   919	22	39	_player	Lnet/minecraft/world/entity/player/Player;
    //   954	104	39	_level	Lnet/minecraft/world/level/Level;
    //   1071	104	39	_level	Lnet/minecraft/world/level/Level;
    //   1328	20	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1255	93	41	_ent	Lnet/minecraft/world/entity/Entity;
    //   1363	27	41	_livingEntity45	Lnet/minecraft/world/entity/LivingEntity;
    //   1405	8	41	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1453	40	41	_livingEntity52	Lnet/minecraft/world/entity/LivingEntity;
    //   1508	8	41	animatable	Lnet/mcreator/jujutsucraft/entity/EntityImpactWaveEntity;
    //   1220	304	40	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1188	336	39	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1567	8	41	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1625	25	39	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1596	68	40	_livEnt57	Lnet/minecraft/world/entity/LivingEntity;
    //   1830	94	39	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1937	94	39	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2044	94	39	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2151	94	39	_level	Lnet/minecraft/server/level/ServerLevel;
    //   0	2273	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2273	1	entity	Lnet/minecraft/world/entity/Entity;
    //   8	2265	2	STR1	Ljava/lang/String;
    //   10	2263	3	cnt6	D
    //   13	2260	5	x_target	D
    //   16	2257	7	distance	D
    //   19	2254	9	picth	D
    //   22	2251	11	HP	D
    //   25	2248	13	x_pos	D
    //   28	2245	15	z_pos	D
    //   31	2242	17	y_target	D
    //   34	2239	19	z_target	D
    //   37	2236	21	yaw	D
    //   40	2233	23	speed	D
    //   43	2230	25	y_power	D
    //   46	2227	27	z_power	D
    //   49	2224	29	x_power	D
    //   52	2221	31	y_pos	D
    //   55	2218	33	range	D
    //   58	2215	35	pitch	D
    //   61	2212	37	power	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CrystalSelfExplosionProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */