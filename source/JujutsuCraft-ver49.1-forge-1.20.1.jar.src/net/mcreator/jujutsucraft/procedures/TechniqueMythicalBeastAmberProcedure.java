package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueMythicalBeastAmberProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: ldc ''
    //   8: astore #8
    //   10: dconst_0
    //   11: dstore #9
    //   13: dconst_0
    //   14: dstore #11
    //   16: dconst_0
    //   17: dstore #13
    //   19: dconst_0
    //   20: dstore #15
    //   22: dconst_0
    //   23: dstore #17
    //   25: aload #7
    //   27: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   30: ldc 'cnt1'
    //   32: aload #7
    //   34: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   37: ldc 'cnt1'
    //   39: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   42: dconst_1
    //   43: dadd
    //   44: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   47: aload #7
    //   49: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   52: dstore #17
    //   54: aload #7
    //   56: invokevirtual m_20185_ : ()D
    //   59: dstore #9
    //   61: aload #7
    //   63: invokevirtual m_20186_ : ()D
    //   66: aload #7
    //   68: invokevirtual m_20206_ : ()F
    //   71: f2d
    //   72: ldc2_w 0.5
    //   75: dmul
    //   76: dadd
    //   77: dstore #11
    //   79: aload #7
    //   81: invokevirtual m_20189_ : ()D
    //   84: dstore #13
    //   86: aload #7
    //   88: instanceof net/minecraft/world/entity/LivingEntity
    //   91: ifeq -> 133
    //   94: aload #7
    //   96: checkcast net/minecraft/world/entity/LivingEntity
    //   99: astore #19
    //   101: aload #19
    //   103: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   106: invokevirtual m_5776_ : ()Z
    //   109: ifne -> 133
    //   112: aload #19
    //   114: new net/minecraft/world/effect/MobEffectInstance
    //   117: dup
    //   118: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   121: iconst_2
    //   122: bipush #9
    //   124: iconst_0
    //   125: iconst_0
    //   126: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   129: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   132: pop
    //   133: aload #7
    //   135: instanceof net/minecraft/world/entity/LivingEntity
    //   138: ifeq -> 185
    //   141: aload #7
    //   143: checkcast net/minecraft/world/entity/LivingEntity
    //   146: astore #19
    //   148: aload #19
    //   150: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   153: invokevirtual m_5776_ : ()Z
    //   156: ifne -> 185
    //   159: aload #19
    //   161: new net/minecraft/world/effect/MobEffectInstance
    //   164: dup
    //   165: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ATTACKING : Lnet/minecraftforge/registries/RegistryObject;
    //   168: invokevirtual get : ()Ljava/lang/Object;
    //   171: checkcast net/minecraft/world/effect/MobEffect
    //   174: iconst_5
    //   175: iconst_0
    //   176: iconst_0
    //   177: iconst_0
    //   178: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   181: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   184: pop
    //   185: aload #7
    //   187: instanceof net/minecraft/world/entity/Mob
    //   190: ifeq -> 208
    //   193: aload #7
    //   195: checkcast net/minecraft/world/entity/Mob
    //   198: astore #19
    //   200: aload #19
    //   202: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   205: goto -> 209
    //   208: aconst_null
    //   209: instanceof net/minecraft/world/entity/LivingEntity
    //   212: ifeq -> 256
    //   215: aload #7
    //   217: instanceof net/minecraft/world/entity/Mob
    //   220: ifeq -> 238
    //   223: aload #7
    //   225: checkcast net/minecraft/world/entity/Mob
    //   228: astore #20
    //   230: aload #20
    //   232: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   235: goto -> 239
    //   238: aconst_null
    //   239: invokevirtual m_6084_ : ()Z
    //   242: ifeq -> 256
    //   245: aload #7
    //   247: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   250: ldc 'PRESS_Z'
    //   252: iconst_1
    //   253: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   256: aload #7
    //   258: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   261: ldc 'cnt1'
    //   263: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   266: ldc2_w 20.0
    //   269: dcmpg
    //   270: ifgt -> 650
    //   273: aload #7
    //   275: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   278: ldc 'cnt1'
    //   280: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   283: dconst_1
    //   284: dcmpg
    //   285: ifgt -> 399
    //   288: aload_0
    //   289: instanceof net/minecraft/world/level/Level
    //   292: ifeq -> 399
    //   295: aload_0
    //   296: checkcast net/minecraft/world/level/Level
    //   299: astore #19
    //   301: aload #19
    //   303: invokevirtual m_5776_ : ()Z
    //   306: ifne -> 357
    //   309: aload #19
    //   311: aconst_null
    //   312: dload #9
    //   314: dload #11
    //   316: dload #13
    //   318: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   321: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   324: new net/minecraft/resources/ResourceLocation
    //   327: dup
    //   328: ldc 'block.fire.extinguish'
    //   330: invokespecial <init> : (Ljava/lang/String;)V
    //   333: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   338: checkcast net/minecraft/sounds/SoundEvent
    //   341: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   344: dconst_1
    //   345: dload #17
    //   347: dmul
    //   348: d2f
    //   349: ldc 0.5
    //   351: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   354: goto -> 399
    //   357: aload #19
    //   359: dload #9
    //   361: dload #11
    //   363: dload #13
    //   365: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   368: new net/minecraft/resources/ResourceLocation
    //   371: dup
    //   372: ldc 'block.fire.extinguish'
    //   374: invokespecial <init> : (Ljava/lang/String;)V
    //   377: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   382: checkcast net/minecraft/sounds/SoundEvent
    //   385: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   388: dconst_1
    //   389: dload #17
    //   391: dmul
    //   392: d2f
    //   393: ldc 0.5
    //   395: iconst_0
    //   396: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   399: aload #7
    //   401: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   404: ldc 'Damage'
    //   406: ldc2_w 6.0
    //   409: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   412: aload #7
    //   414: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   417: aload #7
    //   419: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   422: ldc 'PRESS_Z'
    //   424: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   427: ifeq -> 530
    //   430: ldc2_w 20.0
    //   433: aload #7
    //   435: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   438: ldc 'cnt1'
    //   440: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   443: dsub
    //   444: ldc2_w 0.25
    //   447: dmul
    //   448: invokestatic round : (D)J
    //   451: l2d
    //   452: dstore #15
    //   454: ldc 'jujutsu.message.long_press'
    //   456: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   459: invokevirtual getString : ()Ljava/lang/String;
    //   462: astore #8
    //   464: iconst_0
    //   465: istore #19
    //   467: iload #19
    //   469: dload #15
    //   471: d2i
    //   472: if_icmpge -> 490
    //   475: aload #8
    //   477: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   482: astore #8
    //   484: iinc #19, 1
    //   487: goto -> 467
    //   490: aload #7
    //   492: instanceof net/minecraft/world/entity/player/Player
    //   495: ifeq -> 527
    //   498: aload #7
    //   500: checkcast net/minecraft/world/entity/player/Player
    //   503: astore #19
    //   505: aload #19
    //   507: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   510: invokevirtual m_5776_ : ()Z
    //   513: ifne -> 527
    //   516: aload #19
    //   518: aload #8
    //   520: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   523: iconst_1
    //   524: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   527: goto -> 578
    //   530: aload #7
    //   532: instanceof net/minecraft/world/entity/player/Player
    //   535: ifeq -> 567
    //   538: aload #7
    //   540: checkcast net/minecraft/world/entity/player/Player
    //   543: astore #19
    //   545: aload #19
    //   547: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   550: invokevirtual m_5776_ : ()Z
    //   553: ifne -> 567
    //   556: aload #19
    //   558: ldc ''
    //   560: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   563: iconst_1
    //   564: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   567: aload #7
    //   569: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   572: ldc 'skill'
    //   574: dconst_0
    //   575: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   578: aload_0
    //   579: ldc2_w 4.0
    //   582: dload #17
    //   584: dmul
    //   585: ldc2_w 90.0
    //   588: ldc2_w 0.5
    //   591: dload #17
    //   593: dmul
    //   594: ldc2_w 0.75
    //   597: dload #17
    //   599: dmul
    //   600: dconst_1
    //   601: dload #17
    //   603: dmul
    //   604: aload #7
    //   606: invokevirtual m_20185_ : ()D
    //   609: aload #7
    //   611: invokevirtual m_20185_ : ()D
    //   614: aload #7
    //   616: invokevirtual m_20186_ : ()D
    //   619: aload #7
    //   621: invokevirtual m_20186_ : ()D
    //   624: invokestatic random : ()D
    //   627: dload #17
    //   629: dmul
    //   630: dadd
    //   631: dconst_0
    //   632: aload #7
    //   634: invokevirtual m_20189_ : ()D
    //   637: aload #7
    //   639: invokevirtual m_20189_ : ()D
    //   642: ldc 'jujutsucraft:particle_thunder_blue'
    //   644: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   647: goto -> 1416
    //   650: aload #7
    //   652: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   655: ldc 'Damage'
    //   657: ldc2_w 15.0
    //   660: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   663: aload #7
    //   665: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   668: aload #7
    //   670: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   673: ldc 'cnt1'
    //   675: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   678: ldc2_w 21.0
    //   681: dcmpg
    //   682: ifgt -> 1247
    //   685: aload #7
    //   687: instanceof net/minecraft/world/entity/player/Player
    //   690: ifeq -> 722
    //   693: aload #7
    //   695: checkcast net/minecraft/world/entity/player/Player
    //   698: astore #19
    //   700: aload #19
    //   702: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   705: invokevirtual m_5776_ : ()Z
    //   708: ifne -> 722
    //   711: aload #19
    //   713: ldc ''
    //   715: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   718: iconst_1
    //   719: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   722: aload_0
    //   723: instanceof net/minecraft/world/level/Level
    //   726: ifeq -> 837
    //   729: aload_0
    //   730: checkcast net/minecraft/world/level/Level
    //   733: astore #19
    //   735: aload #19
    //   737: invokevirtual m_5776_ : ()Z
    //   740: ifne -> 793
    //   743: aload #19
    //   745: aconst_null
    //   746: dload #9
    //   748: dload #11
    //   750: dload #13
    //   752: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   755: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   758: new net/minecraft/resources/ResourceLocation
    //   761: dup
    //   762: ldc 'jujutsucraft:electric_shock'
    //   764: invokespecial <init> : (Ljava/lang/String;)V
    //   767: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   772: checkcast net/minecraft/sounds/SoundEvent
    //   775: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   778: ldc2_w 2.0
    //   781: dload #17
    //   783: dmul
    //   784: d2f
    //   785: ldc 0.5
    //   787: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   790: goto -> 837
    //   793: aload #19
    //   795: dload #9
    //   797: dload #11
    //   799: dload #13
    //   801: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   804: new net/minecraft/resources/ResourceLocation
    //   807: dup
    //   808: ldc 'jujutsucraft:electric_shock'
    //   810: invokespecial <init> : (Ljava/lang/String;)V
    //   813: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   818: checkcast net/minecraft/sounds/SoundEvent
    //   821: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   824: ldc2_w 2.0
    //   827: dload #17
    //   829: dmul
    //   830: d2f
    //   831: ldc 0.5
    //   833: iconst_0
    //   834: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   837: aload_0
    //   838: instanceof net/minecraft/world/level/Level
    //   841: ifeq -> 952
    //   844: aload_0
    //   845: checkcast net/minecraft/world/level/Level
    //   848: astore #19
    //   850: aload #19
    //   852: invokevirtual m_5776_ : ()Z
    //   855: ifne -> 908
    //   858: aload #19
    //   860: aconst_null
    //   861: dload #9
    //   863: dload #11
    //   865: dload #13
    //   867: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   870: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   873: new net/minecraft/resources/ResourceLocation
    //   876: dup
    //   877: ldc 'jujutsucraft:electric_shock'
    //   879: invokespecial <init> : (Ljava/lang/String;)V
    //   882: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   887: checkcast net/minecraft/sounds/SoundEvent
    //   890: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   893: ldc2_w 2.0
    //   896: dload #17
    //   898: dmul
    //   899: d2f
    //   900: ldc 0.75
    //   902: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   905: goto -> 952
    //   908: aload #19
    //   910: dload #9
    //   912: dload #11
    //   914: dload #13
    //   916: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   919: new net/minecraft/resources/ResourceLocation
    //   922: dup
    //   923: ldc 'jujutsucraft:electric_shock'
    //   925: invokespecial <init> : (Ljava/lang/String;)V
    //   928: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   933: checkcast net/minecraft/sounds/SoundEvent
    //   936: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   939: ldc2_w 2.0
    //   942: dload #17
    //   944: dmul
    //   945: d2f
    //   946: ldc 0.75
    //   948: iconst_0
    //   949: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   952: aload_0
    //   953: instanceof net/minecraft/world/level/Level
    //   956: ifeq -> 1067
    //   959: aload_0
    //   960: checkcast net/minecraft/world/level/Level
    //   963: astore #19
    //   965: aload #19
    //   967: invokevirtual m_5776_ : ()Z
    //   970: ifne -> 1023
    //   973: aload #19
    //   975: aconst_null
    //   976: dload #9
    //   978: dload #11
    //   980: dload #13
    //   982: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   985: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   988: new net/minecraft/resources/ResourceLocation
    //   991: dup
    //   992: ldc 'jujutsucraft:flame_explode'
    //   994: invokespecial <init> : (Ljava/lang/String;)V
    //   997: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1002: checkcast net/minecraft/sounds/SoundEvent
    //   1005: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1008: ldc2_w 2.0
    //   1011: dload #17
    //   1013: dmul
    //   1014: d2f
    //   1015: ldc 0.75
    //   1017: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1020: goto -> 1067
    //   1023: aload #19
    //   1025: dload #9
    //   1027: dload #11
    //   1029: dload #13
    //   1031: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1034: new net/minecraft/resources/ResourceLocation
    //   1037: dup
    //   1038: ldc 'jujutsucraft:flame_explode'
    //   1040: invokespecial <init> : (Ljava/lang/String;)V
    //   1043: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1048: checkcast net/minecraft/sounds/SoundEvent
    //   1051: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1054: ldc2_w 2.0
    //   1057: dload #17
    //   1059: dmul
    //   1060: d2f
    //   1061: ldc 0.75
    //   1063: iconst_0
    //   1064: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1067: aload #7
    //   1069: instanceof net/minecraft/world/entity/LivingEntity
    //   1072: ifeq -> 1161
    //   1075: aload #7
    //   1077: checkcast net/minecraft/world/entity/LivingEntity
    //   1080: astore #19
    //   1082: aload #19
    //   1084: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1087: invokevirtual m_5776_ : ()Z
    //   1090: ifne -> 1161
    //   1093: aload #19
    //   1095: new net/minecraft/world/effect/MobEffectInstance
    //   1098: dup
    //   1099: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.MYTHICAL_BEAST_AMBER_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1102: invokevirtual get : ()Ljava/lang/Object;
    //   1105: checkcast net/minecraft/world/effect/MobEffect
    //   1108: ldc_w 2147483647
    //   1111: aload #7
    //   1113: instanceof net/minecraft/world/entity/LivingEntity
    //   1116: ifeq -> 1151
    //   1119: aload #7
    //   1121: checkcast net/minecraft/world/entity/LivingEntity
    //   1124: astore #20
    //   1126: aload #20
    //   1128: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1131: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1134: ifeq -> 1151
    //   1137: aload #20
    //   1139: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1142: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1145: invokevirtual m_19564_ : ()I
    //   1148: goto -> 1152
    //   1151: iconst_0
    //   1152: iconst_1
    //   1153: iconst_1
    //   1154: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1157: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1160: pop
    //   1161: aload #7
    //   1163: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1166: aconst_null
    //   1167: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1170: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1173: dup
    //   1174: invokespecial <init> : ()V
    //   1177: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1180: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1183: getfield PlayerCursePowerChange : D
    //   1186: ldc2_w 500.0
    //   1189: dadd
    //   1190: dstore #19
    //   1192: aload #7
    //   1194: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1197: aconst_null
    //   1198: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1201: dload #19
    //   1203: aload #7
    //   1205: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1210: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1213: iconst_1
    //   1214: istore #19
    //   1216: aload #7
    //   1218: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1221: aconst_null
    //   1222: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1225: iload #19
    //   1227: aload #7
    //   1229: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1234: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1237: aload_0
    //   1238: dload_1
    //   1239: dload_3
    //   1240: dload #5
    //   1242: aload #7
    //   1244: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1247: aload_0
    //   1248: ldc2_w 8.0
    //   1251: dload #17
    //   1253: dmul
    //   1254: ldc2_w 90.0
    //   1257: ldc2_w 0.5
    //   1260: dload #17
    //   1262: dmul
    //   1263: ldc2_w 0.75
    //   1266: dload #17
    //   1268: dmul
    //   1269: ldc2_w 4.0
    //   1272: dload #17
    //   1274: dmul
    //   1275: aload #7
    //   1277: invokevirtual m_20185_ : ()D
    //   1280: aload #7
    //   1282: invokevirtual m_20185_ : ()D
    //   1285: aload #7
    //   1287: invokevirtual m_20186_ : ()D
    //   1290: aload #7
    //   1292: invokevirtual m_20186_ : ()D
    //   1295: invokestatic random : ()D
    //   1298: dload #17
    //   1300: dmul
    //   1301: dadd
    //   1302: dconst_0
    //   1303: aload #7
    //   1305: invokevirtual m_20189_ : ()D
    //   1308: aload #7
    //   1310: invokevirtual m_20189_ : ()D
    //   1313: ldc_w 'jujutsucraft:particle_flame_purple'
    //   1316: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   1319: aload_0
    //   1320: ldc2_w 8.0
    //   1323: dload #17
    //   1325: dmul
    //   1326: ldc2_w 90.0
    //   1329: dconst_0
    //   1330: dload #17
    //   1332: dmul
    //   1333: ldc2_w 8.0
    //   1336: dload #17
    //   1338: dmul
    //   1339: ldc2_w 4.0
    //   1342: dload #17
    //   1344: dmul
    //   1345: aload #7
    //   1347: invokevirtual m_20185_ : ()D
    //   1350: aload #7
    //   1352: invokevirtual m_20185_ : ()D
    //   1355: aload #7
    //   1357: invokevirtual m_20186_ : ()D
    //   1360: aload #7
    //   1362: invokevirtual m_20186_ : ()D
    //   1365: invokestatic random : ()D
    //   1368: dload #17
    //   1370: dmul
    //   1371: dadd
    //   1372: dconst_0
    //   1373: aload #7
    //   1375: invokevirtual m_20189_ : ()D
    //   1378: aload #7
    //   1380: invokevirtual m_20189_ : ()D
    //   1383: ldc 'jujutsucraft:particle_thunder_blue'
    //   1385: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   1388: aload #7
    //   1390: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1393: ldc 'cnt1'
    //   1395: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1398: ldc2_w 35.0
    //   1401: dcmpl
    //   1402: iflt -> 1416
    //   1405: aload #7
    //   1407: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1410: ldc 'skill'
    //   1412: dconst_0
    //   1413: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1416: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #23	-> 0
    //   #24	-> 5
    //   #25	-> 6
    //   #26	-> 10
    //   #27	-> 13
    //   #28	-> 16
    //   #29	-> 19
    //   #30	-> 22
    //   #31	-> 25
    //   #32	-> 47
    //   #33	-> 54
    //   #34	-> 61
    //   #35	-> 79
    //   #36	-> 86
    //   #37	-> 112
    //   #38	-> 133
    //   #39	-> 159
    //   #40	-> 185
    //   #41	-> 215
    //   #42	-> 245
    //   #45	-> 256
    //   #46	-> 273
    //   #47	-> 288
    //   #48	-> 301
    //   #49	-> 309
    //   #51	-> 357
    //   #55	-> 399
    //   #56	-> 412
    //   #57	-> 417
    //   #58	-> 430
    //   #59	-> 454
    //   #60	-> 464
    //   #61	-> 475
    //   #60	-> 484
    //   #63	-> 490
    //   #64	-> 516
    //   #66	-> 530
    //   #67	-> 556
    //   #68	-> 567
    //   #70	-> 578
    //   #73	-> 650
    //   #74	-> 663
    //   #75	-> 668
    //   #76	-> 685
    //   #77	-> 711
    //   #78	-> 722
    //   #79	-> 735
    //   #80	-> 743
    //   #82	-> 793
    //   #85	-> 837
    //   #86	-> 850
    //   #87	-> 858
    //   #89	-> 908
    //   #92	-> 952
    //   #93	-> 965
    //   #94	-> 973
    //   #96	-> 1023
    //   #99	-> 1067
    //   #100	-> 1093
    //   #101	-> 1111
    //   #100	-> 1157
    //   #103	-> 1161
    //   #104	-> 1192
    //   #110	-> 1213
    //   #111	-> 1216
    //   #116	-> 1237
    //   #118	-> 1247
    //   #120	-> 1319
    //   #122	-> 1388
    //   #123	-> 1405
    //   #126	-> 1416
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   101	32	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   148	37	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   200	8	19	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   230	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   301	98	19	_level	Lnet/minecraft/world/level/Level;
    //   467	23	19	index0	I
    //   505	22	19	_player	Lnet/minecraft/world/entity/player/Player;
    //   545	22	19	_player	Lnet/minecraft/world/entity/player/Player;
    //   700	22	19	_player	Lnet/minecraft/world/entity/player/Player;
    //   735	102	19	_level	Lnet/minecraft/world/level/Level;
    //   850	102	19	_level	Lnet/minecraft/world/level/Level;
    //   965	102	19	_level	Lnet/minecraft/world/level/Level;
    //   1126	25	20	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1082	79	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1192	21	19	_setval	D
    //   1216	21	19	_setval	Z
    //   0	1417	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1417	1	x	D
    //   0	1417	3	y	D
    //   0	1417	5	z	D
    //   0	1417	7	entity	Lnet/minecraft/world/entity/Entity;
    //   10	1407	8	STR1	Ljava/lang/String;
    //   13	1404	9	x_pos	D
    //   16	1401	11	y_pos	D
    //   19	1398	13	z_pos	D
    //   22	1395	15	power	D
    //   25	1392	17	range	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueMythicalBeastAmberProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */