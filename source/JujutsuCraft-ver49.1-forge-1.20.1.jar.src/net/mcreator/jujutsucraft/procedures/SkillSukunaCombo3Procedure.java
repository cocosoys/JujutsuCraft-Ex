package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillSukunaCombo3Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   9: astore #8
    //   11: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   14: astore #9
    //   16: aconst_null
    //   17: astore #10
    //   19: dconst_0
    //   20: dstore #11
    //   22: dconst_0
    //   23: dstore #13
    //   25: dconst_0
    //   26: dstore #15
    //   28: dconst_0
    //   29: dstore #17
    //   31: dconst_0
    //   32: dstore #19
    //   34: dconst_0
    //   35: dstore #21
    //   37: dconst_0
    //   38: dstore #23
    //   40: dconst_0
    //   41: dstore #25
    //   43: dconst_0
    //   44: dstore #27
    //   46: dconst_0
    //   47: dstore #29
    //   49: dconst_0
    //   50: dstore #31
    //   52: dconst_0
    //   53: dstore #33
    //   55: dconst_0
    //   56: dstore #35
    //   58: iconst_0
    //   59: istore #37
    //   61: iconst_0
    //   62: istore #38
    //   64: aload #7
    //   66: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   69: ldc 'cnt1'
    //   71: aload #7
    //   73: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   76: ldc 'cnt1'
    //   78: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   81: dconst_1
    //   82: dadd
    //   83: ldc2_w 10.0
    //   86: invokestatic max : (DD)D
    //   89: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   92: aload #7
    //   94: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   97: ldc 'cnt5'
    //   99: aload #7
    //   101: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   104: ldc 'cnt5'
    //   106: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   109: dconst_1
    //   110: dadd
    //   111: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   114: aload #7
    //   116: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   119: ldc 'cnt2'
    //   121: dconst_0
    //   122: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   125: aload #7
    //   127: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   130: dstore #17
    //   132: aload #7
    //   134: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   137: istore #37
    //   139: aload #7
    //   141: instanceof net/minecraft/world/entity/LivingEntity
    //   144: ifeq -> 201
    //   147: aload #7
    //   149: checkcast net/minecraft/world/entity/LivingEntity
    //   152: astore #39
    //   154: aload #39
    //   156: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   159: invokevirtual m_5776_ : ()Z
    //   162: ifne -> 201
    //   165: aload #39
    //   167: new net/minecraft/world/effect/MobEffectInstance
    //   170: dup
    //   171: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   174: invokevirtual get : ()Ljava/lang/Object;
    //   177: checkcast net/minecraft/world/effect/MobEffect
    //   180: aload #7
    //   182: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   185: ldc 'COOLDOWN_TICKS'
    //   187: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   190: d2i
    //   191: iconst_0
    //   192: iconst_0
    //   193: iconst_0
    //   194: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   197: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   200: pop
    //   201: aload #7
    //   203: instanceof net/minecraft/world/entity/Mob
    //   206: ifeq -> 224
    //   209: aload #7
    //   211: checkcast net/minecraft/world/entity/Mob
    //   214: astore #39
    //   216: aload #39
    //   218: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   221: goto -> 225
    //   224: aconst_null
    //   225: astore #10
    //   227: aload #10
    //   229: instanceof net/minecraft/world/entity/LivingEntity
    //   232: ifeq -> 266
    //   235: aload #10
    //   237: invokevirtual m_20185_ : ()D
    //   240: aload #10
    //   242: invokevirtual m_20186_ : ()D
    //   245: aload #10
    //   247: invokevirtual m_20206_ : ()F
    //   250: f2d
    //   251: ldc2_w 0.5
    //   254: dmul
    //   255: dadd
    //   256: aload #10
    //   258: invokevirtual m_20189_ : ()D
    //   261: aload #7
    //   263: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   266: aload #7
    //   268: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   271: ldc 'cnt1'
    //   273: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   276: dstore #11
    //   278: aload #7
    //   280: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   283: ldc 'skill'
    //   285: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   288: dstore #13
    //   290: aload #7
    //   292: invokevirtual m_146908_ : ()F
    //   295: ldc 90.0
    //   297: fadd
    //   298: f2d
    //   299: invokestatic toRadians : (D)D
    //   302: dstore #27
    //   304: aload #7
    //   306: invokevirtual m_146909_ : ()F
    //   309: f2d
    //   310: invokestatic toRadians : (D)D
    //   313: dstore #21
    //   315: fconst_0
    //   316: aload #7
    //   318: invokevirtual m_20205_ : ()F
    //   321: fadd
    //   322: f2d
    //   323: dstore #15
    //   325: aload #7
    //   327: invokevirtual m_20185_ : ()D
    //   330: dload #27
    //   332: invokestatic cos : (D)D
    //   335: dload #21
    //   337: invokestatic cos : (D)D
    //   340: dmul
    //   341: dload #15
    //   343: dmul
    //   344: dadd
    //   345: dstore #19
    //   347: aload #7
    //   349: invokevirtual m_20186_ : ()D
    //   352: aload #7
    //   354: invokevirtual m_20206_ : ()F
    //   357: f2d
    //   358: ldc2_w 0.75
    //   361: dmul
    //   362: dadd
    //   363: dload #21
    //   365: invokestatic sin : (D)D
    //   368: ldc2_w -1.0
    //   371: dmul
    //   372: dload #15
    //   374: dmul
    //   375: dadd
    //   376: dstore #23
    //   378: aload #7
    //   380: invokevirtual m_20189_ : ()D
    //   383: dload #27
    //   385: invokestatic sin : (D)D
    //   388: dload #21
    //   390: invokestatic cos : (D)D
    //   393: dmul
    //   394: dload #15
    //   396: dmul
    //   397: dadd
    //   398: dstore #25
    //   400: aload #7
    //   402: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   405: ldc 'cnt5'
    //   407: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   410: ldc2_w 100.0
    //   413: dcmpg
    //   414: ifgt -> 2456
    //   417: aload #7
    //   419: instanceof net/minecraft/world/entity/LivingEntity
    //   422: ifeq -> 440
    //   425: aload #7
    //   427: checkcast net/minecraft/world/entity/LivingEntity
    //   430: astore #39
    //   432: aload #39
    //   434: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   437: goto -> 443
    //   440: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   443: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   446: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   449: astore #9
    //   451: aload #7
    //   453: instanceof net/minecraft/world/entity/LivingEntity
    //   456: ifeq -> 474
    //   459: aload #7
    //   461: checkcast net/minecraft/world/entity/LivingEntity
    //   464: astore #39
    //   466: aload #39
    //   468: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   471: goto -> 477
    //   474: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   477: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   480: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   483: astore #8
    //   485: aload #7
    //   487: instanceof net/minecraft/world/entity/LivingEntity
    //   490: ifeq -> 547
    //   493: aload #7
    //   495: checkcast net/minecraft/world/entity/LivingEntity
    //   498: astore #39
    //   500: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   503: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   506: astore #40
    //   508: aload #40
    //   510: iconst_1
    //   511: invokevirtual m_41764_ : (I)V
    //   514: aload #39
    //   516: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   519: aload #40
    //   521: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   524: aload #39
    //   526: instanceof net/minecraft/world/entity/player/Player
    //   529: ifeq -> 547
    //   532: aload #39
    //   534: checkcast net/minecraft/world/entity/player/Player
    //   537: astore #41
    //   539: aload #41
    //   541: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   544: invokevirtual m_6596_ : ()V
    //   547: aload #7
    //   549: instanceof net/minecraft/world/entity/LivingEntity
    //   552: ifeq -> 609
    //   555: aload #7
    //   557: checkcast net/minecraft/world/entity/LivingEntity
    //   560: astore #39
    //   562: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   565: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   568: astore #40
    //   570: aload #40
    //   572: iconst_1
    //   573: invokevirtual m_41764_ : (I)V
    //   576: aload #39
    //   578: getstatic net/minecraft/world/InteractionHand.OFF_HAND : Lnet/minecraft/world/InteractionHand;
    //   581: aload #40
    //   583: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   586: aload #39
    //   588: instanceof net/minecraft/world/entity/player/Player
    //   591: ifeq -> 609
    //   594: aload #39
    //   596: checkcast net/minecraft/world/entity/player/Player
    //   599: astore #41
    //   601: aload #41
    //   603: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   606: invokevirtual m_6596_ : ()V
    //   609: aload #7
    //   611: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   614: ldc 'cnt5'
    //   616: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   619: dconst_1
    //   620: dcmpl
    //   621: ifne -> 1050
    //   624: aload #7
    //   626: instanceof net/minecraft/world/entity/LivingEntity
    //   629: ifeq -> 679
    //   632: aload #7
    //   634: checkcast net/minecraft/world/entity/LivingEntity
    //   637: astore #39
    //   639: aload #39
    //   641: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   644: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   647: invokevirtual get : ()Ljava/lang/Object;
    //   650: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   653: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   656: ifeq -> 679
    //   659: aload #39
    //   661: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   664: invokevirtual get : ()Ljava/lang/Object;
    //   667: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   670: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   673: ldc2_w -7.0
    //   676: invokevirtual m_22100_ : (D)V
    //   679: aload #7
    //   681: instanceof net/minecraft/world/entity/LivingEntity
    //   684: ifeq -> 734
    //   687: aload #7
    //   689: checkcast net/minecraft/world/entity/LivingEntity
    //   692: astore #39
    //   694: aload #39
    //   696: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   699: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   702: invokevirtual get : ()Ljava/lang/Object;
    //   705: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   708: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   711: ifeq -> 734
    //   714: aload #39
    //   716: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   719: invokevirtual get : ()Ljava/lang/Object;
    //   722: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   725: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   728: ldc2_w 3.0
    //   731: invokevirtual m_22100_ : (D)V
    //   734: aload_0
    //   735: aload #7
    //   737: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   740: aload #7
    //   742: invokevirtual m_146908_ : ()F
    //   745: f2d
    //   746: dstore #27
    //   748: aload #7
    //   750: invokevirtual m_146909_ : ()F
    //   753: f2d
    //   754: dstore #21
    //   756: aload #7
    //   758: astore #39
    //   760: aload #39
    //   762: dload #27
    //   764: d2f
    //   765: invokevirtual m_146922_ : (F)V
    //   768: aload #39
    //   770: fconst_0
    //   771: invokevirtual m_146926_ : (F)V
    //   774: aload #39
    //   776: aload #39
    //   778: invokevirtual m_146908_ : ()F
    //   781: invokevirtual m_5618_ : (F)V
    //   784: aload #39
    //   786: aload #39
    //   788: invokevirtual m_146908_ : ()F
    //   791: invokevirtual m_5616_ : (F)V
    //   794: aload #39
    //   796: aload #39
    //   798: invokevirtual m_146908_ : ()F
    //   801: putfield f_19859_ : F
    //   804: aload #39
    //   806: aload #39
    //   808: invokevirtual m_146909_ : ()F
    //   811: putfield f_19860_ : F
    //   814: aload #39
    //   816: instanceof net/minecraft/world/entity/LivingEntity
    //   819: ifeq -> 849
    //   822: aload #39
    //   824: checkcast net/minecraft/world/entity/LivingEntity
    //   827: astore #40
    //   829: aload #40
    //   831: aload #40
    //   833: invokevirtual m_146908_ : ()F
    //   836: putfield f_20884_ : F
    //   839: aload #40
    //   841: aload #40
    //   843: invokevirtual m_146908_ : ()F
    //   846: putfield f_20886_ : F
    //   849: aload #7
    //   851: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   854: ldc_w 'x_power'
    //   857: aload #7
    //   859: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   862: getfield f_82479_ : D
    //   865: ldc2_w -3.0
    //   868: dmul
    //   869: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   872: aload #7
    //   874: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   877: ldc_w 'y_power'
    //   880: aload #7
    //   882: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   885: getfield f_82480_ : D
    //   888: ldc2_w -3.0
    //   891: dmul
    //   892: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   895: aload #7
    //   897: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   900: ldc_w 'z_power'
    //   903: aload #7
    //   905: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   908: getfield f_82481_ : D
    //   911: ldc2_w -3.0
    //   914: dmul
    //   915: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   918: aload #7
    //   920: astore #39
    //   922: aload #39
    //   924: dload #27
    //   926: d2f
    //   927: invokevirtual m_146922_ : (F)V
    //   930: aload #39
    //   932: dload #21
    //   934: d2f
    //   935: invokevirtual m_146926_ : (F)V
    //   938: aload #39
    //   940: aload #39
    //   942: invokevirtual m_146908_ : ()F
    //   945: invokevirtual m_5618_ : (F)V
    //   948: aload #39
    //   950: aload #39
    //   952: invokevirtual m_146908_ : ()F
    //   955: invokevirtual m_5616_ : (F)V
    //   958: aload #39
    //   960: aload #39
    //   962: invokevirtual m_146908_ : ()F
    //   965: putfield f_19859_ : F
    //   968: aload #39
    //   970: aload #39
    //   972: invokevirtual m_146909_ : ()F
    //   975: putfield f_19860_ : F
    //   978: aload #39
    //   980: instanceof net/minecraft/world/entity/LivingEntity
    //   983: ifeq -> 1013
    //   986: aload #39
    //   988: checkcast net/minecraft/world/entity/LivingEntity
    //   991: astore #40
    //   993: aload #40
    //   995: aload #40
    //   997: invokevirtual m_146908_ : ()F
    //   1000: putfield f_20884_ : F
    //   1003: aload #40
    //   1005: aload #40
    //   1007: invokevirtual m_146908_ : ()F
    //   1010: putfield f_20886_ : F
    //   1013: aload #7
    //   1015: new net/minecraft/world/phys/Vec3
    //   1018: dup
    //   1019: aload #7
    //   1021: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1024: ldc_w 'x_power'
    //   1027: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1030: ldc2_w 0.5
    //   1033: aload #7
    //   1035: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1038: ldc_w 'z_power'
    //   1041: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1044: invokespecial <init> : (DDD)V
    //   1047: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1050: aload #7
    //   1052: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1055: ldc 'cnt5'
    //   1057: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1060: ldc2_w 6.0
    //   1063: dcmpl
    //   1064: iflt -> 2299
    //   1067: aload #7
    //   1069: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1072: ldc 'cnt5'
    //   1074: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1077: ldc2_w 10.0
    //   1080: dcmpg
    //   1081: ifgt -> 2273
    //   1084: aload #7
    //   1086: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   1089: ifeq -> 2244
    //   1092: aload #7
    //   1094: instanceof net/minecraft/world/entity/LivingEntity
    //   1097: ifeq -> 1140
    //   1100: aload #7
    //   1102: checkcast net/minecraft/world/entity/LivingEntity
    //   1105: astore #39
    //   1107: aload #39
    //   1109: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1112: invokevirtual m_5776_ : ()Z
    //   1115: ifne -> 1140
    //   1118: aload #39
    //   1120: new net/minecraft/world/effect/MobEffectInstance
    //   1123: dup
    //   1124: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1127: bipush #10
    //   1129: bipush #9
    //   1131: iconst_0
    //   1132: iconst_0
    //   1133: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1136: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1139: pop
    //   1140: aload #7
    //   1142: invokevirtual m_146908_ : ()F
    //   1145: f2d
    //   1146: dstore #33
    //   1148: aload #7
    //   1150: invokevirtual m_146909_ : ()F
    //   1153: f2d
    //   1154: dstore #35
    //   1156: aload #7
    //   1158: astore #39
    //   1160: aload #39
    //   1162: dload #33
    //   1164: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1167: ldc2_w -11.25
    //   1170: ldc2_w 11.25
    //   1173: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1176: dadd
    //   1177: d2f
    //   1178: invokevirtual m_146922_ : (F)V
    //   1181: aload #39
    //   1183: dload #35
    //   1185: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1188: ldc2_w -11.25
    //   1191: ldc2_w 11.25
    //   1194: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1197: dadd
    //   1198: d2f
    //   1199: invokevirtual m_146926_ : (F)V
    //   1202: aload #39
    //   1204: aload #39
    //   1206: invokevirtual m_146908_ : ()F
    //   1209: invokevirtual m_5618_ : (F)V
    //   1212: aload #39
    //   1214: aload #39
    //   1216: invokevirtual m_146908_ : ()F
    //   1219: invokevirtual m_5616_ : (F)V
    //   1222: aload #39
    //   1224: aload #39
    //   1226: invokevirtual m_146908_ : ()F
    //   1229: putfield f_19859_ : F
    //   1232: aload #39
    //   1234: aload #39
    //   1236: invokevirtual m_146909_ : ()F
    //   1239: putfield f_19860_ : F
    //   1242: aload #39
    //   1244: instanceof net/minecraft/world/entity/LivingEntity
    //   1247: ifeq -> 1277
    //   1250: aload #39
    //   1252: checkcast net/minecraft/world/entity/LivingEntity
    //   1255: astore #40
    //   1257: aload #40
    //   1259: aload #40
    //   1261: invokevirtual m_146908_ : ()F
    //   1264: putfield f_20884_ : F
    //   1267: aload #40
    //   1269: aload #40
    //   1271: invokevirtual m_146908_ : ()F
    //   1274: putfield f_20886_ : F
    //   1277: aload_0
    //   1278: instanceof net/minecraft/world/level/Level
    //   1281: ifeq -> 1376
    //   1284: aload_0
    //   1285: checkcast net/minecraft/world/level/Level
    //   1288: astore #39
    //   1290: aload #39
    //   1292: invokevirtual m_5776_ : ()Z
    //   1295: ifne -> 1340
    //   1298: aload #39
    //   1300: aconst_null
    //   1301: dload_1
    //   1302: dload_3
    //   1303: dload #5
    //   1305: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1308: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1311: new net/minecraft/resources/ResourceLocation
    //   1314: dup
    //   1315: ldc_w 'jujutsucraft:sword_sweep'
    //   1318: invokespecial <init> : (Ljava/lang/String;)V
    //   1321: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1326: checkcast net/minecraft/sounds/SoundEvent
    //   1329: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1332: fconst_2
    //   1333: fconst_2
    //   1334: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1337: goto -> 1376
    //   1340: aload #39
    //   1342: dload_1
    //   1343: dload_3
    //   1344: dload #5
    //   1346: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1349: new net/minecraft/resources/ResourceLocation
    //   1352: dup
    //   1353: ldc_w 'jujutsucraft:sword_sweep'
    //   1356: invokespecial <init> : (Ljava/lang/String;)V
    //   1359: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1364: checkcast net/minecraft/sounds/SoundEvent
    //   1367: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1370: fconst_2
    //   1371: fconst_2
    //   1372: iconst_0
    //   1373: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1376: aload #7
    //   1378: invokevirtual m_146908_ : ()F
    //   1381: ldc 90.0
    //   1383: fadd
    //   1384: f2d
    //   1385: invokestatic toRadians : (D)D
    //   1388: dstore #27
    //   1390: aload #7
    //   1392: invokevirtual m_146909_ : ()F
    //   1395: f2d
    //   1396: invokestatic toRadians : (D)D
    //   1399: dstore #21
    //   1401: ldc2_w 0.5
    //   1404: aload #7
    //   1406: invokevirtual m_20205_ : ()F
    //   1409: f2d
    //   1410: dmul
    //   1411: dstore #15
    //   1413: aload #7
    //   1415: invokevirtual m_20185_ : ()D
    //   1418: dload #27
    //   1420: invokestatic cos : (D)D
    //   1423: dload #21
    //   1425: invokestatic cos : (D)D
    //   1428: dmul
    //   1429: dload #15
    //   1431: dmul
    //   1432: dadd
    //   1433: dstore #19
    //   1435: aload #7
    //   1437: invokevirtual m_20186_ : ()D
    //   1440: aload #7
    //   1442: invokevirtual m_20206_ : ()F
    //   1445: f2d
    //   1446: ldc2_w 0.75
    //   1449: dmul
    //   1450: dadd
    //   1451: dload #21
    //   1453: invokestatic sin : (D)D
    //   1456: ldc2_w -1.0
    //   1459: dmul
    //   1460: dload #15
    //   1462: dmul
    //   1463: dadd
    //   1464: dstore #23
    //   1466: aload #7
    //   1468: invokevirtual m_20189_ : ()D
    //   1471: dload #27
    //   1473: invokestatic sin : (D)D
    //   1476: dload #21
    //   1478: invokestatic cos : (D)D
    //   1481: dmul
    //   1482: dload #15
    //   1484: dmul
    //   1485: dadd
    //   1486: dstore #25
    //   1488: bipush #30
    //   1490: aload #7
    //   1492: instanceof net/minecraft/world/entity/LivingEntity
    //   1495: ifeq -> 1530
    //   1498: aload #7
    //   1500: checkcast net/minecraft/world/entity/LivingEntity
    //   1503: astore #39
    //   1505: aload #39
    //   1507: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1510: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1513: ifeq -> 1530
    //   1516: aload #39
    //   1518: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1521: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1524: invokevirtual m_19564_ : ()I
    //   1527: goto -> 1531
    //   1530: iconst_0
    //   1531: bipush #7
    //   1533: imul
    //   1534: iadd
    //   1535: i2d
    //   1536: dstore #31
    //   1538: ldc2_w 0.5
    //   1541: aload #7
    //   1543: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1546: dmul
    //   1547: dstore #29
    //   1549: aload_0
    //   1550: instanceof net/minecraft/server/level/ServerLevel
    //   1553: ifeq -> 2146
    //   1556: aload_0
    //   1557: checkcast net/minecraft/server/level/ServerLevel
    //   1560: astore #39
    //   1562: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.PROJECTILE_SLASH : Lnet/minecraftforge/registries/RegistryObject;
    //   1565: invokevirtual get : ()Ljava/lang/Object;
    //   1568: checkcast net/minecraft/world/entity/EntityType
    //   1571: aload #39
    //   1573: aconst_null
    //   1574: aconst_null
    //   1575: dload #19
    //   1577: dload #23
    //   1579: dload #25
    //   1581: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1584: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1587: iconst_0
    //   1588: iconst_0
    //   1589: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1592: astore #40
    //   1594: aload #40
    //   1596: ifnull -> 2146
    //   1599: aload #40
    //   1601: aload_0
    //   1602: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1607: invokeinterface m_188501_ : ()F
    //   1612: ldc_w 360.0
    //   1615: fmul
    //   1616: invokevirtual m_146922_ : (F)V
    //   1619: aload #7
    //   1621: aload #40
    //   1623: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1626: aload #40
    //   1628: astore #41
    //   1630: aload #41
    //   1632: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1635: invokevirtual m_5776_ : ()Z
    //   1638: ifne -> 1733
    //   1641: aload #41
    //   1643: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1646: ifnull -> 1733
    //   1649: aload #41
    //   1651: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1654: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1657: new net/minecraft/commands/CommandSourceStack
    //   1660: dup
    //   1661: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1664: aload #41
    //   1666: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1669: aload #41
    //   1671: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1674: aload #41
    //   1676: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1679: instanceof net/minecraft/server/level/ServerLevel
    //   1682: ifeq -> 1696
    //   1685: aload #41
    //   1687: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1690: checkcast net/minecraft/server/level/ServerLevel
    //   1693: goto -> 1697
    //   1696: aconst_null
    //   1697: iconst_4
    //   1698: aload #41
    //   1700: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1703: invokeinterface getString : ()Ljava/lang/String;
    //   1708: aload #41
    //   1710: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1713: aload #41
    //   1715: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1718: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1721: aload #41
    //   1723: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1726: ldc_w 'data merge entity @s {NoAI:1b}'
    //   1729: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1732: pop
    //   1733: aload #40
    //   1735: astore #41
    //   1737: aload #41
    //   1739: aload #7
    //   1741: invokevirtual m_146908_ : ()F
    //   1744: invokevirtual m_146922_ : (F)V
    //   1747: aload #41
    //   1749: aload #7
    //   1751: invokevirtual m_146909_ : ()F
    //   1754: invokevirtual m_146926_ : (F)V
    //   1757: aload #41
    //   1759: aload #41
    //   1761: invokevirtual m_146908_ : ()F
    //   1764: invokevirtual m_5618_ : (F)V
    //   1767: aload #41
    //   1769: aload #41
    //   1771: invokevirtual m_146908_ : ()F
    //   1774: invokevirtual m_5616_ : (F)V
    //   1777: aload #41
    //   1779: aload #41
    //   1781: invokevirtual m_146908_ : ()F
    //   1784: putfield f_19859_ : F
    //   1787: aload #41
    //   1789: aload #41
    //   1791: invokevirtual m_146909_ : ()F
    //   1794: putfield f_19860_ : F
    //   1797: aload #41
    //   1799: instanceof net/minecraft/world/entity/LivingEntity
    //   1802: ifeq -> 1832
    //   1805: aload #41
    //   1807: checkcast net/minecraft/world/entity/LivingEntity
    //   1810: astore #42
    //   1812: aload #42
    //   1814: aload #42
    //   1816: invokevirtual m_146908_ : ()F
    //   1819: putfield f_20884_ : F
    //   1822: aload #42
    //   1824: aload #42
    //   1826: invokevirtual m_146908_ : ()F
    //   1829: putfield f_20886_ : F
    //   1832: aload #40
    //   1834: instanceof net/minecraft/world/entity/LivingEntity
    //   1837: ifeq -> 1874
    //   1840: aload #40
    //   1842: checkcast net/minecraft/world/entity/LivingEntity
    //   1845: astore #41
    //   1847: aload #41
    //   1849: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1852: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1855: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1858: ifeq -> 1874
    //   1861: aload #41
    //   1863: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1866: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1869: dload #31
    //   1871: invokevirtual m_22100_ : (D)V
    //   1874: aload #40
    //   1876: instanceof net/minecraft/world/entity/LivingEntity
    //   1879: ifeq -> 1897
    //   1882: aload #40
    //   1884: checkcast net/minecraft/world/entity/LivingEntity
    //   1887: astore #41
    //   1889: aload #41
    //   1891: dload #31
    //   1893: d2f
    //   1894: invokevirtual m_21153_ : (F)V
    //   1897: aload #40
    //   1899: instanceof net/minecraft/world/entity/LivingEntity
    //   1902: ifeq -> 1951
    //   1905: aload #40
    //   1907: checkcast net/minecraft/world/entity/LivingEntity
    //   1910: astore #41
    //   1912: aload #41
    //   1914: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1917: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1920: invokevirtual get : ()Ljava/lang/Object;
    //   1923: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1926: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1929: ifeq -> 1951
    //   1932: aload #41
    //   1934: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1937: invokevirtual get : ()Ljava/lang/Object;
    //   1940: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1943: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1946: dload #29
    //   1948: invokevirtual m_22100_ : (D)V
    //   1951: aload #40
    //   1953: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1956: ldc_w 'size'
    //   1959: dload #29
    //   1961: ldc2_w 5.0
    //   1964: dmul
    //   1965: dconst_1
    //   1966: ldc2_w 0.5
    //   1969: aload #7
    //   1971: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1974: ldc_w 'cnt6'
    //   1977: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1980: dmul
    //   1981: dadd
    //   1982: dmul
    //   1983: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1986: aload #40
    //   1988: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1991: ldc_w 'cnt6'
    //   1994: dconst_1
    //   1995: aload #7
    //   1997: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2000: ldc 'cnt5'
    //   2002: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2005: ldc2_w 0.05
    //   2008: dmul
    //   2009: dadd
    //   2010: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2013: aload #40
    //   2015: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2018: ldc_w 'x_power'
    //   2021: aload #7
    //   2023: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2026: getfield f_82479_ : D
    //   2029: ldc2_w 9.0
    //   2032: dmul
    //   2033: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2036: aload #40
    //   2038: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2041: ldc_w 'y_power'
    //   2044: aload #7
    //   2046: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2049: getfield f_82480_ : D
    //   2052: ldc2_w 9.0
    //   2055: dmul
    //   2056: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2059: aload #40
    //   2061: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2064: ldc_w 'z_power'
    //   2067: aload #7
    //   2069: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2072: getfield f_82481_ : D
    //   2075: ldc2_w 9.0
    //   2078: dmul
    //   2079: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2082: aload #40
    //   2084: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2087: ldc 'skill'
    //   2089: ldc2_w 105.0
    //   2092: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2095: aload #40
    //   2097: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2100: ldc 'COOLDOWN_TICKS'
    //   2102: ldc2_w 50.0
    //   2105: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2108: aload #40
    //   2110: instanceof net/mcreator/jujutsucraft/entity/ProjectileSlashEntity
    //   2113: ifeq -> 2138
    //   2116: aload #40
    //   2118: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2121: iconst_1
    //   2122: iconst_5
    //   2123: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
    //   2126: i2f
    //   2127: invokestatic round : (F)I
    //   2130: <illegal opcode> makeConcatWithConstants : (I)Ljava/lang/String;
    //   2135: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   2138: aload #39
    //   2140: aload #40
    //   2142: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2145: pop
    //   2146: aload #7
    //   2148: astore #39
    //   2150: aload #39
    //   2152: dload #33
    //   2154: d2f
    //   2155: invokevirtual m_146922_ : (F)V
    //   2158: aload #39
    //   2160: dload #35
    //   2162: d2f
    //   2163: invokevirtual m_146926_ : (F)V
    //   2166: aload #39
    //   2168: aload #39
    //   2170: invokevirtual m_146908_ : ()F
    //   2173: invokevirtual m_5618_ : (F)V
    //   2176: aload #39
    //   2178: aload #39
    //   2180: invokevirtual m_146908_ : ()F
    //   2183: invokevirtual m_5616_ : (F)V
    //   2186: aload #39
    //   2188: aload #39
    //   2190: invokevirtual m_146908_ : ()F
    //   2193: putfield f_19859_ : F
    //   2196: aload #39
    //   2198: aload #39
    //   2200: invokevirtual m_146909_ : ()F
    //   2203: putfield f_19860_ : F
    //   2206: aload #39
    //   2208: instanceof net/minecraft/world/entity/LivingEntity
    //   2211: ifeq -> 2241
    //   2214: aload #39
    //   2216: checkcast net/minecraft/world/entity/LivingEntity
    //   2219: astore #40
    //   2221: aload #40
    //   2223: aload #40
    //   2225: invokevirtual m_146908_ : ()F
    //   2228: putfield f_20884_ : F
    //   2231: aload #40
    //   2233: aload #40
    //   2235: invokevirtual m_146908_ : ()F
    //   2238: putfield f_20886_ : F
    //   2241: goto -> 2299
    //   2244: aload #7
    //   2246: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2249: ldc 'cnt5'
    //   2251: aload #7
    //   2253: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2256: ldc 'cnt5'
    //   2258: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2261: ldc2_w 100.0
    //   2264: invokestatic max : (DD)D
    //   2267: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2270: goto -> 2299
    //   2273: aload #7
    //   2275: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2278: ldc 'cnt5'
    //   2280: aload #7
    //   2282: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2285: ldc 'cnt5'
    //   2287: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2290: ldc2_w 100.0
    //   2293: invokestatic max : (DD)D
    //   2296: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2299: aload #7
    //   2301: instanceof net/minecraft/world/entity/LivingEntity
    //   2304: ifeq -> 2364
    //   2307: aload #7
    //   2309: checkcast net/minecraft/world/entity/LivingEntity
    //   2312: astore #39
    //   2314: aload #9
    //   2316: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2319: astore #40
    //   2321: aload #40
    //   2323: aload #9
    //   2325: invokevirtual m_41613_ : ()I
    //   2328: invokevirtual m_41764_ : (I)V
    //   2331: aload #39
    //   2333: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   2336: aload #40
    //   2338: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   2341: aload #39
    //   2343: instanceof net/minecraft/world/entity/player/Player
    //   2346: ifeq -> 2364
    //   2349: aload #39
    //   2351: checkcast net/minecraft/world/entity/player/Player
    //   2354: astore #41
    //   2356: aload #41
    //   2358: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   2361: invokevirtual m_6596_ : ()V
    //   2364: aload #7
    //   2366: instanceof net/minecraft/world/entity/LivingEntity
    //   2369: ifeq -> 2429
    //   2372: aload #7
    //   2374: checkcast net/minecraft/world/entity/LivingEntity
    //   2377: astore #39
    //   2379: aload #8
    //   2381: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2384: astore #40
    //   2386: aload #40
    //   2388: aload #8
    //   2390: invokevirtual m_41613_ : ()I
    //   2393: invokevirtual m_41764_ : (I)V
    //   2396: aload #39
    //   2398: getstatic net/minecraft/world/InteractionHand.OFF_HAND : Lnet/minecraft/world/InteractionHand;
    //   2401: aload #40
    //   2403: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   2406: aload #39
    //   2408: instanceof net/minecraft/world/entity/player/Player
    //   2411: ifeq -> 2429
    //   2414: aload #39
    //   2416: checkcast net/minecraft/world/entity/player/Player
    //   2419: astore #41
    //   2421: aload #41
    //   2423: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   2426: invokevirtual m_6596_ : ()V
    //   2429: aload #7
    //   2431: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2434: ldc 'cnt1'
    //   2436: dload #11
    //   2438: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2441: aload #7
    //   2443: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2446: ldc 'skill'
    //   2448: dload #13
    //   2450: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2453: goto -> 2484
    //   2456: aload #7
    //   2458: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2461: ldc 'cnt5'
    //   2463: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2466: ldc2_w 110.0
    //   2469: dcmpl
    //   2470: ifle -> 2484
    //   2473: aload #7
    //   2475: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2478: ldc 'skill'
    //   2480: dconst_0
    //   2481: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2484: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #34	-> 0
    //   #35	-> 5
    //   #36	-> 6
    //   #37	-> 11
    //   #38	-> 16
    //   #39	-> 19
    //   #40	-> 22
    //   #41	-> 25
    //   #42	-> 28
    //   #43	-> 31
    //   #44	-> 34
    //   #45	-> 37
    //   #46	-> 40
    //   #47	-> 43
    //   #48	-> 46
    //   #49	-> 49
    //   #50	-> 52
    //   #51	-> 55
    //   #52	-> 58
    //   #53	-> 61
    //   #54	-> 64
    //   #55	-> 92
    //   #56	-> 114
    //   #57	-> 125
    //   #58	-> 132
    //   #59	-> 139
    //   #60	-> 165
    //   #61	-> 201
    //   #62	-> 227
    //   #63	-> 235
    //   #65	-> 266
    //   #66	-> 278
    //   #67	-> 290
    //   #68	-> 304
    //   #69	-> 315
    //   #70	-> 325
    //   #71	-> 347
    //   #72	-> 378
    //   #73	-> 400
    //   #75	-> 417
    //   #76	-> 451
    //   #77	-> 485
    //   #78	-> 500
    //   #79	-> 508
    //   #80	-> 514
    //   #81	-> 524
    //   #82	-> 539
    //   #84	-> 547
    //   #85	-> 562
    //   #86	-> 570
    //   #87	-> 576
    //   #88	-> 586
    //   #89	-> 601
    //   #92	-> 609
    //   #93	-> 624
    //   #94	-> 659
    //   #95	-> 679
    //   #96	-> 714
    //   #97	-> 734
    //   #98	-> 740
    //   #99	-> 748
    //   #101	-> 756
    //   #102	-> 760
    //   #103	-> 768
    //   #104	-> 774
    //   #105	-> 784
    //   #106	-> 794
    //   #107	-> 804
    //   #108	-> 814
    //   #109	-> 829
    //   #110	-> 839
    //   #113	-> 849
    //   #114	-> 872
    //   #115	-> 895
    //   #117	-> 918
    //   #118	-> 922
    //   #119	-> 930
    //   #120	-> 938
    //   #121	-> 948
    //   #122	-> 958
    //   #123	-> 968
    //   #124	-> 978
    //   #125	-> 993
    //   #126	-> 1003
    //   #129	-> 1013
    //   #131	-> 1050
    //   #132	-> 1067
    //   #133	-> 1084
    //   #134	-> 1092
    //   #135	-> 1118
    //   #136	-> 1140
    //   #137	-> 1148
    //   #139	-> 1156
    //   #140	-> 1160
    //   #141	-> 1181
    //   #142	-> 1202
    //   #143	-> 1212
    //   #144	-> 1222
    //   #145	-> 1232
    //   #146	-> 1242
    //   #147	-> 1257
    //   #148	-> 1267
    //   #151	-> 1277
    //   #152	-> 1290
    //   #153	-> 1298
    //   #155	-> 1340
    //   #158	-> 1376
    //   #159	-> 1390
    //   #160	-> 1401
    //   #161	-> 1413
    //   #162	-> 1435
    //   #163	-> 1466
    //   #164	-> 1488
    //   #165	-> 1538
    //   #166	-> 1549
    //   #167	-> 1562
    //   #168	-> 1594
    //   #169	-> 1599
    //   #170	-> 1619
    //   #172	-> 1626
    //   #173	-> 1630
    //   #174	-> 1649
    //   #175	-> 1674
    //   #174	-> 1729
    //   #179	-> 1733
    //   #180	-> 1737
    //   #181	-> 1747
    //   #182	-> 1757
    //   #183	-> 1767
    //   #184	-> 1777
    //   #185	-> 1787
    //   #186	-> 1797
    //   #187	-> 1812
    //   #188	-> 1822
    //   #191	-> 1832
    //   #192	-> 1861
    //   #193	-> 1874
    //   #194	-> 1889
    //   #195	-> 1897
    //   #196	-> 1932
    //   #197	-> 1951
    //   #198	-> 1986
    //   #199	-> 2013
    //   #200	-> 2036
    //   #201	-> 2059
    //   #202	-> 2082
    //   #203	-> 2095
    //   #204	-> 2108
    //   #205	-> 2116
    //   #207	-> 2138
    //   #211	-> 2146
    //   #212	-> 2150
    //   #213	-> 2158
    //   #214	-> 2166
    //   #215	-> 2176
    //   #216	-> 2186
    //   #217	-> 2196
    //   #218	-> 2206
    //   #219	-> 2221
    //   #220	-> 2231
    //   #222	-> 2241
    //   #224	-> 2244
    //   #227	-> 2273
    //   #231	-> 2299
    //   #232	-> 2314
    //   #233	-> 2321
    //   #234	-> 2331
    //   #235	-> 2341
    //   #236	-> 2356
    //   #238	-> 2364
    //   #239	-> 2379
    //   #240	-> 2386
    //   #241	-> 2396
    //   #242	-> 2406
    //   #243	-> 2421
    //   #246	-> 2429
    //   #247	-> 2441
    //   #249	-> 2456
    //   #250	-> 2473
    //   #253	-> 2484
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   154	47	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   216	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   432	8	39	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   466	8	39	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   539	8	41	_player	Lnet/minecraft/world/entity/player/Player;
    //   508	39	40	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   500	47	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   601	8	41	_player	Lnet/minecraft/world/entity/player/Player;
    //   570	39	40	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   562	47	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   639	40	39	_livingEntity32	Lnet/minecraft/world/entity/LivingEntity;
    //   694	40	39	_livingEntity33	Lnet/minecraft/world/entity/LivingEntity;
    //   829	20	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   760	89	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   993	20	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   922	91	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   1107	33	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1257	20	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1160	117	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   1290	86	39	_level	Lnet/minecraft/world/level/Level;
    //   1505	25	39	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1630	103	41	_ent	Lnet/minecraft/world/entity/Entity;
    //   1812	20	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1737	95	41	_ent	Lnet/minecraft/world/entity/Entity;
    //   1847	27	41	_livingEntity72	Lnet/minecraft/world/entity/LivingEntity;
    //   1889	8	41	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1912	39	41	_livingEntity76	Lnet/minecraft/world/entity/LivingEntity;
    //   1594	552	40	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1562	584	39	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2221	20	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2150	91	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   2356	8	41	_player	Lnet/minecraft/world/entity/player/Player;
    //   2321	43	40	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   2314	50	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2421	8	41	_player	Lnet/minecraft/world/entity/player/Player;
    //   2386	43	40	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   2379	50	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	2485	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2485	1	x	D
    //   0	2485	3	y	D
    //   0	2485	5	z	D
    //   0	2485	7	entity	Lnet/minecraft/world/entity/Entity;
    //   11	2474	8	item_b	Lnet/minecraft/world/item/ItemStack;
    //   16	2469	9	item_a	Lnet/minecraft/world/item/ItemStack;
    //   19	2466	10	target_entity	Lnet/minecraft/world/entity/Entity;
    //   22	2463	11	old_cnt1	D
    //   25	2460	13	old_skill	D
    //   28	2457	15	distance	D
    //   31	2454	17	range	D
    //   34	2451	19	x_pos	D
    //   37	2448	21	pitch	D
    //   40	2445	23	y_pos	D
    //   43	2442	25	z_pos	D
    //   46	2439	27	yaw	D
    //   49	2436	29	size	D
    //   52	2433	31	HP	D
    //   55	2430	33	yaw1	D
    //   58	2427	35	pitch1	D
    //   61	2424	37	sword	Z
    //   64	2421	38	vertical	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillSukunaCombo3Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */