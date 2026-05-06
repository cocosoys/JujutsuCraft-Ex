package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class InfinityActiveTickProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: iconst_0
    //   10: istore #4
    //   12: dconst_0
    //   13: dstore #5
    //   15: dconst_0
    //   16: dstore #7
    //   18: dconst_0
    //   19: dstore #9
    //   21: dconst_0
    //   22: dstore #11
    //   24: dconst_0
    //   25: dstore #13
    //   27: dconst_0
    //   28: dstore #15
    //   30: dconst_0
    //   31: dstore #17
    //   33: dconst_0
    //   34: dstore #19
    //   36: dconst_0
    //   37: dstore #21
    //   39: dconst_0
    //   40: dstore #23
    //   42: aload_1
    //   43: instanceof net/minecraft/world/entity/LivingEntity
    //   46: ifeq -> 92
    //   49: aload_1
    //   50: checkcast net/minecraft/world/entity/LivingEntity
    //   53: astore #25
    //   55: aload #25
    //   57: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   60: invokevirtual get : ()Ljava/lang/Object;
    //   63: checkcast net/minecraft/world/effect/MobEffect
    //   66: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   69: ifeq -> 92
    //   72: aload #25
    //   74: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   77: invokevirtual get : ()Ljava/lang/Object;
    //   80: checkcast net/minecraft/world/effect/MobEffect
    //   83: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   86: invokevirtual m_19557_ : ()I
    //   89: goto -> 93
    //   92: iconst_0
    //   93: bipush #10
    //   95: irem
    //   96: iconst_5
    //   97: if_icmpne -> 342
    //   100: aload_1
    //   101: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   104: ifeq -> 198
    //   107: aload_1
    //   108: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   111: ifeq -> 198
    //   114: aload_1
    //   115: instanceof net/minecraft/world/entity/LivingEntity
    //   118: ifeq -> 144
    //   121: aload_1
    //   122: checkcast net/minecraft/world/entity/LivingEntity
    //   125: astore #26
    //   127: aload #26
    //   129: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   132: invokevirtual get : ()Ljava/lang/Object;
    //   135: checkcast net/minecraft/world/effect/MobEffect
    //   138: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   141: ifne -> 198
    //   144: aload_1
    //   145: instanceof net/minecraft/world/entity/LivingEntity
    //   148: ifeq -> 194
    //   151: aload_1
    //   152: checkcast net/minecraft/world/entity/LivingEntity
    //   155: astore #27
    //   157: aload #27
    //   159: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   162: invokevirtual get : ()Ljava/lang/Object;
    //   165: checkcast net/minecraft/world/effect/MobEffect
    //   168: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   171: ifeq -> 194
    //   174: aload #27
    //   176: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   179: invokevirtual get : ()Ljava/lang/Object;
    //   182: checkcast net/minecraft/world/effect/MobEffect
    //   185: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   188: invokevirtual m_19564_ : ()I
    //   191: goto -> 195
    //   194: iconst_0
    //   195: ifle -> 227
    //   198: aload_1
    //   199: instanceof net/minecraft/world/entity/LivingEntity
    //   202: ifeq -> 226
    //   205: aload_1
    //   206: checkcast net/minecraft/world/entity/LivingEntity
    //   209: astore #28
    //   211: aload #28
    //   213: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   216: invokevirtual get : ()Ljava/lang/Object;
    //   219: checkcast net/minecraft/world/effect/MobEffect
    //   222: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   225: pop
    //   226: return
    //   227: aload_1
    //   228: instanceof net/minecraft/world/entity/player/Player
    //   231: ifeq -> 342
    //   234: aload_1
    //   235: instanceof net/minecraft/world/entity/LivingEntity
    //   238: ifeq -> 264
    //   241: aload_1
    //   242: checkcast net/minecraft/world/entity/LivingEntity
    //   245: astore #26
    //   247: aload #26
    //   249: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIX_EYES : Lnet/minecraftforge/registries/RegistryObject;
    //   252: invokevirtual get : ()Ljava/lang/Object;
    //   255: checkcast net/minecraft/world/effect/MobEffect
    //   258: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   261: ifne -> 342
    //   264: aconst_null
    //   265: astore #27
    //   267: aload_1
    //   268: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   271: aconst_null
    //   272: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   275: aconst_null
    //   276: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   279: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   282: astore #27
    //   284: aload #27
    //   286: dup
    //   287: getfield PlayerCursePowerChange : D
    //   290: ldc2_w 5.0
    //   293: dsub
    //   294: putfield PlayerCursePowerChange : D
    //   297: aload #27
    //   299: getfield PlayerCursePower : D
    //   302: aload #27
    //   304: getfield PlayerCursePowerChange : D
    //   307: dadd
    //   308: dconst_0
    //   309: dcmpg
    //   310: ifgt -> 342
    //   313: aload_1
    //   314: instanceof net/minecraft/world/entity/LivingEntity
    //   317: ifeq -> 341
    //   320: aload_1
    //   321: checkcast net/minecraft/world/entity/LivingEntity
    //   324: astore #28
    //   326: aload #28
    //   328: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   331: invokevirtual get : ()Ljava/lang/Object;
    //   334: checkcast net/minecraft/world/effect/MobEffect
    //   337: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   340: pop
    //   341: return
    //   342: aload_1
    //   343: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   346: ldc 'NameRanged'
    //   348: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   351: dstore #13
    //   353: aload_1
    //   354: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   357: ldc 'NameRanged_ranged'
    //   359: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   362: dstore #7
    //   364: ldc 8.0
    //   366: aload_1
    //   367: invokevirtual m_20205_ : ()F
    //   370: fconst_2
    //   371: fmul
    //   372: aload_1
    //   373: invokevirtual m_20206_ : ()F
    //   376: fconst_2
    //   377: fmul
    //   378: invokestatic max : (FF)F
    //   381: fconst_2
    //   382: fmul
    //   383: fadd
    //   384: f2d
    //   385: dstore #21
    //   387: new net/minecraft/world/phys/Vec3
    //   390: dup
    //   391: aload_1
    //   392: invokevirtual m_20185_ : ()D
    //   395: aload_1
    //   396: invokevirtual m_20186_ : ()D
    //   399: aload_1
    //   400: invokevirtual m_20206_ : ()F
    //   403: f2d
    //   404: ldc2_w 0.5
    //   407: dmul
    //   408: dadd
    //   409: aload_1
    //   410: invokevirtual m_20189_ : ()D
    //   413: invokespecial <init> : (DDD)V
    //   416: astore #25
    //   418: aload_0
    //   419: ldc net/minecraft/world/entity/Entity
    //   421: new net/minecraft/world/phys/AABB
    //   424: dup
    //   425: aload #25
    //   427: aload #25
    //   429: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   432: dload #21
    //   434: ldc2_w 2.0
    //   437: ddiv
    //   438: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   441: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   446: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   451: astore #26
    //   453: aload #26
    //   455: invokeinterface iterator : ()Ljava/util/Iterator;
    //   460: astore #27
    //   462: aload #27
    //   464: invokeinterface hasNext : ()Z
    //   469: ifeq -> 1053
    //   472: aload #27
    //   474: invokeinterface next : ()Ljava/lang/Object;
    //   479: checkcast net/minecraft/world/entity/Entity
    //   482: astore #28
    //   484: aload_1
    //   485: aload #28
    //   487: if_acmpne -> 493
    //   490: goto -> 462
    //   493: iconst_0
    //   494: istore #4
    //   496: aload #28
    //   498: instanceof net/minecraft/world/entity/projectile/Projectile
    //   501: istore_3
    //   502: aload #28
    //   504: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   507: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   510: new net/minecraft/resources/ResourceLocation
    //   513: dup
    //   514: ldc 'forge:ranged_ammo'
    //   516: invokespecial <init> : (Ljava/lang/String;)V
    //   519: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   522: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   525: ifne -> 543
    //   528: aload #28
    //   530: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   533: ldc 'NameRanged_ranged'
    //   535: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   538: dconst_0
    //   539: dcmpl
    //   540: ifeq -> 547
    //   543: iconst_1
    //   544: goto -> 548
    //   547: iconst_0
    //   548: istore_2
    //   549: aload #28
    //   551: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   554: astore #29
    //   556: iload_3
    //   557: ifeq -> 790
    //   560: aload #28
    //   562: instanceof net/minecraft/world/entity/TraceableEntity
    //   565: ifeq -> 585
    //   568: aload #28
    //   570: checkcast net/minecraft/world/entity/TraceableEntity
    //   573: astore #30
    //   575: aload #30
    //   577: invokeinterface m_19749_ : ()Lnet/minecraft/world/entity/Entity;
    //   582: goto -> 586
    //   585: aconst_null
    //   586: aload_1
    //   587: if_acmpeq -> 790
    //   590: aload_1
    //   591: invokevirtual m_20185_ : ()D
    //   594: aload #28
    //   596: invokevirtual m_20185_ : ()D
    //   599: dsub
    //   600: dstore #5
    //   602: aload #25
    //   604: getfield f_82480_ : D
    //   607: aload #28
    //   609: invokevirtual m_20186_ : ()D
    //   612: aload #28
    //   614: invokevirtual m_20206_ : ()F
    //   617: f2d
    //   618: ldc2_w 0.5
    //   621: dmul
    //   622: dadd
    //   623: dsub
    //   624: dstore #9
    //   626: aload_1
    //   627: invokevirtual m_20189_ : ()D
    //   630: aload #28
    //   632: invokevirtual m_20189_ : ()D
    //   635: dsub
    //   636: dstore #11
    //   638: aload #29
    //   640: invokevirtual m_82556_ : ()D
    //   643: dstore #15
    //   645: dload #5
    //   647: aload #29
    //   649: getfield f_82479_ : D
    //   652: dmul
    //   653: dload #9
    //   655: aload #29
    //   657: getfield f_82480_ : D
    //   660: dmul
    //   661: dadd
    //   662: dload #11
    //   664: aload #29
    //   666: getfield f_82481_ : D
    //   669: dmul
    //   670: dadd
    //   671: dconst_0
    //   672: dcmpl
    //   673: ifgt -> 689
    //   676: aload #28
    //   678: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   681: ldc 'Stop'
    //   683: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   686: ifeq -> 790
    //   689: aload_1
    //   690: aload #28
    //   692: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)D
    //   695: dstore #23
    //   697: dload #23
    //   699: dload #21
    //   701: ldc2_w 0.25
    //   704: dmul
    //   705: dcmpg
    //   706: ifge -> 715
    //   709: iconst_1
    //   710: istore #4
    //   712: goto -> 790
    //   715: dload #23
    //   717: dconst_0
    //   718: dcmpl
    //   719: ifle -> 790
    //   722: dload #15
    //   724: dload #23
    //   726: dload #23
    //   728: dmul
    //   729: dcmpl
    //   730: ifle -> 790
    //   733: aload #28
    //   735: new net/minecraft/world/phys/Vec3
    //   738: dup
    //   739: aload #29
    //   741: getfield f_82479_ : D
    //   744: dload #23
    //   746: ddiv
    //   747: dload #21
    //   749: dmul
    //   750: ldc2_w 0.25
    //   753: dmul
    //   754: aload #29
    //   756: getfield f_82480_ : D
    //   759: dload #23
    //   761: ddiv
    //   762: dload #21
    //   764: dmul
    //   765: ldc2_w 0.25
    //   768: dmul
    //   769: aload #29
    //   771: getfield f_82481_ : D
    //   774: dload #23
    //   776: ddiv
    //   777: dload #21
    //   779: dmul
    //   780: ldc2_w 0.25
    //   783: dmul
    //   784: invokespecial <init> : (DDD)V
    //   787: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   790: iload_2
    //   791: ifeq -> 904
    //   794: iconst_1
    //   795: istore #4
    //   797: dload #7
    //   799: dconst_0
    //   800: dcmpl
    //   801: ifeq -> 839
    //   804: dload #7
    //   806: aload #28
    //   808: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   811: ldc 'NameRanged'
    //   813: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   816: dcmpl
    //   817: ifeq -> 462
    //   820: dload #7
    //   822: aload #28
    //   824: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   827: ldc 'NameRanged_ranged'
    //   829: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   832: dcmpl
    //   833: ifne -> 839
    //   836: goto -> 462
    //   839: dload #13
    //   841: dconst_0
    //   842: dcmpl
    //   843: ifeq -> 881
    //   846: dload #13
    //   848: aload #28
    //   850: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   853: ldc 'NameRanged_ranged'
    //   855: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   858: dcmpl
    //   859: ifeq -> 462
    //   862: dload #13
    //   864: aload #28
    //   866: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   869: ldc 'NameRanged'
    //   871: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   874: dcmpl
    //   875: ifne -> 881
    //   878: goto -> 462
    //   881: aload_1
    //   882: aload #28
    //   884: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)D
    //   887: dstore #23
    //   889: dload #23
    //   891: dload #21
    //   893: ldc2_w 0.25
    //   896: dmul
    //   897: dcmpl
    //   898: ifle -> 904
    //   901: goto -> 462
    //   904: iload #4
    //   906: ifeq -> 1050
    //   909: aload #28
    //   911: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   914: ldc 'Stop'
    //   916: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   919: ifne -> 933
    //   922: aload #28
    //   924: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   927: ldc 'Stop'
    //   929: iconst_1
    //   930: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   933: iload_3
    //   934: ifeq -> 1042
    //   937: aload #28
    //   939: aload #28
    //   941: invokevirtual m_146909_ : ()F
    //   944: invokevirtual m_146926_ : (F)V
    //   947: aload #28
    //   949: aload #28
    //   951: invokevirtual m_146908_ : ()F
    //   954: invokevirtual m_146922_ : (F)V
    //   957: aload #28
    //   959: new net/minecraft/world/phys/Vec3
    //   962: dup
    //   963: aload #28
    //   965: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   968: getfield f_82479_ : D
    //   971: ldc2_w 1.0E-5
    //   974: dmul
    //   975: aload #28
    //   977: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   980: getfield f_82480_ : D
    //   983: ldc2_w 1.0E-5
    //   986: dmul
    //   987: aload #28
    //   989: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   992: getfield f_82481_ : D
    //   995: ldc2_w 1.0E-5
    //   998: dmul
    //   999: invokespecial <init> : (DDD)V
    //   1002: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1005: aload #28
    //   1007: fconst_0
    //   1008: putfield f_19789_ : F
    //   1011: aload #28
    //   1013: instanceof net/minecraft/world/entity/projectile/Arrow
    //   1016: ifne -> 1027
    //   1019: aload #28
    //   1021: instanceof net/minecraft/world/entity/projectile/SpectralArrow
    //   1024: ifeq -> 1050
    //   1027: aload #28
    //   1029: iconst_1
    //   1030: putfield f_19812_ : Z
    //   1033: aload #28
    //   1035: iconst_1
    //   1036: putfield f_19864_ : Z
    //   1039: goto -> 1050
    //   1042: aload #28
    //   1044: getstatic net/minecraft/world/phys/Vec3.f_82478_ : Lnet/minecraft/world/phys/Vec3;
    //   1047: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1050: goto -> 462
    //   1053: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #24	-> 0
    //   #25	-> 4
    //   #26	-> 5
    //   #27	-> 7
    //   #28	-> 9
    //   #29	-> 12
    //   #30	-> 15
    //   #31	-> 18
    //   #32	-> 21
    //   #33	-> 24
    //   #34	-> 27
    //   #35	-> 30
    //   #36	-> 33
    //   #37	-> 36
    //   #38	-> 39
    //   #39	-> 42
    //   #40	-> 100
    //   #41	-> 144
    //   #42	-> 198
    //   #43	-> 211
    //   #44	-> 226
    //   #46	-> 227
    //   #47	-> 234
    //   #48	-> 264
    //   #49	-> 267
    //   #50	-> 284
    //   #51	-> 297
    //   #52	-> 313
    //   #53	-> 326
    //   #54	-> 341
    //   #59	-> 342
    //   #60	-> 353
    //   #61	-> 364
    //   #63	-> 387
    //   #64	-> 418
    //   #65	-> 453
    //   #66	-> 484
    //   #67	-> 490
    //   #69	-> 493
    //   #70	-> 496
    //   #71	-> 502
    //   #72	-> 549
    //   #73	-> 556
    //   #74	-> 590
    //   #75	-> 602
    //   #76	-> 626
    //   #77	-> 638
    //   #78	-> 645
    //   #79	-> 689
    //   #80	-> 697
    //   #81	-> 709
    //   #83	-> 715
    //   #84	-> 722
    //   #85	-> 733
    //   #91	-> 790
    //   #92	-> 794
    //   #93	-> 797
    //   #94	-> 804
    //   #95	-> 836
    //   #98	-> 839
    //   #99	-> 846
    //   #100	-> 878
    //   #103	-> 881
    //   #104	-> 889
    //   #105	-> 901
    //   #108	-> 904
    //   #109	-> 909
    //   #110	-> 922
    //   #112	-> 933
    //   #113	-> 937
    //   #114	-> 947
    //   #115	-> 957
    //   #116	-> 1005
    //   #117	-> 1011
    //   #118	-> 1027
    //   #119	-> 1033
    //   #122	-> 1042
    //   #125	-> 1050
    //   #127	-> 1053
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   55	37	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   127	17	26	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   157	37	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   211	15	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   247	17	26	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   326	15	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   267	75	27	pVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
    //   575	10	30	_traceableEntity	Lnet/minecraft/world/entity/TraceableEntity;
    //   556	494	29	vel	Lnet/minecraft/world/phys/Vec3;
    //   484	566	28	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   418	635	25	_center	Lnet/minecraft/world/phys/Vec3;
    //   453	600	26	_entfound	Ljava/util/List;
    //   0	1054	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1054	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1047	2	isRangedAmmo	Z
    //   9	1045	3	isProjectile	Z
    //   12	1042	4	logic_infinity	Z
    //   15	1039	5	dx	D
    //   18	1036	7	myNameRangedRanged	D
    //   21	1033	9	dy	D
    //   24	1030	11	dz	D
    //   27	1027	13	myNameRanged	D
    //   30	1024	15	velocity	D
    //   33	1021	17	T1	D
    //   36	1018	19	T2	D
    //   39	1015	21	infinity_radius	D
    //   42	1012	23	distance	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   453	600	26	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\InfinityActiveTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */