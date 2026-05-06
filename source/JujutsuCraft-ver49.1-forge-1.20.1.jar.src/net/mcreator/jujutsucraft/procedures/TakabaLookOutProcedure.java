package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TakabaLookOutProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: iconst_0
    //   10: istore #4
    //   12: dconst_0
    //   13: dstore #5
    //   15: dconst_0
    //   16: dstore #7
    //   18: dconst_0
    //   19: dstore #9
    //   21: dconst_0
    //   22: dstore #11
    //   24: dconst_0
    //   25: dstore #13
    //   27: dconst_0
    //   28: dstore #15
    //   30: dconst_0
    //   31: dstore #17
    //   33: aconst_null
    //   34: astore #19
    //   36: aload_1
    //   37: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   40: ldc 'friend_num'
    //   42: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   45: dconst_0
    //   46: dcmpl
    //   47: ifne -> 62
    //   50: aload_1
    //   51: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   54: ldc 'friend_num'
    //   56: invokestatic random : ()D
    //   59: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   62: aload_1
    //   63: instanceof net/minecraft/world/entity/Mob
    //   66: ifeq -> 83
    //   69: aload_1
    //   70: checkcast net/minecraft/world/entity/Mob
    //   73: astore #20
    //   75: aload #20
    //   77: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   80: goto -> 84
    //   83: aconst_null
    //   84: instanceof net/minecraft/world/entity/LivingEntity
    //   87: ifeq -> 212
    //   90: aload_1
    //   91: instanceof net/minecraft/world/entity/Mob
    //   94: ifeq -> 111
    //   97: aload_1
    //   98: checkcast net/minecraft/world/entity/Mob
    //   101: astore #21
    //   103: aload #21
    //   105: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   108: goto -> 112
    //   111: aconst_null
    //   112: invokevirtual m_20185_ : ()D
    //   115: dstore #5
    //   117: aload_1
    //   118: instanceof net/minecraft/world/entity/Mob
    //   121: ifeq -> 138
    //   124: aload_1
    //   125: checkcast net/minecraft/world/entity/Mob
    //   128: astore #22
    //   130: aload #22
    //   132: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   135: goto -> 139
    //   138: aconst_null
    //   139: invokevirtual m_20186_ : ()D
    //   142: aload_1
    //   143: instanceof net/minecraft/world/entity/Mob
    //   146: ifeq -> 163
    //   149: aload_1
    //   150: checkcast net/minecraft/world/entity/Mob
    //   153: astore #21
    //   155: aload #21
    //   157: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   160: goto -> 164
    //   163: aconst_null
    //   164: invokevirtual m_20206_ : ()F
    //   167: f2d
    //   168: ldc2_w 0.5
    //   171: dmul
    //   172: dadd
    //   173: dstore #7
    //   175: aload_1
    //   176: instanceof net/minecraft/world/entity/Mob
    //   179: ifeq -> 196
    //   182: aload_1
    //   183: checkcast net/minecraft/world/entity/Mob
    //   186: astore #21
    //   188: aload #21
    //   190: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   193: goto -> 197
    //   196: aconst_null
    //   197: invokevirtual m_20189_ : ()D
    //   200: dstore #9
    //   202: dload #5
    //   204: dload #7
    //   206: dload #9
    //   208: aload_1
    //   209: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   212: aload_1
    //   213: invokevirtual m_20159_ : ()Z
    //   216: ifeq -> 235
    //   219: aload_1
    //   220: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   223: instanceof net/minecraft/world/entity/LivingEntity
    //   226: ifeq -> 235
    //   229: aload_1
    //   230: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   233: astore #19
    //   235: aload #19
    //   237: instanceof net/minecraft/world/entity/LivingEntity
    //   240: ifne -> 620
    //   243: aload_1
    //   244: invokevirtual m_20185_ : ()D
    //   247: dstore #5
    //   249: aload_1
    //   250: invokevirtual m_20186_ : ()D
    //   253: dstore #7
    //   255: aload_1
    //   256: invokevirtual m_20189_ : ()D
    //   259: dstore #9
    //   261: aload_0
    //   262: instanceof net/minecraft/server/level/ServerLevel
    //   265: ifeq -> 620
    //   268: aload_0
    //   269: checkcast net/minecraft/server/level/ServerLevel
    //   272: astore #20
    //   274: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.TRUCK : Lnet/minecraftforge/registries/RegistryObject;
    //   277: invokevirtual get : ()Ljava/lang/Object;
    //   280: checkcast net/minecraft/world/entity/EntityType
    //   283: aload #20
    //   285: aconst_null
    //   286: aconst_null
    //   287: dload #5
    //   289: dload #7
    //   291: dload #9
    //   293: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   296: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   299: iconst_0
    //   300: iconst_0
    //   301: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   304: astore #21
    //   306: aload #21
    //   308: ifnull -> 620
    //   311: aload #21
    //   313: aload_0
    //   314: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   319: invokeinterface m_188501_ : ()F
    //   324: ldc 360.0
    //   326: fmul
    //   327: invokevirtual m_146922_ : (F)V
    //   330: aload #21
    //   332: astore #22
    //   334: aload #22
    //   336: aload_1
    //   337: invokevirtual m_146908_ : ()F
    //   340: invokevirtual m_146922_ : (F)V
    //   343: aload #22
    //   345: aload_1
    //   346: invokevirtual m_146909_ : ()F
    //   349: invokevirtual m_146926_ : (F)V
    //   352: aload #22
    //   354: aload #22
    //   356: invokevirtual m_146908_ : ()F
    //   359: invokevirtual m_5618_ : (F)V
    //   362: aload #22
    //   364: aload #22
    //   366: invokevirtual m_146908_ : ()F
    //   369: invokevirtual m_5616_ : (F)V
    //   372: aload #22
    //   374: aload #22
    //   376: invokevirtual m_146908_ : ()F
    //   379: putfield f_19859_ : F
    //   382: aload #22
    //   384: aload #22
    //   386: invokevirtual m_146909_ : ()F
    //   389: putfield f_19860_ : F
    //   392: aload #22
    //   394: instanceof net/minecraft/world/entity/LivingEntity
    //   397: ifeq -> 427
    //   400: aload #22
    //   402: checkcast net/minecraft/world/entity/LivingEntity
    //   405: astore #23
    //   407: aload #23
    //   409: aload #23
    //   411: invokevirtual m_146908_ : ()F
    //   414: putfield f_20884_ : F
    //   417: aload #23
    //   419: aload #23
    //   421: invokevirtual m_146908_ : ()F
    //   424: putfield f_20886_ : F
    //   427: aload #21
    //   429: astore #22
    //   431: aload #22
    //   433: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   436: invokevirtual m_5776_ : ()Z
    //   439: ifne -> 533
    //   442: aload #22
    //   444: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   447: ifnull -> 533
    //   450: aload #22
    //   452: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   455: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   458: new net/minecraft/commands/CommandSourceStack
    //   461: dup
    //   462: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   465: aload #22
    //   467: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   470: aload #22
    //   472: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   475: aload #22
    //   477: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   480: instanceof net/minecraft/server/level/ServerLevel
    //   483: ifeq -> 497
    //   486: aload #22
    //   488: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   491: checkcast net/minecraft/server/level/ServerLevel
    //   494: goto -> 498
    //   497: aconst_null
    //   498: iconst_4
    //   499: aload #22
    //   501: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   504: invokeinterface getString : ()Ljava/lang/String;
    //   509: aload #22
    //   511: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   514: aload #22
    //   516: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   519: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   522: aload #22
    //   524: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   527: ldc 'data merge entity @s {Invulnerable:1b}'
    //   529: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   532: pop
    //   533: aload #21
    //   535: instanceof net/minecraft/world/entity/LivingEntity
    //   538: ifeq -> 608
    //   541: aload #21
    //   543: checkcast net/minecraft/world/entity/LivingEntity
    //   546: astore #22
    //   548: new net/minecraft/world/item/ItemStack
    //   551: dup
    //   552: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.PLAYFUL_CLOUD : Lnet/minecraftforge/registries/RegistryObject;
    //   555: invokevirtual get : ()Ljava/lang/Object;
    //   558: checkcast net/minecraft/world/level/ItemLike
    //   561: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   564: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   567: astore #23
    //   569: aload #23
    //   571: iconst_1
    //   572: invokevirtual m_41764_ : (I)V
    //   575: aload #22
    //   577: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   580: aload #23
    //   582: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   585: aload #22
    //   587: instanceof net/minecraft/world/entity/player/Player
    //   590: ifeq -> 608
    //   593: aload #22
    //   595: checkcast net/minecraft/world/entity/player/Player
    //   598: astore #24
    //   600: aload #24
    //   602: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   605: invokevirtual m_6596_ : ()V
    //   608: aload #21
    //   610: astore #19
    //   612: aload #20
    //   614: aload #21
    //   616: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   619: pop
    //   620: aload #19
    //   622: instanceof net/minecraft/world/entity/LivingEntity
    //   625: ifeq -> 951
    //   628: aload #19
    //   630: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   633: ldc_w 'OWNER_UUID'
    //   636: aload_1
    //   637: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   640: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   643: aload #19
    //   645: instanceof net/minecraft/world/entity/LivingEntity
    //   648: ifeq -> 729
    //   651: aload #19
    //   653: checkcast net/minecraft/world/entity/LivingEntity
    //   656: astore #20
    //   658: aload #20
    //   660: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   663: invokevirtual m_5776_ : ()Z
    //   666: ifne -> 729
    //   669: aload #20
    //   671: new net/minecraft/world/effect/MobEffectInstance
    //   674: dup
    //   675: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   678: ldc_w 2147483647
    //   681: aload_1
    //   682: instanceof net/minecraft/world/entity/LivingEntity
    //   685: ifeq -> 719
    //   688: aload_1
    //   689: checkcast net/minecraft/world/entity/LivingEntity
    //   692: astore #21
    //   694: aload #21
    //   696: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   699: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   702: ifeq -> 719
    //   705: aload #21
    //   707: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   710: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   713: invokevirtual m_19564_ : ()I
    //   716: goto -> 720
    //   719: iconst_0
    //   720: iconst_0
    //   721: iconst_0
    //   722: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   725: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   728: pop
    //   729: aload #19
    //   731: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   734: ldc 'friend_num'
    //   736: aload_1
    //   737: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   740: ldc 'friend_num'
    //   742: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   745: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   748: aload #19
    //   750: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   753: ldc_w 'friend_num_worker'
    //   756: aload_1
    //   757: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   760: ldc 'friend_num'
    //   762: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   765: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   768: aload #19
    //   770: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   773: ldc_w 'Shikigami'
    //   776: iconst_1
    //   777: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   780: aload #19
    //   782: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   785: ldc_w 'Player'
    //   788: aload_1
    //   789: instanceof net/minecraft/world/entity/player/Player
    //   792: ifne -> 808
    //   795: aload_1
    //   796: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   799: ldc_w 'Player'
    //   802: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   805: ifeq -> 812
    //   808: iconst_1
    //   809: goto -> 813
    //   812: iconst_0
    //   813: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   816: aload #19
    //   818: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   821: ldc_w 'JujutsuSorcerer'
    //   824: aload_1
    //   825: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   828: ldc_w 'JujutsuSorcerer'
    //   831: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   834: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   837: aload #19
    //   839: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   842: ldc_w 'CurseUser'
    //   845: aload_1
    //   846: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   849: ldc_w 'CurseUser'
    //   852: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   855: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   858: aload #19
    //   860: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   863: ldc_w 'skill'
    //   866: ldc2_w 158.0
    //   869: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   872: aload #19
    //   874: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   877: ldc_w 'cnt6'
    //   880: ldc2_w 12.0
    //   883: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   886: aload #19
    //   888: instanceof net/minecraft/world/entity/LivingEntity
    //   891: ifeq -> 940
    //   894: aload #19
    //   896: checkcast net/minecraft/world/entity/LivingEntity
    //   899: astore #20
    //   901: aload #20
    //   903: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   906: invokevirtual m_5776_ : ()Z
    //   909: ifne -> 940
    //   912: aload #20
    //   914: new net/minecraft/world/effect/MobEffectInstance
    //   917: dup
    //   918: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   921: invokevirtual get : ()Ljava/lang/Object;
    //   924: checkcast net/minecraft/world/effect/MobEffect
    //   927: ldc_w 2147483647
    //   930: iconst_0
    //   931: iconst_0
    //   932: iconst_0
    //   933: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   936: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   939: pop
    //   940: aload_1
    //   941: invokevirtual m_8127_ : ()V
    //   944: aload_1
    //   945: aload #19
    //   947: invokevirtual m_20329_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   950: pop
    //   951: aload_1
    //   952: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   955: ldc_w 'skill'
    //   958: dconst_0
    //   959: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   962: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #24	-> 0
    //   #25	-> 4
    //   #26	-> 5
    //   #27	-> 7
    //   #28	-> 9
    //   #29	-> 12
    //   #30	-> 15
    //   #31	-> 18
    //   #32	-> 21
    //   #33	-> 24
    //   #34	-> 27
    //   #35	-> 30
    //   #36	-> 33
    //   #37	-> 36
    //   #38	-> 50
    //   #40	-> 62
    //   #41	-> 90
    //   #42	-> 117
    //   #43	-> 175
    //   #44	-> 202
    //   #46	-> 212
    //   #47	-> 219
    //   #48	-> 229
    //   #51	-> 235
    //   #52	-> 243
    //   #53	-> 249
    //   #54	-> 255
    //   #55	-> 261
    //   #56	-> 274
    //   #57	-> 306
    //   #58	-> 311
    //   #60	-> 330
    //   #61	-> 334
    //   #62	-> 343
    //   #63	-> 352
    //   #64	-> 362
    //   #65	-> 372
    //   #66	-> 382
    //   #67	-> 392
    //   #68	-> 407
    //   #69	-> 417
    //   #73	-> 427
    //   #74	-> 431
    //   #75	-> 450
    //   #76	-> 501
    //   #75	-> 529
    //   #79	-> 533
    //   #80	-> 548
    //   #81	-> 569
    //   #82	-> 575
    //   #83	-> 585
    //   #84	-> 600
    //   #86	-> 608
    //   #87	-> 612
    //   #91	-> 620
    //   #92	-> 628
    //   #93	-> 643
    //   #94	-> 669
    //   #95	-> 681
    //   #94	-> 725
    //   #96	-> 729
    //   #97	-> 748
    //   #98	-> 768
    //   #99	-> 780
    //   #100	-> 816
    //   #101	-> 837
    //   #102	-> 858
    //   #103	-> 872
    //   #104	-> 886
    //   #105	-> 912
    //   #106	-> 940
    //   #107	-> 944
    //   #109	-> 951
    //   #110	-> 962
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   75	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   103	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   130	8	22	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   155	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   188	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   407	20	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   334	93	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   431	102	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   600	8	24	_player	Lnet/minecraft/world/entity/player/Player;
    //   569	39	23	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   548	60	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   306	314	21	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   274	346	20	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   694	25	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   658	71	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   901	39	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	963	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	963	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	956	2	logic_a	Z
    //   9	954	3	logic_b	Z
    //   12	951	4	player	Z
    //   15	948	5	x_pos	D
    //   18	945	7	y_pos	D
    //   21	942	9	z_pos	D
    //   24	939	11	yaw	D
    //   27	936	13	picth	D
    //   30	933	15	NUM_SUM	D
    //   33	930	17	HP	D
    //   36	927	19	entity_a	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TakabaLookOutProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */