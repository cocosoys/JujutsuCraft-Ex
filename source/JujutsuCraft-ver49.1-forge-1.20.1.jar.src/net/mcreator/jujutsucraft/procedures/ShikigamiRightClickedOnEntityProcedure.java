package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class ShikigamiRightClickedOnEntityProcedure {
  public static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnull -> 8
    //   4: aload_2
    //   5: ifnonnull -> 9
    //   8: return
    //   9: aload_2
    //   10: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   13: aload_1
    //   14: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   17: ldc 'OWNER_UUID'
    //   19: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   22: invokevirtual equals : (Ljava/lang/Object;)Z
    //   25: ifne -> 79
    //   28: aload_2
    //   29: instanceof net/minecraft/world/entity/player/Player
    //   32: ifeq -> 53
    //   35: aload_2
    //   36: checkcast net/minecraft/world/entity/player/Player
    //   39: astore_3
    //   40: aload_3
    //   41: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   44: getfield f_35937_ : Z
    //   47: ifeq -> 53
    //   50: goto -> 79
    //   53: aload_1
    //   54: instanceof net/mcreator/jujutsucraft/entity/EntityBroomEntity
    //   57: ifeq -> 922
    //   60: aload_0
    //   61: aload_1
    //   62: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   65: ldc 'OWNER_UUID'
    //   67: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   70: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   73: instanceof net/minecraft/world/entity/LivingEntity
    //   76: ifne -> 922
    //   79: aload_1
    //   80: instanceof net/mcreator/jujutsucraft/entity/Doll1Entity
    //   83: ifeq -> 179
    //   86: aload_2
    //   87: invokevirtual m_6144_ : ()Z
    //   90: ifeq -> 922
    //   93: aload_2
    //   94: instanceof net/minecraft/world/entity/LivingEntity
    //   97: ifeq -> 115
    //   100: aload_2
    //   101: checkcast net/minecraft/world/entity/LivingEntity
    //   104: astore #4
    //   106: aload #4
    //   108: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   111: iconst_1
    //   112: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   115: aload_1
    //   116: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   119: invokevirtual m_5776_ : ()Z
    //   122: ifne -> 129
    //   125: aload_1
    //   126: invokevirtual m_146870_ : ()V
    //   129: aload_2
    //   130: instanceof net/minecraft/world/entity/player/Player
    //   133: ifeq -> 176
    //   136: aload_2
    //   137: checkcast net/minecraft/world/entity/player/Player
    //   140: astore #4
    //   142: new net/minecraft/world/item/ItemStack
    //   145: dup
    //   146: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ITEM_DOLL : Lnet/minecraftforge/registries/RegistryObject;
    //   149: invokevirtual get : ()Ljava/lang/Object;
    //   152: checkcast net/minecraft/world/level/ItemLike
    //   155: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   158: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   161: astore #5
    //   163: aload #5
    //   165: iconst_1
    //   166: invokevirtual m_41764_ : (I)V
    //   169: aload #4
    //   171: aload #5
    //   173: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   176: goto -> 922
    //   179: aload_1
    //   180: instanceof net/mcreator/jujutsucraft/entity/EntityBroomEntity
    //   183: ifeq -> 279
    //   186: aload_2
    //   187: invokevirtual m_6144_ : ()Z
    //   190: ifeq -> 922
    //   193: aload_2
    //   194: instanceof net/minecraft/world/entity/LivingEntity
    //   197: ifeq -> 215
    //   200: aload_2
    //   201: checkcast net/minecraft/world/entity/LivingEntity
    //   204: astore #4
    //   206: aload #4
    //   208: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   211: iconst_1
    //   212: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   215: aload_1
    //   216: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   219: invokevirtual m_5776_ : ()Z
    //   222: ifne -> 229
    //   225: aload_1
    //   226: invokevirtual m_146870_ : ()V
    //   229: aload_2
    //   230: instanceof net/minecraft/world/entity/player/Player
    //   233: ifeq -> 276
    //   236: aload_2
    //   237: checkcast net/minecraft/world/entity/player/Player
    //   240: astore #4
    //   242: new net/minecraft/world/item/ItemStack
    //   245: dup
    //   246: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.BROOM : Lnet/minecraftforge/registries/RegistryObject;
    //   249: invokevirtual get : ()Ljava/lang/Object;
    //   252: checkcast net/minecraft/world/level/ItemLike
    //   255: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   258: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   261: astore #5
    //   263: aload #5
    //   265: iconst_1
    //   266: invokevirtual m_41764_ : (I)V
    //   269: aload #4
    //   271: aload #5
    //   273: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   276: goto -> 922
    //   279: aload_1
    //   280: instanceof net/mcreator/jujutsucraft/entity/MoonDregsEntity
    //   283: ifne -> 321
    //   286: aload_1
    //   287: instanceof net/mcreator/jujutsucraft/entity/ShikigamiHeterocephalusGlaberEntity
    //   290: ifne -> 321
    //   293: aload_1
    //   294: instanceof net/mcreator/jujutsucraft/entity/ShikigamiPterosaurEntity
    //   297: ifne -> 321
    //   300: aload_1
    //   301: instanceof net/mcreator/jujutsucraft/entity/RozetsuShikigamiEntity
    //   304: ifne -> 321
    //   307: aload_1
    //   308: instanceof net/mcreator/jujutsucraft/entity/RozetsuShikigamiVesselEntity
    //   311: ifne -> 321
    //   314: aload_1
    //   315: instanceof net/mcreator/jujutsucraft/entity/RozetsuShikigamiVessel2Entity
    //   318: ifeq -> 601
    //   321: aload_2
    //   322: invokevirtual m_6144_ : ()Z
    //   325: ifeq -> 585
    //   328: aload_2
    //   329: instanceof net/minecraft/world/entity/LivingEntity
    //   332: ifeq -> 350
    //   335: aload_2
    //   336: checkcast net/minecraft/world/entity/LivingEntity
    //   339: astore #4
    //   341: aload #4
    //   343: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   346: iconst_1
    //   347: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   350: aload_2
    //   351: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   354: aconst_null
    //   355: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   358: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   361: dup
    //   362: invokespecial <init> : ()V
    //   365: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   368: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   371: getfield PlayerCursePowerChange : D
    //   374: aload_1
    //   375: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   378: ldc 'BaseCursePower'
    //   380: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   383: aload_1
    //   384: instanceof net/minecraft/world/entity/LivingEntity
    //   387: ifeq -> 404
    //   390: aload_1
    //   391: checkcast net/minecraft/world/entity/LivingEntity
    //   394: astore #7
    //   396: aload #7
    //   398: invokevirtual m_21223_ : ()F
    //   401: goto -> 406
    //   404: ldc -1.0
    //   406: fconst_1
    //   407: invokestatic max : (FF)F
    //   410: aload_1
    //   411: instanceof net/minecraft/world/entity/LivingEntity
    //   414: ifeq -> 431
    //   417: aload_1
    //   418: checkcast net/minecraft/world/entity/LivingEntity
    //   421: astore #6
    //   423: aload #6
    //   425: invokevirtual m_21233_ : ()F
    //   428: goto -> 433
    //   431: ldc -1.0
    //   433: fconst_1
    //   434: invokestatic max : (FF)F
    //   437: fdiv
    //   438: f2d
    //   439: dmul
    //   440: dadd
    //   441: dstore #4
    //   443: aload_2
    //   444: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   447: aconst_null
    //   448: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   451: dload #4
    //   453: aload_2
    //   454: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   459: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   462: aload_1
    //   463: astore #4
    //   465: aload #4
    //   467: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   470: invokevirtual m_5776_ : ()Z
    //   473: ifne -> 568
    //   476: aload #4
    //   478: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   481: ifnull -> 568
    //   484: aload #4
    //   486: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   489: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   492: new net/minecraft/commands/CommandSourceStack
    //   495: dup
    //   496: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   499: aload #4
    //   501: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   504: aload #4
    //   506: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   509: aload #4
    //   511: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   514: instanceof net/minecraft/server/level/ServerLevel
    //   517: ifeq -> 531
    //   520: aload #4
    //   522: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   525: checkcast net/minecraft/server/level/ServerLevel
    //   528: goto -> 532
    //   531: aconst_null
    //   532: iconst_4
    //   533: aload #4
    //   535: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   538: invokeinterface getString : ()Ljava/lang/String;
    //   543: aload #4
    //   545: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   548: aload #4
    //   550: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   553: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   556: aload #4
    //   558: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   561: ldc_w 'kill @s'
    //   564: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   567: pop
    //   568: aload_1
    //   569: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   572: invokevirtual m_5776_ : ()Z
    //   575: ifne -> 922
    //   578: aload_1
    //   579: invokevirtual m_146870_ : ()V
    //   582: goto -> 922
    //   585: aload_1
    //   586: instanceof net/mcreator/jujutsucraft/entity/MoonDregsEntity
    //   589: ifeq -> 922
    //   592: aload_2
    //   593: aload_1
    //   594: invokevirtual m_20329_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   597: pop
    //   598: goto -> 922
    //   601: aload_2
    //   602: instanceof net/minecraft/world/entity/LivingEntity
    //   605: ifeq -> 631
    //   608: aload_2
    //   609: checkcast net/minecraft/world/entity/LivingEntity
    //   612: astore #4
    //   614: aload #4
    //   616: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   619: invokevirtual get : ()Ljava/lang/Object;
    //   622: checkcast net/minecraft/world/effect/MobEffect
    //   625: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   628: ifne -> 922
    //   631: aload_2
    //   632: instanceof net/minecraft/world/entity/LivingEntity
    //   635: ifeq -> 661
    //   638: aload_2
    //   639: checkcast net/minecraft/world/entity/LivingEntity
    //   642: astore #5
    //   644: aload #5
    //   646: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   649: invokevirtual get : ()Ljava/lang/Object;
    //   652: checkcast net/minecraft/world/effect/MobEffect
    //   655: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   658: ifne -> 922
    //   661: aload_2
    //   662: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   665: aconst_null
    //   666: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   669: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   672: dup
    //   673: invokespecial <init> : ()V
    //   676: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   679: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   682: getfield PlayerCurseTechnique : D
    //   685: ldc2_w 15.0
    //   688: dcmpl
    //   689: ifeq -> 723
    //   692: aload_2
    //   693: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   696: aconst_null
    //   697: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   700: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   703: dup
    //   704: invokespecial <init> : ()V
    //   707: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   710: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   713: getfield PlayerCurseTechnique2 : D
    //   716: ldc2_w 15.0
    //   719: dcmpl
    //   720: ifne -> 922
    //   723: aload_1
    //   724: instanceof net/mcreator/jujutsucraft/entity/HumanCarEntity
    //   727: ifeq -> 832
    //   730: aload_2
    //   731: invokevirtual m_6144_ : ()Z
    //   734: ifeq -> 823
    //   737: aload_2
    //   738: instanceof net/minecraft/world/entity/LivingEntity
    //   741: ifeq -> 759
    //   744: aload_2
    //   745: checkcast net/minecraft/world/entity/LivingEntity
    //   748: astore #6
    //   750: aload #6
    //   752: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   755: iconst_1
    //   756: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   759: aload_1
    //   760: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   763: invokevirtual m_5776_ : ()Z
    //   766: ifne -> 773
    //   769: aload_1
    //   770: invokevirtual m_146870_ : ()V
    //   773: aload_2
    //   774: instanceof net/minecraft/world/entity/player/Player
    //   777: ifeq -> 820
    //   780: aload_2
    //   781: checkcast net/minecraft/world/entity/player/Player
    //   784: astore #6
    //   786: new net/minecraft/world/item/ItemStack
    //   789: dup
    //   790: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.HUMAN_STOCK_CAR : Lnet/minecraftforge/registries/RegistryObject;
    //   793: invokevirtual get : ()Ljava/lang/Object;
    //   796: checkcast net/minecraft/world/level/ItemLike
    //   799: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   802: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   805: astore #7
    //   807: aload #7
    //   809: iconst_1
    //   810: invokevirtual m_41764_ : (I)V
    //   813: aload #6
    //   815: aload #7
    //   817: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   820: goto -> 922
    //   823: aload_2
    //   824: aload_1
    //   825: invokevirtual m_20329_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   828: pop
    //   829: goto -> 922
    //   832: aload_2
    //   833: invokevirtual m_6144_ : ()Z
    //   836: ifeq -> 922
    //   839: aload_2
    //   840: instanceof net/minecraft/world/entity/LivingEntity
    //   843: ifeq -> 861
    //   846: aload_2
    //   847: checkcast net/minecraft/world/entity/LivingEntity
    //   850: astore #6
    //   852: aload #6
    //   854: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   857: iconst_1
    //   858: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   861: aload_1
    //   862: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   865: invokevirtual m_5776_ : ()Z
    //   868: ifne -> 875
    //   871: aload_1
    //   872: invokevirtual m_146870_ : ()V
    //   875: aload_2
    //   876: instanceof net/minecraft/world/entity/player/Player
    //   879: ifeq -> 922
    //   882: aload_2
    //   883: checkcast net/minecraft/world/entity/player/Player
    //   886: astore #6
    //   888: new net/minecraft/world/item/ItemStack
    //   891: dup
    //   892: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.HUMAN_STOCK : Lnet/minecraftforge/registries/RegistryObject;
    //   895: invokevirtual get : ()Ljava/lang/Object;
    //   898: checkcast net/minecraft/world/level/ItemLike
    //   901: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   904: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   907: astore #7
    //   909: aload #7
    //   911: iconst_1
    //   912: invokevirtual m_41764_ : (I)V
    //   915: aload #6
    //   917: aload #7
    //   919: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   922: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #30	-> 0
    //   #31	-> 8
    //   #32	-> 9
    //   #33	-> 62
    //   #34	-> 79
    //   #35	-> 86
    //   #36	-> 93
    //   #37	-> 106
    //   #38	-> 115
    //   #39	-> 125
    //   #40	-> 129
    //   #41	-> 142
    //   #42	-> 163
    //   #43	-> 169
    //   #44	-> 176
    //   #46	-> 179
    //   #47	-> 186
    //   #48	-> 193
    //   #49	-> 206
    //   #50	-> 215
    //   #51	-> 225
    //   #52	-> 229
    //   #53	-> 242
    //   #54	-> 263
    //   #55	-> 269
    //   #56	-> 276
    //   #58	-> 279
    //   #60	-> 321
    //   #61	-> 328
    //   #62	-> 341
    //   #65	-> 350
    //   #64	-> 355
    //   #65	-> 375
    //   #66	-> 383
    //   #67	-> 443
    //   #73	-> 462
    //   #74	-> 465
    //   #75	-> 484
    //   #76	-> 535
    //   #75	-> 564
    //   #79	-> 568
    //   #80	-> 578
    //   #82	-> 585
    //   #83	-> 592
    //   #87	-> 601
    //   #88	-> 638
    //   #89	-> 661
    //   #90	-> 697
    //   #91	-> 723
    //   #92	-> 730
    //   #93	-> 737
    //   #94	-> 750
    //   #95	-> 759
    //   #96	-> 769
    //   #97	-> 773
    //   #98	-> 786
    //   #99	-> 807
    //   #100	-> 813
    //   #101	-> 820
    //   #103	-> 823
    //   #106	-> 832
    //   #107	-> 839
    //   #108	-> 852
    //   #109	-> 861
    //   #110	-> 871
    //   #111	-> 875
    //   #112	-> 888
    //   #113	-> 909
    //   #114	-> 915
    //   #122	-> 922
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   40	13	3	_plr	Lnet/minecraft/world/entity/player/Player;
    //   106	9	4	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   163	13	5	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   142	34	4	_player	Lnet/minecraft/world/entity/player/Player;
    //   206	9	4	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   263	13	5	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   242	34	4	_player	Lnet/minecraft/world/entity/player/Player;
    //   341	9	4	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   396	8	7	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   423	8	6	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   443	19	4	_setval	D
    //   465	103	4	_ent	Lnet/minecraft/world/entity/Entity;
    //   614	17	4	_livEnt32	Lnet/minecraft/world/entity/LivingEntity;
    //   644	17	5	_livEnt33	Lnet/minecraft/world/entity/LivingEntity;
    //   750	9	6	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   807	13	7	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   786	34	6	_player	Lnet/minecraft/world/entity/player/Player;
    //   852	9	6	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   909	13	7	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   888	34	6	_player	Lnet/minecraft/world/entity/player/Player;
    //   0	923	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	923	1	entity	Lnet/minecraft/world/entity/Entity;
    //   0	923	2	sourceentity	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ShikigamiRightClickedOnEntityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */