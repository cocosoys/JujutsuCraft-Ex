package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class OtakeFlameProcedure {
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
    //   40: aload_1
    //   41: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   44: ldc 'cnt1'
    //   46: aload_1
    //   47: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   50: ldc 'cnt1'
    //   52: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   55: dconst_1
    //   56: dadd
    //   57: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   60: aload_1
    //   61: instanceof net/minecraft/world/entity/LivingEntity
    //   64: ifeq -> 104
    //   67: aload_1
    //   68: checkcast net/minecraft/world/entity/LivingEntity
    //   71: astore #26
    //   73: aload #26
    //   75: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   78: invokevirtual m_5776_ : ()Z
    //   81: ifne -> 104
    //   84: aload #26
    //   86: new net/minecraft/world/effect/MobEffectInstance
    //   89: dup
    //   90: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   93: iconst_2
    //   94: iconst_5
    //   95: iconst_0
    //   96: iconst_0
    //   97: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   100: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   103: pop
    //   104: aload_1
    //   105: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   108: dstore #16
    //   110: aload_1
    //   111: invokevirtual m_20185_ : ()D
    //   114: dstore #4
    //   116: aload_1
    //   117: invokevirtual m_20186_ : ()D
    //   120: aload_1
    //   121: invokevirtual m_20206_ : ()F
    //   124: f2d
    //   125: ldc2_w 0.5
    //   128: dmul
    //   129: dadd
    //   130: dstore #6
    //   132: aload_1
    //   133: invokevirtual m_20189_ : ()D
    //   136: dstore #8
    //   138: aload_1
    //   139: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   142: ldc 'cnt1'
    //   144: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   147: dconst_1
    //   148: dcmpl
    //   149: ifne -> 265
    //   152: aload_0
    //   153: instanceof net/minecraft/world/level/Level
    //   156: ifeq -> 265
    //   159: aload_0
    //   160: checkcast net/minecraft/world/level/Level
    //   163: astore #26
    //   165: aload #26
    //   167: invokevirtual m_5776_ : ()Z
    //   170: ifne -> 222
    //   173: aload #26
    //   175: aconst_null
    //   176: dload #4
    //   178: dload #6
    //   180: dload #8
    //   182: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   185: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   188: new net/minecraft/resources/ResourceLocation
    //   191: dup
    //   192: ldc 'block.fire.ambient'
    //   194: invokespecial <init> : (Ljava/lang/String;)V
    //   197: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   202: checkcast net/minecraft/sounds/SoundEvent
    //   205: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   208: dload #16
    //   210: ldc2_w 2.0
    //   213: dmul
    //   214: d2f
    //   215: fconst_1
    //   216: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   219: goto -> 265
    //   222: aload #26
    //   224: dload #4
    //   226: dload #6
    //   228: dload #8
    //   230: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   233: new net/minecraft/resources/ResourceLocation
    //   236: dup
    //   237: ldc 'block.fire.ambient'
    //   239: invokespecial <init> : (Ljava/lang/String;)V
    //   242: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   247: checkcast net/minecraft/sounds/SoundEvent
    //   250: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   253: dload #16
    //   255: ldc2_w 2.0
    //   258: dmul
    //   259: d2f
    //   260: fconst_1
    //   261: iconst_0
    //   262: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   265: aload_1
    //   266: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   269: ldc 'cnt1'
    //   271: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   274: ldc2_w 5.0
    //   277: dcmpg
    //   278: ifgt -> 819
    //   281: aload_1
    //   282: instanceof net/minecraft/world/entity/LivingEntity
    //   285: ifeq -> 340
    //   288: aload_1
    //   289: checkcast net/minecraft/world/entity/LivingEntity
    //   292: astore #26
    //   294: aload #26
    //   296: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   299: invokevirtual m_5776_ : ()Z
    //   302: ifne -> 340
    //   305: aload #26
    //   307: new net/minecraft/world/effect/MobEffectInstance
    //   310: dup
    //   311: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   314: invokevirtual get : ()Ljava/lang/Object;
    //   317: checkcast net/minecraft/world/effect/MobEffect
    //   320: aload_1
    //   321: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   324: ldc 'COOLDOWN_TICKS'
    //   326: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   329: d2i
    //   330: iconst_0
    //   331: iconst_0
    //   332: iconst_0
    //   333: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   336: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   339: pop
    //   340: aload_1
    //   341: instanceof net/minecraft/world/entity/Mob
    //   344: ifeq -> 361
    //   347: aload_1
    //   348: checkcast net/minecraft/world/entity/Mob
    //   351: astore #26
    //   353: aload #26
    //   355: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   358: goto -> 362
    //   361: aconst_null
    //   362: instanceof net/minecraft/world/entity/LivingEntity
    //   365: ifeq -> 563
    //   368: aload_1
    //   369: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   372: ldc 'PRESS_Z'
    //   374: iconst_0
    //   375: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   378: aload_1
    //   379: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   382: ldc2_w 12.0
    //   385: dcmpl
    //   386: ifle -> 537
    //   389: aload_1
    //   390: instanceof net/minecraft/world/entity/Mob
    //   393: ifeq -> 410
    //   396: aload_1
    //   397: checkcast net/minecraft/world/entity/Mob
    //   400: astore #27
    //   402: aload #27
    //   404: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   407: goto -> 411
    //   410: aconst_null
    //   411: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   414: ldc 'skill'
    //   416: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   419: dconst_0
    //   420: dcmpl
    //   421: ifeq -> 527
    //   424: aload_1
    //   425: instanceof net/minecraft/world/entity/Mob
    //   428: ifeq -> 445
    //   431: aload_1
    //   432: checkcast net/minecraft/world/entity/Mob
    //   435: astore #28
    //   437: aload #28
    //   439: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   442: goto -> 446
    //   445: aconst_null
    //   446: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   449: ldc 'skill'
    //   451: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   454: dconst_0
    //   455: dcmpl
    //   456: ifeq -> 492
    //   459: aload_1
    //   460: instanceof net/minecraft/world/entity/Mob
    //   463: ifeq -> 480
    //   466: aload_1
    //   467: checkcast net/minecraft/world/entity/Mob
    //   470: astore #29
    //   472: aload #29
    //   474: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   477: goto -> 481
    //   480: aconst_null
    //   481: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   484: ldc 'attack'
    //   486: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   489: ifne -> 527
    //   492: aload_1
    //   493: instanceof net/minecraft/world/entity/Mob
    //   496: ifeq -> 513
    //   499: aload_1
    //   500: checkcast net/minecraft/world/entity/Mob
    //   503: astore #30
    //   505: aload #30
    //   507: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   510: goto -> 514
    //   513: aconst_null
    //   514: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   517: ldc 'Damage'
    //   519: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   522: dconst_0
    //   523: dcmpl
    //   524: ifne -> 537
    //   527: aload_1
    //   528: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   531: ldc 'PRESS_Z'
    //   533: iconst_1
    //   534: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   537: aload_1
    //   538: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   541: ldc 'cnt6'
    //   543: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   546: ldc2_w 5.0
    //   549: dcmpl
    //   550: iflt -> 563
    //   553: aload_1
    //   554: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   557: ldc 'PRESS_Z'
    //   559: iconst_0
    //   560: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   563: aload_1
    //   564: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   567: ldc 'PRESS_Z'
    //   569: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   572: ifeq -> 599
    //   575: aload_1
    //   576: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   579: ldc 'cnt1'
    //   581: aload_1
    //   582: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   585: ldc 'cnt1'
    //   587: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   590: ldc2_w 4.0
    //   593: invokestatic min : (DD)D
    //   596: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   599: aload_1
    //   600: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   603: ldc 'cnt1'
    //   605: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   608: ldc2_w 4.0
    //   611: dcmpl
    //   612: iflt -> 786
    //   615: aload_1
    //   616: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   619: ldc 'cnt6'
    //   621: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   624: ldc2_w 5.0
    //   627: dcmpg
    //   628: ifge -> 712
    //   631: aload_1
    //   632: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   635: ldc 'cnt6'
    //   637: aload_1
    //   638: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   641: ldc 'cnt6'
    //   643: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   646: ldc2_w 0.1
    //   649: dadd
    //   650: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   653: aload_1
    //   654: instanceof net/minecraft/world/entity/player/Player
    //   657: ifeq -> 786
    //   660: aload_1
    //   661: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   664: aconst_null
    //   665: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   668: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   671: dup
    //   672: invokespecial <init> : ()V
    //   675: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   678: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   681: getfield PlayerCursePowerChange : D
    //   684: ldc2_w 2.0
    //   687: dsub
    //   688: dstore #26
    //   690: aload_1
    //   691: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   694: aconst_null
    //   695: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   698: dload #26
    //   700: aload_1
    //   701: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   706: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   709: goto -> 786
    //   712: aload_1
    //   713: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   716: ldc 'cnt6'
    //   718: ldc2_w 5.0
    //   721: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   724: aload_1
    //   725: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   728: ldc 'cnt7'
    //   730: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   733: dconst_0
    //   734: dcmpl
    //   735: ifne -> 786
    //   738: aload_1
    //   739: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   742: ldc 'cnt7'
    //   744: dconst_1
    //   745: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   748: aload_0
    //   749: instanceof net/minecraft/world/level/Level
    //   752: ifeq -> 786
    //   755: aload_0
    //   756: checkcast net/minecraft/world/level/Level
    //   759: astore #26
    //   761: aload #26
    //   763: invokevirtual m_5776_ : ()Z
    //   766: ifne -> 786
    //   769: aload #26
    //   771: aconst_null
    //   772: dload #4
    //   774: dload #6
    //   776: dload #8
    //   778: fconst_0
    //   779: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   782: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   785: pop
    //   786: aload_1
    //   787: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   790: ldc 'cnt6'
    //   792: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   795: ldc2_w 5.0
    //   798: dcmpl
    //   799: iflt -> 813
    //   802: aload_0
    //   803: aload_1
    //   804: ldc2_w 10.0
    //   807: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   810: goto -> 819
    //   813: aload_0
    //   814: aload_1
    //   815: dconst_0
    //   816: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   819: dconst_1
    //   820: aload_1
    //   821: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   824: ldc 'cnt6'
    //   826: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   829: ldc2_w 0.1
    //   832: dmul
    //   833: dadd
    //   834: dstore_2
    //   835: aload_1
    //   836: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   839: ldc 'cnt1'
    //   841: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   844: ldc2_w 5.0
    //   847: dcmpl
    //   848: ifle -> 1708
    //   851: aload_1
    //   852: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   855: ldc_w 'cnt2'
    //   858: aload_1
    //   859: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   862: ldc_w 'cnt2'
    //   865: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   868: dconst_1
    //   869: dadd
    //   870: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   873: aload_1
    //   874: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   877: ldc_w 'cnt2'
    //   880: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   883: ldc2_w 2.0
    //   886: aload_1
    //   887: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   890: ldc 'cnt6'
    //   892: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   895: ldc2_w 0.5
    //   898: dmul
    //   899: dadd
    //   900: dcmpg
    //   901: ifgt -> 1343
    //   904: aload_1
    //   905: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   908: ldc_w 'cnt2'
    //   911: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   914: dconst_1
    //   915: dcmpl
    //   916: ifne -> 1343
    //   919: aload_0
    //   920: instanceof net/minecraft/world/level/Level
    //   923: ifeq -> 1034
    //   926: aload_0
    //   927: checkcast net/minecraft/world/level/Level
    //   930: astore #26
    //   932: aload #26
    //   934: invokevirtual m_5776_ : ()Z
    //   937: ifne -> 990
    //   940: aload #26
    //   942: aconst_null
    //   943: dload #4
    //   945: dload #6
    //   947: dload #8
    //   949: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   952: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   955: new net/minecraft/resources/ResourceLocation
    //   958: dup
    //   959: ldc_w 'jujutsucraft:flame_explode'
    //   962: invokespecial <init> : (Ljava/lang/String;)V
    //   965: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   970: checkcast net/minecraft/sounds/SoundEvent
    //   973: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   976: dload #16
    //   978: ldc2_w 2.0
    //   981: dmul
    //   982: d2f
    //   983: fconst_1
    //   984: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   987: goto -> 1034
    //   990: aload #26
    //   992: dload #4
    //   994: dload #6
    //   996: dload #8
    //   998: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1001: new net/minecraft/resources/ResourceLocation
    //   1004: dup
    //   1005: ldc_w 'jujutsucraft:flame_explode'
    //   1008: invokespecial <init> : (Ljava/lang/String;)V
    //   1011: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1016: checkcast net/minecraft/sounds/SoundEvent
    //   1019: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1022: dload #16
    //   1024: ldc2_w 2.0
    //   1027: dmul
    //   1028: d2f
    //   1029: fconst_1
    //   1030: iconst_0
    //   1031: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1034: aload_1
    //   1035: instanceof net/minecraft/world/entity/LivingEntity
    //   1038: ifeq -> 1087
    //   1041: aload_1
    //   1042: checkcast net/minecraft/world/entity/LivingEntity
    //   1045: astore #26
    //   1047: aload #26
    //   1049: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1052: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1055: invokevirtual get : ()Ljava/lang/Object;
    //   1058: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1061: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1064: ifeq -> 1087
    //   1067: aload #26
    //   1069: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1072: invokevirtual get : ()Ljava/lang/Object;
    //   1075: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1078: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1081: ldc2_w 4.0
    //   1084: invokevirtual m_22100_ : (D)V
    //   1087: aload_0
    //   1088: aload_1
    //   1089: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1092: aload_1
    //   1093: invokevirtual m_146908_ : ()F
    //   1096: f2d
    //   1097: dstore #24
    //   1099: aload_1
    //   1100: invokevirtual m_146909_ : ()F
    //   1103: f2d
    //   1104: dstore #22
    //   1106: aload_1
    //   1107: astore #26
    //   1109: aload #26
    //   1111: dload #24
    //   1113: d2f
    //   1114: invokevirtual m_146922_ : (F)V
    //   1117: aload #26
    //   1119: fconst_0
    //   1120: invokevirtual m_146926_ : (F)V
    //   1123: aload #26
    //   1125: aload #26
    //   1127: invokevirtual m_146908_ : ()F
    //   1130: invokevirtual m_5618_ : (F)V
    //   1133: aload #26
    //   1135: aload #26
    //   1137: invokevirtual m_146908_ : ()F
    //   1140: invokevirtual m_5616_ : (F)V
    //   1143: aload #26
    //   1145: aload #26
    //   1147: invokevirtual m_146908_ : ()F
    //   1150: putfield f_19859_ : F
    //   1153: aload #26
    //   1155: aload #26
    //   1157: invokevirtual m_146909_ : ()F
    //   1160: putfield f_19860_ : F
    //   1163: aload #26
    //   1165: instanceof net/minecraft/world/entity/LivingEntity
    //   1168: ifeq -> 1198
    //   1171: aload #26
    //   1173: checkcast net/minecraft/world/entity/LivingEntity
    //   1176: astore #27
    //   1178: aload #27
    //   1180: aload #27
    //   1182: invokevirtual m_146908_ : ()F
    //   1185: putfield f_20884_ : F
    //   1188: aload #27
    //   1190: aload #27
    //   1192: invokevirtual m_146908_ : ()F
    //   1195: putfield f_20886_ : F
    //   1198: aload_1
    //   1199: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1202: ldc_w 'x_power'
    //   1205: aload_1
    //   1206: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1209: getfield f_82479_ : D
    //   1212: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1215: aload_1
    //   1216: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1219: ldc_w 'y_power'
    //   1222: aload_1
    //   1223: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1226: getfield f_82480_ : D
    //   1229: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1232: aload_1
    //   1233: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1236: ldc_w 'z_power'
    //   1239: aload_1
    //   1240: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1243: getfield f_82481_ : D
    //   1246: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1249: aload_1
    //   1250: astore #26
    //   1252: aload #26
    //   1254: dload #24
    //   1256: d2f
    //   1257: invokevirtual m_146922_ : (F)V
    //   1260: aload #26
    //   1262: dload #22
    //   1264: d2f
    //   1265: invokevirtual m_146926_ : (F)V
    //   1268: aload #26
    //   1270: aload #26
    //   1272: invokevirtual m_146908_ : ()F
    //   1275: invokevirtual m_5618_ : (F)V
    //   1278: aload #26
    //   1280: aload #26
    //   1282: invokevirtual m_146908_ : ()F
    //   1285: invokevirtual m_5616_ : (F)V
    //   1288: aload #26
    //   1290: aload #26
    //   1292: invokevirtual m_146908_ : ()F
    //   1295: putfield f_19859_ : F
    //   1298: aload #26
    //   1300: aload #26
    //   1302: invokevirtual m_146909_ : ()F
    //   1305: putfield f_19860_ : F
    //   1308: aload #26
    //   1310: instanceof net/minecraft/world/entity/LivingEntity
    //   1313: ifeq -> 1343
    //   1316: aload #26
    //   1318: checkcast net/minecraft/world/entity/LivingEntity
    //   1321: astore #27
    //   1323: aload #27
    //   1325: aload #27
    //   1327: invokevirtual m_146908_ : ()F
    //   1330: putfield f_20884_ : F
    //   1333: aload #27
    //   1335: aload #27
    //   1337: invokevirtual m_146908_ : ()F
    //   1340: putfield f_20886_ : F
    //   1343: ldc2_w 24.0
    //   1346: dload_2
    //   1347: dmul
    //   1348: dload #16
    //   1350: dmul
    //   1351: dstore #20
    //   1353: dload #20
    //   1355: aload_1
    //   1356: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1359: ldc_w 'cnt2'
    //   1362: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1365: ldc2_w 6.0
    //   1368: dmul
    //   1369: dload_2
    //   1370: dmul
    //   1371: dload #16
    //   1373: dmul
    //   1374: invokestatic min : (DD)D
    //   1377: dstore #18
    //   1379: aload_1
    //   1380: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1383: ldc 'Damage'
    //   1385: ldc2_w 15.0
    //   1388: aload_1
    //   1389: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1392: ldc_w 'cnt2'
    //   1395: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1398: ldc2_w 0.1
    //   1401: dmul
    //   1402: dadd
    //   1403: dload_2
    //   1404: dmul
    //   1405: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1408: aload_1
    //   1409: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1412: ldc_w 'Range'
    //   1415: dload #18
    //   1417: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1420: aload_1
    //   1421: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1424: ldc_w 'knockback'
    //   1427: ldc2_w 0.1
    //   1430: dload_2
    //   1431: dmul
    //   1432: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1435: aload_1
    //   1436: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1439: ldc_w 'effect'
    //   1442: ldc2_w 10.0
    //   1445: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1448: aload_0
    //   1449: dload #4
    //   1451: dload #6
    //   1453: dload #8
    //   1455: aload_1
    //   1456: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1459: aload_1
    //   1460: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1463: ldc_w 'cnt2'
    //   1466: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1469: ldc2_w 4.0
    //   1472: drem
    //   1473: dconst_1
    //   1474: dcmpl
    //   1475: ifne -> 1556
    //   1478: aload_1
    //   1479: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1482: ldc_w 'BlockRange'
    //   1485: dload #18
    //   1487: ldc2_w 0.5
    //   1490: dmul
    //   1491: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1494: aload_1
    //   1495: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1498: ldc_w 'BlockDamage'
    //   1501: ldc2_w 2.0
    //   1504: dload_2
    //   1505: dmul
    //   1506: dconst_1
    //   1507: aload_1
    //   1508: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1511: ldc_w 'cnt2'
    //   1514: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1517: ldc2_w 8.0
    //   1520: dload_2
    //   1521: dmul
    //   1522: ddiv
    //   1523: dsub
    //   1524: ldc2_w 0.05
    //   1527: invokestatic max : (DD)D
    //   1530: dmul
    //   1531: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1534: aload_1
    //   1535: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1538: ldc_w 'noParticle'
    //   1541: iconst_1
    //   1542: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1545: aload_0
    //   1546: dload #4
    //   1548: dload #6
    //   1550: dload #8
    //   1552: aload_1
    //   1553: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1556: aload_0
    //   1557: dconst_1
    //   1558: dload #20
    //   1560: dmul
    //   1561: ldc2_w 60.0
    //   1564: dload_2
    //   1565: dmul
    //   1566: dload #16
    //   1568: dmul
    //   1569: ldc2_w 5.0
    //   1572: ldc2_w 2.0
    //   1575: dload #4
    //   1577: aload_1
    //   1578: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1581: ldc_w 'x_power'
    //   1584: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1587: ldc2_w 0.5
    //   1590: dmul
    //   1591: dload #20
    //   1593: dmul
    //   1594: dsub
    //   1595: dload #4
    //   1597: aload_1
    //   1598: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1601: ldc_w 'x_power'
    //   1604: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1607: ldc2_w 0.5
    //   1610: dmul
    //   1611: dload #20
    //   1613: dmul
    //   1614: dadd
    //   1615: dload #6
    //   1617: ldc2_w 0.5
    //   1620: dload #20
    //   1622: dmul
    //   1623: dadd
    //   1624: dload #6
    //   1626: ldc2_w 0.5
    //   1629: dload #20
    //   1631: dmul
    //   1632: dsub
    //   1633: dload #8
    //   1635: aload_1
    //   1636: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1639: ldc_w 'z_power'
    //   1642: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1645: ldc2_w 0.5
    //   1648: dmul
    //   1649: dload #20
    //   1651: dmul
    //   1652: dsub
    //   1653: dload #8
    //   1655: aload_1
    //   1656: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1659: ldc_w 'z_power'
    //   1662: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1665: ldc2_w 0.5
    //   1668: dmul
    //   1669: dload #20
    //   1671: dmul
    //   1672: dadd
    //   1673: ldc_w 'minecraft:flame'
    //   1676: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1679: aload_1
    //   1680: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1683: ldc_w 'cnt2'
    //   1686: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1689: ldc2_w 8.0
    //   1692: dload_2
    //   1693: dmul
    //   1694: dcmpl
    //   1695: ifle -> 1708
    //   1698: aload_1
    //   1699: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1702: ldc 'skill'
    //   1704: dconst_0
    //   1705: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1708: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #23	-> 0
    //   #24	-> 4
    //   #25	-> 5
    //   #26	-> 7
    //   #27	-> 10
    //   #28	-> 13
    //   #29	-> 16
    //   #30	-> 19
    //   #31	-> 22
    //   #32	-> 25
    //   #33	-> 28
    //   #34	-> 31
    //   #35	-> 34
    //   #36	-> 37
    //   #37	-> 40
    //   #38	-> 60
    //   #39	-> 84
    //   #40	-> 104
    //   #41	-> 110
    //   #42	-> 116
    //   #43	-> 132
    //   #44	-> 138
    //   #45	-> 152
    //   #46	-> 165
    //   #47	-> 173
    //   #49	-> 222
    //   #53	-> 265
    //   #54	-> 281
    //   #55	-> 305
    //   #56	-> 340
    //   #57	-> 368
    //   #58	-> 378
    //   #59	-> 389
    //   #60	-> 424
    //   #61	-> 459
    //   #62	-> 492
    //   #63	-> 527
    //   #66	-> 537
    //   #67	-> 553
    //   #70	-> 563
    //   #71	-> 575
    //   #73	-> 599
    //   #74	-> 615
    //   #75	-> 631
    //   #76	-> 653
    //   #78	-> 660
    //   #79	-> 690
    //   #83	-> 709
    //   #86	-> 712
    //   #87	-> 724
    //   #88	-> 738
    //   #89	-> 748
    //   #90	-> 769
    //   #94	-> 786
    //   #95	-> 802
    //   #97	-> 813
    //   #100	-> 819
    //   #101	-> 835
    //   #102	-> 851
    //   #103	-> 873
    //   #104	-> 904
    //   #105	-> 919
    //   #106	-> 932
    //   #107	-> 940
    //   #109	-> 990
    //   #112	-> 1034
    //   #113	-> 1067
    //   #114	-> 1087
    //   #115	-> 1092
    //   #116	-> 1099
    //   #118	-> 1106
    //   #119	-> 1109
    //   #120	-> 1117
    //   #121	-> 1123
    //   #122	-> 1133
    //   #123	-> 1143
    //   #124	-> 1153
    //   #125	-> 1163
    //   #126	-> 1178
    //   #127	-> 1188
    //   #130	-> 1198
    //   #131	-> 1215
    //   #132	-> 1232
    //   #134	-> 1249
    //   #135	-> 1252
    //   #136	-> 1260
    //   #137	-> 1268
    //   #138	-> 1278
    //   #139	-> 1288
    //   #140	-> 1298
    //   #141	-> 1308
    //   #142	-> 1323
    //   #143	-> 1333
    //   #148	-> 1343
    //   #149	-> 1353
    //   #150	-> 1379
    //   #151	-> 1408
    //   #152	-> 1420
    //   #153	-> 1435
    //   #154	-> 1448
    //   #155	-> 1459
    //   #156	-> 1478
    //   #157	-> 1494
    //   #158	-> 1534
    //   #159	-> 1545
    //   #161	-> 1556
    //   #162	-> 1598
    //   #163	-> 1656
    //   #161	-> 1676
    //   #164	-> 1679
    //   #165	-> 1698
    //   #168	-> 1708
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   73	31	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   165	100	26	_level	Lnet/minecraft/world/level/Level;
    //   294	46	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   353	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   402	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   437	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   472	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   505	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   690	19	26	_setval	D
    //   761	25	26	_level	Lnet/minecraft/world/level/Level;
    //   932	102	26	_level	Lnet/minecraft/world/level/Level;
    //   1047	40	26	_livingEntity47	Lnet/minecraft/world/entity/LivingEntity;
    //   1178	20	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1109	89	26	_ent	Lnet/minecraft/world/entity/Entity;
    //   1323	20	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1252	91	26	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	1709	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1709	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1702	2	CNT6	D
    //   10	1699	4	x_pos	D
    //   13	1696	6	y_pos	D
    //   16	1693	8	z_pos	D
    //   19	1690	10	y_power	D
    //   22	1687	12	z_power	D
    //   25	1684	14	x_power	D
    //   28	1681	16	range	D
    //   31	1678	18	distance1	D
    //   34	1675	20	distance_limit	D
    //   37	1672	22	pitch	D
    //   40	1669	24	yaw	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\OtakeFlameProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */