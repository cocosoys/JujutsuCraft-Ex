package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIActive2Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: aconst_null
    //   7: astore #8
    //   9: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   12: astore #9
    //   14: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   17: astore #10
    //   19: iconst_0
    //   20: istore #11
    //   22: iconst_0
    //   23: istore #12
    //   25: iconst_0
    //   26: istore #13
    //   28: iconst_0
    //   29: istore #14
    //   31: iconst_0
    //   32: istore #15
    //   34: iconst_0
    //   35: istore #16
    //   37: iconst_0
    //   38: istore #17
    //   40: iconst_0
    //   41: istore #18
    //   43: iconst_0
    //   44: istore #19
    //   46: iconst_0
    //   47: istore #20
    //   49: dconst_0
    //   50: dstore #21
    //   52: dconst_0
    //   53: dstore #23
    //   55: dconst_0
    //   56: dstore #25
    //   58: dconst_0
    //   59: dstore #27
    //   61: dconst_0
    //   62: dstore #29
    //   64: dconst_0
    //   65: dstore #31
    //   67: dconst_0
    //   68: dstore #33
    //   70: dconst_0
    //   71: dstore #35
    //   73: dconst_0
    //   74: dstore #37
    //   76: dconst_0
    //   77: dstore #39
    //   79: dconst_0
    //   80: dstore #41
    //   82: dconst_0
    //   83: dstore #43
    //   85: dconst_0
    //   86: dstore #45
    //   88: iconst_1
    //   89: istore #13
    //   91: aload #7
    //   93: instanceof net/minecraft/world/entity/Mob
    //   96: ifeq -> 114
    //   99: aload #7
    //   101: checkcast net/minecraft/world/entity/Mob
    //   104: astore #47
    //   106: aload #47
    //   108: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   111: goto -> 115
    //   114: aconst_null
    //   115: astore #8
    //   117: aload #7
    //   119: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   122: ldc 'cnt_guard'
    //   124: aload #7
    //   126: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   129: ldc 'cnt_guard'
    //   131: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   134: dconst_1
    //   135: dsub
    //   136: dconst_0
    //   137: invokestatic max : (DD)D
    //   140: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   143: aload #7
    //   145: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   148: ldc 'cnt_backstep'
    //   150: aload #7
    //   152: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   155: ldc 'cnt_backstep'
    //   157: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   160: dconst_1
    //   161: dsub
    //   162: dconst_0
    //   163: invokestatic max : (DD)D
    //   166: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   169: aload #7
    //   171: instanceof net/minecraft/world/entity/LivingEntity
    //   174: ifeq -> 222
    //   177: aload #7
    //   179: checkcast net/minecraft/world/entity/LivingEntity
    //   182: astore #47
    //   184: aload #47
    //   186: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   189: invokevirtual get : ()Ljava/lang/Object;
    //   192: checkcast net/minecraft/world/effect/MobEffect
    //   195: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   198: ifeq -> 222
    //   201: aload #47
    //   203: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   206: invokevirtual get : ()Ljava/lang/Object;
    //   209: checkcast net/minecraft/world/effect/MobEffect
    //   212: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   215: invokevirtual m_19564_ : ()I
    //   218: i2d
    //   219: goto -> 223
    //   222: dconst_0
    //   223: dstore #45
    //   225: aload #7
    //   227: instanceof net/minecraft/world/entity/LivingEntity
    //   230: ifeq -> 267
    //   233: aload #7
    //   235: checkcast net/minecraft/world/entity/LivingEntity
    //   238: astore #47
    //   240: aload #47
    //   242: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   245: invokevirtual get : ()Ljava/lang/Object;
    //   248: checkcast net/minecraft/world/effect/MobEffect
    //   251: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   254: ifeq -> 267
    //   257: dload #45
    //   259: ldc2_w 37.0
    //   262: dcmpl
    //   263: ifne -> 267
    //   266: return
    //   267: aload #7
    //   269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   272: ldc 'cnt_target'
    //   274: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   277: ldc2_w 6.0
    //   280: dcmpl
    //   281: ifle -> 319
    //   284: aload #7
    //   286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   289: ldc 'cnt_target'
    //   291: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   294: ldc2_w 5.0
    //   297: drem
    //   298: ldc2_w 4.0
    //   301: dcmpl
    //   302: ifne -> 309
    //   305: iconst_1
    //   306: goto -> 310
    //   309: iconst_0
    //   310: istore #14
    //   312: aload #8
    //   314: instanceof net/minecraft/world/entity/LivingEntity
    //   317: istore #15
    //   319: ldc2_w 99.0
    //   322: dstore #33
    //   324: aload #7
    //   326: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   329: ldc 'skill'
    //   331: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   334: dconst_0
    //   335: dcmpl
    //   336: ifne -> 1565
    //   339: iload #15
    //   341: ifeq -> 1562
    //   344: aload #7
    //   346: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   349: dstore #33
    //   351: aload #7
    //   353: instanceof net/minecraft/world/entity/LivingEntity
    //   356: ifeq -> 419
    //   359: aload #7
    //   361: checkcast net/minecraft/world/entity/LivingEntity
    //   364: astore #48
    //   366: aload #48
    //   368: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   371: invokevirtual get : ()Ljava/lang/Object;
    //   374: checkcast net/minecraft/world/effect/MobEffect
    //   377: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   380: ifeq -> 419
    //   383: aload #7
    //   385: instanceof net/minecraft/world/entity/LivingEntity
    //   388: ifeq -> 415
    //   391: aload #7
    //   393: checkcast net/minecraft/world/entity/LivingEntity
    //   396: astore #47
    //   398: aload #47
    //   400: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   403: invokevirtual get : ()Ljava/lang/Object;
    //   406: checkcast net/minecraft/world/effect/MobEffect
    //   409: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   412: ifne -> 419
    //   415: iconst_1
    //   416: goto -> 420
    //   419: iconst_0
    //   420: istore #19
    //   422: iload #14
    //   424: ifeq -> 430
    //   427: iconst_0
    //   428: istore #13
    //   430: aload #7
    //   432: instanceof net/minecraft/world/entity/LivingEntity
    //   435: ifeq -> 462
    //   438: aload #7
    //   440: checkcast net/minecraft/world/entity/LivingEntity
    //   443: astore #47
    //   445: aload #47
    //   447: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DAMAGE_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   450: invokevirtual get : ()Ljava/lang/Object;
    //   453: checkcast net/minecraft/world/effect/MobEffect
    //   456: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   459: ifne -> 492
    //   462: aload #8
    //   464: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   467: ldc 'skill'
    //   469: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   472: dconst_0
    //   473: dcmpl
    //   474: ifeq -> 516
    //   477: aload #8
    //   479: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   482: ldc 'Damage'
    //   484: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   487: dconst_0
    //   488: dcmpl
    //   489: ifle -> 516
    //   492: iload #19
    //   494: ifeq -> 505
    //   497: aload #8
    //   499: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   502: ifeq -> 516
    //   505: iconst_1
    //   506: istore #13
    //   508: iload #14
    //   510: ifeq -> 516
    //   513: iconst_1
    //   514: istore #11
    //   516: iload #14
    //   518: ifeq -> 1201
    //   521: iload #11
    //   523: ifne -> 577
    //   526: aload #7
    //   528: instanceof net/minecraft/world/entity/LivingEntity
    //   531: ifeq -> 558
    //   534: aload #7
    //   536: checkcast net/minecraft/world/entity/LivingEntity
    //   539: astore #47
    //   541: aload #47
    //   543: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   546: invokevirtual get : ()Ljava/lang/Object;
    //   549: checkcast net/minecraft/world/effect/MobEffect
    //   552: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   555: ifne -> 577
    //   558: dload #45
    //   560: dconst_0
    //   561: dcmpl
    //   562: ifle -> 577
    //   565: dload #45
    //   567: ldc2_w 37.0
    //   570: dcmpl
    //   571: ifeq -> 577
    //   574: iconst_1
    //   575: istore #11
    //   577: iload #11
    //   579: ifne -> 840
    //   582: ldc2_w 24.0
    //   585: dstore #27
    //   587: aload #7
    //   589: instanceof net/mcreator/jujutsucraft/entity/UroTakakoEntity
    //   592: ifne -> 627
    //   595: aload #7
    //   597: instanceof net/minecraft/world/entity/LivingEntity
    //   600: ifeq -> 632
    //   603: aload #7
    //   605: checkcast net/minecraft/world/entity/LivingEntity
    //   608: astore #47
    //   610: aload #47
    //   612: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   615: invokevirtual get : ()Ljava/lang/Object;
    //   618: checkcast net/minecraft/world/effect/MobEffect
    //   621: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   624: ifeq -> 632
    //   627: ldc2_w 36.0
    //   630: dstore #27
    //   632: new net/minecraft/world/phys/Vec3
    //   635: dup
    //   636: dload_1
    //   637: dload_3
    //   638: dload #5
    //   640: invokespecial <init> : (DDD)V
    //   643: astore #47
    //   645: aload_0
    //   646: ldc net/minecraft/world/entity/Entity
    //   648: new net/minecraft/world/phys/AABB
    //   651: dup
    //   652: aload #47
    //   654: aload #47
    //   656: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   659: dload #27
    //   661: ldc2_w 2.0
    //   664: ddiv
    //   665: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   668: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   673: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   678: astore #48
    //   680: aload #48
    //   682: invokeinterface iterator : ()Ljava/util/Iterator;
    //   687: astore #49
    //   689: aload #49
    //   691: invokeinterface hasNext : ()Z
    //   696: ifeq -> 840
    //   699: aload #49
    //   701: invokeinterface next : ()Ljava/lang/Object;
    //   706: checkcast net/minecraft/world/entity/Entity
    //   709: astore #50
    //   711: aload #7
    //   713: aload #50
    //   715: if_acmpeq -> 837
    //   718: iload #19
    //   720: ifeq -> 734
    //   723: aload #50
    //   725: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   728: ifne -> 734
    //   731: goto -> 689
    //   734: aload #50
    //   736: instanceof net/minecraft/world/entity/projectile/Projectile
    //   739: ifeq -> 761
    //   742: aload #7
    //   744: aload #50
    //   746: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   749: ifeq -> 837
    //   752: iconst_1
    //   753: istore #16
    //   755: iconst_1
    //   756: istore #11
    //   758: goto -> 840
    //   761: aload #50
    //   763: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   766: ldc 'skill'
    //   768: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   771: dconst_0
    //   772: dcmpl
    //   773: ifne -> 802
    //   776: aload #50
    //   778: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   781: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   784: new net/minecraft/resources/ResourceLocation
    //   787: dup
    //   788: ldc 'forge:ranged_ammo'
    //   790: invokespecial <init> : (Ljava/lang/String;)V
    //   793: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   796: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   799: ifeq -> 837
    //   802: aload #50
    //   804: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   807: ldc 'Damage'
    //   809: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   812: dconst_0
    //   813: dcmpl
    //   814: ifle -> 837
    //   817: aload_0
    //   818: aload #7
    //   820: aload #50
    //   822: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   825: ifeq -> 837
    //   828: iconst_1
    //   829: istore #16
    //   831: iconst_1
    //   832: istore #11
    //   834: goto -> 840
    //   837: goto -> 689
    //   840: iload #11
    //   842: ifne -> 1031
    //   845: ldc2_w 16.0
    //   848: dstore #27
    //   850: aload #7
    //   852: instanceof net/mcreator/jujutsucraft/entity/UroTakakoEntity
    //   855: ifeq -> 863
    //   858: ldc2_w 32.0
    //   861: dstore #27
    //   863: new net/minecraft/world/phys/Vec3
    //   866: dup
    //   867: dload_1
    //   868: dload_3
    //   869: dload #5
    //   871: invokespecial <init> : (DDD)V
    //   874: astore #47
    //   876: aload_0
    //   877: ldc net/minecraft/world/entity/Entity
    //   879: new net/minecraft/world/phys/AABB
    //   882: dup
    //   883: aload #47
    //   885: aload #47
    //   887: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   890: dload #27
    //   892: ldc2_w 2.0
    //   895: ddiv
    //   896: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   899: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   904: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   909: astore #48
    //   911: aload #48
    //   913: invokeinterface iterator : ()Ljava/util/Iterator;
    //   918: astore #49
    //   920: aload #49
    //   922: invokeinterface hasNext : ()Z
    //   927: ifeq -> 1031
    //   930: aload #49
    //   932: invokeinterface next : ()Ljava/lang/Object;
    //   937: checkcast net/minecraft/world/entity/Entity
    //   940: astore #50
    //   942: aload #7
    //   944: aload #50
    //   946: if_acmpeq -> 1028
    //   949: iload #19
    //   951: ifeq -> 965
    //   954: aload #50
    //   956: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   959: ifne -> 965
    //   962: goto -> 920
    //   965: aload #50
    //   967: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   970: ldc 'skill'
    //   972: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   975: dconst_0
    //   976: dcmpl
    //   977: ifeq -> 1028
    //   980: aload #50
    //   982: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   985: ldc 'Damage'
    //   987: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   990: dconst_0
    //   991: dcmpl
    //   992: ifgt -> 1008
    //   995: aload #50
    //   997: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1000: ldc 'PRESS_Z'
    //   1002: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1005: ifeq -> 1028
    //   1008: aload_0
    //   1009: aload #7
    //   1011: aload #50
    //   1013: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1016: ifeq -> 1028
    //   1019: iconst_1
    //   1020: istore #16
    //   1022: iconst_1
    //   1023: istore #11
    //   1025: goto -> 1031
    //   1028: goto -> 920
    //   1031: iload #16
    //   1033: ifeq -> 1153
    //   1036: aload #7
    //   1038: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1041: ldc 'skill'
    //   1043: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1046: dconst_0
    //   1047: dcmpl
    //   1048: ifeq -> 1054
    //   1051: iconst_0
    //   1052: istore #16
    //   1054: aload #7
    //   1056: instanceof net/minecraft/world/entity/LivingEntity
    //   1059: ifeq -> 1150
    //   1062: aload #7
    //   1064: checkcast net/minecraft/world/entity/LivingEntity
    //   1067: astore #47
    //   1069: aload #47
    //   1071: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1074: invokevirtual get : ()Ljava/lang/Object;
    //   1077: checkcast net/minecraft/world/effect/MobEffect
    //   1080: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1083: ifeq -> 1150
    //   1086: aload #7
    //   1088: instanceof net/minecraft/world/entity/LivingEntity
    //   1091: ifeq -> 1138
    //   1094: aload #7
    //   1096: checkcast net/minecraft/world/entity/LivingEntity
    //   1099: astore #48
    //   1101: aload #48
    //   1103: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1106: invokevirtual get : ()Ljava/lang/Object;
    //   1109: checkcast net/minecraft/world/effect/MobEffect
    //   1112: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1115: ifeq -> 1138
    //   1118: aload #48
    //   1120: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1123: invokevirtual get : ()Ljava/lang/Object;
    //   1126: checkcast net/minecraft/world/effect/MobEffect
    //   1129: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1132: invokevirtual m_19557_ : ()I
    //   1135: goto -> 1139
    //   1138: iconst_0
    //   1139: bipush #6
    //   1141: if_icmpge -> 1153
    //   1144: iconst_0
    //   1145: istore #16
    //   1147: goto -> 1153
    //   1150: iconst_0
    //   1151: istore #16
    //   1153: aload #7
    //   1155: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1158: ldc 'CursedSpirit'
    //   1160: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1163: ifeq -> 1201
    //   1166: aload #7
    //   1168: instanceof net/minecraft/world/entity/LivingEntity
    //   1171: ifeq -> 1201
    //   1174: aload #7
    //   1176: checkcast net/minecraft/world/entity/LivingEntity
    //   1179: astore #47
    //   1181: aload #47
    //   1183: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1186: invokevirtual get : ()Ljava/lang/Object;
    //   1189: checkcast net/minecraft/world/effect/MobEffect
    //   1192: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1195: ifeq -> 1201
    //   1198: iconst_1
    //   1199: istore #16
    //   1201: iload #13
    //   1203: ifne -> 1211
    //   1206: iload #11
    //   1208: ifeq -> 1215
    //   1211: iconst_1
    //   1212: goto -> 1216
    //   1215: iconst_0
    //   1216: istore #13
    //   1218: iload #16
    //   1220: ifne -> 1512
    //   1223: iload #19
    //   1225: ifeq -> 1236
    //   1228: aload #8
    //   1230: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   1233: ifeq -> 1512
    //   1236: aload #7
    //   1238: instanceof net/minecraft/world/entity/LivingEntity
    //   1241: ifeq -> 1288
    //   1244: aload #7
    //   1246: checkcast net/minecraft/world/entity/LivingEntity
    //   1249: astore #47
    //   1251: aload #47
    //   1253: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1256: invokevirtual get : ()Ljava/lang/Object;
    //   1259: checkcast net/minecraft/world/effect/MobEffect
    //   1262: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1265: ifeq -> 1288
    //   1268: aload #47
    //   1270: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1273: invokevirtual get : ()Ljava/lang/Object;
    //   1276: checkcast net/minecraft/world/effect/MobEffect
    //   1279: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1282: invokevirtual m_19557_ : ()I
    //   1285: goto -> 1289
    //   1288: iconst_0
    //   1289: bipush #10
    //   1291: if_icmpgt -> 1310
    //   1294: aload #7
    //   1296: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1299: ldc_w 'cnt_x'
    //   1302: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1305: dconst_0
    //   1306: dcmpg
    //   1307: ifge -> 1512
    //   1310: aload #7
    //   1312: instanceof net/minecraft/world/entity/LivingEntity
    //   1315: ifeq -> 1362
    //   1318: aload #7
    //   1320: checkcast net/minecraft/world/entity/LivingEntity
    //   1323: astore #48
    //   1325: aload #48
    //   1327: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1330: invokevirtual get : ()Ljava/lang/Object;
    //   1333: checkcast net/minecraft/world/effect/MobEffect
    //   1336: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1339: ifeq -> 1362
    //   1342: aload #48
    //   1344: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1347: invokevirtual get : ()Ljava/lang/Object;
    //   1350: checkcast net/minecraft/world/effect/MobEffect
    //   1353: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1356: invokevirtual m_19564_ : ()I
    //   1359: goto -> 1363
    //   1362: iconst_0
    //   1363: ifle -> 1436
    //   1366: aload #7
    //   1368: instanceof net/minecraft/world/entity/LivingEntity
    //   1371: ifeq -> 1418
    //   1374: aload #7
    //   1376: checkcast net/minecraft/world/entity/LivingEntity
    //   1379: astore #49
    //   1381: aload #49
    //   1383: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1386: invokevirtual get : ()Ljava/lang/Object;
    //   1389: checkcast net/minecraft/world/effect/MobEffect
    //   1392: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1395: ifeq -> 1418
    //   1398: aload #49
    //   1400: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1403: invokevirtual get : ()Ljava/lang/Object;
    //   1406: checkcast net/minecraft/world/effect/MobEffect
    //   1409: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1412: invokevirtual m_19557_ : ()I
    //   1415: goto -> 1419
    //   1418: iconst_0
    //   1419: bipush #10
    //   1421: if_icmple -> 1436
    //   1424: dload #33
    //   1426: ldc2_w 6.0
    //   1429: dcmpg
    //   1430: ifge -> 1436
    //   1433: iconst_1
    //   1434: istore #16
    //   1436: aload #7
    //   1438: instanceof net/minecraft/world/entity/LivingEntity
    //   1441: ifeq -> 1512
    //   1444: aload #7
    //   1446: checkcast net/minecraft/world/entity/LivingEntity
    //   1449: astore #48
    //   1451: aload #48
    //   1453: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1456: invokevirtual get : ()Ljava/lang/Object;
    //   1459: checkcast net/minecraft/world/effect/MobEffect
    //   1462: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1465: ifeq -> 1512
    //   1468: dload #33
    //   1470: ldc2_w 24.0
    //   1473: dcmpg
    //   1474: ifge -> 1512
    //   1477: aload #8
    //   1479: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1482: ldc 'skill'
    //   1484: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1487: dconst_0
    //   1488: dcmpl
    //   1489: ifeq -> 1512
    //   1492: aload #8
    //   1494: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1497: ldc 'skill'
    //   1499: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1502: ldc2_w -900.0
    //   1505: dcmpl
    //   1506: ifle -> 1512
    //   1509: iconst_1
    //   1510: istore #16
    //   1512: aload #7
    //   1514: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1517: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1520: new net/minecraft/resources/ResourceLocation
    //   1523: dup
    //   1524: ldc_w 'jujutsucraft:no_guard'
    //   1527: invokespecial <init> : (Ljava/lang/String;)V
    //   1530: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1533: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1536: ifeq -> 1542
    //   1539: iconst_0
    //   1540: istore #11
    //   1542: iload #13
    //   1544: ifne -> 1552
    //   1547: iload #16
    //   1549: ifeq -> 1556
    //   1552: iconst_1
    //   1553: goto -> 1557
    //   1556: iconst_0
    //   1557: istore #13
    //   1559: goto -> 1565
    //   1562: iconst_0
    //   1563: istore #13
    //   1565: iload #11
    //   1567: ifeq -> 1845
    //   1570: aload_0
    //   1571: aload #7
    //   1573: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1576: aload #7
    //   1578: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1581: ldc 'cnt_guard'
    //   1583: ldc2_w 20.0
    //   1586: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1589: aload #7
    //   1591: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1594: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1597: new net/minecraft/resources/ResourceLocation
    //   1600: dup
    //   1601: ldc_w 'jujutsucraft:can_use_domain_amplification'
    //   1604: invokespecial <init> : (Ljava/lang/String;)V
    //   1607: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1610: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1613: ifeq -> 1845
    //   1616: aload #8
    //   1618: instanceof net/minecraft/world/entity/LivingEntity
    //   1621: ifeq -> 1691
    //   1624: aload #8
    //   1626: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1629: ldc 'skill'
    //   1631: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1634: ldc2_w 100.0
    //   1637: drem
    //   1638: ldc2_w 2.0
    //   1641: dcmpl
    //   1642: ifle -> 1845
    //   1645: aload #8
    //   1647: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1650: ldc_w 'attack'
    //   1653: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1656: ifne -> 1845
    //   1659: aload #8
    //   1661: instanceof net/minecraft/world/entity/LivingEntity
    //   1664: ifeq -> 1845
    //   1667: aload #8
    //   1669: checkcast net/minecraft/world/entity/LivingEntity
    //   1672: astore #47
    //   1674: aload #47
    //   1676: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ATTACKING : Lnet/minecraftforge/registries/RegistryObject;
    //   1679: invokevirtual get : ()Ljava/lang/Object;
    //   1682: checkcast net/minecraft/world/effect/MobEffect
    //   1685: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1688: ifeq -> 1845
    //   1691: aload #7
    //   1693: astore #48
    //   1695: aload #48
    //   1697: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1700: invokevirtual m_5776_ : ()Z
    //   1703: ifne -> 1845
    //   1706: aload #48
    //   1708: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1711: ifnull -> 1845
    //   1714: aload #48
    //   1716: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1719: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1722: new net/minecraft/commands/CommandSourceStack
    //   1725: dup
    //   1726: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1729: aload #48
    //   1731: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1734: aload #48
    //   1736: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1739: aload #48
    //   1741: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1744: instanceof net/minecraft/server/level/ServerLevel
    //   1747: ifeq -> 1761
    //   1750: aload #48
    //   1752: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1755: checkcast net/minecraft/server/level/ServerLevel
    //   1758: goto -> 1762
    //   1761: aconst_null
    //   1762: iconst_4
    //   1763: aload #48
    //   1765: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1768: invokeinterface getString : ()Ljava/lang/String;
    //   1773: aload #48
    //   1775: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1778: aload #48
    //   1780: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1783: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1786: aload #48
    //   1788: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1791: aload #7
    //   1793: instanceof net/minecraft/world/entity/LivingEntity
    //   1796: ifeq -> 1832
    //   1799: aload #7
    //   1801: checkcast net/minecraft/world/entity/LivingEntity
    //   1804: astore #49
    //   1806: aload #49
    //   1808: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1811: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1814: ifeq -> 1832
    //   1817: aload #49
    //   1819: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1822: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1825: invokevirtual m_19564_ : ()I
    //   1828: i2f
    //   1829: goto -> 1833
    //   1832: fconst_0
    //   1833: invokestatic round : (F)I
    //   1836: <illegal opcode> makeConcatWithConstants : (I)Ljava/lang/String;
    //   1841: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1844: pop
    //   1845: iload #16
    //   1847: ifeq -> 2029
    //   1850: aload #7
    //   1852: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1855: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1858: new net/minecraft/resources/ResourceLocation
    //   1861: dup
    //   1862: ldc_w 'jujutsucraft:no_guard'
    //   1865: invokespecial <init> : (Ljava/lang/String;)V
    //   1868: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1871: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1874: ifne -> 2029
    //   1877: aload #7
    //   1879: invokevirtual m_20096_ : ()Z
    //   1882: ifeq -> 1968
    //   1885: aload #7
    //   1887: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1890: ldc 'cnt_target'
    //   1892: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1895: ldc2_w 6.0
    //   1898: dcmpl
    //   1899: ifle -> 1968
    //   1902: aload #7
    //   1904: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1907: ldc_w 'PRESS_S'
    //   1910: iconst_1
    //   1911: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1914: aload_0
    //   1915: aload #7
    //   1917: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1920: aload #7
    //   1922: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1925: ldc_w 'PRESS_S'
    //   1928: iconst_0
    //   1929: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1932: aload #7
    //   1934: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1937: ldc 'cnt_backstep'
    //   1939: ldc2_w 20.0
    //   1942: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1945: aload #7
    //   1947: instanceof net/minecraft/world/entity/Mob
    //   1950: ifeq -> 1968
    //   1953: aload #7
    //   1955: checkcast net/minecraft/world/entity/Mob
    //   1958: astore #47
    //   1960: aload #47
    //   1962: invokevirtual m_21573_ : ()Lnet/minecraft/world/entity/ai/navigation/PathNavigation;
    //   1965: invokevirtual m_26573_ : ()V
    //   1968: aload #7
    //   1970: instanceof net/minecraft/world/entity/LivingEntity
    //   1973: ifeq -> 2029
    //   1976: aload #7
    //   1978: checkcast net/minecraft/world/entity/LivingEntity
    //   1981: astore #47
    //   1983: aload #47
    //   1985: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FLY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1988: invokevirtual get : ()Ljava/lang/Object;
    //   1991: checkcast net/minecraft/world/effect/MobEffect
    //   1994: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1997: ifeq -> 2029
    //   2000: aload #7
    //   2002: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2005: ldc_w 'mode_fly'
    //   2008: invokestatic random : ()D
    //   2011: ldc2_w 0.5
    //   2014: dcmpg
    //   2015: ifge -> 2023
    //   2018: bipush #-2
    //   2020: goto -> 2025
    //   2023: bipush #-3
    //   2025: i2d
    //   2026: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2029: iload #14
    //   2031: ifeq -> 2103
    //   2034: iload #16
    //   2036: ifne -> 2049
    //   2039: invokestatic random : ()D
    //   2042: ldc2_w 0.2
    //   2045: dcmpg
    //   2046: ifge -> 2103
    //   2049: aload #7
    //   2051: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   2054: ldc2_w 8.0
    //   2057: dcmpl
    //   2058: ifle -> 2103
    //   2061: aload #7
    //   2063: instanceof net/minecraft/world/entity/LivingEntity
    //   2066: ifeq -> 2103
    //   2069: aload #7
    //   2071: checkcast net/minecraft/world/entity/LivingEntity
    //   2074: astore #47
    //   2076: aload #47
    //   2078: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOUBLE_JUMP_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   2081: invokevirtual get : ()Ljava/lang/Object;
    //   2084: checkcast net/minecraft/world/effect/MobEffect
    //   2087: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2090: ifeq -> 2103
    //   2093: aload_0
    //   2094: dload_1
    //   2095: dload_3
    //   2096: dload #5
    //   2098: aload #7
    //   2100: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2103: aload #7
    //   2105: instanceof net/minecraft/world/entity/LivingEntity
    //   2108: ifeq -> 2126
    //   2111: aload #7
    //   2113: checkcast net/minecraft/world/entity/LivingEntity
    //   2116: astore #47
    //   2118: aload #47
    //   2120: invokevirtual m_21233_ : ()F
    //   2123: goto -> 2129
    //   2126: ldc_w -1.0
    //   2129: ldc_w 800.0
    //   2132: fcmpl
    //   2133: iflt -> 2142
    //   2136: sipush #150
    //   2139: goto -> 2144
    //   2142: bipush #50
    //   2144: i2d
    //   2145: dstore #31
    //   2147: aload #7
    //   2149: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   2152: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   2155: new net/minecraft/resources/ResourceLocation
    //   2158: dup
    //   2159: ldc_w 'jujutsucraft:can_use_reverse_cursed_technique'
    //   2162: invokespecial <init> : (Ljava/lang/String;)V
    //   2165: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2168: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2171: ifne -> 2240
    //   2174: aload #7
    //   2176: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2179: ldc_w 'entity_can_use_rct'
    //   2182: invokevirtual m_128441_ : (Ljava/lang/String;)Z
    //   2185: ifeq -> 2205
    //   2188: aload #7
    //   2190: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2193: ldc_w 'entity_can_use_rct'
    //   2196: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2199: ifeq -> 2205
    //   2202: goto -> 2240
    //   2205: aload #7
    //   2207: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
    //   2210: ifeq -> 3373
    //   2213: aload #7
    //   2215: checkcast net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
    //   2218: astore #47
    //   2220: aload #47
    //   2222: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   2225: getstatic net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity.DATA_awaking : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   2228: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   2231: checkcast java/lang/Boolean
    //   2234: invokevirtual booleanValue : ()Z
    //   2237: ifeq -> 3373
    //   2240: aload #7
    //   2242: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   2245: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   2248: new net/minecraft/resources/ResourceLocation
    //   2251: dup
    //   2252: ldc_w 'jujutsucraft:can_use_reverse_cursed_technique_output'
    //   2255: invokespecial <init> : (Ljava/lang/String;)V
    //   2258: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2261: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2264: istore #18
    //   2266: iload #13
    //   2268: ifne -> 2499
    //   2271: dload #33
    //   2273: ldc2_w 8.0
    //   2276: dcmpg
    //   2277: ifge -> 2440
    //   2280: iconst_1
    //   2281: istore #13
    //   2283: aload #7
    //   2285: instanceof net/minecraft/world/entity/LivingEntity
    //   2288: ifeq -> 2306
    //   2291: aload #7
    //   2293: checkcast net/minecraft/world/entity/LivingEntity
    //   2296: astore #48
    //   2298: aload #48
    //   2300: invokevirtual m_21223_ : ()F
    //   2303: goto -> 2309
    //   2306: ldc_w -1.0
    //   2309: f2d
    //   2310: aload #7
    //   2312: instanceof net/minecraft/world/entity/LivingEntity
    //   2315: ifeq -> 2333
    //   2318: aload #7
    //   2320: checkcast net/minecraft/world/entity/LivingEntity
    //   2323: astore #49
    //   2325: aload #49
    //   2327: invokevirtual m_21233_ : ()F
    //   2330: goto -> 2336
    //   2333: ldc_w -1.0
    //   2336: f2d
    //   2337: ldc2_w 0.5
    //   2340: dmul
    //   2341: dcmpg
    //   2342: ifgt -> 2348
    //   2345: iconst_0
    //   2346: istore #13
    //   2348: aload #7
    //   2350: instanceof net/minecraft/world/entity/LivingEntity
    //   2353: ifeq -> 2380
    //   2356: aload #7
    //   2358: checkcast net/minecraft/world/entity/LivingEntity
    //   2361: astore #48
    //   2363: aload #48
    //   2365: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   2368: invokevirtual get : ()Ljava/lang/Object;
    //   2371: checkcast net/minecraft/world/effect/MobEffect
    //   2374: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2377: ifne -> 2440
    //   2380: aload #7
    //   2382: instanceof net/minecraft/world/entity/LivingEntity
    //   2385: ifeq -> 2432
    //   2388: aload #7
    //   2390: checkcast net/minecraft/world/entity/LivingEntity
    //   2393: astore #49
    //   2395: aload #49
    //   2397: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   2400: invokevirtual get : ()Ljava/lang/Object;
    //   2403: checkcast net/minecraft/world/effect/MobEffect
    //   2406: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2409: ifeq -> 2432
    //   2412: aload #49
    //   2414: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   2417: invokevirtual get : ()Ljava/lang/Object;
    //   2420: checkcast net/minecraft/world/effect/MobEffect
    //   2423: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2426: invokevirtual m_19564_ : ()I
    //   2429: goto -> 2433
    //   2432: iconst_0
    //   2433: iconst_1
    //   2434: if_icmplt -> 2440
    //   2437: iconst_0
    //   2438: istore #13
    //   2440: aload #7
    //   2442: instanceof net/minecraft/world/entity/LivingEntity
    //   2445: ifeq -> 2463
    //   2448: aload #7
    //   2450: checkcast net/minecraft/world/entity/LivingEntity
    //   2453: astore #48
    //   2455: aload #48
    //   2457: invokevirtual m_21223_ : ()F
    //   2460: goto -> 2466
    //   2463: ldc_w -1.0
    //   2466: aload #7
    //   2468: instanceof net/minecraft/world/entity/LivingEntity
    //   2471: ifeq -> 2489
    //   2474: aload #7
    //   2476: checkcast net/minecraft/world/entity/LivingEntity
    //   2479: astore #49
    //   2481: aload #49
    //   2483: invokevirtual m_21233_ : ()F
    //   2486: goto -> 2492
    //   2489: ldc_w -1.0
    //   2492: fcmpl
    //   2493: iflt -> 2499
    //   2496: iconst_1
    //   2497: istore #13
    //   2499: aload #7
    //   2501: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2504: ldc_w 'cnt_reverse_lim'
    //   2507: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2510: dconst_1
    //   2511: dadd
    //   2512: dload #31
    //   2514: dcmpl
    //   2515: iflt -> 2524
    //   2518: iconst_1
    //   2519: istore #13
    //   2521: iconst_0
    //   2522: istore #18
    //   2524: iload #18
    //   2526: ifeq -> 2902
    //   2529: iconst_0
    //   2530: istore #18
    //   2532: aload #7
    //   2534: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   2537: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   2540: new net/minecraft/resources/ResourceLocation
    //   2543: dup
    //   2544: ldc_w 'forge:cant_combat'
    //   2547: invokespecial <init> : (Ljava/lang/String;)V
    //   2550: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2553: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2556: ifne -> 2576
    //   2559: aload #7
    //   2561: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2564: ldc 'cnt_target'
    //   2566: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2569: ldc2_w 6.0
    //   2572: dcmpg
    //   2573: ifgt -> 2902
    //   2576: aload #7
    //   2578: invokevirtual m_20205_ : ()F
    //   2581: fconst_1
    //   2582: fmul
    //   2583: f2d
    //   2584: dstore #27
    //   2586: iconst_0
    //   2587: istore #17
    //   2589: new net/minecraft/world/phys/Vec3
    //   2592: dup
    //   2593: aload #7
    //   2595: invokevirtual m_20185_ : ()D
    //   2598: aload #7
    //   2600: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2603: getfield f_82479_ : D
    //   2606: dload #27
    //   2608: dmul
    //   2609: dadd
    //   2610: aload #7
    //   2612: invokevirtual m_20186_ : ()D
    //   2615: aload #7
    //   2617: invokevirtual m_20206_ : ()F
    //   2620: f2d
    //   2621: ldc2_w 0.9
    //   2624: dmul
    //   2625: dadd
    //   2626: aload #7
    //   2628: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2631: getfield f_82480_ : D
    //   2634: dload #27
    //   2636: dmul
    //   2637: dadd
    //   2638: aload #7
    //   2640: invokevirtual m_20189_ : ()D
    //   2643: aload #7
    //   2645: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2648: getfield f_82481_ : D
    //   2651: dload #27
    //   2653: dmul
    //   2654: dadd
    //   2655: invokespecial <init> : (DDD)V
    //   2658: astore #48
    //   2660: aload_0
    //   2661: ldc net/minecraft/world/entity/Entity
    //   2663: new net/minecraft/world/phys/AABB
    //   2666: dup
    //   2667: aload #48
    //   2669: aload #48
    //   2671: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   2674: dload #27
    //   2676: ldc2_w 3.0
    //   2679: dmul
    //   2680: ldc2_w 2.0
    //   2683: ddiv
    //   2684: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   2687: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   2692: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   2697: astore #49
    //   2699: aload #49
    //   2701: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2706: astore #50
    //   2708: aload #50
    //   2710: invokeinterface hasNext : ()Z
    //   2715: ifeq -> 2902
    //   2718: aload #50
    //   2720: invokeinterface next : ()Ljava/lang/Object;
    //   2725: checkcast net/minecraft/world/entity/Entity
    //   2728: astore #51
    //   2730: aload #51
    //   2732: instanceof net/minecraft/world/entity/LivingEntity
    //   2735: ifeq -> 2899
    //   2738: aload #51
    //   2740: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   2743: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   2746: new net/minecraft/resources/ResourceLocation
    //   2749: dup
    //   2750: ldc_w 'forge:not_living'
    //   2753: invokespecial <init> : (Ljava/lang/String;)V
    //   2756: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2759: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2762: ifne -> 2899
    //   2765: aload #51
    //   2767: invokevirtual m_6084_ : ()Z
    //   2770: ifeq -> 2899
    //   2773: aload #7
    //   2775: aload #51
    //   2777: if_acmpeq -> 2899
    //   2780: iconst_0
    //   2781: istore #17
    //   2783: aload_0
    //   2784: aload #7
    //   2786: aload #51
    //   2788: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   2791: ifeq -> 2813
    //   2794: aload #51
    //   2796: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2799: ldc 'CursedSpirit'
    //   2801: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2804: ifeq -> 2885
    //   2807: iconst_1
    //   2808: istore #17
    //   2810: goto -> 2885
    //   2813: aload #51
    //   2815: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2818: ldc 'CursedSpirit'
    //   2820: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2823: ifne -> 2885
    //   2826: aload #51
    //   2828: instanceof net/minecraft/world/entity/LivingEntity
    //   2831: ifeq -> 2849
    //   2834: aload #51
    //   2836: checkcast net/minecraft/world/entity/LivingEntity
    //   2839: astore #52
    //   2841: aload #52
    //   2843: invokevirtual m_21223_ : ()F
    //   2846: goto -> 2852
    //   2849: ldc_w -1.0
    //   2852: aload #51
    //   2854: instanceof net/minecraft/world/entity/LivingEntity
    //   2857: ifeq -> 2875
    //   2860: aload #51
    //   2862: checkcast net/minecraft/world/entity/LivingEntity
    //   2865: astore #53
    //   2867: aload #53
    //   2869: invokevirtual m_21233_ : ()F
    //   2872: goto -> 2878
    //   2875: ldc_w -1.0
    //   2878: fcmpg
    //   2879: ifge -> 2885
    //   2882: iconst_1
    //   2883: istore #17
    //   2885: iload #17
    //   2887: ifeq -> 2899
    //   2890: iconst_1
    //   2891: istore #18
    //   2893: iconst_0
    //   2894: istore #13
    //   2896: goto -> 2902
    //   2899: goto -> 2708
    //   2902: iload #13
    //   2904: ifeq -> 2913
    //   2907: iconst_0
    //   2908: istore #12
    //   2910: goto -> 2949
    //   2913: iconst_1
    //   2914: istore #12
    //   2916: iload #18
    //   2918: ifeq -> 2949
    //   2921: aload #7
    //   2923: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2926: ldc_w 'cnt_reverse_test'
    //   2929: aload #7
    //   2931: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2934: ldc_w 'cnt_reverse_test'
    //   2937: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2940: ldc2_w 100.0
    //   2943: invokestatic max : (DD)D
    //   2946: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2949: aload #7
    //   2951: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2954: ldc_w 'cnt_reverse_test'
    //   2957: aload #7
    //   2959: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2962: ldc_w 'cnt_reverse_test'
    //   2965: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2968: dconst_1
    //   2969: dadd
    //   2970: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2973: iload #12
    //   2975: ifeq -> 3124
    //   2978: aload #7
    //   2980: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2983: ldc_w 'cnt_reverse_test'
    //   2986: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2989: ldc2_w 100.0
    //   2992: dcmpl
    //   2993: ifle -> 3159
    //   2996: aload #7
    //   2998: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3001: ldc_w 'cnt_reverse_test'
    //   3004: dconst_0
    //   3005: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3008: aload #7
    //   3010: instanceof net/minecraft/world/entity/LivingEntity
    //   3013: ifeq -> 3040
    //   3016: aload #7
    //   3018: checkcast net/minecraft/world/entity/LivingEntity
    //   3021: astore #48
    //   3023: aload #48
    //   3025: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   3028: invokevirtual get : ()Ljava/lang/Object;
    //   3031: checkcast net/minecraft/world/effect/MobEffect
    //   3034: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3037: ifne -> 3159
    //   3040: aload #7
    //   3042: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3045: ldc_w 'PRESS_M'
    //   3048: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   3051: ifne -> 3159
    //   3054: aload #7
    //   3056: instanceof net/minecraft/world/entity/LivingEntity
    //   3059: ifeq -> 3102
    //   3062: aload #7
    //   3064: checkcast net/minecraft/world/entity/LivingEntity
    //   3067: astore #49
    //   3069: aload #49
    //   3071: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3074: invokevirtual m_5776_ : ()Z
    //   3077: ifne -> 3102
    //   3080: aload #49
    //   3082: new net/minecraft/world/effect/MobEffectInstance
    //   3085: dup
    //   3086: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   3089: bipush #18
    //   3091: bipush #9
    //   3093: iconst_0
    //   3094: iconst_0
    //   3095: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   3098: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   3101: pop
    //   3102: aload #7
    //   3104: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3107: ldc_w 'cnt_reverse'
    //   3110: ldc2_w 15.0
    //   3113: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3116: aload #7
    //   3118: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   3121: goto -> 3159
    //   3124: iload #15
    //   3126: ifne -> 3159
    //   3129: aload #7
    //   3131: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3134: ldc_w 'cnt_reverse_lim'
    //   3137: aload #7
    //   3139: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3142: ldc_w 'cnt_reverse_lim'
    //   3145: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3148: ldc2_w 0.1
    //   3151: dsub
    //   3152: dconst_0
    //   3153: invokestatic max : (DD)D
    //   3156: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3159: aload #7
    //   3161: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3164: ldc_w 'PRESS_M'
    //   3167: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   3170: ifeq -> 3373
    //   3173: aload #7
    //   3175: instanceof net/minecraft/world/entity/LivingEntity
    //   3178: ifeq -> 3229
    //   3181: aload #7
    //   3183: checkcast net/minecraft/world/entity/LivingEntity
    //   3186: astore #48
    //   3188: aload #48
    //   3190: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   3193: invokevirtual get : ()Ljava/lang/Object;
    //   3196: checkcast net/minecraft/world/effect/MobEffect
    //   3199: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3202: ifeq -> 3229
    //   3205: aload #7
    //   3207: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3210: ldc_w 'cnt_reverse_lim'
    //   3213: aload #7
    //   3215: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3218: ldc_w 'cnt_reverse_lim'
    //   3221: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3224: dconst_1
    //   3225: dadd
    //   3226: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3229: aload #7
    //   3231: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3234: ldc_w 'cnt_reverse'
    //   3237: aload #7
    //   3239: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3242: ldc_w 'cnt_reverse'
    //   3245: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3248: dconst_1
    //   3249: dsub
    //   3250: dconst_0
    //   3251: invokestatic max : (DD)D
    //   3254: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3257: iload #12
    //   3259: ifne -> 3373
    //   3262: aload #7
    //   3264: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3267: ldc_w 'cnt_reverse'
    //   3270: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3273: dconst_0
    //   3274: dcmpg
    //   3275: ifle -> 3356
    //   3278: aload #7
    //   3280: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3283: ldc_w 'cnt_reverse_lim'
    //   3286: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3289: dload #31
    //   3291: dcmpl
    //   3292: ifge -> 3356
    //   3295: aload #7
    //   3297: instanceof net/minecraft/world/entity/LivingEntity
    //   3300: ifeq -> 3318
    //   3303: aload #7
    //   3305: checkcast net/minecraft/world/entity/LivingEntity
    //   3308: astore #48
    //   3310: aload #48
    //   3312: invokevirtual m_21223_ : ()F
    //   3315: goto -> 3321
    //   3318: ldc_w -1.0
    //   3321: aload #7
    //   3323: instanceof net/minecraft/world/entity/LivingEntity
    //   3326: ifeq -> 3344
    //   3329: aload #7
    //   3331: checkcast net/minecraft/world/entity/LivingEntity
    //   3334: astore #49
    //   3336: aload #49
    //   3338: invokevirtual m_21233_ : ()F
    //   3341: goto -> 3347
    //   3344: ldc_w -1.0
    //   3347: fcmpl
    //   3348: iflt -> 3373
    //   3351: iload #18
    //   3353: ifne -> 3373
    //   3356: aload #7
    //   3358: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3361: ldc_w 'cnt_reverse'
    //   3364: dconst_0
    //   3365: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3368: aload #7
    //   3370: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   3373: iload #15
    //   3375: ifeq -> 3976
    //   3378: aload #7
    //   3380: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3383: ldc 'skill'
    //   3385: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3388: dconst_0
    //   3389: dcmpl
    //   3390: ifne -> 3976
    //   3393: aload #7
    //   3395: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3398: ldc_w 'cnt_weapon_main'
    //   3401: aload #7
    //   3403: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3406: ldc_w 'cnt_weapon_main'
    //   3409: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3412: dconst_1
    //   3413: dadd
    //   3414: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3417: aload #7
    //   3419: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3422: ldc_w 'cnt_weapon_off'
    //   3425: aload #7
    //   3427: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3430: ldc_w 'cnt_weapon_off'
    //   3433: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3436: dconst_1
    //   3437: dadd
    //   3438: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3441: iconst_0
    //   3442: istore #17
    //   3444: iconst_0
    //   3445: istore #20
    //   3447: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3450: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3453: astore #9
    //   3455: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3458: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3461: astore #10
    //   3463: aload #7
    //   3465: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3468: ldc_w 'cnt_weapon_main'
    //   3471: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3474: ldc2_w 20.0
    //   3477: dcmpl
    //   3478: ifle -> 3611
    //   3481: aload #7
    //   3483: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3486: ldc_w 'cnt_weapon_main'
    //   3489: dconst_0
    //   3490: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3493: aload #7
    //   3495: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3498: ldc_w 'cnt_weapon_off'
    //   3501: aload #7
    //   3503: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3506: ldc_w 'cnt_weapon_off'
    //   3509: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3512: ldc2_w 100.0
    //   3515: invokestatic min : (DD)D
    //   3518: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3521: aload #7
    //   3523: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3526: ldc_w 'cnt_weapon_main'
    //   3529: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3532: aload #7
    //   3534: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3537: ldc_w 'cnt_weapon_off'
    //   3540: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3543: dsub
    //   3544: invokestatic abs : (D)D
    //   3547: ldc2_w 20.0
    //   3550: dcmpg
    //   3551: ifge -> 3580
    //   3554: aload #7
    //   3556: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3559: ldc_w 'cnt_weapon_main'
    //   3562: aload #7
    //   3564: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3567: ldc_w 'cnt_weapon_off'
    //   3570: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3573: ldc2_w 20.0
    //   3576: dsub
    //   3577: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3580: iconst_1
    //   3581: istore #17
    //   3583: aload #7
    //   3585: instanceof net/minecraft/world/entity/LivingEntity
    //   3588: ifeq -> 3606
    //   3591: aload #7
    //   3593: checkcast net/minecraft/world/entity/LivingEntity
    //   3596: astore #47
    //   3598: aload #47
    //   3600: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3603: goto -> 3609
    //   3606: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3609: astore #9
    //   3611: aload #7
    //   3613: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3616: ldc_w 'cnt_weapon_off'
    //   3619: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3622: ldc2_w 60.0
    //   3625: dcmpl
    //   3626: ifle -> 3733
    //   3629: aload #7
    //   3631: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3634: ldc_w 'cnt_weapon_off'
    //   3637: ldc2_w 40.0
    //   3640: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3643: aload #7
    //   3645: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3648: ldc_w 'cnt_weapon_main'
    //   3651: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3654: aload #7
    //   3656: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3659: ldc_w 'cnt_weapon_off'
    //   3662: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3665: dsub
    //   3666: invokestatic abs : (D)D
    //   3669: ldc2_w 20.0
    //   3672: dcmpg
    //   3673: ifge -> 3702
    //   3676: aload #7
    //   3678: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3681: ldc_w 'cnt_weapon_off'
    //   3684: aload #7
    //   3686: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3689: ldc_w 'cnt_weapon_main'
    //   3692: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3695: ldc2_w 20.0
    //   3698: dsub
    //   3699: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3702: iconst_1
    //   3703: istore #20
    //   3705: aload #7
    //   3707: instanceof net/minecraft/world/entity/LivingEntity
    //   3710: ifeq -> 3728
    //   3713: aload #7
    //   3715: checkcast net/minecraft/world/entity/LivingEntity
    //   3718: astore #47
    //   3720: aload #47
    //   3722: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3725: goto -> 3731
    //   3728: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3731: astore #10
    //   3733: iload #17
    //   3735: iload #20
    //   3737: ixor
    //   3738: ifeq -> 3976
    //   3741: dconst_0
    //   3742: dstore #39
    //   3744: iload #17
    //   3746: ifeq -> 3763
    //   3749: aload #9
    //   3751: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3754: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SUPREME_MARTIAL_SOLUTION : Lnet/minecraftforge/registries/RegistryObject;
    //   3757: invokevirtual get : ()Ljava/lang/Object;
    //   3760: if_acmpeq -> 3782
    //   3763: iload #20
    //   3765: ifeq -> 3802
    //   3768: aload #10
    //   3770: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3773: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SUPREME_MARTIAL_SOLUTION : Lnet/minecraftforge/registries/RegistryObject;
    //   3776: invokevirtual get : ()Ljava/lang/Object;
    //   3779: if_acmpne -> 3802
    //   3782: dload #33
    //   3784: ldc2_w 40.0
    //   3787: dcmpg
    //   3788: ifge -> 3802
    //   3791: aload_0
    //   3792: aload #7
    //   3794: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   3797: ldc2_w 200.0
    //   3800: dstore #39
    //   3802: iload #17
    //   3804: ifeq -> 3821
    //   3807: aload #9
    //   3809: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3812: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DAITENGU_FAN : Lnet/minecraftforge/registries/RegistryObject;
    //   3815: invokevirtual get : ()Ljava/lang/Object;
    //   3818: if_acmpeq -> 3840
    //   3821: iload #20
    //   3823: ifeq -> 3864
    //   3826: aload #10
    //   3828: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3831: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DAITENGU_FAN : Lnet/minecraftforge/registries/RegistryObject;
    //   3834: invokevirtual get : ()Ljava/lang/Object;
    //   3837: if_acmpne -> 3864
    //   3840: dload #33
    //   3842: ldc2_w 24.0
    //   3845: dcmpg
    //   3846: ifge -> 3864
    //   3849: aload_0
    //   3850: dload_1
    //   3851: dload_3
    //   3852: dload #5
    //   3854: aload #7
    //   3856: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3859: ldc2_w 200.0
    //   3862: dstore #39
    //   3864: iload #17
    //   3866: ifeq -> 3883
    //   3869: aload #9
    //   3871: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3874: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DRAGON_BONE : Lnet/minecraftforge/registries/RegistryObject;
    //   3877: invokevirtual get : ()Ljava/lang/Object;
    //   3880: if_acmpeq -> 3902
    //   3883: iload #20
    //   3885: ifeq -> 3922
    //   3888: aload #10
    //   3890: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3893: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DRAGON_BONE : Lnet/minecraftforge/registries/RegistryObject;
    //   3896: invokevirtual get : ()Ljava/lang/Object;
    //   3899: if_acmpne -> 3922
    //   3902: dload #33
    //   3904: ldc2_w 32.0
    //   3907: dcmpg
    //   3908: ifge -> 3922
    //   3911: aload_0
    //   3912: aload #7
    //   3914: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   3917: ldc2_w 100.0
    //   3920: dstore #39
    //   3922: dload #39
    //   3924: dconst_0
    //   3925: dcmpl
    //   3926: ifle -> 3976
    //   3929: iload #17
    //   3931: ifeq -> 3954
    //   3934: aload #7
    //   3936: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3939: ldc_w 'cnt_weapon_main'
    //   3942: ldc2_w 20.0
    //   3945: dload #39
    //   3947: dsub
    //   3948: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3951: goto -> 3976
    //   3954: iload #20
    //   3956: ifeq -> 3976
    //   3959: aload #7
    //   3961: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3964: ldc_w 'cnt_weapon_off'
    //   3967: ldc2_w 60.0
    //   3970: dload #39
    //   3972: dsub
    //   3973: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3976: iload #14
    //   3978: ifeq -> 4840
    //   3981: aload #7
    //   3983: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3986: ldc 'skill'
    //   3988: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3991: dconst_0
    //   3992: dcmpl
    //   3993: ifne -> 4840
    //   3996: aload #7
    //   3998: invokevirtual m_20072_ : ()Z
    //   4001: ifeq -> 4840
    //   4004: aload #7
    //   4006: invokevirtual m_20142_ : ()Z
    //   4009: ifeq -> 4840
    //   4012: aload #7
    //   4014: instanceof net/minecraft/world/entity/LivingEntity
    //   4017: ifeq -> 4840
    //   4020: aload #7
    //   4022: checkcast net/minecraft/world/entity/LivingEntity
    //   4025: astore #47
    //   4027: aload #47
    //   4029: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   4032: getstatic net/minecraftforge/common/ForgeMod.SWIM_SPEED : Lnet/minecraftforge/registries/RegistryObject;
    //   4035: invokevirtual get : ()Ljava/lang/Object;
    //   4038: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   4041: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   4044: ifeq -> 4840
    //   4047: aload #8
    //   4049: instanceof net/minecraft/world/entity/LivingEntity
    //   4052: ifeq -> 4375
    //   4055: aload #8
    //   4057: invokevirtual m_20185_ : ()D
    //   4060: aload #8
    //   4062: invokevirtual m_20186_ : ()D
    //   4065: aload #8
    //   4067: invokevirtual m_20206_ : ()F
    //   4070: f2d
    //   4071: ldc2_w 0.5
    //   4074: dmul
    //   4075: dadd
    //   4076: aload #8
    //   4078: invokevirtual m_20189_ : ()D
    //   4081: aload #7
    //   4083: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   4086: aload #7
    //   4088: invokevirtual m_20146_ : ()I
    //   4091: iconst_4
    //   4092: if_icmpge -> 4195
    //   4095: aload #7
    //   4097: astore #48
    //   4099: aload #48
    //   4101: aload #7
    //   4103: invokevirtual m_146908_ : ()F
    //   4106: invokevirtual m_146922_ : (F)V
    //   4109: aload #48
    //   4111: ldc_w -90.0
    //   4114: invokevirtual m_146926_ : (F)V
    //   4117: aload #48
    //   4119: aload #48
    //   4121: invokevirtual m_146908_ : ()F
    //   4124: invokevirtual m_5618_ : (F)V
    //   4127: aload #48
    //   4129: aload #48
    //   4131: invokevirtual m_146908_ : ()F
    //   4134: invokevirtual m_5616_ : (F)V
    //   4137: aload #48
    //   4139: aload #48
    //   4141: invokevirtual m_146908_ : ()F
    //   4144: putfield f_19859_ : F
    //   4147: aload #48
    //   4149: aload #48
    //   4151: invokevirtual m_146909_ : ()F
    //   4154: putfield f_19860_ : F
    //   4157: aload #48
    //   4159: instanceof net/minecraft/world/entity/LivingEntity
    //   4162: ifeq -> 4192
    //   4165: aload #48
    //   4167: checkcast net/minecraft/world/entity/LivingEntity
    //   4170: astore #49
    //   4172: aload #49
    //   4174: aload #49
    //   4176: invokevirtual m_146908_ : ()F
    //   4179: putfield f_20884_ : F
    //   4182: aload #49
    //   4184: aload #49
    //   4186: invokevirtual m_146908_ : ()F
    //   4189: putfield f_20886_ : F
    //   4192: goto -> 4375
    //   4195: aload #7
    //   4197: invokevirtual m_20186_ : ()D
    //   4200: dstore #39
    //   4202: iconst_0
    //   4203: istore #48
    //   4205: iload #48
    //   4207: aload #7
    //   4209: invokevirtual m_20206_ : ()F
    //   4212: f2d
    //   4213: invokestatic ceil : (D)D
    //   4216: invokestatic round : (D)J
    //   4219: l2i
    //   4220: if_icmpge -> 4375
    //   4223: aload_0
    //   4224: aload #7
    //   4226: invokevirtual m_20185_ : ()D
    //   4229: dload #39
    //   4231: aload #7
    //   4233: invokevirtual m_20189_ : ()D
    //   4236: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   4239: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   4244: invokevirtual m_60734_ : ()Lnet/minecraft/world/level/block/Block;
    //   4247: instanceof net/minecraft/world/level/block/LiquidBlock
    //   4250: ifne -> 4363
    //   4253: aload #7
    //   4255: astore #49
    //   4257: aload #49
    //   4259: aload #7
    //   4261: invokevirtual m_146908_ : ()F
    //   4264: invokevirtual m_146922_ : (F)V
    //   4267: aload #49
    //   4269: aload #7
    //   4271: invokevirtual m_146909_ : ()F
    //   4274: f2d
    //   4275: ldc2_w 22.5
    //   4278: invokestatic max : (DD)D
    //   4281: d2f
    //   4282: invokevirtual m_146926_ : (F)V
    //   4285: aload #49
    //   4287: aload #49
    //   4289: invokevirtual m_146908_ : ()F
    //   4292: invokevirtual m_5618_ : (F)V
    //   4295: aload #49
    //   4297: aload #49
    //   4299: invokevirtual m_146908_ : ()F
    //   4302: invokevirtual m_5616_ : (F)V
    //   4305: aload #49
    //   4307: aload #49
    //   4309: invokevirtual m_146908_ : ()F
    //   4312: putfield f_19859_ : F
    //   4315: aload #49
    //   4317: aload #49
    //   4319: invokevirtual m_146909_ : ()F
    //   4322: putfield f_19860_ : F
    //   4325: aload #49
    //   4327: instanceof net/minecraft/world/entity/LivingEntity
    //   4330: ifeq -> 4360
    //   4333: aload #49
    //   4335: checkcast net/minecraft/world/entity/LivingEntity
    //   4338: astore #50
    //   4340: aload #50
    //   4342: aload #50
    //   4344: invokevirtual m_146908_ : ()F
    //   4347: putfield f_20884_ : F
    //   4350: aload #50
    //   4352: aload #50
    //   4354: invokevirtual m_146908_ : ()F
    //   4357: putfield f_20886_ : F
    //   4360: goto -> 4375
    //   4363: dload #39
    //   4365: dconst_1
    //   4366: dadd
    //   4367: dstore #39
    //   4369: iinc #48, 1
    //   4372: goto -> 4205
    //   4375: aload_0
    //   4376: aload #7
    //   4378: invokevirtual m_20185_ : ()D
    //   4381: aload #7
    //   4383: invokevirtual m_20186_ : ()D
    //   4386: aload #7
    //   4388: invokevirtual m_20189_ : ()D
    //   4391: dconst_1
    //   4392: aload #7
    //   4394: invokevirtual m_20205_ : ()F
    //   4397: fconst_1
    //   4398: fadd
    //   4399: f2d
    //   4400: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   4403: ifne -> 4840
    //   4406: dconst_1
    //   4407: dstore #39
    //   4409: aload #7
    //   4411: instanceof net/minecraft/world/entity/LivingEntity
    //   4414: ifeq -> 4492
    //   4417: aload #7
    //   4419: checkcast net/minecraft/world/entity/LivingEntity
    //   4422: astore #48
    //   4424: aload #48
    //   4426: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   4429: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4432: ifeq -> 4492
    //   4435: dload #39
    //   4437: ldc2_w 0.15
    //   4440: aload #7
    //   4442: instanceof net/minecraft/world/entity/LivingEntity
    //   4445: ifeq -> 4480
    //   4448: aload #7
    //   4450: checkcast net/minecraft/world/entity/LivingEntity
    //   4453: astore #49
    //   4455: aload #49
    //   4457: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   4460: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4463: ifeq -> 4480
    //   4466: aload #49
    //   4468: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   4471: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   4474: invokevirtual m_19564_ : ()I
    //   4477: goto -> 4481
    //   4480: iconst_0
    //   4481: iconst_1
    //   4482: iadd
    //   4483: i2d
    //   4484: dmul
    //   4485: dsub
    //   4486: dconst_0
    //   4487: invokestatic max : (DD)D
    //   4490: dstore #39
    //   4492: dload #39
    //   4494: aload #7
    //   4496: instanceof net/minecraft/world/entity/LivingEntity
    //   4499: ifeq -> 4549
    //   4502: aload #7
    //   4504: checkcast net/minecraft/world/entity/LivingEntity
    //   4507: astore #48
    //   4509: aload #48
    //   4511: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   4514: getstatic net/minecraftforge/common/ForgeMod.SWIM_SPEED : Lnet/minecraftforge/registries/RegistryObject;
    //   4517: invokevirtual get : ()Ljava/lang/Object;
    //   4520: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   4523: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   4526: ifeq -> 4549
    //   4529: aload #48
    //   4531: getstatic net/minecraftforge/common/ForgeMod.SWIM_SPEED : Lnet/minecraftforge/registries/RegistryObject;
    //   4534: invokevirtual get : ()Ljava/lang/Object;
    //   4537: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   4540: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   4543: invokevirtual m_22135_ : ()D
    //   4546: goto -> 4550
    //   4549: dconst_0
    //   4550: dconst_0
    //   4551: invokestatic max : (DD)D
    //   4554: ldc2_w 4.0
    //   4557: invokestatic min : (DD)D
    //   4560: dmul
    //   4561: dstore #39
    //   4563: ldc2_w 0.75
    //   4566: dload #39
    //   4568: dmul
    //   4569: dstore #43
    //   4571: aload #7
    //   4573: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   4576: invokevirtual m_7096_ : ()D
    //   4579: aload #7
    //   4581: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   4584: getfield f_82479_ : D
    //   4587: dload #43
    //   4589: dmul
    //   4590: dadd
    //   4591: dstore #41
    //   4593: aload #7
    //   4595: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   4598: invokevirtual m_7098_ : ()D
    //   4601: aload #7
    //   4603: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   4606: getfield f_82480_ : D
    //   4609: dload #43
    //   4611: dmul
    //   4612: dadd
    //   4613: dstore #35
    //   4615: aload #7
    //   4617: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   4620: invokevirtual m_7094_ : ()D
    //   4623: aload #7
    //   4625: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   4628: getfield f_82481_ : D
    //   4631: dload #43
    //   4633: dmul
    //   4634: dadd
    //   4635: dstore #37
    //   4637: dload #41
    //   4639: dconst_0
    //   4640: dcmpg
    //   4641: ifge -> 4669
    //   4644: aload #7
    //   4646: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   4649: invokevirtual m_7096_ : ()D
    //   4652: dload #41
    //   4654: dload #43
    //   4656: ldc2_w -1.0
    //   4659: dmul
    //   4660: invokestatic max : (DD)D
    //   4663: invokestatic min : (DD)D
    //   4666: goto -> 4689
    //   4669: aload #7
    //   4671: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   4674: invokevirtual m_7096_ : ()D
    //   4677: dload #41
    //   4679: dload #43
    //   4681: dconst_1
    //   4682: dmul
    //   4683: invokestatic min : (DD)D
    //   4686: invokestatic max : (DD)D
    //   4689: dstore #41
    //   4691: dload #35
    //   4693: dconst_0
    //   4694: dcmpg
    //   4695: ifge -> 4723
    //   4698: aload #7
    //   4700: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   4703: invokevirtual m_7098_ : ()D
    //   4706: dload #35
    //   4708: dload #43
    //   4710: ldc2_w -1.0
    //   4713: dmul
    //   4714: invokestatic max : (DD)D
    //   4717: invokestatic min : (DD)D
    //   4720: goto -> 4743
    //   4723: aload #7
    //   4725: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   4728: invokevirtual m_7098_ : ()D
    //   4731: dload #35
    //   4733: dload #43
    //   4735: dconst_1
    //   4736: dmul
    //   4737: invokestatic min : (DD)D
    //   4740: invokestatic max : (DD)D
    //   4743: dstore #35
    //   4745: dload #37
    //   4747: dconst_0
    //   4748: dcmpg
    //   4749: ifge -> 4777
    //   4752: aload #7
    //   4754: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   4757: invokevirtual m_7094_ : ()D
    //   4760: dload #37
    //   4762: dload #43
    //   4764: ldc2_w -1.0
    //   4767: dmul
    //   4768: invokestatic max : (DD)D
    //   4771: invokestatic min : (DD)D
    //   4774: goto -> 4797
    //   4777: aload #7
    //   4779: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   4782: invokevirtual m_7094_ : ()D
    //   4785: dload #37
    //   4787: dload #43
    //   4789: dconst_1
    //   4790: dmul
    //   4791: invokestatic min : (DD)D
    //   4794: invokestatic max : (DD)D
    //   4797: dstore #37
    //   4799: aload #7
    //   4801: new net/minecraft/world/phys/Vec3
    //   4804: dup
    //   4805: dload #41
    //   4807: dload #35
    //   4809: dload #37
    //   4811: invokespecial <init> : (DDD)V
    //   4814: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   4817: aload #7
    //   4819: instanceof net/minecraft/world/entity/Mob
    //   4822: ifeq -> 4840
    //   4825: aload #7
    //   4827: checkcast net/minecraft/world/entity/Mob
    //   4830: astore #48
    //   4832: aload #48
    //   4834: invokevirtual m_21573_ : ()Lnet/minecraft/world/entity/ai/navigation/PathNavigation;
    //   4837: invokevirtual m_26573_ : ()V
    //   4840: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #33	-> 0
    //   #34	-> 5
    //   #35	-> 6
    //   #36	-> 9
    //   #37	-> 14
    //   #38	-> 19
    //   #39	-> 22
    //   #40	-> 25
    //   #41	-> 28
    //   #42	-> 31
    //   #43	-> 34
    //   #44	-> 37
    //   #45	-> 40
    //   #46	-> 43
    //   #47	-> 46
    //   #48	-> 49
    //   #49	-> 52
    //   #50	-> 55
    //   #51	-> 58
    //   #52	-> 61
    //   #53	-> 64
    //   #54	-> 67
    //   #55	-> 70
    //   #56	-> 73
    //   #57	-> 76
    //   #58	-> 79
    //   #59	-> 82
    //   #60	-> 85
    //   #61	-> 88
    //   #62	-> 91
    //   #63	-> 117
    //   #64	-> 143
    //   #65	-> 169
    //   #66	-> 225
    //   #67	-> 257
    //   #68	-> 266
    //   #71	-> 267
    //   #72	-> 284
    //   #73	-> 312
    //   #75	-> 319
    //   #76	-> 324
    //   #77	-> 339
    //   #78	-> 344
    //   #80	-> 351
    //   #79	-> 359
    //   #80	-> 391
    //   #81	-> 422
    //   #82	-> 427
    //   #84	-> 430
    //   #85	-> 464
    //   #86	-> 492
    //   #87	-> 505
    //   #88	-> 508
    //   #89	-> 513
    //   #93	-> 516
    //   #94	-> 521
    //   #95	-> 526
    //   #96	-> 574
    //   #99	-> 577
    //   #100	-> 582
    //   #101	-> 587
    //   #102	-> 627
    //   #105	-> 632
    //   #106	-> 645
    //   #107	-> 680
    //   #108	-> 711
    //   #109	-> 718
    //   #110	-> 723
    //   #111	-> 731
    //   #114	-> 734
    //   #115	-> 742
    //   #116	-> 752
    //   #117	-> 755
    //   #118	-> 758
    //   #121	-> 761
    //   #122	-> 804
    //   #123	-> 817
    //   #124	-> 828
    //   #125	-> 831
    //   #126	-> 834
    //   #131	-> 837
    //   #134	-> 840
    //   #135	-> 845
    //   #136	-> 850
    //   #137	-> 858
    //   #140	-> 863
    //   #141	-> 876
    //   #142	-> 911
    //   #143	-> 942
    //   #144	-> 949
    //   #145	-> 954
    //   #146	-> 962
    //   #149	-> 965
    //   #150	-> 1008
    //   #151	-> 1019
    //   #152	-> 1022
    //   #153	-> 1025
    //   #157	-> 1028
    //   #160	-> 1031
    //   #161	-> 1036
    //   #162	-> 1051
    //   #164	-> 1054
    //   #165	-> 1086
    //   #166	-> 1144
    //   #169	-> 1150
    //   #172	-> 1153
    //   #173	-> 1198
    //   #176	-> 1201
    //   #177	-> 1218
    //   #178	-> 1223
    //   #179	-> 1236
    //   #180	-> 1296
    //   #181	-> 1310
    //   #182	-> 1366
    //   #183	-> 1398
    //   #184	-> 1418
    //   #185	-> 1424
    //   #186	-> 1433
    //   #189	-> 1436
    //   #190	-> 1468
    //   #191	-> 1509
    //   #197	-> 1512
    //   #198	-> 1539
    //   #200	-> 1542
    //   #202	-> 1562
    //   #205	-> 1565
    //   #206	-> 1570
    //   #207	-> 1576
    //   #208	-> 1589
    //   #209	-> 1616
    //   #210	-> 1626
    //   #211	-> 1679
    //   #214	-> 1691
    //   #215	-> 1695
    //   #216	-> 1714
    //   #217	-> 1731
    //   #218	-> 1780
    //   #220	-> 1791
    //   #216	-> 1841
    //   #226	-> 1845
    //   #227	-> 1877
    //   #228	-> 1902
    //   #229	-> 1914
    //   #230	-> 1920
    //   #231	-> 1932
    //   #232	-> 1945
    //   #233	-> 1960
    //   #235	-> 1968
    //   #236	-> 2000
    //   #239	-> 2029
    //   #240	-> 2049
    //   #241	-> 2061
    //   #242	-> 2093
    //   #246	-> 2103
    //   #247	-> 2147
    //   #248	-> 2176
    //   #249	-> 2213
    //   #250	-> 2240
    //   #251	-> 2266
    //   #252	-> 2271
    //   #253	-> 2280
    //   #254	-> 2283
    //   #255	-> 2345
    //   #257	-> 2348
    //   #258	-> 2380
    //   #259	-> 2437
    //   #262	-> 2440
    //   #263	-> 2496
    //   #266	-> 2499
    //   #267	-> 2518
    //   #268	-> 2521
    //   #270	-> 2524
    //   #271	-> 2529
    //   #272	-> 2532
    //   #273	-> 2576
    //   #274	-> 2586
    //   #276	-> 2589
    //   #277	-> 2660
    //   #278	-> 2699
    //   #279	-> 2730
    //   #280	-> 2773
    //   #281	-> 2780
    //   #282	-> 2783
    //   #283	-> 2794
    //   #284	-> 2807
    //   #287	-> 2813
    //   #288	-> 2826
    //   #289	-> 2882
    //   #293	-> 2885
    //   #294	-> 2890
    //   #295	-> 2893
    //   #296	-> 2896
    //   #300	-> 2899
    //   #304	-> 2902
    //   #305	-> 2907
    //   #307	-> 2913
    //   #308	-> 2916
    //   #309	-> 2921
    //   #312	-> 2949
    //   #313	-> 2973
    //   #314	-> 2978
    //   #315	-> 2996
    //   #316	-> 3008
    //   #317	-> 3054
    //   #318	-> 3080
    //   #319	-> 3102
    //   #320	-> 3116
    //   #324	-> 3124
    //   #325	-> 3129
    //   #328	-> 3159
    //   #329	-> 3173
    //   #330	-> 3205
    //   #332	-> 3229
    //   #333	-> 3257
    //   #334	-> 3262
    //   #335	-> 3295
    //   #336	-> 3356
    //   #337	-> 3368
    //   #342	-> 3373
    //   #343	-> 3378
    //   #344	-> 3393
    //   #345	-> 3417
    //   #346	-> 3441
    //   #347	-> 3444
    //   #348	-> 3447
    //   #349	-> 3455
    //   #350	-> 3463
    //   #351	-> 3481
    //   #352	-> 3493
    //   #353	-> 3521
    //   #354	-> 3554
    //   #356	-> 3580
    //   #357	-> 3583
    //   #359	-> 3611
    //   #360	-> 3629
    //   #361	-> 3643
    //   #362	-> 3676
    //   #364	-> 3702
    //   #365	-> 3705
    //   #367	-> 3733
    //   #368	-> 3741
    //   #369	-> 3744
    //   #370	-> 3782
    //   #371	-> 3791
    //   #372	-> 3797
    //   #375	-> 3802
    //   #376	-> 3840
    //   #377	-> 3849
    //   #378	-> 3859
    //   #381	-> 3864
    //   #382	-> 3902
    //   #383	-> 3911
    //   #384	-> 3917
    //   #387	-> 3922
    //   #388	-> 3929
    //   #389	-> 3934
    //   #390	-> 3954
    //   #391	-> 3959
    //   #397	-> 3976
    //   #398	-> 3981
    //   #399	-> 3996
    //   #400	-> 4012
    //   #401	-> 4047
    //   #402	-> 4055
    //   #403	-> 4086
    //   #405	-> 4095
    //   #406	-> 4099
    //   #407	-> 4109
    //   #408	-> 4117
    //   #409	-> 4127
    //   #410	-> 4137
    //   #411	-> 4147
    //   #412	-> 4157
    //   #413	-> 4172
    //   #414	-> 4182
    //   #416	-> 4192
    //   #418	-> 4195
    //   #419	-> 4202
    //   #420	-> 4223
    //   #422	-> 4253
    //   #423	-> 4257
    //   #424	-> 4267
    //   #425	-> 4285
    //   #426	-> 4295
    //   #427	-> 4305
    //   #428	-> 4315
    //   #429	-> 4325
    //   #430	-> 4340
    //   #431	-> 4350
    //   #434	-> 4360
    //   #436	-> 4363
    //   #419	-> 4369
    //   #440	-> 4375
    //   #441	-> 4406
    //   #442	-> 4409
    //   #443	-> 4435
    //   #445	-> 4492
    //   #446	-> 4494
    //   #445	-> 4557
    //   #448	-> 4563
    //   #449	-> 4571
    //   #450	-> 4593
    //   #451	-> 4615
    //   #452	-> 4637
    //   #453	-> 4691
    //   #454	-> 4745
    //   #455	-> 4799
    //   #456	-> 4817
    //   #457	-> 4832
    //   #463	-> 4840
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   106	8	47	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   184	38	47	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   240	27	47	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   398	17	47	_livEnt12	Lnet/minecraft/world/entity/LivingEntity;
    //   366	53	48	_livEnt11	Lnet/minecraft/world/entity/LivingEntity;
    //   445	17	47	_livEnt13	Lnet/minecraft/world/entity/LivingEntity;
    //   541	17	47	_livEnt16	Lnet/minecraft/world/entity/LivingEntity;
    //   610	17	47	_livEnt18	Lnet/minecraft/world/entity/LivingEntity;
    //   711	126	50	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   645	195	47	_center	Lnet/minecraft/world/phys/Vec3;
    //   680	160	48	_entfound	Ljava/util/List;
    //   942	86	50	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   876	155	47	_center	Lnet/minecraft/world/phys/Vec3;
    //   911	120	48	_entfound	Ljava/util/List;
    //   1101	37	48	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1069	81	47	_livEnt32	Lnet/minecraft/world/entity/LivingEntity;
    //   1181	20	47	_livEnt35	Lnet/minecraft/world/entity/LivingEntity;
    //   1251	37	47	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1325	37	48	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1381	37	49	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1451	61	48	_livEnt40	Lnet/minecraft/world/entity/LivingEntity;
    //   1674	17	47	_livEnt49	Lnet/minecraft/world/entity/LivingEntity;
    //   1806	26	49	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1695	150	48	_ent	Lnet/minecraft/world/entity/Entity;
    //   1960	8	47	_entity	Lnet/minecraft/world/entity/Mob;
    //   1983	46	47	_livEnt59	Lnet/minecraft/world/entity/LivingEntity;
    //   2076	27	47	_livEnt61	Lnet/minecraft/world/entity/LivingEntity;
    //   2118	8	47	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2220	20	47	_datEntL66	Lnet/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity;
    //   2298	8	48	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2325	8	49	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2363	17	48	_livEnt70	Lnet/minecraft/world/entity/LivingEntity;
    //   2395	37	49	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2455	8	48	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2481	8	49	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2841	8	52	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2867	8	53	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2730	169	51	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   2660	242	48	_center	Lnet/minecraft/world/phys/Vec3;
    //   2699	203	49	_entfound	Ljava/util/List;
    //   3023	17	48	_livEnt100	Lnet/minecraft/world/entity/LivingEntity;
    //   3069	33	49	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3188	41	48	_livEnt107	Lnet/minecraft/world/entity/LivingEntity;
    //   3310	8	48	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3336	8	49	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3598	8	47	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3720	8	47	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   4172	20	49	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   4099	93	48	_ent	Lnet/minecraft/world/entity/Entity;
    //   4340	20	50	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   4257	103	49	_ent	Lnet/minecraft/world/entity/Entity;
    //   4205	170	48	index0	I
    //   4455	25	49	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   4424	68	48	_livEnt171	Lnet/minecraft/world/entity/LivingEntity;
    //   4509	40	48	_livingEntity173	Lnet/minecraft/world/entity/LivingEntity;
    //   4832	8	48	_entity	Lnet/minecraft/world/entity/Mob;
    //   4027	813	47	_livingEntity149	Lnet/minecraft/world/entity/LivingEntity;
    //   0	4841	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	4841	1	x	D
    //   0	4841	3	y	D
    //   0	4841	5	z	D
    //   0	4841	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	4832	8	target_entity	Lnet/minecraft/world/entity/Entity;
    //   14	4827	9	mainItem	Lnet/minecraft/world/item/ItemStack;
    //   19	4822	10	offItem	Lnet/minecraft/world/item/ItemStack;
    //   22	4819	11	logic_guard	Z
    //   25	4816	12	logic_heal	Z
    //   28	4813	13	logic_heal_cancel	Z
    //   31	4810	14	test	Z
    //   34	4807	15	target	Z
    //   37	4804	16	logic_avoid	Z
    //   40	4801	17	using	Z
    //   43	4798	18	output	Z
    //   46	4795	19	infinity	Z
    //   49	4792	20	using2	Z
    //   52	4789	21	x_knockback	D
    //   55	4786	23	y_knockback	D
    //   58	4783	25	z_knockback	D
    //   61	4780	27	dis	D
    //   64	4777	29	old_skill	D
    //   67	4774	31	limit	D
    //   70	4771	33	distance	D
    //   73	4768	35	y_power	D
    //   76	4765	37	z_power	D
    //   79	4762	39	fix	D
    //   82	4759	41	x_power	D
    //   85	4756	43	speed	D
    //   88	4753	45	level_neutralization	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   680	160	48	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
    //   911	120	48	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
    //   2699	203	49	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIActive2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */