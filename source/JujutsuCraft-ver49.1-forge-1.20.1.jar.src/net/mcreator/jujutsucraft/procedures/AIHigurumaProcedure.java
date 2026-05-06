package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIHigurumaProcedure {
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
    //   18: dconst_0
    //   19: dstore #16
    //   21: dconst_0
    //   22: dstore #18
    //   24: dconst_0
    //   25: dstore #20
    //   27: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   30: astore #22
    //   32: iconst_0
    //   33: istore #23
    //   35: iconst_0
    //   36: istore #24
    //   38: aconst_null
    //   39: astore #25
    //   41: aload #7
    //   43: invokevirtual m_6084_ : ()Z
    //   46: ifeq -> 1996
    //   49: aload_0
    //   50: dload_1
    //   51: dload_3
    //   52: dload #5
    //   54: aload #7
    //   56: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   59: ldc2_w 10.0
    //   62: dstore #10
    //   64: ldc2_w 3.0
    //   67: dstore #12
    //   69: aload #7
    //   71: instanceof net/minecraft/world/entity/LivingEntity
    //   74: ifeq -> 95
    //   77: aload #7
    //   79: checkcast net/minecraft/world/entity/LivingEntity
    //   82: astore #26
    //   84: aload #26
    //   86: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   89: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   92: ifne -> 144
    //   95: aload #7
    //   97: instanceof net/minecraft/world/entity/LivingEntity
    //   100: ifeq -> 144
    //   103: aload #7
    //   105: checkcast net/minecraft/world/entity/LivingEntity
    //   108: astore #27
    //   110: aload #27
    //   112: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   115: invokevirtual m_5776_ : ()Z
    //   118: ifne -> 144
    //   121: aload #27
    //   123: new net/minecraft/world/effect/MobEffectInstance
    //   126: dup
    //   127: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   130: ldc 2147483647
    //   132: dload #10
    //   134: d2i
    //   135: iconst_0
    //   136: iconst_0
    //   137: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   140: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   143: pop
    //   144: aload #7
    //   146: instanceof net/minecraft/world/entity/LivingEntity
    //   149: ifeq -> 170
    //   152: aload #7
    //   154: checkcast net/minecraft/world/entity/LivingEntity
    //   157: astore #26
    //   159: aload #26
    //   161: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   164: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   167: ifne -> 219
    //   170: aload #7
    //   172: instanceof net/minecraft/world/entity/LivingEntity
    //   175: ifeq -> 219
    //   178: aload #7
    //   180: checkcast net/minecraft/world/entity/LivingEntity
    //   183: astore #27
    //   185: aload #27
    //   187: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   190: invokevirtual m_5776_ : ()Z
    //   193: ifne -> 219
    //   196: aload #27
    //   198: new net/minecraft/world/effect/MobEffectInstance
    //   201: dup
    //   202: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   205: ldc 2147483647
    //   207: dload #12
    //   209: d2i
    //   210: iconst_0
    //   211: iconst_0
    //   212: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   215: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   218: pop
    //   219: aload #7
    //   221: instanceof net/minecraft/world/entity/LivingEntity
    //   224: ifeq -> 242
    //   227: aload #7
    //   229: checkcast net/minecraft/world/entity/LivingEntity
    //   232: astore #26
    //   234: aload #26
    //   236: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   239: goto -> 245
    //   242: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   245: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   248: astore #22
    //   250: aload #22
    //   252: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   255: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL : Lnet/minecraftforge/registries/RegistryObject;
    //   258: invokevirtual get : ()Ljava/lang/Object;
    //   261: if_acmpeq -> 292
    //   264: aload #22
    //   266: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   269: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL_LONG : Lnet/minecraftforge/registries/RegistryObject;
    //   272: invokevirtual get : ()Ljava/lang/Object;
    //   275: if_acmpeq -> 292
    //   278: aload #22
    //   280: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   283: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL_BIG : Lnet/minecraftforge/registries/RegistryObject;
    //   286: invokevirtual get : ()Ljava/lang/Object;
    //   289: if_acmpne -> 296
    //   292: iconst_1
    //   293: goto -> 297
    //   296: iconst_0
    //   297: istore #24
    //   299: aload #7
    //   301: instanceof net/minecraft/world/entity/Mob
    //   304: ifeq -> 322
    //   307: aload #7
    //   309: checkcast net/minecraft/world/entity/Mob
    //   312: astore #26
    //   314: aload #26
    //   316: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   319: goto -> 323
    //   322: aconst_null
    //   323: astore #25
    //   325: aload #25
    //   327: instanceof net/minecraft/world/entity/LivingEntity
    //   330: ifeq -> 1835
    //   333: aload #7
    //   335: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   338: ldc 'cnt_target'
    //   340: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   343: ldc2_w 6.0
    //   346: dcmpl
    //   347: ifle -> 1835
    //   350: aload #7
    //   352: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   355: ldc 'cnt_x'
    //   357: aload #7
    //   359: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   362: ldc 'cnt_x'
    //   364: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   367: dconst_1
    //   368: dadd
    //   369: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   372: aload #7
    //   374: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   377: ldc 'cnt_x4'
    //   379: aload #7
    //   381: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   384: ldc 'cnt_x4'
    //   386: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   389: dconst_1
    //   390: dadd
    //   391: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   394: aload #7
    //   396: instanceof net/minecraft/world/entity/LivingEntity
    //   399: ifeq -> 552
    //   402: aload #7
    //   404: checkcast net/minecraft/world/entity/LivingEntity
    //   407: astore #26
    //   409: aload #26
    //   411: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   414: invokevirtual get : ()Ljava/lang/Object;
    //   417: checkcast net/minecraft/world/effect/MobEffect
    //   420: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   423: ifeq -> 552
    //   426: aload #7
    //   428: instanceof net/minecraft/world/entity/LivingEntity
    //   431: ifeq -> 478
    //   434: aload #7
    //   436: checkcast net/minecraft/world/entity/LivingEntity
    //   439: astore #27
    //   441: aload #27
    //   443: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   446: invokevirtual get : ()Ljava/lang/Object;
    //   449: checkcast net/minecraft/world/effect/MobEffect
    //   452: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   455: ifeq -> 478
    //   458: aload #27
    //   460: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   463: invokevirtual get : ()Ljava/lang/Object;
    //   466: checkcast net/minecraft/world/effect/MobEffect
    //   469: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   472: invokevirtual m_19564_ : ()I
    //   475: goto -> 479
    //   478: iconst_0
    //   479: ifle -> 552
    //   482: aload #7
    //   484: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   487: ldc 'cnt_x3'
    //   489: aload #7
    //   491: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   494: ldc 'cnt_x3'
    //   496: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   499: dconst_1
    //   500: dadd
    //   501: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   504: aload #7
    //   506: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   509: ldc 'cnt_x3'
    //   511: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   514: ldc2_w 200.0
    //   517: dcmpl
    //   518: ifle -> 1490
    //   521: aload #7
    //   523: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   526: ldc 'skill'
    //   528: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   531: dconst_0
    //   532: dcmpl
    //   533: ifne -> 1490
    //   536: ldc2_w 2719.0
    //   539: dstore #8
    //   541: dconst_1
    //   542: dstore #20
    //   544: ldc2_w 20.0
    //   547: dstore #14
    //   549: goto -> 1490
    //   552: aload #7
    //   554: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   557: ldc 'cnt_x'
    //   559: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   562: ldc2_w 10.0
    //   565: dcmpl
    //   566: ifle -> 1490
    //   569: aload #7
    //   571: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   574: ldc 'skill'
    //   576: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   579: dconst_0
    //   580: dcmpl
    //   581: ifne -> 1490
    //   584: aload #7
    //   586: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   589: ldc 'cnt_x'
    //   591: dconst_0
    //   592: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   595: aload #7
    //   597: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   600: ldc 'cnt_x2'
    //   602: dconst_0
    //   603: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   606: aload #7
    //   608: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   611: ldc 'cnt_x3'
    //   613: aload #25
    //   615: instanceof net/minecraft/world/entity/player/Player
    //   618: ifeq -> 627
    //   621: sipush #-400
    //   624: goto -> 628
    //   627: iconst_0
    //   628: i2d
    //   629: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   632: aload #7
    //   634: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   637: dstore #18
    //   639: aload #22
    //   641: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   644: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.EXECUTIONERS_SWORD : Lnet/minecraftforge/registries/RegistryObject;
    //   647: invokevirtual get : ()Ljava/lang/Object;
    //   650: if_acmpeq -> 952
    //   653: aload #25
    //   655: instanceof net/minecraft/world/entity/LivingEntity
    //   658: ifeq -> 685
    //   661: aload #25
    //   663: checkcast net/minecraft/world/entity/LivingEntity
    //   666: astore #28
    //   668: aload #28
    //   670: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   673: invokevirtual get : ()Ljava/lang/Object;
    //   676: checkcast net/minecraft/world/effect/MobEffect
    //   679: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   682: ifne -> 952
    //   685: aload #7
    //   687: instanceof net/minecraft/world/entity/LivingEntity
    //   690: ifeq -> 725
    //   693: aload #7
    //   695: checkcast net/minecraft/world/entity/LivingEntity
    //   698: astore #29
    //   700: aload #29
    //   702: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   705: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   708: ifeq -> 725
    //   711: aload #29
    //   713: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   716: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   719: invokevirtual m_19564_ : ()I
    //   722: goto -> 726
    //   725: iconst_0
    //   726: i2d
    //   727: ldc2_w 0.8
    //   730: dmul
    //   731: aload #25
    //   733: instanceof net/minecraft/world/entity/LivingEntity
    //   736: ifeq -> 771
    //   739: aload #25
    //   741: checkcast net/minecraft/world/entity/LivingEntity
    //   744: astore #30
    //   746: aload #30
    //   748: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   751: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   754: ifeq -> 771
    //   757: aload #30
    //   759: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   762: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   765: invokevirtual m_19564_ : ()I
    //   768: goto -> 772
    //   771: iconst_0
    //   772: i2d
    //   773: dcmpg
    //   774: ifgt -> 952
    //   777: aload #7
    //   779: instanceof net/minecraft/world/entity/LivingEntity
    //   782: ifeq -> 800
    //   785: aload #7
    //   787: checkcast net/minecraft/world/entity/LivingEntity
    //   790: astore #31
    //   792: aload #31
    //   794: invokevirtual m_21223_ : ()F
    //   797: goto -> 802
    //   800: ldc -1.0
    //   802: f2d
    //   803: aload #7
    //   805: instanceof net/minecraft/world/entity/LivingEntity
    //   808: ifeq -> 826
    //   811: aload #7
    //   813: checkcast net/minecraft/world/entity/LivingEntity
    //   816: astore #32
    //   818: aload #32
    //   820: invokevirtual m_21233_ : ()F
    //   823: goto -> 828
    //   826: ldc -1.0
    //   828: f2d
    //   829: ldc2_w 0.7
    //   832: dmul
    //   833: dcmpg
    //   834: ifle -> 941
    //   837: aload #7
    //   839: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   842: ldc 'cnt_target'
    //   844: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   847: ldc2_w 900.0
    //   850: dcmpl
    //   851: ifgt -> 941
    //   854: aload #7
    //   856: instanceof net/minecraft/world/entity/LivingEntity
    //   859: ifeq -> 894
    //   862: aload #7
    //   864: checkcast net/minecraft/world/entity/LivingEntity
    //   867: astore #33
    //   869: aload #33
    //   871: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   874: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   877: ifeq -> 894
    //   880: aload #33
    //   882: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   885: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   888: invokevirtual m_19564_ : ()I
    //   891: goto -> 895
    //   894: iconst_0
    //   895: iconst_2
    //   896: imul
    //   897: aload #25
    //   899: instanceof net/minecraft/world/entity/LivingEntity
    //   902: ifeq -> 937
    //   905: aload #25
    //   907: checkcast net/minecraft/world/entity/LivingEntity
    //   910: astore #34
    //   912: aload #34
    //   914: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   917: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   920: ifeq -> 937
    //   923: aload #34
    //   925: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   928: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   931: invokevirtual m_19564_ : ()I
    //   934: goto -> 938
    //   937: iconst_0
    //   938: if_icmpgt -> 952
    //   941: aload #7
    //   943: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   946: ldc 'flag_domain'
    //   948: iconst_1
    //   949: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   952: aload_0
    //   953: dload_1
    //   954: dload_3
    //   955: dload #5
    //   957: aload #7
    //   959: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   962: istore #23
    //   964: aload #7
    //   966: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   969: iload #23
    //   971: ifeq -> 987
    //   974: ldc2_w 2720.0
    //   977: dstore #8
    //   979: dconst_0
    //   980: dstore #20
    //   982: ldc2_w 20.0
    //   985: dstore #14
    //   987: dload #8
    //   989: dconst_0
    //   990: dcmpl
    //   991: ifne -> 1147
    //   994: aload #22
    //   996: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   999: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.EXECUTIONERS_SWORD : Lnet/minecraftforge/registries/RegistryObject;
    //   1002: invokevirtual get : ()Ljava/lang/Object;
    //   1005: if_acmpeq -> 1147
    //   1008: aload #7
    //   1010: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   1013: ifne -> 1147
    //   1016: dload #18
    //   1018: ldc2_w 6.0
    //   1021: dcmpl
    //   1022: ifle -> 1057
    //   1025: dload #18
    //   1027: ldc2_w 24.0
    //   1030: dcmpg
    //   1031: ifge -> 1057
    //   1034: invokestatic random : ()D
    //   1037: ldc2_w 0.5
    //   1040: dcmpg
    //   1041: ifge -> 1057
    //   1044: ldc2_w 2707.0
    //   1047: dstore #8
    //   1049: dconst_1
    //   1050: dstore #20
    //   1052: ldc2_w 25.0
    //   1055: dstore #14
    //   1057: dload #18
    //   1059: ldc2_w 24.0
    //   1062: dcmpg
    //   1063: ifge -> 1089
    //   1066: invokestatic random : ()D
    //   1069: ldc2_w 0.5
    //   1072: dcmpg
    //   1073: ifge -> 1089
    //   1076: ldc2_w 2708.0
    //   1079: dstore #8
    //   1081: dconst_1
    //   1082: dstore #20
    //   1084: ldc2_w 50.0
    //   1087: dstore #14
    //   1089: dload #18
    //   1091: ldc2_w 16.0
    //   1094: dcmpg
    //   1095: ifge -> 1147
    //   1098: invokestatic random : ()D
    //   1101: ldc2_w 0.25
    //   1104: dcmpg
    //   1105: ifge -> 1147
    //   1108: invokestatic random : ()D
    //   1111: ldc2_w 0.5
    //   1114: dcmpg
    //   1115: ifge -> 1134
    //   1118: ldc2_w 2710.0
    //   1121: dstore #8
    //   1123: dconst_1
    //   1124: dstore #20
    //   1126: ldc2_w 50.0
    //   1129: dstore #14
    //   1131: goto -> 1147
    //   1134: ldc2_w 2711.0
    //   1137: dstore #8
    //   1139: dconst_1
    //   1140: dstore #20
    //   1142: ldc2_w 100.0
    //   1145: dstore #14
    //   1147: dload #8
    //   1149: dconst_0
    //   1150: dcmpl
    //   1151: ifne -> 1490
    //   1154: aload #7
    //   1156: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1159: ldc 'skill'
    //   1161: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1164: dstore #16
    //   1166: aload #7
    //   1168: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1171: ldc 'skill'
    //   1173: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1176: dconst_0
    //   1177: dcmpl
    //   1178: ifne -> 1242
    //   1181: aload #7
    //   1183: instanceof net/minecraft/world/entity/LivingEntity
    //   1186: ifeq -> 1213
    //   1189: aload #7
    //   1191: checkcast net/minecraft/world/entity/LivingEntity
    //   1194: astore #28
    //   1196: aload #28
    //   1198: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1201: invokevirtual get : ()Ljava/lang/Object;
    //   1204: checkcast net/minecraft/world/effect/MobEffect
    //   1207: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1210: ifne -> 1242
    //   1213: aload #22
    //   1215: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1218: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.EXECUTIONERS_SWORD : Lnet/minecraftforge/registries/RegistryObject;
    //   1221: invokevirtual get : ()Ljava/lang/Object;
    //   1224: if_acmpeq -> 1242
    //   1227: iload #24
    //   1229: ifne -> 1242
    //   1232: aload_0
    //   1233: dload_1
    //   1234: dload_3
    //   1235: dload #5
    //   1237: aload #7
    //   1239: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1242: aload_0
    //   1243: aload #7
    //   1245: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1248: aload #7
    //   1250: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1253: ldc 'skill'
    //   1255: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1258: ldc2_w 4203.0
    //   1261: dcmpl
    //   1262: ifne -> 1281
    //   1265: aload #7
    //   1267: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1270: ldc 'skill'
    //   1272: ldc2_w 2706.0
    //   1275: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1278: goto -> 1490
    //   1281: iload #24
    //   1283: ifeq -> 1487
    //   1286: aload #22
    //   1288: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1291: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.EXECUTIONERS_SWORD : Lnet/minecraftforge/registries/RegistryObject;
    //   1294: invokevirtual get : ()Ljava/lang/Object;
    //   1297: if_acmpeq -> 1487
    //   1300: aload #7
    //   1302: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1305: ldc 'skill'
    //   1307: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1310: dload #16
    //   1312: dcmpl
    //   1313: ifeq -> 1487
    //   1316: invokestatic random : ()D
    //   1319: ldc2_w 6.0
    //   1322: dmul
    //   1323: invokestatic ceil : (D)D
    //   1326: dstore #8
    //   1328: iconst_0
    //   1329: istore #28
    //   1331: iload #28
    //   1333: iconst_5
    //   1334: if_icmpge -> 1487
    //   1337: aload #7
    //   1339: instanceof net/minecraft/world/entity/LivingEntity
    //   1342: ifeq -> 1360
    //   1345: aload #7
    //   1347: checkcast net/minecraft/world/entity/LivingEntity
    //   1350: astore #29
    //   1352: aload #29
    //   1354: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1357: goto -> 1363
    //   1360: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1363: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1366: astore #22
    //   1368: dload #8
    //   1370: dconst_1
    //   1371: dcmpl
    //   1372: ifeq -> 1393
    //   1375: dload #8
    //   1377: ldc2_w 2.0
    //   1380: dcmpl
    //   1381: ifeq -> 1393
    //   1384: dload #8
    //   1386: ldc2_w 3.0
    //   1389: dcmpl
    //   1390: ifne -> 1410
    //   1393: aload #22
    //   1395: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1398: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL : Lnet/minecraftforge/registries/RegistryObject;
    //   1401: invokevirtual get : ()Ljava/lang/Object;
    //   1404: if_acmpne -> 1471
    //   1407: goto -> 1487
    //   1410: dload #8
    //   1412: ldc2_w 4.0
    //   1415: dcmpl
    //   1416: ifeq -> 1428
    //   1419: dload #8
    //   1421: ldc2_w 5.0
    //   1424: dcmpl
    //   1425: ifne -> 1445
    //   1428: aload #22
    //   1430: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1433: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL_LONG : Lnet/minecraftforge/registries/RegistryObject;
    //   1436: invokevirtual get : ()Ljava/lang/Object;
    //   1439: if_acmpne -> 1471
    //   1442: goto -> 1487
    //   1445: dload #8
    //   1447: ldc2_w 6.0
    //   1450: dcmpl
    //   1451: ifne -> 1471
    //   1454: aload #22
    //   1456: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1459: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL_BIG : Lnet/minecraftforge/registries/RegistryObject;
    //   1462: invokevirtual get : ()Ljava/lang/Object;
    //   1465: if_acmpne -> 1471
    //   1468: goto -> 1487
    //   1471: aload_0
    //   1472: dload_1
    //   1473: dload_3
    //   1474: dload #5
    //   1476: aload #7
    //   1478: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1481: iinc #28, 1
    //   1484: goto -> 1331
    //   1487: dconst_0
    //   1488: dstore #8
    //   1490: dload #8
    //   1492: dconst_0
    //   1493: dcmpl
    //   1494: ifle -> 1996
    //   1497: aload #7
    //   1499: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1502: ldc 'skill'
    //   1504: dload #8
    //   1506: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1509: dload #20
    //   1511: dconst_0
    //   1512: dcmpl
    //   1513: ifle -> 1573
    //   1516: aload #7
    //   1518: instanceof net/minecraft/world/entity/LivingEntity
    //   1521: ifeq -> 1570
    //   1524: aload #7
    //   1526: checkcast net/minecraft/world/entity/LivingEntity
    //   1529: astore #26
    //   1531: aload #26
    //   1533: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1536: invokevirtual m_5776_ : ()Z
    //   1539: ifne -> 1570
    //   1542: aload #26
    //   1544: new net/minecraft/world/effect/MobEffectInstance
    //   1547: dup
    //   1548: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1551: invokevirtual get : ()Ljava/lang/Object;
    //   1554: checkcast net/minecraft/world/effect/MobEffect
    //   1557: dload #14
    //   1559: d2i
    //   1560: iconst_0
    //   1561: iconst_0
    //   1562: iconst_0
    //   1563: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1566: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1569: pop
    //   1570: goto -> 1627
    //   1573: aload #7
    //   1575: instanceof net/minecraft/world/entity/LivingEntity
    //   1578: ifeq -> 1627
    //   1581: aload #7
    //   1583: checkcast net/minecraft/world/entity/LivingEntity
    //   1586: astore #26
    //   1588: aload #26
    //   1590: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1593: invokevirtual m_5776_ : ()Z
    //   1596: ifne -> 1627
    //   1599: aload #26
    //   1601: new net/minecraft/world/effect/MobEffectInstance
    //   1604: dup
    //   1605: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1608: invokevirtual get : ()Ljava/lang/Object;
    //   1611: checkcast net/minecraft/world/effect/MobEffect
    //   1614: dload #14
    //   1616: d2i
    //   1617: iconst_0
    //   1618: iconst_0
    //   1619: iconst_0
    //   1620: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1623: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1626: pop
    //   1627: aload #7
    //   1629: instanceof net/minecraft/world/entity/LivingEntity
    //   1632: ifeq -> 1680
    //   1635: aload #7
    //   1637: checkcast net/minecraft/world/entity/LivingEntity
    //   1640: astore #26
    //   1642: aload #26
    //   1644: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1647: invokevirtual m_5776_ : ()Z
    //   1650: ifne -> 1680
    //   1653: aload #26
    //   1655: new net/minecraft/world/effect/MobEffectInstance
    //   1658: dup
    //   1659: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1662: invokevirtual get : ()Ljava/lang/Object;
    //   1665: checkcast net/minecraft/world/effect/MobEffect
    //   1668: ldc 2147483647
    //   1670: iconst_0
    //   1671: iconst_0
    //   1672: iconst_0
    //   1673: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1676: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1679: pop
    //   1680: dload #8
    //   1682: ldc2_w 2720.0
    //   1685: dcmpl
    //   1686: ifne -> 1996
    //   1689: aload #7
    //   1691: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1694: ldc 'cnt_x3'
    //   1696: aload #25
    //   1698: instanceof net/minecraft/world/entity/player/Player
    //   1701: ifeq -> 1710
    //   1704: sipush #-400
    //   1707: goto -> 1711
    //   1710: iconst_0
    //   1711: i2d
    //   1712: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1715: aload #7
    //   1717: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1720: ldc 'flag_domain'
    //   1722: iconst_0
    //   1723: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1726: aload #7
    //   1728: instanceof net/minecraft/world/entity/LivingEntity
    //   1731: ifeq -> 1779
    //   1734: aload #7
    //   1736: checkcast net/minecraft/world/entity/LivingEntity
    //   1739: astore #26
    //   1741: aload #26
    //   1743: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1746: invokevirtual m_5776_ : ()Z
    //   1749: ifne -> 1779
    //   1752: aload #26
    //   1754: new net/minecraft/world/effect/MobEffectInstance
    //   1757: dup
    //   1758: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1761: invokevirtual get : ()Ljava/lang/Object;
    //   1764: checkcast net/minecraft/world/effect/MobEffect
    //   1767: bipush #80
    //   1769: iconst_1
    //   1770: iconst_0
    //   1771: iconst_0
    //   1772: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1775: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1778: pop
    //   1779: aload #7
    //   1781: instanceof net/minecraft/world/entity/LivingEntity
    //   1784: ifeq -> 1832
    //   1787: aload #7
    //   1789: checkcast net/minecraft/world/entity/LivingEntity
    //   1792: astore #26
    //   1794: aload #26
    //   1796: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1799: invokevirtual m_5776_ : ()Z
    //   1802: ifne -> 1832
    //   1805: aload #26
    //   1807: new net/minecraft/world/effect/MobEffectInstance
    //   1810: dup
    //   1811: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1814: invokevirtual get : ()Ljava/lang/Object;
    //   1817: checkcast net/minecraft/world/effect/MobEffect
    //   1820: bipush #80
    //   1822: iconst_1
    //   1823: iconst_0
    //   1824: iconst_0
    //   1825: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1828: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1831: pop
    //   1832: goto -> 1996
    //   1835: aload #7
    //   1837: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1840: ldc 'cnt_x'
    //   1842: dconst_0
    //   1843: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1846: aload #7
    //   1848: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1851: ldc 'cnt_x2'
    //   1853: aload #7
    //   1855: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1858: ldc 'cnt_x2'
    //   1860: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1863: dconst_1
    //   1864: dadd
    //   1865: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1868: aload #7
    //   1870: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1873: ldc 'cnt_x2'
    //   1875: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1878: ldc2_w 200.0
    //   1881: drem
    //   1882: ldc2_w 60.0
    //   1885: dcmpl
    //   1886: ifne -> 1996
    //   1889: aload #7
    //   1891: astore #26
    //   1893: aload #26
    //   1895: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1898: invokevirtual m_5776_ : ()Z
    //   1901: ifne -> 1996
    //   1904: aload #26
    //   1906: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1909: ifnull -> 1996
    //   1912: aload #26
    //   1914: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1917: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1920: new net/minecraft/commands/CommandSourceStack
    //   1923: dup
    //   1924: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1927: aload #26
    //   1929: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1932: aload #26
    //   1934: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1937: aload #26
    //   1939: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1942: instanceof net/minecraft/server/level/ServerLevel
    //   1945: ifeq -> 1959
    //   1948: aload #26
    //   1950: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1953: checkcast net/minecraft/server/level/ServerLevel
    //   1956: goto -> 1960
    //   1959: aconst_null
    //   1960: iconst_4
    //   1961: aload #26
    //   1963: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1966: invokeinterface getString : ()Ljava/lang/String;
    //   1971: aload #26
    //   1973: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1976: aload #26
    //   1978: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1981: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1984: aload #26
    //   1986: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1989: ldc_w 'item replace entity @s weapon.mainhand with air'
    //   1992: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1995: pop
    //   1996: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #20	-> 0
    //   #21	-> 5
    //   #22	-> 6
    //   #23	-> 9
    //   #24	-> 12
    //   #25	-> 15
    //   #26	-> 18
    //   #27	-> 21
    //   #28	-> 24
    //   #29	-> 27
    //   #30	-> 32
    //   #31	-> 35
    //   #32	-> 38
    //   #33	-> 41
    //   #34	-> 49
    //   #35	-> 59
    //   #36	-> 64
    //   #37	-> 69
    //   #38	-> 95
    //   #39	-> 121
    //   #41	-> 144
    //   #42	-> 170
    //   #43	-> 196
    //   #45	-> 219
    //   #46	-> 250
    //   #47	-> 299
    //   #48	-> 325
    //   #49	-> 350
    //   #50	-> 372
    //   #51	-> 394
    //   #52	-> 426
    //   #53	-> 482
    //   #54	-> 504
    //   #55	-> 521
    //   #56	-> 536
    //   #57	-> 541
    //   #58	-> 544
    //   #62	-> 552
    //   #63	-> 584
    //   #64	-> 595
    //   #65	-> 606
    //   #66	-> 632
    //   #67	-> 639
    //   #68	-> 653
    //   #69	-> 685
    //   #70	-> 731
    //   #71	-> 777
    //   #72	-> 854
    //   #73	-> 897
    //   #74	-> 941
    //   #79	-> 952
    //   #80	-> 964
    //   #81	-> 969
    //   #82	-> 974
    //   #83	-> 979
    //   #84	-> 982
    //   #86	-> 987
    //   #87	-> 994
    //   #88	-> 1008
    //   #89	-> 1016
    //   #90	-> 1034
    //   #91	-> 1044
    //   #92	-> 1049
    //   #93	-> 1052
    //   #96	-> 1057
    //   #97	-> 1066
    //   #98	-> 1076
    //   #99	-> 1081
    //   #100	-> 1084
    //   #103	-> 1089
    //   #104	-> 1098
    //   #105	-> 1108
    //   #106	-> 1118
    //   #107	-> 1123
    //   #108	-> 1126
    //   #110	-> 1134
    //   #111	-> 1139
    //   #112	-> 1142
    //   #119	-> 1147
    //   #120	-> 1154
    //   #121	-> 1166
    //   #122	-> 1181
    //   #123	-> 1227
    //   #124	-> 1232
    //   #128	-> 1242
    //   #129	-> 1248
    //   #130	-> 1265
    //   #132	-> 1281
    //   #133	-> 1286
    //   #134	-> 1300
    //   #135	-> 1316
    //   #136	-> 1328
    //   #137	-> 1337
    //   #138	-> 1368
    //   #139	-> 1393
    //   #140	-> 1407
    //   #142	-> 1410
    //   #143	-> 1428
    //   #144	-> 1442
    //   #146	-> 1445
    //   #147	-> 1454
    //   #148	-> 1468
    //   #151	-> 1471
    //   #136	-> 1481
    //   #156	-> 1487
    //   #161	-> 1490
    //   #162	-> 1497
    //   #163	-> 1509
    //   #164	-> 1516
    //   #165	-> 1542
    //   #167	-> 1573
    //   #168	-> 1599
    //   #170	-> 1627
    //   #171	-> 1653
    //   #172	-> 1680
    //   #173	-> 1689
    //   #174	-> 1715
    //   #175	-> 1726
    //   #176	-> 1752
    //   #177	-> 1779
    //   #178	-> 1805
    //   #182	-> 1835
    //   #183	-> 1846
    //   #184	-> 1868
    //   #186	-> 1889
    //   #187	-> 1893
    //   #188	-> 1912
    //   #189	-> 1963
    //   #188	-> 1992
    //   #195	-> 1996
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   84	11	26	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   110	34	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   159	11	26	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   185	34	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   234	8	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   314	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   441	37	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   409	143	26	_livEnt16	Lnet/minecraft/world/entity/LivingEntity;
    //   668	17	28	_livEnt29	Lnet/minecraft/world/entity/LivingEntity;
    //   700	25	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   746	25	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   792	8	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   818	8	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   869	25	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   912	25	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1196	17	28	_livEnt41	Lnet/minecraft/world/entity/LivingEntity;
    //   1352	8	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1331	156	28	index0	I
    //   1531	39	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1588	39	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1642	38	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1741	38	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1794	38	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1893	103	26	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	1997	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1997	1	x	D
    //   0	1997	3	y	D
    //   0	1997	5	z	D
    //   0	1997	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1988	8	rnd	D
    //   12	1985	10	lv_st	D
    //   15	1982	12	lv_df	D
    //   18	1979	14	tick	D
    //   21	1976	16	old_skill	D
    //   24	1973	18	distance	D
    //   27	1970	20	level	D
    //   32	1965	22	item_mainHand	Lnet/minecraft/world/item/ItemStack;
    //   35	1962	23	domain	Z
    //   38	1959	24	have_gavel	Z
    //   41	1956	25	target_entity	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIHigurumaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */