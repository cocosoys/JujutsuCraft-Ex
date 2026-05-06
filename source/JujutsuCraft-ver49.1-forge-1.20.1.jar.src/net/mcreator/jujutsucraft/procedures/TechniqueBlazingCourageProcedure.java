package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueBlazingCourageProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   9: astore #8
    //   11: dconst_0
    //   12: dstore #9
    //   14: dconst_0
    //   15: dstore #11
    //   17: dconst_0
    //   18: dstore #13
    //   20: dconst_0
    //   21: dstore #15
    //   23: dconst_0
    //   24: dstore #17
    //   26: dconst_0
    //   27: dstore #19
    //   29: dconst_0
    //   30: dstore #21
    //   32: dconst_0
    //   33: dstore #23
    //   35: dconst_0
    //   36: dstore #25
    //   38: aload #7
    //   40: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   43: ldc 'cnt1'
    //   45: aload #7
    //   47: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   50: ldc 'cnt1'
    //   52: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   55: dconst_1
    //   56: dadd
    //   57: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   60: aload #7
    //   62: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   65: ldc 'cnt1'
    //   67: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   70: dconst_1
    //   71: dcmpl
    //   72: ifne -> 596
    //   75: aload #7
    //   77: instanceof net/minecraft/world/entity/LivingEntity
    //   80: ifeq -> 99
    //   83: aload #7
    //   85: checkcast net/minecraft/world/entity/LivingEntity
    //   88: astore #27
    //   90: aload #27
    //   92: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   95: iconst_1
    //   96: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   99: aload #7
    //   101: instanceof net/minecraft/world/entity/LivingEntity
    //   104: ifeq -> 154
    //   107: aload #7
    //   109: checkcast net/minecraft/world/entity/LivingEntity
    //   112: astore #27
    //   114: aload #27
    //   116: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   119: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   122: invokevirtual get : ()Ljava/lang/Object;
    //   125: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   128: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   131: ifeq -> 154
    //   134: aload #27
    //   136: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   139: invokevirtual get : ()Ljava/lang/Object;
    //   142: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   145: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   148: ldc2_w 100.0
    //   151: invokevirtual m_22100_ : (D)V
    //   154: aload_0
    //   155: aload #7
    //   157: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   160: aload_0
    //   161: instanceof net/minecraft/world/level/Level
    //   164: ifeq -> 259
    //   167: aload_0
    //   168: checkcast net/minecraft/world/level/Level
    //   171: astore #27
    //   173: aload #27
    //   175: invokevirtual m_5776_ : ()Z
    //   178: ifne -> 223
    //   181: aload #27
    //   183: aconst_null
    //   184: dload_1
    //   185: dload_3
    //   186: dload #5
    //   188: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   191: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   194: new net/minecraft/resources/ResourceLocation
    //   197: dup
    //   198: ldc 'entity.blaze.shoot'
    //   200: invokespecial <init> : (Ljava/lang/String;)V
    //   203: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   208: checkcast net/minecraft/sounds/SoundEvent
    //   211: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   214: fconst_1
    //   215: ldc 0.5
    //   217: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   220: goto -> 259
    //   223: aload #27
    //   225: dload_1
    //   226: dload_3
    //   227: dload #5
    //   229: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   232: new net/minecraft/resources/ResourceLocation
    //   235: dup
    //   236: ldc 'entity.blaze.shoot'
    //   238: invokespecial <init> : (Ljava/lang/String;)V
    //   241: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   246: checkcast net/minecraft/sounds/SoundEvent
    //   249: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   252: fconst_1
    //   253: ldc 0.5
    //   255: iconst_0
    //   256: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   259: aload #7
    //   261: instanceof net/minecraft/world/entity/LivingEntity
    //   264: ifeq -> 306
    //   267: aload #7
    //   269: checkcast net/minecraft/world/entity/LivingEntity
    //   272: astore #27
    //   274: aload #27
    //   276: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   279: invokevirtual m_5776_ : ()Z
    //   282: ifne -> 306
    //   285: aload #27
    //   287: new net/minecraft/world/effect/MobEffectInstance
    //   290: dup
    //   291: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   294: bipush #10
    //   296: iconst_4
    //   297: iconst_0
    //   298: iconst_0
    //   299: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   302: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   305: pop
    //   306: aload #7
    //   308: instanceof net/minecraft/world/entity/LivingEntity
    //   311: ifeq -> 329
    //   314: aload #7
    //   316: checkcast net/minecraft/world/entity/LivingEntity
    //   319: astore #27
    //   321: aload #27
    //   323: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   326: goto -> 332
    //   329: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   332: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   335: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   338: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   341: if_acmpeq -> 382
    //   344: aload #7
    //   346: instanceof net/minecraft/world/entity/LivingEntity
    //   349: ifeq -> 367
    //   352: aload #7
    //   354: checkcast net/minecraft/world/entity/LivingEntity
    //   357: astore #28
    //   359: aload #28
    //   361: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   364: goto -> 370
    //   367: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   370: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   373: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SWORD_OGI : Lnet/minecraftforge/registries/RegistryObject;
    //   376: invokevirtual get : ()Ljava/lang/Object;
    //   379: if_acmpne -> 513
    //   382: new net/minecraft/world/item/ItemStack
    //   385: dup
    //   386: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.BLAZING_COURAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   389: invokevirtual get : ()Ljava/lang/Object;
    //   392: checkcast net/minecraft/world/level/ItemLike
    //   395: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   398: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   401: astore #8
    //   403: aload #7
    //   405: instanceof net/minecraft/world/entity/LivingEntity
    //   408: ifeq -> 426
    //   411: aload #7
    //   413: checkcast net/minecraft/world/entity/LivingEntity
    //   416: astore #30
    //   418: aload #30
    //   420: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   423: goto -> 429
    //   426: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   429: invokevirtual m_41783_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   432: astore #29
    //   434: aload #29
    //   436: ifnull -> 449
    //   439: aload #8
    //   441: aload #29
    //   443: invokevirtual m_6426_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   446: invokevirtual m_41751_ : (Lnet/minecraft/nbt/CompoundTag;)V
    //   449: aload #7
    //   451: instanceof net/minecraft/world/entity/LivingEntity
    //   454: ifeq -> 510
    //   457: aload #7
    //   459: checkcast net/minecraft/world/entity/LivingEntity
    //   462: astore #29
    //   464: aload #8
    //   466: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   469: astore #30
    //   471: aload #30
    //   473: iconst_1
    //   474: invokevirtual m_41764_ : (I)V
    //   477: aload #29
    //   479: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   482: aload #30
    //   484: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   487: aload #29
    //   489: instanceof net/minecraft/world/entity/player/Player
    //   492: ifeq -> 510
    //   495: aload #29
    //   497: checkcast net/minecraft/world/entity/player/Player
    //   500: astore #31
    //   502: aload #31
    //   504: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   507: invokevirtual m_6596_ : ()V
    //   510: goto -> 562
    //   513: aload #7
    //   515: instanceof net/minecraft/world/entity/player/Player
    //   518: ifeq -> 562
    //   521: aload #7
    //   523: checkcast net/minecraft/world/entity/player/Player
    //   526: astore #29
    //   528: new net/minecraft/world/item/ItemStack
    //   531: dup
    //   532: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.BLAZING_COURAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   535: invokevirtual get : ()Ljava/lang/Object;
    //   538: checkcast net/minecraft/world/level/ItemLike
    //   541: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   544: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   547: astore #30
    //   549: aload #30
    //   551: iconst_1
    //   552: invokevirtual m_41764_ : (I)V
    //   555: aload #29
    //   557: aload #30
    //   559: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   562: iconst_1
    //   563: istore #27
    //   565: aload #7
    //   567: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   570: aconst_null
    //   571: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   574: iload #27
    //   576: aload #7
    //   578: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   583: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   586: aload_0
    //   587: dload_1
    //   588: dload_3
    //   589: dload #5
    //   591: aload #7
    //   593: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   596: aload #7
    //   598: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   601: dstore #25
    //   603: aload #7
    //   605: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   608: ldc 'cnt1'
    //   610: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   613: ldc2_w 2.0
    //   616: drem
    //   617: dconst_1
    //   618: dcmpl
    //   619: ifne -> 831
    //   622: aload_0
    //   623: instanceof net/minecraft/world/level/Level
    //   626: ifeq -> 723
    //   629: aload_0
    //   630: checkcast net/minecraft/world/level/Level
    //   633: astore #27
    //   635: aload #27
    //   637: invokevirtual m_5776_ : ()Z
    //   640: ifne -> 686
    //   643: aload #27
    //   645: aconst_null
    //   646: dload_1
    //   647: dload_3
    //   648: dload #5
    //   650: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   653: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   656: new net/minecraft/resources/ResourceLocation
    //   659: dup
    //   660: ldc 'entity.blaze.shoot'
    //   662: invokespecial <init> : (Ljava/lang/String;)V
    //   665: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   670: checkcast net/minecraft/sounds/SoundEvent
    //   673: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   676: ldc_w 0.25
    //   679: fconst_1
    //   680: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   683: goto -> 723
    //   686: aload #27
    //   688: dload_1
    //   689: dload_3
    //   690: dload #5
    //   692: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   695: new net/minecraft/resources/ResourceLocation
    //   698: dup
    //   699: ldc 'entity.blaze.shoot'
    //   701: invokespecial <init> : (Ljava/lang/String;)V
    //   704: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   709: checkcast net/minecraft/sounds/SoundEvent
    //   712: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   715: ldc_w 0.25
    //   718: fconst_1
    //   719: iconst_0
    //   720: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   723: aload #7
    //   725: invokevirtual m_20185_ : ()D
    //   728: dstore #9
    //   730: aload #7
    //   732: invokevirtual m_20186_ : ()D
    //   735: aload #7
    //   737: invokevirtual m_20206_ : ()F
    //   740: f2d
    //   741: ldc2_w 0.5
    //   744: dmul
    //   745: invokestatic random : ()D
    //   748: dmul
    //   749: dadd
    //   750: dstore #11
    //   752: aload #7
    //   754: invokevirtual m_20189_ : ()D
    //   757: dstore #13
    //   759: aload_0
    //   760: ldc2_w 36.0
    //   763: dload #25
    //   765: dmul
    //   766: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   769: ldc2_w 45.0
    //   772: ldc2_w 135.0
    //   775: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   778: aload #7
    //   780: invokevirtual m_20205_ : ()F
    //   783: fconst_1
    //   784: fmul
    //   785: f2d
    //   786: aload #7
    //   788: invokevirtual m_20205_ : ()F
    //   791: f2d
    //   792: ldc2_w 0.5
    //   795: dmul
    //   796: ldc2_w 1.5
    //   799: dadd
    //   800: ldc2_w 3.0
    //   803: dload #9
    //   805: dload #9
    //   807: dload #11
    //   809: dload #11
    //   811: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   814: dconst_0
    //   815: ldc2_w 360.0
    //   818: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   821: dload #13
    //   823: dload #13
    //   825: ldc_w 'jujutsucraft:particle_curse_power_blue'
    //   828: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   831: aload_0
    //   832: ldc2_w 8.0
    //   835: dload #25
    //   837: dmul
    //   838: ldc2_w 90.0
    //   841: ldc2_w 0.5
    //   844: dload #25
    //   846: dmul
    //   847: ldc2_w 0.75
    //   850: dload #25
    //   852: dmul
    //   853: ldc2_w 12.0
    //   856: dload #25
    //   858: dmul
    //   859: aload #7
    //   861: invokevirtual m_20185_ : ()D
    //   864: aload #7
    //   866: invokevirtual m_20185_ : ()D
    //   869: aload #7
    //   871: invokevirtual m_20186_ : ()D
    //   874: aload #7
    //   876: invokevirtual m_20186_ : ()D
    //   879: invokestatic random : ()D
    //   882: dload #25
    //   884: dmul
    //   885: dadd
    //   886: dconst_0
    //   887: aload #7
    //   889: invokevirtual m_20189_ : ()D
    //   892: aload #7
    //   894: invokevirtual m_20189_ : ()D
    //   897: ldc_w 'jujutsucraft:particle_curse_power_blue'
    //   900: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   903: aload_0
    //   904: ldc2_w 8.0
    //   907: dload #25
    //   909: dmul
    //   910: ldc2_w 90.0
    //   913: dconst_0
    //   914: dload #25
    //   916: dmul
    //   917: ldc2_w 8.0
    //   920: dload #25
    //   922: dmul
    //   923: ldc2_w 12.0
    //   926: dload #25
    //   928: dmul
    //   929: aload #7
    //   931: invokevirtual m_20185_ : ()D
    //   934: aload #7
    //   936: invokevirtual m_20185_ : ()D
    //   939: aload #7
    //   941: invokevirtual m_20186_ : ()D
    //   944: aload #7
    //   946: invokevirtual m_20186_ : ()D
    //   949: invokestatic random : ()D
    //   952: dload #25
    //   954: dmul
    //   955: dadd
    //   956: dconst_0
    //   957: aload #7
    //   959: invokevirtual m_20189_ : ()D
    //   962: aload #7
    //   964: invokevirtual m_20189_ : ()D
    //   967: ldc_w 'jujutsucraft:particle_curse_power_blue'
    //   970: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   973: aload #7
    //   975: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   978: ldc 'cnt1'
    //   980: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   983: ldc2_w 10.0
    //   986: dcmpl
    //   987: ifle -> 1002
    //   990: aload #7
    //   992: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   995: ldc_w 'skill'
    //   998: dconst_0
    //   999: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1002: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #28	-> 0
    //   #29	-> 5
    //   #30	-> 6
    //   #31	-> 11
    //   #32	-> 14
    //   #33	-> 17
    //   #34	-> 20
    //   #35	-> 23
    //   #36	-> 26
    //   #37	-> 29
    //   #38	-> 32
    //   #39	-> 35
    //   #40	-> 38
    //   #41	-> 60
    //   #42	-> 75
    //   #43	-> 90
    //   #44	-> 99
    //   #45	-> 134
    //   #46	-> 154
    //   #47	-> 160
    //   #48	-> 173
    //   #49	-> 181
    //   #51	-> 223
    //   #54	-> 259
    //   #55	-> 285
    //   #56	-> 306
    //   #57	-> 344
    //   #58	-> 382
    //   #60	-> 403
    //   #61	-> 434
    //   #62	-> 439
    //   #64	-> 449
    //   #65	-> 464
    //   #66	-> 471
    //   #67	-> 477
    //   #68	-> 487
    //   #69	-> 502
    //   #70	-> 510
    //   #72	-> 513
    //   #73	-> 528
    //   #74	-> 549
    //   #75	-> 555
    //   #79	-> 562
    //   #80	-> 565
    //   #85	-> 586
    //   #87	-> 596
    //   #88	-> 603
    //   #89	-> 622
    //   #90	-> 635
    //   #91	-> 643
    //   #93	-> 686
    //   #96	-> 723
    //   #97	-> 730
    //   #98	-> 752
    //   #99	-> 759
    //   #100	-> 811
    //   #99	-> 828
    //   #102	-> 831
    //   #104	-> 903
    //   #106	-> 973
    //   #107	-> 990
    //   #109	-> 1002
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   90	9	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   114	40	27	_livingEntity4	Lnet/minecraft/world/entity/LivingEntity;
    //   173	86	27	_level	Lnet/minecraft/world/level/Level;
    //   274	32	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   321	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   359	8	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   418	8	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   434	15	29	_nbtTag	Lnet/minecraft/nbt/CompoundTag;
    //   502	8	31	_player	Lnet/minecraft/world/entity/player/Player;
    //   471	39	30	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   464	46	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   549	13	30	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   528	34	29	_player	Lnet/minecraft/world/entity/player/Player;
    //   565	21	27	_setval	Z
    //   635	88	27	_level	Lnet/minecraft/world/level/Level;
    //   0	1003	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1003	1	x	D
    //   0	1003	3	y	D
    //   0	1003	5	z	D
    //   0	1003	7	entity	Lnet/minecraft/world/entity/Entity;
    //   11	992	8	getItem	Lnet/minecraft/world/item/ItemStack;
    //   14	989	9	x_pos	D
    //   17	986	11	y_pos	D
    //   20	983	13	z_pos	D
    //   23	980	15	distance	D
    //   26	977	17	rad1	D
    //   29	974	19	y_power	D
    //   32	971	21	z_power	D
    //   35	968	23	x_power	D
    //   38	965	25	range	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueBlazingCourageProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */