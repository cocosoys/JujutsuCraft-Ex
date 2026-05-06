package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIInumakiTogeProcedure {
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
    //   18: aload #7
    //   20: invokevirtual m_6084_ : ()Z
    //   23: ifeq -> 1017
    //   26: aload_0
    //   27: dload_1
    //   28: dload_3
    //   29: dload #5
    //   31: aload #7
    //   33: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   36: aload #7
    //   38: instanceof net/minecraft/world/entity/LivingEntity
    //   41: ifeq -> 62
    //   44: aload #7
    //   46: checkcast net/minecraft/world/entity/LivingEntity
    //   49: astore #15
    //   51: aload #15
    //   53: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   56: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   59: ifne -> 110
    //   62: aload #7
    //   64: instanceof net/minecraft/world/entity/LivingEntity
    //   67: ifeq -> 110
    //   70: aload #7
    //   72: checkcast net/minecraft/world/entity/LivingEntity
    //   75: astore #16
    //   77: aload #16
    //   79: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   82: invokevirtual m_5776_ : ()Z
    //   85: ifne -> 110
    //   88: aload #16
    //   90: new net/minecraft/world/effect/MobEffectInstance
    //   93: dup
    //   94: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   97: ldc 2147483647
    //   99: bipush #9
    //   101: iconst_0
    //   102: iconst_0
    //   103: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   106: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   109: pop
    //   110: aload #7
    //   112: instanceof net/minecraft/world/entity/LivingEntity
    //   115: ifeq -> 136
    //   118: aload #7
    //   120: checkcast net/minecraft/world/entity/LivingEntity
    //   123: astore #15
    //   125: aload #15
    //   127: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   130: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   133: ifne -> 183
    //   136: aload #7
    //   138: instanceof net/minecraft/world/entity/LivingEntity
    //   141: ifeq -> 183
    //   144: aload #7
    //   146: checkcast net/minecraft/world/entity/LivingEntity
    //   149: astore #16
    //   151: aload #16
    //   153: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   156: invokevirtual m_5776_ : ()Z
    //   159: ifne -> 183
    //   162: aload #16
    //   164: new net/minecraft/world/effect/MobEffectInstance
    //   167: dup
    //   168: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   171: ldc 2147483647
    //   173: iconst_2
    //   174: iconst_0
    //   175: iconst_0
    //   176: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   179: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   182: pop
    //   183: aload #7
    //   185: instanceof net/minecraft/world/entity/Mob
    //   188: ifeq -> 206
    //   191: aload #7
    //   193: checkcast net/minecraft/world/entity/Mob
    //   196: astore #15
    //   198: aload #15
    //   200: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   203: goto -> 207
    //   206: aconst_null
    //   207: instanceof net/minecraft/world/entity/LivingEntity
    //   210: ifeq -> 850
    //   213: aload #7
    //   215: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   218: ldc 'cnt_x'
    //   220: aload #7
    //   222: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   225: ldc 'cnt_x'
    //   227: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   230: dconst_1
    //   231: dadd
    //   232: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   235: aload #7
    //   237: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   240: ldc 'cnt_target'
    //   242: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   245: ldc2_w 10.0
    //   248: dcmpl
    //   249: ifle -> 365
    //   252: aload #7
    //   254: instanceof net/minecraft/world/entity/LivingEntity
    //   257: ifeq -> 278
    //   260: aload #7
    //   262: checkcast net/minecraft/world/entity/LivingEntity
    //   265: astore #16
    //   267: aload #16
    //   269: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   272: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   275: goto -> 281
    //   278: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   281: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   284: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.UNIFORM_NORMAL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   287: invokevirtual get : ()Ljava/lang/Object;
    //   290: if_acmpne -> 365
    //   293: aload #7
    //   295: astore #17
    //   297: aload #17
    //   299: instanceof net/minecraft/world/entity/player/Player
    //   302: ifeq -> 339
    //   305: aload #17
    //   307: checkcast net/minecraft/world/entity/player/Player
    //   310: astore #18
    //   312: aload #18
    //   314: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   317: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   320: iconst_3
    //   321: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   324: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   327: pop
    //   328: aload #18
    //   330: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   333: invokevirtual m_6596_ : ()V
    //   336: goto -> 365
    //   339: aload #17
    //   341: instanceof net/minecraft/world/entity/LivingEntity
    //   344: ifeq -> 365
    //   347: aload #17
    //   349: checkcast net/minecraft/world/entity/LivingEntity
    //   352: astore #19
    //   354: aload #19
    //   356: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   359: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   362: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   365: aload #7
    //   367: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   370: ldc 'cnt_x'
    //   372: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   375: ldc2_w 10.0
    //   378: dcmpl
    //   379: ifle -> 1017
    //   382: aload #7
    //   384: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   387: ldc 'skill'
    //   389: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   392: dconst_0
    //   393: dcmpl
    //   394: ifne -> 1017
    //   397: aload #7
    //   399: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   402: ldc 'cnt_x'
    //   404: dconst_0
    //   405: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   408: aload #7
    //   410: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   413: ifeq -> 679
    //   416: aload #7
    //   418: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   421: dstore #13
    //   423: iconst_0
    //   424: istore #16
    //   426: iload #16
    //   428: sipush #128
    //   431: if_icmpge -> 679
    //   434: ldc2_w 5.0
    //   437: invokestatic random : ()D
    //   440: ldc2_w 5.0
    //   443: dmul
    //   444: invokestatic floor : (D)D
    //   447: dadd
    //   448: dstore #9
    //   450: dload #9
    //   452: ldc2_w 5.0
    //   455: dcmpl
    //   456: ifne -> 477
    //   459: ldc2_w 200.0
    //   462: dstore #11
    //   464: invokestatic random : ()D
    //   467: ldc2_w 0.4
    //   470: dcmpg
    //   471: ifge -> 679
    //   474: goto -> 673
    //   477: dload #9
    //   479: ldc2_w 6.0
    //   482: dcmpl
    //   483: ifne -> 494
    //   486: ldc2_w 125.0
    //   489: dstore #11
    //   491: goto -> 679
    //   494: dload #9
    //   496: ldc2_w 7.0
    //   499: dcmpl
    //   500: ifne -> 632
    //   503: ldc2_w 250.0
    //   506: dstore #11
    //   508: aload #7
    //   510: instanceof net/minecraft/world/entity/Mob
    //   513: ifeq -> 531
    //   516: aload #7
    //   518: checkcast net/minecraft/world/entity/Mob
    //   521: astore #17
    //   523: aload #17
    //   525: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   528: goto -> 532
    //   531: aconst_null
    //   532: astore #20
    //   534: aload #20
    //   536: instanceof net/minecraft/world/entity/LivingEntity
    //   539: ifeq -> 574
    //   542: aload #20
    //   544: checkcast net/minecraft/world/entity/LivingEntity
    //   547: astore #18
    //   549: aload #18
    //   551: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   554: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   557: ifeq -> 574
    //   560: aload #18
    //   562: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   565: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   568: invokevirtual m_19564_ : ()I
    //   571: goto -> 575
    //   574: iconst_0
    //   575: aload #7
    //   577: instanceof net/minecraft/world/entity/LivingEntity
    //   580: ifeq -> 615
    //   583: aload #7
    //   585: checkcast net/minecraft/world/entity/LivingEntity
    //   588: astore #19
    //   590: aload #19
    //   592: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   595: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   598: ifeq -> 615
    //   601: aload #19
    //   603: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   606: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   609: invokevirtual m_19564_ : ()I
    //   612: goto -> 616
    //   615: iconst_0
    //   616: if_icmple -> 673
    //   619: invokestatic random : ()D
    //   622: ldc2_w 0.9
    //   625: dcmpg
    //   626: ifge -> 679
    //   629: goto -> 673
    //   632: dload #9
    //   634: ldc2_w 8.0
    //   637: dcmpl
    //   638: ifne -> 649
    //   641: ldc2_w 75.0
    //   644: dstore #11
    //   646: goto -> 679
    //   649: dload #9
    //   651: ldc2_w 9.0
    //   654: dcmpl
    //   655: ifne -> 673
    //   658: ldc2_w 150.0
    //   661: dstore #11
    //   663: invokestatic random : ()D
    //   666: ldc2_w 0.3
    //   669: dcmpg
    //   670: ifge -> 679
    //   673: iinc #16, 1
    //   676: goto -> 426
    //   679: dload #9
    //   681: dconst_0
    //   682: dcmpl
    //   683: ifle -> 841
    //   686: aload #7
    //   688: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   691: dload #9
    //   693: ldc2_w 5.0
    //   696: dcmpl
    //   697: ifne -> 706
    //   700: ldc2_w 20.0
    //   703: goto -> 709
    //   706: ldc2_w 150.0
    //   709: dstore #11
    //   711: aload #7
    //   713: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   716: ldc 'skill'
    //   718: ldc2_w 300.0
    //   721: dload #9
    //   723: dadd
    //   724: invokestatic round : (D)J
    //   727: l2d
    //   728: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   731: aload #7
    //   733: instanceof net/minecraft/world/entity/LivingEntity
    //   736: ifeq -> 784
    //   739: aload #7
    //   741: checkcast net/minecraft/world/entity/LivingEntity
    //   744: astore #16
    //   746: aload #16
    //   748: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   751: invokevirtual m_5776_ : ()Z
    //   754: ifne -> 784
    //   757: aload #16
    //   759: new net/minecraft/world/effect/MobEffectInstance
    //   762: dup
    //   763: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   766: invokevirtual get : ()Ljava/lang/Object;
    //   769: checkcast net/minecraft/world/effect/MobEffect
    //   772: ldc 2147483647
    //   774: iconst_0
    //   775: iconst_0
    //   776: iconst_0
    //   777: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   780: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   783: pop
    //   784: aload #7
    //   786: instanceof net/minecraft/world/entity/LivingEntity
    //   789: ifeq -> 838
    //   792: aload #7
    //   794: checkcast net/minecraft/world/entity/LivingEntity
    //   797: astore #16
    //   799: aload #16
    //   801: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   804: invokevirtual m_5776_ : ()Z
    //   807: ifne -> 838
    //   810: aload #16
    //   812: new net/minecraft/world/effect/MobEffectInstance
    //   815: dup
    //   816: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   819: invokevirtual get : ()Ljava/lang/Object;
    //   822: checkcast net/minecraft/world/effect/MobEffect
    //   825: dload #11
    //   827: d2i
    //   828: iconst_0
    //   829: iconst_0
    //   830: iconst_0
    //   831: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   834: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   837: pop
    //   838: goto -> 1017
    //   841: aload_0
    //   842: aload #7
    //   844: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   847: goto -> 1017
    //   850: aload #7
    //   852: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   855: ldc 'cnt_x'
    //   857: dconst_0
    //   858: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   861: aload #7
    //   863: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   866: ldc 'cnt_target'
    //   868: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   871: ldc2_w 5.0
    //   874: dcmpg
    //   875: ifge -> 1017
    //   878: aload #7
    //   880: instanceof net/minecraft/world/entity/LivingEntity
    //   883: ifeq -> 904
    //   886: aload #7
    //   888: checkcast net/minecraft/world/entity/LivingEntity
    //   891: astore #16
    //   893: aload #16
    //   895: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   898: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   901: goto -> 907
    //   904: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   907: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   910: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   913: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   916: if_acmpne -> 1017
    //   919: aload #7
    //   921: astore #17
    //   923: aload #17
    //   925: instanceof net/minecraft/world/entity/player/Player
    //   928: ifeq -> 978
    //   931: aload #17
    //   933: checkcast net/minecraft/world/entity/player/Player
    //   936: astore #18
    //   938: aload #18
    //   940: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   943: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   946: iconst_3
    //   947: new net/minecraft/world/item/ItemStack
    //   950: dup
    //   951: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.UNIFORM_NORMAL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   954: invokevirtual get : ()Ljava/lang/Object;
    //   957: checkcast net/minecraft/world/level/ItemLike
    //   960: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   963: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   966: pop
    //   967: aload #18
    //   969: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   972: invokevirtual m_6596_ : ()V
    //   975: goto -> 1017
    //   978: aload #17
    //   980: instanceof net/minecraft/world/entity/LivingEntity
    //   983: ifeq -> 1017
    //   986: aload #17
    //   988: checkcast net/minecraft/world/entity/LivingEntity
    //   991: astore #19
    //   993: aload #19
    //   995: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   998: new net/minecraft/world/item/ItemStack
    //   1001: dup
    //   1002: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.UNIFORM_NORMAL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   1005: invokevirtual get : ()Ljava/lang/Object;
    //   1008: checkcast net/minecraft/world/level/ItemLike
    //   1011: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   1014: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   1017: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #18	-> 0
    //   #19	-> 5
    //   #20	-> 6
    //   #21	-> 9
    //   #22	-> 12
    //   #23	-> 15
    //   #24	-> 18
    //   #25	-> 26
    //   #26	-> 36
    //   #27	-> 62
    //   #28	-> 88
    //   #30	-> 110
    //   #31	-> 136
    //   #32	-> 162
    //   #34	-> 183
    //   #35	-> 213
    //   #36	-> 235
    //   #37	-> 252
    //   #39	-> 293
    //   #40	-> 297
    //   #41	-> 312
    //   #42	-> 328
    //   #43	-> 339
    //   #44	-> 354
    //   #49	-> 365
    //   #50	-> 397
    //   #51	-> 408
    //   #52	-> 416
    //   #53	-> 423
    //   #54	-> 434
    //   #55	-> 450
    //   #56	-> 459
    //   #57	-> 464
    //   #58	-> 474
    //   #60	-> 477
    //   #61	-> 486
    //   #62	-> 494
    //   #63	-> 503
    //   #64	-> 508
    //   #65	-> 560
    //   #66	-> 574
    //   #67	-> 629
    //   #69	-> 632
    //   #70	-> 641
    //   #71	-> 649
    //   #72	-> 658
    //   #73	-> 663
    //   #53	-> 673
    //   #82	-> 679
    //   #83	-> 686
    //   #84	-> 691
    //   #85	-> 711
    //   #86	-> 731
    //   #87	-> 757
    //   #88	-> 784
    //   #89	-> 810
    //   #91	-> 841
    //   #95	-> 850
    //   #96	-> 861
    //   #97	-> 878
    //   #99	-> 919
    //   #100	-> 923
    //   #101	-> 938
    //   #102	-> 967
    //   #103	-> 978
    //   #104	-> 993
    //   #111	-> 1017
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   51	11	15	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   77	33	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   125	11	15	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   151	32	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   198	8	15	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   267	11	16	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   312	27	18	_player	Lnet/minecraft/world/entity/player/Player;
    //   354	11	19	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   297	68	17	_entity	Lnet/minecraft/world/entity/Entity;
    //   523	8	17	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   549	25	18	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   590	25	19	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   426	253	16	index0	I
    //   746	38	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   799	39	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   893	11	16	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   938	40	18	_player	Lnet/minecraft/world/entity/player/Player;
    //   993	24	19	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   923	94	17	_entity	Lnet/minecraft/world/entity/Entity;
    //   0	1018	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1018	1	x	D
    //   0	1018	3	y	D
    //   0	1018	5	z	D
    //   0	1018	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1009	8	tick	Z
    //   12	1006	9	rnd	D
    //   15	1003	11	time	D
    //   18	1000	13	distance	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIInumakiTogeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */