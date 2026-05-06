package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class InstantSpiritBodyofDistortedKillingEffectEffectExpiresProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, double amplifier) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #10
    //   9: dconst_0
    //   10: dstore #11
    //   12: dload #8
    //   14: dconst_1
    //   15: dadd
    //   16: dstore #11
    //   18: dload #11
    //   20: dconst_0
    //   21: dcmpl
    //   22: ifle -> 204
    //   25: aload #7
    //   27: instanceof net/minecraft/world/entity/LivingEntity
    //   30: ifeq -> 116
    //   33: aload #7
    //   35: checkcast net/minecraft/world/entity/LivingEntity
    //   38: astore #13
    //   40: aload #13
    //   42: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   45: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   48: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   51: ifeq -> 116
    //   54: aload #13
    //   56: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   59: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   62: aload #7
    //   64: instanceof net/minecraft/world/entity/LivingEntity
    //   67: ifeq -> 105
    //   70: aload #7
    //   72: checkcast net/minecraft/world/entity/LivingEntity
    //   75: astore #14
    //   77: aload #14
    //   79: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   82: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   85: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   88: ifeq -> 105
    //   91: aload #14
    //   93: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   96: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   99: invokevirtual m_22115_ : ()D
    //   102: goto -> 106
    //   105: dconst_0
    //   106: dload #11
    //   108: ldc2_w 0.6
    //   111: dmul
    //   112: dsub
    //   113: invokevirtual m_22100_ : (D)V
    //   116: aload #7
    //   118: instanceof net/minecraft/world/entity/LivingEntity
    //   121: ifeq -> 204
    //   124: aload #7
    //   126: checkcast net/minecraft/world/entity/LivingEntity
    //   129: astore #13
    //   131: aload #13
    //   133: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   136: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22278_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   139: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   142: ifeq -> 204
    //   145: aload #13
    //   147: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22278_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   150: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   153: aload #7
    //   155: instanceof net/minecraft/world/entity/LivingEntity
    //   158: ifeq -> 196
    //   161: aload #7
    //   163: checkcast net/minecraft/world/entity/LivingEntity
    //   166: astore #14
    //   168: aload #14
    //   170: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   173: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22278_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   176: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   179: ifeq -> 196
    //   182: aload #14
    //   184: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22278_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   187: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   190: invokevirtual m_22115_ : ()D
    //   193: goto -> 197
    //   196: dconst_0
    //   197: ldc2_w 2.0
    //   200: dsub
    //   201: invokevirtual m_22100_ : (D)V
    //   204: aload #7
    //   206: instanceof net/minecraft/world/entity/player/Player
    //   209: ifeq -> 246
    //   212: iconst_1
    //   213: istore #13
    //   215: aload #7
    //   217: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   220: aconst_null
    //   221: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   224: iload #13
    //   226: aload #7
    //   228: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   233: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   236: aload_0
    //   237: dload_1
    //   238: dload_3
    //   239: dload #5
    //   241: aload #7
    //   243: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   246: aload #7
    //   248: instanceof net/minecraft/world/entity/player/Player
    //   251: istore #10
    //   253: iload #10
    //   255: ifeq -> 579
    //   258: aload #7
    //   260: astore #13
    //   262: aload #13
    //   264: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   267: invokevirtual m_5776_ : ()Z
    //   270: ifne -> 364
    //   273: aload #13
    //   275: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   278: ifnull -> 364
    //   281: aload #13
    //   283: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   286: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   289: new net/minecraft/commands/CommandSourceStack
    //   292: dup
    //   293: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   296: aload #13
    //   298: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   301: aload #13
    //   303: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   306: aload #13
    //   308: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   311: instanceof net/minecraft/server/level/ServerLevel
    //   314: ifeq -> 328
    //   317: aload #13
    //   319: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   322: checkcast net/minecraft/server/level/ServerLevel
    //   325: goto -> 329
    //   328: aconst_null
    //   329: iconst_4
    //   330: aload #13
    //   332: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   335: invokeinterface getString : ()Ljava/lang/String;
    //   340: aload #13
    //   342: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   345: aload #13
    //   347: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   350: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   353: aload #13
    //   355: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   358: ldc 'clear @s jujutsucraft:armor_instant_spirit_bodyof_distorted_killing_helmet'
    //   360: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   363: pop
    //   364: aload #7
    //   366: astore #13
    //   368: aload #13
    //   370: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   373: invokevirtual m_5776_ : ()Z
    //   376: ifne -> 470
    //   379: aload #13
    //   381: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   384: ifnull -> 470
    //   387: aload #13
    //   389: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   392: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   395: new net/minecraft/commands/CommandSourceStack
    //   398: dup
    //   399: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   402: aload #13
    //   404: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   407: aload #13
    //   409: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   412: aload #13
    //   414: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   417: instanceof net/minecraft/server/level/ServerLevel
    //   420: ifeq -> 434
    //   423: aload #13
    //   425: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   428: checkcast net/minecraft/server/level/ServerLevel
    //   431: goto -> 435
    //   434: aconst_null
    //   435: iconst_4
    //   436: aload #13
    //   438: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   441: invokeinterface getString : ()Ljava/lang/String;
    //   446: aload #13
    //   448: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   451: aload #13
    //   453: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   456: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   459: aload #13
    //   461: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   464: ldc 'clear @s jujutsucraft:armor_instant_spirit_bodyof_distorted_killing_chestplate'
    //   466: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   469: pop
    //   470: aload #7
    //   472: astore #13
    //   474: aload #13
    //   476: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   479: invokevirtual m_5776_ : ()Z
    //   482: ifne -> 576
    //   485: aload #13
    //   487: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   490: ifnull -> 576
    //   493: aload #13
    //   495: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   498: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   501: new net/minecraft/commands/CommandSourceStack
    //   504: dup
    //   505: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   508: aload #13
    //   510: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   513: aload #13
    //   515: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   518: aload #13
    //   520: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   523: instanceof net/minecraft/server/level/ServerLevel
    //   526: ifeq -> 540
    //   529: aload #13
    //   531: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   534: checkcast net/minecraft/server/level/ServerLevel
    //   537: goto -> 541
    //   540: aconst_null
    //   541: iconst_4
    //   542: aload #13
    //   544: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   547: invokeinterface getString : ()Ljava/lang/String;
    //   552: aload #13
    //   554: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   557: aload #13
    //   559: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   562: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   565: aload #13
    //   567: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   570: ldc 'clear @s jujutsucraft:armor_instant_spirit_bodyof_distorted_killing_leggings'
    //   572: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   575: pop
    //   576: goto -> 897
    //   579: aload #7
    //   581: astore #13
    //   583: aload #13
    //   585: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   588: invokevirtual m_5776_ : ()Z
    //   591: ifne -> 685
    //   594: aload #13
    //   596: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   599: ifnull -> 685
    //   602: aload #13
    //   604: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   607: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   610: new net/minecraft/commands/CommandSourceStack
    //   613: dup
    //   614: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   617: aload #13
    //   619: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   622: aload #13
    //   624: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   627: aload #13
    //   629: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   632: instanceof net/minecraft/server/level/ServerLevel
    //   635: ifeq -> 649
    //   638: aload #13
    //   640: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   643: checkcast net/minecraft/server/level/ServerLevel
    //   646: goto -> 650
    //   649: aconst_null
    //   650: iconst_4
    //   651: aload #13
    //   653: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   656: invokeinterface getString : ()Ljava/lang/String;
    //   661: aload #13
    //   663: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   666: aload #13
    //   668: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   671: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   674: aload #13
    //   676: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   679: ldc 'item replace entity @s armor.head with air'
    //   681: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   684: pop
    //   685: aload #7
    //   687: astore #13
    //   689: aload #13
    //   691: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   694: invokevirtual m_5776_ : ()Z
    //   697: ifne -> 791
    //   700: aload #13
    //   702: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   705: ifnull -> 791
    //   708: aload #13
    //   710: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   713: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   716: new net/minecraft/commands/CommandSourceStack
    //   719: dup
    //   720: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   723: aload #13
    //   725: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   728: aload #13
    //   730: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   733: aload #13
    //   735: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   738: instanceof net/minecraft/server/level/ServerLevel
    //   741: ifeq -> 755
    //   744: aload #13
    //   746: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   749: checkcast net/minecraft/server/level/ServerLevel
    //   752: goto -> 756
    //   755: aconst_null
    //   756: iconst_4
    //   757: aload #13
    //   759: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   762: invokeinterface getString : ()Ljava/lang/String;
    //   767: aload #13
    //   769: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   772: aload #13
    //   774: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   777: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   780: aload #13
    //   782: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   785: ldc 'item replace entity @s armor.chest with air'
    //   787: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   790: pop
    //   791: aload #7
    //   793: astore #13
    //   795: aload #13
    //   797: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   800: invokevirtual m_5776_ : ()Z
    //   803: ifne -> 897
    //   806: aload #13
    //   808: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   811: ifnull -> 897
    //   814: aload #13
    //   816: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   819: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   822: new net/minecraft/commands/CommandSourceStack
    //   825: dup
    //   826: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   829: aload #13
    //   831: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   834: aload #13
    //   836: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   839: aload #13
    //   841: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   844: instanceof net/minecraft/server/level/ServerLevel
    //   847: ifeq -> 861
    //   850: aload #13
    //   852: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   855: checkcast net/minecraft/server/level/ServerLevel
    //   858: goto -> 862
    //   861: aconst_null
    //   862: iconst_4
    //   863: aload #13
    //   865: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   868: invokeinterface getString : ()Ljava/lang/String;
    //   873: aload #13
    //   875: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   878: aload #13
    //   880: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   883: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   886: aload #13
    //   888: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   891: ldc 'item replace entity @s armor.legs with air'
    //   893: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   896: pop
    //   897: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #16	-> 0
    //   #17	-> 5
    //   #18	-> 6
    //   #19	-> 9
    //   #20	-> 12
    //   #21	-> 18
    //   #22	-> 25
    //   #23	-> 54
    //   #24	-> 62
    //   #23	-> 113
    //   #25	-> 116
    //   #26	-> 145
    //   #27	-> 153
    //   #26	-> 201
    //   #29	-> 204
    //   #31	-> 212
    //   #32	-> 215
    //   #37	-> 236
    //   #39	-> 246
    //   #40	-> 253
    //   #42	-> 258
    //   #43	-> 262
    //   #44	-> 281
    //   #45	-> 332
    //   #44	-> 360
    //   #49	-> 364
    //   #50	-> 368
    //   #51	-> 387
    //   #52	-> 438
    //   #51	-> 466
    //   #56	-> 470
    //   #57	-> 474
    //   #58	-> 493
    //   #59	-> 544
    //   #58	-> 572
    //   #61	-> 576
    //   #64	-> 579
    //   #65	-> 583
    //   #66	-> 602
    //   #67	-> 653
    //   #66	-> 681
    //   #71	-> 685
    //   #72	-> 689
    //   #73	-> 708
    //   #74	-> 759
    //   #73	-> 787
    //   #78	-> 791
    //   #79	-> 795
    //   #80	-> 814
    //   #81	-> 865
    //   #80	-> 893
    //   #85	-> 897
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   77	28	14	_livingEntity0	Lnet/minecraft/world/entity/LivingEntity;
    //   40	76	13	_livingEntity1	Lnet/minecraft/world/entity/LivingEntity;
    //   168	28	14	_livingEntity2	Lnet/minecraft/world/entity/LivingEntity;
    //   131	73	13	_livingEntity3	Lnet/minecraft/world/entity/LivingEntity;
    //   215	21	13	_setval	Z
    //   262	102	13	_ent	Lnet/minecraft/world/entity/Entity;
    //   368	102	13	_ent	Lnet/minecraft/world/entity/Entity;
    //   474	102	13	_ent	Lnet/minecraft/world/entity/Entity;
    //   583	102	13	_ent	Lnet/minecraft/world/entity/Entity;
    //   689	102	13	_ent	Lnet/minecraft/world/entity/Entity;
    //   795	102	13	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	898	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	898	1	x	D
    //   0	898	3	y	D
    //   0	898	5	z	D
    //   0	898	7	entity	Lnet/minecraft/world/entity/Entity;
    //   0	898	8	amplifier	D
    //   9	889	10	Player	Z
    //   12	886	11	num_level	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\InstantSpiritBodyofDistortedKillingEffectEffectExpiresProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */