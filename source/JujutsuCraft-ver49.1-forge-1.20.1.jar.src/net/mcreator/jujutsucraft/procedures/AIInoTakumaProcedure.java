package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIInoTakumaProcedure {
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
    //   15: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   18: astore #14
    //   20: aload #7
    //   22: invokevirtual m_6084_ : ()Z
    //   25: ifeq -> 1246
    //   28: aload_0
    //   29: dload_1
    //   30: dload_3
    //   31: dload #5
    //   33: aload #7
    //   35: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   38: aload #7
    //   40: instanceof net/minecraft/world/entity/LivingEntity
    //   43: ifeq -> 64
    //   46: aload #7
    //   48: checkcast net/minecraft/world/entity/LivingEntity
    //   51: astore #15
    //   53: aload #15
    //   55: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   58: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   61: ifne -> 112
    //   64: aload #7
    //   66: instanceof net/minecraft/world/entity/LivingEntity
    //   69: ifeq -> 112
    //   72: aload #7
    //   74: checkcast net/minecraft/world/entity/LivingEntity
    //   77: astore #16
    //   79: aload #16
    //   81: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   84: invokevirtual m_5776_ : ()Z
    //   87: ifne -> 112
    //   90: aload #16
    //   92: new net/minecraft/world/effect/MobEffectInstance
    //   95: dup
    //   96: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   99: ldc 2147483647
    //   101: bipush #9
    //   103: iconst_0
    //   104: iconst_0
    //   105: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   108: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   111: pop
    //   112: aload #7
    //   114: instanceof net/minecraft/world/entity/LivingEntity
    //   117: ifeq -> 138
    //   120: aload #7
    //   122: checkcast net/minecraft/world/entity/LivingEntity
    //   125: astore #15
    //   127: aload #15
    //   129: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   132: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   135: ifne -> 185
    //   138: aload #7
    //   140: instanceof net/minecraft/world/entity/LivingEntity
    //   143: ifeq -> 185
    //   146: aload #7
    //   148: checkcast net/minecraft/world/entity/LivingEntity
    //   151: astore #16
    //   153: aload #16
    //   155: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   158: invokevirtual m_5776_ : ()Z
    //   161: ifne -> 185
    //   164: aload #16
    //   166: new net/minecraft/world/effect/MobEffectInstance
    //   169: dup
    //   170: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   173: ldc 2147483647
    //   175: iconst_2
    //   176: iconst_0
    //   177: iconst_0
    //   178: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   181: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   184: pop
    //   185: aload #7
    //   187: instanceof net/minecraft/world/entity/Mob
    //   190: ifeq -> 208
    //   193: aload #7
    //   195: checkcast net/minecraft/world/entity/Mob
    //   198: astore #15
    //   200: aload #15
    //   202: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   205: goto -> 209
    //   208: aconst_null
    //   209: instanceof net/minecraft/world/entity/LivingEntity
    //   212: ifeq -> 1004
    //   215: aload #7
    //   217: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   220: ldc 'cnt_target'
    //   222: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   225: ldc2_w 8.0
    //   228: dcmpl
    //   229: ifle -> 1004
    //   232: aload #7
    //   234: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   237: ldc 'cnt_x'
    //   239: aload #7
    //   241: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   244: ldc 'cnt_x'
    //   246: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   249: dconst_1
    //   250: dadd
    //   251: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   254: aload #7
    //   256: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   259: ldc 'cnt_x2'
    //   261: dconst_0
    //   262: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   265: aload #7
    //   267: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   270: ldc 'cnt_x'
    //   272: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   275: ldc2_w 10.0
    //   278: dcmpl
    //   279: ifle -> 1246
    //   282: aload #7
    //   284: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   287: ldc 'skill'
    //   289: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   292: dconst_0
    //   293: dcmpl
    //   294: ifne -> 1246
    //   297: aload #7
    //   299: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   302: ldc 'cnt_x'
    //   304: dconst_0
    //   305: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   308: aload #7
    //   310: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   313: aload #7
    //   315: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   318: ifeq -> 681
    //   321: aload #7
    //   323: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   326: ldc2_w 8.0
    //   329: dcmpl
    //   330: ifle -> 356
    //   333: invokestatic random : ()D
    //   336: ldc2_w 0.5
    //   339: dcmpg
    //   340: ifge -> 356
    //   343: ldc2_w 5.0
    //   346: dstore #8
    //   348: ldc2_w 75.0
    //   351: dstore #10
    //   353: goto -> 681
    //   356: aload #7
    //   358: instanceof net/minecraft/world/entity/LivingEntity
    //   361: ifeq -> 388
    //   364: aload #7
    //   366: checkcast net/minecraft/world/entity/LivingEntity
    //   369: astore #16
    //   371: aload #16
    //   373: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.EFFECT_REIKI : Lnet/minecraftforge/registries/RegistryObject;
    //   376: invokevirtual get : ()Ljava/lang/Object;
    //   379: checkcast net/minecraft/world/effect/MobEffect
    //   382: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   385: ifne -> 411
    //   388: invokestatic random : ()D
    //   391: ldc2_w 0.25
    //   394: dcmpg
    //   395: ifge -> 411
    //   398: ldc2_w 6.0
    //   401: dstore #8
    //   403: ldc2_w 20.0
    //   406: dstore #10
    //   408: goto -> 681
    //   411: aload #7
    //   413: instanceof net/minecraft/world/entity/LivingEntity
    //   416: ifeq -> 443
    //   419: aload #7
    //   421: checkcast net/minecraft/world/entity/LivingEntity
    //   424: astore #17
    //   426: aload #17
    //   428: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.EFFECT_KIRIN : Lnet/minecraftforge/registries/RegistryObject;
    //   431: invokevirtual get : ()Ljava/lang/Object;
    //   434: checkcast net/minecraft/world/effect/MobEffect
    //   437: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   440: ifne -> 466
    //   443: invokestatic random : ()D
    //   446: ldc2_w 0.25
    //   449: dcmpg
    //   450: ifge -> 466
    //   453: ldc2_w 7.0
    //   456: dstore #8
    //   458: ldc2_w 20.0
    //   461: dstore #10
    //   463: goto -> 681
    //   466: aload #7
    //   468: instanceof net/minecraft/world/entity/LivingEntity
    //   471: ifeq -> 489
    //   474: aload #7
    //   476: checkcast net/minecraft/world/entity/LivingEntity
    //   479: astore #18
    //   481: aload #18
    //   483: invokevirtual m_21223_ : ()F
    //   486: goto -> 491
    //   489: ldc -1.0
    //   491: f2d
    //   492: aload #7
    //   494: instanceof net/minecraft/world/entity/LivingEntity
    //   497: ifeq -> 515
    //   500: aload #7
    //   502: checkcast net/minecraft/world/entity/LivingEntity
    //   505: astore #19
    //   507: aload #19
    //   509: invokevirtual m_21233_ : ()F
    //   512: goto -> 517
    //   515: ldc -1.0
    //   517: f2d
    //   518: ldc2_w 0.5
    //   521: dmul
    //   522: dcmpg
    //   523: iflt -> 661
    //   526: aload #7
    //   528: instanceof net/minecraft/world/entity/LivingEntity
    //   531: ifeq -> 566
    //   534: aload #7
    //   536: checkcast net/minecraft/world/entity/LivingEntity
    //   539: astore #20
    //   541: aload #20
    //   543: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   546: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   549: ifeq -> 566
    //   552: aload #20
    //   554: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   557: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   560: invokevirtual m_19564_ : ()I
    //   563: goto -> 567
    //   566: iconst_0
    //   567: i2d
    //   568: aload #7
    //   570: instanceof net/minecraft/world/entity/Mob
    //   573: ifeq -> 591
    //   576: aload #7
    //   578: checkcast net/minecraft/world/entity/Mob
    //   581: astore #21
    //   583: aload #21
    //   585: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   588: goto -> 592
    //   591: aconst_null
    //   592: astore #23
    //   594: aload #23
    //   596: instanceof net/minecraft/world/entity/LivingEntity
    //   599: ifeq -> 634
    //   602: aload #23
    //   604: checkcast net/minecraft/world/entity/LivingEntity
    //   607: astore #22
    //   609: aload #22
    //   611: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   614: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   617: ifeq -> 634
    //   620: aload #22
    //   622: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   625: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   628: invokevirtual m_19564_ : ()I
    //   631: goto -> 635
    //   634: iconst_0
    //   635: i2d
    //   636: ldc2_w 0.5
    //   639: dmul
    //   640: dcmpg
    //   641: iflt -> 661
    //   644: aload #7
    //   646: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   649: ldc 'cnt_target'
    //   651: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   654: ldc2_w 600.0
    //   657: dcmpl
    //   658: ifle -> 681
    //   661: invokestatic random : ()D
    //   664: ldc2_w 0.2
    //   667: dcmpg
    //   668: ifge -> 681
    //   671: ldc2_w 8.0
    //   674: dstore #8
    //   676: ldc2_w 400.0
    //   679: dstore #10
    //   681: dload #8
    //   683: dconst_0
    //   684: dcmpl
    //   685: ifle -> 995
    //   688: aload #7
    //   690: instanceof net/minecraft/world/entity/LivingEntity
    //   693: ifeq -> 714
    //   696: aload #7
    //   698: checkcast net/minecraft/world/entity/LivingEntity
    //   701: astore #16
    //   703: aload #16
    //   705: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   708: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   711: goto -> 717
    //   714: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   717: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   720: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.CLOTHES_INO_TAKUMA_1_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   723: invokevirtual get : ()Ljava/lang/Object;
    //   726: if_acmpne -> 869
    //   729: new net/minecraft/world/item/ItemStack
    //   732: dup
    //   733: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.CLOTHES_INO_TAKUMA_2_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   736: invokevirtual get : ()Ljava/lang/Object;
    //   739: checkcast net/minecraft/world/level/ItemLike
    //   742: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   745: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   748: astore #14
    //   750: aload #7
    //   752: instanceof net/minecraft/world/entity/LivingEntity
    //   755: ifeq -> 776
    //   758: aload #7
    //   760: checkcast net/minecraft/world/entity/LivingEntity
    //   763: astore #18
    //   765: aload #18
    //   767: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   770: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   773: goto -> 779
    //   776: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   779: invokevirtual m_41783_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   782: astore #17
    //   784: aload #17
    //   786: ifnull -> 799
    //   789: aload #14
    //   791: aload #17
    //   793: invokevirtual m_6426_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   796: invokevirtual m_41751_ : (Lnet/minecraft/nbt/CompoundTag;)V
    //   799: aload #7
    //   801: astore #17
    //   803: aload #17
    //   805: instanceof net/minecraft/world/entity/player/Player
    //   808: ifeq -> 844
    //   811: aload #17
    //   813: checkcast net/minecraft/world/entity/player/Player
    //   816: astore #18
    //   818: aload #18
    //   820: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   823: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   826: iconst_3
    //   827: aload #14
    //   829: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   832: pop
    //   833: aload #18
    //   835: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   838: invokevirtual m_6596_ : ()V
    //   841: goto -> 869
    //   844: aload #17
    //   846: instanceof net/minecraft/world/entity/LivingEntity
    //   849: ifeq -> 869
    //   852: aload #17
    //   854: checkcast net/minecraft/world/entity/LivingEntity
    //   857: astore #19
    //   859: aload #19
    //   861: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   864: aload #14
    //   866: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   869: aload #7
    //   871: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   874: ldc 'skill'
    //   876: ldc2_w 4000.0
    //   879: dload #8
    //   881: dadd
    //   882: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   885: aload #7
    //   887: instanceof net/minecraft/world/entity/LivingEntity
    //   890: ifeq -> 939
    //   893: aload #7
    //   895: checkcast net/minecraft/world/entity/LivingEntity
    //   898: astore #16
    //   900: aload #16
    //   902: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   905: invokevirtual m_5776_ : ()Z
    //   908: ifne -> 939
    //   911: aload #16
    //   913: new net/minecraft/world/effect/MobEffectInstance
    //   916: dup
    //   917: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   920: invokevirtual get : ()Ljava/lang/Object;
    //   923: checkcast net/minecraft/world/effect/MobEffect
    //   926: dload #10
    //   928: d2i
    //   929: iconst_0
    //   930: iconst_0
    //   931: iconst_0
    //   932: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   935: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   938: pop
    //   939: aload #7
    //   941: instanceof net/minecraft/world/entity/LivingEntity
    //   944: ifeq -> 992
    //   947: aload #7
    //   949: checkcast net/minecraft/world/entity/LivingEntity
    //   952: astore #16
    //   954: aload #16
    //   956: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   959: invokevirtual m_5776_ : ()Z
    //   962: ifne -> 992
    //   965: aload #16
    //   967: new net/minecraft/world/effect/MobEffectInstance
    //   970: dup
    //   971: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   974: invokevirtual get : ()Ljava/lang/Object;
    //   977: checkcast net/minecraft/world/effect/MobEffect
    //   980: ldc 2147483647
    //   982: iconst_0
    //   983: iconst_0
    //   984: iconst_0
    //   985: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   988: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   991: pop
    //   992: goto -> 1246
    //   995: aload_0
    //   996: aload #7
    //   998: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1001: goto -> 1246
    //   1004: aload #7
    //   1006: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1009: ldc 'cnt_x'
    //   1011: dconst_0
    //   1012: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1015: aload #7
    //   1017: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1020: ldc 'cnt_x2'
    //   1022: aload #7
    //   1024: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1027: ldc 'cnt_x2'
    //   1029: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1032: dconst_1
    //   1033: dadd
    //   1034: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1037: aload #7
    //   1039: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1042: ldc 'cnt_x2'
    //   1044: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1047: ldc2_w 120.0
    //   1050: dcmpl
    //   1051: ifle -> 1246
    //   1054: aload #7
    //   1056: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1059: ldc 'cnt_x2'
    //   1061: dconst_0
    //   1062: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1065: aload #7
    //   1067: instanceof net/minecraft/world/entity/LivingEntity
    //   1070: ifeq -> 1091
    //   1073: aload #7
    //   1075: checkcast net/minecraft/world/entity/LivingEntity
    //   1078: astore #16
    //   1080: aload #16
    //   1082: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   1085: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   1088: goto -> 1094
    //   1091: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1094: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1097: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.CLOTHES_INO_TAKUMA_2_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   1100: invokevirtual get : ()Ljava/lang/Object;
    //   1103: if_acmpne -> 1246
    //   1106: new net/minecraft/world/item/ItemStack
    //   1109: dup
    //   1110: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.CLOTHES_INO_TAKUMA_1_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   1113: invokevirtual get : ()Ljava/lang/Object;
    //   1116: checkcast net/minecraft/world/level/ItemLike
    //   1119: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   1122: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1125: astore #14
    //   1127: aload #7
    //   1129: instanceof net/minecraft/world/entity/LivingEntity
    //   1132: ifeq -> 1153
    //   1135: aload #7
    //   1137: checkcast net/minecraft/world/entity/LivingEntity
    //   1140: astore #18
    //   1142: aload #18
    //   1144: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   1147: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   1150: goto -> 1156
    //   1153: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1156: invokevirtual m_41783_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1159: astore #17
    //   1161: aload #17
    //   1163: ifnull -> 1176
    //   1166: aload #14
    //   1168: aload #17
    //   1170: invokevirtual m_6426_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1173: invokevirtual m_41751_ : (Lnet/minecraft/nbt/CompoundTag;)V
    //   1176: aload #7
    //   1178: astore #17
    //   1180: aload #17
    //   1182: instanceof net/minecraft/world/entity/player/Player
    //   1185: ifeq -> 1221
    //   1188: aload #17
    //   1190: checkcast net/minecraft/world/entity/player/Player
    //   1193: astore #18
    //   1195: aload #18
    //   1197: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1200: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   1203: iconst_3
    //   1204: aload #14
    //   1206: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   1209: pop
    //   1210: aload #18
    //   1212: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1215: invokevirtual m_6596_ : ()V
    //   1218: goto -> 1246
    //   1221: aload #17
    //   1223: instanceof net/minecraft/world/entity/LivingEntity
    //   1226: ifeq -> 1246
    //   1229: aload #17
    //   1231: checkcast net/minecraft/world/entity/LivingEntity
    //   1234: astore #19
    //   1236: aload #19
    //   1238: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   1241: aload #14
    //   1243: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   1246: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #19	-> 0
    //   #20	-> 5
    //   #21	-> 6
    //   #22	-> 9
    //   #23	-> 12
    //   #24	-> 15
    //   #25	-> 20
    //   #26	-> 28
    //   #27	-> 38
    //   #28	-> 64
    //   #29	-> 90
    //   #31	-> 112
    //   #32	-> 138
    //   #33	-> 164
    //   #35	-> 185
    //   #36	-> 232
    //   #37	-> 254
    //   #38	-> 265
    //   #39	-> 297
    //   #40	-> 308
    //   #41	-> 313
    //   #42	-> 321
    //   #43	-> 343
    //   #44	-> 348
    //   #45	-> 356
    //   #46	-> 398
    //   #47	-> 403
    //   #48	-> 411
    //   #49	-> 453
    //   #50	-> 458
    //   #51	-> 466
    //   #52	-> 526
    //   #53	-> 552
    //   #54	-> 566
    //   #55	-> 620
    //   #56	-> 634
    //   #57	-> 646
    //   #58	-> 671
    //   #59	-> 676
    //   #62	-> 681
    //   #63	-> 688
    //   #64	-> 729
    //   #66	-> 750
    //   #67	-> 784
    //   #68	-> 789
    //   #71	-> 799
    //   #72	-> 803
    //   #73	-> 818
    //   #74	-> 833
    //   #75	-> 844
    //   #76	-> 859
    //   #80	-> 869
    //   #81	-> 885
    //   #82	-> 911
    //   #83	-> 939
    //   #84	-> 965
    //   #86	-> 995
    //   #90	-> 1004
    //   #91	-> 1015
    //   #92	-> 1037
    //   #93	-> 1054
    //   #94	-> 1065
    //   #95	-> 1106
    //   #97	-> 1127
    //   #98	-> 1161
    //   #99	-> 1166
    //   #102	-> 1176
    //   #103	-> 1180
    //   #104	-> 1195
    //   #105	-> 1210
    //   #106	-> 1221
    //   #107	-> 1236
    //   #114	-> 1246
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   53	11	15	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   79	33	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   127	11	15	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   153	32	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   200	8	15	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   371	17	16	_livEnt14	Lnet/minecraft/world/entity/LivingEntity;
    //   426	17	17	_livEnt15	Lnet/minecraft/world/entity/LivingEntity;
    //   481	8	18	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   507	8	19	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   541	25	20	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   583	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   609	25	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   703	11	16	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   765	11	18	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   784	15	17	_nbtTag	Lnet/minecraft/nbt/CompoundTag;
    //   818	26	18	_player	Lnet/minecraft/world/entity/player/Player;
    //   859	10	19	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   803	66	17	_entity	Lnet/minecraft/world/entity/Entity;
    //   900	39	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   954	38	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1080	11	16	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   1142	11	18	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   1161	15	17	_nbtTag	Lnet/minecraft/nbt/CompoundTag;
    //   1195	26	18	_player	Lnet/minecraft/world/entity/player/Player;
    //   1236	10	19	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   1180	66	17	_entity	Lnet/minecraft/world/entity/Entity;
    //   0	1247	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1247	1	x	D
    //   0	1247	3	y	D
    //   0	1247	5	z	D
    //   0	1247	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1238	8	rnd	D
    //   12	1235	10	tick	D
    //   15	1232	12	skill	D
    //   20	1227	14	item_a	Lnet/minecraft/world/item/ItemStack;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIInoTakumaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */