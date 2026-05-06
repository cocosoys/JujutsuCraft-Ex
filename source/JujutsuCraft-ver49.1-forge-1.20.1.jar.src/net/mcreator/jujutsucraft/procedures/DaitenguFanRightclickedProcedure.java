package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class DaitenguFanRightclickedProcedure {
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
    //   38: dconst_0
    //   39: dstore #27
    //   41: dconst_0
    //   42: dstore #29
    //   44: dconst_0
    //   45: dstore #31
    //   47: dconst_0
    //   48: dstore #33
    //   50: aload #7
    //   52: instanceof net/minecraft/world/entity/LivingEntity
    //   55: ifeq -> 73
    //   58: aload #7
    //   60: checkcast net/minecraft/world/entity/LivingEntity
    //   63: astore #35
    //   65: aload #35
    //   67: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   70: goto -> 76
    //   73: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   76: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   79: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DAITENGU_FAN : Lnet/minecraftforge/registries/RegistryObject;
    //   82: invokevirtual get : ()Ljava/lang/Object;
    //   85: if_acmpne -> 146
    //   88: aload #7
    //   90: instanceof net/minecraft/world/entity/LivingEntity
    //   93: ifeq -> 111
    //   96: aload #7
    //   98: checkcast net/minecraft/world/entity/LivingEntity
    //   101: astore #37
    //   103: aload #37
    //   105: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   108: goto -> 114
    //   111: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   114: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   117: astore #8
    //   119: aload #7
    //   121: instanceof net/minecraft/world/entity/LivingEntity
    //   124: ifeq -> 143
    //   127: aload #7
    //   129: checkcast net/minecraft/world/entity/LivingEntity
    //   132: astore #37
    //   134: aload #37
    //   136: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   139: iconst_1
    //   140: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   143: goto -> 239
    //   146: aload #7
    //   148: instanceof net/minecraft/world/entity/LivingEntity
    //   151: ifeq -> 169
    //   154: aload #7
    //   156: checkcast net/minecraft/world/entity/LivingEntity
    //   159: astore #36
    //   161: aload #36
    //   163: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   166: goto -> 172
    //   169: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   172: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   175: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DAITENGU_FAN : Lnet/minecraftforge/registries/RegistryObject;
    //   178: invokevirtual get : ()Ljava/lang/Object;
    //   181: if_acmpne -> 239
    //   184: aload #7
    //   186: instanceof net/minecraft/world/entity/LivingEntity
    //   189: ifeq -> 207
    //   192: aload #7
    //   194: checkcast net/minecraft/world/entity/LivingEntity
    //   197: astore #37
    //   199: aload #37
    //   201: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   204: goto -> 210
    //   207: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   210: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   213: astore #8
    //   215: aload #7
    //   217: instanceof net/minecraft/world/entity/LivingEntity
    //   220: ifeq -> 239
    //   223: aload #7
    //   225: checkcast net/minecraft/world/entity/LivingEntity
    //   228: astore #37
    //   230: aload #37
    //   232: getstatic net/minecraft/world/InteractionHand.OFF_HAND : Lnet/minecraft/world/InteractionHand;
    //   235: iconst_1
    //   236: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   239: aload #8
    //   241: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   244: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DAITENGU_FAN : Lnet/minecraftforge/registries/RegistryObject;
    //   247: invokevirtual get : ()Ljava/lang/Object;
    //   250: if_acmpne -> 1584
    //   253: aload #7
    //   255: instanceof net/minecraft/world/entity/LivingEntity
    //   258: ifeq -> 308
    //   261: aload #7
    //   263: checkcast net/minecraft/world/entity/LivingEntity
    //   266: astore #35
    //   268: aload #35
    //   270: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   273: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   276: invokevirtual get : ()Ljava/lang/Object;
    //   279: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   282: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   285: ifeq -> 308
    //   288: aload #35
    //   290: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   293: invokevirtual get : ()Ljava/lang/Object;
    //   296: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   299: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   302: ldc2_w -5.0
    //   305: invokevirtual m_22100_ : (D)V
    //   308: aload #7
    //   310: instanceof net/minecraft/world/entity/LivingEntity
    //   313: ifeq -> 369
    //   316: aload #7
    //   318: checkcast net/minecraft/world/entity/LivingEntity
    //   321: astore #35
    //   323: aload #35
    //   325: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   328: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   331: invokevirtual get : ()Ljava/lang/Object;
    //   334: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   337: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   340: ifeq -> 369
    //   343: aload #35
    //   345: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   348: invokevirtual get : ()Ljava/lang/Object;
    //   351: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   354: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   357: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   360: iconst_0
    //   361: iconst_1
    //   362: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
    //   365: i2d
    //   366: invokevirtual m_22100_ : (D)V
    //   369: aload_0
    //   370: aload #7
    //   372: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   375: aload #7
    //   377: instanceof net/minecraft/world/entity/player/Player
    //   380: ifeq -> 434
    //   383: aload #7
    //   385: checkcast net/minecraft/world/entity/player/Player
    //   388: astore #35
    //   390: aload #35
    //   392: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   395: getfield f_35937_ : Z
    //   398: ifeq -> 434
    //   401: aload #7
    //   403: instanceof net/minecraft/world/entity/player/Player
    //   406: ifeq -> 431
    //   409: aload #7
    //   411: checkcast net/minecraft/world/entity/player/Player
    //   414: astore #36
    //   416: aload #36
    //   418: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   421: aload #8
    //   423: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   426: bipush #20
    //   428: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   431: goto -> 465
    //   434: aload #7
    //   436: instanceof net/minecraft/world/entity/player/Player
    //   439: ifeq -> 465
    //   442: aload #7
    //   444: checkcast net/minecraft/world/entity/player/Player
    //   447: astore #36
    //   449: aload #36
    //   451: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   454: aload #8
    //   456: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   459: sipush #200
    //   462: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   465: aload #7
    //   467: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   470: ldc 'skill'
    //   472: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   475: dstore #9
    //   477: aload #7
    //   479: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   482: ldc 'skill'
    //   484: dconst_1
    //   485: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   488: aload_0
    //   489: instanceof net/minecraft/world/level/Level
    //   492: ifeq -> 587
    //   495: aload_0
    //   496: checkcast net/minecraft/world/level/Level
    //   499: astore #35
    //   501: aload #35
    //   503: invokevirtual m_5776_ : ()Z
    //   506: ifne -> 551
    //   509: aload #35
    //   511: aconst_null
    //   512: dload_1
    //   513: dload_3
    //   514: dload #5
    //   516: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   519: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   522: new net/minecraft/resources/ResourceLocation
    //   525: dup
    //   526: ldc 'block.end_gateway.spawn'
    //   528: invokespecial <init> : (Ljava/lang/String;)V
    //   531: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   536: checkcast net/minecraft/sounds/SoundEvent
    //   539: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   542: fconst_2
    //   543: ldc 0.75
    //   545: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   548: goto -> 587
    //   551: aload #35
    //   553: dload_1
    //   554: dload_3
    //   555: dload #5
    //   557: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   560: new net/minecraft/resources/ResourceLocation
    //   563: dup
    //   564: ldc 'block.end_gateway.spawn'
    //   566: invokespecial <init> : (Ljava/lang/String;)V
    //   569: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   574: checkcast net/minecraft/sounds/SoundEvent
    //   577: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   580: fconst_2
    //   581: ldc 0.75
    //   583: iconst_0
    //   584: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   587: aload_0
    //   588: instanceof net/minecraft/world/level/Level
    //   591: ifeq -> 686
    //   594: aload_0
    //   595: checkcast net/minecraft/world/level/Level
    //   598: astore #35
    //   600: aload #35
    //   602: invokevirtual m_5776_ : ()Z
    //   605: ifne -> 650
    //   608: aload #35
    //   610: aconst_null
    //   611: dload_1
    //   612: dload_3
    //   613: dload #5
    //   615: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   618: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   621: new net/minecraft/resources/ResourceLocation
    //   624: dup
    //   625: ldc 'block.end_gateway.spawn'
    //   627: invokespecial <init> : (Ljava/lang/String;)V
    //   630: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   635: checkcast net/minecraft/sounds/SoundEvent
    //   638: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   641: fconst_2
    //   642: ldc 0.5
    //   644: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   647: goto -> 686
    //   650: aload #35
    //   652: dload_1
    //   653: dload_3
    //   654: dload #5
    //   656: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   659: new net/minecraft/resources/ResourceLocation
    //   662: dup
    //   663: ldc 'block.end_gateway.spawn'
    //   665: invokespecial <init> : (Ljava/lang/String;)V
    //   668: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   673: checkcast net/minecraft/sounds/SoundEvent
    //   676: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   679: fconst_2
    //   680: ldc 0.5
    //   682: iconst_0
    //   683: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   686: aload_0
    //   687: instanceof net/minecraft/world/level/Level
    //   690: ifeq -> 783
    //   693: aload_0
    //   694: checkcast net/minecraft/world/level/Level
    //   697: astore #35
    //   699: aload #35
    //   701: invokevirtual m_5776_ : ()Z
    //   704: ifne -> 748
    //   707: aload #35
    //   709: aconst_null
    //   710: dload_1
    //   711: dload_3
    //   712: dload #5
    //   714: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   717: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   720: new net/minecraft/resources/ResourceLocation
    //   723: dup
    //   724: ldc 'entity.player.attack.sweep'
    //   726: invokespecial <init> : (Ljava/lang/String;)V
    //   729: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   734: checkcast net/minecraft/sounds/SoundEvent
    //   737: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   740: fconst_2
    //   741: fconst_1
    //   742: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   745: goto -> 783
    //   748: aload #35
    //   750: dload_1
    //   751: dload_3
    //   752: dload #5
    //   754: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   757: new net/minecraft/resources/ResourceLocation
    //   760: dup
    //   761: ldc 'entity.player.attack.sweep'
    //   763: invokespecial <init> : (Ljava/lang/String;)V
    //   766: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   771: checkcast net/minecraft/sounds/SoundEvent
    //   774: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   777: fconst_2
    //   778: fconst_1
    //   779: iconst_0
    //   780: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   783: aload #7
    //   785: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   788: dstore #29
    //   790: dconst_1
    //   791: dstore #21
    //   793: aload #7
    //   795: invokevirtual m_146908_ : ()F
    //   798: ldc 90.0
    //   800: fadd
    //   801: f2d
    //   802: invokestatic toRadians : (D)D
    //   805: dstore #17
    //   807: aload #7
    //   809: invokevirtual m_146909_ : ()F
    //   812: f2d
    //   813: invokestatic toRadians : (D)D
    //   816: dstore #31
    //   818: fconst_1
    //   819: aload #7
    //   821: invokevirtual m_20205_ : ()F
    //   824: fadd
    //   825: f2d
    //   826: dstore #11
    //   828: aload #7
    //   830: invokevirtual m_20185_ : ()D
    //   833: dload #17
    //   835: invokestatic cos : (D)D
    //   838: dload #31
    //   840: invokestatic cos : (D)D
    //   843: dmul
    //   844: dload #11
    //   846: dmul
    //   847: dadd
    //   848: dstore #13
    //   850: aload #7
    //   852: invokevirtual m_20186_ : ()D
    //   855: aload #7
    //   857: invokevirtual m_20206_ : ()F
    //   860: f2d
    //   861: ldc2_w 0.75
    //   864: dmul
    //   865: dadd
    //   866: dload #31
    //   868: invokestatic sin : (D)D
    //   871: ldc2_w -1.0
    //   874: dmul
    //   875: dload #11
    //   877: dmul
    //   878: dadd
    //   879: dstore #33
    //   881: aload #7
    //   883: invokevirtual m_20189_ : ()D
    //   886: dload #17
    //   888: invokestatic sin : (D)D
    //   891: dload #31
    //   893: invokestatic cos : (D)D
    //   896: dmul
    //   897: dload #11
    //   899: dmul
    //   900: dadd
    //   901: dstore #15
    //   903: aload #7
    //   905: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   908: getfield f_82479_ : D
    //   911: dstore #27
    //   913: aload #7
    //   915: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   918: getfield f_82480_ : D
    //   921: dstore #23
    //   923: aload #7
    //   925: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   928: getfield f_82481_ : D
    //   931: dstore #25
    //   933: iconst_0
    //   934: istore #35
    //   936: iload #35
    //   938: bipush #16
    //   940: if_icmpge -> 1220
    //   943: dload #13
    //   945: dload #27
    //   947: dadd
    //   948: dstore #13
    //   950: dload #33
    //   952: dload #23
    //   954: dadd
    //   955: dstore #33
    //   957: dload #15
    //   959: dload #25
    //   961: dadd
    //   962: dstore #15
    //   964: aload #7
    //   966: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   969: ldc_w 'Damage'
    //   972: ldc2_w 15.0
    //   975: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   978: dload #19
    //   980: dconst_0
    //   981: dcmpl
    //   982: ifle -> 1063
    //   985: iconst_0
    //   986: istore #36
    //   988: iload #36
    //   990: dload #19
    //   992: d2i
    //   993: if_icmpge -> 1063
    //   996: aload #7
    //   998: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1001: ldc_w 'Damage'
    //   1004: aload #7
    //   1006: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1009: ldc_w 'Damage'
    //   1012: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1015: ldc2_w 0.9
    //   1018: dmul
    //   1019: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1022: aload #7
    //   1024: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1027: ldc_w 'Damage'
    //   1030: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1033: ldc2_w 10.0
    //   1036: dcmpg
    //   1037: ifge -> 1057
    //   1040: aload #7
    //   1042: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1045: ldc_w 'Damage'
    //   1048: ldc2_w 10.0
    //   1051: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1054: goto -> 1063
    //   1057: iinc #36, 1
    //   1060: goto -> 988
    //   1063: aload #7
    //   1065: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1068: ldc_w 'Damage'
    //   1071: aload #7
    //   1073: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1076: ldc_w 'Damage'
    //   1079: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1082: dload #21
    //   1084: dmul
    //   1085: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1088: aload #7
    //   1090: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1093: ldc_w 'Range'
    //   1096: ldc2_w 10.0
    //   1099: dload #21
    //   1101: dmul
    //   1102: dload #29
    //   1104: dmul
    //   1105: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1108: aload #7
    //   1110: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1113: ldc_w 'knockback'
    //   1116: dconst_1
    //   1117: dload #21
    //   1119: dmul
    //   1120: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1123: aload_0
    //   1124: dload #13
    //   1126: dload #33
    //   1128: dload #15
    //   1130: aload #7
    //   1132: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1135: aload #7
    //   1137: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1140: ldc_w 'BlockRange'
    //   1143: ldc2_w 4.0
    //   1146: dload #21
    //   1148: dmul
    //   1149: dload #29
    //   1151: dmul
    //   1152: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1155: aload #7
    //   1157: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1160: ldc_w 'BlockDamage'
    //   1163: ldc2_w 4.0
    //   1166: dload #21
    //   1168: dmul
    //   1169: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1172: aload #7
    //   1174: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1177: ldc_w 'noEffect'
    //   1180: iconst_1
    //   1181: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1184: aload #7
    //   1186: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1189: ldc_w 'noParticle'
    //   1192: iconst_1
    //   1193: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1196: aload_0
    //   1197: dload #13
    //   1199: dload #33
    //   1201: dload #15
    //   1203: aload #7
    //   1205: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1208: dload #19
    //   1210: dconst_1
    //   1211: dadd
    //   1212: dstore #19
    //   1214: iinc #35, 1
    //   1217: goto -> 936
    //   1220: aload #7
    //   1222: invokevirtual m_146908_ : ()F
    //   1225: ldc 90.0
    //   1227: fadd
    //   1228: f2d
    //   1229: invokestatic toRadians : (D)D
    //   1232: dstore #17
    //   1234: aload #7
    //   1236: invokevirtual m_146909_ : ()F
    //   1239: f2d
    //   1240: invokestatic toRadians : (D)D
    //   1243: dstore #31
    //   1245: fconst_1
    //   1246: aload #7
    //   1248: invokevirtual m_20205_ : ()F
    //   1251: fadd
    //   1252: f2d
    //   1253: dstore #11
    //   1255: aload #7
    //   1257: invokevirtual m_20185_ : ()D
    //   1260: dload #17
    //   1262: invokestatic cos : (D)D
    //   1265: dload #31
    //   1267: invokestatic cos : (D)D
    //   1270: dmul
    //   1271: dload #11
    //   1273: dmul
    //   1274: dadd
    //   1275: dstore #13
    //   1277: aload #7
    //   1279: invokevirtual m_20186_ : ()D
    //   1282: aload #7
    //   1284: invokevirtual m_20206_ : ()F
    //   1287: f2d
    //   1288: ldc2_w 0.75
    //   1291: dmul
    //   1292: dadd
    //   1293: dload #31
    //   1295: invokestatic sin : (D)D
    //   1298: ldc2_w -1.0
    //   1301: dmul
    //   1302: dload #11
    //   1304: dmul
    //   1305: dadd
    //   1306: dstore #33
    //   1308: aload #7
    //   1310: invokevirtual m_20189_ : ()D
    //   1313: dload #17
    //   1315: invokestatic sin : (D)D
    //   1318: dload #31
    //   1320: invokestatic cos : (D)D
    //   1323: dmul
    //   1324: dload #11
    //   1326: dmul
    //   1327: dadd
    //   1328: dstore #15
    //   1330: aload #7
    //   1332: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1335: ldc_w 'Damage'
    //   1338: ldc2_w 18.0
    //   1341: dload #21
    //   1343: dmul
    //   1344: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1347: aload #7
    //   1349: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1352: ldc_w 'Range'
    //   1355: ldc2_w 16.0
    //   1358: dload #21
    //   1360: dmul
    //   1361: dload #29
    //   1363: dmul
    //   1364: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1367: aload #7
    //   1369: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1372: ldc_w 'knockback'
    //   1375: dconst_1
    //   1376: dload #21
    //   1378: dmul
    //   1379: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1382: aload_0
    //   1383: dload #13
    //   1385: dload #33
    //   1387: dload #15
    //   1389: aload #7
    //   1391: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1394: aload #7
    //   1396: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1399: ldc_w 'Range'
    //   1402: ldc2_w 16.0
    //   1405: dload #21
    //   1407: dmul
    //   1408: dload #29
    //   1410: dmul
    //   1411: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1414: aload #7
    //   1416: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1419: ldc_w 'knockback'
    //   1422: dconst_1
    //   1423: dload #21
    //   1425: dmul
    //   1426: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1429: aload_0
    //   1430: dload #13
    //   1432: dload #33
    //   1434: dload #15
    //   1436: aload #7
    //   1438: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1441: aload_0
    //   1442: instanceof net/minecraft/server/level/ServerLevel
    //   1445: ifeq -> 1498
    //   1448: aload_0
    //   1449: checkcast net/minecraft/server/level/ServerLevel
    //   1452: astore #35
    //   1454: aload #35
    //   1456: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1459: dload #13
    //   1461: dload #33
    //   1463: dload #15
    //   1465: ldc2_w 10.0
    //   1468: dload #21
    //   1470: dmul
    //   1471: dload #29
    //   1473: dmul
    //   1474: d2i
    //   1475: ldc2_w 4.0
    //   1478: dload #29
    //   1480: dmul
    //   1481: ldc2_w 4.0
    //   1484: dload #29
    //   1486: dmul
    //   1487: ldc2_w 4.0
    //   1490: dload #29
    //   1492: dmul
    //   1493: dconst_1
    //   1494: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1497: pop
    //   1498: iconst_0
    //   1499: istore #35
    //   1501: iload #35
    //   1503: ldc2_w 36.0
    //   1506: dload #21
    //   1508: dmul
    //   1509: dload #29
    //   1511: dmul
    //   1512: d2i
    //   1513: if_icmpge -> 1572
    //   1516: aload_0
    //   1517: dload #29
    //   1519: ldc2_w 0.1
    //   1522: dmul
    //   1523: dconst_1
    //   1524: ldc2_w 35.0
    //   1527: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1530: ldc2_w 4.0
    //   1533: ldc2_w 8.0
    //   1536: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1539: dload #13
    //   1541: dload #13
    //   1543: dload #27
    //   1545: dadd
    //   1546: dload #33
    //   1548: dload #33
    //   1550: dload #23
    //   1552: dadd
    //   1553: dload #15
    //   1555: dload #15
    //   1557: dload #25
    //   1559: dadd
    //   1560: ldc_w 'minecraft:cloud'
    //   1563: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1566: iinc #35, 1
    //   1569: goto -> 1501
    //   1572: aload #7
    //   1574: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1577: ldc 'skill'
    //   1579: dload #9
    //   1581: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1584: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #25	-> 0
    //   #26	-> 5
    //   #27	-> 6
    //   #28	-> 11
    //   #29	-> 14
    //   #30	-> 17
    //   #31	-> 20
    //   #32	-> 23
    //   #33	-> 26
    //   #34	-> 29
    //   #35	-> 32
    //   #36	-> 35
    //   #37	-> 38
    //   #38	-> 41
    //   #39	-> 44
    //   #40	-> 47
    //   #41	-> 50
    //   #42	-> 88
    //   #43	-> 119
    //   #44	-> 134
    //   #45	-> 146
    //   #46	-> 184
    //   #47	-> 215
    //   #48	-> 230
    //   #50	-> 239
    //   #51	-> 253
    //   #52	-> 288
    //   #53	-> 308
    //   #54	-> 343
    //   #55	-> 369
    //   #56	-> 375
    //   #57	-> 401
    //   #58	-> 416
    //   #60	-> 434
    //   #61	-> 449
    //   #63	-> 465
    //   #64	-> 477
    //   #65	-> 488
    //   #66	-> 501
    //   #67	-> 509
    //   #69	-> 551
    //   #72	-> 587
    //   #73	-> 600
    //   #74	-> 608
    //   #76	-> 650
    //   #79	-> 686
    //   #80	-> 699
    //   #81	-> 707
    //   #83	-> 748
    //   #86	-> 783
    //   #87	-> 790
    //   #88	-> 793
    //   #89	-> 807
    //   #90	-> 818
    //   #91	-> 828
    //   #92	-> 850
    //   #93	-> 881
    //   #94	-> 903
    //   #95	-> 913
    //   #96	-> 923
    //   #97	-> 933
    //   #98	-> 943
    //   #99	-> 950
    //   #100	-> 957
    //   #101	-> 964
    //   #102	-> 978
    //   #103	-> 985
    //   #104	-> 996
    //   #105	-> 1022
    //   #106	-> 1040
    //   #107	-> 1054
    //   #103	-> 1057
    //   #111	-> 1063
    //   #112	-> 1088
    //   #113	-> 1108
    //   #114	-> 1123
    //   #115	-> 1135
    //   #116	-> 1155
    //   #117	-> 1172
    //   #118	-> 1184
    //   #119	-> 1196
    //   #120	-> 1208
    //   #97	-> 1214
    //   #122	-> 1220
    //   #123	-> 1234
    //   #124	-> 1245
    //   #125	-> 1255
    //   #126	-> 1277
    //   #127	-> 1308
    //   #128	-> 1330
    //   #129	-> 1347
    //   #130	-> 1367
    //   #131	-> 1382
    //   #132	-> 1394
    //   #133	-> 1414
    //   #134	-> 1429
    //   #135	-> 1441
    //   #136	-> 1454
    //   #137	-> 1498
    //   #138	-> 1516
    //   #137	-> 1566
    //   #140	-> 1572
    //   #142	-> 1584
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   65	8	35	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   103	8	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   134	9	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   161	8	36	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   199	8	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   230	9	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   268	40	35	_livingEntity9	Lnet/minecraft/world/entity/LivingEntity;
    //   323	46	35	_livingEntity11	Lnet/minecraft/world/entity/LivingEntity;
    //   416	15	36	_player	Lnet/minecraft/world/entity/player/Player;
    //   390	44	35	_plr	Lnet/minecraft/world/entity/player/Player;
    //   449	16	36	_player	Lnet/minecraft/world/entity/player/Player;
    //   501	86	35	_level	Lnet/minecraft/world/level/Level;
    //   600	86	35	_level	Lnet/minecraft/world/level/Level;
    //   699	84	35	_level	Lnet/minecraft/world/level/Level;
    //   988	75	36	index1	I
    //   936	284	35	index0	I
    //   1454	44	35	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1501	71	35	index2	I
    //   0	1585	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1585	1	x	D
    //   0	1585	3	y	D
    //   0	1585	5	z	D
    //   0	1585	7	entity	Lnet/minecraft/world/entity/Entity;
    //   11	1574	8	item_a	Lnet/minecraft/world/item/ItemStack;
    //   14	1571	9	old_skill	D
    //   17	1568	11	distance	D
    //   20	1565	13	x_pos	D
    //   23	1562	15	z_pos	D
    //   26	1559	17	yaw	D
    //   29	1556	19	dis	D
    //   32	1553	21	CNT6	D
    //   35	1550	23	y_power	D
    //   38	1547	25	z_power	D
    //   41	1544	27	x_power	D
    //   44	1541	29	entity_size	D
    //   47	1538	31	pitch	D
    //   50	1535	33	y_pos	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DaitenguFanRightclickedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */