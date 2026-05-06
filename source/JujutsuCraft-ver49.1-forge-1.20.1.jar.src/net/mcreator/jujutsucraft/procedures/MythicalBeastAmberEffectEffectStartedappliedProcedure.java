package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class MythicalBeastAmberEffectEffectStartedappliedProcedure {
  public static void execute(Entity entity, double amplifier) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_3
    //   7: dconst_0
    //   8: dstore #5
    //   10: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   13: astore #7
    //   15: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   18: astore #8
    //   20: aload_0
    //   21: instanceof net/minecraft/world/entity/player/Player
    //   24: ifeq -> 551
    //   27: new net/minecraft/world/item/ItemStack
    //   30: dup
    //   31: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MYTHICAL_BEAST_AMBER_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   34: invokevirtual get : ()Ljava/lang/Object;
    //   37: checkcast net/minecraft/world/level/ItemLike
    //   40: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   43: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   46: astore #7
    //   48: aload #7
    //   50: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   53: ldc 'effect_item'
    //   55: iconst_1
    //   56: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   59: aload #7
    //   61: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   64: ldc 'hand'
    //   66: iconst_1
    //   67: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   70: aload_0
    //   71: instanceof net/minecraft/world/entity/LivingEntity
    //   74: ifeq -> 91
    //   77: aload_0
    //   78: checkcast net/minecraft/world/entity/LivingEntity
    //   81: astore #9
    //   83: aload #9
    //   85: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   88: goto -> 94
    //   91: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   94: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   97: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   100: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   103: if_acmpne -> 171
    //   106: aload_0
    //   107: instanceof net/minecraft/world/entity/LivingEntity
    //   110: ifeq -> 168
    //   113: aload_0
    //   114: checkcast net/minecraft/world/entity/LivingEntity
    //   117: astore #10
    //   119: aload #7
    //   121: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   124: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   127: astore #11
    //   129: aload #11
    //   131: iconst_1
    //   132: invokevirtual m_41764_ : (I)V
    //   135: aload #10
    //   137: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   140: aload #11
    //   142: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   145: aload #10
    //   147: instanceof net/minecraft/world/entity/player/Player
    //   150: ifeq -> 168
    //   153: aload #10
    //   155: checkcast net/minecraft/world/entity/player/Player
    //   158: astore #12
    //   160: aload #12
    //   162: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   165: invokevirtual m_6596_ : ()V
    //   168: goto -> 207
    //   171: aload_0
    //   172: instanceof net/minecraft/world/entity/player/Player
    //   175: ifeq -> 207
    //   178: aload_0
    //   179: checkcast net/minecraft/world/entity/player/Player
    //   182: astore #10
    //   184: aload #7
    //   186: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   189: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   192: astore #11
    //   194: aload #11
    //   196: iconst_1
    //   197: invokevirtual m_41764_ : (I)V
    //   200: aload #10
    //   202: aload #11
    //   204: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   207: aload_0
    //   208: instanceof net/minecraft/world/entity/LivingEntity
    //   211: ifeq -> 228
    //   214: aload_0
    //   215: checkcast net/minecraft/world/entity/LivingEntity
    //   218: astore #9
    //   220: aload #9
    //   222: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   225: goto -> 231
    //   228: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   231: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   234: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   237: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   240: if_acmpne -> 308
    //   243: aload_0
    //   244: instanceof net/minecraft/world/entity/LivingEntity
    //   247: ifeq -> 305
    //   250: aload_0
    //   251: checkcast net/minecraft/world/entity/LivingEntity
    //   254: astore #10
    //   256: aload #7
    //   258: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   261: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   264: astore #11
    //   266: aload #11
    //   268: iconst_1
    //   269: invokevirtual m_41764_ : (I)V
    //   272: aload #10
    //   274: getstatic net/minecraft/world/InteractionHand.OFF_HAND : Lnet/minecraft/world/InteractionHand;
    //   277: aload #11
    //   279: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   282: aload #10
    //   284: instanceof net/minecraft/world/entity/player/Player
    //   287: ifeq -> 305
    //   290: aload #10
    //   292: checkcast net/minecraft/world/entity/player/Player
    //   295: astore #12
    //   297: aload #12
    //   299: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   302: invokevirtual m_6596_ : ()V
    //   305: goto -> 344
    //   308: aload_0
    //   309: instanceof net/minecraft/world/entity/player/Player
    //   312: ifeq -> 344
    //   315: aload_0
    //   316: checkcast net/minecraft/world/entity/player/Player
    //   319: astore #10
    //   321: aload #7
    //   323: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   326: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   329: astore #11
    //   331: aload #11
    //   333: iconst_1
    //   334: invokevirtual m_41764_ : (I)V
    //   337: aload #10
    //   339: aload #11
    //   341: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   344: new net/minecraft/world/item/ItemStack
    //   347: dup
    //   348: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MYTHICAL_BEAST_AMBER_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   351: invokevirtual get : ()Ljava/lang/Object;
    //   354: checkcast net/minecraft/world/level/ItemLike
    //   357: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   360: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   363: astore #8
    //   365: aload #8
    //   367: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   370: ldc 'effect_item'
    //   372: iconst_1
    //   373: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   376: aload_0
    //   377: instanceof net/minecraft/world/entity/LivingEntity
    //   380: ifeq -> 400
    //   383: aload_0
    //   384: checkcast net/minecraft/world/entity/LivingEntity
    //   387: astore #9
    //   389: aload #9
    //   391: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   394: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   397: goto -> 403
    //   400: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   403: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   406: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MYTHICAL_BEAST_AMBER_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   409: invokevirtual get : ()Ljava/lang/Object;
    //   412: if_acmpeq -> 551
    //   415: aload_0
    //   416: instanceof net/minecraft/world/entity/player/Player
    //   419: ifeq -> 476
    //   422: aload_0
    //   423: checkcast net/minecraft/world/entity/player/Player
    //   426: astore #10
    //   428: aload_0
    //   429: instanceof net/minecraft/world/entity/LivingEntity
    //   432: ifeq -> 452
    //   435: aload_0
    //   436: checkcast net/minecraft/world/entity/LivingEntity
    //   439: astore #12
    //   441: aload #12
    //   443: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   446: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   449: goto -> 455
    //   452: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   455: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   458: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   461: astore #11
    //   463: aload #11
    //   465: iconst_1
    //   466: invokevirtual m_41764_ : (I)V
    //   469: aload #10
    //   471: aload #11
    //   473: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   476: aload_0
    //   477: astore #10
    //   479: aload #10
    //   481: instanceof net/minecraft/world/entity/player/Player
    //   484: ifeq -> 523
    //   487: aload #10
    //   489: checkcast net/minecraft/world/entity/player/Player
    //   492: astore #11
    //   494: aload #11
    //   496: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   499: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   502: iconst_3
    //   503: aload #8
    //   505: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   508: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   511: pop
    //   512: aload #11
    //   514: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   517: invokevirtual m_6596_ : ()V
    //   520: goto -> 551
    //   523: aload #10
    //   525: instanceof net/minecraft/world/entity/LivingEntity
    //   528: ifeq -> 551
    //   531: aload #10
    //   533: checkcast net/minecraft/world/entity/LivingEntity
    //   536: astore #12
    //   538: aload #12
    //   540: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   543: aload #8
    //   545: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   548: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   551: dload_1
    //   552: dconst_1
    //   553: dadd
    //   554: dstore #5
    //   556: dload #5
    //   558: dconst_0
    //   559: dcmpl
    //   560: ifle -> 648
    //   563: aload_0
    //   564: instanceof net/minecraft/world/entity/LivingEntity
    //   567: ifeq -> 648
    //   570: aload_0
    //   571: checkcast net/minecraft/world/entity/LivingEntity
    //   574: astore #9
    //   576: aload #9
    //   578: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   581: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   584: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   587: ifeq -> 648
    //   590: aload #9
    //   592: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   595: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   598: aload_0
    //   599: instanceof net/minecraft/world/entity/LivingEntity
    //   602: ifeq -> 639
    //   605: aload_0
    //   606: checkcast net/minecraft/world/entity/LivingEntity
    //   609: astore #10
    //   611: aload #10
    //   613: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   616: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   619: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   622: ifeq -> 639
    //   625: aload #10
    //   627: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   630: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   633: invokevirtual m_22115_ : ()D
    //   636: goto -> 640
    //   639: dconst_0
    //   640: dload #5
    //   642: dconst_1
    //   643: dmul
    //   644: dadd
    //   645: invokevirtual m_22100_ : (D)V
    //   648: aload_0
    //   649: instanceof net/mcreator/jujutsucraft/entity/KashimoHajimeEntity
    //   652: ifeq -> 668
    //   655: aload_0
    //   656: checkcast net/mcreator/jujutsucraft/entity/KashimoHajimeEntity
    //   659: astore #9
    //   661: aload #9
    //   663: ldc 'kashimo_hajime_cursedtechnique'
    //   665: invokevirtual setTexture : (Ljava/lang/String;)V
    //   668: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #18	-> 0
    //   #19	-> 4
    //   #20	-> 5
    //   #21	-> 7
    //   #22	-> 10
    //   #23	-> 15
    //   #24	-> 20
    //   #25	-> 27
    //   #26	-> 48
    //   #27	-> 59
    //   #28	-> 70
    //   #29	-> 106
    //   #30	-> 119
    //   #31	-> 129
    //   #32	-> 135
    //   #33	-> 145
    //   #34	-> 160
    //   #35	-> 168
    //   #37	-> 171
    //   #38	-> 184
    //   #39	-> 194
    //   #40	-> 200
    //   #43	-> 207
    //   #44	-> 243
    //   #45	-> 256
    //   #46	-> 266
    //   #47	-> 272
    //   #48	-> 282
    //   #49	-> 297
    //   #50	-> 305
    //   #52	-> 308
    //   #53	-> 321
    //   #54	-> 331
    //   #55	-> 337
    //   #58	-> 344
    //   #59	-> 365
    //   #60	-> 376
    //   #61	-> 415
    //   #62	-> 428
    //   #63	-> 463
    //   #64	-> 469
    //   #67	-> 476
    //   #68	-> 479
    //   #69	-> 494
    //   #70	-> 512
    //   #71	-> 523
    //   #72	-> 538
    //   #77	-> 551
    //   #78	-> 556
    //   #79	-> 563
    //   #80	-> 590
    //   #81	-> 598
    //   #80	-> 645
    //   #83	-> 648
    //   #84	-> 661
    //   #85	-> 668
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   83	8	9	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   160	8	12	_player	Lnet/minecraft/world/entity/player/Player;
    //   129	39	11	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   119	49	10	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   194	13	11	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   184	23	10	_player	Lnet/minecraft/world/entity/player/Player;
    //   220	8	9	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   297	8	12	_player	Lnet/minecraft/world/entity/player/Player;
    //   266	39	11	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   256	49	10	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   331	13	11	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   321	23	10	_player	Lnet/minecraft/world/entity/player/Player;
    //   389	11	9	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   441	11	12	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   463	13	11	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   428	48	10	_player	Lnet/minecraft/world/entity/player/Player;
    //   494	29	11	_player	Lnet/minecraft/world/entity/player/Player;
    //   538	13	12	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   479	72	10	_entity	Lnet/minecraft/world/entity/Entity;
    //   611	28	10	_livingEntity25	Lnet/minecraft/world/entity/LivingEntity;
    //   576	72	9	_livingEntity26	Lnet/minecraft/world/entity/LivingEntity;
    //   661	7	9	animatable	Lnet/mcreator/jujutsucraft/entity/KashimoHajimeEntity;
    //   0	669	0	entity	Lnet/minecraft/world/entity/Entity;
    //   0	669	1	amplifier	D
    //   7	662	3	tick	D
    //   10	659	5	num_level	D
    //   15	654	7	item_a	Lnet/minecraft/world/item/ItemStack;
    //   20	649	8	item_b	Lnet/minecraft/world/item/ItemStack;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\MythicalBeastAmberEffectEffectStartedappliedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */