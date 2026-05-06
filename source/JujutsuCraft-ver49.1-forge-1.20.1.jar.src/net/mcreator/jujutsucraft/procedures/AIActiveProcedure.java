package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIActiveProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: aconst_null
    //   7: astore #8
    //   9: dconst_0
    //   10: dstore #9
    //   12: dconst_0
    //   13: dstore #11
    //   15: dconst_0
    //   16: dstore #13
    //   18: dconst_0
    //   19: dstore #15
    //   21: dconst_0
    //   22: dstore #17
    //   24: dconst_0
    //   25: dstore #19
    //   27: dconst_0
    //   28: dstore #21
    //   30: iconst_0
    //   31: istore #23
    //   33: iconst_0
    //   34: istore #24
    //   36: iconst_0
    //   37: istore #25
    //   39: iconst_0
    //   40: istore #26
    //   42: iconst_0
    //   43: istore #27
    //   45: iconst_0
    //   46: istore #28
    //   48: iconst_0
    //   49: istore #29
    //   51: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   54: astore #30
    //   56: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   59: astore #31
    //   61: aload #7
    //   63: instanceof net/minecraft/world/entity/LivingEntity
    //   66: ifeq -> 79
    //   69: aload #7
    //   71: checkcast net/minecraft/world/entity/LivingEntity
    //   74: astore #32
    //   76: goto -> 80
    //   79: return
    //   80: aload #7
    //   82: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   85: ldc 'skill'
    //   87: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   90: dstore #19
    //   92: aload #7
    //   94: instanceof net/minecraft/world/entity/Mob
    //   97: ifeq -> 115
    //   100: aload #7
    //   102: checkcast net/minecraft/world/entity/Mob
    //   105: astore #33
    //   107: aload #33
    //   109: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   112: goto -> 116
    //   115: aconst_null
    //   116: astore #8
    //   118: dload #19
    //   120: dconst_0
    //   121: dcmpl
    //   122: ifne -> 538
    //   125: aload #7
    //   127: getfield f_19797_ : I
    //   130: bipush #12
    //   132: irem
    //   133: ifne -> 538
    //   136: aload #7
    //   138: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   141: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   144: new net/minecraft/resources/ResourceLocation
    //   147: dup
    //   148: ldc 'jujutsucraft:can_use_simple_domain'
    //   150: invokespecial <init> : (Ljava/lang/String;)V
    //   153: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   156: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   159: istore #29
    //   161: aload #7
    //   163: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   166: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   169: new net/minecraft/resources/ResourceLocation
    //   172: dup
    //   173: ldc 'jujutsucraft:can_use_falling_blossom_emotion'
    //   175: invokespecial <init> : (Ljava/lang/String;)V
    //   178: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   181: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   184: istore #27
    //   186: iload #29
    //   188: ifne -> 196
    //   191: iload #27
    //   193: ifeq -> 538
    //   196: aload #32
    //   198: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FALLING_BLOSSOM_EMOTION : Lnet/minecraftforge/registries/RegistryObject;
    //   201: invokevirtual get : ()Ljava/lang/Object;
    //   204: checkcast net/minecraft/world/effect/MobEffect
    //   207: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   210: istore #28
    //   212: aload #32
    //   214: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   217: invokevirtual get : ()Ljava/lang/Object;
    //   220: checkcast net/minecraft/world/effect/MobEffect
    //   223: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   226: ifeq -> 249
    //   229: aload #32
    //   231: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   234: invokevirtual get : ()Ljava/lang/Object;
    //   237: checkcast net/minecraft/world/effect/MobEffect
    //   240: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   243: invokevirtual m_19564_ : ()I
    //   246: goto -> 250
    //   249: iconst_m1
    //   250: istore #33
    //   252: iload #33
    //   254: ifgt -> 262
    //   257: iload #28
    //   259: ifeq -> 266
    //   262: iconst_1
    //   263: goto -> 267
    //   266: iconst_0
    //   267: istore #25
    //   269: iconst_0
    //   270: istore #26
    //   272: aload #32
    //   274: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   277: invokevirtual get : ()Ljava/lang/Object;
    //   280: checkcast net/minecraft/world/effect/MobEffect
    //   283: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   286: istore #23
    //   288: aload #32
    //   290: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   293: invokevirtual get : ()Ljava/lang/Object;
    //   296: checkcast net/minecraft/world/effect/MobEffect
    //   299: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   302: astore #34
    //   304: aload #34
    //   306: ifnull -> 317
    //   309: aload #34
    //   311: invokevirtual m_19564_ : ()I
    //   314: goto -> 318
    //   317: iconst_m1
    //   318: istore #35
    //   320: aload #34
    //   322: ifnull -> 333
    //   325: aload #34
    //   327: invokevirtual m_19557_ : ()I
    //   330: goto -> 334
    //   333: iconst_0
    //   334: istore #36
    //   336: aload #32
    //   338: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   341: invokevirtual get : ()Ljava/lang/Object;
    //   344: checkcast net/minecraft/world/effect/MobEffect
    //   347: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   350: ifeq -> 373
    //   353: aload #32
    //   355: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   358: invokevirtual get : ()Ljava/lang/Object;
    //   361: checkcast net/minecraft/world/effect/MobEffect
    //   364: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   367: invokevirtual m_19564_ : ()I
    //   370: goto -> 374
    //   373: iconst_m1
    //   374: istore #37
    //   376: aload #32
    //   378: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   381: invokevirtual get : ()Ljava/lang/Object;
    //   384: checkcast net/minecraft/world/effect/MobEffect
    //   387: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   390: ifne -> 504
    //   393: iload #35
    //   395: ifle -> 504
    //   398: iload #35
    //   400: bipush #37
    //   402: if_icmpne -> 410
    //   405: iload #37
    //   407: ifgt -> 504
    //   410: iload #35
    //   412: bipush #39
    //   414: if_icmpeq -> 504
    //   417: iload #36
    //   419: iconst_5
    //   420: if_icmplt -> 504
    //   423: iload #25
    //   425: ifeq -> 449
    //   428: iload #28
    //   430: ifeq -> 512
    //   433: iload #29
    //   435: ifeq -> 512
    //   438: iload #23
    //   440: ifne -> 512
    //   443: iconst_1
    //   444: istore #26
    //   446: goto -> 512
    //   449: iload #27
    //   451: ifne -> 459
    //   454: iload #23
    //   456: ifne -> 512
    //   459: aload #7
    //   461: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   464: ldc 'cnt_simpleDomain_spread'
    //   466: aload #7
    //   468: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   471: ldc 'cnt_simpleDomain_spread'
    //   473: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   476: dconst_1
    //   477: dadd
    //   478: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   481: aload #7
    //   483: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   486: ldc 'cnt_simpleDomain_spread'
    //   488: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   491: ldc2_w 2.0
    //   494: dcmpl
    //   495: ifle -> 512
    //   498: iconst_1
    //   499: istore #26
    //   501: goto -> 512
    //   504: iload #25
    //   506: ifeq -> 512
    //   509: iconst_1
    //   510: istore #26
    //   512: iload #26
    //   514: ifeq -> 538
    //   517: aload_0
    //   518: dload_1
    //   519: dload_3
    //   520: dload #5
    //   522: aload #7
    //   524: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   527: aload #7
    //   529: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   532: ldc 'cnt_simpleDomain_spread'
    //   534: dconst_0
    //   535: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   538: aload #8
    //   540: instanceof net/minecraft/world/entity/LivingEntity
    //   543: ifeq -> 1345
    //   546: aload #7
    //   548: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   551: ldc 'cnt_target'
    //   553: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   556: ldc2_w 10.0
    //   559: dcmpl
    //   560: ifle -> 1345
    //   563: aload #7
    //   565: instanceof net/minecraft/world/entity/LivingEntity
    //   568: ifeq -> 603
    //   571: aload #7
    //   573: checkcast net/minecraft/world/entity/LivingEntity
    //   576: astore #33
    //   578: aload #33
    //   580: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   583: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   586: ifeq -> 603
    //   589: aload #33
    //   591: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   594: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   597: invokevirtual m_19564_ : ()I
    //   600: goto -> 604
    //   603: iconst_0
    //   604: bipush #30
    //   606: invokestatic min : (II)I
    //   609: i2d
    //   610: dstore #13
    //   612: aload #7
    //   614: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   617: dstore #11
    //   619: iconst_0
    //   620: istore #24
    //   622: dload #11
    //   624: ldc2_w 32.0
    //   627: dcmpl
    //   628: ifle -> 634
    //   631: iconst_1
    //   632: istore #24
    //   634: aload #7
    //   636: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   639: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   642: new net/minecraft/resources/ResourceLocation
    //   645: dup
    //   646: ldc 'jujutsucraft:combat_type'
    //   648: invokespecial <init> : (Ljava/lang/String;)V
    //   651: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   654: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   657: ifeq -> 675
    //   660: dload #11
    //   662: ldc2_w 2.0
    //   665: dcmpl
    //   666: ifle -> 780
    //   669: iconst_1
    //   670: istore #24
    //   672: goto -> 780
    //   675: aload #8
    //   677: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   680: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   683: new net/minecraft/resources/ResourceLocation
    //   686: dup
    //   687: ldc 'jujutsucraft:combat_type'
    //   689: invokespecial <init> : (Ljava/lang/String;)V
    //   692: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   695: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   698: ifeq -> 704
    //   701: iconst_0
    //   702: istore #24
    //   704: dload #11
    //   706: ldc2_w 4.0
    //   709: dcmpl
    //   710: ifle -> 780
    //   713: aload #7
    //   715: instanceof net/minecraft/world/entity/LivingEntity
    //   718: ifeq -> 765
    //   721: aload #7
    //   723: checkcast net/minecraft/world/entity/LivingEntity
    //   726: astore #33
    //   728: aload #33
    //   730: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   733: invokevirtual get : ()Ljava/lang/Object;
    //   736: checkcast net/minecraft/world/effect/MobEffect
    //   739: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   742: ifeq -> 765
    //   745: aload #33
    //   747: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   750: invokevirtual get : ()Ljava/lang/Object;
    //   753: checkcast net/minecraft/world/effect/MobEffect
    //   756: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   759: invokevirtual m_19557_ : ()I
    //   762: goto -> 766
    //   765: iconst_0
    //   766: i2d
    //   767: dload #11
    //   769: ldc2_w 2.0
    //   772: dmul
    //   773: dcmpl
    //   774: ifle -> 780
    //   777: iconst_1
    //   778: istore #24
    //   780: dload #11
    //   782: ldc2_w 12.0
    //   785: dcmpg
    //   786: ifge -> 874
    //   789: aload #32
    //   791: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   794: invokevirtual get : ()Ljava/lang/Object;
    //   797: checkcast net/minecraft/world/effect/MobEffect
    //   800: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   803: astore #33
    //   805: aload #33
    //   807: ifnull -> 874
    //   810: aload #33
    //   812: invokevirtual m_19564_ : ()I
    //   815: ifle -> 874
    //   818: aload #33
    //   820: invokevirtual m_19557_ : ()I
    //   823: bipush #15
    //   825: if_icmple -> 874
    //   828: aload #8
    //   830: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   833: ldc 'skill'
    //   835: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   838: dconst_0
    //   839: dcmpl
    //   840: ifeq -> 874
    //   843: aload #8
    //   845: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   848: ldc 'Damage'
    //   850: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   853: dconst_0
    //   854: dcmpl
    //   855: ifle -> 874
    //   858: aload #8
    //   860: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   863: ldc 'attack'
    //   865: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   868: ifeq -> 874
    //   871: iconst_0
    //   872: istore #24
    //   874: aload #32
    //   876: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
    //   879: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   882: astore #33
    //   884: aload #33
    //   886: ifnull -> 897
    //   889: aload #33
    //   891: invokevirtual m_19564_ : ()I
    //   894: goto -> 898
    //   897: iconst_0
    //   898: istore #34
    //   900: iload #24
    //   902: ifeq -> 1179
    //   905: dload #13
    //   907: ldc2_w 4.0
    //   910: ddiv
    //   911: ldc2_w 6.0
    //   914: invokestatic min : (DD)D
    //   917: invokestatic round : (D)J
    //   920: l2d
    //   921: dstore #17
    //   923: iload #34
    //   925: i2d
    //   926: dstore #15
    //   928: aload #33
    //   930: ifnonnull -> 941
    //   933: aload #7
    //   935: invokevirtual m_20096_ : ()Z
    //   938: ifeq -> 1036
    //   941: dload #13
    //   943: ldc2_w 4.0
    //   946: ddiv
    //   947: invokestatic round : (D)J
    //   950: ldc2_w 3
    //   953: invokestatic min : (JJ)J
    //   956: l2d
    //   957: dstore #17
    //   959: aload #33
    //   961: ifnull -> 972
    //   964: iload #34
    //   966: iconst_1
    //   967: iadd
    //   968: i2d
    //   969: goto -> 973
    //   972: dconst_0
    //   973: dstore #15
    //   975: aload #33
    //   977: ifnull -> 988
    //   980: aload #33
    //   982: invokevirtual m_19557_ : ()I
    //   985: goto -> 989
    //   988: iconst_0
    //   989: istore #35
    //   991: iload #35
    //   993: iconst_2
    //   994: if_icmpgt -> 1036
    //   997: aload #7
    //   999: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1002: invokevirtual m_5776_ : ()Z
    //   1005: ifne -> 1036
    //   1008: aload #32
    //   1010: new net/minecraft/world/effect/MobEffectInstance
    //   1013: dup
    //   1014: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
    //   1017: bipush #10
    //   1019: dload #15
    //   1021: dload #17
    //   1023: invokestatic min : (DD)D
    //   1026: d2i
    //   1027: iconst_0
    //   1028: iconst_0
    //   1029: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1032: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1035: pop
    //   1036: aload #32
    //   1038: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1041: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1044: ifeq -> 1061
    //   1047: aload #32
    //   1049: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1052: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1055: invokevirtual m_19564_ : ()I
    //   1058: goto -> 1062
    //   1061: iconst_m1
    //   1062: istore #35
    //   1064: iload #35
    //   1066: bipush #6
    //   1068: if_icmpge -> 1170
    //   1071: aload #7
    //   1073: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1076: invokevirtual m_7096_ : ()D
    //   1079: aload #7
    //   1081: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1084: invokevirtual m_7096_ : ()D
    //   1087: dmul
    //   1088: aload #7
    //   1090: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1093: invokevirtual m_7094_ : ()D
    //   1096: aload #7
    //   1098: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1101: invokevirtual m_7094_ : ()D
    //   1104: dmul
    //   1105: dadd
    //   1106: ldc2_w 0.04
    //   1109: dcmpl
    //   1110: ifle -> 1161
    //   1113: aload #7
    //   1115: iconst_1
    //   1116: invokevirtual m_6858_ : (Z)V
    //   1119: dload #19
    //   1121: dconst_0
    //   1122: dcmpl
    //   1123: ifne -> 1176
    //   1126: aload #32
    //   1128: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1131: astore #30
    //   1133: aload #32
    //   1135: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1138: astore #31
    //   1140: aload #7
    //   1142: aload #30
    //   1144: ldc 'sprint'
    //   1146: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/item/ItemStack;Ljava/lang/String;)V
    //   1149: aload #7
    //   1151: aload #31
    //   1153: ldc 'sprint'
    //   1155: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/item/ItemStack;Ljava/lang/String;)V
    //   1158: goto -> 1176
    //   1161: aload #7
    //   1163: iconst_0
    //   1164: invokevirtual m_6858_ : (Z)V
    //   1167: goto -> 1176
    //   1170: aload #7
    //   1172: iconst_0
    //   1173: invokevirtual m_6858_ : (Z)V
    //   1176: goto -> 1185
    //   1179: aload #7
    //   1181: iconst_0
    //   1182: invokevirtual m_6858_ : (Z)V
    //   1185: dload #11
    //   1187: ldc2_w 12.0
    //   1190: dcmpl
    //   1191: ifgt -> 1202
    //   1194: aload #7
    //   1196: invokevirtual m_20096_ : ()Z
    //   1199: ifne -> 1342
    //   1202: dload #13
    //   1204: ldc2_w 4.0
    //   1207: ddiv
    //   1208: ldc2_w 6.0
    //   1211: invokestatic min : (DD)D
    //   1214: invokestatic round : (D)J
    //   1217: l2d
    //   1218: dstore #21
    //   1220: aload #32
    //   1222: getstatic net/minecraft/world/effect/MobEffects.f_19603_ : Lnet/minecraft/world/effect/MobEffect;
    //   1225: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1228: astore #35
    //   1230: aload #7
    //   1232: invokevirtual m_20096_ : ()Z
    //   1235: ifne -> 1260
    //   1238: aload #35
    //   1240: ifnull -> 1254
    //   1243: aload #35
    //   1245: invokevirtual m_19564_ : ()I
    //   1248: iconst_1
    //   1249: iadd
    //   1250: i2d
    //   1251: goto -> 1255
    //   1254: dconst_0
    //   1255: dstore #9
    //   1257: goto -> 1281
    //   1260: dload #15
    //   1262: ldc2_w 4.0
    //   1265: ddiv
    //   1266: dload #13
    //   1268: ldc2_w 4.0
    //   1271: ddiv
    //   1272: invokestatic min : (DD)D
    //   1275: invokestatic round : (D)J
    //   1278: l2d
    //   1279: dstore #9
    //   1281: aload #35
    //   1283: ifnull -> 1294
    //   1286: aload #35
    //   1288: invokevirtual m_19557_ : ()I
    //   1291: goto -> 1295
    //   1294: iconst_0
    //   1295: istore #36
    //   1297: iload #36
    //   1299: iconst_2
    //   1300: if_icmpge -> 1342
    //   1303: aload #7
    //   1305: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1308: invokevirtual m_5776_ : ()Z
    //   1311: ifne -> 1342
    //   1314: aload #32
    //   1316: new net/minecraft/world/effect/MobEffectInstance
    //   1319: dup
    //   1320: getstatic net/minecraft/world/effect/MobEffects.f_19603_ : Lnet/minecraft/world/effect/MobEffect;
    //   1323: bipush #8
    //   1325: dload #21
    //   1327: dload #9
    //   1329: invokestatic min : (DD)D
    //   1332: d2i
    //   1333: iconst_0
    //   1334: iconst_0
    //   1335: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1338: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1341: pop
    //   1342: goto -> 1351
    //   1345: aload #7
    //   1347: iconst_0
    //   1348: invokevirtual m_6858_ : (Z)V
    //   1351: aload_0
    //   1352: dload_1
    //   1353: dload_3
    //   1354: dload #5
    //   1356: aload #7
    //   1358: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1361: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #18	-> 0
    //   #19	-> 5
    //   #20	-> 6
    //   #21	-> 9
    //   #22	-> 12
    //   #23	-> 15
    //   #24	-> 18
    //   #25	-> 21
    //   #26	-> 24
    //   #27	-> 27
    //   #28	-> 30
    //   #29	-> 33
    //   #30	-> 36
    //   #31	-> 39
    //   #32	-> 42
    //   #33	-> 45
    //   #34	-> 48
    //   #35	-> 51
    //   #36	-> 56
    //   #37	-> 61
    //   #38	-> 79
    //   #40	-> 80
    //   #41	-> 92
    //   #42	-> 118
    //   #43	-> 125
    //   #44	-> 136
    //   #45	-> 161
    //   #46	-> 186
    //   #47	-> 196
    //   #48	-> 212
    //   #49	-> 252
    //   #50	-> 269
    //   #51	-> 272
    //   #52	-> 288
    //   #53	-> 304
    //   #54	-> 320
    //   #55	-> 336
    //   #56	-> 376
    //   #57	-> 423
    //   #58	-> 428
    //   #59	-> 443
    //   #62	-> 449
    //   #63	-> 459
    //   #64	-> 481
    //   #65	-> 498
    //   #70	-> 504
    //   #71	-> 509
    //   #74	-> 512
    //   #75	-> 517
    //   #76	-> 527
    //   #81	-> 538
    //   #82	-> 563
    //   #83	-> 612
    //   #85	-> 619
    //   #86	-> 622
    //   #87	-> 631
    //   #89	-> 634
    //   #90	-> 660
    //   #91	-> 669
    //   #94	-> 675
    //   #95	-> 701
    //   #97	-> 704
    //   #98	-> 713
    //   #99	-> 777
    //   #103	-> 780
    //   #104	-> 789
    //   #105	-> 805
    //   #106	-> 828
    //   #107	-> 871
    //   #112	-> 874
    //   #113	-> 884
    //   #114	-> 900
    //   #115	-> 905
    //   #116	-> 923
    //   #117	-> 928
    //   #118	-> 941
    //   #119	-> 959
    //   #120	-> 975
    //   #121	-> 991
    //   #122	-> 1008
    //   #125	-> 1036
    //   #126	-> 1064
    //   #127	-> 1071
    //   #128	-> 1113
    //   #129	-> 1119
    //   #130	-> 1126
    //   #131	-> 1133
    //   #132	-> 1140
    //   #133	-> 1149
    //   #136	-> 1161
    //   #139	-> 1170
    //   #141	-> 1176
    //   #142	-> 1179
    //   #144	-> 1185
    //   #145	-> 1202
    //   #146	-> 1220
    //   #147	-> 1230
    //   #148	-> 1238
    //   #150	-> 1260
    //   #152	-> 1281
    //   #153	-> 1297
    //   #154	-> 1314
    //   #157	-> 1342
    //   #158	-> 1345
    //   #160	-> 1351
    //   #161	-> 1361
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   76	3	32	livingEntity	Lnet/minecraft/world/entity/LivingEntity;
    //   107	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   252	286	33	simpleDomainAmp	I
    //   304	234	34	neutralEffect	Lnet/minecraft/world/effect/MobEffectInstance;
    //   320	218	35	neutralAmp	I
    //   336	202	36	neutralDur	I
    //   376	162	37	unstableAmp	I
    //   578	25	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   728	37	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   805	69	33	combatCool	Lnet/minecraft/world/effect/MobEffectInstance;
    //   991	45	35	speedDur	I
    //   1064	112	35	slowAmp	I
    //   1230	112	35	jumpEffect	Lnet/minecraft/world/effect/MobEffectInstance;
    //   1297	45	36	jumpDur	I
    //   884	458	33	speedEffect	Lnet/minecraft/world/effect/MobEffectInstance;
    //   900	442	34	speedAmp	I
    //   0	1362	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1362	1	x	D
    //   0	1362	3	y	D
    //   0	1362	5	z	D
    //   0	1362	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1353	8	target_entity	Lnet/minecraft/world/entity/Entity;
    //   12	1350	9	level_jump_set	D
    //   15	1347	11	distance	D
    //   18	1344	13	level	D
    //   21	1341	15	level_speed_set	D
    //   24	1338	17	level_speed	D
    //   27	1335	19	skill	D
    //   30	1332	21	level_jump	D
    //   33	1329	23	hasCooldown	Z
    //   36	1326	24	logic_run	Z
    //   39	1323	25	simpleDomainning	Z
    //   42	1320	26	simpleDomain	Z
    //   45	1317	27	canFallingBlossomEmotion	Z
    //   48	1314	28	hasFallingBlossom	Z
    //   51	1311	29	canSimpleDomain	Z
    //   56	1306	30	item_mainHand	Lnet/minecraft/world/item/ItemStack;
    //   61	1301	31	item_offHand	Lnet/minecraft/world/item/ItemStack;
    //   80	1282	32	livingEntity	Lnet/minecraft/world/entity/LivingEntity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */