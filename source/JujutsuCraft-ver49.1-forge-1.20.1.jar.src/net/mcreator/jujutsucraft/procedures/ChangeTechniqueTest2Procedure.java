package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class ChangeTechniqueTest2Procedure {
  public static boolean execute(LevelAccessor world, double x, double y, double z, Entity entity, double playerCT, double playerSelect) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 7
    //   5: iconst_0
    //   6: ireturn
    //   7: iconst_0
    //   8: istore #12
    //   10: dconst_0
    //   11: dstore #13
    //   13: dconst_0
    //   14: dstore #15
    //   16: dconst_0
    //   17: dstore #17
    //   19: dconst_0
    //   20: dstore #19
    //   22: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   25: astore #21
    //   27: aload #7
    //   29: instanceof net/minecraft/server/level/ServerPlayer
    //   32: ifne -> 37
    //   35: iconst_0
    //   36: ireturn
    //   37: dload #8
    //   39: dstore #13
    //   41: dload #10
    //   43: dstore #15
    //   45: aload #7
    //   47: instanceof net/minecraft/world/entity/LivingEntity
    //   50: ifeq -> 68
    //   53: aload #7
    //   55: checkcast net/minecraft/world/entity/LivingEntity
    //   58: astore #22
    //   60: aload #22
    //   62: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   65: goto -> 71
    //   68: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   71: astore #21
    //   73: aload #7
    //   75: instanceof net/minecraft/world/entity/LivingEntity
    //   78: ifeq -> 117
    //   81: aload #7
    //   83: checkcast net/minecraft/world/entity/LivingEntity
    //   86: astore #22
    //   88: aload #22
    //   90: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   93: invokevirtual get : ()Ljava/lang/Object;
    //   96: checkcast net/minecraft/world/effect/MobEffect
    //   99: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   102: ifeq -> 117
    //   105: dload #15
    //   107: ldc2_w 20.0
    //   110: dcmpl
    //   111: ifne -> 129
    //   114: goto -> 126
    //   117: dload #15
    //   119: ldc2_w 21.0
    //   122: dcmpl
    //   123: ifne -> 129
    //   126: iconst_1
    //   127: istore #12
    //   129: dload #15
    //   131: ldc2_w 2.0
    //   134: dcmpg
    //   135: ifle -> 147
    //   138: dload #15
    //   140: ldc2_w 20.0
    //   143: dcmpl
    //   144: iflt -> 190
    //   147: aload #21
    //   149: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   152: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.LOUDSPEAKER : Lnet/minecraftforge/registries/RegistryObject;
    //   155: invokevirtual get : ()Ljava/lang/Object;
    //   158: if_acmpne -> 190
    //   161: aload #21
    //   163: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   166: ldc 'Used'
    //   168: invokevirtual m_128441_ : (Ljava/lang/String;)Z
    //   171: ifeq -> 187
    //   174: aload #21
    //   176: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   179: ldc 'Used'
    //   181: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   184: ifne -> 190
    //   187: iconst_1
    //   188: istore #12
    //   190: dload #13
    //   192: ldc2_w -1.0
    //   195: dcmpl
    //   196: ifne -> 267
    //   199: dload #15
    //   201: ldc2_w 2.0
    //   204: dcmpl
    //   205: ifle -> 267
    //   208: aload #7
    //   210: instanceof net/minecraft/world/entity/LivingEntity
    //   213: ifeq -> 260
    //   216: aload #7
    //   218: checkcast net/minecraft/world/entity/LivingEntity
    //   221: astore #22
    //   223: aload #22
    //   225: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   228: invokevirtual get : ()Ljava/lang/Object;
    //   231: checkcast net/minecraft/world/effect/MobEffect
    //   234: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   237: ifeq -> 260
    //   240: aload #22
    //   242: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   245: invokevirtual get : ()Ljava/lang/Object;
    //   248: checkcast net/minecraft/world/effect/MobEffect
    //   251: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   254: invokevirtual m_19564_ : ()I
    //   257: goto -> 261
    //   260: iconst_0
    //   261: ifgt -> 267
    //   264: iconst_1
    //   265: istore #12
    //   267: dload #13
    //   269: dconst_1
    //   270: dcmpl
    //   271: ifne -> 327
    //   274: dload #15
    //   276: ldc2_w 11.0
    //   279: dcmpl
    //   280: iflt -> 327
    //   283: dload #15
    //   285: ldc2_w 13.0
    //   288: dcmpg
    //   289: ifgt -> 327
    //   292: aload #7
    //   294: instanceof net/minecraft/world/entity/LivingEntity
    //   297: ifeq -> 324
    //   300: aload #7
    //   302: checkcast net/minecraft/world/entity/LivingEntity
    //   305: astore #22
    //   307: aload #22
    //   309: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   312: invokevirtual get : ()Ljava/lang/Object;
    //   315: checkcast net/minecraft/world/effect/MobEffect
    //   318: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   321: ifne -> 327
    //   324: iconst_1
    //   325: istore #12
    //   327: dload #13
    //   329: ldc2_w 5.0
    //   332: dcmpl
    //   333: ifne -> 456
    //   336: dload #15
    //   338: ldc2_w 5.0
    //   341: dcmpl
    //   342: ifeq -> 363
    //   345: dload #15
    //   347: ldc2_w 6.0
    //   350: dcmpl
    //   351: ifeq -> 363
    //   354: dload #15
    //   356: ldc2_w 7.0
    //   359: dcmpl
    //   360: ifne -> 423
    //   363: aload_0
    //   364: aload #7
    //   366: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   369: ifne -> 567
    //   372: aload #7
    //   374: instanceof net/minecraft/world/entity/LivingEntity
    //   377: ifeq -> 417
    //   380: aload #7
    //   382: checkcast net/minecraft/world/entity/LivingEntity
    //   385: astore #22
    //   387: aload #22
    //   389: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   392: invokevirtual get : ()Ljava/lang/Object;
    //   395: checkcast net/minecraft/world/effect/MobEffect
    //   398: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   401: ifeq -> 417
    //   404: aload #7
    //   406: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   409: ldc 'Failed'
    //   411: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   414: ifeq -> 567
    //   417: iconst_1
    //   418: istore #12
    //   420: goto -> 567
    //   423: dload #15
    //   425: ldc2_w 15.0
    //   428: dcmpl
    //   429: ifeq -> 441
    //   432: dload #15
    //   434: ldc2_w 19.0
    //   437: dcmpl
    //   438: ifne -> 567
    //   441: aload_0
    //   442: aload #7
    //   444: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   447: ifne -> 567
    //   450: iconst_1
    //   451: istore #12
    //   453: goto -> 567
    //   456: dload #13
    //   458: ldc2_w 7.0
    //   461: dcmpl
    //   462: ifne -> 533
    //   465: aload #7
    //   467: instanceof net/minecraft/world/entity/LivingEntity
    //   470: ifeq -> 509
    //   473: aload #7
    //   475: checkcast net/minecraft/world/entity/LivingEntity
    //   478: astore #22
    //   480: aload #22
    //   482: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.MYTHICAL_BEAST_AMBER_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   485: invokevirtual get : ()Ljava/lang/Object;
    //   488: checkcast net/minecraft/world/effect/MobEffect
    //   491: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   494: ifeq -> 509
    //   497: dload #15
    //   499: ldc2_w 15.0
    //   502: dcmpl
    //   503: ifne -> 567
    //   506: goto -> 527
    //   509: dload #15
    //   511: ldc2_w 15.0
    //   514: dcmpl
    //   515: ifle -> 567
    //   518: dload #15
    //   520: ldc2_w 20.0
    //   523: dcmpg
    //   524: ifge -> 567
    //   527: iconst_1
    //   528: istore #12
    //   530: goto -> 567
    //   533: dload #13
    //   535: ldc2_w 10.0
    //   538: dcmpl
    //   539: ifne -> 567
    //   542: dload #15
    //   544: ldc2_w 8.0
    //   547: dcmpl
    //   548: ifne -> 567
    //   551: aload_0
    //   552: dload_1
    //   553: dload_3
    //   554: dload #5
    //   556: aload #7
    //   558: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   561: ifne -> 567
    //   564: iconst_1
    //   565: istore #12
    //   567: dload #13
    //   569: ldc2_w 18.0
    //   572: dcmpl
    //   573: ifne -> 621
    //   576: dload #15
    //   578: ldc2_w 11.0
    //   581: dcmpl
    //   582: iflt -> 594
    //   585: dload #15
    //   587: ldc2_w 13.0
    //   590: dcmpg
    //   591: ifle -> 603
    //   594: dload #15
    //   596: ldc2_w 15.0
    //   599: dcmpl
    //   600: ifne -> 621
    //   603: aload #7
    //   605: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   608: ldc 'data_cursed_spirit_manipulation1'
    //   610: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   613: dconst_0
    //   614: dcmpl
    //   615: ifne -> 621
    //   618: iconst_1
    //   619: istore #12
    //   621: dload #13
    //   623: ldc2_w 21.0
    //   626: dcmpl
    //   627: ifne -> 752
    //   630: dload #15
    //   632: ldc2_w 3.0
    //   635: dcmpl
    //   636: iflt -> 683
    //   639: dload #15
    //   641: ldc2_w 20.0
    //   644: dcmpg
    //   645: ifgt -> 683
    //   648: aload #7
    //   650: instanceof net/minecraft/world/entity/LivingEntity
    //   653: ifeq -> 683
    //   656: aload #7
    //   658: checkcast net/minecraft/world/entity/LivingEntity
    //   661: astore #22
    //   663: aload #22
    //   665: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   668: invokevirtual get : ()Ljava/lang/Object;
    //   671: checkcast net/minecraft/world/effect/MobEffect
    //   674: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   677: ifeq -> 683
    //   680: iconst_1
    //   681: istore #12
    //   683: dload #15
    //   685: ldc2_w 18.0
    //   688: dcmpl
    //   689: ifne -> 727
    //   692: aload #7
    //   694: instanceof net/minecraft/world/entity/LivingEntity
    //   697: ifeq -> 727
    //   700: aload #7
    //   702: checkcast net/minecraft/world/entity/LivingEntity
    //   705: astore #22
    //   707: aload #22
    //   709: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEEP_CONCENTRATION : Lnet/minecraftforge/registries/RegistryObject;
    //   712: invokevirtual get : ()Ljava/lang/Object;
    //   715: checkcast net/minecraft/world/effect/MobEffect
    //   718: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   721: ifeq -> 727
    //   724: iconst_1
    //   725: istore #12
    //   727: dload #15
    //   729: ldc2_w 19.0
    //   732: dcmpl
    //   733: ifne -> 1271
    //   736: aload #7
    //   738: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   741: dconst_0
    //   742: dcmpl
    //   743: ifne -> 1271
    //   746: iconst_1
    //   747: istore #12
    //   749: goto -> 1271
    //   752: dload #13
    //   754: ldc2_w 27.0
    //   757: dcmpl
    //   758: ifne -> 983
    //   761: dload #15
    //   763: ldc2_w 5.0
    //   766: dcmpl
    //   767: ifne -> 923
    //   770: new java/util/concurrent/atomic/AtomicReference
    //   773: dup
    //   774: invokespecial <init> : ()V
    //   777: astore #22
    //   779: aload #7
    //   781: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
    //   784: aconst_null
    //   785: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   788: aload #22
    //   790: dup
    //   791: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
    //   794: pop
    //   795: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   800: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   803: aload #22
    //   805: invokevirtual get : ()Ljava/lang/Object;
    //   808: ifnull -> 920
    //   811: iconst_0
    //   812: istore #23
    //   814: iload #23
    //   816: aload #22
    //   818: invokevirtual get : ()Ljava/lang/Object;
    //   821: checkcast net/minecraftforge/items/IItemHandler
    //   824: invokeinterface getSlots : ()I
    //   829: if_icmpge -> 920
    //   832: aload #22
    //   834: invokevirtual get : ()Ljava/lang/Object;
    //   837: checkcast net/minecraftforge/items/IItemHandler
    //   840: iload #23
    //   842: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
    //   847: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   850: astore #24
    //   852: aload #24
    //   854: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   857: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL : Lnet/minecraftforge/registries/RegistryObject;
    //   860: invokevirtual get : ()Ljava/lang/Object;
    //   863: if_acmpeq -> 908
    //   866: aload #24
    //   868: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   871: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL_BIG : Lnet/minecraftforge/registries/RegistryObject;
    //   874: invokevirtual get : ()Ljava/lang/Object;
    //   877: if_acmpeq -> 908
    //   880: aload #24
    //   882: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   885: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.EXECUTIONERS_SWORD : Lnet/minecraftforge/registries/RegistryObject;
    //   888: invokevirtual get : ()Ljava/lang/Object;
    //   891: if_acmpeq -> 908
    //   894: aload #24
    //   896: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   899: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL_LONG : Lnet/minecraftforge/registries/RegistryObject;
    //   902: invokevirtual get : ()Ljava/lang/Object;
    //   905: if_acmpne -> 914
    //   908: iconst_1
    //   909: istore #12
    //   911: goto -> 920
    //   914: iinc #23, 1
    //   917: goto -> 814
    //   920: goto -> 1271
    //   923: dload #15
    //   925: ldc2_w 19.0
    //   928: dcmpl
    //   929: ifne -> 1271
    //   932: aload #7
    //   934: instanceof net/minecraft/world/entity/LivingEntity
    //   937: ifeq -> 977
    //   940: aload #7
    //   942: checkcast net/minecraft/world/entity/LivingEntity
    //   945: astore #22
    //   947: aload #22
    //   949: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   952: invokevirtual get : ()Ljava/lang/Object;
    //   955: checkcast net/minecraft/world/effect/MobEffect
    //   958: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   961: ifeq -> 977
    //   964: aload #7
    //   966: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   969: ldc 'Failed'
    //   971: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   974: ifeq -> 1271
    //   977: iconst_1
    //   978: istore #12
    //   980: goto -> 1271
    //   983: dload #13
    //   985: ldc2_w 29.0
    //   988: dcmpl
    //   989: ifne -> 1271
    //   992: dload #15
    //   994: ldc2_w 5.0
    //   997: dcmpl
    //   998: ifne -> 1135
    //   1001: dconst_0
    //   1002: dstore #19
    //   1004: new java/util/concurrent/atomic/AtomicReference
    //   1007: dup
    //   1008: invokespecial <init> : ()V
    //   1011: astore #22
    //   1013: aload #7
    //   1015: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
    //   1018: aconst_null
    //   1019: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1022: aload #22
    //   1024: dup
    //   1025: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1028: pop
    //   1029: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1034: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1037: aload #22
    //   1039: invokevirtual get : ()Ljava/lang/Object;
    //   1042: ifnull -> 1132
    //   1045: iconst_0
    //   1046: istore #23
    //   1048: iload #23
    //   1050: aload #22
    //   1052: invokevirtual get : ()Ljava/lang/Object;
    //   1055: checkcast net/minecraftforge/items/IItemHandler
    //   1058: invokeinterface getSlots : ()I
    //   1063: if_icmpge -> 1132
    //   1066: aload #22
    //   1068: invokevirtual get : ()Ljava/lang/Object;
    //   1071: checkcast net/minecraftforge/items/IItemHandler
    //   1074: iload #23
    //   1076: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
    //   1081: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1084: astore #24
    //   1086: aload #24
    //   1088: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1091: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.BULLET_BALL : Lnet/minecraftforge/registries/RegistryObject;
    //   1094: invokevirtual get : ()Ljava/lang/Object;
    //   1097: if_acmpne -> 1126
    //   1100: dload #19
    //   1102: aload #24
    //   1104: invokevirtual m_41613_ : ()I
    //   1107: i2d
    //   1108: dadd
    //   1109: dstore #19
    //   1111: dload #19
    //   1113: ldc2_w 3.0
    //   1116: dcmpl
    //   1117: ifle -> 1126
    //   1120: iconst_1
    //   1121: istore #12
    //   1123: goto -> 1132
    //   1126: iinc #23, 1
    //   1129: goto -> 1048
    //   1132: goto -> 1209
    //   1135: dload #15
    //   1137: ldc2_w 7.0
    //   1140: dcmpl
    //   1141: ifne -> 1209
    //   1144: aload #7
    //   1146: instanceof net/minecraft/world/entity/LivingEntity
    //   1149: ifeq -> 1206
    //   1152: aload #7
    //   1154: checkcast net/minecraft/world/entity/LivingEntity
    //   1157: astore #22
    //   1159: aload #22
    //   1161: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   1164: invokevirtual get : ()Ljava/lang/Object;
    //   1167: checkcast net/minecraft/world/effect/MobEffect
    //   1170: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1173: ifeq -> 1206
    //   1176: aload #7
    //   1178: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1181: ldc 'Failed'
    //   1183: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1186: ifne -> 1206
    //   1189: aload #7
    //   1191: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1194: ldc 'mode_hakari'
    //   1196: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1199: ldc2_w 2.0
    //   1202: dcmpl
    //   1203: ifeq -> 1209
    //   1206: iconst_1
    //   1207: istore #12
    //   1209: dload #15
    //   1211: ldc2_w 5.0
    //   1214: dcmpl
    //   1215: ifeq -> 1236
    //   1218: dload #15
    //   1220: ldc2_w 6.0
    //   1223: dcmpl
    //   1224: ifeq -> 1236
    //   1227: dload #15
    //   1229: ldc2_w 20.0
    //   1232: dcmpl
    //   1233: ifne -> 1271
    //   1236: aload #7
    //   1238: instanceof net/minecraft/world/entity/LivingEntity
    //   1241: ifeq -> 1271
    //   1244: aload #7
    //   1246: checkcast net/minecraft/world/entity/LivingEntity
    //   1249: astore #22
    //   1251: aload #22
    //   1253: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.JACKPOT : Lnet/minecraftforge/registries/RegistryObject;
    //   1256: invokevirtual get : ()Ljava/lang/Object;
    //   1259: checkcast net/minecraft/world/effect/MobEffect
    //   1262: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1265: ifeq -> 1271
    //   1268: iconst_1
    //   1269: istore #12
    //   1271: dload #13
    //   1273: ldc2_w 39.0
    //   1276: dcmpl
    //   1277: ifne -> 1310
    //   1280: dload #15
    //   1282: ldc2_w 8.0
    //   1285: dcmpl
    //   1286: ifeq -> 1298
    //   1289: dload #15
    //   1291: ldc2_w 9.0
    //   1294: dcmpl
    //   1295: ifne -> 1310
    //   1298: aload_0
    //   1299: aload #7
    //   1301: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   1304: ifne -> 1310
    //   1307: iconst_1
    //   1308: istore #12
    //   1310: aload #7
    //   1312: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1315: aconst_null
    //   1316: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1319: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1322: dup
    //   1323: invokespecial <init> : ()V
    //   1326: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1329: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1332: getfield use_mainSkill : Z
    //   1335: ifne -> 1511
    //   1338: new java/util/concurrent/atomic/AtomicReference
    //   1341: dup
    //   1342: invokespecial <init> : ()V
    //   1345: astore #22
    //   1347: aload #7
    //   1349: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
    //   1352: aconst_null
    //   1353: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1356: aload #22
    //   1358: dup
    //   1359: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1362: pop
    //   1363: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1368: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1371: aload #22
    //   1373: invokevirtual get : ()Ljava/lang/Object;
    //   1376: ifnull -> 1511
    //   1379: iconst_0
    //   1380: istore #23
    //   1382: iload #23
    //   1384: aload #22
    //   1386: invokevirtual get : ()Ljava/lang/Object;
    //   1389: checkcast net/minecraftforge/items/IItemHandler
    //   1392: invokeinterface getSlots : ()I
    //   1397: if_icmpge -> 1511
    //   1400: aload #22
    //   1402: invokevirtual get : ()Ljava/lang/Object;
    //   1405: checkcast net/minecraftforge/items/IItemHandler
    //   1408: iload #23
    //   1410: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
    //   1415: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1418: astore #24
    //   1420: aload #24
    //   1422: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1425: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.CURSED_TECHNIQUE_STARTER : Lnet/minecraftforge/registries/RegistryObject;
    //   1428: invokevirtual get : ()Ljava/lang/Object;
    //   1431: if_acmpne -> 1505
    //   1434: aload #7
    //   1436: instanceof net/minecraft/world/entity/player/Player
    //   1439: ifeq -> 1465
    //   1442: aload #7
    //   1444: checkcast net/minecraft/world/entity/player/Player
    //   1447: astore #25
    //   1449: aload #25
    //   1451: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   1454: aload #24
    //   1456: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1459: invokevirtual m_41519_ : (Lnet/minecraft/world/item/Item;)Z
    //   1462: ifne -> 1505
    //   1465: dload #13
    //   1467: aload #24
    //   1469: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1472: ldc_w 'TechniqueNumber1'
    //   1475: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1478: dcmpl
    //   1479: ifne -> 1505
    //   1482: dload #15
    //   1484: aload #24
    //   1486: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1489: ldc_w 'TechniqueNumber2'
    //   1492: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1495: dcmpl
    //   1496: ifne -> 1505
    //   1499: iconst_1
    //   1500: istore #12
    //   1502: goto -> 1511
    //   1505: iinc #23, 1
    //   1508: goto -> 1382
    //   1511: iload #12
    //   1513: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #21	-> 0
    //   #22	-> 5
    //   #23	-> 7
    //   #24	-> 10
    //   #25	-> 13
    //   #26	-> 16
    //   #27	-> 19
    //   #28	-> 22
    //   #29	-> 27
    //   #30	-> 35
    //   #32	-> 37
    //   #33	-> 41
    //   #34	-> 45
    //   #35	-> 73
    //   #36	-> 126
    //   #38	-> 129
    //   #39	-> 147
    //   #40	-> 187
    //   #43	-> 190
    //   #44	-> 199
    //   #45	-> 264
    //   #48	-> 267
    //   #49	-> 274
    //   #50	-> 292
    //   #51	-> 324
    //   #55	-> 327
    //   #56	-> 336
    //   #57	-> 363
    //   #58	-> 417
    //   #60	-> 423
    //   #61	-> 441
    //   #62	-> 450
    //   #65	-> 456
    //   #66	-> 465
    //   #67	-> 527
    //   #69	-> 533
    //   #70	-> 542
    //   #71	-> 551
    //   #72	-> 564
    //   #76	-> 567
    //   #77	-> 576
    //   #78	-> 603
    //   #79	-> 618
    //   #83	-> 621
    //   #84	-> 630
    //   #85	-> 648
    //   #86	-> 680
    //   #89	-> 683
    //   #90	-> 692
    //   #91	-> 724
    //   #94	-> 727
    //   #95	-> 736
    //   #96	-> 746
    //   #99	-> 752
    //   #100	-> 761
    //   #102	-> 770
    //   #103	-> 779
    //   #104	-> 803
    //   #105	-> 811
    //   #106	-> 832
    //   #107	-> 852
    //   #108	-> 896
    //   #109	-> 908
    //   #110	-> 911
    //   #105	-> 914
    //   #114	-> 920
    //   #115	-> 923
    //   #116	-> 932
    //   #117	-> 977
    //   #120	-> 983
    //   #121	-> 992
    //   #122	-> 1001
    //   #124	-> 1004
    //   #125	-> 1013
    //   #126	-> 1037
    //   #127	-> 1045
    //   #128	-> 1066
    //   #129	-> 1086
    //   #130	-> 1100
    //   #131	-> 1111
    //   #132	-> 1120
    //   #133	-> 1123
    //   #127	-> 1126
    //   #138	-> 1132
    //   #139	-> 1135
    //   #140	-> 1144
    //   #141	-> 1178
    //   #143	-> 1206
    //   #146	-> 1209
    //   #147	-> 1236
    //   #148	-> 1268
    //   #152	-> 1271
    //   #153	-> 1280
    //   #154	-> 1298
    //   #155	-> 1307
    //   #159	-> 1310
    //   #161	-> 1338
    //   #162	-> 1347
    //   #163	-> 1371
    //   #164	-> 1379
    //   #165	-> 1400
    //   #166	-> 1420
    //   #167	-> 1434
    //   #168	-> 1465
    //   #169	-> 1499
    //   #170	-> 1502
    //   #164	-> 1505
    //   #178	-> 1511
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   60	8	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   88	29	22	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   223	37	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   307	17	22	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   387	30	22	_livEnt7	Lnet/minecraft/world/entity/LivingEntity;
    //   480	29	22	_livEnt9	Lnet/minecraft/world/entity/LivingEntity;
    //   663	20	22	_livEnt11	Lnet/minecraft/world/entity/LivingEntity;
    //   707	20	22	_livEnt12	Lnet/minecraft/world/entity/LivingEntity;
    //   852	62	24	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
    //   814	106	23	_idx	I
    //   779	141	22	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
    //   947	30	22	_livEnt22	Lnet/minecraft/world/entity/LivingEntity;
    //   1086	40	24	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
    //   1048	84	23	_idx	I
    //   1013	119	22	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
    //   1159	47	22	_livEnt29	Lnet/minecraft/world/entity/LivingEntity;
    //   1251	20	22	_livEnt32	Lnet/minecraft/world/entity/LivingEntity;
    //   1449	16	25	_plrCldCheck36	Lnet/minecraft/world/entity/player/Player;
    //   1420	85	24	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
    //   1382	129	23	_idx	I
    //   1347	164	22	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
    //   0	1514	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1514	1	x	D
    //   0	1514	3	y	D
    //   0	1514	5	z	D
    //   0	1514	7	entity	Lnet/minecraft/world/entity/Entity;
    //   0	1514	8	playerCT	D
    //   0	1514	10	playerSelect	D
    //   10	1504	12	reChange	Z
    //   13	1501	13	NUM1	D
    //   16	1498	15	NUM2	D
    //   19	1495	17	cost	D
    //   22	1492	19	NUM3	D
    //   27	1487	21	item_mainHand	Lnet/minecraft/world/item/ItemStack;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   779	141	22	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
    //   1013	119	22	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
    //   1347	164	22	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ChangeTechniqueTest2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */