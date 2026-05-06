package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;

public class Demotion1RightclickedProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #9
    //   9: dconst_0
    //   10: dstore #10
    //   12: dconst_0
    //   13: dstore #12
    //   15: iconst_1
    //   16: istore #9
    //   18: aload_0
    //   19: invokeinterface m_6106_ : ()Lnet/minecraft/world/level/storage/LevelData;
    //   24: invokeinterface m_5470_ : ()Lnet/minecraft/world/level/GameRules;
    //   29: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModGameRules.JUJUTSUUPGRADEDIFFICULTY : Lnet/minecraft/world/level/GameRules$Key;
    //   32: invokevirtual m_46215_ : (Lnet/minecraft/world/level/GameRules$Key;)I
    //   35: i2d
    //   36: dstore #12
    //   38: aload #7
    //   40: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   43: aconst_null
    //   44: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   47: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   50: dup
    //   51: invokespecial <init> : ()V
    //   54: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   57: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   60: getfield PlayerCursePowerChange : D
    //   63: ldc2_w -1.0
    //   66: dcmpl
    //   67: ifeq -> 120
    //   70: aload #7
    //   72: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   75: aconst_null
    //   76: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   79: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   82: dup
    //   83: invokespecial <init> : ()V
    //   86: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   89: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   92: getfield PlayerCursePowerChange : D
    //   95: dconst_1
    //   96: dadd
    //   97: dstore #14
    //   99: aload #7
    //   101: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   104: aconst_null
    //   105: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   108: dload #14
    //   110: aload #7
    //   112: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   117: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   120: aload #7
    //   122: instanceof net/minecraft/server/level/ServerPlayer
    //   125: ifeq -> 559
    //   128: aload #7
    //   130: checkcast net/minecraft/server/level/ServerPlayer
    //   133: astore #14
    //   135: aload #14
    //   137: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   140: instanceof net/minecraft/server/level/ServerLevel
    //   143: ifeq -> 559
    //   146: aload #14
    //   148: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   151: aload #14
    //   153: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   156: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   159: new net/minecraft/resources/ResourceLocation
    //   162: dup
    //   163: ldc 'jujutsucraft:sorcerer_grade_special'
    //   165: invokespecial <init> : (Ljava/lang/String;)V
    //   168: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   171: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   174: invokevirtual m_8193_ : ()Z
    //   177: ifeq -> 559
    //   180: aload #7
    //   182: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   185: aconst_null
    //   186: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   189: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   192: dup
    //   193: invokespecial <init> : ()V
    //   196: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   199: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   202: getfield PlayerFame : D
    //   205: ldc2_w 2750.0
    //   208: dload #12
    //   210: dmul
    //   211: invokestatic min : (DD)D
    //   214: dstore #21
    //   216: aload #7
    //   218: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   221: aconst_null
    //   222: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   225: dload #21
    //   227: aload #7
    //   229: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   234: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   237: aload #7
    //   239: astore #21
    //   241: aload #21
    //   243: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   246: invokevirtual m_5776_ : ()Z
    //   249: ifne -> 343
    //   252: aload #21
    //   254: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   257: ifnull -> 343
    //   260: aload #21
    //   262: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   265: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   268: new net/minecraft/commands/CommandSourceStack
    //   271: dup
    //   272: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   275: aload #21
    //   277: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   280: aload #21
    //   282: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   285: aload #21
    //   287: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   290: instanceof net/minecraft/server/level/ServerLevel
    //   293: ifeq -> 307
    //   296: aload #21
    //   298: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   301: checkcast net/minecraft/server/level/ServerLevel
    //   304: goto -> 308
    //   307: aconst_null
    //   308: iconst_4
    //   309: aload #21
    //   311: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   314: invokeinterface getString : ()Ljava/lang/String;
    //   319: aload #21
    //   321: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   324: aload #21
    //   326: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   329: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   332: aload #21
    //   334: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   337: ldc 'advancement revoke @s from jujutsucraft:fame_special'
    //   339: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   342: pop
    //   343: aload #7
    //   345: astore #21
    //   347: aload #21
    //   349: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   352: invokevirtual m_5776_ : ()Z
    //   355: ifne -> 449
    //   358: aload #21
    //   360: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   363: ifnull -> 449
    //   366: aload #21
    //   368: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   371: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   374: new net/minecraft/commands/CommandSourceStack
    //   377: dup
    //   378: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   381: aload #21
    //   383: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   386: aload #21
    //   388: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   391: aload #21
    //   393: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   396: instanceof net/minecraft/server/level/ServerLevel
    //   399: ifeq -> 413
    //   402: aload #21
    //   404: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   407: checkcast net/minecraft/server/level/ServerLevel
    //   410: goto -> 414
    //   413: aconst_null
    //   414: iconst_4
    //   415: aload #21
    //   417: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   420: invokeinterface getString : ()Ljava/lang/String;
    //   425: aload #21
    //   427: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   430: aload #21
    //   432: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   435: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   438: aload #21
    //   440: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   443: ldc 'advancement revoke @s from jujutsucraft:sorcerer_grade_1'
    //   445: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   448: pop
    //   449: aload #7
    //   451: instanceof net/minecraft/server/level/ServerPlayer
    //   454: ifeq -> 556
    //   457: aload #7
    //   459: checkcast net/minecraft/server/level/ServerPlayer
    //   462: astore #21
    //   464: aload #21
    //   466: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   469: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   472: new net/minecraft/resources/ResourceLocation
    //   475: dup
    //   476: ldc 'jujutsucraft:sorcerer_grade_1'
    //   478: invokespecial <init> : (Ljava/lang/String;)V
    //   481: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   484: astore #22
    //   486: aload #21
    //   488: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   491: aload #22
    //   493: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   496: astore #23
    //   498: aload #23
    //   500: invokevirtual m_8193_ : ()Z
    //   503: ifne -> 556
    //   506: aload #23
    //   508: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   511: invokeinterface iterator : ()Ljava/util/Iterator;
    //   516: astore #24
    //   518: aload #24
    //   520: invokeinterface hasNext : ()Z
    //   525: ifeq -> 556
    //   528: aload #24
    //   530: invokeinterface next : ()Ljava/lang/Object;
    //   535: checkcast java/lang/String
    //   538: astore #25
    //   540: aload #21
    //   542: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   545: aload #22
    //   547: aload #25
    //   549: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   552: pop
    //   553: goto -> 518
    //   556: goto -> 3214
    //   559: aload #7
    //   561: instanceof net/minecraft/server/level/ServerPlayer
    //   564: ifeq -> 1001
    //   567: aload #7
    //   569: checkcast net/minecraft/server/level/ServerPlayer
    //   572: astore #15
    //   574: aload #15
    //   576: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   579: instanceof net/minecraft/server/level/ServerLevel
    //   582: ifeq -> 1001
    //   585: aload #15
    //   587: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   590: aload #15
    //   592: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   595: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   598: new net/minecraft/resources/ResourceLocation
    //   601: dup
    //   602: ldc 'jujutsucraft:sorcerer_grade_1'
    //   604: invokespecial <init> : (Ljava/lang/String;)V
    //   607: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   610: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   613: invokevirtual m_8193_ : ()Z
    //   616: ifeq -> 1001
    //   619: aload #7
    //   621: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   624: aconst_null
    //   625: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   628: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   631: dup
    //   632: invokespecial <init> : ()V
    //   635: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   638: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   641: getfield PlayerFame : D
    //   644: ldc2_w 1750.0
    //   647: dload #12
    //   649: dmul
    //   650: invokestatic min : (DD)D
    //   653: dstore #21
    //   655: aload #7
    //   657: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   660: aconst_null
    //   661: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   664: dload #21
    //   666: aload #7
    //   668: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   673: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   676: aload #7
    //   678: astore #21
    //   680: aload #21
    //   682: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   685: invokevirtual m_5776_ : ()Z
    //   688: ifne -> 783
    //   691: aload #21
    //   693: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   696: ifnull -> 783
    //   699: aload #21
    //   701: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   704: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   707: new net/minecraft/commands/CommandSourceStack
    //   710: dup
    //   711: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   714: aload #21
    //   716: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   719: aload #21
    //   721: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   724: aload #21
    //   726: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   729: instanceof net/minecraft/server/level/ServerLevel
    //   732: ifeq -> 746
    //   735: aload #21
    //   737: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   740: checkcast net/minecraft/server/level/ServerLevel
    //   743: goto -> 747
    //   746: aconst_null
    //   747: iconst_4
    //   748: aload #21
    //   750: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   753: invokeinterface getString : ()Ljava/lang/String;
    //   758: aload #21
    //   760: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   763: aload #21
    //   765: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   768: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   771: aload #21
    //   773: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   776: ldc_w 'advancement revoke @s from jujutsucraft:fame_1'
    //   779: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   782: pop
    //   783: aload #7
    //   785: astore #21
    //   787: aload #21
    //   789: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   792: invokevirtual m_5776_ : ()Z
    //   795: ifne -> 890
    //   798: aload #21
    //   800: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   803: ifnull -> 890
    //   806: aload #21
    //   808: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   811: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   814: new net/minecraft/commands/CommandSourceStack
    //   817: dup
    //   818: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   821: aload #21
    //   823: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   826: aload #21
    //   828: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   831: aload #21
    //   833: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   836: instanceof net/minecraft/server/level/ServerLevel
    //   839: ifeq -> 853
    //   842: aload #21
    //   844: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   847: checkcast net/minecraft/server/level/ServerLevel
    //   850: goto -> 854
    //   853: aconst_null
    //   854: iconst_4
    //   855: aload #21
    //   857: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   860: invokeinterface getString : ()Ljava/lang/String;
    //   865: aload #21
    //   867: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   870: aload #21
    //   872: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   875: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   878: aload #21
    //   880: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   883: ldc_w 'advancement revoke @s from jujutsucraft:sorcerer_grade_1_semi'
    //   886: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   889: pop
    //   890: aload #7
    //   892: instanceof net/minecraft/server/level/ServerPlayer
    //   895: ifeq -> 998
    //   898: aload #7
    //   900: checkcast net/minecraft/server/level/ServerPlayer
    //   903: astore #21
    //   905: aload #21
    //   907: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   910: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   913: new net/minecraft/resources/ResourceLocation
    //   916: dup
    //   917: ldc_w 'jujutsucraft:sorcerer_grade_1_semi'
    //   920: invokespecial <init> : (Ljava/lang/String;)V
    //   923: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   926: astore #22
    //   928: aload #21
    //   930: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   933: aload #22
    //   935: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   938: astore #23
    //   940: aload #23
    //   942: invokevirtual m_8193_ : ()Z
    //   945: ifne -> 998
    //   948: aload #23
    //   950: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   953: invokeinterface iterator : ()Ljava/util/Iterator;
    //   958: astore #24
    //   960: aload #24
    //   962: invokeinterface hasNext : ()Z
    //   967: ifeq -> 998
    //   970: aload #24
    //   972: invokeinterface next : ()Ljava/lang/Object;
    //   977: checkcast java/lang/String
    //   980: astore #25
    //   982: aload #21
    //   984: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   987: aload #22
    //   989: aload #25
    //   991: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   994: pop
    //   995: goto -> 960
    //   998: goto -> 3214
    //   1001: aload #7
    //   1003: instanceof net/minecraft/server/level/ServerPlayer
    //   1006: ifeq -> 1444
    //   1009: aload #7
    //   1011: checkcast net/minecraft/server/level/ServerPlayer
    //   1014: astore #16
    //   1016: aload #16
    //   1018: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1021: instanceof net/minecraft/server/level/ServerLevel
    //   1024: ifeq -> 1444
    //   1027: aload #16
    //   1029: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1032: aload #16
    //   1034: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1037: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1040: new net/minecraft/resources/ResourceLocation
    //   1043: dup
    //   1044: ldc_w 'jujutsucraft:sorcerer_grade_1_semi'
    //   1047: invokespecial <init> : (Ljava/lang/String;)V
    //   1050: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1053: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1056: invokevirtual m_8193_ : ()Z
    //   1059: ifeq -> 1444
    //   1062: aload #7
    //   1064: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1067: aconst_null
    //   1068: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1071: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1074: dup
    //   1075: invokespecial <init> : ()V
    //   1078: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1081: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1084: getfield PlayerFame : D
    //   1087: ldc2_w 1000.0
    //   1090: dload #12
    //   1092: dmul
    //   1093: invokestatic min : (DD)D
    //   1096: dstore #21
    //   1098: aload #7
    //   1100: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1103: aconst_null
    //   1104: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1107: dload #21
    //   1109: aload #7
    //   1111: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1116: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1119: aload #7
    //   1121: astore #21
    //   1123: aload #21
    //   1125: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1128: invokevirtual m_5776_ : ()Z
    //   1131: ifne -> 1226
    //   1134: aload #21
    //   1136: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1139: ifnull -> 1226
    //   1142: aload #21
    //   1144: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1147: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1150: new net/minecraft/commands/CommandSourceStack
    //   1153: dup
    //   1154: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1157: aload #21
    //   1159: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1162: aload #21
    //   1164: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1167: aload #21
    //   1169: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1172: instanceof net/minecraft/server/level/ServerLevel
    //   1175: ifeq -> 1189
    //   1178: aload #21
    //   1180: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1183: checkcast net/minecraft/server/level/ServerLevel
    //   1186: goto -> 1190
    //   1189: aconst_null
    //   1190: iconst_4
    //   1191: aload #21
    //   1193: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1196: invokeinterface getString : ()Ljava/lang/String;
    //   1201: aload #21
    //   1203: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1206: aload #21
    //   1208: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1211: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1214: aload #21
    //   1216: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1219: ldc_w 'advancement revoke @s from jujutsucraft:fame_1'
    //   1222: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1225: pop
    //   1226: aload #7
    //   1228: astore #21
    //   1230: aload #21
    //   1232: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1235: invokevirtual m_5776_ : ()Z
    //   1238: ifne -> 1333
    //   1241: aload #21
    //   1243: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1246: ifnull -> 1333
    //   1249: aload #21
    //   1251: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1254: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1257: new net/minecraft/commands/CommandSourceStack
    //   1260: dup
    //   1261: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1264: aload #21
    //   1266: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1269: aload #21
    //   1271: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1274: aload #21
    //   1276: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1279: instanceof net/minecraft/server/level/ServerLevel
    //   1282: ifeq -> 1296
    //   1285: aload #21
    //   1287: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1290: checkcast net/minecraft/server/level/ServerLevel
    //   1293: goto -> 1297
    //   1296: aconst_null
    //   1297: iconst_4
    //   1298: aload #21
    //   1300: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1303: invokeinterface getString : ()Ljava/lang/String;
    //   1308: aload #21
    //   1310: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1313: aload #21
    //   1315: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1318: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1321: aload #21
    //   1323: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1326: ldc_w 'advancement revoke @s from jujutsucraft:sorcerer_grade_2'
    //   1329: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1332: pop
    //   1333: aload #7
    //   1335: instanceof net/minecraft/server/level/ServerPlayer
    //   1338: ifeq -> 1441
    //   1341: aload #7
    //   1343: checkcast net/minecraft/server/level/ServerPlayer
    //   1346: astore #21
    //   1348: aload #21
    //   1350: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1353: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1356: new net/minecraft/resources/ResourceLocation
    //   1359: dup
    //   1360: ldc_w 'jujutsucraft:sorcerer_grade_2'
    //   1363: invokespecial <init> : (Ljava/lang/String;)V
    //   1366: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1369: astore #22
    //   1371: aload #21
    //   1373: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1376: aload #22
    //   1378: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1381: astore #23
    //   1383: aload #23
    //   1385: invokevirtual m_8193_ : ()Z
    //   1388: ifne -> 1441
    //   1391: aload #23
    //   1393: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   1396: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1401: astore #24
    //   1403: aload #24
    //   1405: invokeinterface hasNext : ()Z
    //   1410: ifeq -> 1441
    //   1413: aload #24
    //   1415: invokeinterface next : ()Ljava/lang/Object;
    //   1420: checkcast java/lang/String
    //   1423: astore #25
    //   1425: aload #21
    //   1427: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1430: aload #22
    //   1432: aload #25
    //   1434: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   1437: pop
    //   1438: goto -> 1403
    //   1441: goto -> 3214
    //   1444: aload #7
    //   1446: instanceof net/minecraft/server/level/ServerPlayer
    //   1449: ifeq -> 1887
    //   1452: aload #7
    //   1454: checkcast net/minecraft/server/level/ServerPlayer
    //   1457: astore #17
    //   1459: aload #17
    //   1461: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1464: instanceof net/minecraft/server/level/ServerLevel
    //   1467: ifeq -> 1887
    //   1470: aload #17
    //   1472: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1475: aload #17
    //   1477: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1480: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1483: new net/minecraft/resources/ResourceLocation
    //   1486: dup
    //   1487: ldc_w 'jujutsucraft:sorcerer_grade_2'
    //   1490: invokespecial <init> : (Ljava/lang/String;)V
    //   1493: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1496: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1499: invokevirtual m_8193_ : ()Z
    //   1502: ifeq -> 1887
    //   1505: aload #7
    //   1507: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1510: aconst_null
    //   1511: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1514: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1517: dup
    //   1518: invokespecial <init> : ()V
    //   1521: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1524: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1527: getfield PlayerFame : D
    //   1530: ldc2_w 500.0
    //   1533: dload #12
    //   1535: dmul
    //   1536: invokestatic min : (DD)D
    //   1539: dstore #21
    //   1541: aload #7
    //   1543: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1546: aconst_null
    //   1547: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1550: dload #21
    //   1552: aload #7
    //   1554: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1559: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1562: aload #7
    //   1564: astore #21
    //   1566: aload #21
    //   1568: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1571: invokevirtual m_5776_ : ()Z
    //   1574: ifne -> 1669
    //   1577: aload #21
    //   1579: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1582: ifnull -> 1669
    //   1585: aload #21
    //   1587: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1590: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1593: new net/minecraft/commands/CommandSourceStack
    //   1596: dup
    //   1597: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1600: aload #21
    //   1602: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1605: aload #21
    //   1607: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1610: aload #21
    //   1612: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1615: instanceof net/minecraft/server/level/ServerLevel
    //   1618: ifeq -> 1632
    //   1621: aload #21
    //   1623: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1626: checkcast net/minecraft/server/level/ServerLevel
    //   1629: goto -> 1633
    //   1632: aconst_null
    //   1633: iconst_4
    //   1634: aload #21
    //   1636: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1639: invokeinterface getString : ()Ljava/lang/String;
    //   1644: aload #21
    //   1646: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1649: aload #21
    //   1651: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1654: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1657: aload #21
    //   1659: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1662: ldc_w 'advancement revoke @s from jujutsucraft:fame_2'
    //   1665: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1668: pop
    //   1669: aload #7
    //   1671: astore #21
    //   1673: aload #21
    //   1675: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1678: invokevirtual m_5776_ : ()Z
    //   1681: ifne -> 1776
    //   1684: aload #21
    //   1686: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1689: ifnull -> 1776
    //   1692: aload #21
    //   1694: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1697: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1700: new net/minecraft/commands/CommandSourceStack
    //   1703: dup
    //   1704: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1707: aload #21
    //   1709: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1712: aload #21
    //   1714: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1717: aload #21
    //   1719: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1722: instanceof net/minecraft/server/level/ServerLevel
    //   1725: ifeq -> 1739
    //   1728: aload #21
    //   1730: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1733: checkcast net/minecraft/server/level/ServerLevel
    //   1736: goto -> 1740
    //   1739: aconst_null
    //   1740: iconst_4
    //   1741: aload #21
    //   1743: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1746: invokeinterface getString : ()Ljava/lang/String;
    //   1751: aload #21
    //   1753: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1756: aload #21
    //   1758: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1761: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1764: aload #21
    //   1766: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1769: ldc_w 'advancement revoke @s from jujutsucraft:sorcerer_grade_2_semi'
    //   1772: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1775: pop
    //   1776: aload #7
    //   1778: instanceof net/minecraft/server/level/ServerPlayer
    //   1781: ifeq -> 1884
    //   1784: aload #7
    //   1786: checkcast net/minecraft/server/level/ServerPlayer
    //   1789: astore #21
    //   1791: aload #21
    //   1793: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1796: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1799: new net/minecraft/resources/ResourceLocation
    //   1802: dup
    //   1803: ldc_w 'jujutsucraft:sorcerer_grade_2_semi'
    //   1806: invokespecial <init> : (Ljava/lang/String;)V
    //   1809: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1812: astore #22
    //   1814: aload #21
    //   1816: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1819: aload #22
    //   1821: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1824: astore #23
    //   1826: aload #23
    //   1828: invokevirtual m_8193_ : ()Z
    //   1831: ifne -> 1884
    //   1834: aload #23
    //   1836: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   1839: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1844: astore #24
    //   1846: aload #24
    //   1848: invokeinterface hasNext : ()Z
    //   1853: ifeq -> 1884
    //   1856: aload #24
    //   1858: invokeinterface next : ()Ljava/lang/Object;
    //   1863: checkcast java/lang/String
    //   1866: astore #25
    //   1868: aload #21
    //   1870: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1873: aload #22
    //   1875: aload #25
    //   1877: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   1880: pop
    //   1881: goto -> 1846
    //   1884: goto -> 3214
    //   1887: aload #7
    //   1889: instanceof net/minecraft/server/level/ServerPlayer
    //   1892: ifeq -> 2330
    //   1895: aload #7
    //   1897: checkcast net/minecraft/server/level/ServerPlayer
    //   1900: astore #18
    //   1902: aload #18
    //   1904: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1907: instanceof net/minecraft/server/level/ServerLevel
    //   1910: ifeq -> 2330
    //   1913: aload #18
    //   1915: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1918: aload #18
    //   1920: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1923: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1926: new net/minecraft/resources/ResourceLocation
    //   1929: dup
    //   1930: ldc_w 'jujutsucraft:sorcerer_grade_2_semi'
    //   1933: invokespecial <init> : (Ljava/lang/String;)V
    //   1936: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1939: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1942: invokevirtual m_8193_ : ()Z
    //   1945: ifeq -> 2330
    //   1948: aload #7
    //   1950: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1953: aconst_null
    //   1954: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1957: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1960: dup
    //   1961: invokespecial <init> : ()V
    //   1964: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1967: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1970: getfield PlayerFame : D
    //   1973: ldc2_w 200.0
    //   1976: dload #12
    //   1978: dmul
    //   1979: invokestatic min : (DD)D
    //   1982: dstore #21
    //   1984: aload #7
    //   1986: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1989: aconst_null
    //   1990: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1993: dload #21
    //   1995: aload #7
    //   1997: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   2002: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   2005: aload #7
    //   2007: astore #21
    //   2009: aload #21
    //   2011: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2014: invokevirtual m_5776_ : ()Z
    //   2017: ifne -> 2112
    //   2020: aload #21
    //   2022: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2025: ifnull -> 2112
    //   2028: aload #21
    //   2030: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2033: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2036: new net/minecraft/commands/CommandSourceStack
    //   2039: dup
    //   2040: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2043: aload #21
    //   2045: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2048: aload #21
    //   2050: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2053: aload #21
    //   2055: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2058: instanceof net/minecraft/server/level/ServerLevel
    //   2061: ifeq -> 2075
    //   2064: aload #21
    //   2066: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2069: checkcast net/minecraft/server/level/ServerLevel
    //   2072: goto -> 2076
    //   2075: aconst_null
    //   2076: iconst_4
    //   2077: aload #21
    //   2079: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2082: invokeinterface getString : ()Ljava/lang/String;
    //   2087: aload #21
    //   2089: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2092: aload #21
    //   2094: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2097: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2100: aload #21
    //   2102: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2105: ldc_w 'advancement revoke @s from jujutsucraft:fame_2'
    //   2108: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2111: pop
    //   2112: aload #7
    //   2114: astore #21
    //   2116: aload #21
    //   2118: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2121: invokevirtual m_5776_ : ()Z
    //   2124: ifne -> 2219
    //   2127: aload #21
    //   2129: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2132: ifnull -> 2219
    //   2135: aload #21
    //   2137: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2140: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2143: new net/minecraft/commands/CommandSourceStack
    //   2146: dup
    //   2147: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2150: aload #21
    //   2152: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2155: aload #21
    //   2157: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2160: aload #21
    //   2162: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2165: instanceof net/minecraft/server/level/ServerLevel
    //   2168: ifeq -> 2182
    //   2171: aload #21
    //   2173: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2176: checkcast net/minecraft/server/level/ServerLevel
    //   2179: goto -> 2183
    //   2182: aconst_null
    //   2183: iconst_4
    //   2184: aload #21
    //   2186: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2189: invokeinterface getString : ()Ljava/lang/String;
    //   2194: aload #21
    //   2196: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2199: aload #21
    //   2201: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2204: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2207: aload #21
    //   2209: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2212: ldc_w 'advancement revoke @s from jujutsucraft:sorcerer_grade_3'
    //   2215: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2218: pop
    //   2219: aload #7
    //   2221: instanceof net/minecraft/server/level/ServerPlayer
    //   2224: ifeq -> 2327
    //   2227: aload #7
    //   2229: checkcast net/minecraft/server/level/ServerPlayer
    //   2232: astore #21
    //   2234: aload #21
    //   2236: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2239: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2242: new net/minecraft/resources/ResourceLocation
    //   2245: dup
    //   2246: ldc_w 'jujutsucraft:sorcerer_grade_3'
    //   2249: invokespecial <init> : (Ljava/lang/String;)V
    //   2252: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2255: astore #22
    //   2257: aload #21
    //   2259: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2262: aload #22
    //   2264: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2267: astore #23
    //   2269: aload #23
    //   2271: invokevirtual m_8193_ : ()Z
    //   2274: ifne -> 2327
    //   2277: aload #23
    //   2279: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   2282: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2287: astore #24
    //   2289: aload #24
    //   2291: invokeinterface hasNext : ()Z
    //   2296: ifeq -> 2327
    //   2299: aload #24
    //   2301: invokeinterface next : ()Ljava/lang/Object;
    //   2306: checkcast java/lang/String
    //   2309: astore #25
    //   2311: aload #21
    //   2313: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2316: aload #22
    //   2318: aload #25
    //   2320: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   2323: pop
    //   2324: goto -> 2289
    //   2327: goto -> 3214
    //   2330: aload #7
    //   2332: instanceof net/minecraft/server/level/ServerPlayer
    //   2335: ifeq -> 2773
    //   2338: aload #7
    //   2340: checkcast net/minecraft/server/level/ServerPlayer
    //   2343: astore #19
    //   2345: aload #19
    //   2347: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2350: instanceof net/minecraft/server/level/ServerLevel
    //   2353: ifeq -> 2773
    //   2356: aload #19
    //   2358: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2361: aload #19
    //   2363: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2366: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2369: new net/minecraft/resources/ResourceLocation
    //   2372: dup
    //   2373: ldc_w 'jujutsucraft:sorcerer_grade_3'
    //   2376: invokespecial <init> : (Ljava/lang/String;)V
    //   2379: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2382: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2385: invokevirtual m_8193_ : ()Z
    //   2388: ifeq -> 2773
    //   2391: aload #7
    //   2393: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   2396: aconst_null
    //   2397: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   2400: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   2403: dup
    //   2404: invokespecial <init> : ()V
    //   2407: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2410: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   2413: getfield PlayerFame : D
    //   2416: ldc2_w 50.0
    //   2419: dload #12
    //   2421: dmul
    //   2422: invokestatic min : (DD)D
    //   2425: dstore #21
    //   2427: aload #7
    //   2429: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   2432: aconst_null
    //   2433: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   2436: dload #21
    //   2438: aload #7
    //   2440: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   2445: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   2448: aload #7
    //   2450: astore #21
    //   2452: aload #21
    //   2454: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2457: invokevirtual m_5776_ : ()Z
    //   2460: ifne -> 2555
    //   2463: aload #21
    //   2465: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2468: ifnull -> 2555
    //   2471: aload #21
    //   2473: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2476: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2479: new net/minecraft/commands/CommandSourceStack
    //   2482: dup
    //   2483: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2486: aload #21
    //   2488: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2491: aload #21
    //   2493: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2496: aload #21
    //   2498: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2501: instanceof net/minecraft/server/level/ServerLevel
    //   2504: ifeq -> 2518
    //   2507: aload #21
    //   2509: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2512: checkcast net/minecraft/server/level/ServerLevel
    //   2515: goto -> 2519
    //   2518: aconst_null
    //   2519: iconst_4
    //   2520: aload #21
    //   2522: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2525: invokeinterface getString : ()Ljava/lang/String;
    //   2530: aload #21
    //   2532: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2535: aload #21
    //   2537: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2540: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2543: aload #21
    //   2545: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2548: ldc_w 'advancement revoke @s from jujutsucraft:fame_3'
    //   2551: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2554: pop
    //   2555: aload #7
    //   2557: astore #21
    //   2559: aload #21
    //   2561: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2564: invokevirtual m_5776_ : ()Z
    //   2567: ifne -> 2662
    //   2570: aload #21
    //   2572: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2575: ifnull -> 2662
    //   2578: aload #21
    //   2580: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2583: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2586: new net/minecraft/commands/CommandSourceStack
    //   2589: dup
    //   2590: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2593: aload #21
    //   2595: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2598: aload #21
    //   2600: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2603: aload #21
    //   2605: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2608: instanceof net/minecraft/server/level/ServerLevel
    //   2611: ifeq -> 2625
    //   2614: aload #21
    //   2616: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2619: checkcast net/minecraft/server/level/ServerLevel
    //   2622: goto -> 2626
    //   2625: aconst_null
    //   2626: iconst_4
    //   2627: aload #21
    //   2629: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2632: invokeinterface getString : ()Ljava/lang/String;
    //   2637: aload #21
    //   2639: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2642: aload #21
    //   2644: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2647: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2650: aload #21
    //   2652: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2655: ldc_w 'advancement revoke @s from jujutsucraft:sorcerer_grade_4'
    //   2658: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2661: pop
    //   2662: aload #7
    //   2664: instanceof net/minecraft/server/level/ServerPlayer
    //   2667: ifeq -> 2770
    //   2670: aload #7
    //   2672: checkcast net/minecraft/server/level/ServerPlayer
    //   2675: astore #21
    //   2677: aload #21
    //   2679: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2682: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2685: new net/minecraft/resources/ResourceLocation
    //   2688: dup
    //   2689: ldc_w 'jujutsucraft:sorcerer_grade_4'
    //   2692: invokespecial <init> : (Ljava/lang/String;)V
    //   2695: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2698: astore #22
    //   2700: aload #21
    //   2702: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2705: aload #22
    //   2707: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2710: astore #23
    //   2712: aload #23
    //   2714: invokevirtual m_8193_ : ()Z
    //   2717: ifne -> 2770
    //   2720: aload #23
    //   2722: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   2725: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2730: astore #24
    //   2732: aload #24
    //   2734: invokeinterface hasNext : ()Z
    //   2739: ifeq -> 2770
    //   2742: aload #24
    //   2744: invokeinterface next : ()Ljava/lang/Object;
    //   2749: checkcast java/lang/String
    //   2752: astore #25
    //   2754: aload #21
    //   2756: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2759: aload #22
    //   2761: aload #25
    //   2763: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   2766: pop
    //   2767: goto -> 2732
    //   2770: goto -> 3214
    //   2773: aload #7
    //   2775: instanceof net/minecraft/server/level/ServerPlayer
    //   2778: ifeq -> 3211
    //   2781: aload #7
    //   2783: checkcast net/minecraft/server/level/ServerPlayer
    //   2786: astore #20
    //   2788: aload #20
    //   2790: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2793: instanceof net/minecraft/server/level/ServerLevel
    //   2796: ifeq -> 3211
    //   2799: aload #20
    //   2801: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2804: aload #20
    //   2806: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2809: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2812: new net/minecraft/resources/ResourceLocation
    //   2815: dup
    //   2816: ldc_w 'jujutsucraft:sorcerer_grade_4'
    //   2819: invokespecial <init> : (Ljava/lang/String;)V
    //   2822: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2825: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2828: invokevirtual m_8193_ : ()Z
    //   2831: ifeq -> 3211
    //   2834: aload #7
    //   2836: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   2839: aconst_null
    //   2840: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   2843: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   2846: dup
    //   2847: invokespecial <init> : ()V
    //   2850: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2853: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   2856: getfield PlayerFame : D
    //   2859: dconst_0
    //   2860: invokestatic min : (DD)D
    //   2863: dstore #21
    //   2865: aload #7
    //   2867: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   2870: aconst_null
    //   2871: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   2874: dload #21
    //   2876: aload #7
    //   2878: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   2883: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   2886: aload #7
    //   2888: astore #21
    //   2890: aload #21
    //   2892: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2895: invokevirtual m_5776_ : ()Z
    //   2898: ifne -> 2993
    //   2901: aload #21
    //   2903: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2906: ifnull -> 2993
    //   2909: aload #21
    //   2911: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2914: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2917: new net/minecraft/commands/CommandSourceStack
    //   2920: dup
    //   2921: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2924: aload #21
    //   2926: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2929: aload #21
    //   2931: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2934: aload #21
    //   2936: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2939: instanceof net/minecraft/server/level/ServerLevel
    //   2942: ifeq -> 2956
    //   2945: aload #21
    //   2947: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2950: checkcast net/minecraft/server/level/ServerLevel
    //   2953: goto -> 2957
    //   2956: aconst_null
    //   2957: iconst_4
    //   2958: aload #21
    //   2960: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2963: invokeinterface getString : ()Ljava/lang/String;
    //   2968: aload #21
    //   2970: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2973: aload #21
    //   2975: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2978: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2981: aload #21
    //   2983: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2986: ldc_w 'advancement revoke @s from jujutsucraft:fame_4'
    //   2989: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2992: pop
    //   2993: aload #7
    //   2995: astore #21
    //   2997: aload #21
    //   2999: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3002: invokevirtual m_5776_ : ()Z
    //   3005: ifne -> 3100
    //   3008: aload #21
    //   3010: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3013: ifnull -> 3100
    //   3016: aload #21
    //   3018: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3021: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   3024: new net/minecraft/commands/CommandSourceStack
    //   3027: dup
    //   3028: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   3031: aload #21
    //   3033: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3036: aload #21
    //   3038: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   3041: aload #21
    //   3043: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3046: instanceof net/minecraft/server/level/ServerLevel
    //   3049: ifeq -> 3063
    //   3052: aload #21
    //   3054: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3057: checkcast net/minecraft/server/level/ServerLevel
    //   3060: goto -> 3064
    //   3063: aconst_null
    //   3064: iconst_4
    //   3065: aload #21
    //   3067: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   3070: invokeinterface getString : ()Ljava/lang/String;
    //   3075: aload #21
    //   3077: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   3080: aload #21
    //   3082: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3085: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3088: aload #21
    //   3090: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   3093: ldc_w 'advancement revoke @s from jujutsucraft:sorcerer_grade_4'
    //   3096: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   3099: pop
    //   3100: aload #7
    //   3102: instanceof net/minecraft/server/level/ServerPlayer
    //   3105: ifeq -> 3208
    //   3108: aload #7
    //   3110: checkcast net/minecraft/server/level/ServerPlayer
    //   3113: astore #21
    //   3115: aload #21
    //   3117: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   3120: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   3123: new net/minecraft/resources/ResourceLocation
    //   3126: dup
    //   3127: ldc_w 'jujutsucraft:update'
    //   3130: invokespecial <init> : (Ljava/lang/String;)V
    //   3133: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   3136: astore #22
    //   3138: aload #21
    //   3140: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   3143: aload #22
    //   3145: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   3148: astore #23
    //   3150: aload #23
    //   3152: invokevirtual m_8193_ : ()Z
    //   3155: ifne -> 3208
    //   3158: aload #23
    //   3160: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   3163: invokeinterface iterator : ()Ljava/util/Iterator;
    //   3168: astore #24
    //   3170: aload #24
    //   3172: invokeinterface hasNext : ()Z
    //   3177: ifeq -> 3208
    //   3180: aload #24
    //   3182: invokeinterface next : ()Ljava/lang/Object;
    //   3187: checkcast java/lang/String
    //   3190: astore #25
    //   3192: aload #21
    //   3194: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   3197: aload #22
    //   3199: aload #25
    //   3201: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   3204: pop
    //   3205: goto -> 3170
    //   3208: goto -> 3214
    //   3211: iconst_0
    //   3212: istore #9
    //   3214: ldc2_w -200.0
    //   3217: invokestatic random : ()D
    //   3220: ldc2_w 20.0
    //   3223: dmul
    //   3224: dsub
    //   3225: dstore #10
    //   3227: iload #9
    //   3229: ifeq -> 3298
    //   3232: aload_0
    //   3233: instanceof net/minecraft/server/level/ServerLevel
    //   3236: ifeq -> 3298
    //   3239: aload_0
    //   3240: checkcast net/minecraft/server/level/ServerLevel
    //   3243: astore #14
    //   3245: getstatic net/minecraft/world/entity/EntityType.f_20549_ : Lnet/minecraft/world/entity/EntityType;
    //   3248: aload #14
    //   3250: aload #7
    //   3252: invokevirtual m_20185_ : ()D
    //   3255: dload #10
    //   3257: aload #7
    //   3259: invokevirtual m_20189_ : ()D
    //   3262: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3265: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   3268: invokevirtual m_262496_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;)Lnet/minecraft/world/entity/Entity;
    //   3271: astore #15
    //   3273: aload #15
    //   3275: ifnull -> 3298
    //   3278: aload #15
    //   3280: aload_0
    //   3281: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   3286: invokeinterface m_188501_ : ()F
    //   3291: ldc_w 360.0
    //   3294: fmul
    //   3295: invokevirtual m_146922_ : (F)V
    //   3298: iconst_0
    //   3299: istore #9
    //   3301: new net/minecraft/world/phys/Vec3
    //   3304: dup
    //   3305: aload #7
    //   3307: invokevirtual m_20185_ : ()D
    //   3310: dload #10
    //   3312: aload #7
    //   3314: invokevirtual m_20189_ : ()D
    //   3317: invokespecial <init> : (DDD)V
    //   3320: astore #14
    //   3322: aload_0
    //   3323: ldc net/minecraft/world/entity/Entity
    //   3325: new net/minecraft/world/phys/AABB
    //   3328: dup
    //   3329: aload #14
    //   3331: aload #14
    //   3333: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   3336: ldc2_w 0.5
    //   3339: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   3342: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   3347: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   3352: astore #15
    //   3354: aload #15
    //   3356: invokeinterface iterator : ()Ljava/util/Iterator;
    //   3361: astore #16
    //   3363: aload #16
    //   3365: invokeinterface hasNext : ()Z
    //   3370: ifeq -> 3533
    //   3373: aload #16
    //   3375: invokeinterface next : ()Ljava/lang/Object;
    //   3380: checkcast net/minecraft/world/entity/Entity
    //   3383: astore #17
    //   3385: aload #17
    //   3387: instanceof net/minecraft/world/entity/ambient/Bat
    //   3390: ifeq -> 3530
    //   3393: aload #17
    //   3395: invokevirtual m_6084_ : ()Z
    //   3398: ifeq -> 3530
    //   3401: iconst_1
    //   3402: istore #9
    //   3404: aload #17
    //   3406: astore #18
    //   3408: aload #18
    //   3410: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3413: invokevirtual m_5776_ : ()Z
    //   3416: ifne -> 3511
    //   3419: aload #18
    //   3421: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3424: ifnull -> 3511
    //   3427: aload #18
    //   3429: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3432: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   3435: new net/minecraft/commands/CommandSourceStack
    //   3438: dup
    //   3439: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   3442: aload #18
    //   3444: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3447: aload #18
    //   3449: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   3452: aload #18
    //   3454: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3457: instanceof net/minecraft/server/level/ServerLevel
    //   3460: ifeq -> 3474
    //   3463: aload #18
    //   3465: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3468: checkcast net/minecraft/server/level/ServerLevel
    //   3471: goto -> 3475
    //   3474: aconst_null
    //   3475: iconst_4
    //   3476: aload #18
    //   3478: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   3481: invokeinterface getString : ()Ljava/lang/String;
    //   3486: aload #18
    //   3488: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   3491: aload #18
    //   3493: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3496: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3499: aload #18
    //   3501: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   3504: ldc_w 'kill @s'
    //   3507: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   3510: pop
    //   3511: aload #17
    //   3513: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3516: invokevirtual m_5776_ : ()Z
    //   3519: ifne -> 3533
    //   3522: aload #17
    //   3524: invokevirtual m_146870_ : ()V
    //   3527: goto -> 3533
    //   3530: goto -> 3363
    //   3533: aload #7
    //   3535: instanceof net/minecraft/world/entity/player/Player
    //   3538: ifeq -> 3562
    //   3541: aload #7
    //   3543: checkcast net/minecraft/world/entity/player/Player
    //   3546: astore #14
    //   3548: aload #14
    //   3550: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   3553: aload #8
    //   3555: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3558: iconst_5
    //   3559: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   3562: iload #9
    //   3564: ifeq -> 3799
    //   3567: aload #7
    //   3569: astore #14
    //   3571: aload #14
    //   3573: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3576: invokevirtual m_5776_ : ()Z
    //   3579: ifne -> 3674
    //   3582: aload #14
    //   3584: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3587: ifnull -> 3674
    //   3590: aload #14
    //   3592: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3595: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   3598: new net/minecraft/commands/CommandSourceStack
    //   3601: dup
    //   3602: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   3605: aload #14
    //   3607: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3610: aload #14
    //   3612: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   3615: aload #14
    //   3617: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3620: instanceof net/minecraft/server/level/ServerLevel
    //   3623: ifeq -> 3637
    //   3626: aload #14
    //   3628: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3631: checkcast net/minecraft/server/level/ServerLevel
    //   3634: goto -> 3638
    //   3637: aconst_null
    //   3638: iconst_4
    //   3639: aload #14
    //   3641: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   3644: invokeinterface getString : ()Ljava/lang/String;
    //   3649: aload #14
    //   3651: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   3654: aload #14
    //   3656: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3659: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3662: aload #14
    //   3664: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   3667: ldc_w 'effect clear @s'
    //   3670: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   3673: pop
    //   3674: aload #7
    //   3676: instanceof net/minecraft/world/entity/LivingEntity
    //   3679: ifeq -> 3715
    //   3682: aload #7
    //   3684: checkcast net/minecraft/world/entity/LivingEntity
    //   3687: astore #14
    //   3689: aload #14
    //   3691: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3694: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22284_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   3697: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3700: ifeq -> 3715
    //   3703: aload #14
    //   3705: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22284_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   3708: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3711: dconst_0
    //   3712: invokevirtual m_22100_ : (D)V
    //   3715: aload #7
    //   3717: instanceof net/minecraft/world/entity/LivingEntity
    //   3720: ifeq -> 3756
    //   3723: aload #7
    //   3725: checkcast net/minecraft/world/entity/LivingEntity
    //   3728: astore #14
    //   3730: aload #14
    //   3732: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3735: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22285_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   3738: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3741: ifeq -> 3756
    //   3744: aload #14
    //   3746: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22285_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   3749: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3752: dconst_0
    //   3753: invokevirtual m_22100_ : (D)V
    //   3756: aload #7
    //   3758: instanceof net/minecraft/world/entity/LivingEntity
    //   3761: ifeq -> 3780
    //   3764: aload #7
    //   3766: checkcast net/minecraft/world/entity/LivingEntity
    //   3769: astore #14
    //   3771: aload #14
    //   3773: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   3776: iconst_1
    //   3777: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   3780: aload #8
    //   3782: iconst_1
    //   3783: invokevirtual m_41774_ : (I)V
    //   3786: aload_0
    //   3787: dload_1
    //   3788: dload_3
    //   3789: dload #5
    //   3791: aload #7
    //   3793: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3796: goto -> 3843
    //   3799: aload #7
    //   3801: instanceof net/minecraft/world/entity/player/Player
    //   3804: ifeq -> 3843
    //   3807: aload #7
    //   3809: checkcast net/minecraft/world/entity/player/Player
    //   3812: astore #14
    //   3814: aload #14
    //   3816: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3819: invokevirtual m_5776_ : ()Z
    //   3822: ifne -> 3843
    //   3825: aload #14
    //   3827: ldc_w 'jujutsu.message.dont_use'
    //   3830: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   3833: invokevirtual getString : ()Ljava/lang/String;
    //   3836: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   3839: iconst_0
    //   3840: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   3843: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #32	-> 0
    //   #33	-> 5
    //   #34	-> 6
    //   #35	-> 9
    //   #36	-> 12
    //   #37	-> 15
    //   #38	-> 18
    //   #39	-> 38
    //   #41	-> 70
    //   #42	-> 99
    //   #48	-> 120
    //   #49	-> 148
    //   #51	-> 180
    //   #52	-> 216
    //   #58	-> 237
    //   #59	-> 241
    //   #60	-> 260
    //   #61	-> 311
    //   #60	-> 339
    //   #65	-> 343
    //   #66	-> 347
    //   #67	-> 366
    //   #68	-> 417
    //   #67	-> 445
    //   #71	-> 449
    //   #72	-> 464
    //   #73	-> 486
    //   #74	-> 498
    //   #75	-> 506
    //   #76	-> 540
    //   #78	-> 556
    //   #79	-> 559
    //   #80	-> 587
    //   #82	-> 619
    //   #83	-> 655
    //   #89	-> 676
    //   #90	-> 680
    //   #91	-> 699
    //   #92	-> 750
    //   #91	-> 779
    //   #96	-> 783
    //   #97	-> 787
    //   #98	-> 806
    //   #99	-> 857
    //   #98	-> 886
    //   #102	-> 890
    //   #103	-> 905
    //   #104	-> 928
    //   #105	-> 940
    //   #106	-> 948
    //   #107	-> 982
    //   #109	-> 998
    //   #110	-> 1001
    //   #111	-> 1029
    //   #113	-> 1062
    //   #114	-> 1098
    //   #120	-> 1119
    //   #121	-> 1123
    //   #122	-> 1142
    //   #123	-> 1193
    //   #122	-> 1222
    //   #127	-> 1226
    //   #128	-> 1230
    //   #129	-> 1249
    //   #130	-> 1300
    //   #129	-> 1329
    //   #133	-> 1333
    //   #134	-> 1348
    //   #135	-> 1371
    //   #136	-> 1383
    //   #137	-> 1391
    //   #138	-> 1425
    //   #140	-> 1441
    //   #141	-> 1444
    //   #142	-> 1472
    //   #144	-> 1505
    //   #145	-> 1541
    //   #151	-> 1562
    //   #152	-> 1566
    //   #153	-> 1585
    //   #154	-> 1636
    //   #153	-> 1665
    //   #158	-> 1669
    //   #159	-> 1673
    //   #160	-> 1692
    //   #161	-> 1743
    //   #160	-> 1772
    //   #164	-> 1776
    //   #165	-> 1791
    //   #166	-> 1814
    //   #167	-> 1826
    //   #168	-> 1834
    //   #169	-> 1868
    //   #171	-> 1884
    //   #172	-> 1887
    //   #173	-> 1915
    //   #175	-> 1948
    //   #176	-> 1984
    //   #182	-> 2005
    //   #183	-> 2009
    //   #184	-> 2028
    //   #185	-> 2079
    //   #184	-> 2108
    //   #189	-> 2112
    //   #190	-> 2116
    //   #191	-> 2135
    //   #192	-> 2186
    //   #191	-> 2215
    //   #195	-> 2219
    //   #196	-> 2234
    //   #197	-> 2257
    //   #198	-> 2269
    //   #199	-> 2277
    //   #200	-> 2311
    //   #202	-> 2327
    //   #203	-> 2330
    //   #204	-> 2358
    //   #206	-> 2391
    //   #207	-> 2427
    //   #213	-> 2448
    //   #214	-> 2452
    //   #215	-> 2471
    //   #216	-> 2522
    //   #215	-> 2551
    //   #220	-> 2555
    //   #221	-> 2559
    //   #222	-> 2578
    //   #223	-> 2629
    //   #222	-> 2658
    //   #226	-> 2662
    //   #227	-> 2677
    //   #228	-> 2700
    //   #229	-> 2712
    //   #230	-> 2720
    //   #231	-> 2754
    //   #233	-> 2770
    //   #234	-> 2773
    //   #235	-> 2801
    //   #237	-> 2834
    //   #238	-> 2865
    //   #244	-> 2886
    //   #245	-> 2890
    //   #246	-> 2909
    //   #247	-> 2960
    //   #246	-> 2989
    //   #251	-> 2993
    //   #252	-> 2997
    //   #253	-> 3016
    //   #254	-> 3067
    //   #253	-> 3096
    //   #257	-> 3100
    //   #258	-> 3115
    //   #259	-> 3138
    //   #260	-> 3150
    //   #261	-> 3158
    //   #262	-> 3192
    //   #264	-> 3208
    //   #266	-> 3211
    //   #268	-> 3214
    //   #269	-> 3227
    //   #270	-> 3232
    //   #271	-> 3245
    //   #272	-> 3273
    //   #273	-> 3278
    //   #277	-> 3298
    //   #279	-> 3301
    //   #280	-> 3322
    //   #281	-> 3354
    //   #282	-> 3385
    //   #283	-> 3393
    //   #284	-> 3401
    //   #286	-> 3404
    //   #287	-> 3408
    //   #288	-> 3427
    //   #289	-> 3478
    //   #288	-> 3507
    //   #292	-> 3511
    //   #293	-> 3522
    //   #297	-> 3530
    //   #299	-> 3533
    //   #300	-> 3548
    //   #301	-> 3562
    //   #303	-> 3567
    //   #304	-> 3571
    //   #305	-> 3590
    //   #306	-> 3641
    //   #305	-> 3670
    //   #309	-> 3674
    //   #310	-> 3703
    //   #311	-> 3715
    //   #312	-> 3744
    //   #313	-> 3756
    //   #314	-> 3771
    //   #315	-> 3780
    //   #316	-> 3786
    //   #318	-> 3799
    //   #319	-> 3825
    //   #321	-> 3843
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   99	21	14	_setval	D
    //   216	21	21	_setval	D
    //   241	102	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   347	102	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   540	13	25	criteria	Ljava/lang/String;
    //   486	70	22	_adv	Lnet/minecraft/advancements/Advancement;
    //   498	58	23	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   464	92	21	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   135	424	14	_plr1	Lnet/minecraft/server/level/ServerPlayer;
    //   655	21	21	_setval	D
    //   680	103	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   787	103	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   982	13	25	criteria	Ljava/lang/String;
    //   928	70	22	_adv	Lnet/minecraft/advancements/Advancement;
    //   940	58	23	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   905	93	21	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   574	427	15	_plr5	Lnet/minecraft/server/level/ServerPlayer;
    //   1098	21	21	_setval	D
    //   1123	103	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   1230	103	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   1425	13	25	criteria	Ljava/lang/String;
    //   1371	70	22	_adv	Lnet/minecraft/advancements/Advancement;
    //   1383	58	23	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   1348	93	21	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   1016	428	16	_plr9	Lnet/minecraft/server/level/ServerPlayer;
    //   1541	21	21	_setval	D
    //   1566	103	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   1673	103	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   1868	13	25	criteria	Ljava/lang/String;
    //   1814	70	22	_adv	Lnet/minecraft/advancements/Advancement;
    //   1826	58	23	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   1791	93	21	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   1459	428	17	_plr13	Lnet/minecraft/server/level/ServerPlayer;
    //   1984	21	21	_setval	D
    //   2009	103	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   2116	103	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   2311	13	25	criteria	Ljava/lang/String;
    //   2257	70	22	_adv	Lnet/minecraft/advancements/Advancement;
    //   2269	58	23	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   2234	93	21	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   1902	428	18	_plr17	Lnet/minecraft/server/level/ServerPlayer;
    //   2427	21	21	_setval	D
    //   2452	103	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   2559	103	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   2754	13	25	criteria	Ljava/lang/String;
    //   2700	70	22	_adv	Lnet/minecraft/advancements/Advancement;
    //   2712	58	23	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   2677	93	21	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   2345	428	19	_plr21	Lnet/minecraft/server/level/ServerPlayer;
    //   2865	21	21	_setval	D
    //   2890	103	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   2997	103	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   3192	13	25	criteria	Ljava/lang/String;
    //   3138	70	22	_adv	Lnet/minecraft/advancements/Advancement;
    //   3150	58	23	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   3115	93	21	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   2788	423	20	_plr25	Lnet/minecraft/server/level/ServerPlayer;
    //   3273	25	15	entityToSpawn	Lnet/minecraft/world/entity/Entity;
    //   3245	53	14	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3408	103	18	_ent	Lnet/minecraft/world/entity/Entity;
    //   3385	145	17	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   3322	211	14	_center	Lnet/minecraft/world/phys/Vec3;
    //   3354	179	15	_entfound	Ljava/util/List;
    //   3548	14	14	_player	Lnet/minecraft/world/entity/player/Player;
    //   3571	103	14	_ent	Lnet/minecraft/world/entity/Entity;
    //   3689	26	14	_livingEntity42	Lnet/minecraft/world/entity/LivingEntity;
    //   3730	26	14	_livingEntity43	Lnet/minecraft/world/entity/LivingEntity;
    //   3771	9	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3814	29	14	_player	Lnet/minecraft/world/entity/player/Player;
    //   0	3844	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3844	1	x	D
    //   0	3844	3	y	D
    //   0	3844	5	z	D
    //   0	3844	7	entity	Lnet/minecraft/world/entity/Entity;
    //   0	3844	8	itemstack	Lnet/minecraft/world/item/ItemStack;
    //   9	3835	9	consume	Z
    //   12	3832	10	num1	D
    //   15	3829	12	difficulty	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   3354	179	15	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Demotion1RightclickedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */