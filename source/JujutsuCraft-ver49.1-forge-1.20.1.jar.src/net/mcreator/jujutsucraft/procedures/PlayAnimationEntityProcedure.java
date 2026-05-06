/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.world.damagesource.DamageSource;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraftforge.event.entity.living.LivingAttackEvent;
/*    */ import net.minecraftforge.eventbus.api.Event;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class PlayAnimationEntityProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onEntityAttacked(LivingAttackEvent event) {
/* 25 */     if (event != null && event.getEntity() != null) {
/* 26 */       execute((Event)event, event.getSource(), (Entity)event.getEntity());
/*    */     }
/*    */   }
/*    */   
/*    */   public static void execute(DamageSource damagesource, Entity entity) {
/* 31 */     execute(null, damagesource, entity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, DamageSource damagesource, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload_1
/*    */     //   1: ifnull -> 8
/*    */     //   4: aload_2
/*    */     //   5: ifnonnull -> 9
/*    */     //   8: return
/*    */     //   9: iconst_0
/*    */     //   10: istore_3
/*    */     //   11: dconst_0
/*    */     //   12: dstore #4
/*    */     //   14: dconst_0
/*    */     //   15: dstore #6
/*    */     //   17: dconst_0
/*    */     //   18: dstore #8
/*    */     //   20: dconst_0
/*    */     //   21: dstore #10
/*    */     //   23: ldc ''
/*    */     //   25: astore #12
/*    */     //   27: ldc ''
/*    */     //   29: astore #13
/*    */     //   31: aload_1
/*    */     //   32: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   35: new net/minecraft/resources/ResourceLocation
/*    */     //   38: dup
/*    */     //   39: ldc 'jujutsucraft:start_animation'
/*    */     //   41: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   44: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
/*    */     //   47: invokevirtual m_276093_ : (Lnet/minecraft/resources/ResourceKey;)Z
/*    */     //   50: ifeq -> 1636
/*    */     //   53: aload_2
/*    */     //   54: instanceof software/bernie/geckolib/animatable/GeoEntity
/*    */     //   57: ifeq -> 1636
/*    */     //   60: aload_2
/*    */     //   61: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   64: ifeq -> 1636
/*    */     //   67: aload_2
/*    */     //   68: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   71: astore #14
/*    */     //   73: aload #14
/*    */     //   75: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   78: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   81: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   84: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   87: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   90: ifeq -> 1636
/*    */     //   93: aload_2
/*    */     //   94: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   97: ifeq -> 146
/*    */     //   100: aload_2
/*    */     //   101: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   104: astore #15
/*    */     //   106: aload #15
/*    */     //   108: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   111: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   114: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   117: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   120: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   123: ifeq -> 146
/*    */     //   126: aload #15
/*    */     //   128: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   131: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   134: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   137: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   140: invokevirtual m_22115_ : ()D
/*    */     //   143: goto -> 147
/*    */     //   146: dconst_0
/*    */     //   147: dstore #8
/*    */     //   149: aload_2
/*    */     //   150: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   153: ifeq -> 202
/*    */     //   156: aload_2
/*    */     //   157: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   160: astore #15
/*    */     //   162: aload #15
/*    */     //   164: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   167: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   170: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   173: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   176: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   179: ifeq -> 202
/*    */     //   182: aload #15
/*    */     //   184: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   187: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   190: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   193: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   196: invokevirtual m_22115_ : ()D
/*    */     //   199: goto -> 203
/*    */     //   202: dconst_0
/*    */     //   203: dstore #4
/*    */     //   205: dload #8
/*    */     //   207: dload #8
/*    */     //   209: ldc2_w -50.0
/*    */     //   212: dcmpg
/*    */     //   213: ifgt -> 230
/*    */     //   216: dload #8
/*    */     //   218: ldc2_w -100.0
/*    */     //   221: dcmpl
/*    */     //   222: iflt -> 230
/*    */     //   225: bipush #100
/*    */     //   227: goto -> 231
/*    */     //   230: iconst_0
/*    */     //   231: i2d
/*    */     //   232: dadd
/*    */     //   233: dstore #8
/*    */     //   235: dload #8
/*    */     //   237: dconst_0
/*    */     //   238: dcmpl
/*    */     //   239: iflt -> 251
/*    */     //   242: dload #8
/*    */     //   244: ldc2_w 100.0
/*    */     //   247: drem
/*    */     //   248: goto -> 254
/*    */     //   251: ldc2_w 100.0
/*    */     //   254: dstore #6
/*    */     //   256: aload_2
/*    */     //   257: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   260: istore_3
/*    */     //   261: aload_2
/*    */     //   262: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Ljava/lang/String;
/*    */     //   265: astore #13
/*    */     //   267: aload #13
/*    */     //   269: ldc '_right'
/*    */     //   271: invokevirtual contains : (Ljava/lang/CharSequence;)Z
/*    */     //   274: ifeq -> 284
/*    */     //   277: ldc 'left'
/*    */     //   279: astore #13
/*    */     //   281: goto -> 320
/*    */     //   284: aload #13
/*    */     //   286: ldc '_left'
/*    */     //   288: invokevirtual contains : (Ljava/lang/CharSequence;)Z
/*    */     //   291: ifeq -> 301
/*    */     //   294: ldc 'right'
/*    */     //   296: astore #13
/*    */     //   298: goto -> 320
/*    */     //   301: invokestatic random : ()D
/*    */     //   304: ldc2_w 0.5
/*    */     //   307: dcmpl
/*    */     //   308: ifle -> 316
/*    */     //   311: ldc 'right'
/*    */     //   313: goto -> 318
/*    */     //   316: ldc 'left'
/*    */     //   318: astore #13
/*    */     //   320: dload #6
/*    */     //   322: dconst_0
/*    */     //   323: dcmpl
/*    */     //   324: iflt -> 662
/*    */     //   327: dload #6
/*    */     //   329: ldc2_w 4.0
/*    */     //   332: dcmpg
/*    */     //   333: ifgt -> 662
/*    */     //   336: iload_3
/*    */     //   337: ifeq -> 410
/*    */     //   340: dload #4
/*    */     //   342: dconst_0
/*    */     //   343: dcmpl
/*    */     //   344: ifle -> 410
/*    */     //   347: dload #4
/*    */     //   349: dconst_1
/*    */     //   350: dcmpl
/*    */     //   351: ifeq -> 372
/*    */     //   354: dload #4
/*    */     //   356: ldc2_w 2.0
/*    */     //   359: dcmpl
/*    */     //   360: ifeq -> 372
/*    */     //   363: dload #4
/*    */     //   365: ldc2_w 3.0
/*    */     //   368: dcmpl
/*    */     //   369: ifne -> 379
/*    */     //   372: ldc 'right'
/*    */     //   374: astore #13
/*    */     //   376: goto -> 410
/*    */     //   379: dload #4
/*    */     //   381: ldc2_w 4.0
/*    */     //   384: dcmpl
/*    */     //   385: ifeq -> 406
/*    */     //   388: dload #4
/*    */     //   390: ldc2_w 5.0
/*    */     //   393: dcmpl
/*    */     //   394: ifeq -> 406
/*    */     //   397: dload #4
/*    */     //   399: ldc2_w 6.0
/*    */     //   402: dcmpl
/*    */     //   403: ifne -> 410
/*    */     //   406: ldc 'left'
/*    */     //   408: astore #13
/*    */     //   410: dload #6
/*    */     //   412: dconst_0
/*    */     //   413: dcmpl
/*    */     //   414: ifeq -> 435
/*    */     //   417: dload #6
/*    */     //   419: ldc2_w 2.0
/*    */     //   422: dcmpl
/*    */     //   423: ifeq -> 435
/*    */     //   426: dload #6
/*    */     //   428: ldc2_w 3.0
/*    */     //   431: dcmpl
/*    */     //   432: ifne -> 496
/*    */     //   435: iload_3
/*    */     //   436: ifeq -> 451
/*    */     //   439: aload #13
/*    */     //   441: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   446: astore #12
/*    */     //   448: goto -> 1504
/*    */     //   451: invokestatic random : ()D
/*    */     //   454: ldc2_w 0.25
/*    */     //   457: dcmpg
/*    */     //   458: iflt -> 477
/*    */     //   461: dload #4
/*    */     //   463: dconst_0
/*    */     //   464: dcmpl
/*    */     //   465: ifle -> 482
/*    */     //   468: dload #4
/*    */     //   470: ldc2_w 100.0
/*    */     //   473: dcmpg
/*    */     //   474: ifge -> 482
/*    */     //   477: ldc 'punch_'
/*    */     //   479: goto -> 484
/*    */     //   482: ldc 'kick_'
/*    */     //   484: aload #13
/*    */     //   486: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
/*    */     //   491: astore #12
/*    */     //   493: goto -> 1504
/*    */     //   496: dload #6
/*    */     //   498: dconst_1
/*    */     //   499: dcmpl
/*    */     //   500: ifne -> 543
/*    */     //   503: iload_3
/*    */     //   504: ifeq -> 514
/*    */     //   507: ldc 'sword_to_right'
/*    */     //   509: astore #12
/*    */     //   511: goto -> 1504
/*    */     //   514: invokestatic random : ()D
/*    */     //   517: ldc2_w 0.25
/*    */     //   520: dcmpg
/*    */     //   521: ifge -> 529
/*    */     //   524: ldc 'punch_'
/*    */     //   526: goto -> 531
/*    */     //   529: ldc 'kick_'
/*    */     //   531: aload #13
/*    */     //   533: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
/*    */     //   538: astore #12
/*    */     //   540: goto -> 1504
/*    */     //   543: dload #6
/*    */     //   545: ldc2_w 4.0
/*    */     //   548: dcmpl
/*    */     //   549: ifne -> 1504
/*    */     //   552: dload #4
/*    */     //   554: dconst_0
/*    */     //   555: dcmpl
/*    */     //   556: ifne -> 575
/*    */     //   559: iload_3
/*    */     //   560: ifeq -> 568
/*    */     //   563: ldc 'sword_overhead'
/*    */     //   565: goto -> 570
/*    */     //   568: ldc 'punch_overhead'
/*    */     //   570: astore #12
/*    */     //   572: goto -> 1504
/*    */     //   575: dload #4
/*    */     //   577: dconst_1
/*    */     //   578: dcmpl
/*    */     //   579: ifne -> 598
/*    */     //   582: iload_3
/*    */     //   583: ifeq -> 591
/*    */     //   586: ldc 'sword_overhead2'
/*    */     //   588: goto -> 593
/*    */     //   591: ldc 'punch_overhead2'
/*    */     //   593: astore #12
/*    */     //   595: goto -> 1504
/*    */     //   598: dload #4
/*    */     //   600: ldc2_w 2.0
/*    */     //   603: dcmpl
/*    */     //   604: ifne -> 614
/*    */     //   607: ldc 'punch_overhead'
/*    */     //   609: astore #12
/*    */     //   611: goto -> 1504
/*    */     //   614: dload #4
/*    */     //   616: ldc2_w 3.0
/*    */     //   619: dcmpl
/*    */     //   620: ifne -> 630
/*    */     //   623: ldc 'punch_overhead2'
/*    */     //   625: astore #12
/*    */     //   627: goto -> 1504
/*    */     //   630: dload #4
/*    */     //   632: ldc2_w 4.0
/*    */     //   635: dcmpl
/*    */     //   636: ifne -> 646
/*    */     //   639: ldc 'sword_overhead'
/*    */     //   641: astore #12
/*    */     //   643: goto -> 1504
/*    */     //   646: dload #4
/*    */     //   648: ldc2_w 5.0
/*    */     //   651: dcmpl
/*    */     //   652: ifne -> 1504
/*    */     //   655: ldc 'sword_overhead2'
/*    */     //   657: astore #12
/*    */     //   659: goto -> 1504
/*    */     //   662: dload #6
/*    */     //   664: ldc2_w 20.0
/*    */     //   667: dcmpl
/*    */     //   668: ifne -> 694
/*    */     //   671: dload #8
/*    */     //   673: ldc2_w 220.0
/*    */     //   676: dcmpl
/*    */     //   677: ifne -> 687
/*    */     //   680: ldc 'red'
/*    */     //   682: astore #12
/*    */     //   684: goto -> 1504
/*    */     //   687: ldc 'domain_expansion1'
/*    */     //   689: astore #12
/*    */     //   691: goto -> 1504
/*    */     //   694: dload #8
/*    */     //   696: dconst_0
/*    */     //   697: dcmpg
/*    */     //   698: ifge -> 1339
/*    */     //   701: dload #8
/*    */     //   703: ldc2_w -10.0
/*    */     //   706: dcmpl
/*    */     //   707: iflt -> 1062
/*    */     //   710: dload #8
/*    */     //   712: ldc2_w -1.0
/*    */     //   715: dcmpl
/*    */     //   716: ifne -> 726
/*    */     //   719: ldc 'backstep'
/*    */     //   721: astore #12
/*    */     //   723: goto -> 808
/*    */     //   726: dload #8
/*    */     //   728: ldc2_w -2.0
/*    */     //   731: dcmpl
/*    */     //   732: ifne -> 742
/*    */     //   735: ldc 'death'
/*    */     //   737: astore #12
/*    */     //   739: goto -> 808
/*    */     //   742: dload #8
/*    */     //   744: ldc2_w -3.0
/*    */     //   747: dcmpl
/*    */     //   748: ifne -> 758
/*    */     //   751: ldc 'right_arm_up'
/*    */     //   753: astore #12
/*    */     //   755: goto -> 808
/*    */     //   758: dload #8
/*    */     //   760: ldc2_w -4.0
/*    */     //   763: dcmpl
/*    */     //   764: ifne -> 774
/*    */     //   767: ldc 'both_arm_front'
/*    */     //   769: astore #12
/*    */     //   771: goto -> 808
/*    */     //   774: dload #8
/*    */     //   776: ldc2_w -5.0
/*    */     //   779: dcmpl
/*    */     //   780: ifne -> 808
/*    */     //   783: dload #4
/*    */     //   785: dconst_0
/*    */     //   786: dcmpl
/*    */     //   787: ifne -> 797
/*    */     //   790: ldc 'sword_to_right'
/*    */     //   792: astore #12
/*    */     //   794: goto -> 808
/*    */     //   797: dload #4
/*    */     //   799: dconst_1
/*    */     //   800: dcmpl
/*    */     //   801: ifne -> 808
/*    */     //   804: ldc 'sword_to_left'
/*    */     //   806: astore #12
/*    */     //   808: dload #8
/*    */     //   810: ldc2_w -6.0
/*    */     //   813: dcmpl
/*    */     //   814: ifne -> 898
/*    */     //   817: dload #4
/*    */     //   819: dconst_0
/*    */     //   820: dcmpl
/*    */     //   821: ifne -> 836
/*    */     //   824: aload #13
/*    */     //   826: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   831: astore #12
/*    */     //   833: goto -> 1322
/*    */     //   836: dload #4
/*    */     //   838: dconst_1
/*    */     //   839: dcmpl
/*    */     //   840: ifne -> 850
/*    */     //   843: ldc 'kashimo_kick'
/*    */     //   845: astore #12
/*    */     //   847: goto -> 1322
/*    */     //   850: dload #4
/*    */     //   852: ldc2_w 2.0
/*    */     //   855: dcmpl
/*    */     //   856: ifne -> 866
/*    */     //   859: ldc 'kick_right'
/*    */     //   861: astore #12
/*    */     //   863: goto -> 1322
/*    */     //   866: dload #4
/*    */     //   868: ldc2_w 3.0
/*    */     //   871: dcmpl
/*    */     //   872: ifne -> 882
/*    */     //   875: ldc 'kick_left'
/*    */     //   877: astore #12
/*    */     //   879: goto -> 1322
/*    */     //   882: dload #4
/*    */     //   884: ldc2_w 4.0
/*    */     //   887: dcmpl
/*    */     //   888: ifne -> 1322
/*    */     //   891: ldc 'kick_rotate4'
/*    */     //   893: astore #12
/*    */     //   895: goto -> 1322
/*    */     //   898: dload #8
/*    */     //   900: ldc2_w -7.0
/*    */     //   903: dcmpl
/*    */     //   904: ifne -> 972
/*    */     //   907: dload #4
/*    */     //   909: dconst_0
/*    */     //   910: dcmpl
/*    */     //   911: ifne -> 926
/*    */     //   914: aload #13
/*    */     //   916: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   921: astore #12
/*    */     //   923: goto -> 1322
/*    */     //   926: dload #4
/*    */     //   928: dconst_1
/*    */     //   929: dcmpl
/*    */     //   930: ifne -> 940
/*    */     //   933: ldc 'combo1'
/*    */     //   935: astore #12
/*    */     //   937: goto -> 1322
/*    */     //   940: dload #4
/*    */     //   942: ldc2_w 2.0
/*    */     //   945: dcmpl
/*    */     //   946: ifne -> 956
/*    */     //   949: ldc 'combo2'
/*    */     //   951: astore #12
/*    */     //   953: goto -> 1322
/*    */     //   956: dload #4
/*    */     //   958: ldc2_w 3.0
/*    */     //   961: dcmpl
/*    */     //   962: ifne -> 1322
/*    */     //   965: ldc 'combo3'
/*    */     //   967: astore #12
/*    */     //   969: goto -> 1322
/*    */     //   972: dload #8
/*    */     //   974: ldc2_w -8.0
/*    */     //   977: dcmpl
/*    */     //   978: ifne -> 1028
/*    */     //   981: dload #4
/*    */     //   983: dconst_0
/*    */     //   984: dcmpl
/*    */     //   985: ifne -> 996
/*    */     //   988: ldc_w 'rotation'
/*    */     //   991: astore #12
/*    */     //   993: goto -> 1322
/*    */     //   996: dload #4
/*    */     //   998: dconst_1
/*    */     //   999: dcmpl
/*    */     //   1000: ifne -> 1011
/*    */     //   1003: ldc_w 'rotation2'
/*    */     //   1006: astore #12
/*    */     //   1008: goto -> 1322
/*    */     //   1011: dload #4
/*    */     //   1013: ldc2_w 2.0
/*    */     //   1016: dcmpl
/*    */     //   1017: ifne -> 1322
/*    */     //   1020: ldc_w 'ragnaraku2'
/*    */     //   1023: astore #12
/*    */     //   1025: goto -> 1322
/*    */     //   1028: dload #8
/*    */     //   1030: ldc2_w -9.0
/*    */     //   1033: dcmpl
/*    */     //   1034: ifne -> 1045
/*    */     //   1037: ldc_w 'guard'
/*    */     //   1040: astore #12
/*    */     //   1042: goto -> 1322
/*    */     //   1045: dload #8
/*    */     //   1047: ldc2_w -10.0
/*    */     //   1050: dcmpl
/*    */     //   1051: ifne -> 1322
/*    */     //   1054: ldc_w 'fall1'
/*    */     //   1057: astore #12
/*    */     //   1059: goto -> 1322
/*    */     //   1062: dload #8
/*    */     //   1064: ldc2_w -15.0
/*    */     //   1067: dcmpl
/*    */     //   1068: iflt -> 1090
/*    */     //   1071: dload #8
/*    */     //   1073: ldc2_w 16.0
/*    */     //   1076: dadd
/*    */     //   1077: invokestatic round : (D)J
/*    */     //   1080: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*    */     //   1085: astore #12
/*    */     //   1087: goto -> 1322
/*    */     //   1090: dload #8
/*    */     //   1092: ldc2_w -20.0
/*    */     //   1095: dcmpl
/*    */     //   1096: iflt -> 1275
/*    */     //   1099: dload #8
/*    */     //   1101: ldc2_w -16.0
/*    */     //   1104: dcmpl
/*    */     //   1105: ifne -> 1129
/*    */     //   1108: dload #4
/*    */     //   1110: dconst_0
/*    */     //   1111: dcmpl
/*    */     //   1112: ifne -> 1121
/*    */     //   1115: ldc_w 'simple_domain1'
/*    */     //   1118: goto -> 1124
/*    */     //   1121: ldc_w 'simple_domain2'
/*    */     //   1124: astore #12
/*    */     //   1126: goto -> 1322
/*    */     //   1129: dload #8
/*    */     //   1131: ldc2_w -17.0
/*    */     //   1134: dcmpl
/*    */     //   1135: ifne -> 1146
/*    */     //   1138: ldc_w 'clap'
/*    */     //   1141: astore #12
/*    */     //   1143: goto -> 1322
/*    */     //   1146: dload #8
/*    */     //   1148: ldc2_w -18.0
/*    */     //   1151: dcmpl
/*    */     //   1152: ifne -> 1163
/*    */     //   1155: ldc_w 'fly'
/*    */     //   1158: astore #12
/*    */     //   1160: goto -> 1322
/*    */     //   1163: dload #8
/*    */     //   1165: ldc2_w -19.0
/*    */     //   1168: dcmpl
/*    */     //   1169: ifne -> 1202
/*    */     //   1172: dload #4
/*    */     //   1174: dconst_0
/*    */     //   1175: dcmpl
/*    */     //   1176: ifne -> 1187
/*    */     //   1179: ldc_w 'breath1'
/*    */     //   1182: astore #12
/*    */     //   1184: goto -> 1322
/*    */     //   1187: dload #4
/*    */     //   1189: dconst_1
/*    */     //   1190: dcmpl
/*    */     //   1191: ifne -> 1322
/*    */     //   1194: ldc_w 'breath2'
/*    */     //   1197: astore #12
/*    */     //   1199: goto -> 1322
/*    */     //   1202: dload #8
/*    */     //   1204: ldc2_w -20.0
/*    */     //   1207: dcmpl
/*    */     //   1208: ifne -> 1322
/*    */     //   1211: dload #4
/*    */     //   1213: dconst_0
/*    */     //   1214: dcmpl
/*    */     //   1215: ifne -> 1226
/*    */     //   1218: ldc_w 'step_back'
/*    */     //   1221: astore #12
/*    */     //   1223: goto -> 1322
/*    */     //   1226: dload #4
/*    */     //   1228: dconst_1
/*    */     //   1229: dcmpl
/*    */     //   1230: ifne -> 1241
/*    */     //   1233: ldc_w 'step_right'
/*    */     //   1236: astore #12
/*    */     //   1238: goto -> 1322
/*    */     //   1241: dload #4
/*    */     //   1243: ldc2_w 2.0
/*    */     //   1246: dcmpl
/*    */     //   1247: ifne -> 1258
/*    */     //   1250: ldc_w 'step_left'
/*    */     //   1253: astore #12
/*    */     //   1255: goto -> 1322
/*    */     //   1258: dload #4
/*    */     //   1260: ldc2_w 3.0
/*    */     //   1263: dcmpl
/*    */     //   1264: ifne -> 1322
/*    */     //   1267: ldc_w 'step_front'
/*    */     //   1270: astore #12
/*    */     //   1272: goto -> 1322
/*    */     //   1275: dload #8
/*    */     //   1277: ldc2_w -25.0
/*    */     //   1280: dcmpl
/*    */     //   1281: iflt -> 1322
/*    */     //   1284: dload #8
/*    */     //   1286: ldc2_w -21.0
/*    */     //   1289: dcmpl
/*    */     //   1290: ifne -> 1301
/*    */     //   1293: ldc_w 'invisibility'
/*    */     //   1296: astore #12
/*    */     //   1298: goto -> 1322
/*    */     //   1301: dload #8
/*    */     //   1303: ldc2_w -22.0
/*    */     //   1306: dcmpl
/*    */     //   1307: ifne -> 1322
/*    */     //   1310: dload #4
/*    */     //   1312: dconst_1
/*    */     //   1313: dcmpl
/*    */     //   1314: ifne -> 1322
/*    */     //   1317: ldc_w 'swim_butterfly'
/*    */     //   1320: astore #12
/*    */     //   1322: dload #8
/*    */     //   1324: ldc2_w -49.0
/*    */     //   1327: dcmpl
/*    */     //   1328: ifne -> 1504
/*    */     //   1331: ldc_w 'empty'
/*    */     //   1334: astore #12
/*    */     //   1336: goto -> 1504
/*    */     //   1339: dload #8
/*    */     //   1341: ldc2_w 107.0
/*    */     //   1344: dcmpl
/*    */     //   1345: ifne -> 1356
/*    */     //   1348: ldc_w 'open'
/*    */     //   1351: astore #12
/*    */     //   1353: goto -> 1425
/*    */     //   1356: dload #8
/*    */     //   1358: ldc2_w 207.0
/*    */     //   1361: dcmpl
/*    */     //   1362: ifne -> 1372
/*    */     //   1365: ldc 'red'
/*    */     //   1367: astore #12
/*    */     //   1369: goto -> 1425
/*    */     //   1372: dload #8
/*    */     //   1374: ldc2_w 215.0
/*    */     //   1377: dcmpl
/*    */     //   1378: ifne -> 1411
/*    */     //   1381: dload #4
/*    */     //   1383: dconst_0
/*    */     //   1384: dcmpl
/*    */     //   1385: ifne -> 1396
/*    */     //   1388: ldc_w 'charge1'
/*    */     //   1391: astore #12
/*    */     //   1393: goto -> 1425
/*    */     //   1396: dload #4
/*    */     //   1398: dconst_1
/*    */     //   1399: dcmpl
/*    */     //   1400: ifne -> 1425
/*    */     //   1403: ldc_w 'charge2'
/*    */     //   1406: astore #12
/*    */     //   1408: goto -> 1425
/*    */     //   1411: dload #8
/*    */     //   1413: ldc2_w 618.0
/*    */     //   1416: dcmpl
/*    */     //   1417: ifne -> 1425
/*    */     //   1420: ldc_w 'ten_shadows_technique_mahoraga'
/*    */     //   1423: astore #12
/*    */     //   1425: dload #8
/*    */     //   1427: ldc2_w 406.0
/*    */     //   1430: dcmpl
/*    */     //   1431: ifne -> 1442
/*    */     //   1434: ldc_w 'burn_out'
/*    */     //   1437: astore #12
/*    */     //   1439: goto -> 1456
/*    */     //   1442: dload #8
/*    */     //   1444: ldc2_w 415.0
/*    */     //   1447: dcmpl
/*    */     //   1448: ifne -> 1456
/*    */     //   1451: ldc_w 'meteor'
/*    */     //   1454: astore #12
/*    */     //   1456: dload #8
/*    */     //   1458: ldc2_w 1706.0
/*    */     //   1461: dcmpl
/*    */     //   1462: ifne -> 1473
/*    */     //   1465: ldc_w 'kick_flying'
/*    */     //   1468: astore #12
/*    */     //   1470: goto -> 1504
/*    */     //   1473: dload #8
/*    */     //   1475: ldc2_w 1715.0
/*    */     //   1478: dcmpl
/*    */     //   1479: ifne -> 1490
/*    */     //   1482: ldc_w 'wifi'
/*    */     //   1485: astore #12
/*    */     //   1487: goto -> 1504
/*    */     //   1490: dload #8
/*    */     //   1492: ldc2_w 2015.0
/*    */     //   1495: dcmpl
/*    */     //   1496: ifne -> 1504
/*    */     //   1499: ldc_w 'plus_ultra'
/*    */     //   1502: astore #12
/*    */     //   1504: aload #12
/*    */     //   1506: invokevirtual isEmpty : ()Z
/*    */     //   1509: ifne -> 1518
/*    */     //   1512: aload_2
/*    */     //   1513: aload #12
/*    */     //   1515: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
/*    */     //   1518: aload_2
/*    */     //   1519: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1522: ifeq -> 1569
/*    */     //   1525: aload_2
/*    */     //   1526: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1529: astore #15
/*    */     //   1531: aload #15
/*    */     //   1533: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   1536: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1539: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1542: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   1545: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   1548: ifeq -> 1569
/*    */     //   1551: aload #15
/*    */     //   1553: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1556: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1559: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   1562: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   1565: dconst_0
/*    */     //   1566: invokevirtual m_22100_ : (D)V
/*    */     //   1569: aload_2
/*    */     //   1570: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1573: ifeq -> 1620
/*    */     //   1576: aload_2
/*    */     //   1577: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1580: astore #15
/*    */     //   1582: aload #15
/*    */     //   1584: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   1587: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1590: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1593: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   1596: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   1599: ifeq -> 1620
/*    */     //   1602: aload #15
/*    */     //   1604: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1607: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1610: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   1613: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   1616: dconst_0
/*    */     //   1617: invokevirtual m_22100_ : (D)V
/*    */     //   1620: aload_0
/*    */     //   1621: ifnull -> 1636
/*    */     //   1624: aload_0
/*    */     //   1625: invokevirtual isCancelable : ()Z
/*    */     //   1628: ifeq -> 1636
/*    */     //   1631: aload_0
/*    */     //   1632: iconst_1
/*    */     //   1633: invokevirtual setCanceled : (Z)V
/*    */     //   1636: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #35	-> 0
/*    */     //   #36	-> 8
/*    */     //   #37	-> 9
/*    */     //   #38	-> 11
/*    */     //   #39	-> 14
/*    */     //   #40	-> 17
/*    */     //   #41	-> 20
/*    */     //   #42	-> 23
/*    */     //   #43	-> 27
/*    */     //   #44	-> 31
/*    */     //   #45	-> 53
/*    */     //   #46	-> 60
/*    */     //   #47	-> 93
/*    */     //   #48	-> 126
/*    */     //   #49	-> 146
/*    */     //   #50	-> 149
/*    */     //   #51	-> 182
/*    */     //   #52	-> 202
/*    */     //   #53	-> 205
/*    */     //   #54	-> 235
/*    */     //   #55	-> 256
/*    */     //   #56	-> 261
/*    */     //   #57	-> 267
/*    */     //   #58	-> 277
/*    */     //   #59	-> 284
/*    */     //   #60	-> 294
/*    */     //   #62	-> 301
/*    */     //   #64	-> 320
/*    */     //   #65	-> 336
/*    */     //   #66	-> 340
/*    */     //   #67	-> 347
/*    */     //   #68	-> 372
/*    */     //   #69	-> 379
/*    */     //   #70	-> 406
/*    */     //   #74	-> 410
/*    */     //   #75	-> 435
/*    */     //   #76	-> 439
/*    */     //   #78	-> 451
/*    */     //   #80	-> 496
/*    */     //   #81	-> 503
/*    */     //   #82	-> 507
/*    */     //   #84	-> 514
/*    */     //   #86	-> 543
/*    */     //   #87	-> 552
/*    */     //   #88	-> 559
/*    */     //   #89	-> 575
/*    */     //   #90	-> 582
/*    */     //   #91	-> 598
/*    */     //   #92	-> 607
/*    */     //   #93	-> 614
/*    */     //   #94	-> 623
/*    */     //   #95	-> 630
/*    */     //   #96	-> 639
/*    */     //   #97	-> 646
/*    */     //   #98	-> 655
/*    */     //   #101	-> 662
/*    */     //   #102	-> 671
/*    */     //   #103	-> 680
/*    */     //   #105	-> 687
/*    */     //   #108	-> 694
/*    */     //   #109	-> 701
/*    */     //   #110	-> 710
/*    */     //   #111	-> 719
/*    */     //   #112	-> 726
/*    */     //   #113	-> 735
/*    */     //   #114	-> 742
/*    */     //   #115	-> 751
/*    */     //   #116	-> 758
/*    */     //   #117	-> 767
/*    */     //   #118	-> 774
/*    */     //   #119	-> 783
/*    */     //   #120	-> 790
/*    */     //   #121	-> 797
/*    */     //   #122	-> 804
/*    */     //   #125	-> 808
/*    */     //   #126	-> 817
/*    */     //   #127	-> 824
/*    */     //   #128	-> 836
/*    */     //   #129	-> 843
/*    */     //   #130	-> 850
/*    */     //   #131	-> 859
/*    */     //   #132	-> 866
/*    */     //   #133	-> 875
/*    */     //   #134	-> 882
/*    */     //   #135	-> 891
/*    */     //   #137	-> 898
/*    */     //   #138	-> 907
/*    */     //   #139	-> 914
/*    */     //   #140	-> 926
/*    */     //   #141	-> 933
/*    */     //   #142	-> 940
/*    */     //   #143	-> 949
/*    */     //   #144	-> 956
/*    */     //   #145	-> 965
/*    */     //   #147	-> 972
/*    */     //   #148	-> 981
/*    */     //   #149	-> 988
/*    */     //   #150	-> 996
/*    */     //   #151	-> 1003
/*    */     //   #152	-> 1011
/*    */     //   #153	-> 1020
/*    */     //   #155	-> 1028
/*    */     //   #156	-> 1037
/*    */     //   #157	-> 1045
/*    */     //   #158	-> 1054
/*    */     //   #160	-> 1062
/*    */     //   #161	-> 1071
/*    */     //   #162	-> 1090
/*    */     //   #163	-> 1099
/*    */     //   #164	-> 1108
/*    */     //   #165	-> 1129
/*    */     //   #166	-> 1138
/*    */     //   #167	-> 1146
/*    */     //   #168	-> 1155
/*    */     //   #169	-> 1163
/*    */     //   #170	-> 1172
/*    */     //   #171	-> 1179
/*    */     //   #172	-> 1187
/*    */     //   #173	-> 1194
/*    */     //   #175	-> 1202
/*    */     //   #176	-> 1211
/*    */     //   #177	-> 1218
/*    */     //   #178	-> 1226
/*    */     //   #179	-> 1233
/*    */     //   #180	-> 1241
/*    */     //   #181	-> 1250
/*    */     //   #182	-> 1258
/*    */     //   #183	-> 1267
/*    */     //   #186	-> 1275
/*    */     //   #187	-> 1284
/*    */     //   #188	-> 1293
/*    */     //   #189	-> 1301
/*    */     //   #190	-> 1310
/*    */     //   #191	-> 1317
/*    */     //   #195	-> 1322
/*    */     //   #196	-> 1331
/*    */     //   #199	-> 1339
/*    */     //   #200	-> 1348
/*    */     //   #201	-> 1356
/*    */     //   #202	-> 1365
/*    */     //   #203	-> 1372
/*    */     //   #204	-> 1381
/*    */     //   #205	-> 1388
/*    */     //   #206	-> 1396
/*    */     //   #207	-> 1403
/*    */     //   #209	-> 1411
/*    */     //   #210	-> 1420
/*    */     //   #212	-> 1425
/*    */     //   #213	-> 1434
/*    */     //   #214	-> 1442
/*    */     //   #215	-> 1451
/*    */     //   #217	-> 1456
/*    */     //   #218	-> 1465
/*    */     //   #219	-> 1473
/*    */     //   #220	-> 1482
/*    */     //   #221	-> 1490
/*    */     //   #222	-> 1499
/*    */     //   #226	-> 1504
/*    */     //   #227	-> 1512
/*    */     //   #229	-> 1518
/*    */     //   #230	-> 1551
/*    */     //   #231	-> 1569
/*    */     //   #232	-> 1602
/*    */     //   #233	-> 1620
/*    */     //   #234	-> 1631
/*    */     //   #239	-> 1636
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   106	40	15	_livingEntity3	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   162	40	15	_livingEntity4	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1531	38	15	_livingEntity5	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1582	38	15	_livingEntity6	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   73	1563	14	_livingEntity2	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   0	1637	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*    */     //   0	1637	1	damagesource	Lnet/minecraft/world/damagesource/DamageSource;
/*    */     //   0	1637	2	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   11	1626	3	sword	Z
/*    */     //   14	1623	4	NUM2	D
/*    */     //   17	1620	6	NUM3	D
/*    */     //   20	1617	8	NUM1	D
/*    */     //   23	1614	10	rnd	D
/*    */     //   27	1610	12	ANIME_NAME	Ljava/lang/String;
/*    */     //   31	1606	13	STR1	Ljava/lang/String;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\PlayAnimationEntityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */