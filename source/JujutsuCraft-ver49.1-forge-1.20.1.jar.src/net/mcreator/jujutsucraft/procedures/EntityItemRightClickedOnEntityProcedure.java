package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class EntityItemRightClickedOnEntityProcedure {
  public static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnull -> 8
    //   4: aload_2
    //   5: ifnonnull -> 9
    //   8: return
    //   9: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   12: astore_3
    //   13: dconst_0
    //   14: dstore #4
    //   16: dconst_0
    //   17: dstore #6
    //   19: iconst_0
    //   20: istore #8
    //   22: iconst_0
    //   23: istore #8
    //   25: aload_1
    //   26: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   29: ldc 'OWNER_UUID'
    //   31: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   34: ldc ''
    //   36: invokevirtual equals : (Ljava/lang/Object;)Z
    //   39: ifne -> 85
    //   42: aload_1
    //   43: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   46: ldc 'OWNER_UUID'
    //   48: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   51: aload_2
    //   52: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   55: invokevirtual equals : (Ljava/lang/Object;)Z
    //   58: ifne -> 85
    //   61: aload_2
    //   62: instanceof net/minecraft/world/entity/player/Player
    //   65: ifeq -> 88
    //   68: aload_2
    //   69: checkcast net/minecraft/world/entity/player/Player
    //   72: astore #9
    //   74: aload #9
    //   76: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   79: getfield f_35937_ : Z
    //   82: ifeq -> 88
    //   85: iconst_1
    //   86: istore #8
    //   88: ldc2_w -200.0
    //   91: dstore #4
    //   93: iload #8
    //   95: ifeq -> 161
    //   98: aload_0
    //   99: instanceof net/minecraft/server/level/ServerLevel
    //   102: ifeq -> 161
    //   105: aload_0
    //   106: checkcast net/minecraft/server/level/ServerLevel
    //   109: astore #9
    //   111: getstatic net/minecraft/world/entity/EntityType.f_20549_ : Lnet/minecraft/world/entity/EntityType;
    //   114: aload #9
    //   116: aload_1
    //   117: invokevirtual m_20185_ : ()D
    //   120: dload #4
    //   122: aload_1
    //   123: invokevirtual m_20189_ : ()D
    //   126: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   129: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   132: invokevirtual m_262496_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;)Lnet/minecraft/world/entity/Entity;
    //   135: astore #10
    //   137: aload #10
    //   139: ifnull -> 161
    //   142: aload #10
    //   144: aload_0
    //   145: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   150: invokeinterface m_188501_ : ()F
    //   155: ldc 360.0
    //   157: fmul
    //   158: invokevirtual m_146922_ : (F)V
    //   161: iconst_0
    //   162: istore #8
    //   164: new net/minecraft/world/phys/Vec3
    //   167: dup
    //   168: aload_1
    //   169: invokevirtual m_20185_ : ()D
    //   172: dload #4
    //   174: aload_1
    //   175: invokevirtual m_20189_ : ()D
    //   178: invokespecial <init> : (DDD)V
    //   181: astore #9
    //   183: aload_0
    //   184: ldc net/minecraft/world/entity/Entity
    //   186: new net/minecraft/world/phys/AABB
    //   189: dup
    //   190: aload #9
    //   192: aload #9
    //   194: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   197: ldc2_w 0.5
    //   200: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   203: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   208: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   213: astore #10
    //   215: aload #10
    //   217: invokeinterface iterator : ()Ljava/util/Iterator;
    //   222: astore #11
    //   224: aload #11
    //   226: invokeinterface hasNext : ()Z
    //   231: ifeq -> 393
    //   234: aload #11
    //   236: invokeinterface next : ()Ljava/lang/Object;
    //   241: checkcast net/minecraft/world/entity/Entity
    //   244: astore #12
    //   246: aload #12
    //   248: instanceof net/minecraft/world/entity/ambient/Bat
    //   251: ifeq -> 390
    //   254: aload #12
    //   256: invokevirtual m_6084_ : ()Z
    //   259: ifeq -> 390
    //   262: iconst_1
    //   263: istore #8
    //   265: aload #12
    //   267: astore #13
    //   269: aload #13
    //   271: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   274: invokevirtual m_5776_ : ()Z
    //   277: ifne -> 371
    //   280: aload #13
    //   282: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   285: ifnull -> 371
    //   288: aload #13
    //   290: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   293: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   296: new net/minecraft/commands/CommandSourceStack
    //   299: dup
    //   300: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   303: aload #13
    //   305: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   308: aload #13
    //   310: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   313: aload #13
    //   315: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   318: instanceof net/minecraft/server/level/ServerLevel
    //   321: ifeq -> 335
    //   324: aload #13
    //   326: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   329: checkcast net/minecraft/server/level/ServerLevel
    //   332: goto -> 336
    //   335: aconst_null
    //   336: iconst_4
    //   337: aload #13
    //   339: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   342: invokeinterface getString : ()Ljava/lang/String;
    //   347: aload #13
    //   349: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   352: aload #13
    //   354: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   357: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   360: aload #13
    //   362: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   365: ldc 'kill @s'
    //   367: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   370: pop
    //   371: aload #12
    //   373: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   376: invokevirtual m_5776_ : ()Z
    //   379: ifne -> 393
    //   382: aload #12
    //   384: invokevirtual m_146870_ : ()V
    //   387: goto -> 393
    //   390: goto -> 224
    //   393: iload #8
    //   395: ifeq -> 3959
    //   398: aload_1
    //   399: instanceof net/mcreator/jujutsucraft/entity/EntityItemEntity
    //   402: ifeq -> 1905
    //   405: aload_1
    //   406: checkcast net/mcreator/jujutsucraft/entity/EntityItemEntity
    //   409: astore #9
    //   411: aload #9
    //   413: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   416: getstatic net/mcreator/jujutsucraft/entity/EntityItemEntity.DATA_domain_decoration : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   419: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   422: checkcast java/lang/Boolean
    //   425: invokevirtual booleanValue : ()Z
    //   428: ifeq -> 1905
    //   431: iconst_0
    //   432: istore #8
    //   434: aload_2
    //   435: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   438: ldc_w 'Failed'
    //   441: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   444: ifne -> 450
    //   447: iconst_1
    //   448: istore #8
    //   450: ldc2_w -200.0
    //   453: dstore #4
    //   455: iload #8
    //   457: ifeq -> 523
    //   460: aload_0
    //   461: instanceof net/minecraft/server/level/ServerLevel
    //   464: ifeq -> 523
    //   467: aload_0
    //   468: checkcast net/minecraft/server/level/ServerLevel
    //   471: astore #10
    //   473: getstatic net/minecraft/world/entity/EntityType.f_20549_ : Lnet/minecraft/world/entity/EntityType;
    //   476: aload #10
    //   478: aload_1
    //   479: invokevirtual m_20185_ : ()D
    //   482: dload #4
    //   484: aload_1
    //   485: invokevirtual m_20189_ : ()D
    //   488: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   491: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   494: invokevirtual m_262496_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;)Lnet/minecraft/world/entity/Entity;
    //   497: astore #11
    //   499: aload #11
    //   501: ifnull -> 523
    //   504: aload #11
    //   506: aload_0
    //   507: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   512: invokeinterface m_188501_ : ()F
    //   517: ldc 360.0
    //   519: fmul
    //   520: invokevirtual m_146922_ : (F)V
    //   523: iconst_0
    //   524: istore #8
    //   526: new net/minecraft/world/phys/Vec3
    //   529: dup
    //   530: aload_1
    //   531: invokevirtual m_20185_ : ()D
    //   534: dload #4
    //   536: aload_1
    //   537: invokevirtual m_20189_ : ()D
    //   540: invokespecial <init> : (DDD)V
    //   543: astore #10
    //   545: aload_0
    //   546: ldc net/minecraft/world/entity/Entity
    //   548: new net/minecraft/world/phys/AABB
    //   551: dup
    //   552: aload #10
    //   554: aload #10
    //   556: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   559: ldc2_w 0.5
    //   562: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   565: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   570: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   575: astore #11
    //   577: aload #11
    //   579: invokeinterface iterator : ()Ljava/util/Iterator;
    //   584: astore #12
    //   586: aload #12
    //   588: invokeinterface hasNext : ()Z
    //   593: ifeq -> 755
    //   596: aload #12
    //   598: invokeinterface next : ()Ljava/lang/Object;
    //   603: checkcast net/minecraft/world/entity/Entity
    //   606: astore #13
    //   608: aload #13
    //   610: instanceof net/minecraft/world/entity/ambient/Bat
    //   613: ifeq -> 752
    //   616: aload #13
    //   618: invokevirtual m_6084_ : ()Z
    //   621: ifeq -> 752
    //   624: iconst_1
    //   625: istore #8
    //   627: aload #13
    //   629: astore #14
    //   631: aload #14
    //   633: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   636: invokevirtual m_5776_ : ()Z
    //   639: ifne -> 733
    //   642: aload #14
    //   644: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   647: ifnull -> 733
    //   650: aload #14
    //   652: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   655: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   658: new net/minecraft/commands/CommandSourceStack
    //   661: dup
    //   662: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   665: aload #14
    //   667: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   670: aload #14
    //   672: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   675: aload #14
    //   677: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   680: instanceof net/minecraft/server/level/ServerLevel
    //   683: ifeq -> 697
    //   686: aload #14
    //   688: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   691: checkcast net/minecraft/server/level/ServerLevel
    //   694: goto -> 698
    //   697: aconst_null
    //   698: iconst_4
    //   699: aload #14
    //   701: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   704: invokeinterface getString : ()Ljava/lang/String;
    //   709: aload #14
    //   711: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   714: aload #14
    //   716: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   719: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   722: aload #14
    //   724: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   727: ldc 'kill @s'
    //   729: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   732: pop
    //   733: aload #13
    //   735: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   738: invokevirtual m_5776_ : ()Z
    //   741: ifne -> 755
    //   744: aload #13
    //   746: invokevirtual m_146870_ : ()V
    //   749: goto -> 755
    //   752: goto -> 586
    //   755: iload #8
    //   757: ifeq -> 3959
    //   760: aload_1
    //   761: instanceof net/minecraft/world/entity/LivingEntity
    //   764: ifeq -> 784
    //   767: aload_1
    //   768: checkcast net/minecraft/world/entity/LivingEntity
    //   771: astore #10
    //   773: aload #10
    //   775: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   778: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   781: goto -> 787
    //   784: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   787: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   790: astore_3
    //   791: aload_2
    //   792: instanceof net/minecraft/world/entity/player/Player
    //   795: ifeq -> 818
    //   798: aload_2
    //   799: checkcast net/minecraft/world/entity/player/Player
    //   802: astore #10
    //   804: aload #10
    //   806: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   809: aload_3
    //   810: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   813: bipush #10
    //   815: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   818: aload_3
    //   819: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   822: ldc_w 'skill'
    //   825: ldc2_w -1.0
    //   828: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   831: aload_3
    //   832: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   835: ldc_w 'COOLDOWN_TICKS'
    //   838: ldc2_w -1.0
    //   841: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   844: dconst_0
    //   845: dstore #4
    //   847: new java/util/concurrent/atomic/AtomicReference
    //   850: dup
    //   851: invokespecial <init> : ()V
    //   854: astore #10
    //   856: aload_2
    //   857: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
    //   860: aconst_null
    //   861: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   864: aload #10
    //   866: dup
    //   867: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
    //   870: pop
    //   871: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   876: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   879: aload #10
    //   881: invokevirtual get : ()Ljava/lang/Object;
    //   884: ifnull -> 970
    //   887: iconst_0
    //   888: istore #11
    //   890: iload #11
    //   892: aload #10
    //   894: invokevirtual get : ()Ljava/lang/Object;
    //   897: checkcast net/minecraftforge/items/IItemHandler
    //   900: invokeinterface getSlots : ()I
    //   905: if_icmpge -> 970
    //   908: aload #10
    //   910: invokevirtual get : ()Ljava/lang/Object;
    //   913: checkcast net/minecraftforge/items/IItemHandler
    //   916: iload #11
    //   918: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
    //   923: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   926: astore #12
    //   928: aload #12
    //   930: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   933: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.COPIED_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   936: invokevirtual get : ()Ljava/lang/Object;
    //   939: if_acmpne -> 964
    //   942: aload #12
    //   944: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   947: ldc_w 'skill'
    //   950: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   953: dconst_0
    //   954: dcmpl
    //   955: ifle -> 964
    //   958: dload #4
    //   960: dconst_1
    //   961: dadd
    //   962: dstore #4
    //   964: iinc #11, 1
    //   967: goto -> 890
    //   970: aload_1
    //   971: instanceof net/minecraft/server/level/ServerPlayer
    //   974: ifeq -> 1035
    //   977: aload_1
    //   978: checkcast net/minecraft/server/level/ServerPlayer
    //   981: astore #10
    //   983: aload #10
    //   985: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   988: instanceof net/minecraft/server/level/ServerLevel
    //   991: ifeq -> 1035
    //   994: aload #10
    //   996: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   999: aload #10
    //   1001: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1004: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1007: new net/minecraft/resources/ResourceLocation
    //   1010: dup
    //   1011: ldc_w 'jujutsucraft:skill_copy_cursed_speech'
    //   1014: invokespecial <init> : (Ljava/lang/String;)V
    //   1017: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1020: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1023: invokevirtual m_8193_ : ()Z
    //   1026: ifeq -> 1035
    //   1029: dload #4
    //   1031: dconst_1
    //   1032: dadd
    //   1033: dstore #4
    //   1035: aload_1
    //   1036: instanceof net/minecraft/server/level/ServerPlayer
    //   1039: ifeq -> 1100
    //   1042: aload_1
    //   1043: checkcast net/minecraft/server/level/ServerPlayer
    //   1046: astore #10
    //   1048: aload #10
    //   1050: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1053: instanceof net/minecraft/server/level/ServerLevel
    //   1056: ifeq -> 1100
    //   1059: aload #10
    //   1061: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1064: aload #10
    //   1066: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1069: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1072: new net/minecraft/resources/ResourceLocation
    //   1075: dup
    //   1076: ldc_w 'jujutsucraft:skill_copy_dhruv_lakdawalla'
    //   1079: invokespecial <init> : (Ljava/lang/String;)V
    //   1082: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1085: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1088: invokevirtual m_8193_ : ()Z
    //   1091: ifeq -> 1100
    //   1094: dload #4
    //   1096: dconst_1
    //   1097: dadd
    //   1098: dstore #4
    //   1100: aload_1
    //   1101: instanceof net/minecraft/server/level/ServerPlayer
    //   1104: ifeq -> 1165
    //   1107: aload_1
    //   1108: checkcast net/minecraft/server/level/ServerPlayer
    //   1111: astore #10
    //   1113: aload #10
    //   1115: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1118: instanceof net/minecraft/server/level/ServerLevel
    //   1121: ifeq -> 1165
    //   1124: aload #10
    //   1126: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1129: aload #10
    //   1131: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1134: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1137: new net/minecraft/resources/ResourceLocation
    //   1140: dup
    //   1141: ldc_w 'jujutsucraft:skill_copy_takako_uro'
    //   1144: invokespecial <init> : (Ljava/lang/String;)V
    //   1147: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1150: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1153: invokevirtual m_8193_ : ()Z
    //   1156: ifeq -> 1165
    //   1159: dload #4
    //   1161: dconst_1
    //   1162: dadd
    //   1163: dstore #4
    //   1165: invokestatic random : ()D
    //   1168: dload #4
    //   1170: dmul
    //   1171: invokestatic ceil : (D)D
    //   1174: dstore #6
    //   1176: dconst_0
    //   1177: dstore #4
    //   1179: iconst_0
    //   1180: istore #8
    //   1182: new java/util/concurrent/atomic/AtomicReference
    //   1185: dup
    //   1186: invokespecial <init> : ()V
    //   1189: astore #10
    //   1191: aload_2
    //   1192: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
    //   1195: aconst_null
    //   1196: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1199: aload #10
    //   1201: dup
    //   1202: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1205: pop
    //   1206: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1211: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1214: aload #10
    //   1216: invokevirtual get : ()Ljava/lang/Object;
    //   1219: ifnull -> 1379
    //   1222: iconst_0
    //   1223: istore #11
    //   1225: iload #11
    //   1227: aload #10
    //   1229: invokevirtual get : ()Ljava/lang/Object;
    //   1232: checkcast net/minecraftforge/items/IItemHandler
    //   1235: invokeinterface getSlots : ()I
    //   1240: if_icmpge -> 1379
    //   1243: aload #10
    //   1245: invokevirtual get : ()Ljava/lang/Object;
    //   1248: checkcast net/minecraftforge/items/IItemHandler
    //   1251: iload #11
    //   1253: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
    //   1258: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1261: astore #12
    //   1263: aload #12
    //   1265: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1268: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.COPIED_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1271: invokevirtual get : ()Ljava/lang/Object;
    //   1274: if_acmpne -> 1373
    //   1277: aload #12
    //   1279: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1282: ldc_w 'skill'
    //   1285: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1288: dconst_0
    //   1289: dcmpl
    //   1290: ifle -> 1373
    //   1293: dload #4
    //   1295: dconst_1
    //   1296: dadd
    //   1297: dstore #4
    //   1299: dload #4
    //   1301: dload #6
    //   1303: dcmpl
    //   1304: iflt -> 1373
    //   1307: iconst_1
    //   1308: istore #8
    //   1310: aload_3
    //   1311: aload #12
    //   1313: invokevirtual m_41611_ : ()Lnet/minecraft/network/chat/Component;
    //   1316: invokeinterface getString : ()Ljava/lang/String;
    //   1321: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1324: invokevirtual m_41714_ : (Lnet/minecraft/network/chat/Component;)Lnet/minecraft/world/item/ItemStack;
    //   1327: pop
    //   1328: aload_3
    //   1329: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1332: ldc_w 'skill'
    //   1335: aload #12
    //   1337: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1340: ldc_w 'skill'
    //   1343: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1346: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1349: aload_3
    //   1350: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1353: ldc_w 'COOLDOWN_TICKS'
    //   1356: aload #12
    //   1358: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1361: ldc_w 'COOLDOWN_TICKS'
    //   1364: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1367: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1370: goto -> 1379
    //   1373: iinc #11, 1
    //   1376: goto -> 1225
    //   1379: iload #8
    //   1381: ifne -> 1759
    //   1384: iconst_0
    //   1385: istore #10
    //   1387: iload #10
    //   1389: sipush #10000
    //   1392: if_icmpge -> 1759
    //   1395: invokestatic random : ()D
    //   1398: ldc2_w 3.0
    //   1401: dmul
    //   1402: invokestatic ceil : (D)D
    //   1405: dstore #4
    //   1407: dload #4
    //   1409: dconst_1
    //   1410: dcmpl
    //   1411: ifne -> 1522
    //   1414: aload_1
    //   1415: instanceof net/minecraft/server/level/ServerPlayer
    //   1418: ifeq -> 1519
    //   1421: aload_1
    //   1422: checkcast net/minecraft/server/level/ServerPlayer
    //   1425: astore #11
    //   1427: aload #11
    //   1429: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1432: instanceof net/minecraft/server/level/ServerLevel
    //   1435: ifeq -> 1519
    //   1438: aload #11
    //   1440: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1443: aload #11
    //   1445: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1448: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1451: new net/minecraft/resources/ResourceLocation
    //   1454: dup
    //   1455: ldc_w 'jujutsucraft:skill_copy_cursed_speech'
    //   1458: invokespecial <init> : (Ljava/lang/String;)V
    //   1461: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1464: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1467: invokevirtual m_8193_ : ()Z
    //   1470: ifeq -> 1519
    //   1473: aload_3
    //   1474: ldc_w 'jujutsu.technique.dont_move'
    //   1477: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1480: invokevirtual getString : ()Ljava/lang/String;
    //   1483: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1486: invokevirtual m_41714_ : (Lnet/minecraft/network/chat/Component;)Lnet/minecraft/world/item/ItemStack;
    //   1489: pop
    //   1490: aload_3
    //   1491: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1494: ldc_w 'skill'
    //   1497: ldc2_w 308.0
    //   1500: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1503: aload_3
    //   1504: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1507: ldc_w 'COOLDOWN_TICKS'
    //   1510: ldc2_w 150.0
    //   1513: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1516: goto -> 1759
    //   1519: goto -> 1753
    //   1522: dload #4
    //   1524: ldc2_w 2.0
    //   1527: dcmpl
    //   1528: ifne -> 1639
    //   1531: aload_1
    //   1532: instanceof net/minecraft/server/level/ServerPlayer
    //   1535: ifeq -> 1636
    //   1538: aload_1
    //   1539: checkcast net/minecraft/server/level/ServerPlayer
    //   1542: astore #11
    //   1544: aload #11
    //   1546: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1549: instanceof net/minecraft/server/level/ServerLevel
    //   1552: ifeq -> 1636
    //   1555: aload #11
    //   1557: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1560: aload #11
    //   1562: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1565: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1568: new net/minecraft/resources/ResourceLocation
    //   1571: dup
    //   1572: ldc_w 'jujutsucraft:skill_copy_dhruv_lakdawalla'
    //   1575: invokespecial <init> : (Ljava/lang/String;)V
    //   1578: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1581: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1584: invokevirtual m_8193_ : ()Z
    //   1587: ifeq -> 1636
    //   1590: aload_3
    //   1591: ldc_w 'advancements.skill_copy_dhruv_lakdawalla.title'
    //   1594: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1597: invokevirtual getString : ()Ljava/lang/String;
    //   1600: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1603: invokevirtual m_41714_ : (Lnet/minecraft/network/chat/Component;)Lnet/minecraft/world/item/ItemStack;
    //   1606: pop
    //   1607: aload_3
    //   1608: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1611: ldc_w 'skill'
    //   1614: ldc2_w 506.0
    //   1617: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1620: aload_3
    //   1621: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1624: ldc_w 'COOLDOWN_TICKS'
    //   1627: ldc2_w 120.0
    //   1630: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1633: goto -> 1759
    //   1636: goto -> 1753
    //   1639: dload #4
    //   1641: ldc2_w 3.0
    //   1644: dcmpl
    //   1645: ifne -> 1753
    //   1648: aload_1
    //   1649: instanceof net/minecraft/server/level/ServerPlayer
    //   1652: ifeq -> 1753
    //   1655: aload_1
    //   1656: checkcast net/minecraft/server/level/ServerPlayer
    //   1659: astore #11
    //   1661: aload #11
    //   1663: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1666: instanceof net/minecraft/server/level/ServerLevel
    //   1669: ifeq -> 1753
    //   1672: aload #11
    //   1674: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1677: aload #11
    //   1679: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1682: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1685: new net/minecraft/resources/ResourceLocation
    //   1688: dup
    //   1689: ldc_w 'jujutsucraft:skill_copy_takako_uro'
    //   1692: invokespecial <init> : (Ljava/lang/String;)V
    //   1695: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1698: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1701: invokevirtual m_8193_ : ()Z
    //   1704: ifeq -> 1753
    //   1707: aload_3
    //   1708: ldc_w 'advancements.skill_copy_takako_uro.title'
    //   1711: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1714: invokevirtual getString : ()Ljava/lang/String;
    //   1717: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1720: invokevirtual m_41714_ : (Lnet/minecraft/network/chat/Component;)Lnet/minecraft/world/item/ItemStack;
    //   1723: pop
    //   1724: aload_3
    //   1725: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1728: ldc_w 'skill'
    //   1731: ldc2_w 507.0
    //   1734: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1737: aload_3
    //   1738: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1741: ldc_w 'COOLDOWN_TICKS'
    //   1744: ldc2_w 200.0
    //   1747: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1750: goto -> 1759
    //   1753: iinc #10, 1
    //   1756: goto -> 1387
    //   1759: aload_2
    //   1760: instanceof net/minecraft/world/entity/LivingEntity
    //   1763: ifeq -> 1780
    //   1766: aload_2
    //   1767: checkcast net/minecraft/world/entity/LivingEntity
    //   1770: astore #10
    //   1772: aload #10
    //   1774: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1777: goto -> 1783
    //   1780: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1783: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1786: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1789: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1792: if_acmpne -> 1856
    //   1795: aload_2
    //   1796: instanceof net/minecraft/world/entity/LivingEntity
    //   1799: ifeq -> 1853
    //   1802: aload_2
    //   1803: checkcast net/minecraft/world/entity/LivingEntity
    //   1806: astore #11
    //   1808: aload_3
    //   1809: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1812: astore #12
    //   1814: aload #12
    //   1816: iconst_1
    //   1817: invokevirtual m_41764_ : (I)V
    //   1820: aload #11
    //   1822: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1825: aload #12
    //   1827: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   1830: aload #11
    //   1832: instanceof net/minecraft/world/entity/player/Player
    //   1835: ifeq -> 1853
    //   1838: aload #11
    //   1840: checkcast net/minecraft/world/entity/player/Player
    //   1843: astore #13
    //   1845: aload #13
    //   1847: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1850: invokevirtual m_6596_ : ()V
    //   1853: goto -> 1888
    //   1856: aload_2
    //   1857: instanceof net/minecraft/world/entity/player/Player
    //   1860: ifeq -> 1888
    //   1863: aload_2
    //   1864: checkcast net/minecraft/world/entity/player/Player
    //   1867: astore #11
    //   1869: aload_3
    //   1870: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1873: astore #12
    //   1875: aload #12
    //   1877: iconst_1
    //   1878: invokevirtual m_41764_ : (I)V
    //   1881: aload #11
    //   1883: aload #12
    //   1885: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   1888: aload_1
    //   1889: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1892: invokevirtual m_5776_ : ()Z
    //   1895: ifne -> 3959
    //   1898: aload_1
    //   1899: invokevirtual m_146870_ : ()V
    //   1902: goto -> 3959
    //   1905: aload_1
    //   1906: instanceof net/minecraft/world/entity/LivingEntity
    //   1909: ifeq -> 1929
    //   1912: aload_1
    //   1913: checkcast net/minecraft/world/entity/LivingEntity
    //   1916: astore #10
    //   1918: aload #10
    //   1920: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   1923: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   1926: goto -> 1932
    //   1929: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1932: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1935: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1938: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1941: if_acmpeq -> 2250
    //   1944: aload_2
    //   1945: instanceof net/minecraft/world/entity/player/Player
    //   1948: ifeq -> 1971
    //   1951: aload_2
    //   1952: checkcast net/minecraft/world/entity/player/Player
    //   1955: astore #11
    //   1957: aload #11
    //   1959: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   1962: getfield f_35937_ : Z
    //   1965: ifeq -> 1971
    //   1968: goto -> 2069
    //   1971: aload_2
    //   1972: instanceof net/minecraft/world/entity/player/Player
    //   1975: ifeq -> 2069
    //   1978: aload_2
    //   1979: checkcast net/minecraft/world/entity/player/Player
    //   1982: astore #12
    //   1984: aload #12
    //   1986: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   1989: aload_1
    //   1990: instanceof net/minecraft/world/entity/LivingEntity
    //   1993: ifeq -> 2013
    //   1996: aload_1
    //   1997: checkcast net/minecraft/world/entity/LivingEntity
    //   2000: astore #13
    //   2002: aload #13
    //   2004: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2007: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2010: goto -> 2016
    //   2013: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2016: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2019: aload_1
    //   2020: instanceof net/minecraft/world/entity/LivingEntity
    //   2023: ifeq -> 2043
    //   2026: aload_1
    //   2027: checkcast net/minecraft/world/entity/LivingEntity
    //   2030: astore #14
    //   2032: aload #14
    //   2034: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2037: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2040: goto -> 2046
    //   2043: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2046: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2049: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.NYOI_STAFF : Lnet/minecraftforge/registries/RegistryObject;
    //   2052: invokevirtual get : ()Ljava/lang/Object;
    //   2055: if_acmpne -> 2064
    //   2058: sipush #400
    //   2061: goto -> 2066
    //   2064: bipush #10
    //   2066: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   2069: aload_2
    //   2070: instanceof net/minecraft/world/entity/LivingEntity
    //   2073: ifeq -> 2090
    //   2076: aload_2
    //   2077: checkcast net/minecraft/world/entity/LivingEntity
    //   2080: astore #11
    //   2082: aload #11
    //   2084: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2087: goto -> 2093
    //   2090: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2093: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2096: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2099: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2102: if_acmpne -> 2192
    //   2105: aload_2
    //   2106: instanceof net/minecraft/world/entity/LivingEntity
    //   2109: ifeq -> 2189
    //   2112: aload_2
    //   2113: checkcast net/minecraft/world/entity/LivingEntity
    //   2116: astore #12
    //   2118: aload_1
    //   2119: instanceof net/minecraft/world/entity/LivingEntity
    //   2122: ifeq -> 2142
    //   2125: aload_1
    //   2126: checkcast net/minecraft/world/entity/LivingEntity
    //   2129: astore #14
    //   2131: aload #14
    //   2133: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2136: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2139: goto -> 2145
    //   2142: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2145: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2148: astore #13
    //   2150: aload #13
    //   2152: iconst_1
    //   2153: invokevirtual m_41764_ : (I)V
    //   2156: aload #12
    //   2158: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   2161: aload #13
    //   2163: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   2166: aload #12
    //   2168: instanceof net/minecraft/world/entity/player/Player
    //   2171: ifeq -> 2189
    //   2174: aload #12
    //   2176: checkcast net/minecraft/world/entity/player/Player
    //   2179: astore #14
    //   2181: aload #14
    //   2183: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   2186: invokevirtual m_6596_ : ()V
    //   2189: goto -> 2250
    //   2192: aload_2
    //   2193: instanceof net/minecraft/world/entity/player/Player
    //   2196: ifeq -> 2250
    //   2199: aload_2
    //   2200: checkcast net/minecraft/world/entity/player/Player
    //   2203: astore #12
    //   2205: aload_1
    //   2206: instanceof net/minecraft/world/entity/LivingEntity
    //   2209: ifeq -> 2229
    //   2212: aload_1
    //   2213: checkcast net/minecraft/world/entity/LivingEntity
    //   2216: astore #14
    //   2218: aload #14
    //   2220: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2223: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2226: goto -> 2232
    //   2229: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2232: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2235: astore #13
    //   2237: aload #13
    //   2239: iconst_1
    //   2240: invokevirtual m_41764_ : (I)V
    //   2243: aload #12
    //   2245: aload #13
    //   2247: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   2250: aload_1
    //   2251: instanceof net/minecraft/world/entity/LivingEntity
    //   2254: ifeq -> 2274
    //   2257: aload_1
    //   2258: checkcast net/minecraft/world/entity/LivingEntity
    //   2261: astore #10
    //   2263: aload #10
    //   2265: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2268: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2271: goto -> 2277
    //   2274: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2277: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2280: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2283: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2286: if_acmpeq -> 2595
    //   2289: aload_2
    //   2290: instanceof net/minecraft/world/entity/player/Player
    //   2293: ifeq -> 2316
    //   2296: aload_2
    //   2297: checkcast net/minecraft/world/entity/player/Player
    //   2300: astore #11
    //   2302: aload #11
    //   2304: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   2307: getfield f_35937_ : Z
    //   2310: ifeq -> 2316
    //   2313: goto -> 2414
    //   2316: aload_2
    //   2317: instanceof net/minecraft/world/entity/player/Player
    //   2320: ifeq -> 2414
    //   2323: aload_2
    //   2324: checkcast net/minecraft/world/entity/player/Player
    //   2327: astore #12
    //   2329: aload #12
    //   2331: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   2334: aload_1
    //   2335: instanceof net/minecraft/world/entity/LivingEntity
    //   2338: ifeq -> 2358
    //   2341: aload_1
    //   2342: checkcast net/minecraft/world/entity/LivingEntity
    //   2345: astore #13
    //   2347: aload #13
    //   2349: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2352: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2355: goto -> 2361
    //   2358: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2361: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2364: aload_1
    //   2365: instanceof net/minecraft/world/entity/LivingEntity
    //   2368: ifeq -> 2388
    //   2371: aload_1
    //   2372: checkcast net/minecraft/world/entity/LivingEntity
    //   2375: astore #14
    //   2377: aload #14
    //   2379: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2382: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2385: goto -> 2391
    //   2388: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2391: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2394: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.NYOI_STAFF : Lnet/minecraftforge/registries/RegistryObject;
    //   2397: invokevirtual get : ()Ljava/lang/Object;
    //   2400: if_acmpne -> 2409
    //   2403: sipush #400
    //   2406: goto -> 2411
    //   2409: bipush #10
    //   2411: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   2414: aload_2
    //   2415: instanceof net/minecraft/world/entity/LivingEntity
    //   2418: ifeq -> 2435
    //   2421: aload_2
    //   2422: checkcast net/minecraft/world/entity/LivingEntity
    //   2425: astore #11
    //   2427: aload #11
    //   2429: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2432: goto -> 2438
    //   2435: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2438: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2441: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2444: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2447: if_acmpne -> 2537
    //   2450: aload_2
    //   2451: instanceof net/minecraft/world/entity/LivingEntity
    //   2454: ifeq -> 2534
    //   2457: aload_2
    //   2458: checkcast net/minecraft/world/entity/LivingEntity
    //   2461: astore #12
    //   2463: aload_1
    //   2464: instanceof net/minecraft/world/entity/LivingEntity
    //   2467: ifeq -> 2487
    //   2470: aload_1
    //   2471: checkcast net/minecraft/world/entity/LivingEntity
    //   2474: astore #14
    //   2476: aload #14
    //   2478: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2481: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2484: goto -> 2490
    //   2487: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2490: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2493: astore #13
    //   2495: aload #13
    //   2497: iconst_1
    //   2498: invokevirtual m_41764_ : (I)V
    //   2501: aload #12
    //   2503: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   2506: aload #13
    //   2508: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   2511: aload #12
    //   2513: instanceof net/minecraft/world/entity/player/Player
    //   2516: ifeq -> 2534
    //   2519: aload #12
    //   2521: checkcast net/minecraft/world/entity/player/Player
    //   2524: astore #14
    //   2526: aload #14
    //   2528: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   2531: invokevirtual m_6596_ : ()V
    //   2534: goto -> 2595
    //   2537: aload_2
    //   2538: instanceof net/minecraft/world/entity/player/Player
    //   2541: ifeq -> 2595
    //   2544: aload_2
    //   2545: checkcast net/minecraft/world/entity/player/Player
    //   2548: astore #12
    //   2550: aload_1
    //   2551: instanceof net/minecraft/world/entity/LivingEntity
    //   2554: ifeq -> 2574
    //   2557: aload_1
    //   2558: checkcast net/minecraft/world/entity/LivingEntity
    //   2561: astore #14
    //   2563: aload #14
    //   2565: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2568: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2571: goto -> 2577
    //   2574: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2577: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2580: astore #13
    //   2582: aload #13
    //   2584: iconst_1
    //   2585: invokevirtual m_41764_ : (I)V
    //   2588: aload #12
    //   2590: aload #13
    //   2592: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   2595: aload_1
    //   2596: instanceof net/minecraft/world/entity/LivingEntity
    //   2599: ifeq -> 2619
    //   2602: aload_1
    //   2603: checkcast net/minecraft/world/entity/LivingEntity
    //   2606: astore #10
    //   2608: aload #10
    //   2610: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2613: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2616: goto -> 2622
    //   2619: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2622: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2625: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2628: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2631: if_acmpeq -> 2940
    //   2634: aload_2
    //   2635: instanceof net/minecraft/world/entity/player/Player
    //   2638: ifeq -> 2661
    //   2641: aload_2
    //   2642: checkcast net/minecraft/world/entity/player/Player
    //   2645: astore #11
    //   2647: aload #11
    //   2649: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   2652: getfield f_35937_ : Z
    //   2655: ifeq -> 2661
    //   2658: goto -> 2759
    //   2661: aload_2
    //   2662: instanceof net/minecraft/world/entity/player/Player
    //   2665: ifeq -> 2759
    //   2668: aload_2
    //   2669: checkcast net/minecraft/world/entity/player/Player
    //   2672: astore #12
    //   2674: aload #12
    //   2676: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   2679: aload_1
    //   2680: instanceof net/minecraft/world/entity/LivingEntity
    //   2683: ifeq -> 2703
    //   2686: aload_1
    //   2687: checkcast net/minecraft/world/entity/LivingEntity
    //   2690: astore #13
    //   2692: aload #13
    //   2694: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2697: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2700: goto -> 2706
    //   2703: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2706: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2709: aload_1
    //   2710: instanceof net/minecraft/world/entity/LivingEntity
    //   2713: ifeq -> 2733
    //   2716: aload_1
    //   2717: checkcast net/minecraft/world/entity/LivingEntity
    //   2720: astore #14
    //   2722: aload #14
    //   2724: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2727: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2730: goto -> 2736
    //   2733: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2736: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2739: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.NYOI_STAFF : Lnet/minecraftforge/registries/RegistryObject;
    //   2742: invokevirtual get : ()Ljava/lang/Object;
    //   2745: if_acmpne -> 2754
    //   2748: sipush #400
    //   2751: goto -> 2756
    //   2754: bipush #10
    //   2756: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   2759: aload_2
    //   2760: instanceof net/minecraft/world/entity/LivingEntity
    //   2763: ifeq -> 2780
    //   2766: aload_2
    //   2767: checkcast net/minecraft/world/entity/LivingEntity
    //   2770: astore #11
    //   2772: aload #11
    //   2774: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2777: goto -> 2783
    //   2780: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2783: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2786: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2789: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2792: if_acmpne -> 2882
    //   2795: aload_2
    //   2796: instanceof net/minecraft/world/entity/LivingEntity
    //   2799: ifeq -> 2879
    //   2802: aload_2
    //   2803: checkcast net/minecraft/world/entity/LivingEntity
    //   2806: astore #12
    //   2808: aload_1
    //   2809: instanceof net/minecraft/world/entity/LivingEntity
    //   2812: ifeq -> 2832
    //   2815: aload_1
    //   2816: checkcast net/minecraft/world/entity/LivingEntity
    //   2819: astore #14
    //   2821: aload #14
    //   2823: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2826: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2829: goto -> 2835
    //   2832: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2835: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2838: astore #13
    //   2840: aload #13
    //   2842: iconst_1
    //   2843: invokevirtual m_41764_ : (I)V
    //   2846: aload #12
    //   2848: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   2851: aload #13
    //   2853: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   2856: aload #12
    //   2858: instanceof net/minecraft/world/entity/player/Player
    //   2861: ifeq -> 2879
    //   2864: aload #12
    //   2866: checkcast net/minecraft/world/entity/player/Player
    //   2869: astore #14
    //   2871: aload #14
    //   2873: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   2876: invokevirtual m_6596_ : ()V
    //   2879: goto -> 2940
    //   2882: aload_2
    //   2883: instanceof net/minecraft/world/entity/player/Player
    //   2886: ifeq -> 2940
    //   2889: aload_2
    //   2890: checkcast net/minecraft/world/entity/player/Player
    //   2893: astore #12
    //   2895: aload_1
    //   2896: instanceof net/minecraft/world/entity/LivingEntity
    //   2899: ifeq -> 2919
    //   2902: aload_1
    //   2903: checkcast net/minecraft/world/entity/LivingEntity
    //   2906: astore #14
    //   2908: aload #14
    //   2910: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2913: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2916: goto -> 2922
    //   2919: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2922: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2925: astore #13
    //   2927: aload #13
    //   2929: iconst_1
    //   2930: invokevirtual m_41764_ : (I)V
    //   2933: aload #12
    //   2935: aload #13
    //   2937: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   2940: aload_1
    //   2941: instanceof net/minecraft/world/entity/LivingEntity
    //   2944: ifeq -> 2964
    //   2947: aload_1
    //   2948: checkcast net/minecraft/world/entity/LivingEntity
    //   2951: astore #10
    //   2953: aload #10
    //   2955: getstatic net/minecraft/world/entity/EquipmentSlot.FEET : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2958: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2961: goto -> 2967
    //   2964: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2967: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2970: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2973: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2976: if_acmpeq -> 3285
    //   2979: aload_2
    //   2980: instanceof net/minecraft/world/entity/player/Player
    //   2983: ifeq -> 3006
    //   2986: aload_2
    //   2987: checkcast net/minecraft/world/entity/player/Player
    //   2990: astore #11
    //   2992: aload #11
    //   2994: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   2997: getfield f_35937_ : Z
    //   3000: ifeq -> 3006
    //   3003: goto -> 3104
    //   3006: aload_2
    //   3007: instanceof net/minecraft/world/entity/player/Player
    //   3010: ifeq -> 3104
    //   3013: aload_2
    //   3014: checkcast net/minecraft/world/entity/player/Player
    //   3017: astore #12
    //   3019: aload #12
    //   3021: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   3024: aload_1
    //   3025: instanceof net/minecraft/world/entity/LivingEntity
    //   3028: ifeq -> 3048
    //   3031: aload_1
    //   3032: checkcast net/minecraft/world/entity/LivingEntity
    //   3035: astore #13
    //   3037: aload #13
    //   3039: getstatic net/minecraft/world/entity/EquipmentSlot.FEET : Lnet/minecraft/world/entity/EquipmentSlot;
    //   3042: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   3045: goto -> 3051
    //   3048: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3051: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3054: aload_1
    //   3055: instanceof net/minecraft/world/entity/LivingEntity
    //   3058: ifeq -> 3078
    //   3061: aload_1
    //   3062: checkcast net/minecraft/world/entity/LivingEntity
    //   3065: astore #14
    //   3067: aload #14
    //   3069: getstatic net/minecraft/world/entity/EquipmentSlot.FEET : Lnet/minecraft/world/entity/EquipmentSlot;
    //   3072: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   3075: goto -> 3081
    //   3078: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3081: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3084: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.NYOI_STAFF : Lnet/minecraftforge/registries/RegistryObject;
    //   3087: invokevirtual get : ()Ljava/lang/Object;
    //   3090: if_acmpne -> 3099
    //   3093: sipush #400
    //   3096: goto -> 3101
    //   3099: bipush #10
    //   3101: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   3104: aload_2
    //   3105: instanceof net/minecraft/world/entity/LivingEntity
    //   3108: ifeq -> 3125
    //   3111: aload_2
    //   3112: checkcast net/minecraft/world/entity/LivingEntity
    //   3115: astore #11
    //   3117: aload #11
    //   3119: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3122: goto -> 3128
    //   3125: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3128: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3131: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3134: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3137: if_acmpne -> 3227
    //   3140: aload_2
    //   3141: instanceof net/minecraft/world/entity/LivingEntity
    //   3144: ifeq -> 3224
    //   3147: aload_2
    //   3148: checkcast net/minecraft/world/entity/LivingEntity
    //   3151: astore #12
    //   3153: aload_1
    //   3154: instanceof net/minecraft/world/entity/LivingEntity
    //   3157: ifeq -> 3177
    //   3160: aload_1
    //   3161: checkcast net/minecraft/world/entity/LivingEntity
    //   3164: astore #14
    //   3166: aload #14
    //   3168: getstatic net/minecraft/world/entity/EquipmentSlot.FEET : Lnet/minecraft/world/entity/EquipmentSlot;
    //   3171: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   3174: goto -> 3180
    //   3177: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3180: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3183: astore #13
    //   3185: aload #13
    //   3187: iconst_1
    //   3188: invokevirtual m_41764_ : (I)V
    //   3191: aload #12
    //   3193: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   3196: aload #13
    //   3198: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   3201: aload #12
    //   3203: instanceof net/minecraft/world/entity/player/Player
    //   3206: ifeq -> 3224
    //   3209: aload #12
    //   3211: checkcast net/minecraft/world/entity/player/Player
    //   3214: astore #14
    //   3216: aload #14
    //   3218: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   3221: invokevirtual m_6596_ : ()V
    //   3224: goto -> 3285
    //   3227: aload_2
    //   3228: instanceof net/minecraft/world/entity/player/Player
    //   3231: ifeq -> 3285
    //   3234: aload_2
    //   3235: checkcast net/minecraft/world/entity/player/Player
    //   3238: astore #12
    //   3240: aload_1
    //   3241: instanceof net/minecraft/world/entity/LivingEntity
    //   3244: ifeq -> 3264
    //   3247: aload_1
    //   3248: checkcast net/minecraft/world/entity/LivingEntity
    //   3251: astore #14
    //   3253: aload #14
    //   3255: getstatic net/minecraft/world/entity/EquipmentSlot.FEET : Lnet/minecraft/world/entity/EquipmentSlot;
    //   3258: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   3261: goto -> 3267
    //   3264: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3267: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3270: astore #13
    //   3272: aload #13
    //   3274: iconst_1
    //   3275: invokevirtual m_41764_ : (I)V
    //   3278: aload #12
    //   3280: aload #13
    //   3282: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   3285: aload_1
    //   3286: instanceof net/minecraft/world/entity/LivingEntity
    //   3289: ifeq -> 3306
    //   3292: aload_1
    //   3293: checkcast net/minecraft/world/entity/LivingEntity
    //   3296: astore #10
    //   3298: aload #10
    //   3300: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3303: goto -> 3309
    //   3306: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3309: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3312: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3315: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3318: if_acmpeq -> 3615
    //   3321: aload_2
    //   3322: instanceof net/minecraft/world/entity/player/Player
    //   3325: ifeq -> 3348
    //   3328: aload_2
    //   3329: checkcast net/minecraft/world/entity/player/Player
    //   3332: astore #11
    //   3334: aload #11
    //   3336: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   3339: getfield f_35937_ : Z
    //   3342: ifeq -> 3348
    //   3345: goto -> 3440
    //   3348: aload_2
    //   3349: instanceof net/minecraft/world/entity/player/Player
    //   3352: ifeq -> 3440
    //   3355: aload_2
    //   3356: checkcast net/minecraft/world/entity/player/Player
    //   3359: astore #12
    //   3361: aload #12
    //   3363: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   3366: aload_1
    //   3367: instanceof net/minecraft/world/entity/LivingEntity
    //   3370: ifeq -> 3387
    //   3373: aload_1
    //   3374: checkcast net/minecraft/world/entity/LivingEntity
    //   3377: astore #13
    //   3379: aload #13
    //   3381: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3384: goto -> 3390
    //   3387: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3390: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3393: aload_1
    //   3394: instanceof net/minecraft/world/entity/LivingEntity
    //   3397: ifeq -> 3414
    //   3400: aload_1
    //   3401: checkcast net/minecraft/world/entity/LivingEntity
    //   3404: astore #14
    //   3406: aload #14
    //   3408: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3411: goto -> 3417
    //   3414: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3417: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3420: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.NYOI_STAFF : Lnet/minecraftforge/registries/RegistryObject;
    //   3423: invokevirtual get : ()Ljava/lang/Object;
    //   3426: if_acmpne -> 3435
    //   3429: sipush #400
    //   3432: goto -> 3437
    //   3435: bipush #10
    //   3437: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   3440: aload_2
    //   3441: instanceof net/minecraft/world/entity/LivingEntity
    //   3444: ifeq -> 3461
    //   3447: aload_2
    //   3448: checkcast net/minecraft/world/entity/LivingEntity
    //   3451: astore #11
    //   3453: aload #11
    //   3455: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3458: goto -> 3464
    //   3461: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3464: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3467: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3470: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3473: if_acmpne -> 3560
    //   3476: aload_2
    //   3477: instanceof net/minecraft/world/entity/LivingEntity
    //   3480: ifeq -> 3557
    //   3483: aload_2
    //   3484: checkcast net/minecraft/world/entity/LivingEntity
    //   3487: astore #12
    //   3489: aload_1
    //   3490: instanceof net/minecraft/world/entity/LivingEntity
    //   3493: ifeq -> 3510
    //   3496: aload_1
    //   3497: checkcast net/minecraft/world/entity/LivingEntity
    //   3500: astore #14
    //   3502: aload #14
    //   3504: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3507: goto -> 3513
    //   3510: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3513: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3516: astore #13
    //   3518: aload #13
    //   3520: iconst_1
    //   3521: invokevirtual m_41764_ : (I)V
    //   3524: aload #12
    //   3526: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   3529: aload #13
    //   3531: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   3534: aload #12
    //   3536: instanceof net/minecraft/world/entity/player/Player
    //   3539: ifeq -> 3557
    //   3542: aload #12
    //   3544: checkcast net/minecraft/world/entity/player/Player
    //   3547: astore #14
    //   3549: aload #14
    //   3551: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   3554: invokevirtual m_6596_ : ()V
    //   3557: goto -> 3615
    //   3560: aload_2
    //   3561: instanceof net/minecraft/world/entity/player/Player
    //   3564: ifeq -> 3615
    //   3567: aload_2
    //   3568: checkcast net/minecraft/world/entity/player/Player
    //   3571: astore #12
    //   3573: aload_1
    //   3574: instanceof net/minecraft/world/entity/LivingEntity
    //   3577: ifeq -> 3594
    //   3580: aload_1
    //   3581: checkcast net/minecraft/world/entity/LivingEntity
    //   3584: astore #14
    //   3586: aload #14
    //   3588: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3591: goto -> 3597
    //   3594: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3597: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3600: astore #13
    //   3602: aload #13
    //   3604: iconst_1
    //   3605: invokevirtual m_41764_ : (I)V
    //   3608: aload #12
    //   3610: aload #13
    //   3612: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   3615: aload_1
    //   3616: instanceof net/minecraft/world/entity/LivingEntity
    //   3619: ifeq -> 3636
    //   3622: aload_1
    //   3623: checkcast net/minecraft/world/entity/LivingEntity
    //   3626: astore #10
    //   3628: aload #10
    //   3630: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3633: goto -> 3639
    //   3636: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3639: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3642: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3645: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3648: if_acmpeq -> 3945
    //   3651: aload_2
    //   3652: instanceof net/minecraft/world/entity/player/Player
    //   3655: ifeq -> 3678
    //   3658: aload_2
    //   3659: checkcast net/minecraft/world/entity/player/Player
    //   3662: astore #11
    //   3664: aload #11
    //   3666: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   3669: getfield f_35937_ : Z
    //   3672: ifeq -> 3678
    //   3675: goto -> 3770
    //   3678: aload_2
    //   3679: instanceof net/minecraft/world/entity/player/Player
    //   3682: ifeq -> 3770
    //   3685: aload_2
    //   3686: checkcast net/minecraft/world/entity/player/Player
    //   3689: astore #12
    //   3691: aload #12
    //   3693: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   3696: aload_1
    //   3697: instanceof net/minecraft/world/entity/LivingEntity
    //   3700: ifeq -> 3717
    //   3703: aload_1
    //   3704: checkcast net/minecraft/world/entity/LivingEntity
    //   3707: astore #13
    //   3709: aload #13
    //   3711: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3714: goto -> 3720
    //   3717: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3720: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3723: aload_1
    //   3724: instanceof net/minecraft/world/entity/LivingEntity
    //   3727: ifeq -> 3744
    //   3730: aload_1
    //   3731: checkcast net/minecraft/world/entity/LivingEntity
    //   3734: astore #14
    //   3736: aload #14
    //   3738: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3741: goto -> 3747
    //   3744: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3747: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3750: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.NYOI_STAFF : Lnet/minecraftforge/registries/RegistryObject;
    //   3753: invokevirtual get : ()Ljava/lang/Object;
    //   3756: if_acmpne -> 3765
    //   3759: sipush #400
    //   3762: goto -> 3767
    //   3765: bipush #10
    //   3767: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   3770: aload_2
    //   3771: instanceof net/minecraft/world/entity/LivingEntity
    //   3774: ifeq -> 3791
    //   3777: aload_2
    //   3778: checkcast net/minecraft/world/entity/LivingEntity
    //   3781: astore #11
    //   3783: aload #11
    //   3785: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3788: goto -> 3794
    //   3791: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3794: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3797: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3800: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3803: if_acmpne -> 3890
    //   3806: aload_2
    //   3807: instanceof net/minecraft/world/entity/LivingEntity
    //   3810: ifeq -> 3887
    //   3813: aload_2
    //   3814: checkcast net/minecraft/world/entity/LivingEntity
    //   3817: astore #12
    //   3819: aload_1
    //   3820: instanceof net/minecraft/world/entity/LivingEntity
    //   3823: ifeq -> 3840
    //   3826: aload_1
    //   3827: checkcast net/minecraft/world/entity/LivingEntity
    //   3830: astore #14
    //   3832: aload #14
    //   3834: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3837: goto -> 3843
    //   3840: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3843: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3846: astore #13
    //   3848: aload #13
    //   3850: iconst_1
    //   3851: invokevirtual m_41764_ : (I)V
    //   3854: aload #12
    //   3856: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   3859: aload #13
    //   3861: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   3864: aload #12
    //   3866: instanceof net/minecraft/world/entity/player/Player
    //   3869: ifeq -> 3887
    //   3872: aload #12
    //   3874: checkcast net/minecraft/world/entity/player/Player
    //   3877: astore #14
    //   3879: aload #14
    //   3881: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   3884: invokevirtual m_6596_ : ()V
    //   3887: goto -> 3945
    //   3890: aload_2
    //   3891: instanceof net/minecraft/world/entity/player/Player
    //   3894: ifeq -> 3945
    //   3897: aload_2
    //   3898: checkcast net/minecraft/world/entity/player/Player
    //   3901: astore #12
    //   3903: aload_1
    //   3904: instanceof net/minecraft/world/entity/LivingEntity
    //   3907: ifeq -> 3924
    //   3910: aload_1
    //   3911: checkcast net/minecraft/world/entity/LivingEntity
    //   3914: astore #14
    //   3916: aload #14
    //   3918: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3921: goto -> 3927
    //   3924: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3927: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3930: astore #13
    //   3932: aload #13
    //   3934: iconst_1
    //   3935: invokevirtual m_41764_ : (I)V
    //   3938: aload #12
    //   3940: aload #13
    //   3942: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   3945: aload_1
    //   3946: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3949: invokevirtual m_5776_ : ()Z
    //   3952: ifne -> 3959
    //   3955: aload_1
    //   3956: invokevirtual m_146870_ : ()V
    //   3959: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #35	-> 0
    //   #36	-> 8
    //   #37	-> 9
    //   #38	-> 13
    //   #39	-> 16
    //   #40	-> 19
    //   #41	-> 22
    //   #42	-> 25
    //   #43	-> 68
    //   #44	-> 85
    //   #46	-> 88
    //   #47	-> 93
    //   #48	-> 98
    //   #49	-> 111
    //   #50	-> 137
    //   #51	-> 142
    //   #55	-> 161
    //   #57	-> 164
    //   #58	-> 183
    //   #59	-> 215
    //   #60	-> 246
    //   #61	-> 254
    //   #62	-> 262
    //   #64	-> 265
    //   #65	-> 269
    //   #66	-> 288
    //   #67	-> 339
    //   #66	-> 367
    //   #70	-> 371
    //   #71	-> 382
    //   #75	-> 390
    //   #77	-> 393
    //   #78	-> 398
    //   #79	-> 431
    //   #80	-> 434
    //   #81	-> 447
    //   #83	-> 450
    //   #84	-> 455
    //   #85	-> 460
    //   #86	-> 473
    //   #87	-> 499
    //   #88	-> 504
    //   #92	-> 523
    //   #94	-> 526
    //   #95	-> 545
    //   #96	-> 577
    //   #97	-> 608
    //   #98	-> 616
    //   #99	-> 624
    //   #101	-> 627
    //   #102	-> 631
    //   #103	-> 650
    //   #104	-> 675
    //   #103	-> 729
    //   #107	-> 733
    //   #108	-> 744
    //   #112	-> 752
    //   #114	-> 755
    //   #115	-> 760
    //   #116	-> 791
    //   #117	-> 804
    //   #118	-> 818
    //   #119	-> 831
    //   #120	-> 844
    //   #122	-> 847
    //   #123	-> 856
    //   #124	-> 879
    //   #125	-> 887
    //   #126	-> 908
    //   #127	-> 928
    //   #128	-> 942
    //   #129	-> 958
    //   #125	-> 964
    //   #135	-> 970
    //   #136	-> 996
    //   #137	-> 1029
    //   #139	-> 1035
    //   #140	-> 1061
    //   #141	-> 1094
    //   #143	-> 1100
    //   #144	-> 1126
    //   #145	-> 1159
    //   #147	-> 1165
    //   #148	-> 1176
    //   #149	-> 1179
    //   #151	-> 1182
    //   #152	-> 1191
    //   #153	-> 1214
    //   #154	-> 1222
    //   #155	-> 1243
    //   #156	-> 1263
    //   #157	-> 1277
    //   #158	-> 1293
    //   #159	-> 1299
    //   #160	-> 1307
    //   #161	-> 1310
    //   #162	-> 1328
    //   #163	-> 1349
    //   #164	-> 1370
    //   #154	-> 1373
    //   #171	-> 1379
    //   #172	-> 1384
    //   #173	-> 1395
    //   #174	-> 1407
    //   #175	-> 1414
    //   #176	-> 1440
    //   #177	-> 1473
    //   #178	-> 1490
    //   #179	-> 1503
    //   #180	-> 1516
    //   #182	-> 1522
    //   #183	-> 1531
    //   #184	-> 1557
    //   #185	-> 1590
    //   #186	-> 1607
    //   #187	-> 1620
    //   #188	-> 1633
    //   #190	-> 1639
    //   #191	-> 1648
    //   #192	-> 1674
    //   #193	-> 1707
    //   #194	-> 1724
    //   #195	-> 1737
    //   #196	-> 1750
    //   #172	-> 1753
    //   #201	-> 1759
    //   #202	-> 1795
    //   #203	-> 1808
    //   #204	-> 1814
    //   #205	-> 1820
    //   #206	-> 1830
    //   #207	-> 1845
    //   #208	-> 1853
    //   #210	-> 1856
    //   #211	-> 1869
    //   #212	-> 1875
    //   #213	-> 1881
    //   #216	-> 1888
    //   #217	-> 1898
    //   #220	-> 1905
    //   #221	-> 1944
    //   #222	-> 1971
    //   #223	-> 1984
    //   #224	-> 2019
    //   #223	-> 2066
    //   #226	-> 2069
    //   #227	-> 2105
    //   #228	-> 2118
    //   #229	-> 2150
    //   #230	-> 2156
    //   #231	-> 2166
    //   #232	-> 2181
    //   #233	-> 2189
    //   #235	-> 2192
    //   #236	-> 2205
    //   #237	-> 2237
    //   #238	-> 2243
    //   #242	-> 2250
    //   #243	-> 2289
    //   #244	-> 2316
    //   #245	-> 2329
    //   #246	-> 2364
    //   #245	-> 2411
    //   #248	-> 2414
    //   #249	-> 2450
    //   #250	-> 2463
    //   #251	-> 2495
    //   #252	-> 2501
    //   #253	-> 2511
    //   #254	-> 2526
    //   #255	-> 2534
    //   #257	-> 2537
    //   #258	-> 2550
    //   #259	-> 2582
    //   #260	-> 2588
    //   #264	-> 2595
    //   #265	-> 2634
    //   #266	-> 2661
    //   #267	-> 2674
    //   #268	-> 2709
    //   #267	-> 2756
    //   #270	-> 2759
    //   #271	-> 2795
    //   #272	-> 2808
    //   #273	-> 2840
    //   #274	-> 2846
    //   #275	-> 2856
    //   #276	-> 2871
    //   #277	-> 2879
    //   #279	-> 2882
    //   #280	-> 2895
    //   #281	-> 2927
    //   #282	-> 2933
    //   #286	-> 2940
    //   #287	-> 2979
    //   #288	-> 3006
    //   #289	-> 3019
    //   #290	-> 3054
    //   #289	-> 3101
    //   #292	-> 3104
    //   #293	-> 3140
    //   #294	-> 3153
    //   #295	-> 3185
    //   #296	-> 3191
    //   #297	-> 3201
    //   #298	-> 3216
    //   #299	-> 3224
    //   #301	-> 3227
    //   #302	-> 3240
    //   #303	-> 3272
    //   #304	-> 3278
    //   #308	-> 3285
    //   #309	-> 3321
    //   #310	-> 3348
    //   #311	-> 3361
    //   #312	-> 3393
    //   #311	-> 3437
    //   #314	-> 3440
    //   #315	-> 3476
    //   #316	-> 3489
    //   #317	-> 3518
    //   #318	-> 3524
    //   #319	-> 3534
    //   #320	-> 3549
    //   #321	-> 3557
    //   #323	-> 3560
    //   #324	-> 3573
    //   #325	-> 3602
    //   #326	-> 3608
    //   #330	-> 3615
    //   #331	-> 3651
    //   #332	-> 3678
    //   #333	-> 3691
    //   #334	-> 3723
    //   #333	-> 3767
    //   #336	-> 3770
    //   #337	-> 3806
    //   #338	-> 3819
    //   #339	-> 3848
    //   #340	-> 3854
    //   #341	-> 3864
    //   #342	-> 3879
    //   #343	-> 3887
    //   #345	-> 3890
    //   #346	-> 3903
    //   #347	-> 3932
    //   #348	-> 3938
    //   #352	-> 3945
    //   #353	-> 3955
    //   #356	-> 3959
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   74	11	9	_plr	Lnet/minecraft/world/entity/player/Player;
    //   137	24	10	entityToSpawn	Lnet/minecraft/world/entity/Entity;
    //   111	50	9	_level	Lnet/minecraft/server/level/ServerLevel;
    //   269	102	13	_ent	Lnet/minecraft/world/entity/Entity;
    //   246	144	12	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   183	210	9	_center	Lnet/minecraft/world/phys/Vec3;
    //   215	178	10	_entfound	Ljava/util/List;
    //   499	24	11	entityToSpawn	Lnet/minecraft/world/entity/Entity;
    //   473	50	10	_level	Lnet/minecraft/server/level/ServerLevel;
    //   631	102	14	_ent	Lnet/minecraft/world/entity/Entity;
    //   608	144	13	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   545	210	10	_center	Lnet/minecraft/world/phys/Vec3;
    //   577	178	11	_entfound	Ljava/util/List;
    //   773	11	10	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   804	14	10	_player	Lnet/minecraft/world/entity/player/Player;
    //   928	36	12	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
    //   890	80	11	_idx	I
    //   856	114	10	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
    //   983	52	10	_plr35	Lnet/minecraft/server/level/ServerPlayer;
    //   1048	52	10	_plr36	Lnet/minecraft/server/level/ServerPlayer;
    //   1113	52	10	_plr37	Lnet/minecraft/server/level/ServerPlayer;
    //   1263	110	12	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
    //   1225	154	11	_idx	I
    //   1191	188	10	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
    //   1427	92	11	_plr52	Lnet/minecraft/server/level/ServerPlayer;
    //   1544	92	11	_plr57	Lnet/minecraft/server/level/ServerPlayer;
    //   1661	92	11	_plr62	Lnet/minecraft/server/level/ServerPlayer;
    //   1387	372	10	index0	I
    //   1772	8	10	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1845	8	13	_player	Lnet/minecraft/world/entity/player/Player;
    //   1814	39	12	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   1808	45	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1875	13	12	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   1869	19	11	_player	Lnet/minecraft/world/entity/player/Player;
    //   411	1494	9	_datEntL14	Lnet/mcreator/jujutsucraft/entity/EntityItemEntity;
    //   1918	11	10	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   1957	14	11	_plr	Lnet/minecraft/world/entity/player/Player;
    //   2002	11	13	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2032	11	14	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   1984	85	12	_player	Lnet/minecraft/world/entity/player/Player;
    //   2082	8	11	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2131	11	14	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2181	8	14	_player	Lnet/minecraft/world/entity/player/Player;
    //   2150	39	13	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   2118	71	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2218	11	14	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2237	13	13	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   2205	45	12	_player	Lnet/minecraft/world/entity/player/Player;
    //   2263	11	10	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2302	14	11	_plr	Lnet/minecraft/world/entity/player/Player;
    //   2347	11	13	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2377	11	14	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2329	85	12	_player	Lnet/minecraft/world/entity/player/Player;
    //   2427	8	11	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2476	11	14	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2526	8	14	_player	Lnet/minecraft/world/entity/player/Player;
    //   2495	39	13	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   2463	71	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2563	11	14	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2582	13	13	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   2550	45	12	_player	Lnet/minecraft/world/entity/player/Player;
    //   2608	11	10	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2647	14	11	_plr	Lnet/minecraft/world/entity/player/Player;
    //   2692	11	13	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2722	11	14	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2674	85	12	_player	Lnet/minecraft/world/entity/player/Player;
    //   2772	8	11	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2821	11	14	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2871	8	14	_player	Lnet/minecraft/world/entity/player/Player;
    //   2840	39	13	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   2808	71	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2908	11	14	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2927	13	13	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   2895	45	12	_player	Lnet/minecraft/world/entity/player/Player;
    //   2953	11	10	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2992	14	11	_plr	Lnet/minecraft/world/entity/player/Player;
    //   3037	11	13	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   3067	11	14	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   3019	85	12	_player	Lnet/minecraft/world/entity/player/Player;
    //   3117	8	11	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3166	11	14	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   3216	8	14	_player	Lnet/minecraft/world/entity/player/Player;
    //   3185	39	13	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   3153	71	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3253	11	14	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   3272	13	13	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   3240	45	12	_player	Lnet/minecraft/world/entity/player/Player;
    //   3298	8	10	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3334	14	11	_plr	Lnet/minecraft/world/entity/player/Player;
    //   3379	8	13	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3406	8	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3361	79	12	_player	Lnet/minecraft/world/entity/player/Player;
    //   3453	8	11	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3502	8	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3549	8	14	_player	Lnet/minecraft/world/entity/player/Player;
    //   3518	39	13	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   3489	68	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3586	8	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3602	13	13	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   3573	42	12	_player	Lnet/minecraft/world/entity/player/Player;
    //   3628	8	10	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3664	14	11	_plr	Lnet/minecraft/world/entity/player/Player;
    //   3709	8	13	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3736	8	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3691	79	12	_player	Lnet/minecraft/world/entity/player/Player;
    //   3783	8	11	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3832	8	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3879	8	14	_player	Lnet/minecraft/world/entity/player/Player;
    //   3848	39	13	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   3819	68	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3916	8	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3932	13	13	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   3903	42	12	_player	Lnet/minecraft/world/entity/player/Player;
    //   0	3960	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3960	1	entity	Lnet/minecraft/world/entity/Entity;
    //   0	3960	2	sourceentity	Lnet/minecraft/world/entity/Entity;
    //   13	3947	3	getItem	Lnet/minecraft/world/item/ItemStack;
    //   16	3944	4	num1	D
    //   19	3941	6	num2	D
    //   22	3938	8	logic_a	Z
    // Local variable type table:
    //   start	length	slot	name	signature
    //   215	178	10	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
    //   577	178	11	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
    //   856	114	10	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
    //   1191	188	10	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EntityItemRightClickedOnEntityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */