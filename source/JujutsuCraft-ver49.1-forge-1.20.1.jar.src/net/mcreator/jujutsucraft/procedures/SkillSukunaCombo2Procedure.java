package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillSukunaCombo2Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   9: astore #8
    //   11: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   14: astore #9
    //   16: dconst_0
    //   17: dstore #10
    //   19: dconst_0
    //   20: dstore #12
    //   22: dconst_0
    //   23: dstore #14
    //   25: dconst_0
    //   26: dstore #16
    //   28: dconst_0
    //   29: dstore #18
    //   31: dconst_0
    //   32: dstore #20
    //   34: dconst_0
    //   35: dstore #22
    //   37: dconst_0
    //   38: dstore #24
    //   40: dconst_0
    //   41: dstore #26
    //   43: dconst_0
    //   44: dstore #28
    //   46: dconst_0
    //   47: dstore #30
    //   49: aconst_null
    //   50: astore #32
    //   52: iconst_0
    //   53: istore #33
    //   55: iconst_0
    //   56: istore #34
    //   58: aload #7
    //   60: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   63: ldc 'cnt1'
    //   65: aload #7
    //   67: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   70: ldc 'cnt1'
    //   72: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   75: dconst_1
    //   76: dadd
    //   77: ldc2_w 10.0
    //   80: invokestatic max : (DD)D
    //   83: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   86: aload #7
    //   88: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   91: ldc 'cnt5'
    //   93: aload #7
    //   95: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   98: ldc 'cnt5'
    //   100: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   103: dconst_1
    //   104: dadd
    //   105: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   108: aload #7
    //   110: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   113: ldc 'cnt2'
    //   115: dconst_0
    //   116: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   119: aload #7
    //   121: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   124: dstore #16
    //   126: aload #7
    //   128: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   131: istore #33
    //   133: aload #7
    //   135: instanceof net/minecraft/world/entity/LivingEntity
    //   138: ifeq -> 179
    //   141: aload #7
    //   143: checkcast net/minecraft/world/entity/LivingEntity
    //   146: astore #35
    //   148: aload #35
    //   150: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   153: invokevirtual m_5776_ : ()Z
    //   156: ifne -> 179
    //   159: aload #35
    //   161: new net/minecraft/world/effect/MobEffectInstance
    //   164: dup
    //   165: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   168: iconst_2
    //   169: iconst_2
    //   170: iconst_0
    //   171: iconst_0
    //   172: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   175: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   178: pop
    //   179: aload #7
    //   181: instanceof net/minecraft/world/entity/LivingEntity
    //   184: ifeq -> 241
    //   187: aload #7
    //   189: checkcast net/minecraft/world/entity/LivingEntity
    //   192: astore #35
    //   194: aload #35
    //   196: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   199: invokevirtual m_5776_ : ()Z
    //   202: ifne -> 241
    //   205: aload #35
    //   207: new net/minecraft/world/effect/MobEffectInstance
    //   210: dup
    //   211: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   214: invokevirtual get : ()Ljava/lang/Object;
    //   217: checkcast net/minecraft/world/effect/MobEffect
    //   220: aload #7
    //   222: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   225: ldc 'COOLDOWN_TICKS'
    //   227: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   230: d2i
    //   231: iconst_0
    //   232: iconst_0
    //   233: iconst_0
    //   234: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   237: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   240: pop
    //   241: aload #7
    //   243: new net/minecraft/world/phys/Vec3
    //   246: dup
    //   247: aload #7
    //   249: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   252: invokevirtual m_7096_ : ()D
    //   255: ldc2_w 0.5
    //   258: dmul
    //   259: aload #7
    //   261: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   264: invokevirtual m_7098_ : ()D
    //   267: ldc2_w 0.5
    //   270: dmul
    //   271: aload #7
    //   273: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   276: invokevirtual m_7098_ : ()D
    //   279: ldc2_w 0.1
    //   282: invokestatic min : (DD)D
    //   285: invokestatic min : (DD)D
    //   288: aload #7
    //   290: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   293: invokevirtual m_7094_ : ()D
    //   296: ldc2_w 0.5
    //   299: dmul
    //   300: invokespecial <init> : (DDD)V
    //   303: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   306: aload #7
    //   308: instanceof net/minecraft/world/entity/Mob
    //   311: ifeq -> 329
    //   314: aload #7
    //   316: checkcast net/minecraft/world/entity/Mob
    //   319: astore #35
    //   321: aload #35
    //   323: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   326: goto -> 330
    //   329: aconst_null
    //   330: astore #32
    //   332: aload #32
    //   334: instanceof net/minecraft/world/entity/LivingEntity
    //   337: ifeq -> 371
    //   340: aload #32
    //   342: invokevirtual m_20185_ : ()D
    //   345: aload #32
    //   347: invokevirtual m_20186_ : ()D
    //   350: aload #32
    //   352: invokevirtual m_20206_ : ()F
    //   355: f2d
    //   356: ldc2_w 0.5
    //   359: dmul
    //   360: dadd
    //   361: aload #32
    //   363: invokevirtual m_20189_ : ()D
    //   366: aload #7
    //   368: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   371: aload #7
    //   373: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   376: ldc 'cnt1'
    //   378: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   381: dstore #10
    //   383: aload #7
    //   385: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   388: ldc 'skill'
    //   390: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   393: dstore #12
    //   395: aload #7
    //   397: invokevirtual m_146908_ : ()F
    //   400: ldc 90.0
    //   402: fadd
    //   403: f2d
    //   404: invokestatic toRadians : (D)D
    //   407: dstore #26
    //   409: aload #7
    //   411: invokevirtual m_146909_ : ()F
    //   414: f2d
    //   415: invokestatic toRadians : (D)D
    //   418: dstore #20
    //   420: fconst_0
    //   421: aload #7
    //   423: invokevirtual m_20205_ : ()F
    //   426: fadd
    //   427: f2d
    //   428: dstore #14
    //   430: aload #7
    //   432: invokevirtual m_20185_ : ()D
    //   435: dload #26
    //   437: invokestatic cos : (D)D
    //   440: dload #20
    //   442: invokestatic cos : (D)D
    //   445: dmul
    //   446: dload #14
    //   448: dmul
    //   449: dadd
    //   450: dstore #18
    //   452: aload #7
    //   454: invokevirtual m_20186_ : ()D
    //   457: aload #7
    //   459: invokevirtual m_20206_ : ()F
    //   462: f2d
    //   463: ldc2_w 0.75
    //   466: dmul
    //   467: dadd
    //   468: dload #20
    //   470: invokestatic sin : (D)D
    //   473: ldc2_w -1.0
    //   476: dmul
    //   477: dload #14
    //   479: dmul
    //   480: dadd
    //   481: dstore #22
    //   483: aload #7
    //   485: invokevirtual m_20189_ : ()D
    //   488: dload #26
    //   490: invokestatic sin : (D)D
    //   493: dload #20
    //   495: invokestatic cos : (D)D
    //   498: dmul
    //   499: dload #14
    //   501: dmul
    //   502: dadd
    //   503: dstore #24
    //   505: aload #7
    //   507: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   510: ldc 'cnt5'
    //   512: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   515: ldc2_w 100.0
    //   518: dcmpg
    //   519: ifgt -> 2480
    //   522: aload #7
    //   524: instanceof net/minecraft/world/entity/LivingEntity
    //   527: ifeq -> 545
    //   530: aload #7
    //   532: checkcast net/minecraft/world/entity/LivingEntity
    //   535: astore #35
    //   537: aload #35
    //   539: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   542: goto -> 548
    //   545: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   548: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   551: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   554: astore #9
    //   556: aload #7
    //   558: instanceof net/minecraft/world/entity/LivingEntity
    //   561: ifeq -> 579
    //   564: aload #7
    //   566: checkcast net/minecraft/world/entity/LivingEntity
    //   569: astore #35
    //   571: aload #35
    //   573: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   576: goto -> 582
    //   579: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   582: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   585: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   588: astore #8
    //   590: aload #7
    //   592: instanceof net/minecraft/world/entity/LivingEntity
    //   595: ifeq -> 652
    //   598: aload #7
    //   600: checkcast net/minecraft/world/entity/LivingEntity
    //   603: astore #35
    //   605: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   608: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   611: astore #36
    //   613: aload #36
    //   615: iconst_1
    //   616: invokevirtual m_41764_ : (I)V
    //   619: aload #35
    //   621: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   624: aload #36
    //   626: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   629: aload #35
    //   631: instanceof net/minecraft/world/entity/player/Player
    //   634: ifeq -> 652
    //   637: aload #35
    //   639: checkcast net/minecraft/world/entity/player/Player
    //   642: astore #37
    //   644: aload #37
    //   646: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   649: invokevirtual m_6596_ : ()V
    //   652: aload #7
    //   654: instanceof net/minecraft/world/entity/LivingEntity
    //   657: ifeq -> 714
    //   660: aload #7
    //   662: checkcast net/minecraft/world/entity/LivingEntity
    //   665: astore #35
    //   667: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   670: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   673: astore #36
    //   675: aload #36
    //   677: iconst_1
    //   678: invokevirtual m_41764_ : (I)V
    //   681: aload #35
    //   683: getstatic net/minecraft/world/InteractionHand.OFF_HAND : Lnet/minecraft/world/InteractionHand;
    //   686: aload #36
    //   688: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   691: aload #35
    //   693: instanceof net/minecraft/world/entity/player/Player
    //   696: ifeq -> 714
    //   699: aload #35
    //   701: checkcast net/minecraft/world/entity/player/Player
    //   704: astore #37
    //   706: aload #37
    //   708: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   711: invokevirtual m_6596_ : ()V
    //   714: aload #7
    //   716: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   719: ldc 'cnt5'
    //   721: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   724: dconst_1
    //   725: dcmpl
    //   726: ifne -> 975
    //   729: aload #7
    //   731: instanceof net/minecraft/world/entity/LivingEntity
    //   734: ifeq -> 784
    //   737: aload #7
    //   739: checkcast net/minecraft/world/entity/LivingEntity
    //   742: astore #35
    //   744: aload #35
    //   746: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   749: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   752: invokevirtual get : ()Ljava/lang/Object;
    //   755: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   758: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   761: ifeq -> 784
    //   764: aload #35
    //   766: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   769: invokevirtual get : ()Ljava/lang/Object;
    //   772: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   775: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   778: ldc2_w -7.0
    //   781: invokevirtual m_22100_ : (D)V
    //   784: aload #7
    //   786: instanceof net/minecraft/world/entity/LivingEntity
    //   789: ifeq -> 839
    //   792: aload #7
    //   794: checkcast net/minecraft/world/entity/LivingEntity
    //   797: astore #35
    //   799: aload #35
    //   801: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   804: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   807: invokevirtual get : ()Ljava/lang/Object;
    //   810: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   813: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   816: ifeq -> 839
    //   819: aload #35
    //   821: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   824: invokevirtual get : ()Ljava/lang/Object;
    //   827: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   830: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   833: ldc2_w 2.0
    //   836: invokevirtual m_22100_ : (D)V
    //   839: aload_0
    //   840: aload #7
    //   842: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   845: aload #7
    //   847: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   850: ldc_w 'cnt6'
    //   853: ldc2_w 2.5
    //   856: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   859: aload #7
    //   861: instanceof net/minecraft/world/entity/LivingEntity
    //   864: ifeq -> 912
    //   867: aload #7
    //   869: checkcast net/minecraft/world/entity/LivingEntity
    //   872: astore #35
    //   874: aload #35
    //   876: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   879: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   882: invokevirtual get : ()Ljava/lang/Object;
    //   885: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   888: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   891: ifeq -> 912
    //   894: aload #35
    //   896: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   899: invokevirtual get : ()Ljava/lang/Object;
    //   902: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   905: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   908: dconst_1
    //   909: invokevirtual m_22100_ : (D)V
    //   912: aload_0
    //   913: dload_1
    //   914: dload_3
    //   915: dload #5
    //   917: aload #7
    //   919: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   922: aload #7
    //   924: instanceof net/minecraft/world/entity/LivingEntity
    //   927: ifeq -> 975
    //   930: aload #7
    //   932: checkcast net/minecraft/world/entity/LivingEntity
    //   935: astore #35
    //   937: aload #35
    //   939: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   942: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   945: invokevirtual get : ()Ljava/lang/Object;
    //   948: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   951: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   954: ifeq -> 975
    //   957: aload #35
    //   959: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   962: invokevirtual get : ()Ljava/lang/Object;
    //   965: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   968: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   971: dconst_0
    //   972: invokevirtual m_22100_ : (D)V
    //   975: aload #7
    //   977: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   980: ldc 'cnt5'
    //   982: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   985: ldc2_w 8.0
    //   988: dcmpl
    //   989: iflt -> 2280
    //   992: aload #7
    //   994: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   997: ldc 'cnt5'
    //   999: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1002: ldc2_w 12.0
    //   1005: dcmpg
    //   1006: ifgt -> 2280
    //   1009: aload #7
    //   1011: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   1014: ifeq -> 2254
    //   1017: aload #7
    //   1019: instanceof net/minecraft/world/entity/LivingEntity
    //   1022: ifeq -> 1065
    //   1025: aload #7
    //   1027: checkcast net/minecraft/world/entity/LivingEntity
    //   1030: astore #35
    //   1032: aload #35
    //   1034: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1037: invokevirtual m_5776_ : ()Z
    //   1040: ifne -> 1065
    //   1043: aload #35
    //   1045: new net/minecraft/world/effect/MobEffectInstance
    //   1048: dup
    //   1049: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1052: bipush #10
    //   1054: bipush #9
    //   1056: iconst_0
    //   1057: iconst_0
    //   1058: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1061: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1064: pop
    //   1065: aload_0
    //   1066: instanceof net/minecraft/world/level/Level
    //   1069: ifeq -> 1172
    //   1072: aload_0
    //   1073: checkcast net/minecraft/world/level/Level
    //   1076: astore #35
    //   1078: aload #35
    //   1080: invokevirtual m_5776_ : ()Z
    //   1083: ifne -> 1132
    //   1086: aload #35
    //   1088: aconst_null
    //   1089: dload_1
    //   1090: dload_3
    //   1091: dload #5
    //   1093: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1096: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1099: new net/minecraft/resources/ResourceLocation
    //   1102: dup
    //   1103: ldc_w 'jujutsucraft:sword_sweep'
    //   1106: invokespecial <init> : (Ljava/lang/String;)V
    //   1109: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1114: checkcast net/minecraft/sounds/SoundEvent
    //   1117: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1120: ldc_w 0.75
    //   1123: ldc_w 0.5
    //   1126: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1129: goto -> 1172
    //   1132: aload #35
    //   1134: dload_1
    //   1135: dload_3
    //   1136: dload #5
    //   1138: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1141: new net/minecraft/resources/ResourceLocation
    //   1144: dup
    //   1145: ldc_w 'jujutsucraft:sword_sweep'
    //   1148: invokespecial <init> : (Ljava/lang/String;)V
    //   1151: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1156: checkcast net/minecraft/sounds/SoundEvent
    //   1159: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1162: ldc_w 0.75
    //   1165: ldc_w 0.5
    //   1168: iconst_0
    //   1169: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1172: aload_0
    //   1173: instanceof net/minecraft/world/level/Level
    //   1176: ifeq -> 1279
    //   1179: aload_0
    //   1180: checkcast net/minecraft/world/level/Level
    //   1183: astore #35
    //   1185: aload #35
    //   1187: invokevirtual m_5776_ : ()Z
    //   1190: ifne -> 1239
    //   1193: aload #35
    //   1195: aconst_null
    //   1196: dload_1
    //   1197: dload_3
    //   1198: dload #5
    //   1200: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1203: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1206: new net/minecraft/resources/ResourceLocation
    //   1209: dup
    //   1210: ldc_w 'jujutsucraft:sword_sweep'
    //   1213: invokespecial <init> : (Ljava/lang/String;)V
    //   1216: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1221: checkcast net/minecraft/sounds/SoundEvent
    //   1224: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1227: ldc_w 0.75
    //   1230: ldc_w 0.75
    //   1233: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1236: goto -> 1279
    //   1239: aload #35
    //   1241: dload_1
    //   1242: dload_3
    //   1243: dload #5
    //   1245: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1248: new net/minecraft/resources/ResourceLocation
    //   1251: dup
    //   1252: ldc_w 'jujutsucraft:sword_sweep'
    //   1255: invokespecial <init> : (Ljava/lang/String;)V
    //   1258: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1263: checkcast net/minecraft/sounds/SoundEvent
    //   1266: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1269: ldc_w 0.75
    //   1272: ldc_w 0.75
    //   1275: iconst_0
    //   1276: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1279: aload_0
    //   1280: instanceof net/minecraft/world/level/Level
    //   1283: ifeq -> 1382
    //   1286: aload_0
    //   1287: checkcast net/minecraft/world/level/Level
    //   1290: astore #35
    //   1292: aload #35
    //   1294: invokevirtual m_5776_ : ()Z
    //   1297: ifne -> 1344
    //   1300: aload #35
    //   1302: aconst_null
    //   1303: dload_1
    //   1304: dload_3
    //   1305: dload #5
    //   1307: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1310: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1313: new net/minecraft/resources/ResourceLocation
    //   1316: dup
    //   1317: ldc_w 'jujutsucraft:sword_sweep'
    //   1320: invokespecial <init> : (Ljava/lang/String;)V
    //   1323: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1328: checkcast net/minecraft/sounds/SoundEvent
    //   1331: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1334: ldc_w 0.75
    //   1337: fconst_1
    //   1338: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1341: goto -> 1382
    //   1344: aload #35
    //   1346: dload_1
    //   1347: dload_3
    //   1348: dload #5
    //   1350: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1353: new net/minecraft/resources/ResourceLocation
    //   1356: dup
    //   1357: ldc_w 'jujutsucraft:sword_sweep'
    //   1360: invokespecial <init> : (Ljava/lang/String;)V
    //   1363: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1368: checkcast net/minecraft/sounds/SoundEvent
    //   1371: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1374: ldc_w 0.75
    //   1377: fconst_1
    //   1378: iconst_0
    //   1379: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1382: aload_0
    //   1383: instanceof net/minecraft/world/level/Level
    //   1386: ifeq -> 1481
    //   1389: aload_0
    //   1390: checkcast net/minecraft/world/level/Level
    //   1393: astore #35
    //   1395: aload #35
    //   1397: invokevirtual m_5776_ : ()Z
    //   1400: ifne -> 1445
    //   1403: aload #35
    //   1405: aconst_null
    //   1406: dload_1
    //   1407: dload_3
    //   1408: dload #5
    //   1410: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1413: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1416: new net/minecraft/resources/ResourceLocation
    //   1419: dup
    //   1420: ldc_w 'jujutsucraft:sword_sweep'
    //   1423: invokespecial <init> : (Ljava/lang/String;)V
    //   1426: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1431: checkcast net/minecraft/sounds/SoundEvent
    //   1434: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1437: fconst_2
    //   1438: fconst_2
    //   1439: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1442: goto -> 1481
    //   1445: aload #35
    //   1447: dload_1
    //   1448: dload_3
    //   1449: dload #5
    //   1451: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1454: new net/minecraft/resources/ResourceLocation
    //   1457: dup
    //   1458: ldc_w 'jujutsucraft:sword_sweep'
    //   1461: invokespecial <init> : (Ljava/lang/String;)V
    //   1464: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1469: checkcast net/minecraft/sounds/SoundEvent
    //   1472: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1475: fconst_2
    //   1476: fconst_2
    //   1477: iconst_0
    //   1478: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1481: aload #7
    //   1483: invokevirtual m_146908_ : ()F
    //   1486: ldc 90.0
    //   1488: fadd
    //   1489: f2d
    //   1490: invokestatic toRadians : (D)D
    //   1493: dstore #26
    //   1495: aload #7
    //   1497: invokevirtual m_146909_ : ()F
    //   1500: f2d
    //   1501: invokestatic toRadians : (D)D
    //   1504: dstore #20
    //   1506: ldc2_w 0.5
    //   1509: aload #7
    //   1511: invokevirtual m_20205_ : ()F
    //   1514: f2d
    //   1515: dmul
    //   1516: dstore #14
    //   1518: aload #7
    //   1520: invokevirtual m_20185_ : ()D
    //   1523: dload #26
    //   1525: invokestatic cos : (D)D
    //   1528: dload #20
    //   1530: invokestatic cos : (D)D
    //   1533: dmul
    //   1534: dload #14
    //   1536: dmul
    //   1537: dadd
    //   1538: dstore #18
    //   1540: aload #7
    //   1542: invokevirtual m_20186_ : ()D
    //   1545: aload #7
    //   1547: invokevirtual m_20206_ : ()F
    //   1550: f2d
    //   1551: ldc2_w 0.75
    //   1554: dmul
    //   1555: dadd
    //   1556: dload #20
    //   1558: invokestatic sin : (D)D
    //   1561: ldc2_w -1.0
    //   1564: dmul
    //   1565: dload #14
    //   1567: dmul
    //   1568: dadd
    //   1569: dstore #22
    //   1571: aload #7
    //   1573: invokevirtual m_20189_ : ()D
    //   1576: dload #26
    //   1578: invokestatic sin : (D)D
    //   1581: dload #20
    //   1583: invokestatic cos : (D)D
    //   1586: dmul
    //   1587: dload #14
    //   1589: dmul
    //   1590: dadd
    //   1591: dstore #24
    //   1593: bipush #30
    //   1595: aload #7
    //   1597: instanceof net/minecraft/world/entity/LivingEntity
    //   1600: ifeq -> 1635
    //   1603: aload #7
    //   1605: checkcast net/minecraft/world/entity/LivingEntity
    //   1608: astore #35
    //   1610: aload #35
    //   1612: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1615: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1618: ifeq -> 1635
    //   1621: aload #35
    //   1623: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1626: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1629: invokevirtual m_19564_ : ()I
    //   1632: goto -> 1636
    //   1635: iconst_0
    //   1636: bipush #7
    //   1638: imul
    //   1639: iadd
    //   1640: i2d
    //   1641: dstore #30
    //   1643: ldc2_w 0.5
    //   1646: aload #7
    //   1648: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1651: dmul
    //   1652: dstore #28
    //   1654: aload_0
    //   1655: instanceof net/minecraft/server/level/ServerLevel
    //   1658: ifeq -> 2251
    //   1661: aload_0
    //   1662: checkcast net/minecraft/server/level/ServerLevel
    //   1665: astore #35
    //   1667: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.PROJECTILE_SLASH : Lnet/minecraftforge/registries/RegistryObject;
    //   1670: invokevirtual get : ()Ljava/lang/Object;
    //   1673: checkcast net/minecraft/world/entity/EntityType
    //   1676: aload #35
    //   1678: aconst_null
    //   1679: aconst_null
    //   1680: dload #18
    //   1682: dload #22
    //   1684: dload #24
    //   1686: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1689: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1692: iconst_0
    //   1693: iconst_0
    //   1694: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1697: astore #36
    //   1699: aload #36
    //   1701: ifnull -> 2251
    //   1704: aload #36
    //   1706: aload_0
    //   1707: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1712: invokeinterface m_188501_ : ()F
    //   1717: ldc_w 360.0
    //   1720: fmul
    //   1721: invokevirtual m_146922_ : (F)V
    //   1724: aload #7
    //   1726: aload #36
    //   1728: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1731: aload #36
    //   1733: astore #37
    //   1735: aload #37
    //   1737: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1740: invokevirtual m_5776_ : ()Z
    //   1743: ifne -> 1838
    //   1746: aload #37
    //   1748: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1751: ifnull -> 1838
    //   1754: aload #37
    //   1756: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1759: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1762: new net/minecraft/commands/CommandSourceStack
    //   1765: dup
    //   1766: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1769: aload #37
    //   1771: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1774: aload #37
    //   1776: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1779: aload #37
    //   1781: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1784: instanceof net/minecraft/server/level/ServerLevel
    //   1787: ifeq -> 1801
    //   1790: aload #37
    //   1792: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1795: checkcast net/minecraft/server/level/ServerLevel
    //   1798: goto -> 1802
    //   1801: aconst_null
    //   1802: iconst_4
    //   1803: aload #37
    //   1805: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1808: invokeinterface getString : ()Ljava/lang/String;
    //   1813: aload #37
    //   1815: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1818: aload #37
    //   1820: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1823: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1826: aload #37
    //   1828: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1831: ldc_w 'data merge entity @s {NoAI:1b}'
    //   1834: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1837: pop
    //   1838: aload #36
    //   1840: astore #37
    //   1842: aload #37
    //   1844: aload #7
    //   1846: invokevirtual m_146908_ : ()F
    //   1849: invokevirtual m_146922_ : (F)V
    //   1852: aload #37
    //   1854: aload #7
    //   1856: invokevirtual m_146909_ : ()F
    //   1859: invokevirtual m_146926_ : (F)V
    //   1862: aload #37
    //   1864: aload #37
    //   1866: invokevirtual m_146908_ : ()F
    //   1869: invokevirtual m_5618_ : (F)V
    //   1872: aload #37
    //   1874: aload #37
    //   1876: invokevirtual m_146908_ : ()F
    //   1879: invokevirtual m_5616_ : (F)V
    //   1882: aload #37
    //   1884: aload #37
    //   1886: invokevirtual m_146908_ : ()F
    //   1889: putfield f_19859_ : F
    //   1892: aload #37
    //   1894: aload #37
    //   1896: invokevirtual m_146909_ : ()F
    //   1899: putfield f_19860_ : F
    //   1902: aload #37
    //   1904: instanceof net/minecraft/world/entity/LivingEntity
    //   1907: ifeq -> 1937
    //   1910: aload #37
    //   1912: checkcast net/minecraft/world/entity/LivingEntity
    //   1915: astore #38
    //   1917: aload #38
    //   1919: aload #38
    //   1921: invokevirtual m_146908_ : ()F
    //   1924: putfield f_20884_ : F
    //   1927: aload #38
    //   1929: aload #38
    //   1931: invokevirtual m_146908_ : ()F
    //   1934: putfield f_20886_ : F
    //   1937: aload #36
    //   1939: instanceof net/minecraft/world/entity/LivingEntity
    //   1942: ifeq -> 1979
    //   1945: aload #36
    //   1947: checkcast net/minecraft/world/entity/LivingEntity
    //   1950: astore #37
    //   1952: aload #37
    //   1954: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1957: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1960: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1963: ifeq -> 1979
    //   1966: aload #37
    //   1968: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1971: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1974: dload #30
    //   1976: invokevirtual m_22100_ : (D)V
    //   1979: aload #36
    //   1981: instanceof net/minecraft/world/entity/LivingEntity
    //   1984: ifeq -> 2002
    //   1987: aload #36
    //   1989: checkcast net/minecraft/world/entity/LivingEntity
    //   1992: astore #37
    //   1994: aload #37
    //   1996: dload #30
    //   1998: d2f
    //   1999: invokevirtual m_21153_ : (F)V
    //   2002: aload #36
    //   2004: instanceof net/minecraft/world/entity/LivingEntity
    //   2007: ifeq -> 2056
    //   2010: aload #36
    //   2012: checkcast net/minecraft/world/entity/LivingEntity
    //   2015: astore #37
    //   2017: aload #37
    //   2019: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2022: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2025: invokevirtual get : ()Ljava/lang/Object;
    //   2028: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2031: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2034: ifeq -> 2056
    //   2037: aload #37
    //   2039: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2042: invokevirtual get : ()Ljava/lang/Object;
    //   2045: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2048: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2051: dload #28
    //   2053: invokevirtual m_22100_ : (D)V
    //   2056: aload #36
    //   2058: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2061: ldc_w 'size'
    //   2064: dload #28
    //   2066: ldc2_w 5.0
    //   2069: dmul
    //   2070: dconst_1
    //   2071: ldc2_w 0.5
    //   2074: aload #7
    //   2076: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2079: ldc_w 'cnt6'
    //   2082: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2085: dmul
    //   2086: dadd
    //   2087: dmul
    //   2088: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2091: aload #36
    //   2093: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2096: ldc_w 'cnt6'
    //   2099: dconst_1
    //   2100: ldc2_w 0.05
    //   2103: aload #7
    //   2105: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2108: ldc 'cnt5'
    //   2110: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2113: dmul
    //   2114: dadd
    //   2115: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2118: aload #36
    //   2120: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2123: ldc_w 'x_power'
    //   2126: aload #7
    //   2128: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2131: getfield f_82479_ : D
    //   2134: ldc2_w 9.0
    //   2137: dmul
    //   2138: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2141: aload #36
    //   2143: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2146: ldc_w 'y_power'
    //   2149: aload #7
    //   2151: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2154: getfield f_82480_ : D
    //   2157: ldc2_w 9.0
    //   2160: dmul
    //   2161: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2164: aload #36
    //   2166: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2169: ldc_w 'z_power'
    //   2172: aload #7
    //   2174: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2177: getfield f_82481_ : D
    //   2180: ldc2_w 9.0
    //   2183: dmul
    //   2184: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2187: aload #36
    //   2189: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2192: ldc 'skill'
    //   2194: ldc2_w 105.0
    //   2197: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2200: aload #36
    //   2202: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2205: ldc 'COOLDOWN_TICKS'
    //   2207: ldc2_w 50.0
    //   2210: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2213: aload #36
    //   2215: instanceof net/mcreator/jujutsucraft/entity/ProjectileSlashEntity
    //   2218: ifeq -> 2243
    //   2221: aload #36
    //   2223: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2226: iconst_1
    //   2227: iconst_5
    //   2228: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
    //   2231: i2f
    //   2232: invokestatic round : (F)I
    //   2235: <illegal opcode> makeConcatWithConstants : (I)Ljava/lang/String;
    //   2240: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   2243: aload #35
    //   2245: aload #36
    //   2247: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2250: pop
    //   2251: goto -> 2280
    //   2254: aload #7
    //   2256: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2259: ldc 'cnt5'
    //   2261: aload #7
    //   2263: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2266: ldc 'cnt5'
    //   2268: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2271: ldc2_w 100.0
    //   2274: invokestatic max : (DD)D
    //   2277: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2280: aload #7
    //   2282: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2285: ldc 'cnt5'
    //   2287: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2290: ldc2_w 12.0
    //   2293: dcmpl
    //   2294: iflt -> 2323
    //   2297: aload #7
    //   2299: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2302: ldc 'cnt5'
    //   2304: aload #7
    //   2306: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2309: ldc 'cnt5'
    //   2311: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2314: ldc2_w 100.0
    //   2317: invokestatic max : (DD)D
    //   2320: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2323: aload #7
    //   2325: instanceof net/minecraft/world/entity/LivingEntity
    //   2328: ifeq -> 2388
    //   2331: aload #7
    //   2333: checkcast net/minecraft/world/entity/LivingEntity
    //   2336: astore #35
    //   2338: aload #9
    //   2340: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2343: astore #36
    //   2345: aload #36
    //   2347: aload #9
    //   2349: invokevirtual m_41613_ : ()I
    //   2352: invokevirtual m_41764_ : (I)V
    //   2355: aload #35
    //   2357: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   2360: aload #36
    //   2362: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   2365: aload #35
    //   2367: instanceof net/minecraft/world/entity/player/Player
    //   2370: ifeq -> 2388
    //   2373: aload #35
    //   2375: checkcast net/minecraft/world/entity/player/Player
    //   2378: astore #37
    //   2380: aload #37
    //   2382: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   2385: invokevirtual m_6596_ : ()V
    //   2388: aload #7
    //   2390: instanceof net/minecraft/world/entity/LivingEntity
    //   2393: ifeq -> 2453
    //   2396: aload #7
    //   2398: checkcast net/minecraft/world/entity/LivingEntity
    //   2401: astore #35
    //   2403: aload #8
    //   2405: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2408: astore #36
    //   2410: aload #36
    //   2412: aload #8
    //   2414: invokevirtual m_41613_ : ()I
    //   2417: invokevirtual m_41764_ : (I)V
    //   2420: aload #35
    //   2422: getstatic net/minecraft/world/InteractionHand.OFF_HAND : Lnet/minecraft/world/InteractionHand;
    //   2425: aload #36
    //   2427: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   2430: aload #35
    //   2432: instanceof net/minecraft/world/entity/player/Player
    //   2435: ifeq -> 2453
    //   2438: aload #35
    //   2440: checkcast net/minecraft/world/entity/player/Player
    //   2443: astore #37
    //   2445: aload #37
    //   2447: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   2450: invokevirtual m_6596_ : ()V
    //   2453: aload #7
    //   2455: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2458: ldc 'cnt1'
    //   2460: dload #10
    //   2462: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2465: aload #7
    //   2467: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2470: ldc 'skill'
    //   2472: dload #12
    //   2474: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2477: goto -> 2508
    //   2480: aload #7
    //   2482: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2485: ldc 'cnt5'
    //   2487: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2490: ldc2_w 110.0
    //   2493: dcmpl
    //   2494: ifle -> 2508
    //   2497: aload #7
    //   2499: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2502: ldc 'skill'
    //   2504: dconst_0
    //   2505: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2508: return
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
    //   #53	-> 86
    //   #54	-> 108
    //   #55	-> 119
    //   #56	-> 126
    //   #57	-> 133
    //   #58	-> 159
    //   #59	-> 179
    //   #60	-> 205
    //   #61	-> 241
    //   #62	-> 306
    //   #63	-> 332
    //   #64	-> 340
    //   #66	-> 371
    //   #67	-> 383
    //   #68	-> 395
    //   #69	-> 409
    //   #70	-> 420
    //   #71	-> 430
    //   #72	-> 452
    //   #73	-> 483
    //   #74	-> 505
    //   #76	-> 522
    //   #77	-> 556
    //   #78	-> 590
    //   #79	-> 605
    //   #80	-> 613
    //   #81	-> 619
    //   #82	-> 629
    //   #83	-> 644
    //   #85	-> 652
    //   #86	-> 667
    //   #87	-> 675
    //   #88	-> 681
    //   #89	-> 691
    //   #90	-> 706
    //   #93	-> 714
    //   #94	-> 729
    //   #95	-> 764
    //   #96	-> 784
    //   #97	-> 819
    //   #98	-> 839
    //   #99	-> 845
    //   #100	-> 859
    //   #101	-> 894
    //   #102	-> 912
    //   #103	-> 922
    //   #104	-> 957
    //   #106	-> 975
    //   #107	-> 1009
    //   #108	-> 1017
    //   #109	-> 1043
    //   #110	-> 1065
    //   #111	-> 1078
    //   #112	-> 1086
    //   #114	-> 1132
    //   #117	-> 1172
    //   #118	-> 1185
    //   #119	-> 1193
    //   #121	-> 1239
    //   #124	-> 1279
    //   #125	-> 1292
    //   #126	-> 1300
    //   #128	-> 1344
    //   #131	-> 1382
    //   #132	-> 1395
    //   #133	-> 1403
    //   #135	-> 1445
    //   #138	-> 1481
    //   #139	-> 1495
    //   #140	-> 1506
    //   #141	-> 1518
    //   #142	-> 1540
    //   #143	-> 1571
    //   #144	-> 1593
    //   #145	-> 1643
    //   #146	-> 1654
    //   #147	-> 1667
    //   #148	-> 1699
    //   #149	-> 1704
    //   #150	-> 1724
    //   #152	-> 1731
    //   #153	-> 1735
    //   #154	-> 1754
    //   #155	-> 1805
    //   #154	-> 1834
    //   #159	-> 1838
    //   #160	-> 1842
    //   #161	-> 1852
    //   #162	-> 1862
    //   #163	-> 1872
    //   #164	-> 1882
    //   #165	-> 1892
    //   #166	-> 1902
    //   #167	-> 1917
    //   #168	-> 1927
    //   #171	-> 1937
    //   #172	-> 1966
    //   #173	-> 1979
    //   #174	-> 1994
    //   #175	-> 2002
    //   #176	-> 2037
    //   #177	-> 2056
    //   #178	-> 2091
    //   #179	-> 2118
    //   #180	-> 2141
    //   #181	-> 2164
    //   #182	-> 2187
    //   #183	-> 2200
    //   #184	-> 2213
    //   #185	-> 2221
    //   #187	-> 2243
    //   #189	-> 2251
    //   #191	-> 2254
    //   #194	-> 2280
    //   #195	-> 2297
    //   #198	-> 2323
    //   #199	-> 2338
    //   #200	-> 2345
    //   #201	-> 2355
    //   #202	-> 2365
    //   #203	-> 2380
    //   #205	-> 2388
    //   #206	-> 2403
    //   #207	-> 2410
    //   #208	-> 2420
    //   #209	-> 2430
    //   #210	-> 2445
    //   #213	-> 2453
    //   #214	-> 2465
    //   #216	-> 2480
    //   #217	-> 2497
    //   #220	-> 2508
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   148	31	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   194	47	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   321	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   537	8	35	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   571	8	35	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   644	8	37	_player	Lnet/minecraft/world/entity/player/Player;
    //   613	39	36	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   605	47	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   706	8	37	_player	Lnet/minecraft/world/entity/player/Player;
    //   675	39	36	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   667	47	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   744	40	35	_livingEntity38	Lnet/minecraft/world/entity/LivingEntity;
    //   799	40	35	_livingEntity39	Lnet/minecraft/world/entity/LivingEntity;
    //   874	38	35	_livingEntity41	Lnet/minecraft/world/entity/LivingEntity;
    //   937	38	35	_livingEntity42	Lnet/minecraft/world/entity/LivingEntity;
    //   1032	33	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1078	94	35	_level	Lnet/minecraft/world/level/Level;
    //   1185	94	35	_level	Lnet/minecraft/world/level/Level;
    //   1292	90	35	_level	Lnet/minecraft/world/level/Level;
    //   1395	86	35	_level	Lnet/minecraft/world/level/Level;
    //   1610	25	35	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1735	103	37	_ent	Lnet/minecraft/world/entity/Entity;
    //   1917	20	38	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1842	95	37	_ent	Lnet/minecraft/world/entity/Entity;
    //   1952	27	37	_livingEntity66	Lnet/minecraft/world/entity/LivingEntity;
    //   1994	8	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2017	39	37	_livingEntity70	Lnet/minecraft/world/entity/LivingEntity;
    //   1699	552	36	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1667	584	35	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2380	8	37	_player	Lnet/minecraft/world/entity/player/Player;
    //   2345	43	36	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   2338	50	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2445	8	37	_player	Lnet/minecraft/world/entity/player/Player;
    //   2410	43	36	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   2403	50	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	2509	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2509	1	x	D
    //   0	2509	3	y	D
    //   0	2509	5	z	D
    //   0	2509	7	entity	Lnet/minecraft/world/entity/Entity;
    //   11	2498	8	item_b	Lnet/minecraft/world/item/ItemStack;
    //   16	2493	9	item_a	Lnet/minecraft/world/item/ItemStack;
    //   19	2490	10	old_cnt1	D
    //   22	2487	12	old_skill	D
    //   25	2484	14	distance	D
    //   28	2481	16	range	D
    //   31	2478	18	x_pos	D
    //   34	2475	20	pitch	D
    //   37	2472	22	y_pos	D
    //   40	2469	24	z_pos	D
    //   43	2466	26	yaw	D
    //   46	2463	28	size	D
    //   49	2460	30	HP	D
    //   52	2457	32	target_entity	Lnet/minecraft/world/entity/Entity;
    //   55	2454	33	sword	Z
    //   58	2451	34	vertical	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillSukunaCombo2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */