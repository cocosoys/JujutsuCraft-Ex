/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.damagesource.DamageSource;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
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
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class PlayAnimationIfPossibleProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onEntityAttacked(LivingAttackEvent event) {
/* 28 */     if (event != null && event.getEntity() != null) {
/* 29 */       execute((Event)event, (LevelAccessor)event.getEntity().m_9236_(), event.getSource(), (Entity)event.getEntity());
/*    */     }
/*    */   }
/*    */   
/*    */   public static void execute(LevelAccessor world, DamageSource damagesource, Entity entity) {
/* 34 */     execute(null, world, damagesource, entity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, LevelAccessor world, DamageSource damagesource, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload_2
/*    */     //   1: ifnull -> 8
/*    */     //   4: aload_3
/*    */     //   5: ifnonnull -> 9
/*    */     //   8: return
/*    */     //   9: iconst_0
/*    */     //   10: istore #4
/*    */     //   12: dconst_0
/*    */     //   13: dstore #5
/*    */     //   15: dconst_0
/*    */     //   16: dstore #7
/*    */     //   18: dconst_0
/*    */     //   19: dstore #9
/*    */     //   21: ldc ''
/*    */     //   23: astore #11
/*    */     //   25: ldc ''
/*    */     //   27: astore #12
/*    */     //   29: aload_2
/*    */     //   30: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   33: new net/minecraft/resources/ResourceLocation
/*    */     //   36: dup
/*    */     //   37: ldc 'jujutsucraft:start_animation'
/*    */     //   39: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   42: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
/*    */     //   45: invokevirtual m_276093_ : (Lnet/minecraft/resources/ResourceKey;)Z
/*    */     //   48: ifeq -> 1625
/*    */     //   51: aload_3
/*    */     //   52: instanceof net/minecraft/world/entity/player/Player
/*    */     //   55: ifeq -> 1625
/*    */     //   58: aload_3
/*    */     //   59: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   62: ifeq -> 111
/*    */     //   65: aload_3
/*    */     //   66: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   69: astore #13
/*    */     //   71: aload #13
/*    */     //   73: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   76: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   79: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   82: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   85: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   88: ifeq -> 111
/*    */     //   91: aload #13
/*    */     //   93: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   96: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   99: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   102: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   105: invokevirtual m_22115_ : ()D
/*    */     //   108: goto -> 112
/*    */     //   111: dconst_0
/*    */     //   112: dstore #9
/*    */     //   114: aload_3
/*    */     //   115: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   118: ifeq -> 167
/*    */     //   121: aload_3
/*    */     //   122: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   125: astore #13
/*    */     //   127: aload #13
/*    */     //   129: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   132: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   135: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   138: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   141: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   144: ifeq -> 167
/*    */     //   147: aload #13
/*    */     //   149: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   152: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   155: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   158: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   161: invokevirtual m_22115_ : ()D
/*    */     //   164: goto -> 168
/*    */     //   167: dconst_0
/*    */     //   168: dstore #5
/*    */     //   170: dload #9
/*    */     //   172: dload #9
/*    */     //   174: ldc2_w -50.0
/*    */     //   177: dcmpg
/*    */     //   178: ifgt -> 195
/*    */     //   181: dload #9
/*    */     //   183: ldc2_w -100.0
/*    */     //   186: dcmpl
/*    */     //   187: iflt -> 195
/*    */     //   190: bipush #100
/*    */     //   192: goto -> 196
/*    */     //   195: iconst_0
/*    */     //   196: i2d
/*    */     //   197: dadd
/*    */     //   198: dstore #9
/*    */     //   200: dload #9
/*    */     //   202: dconst_0
/*    */     //   203: dcmpl
/*    */     //   204: iflt -> 216
/*    */     //   207: dload #9
/*    */     //   209: ldc2_w 100.0
/*    */     //   212: drem
/*    */     //   213: goto -> 219
/*    */     //   216: ldc2_w 100.0
/*    */     //   219: dstore #7
/*    */     //   221: aload_3
/*    */     //   222: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   225: istore #4
/*    */     //   227: invokestatic random : ()D
/*    */     //   230: ldc2_w 0.5
/*    */     //   233: dcmpl
/*    */     //   234: ifle -> 242
/*    */     //   237: ldc 'right'
/*    */     //   239: goto -> 244
/*    */     //   242: ldc 'left'
/*    */     //   244: astore #11
/*    */     //   246: dload #7
/*    */     //   248: dconst_0
/*    */     //   249: dcmpl
/*    */     //   250: iflt -> 593
/*    */     //   253: dload #7
/*    */     //   255: ldc2_w 4.0
/*    */     //   258: dcmpg
/*    */     //   259: ifgt -> 593
/*    */     //   262: iload #4
/*    */     //   264: ifeq -> 337
/*    */     //   267: dload #5
/*    */     //   269: dconst_0
/*    */     //   270: dcmpl
/*    */     //   271: ifle -> 337
/*    */     //   274: dload #5
/*    */     //   276: dconst_1
/*    */     //   277: dcmpl
/*    */     //   278: ifeq -> 299
/*    */     //   281: dload #5
/*    */     //   283: ldc2_w 2.0
/*    */     //   286: dcmpl
/*    */     //   287: ifeq -> 299
/*    */     //   290: dload #5
/*    */     //   292: ldc2_w 3.0
/*    */     //   295: dcmpl
/*    */     //   296: ifne -> 306
/*    */     //   299: ldc 'right'
/*    */     //   301: astore #11
/*    */     //   303: goto -> 337
/*    */     //   306: dload #5
/*    */     //   308: ldc2_w 4.0
/*    */     //   311: dcmpl
/*    */     //   312: ifeq -> 333
/*    */     //   315: dload #5
/*    */     //   317: ldc2_w 5.0
/*    */     //   320: dcmpl
/*    */     //   321: ifeq -> 333
/*    */     //   324: dload #5
/*    */     //   326: ldc2_w 6.0
/*    */     //   329: dcmpl
/*    */     //   330: ifne -> 337
/*    */     //   333: ldc 'left'
/*    */     //   335: astore #11
/*    */     //   337: dload #7
/*    */     //   339: dconst_0
/*    */     //   340: dcmpl
/*    */     //   341: ifeq -> 362
/*    */     //   344: dload #7
/*    */     //   346: ldc2_w 2.0
/*    */     //   349: dcmpl
/*    */     //   350: ifeq -> 362
/*    */     //   353: dload #7
/*    */     //   355: ldc2_w 3.0
/*    */     //   358: dcmpl
/*    */     //   359: ifne -> 424
/*    */     //   362: iload #4
/*    */     //   364: ifeq -> 379
/*    */     //   367: aload #11
/*    */     //   369: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   374: astore #12
/*    */     //   376: goto -> 1406
/*    */     //   379: invokestatic random : ()D
/*    */     //   382: ldc2_w 0.25
/*    */     //   385: dcmpg
/*    */     //   386: iflt -> 405
/*    */     //   389: dload #5
/*    */     //   391: dconst_0
/*    */     //   392: dcmpl
/*    */     //   393: ifle -> 410
/*    */     //   396: dload #5
/*    */     //   398: ldc2_w 100.0
/*    */     //   401: dcmpg
/*    */     //   402: ifge -> 410
/*    */     //   405: ldc 'punch_'
/*    */     //   407: goto -> 412
/*    */     //   410: ldc 'kick_'
/*    */     //   412: aload #11
/*    */     //   414: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
/*    */     //   419: astore #12
/*    */     //   421: goto -> 1406
/*    */     //   424: dload #7
/*    */     //   426: dconst_1
/*    */     //   427: dcmpl
/*    */     //   428: ifne -> 472
/*    */     //   431: iload #4
/*    */     //   433: ifeq -> 443
/*    */     //   436: ldc 'sword_to_right'
/*    */     //   438: astore #12
/*    */     //   440: goto -> 1406
/*    */     //   443: invokestatic random : ()D
/*    */     //   446: ldc2_w 0.25
/*    */     //   449: dcmpg
/*    */     //   450: ifge -> 458
/*    */     //   453: ldc 'punch_'
/*    */     //   455: goto -> 460
/*    */     //   458: ldc 'kick_'
/*    */     //   460: aload #11
/*    */     //   462: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
/*    */     //   467: astore #12
/*    */     //   469: goto -> 1406
/*    */     //   472: dload #7
/*    */     //   474: ldc2_w 4.0
/*    */     //   477: dcmpl
/*    */     //   478: ifne -> 1406
/*    */     //   481: dload #5
/*    */     //   483: dconst_0
/*    */     //   484: dcmpl
/*    */     //   485: ifne -> 505
/*    */     //   488: iload #4
/*    */     //   490: ifeq -> 498
/*    */     //   493: ldc 'sword_overhead'
/*    */     //   495: goto -> 500
/*    */     //   498: ldc 'punch_overhead'
/*    */     //   500: astore #12
/*    */     //   502: goto -> 1406
/*    */     //   505: dload #5
/*    */     //   507: dconst_1
/*    */     //   508: dcmpl
/*    */     //   509: ifne -> 529
/*    */     //   512: iload #4
/*    */     //   514: ifeq -> 522
/*    */     //   517: ldc 'sword_overhead2'
/*    */     //   519: goto -> 524
/*    */     //   522: ldc 'punch_overhead2'
/*    */     //   524: astore #12
/*    */     //   526: goto -> 1406
/*    */     //   529: dload #5
/*    */     //   531: ldc2_w 2.0
/*    */     //   534: dcmpl
/*    */     //   535: ifne -> 545
/*    */     //   538: ldc 'punch_overhead'
/*    */     //   540: astore #12
/*    */     //   542: goto -> 1406
/*    */     //   545: dload #5
/*    */     //   547: ldc2_w 3.0
/*    */     //   550: dcmpl
/*    */     //   551: ifne -> 561
/*    */     //   554: ldc 'punch_overhead2'
/*    */     //   556: astore #12
/*    */     //   558: goto -> 1406
/*    */     //   561: dload #5
/*    */     //   563: ldc2_w 4.0
/*    */     //   566: dcmpl
/*    */     //   567: ifne -> 577
/*    */     //   570: ldc 'sword_overhead'
/*    */     //   572: astore #12
/*    */     //   574: goto -> 1406
/*    */     //   577: dload #5
/*    */     //   579: ldc2_w 5.0
/*    */     //   582: dcmpl
/*    */     //   583: ifne -> 1406
/*    */     //   586: ldc 'sword_overhead2'
/*    */     //   588: astore #12
/*    */     //   590: goto -> 1406
/*    */     //   593: dload #7
/*    */     //   595: ldc2_w 20.0
/*    */     //   598: dcmpl
/*    */     //   599: ifne -> 625
/*    */     //   602: dload #9
/*    */     //   604: ldc2_w 220.0
/*    */     //   607: dcmpl
/*    */     //   608: ifne -> 618
/*    */     //   611: ldc 'red'
/*    */     //   613: astore #12
/*    */     //   615: goto -> 1406
/*    */     //   618: ldc 'domain_expansion1'
/*    */     //   620: astore #12
/*    */     //   622: goto -> 1406
/*    */     //   625: dload #9
/*    */     //   627: dconst_0
/*    */     //   628: dcmpg
/*    */     //   629: ifge -> 1272
/*    */     //   632: dload #9
/*    */     //   634: ldc2_w -10.0
/*    */     //   637: dcmpl
/*    */     //   638: iflt -> 995
/*    */     //   641: dload #9
/*    */     //   643: ldc2_w -1.0
/*    */     //   646: dcmpl
/*    */     //   647: ifne -> 657
/*    */     //   650: ldc 'backstep'
/*    */     //   652: astore #12
/*    */     //   654: goto -> 739
/*    */     //   657: dload #9
/*    */     //   659: ldc2_w -2.0
/*    */     //   662: dcmpl
/*    */     //   663: ifne -> 673
/*    */     //   666: ldc 'death'
/*    */     //   668: astore #12
/*    */     //   670: goto -> 739
/*    */     //   673: dload #9
/*    */     //   675: ldc2_w -3.0
/*    */     //   678: dcmpl
/*    */     //   679: ifne -> 689
/*    */     //   682: ldc 'right_arm_up'
/*    */     //   684: astore #12
/*    */     //   686: goto -> 739
/*    */     //   689: dload #9
/*    */     //   691: ldc2_w -4.0
/*    */     //   694: dcmpl
/*    */     //   695: ifne -> 705
/*    */     //   698: ldc 'both_arm_front'
/*    */     //   700: astore #12
/*    */     //   702: goto -> 739
/*    */     //   705: dload #9
/*    */     //   707: ldc2_w -5.0
/*    */     //   710: dcmpl
/*    */     //   711: ifne -> 739
/*    */     //   714: dload #5
/*    */     //   716: dconst_0
/*    */     //   717: dcmpl
/*    */     //   718: ifne -> 728
/*    */     //   721: ldc 'sword_to_right'
/*    */     //   723: astore #12
/*    */     //   725: goto -> 739
/*    */     //   728: dload #5
/*    */     //   730: dconst_1
/*    */     //   731: dcmpl
/*    */     //   732: ifne -> 739
/*    */     //   735: ldc 'sword_to_left'
/*    */     //   737: astore #12
/*    */     //   739: dload #9
/*    */     //   741: ldc2_w -6.0
/*    */     //   744: dcmpl
/*    */     //   745: ifne -> 829
/*    */     //   748: dload #5
/*    */     //   750: dconst_0
/*    */     //   751: dcmpl
/*    */     //   752: ifne -> 767
/*    */     //   755: aload #11
/*    */     //   757: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   762: astore #12
/*    */     //   764: goto -> 1255
/*    */     //   767: dload #5
/*    */     //   769: dconst_1
/*    */     //   770: dcmpl
/*    */     //   771: ifne -> 781
/*    */     //   774: ldc 'kashimo_kick'
/*    */     //   776: astore #12
/*    */     //   778: goto -> 1255
/*    */     //   781: dload #5
/*    */     //   783: ldc2_w 2.0
/*    */     //   786: dcmpl
/*    */     //   787: ifne -> 797
/*    */     //   790: ldc 'kick_right'
/*    */     //   792: astore #12
/*    */     //   794: goto -> 1255
/*    */     //   797: dload #5
/*    */     //   799: ldc2_w 3.0
/*    */     //   802: dcmpl
/*    */     //   803: ifne -> 813
/*    */     //   806: ldc 'kick_left'
/*    */     //   808: astore #12
/*    */     //   810: goto -> 1255
/*    */     //   813: dload #5
/*    */     //   815: ldc2_w 4.0
/*    */     //   818: dcmpl
/*    */     //   819: ifne -> 1255
/*    */     //   822: ldc 'kick_rotate4'
/*    */     //   824: astore #12
/*    */     //   826: goto -> 1255
/*    */     //   829: dload #9
/*    */     //   831: ldc2_w -7.0
/*    */     //   834: dcmpl
/*    */     //   835: ifne -> 905
/*    */     //   838: dload #5
/*    */     //   840: dconst_0
/*    */     //   841: dcmpl
/*    */     //   842: ifne -> 857
/*    */     //   845: aload #11
/*    */     //   847: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   852: astore #12
/*    */     //   854: goto -> 1255
/*    */     //   857: dload #5
/*    */     //   859: dconst_1
/*    */     //   860: dcmpl
/*    */     //   861: ifne -> 871
/*    */     //   864: ldc 'combo1'
/*    */     //   866: astore #12
/*    */     //   868: goto -> 1255
/*    */     //   871: dload #5
/*    */     //   873: ldc2_w 2.0
/*    */     //   876: dcmpl
/*    */     //   877: ifne -> 888
/*    */     //   880: ldc_w 'combo2'
/*    */     //   883: astore #12
/*    */     //   885: goto -> 1255
/*    */     //   888: dload #5
/*    */     //   890: ldc2_w 3.0
/*    */     //   893: dcmpl
/*    */     //   894: ifne -> 1255
/*    */     //   897: ldc_w 'combo3'
/*    */     //   900: astore #12
/*    */     //   902: goto -> 1255
/*    */     //   905: dload #9
/*    */     //   907: ldc2_w -8.0
/*    */     //   910: dcmpl
/*    */     //   911: ifne -> 961
/*    */     //   914: dload #5
/*    */     //   916: dconst_0
/*    */     //   917: dcmpl
/*    */     //   918: ifne -> 929
/*    */     //   921: ldc_w 'rotation'
/*    */     //   924: astore #12
/*    */     //   926: goto -> 1255
/*    */     //   929: dload #5
/*    */     //   931: dconst_1
/*    */     //   932: dcmpl
/*    */     //   933: ifne -> 944
/*    */     //   936: ldc_w 'rotation2'
/*    */     //   939: astore #12
/*    */     //   941: goto -> 1255
/*    */     //   944: dload #5
/*    */     //   946: ldc2_w 2.0
/*    */     //   949: dcmpl
/*    */     //   950: ifne -> 1255
/*    */     //   953: ldc_w 'ragnaraku2'
/*    */     //   956: astore #12
/*    */     //   958: goto -> 1255
/*    */     //   961: dload #9
/*    */     //   963: ldc2_w -9.0
/*    */     //   966: dcmpl
/*    */     //   967: ifne -> 978
/*    */     //   970: ldc_w 'guard'
/*    */     //   973: astore #12
/*    */     //   975: goto -> 1255
/*    */     //   978: dload #9
/*    */     //   980: ldc2_w -10.0
/*    */     //   983: dcmpl
/*    */     //   984: ifne -> 1255
/*    */     //   987: ldc_w 'fall1'
/*    */     //   990: astore #12
/*    */     //   992: goto -> 1255
/*    */     //   995: dload #9
/*    */     //   997: ldc2_w -15.0
/*    */     //   1000: dcmpl
/*    */     //   1001: iflt -> 1023
/*    */     //   1004: dload #9
/*    */     //   1006: ldc2_w 16.0
/*    */     //   1009: dadd
/*    */     //   1010: invokestatic round : (D)J
/*    */     //   1013: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*    */     //   1018: astore #12
/*    */     //   1020: goto -> 1255
/*    */     //   1023: dload #9
/*    */     //   1025: ldc2_w -20.0
/*    */     //   1028: dcmpl
/*    */     //   1029: iflt -> 1208
/*    */     //   1032: dload #9
/*    */     //   1034: ldc2_w -16.0
/*    */     //   1037: dcmpl
/*    */     //   1038: ifne -> 1062
/*    */     //   1041: dload #5
/*    */     //   1043: dconst_0
/*    */     //   1044: dcmpl
/*    */     //   1045: ifne -> 1054
/*    */     //   1048: ldc_w 'simple_domain1'
/*    */     //   1051: goto -> 1057
/*    */     //   1054: ldc_w 'simple_domain2'
/*    */     //   1057: astore #12
/*    */     //   1059: goto -> 1255
/*    */     //   1062: dload #9
/*    */     //   1064: ldc2_w -17.0
/*    */     //   1067: dcmpl
/*    */     //   1068: ifne -> 1079
/*    */     //   1071: ldc_w 'clap'
/*    */     //   1074: astore #12
/*    */     //   1076: goto -> 1255
/*    */     //   1079: dload #9
/*    */     //   1081: ldc2_w -18.0
/*    */     //   1084: dcmpl
/*    */     //   1085: ifne -> 1096
/*    */     //   1088: ldc_w 'fly'
/*    */     //   1091: astore #12
/*    */     //   1093: goto -> 1255
/*    */     //   1096: dload #9
/*    */     //   1098: ldc2_w -19.0
/*    */     //   1101: dcmpl
/*    */     //   1102: ifne -> 1135
/*    */     //   1105: dload #5
/*    */     //   1107: dconst_0
/*    */     //   1108: dcmpl
/*    */     //   1109: ifne -> 1120
/*    */     //   1112: ldc_w 'breath1'
/*    */     //   1115: astore #12
/*    */     //   1117: goto -> 1255
/*    */     //   1120: dload #5
/*    */     //   1122: dconst_1
/*    */     //   1123: dcmpl
/*    */     //   1124: ifne -> 1255
/*    */     //   1127: ldc_w 'breath2'
/*    */     //   1130: astore #12
/*    */     //   1132: goto -> 1255
/*    */     //   1135: dload #9
/*    */     //   1137: ldc2_w -20.0
/*    */     //   1140: dcmpl
/*    */     //   1141: ifne -> 1255
/*    */     //   1144: dload #5
/*    */     //   1146: dconst_0
/*    */     //   1147: dcmpl
/*    */     //   1148: ifne -> 1159
/*    */     //   1151: ldc_w 'step_back'
/*    */     //   1154: astore #12
/*    */     //   1156: goto -> 1255
/*    */     //   1159: dload #5
/*    */     //   1161: dconst_1
/*    */     //   1162: dcmpl
/*    */     //   1163: ifne -> 1174
/*    */     //   1166: ldc_w 'step_right'
/*    */     //   1169: astore #12
/*    */     //   1171: goto -> 1255
/*    */     //   1174: dload #5
/*    */     //   1176: ldc2_w 2.0
/*    */     //   1179: dcmpl
/*    */     //   1180: ifne -> 1191
/*    */     //   1183: ldc_w 'step_left'
/*    */     //   1186: astore #12
/*    */     //   1188: goto -> 1255
/*    */     //   1191: dload #5
/*    */     //   1193: ldc2_w 3.0
/*    */     //   1196: dcmpl
/*    */     //   1197: ifne -> 1255
/*    */     //   1200: ldc_w 'step_front'
/*    */     //   1203: astore #12
/*    */     //   1205: goto -> 1255
/*    */     //   1208: dload #9
/*    */     //   1210: ldc2_w -25.0
/*    */     //   1213: dcmpl
/*    */     //   1214: iflt -> 1255
/*    */     //   1217: dload #9
/*    */     //   1219: ldc2_w -21.0
/*    */     //   1222: dcmpl
/*    */     //   1223: ifne -> 1234
/*    */     //   1226: ldc_w 'invisibility'
/*    */     //   1229: astore #12
/*    */     //   1231: goto -> 1255
/*    */     //   1234: dload #9
/*    */     //   1236: ldc2_w -22.0
/*    */     //   1239: dcmpl
/*    */     //   1240: ifne -> 1255
/*    */     //   1243: dload #5
/*    */     //   1245: dconst_1
/*    */     //   1246: dcmpl
/*    */     //   1247: ifne -> 1255
/*    */     //   1250: ldc_w 'swim_butterfly'
/*    */     //   1253: astore #12
/*    */     //   1255: dload #9
/*    */     //   1257: ldc2_w -49.0
/*    */     //   1260: dcmpl
/*    */     //   1261: ifne -> 1406
/*    */     //   1264: ldc_w 'cancel'
/*    */     //   1267: astore #12
/*    */     //   1269: goto -> 1406
/*    */     //   1272: dload #9
/*    */     //   1274: ldc2_w 107.0
/*    */     //   1277: dcmpl
/*    */     //   1278: ifne -> 1289
/*    */     //   1281: ldc_w 'open'
/*    */     //   1284: astore #12
/*    */     //   1286: goto -> 1358
/*    */     //   1289: dload #9
/*    */     //   1291: ldc2_w 207.0
/*    */     //   1294: dcmpl
/*    */     //   1295: ifne -> 1305
/*    */     //   1298: ldc 'red'
/*    */     //   1300: astore #12
/*    */     //   1302: goto -> 1358
/*    */     //   1305: dload #9
/*    */     //   1307: ldc2_w 215.0
/*    */     //   1310: dcmpl
/*    */     //   1311: ifne -> 1344
/*    */     //   1314: dload #5
/*    */     //   1316: dconst_0
/*    */     //   1317: dcmpl
/*    */     //   1318: ifne -> 1329
/*    */     //   1321: ldc_w 'charge1'
/*    */     //   1324: astore #12
/*    */     //   1326: goto -> 1358
/*    */     //   1329: dload #5
/*    */     //   1331: dconst_1
/*    */     //   1332: dcmpl
/*    */     //   1333: ifne -> 1358
/*    */     //   1336: ldc_w 'charge2'
/*    */     //   1339: astore #12
/*    */     //   1341: goto -> 1358
/*    */     //   1344: dload #9
/*    */     //   1346: ldc2_w 618.0
/*    */     //   1349: dcmpl
/*    */     //   1350: ifne -> 1358
/*    */     //   1353: ldc_w 'ten_shadows_technique_mahoraga'
/*    */     //   1356: astore #12
/*    */     //   1358: dload #9
/*    */     //   1360: ldc2_w 1706.0
/*    */     //   1363: dcmpl
/*    */     //   1364: ifne -> 1375
/*    */     //   1367: ldc_w 'kick_flying'
/*    */     //   1370: astore #12
/*    */     //   1372: goto -> 1406
/*    */     //   1375: dload #9
/*    */     //   1377: ldc2_w 1715.0
/*    */     //   1380: dcmpl
/*    */     //   1381: ifne -> 1392
/*    */     //   1384: ldc_w 'wifi'
/*    */     //   1387: astore #12
/*    */     //   1389: goto -> 1406
/*    */     //   1392: dload #9
/*    */     //   1394: ldc2_w 2015.0
/*    */     //   1397: dcmpl
/*    */     //   1398: ifne -> 1406
/*    */     //   1401: ldc_w 'plus_ultra'
/*    */     //   1404: astore #12
/*    */     //   1406: aload #12
/*    */     //   1408: invokevirtual isEmpty : ()Z
/*    */     //   1411: ifne -> 1507
/*    */     //   1414: aload_1
/*    */     //   1415: invokeinterface m_5776_ : ()Z
/*    */     //   1420: ifeq -> 1436
/*    */     //   1423: aload_3
/*    */     //   1424: checkcast net/minecraft/world/entity/player/Player
/*    */     //   1427: aload #12
/*    */     //   1429: iconst_1
/*    */     //   1430: invokestatic setAnimationClientside : (Lnet/minecraft/world/entity/player/Player;Ljava/lang/String;Z)V
/*    */     //   1433: goto -> 1507
/*    */     //   1436: aload_3
/*    */     //   1437: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   1440: ifeq -> 1475
/*    */     //   1443: getstatic net/mcreator/jujutsucraft/JujutsucraftMod.PACKET_HANDLER : Lnet/minecraftforge/network/simple/SimpleChannel;
/*    */     //   1446: getstatic net/minecraftforge/network/PacketDistributor.PLAYER : Lnet/minecraftforge/network/PacketDistributor;
/*    */     //   1449: aload_3
/*    */     //   1450: <illegal opcode> get : (Lnet/minecraft/world/entity/Entity;)Ljava/util/function/Supplier;
/*    */     //   1455: invokevirtual with : (Ljava/util/function/Supplier;)Lnet/minecraftforge/network/PacketDistributor$PacketTarget;
/*    */     //   1458: new net/mcreator/jujutsucraft/procedures/SetupAnimationsProcedure$JujutsucraftModAnimationMessage
/*    */     //   1461: dup
/*    */     //   1462: aload #12
/*    */     //   1464: aload_3
/*    */     //   1465: invokevirtual m_19879_ : ()I
/*    */     //   1468: iconst_1
/*    */     //   1469: invokespecial <init> : (Ljava/lang/String;IZ)V
/*    */     //   1472: invokevirtual send : (Lnet/minecraftforge/network/PacketDistributor$PacketTarget;Ljava/lang/Object;)V
/*    */     //   1475: getstatic net/mcreator/jujutsucraft/JujutsucraftMod.PACKET_HANDLER : Lnet/minecraftforge/network/simple/SimpleChannel;
/*    */     //   1478: getstatic net/minecraftforge/network/PacketDistributor.TRACKING_ENTITY : Lnet/minecraftforge/network/PacketDistributor;
/*    */     //   1481: aload_3
/*    */     //   1482: <illegal opcode> get : (Lnet/minecraft/world/entity/Entity;)Ljava/util/function/Supplier;
/*    */     //   1487: invokevirtual with : (Ljava/util/function/Supplier;)Lnet/minecraftforge/network/PacketDistributor$PacketTarget;
/*    */     //   1490: new net/mcreator/jujutsucraft/procedures/SetupAnimationsProcedure$JujutsucraftModAnimationMessage
/*    */     //   1493: dup
/*    */     //   1494: aload #12
/*    */     //   1496: aload_3
/*    */     //   1497: invokevirtual m_19879_ : ()I
/*    */     //   1500: iconst_1
/*    */     //   1501: invokespecial <init> : (Ljava/lang/String;IZ)V
/*    */     //   1504: invokevirtual send : (Lnet/minecraftforge/network/PacketDistributor$PacketTarget;Ljava/lang/Object;)V
/*    */     //   1507: aload_3
/*    */     //   1508: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1511: ifeq -> 1558
/*    */     //   1514: aload_3
/*    */     //   1515: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1518: astore #13
/*    */     //   1520: aload #13
/*    */     //   1522: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   1525: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1528: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1531: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   1534: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   1537: ifeq -> 1558
/*    */     //   1540: aload #13
/*    */     //   1542: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1545: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1548: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   1551: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   1554: dconst_0
/*    */     //   1555: invokevirtual m_22100_ : (D)V
/*    */     //   1558: aload_3
/*    */     //   1559: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1562: ifeq -> 1609
/*    */     //   1565: aload_3
/*    */     //   1566: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1569: astore #13
/*    */     //   1571: aload #13
/*    */     //   1573: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   1576: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1579: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1582: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   1585: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   1588: ifeq -> 1609
/*    */     //   1591: aload #13
/*    */     //   1593: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1596: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1599: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   1602: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   1605: dconst_0
/*    */     //   1606: invokevirtual m_22100_ : (D)V
/*    */     //   1609: aload_0
/*    */     //   1610: ifnull -> 1625
/*    */     //   1613: aload_0
/*    */     //   1614: invokevirtual isCancelable : ()Z
/*    */     //   1617: ifeq -> 1625
/*    */     //   1620: aload_0
/*    */     //   1621: iconst_1
/*    */     //   1622: invokevirtual setCanceled : (Z)V
/*    */     //   1625: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #38	-> 0
/*    */     //   #39	-> 8
/*    */     //   #40	-> 9
/*    */     //   #41	-> 12
/*    */     //   #42	-> 15
/*    */     //   #43	-> 18
/*    */     //   #44	-> 21
/*    */     //   #45	-> 25
/*    */     //   #46	-> 29
/*    */     //   #47	-> 51
/*    */     //   #48	-> 58
/*    */     //   #49	-> 91
/*    */     //   #50	-> 111
/*    */     //   #51	-> 114
/*    */     //   #52	-> 147
/*    */     //   #53	-> 167
/*    */     //   #54	-> 170
/*    */     //   #55	-> 200
/*    */     //   #56	-> 221
/*    */     //   #57	-> 227
/*    */     //   #58	-> 246
/*    */     //   #59	-> 262
/*    */     //   #60	-> 267
/*    */     //   #61	-> 274
/*    */     //   #62	-> 299
/*    */     //   #63	-> 306
/*    */     //   #64	-> 333
/*    */     //   #68	-> 337
/*    */     //   #69	-> 362
/*    */     //   #70	-> 367
/*    */     //   #72	-> 379
/*    */     //   #74	-> 424
/*    */     //   #75	-> 431
/*    */     //   #76	-> 436
/*    */     //   #78	-> 443
/*    */     //   #80	-> 472
/*    */     //   #81	-> 481
/*    */     //   #82	-> 488
/*    */     //   #83	-> 505
/*    */     //   #84	-> 512
/*    */     //   #85	-> 529
/*    */     //   #86	-> 538
/*    */     //   #87	-> 545
/*    */     //   #88	-> 554
/*    */     //   #89	-> 561
/*    */     //   #90	-> 570
/*    */     //   #91	-> 577
/*    */     //   #92	-> 586
/*    */     //   #95	-> 593
/*    */     //   #96	-> 602
/*    */     //   #97	-> 611
/*    */     //   #99	-> 618
/*    */     //   #102	-> 625
/*    */     //   #103	-> 632
/*    */     //   #104	-> 641
/*    */     //   #105	-> 650
/*    */     //   #106	-> 657
/*    */     //   #107	-> 666
/*    */     //   #108	-> 673
/*    */     //   #109	-> 682
/*    */     //   #110	-> 689
/*    */     //   #111	-> 698
/*    */     //   #112	-> 705
/*    */     //   #113	-> 714
/*    */     //   #114	-> 721
/*    */     //   #115	-> 728
/*    */     //   #116	-> 735
/*    */     //   #119	-> 739
/*    */     //   #120	-> 748
/*    */     //   #121	-> 755
/*    */     //   #122	-> 767
/*    */     //   #123	-> 774
/*    */     //   #124	-> 781
/*    */     //   #125	-> 790
/*    */     //   #126	-> 797
/*    */     //   #127	-> 806
/*    */     //   #128	-> 813
/*    */     //   #129	-> 822
/*    */     //   #131	-> 829
/*    */     //   #132	-> 838
/*    */     //   #133	-> 845
/*    */     //   #134	-> 857
/*    */     //   #135	-> 864
/*    */     //   #136	-> 871
/*    */     //   #137	-> 880
/*    */     //   #138	-> 888
/*    */     //   #139	-> 897
/*    */     //   #141	-> 905
/*    */     //   #142	-> 914
/*    */     //   #143	-> 921
/*    */     //   #144	-> 929
/*    */     //   #145	-> 936
/*    */     //   #146	-> 944
/*    */     //   #147	-> 953
/*    */     //   #149	-> 961
/*    */     //   #150	-> 970
/*    */     //   #151	-> 978
/*    */     //   #152	-> 987
/*    */     //   #154	-> 995
/*    */     //   #155	-> 1004
/*    */     //   #156	-> 1023
/*    */     //   #157	-> 1032
/*    */     //   #158	-> 1041
/*    */     //   #159	-> 1062
/*    */     //   #160	-> 1071
/*    */     //   #161	-> 1079
/*    */     //   #162	-> 1088
/*    */     //   #163	-> 1096
/*    */     //   #164	-> 1105
/*    */     //   #165	-> 1112
/*    */     //   #166	-> 1120
/*    */     //   #167	-> 1127
/*    */     //   #169	-> 1135
/*    */     //   #170	-> 1144
/*    */     //   #171	-> 1151
/*    */     //   #172	-> 1159
/*    */     //   #173	-> 1166
/*    */     //   #174	-> 1174
/*    */     //   #175	-> 1183
/*    */     //   #176	-> 1191
/*    */     //   #177	-> 1200
/*    */     //   #180	-> 1208
/*    */     //   #181	-> 1217
/*    */     //   #182	-> 1226
/*    */     //   #183	-> 1234
/*    */     //   #184	-> 1243
/*    */     //   #185	-> 1250
/*    */     //   #189	-> 1255
/*    */     //   #190	-> 1264
/*    */     //   #193	-> 1272
/*    */     //   #194	-> 1281
/*    */     //   #195	-> 1289
/*    */     //   #196	-> 1298
/*    */     //   #197	-> 1305
/*    */     //   #198	-> 1314
/*    */     //   #199	-> 1321
/*    */     //   #200	-> 1329
/*    */     //   #201	-> 1336
/*    */     //   #203	-> 1344
/*    */     //   #204	-> 1353
/*    */     //   #206	-> 1358
/*    */     //   #207	-> 1367
/*    */     //   #208	-> 1375
/*    */     //   #209	-> 1384
/*    */     //   #210	-> 1392
/*    */     //   #211	-> 1401
/*    */     //   #215	-> 1406
/*    */     //   #216	-> 1414
/*    */     //   #217	-> 1423
/*    */     //   #219	-> 1436
/*    */     //   #220	-> 1443
/*    */     //   #222	-> 1475
/*    */     //   #225	-> 1507
/*    */     //   #226	-> 1540
/*    */     //   #227	-> 1558
/*    */     //   #228	-> 1591
/*    */     //   #229	-> 1609
/*    */     //   #230	-> 1620
/*    */     //   #234	-> 1625
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   71	40	13	_livingEntity2	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   127	40	13	_livingEntity3	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1520	38	13	_livingEntity6	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1571	38	13	_livingEntity7	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   0	1626	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*    */     //   0	1626	1	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	1626	2	damagesource	Lnet/minecraft/world/damagesource/DamageSource;
/*    */     //   0	1626	3	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   12	1614	4	sword	Z
/*    */     //   15	1611	5	NUM2	D
/*    */     //   18	1608	7	NUM3	D
/*    */     //   21	1605	9	NUM1	D
/*    */     //   25	1601	11	STR1	Ljava/lang/String;
/*    */     //   29	1597	12	animation_name	Ljava/lang/String;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\PlayAnimationIfPossibleProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */