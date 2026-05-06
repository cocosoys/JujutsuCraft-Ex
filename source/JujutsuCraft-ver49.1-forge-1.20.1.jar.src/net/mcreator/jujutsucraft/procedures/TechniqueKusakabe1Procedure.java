package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueKusakabe1Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: aconst_null
    //   7: astore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: iconst_0
    //   13: istore #10
    //   15: dconst_0
    //   16: dstore #11
    //   18: dconst_0
    //   19: dstore #13
    //   21: dconst_0
    //   22: dstore #15
    //   24: dconst_0
    //   25: dstore #17
    //   27: dconst_0
    //   28: dstore #19
    //   30: dconst_0
    //   31: dstore #21
    //   33: dconst_0
    //   34: dstore #23
    //   36: dconst_0
    //   37: dstore #25
    //   39: dconst_0
    //   40: dstore #27
    //   42: dconst_0
    //   43: dstore #29
    //   45: dconst_0
    //   46: dstore #31
    //   48: dconst_0
    //   49: dstore #33
    //   51: dconst_0
    //   52: dstore #35
    //   54: aload #7
    //   56: instanceof net/minecraft/world/entity/player/Player
    //   59: ifeq -> 338
    //   62: aload #7
    //   64: instanceof net/minecraft/server/level/ServerPlayer
    //   67: ifeq -> 130
    //   70: aload #7
    //   72: checkcast net/minecraft/server/level/ServerPlayer
    //   75: astore #37
    //   77: aload #37
    //   79: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   82: instanceof net/minecraft/server/level/ServerLevel
    //   85: ifeq -> 130
    //   88: aload #37
    //   90: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   93: aload #37
    //   95: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   98: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   101: new net/minecraft/resources/ResourceLocation
    //   104: dup
    //   105: ldc 'jujutsucraft:skill_new_shadow_style_lv_4'
    //   107: invokespecial <init> : (Ljava/lang/String;)V
    //   110: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   113: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   116: invokevirtual m_8193_ : ()Z
    //   119: ifeq -> 130
    //   122: ldc2_w 4.0
    //   125: dstore #31
    //   127: goto -> 357
    //   130: aload #7
    //   132: instanceof net/minecraft/server/level/ServerPlayer
    //   135: ifeq -> 198
    //   138: aload #7
    //   140: checkcast net/minecraft/server/level/ServerPlayer
    //   143: astore #38
    //   145: aload #38
    //   147: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   150: instanceof net/minecraft/server/level/ServerLevel
    //   153: ifeq -> 198
    //   156: aload #38
    //   158: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   161: aload #38
    //   163: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   166: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   169: new net/minecraft/resources/ResourceLocation
    //   172: dup
    //   173: ldc 'jujutsucraft:skill_new_shadow_style_lv_3'
    //   175: invokespecial <init> : (Ljava/lang/String;)V
    //   178: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   181: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   184: invokevirtual m_8193_ : ()Z
    //   187: ifeq -> 198
    //   190: ldc2_w 3.0
    //   193: dstore #31
    //   195: goto -> 357
    //   198: aload #7
    //   200: instanceof net/minecraft/server/level/ServerPlayer
    //   203: ifeq -> 266
    //   206: aload #7
    //   208: checkcast net/minecraft/server/level/ServerPlayer
    //   211: astore #39
    //   213: aload #39
    //   215: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   218: instanceof net/minecraft/server/level/ServerLevel
    //   221: ifeq -> 266
    //   224: aload #39
    //   226: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   229: aload #39
    //   231: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   234: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   237: new net/minecraft/resources/ResourceLocation
    //   240: dup
    //   241: ldc 'jujutsucraft:skill_new_shadow_style_lv_2'
    //   243: invokespecial <init> : (Ljava/lang/String;)V
    //   246: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   249: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   252: invokevirtual m_8193_ : ()Z
    //   255: ifeq -> 266
    //   258: ldc2_w 2.0
    //   261: dstore #31
    //   263: goto -> 357
    //   266: aload #7
    //   268: instanceof net/minecraft/server/level/ServerPlayer
    //   271: ifeq -> 332
    //   274: aload #7
    //   276: checkcast net/minecraft/server/level/ServerPlayer
    //   279: astore #40
    //   281: aload #40
    //   283: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   286: instanceof net/minecraft/server/level/ServerLevel
    //   289: ifeq -> 332
    //   292: aload #40
    //   294: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   297: aload #40
    //   299: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   302: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   305: new net/minecraft/resources/ResourceLocation
    //   308: dup
    //   309: ldc 'jujutsucraft:skill_new_shadow_style_lv_1'
    //   311: invokespecial <init> : (Ljava/lang/String;)V
    //   314: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   317: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   320: invokevirtual m_8193_ : ()Z
    //   323: ifeq -> 332
    //   326: dconst_1
    //   327: dstore #31
    //   329: goto -> 357
    //   332: dconst_1
    //   333: dstore #31
    //   335: goto -> 357
    //   338: aload #7
    //   340: instanceof net/mcreator/jujutsucraft/entity/KusakabeAtsuyaEntity
    //   343: ifeq -> 354
    //   346: ldc2_w 4.0
    //   349: dstore #31
    //   351: goto -> 357
    //   354: dconst_1
    //   355: dstore #31
    //   357: aload #7
    //   359: instanceof net/minecraft/world/entity/LivingEntity
    //   362: ifeq -> 419
    //   365: aload #7
    //   367: checkcast net/minecraft/world/entity/LivingEntity
    //   370: astore #37
    //   372: aload #37
    //   374: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   377: invokevirtual m_5776_ : ()Z
    //   380: ifne -> 419
    //   383: aload #37
    //   385: new net/minecraft/world/effect/MobEffectInstance
    //   388: dup
    //   389: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   392: invokevirtual get : ()Ljava/lang/Object;
    //   395: checkcast net/minecraft/world/effect/MobEffect
    //   398: aload #7
    //   400: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   403: ldc 'COOLDOWN_TICKS'
    //   405: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   408: d2i
    //   409: iconst_0
    //   410: iconst_0
    //   411: iconst_0
    //   412: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   415: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   418: pop
    //   419: aload #7
    //   421: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   424: ldc 'cnt7'
    //   426: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   429: dconst_0
    //   430: dcmpl
    //   431: ifne -> 1490
    //   434: aload #7
    //   436: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   439: ldc 'cnt8'
    //   441: aload #7
    //   443: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   446: ldc 'cnt8'
    //   448: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   451: dconst_1
    //   452: dadd
    //   453: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   456: dload #31
    //   458: dconst_1
    //   459: dcmpg
    //   460: ifle -> 478
    //   463: aload #7
    //   465: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   468: ldc 'cnt8'
    //   470: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   473: dconst_1
    //   474: dcmpl
    //   475: ifne -> 748
    //   478: aload #7
    //   480: instanceof net/minecraft/world/entity/LivingEntity
    //   483: ifeq -> 526
    //   486: aload #7
    //   488: checkcast net/minecraft/world/entity/LivingEntity
    //   491: astore #37
    //   493: aload #37
    //   495: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   498: invokevirtual m_5776_ : ()Z
    //   501: ifne -> 526
    //   504: aload #37
    //   506: new net/minecraft/world/effect/MobEffectInstance
    //   509: dup
    //   510: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   513: bipush #60
    //   515: bipush #9
    //   517: iconst_0
    //   518: iconst_0
    //   519: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   522: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   525: pop
    //   526: aload #7
    //   528: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   531: ldc 'cnt8'
    //   533: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   536: dconst_1
    //   537: dcmpl
    //   538: ifne -> 748
    //   541: aload #7
    //   543: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   546: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   549: new net/minecraft/resources/ResourceLocation
    //   552: dup
    //   553: ldc 'jujutsucraft:can_use_hollow_wicker_basket'
    //   555: invokespecial <init> : (Ljava/lang/String;)V
    //   558: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   561: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   564: ifne -> 675
    //   567: aload #7
    //   569: instanceof net/minecraft/world/entity/LivingEntity
    //   572: ifeq -> 599
    //   575: aload #7
    //   577: checkcast net/minecraft/world/entity/LivingEntity
    //   580: astore #37
    //   582: aload #37
    //   584: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   587: invokevirtual get : ()Ljava/lang/Object;
    //   590: checkcast net/minecraft/world/effect/MobEffect
    //   593: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   596: ifne -> 675
    //   599: aload #7
    //   601: instanceof net/minecraft/world/entity/player/Player
    //   604: ifeq -> 683
    //   607: dload #33
    //   609: dconst_1
    //   610: dcmpl
    //   611: ifeq -> 675
    //   614: dload #35
    //   616: dconst_1
    //   617: dcmpl
    //   618: ifeq -> 675
    //   621: dload #33
    //   623: ldc2_w 7.0
    //   626: dcmpl
    //   627: ifeq -> 675
    //   630: dload #35
    //   632: ldc2_w 7.0
    //   635: dcmpl
    //   636: ifeq -> 675
    //   639: dload #33
    //   641: ldc2_w 12.0
    //   644: dcmpl
    //   645: ifeq -> 675
    //   648: dload #35
    //   650: ldc2_w 12.0
    //   653: dcmpl
    //   654: ifeq -> 675
    //   657: dload #33
    //   659: ldc2_w 24.0
    //   662: dcmpl
    //   663: ifeq -> 675
    //   666: dload #35
    //   668: ldc2_w 24.0
    //   671: dcmpl
    //   672: ifne -> 683
    //   675: ldc2_w -17.0
    //   678: dstore #33
    //   680: goto -> 688
    //   683: ldc2_w -16.0
    //   686: dstore #33
    //   688: aload #7
    //   690: instanceof net/minecraft/world/entity/LivingEntity
    //   693: ifeq -> 742
    //   696: aload #7
    //   698: checkcast net/minecraft/world/entity/LivingEntity
    //   701: astore #37
    //   703: aload #37
    //   705: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   708: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   711: invokevirtual get : ()Ljava/lang/Object;
    //   714: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   717: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   720: ifeq -> 742
    //   723: aload #37
    //   725: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   728: invokevirtual get : ()Ljava/lang/Object;
    //   731: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   734: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   737: dload #33
    //   739: invokevirtual m_22100_ : (D)V
    //   742: aload_0
    //   743: aload #7
    //   745: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   748: aload #7
    //   750: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   753: ldc 'Damage'
    //   755: ldc2_w 15.0
    //   758: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   761: aload #7
    //   763: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   766: ldc 'Range'
    //   768: ldc2_w 1.5
    //   771: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   774: aload #7
    //   776: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   779: ldc 'effect'
    //   781: ldc2_w 5.0
    //   784: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   787: aload #7
    //   789: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   792: ldc 'projectile_type'
    //   794: dconst_1
    //   795: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   798: aload #7
    //   800: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   803: ldc 'swing'
    //   805: iconst_1
    //   806: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   809: aload #7
    //   811: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   814: aload #7
    //   816: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   819: ldc 'cnt8'
    //   821: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   824: dconst_1
    //   825: dsub
    //   826: dstore #33
    //   828: dload #31
    //   830: ldc2_w 4.0
    //   833: dcmpg
    //   834: iflt -> 854
    //   837: aload #7
    //   839: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   842: ldc 'cnt8'
    //   844: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   847: ldc2_w 40.0
    //   850: dcmpg
    //   851: ifgt -> 879
    //   854: dload #33
    //   856: ldc2_w 50.0
    //   859: dmul
    //   860: dconst_1
    //   861: invokestatic max : (DD)D
    //   864: dstore #33
    //   866: dload #33
    //   868: ldc2_w 160.0
    //   871: invokestatic min : (DD)D
    //   874: dstore #33
    //   876: goto -> 909
    //   879: dload #33
    //   881: ldc2_w 40.0
    //   884: dsub
    //   885: ldc2_w 50.0
    //   888: dmul
    //   889: dconst_1
    //   890: invokestatic max : (DD)D
    //   893: dstore #33
    //   895: ldc2_w 160.0
    //   898: dload #33
    //   900: dadd
    //   901: ldc2_w 640.0
    //   904: invokestatic min : (DD)D
    //   907: dstore #33
    //   909: iconst_0
    //   910: istore #37
    //   912: iload #37
    //   914: iconst_5
    //   915: if_icmpge -> 1031
    //   918: aload #7
    //   920: instanceof net/minecraft/world/entity/LivingEntity
    //   923: ifeq -> 972
    //   926: aload #7
    //   928: checkcast net/minecraft/world/entity/LivingEntity
    //   931: astore #38
    //   933: aload #38
    //   935: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   938: invokevirtual m_5776_ : ()Z
    //   941: ifne -> 972
    //   944: aload #38
    //   946: new net/minecraft/world/effect/MobEffectInstance
    //   949: dup
    //   950: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   953: invokevirtual get : ()Ljava/lang/Object;
    //   956: checkcast net/minecraft/world/effect/MobEffect
    //   959: dload #33
    //   961: d2i
    //   962: iconst_1
    //   963: iconst_1
    //   964: iconst_1
    //   965: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   968: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   971: pop
    //   972: dload #33
    //   974: ldc2_w 10.0
    //   977: dadd
    //   978: dstore #33
    //   980: dload #33
    //   982: dload #31
    //   984: ldc2_w 4.0
    //   987: dcmpg
    //   988: iflt -> 1008
    //   991: aload #7
    //   993: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   996: ldc 'cnt8'
    //   998: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1001: ldc2_w 60.0
    //   1004: dcmpg
    //   1005: ifgt -> 1014
    //   1008: sipush #640
    //   1011: goto -> 1017
    //   1014: sipush #160
    //   1017: i2d
    //   1018: dcmpl
    //   1019: ifle -> 1025
    //   1022: goto -> 1031
    //   1025: iinc #37, 1
    //   1028: goto -> 912
    //   1031: aload #7
    //   1033: invokevirtual m_20205_ : ()F
    //   1036: f2d
    //   1037: ldc2_w 0.025
    //   1040: aload #7
    //   1042: instanceof net/minecraft/world/entity/LivingEntity
    //   1045: ifeq -> 1092
    //   1048: aload #7
    //   1050: checkcast net/minecraft/world/entity/LivingEntity
    //   1053: astore #37
    //   1055: aload #37
    //   1057: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   1060: invokevirtual get : ()Ljava/lang/Object;
    //   1063: checkcast net/minecraft/world/effect/MobEffect
    //   1066: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1069: ifeq -> 1092
    //   1072: aload #37
    //   1074: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   1077: invokevirtual get : ()Ljava/lang/Object;
    //   1080: checkcast net/minecraft/world/effect/MobEffect
    //   1083: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1086: invokevirtual m_19557_ : ()I
    //   1089: goto -> 1093
    //   1092: iconst_0
    //   1093: i2d
    //   1094: dmul
    //   1095: dadd
    //   1096: dload #31
    //   1098: ldc2_w 4.0
    //   1101: dcmpl
    //   1102: iflt -> 1111
    //   1105: ldc2_w 16.0
    //   1108: goto -> 1114
    //   1111: ldc2_w 4.0
    //   1114: invokestatic min : (DD)D
    //   1117: dstore #11
    //   1119: aload #7
    //   1121: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1124: ldc 'cnt8'
    //   1126: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1129: ldc2_w 200.0
    //   1132: dcmpl
    //   1133: ifle -> 1181
    //   1136: aload #7
    //   1138: instanceof net/minecraft/world/entity/LivingEntity
    //   1141: ifeq -> 1166
    //   1144: aload #7
    //   1146: checkcast net/minecraft/world/entity/LivingEntity
    //   1149: astore #37
    //   1151: aload #37
    //   1153: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   1156: invokevirtual get : ()Ljava/lang/Object;
    //   1159: checkcast net/minecraft/world/effect/MobEffect
    //   1162: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1165: pop
    //   1166: aload #7
    //   1168: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1171: ldc_w 'skill'
    //   1174: dconst_0
    //   1175: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1178: goto -> 1490
    //   1181: aload #7
    //   1183: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1186: ldc_w 'TARGET'
    //   1189: ldc_w ''
    //   1192: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1195: new net/minecraft/world/phys/Vec3
    //   1198: dup
    //   1199: dload_1
    //   1200: dload_3
    //   1201: dload #5
    //   1203: invokespecial <init> : (DDD)V
    //   1206: astore #37
    //   1208: aload_0
    //   1209: ldc net/minecraft/world/entity/Entity
    //   1211: new net/minecraft/world/phys/AABB
    //   1214: dup
    //   1215: aload #37
    //   1217: aload #37
    //   1219: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1222: dload #11
    //   1224: ldc2_w 2.0
    //   1227: dmul
    //   1228: ldc2_w 2.0
    //   1231: ddiv
    //   1232: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1235: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1240: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1245: astore #38
    //   1247: aload #38
    //   1249: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1254: astore #39
    //   1256: aload #39
    //   1258: invokeinterface hasNext : ()Z
    //   1263: ifeq -> 1490
    //   1266: aload #39
    //   1268: invokeinterface next : ()Ljava/lang/Object;
    //   1273: checkcast net/minecraft/world/entity/Entity
    //   1276: astore #40
    //   1278: aload #7
    //   1280: aload #40
    //   1282: if_acmpeq -> 1487
    //   1285: aload #40
    //   1287: instanceof net/minecraft/world/entity/LivingEntity
    //   1290: ifeq -> 1487
    //   1293: aload #40
    //   1295: invokevirtual m_6084_ : ()Z
    //   1298: ifeq -> 1487
    //   1301: aload #7
    //   1303: invokevirtual m_20186_ : ()D
    //   1306: aload #7
    //   1308: invokevirtual m_20206_ : ()F
    //   1311: f2d
    //   1312: dadd
    //   1313: aload #40
    //   1315: invokevirtual m_20186_ : ()D
    //   1318: dcmpl
    //   1319: iflt -> 1487
    //   1322: aload #7
    //   1324: invokevirtual m_20186_ : ()D
    //   1327: aload #40
    //   1329: invokevirtual m_20186_ : ()D
    //   1332: aload #40
    //   1334: invokevirtual m_20206_ : ()F
    //   1337: f2d
    //   1338: dadd
    //   1339: dcmpg
    //   1340: ifgt -> 1487
    //   1343: aload_0
    //   1344: aload #7
    //   1346: aload #40
    //   1348: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1351: ifeq -> 1487
    //   1354: aload #7
    //   1356: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1359: ldc_w 'TARGET1'
    //   1362: aload #40
    //   1364: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1367: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1370: aload #7
    //   1372: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1375: ldc_w 'cnt1'
    //   1378: dconst_1
    //   1379: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1382: aload #7
    //   1384: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1387: ldc_w 'cnt5'
    //   1390: aload #7
    //   1392: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1395: ldc_w 'cnt5'
    //   1398: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1401: dconst_1
    //   1402: invokestatic max : (DD)D
    //   1405: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1408: aload #7
    //   1410: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1413: ldc 'cnt7'
    //   1415: dconst_1
    //   1416: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1419: aload #7
    //   1421: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1424: ldc 'cnt8'
    //   1426: dconst_0
    //   1427: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1430: aload #7
    //   1432: instanceof net/minecraft/world/entity/LivingEntity
    //   1435: ifeq -> 1454
    //   1438: aload #7
    //   1440: checkcast net/minecraft/world/entity/LivingEntity
    //   1443: astore #41
    //   1445: aload #41
    //   1447: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1450: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1453: pop
    //   1454: aload #7
    //   1456: instanceof net/minecraft/world/entity/LivingEntity
    //   1459: ifeq -> 1484
    //   1462: aload #7
    //   1464: checkcast net/minecraft/world/entity/LivingEntity
    //   1467: astore #41
    //   1469: aload #41
    //   1471: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   1474: invokevirtual get : ()Ljava/lang/Object;
    //   1477: checkcast net/minecraft/world/effect/MobEffect
    //   1480: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1483: pop
    //   1484: goto -> 1490
    //   1487: goto -> 1256
    //   1490: aload_0
    //   1491: aload #7
    //   1493: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1496: ldc_w 'TARGET1'
    //   1499: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1502: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   1505: astore #8
    //   1507: aload #7
    //   1509: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1512: ldc 'cnt7'
    //   1514: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1517: dconst_1
    //   1518: dcmpl
    //   1519: ifne -> 4368
    //   1522: aload #8
    //   1524: instanceof net/minecraft/world/entity/LivingEntity
    //   1527: ifeq -> 4340
    //   1530: aload #7
    //   1532: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1535: ldc 'cnt8'
    //   1537: aload #7
    //   1539: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1542: ldc 'cnt8'
    //   1544: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1547: dconst_1
    //   1548: dadd
    //   1549: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1552: aload #8
    //   1554: invokevirtual m_20185_ : ()D
    //   1557: aload #7
    //   1559: invokevirtual m_20185_ : ()D
    //   1562: dsub
    //   1563: invokestatic abs : (D)D
    //   1566: aload #8
    //   1568: invokevirtual m_20205_ : ()F
    //   1571: aload #7
    //   1573: invokevirtual m_20205_ : ()F
    //   1576: fadd
    //   1577: f2d
    //   1578: dsub
    //   1579: dconst_0
    //   1580: invokestatic max : (DD)D
    //   1583: ldc2_w 2.0
    //   1586: invokestatic pow : (DD)D
    //   1589: aload #8
    //   1591: invokevirtual m_20186_ : ()D
    //   1594: aload #7
    //   1596: invokevirtual m_20186_ : ()D
    //   1599: dsub
    //   1600: invokestatic abs : (D)D
    //   1603: aload #8
    //   1605: invokevirtual m_20206_ : ()F
    //   1608: aload #7
    //   1610: invokevirtual m_20206_ : ()F
    //   1613: fadd
    //   1614: f2d
    //   1615: dsub
    //   1616: dconst_0
    //   1617: invokestatic max : (DD)D
    //   1620: ldc2_w 2.0
    //   1623: invokestatic pow : (DD)D
    //   1626: dadd
    //   1627: aload #8
    //   1629: invokevirtual m_20189_ : ()D
    //   1632: aload #7
    //   1634: invokevirtual m_20189_ : ()D
    //   1637: dsub
    //   1638: invokestatic abs : (D)D
    //   1641: aload #8
    //   1643: invokevirtual m_20205_ : ()F
    //   1646: aload #7
    //   1648: invokevirtual m_20205_ : ()F
    //   1651: fadd
    //   1652: f2d
    //   1653: dsub
    //   1654: dconst_0
    //   1655: invokestatic max : (DD)D
    //   1658: ldc2_w 2.0
    //   1661: invokestatic pow : (DD)D
    //   1664: dadd
    //   1665: invokestatic sqrt : (D)D
    //   1668: dstore #11
    //   1670: aload #8
    //   1672: invokevirtual m_20185_ : ()D
    //   1675: aload #8
    //   1677: invokevirtual m_20186_ : ()D
    //   1680: aload #8
    //   1682: invokevirtual m_20206_ : ()F
    //   1685: f2d
    //   1686: ldc2_w 0.5
    //   1689: dmul
    //   1690: dadd
    //   1691: aload #8
    //   1693: invokevirtual m_20189_ : ()D
    //   1696: aload #7
    //   1698: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1701: aload #7
    //   1703: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1706: ldc_w 'x_power'
    //   1709: aload #7
    //   1711: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1714: getfield f_82479_ : D
    //   1717: ldc2_w 3.0
    //   1720: dmul
    //   1721: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1724: aload #7
    //   1726: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1729: ldc_w 'y_power'
    //   1732: aload #7
    //   1734: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1737: getfield f_82480_ : D
    //   1740: ldc2_w 3.0
    //   1743: dmul
    //   1744: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1747: aload #7
    //   1749: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1752: ldc_w 'z_power'
    //   1755: aload #7
    //   1757: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1760: getfield f_82481_ : D
    //   1763: ldc2_w 3.0
    //   1766: dmul
    //   1767: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1770: aload #7
    //   1772: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1775: ldc_w 'x_power'
    //   1778: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1781: ldc2_w 2.0
    //   1784: invokestatic pow : (DD)D
    //   1787: aload #7
    //   1789: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1792: ldc_w 'y_power'
    //   1795: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1798: ldc2_w 2.0
    //   1801: invokestatic pow : (DD)D
    //   1804: dadd
    //   1805: aload #7
    //   1807: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1810: ldc_w 'z_power'
    //   1813: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1816: ldc2_w 2.0
    //   1819: invokestatic pow : (DD)D
    //   1822: dadd
    //   1823: invokestatic sqrt : (D)D
    //   1826: dstore #29
    //   1828: dload #29
    //   1830: ldc2_w 4.0
    //   1833: dmul
    //   1834: dstore #29
    //   1836: dload #29
    //   1838: dconst_0
    //   1839: dcmpl
    //   1840: ifeq -> 4368
    //   1843: aload #7
    //   1845: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1848: ldc_w 'x_power'
    //   1851: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1854: dload #29
    //   1856: ddiv
    //   1857: dstore #21
    //   1859: aload #7
    //   1861: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1864: ldc_w 'y_power'
    //   1867: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1870: dload #29
    //   1872: ddiv
    //   1873: dstore #23
    //   1875: aload #7
    //   1877: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1880: ldc_w 'z_power'
    //   1883: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1886: dload #29
    //   1888: ddiv
    //   1889: dstore #25
    //   1891: aload #7
    //   1893: invokevirtual m_20185_ : ()D
    //   1896: dstore #13
    //   1898: aload #7
    //   1900: invokevirtual m_20186_ : ()D
    //   1903: dstore #15
    //   1905: aload #7
    //   1907: invokevirtual m_20189_ : ()D
    //   1910: dstore #17
    //   1912: iconst_1
    //   1913: istore #10
    //   1915: iconst_0
    //   1916: istore #37
    //   1918: iload #37
    //   1920: dload #29
    //   1922: ldc2_w 4.5
    //   1925: dmul
    //   1926: invokestatic round : (D)J
    //   1929: l2i
    //   1930: if_icmpge -> 2908
    //   1933: aload #8
    //   1935: invokevirtual m_20185_ : ()D
    //   1938: aload #7
    //   1940: invokevirtual m_20185_ : ()D
    //   1943: dsub
    //   1944: invokestatic abs : (D)D
    //   1947: aload #8
    //   1949: invokevirtual m_20205_ : ()F
    //   1952: aload #7
    //   1954: invokevirtual m_20205_ : ()F
    //   1957: fadd
    //   1958: f2d
    //   1959: dsub
    //   1960: dconst_0
    //   1961: invokestatic max : (DD)D
    //   1964: ldc2_w 2.0
    //   1967: invokestatic pow : (DD)D
    //   1970: aload #8
    //   1972: invokevirtual m_20186_ : ()D
    //   1975: aload #7
    //   1977: invokevirtual m_20186_ : ()D
    //   1980: dsub
    //   1981: invokestatic abs : (D)D
    //   1984: aload #8
    //   1986: invokevirtual m_20206_ : ()F
    //   1989: aload #7
    //   1991: invokevirtual m_20206_ : ()F
    //   1994: fadd
    //   1995: f2d
    //   1996: dsub
    //   1997: dconst_0
    //   1998: invokestatic max : (DD)D
    //   2001: ldc2_w 2.0
    //   2004: invokestatic pow : (DD)D
    //   2007: dadd
    //   2008: aload #8
    //   2010: invokevirtual m_20189_ : ()D
    //   2013: aload #7
    //   2015: invokevirtual m_20189_ : ()D
    //   2018: dsub
    //   2019: invokestatic abs : (D)D
    //   2022: aload #8
    //   2024: invokevirtual m_20205_ : ()F
    //   2027: aload #7
    //   2029: invokevirtual m_20205_ : ()F
    //   2032: fadd
    //   2033: f2d
    //   2034: dsub
    //   2035: dconst_0
    //   2036: invokestatic max : (DD)D
    //   2039: ldc2_w 2.0
    //   2042: invokestatic pow : (DD)D
    //   2045: dadd
    //   2046: invokestatic sqrt : (D)D
    //   2049: dstore #11
    //   2051: dload #11
    //   2053: ldc2_w 2.5
    //   2056: dcmpg
    //   2057: ifge -> 2125
    //   2060: iconst_0
    //   2061: istore #10
    //   2063: aload #8
    //   2065: invokevirtual m_20185_ : ()D
    //   2068: aload #8
    //   2070: invokevirtual m_20186_ : ()D
    //   2073: aload #8
    //   2075: invokevirtual m_20206_ : ()F
    //   2078: f2d
    //   2079: ldc2_w 0.5
    //   2082: dmul
    //   2083: dadd
    //   2084: aload #8
    //   2086: invokevirtual m_20189_ : ()D
    //   2089: aload #7
    //   2091: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   2094: aload #7
    //   2096: new net/minecraft/world/phys/Vec3
    //   2099: dup
    //   2100: dconst_0
    //   2101: dconst_0
    //   2102: dconst_0
    //   2103: invokespecial <init> : (DDD)V
    //   2106: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2109: aload #7
    //   2111: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2114: ldc 'cnt7'
    //   2116: ldc2_w 2.0
    //   2119: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2122: goto -> 2908
    //   2125: dload #15
    //   2127: dload #23
    //   2129: dadd
    //   2130: dstore #15
    //   2132: aload #7
    //   2134: astore #38
    //   2136: aload #38
    //   2138: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2141: invokevirtual m_5776_ : ()Z
    //   2144: ifne -> 2247
    //   2147: aload #38
    //   2149: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2152: ifnull -> 2247
    //   2155: aload #38
    //   2157: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2160: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2163: new net/minecraft/commands/CommandSourceStack
    //   2166: dup
    //   2167: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2170: aload #38
    //   2172: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2175: aload #38
    //   2177: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2180: aload #38
    //   2182: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2185: instanceof net/minecraft/server/level/ServerLevel
    //   2188: ifeq -> 2202
    //   2191: aload #38
    //   2193: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2196: checkcast net/minecraft/server/level/ServerLevel
    //   2199: goto -> 2203
    //   2202: aconst_null
    //   2203: iconst_4
    //   2204: aload #38
    //   2206: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2209: invokeinterface getString : ()Ljava/lang/String;
    //   2214: aload #38
    //   2216: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2219: aload #38
    //   2221: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2224: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2227: aload #38
    //   2229: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2232: dload #13
    //   2234: dload #15
    //   2236: dload #17
    //   2238: <illegal opcode> makeConcatWithConstants : (DDD)Ljava/lang/String;
    //   2243: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2246: pop
    //   2247: aload #7
    //   2249: invokevirtual m_5830_ : ()Z
    //   2252: ifne -> 2276
    //   2255: aload_0
    //   2256: dload #13
    //   2258: dload #15
    //   2260: dload #17
    //   2262: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2265: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   2270: invokevirtual m_60815_ : ()Z
    //   2273: ifeq -> 2398
    //   2276: dload #15
    //   2278: dload #23
    //   2280: dsub
    //   2281: dstore #15
    //   2283: aload #7
    //   2285: astore #38
    //   2287: aload #38
    //   2289: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2292: invokevirtual m_5776_ : ()Z
    //   2295: ifne -> 2398
    //   2298: aload #38
    //   2300: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2303: ifnull -> 2398
    //   2306: aload #38
    //   2308: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2311: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2314: new net/minecraft/commands/CommandSourceStack
    //   2317: dup
    //   2318: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2321: aload #38
    //   2323: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2326: aload #38
    //   2328: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2331: aload #38
    //   2333: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2336: instanceof net/minecraft/server/level/ServerLevel
    //   2339: ifeq -> 2353
    //   2342: aload #38
    //   2344: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2347: checkcast net/minecraft/server/level/ServerLevel
    //   2350: goto -> 2354
    //   2353: aconst_null
    //   2354: iconst_4
    //   2355: aload #38
    //   2357: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2360: invokeinterface getString : ()Ljava/lang/String;
    //   2365: aload #38
    //   2367: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2370: aload #38
    //   2372: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2375: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2378: aload #38
    //   2380: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2383: dload #13
    //   2385: dload #15
    //   2387: dload #17
    //   2389: <illegal opcode> makeConcatWithConstants : (DDD)Ljava/lang/String;
    //   2394: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2397: pop
    //   2398: dload #13
    //   2400: dload #21
    //   2402: dadd
    //   2403: dstore #13
    //   2405: aload #7
    //   2407: astore #38
    //   2409: aload #38
    //   2411: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2414: invokevirtual m_5776_ : ()Z
    //   2417: ifne -> 2520
    //   2420: aload #38
    //   2422: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2425: ifnull -> 2520
    //   2428: aload #38
    //   2430: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2433: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2436: new net/minecraft/commands/CommandSourceStack
    //   2439: dup
    //   2440: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2443: aload #38
    //   2445: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2448: aload #38
    //   2450: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2453: aload #38
    //   2455: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2458: instanceof net/minecraft/server/level/ServerLevel
    //   2461: ifeq -> 2475
    //   2464: aload #38
    //   2466: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2469: checkcast net/minecraft/server/level/ServerLevel
    //   2472: goto -> 2476
    //   2475: aconst_null
    //   2476: iconst_4
    //   2477: aload #38
    //   2479: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2482: invokeinterface getString : ()Ljava/lang/String;
    //   2487: aload #38
    //   2489: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2492: aload #38
    //   2494: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2497: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2500: aload #38
    //   2502: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2505: dload #13
    //   2507: dload #15
    //   2509: dload #17
    //   2511: <illegal opcode> makeConcatWithConstants : (DDD)Ljava/lang/String;
    //   2516: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2519: pop
    //   2520: aload #7
    //   2522: invokevirtual m_5830_ : ()Z
    //   2525: ifeq -> 2650
    //   2528: dload #13
    //   2530: dload #21
    //   2532: dsub
    //   2533: dstore #13
    //   2535: aload #7
    //   2537: astore #38
    //   2539: aload #38
    //   2541: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2544: invokevirtual m_5776_ : ()Z
    //   2547: ifne -> 2650
    //   2550: aload #38
    //   2552: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2555: ifnull -> 2650
    //   2558: aload #38
    //   2560: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2563: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2566: new net/minecraft/commands/CommandSourceStack
    //   2569: dup
    //   2570: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2573: aload #38
    //   2575: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2578: aload #38
    //   2580: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2583: aload #38
    //   2585: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2588: instanceof net/minecraft/server/level/ServerLevel
    //   2591: ifeq -> 2605
    //   2594: aload #38
    //   2596: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2599: checkcast net/minecraft/server/level/ServerLevel
    //   2602: goto -> 2606
    //   2605: aconst_null
    //   2606: iconst_4
    //   2607: aload #38
    //   2609: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2612: invokeinterface getString : ()Ljava/lang/String;
    //   2617: aload #38
    //   2619: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2622: aload #38
    //   2624: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2627: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2630: aload #38
    //   2632: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2635: dload #13
    //   2637: dload #15
    //   2639: dload #17
    //   2641: <illegal opcode> makeConcatWithConstants : (DDD)Ljava/lang/String;
    //   2646: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2649: pop
    //   2650: dload #17
    //   2652: dload #25
    //   2654: dadd
    //   2655: dstore #17
    //   2657: aload #7
    //   2659: astore #38
    //   2661: aload #38
    //   2663: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2666: invokevirtual m_5776_ : ()Z
    //   2669: ifne -> 2772
    //   2672: aload #38
    //   2674: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2677: ifnull -> 2772
    //   2680: aload #38
    //   2682: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2685: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2688: new net/minecraft/commands/CommandSourceStack
    //   2691: dup
    //   2692: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2695: aload #38
    //   2697: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2700: aload #38
    //   2702: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2705: aload #38
    //   2707: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2710: instanceof net/minecraft/server/level/ServerLevel
    //   2713: ifeq -> 2727
    //   2716: aload #38
    //   2718: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2721: checkcast net/minecraft/server/level/ServerLevel
    //   2724: goto -> 2728
    //   2727: aconst_null
    //   2728: iconst_4
    //   2729: aload #38
    //   2731: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2734: invokeinterface getString : ()Ljava/lang/String;
    //   2739: aload #38
    //   2741: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2744: aload #38
    //   2746: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2749: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2752: aload #38
    //   2754: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2757: dload #13
    //   2759: dload #15
    //   2761: dload #17
    //   2763: <illegal opcode> makeConcatWithConstants : (DDD)Ljava/lang/String;
    //   2768: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2771: pop
    //   2772: aload #7
    //   2774: invokevirtual m_5830_ : ()Z
    //   2777: ifeq -> 2902
    //   2780: dload #17
    //   2782: dload #25
    //   2784: dsub
    //   2785: dstore #17
    //   2787: aload #7
    //   2789: astore #38
    //   2791: aload #38
    //   2793: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2796: invokevirtual m_5776_ : ()Z
    //   2799: ifne -> 2902
    //   2802: aload #38
    //   2804: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2807: ifnull -> 2902
    //   2810: aload #38
    //   2812: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2815: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2818: new net/minecraft/commands/CommandSourceStack
    //   2821: dup
    //   2822: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2825: aload #38
    //   2827: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2830: aload #38
    //   2832: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2835: aload #38
    //   2837: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2840: instanceof net/minecraft/server/level/ServerLevel
    //   2843: ifeq -> 2857
    //   2846: aload #38
    //   2848: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2851: checkcast net/minecraft/server/level/ServerLevel
    //   2854: goto -> 2858
    //   2857: aconst_null
    //   2858: iconst_4
    //   2859: aload #38
    //   2861: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2864: invokeinterface getString : ()Ljava/lang/String;
    //   2869: aload #38
    //   2871: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2874: aload #38
    //   2876: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2879: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2882: aload #38
    //   2884: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2887: dload #13
    //   2889: dload #15
    //   2891: dload #17
    //   2893: <illegal opcode> makeConcatWithConstants : (DDD)Ljava/lang/String;
    //   2898: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2901: pop
    //   2902: iinc #37, 1
    //   2905: goto -> 1918
    //   2908: iconst_0
    //   2909: istore #37
    //   2911: iload #37
    //   2913: bipush #8
    //   2915: if_icmpge -> 4337
    //   2918: aload #8
    //   2920: invokevirtual m_20185_ : ()D
    //   2923: aload #7
    //   2925: invokevirtual m_20185_ : ()D
    //   2928: dsub
    //   2929: invokestatic abs : (D)D
    //   2932: aload #8
    //   2934: invokevirtual m_20205_ : ()F
    //   2937: aload #7
    //   2939: invokevirtual m_20205_ : ()F
    //   2942: fadd
    //   2943: f2d
    //   2944: dsub
    //   2945: dconst_0
    //   2946: invokestatic max : (DD)D
    //   2949: ldc2_w 2.0
    //   2952: invokestatic pow : (DD)D
    //   2955: aload #8
    //   2957: invokevirtual m_20186_ : ()D
    //   2960: aload #7
    //   2962: invokevirtual m_20186_ : ()D
    //   2965: dsub
    //   2966: invokestatic abs : (D)D
    //   2969: aload #8
    //   2971: invokevirtual m_20206_ : ()F
    //   2974: aload #7
    //   2976: invokevirtual m_20206_ : ()F
    //   2979: fadd
    //   2980: f2d
    //   2981: dsub
    //   2982: dconst_0
    //   2983: invokestatic max : (DD)D
    //   2986: ldc2_w 2.0
    //   2989: invokestatic pow : (DD)D
    //   2992: dadd
    //   2993: aload #8
    //   2995: invokevirtual m_20189_ : ()D
    //   2998: aload #7
    //   3000: invokevirtual m_20189_ : ()D
    //   3003: dsub
    //   3004: invokestatic abs : (D)D
    //   3007: aload #8
    //   3009: invokevirtual m_20205_ : ()F
    //   3012: aload #7
    //   3014: invokevirtual m_20205_ : ()F
    //   3017: fadd
    //   3018: f2d
    //   3019: dsub
    //   3020: dconst_0
    //   3021: invokestatic max : (DD)D
    //   3024: ldc2_w 2.0
    //   3027: invokestatic pow : (DD)D
    //   3030: dadd
    //   3031: invokestatic sqrt : (D)D
    //   3034: dstore #11
    //   3036: dload #11
    //   3038: ldc2_w 2.5
    //   3041: dcmpg
    //   3042: ifge -> 3110
    //   3045: iconst_0
    //   3046: istore #10
    //   3048: aload #8
    //   3050: invokevirtual m_20185_ : ()D
    //   3053: aload #8
    //   3055: invokevirtual m_20186_ : ()D
    //   3058: aload #8
    //   3060: invokevirtual m_20206_ : ()F
    //   3063: f2d
    //   3064: ldc2_w 0.5
    //   3067: dmul
    //   3068: dadd
    //   3069: aload #8
    //   3071: invokevirtual m_20189_ : ()D
    //   3074: aload #7
    //   3076: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   3079: aload #7
    //   3081: new net/minecraft/world/phys/Vec3
    //   3084: dup
    //   3085: dconst_0
    //   3086: dconst_0
    //   3087: dconst_0
    //   3088: invokespecial <init> : (DDD)V
    //   3091: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   3094: aload #7
    //   3096: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3099: ldc 'cnt7'
    //   3101: ldc2_w 2.0
    //   3104: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3107: goto -> 4337
    //   3110: iconst_1
    //   3111: istore #9
    //   3113: dconst_0
    //   3114: dstore #27
    //   3116: iconst_0
    //   3117: istore #38
    //   3119: iload #38
    //   3121: aload #7
    //   3123: invokevirtual m_20206_ : ()F
    //   3126: fconst_0
    //   3127: fadd
    //   3128: f2d
    //   3129: invokestatic ceil : (D)D
    //   3132: d2i
    //   3133: if_icmpge -> 3214
    //   3136: aload_0
    //   3137: dload #13
    //   3139: dload #21
    //   3141: dadd
    //   3142: dload #15
    //   3144: dload #23
    //   3146: dadd
    //   3147: dload #27
    //   3149: dadd
    //   3150: dload #17
    //   3152: dload #25
    //   3154: dadd
    //   3155: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3158: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   3163: invokevirtual m_60815_ : ()Z
    //   3166: ifne -> 3196
    //   3169: aload_0
    //   3170: dload #13
    //   3172: dload #15
    //   3174: dload #23
    //   3176: dadd
    //   3177: dload #27
    //   3179: dadd
    //   3180: dload #17
    //   3182: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3185: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   3190: invokevirtual m_60815_ : ()Z
    //   3193: ifeq -> 3202
    //   3196: iconst_0
    //   3197: istore #9
    //   3199: goto -> 3214
    //   3202: dload #27
    //   3204: dconst_1
    //   3205: dadd
    //   3206: dstore #27
    //   3208: iinc #38, 1
    //   3211: goto -> 3119
    //   3214: iload #9
    //   3216: ifeq -> 3243
    //   3219: dload #13
    //   3221: dload #21
    //   3223: dadd
    //   3224: dstore #13
    //   3226: dload #15
    //   3228: dload #23
    //   3230: dadd
    //   3231: dstore #15
    //   3233: dload #17
    //   3235: dload #25
    //   3237: dadd
    //   3238: dstore #17
    //   3240: goto -> 4302
    //   3243: dconst_0
    //   3244: dstore #19
    //   3246: iconst_0
    //   3247: istore #38
    //   3249: iload #38
    //   3251: dload #29
    //   3253: ldc2_w 2.0
    //   3256: dmul
    //   3257: dconst_1
    //   3258: invokestatic max : (DD)D
    //   3261: invokestatic round : (D)J
    //   3264: l2i
    //   3265: if_icmpge -> 3511
    //   3268: aload_0
    //   3269: dload #13
    //   3271: dload #21
    //   3273: dadd
    //   3274: dload #15
    //   3276: dload #23
    //   3278: dadd
    //   3279: dload #19
    //   3281: dadd
    //   3282: dload #17
    //   3284: dload #25
    //   3286: dadd
    //   3287: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3290: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   3295: invokevirtual m_60815_ : ()Z
    //   3298: ifeq -> 3350
    //   3301: aload_0
    //   3302: dload #13
    //   3304: dload #15
    //   3306: dload #23
    //   3308: dadd
    //   3309: dload #15
    //   3311: invokestatic max : (DD)D
    //   3314: dload #19
    //   3316: dadd
    //   3317: dload #17
    //   3319: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3322: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   3327: invokevirtual m_60815_ : ()Z
    //   3330: ifeq -> 3339
    //   3333: iconst_0
    //   3334: istore #9
    //   3336: goto -> 3511
    //   3339: dload #19
    //   3341: ldc2_w 0.5
    //   3344: dadd
    //   3345: dstore #19
    //   3347: goto -> 3505
    //   3350: iconst_1
    //   3351: istore #9
    //   3353: dconst_0
    //   3354: dstore #27
    //   3356: iconst_0
    //   3357: istore #39
    //   3359: iload #39
    //   3361: aload #7
    //   3363: invokevirtual m_20206_ : ()F
    //   3366: f2d
    //   3367: invokestatic ceil : (D)D
    //   3370: d2i
    //   3371: if_icmpge -> 3491
    //   3374: aload_0
    //   3375: dload #13
    //   3377: dload #21
    //   3379: dadd
    //   3380: dload #15
    //   3382: dload #23
    //   3384: dadd
    //   3385: dload #19
    //   3387: dadd
    //   3388: dload #27
    //   3390: dadd
    //   3391: dload #17
    //   3393: dload #25
    //   3395: dadd
    //   3396: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3399: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   3404: invokevirtual m_60815_ : ()Z
    //   3407: ifne -> 3473
    //   3410: aload_0
    //   3411: dload #13
    //   3413: dload #15
    //   3415: dload #19
    //   3417: dadd
    //   3418: dload #27
    //   3420: dadd
    //   3421: dload #17
    //   3423: dload #25
    //   3425: dadd
    //   3426: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3429: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   3434: invokevirtual m_60815_ : ()Z
    //   3437: ifne -> 3473
    //   3440: aload_0
    //   3441: dload #13
    //   3443: dload #15
    //   3445: dload #23
    //   3447: dadd
    //   3448: dload #19
    //   3450: dadd
    //   3451: dload #27
    //   3453: dadd
    //   3454: dload #17
    //   3456: dload #25
    //   3458: dadd
    //   3459: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3462: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   3467: invokevirtual m_60815_ : ()Z
    //   3470: ifeq -> 3479
    //   3473: iconst_0
    //   3474: istore #9
    //   3476: goto -> 3491
    //   3479: dload #27
    //   3481: dconst_1
    //   3482: dadd
    //   3483: dstore #27
    //   3485: iinc #39, 1
    //   3488: goto -> 3359
    //   3491: iload #9
    //   3493: ifeq -> 3499
    //   3496: goto -> 3511
    //   3499: dload #19
    //   3501: dconst_1
    //   3502: dadd
    //   3503: dstore #19
    //   3505: iinc #38, 1
    //   3508: goto -> 3249
    //   3511: iload #9
    //   3513: ifeq -> 4302
    //   3516: dload #15
    //   3518: dload #23
    //   3520: dadd
    //   3521: dload #19
    //   3523: dadd
    //   3524: dstore #15
    //   3526: aload #7
    //   3528: astore #38
    //   3530: aload #38
    //   3532: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3535: invokevirtual m_5776_ : ()Z
    //   3538: ifne -> 3641
    //   3541: aload #38
    //   3543: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3546: ifnull -> 3641
    //   3549: aload #38
    //   3551: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3554: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   3557: new net/minecraft/commands/CommandSourceStack
    //   3560: dup
    //   3561: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   3564: aload #38
    //   3566: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3569: aload #38
    //   3571: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   3574: aload #38
    //   3576: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3579: instanceof net/minecraft/server/level/ServerLevel
    //   3582: ifeq -> 3596
    //   3585: aload #38
    //   3587: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3590: checkcast net/minecraft/server/level/ServerLevel
    //   3593: goto -> 3597
    //   3596: aconst_null
    //   3597: iconst_4
    //   3598: aload #38
    //   3600: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   3603: invokeinterface getString : ()Ljava/lang/String;
    //   3608: aload #38
    //   3610: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   3613: aload #38
    //   3615: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3618: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3621: aload #38
    //   3623: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   3626: dload #13
    //   3628: dload #15
    //   3630: dload #17
    //   3632: <illegal opcode> makeConcatWithConstants : (DDD)Ljava/lang/String;
    //   3637: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   3640: pop
    //   3641: aload #7
    //   3643: invokevirtual m_5830_ : ()Z
    //   3646: ifne -> 3670
    //   3649: aload_0
    //   3650: dload #13
    //   3652: dload #15
    //   3654: dload #17
    //   3656: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3659: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   3664: invokevirtual m_60815_ : ()Z
    //   3667: ifeq -> 3795
    //   3670: dload #15
    //   3672: dload #23
    //   3674: dsub
    //   3675: dload #19
    //   3677: dsub
    //   3678: dstore #15
    //   3680: aload #7
    //   3682: astore #38
    //   3684: aload #38
    //   3686: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3689: invokevirtual m_5776_ : ()Z
    //   3692: ifne -> 3795
    //   3695: aload #38
    //   3697: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3700: ifnull -> 3795
    //   3703: aload #38
    //   3705: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3708: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   3711: new net/minecraft/commands/CommandSourceStack
    //   3714: dup
    //   3715: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   3718: aload #38
    //   3720: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3723: aload #38
    //   3725: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   3728: aload #38
    //   3730: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3733: instanceof net/minecraft/server/level/ServerLevel
    //   3736: ifeq -> 3750
    //   3739: aload #38
    //   3741: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3744: checkcast net/minecraft/server/level/ServerLevel
    //   3747: goto -> 3751
    //   3750: aconst_null
    //   3751: iconst_4
    //   3752: aload #38
    //   3754: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   3757: invokeinterface getString : ()Ljava/lang/String;
    //   3762: aload #38
    //   3764: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   3767: aload #38
    //   3769: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3772: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3775: aload #38
    //   3777: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   3780: dload #13
    //   3782: dload #15
    //   3784: dload #17
    //   3786: <illegal opcode> makeConcatWithConstants : (DDD)Ljava/lang/String;
    //   3791: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   3794: pop
    //   3795: dload #13
    //   3797: dload #21
    //   3799: dadd
    //   3800: dstore #13
    //   3802: aload #7
    //   3804: astore #38
    //   3806: aload #38
    //   3808: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3811: invokevirtual m_5776_ : ()Z
    //   3814: ifne -> 3917
    //   3817: aload #38
    //   3819: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3822: ifnull -> 3917
    //   3825: aload #38
    //   3827: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3830: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   3833: new net/minecraft/commands/CommandSourceStack
    //   3836: dup
    //   3837: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   3840: aload #38
    //   3842: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3845: aload #38
    //   3847: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   3850: aload #38
    //   3852: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3855: instanceof net/minecraft/server/level/ServerLevel
    //   3858: ifeq -> 3872
    //   3861: aload #38
    //   3863: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3866: checkcast net/minecraft/server/level/ServerLevel
    //   3869: goto -> 3873
    //   3872: aconst_null
    //   3873: iconst_4
    //   3874: aload #38
    //   3876: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   3879: invokeinterface getString : ()Ljava/lang/String;
    //   3884: aload #38
    //   3886: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   3889: aload #38
    //   3891: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3894: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3897: aload #38
    //   3899: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   3902: dload #13
    //   3904: dload #15
    //   3906: dload #17
    //   3908: <illegal opcode> makeConcatWithConstants : (DDD)Ljava/lang/String;
    //   3913: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   3916: pop
    //   3917: aload #7
    //   3919: invokevirtual m_5830_ : ()Z
    //   3922: ifeq -> 4047
    //   3925: dload #13
    //   3927: dload #21
    //   3929: dsub
    //   3930: dstore #13
    //   3932: aload #7
    //   3934: astore #38
    //   3936: aload #38
    //   3938: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3941: invokevirtual m_5776_ : ()Z
    //   3944: ifne -> 4047
    //   3947: aload #38
    //   3949: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3952: ifnull -> 4047
    //   3955: aload #38
    //   3957: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3960: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   3963: new net/minecraft/commands/CommandSourceStack
    //   3966: dup
    //   3967: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   3970: aload #38
    //   3972: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3975: aload #38
    //   3977: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   3980: aload #38
    //   3982: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3985: instanceof net/minecraft/server/level/ServerLevel
    //   3988: ifeq -> 4002
    //   3991: aload #38
    //   3993: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3996: checkcast net/minecraft/server/level/ServerLevel
    //   3999: goto -> 4003
    //   4002: aconst_null
    //   4003: iconst_4
    //   4004: aload #38
    //   4006: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   4009: invokeinterface getString : ()Ljava/lang/String;
    //   4014: aload #38
    //   4016: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   4019: aload #38
    //   4021: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4024: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4027: aload #38
    //   4029: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   4032: dload #13
    //   4034: dload #15
    //   4036: dload #17
    //   4038: <illegal opcode> makeConcatWithConstants : (DDD)Ljava/lang/String;
    //   4043: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   4046: pop
    //   4047: dload #17
    //   4049: dload #25
    //   4051: dadd
    //   4052: dstore #17
    //   4054: aload #7
    //   4056: astore #38
    //   4058: aload #38
    //   4060: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4063: invokevirtual m_5776_ : ()Z
    //   4066: ifne -> 4169
    //   4069: aload #38
    //   4071: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4074: ifnull -> 4169
    //   4077: aload #38
    //   4079: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4082: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   4085: new net/minecraft/commands/CommandSourceStack
    //   4088: dup
    //   4089: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   4092: aload #38
    //   4094: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   4097: aload #38
    //   4099: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   4102: aload #38
    //   4104: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4107: instanceof net/minecraft/server/level/ServerLevel
    //   4110: ifeq -> 4124
    //   4113: aload #38
    //   4115: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4118: checkcast net/minecraft/server/level/ServerLevel
    //   4121: goto -> 4125
    //   4124: aconst_null
    //   4125: iconst_4
    //   4126: aload #38
    //   4128: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   4131: invokeinterface getString : ()Ljava/lang/String;
    //   4136: aload #38
    //   4138: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   4141: aload #38
    //   4143: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4146: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4149: aload #38
    //   4151: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   4154: dload #13
    //   4156: dload #15
    //   4158: dload #17
    //   4160: <illegal opcode> makeConcatWithConstants : (DDD)Ljava/lang/String;
    //   4165: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   4168: pop
    //   4169: aload #7
    //   4171: invokevirtual m_5830_ : ()Z
    //   4174: ifeq -> 4331
    //   4177: dload #17
    //   4179: dload #25
    //   4181: dsub
    //   4182: dstore #17
    //   4184: aload #7
    //   4186: astore #38
    //   4188: aload #38
    //   4190: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4193: invokevirtual m_5776_ : ()Z
    //   4196: ifne -> 4299
    //   4199: aload #38
    //   4201: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4204: ifnull -> 4299
    //   4207: aload #38
    //   4209: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4212: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   4215: new net/minecraft/commands/CommandSourceStack
    //   4218: dup
    //   4219: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   4222: aload #38
    //   4224: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   4227: aload #38
    //   4229: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   4232: aload #38
    //   4234: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4237: instanceof net/minecraft/server/level/ServerLevel
    //   4240: ifeq -> 4254
    //   4243: aload #38
    //   4245: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4248: checkcast net/minecraft/server/level/ServerLevel
    //   4251: goto -> 4255
    //   4254: aconst_null
    //   4255: iconst_4
    //   4256: aload #38
    //   4258: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   4261: invokeinterface getString : ()Ljava/lang/String;
    //   4266: aload #38
    //   4268: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   4271: aload #38
    //   4273: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4276: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4279: aload #38
    //   4281: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   4284: dload #13
    //   4286: dload #15
    //   4288: dload #17
    //   4290: <illegal opcode> makeConcatWithConstants : (DDD)Ljava/lang/String;
    //   4295: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   4298: pop
    //   4299: goto -> 4331
    //   4302: iload #9
    //   4304: ifeq -> 4337
    //   4307: dload #13
    //   4309: dload #21
    //   4311: dadd
    //   4312: dstore #13
    //   4314: dload #15
    //   4316: dload #23
    //   4318: dadd
    //   4319: dload #19
    //   4321: dadd
    //   4322: dstore #15
    //   4324: dload #17
    //   4326: dload #25
    //   4328: dadd
    //   4329: dstore #17
    //   4331: iinc #37, 1
    //   4334: goto -> 2911
    //   4337: goto -> 4368
    //   4340: aload #7
    //   4342: new net/minecraft/world/phys/Vec3
    //   4345: dup
    //   4346: dconst_0
    //   4347: dconst_0
    //   4348: dconst_0
    //   4349: invokespecial <init> : (DDD)V
    //   4352: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   4355: aload #7
    //   4357: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4360: ldc 'cnt7'
    //   4362: ldc2_w 2.0
    //   4365: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4368: aload #7
    //   4370: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4373: ldc 'cnt7'
    //   4375: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4378: dconst_1
    //   4379: dcmpl
    //   4380: ifle -> 4711
    //   4383: dload #31
    //   4385: ldc2_w 3.0
    //   4388: dcmpl
    //   4389: iflt -> 4582
    //   4392: aload #7
    //   4394: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4397: ldc_w 'cnt5'
    //   4400: aload #7
    //   4402: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4405: ldc_w 'cnt5'
    //   4408: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4411: dconst_1
    //   4412: dadd
    //   4413: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4416: aload #7
    //   4418: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4421: ldc_w 'cnt5'
    //   4424: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4427: dload #31
    //   4429: ldc2_w 3.0
    //   4432: dcmpl
    //   4433: ifne -> 4441
    //   4436: bipush #25
    //   4438: goto -> 4443
    //   4441: bipush #50
    //   4443: i2d
    //   4444: dcmpg
    //   4445: ifgt -> 4551
    //   4448: aload #7
    //   4450: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4453: ldc_w 'cnt2'
    //   4456: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4459: dconst_0
    //   4460: dcmpl
    //   4461: ifle -> 4610
    //   4464: aload #7
    //   4466: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4469: ldc_w 'cnt1'
    //   4472: dconst_1
    //   4473: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4476: aload #7
    //   4478: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4481: ldc_w 'cnt2'
    //   4484: dconst_0
    //   4485: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4488: aload #7
    //   4490: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4493: ldc_w 'cnt6'
    //   4496: ldc2_w 2.5
    //   4499: aload #7
    //   4501: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4504: ldc_w 'cnt5'
    //   4507: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4510: ldc2_w 0.01
    //   4513: dmul
    //   4514: ldc2_w 0.5
    //   4517: invokestatic min : (DD)D
    //   4520: dadd
    //   4521: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4524: aload #7
    //   4526: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4529: ldc 'cnt7'
    //   4531: dconst_1
    //   4532: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4535: aload #7
    //   4537: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4540: ldc 'cnt8'
    //   4542: ldc2_w 18.0
    //   4545: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4548: goto -> 4610
    //   4551: aload #7
    //   4553: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4556: ldc_w 'cnt6'
    //   4559: ldc2_w 10.0
    //   4562: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4565: aload #7
    //   4567: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4570: ldc_w 'cnt5'
    //   4573: ldc2_w 100.0
    //   4576: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4579: goto -> 4610
    //   4582: aload #7
    //   4584: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4587: ldc_w 'cnt6'
    //   4590: ldc2_w 10.0
    //   4593: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4596: aload #7
    //   4598: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4601: ldc_w 'cnt5'
    //   4604: ldc2_w 100.0
    //   4607: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4610: iconst_0
    //   4611: istore #37
    //   4613: iload #37
    //   4615: iconst_5
    //   4616: if_icmpge -> 4656
    //   4619: aload_0
    //   4620: dload_1
    //   4621: dload_3
    //   4622: dload #5
    //   4624: aload #7
    //   4626: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   4629: aload #7
    //   4631: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4634: ldc_w 'cnt5'
    //   4637: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4640: ldc2_w 100.0
    //   4643: dcmpl
    //   4644: iflt -> 4650
    //   4647: goto -> 4656
    //   4650: iinc #37, 1
    //   4653: goto -> 4613
    //   4656: aload #7
    //   4658: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4661: ldc 'cnt7'
    //   4663: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4666: dconst_1
    //   4667: dcmpl
    //   4668: ifne -> 4711
    //   4671: aload #8
    //   4673: instanceof net/minecraft/world/entity/LivingEntity
    //   4676: ifeq -> 4711
    //   4679: aload #8
    //   4681: invokevirtual m_6084_ : ()Z
    //   4684: ifne -> 4711
    //   4687: aload #7
    //   4689: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4692: ldc 'cnt7'
    //   4694: dconst_0
    //   4695: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4698: aload #7
    //   4700: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4703: ldc 'cnt8'
    //   4705: ldc2_w 100.0
    //   4708: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4711: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #28	-> 0
    //   #29	-> 5
    //   #30	-> 6
    //   #31	-> 9
    //   #32	-> 12
    //   #33	-> 15
    //   #34	-> 18
    //   #35	-> 21
    //   #36	-> 24
    //   #37	-> 27
    //   #38	-> 30
    //   #39	-> 33
    //   #40	-> 36
    //   #41	-> 39
    //   #42	-> 42
    //   #43	-> 45
    //   #44	-> 48
    //   #45	-> 51
    //   #46	-> 54
    //   #47	-> 62
    //   #48	-> 90
    //   #49	-> 122
    //   #50	-> 130
    //   #51	-> 158
    //   #52	-> 190
    //   #53	-> 198
    //   #54	-> 226
    //   #55	-> 258
    //   #56	-> 266
    //   #57	-> 294
    //   #58	-> 326
    //   #60	-> 332
    //   #63	-> 338
    //   #64	-> 346
    //   #66	-> 354
    //   #69	-> 357
    //   #70	-> 383
    //   #71	-> 419
    //   #72	-> 434
    //   #73	-> 456
    //   #74	-> 478
    //   #75	-> 504
    //   #76	-> 526
    //   #77	-> 541
    //   #78	-> 575
    //   #80	-> 675
    //   #82	-> 683
    //   #84	-> 688
    //   #85	-> 723
    //   #86	-> 742
    //   #89	-> 748
    //   #90	-> 761
    //   #91	-> 774
    //   #92	-> 787
    //   #93	-> 798
    //   #94	-> 809
    //   #95	-> 814
    //   #96	-> 828
    //   #97	-> 854
    //   #98	-> 866
    //   #100	-> 879
    //   #101	-> 895
    //   #103	-> 909
    //   #104	-> 918
    //   #105	-> 944
    //   #106	-> 972
    //   #107	-> 980
    //   #108	-> 1022
    //   #103	-> 1025
    //   #112	-> 1031
    //   #113	-> 1096
    //   #111	-> 1114
    //   #114	-> 1119
    //   #115	-> 1136
    //   #116	-> 1151
    //   #117	-> 1166
    //   #119	-> 1181
    //   #121	-> 1195
    //   #122	-> 1208
    //   #123	-> 1247
    //   #124	-> 1278
    //   #125	-> 1285
    //   #126	-> 1301
    //   #127	-> 1343
    //   #128	-> 1354
    //   #129	-> 1370
    //   #130	-> 1382
    //   #131	-> 1408
    //   #132	-> 1419
    //   #133	-> 1430
    //   #134	-> 1445
    //   #135	-> 1454
    //   #136	-> 1469
    //   #137	-> 1484
    //   #142	-> 1487
    //   #146	-> 1490
    //   #147	-> 1507
    //   #148	-> 1522
    //   #149	-> 1530
    //   #150	-> 1552
    //   #151	-> 1591
    //   #152	-> 1629
    //   #150	-> 1665
    //   #153	-> 1670
    //   #154	-> 1701
    //   #155	-> 1724
    //   #156	-> 1747
    //   #157	-> 1770
    //   #158	-> 1828
    //   #159	-> 1836
    //   #160	-> 1843
    //   #161	-> 1859
    //   #162	-> 1875
    //   #163	-> 1891
    //   #164	-> 1898
    //   #165	-> 1905
    //   #166	-> 1912
    //   #167	-> 1915
    //   #168	-> 1933
    //   #169	-> 1972
    //   #170	-> 2010
    //   #168	-> 2046
    //   #171	-> 2051
    //   #172	-> 2060
    //   #173	-> 2063
    //   #174	-> 2094
    //   #175	-> 2109
    //   #176	-> 2122
    //   #178	-> 2125
    //   #180	-> 2132
    //   #181	-> 2136
    //   #182	-> 2155
    //   #183	-> 2206
    //   #182	-> 2243
    //   #186	-> 2247
    //   #187	-> 2276
    //   #189	-> 2283
    //   #190	-> 2287
    //   #191	-> 2306
    //   #192	-> 2357
    //   #191	-> 2394
    //   #196	-> 2398
    //   #198	-> 2405
    //   #199	-> 2409
    //   #200	-> 2428
    //   #201	-> 2479
    //   #200	-> 2516
    //   #204	-> 2520
    //   #205	-> 2528
    //   #207	-> 2535
    //   #208	-> 2539
    //   #209	-> 2558
    //   #210	-> 2609
    //   #209	-> 2646
    //   #214	-> 2650
    //   #216	-> 2657
    //   #217	-> 2661
    //   #218	-> 2680
    //   #219	-> 2731
    //   #218	-> 2768
    //   #222	-> 2772
    //   #223	-> 2780
    //   #225	-> 2787
    //   #226	-> 2791
    //   #227	-> 2810
    //   #228	-> 2861
    //   #227	-> 2898
    //   #167	-> 2902
    //   #233	-> 2908
    //   #234	-> 2918
    //   #235	-> 2957
    //   #236	-> 2995
    //   #234	-> 3031
    //   #237	-> 3036
    //   #238	-> 3045
    //   #239	-> 3048
    //   #240	-> 3079
    //   #241	-> 3094
    //   #242	-> 3107
    //   #244	-> 3110
    //   #245	-> 3113
    //   #246	-> 3116
    //   #247	-> 3136
    //   #248	-> 3196
    //   #249	-> 3199
    //   #251	-> 3202
    //   #246	-> 3208
    //   #254	-> 3214
    //   #255	-> 3219
    //   #256	-> 3226
    //   #257	-> 3233
    //   #259	-> 3243
    //   #260	-> 3246
    //   #261	-> 3268
    //   #262	-> 3301
    //   #263	-> 3333
    //   #264	-> 3336
    //   #266	-> 3339
    //   #268	-> 3350
    //   #269	-> 3353
    //   #270	-> 3356
    //   #271	-> 3374
    //   #272	-> 3426
    //   #273	-> 3459
    //   #274	-> 3473
    //   #275	-> 3476
    //   #277	-> 3479
    //   #270	-> 3485
    //   #280	-> 3491
    //   #281	-> 3496
    //   #283	-> 3499
    //   #260	-> 3505
    //   #286	-> 3511
    //   #287	-> 3516
    //   #289	-> 3526
    //   #290	-> 3530
    //   #291	-> 3549
    //   #292	-> 3574
    //   #291	-> 3637
    //   #296	-> 3641
    //   #297	-> 3670
    //   #299	-> 3680
    //   #300	-> 3684
    //   #301	-> 3703
    //   #302	-> 3728
    //   #301	-> 3791
    //   #307	-> 3795
    //   #309	-> 3802
    //   #310	-> 3806
    //   #311	-> 3825
    //   #312	-> 3850
    //   #311	-> 3913
    //   #316	-> 3917
    //   #317	-> 3925
    //   #319	-> 3932
    //   #320	-> 3936
    //   #321	-> 3955
    //   #322	-> 3980
    //   #321	-> 4043
    //   #327	-> 4047
    //   #329	-> 4054
    //   #330	-> 4058
    //   #331	-> 4077
    //   #332	-> 4102
    //   #331	-> 4165
    //   #336	-> 4169
    //   #337	-> 4177
    //   #339	-> 4184
    //   #340	-> 4188
    //   #341	-> 4207
    //   #342	-> 4232
    //   #341	-> 4295
    //   #345	-> 4299
    //   #350	-> 4302
    //   #351	-> 4307
    //   #352	-> 4314
    //   #353	-> 4324
    //   #233	-> 4331
    //   #360	-> 4340
    //   #361	-> 4355
    //   #364	-> 4368
    //   #365	-> 4383
    //   #366	-> 4392
    //   #367	-> 4416
    //   #368	-> 4448
    //   #369	-> 4464
    //   #370	-> 4476
    //   #371	-> 4488
    //   #372	-> 4524
    //   #373	-> 4535
    //   #376	-> 4551
    //   #377	-> 4565
    //   #380	-> 4582
    //   #381	-> 4596
    //   #383	-> 4610
    //   #384	-> 4619
    //   #385	-> 4629
    //   #386	-> 4647
    //   #383	-> 4650
    //   #389	-> 4656
    //   #390	-> 4671
    //   #391	-> 4679
    //   #392	-> 4687
    //   #393	-> 4698
    //   #398	-> 4711
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   77	53	37	_plr1	Lnet/minecraft/server/level/ServerPlayer;
    //   145	53	38	_plr2	Lnet/minecraft/server/level/ServerPlayer;
    //   213	53	39	_plr3	Lnet/minecraft/server/level/ServerPlayer;
    //   281	51	40	_plr4	Lnet/minecraft/server/level/ServerPlayer;
    //   372	47	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   493	33	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   582	17	37	_livEnt15	Lnet/minecraft/world/entity/LivingEntity;
    //   703	39	37	_livingEntity17	Lnet/minecraft/world/entity/LivingEntity;
    //   933	39	38	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   912	119	37	index0	I
    //   1055	37	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1151	15	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1445	9	41	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1469	15	41	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1278	209	40	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1208	282	37	_center	Lnet/minecraft/world/phys/Vec3;
    //   1247	243	38	_entfound	Ljava/util/List;
    //   2136	111	38	_ent	Lnet/minecraft/world/entity/Entity;
    //   2287	111	38	_ent	Lnet/minecraft/world/entity/Entity;
    //   2409	111	38	_ent	Lnet/minecraft/world/entity/Entity;
    //   2539	111	38	_ent	Lnet/minecraft/world/entity/Entity;
    //   2661	111	38	_ent	Lnet/minecraft/world/entity/Entity;
    //   2791	111	38	_ent	Lnet/minecraft/world/entity/Entity;
    //   1918	990	37	index1	I
    //   3119	95	38	index3	I
    //   3359	132	39	index5	I
    //   3249	262	38	index4	I
    //   3530	111	38	_ent	Lnet/minecraft/world/entity/Entity;
    //   3684	111	38	_ent	Lnet/minecraft/world/entity/Entity;
    //   3806	111	38	_ent	Lnet/minecraft/world/entity/Entity;
    //   3936	111	38	_ent	Lnet/minecraft/world/entity/Entity;
    //   4058	111	38	_ent	Lnet/minecraft/world/entity/Entity;
    //   4188	111	38	_ent	Lnet/minecraft/world/entity/Entity;
    //   2911	1426	37	index2	I
    //   4613	43	37	index6	I
    //   0	4712	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	4712	1	x	D
    //   0	4712	3	y	D
    //   0	4712	5	z	D
    //   0	4712	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	4703	8	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	4700	9	logic_a	Z
    //   15	4697	10	logic_b	Z
    //   18	4694	11	dis	D
    //   21	4691	13	x_pos	D
    //   24	4688	15	y_pos	D
    //   27	4685	17	z_pos	D
    //   30	4682	19	y_fix	D
    //   33	4679	21	vx	D
    //   36	4676	23	vy	D
    //   39	4673	25	vz	D
    //   42	4670	27	y_fix_height	D
    //   45	4667	29	speed	D
    //   48	4664	31	level_newShadowStyle	D
    //   51	4661	33	num1	D
    //   54	4658	35	num2	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1247	243	38	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueKusakabe1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */