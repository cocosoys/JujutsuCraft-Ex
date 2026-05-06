package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIMahitoProcedure {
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
    //   18: iconst_0
    //   19: istore #16
    //   21: iconst_0
    //   22: istore #17
    //   24: iconst_0
    //   25: istore #18
    //   27: iconst_0
    //   28: istore #19
    //   30: iconst_0
    //   31: istore #20
    //   33: aconst_null
    //   34: astore #21
    //   36: aload #7
    //   38: invokevirtual m_6084_ : ()Z
    //   41: ifeq -> 2406
    //   44: aload #7
    //   46: instanceof net/minecraft/world/entity/LivingEntity
    //   49: ifeq -> 80
    //   52: aload #7
    //   54: checkcast net/minecraft/world/entity/LivingEntity
    //   57: astore #22
    //   59: aload #22
    //   61: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   64: invokevirtual get : ()Ljava/lang/Object;
    //   67: checkcast net/minecraft/world/effect/MobEffect
    //   70: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   73: ifeq -> 80
    //   76: iconst_1
    //   77: goto -> 81
    //   80: iconst_0
    //   81: istore #19
    //   83: aload_0
    //   84: dload_1
    //   85: dload_3
    //   86: dload #5
    //   88: aload #7
    //   90: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   93: aload #7
    //   95: instanceof net/minecraft/world/entity/LivingEntity
    //   98: ifeq -> 119
    //   101: aload #7
    //   103: checkcast net/minecraft/world/entity/LivingEntity
    //   106: astore #22
    //   108: aload #22
    //   110: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   113: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   116: ifne -> 167
    //   119: aload #7
    //   121: instanceof net/minecraft/world/entity/LivingEntity
    //   124: ifeq -> 167
    //   127: aload #7
    //   129: checkcast net/minecraft/world/entity/LivingEntity
    //   132: astore #23
    //   134: aload #23
    //   136: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   139: invokevirtual m_5776_ : ()Z
    //   142: ifne -> 167
    //   145: aload #23
    //   147: new net/minecraft/world/effect/MobEffectInstance
    //   150: dup
    //   151: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   154: ldc 2147483647
    //   156: bipush #16
    //   158: iconst_0
    //   159: iconst_0
    //   160: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   163: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   166: pop
    //   167: aload #7
    //   169: instanceof net/minecraft/world/entity/LivingEntity
    //   172: ifeq -> 193
    //   175: aload #7
    //   177: checkcast net/minecraft/world/entity/LivingEntity
    //   180: astore #22
    //   182: aload #22
    //   184: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   187: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   190: ifne -> 240
    //   193: aload #7
    //   195: instanceof net/minecraft/world/entity/LivingEntity
    //   198: ifeq -> 240
    //   201: aload #7
    //   203: checkcast net/minecraft/world/entity/LivingEntity
    //   206: astore #23
    //   208: aload #23
    //   210: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   213: invokevirtual m_5776_ : ()Z
    //   216: ifne -> 240
    //   219: aload #23
    //   221: new net/minecraft/world/effect/MobEffectInstance
    //   224: dup
    //   225: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   228: ldc 2147483647
    //   230: iconst_3
    //   231: iconst_0
    //   232: iconst_0
    //   233: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   236: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   239: pop
    //   240: aload #7
    //   242: instanceof net/minecraft/world/entity/Mob
    //   245: ifeq -> 263
    //   248: aload #7
    //   250: checkcast net/minecraft/world/entity/Mob
    //   253: astore #22
    //   255: aload #22
    //   257: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   260: goto -> 264
    //   263: aconst_null
    //   264: instanceof net/minecraft/world/entity/LivingEntity
    //   267: ifeq -> 2395
    //   270: aload #7
    //   272: instanceof net/minecraft/world/entity/Mob
    //   275: ifeq -> 293
    //   278: aload #7
    //   280: checkcast net/minecraft/world/entity/Mob
    //   283: astore #23
    //   285: aload #23
    //   287: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   290: goto -> 294
    //   293: aconst_null
    //   294: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   297: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   300: new net/minecraft/resources/ResourceLocation
    //   303: dup
    //   304: ldc 'forge:humans'
    //   306: invokespecial <init> : (Ljava/lang/String;)V
    //   309: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   312: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   315: ifeq -> 445
    //   318: aload #7
    //   320: instanceof net/minecraft/world/entity/LivingEntity
    //   323: ifeq -> 380
    //   326: aload #7
    //   328: checkcast net/minecraft/world/entity/LivingEntity
    //   331: astore #24
    //   333: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   336: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   339: astore #25
    //   341: aload #25
    //   343: iconst_1
    //   344: invokevirtual m_41764_ : (I)V
    //   347: aload #24
    //   349: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   352: aload #25
    //   354: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   357: aload #24
    //   359: instanceof net/minecraft/world/entity/player/Player
    //   362: ifeq -> 380
    //   365: aload #24
    //   367: checkcast net/minecraft/world/entity/player/Player
    //   370: astore #26
    //   372: aload #26
    //   374: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   377: invokevirtual m_6596_ : ()V
    //   380: aload #7
    //   382: instanceof net/minecraft/world/entity/LivingEntity
    //   385: ifeq -> 442
    //   388: aload #7
    //   390: checkcast net/minecraft/world/entity/LivingEntity
    //   393: astore #24
    //   395: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   398: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   401: astore #25
    //   403: aload #25
    //   405: iconst_1
    //   406: invokevirtual m_41764_ : (I)V
    //   409: aload #24
    //   411: getstatic net/minecraft/world/InteractionHand.OFF_HAND : Lnet/minecraft/world/InteractionHand;
    //   414: aload #25
    //   416: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   419: aload #24
    //   421: instanceof net/minecraft/world/entity/player/Player
    //   424: ifeq -> 442
    //   427: aload #24
    //   429: checkcast net/minecraft/world/entity/player/Player
    //   432: astore #26
    //   434: aload #26
    //   436: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   439: invokevirtual m_6596_ : ()V
    //   442: goto -> 2406
    //   445: aload #7
    //   447: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   450: ldc 'cnt_x'
    //   452: aload #7
    //   454: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   457: ldc 'cnt_x'
    //   459: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   462: dconst_1
    //   463: dadd
    //   464: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   467: aload #7
    //   469: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   472: ldc 'cnt_x'
    //   474: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   477: ldc2_w 10.0
    //   480: dcmpl
    //   481: ifle -> 2406
    //   484: aload #7
    //   486: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   489: ldc 'skill'
    //   491: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   494: dconst_0
    //   495: dcmpl
    //   496: ifne -> 2406
    //   499: aload_0
    //   500: dload_1
    //   501: dload_3
    //   502: dload #5
    //   504: aload #7
    //   506: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   509: istore #17
    //   511: aload #7
    //   513: instanceof net/minecraft/world/entity/Mob
    //   516: ifeq -> 534
    //   519: aload #7
    //   521: checkcast net/minecraft/world/entity/Mob
    //   524: astore #24
    //   526: aload #24
    //   528: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   531: goto -> 535
    //   534: aconst_null
    //   535: astore #21
    //   537: aload #21
    //   539: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/item/ItemStack;
    //   542: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   545: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SUKUNA_FINGER : Lnet/minecraftforge/registries/RegistryObject;
    //   548: invokevirtual get : ()Ljava/lang/Object;
    //   551: if_acmpeq -> 586
    //   554: aload #21
    //   556: instanceof net/minecraft/world/entity/LivingEntity
    //   559: ifeq -> 590
    //   562: aload #21
    //   564: checkcast net/minecraft/world/entity/LivingEntity
    //   567: astore #24
    //   569: aload #24
    //   571: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   574: invokevirtual get : ()Ljava/lang/Object;
    //   577: checkcast net/minecraft/world/effect/MobEffect
    //   580: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   583: ifeq -> 590
    //   586: iconst_1
    //   587: goto -> 591
    //   590: iconst_0
    //   591: istore #20
    //   593: aload #7
    //   595: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   598: ldc 'cnt_x'
    //   600: dconst_0
    //   601: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   604: aload #7
    //   606: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   609: aload #7
    //   611: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   614: dstore #14
    //   616: invokestatic random : ()D
    //   619: ldc2_w 0.7
    //   622: dcmpl
    //   623: ifle -> 639
    //   626: aload #7
    //   628: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   631: ifeq -> 639
    //   634: iload #19
    //   636: ifeq -> 644
    //   639: iload #17
    //   641: ifeq -> 1650
    //   644: iload #17
    //   646: ifeq -> 662
    //   649: ldc2_w 20.0
    //   652: dstore #8
    //   654: ldc2_w 5.0
    //   657: dstore #10
    //   659: goto -> 1192
    //   662: aload #7
    //   664: instanceof net/minecraft/world/entity/LivingEntity
    //   667: ifeq -> 726
    //   670: aload #7
    //   672: checkcast net/minecraft/world/entity/LivingEntity
    //   675: astore #24
    //   677: aload #24
    //   679: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   682: invokevirtual get : ()Ljava/lang/Object;
    //   685: checkcast net/minecraft/world/effect/MobEffect
    //   688: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   691: ifeq -> 726
    //   694: aload #7
    //   696: instanceof net/minecraft/world/entity/LivingEntity
    //   699: ifeq -> 786
    //   702: aload #7
    //   704: checkcast net/minecraft/world/entity/LivingEntity
    //   707: astore #25
    //   709: aload #25
    //   711: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   714: invokevirtual get : ()Ljava/lang/Object;
    //   717: checkcast net/minecraft/world/effect/MobEffect
    //   720: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   723: ifeq -> 786
    //   726: aload #7
    //   728: instanceof net/minecraft/world/entity/LivingEntity
    //   731: ifeq -> 749
    //   734: aload #7
    //   736: checkcast net/minecraft/world/entity/LivingEntity
    //   739: astore #26
    //   741: aload #26
    //   743: invokevirtual m_21223_ : ()F
    //   746: goto -> 751
    //   749: ldc -1.0
    //   751: f2d
    //   752: aload #7
    //   754: instanceof net/minecraft/world/entity/LivingEntity
    //   757: ifeq -> 775
    //   760: aload #7
    //   762: checkcast net/minecraft/world/entity/LivingEntity
    //   765: astore #27
    //   767: aload #27
    //   769: invokevirtual m_21233_ : ()F
    //   772: goto -> 777
    //   775: ldc -1.0
    //   777: f2d
    //   778: ldc2_w 0.5
    //   781: dmul
    //   782: dcmpg
    //   783: ifge -> 799
    //   786: ldc2_w 15.0
    //   789: dstore #8
    //   791: ldc2_w 250.0
    //   794: dstore #10
    //   796: goto -> 1192
    //   799: iconst_0
    //   800: istore #28
    //   802: iload #28
    //   804: sipush #256
    //   807: if_icmpge -> 1192
    //   810: ldc2_w 3.0
    //   813: invokestatic random : ()D
    //   816: ldc2_w 17.0
    //   819: dmul
    //   820: invokestatic round : (D)J
    //   823: l2d
    //   824: invokestatic ceil : (D)D
    //   827: dadd
    //   828: dstore #8
    //   830: dload #8
    //   832: ldc2_w 4.0
    //   835: dcmpl
    //   836: ifne -> 857
    //   839: ldc2_w 50.0
    //   842: dstore #10
    //   844: invokestatic random : ()D
    //   847: ldc2_w 0.5
    //   850: dcmpl
    //   851: ifle -> 1192
    //   854: goto -> 1186
    //   857: dload #8
    //   859: ldc2_w 5.0
    //   862: dcmpl
    //   863: ifne -> 891
    //   866: ldc2_w 50.0
    //   869: dstore #10
    //   871: iload #20
    //   873: ifeq -> 879
    //   876: goto -> 1186
    //   879: dload #14
    //   881: ldc2_w 6.0
    //   884: dcmpl
    //   885: ifle -> 1192
    //   888: goto -> 1186
    //   891: dload #8
    //   893: ldc2_w 6.0
    //   896: dcmpl
    //   897: ifne -> 917
    //   900: ldc2_w 50.0
    //   903: dstore #10
    //   905: dload #14
    //   907: ldc2_w 12.0
    //   910: dcmpl
    //   911: ifle -> 1192
    //   914: goto -> 1186
    //   917: dload #8
    //   919: ldc2_w 7.0
    //   922: dcmpl
    //   923: ifne -> 943
    //   926: ldc2_w 12.0
    //   929: dstore #10
    //   931: dload #14
    //   933: ldc2_w 6.0
    //   936: dcmpg
    //   937: ifge -> 1192
    //   940: goto -> 1186
    //   943: dload #8
    //   945: ldc2_w 8.0
    //   948: dcmpl
    //   949: ifne -> 969
    //   952: ldc2_w 75.0
    //   955: dstore #10
    //   957: dload #14
    //   959: ldc2_w 2.0
    //   962: dcmpg
    //   963: ifge -> 1192
    //   966: goto -> 1186
    //   969: dload #8
    //   971: ldc2_w 9.0
    //   974: dcmpl
    //   975: ifne -> 1008
    //   978: ldc2_w 150.0
    //   981: dstore #10
    //   983: invokestatic random : ()D
    //   986: ldc2_w 0.75
    //   989: dcmpl
    //   990: ifle -> 996
    //   993: goto -> 1186
    //   996: dload #14
    //   998: ldc2_w 6.0
    //   1001: dcmpg
    //   1002: ifge -> 1192
    //   1005: goto -> 1186
    //   1008: dload #8
    //   1010: ldc2_w 10.0
    //   1013: dcmpl
    //   1014: ifne -> 1047
    //   1017: ldc2_w 100.0
    //   1020: dstore #10
    //   1022: invokestatic random : ()D
    //   1025: ldc2_w 0.75
    //   1028: dcmpl
    //   1029: ifle -> 1035
    //   1032: goto -> 1186
    //   1035: dload #14
    //   1037: ldc2_w 6.0
    //   1040: dcmpg
    //   1041: ifge -> 1192
    //   1044: goto -> 1186
    //   1047: dload #8
    //   1049: ldc2_w 15.0
    //   1052: dcmpl
    //   1053: ifne -> 1159
    //   1056: ldc2_w 250.0
    //   1059: dstore #10
    //   1061: aload #7
    //   1063: instanceof net/minecraft/world/entity/LivingEntity
    //   1066: ifeq -> 1096
    //   1069: aload #7
    //   1071: checkcast net/minecraft/world/entity/LivingEntity
    //   1074: astore #29
    //   1076: aload #29
    //   1078: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   1081: invokevirtual get : ()Ljava/lang/Object;
    //   1084: checkcast net/minecraft/world/effect/MobEffect
    //   1087: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1090: ifeq -> 1096
    //   1093: goto -> 1186
    //   1096: aload #7
    //   1098: instanceof net/minecraft/world/entity/LivingEntity
    //   1101: ifeq -> 1119
    //   1104: aload #7
    //   1106: checkcast net/minecraft/world/entity/LivingEntity
    //   1109: astore #29
    //   1111: aload #29
    //   1113: invokevirtual m_21223_ : ()F
    //   1116: goto -> 1121
    //   1119: ldc -1.0
    //   1121: f2d
    //   1122: aload #7
    //   1124: instanceof net/minecraft/world/entity/LivingEntity
    //   1127: ifeq -> 1145
    //   1130: aload #7
    //   1132: checkcast net/minecraft/world/entity/LivingEntity
    //   1135: astore #30
    //   1137: aload #30
    //   1139: invokevirtual m_21233_ : ()F
    //   1142: goto -> 1147
    //   1145: ldc -1.0
    //   1147: f2d
    //   1148: ldc2_w 0.5
    //   1151: dmul
    //   1152: dcmpl
    //   1153: iflt -> 1192
    //   1156: goto -> 1186
    //   1159: dload #8
    //   1161: ldc2_w 20.0
    //   1164: dcmpl
    //   1165: ifne -> 1186
    //   1168: ldc2_w 20.0
    //   1171: dstore #10
    //   1173: aload_0
    //   1174: dload_1
    //   1175: dload_3
    //   1176: dload #5
    //   1178: aload #7
    //   1180: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   1183: ifeq -> 1192
    //   1186: iinc #28, 1
    //   1189: goto -> 802
    //   1192: dload #8
    //   1194: ldc2_w 5.0
    //   1197: dcmpl
    //   1198: iflt -> 1331
    //   1201: aload #7
    //   1203: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1206: ldc 'skill'
    //   1208: ldc2_w 1500.0
    //   1211: dload #8
    //   1213: dadd
    //   1214: invokestatic round : (D)J
    //   1217: l2d
    //   1218: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1221: aload #7
    //   1223: instanceof net/minecraft/world/entity/LivingEntity
    //   1226: ifeq -> 1274
    //   1229: aload #7
    //   1231: checkcast net/minecraft/world/entity/LivingEntity
    //   1234: astore #24
    //   1236: aload #24
    //   1238: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1241: invokevirtual m_5776_ : ()Z
    //   1244: ifne -> 1274
    //   1247: aload #24
    //   1249: new net/minecraft/world/effect/MobEffectInstance
    //   1252: dup
    //   1253: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1256: invokevirtual get : ()Ljava/lang/Object;
    //   1259: checkcast net/minecraft/world/effect/MobEffect
    //   1262: ldc 2147483647
    //   1264: iconst_0
    //   1265: iconst_0
    //   1266: iconst_0
    //   1267: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1270: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1273: pop
    //   1274: aload #7
    //   1276: instanceof net/minecraft/world/entity/LivingEntity
    //   1279: ifeq -> 1328
    //   1282: aload #7
    //   1284: checkcast net/minecraft/world/entity/LivingEntity
    //   1287: astore #24
    //   1289: aload #24
    //   1291: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1294: invokevirtual m_5776_ : ()Z
    //   1297: ifne -> 1328
    //   1300: aload #24
    //   1302: new net/minecraft/world/effect/MobEffectInstance
    //   1305: dup
    //   1306: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1309: invokevirtual get : ()Ljava/lang/Object;
    //   1312: checkcast net/minecraft/world/effect/MobEffect
    //   1315: dload #10
    //   1317: d2i
    //   1318: iconst_0
    //   1319: iconst_0
    //   1320: iconst_0
    //   1321: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1324: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1327: pop
    //   1328: goto -> 1523
    //   1331: iconst_0
    //   1332: istore #24
    //   1334: iload #24
    //   1336: iconst_3
    //   1337: if_icmpge -> 1523
    //   1340: aload_0
    //   1341: aload #7
    //   1343: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1346: new net/minecraft/world/level/ClipContext
    //   1349: dup
    //   1350: aload #7
    //   1352: fconst_1
    //   1353: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1356: aload #7
    //   1358: fconst_1
    //   1359: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1362: aload #7
    //   1364: fconst_1
    //   1365: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1368: ldc2_w 3.0
    //   1371: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1374: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1377: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   1380: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1383: aload #7
    //   1385: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1388: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1391: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1394: invokevirtual m_123341_ : ()I
    //   1397: i2d
    //   1398: aload #7
    //   1400: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1403: new net/minecraft/world/level/ClipContext
    //   1406: dup
    //   1407: aload #7
    //   1409: fconst_1
    //   1410: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1413: aload #7
    //   1415: fconst_1
    //   1416: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1419: aload #7
    //   1421: fconst_1
    //   1422: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1425: ldc2_w 3.0
    //   1428: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1431: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1434: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   1437: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1440: aload #7
    //   1442: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1445: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1448: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1451: invokevirtual m_123342_ : ()I
    //   1454: i2d
    //   1455: aload #7
    //   1457: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1460: new net/minecraft/world/level/ClipContext
    //   1463: dup
    //   1464: aload #7
    //   1466: fconst_1
    //   1467: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1470: aload #7
    //   1472: fconst_1
    //   1473: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1476: aload #7
    //   1478: fconst_1
    //   1479: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1482: ldc2_w 3.0
    //   1485: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1488: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1491: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   1494: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1497: aload #7
    //   1499: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1502: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1505: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1508: invokevirtual m_123343_ : ()I
    //   1511: i2d
    //   1512: aload #7
    //   1514: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1517: iinc #24, 1
    //   1520: goto -> 1334
    //   1523: aload #7
    //   1525: instanceof net/minecraft/world/entity/LivingEntity
    //   1528: ifeq -> 1585
    //   1531: aload #7
    //   1533: checkcast net/minecraft/world/entity/LivingEntity
    //   1536: astore #24
    //   1538: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1541: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1544: astore #25
    //   1546: aload #25
    //   1548: iconst_1
    //   1549: invokevirtual m_41764_ : (I)V
    //   1552: aload #24
    //   1554: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1557: aload #25
    //   1559: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   1562: aload #24
    //   1564: instanceof net/minecraft/world/entity/player/Player
    //   1567: ifeq -> 1585
    //   1570: aload #24
    //   1572: checkcast net/minecraft/world/entity/player/Player
    //   1575: astore #26
    //   1577: aload #26
    //   1579: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1582: invokevirtual m_6596_ : ()V
    //   1585: aload #7
    //   1587: instanceof net/minecraft/world/entity/LivingEntity
    //   1590: ifeq -> 1647
    //   1593: aload #7
    //   1595: checkcast net/minecraft/world/entity/LivingEntity
    //   1598: astore #24
    //   1600: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1603: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1606: astore #25
    //   1608: aload #25
    //   1610: iconst_1
    //   1611: invokevirtual m_41764_ : (I)V
    //   1614: aload #24
    //   1616: getstatic net/minecraft/world/InteractionHand.OFF_HAND : Lnet/minecraft/world/InteractionHand;
    //   1619: aload #25
    //   1621: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   1624: aload #24
    //   1626: instanceof net/minecraft/world/entity/player/Player
    //   1629: ifeq -> 1647
    //   1632: aload #24
    //   1634: checkcast net/minecraft/world/entity/player/Player
    //   1637: astore #26
    //   1639: aload #26
    //   1641: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1644: invokevirtual m_6596_ : ()V
    //   1647: goto -> 2406
    //   1650: dconst_0
    //   1651: dstore #10
    //   1653: iload #19
    //   1655: ifeq -> 1966
    //   1658: dload #10
    //   1660: dconst_0
    //   1661: dcmpl
    //   1662: ifne -> 1788
    //   1665: aload #7
    //   1667: instanceof net/minecraft/world/entity/LivingEntity
    //   1670: ifeq -> 1697
    //   1673: aload #7
    //   1675: checkcast net/minecraft/world/entity/LivingEntity
    //   1678: astore #24
    //   1680: aload #24
    //   1682: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1685: invokevirtual get : ()Ljava/lang/Object;
    //   1688: checkcast net/minecraft/world/effect/MobEffect
    //   1691: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1694: ifne -> 1741
    //   1697: dload #14
    //   1699: ldc2_w 10.0
    //   1702: dcmpg
    //   1703: ifge -> 1741
    //   1706: invokestatic random : ()D
    //   1709: ldc2_w 0.5
    //   1712: dcmpg
    //   1713: ifge -> 1741
    //   1716: aload #7
    //   1718: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1721: ldc 'skill'
    //   1723: ldc_w 1516.0
    //   1726: invokestatic round : (F)I
    //   1729: i2d
    //   1730: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1733: dconst_1
    //   1734: dstore #12
    //   1736: ldc2_w 100.0
    //   1739: dstore #10
    //   1741: aload #7
    //   1743: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   1746: ifeq -> 1788
    //   1749: dload #14
    //   1751: ldc2_w 4.0
    //   1754: dcmpg
    //   1755: ifge -> 1788
    //   1758: iload #20
    //   1760: ifne -> 1788
    //   1763: aload #7
    //   1765: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1768: ldc 'skill'
    //   1770: ldc_w 1505.0
    //   1773: invokestatic round : (F)I
    //   1776: i2d
    //   1777: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1780: dconst_0
    //   1781: dstore #12
    //   1783: ldc2_w 50.0
    //   1786: dstore #10
    //   1788: dload #10
    //   1790: dconst_0
    //   1791: dcmpl
    //   1792: ifle -> 1966
    //   1795: aload #7
    //   1797: instanceof net/minecraft/world/entity/LivingEntity
    //   1800: ifeq -> 1848
    //   1803: aload #7
    //   1805: checkcast net/minecraft/world/entity/LivingEntity
    //   1808: astore #24
    //   1810: aload #24
    //   1812: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1815: invokevirtual m_5776_ : ()Z
    //   1818: ifne -> 1848
    //   1821: aload #24
    //   1823: new net/minecraft/world/effect/MobEffectInstance
    //   1826: dup
    //   1827: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1830: invokevirtual get : ()Ljava/lang/Object;
    //   1833: checkcast net/minecraft/world/effect/MobEffect
    //   1836: ldc 2147483647
    //   1838: iconst_0
    //   1839: iconst_0
    //   1840: iconst_0
    //   1841: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1844: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1847: pop
    //   1848: dload #12
    //   1850: dconst_0
    //   1851: dcmpl
    //   1852: ifle -> 1912
    //   1855: aload #7
    //   1857: instanceof net/minecraft/world/entity/LivingEntity
    //   1860: ifeq -> 1909
    //   1863: aload #7
    //   1865: checkcast net/minecraft/world/entity/LivingEntity
    //   1868: astore #24
    //   1870: aload #24
    //   1872: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1875: invokevirtual m_5776_ : ()Z
    //   1878: ifne -> 1909
    //   1881: aload #24
    //   1883: new net/minecraft/world/effect/MobEffectInstance
    //   1886: dup
    //   1887: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1890: invokevirtual get : ()Ljava/lang/Object;
    //   1893: checkcast net/minecraft/world/effect/MobEffect
    //   1896: dload #10
    //   1898: d2i
    //   1899: iconst_0
    //   1900: iconst_0
    //   1901: iconst_0
    //   1902: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1905: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1908: pop
    //   1909: goto -> 1966
    //   1912: aload #7
    //   1914: instanceof net/minecraft/world/entity/LivingEntity
    //   1917: ifeq -> 1966
    //   1920: aload #7
    //   1922: checkcast net/minecraft/world/entity/LivingEntity
    //   1925: astore #24
    //   1927: aload #24
    //   1929: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1932: invokevirtual m_5776_ : ()Z
    //   1935: ifne -> 1966
    //   1938: aload #24
    //   1940: new net/minecraft/world/effect/MobEffectInstance
    //   1943: dup
    //   1944: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1947: invokevirtual get : ()Ljava/lang/Object;
    //   1950: checkcast net/minecraft/world/effect/MobEffect
    //   1953: dload #10
    //   1955: d2i
    //   1956: iconst_0
    //   1957: iconst_0
    //   1958: iconst_0
    //   1959: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1962: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1965: pop
    //   1966: dload #10
    //   1968: dconst_0
    //   1969: dcmpl
    //   1970: ifne -> 2263
    //   1973: aload_0
    //   1974: aload #7
    //   1976: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1979: aload #7
    //   1981: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   1984: ifeq -> 2201
    //   1987: iload #19
    //   1989: ifne -> 2201
    //   1992: aload #7
    //   1994: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1997: ldc 'skill'
    //   1999: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2002: ldc2_w 100.0
    //   2005: drem
    //   2006: ldc2_w 2.0
    //   2009: dcmpl
    //   2010: ifne -> 2107
    //   2013: aload #7
    //   2015: instanceof net/minecraft/world/entity/LivingEntity
    //   2018: ifeq -> 2104
    //   2021: aload #7
    //   2023: checkcast net/minecraft/world/entity/LivingEntity
    //   2026: astore #24
    //   2028: invokestatic random : ()D
    //   2031: ldc2_w 0.5
    //   2034: dcmpg
    //   2035: ifge -> 2044
    //   2038: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2041: goto -> 2060
    //   2044: new net/minecraft/world/item/ItemStack
    //   2047: dup
    //   2048: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHITO_HAND_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2051: invokevirtual get : ()Ljava/lang/Object;
    //   2054: checkcast net/minecraft/world/level/ItemLike
    //   2057: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   2060: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2063: astore #25
    //   2065: aload #25
    //   2067: iconst_1
    //   2068: invokevirtual m_41764_ : (I)V
    //   2071: aload #24
    //   2073: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   2076: aload #25
    //   2078: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   2081: aload #24
    //   2083: instanceof net/minecraft/world/entity/player/Player
    //   2086: ifeq -> 2104
    //   2089: aload #24
    //   2091: checkcast net/minecraft/world/entity/player/Player
    //   2094: astore #26
    //   2096: aload #26
    //   2098: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   2101: invokevirtual m_6596_ : ()V
    //   2104: goto -> 2263
    //   2107: aload #7
    //   2109: instanceof net/minecraft/world/entity/LivingEntity
    //   2112: ifeq -> 2198
    //   2115: aload #7
    //   2117: checkcast net/minecraft/world/entity/LivingEntity
    //   2120: astore #24
    //   2122: invokestatic random : ()D
    //   2125: ldc2_w 0.5
    //   2128: dcmpg
    //   2129: ifge -> 2138
    //   2132: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2135: goto -> 2154
    //   2138: new net/minecraft/world/item/ItemStack
    //   2141: dup
    //   2142: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHITO_HAND_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2145: invokevirtual get : ()Ljava/lang/Object;
    //   2148: checkcast net/minecraft/world/level/ItemLike
    //   2151: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   2154: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2157: astore #25
    //   2159: aload #25
    //   2161: iconst_1
    //   2162: invokevirtual m_41764_ : (I)V
    //   2165: aload #24
    //   2167: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   2170: aload #25
    //   2172: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   2175: aload #24
    //   2177: instanceof net/minecraft/world/entity/player/Player
    //   2180: ifeq -> 2198
    //   2183: aload #24
    //   2185: checkcast net/minecraft/world/entity/player/Player
    //   2188: astore #26
    //   2190: aload #26
    //   2192: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   2195: invokevirtual m_6596_ : ()V
    //   2198: goto -> 2263
    //   2201: aload #7
    //   2203: instanceof net/minecraft/world/entity/LivingEntity
    //   2206: ifeq -> 2263
    //   2209: aload #7
    //   2211: checkcast net/minecraft/world/entity/LivingEntity
    //   2214: astore #24
    //   2216: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2219: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2222: astore #25
    //   2224: aload #25
    //   2226: iconst_1
    //   2227: invokevirtual m_41764_ : (I)V
    //   2230: aload #24
    //   2232: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   2235: aload #25
    //   2237: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   2240: aload #24
    //   2242: instanceof net/minecraft/world/entity/player/Player
    //   2245: ifeq -> 2263
    //   2248: aload #24
    //   2250: checkcast net/minecraft/world/entity/player/Player
    //   2253: astore #26
    //   2255: aload #26
    //   2257: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   2260: invokevirtual m_6596_ : ()V
    //   2263: iload #19
    //   2265: ifeq -> 2406
    //   2268: aload #7
    //   2270: instanceof net/minecraft/world/entity/LivingEntity
    //   2273: ifeq -> 2330
    //   2276: aload #7
    //   2278: checkcast net/minecraft/world/entity/LivingEntity
    //   2281: astore #24
    //   2283: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2286: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2289: astore #25
    //   2291: aload #25
    //   2293: iconst_1
    //   2294: invokevirtual m_41764_ : (I)V
    //   2297: aload #24
    //   2299: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   2302: aload #25
    //   2304: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   2307: aload #24
    //   2309: instanceof net/minecraft/world/entity/player/Player
    //   2312: ifeq -> 2330
    //   2315: aload #24
    //   2317: checkcast net/minecraft/world/entity/player/Player
    //   2320: astore #26
    //   2322: aload #26
    //   2324: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   2327: invokevirtual m_6596_ : ()V
    //   2330: aload #7
    //   2332: instanceof net/minecraft/world/entity/LivingEntity
    //   2335: ifeq -> 2392
    //   2338: aload #7
    //   2340: checkcast net/minecraft/world/entity/LivingEntity
    //   2343: astore #24
    //   2345: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2348: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2351: astore #25
    //   2353: aload #25
    //   2355: iconst_1
    //   2356: invokevirtual m_41764_ : (I)V
    //   2359: aload #24
    //   2361: getstatic net/minecraft/world/InteractionHand.OFF_HAND : Lnet/minecraft/world/InteractionHand;
    //   2364: aload #25
    //   2366: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   2369: aload #24
    //   2371: instanceof net/minecraft/world/entity/player/Player
    //   2374: ifeq -> 2392
    //   2377: aload #24
    //   2379: checkcast net/minecraft/world/entity/player/Player
    //   2382: astore #26
    //   2384: aload #26
    //   2386: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   2389: invokevirtual m_6596_ : ()V
    //   2392: goto -> 2406
    //   2395: aload #7
    //   2397: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2400: ldc 'cnt_x'
    //   2402: dconst_0
    //   2403: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2406: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #22	-> 0
    //   #23	-> 5
    //   #24	-> 6
    //   #25	-> 9
    //   #26	-> 12
    //   #27	-> 15
    //   #28	-> 18
    //   #29	-> 21
    //   #30	-> 24
    //   #31	-> 27
    //   #32	-> 30
    //   #33	-> 33
    //   #34	-> 36
    //   #35	-> 44
    //   #36	-> 83
    //   #37	-> 93
    //   #38	-> 119
    //   #39	-> 145
    //   #41	-> 167
    //   #42	-> 193
    //   #43	-> 219
    //   #45	-> 240
    //   #46	-> 270
    //   #47	-> 318
    //   #48	-> 333
    //   #49	-> 341
    //   #50	-> 347
    //   #51	-> 357
    //   #52	-> 372
    //   #54	-> 380
    //   #55	-> 395
    //   #56	-> 403
    //   #57	-> 409
    //   #58	-> 419
    //   #59	-> 434
    //   #60	-> 442
    //   #62	-> 445
    //   #63	-> 467
    //   #64	-> 499
    //   #65	-> 511
    //   #66	-> 537
    //   #67	-> 593
    //   #68	-> 604
    //   #69	-> 609
    //   #70	-> 616
    //   #71	-> 644
    //   #72	-> 649
    //   #73	-> 654
    //   #75	-> 662
    //   #76	-> 702
    //   #77	-> 726
    //   #78	-> 786
    //   #79	-> 791
    //   #81	-> 799
    //   #82	-> 810
    //   #83	-> 830
    //   #84	-> 839
    //   #85	-> 844
    //   #86	-> 854
    //   #88	-> 857
    //   #89	-> 866
    //   #90	-> 871
    //   #91	-> 876
    //   #93	-> 879
    //   #94	-> 888
    //   #96	-> 891
    //   #97	-> 900
    //   #98	-> 905
    //   #99	-> 914
    //   #101	-> 917
    //   #102	-> 926
    //   #103	-> 931
    //   #104	-> 940
    //   #106	-> 943
    //   #107	-> 952
    //   #108	-> 957
    //   #109	-> 966
    //   #111	-> 969
    //   #112	-> 978
    //   #113	-> 983
    //   #114	-> 993
    //   #116	-> 996
    //   #117	-> 1005
    //   #120	-> 1008
    //   #121	-> 1017
    //   #122	-> 1022
    //   #123	-> 1032
    //   #125	-> 1035
    //   #126	-> 1044
    //   #128	-> 1047
    //   #129	-> 1056
    //   #130	-> 1061
    //   #131	-> 1093
    //   #133	-> 1096
    //   #134	-> 1156
    //   #136	-> 1159
    //   #137	-> 1168
    //   #138	-> 1173
    //   #81	-> 1186
    //   #149	-> 1192
    //   #150	-> 1201
    //   #151	-> 1221
    //   #152	-> 1247
    //   #153	-> 1274
    //   #154	-> 1300
    //   #156	-> 1331
    //   #157	-> 1340
    //   #158	-> 1343
    //   #159	-> 1394
    //   #160	-> 1400
    //   #161	-> 1451
    //   #162	-> 1457
    //   #163	-> 1508
    //   #157	-> 1514
    //   #156	-> 1517
    //   #167	-> 1523
    //   #168	-> 1538
    //   #169	-> 1546
    //   #170	-> 1552
    //   #171	-> 1562
    //   #172	-> 1577
    //   #174	-> 1585
    //   #175	-> 1600
    //   #176	-> 1608
    //   #177	-> 1614
    //   #178	-> 1624
    //   #179	-> 1639
    //   #180	-> 1647
    //   #182	-> 1650
    //   #183	-> 1653
    //   #184	-> 1658
    //   #185	-> 1665
    //   #186	-> 1697
    //   #187	-> 1716
    //   #188	-> 1733
    //   #189	-> 1736
    //   #192	-> 1741
    //   #193	-> 1749
    //   #194	-> 1758
    //   #195	-> 1763
    //   #196	-> 1780
    //   #197	-> 1783
    //   #202	-> 1788
    //   #203	-> 1795
    //   #204	-> 1821
    //   #205	-> 1848
    //   #206	-> 1855
    //   #207	-> 1881
    //   #209	-> 1912
    //   #210	-> 1938
    //   #214	-> 1966
    //   #215	-> 1973
    //   #216	-> 1979
    //   #217	-> 1992
    //   #218	-> 2013
    //   #219	-> 2028
    //   #220	-> 2065
    //   #221	-> 2071
    //   #222	-> 2081
    //   #223	-> 2096
    //   #224	-> 2104
    //   #226	-> 2107
    //   #227	-> 2122
    //   #228	-> 2159
    //   #229	-> 2165
    //   #230	-> 2175
    //   #231	-> 2190
    //   #232	-> 2198
    //   #235	-> 2201
    //   #236	-> 2216
    //   #237	-> 2224
    //   #238	-> 2230
    //   #239	-> 2240
    //   #240	-> 2255
    //   #244	-> 2263
    //   #245	-> 2268
    //   #246	-> 2283
    //   #247	-> 2291
    //   #248	-> 2297
    //   #249	-> 2307
    //   #250	-> 2322
    //   #252	-> 2330
    //   #253	-> 2345
    //   #254	-> 2353
    //   #255	-> 2359
    //   #256	-> 2369
    //   #257	-> 2384
    //   #258	-> 2392
    //   #264	-> 2395
    //   #267	-> 2406
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   59	21	22	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   108	11	22	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   134	33	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   182	11	22	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   208	32	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   255	8	22	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   285	8	23	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   372	8	26	_player	Lnet/minecraft/world/entity/player/Player;
    //   341	39	25	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   333	47	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   434	8	26	_player	Lnet/minecraft/world/entity/player/Player;
    //   403	39	25	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   395	47	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   526	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   569	17	24	_livEnt20	Lnet/minecraft/world/entity/LivingEntity;
    //   677	49	24	_livEnt22	Lnet/minecraft/world/entity/LivingEntity;
    //   709	17	25	_livEnt23	Lnet/minecraft/world/entity/LivingEntity;
    //   741	8	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   767	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1076	20	29	_livEnt26	Lnet/minecraft/world/entity/LivingEntity;
    //   1111	8	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1137	8	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   802	390	28	index0	I
    //   1236	38	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1289	39	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1334	189	24	index1	I
    //   1577	8	26	_player	Lnet/minecraft/world/entity/player/Player;
    //   1546	39	25	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   1538	47	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1639	8	26	_player	Lnet/minecraft/world/entity/player/Player;
    //   1608	39	25	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   1600	47	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1680	17	24	_livEnt39	Lnet/minecraft/world/entity/LivingEntity;
    //   1810	38	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1870	39	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1927	39	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2096	8	26	_player	Lnet/minecraft/world/entity/player/Player;
    //   2065	39	25	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   2028	76	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2190	8	26	_player	Lnet/minecraft/world/entity/player/Player;
    //   2159	39	25	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   2122	76	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2255	8	26	_player	Lnet/minecraft/world/entity/player/Player;
    //   2224	39	25	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   2216	47	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2322	8	26	_player	Lnet/minecraft/world/entity/player/Player;
    //   2291	39	25	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   2283	47	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2384	8	26	_player	Lnet/minecraft/world/entity/player/Player;
    //   2353	39	25	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   2345	47	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	2407	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2407	1	x	D
    //   0	2407	3	y	D
    //   0	2407	5	z	D
    //   0	2407	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2398	8	rnd	D
    //   12	2395	10	tick	D
    //   15	2392	12	level	D
    //   18	2389	14	distance	D
    //   21	2386	16	infinity	Z
    //   24	2383	17	domain	Z
    //   27	2380	18	success	Z
    //   30	2377	19	phase2	Z
    //   33	2374	20	Sukuna	Z
    //   36	2371	21	entity_a	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIMahitoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */