package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AttackWeakSwordProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   12: astore #9
    //   14: dconst_0
    //   15: dstore #10
    //   17: dconst_0
    //   18: dstore #12
    //   20: dconst_0
    //   21: dstore #14
    //   23: dconst_0
    //   24: dstore #16
    //   26: dconst_0
    //   27: dstore #18
    //   29: dconst_0
    //   30: dstore #20
    //   32: dconst_0
    //   33: dstore #22
    //   35: dconst_0
    //   36: dstore #24
    //   38: dconst_0
    //   39: dstore #26
    //   41: dconst_0
    //   42: dstore #28
    //   44: dconst_0
    //   45: dstore #30
    //   47: dconst_0
    //   48: dstore #32
    //   50: dconst_0
    //   51: dstore #34
    //   53: ldc ''
    //   55: astore #36
    //   57: aload #7
    //   59: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   62: ldc 'cnt1'
    //   64: aload #7
    //   66: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   69: ldc 'cnt1'
    //   71: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   74: dconst_1
    //   75: dadd
    //   76: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   79: aload #7
    //   81: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   84: ldc 'cnt1'
    //   86: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   89: ldc2_w 2.0
    //   92: dcmpg
    //   93: ifge -> 163
    //   96: aload #7
    //   98: instanceof net/minecraft/world/entity/LivingEntity
    //   101: ifeq -> 142
    //   104: aload #7
    //   106: checkcast net/minecraft/world/entity/LivingEntity
    //   109: astore #37
    //   111: aload #37
    //   113: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   116: invokevirtual m_5776_ : ()Z
    //   119: ifne -> 142
    //   122: aload #37
    //   124: new net/minecraft/world/effect/MobEffectInstance
    //   127: dup
    //   128: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   131: iconst_2
    //   132: iconst_3
    //   133: iconst_0
    //   134: iconst_0
    //   135: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   138: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   141: pop
    //   142: aload #7
    //   144: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   147: ldc 'Damage'
    //   149: ldc2_w 4.0
    //   152: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   155: aload #7
    //   157: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   160: goto -> 3176
    //   163: aload #7
    //   165: instanceof net/minecraft/world/entity/LivingEntity
    //   168: ifeq -> 209
    //   171: aload #7
    //   173: checkcast net/minecraft/world/entity/LivingEntity
    //   176: astore #37
    //   178: aload #37
    //   180: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   183: invokevirtual m_5776_ : ()Z
    //   186: ifne -> 209
    //   189: aload #37
    //   191: new net/minecraft/world/effect/MobEffectInstance
    //   194: dup
    //   195: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   198: iconst_2
    //   199: iconst_2
    //   200: iconst_0
    //   201: iconst_0
    //   202: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   205: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   208: pop
    //   209: aload #7
    //   211: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   214: ldc 'cnt2'
    //   216: aload #7
    //   218: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   221: ldc 'cnt2'
    //   223: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   226: dconst_1
    //   227: dadd
    //   228: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   231: aload #7
    //   233: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   236: ldc 'cnt6'
    //   238: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   241: dconst_0
    //   242: dcmpg
    //   243: ifge -> 267
    //   246: dconst_1
    //   247: aload #7
    //   249: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   252: ldc 'cnt6'
    //   254: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   257: ldc2_w 0.1
    //   260: dmul
    //   261: dadd
    //   262: dstore #24
    //   264: goto -> 323
    //   267: dconst_1
    //   268: aload #7
    //   270: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   273: ldc 'cnt6'
    //   275: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   278: aload #7
    //   280: instanceof net/minecraft/world/entity/LivingEntity
    //   283: ifeq -> 316
    //   286: aload #7
    //   288: checkcast net/minecraft/world/entity/LivingEntity
    //   291: astore #37
    //   293: aload #37
    //   295: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   298: invokevirtual get : ()Ljava/lang/Object;
    //   301: checkcast net/minecraft/world/effect/MobEffect
    //   304: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   307: ifeq -> 316
    //   310: ldc2_w 0.3
    //   313: goto -> 319
    //   316: ldc2_w 0.2
    //   319: dmul
    //   320: dadd
    //   321: dstore #24
    //   323: aload #7
    //   325: instanceof net/minecraft/world/entity/LivingEntity
    //   328: ifeq -> 363
    //   331: aload #7
    //   333: checkcast net/minecraft/world/entity/LivingEntity
    //   336: astore #37
    //   338: aload #37
    //   340: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   343: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   346: ifeq -> 363
    //   349: aload #37
    //   351: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   354: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   357: invokevirtual m_19564_ : ()I
    //   360: goto -> 364
    //   363: iconst_0
    //   364: bipush #50
    //   366: invokestatic min : (II)I
    //   369: i2d
    //   370: dload #24
    //   372: dmul
    //   373: dstore #10
    //   375: aload #7
    //   377: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   380: dstore #28
    //   382: aload #7
    //   384: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   387: dstore #30
    //   389: aload #7
    //   391: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   394: dstore #14
    //   396: dload #14
    //   398: dload #14
    //   400: dmul
    //   401: dload #28
    //   403: dload #30
    //   405: dmul
    //   406: invokestatic sqrt : (D)D
    //   409: dmul
    //   410: dstore #14
    //   412: aload #7
    //   414: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   417: ldc 'cnt5'
    //   419: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   422: dconst_0
    //   423: dcmpl
    //   424: ifle -> 448
    //   427: aload #7
    //   429: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   432: ldc 'cnt5'
    //   434: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   437: ldc2_w 100.0
    //   440: dcmpg
    //   441: ifge -> 448
    //   444: iconst_1
    //   445: goto -> 449
    //   448: iconst_0
    //   449: istore #8
    //   451: aload #7
    //   453: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   456: ldc 'cnt2'
    //   458: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   461: dconst_1
    //   462: dcmpl
    //   463: ifne -> 3135
    //   466: aload #7
    //   468: instanceof software/bernie/geckolib/animatable/GeoEntity
    //   471: ifeq -> 643
    //   474: aload #7
    //   476: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Ljava/lang/String;
    //   479: astore #36
    //   481: aload #36
    //   483: ldc '_right'
    //   485: invokevirtual contains : (Ljava/lang/CharSequence;)Z
    //   488: ifeq -> 535
    //   491: iload #8
    //   493: ifeq -> 512
    //   496: aload #7
    //   498: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   501: ldc 'cnt4'
    //   503: ldc2_w 5.0
    //   506: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   509: goto -> 697
    //   512: aload #7
    //   514: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   517: ldc 'cnt4'
    //   519: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   522: iconst_4
    //   523: bipush #6
    //   525: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
    //   528: i2d
    //   529: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   532: goto -> 697
    //   535: aload #36
    //   537: ldc '_left'
    //   539: invokevirtual contains : (Ljava/lang/CharSequence;)Z
    //   542: ifeq -> 586
    //   545: iload #8
    //   547: ifeq -> 564
    //   550: aload #7
    //   552: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   555: ldc 'cnt4'
    //   557: dconst_1
    //   558: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   561: goto -> 697
    //   564: aload #7
    //   566: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   569: ldc 'cnt4'
    //   571: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   574: iconst_1
    //   575: iconst_3
    //   576: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
    //   579: i2d
    //   580: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   583: goto -> 697
    //   586: iload #8
    //   588: ifeq -> 620
    //   591: aload #7
    //   593: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   596: ldc 'cnt4'
    //   598: invokestatic random : ()D
    //   601: ldc2_w 0.5
    //   604: dcmpg
    //   605: ifge -> 612
    //   608: iconst_1
    //   609: goto -> 613
    //   612: iconst_5
    //   613: i2d
    //   614: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   617: goto -> 697
    //   620: aload #7
    //   622: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   625: ldc 'cnt4'
    //   627: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   630: iconst_1
    //   631: bipush #6
    //   633: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
    //   636: i2d
    //   637: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   640: goto -> 697
    //   643: iload #8
    //   645: ifeq -> 671
    //   648: aload #7
    //   650: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   653: ldc 'cnt4'
    //   655: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   658: iconst_1
    //   659: bipush #6
    //   661: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
    //   664: i2d
    //   665: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   668: goto -> 697
    //   671: aload #7
    //   673: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   676: ldc 'cnt4'
    //   678: invokestatic random : ()D
    //   681: ldc2_w 0.5
    //   684: dcmpg
    //   685: ifge -> 692
    //   688: iconst_1
    //   689: goto -> 693
    //   692: iconst_5
    //   693: i2d
    //   694: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   697: aload #7
    //   699: instanceof net/minecraft/world/entity/LivingEntity
    //   702: ifeq -> 752
    //   705: aload #7
    //   707: checkcast net/minecraft/world/entity/LivingEntity
    //   710: astore #37
    //   712: aload #37
    //   714: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   717: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   720: invokevirtual get : ()Ljava/lang/Object;
    //   723: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   726: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   729: ifeq -> 752
    //   732: aload #37
    //   734: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   737: invokevirtual get : ()Ljava/lang/Object;
    //   740: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   743: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   746: invokevirtual m_22115_ : ()D
    //   749: goto -> 753
    //   752: dconst_0
    //   753: dconst_0
    //   754: dcmpl
    //   755: ifne -> 950
    //   758: aload #7
    //   760: instanceof net/minecraft/world/entity/LivingEntity
    //   763: ifeq -> 813
    //   766: aload #7
    //   768: checkcast net/minecraft/world/entity/LivingEntity
    //   771: astore #38
    //   773: aload #38
    //   775: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   778: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   781: invokevirtual get : ()Ljava/lang/Object;
    //   784: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   787: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   790: ifeq -> 813
    //   793: aload #38
    //   795: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   798: invokevirtual get : ()Ljava/lang/Object;
    //   801: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   804: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   807: ldc2_w 100.0
    //   810: invokevirtual m_22100_ : (D)V
    //   813: aload #7
    //   815: instanceof net/minecraft/world/entity/LivingEntity
    //   818: ifeq -> 875
    //   821: aload #7
    //   823: checkcast net/minecraft/world/entity/LivingEntity
    //   826: astore #38
    //   828: aload #38
    //   830: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   833: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   836: invokevirtual get : ()Ljava/lang/Object;
    //   839: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   842: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   845: ifeq -> 875
    //   848: aload #38
    //   850: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   853: invokevirtual get : ()Ljava/lang/Object;
    //   856: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   859: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   862: aload #7
    //   864: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   867: ldc 'cnt4'
    //   869: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   872: invokevirtual m_22100_ : (D)V
    //   875: aload_0
    //   876: aload #7
    //   878: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   881: aload #7
    //   883: instanceof software/bernie/geckolib/animatable/GeoEntity
    //   886: ifeq -> 926
    //   889: aload #36
    //   891: ldc 'empty'
    //   893: invokevirtual equals : (Ljava/lang/Object;)Z
    //   896: ifeq -> 950
    //   899: aload #7
    //   901: instanceof net/minecraft/world/entity/LivingEntity
    //   904: ifeq -> 923
    //   907: aload #7
    //   909: checkcast net/minecraft/world/entity/LivingEntity
    //   912: astore #38
    //   914: aload #38
    //   916: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   919: iconst_1
    //   920: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   923: goto -> 950
    //   926: aload #7
    //   928: instanceof net/minecraft/world/entity/LivingEntity
    //   931: ifeq -> 950
    //   934: aload #7
    //   936: checkcast net/minecraft/world/entity/LivingEntity
    //   939: astore #38
    //   941: aload #38
    //   943: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   946: iconst_1
    //   947: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   950: aload #7
    //   952: invokevirtual m_146908_ : ()F
    //   955: ldc_w 90.0
    //   958: fadd
    //   959: f2d
    //   960: invokestatic toRadians : (D)D
    //   963: dstore #20
    //   965: aload #7
    //   967: invokevirtual m_146909_ : ()F
    //   970: f2d
    //   971: invokestatic toRadians : (D)D
    //   974: dstore #32
    //   976: ldc2_w 2.5
    //   979: dload #14
    //   981: dmul
    //   982: dstore #22
    //   984: aload #7
    //   986: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   989: ldc_w 'x_pos'
    //   992: aload #7
    //   994: invokevirtual m_20185_ : ()D
    //   997: dload #20
    //   999: invokestatic cos : (D)D
    //   1002: dload #32
    //   1004: invokestatic cos : (D)D
    //   1007: dmul
    //   1008: dload #22
    //   1010: dmul
    //   1011: dadd
    //   1012: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1015: aload #7
    //   1017: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1020: ldc_w 'y_pos'
    //   1023: aload #7
    //   1025: invokevirtual m_20186_ : ()D
    //   1028: aload #7
    //   1030: invokevirtual m_20206_ : ()F
    //   1033: f2d
    //   1034: ldc2_w 0.75
    //   1037: dmul
    //   1038: dadd
    //   1039: dload #32
    //   1041: invokestatic sin : (D)D
    //   1044: ldc2_w -1.0
    //   1047: dmul
    //   1048: dload #22
    //   1050: dmul
    //   1051: dadd
    //   1052: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1055: aload #7
    //   1057: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1060: ldc_w 'z_pos'
    //   1063: aload #7
    //   1065: invokevirtual m_20189_ : ()D
    //   1068: dload #20
    //   1070: invokestatic sin : (D)D
    //   1073: dload #32
    //   1075: invokestatic cos : (D)D
    //   1078: dmul
    //   1079: dload #22
    //   1081: dmul
    //   1082: dadd
    //   1083: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1086: aload #7
    //   1088: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1091: ldc_w 'x_pos'
    //   1094: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1097: dstore #16
    //   1099: aload #7
    //   1101: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1104: ldc_w 'y_pos'
    //   1107: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1110: dstore #34
    //   1112: aload #7
    //   1114: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1117: ldc_w 'z_pos'
    //   1120: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1123: dstore #18
    //   1125: aload #7
    //   1127: instanceof net/minecraft/world/entity/LivingEntity
    //   1130: ifeq -> 1148
    //   1133: aload #7
    //   1135: checkcast net/minecraft/world/entity/LivingEntity
    //   1138: astore #37
    //   1140: aload #37
    //   1142: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1145: goto -> 1151
    //   1148: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1151: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1154: astore #9
    //   1156: aload_0
    //   1157: instanceof net/minecraft/server/level/ServerLevel
    //   1160: ifeq -> 2056
    //   1163: aload_0
    //   1164: checkcast net/minecraft/server/level/ServerLevel
    //   1167: astore #37
    //   1169: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_ATTACK_SLASH : Lnet/minecraftforge/registries/RegistryObject;
    //   1172: invokevirtual get : ()Ljava/lang/Object;
    //   1175: checkcast net/minecraft/world/entity/EntityType
    //   1178: aload #37
    //   1180: aconst_null
    //   1181: aconst_null
    //   1182: dload #16
    //   1184: dload #34
    //   1186: dload #18
    //   1188: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1191: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1194: iconst_0
    //   1195: iconst_0
    //   1196: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1199: astore #38
    //   1201: aload #38
    //   1203: ifnull -> 2056
    //   1206: aload #38
    //   1208: aload_0
    //   1209: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1214: invokeinterface m_188501_ : ()F
    //   1219: ldc_w 360.0
    //   1222: fmul
    //   1223: invokevirtual m_146922_ : (F)V
    //   1226: aload #7
    //   1228: aload #38
    //   1230: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1233: aload #38
    //   1235: astore #39
    //   1237: aload #39
    //   1239: aload #7
    //   1241: invokevirtual m_146908_ : ()F
    //   1244: invokevirtual m_146922_ : (F)V
    //   1247: aload #39
    //   1249: aload #7
    //   1251: invokevirtual m_146909_ : ()F
    //   1254: invokevirtual m_146926_ : (F)V
    //   1257: aload #39
    //   1259: aload #39
    //   1261: invokevirtual m_146908_ : ()F
    //   1264: invokevirtual m_5618_ : (F)V
    //   1267: aload #39
    //   1269: aload #39
    //   1271: invokevirtual m_146908_ : ()F
    //   1274: invokevirtual m_5616_ : (F)V
    //   1277: aload #39
    //   1279: aload #39
    //   1281: invokevirtual m_146908_ : ()F
    //   1284: putfield f_19859_ : F
    //   1287: aload #39
    //   1289: aload #39
    //   1291: invokevirtual m_146909_ : ()F
    //   1294: putfield f_19860_ : F
    //   1297: aload #39
    //   1299: instanceof net/minecraft/world/entity/LivingEntity
    //   1302: ifeq -> 1332
    //   1305: aload #39
    //   1307: checkcast net/minecraft/world/entity/LivingEntity
    //   1310: astore #40
    //   1312: aload #40
    //   1314: aload #40
    //   1316: invokevirtual m_146908_ : ()F
    //   1319: putfield f_20884_ : F
    //   1322: aload #40
    //   1324: aload #40
    //   1326: invokevirtual m_146908_ : ()F
    //   1329: putfield f_20886_ : F
    //   1332: aload #38
    //   1334: astore #39
    //   1336: aload #39
    //   1338: dload #16
    //   1340: dload #34
    //   1342: dload #18
    //   1344: invokevirtual m_6021_ : (DDD)V
    //   1347: aload #39
    //   1349: instanceof net/minecraft/server/level/ServerPlayer
    //   1352: ifeq -> 1386
    //   1355: aload #39
    //   1357: checkcast net/minecraft/server/level/ServerPlayer
    //   1360: astore #40
    //   1362: aload #40
    //   1364: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1367: dload #16
    //   1369: dload #34
    //   1371: dload #18
    //   1373: aload #39
    //   1375: invokevirtual m_146908_ : ()F
    //   1378: aload #39
    //   1380: invokevirtual m_146909_ : ()F
    //   1383: invokevirtual m_9774_ : (DDDFF)V
    //   1386: aload #38
    //   1388: astore #39
    //   1390: aload #39
    //   1392: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1395: invokevirtual m_5776_ : ()Z
    //   1398: ifne -> 1493
    //   1401: aload #39
    //   1403: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1406: ifnull -> 1493
    //   1409: aload #39
    //   1411: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1414: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1417: new net/minecraft/commands/CommandSourceStack
    //   1420: dup
    //   1421: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1424: aload #39
    //   1426: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1429: aload #39
    //   1431: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1434: aload #39
    //   1436: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1439: instanceof net/minecraft/server/level/ServerLevel
    //   1442: ifeq -> 1456
    //   1445: aload #39
    //   1447: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1450: checkcast net/minecraft/server/level/ServerLevel
    //   1453: goto -> 1457
    //   1456: aconst_null
    //   1457: iconst_4
    //   1458: aload #39
    //   1460: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1463: invokeinterface getString : ()Ljava/lang/String;
    //   1468: aload #39
    //   1470: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1473: aload #39
    //   1475: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1478: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1481: aload #39
    //   1483: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1486: ldc_w 'data merge entity @s {Invulnerable:1b,NoAI:1b}'
    //   1489: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1492: pop
    //   1493: aload #38
    //   1495: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1498: ldc_w 'color3'
    //   1501: aload #9
    //   1503: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1506: ldc_w 'color3'
    //   1509: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1512: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1515: aload #38
    //   1517: instanceof net/mcreator/jujutsucraft/entity/EntityAttackSlashEntity
    //   1520: ifeq -> 1569
    //   1523: aload #38
    //   1525: checkcast net/mcreator/jujutsucraft/entity/EntityAttackSlashEntity
    //   1528: astore #39
    //   1530: aload #39
    //   1532: aload #9
    //   1534: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1537: ldc_w 'slash_color'
    //   1540: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1543: invokevirtual isEmpty : ()Z
    //   1546: ifeq -> 1555
    //   1549: ldc_w 'slash_white'
    //   1552: goto -> 1566
    //   1555: aload #9
    //   1557: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1560: ldc_w 'slash_color'
    //   1563: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1566: invokevirtual setTexture : (Ljava/lang/String;)V
    //   1569: aload #9
    //   1571: new net/minecraft/resources/ResourceLocation
    //   1574: dup
    //   1575: ldc_w 'forge:whip'
    //   1578: invokespecial <init> : (Ljava/lang/String;)V
    //   1581: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1584: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1587: ifeq -> 1825
    //   1590: aload #38
    //   1592: instanceof net/mcreator/jujutsucraft/entity/EntityAttackSlashEntity
    //   1595: ifeq -> 1621
    //   1598: aload #38
    //   1600: aload #7
    //   1602: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1605: ldc 'cnt4'
    //   1607: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1610: invokestatic round : (D)J
    //   1613: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   1618: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   1621: aload #38
    //   1623: instanceof net/minecraft/world/entity/LivingEntity
    //   1626: ifeq -> 1688
    //   1629: aload #38
    //   1631: checkcast net/minecraft/world/entity/LivingEntity
    //   1634: astore #39
    //   1636: aload #39
    //   1638: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1641: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1644: invokevirtual get : ()Ljava/lang/Object;
    //   1647: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1650: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1653: ifeq -> 1688
    //   1656: aload #39
    //   1658: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1661: invokevirtual get : ()Ljava/lang/Object;
    //   1664: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1667: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1670: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1673: ldc2_w 2.0
    //   1676: ldc2_w 4.0
    //   1679: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1682: dload #14
    //   1684: dmul
    //   1685: invokevirtual m_22100_ : (D)V
    //   1688: iload #8
    //   1690: ifeq -> 2048
    //   1693: aload #38
    //   1695: astore #39
    //   1697: aload #39
    //   1699: aload #7
    //   1701: invokevirtual m_146908_ : ()F
    //   1704: f2d
    //   1705: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1708: ldc2_w -45.0
    //   1711: ldc2_w 45.0
    //   1714: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1717: dadd
    //   1718: d2f
    //   1719: invokevirtual m_146922_ : (F)V
    //   1722: aload #39
    //   1724: aload #7
    //   1726: invokevirtual m_146909_ : ()F
    //   1729: f2d
    //   1730: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1733: ldc2_w -45.0
    //   1736: ldc2_w 45.0
    //   1739: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1742: dadd
    //   1743: d2f
    //   1744: invokevirtual m_146926_ : (F)V
    //   1747: aload #39
    //   1749: aload #39
    //   1751: invokevirtual m_146908_ : ()F
    //   1754: invokevirtual m_5618_ : (F)V
    //   1757: aload #39
    //   1759: aload #39
    //   1761: invokevirtual m_146908_ : ()F
    //   1764: invokevirtual m_5616_ : (F)V
    //   1767: aload #39
    //   1769: aload #39
    //   1771: invokevirtual m_146908_ : ()F
    //   1774: putfield f_19859_ : F
    //   1777: aload #39
    //   1779: aload #39
    //   1781: invokevirtual m_146909_ : ()F
    //   1784: putfield f_19860_ : F
    //   1787: aload #39
    //   1789: instanceof net/minecraft/world/entity/LivingEntity
    //   1792: ifeq -> 1822
    //   1795: aload #39
    //   1797: checkcast net/minecraft/world/entity/LivingEntity
    //   1800: astore #40
    //   1802: aload #40
    //   1804: aload #40
    //   1806: invokevirtual m_146908_ : ()F
    //   1809: putfield f_20884_ : F
    //   1812: aload #40
    //   1814: aload #40
    //   1816: invokevirtual m_146908_ : ()F
    //   1819: putfield f_20886_ : F
    //   1822: goto -> 2048
    //   1825: aload #38
    //   1827: instanceof net/mcreator/jujutsucraft/entity/EntityAttackSlashEntity
    //   1830: ifeq -> 1856
    //   1833: aload #38
    //   1835: aload #7
    //   1837: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1840: ldc 'cnt4'
    //   1842: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1845: invokestatic round : (D)J
    //   1848: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   1853: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   1856: aload #38
    //   1858: instanceof net/minecraft/world/entity/LivingEntity
    //   1861: ifeq -> 1914
    //   1864: aload #38
    //   1866: checkcast net/minecraft/world/entity/LivingEntity
    //   1869: astore #39
    //   1871: aload #39
    //   1873: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1876: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1879: invokevirtual get : ()Ljava/lang/Object;
    //   1882: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1885: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1888: ifeq -> 1914
    //   1891: aload #39
    //   1893: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1896: invokevirtual get : ()Ljava/lang/Object;
    //   1899: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1902: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1905: ldc2_w 3.0
    //   1908: dload #14
    //   1910: dmul
    //   1911: invokevirtual m_22100_ : (D)V
    //   1914: iload #8
    //   1916: ifeq -> 2048
    //   1919: aload #38
    //   1921: astore #39
    //   1923: aload #39
    //   1925: aload #7
    //   1927: invokevirtual m_146908_ : ()F
    //   1930: f2d
    //   1931: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1934: ldc2_w -22.5
    //   1937: ldc2_w 22.5
    //   1940: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1943: dadd
    //   1944: d2f
    //   1945: invokevirtual m_146922_ : (F)V
    //   1948: aload #39
    //   1950: aload #7
    //   1952: invokevirtual m_146909_ : ()F
    //   1955: f2d
    //   1956: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1959: ldc2_w -22.5
    //   1962: ldc2_w 22.5
    //   1965: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1968: dadd
    //   1969: d2f
    //   1970: invokevirtual m_146926_ : (F)V
    //   1973: aload #39
    //   1975: aload #39
    //   1977: invokevirtual m_146908_ : ()F
    //   1980: invokevirtual m_5618_ : (F)V
    //   1983: aload #39
    //   1985: aload #39
    //   1987: invokevirtual m_146908_ : ()F
    //   1990: invokevirtual m_5616_ : (F)V
    //   1993: aload #39
    //   1995: aload #39
    //   1997: invokevirtual m_146908_ : ()F
    //   2000: putfield f_19859_ : F
    //   2003: aload #39
    //   2005: aload #39
    //   2007: invokevirtual m_146909_ : ()F
    //   2010: putfield f_19860_ : F
    //   2013: aload #39
    //   2015: instanceof net/minecraft/world/entity/LivingEntity
    //   2018: ifeq -> 2048
    //   2021: aload #39
    //   2023: checkcast net/minecraft/world/entity/LivingEntity
    //   2026: astore #40
    //   2028: aload #40
    //   2030: aload #40
    //   2032: invokevirtual m_146908_ : ()F
    //   2035: putfield f_20884_ : F
    //   2038: aload #40
    //   2040: aload #40
    //   2042: invokevirtual m_146908_ : ()F
    //   2045: putfield f_20886_ : F
    //   2048: aload #37
    //   2050: aload #38
    //   2052: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2055: pop
    //   2056: aload_0
    //   2057: instanceof net/minecraft/world/level/Level
    //   2060: ifeq -> 2195
    //   2063: aload_0
    //   2064: checkcast net/minecraft/world/level/Level
    //   2067: astore #37
    //   2069: aload #37
    //   2071: invokevirtual m_5776_ : ()Z
    //   2074: ifne -> 2139
    //   2077: aload #37
    //   2079: aconst_null
    //   2080: dload_1
    //   2081: dload_3
    //   2082: dload #5
    //   2084: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2087: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2090: new net/minecraft/resources/ResourceLocation
    //   2093: dup
    //   2094: ldc_w 'entity.player.attack.sweep'
    //   2097: invokespecial <init> : (Ljava/lang/String;)V
    //   2100: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2105: checkcast net/minecraft/sounds/SoundEvent
    //   2108: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2111: dload #14
    //   2113: dconst_1
    //   2114: dmul
    //   2115: d2f
    //   2116: dconst_1
    //   2117: dload #28
    //   2119: aload #9
    //   2121: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   2124: ldc_w 'Power'
    //   2127: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2130: dadd
    //   2131: ddiv
    //   2132: d2f
    //   2133: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2136: goto -> 2195
    //   2139: aload #37
    //   2141: dload_1
    //   2142: dload_3
    //   2143: dload #5
    //   2145: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2148: new net/minecraft/resources/ResourceLocation
    //   2151: dup
    //   2152: ldc_w 'entity.player.attack.sweep'
    //   2155: invokespecial <init> : (Ljava/lang/String;)V
    //   2158: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2163: checkcast net/minecraft/sounds/SoundEvent
    //   2166: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2169: dload #14
    //   2171: dconst_1
    //   2172: dmul
    //   2173: d2f
    //   2174: dconst_1
    //   2175: dload #28
    //   2177: aload #9
    //   2179: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   2182: ldc_w 'Power'
    //   2185: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2188: dadd
    //   2189: ddiv
    //   2190: d2f
    //   2191: iconst_0
    //   2192: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2195: aload #9
    //   2197: new net/minecraft/resources/ResourceLocation
    //   2200: dup
    //   2201: ldc_w 'minecraft:swords'
    //   2204: invokespecial <init> : (Ljava/lang/String;)V
    //   2207: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2210: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2213: ifeq -> 2429
    //   2216: aload #9
    //   2218: new net/minecraft/resources/ResourceLocation
    //   2221: dup
    //   2222: ldc_w 'minecraft:pickaxes'
    //   2225: invokespecial <init> : (Ljava/lang/String;)V
    //   2228: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2231: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2234: ifne -> 2429
    //   2237: aload #7
    //   2239: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2242: ldc 'cnt5'
    //   2244: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2247: ldc2_w 100.0
    //   2250: dcmpl
    //   2251: ifge -> 2286
    //   2254: aload #7
    //   2256: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2259: ldc 'cnt5'
    //   2261: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2264: dconst_0
    //   2265: dcmpl
    //   2266: ifne -> 2429
    //   2269: aload #7
    //   2271: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2274: ldc 'cnt6'
    //   2276: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2279: ldc2_w 2.5
    //   2282: dcmpl
    //   2283: iflt -> 2429
    //   2286: aload_0
    //   2287: instanceof net/minecraft/world/level/Level
    //   2290: ifeq -> 2429
    //   2293: aload_0
    //   2294: checkcast net/minecraft/world/level/Level
    //   2297: astore #37
    //   2299: aload #37
    //   2301: invokevirtual m_5776_ : ()Z
    //   2304: ifne -> 2371
    //   2307: aload #37
    //   2309: aconst_null
    //   2310: dload_1
    //   2311: dload_3
    //   2312: dload #5
    //   2314: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2317: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2320: new net/minecraft/resources/ResourceLocation
    //   2323: dup
    //   2324: ldc_w 'jujutsucraft:sword_sweep'
    //   2327: invokespecial <init> : (Ljava/lang/String;)V
    //   2330: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2335: checkcast net/minecraft/sounds/SoundEvent
    //   2338: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2341: dload #14
    //   2343: ldc2_w 0.5
    //   2346: dmul
    //   2347: d2f
    //   2348: dconst_1
    //   2349: dload #28
    //   2351: aload #9
    //   2353: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   2356: ldc_w 'Power'
    //   2359: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2362: dadd
    //   2363: ddiv
    //   2364: d2f
    //   2365: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2368: goto -> 2429
    //   2371: aload #37
    //   2373: dload_1
    //   2374: dload_3
    //   2375: dload #5
    //   2377: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2380: new net/minecraft/resources/ResourceLocation
    //   2383: dup
    //   2384: ldc_w 'jujutsucraft:sword_sweep'
    //   2387: invokespecial <init> : (Ljava/lang/String;)V
    //   2390: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2395: checkcast net/minecraft/sounds/SoundEvent
    //   2398: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2401: dload #14
    //   2403: ldc2_w 0.5
    //   2406: dmul
    //   2407: d2f
    //   2408: dconst_1
    //   2409: dload #28
    //   2411: aload #9
    //   2413: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   2416: ldc_w 'Power'
    //   2419: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2422: dadd
    //   2423: ddiv
    //   2424: d2f
    //   2425: iconst_0
    //   2426: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2429: aload #9
    //   2431: new net/minecraft/resources/ResourceLocation
    //   2434: dup
    //   2435: ldc_w 'forge:metallic'
    //   2438: invokespecial <init> : (Ljava/lang/String;)V
    //   2441: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2444: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2447: ifne -> 2471
    //   2450: aload #9
    //   2452: new net/minecraft/resources/ResourceLocation
    //   2455: dup
    //   2456: ldc_w 'forge:whip'
    //   2459: invokespecial <init> : (Ljava/lang/String;)V
    //   2462: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2465: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2468: ifeq -> 2610
    //   2471: aload_0
    //   2472: instanceof net/minecraft/world/level/Level
    //   2475: ifeq -> 2610
    //   2478: aload_0
    //   2479: checkcast net/minecraft/world/level/Level
    //   2482: astore #37
    //   2484: aload #37
    //   2486: invokevirtual m_5776_ : ()Z
    //   2489: ifne -> 2554
    //   2492: aload #37
    //   2494: aconst_null
    //   2495: dload_1
    //   2496: dload_3
    //   2497: dload #5
    //   2499: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2502: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2505: new net/minecraft/resources/ResourceLocation
    //   2508: dup
    //   2509: ldc_w 'entity.player.attack.sweep'
    //   2512: invokespecial <init> : (Ljava/lang/String;)V
    //   2515: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2520: checkcast net/minecraft/sounds/SoundEvent
    //   2523: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2526: dload #14
    //   2528: dconst_1
    //   2529: dmul
    //   2530: d2f
    //   2531: dconst_1
    //   2532: dload #28
    //   2534: aload #9
    //   2536: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   2539: ldc_w 'Power'
    //   2542: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2545: dadd
    //   2546: ddiv
    //   2547: d2f
    //   2548: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2551: goto -> 2610
    //   2554: aload #37
    //   2556: dload_1
    //   2557: dload_3
    //   2558: dload #5
    //   2560: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2563: new net/minecraft/resources/ResourceLocation
    //   2566: dup
    //   2567: ldc_w 'entity.player.attack.sweep'
    //   2570: invokespecial <init> : (Ljava/lang/String;)V
    //   2573: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2578: checkcast net/minecraft/sounds/SoundEvent
    //   2581: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2584: dload #14
    //   2586: dconst_1
    //   2587: dmul
    //   2588: d2f
    //   2589: dconst_1
    //   2590: dload #28
    //   2592: aload #9
    //   2594: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   2597: ldc_w 'Power'
    //   2600: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2603: dadd
    //   2604: ddiv
    //   2605: d2f
    //   2606: iconst_0
    //   2607: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2610: aload #7
    //   2612: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2615: ldc 'Damage'
    //   2617: ldc2_w 9.0
    //   2620: dload #24
    //   2622: dmul
    //   2623: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2626: aload #7
    //   2628: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2631: ldc_w 'knockback'
    //   2634: iload #8
    //   2636: ifne -> 2666
    //   2639: ldc2_w 0.25
    //   2642: dconst_1
    //   2643: aload #7
    //   2645: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2648: ldc 'cnt6'
    //   2650: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2653: dconst_0
    //   2654: invokestatic max : (DD)D
    //   2657: ldc2_w 0.5
    //   2660: dmul
    //   2661: dadd
    //   2662: dmul
    //   2663: goto -> 2669
    //   2666: ldc2_w 0.01
    //   2669: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2672: aload #7
    //   2674: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2677: ldc_w 'Range'
    //   2680: ldc2_w 6.0
    //   2683: dload #14
    //   2685: dmul
    //   2686: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2689: aload #7
    //   2691: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2694: ldc_w 'effect'
    //   2697: ldc2_w 5.0
    //   2700: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2703: aload #7
    //   2705: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2708: ldc_w 'projectile_type'
    //   2711: dconst_1
    //   2712: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2715: aload #7
    //   2717: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2720: ldc_w 'attack'
    //   2723: iconst_1
    //   2724: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2727: aload #7
    //   2729: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2732: ldc 'cnt6'
    //   2734: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2737: dstore #26
    //   2739: iload #8
    //   2741: ifeq -> 2757
    //   2744: aload #7
    //   2746: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2749: ldc 'cnt6'
    //   2751: ldc2_w -1.0
    //   2754: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2757: aload_0
    //   2758: dload #16
    //   2760: dload #34
    //   2762: dload #18
    //   2764: aload #7
    //   2766: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2769: aload #7
    //   2771: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2774: ldc 'cnt6'
    //   2776: dload #26
    //   2778: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2781: aload #7
    //   2783: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2786: new net/minecraft/world/level/ClipContext
    //   2789: dup
    //   2790: aload #7
    //   2792: fconst_1
    //   2793: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2796: aload #7
    //   2798: fconst_1
    //   2799: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2802: aload #7
    //   2804: fconst_1
    //   2805: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2808: dload #22
    //   2810: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2813: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2816: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2819: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2822: aload #7
    //   2824: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2827: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2830: invokevirtual m_6662_ : ()Lnet/minecraft/world/phys/HitResult$Type;
    //   2833: getstatic net/minecraft/world/phys/HitResult$Type.BLOCK : Lnet/minecraft/world/phys/HitResult$Type;
    //   2836: if_acmpne -> 3135
    //   2839: aload #7
    //   2841: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2844: new net/minecraft/world/level/ClipContext
    //   2847: dup
    //   2848: aload #7
    //   2850: fconst_1
    //   2851: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2854: aload #7
    //   2856: fconst_1
    //   2857: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2860: aload #7
    //   2862: fconst_1
    //   2863: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2866: dload #22
    //   2868: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2871: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2874: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2877: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2880: aload #7
    //   2882: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2885: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2888: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2891: invokevirtual m_123341_ : ()I
    //   2894: i2d
    //   2895: dstore #16
    //   2897: aload #7
    //   2899: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2902: new net/minecraft/world/level/ClipContext
    //   2905: dup
    //   2906: aload #7
    //   2908: fconst_1
    //   2909: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2912: aload #7
    //   2914: fconst_1
    //   2915: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2918: aload #7
    //   2920: fconst_1
    //   2921: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2924: dload #22
    //   2926: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2929: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2932: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2935: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2938: aload #7
    //   2940: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2943: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2946: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2949: invokevirtual m_123342_ : ()I
    //   2952: i2d
    //   2953: dstore #34
    //   2955: aload #7
    //   2957: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2960: new net/minecraft/world/level/ClipContext
    //   2963: dup
    //   2964: aload #7
    //   2966: fconst_1
    //   2967: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2970: aload #7
    //   2972: fconst_1
    //   2973: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2976: aload #7
    //   2978: fconst_1
    //   2979: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2982: dload #22
    //   2984: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2987: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2990: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2993: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2996: aload #7
    //   2998: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   3001: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   3004: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   3007: invokevirtual m_123343_ : ()I
    //   3010: i2d
    //   3011: dstore #18
    //   3013: aload #7
    //   3015: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3018: ldc 'Damage'
    //   3020: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3023: invokestatic sqrt : (D)D
    //   3026: dstore #12
    //   3028: aload #7
    //   3030: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3033: ldc_w 'BlockDamage'
    //   3036: ldc2_w 0.1
    //   3039: dload #10
    //   3041: ldc2_w 16.0
    //   3044: ddiv
    //   3045: dadd
    //   3046: dload #12
    //   3048: ldc2_w 0.25
    //   3051: dmul
    //   3052: dconst_1
    //   3053: invokestatic max : (DD)D
    //   3056: dmul
    //   3057: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3060: aload #7
    //   3062: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3065: ldc_w 'BlockRange'
    //   3068: dconst_1
    //   3069: dload #14
    //   3071: dmul
    //   3072: dload #12
    //   3074: ldc2_w 0.5
    //   3077: dmul
    //   3078: dconst_1
    //   3079: invokestatic max : (DD)D
    //   3082: invokestatic max : (DD)D
    //   3085: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3088: aload #7
    //   3090: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3093: ldc_w 'knockback'
    //   3096: ldc2_w 0.25
    //   3099: dconst_1
    //   3100: aload #7
    //   3102: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3105: ldc 'cnt6'
    //   3107: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3110: dconst_0
    //   3111: invokestatic max : (DD)D
    //   3114: ldc2_w 0.5
    //   3117: dmul
    //   3118: dadd
    //   3119: dmul
    //   3120: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3123: aload_0
    //   3124: dload #16
    //   3126: dload #34
    //   3128: dload #18
    //   3130: aload #7
    //   3132: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3135: aload #7
    //   3137: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3140: ldc 'cnt2'
    //   3142: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3145: ldc2_w 10.0
    //   3148: dcmpl
    //   3149: iflt -> 3164
    //   3152: aload #7
    //   3154: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3157: ldc_w 'skill'
    //   3160: dconst_0
    //   3161: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3164: aload #7
    //   3166: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3169: ldc_w 'attack'
    //   3172: iconst_1
    //   3173: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3176: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #36	-> 0
    //   #37	-> 5
    //   #38	-> 6
    //   #39	-> 9
    //   #40	-> 14
    //   #41	-> 17
    //   #42	-> 20
    //   #43	-> 23
    //   #44	-> 26
    //   #45	-> 29
    //   #46	-> 32
    //   #47	-> 35
    //   #48	-> 38
    //   #49	-> 41
    //   #50	-> 44
    //   #51	-> 47
    //   #52	-> 50
    //   #53	-> 53
    //   #54	-> 57
    //   #55	-> 79
    //   #56	-> 96
    //   #57	-> 122
    //   #58	-> 142
    //   #59	-> 155
    //   #61	-> 163
    //   #62	-> 189
    //   #63	-> 209
    //   #64	-> 231
    //   #65	-> 246
    //   #67	-> 267
    //   #69	-> 323
    //   #70	-> 375
    //   #71	-> 382
    //   #72	-> 389
    //   #73	-> 396
    //   #74	-> 412
    //   #75	-> 451
    //   #76	-> 466
    //   #77	-> 474
    //   #78	-> 481
    //   #79	-> 491
    //   #80	-> 496
    //   #82	-> 512
    //   #84	-> 535
    //   #85	-> 545
    //   #86	-> 550
    //   #88	-> 564
    //   #91	-> 586
    //   #92	-> 591
    //   #94	-> 620
    //   #98	-> 643
    //   #99	-> 648
    //   #101	-> 671
    //   #104	-> 697
    //   #105	-> 732
    //   #106	-> 752
    //   #107	-> 758
    //   #108	-> 793
    //   #109	-> 813
    //   #110	-> 848
    //   #111	-> 875
    //   #112	-> 881
    //   #113	-> 889
    //   #114	-> 899
    //   #115	-> 914
    //   #118	-> 926
    //   #119	-> 941
    //   #122	-> 950
    //   #123	-> 965
    //   #124	-> 976
    //   #125	-> 984
    //   #126	-> 1015
    //   #127	-> 1055
    //   #128	-> 1086
    //   #129	-> 1099
    //   #130	-> 1112
    //   #131	-> 1125
    //   #132	-> 1156
    //   #133	-> 1169
    //   #134	-> 1201
    //   #135	-> 1206
    //   #136	-> 1226
    //   #138	-> 1233
    //   #139	-> 1237
    //   #140	-> 1247
    //   #141	-> 1257
    //   #142	-> 1267
    //   #143	-> 1277
    //   #144	-> 1287
    //   #145	-> 1297
    //   #146	-> 1312
    //   #147	-> 1322
    //   #151	-> 1332
    //   #152	-> 1336
    //   #153	-> 1347
    //   #154	-> 1362
    //   #157	-> 1386
    //   #158	-> 1390
    //   #159	-> 1409
    //   #160	-> 1460
    //   #159	-> 1489
    //   #163	-> 1493
    //   #164	-> 1515
    //   #165	-> 1530
    //   #166	-> 1569
    //   #167	-> 1590
    //   #168	-> 1598
    //   #170	-> 1621
    //   #171	-> 1656
    //   #172	-> 1688
    //   #174	-> 1693
    //   #175	-> 1697
    //   #176	-> 1722
    //   #177	-> 1747
    //   #178	-> 1757
    //   #179	-> 1767
    //   #180	-> 1777
    //   #181	-> 1787
    //   #182	-> 1802
    //   #183	-> 1812
    //   #185	-> 1822
    //   #188	-> 1825
    //   #189	-> 1833
    //   #191	-> 1856
    //   #192	-> 1891
    //   #193	-> 1914
    //   #195	-> 1919
    //   #196	-> 1923
    //   #197	-> 1948
    //   #198	-> 1973
    //   #199	-> 1983
    //   #200	-> 1993
    //   #201	-> 2003
    //   #202	-> 2013
    //   #203	-> 2028
    //   #204	-> 2038
    //   #209	-> 2048
    //   #212	-> 2056
    //   #213	-> 2069
    //   #214	-> 2077
    //   #215	-> 2121
    //   #214	-> 2133
    //   #217	-> 2139
    //   #218	-> 2179
    //   #217	-> 2192
    //   #221	-> 2195
    //   #222	-> 2237
    //   #223	-> 2286
    //   #224	-> 2299
    //   #225	-> 2307
    //   #226	-> 2353
    //   #225	-> 2365
    //   #228	-> 2371
    //   #229	-> 2413
    //   #228	-> 2426
    //   #234	-> 2429
    //   #235	-> 2471
    //   #236	-> 2484
    //   #237	-> 2492
    //   #238	-> 2536
    //   #237	-> 2548
    //   #240	-> 2554
    //   #241	-> 2594
    //   #240	-> 2607
    //   #245	-> 2610
    //   #246	-> 2626
    //   #247	-> 2672
    //   #248	-> 2689
    //   #249	-> 2703
    //   #250	-> 2715
    //   #251	-> 2727
    //   #252	-> 2739
    //   #253	-> 2744
    //   #255	-> 2757
    //   #256	-> 2769
    //   #257	-> 2781
    //   #258	-> 2839
    //   #259	-> 2897
    //   #260	-> 2955
    //   #261	-> 3013
    //   #262	-> 3028
    //   #263	-> 3060
    //   #264	-> 3088
    //   #265	-> 3123
    //   #268	-> 3135
    //   #269	-> 3152
    //   #271	-> 3164
    //   #273	-> 3176
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   111	31	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   178	31	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   293	23	37	_livEnt11	Lnet/minecraft/world/entity/LivingEntity;
    //   338	25	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   712	40	37	_livingEntity29	Lnet/minecraft/world/entity/LivingEntity;
    //   773	40	38	_livingEntity30	Lnet/minecraft/world/entity/LivingEntity;
    //   828	47	38	_livingEntity32	Lnet/minecraft/world/entity/LivingEntity;
    //   914	9	38	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   941	9	38	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1140	8	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1312	20	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1237	95	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   1362	24	40	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   1336	50	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   1390	103	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   1530	39	39	animatable	Lnet/mcreator/jujutsucraft/entity/EntityAttackSlashEntity;
    //   1636	52	39	_livingEntity71	Lnet/minecraft/world/entity/LivingEntity;
    //   1802	20	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1697	125	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   1871	43	39	_livingEntity82	Lnet/minecraft/world/entity/LivingEntity;
    //   2028	20	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1923	125	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   1201	855	38	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1169	887	37	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2069	126	37	_level	Lnet/minecraft/world/level/Level;
    //   2299	130	37	_level	Lnet/minecraft/world/level/Level;
    //   2484	126	37	_level	Lnet/minecraft/world/level/Level;
    //   0	3177	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3177	1	x	D
    //   0	3177	3	y	D
    //   0	3177	5	z	D
    //   0	3177	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	3168	8	combo	Z
    //   14	3163	9	item_a	Lnet/minecraft/world/item/ItemStack;
    //   17	3160	10	strength	D
    //   20	3157	12	d	D
    //   23	3154	14	range	D
    //   26	3151	16	x_pos	D
    //   29	3148	18	z_pos	D
    //   32	3145	20	yaw	D
    //   35	3142	22	dis	D
    //   38	3139	24	CNT6	D
    //   41	3136	26	old_cnt6	D
    //   44	3133	28	weapon_size	D
    //   47	3130	30	attack_reach	D
    //   50	3127	32	pitch	D
    //   53	3124	34	y_pos	D
    //   57	3120	36	STR1	Ljava/lang/String;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackWeakSwordProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */