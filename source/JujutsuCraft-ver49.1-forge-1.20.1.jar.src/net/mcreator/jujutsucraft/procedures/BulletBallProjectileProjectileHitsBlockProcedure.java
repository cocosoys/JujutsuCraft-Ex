package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class BulletBallProjectileProjectileHitsBlockProcedure {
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
    //   24: dconst_0
    //   25: dstore #20
    //   27: bipush #50
    //   29: aload #7
    //   31: instanceof net/minecraft/world/entity/LivingEntity
    //   34: ifeq -> 69
    //   37: aload #7
    //   39: checkcast net/minecraft/world/entity/LivingEntity
    //   42: astore #22
    //   44: aload #22
    //   46: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   49: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   52: ifeq -> 69
    //   55: aload #22
    //   57: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   60: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   63: invokevirtual m_19564_ : ()I
    //   66: goto -> 70
    //   69: iconst_0
    //   70: iconst_5
    //   71: imul
    //   72: iadd
    //   73: i2d
    //   74: dstore #8
    //   76: dload_1
    //   77: dstore #12
    //   79: dload_3
    //   80: ldc2_w 2.0
    //   83: dadd
    //   84: dstore #14
    //   86: dload #5
    //   88: dstore #16
    //   90: new net/minecraft/world/phys/Vec3
    //   93: dup
    //   94: dload #12
    //   96: dload #14
    //   98: dload #16
    //   100: invokespecial <init> : (DDD)V
    //   103: astore #22
    //   105: aload_0
    //   106: ldc net/minecraft/world/entity/Entity
    //   108: new net/minecraft/world/phys/AABB
    //   111: dup
    //   112: aload #22
    //   114: aload #22
    //   116: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   119: ldc2_w 8.0
    //   122: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   125: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   130: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   135: astore #23
    //   137: aload #23
    //   139: invokeinterface iterator : ()Ljava/util/Iterator;
    //   144: astore #24
    //   146: aload #24
    //   148: invokeinterface hasNext : ()Z
    //   153: ifeq -> 250
    //   156: aload #24
    //   158: invokeinterface next : ()Ljava/lang/Object;
    //   163: checkcast net/minecraft/world/entity/Entity
    //   166: astore #25
    //   168: aload #7
    //   170: aload #25
    //   172: if_acmpeq -> 247
    //   175: aload_0
    //   176: aload #7
    //   178: aload #25
    //   180: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   183: ifeq -> 247
    //   186: aload #25
    //   188: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   191: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   194: new net/minecraft/resources/ResourceLocation
    //   197: dup
    //   198: ldc 'forge:ranged_ammo'
    //   200: invokespecial <init> : (Ljava/lang/String;)V
    //   203: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   206: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   209: ifne -> 247
    //   212: aload #25
    //   214: invokevirtual m_20185_ : ()D
    //   217: dstore #12
    //   219: aload #25
    //   221: invokevirtual m_20186_ : ()D
    //   224: aload #25
    //   226: invokevirtual m_20206_ : ()F
    //   229: f2d
    //   230: ldc2_w 0.75
    //   233: dmul
    //   234: dadd
    //   235: dstore #14
    //   237: aload #25
    //   239: invokevirtual m_20189_ : ()D
    //   242: dstore #16
    //   244: goto -> 250
    //   247: goto -> 146
    //   250: aload #7
    //   252: instanceof net/minecraft/world/entity/LivingEntity
    //   255: ifeq -> 595
    //   258: aload #7
    //   260: checkcast net/minecraft/world/entity/LivingEntity
    //   263: astore #22
    //   265: aload #22
    //   267: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   270: invokevirtual get : ()Ljava/lang/Object;
    //   273: checkcast net/minecraft/world/effect/MobEffect
    //   276: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   279: ifeq -> 595
    //   282: aload #7
    //   284: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   287: ldc 'Failed'
    //   289: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   292: ifne -> 595
    //   295: dconst_0
    //   296: dstore #10
    //   298: aload #7
    //   300: instanceof net/minecraft/world/entity/LivingEntity
    //   303: ifeq -> 370
    //   306: aload #7
    //   308: checkcast net/minecraft/world/entity/LivingEntity
    //   311: astore #24
    //   313: aload #24
    //   315: getstatic net/minecraft/world/effect/MobEffects.f_19621_ : Lnet/minecraft/world/effect/MobEffect;
    //   318: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   321: ifeq -> 370
    //   324: aload #7
    //   326: instanceof net/minecraft/world/entity/LivingEntity
    //   329: ifeq -> 364
    //   332: aload #7
    //   334: checkcast net/minecraft/world/entity/LivingEntity
    //   337: astore #23
    //   339: aload #23
    //   341: getstatic net/minecraft/world/effect/MobEffects.f_19621_ : Lnet/minecraft/world/effect/MobEffect;
    //   344: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   347: ifeq -> 364
    //   350: aload #23
    //   352: getstatic net/minecraft/world/effect/MobEffects.f_19621_ : Lnet/minecraft/world/effect/MobEffect;
    //   355: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   358: invokevirtual m_19564_ : ()I
    //   361: goto -> 365
    //   364: iconst_0
    //   365: iconst_2
    //   366: iadd
    //   367: goto -> 371
    //   370: iconst_1
    //   371: i2d
    //   372: dstore #20
    //   374: dload #20
    //   376: aload #7
    //   378: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   381: ldc 'mode_hakari'
    //   383: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   386: dconst_1
    //   387: dcmpl
    //   388: ifeq -> 408
    //   391: aload #7
    //   393: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   396: ldc 'mode_hakari'
    //   398: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   401: ldc2_w 2.0
    //   404: dcmpl
    //   405: ifne -> 412
    //   408: iconst_5
    //   409: goto -> 413
    //   412: iconst_0
    //   413: i2d
    //   414: dadd
    //   415: dstore #20
    //   417: iconst_0
    //   418: istore #23
    //   420: iload #23
    //   422: dload #20
    //   424: d2i
    //   425: if_icmpge -> 529
    //   428: dload #10
    //   430: dstore #18
    //   432: invokestatic random : ()D
    //   435: dstore #10
    //   437: dload #10
    //   439: ldc2_w 0.8
    //   442: dcmpg
    //   443: ifge -> 452
    //   446: dconst_1
    //   447: dstore #10
    //   449: goto -> 511
    //   452: dload #10
    //   454: ldc2_w 0.9
    //   457: dcmpg
    //   458: ifge -> 469
    //   461: ldc2_w 2.0
    //   464: dstore #10
    //   466: goto -> 511
    //   469: dload #10
    //   471: ldc2_w 0.95
    //   474: dcmpg
    //   475: ifge -> 486
    //   478: ldc2_w 3.0
    //   481: dstore #10
    //   483: goto -> 511
    //   486: dload #10
    //   488: ldc2_w 0.99
    //   491: dcmpg
    //   492: ifge -> 503
    //   495: ldc2_w 4.0
    //   498: dstore #10
    //   500: goto -> 511
    //   503: ldc2_w 5.0
    //   506: dstore #10
    //   508: goto -> 529
    //   511: dload #18
    //   513: dload #10
    //   515: dcmpl
    //   516: ifle -> 523
    //   519: dload #18
    //   521: dstore #10
    //   523: iinc #23, 1
    //   526: goto -> 420
    //   529: aload #7
    //   531: instanceof net/minecraft/world/entity/LivingEntity
    //   534: ifeq -> 592
    //   537: aload #7
    //   539: checkcast net/minecraft/world/entity/LivingEntity
    //   542: astore #23
    //   544: aload #23
    //   546: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   549: invokevirtual get : ()Ljava/lang/Object;
    //   552: checkcast net/minecraft/world/effect/MobEffect
    //   555: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   558: ifeq -> 592
    //   561: aload #7
    //   563: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   566: ldc 'Reserve'
    //   568: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   571: dconst_0
    //   572: dcmpl
    //   573: ifne -> 592
    //   576: aload #7
    //   578: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   581: ldc 'Reserve'
    //   583: dload #10
    //   585: invokestatic round : (D)J
    //   588: l2d
    //   589: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   592: goto -> 598
    //   595: dconst_1
    //   596: dstore #10
    //   598: aload_0
    //   599: instanceof net/minecraft/server/level/ServerLevel
    //   602: ifeq -> 1123
    //   605: aload_0
    //   606: checkcast net/minecraft/server/level/ServerLevel
    //   609: astore #22
    //   611: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_DOORS : Lnet/minecraftforge/registries/RegistryObject;
    //   614: invokevirtual get : ()Ljava/lang/Object;
    //   617: checkcast net/minecraft/world/entity/EntityType
    //   620: aload #22
    //   622: aconst_null
    //   623: aconst_null
    //   624: dload #12
    //   626: dload #14
    //   628: dload #16
    //   630: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   633: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   636: iconst_0
    //   637: iconst_0
    //   638: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   641: astore #23
    //   643: aload #23
    //   645: ifnull -> 1123
    //   648: aload #23
    //   650: aload_0
    //   651: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   656: invokeinterface m_188501_ : ()F
    //   661: ldc 360.0
    //   663: fmul
    //   664: invokevirtual m_146922_ : (F)V
    //   667: aload #7
    //   669: aload #23
    //   671: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   674: aload #23
    //   676: astore #24
    //   678: aload #24
    //   680: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   683: invokevirtual m_5776_ : ()Z
    //   686: ifne -> 781
    //   689: aload #24
    //   691: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   694: ifnull -> 781
    //   697: aload #24
    //   699: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   702: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   705: new net/minecraft/commands/CommandSourceStack
    //   708: dup
    //   709: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   712: aload #24
    //   714: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   717: aload #24
    //   719: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   722: aload #24
    //   724: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   727: instanceof net/minecraft/server/level/ServerLevel
    //   730: ifeq -> 744
    //   733: aload #24
    //   735: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   738: checkcast net/minecraft/server/level/ServerLevel
    //   741: goto -> 745
    //   744: aconst_null
    //   745: iconst_4
    //   746: aload #24
    //   748: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   751: invokeinterface getString : ()Ljava/lang/String;
    //   756: aload #24
    //   758: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   761: aload #24
    //   763: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   766: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   769: aload #24
    //   771: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   774: ldc_w 'data merge entity @s {NoAI:1b,Invulnerable:1b}'
    //   777: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   780: pop
    //   781: aload #23
    //   783: astore #24
    //   785: aload #24
    //   787: aload #7
    //   789: invokevirtual m_146908_ : ()F
    //   792: invokevirtual m_146922_ : (F)V
    //   795: aload #24
    //   797: aload #7
    //   799: invokevirtual m_146909_ : ()F
    //   802: invokevirtual m_146926_ : (F)V
    //   805: aload #24
    //   807: aload #24
    //   809: invokevirtual m_146908_ : ()F
    //   812: invokevirtual m_5618_ : (F)V
    //   815: aload #24
    //   817: aload #24
    //   819: invokevirtual m_146908_ : ()F
    //   822: invokevirtual m_5616_ : (F)V
    //   825: aload #24
    //   827: aload #24
    //   829: invokevirtual m_146908_ : ()F
    //   832: putfield f_19859_ : F
    //   835: aload #24
    //   837: aload #24
    //   839: invokevirtual m_146909_ : ()F
    //   842: putfield f_19860_ : F
    //   845: aload #24
    //   847: instanceof net/minecraft/world/entity/LivingEntity
    //   850: ifeq -> 880
    //   853: aload #24
    //   855: checkcast net/minecraft/world/entity/LivingEntity
    //   858: astore #25
    //   860: aload #25
    //   862: aload #25
    //   864: invokevirtual m_146908_ : ()F
    //   867: putfield f_20884_ : F
    //   870: aload #25
    //   872: aload #25
    //   874: invokevirtual m_146908_ : ()F
    //   877: putfield f_20886_ : F
    //   880: aload #23
    //   882: instanceof net/minecraft/world/entity/LivingEntity
    //   885: ifeq -> 922
    //   888: aload #23
    //   890: checkcast net/minecraft/world/entity/LivingEntity
    //   893: astore #24
    //   895: aload #24
    //   897: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   900: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   903: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   906: ifeq -> 922
    //   909: aload #24
    //   911: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   914: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   917: dload #8
    //   919: invokevirtual m_22100_ : (D)V
    //   922: aload #23
    //   924: instanceof net/minecraft/world/entity/LivingEntity
    //   927: ifeq -> 945
    //   930: aload #23
    //   932: checkcast net/minecraft/world/entity/LivingEntity
    //   935: astore #24
    //   937: aload #24
    //   939: dload #8
    //   941: d2f
    //   942: invokevirtual m_21153_ : (F)V
    //   945: dload #10
    //   947: dconst_1
    //   948: dcmpl
    //   949: ifne -> 978
    //   952: aload #23
    //   954: instanceof net/mcreator/jujutsucraft/entity/EntityDoorsEntity
    //   957: ifeq -> 975
    //   960: aload #23
    //   962: checkcast net/mcreator/jujutsucraft/entity/EntityDoorsEntity
    //   965: astore #24
    //   967: aload #24
    //   969: ldc_w 'door_white'
    //   972: invokevirtual setTexture : (Ljava/lang/String;)V
    //   975: goto -> 1115
    //   978: dload #10
    //   980: ldc2_w 2.0
    //   983: dcmpl
    //   984: ifne -> 1013
    //   987: aload #23
    //   989: instanceof net/mcreator/jujutsucraft/entity/EntityDoorsEntity
    //   992: ifeq -> 1010
    //   995: aload #23
    //   997: checkcast net/mcreator/jujutsucraft/entity/EntityDoorsEntity
    //   1000: astore #24
    //   1002: aload #24
    //   1004: ldc_w 'door_green'
    //   1007: invokevirtual setTexture : (Ljava/lang/String;)V
    //   1010: goto -> 1115
    //   1013: dload #10
    //   1015: ldc2_w 3.0
    //   1018: dcmpl
    //   1019: ifne -> 1048
    //   1022: aload #23
    //   1024: instanceof net/mcreator/jujutsucraft/entity/EntityDoorsEntity
    //   1027: ifeq -> 1045
    //   1030: aload #23
    //   1032: checkcast net/mcreator/jujutsucraft/entity/EntityDoorsEntity
    //   1035: astore #24
    //   1037: aload #24
    //   1039: ldc_w 'door_red'
    //   1042: invokevirtual setTexture : (Ljava/lang/String;)V
    //   1045: goto -> 1115
    //   1048: dload #10
    //   1050: ldc2_w 4.0
    //   1053: dcmpl
    //   1054: ifne -> 1083
    //   1057: aload #23
    //   1059: instanceof net/mcreator/jujutsucraft/entity/EntityDoorsEntity
    //   1062: ifeq -> 1080
    //   1065: aload #23
    //   1067: checkcast net/mcreator/jujutsucraft/entity/EntityDoorsEntity
    //   1070: astore #24
    //   1072: aload #24
    //   1074: ldc_w 'door_gold'
    //   1077: invokevirtual setTexture : (Ljava/lang/String;)V
    //   1080: goto -> 1115
    //   1083: dload #10
    //   1085: ldc2_w 5.0
    //   1088: dcmpl
    //   1089: ifne -> 1115
    //   1092: aload #23
    //   1094: instanceof net/mcreator/jujutsucraft/entity/EntityDoorsEntity
    //   1097: ifeq -> 1115
    //   1100: aload #23
    //   1102: checkcast net/mcreator/jujutsucraft/entity/EntityDoorsEntity
    //   1105: astore #24
    //   1107: aload #24
    //   1109: ldc_w 'door_rainbow'
    //   1112: invokevirtual setTexture : (Ljava/lang/String;)V
    //   1115: aload #22
    //   1117: aload #23
    //   1119: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1122: pop
    //   1123: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #27	-> 0
    //   #28	-> 5
    //   #29	-> 6
    //   #30	-> 9
    //   #31	-> 12
    //   #32	-> 15
    //   #33	-> 18
    //   #34	-> 21
    //   #35	-> 24
    //   #36	-> 27
    //   #37	-> 76
    //   #38	-> 79
    //   #39	-> 86
    //   #41	-> 90
    //   #42	-> 105
    //   #43	-> 137
    //   #44	-> 168
    //   #45	-> 175
    //   #46	-> 212
    //   #47	-> 219
    //   #48	-> 237
    //   #49	-> 244
    //   #52	-> 247
    //   #54	-> 250
    //   #55	-> 295
    //   #56	-> 298
    //   #57	-> 374
    //   #58	-> 417
    //   #59	-> 428
    //   #60	-> 432
    //   #61	-> 437
    //   #62	-> 446
    //   #63	-> 452
    //   #64	-> 461
    //   #65	-> 469
    //   #66	-> 478
    //   #67	-> 486
    //   #68	-> 495
    //   #70	-> 503
    //   #71	-> 508
    //   #73	-> 511
    //   #74	-> 519
    //   #58	-> 523
    //   #77	-> 529
    //   #78	-> 561
    //   #79	-> 576
    //   #83	-> 595
    //   #85	-> 598
    //   #86	-> 611
    //   #87	-> 643
    //   #88	-> 648
    //   #89	-> 667
    //   #91	-> 674
    //   #92	-> 678
    //   #93	-> 697
    //   #94	-> 748
    //   #93	-> 777
    //   #98	-> 781
    //   #99	-> 785
    //   #100	-> 795
    //   #101	-> 805
    //   #102	-> 815
    //   #103	-> 825
    //   #104	-> 835
    //   #105	-> 845
    //   #106	-> 860
    //   #107	-> 870
    //   #110	-> 880
    //   #111	-> 909
    //   #112	-> 922
    //   #113	-> 937
    //   #114	-> 945
    //   #115	-> 952
    //   #116	-> 967
    //   #117	-> 978
    //   #118	-> 987
    //   #119	-> 1002
    //   #120	-> 1013
    //   #121	-> 1022
    //   #122	-> 1037
    //   #123	-> 1048
    //   #124	-> 1057
    //   #125	-> 1072
    //   #126	-> 1083
    //   #127	-> 1092
    //   #128	-> 1107
    //   #130	-> 1115
    //   #133	-> 1123
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   44	25	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   168	79	25	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   105	145	22	_center	Lnet/minecraft/world/phys/Vec3;
    //   137	113	23	_entfound	Ljava/util/List;
    //   339	25	23	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   313	57	24	_livEnt10	Lnet/minecraft/world/entity/LivingEntity;
    //   420	109	23	index0	I
    //   544	48	23	_livEnt14	Lnet/minecraft/world/entity/LivingEntity;
    //   265	330	22	_livEnt8	Lnet/minecraft/world/entity/LivingEntity;
    //   678	103	24	_ent	Lnet/minecraft/world/entity/Entity;
    //   860	20	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   785	95	24	_ent	Lnet/minecraft/world/entity/Entity;
    //   895	27	24	_livingEntity25	Lnet/minecraft/world/entity/LivingEntity;
    //   937	8	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   967	8	24	animatable	Lnet/mcreator/jujutsucraft/entity/EntityDoorsEntity;
    //   1002	8	24	animatable	Lnet/mcreator/jujutsucraft/entity/EntityDoorsEntity;
    //   1037	8	24	animatable	Lnet/mcreator/jujutsucraft/entity/EntityDoorsEntity;
    //   1072	8	24	animatable	Lnet/mcreator/jujutsucraft/entity/EntityDoorsEntity;
    //   1107	8	24	animatable	Lnet/mcreator/jujutsucraft/entity/EntityDoorsEntity;
    //   643	480	23	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   611	512	22	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	1124	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1124	1	x	D
    //   0	1124	3	y	D
    //   0	1124	5	z	D
    //   0	1124	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1115	8	HP	D
    //   12	1112	10	rnd	D
    //   15	1109	12	x_pos	D
    //   18	1106	14	y_pos	D
    //   21	1103	16	z_pos	D
    //   24	1100	18	old_rnd	D
    //   27	1097	20	NUM1	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   137	113	23	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BulletBallProjectileProjectileHitsBlockProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */