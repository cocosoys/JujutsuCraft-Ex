package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class MaximumMeteorProcedure {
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
    //   16: aload_1
    //   17: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   20: ldc 'cnt1'
    //   22: aload_1
    //   23: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   26: ldc 'cnt1'
    //   28: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   31: dconst_1
    //   32: dadd
    //   33: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   36: aload_1
    //   37: fconst_0
    //   38: putfield f_19789_ : F
    //   41: aload_1
    //   42: instanceof net/minecraft/world/entity/LivingEntity
    //   45: ifeq -> 100
    //   48: aload_1
    //   49: checkcast net/minecraft/world/entity/LivingEntity
    //   52: astore #10
    //   54: aload #10
    //   56: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   59: invokevirtual m_5776_ : ()Z
    //   62: ifne -> 100
    //   65: aload #10
    //   67: new net/minecraft/world/effect/MobEffectInstance
    //   70: dup
    //   71: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   74: invokevirtual get : ()Ljava/lang/Object;
    //   77: checkcast net/minecraft/world/effect/MobEffect
    //   80: aload_1
    //   81: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   84: ldc 'COOLDOWN_TICKS'
    //   86: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   89: d2i
    //   90: iconst_0
    //   91: iconst_0
    //   92: iconst_0
    //   93: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   96: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   99: pop
    //   100: aload_1
    //   101: instanceof net/minecraft/world/entity/LivingEntity
    //   104: ifeq -> 159
    //   107: aload_1
    //   108: checkcast net/minecraft/world/entity/LivingEntity
    //   111: astore #10
    //   113: aload #10
    //   115: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   118: invokevirtual m_5776_ : ()Z
    //   121: ifne -> 159
    //   124: aload #10
    //   126: new net/minecraft/world/effect/MobEffectInstance
    //   129: dup
    //   130: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   133: invokevirtual get : ()Ljava/lang/Object;
    //   136: checkcast net/minecraft/world/effect/MobEffect
    //   139: aload_1
    //   140: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   143: ldc 'COOLDOWN_TICKS'
    //   145: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   148: d2i
    //   149: iconst_0
    //   150: iconst_0
    //   151: iconst_0
    //   152: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   155: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   158: pop
    //   159: aload_1
    //   160: invokevirtual m_20185_ : ()D
    //   163: dstore #4
    //   165: aload_1
    //   166: invokevirtual m_20186_ : ()D
    //   169: aload_1
    //   170: invokevirtual m_20206_ : ()F
    //   173: f2d
    //   174: dadd
    //   175: ldc2_w 5.0
    //   178: dadd
    //   179: dstore #6
    //   181: aload_1
    //   182: invokevirtual m_20189_ : ()D
    //   185: dstore #8
    //   187: aload_1
    //   188: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   191: ldc 'Damage'
    //   193: ldc2_w 6.0
    //   196: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   199: aload_1
    //   200: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   203: aload_1
    //   204: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   207: ldc 'cnt1'
    //   209: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   212: ldc2_w 100.0
    //   215: dcmpg
    //   216: ifge -> 973
    //   219: aload_1
    //   220: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   223: ldc 'cnt1'
    //   225: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   228: dconst_1
    //   229: dcmpl
    //   230: ifne -> 924
    //   233: aload_1
    //   234: instanceof net/minecraft/world/entity/LivingEntity
    //   237: ifeq -> 286
    //   240: aload_1
    //   241: checkcast net/minecraft/world/entity/LivingEntity
    //   244: astore #10
    //   246: aload #10
    //   248: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   251: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   254: invokevirtual get : ()Ljava/lang/Object;
    //   257: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   260: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   263: ifeq -> 286
    //   266: aload #10
    //   268: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   271: invokevirtual get : ()Ljava/lang/Object;
    //   274: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   277: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   280: ldc2_w 215.0
    //   283: invokevirtual m_22100_ : (D)V
    //   286: aload_1
    //   287: instanceof net/minecraft/world/entity/LivingEntity
    //   290: ifeq -> 337
    //   293: aload_1
    //   294: checkcast net/minecraft/world/entity/LivingEntity
    //   297: astore #10
    //   299: aload #10
    //   301: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   304: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   307: invokevirtual get : ()Ljava/lang/Object;
    //   310: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   313: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   316: ifeq -> 337
    //   319: aload #10
    //   321: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   324: invokevirtual get : ()Ljava/lang/Object;
    //   327: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   330: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   333: dconst_0
    //   334: invokevirtual m_22100_ : (D)V
    //   337: aload_0
    //   338: aload_1
    //   339: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   342: aload_1
    //   343: instanceof net/minecraft/world/entity/LivingEntity
    //   346: ifeq -> 364
    //   349: aload_1
    //   350: checkcast net/minecraft/world/entity/LivingEntity
    //   353: astore #10
    //   355: aload #10
    //   357: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   360: iconst_1
    //   361: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   364: sipush #400
    //   367: aload_1
    //   368: instanceof net/minecraft/world/entity/LivingEntity
    //   371: ifeq -> 405
    //   374: aload_1
    //   375: checkcast net/minecraft/world/entity/LivingEntity
    //   378: astore #10
    //   380: aload #10
    //   382: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   385: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   388: ifeq -> 405
    //   391: aload #10
    //   393: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   396: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   399: invokevirtual m_19564_ : ()I
    //   402: goto -> 406
    //   405: iconst_0
    //   406: bipush #40
    //   408: imul
    //   409: iadd
    //   410: i2d
    //   411: dstore_2
    //   412: aload_0
    //   413: instanceof net/minecraft/server/level/ServerLevel
    //   416: ifeq -> 817
    //   419: aload_0
    //   420: checkcast net/minecraft/server/level/ServerLevel
    //   423: astore #10
    //   425: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.METEOR : Lnet/minecraftforge/registries/RegistryObject;
    //   428: invokevirtual get : ()Ljava/lang/Object;
    //   431: checkcast net/minecraft/world/entity/EntityType
    //   434: aload #10
    //   436: aconst_null
    //   437: aconst_null
    //   438: dload #4
    //   440: dload #6
    //   442: dload #8
    //   444: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   447: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   450: iconst_0
    //   451: iconst_0
    //   452: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   455: astore #11
    //   457: aload #11
    //   459: ifnull -> 817
    //   462: aload #11
    //   464: aload_0
    //   465: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   470: invokeinterface m_188501_ : ()F
    //   475: ldc 360.0
    //   477: fmul
    //   478: invokevirtual m_146922_ : (F)V
    //   481: aload_1
    //   482: aload #11
    //   484: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   487: aload #11
    //   489: astore #12
    //   491: aload #12
    //   493: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   496: invokevirtual m_5776_ : ()Z
    //   499: ifne -> 594
    //   502: aload #12
    //   504: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   507: ifnull -> 594
    //   510: aload #12
    //   512: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   515: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   518: new net/minecraft/commands/CommandSourceStack
    //   521: dup
    //   522: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   525: aload #12
    //   527: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   530: aload #12
    //   532: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   535: aload #12
    //   537: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   540: instanceof net/minecraft/server/level/ServerLevel
    //   543: ifeq -> 557
    //   546: aload #12
    //   548: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   551: checkcast net/minecraft/server/level/ServerLevel
    //   554: goto -> 558
    //   557: aconst_null
    //   558: iconst_4
    //   559: aload #12
    //   561: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   564: invokeinterface getString : ()Ljava/lang/String;
    //   569: aload #12
    //   571: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   574: aload #12
    //   576: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   579: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   582: aload #12
    //   584: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   587: ldc_w 'data merge entity @s {NoAI:1b}'
    //   590: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   593: pop
    //   594: aload #11
    //   596: astore #12
    //   598: aload #12
    //   600: aload_1
    //   601: invokevirtual m_146908_ : ()F
    //   604: invokevirtual m_146922_ : (F)V
    //   607: aload #12
    //   609: aload_1
    //   610: invokevirtual m_146909_ : ()F
    //   613: invokevirtual m_146926_ : (F)V
    //   616: aload #12
    //   618: aload #12
    //   620: invokevirtual m_146908_ : ()F
    //   623: invokevirtual m_5618_ : (F)V
    //   626: aload #12
    //   628: aload #12
    //   630: invokevirtual m_146908_ : ()F
    //   633: invokevirtual m_5616_ : (F)V
    //   636: aload #12
    //   638: aload #12
    //   640: invokevirtual m_146908_ : ()F
    //   643: putfield f_19859_ : F
    //   646: aload #12
    //   648: aload #12
    //   650: invokevirtual m_146909_ : ()F
    //   653: putfield f_19860_ : F
    //   656: aload #12
    //   658: instanceof net/minecraft/world/entity/LivingEntity
    //   661: ifeq -> 691
    //   664: aload #12
    //   666: checkcast net/minecraft/world/entity/LivingEntity
    //   669: astore #13
    //   671: aload #13
    //   673: aload #13
    //   675: invokevirtual m_146908_ : ()F
    //   678: putfield f_20884_ : F
    //   681: aload #13
    //   683: aload #13
    //   685: invokevirtual m_146908_ : ()F
    //   688: putfield f_20886_ : F
    //   691: aload #11
    //   693: instanceof net/minecraft/world/entity/LivingEntity
    //   696: ifeq -> 732
    //   699: aload #11
    //   701: checkcast net/minecraft/world/entity/LivingEntity
    //   704: astore #12
    //   706: aload #12
    //   708: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   711: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   714: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   717: ifeq -> 732
    //   720: aload #12
    //   722: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   725: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   728: dload_2
    //   729: invokevirtual m_22100_ : (D)V
    //   732: aload #11
    //   734: instanceof net/minecraft/world/entity/LivingEntity
    //   737: ifeq -> 754
    //   740: aload #11
    //   742: checkcast net/minecraft/world/entity/LivingEntity
    //   745: astore #12
    //   747: aload #12
    //   749: dload_2
    //   750: d2f
    //   751: invokevirtual m_21153_ : (F)V
    //   754: aload #11
    //   756: instanceof net/minecraft/world/entity/LivingEntity
    //   759: ifeq -> 809
    //   762: aload #11
    //   764: checkcast net/minecraft/world/entity/LivingEntity
    //   767: astore #12
    //   769: aload #12
    //   771: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   774: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   777: invokevirtual get : ()Ljava/lang/Object;
    //   780: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   783: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   786: ifeq -> 809
    //   789: aload #12
    //   791: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   794: invokevirtual get : ()Ljava/lang/Object;
    //   797: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   800: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   803: ldc2_w 0.1
    //   806: invokevirtual m_22100_ : (D)V
    //   809: aload #10
    //   811: aload #11
    //   813: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   816: pop
    //   817: aload_0
    //   818: instanceof net/minecraft/world/level/Level
    //   821: ifeq -> 924
    //   824: aload_0
    //   825: checkcast net/minecraft/world/level/Level
    //   828: astore #10
    //   830: aload #10
    //   832: invokevirtual m_5776_ : ()Z
    //   835: ifne -> 884
    //   838: aload #10
    //   840: aconst_null
    //   841: dload #4
    //   843: dload #6
    //   845: dload #8
    //   847: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   850: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   853: new net/minecraft/resources/ResourceLocation
    //   856: dup
    //   857: ldc_w 'jujutsucraft:flame_explode'
    //   860: invokespecial <init> : (Ljava/lang/String;)V
    //   863: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   868: checkcast net/minecraft/sounds/SoundEvent
    //   871: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   874: ldc_w 5.0
    //   877: fconst_1
    //   878: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   881: goto -> 924
    //   884: aload #10
    //   886: dload #4
    //   888: dload #6
    //   890: dload #8
    //   892: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   895: new net/minecraft/resources/ResourceLocation
    //   898: dup
    //   899: ldc_w 'jujutsucraft:flame_explode'
    //   902: invokespecial <init> : (Ljava/lang/String;)V
    //   905: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   910: checkcast net/minecraft/sounds/SoundEvent
    //   913: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   916: ldc_w 5.0
    //   919: fconst_1
    //   920: iconst_0
    //   921: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   924: aload_1
    //   925: new net/minecraft/world/phys/Vec3
    //   928: dup
    //   929: aload_1
    //   930: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   933: invokevirtual m_7096_ : ()D
    //   936: ldc2_w 0.5
    //   939: aload_1
    //   940: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   943: ldc 'cnt1'
    //   945: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   948: ldc2_w 0.005
    //   951: dmul
    //   952: dsub
    //   953: dconst_0
    //   954: invokestatic max : (DD)D
    //   957: aload_1
    //   958: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   961: invokevirtual m_7094_ : ()D
    //   964: invokespecial <init> : (DDD)V
    //   967: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   970: goto -> 1314
    //   973: aload_1
    //   974: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   977: ldc 'cnt1'
    //   979: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   982: ldc2_w 100.0
    //   985: dcmpl
    //   986: ifne -> 1120
    //   989: aload_1
    //   990: instanceof net/minecraft/world/entity/LivingEntity
    //   993: ifeq -> 1042
    //   996: aload_1
    //   997: checkcast net/minecraft/world/entity/LivingEntity
    //   1000: astore #10
    //   1002: aload #10
    //   1004: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1007: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1010: invokevirtual get : ()Ljava/lang/Object;
    //   1013: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1016: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1019: ifeq -> 1042
    //   1022: aload #10
    //   1024: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1027: invokevirtual get : ()Ljava/lang/Object;
    //   1030: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1033: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1036: ldc2_w 4.0
    //   1039: invokevirtual m_22100_ : (D)V
    //   1042: aload_1
    //   1043: instanceof net/minecraft/world/entity/LivingEntity
    //   1046: ifeq -> 1093
    //   1049: aload_1
    //   1050: checkcast net/minecraft/world/entity/LivingEntity
    //   1053: astore #10
    //   1055: aload #10
    //   1057: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1060: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1063: invokevirtual get : ()Ljava/lang/Object;
    //   1066: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1069: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1072: ifeq -> 1093
    //   1075: aload #10
    //   1077: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1080: invokevirtual get : ()Ljava/lang/Object;
    //   1083: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1086: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1089: dconst_0
    //   1090: invokevirtual m_22100_ : (D)V
    //   1093: aload_0
    //   1094: aload_1
    //   1095: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1098: aload_1
    //   1099: instanceof net/minecraft/world/entity/LivingEntity
    //   1102: ifeq -> 1120
    //   1105: aload_1
    //   1106: checkcast net/minecraft/world/entity/LivingEntity
    //   1109: astore #10
    //   1111: aload #10
    //   1113: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1116: iconst_1
    //   1117: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1120: aload_1
    //   1121: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1124: ldc 'cnt1'
    //   1126: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1129: ldc2_w 120.0
    //   1132: dcmpl
    //   1133: ifne -> 1245
    //   1136: aload_1
    //   1137: instanceof net/minecraft/world/entity/LivingEntity
    //   1140: ifeq -> 1189
    //   1143: aload_1
    //   1144: checkcast net/minecraft/world/entity/LivingEntity
    //   1147: astore #10
    //   1149: aload #10
    //   1151: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1154: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1157: invokevirtual get : ()Ljava/lang/Object;
    //   1160: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1163: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1166: ifeq -> 1189
    //   1169: aload #10
    //   1171: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1174: invokevirtual get : ()Ljava/lang/Object;
    //   1177: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1180: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1183: ldc2_w -49.0
    //   1186: invokevirtual m_22100_ : (D)V
    //   1189: aload_1
    //   1190: instanceof net/minecraft/world/entity/LivingEntity
    //   1193: ifeq -> 1240
    //   1196: aload_1
    //   1197: checkcast net/minecraft/world/entity/LivingEntity
    //   1200: astore #10
    //   1202: aload #10
    //   1204: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1207: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1210: invokevirtual get : ()Ljava/lang/Object;
    //   1213: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1216: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1219: ifeq -> 1240
    //   1222: aload #10
    //   1224: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1227: invokevirtual get : ()Ljava/lang/Object;
    //   1230: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1233: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1236: dconst_0
    //   1237: invokevirtual m_22100_ : (D)V
    //   1240: aload_0
    //   1241: aload_1
    //   1242: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1245: aload_1
    //   1246: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1249: ldc 'cnt1'
    //   1251: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1254: ldc2_w 120.0
    //   1257: dcmpg
    //   1258: ifgt -> 1287
    //   1261: aload_1
    //   1262: new net/minecraft/world/phys/Vec3
    //   1265: dup
    //   1266: aload_1
    //   1267: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1270: invokevirtual m_7096_ : ()D
    //   1273: dconst_0
    //   1274: aload_1
    //   1275: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1278: invokevirtual m_7094_ : ()D
    //   1281: invokespecial <init> : (DDD)V
    //   1284: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1287: aload_1
    //   1288: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1291: ldc 'cnt1'
    //   1293: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1296: ldc2_w 160.0
    //   1299: dcmpl
    //   1300: iflt -> 1314
    //   1303: aload_1
    //   1304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1307: ldc_w 'skill'
    //   1310: dconst_0
    //   1311: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1314: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #28	-> 0
    //   #29	-> 4
    //   #30	-> 5
    //   #31	-> 7
    //   #32	-> 10
    //   #33	-> 13
    //   #34	-> 16
    //   #35	-> 36
    //   #36	-> 41
    //   #37	-> 65
    //   #38	-> 100
    //   #39	-> 124
    //   #40	-> 159
    //   #41	-> 165
    //   #42	-> 181
    //   #43	-> 187
    //   #44	-> 199
    //   #45	-> 203
    //   #46	-> 219
    //   #47	-> 233
    //   #48	-> 266
    //   #49	-> 286
    //   #50	-> 319
    //   #51	-> 337
    //   #52	-> 342
    //   #53	-> 355
    //   #54	-> 364
    //   #55	-> 412
    //   #56	-> 425
    //   #57	-> 457
    //   #58	-> 462
    //   #59	-> 481
    //   #61	-> 487
    //   #62	-> 491
    //   #63	-> 510
    //   #64	-> 561
    //   #63	-> 590
    //   #68	-> 594
    //   #69	-> 598
    //   #70	-> 607
    //   #71	-> 616
    //   #72	-> 626
    //   #73	-> 636
    //   #74	-> 646
    //   #75	-> 656
    //   #76	-> 671
    //   #77	-> 681
    //   #80	-> 691
    //   #81	-> 720
    //   #82	-> 732
    //   #83	-> 747
    //   #84	-> 754
    //   #85	-> 789
    //   #86	-> 809
    //   #89	-> 817
    //   #90	-> 830
    //   #91	-> 838
    //   #93	-> 884
    //   #97	-> 924
    //   #99	-> 973
    //   #100	-> 989
    //   #101	-> 1022
    //   #102	-> 1042
    //   #103	-> 1075
    //   #104	-> 1093
    //   #105	-> 1098
    //   #106	-> 1111
    //   #108	-> 1120
    //   #109	-> 1136
    //   #110	-> 1169
    //   #111	-> 1189
    //   #112	-> 1222
    //   #113	-> 1240
    //   #115	-> 1245
    //   #116	-> 1261
    //   #118	-> 1287
    //   #119	-> 1303
    //   #122	-> 1314
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   54	46	10	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   113	46	10	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   246	40	10	_livingEntity14	Lnet/minecraft/world/entity/LivingEntity;
    //   299	38	10	_livingEntity15	Lnet/minecraft/world/entity/LivingEntity;
    //   355	9	10	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   380	25	10	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   491	103	12	_ent	Lnet/minecraft/world/entity/Entity;
    //   671	20	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   598	93	12	_ent	Lnet/minecraft/world/entity/Entity;
    //   706	26	12	_livingEntity26	Lnet/minecraft/world/entity/LivingEntity;
    //   747	7	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   769	40	12	_livingEntity30	Lnet/minecraft/world/entity/LivingEntity;
    //   457	360	11	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   425	392	10	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   830	94	10	_level	Lnet/minecraft/world/level/Level;
    //   1002	40	10	_livingEntity38	Lnet/minecraft/world/entity/LivingEntity;
    //   1055	38	10	_livingEntity39	Lnet/minecraft/world/entity/LivingEntity;
    //   1111	9	10	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1149	40	10	_livingEntity42	Lnet/minecraft/world/entity/LivingEntity;
    //   1202	38	10	_livingEntity43	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1315	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1315	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1308	2	HP	D
    //   10	1305	4	x_pos	D
    //   13	1302	6	y_pos	D
    //   16	1299	8	z_pos	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\MaximumMeteorProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */