package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class Test2Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: iconst_0
    //   13: istore #10
    //   15: ldc ''
    //   17: astore #11
    //   19: ldc ''
    //   21: astore #12
    //   23: ldc ''
    //   25: astore #13
    //   27: dconst_0
    //   28: dstore #14
    //   30: dconst_0
    //   31: dstore #16
    //   33: dconst_0
    //   34: dstore #18
    //   36: dconst_0
    //   37: dstore #20
    //   39: dconst_0
    //   40: dstore #22
    //   42: dconst_0
    //   43: dstore #24
    //   45: dconst_0
    //   46: dstore #26
    //   48: dconst_0
    //   49: dstore #28
    //   51: dconst_0
    //   52: dstore #30
    //   54: dconst_0
    //   55: dstore #32
    //   57: dconst_0
    //   58: dstore #34
    //   60: dconst_0
    //   61: dstore #36
    //   63: dconst_0
    //   64: dstore #38
    //   66: dconst_0
    //   67: dstore #40
    //   69: dconst_0
    //   70: dstore #42
    //   72: dconst_0
    //   73: dstore #44
    //   75: dconst_0
    //   76: dstore #46
    //   78: aload #7
    //   80: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   83: ldc 'data_cursed_spirit_manipulation1'
    //   85: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   88: dconst_0
    //   89: dcmpl
    //   90: ifeq -> 119
    //   93: aload #7
    //   95: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   98: invokevirtual m_46472_ : ()Lnet/minecraft/resources/ResourceKey;
    //   101: getstatic net/minecraft/core/registries/Registries.f_256858_ : Lnet/minecraft/resources/ResourceKey;
    //   104: new net/minecraft/resources/ResourceLocation
    //   107: dup
    //   108: ldc 'jujutsucraft:cursed_spirit_manipulation_dimension'
    //   110: invokespecial <init> : (Ljava/lang/String;)V
    //   113: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
    //   116: if_acmpne -> 133
    //   119: aload #7
    //   121: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   124: ldc 'skill'
    //   126: dconst_0
    //   127: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   130: goto -> 3058
    //   133: aload #7
    //   135: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   138: ldc 'cnt1'
    //   140: aload #7
    //   142: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   145: ldc 'cnt1'
    //   147: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   150: dconst_1
    //   151: dadd
    //   152: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   155: aload #7
    //   157: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   160: ldc 'cnt1'
    //   162: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   165: dconst_0
    //   166: dcmpl
    //   167: ifle -> 3058
    //   170: aload #7
    //   172: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   175: ldc 'cnt1'
    //   177: dconst_0
    //   178: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   181: aload #7
    //   183: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   186: ldc 'friend_num'
    //   188: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   191: dconst_0
    //   192: dcmpl
    //   193: ifne -> 209
    //   196: aload #7
    //   198: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   201: ldc 'friend_num'
    //   203: invokestatic random : ()D
    //   206: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   209: dconst_0
    //   210: dstore #18
    //   212: dconst_0
    //   213: dstore #20
    //   215: aload #7
    //   217: astore #48
    //   219: aload #48
    //   221: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   224: invokevirtual m_5776_ : ()Z
    //   227: ifne -> 344
    //   230: aload #48
    //   232: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   235: ifnull -> 344
    //   238: aload #48
    //   240: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   243: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   246: new net/minecraft/commands/CommandSourceStack
    //   249: dup
    //   250: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   253: aload #48
    //   255: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   258: aload #48
    //   260: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   263: aload #48
    //   265: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   268: instanceof net/minecraft/server/level/ServerLevel
    //   271: ifeq -> 285
    //   274: aload #48
    //   276: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   279: checkcast net/minecraft/server/level/ServerLevel
    //   282: goto -> 286
    //   285: aconst_null
    //   286: iconst_4
    //   287: aload #48
    //   289: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   292: invokeinterface getString : ()Ljava/lang/String;
    //   297: aload #48
    //   299: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   302: aload #48
    //   304: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   307: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   310: aload #48
    //   312: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   315: dload #18
    //   317: invokestatic round : (D)J
    //   320: dload #20
    //   322: invokestatic round : (D)J
    //   325: dload #18
    //   327: invokestatic round : (D)J
    //   330: dload #20
    //   332: invokestatic round : (D)J
    //   335: <illegal opcode> makeConcatWithConstants : (JJJJ)Ljava/lang/String;
    //   340: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   343: pop
    //   344: aload #7
    //   346: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   349: invokevirtual m_46472_ : ()Lnet/minecraft/resources/ResourceKey;
    //   352: invokestatic valueOf : (Ljava/lang/Object;)Ljava/lang/String;
    //   355: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   360: ldc 'ResourceKey[minecraft:dimension / '
    //   362: ldc ''
    //   364: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
    //   367: ldc ']'
    //   369: ldc ''
    //   371: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
    //   374: astore #13
    //   376: aload #7
    //   378: instanceof net/minecraft/world/entity/player/Player
    //   381: istore #8
    //   383: aload #7
    //   385: invokevirtual m_146908_ : ()F
    //   388: f2d
    //   389: dstore #24
    //   391: aload #7
    //   393: invokevirtual m_146909_ : ()F
    //   396: f2d
    //   397: dstore #34
    //   399: dconst_0
    //   400: dstore #28
    //   402: aload #7
    //   404: astore #48
    //   406: aload #48
    //   408: dload #24
    //   410: invokestatic random : ()D
    //   413: ldc2_w 0.5
    //   416: dsub
    //   417: ldc2_w 45.0
    //   420: dmul
    //   421: dadd
    //   422: d2f
    //   423: invokevirtual m_146922_ : (F)V
    //   426: aload #48
    //   428: dload #34
    //   430: dconst_0
    //   431: invokestatic min : (DD)D
    //   434: d2f
    //   435: invokevirtual m_146926_ : (F)V
    //   438: aload #48
    //   440: aload #48
    //   442: invokevirtual m_146908_ : ()F
    //   445: invokevirtual m_5618_ : (F)V
    //   448: aload #48
    //   450: aload #48
    //   452: invokevirtual m_146908_ : ()F
    //   455: invokevirtual m_5616_ : (F)V
    //   458: aload #48
    //   460: aload #48
    //   462: invokevirtual m_146908_ : ()F
    //   465: putfield f_19859_ : F
    //   468: aload #48
    //   470: aload #48
    //   472: invokevirtual m_146909_ : ()F
    //   475: putfield f_19860_ : F
    //   478: aload #48
    //   480: instanceof net/minecraft/world/entity/LivingEntity
    //   483: ifeq -> 513
    //   486: aload #48
    //   488: checkcast net/minecraft/world/entity/LivingEntity
    //   491: astore #49
    //   493: aload #49
    //   495: aload #49
    //   497: invokevirtual m_146908_ : ()F
    //   500: putfield f_20884_ : F
    //   503: aload #49
    //   505: aload #49
    //   507: invokevirtual m_146908_ : ()F
    //   510: putfield f_20886_ : F
    //   513: aload #7
    //   515: invokevirtual m_6144_ : ()Z
    //   518: ifeq -> 701
    //   521: aload #7
    //   523: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   526: new net/minecraft/world/level/ClipContext
    //   529: dup
    //   530: aload #7
    //   532: fconst_1
    //   533: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   536: aload #7
    //   538: fconst_1
    //   539: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   542: aload #7
    //   544: fconst_1
    //   545: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   548: ldc2_w -5.0
    //   551: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   554: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   557: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   560: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   563: aload #7
    //   565: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   568: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   571: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   574: invokevirtual m_123341_ : ()I
    //   577: i2d
    //   578: dstore #26
    //   580: aload #7
    //   582: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   585: new net/minecraft/world/level/ClipContext
    //   588: dup
    //   589: aload #7
    //   591: fconst_1
    //   592: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   595: aload #7
    //   597: fconst_1
    //   598: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   601: aload #7
    //   603: fconst_1
    //   604: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   607: ldc2_w -5.0
    //   610: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   613: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   616: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   619: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   622: aload #7
    //   624: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   627: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   630: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   633: invokevirtual m_123342_ : ()I
    //   636: i2d
    //   637: dstore #30
    //   639: aload #7
    //   641: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   644: new net/minecraft/world/level/ClipContext
    //   647: dup
    //   648: aload #7
    //   650: fconst_1
    //   651: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   654: aload #7
    //   656: fconst_1
    //   657: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   660: aload #7
    //   662: fconst_1
    //   663: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   666: ldc2_w -5.0
    //   669: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   672: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   675: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   678: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   681: aload #7
    //   683: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   686: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   689: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   692: invokevirtual m_123343_ : ()I
    //   695: i2d
    //   696: dstore #22
    //   698: goto -> 878
    //   701: aload #7
    //   703: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   706: new net/minecraft/world/level/ClipContext
    //   709: dup
    //   710: aload #7
    //   712: fconst_1
    //   713: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   716: aload #7
    //   718: fconst_1
    //   719: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   722: aload #7
    //   724: fconst_1
    //   725: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   728: ldc2_w 5.0
    //   731: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   734: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   737: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   740: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   743: aload #7
    //   745: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   748: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   751: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   754: invokevirtual m_123341_ : ()I
    //   757: i2d
    //   758: dstore #26
    //   760: aload #7
    //   762: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   765: new net/minecraft/world/level/ClipContext
    //   768: dup
    //   769: aload #7
    //   771: fconst_1
    //   772: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   775: aload #7
    //   777: fconst_1
    //   778: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   781: aload #7
    //   783: fconst_1
    //   784: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   787: ldc2_w 5.0
    //   790: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   793: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   796: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   799: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   802: aload #7
    //   804: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   807: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   810: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   813: invokevirtual m_123342_ : ()I
    //   816: i2d
    //   817: dstore #30
    //   819: aload #7
    //   821: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   824: new net/minecraft/world/level/ClipContext
    //   827: dup
    //   828: aload #7
    //   830: fconst_1
    //   831: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   834: aload #7
    //   836: fconst_1
    //   837: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   840: aload #7
    //   842: fconst_1
    //   843: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   846: ldc2_w 5.0
    //   849: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   852: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   855: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   858: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   861: aload #7
    //   863: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   866: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   869: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   872: invokevirtual m_123343_ : ()I
    //   875: i2d
    //   876: dstore #22
    //   878: ldc2_w 6.5
    //   881: dstore #40
    //   883: iconst_0
    //   884: istore #48
    //   886: iload #48
    //   888: sipush #10000
    //   891: if_icmpge -> 2963
    //   894: dload #28
    //   896: dconst_1
    //   897: dadd
    //   898: dstore #28
    //   900: dload #28
    //   902: invokestatic round : (D)J
    //   905: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   910: astore #12
    //   912: dconst_0
    //   913: dstore #14
    //   915: aload #7
    //   917: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   920: aload #12
    //   922: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   925: dconst_0
    //   926: dcmpl
    //   927: ifne -> 933
    //   930: goto -> 2963
    //   933: aload #7
    //   935: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   938: aconst_null
    //   939: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   942: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   945: dup
    //   946: invokespecial <init> : ()V
    //   949: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   952: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   955: getfield PlayerSelectCurseTechniqueName : Ljava/lang/String;
    //   958: aload #7
    //   960: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   963: aload #12
    //   965: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   970: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   973: aload #7
    //   975: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   978: aload #12
    //   980: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   985: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   988: invokestatic round : (D)J
    //   991: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;J)Ljava/lang/String;
    //   996: invokevirtual equals : (Ljava/lang/Object;)Z
    //   999: ifeq -> 2957
    //   1002: aload #7
    //   1004: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1007: aload #12
    //   1009: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1012: dstore #36
    //   1014: iconst_0
    //   1015: istore #10
    //   1017: iconst_0
    //   1018: istore #9
    //   1020: aload #7
    //   1022: instanceof net/minecraft/world/entity/LivingEntity
    //   1025: ifeq -> 1092
    //   1028: aload #7
    //   1030: checkcast net/minecraft/world/entity/LivingEntity
    //   1033: astore #50
    //   1035: aload #50
    //   1037: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1040: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1043: ifeq -> 1092
    //   1046: aload #7
    //   1048: instanceof net/minecraft/world/entity/LivingEntity
    //   1051: ifeq -> 1086
    //   1054: aload #7
    //   1056: checkcast net/minecraft/world/entity/LivingEntity
    //   1059: astore #49
    //   1061: aload #49
    //   1063: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1066: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1069: ifeq -> 1086
    //   1072: aload #49
    //   1074: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1077: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1080: invokevirtual m_19564_ : ()I
    //   1083: goto -> 1087
    //   1086: iconst_0
    //   1087: iconst_1
    //   1088: iadd
    //   1089: goto -> 1093
    //   1092: iconst_0
    //   1093: i2d
    //   1094: dstore #32
    //   1096: aload_0
    //   1097: instanceof net/minecraft/server/level/ServerLevel
    //   1100: ifeq -> 2677
    //   1103: aload_0
    //   1104: checkcast net/minecraft/server/level/ServerLevel
    //   1107: astore #49
    //   1109: aload_0
    //   1110: astore #50
    //   1112: aload #49
    //   1114: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1117: getstatic net/minecraft/core/registries/Registries.f_256858_ : Lnet/minecraft/resources/ResourceKey;
    //   1120: new net/minecraft/resources/ResourceLocation
    //   1123: dup
    //   1124: ldc 'jujutsucraft:cursed_spirit_manipulation_dimension'
    //   1126: invokespecial <init> : (Ljava/lang/String;)V
    //   1129: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
    //   1132: invokevirtual m_129880_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/server/level/ServerLevel;
    //   1135: astore_0
    //   1136: aload_0
    //   1137: ifnull -> 2674
    //   1140: new net/minecraft/world/phys/Vec3
    //   1143: dup
    //   1144: dload #18
    //   1146: dload #36
    //   1148: dload #20
    //   1150: invokespecial <init> : (DDD)V
    //   1153: astore #51
    //   1155: aload_0
    //   1156: ldc net/minecraft/world/entity/Entity
    //   1158: new net/minecraft/world/phys/AABB
    //   1161: dup
    //   1162: aload #51
    //   1164: aload #51
    //   1166: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1169: ldc2_w 0.5
    //   1172: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1175: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1180: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1185: astore #52
    //   1187: aload #52
    //   1189: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1194: astore #53
    //   1196: aload #53
    //   1198: invokeinterface hasNext : ()Z
    //   1203: ifeq -> 2674
    //   1206: aload #53
    //   1208: invokeinterface next : ()Ljava/lang/Object;
    //   1213: checkcast net/minecraft/world/entity/Entity
    //   1216: astore #54
    //   1218: aload #7
    //   1220: aload #54
    //   1222: if_acmpeq -> 2671
    //   1225: aload #7
    //   1227: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1230: aload #12
    //   1232: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   1237: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1240: aload #54
    //   1242: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1245: invokeinterface getString : ()Ljava/lang/String;
    //   1250: invokevirtual equals : (Ljava/lang/Object;)Z
    //   1253: ifeq -> 2671
    //   1256: aload #54
    //   1258: invokevirtual m_6084_ : ()Z
    //   1261: ifeq -> 2671
    //   1264: aload #7
    //   1266: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1269: ldc 'friend_num'
    //   1271: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1274: aload #54
    //   1276: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1279: ldc_w 'friend_num_worker'
    //   1282: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1285: dcmpl
    //   1286: ifne -> 2671
    //   1289: iload #10
    //   1291: ifne -> 2639
    //   1294: iconst_1
    //   1295: istore #10
    //   1297: aload #7
    //   1299: instanceof net/minecraft/world/entity/LivingEntity
    //   1302: ifeq -> 1532
    //   1305: aload #7
    //   1307: checkcast net/minecraft/world/entity/LivingEntity
    //   1310: astore #55
    //   1312: aload #55
    //   1314: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1317: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1320: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1323: ifeq -> 1532
    //   1326: aload #54
    //   1328: instanceof net/minecraft/world/entity/LivingEntity
    //   1331: ifeq -> 1398
    //   1334: aload #54
    //   1336: checkcast net/minecraft/world/entity/LivingEntity
    //   1339: astore #57
    //   1341: aload #57
    //   1343: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1346: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1349: ifeq -> 1398
    //   1352: aload #54
    //   1354: instanceof net/minecraft/world/entity/LivingEntity
    //   1357: ifeq -> 1392
    //   1360: aload #54
    //   1362: checkcast net/minecraft/world/entity/LivingEntity
    //   1365: astore #56
    //   1367: aload #56
    //   1369: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1372: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1375: ifeq -> 1392
    //   1378: aload #56
    //   1380: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1383: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1386: invokevirtual m_19564_ : ()I
    //   1389: goto -> 1393
    //   1392: iconst_0
    //   1393: iconst_1
    //   1394: iadd
    //   1395: goto -> 1399
    //   1398: iconst_0
    //   1399: i2d
    //   1400: dstore #38
    //   1402: aload #54
    //   1404: instanceof net/minecraft/world/entity/LivingEntity
    //   1407: ifeq -> 1532
    //   1410: aload #54
    //   1412: checkcast net/minecraft/world/entity/LivingEntity
    //   1415: astore #56
    //   1417: aload #56
    //   1419: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1422: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1425: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1428: ifeq -> 1532
    //   1431: aload #56
    //   1433: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1436: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1439: aload #54
    //   1441: instanceof net/minecraft/world/entity/LivingEntity
    //   1444: ifeq -> 1482
    //   1447: aload #54
    //   1449: checkcast net/minecraft/world/entity/LivingEntity
    //   1452: astore #57
    //   1454: aload #57
    //   1456: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1459: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1462: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1465: ifeq -> 1482
    //   1468: aload #57
    //   1470: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1473: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1476: invokevirtual m_22115_ : ()D
    //   1479: goto -> 1483
    //   1482: dconst_0
    //   1483: dload #32
    //   1485: ldc2_w 3.0
    //   1488: dmul
    //   1489: ldc2_w 0.5
    //   1492: dmul
    //   1493: dload #32
    //   1495: ldc2_w 3.0
    //   1498: dmul
    //   1499: dconst_1
    //   1500: invokestatic max : (DD)D
    //   1503: dload #38
    //   1505: ldc2_w 3.0
    //   1508: dmul
    //   1509: dconst_1
    //   1510: invokestatic max : (DD)D
    //   1513: dsub
    //   1514: dload #32
    //   1516: ldc2_w 3.0
    //   1519: dmul
    //   1520: dconst_1
    //   1521: invokestatic max : (DD)D
    //   1524: ddiv
    //   1525: dmul
    //   1526: invokestatic max : (DD)D
    //   1529: invokevirtual m_22100_ : (D)V
    //   1532: aload #54
    //   1534: instanceof net/minecraft/world/entity/LivingEntity
    //   1537: ifeq -> 1572
    //   1540: aload #54
    //   1542: checkcast net/minecraft/world/entity/LivingEntity
    //   1545: astore #55
    //   1547: aload #55
    //   1549: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1552: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1555: ifeq -> 1572
    //   1558: aload #55
    //   1560: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1563: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1566: invokevirtual m_19564_ : ()I
    //   1569: goto -> 1573
    //   1572: iconst_0
    //   1573: bipush #8
    //   1575: if_icmplt -> 1591
    //   1578: aload #7
    //   1580: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1583: ldc 'cnt1'
    //   1585: ldc2_w -5.0
    //   1588: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1591: aload #54
    //   1593: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1596: ldc_w 'cnt_target'
    //   1599: dconst_0
    //   1600: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1603: aload #54
    //   1605: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1608: ldc_w 'modement_mode'
    //   1611: dconst_0
    //   1612: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1615: aload #54
    //   1617: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1620: ldc_w 'cnt_settarget'
    //   1623: dconst_0
    //   1624: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1627: aload #54
    //   1629: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1632: ldc_w 'JujutsuSorcerer'
    //   1635: aload #7
    //   1637: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1640: ldc_w 'JujutsuSorcerer'
    //   1643: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1646: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1649: aload #54
    //   1651: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1654: ldc_w 'CurseUser'
    //   1657: aload #7
    //   1659: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1662: ldc_w 'CurseUser'
    //   1665: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1668: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1671: aload #54
    //   1673: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1676: ldc_w 'Player'
    //   1679: iload #8
    //   1681: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1684: aload #54
    //   1686: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1689: ldc_w 'OWNER_UUID'
    //   1692: aload #7
    //   1694: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1697: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1700: aload #54
    //   1702: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1705: ldc_w 'TARGET_UUID'
    //   1708: ldc ''
    //   1710: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1713: aload #54
    //   1715: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1718: ldc 'friend_num'
    //   1720: aload #7
    //   1722: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1725: ldc 'friend_num'
    //   1727: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1730: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1733: aload #54
    //   1735: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1738: ldc_w 'friend_num_worker'
    //   1741: aload #7
    //   1743: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1746: ldc 'friend_num'
    //   1748: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1751: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1754: aload #54
    //   1756: astore #55
    //   1758: aload #55
    //   1760: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1763: invokevirtual m_5776_ : ()Z
    //   1766: ifne -> 1861
    //   1769: aload #55
    //   1771: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1774: ifnull -> 1861
    //   1777: aload #55
    //   1779: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1782: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1785: new net/minecraft/commands/CommandSourceStack
    //   1788: dup
    //   1789: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1792: aload #55
    //   1794: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1797: aload #55
    //   1799: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1802: aload #55
    //   1804: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1807: instanceof net/minecraft/server/level/ServerLevel
    //   1810: ifeq -> 1824
    //   1813: aload #55
    //   1815: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1818: checkcast net/minecraft/server/level/ServerLevel
    //   1821: goto -> 1825
    //   1824: aconst_null
    //   1825: iconst_4
    //   1826: aload #55
    //   1828: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1831: invokeinterface getString : ()Ljava/lang/String;
    //   1836: aload #55
    //   1838: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1841: aload #55
    //   1843: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1846: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1849: aload #55
    //   1851: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1854: ldc_w 'data merge entity @s {Invulnerable:0b,NoAI:0b}'
    //   1857: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1860: pop
    //   1861: aload #54
    //   1863: astore #55
    //   1865: aload #55
    //   1867: dload #24
    //   1869: d2f
    //   1870: invokevirtual m_146922_ : (F)V
    //   1873: aload #55
    //   1875: dload #34
    //   1877: d2f
    //   1878: invokevirtual m_146926_ : (F)V
    //   1881: aload #55
    //   1883: aload #55
    //   1885: invokevirtual m_146908_ : ()F
    //   1888: invokevirtual m_5618_ : (F)V
    //   1891: aload #55
    //   1893: aload #55
    //   1895: invokevirtual m_146908_ : ()F
    //   1898: invokevirtual m_5616_ : (F)V
    //   1901: aload #55
    //   1903: aload #55
    //   1905: invokevirtual m_146908_ : ()F
    //   1908: putfield f_19859_ : F
    //   1911: aload #55
    //   1913: aload #55
    //   1915: invokevirtual m_146909_ : ()F
    //   1918: putfield f_19860_ : F
    //   1921: aload #55
    //   1923: instanceof net/minecraft/world/entity/LivingEntity
    //   1926: ifeq -> 1956
    //   1929: aload #55
    //   1931: checkcast net/minecraft/world/entity/LivingEntity
    //   1934: astore #56
    //   1936: aload #56
    //   1938: aload #56
    //   1940: invokevirtual m_146908_ : ()F
    //   1943: putfield f_20884_ : F
    //   1946: aload #56
    //   1948: aload #56
    //   1950: invokevirtual m_146908_ : ()F
    //   1953: putfield f_20886_ : F
    //   1956: aload #54
    //   1958: dconst_0
    //   1959: dconst_0
    //   1960: dconst_0
    //   1961: invokevirtual m_5997_ : (DDD)V
    //   1964: aload #54
    //   1966: new net/minecraft/world/phys/Vec3
    //   1969: dup
    //   1970: dconst_0
    //   1971: dconst_0
    //   1972: dconst_0
    //   1973: invokespecial <init> : (DDD)V
    //   1976: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1979: aload #7
    //   1981: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1984: aload #12
    //   1986: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   1991: dconst_0
    //   1992: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1995: aload #54
    //   1997: instanceof net/minecraft/world/entity/LivingEntity
    //   2000: ifeq -> 2036
    //   2003: aload #54
    //   2005: checkcast net/minecraft/world/entity/LivingEntity
    //   2008: astore #55
    //   2010: aload #55
    //   2012: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2015: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2018: ifeq -> 2036
    //   2021: aload #55
    //   2023: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2026: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2029: invokevirtual m_19564_ : ()I
    //   2032: i2d
    //   2033: goto -> 2037
    //   2036: dconst_0
    //   2037: dstore #14
    //   2039: aload #54
    //   2041: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade13Entity
    //   2044: ifne -> 2055
    //   2047: aload #54
    //   2049: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade23Entity
    //   2052: ifeq -> 2402
    //   2055: aload #54
    //   2057: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   2060: aload #54
    //   2062: aload #54
    //   2064: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2067: getfield f_82479_ : D
    //   2070: dload #40
    //   2072: dmul
    //   2073: aload #54
    //   2075: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2078: getfield f_82480_ : D
    //   2081: dload #40
    //   2083: dmul
    //   2084: aload #54
    //   2086: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2089: getfield f_82481_ : D
    //   2092: dload #40
    //   2094: dmul
    //   2095: invokevirtual m_5997_ : (DDD)V
    //   2098: aload #54
    //   2100: new net/minecraft/world/phys/Vec3
    //   2103: dup
    //   2104: aload #54
    //   2106: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2109: getfield f_82479_ : D
    //   2112: dload #40
    //   2114: dmul
    //   2115: aload #54
    //   2117: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2120: getfield f_82480_ : D
    //   2123: dload #40
    //   2125: dmul
    //   2126: aload #54
    //   2128: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2131: getfield f_82481_ : D
    //   2134: dload #40
    //   2136: dmul
    //   2137: invokespecial <init> : (DDD)V
    //   2140: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2143: aload #54
    //   2145: instanceof net/minecraft/world/entity/LivingEntity
    //   2148: ifeq -> 2196
    //   2151: aload #54
    //   2153: checkcast net/minecraft/world/entity/LivingEntity
    //   2156: astore #55
    //   2158: aload #55
    //   2160: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2163: invokevirtual m_5776_ : ()Z
    //   2166: ifne -> 2196
    //   2169: aload #55
    //   2171: new net/minecraft/world/effect/MobEffectInstance
    //   2174: dup
    //   2175: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   2178: invokevirtual get : ()Ljava/lang/Object;
    //   2181: checkcast net/minecraft/world/effect/MobEffect
    //   2184: bipush #50
    //   2186: iconst_0
    //   2187: iconst_0
    //   2188: iconst_0
    //   2189: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2192: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2195: pop
    //   2196: aload #54
    //   2198: instanceof net/minecraft/world/entity/LivingEntity
    //   2201: ifeq -> 2250
    //   2204: aload #54
    //   2206: checkcast net/minecraft/world/entity/LivingEntity
    //   2209: astore #55
    //   2211: aload #55
    //   2213: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2216: invokevirtual m_5776_ : ()Z
    //   2219: ifne -> 2250
    //   2222: aload #55
    //   2224: new net/minecraft/world/effect/MobEffectInstance
    //   2227: dup
    //   2228: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2231: invokevirtual get : ()Ljava/lang/Object;
    //   2234: checkcast net/minecraft/world/effect/MobEffect
    //   2237: ldc_w 2147483647
    //   2240: iconst_0
    //   2241: iconst_0
    //   2242: iconst_0
    //   2243: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2246: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2249: pop
    //   2250: aload #54
    //   2252: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2255: ldc 'skill'
    //   2257: ldc2_w 1706.0
    //   2260: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2263: aload #54
    //   2265: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2268: ldc 'cnt1'
    //   2270: ldc2_w 6.0
    //   2273: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2276: aload #54
    //   2278: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2281: ldc_w 'cnt6'
    //   2284: ldc2_w -2.5
    //   2287: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2290: aload #54
    //   2292: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2295: ldc_w 'yaw'
    //   2298: aload #54
    //   2300: invokevirtual m_146908_ : ()F
    //   2303: f2d
    //   2304: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2307: aload #54
    //   2309: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2312: ldc_w 'pitch'
    //   2315: aload #54
    //   2317: invokevirtual m_146909_ : ()F
    //   2320: f2d
    //   2321: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2324: aload #54
    //   2326: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2329: ldc_w 'x_power'
    //   2332: aload #54
    //   2334: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2337: getfield f_82479_ : D
    //   2340: dload #40
    //   2342: dmul
    //   2343: ldc2_w 0.5
    //   2346: dmul
    //   2347: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2350: aload #54
    //   2352: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2355: ldc_w 'y_power'
    //   2358: aload #54
    //   2360: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2363: getfield f_82480_ : D
    //   2366: dload #40
    //   2368: dmul
    //   2369: ldc2_w 0.5
    //   2372: dmul
    //   2373: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2376: aload #54
    //   2378: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2381: ldc_w 'z_power'
    //   2384: aload #54
    //   2386: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2389: getfield f_82481_ : D
    //   2392: dload #40
    //   2394: dmul
    //   2395: ldc2_w 0.5
    //   2398: dmul
    //   2399: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2402: aload #54
    //   2404: astore #55
    //   2406: aload #55
    //   2408: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2411: invokevirtual m_5776_ : ()Z
    //   2414: ifne -> 2519
    //   2417: aload #55
    //   2419: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2422: ifnull -> 2519
    //   2425: aload #55
    //   2427: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2430: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2433: new net/minecraft/commands/CommandSourceStack
    //   2436: dup
    //   2437: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2440: aload #55
    //   2442: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2445: aload #55
    //   2447: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2450: aload #55
    //   2452: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2455: instanceof net/minecraft/server/level/ServerLevel
    //   2458: ifeq -> 2472
    //   2461: aload #55
    //   2463: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2466: checkcast net/minecraft/server/level/ServerLevel
    //   2469: goto -> 2473
    //   2472: aconst_null
    //   2473: iconst_4
    //   2474: aload #55
    //   2476: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2479: invokeinterface getString : ()Ljava/lang/String;
    //   2484: aload #55
    //   2486: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2489: aload #55
    //   2491: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2494: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2497: aload #55
    //   2499: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2502: aload #13
    //   2504: dload #26
    //   2506: dload #30
    //   2508: dload #22
    //   2510: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;DDD)Ljava/lang/String;
    //   2515: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2518: pop
    //   2519: aload #54
    //   2521: astore #55
    //   2523: aload #55
    //   2525: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2528: invokevirtual m_5776_ : ()Z
    //   2531: ifne -> 2636
    //   2534: aload #55
    //   2536: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2539: ifnull -> 2636
    //   2542: aload #55
    //   2544: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2547: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2550: new net/minecraft/commands/CommandSourceStack
    //   2553: dup
    //   2554: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2557: aload #55
    //   2559: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2562: aload #55
    //   2564: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2567: aload #55
    //   2569: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2572: instanceof net/minecraft/server/level/ServerLevel
    //   2575: ifeq -> 2589
    //   2578: aload #55
    //   2580: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2583: checkcast net/minecraft/server/level/ServerLevel
    //   2586: goto -> 2590
    //   2589: aconst_null
    //   2590: iconst_4
    //   2591: aload #55
    //   2593: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2596: invokeinterface getString : ()Ljava/lang/String;
    //   2601: aload #55
    //   2603: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2606: aload #55
    //   2608: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2611: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2614: aload #55
    //   2616: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2619: aload #13
    //   2621: dload #26
    //   2623: dload #30
    //   2625: dload #22
    //   2627: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;DDD)Ljava/lang/String;
    //   2632: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2635: pop
    //   2636: goto -> 2671
    //   2639: aload #7
    //   2641: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2644: aload #12
    //   2646: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   2651: aload #7
    //   2653: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2656: aload #12
    //   2658: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   2663: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2666: dconst_1
    //   2667: dadd
    //   2668: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2671: goto -> 1196
    //   2674: aload #50
    //   2676: astore_0
    //   2677: aload #7
    //   2679: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2682: aload #12
    //   2684: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   2689: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2692: dconst_0
    //   2693: dcmpl
    //   2694: ifne -> 2859
    //   2697: dload #28
    //   2699: dstore #16
    //   2701: iconst_0
    //   2702: istore #49
    //   2704: iload #49
    //   2706: sipush #10000
    //   2709: if_icmpge -> 2848
    //   2712: dload #16
    //   2714: invokestatic round : (D)J
    //   2717: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   2722: astore #12
    //   2724: dload #16
    //   2726: dconst_1
    //   2727: dadd
    //   2728: invokestatic round : (D)J
    //   2731: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   2736: astore #11
    //   2738: aload #7
    //   2740: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2743: aload #12
    //   2745: aload #7
    //   2747: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2750: aload #11
    //   2752: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2755: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2758: aload #7
    //   2760: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2763: aload #12
    //   2765: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   2770: aload #7
    //   2772: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2775: aload #11
    //   2777: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   2782: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2785: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2788: aload #7
    //   2790: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2793: aload #12
    //   2795: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   2800: aload #7
    //   2802: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2805: aload #11
    //   2807: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   2812: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   2815: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   2818: aload #7
    //   2820: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2823: aload #11
    //   2825: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2828: dconst_0
    //   2829: dcmpl
    //   2830: ifne -> 2836
    //   2833: goto -> 2848
    //   2836: dload #16
    //   2838: dconst_1
    //   2839: dadd
    //   2840: dstore #16
    //   2842: iinc #49, 1
    //   2845: goto -> 2704
    //   2848: aload #7
    //   2850: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2853: ldc 'skill'
    //   2855: dconst_0
    //   2856: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2859: aload #7
    //   2861: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   2864: aconst_null
    //   2865: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   2868: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   2871: dup
    //   2872: invokespecial <init> : ()V
    //   2875: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2878: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   2881: getfield PlayerCursePowerChange : D
    //   2884: dload #14
    //   2886: ldc2_w 5.0
    //   2889: dmul
    //   2890: ldc2_w 5.0
    //   2893: invokestatic max : (DD)D
    //   2896: dsub
    //   2897: dstore #49
    //   2899: aload #7
    //   2901: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   2904: aconst_null
    //   2905: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   2908: dload #49
    //   2910: aload #7
    //   2912: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   2917: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   2920: iconst_1
    //   2921: istore #49
    //   2923: aload #7
    //   2925: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   2928: aconst_null
    //   2929: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   2932: iload #49
    //   2934: aload #7
    //   2936: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   2941: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   2944: aload_0
    //   2945: dload_1
    //   2946: dload_3
    //   2947: dload #5
    //   2949: aload #7
    //   2951: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2954: goto -> 2963
    //   2957: iinc #48, 1
    //   2960: goto -> 886
    //   2963: aload #7
    //   2965: astore #48
    //   2967: aload #48
    //   2969: dload #24
    //   2971: d2f
    //   2972: invokevirtual m_146922_ : (F)V
    //   2975: aload #48
    //   2977: dload #34
    //   2979: d2f
    //   2980: invokevirtual m_146926_ : (F)V
    //   2983: aload #48
    //   2985: aload #48
    //   2987: invokevirtual m_146908_ : ()F
    //   2990: invokevirtual m_5618_ : (F)V
    //   2993: aload #48
    //   2995: aload #48
    //   2997: invokevirtual m_146908_ : ()F
    //   3000: invokevirtual m_5616_ : (F)V
    //   3003: aload #48
    //   3005: aload #48
    //   3007: invokevirtual m_146908_ : ()F
    //   3010: putfield f_19859_ : F
    //   3013: aload #48
    //   3015: aload #48
    //   3017: invokevirtual m_146909_ : ()F
    //   3020: putfield f_19860_ : F
    //   3023: aload #48
    //   3025: instanceof net/minecraft/world/entity/LivingEntity
    //   3028: ifeq -> 3058
    //   3031: aload #48
    //   3033: checkcast net/minecraft/world/entity/LivingEntity
    //   3036: astore #49
    //   3038: aload #49
    //   3040: aload #49
    //   3042: invokevirtual m_146908_ : ()F
    //   3045: putfield f_20884_ : F
    //   3048: aload #49
    //   3050: aload #49
    //   3052: invokevirtual m_146908_ : ()F
    //   3055: putfield f_20886_ : F
    //   3058: aload #7
    //   3060: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3063: ldc_w 'PRESS_Z'
    //   3066: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   3069: ifne -> 3083
    //   3072: aload #7
    //   3074: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3077: ldc 'skill'
    //   3079: dconst_0
    //   3080: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3083: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #29	-> 0
    //   #30	-> 5
    //   #31	-> 6
    //   #32	-> 9
    //   #33	-> 12
    //   #34	-> 15
    //   #35	-> 19
    //   #36	-> 23
    //   #37	-> 27
    //   #38	-> 30
    //   #39	-> 33
    //   #40	-> 36
    //   #41	-> 39
    //   #42	-> 42
    //   #43	-> 45
    //   #44	-> 48
    //   #45	-> 51
    //   #46	-> 54
    //   #47	-> 57
    //   #48	-> 60
    //   #49	-> 63
    //   #50	-> 66
    //   #51	-> 69
    //   #52	-> 72
    //   #53	-> 75
    //   #54	-> 78
    //   #55	-> 119
    //   #57	-> 133
    //   #58	-> 155
    //   #59	-> 170
    //   #60	-> 181
    //   #61	-> 196
    //   #63	-> 209
    //   #64	-> 212
    //   #66	-> 215
    //   #67	-> 219
    //   #68	-> 238
    //   #69	-> 255
    //   #70	-> 304
    //   #71	-> 317
    //   #68	-> 340
    //   #74	-> 344
    //   #75	-> 376
    //   #76	-> 383
    //   #77	-> 391
    //   #78	-> 399
    //   #80	-> 402
    //   #81	-> 406
    //   #82	-> 426
    //   #83	-> 438
    //   #84	-> 448
    //   #85	-> 458
    //   #86	-> 468
    //   #87	-> 478
    //   #88	-> 493
    //   #89	-> 503
    //   #92	-> 513
    //   #93	-> 521
    //   #94	-> 580
    //   #95	-> 639
    //   #97	-> 701
    //   #98	-> 760
    //   #99	-> 819
    //   #101	-> 878
    //   #102	-> 883
    //   #103	-> 894
    //   #104	-> 900
    //   #105	-> 912
    //   #106	-> 915
    //   #107	-> 930
    //   #109	-> 933
    //   #110	-> 960
    //   #111	-> 1002
    //   #112	-> 1014
    //   #113	-> 1017
    //   #114	-> 1020
    //   #115	-> 1046
    //   #116	-> 1092
    //   #117	-> 1096
    //   #118	-> 1109
    //   #119	-> 1112
    //   #120	-> 1136
    //   #122	-> 1140
    //   #123	-> 1155
    //   #124	-> 1187
    //   #125	-> 1218
    //   #126	-> 1225
    //   #127	-> 1266
    //   #128	-> 1289
    //   #129	-> 1294
    //   #130	-> 1297
    //   #131	-> 1326
    //   #132	-> 1352
    //   #133	-> 1398
    //   #134	-> 1402
    //   #135	-> 1431
    //   #136	-> 1439
    //   #137	-> 1468
    //   #138	-> 1482
    //   #136	-> 1526
    //   #140	-> 1532
    //   #141	-> 1578
    //   #143	-> 1591
    //   #144	-> 1603
    //   #145	-> 1615
    //   #146	-> 1627
    //   #147	-> 1649
    //   #148	-> 1671
    //   #149	-> 1684
    //   #150	-> 1700
    //   #151	-> 1713
    //   #152	-> 1733
    //   #154	-> 1754
    //   #155	-> 1758
    //   #156	-> 1777
    //   #157	-> 1794
    //   #158	-> 1802
    //   #157	-> 1857
    //   #163	-> 1861
    //   #164	-> 1865
    //   #165	-> 1873
    //   #166	-> 1881
    //   #167	-> 1891
    //   #168	-> 1901
    //   #169	-> 1911
    //   #170	-> 1921
    //   #171	-> 1936
    //   #172	-> 1946
    //   #175	-> 1956
    //   #176	-> 1964
    //   #177	-> 1979
    //   #178	-> 1995
    //   #179	-> 2039
    //   #180	-> 2055
    //   #181	-> 2060
    //   #182	-> 2098
    //   #183	-> 2143
    //   #184	-> 2169
    //   #185	-> 2196
    //   #186	-> 2222
    //   #187	-> 2250
    //   #188	-> 2263
    //   #189	-> 2276
    //   #190	-> 2290
    //   #191	-> 2307
    //   #192	-> 2324
    //   #193	-> 2350
    //   #194	-> 2376
    //   #197	-> 2402
    //   #198	-> 2406
    //   #199	-> 2425
    //   #200	-> 2442
    //   #201	-> 2476
    //   #199	-> 2515
    //   #206	-> 2519
    //   #207	-> 2523
    //   #208	-> 2542
    //   #209	-> 2559
    //   #210	-> 2593
    //   #208	-> 2632
    //   #213	-> 2636
    //   #215	-> 2639
    //   #219	-> 2671
    //   #222	-> 2674
    //   #224	-> 2677
    //   #225	-> 2697
    //   #226	-> 2701
    //   #227	-> 2712
    //   #228	-> 2724
    //   #229	-> 2738
    //   #230	-> 2758
    //   #231	-> 2788
    //   #232	-> 2818
    //   #233	-> 2833
    //   #235	-> 2836
    //   #226	-> 2842
    //   #237	-> 2848
    //   #240	-> 2859
    //   #241	-> 2899
    //   #247	-> 2920
    //   #248	-> 2923
    //   #253	-> 2944
    //   #254	-> 2954
    //   #102	-> 2957
    //   #259	-> 2963
    //   #260	-> 2967
    //   #261	-> 2975
    //   #262	-> 2983
    //   #263	-> 2993
    //   #264	-> 3003
    //   #265	-> 3013
    //   #266	-> 3023
    //   #267	-> 3038
    //   #268	-> 3048
    //   #273	-> 3058
    //   #274	-> 3072
    //   #276	-> 3083
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   219	125	48	_ent	Lnet/minecraft/world/entity/Entity;
    //   493	20	49	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   406	107	48	_ent	Lnet/minecraft/world/entity/Entity;
    //   1061	25	49	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1035	57	50	_livEnt28	Lnet/minecraft/world/entity/LivingEntity;
    //   1367	25	56	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1341	57	57	_livEnt37	Lnet/minecraft/world/entity/LivingEntity;
    //   1454	28	57	_livingEntity39	Lnet/minecraft/world/entity/LivingEntity;
    //   1417	115	56	_livingEntity40	Lnet/minecraft/world/entity/LivingEntity;
    //   1312	220	55	_livingEntity36	Lnet/minecraft/world/entity/LivingEntity;
    //   1547	25	55	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1758	103	55	_ent	Lnet/minecraft/world/entity/Entity;
    //   1936	20	56	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1865	91	55	_ent	Lnet/minecraft/world/entity/Entity;
    //   2010	26	55	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2158	38	55	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2211	39	55	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2406	113	55	_ent	Lnet/minecraft/world/entity/Entity;
    //   2523	113	55	_ent	Lnet/minecraft/world/entity/Entity;
    //   1218	1453	54	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1155	1519	51	_center	Lnet/minecraft/world/phys/Vec3;
    //   1187	1487	52	_entfound	Ljava/util/List;
    //   1112	1565	50	_worldorig	Lnet/minecraft/world/level/LevelAccessor;
    //   1109	1568	49	_origLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2704	144	49	index1	I
    //   2899	21	49	_setval	D
    //   2923	21	49	_setval	Z
    //   886	2077	48	index0	I
    //   3038	20	49	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2967	91	48	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	3084	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3084	1	x	D
    //   0	3084	3	y	D
    //   0	3084	5	z	D
    //   0	3084	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	3075	8	Player	Z
    //   12	3072	9	logic_b	Z
    //   15	3069	10	logic_a	Z
    //   19	3065	11	STR2	Ljava/lang/String;
    //   23	3061	12	STR1	Ljava/lang/String;
    //   27	3057	13	DimensionID	Ljava/lang/String;
    //   30	3054	14	SpawnedStrength	D
    //   33	3051	16	NUM2	D
    //   36	3048	18	x_pos	D
    //   39	3045	20	z_pos	D
    //   42	3042	22	spawn_z	D
    //   45	3039	24	yaw	D
    //   48	3036	26	spawn_x	D
    //   51	3033	28	NUM1	D
    //   54	3030	30	spawn_y	D
    //   57	3027	32	level_strength	D
    //   60	3024	34	pitch	D
    //   63	3021	36	y_pos	D
    //   66	3018	38	level_strength2	D
    //   69	3015	40	speed	D
    //   72	3012	42	x_power	D
    //   75	3009	44	y_power	D
    //   78	3006	46	z_power	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1187	1487	52	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Test2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */