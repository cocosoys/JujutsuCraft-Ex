package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;

public class SukunaFingerFoodEatenProcedure {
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
    //   24: iconst_0
    //   25: istore #20
    //   27: iconst_0
    //   28: istore #21
    //   30: iconst_0
    //   31: istore #22
    //   33: aload #7
    //   35: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   38: ldc 'CursedSpirit'
    //   40: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   43: ifeq -> 52
    //   46: iconst_1
    //   47: istore #20
    //   49: goto -> 536
    //   52: aload #7
    //   54: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   57: aconst_null
    //   58: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   61: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   64: dup
    //   65: invokespecial <init> : ()V
    //   68: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   71: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   74: getfield PlayerCurseTechnique : D
    //   77: dstore #10
    //   79: aload #7
    //   81: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   84: aconst_null
    //   85: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   88: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   91: dup
    //   92: invokespecial <init> : ()V
    //   95: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   98: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   101: getfield PlayerCurseTechnique2 : D
    //   104: dstore #18
    //   106: aload #7
    //   108: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   111: aconst_null
    //   112: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   115: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   118: dup
    //   119: invokespecial <init> : ()V
    //   122: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   125: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   128: getfield PlayerCursePowerFormer : D
    //   131: dconst_0
    //   132: dcmpl
    //   133: ifne -> 147
    //   136: iconst_1
    //   137: istore #20
    //   139: ldc2_w 2.0
    //   142: dstore #14
    //   144: goto -> 287
    //   147: dload #10
    //   149: ldc2_w 21.0
    //   152: dcmpl
    //   153: ifeq -> 165
    //   156: dload #18
    //   158: ldc2_w 21.0
    //   161: dcmpl
    //   162: ifne -> 174
    //   165: iconst_1
    //   166: istore #20
    //   168: dconst_1
    //   169: dstore #14
    //   171: goto -> 287
    //   174: aload #7
    //   176: instanceof net/minecraft/world/entity/player/Player
    //   179: ifeq -> 203
    //   182: aload #7
    //   184: checkcast net/minecraft/world/entity/player/Player
    //   187: astore #23
    //   189: aload #23
    //   191: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   194: getfield f_35937_ : Z
    //   197: ifeq -> 203
    //   200: goto -> 272
    //   203: aload #7
    //   205: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   208: aconst_null
    //   209: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   212: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   215: dup
    //   216: invokespecial <init> : ()V
    //   219: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   222: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   225: getfield BodyItem : Lnet/minecraft/world/item/ItemStack;
    //   228: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   231: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SUKUNA_FINGER : Lnet/minecraftforge/registries/RegistryObject;
    //   234: invokevirtual get : ()Ljava/lang/Object;
    //   237: if_acmpeq -> 272
    //   240: dload #10
    //   242: dconst_1
    //   243: dcmpl
    //   244: ifeq -> 272
    //   247: dload #18
    //   249: dconst_1
    //   250: dcmpl
    //   251: ifeq -> 272
    //   254: dload #10
    //   256: ldc2_w 6.0
    //   259: dcmpl
    //   260: ifeq -> 272
    //   263: dload #18
    //   265: ldc2_w 6.0
    //   268: dcmpl
    //   269: ifne -> 281
    //   272: iconst_1
    //   273: istore #20
    //   275: dconst_0
    //   276: dstore #14
    //   278: goto -> 287
    //   281: iconst_0
    //   282: istore #20
    //   284: dconst_0
    //   285: dstore #14
    //   287: iload #20
    //   289: ifne -> 536
    //   292: aload #7
    //   294: instanceof net/minecraft/world/entity/player/Player
    //   297: ifeq -> 321
    //   300: aload #7
    //   302: checkcast net/minecraft/world/entity/player/Player
    //   305: astore #23
    //   307: aload #23
    //   309: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   312: getfield f_35937_ : Z
    //   315: ifeq -> 321
    //   318: goto -> 370
    //   321: aload #7
    //   323: instanceof net/minecraft/world/entity/player/Player
    //   326: ifeq -> 370
    //   329: aload #7
    //   331: checkcast net/minecraft/world/entity/player/Player
    //   334: astore #24
    //   336: new net/minecraft/world/item/ItemStack
    //   339: dup
    //   340: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SUKUNA_FINGER : Lnet/minecraftforge/registries/RegistryObject;
    //   343: invokevirtual get : ()Ljava/lang/Object;
    //   346: checkcast net/minecraft/world/level/ItemLike
    //   349: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   352: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   355: astore #25
    //   357: aload #25
    //   359: iconst_1
    //   360: invokevirtual m_41764_ : (I)V
    //   363: aload #24
    //   365: aload #25
    //   367: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   370: aload #7
    //   372: instanceof net/minecraft/world/entity/LivingEntity
    //   375: ifeq -> 400
    //   378: aload #7
    //   380: checkcast net/minecraft/world/entity/LivingEntity
    //   383: astore #23
    //   385: aload #23
    //   387: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   390: invokevirtual get : ()Ljava/lang/Object;
    //   393: checkcast net/minecraft/world/effect/MobEffect
    //   396: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   399: pop
    //   400: aload #7
    //   402: instanceof net/minecraft/world/entity/LivingEntity
    //   405: ifeq -> 430
    //   408: aload #7
    //   410: checkcast net/minecraft/world/entity/LivingEntity
    //   413: astore #23
    //   415: aload #23
    //   417: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   420: invokevirtual get : ()Ljava/lang/Object;
    //   423: checkcast net/minecraft/world/effect/MobEffect
    //   426: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   429: pop
    //   430: aload #7
    //   432: astore #23
    //   434: aload #23
    //   436: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   439: invokevirtual m_5776_ : ()Z
    //   442: ifne -> 536
    //   445: aload #23
    //   447: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   450: ifnull -> 536
    //   453: aload #23
    //   455: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   458: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   461: new net/minecraft/commands/CommandSourceStack
    //   464: dup
    //   465: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   468: aload #23
    //   470: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   473: aload #23
    //   475: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   478: aload #23
    //   480: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   483: instanceof net/minecraft/server/level/ServerLevel
    //   486: ifeq -> 500
    //   489: aload #23
    //   491: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   494: checkcast net/minecraft/server/level/ServerLevel
    //   497: goto -> 501
    //   500: aconst_null
    //   501: iconst_4
    //   502: aload #23
    //   504: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   507: invokeinterface getString : ()Ljava/lang/String;
    //   512: aload #23
    //   514: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   517: aload #23
    //   519: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   522: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   525: aload #23
    //   527: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   530: ldc 'kill @s'
    //   532: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   535: pop
    //   536: aload #7
    //   538: invokevirtual m_6084_ : ()Z
    //   541: ifeq -> 2550
    //   544: dload #14
    //   546: ldc2_w 2.0
    //   549: dcmpg
    //   550: ifge -> 887
    //   553: aload #7
    //   555: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   558: aconst_null
    //   559: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   562: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   565: dup
    //   566: invokespecial <init> : ()V
    //   569: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   572: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   575: getfield BodyItem : Lnet/minecraft/world/item/ItemStack;
    //   578: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   581: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DEATH_PAINTING : Lnet/minecraftforge/registries/RegistryObject;
    //   584: invokevirtual get : ()Ljava/lang/Object;
    //   587: if_acmpne -> 633
    //   590: aload #7
    //   592: instanceof net/minecraft/world/entity/player/Player
    //   595: ifeq -> 633
    //   598: aload #7
    //   600: checkcast net/minecraft/world/entity/player/Player
    //   603: astore #23
    //   605: aload #23
    //   607: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   610: invokevirtual m_5776_ : ()Z
    //   613: ifne -> 633
    //   616: aload #23
    //   618: ldc 'jujutsu.message.death_painting'
    //   620: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   623: invokevirtual getString : ()Ljava/lang/String;
    //   626: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   629: iconst_0
    //   630: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   633: aload #7
    //   635: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   638: aconst_null
    //   639: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   642: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   645: dup
    //   646: invokespecial <init> : ()V
    //   649: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   652: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   655: getfield BodyItem : Lnet/minecraft/world/item/ItemStack;
    //   658: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   661: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SUKUNA_FINGER : Lnet/minecraftforge/registries/RegistryObject;
    //   664: invokevirtual get : ()Ljava/lang/Object;
    //   667: if_acmpne -> 736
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
    //   695: aload #7
    //   697: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   700: aconst_null
    //   701: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   704: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   707: dup
    //   708: invokespecial <init> : ()V
    //   711: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   714: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   717: getfield BodyItem : Lnet/minecraft/world/item/ItemStack;
    //   720: invokevirtual m_41613_ : ()I
    //   723: iconst_1
    //   724: iadd
    //   725: bipush #20
    //   727: invokestatic min : (II)I
    //   730: invokevirtual m_41764_ : (I)V
    //   733: goto -> 775
    //   736: new net/minecraft/world/item/ItemStack
    //   739: dup
    //   740: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SUKUNA_FINGER : Lnet/minecraftforge/registries/RegistryObject;
    //   743: invokevirtual get : ()Ljava/lang/Object;
    //   746: checkcast net/minecraft/world/level/ItemLike
    //   749: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   752: astore #23
    //   754: aload #7
    //   756: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   759: aconst_null
    //   760: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   763: aload #23
    //   765: aload #7
    //   767: <illegal opcode> accept : (Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   772: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   775: aload #7
    //   777: instanceof net/minecraft/world/entity/player/Player
    //   780: ifeq -> 856
    //   783: aload #7
    //   785: checkcast net/minecraft/world/entity/player/Player
    //   788: astore #23
    //   790: aload #23
    //   792: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   795: invokevirtual m_5776_ : ()Z
    //   798: ifne -> 856
    //   801: aload #23
    //   803: ldc_w 'item.jujutsucraft.sukuna_finger'
    //   806: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   809: invokevirtual getString : ()Ljava/lang/String;
    //   812: aload #7
    //   814: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   817: aconst_null
    //   818: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   821: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   824: dup
    //   825: invokespecial <init> : ()V
    //   828: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   831: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   834: getfield BodyItem : Lnet/minecraft/world/item/ItemStack;
    //   837: invokevirtual m_41613_ : ()I
    //   840: i2f
    //   841: invokestatic round : (F)I
    //   844: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;I)Ljava/lang/String;
    //   849: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   852: iconst_0
    //   853: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   856: aload #7
    //   858: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   861: aconst_null
    //   862: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   865: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   868: dup
    //   869: invokespecial <init> : ()V
    //   872: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   875: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   878: getfield BodyItem : Lnet/minecraft/world/item/ItemStack;
    //   881: invokevirtual m_41613_ : ()I
    //   884: i2d
    //   885: dstore #8
    //   887: dload #8
    //   889: dconst_0
    //   890: dcmpl
    //   891: ifle -> 1399
    //   894: aload #7
    //   896: astore #23
    //   898: aload #23
    //   900: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   903: invokevirtual m_5776_ : ()Z
    //   906: ifne -> 1001
    //   909: aload #23
    //   911: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   914: ifnull -> 1001
    //   917: aload #23
    //   919: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   922: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   925: new net/minecraft/commands/CommandSourceStack
    //   928: dup
    //   929: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   932: aload #23
    //   934: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   937: aload #23
    //   939: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   942: aload #23
    //   944: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   947: instanceof net/minecraft/server/level/ServerLevel
    //   950: ifeq -> 964
    //   953: aload #23
    //   955: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   958: checkcast net/minecraft/server/level/ServerLevel
    //   961: goto -> 965
    //   964: aconst_null
    //   965: iconst_4
    //   966: aload #23
    //   968: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   971: invokeinterface getString : ()Ljava/lang/String;
    //   976: aload #23
    //   978: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   981: aload #23
    //   983: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   986: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   989: aload #23
    //   991: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   994: ldc_w 'advancement revoke @s only jujutsucraft:update'
    //   997: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1000: pop
    //   1001: aload #7
    //   1003: instanceof net/minecraft/server/level/ServerPlayer
    //   1006: ifeq -> 1109
    //   1009: aload #7
    //   1011: checkcast net/minecraft/server/level/ServerPlayer
    //   1014: astore #23
    //   1016: aload #23
    //   1018: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1021: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1024: new net/minecraft/resources/ResourceLocation
    //   1027: dup
    //   1028: ldc_w 'jujutsucraft:update'
    //   1031: invokespecial <init> : (Ljava/lang/String;)V
    //   1034: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1037: astore #24
    //   1039: aload #23
    //   1041: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1044: aload #24
    //   1046: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1049: astore #25
    //   1051: aload #25
    //   1053: invokevirtual m_8193_ : ()Z
    //   1056: ifne -> 1109
    //   1059: aload #25
    //   1061: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   1064: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1069: astore #26
    //   1071: aload #26
    //   1073: invokeinterface hasNext : ()Z
    //   1078: ifeq -> 1109
    //   1081: aload #26
    //   1083: invokeinterface next : ()Ljava/lang/Object;
    //   1088: checkcast java/lang/String
    //   1091: astore #27
    //   1093: aload #23
    //   1095: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1098: aload #24
    //   1100: aload #27
    //   1102: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   1105: pop
    //   1106: goto -> 1071
    //   1109: aload #7
    //   1111: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1114: ldc 'CursedSpirit'
    //   1116: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1119: ifne -> 1347
    //   1122: aload #7
    //   1124: instanceof net/minecraft/world/entity/LivingEntity
    //   1127: ifeq -> 1154
    //   1130: aload #7
    //   1132: checkcast net/minecraft/world/entity/LivingEntity
    //   1135: astore #23
    //   1137: aload #23
    //   1139: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1142: invokevirtual get : ()Ljava/lang/Object;
    //   1145: checkcast net/minecraft/world/effect/MobEffect
    //   1148: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1151: ifne -> 1243
    //   1154: iconst_1
    //   1155: istore #22
    //   1157: aload #7
    //   1159: instanceof net/minecraft/world/entity/LivingEntity
    //   1162: ifeq -> 1229
    //   1165: aload #7
    //   1167: checkcast net/minecraft/world/entity/LivingEntity
    //   1170: astore #25
    //   1172: aload #25
    //   1174: getstatic net/minecraft/world/effect/MobEffects.f_19590_ : Lnet/minecraft/world/effect/MobEffect;
    //   1177: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1180: ifeq -> 1229
    //   1183: aload #7
    //   1185: instanceof net/minecraft/world/entity/LivingEntity
    //   1188: ifeq -> 1223
    //   1191: aload #7
    //   1193: checkcast net/minecraft/world/entity/LivingEntity
    //   1196: astore #24
    //   1198: aload #24
    //   1200: getstatic net/minecraft/world/effect/MobEffects.f_19590_ : Lnet/minecraft/world/effect/MobEffect;
    //   1203: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1206: ifeq -> 1223
    //   1209: aload #24
    //   1211: getstatic net/minecraft/world/effect/MobEffects.f_19590_ : Lnet/minecraft/world/effect/MobEffect;
    //   1214: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1217: invokevirtual m_19564_ : ()I
    //   1220: goto -> 1224
    //   1223: iconst_0
    //   1224: iconst_1
    //   1225: iadd
    //   1226: goto -> 1230
    //   1229: iconst_0
    //   1230: i2d
    //   1231: dstore #12
    //   1233: dload #12
    //   1235: ldc2_w 9.0
    //   1238: invokestatic min : (DD)D
    //   1241: dstore #12
    //   1243: dload #14
    //   1245: ldc2_w 2.0
    //   1248: dcmpl
    //   1249: ifne -> 1263
    //   1252: iconst_0
    //   1253: istore #21
    //   1255: ldc2_w 300.0
    //   1258: dstore #16
    //   1260: goto -> 1399
    //   1263: dload #14
    //   1265: dconst_1
    //   1266: dcmpl
    //   1267: ifne -> 1329
    //   1270: aload #7
    //   1272: instanceof net/minecraft/world/entity/LivingEntity
    //   1275: ifeq -> 1302
    //   1278: aload #7
    //   1280: checkcast net/minecraft/world/entity/LivingEntity
    //   1283: astore #23
    //   1285: aload #23
    //   1287: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1290: invokevirtual get : ()Ljava/lang/Object;
    //   1293: checkcast net/minecraft/world/effect/MobEffect
    //   1296: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1299: ifne -> 1318
    //   1302: dload #8
    //   1304: dconst_1
    //   1305: dcmpl
    //   1306: ifeq -> 1318
    //   1309: dload #12
    //   1311: ldc2_w 9.0
    //   1314: dcmpl
    //   1315: iflt -> 1399
    //   1318: iconst_1
    //   1319: istore #21
    //   1321: ldc2_w 300.0
    //   1324: dstore #16
    //   1326: goto -> 1399
    //   1329: dload #14
    //   1331: dconst_0
    //   1332: dcmpl
    //   1333: ifne -> 1399
    //   1336: iconst_1
    //   1337: istore #21
    //   1339: ldc2_w 1000000.0
    //   1342: dstore #16
    //   1344: goto -> 1399
    //   1347: aload #7
    //   1349: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1352: aconst_null
    //   1353: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1356: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1359: dup
    //   1360: invokespecial <init> : ()V
    //   1363: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1366: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1369: getfield PlayerCursePowerChange : D
    //   1372: ldc2_w 1000.0
    //   1375: dadd
    //   1376: dstore #23
    //   1378: aload #7
    //   1380: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1383: aconst_null
    //   1384: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1387: dload #23
    //   1389: aload #7
    //   1391: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1396: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1399: ldc2_w -300.0
    //   1402: invokestatic random : ()D
    //   1405: dsub
    //   1406: dstore #8
    //   1408: iload #21
    //   1410: ifeq -> 1479
    //   1413: aload_0
    //   1414: instanceof net/minecraft/server/level/ServerLevel
    //   1417: ifeq -> 1479
    //   1420: aload_0
    //   1421: checkcast net/minecraft/server/level/ServerLevel
    //   1424: astore #23
    //   1426: getstatic net/minecraft/world/entity/EntityType.f_20510_ : Lnet/minecraft/world/entity/EntityType;
    //   1429: aload #23
    //   1431: aload #7
    //   1433: invokevirtual m_20185_ : ()D
    //   1436: dload #8
    //   1438: aload #7
    //   1440: invokevirtual m_20189_ : ()D
    //   1443: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1446: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1449: invokevirtual m_262496_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;)Lnet/minecraft/world/entity/Entity;
    //   1452: astore #24
    //   1454: aload #24
    //   1456: ifnull -> 1479
    //   1459: aload #24
    //   1461: aload_0
    //   1462: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1467: invokeinterface m_188501_ : ()F
    //   1472: ldc_w 360.0
    //   1475: fmul
    //   1476: invokevirtual m_146922_ : (F)V
    //   1479: iconst_0
    //   1480: istore #21
    //   1482: new net/minecraft/world/phys/Vec3
    //   1485: dup
    //   1486: aload #7
    //   1488: invokevirtual m_20185_ : ()D
    //   1491: dload #8
    //   1493: aload #7
    //   1495: invokevirtual m_20189_ : ()D
    //   1498: invokespecial <init> : (DDD)V
    //   1501: astore #23
    //   1503: aload_0
    //   1504: ldc net/minecraft/world/entity/Entity
    //   1506: new net/minecraft/world/phys/AABB
    //   1509: dup
    //   1510: aload #23
    //   1512: aload #23
    //   1514: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1517: ldc2_w 0.5
    //   1520: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1523: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1528: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1533: astore #24
    //   1535: aload #24
    //   1537: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1542: astore #25
    //   1544: aload #25
    //   1546: invokeinterface hasNext : ()Z
    //   1551: ifeq -> 1713
    //   1554: aload #25
    //   1556: invokeinterface next : ()Ljava/lang/Object;
    //   1561: checkcast net/minecraft/world/entity/Entity
    //   1564: astore #26
    //   1566: aload #26
    //   1568: instanceof net/minecraft/world/entity/animal/Pig
    //   1571: ifeq -> 1710
    //   1574: aload #26
    //   1576: invokevirtual m_6084_ : ()Z
    //   1579: ifeq -> 1710
    //   1582: iconst_1
    //   1583: istore #21
    //   1585: aload #26
    //   1587: astore #27
    //   1589: aload #27
    //   1591: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1594: invokevirtual m_5776_ : ()Z
    //   1597: ifne -> 1691
    //   1600: aload #27
    //   1602: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1605: ifnull -> 1691
    //   1608: aload #27
    //   1610: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1613: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1616: new net/minecraft/commands/CommandSourceStack
    //   1619: dup
    //   1620: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1623: aload #27
    //   1625: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1628: aload #27
    //   1630: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1633: aload #27
    //   1635: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1638: instanceof net/minecraft/server/level/ServerLevel
    //   1641: ifeq -> 1655
    //   1644: aload #27
    //   1646: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1649: checkcast net/minecraft/server/level/ServerLevel
    //   1652: goto -> 1656
    //   1655: aconst_null
    //   1656: iconst_4
    //   1657: aload #27
    //   1659: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1662: invokeinterface getString : ()Ljava/lang/String;
    //   1667: aload #27
    //   1669: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1672: aload #27
    //   1674: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1677: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1680: aload #27
    //   1682: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1685: ldc 'kill @s'
    //   1687: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1690: pop
    //   1691: aload #26
    //   1693: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1696: invokevirtual m_5776_ : ()Z
    //   1699: ifne -> 1713
    //   1702: aload #26
    //   1704: invokevirtual m_146870_ : ()V
    //   1707: goto -> 1713
    //   1710: goto -> 1544
    //   1713: iload #21
    //   1715: ifeq -> 1964
    //   1718: aload #7
    //   1720: instanceof net/minecraft/world/entity/LivingEntity
    //   1723: ifeq -> 1742
    //   1726: aload #7
    //   1728: checkcast net/minecraft/world/entity/LivingEntity
    //   1731: astore #23
    //   1733: aload #23
    //   1735: getstatic net/minecraft/world/effect/MobEffects.f_19590_ : Lnet/minecraft/world/effect/MobEffect;
    //   1738: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1741: pop
    //   1742: aload #7
    //   1744: astore #23
    //   1746: aload #23
    //   1748: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1751: invokevirtual m_5776_ : ()Z
    //   1754: ifne -> 1964
    //   1757: aload #23
    //   1759: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1762: ifnull -> 1964
    //   1765: aload #23
    //   1767: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1770: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1773: new net/minecraft/commands/CommandSourceStack
    //   1776: dup
    //   1777: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1780: aload #23
    //   1782: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1785: aload #23
    //   1787: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1790: aload #23
    //   1792: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1795: instanceof net/minecraft/server/level/ServerLevel
    //   1798: ifeq -> 1812
    //   1801: aload #23
    //   1803: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1806: checkcast net/minecraft/server/level/ServerLevel
    //   1809: goto -> 1813
    //   1812: aconst_null
    //   1813: iconst_4
    //   1814: aload #23
    //   1816: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1819: invokeinterface getString : ()Ljava/lang/String;
    //   1824: aload #23
    //   1826: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1829: aload #23
    //   1831: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1834: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1837: aload #23
    //   1839: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1842: dload #16
    //   1844: ldc2_w 10000.0
    //   1847: dcmpl
    //   1848: ifle -> 1857
    //   1851: ldc_w 'infinite'
    //   1854: goto -> 1932
    //   1857: dload #16
    //   1859: aload #7
    //   1861: instanceof net/minecraft/world/entity/LivingEntity
    //   1864: ifeq -> 1911
    //   1867: aload #7
    //   1869: checkcast net/minecraft/world/entity/LivingEntity
    //   1872: astore #24
    //   1874: aload #24
    //   1876: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1879: invokevirtual get : ()Ljava/lang/Object;
    //   1882: checkcast net/minecraft/world/effect/MobEffect
    //   1885: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1888: ifeq -> 1911
    //   1891: aload #24
    //   1893: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1896: invokevirtual get : ()Ljava/lang/Object;
    //   1899: checkcast net/minecraft/world/effect/MobEffect
    //   1902: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1905: invokevirtual m_19564_ : ()I
    //   1908: goto -> 1912
    //   1911: iconst_0
    //   1912: bipush #20
    //   1914: idiv
    //   1915: i2d
    //   1916: invokestatic floor : (D)D
    //   1919: invokestatic round : (D)J
    //   1922: l2d
    //   1923: invokestatic max : (DD)D
    //   1926: invokestatic round : (D)J
    //   1929: invokestatic valueOf : (J)Ljava/lang/Long;
    //   1932: invokestatic valueOf : (Ljava/lang/Object;)Ljava/lang/String;
    //   1935: aload #7
    //   1937: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1940: dconst_1
    //   1941: invokestatic max : (DD)D
    //   1944: ldc2_w 20.0
    //   1947: invokestatic min : (DD)D
    //   1950: dconst_1
    //   1951: dsub
    //   1952: invokestatic round : (D)J
    //   1955: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;J)Ljava/lang/String;
    //   1960: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1963: pop
    //   1964: iload #22
    //   1966: ifeq -> 2035
    //   1969: aload_0
    //   1970: instanceof net/minecraft/server/level/ServerLevel
    //   1973: ifeq -> 2035
    //   1976: aload_0
    //   1977: checkcast net/minecraft/server/level/ServerLevel
    //   1980: astore #23
    //   1982: getstatic net/minecraft/world/entity/EntityType.f_20557_ : Lnet/minecraft/world/entity/EntityType;
    //   1985: aload #23
    //   1987: aload #7
    //   1989: invokevirtual m_20185_ : ()D
    //   1992: dload #8
    //   1994: aload #7
    //   1996: invokevirtual m_20189_ : ()D
    //   1999: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2002: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   2005: invokevirtual m_262496_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;)Lnet/minecraft/world/entity/Entity;
    //   2008: astore #24
    //   2010: aload #24
    //   2012: ifnull -> 2035
    //   2015: aload #24
    //   2017: aload_0
    //   2018: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   2023: invokeinterface m_188501_ : ()F
    //   2028: ldc_w 360.0
    //   2031: fmul
    //   2032: invokevirtual m_146922_ : (F)V
    //   2035: iconst_0
    //   2036: istore #22
    //   2038: new net/minecraft/world/phys/Vec3
    //   2041: dup
    //   2042: aload #7
    //   2044: invokevirtual m_20185_ : ()D
    //   2047: dload #8
    //   2049: aload #7
    //   2051: invokevirtual m_20189_ : ()D
    //   2054: invokespecial <init> : (DDD)V
    //   2057: astore #23
    //   2059: aload_0
    //   2060: ldc net/minecraft/world/entity/Entity
    //   2062: new net/minecraft/world/phys/AABB
    //   2065: dup
    //   2066: aload #23
    //   2068: aload #23
    //   2070: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   2073: ldc2_w 0.5
    //   2076: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   2079: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   2084: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   2089: astore #24
    //   2091: aload #24
    //   2093: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2098: astore #25
    //   2100: aload #25
    //   2102: invokeinterface hasNext : ()Z
    //   2107: ifeq -> 2269
    //   2110: aload #25
    //   2112: invokeinterface next : ()Ljava/lang/Object;
    //   2117: checkcast net/minecraft/world/entity/Entity
    //   2120: astore #26
    //   2122: aload #26
    //   2124: instanceof net/minecraft/world/entity/animal/Cow
    //   2127: ifeq -> 2266
    //   2130: aload #26
    //   2132: invokevirtual m_6084_ : ()Z
    //   2135: ifeq -> 2266
    //   2138: iconst_1
    //   2139: istore #22
    //   2141: aload #26
    //   2143: astore #27
    //   2145: aload #27
    //   2147: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2150: invokevirtual m_5776_ : ()Z
    //   2153: ifne -> 2247
    //   2156: aload #27
    //   2158: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2161: ifnull -> 2247
    //   2164: aload #27
    //   2166: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2169: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2172: new net/minecraft/commands/CommandSourceStack
    //   2175: dup
    //   2176: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2179: aload #27
    //   2181: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2184: aload #27
    //   2186: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2189: aload #27
    //   2191: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2194: instanceof net/minecraft/server/level/ServerLevel
    //   2197: ifeq -> 2211
    //   2200: aload #27
    //   2202: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2205: checkcast net/minecraft/server/level/ServerLevel
    //   2208: goto -> 2212
    //   2211: aconst_null
    //   2212: iconst_4
    //   2213: aload #27
    //   2215: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2218: invokeinterface getString : ()Ljava/lang/String;
    //   2223: aload #27
    //   2225: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2228: aload #27
    //   2230: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2233: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2236: aload #27
    //   2238: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2241: ldc 'kill @s'
    //   2243: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2246: pop
    //   2247: aload #26
    //   2249: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2252: invokevirtual m_5776_ : ()Z
    //   2255: ifne -> 2269
    //   2258: aload #26
    //   2260: invokevirtual m_146870_ : ()V
    //   2263: goto -> 2269
    //   2266: goto -> 2100
    //   2269: iload #22
    //   2271: ifeq -> 2388
    //   2274: aload #7
    //   2276: astore #23
    //   2278: aload #23
    //   2280: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2283: invokevirtual m_5776_ : ()Z
    //   2286: ifne -> 2388
    //   2289: aload #23
    //   2291: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2294: ifnull -> 2388
    //   2297: aload #23
    //   2299: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2302: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2305: new net/minecraft/commands/CommandSourceStack
    //   2308: dup
    //   2309: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2312: aload #23
    //   2314: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2317: aload #23
    //   2319: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2322: aload #23
    //   2324: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2327: instanceof net/minecraft/server/level/ServerLevel
    //   2330: ifeq -> 2344
    //   2333: aload #23
    //   2335: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2338: checkcast net/minecraft/server/level/ServerLevel
    //   2341: goto -> 2345
    //   2344: aconst_null
    //   2345: iconst_4
    //   2346: aload #23
    //   2348: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2351: invokeinterface getString : ()Ljava/lang/String;
    //   2356: aload #23
    //   2358: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2361: aload #23
    //   2363: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2366: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2369: aload #23
    //   2371: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2374: dload #12
    //   2376: invokestatic round : (D)J
    //   2379: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   2384: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2387: pop
    //   2388: aload #7
    //   2390: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2393: ldc 'CursedSpirit'
    //   2395: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2398: ifne -> 2540
    //   2401: aload #7
    //   2403: instanceof net/minecraft/server/level/ServerPlayer
    //   2406: ifeq -> 2509
    //   2409: aload #7
    //   2411: checkcast net/minecraft/server/level/ServerPlayer
    //   2414: astore #23
    //   2416: aload #23
    //   2418: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2421: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2424: new net/minecraft/resources/ResourceLocation
    //   2427: dup
    //   2428: ldc_w 'jujutsucraft:observation_of_the_soul'
    //   2431: invokespecial <init> : (Ljava/lang/String;)V
    //   2434: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2437: astore #24
    //   2439: aload #23
    //   2441: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2444: aload #24
    //   2446: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2449: astore #25
    //   2451: aload #25
    //   2453: invokevirtual m_8193_ : ()Z
    //   2456: ifne -> 2509
    //   2459: aload #25
    //   2461: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   2464: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2469: astore #26
    //   2471: aload #26
    //   2473: invokeinterface hasNext : ()Z
    //   2478: ifeq -> 2509
    //   2481: aload #26
    //   2483: invokeinterface next : ()Ljava/lang/Object;
    //   2488: checkcast java/lang/String
    //   2491: astore #27
    //   2493: aload #23
    //   2495: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2498: aload #24
    //   2500: aload #27
    //   2502: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   2505: pop
    //   2506: goto -> 2471
    //   2509: dload #14
    //   2511: dconst_0
    //   2512: dcmpl
    //   2513: ifne -> 2540
    //   2516: iconst_1
    //   2517: istore #23
    //   2519: aload #7
    //   2521: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   2524: aconst_null
    //   2525: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   2528: iload #23
    //   2530: aload #7
    //   2532: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   2537: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   2540: aload_0
    //   2541: dload_1
    //   2542: dload_3
    //   2543: dload #5
    //   2545: aload #7
    //   2547: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2550: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #35	-> 0
    //   #36	-> 5
    //   #37	-> 6
    //   #38	-> 9
    //   #39	-> 12
    //   #40	-> 15
    //   #41	-> 18
    //   #42	-> 21
    //   #43	-> 24
    //   #44	-> 27
    //   #45	-> 30
    //   #46	-> 33
    //   #47	-> 46
    //   #49	-> 52
    //   #50	-> 79
    //   #51	-> 106
    //   #52	-> 136
    //   #53	-> 139
    //   #54	-> 147
    //   #55	-> 165
    //   #56	-> 168
    //   #57	-> 174
    //   #58	-> 209
    //   #60	-> 272
    //   #61	-> 275
    //   #63	-> 281
    //   #64	-> 284
    //   #66	-> 287
    //   #67	-> 292
    //   #68	-> 321
    //   #69	-> 336
    //   #70	-> 357
    //   #71	-> 363
    //   #74	-> 370
    //   #75	-> 385
    //   #76	-> 400
    //   #77	-> 415
    //   #79	-> 430
    //   #80	-> 434
    //   #81	-> 453
    //   #82	-> 504
    //   #81	-> 532
    //   #87	-> 536
    //   #88	-> 544
    //   #89	-> 553
    //   #90	-> 590
    //   #91	-> 616
    //   #93	-> 633
    //   #94	-> 670
    //   #95	-> 701
    //   #98	-> 736
    //   #99	-> 754
    //   #105	-> 775
    //   #106	-> 801
    //   #107	-> 818
    //   #106	-> 849
    //   #108	-> 856
    //   #110	-> 887
    //   #112	-> 894
    //   #113	-> 898
    //   #114	-> 917
    //   #115	-> 968
    //   #114	-> 997
    //   #118	-> 1001
    //   #119	-> 1016
    //   #120	-> 1039
    //   #121	-> 1051
    //   #122	-> 1059
    //   #123	-> 1093
    //   #126	-> 1109
    //   #127	-> 1122
    //   #128	-> 1154
    //   #129	-> 1157
    //   #130	-> 1183
    //   #131	-> 1229
    //   #132	-> 1233
    //   #134	-> 1243
    //   #135	-> 1252
    //   #136	-> 1255
    //   #137	-> 1263
    //   #138	-> 1270
    //   #139	-> 1318
    //   #140	-> 1321
    //   #142	-> 1329
    //   #143	-> 1336
    //   #144	-> 1339
    //   #148	-> 1347
    //   #149	-> 1378
    //   #156	-> 1399
    //   #157	-> 1408
    //   #158	-> 1413
    //   #159	-> 1426
    //   #160	-> 1454
    //   #161	-> 1459
    //   #165	-> 1479
    //   #167	-> 1482
    //   #168	-> 1503
    //   #169	-> 1535
    //   #170	-> 1566
    //   #171	-> 1574
    //   #172	-> 1582
    //   #174	-> 1585
    //   #175	-> 1589
    //   #176	-> 1608
    //   #177	-> 1659
    //   #176	-> 1687
    //   #180	-> 1691
    //   #181	-> 1702
    //   #185	-> 1710
    //   #187	-> 1713
    //   #188	-> 1718
    //   #189	-> 1733
    //   #191	-> 1742
    //   #192	-> 1746
    //   #193	-> 1765
    //   #195	-> 1782
    //   #196	-> 1826
    //   #197	-> 1842
    //   #198	-> 1851
    //   #199	-> 1857
    //   #200	-> 1859
    //   #199	-> 1916
    //   #202	-> 1937
    //   #194	-> 1960
    //   #206	-> 1964
    //   #207	-> 1969
    //   #208	-> 1982
    //   #209	-> 2010
    //   #210	-> 2015
    //   #214	-> 2035
    //   #216	-> 2038
    //   #217	-> 2059
    //   #218	-> 2091
    //   #219	-> 2122
    //   #220	-> 2130
    //   #221	-> 2138
    //   #223	-> 2141
    //   #224	-> 2145
    //   #225	-> 2164
    //   #226	-> 2215
    //   #225	-> 2243
    //   #229	-> 2247
    //   #230	-> 2258
    //   #234	-> 2266
    //   #236	-> 2269
    //   #238	-> 2274
    //   #239	-> 2278
    //   #240	-> 2297
    //   #241	-> 2348
    //   #240	-> 2384
    //   #245	-> 2388
    //   #246	-> 2401
    //   #247	-> 2416
    //   #248	-> 2439
    //   #249	-> 2451
    //   #250	-> 2459
    //   #251	-> 2493
    //   #254	-> 2509
    //   #256	-> 2516
    //   #257	-> 2519
    //   #264	-> 2540
    //   #266	-> 2550
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   189	14	23	_plr	Lnet/minecraft/world/entity/player/Player;
    //   307	14	23	_plr	Lnet/minecraft/world/entity/player/Player;
    //   357	13	25	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   336	34	24	_player	Lnet/minecraft/world/entity/player/Player;
    //   385	15	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   415	15	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   434	102	23	_ent	Lnet/minecraft/world/entity/Entity;
    //   605	28	23	_player	Lnet/minecraft/world/entity/player/Player;
    //   754	21	23	_setval	Lnet/minecraft/world/item/ItemStack;
    //   790	66	23	_player	Lnet/minecraft/world/entity/player/Player;
    //   898	103	23	_ent	Lnet/minecraft/world/entity/Entity;
    //   1093	13	27	criteria	Ljava/lang/String;
    //   1039	70	24	_adv	Lnet/minecraft/advancements/Advancement;
    //   1051	58	25	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   1016	93	23	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   1137	17	23	_livEnt22	Lnet/minecraft/world/entity/LivingEntity;
    //   1198	25	24	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1172	57	25	_livEnt23	Lnet/minecraft/world/entity/LivingEntity;
    //   1285	17	23	_livEnt25	Lnet/minecraft/world/entity/LivingEntity;
    //   1378	21	23	_setval	D
    //   1454	25	24	entityToSpawn	Lnet/minecraft/world/entity/Entity;
    //   1426	53	23	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1589	102	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   1566	144	26	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1503	210	23	_center	Lnet/minecraft/world/phys/Vec3;
    //   1535	178	24	_entfound	Ljava/util/List;
    //   1733	9	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1874	37	24	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1746	218	23	_ent	Lnet/minecraft/world/entity/Entity;
    //   2010	25	24	entityToSpawn	Lnet/minecraft/world/entity/Entity;
    //   1982	53	23	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2145	102	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   2122	144	26	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   2059	210	23	_center	Lnet/minecraft/world/phys/Vec3;
    //   2091	178	24	_entfound	Ljava/util/List;
    //   2278	110	23	_ent	Lnet/minecraft/world/entity/Entity;
    //   2493	13	27	criteria	Ljava/lang/String;
    //   2439	70	24	_adv	Lnet/minecraft/advancements/Advancement;
    //   2451	58	25	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   2416	93	23	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   2519	21	23	_setval	Z
    //   0	2551	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2551	1	x	D
    //   0	2551	3	y	D
    //   0	2551	5	z	D
    //   0	2551	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2542	8	num1	D
    //   12	2539	10	cursed_technique	D
    //   15	2536	12	num2	D
    //   18	2533	14	level_control	D
    //   21	2530	16	tick	D
    //   24	2527	18	cursed_technique2	D
    //   27	2524	20	success	Z
    //   30	2521	21	sukuna	Z
    //   33	2518	22	logic_unluck	Z
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1535	178	24	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
    //   2091	178	24	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SukunaFingerFoodEatenProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */