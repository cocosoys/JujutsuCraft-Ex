package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AttackContinueProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   9: astore #8
    //   11: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   14: astore #9
    //   16: iconst_0
    //   17: istore #10
    //   19: iconst_0
    //   20: istore #11
    //   22: iconst_0
    //   23: istore #12
    //   25: iconst_0
    //   26: istore #13
    //   28: aconst_null
    //   29: astore #14
    //   31: dconst_0
    //   32: dstore #15
    //   34: dconst_0
    //   35: dstore #17
    //   37: dconst_0
    //   38: dstore #19
    //   40: dconst_0
    //   41: dstore #21
    //   43: dconst_0
    //   44: dstore #23
    //   46: dconst_0
    //   47: dstore #25
    //   49: dconst_0
    //   50: dstore #27
    //   52: dconst_0
    //   53: dstore #29
    //   55: dconst_0
    //   56: dstore #31
    //   58: dconst_0
    //   59: dstore #33
    //   61: dconst_0
    //   62: dstore #35
    //   64: dconst_0
    //   65: dstore #37
    //   67: dconst_0
    //   68: dstore #39
    //   70: dconst_0
    //   71: dstore #41
    //   73: dconst_0
    //   74: dstore #43
    //   76: dconst_0
    //   77: dstore #45
    //   79: dconst_0
    //   80: dstore #47
    //   82: dconst_0
    //   83: dstore #49
    //   85: aload #7
    //   87: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   90: ldc 'cnt1'
    //   92: aload #7
    //   94: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   97: ldc 'cnt1'
    //   99: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   102: dconst_1
    //   103: dadd
    //   104: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   107: aload #7
    //   109: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   112: ldc 'cnt5'
    //   114: aload #7
    //   116: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   119: ldc 'cnt5'
    //   121: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   124: dconst_1
    //   125: dadd
    //   126: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   129: aload #7
    //   131: instanceof net/minecraft/world/entity/Mob
    //   134: ifeq -> 152
    //   137: aload #7
    //   139: checkcast net/minecraft/world/entity/Mob
    //   142: astore #51
    //   144: aload #51
    //   146: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   149: goto -> 153
    //   152: aconst_null
    //   153: astore #14
    //   155: aload #7
    //   157: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   160: istore #12
    //   162: aload #7
    //   164: instanceof net/minecraft/world/entity/player/Player
    //   167: ifeq -> 208
    //   170: aload #7
    //   172: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   175: aconst_null
    //   176: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   179: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   182: dup
    //   183: invokespecial <init> : ()V
    //   186: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   189: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   192: astore #51
    //   194: aload #51
    //   196: getfield PlayerCurseTechnique : D
    //   199: dstore #37
    //   201: aload #51
    //   203: getfield PlayerCurseTechnique2 : D
    //   206: dstore #35
    //   208: aload #7
    //   210: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   213: ldc 'cnt7'
    //   215: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   218: dconst_0
    //   219: dcmpl
    //   220: ifne -> 285
    //   223: aload #7
    //   225: instanceof net/minecraft/world/entity/LivingEntity
    //   228: ifeq -> 285
    //   231: aload #7
    //   233: checkcast net/minecraft/world/entity/LivingEntity
    //   236: astore #51
    //   238: aload #51
    //   240: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   243: invokevirtual m_5776_ : ()Z
    //   246: ifne -> 285
    //   249: aload #51
    //   251: new net/minecraft/world/effect/MobEffectInstance
    //   254: dup
    //   255: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   258: invokevirtual get : ()Ljava/lang/Object;
    //   261: checkcast net/minecraft/world/effect/MobEffect
    //   264: aload #7
    //   266: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   269: ldc 'COOLDOWN_TICKS'
    //   271: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   274: d2i
    //   275: iconst_1
    //   276: iconst_0
    //   277: iconst_0
    //   278: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   281: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   284: pop
    //   285: aload #7
    //   287: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   290: ldc 'cnt1'
    //   292: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   295: ldc2_w 10.0
    //   298: dcmpg
    //   299: ifge -> 421
    //   302: aload #7
    //   304: instanceof net/minecraft/world/entity/LivingEntity
    //   307: ifeq -> 348
    //   310: aload #7
    //   312: checkcast net/minecraft/world/entity/LivingEntity
    //   315: astore #51
    //   317: aload #51
    //   319: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   322: invokevirtual m_5776_ : ()Z
    //   325: ifne -> 348
    //   328: aload #51
    //   330: new net/minecraft/world/effect/MobEffectInstance
    //   333: dup
    //   334: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   337: iconst_2
    //   338: iconst_3
    //   339: iconst_0
    //   340: iconst_0
    //   341: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   344: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   347: pop
    //   348: aload #7
    //   350: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   353: ldc 'Damage'
    //   355: ldc2_w 4.0
    //   358: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   361: aload #7
    //   363: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   366: dload #37
    //   368: ldc2_w 19.0
    //   371: dcmpl
    //   372: ifeq -> 384
    //   375: dload #35
    //   377: ldc2_w 19.0
    //   380: dcmpl
    //   381: ifne -> 2725
    //   384: aload #7
    //   386: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   389: ifeq -> 2725
    //   392: aload #7
    //   394: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   397: ldc 'cnt1'
    //   399: aload #7
    //   401: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   404: ldc 'cnt1'
    //   406: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   409: ldc2_w 9.0
    //   412: invokestatic max : (DD)D
    //   415: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   418: goto -> 2725
    //   421: aload #7
    //   423: instanceof net/minecraft/world/entity/LivingEntity
    //   426: ifeq -> 467
    //   429: aload #7
    //   431: checkcast net/minecraft/world/entity/LivingEntity
    //   434: astore #51
    //   436: aload #51
    //   438: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   441: invokevirtual m_5776_ : ()Z
    //   444: ifne -> 467
    //   447: aload #51
    //   449: new net/minecraft/world/effect/MobEffectInstance
    //   452: dup
    //   453: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   456: iconst_2
    //   457: iconst_2
    //   458: iconst_0
    //   459: iconst_0
    //   460: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   463: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   466: pop
    //   467: aload #7
    //   469: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   472: ldc 'cnt2'
    //   474: dconst_0
    //   475: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   478: aload #7
    //   480: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   483: ldc 'cnt1'
    //   485: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   488: dstore #25
    //   490: aload #7
    //   492: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   495: ldc 'skill'
    //   497: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   500: dstore #15
    //   502: aload #7
    //   504: invokevirtual m_20185_ : ()D
    //   507: dstore #21
    //   509: aload #7
    //   511: invokevirtual m_20186_ : ()D
    //   514: aload #7
    //   516: invokevirtual m_20206_ : ()F
    //   519: f2d
    //   520: ldc2_w 0.75
    //   523: dmul
    //   524: dadd
    //   525: dstore #29
    //   527: aload #7
    //   529: invokevirtual m_20189_ : ()D
    //   532: dstore #39
    //   534: aload #7
    //   536: instanceof net/minecraft/world/entity/LivingEntity
    //   539: ifeq -> 557
    //   542: aload #7
    //   544: checkcast net/minecraft/world/entity/LivingEntity
    //   547: astore #51
    //   549: aload #51
    //   551: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   554: goto -> 560
    //   557: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   560: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   563: astore #9
    //   565: aload #7
    //   567: instanceof net/minecraft/world/entity/LivingEntity
    //   570: ifeq -> 588
    //   573: aload #7
    //   575: checkcast net/minecraft/world/entity/LivingEntity
    //   578: astore #51
    //   580: aload #51
    //   582: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   585: goto -> 591
    //   588: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   591: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   594: astore #8
    //   596: aload #7
    //   598: invokevirtual m_20096_ : ()Z
    //   601: ifeq -> 716
    //   604: aload #7
    //   606: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
    //   609: ifne -> 630
    //   612: dload #37
    //   614: ldc2_w 16.0
    //   617: dcmpl
    //   618: ifeq -> 630
    //   621: dload #35
    //   623: ldc2_w 16.0
    //   626: dcmpl
    //   627: ifne -> 659
    //   630: aload #7
    //   632: instanceof net/minecraft/world/entity/player/Player
    //   635: ifeq -> 641
    //   638: goto -> 659
    //   641: aload #7
    //   643: getfield f_19797_ : I
    //   646: sipush #400
    //   649: irem
    //   650: sipush #200
    //   653: if_icmple -> 659
    //   656: iconst_1
    //   657: istore #11
    //   659: aload #7
    //   661: instanceof net/mcreator/jujutsucraft/entity/HigurumaHiromiEntity
    //   664: ifne -> 685
    //   667: dload #37
    //   669: ldc2_w 27.0
    //   672: dcmpl
    //   673: ifeq -> 685
    //   676: dload #35
    //   678: ldc2_w 27.0
    //   681: dcmpl
    //   682: ifne -> 716
    //   685: aload #9
    //   687: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   690: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL : Lnet/minecraftforge/registries/RegistryObject;
    //   693: invokevirtual get : ()Ljava/lang/Object;
    //   696: if_acmpeq -> 713
    //   699: aload #8
    //   701: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   704: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL : Lnet/minecraftforge/registries/RegistryObject;
    //   707: invokevirtual get : ()Ljava/lang/Object;
    //   710: if_acmpne -> 716
    //   713: iconst_1
    //   714: istore #11
    //   716: aload #7
    //   718: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   721: ldc 'cnt5'
    //   723: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   726: ldc2_w 100.0
    //   729: dcmpg
    //   730: ifgt -> 2697
    //   733: aload #7
    //   735: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   738: ldc 'cnt1'
    //   740: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   743: ldc2_w 20.0
    //   746: dcmpl
    //   747: ifle -> 1162
    //   750: aload #7
    //   752: instanceof net/minecraft/world/entity/player/Player
    //   755: ifeq -> 773
    //   758: aload #7
    //   760: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   763: ldc 'PRESS_Z'
    //   765: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   768: istore #13
    //   770: goto -> 1097
    //   773: iload #11
    //   775: ifeq -> 784
    //   778: iconst_1
    //   779: istore #13
    //   781: goto -> 1097
    //   784: aload #7
    //   786: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   789: dstore #47
    //   791: aload #7
    //   793: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   796: dstore #49
    //   798: aload #7
    //   800: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   803: dstore #19
    //   805: dload #19
    //   807: dload #19
    //   809: dmul
    //   810: dload #47
    //   812: dload #49
    //   814: dmul
    //   815: invokestatic sqrt : (D)D
    //   818: dmul
    //   819: dstore #19
    //   821: ldc2_w 2.5
    //   824: dload #19
    //   826: dmul
    //   827: dstore #23
    //   829: aload #14
    //   831: instanceof net/minecraft/world/entity/LivingEntity
    //   834: ifeq -> 868
    //   837: aload #7
    //   839: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   842: ldc2_w 6.0
    //   845: dload #19
    //   847: dmul
    //   848: dcmpg
    //   849: ifge -> 868
    //   852: aload #14
    //   854: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   857: ldc 'attack'
    //   859: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   862: ifeq -> 868
    //   865: iconst_1
    //   866: istore #13
    //   868: iload #13
    //   870: ifne -> 1097
    //   873: aload #7
    //   875: invokevirtual m_146908_ : ()F
    //   878: ldc 90.0
    //   880: fadd
    //   881: f2d
    //   882: invokestatic toRadians : (D)D
    //   885: dstore #41
    //   887: aload #7
    //   889: invokevirtual m_146909_ : ()F
    //   892: f2d
    //   893: invokestatic toRadians : (D)D
    //   896: dstore #31
    //   898: new net/minecraft/world/phys/Vec3
    //   901: dup
    //   902: aload #7
    //   904: invokevirtual m_20185_ : ()D
    //   907: dload #41
    //   909: invokestatic cos : (D)D
    //   912: dload #31
    //   914: invokestatic cos : (D)D
    //   917: dmul
    //   918: dload #23
    //   920: dmul
    //   921: dadd
    //   922: aload #7
    //   924: invokevirtual m_20186_ : ()D
    //   927: aload #7
    //   929: invokevirtual m_20206_ : ()F
    //   932: f2d
    //   933: ldc2_w 0.75
    //   936: dmul
    //   937: dadd
    //   938: dload #31
    //   940: invokestatic sin : (D)D
    //   943: ldc2_w -1.0
    //   946: dmul
    //   947: dload #23
    //   949: dmul
    //   950: dadd
    //   951: aload #7
    //   953: invokevirtual m_20189_ : ()D
    //   956: dload #41
    //   958: invokestatic sin : (D)D
    //   961: dload #31
    //   963: invokestatic cos : (D)D
    //   966: dmul
    //   967: dload #23
    //   969: dmul
    //   970: dadd
    //   971: invokespecial <init> : (DDD)V
    //   974: astore #51
    //   976: aload_0
    //   977: ldc net/minecraft/world/entity/Entity
    //   979: new net/minecraft/world/phys/AABB
    //   982: dup
    //   983: aload #51
    //   985: aload #51
    //   987: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   990: ldc2_w 6.0
    //   993: dload #19
    //   995: dmul
    //   996: ldc2_w 2.0
    //   999: ddiv
    //   1000: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1003: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1008: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1013: astore #52
    //   1015: aload #52
    //   1017: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1022: astore #53
    //   1024: aload #53
    //   1026: invokeinterface hasNext : ()Z
    //   1031: ifeq -> 1097
    //   1034: aload #53
    //   1036: invokeinterface next : ()Ljava/lang/Object;
    //   1041: checkcast net/minecraft/world/entity/Entity
    //   1044: astore #54
    //   1046: aload #7
    //   1048: aload #54
    //   1050: if_acmpeq -> 1094
    //   1053: aload #54
    //   1055: instanceof net/minecraft/world/entity/projectile/Projectile
    //   1058: ifeq -> 1077
    //   1061: aload #7
    //   1063: aload #54
    //   1065: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1068: ifeq -> 1024
    //   1071: iconst_1
    //   1072: istore #13
    //   1074: goto -> 1097
    //   1077: aload_0
    //   1078: aload #7
    //   1080: aload #54
    //   1082: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1085: ifeq -> 1094
    //   1088: iconst_1
    //   1089: istore #13
    //   1091: goto -> 1097
    //   1094: goto -> 1024
    //   1097: aload #7
    //   1099: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade217Entity
    //   1102: ifeq -> 1111
    //   1105: iconst_1
    //   1106: istore #13
    //   1108: goto -> 1131
    //   1111: aload #7
    //   1113: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1116: ldc 'cnt5'
    //   1118: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1121: ldc2_w 30.0
    //   1124: dcmpl
    //   1125: ifle -> 1131
    //   1128: iconst_0
    //   1129: istore #13
    //   1131: iload #13
    //   1133: ifne -> 1162
    //   1136: aload #7
    //   1138: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1141: ldc 'cnt5'
    //   1143: aload #7
    //   1145: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1148: ldc 'cnt5'
    //   1150: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1153: ldc2_w 100.0
    //   1156: invokestatic max : (DD)D
    //   1159: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1162: aload #9
    //   1164: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1167: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1170: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1173: if_acmpne -> 1180
    //   1176: dconst_0
    //   1177: goto -> 1195
    //   1180: aload #9
    //   1182: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1185: ldc_w 'Power'
    //   1188: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1191: dconst_0
    //   1192: invokestatic max : (DD)D
    //   1195: dstore #33
    //   1197: aload #7
    //   1199: instanceof net/minecraft/world/entity/player/Player
    //   1202: ifeq -> 1226
    //   1205: dload #37
    //   1207: ldc2_w 21.0
    //   1210: dcmpl
    //   1211: ifeq -> 1250
    //   1214: dload #35
    //   1216: ldc2_w 21.0
    //   1219: dcmpl
    //   1220: ifne -> 1258
    //   1223: goto -> 1250
    //   1226: aload #7
    //   1228: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiEntity
    //   1231: ifne -> 1250
    //   1234: aload #7
    //   1236: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiShibuyaEntity
    //   1239: ifne -> 1250
    //   1242: aload #7
    //   1244: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiShinjukuEntity
    //   1247: ifeq -> 1258
    //   1250: dload #33
    //   1252: ldc2_w 0.125
    //   1255: dsub
    //   1256: dstore #33
    //   1258: aload #7
    //   1260: instanceof net/minecraft/world/entity/LivingEntity
    //   1263: ifeq -> 1298
    //   1266: aload #7
    //   1268: checkcast net/minecraft/world/entity/LivingEntity
    //   1271: astore #51
    //   1273: aload #51
    //   1275: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1278: invokevirtual get : ()Ljava/lang/Object;
    //   1281: checkcast net/minecraft/world/effect/MobEffect
    //   1284: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1287: ifeq -> 1298
    //   1290: dload #33
    //   1292: ldc2_w 0.125
    //   1295: dsub
    //   1296: dstore #33
    //   1298: aload #7
    //   1300: instanceof net/minecraft/world/entity/LivingEntity
    //   1303: ifeq -> 1350
    //   1306: aload #7
    //   1308: checkcast net/minecraft/world/entity/LivingEntity
    //   1311: astore #51
    //   1313: aload #51
    //   1315: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1318: invokevirtual get : ()Ljava/lang/Object;
    //   1321: checkcast net/minecraft/world/effect/MobEffect
    //   1324: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1327: ifeq -> 1350
    //   1330: aload #51
    //   1332: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1335: invokevirtual get : ()Ljava/lang/Object;
    //   1338: checkcast net/minecraft/world/effect/MobEffect
    //   1341: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1344: invokevirtual m_19564_ : ()I
    //   1347: goto -> 1351
    //   1350: iconst_0
    //   1351: ifle -> 1362
    //   1354: dload #33
    //   1356: ldc2_w 0.25
    //   1359: dsub
    //   1360: dstore #33
    //   1362: aload #9
    //   1364: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1367: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1370: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1373: if_acmpeq -> 1384
    //   1376: dload #33
    //   1378: dconst_0
    //   1379: invokestatic max : (DD)D
    //   1382: dstore #33
    //   1384: iload #11
    //   1386: ifeq -> 1414
    //   1389: aload #7
    //   1391: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1394: ldc 'cnt5'
    //   1396: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1399: ldc2_w 2.0
    //   1402: drem
    //   1403: dconst_1
    //   1404: dcmpl
    //   1405: ifne -> 1462
    //   1408: iconst_1
    //   1409: istore #10
    //   1411: goto -> 1462
    //   1414: dload #33
    //   1416: dconst_0
    //   1417: dcmpl
    //   1418: iflt -> 1459
    //   1421: aload #7
    //   1423: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1426: ldc 'cnt5'
    //   1428: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1431: ldc2_w 2
    //   1434: dload #33
    //   1436: ldc2_w 0.25
    //   1439: ddiv
    //   1440: invokestatic round : (D)J
    //   1443: ladd
    //   1444: l2d
    //   1445: drem
    //   1446: dconst_1
    //   1447: dcmpl
    //   1448: ifne -> 1455
    //   1451: iconst_1
    //   1452: goto -> 1460
    //   1455: iconst_0
    //   1456: goto -> 1460
    //   1459: iconst_1
    //   1460: istore #10
    //   1462: iload #10
    //   1464: ifne -> 1484
    //   1467: aload #7
    //   1469: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1472: ldc 'cnt5'
    //   1474: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1477: ldc2_w 100.0
    //   1480: dcmpl
    //   1481: iflt -> 2670
    //   1484: aload #7
    //   1486: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1489: ldc 'cnt5'
    //   1491: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1494: ldc2_w 100.0
    //   1497: dcmpl
    //   1498: iflt -> 1532
    //   1501: aload #7
    //   1503: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1506: ldc_w 'cnt6'
    //   1509: aload #7
    //   1511: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1514: ldc_w 'cnt6'
    //   1517: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1520: ldc2_w 2.5
    //   1523: invokestatic max : (DD)D
    //   1526: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1529: goto -> 1561
    //   1532: aload #7
    //   1534: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1537: ldc_w 'cnt6'
    //   1540: ldc2_w -0.1
    //   1543: aload #7
    //   1545: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1548: ldc 'cnt5'
    //   1550: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1553: ldc2_w 0.01
    //   1556: dmul
    //   1557: dadd
    //   1558: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1561: iload #11
    //   1563: ifeq -> 2626
    //   1566: aload #14
    //   1568: instanceof net/minecraft/world/entity/LivingEntity
    //   1571: ifeq -> 1605
    //   1574: aload #14
    //   1576: invokevirtual m_20185_ : ()D
    //   1579: aload #14
    //   1581: invokevirtual m_20186_ : ()D
    //   1584: aload #14
    //   1586: invokevirtual m_20206_ : ()F
    //   1589: f2d
    //   1590: ldc2_w 0.5
    //   1593: dmul
    //   1594: dadd
    //   1595: aload #14
    //   1597: invokevirtual m_20189_ : ()D
    //   1600: aload #7
    //   1602: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1605: aload #7
    //   1607: instanceof net/minecraft/world/entity/LivingEntity
    //   1610: ifeq -> 1629
    //   1613: aload #7
    //   1615: checkcast net/minecraft/world/entity/LivingEntity
    //   1618: astore #51
    //   1620: aload #51
    //   1622: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1625: iconst_1
    //   1626: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1629: aload #7
    //   1631: instanceof net/minecraft/world/entity/LivingEntity
    //   1634: ifeq -> 1684
    //   1637: aload #7
    //   1639: checkcast net/minecraft/world/entity/LivingEntity
    //   1642: astore #51
    //   1644: aload #51
    //   1646: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1649: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1652: invokevirtual get : ()Ljava/lang/Object;
    //   1655: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1658: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1661: ifeq -> 1684
    //   1664: aload #51
    //   1666: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1669: invokevirtual get : ()Ljava/lang/Object;
    //   1672: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1675: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1678: ldc2_w 4.0
    //   1681: invokevirtual m_22100_ : (D)V
    //   1684: aload #7
    //   1686: instanceof net/minecraft/world/entity/LivingEntity
    //   1689: ifeq -> 1707
    //   1692: aload #7
    //   1694: checkcast net/minecraft/world/entity/LivingEntity
    //   1697: astore #51
    //   1699: aload #51
    //   1701: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1704: goto -> 1710
    //   1707: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1710: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1713: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1716: astore #9
    //   1718: aload #7
    //   1720: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1723: ldc 'cnt5'
    //   1725: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1728: ldc2_w 4.0
    //   1731: drem
    //   1732: dconst_1
    //   1733: dcmpl
    //   1734: ifeq -> 1754
    //   1737: aload #7
    //   1739: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1742: ldc 'cnt5'
    //   1744: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1747: ldc2_w 100.0
    //   1750: dcmpl
    //   1751: iflt -> 2004
    //   1754: aload #9
    //   1756: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1759: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1762: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1765: if_acmpne -> 1946
    //   1768: aload #7
    //   1770: instanceof net/minecraft/world/entity/LivingEntity
    //   1773: ifeq -> 1884
    //   1776: aload #7
    //   1778: checkcast net/minecraft/world/entity/LivingEntity
    //   1781: astore #51
    //   1783: aload #7
    //   1785: instanceof net/minecraft/world/entity/LivingEntity
    //   1788: ifeq -> 1806
    //   1791: aload #7
    //   1793: checkcast net/minecraft/world/entity/LivingEntity
    //   1796: astore #53
    //   1798: aload #53
    //   1800: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1803: goto -> 1809
    //   1806: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1809: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1812: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1815: astore #52
    //   1817: aload #52
    //   1819: aload #7
    //   1821: instanceof net/minecraft/world/entity/LivingEntity
    //   1824: ifeq -> 1842
    //   1827: aload #7
    //   1829: checkcast net/minecraft/world/entity/LivingEntity
    //   1832: astore #53
    //   1834: aload #53
    //   1836: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1839: goto -> 1845
    //   1842: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1845: invokevirtual m_41613_ : ()I
    //   1848: invokevirtual m_41764_ : (I)V
    //   1851: aload #51
    //   1853: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1856: aload #52
    //   1858: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   1861: aload #51
    //   1863: instanceof net/minecraft/world/entity/player/Player
    //   1866: ifeq -> 1884
    //   1869: aload #51
    //   1871: checkcast net/minecraft/world/entity/player/Player
    //   1874: astore #53
    //   1876: aload #53
    //   1878: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1881: invokevirtual m_6596_ : ()V
    //   1884: aload #7
    //   1886: instanceof net/minecraft/world/entity/LivingEntity
    //   1889: ifeq -> 1946
    //   1892: aload #7
    //   1894: checkcast net/minecraft/world/entity/LivingEntity
    //   1897: astore #51
    //   1899: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1902: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1905: astore #52
    //   1907: aload #52
    //   1909: iconst_1
    //   1910: invokevirtual m_41764_ : (I)V
    //   1913: aload #51
    //   1915: getstatic net/minecraft/world/InteractionHand.OFF_HAND : Lnet/minecraft/world/InteractionHand;
    //   1918: aload #52
    //   1920: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   1923: aload #51
    //   1925: instanceof net/minecraft/world/entity/player/Player
    //   1928: ifeq -> 1946
    //   1931: aload #51
    //   1933: checkcast net/minecraft/world/entity/player/Player
    //   1936: astore #53
    //   1938: aload #53
    //   1940: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1943: invokevirtual m_6596_ : ()V
    //   1946: aload #7
    //   1948: instanceof net/minecraft/world/entity/LivingEntity
    //   1951: ifeq -> 2001
    //   1954: aload #7
    //   1956: checkcast net/minecraft/world/entity/LivingEntity
    //   1959: astore #51
    //   1961: aload #51
    //   1963: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1966: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1969: invokevirtual get : ()Ljava/lang/Object;
    //   1972: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1975: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1978: ifeq -> 2001
    //   1981: aload #51
    //   1983: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1986: invokevirtual get : ()Ljava/lang/Object;
    //   1989: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1992: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1995: ldc2_w 2.0
    //   1998: invokevirtual m_22100_ : (D)V
    //   2001: goto -> 2224
    //   2004: aload #7
    //   2006: instanceof net/minecraft/world/entity/LivingEntity
    //   2009: ifeq -> 2027
    //   2012: aload #7
    //   2014: checkcast net/minecraft/world/entity/LivingEntity
    //   2017: astore #51
    //   2019: aload #51
    //   2021: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2024: goto -> 2030
    //   2027: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2030: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2033: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2036: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2039: if_acmpne -> 2169
    //   2042: aload #7
    //   2044: instanceof net/minecraft/world/entity/LivingEntity
    //   2047: ifeq -> 2107
    //   2050: aload #7
    //   2052: checkcast net/minecraft/world/entity/LivingEntity
    //   2055: astore #52
    //   2057: aload #9
    //   2059: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2062: astore #53
    //   2064: aload #53
    //   2066: aload #9
    //   2068: invokevirtual m_41613_ : ()I
    //   2071: invokevirtual m_41764_ : (I)V
    //   2074: aload #52
    //   2076: getstatic net/minecraft/world/InteractionHand.OFF_HAND : Lnet/minecraft/world/InteractionHand;
    //   2079: aload #53
    //   2081: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   2084: aload #52
    //   2086: instanceof net/minecraft/world/entity/player/Player
    //   2089: ifeq -> 2107
    //   2092: aload #52
    //   2094: checkcast net/minecraft/world/entity/player/Player
    //   2097: astore #54
    //   2099: aload #54
    //   2101: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   2104: invokevirtual m_6596_ : ()V
    //   2107: aload #7
    //   2109: instanceof net/minecraft/world/entity/LivingEntity
    //   2112: ifeq -> 2169
    //   2115: aload #7
    //   2117: checkcast net/minecraft/world/entity/LivingEntity
    //   2120: astore #52
    //   2122: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2125: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2128: astore #53
    //   2130: aload #53
    //   2132: iconst_1
    //   2133: invokevirtual m_41764_ : (I)V
    //   2136: aload #52
    //   2138: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   2141: aload #53
    //   2143: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   2146: aload #52
    //   2148: instanceof net/minecraft/world/entity/player/Player
    //   2151: ifeq -> 2169
    //   2154: aload #52
    //   2156: checkcast net/minecraft/world/entity/player/Player
    //   2159: astore #54
    //   2161: aload #54
    //   2163: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   2166: invokevirtual m_6596_ : ()V
    //   2169: aload #7
    //   2171: instanceof net/minecraft/world/entity/LivingEntity
    //   2174: ifeq -> 2224
    //   2177: aload #7
    //   2179: checkcast net/minecraft/world/entity/LivingEntity
    //   2182: astore #51
    //   2184: aload #51
    //   2186: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2189: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2192: invokevirtual get : ()Ljava/lang/Object;
    //   2195: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2198: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2201: ifeq -> 2224
    //   2204: aload #51
    //   2206: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2209: invokevirtual get : ()Ljava/lang/Object;
    //   2212: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2215: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2218: ldc2_w 3.0
    //   2221: invokevirtual m_22100_ : (D)V
    //   2224: aload_0
    //   2225: aload #7
    //   2227: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2230: aload #7
    //   2232: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2235: ldc 'Damage'
    //   2237: ldc2_w 9.0
    //   2240: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2243: aload #7
    //   2245: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2248: ldc 'attack'
    //   2250: iconst_1
    //   2251: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2254: aload #7
    //   2256: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   2259: aload #7
    //   2261: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2264: ldc_w 'cnt8'
    //   2267: aload #7
    //   2269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2272: ldc 'Damage'
    //   2274: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2277: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2280: aload #7
    //   2282: invokevirtual m_146908_ : ()F
    //   2285: ldc 90.0
    //   2287: fadd
    //   2288: f2d
    //   2289: invokestatic toRadians : (D)D
    //   2292: dstore #41
    //   2294: dconst_0
    //   2295: invokestatic toRadians : (D)D
    //   2298: dstore #31
    //   2300: fconst_1
    //   2301: aload #7
    //   2303: invokevirtual m_20205_ : ()F
    //   2306: fmul
    //   2307: f2d
    //   2308: dstore #17
    //   2310: aload #7
    //   2312: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2315: ldc_w 'x_pos'
    //   2318: aload #7
    //   2320: invokevirtual m_20185_ : ()D
    //   2323: dload #41
    //   2325: invokestatic cos : (D)D
    //   2328: dload #31
    //   2330: invokestatic cos : (D)D
    //   2333: dmul
    //   2334: dload #17
    //   2336: dmul
    //   2337: dadd
    //   2338: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2341: aload #7
    //   2343: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2346: ldc_w 'y_pos'
    //   2349: aload #7
    //   2351: invokevirtual m_20186_ : ()D
    //   2354: dload #31
    //   2356: invokestatic sin : (D)D
    //   2359: ldc2_w -1.0
    //   2362: dmul
    //   2363: dload #17
    //   2365: dmul
    //   2366: dadd
    //   2367: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2370: aload #7
    //   2372: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2375: ldc_w 'z_pos'
    //   2378: aload #7
    //   2380: invokevirtual m_20189_ : ()D
    //   2383: dload #41
    //   2385: invokestatic sin : (D)D
    //   2388: dload #31
    //   2390: invokestatic cos : (D)D
    //   2393: dmul
    //   2394: dload #17
    //   2396: dmul
    //   2397: dadd
    //   2398: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2401: aload #7
    //   2403: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2406: ldc 'cnt1'
    //   2408: dconst_1
    //   2409: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2412: aload #7
    //   2414: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2417: ldc_w 'cnt3'
    //   2420: ldc2_w 2.0
    //   2423: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2426: aload #7
    //   2428: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2431: ldc_w 'cnt4'
    //   2434: dconst_0
    //   2435: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2438: aload #7
    //   2440: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2443: ldc_w 'cnt6'
    //   2446: aload #7
    //   2448: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2451: ldc_w 'cnt6'
    //   2454: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2457: ldc2_w 2.0
    //   2460: dsub
    //   2461: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2464: aload_0
    //   2465: dload_1
    //   2466: dload_3
    //   2467: dload #5
    //   2469: aload #7
    //   2471: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2474: aload #7
    //   2476: instanceof net/minecraft/world/entity/LivingEntity
    //   2479: ifeq -> 2498
    //   2482: aload #7
    //   2484: checkcast net/minecraft/world/entity/LivingEntity
    //   2487: astore #51
    //   2489: aload #51
    //   2491: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   2494: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2497: pop
    //   2498: aload #7
    //   2500: instanceof net/minecraft/world/entity/LivingEntity
    //   2503: ifeq -> 2544
    //   2506: aload #7
    //   2508: checkcast net/minecraft/world/entity/LivingEntity
    //   2511: astore #51
    //   2513: aload #51
    //   2515: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2518: invokevirtual m_5776_ : ()Z
    //   2521: ifne -> 2544
    //   2524: aload #51
    //   2526: new net/minecraft/world/effect/MobEffectInstance
    //   2529: dup
    //   2530: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   2533: iconst_5
    //   2534: iconst_0
    //   2535: iconst_0
    //   2536: iconst_0
    //   2537: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2540: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2543: pop
    //   2544: aload #7
    //   2546: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2549: getfield f_82479_ : D
    //   2552: dconst_1
    //   2553: dmul
    //   2554: dstore #27
    //   2556: aload #7
    //   2558: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2561: invokevirtual m_7098_ : ()D
    //   2564: dstore #43
    //   2566: aload #7
    //   2568: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2571: getfield f_82481_ : D
    //   2574: dconst_1
    //   2575: dmul
    //   2576: dstore #45
    //   2578: aload #7
    //   2580: new net/minecraft/world/phys/Vec3
    //   2583: dup
    //   2584: dload #27
    //   2586: dload #43
    //   2588: dload #45
    //   2590: invokespecial <init> : (DDD)V
    //   2593: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2596: aload_0
    //   2597: aload #7
    //   2599: invokevirtual m_20185_ : ()D
    //   2602: aload #7
    //   2604: invokevirtual m_20186_ : ()D
    //   2607: aload #7
    //   2609: invokevirtual m_20189_ : ()D
    //   2612: aload #7
    //   2614: dload #27
    //   2616: dload #43
    //   2618: dload #45
    //   2620: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;DDD)V
    //   2623: goto -> 2670
    //   2626: aload #7
    //   2628: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2631: ldc 'cnt5'
    //   2633: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2636: ldc2_w 100.0
    //   2639: dcmpl
    //   2640: iflt -> 2658
    //   2643: aload_0
    //   2644: dload #21
    //   2646: dload #29
    //   2648: dload #39
    //   2650: aload #7
    //   2652: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2655: goto -> 2670
    //   2658: aload_0
    //   2659: dload #21
    //   2661: dload #29
    //   2663: dload #39
    //   2665: aload #7
    //   2667: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2670: aload #7
    //   2672: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2675: ldc 'cnt1'
    //   2677: dload #25
    //   2679: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2682: aload #7
    //   2684: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2687: ldc 'skill'
    //   2689: dload #15
    //   2691: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2694: goto -> 2725
    //   2697: aload #7
    //   2699: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2702: ldc 'cnt5'
    //   2704: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2707: ldc2_w 110.0
    //   2710: dcmpl
    //   2711: ifle -> 2725
    //   2714: aload #7
    //   2716: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2719: ldc 'skill'
    //   2721: dconst_0
    //   2722: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2725: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #31	-> 0
    //   #32	-> 5
    //   #33	-> 6
    //   #34	-> 11
    //   #35	-> 16
    //   #36	-> 19
    //   #37	-> 22
    //   #38	-> 25
    //   #39	-> 28
    //   #40	-> 31
    //   #41	-> 34
    //   #42	-> 37
    //   #43	-> 40
    //   #44	-> 43
    //   #45	-> 46
    //   #46	-> 49
    //   #47	-> 52
    //   #48	-> 55
    //   #49	-> 58
    //   #50	-> 61
    //   #51	-> 64
    //   #52	-> 67
    //   #53	-> 70
    //   #54	-> 73
    //   #55	-> 76
    //   #56	-> 79
    //   #57	-> 82
    //   #58	-> 85
    //   #59	-> 107
    //   #60	-> 129
    //   #61	-> 155
    //   #62	-> 162
    //   #63	-> 170
    //   #64	-> 194
    //   #65	-> 201
    //   #67	-> 208
    //   #68	-> 223
    //   #69	-> 249
    //   #71	-> 285
    //   #72	-> 302
    //   #73	-> 328
    //   #74	-> 348
    //   #75	-> 361
    //   #76	-> 366
    //   #77	-> 384
    //   #78	-> 392
    //   #82	-> 421
    //   #83	-> 447
    //   #84	-> 467
    //   #85	-> 478
    //   #86	-> 490
    //   #87	-> 502
    //   #88	-> 509
    //   #89	-> 527
    //   #90	-> 534
    //   #91	-> 565
    //   #92	-> 596
    //   #93	-> 604
    //   #94	-> 630
    //   #95	-> 656
    //   #98	-> 659
    //   #99	-> 685
    //   #100	-> 713
    //   #104	-> 716
    //   #105	-> 733
    //   #106	-> 750
    //   #107	-> 758
    //   #108	-> 773
    //   #109	-> 778
    //   #111	-> 784
    //   #112	-> 791
    //   #113	-> 798
    //   #114	-> 805
    //   #115	-> 821
    //   #116	-> 829
    //   #117	-> 837
    //   #118	-> 865
    //   #121	-> 868
    //   #122	-> 873
    //   #123	-> 887
    //   #125	-> 898
    //   #126	-> 953
    //   #127	-> 976
    //   #128	-> 1015
    //   #129	-> 1046
    //   #130	-> 1053
    //   #131	-> 1061
    //   #132	-> 1071
    //   #133	-> 1074
    //   #137	-> 1077
    //   #138	-> 1088
    //   #139	-> 1091
    //   #142	-> 1094
    //   #146	-> 1097
    //   #147	-> 1105
    //   #149	-> 1111
    //   #150	-> 1128
    //   #153	-> 1131
    //   #154	-> 1136
    //   #157	-> 1162
    //   #158	-> 1197
    //   #159	-> 1250
    //   #161	-> 1258
    //   #162	-> 1290
    //   #164	-> 1298
    //   #165	-> 1354
    //   #167	-> 1362
    //   #168	-> 1376
    //   #170	-> 1384
    //   #171	-> 1389
    //   #172	-> 1408
    //   #175	-> 1414
    //   #177	-> 1462
    //   #178	-> 1484
    //   #179	-> 1501
    //   #181	-> 1532
    //   #183	-> 1561
    //   #184	-> 1566
    //   #185	-> 1574
    //   #187	-> 1605
    //   #188	-> 1620
    //   #189	-> 1629
    //   #190	-> 1664
    //   #191	-> 1684
    //   #192	-> 1718
    //   #193	-> 1754
    //   #194	-> 1768
    //   #195	-> 1783
    //   #196	-> 1817
    //   #197	-> 1851
    //   #198	-> 1861
    //   #199	-> 1876
    //   #201	-> 1884
    //   #202	-> 1899
    //   #203	-> 1907
    //   #204	-> 1913
    //   #205	-> 1923
    //   #206	-> 1938
    //   #209	-> 1946
    //   #210	-> 1981
    //   #212	-> 2004
    //   #213	-> 2042
    //   #214	-> 2057
    //   #215	-> 2064
    //   #216	-> 2074
    //   #217	-> 2084
    //   #218	-> 2099
    //   #220	-> 2107
    //   #221	-> 2122
    //   #222	-> 2130
    //   #223	-> 2136
    //   #224	-> 2146
    //   #225	-> 2161
    //   #228	-> 2169
    //   #229	-> 2204
    //   #231	-> 2224
    //   #232	-> 2230
    //   #233	-> 2243
    //   #234	-> 2254
    //   #235	-> 2259
    //   #236	-> 2280
    //   #237	-> 2294
    //   #238	-> 2300
    //   #239	-> 2310
    //   #240	-> 2341
    //   #241	-> 2370
    //   #242	-> 2401
    //   #243	-> 2412
    //   #244	-> 2426
    //   #245	-> 2438
    //   #246	-> 2464
    //   #247	-> 2474
    //   #248	-> 2489
    //   #249	-> 2498
    //   #250	-> 2524
    //   #251	-> 2544
    //   #252	-> 2556
    //   #253	-> 2566
    //   #254	-> 2578
    //   #255	-> 2596
    //   #257	-> 2626
    //   #258	-> 2643
    //   #260	-> 2658
    //   #264	-> 2670
    //   #265	-> 2682
    //   #267	-> 2697
    //   #268	-> 2714
    //   #272	-> 2725
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   144	8	51	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   194	14	51	playerVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
    //   238	47	51	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   317	31	51	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   436	31	51	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   549	8	51	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   580	8	51	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1046	48	54	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   976	121	51	_center	Lnet/minecraft/world/phys/Vec3;
    //   1015	82	52	_entfound	Ljava/util/List;
    //   1273	25	51	_livEnt57	Lnet/minecraft/world/entity/LivingEntity;
    //   1313	37	51	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1620	9	51	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1644	40	51	_livingEntity75	Lnet/minecraft/world/entity/LivingEntity;
    //   1699	8	51	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1798	8	53	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1834	8	53	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1876	8	53	_player	Lnet/minecraft/world/entity/player/Player;
    //   1817	67	52	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   1783	101	51	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1938	8	53	_player	Lnet/minecraft/world/entity/player/Player;
    //   1907	39	52	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   1899	47	51	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1961	40	51	_livingEntity89	Lnet/minecraft/world/entity/LivingEntity;
    //   2019	8	51	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2099	8	54	_player	Lnet/minecraft/world/entity/player/Player;
    //   2064	43	53	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   2057	50	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2161	8	54	_player	Lnet/minecraft/world/entity/player/Player;
    //   2130	39	53	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   2122	47	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2184	40	51	_livingEntity97	Lnet/minecraft/world/entity/LivingEntity;
    //   2489	9	51	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2513	31	51	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	2726	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2726	1	x	D
    //   0	2726	3	y	D
    //   0	2726	5	z	D
    //   0	2726	7	entity	Lnet/minecraft/world/entity/Entity;
    //   11	2715	8	item_b	Lnet/minecraft/world/item/ItemStack;
    //   16	2710	9	item_a	Lnet/minecraft/world/item/ItemStack;
    //   19	2707	10	attack	Z
    //   22	2704	11	overhead_continue	Z
    //   25	2701	12	sword	Z
    //   28	2698	13	keep	Z
    //   31	2695	14	target_entity	Lnet/minecraft/world/entity/Entity;
    //   34	2692	15	old_skill	D
    //   37	2689	17	distance	D
    //   40	2686	19	range	D
    //   43	2683	21	x_pos	D
    //   46	2680	23	dis	D
    //   49	2677	25	old_cnt1	D
    //   52	2674	27	x_power	D
    //   55	2671	29	y_pos	D
    //   58	2668	31	pitch	D
    //   61	2665	33	num2	D
    //   64	2662	35	CT2	D
    //   67	2659	37	CT1	D
    //   70	2656	39	z_pos	D
    //   73	2653	41	yaw	D
    //   76	2650	43	y_power	D
    //   79	2647	45	z_power	D
    //   82	2644	47	weapon_size	D
    //   85	2641	49	attack_reach	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1015	82	52	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackContinueProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */