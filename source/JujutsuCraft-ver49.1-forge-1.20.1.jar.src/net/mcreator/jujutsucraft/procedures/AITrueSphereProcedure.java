package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AITrueSphereProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: aconst_null
    //   7: astore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: iconst_0
    //   13: istore #10
    //   15: dconst_0
    //   16: dstore #11
    //   18: dconst_0
    //   19: dstore #13
    //   21: dconst_0
    //   22: dstore #15
    //   24: dconst_0
    //   25: dstore #17
    //   27: dconst_0
    //   28: dstore #19
    //   30: dconst_0
    //   31: dstore #21
    //   33: dconst_0
    //   34: dstore #23
    //   36: dconst_0
    //   37: dstore #25
    //   39: dconst_0
    //   40: dstore #27
    //   42: dconst_0
    //   43: dstore #29
    //   45: dconst_0
    //   46: dstore #31
    //   48: aload #7
    //   50: invokevirtual m_6084_ : ()Z
    //   53: ifeq -> 2001
    //   56: aload #7
    //   58: instanceof net/minecraft/world/entity/LivingEntity
    //   61: ifeq -> 103
    //   64: aload #7
    //   66: checkcast net/minecraft/world/entity/LivingEntity
    //   69: astore #33
    //   71: aload #33
    //   73: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   76: invokevirtual m_5776_ : ()Z
    //   79: ifne -> 103
    //   82: aload #33
    //   84: new net/minecraft/world/effect/MobEffectInstance
    //   87: dup
    //   88: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   91: bipush #60
    //   93: iconst_3
    //   94: iconst_0
    //   95: iconst_0
    //   96: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   99: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   102: pop
    //   103: aload_0
    //   104: aload #7
    //   106: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   109: istore #10
    //   111: iload #10
    //   113: ifeq -> 1892
    //   116: aload_0
    //   117: aload #7
    //   119: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   122: ldc 'OWNER_UUID'
    //   124: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   127: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   130: astore #8
    //   132: aload #7
    //   134: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   137: ldc 'NameRanged_ranged'
    //   139: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   142: dconst_0
    //   143: dcmpl
    //   144: ifeq -> 580
    //   147: aload #7
    //   149: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   152: ldc 'NameRanged_ranged'
    //   154: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   157: aload #8
    //   159: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   162: ldc 'NameRanged'
    //   164: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   167: dcmpl
    //   168: ifne -> 580
    //   171: aload #7
    //   173: instanceof net/minecraft/world/entity/LivingEntity
    //   176: ifeq -> 194
    //   179: aload #7
    //   181: checkcast net/minecraft/world/entity/LivingEntity
    //   184: astore #33
    //   186: aload #33
    //   188: invokevirtual m_21223_ : ()F
    //   191: goto -> 196
    //   194: ldc -1.0
    //   196: aload #7
    //   198: instanceof net/minecraft/world/entity/LivingEntity
    //   201: ifeq -> 219
    //   204: aload #7
    //   206: checkcast net/minecraft/world/entity/LivingEntity
    //   209: astore #34
    //   211: aload #34
    //   213: invokevirtual m_21233_ : ()F
    //   216: goto -> 221
    //   219: ldc -1.0
    //   221: fcmpg
    //   222: ifge -> 298
    //   225: aload #7
    //   227: instanceof net/minecraft/world/entity/LivingEntity
    //   230: ifeq -> 251
    //   233: aload #7
    //   235: checkcast net/minecraft/world/entity/LivingEntity
    //   238: astore #35
    //   240: aload #35
    //   242: getstatic net/minecraft/world/effect/MobEffects.f_19605_ : Lnet/minecraft/world/effect/MobEffect;
    //   245: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   248: ifne -> 298
    //   251: aload #7
    //   253: instanceof net/minecraft/world/entity/LivingEntity
    //   256: ifeq -> 298
    //   259: aload #7
    //   261: checkcast net/minecraft/world/entity/LivingEntity
    //   264: astore #36
    //   266: aload #36
    //   268: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   271: invokevirtual m_5776_ : ()Z
    //   274: ifne -> 298
    //   277: aload #36
    //   279: new net/minecraft/world/effect/MobEffectInstance
    //   282: dup
    //   283: getstatic net/minecraft/world/effect/MobEffects.f_19605_ : Lnet/minecraft/world/effect/MobEffect;
    //   286: bipush #51
    //   288: iconst_0
    //   289: iconst_0
    //   290: iconst_0
    //   291: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   294: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   297: pop
    //   298: aload #8
    //   300: instanceof net/minecraft/world/entity/LivingEntity
    //   303: ifeq -> 436
    //   306: aload #8
    //   308: checkcast net/minecraft/world/entity/LivingEntity
    //   311: astore #33
    //   313: aload #33
    //   315: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   318: invokevirtual get : ()Ljava/lang/Object;
    //   321: checkcast net/minecraft/world/effect/MobEffect
    //   324: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   327: ifeq -> 436
    //   330: aload #7
    //   332: astore #34
    //   334: aload #34
    //   336: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   339: invokevirtual m_5776_ : ()Z
    //   342: ifne -> 436
    //   345: aload #34
    //   347: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   350: ifnull -> 436
    //   353: aload #34
    //   355: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   358: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   361: new net/minecraft/commands/CommandSourceStack
    //   364: dup
    //   365: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   368: aload #34
    //   370: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   373: aload #34
    //   375: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   378: aload #34
    //   380: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   383: instanceof net/minecraft/server/level/ServerLevel
    //   386: ifeq -> 400
    //   389: aload #34
    //   391: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   394: checkcast net/minecraft/server/level/ServerLevel
    //   397: goto -> 401
    //   400: aconst_null
    //   401: iconst_4
    //   402: aload #34
    //   404: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   407: invokeinterface getString : ()Ljava/lang/String;
    //   412: aload #34
    //   414: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   417: aload #34
    //   419: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   422: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   425: aload #34
    //   427: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   430: ldc 'kill @s'
    //   432: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   435: pop
    //   436: aload #8
    //   438: instanceof net/minecraft/world/entity/player/Player
    //   441: ifeq -> 580
    //   444: aload #8
    //   446: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   449: aconst_null
    //   450: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   453: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   456: dup
    //   457: invokespecial <init> : ()V
    //   460: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   463: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   466: getfield PlayerCursePower : D
    //   469: dconst_1
    //   470: dcmpg
    //   471: ifge -> 580
    //   474: aload #7
    //   476: astore #33
    //   478: aload #33
    //   480: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   483: invokevirtual m_5776_ : ()Z
    //   486: ifne -> 580
    //   489: aload #33
    //   491: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   494: ifnull -> 580
    //   497: aload #33
    //   499: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   502: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   505: new net/minecraft/commands/CommandSourceStack
    //   508: dup
    //   509: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   512: aload #33
    //   514: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   517: aload #33
    //   519: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   522: aload #33
    //   524: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   527: instanceof net/minecraft/server/level/ServerLevel
    //   530: ifeq -> 544
    //   533: aload #33
    //   535: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   538: checkcast net/minecraft/server/level/ServerLevel
    //   541: goto -> 545
    //   544: aconst_null
    //   545: iconst_4
    //   546: aload #33
    //   548: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   551: invokeinterface getString : ()Ljava/lang/String;
    //   556: aload #33
    //   558: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   561: aload #33
    //   563: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   566: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   569: aload #33
    //   571: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   574: ldc 'kill @s'
    //   576: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   579: pop
    //   580: aload #7
    //   582: instanceof net/minecraft/world/entity/LivingEntity
    //   585: ifeq -> 635
    //   588: aload #7
    //   590: checkcast net/minecraft/world/entity/LivingEntity
    //   593: astore #33
    //   595: aload #33
    //   597: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   600: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   603: invokevirtual get : ()Ljava/lang/Object;
    //   606: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   609: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   612: ifeq -> 635
    //   615: aload #33
    //   617: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   620: invokevirtual get : ()Ljava/lang/Object;
    //   623: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   626: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   629: invokevirtual m_22115_ : ()D
    //   632: goto -> 636
    //   635: dconst_0
    //   636: ldc2_w 15.0
    //   639: dcmpg
    //   640: ifge -> 761
    //   643: aload #7
    //   645: instanceof net/minecraft/world/entity/LivingEntity
    //   648: ifeq -> 761
    //   651: aload #7
    //   653: checkcast net/minecraft/world/entity/LivingEntity
    //   656: astore #34
    //   658: aload #34
    //   660: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   663: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   666: invokevirtual get : ()Ljava/lang/Object;
    //   669: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   672: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   675: ifeq -> 761
    //   678: aload #34
    //   680: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   683: invokevirtual get : ()Ljava/lang/Object;
    //   686: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   689: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   692: aload #7
    //   694: instanceof net/minecraft/world/entity/LivingEntity
    //   697: ifeq -> 747
    //   700: aload #7
    //   702: checkcast net/minecraft/world/entity/LivingEntity
    //   705: astore #35
    //   707: aload #35
    //   709: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   712: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   715: invokevirtual get : ()Ljava/lang/Object;
    //   718: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   721: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   724: ifeq -> 747
    //   727: aload #35
    //   729: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   732: invokevirtual get : ()Ljava/lang/Object;
    //   735: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   738: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   741: invokevirtual m_22115_ : ()D
    //   744: goto -> 748
    //   747: dconst_0
    //   748: ldc2_w 0.3
    //   751: dadd
    //   752: ldc2_w 15.0
    //   755: invokestatic min : (DD)D
    //   758: invokevirtual m_22100_ : (D)V
    //   761: aload #7
    //   763: invokevirtual m_20185_ : ()D
    //   766: dstore #13
    //   768: aload #7
    //   770: invokevirtual m_20186_ : ()D
    //   773: aload #7
    //   775: invokevirtual m_20206_ : ()F
    //   778: fconst_0
    //   779: fmul
    //   780: f2d
    //   781: dadd
    //   782: dstore #29
    //   784: aload #7
    //   786: invokevirtual m_20189_ : ()D
    //   789: dstore #15
    //   791: aload #7
    //   793: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   796: ldc 'move'
    //   798: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   801: dconst_0
    //   802: dcmpl
    //   803: ifne -> 1715
    //   806: aload #7
    //   808: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   811: ldc 'NameRanged_ranged'
    //   813: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   816: dconst_0
    //   817: dcmpl
    //   818: ifeq -> 1601
    //   821: aload_0
    //   822: aload #7
    //   824: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   827: ldc 'OWNER_UUID'
    //   829: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   832: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   835: astore #8
    //   837: aload #7
    //   839: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   842: ldc 'NameRanged_ranged'
    //   844: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   847: aload #8
    //   849: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   852: ldc 'NameRanged'
    //   854: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   857: dcmpl
    //   858: ifne -> 1601
    //   861: aload #7
    //   863: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   866: ldc 'cnt_x'
    //   868: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   871: dconst_0
    //   872: dcmpl
    //   873: ifne -> 918
    //   876: aload #8
    //   878: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   881: ldc 'skill'
    //   883: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   886: dconst_0
    //   887: dcmpl
    //   888: ifeq -> 1171
    //   891: aload #8
    //   893: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   896: ldc 'attack'
    //   898: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   901: ifeq -> 1171
    //   904: aload #7
    //   906: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   909: ldc 'cnt_x'
    //   911: dconst_1
    //   912: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   915: goto -> 1171
    //   918: aload #7
    //   920: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   923: ldc 'cnt_x'
    //   925: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   928: dconst_1
    //   929: dcmpl
    //   930: ifne -> 964
    //   933: aload #8
    //   935: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   938: ldc 'skill'
    //   940: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   943: dconst_0
    //   944: dcmpl
    //   945: ifne -> 1171
    //   948: aload #7
    //   950: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   953: ldc 'cnt_x'
    //   955: ldc2_w 2.0
    //   958: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   961: goto -> 1171
    //   964: aload #7
    //   966: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   969: ldc 'cnt_x'
    //   971: aload #7
    //   973: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   976: ldc 'cnt_x'
    //   978: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   981: dconst_1
    //   982: dadd
    //   983: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   986: aload #7
    //   988: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   991: ldc 'cnt_x'
    //   993: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   996: ldc2_w 10.0
    //   999: dcmpl
    //   1000: ifle -> 1171
    //   1003: aload #7
    //   1005: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1008: aload #7
    //   1010: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1013: ldc 'cnt_x'
    //   1015: dconst_0
    //   1016: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1019: aload #7
    //   1021: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1024: ldc_w 'cnt_x2'
    //   1027: aload #7
    //   1029: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1032: ldc_w 'cnt_x2'
    //   1035: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1038: dconst_1
    //   1039: dadd
    //   1040: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1043: aload #7
    //   1045: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1048: ldc 'move'
    //   1050: aload #7
    //   1052: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1055: ldc_w 'cnt_x2'
    //   1058: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1061: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1064: aload #7
    //   1066: astore #33
    //   1068: aload #33
    //   1070: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1073: invokevirtual m_5776_ : ()Z
    //   1076: ifne -> 1171
    //   1079: aload #33
    //   1081: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1084: ifnull -> 1171
    //   1087: aload #33
    //   1089: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1092: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1095: new net/minecraft/commands/CommandSourceStack
    //   1098: dup
    //   1099: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1102: aload #33
    //   1104: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1107: aload #33
    //   1109: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1112: aload #33
    //   1114: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1117: instanceof net/minecraft/server/level/ServerLevel
    //   1120: ifeq -> 1134
    //   1123: aload #33
    //   1125: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1128: checkcast net/minecraft/server/level/ServerLevel
    //   1131: goto -> 1135
    //   1134: aconst_null
    //   1135: iconst_4
    //   1136: aload #33
    //   1138: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1141: invokeinterface getString : ()Ljava/lang/String;
    //   1146: aload #33
    //   1148: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1151: aload #33
    //   1153: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1156: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1159: aload #33
    //   1161: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1164: ldc_w 'data merge entity @s {NoAI:1b}'
    //   1167: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1170: pop
    //   1171: iconst_1
    //   1172: istore #9
    //   1174: aload #8
    //   1176: invokevirtual m_146908_ : ()F
    //   1179: f2d
    //   1180: dstore #21
    //   1182: aload #8
    //   1184: invokevirtual m_146909_ : ()F
    //   1187: f2d
    //   1188: dstore #31
    //   1190: aload #7
    //   1192: invokevirtual m_20185_ : ()D
    //   1195: dstore #27
    //   1197: aload #7
    //   1199: invokevirtual m_20186_ : ()D
    //   1202: dstore #23
    //   1204: aload #7
    //   1206: invokevirtual m_20189_ : ()D
    //   1209: dstore #25
    //   1211: aload #8
    //   1213: invokevirtual m_20185_ : ()D
    //   1216: dload #21
    //   1218: ldc2_w 90.0
    //   1221: dadd
    //   1222: ldc2_w 180.0
    //   1225: dadd
    //   1226: invokestatic toRadians : (D)D
    //   1229: invokestatic cos : (D)D
    //   1232: ldc2_w 8.0
    //   1235: dmul
    //   1236: dadd
    //   1237: dstore #11
    //   1239: aload #8
    //   1241: invokevirtual m_20186_ : ()D
    //   1244: aload #8
    //   1246: invokevirtual m_20206_ : ()F
    //   1249: f2d
    //   1250: ldc2_w 0.5
    //   1253: dmul
    //   1254: dadd
    //   1255: ldc2_w 2.0
    //   1258: dadd
    //   1259: dstore #17
    //   1261: aload #8
    //   1263: invokevirtual m_20189_ : ()D
    //   1266: dload #21
    //   1268: ldc2_w 90.0
    //   1271: dadd
    //   1272: ldc2_w 180.0
    //   1275: dadd
    //   1276: invokestatic toRadians : (D)D
    //   1279: invokestatic sin : (D)D
    //   1282: ldc2_w 8.0
    //   1285: dmul
    //   1286: dadd
    //   1287: dstore #19
    //   1289: dload #11
    //   1291: dload #27
    //   1293: dsub
    //   1294: invokestatic abs : (D)D
    //   1297: ldc2_w 0.5
    //   1300: dcmpl
    //   1301: ifle -> 1326
    //   1304: dload #27
    //   1306: dload #27
    //   1308: dload #11
    //   1310: dcmpl
    //   1311: ifle -> 1320
    //   1314: ldc2_w -0.5
    //   1317: goto -> 1323
    //   1320: ldc2_w 0.5
    //   1323: dadd
    //   1324: dstore #11
    //   1326: dload #17
    //   1328: dload #23
    //   1330: dsub
    //   1331: invokestatic abs : (D)D
    //   1334: ldc2_w 0.5
    //   1337: dcmpl
    //   1338: ifle -> 1363
    //   1341: dload #23
    //   1343: dload #23
    //   1345: dload #17
    //   1347: dcmpl
    //   1348: ifle -> 1357
    //   1351: ldc2_w -0.5
    //   1354: goto -> 1360
    //   1357: ldc2_w 0.5
    //   1360: dadd
    //   1361: dstore #17
    //   1363: dload #19
    //   1365: dload #25
    //   1367: dsub
    //   1368: invokestatic abs : (D)D
    //   1371: ldc2_w 0.5
    //   1374: dcmpl
    //   1375: ifle -> 1400
    //   1378: dload #25
    //   1380: dload #25
    //   1382: dload #19
    //   1384: dcmpl
    //   1385: ifle -> 1394
    //   1388: ldc2_w -0.5
    //   1391: goto -> 1397
    //   1394: ldc2_w 0.5
    //   1397: dadd
    //   1398: dstore #19
    //   1400: aload #7
    //   1402: astore #33
    //   1404: aload #33
    //   1406: dload #11
    //   1408: dload #17
    //   1410: dload #19
    //   1412: invokevirtual m_6021_ : (DDD)V
    //   1415: aload #33
    //   1417: instanceof net/minecraft/server/level/ServerPlayer
    //   1420: ifeq -> 1454
    //   1423: aload #33
    //   1425: checkcast net/minecraft/server/level/ServerPlayer
    //   1428: astore #34
    //   1430: aload #34
    //   1432: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1435: dload #11
    //   1437: dload #17
    //   1439: dload #19
    //   1441: aload #33
    //   1443: invokevirtual m_146908_ : ()F
    //   1446: aload #33
    //   1448: invokevirtual m_146909_ : ()F
    //   1451: invokevirtual m_9774_ : (DDDFF)V
    //   1454: aload #7
    //   1456: new net/minecraft/world/phys/Vec3
    //   1459: dup
    //   1460: aload #8
    //   1462: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1465: invokevirtual m_7096_ : ()D
    //   1468: aload #8
    //   1470: invokevirtual m_20096_ : ()Z
    //   1473: ifeq -> 1480
    //   1476: dconst_0
    //   1477: goto -> 1488
    //   1480: aload #8
    //   1482: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1485: invokevirtual m_7098_ : ()D
    //   1488: aload #8
    //   1490: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1493: invokevirtual m_7094_ : ()D
    //   1496: invokespecial <init> : (DDD)V
    //   1499: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1502: aload #7
    //   1504: astore #33
    //   1506: aload #33
    //   1508: aload #8
    //   1510: invokevirtual m_146908_ : ()F
    //   1513: invokevirtual m_146922_ : (F)V
    //   1516: aload #33
    //   1518: aload #8
    //   1520: invokevirtual m_146909_ : ()F
    //   1523: invokevirtual m_146926_ : (F)V
    //   1526: aload #33
    //   1528: aload #33
    //   1530: invokevirtual m_146908_ : ()F
    //   1533: invokevirtual m_5618_ : (F)V
    //   1536: aload #33
    //   1538: aload #33
    //   1540: invokevirtual m_146908_ : ()F
    //   1543: invokevirtual m_5616_ : (F)V
    //   1546: aload #33
    //   1548: aload #33
    //   1550: invokevirtual m_146908_ : ()F
    //   1553: putfield f_19859_ : F
    //   1556: aload #33
    //   1558: aload #33
    //   1560: invokevirtual m_146909_ : ()F
    //   1563: putfield f_19860_ : F
    //   1566: aload #33
    //   1568: instanceof net/minecraft/world/entity/LivingEntity
    //   1571: ifeq -> 1601
    //   1574: aload #33
    //   1576: checkcast net/minecraft/world/entity/LivingEntity
    //   1579: astore #34
    //   1581: aload #34
    //   1583: aload #34
    //   1585: invokevirtual m_146908_ : ()F
    //   1588: putfield f_20884_ : F
    //   1591: aload #34
    //   1593: aload #34
    //   1595: invokevirtual m_146908_ : ()F
    //   1598: putfield f_20886_ : F
    //   1601: iload #9
    //   1603: ifne -> 2258
    //   1606: aload #7
    //   1608: astore #33
    //   1610: aload #33
    //   1612: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1615: invokevirtual m_5776_ : ()Z
    //   1618: ifne -> 1712
    //   1621: aload #33
    //   1623: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1626: ifnull -> 1712
    //   1629: aload #33
    //   1631: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1634: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1637: new net/minecraft/commands/CommandSourceStack
    //   1640: dup
    //   1641: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1644: aload #33
    //   1646: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1649: aload #33
    //   1651: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1654: aload #33
    //   1656: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1659: instanceof net/minecraft/server/level/ServerLevel
    //   1662: ifeq -> 1676
    //   1665: aload #33
    //   1667: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1670: checkcast net/minecraft/server/level/ServerLevel
    //   1673: goto -> 1677
    //   1676: aconst_null
    //   1677: iconst_4
    //   1678: aload #33
    //   1680: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1683: invokeinterface getString : ()Ljava/lang/String;
    //   1688: aload #33
    //   1690: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1693: aload #33
    //   1695: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1698: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1701: aload #33
    //   1703: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1706: ldc 'kill @s'
    //   1708: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1711: pop
    //   1712: goto -> 2258
    //   1715: aload_0
    //   1716: aload #7
    //   1718: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1721: aload #7
    //   1723: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1726: ldc_w 'Damage'
    //   1729: ldc2_w 30.0
    //   1732: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1735: aload #7
    //   1737: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1740: ldc_w 'Range'
    //   1743: aload #7
    //   1745: invokevirtual m_20206_ : ()F
    //   1748: f2d
    //   1749: ldc2_w 1.2
    //   1752: dmul
    //   1753: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1756: aload #7
    //   1758: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1761: ldc_w 'knockback'
    //   1764: ldc2_w 0.5
    //   1767: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1770: aload #7
    //   1772: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1775: ldc_w 'projectile_type'
    //   1778: dconst_1
    //   1779: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1782: aload #7
    //   1784: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1787: ldc_w 'ignore'
    //   1790: iconst_1
    //   1791: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1794: aload_0
    //   1795: dload #13
    //   1797: dload #29
    //   1799: dload #15
    //   1801: aload #7
    //   1803: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1806: aload #7
    //   1808: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1811: ldc_w 'BlockRange'
    //   1814: aload #7
    //   1816: invokevirtual m_20206_ : ()F
    //   1819: f2d
    //   1820: ldc2_w 0.8
    //   1823: dmul
    //   1824: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1827: aload #7
    //   1829: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1832: ldc_w 'BlockDamage'
    //   1835: ldc2_w 99999.0
    //   1838: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1841: aload #7
    //   1843: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1846: ldc_w 'noParticle'
    //   1849: iconst_1
    //   1850: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1853: aload #7
    //   1855: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1858: ldc_w 'noEffect'
    //   1861: iconst_1
    //   1862: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1865: aload #7
    //   1867: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1870: ldc_w 'ExtinctionBlock'
    //   1873: iconst_1
    //   1874: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1877: aload_0
    //   1878: dload #13
    //   1880: dload #29
    //   1882: dload #15
    //   1884: aload #7
    //   1886: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1889: goto -> 2258
    //   1892: aload #7
    //   1894: astore #33
    //   1896: aload #33
    //   1898: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1901: invokevirtual m_5776_ : ()Z
    //   1904: ifne -> 1998
    //   1907: aload #33
    //   1909: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1912: ifnull -> 1998
    //   1915: aload #33
    //   1917: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1920: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1923: new net/minecraft/commands/CommandSourceStack
    //   1926: dup
    //   1927: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1930: aload #33
    //   1932: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1935: aload #33
    //   1937: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1940: aload #33
    //   1942: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1945: instanceof net/minecraft/server/level/ServerLevel
    //   1948: ifeq -> 1962
    //   1951: aload #33
    //   1953: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1956: checkcast net/minecraft/server/level/ServerLevel
    //   1959: goto -> 1963
    //   1962: aconst_null
    //   1963: iconst_4
    //   1964: aload #33
    //   1966: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1969: invokeinterface getString : ()Ljava/lang/String;
    //   1974: aload #33
    //   1976: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1979: aload #33
    //   1981: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1984: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1987: aload #33
    //   1989: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1992: ldc 'kill @s'
    //   1994: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1997: pop
    //   1998: goto -> 2258
    //   2001: aload_0
    //   2002: sipush #2001
    //   2005: dload_1
    //   2006: dload_3
    //   2007: aload #7
    //   2009: invokevirtual m_20206_ : ()F
    //   2012: fconst_0
    //   2013: fmul
    //   2014: f2d
    //   2015: dadd
    //   2016: dload #5
    //   2018: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2021: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModBlocks.JUJUTSU_BARRIER : Lnet/minecraftforge/registries/RegistryObject;
    //   2024: invokevirtual get : ()Ljava/lang/Object;
    //   2027: checkcast net/minecraft/world/level/block/Block
    //   2030: invokevirtual m_49966_ : ()Lnet/minecraft/world/level/block/state/BlockState;
    //   2033: invokestatic m_49956_ : (Lnet/minecraft/world/level/block/state/BlockState;)I
    //   2036: invokeinterface m_46796_ : (ILnet/minecraft/core/BlockPos;I)V
    //   2041: aload_0
    //   2042: instanceof net/minecraft/world/level/Level
    //   2045: ifeq -> 2158
    //   2048: aload_0
    //   2049: checkcast net/minecraft/world/level/Level
    //   2052: astore #33
    //   2054: aload #33
    //   2056: invokevirtual m_5776_ : ()Z
    //   2059: ifne -> 2113
    //   2062: aload #33
    //   2064: aconst_null
    //   2065: dload_1
    //   2066: dload_3
    //   2067: aload #7
    //   2069: invokevirtual m_20206_ : ()F
    //   2072: fconst_0
    //   2073: fmul
    //   2074: f2d
    //   2075: dadd
    //   2076: dload #5
    //   2078: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2081: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2084: new net/minecraft/resources/ResourceLocation
    //   2087: dup
    //   2088: ldc_w 'jujutsucraft:glass_crash'
    //   2091: invokespecial <init> : (Ljava/lang/String;)V
    //   2094: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2099: checkcast net/minecraft/sounds/SoundEvent
    //   2102: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2105: fconst_1
    //   2106: fconst_1
    //   2107: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2110: goto -> 2158
    //   2113: aload #33
    //   2115: dload_1
    //   2116: dload_3
    //   2117: aload #7
    //   2119: invokevirtual m_20206_ : ()F
    //   2122: fconst_0
    //   2123: fmul
    //   2124: f2d
    //   2125: dadd
    //   2126: dload #5
    //   2128: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2131: new net/minecraft/resources/ResourceLocation
    //   2134: dup
    //   2135: ldc_w 'jujutsucraft:glass_crash'
    //   2138: invokespecial <init> : (Ljava/lang/String;)V
    //   2141: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2146: checkcast net/minecraft/sounds/SoundEvent
    //   2149: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2152: fconst_1
    //   2153: fconst_1
    //   2154: iconst_0
    //   2155: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2158: aload_0
    //   2159: instanceof net/minecraft/server/level/ServerLevel
    //   2162: ifeq -> 2242
    //   2165: aload_0
    //   2166: checkcast net/minecraft/server/level/ServerLevel
    //   2169: astore #33
    //   2171: aload #33
    //   2173: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BROKEN_GLASS : Lnet/minecraftforge/registries/RegistryObject;
    //   2176: invokevirtual get : ()Ljava/lang/Object;
    //   2179: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2182: dload_1
    //   2183: dload_3
    //   2184: aload #7
    //   2186: invokevirtual m_20206_ : ()F
    //   2189: fconst_0
    //   2190: fmul
    //   2191: f2d
    //   2192: dadd
    //   2193: dload #5
    //   2195: aload #7
    //   2197: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   2200: ldc2_w 18.0
    //   2203: dmul
    //   2204: d2i
    //   2205: aload #7
    //   2207: invokevirtual m_20205_ : ()F
    //   2210: f2d
    //   2211: ldc2_w 0.25
    //   2214: dmul
    //   2215: aload #7
    //   2217: invokevirtual m_20206_ : ()F
    //   2220: f2d
    //   2221: ldc2_w 0.25
    //   2224: dmul
    //   2225: aload #7
    //   2227: invokevirtual m_20205_ : ()F
    //   2230: f2d
    //   2231: ldc2_w 0.25
    //   2234: dmul
    //   2235: ldc2_w 0.25
    //   2238: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2241: pop
    //   2242: aload #7
    //   2244: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2247: invokevirtual m_5776_ : ()Z
    //   2250: ifne -> 2258
    //   2253: aload #7
    //   2255: invokevirtual m_146870_ : ()V
    //   2258: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #31	-> 0
    //   #32	-> 5
    //   #33	-> 6
    //   #34	-> 9
    //   #35	-> 12
    //   #36	-> 15
    //   #37	-> 18
    //   #38	-> 21
    //   #39	-> 24
    //   #40	-> 27
    //   #41	-> 30
    //   #42	-> 33
    //   #43	-> 36
    //   #44	-> 39
    //   #45	-> 42
    //   #46	-> 45
    //   #47	-> 48
    //   #48	-> 56
    //   #49	-> 82
    //   #50	-> 103
    //   #51	-> 111
    //   #52	-> 116
    //   #53	-> 132
    //   #54	-> 147
    //   #55	-> 171
    //   #56	-> 225
    //   #57	-> 251
    //   #58	-> 277
    //   #61	-> 298
    //   #63	-> 330
    //   #64	-> 334
    //   #65	-> 353
    //   #66	-> 404
    //   #65	-> 432
    //   #70	-> 436
    //   #71	-> 444
    //   #73	-> 474
    //   #74	-> 478
    //   #75	-> 497
    //   #76	-> 522
    //   #75	-> 576
    //   #83	-> 580
    //   #84	-> 643
    //   #85	-> 678
    //   #86	-> 692
    //   #87	-> 727
    //   #88	-> 747
    //   #86	-> 755
    //   #90	-> 761
    //   #91	-> 768
    //   #92	-> 784
    //   #93	-> 791
    //   #94	-> 806
    //   #95	-> 821
    //   #96	-> 837
    //   #97	-> 861
    //   #98	-> 876
    //   #99	-> 891
    //   #100	-> 904
    //   #103	-> 918
    //   #104	-> 933
    //   #105	-> 948
    //   #108	-> 964
    //   #109	-> 986
    //   #110	-> 1003
    //   #111	-> 1008
    //   #112	-> 1019
    //   #113	-> 1043
    //   #115	-> 1064
    //   #116	-> 1068
    //   #117	-> 1087
    //   #118	-> 1112
    //   #117	-> 1167
    //   #123	-> 1171
    //   #124	-> 1174
    //   #125	-> 1182
    //   #126	-> 1190
    //   #127	-> 1197
    //   #128	-> 1204
    //   #129	-> 1211
    //   #130	-> 1239
    //   #131	-> 1261
    //   #132	-> 1289
    //   #133	-> 1304
    //   #135	-> 1326
    //   #136	-> 1341
    //   #138	-> 1363
    //   #139	-> 1378
    //   #142	-> 1400
    //   #143	-> 1404
    //   #144	-> 1415
    //   #145	-> 1430
    //   #147	-> 1454
    //   #149	-> 1502
    //   #150	-> 1506
    //   #151	-> 1516
    //   #152	-> 1526
    //   #153	-> 1536
    //   #154	-> 1546
    //   #155	-> 1556
    //   #156	-> 1566
    //   #157	-> 1581
    //   #158	-> 1591
    //   #163	-> 1601
    //   #165	-> 1606
    //   #166	-> 1610
    //   #167	-> 1629
    //   #168	-> 1680
    //   #167	-> 1708
    //   #170	-> 1712
    //   #173	-> 1715
    //   #174	-> 1721
    //   #175	-> 1735
    //   #176	-> 1756
    //   #177	-> 1770
    //   #178	-> 1782
    //   #179	-> 1794
    //   #180	-> 1806
    //   #181	-> 1827
    //   #182	-> 1841
    //   #183	-> 1853
    //   #184	-> 1865
    //   #185	-> 1877
    //   #189	-> 1892
    //   #190	-> 1896
    //   #191	-> 1915
    //   #192	-> 1966
    //   #191	-> 1994
    //   #194	-> 1998
    //   #197	-> 2001
    //   #198	-> 2041
    //   #199	-> 2054
    //   #200	-> 2062
    //   #202	-> 2113
    //   #205	-> 2158
    //   #206	-> 2171
    //   #207	-> 2217
    //   #206	-> 2238
    //   #208	-> 2242
    //   #209	-> 2253
    //   #211	-> 2258
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   71	32	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   186	8	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   211	8	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   240	11	35	_livEnt9	Lnet/minecraft/world/entity/LivingEntity;
    //   266	32	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   334	102	34	_ent	Lnet/minecraft/world/entity/Entity;
    //   313	123	33	_livEnt11	Lnet/minecraft/world/entity/LivingEntity;
    //   478	102	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   595	40	33	_livingEntity15	Lnet/minecraft/world/entity/LivingEntity;
    //   707	40	35	_livingEntity16	Lnet/minecraft/world/entity/LivingEntity;
    //   658	103	34	_livingEntity17	Lnet/minecraft/world/entity/LivingEntity;
    //   1068	103	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   1430	24	34	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   1404	50	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   1581	20	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1506	95	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   1610	102	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   1896	102	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   2054	104	33	_level	Lnet/minecraft/world/level/Level;
    //   2171	71	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   0	2259	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2259	1	x	D
    //   0	2259	3	y	D
    //   0	2259	5	z	D
    //   0	2259	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2250	8	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	2247	9	logic_a	Z
    //   15	2244	10	LogicOwner	Z
    //   18	2241	11	x_target	D
    //   21	2238	13	x_pos	D
    //   24	2235	15	z_pos	D
    //   27	2232	17	y_target	D
    //   30	2229	19	z_target	D
    //   33	2226	21	yaw	D
    //   36	2223	23	y_power	D
    //   39	2220	25	z_power	D
    //   42	2217	27	x_power	D
    //   45	2214	29	y_pos	D
    //   48	2211	31	pitch	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AITrueSphereProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */