package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class InstantSpiritBodyofDistortedKillingEffectEffectStartedappliedProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, double amplifier) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   9: astore #10
    //   11: dconst_0
    //   12: dstore #11
    //   14: dconst_0
    //   15: dstore #13
    //   17: dload #8
    //   19: dconst_1
    //   20: dadd
    //   21: dstore #13
    //   23: dload #13
    //   25: dconst_0
    //   26: dcmpl
    //   27: ifle -> 209
    //   30: aload #7
    //   32: instanceof net/minecraft/world/entity/LivingEntity
    //   35: ifeq -> 121
    //   38: aload #7
    //   40: checkcast net/minecraft/world/entity/LivingEntity
    //   43: astore #15
    //   45: aload #15
    //   47: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   50: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   53: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   56: ifeq -> 121
    //   59: aload #15
    //   61: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   64: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   67: aload #7
    //   69: instanceof net/minecraft/world/entity/LivingEntity
    //   72: ifeq -> 110
    //   75: aload #7
    //   77: checkcast net/minecraft/world/entity/LivingEntity
    //   80: astore #16
    //   82: aload #16
    //   84: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   87: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   90: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   93: ifeq -> 110
    //   96: aload #16
    //   98: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   101: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   104: invokevirtual m_22115_ : ()D
    //   107: goto -> 111
    //   110: dconst_0
    //   111: dload #13
    //   113: ldc2_w 0.6
    //   116: dmul
    //   117: dadd
    //   118: invokevirtual m_22100_ : (D)V
    //   121: aload #7
    //   123: instanceof net/minecraft/world/entity/LivingEntity
    //   126: ifeq -> 209
    //   129: aload #7
    //   131: checkcast net/minecraft/world/entity/LivingEntity
    //   134: astore #15
    //   136: aload #15
    //   138: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   141: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22278_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   144: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   147: ifeq -> 209
    //   150: aload #15
    //   152: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22278_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   155: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   158: aload #7
    //   160: instanceof net/minecraft/world/entity/LivingEntity
    //   163: ifeq -> 201
    //   166: aload #7
    //   168: checkcast net/minecraft/world/entity/LivingEntity
    //   171: astore #16
    //   173: aload #16
    //   175: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   178: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22278_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   181: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   184: ifeq -> 201
    //   187: aload #16
    //   189: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22278_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   192: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   195: invokevirtual m_22115_ : ()D
    //   198: goto -> 202
    //   201: dconst_0
    //   202: ldc2_w 2.0
    //   205: dadd
    //   206: invokevirtual m_22100_ : (D)V
    //   209: aload #7
    //   211: instanceof net/minecraft/world/entity/player/Player
    //   214: ifeq -> 251
    //   217: iconst_1
    //   218: istore #15
    //   220: aload #7
    //   222: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   225: aconst_null
    //   226: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   229: iload #15
    //   231: aload #7
    //   233: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   238: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   241: aload_0
    //   242: dload_1
    //   243: dload_3
    //   244: dload #5
    //   246: aload #7
    //   248: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   251: aload #7
    //   253: instanceof net/minecraft/world/entity/player/Player
    //   256: ifeq -> 898
    //   259: aload #7
    //   261: instanceof net/minecraft/world/entity/LivingEntity
    //   264: ifeq -> 285
    //   267: aload #7
    //   269: checkcast net/minecraft/world/entity/LivingEntity
    //   272: astore #15
    //   274: aload #15
    //   276: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   279: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   282: goto -> 288
    //   285: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   288: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   291: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   294: invokevirtual get : ()Ljava/lang/Object;
    //   297: if_acmpeq -> 471
    //   300: aload #7
    //   302: instanceof net/minecraft/world/entity/player/Player
    //   305: ifeq -> 365
    //   308: aload #7
    //   310: checkcast net/minecraft/world/entity/player/Player
    //   313: astore #16
    //   315: aload #7
    //   317: instanceof net/minecraft/world/entity/LivingEntity
    //   320: ifeq -> 341
    //   323: aload #7
    //   325: checkcast net/minecraft/world/entity/LivingEntity
    //   328: astore #18
    //   330: aload #18
    //   332: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   335: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   338: goto -> 344
    //   341: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   344: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   347: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   350: astore #17
    //   352: aload #17
    //   354: iconst_1
    //   355: invokevirtual m_41764_ : (I)V
    //   358: aload #16
    //   360: aload #17
    //   362: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   365: aload #7
    //   367: astore #16
    //   369: aload #16
    //   371: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   374: invokevirtual m_5776_ : ()Z
    //   377: ifne -> 471
    //   380: aload #16
    //   382: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   385: ifnull -> 471
    //   388: aload #16
    //   390: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   393: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   396: new net/minecraft/commands/CommandSourceStack
    //   399: dup
    //   400: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   403: aload #16
    //   405: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   408: aload #16
    //   410: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   413: aload #16
    //   415: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   418: instanceof net/minecraft/server/level/ServerLevel
    //   421: ifeq -> 435
    //   424: aload #16
    //   426: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   429: checkcast net/minecraft/server/level/ServerLevel
    //   432: goto -> 436
    //   435: aconst_null
    //   436: iconst_4
    //   437: aload #16
    //   439: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   442: invokeinterface getString : ()Ljava/lang/String;
    //   447: aload #16
    //   449: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   452: aload #16
    //   454: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   457: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   460: aload #16
    //   462: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   465: ldc 'item replace entity @s armor.head with jujutsucraft:armor_instant_spirit_bodyof_distorted_killing_helmet'
    //   467: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   470: pop
    //   471: aload #7
    //   473: instanceof net/minecraft/world/entity/LivingEntity
    //   476: ifeq -> 497
    //   479: aload #7
    //   481: checkcast net/minecraft/world/entity/LivingEntity
    //   484: astore #15
    //   486: aload #15
    //   488: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
    //   491: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   494: goto -> 500
    //   497: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   500: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   503: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
    //   506: invokevirtual get : ()Ljava/lang/Object;
    //   509: if_acmpeq -> 683
    //   512: aload #7
    //   514: instanceof net/minecraft/world/entity/player/Player
    //   517: ifeq -> 577
    //   520: aload #7
    //   522: checkcast net/minecraft/world/entity/player/Player
    //   525: astore #16
    //   527: aload #7
    //   529: instanceof net/minecraft/world/entity/LivingEntity
    //   532: ifeq -> 553
    //   535: aload #7
    //   537: checkcast net/minecraft/world/entity/LivingEntity
    //   540: astore #18
    //   542: aload #18
    //   544: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
    //   547: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   550: goto -> 556
    //   553: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   556: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   559: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   562: astore #17
    //   564: aload #17
    //   566: iconst_1
    //   567: invokevirtual m_41764_ : (I)V
    //   570: aload #16
    //   572: aload #17
    //   574: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   577: aload #7
    //   579: astore #16
    //   581: aload #16
    //   583: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   586: invokevirtual m_5776_ : ()Z
    //   589: ifne -> 683
    //   592: aload #16
    //   594: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   597: ifnull -> 683
    //   600: aload #16
    //   602: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   605: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   608: new net/minecraft/commands/CommandSourceStack
    //   611: dup
    //   612: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   615: aload #16
    //   617: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   620: aload #16
    //   622: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   625: aload #16
    //   627: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   630: instanceof net/minecraft/server/level/ServerLevel
    //   633: ifeq -> 647
    //   636: aload #16
    //   638: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   641: checkcast net/minecraft/server/level/ServerLevel
    //   644: goto -> 648
    //   647: aconst_null
    //   648: iconst_4
    //   649: aload #16
    //   651: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   654: invokeinterface getString : ()Ljava/lang/String;
    //   659: aload #16
    //   661: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   664: aload #16
    //   666: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   669: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   672: aload #16
    //   674: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   677: ldc 'item replace entity @s armor.chest with jujutsucraft:armor_instant_spirit_bodyof_distorted_killing_chestplate'
    //   679: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   682: pop
    //   683: aload #7
    //   685: instanceof net/minecraft/world/entity/LivingEntity
    //   688: ifeq -> 709
    //   691: aload #7
    //   693: checkcast net/minecraft/world/entity/LivingEntity
    //   696: astore #15
    //   698: aload #15
    //   700: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
    //   703: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   706: goto -> 712
    //   709: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   712: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   715: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_LEGGINGS : Lnet/minecraftforge/registries/RegistryObject;
    //   718: invokevirtual get : ()Ljava/lang/Object;
    //   721: if_acmpeq -> 1216
    //   724: aload #7
    //   726: instanceof net/minecraft/world/entity/player/Player
    //   729: ifeq -> 789
    //   732: aload #7
    //   734: checkcast net/minecraft/world/entity/player/Player
    //   737: astore #16
    //   739: aload #7
    //   741: instanceof net/minecraft/world/entity/LivingEntity
    //   744: ifeq -> 765
    //   747: aload #7
    //   749: checkcast net/minecraft/world/entity/LivingEntity
    //   752: astore #18
    //   754: aload #18
    //   756: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
    //   759: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   762: goto -> 768
    //   765: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   768: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   771: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   774: astore #17
    //   776: aload #17
    //   778: iconst_1
    //   779: invokevirtual m_41764_ : (I)V
    //   782: aload #16
    //   784: aload #17
    //   786: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   789: aload #7
    //   791: astore #16
    //   793: aload #16
    //   795: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   798: invokevirtual m_5776_ : ()Z
    //   801: ifne -> 895
    //   804: aload #16
    //   806: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   809: ifnull -> 895
    //   812: aload #16
    //   814: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   817: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   820: new net/minecraft/commands/CommandSourceStack
    //   823: dup
    //   824: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   827: aload #16
    //   829: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   832: aload #16
    //   834: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   837: aload #16
    //   839: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   842: instanceof net/minecraft/server/level/ServerLevel
    //   845: ifeq -> 859
    //   848: aload #16
    //   850: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   853: checkcast net/minecraft/server/level/ServerLevel
    //   856: goto -> 860
    //   859: aconst_null
    //   860: iconst_4
    //   861: aload #16
    //   863: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   866: invokeinterface getString : ()Ljava/lang/String;
    //   871: aload #16
    //   873: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   876: aload #16
    //   878: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   881: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   884: aload #16
    //   886: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   889: ldc 'item replace entity @s armor.legs with jujutsucraft:armor_instant_spirit_bodyof_distorted_killing_leggings'
    //   891: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   894: pop
    //   895: goto -> 1216
    //   898: aload #7
    //   900: astore #15
    //   902: aload #15
    //   904: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   907: invokevirtual m_5776_ : ()Z
    //   910: ifne -> 1004
    //   913: aload #15
    //   915: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   918: ifnull -> 1004
    //   921: aload #15
    //   923: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   926: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   929: new net/minecraft/commands/CommandSourceStack
    //   932: dup
    //   933: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   936: aload #15
    //   938: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   941: aload #15
    //   943: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   946: aload #15
    //   948: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   951: instanceof net/minecraft/server/level/ServerLevel
    //   954: ifeq -> 968
    //   957: aload #15
    //   959: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   962: checkcast net/minecraft/server/level/ServerLevel
    //   965: goto -> 969
    //   968: aconst_null
    //   969: iconst_4
    //   970: aload #15
    //   972: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   975: invokeinterface getString : ()Ljava/lang/String;
    //   980: aload #15
    //   982: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   985: aload #15
    //   987: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   990: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   993: aload #15
    //   995: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   998: ldc 'item replace entity @s armor.head with jujutsucraft:armor_instant_spirit_bodyof_distorted_killing_helmet'
    //   1000: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1003: pop
    //   1004: aload #7
    //   1006: astore #15
    //   1008: aload #15
    //   1010: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1013: invokevirtual m_5776_ : ()Z
    //   1016: ifne -> 1110
    //   1019: aload #15
    //   1021: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1024: ifnull -> 1110
    //   1027: aload #15
    //   1029: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1032: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1035: new net/minecraft/commands/CommandSourceStack
    //   1038: dup
    //   1039: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1042: aload #15
    //   1044: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1047: aload #15
    //   1049: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1052: aload #15
    //   1054: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1057: instanceof net/minecraft/server/level/ServerLevel
    //   1060: ifeq -> 1074
    //   1063: aload #15
    //   1065: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1068: checkcast net/minecraft/server/level/ServerLevel
    //   1071: goto -> 1075
    //   1074: aconst_null
    //   1075: iconst_4
    //   1076: aload #15
    //   1078: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1081: invokeinterface getString : ()Ljava/lang/String;
    //   1086: aload #15
    //   1088: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1091: aload #15
    //   1093: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1096: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1099: aload #15
    //   1101: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1104: ldc 'item replace entity @s armor.head with jujutsucraft:armor_instant_spirit_bodyof_distorted_killing_chestplate'
    //   1106: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1109: pop
    //   1110: aload #7
    //   1112: astore #15
    //   1114: aload #15
    //   1116: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1119: invokevirtual m_5776_ : ()Z
    //   1122: ifne -> 1216
    //   1125: aload #15
    //   1127: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1130: ifnull -> 1216
    //   1133: aload #15
    //   1135: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1138: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1141: new net/minecraft/commands/CommandSourceStack
    //   1144: dup
    //   1145: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1148: aload #15
    //   1150: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1153: aload #15
    //   1155: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1158: aload #15
    //   1160: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1163: instanceof net/minecraft/server/level/ServerLevel
    //   1166: ifeq -> 1180
    //   1169: aload #15
    //   1171: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1174: checkcast net/minecraft/server/level/ServerLevel
    //   1177: goto -> 1181
    //   1180: aconst_null
    //   1181: iconst_4
    //   1182: aload #15
    //   1184: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1187: invokeinterface getString : ()Ljava/lang/String;
    //   1192: aload #15
    //   1194: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1197: aload #15
    //   1199: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1202: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1205: aload #15
    //   1207: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1210: ldc 'item replace entity @s armor.head with jujutsucraft:armor_instant_spirit_bodyof_distorted_killing_leggings'
    //   1212: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1215: pop
    //   1216: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #21	-> 0
    //   #22	-> 5
    //   #23	-> 6
    //   #24	-> 11
    //   #25	-> 14
    //   #26	-> 17
    //   #27	-> 23
    //   #28	-> 30
    //   #29	-> 59
    //   #30	-> 67
    //   #29	-> 118
    //   #31	-> 121
    //   #32	-> 150
    //   #33	-> 158
    //   #32	-> 206
    //   #35	-> 209
    //   #37	-> 217
    //   #38	-> 220
    //   #43	-> 241
    //   #45	-> 251
    //   #46	-> 259
    //   #47	-> 300
    //   #48	-> 315
    //   #49	-> 352
    //   #50	-> 358
    //   #53	-> 365
    //   #54	-> 369
    //   #55	-> 388
    //   #56	-> 439
    //   #55	-> 467
    //   #60	-> 471
    //   #61	-> 512
    //   #62	-> 527
    //   #63	-> 564
    //   #64	-> 570
    //   #67	-> 577
    //   #68	-> 581
    //   #69	-> 600
    //   #70	-> 651
    //   #69	-> 679
    //   #74	-> 683
    //   #75	-> 724
    //   #76	-> 739
    //   #77	-> 776
    //   #78	-> 782
    //   #81	-> 789
    //   #82	-> 793
    //   #83	-> 812
    //   #84	-> 863
    //   #83	-> 891
    //   #86	-> 895
    //   #90	-> 898
    //   #91	-> 902
    //   #92	-> 921
    //   #93	-> 972
    //   #92	-> 1000
    //   #97	-> 1004
    //   #98	-> 1008
    //   #99	-> 1027
    //   #100	-> 1078
    //   #99	-> 1106
    //   #104	-> 1110
    //   #105	-> 1114
    //   #106	-> 1133
    //   #107	-> 1184
    //   #106	-> 1212
    //   #111	-> 1216
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   82	28	16	_livingEntity0	Lnet/minecraft/world/entity/LivingEntity;
    //   45	76	15	_livingEntity1	Lnet/minecraft/world/entity/LivingEntity;
    //   173	28	16	_livingEntity2	Lnet/minecraft/world/entity/LivingEntity;
    //   136	73	15	_livingEntity3	Lnet/minecraft/world/entity/LivingEntity;
    //   220	21	15	_setval	Z
    //   274	11	15	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   330	11	18	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   352	13	17	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   315	50	16	_player	Lnet/minecraft/world/entity/player/Player;
    //   369	102	16	_ent	Lnet/minecraft/world/entity/Entity;
    //   486	11	15	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   542	11	18	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   564	13	17	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   527	50	16	_player	Lnet/minecraft/world/entity/player/Player;
    //   581	102	16	_ent	Lnet/minecraft/world/entity/Entity;
    //   698	11	15	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   754	11	18	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   776	13	17	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   739	50	16	_player	Lnet/minecraft/world/entity/player/Player;
    //   793	102	16	_ent	Lnet/minecraft/world/entity/Entity;
    //   902	102	15	_ent	Lnet/minecraft/world/entity/Entity;
    //   1008	102	15	_ent	Lnet/minecraft/world/entity/Entity;
    //   1114	102	15	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	1217	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1217	1	x	D
    //   0	1217	3	y	D
    //   0	1217	5	z	D
    //   0	1217	7	entity	Lnet/minecraft/world/entity/Entity;
    //   0	1217	8	amplifier	D
    //   11	1206	10	item_a	Lnet/minecraft/world/item/ItemStack;
    //   14	1203	11	tick	D
    //   17	1200	13	num_level	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\InstantSpiritBodyofDistortedKillingEffectEffectStartedappliedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */