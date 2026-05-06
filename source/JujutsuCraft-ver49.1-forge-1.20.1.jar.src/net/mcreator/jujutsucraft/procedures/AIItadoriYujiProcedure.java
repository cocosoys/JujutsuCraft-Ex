package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIItadoriYujiProcedure {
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
    //   24: aload #7
    //   26: invokevirtual m_6084_ : ()Z
    //   29: ifeq -> 1588
    //   32: aload_0
    //   33: dload_1
    //   34: dload_3
    //   35: dload #5
    //   37: aload #7
    //   39: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   42: aload #7
    //   44: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiShinjukuEntity
    //   47: ifeq -> 63
    //   50: ldc2_w 18.0
    //   53: dstore #10
    //   55: ldc2_w 3.0
    //   58: dstore #12
    //   60: goto -> 94
    //   63: aload #7
    //   65: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiShibuyaEntity
    //   68: ifeq -> 84
    //   71: ldc2_w 10.0
    //   74: dstore #10
    //   76: ldc2_w 3.0
    //   79: dstore #12
    //   81: goto -> 94
    //   84: ldc2_w 7.0
    //   87: dstore #10
    //   89: ldc2_w 2.0
    //   92: dstore #12
    //   94: aload #7
    //   96: instanceof net/minecraft/world/entity/LivingEntity
    //   99: ifeq -> 120
    //   102: aload #7
    //   104: checkcast net/minecraft/world/entity/LivingEntity
    //   107: astore #20
    //   109: aload #20
    //   111: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   114: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   117: ifne -> 169
    //   120: aload #7
    //   122: instanceof net/minecraft/world/entity/LivingEntity
    //   125: ifeq -> 169
    //   128: aload #7
    //   130: checkcast net/minecraft/world/entity/LivingEntity
    //   133: astore #21
    //   135: aload #21
    //   137: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   140: invokevirtual m_5776_ : ()Z
    //   143: ifne -> 169
    //   146: aload #21
    //   148: new net/minecraft/world/effect/MobEffectInstance
    //   151: dup
    //   152: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   155: ldc 2147483647
    //   157: dload #10
    //   159: d2i
    //   160: iconst_0
    //   161: iconst_0
    //   162: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   165: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   168: pop
    //   169: aload #7
    //   171: instanceof net/minecraft/world/entity/LivingEntity
    //   174: ifeq -> 195
    //   177: aload #7
    //   179: checkcast net/minecraft/world/entity/LivingEntity
    //   182: astore #20
    //   184: aload #20
    //   186: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   189: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   192: ifne -> 244
    //   195: aload #7
    //   197: instanceof net/minecraft/world/entity/LivingEntity
    //   200: ifeq -> 244
    //   203: aload #7
    //   205: checkcast net/minecraft/world/entity/LivingEntity
    //   208: astore #21
    //   210: aload #21
    //   212: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   215: invokevirtual m_5776_ : ()Z
    //   218: ifne -> 244
    //   221: aload #21
    //   223: new net/minecraft/world/effect/MobEffectInstance
    //   226: dup
    //   227: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   230: ldc 2147483647
    //   232: dload #12
    //   234: d2i
    //   235: iconst_0
    //   236: iconst_0
    //   237: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   240: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   243: pop
    //   244: aload #7
    //   246: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiEntity
    //   249: ifeq -> 979
    //   252: aload #7
    //   254: instanceof net/minecraft/world/entity/LivingEntity
    //   257: ifeq -> 866
    //   260: aload #7
    //   262: checkcast net/minecraft/world/entity/LivingEntity
    //   265: astore #20
    //   267: aload #20
    //   269: getstatic net/minecraft/world/effect/MobEffects.f_19609_ : Lnet/minecraft/world/effect/MobEffect;
    //   272: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   275: ifeq -> 866
    //   278: aload #7
    //   280: instanceof net/minecraft/world/entity/LivingEntity
    //   283: ifeq -> 304
    //   286: aload #7
    //   288: checkcast net/minecraft/world/entity/LivingEntity
    //   291: astore #21
    //   293: aload #21
    //   295: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   298: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   301: goto -> 307
    //   304: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   307: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   310: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ITADORI_YUJI_PAPER_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   313: invokevirtual get : ()Ljava/lang/Object;
    //   316: if_acmpeq -> 979
    //   319: aload #7
    //   321: astore #22
    //   323: aload #22
    //   325: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   328: invokevirtual m_5776_ : ()Z
    //   331: ifne -> 425
    //   334: aload #22
    //   336: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   339: ifnull -> 425
    //   342: aload #22
    //   344: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   347: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   350: new net/minecraft/commands/CommandSourceStack
    //   353: dup
    //   354: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   357: aload #22
    //   359: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   362: aload #22
    //   364: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   367: aload #22
    //   369: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   372: instanceof net/minecraft/server/level/ServerLevel
    //   375: ifeq -> 389
    //   378: aload #22
    //   380: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   383: checkcast net/minecraft/server/level/ServerLevel
    //   386: goto -> 390
    //   389: aconst_null
    //   390: iconst_4
    //   391: aload #22
    //   393: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   396: invokeinterface getString : ()Ljava/lang/String;
    //   401: aload #22
    //   403: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   406: aload #22
    //   408: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   411: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   414: aload #22
    //   416: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   419: ldc 'effect give @s invisibility 1000000 0 true'
    //   421: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   424: pop
    //   425: aload #7
    //   427: astore #22
    //   429: aload #22
    //   431: instanceof net/minecraft/world/entity/player/Player
    //   434: ifeq -> 484
    //   437: aload #22
    //   439: checkcast net/minecraft/world/entity/player/Player
    //   442: astore #23
    //   444: aload #23
    //   446: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   449: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   452: iconst_3
    //   453: new net/minecraft/world/item/ItemStack
    //   456: dup
    //   457: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ITADORI_YUJI_PAPER_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   460: invokevirtual get : ()Ljava/lang/Object;
    //   463: checkcast net/minecraft/world/level/ItemLike
    //   466: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   469: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   472: pop
    //   473: aload #23
    //   475: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   478: invokevirtual m_6596_ : ()V
    //   481: goto -> 523
    //   484: aload #22
    //   486: instanceof net/minecraft/world/entity/LivingEntity
    //   489: ifeq -> 523
    //   492: aload #22
    //   494: checkcast net/minecraft/world/entity/LivingEntity
    //   497: astore #24
    //   499: aload #24
    //   501: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   504: new net/minecraft/world/item/ItemStack
    //   507: dup
    //   508: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ITADORI_YUJI_PAPER_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   511: invokevirtual get : ()Ljava/lang/Object;
    //   514: checkcast net/minecraft/world/level/ItemLike
    //   517: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   520: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   523: aload #7
    //   525: astore #22
    //   527: aload #22
    //   529: instanceof net/minecraft/world/entity/player/Player
    //   532: ifeq -> 569
    //   535: aload #22
    //   537: checkcast net/minecraft/world/entity/player/Player
    //   540: astore #23
    //   542: aload #23
    //   544: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   547: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   550: iconst_2
    //   551: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   554: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   557: pop
    //   558: aload #23
    //   560: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   563: invokevirtual m_6596_ : ()V
    //   566: goto -> 595
    //   569: aload #22
    //   571: instanceof net/minecraft/world/entity/LivingEntity
    //   574: ifeq -> 595
    //   577: aload #22
    //   579: checkcast net/minecraft/world/entity/LivingEntity
    //   582: astore #24
    //   584: aload #24
    //   586: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
    //   589: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   592: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   595: aload #7
    //   597: astore #22
    //   599: aload #22
    //   601: instanceof net/minecraft/world/entity/player/Player
    //   604: ifeq -> 641
    //   607: aload #22
    //   609: checkcast net/minecraft/world/entity/player/Player
    //   612: astore #23
    //   614: aload #23
    //   616: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   619: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   622: iconst_1
    //   623: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   626: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   629: pop
    //   630: aload #23
    //   632: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   635: invokevirtual m_6596_ : ()V
    //   638: goto -> 667
    //   641: aload #22
    //   643: instanceof net/minecraft/world/entity/LivingEntity
    //   646: ifeq -> 667
    //   649: aload #22
    //   651: checkcast net/minecraft/world/entity/LivingEntity
    //   654: astore #24
    //   656: aload #24
    //   658: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
    //   661: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   664: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   667: aload #7
    //   669: astore #22
    //   671: aload #22
    //   673: instanceof net/minecraft/world/entity/player/Player
    //   676: ifeq -> 713
    //   679: aload #22
    //   681: checkcast net/minecraft/world/entity/player/Player
    //   684: astore #23
    //   686: aload #23
    //   688: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   691: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   694: iconst_0
    //   695: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   698: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   701: pop
    //   702: aload #23
    //   704: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   707: invokevirtual m_6596_ : ()V
    //   710: goto -> 739
    //   713: aload #22
    //   715: instanceof net/minecraft/world/entity/LivingEntity
    //   718: ifeq -> 739
    //   721: aload #22
    //   723: checkcast net/minecraft/world/entity/LivingEntity
    //   726: astore #24
    //   728: aload #24
    //   730: getstatic net/minecraft/world/entity/EquipmentSlot.FEET : Lnet/minecraft/world/entity/EquipmentSlot;
    //   733: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   736: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   739: aload #7
    //   741: instanceof net/minecraft/world/entity/LivingEntity
    //   744: ifeq -> 801
    //   747: aload #7
    //   749: checkcast net/minecraft/world/entity/LivingEntity
    //   752: astore #22
    //   754: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   757: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   760: astore #23
    //   762: aload #23
    //   764: iconst_1
    //   765: invokevirtual m_41764_ : (I)V
    //   768: aload #22
    //   770: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   773: aload #23
    //   775: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   778: aload #22
    //   780: instanceof net/minecraft/world/entity/player/Player
    //   783: ifeq -> 801
    //   786: aload #22
    //   788: checkcast net/minecraft/world/entity/player/Player
    //   791: astore #24
    //   793: aload #24
    //   795: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   798: invokevirtual m_6596_ : ()V
    //   801: aload #7
    //   803: instanceof net/minecraft/world/entity/LivingEntity
    //   806: ifeq -> 863
    //   809: aload #7
    //   811: checkcast net/minecraft/world/entity/LivingEntity
    //   814: astore #22
    //   816: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   819: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   822: astore #23
    //   824: aload #23
    //   826: iconst_1
    //   827: invokevirtual m_41764_ : (I)V
    //   830: aload #22
    //   832: getstatic net/minecraft/world/InteractionHand.OFF_HAND : Lnet/minecraft/world/InteractionHand;
    //   835: aload #23
    //   837: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   840: aload #22
    //   842: instanceof net/minecraft/world/entity/player/Player
    //   845: ifeq -> 863
    //   848: aload #22
    //   850: checkcast net/minecraft/world/entity/player/Player
    //   853: astore #24
    //   855: aload #24
    //   857: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   860: invokevirtual m_6596_ : ()V
    //   863: goto -> 979
    //   866: aload #7
    //   868: instanceof net/minecraft/world/entity/LivingEntity
    //   871: ifeq -> 892
    //   874: aload #7
    //   876: checkcast net/minecraft/world/entity/LivingEntity
    //   879: astore #21
    //   881: aload #21
    //   883: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   886: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   889: goto -> 895
    //   892: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   895: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   898: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ITADORI_YUJI_PAPER_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   901: invokevirtual get : ()Ljava/lang/Object;
    //   904: if_acmpne -> 979
    //   907: aload #7
    //   909: astore #22
    //   911: aload #22
    //   913: instanceof net/minecraft/world/entity/player/Player
    //   916: ifeq -> 953
    //   919: aload #22
    //   921: checkcast net/minecraft/world/entity/player/Player
    //   924: astore #23
    //   926: aload #23
    //   928: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   931: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   934: iconst_3
    //   935: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   938: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   941: pop
    //   942: aload #23
    //   944: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   947: invokevirtual m_6596_ : ()V
    //   950: goto -> 979
    //   953: aload #22
    //   955: instanceof net/minecraft/world/entity/LivingEntity
    //   958: ifeq -> 979
    //   961: aload #22
    //   963: checkcast net/minecraft/world/entity/LivingEntity
    //   966: astore #24
    //   968: aload #24
    //   970: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   973: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   976: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   979: aload #7
    //   981: instanceof net/minecraft/world/entity/Mob
    //   984: ifeq -> 1002
    //   987: aload #7
    //   989: checkcast net/minecraft/world/entity/Mob
    //   992: astore #20
    //   994: aload #20
    //   996: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   999: goto -> 1003
    //   1002: aconst_null
    //   1003: instanceof net/minecraft/world/entity/LivingEntity
    //   1006: ifeq -> 1577
    //   1009: aload #7
    //   1011: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1014: ldc 'cnt_x'
    //   1016: aload #7
    //   1018: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1021: ldc 'cnt_x'
    //   1023: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1026: dconst_1
    //   1027: dadd
    //   1028: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1031: aload #7
    //   1033: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1036: ldc 'cnt_x'
    //   1038: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1041: ldc2_w 10.0
    //   1044: dcmpl
    //   1045: ifle -> 1588
    //   1048: aload #7
    //   1050: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1053: ldc 'skill'
    //   1055: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1058: dconst_0
    //   1059: dcmpl
    //   1060: ifne -> 1588
    //   1063: aload #7
    //   1065: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1068: ldc 'cnt_x'
    //   1070: dconst_0
    //   1071: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1074: aload #7
    //   1076: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1079: dstore #14
    //   1081: aload #7
    //   1083: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   1086: ifeq -> 1129
    //   1089: aload #7
    //   1091: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiShinjukuEntity
    //   1094: ifeq -> 1129
    //   1097: dload #14
    //   1099: ldc2_w 6.0
    //   1102: dcmpg
    //   1103: ifge -> 1129
    //   1106: invokestatic random : ()D
    //   1109: ldc2_w 0.1
    //   1112: dcmpg
    //   1113: ifge -> 1129
    //   1116: dconst_0
    //   1117: dstore #18
    //   1119: ldc2_w 2108.0
    //   1122: dstore #8
    //   1124: ldc2_w 100.0
    //   1127: dstore #16
    //   1129: aload #7
    //   1131: instanceof net/minecraft/world/entity/LivingEntity
    //   1134: ifeq -> 1161
    //   1137: aload #7
    //   1139: checkcast net/minecraft/world/entity/LivingEntity
    //   1142: astore #21
    //   1144: aload #21
    //   1146: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1149: invokevirtual get : ()Ljava/lang/Object;
    //   1152: checkcast net/minecraft/world/effect/MobEffect
    //   1155: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1158: ifne -> 1366
    //   1161: aload #7
    //   1163: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiShibuyaEntity
    //   1166: ifne -> 1177
    //   1169: aload #7
    //   1171: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiShinjukuEntity
    //   1174: ifeq -> 1302
    //   1177: aload #7
    //   1179: instanceof net/minecraft/world/entity/LivingEntity
    //   1182: ifeq -> 1200
    //   1185: aload #7
    //   1187: checkcast net/minecraft/world/entity/LivingEntity
    //   1190: astore #22
    //   1192: aload #22
    //   1194: invokevirtual m_21223_ : ()F
    //   1197: goto -> 1203
    //   1200: ldc_w -1.0
    //   1203: f2d
    //   1204: aload #7
    //   1206: instanceof net/minecraft/world/entity/LivingEntity
    //   1209: ifeq -> 1227
    //   1212: aload #7
    //   1214: checkcast net/minecraft/world/entity/LivingEntity
    //   1217: astore #23
    //   1219: aload #23
    //   1221: invokevirtual m_21233_ : ()F
    //   1224: goto -> 1230
    //   1227: ldc_w -1.0
    //   1230: f2d
    //   1231: ldc2_w 0.75
    //   1234: dmul
    //   1235: dcmpg
    //   1236: iflt -> 1257
    //   1239: aload #7
    //   1241: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1244: ldc_w 'cnt_target'
    //   1247: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1250: ldc2_w 1200.0
    //   1253: dcmpl
    //   1254: ifle -> 1302
    //   1257: aload #7
    //   1259: instanceof net/minecraft/world/entity/LivingEntity
    //   1262: ifeq -> 1289
    //   1265: aload #7
    //   1267: checkcast net/minecraft/world/entity/LivingEntity
    //   1270: astore #24
    //   1272: aload #24
    //   1274: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEEP_CONCENTRATION : Lnet/minecraftforge/registries/RegistryObject;
    //   1277: invokevirtual get : ()Ljava/lang/Object;
    //   1280: checkcast net/minecraft/world/effect/MobEffect
    //   1283: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1286: ifne -> 1302
    //   1289: dconst_1
    //   1290: dstore #18
    //   1292: ldc2_w 2118.0
    //   1295: dstore #8
    //   1297: ldc2_w 50.0
    //   1300: dstore #16
    //   1302: dload #14
    //   1304: ldc2_w 8.0
    //   1307: dcmpg
    //   1308: ifge -> 1334
    //   1311: invokestatic random : ()D
    //   1314: ldc2_w 0.2
    //   1317: dcmpg
    //   1318: ifge -> 1334
    //   1321: dconst_1
    //   1322: dstore #18
    //   1324: ldc2_w 2105.0
    //   1327: dstore #8
    //   1329: ldc2_w 25.0
    //   1332: dstore #16
    //   1334: invokestatic random : ()D
    //   1337: ldc2_w 0.2
    //   1340: dcmpg
    //   1341: ifge -> 1366
    //   1344: dload #14
    //   1346: ldc2_w 8.0
    //   1349: dcmpg
    //   1350: ifge -> 1366
    //   1353: dconst_1
    //   1354: dstore #18
    //   1356: ldc2_w 2106.0
    //   1359: dstore #8
    //   1361: ldc2_w 50.0
    //   1364: dstore #16
    //   1366: dload #8
    //   1368: dconst_0
    //   1369: dcmpl
    //   1370: ifle -> 1568
    //   1373: aload #7
    //   1375: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1378: aload #7
    //   1380: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1383: ldc 'skill'
    //   1385: dload #8
    //   1387: invokestatic round : (D)J
    //   1390: l2d
    //   1391: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1394: aload #7
    //   1396: instanceof net/minecraft/world/entity/LivingEntity
    //   1399: ifeq -> 1447
    //   1402: aload #7
    //   1404: checkcast net/minecraft/world/entity/LivingEntity
    //   1407: astore #21
    //   1409: aload #21
    //   1411: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1414: invokevirtual m_5776_ : ()Z
    //   1417: ifne -> 1447
    //   1420: aload #21
    //   1422: new net/minecraft/world/effect/MobEffectInstance
    //   1425: dup
    //   1426: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1429: invokevirtual get : ()Ljava/lang/Object;
    //   1432: checkcast net/minecraft/world/effect/MobEffect
    //   1435: ldc 2147483647
    //   1437: iconst_0
    //   1438: iconst_0
    //   1439: iconst_0
    //   1440: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1443: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1446: pop
    //   1447: dload #18
    //   1449: dconst_0
    //   1450: dcmpl
    //   1451: ifle -> 1511
    //   1454: aload #7
    //   1456: instanceof net/minecraft/world/entity/LivingEntity
    //   1459: ifeq -> 1508
    //   1462: aload #7
    //   1464: checkcast net/minecraft/world/entity/LivingEntity
    //   1467: astore #21
    //   1469: aload #21
    //   1471: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1474: invokevirtual m_5776_ : ()Z
    //   1477: ifne -> 1508
    //   1480: aload #21
    //   1482: new net/minecraft/world/effect/MobEffectInstance
    //   1485: dup
    //   1486: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1489: invokevirtual get : ()Ljava/lang/Object;
    //   1492: checkcast net/minecraft/world/effect/MobEffect
    //   1495: dload #16
    //   1497: d2i
    //   1498: iconst_0
    //   1499: iconst_0
    //   1500: iconst_0
    //   1501: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1504: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1507: pop
    //   1508: goto -> 1588
    //   1511: aload #7
    //   1513: instanceof net/minecraft/world/entity/LivingEntity
    //   1516: ifeq -> 1565
    //   1519: aload #7
    //   1521: checkcast net/minecraft/world/entity/LivingEntity
    //   1524: astore #21
    //   1526: aload #21
    //   1528: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1531: invokevirtual m_5776_ : ()Z
    //   1534: ifne -> 1565
    //   1537: aload #21
    //   1539: new net/minecraft/world/effect/MobEffectInstance
    //   1542: dup
    //   1543: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1546: invokevirtual get : ()Ljava/lang/Object;
    //   1549: checkcast net/minecraft/world/effect/MobEffect
    //   1552: dload #16
    //   1554: d2i
    //   1555: iconst_0
    //   1556: iconst_0
    //   1557: iconst_0
    //   1558: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1561: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1564: pop
    //   1565: goto -> 1588
    //   1568: aload_0
    //   1569: aload #7
    //   1571: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1574: goto -> 1588
    //   1577: aload #7
    //   1579: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1582: ldc 'cnt_x'
    //   1584: dconst_0
    //   1585: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1588: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #25	-> 0
    //   #26	-> 5
    //   #27	-> 6
    //   #28	-> 9
    //   #29	-> 12
    //   #30	-> 15
    //   #31	-> 18
    //   #32	-> 21
    //   #33	-> 24
    //   #34	-> 32
    //   #35	-> 42
    //   #36	-> 50
    //   #37	-> 55
    //   #38	-> 63
    //   #39	-> 71
    //   #40	-> 76
    //   #42	-> 84
    //   #43	-> 89
    //   #45	-> 94
    //   #46	-> 120
    //   #47	-> 146
    //   #49	-> 169
    //   #50	-> 195
    //   #51	-> 221
    //   #53	-> 244
    //   #54	-> 252
    //   #55	-> 278
    //   #57	-> 319
    //   #58	-> 323
    //   #59	-> 342
    //   #60	-> 393
    //   #59	-> 421
    //   #64	-> 425
    //   #65	-> 429
    //   #66	-> 444
    //   #67	-> 473
    //   #68	-> 484
    //   #69	-> 499
    //   #73	-> 523
    //   #74	-> 527
    //   #75	-> 542
    //   #76	-> 558
    //   #77	-> 569
    //   #78	-> 584
    //   #82	-> 595
    //   #83	-> 599
    //   #84	-> 614
    //   #85	-> 630
    //   #86	-> 641
    //   #87	-> 656
    //   #91	-> 667
    //   #92	-> 671
    //   #93	-> 686
    //   #94	-> 702
    //   #95	-> 713
    //   #96	-> 728
    //   #99	-> 739
    //   #100	-> 754
    //   #101	-> 762
    //   #102	-> 768
    //   #103	-> 778
    //   #104	-> 793
    //   #106	-> 801
    //   #107	-> 816
    //   #108	-> 824
    //   #109	-> 830
    //   #110	-> 840
    //   #111	-> 855
    //   #112	-> 863
    //   #115	-> 866
    //   #117	-> 907
    //   #118	-> 911
    //   #119	-> 926
    //   #120	-> 942
    //   #121	-> 953
    //   #122	-> 968
    //   #128	-> 979
    //   #129	-> 1009
    //   #130	-> 1031
    //   #131	-> 1063
    //   #132	-> 1074
    //   #133	-> 1081
    //   #134	-> 1089
    //   #135	-> 1097
    //   #136	-> 1106
    //   #137	-> 1116
    //   #138	-> 1119
    //   #139	-> 1124
    //   #144	-> 1129
    //   #145	-> 1161
    //   #146	-> 1177
    //   #147	-> 1257
    //   #148	-> 1289
    //   #149	-> 1292
    //   #150	-> 1297
    //   #153	-> 1302
    //   #154	-> 1311
    //   #155	-> 1321
    //   #156	-> 1324
    //   #157	-> 1329
    //   #160	-> 1334
    //   #161	-> 1353
    //   #162	-> 1356
    //   #163	-> 1361
    //   #166	-> 1366
    //   #167	-> 1373
    //   #168	-> 1378
    //   #169	-> 1394
    //   #170	-> 1420
    //   #171	-> 1447
    //   #172	-> 1454
    //   #173	-> 1480
    //   #175	-> 1511
    //   #176	-> 1537
    //   #179	-> 1568
    //   #183	-> 1577
    //   #186	-> 1588
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   109	11	20	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   135	34	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   184	11	20	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   210	34	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   293	11	21	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   323	102	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   444	40	23	_player	Lnet/minecraft/world/entity/player/Player;
    //   499	24	24	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   429	94	22	_entity	Lnet/minecraft/world/entity/Entity;
    //   542	27	23	_player	Lnet/minecraft/world/entity/player/Player;
    //   584	11	24	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   527	68	22	_entity	Lnet/minecraft/world/entity/Entity;
    //   614	27	23	_player	Lnet/minecraft/world/entity/player/Player;
    //   656	11	24	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   599	68	22	_entity	Lnet/minecraft/world/entity/Entity;
    //   686	27	23	_player	Lnet/minecraft/world/entity/player/Player;
    //   728	11	24	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   671	68	22	_entity	Lnet/minecraft/world/entity/Entity;
    //   793	8	24	_player	Lnet/minecraft/world/entity/player/Player;
    //   762	39	23	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   754	47	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   855	8	24	_player	Lnet/minecraft/world/entity/player/Player;
    //   824	39	23	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   816	47	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   267	599	20	_livEnt8	Lnet/minecraft/world/entity/LivingEntity;
    //   881	11	21	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   926	27	23	_player	Lnet/minecraft/world/entity/player/Player;
    //   968	11	24	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   911	68	22	_entity	Lnet/minecraft/world/entity/Entity;
    //   994	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1144	17	21	_livEnt35	Lnet/minecraft/world/entity/LivingEntity;
    //   1192	8	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1219	8	23	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1272	17	24	_livEnt41	Lnet/minecraft/world/entity/LivingEntity;
    //   1409	38	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1469	39	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1526	39	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1589	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1589	1	x	D
    //   0	1589	3	y	D
    //   0	1589	5	z	D
    //   0	1589	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1580	8	rnd	D
    //   12	1577	10	lv_st	D
    //   15	1574	12	lv_df	D
    //   18	1571	14	distance	D
    //   21	1568	16	tick	D
    //   24	1565	18	level	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIItadoriYujiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */