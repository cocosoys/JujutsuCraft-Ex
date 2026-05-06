package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;

public class DeathPaintingPlayerFinishesUsingItemProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: dconst_0
    //   13: dstore #10
    //   15: dconst_0
    //   16: dstore #12
    //   18: dconst_0
    //   19: dstore #14
    //   21: dconst_0
    //   22: dstore #16
    //   24: dconst_0
    //   25: dstore #18
    //   27: dconst_0
    //   28: dstore #20
    //   30: aload #7
    //   32: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   35: aconst_null
    //   36: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   39: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   42: dup
    //   43: invokespecial <init> : ()V
    //   46: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   49: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   52: getfield PlayerCurseTechnique : D
    //   55: dstore #14
    //   57: aload #7
    //   59: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   62: aconst_null
    //   63: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   66: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   69: dup
    //   70: invokespecial <init> : ()V
    //   73: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   76: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   79: getfield PlayerCurseTechnique2 : D
    //   82: dstore #10
    //   84: aload #7
    //   86: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   89: ldc 'CursedSpirit'
    //   91: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   94: ifeq -> 103
    //   97: iconst_1
    //   98: istore #8
    //   100: goto -> 492
    //   103: aload #7
    //   105: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   108: aconst_null
    //   109: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   112: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   115: dup
    //   116: invokespecial <init> : ()V
    //   119: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   122: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   125: getfield PlayerCursePowerFormer : D
    //   128: dconst_0
    //   129: dcmpl
    //   130: ifne -> 144
    //   133: iconst_1
    //   134: istore #8
    //   136: ldc2_w 2.0
    //   139: dstore #12
    //   141: goto -> 243
    //   144: dload #14
    //   146: ldc2_w 21.0
    //   149: dcmpl
    //   150: ifeq -> 228
    //   153: dload #10
    //   155: ldc2_w 21.0
    //   158: dcmpl
    //   159: ifeq -> 228
    //   162: aload #7
    //   164: instanceof net/minecraft/world/entity/player/Player
    //   167: ifeq -> 191
    //   170: aload #7
    //   172: checkcast net/minecraft/world/entity/player/Player
    //   175: astore #22
    //   177: aload #22
    //   179: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   182: getfield f_35937_ : Z
    //   185: ifeq -> 191
    //   188: goto -> 228
    //   191: aload #7
    //   193: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   196: aconst_null
    //   197: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   200: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   203: dup
    //   204: invokespecial <init> : ()V
    //   207: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   210: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   213: getfield BodyItem : Lnet/minecraft/world/item/ItemStack;
    //   216: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   219: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SUKUNA_FINGER : Lnet/minecraftforge/registries/RegistryObject;
    //   222: invokevirtual get : ()Ljava/lang/Object;
    //   225: if_acmpne -> 237
    //   228: iconst_1
    //   229: istore #8
    //   231: dconst_1
    //   232: dstore #12
    //   234: goto -> 243
    //   237: iconst_0
    //   238: istore #8
    //   240: dconst_0
    //   241: dstore #12
    //   243: iload #8
    //   245: ifne -> 492
    //   248: aload #7
    //   250: instanceof net/minecraft/world/entity/player/Player
    //   253: ifeq -> 277
    //   256: aload #7
    //   258: checkcast net/minecraft/world/entity/player/Player
    //   261: astore #22
    //   263: aload #22
    //   265: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   268: getfield f_35937_ : Z
    //   271: ifeq -> 277
    //   274: goto -> 326
    //   277: aload #7
    //   279: instanceof net/minecraft/world/entity/player/Player
    //   282: ifeq -> 326
    //   285: aload #7
    //   287: checkcast net/minecraft/world/entity/player/Player
    //   290: astore #23
    //   292: new net/minecraft/world/item/ItemStack
    //   295: dup
    //   296: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DEATH_PAINTING : Lnet/minecraftforge/registries/RegistryObject;
    //   299: invokevirtual get : ()Ljava/lang/Object;
    //   302: checkcast net/minecraft/world/level/ItemLike
    //   305: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   308: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   311: astore #24
    //   313: aload #24
    //   315: iconst_1
    //   316: invokevirtual m_41764_ : (I)V
    //   319: aload #23
    //   321: aload #24
    //   323: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   326: aload #7
    //   328: instanceof net/minecraft/world/entity/LivingEntity
    //   331: ifeq -> 356
    //   334: aload #7
    //   336: checkcast net/minecraft/world/entity/LivingEntity
    //   339: astore #22
    //   341: aload #22
    //   343: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   346: invokevirtual get : ()Ljava/lang/Object;
    //   349: checkcast net/minecraft/world/effect/MobEffect
    //   352: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   355: pop
    //   356: aload #7
    //   358: instanceof net/minecraft/world/entity/LivingEntity
    //   361: ifeq -> 386
    //   364: aload #7
    //   366: checkcast net/minecraft/world/entity/LivingEntity
    //   369: astore #22
    //   371: aload #22
    //   373: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   376: invokevirtual get : ()Ljava/lang/Object;
    //   379: checkcast net/minecraft/world/effect/MobEffect
    //   382: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   385: pop
    //   386: aload #7
    //   388: astore #22
    //   390: aload #22
    //   392: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   395: invokevirtual m_5776_ : ()Z
    //   398: ifne -> 492
    //   401: aload #22
    //   403: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   406: ifnull -> 492
    //   409: aload #22
    //   411: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   414: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   417: new net/minecraft/commands/CommandSourceStack
    //   420: dup
    //   421: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   424: aload #22
    //   426: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   429: aload #22
    //   431: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   434: aload #22
    //   436: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   439: instanceof net/minecraft/server/level/ServerLevel
    //   442: ifeq -> 456
    //   445: aload #22
    //   447: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   450: checkcast net/minecraft/server/level/ServerLevel
    //   453: goto -> 457
    //   456: aconst_null
    //   457: iconst_4
    //   458: aload #22
    //   460: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   463: invokeinterface getString : ()Ljava/lang/String;
    //   468: aload #22
    //   470: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   473: aload #22
    //   475: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   478: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   481: aload #22
    //   483: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   486: ldc 'kill @s'
    //   488: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   491: pop
    //   492: iload #8
    //   494: ifeq -> 1198
    //   497: dload #12
    //   499: ldc2_w 2.0
    //   502: dcmpg
    //   503: ifge -> 1195
    //   506: aload #7
    //   508: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   511: aconst_null
    //   512: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   515: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   518: dup
    //   519: invokespecial <init> : ()V
    //   522: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   525: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   528: getfield BodyItem : Lnet/minecraft/world/item/ItemStack;
    //   531: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   534: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SUKUNA_FINGER : Lnet/minecraftforge/registries/RegistryObject;
    //   537: invokevirtual get : ()Ljava/lang/Object;
    //   540: if_acmpne -> 670
    //   543: iconst_0
    //   544: istore #8
    //   546: aload #7
    //   548: instanceof net/minecraft/world/entity/player/Player
    //   551: ifeq -> 589
    //   554: aload #7
    //   556: checkcast net/minecraft/world/entity/player/Player
    //   559: astore #22
    //   561: aload #22
    //   563: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   566: invokevirtual m_5776_ : ()Z
    //   569: ifne -> 589
    //   572: aload #22
    //   574: ldc 'jujutsu.message.death_painting'
    //   576: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   579: invokevirtual getString : ()Ljava/lang/String;
    //   582: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   585: iconst_0
    //   586: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   589: aload #7
    //   591: instanceof net/minecraft/world/entity/player/Player
    //   594: ifeq -> 618
    //   597: aload #7
    //   599: checkcast net/minecraft/world/entity/player/Player
    //   602: astore #22
    //   604: aload #22
    //   606: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   609: getfield f_35937_ : Z
    //   612: ifeq -> 618
    //   615: goto -> 1198
    //   618: aload #7
    //   620: instanceof net/minecraft/world/entity/player/Player
    //   623: ifeq -> 667
    //   626: aload #7
    //   628: checkcast net/minecraft/world/entity/player/Player
    //   631: astore #23
    //   633: new net/minecraft/world/item/ItemStack
    //   636: dup
    //   637: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DEATH_PAINTING : Lnet/minecraftforge/registries/RegistryObject;
    //   640: invokevirtual get : ()Ljava/lang/Object;
    //   643: checkcast net/minecraft/world/level/ItemLike
    //   646: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   649: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   652: astore #24
    //   654: aload #24
    //   656: iconst_1
    //   657: invokevirtual m_41764_ : (I)V
    //   660: aload #23
    //   662: aload #24
    //   664: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   667: goto -> 1198
    //   670: aload #7
    //   672: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   675: aconst_null
    //   676: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   679: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   682: dup
    //   683: invokespecial <init> : ()V
    //   686: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   689: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   692: getfield BodyItem : Lnet/minecraft/world/item/ItemStack;
    //   695: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   698: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DEATH_PAINTING : Lnet/minecraftforge/registries/RegistryObject;
    //   701: invokevirtual get : ()Ljava/lang/Object;
    //   704: if_acmpne -> 773
    //   707: aload #7
    //   709: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   712: aconst_null
    //   713: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   716: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   719: dup
    //   720: invokespecial <init> : ()V
    //   723: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   726: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   729: getfield BodyItem : Lnet/minecraft/world/item/ItemStack;
    //   732: aload #7
    //   734: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   737: aconst_null
    //   738: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   741: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   744: dup
    //   745: invokespecial <init> : ()V
    //   748: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   751: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   754: getfield BodyItem : Lnet/minecraft/world/item/ItemStack;
    //   757: invokevirtual m_41613_ : ()I
    //   760: iconst_1
    //   761: iadd
    //   762: bipush #9
    //   764: invokestatic min : (II)I
    //   767: invokevirtual m_41764_ : (I)V
    //   770: goto -> 812
    //   773: new net/minecraft/world/item/ItemStack
    //   776: dup
    //   777: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DEATH_PAINTING : Lnet/minecraftforge/registries/RegistryObject;
    //   780: invokevirtual get : ()Ljava/lang/Object;
    //   783: checkcast net/minecraft/world/level/ItemLike
    //   786: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   789: astore #22
    //   791: aload #7
    //   793: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   796: aconst_null
    //   797: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   800: aload #22
    //   802: aload #7
    //   804: <illegal opcode> accept : (Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   809: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   812: aload #7
    //   814: instanceof net/minecraft/world/entity/player/Player
    //   817: ifeq -> 893
    //   820: aload #7
    //   822: checkcast net/minecraft/world/entity/player/Player
    //   825: astore #22
    //   827: aload #22
    //   829: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   832: invokevirtual m_5776_ : ()Z
    //   835: ifne -> 893
    //   838: aload #22
    //   840: ldc_w 'item.jujutsucraft.death_painting'
    //   843: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   846: invokevirtual getString : ()Ljava/lang/String;
    //   849: aload #7
    //   851: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   854: aconst_null
    //   855: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   858: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   861: dup
    //   862: invokespecial <init> : ()V
    //   865: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   868: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   871: getfield BodyItem : Lnet/minecraft/world/item/ItemStack;
    //   874: invokevirtual m_41613_ : ()I
    //   877: i2f
    //   878: invokestatic round : (F)I
    //   881: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;I)Ljava/lang/String;
    //   886: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   889: iconst_0
    //   890: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   893: dload #14
    //   895: ldc2_w 21.0
    //   898: dcmpl
    //   899: ifeq -> 911
    //   902: dload #10
    //   904: ldc2_w 21.0
    //   907: dcmpl
    //   908: ifne -> 1198
    //   911: aload #7
    //   913: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   916: aconst_null
    //   917: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   920: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   923: dup
    //   924: invokespecial <init> : ()V
    //   927: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   930: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   933: getfield BodyItem : Lnet/minecraft/world/item/ItemStack;
    //   936: invokevirtual m_41613_ : ()I
    //   939: iconst_3
    //   940: if_icmplt -> 1198
    //   943: aload #7
    //   945: instanceof net/minecraft/server/level/ServerPlayer
    //   948: ifeq -> 1051
    //   951: aload #7
    //   953: checkcast net/minecraft/server/level/ServerPlayer
    //   956: astore #22
    //   958: aload #22
    //   960: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   963: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   966: new net/minecraft/resources/ResourceLocation
    //   969: dup
    //   970: ldc_w 'jujutsucraft:skill_supernova_itadori'
    //   973: invokespecial <init> : (Ljava/lang/String;)V
    //   976: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   979: astore #23
    //   981: aload #22
    //   983: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   986: aload #23
    //   988: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   991: astore #24
    //   993: aload #24
    //   995: invokevirtual m_8193_ : ()Z
    //   998: ifne -> 1051
    //   1001: aload #24
    //   1003: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   1006: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1011: astore #25
    //   1013: aload #25
    //   1015: invokeinterface hasNext : ()Z
    //   1020: ifeq -> 1051
    //   1023: aload #25
    //   1025: invokeinterface next : ()Ljava/lang/Object;
    //   1030: checkcast java/lang/String
    //   1033: astore #26
    //   1035: aload #22
    //   1037: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1040: aload #23
    //   1042: aload #26
    //   1044: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   1047: pop
    //   1048: goto -> 1013
    //   1051: aload #7
    //   1053: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1056: aconst_null
    //   1057: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1060: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1063: dup
    //   1064: invokespecial <init> : ()V
    //   1067: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1070: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1073: getfield BodyItem : Lnet/minecraft/world/item/ItemStack;
    //   1076: invokevirtual m_41613_ : ()I
    //   1079: bipush #6
    //   1081: if_icmplt -> 1198
    //   1084: aload #7
    //   1086: instanceof net/minecraft/server/level/ServerPlayer
    //   1089: ifeq -> 1192
    //   1092: aload #7
    //   1094: checkcast net/minecraft/server/level/ServerPlayer
    //   1097: astore #22
    //   1099: aload #22
    //   1101: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1104: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1107: new net/minecraft/resources/ResourceLocation
    //   1110: dup
    //   1111: ldc_w 'jujutsucraft:skill_piercing_blood_itadori'
    //   1114: invokespecial <init> : (Ljava/lang/String;)V
    //   1117: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1120: astore #23
    //   1122: aload #22
    //   1124: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1127: aload #23
    //   1129: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1132: astore #24
    //   1134: aload #24
    //   1136: invokevirtual m_8193_ : ()Z
    //   1139: ifne -> 1192
    //   1142: aload #24
    //   1144: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   1147: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1152: astore #25
    //   1154: aload #25
    //   1156: invokeinterface hasNext : ()Z
    //   1161: ifeq -> 1192
    //   1164: aload #25
    //   1166: invokeinterface next : ()Ljava/lang/Object;
    //   1171: checkcast java/lang/String
    //   1174: astore #26
    //   1176: aload #22
    //   1178: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1181: aload #23
    //   1183: aload #26
    //   1185: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   1188: pop
    //   1189: goto -> 1154
    //   1192: goto -> 1198
    //   1195: iconst_0
    //   1196: istore #8
    //   1198: iload #8
    //   1200: ifeq -> 1449
    //   1203: aload #7
    //   1205: invokevirtual m_6084_ : ()Z
    //   1208: ifeq -> 1439
    //   1211: aload #7
    //   1213: astore #22
    //   1215: aload #22
    //   1217: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1220: invokevirtual m_5776_ : ()Z
    //   1223: ifne -> 1318
    //   1226: aload #22
    //   1228: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1231: ifnull -> 1318
    //   1234: aload #22
    //   1236: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1239: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1242: new net/minecraft/commands/CommandSourceStack
    //   1245: dup
    //   1246: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1249: aload #22
    //   1251: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1254: aload #22
    //   1256: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1259: aload #22
    //   1261: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1264: instanceof net/minecraft/server/level/ServerLevel
    //   1267: ifeq -> 1281
    //   1270: aload #22
    //   1272: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1275: checkcast net/minecraft/server/level/ServerLevel
    //   1278: goto -> 1282
    //   1281: aconst_null
    //   1282: iconst_4
    //   1283: aload #22
    //   1285: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1288: invokeinterface getString : ()Ljava/lang/String;
    //   1293: aload #22
    //   1295: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1298: aload #22
    //   1300: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1303: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1306: aload #22
    //   1308: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1311: ldc_w 'playsound entity.blaze.ambient master @s ~ ~ ~ 1 0.5'
    //   1314: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1317: pop
    //   1318: aload #7
    //   1320: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1323: ldc 'CursedSpirit'
    //   1325: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1328: ifne -> 1439
    //   1331: aload #7
    //   1333: instanceof net/minecraft/server/level/ServerPlayer
    //   1336: ifeq -> 1439
    //   1339: aload #7
    //   1341: checkcast net/minecraft/server/level/ServerPlayer
    //   1344: astore #22
    //   1346: aload #22
    //   1348: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1351: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1354: new net/minecraft/resources/ResourceLocation
    //   1357: dup
    //   1358: ldc_w 'jujutsucraft:observation_of_the_soul'
    //   1361: invokespecial <init> : (Ljava/lang/String;)V
    //   1364: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1367: astore #23
    //   1369: aload #22
    //   1371: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1374: aload #23
    //   1376: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1379: astore #24
    //   1381: aload #24
    //   1383: invokevirtual m_8193_ : ()Z
    //   1386: ifne -> 1439
    //   1389: aload #24
    //   1391: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   1394: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1399: astore #25
    //   1401: aload #25
    //   1403: invokeinterface hasNext : ()Z
    //   1408: ifeq -> 1439
    //   1411: aload #25
    //   1413: invokeinterface next : ()Ljava/lang/Object;
    //   1418: checkcast java/lang/String
    //   1421: astore #26
    //   1423: aload #22
    //   1425: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1428: aload #23
    //   1430: aload #26
    //   1432: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   1435: pop
    //   1436: goto -> 1401
    //   1439: aload_0
    //   1440: dload_1
    //   1441: dload_3
    //   1442: dload #5
    //   1444: aload #7
    //   1446: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1449: return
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
    //   #34	-> 27
    //   #35	-> 30
    //   #36	-> 57
    //   #37	-> 84
    //   #38	-> 97
    //   #40	-> 103
    //   #41	-> 133
    //   #42	-> 136
    //   #43	-> 144
    //   #44	-> 197
    //   #45	-> 228
    //   #46	-> 231
    //   #48	-> 237
    //   #49	-> 240
    //   #51	-> 243
    //   #52	-> 248
    //   #53	-> 277
    //   #54	-> 292
    //   #55	-> 313
    //   #56	-> 319
    //   #59	-> 326
    //   #60	-> 341
    //   #61	-> 356
    //   #62	-> 371
    //   #64	-> 386
    //   #65	-> 390
    //   #66	-> 409
    //   #67	-> 460
    //   #66	-> 488
    //   #72	-> 492
    //   #73	-> 497
    //   #74	-> 506
    //   #75	-> 543
    //   #76	-> 546
    //   #77	-> 572
    //   #78	-> 589
    //   #79	-> 618
    //   #80	-> 633
    //   #81	-> 654
    //   #82	-> 660
    //   #83	-> 667
    //   #86	-> 670
    //   #87	-> 707
    //   #88	-> 738
    //   #91	-> 773
    //   #92	-> 791
    //   #98	-> 812
    //   #99	-> 838
    //   #100	-> 855
    //   #99	-> 886
    //   #101	-> 893
    //   #102	-> 911
    //   #103	-> 943
    //   #104	-> 958
    //   #105	-> 981
    //   #106	-> 993
    //   #107	-> 1001
    //   #108	-> 1035
    //   #111	-> 1051
    //   #112	-> 1084
    //   #113	-> 1099
    //   #114	-> 1122
    //   #115	-> 1134
    //   #116	-> 1142
    //   #117	-> 1176
    //   #119	-> 1192
    //   #125	-> 1195
    //   #128	-> 1198
    //   #129	-> 1203
    //   #131	-> 1211
    //   #132	-> 1215
    //   #133	-> 1234
    //   #134	-> 1285
    //   #133	-> 1314
    //   #137	-> 1318
    //   #138	-> 1331
    //   #139	-> 1346
    //   #140	-> 1369
    //   #141	-> 1381
    //   #142	-> 1389
    //   #143	-> 1423
    //   #148	-> 1439
    //   #150	-> 1449
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   177	14	22	_plr	Lnet/minecraft/world/entity/player/Player;
    //   263	14	22	_plr	Lnet/minecraft/world/entity/player/Player;
    //   313	13	24	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   292	34	23	_player	Lnet/minecraft/world/entity/player/Player;
    //   341	15	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   371	15	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   390	102	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   561	28	22	_player	Lnet/minecraft/world/entity/player/Player;
    //   604	14	22	_plr	Lnet/minecraft/world/entity/player/Player;
    //   654	13	24	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   633	34	23	_player	Lnet/minecraft/world/entity/player/Player;
    //   791	21	22	_setval	Lnet/minecraft/world/item/ItemStack;
    //   827	66	22	_player	Lnet/minecraft/world/entity/player/Player;
    //   1035	13	26	criteria	Ljava/lang/String;
    //   981	70	23	_adv	Lnet/minecraft/advancements/Advancement;
    //   993	58	24	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   958	93	22	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   1176	13	26	criteria	Ljava/lang/String;
    //   1122	70	23	_adv	Lnet/minecraft/advancements/Advancement;
    //   1134	58	24	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   1099	93	22	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   1215	103	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   1423	13	26	criteria	Ljava/lang/String;
    //   1369	70	23	_adv	Lnet/minecraft/advancements/Advancement;
    //   1381	58	24	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   1346	93	22	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   0	1450	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1450	1	x	D
    //   0	1450	3	y	D
    //   0	1450	5	z	D
    //   0	1450	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1441	8	success	Z
    //   12	1438	9	sukuna	Z
    //   15	1435	10	cursed_technique2	D
    //   18	1432	12	level_control	D
    //   21	1429	14	cursed_technique	D
    //   24	1426	16	num1	D
    //   27	1423	18	tick	D
    //   30	1420	20	num2	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DeathPaintingPlayerFinishesUsingItemProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */