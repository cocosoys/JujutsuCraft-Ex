package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;

public class MasterSkillsProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #9
    //   9: iconst_0
    //   10: istore #10
    //   12: dconst_0
    //   13: dstore #11
    //   15: iconst_1
    //   16: istore #9
    //   18: aload #8
    //   20: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   23: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ITEM_MASTER_SIX_EYES : Lnet/minecraftforge/registries/RegistryObject;
    //   26: invokevirtual get : ()Ljava/lang/Object;
    //   29: if_acmpne -> 90
    //   32: aload #7
    //   34: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   37: aconst_null
    //   38: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   41: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   44: dup
    //   45: invokespecial <init> : ()V
    //   48: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   51: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   54: getfield FlagSixEyes : Z
    //   57: ifne -> 87
    //   60: iconst_1
    //   61: istore #13
    //   63: aload #7
    //   65: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   68: aconst_null
    //   69: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   72: iload #13
    //   74: aload #7
    //   76: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   81: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   84: goto -> 90
    //   87: iconst_0
    //   88: istore #9
    //   90: aload #8
    //   92: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   95: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ITEM_MASTER_REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   98: invokevirtual get : ()Ljava/lang/Object;
    //   101: if_acmpne -> 447
    //   104: aload #7
    //   106: instanceof net/minecraft/server/level/ServerPlayer
    //   109: ifeq -> 164
    //   112: aload #7
    //   114: checkcast net/minecraft/server/level/ServerPlayer
    //   117: astore #13
    //   119: aload #13
    //   121: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   124: instanceof net/minecraft/server/level/ServerLevel
    //   127: ifeq -> 164
    //   130: aload #13
    //   132: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   135: aload #13
    //   137: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   140: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   143: new net/minecraft/resources/ResourceLocation
    //   146: dup
    //   147: ldc 'jujutsucraft:reverse_cursed_technique_1'
    //   149: invokespecial <init> : (Ljava/lang/String;)V
    //   152: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   155: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   158: invokevirtual m_8193_ : ()Z
    //   161: ifne -> 274
    //   164: aload #7
    //   166: instanceof net/minecraft/server/level/ServerPlayer
    //   169: ifeq -> 271
    //   172: aload #7
    //   174: checkcast net/minecraft/server/level/ServerPlayer
    //   177: astore #15
    //   179: aload #15
    //   181: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   184: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   187: new net/minecraft/resources/ResourceLocation
    //   190: dup
    //   191: ldc 'jujutsucraft:reverse_cursed_technique_1'
    //   193: invokespecial <init> : (Ljava/lang/String;)V
    //   196: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   199: astore #16
    //   201: aload #15
    //   203: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   206: aload #16
    //   208: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   211: astore #17
    //   213: aload #17
    //   215: invokevirtual m_8193_ : ()Z
    //   218: ifne -> 271
    //   221: aload #17
    //   223: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   226: invokeinterface iterator : ()Ljava/util/Iterator;
    //   231: astore #18
    //   233: aload #18
    //   235: invokeinterface hasNext : ()Z
    //   240: ifeq -> 271
    //   243: aload #18
    //   245: invokeinterface next : ()Ljava/lang/Object;
    //   250: checkcast java/lang/String
    //   253: astore #19
    //   255: aload #15
    //   257: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   260: aload #16
    //   262: aload #19
    //   264: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   267: pop
    //   268: goto -> 233
    //   271: goto -> 447
    //   274: aload #7
    //   276: instanceof net/minecraft/server/level/ServerPlayer
    //   279: ifeq -> 334
    //   282: aload #7
    //   284: checkcast net/minecraft/server/level/ServerPlayer
    //   287: astore #14
    //   289: aload #14
    //   291: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   294: instanceof net/minecraft/server/level/ServerLevel
    //   297: ifeq -> 334
    //   300: aload #14
    //   302: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   305: aload #14
    //   307: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   310: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   313: new net/minecraft/resources/ResourceLocation
    //   316: dup
    //   317: ldc 'jujutsucraft:reverse_cursed_technique_2'
    //   319: invokespecial <init> : (Ljava/lang/String;)V
    //   322: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   325: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   328: invokevirtual m_8193_ : ()Z
    //   331: ifne -> 444
    //   334: aload #7
    //   336: instanceof net/minecraft/server/level/ServerPlayer
    //   339: ifeq -> 441
    //   342: aload #7
    //   344: checkcast net/minecraft/server/level/ServerPlayer
    //   347: astore #15
    //   349: aload #15
    //   351: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   354: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   357: new net/minecraft/resources/ResourceLocation
    //   360: dup
    //   361: ldc 'jujutsucraft:reverse_cursed_technique_2'
    //   363: invokespecial <init> : (Ljava/lang/String;)V
    //   366: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   369: astore #16
    //   371: aload #15
    //   373: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   376: aload #16
    //   378: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   381: astore #17
    //   383: aload #17
    //   385: invokevirtual m_8193_ : ()Z
    //   388: ifne -> 441
    //   391: aload #17
    //   393: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   396: invokeinterface iterator : ()Ljava/util/Iterator;
    //   401: astore #18
    //   403: aload #18
    //   405: invokeinterface hasNext : ()Z
    //   410: ifeq -> 441
    //   413: aload #18
    //   415: invokeinterface next : ()Ljava/lang/Object;
    //   420: checkcast java/lang/String
    //   423: astore #19
    //   425: aload #15
    //   427: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   430: aload #16
    //   432: aload #19
    //   434: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   437: pop
    //   438: goto -> 403
    //   441: goto -> 447
    //   444: iconst_0
    //   445: istore #9
    //   447: aload #8
    //   449: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   452: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ITEM_MASTER_DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   455: invokevirtual get : ()Ljava/lang/Object;
    //   458: if_acmpne -> 974
    //   461: aload #7
    //   463: instanceof net/minecraft/server/level/ServerPlayer
    //   466: ifeq -> 521
    //   469: aload #7
    //   471: checkcast net/minecraft/server/level/ServerPlayer
    //   474: astore #13
    //   476: aload #13
    //   478: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   481: instanceof net/minecraft/server/level/ServerLevel
    //   484: ifeq -> 521
    //   487: aload #13
    //   489: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   492: aload #13
    //   494: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   497: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   500: new net/minecraft/resources/ResourceLocation
    //   503: dup
    //   504: ldc 'jujutsucraft:mastery_domain_expansion'
    //   506: invokespecial <init> : (Ljava/lang/String;)V
    //   509: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   512: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   515: invokevirtual m_8193_ : ()Z
    //   518: ifne -> 631
    //   521: aload #7
    //   523: instanceof net/minecraft/server/level/ServerPlayer
    //   526: ifeq -> 628
    //   529: aload #7
    //   531: checkcast net/minecraft/server/level/ServerPlayer
    //   534: astore #16
    //   536: aload #16
    //   538: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   541: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   544: new net/minecraft/resources/ResourceLocation
    //   547: dup
    //   548: ldc 'jujutsucraft:mastery_domain_expansion'
    //   550: invokespecial <init> : (Ljava/lang/String;)V
    //   553: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   556: astore #17
    //   558: aload #16
    //   560: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   563: aload #17
    //   565: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   568: astore #18
    //   570: aload #18
    //   572: invokevirtual m_8193_ : ()Z
    //   575: ifne -> 628
    //   578: aload #18
    //   580: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   583: invokeinterface iterator : ()Ljava/util/Iterator;
    //   588: astore #19
    //   590: aload #19
    //   592: invokeinterface hasNext : ()Z
    //   597: ifeq -> 628
    //   600: aload #19
    //   602: invokeinterface next : ()Ljava/lang/Object;
    //   607: checkcast java/lang/String
    //   610: astore #20
    //   612: aload #16
    //   614: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   617: aload #17
    //   619: aload #20
    //   621: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   624: pop
    //   625: goto -> 590
    //   628: goto -> 974
    //   631: aload #7
    //   633: instanceof net/minecraft/server/level/ServerPlayer
    //   636: ifeq -> 691
    //   639: aload #7
    //   641: checkcast net/minecraft/server/level/ServerPlayer
    //   644: astore #14
    //   646: aload #14
    //   648: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   651: instanceof net/minecraft/server/level/ServerLevel
    //   654: ifeq -> 691
    //   657: aload #14
    //   659: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   662: aload #14
    //   664: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   667: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   670: new net/minecraft/resources/ResourceLocation
    //   673: dup
    //   674: ldc 'jujutsucraft:mastery_open_barrier_type_domain'
    //   676: invokespecial <init> : (Ljava/lang/String;)V
    //   679: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   682: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   685: invokevirtual m_8193_ : ()Z
    //   688: ifne -> 801
    //   691: aload #7
    //   693: instanceof net/minecraft/server/level/ServerPlayer
    //   696: ifeq -> 798
    //   699: aload #7
    //   701: checkcast net/minecraft/server/level/ServerPlayer
    //   704: astore #16
    //   706: aload #16
    //   708: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   711: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   714: new net/minecraft/resources/ResourceLocation
    //   717: dup
    //   718: ldc 'jujutsucraft:mastery_open_barrier_type_domain'
    //   720: invokespecial <init> : (Ljava/lang/String;)V
    //   723: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   726: astore #17
    //   728: aload #16
    //   730: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   733: aload #17
    //   735: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   738: astore #18
    //   740: aload #18
    //   742: invokevirtual m_8193_ : ()Z
    //   745: ifne -> 798
    //   748: aload #18
    //   750: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   753: invokeinterface iterator : ()Ljava/util/Iterator;
    //   758: astore #19
    //   760: aload #19
    //   762: invokeinterface hasNext : ()Z
    //   767: ifeq -> 798
    //   770: aload #19
    //   772: invokeinterface next : ()Ljava/lang/Object;
    //   777: checkcast java/lang/String
    //   780: astore #20
    //   782: aload #16
    //   784: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   787: aload #17
    //   789: aload #20
    //   791: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   794: pop
    //   795: goto -> 760
    //   798: goto -> 974
    //   801: aload #7
    //   803: instanceof net/minecraft/server/level/ServerPlayer
    //   806: ifeq -> 861
    //   809: aload #7
    //   811: checkcast net/minecraft/server/level/ServerPlayer
    //   814: astore #15
    //   816: aload #15
    //   818: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   821: instanceof net/minecraft/server/level/ServerLevel
    //   824: ifeq -> 861
    //   827: aload #15
    //   829: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   832: aload #15
    //   834: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   837: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   840: new net/minecraft/resources/ResourceLocation
    //   843: dup
    //   844: ldc 'jujutsucraft:anti_open_barrier_type_domain'
    //   846: invokespecial <init> : (Ljava/lang/String;)V
    //   849: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   852: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   855: invokevirtual m_8193_ : ()Z
    //   858: ifne -> 971
    //   861: aload #7
    //   863: instanceof net/minecraft/server/level/ServerPlayer
    //   866: ifeq -> 968
    //   869: aload #7
    //   871: checkcast net/minecraft/server/level/ServerPlayer
    //   874: astore #16
    //   876: aload #16
    //   878: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   881: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   884: new net/minecraft/resources/ResourceLocation
    //   887: dup
    //   888: ldc 'jujutsucraft:anti_open_barrier_type_domain'
    //   890: invokespecial <init> : (Ljava/lang/String;)V
    //   893: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   896: astore #17
    //   898: aload #16
    //   900: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   903: aload #17
    //   905: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   908: astore #18
    //   910: aload #18
    //   912: invokevirtual m_8193_ : ()Z
    //   915: ifne -> 968
    //   918: aload #18
    //   920: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   923: invokeinterface iterator : ()Ljava/util/Iterator;
    //   928: astore #19
    //   930: aload #19
    //   932: invokeinterface hasNext : ()Z
    //   937: ifeq -> 968
    //   940: aload #19
    //   942: invokeinterface next : ()Ljava/lang/Object;
    //   947: checkcast java/lang/String
    //   950: astore #20
    //   952: aload #16
    //   954: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   957: aload #17
    //   959: aload #20
    //   961: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   964: pop
    //   965: goto -> 930
    //   968: goto -> 974
    //   971: iconst_0
    //   972: istore #9
    //   974: aload #8
    //   976: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   979: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ITEM_MASTER_SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   982: invokevirtual get : ()Ljava/lang/Object;
    //   985: if_acmpne -> 1161
    //   988: aload #7
    //   990: instanceof net/minecraft/server/level/ServerPlayer
    //   993: ifeq -> 1048
    //   996: aload #7
    //   998: checkcast net/minecraft/server/level/ServerPlayer
    //   1001: astore #13
    //   1003: aload #13
    //   1005: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1008: instanceof net/minecraft/server/level/ServerLevel
    //   1011: ifeq -> 1048
    //   1014: aload #13
    //   1016: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1019: aload #13
    //   1021: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1024: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1027: new net/minecraft/resources/ResourceLocation
    //   1030: dup
    //   1031: ldc 'jujutsucraft:mastery_simple_domain'
    //   1033: invokespecial <init> : (Ljava/lang/String;)V
    //   1036: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1039: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1042: invokevirtual m_8193_ : ()Z
    //   1045: ifne -> 1158
    //   1048: aload #7
    //   1050: instanceof net/minecraft/server/level/ServerPlayer
    //   1053: ifeq -> 1155
    //   1056: aload #7
    //   1058: checkcast net/minecraft/server/level/ServerPlayer
    //   1061: astore #14
    //   1063: aload #14
    //   1065: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1068: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1071: new net/minecraft/resources/ResourceLocation
    //   1074: dup
    //   1075: ldc 'jujutsucraft:mastery_simple_domain'
    //   1077: invokespecial <init> : (Ljava/lang/String;)V
    //   1080: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1083: astore #15
    //   1085: aload #14
    //   1087: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1090: aload #15
    //   1092: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1095: astore #16
    //   1097: aload #16
    //   1099: invokevirtual m_8193_ : ()Z
    //   1102: ifne -> 1155
    //   1105: aload #16
    //   1107: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   1110: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1115: astore #17
    //   1117: aload #17
    //   1119: invokeinterface hasNext : ()Z
    //   1124: ifeq -> 1155
    //   1127: aload #17
    //   1129: invokeinterface next : ()Ljava/lang/Object;
    //   1134: checkcast java/lang/String
    //   1137: astore #18
    //   1139: aload #14
    //   1141: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1144: aload #15
    //   1146: aload #18
    //   1148: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   1151: pop
    //   1152: goto -> 1117
    //   1155: goto -> 1161
    //   1158: iconst_0
    //   1159: istore #9
    //   1161: aload #8
    //   1163: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1166: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ITEM_MASTER_FALLING_BLOSSOM_EMOTION : Lnet/minecraftforge/registries/RegistryObject;
    //   1169: invokevirtual get : ()Ljava/lang/Object;
    //   1172: if_acmpne -> 1348
    //   1175: aload #7
    //   1177: instanceof net/minecraft/server/level/ServerPlayer
    //   1180: ifeq -> 1235
    //   1183: aload #7
    //   1185: checkcast net/minecraft/server/level/ServerPlayer
    //   1188: astore #13
    //   1190: aload #13
    //   1192: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1195: instanceof net/minecraft/server/level/ServerLevel
    //   1198: ifeq -> 1235
    //   1201: aload #13
    //   1203: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1206: aload #13
    //   1208: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1211: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1214: new net/minecraft/resources/ResourceLocation
    //   1217: dup
    //   1218: ldc 'jujutsucraft:mastery_falling_blossom_emotion'
    //   1220: invokespecial <init> : (Ljava/lang/String;)V
    //   1223: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1226: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1229: invokevirtual m_8193_ : ()Z
    //   1232: ifne -> 1345
    //   1235: aload #7
    //   1237: instanceof net/minecraft/server/level/ServerPlayer
    //   1240: ifeq -> 1342
    //   1243: aload #7
    //   1245: checkcast net/minecraft/server/level/ServerPlayer
    //   1248: astore #14
    //   1250: aload #14
    //   1252: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1255: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1258: new net/minecraft/resources/ResourceLocation
    //   1261: dup
    //   1262: ldc 'jujutsucraft:mastery_falling_blossom_emotion'
    //   1264: invokespecial <init> : (Ljava/lang/String;)V
    //   1267: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1270: astore #15
    //   1272: aload #14
    //   1274: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1277: aload #15
    //   1279: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1282: astore #16
    //   1284: aload #16
    //   1286: invokevirtual m_8193_ : ()Z
    //   1289: ifne -> 1342
    //   1292: aload #16
    //   1294: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   1297: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1302: astore #17
    //   1304: aload #17
    //   1306: invokeinterface hasNext : ()Z
    //   1311: ifeq -> 1342
    //   1314: aload #17
    //   1316: invokeinterface next : ()Ljava/lang/Object;
    //   1321: checkcast java/lang/String
    //   1324: astore #18
    //   1326: aload #14
    //   1328: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1331: aload #15
    //   1333: aload #18
    //   1335: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   1338: pop
    //   1339: goto -> 1304
    //   1342: goto -> 1348
    //   1345: iconst_0
    //   1346: istore #9
    //   1348: aload #8
    //   1350: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1353: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ITEM_MASTER_DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   1356: invokevirtual get : ()Ljava/lang/Object;
    //   1359: if_acmpne -> 1535
    //   1362: aload #7
    //   1364: instanceof net/minecraft/server/level/ServerPlayer
    //   1367: ifeq -> 1422
    //   1370: aload #7
    //   1372: checkcast net/minecraft/server/level/ServerPlayer
    //   1375: astore #13
    //   1377: aload #13
    //   1379: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1382: instanceof net/minecraft/server/level/ServerLevel
    //   1385: ifeq -> 1422
    //   1388: aload #13
    //   1390: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1393: aload #13
    //   1395: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1398: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1401: new net/minecraft/resources/ResourceLocation
    //   1404: dup
    //   1405: ldc 'jujutsucraft:mastery_domain_amplification'
    //   1407: invokespecial <init> : (Ljava/lang/String;)V
    //   1410: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1413: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1416: invokevirtual m_8193_ : ()Z
    //   1419: ifne -> 1532
    //   1422: aload #7
    //   1424: instanceof net/minecraft/server/level/ServerPlayer
    //   1427: ifeq -> 1529
    //   1430: aload #7
    //   1432: checkcast net/minecraft/server/level/ServerPlayer
    //   1435: astore #14
    //   1437: aload #14
    //   1439: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1442: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1445: new net/minecraft/resources/ResourceLocation
    //   1448: dup
    //   1449: ldc 'jujutsucraft:mastery_domain_amplification'
    //   1451: invokespecial <init> : (Ljava/lang/String;)V
    //   1454: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1457: astore #15
    //   1459: aload #14
    //   1461: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1464: aload #15
    //   1466: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1469: astore #16
    //   1471: aload #16
    //   1473: invokevirtual m_8193_ : ()Z
    //   1476: ifne -> 1529
    //   1479: aload #16
    //   1481: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   1484: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1489: astore #17
    //   1491: aload #17
    //   1493: invokeinterface hasNext : ()Z
    //   1498: ifeq -> 1529
    //   1501: aload #17
    //   1503: invokeinterface next : ()Ljava/lang/Object;
    //   1508: checkcast java/lang/String
    //   1511: astore #18
    //   1513: aload #14
    //   1515: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1518: aload #15
    //   1520: aload #18
    //   1522: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   1525: pop
    //   1526: goto -> 1491
    //   1529: goto -> 1535
    //   1532: iconst_0
    //   1533: istore #9
    //   1535: aload #8
    //   1537: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1540: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ITEM_MASTER_PHYSICAL_GIFTED : Lnet/minecraftforge/registries/RegistryObject;
    //   1543: invokevirtual get : ()Ljava/lang/Object;
    //   1546: if_acmpne -> 2155
    //   1549: aload #7
    //   1551: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1554: aconst_null
    //   1555: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1558: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1561: dup
    //   1562: invokespecial <init> : ()V
    //   1565: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1568: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1571: getfield PlayerCurseTechnique : D
    //   1574: ldc2_w -1.0
    //   1577: dcmpl
    //   1578: ifne -> 2152
    //   1581: aload #7
    //   1583: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1586: aconst_null
    //   1587: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1590: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1593: dup
    //   1594: invokespecial <init> : ()V
    //   1597: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1600: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1603: getfield PlayerCursePowerFormer : D
    //   1606: dconst_0
    //   1607: dcmpl
    //   1608: ifle -> 2152
    //   1611: aload_0
    //   1612: instanceof net/minecraft/world/level/Level
    //   1615: ifeq -> 1710
    //   1618: aload_0
    //   1619: checkcast net/minecraft/world/level/Level
    //   1622: astore #13
    //   1624: aload #13
    //   1626: invokevirtual m_5776_ : ()Z
    //   1629: ifne -> 1674
    //   1632: aload #13
    //   1634: aconst_null
    //   1635: dload_1
    //   1636: dload_3
    //   1637: dload #5
    //   1639: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1642: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1645: new net/minecraft/resources/ResourceLocation
    //   1648: dup
    //   1649: ldc 'jujutsucraft:slow_motion_end'
    //   1651: invokespecial <init> : (Ljava/lang/String;)V
    //   1654: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1659: checkcast net/minecraft/sounds/SoundEvent
    //   1662: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1665: ldc 0.5
    //   1667: fconst_1
    //   1668: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1671: goto -> 1710
    //   1674: aload #13
    //   1676: dload_1
    //   1677: dload_3
    //   1678: dload #5
    //   1680: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1683: new net/minecraft/resources/ResourceLocation
    //   1686: dup
    //   1687: ldc 'jujutsucraft:slow_motion_end'
    //   1689: invokespecial <init> : (Ljava/lang/String;)V
    //   1692: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1697: checkcast net/minecraft/sounds/SoundEvent
    //   1700: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1703: ldc 0.5
    //   1705: fconst_1
    //   1706: iconst_0
    //   1707: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1710: aload_0
    //   1711: instanceof net/minecraft/world/level/Level
    //   1714: ifeq -> 1807
    //   1717: aload_0
    //   1718: checkcast net/minecraft/world/level/Level
    //   1721: astore #13
    //   1723: aload #13
    //   1725: invokevirtual m_5776_ : ()Z
    //   1728: ifne -> 1772
    //   1731: aload #13
    //   1733: aconst_null
    //   1734: dload_1
    //   1735: dload_3
    //   1736: dload #5
    //   1738: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1741: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1744: new net/minecraft/resources/ResourceLocation
    //   1747: dup
    //   1748: ldc 'ambient.cave'
    //   1750: invokespecial <init> : (Ljava/lang/String;)V
    //   1753: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1758: checkcast net/minecraft/sounds/SoundEvent
    //   1761: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1764: fconst_1
    //   1765: fconst_1
    //   1766: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1769: goto -> 1807
    //   1772: aload #13
    //   1774: dload_1
    //   1775: dload_3
    //   1776: dload #5
    //   1778: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1781: new net/minecraft/resources/ResourceLocation
    //   1784: dup
    //   1785: ldc 'ambient.cave'
    //   1787: invokespecial <init> : (Ljava/lang/String;)V
    //   1790: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1795: checkcast net/minecraft/sounds/SoundEvent
    //   1798: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1801: fconst_1
    //   1802: fconst_1
    //   1803: iconst_0
    //   1804: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1807: aload_0
    //   1808: instanceof net/minecraft/server/level/ServerLevel
    //   1811: ifeq -> 1845
    //   1814: aload_0
    //   1815: checkcast net/minecraft/server/level/ServerLevel
    //   1818: astore #13
    //   1820: aload #13
    //   1822: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1825: dload_1
    //   1826: dload_3
    //   1827: dload #5
    //   1829: bipush #100
    //   1831: ldc2_w 0.5
    //   1834: ldc2_w 0.5
    //   1837: ldc2_w 0.5
    //   1840: dconst_1
    //   1841: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1844: pop
    //   1845: dconst_0
    //   1846: dstore #13
    //   1848: aload #7
    //   1850: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1853: aconst_null
    //   1854: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1857: dload #13
    //   1859: aload #7
    //   1861: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1866: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1869: dconst_0
    //   1870: dstore #13
    //   1872: aload #7
    //   1874: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1877: aconst_null
    //   1878: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1881: dload #13
    //   1883: aload #7
    //   1885: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1890: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1893: aload #7
    //   1895: instanceof net/minecraft/server/level/ServerPlayer
    //   1898: ifeq -> 2001
    //   1901: aload #7
    //   1903: checkcast net/minecraft/server/level/ServerPlayer
    //   1906: astore #13
    //   1908: aload #13
    //   1910: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1913: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1916: new net/minecraft/resources/ResourceLocation
    //   1919: dup
    //   1920: ldc_w 'jujutsucraft:completely_physically_gifted'
    //   1923: invokespecial <init> : (Ljava/lang/String;)V
    //   1926: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1929: astore #14
    //   1931: aload #13
    //   1933: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1936: aload #14
    //   1938: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1941: astore #15
    //   1943: aload #15
    //   1945: invokevirtual m_8193_ : ()Z
    //   1948: ifne -> 2001
    //   1951: aload #15
    //   1953: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   1956: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1961: astore #16
    //   1963: aload #16
    //   1965: invokeinterface hasNext : ()Z
    //   1970: ifeq -> 2001
    //   1973: aload #16
    //   1975: invokeinterface next : ()Ljava/lang/Object;
    //   1980: checkcast java/lang/String
    //   1983: astore #17
    //   1985: aload #13
    //   1987: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1990: aload #14
    //   1992: aload #17
    //   1994: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   1997: pop
    //   1998: goto -> 1963
    //   2001: aload #7
    //   2003: instanceof net/minecraft/server/level/ServerPlayer
    //   2006: ifeq -> 2109
    //   2009: aload #7
    //   2011: checkcast net/minecraft/server/level/ServerPlayer
    //   2014: astore #13
    //   2016: aload #13
    //   2018: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2021: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2024: new net/minecraft/resources/ResourceLocation
    //   2027: dup
    //   2028: ldc_w 'jujutsucraft:observation_of_the_soul'
    //   2031: invokespecial <init> : (Ljava/lang/String;)V
    //   2034: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2037: astore #14
    //   2039: aload #13
    //   2041: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2044: aload #14
    //   2046: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2049: astore #15
    //   2051: aload #15
    //   2053: invokevirtual m_8193_ : ()Z
    //   2056: ifne -> 2109
    //   2059: aload #15
    //   2061: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   2064: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2069: astore #16
    //   2071: aload #16
    //   2073: invokeinterface hasNext : ()Z
    //   2078: ifeq -> 2109
    //   2081: aload #16
    //   2083: invokeinterface next : ()Ljava/lang/Object;
    //   2088: checkcast java/lang/String
    //   2091: astore #17
    //   2093: aload #13
    //   2095: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2098: aload #14
    //   2100: aload #17
    //   2102: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   2105: pop
    //   2106: goto -> 2071
    //   2109: aload #7
    //   2111: instanceof net/minecraft/world/entity/LivingEntity
    //   2114: ifeq -> 2139
    //   2117: aload #7
    //   2119: checkcast net/minecraft/world/entity/LivingEntity
    //   2122: astore #13
    //   2124: aload #13
    //   2126: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   2129: invokevirtual get : ()Ljava/lang/Object;
    //   2132: checkcast net/minecraft/world/effect/MobEffect
    //   2135: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2138: pop
    //   2139: aload_0
    //   2140: dload_1
    //   2141: dload_3
    //   2142: dload #5
    //   2144: aload #7
    //   2146: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2149: goto -> 2155
    //   2152: iconst_0
    //   2153: istore #9
    //   2155: ldc2_w -200.0
    //   2158: invokestatic random : ()D
    //   2161: ldc2_w 20.0
    //   2164: dmul
    //   2165: dsub
    //   2166: dstore #11
    //   2168: iload #9
    //   2170: ifeq -> 2239
    //   2173: aload_0
    //   2174: instanceof net/minecraft/server/level/ServerLevel
    //   2177: ifeq -> 2239
    //   2180: aload_0
    //   2181: checkcast net/minecraft/server/level/ServerLevel
    //   2184: astore #13
    //   2186: getstatic net/minecraft/world/entity/EntityType.f_20549_ : Lnet/minecraft/world/entity/EntityType;
    //   2189: aload #13
    //   2191: aload #7
    //   2193: invokevirtual m_20185_ : ()D
    //   2196: dload #11
    //   2198: aload #7
    //   2200: invokevirtual m_20189_ : ()D
    //   2203: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2206: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   2209: invokevirtual m_262496_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;)Lnet/minecraft/world/entity/Entity;
    //   2212: astore #14
    //   2214: aload #14
    //   2216: ifnull -> 2239
    //   2219: aload #14
    //   2221: aload_0
    //   2222: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   2227: invokeinterface m_188501_ : ()F
    //   2232: ldc_w 360.0
    //   2235: fmul
    //   2236: invokevirtual m_146922_ : (F)V
    //   2239: iconst_0
    //   2240: istore #9
    //   2242: new net/minecraft/world/phys/Vec3
    //   2245: dup
    //   2246: aload #7
    //   2248: invokevirtual m_20185_ : ()D
    //   2251: dload #11
    //   2253: aload #7
    //   2255: invokevirtual m_20189_ : ()D
    //   2258: invokespecial <init> : (DDD)V
    //   2261: astore #13
    //   2263: aload_0
    //   2264: ldc net/minecraft/world/entity/Entity
    //   2266: new net/minecraft/world/phys/AABB
    //   2269: dup
    //   2270: aload #13
    //   2272: aload #13
    //   2274: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   2277: ldc2_w 0.5
    //   2280: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   2283: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   2288: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   2293: astore #14
    //   2295: aload #14
    //   2297: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2302: astore #15
    //   2304: aload #15
    //   2306: invokeinterface hasNext : ()Z
    //   2311: ifeq -> 2474
    //   2314: aload #15
    //   2316: invokeinterface next : ()Ljava/lang/Object;
    //   2321: checkcast net/minecraft/world/entity/Entity
    //   2324: astore #16
    //   2326: aload #16
    //   2328: instanceof net/minecraft/world/entity/ambient/Bat
    //   2331: ifeq -> 2471
    //   2334: aload #16
    //   2336: invokevirtual m_6084_ : ()Z
    //   2339: ifeq -> 2471
    //   2342: iconst_1
    //   2343: istore #9
    //   2345: aload #16
    //   2347: astore #17
    //   2349: aload #17
    //   2351: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2354: invokevirtual m_5776_ : ()Z
    //   2357: ifne -> 2452
    //   2360: aload #17
    //   2362: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2365: ifnull -> 2452
    //   2368: aload #17
    //   2370: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2373: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2376: new net/minecraft/commands/CommandSourceStack
    //   2379: dup
    //   2380: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2383: aload #17
    //   2385: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2388: aload #17
    //   2390: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2393: aload #17
    //   2395: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2398: instanceof net/minecraft/server/level/ServerLevel
    //   2401: ifeq -> 2415
    //   2404: aload #17
    //   2406: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2409: checkcast net/minecraft/server/level/ServerLevel
    //   2412: goto -> 2416
    //   2415: aconst_null
    //   2416: iconst_4
    //   2417: aload #17
    //   2419: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2422: invokeinterface getString : ()Ljava/lang/String;
    //   2427: aload #17
    //   2429: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2432: aload #17
    //   2434: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2437: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2440: aload #17
    //   2442: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2445: ldc_w 'kill @s'
    //   2448: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2451: pop
    //   2452: aload #16
    //   2454: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2457: invokevirtual m_5776_ : ()Z
    //   2460: ifne -> 2474
    //   2463: aload #16
    //   2465: invokevirtual m_146870_ : ()V
    //   2468: goto -> 2474
    //   2471: goto -> 2304
    //   2474: aload #7
    //   2476: instanceof net/minecraft/world/entity/player/Player
    //   2479: ifeq -> 2503
    //   2482: aload #7
    //   2484: checkcast net/minecraft/world/entity/player/Player
    //   2487: astore #13
    //   2489: aload #13
    //   2491: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   2494: aload #8
    //   2496: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2499: iconst_5
    //   2500: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   2503: aload #7
    //   2505: astore #13
    //   2507: aload #13
    //   2509: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2512: invokevirtual m_5776_ : ()Z
    //   2515: ifne -> 2610
    //   2518: aload #13
    //   2520: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2523: ifnull -> 2610
    //   2526: aload #13
    //   2528: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2531: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2534: new net/minecraft/commands/CommandSourceStack
    //   2537: dup
    //   2538: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2541: aload #13
    //   2543: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2546: aload #13
    //   2548: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2551: aload #13
    //   2553: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2556: instanceof net/minecraft/server/level/ServerLevel
    //   2559: ifeq -> 2573
    //   2562: aload #13
    //   2564: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2567: checkcast net/minecraft/server/level/ServerLevel
    //   2570: goto -> 2574
    //   2573: aconst_null
    //   2574: iconst_4
    //   2575: aload #13
    //   2577: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2580: invokeinterface getString : ()Ljava/lang/String;
    //   2585: aload #13
    //   2587: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2590: aload #13
    //   2592: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2595: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2598: aload #13
    //   2600: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2603: ldc_w 'playsound ui.button.click master @s'
    //   2606: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2609: pop
    //   2610: iload #9
    //   2612: ifeq -> 2624
    //   2615: aload #8
    //   2617: iconst_1
    //   2618: invokevirtual m_41774_ : (I)V
    //   2621: goto -> 2668
    //   2624: aload #7
    //   2626: instanceof net/minecraft/world/entity/player/Player
    //   2629: ifeq -> 2668
    //   2632: aload #7
    //   2634: checkcast net/minecraft/world/entity/player/Player
    //   2637: astore #13
    //   2639: aload #13
    //   2641: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2644: invokevirtual m_5776_ : ()Z
    //   2647: ifne -> 2668
    //   2650: aload #13
    //   2652: ldc_w 'jujutsu.message.dont_use'
    //   2655: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2658: invokevirtual getString : ()Ljava/lang/String;
    //   2661: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2664: iconst_0
    //   2665: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   2668: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #36	-> 0
    //   #37	-> 5
    //   #38	-> 6
    //   #39	-> 9
    //   #40	-> 12
    //   #41	-> 15
    //   #42	-> 18
    //   #43	-> 32
    //   #45	-> 60
    //   #46	-> 63
    //   #50	-> 84
    //   #52	-> 87
    //   #55	-> 90
    //   #56	-> 104
    //   #57	-> 132
    //   #58	-> 164
    //   #59	-> 179
    //   #60	-> 201
    //   #61	-> 213
    //   #62	-> 221
    //   #63	-> 255
    //   #65	-> 271
    //   #66	-> 274
    //   #67	-> 302
    //   #68	-> 334
    //   #69	-> 349
    //   #70	-> 371
    //   #71	-> 383
    //   #72	-> 391
    //   #73	-> 425
    //   #75	-> 441
    //   #77	-> 444
    //   #80	-> 447
    //   #81	-> 461
    //   #82	-> 489
    //   #83	-> 521
    //   #84	-> 536
    //   #85	-> 558
    //   #86	-> 570
    //   #87	-> 578
    //   #88	-> 612
    //   #90	-> 628
    //   #91	-> 631
    //   #92	-> 659
    //   #93	-> 691
    //   #94	-> 706
    //   #95	-> 728
    //   #96	-> 740
    //   #97	-> 748
    //   #98	-> 782
    //   #100	-> 798
    //   #101	-> 801
    //   #102	-> 829
    //   #103	-> 861
    //   #104	-> 876
    //   #105	-> 898
    //   #106	-> 910
    //   #107	-> 918
    //   #108	-> 952
    //   #110	-> 968
    //   #112	-> 971
    //   #115	-> 974
    //   #116	-> 988
    //   #117	-> 1016
    //   #118	-> 1048
    //   #119	-> 1063
    //   #120	-> 1085
    //   #121	-> 1097
    //   #122	-> 1105
    //   #123	-> 1139
    //   #125	-> 1155
    //   #127	-> 1158
    //   #130	-> 1161
    //   #131	-> 1175
    //   #132	-> 1203
    //   #133	-> 1235
    //   #134	-> 1250
    //   #135	-> 1272
    //   #136	-> 1284
    //   #137	-> 1292
    //   #138	-> 1326
    //   #140	-> 1342
    //   #142	-> 1345
    //   #145	-> 1348
    //   #146	-> 1362
    //   #147	-> 1390
    //   #148	-> 1422
    //   #149	-> 1437
    //   #150	-> 1459
    //   #151	-> 1471
    //   #152	-> 1479
    //   #153	-> 1513
    //   #155	-> 1529
    //   #157	-> 1532
    //   #160	-> 1535
    //   #161	-> 1549
    //   #162	-> 1587
    //   #163	-> 1611
    //   #164	-> 1624
    //   #165	-> 1632
    //   #167	-> 1674
    //   #170	-> 1710
    //   #171	-> 1723
    //   #172	-> 1731
    //   #174	-> 1772
    //   #177	-> 1807
    //   #178	-> 1820
    //   #180	-> 1845
    //   #181	-> 1848
    //   #187	-> 1869
    //   #188	-> 1872
    //   #193	-> 1893
    //   #194	-> 1908
    //   #195	-> 1931
    //   #196	-> 1943
    //   #197	-> 1951
    //   #198	-> 1985
    //   #201	-> 2001
    //   #202	-> 2016
    //   #203	-> 2039
    //   #204	-> 2051
    //   #205	-> 2059
    //   #206	-> 2093
    //   #209	-> 2109
    //   #210	-> 2124
    //   #211	-> 2139
    //   #213	-> 2152
    //   #216	-> 2155
    //   #217	-> 2168
    //   #218	-> 2173
    //   #219	-> 2186
    //   #220	-> 2214
    //   #221	-> 2219
    //   #225	-> 2239
    //   #227	-> 2242
    //   #228	-> 2263
    //   #229	-> 2295
    //   #230	-> 2326
    //   #231	-> 2334
    //   #232	-> 2342
    //   #234	-> 2345
    //   #235	-> 2349
    //   #236	-> 2368
    //   #237	-> 2419
    //   #236	-> 2448
    //   #240	-> 2452
    //   #241	-> 2463
    //   #245	-> 2471
    //   #247	-> 2474
    //   #248	-> 2489
    //   #250	-> 2503
    //   #251	-> 2507
    //   #252	-> 2526
    //   #253	-> 2577
    //   #252	-> 2606
    //   #256	-> 2610
    //   #257	-> 2615
    //   #259	-> 2624
    //   #260	-> 2650
    //   #262	-> 2668
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   63	21	13	_setval	Z
    //   119	45	13	_plr4	Lnet/minecraft/server/level/ServerPlayer;
    //   255	13	19	criteria	Ljava/lang/String;
    //   201	70	16	_adv	Lnet/minecraft/advancements/Advancement;
    //   213	58	17	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   179	92	15	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   289	45	14	_plr6	Lnet/minecraft/server/level/ServerPlayer;
    //   425	13	19	criteria	Ljava/lang/String;
    //   371	70	16	_adv	Lnet/minecraft/advancements/Advancement;
    //   383	58	17	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   349	92	15	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   274	173	13	_plr4	Lnet/minecraft/server/level/ServerPlayer;
    //   444	3	14	_plr6	Lnet/minecraft/server/level/ServerPlayer;
    //   476	45	13	_plr10	Lnet/minecraft/server/level/ServerPlayer;
    //   612	13	20	criteria	Ljava/lang/String;
    //   558	70	17	_adv	Lnet/minecraft/advancements/Advancement;
    //   570	58	18	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   536	92	16	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   646	45	14	_plr12	Lnet/minecraft/server/level/ServerPlayer;
    //   782	13	20	criteria	Ljava/lang/String;
    //   728	70	17	_adv	Lnet/minecraft/advancements/Advancement;
    //   740	58	18	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   706	92	16	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   816	45	15	_plr14	Lnet/minecraft/server/level/ServerPlayer;
    //   952	13	20	criteria	Ljava/lang/String;
    //   898	70	17	_adv	Lnet/minecraft/advancements/Advancement;
    //   910	58	18	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   876	92	16	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   631	343	13	_plr10	Lnet/minecraft/server/level/ServerPlayer;
    //   801	173	14	_plr12	Lnet/minecraft/server/level/ServerPlayer;
    //   971	3	15	_plr14	Lnet/minecraft/server/level/ServerPlayer;
    //   1003	45	13	_plr18	Lnet/minecraft/server/level/ServerPlayer;
    //   1139	13	18	criteria	Ljava/lang/String;
    //   1085	70	15	_adv	Lnet/minecraft/advancements/Advancement;
    //   1097	58	16	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   1063	92	14	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   1158	3	13	_plr18	Lnet/minecraft/server/level/ServerPlayer;
    //   1190	45	13	_plr22	Lnet/minecraft/server/level/ServerPlayer;
    //   1326	13	18	criteria	Ljava/lang/String;
    //   1272	70	15	_adv	Lnet/minecraft/advancements/Advancement;
    //   1284	58	16	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   1250	92	14	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   1345	3	13	_plr22	Lnet/minecraft/server/level/ServerPlayer;
    //   1377	45	13	_plr26	Lnet/minecraft/server/level/ServerPlayer;
    //   1513	13	18	criteria	Ljava/lang/String;
    //   1459	70	15	_adv	Lnet/minecraft/advancements/Advancement;
    //   1471	58	16	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   1437	92	14	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   1532	3	13	_plr26	Lnet/minecraft/server/level/ServerPlayer;
    //   1624	86	13	_level	Lnet/minecraft/world/level/Level;
    //   1723	84	13	_level	Lnet/minecraft/world/level/Level;
    //   1820	25	13	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1848	21	13	_setval	D
    //   1872	21	13	_setval	D
    //   1985	13	17	criteria	Ljava/lang/String;
    //   1931	70	14	_adv	Lnet/minecraft/advancements/Advancement;
    //   1943	58	15	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   1908	93	13	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   2093	13	17	criteria	Ljava/lang/String;
    //   2039	70	14	_adv	Lnet/minecraft/advancements/Advancement;
    //   2051	58	15	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   2016	93	13	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   2124	15	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2214	25	14	entityToSpawn	Lnet/minecraft/world/entity/Entity;
    //   2186	53	13	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2349	103	17	_ent	Lnet/minecraft/world/entity/Entity;
    //   2326	145	16	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   2263	211	13	_center	Lnet/minecraft/world/phys/Vec3;
    //   2295	179	14	_entfound	Ljava/util/List;
    //   2489	14	13	_player	Lnet/minecraft/world/entity/player/Player;
    //   2507	103	13	_ent	Lnet/minecraft/world/entity/Entity;
    //   2639	29	13	_player	Lnet/minecraft/world/entity/player/Player;
    //   0	2669	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2669	1	x	D
    //   0	2669	3	y	D
    //   0	2669	5	z	D
    //   0	2669	7	entity	Lnet/minecraft/world/entity/Entity;
    //   0	2669	8	itemstack	Lnet/minecraft/world/item/ItemStack;
    //   9	2660	9	consume	Z
    //   12	2657	10	changeTechnique	Z
    //   15	2654	11	num1	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   2295	179	14	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\MasterSkillsProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */