package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillKashimoKickProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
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
    //   45: dconst_0
    //   46: dstore #32
    //   48: dconst_0
    //   49: dstore #34
    //   51: dconst_0
    //   52: dstore #36
    //   54: dconst_0
    //   55: dstore #38
    //   57: dconst_0
    //   58: dstore #40
    //   60: dconst_0
    //   61: dstore #42
    //   63: dconst_0
    //   64: dstore #44
    //   66: dconst_1
    //   67: aload #7
    //   69: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   72: ldc 'cnt6'
    //   74: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   77: ldc2_w 0.1
    //   80: dmul
    //   81: dadd
    //   82: dstore #20
    //   84: aload #7
    //   86: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   89: dstore #40
    //   91: aload #7
    //   93: invokevirtual m_20185_ : ()D
    //   96: dstore #10
    //   98: aload #7
    //   100: invokevirtual m_20186_ : ()D
    //   103: dstore #12
    //   105: aload #7
    //   107: invokevirtual m_20189_ : ()D
    //   110: dstore #14
    //   112: aload #7
    //   114: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   117: ldc 'cnt1'
    //   119: aload #7
    //   121: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   124: ldc 'cnt1'
    //   126: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   129: dconst_1
    //   130: dadd
    //   131: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   134: aload #7
    //   136: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   139: ldc 'cnt1'
    //   141: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   144: ldc2_w 10.0
    //   147: dcmpg
    //   148: ifgt -> 1307
    //   151: aload #7
    //   153: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   156: ldc 'cnt1'
    //   158: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   161: dconst_1
    //   162: dcmpl
    //   163: ifne -> 511
    //   166: aload_0
    //   167: instanceof net/minecraft/world/level/Level
    //   170: ifeq -> 281
    //   173: aload_0
    //   174: checkcast net/minecraft/world/level/Level
    //   177: astore #46
    //   179: aload #46
    //   181: invokevirtual m_5776_ : ()Z
    //   184: ifne -> 237
    //   187: aload #46
    //   189: aconst_null
    //   190: dload #10
    //   192: dload #12
    //   194: dload #14
    //   196: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   199: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   202: new net/minecraft/resources/ResourceLocation
    //   205: dup
    //   206: ldc 'jujutsucraft:electric_shock'
    //   208: invokespecial <init> : (Ljava/lang/String;)V
    //   211: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   216: checkcast net/minecraft/sounds/SoundEvent
    //   219: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   222: ldc2_w 2.0
    //   225: dload #40
    //   227: dmul
    //   228: d2f
    //   229: ldc 0.5
    //   231: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   234: goto -> 281
    //   237: aload #46
    //   239: dload #10
    //   241: dload #12
    //   243: dload #14
    //   245: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   248: new net/minecraft/resources/ResourceLocation
    //   251: dup
    //   252: ldc 'jujutsucraft:electric_shock'
    //   254: invokespecial <init> : (Ljava/lang/String;)V
    //   257: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   262: checkcast net/minecraft/sounds/SoundEvent
    //   265: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   268: ldc2_w 2.0
    //   271: dload #40
    //   273: dmul
    //   274: d2f
    //   275: ldc 0.5
    //   277: iconst_0
    //   278: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   281: aload_0
    //   282: instanceof net/minecraft/world/level/Level
    //   285: ifeq -> 396
    //   288: aload_0
    //   289: checkcast net/minecraft/world/level/Level
    //   292: astore #46
    //   294: aload #46
    //   296: invokevirtual m_5776_ : ()Z
    //   299: ifne -> 352
    //   302: aload #46
    //   304: aconst_null
    //   305: dload #10
    //   307: dload #12
    //   309: dload #14
    //   311: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   314: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   317: new net/minecraft/resources/ResourceLocation
    //   320: dup
    //   321: ldc 'jujutsucraft:electric_shock'
    //   323: invokespecial <init> : (Ljava/lang/String;)V
    //   326: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   331: checkcast net/minecraft/sounds/SoundEvent
    //   334: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   337: ldc2_w 2.0
    //   340: dload #40
    //   342: dmul
    //   343: d2f
    //   344: ldc 0.75
    //   346: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   349: goto -> 396
    //   352: aload #46
    //   354: dload #10
    //   356: dload #12
    //   358: dload #14
    //   360: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   363: new net/minecraft/resources/ResourceLocation
    //   366: dup
    //   367: ldc 'jujutsucraft:electric_shock'
    //   369: invokespecial <init> : (Ljava/lang/String;)V
    //   372: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   377: checkcast net/minecraft/sounds/SoundEvent
    //   380: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   383: ldc2_w 2.0
    //   386: dload #40
    //   388: dmul
    //   389: d2f
    //   390: ldc 0.75
    //   392: iconst_0
    //   393: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   396: aload_0
    //   397: instanceof net/minecraft/world/level/Level
    //   400: ifeq -> 511
    //   403: aload_0
    //   404: checkcast net/minecraft/world/level/Level
    //   407: astore #46
    //   409: aload #46
    //   411: invokevirtual m_5776_ : ()Z
    //   414: ifne -> 467
    //   417: aload #46
    //   419: aconst_null
    //   420: dload #10
    //   422: dload #12
    //   424: dload #14
    //   426: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   429: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   432: new net/minecraft/resources/ResourceLocation
    //   435: dup
    //   436: ldc 'jujutsucraft:flame_explode'
    //   438: invokespecial <init> : (Ljava/lang/String;)V
    //   441: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   446: checkcast net/minecraft/sounds/SoundEvent
    //   449: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   452: ldc2_w 2.0
    //   455: dload #40
    //   457: dmul
    //   458: d2f
    //   459: ldc 0.75
    //   461: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   464: goto -> 511
    //   467: aload #46
    //   469: dload #10
    //   471: dload #12
    //   473: dload #14
    //   475: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   478: new net/minecraft/resources/ResourceLocation
    //   481: dup
    //   482: ldc 'jujutsucraft:flame_explode'
    //   484: invokespecial <init> : (Ljava/lang/String;)V
    //   487: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   492: checkcast net/minecraft/sounds/SoundEvent
    //   495: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   498: ldc2_w 2.0
    //   501: dload #40
    //   503: dmul
    //   504: d2f
    //   505: ldc 0.75
    //   507: iconst_0
    //   508: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   511: aload #7
    //   513: instanceof net/minecraft/world/entity/LivingEntity
    //   516: ifeq -> 573
    //   519: aload #7
    //   521: checkcast net/minecraft/world/entity/LivingEntity
    //   524: astore #46
    //   526: aload #46
    //   528: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   531: invokevirtual m_5776_ : ()Z
    //   534: ifne -> 573
    //   537: aload #46
    //   539: new net/minecraft/world/effect/MobEffectInstance
    //   542: dup
    //   543: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   546: invokevirtual get : ()Ljava/lang/Object;
    //   549: checkcast net/minecraft/world/effect/MobEffect
    //   552: aload #7
    //   554: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   557: ldc 'COOLDOWN_TICKS'
    //   559: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   562: d2i
    //   563: iconst_0
    //   564: iconst_0
    //   565: iconst_0
    //   566: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   569: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   572: pop
    //   573: aload #7
    //   575: instanceof net/minecraft/world/entity/LivingEntity
    //   578: ifeq -> 619
    //   581: aload #7
    //   583: checkcast net/minecraft/world/entity/LivingEntity
    //   586: astore #46
    //   588: aload #46
    //   590: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   593: invokevirtual m_5776_ : ()Z
    //   596: ifne -> 619
    //   599: aload #46
    //   601: new net/minecraft/world/effect/MobEffectInstance
    //   604: dup
    //   605: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   608: iconst_4
    //   609: iconst_4
    //   610: iconst_0
    //   611: iconst_0
    //   612: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   615: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   618: pop
    //   619: aload #7
    //   621: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   624: ldc 'cnt1'
    //   626: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   629: ldc2_w 9.0
    //   632: dcmpl
    //   633: iflt -> 1147
    //   636: aload #7
    //   638: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   641: ldc 'cnt1'
    //   643: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   646: ldc2_w 10.0
    //   649: dcmpg
    //   650: ifgt -> 1147
    //   653: aload #7
    //   655: instanceof net/minecraft/world/entity/Mob
    //   658: ifeq -> 676
    //   661: aload #7
    //   663: checkcast net/minecraft/world/entity/Mob
    //   666: astore #46
    //   668: aload #46
    //   670: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   673: goto -> 677
    //   676: aconst_null
    //   677: instanceof net/minecraft/world/entity/LivingEntity
    //   680: ifeq -> 891
    //   683: aload #7
    //   685: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   688: ldc 'PRESS_Z'
    //   690: iconst_0
    //   691: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   694: aload #7
    //   696: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   699: ldc2_w 12.0
    //   702: dcmpl
    //   703: ifle -> 863
    //   706: aload #7
    //   708: instanceof net/minecraft/world/entity/Mob
    //   711: ifeq -> 729
    //   714: aload #7
    //   716: checkcast net/minecraft/world/entity/Mob
    //   719: astore #47
    //   721: aload #47
    //   723: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   726: goto -> 730
    //   729: aconst_null
    //   730: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   733: ldc 'skill'
    //   735: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   738: dconst_0
    //   739: dcmpl
    //   740: ifeq -> 852
    //   743: aload #7
    //   745: instanceof net/minecraft/world/entity/Mob
    //   748: ifeq -> 766
    //   751: aload #7
    //   753: checkcast net/minecraft/world/entity/Mob
    //   756: astore #48
    //   758: aload #48
    //   760: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   763: goto -> 767
    //   766: aconst_null
    //   767: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   770: ldc 'skill'
    //   772: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   775: dconst_0
    //   776: dcmpl
    //   777: ifeq -> 815
    //   780: aload #7
    //   782: instanceof net/minecraft/world/entity/Mob
    //   785: ifeq -> 803
    //   788: aload #7
    //   790: checkcast net/minecraft/world/entity/Mob
    //   793: astore #49
    //   795: aload #49
    //   797: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   800: goto -> 804
    //   803: aconst_null
    //   804: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   807: ldc 'attack'
    //   809: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   812: ifne -> 852
    //   815: aload #7
    //   817: instanceof net/minecraft/world/entity/Mob
    //   820: ifeq -> 838
    //   823: aload #7
    //   825: checkcast net/minecraft/world/entity/Mob
    //   828: astore #50
    //   830: aload #50
    //   832: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   835: goto -> 839
    //   838: aconst_null
    //   839: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   842: ldc 'Damage'
    //   844: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   847: dconst_0
    //   848: dcmpl
    //   849: ifne -> 863
    //   852: aload #7
    //   854: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   857: ldc 'PRESS_Z'
    //   859: iconst_1
    //   860: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   863: aload #7
    //   865: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   868: ldc 'cnt6'
    //   870: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   873: ldc2_w 5.0
    //   876: dcmpl
    //   877: iflt -> 891
    //   880: aload #7
    //   882: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   885: ldc 'PRESS_Z'
    //   887: iconst_0
    //   888: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   891: aload #7
    //   893: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   896: ldc 'PRESS_Z'
    //   898: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   901: ifeq -> 930
    //   904: aload #7
    //   906: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   909: ldc 'cnt1'
    //   911: aload #7
    //   913: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   916: ldc 'cnt1'
    //   918: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   921: ldc2_w 9.0
    //   924: invokestatic min : (DD)D
    //   927: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   930: aload #7
    //   932: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   935: ldc 'cnt6'
    //   937: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   940: ldc2_w 5.0
    //   943: dcmpg
    //   944: ifge -> 1034
    //   947: aload #7
    //   949: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   952: ldc 'cnt6'
    //   954: aload #7
    //   956: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   959: ldc 'cnt6'
    //   961: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   964: ldc2_w 0.1
    //   967: dadd
    //   968: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   971: aload #7
    //   973: instanceof net/minecraft/world/entity/player/Player
    //   976: ifeq -> 1111
    //   979: aload #7
    //   981: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   984: aconst_null
    //   985: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   988: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   991: dup
    //   992: invokespecial <init> : ()V
    //   995: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   998: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1001: getfield PlayerCursePowerChange : D
    //   1004: ldc2_w 2.0
    //   1007: dsub
    //   1008: dstore #46
    //   1010: aload #7
    //   1012: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1015: aconst_null
    //   1016: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1019: dload #46
    //   1021: aload #7
    //   1023: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1028: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1031: goto -> 1111
    //   1034: aload #7
    //   1036: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1039: ldc 'cnt6'
    //   1041: ldc2_w 5.0
    //   1044: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1047: aload #7
    //   1049: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1052: ldc 'cnt7'
    //   1054: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1057: dconst_0
    //   1058: dcmpl
    //   1059: ifne -> 1111
    //   1062: aload #7
    //   1064: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1067: ldc 'cnt7'
    //   1069: dconst_1
    //   1070: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1073: aload_0
    //   1074: instanceof net/minecraft/world/level/Level
    //   1077: ifeq -> 1111
    //   1080: aload_0
    //   1081: checkcast net/minecraft/world/level/Level
    //   1084: astore #46
    //   1086: aload #46
    //   1088: invokevirtual m_5776_ : ()Z
    //   1091: ifne -> 1111
    //   1094: aload #46
    //   1096: aconst_null
    //   1097: dload #10
    //   1099: dload #12
    //   1101: dload #14
    //   1103: fconst_0
    //   1104: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1107: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1110: pop
    //   1111: aload #7
    //   1113: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1116: ldc 'cnt6'
    //   1118: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1121: ldc2_w 5.0
    //   1124: dcmpl
    //   1125: iflt -> 1140
    //   1128: aload_0
    //   1129: aload #7
    //   1131: ldc2_w 10.0
    //   1134: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   1137: goto -> 1147
    //   1140: aload_0
    //   1141: aload #7
    //   1143: dconst_0
    //   1144: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   1147: aload_0
    //   1148: ldc2_w 4.0
    //   1151: dload #40
    //   1153: dmul
    //   1154: ldc2_w 90.0
    //   1157: ldc2_w 0.5
    //   1160: dload #40
    //   1162: dmul
    //   1163: ldc2_w 0.75
    //   1166: dload #40
    //   1168: dmul
    //   1169: dconst_1
    //   1170: dload #40
    //   1172: dmul
    //   1173: aload #7
    //   1175: invokevirtual m_20185_ : ()D
    //   1178: aload #7
    //   1180: invokevirtual m_20185_ : ()D
    //   1183: aload #7
    //   1185: invokevirtual m_20186_ : ()D
    //   1188: aload #7
    //   1190: invokevirtual m_20186_ : ()D
    //   1193: invokestatic random : ()D
    //   1196: dload #40
    //   1198: dmul
    //   1199: dadd
    //   1200: dconst_0
    //   1201: aload #7
    //   1203: invokevirtual m_20189_ : ()D
    //   1206: aload #7
    //   1208: invokevirtual m_20189_ : ()D
    //   1211: ldc_w 'jujutsucraft:particle_flame_purple'
    //   1214: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   1217: aload #7
    //   1219: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1222: ldc 'cnt1'
    //   1224: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1227: ldc2_w 5.0
    //   1230: dcmpg
    //   1231: ifgt -> 3394
    //   1234: aload_0
    //   1235: ldc2_w 8.0
    //   1238: dload #40
    //   1240: dmul
    //   1241: ldc2_w 90.0
    //   1244: dconst_0
    //   1245: dload #40
    //   1247: dmul
    //   1248: ldc2_w 8.0
    //   1251: dload #40
    //   1253: dmul
    //   1254: ldc2_w 4.0
    //   1257: dload #40
    //   1259: dmul
    //   1260: aload #7
    //   1262: invokevirtual m_20185_ : ()D
    //   1265: aload #7
    //   1267: invokevirtual m_20185_ : ()D
    //   1270: aload #7
    //   1272: invokevirtual m_20186_ : ()D
    //   1275: aload #7
    //   1277: invokevirtual m_20186_ : ()D
    //   1280: invokestatic random : ()D
    //   1283: dload #40
    //   1285: dmul
    //   1286: dadd
    //   1287: dconst_0
    //   1288: aload #7
    //   1290: invokevirtual m_20189_ : ()D
    //   1293: aload #7
    //   1295: invokevirtual m_20189_ : ()D
    //   1298: ldc_w 'jujutsucraft:particle_thunder_blue'
    //   1301: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   1304: goto -> 3394
    //   1307: aload #7
    //   1309: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1312: ldc 'cnt1'
    //   1314: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1317: ldc2_w 10.0
    //   1320: dcmpl
    //   1321: ifle -> 3394
    //   1324: aload #7
    //   1326: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1329: ldc 'cnt1'
    //   1331: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1334: ldc2_w 21.0
    //   1337: dcmpg
    //   1338: ifgt -> 2971
    //   1341: aload_0
    //   1342: instanceof net/minecraft/world/level/Level
    //   1345: ifeq -> 1454
    //   1348: aload_0
    //   1349: checkcast net/minecraft/world/level/Level
    //   1352: astore #46
    //   1354: aload #46
    //   1356: invokevirtual m_5776_ : ()Z
    //   1359: ifne -> 1411
    //   1362: aload #46
    //   1364: aconst_null
    //   1365: dload_1
    //   1366: dload_3
    //   1367: dload #5
    //   1369: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1372: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1375: new net/minecraft/resources/ResourceLocation
    //   1378: dup
    //   1379: ldc_w 'entity.lightning_bolt.thunder'
    //   1382: invokespecial <init> : (Ljava/lang/String;)V
    //   1385: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1390: checkcast net/minecraft/sounds/SoundEvent
    //   1393: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1396: ldc2_w 4.0
    //   1399: dload #40
    //   1401: dmul
    //   1402: d2f
    //   1403: ldc 0.5
    //   1405: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1408: goto -> 1454
    //   1411: aload #46
    //   1413: dload_1
    //   1414: dload_3
    //   1415: dload #5
    //   1417: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1420: new net/minecraft/resources/ResourceLocation
    //   1423: dup
    //   1424: ldc_w 'entity.lightning_bolt.thunder'
    //   1427: invokespecial <init> : (Ljava/lang/String;)V
    //   1430: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1435: checkcast net/minecraft/sounds/SoundEvent
    //   1438: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1441: ldc2_w 4.0
    //   1444: dload #40
    //   1446: dmul
    //   1447: d2f
    //   1448: ldc 0.5
    //   1450: iconst_0
    //   1451: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1454: aload #7
    //   1456: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1459: ldc 'cnt1'
    //   1461: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1464: ldc2_w 11.0
    //   1467: dcmpl
    //   1468: ifne -> 1829
    //   1471: aload_0
    //   1472: instanceof net/minecraft/world/level/Level
    //   1475: ifeq -> 1507
    //   1478: aload_0
    //   1479: checkcast net/minecraft/world/level/Level
    //   1482: astore #46
    //   1484: aload #46
    //   1486: invokevirtual m_5776_ : ()Z
    //   1489: ifne -> 1507
    //   1492: aload #46
    //   1494: aconst_null
    //   1495: dload_1
    //   1496: dload_3
    //   1497: dload #5
    //   1499: fconst_0
    //   1500: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1503: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1506: pop
    //   1507: aload #7
    //   1509: instanceof net/minecraft/world/entity/Mob
    //   1512: ifeq -> 1530
    //   1515: aload #7
    //   1517: checkcast net/minecraft/world/entity/Mob
    //   1520: astore #46
    //   1522: aload #46
    //   1524: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1527: goto -> 1531
    //   1530: aconst_null
    //   1531: instanceof net/minecraft/world/entity/LivingEntity
    //   1534: ifeq -> 1656
    //   1537: aload #7
    //   1539: instanceof net/minecraft/world/entity/Mob
    //   1542: ifeq -> 1560
    //   1545: aload #7
    //   1547: checkcast net/minecraft/world/entity/Mob
    //   1550: astore #47
    //   1552: aload #47
    //   1554: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1557: goto -> 1561
    //   1560: aconst_null
    //   1561: invokevirtual m_20185_ : ()D
    //   1564: aload #7
    //   1566: instanceof net/minecraft/world/entity/Mob
    //   1569: ifeq -> 1587
    //   1572: aload #7
    //   1574: checkcast net/minecraft/world/entity/Mob
    //   1577: astore #48
    //   1579: aload #48
    //   1581: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1584: goto -> 1588
    //   1587: aconst_null
    //   1588: invokevirtual m_20186_ : ()D
    //   1591: aload #7
    //   1593: instanceof net/minecraft/world/entity/Mob
    //   1596: ifeq -> 1614
    //   1599: aload #7
    //   1601: checkcast net/minecraft/world/entity/Mob
    //   1604: astore #47
    //   1606: aload #47
    //   1608: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1611: goto -> 1615
    //   1614: aconst_null
    //   1615: invokevirtual m_20206_ : ()F
    //   1618: f2d
    //   1619: ldc2_w 0.5
    //   1622: dmul
    //   1623: dadd
    //   1624: aload #7
    //   1626: instanceof net/minecraft/world/entity/Mob
    //   1629: ifeq -> 1647
    //   1632: aload #7
    //   1634: checkcast net/minecraft/world/entity/Mob
    //   1637: astore #47
    //   1639: aload #47
    //   1641: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1644: goto -> 1648
    //   1647: aconst_null
    //   1648: invokevirtual m_20189_ : ()D
    //   1651: aload #7
    //   1653: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1656: aload #7
    //   1658: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1661: ldc_w 'x_power'
    //   1664: aload #7
    //   1666: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1669: getfield f_82479_ : D
    //   1672: ldc2_w 3.0
    //   1675: dmul
    //   1676: dload #20
    //   1678: dmul
    //   1679: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1682: aload #7
    //   1684: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1687: ldc_w 'y_power'
    //   1690: aload #7
    //   1692: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1695: getfield f_82480_ : D
    //   1698: ldc2_w 3.0
    //   1701: dmul
    //   1702: dload #20
    //   1704: dmul
    //   1705: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1708: aload #7
    //   1710: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1713: ldc_w 'z_power'
    //   1716: aload #7
    //   1718: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1721: getfield f_82481_ : D
    //   1724: ldc2_w 3.0
    //   1727: dmul
    //   1728: dload #20
    //   1730: dmul
    //   1731: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1734: aload #7
    //   1736: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1739: ldc_w 'yaw'
    //   1742: aload #7
    //   1744: invokevirtual m_146908_ : ()F
    //   1747: f2d
    //   1748: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1751: aload #7
    //   1753: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1756: ldc_w 'pitch'
    //   1759: aload #7
    //   1761: invokevirtual m_146909_ : ()F
    //   1764: f2d
    //   1765: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1768: aload #7
    //   1770: instanceof net/minecraft/world/entity/LivingEntity
    //   1773: ifeq -> 1823
    //   1776: aload #7
    //   1778: checkcast net/minecraft/world/entity/LivingEntity
    //   1781: astore #46
    //   1783: aload #46
    //   1785: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1788: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1791: invokevirtual get : ()Ljava/lang/Object;
    //   1794: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1797: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1800: ifeq -> 1823
    //   1803: aload #46
    //   1805: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1808: invokevirtual get : ()Ljava/lang/Object;
    //   1811: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1814: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1817: ldc2_w 1706.0
    //   1820: invokevirtual m_22100_ : (D)V
    //   1823: aload_0
    //   1824: aload #7
    //   1826: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1829: aload #7
    //   1831: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1834: ldc_w 'x_power'
    //   1837: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1840: ldc2_w 2.0
    //   1843: dmul
    //   1844: dstore #24
    //   1846: aload #7
    //   1848: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1851: ldc_w 'y_power'
    //   1854: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1857: ldc2_w 2.0
    //   1860: dmul
    //   1861: dstore #26
    //   1863: aload #7
    //   1865: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1868: ldc_w 'z_power'
    //   1871: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1874: ldc2_w 2.0
    //   1877: dmul
    //   1878: dstore #28
    //   1880: aload #7
    //   1882: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1885: ldc 'cnt1'
    //   1887: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1890: ldc2_w 11.0
    //   1893: dcmpl
    //   1894: ifne -> 1911
    //   1897: aload #7
    //   1899: dload #24
    //   1901: dload #26
    //   1903: dload #28
    //   1905: invokestatic execute : (Lnet/minecraft/world/entity/Entity;DDD)V
    //   1908: goto -> 1929
    //   1911: aload #7
    //   1913: new net/minecraft/world/phys/Vec3
    //   1916: dup
    //   1917: dload #24
    //   1919: dload #26
    //   1921: dload #28
    //   1923: invokespecial <init> : (DDD)V
    //   1926: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1929: aload_0
    //   1930: aload #7
    //   1932: invokevirtual m_20185_ : ()D
    //   1935: aload #7
    //   1937: invokevirtual m_20186_ : ()D
    //   1940: aload #7
    //   1942: invokevirtual m_20189_ : ()D
    //   1945: aload #7
    //   1947: dload #24
    //   1949: dload #26
    //   1951: dload #28
    //   1953: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;DDD)V
    //   1956: dload #24
    //   1958: dload #24
    //   1960: dmul
    //   1961: dload #26
    //   1963: dload #26
    //   1965: dmul
    //   1966: dadd
    //   1967: dload #28
    //   1969: dload #28
    //   1971: dmul
    //   1972: dadd
    //   1973: invokestatic sqrt : (D)D
    //   1976: dstore #30
    //   1978: dload #30
    //   1980: dconst_0
    //   1981: dcmpl
    //   1982: ifeq -> 2006
    //   1985: dload #24
    //   1987: dload #30
    //   1989: ddiv
    //   1990: dstore #24
    //   1992: dload #26
    //   1994: dload #30
    //   1996: ddiv
    //   1997: dstore #26
    //   1999: dload #28
    //   2001: dload #30
    //   2003: ddiv
    //   2004: dstore #28
    //   2006: aload #7
    //   2008: invokevirtual m_20185_ : ()D
    //   2011: dstore #10
    //   2013: aload #7
    //   2015: invokevirtual m_20186_ : ()D
    //   2018: dstore #12
    //   2020: aload #7
    //   2022: invokevirtual m_20189_ : ()D
    //   2025: dstore #14
    //   2027: aload #7
    //   2029: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2032: ldc_w 'x_knockback'
    //   2035: aload #7
    //   2037: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2040: ldc_w 'x_power'
    //   2043: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2046: dconst_1
    //   2047: dmul
    //   2048: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2051: aload #7
    //   2053: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2056: ldc_w 'y_knockback'
    //   2059: aload #7
    //   2061: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2064: ldc_w 'y_power'
    //   2067: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2070: dconst_1
    //   2071: dmul
    //   2072: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2075: aload #7
    //   2077: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2080: ldc_w 'z_knockback'
    //   2083: aload #7
    //   2085: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2088: ldc_w 'z_power'
    //   2091: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2094: dconst_1
    //   2095: dmul
    //   2096: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2099: iconst_0
    //   2100: istore #46
    //   2102: iload #46
    //   2104: dload #30
    //   2106: dconst_1
    //   2107: invokestatic max : (DD)D
    //   2110: d2i
    //   2111: if_icmpge -> 2482
    //   2114: iconst_0
    //   2115: istore #47
    //   2117: iload #47
    //   2119: ldc2_w 6.0
    //   2122: dload #40
    //   2124: dmul
    //   2125: d2i
    //   2126: if_icmpge -> 2282
    //   2129: aload_0
    //   2130: dconst_1
    //   2131: aload #7
    //   2133: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2136: ldc_w 'pitch'
    //   2139: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2142: dconst_0
    //   2143: dload #40
    //   2145: dmul
    //   2146: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2149: dconst_0
    //   2150: ldc2_w 2.0
    //   2153: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2156: dload #40
    //   2158: dmul
    //   2159: ldc2_w 8.0
    //   2162: aload #7
    //   2164: invokevirtual m_20185_ : ()D
    //   2167: aload #7
    //   2169: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2172: ldc_w 'x_power'
    //   2175: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2178: dload #40
    //   2180: dmul
    //   2181: dadd
    //   2182: aload #7
    //   2184: invokevirtual m_20185_ : ()D
    //   2187: aload #7
    //   2189: invokevirtual m_20186_ : ()D
    //   2192: aload #7
    //   2194: invokevirtual m_20206_ : ()F
    //   2197: f2d
    //   2198: ldc2_w 0.5
    //   2201: dmul
    //   2202: dadd
    //   2203: aload #7
    //   2205: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2208: ldc_w 'y_power'
    //   2211: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2214: dload #40
    //   2216: dmul
    //   2217: dadd
    //   2218: aload #7
    //   2220: invokevirtual m_20186_ : ()D
    //   2223: aload #7
    //   2225: invokevirtual m_20206_ : ()F
    //   2228: f2d
    //   2229: ldc2_w 0.5
    //   2232: dmul
    //   2233: dadd
    //   2234: aload #7
    //   2236: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2239: ldc_w 'yaw'
    //   2242: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2245: aload #7
    //   2247: invokevirtual m_20189_ : ()D
    //   2250: aload #7
    //   2252: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2255: ldc_w 'z_power'
    //   2258: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2261: dload #40
    //   2263: dmul
    //   2264: dadd
    //   2265: aload #7
    //   2267: invokevirtual m_20189_ : ()D
    //   2270: ldc_w 'jujutsucraft:particle_flame_purple'
    //   2273: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2276: iinc #47, 1
    //   2279: goto -> 2117
    //   2282: iload #8
    //   2284: ifne -> 2447
    //   2287: aload #7
    //   2289: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2292: ldc 'Damage'
    //   2294: ldc2_w 25.0
    //   2297: aload #7
    //   2299: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2302: ldc 'cnt1'
    //   2304: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2307: ldc2_w 0.01
    //   2310: dmul
    //   2311: dadd
    //   2312: dload #20
    //   2314: dmul
    //   2315: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2318: aload #7
    //   2320: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2323: ldc_w 'Range'
    //   2326: ldc2_w 10.0
    //   2329: dload #40
    //   2331: dmul
    //   2332: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2335: aload #7
    //   2337: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2340: ldc_w 'knockback'
    //   2343: dconst_1
    //   2344: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2347: aload #7
    //   2349: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2352: ldc_w 'effect'
    //   2355: ldc2_w 5.0
    //   2358: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2361: aload #7
    //   2363: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2366: ldc 'attack'
    //   2368: iconst_1
    //   2369: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2372: aload_0
    //   2373: dload #10
    //   2375: dload #12
    //   2377: aload #7
    //   2379: invokevirtual m_20206_ : ()F
    //   2382: f2d
    //   2383: ldc2_w 0.5
    //   2386: dmul
    //   2387: dadd
    //   2388: dload #14
    //   2390: aload #7
    //   2392: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2395: aload #7
    //   2397: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2400: ldc_w 'Range'
    //   2403: ldc2_w 10.0
    //   2406: dload #40
    //   2408: dmul
    //   2409: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2412: aload #7
    //   2414: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2417: ldc_w 'knockback'
    //   2420: dconst_1
    //   2421: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2424: aload_0
    //   2425: dload #10
    //   2427: dload #12
    //   2429: aload #7
    //   2431: invokevirtual m_20206_ : ()F
    //   2434: f2d
    //   2435: ldc2_w 0.5
    //   2438: dmul
    //   2439: dadd
    //   2440: dload #14
    //   2442: aload #7
    //   2444: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2447: iload #8
    //   2449: ifeq -> 2455
    //   2452: goto -> 2482
    //   2455: dload #10
    //   2457: dload #24
    //   2459: dadd
    //   2460: dstore #10
    //   2462: dload #12
    //   2464: dload #26
    //   2466: dadd
    //   2467: dstore #12
    //   2469: dload #14
    //   2471: dload #28
    //   2473: dadd
    //   2474: dstore #14
    //   2476: iinc #46, 1
    //   2479: goto -> 2102
    //   2482: aload #7
    //   2484: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2487: ldc_w 'x_knockback'
    //   2490: dconst_0
    //   2491: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2494: aload #7
    //   2496: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2499: ldc_w 'y_knockback'
    //   2502: dconst_0
    //   2503: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2506: aload #7
    //   2508: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2511: ldc_w 'z_knockback'
    //   2514: dconst_0
    //   2515: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2518: aload #7
    //   2520: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2523: ldc 'attack'
    //   2525: iconst_1
    //   2526: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2529: iload #8
    //   2531: ifeq -> 2767
    //   2534: dload #38
    //   2536: invokestatic round : (D)J
    //   2539: lconst_1
    //   2540: lcmp
    //   2541: iflt -> 2764
    //   2544: aload #7
    //   2546: invokevirtual m_20185_ : ()D
    //   2549: dstore #10
    //   2551: aload #7
    //   2553: invokevirtual m_20186_ : ()D
    //   2556: dstore #12
    //   2558: aload #7
    //   2560: invokevirtual m_20189_ : ()D
    //   2563: dstore #14
    //   2565: iconst_0
    //   2566: istore #46
    //   2568: iload #46
    //   2570: dload #38
    //   2572: invokestatic round : (D)J
    //   2575: l2i
    //   2576: if_icmpge -> 2710
    //   2579: iconst_1
    //   2580: istore #8
    //   2582: aload_0
    //   2583: dload #10
    //   2585: dload #24
    //   2587: dadd
    //   2588: dload #12
    //   2590: dload #14
    //   2592: aload #7
    //   2594: invokevirtual m_20206_ : ()F
    //   2597: f2d
    //   2598: aload #7
    //   2600: invokevirtual m_20205_ : ()F
    //   2603: f2d
    //   2604: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2607: ifne -> 2620
    //   2610: iconst_0
    //   2611: istore #8
    //   2613: dload #10
    //   2615: dload #24
    //   2617: dadd
    //   2618: dstore #10
    //   2620: aload_0
    //   2621: dload #10
    //   2623: dload #12
    //   2625: dload #26
    //   2627: dadd
    //   2628: dload #14
    //   2630: aload #7
    //   2632: invokevirtual m_20206_ : ()F
    //   2635: f2d
    //   2636: aload #7
    //   2638: invokevirtual m_20205_ : ()F
    //   2641: f2d
    //   2642: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2645: ifne -> 2658
    //   2648: iconst_0
    //   2649: istore #8
    //   2651: dload #12
    //   2653: dload #26
    //   2655: dadd
    //   2656: dstore #12
    //   2658: aload_0
    //   2659: dload #10
    //   2661: dload #12
    //   2663: dload #14
    //   2665: dload #28
    //   2667: dadd
    //   2668: aload #7
    //   2670: invokevirtual m_20206_ : ()F
    //   2673: f2d
    //   2674: aload #7
    //   2676: invokevirtual m_20205_ : ()F
    //   2679: f2d
    //   2680: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2683: ifne -> 2696
    //   2686: iconst_0
    //   2687: istore #8
    //   2689: dload #14
    //   2691: dload #28
    //   2693: dadd
    //   2694: dstore #14
    //   2696: iload #8
    //   2698: ifeq -> 2704
    //   2701: goto -> 2710
    //   2704: iinc #46, 1
    //   2707: goto -> 2568
    //   2710: aload #7
    //   2712: astore #46
    //   2714: aload #46
    //   2716: dload #10
    //   2718: dload #12
    //   2720: dload #14
    //   2722: invokevirtual m_6021_ : (DDD)V
    //   2725: aload #46
    //   2727: instanceof net/minecraft/server/level/ServerPlayer
    //   2730: ifeq -> 2764
    //   2733: aload #46
    //   2735: checkcast net/minecraft/server/level/ServerPlayer
    //   2738: astore #47
    //   2740: aload #47
    //   2742: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2745: dload #10
    //   2747: dload #12
    //   2749: dload #14
    //   2751: aload #46
    //   2753: invokevirtual m_146908_ : ()F
    //   2756: aload #46
    //   2758: invokevirtual m_146909_ : ()F
    //   2761: invokevirtual m_9774_ : (DDDFF)V
    //   2764: iconst_1
    //   2765: istore #8
    //   2767: iload #8
    //   2769: ifne -> 2789
    //   2772: aload #7
    //   2774: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2777: ldc 'cnt1'
    //   2779: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2782: ldc2_w 21.0
    //   2785: dcmpl
    //   2786: iflt -> 2826
    //   2789: aload #7
    //   2791: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2794: ldc 'cnt1'
    //   2796: ldc2_w 21.0
    //   2799: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2802: aload #7
    //   2804: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2807: ldc 'cnt6'
    //   2809: aload #7
    //   2811: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2814: ldc 'cnt6'
    //   2816: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2819: ldc2_w 5.0
    //   2822: dadd
    //   2823: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2826: aload_0
    //   2827: ldc2_w 36.0
    //   2830: dload #40
    //   2832: dmul
    //   2833: aload #7
    //   2835: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2838: ldc_w 'pitch'
    //   2841: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2844: dconst_0
    //   2845: dload #40
    //   2847: dmul
    //   2848: ldc2_w 2.0
    //   2851: dload #40
    //   2853: dmul
    //   2854: ldc2_w 4.0
    //   2857: aload #7
    //   2859: invokevirtual m_20185_ : ()D
    //   2862: aload #7
    //   2864: invokevirtual m_20185_ : ()D
    //   2867: aload #7
    //   2869: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2872: ldc_w 'x_power'
    //   2875: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2878: dload #40
    //   2880: dmul
    //   2881: dsub
    //   2882: aload #7
    //   2884: invokevirtual m_20186_ : ()D
    //   2887: aload #7
    //   2889: invokevirtual m_20206_ : ()F
    //   2892: f2d
    //   2893: ldc2_w 0.5
    //   2896: dmul
    //   2897: dadd
    //   2898: aload #7
    //   2900: invokevirtual m_20186_ : ()D
    //   2903: aload #7
    //   2905: invokevirtual m_20206_ : ()F
    //   2908: f2d
    //   2909: ldc2_w 0.5
    //   2912: dmul
    //   2913: dadd
    //   2914: aload #7
    //   2916: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2919: ldc_w 'y_power'
    //   2922: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2925: dload #40
    //   2927: dmul
    //   2928: dsub
    //   2929: aload #7
    //   2931: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2934: ldc_w 'yaw'
    //   2937: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2940: aload #7
    //   2942: invokevirtual m_20189_ : ()D
    //   2945: aload #7
    //   2947: invokevirtual m_20189_ : ()D
    //   2950: aload #7
    //   2952: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2955: ldc_w 'z_power'
    //   2958: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2961: dload #40
    //   2963: dmul
    //   2964: dsub
    //   2965: ldc_w 'jujutsucraft:particle_thunder_blue'
    //   2968: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2971: aload #7
    //   2973: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2976: ldc 'cnt1'
    //   2978: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2981: ldc2_w 21.0
    //   2984: dcmpl
    //   2985: iflt -> 3394
    //   2988: aload #7
    //   2990: instanceof net/minecraft/world/entity/LivingEntity
    //   2993: ifeq -> 3035
    //   2996: aload #7
    //   2998: checkcast net/minecraft/world/entity/LivingEntity
    //   3001: astore #46
    //   3003: aload #46
    //   3005: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3008: invokevirtual m_5776_ : ()Z
    //   3011: ifne -> 3035
    //   3014: aload #46
    //   3016: new net/minecraft/world/effect/MobEffectInstance
    //   3019: dup
    //   3020: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   3023: iconst_2
    //   3024: bipush #9
    //   3026: iconst_0
    //   3027: iconst_0
    //   3028: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   3031: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   3034: pop
    //   3035: aload #7
    //   3037: new net/minecraft/world/phys/Vec3
    //   3040: dup
    //   3041: dconst_0
    //   3042: dconst_0
    //   3043: dconst_0
    //   3044: invokespecial <init> : (DDD)V
    //   3047: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   3050: aload #7
    //   3052: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3055: ldc 'cnt1'
    //   3057: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3060: ldc2_w 21.0
    //   3063: dcmpl
    //   3064: ifne -> 3366
    //   3067: aload #7
    //   3069: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3072: ldc 'cnt1'
    //   3074: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3077: dstore #44
    //   3079: aload #7
    //   3081: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3084: ldc_w 'cnt2'
    //   3087: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3090: dstore #42
    //   3092: aload #7
    //   3094: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3097: ldc 'cnt1'
    //   3099: ldc2_w 9.0
    //   3102: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3105: aload #7
    //   3107: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3110: ldc_w 'cnt2'
    //   3113: dconst_0
    //   3114: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3117: aload #7
    //   3119: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3122: ldc_w 'x_knockback'
    //   3125: aload #7
    //   3127: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3130: ldc_w 'x_power'
    //   3133: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3136: dconst_1
    //   3137: dmul
    //   3138: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3141: aload #7
    //   3143: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3146: ldc_w 'y_knockback'
    //   3149: aload #7
    //   3151: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3154: ldc_w 'y_power'
    //   3157: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3160: dconst_1
    //   3161: dmul
    //   3162: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3165: aload #7
    //   3167: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3170: ldc_w 'z_knockback'
    //   3173: aload #7
    //   3175: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3178: ldc_w 'z_power'
    //   3181: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3184: dconst_1
    //   3185: dmul
    //   3186: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3189: aload #7
    //   3191: instanceof net/minecraft/world/entity/LivingEntity
    //   3194: ifeq -> 3242
    //   3197: aload #7
    //   3199: checkcast net/minecraft/world/entity/LivingEntity
    //   3202: astore #46
    //   3204: aload #46
    //   3206: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3209: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   3212: invokevirtual get : ()Ljava/lang/Object;
    //   3215: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3218: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3221: ifeq -> 3242
    //   3224: aload #46
    //   3226: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   3229: invokevirtual get : ()Ljava/lang/Object;
    //   3232: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3235: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3238: dconst_1
    //   3239: invokevirtual m_22100_ : (D)V
    //   3242: aload_0
    //   3243: dload_1
    //   3244: dload_3
    //   3245: dload #5
    //   3247: aload #7
    //   3249: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3252: aload #7
    //   3254: instanceof net/minecraft/world/entity/LivingEntity
    //   3257: ifeq -> 3305
    //   3260: aload #7
    //   3262: checkcast net/minecraft/world/entity/LivingEntity
    //   3265: astore #46
    //   3267: aload #46
    //   3269: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3272: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   3275: invokevirtual get : ()Ljava/lang/Object;
    //   3278: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3281: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3284: ifeq -> 3305
    //   3287: aload #46
    //   3289: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   3292: invokevirtual get : ()Ljava/lang/Object;
    //   3295: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3298: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3301: dconst_0
    //   3302: invokevirtual m_22100_ : (D)V
    //   3305: aload #7
    //   3307: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3310: ldc 'cnt1'
    //   3312: dload #44
    //   3314: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3317: aload #7
    //   3319: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3322: ldc_w 'cnt2'
    //   3325: dload #42
    //   3327: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3330: aload #7
    //   3332: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3335: ldc_w 'x_knockback'
    //   3338: dconst_0
    //   3339: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3342: aload #7
    //   3344: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3347: ldc_w 'y_knockback'
    //   3350: dconst_0
    //   3351: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3354: aload #7
    //   3356: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3359: ldc_w 'z_knockback'
    //   3362: dconst_0
    //   3363: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3366: aload #7
    //   3368: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3371: ldc 'cnt1'
    //   3373: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3376: ldc2_w 35.0
    //   3379: dcmpl
    //   3380: ifle -> 3394
    //   3383: aload #7
    //   3385: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3388: ldc 'skill'
    //   3390: dconst_0
    //   3391: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3394: aload #7
    //   3396: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3399: ldc 'attack'
    //   3401: iconst_1
    //   3402: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3405: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #27	-> 0
    //   #28	-> 5
    //   #29	-> 6
    //   #30	-> 9
    //   #31	-> 12
    //   #32	-> 15
    //   #33	-> 18
    //   #34	-> 21
    //   #35	-> 24
    //   #36	-> 27
    //   #37	-> 30
    //   #38	-> 33
    //   #39	-> 36
    //   #40	-> 39
    //   #41	-> 42
    //   #42	-> 45
    //   #43	-> 48
    //   #44	-> 51
    //   #45	-> 54
    //   #46	-> 57
    //   #47	-> 60
    //   #48	-> 63
    //   #49	-> 66
    //   #50	-> 84
    //   #51	-> 91
    //   #52	-> 98
    //   #53	-> 105
    //   #54	-> 112
    //   #55	-> 134
    //   #56	-> 151
    //   #57	-> 166
    //   #58	-> 179
    //   #59	-> 187
    //   #61	-> 237
    //   #64	-> 281
    //   #65	-> 294
    //   #66	-> 302
    //   #68	-> 352
    //   #71	-> 396
    //   #72	-> 409
    //   #73	-> 417
    //   #75	-> 467
    //   #79	-> 511
    //   #80	-> 537
    //   #81	-> 573
    //   #82	-> 599
    //   #83	-> 619
    //   #84	-> 653
    //   #85	-> 683
    //   #86	-> 694
    //   #87	-> 706
    //   #88	-> 743
    //   #89	-> 780
    //   #90	-> 815
    //   #91	-> 852
    //   #94	-> 863
    //   #95	-> 880
    //   #98	-> 891
    //   #99	-> 904
    //   #101	-> 930
    //   #102	-> 947
    //   #103	-> 971
    //   #105	-> 979
    //   #106	-> 1010
    //   #110	-> 1031
    //   #113	-> 1034
    //   #114	-> 1047
    //   #115	-> 1062
    //   #116	-> 1073
    //   #117	-> 1094
    //   #120	-> 1111
    //   #121	-> 1128
    //   #123	-> 1140
    //   #126	-> 1147
    //   #128	-> 1217
    //   #129	-> 1234
    //   #132	-> 1307
    //   #133	-> 1324
    //   #134	-> 1341
    //   #135	-> 1354
    //   #136	-> 1362
    //   #138	-> 1411
    //   #141	-> 1454
    //   #142	-> 1471
    //   #143	-> 1492
    //   #144	-> 1507
    //   #145	-> 1537
    //   #146	-> 1564
    //   #147	-> 1624
    //   #145	-> 1653
    //   #149	-> 1656
    //   #150	-> 1682
    //   #151	-> 1708
    //   #152	-> 1734
    //   #153	-> 1751
    //   #154	-> 1768
    //   #155	-> 1803
    //   #156	-> 1823
    //   #158	-> 1829
    //   #159	-> 1846
    //   #160	-> 1863
    //   #161	-> 1880
    //   #162	-> 1897
    //   #164	-> 1911
    //   #166	-> 1929
    //   #167	-> 1956
    //   #168	-> 1978
    //   #169	-> 1985
    //   #170	-> 1992
    //   #171	-> 1999
    //   #173	-> 2006
    //   #174	-> 2013
    //   #175	-> 2020
    //   #176	-> 2027
    //   #177	-> 2051
    //   #178	-> 2075
    //   #179	-> 2099
    //   #180	-> 2114
    //   #181	-> 2129
    //   #182	-> 2164
    //   #183	-> 2220
    //   #181	-> 2273
    //   #180	-> 2276
    //   #185	-> 2282
    //   #186	-> 2287
    //   #187	-> 2318
    //   #188	-> 2335
    //   #189	-> 2347
    //   #190	-> 2361
    //   #191	-> 2372
    //   #192	-> 2395
    //   #193	-> 2412
    //   #194	-> 2424
    //   #196	-> 2447
    //   #197	-> 2452
    //   #199	-> 2455
    //   #200	-> 2462
    //   #201	-> 2469
    //   #179	-> 2476
    //   #203	-> 2482
    //   #204	-> 2494
    //   #205	-> 2506
    //   #206	-> 2518
    //   #207	-> 2529
    //   #208	-> 2534
    //   #209	-> 2544
    //   #210	-> 2551
    //   #211	-> 2558
    //   #212	-> 2565
    //   #213	-> 2579
    //   #214	-> 2582
    //   #215	-> 2610
    //   #216	-> 2613
    //   #218	-> 2620
    //   #219	-> 2648
    //   #220	-> 2651
    //   #222	-> 2658
    //   #223	-> 2686
    //   #224	-> 2689
    //   #226	-> 2696
    //   #227	-> 2701
    //   #212	-> 2704
    //   #231	-> 2710
    //   #232	-> 2714
    //   #233	-> 2725
    //   #234	-> 2740
    //   #237	-> 2764
    //   #239	-> 2767
    //   #240	-> 2789
    //   #241	-> 2802
    //   #243	-> 2826
    //   #244	-> 2884
    //   #245	-> 2947
    //   #243	-> 2968
    //   #247	-> 2971
    //   #248	-> 2988
    //   #249	-> 3014
    //   #250	-> 3035
    //   #251	-> 3050
    //   #252	-> 3067
    //   #253	-> 3079
    //   #254	-> 3092
    //   #255	-> 3105
    //   #256	-> 3117
    //   #257	-> 3141
    //   #258	-> 3165
    //   #260	-> 3189
    //   #261	-> 3224
    //   #262	-> 3242
    //   #263	-> 3252
    //   #264	-> 3287
    //   #266	-> 3305
    //   #267	-> 3317
    //   #268	-> 3330
    //   #269	-> 3342
    //   #270	-> 3354
    //   #272	-> 3366
    //   #273	-> 3383
    //   #277	-> 3394
    //   #278	-> 3405
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   179	102	46	_level	Lnet/minecraft/world/level/Level;
    //   294	102	46	_level	Lnet/minecraft/world/level/Level;
    //   409	102	46	_level	Lnet/minecraft/world/level/Level;
    //   526	47	46	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   588	31	46	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   668	8	46	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   721	8	47	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   758	8	48	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   795	8	49	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   830	8	50	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1010	21	46	_setval	D
    //   1086	25	46	_level	Lnet/minecraft/world/level/Level;
    //   1354	100	46	_level	Lnet/minecraft/world/level/Level;
    //   1484	23	46	_level	Lnet/minecraft/world/level/Level;
    //   1522	8	46	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1552	8	47	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1579	8	48	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1606	8	47	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1639	8	47	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1783	40	46	_livingEntity80	Lnet/minecraft/world/entity/LivingEntity;
    //   2117	165	47	index1	I
    //   2102	380	46	index0	I
    //   2568	142	46	index2	I
    //   2740	24	47	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2714	50	46	_ent	Lnet/minecraft/world/entity/Entity;
    //   3003	32	46	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3204	38	46	_livingEntity167	Lnet/minecraft/world/entity/LivingEntity;
    //   3267	38	46	_livingEntity168	Lnet/minecraft/world/entity/LivingEntity;
    //   0	3406	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3406	1	x	D
    //   0	3406	3	y	D
    //   0	3406	5	z	D
    //   0	3406	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	3397	8	logic_a	Z
    //   12	3394	9	SUCCESS	Z
    //   15	3391	10	x_pos	D
    //   18	3388	12	y_pos	D
    //   21	3385	14	z_pos	D
    //   24	3382	16	yaw	D
    //   27	3379	18	picth	D
    //   30	3376	20	CNT6	D
    //   33	3373	22	tick	D
    //   36	3370	24	x_power	D
    //   39	3367	26	y_power	D
    //   42	3364	28	z_power	D
    //   45	3361	30	dis	D
    //   48	3358	32	HP	D
    //   51	3355	34	rnd	D
    //   54	3352	36	strength	D
    //   57	3349	38	distance	D
    //   60	3346	40	range	D
    //   63	3343	42	old_cnt2	D
    //   66	3340	44	old_cnt1	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillKashimoKickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */