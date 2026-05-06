package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIRozetsuProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: dconst_0
    //   13: dstore #12
    //   15: dconst_0
    //   16: dstore #14
    //   18: dconst_0
    //   19: dstore #16
    //   21: dconst_0
    //   22: dstore #18
    //   24: dconst_0
    //   25: dstore #20
    //   27: dconst_0
    //   28: dstore #22
    //   30: dconst_0
    //   31: dstore #24
    //   33: dconst_0
    //   34: dstore #26
    //   36: iconst_0
    //   37: istore #28
    //   39: aload #7
    //   41: invokevirtual m_6084_ : ()Z
    //   44: ifeq -> 2470
    //   47: aload #7
    //   49: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   52: ldc 'transform'
    //   54: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   57: dconst_0
    //   58: dcmpl
    //   59: ifle -> 1049
    //   62: aload #7
    //   64: instanceof net/minecraft/world/entity/LivingEntity
    //   67: ifeq -> 110
    //   70: aload #7
    //   72: checkcast net/minecraft/world/entity/LivingEntity
    //   75: astore #29
    //   77: aload #29
    //   79: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   82: invokevirtual m_5776_ : ()Z
    //   85: ifne -> 110
    //   88: aload #29
    //   90: new net/minecraft/world/effect/MobEffectInstance
    //   93: dup
    //   94: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   97: bipush #10
    //   99: bipush #9
    //   101: iconst_0
    //   102: iconst_0
    //   103: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   106: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   109: pop
    //   110: aload #7
    //   112: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   115: ldc 'transform'
    //   117: aload #7
    //   119: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   122: ldc 'transform'
    //   124: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   127: dconst_1
    //   128: dadd
    //   129: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   132: aload #7
    //   134: instanceof net/minecraft/world/entity/LivingEntity
    //   137: ifeq -> 187
    //   140: aload #7
    //   142: checkcast net/minecraft/world/entity/LivingEntity
    //   145: astore #29
    //   147: aload #29
    //   149: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   152: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   155: invokevirtual get : ()Ljava/lang/Object;
    //   158: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   161: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   164: ifeq -> 187
    //   167: aload #29
    //   169: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   172: invokevirtual get : ()Ljava/lang/Object;
    //   175: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   178: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   181: ldc2_w 2015.0
    //   184: invokevirtual m_22100_ : (D)V
    //   187: aload_0
    //   188: aload #7
    //   190: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   193: aload #7
    //   195: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   198: ldc 'transform'
    //   200: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   203: ldc2_w 4.0
    //   206: dcmpg
    //   207: ifge -> 359
    //   210: aload #7
    //   212: instanceof net/minecraft/world/entity/LivingEntity
    //   215: ifeq -> 258
    //   218: aload #7
    //   220: checkcast net/minecraft/world/entity/LivingEntity
    //   223: astore #29
    //   225: aload #29
    //   227: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   230: invokevirtual m_5776_ : ()Z
    //   233: ifne -> 258
    //   236: aload #29
    //   238: new net/minecraft/world/effect/MobEffectInstance
    //   241: dup
    //   242: getstatic net/minecraft/world/effect/MobEffects.f_19605_ : Lnet/minecraft/world/effect/MobEffect;
    //   245: bipush #100
    //   247: bipush #9
    //   249: iconst_0
    //   250: iconst_0
    //   251: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   254: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   257: pop
    //   258: aload_0
    //   259: instanceof net/minecraft/world/level/Level
    //   262: ifeq -> 359
    //   265: aload_0
    //   266: checkcast net/minecraft/world/level/Level
    //   269: astore #29
    //   271: aload #29
    //   273: invokevirtual m_5776_ : ()Z
    //   276: ifne -> 322
    //   279: aload #29
    //   281: aconst_null
    //   282: dload_1
    //   283: dload_3
    //   284: dload #5
    //   286: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   289: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   292: new net/minecraft/resources/ResourceLocation
    //   295: dup
    //   296: ldc 'entity.wither.spawn'
    //   298: invokespecial <init> : (Ljava/lang/String;)V
    //   301: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   306: checkcast net/minecraft/sounds/SoundEvent
    //   309: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   312: ldc 2.5
    //   314: ldc 0.5
    //   316: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   319: goto -> 359
    //   322: aload #29
    //   324: dload_1
    //   325: dload_3
    //   326: dload #5
    //   328: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   331: new net/minecraft/resources/ResourceLocation
    //   334: dup
    //   335: ldc 'entity.wither.spawn'
    //   337: invokespecial <init> : (Ljava/lang/String;)V
    //   340: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   345: checkcast net/minecraft/sounds/SoundEvent
    //   348: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   351: ldc 2.5
    //   353: ldc 0.5
    //   355: iconst_0
    //   356: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   359: aload_0
    //   360: instanceof net/minecraft/server/level/ServerLevel
    //   363: ifeq -> 450
    //   366: aload_0
    //   367: checkcast net/minecraft/server/level/ServerLevel
    //   370: astore #29
    //   372: aload #29
    //   374: getstatic net/minecraft/core/particles/ParticleTypes.f_123771_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   377: aload #7
    //   379: invokevirtual m_20185_ : ()D
    //   382: aload #7
    //   384: invokevirtual m_20186_ : ()D
    //   387: aload #7
    //   389: invokevirtual m_20206_ : ()F
    //   392: f2d
    //   393: ldc2_w 0.5
    //   396: dmul
    //   397: dadd
    //   398: aload #7
    //   400: invokevirtual m_20189_ : ()D
    //   403: ldc2_w 16.0
    //   406: aload #7
    //   408: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   411: dmul
    //   412: d2i
    //   413: aload #7
    //   415: invokevirtual m_20205_ : ()F
    //   418: f2d
    //   419: ldc2_w 0.25
    //   422: dmul
    //   423: aload #7
    //   425: invokevirtual m_20206_ : ()F
    //   428: f2d
    //   429: ldc2_w 0.25
    //   432: dmul
    //   433: aload #7
    //   435: invokevirtual m_20205_ : ()F
    //   438: f2d
    //   439: ldc2_w 0.25
    //   442: dmul
    //   443: ldc2_w 1.25
    //   446: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   449: pop
    //   450: aload_0
    //   451: instanceof net/minecraft/server/level/ServerLevel
    //   454: ifeq -> 541
    //   457: aload_0
    //   458: checkcast net/minecraft/server/level/ServerLevel
    //   461: astore #29
    //   463: aload #29
    //   465: getstatic net/minecraft/core/particles/ParticleTypes.f_123799_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   468: aload #7
    //   470: invokevirtual m_20185_ : ()D
    //   473: aload #7
    //   475: invokevirtual m_20186_ : ()D
    //   478: aload #7
    //   480: invokevirtual m_20206_ : ()F
    //   483: f2d
    //   484: ldc2_w 0.5
    //   487: dmul
    //   488: dadd
    //   489: aload #7
    //   491: invokevirtual m_20189_ : ()D
    //   494: ldc2_w 8.0
    //   497: aload #7
    //   499: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   502: dmul
    //   503: d2i
    //   504: aload #7
    //   506: invokevirtual m_20205_ : ()F
    //   509: f2d
    //   510: ldc2_w 0.25
    //   513: dmul
    //   514: aload #7
    //   516: invokevirtual m_20206_ : ()F
    //   519: f2d
    //   520: ldc2_w 0.25
    //   523: dmul
    //   524: aload #7
    //   526: invokevirtual m_20205_ : ()F
    //   529: f2d
    //   530: ldc2_w 0.25
    //   533: dmul
    //   534: ldc2_w 0.5
    //   537: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   540: pop
    //   541: aload #7
    //   543: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   546: ldc 'transform'
    //   548: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   551: ldc2_w 100.0
    //   554: dcmpl
    //   555: ifle -> 2470
    //   558: aload_0
    //   559: instanceof net/minecraft/world/level/Level
    //   562: ifeq -> 657
    //   565: aload_0
    //   566: checkcast net/minecraft/world/level/Level
    //   569: astore #29
    //   571: aload #29
    //   573: invokevirtual m_5776_ : ()Z
    //   576: ifne -> 621
    //   579: aload #29
    //   581: aconst_null
    //   582: dload_1
    //   583: dload_3
    //   584: dload #5
    //   586: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   589: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   592: new net/minecraft/resources/ResourceLocation
    //   595: dup
    //   596: ldc 'entity.wither.spawn'
    //   598: invokespecial <init> : (Ljava/lang/String;)V
    //   601: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   606: checkcast net/minecraft/sounds/SoundEvent
    //   609: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   612: ldc 2.5
    //   614: fconst_1
    //   615: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   618: goto -> 657
    //   621: aload #29
    //   623: dload_1
    //   624: dload_3
    //   625: dload #5
    //   627: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   630: new net/minecraft/resources/ResourceLocation
    //   633: dup
    //   634: ldc 'entity.wither.spawn'
    //   636: invokespecial <init> : (Ljava/lang/String;)V
    //   639: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   644: checkcast net/minecraft/sounds/SoundEvent
    //   647: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   650: ldc 2.5
    //   652: fconst_1
    //   653: iconst_0
    //   654: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   657: aload #7
    //   659: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   662: ldc 'transform'
    //   664: dconst_0
    //   665: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   668: aload #7
    //   670: instanceof net/mcreator/jujutsucraft/entity/RozetsuEntity
    //   673: ifeq -> 698
    //   676: aload #7
    //   678: checkcast net/mcreator/jujutsucraft/entity/RozetsuEntity
    //   681: astore #29
    //   683: aload #29
    //   685: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   688: getstatic net/mcreator/jujutsucraft/entity/RozetsuEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   691: iconst_1
    //   692: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   695: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   698: aload #7
    //   700: instanceof net/mcreator/jujutsucraft/entity/RozetsuEntity
    //   703: ifeq -> 720
    //   706: aload #7
    //   708: checkcast net/mcreator/jujutsucraft/entity/RozetsuEntity
    //   711: astore #29
    //   713: aload #29
    //   715: ldc 'rozetsu2'
    //   717: invokevirtual setTexture : (Ljava/lang/String;)V
    //   720: aload #7
    //   722: instanceof net/minecraft/world/entity/LivingEntity
    //   725: ifeq -> 830
    //   728: aload #7
    //   730: checkcast net/minecraft/world/entity/LivingEntity
    //   733: astore #29
    //   735: aload #29
    //   737: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   740: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   743: invokevirtual get : ()Ljava/lang/Object;
    //   746: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   749: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   752: ifeq -> 830
    //   755: aload #29
    //   757: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   760: invokevirtual get : ()Ljava/lang/Object;
    //   763: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   766: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   769: aload #7
    //   771: instanceof net/minecraft/world/entity/LivingEntity
    //   774: ifeq -> 824
    //   777: aload #7
    //   779: checkcast net/minecraft/world/entity/LivingEntity
    //   782: astore #30
    //   784: aload #30
    //   786: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   789: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   792: invokevirtual get : ()Ljava/lang/Object;
    //   795: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   798: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   801: ifeq -> 824
    //   804: aload #30
    //   806: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   809: invokevirtual get : ()Ljava/lang/Object;
    //   812: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   815: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   818: invokevirtual m_22115_ : ()D
    //   821: goto -> 825
    //   824: dconst_0
    //   825: dconst_1
    //   826: dadd
    //   827: invokevirtual m_22100_ : (D)V
    //   830: aload #7
    //   832: instanceof net/minecraft/world/entity/LivingEntity
    //   835: ifeq -> 873
    //   838: aload #7
    //   840: checkcast net/minecraft/world/entity/LivingEntity
    //   843: astore #29
    //   845: aload #29
    //   847: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   850: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   853: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   856: ifeq -> 873
    //   859: aload #29
    //   861: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   864: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   867: invokevirtual m_22115_ : ()D
    //   870: goto -> 874
    //   873: dconst_0
    //   874: ldc2_w 0.5
    //   877: dmul
    //   878: dstore #22
    //   880: aload #7
    //   882: instanceof net/minecraft/world/entity/LivingEntity
    //   885: ifeq -> 967
    //   888: aload #7
    //   890: checkcast net/minecraft/world/entity/LivingEntity
    //   893: astore #29
    //   895: aload #29
    //   897: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   900: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   903: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   906: ifeq -> 967
    //   909: aload #29
    //   911: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   914: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   917: aload #7
    //   919: instanceof net/minecraft/world/entity/LivingEntity
    //   922: ifeq -> 960
    //   925: aload #7
    //   927: checkcast net/minecraft/world/entity/LivingEntity
    //   930: astore #30
    //   932: aload #30
    //   934: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   937: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   940: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   943: ifeq -> 960
    //   946: aload #30
    //   948: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   951: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   954: invokevirtual m_22115_ : ()D
    //   957: goto -> 961
    //   960: dconst_0
    //   961: dload #22
    //   963: dadd
    //   964: invokevirtual m_22100_ : (D)V
    //   967: aload #7
    //   969: instanceof net/minecraft/world/entity/LivingEntity
    //   972: ifeq -> 1017
    //   975: aload #7
    //   977: checkcast net/minecraft/world/entity/LivingEntity
    //   980: astore #29
    //   982: aload #29
    //   984: aload #7
    //   986: instanceof net/minecraft/world/entity/LivingEntity
    //   989: ifeq -> 1007
    //   992: aload #7
    //   994: checkcast net/minecraft/world/entity/LivingEntity
    //   997: astore #30
    //   999: aload #30
    //   1001: invokevirtual m_21223_ : ()F
    //   1004: goto -> 1009
    //   1007: ldc -1.0
    //   1009: f2d
    //   1010: dload #22
    //   1012: dadd
    //   1013: d2f
    //   1014: invokevirtual m_21153_ : (F)V
    //   1017: aload #7
    //   1019: instanceof net/minecraft/world/entity/LivingEntity
    //   1022: ifeq -> 1041
    //   1025: aload #7
    //   1027: checkcast net/minecraft/world/entity/LivingEntity
    //   1030: astore #29
    //   1032: aload #29
    //   1034: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1037: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1040: pop
    //   1041: aload #7
    //   1043: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1046: goto -> 2470
    //   1049: aload #7
    //   1051: instanceof net/mcreator/jujutsucraft/entity/RozetsuEntity
    //   1054: ifeq -> 1084
    //   1057: aload #7
    //   1059: checkcast net/mcreator/jujutsucraft/entity/RozetsuEntity
    //   1062: astore #29
    //   1064: aload #29
    //   1066: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1069: getstatic net/mcreator/jujutsucraft/entity/RozetsuEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1072: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1075: checkcast java/lang/Integer
    //   1078: invokevirtual intValue : ()I
    //   1081: goto -> 1085
    //   1084: iconst_0
    //   1085: iconst_1
    //   1086: if_icmpne -> 1222
    //   1089: aload #7
    //   1091: instanceof net/minecraft/world/entity/LivingEntity
    //   1094: ifeq -> 1144
    //   1097: aload #7
    //   1099: checkcast net/minecraft/world/entity/LivingEntity
    //   1102: astore #30
    //   1104: aload #30
    //   1106: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1109: invokevirtual m_5776_ : ()Z
    //   1112: ifne -> 1144
    //   1115: aload #30
    //   1117: new net/minecraft/world/effect/MobEffectInstance
    //   1120: dup
    //   1121: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   1124: invokevirtual get : ()Ljava/lang/Object;
    //   1127: checkcast net/minecraft/world/effect/MobEffect
    //   1130: ldc_w 2147483647
    //   1133: bipush #9
    //   1135: iconst_0
    //   1136: iconst_0
    //   1137: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1140: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1143: pop
    //   1144: aload #7
    //   1146: instanceof net/minecraft/world/entity/LivingEntity
    //   1149: ifeq -> 1170
    //   1152: aload #7
    //   1154: checkcast net/minecraft/world/entity/LivingEntity
    //   1157: astore #30
    //   1159: aload #30
    //   1161: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1164: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1167: ifne -> 1297
    //   1170: aload #7
    //   1172: instanceof net/minecraft/world/entity/LivingEntity
    //   1175: ifeq -> 1219
    //   1178: aload #7
    //   1180: checkcast net/minecraft/world/entity/LivingEntity
    //   1183: astore #31
    //   1185: aload #31
    //   1187: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1190: invokevirtual m_5776_ : ()Z
    //   1193: ifne -> 1219
    //   1196: aload #31
    //   1198: new net/minecraft/world/effect/MobEffectInstance
    //   1201: dup
    //   1202: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1205: ldc_w 2147483647
    //   1208: bipush #14
    //   1210: iconst_0
    //   1211: iconst_0
    //   1212: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1215: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1218: pop
    //   1219: goto -> 1297
    //   1222: aload #7
    //   1224: instanceof net/minecraft/world/entity/LivingEntity
    //   1227: ifeq -> 1248
    //   1230: aload #7
    //   1232: checkcast net/minecraft/world/entity/LivingEntity
    //   1235: astore #30
    //   1237: aload #30
    //   1239: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1242: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1245: ifne -> 1297
    //   1248: aload #7
    //   1250: instanceof net/minecraft/world/entity/LivingEntity
    //   1253: ifeq -> 1297
    //   1256: aload #7
    //   1258: checkcast net/minecraft/world/entity/LivingEntity
    //   1261: astore #31
    //   1263: aload #31
    //   1265: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1268: invokevirtual m_5776_ : ()Z
    //   1271: ifne -> 1297
    //   1274: aload #31
    //   1276: new net/minecraft/world/effect/MobEffectInstance
    //   1279: dup
    //   1280: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1283: ldc_w 2147483647
    //   1286: bipush #10
    //   1288: iconst_0
    //   1289: iconst_0
    //   1290: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1293: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1296: pop
    //   1297: aload #7
    //   1299: instanceof net/minecraft/world/entity/LivingEntity
    //   1302: ifeq -> 1323
    //   1305: aload #7
    //   1307: checkcast net/minecraft/world/entity/LivingEntity
    //   1310: astore #29
    //   1312: aload #29
    //   1314: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1317: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1320: ifne -> 1371
    //   1323: aload #7
    //   1325: instanceof net/minecraft/world/entity/LivingEntity
    //   1328: ifeq -> 1371
    //   1331: aload #7
    //   1333: checkcast net/minecraft/world/entity/LivingEntity
    //   1336: astore #30
    //   1338: aload #30
    //   1340: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1343: invokevirtual m_5776_ : ()Z
    //   1346: ifne -> 1371
    //   1349: aload #30
    //   1351: new net/minecraft/world/effect/MobEffectInstance
    //   1354: dup
    //   1355: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1358: ldc_w 2147483647
    //   1361: iconst_3
    //   1362: iconst_0
    //   1363: iconst_0
    //   1364: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1367: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1370: pop
    //   1371: aload_0
    //   1372: dload_1
    //   1373: dload_3
    //   1374: dload #5
    //   1376: aload #7
    //   1378: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1381: aload #7
    //   1383: instanceof net/minecraft/world/entity/Mob
    //   1386: ifeq -> 1404
    //   1389: aload #7
    //   1391: checkcast net/minecraft/world/entity/Mob
    //   1394: astore #29
    //   1396: aload #29
    //   1398: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1401: goto -> 1405
    //   1404: aconst_null
    //   1405: instanceof net/minecraft/world/entity/LivingEntity
    //   1408: ifeq -> 2458
    //   1411: aload #7
    //   1413: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1416: ldc_w 'cnt_x'
    //   1419: aload #7
    //   1421: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1424: ldc_w 'cnt_x'
    //   1427: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1430: dconst_1
    //   1431: dadd
    //   1432: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1435: aload #7
    //   1437: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1440: ldc_w 'cnt_x'
    //   1443: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1446: ldc2_w 10.0
    //   1449: dcmpl
    //   1450: ifle -> 2470
    //   1453: aload #7
    //   1455: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1458: ldc_w 'skill'
    //   1461: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1464: dconst_0
    //   1465: dcmpl
    //   1466: ifne -> 2470
    //   1469: aload #7
    //   1471: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1474: ldc_w 'cnt_x'
    //   1477: dconst_0
    //   1478: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1481: aload #7
    //   1483: instanceof net/mcreator/jujutsucraft/entity/RozetsuEntity
    //   1486: ifeq -> 1516
    //   1489: aload #7
    //   1491: checkcast net/mcreator/jujutsucraft/entity/RozetsuEntity
    //   1494: astore #30
    //   1496: aload #30
    //   1498: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1501: getstatic net/mcreator/jujutsucraft/entity/RozetsuEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1504: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1507: checkcast java/lang/Integer
    //   1510: invokevirtual intValue : ()I
    //   1513: goto -> 1517
    //   1516: iconst_0
    //   1517: ifne -> 1803
    //   1520: aload #7
    //   1522: instanceof net/minecraft/world/entity/LivingEntity
    //   1525: ifeq -> 1543
    //   1528: aload #7
    //   1530: checkcast net/minecraft/world/entity/LivingEntity
    //   1533: astore #31
    //   1535: aload #31
    //   1537: invokevirtual m_21223_ : ()F
    //   1540: goto -> 1545
    //   1543: ldc -1.0
    //   1545: f2d
    //   1546: aload #7
    //   1548: instanceof net/minecraft/world/entity/LivingEntity
    //   1551: ifeq -> 1569
    //   1554: aload #7
    //   1556: checkcast net/minecraft/world/entity/LivingEntity
    //   1559: astore #32
    //   1561: aload #32
    //   1563: invokevirtual m_21233_ : ()F
    //   1566: goto -> 1571
    //   1569: ldc -1.0
    //   1571: f2d
    //   1572: ldc2_w 0.5
    //   1575: dmul
    //   1576: dcmpg
    //   1577: ifge -> 1803
    //   1580: aload #7
    //   1582: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1585: ldc 'transform'
    //   1587: dconst_1
    //   1588: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1591: aload_0
    //   1592: instanceof net/minecraft/server/level/ServerLevel
    //   1595: ifeq -> 1803
    //   1598: aload_0
    //   1599: checkcast net/minecraft/server/level/ServerLevel
    //   1602: invokevirtual m_8583_ : ()Ljava/lang/Iterable;
    //   1605: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1610: astore #33
    //   1612: aload #33
    //   1614: invokeinterface hasNext : ()Z
    //   1619: ifeq -> 1803
    //   1622: aload #33
    //   1624: invokeinterface next : ()Ljava/lang/Object;
    //   1629: checkcast net/minecraft/world/entity/Entity
    //   1632: astore #34
    //   1634: aload #34
    //   1636: ifnonnull -> 1642
    //   1639: goto -> 1612
    //   1642: aload #7
    //   1644: aload #34
    //   1646: if_acmpeq -> 1800
    //   1649: aload #34
    //   1651: instanceof net/minecraft/world/entity/Mob
    //   1654: ifeq -> 1800
    //   1657: aload #34
    //   1659: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1662: ldc_w 'CursedSpirit'
    //   1665: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1668: ifeq -> 1800
    //   1671: aload #34
    //   1673: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1676: ldc_w 'OWNER_UUID'
    //   1679: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1682: aload #7
    //   1684: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1687: invokevirtual equals : (Ljava/lang/Object;)Z
    //   1690: ifeq -> 1800
    //   1693: aload #34
    //   1695: astore #35
    //   1697: aload #35
    //   1699: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1702: invokevirtual m_5776_ : ()Z
    //   1705: ifne -> 1800
    //   1708: aload #35
    //   1710: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1713: ifnull -> 1800
    //   1716: aload #35
    //   1718: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1721: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1724: new net/minecraft/commands/CommandSourceStack
    //   1727: dup
    //   1728: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1731: aload #35
    //   1733: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1736: aload #35
    //   1738: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1741: aload #35
    //   1743: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1746: instanceof net/minecraft/server/level/ServerLevel
    //   1749: ifeq -> 1763
    //   1752: aload #35
    //   1754: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1757: checkcast net/minecraft/server/level/ServerLevel
    //   1760: goto -> 1764
    //   1763: aconst_null
    //   1764: iconst_4
    //   1765: aload #35
    //   1767: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1770: invokeinterface getString : ()Ljava/lang/String;
    //   1775: aload #35
    //   1777: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1780: aload #35
    //   1782: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1785: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1788: aload #35
    //   1790: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1793: ldc_w 'kill @s'
    //   1796: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1799: pop
    //   1800: goto -> 1612
    //   1803: aload #7
    //   1805: instanceof net/mcreator/jujutsucraft/entity/RozetsuEntity
    //   1808: ifeq -> 1838
    //   1811: aload #7
    //   1813: checkcast net/mcreator/jujutsucraft/entity/RozetsuEntity
    //   1816: astore #30
    //   1818: aload #30
    //   1820: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1823: getstatic net/mcreator/jujutsucraft/entity/RozetsuEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1826: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1829: checkcast java/lang/Integer
    //   1832: invokevirtual intValue : ()I
    //   1835: goto -> 1839
    //   1838: iconst_0
    //   1839: ifle -> 2028
    //   1842: aload #7
    //   1844: instanceof net/minecraft/world/entity/LivingEntity
    //   1847: ifeq -> 1865
    //   1850: aload #7
    //   1852: checkcast net/minecraft/world/entity/LivingEntity
    //   1855: astore #31
    //   1857: aload #31
    //   1859: invokevirtual m_21223_ : ()F
    //   1862: goto -> 1867
    //   1865: ldc -1.0
    //   1867: f2d
    //   1868: aload #7
    //   1870: instanceof net/minecraft/world/entity/LivingEntity
    //   1873: ifeq -> 1891
    //   1876: aload #7
    //   1878: checkcast net/minecraft/world/entity/LivingEntity
    //   1881: astore #32
    //   1883: aload #32
    //   1885: invokevirtual m_21233_ : ()F
    //   1888: goto -> 1893
    //   1891: ldc -1.0
    //   1893: f2d
    //   1894: ldc2_w 0.5
    //   1897: dmul
    //   1898: dcmpg
    //   1899: ifge -> 2028
    //   1902: aload #7
    //   1904: instanceof net/minecraft/world/entity/LivingEntity
    //   1907: ifeq -> 1942
    //   1910: aload #7
    //   1912: checkcast net/minecraft/world/entity/LivingEntity
    //   1915: astore #33
    //   1917: aload #33
    //   1919: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1922: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1925: ifeq -> 1942
    //   1928: aload #33
    //   1930: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1933: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1936: invokevirtual m_19564_ : ()I
    //   1939: goto -> 1943
    //   1942: iconst_0
    //   1943: bipush #10
    //   1945: isub
    //   1946: aload #7
    //   1948: instanceof net/minecraft/world/entity/Mob
    //   1951: ifeq -> 1969
    //   1954: aload #7
    //   1956: checkcast net/minecraft/world/entity/Mob
    //   1959: astore #34
    //   1961: aload #34
    //   1963: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1966: goto -> 1970
    //   1969: aconst_null
    //   1970: astore #36
    //   1972: aload #36
    //   1974: instanceof net/minecraft/world/entity/LivingEntity
    //   1977: ifeq -> 2012
    //   1980: aload #36
    //   1982: checkcast net/minecraft/world/entity/LivingEntity
    //   1985: astore #35
    //   1987: aload #35
    //   1989: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1992: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1995: ifeq -> 2012
    //   1998: aload #35
    //   2000: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2003: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2006: invokevirtual m_19564_ : ()I
    //   2009: goto -> 2013
    //   2012: iconst_0
    //   2013: if_icmpgt -> 2028
    //   2016: aload #7
    //   2018: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2021: ldc_w 'flag_domain'
    //   2024: iconst_1
    //   2025: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2028: aload_0
    //   2029: dload_1
    //   2030: dload_3
    //   2031: dload #5
    //   2033: aload #7
    //   2035: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   2038: istore #28
    //   2040: aload #7
    //   2042: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   2045: dstore #14
    //   2047: iload #28
    //   2049: ifeq -> 2065
    //   2052: ldc2_w 20.0
    //   2055: dstore #10
    //   2057: ldc2_w 20.0
    //   2060: dstore #8
    //   2062: goto -> 2223
    //   2065: aload #7
    //   2067: instanceof net/mcreator/jujutsucraft/entity/RozetsuEntity
    //   2070: ifeq -> 2100
    //   2073: aload #7
    //   2075: checkcast net/mcreator/jujutsucraft/entity/RozetsuEntity
    //   2078: astore #30
    //   2080: aload #30
    //   2082: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   2085: getstatic net/mcreator/jujutsucraft/entity/RozetsuEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   2088: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   2091: checkcast java/lang/Integer
    //   2094: invokevirtual intValue : ()I
    //   2097: goto -> 2101
    //   2100: iconst_0
    //   2101: ifle -> 2171
    //   2104: aload #7
    //   2106: instanceof net/minecraft/world/entity/LivingEntity
    //   2109: ifeq -> 2136
    //   2112: aload #7
    //   2114: checkcast net/minecraft/world/entity/LivingEntity
    //   2117: astore #31
    //   2119: aload #31
    //   2121: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   2124: invokevirtual get : ()Ljava/lang/Object;
    //   2127: checkcast net/minecraft/world/effect/MobEffect
    //   2130: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2133: ifne -> 2223
    //   2136: dload #14
    //   2138: ldc2_w 6.0
    //   2141: dcmpg
    //   2142: ifge -> 2223
    //   2145: invokestatic random : ()D
    //   2148: ldc2_w 0.15
    //   2151: dcmpg
    //   2152: ifge -> 2223
    //   2155: ldc2_w 4.0
    //   2158: dstore #8
    //   2160: dconst_1
    //   2161: dstore #18
    //   2163: ldc2_w 50.0
    //   2166: dstore #10
    //   2168: goto -> 2223
    //   2171: aload #7
    //   2173: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   2176: ifeq -> 2223
    //   2179: invokestatic random : ()D
    //   2182: ldc2_w 0.5
    //   2185: dcmpg
    //   2186: ifge -> 2223
    //   2189: aload_0
    //   2190: aload #7
    //   2192: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2195: ldc_w 'SHIKIGAMI_ROZETSU_UUID'
    //   2198: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   2201: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   2204: instanceof net/minecraft/world/entity/LivingEntity
    //   2207: ifne -> 2223
    //   2210: ldc2_w 10.0
    //   2213: dstore #8
    //   2215: dconst_0
    //   2216: dstore #18
    //   2218: ldc2_w 100.0
    //   2221: dstore #10
    //   2223: dload #8
    //   2225: dconst_0
    //   2226: dcmpl
    //   2227: ifle -> 2449
    //   2230: aload #7
    //   2232: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   2235: dload #8
    //   2237: ldc2_w 10.0
    //   2240: dcmpl
    //   2241: ifne -> 2257
    //   2244: aload_0
    //   2245: dload_1
    //   2246: dload_3
    //   2247: dload #5
    //   2249: aload #7
    //   2251: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2254: goto -> 2328
    //   2257: aload #7
    //   2259: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2262: ldc_w 'skill'
    //   2265: ldc2_w 4300.0
    //   2268: dload #8
    //   2270: dadd
    //   2271: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2274: aload #7
    //   2276: instanceof net/minecraft/world/entity/LivingEntity
    //   2279: ifeq -> 2328
    //   2282: aload #7
    //   2284: checkcast net/minecraft/world/entity/LivingEntity
    //   2287: astore #30
    //   2289: aload #30
    //   2291: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2294: invokevirtual m_5776_ : ()Z
    //   2297: ifne -> 2328
    //   2300: aload #30
    //   2302: new net/minecraft/world/effect/MobEffectInstance
    //   2305: dup
    //   2306: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2309: invokevirtual get : ()Ljava/lang/Object;
    //   2312: checkcast net/minecraft/world/effect/MobEffect
    //   2315: ldc_w 2147483647
    //   2318: iconst_0
    //   2319: iconst_0
    //   2320: iconst_0
    //   2321: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2324: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2327: pop
    //   2328: dload #18
    //   2330: dconst_0
    //   2331: dcmpl
    //   2332: ifle -> 2392
    //   2335: aload #7
    //   2337: instanceof net/minecraft/world/entity/LivingEntity
    //   2340: ifeq -> 2389
    //   2343: aload #7
    //   2345: checkcast net/minecraft/world/entity/LivingEntity
    //   2348: astore #30
    //   2350: aload #30
    //   2352: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2355: invokevirtual m_5776_ : ()Z
    //   2358: ifne -> 2389
    //   2361: aload #30
    //   2363: new net/minecraft/world/effect/MobEffectInstance
    //   2366: dup
    //   2367: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   2370: invokevirtual get : ()Ljava/lang/Object;
    //   2373: checkcast net/minecraft/world/effect/MobEffect
    //   2376: dload #10
    //   2378: d2i
    //   2379: iconst_0
    //   2380: iconst_0
    //   2381: iconst_0
    //   2382: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2385: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2388: pop
    //   2389: goto -> 2470
    //   2392: aload #7
    //   2394: instanceof net/minecraft/world/entity/LivingEntity
    //   2397: ifeq -> 2446
    //   2400: aload #7
    //   2402: checkcast net/minecraft/world/entity/LivingEntity
    //   2405: astore #30
    //   2407: aload #30
    //   2409: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2412: invokevirtual m_5776_ : ()Z
    //   2415: ifne -> 2446
    //   2418: aload #30
    //   2420: new net/minecraft/world/effect/MobEffectInstance
    //   2423: dup
    //   2424: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   2427: invokevirtual get : ()Ljava/lang/Object;
    //   2430: checkcast net/minecraft/world/effect/MobEffect
    //   2433: dload #10
    //   2435: d2i
    //   2436: iconst_0
    //   2437: iconst_0
    //   2438: iconst_0
    //   2439: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2442: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2445: pop
    //   2446: goto -> 2470
    //   2449: aload_0
    //   2450: aload #7
    //   2452: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2455: goto -> 2470
    //   2458: aload #7
    //   2460: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2463: ldc_w 'cnt_x'
    //   2466: dconst_0
    //   2467: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2470: return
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
    //   #41	-> 47
    //   #42	-> 62
    //   #43	-> 88
    //   #44	-> 110
    //   #45	-> 132
    //   #46	-> 167
    //   #47	-> 187
    //   #48	-> 193
    //   #49	-> 210
    //   #50	-> 236
    //   #51	-> 258
    //   #52	-> 271
    //   #53	-> 279
    //   #55	-> 322
    //   #59	-> 359
    //   #60	-> 372
    //   #61	-> 425
    //   #60	-> 446
    //   #62	-> 450
    //   #63	-> 463
    //   #64	-> 516
    //   #63	-> 537
    //   #65	-> 541
    //   #66	-> 558
    //   #67	-> 571
    //   #68	-> 579
    //   #70	-> 621
    //   #73	-> 657
    //   #74	-> 668
    //   #75	-> 683
    //   #76	-> 698
    //   #77	-> 713
    //   #78	-> 720
    //   #79	-> 755
    //   #80	-> 769
    //   #81	-> 804
    //   #82	-> 824
    //   #80	-> 827
    //   #83	-> 830
    //   #84	-> 880
    //   #85	-> 909
    //   #86	-> 917
    //   #85	-> 964
    //   #87	-> 967
    //   #88	-> 982
    //   #89	-> 1017
    //   #90	-> 1032
    //   #91	-> 1041
    //   #94	-> 1049
    //   #95	-> 1089
    //   #96	-> 1115
    //   #97	-> 1144
    //   #98	-> 1170
    //   #99	-> 1196
    //   #102	-> 1222
    //   #103	-> 1248
    //   #104	-> 1274
    //   #107	-> 1297
    //   #108	-> 1323
    //   #109	-> 1349
    //   #111	-> 1371
    //   #112	-> 1381
    //   #113	-> 1411
    //   #114	-> 1435
    //   #115	-> 1469
    //   #116	-> 1481
    //   #117	-> 1520
    //   #118	-> 1580
    //   #119	-> 1591
    //   #120	-> 1598
    //   #121	-> 1634
    //   #122	-> 1639
    //   #123	-> 1642
    //   #124	-> 1649
    //   #125	-> 1657
    //   #126	-> 1671
    //   #128	-> 1693
    //   #129	-> 1697
    //   #130	-> 1716
    //   #131	-> 1733
    //   #132	-> 1741
    //   #131	-> 1796
    //   #140	-> 1800
    //   #144	-> 1803
    //   #145	-> 1842
    //   #146	-> 1902
    //   #147	-> 1946
    //   #148	-> 1998
    //   #149	-> 2012
    //   #150	-> 2016
    //   #154	-> 2028
    //   #155	-> 2040
    //   #156	-> 2047
    //   #157	-> 2052
    //   #158	-> 2057
    //   #160	-> 2065
    //   #161	-> 2104
    //   #162	-> 2136
    //   #163	-> 2155
    //   #164	-> 2160
    //   #165	-> 2163
    //   #169	-> 2171
    //   #170	-> 2179
    //   #171	-> 2189
    //   #172	-> 2210
    //   #173	-> 2215
    //   #174	-> 2218
    //   #180	-> 2223
    //   #181	-> 2230
    //   #182	-> 2235
    //   #183	-> 2244
    //   #185	-> 2257
    //   #186	-> 2274
    //   #187	-> 2300
    //   #189	-> 2328
    //   #190	-> 2335
    //   #191	-> 2361
    //   #193	-> 2392
    //   #194	-> 2418
    //   #197	-> 2449
    //   #201	-> 2458
    //   #205	-> 2470
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   77	33	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   147	40	29	_livingEntity5	Lnet/minecraft/world/entity/LivingEntity;
    //   225	33	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   271	88	29	_level	Lnet/minecraft/world/level/Level;
    //   372	78	29	_level	Lnet/minecraft/server/level/ServerLevel;
    //   463	78	29	_level	Lnet/minecraft/server/level/ServerLevel;
    //   571	86	29	_level	Lnet/minecraft/world/level/Level;
    //   683	15	29	_datEntSetI	Lnet/mcreator/jujutsucraft/entity/RozetsuEntity;
    //   713	7	29	animatable	Lnet/mcreator/jujutsucraft/entity/RozetsuEntity;
    //   784	40	30	_livingEntity30	Lnet/minecraft/world/entity/LivingEntity;
    //   735	95	29	_livingEntity31	Lnet/minecraft/world/entity/LivingEntity;
    //   845	28	29	_livingEntity32	Lnet/minecraft/world/entity/LivingEntity;
    //   932	28	30	_livingEntity33	Lnet/minecraft/world/entity/LivingEntity;
    //   895	72	29	_livingEntity34	Lnet/minecraft/world/entity/LivingEntity;
    //   999	8	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   982	35	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1032	9	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1064	20	29	_datEntI	Lnet/mcreator/jujutsucraft/entity/RozetsuEntity;
    //   1104	40	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1159	11	30	_livEnt40	Lnet/minecraft/world/entity/LivingEntity;
    //   1185	34	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1237	11	30	_livEnt42	Lnet/minecraft/world/entity/LivingEntity;
    //   1263	34	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1312	11	29	_livEnt44	Lnet/minecraft/world/entity/LivingEntity;
    //   1338	33	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1396	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1496	20	30	_datEntI	Lnet/mcreator/jujutsucraft/entity/RozetsuEntity;
    //   1535	8	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1561	8	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1697	103	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   1634	166	34	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1818	20	30	_datEntI	Lnet/mcreator/jujutsucraft/entity/RozetsuEntity;
    //   1857	8	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1883	8	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1917	25	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1961	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1987	25	35	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2080	20	30	_datEntI	Lnet/mcreator/jujutsucraft/entity/RozetsuEntity;
    //   2119	17	31	_livEnt72	Lnet/minecraft/world/entity/LivingEntity;
    //   2289	39	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2350	39	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2407	39	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	2471	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2471	1	x	D
    //   0	2471	3	y	D
    //   0	2471	5	z	D
    //   0	2471	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2462	8	rnd	D
    //   12	2459	10	tick	D
    //   15	2456	12	lv	D
    //   18	2453	14	distance	D
    //   21	2450	16	skill_num	D
    //   24	2447	18	level	D
    //   27	2444	20	strength	D
    //   30	2441	22	health	D
    //   33	2438	24	CNT6	D
    //   36	2435	26	dis	D
    //   39	2432	28	domain	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIRozetsuProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */