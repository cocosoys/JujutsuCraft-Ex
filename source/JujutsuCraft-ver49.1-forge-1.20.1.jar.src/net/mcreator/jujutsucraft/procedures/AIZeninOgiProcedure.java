package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIZeninOgiProcedure {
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
    //   18: aload #7
    //   20: invokevirtual m_6084_ : ()Z
    //   23: ifeq -> 1002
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
    //   49: astore #16
    //   51: aload #16
    //   53: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   56: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   59: ifne -> 110
    //   62: aload #7
    //   64: instanceof net/minecraft/world/entity/LivingEntity
    //   67: ifeq -> 110
    //   70: aload #7
    //   72: checkcast net/minecraft/world/entity/LivingEntity
    //   75: astore #17
    //   77: aload #17
    //   79: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   82: invokevirtual m_5776_ : ()Z
    //   85: ifne -> 110
    //   88: aload #17
    //   90: new net/minecraft/world/effect/MobEffectInstance
    //   93: dup
    //   94: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   97: ldc 2147483647
    //   99: bipush #10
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
    //   123: astore #16
    //   125: aload #16
    //   127: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   130: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   133: ifne -> 183
    //   136: aload #7
    //   138: instanceof net/minecraft/world/entity/LivingEntity
    //   141: ifeq -> 183
    //   144: aload #7
    //   146: checkcast net/minecraft/world/entity/LivingEntity
    //   149: astore #17
    //   151: aload #17
    //   153: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   156: invokevirtual m_5776_ : ()Z
    //   159: ifne -> 183
    //   162: aload #17
    //   164: new net/minecraft/world/effect/MobEffectInstance
    //   167: dup
    //   168: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   171: ldc 2147483647
    //   173: iconst_3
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
    //   196: astore #16
    //   198: aload #16
    //   200: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   203: goto -> 207
    //   206: aconst_null
    //   207: instanceof net/minecraft/world/entity/LivingEntity
    //   210: ifeq -> 991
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
    //   240: ldc 'cnt_x'
    //   242: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   245: ldc2_w 10.0
    //   248: dcmpl
    //   249: ifle -> 1002
    //   252: aload #7
    //   254: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   257: ldc 'skill'
    //   259: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   262: dconst_0
    //   263: dcmpl
    //   264: ifne -> 1002
    //   267: aload #7
    //   269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   272: ldc 'cnt_x'
    //   274: dconst_0
    //   275: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   278: aload #7
    //   280: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   283: aload #7
    //   285: instanceof net/minecraft/world/entity/LivingEntity
    //   288: ifeq -> 306
    //   291: aload #7
    //   293: checkcast net/minecraft/world/entity/LivingEntity
    //   296: astore #17
    //   298: aload #17
    //   300: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   303: goto -> 309
    //   306: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   309: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   312: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SWORD_OGI : Lnet/minecraftforge/registries/RegistryObject;
    //   315: invokevirtual get : ()Ljava/lang/Object;
    //   318: if_acmpne -> 628
    //   321: aload #7
    //   323: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   326: ifeq -> 628
    //   329: aload #7
    //   331: instanceof net/minecraft/world/entity/Mob
    //   334: ifeq -> 352
    //   337: aload #7
    //   339: checkcast net/minecraft/world/entity/Mob
    //   342: astore #18
    //   344: aload #18
    //   346: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   349: goto -> 353
    //   352: aconst_null
    //   353: astore #24
    //   355: aload #24
    //   357: instanceof net/minecraft/world/entity/LivingEntity
    //   360: ifeq -> 395
    //   363: aload #24
    //   365: checkcast net/minecraft/world/entity/LivingEntity
    //   368: astore #19
    //   370: aload #19
    //   372: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   375: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   378: ifeq -> 395
    //   381: aload #19
    //   383: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   386: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   389: invokevirtual m_19564_ : ()I
    //   392: goto -> 396
    //   395: iconst_0
    //   396: aload #7
    //   398: instanceof net/minecraft/world/entity/LivingEntity
    //   401: ifeq -> 436
    //   404: aload #7
    //   406: checkcast net/minecraft/world/entity/LivingEntity
    //   409: astore #20
    //   411: aload #20
    //   413: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   416: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   419: ifeq -> 436
    //   422: aload #20
    //   424: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   427: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   430: invokevirtual m_19564_ : ()I
    //   433: goto -> 437
    //   436: iconst_0
    //   437: isub
    //   438: bipush #-2
    //   440: if_icmpge -> 503
    //   443: aload #7
    //   445: instanceof net/minecraft/world/entity/LivingEntity
    //   448: ifeq -> 466
    //   451: aload #7
    //   453: checkcast net/minecraft/world/entity/LivingEntity
    //   456: astore #21
    //   458: aload #21
    //   460: invokevirtual m_21223_ : ()F
    //   463: goto -> 468
    //   466: ldc -1.0
    //   468: f2d
    //   469: aload #7
    //   471: instanceof net/minecraft/world/entity/LivingEntity
    //   474: ifeq -> 492
    //   477: aload #7
    //   479: checkcast net/minecraft/world/entity/LivingEntity
    //   482: astore #22
    //   484: aload #22
    //   486: invokevirtual m_21233_ : ()F
    //   489: goto -> 494
    //   492: ldc -1.0
    //   494: f2d
    //   495: ldc2_w 0.5
    //   498: dmul
    //   499: dcmpg
    //   500: ifge -> 628
    //   503: aload #7
    //   505: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   508: ldc 'skill'
    //   510: ldc 2605.0
    //   512: invokestatic round : (F)I
    //   515: i2d
    //   516: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   519: aload #7
    //   521: instanceof net/minecraft/world/entity/LivingEntity
    //   524: ifeq -> 572
    //   527: aload #7
    //   529: checkcast net/minecraft/world/entity/LivingEntity
    //   532: astore #24
    //   534: aload #24
    //   536: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   539: invokevirtual m_5776_ : ()Z
    //   542: ifne -> 572
    //   545: aload #24
    //   547: new net/minecraft/world/effect/MobEffectInstance
    //   550: dup
    //   551: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   554: invokevirtual get : ()Ljava/lang/Object;
    //   557: checkcast net/minecraft/world/effect/MobEffect
    //   560: ldc 2147483647
    //   562: iconst_0
    //   563: iconst_0
    //   564: iconst_0
    //   565: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   568: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   571: pop
    //   572: aload #7
    //   574: instanceof net/minecraft/world/entity/LivingEntity
    //   577: ifeq -> 625
    //   580: aload #7
    //   582: checkcast net/minecraft/world/entity/LivingEntity
    //   585: astore #24
    //   587: aload #24
    //   589: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   592: invokevirtual m_5776_ : ()Z
    //   595: ifne -> 625
    //   598: aload #24
    //   600: new net/minecraft/world/effect/MobEffectInstance
    //   603: dup
    //   604: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   607: invokevirtual get : ()Ljava/lang/Object;
    //   610: checkcast net/minecraft/world/effect/MobEffect
    //   613: bipush #50
    //   615: iconst_0
    //   616: iconst_0
    //   617: iconst_0
    //   618: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   621: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   624: pop
    //   625: goto -> 1002
    //   628: aload #7
    //   630: instanceof net/minecraft/world/entity/LivingEntity
    //   633: ifeq -> 651
    //   636: aload #7
    //   638: checkcast net/minecraft/world/entity/LivingEntity
    //   641: astore #23
    //   643: aload #23
    //   645: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   648: goto -> 654
    //   651: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   654: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   657: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.BLAZING_COURAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   660: invokevirtual get : ()Ljava/lang/Object;
    //   663: if_acmpne -> 982
    //   666: aload #7
    //   668: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   671: ifeq -> 982
    //   674: invokestatic random : ()D
    //   677: ldc2_w 0.75
    //   680: dcmpg
    //   681: ifge -> 982
    //   684: aload #7
    //   686: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   689: dstore #10
    //   691: iconst_0
    //   692: istore #24
    //   694: iload #24
    //   696: sipush #128
    //   699: if_icmpge -> 852
    //   702: ldc2_w 10
    //   705: invokestatic random : ()D
    //   708: ldc2_w 6.0
    //   711: dmul
    //   712: invokestatic round : (D)J
    //   715: ladd
    //   716: l2d
    //   717: dstore #8
    //   719: dload #8
    //   721: ldc2_w 11.0
    //   724: dcmpl
    //   725: ifne -> 745
    //   728: ldc2_w 50.0
    //   731: dstore #14
    //   733: dload #10
    //   735: ldc2_w 6.0
    //   738: dcmpg
    //   739: ifge -> 852
    //   742: goto -> 846
    //   745: dload #8
    //   747: ldc2_w 12.0
    //   750: dcmpl
    //   751: ifne -> 771
    //   754: ldc2_w 25.0
    //   757: dstore #14
    //   759: dload #10
    //   761: ldc2_w 6.0
    //   764: dcmpl
    //   765: ifle -> 852
    //   768: goto -> 846
    //   771: dload #8
    //   773: ldc2_w 13.0
    //   776: dcmpl
    //   777: ifne -> 797
    //   780: ldc2_w 63.0
    //   783: dstore #14
    //   785: dload #10
    //   787: ldc2_w 16.0
    //   790: dcmpl
    //   791: ifle -> 852
    //   794: goto -> 846
    //   797: dload #8
    //   799: ldc2_w 14.0
    //   802: dcmpl
    //   803: ifne -> 823
    //   806: ldc2_w 75.0
    //   809: dstore #14
    //   811: dload #10
    //   813: ldc2_w 8.0
    //   816: dcmpl
    //   817: ifle -> 852
    //   820: goto -> 846
    //   823: dload #8
    //   825: ldc2_w 15.0
    //   828: dcmpl
    //   829: ifne -> 846
    //   832: ldc2_w 100.0
    //   835: dstore #14
    //   837: dload #10
    //   839: ldc2_w 12.0
    //   842: dcmpl
    //   843: ifle -> 852
    //   846: iinc #24, 1
    //   849: goto -> 694
    //   852: aload #7
    //   854: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   857: ldc 'skill'
    //   859: ldc2_w 2600.0
    //   862: dload #8
    //   864: dadd
    //   865: invokestatic round : (D)J
    //   868: l2d
    //   869: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   872: aload #7
    //   874: instanceof net/minecraft/world/entity/LivingEntity
    //   877: ifeq -> 925
    //   880: aload #7
    //   882: checkcast net/minecraft/world/entity/LivingEntity
    //   885: astore #24
    //   887: aload #24
    //   889: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   892: invokevirtual m_5776_ : ()Z
    //   895: ifne -> 925
    //   898: aload #24
    //   900: new net/minecraft/world/effect/MobEffectInstance
    //   903: dup
    //   904: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   907: invokevirtual get : ()Ljava/lang/Object;
    //   910: checkcast net/minecraft/world/effect/MobEffect
    //   913: ldc 2147483647
    //   915: iconst_0
    //   916: iconst_0
    //   917: iconst_0
    //   918: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   921: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   924: pop
    //   925: aload #7
    //   927: instanceof net/minecraft/world/entity/LivingEntity
    //   930: ifeq -> 979
    //   933: aload #7
    //   935: checkcast net/minecraft/world/entity/LivingEntity
    //   938: astore #24
    //   940: aload #24
    //   942: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   945: invokevirtual m_5776_ : ()Z
    //   948: ifne -> 979
    //   951: aload #24
    //   953: new net/minecraft/world/effect/MobEffectInstance
    //   956: dup
    //   957: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   960: invokevirtual get : ()Ljava/lang/Object;
    //   963: checkcast net/minecraft/world/effect/MobEffect
    //   966: dload #14
    //   968: d2i
    //   969: iconst_0
    //   970: iconst_0
    //   971: iconst_0
    //   972: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   975: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   978: pop
    //   979: goto -> 1002
    //   982: aload_0
    //   983: aload #7
    //   985: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   988: goto -> 1002
    //   991: aload #7
    //   993: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   996: ldc 'cnt_x'
    //   998: dconst_0
    //   999: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1002: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #16	-> 0
    //   #17	-> 5
    //   #18	-> 6
    //   #19	-> 9
    //   #20	-> 12
    //   #21	-> 15
    //   #22	-> 18
    //   #23	-> 26
    //   #24	-> 36
    //   #25	-> 62
    //   #26	-> 88
    //   #28	-> 110
    //   #29	-> 136
    //   #30	-> 162
    //   #32	-> 183
    //   #33	-> 213
    //   #34	-> 235
    //   #35	-> 267
    //   #36	-> 278
    //   #37	-> 283
    //   #38	-> 329
    //   #39	-> 396
    //   #40	-> 443
    //   #41	-> 503
    //   #42	-> 519
    //   #43	-> 545
    //   #44	-> 572
    //   #45	-> 598
    //   #46	-> 628
    //   #47	-> 684
    //   #48	-> 691
    //   #49	-> 702
    //   #50	-> 719
    //   #51	-> 728
    //   #52	-> 733
    //   #53	-> 742
    //   #55	-> 745
    //   #56	-> 754
    //   #57	-> 759
    //   #58	-> 768
    //   #60	-> 771
    //   #61	-> 780
    //   #62	-> 785
    //   #63	-> 794
    //   #65	-> 797
    //   #66	-> 806
    //   #67	-> 811
    //   #68	-> 820
    //   #70	-> 823
    //   #71	-> 832
    //   #72	-> 837
    //   #48	-> 846
    //   #80	-> 852
    //   #81	-> 872
    //   #82	-> 898
    //   #83	-> 925
    //   #84	-> 951
    //   #86	-> 982
    //   #90	-> 991
    //   #93	-> 1002
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   51	11	16	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   77	33	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   125	11	16	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   151	32	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   198	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   298	8	17	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   344	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   370	25	19	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   411	25	20	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   458	8	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   484	8	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   534	38	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   587	38	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   643	8	23	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   694	158	24	index0	I
    //   887	38	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   940	39	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1003	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1003	1	x	D
    //   0	1003	3	y	D
    //   0	1003	5	z	D
    //   0	1003	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	994	8	rnd	D
    //   12	991	10	distance	D
    //   15	988	12	health	D
    //   18	985	14	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIZeninOgiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */