package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TenShadowsTechniqueProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnull -> 10
    //   5: aload #8
    //   7: ifnonnull -> 11
    //   10: return
    //   11: dconst_0
    //   12: dstore #9
    //   14: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   17: astore #11
    //   19: aload #8
    //   21: invokevirtual m_6144_ : ()Z
    //   24: ifeq -> 1098
    //   27: aload #7
    //   29: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   32: ldc 'Ambush'
    //   34: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   37: ifeq -> 1243
    //   40: aload #7
    //   42: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   45: ldc 'domain_entity'
    //   47: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   50: ifne -> 1243
    //   53: aload #7
    //   55: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   58: ldc 'friend_num'
    //   60: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   63: dconst_0
    //   64: dcmpl
    //   65: ifeq -> 1243
    //   68: aload #7
    //   70: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   73: ldc 'friend_num'
    //   75: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   78: aload #8
    //   80: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   83: ldc 'friend_num'
    //   85: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   88: dcmpl
    //   89: ifne -> 1243
    //   92: aload #7
    //   94: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   97: dstore #9
    //   99: aload #8
    //   101: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   104: dload #9
    //   106: invokestatic round : (D)J
    //   109: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   114: dconst_1
    //   115: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   118: aload #7
    //   120: instanceof net/mcreator/jujutsucraft/entity/DivineDogTotalityEntity
    //   123: ifeq -> 182
    //   126: aload #8
    //   128: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   131: ldc 'TenShadowsTechnique1'
    //   133: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   136: ldc2_w -2.0
    //   139: dcmpl
    //   140: ifle -> 154
    //   143: aload #8
    //   145: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   148: ldc 'TenShadowsTechnique1'
    //   150: dconst_1
    //   151: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   154: aload #8
    //   156: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   159: ldc 'TenShadowsTechnique2'
    //   161: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   164: ldc2_w -2.0
    //   167: dcmpl
    //   168: ifle -> 182
    //   171: aload #8
    //   173: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   176: ldc 'TenShadowsTechnique2'
    //   178: dconst_1
    //   179: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   182: aload #7
    //   184: instanceof net/mcreator/jujutsucraft/entity/MergedBeastAgitoEntity
    //   187: ifeq -> 218
    //   190: aload #8
    //   192: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   195: ldc 'TenShadowsTechnique4'
    //   197: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   200: ldc2_w -2.0
    //   203: dcmpl
    //   204: ifle -> 218
    //   207: aload #8
    //   209: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   212: ldc 'TenShadowsTechnique4'
    //   214: dconst_1
    //   215: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   218: aload #7
    //   220: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
    //   223: ifeq -> 582
    //   226: aload #7
    //   228: instanceof net/minecraft/world/entity/LivingEntity
    //   231: ifeq -> 252
    //   234: aload #7
    //   236: checkcast net/minecraft/world/entity/LivingEntity
    //   239: astore #12
    //   241: aload #12
    //   243: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   246: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   249: goto -> 255
    //   252: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   255: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   258: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_BODY_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   261: invokevirtual get : ()Ljava/lang/Object;
    //   264: if_acmpeq -> 308
    //   267: aload #7
    //   269: instanceof net/minecraft/world/entity/LivingEntity
    //   272: ifeq -> 293
    //   275: aload #7
    //   277: checkcast net/minecraft/world/entity/LivingEntity
    //   280: astore #13
    //   282: aload #13
    //   284: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   287: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   290: goto -> 296
    //   293: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   296: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   299: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   302: invokevirtual get : ()Ljava/lang/Object;
    //   305: if_acmpne -> 582
    //   308: new net/minecraft/world/item/ItemStack
    //   311: dup
    //   312: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   315: invokevirtual get : ()Ljava/lang/Object;
    //   318: checkcast net/minecraft/world/level/ItemLike
    //   321: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   324: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   327: astore #11
    //   329: aload #7
    //   331: instanceof net/minecraft/world/entity/LivingEntity
    //   334: ifeq -> 355
    //   337: aload #7
    //   339: checkcast net/minecraft/world/entity/LivingEntity
    //   342: astore #15
    //   344: aload #15
    //   346: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   349: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   352: goto -> 358
    //   355: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   358: invokevirtual m_41783_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   361: astore #14
    //   363: aload #14
    //   365: ifnull -> 378
    //   368: aload #11
    //   370: aload #14
    //   372: invokevirtual m_6426_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   375: invokevirtual m_41751_ : (Lnet/minecraft/nbt/CompoundTag;)V
    //   378: aload #8
    //   380: instanceof net/minecraft/world/entity/LivingEntity
    //   383: ifeq -> 404
    //   386: aload #8
    //   388: checkcast net/minecraft/world/entity/LivingEntity
    //   391: astore #14
    //   393: aload #14
    //   395: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   398: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   401: goto -> 407
    //   404: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   407: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   410: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   413: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   416: if_acmpeq -> 512
    //   419: aload #8
    //   421: instanceof net/minecraft/world/entity/player/Player
    //   424: ifeq -> 512
    //   427: aload #8
    //   429: checkcast net/minecraft/world/entity/player/Player
    //   432: astore #15
    //   434: aload #8
    //   436: instanceof net/minecraft/world/entity/LivingEntity
    //   439: ifeq -> 460
    //   442: aload #8
    //   444: checkcast net/minecraft/world/entity/LivingEntity
    //   447: astore #17
    //   449: aload #17
    //   451: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   454: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   457: goto -> 463
    //   460: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   463: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   466: astore #16
    //   468: aload #16
    //   470: aload #8
    //   472: instanceof net/minecraft/world/entity/LivingEntity
    //   475: ifeq -> 496
    //   478: aload #8
    //   480: checkcast net/minecraft/world/entity/LivingEntity
    //   483: astore #17
    //   485: aload #17
    //   487: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   490: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   493: goto -> 499
    //   496: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   499: invokevirtual m_41613_ : ()I
    //   502: invokevirtual m_41764_ : (I)V
    //   505: aload #15
    //   507: aload #16
    //   509: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   512: aload #8
    //   514: astore #14
    //   516: aload #14
    //   518: instanceof net/minecraft/world/entity/player/Player
    //   521: ifeq -> 557
    //   524: aload #14
    //   526: checkcast net/minecraft/world/entity/player/Player
    //   529: astore #15
    //   531: aload #15
    //   533: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   536: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   539: iconst_3
    //   540: aload #11
    //   542: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   545: pop
    //   546: aload #15
    //   548: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   551: invokevirtual m_6596_ : ()V
    //   554: goto -> 582
    //   557: aload #14
    //   559: instanceof net/minecraft/world/entity/LivingEntity
    //   562: ifeq -> 582
    //   565: aload #14
    //   567: checkcast net/minecraft/world/entity/LivingEntity
    //   570: astore #16
    //   572: aload #16
    //   574: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   577: aload #11
    //   579: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   582: aload #7
    //   584: instanceof net/mcreator/jujutsucraft/entity/RabbitEscapeEntity
    //   587: ifeq -> 918
    //   590: new net/minecraft/world/phys/Vec3
    //   593: dup
    //   594: dload_1
    //   595: dload_3
    //   596: dload #5
    //   598: invokespecial <init> : (DDD)V
    //   601: astore #12
    //   603: aload_0
    //   604: ldc net/minecraft/world/entity/Entity
    //   606: new net/minecraft/world/phys/AABB
    //   609: dup
    //   610: aload #12
    //   612: aload #12
    //   614: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   617: ldc2_w 64.0
    //   620: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   623: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   628: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   633: astore #13
    //   635: aload #13
    //   637: invokeinterface iterator : ()Ljava/util/Iterator;
    //   642: astore #14
    //   644: aload #14
    //   646: invokeinterface hasNext : ()Z
    //   651: ifeq -> 915
    //   654: aload #14
    //   656: invokeinterface next : ()Ljava/lang/Object;
    //   661: checkcast net/minecraft/world/entity/Entity
    //   664: astore #15
    //   666: aload #15
    //   668: instanceof net/mcreator/jujutsucraft/entity/RabbitEscapeEntity
    //   671: ifeq -> 912
    //   674: aload #7
    //   676: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   679: ldc 'friend_num'
    //   681: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   684: aload #15
    //   686: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   689: ldc 'friend_num'
    //   691: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   694: dcmpl
    //   695: ifne -> 912
    //   698: aload #15
    //   700: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   703: ldc 'Ambush'
    //   705: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   708: ifeq -> 912
    //   711: aload #15
    //   713: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   716: ldc 'domain_entity'
    //   718: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   721: ifne -> 912
    //   724: aload #8
    //   726: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   729: aconst_null
    //   730: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   733: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   736: dup
    //   737: invokespecial <init> : ()V
    //   740: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   743: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   746: getfield PlayerCursePowerChange : D
    //   749: aload #7
    //   751: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   754: ldc_w 'BaseCursePower'
    //   757: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   760: ldc2_w 0.5
    //   763: dmul
    //   764: aload #7
    //   766: instanceof net/minecraft/world/entity/LivingEntity
    //   769: ifeq -> 787
    //   772: aload #7
    //   774: checkcast net/minecraft/world/entity/LivingEntity
    //   777: astore #19
    //   779: aload #19
    //   781: invokevirtual m_21223_ : ()F
    //   784: goto -> 790
    //   787: ldc_w -1.0
    //   790: aload #7
    //   792: instanceof net/minecraft/world/entity/LivingEntity
    //   795: ifeq -> 813
    //   798: aload #7
    //   800: checkcast net/minecraft/world/entity/LivingEntity
    //   803: astore #18
    //   805: aload #18
    //   807: invokevirtual m_21233_ : ()F
    //   810: goto -> 816
    //   813: ldc_w -1.0
    //   816: fconst_1
    //   817: invokestatic max : (FF)F
    //   820: fdiv
    //   821: f2d
    //   822: dmul
    //   823: dadd
    //   824: dstore #16
    //   826: aload #8
    //   828: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   831: aconst_null
    //   832: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   835: dload #16
    //   837: aload #8
    //   839: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   844: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   847: aload_0
    //   848: instanceof net/minecraft/server/level/ServerLevel
    //   851: ifeq -> 896
    //   854: aload_0
    //   855: checkcast net/minecraft/server/level/ServerLevel
    //   858: astore #16
    //   860: aload #16
    //   862: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   865: aload #15
    //   867: invokevirtual m_20185_ : ()D
    //   870: aload #15
    //   872: invokevirtual m_20186_ : ()D
    //   875: aload #15
    //   877: invokevirtual m_20189_ : ()D
    //   880: bipush #10
    //   882: ldc2_w 0.25
    //   885: ldc2_w 0.25
    //   888: ldc2_w 0.25
    //   891: dconst_0
    //   892: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   895: pop
    //   896: aload #15
    //   898: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   901: invokevirtual m_5776_ : ()Z
    //   904: ifne -> 912
    //   907: aload #15
    //   909: invokevirtual m_146870_ : ()V
    //   912: goto -> 644
    //   915: goto -> 1243
    //   918: aload #8
    //   920: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   923: aconst_null
    //   924: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   927: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   930: dup
    //   931: invokespecial <init> : ()V
    //   934: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   937: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   940: getfield PlayerCursePowerChange : D
    //   943: aload #7
    //   945: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   948: ldc_w 'BaseCursePower'
    //   951: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   954: ldc2_w 0.5
    //   957: dmul
    //   958: aload #7
    //   960: instanceof net/minecraft/world/entity/LivingEntity
    //   963: ifeq -> 981
    //   966: aload #7
    //   968: checkcast net/minecraft/world/entity/LivingEntity
    //   971: astore #15
    //   973: aload #15
    //   975: invokevirtual m_21223_ : ()F
    //   978: goto -> 984
    //   981: ldc_w -1.0
    //   984: aload #7
    //   986: instanceof net/minecraft/world/entity/LivingEntity
    //   989: ifeq -> 1007
    //   992: aload #7
    //   994: checkcast net/minecraft/world/entity/LivingEntity
    //   997: astore #14
    //   999: aload #14
    //   1001: invokevirtual m_21233_ : ()F
    //   1004: goto -> 1010
    //   1007: ldc_w -1.0
    //   1010: fconst_1
    //   1011: invokestatic max : (FF)F
    //   1014: fdiv
    //   1015: f2d
    //   1016: dmul
    //   1017: dadd
    //   1018: dstore #12
    //   1020: aload #8
    //   1022: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1025: aconst_null
    //   1026: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1029: dload #12
    //   1031: aload #8
    //   1033: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1038: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1041: aload_0
    //   1042: instanceof net/minecraft/server/level/ServerLevel
    //   1045: ifeq -> 1079
    //   1048: aload_0
    //   1049: checkcast net/minecraft/server/level/ServerLevel
    //   1052: astore #12
    //   1054: aload #12
    //   1056: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1059: dload_1
    //   1060: dload_3
    //   1061: dload #5
    //   1063: bipush #80
    //   1065: ldc2_w 0.5
    //   1068: ldc2_w 0.5
    //   1071: ldc2_w 0.5
    //   1074: dconst_0
    //   1075: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1078: pop
    //   1079: aload #7
    //   1081: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1084: invokevirtual m_5776_ : ()Z
    //   1087: ifne -> 1243
    //   1090: aload #7
    //   1092: invokevirtual m_146870_ : ()V
    //   1095: goto -> 1243
    //   1098: aload #7
    //   1100: instanceof net/mcreator/jujutsucraft/entity/DivineDogBlackEntity
    //   1103: ifne -> 1114
    //   1106: aload #7
    //   1108: instanceof net/mcreator/jujutsucraft/entity/DivineDogWhiteEntity
    //   1111: ifeq -> 1243
    //   1114: aload #7
    //   1116: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1119: ldc_w 'cnt_howl'
    //   1122: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1125: dconst_0
    //   1126: dcmpl
    //   1127: iflt -> 1243
    //   1130: aload #7
    //   1132: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1135: ldc_w 'cnt_howl'
    //   1138: ldc2_w -60.0
    //   1141: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1144: aload_0
    //   1145: instanceof net/minecraft/world/level/Level
    //   1148: ifeq -> 1243
    //   1151: aload_0
    //   1152: checkcast net/minecraft/world/level/Level
    //   1155: astore #12
    //   1157: aload #12
    //   1159: invokevirtual m_5776_ : ()Z
    //   1162: ifne -> 1207
    //   1165: aload #12
    //   1167: aconst_null
    //   1168: dload_1
    //   1169: dload_3
    //   1170: dload #5
    //   1172: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1175: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1178: new net/minecraft/resources/ResourceLocation
    //   1181: dup
    //   1182: ldc_w 'entity.wolf.howl'
    //   1185: invokespecial <init> : (Ljava/lang/String;)V
    //   1188: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1193: checkcast net/minecraft/sounds/SoundEvent
    //   1196: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1199: fconst_2
    //   1200: fconst_1
    //   1201: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1204: goto -> 1243
    //   1207: aload #12
    //   1209: dload_1
    //   1210: dload_3
    //   1211: dload #5
    //   1213: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1216: new net/minecraft/resources/ResourceLocation
    //   1219: dup
    //   1220: ldc_w 'entity.wolf.howl'
    //   1223: invokespecial <init> : (Ljava/lang/String;)V
    //   1226: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1231: checkcast net/minecraft/sounds/SoundEvent
    //   1234: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1237: fconst_2
    //   1238: fconst_1
    //   1239: iconst_0
    //   1240: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1243: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #35	-> 0
    //   #36	-> 10
    //   #37	-> 11
    //   #38	-> 14
    //   #39	-> 19
    //   #40	-> 27
    //   #41	-> 53
    //   #42	-> 68
    //   #43	-> 92
    //   #44	-> 99
    //   #45	-> 118
    //   #46	-> 126
    //   #47	-> 143
    //   #49	-> 154
    //   #50	-> 171
    //   #53	-> 182
    //   #54	-> 190
    //   #55	-> 207
    //   #58	-> 218
    //   #59	-> 226
    //   #60	-> 267
    //   #61	-> 308
    //   #63	-> 329
    //   #64	-> 363
    //   #65	-> 368
    //   #67	-> 378
    //   #68	-> 419
    //   #69	-> 434
    //   #70	-> 468
    //   #71	-> 505
    //   #75	-> 512
    //   #76	-> 516
    //   #77	-> 531
    //   #78	-> 546
    //   #79	-> 557
    //   #80	-> 572
    //   #85	-> 582
    //   #87	-> 590
    //   #88	-> 603
    //   #89	-> 635
    //   #90	-> 666
    //   #91	-> 674
    //   #92	-> 713
    //   #95	-> 724
    //   #94	-> 730
    //   #95	-> 751
    //   #96	-> 764
    //   #97	-> 826
    //   #102	-> 847
    //   #103	-> 860
    //   #104	-> 896
    //   #105	-> 907
    //   #108	-> 912
    //   #109	-> 915
    //   #113	-> 918
    //   #112	-> 924
    //   #113	-> 945
    //   #114	-> 958
    //   #115	-> 1020
    //   #120	-> 1041
    //   #121	-> 1054
    //   #122	-> 1079
    //   #123	-> 1090
    //   #129	-> 1098
    //   #130	-> 1114
    //   #131	-> 1130
    //   #132	-> 1144
    //   #133	-> 1157
    //   #134	-> 1165
    //   #136	-> 1207
    //   #142	-> 1243
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   241	11	12	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   282	11	13	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   344	11	15	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   363	15	14	_nbtTag	Lnet/minecraft/nbt/CompoundTag;
    //   393	11	14	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   449	11	17	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   485	11	17	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   468	44	16	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   434	78	15	_player	Lnet/minecraft/world/entity/player/Player;
    //   531	26	15	_player	Lnet/minecraft/world/entity/player/Player;
    //   572	10	16	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   516	66	14	_entity	Lnet/minecraft/world/entity/Entity;
    //   779	8	19	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   805	8	18	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   826	21	16	_setval	D
    //   860	36	16	_level	Lnet/minecraft/server/level/ServerLevel;
    //   666	246	15	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   603	312	12	_center	Lnet/minecraft/world/phys/Vec3;
    //   635	280	13	_entfound	Ljava/util/List;
    //   973	8	15	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   999	8	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1020	21	12	_setval	D
    //   1054	25	12	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1157	86	12	_level	Lnet/minecraft/world/level/Level;
    //   0	1244	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1244	1	x	D
    //   0	1244	3	y	D
    //   0	1244	5	z	D
    //   0	1244	7	entity	Lnet/minecraft/world/entity/Entity;
    //   0	1244	8	sourceentity	Lnet/minecraft/world/entity/Entity;
    //   14	1230	9	NUM1	D
    //   19	1225	11	item_a	Lnet/minecraft/world/item/ItemStack;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   635	280	13	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TenShadowsTechniqueProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */