package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class CrystalRollProcedure {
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
    //   66: dconst_0
    //   67: dstore #46
    //   69: aload #7
    //   71: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   74: ldc 'cnt1'
    //   76: aload #7
    //   78: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   81: ldc 'cnt1'
    //   83: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   86: dconst_1
    //   87: dadd
    //   88: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   91: aload #7
    //   93: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   96: ldc 'cnt7'
    //   98: aload #7
    //   100: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   103: ldc 'cnt7'
    //   105: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   108: dconst_1
    //   109: dadd
    //   110: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   113: dconst_1
    //   114: aload #7
    //   116: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   119: ldc 'cnt6'
    //   121: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   124: ldc2_w 0.1
    //   127: dmul
    //   128: dadd
    //   129: dstore #20
    //   131: aload #7
    //   133: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   136: dstore #40
    //   138: ldc2_w 12.0
    //   141: dstore #46
    //   143: aload #7
    //   145: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   148: ldc 'cnt7'
    //   150: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   153: ldc2_w 3.0
    //   156: drem
    //   157: dconst_1
    //   158: dcmpl
    //   159: ifne -> 377
    //   162: aload_0
    //   163: instanceof net/minecraft/world/level/Level
    //   166: ifeq -> 261
    //   169: aload_0
    //   170: checkcast net/minecraft/world/level/Level
    //   173: astore #48
    //   175: aload #48
    //   177: invokevirtual m_5776_ : ()Z
    //   180: ifne -> 225
    //   183: aload #48
    //   185: aconst_null
    //   186: dload_1
    //   187: dload_3
    //   188: dload #5
    //   190: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   193: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   196: new net/minecraft/resources/ResourceLocation
    //   199: dup
    //   200: ldc 'entity.player.attack.sweep'
    //   202: invokespecial <init> : (Ljava/lang/String;)V
    //   205: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   210: checkcast net/minecraft/sounds/SoundEvent
    //   213: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   216: fconst_1
    //   217: ldc 0.5
    //   219: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   222: goto -> 261
    //   225: aload #48
    //   227: dload_1
    //   228: dload_3
    //   229: dload #5
    //   231: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   234: new net/minecraft/resources/ResourceLocation
    //   237: dup
    //   238: ldc 'entity.player.attack.sweep'
    //   240: invokespecial <init> : (Ljava/lang/String;)V
    //   243: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   248: checkcast net/minecraft/sounds/SoundEvent
    //   251: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   254: fconst_1
    //   255: ldc 0.5
    //   257: iconst_0
    //   258: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   261: aload #7
    //   263: instanceof net/minecraft/world/entity/LivingEntity
    //   266: ifeq -> 316
    //   269: aload #7
    //   271: checkcast net/minecraft/world/entity/LivingEntity
    //   274: astore #48
    //   276: aload #48
    //   278: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   281: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   284: invokevirtual get : ()Ljava/lang/Object;
    //   287: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   290: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   293: ifeq -> 316
    //   296: aload #48
    //   298: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   301: invokevirtual get : ()Ljava/lang/Object;
    //   304: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   307: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   310: ldc2_w -6.0
    //   313: invokevirtual m_22100_ : (D)V
    //   316: aload #7
    //   318: instanceof net/minecraft/world/entity/LivingEntity
    //   321: ifeq -> 371
    //   324: aload #7
    //   326: checkcast net/minecraft/world/entity/LivingEntity
    //   329: astore #48
    //   331: aload #48
    //   333: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   336: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   339: invokevirtual get : ()Ljava/lang/Object;
    //   342: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   345: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   348: ifeq -> 371
    //   351: aload #48
    //   353: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   356: invokevirtual get : ()Ljava/lang/Object;
    //   359: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   362: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   365: ldc2_w 4.0
    //   368: invokevirtual m_22100_ : (D)V
    //   371: aload_0
    //   372: aload #7
    //   374: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   377: aload #7
    //   379: instanceof net/minecraft/world/entity/LivingEntity
    //   382: ifeq -> 429
    //   385: aload #7
    //   387: checkcast net/minecraft/world/entity/LivingEntity
    //   390: astore #48
    //   392: aload #48
    //   394: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   397: invokevirtual m_5776_ : ()Z
    //   400: ifne -> 429
    //   403: aload #48
    //   405: new net/minecraft/world/effect/MobEffectInstance
    //   408: dup
    //   409: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ATTACKING : Lnet/minecraftforge/registries/RegistryObject;
    //   412: invokevirtual get : ()Ljava/lang/Object;
    //   415: checkcast net/minecraft/world/effect/MobEffect
    //   418: iconst_4
    //   419: iconst_0
    //   420: iconst_0
    //   421: iconst_0
    //   422: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   425: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   428: pop
    //   429: aload #7
    //   431: instanceof net/minecraft/world/entity/LivingEntity
    //   434: ifeq -> 491
    //   437: aload #7
    //   439: checkcast net/minecraft/world/entity/LivingEntity
    //   442: astore #48
    //   444: aload #48
    //   446: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   449: invokevirtual m_5776_ : ()Z
    //   452: ifne -> 491
    //   455: aload #48
    //   457: new net/minecraft/world/effect/MobEffectInstance
    //   460: dup
    //   461: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   464: invokevirtual get : ()Ljava/lang/Object;
    //   467: checkcast net/minecraft/world/effect/MobEffect
    //   470: aload #7
    //   472: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   475: ldc 'COOLDOWN_TICKS'
    //   477: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   480: d2i
    //   481: iconst_0
    //   482: iconst_0
    //   483: iconst_0
    //   484: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   487: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   490: pop
    //   491: aload #7
    //   493: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   496: ldc 'cnt1'
    //   498: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   501: ldc2_w 5.0
    //   504: dcmpg
    //   505: ifgt -> 1113
    //   508: aload #7
    //   510: instanceof net/minecraft/world/entity/LivingEntity
    //   513: ifeq -> 555
    //   516: aload #7
    //   518: checkcast net/minecraft/world/entity/LivingEntity
    //   521: astore #48
    //   523: aload #48
    //   525: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   528: invokevirtual m_5776_ : ()Z
    //   531: ifne -> 555
    //   534: aload #48
    //   536: new net/minecraft/world/effect/MobEffectInstance
    //   539: dup
    //   540: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   543: iconst_4
    //   544: bipush #9
    //   546: iconst_0
    //   547: iconst_0
    //   548: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   551: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   554: pop
    //   555: aload #7
    //   557: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   560: ldc 'Damage'
    //   562: ldc2_w 6.0
    //   565: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   568: aload #7
    //   570: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   573: aload #7
    //   575: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   578: ldc 'cnt1'
    //   580: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   583: ldc2_w 4.0
    //   586: dcmpl
    //   587: iflt -> 2855
    //   590: aload #7
    //   592: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   595: ldc 'cnt1'
    //   597: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   600: ldc2_w 5.0
    //   603: dcmpg
    //   604: ifgt -> 2855
    //   607: aload #7
    //   609: instanceof net/minecraft/world/entity/Mob
    //   612: ifeq -> 630
    //   615: aload #7
    //   617: checkcast net/minecraft/world/entity/Mob
    //   620: astore #48
    //   622: aload #48
    //   624: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   627: goto -> 631
    //   630: aconst_null
    //   631: instanceof net/minecraft/world/entity/LivingEntity
    //   634: ifeq -> 845
    //   637: aload #7
    //   639: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   642: ldc 'PRESS_Z'
    //   644: iconst_0
    //   645: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   648: aload #7
    //   650: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   653: ldc2_w 12.0
    //   656: dcmpl
    //   657: ifle -> 817
    //   660: aload #7
    //   662: instanceof net/minecraft/world/entity/Mob
    //   665: ifeq -> 683
    //   668: aload #7
    //   670: checkcast net/minecraft/world/entity/Mob
    //   673: astore #49
    //   675: aload #49
    //   677: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   680: goto -> 684
    //   683: aconst_null
    //   684: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   687: ldc 'skill'
    //   689: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   692: dconst_0
    //   693: dcmpl
    //   694: ifeq -> 806
    //   697: aload #7
    //   699: instanceof net/minecraft/world/entity/Mob
    //   702: ifeq -> 720
    //   705: aload #7
    //   707: checkcast net/minecraft/world/entity/Mob
    //   710: astore #50
    //   712: aload #50
    //   714: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   717: goto -> 721
    //   720: aconst_null
    //   721: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   724: ldc 'skill'
    //   726: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   729: dconst_0
    //   730: dcmpl
    //   731: ifeq -> 769
    //   734: aload #7
    //   736: instanceof net/minecraft/world/entity/Mob
    //   739: ifeq -> 757
    //   742: aload #7
    //   744: checkcast net/minecraft/world/entity/Mob
    //   747: astore #51
    //   749: aload #51
    //   751: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   754: goto -> 758
    //   757: aconst_null
    //   758: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   761: ldc 'attack'
    //   763: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   766: ifne -> 806
    //   769: aload #7
    //   771: instanceof net/minecraft/world/entity/Mob
    //   774: ifeq -> 792
    //   777: aload #7
    //   779: checkcast net/minecraft/world/entity/Mob
    //   782: astore #52
    //   784: aload #52
    //   786: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   789: goto -> 793
    //   792: aconst_null
    //   793: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   796: ldc 'Damage'
    //   798: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   801: dconst_0
    //   802: dcmpl
    //   803: ifne -> 817
    //   806: aload #7
    //   808: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   811: ldc 'PRESS_Z'
    //   813: iconst_1
    //   814: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   817: aload #7
    //   819: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   822: ldc 'cnt6'
    //   824: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   827: ldc2_w 5.0
    //   830: dcmpl
    //   831: iflt -> 845
    //   834: aload #7
    //   836: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   839: ldc 'PRESS_Z'
    //   841: iconst_0
    //   842: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   845: aload #7
    //   847: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   850: ldc 'PRESS_Z'
    //   852: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   855: ifne -> 867
    //   858: aload_0
    //   859: aload #7
    //   861: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   864: ifne -> 893
    //   867: aload #7
    //   869: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   872: ldc 'cnt1'
    //   874: aload #7
    //   876: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   879: ldc 'cnt1'
    //   881: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   884: ldc2_w 4.0
    //   887: invokestatic min : (DD)D
    //   890: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   893: aload #7
    //   895: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   898: ldc 'cnt6'
    //   900: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   903: ldc2_w 5.0
    //   906: dcmpg
    //   907: ifge -> 997
    //   910: aload #7
    //   912: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   915: ldc 'cnt6'
    //   917: aload #7
    //   919: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   922: ldc 'cnt6'
    //   924: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   927: ldc2_w 0.1
    //   930: dadd
    //   931: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   934: aload #7
    //   936: instanceof net/minecraft/world/entity/player/Player
    //   939: ifeq -> 1074
    //   942: aload #7
    //   944: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   947: aconst_null
    //   948: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   951: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   954: dup
    //   955: invokespecial <init> : ()V
    //   958: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   961: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   964: getfield PlayerCursePowerChange : D
    //   967: ldc2_w 2.0
    //   970: dsub
    //   971: dstore #48
    //   973: aload #7
    //   975: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   978: aconst_null
    //   979: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   982: dload #48
    //   984: aload #7
    //   986: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   991: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   994: goto -> 1074
    //   997: aload #7
    //   999: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1002: ldc 'cnt6'
    //   1004: ldc2_w 5.0
    //   1007: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1010: aload #7
    //   1012: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1015: ldc 'cnt7'
    //   1017: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1020: dconst_0
    //   1021: dcmpl
    //   1022: ifne -> 1074
    //   1025: aload #7
    //   1027: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1030: ldc 'cnt7'
    //   1032: dconst_1
    //   1033: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1036: aload_0
    //   1037: instanceof net/minecraft/world/level/Level
    //   1040: ifeq -> 1074
    //   1043: aload_0
    //   1044: checkcast net/minecraft/world/level/Level
    //   1047: astore #48
    //   1049: aload #48
    //   1051: invokevirtual m_5776_ : ()Z
    //   1054: ifne -> 1074
    //   1057: aload #48
    //   1059: aconst_null
    //   1060: dload #10
    //   1062: dload #12
    //   1064: dload #14
    //   1066: fconst_0
    //   1067: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1070: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1073: pop
    //   1074: aload #7
    //   1076: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1079: ldc 'cnt6'
    //   1081: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1084: ldc2_w 5.0
    //   1087: dcmpl
    //   1088: iflt -> 1103
    //   1091: aload_0
    //   1092: aload #7
    //   1094: ldc2_w 10.0
    //   1097: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   1100: goto -> 2855
    //   1103: aload_0
    //   1104: aload #7
    //   1106: dconst_0
    //   1107: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   1110: goto -> 2855
    //   1113: aload #7
    //   1115: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1118: ldc 'cnt1'
    //   1120: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1123: ldc2_w 5.0
    //   1126: dcmpl
    //   1127: ifle -> 2855
    //   1130: aload #7
    //   1132: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1135: ldc 'cnt1'
    //   1137: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1140: dload #46
    //   1142: dcmpg
    //   1143: ifgt -> 2429
    //   1146: aload #7
    //   1148: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1151: ldc 'cnt1'
    //   1153: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1156: ldc2_w 6.0
    //   1159: dcmpl
    //   1160: ifne -> 1522
    //   1163: aload_0
    //   1164: instanceof net/minecraft/server/level/ServerLevel
    //   1167: ifeq -> 1225
    //   1170: aload_0
    //   1171: checkcast net/minecraft/server/level/ServerLevel
    //   1174: astore #48
    //   1176: aload #48
    //   1178: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1181: aload #7
    //   1183: invokevirtual m_20185_ : ()D
    //   1186: aload #7
    //   1188: invokevirtual m_20186_ : ()D
    //   1191: aload #7
    //   1193: invokevirtual m_20189_ : ()D
    //   1196: ldc2_w 10.0
    //   1199: dload #40
    //   1201: dmul
    //   1202: d2i
    //   1203: dload #40
    //   1205: ldc2_w 0.25
    //   1208: dmul
    //   1209: ldc2_w 0.1
    //   1212: dload #40
    //   1214: ldc2_w 0.25
    //   1217: dmul
    //   1218: ldc2_w 0.5
    //   1221: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1224: pop
    //   1225: aload_0
    //   1226: instanceof net/minecraft/world/level/Level
    //   1229: ifeq -> 1261
    //   1232: aload_0
    //   1233: checkcast net/minecraft/world/level/Level
    //   1236: astore #48
    //   1238: aload #48
    //   1240: invokevirtual m_5776_ : ()Z
    //   1243: ifne -> 1261
    //   1246: aload #48
    //   1248: aconst_null
    //   1249: dload_1
    //   1250: dload_3
    //   1251: dload #5
    //   1253: fconst_0
    //   1254: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1257: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1260: pop
    //   1261: aload #7
    //   1263: instanceof net/minecraft/world/entity/Mob
    //   1266: ifeq -> 1284
    //   1269: aload #7
    //   1271: checkcast net/minecraft/world/entity/Mob
    //   1274: astore #48
    //   1276: aload #48
    //   1278: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1281: goto -> 1285
    //   1284: aconst_null
    //   1285: instanceof net/minecraft/world/entity/LivingEntity
    //   1288: ifeq -> 1410
    //   1291: aload #7
    //   1293: instanceof net/minecraft/world/entity/Mob
    //   1296: ifeq -> 1314
    //   1299: aload #7
    //   1301: checkcast net/minecraft/world/entity/Mob
    //   1304: astore #49
    //   1306: aload #49
    //   1308: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1311: goto -> 1315
    //   1314: aconst_null
    //   1315: invokevirtual m_20185_ : ()D
    //   1318: aload #7
    //   1320: instanceof net/minecraft/world/entity/Mob
    //   1323: ifeq -> 1341
    //   1326: aload #7
    //   1328: checkcast net/minecraft/world/entity/Mob
    //   1331: astore #50
    //   1333: aload #50
    //   1335: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1338: goto -> 1342
    //   1341: aconst_null
    //   1342: invokevirtual m_20186_ : ()D
    //   1345: aload #7
    //   1347: instanceof net/minecraft/world/entity/Mob
    //   1350: ifeq -> 1368
    //   1353: aload #7
    //   1355: checkcast net/minecraft/world/entity/Mob
    //   1358: astore #49
    //   1360: aload #49
    //   1362: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1365: goto -> 1369
    //   1368: aconst_null
    //   1369: invokevirtual m_20206_ : ()F
    //   1372: f2d
    //   1373: ldc2_w 0.5
    //   1376: dmul
    //   1377: dadd
    //   1378: aload #7
    //   1380: instanceof net/minecraft/world/entity/Mob
    //   1383: ifeq -> 1401
    //   1386: aload #7
    //   1388: checkcast net/minecraft/world/entity/Mob
    //   1391: astore #49
    //   1393: aload #49
    //   1395: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1398: goto -> 1402
    //   1401: aconst_null
    //   1402: invokevirtual m_20189_ : ()D
    //   1405: aload #7
    //   1407: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1410: aload #7
    //   1412: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1415: ldc_w 'x_power'
    //   1418: aload #7
    //   1420: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1423: getfield f_82479_ : D
    //   1426: ldc2_w 3.0
    //   1429: dmul
    //   1430: dload #20
    //   1432: dmul
    //   1433: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1436: aload #7
    //   1438: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1441: ldc_w 'y_power'
    //   1444: aload #7
    //   1446: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1449: getfield f_82480_ : D
    //   1452: ldc2_w 3.0
    //   1455: dmul
    //   1456: dload #20
    //   1458: dmul
    //   1459: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1462: aload #7
    //   1464: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1467: ldc_w 'z_power'
    //   1470: aload #7
    //   1472: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1475: getfield f_82481_ : D
    //   1478: ldc2_w 3.0
    //   1481: dmul
    //   1482: dload #20
    //   1484: dmul
    //   1485: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1488: aload #7
    //   1490: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1493: ldc_w 'yaw'
    //   1496: aload #7
    //   1498: invokevirtual m_146908_ : ()F
    //   1501: f2d
    //   1502: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1505: aload #7
    //   1507: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1510: ldc_w 'pitch'
    //   1513: aload #7
    //   1515: invokevirtual m_146909_ : ()F
    //   1518: f2d
    //   1519: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1522: aload #7
    //   1524: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1527: ldc_w 'x_power'
    //   1530: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1533: ldc2_w 2.0
    //   1536: dmul
    //   1537: dstore #24
    //   1539: aload #7
    //   1541: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1544: ldc_w 'y_power'
    //   1547: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1550: ldc2_w 2.0
    //   1553: dmul
    //   1554: dstore #26
    //   1556: aload #7
    //   1558: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1561: ldc_w 'z_power'
    //   1564: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1567: ldc2_w 2.0
    //   1570: dmul
    //   1571: dstore #28
    //   1573: aload #7
    //   1575: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1578: ldc 'cnt1'
    //   1580: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1583: ldc2_w 6.0
    //   1586: dcmpl
    //   1587: ifne -> 1604
    //   1590: aload #7
    //   1592: dload #24
    //   1594: dload #26
    //   1596: dload #28
    //   1598: invokestatic execute : (Lnet/minecraft/world/entity/Entity;DDD)V
    //   1601: goto -> 1622
    //   1604: aload #7
    //   1606: new net/minecraft/world/phys/Vec3
    //   1609: dup
    //   1610: dload #24
    //   1612: dload #26
    //   1614: dload #28
    //   1616: invokespecial <init> : (DDD)V
    //   1619: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1622: aload_0
    //   1623: aload #7
    //   1625: invokevirtual m_20185_ : ()D
    //   1628: aload #7
    //   1630: invokevirtual m_20186_ : ()D
    //   1633: aload #7
    //   1635: invokevirtual m_20189_ : ()D
    //   1638: aload #7
    //   1640: dload #24
    //   1642: dload #26
    //   1644: dload #28
    //   1646: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;DDD)V
    //   1649: dload #24
    //   1651: dload #24
    //   1653: dmul
    //   1654: dload #26
    //   1656: dload #26
    //   1658: dmul
    //   1659: dadd
    //   1660: dload #28
    //   1662: dload #28
    //   1664: dmul
    //   1665: dadd
    //   1666: invokestatic sqrt : (D)D
    //   1669: dstore #30
    //   1671: dload #30
    //   1673: dconst_0
    //   1674: dcmpl
    //   1675: ifeq -> 1699
    //   1678: dload #24
    //   1680: dload #30
    //   1682: ddiv
    //   1683: dstore #24
    //   1685: dload #26
    //   1687: dload #30
    //   1689: ddiv
    //   1690: dstore #26
    //   1692: dload #28
    //   1694: dload #30
    //   1696: ddiv
    //   1697: dstore #28
    //   1699: aload #7
    //   1701: invokevirtual m_20185_ : ()D
    //   1704: dstore #10
    //   1706: aload #7
    //   1708: invokevirtual m_20186_ : ()D
    //   1711: dstore #12
    //   1713: aload #7
    //   1715: invokevirtual m_20189_ : ()D
    //   1718: dstore #14
    //   1720: aload #7
    //   1722: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1725: ldc_w 'x_knockback'
    //   1728: aload #7
    //   1730: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1733: ldc_w 'x_power'
    //   1736: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1739: dconst_1
    //   1740: dmul
    //   1741: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1744: aload #7
    //   1746: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1749: ldc_w 'y_knockback'
    //   1752: aload #7
    //   1754: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1757: ldc_w 'y_power'
    //   1760: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1763: dconst_1
    //   1764: dmul
    //   1765: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1768: aload #7
    //   1770: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1773: ldc_w 'z_knockback'
    //   1776: aload #7
    //   1778: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1781: ldc_w 'z_power'
    //   1784: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1787: dconst_1
    //   1788: dmul
    //   1789: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1792: iconst_0
    //   1793: istore #48
    //   1795: iload #48
    //   1797: dload #30
    //   1799: dconst_1
    //   1800: invokestatic max : (DD)D
    //   1803: d2i
    //   1804: if_icmpge -> 1942
    //   1807: iload #8
    //   1809: ifne -> 1907
    //   1812: aload #7
    //   1814: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1817: ldc 'Damage'
    //   1819: ldc2_w 15.0
    //   1822: dload #20
    //   1824: dmul
    //   1825: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1828: aload #7
    //   1830: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1833: ldc_w 'Range'
    //   1836: ldc2_w 4.0
    //   1839: dload #40
    //   1841: dmul
    //   1842: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1845: aload #7
    //   1847: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1850: ldc_w 'knockback'
    //   1853: ldc2_w 0.1
    //   1856: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1859: aload #7
    //   1861: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1864: ldc_w 'effect'
    //   1867: ldc2_w 5.0
    //   1870: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1873: aload #7
    //   1875: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1878: ldc 'attack'
    //   1880: iconst_1
    //   1881: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1884: aload_0
    //   1885: dload #10
    //   1887: dload #12
    //   1889: aload #7
    //   1891: invokevirtual m_20206_ : ()F
    //   1894: f2d
    //   1895: ldc2_w 0.5
    //   1898: dmul
    //   1899: dadd
    //   1900: dload #14
    //   1902: aload #7
    //   1904: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1907: iload #8
    //   1909: ifeq -> 1915
    //   1912: goto -> 1942
    //   1915: dload #10
    //   1917: dload #24
    //   1919: dadd
    //   1920: dstore #10
    //   1922: dload #12
    //   1924: dload #26
    //   1926: dadd
    //   1927: dstore #12
    //   1929: dload #14
    //   1931: dload #28
    //   1933: dadd
    //   1934: dstore #14
    //   1936: iinc #48, 1
    //   1939: goto -> 1795
    //   1942: aload #7
    //   1944: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1947: ldc_w 'x_knockback'
    //   1950: dconst_0
    //   1951: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1954: aload #7
    //   1956: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1959: ldc_w 'y_knockback'
    //   1962: dconst_0
    //   1963: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1966: aload #7
    //   1968: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1971: ldc_w 'z_knockback'
    //   1974: dconst_0
    //   1975: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1978: aload #7
    //   1980: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1983: ldc 'attack'
    //   1985: iconst_1
    //   1986: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1989: iload #8
    //   1991: ifeq -> 2227
    //   1994: dload #38
    //   1996: invokestatic round : (D)J
    //   1999: lconst_1
    //   2000: lcmp
    //   2001: iflt -> 2224
    //   2004: aload #7
    //   2006: invokevirtual m_20185_ : ()D
    //   2009: dstore #10
    //   2011: aload #7
    //   2013: invokevirtual m_20186_ : ()D
    //   2016: dstore #12
    //   2018: aload #7
    //   2020: invokevirtual m_20189_ : ()D
    //   2023: dstore #14
    //   2025: iconst_0
    //   2026: istore #48
    //   2028: iload #48
    //   2030: dload #38
    //   2032: invokestatic round : (D)J
    //   2035: l2i
    //   2036: if_icmpge -> 2170
    //   2039: iconst_1
    //   2040: istore #8
    //   2042: aload_0
    //   2043: dload #10
    //   2045: dload #24
    //   2047: dadd
    //   2048: dload #12
    //   2050: dload #14
    //   2052: aload #7
    //   2054: invokevirtual m_20206_ : ()F
    //   2057: f2d
    //   2058: aload #7
    //   2060: invokevirtual m_20205_ : ()F
    //   2063: f2d
    //   2064: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2067: ifne -> 2080
    //   2070: iconst_0
    //   2071: istore #8
    //   2073: dload #10
    //   2075: dload #24
    //   2077: dadd
    //   2078: dstore #10
    //   2080: aload_0
    //   2081: dload #10
    //   2083: dload #12
    //   2085: dload #26
    //   2087: dadd
    //   2088: dload #14
    //   2090: aload #7
    //   2092: invokevirtual m_20206_ : ()F
    //   2095: f2d
    //   2096: aload #7
    //   2098: invokevirtual m_20205_ : ()F
    //   2101: f2d
    //   2102: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2105: ifne -> 2118
    //   2108: iconst_0
    //   2109: istore #8
    //   2111: dload #12
    //   2113: dload #26
    //   2115: dadd
    //   2116: dstore #12
    //   2118: aload_0
    //   2119: dload #10
    //   2121: dload #12
    //   2123: dload #14
    //   2125: dload #28
    //   2127: dadd
    //   2128: aload #7
    //   2130: invokevirtual m_20206_ : ()F
    //   2133: f2d
    //   2134: aload #7
    //   2136: invokevirtual m_20205_ : ()F
    //   2139: f2d
    //   2140: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2143: ifne -> 2156
    //   2146: iconst_0
    //   2147: istore #8
    //   2149: dload #14
    //   2151: dload #28
    //   2153: dadd
    //   2154: dstore #14
    //   2156: iload #8
    //   2158: ifeq -> 2164
    //   2161: goto -> 2170
    //   2164: iinc #48, 1
    //   2167: goto -> 2028
    //   2170: aload #7
    //   2172: astore #48
    //   2174: aload #48
    //   2176: dload #10
    //   2178: dload #12
    //   2180: dload #14
    //   2182: invokevirtual m_6021_ : (DDD)V
    //   2185: aload #48
    //   2187: instanceof net/minecraft/server/level/ServerPlayer
    //   2190: ifeq -> 2224
    //   2193: aload #48
    //   2195: checkcast net/minecraft/server/level/ServerPlayer
    //   2198: astore #49
    //   2200: aload #49
    //   2202: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2205: dload #10
    //   2207: dload #12
    //   2209: dload #14
    //   2211: aload #48
    //   2213: invokevirtual m_146908_ : ()F
    //   2216: aload #48
    //   2218: invokevirtual m_146909_ : ()F
    //   2221: invokevirtual m_9774_ : (DDDFF)V
    //   2224: iconst_1
    //   2225: istore #8
    //   2227: iload #8
    //   2229: ifne -> 2248
    //   2232: aload #7
    //   2234: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2237: ldc 'cnt1'
    //   2239: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2242: dload #46
    //   2244: dcmpl
    //   2245: iflt -> 2284
    //   2248: aload #7
    //   2250: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2253: ldc 'cnt1'
    //   2255: dload #46
    //   2257: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2260: aload #7
    //   2262: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2265: ldc 'cnt6'
    //   2267: aload #7
    //   2269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2272: ldc 'cnt6'
    //   2274: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2277: ldc2_w 1.25
    //   2280: dadd
    //   2281: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2284: aload_0
    //   2285: ldc2_w 36.0
    //   2288: dload #40
    //   2290: dmul
    //   2291: aload #7
    //   2293: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2296: ldc_w 'pitch'
    //   2299: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2302: dconst_1
    //   2303: dload #40
    //   2305: dmul
    //   2306: ldc2_w 2.0
    //   2309: dload #40
    //   2311: dmul
    //   2312: ldc2_w 4.0
    //   2315: aload #7
    //   2317: invokevirtual m_20185_ : ()D
    //   2320: aload #7
    //   2322: invokevirtual m_20185_ : ()D
    //   2325: aload #7
    //   2327: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2330: ldc_w 'x_power'
    //   2333: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2336: dload #40
    //   2338: dmul
    //   2339: dsub
    //   2340: aload #7
    //   2342: invokevirtual m_20186_ : ()D
    //   2345: aload #7
    //   2347: invokevirtual m_20206_ : ()F
    //   2350: f2d
    //   2351: ldc2_w 0.5
    //   2354: dmul
    //   2355: dadd
    //   2356: aload #7
    //   2358: invokevirtual m_20186_ : ()D
    //   2361: aload #7
    //   2363: invokevirtual m_20206_ : ()F
    //   2366: f2d
    //   2367: ldc2_w 0.5
    //   2370: dmul
    //   2371: dadd
    //   2372: aload #7
    //   2374: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2377: ldc_w 'y_power'
    //   2380: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2383: dload #40
    //   2385: dmul
    //   2386: dsub
    //   2387: aload #7
    //   2389: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2392: ldc_w 'yaw'
    //   2395: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2398: aload #7
    //   2400: invokevirtual m_20189_ : ()D
    //   2403: aload #7
    //   2405: invokevirtual m_20189_ : ()D
    //   2408: aload #7
    //   2410: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2413: ldc_w 'z_power'
    //   2416: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2419: dload #40
    //   2421: dmul
    //   2422: dsub
    //   2423: ldc_w 'minecraft:crit'
    //   2426: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2429: aload #7
    //   2431: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2434: ldc 'cnt1'
    //   2436: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2439: dload #46
    //   2441: dcmpl
    //   2442: iflt -> 2855
    //   2445: aload #7
    //   2447: instanceof net/minecraft/world/entity/LivingEntity
    //   2450: ifeq -> 2492
    //   2453: aload #7
    //   2455: checkcast net/minecraft/world/entity/LivingEntity
    //   2458: astore #48
    //   2460: aload #48
    //   2462: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2465: invokevirtual m_5776_ : ()Z
    //   2468: ifne -> 2492
    //   2471: aload #48
    //   2473: new net/minecraft/world/effect/MobEffectInstance
    //   2476: dup
    //   2477: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   2480: iconst_2
    //   2481: bipush #9
    //   2483: iconst_0
    //   2484: iconst_0
    //   2485: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2488: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2491: pop
    //   2492: aload #7
    //   2494: new net/minecraft/world/phys/Vec3
    //   2497: dup
    //   2498: dconst_0
    //   2499: dconst_0
    //   2500: dconst_0
    //   2501: invokespecial <init> : (DDD)V
    //   2504: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2507: aload #7
    //   2509: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2512: ldc 'cnt1'
    //   2514: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2517: dload #46
    //   2519: dconst_1
    //   2520: dadd
    //   2521: dcmpl
    //   2522: ifne -> 2824
    //   2525: aload #7
    //   2527: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2530: ldc 'cnt1'
    //   2532: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2535: dstore #44
    //   2537: aload #7
    //   2539: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2542: ldc_w 'cnt2'
    //   2545: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2548: dstore #42
    //   2550: aload #7
    //   2552: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2555: ldc 'cnt1'
    //   2557: ldc2_w 9.0
    //   2560: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2563: aload #7
    //   2565: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2568: ldc_w 'cnt2'
    //   2571: dconst_0
    //   2572: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2575: aload #7
    //   2577: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2580: ldc_w 'x_knockback'
    //   2583: aload #7
    //   2585: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2588: ldc_w 'x_power'
    //   2591: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2594: dconst_1
    //   2595: dmul
    //   2596: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2599: aload #7
    //   2601: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2604: ldc_w 'y_knockback'
    //   2607: aload #7
    //   2609: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2612: ldc_w 'y_power'
    //   2615: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2618: dconst_1
    //   2619: dmul
    //   2620: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2623: aload #7
    //   2625: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2628: ldc_w 'z_knockback'
    //   2631: aload #7
    //   2633: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2636: ldc_w 'z_power'
    //   2639: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2642: dconst_1
    //   2643: dmul
    //   2644: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2647: aload #7
    //   2649: instanceof net/minecraft/world/entity/LivingEntity
    //   2652: ifeq -> 2700
    //   2655: aload #7
    //   2657: checkcast net/minecraft/world/entity/LivingEntity
    //   2660: astore #48
    //   2662: aload #48
    //   2664: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2667: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2670: invokevirtual get : ()Ljava/lang/Object;
    //   2673: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2676: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2679: ifeq -> 2700
    //   2682: aload #48
    //   2684: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2687: invokevirtual get : ()Ljava/lang/Object;
    //   2690: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2693: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2696: dconst_1
    //   2697: invokevirtual m_22100_ : (D)V
    //   2700: aload_0
    //   2701: dload_1
    //   2702: dload_3
    //   2703: dload #5
    //   2705: aload #7
    //   2707: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2710: aload #7
    //   2712: instanceof net/minecraft/world/entity/LivingEntity
    //   2715: ifeq -> 2763
    //   2718: aload #7
    //   2720: checkcast net/minecraft/world/entity/LivingEntity
    //   2723: astore #48
    //   2725: aload #48
    //   2727: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2730: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2733: invokevirtual get : ()Ljava/lang/Object;
    //   2736: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2739: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2742: ifeq -> 2763
    //   2745: aload #48
    //   2747: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2750: invokevirtual get : ()Ljava/lang/Object;
    //   2753: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2756: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2759: dconst_0
    //   2760: invokevirtual m_22100_ : (D)V
    //   2763: aload #7
    //   2765: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2768: ldc 'cnt1'
    //   2770: dload #44
    //   2772: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2775: aload #7
    //   2777: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2780: ldc_w 'cnt2'
    //   2783: dload #42
    //   2785: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2788: aload #7
    //   2790: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2793: ldc_w 'x_knockback'
    //   2796: dconst_0
    //   2797: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2800: aload #7
    //   2802: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2805: ldc_w 'y_knockback'
    //   2808: dconst_0
    //   2809: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2812: aload #7
    //   2814: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2817: ldc_w 'z_knockback'
    //   2820: dconst_0
    //   2821: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2824: aload #7
    //   2826: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2829: ldc 'cnt1'
    //   2831: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2834: dload #46
    //   2836: ldc2_w 10.0
    //   2839: dadd
    //   2840: dcmpl
    //   2841: ifle -> 2855
    //   2844: aload #7
    //   2846: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2849: ldc 'skill'
    //   2851: dconst_0
    //   2852: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2855: aload #7
    //   2857: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2860: ldc 'attack'
    //   2862: iconst_1
    //   2863: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2866: return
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
    //   #50	-> 69
    //   #51	-> 91
    //   #52	-> 113
    //   #53	-> 131
    //   #54	-> 138
    //   #55	-> 143
    //   #56	-> 162
    //   #57	-> 175
    //   #58	-> 183
    //   #60	-> 225
    //   #63	-> 261
    //   #64	-> 296
    //   #65	-> 316
    //   #66	-> 351
    //   #67	-> 371
    //   #69	-> 377
    //   #70	-> 403
    //   #71	-> 429
    //   #72	-> 455
    //   #73	-> 491
    //   #74	-> 508
    //   #75	-> 534
    //   #76	-> 555
    //   #77	-> 568
    //   #78	-> 573
    //   #79	-> 607
    //   #80	-> 637
    //   #81	-> 648
    //   #82	-> 660
    //   #83	-> 697
    //   #84	-> 734
    //   #85	-> 769
    //   #86	-> 806
    //   #89	-> 817
    //   #90	-> 834
    //   #93	-> 845
    //   #94	-> 867
    //   #96	-> 893
    //   #97	-> 910
    //   #98	-> 934
    //   #100	-> 942
    //   #101	-> 973
    //   #105	-> 994
    //   #108	-> 997
    //   #109	-> 1010
    //   #110	-> 1025
    //   #111	-> 1036
    //   #112	-> 1057
    //   #115	-> 1074
    //   #116	-> 1091
    //   #118	-> 1103
    //   #121	-> 1113
    //   #122	-> 1130
    //   #123	-> 1146
    //   #124	-> 1163
    //   #125	-> 1176
    //   #126	-> 1225
    //   #127	-> 1246
    //   #128	-> 1261
    //   #129	-> 1291
    //   #130	-> 1318
    //   #131	-> 1378
    //   #129	-> 1407
    //   #133	-> 1410
    //   #134	-> 1436
    //   #135	-> 1462
    //   #136	-> 1488
    //   #137	-> 1505
    //   #139	-> 1522
    //   #140	-> 1539
    //   #141	-> 1556
    //   #142	-> 1573
    //   #143	-> 1590
    //   #145	-> 1604
    //   #147	-> 1622
    //   #148	-> 1649
    //   #149	-> 1671
    //   #150	-> 1678
    //   #151	-> 1685
    //   #152	-> 1692
    //   #154	-> 1699
    //   #155	-> 1706
    //   #156	-> 1713
    //   #157	-> 1720
    //   #158	-> 1744
    //   #159	-> 1768
    //   #160	-> 1792
    //   #161	-> 1807
    //   #162	-> 1812
    //   #163	-> 1828
    //   #164	-> 1845
    //   #165	-> 1859
    //   #166	-> 1873
    //   #167	-> 1884
    //   #169	-> 1907
    //   #170	-> 1912
    //   #172	-> 1915
    //   #173	-> 1922
    //   #174	-> 1929
    //   #160	-> 1936
    //   #176	-> 1942
    //   #177	-> 1954
    //   #178	-> 1966
    //   #179	-> 1978
    //   #180	-> 1989
    //   #181	-> 1994
    //   #182	-> 2004
    //   #183	-> 2011
    //   #184	-> 2018
    //   #185	-> 2025
    //   #186	-> 2039
    //   #187	-> 2042
    //   #188	-> 2070
    //   #189	-> 2073
    //   #191	-> 2080
    //   #192	-> 2108
    //   #193	-> 2111
    //   #195	-> 2118
    //   #196	-> 2146
    //   #197	-> 2149
    //   #199	-> 2156
    //   #200	-> 2161
    //   #185	-> 2164
    //   #204	-> 2170
    //   #205	-> 2174
    //   #206	-> 2185
    //   #207	-> 2200
    //   #210	-> 2224
    //   #212	-> 2227
    //   #213	-> 2248
    //   #214	-> 2260
    //   #216	-> 2284
    //   #217	-> 2342
    //   #218	-> 2405
    //   #216	-> 2426
    //   #220	-> 2429
    //   #221	-> 2445
    //   #222	-> 2471
    //   #223	-> 2492
    //   #224	-> 2507
    //   #225	-> 2525
    //   #226	-> 2537
    //   #227	-> 2550
    //   #228	-> 2563
    //   #229	-> 2575
    //   #230	-> 2599
    //   #231	-> 2623
    //   #233	-> 2647
    //   #234	-> 2682
    //   #235	-> 2700
    //   #236	-> 2710
    //   #237	-> 2745
    //   #239	-> 2763
    //   #240	-> 2775
    //   #241	-> 2788
    //   #242	-> 2800
    //   #243	-> 2812
    //   #245	-> 2824
    //   #246	-> 2844
    //   #250	-> 2855
    //   #251	-> 2866
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   175	86	48	_level	Lnet/minecraft/world/level/Level;
    //   276	40	48	_livingEntity7	Lnet/minecraft/world/entity/LivingEntity;
    //   331	40	48	_livingEntity8	Lnet/minecraft/world/entity/LivingEntity;
    //   392	37	48	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   444	47	48	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   523	32	48	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   622	8	48	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   675	8	49	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   712	8	50	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   749	8	51	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   784	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   973	21	48	_setval	D
    //   1049	25	48	_level	Lnet/minecraft/world/level/Level;
    //   1176	49	48	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1238	23	48	_level	Lnet/minecraft/world/level/Level;
    //   1276	8	48	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1306	8	49	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1333	8	50	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1360	8	49	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1393	8	49	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1795	147	48	index0	I
    //   2028	142	48	index1	I
    //   2200	24	49	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2174	50	48	_ent	Lnet/minecraft/world/entity/Entity;
    //   2460	32	48	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2662	38	48	_livingEntity139	Lnet/minecraft/world/entity/LivingEntity;
    //   2725	38	48	_livingEntity140	Lnet/minecraft/world/entity/LivingEntity;
    //   0	2867	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2867	1	x	D
    //   0	2867	3	y	D
    //   0	2867	5	z	D
    //   0	2867	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2858	8	logic_a	Z
    //   12	2855	9	SUCCESS	Z
    //   15	2852	10	x_pos	D
    //   18	2849	12	y_pos	D
    //   21	2846	14	z_pos	D
    //   24	2843	16	yaw	D
    //   27	2840	18	picth	D
    //   30	2837	20	CNT6	D
    //   33	2834	22	tick	D
    //   36	2831	24	x_power	D
    //   39	2828	26	y_power	D
    //   42	2825	28	z_power	D
    //   45	2822	30	dis	D
    //   48	2819	32	HP	D
    //   51	2816	34	rnd	D
    //   54	2813	36	strength	D
    //   57	2810	38	distance	D
    //   60	2807	40	range	D
    //   63	2804	42	old_cnt2	D
    //   66	2801	44	old_cnt1	D
    //   69	2798	46	attack_time	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CrystalRollProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */