package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueAhProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: dconst_0
    //   10: dstore #9
    //   12: dconst_0
    //   13: dstore #11
    //   15: dconst_0
    //   16: dstore #13
    //   18: dconst_0
    //   19: dstore #15
    //   21: dconst_0
    //   22: dstore #17
    //   24: dconst_0
    //   25: dstore #19
    //   27: dconst_0
    //   28: dstore #21
    //   30: dconst_0
    //   31: dstore #23
    //   33: dconst_0
    //   34: dstore #25
    //   36: dconst_0
    //   37: dstore #27
    //   39: dconst_0
    //   40: dstore #29
    //   42: dconst_0
    //   43: dstore #31
    //   45: dconst_0
    //   46: dstore #33
    //   48: dconst_0
    //   49: dstore #35
    //   51: dconst_0
    //   52: dstore #37
    //   54: dconst_0
    //   55: dstore #39
    //   57: dconst_0
    //   58: dstore #41
    //   60: dconst_0
    //   61: dstore #43
    //   63: dconst_0
    //   64: dstore #45
    //   66: dconst_0
    //   67: dstore #47
    //   69: dconst_1
    //   70: aload #7
    //   72: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   75: ldc 'cnt6'
    //   77: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   80: ldc2_w 0.1
    //   83: dmul
    //   84: dadd
    //   85: dstore #27
    //   87: aload #7
    //   89: invokevirtual m_146908_ : ()F
    //   92: ldc 90.0
    //   94: fadd
    //   95: f2d
    //   96: invokestatic toRadians : (D)D
    //   99: dstore #33
    //   101: aload #7
    //   103: invokevirtual m_146909_ : ()F
    //   106: f2d
    //   107: invokestatic toRadians : (D)D
    //   110: dstore #31
    //   112: fconst_1
    //   113: aload #7
    //   115: invokevirtual m_20205_ : ()F
    //   118: fadd
    //   119: f2d
    //   120: dstore #29
    //   122: aload #7
    //   124: invokevirtual m_20185_ : ()D
    //   127: dload #33
    //   129: invokestatic cos : (D)D
    //   132: dload #31
    //   134: invokestatic cos : (D)D
    //   137: dmul
    //   138: dload #29
    //   140: dmul
    //   141: dadd
    //   142: dstore #9
    //   144: aload #7
    //   146: invokevirtual m_20186_ : ()D
    //   149: aload #7
    //   151: invokevirtual m_20206_ : ()F
    //   154: f2d
    //   155: ldc2_w 0.75
    //   158: dmul
    //   159: dadd
    //   160: dload #31
    //   162: invokestatic sin : (D)D
    //   165: ldc2_w -1.0
    //   168: dmul
    //   169: dload #29
    //   171: dmul
    //   172: dadd
    //   173: dstore #11
    //   175: aload #7
    //   177: invokevirtual m_20189_ : ()D
    //   180: dload #33
    //   182: invokestatic sin : (D)D
    //   185: dload #31
    //   187: invokestatic cos : (D)D
    //   190: dmul
    //   191: dload #29
    //   193: dmul
    //   194: dadd
    //   195: dstore #13
    //   197: aload #7
    //   199: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   202: ldc 'cnt2'
    //   204: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   207: ldc2_w 10.0
    //   210: dcmpg
    //   211: ifge -> 1020
    //   214: aload #7
    //   216: instanceof net/minecraft/world/entity/LivingEntity
    //   219: ifeq -> 269
    //   222: aload #7
    //   224: checkcast net/minecraft/world/entity/LivingEntity
    //   227: astore #49
    //   229: aload #49
    //   231: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   234: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   237: invokevirtual get : ()Ljava/lang/Object;
    //   240: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   243: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   246: ifeq -> 269
    //   249: aload #49
    //   251: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   254: invokevirtual get : ()Ljava/lang/Object;
    //   257: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   260: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   263: ldc2_w -19.0
    //   266: invokevirtual m_22100_ : (D)V
    //   269: aload #7
    //   271: instanceof net/minecraft/world/entity/LivingEntity
    //   274: ifeq -> 322
    //   277: aload #7
    //   279: checkcast net/minecraft/world/entity/LivingEntity
    //   282: astore #49
    //   284: aload #49
    //   286: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   289: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   292: invokevirtual get : ()Ljava/lang/Object;
    //   295: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   298: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   301: ifeq -> 322
    //   304: aload #49
    //   306: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   309: invokevirtual get : ()Ljava/lang/Object;
    //   312: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   315: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   318: dconst_0
    //   319: invokevirtual m_22100_ : (D)V
    //   322: aload_0
    //   323: aload #7
    //   325: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   328: aload #7
    //   330: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   333: ldc 'cnt2'
    //   335: aload #7
    //   337: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   340: ldc 'cnt2'
    //   342: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   345: dconst_1
    //   346: dadd
    //   347: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   350: aload #7
    //   352: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   355: ldc 'cnt2'
    //   357: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   360: dconst_1
    //   361: dcmpl
    //   362: ifne -> 462
    //   365: aload_0
    //   366: instanceof net/minecraft/world/level/Level
    //   369: ifeq -> 462
    //   372: aload_0
    //   373: checkcast net/minecraft/world/level/Level
    //   376: astore #49
    //   378: aload #49
    //   380: invokevirtual m_5776_ : ()Z
    //   383: ifne -> 427
    //   386: aload #49
    //   388: aconst_null
    //   389: dload_1
    //   390: dload_3
    //   391: dload #5
    //   393: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   396: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   399: new net/minecraft/resources/ResourceLocation
    //   402: dup
    //   403: ldc 'entity.player.breath'
    //   405: invokespecial <init> : (Ljava/lang/String;)V
    //   408: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   413: checkcast net/minecraft/sounds/SoundEvent
    //   416: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   419: fconst_2
    //   420: fconst_1
    //   421: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   424: goto -> 462
    //   427: aload #49
    //   429: dload_1
    //   430: dload_3
    //   431: dload #5
    //   433: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   436: new net/minecraft/resources/ResourceLocation
    //   439: dup
    //   440: ldc 'entity.player.breath'
    //   442: invokespecial <init> : (Ljava/lang/String;)V
    //   445: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   450: checkcast net/minecraft/sounds/SoundEvent
    //   453: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   456: fconst_2
    //   457: fconst_1
    //   458: iconst_0
    //   459: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   462: aload #7
    //   464: instanceof net/minecraft/world/entity/LivingEntity
    //   467: ifeq -> 509
    //   470: aload #7
    //   472: checkcast net/minecraft/world/entity/LivingEntity
    //   475: astore #49
    //   477: aload #49
    //   479: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   482: invokevirtual m_5776_ : ()Z
    //   485: ifne -> 509
    //   488: aload #49
    //   490: new net/minecraft/world/effect/MobEffectInstance
    //   493: dup
    //   494: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   497: bipush #10
    //   499: iconst_5
    //   500: iconst_0
    //   501: iconst_0
    //   502: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   505: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   508: pop
    //   509: aload #7
    //   511: instanceof net/minecraft/world/entity/LivingEntity
    //   514: ifeq -> 571
    //   517: aload #7
    //   519: checkcast net/minecraft/world/entity/LivingEntity
    //   522: astore #49
    //   524: aload #49
    //   526: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   529: invokevirtual m_5776_ : ()Z
    //   532: ifne -> 571
    //   535: aload #49
    //   537: new net/minecraft/world/effect/MobEffectInstance
    //   540: dup
    //   541: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   544: invokevirtual get : ()Ljava/lang/Object;
    //   547: checkcast net/minecraft/world/effect/MobEffect
    //   550: aload #7
    //   552: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   555: ldc 'COOLDOWN_TICKS'
    //   557: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   560: d2i
    //   561: iconst_0
    //   562: iconst_0
    //   563: iconst_0
    //   564: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   567: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   570: pop
    //   571: aload #7
    //   573: instanceof net/minecraft/world/entity/Mob
    //   576: ifeq -> 594
    //   579: aload #7
    //   581: checkcast net/minecraft/world/entity/Mob
    //   584: astore #49
    //   586: aload #49
    //   588: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   591: goto -> 595
    //   594: aconst_null
    //   595: instanceof net/minecraft/world/entity/LivingEntity
    //   598: ifeq -> 809
    //   601: aload #7
    //   603: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   606: ldc 'PRESS_Z'
    //   608: iconst_0
    //   609: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   612: aload #7
    //   614: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   617: ldc2_w 8.0
    //   620: dcmpl
    //   621: ifle -> 781
    //   624: aload #7
    //   626: instanceof net/minecraft/world/entity/Mob
    //   629: ifeq -> 647
    //   632: aload #7
    //   634: checkcast net/minecraft/world/entity/Mob
    //   637: astore #50
    //   639: aload #50
    //   641: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   644: goto -> 648
    //   647: aconst_null
    //   648: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   651: ldc 'skill'
    //   653: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   656: dconst_0
    //   657: dcmpl
    //   658: ifeq -> 770
    //   661: aload #7
    //   663: instanceof net/minecraft/world/entity/Mob
    //   666: ifeq -> 684
    //   669: aload #7
    //   671: checkcast net/minecraft/world/entity/Mob
    //   674: astore #51
    //   676: aload #51
    //   678: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   681: goto -> 685
    //   684: aconst_null
    //   685: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   688: ldc 'skill'
    //   690: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   693: dconst_0
    //   694: dcmpl
    //   695: ifeq -> 733
    //   698: aload #7
    //   700: instanceof net/minecraft/world/entity/Mob
    //   703: ifeq -> 721
    //   706: aload #7
    //   708: checkcast net/minecraft/world/entity/Mob
    //   711: astore #52
    //   713: aload #52
    //   715: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   718: goto -> 722
    //   721: aconst_null
    //   722: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   725: ldc 'attack'
    //   727: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   730: ifne -> 770
    //   733: aload #7
    //   735: instanceof net/minecraft/world/entity/Mob
    //   738: ifeq -> 756
    //   741: aload #7
    //   743: checkcast net/minecraft/world/entity/Mob
    //   746: astore #53
    //   748: aload #53
    //   750: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   753: goto -> 757
    //   756: aconst_null
    //   757: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   760: ldc 'Damage'
    //   762: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   765: dconst_0
    //   766: dcmpl
    //   767: ifne -> 781
    //   770: aload #7
    //   772: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   775: ldc 'PRESS_Z'
    //   777: iconst_1
    //   778: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   781: aload #7
    //   783: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   786: ldc 'cnt6'
    //   788: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   791: ldc2_w 5.0
    //   794: dcmpl
    //   795: iflt -> 809
    //   798: aload #7
    //   800: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   803: ldc 'PRESS_Z'
    //   805: iconst_0
    //   806: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   809: aload #7
    //   811: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   814: ldc 'PRESS_Z'
    //   816: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   819: ifeq -> 2647
    //   822: aload #7
    //   824: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   827: ldc 'cnt2'
    //   829: aload #7
    //   831: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   834: ldc 'cnt2'
    //   836: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   839: ldc2_w 8.0
    //   842: invokestatic min : (DD)D
    //   845: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   848: aload #7
    //   850: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   853: ldc 'cnt6'
    //   855: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   858: ldc2_w 5.0
    //   861: dcmpg
    //   862: ifge -> 2647
    //   865: aload #7
    //   867: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   870: ldc 'cnt6'
    //   872: aload #7
    //   874: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   877: ldc 'cnt6'
    //   879: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   882: ldc2_w 0.1
    //   885: dadd
    //   886: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   889: aload #7
    //   891: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   894: ldc 'cnt6'
    //   896: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   899: ldc2_w 5.0
    //   902: dcmpl
    //   903: iflt -> 957
    //   906: aload #7
    //   908: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   911: ldc 'cnt6'
    //   913: ldc2_w 5.0
    //   916: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   919: aload_0
    //   920: instanceof net/minecraft/world/level/Level
    //   923: ifeq -> 957
    //   926: aload_0
    //   927: checkcast net/minecraft/world/level/Level
    //   930: astore #49
    //   932: aload #49
    //   934: invokevirtual m_5776_ : ()Z
    //   937: ifne -> 957
    //   940: aload #49
    //   942: aconst_null
    //   943: dload #9
    //   945: dload #11
    //   947: dload #13
    //   949: fconst_0
    //   950: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   953: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   956: pop
    //   957: aload #7
    //   959: instanceof net/minecraft/world/entity/player/Player
    //   962: ifeq -> 2647
    //   965: aload #7
    //   967: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   970: aconst_null
    //   971: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   974: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   977: dup
    //   978: invokespecial <init> : ()V
    //   981: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   984: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   987: getfield PlayerCursePowerChange : D
    //   990: ldc2_w 2.0
    //   993: dsub
    //   994: dstore #49
    //   996: aload #7
    //   998: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1001: aconst_null
    //   1002: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1005: dload #49
    //   1007: aload #7
    //   1009: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1014: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1017: goto -> 2647
    //   1020: aload #7
    //   1022: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1025: ldc_w 'cnt1'
    //   1028: aload #7
    //   1030: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1033: ldc_w 'cnt1'
    //   1036: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1039: dconst_1
    //   1040: dadd
    //   1041: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1044: aload #7
    //   1046: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1049: ldc_w 'cnt1'
    //   1052: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1055: dconst_1
    //   1056: dcmpl
    //   1057: ifne -> 1708
    //   1060: aload #7
    //   1062: instanceof net/minecraft/world/entity/LivingEntity
    //   1065: ifeq -> 1115
    //   1068: aload #7
    //   1070: checkcast net/minecraft/world/entity/LivingEntity
    //   1073: astore #49
    //   1075: aload #49
    //   1077: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1080: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1083: invokevirtual get : ()Ljava/lang/Object;
    //   1086: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1089: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1092: ifeq -> 1115
    //   1095: aload #49
    //   1097: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1100: invokevirtual get : ()Ljava/lang/Object;
    //   1103: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1106: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1109: ldc2_w -19.0
    //   1112: invokevirtual m_22100_ : (D)V
    //   1115: aload #7
    //   1117: instanceof net/minecraft/world/entity/LivingEntity
    //   1120: ifeq -> 1168
    //   1123: aload #7
    //   1125: checkcast net/minecraft/world/entity/LivingEntity
    //   1128: astore #49
    //   1130: aload #49
    //   1132: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1135: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1138: invokevirtual get : ()Ljava/lang/Object;
    //   1141: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1144: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1147: ifeq -> 1168
    //   1150: aload #49
    //   1152: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1155: invokevirtual get : ()Ljava/lang/Object;
    //   1158: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1161: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1164: dconst_1
    //   1165: invokevirtual m_22100_ : (D)V
    //   1168: aload_0
    //   1169: aload #7
    //   1171: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1174: aload_0
    //   1175: instanceof net/minecraft/world/level/Level
    //   1178: ifeq -> 1281
    //   1181: aload_0
    //   1182: checkcast net/minecraft/world/level/Level
    //   1185: astore #49
    //   1187: aload #49
    //   1189: invokevirtual m_5776_ : ()Z
    //   1192: ifne -> 1241
    //   1195: aload #49
    //   1197: aconst_null
    //   1198: dload #9
    //   1200: dload #11
    //   1202: dload #13
    //   1204: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1207: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1210: new net/minecraft/resources/ResourceLocation
    //   1213: dup
    //   1214: ldc_w 'block.end_gateway.spawn'
    //   1217: invokespecial <init> : (Ljava/lang/String;)V
    //   1220: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1225: checkcast net/minecraft/sounds/SoundEvent
    //   1228: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1231: fconst_2
    //   1232: ldc_w 0.5
    //   1235: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1238: goto -> 1281
    //   1241: aload #49
    //   1243: dload #9
    //   1245: dload #11
    //   1247: dload #13
    //   1249: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1252: new net/minecraft/resources/ResourceLocation
    //   1255: dup
    //   1256: ldc_w 'block.end_gateway.spawn'
    //   1259: invokespecial <init> : (Ljava/lang/String;)V
    //   1262: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1267: checkcast net/minecraft/sounds/SoundEvent
    //   1270: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1273: fconst_2
    //   1274: ldc_w 0.5
    //   1277: iconst_0
    //   1278: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1281: aload_0
    //   1282: instanceof net/minecraft/world/level/Level
    //   1285: ifeq -> 1388
    //   1288: aload_0
    //   1289: checkcast net/minecraft/world/level/Level
    //   1292: astore #49
    //   1294: aload #49
    //   1296: invokevirtual m_5776_ : ()Z
    //   1299: ifne -> 1348
    //   1302: aload #49
    //   1304: aconst_null
    //   1305: dload #9
    //   1307: dload #11
    //   1309: dload #13
    //   1311: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1314: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1317: new net/minecraft/resources/ResourceLocation
    //   1320: dup
    //   1321: ldc_w 'block.end_gateway.spawn'
    //   1324: invokespecial <init> : (Ljava/lang/String;)V
    //   1327: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1332: checkcast net/minecraft/sounds/SoundEvent
    //   1335: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1338: fconst_2
    //   1339: ldc_w 0.6
    //   1342: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1345: goto -> 1388
    //   1348: aload #49
    //   1350: dload #9
    //   1352: dload #11
    //   1354: dload #13
    //   1356: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1359: new net/minecraft/resources/ResourceLocation
    //   1362: dup
    //   1363: ldc_w 'block.end_gateway.spawn'
    //   1366: invokespecial <init> : (Ljava/lang/String;)V
    //   1369: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1374: checkcast net/minecraft/sounds/SoundEvent
    //   1377: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1380: fconst_2
    //   1381: ldc_w 0.6
    //   1384: iconst_0
    //   1385: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1388: aload_0
    //   1389: instanceof net/minecraft/world/level/Level
    //   1392: ifeq -> 1495
    //   1395: aload_0
    //   1396: checkcast net/minecraft/world/level/Level
    //   1399: astore #49
    //   1401: aload #49
    //   1403: invokevirtual m_5776_ : ()Z
    //   1406: ifne -> 1455
    //   1409: aload #49
    //   1411: aconst_null
    //   1412: dload #9
    //   1414: dload #11
    //   1416: dload #13
    //   1418: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1421: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1424: new net/minecraft/resources/ResourceLocation
    //   1427: dup
    //   1428: ldc_w 'block.end_gateway.spawn'
    //   1431: invokespecial <init> : (Ljava/lang/String;)V
    //   1434: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1439: checkcast net/minecraft/sounds/SoundEvent
    //   1442: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1445: fconst_2
    //   1446: ldc_w 0.7
    //   1449: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1452: goto -> 1495
    //   1455: aload #49
    //   1457: dload #9
    //   1459: dload #11
    //   1461: dload #13
    //   1463: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1466: new net/minecraft/resources/ResourceLocation
    //   1469: dup
    //   1470: ldc_w 'block.end_gateway.spawn'
    //   1473: invokespecial <init> : (Ljava/lang/String;)V
    //   1476: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1481: checkcast net/minecraft/sounds/SoundEvent
    //   1484: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1487: fconst_2
    //   1488: ldc_w 0.7
    //   1491: iconst_0
    //   1492: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1495: aload_0
    //   1496: instanceof net/minecraft/world/level/Level
    //   1499: ifeq -> 1602
    //   1502: aload_0
    //   1503: checkcast net/minecraft/world/level/Level
    //   1506: astore #49
    //   1508: aload #49
    //   1510: invokevirtual m_5776_ : ()Z
    //   1513: ifne -> 1562
    //   1516: aload #49
    //   1518: aconst_null
    //   1519: dload #9
    //   1521: dload #11
    //   1523: dload #13
    //   1525: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1528: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1531: new net/minecraft/resources/ResourceLocation
    //   1534: dup
    //   1535: ldc_w 'jujutsucraft:frame_set'
    //   1538: invokespecial <init> : (Ljava/lang/String;)V
    //   1541: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1546: checkcast net/minecraft/sounds/SoundEvent
    //   1549: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1552: fconst_2
    //   1553: ldc_w 0.5
    //   1556: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1559: goto -> 1602
    //   1562: aload #49
    //   1564: dload #9
    //   1566: dload #11
    //   1568: dload #13
    //   1570: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1573: new net/minecraft/resources/ResourceLocation
    //   1576: dup
    //   1577: ldc_w 'jujutsucraft:frame_set'
    //   1580: invokespecial <init> : (Ljava/lang/String;)V
    //   1583: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1588: checkcast net/minecraft/sounds/SoundEvent
    //   1591: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1594: fconst_2
    //   1595: ldc_w 0.5
    //   1598: iconst_0
    //   1599: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1602: aload #7
    //   1604: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1607: ldc_w 'yaw'
    //   1610: aload #7
    //   1612: invokevirtual m_146908_ : ()F
    //   1615: ldc 90.0
    //   1617: fadd
    //   1618: f2d
    //   1619: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1622: aload #7
    //   1624: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1627: ldc_w 'pitch'
    //   1630: aload #7
    //   1632: invokevirtual m_146909_ : ()F
    //   1635: f2d
    //   1636: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1639: aload #7
    //   1641: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1644: ldc_w 'x_power'
    //   1647: aload #7
    //   1649: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1652: getfield f_82479_ : D
    //   1655: ldc2_w 3.0
    //   1658: dmul
    //   1659: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1662: aload #7
    //   1664: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1667: ldc_w 'y_power'
    //   1670: aload #7
    //   1672: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1675: getfield f_82480_ : D
    //   1678: ldc2_w 3.0
    //   1681: dmul
    //   1682: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1685: aload #7
    //   1687: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1690: ldc_w 'z_power'
    //   1693: aload #7
    //   1695: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1698: getfield f_82481_ : D
    //   1701: ldc2_w 3.0
    //   1704: dmul
    //   1705: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1708: aload #7
    //   1710: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1713: ldc_w 'x_power'
    //   1716: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1719: dstore #47
    //   1721: aload #7
    //   1723: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1726: ldc_w 'y_power'
    //   1729: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1732: dstore #43
    //   1734: aload #7
    //   1736: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1739: ldc_w 'z_power'
    //   1742: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1745: dstore #45
    //   1747: aload #7
    //   1749: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1752: ldc_w 'yaw'
    //   1755: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1758: ldc2_w 90.0
    //   1761: dadd
    //   1762: invokestatic toRadians : (D)D
    //   1765: dstore #19
    //   1767: dconst_0
    //   1768: dstore #41
    //   1770: ldc2_w 3.0
    //   1773: dstore #15
    //   1775: iconst_0
    //   1776: istore #8
    //   1778: iconst_0
    //   1779: istore #49
    //   1781: iload #49
    //   1783: bipush #36
    //   1785: if_icmpge -> 2427
    //   1788: dload #15
    //   1790: ldc2_w 0.15
    //   1793: dadd
    //   1794: dstore #15
    //   1796: aload #7
    //   1798: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1801: ldc 'Damage'
    //   1803: ldc2_w 15.0
    //   1806: aload #7
    //   1808: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1811: ldc_w 'cnt1'
    //   1814: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1817: ldc2_w 0.05
    //   1820: dmul
    //   1821: dadd
    //   1822: dload #27
    //   1824: dmul
    //   1825: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1828: aload #7
    //   1830: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1833: ldc 'Damage'
    //   1835: aload #7
    //   1837: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1840: ldc 'Damage'
    //   1842: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1845: ldc2_w 0.985
    //   1848: dload #41
    //   1850: invokestatic pow : (DD)D
    //   1853: dmul
    //   1854: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1857: aload #7
    //   1859: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1862: ldc_w 'Range'
    //   1865: dload #15
    //   1867: ldc2_w 2.0
    //   1870: dmul
    //   1871: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1874: aload #7
    //   1876: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1879: ldc_w 'knockback'
    //   1882: dconst_1
    //   1883: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1886: aload #7
    //   1888: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1891: ldc_w 'effect'
    //   1894: ldc2_w 12.0
    //   1897: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1900: aload_0
    //   1901: dload #9
    //   1903: dload #11
    //   1905: dload #13
    //   1907: aload #7
    //   1909: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1912: dload #9
    //   1914: dload #47
    //   1916: ldc2_w 0.33
    //   1919: dmul
    //   1920: dadd
    //   1921: dstore #9
    //   1923: dload #11
    //   1925: dload #43
    //   1927: ldc2_w 0.33
    //   1930: dmul
    //   1931: dadd
    //   1932: dstore #11
    //   1934: dload #13
    //   1936: dload #45
    //   1938: ldc2_w 0.33
    //   1941: dmul
    //   1942: dadd
    //   1943: dstore #13
    //   1945: aload_0
    //   1946: dload #9
    //   1948: dload #11
    //   1950: dload #15
    //   1952: dconst_1
    //   1953: dmul
    //   1954: dsub
    //   1955: dload #13
    //   1957: dload #15
    //   1959: ldc2_w 2.0
    //   1962: dmul
    //   1963: dload #15
    //   1965: ldc2_w 2.0
    //   1968: dmul
    //   1969: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   1972: ifeq -> 2415
    //   1975: iload #8
    //   1977: ifne -> 2090
    //   1980: iconst_1
    //   1981: istore #8
    //   1983: aload_0
    //   1984: instanceof net/minecraft/world/level/Level
    //   1987: ifeq -> 2090
    //   1990: aload_0
    //   1991: checkcast net/minecraft/world/level/Level
    //   1994: astore #50
    //   1996: aload #50
    //   1998: invokevirtual m_5776_ : ()Z
    //   2001: ifne -> 2050
    //   2004: aload #50
    //   2006: aconst_null
    //   2007: dload #9
    //   2009: dload #11
    //   2011: dload #13
    //   2013: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2016: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2019: new net/minecraft/resources/ResourceLocation
    //   2022: dup
    //   2023: ldc_w 'block.end_gateway.spawn'
    //   2026: invokespecial <init> : (Ljava/lang/String;)V
    //   2029: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2034: checkcast net/minecraft/sounds/SoundEvent
    //   2037: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2040: fconst_1
    //   2041: ldc_w 0.5
    //   2044: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2047: goto -> 2090
    //   2050: aload #50
    //   2052: dload #9
    //   2054: dload #11
    //   2056: dload #13
    //   2058: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2061: new net/minecraft/resources/ResourceLocation
    //   2064: dup
    //   2065: ldc_w 'block.end_gateway.spawn'
    //   2068: invokespecial <init> : (Ljava/lang/String;)V
    //   2071: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2076: checkcast net/minecraft/sounds/SoundEvent
    //   2079: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2082: fconst_1
    //   2083: ldc_w 0.5
    //   2086: iconst_0
    //   2087: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2090: dload #41
    //   2092: ldc2_w 5.0
    //   2095: drem
    //   2096: dconst_1
    //   2097: dcmpl
    //   2098: ifne -> 2191
    //   2101: aload #7
    //   2103: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2106: ldc_w 'BlockRange'
    //   2109: dload #15
    //   2111: dconst_1
    //   2112: dmul
    //   2113: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2116: aload #7
    //   2118: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2121: ldc_w 'BlockDamage'
    //   2124: ldc2_w 10.0
    //   2127: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2130: aload #7
    //   2132: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2135: ldc_w 'ExtinctionBlock'
    //   2138: iconst_1
    //   2139: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2142: aload #7
    //   2144: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2147: ldc 'skill'
    //   2149: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2152: dstore #39
    //   2154: aload #7
    //   2156: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2159: ldc 'skill'
    //   2161: ldc2_w 107.0
    //   2164: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2167: aload_0
    //   2168: dload #9
    //   2170: dload #11
    //   2172: dload #13
    //   2174: aload #7
    //   2176: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2179: aload #7
    //   2181: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2184: ldc 'skill'
    //   2186: dload #39
    //   2188: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2191: invokestatic random : ()D
    //   2194: ldc2_w 0.2
    //   2197: dcmpg
    //   2198: ifge -> 2261
    //   2201: aload_0
    //   2202: instanceof net/minecraft/server/level/ServerLevel
    //   2205: ifeq -> 2261
    //   2208: aload_0
    //   2209: checkcast net/minecraft/server/level/ServerLevel
    //   2212: astore #50
    //   2214: aload #50
    //   2216: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2219: dload #9
    //   2221: dload #11
    //   2223: dload #13
    //   2225: dload #15
    //   2227: ldc2_w 0.25
    //   2230: dmul
    //   2231: ldc2_w 2.0
    //   2234: invokestatic max : (DD)D
    //   2237: d2i
    //   2238: dload #15
    //   2240: ldc2_w 0.5
    //   2243: dmul
    //   2244: dload #15
    //   2246: ldc2_w 0.5
    //   2249: dmul
    //   2250: dload #15
    //   2252: ldc2_w 0.5
    //   2255: dmul
    //   2256: dconst_1
    //   2257: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2260: pop
    //   2261: invokestatic random : ()D
    //   2264: ldc2_w 0.2
    //   2267: dcmpg
    //   2268: ifge -> 2329
    //   2271: aload_0
    //   2272: instanceof net/minecraft/server/level/ServerLevel
    //   2275: ifeq -> 2329
    //   2278: aload_0
    //   2279: checkcast net/minecraft/server/level/ServerLevel
    //   2282: astore #50
    //   2284: aload #50
    //   2286: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2289: dload #9
    //   2291: dload #11
    //   2293: dload #13
    //   2295: dload #15
    //   2297: ldc2_w 0.1
    //   2300: dmul
    //   2301: dconst_1
    //   2302: invokestatic max : (DD)D
    //   2305: d2i
    //   2306: dload #15
    //   2308: ldc2_w 0.5
    //   2311: dmul
    //   2312: dload #15
    //   2314: ldc2_w 0.5
    //   2317: dmul
    //   2318: dload #15
    //   2320: ldc2_w 0.5
    //   2323: dmul
    //   2324: dconst_1
    //   2325: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2328: pop
    //   2329: invokestatic random : ()D
    //   2332: ldc2_w 0.2
    //   2335: dcmpg
    //   2336: ifge -> 2403
    //   2339: aload_0
    //   2340: instanceof net/minecraft/server/level/ServerLevel
    //   2343: ifeq -> 2403
    //   2346: aload_0
    //   2347: checkcast net/minecraft/server/level/ServerLevel
    //   2350: astore #50
    //   2352: aload #50
    //   2354: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_FLAME_PURPLE : Lnet/minecraftforge/registries/RegistryObject;
    //   2357: invokevirtual get : ()Ljava/lang/Object;
    //   2360: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2363: dload #9
    //   2365: dload #11
    //   2367: dload #13
    //   2369: dload #15
    //   2371: ldc2_w 0.1
    //   2374: dmul
    //   2375: dconst_1
    //   2376: invokestatic max : (DD)D
    //   2379: d2i
    //   2380: dload #15
    //   2382: ldc2_w 0.5
    //   2385: dmul
    //   2386: dload #15
    //   2388: ldc2_w 0.5
    //   2391: dmul
    //   2392: dload #15
    //   2394: ldc2_w 0.5
    //   2397: dmul
    //   2398: dconst_1
    //   2399: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2402: pop
    //   2403: aload #7
    //   2405: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2408: ldc_w 'noEffect'
    //   2411: iconst_1
    //   2412: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2415: dload #41
    //   2417: dconst_1
    //   2418: dadd
    //   2419: dstore #41
    //   2421: iinc #49, 1
    //   2424: goto -> 1781
    //   2427: aload #7
    //   2429: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2432: ldc_w 'noEffect'
    //   2435: iconst_0
    //   2436: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2439: aload #7
    //   2441: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   2444: dstore #35
    //   2446: aload #7
    //   2448: invokevirtual m_146908_ : ()F
    //   2451: ldc 90.0
    //   2453: fadd
    //   2454: f2d
    //   2455: invokestatic toRadians : (D)D
    //   2458: dstore #33
    //   2460: aload #7
    //   2462: invokevirtual m_146909_ : ()F
    //   2465: f2d
    //   2466: invokestatic toRadians : (D)D
    //   2469: dstore #31
    //   2471: fconst_1
    //   2472: aload #7
    //   2474: invokevirtual m_20205_ : ()F
    //   2477: fadd
    //   2478: f2d
    //   2479: dstore #29
    //   2481: aload #7
    //   2483: invokevirtual m_20185_ : ()D
    //   2486: dload #33
    //   2488: invokestatic cos : (D)D
    //   2491: dload #31
    //   2493: invokestatic cos : (D)D
    //   2496: dmul
    //   2497: dload #29
    //   2499: dmul
    //   2500: dadd
    //   2501: dstore #9
    //   2503: aload #7
    //   2505: invokevirtual m_20186_ : ()D
    //   2508: aload #7
    //   2510: invokevirtual m_20206_ : ()F
    //   2513: f2d
    //   2514: ldc2_w 0.75
    //   2517: dmul
    //   2518: dadd
    //   2519: dload #31
    //   2521: invokestatic sin : (D)D
    //   2524: ldc2_w -1.0
    //   2527: dmul
    //   2528: dload #29
    //   2530: dmul
    //   2531: dadd
    //   2532: dstore #11
    //   2534: aload #7
    //   2536: invokevirtual m_20189_ : ()D
    //   2539: dload #33
    //   2541: invokestatic sin : (D)D
    //   2544: dload #31
    //   2546: invokestatic cos : (D)D
    //   2549: dmul
    //   2550: dload #29
    //   2552: dmul
    //   2553: dadd
    //   2554: dstore #13
    //   2556: aload_0
    //   2557: ldc2_w 36.0
    //   2560: aload #7
    //   2562: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2565: ldc_w 'pitch'
    //   2568: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2571: dconst_0
    //   2572: dconst_1
    //   2573: ldc2_w 16.0
    //   2576: dload #9
    //   2578: dload #9
    //   2580: dload #47
    //   2582: dadd
    //   2583: dload #11
    //   2585: dload #11
    //   2587: dload #43
    //   2589: dadd
    //   2590: aload #7
    //   2592: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2595: ldc_w 'yaw'
    //   2598: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2601: ldc2_w 90.0
    //   2604: dsub
    //   2605: dload #13
    //   2607: dload #13
    //   2609: dload #45
    //   2611: dadd
    //   2612: ldc_w 'minecraft:enchanted_hit'
    //   2615: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2618: aload #7
    //   2620: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2623: ldc_w 'cnt1'
    //   2626: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2629: ldc2_w 16.0
    //   2632: dcmpl
    //   2633: ifle -> 2647
    //   2636: aload #7
    //   2638: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2641: ldc 'skill'
    //   2643: dconst_0
    //   2644: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2647: return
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
    //   #43	-> 42
    //   #44	-> 45
    //   #45	-> 48
    //   #46	-> 51
    //   #47	-> 54
    //   #48	-> 57
    //   #49	-> 60
    //   #50	-> 63
    //   #51	-> 66
    //   #52	-> 69
    //   #53	-> 87
    //   #54	-> 101
    //   #55	-> 112
    //   #56	-> 122
    //   #57	-> 144
    //   #58	-> 175
    //   #59	-> 197
    //   #61	-> 214
    //   #62	-> 249
    //   #63	-> 269
    //   #64	-> 304
    //   #65	-> 322
    //   #67	-> 328
    //   #68	-> 350
    //   #69	-> 365
    //   #70	-> 378
    //   #71	-> 386
    //   #73	-> 427
    //   #77	-> 462
    //   #78	-> 488
    //   #79	-> 509
    //   #80	-> 535
    //   #81	-> 571
    //   #82	-> 601
    //   #83	-> 612
    //   #84	-> 624
    //   #85	-> 661
    //   #86	-> 698
    //   #87	-> 733
    //   #88	-> 770
    //   #91	-> 781
    //   #92	-> 798
    //   #95	-> 809
    //   #96	-> 822
    //   #97	-> 848
    //   #98	-> 865
    //   #99	-> 889
    //   #100	-> 906
    //   #101	-> 919
    //   #102	-> 940
    //   #104	-> 957
    //   #106	-> 965
    //   #107	-> 996
    //   #111	-> 1017
    //   #116	-> 1020
    //   #117	-> 1044
    //   #119	-> 1060
    //   #120	-> 1095
    //   #121	-> 1115
    //   #122	-> 1150
    //   #123	-> 1168
    //   #125	-> 1174
    //   #126	-> 1187
    //   #127	-> 1195
    //   #129	-> 1241
    //   #132	-> 1281
    //   #133	-> 1294
    //   #134	-> 1302
    //   #136	-> 1348
    //   #139	-> 1388
    //   #140	-> 1401
    //   #141	-> 1409
    //   #143	-> 1455
    //   #146	-> 1495
    //   #147	-> 1508
    //   #148	-> 1516
    //   #150	-> 1562
    //   #153	-> 1602
    //   #154	-> 1622
    //   #155	-> 1639
    //   #156	-> 1662
    //   #157	-> 1685
    //   #159	-> 1708
    //   #160	-> 1721
    //   #161	-> 1734
    //   #162	-> 1747
    //   #163	-> 1767
    //   #164	-> 1770
    //   #165	-> 1775
    //   #166	-> 1778
    //   #167	-> 1788
    //   #168	-> 1796
    //   #169	-> 1828
    //   #170	-> 1857
    //   #171	-> 1874
    //   #172	-> 1886
    //   #173	-> 1900
    //   #174	-> 1912
    //   #175	-> 1923
    //   #176	-> 1934
    //   #177	-> 1945
    //   #178	-> 1975
    //   #179	-> 1980
    //   #180	-> 1983
    //   #181	-> 1996
    //   #182	-> 2004
    //   #184	-> 2050
    //   #188	-> 2090
    //   #189	-> 2101
    //   #190	-> 2116
    //   #191	-> 2130
    //   #192	-> 2142
    //   #193	-> 2154
    //   #194	-> 2167
    //   #195	-> 2179
    //   #197	-> 2191
    //   #198	-> 2201
    //   #199	-> 2214
    //   #201	-> 2261
    //   #202	-> 2271
    //   #203	-> 2284
    //   #205	-> 2329
    //   #206	-> 2339
    //   #207	-> 2352
    //   #209	-> 2403
    //   #211	-> 2415
    //   #166	-> 2421
    //   #213	-> 2427
    //   #214	-> 2439
    //   #215	-> 2446
    //   #216	-> 2460
    //   #217	-> 2471
    //   #218	-> 2481
    //   #219	-> 2503
    //   #220	-> 2534
    //   #221	-> 2556
    //   #223	-> 2618
    //   #224	-> 2636
    //   #227	-> 2647
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   229	40	49	_livingEntity9	Lnet/minecraft/world/entity/LivingEntity;
    //   284	38	49	_livingEntity10	Lnet/minecraft/world/entity/LivingEntity;
    //   378	84	49	_level	Lnet/minecraft/world/level/Level;
    //   477	32	49	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   524	47	49	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   586	8	49	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   639	8	50	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   676	8	51	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   713	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   748	8	53	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   932	25	49	_level	Lnet/minecraft/world/level/Level;
    //   996	21	49	_setval	D
    //   1075	40	49	_livingEntity45	Lnet/minecraft/world/entity/LivingEntity;
    //   1130	38	49	_livingEntity46	Lnet/minecraft/world/entity/LivingEntity;
    //   1187	94	49	_level	Lnet/minecraft/world/level/Level;
    //   1294	94	49	_level	Lnet/minecraft/world/level/Level;
    //   1401	94	49	_level	Lnet/minecraft/world/level/Level;
    //   1508	94	49	_level	Lnet/minecraft/world/level/Level;
    //   1996	94	50	_level	Lnet/minecraft/world/level/Level;
    //   2214	47	50	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2284	45	50	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2352	51	50	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1781	646	49	index0	I
    //   0	2648	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2648	1	x	D
    //   0	2648	3	y	D
    //   0	2648	5	z	D
    //   0	2648	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2639	8	logic_a	Z
    //   12	2636	9	x_pos	D
    //   15	2633	11	y_pos	D
    //   18	2630	13	z_pos	D
    //   21	2627	15	dis	D
    //   24	2624	17	rad	D
    //   27	2621	19	rad_now	D
    //   30	2618	21	Damage	D
    //   33	2615	23	Effect	D
    //   36	2612	25	Knockback	D
    //   39	2609	27	CNT6	D
    //   42	2606	29	distance	D
    //   45	2603	31	pitch	D
    //   48	2600	33	yaw	D
    //   51	2597	35	range	D
    //   54	2594	37	strength	D
    //   57	2591	39	old_skill	D
    //   60	2588	41	loop_num	D
    //   63	2585	43	y_power	D
    //   66	2582	45	z_power	D
    //   69	2579	47	x_power	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueAhProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */