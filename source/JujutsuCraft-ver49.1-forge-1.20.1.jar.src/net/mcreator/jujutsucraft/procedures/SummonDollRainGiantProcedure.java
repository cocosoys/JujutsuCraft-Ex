package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SummonDollRainGiantProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: aconst_null
    //   7: astore #8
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
    //   45: aload #7
    //   47: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   50: ldc 'cnt1'
    //   52: aload #7
    //   54: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   57: ldc 'cnt1'
    //   59: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   62: dconst_1
    //   63: dadd
    //   64: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   67: aload #7
    //   69: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   72: ldc 'cnt1'
    //   74: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   77: ldc2_w 10.0
    //   80: dcmpg
    //   81: ifgt -> 822
    //   84: aload #7
    //   86: instanceof net/minecraft/world/entity/Mob
    //   89: ifeq -> 107
    //   92: aload #7
    //   94: checkcast net/minecraft/world/entity/Mob
    //   97: astore #32
    //   99: aload #32
    //   101: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   104: goto -> 108
    //   107: aconst_null
    //   108: instanceof net/minecraft/world/entity/LivingEntity
    //   111: ifeq -> 452
    //   114: aload #7
    //   116: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   119: new net/minecraft/world/phys/Vec3
    //   122: dup
    //   123: aload #7
    //   125: instanceof net/minecraft/world/entity/Mob
    //   128: ifeq -> 146
    //   131: aload #7
    //   133: checkcast net/minecraft/world/entity/Mob
    //   136: astore #33
    //   138: aload #33
    //   140: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   143: goto -> 147
    //   146: aconst_null
    //   147: invokevirtual m_20185_ : ()D
    //   150: aload #7
    //   152: instanceof net/minecraft/world/entity/Mob
    //   155: ifeq -> 173
    //   158: aload #7
    //   160: checkcast net/minecraft/world/entity/Mob
    //   163: astore #34
    //   165: aload #34
    //   167: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   170: goto -> 174
    //   173: aconst_null
    //   174: invokevirtual m_20186_ : ()D
    //   177: aload #7
    //   179: instanceof net/minecraft/world/entity/Mob
    //   182: ifeq -> 200
    //   185: aload #7
    //   187: checkcast net/minecraft/world/entity/Mob
    //   190: astore #33
    //   192: aload #33
    //   194: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   197: goto -> 201
    //   200: aconst_null
    //   201: invokevirtual m_20206_ : ()F
    //   204: f2d
    //   205: ldc2_w 0.5
    //   208: dmul
    //   209: dadd
    //   210: aload #7
    //   212: instanceof net/minecraft/world/entity/Mob
    //   215: ifeq -> 233
    //   218: aload #7
    //   220: checkcast net/minecraft/world/entity/Mob
    //   223: astore #33
    //   225: aload #33
    //   227: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   230: goto -> 234
    //   233: aconst_null
    //   234: invokevirtual m_20189_ : ()D
    //   237: invokespecial <init> : (DDD)V
    //   240: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   243: aload #7
    //   245: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   248: ldc 'PRESS_Z'
    //   250: iconst_0
    //   251: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   254: aload_0
    //   255: aload #7
    //   257: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   260: ldc2_w 6.0
    //   263: dcmpl
    //   264: ifle -> 424
    //   267: aload #7
    //   269: instanceof net/minecraft/world/entity/Mob
    //   272: ifeq -> 290
    //   275: aload #7
    //   277: checkcast net/minecraft/world/entity/Mob
    //   280: astore #33
    //   282: aload #33
    //   284: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   287: goto -> 291
    //   290: aconst_null
    //   291: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   294: ldc 'skill'
    //   296: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   299: dconst_0
    //   300: dcmpl
    //   301: ifeq -> 413
    //   304: aload #7
    //   306: instanceof net/minecraft/world/entity/Mob
    //   309: ifeq -> 327
    //   312: aload #7
    //   314: checkcast net/minecraft/world/entity/Mob
    //   317: astore #34
    //   319: aload #34
    //   321: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   324: goto -> 328
    //   327: aconst_null
    //   328: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   331: ldc 'skill'
    //   333: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   336: dconst_0
    //   337: dcmpl
    //   338: ifeq -> 376
    //   341: aload #7
    //   343: instanceof net/minecraft/world/entity/Mob
    //   346: ifeq -> 364
    //   349: aload #7
    //   351: checkcast net/minecraft/world/entity/Mob
    //   354: astore #35
    //   356: aload #35
    //   358: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   361: goto -> 365
    //   364: aconst_null
    //   365: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   368: ldc 'attack'
    //   370: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   373: ifne -> 413
    //   376: aload #7
    //   378: instanceof net/minecraft/world/entity/Mob
    //   381: ifeq -> 399
    //   384: aload #7
    //   386: checkcast net/minecraft/world/entity/Mob
    //   389: astore #36
    //   391: aload #36
    //   393: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   396: goto -> 400
    //   399: aconst_null
    //   400: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   403: ldc 'Damage'
    //   405: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   408: dconst_0
    //   409: dcmpl
    //   410: ifne -> 424
    //   413: aload #7
    //   415: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   418: ldc 'PRESS_Z'
    //   420: iconst_1
    //   421: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   424: aload #7
    //   426: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   429: ldc 'cnt6'
    //   431: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   434: ldc2_w 5.0
    //   437: dcmpl
    //   438: iflt -> 452
    //   441: aload #7
    //   443: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   446: ldc 'PRESS_Z'
    //   448: iconst_0
    //   449: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   452: aload #7
    //   454: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   457: ldc 'PRESS_Z'
    //   459: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   462: ifeq -> 786
    //   465: aload #7
    //   467: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   470: ldc 'cnt1'
    //   472: aload #7
    //   474: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   477: ldc 'cnt1'
    //   479: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   482: ldc2_w 9.0
    //   485: invokestatic min : (DD)D
    //   488: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   491: aload #7
    //   493: instanceof net/minecraft/world/entity/LivingEntity
    //   496: ifeq -> 537
    //   499: aload #7
    //   501: checkcast net/minecraft/world/entity/LivingEntity
    //   504: astore #32
    //   506: aload #32
    //   508: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   511: invokevirtual m_5776_ : ()Z
    //   514: ifne -> 537
    //   517: aload #32
    //   519: new net/minecraft/world/effect/MobEffectInstance
    //   522: dup
    //   523: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   526: iconst_5
    //   527: iconst_4
    //   528: iconst_0
    //   529: iconst_0
    //   530: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   533: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   536: pop
    //   537: aload #7
    //   539: instanceof net/minecraft/world/entity/LivingEntity
    //   542: ifeq -> 599
    //   545: aload #7
    //   547: checkcast net/minecraft/world/entity/LivingEntity
    //   550: astore #32
    //   552: aload #32
    //   554: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   557: invokevirtual m_5776_ : ()Z
    //   560: ifne -> 599
    //   563: aload #32
    //   565: new net/minecraft/world/effect/MobEffectInstance
    //   568: dup
    //   569: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   572: invokevirtual get : ()Ljava/lang/Object;
    //   575: checkcast net/minecraft/world/effect/MobEffect
    //   578: aload #7
    //   580: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   583: ldc 'COOLDOWN_TICKS'
    //   585: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   588: d2i
    //   589: iconst_0
    //   590: iconst_0
    //   591: iconst_0
    //   592: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   595: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   598: pop
    //   599: aload #7
    //   601: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   604: ldc 'cnt6'
    //   606: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   609: ldc2_w 5.0
    //   612: dcmpg
    //   613: ifge -> 786
    //   616: aload #7
    //   618: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   621: ldc 'cnt6'
    //   623: aload #7
    //   625: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   628: ldc 'cnt6'
    //   630: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   633: ldc2_w 0.1
    //   636: dadd
    //   637: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   640: aload #7
    //   642: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   645: ldc 'cnt6'
    //   647: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   650: ldc2_w 5.0
    //   653: dcmpl
    //   654: ifle -> 726
    //   657: aload #7
    //   659: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   662: ldc 'cnt6'
    //   664: ldc2_w 5.0
    //   667: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   670: aload_0
    //   671: instanceof net/minecraft/world/level/Level
    //   674: ifeq -> 726
    //   677: aload_0
    //   678: checkcast net/minecraft/world/level/Level
    //   681: astore #32
    //   683: aload #32
    //   685: invokevirtual m_5776_ : ()Z
    //   688: ifne -> 726
    //   691: aload #32
    //   693: aconst_null
    //   694: aload #7
    //   696: invokevirtual m_20185_ : ()D
    //   699: aload #7
    //   701: invokevirtual m_20186_ : ()D
    //   704: aload #7
    //   706: invokevirtual m_20206_ : ()F
    //   709: fconst_0
    //   710: fmul
    //   711: f2d
    //   712: dadd
    //   713: aload #7
    //   715: invokevirtual m_20189_ : ()D
    //   718: fconst_0
    //   719: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   722: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   725: pop
    //   726: aload #7
    //   728: instanceof net/minecraft/world/entity/player/Player
    //   731: ifeq -> 786
    //   734: aload #7
    //   736: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   739: aconst_null
    //   740: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   743: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   746: dup
    //   747: invokespecial <init> : ()V
    //   750: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   753: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   756: getfield PlayerCursePowerChange : D
    //   759: ldc2_w 2.0
    //   762: dsub
    //   763: dstore #32
    //   765: aload #7
    //   767: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   770: aconst_null
    //   771: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   774: dload #32
    //   776: aload #7
    //   778: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   783: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   786: aload #7
    //   788: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   791: ldc 'cnt6'
    //   793: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   796: ldc2_w 5.0
    //   799: dcmpl
    //   800: iflt -> 815
    //   803: aload_0
    //   804: aload #7
    //   806: ldc2_w 10.0
    //   809: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   812: goto -> 822
    //   815: aload_0
    //   816: aload #7
    //   818: dconst_0
    //   819: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   822: aload #7
    //   824: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   827: ldc 'cnt1'
    //   829: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   832: ldc2_w 11.0
    //   835: dcmpl
    //   836: iflt -> 2644
    //   839: aload #7
    //   841: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   844: ldc 'cnt1'
    //   846: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   849: ldc2_w 11.0
    //   852: dcmpl
    //   853: ifne -> 1293
    //   856: aload #7
    //   858: instanceof net/minecraft/world/entity/LivingEntity
    //   861: ifeq -> 880
    //   864: aload #7
    //   866: checkcast net/minecraft/world/entity/LivingEntity
    //   869: astore #32
    //   871: aload #32
    //   873: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   876: iconst_1
    //   877: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   880: aload #7
    //   882: instanceof net/minecraft/world/entity/LivingEntity
    //   885: ifeq -> 935
    //   888: aload #7
    //   890: checkcast net/minecraft/world/entity/LivingEntity
    //   893: astore #32
    //   895: aload #32
    //   897: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   900: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   903: invokevirtual get : ()Ljava/lang/Object;
    //   906: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   909: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   912: ifeq -> 935
    //   915: aload #32
    //   917: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   920: invokevirtual get : ()Ljava/lang/Object;
    //   923: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   926: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   929: ldc2_w 4.0
    //   932: invokevirtual m_22100_ : (D)V
    //   935: aload_0
    //   936: aload #7
    //   938: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   941: aload_0
    //   942: instanceof net/minecraft/world/level/Level
    //   945: ifeq -> 1040
    //   948: aload_0
    //   949: checkcast net/minecraft/world/level/Level
    //   952: astore #32
    //   954: aload #32
    //   956: invokevirtual m_5776_ : ()Z
    //   959: ifne -> 1004
    //   962: aload #32
    //   964: aconst_null
    //   965: dload_1
    //   966: dload_3
    //   967: dload #5
    //   969: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   972: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   975: new net/minecraft/resources/ResourceLocation
    //   978: dup
    //   979: ldc_w 'entity.player.attack.sweep'
    //   982: invokespecial <init> : (Ljava/lang/String;)V
    //   985: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   990: checkcast net/minecraft/sounds/SoundEvent
    //   993: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   996: fconst_2
    //   997: fconst_1
    //   998: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1001: goto -> 1040
    //   1004: aload #32
    //   1006: dload_1
    //   1007: dload_3
    //   1008: dload #5
    //   1010: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1013: new net/minecraft/resources/ResourceLocation
    //   1016: dup
    //   1017: ldc_w 'entity.player.attack.sweep'
    //   1020: invokespecial <init> : (Ljava/lang/String;)V
    //   1023: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1028: checkcast net/minecraft/sounds/SoundEvent
    //   1031: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1034: fconst_2
    //   1035: fconst_1
    //   1036: iconst_0
    //   1037: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1040: aload_0
    //   1041: instanceof net/minecraft/world/level/Level
    //   1044: ifeq -> 1143
    //   1047: aload_0
    //   1048: checkcast net/minecraft/world/level/Level
    //   1051: astore #32
    //   1053: aload #32
    //   1055: invokevirtual m_5776_ : ()Z
    //   1058: ifne -> 1105
    //   1061: aload #32
    //   1063: aconst_null
    //   1064: dload_1
    //   1065: dload_3
    //   1066: dload #5
    //   1068: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1071: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1074: new net/minecraft/resources/ResourceLocation
    //   1077: dup
    //   1078: ldc_w 'entity.player.attack.sweep'
    //   1081: invokespecial <init> : (Ljava/lang/String;)V
    //   1084: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1089: checkcast net/minecraft/sounds/SoundEvent
    //   1092: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1095: fconst_2
    //   1096: ldc_w 0.75
    //   1099: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1102: goto -> 1143
    //   1105: aload #32
    //   1107: dload_1
    //   1108: dload_3
    //   1109: dload #5
    //   1111: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1114: new net/minecraft/resources/ResourceLocation
    //   1117: dup
    //   1118: ldc_w 'entity.player.attack.sweep'
    //   1121: invokespecial <init> : (Ljava/lang/String;)V
    //   1124: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1129: checkcast net/minecraft/sounds/SoundEvent
    //   1132: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1135: fconst_2
    //   1136: ldc_w 0.75
    //   1139: iconst_0
    //   1140: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1143: aload_0
    //   1144: instanceof net/minecraft/world/level/Level
    //   1147: ifeq -> 1246
    //   1150: aload_0
    //   1151: checkcast net/minecraft/world/level/Level
    //   1154: astore #32
    //   1156: aload #32
    //   1158: invokevirtual m_5776_ : ()Z
    //   1161: ifne -> 1208
    //   1164: aload #32
    //   1166: aconst_null
    //   1167: dload_1
    //   1168: dload_3
    //   1169: dload #5
    //   1171: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1174: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1177: new net/minecraft/resources/ResourceLocation
    //   1180: dup
    //   1181: ldc_w 'entity.player.attack.sweep'
    //   1184: invokespecial <init> : (Ljava/lang/String;)V
    //   1187: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1192: checkcast net/minecraft/sounds/SoundEvent
    //   1195: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1198: fconst_2
    //   1199: ldc_w 0.5
    //   1202: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1205: goto -> 1246
    //   1208: aload #32
    //   1210: dload_1
    //   1211: dload_3
    //   1212: dload #5
    //   1214: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1217: new net/minecraft/resources/ResourceLocation
    //   1220: dup
    //   1221: ldc_w 'entity.player.attack.sweep'
    //   1224: invokespecial <init> : (Ljava/lang/String;)V
    //   1227: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1232: checkcast net/minecraft/sounds/SoundEvent
    //   1235: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1238: fconst_2
    //   1239: ldc_w 0.5
    //   1242: iconst_0
    //   1243: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1246: aload #7
    //   1248: instanceof net/minecraft/world/entity/LivingEntity
    //   1251: ifeq -> 1293
    //   1254: aload #7
    //   1256: checkcast net/minecraft/world/entity/LivingEntity
    //   1259: astore #32
    //   1261: aload #32
    //   1263: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1266: invokevirtual m_5776_ : ()Z
    //   1269: ifne -> 1293
    //   1272: aload #32
    //   1274: new net/minecraft/world/effect/MobEffectInstance
    //   1277: dup
    //   1278: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1281: bipush #10
    //   1283: iconst_4
    //   1284: iconst_0
    //   1285: iconst_0
    //   1286: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1289: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1292: pop
    //   1293: aload #7
    //   1295: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1298: ldc 'cnt1'
    //   1300: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1303: ldc2_w 20.0
    //   1306: dcmpl
    //   1307: ifne -> 2616
    //   1310: aload #7
    //   1312: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1315: ldc_w 'friend_num'
    //   1318: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1321: dconst_0
    //   1322: dcmpl
    //   1323: ifne -> 1340
    //   1326: aload #7
    //   1328: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1331: ldc_w 'friend_num'
    //   1334: invokestatic random : ()D
    //   1337: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1340: ldc2_w 6.0
    //   1343: dstore #30
    //   1345: iconst_0
    //   1346: istore #32
    //   1348: iload #32
    //   1350: bipush #8
    //   1352: if_icmpge -> 1713
    //   1355: aload #7
    //   1357: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1360: new net/minecraft/world/level/ClipContext
    //   1363: dup
    //   1364: aload #7
    //   1366: fconst_1
    //   1367: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1370: aload #7
    //   1372: fconst_1
    //   1373: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1376: aload #7
    //   1378: fconst_1
    //   1379: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1382: dload #30
    //   1384: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1387: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1390: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   1393: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1396: aload #7
    //   1398: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1401: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1404: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1407: invokevirtual m_123341_ : ()I
    //   1410: i2d
    //   1411: dstore #12
    //   1413: aload #7
    //   1415: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1418: new net/minecraft/world/level/ClipContext
    //   1421: dup
    //   1422: aload #7
    //   1424: fconst_1
    //   1425: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1428: aload #7
    //   1430: fconst_1
    //   1431: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1434: aload #7
    //   1436: fconst_1
    //   1437: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1440: dload #30
    //   1442: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1445: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1448: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   1451: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1454: aload #7
    //   1456: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1459: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1462: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1465: invokevirtual m_123342_ : ()I
    //   1468: i2d
    //   1469: dstore #14
    //   1471: aload #7
    //   1473: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1476: new net/minecraft/world/level/ClipContext
    //   1479: dup
    //   1480: aload #7
    //   1482: fconst_1
    //   1483: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1486: aload #7
    //   1488: fconst_1
    //   1489: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1492: aload #7
    //   1494: fconst_1
    //   1495: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1498: dload #30
    //   1500: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1503: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1506: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   1509: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1512: aload #7
    //   1514: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1517: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1520: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1523: invokevirtual m_123343_ : ()I
    //   1526: i2d
    //   1527: dstore #16
    //   1529: new net/minecraft/world/phys/Vec3
    //   1532: dup
    //   1533: dload #12
    //   1535: dload #14
    //   1537: dload #16
    //   1539: invokespecial <init> : (DDD)V
    //   1542: astore #33
    //   1544: aload_0
    //   1545: ldc net/minecraft/world/entity/Entity
    //   1547: new net/minecraft/world/phys/AABB
    //   1550: dup
    //   1551: aload #33
    //   1553: aload #33
    //   1555: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1558: ldc2_w 6.0
    //   1561: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1564: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1569: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1574: astore #34
    //   1576: aload #34
    //   1578: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1583: astore #35
    //   1585: aload #35
    //   1587: invokeinterface hasNext : ()Z
    //   1592: ifeq -> 1691
    //   1595: aload #35
    //   1597: invokeinterface next : ()Ljava/lang/Object;
    //   1602: checkcast net/minecraft/world/entity/Entity
    //   1605: astore #36
    //   1607: aload #7
    //   1609: aload #36
    //   1611: if_acmpeq -> 1688
    //   1614: aload_0
    //   1615: aload #7
    //   1617: aload #36
    //   1619: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1622: ifeq -> 1688
    //   1625: aload #36
    //   1627: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1630: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1633: new net/minecraft/resources/ResourceLocation
    //   1636: dup
    //   1637: ldc_w 'forge:ranged_ammo'
    //   1640: invokespecial <init> : (Ljava/lang/String;)V
    //   1643: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1646: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1649: ifne -> 1688
    //   1652: iconst_1
    //   1653: istore #9
    //   1655: aload #36
    //   1657: invokevirtual m_20185_ : ()D
    //   1660: dstore #12
    //   1662: aload #36
    //   1664: invokevirtual m_20186_ : ()D
    //   1667: aload #36
    //   1669: invokevirtual m_20206_ : ()F
    //   1672: fconst_1
    //   1673: fmul
    //   1674: f2d
    //   1675: dadd
    //   1676: dstore #14
    //   1678: aload #36
    //   1680: invokevirtual m_20189_ : ()D
    //   1683: dstore #16
    //   1685: goto -> 1691
    //   1688: goto -> 1585
    //   1691: iload #9
    //   1693: ifeq -> 1699
    //   1696: goto -> 1713
    //   1699: dload #30
    //   1701: ldc2_w 6.0
    //   1704: dadd
    //   1705: dstore #30
    //   1707: iinc #32, 1
    //   1710: goto -> 1348
    //   1713: dload #14
    //   1715: ldc2_w 12.0
    //   1718: dadd
    //   1719: dstore #14
    //   1721: aload #7
    //   1723: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1726: ldc_w 'NameRanged'
    //   1729: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1732: dconst_0
    //   1733: dcmpl
    //   1734: ifne -> 1751
    //   1737: aload #7
    //   1739: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1742: ldc_w 'NameRanged'
    //   1745: invokestatic random : ()D
    //   1748: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1751: aload_0
    //   1752: instanceof net/minecraft/server/level/ServerLevel
    //   1755: ifeq -> 2616
    //   1758: aload_0
    //   1759: checkcast net/minecraft/server/level/ServerLevel
    //   1762: astore #32
    //   1764: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.DOLL_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1767: invokevirtual get : ()Ljava/lang/Object;
    //   1770: checkcast net/minecraft/world/entity/EntityType
    //   1773: aload #32
    //   1775: aconst_null
    //   1776: aconst_null
    //   1777: dload #12
    //   1779: dload #14
    //   1781: dload #16
    //   1783: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1786: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1789: iconst_0
    //   1790: iconst_0
    //   1791: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1794: astore #33
    //   1796: aload #33
    //   1798: ifnull -> 2616
    //   1801: aload #33
    //   1803: aload_0
    //   1804: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1809: invokeinterface m_188501_ : ()F
    //   1814: ldc_w 360.0
    //   1817: fmul
    //   1818: invokevirtual m_146922_ : (F)V
    //   1821: aload #33
    //   1823: instanceof net/minecraft/world/entity/LivingEntity
    //   1826: ifeq -> 1876
    //   1829: aload #33
    //   1831: checkcast net/minecraft/world/entity/LivingEntity
    //   1834: astore #34
    //   1836: aload #34
    //   1838: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1841: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1844: invokevirtual get : ()Ljava/lang/Object;
    //   1847: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1850: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1853: ifeq -> 1876
    //   1856: aload #34
    //   1858: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1861: invokevirtual get : ()Ljava/lang/Object;
    //   1864: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1867: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1870: ldc2_w 4.0
    //   1873: invokevirtual m_22100_ : (D)V
    //   1876: aload #33
    //   1878: instanceof net/minecraft/world/entity/LivingEntity
    //   1881: ifeq -> 2039
    //   1884: aload #33
    //   1886: checkcast net/minecraft/world/entity/LivingEntity
    //   1889: astore #34
    //   1891: aload #34
    //   1893: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1896: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1899: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1902: ifeq -> 2039
    //   1905: aload #34
    //   1907: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1910: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1913: aload #33
    //   1915: instanceof net/minecraft/world/entity/LivingEntity
    //   1918: ifeq -> 1956
    //   1921: aload #33
    //   1923: checkcast net/minecraft/world/entity/LivingEntity
    //   1926: astore #35
    //   1928: aload #35
    //   1930: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1933: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1936: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1939: ifeq -> 1956
    //   1942: aload #35
    //   1944: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1947: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1950: invokevirtual m_22115_ : ()D
    //   1953: goto -> 1957
    //   1956: dconst_0
    //   1957: iconst_1
    //   1958: aload #7
    //   1960: instanceof net/minecraft/world/entity/LivingEntity
    //   1963: ifeq -> 2030
    //   1966: aload #7
    //   1968: checkcast net/minecraft/world/entity/LivingEntity
    //   1971: astore #36
    //   1973: aload #36
    //   1975: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1978: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1981: ifeq -> 2030
    //   1984: aload #7
    //   1986: instanceof net/minecraft/world/entity/LivingEntity
    //   1989: ifeq -> 2024
    //   1992: aload #7
    //   1994: checkcast net/minecraft/world/entity/LivingEntity
    //   1997: astore #37
    //   1999: aload #37
    //   2001: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2004: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2007: ifeq -> 2024
    //   2010: aload #37
    //   2012: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2015: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2018: invokevirtual m_19564_ : ()I
    //   2021: goto -> 2025
    //   2024: iconst_0
    //   2025: iconst_1
    //   2026: iadd
    //   2027: goto -> 2031
    //   2030: iconst_0
    //   2031: imul
    //   2032: iconst_3
    //   2033: imul
    //   2034: i2d
    //   2035: dadd
    //   2036: invokevirtual m_22100_ : (D)V
    //   2039: aload #33
    //   2041: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2044: ldc_w 'LevelResistance'
    //   2047: aload #7
    //   2049: instanceof net/minecraft/world/entity/LivingEntity
    //   2052: ifeq -> 2088
    //   2055: aload #7
    //   2057: checkcast net/minecraft/world/entity/LivingEntity
    //   2060: astore #34
    //   2062: aload #34
    //   2064: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2067: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2070: ifeq -> 2088
    //   2073: aload #34
    //   2075: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2078: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2081: invokevirtual m_19564_ : ()I
    //   2084: i2d
    //   2085: goto -> 2089
    //   2088: dconst_0
    //   2089: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2092: aload #33
    //   2094: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2097: ldc_w 'OWNER_UUID'
    //   2100: aload #7
    //   2102: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   2105: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   2108: aload #33
    //   2110: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2113: ldc_w 'friend_num'
    //   2116: aload #7
    //   2118: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2121: ldc_w 'friend_num'
    //   2124: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2127: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2130: aload #33
    //   2132: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2135: ldc_w 'friend_num_worker'
    //   2138: aload #7
    //   2140: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2143: ldc_w 'friend_num'
    //   2146: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2149: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2152: aload #33
    //   2154: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2157: ldc_w 'NameRanged_ranged'
    //   2160: aload #7
    //   2162: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2165: ldc_w 'NameRanged'
    //   2168: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2171: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2174: aload #33
    //   2176: astore #34
    //   2178: aload #34
    //   2180: aload #7
    //   2182: invokevirtual m_146908_ : ()F
    //   2185: invokevirtual m_146922_ : (F)V
    //   2188: aload #34
    //   2190: ldc_w 90.0
    //   2193: invokevirtual m_146926_ : (F)V
    //   2196: aload #34
    //   2198: aload #34
    //   2200: invokevirtual m_146908_ : ()F
    //   2203: invokevirtual m_5618_ : (F)V
    //   2206: aload #34
    //   2208: aload #34
    //   2210: invokevirtual m_146908_ : ()F
    //   2213: invokevirtual m_5616_ : (F)V
    //   2216: aload #34
    //   2218: aload #34
    //   2220: invokevirtual m_146908_ : ()F
    //   2223: putfield f_19859_ : F
    //   2226: aload #34
    //   2228: aload #34
    //   2230: invokevirtual m_146909_ : ()F
    //   2233: putfield f_19860_ : F
    //   2236: aload #34
    //   2238: instanceof net/minecraft/world/entity/LivingEntity
    //   2241: ifeq -> 2271
    //   2244: aload #34
    //   2246: checkcast net/minecraft/world/entity/LivingEntity
    //   2249: astore #35
    //   2251: aload #35
    //   2253: aload #35
    //   2255: invokevirtual m_146908_ : ()F
    //   2258: putfield f_20884_ : F
    //   2261: aload #35
    //   2263: aload #35
    //   2265: invokevirtual m_146908_ : ()F
    //   2268: putfield f_20886_ : F
    //   2271: aload #33
    //   2273: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2276: ldc_w 'Player'
    //   2279: aload #7
    //   2281: instanceof net/minecraft/world/entity/player/Player
    //   2284: ifne -> 2301
    //   2287: aload #7
    //   2289: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2292: ldc_w 'Player'
    //   2295: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2298: ifeq -> 2305
    //   2301: iconst_1
    //   2302: goto -> 2306
    //   2305: iconst_0
    //   2306: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2309: aload #33
    //   2311: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2314: ldc_w 'JujutsuSorcerer'
    //   2317: aload #7
    //   2319: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2322: ldc_w 'JujutsuSorcerer'
    //   2325: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2328: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2331: aload #33
    //   2333: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2336: ldc_w 'CurseUser'
    //   2339: aload #7
    //   2341: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2344: ldc_w 'CurseUser'
    //   2347: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2350: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2353: aload #33
    //   2355: instanceof net/mcreator/jujutsucraft/entity/Doll1Entity
    //   2358: ifeq -> 2383
    //   2361: aload #33
    //   2363: checkcast net/mcreator/jujutsucraft/entity/Doll1Entity
    //   2366: astore #34
    //   2368: aload #34
    //   2370: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   2373: getstatic net/mcreator/jujutsucraft/entity/Doll1Entity.DATA_move : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   2376: iconst_1
    //   2377: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   2380: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   2383: aload #33
    //   2385: instanceof net/minecraft/world/entity/LivingEntity
    //   2388: ifeq -> 2436
    //   2391: aload #33
    //   2393: checkcast net/minecraft/world/entity/LivingEntity
    //   2396: astore #34
    //   2398: aload #34
    //   2400: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2403: invokevirtual m_5776_ : ()Z
    //   2406: ifne -> 2436
    //   2409: aload #34
    //   2411: new net/minecraft/world/effect/MobEffectInstance
    //   2414: dup
    //   2415: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   2418: invokevirtual get : ()Ljava/lang/Object;
    //   2421: checkcast net/minecraft/world/effect/MobEffect
    //   2424: bipush #50
    //   2426: iconst_0
    //   2427: iconst_0
    //   2428: iconst_0
    //   2429: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2432: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2435: pop
    //   2436: aload #33
    //   2438: instanceof net/minecraft/world/entity/LivingEntity
    //   2441: ifeq -> 2490
    //   2444: aload #33
    //   2446: checkcast net/minecraft/world/entity/LivingEntity
    //   2449: astore #34
    //   2451: aload #34
    //   2453: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2456: invokevirtual m_5776_ : ()Z
    //   2459: ifne -> 2490
    //   2462: aload #34
    //   2464: new net/minecraft/world/effect/MobEffectInstance
    //   2467: dup
    //   2468: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2471: invokevirtual get : ()Ljava/lang/Object;
    //   2474: checkcast net/minecraft/world/effect/MobEffect
    //   2477: ldc_w 2147483647
    //   2480: iconst_0
    //   2481: iconst_0
    //   2482: iconst_0
    //   2483: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2486: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2489: pop
    //   2490: aload #33
    //   2492: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2495: ldc 'skill'
    //   2497: ldc2_w 1606.0
    //   2500: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2503: aload #33
    //   2505: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2508: ldc_w 'cnt3'
    //   2511: dconst_1
    //   2512: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2515: aload #33
    //   2517: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2520: ldc 'cnt6'
    //   2522: ldc2_w 5.0
    //   2525: aload #7
    //   2527: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2530: ldc 'cnt6'
    //   2532: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2535: dadd
    //   2536: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2539: aload #33
    //   2541: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2544: ldc_w 'x_power'
    //   2547: dconst_0
    //   2548: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2551: aload #33
    //   2553: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2556: ldc_w 'y_power'
    //   2559: ldc2_w -3.0
    //   2562: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2565: aload #33
    //   2567: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2570: ldc_w 'z_power'
    //   2573: dconst_0
    //   2574: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2577: aload #33
    //   2579: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2582: ldc_w 'yaw'
    //   2585: aload #7
    //   2587: invokevirtual m_146908_ : ()F
    //   2590: f2d
    //   2591: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2594: aload #33
    //   2596: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2599: ldc_w 'pitch'
    //   2602: ldc2_w 90.0
    //   2605: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2608: aload #32
    //   2610: aload #33
    //   2612: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2615: pop
    //   2616: aload #7
    //   2618: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2621: ldc 'cnt1'
    //   2623: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2626: ldc2_w 25.0
    //   2629: dcmpl
    //   2630: ifle -> 2644
    //   2633: aload #7
    //   2635: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2638: ldc 'skill'
    //   2640: dconst_0
    //   2641: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2644: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #37	-> 0
    //   #38	-> 5
    //   #39	-> 6
    //   #40	-> 9
    //   #41	-> 12
    //   #42	-> 15
    //   #43	-> 18
    //   #44	-> 21
    //   #45	-> 24
    //   #46	-> 27
    //   #47	-> 30
    //   #48	-> 33
    //   #49	-> 36
    //   #50	-> 39
    //   #51	-> 42
    //   #52	-> 45
    //   #53	-> 67
    //   #54	-> 84
    //   #55	-> 114
    //   #56	-> 123
    //   #57	-> 150
    //   #58	-> 210
    //   #55	-> 240
    //   #59	-> 243
    //   #60	-> 254
    //   #61	-> 267
    //   #62	-> 304
    //   #63	-> 341
    //   #64	-> 376
    //   #65	-> 413
    //   #68	-> 424
    //   #69	-> 441
    //   #72	-> 452
    //   #73	-> 465
    //   #74	-> 491
    //   #75	-> 517
    //   #76	-> 537
    //   #77	-> 563
    //   #78	-> 599
    //   #79	-> 616
    //   #80	-> 640
    //   #81	-> 657
    //   #82	-> 670
    //   #83	-> 691
    //   #85	-> 726
    //   #87	-> 734
    //   #88	-> 765
    //   #96	-> 786
    //   #97	-> 803
    //   #99	-> 815
    //   #102	-> 822
    //   #103	-> 839
    //   #104	-> 856
    //   #105	-> 871
    //   #106	-> 880
    //   #107	-> 915
    //   #108	-> 935
    //   #109	-> 941
    //   #110	-> 954
    //   #111	-> 962
    //   #113	-> 1004
    //   #116	-> 1040
    //   #117	-> 1053
    //   #118	-> 1061
    //   #120	-> 1105
    //   #123	-> 1143
    //   #124	-> 1156
    //   #125	-> 1164
    //   #127	-> 1208
    //   #130	-> 1246
    //   #131	-> 1272
    //   #133	-> 1293
    //   #134	-> 1310
    //   #135	-> 1326
    //   #137	-> 1340
    //   #138	-> 1345
    //   #139	-> 1355
    //   #140	-> 1413
    //   #141	-> 1471
    //   #143	-> 1529
    //   #144	-> 1544
    //   #145	-> 1576
    //   #146	-> 1607
    //   #147	-> 1614
    //   #148	-> 1652
    //   #149	-> 1655
    //   #150	-> 1662
    //   #151	-> 1678
    //   #152	-> 1685
    //   #155	-> 1688
    //   #157	-> 1691
    //   #158	-> 1696
    //   #160	-> 1699
    //   #138	-> 1707
    //   #162	-> 1713
    //   #163	-> 1721
    //   #164	-> 1737
    //   #166	-> 1751
    //   #167	-> 1764
    //   #168	-> 1796
    //   #169	-> 1801
    //   #170	-> 1821
    //   #171	-> 1856
    //   #172	-> 1876
    //   #173	-> 1905
    //   #174	-> 1913
    //   #175	-> 1958
    //   #176	-> 1984
    //   #177	-> 2030
    //   #173	-> 2036
    //   #178	-> 2039
    //   #179	-> 2092
    //   #180	-> 2108
    //   #181	-> 2130
    //   #182	-> 2152
    //   #184	-> 2174
    //   #185	-> 2178
    //   #186	-> 2188
    //   #187	-> 2196
    //   #188	-> 2206
    //   #189	-> 2216
    //   #190	-> 2226
    //   #191	-> 2236
    //   #192	-> 2251
    //   #193	-> 2261
    //   #196	-> 2271
    //   #197	-> 2309
    //   #198	-> 2331
    //   #199	-> 2353
    //   #200	-> 2368
    //   #201	-> 2383
    //   #202	-> 2409
    //   #203	-> 2436
    //   #204	-> 2462
    //   #205	-> 2490
    //   #206	-> 2503
    //   #207	-> 2515
    //   #208	-> 2539
    //   #209	-> 2551
    //   #210	-> 2565
    //   #211	-> 2577
    //   #212	-> 2594
    //   #213	-> 2608
    //   #217	-> 2616
    //   #218	-> 2633
    //   #221	-> 2644
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   99	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   138	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   165	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   192	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   225	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   282	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   319	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   356	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   391	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   506	31	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   552	47	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   683	43	32	_level	Lnet/minecraft/world/level/Level;
    //   765	21	32	_setval	D
    //   871	9	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   895	40	32	_livingEntity47	Lnet/minecraft/world/entity/LivingEntity;
    //   954	86	32	_level	Lnet/minecraft/world/level/Level;
    //   1053	90	32	_level	Lnet/minecraft/world/level/Level;
    //   1156	90	32	_level	Lnet/minecraft/world/level/Level;
    //   1261	32	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1607	81	36	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1544	147	33	_center	Lnet/minecraft/world/phys/Vec3;
    //   1576	115	34	_entfound	Ljava/util/List;
    //   1348	365	32	index0	I
    //   1836	40	34	_livingEntity68	Lnet/minecraft/world/entity/LivingEntity;
    //   1928	28	35	_livingEntity70	Lnet/minecraft/world/entity/LivingEntity;
    //   1999	25	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1973	57	36	_livEnt71	Lnet/minecraft/world/entity/LivingEntity;
    //   1891	148	34	_livingEntity74	Lnet/minecraft/world/entity/LivingEntity;
    //   2062	26	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2251	20	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2178	93	34	_ent	Lnet/minecraft/world/entity/Entity;
    //   2368	15	34	_datEntSetI	Lnet/mcreator/jujutsucraft/entity/Doll1Entity;
    //   2398	38	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2451	39	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1796	820	33	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1764	852	32	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	2645	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2645	1	x	D
    //   0	2645	3	y	D
    //   0	2645	5	z	D
    //   0	2645	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2636	8	target_entity	Lnet/minecraft/world/entity/Entity;
    //   12	2633	9	SUCCESS	Z
    //   15	2630	10	size	D
    //   18	2627	12	x_pos	D
    //   21	2624	14	y_pos	D
    //   24	2621	16	z_pos	D
    //   27	2618	18	NUM1	D
    //   30	2615	20	picth	D
    //   33	2612	22	yaw	D
    //   36	2609	24	HP	D
    //   39	2606	26	distance	D
    //   42	2603	28	pitch	D
    //   45	2600	30	dis	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1576	115	34	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SummonDollRainGiantProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */