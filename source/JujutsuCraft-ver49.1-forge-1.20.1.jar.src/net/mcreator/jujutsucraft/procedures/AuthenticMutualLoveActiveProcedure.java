package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AuthenticMutualLoveActiveProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: ldc ''
    //   8: astore #8
    //   10: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   13: astore #9
    //   15: iconst_0
    //   16: istore #10
    //   18: iconst_0
    //   19: istore #11
    //   21: dconst_0
    //   22: dstore #12
    //   24: dconst_0
    //   25: dstore #14
    //   27: dconst_0
    //   28: dstore #16
    //   30: dconst_0
    //   31: dstore #18
    //   33: dconst_0
    //   34: dstore #20
    //   36: dconst_0
    //   37: dstore #22
    //   39: dconst_0
    //   40: dstore #24
    //   42: dconst_0
    //   43: dstore #26
    //   45: dconst_0
    //   46: dstore #28
    //   48: dconst_0
    //   49: dstore #30
    //   51: dconst_0
    //   52: dstore #32
    //   54: dconst_0
    //   55: dstore #34
    //   57: aload_0
    //   58: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   61: getfield DomainExpansionRadius : D
    //   64: ldc2_w 2.0
    //   67: dmul
    //   68: dstore #16
    //   70: aload #7
    //   72: instanceof net/minecraft/world/entity/LivingEntity
    //   75: ifeq -> 123
    //   78: aload #7
    //   80: checkcast net/minecraft/world/entity/LivingEntity
    //   83: astore #36
    //   85: aload #36
    //   87: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   90: invokevirtual get : ()Ljava/lang/Object;
    //   93: checkcast net/minecraft/world/effect/MobEffect
    //   96: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   99: ifeq -> 123
    //   102: aload #36
    //   104: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   107: invokevirtual get : ()Ljava/lang/Object;
    //   110: checkcast net/minecraft/world/effect/MobEffect
    //   113: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   116: invokevirtual m_19557_ : ()I
    //   119: i2d
    //   120: goto -> 124
    //   123: dconst_0
    //   124: dstore #22
    //   126: aload #7
    //   128: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   131: ldc 'Failed'
    //   133: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   136: ifne -> 1618
    //   139: aload #7
    //   141: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   144: ldc 'skill'
    //   146: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   149: dstore #12
    //   151: aload #7
    //   153: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   156: ldc 'COOLDOWN_TICKS'
    //   158: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   161: dstore #18
    //   163: ldc ''
    //   165: astore #8
    //   167: iconst_0
    //   168: istore #11
    //   170: aload #7
    //   172: instanceof net/minecraft/world/entity/player/Player
    //   175: ifeq -> 400
    //   178: new java/util/concurrent/atomic/AtomicReference
    //   181: dup
    //   182: invokespecial <init> : ()V
    //   185: astore #36
    //   187: aload #7
    //   189: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
    //   192: aconst_null
    //   193: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   196: aload #36
    //   198: dup
    //   199: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
    //   202: pop
    //   203: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   208: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   211: aload #36
    //   213: invokevirtual get : ()Ljava/lang/Object;
    //   216: ifnull -> 397
    //   219: iconst_0
    //   220: istore #37
    //   222: iload #37
    //   224: aload #36
    //   226: invokevirtual get : ()Ljava/lang/Object;
    //   229: checkcast net/minecraftforge/items/IItemHandler
    //   232: invokeinterface getSlots : ()I
    //   237: if_icmpge -> 397
    //   240: aload #36
    //   242: invokevirtual get : ()Ljava/lang/Object;
    //   245: checkcast net/minecraftforge/items/IItemHandler
    //   248: iload #37
    //   250: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
    //   255: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   258: astore #38
    //   260: aload #38
    //   262: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   265: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.COPIED_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   268: invokevirtual get : ()Ljava/lang/Object;
    //   271: if_acmpne -> 391
    //   274: aload #38
    //   276: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   279: ldc 'skill'
    //   281: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   284: dconst_0
    //   285: dcmpl
    //   286: ifle -> 391
    //   289: iconst_1
    //   290: istore #11
    //   292: aload #7
    //   294: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   297: ldc 'skill'
    //   299: aload #38
    //   301: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   304: ldc 'skill'
    //   306: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   309: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   312: aload #7
    //   314: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   317: ldc 'effect'
    //   319: aload #38
    //   321: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   324: ldc 'effect'
    //   326: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   329: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   332: aload #7
    //   334: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   337: ldc 'COOLDOWN_TICKS'
    //   339: aload #38
    //   341: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   344: ldc 'COOLDOWN_TICKS'
    //   346: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   349: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   352: aload #38
    //   354: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   357: ldc 'COOLDOWN_TICKS'
    //   359: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   362: dstore #26
    //   364: aload #38
    //   366: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   369: ldc 'SHIKIGAMI_NAME'
    //   371: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   374: astore #8
    //   376: aload #38
    //   378: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   381: ldc 'SHIKIGAMI_HP'
    //   383: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   386: dstore #14
    //   388: goto -> 397
    //   391: iinc #37, 1
    //   394: goto -> 222
    //   397: goto -> 810
    //   400: dconst_0
    //   401: dstore #26
    //   403: iconst_0
    //   404: istore #36
    //   406: iload #36
    //   408: iconst_4
    //   409: if_icmpge -> 593
    //   412: aload #7
    //   414: instanceof net/minecraft/world/entity/LivingEntity
    //   417: ifeq -> 444
    //   420: aload #7
    //   422: checkcast net/minecraft/world/entity/LivingEntity
    //   425: astore #37
    //   427: aload #37
    //   429: getstatic net/minecraft/world/entity/EquipmentSlot$Type.ARMOR : Lnet/minecraft/world/entity/EquipmentSlot$Type;
    //   432: dload #26
    //   434: d2i
    //   435: invokestatic m_20744_ : (Lnet/minecraft/world/entity/EquipmentSlot$Type;I)Lnet/minecraft/world/entity/EquipmentSlot;
    //   438: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   441: goto -> 447
    //   444: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   447: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   450: astore #9
    //   452: aload #9
    //   454: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   457: ldc 'skill'
    //   459: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   462: dconst_0
    //   463: dcmpl
    //   464: ifle -> 569
    //   467: iconst_1
    //   468: istore #11
    //   470: aload #7
    //   472: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   475: ldc 'skill'
    //   477: aload #9
    //   479: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   482: ldc 'skill'
    //   484: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   487: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   490: aload #7
    //   492: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   495: ldc 'effect'
    //   497: aload #9
    //   499: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   502: ldc 'effect'
    //   504: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   507: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   510: aload #7
    //   512: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   515: ldc 'COOLDOWN_TICKS'
    //   517: aload #9
    //   519: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   522: ldc 'COOLDOWN_TICKS'
    //   524: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   527: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   530: aload #9
    //   532: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   535: ldc 'COOLDOWN_TICKS'
    //   537: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   540: dstore #26
    //   542: aload #9
    //   544: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   547: ldc 'SHIKIGAMI_NAME'
    //   549: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   552: astore #8
    //   554: aload #9
    //   556: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   559: ldc 'SHIKIGAMI_HP'
    //   561: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   564: dstore #14
    //   566: goto -> 593
    //   569: dload #26
    //   571: dconst_1
    //   572: dadd
    //   573: dstore #26
    //   575: dload #26
    //   577: ldc2_w 3.0
    //   580: dcmpl
    //   581: ifle -> 587
    //   584: goto -> 593
    //   587: iinc #36, 1
    //   590: goto -> 406
    //   593: aload #7
    //   595: instanceof net/minecraft/world/entity/Mob
    //   598: ifeq -> 616
    //   601: aload #7
    //   603: checkcast net/minecraft/world/entity/Mob
    //   606: astore #36
    //   608: aload #36
    //   610: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   613: goto -> 617
    //   616: aconst_null
    //   617: instanceof net/minecraft/world/entity/LivingEntity
    //   620: ifeq -> 810
    //   623: iload #11
    //   625: ifeq -> 756
    //   628: aload #7
    //   630: instanceof net/minecraft/world/entity/Mob
    //   633: ifeq -> 651
    //   636: aload #7
    //   638: checkcast net/minecraft/world/entity/Mob
    //   641: astore #37
    //   643: aload #37
    //   645: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   648: goto -> 652
    //   651: aconst_null
    //   652: astore #41
    //   654: aload #41
    //   656: instanceof net/minecraft/world/entity/LivingEntity
    //   659: ifeq -> 686
    //   662: aload #41
    //   664: checkcast net/minecraft/world/entity/LivingEntity
    //   667: astore #38
    //   669: aload #38
    //   671: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   674: invokevirtual get : ()Ljava/lang/Object;
    //   677: checkcast net/minecraft/world/effect/MobEffect
    //   680: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   683: ifne -> 756
    //   686: aload #7
    //   688: instanceof net/minecraft/world/entity/Mob
    //   691: ifeq -> 709
    //   694: aload #7
    //   696: checkcast net/minecraft/world/entity/Mob
    //   699: astore #39
    //   701: aload #39
    //   703: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   706: goto -> 710
    //   709: aconst_null
    //   710: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   713: ldc 'CursedSpirit'
    //   715: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   718: ifne -> 756
    //   721: aload #7
    //   723: instanceof net/minecraft/world/entity/Mob
    //   726: ifeq -> 744
    //   729: aload #7
    //   731: checkcast net/minecraft/world/entity/Mob
    //   734: astore #40
    //   736: aload #40
    //   738: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   741: goto -> 745
    //   744: aconst_null
    //   745: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   748: ldc 'CurseUser'
    //   750: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   753: ifeq -> 810
    //   756: iconst_1
    //   757: istore #11
    //   759: aload #7
    //   761: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   764: ldc 'skill'
    //   766: ldc2_w 2815.0
    //   769: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   772: aload #7
    //   774: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   777: ldc 'effect'
    //   779: dconst_0
    //   780: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   783: aload #7
    //   785: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   788: ldc 'COOLDOWN_TICKS'
    //   790: ldc2_w 350.0
    //   793: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   796: ldc2_w 350.0
    //   799: dstore #26
    //   801: ldc 'jujutsucraft:entity_jacobs_ladder_circle'
    //   803: astore #8
    //   805: ldc2_w 200.0
    //   808: dstore #14
    //   810: iload #11
    //   812: ifeq -> 1594
    //   815: aload #8
    //   817: invokevirtual isEmpty : ()Z
    //   820: ifne -> 1458
    //   823: dload #22
    //   825: dload #26
    //   827: ldc2_w 75.0
    //   830: ddiv
    //   831: invokestatic ceil : (D)D
    //   834: dconst_1
    //   835: invokestatic max : (DD)D
    //   838: ldc2_w 40.0
    //   841: dmul
    //   842: invokestatic round : (D)J
    //   845: l2d
    //   846: drem
    //   847: dconst_0
    //   848: dcmpl
    //   849: ifeq -> 865
    //   852: aload #7
    //   854: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   857: ldc 'StartDomainAttack'
    //   859: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   862: ifeq -> 1594
    //   865: ldc2_w 250.0
    //   868: dload #26
    //   870: dsub
    //   871: ldc2_w 75.0
    //   874: invokestatic max : (DD)D
    //   877: ldc2_w 75.0
    //   880: ddiv
    //   881: invokestatic ceil : (D)D
    //   884: dstore #34
    //   886: iconst_1
    //   887: istore #10
    //   889: new net/minecraft/world/phys/Vec3
    //   892: dup
    //   893: aload #7
    //   895: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   898: ldc 'x_pos_doma'
    //   900: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   903: aload #7
    //   905: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   908: ldc 'y_pos_doma'
    //   910: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   913: aload #7
    //   915: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   918: ldc_w 'z_pos_doma'
    //   921: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   924: invokespecial <init> : (DDD)V
    //   927: astore #36
    //   929: aload_0
    //   930: ldc net/minecraft/world/entity/Entity
    //   932: new net/minecraft/world/phys/AABB
    //   935: dup
    //   936: aload #36
    //   938: aload #36
    //   940: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   943: dload #16
    //   945: ldc2_w 2.0
    //   948: ddiv
    //   949: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   952: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   957: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   962: astore #37
    //   964: aload #37
    //   966: invokeinterface iterator : ()Ljava/util/Iterator;
    //   971: astore #38
    //   973: aload #38
    //   975: invokeinterface hasNext : ()Z
    //   980: ifeq -> 1046
    //   983: aload #38
    //   985: invokeinterface next : ()Ljava/lang/Object;
    //   990: checkcast net/minecraft/world/entity/Entity
    //   993: astore #39
    //   995: aload #7
    //   997: aload #39
    //   999: if_acmpeq -> 1043
    //   1002: aload #39
    //   1004: instanceof net/minecraft/world/entity/LivingEntity
    //   1007: ifeq -> 1043
    //   1010: aload #39
    //   1012: invokevirtual m_6084_ : ()Z
    //   1015: ifeq -> 1043
    //   1018: aload_0
    //   1019: aload #7
    //   1021: aload #39
    //   1023: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1026: ifeq -> 1043
    //   1029: aload_0
    //   1030: aload #7
    //   1032: aload #39
    //   1034: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1037: ifeq -> 1043
    //   1040: iconst_0
    //   1041: istore #10
    //   1043: goto -> 973
    //   1046: iload #10
    //   1048: ifne -> 1444
    //   1051: aload #7
    //   1053: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1056: ldc 'StartDomainAttack'
    //   1058: iconst_0
    //   1059: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1062: dconst_0
    //   1063: dstore #32
    //   1065: iconst_0
    //   1066: istore #36
    //   1068: iload #36
    //   1070: dload #34
    //   1072: invokestatic round : (D)J
    //   1075: l2i
    //   1076: if_icmpge -> 1441
    //   1079: dload #32
    //   1081: dconst_1
    //   1082: dadd
    //   1083: dstore #32
    //   1085: invokestatic random : ()D
    //   1088: ldc2_w 0.5
    //   1091: dcmpg
    //   1092: iflt -> 1102
    //   1095: dload #32
    //   1097: dconst_1
    //   1098: dcmpg
    //   1099: ifgt -> 1435
    //   1102: invokestatic random : ()D
    //   1105: ldc2_w 360.0
    //   1108: dmul
    //   1109: invokestatic toRadians : (D)D
    //   1112: dstore #26
    //   1114: aload #7
    //   1116: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1119: ldc 'x_pos_doma'
    //   1121: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1124: dload #26
    //   1126: invokestatic sin : (D)D
    //   1129: dload #16
    //   1131: ldc2_w 2.0
    //   1134: ddiv
    //   1135: ldc2_w 4.0
    //   1138: dsub
    //   1139: dmul
    //   1140: dadd
    //   1141: invokestatic random : ()D
    //   1144: ldc2_w 0.5
    //   1147: dmul
    //   1148: dadd
    //   1149: dstore #20
    //   1151: aload #7
    //   1153: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1156: ldc 'y_pos_doma'
    //   1158: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1161: invokestatic random : ()D
    //   1164: ldc2_w 0.5
    //   1167: dmul
    //   1168: dadd
    //   1169: dstore #28
    //   1171: aload #7
    //   1173: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1176: ldc_w 'z_pos_doma'
    //   1179: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1182: dload #26
    //   1184: invokestatic cos : (D)D
    //   1187: dload #16
    //   1189: ldc2_w 2.0
    //   1192: ddiv
    //   1193: ldc2_w 4.0
    //   1196: dsub
    //   1197: dmul
    //   1198: dadd
    //   1199: invokestatic random : ()D
    //   1202: ldc2_w 0.5
    //   1205: dmul
    //   1206: dadd
    //   1207: dstore #24
    //   1209: aload_0
    //   1210: instanceof net/minecraft/server/level/ServerLevel
    //   1213: ifeq -> 1301
    //   1216: aload_0
    //   1217: checkcast net/minecraft/server/level/ServerLevel
    //   1220: astore #37
    //   1222: aload #37
    //   1224: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1227: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1230: new net/minecraft/commands/CommandSourceStack
    //   1233: dup
    //   1234: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1237: new net/minecraft/world/phys/Vec3
    //   1240: dup
    //   1241: dload #20
    //   1243: dload #28
    //   1245: dload #24
    //   1247: invokespecial <init> : (DDD)V
    //   1250: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   1253: aload #37
    //   1255: iconst_4
    //   1256: ldc ''
    //   1258: ldc ''
    //   1260: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1263: aload #37
    //   1265: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1268: aconst_null
    //   1269: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1272: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   1275: aload #8
    //   1277: dload #14
    //   1279: invokestatic round : (D)J
    //   1282: dload #14
    //   1284: invokestatic round : (D)J
    //   1287: dload #26
    //   1289: invokestatic toDegrees : (D)D
    //   1292: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;JJD)Ljava/lang/String;
    //   1297: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1300: pop
    //   1301: new net/minecraft/world/phys/Vec3
    //   1304: dup
    //   1305: dload #20
    //   1307: dload #28
    //   1309: dload #24
    //   1311: invokespecial <init> : (DDD)V
    //   1314: astore #37
    //   1316: aload_0
    //   1317: ldc net/minecraft/world/entity/Entity
    //   1319: new net/minecraft/world/phys/AABB
    //   1322: dup
    //   1323: aload #37
    //   1325: aload #37
    //   1327: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1330: ldc2_w 0.5
    //   1333: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1336: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1341: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1346: astore #38
    //   1348: aload #38
    //   1350: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1355: astore #39
    //   1357: aload #39
    //   1359: invokeinterface hasNext : ()Z
    //   1364: ifeq -> 1435
    //   1367: aload #39
    //   1369: invokeinterface next : ()Ljava/lang/Object;
    //   1374: checkcast net/minecraft/world/entity/Entity
    //   1377: astore #40
    //   1379: aload #40
    //   1381: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1384: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1387: new net/minecraft/resources/ResourceLocation
    //   1390: dup
    //   1391: ldc_w 'forge:ranged_ammo'
    //   1394: invokespecial <init> : (Ljava/lang/String;)V
    //   1397: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1400: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1403: ifeq -> 1432
    //   1406: aload #40
    //   1408: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1411: ldc_w 'NameRanged_ranged'
    //   1414: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1417: dconst_0
    //   1418: dcmpl
    //   1419: ifne -> 1432
    //   1422: aload #7
    //   1424: aload #40
    //   1426: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1429: goto -> 1435
    //   1432: goto -> 1357
    //   1435: iinc #36, 1
    //   1438: goto -> 1068
    //   1441: goto -> 1594
    //   1444: aload #7
    //   1446: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1449: ldc 'StartDomainAttack'
    //   1451: iconst_1
    //   1452: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1455: goto -> 1594
    //   1458: aload #7
    //   1460: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1463: ldc 'skill'
    //   1465: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1468: ldc2_w 100.0
    //   1471: drem
    //   1472: ldc2_w 20.0
    //   1475: dcmpg
    //   1476: ifgt -> 1594
    //   1479: aload #7
    //   1481: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1484: ldc 'skill'
    //   1486: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1489: ldc2_w 100.0
    //   1492: dcmpl
    //   1493: iflt -> 1594
    //   1496: aload #7
    //   1498: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1501: ldc 'skill'
    //   1503: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1506: ldc2_w 500.0
    //   1509: dcmpl
    //   1510: iflt -> 1530
    //   1513: aload #7
    //   1515: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1518: ldc 'skill'
    //   1520: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1523: ldc2_w 600.0
    //   1526: dcmpg
    //   1527: iflt -> 1594
    //   1530: aload #7
    //   1532: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1535: ldc_w 'skill_domain'
    //   1538: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1541: dstore #30
    //   1543: aload #7
    //   1545: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1548: ldc_w 'skill_domain'
    //   1551: aload #7
    //   1553: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1556: ldc 'skill'
    //   1558: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1561: ldc2_w 100.0
    //   1564: ddiv
    //   1565: invokestatic floor : (D)D
    //   1568: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1571: aload_0
    //   1572: dload_1
    //   1573: dload_3
    //   1574: dload #5
    //   1576: aload #7
    //   1578: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1581: aload #7
    //   1583: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1586: ldc_w 'skill_domain'
    //   1589: dload #30
    //   1591: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1594: aload #7
    //   1596: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1599: ldc 'skill'
    //   1601: dload #12
    //   1603: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1606: aload #7
    //   1608: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1611: ldc 'COOLDOWN_TICKS'
    //   1613: dload #18
    //   1615: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1618: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #33	-> 0
    //   #34	-> 5
    //   #35	-> 6
    //   #36	-> 10
    //   #37	-> 15
    //   #38	-> 18
    //   #39	-> 21
    //   #40	-> 24
    //   #41	-> 27
    //   #42	-> 30
    //   #43	-> 33
    //   #44	-> 36
    //   #45	-> 39
    //   #46	-> 42
    //   #47	-> 45
    //   #48	-> 48
    //   #49	-> 51
    //   #50	-> 54
    //   #51	-> 57
    //   #52	-> 70
    //   #53	-> 126
    //   #54	-> 139
    //   #55	-> 151
    //   #56	-> 163
    //   #57	-> 167
    //   #58	-> 170
    //   #60	-> 178
    //   #61	-> 187
    //   #62	-> 211
    //   #63	-> 219
    //   #64	-> 240
    //   #65	-> 260
    //   #66	-> 274
    //   #67	-> 289
    //   #68	-> 292
    //   #69	-> 312
    //   #70	-> 332
    //   #71	-> 352
    //   #72	-> 364
    //   #73	-> 376
    //   #74	-> 388
    //   #63	-> 391
    //   #79	-> 397
    //   #81	-> 400
    //   #82	-> 403
    //   #83	-> 412
    //   #84	-> 452
    //   #85	-> 467
    //   #86	-> 470
    //   #87	-> 490
    //   #88	-> 510
    //   #89	-> 530
    //   #90	-> 542
    //   #91	-> 554
    //   #92	-> 566
    //   #94	-> 569
    //   #95	-> 575
    //   #96	-> 584
    //   #82	-> 587
    //   #99	-> 593
    //   #100	-> 623
    //   #101	-> 686
    //   #102	-> 721
    //   #103	-> 756
    //   #104	-> 759
    //   #105	-> 772
    //   #106	-> 783
    //   #107	-> 796
    //   #108	-> 801
    //   #109	-> 805
    //   #113	-> 810
    //   #114	-> 815
    //   #115	-> 823
    //   #116	-> 865
    //   #117	-> 886
    //   #119	-> 889
    //   #120	-> 929
    //   #121	-> 964
    //   #122	-> 995
    //   #123	-> 1002
    //   #124	-> 1018
    //   #125	-> 1040
    //   #129	-> 1043
    //   #131	-> 1046
    //   #132	-> 1051
    //   #133	-> 1062
    //   #134	-> 1065
    //   #135	-> 1079
    //   #136	-> 1085
    //   #137	-> 1102
    //   #138	-> 1114
    //   #139	-> 1151
    //   #140	-> 1171
    //   #141	-> 1209
    //   #142	-> 1222
    //   #143	-> 1260
    //   #144	-> 1279
    //   #142	-> 1297
    //   #146	-> 1301
    //   #147	-> 1316
    //   #148	-> 1348
    //   #149	-> 1379
    //   #150	-> 1406
    //   #151	-> 1422
    //   #152	-> 1429
    //   #155	-> 1432
    //   #134	-> 1435
    //   #160	-> 1444
    //   #164	-> 1458
    //   #165	-> 1496
    //   #166	-> 1530
    //   #167	-> 1543
    //   #168	-> 1571
    //   #169	-> 1581
    //   #174	-> 1594
    //   #175	-> 1606
    //   #177	-> 1618
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   85	38	36	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   260	131	38	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
    //   222	175	37	_idx	I
    //   187	210	36	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
    //   427	17	37	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   406	187	36	index0	I
    //   608	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   643	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   669	17	38	_livEnt39	Lnet/minecraft/world/entity/LivingEntity;
    //   701	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   736	8	40	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   995	48	39	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   929	117	36	_center	Lnet/minecraft/world/phys/Vec3;
    //   964	82	37	_entfound	Ljava/util/List;
    //   1222	79	37	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1379	53	40	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1316	119	37	_center	Lnet/minecraft/world/phys/Vec3;
    //   1348	87	38	_entfound	Ljava/util/List;
    //   1068	373	36	index1	I
    //   0	1619	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1619	1	x	D
    //   0	1619	3	y	D
    //   0	1619	5	z	D
    //   0	1619	7	entity	Lnet/minecraft/world/entity/Entity;
    //   10	1609	8	STR1	Ljava/lang/String;
    //   15	1604	9	item_a	Lnet/minecraft/world/item/ItemStack;
    //   18	1601	10	failed	Z
    //   21	1598	11	logic_attack	Z
    //   24	1595	12	old_skill	D
    //   27	1592	14	HP	D
    //   30	1589	16	range	D
    //   33	1586	18	old_cooldown	D
    //   36	1583	20	x_pos	D
    //   39	1580	22	tick	D
    //   42	1577	24	z_pos	D
    //   45	1574	26	num1	D
    //   48	1571	28	y_pos	D
    //   51	1568	30	old_skill_domain	D
    //   54	1565	32	num3	D
    //   57	1562	34	num2	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   187	210	36	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
    //   964	82	37	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
    //   1348	87	38	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AuthenticMutualLoveActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */