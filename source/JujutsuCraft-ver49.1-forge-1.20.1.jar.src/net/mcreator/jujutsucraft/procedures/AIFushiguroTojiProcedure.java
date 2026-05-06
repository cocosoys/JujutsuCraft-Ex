package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIFushiguroTojiProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   9: astore #8
    //   11: iconst_0
    //   12: istore #9
    //   14: iconst_0
    //   15: istore #10
    //   17: dconst_0
    //   18: dstore #11
    //   20: dconst_0
    //   21: dstore #13
    //   23: dconst_0
    //   24: dstore #15
    //   26: dconst_0
    //   27: dstore #17
    //   29: aload #7
    //   31: invokevirtual m_6084_ : ()Z
    //   34: ifeq -> 1457
    //   37: aload_0
    //   38: dload_1
    //   39: dload_3
    //   40: dload #5
    //   42: aload #7
    //   44: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   47: aload #7
    //   49: instanceof net/minecraft/world/entity/LivingEntity
    //   52: ifeq -> 73
    //   55: aload #7
    //   57: checkcast net/minecraft/world/entity/LivingEntity
    //   60: astore #19
    //   62: aload #19
    //   64: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   67: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   70: ifne -> 121
    //   73: aload #7
    //   75: instanceof net/minecraft/world/entity/LivingEntity
    //   78: ifeq -> 121
    //   81: aload #7
    //   83: checkcast net/minecraft/world/entity/LivingEntity
    //   86: astore #20
    //   88: aload #20
    //   90: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   93: invokevirtual m_5776_ : ()Z
    //   96: ifne -> 121
    //   99: aload #20
    //   101: new net/minecraft/world/effect/MobEffectInstance
    //   104: dup
    //   105: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   108: ldc 2147483647
    //   110: bipush #25
    //   112: iconst_0
    //   113: iconst_0
    //   114: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   117: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   120: pop
    //   121: aload #7
    //   123: instanceof net/minecraft/world/entity/LivingEntity
    //   126: ifeq -> 147
    //   129: aload #7
    //   131: checkcast net/minecraft/world/entity/LivingEntity
    //   134: astore #19
    //   136: aload #19
    //   138: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   141: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   144: ifne -> 194
    //   147: aload #7
    //   149: instanceof net/minecraft/world/entity/LivingEntity
    //   152: ifeq -> 194
    //   155: aload #7
    //   157: checkcast net/minecraft/world/entity/LivingEntity
    //   160: astore #20
    //   162: aload #20
    //   164: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   167: invokevirtual m_5776_ : ()Z
    //   170: ifne -> 194
    //   173: aload #20
    //   175: new net/minecraft/world/effect/MobEffectInstance
    //   178: dup
    //   179: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   182: ldc 2147483647
    //   184: iconst_3
    //   185: iconst_0
    //   186: iconst_0
    //   187: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   190: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   193: pop
    //   194: aload #7
    //   196: instanceof net/minecraft/world/entity/LivingEntity
    //   199: ifeq -> 226
    //   202: aload #7
    //   204: checkcast net/minecraft/world/entity/LivingEntity
    //   207: astore #19
    //   209: aload #19
    //   211: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   214: invokevirtual get : ()Ljava/lang/Object;
    //   217: checkcast net/minecraft/world/effect/MobEffect
    //   220: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   223: ifne -> 279
    //   226: aload #7
    //   228: instanceof net/minecraft/world/entity/LivingEntity
    //   231: ifeq -> 279
    //   234: aload #7
    //   236: checkcast net/minecraft/world/entity/LivingEntity
    //   239: astore #20
    //   241: aload #20
    //   243: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   246: invokevirtual m_5776_ : ()Z
    //   249: ifne -> 279
    //   252: aload #20
    //   254: new net/minecraft/world/effect/MobEffectInstance
    //   257: dup
    //   258: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   261: invokevirtual get : ()Ljava/lang/Object;
    //   264: checkcast net/minecraft/world/effect/MobEffect
    //   267: ldc 2147483647
    //   269: iconst_4
    //   270: iconst_0
    //   271: iconst_0
    //   272: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   275: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   278: pop
    //   279: aload #7
    //   281: instanceof net/minecraft/world/entity/Mob
    //   284: ifeq -> 302
    //   287: aload #7
    //   289: checkcast net/minecraft/world/entity/Mob
    //   292: astore #19
    //   294: aload #19
    //   296: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   299: goto -> 303
    //   302: aconst_null
    //   303: instanceof net/minecraft/world/entity/LivingEntity
    //   306: ifeq -> 1446
    //   309: aload #7
    //   311: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   314: ldc 'cnt_x'
    //   316: aload #7
    //   318: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   321: ldc 'cnt_x'
    //   323: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   326: dconst_1
    //   327: dadd
    //   328: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   331: aload #7
    //   333: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   336: ldc 'cnt_x'
    //   338: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   341: ldc2_w 10.0
    //   344: dcmpl
    //   345: ifle -> 1457
    //   348: aload #7
    //   350: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   353: ldc 'skill'
    //   355: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   358: dconst_0
    //   359: dcmpl
    //   360: ifne -> 1457
    //   363: aload #7
    //   365: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   368: ldc 'cnt_x'
    //   370: ldc2_w 5.0
    //   373: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   376: aload #7
    //   378: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   381: aload_0
    //   382: aload #7
    //   384: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   387: aload #7
    //   389: instanceof net/mcreator/jujutsucraft/entity/FushiguroTojiEntity
    //   392: ifeq -> 1457
    //   395: aload #7
    //   397: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   400: ldc 'Armoury'
    //   402: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   405: ifne -> 550
    //   408: aload #7
    //   410: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   413: ldc 'Armoury'
    //   415: iconst_1
    //   416: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   419: aload #7
    //   421: astore #20
    //   423: aload #20
    //   425: instanceof net/minecraft/world/entity/player/Player
    //   428: ifeq -> 478
    //   431: aload #20
    //   433: checkcast net/minecraft/world/entity/player/Player
    //   436: astore #21
    //   438: aload #21
    //   440: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   443: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   446: iconst_2
    //   447: new net/minecraft/world/item/ItemStack
    //   450: dup
    //   451: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.CURSED_SPIRIT_ARMOURY_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
    //   454: invokevirtual get : ()Ljava/lang/Object;
    //   457: checkcast net/minecraft/world/level/ItemLike
    //   460: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   463: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   466: pop
    //   467: aload #21
    //   469: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   472: invokevirtual m_6596_ : ()V
    //   475: goto -> 517
    //   478: aload #20
    //   480: instanceof net/minecraft/world/entity/LivingEntity
    //   483: ifeq -> 517
    //   486: aload #20
    //   488: checkcast net/minecraft/world/entity/LivingEntity
    //   491: astore #22
    //   493: aload #22
    //   495: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
    //   498: new net/minecraft/world/item/ItemStack
    //   501: dup
    //   502: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.CURSED_SPIRIT_ARMOURY_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
    //   505: invokevirtual get : ()Ljava/lang/Object;
    //   508: checkcast net/minecraft/world/level/ItemLike
    //   511: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   514: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   517: aload #7
    //   519: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   522: ldc 'HasWeapon1'
    //   524: iconst_1
    //   525: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   528: aload #7
    //   530: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   533: ldc 'HasWeapon2'
    //   535: iconst_1
    //   536: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   539: aload #7
    //   541: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   544: ldc 'HasWeapon3'
    //   546: iconst_1
    //   547: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   550: aload #7
    //   552: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   555: ldc 'skill'
    //   557: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   560: dconst_0
    //   561: dcmpl
    //   562: ifeq -> 1457
    //   565: aload #7
    //   567: instanceof net/minecraft/world/entity/LivingEntity
    //   570: ifeq -> 591
    //   573: aload #7
    //   575: checkcast net/minecraft/world/entity/LivingEntity
    //   578: astore #20
    //   580: aload #20
    //   582: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
    //   585: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   588: goto -> 594
    //   591: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   594: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   597: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.CURSED_SPIRIT_ARMOURY_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
    //   600: invokevirtual get : ()Ljava/lang/Object;
    //   603: if_acmpne -> 1457
    //   606: aload #7
    //   608: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   611: ldc 'HasWeapon1'
    //   613: aload #7
    //   615: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   618: ldc 'HasWeapon1'
    //   620: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   623: ifne -> 664
    //   626: aload #7
    //   628: instanceof net/minecraft/world/entity/LivingEntity
    //   631: ifeq -> 649
    //   634: aload #7
    //   636: checkcast net/minecraft/world/entity/LivingEntity
    //   639: astore #21
    //   641: aload #21
    //   643: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   646: goto -> 652
    //   649: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   652: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   655: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.PLAYFUL_CLOUD : Lnet/minecraftforge/registries/RegistryObject;
    //   658: invokevirtual get : ()Ljava/lang/Object;
    //   661: if_acmpne -> 668
    //   664: iconst_1
    //   665: goto -> 669
    //   668: iconst_0
    //   669: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   672: aload #7
    //   674: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   677: ldc 'HasWeapon2'
    //   679: aload #7
    //   681: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   684: ldc 'HasWeapon2'
    //   686: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   689: ifne -> 730
    //   692: aload #7
    //   694: instanceof net/minecraft/world/entity/LivingEntity
    //   697: ifeq -> 715
    //   700: aload #7
    //   702: checkcast net/minecraft/world/entity/LivingEntity
    //   705: astore #21
    //   707: aload #21
    //   709: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   712: goto -> 718
    //   715: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   718: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   721: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INVERTED_SPEAR_OF_HEAVEN : Lnet/minecraftforge/registries/RegistryObject;
    //   724: invokevirtual get : ()Ljava/lang/Object;
    //   727: if_acmpne -> 734
    //   730: iconst_1
    //   731: goto -> 735
    //   734: iconst_0
    //   735: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   738: aload #7
    //   740: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   743: ldc 'HasWeapon3'
    //   745: aload #7
    //   747: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   750: ldc 'HasWeapon3'
    //   752: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   755: ifne -> 796
    //   758: aload #7
    //   760: instanceof net/minecraft/world/entity/LivingEntity
    //   763: ifeq -> 781
    //   766: aload #7
    //   768: checkcast net/minecraft/world/entity/LivingEntity
    //   771: astore #21
    //   773: aload #21
    //   775: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   778: goto -> 784
    //   781: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   784: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   787: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SPLIT_SOUL_KATANA : Lnet/minecraftforge/registries/RegistryObject;
    //   790: invokevirtual get : ()Ljava/lang/Object;
    //   793: if_acmpne -> 800
    //   796: iconst_1
    //   797: goto -> 801
    //   800: iconst_0
    //   801: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   804: aload #7
    //   806: instanceof net/minecraft/world/entity/Mob
    //   809: ifeq -> 827
    //   812: aload #7
    //   814: checkcast net/minecraft/world/entity/Mob
    //   817: astore #21
    //   819: aload #21
    //   821: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   824: goto -> 828
    //   827: aconst_null
    //   828: astore #25
    //   830: aload #25
    //   832: instanceof net/minecraft/world/entity/LivingEntity
    //   835: ifeq -> 862
    //   838: aload #25
    //   840: checkcast net/minecraft/world/entity/LivingEntity
    //   843: astore #22
    //   845: aload #22
    //   847: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   850: invokevirtual get : ()Ljava/lang/Object;
    //   853: checkcast net/minecraft/world/effect/MobEffect
    //   856: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   859: ifne -> 922
    //   862: aload #7
    //   864: instanceof net/minecraft/world/entity/Mob
    //   867: ifeq -> 885
    //   870: aload #7
    //   872: checkcast net/minecraft/world/entity/Mob
    //   875: astore #23
    //   877: aload #23
    //   879: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   882: goto -> 886
    //   885: aconst_null
    //   886: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
    //   889: ifne -> 922
    //   892: aload #7
    //   894: instanceof net/minecraft/world/entity/Mob
    //   897: ifeq -> 915
    //   900: aload #7
    //   902: checkcast net/minecraft/world/entity/Mob
    //   905: astore #24
    //   907: aload #24
    //   909: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   912: goto -> 916
    //   915: aconst_null
    //   916: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruEntity
    //   919: ifeq -> 1011
    //   922: aload #7
    //   924: instanceof net/minecraft/world/entity/LivingEntity
    //   927: ifeq -> 945
    //   930: aload #7
    //   932: checkcast net/minecraft/world/entity/LivingEntity
    //   935: astore #25
    //   937: aload #25
    //   939: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   942: goto -> 948
    //   945: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   948: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   951: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INVERTED_SPEAR_OF_HEAVEN : Lnet/minecraftforge/registries/RegistryObject;
    //   954: invokevirtual get : ()Ljava/lang/Object;
    //   957: if_acmpne -> 963
    //   960: goto -> 987
    //   963: aload #7
    //   965: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   968: ldc 'HasWeapon2'
    //   970: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   973: ifeq -> 987
    //   976: aload #7
    //   978: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   981: ldc 'HasWeapon2'
    //   983: iconst_0
    //   984: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   987: new net/minecraft/world/item/ItemStack
    //   990: dup
    //   991: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INVERTED_SPEAR_OF_HEAVEN : Lnet/minecraftforge/registries/RegistryObject;
    //   994: invokevirtual get : ()Ljava/lang/Object;
    //   997: checkcast net/minecraft/world/level/ItemLike
    //   1000: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   1003: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1006: astore #8
    //   1008: goto -> 1368
    //   1011: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1014: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1017: astore #8
    //   1019: iconst_0
    //   1020: istore #25
    //   1022: iload #25
    //   1024: bipush #16
    //   1026: if_icmpge -> 1368
    //   1029: invokestatic random : ()D
    //   1032: ldc2_w 3.0
    //   1035: dmul
    //   1036: invokestatic ceil : (D)D
    //   1039: dstore #11
    //   1041: dload #11
    //   1043: dconst_1
    //   1044: dcmpl
    //   1045: ifne -> 1096
    //   1048: aload #7
    //   1050: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1053: ldc 'HasWeapon1'
    //   1055: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1058: ifeq -> 1345
    //   1061: aload #7
    //   1063: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1066: ldc 'HasWeapon1'
    //   1068: iconst_0
    //   1069: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1072: new net/minecraft/world/item/ItemStack
    //   1075: dup
    //   1076: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.PLAYFUL_CLOUD : Lnet/minecraftforge/registries/RegistryObject;
    //   1079: invokevirtual get : ()Ljava/lang/Object;
    //   1082: checkcast net/minecraft/world/level/ItemLike
    //   1085: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   1088: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1091: astore #8
    //   1093: goto -> 1345
    //   1096: dload #11
    //   1098: ldc2_w 2.0
    //   1101: dcmpl
    //   1102: ifne -> 1291
    //   1105: aload #7
    //   1107: instanceof net/minecraft/world/entity/Mob
    //   1110: ifeq -> 1128
    //   1113: aload #7
    //   1115: checkcast net/minecraft/world/entity/Mob
    //   1118: astore #26
    //   1120: aload #26
    //   1122: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1125: goto -> 1129
    //   1128: aconst_null
    //   1129: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1132: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1135: new net/minecraft/resources/ResourceLocation
    //   1138: dup
    //   1139: ldc 'forge:no_curse_power'
    //   1141: invokespecial <init> : (Ljava/lang/String;)V
    //   1144: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1147: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1150: ifeq -> 1156
    //   1153: goto -> 1362
    //   1156: aload #7
    //   1158: instanceof net/minecraft/world/entity/Mob
    //   1161: ifeq -> 1179
    //   1164: aload #7
    //   1166: checkcast net/minecraft/world/entity/Mob
    //   1169: astore #27
    //   1171: aload #27
    //   1173: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1176: goto -> 1180
    //   1179: aconst_null
    //   1180: instanceof net/minecraft/world/entity/player/Player
    //   1183: ifeq -> 1243
    //   1186: aload #7
    //   1188: instanceof net/minecraft/world/entity/Mob
    //   1191: ifeq -> 1209
    //   1194: aload #7
    //   1196: checkcast net/minecraft/world/entity/Mob
    //   1199: astore #28
    //   1201: aload #28
    //   1203: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1206: goto -> 1210
    //   1209: aconst_null
    //   1210: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1213: aconst_null
    //   1214: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1217: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1220: dup
    //   1221: invokespecial <init> : ()V
    //   1224: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1227: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1230: getfield PlayerCursePowerFormer : D
    //   1233: ldc2_w 100.0
    //   1236: dcmpg
    //   1237: ifge -> 1243
    //   1240: goto -> 1362
    //   1243: aload #7
    //   1245: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1248: ldc 'HasWeapon2'
    //   1250: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1253: ifeq -> 1345
    //   1256: aload #7
    //   1258: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1261: ldc 'HasWeapon2'
    //   1263: iconst_0
    //   1264: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1267: new net/minecraft/world/item/ItemStack
    //   1270: dup
    //   1271: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INVERTED_SPEAR_OF_HEAVEN : Lnet/minecraftforge/registries/RegistryObject;
    //   1274: invokevirtual get : ()Ljava/lang/Object;
    //   1277: checkcast net/minecraft/world/level/ItemLike
    //   1280: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   1283: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1286: astore #8
    //   1288: goto -> 1345
    //   1291: dload #11
    //   1293: ldc2_w 3.0
    //   1296: dcmpl
    //   1297: ifne -> 1345
    //   1300: aload #7
    //   1302: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1305: ldc 'HasWeapon3'
    //   1307: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1310: ifeq -> 1345
    //   1313: aload #7
    //   1315: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1318: ldc 'HasWeapon3'
    //   1320: iconst_0
    //   1321: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1324: new net/minecraft/world/item/ItemStack
    //   1327: dup
    //   1328: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SPLIT_SOUL_KATANA : Lnet/minecraftforge/registries/RegistryObject;
    //   1331: invokevirtual get : ()Ljava/lang/Object;
    //   1334: checkcast net/minecraft/world/level/ItemLike
    //   1337: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   1340: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1343: astore #8
    //   1345: aload #8
    //   1347: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1350: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1353: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1356: if_acmpeq -> 1362
    //   1359: goto -> 1368
    //   1362: iinc #25, 1
    //   1365: goto -> 1022
    //   1368: aload #8
    //   1370: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1373: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1376: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1379: if_acmpeq -> 1457
    //   1382: aload #7
    //   1384: instanceof net/minecraft/world/entity/LivingEntity
    //   1387: ifeq -> 1443
    //   1390: aload #7
    //   1392: checkcast net/minecraft/world/entity/LivingEntity
    //   1395: astore #21
    //   1397: aload #8
    //   1399: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1402: astore #22
    //   1404: aload #22
    //   1406: iconst_1
    //   1407: invokevirtual m_41764_ : (I)V
    //   1410: aload #21
    //   1412: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1415: aload #22
    //   1417: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   1420: aload #21
    //   1422: instanceof net/minecraft/world/entity/player/Player
    //   1425: ifeq -> 1443
    //   1428: aload #21
    //   1430: checkcast net/minecraft/world/entity/player/Player
    //   1433: astore #23
    //   1435: aload #23
    //   1437: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1440: invokevirtual m_6596_ : ()V
    //   1443: goto -> 1457
    //   1446: aload #7
    //   1448: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1451: ldc 'cnt_x'
    //   1453: dconst_0
    //   1454: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1457: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #26	-> 0
    //   #27	-> 5
    //   #28	-> 6
    //   #29	-> 11
    //   #30	-> 14
    //   #31	-> 17
    //   #32	-> 20
    //   #33	-> 23
    //   #34	-> 26
    //   #35	-> 29
    //   #36	-> 37
    //   #37	-> 47
    //   #38	-> 73
    //   #39	-> 99
    //   #41	-> 121
    //   #42	-> 147
    //   #43	-> 173
    //   #45	-> 194
    //   #46	-> 226
    //   #47	-> 252
    //   #49	-> 279
    //   #50	-> 309
    //   #51	-> 331
    //   #52	-> 363
    //   #53	-> 376
    //   #54	-> 381
    //   #55	-> 387
    //   #56	-> 395
    //   #57	-> 408
    //   #59	-> 419
    //   #60	-> 423
    //   #61	-> 438
    //   #62	-> 467
    //   #63	-> 478
    //   #64	-> 493
    //   #67	-> 517
    //   #68	-> 528
    //   #69	-> 539
    //   #71	-> 550
    //   #72	-> 565
    //   #73	-> 606
    //   #74	-> 613
    //   #73	-> 669
    //   #75	-> 672
    //   #76	-> 679
    //   #75	-> 735
    //   #77	-> 738
    //   #78	-> 745
    //   #77	-> 801
    //   #79	-> 804
    //   #80	-> 862
    //   #81	-> 892
    //   #82	-> 922
    //   #84	-> 965
    //   #85	-> 976
    //   #87	-> 987
    //   #89	-> 1011
    //   #90	-> 1019
    //   #91	-> 1029
    //   #92	-> 1041
    //   #93	-> 1048
    //   #94	-> 1061
    //   #95	-> 1072
    //   #97	-> 1096
    //   #98	-> 1105
    //   #99	-> 1153
    //   #100	-> 1156
    //   #101	-> 1186
    //   #102	-> 1224
    //   #103	-> 1240
    //   #106	-> 1243
    //   #107	-> 1256
    //   #108	-> 1267
    //   #110	-> 1291
    //   #111	-> 1300
    //   #112	-> 1313
    //   #113	-> 1324
    //   #116	-> 1345
    //   #117	-> 1359
    //   #90	-> 1362
    //   #121	-> 1368
    //   #122	-> 1382
    //   #123	-> 1397
    //   #124	-> 1404
    //   #125	-> 1410
    //   #126	-> 1420
    //   #127	-> 1435
    //   #128	-> 1443
    //   #135	-> 1446
    //   #138	-> 1457
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   62	11	19	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   88	33	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   136	11	19	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   162	32	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   209	17	19	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   241	38	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   294	8	19	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   438	40	21	_player	Lnet/minecraft/world/entity/player/Player;
    //   493	24	22	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   423	94	20	_entity	Lnet/minecraft/world/entity/Entity;
    //   580	11	20	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   641	8	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   707	8	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   773	8	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   819	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   845	17	22	_livEnt37	Lnet/minecraft/world/entity/LivingEntity;
    //   877	8	23	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   907	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   937	8	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1120	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1171	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1201	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1022	346	25	index0	I
    //   1435	8	23	_player	Lnet/minecraft/world/entity/player/Player;
    //   1404	39	22	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   1397	46	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1458	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1458	1	x	D
    //   0	1458	3	y	D
    //   0	1458	5	z	D
    //   0	1458	7	entity	Lnet/minecraft/world/entity/Entity;
    //   11	1447	8	setItemA	Lnet/minecraft/world/item/ItemStack;
    //   14	1444	9	StrongEnemy	Z
    //   17	1441	10	awaked	Z
    //   20	1438	11	rnd	D
    //   23	1435	13	level_strength	D
    //   26	1432	15	level_resistance	D
    //   29	1429	17	level_physical_gifted	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIFushiguroTojiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */