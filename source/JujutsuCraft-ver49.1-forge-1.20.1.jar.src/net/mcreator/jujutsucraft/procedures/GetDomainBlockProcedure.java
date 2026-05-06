package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class GetDomainBlockProcedure {
  public static void execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_1
    //   7: ldc ''
    //   9: astore_2
    //   10: ldc ''
    //   12: astore_3
    //   13: ldc ''
    //   15: astore #4
    //   17: dconst_0
    //   18: dstore #5
    //   20: dconst_0
    //   21: dstore #7
    //   23: aload_0
    //   24: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   27: ldc 'select'
    //   29: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   32: dconst_0
    //   33: dcmpl
    //   34: ifle -> 49
    //   37: aload_0
    //   38: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   41: ldc 'select'
    //   43: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   46: goto -> 58
    //   49: aload_0
    //   50: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   53: ldc 'skill_domain'
    //   55: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   58: dstore #5
    //   60: aload_0
    //   61: instanceof net/minecraft/world/entity/LivingEntity
    //   64: ifeq -> 145
    //   67: aload_0
    //   68: checkcast net/minecraft/world/entity/LivingEntity
    //   71: astore #10
    //   73: aload #10
    //   75: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   78: invokevirtual get : ()Ljava/lang/Object;
    //   81: checkcast net/minecraft/world/effect/MobEffect
    //   84: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   87: ifeq -> 145
    //   90: aload_0
    //   91: instanceof net/minecraft/world/entity/LivingEntity
    //   94: ifeq -> 141
    //   97: aload_0
    //   98: checkcast net/minecraft/world/entity/LivingEntity
    //   101: astore #9
    //   103: aload #9
    //   105: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   108: invokevirtual get : ()Ljava/lang/Object;
    //   111: checkcast net/minecraft/world/effect/MobEffect
    //   114: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   117: ifeq -> 141
    //   120: aload #9
    //   122: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   125: invokevirtual get : ()Ljava/lang/Object;
    //   128: checkcast net/minecraft/world/effect/MobEffect
    //   131: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   134: invokevirtual m_19564_ : ()I
    //   137: i2d
    //   138: goto -> 154
    //   141: dconst_0
    //   142: goto -> 154
    //   145: aload_0
    //   146: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   149: ldc 'cnt2'
    //   151: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   154: dstore #7
    //   156: ldc 'jujutsucraft:jujutsu_barrier'
    //   158: astore_2
    //   159: ldc 'jujutsucraft:block_universe'
    //   161: astore_3
    //   162: ldc 'jujutsucraft:block_universe'
    //   164: astore #4
    //   166: dload #5
    //   168: ldc2_w 10.0
    //   171: dcmpg
    //   172: ifgt -> 353
    //   175: dload #5
    //   177: dconst_1
    //   178: dcmpl
    //   179: ifne -> 192
    //   182: ldc 'jujutsucraft:domain_bone'
    //   184: astore_3
    //   185: ldc 'jujutsucraft:block_red'
    //   187: astore #4
    //   189: goto -> 940
    //   192: dload #5
    //   194: ldc2_w 2.0
    //   197: dcmpl
    //   198: ifne -> 211
    //   201: ldc 'jujutsucraft:block_universe'
    //   203: astore_3
    //   204: ldc 'jujutsucraft:block_universe'
    //   206: astore #4
    //   208: goto -> 940
    //   211: dload #5
    //   213: ldc2_w 3.0
    //   216: dcmpl
    //   217: ifne -> 226
    //   220: ldc 'jujutsucraft:domain_blue_sky'
    //   222: astore_3
    //   223: goto -> 940
    //   226: dload #5
    //   228: ldc2_w 4.0
    //   231: dcmpl
    //   232: ifne -> 245
    //   235: ldc 'jujutsucraft:coffinofthe_ironmountain_1'
    //   237: astore_3
    //   238: ldc 'jujutsucraft:coffinofthe_ironmountain_2'
    //   240: astore #4
    //   242: goto -> 940
    //   245: dload #5
    //   247: ldc2_w 5.0
    //   250: dcmpl
    //   251: ifne -> 261
    //   254: ldc 'jujutsucraft:block_gravel'
    //   256: astore #4
    //   258: goto -> 940
    //   261: dload #5
    //   263: ldc2_w 6.0
    //   266: dcmpl
    //   267: ifne -> 280
    //   270: ldc 'jujutsucraft:block_universe'
    //   272: astore_3
    //   273: ldc 'jujutsucraft:block_universe'
    //   275: astore #4
    //   277: goto -> 940
    //   280: dload #5
    //   282: ldc2_w 7.0
    //   285: dcmpl
    //   286: ifne -> 299
    //   289: ldc 'jujutsucraft:domain_cloud'
    //   291: astore_3
    //   292: ldc 'jujutsucraft:domain_cloud'
    //   294: astore #4
    //   296: goto -> 940
    //   299: dload #5
    //   301: ldc2_w 8.0
    //   304: dcmpl
    //   305: ifne -> 318
    //   308: ldc 'jujutsucraft:domain_blue_sky'
    //   310: astore_3
    //   311: ldc 'jujutsucraft:domain_sand'
    //   313: astore #4
    //   315: goto -> 940
    //   318: dload #5
    //   320: ldc2_w 9.0
    //   323: dcmpl
    //   324: ifne -> 334
    //   327: ldc 'jujutsucraft:domain_sand'
    //   329: astore #4
    //   331: goto -> 940
    //   334: dload #5
    //   336: ldc2_w 10.0
    //   339: dcmpl
    //   340: ifne -> 940
    //   343: ldc 'jujutsucraft:domain_blood'
    //   345: astore_3
    //   346: ldc 'jujutsucraft:domain_blood'
    //   348: astore #4
    //   350: goto -> 940
    //   353: dload #5
    //   355: ldc2_w 20.0
    //   358: dcmpg
    //   359: ifgt -> 503
    //   362: dload #5
    //   364: ldc2_w 11.0
    //   367: dcmpl
    //   368: ifne -> 381
    //   371: ldc 'jujutsucraft:domain_cloud'
    //   373: astore_3
    //   374: ldc 'jujutsucraft:domain_podzol'
    //   376: astore #4
    //   378: goto -> 940
    //   381: dload #5
    //   383: ldc2_w 12.0
    //   386: dcmpl
    //   387: ifne -> 400
    //   390: ldc 'jujutsucraft:block_red'
    //   392: astore_3
    //   393: ldc 'jujutsucraft:domain_sand'
    //   395: astore #4
    //   397: goto -> 940
    //   400: dload #5
    //   402: ldc2_w 13.0
    //   405: dcmpl
    //   406: ifne -> 416
    //   409: ldc 'jujutsucraft:domain_stone_bricks'
    //   411: astore #4
    //   413: goto -> 940
    //   416: dload #5
    //   418: ldc2_w 14.0
    //   421: dcmpl
    //   422: ifne -> 435
    //   425: ldc 'jujutsucraft:domain_blue_sky'
    //   427: astore_3
    //   428: ldc 'jujutsucraft:domain_flower'
    //   430: astore #4
    //   432: goto -> 940
    //   435: dload #5
    //   437: ldc2_w 15.0
    //   440: dcmpl
    //   441: ifne -> 450
    //   444: ldc 'jujutsucraft:domain_bone'
    //   446: astore_3
    //   447: goto -> 940
    //   450: dload #5
    //   452: ldc2_w 16.0
    //   455: dcmpl
    //   456: ifne -> 465
    //   459: ldc 'jujutsucraft:block_universe'
    //   461: astore_3
    //   462: goto -> 940
    //   465: dload #5
    //   467: ldc2_w 18.0
    //   470: dcmpl
    //   471: ifne -> 484
    //   474: ldc 'jujutsucraft:domain_blood'
    //   476: astore_3
    //   477: ldc 'jujutsucraft:block_red'
    //   479: astore #4
    //   481: goto -> 940
    //   484: dload #5
    //   486: ldc2_w 20.0
    //   489: dcmpl
    //   490: ifne -> 940
    //   493: ldc 'jujutsucraft:domain_flower'
    //   495: astore_3
    //   496: ldc 'jujutsucraft:domain_blue_sky'
    //   498: astore #4
    //   500: goto -> 940
    //   503: dload #5
    //   505: ldc2_w 30.0
    //   508: dcmpg
    //   509: ifgt -> 671
    //   512: dload #5
    //   514: ldc2_w 21.0
    //   517: dcmpl
    //   518: ifne -> 531
    //   521: ldc 'jujutsucraft:domain_cloud'
    //   523: astore_3
    //   524: ldc 'jujutsucraft:domain_podzol'
    //   526: astore #4
    //   528: goto -> 940
    //   531: dload #5
    //   533: ldc2_w 22.0
    //   536: dcmpl
    //   537: ifne -> 547
    //   540: ldc 'jujutsucraft:block_universe'
    //   542: astore #4
    //   544: goto -> 940
    //   547: dload #5
    //   549: ldc2_w 23.0
    //   552: dcmpl
    //   553: ifne -> 566
    //   556: ldc 'jujutsucraft:domain_bone'
    //   558: astore_3
    //   559: ldc 'jujutsucraft:block_red'
    //   561: astore #4
    //   563: goto -> 940
    //   566: dload #5
    //   568: ldc2_w 24.0
    //   571: dcmpl
    //   572: ifne -> 585
    //   575: ldc 'jujutsucraft:domain_ice'
    //   577: astore_3
    //   578: ldc 'jujutsucraft:domain_ice'
    //   580: astore #4
    //   582: goto -> 940
    //   585: dload #5
    //   587: ldc2_w 25.0
    //   590: dcmpl
    //   591: ifne -> 601
    //   594: ldc 'jujutsucraft:block_gravel'
    //   596: astore #4
    //   598: goto -> 940
    //   601: dload #5
    //   603: ldc2_w 26.0
    //   606: dcmpl
    //   607: ifne -> 617
    //   610: ldc 'jujutsucraft:block_gravel'
    //   612: astore #4
    //   614: goto -> 940
    //   617: dload #5
    //   619: ldc2_w 27.0
    //   622: dcmpl
    //   623: ifne -> 633
    //   626: ldc 'jujutsucraft:domain_planks'
    //   628: astore #4
    //   630: goto -> 940
    //   633: dload #5
    //   635: ldc2_w 28.0
    //   638: dcmpl
    //   639: ifne -> 652
    //   642: ldc 'jujutsucraft:domain_blue_sky'
    //   644: astore_3
    //   645: ldc 'jujutsucraft:domain_cloud'
    //   647: astore #4
    //   649: goto -> 940
    //   652: dload #5
    //   654: ldc2_w 29.0
    //   657: dcmpl
    //   658: ifne -> 940
    //   661: ldc 'jujutsucraft:domain_white'
    //   663: astore_3
    //   664: ldc 'jujutsucraft:domain_white'
    //   666: astore #4
    //   668: goto -> 940
    //   671: dload #5
    //   673: ldc2_w 40.0
    //   676: dcmpg
    //   677: ifgt -> 839
    //   680: dload #5
    //   682: ldc2_w 32.0
    //   685: dcmpl
    //   686: ifne -> 699
    //   689: ldc 'jujutsucraft:domain_sand'
    //   691: astore_3
    //   692: ldc 'jujutsucraft:domain_sand'
    //   694: astore #4
    //   696: goto -> 940
    //   699: dload #5
    //   701: ldc2_w 33.0
    //   704: dcmpl
    //   705: ifne -> 718
    //   708: ldc 'jujutsucraft:block_red'
    //   710: astore_3
    //   711: ldc 'jujutsucraft:domain_planks'
    //   713: astore #4
    //   715: goto -> 940
    //   718: dload #5
    //   720: ldc2_w 34.0
    //   723: dcmpl
    //   724: ifne -> 734
    //   727: ldc 'jujutsucraft:domain_podzol'
    //   729: astore #4
    //   731: goto -> 940
    //   734: dload #5
    //   736: ldc2_w 35.0
    //   739: dcmpl
    //   740: ifne -> 753
    //   743: ldc 'jujutsucraft:domain_blood'
    //   745: astore_3
    //   746: ldc 'jujutsucraft:domain_sand'
    //   748: astore #4
    //   750: goto -> 940
    //   753: dload #5
    //   755: ldc2_w 36.0
    //   758: dcmpl
    //   759: ifne -> 769
    //   762: ldc 'jujutsucraft:domain_cloud'
    //   764: astore #4
    //   766: goto -> 940
    //   769: dload #5
    //   771: ldc2_w 37.0
    //   774: dcmpl
    //   775: ifne -> 785
    //   778: ldc 'jujutsucraft:block_red'
    //   780: astore #4
    //   782: goto -> 940
    //   785: dload #5
    //   787: ldc2_w 38.0
    //   790: dcmpl
    //   791: ifne -> 804
    //   794: ldc 'jujutsucraft:domain_blue_sky'
    //   796: astore_3
    //   797: ldc 'jujutsucraft:domain_blue_sky'
    //   799: astore #4
    //   801: goto -> 940
    //   804: dload #5
    //   806: ldc2_w 39.0
    //   809: dcmpl
    //   810: ifne -> 823
    //   813: ldc 'jujutsucraft:domain_white'
    //   815: astore_3
    //   816: ldc 'jujutsucraft:domain_white'
    //   818: astore #4
    //   820: goto -> 940
    //   823: dload #5
    //   825: ldc2_w 40.0
    //   828: dcmpl
    //   829: ifne -> 940
    //   832: ldc 'jujutsucraft:domain_dark_stone'
    //   834: astore #4
    //   836: goto -> 940
    //   839: dload #5
    //   841: ldc2_w 50.0
    //   844: dcmpg
    //   845: ifgt -> 940
    //   848: dload #5
    //   850: ldc2_w 43.0
    //   853: dcmpl
    //   854: ifne -> 867
    //   857: ldc 'jujutsucraft:domain_dark_stone'
    //   859: astore #4
    //   861: ldc 'jujutsucraft:domain_dark_stone'
    //   863: astore_3
    //   864: goto -> 940
    //   867: dload #5
    //   869: ldc2_w 44.0
    //   872: dcmpl
    //   873: ifne -> 886
    //   876: ldc 'jujutsucraft:domain_white'
    //   878: astore #4
    //   880: ldc 'jujutsucraft:domain_white'
    //   882: astore_3
    //   883: goto -> 940
    //   886: dload #5
    //   888: ldc2_w 45.0
    //   891: dcmpl
    //   892: ifne -> 905
    //   895: ldc 'jujutsucraft:domain_block_red'
    //   897: astore #4
    //   899: ldc 'jujutsucraft:domain_blood'
    //   901: astore_3
    //   902: goto -> 940
    //   905: dload #5
    //   907: ldc2_w 46.0
    //   910: dcmpl
    //   911: ifne -> 924
    //   914: ldc 'jujutsucraft:domain_blood'
    //   916: astore_3
    //   917: ldc 'jujutsucraft:domain_blood'
    //   919: astore #4
    //   921: goto -> 940
    //   924: dload #5
    //   926: ldc2_w 47.0
    //   929: dcmpl
    //   930: ifne -> 940
    //   933: ldc 'jujutsucraft:domain_cloud'
    //   935: astore_3
    //   936: ldc 'jujutsucraft:coffinofthe_ironmountain_1'
    //   938: astore #4
    //   940: dload #7
    //   942: dconst_0
    //   943: dcmpl
    //   944: ifle -> 981
    //   947: aload_0
    //   948: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   951: ldc 'Failed'
    //   953: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   956: ifne -> 972
    //   959: ldc 'minecraft:air'
    //   961: astore_2
    //   962: ldc 'minecraft:air'
    //   964: astore_3
    //   965: ldc 'minecraft:air'
    //   967: astore #4
    //   969: goto -> 1018
    //   972: ldc ''
    //   974: astore_2
    //   975: ldc ''
    //   977: astore_3
    //   978: goto -> 1018
    //   981: dload #7
    //   983: dconst_0
    //   984: dcmpg
    //   985: ifge -> 1018
    //   988: aload_0
    //   989: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   992: ldc 'Failed'
    //   994: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   997: ifne -> 1018
    //   1000: aload_0
    //   1001: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1004: ldc 'Cover'
    //   1006: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1009: ifne -> 1018
    //   1012: ldc ''
    //   1014: astore_2
    //   1015: ldc ''
    //   1017: astore_3
    //   1018: aload_0
    //   1019: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1022: ldc 'domain_outside'
    //   1024: aload_2
    //   1025: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1028: aload_0
    //   1029: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1032: ldc 'domain_inside'
    //   1034: aload_3
    //   1035: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1038: aload_0
    //   1039: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1042: ldc 'domain_floor'
    //   1044: aload #4
    //   1046: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1049: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #10	-> 0
    //   #11	-> 4
    //   #12	-> 5
    //   #13	-> 7
    //   #14	-> 10
    //   #15	-> 13
    //   #16	-> 17
    //   #17	-> 20
    //   #18	-> 23
    //   #19	-> 60
    //   #20	-> 90
    //   #21	-> 145
    //   #22	-> 156
    //   #23	-> 159
    //   #24	-> 162
    //   #25	-> 166
    //   #26	-> 175
    //   #27	-> 182
    //   #28	-> 185
    //   #29	-> 192
    //   #30	-> 201
    //   #31	-> 204
    //   #32	-> 211
    //   #33	-> 220
    //   #34	-> 226
    //   #35	-> 235
    //   #36	-> 238
    //   #37	-> 245
    //   #38	-> 254
    //   #39	-> 261
    //   #40	-> 270
    //   #41	-> 273
    //   #42	-> 280
    //   #43	-> 289
    //   #44	-> 292
    //   #45	-> 299
    //   #46	-> 308
    //   #47	-> 311
    //   #48	-> 318
    //   #49	-> 327
    //   #50	-> 334
    //   #51	-> 343
    //   #52	-> 346
    //   #54	-> 353
    //   #55	-> 362
    //   #56	-> 371
    //   #57	-> 374
    //   #58	-> 381
    //   #59	-> 390
    //   #60	-> 393
    //   #61	-> 400
    //   #62	-> 409
    //   #63	-> 416
    //   #64	-> 425
    //   #65	-> 428
    //   #66	-> 435
    //   #67	-> 444
    //   #68	-> 450
    //   #69	-> 459
    //   #70	-> 465
    //   #71	-> 474
    //   #72	-> 477
    //   #73	-> 484
    //   #74	-> 493
    //   #75	-> 496
    //   #77	-> 503
    //   #78	-> 512
    //   #79	-> 521
    //   #80	-> 524
    //   #81	-> 531
    //   #82	-> 540
    //   #83	-> 547
    //   #84	-> 556
    //   #85	-> 559
    //   #86	-> 566
    //   #87	-> 575
    //   #88	-> 578
    //   #89	-> 585
    //   #90	-> 594
    //   #91	-> 601
    //   #92	-> 610
    //   #93	-> 617
    //   #94	-> 626
    //   #95	-> 633
    //   #96	-> 642
    //   #97	-> 645
    //   #98	-> 652
    //   #99	-> 661
    //   #100	-> 664
    //   #102	-> 671
    //   #103	-> 680
    //   #104	-> 689
    //   #105	-> 692
    //   #106	-> 699
    //   #107	-> 708
    //   #108	-> 711
    //   #109	-> 718
    //   #110	-> 727
    //   #111	-> 734
    //   #112	-> 743
    //   #113	-> 746
    //   #114	-> 753
    //   #115	-> 762
    //   #116	-> 769
    //   #117	-> 778
    //   #118	-> 785
    //   #119	-> 794
    //   #120	-> 797
    //   #121	-> 804
    //   #122	-> 813
    //   #123	-> 816
    //   #124	-> 823
    //   #125	-> 832
    //   #127	-> 839
    //   #128	-> 848
    //   #129	-> 857
    //   #130	-> 861
    //   #131	-> 867
    //   #132	-> 876
    //   #133	-> 880
    //   #134	-> 886
    //   #135	-> 895
    //   #136	-> 899
    //   #137	-> 905
    //   #138	-> 914
    //   #139	-> 917
    //   #140	-> 924
    //   #141	-> 933
    //   #142	-> 936
    //   #145	-> 940
    //   #146	-> 947
    //   #147	-> 959
    //   #148	-> 962
    //   #149	-> 965
    //   #151	-> 972
    //   #152	-> 975
    //   #154	-> 981
    //   #155	-> 988
    //   #156	-> 1012
    //   #157	-> 1015
    //   #160	-> 1018
    //   #161	-> 1028
    //   #162	-> 1038
    //   #163	-> 1049
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   103	38	9	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   73	72	10	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1050	0	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1043	1	noBarrier	Z
    //   10	1040	2	outside	Ljava/lang/String;
    //   13	1037	3	inside	Ljava/lang/String;
    //   17	1033	4	floor	Ljava/lang/String;
    //   20	1030	5	domain_num	D
    //   23	1027	7	close_type	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GetDomainBlockProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */