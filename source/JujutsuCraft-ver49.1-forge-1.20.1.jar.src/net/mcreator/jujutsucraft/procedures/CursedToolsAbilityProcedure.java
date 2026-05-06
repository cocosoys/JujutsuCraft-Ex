package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class CursedToolsAbilityProcedure {
  public static void execute(Entity entity, Entity entityiterator) {
    // Byte code:
    //   0: aload_0
    //   1: ifnull -> 8
    //   4: aload_1
    //   5: ifnonnull -> 9
    //   8: return
    //   9: dconst_0
    //   10: dstore_2
    //   11: iconst_0
    //   12: istore #4
    //   14: iconst_0
    //   15: istore #5
    //   17: ldc ''
    //   19: astore #6
    //   21: aconst_null
    //   22: astore #7
    //   24: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   27: astore #8
    //   29: aload_1
    //   30: astore #7
    //   32: aload #7
    //   34: instanceof net/minecraft/world/entity/LivingEntity
    //   37: ifeq -> 1015
    //   40: aconst_null
    //   41: astore #9
    //   43: aload_0
    //   44: instanceof net/minecraft/world/entity/player/Player
    //   47: ifeq -> 67
    //   50: aload_0
    //   51: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   54: aconst_null
    //   55: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   58: aconst_null
    //   59: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   62: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   65: astore #9
    //   67: aload_0
    //   68: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   71: ldc 'attack'
    //   73: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   76: ifeq -> 429
    //   79: aload_0
    //   80: instanceof net/minecraft/world/entity/LivingEntity
    //   83: ifeq -> 100
    //   86: aload_0
    //   87: checkcast net/minecraft/world/entity/LivingEntity
    //   90: astore #10
    //   92: aload #10
    //   94: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   97: goto -> 103
    //   100: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   103: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   106: astore #8
    //   108: aload_0
    //   109: instanceof net/minecraft/world/entity/player/Player
    //   112: ifeq -> 137
    //   115: aload_0
    //   116: checkcast net/minecraft/world/entity/player/Player
    //   119: astore #10
    //   121: aload #10
    //   123: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   126: aload #8
    //   128: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   131: invokevirtual m_41519_ : (Lnet/minecraft/world/item/Item;)Z
    //   134: ifne -> 429
    //   137: aload #8
    //   139: new net/minecraft/resources/ResourceLocation
    //   142: dup
    //   143: ldc 'forge:cursed_tool'
    //   145: invokespecial <init> : (Ljava/lang/String;)V
    //   148: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   151: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   154: ifeq -> 429
    //   157: aload #8
    //   159: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   162: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INVERTED_SPEAR_OF_HEAVEN : Lnet/minecraftforge/registries/RegistryObject;
    //   165: invokevirtual get : ()Ljava/lang/Object;
    //   168: if_acmpeq -> 185
    //   171: aload #8
    //   173: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   176: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.BLACK_ROPE : Lnet/minecraftforge/registries/RegistryObject;
    //   179: invokevirtual get : ()Ljava/lang/Object;
    //   182: if_acmpne -> 429
    //   185: aload #7
    //   187: instanceof net/minecraft/world/entity/LivingEntity
    //   190: ifeq -> 235
    //   193: aload #7
    //   195: checkcast net/minecraft/world/entity/LivingEntity
    //   198: astore #11
    //   200: aload #11
    //   202: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   205: invokevirtual m_5776_ : ()Z
    //   208: ifne -> 235
    //   211: aload #11
    //   213: new net/minecraft/world/effect/MobEffectInstance
    //   216: dup
    //   217: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CANCEL_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   220: invokevirtual get : ()Ljava/lang/Object;
    //   223: checkcast net/minecraft/world/effect/MobEffect
    //   226: iconst_1
    //   227: iconst_0
    //   228: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;II)V
    //   231: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   234: pop
    //   235: aload #7
    //   237: instanceof net/minecraft/world/entity/LivingEntity
    //   240: ifeq -> 286
    //   243: aload #7
    //   245: checkcast net/minecraft/world/entity/LivingEntity
    //   248: astore #11
    //   250: aload #11
    //   252: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   255: invokevirtual m_5776_ : ()Z
    //   258: ifne -> 286
    //   261: aload #11
    //   263: new net/minecraft/world/effect/MobEffectInstance
    //   266: dup
    //   267: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   270: invokevirtual get : ()Ljava/lang/Object;
    //   273: checkcast net/minecraft/world/effect/MobEffect
    //   276: bipush #10
    //   278: iconst_0
    //   279: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;II)V
    //   282: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   285: pop
    //   286: aload #7
    //   288: instanceof net/minecraft/world/entity/LivingEntity
    //   291: ifeq -> 316
    //   294: aload #7
    //   296: checkcast net/minecraft/world/entity/LivingEntity
    //   299: astore #11
    //   301: aload #11
    //   303: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   306: invokevirtual get : ()Ljava/lang/Object;
    //   309: checkcast net/minecraft/world/effect/MobEffect
    //   312: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   315: pop
    //   316: aload #7
    //   318: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   321: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   324: new net/minecraft/resources/ResourceLocation
    //   327: dup
    //   328: ldc 'forge:ranged_ammo'
    //   330: invokespecial <init> : (Ljava/lang/String;)V
    //   333: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   336: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   339: ifeq -> 429
    //   342: aload #7
    //   344: instanceof net/minecraft/world/entity/LivingEntity
    //   347: ifeq -> 429
    //   350: aload #7
    //   352: checkcast net/minecraft/world/entity/LivingEntity
    //   355: astore #11
    //   357: aload #11
    //   359: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   362: invokevirtual m_5776_ : ()Z
    //   365: ifne -> 429
    //   368: aload #11
    //   370: new net/minecraft/world/effect/MobEffectInstance
    //   373: dup
    //   374: getstatic net/minecraft/world/effect/MobEffects.f_19613_ : Lnet/minecraft/world/effect/MobEffect;
    //   377: bipush #10
    //   379: aload #7
    //   381: instanceof net/minecraft/world/entity/LivingEntity
    //   384: ifeq -> 419
    //   387: aload #7
    //   389: checkcast net/minecraft/world/entity/LivingEntity
    //   392: astore #12
    //   394: aload #12
    //   396: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   399: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   402: ifeq -> 419
    //   405: aload #12
    //   407: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   410: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   413: invokevirtual m_19564_ : ()I
    //   416: goto -> 420
    //   419: iconst_0
    //   420: iconst_0
    //   421: iconst_0
    //   422: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   425: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   428: pop
    //   429: aload_0
    //   430: instanceof net/minecraft/world/entity/LivingEntity
    //   433: ifeq -> 453
    //   436: aload_0
    //   437: checkcast net/minecraft/world/entity/LivingEntity
    //   440: astore #10
    //   442: aload #10
    //   444: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   447: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   450: goto -> 456
    //   453: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   456: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   459: astore #8
    //   461: aload_0
    //   462: instanceof net/minecraft/world/entity/player/Player
    //   465: ifeq -> 497
    //   468: aload_0
    //   469: instanceof net/minecraft/world/entity/player/Player
    //   472: ifeq -> 497
    //   475: aload_0
    //   476: checkcast net/minecraft/world/entity/player/Player
    //   479: astore #10
    //   481: aload #10
    //   483: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   486: aload #8
    //   488: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   491: invokevirtual m_41519_ : (Lnet/minecraft/world/item/Item;)Z
    //   494: ifne -> 1015
    //   497: aload #8
    //   499: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   502: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   505: invokevirtual get : ()Ljava/lang/Object;
    //   508: if_acmpeq -> 525
    //   511: aload #8
    //   513: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   516: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_BODY_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   519: invokevirtual get : ()Ljava/lang/Object;
    //   522: if_acmpne -> 1015
    //   525: aload_0
    //   526: instanceof net/minecraft/world/entity/player/Player
    //   529: ifeq -> 564
    //   532: aload #9
    //   534: getfield PlayerCurseTechnique : D
    //   537: ldc2_w 16.0
    //   540: dcmpl
    //   541: ifeq -> 556
    //   544: aload #9
    //   546: getfield PlayerCurseTechnique2 : D
    //   549: ldc2_w 16.0
    //   552: dcmpl
    //   553: ifne -> 560
    //   556: iconst_1
    //   557: goto -> 583
    //   560: iconst_0
    //   561: goto -> 583
    //   564: aload_0
    //   565: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
    //   568: ifne -> 578
    //   571: aload_0
    //   572: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade010Entity
    //   575: ifeq -> 582
    //   578: iconst_1
    //   579: goto -> 583
    //   582: iconst_0
    //   583: istore #5
    //   585: dconst_0
    //   586: dstore_2
    //   587: ldc ''
    //   589: astore #6
    //   591: dload_2
    //   592: dconst_0
    //   593: dcmpl
    //   594: ifne -> 771
    //   597: aload #7
    //   599: instanceof net/minecraft/world/entity/LivingEntity
    //   602: ifeq -> 771
    //   605: aload #7
    //   607: checkcast net/minecraft/world/entity/LivingEntity
    //   610: astore #11
    //   612: aload #11
    //   614: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   617: invokevirtual get : ()Ljava/lang/Object;
    //   620: checkcast net/minecraft/world/effect/MobEffect
    //   623: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   626: ifeq -> 771
    //   629: aload_0
    //   630: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   633: ldc 'attack'
    //   635: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   638: ifeq -> 771
    //   641: ldc 'skill205'
    //   643: astore #6
    //   645: aload #8
    //   647: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   650: aload #6
    //   652: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   655: dconst_0
    //   656: dcmpl
    //   657: ifne -> 665
    //   660: dconst_1
    //   661: dstore_2
    //   662: goto -> 771
    //   665: aload #8
    //   667: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   670: aload #6
    //   672: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   675: ldc2_w 100.0
    //   678: dcmpl
    //   679: iflt -> 771
    //   682: iload #5
    //   684: ifeq -> 771
    //   687: ldc ''
    //   689: astore #6
    //   691: aload #7
    //   693: instanceof net/minecraft/world/entity/LivingEntity
    //   696: ifeq -> 741
    //   699: aload #7
    //   701: checkcast net/minecraft/world/entity/LivingEntity
    //   704: astore #12
    //   706: aload #12
    //   708: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   711: invokevirtual m_5776_ : ()Z
    //   714: ifne -> 741
    //   717: aload #12
    //   719: new net/minecraft/world/effect/MobEffectInstance
    //   722: dup
    //   723: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   726: invokevirtual get : ()Ljava/lang/Object;
    //   729: checkcast net/minecraft/world/effect/MobEffect
    //   732: iconst_1
    //   733: iconst_1
    //   734: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;II)V
    //   737: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   740: pop
    //   741: aload #7
    //   743: instanceof net/minecraft/world/entity/LivingEntity
    //   746: ifeq -> 771
    //   749: aload #7
    //   751: checkcast net/minecraft/world/entity/LivingEntity
    //   754: astore #12
    //   756: aload #12
    //   758: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   761: invokevirtual get : ()Ljava/lang/Object;
    //   764: checkcast net/minecraft/world/effect/MobEffect
    //   767: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   770: pop
    //   771: dload_2
    //   772: dconst_0
    //   773: dcmpl
    //   774: ifne -> 813
    //   777: aload #6
    //   779: ldc ''
    //   781: invokevirtual equals : (Ljava/lang/Object;)Z
    //   784: ifeq -> 813
    //   787: iload #5
    //   789: ifeq -> 813
    //   792: ldc 'toLiving'
    //   794: astore #6
    //   796: aload #8
    //   798: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   801: aload #6
    //   803: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   806: dconst_0
    //   807: dcmpl
    //   808: ifne -> 813
    //   811: dconst_1
    //   812: dstore_2
    //   813: dload_2
    //   814: dconst_0
    //   815: dcmpl
    //   816: ifle -> 1015
    //   819: iconst_0
    //   820: istore #11
    //   822: iload #11
    //   824: sipush #800
    //   827: if_icmpge -> 973
    //   830: aload #8
    //   832: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   835: dload_2
    //   836: invokestatic round : (D)J
    //   839: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   844: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   847: ldc ''
    //   849: invokevirtual equals : (Ljava/lang/Object;)Z
    //   852: ifne -> 880
    //   855: aload #8
    //   857: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   860: dload_2
    //   861: invokestatic round : (D)J
    //   864: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   869: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   872: aload #6
    //   874: invokevirtual equals : (Ljava/lang/Object;)Z
    //   877: ifeq -> 963
    //   880: aload_0
    //   881: instanceof net/minecraft/world/entity/LivingEntity
    //   884: ifeq -> 904
    //   887: aload_0
    //   888: checkcast net/minecraft/world/entity/LivingEntity
    //   891: astore #12
    //   893: aload #12
    //   895: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   898: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   901: goto -> 907
    //   904: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   907: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   910: dload_2
    //   911: invokestatic round : (D)J
    //   914: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   919: aload #6
    //   921: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   924: aload_0
    //   925: instanceof net/minecraft/world/entity/LivingEntity
    //   928: ifeq -> 948
    //   931: aload_0
    //   932: checkcast net/minecraft/world/entity/LivingEntity
    //   935: astore #12
    //   937: aload #12
    //   939: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   942: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   945: goto -> 951
    //   948: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   951: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   954: aload #6
    //   956: dconst_1
    //   957: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   960: goto -> 973
    //   963: dload_2
    //   964: dconst_1
    //   965: dadd
    //   966: dstore_2
    //   967: iinc #11, 1
    //   970: goto -> 822
    //   973: aload_0
    //   974: instanceof net/minecraft/world/entity/player/Player
    //   977: ifeq -> 1015
    //   980: aload_0
    //   981: checkcast net/minecraft/world/entity/player/Player
    //   984: astore #11
    //   986: aload #11
    //   988: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   991: invokevirtual m_5776_ : ()Z
    //   994: ifne -> 1015
    //   997: aload #11
    //   999: ldc_w 'jujutsu.message.adaptation_start'
    //   1002: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1005: invokevirtual getString : ()Ljava/lang/String;
    //   1008: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1011: iconst_0
    //   1012: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   1015: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #24	-> 0
    //   #25	-> 8
    //   #26	-> 9
    //   #27	-> 11
    //   #28	-> 14
    //   #29	-> 17
    //   #30	-> 21
    //   #31	-> 24
    //   #32	-> 29
    //   #33	-> 32
    //   #34	-> 40
    //   #35	-> 43
    //   #36	-> 50
    //   #38	-> 67
    //   #39	-> 79
    //   #40	-> 108
    //   #41	-> 137
    //   #42	-> 157
    //   #43	-> 185
    //   #44	-> 211
    //   #45	-> 235
    //   #46	-> 261
    //   #47	-> 286
    //   #48	-> 301
    //   #49	-> 316
    //   #50	-> 342
    //   #51	-> 368
    //   #52	-> 379
    //   #51	-> 425
    //   #58	-> 429
    //   #59	-> 461
    //   #60	-> 497
    //   #61	-> 525
    //   #62	-> 532
    //   #63	-> 564
    //   #64	-> 585
    //   #65	-> 587
    //   #66	-> 591
    //   #67	-> 597
    //   #68	-> 641
    //   #69	-> 645
    //   #70	-> 660
    //   #71	-> 665
    //   #72	-> 687
    //   #73	-> 691
    //   #74	-> 717
    //   #75	-> 741
    //   #76	-> 756
    //   #80	-> 771
    //   #81	-> 792
    //   #82	-> 796
    //   #83	-> 811
    //   #86	-> 813
    //   #87	-> 819
    //   #88	-> 830
    //   #89	-> 880
    //   #90	-> 924
    //   #91	-> 960
    //   #93	-> 963
    //   #87	-> 967
    //   #95	-> 973
    //   #96	-> 997
    //   #101	-> 1015
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   92	8	10	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   121	16	10	_plrCldCheck3	Lnet/minecraft/world/entity/player/Player;
    //   200	35	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   250	36	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   301	15	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   394	25	12	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   357	72	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   442	11	10	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   481	16	10	_plrCldCheck15	Lnet/minecraft/world/entity/player/Player;
    //   706	35	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   756	15	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   612	159	11	_livEnt21	Lnet/minecraft/world/entity/LivingEntity;
    //   893	11	12	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   937	11	12	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   822	151	11	index0	I
    //   986	29	11	_player	Lnet/minecraft/world/entity/player/Player;
    //   43	972	9	pVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
    //   0	1016	0	entity	Lnet/minecraft/world/entity/Entity;
    //   0	1016	1	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   11	1005	2	NUM1	D
    //   14	1002	4	logic_a	Z
    //   17	999	5	mahorage	Z
    //   21	995	6	STR1	Ljava/lang/String;
    //   24	992	7	entity_a	Lnet/minecraft/world/entity/Entity;
    //   29	987	8	equipment_item	Lnet/minecraft/world/item/ItemStack;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedToolsAbilityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */