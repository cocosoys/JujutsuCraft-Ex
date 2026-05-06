package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AttackStrongSwordProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: ldc ''
    //   8: astore #8
    //   10: ldc ''
    //   12: astore #9
    //   14: ldc ''
    //   16: astore #10
    //   18: iconst_0
    //   19: istore #11
    //   21: iconst_0
    //   22: istore #12
    //   24: dconst_0
    //   25: dstore #13
    //   27: dconst_0
    //   28: dstore #15
    //   30: dconst_0
    //   31: dstore #17
    //   33: dconst_0
    //   34: dstore #19
    //   36: dconst_0
    //   37: dstore #21
    //   39: dconst_0
    //   40: dstore #23
    //   42: dconst_0
    //   43: dstore #25
    //   45: dconst_0
    //   46: dstore #27
    //   48: dconst_0
    //   49: dstore #29
    //   51: dconst_0
    //   52: dstore #31
    //   54: dconst_0
    //   55: dstore #33
    //   57: dconst_0
    //   58: dstore #35
    //   60: dconst_0
    //   61: dstore #37
    //   63: dconst_0
    //   64: dstore #39
    //   66: dconst_0
    //   67: dstore #41
    //   69: dconst_0
    //   70: dstore #43
    //   72: dconst_0
    //   73: dstore #45
    //   75: dconst_0
    //   76: dstore #47
    //   78: dconst_0
    //   79: dstore #49
    //   81: dconst_0
    //   82: dstore #51
    //   84: dconst_0
    //   85: dstore #53
    //   87: dconst_0
    //   88: dstore #55
    //   90: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   93: astore #57
    //   95: aload #7
    //   97: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   100: ldc 'cnt1'
    //   102: aload #7
    //   104: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   107: ldc 'cnt1'
    //   109: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   112: dconst_1
    //   113: dadd
    //   114: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   117: aload #7
    //   119: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   122: ldc 'cnt1'
    //   124: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   127: ldc2_w 8.0
    //   130: dcmpg
    //   131: ifge -> 201
    //   134: aload #7
    //   136: instanceof net/minecraft/world/entity/LivingEntity
    //   139: ifeq -> 180
    //   142: aload #7
    //   144: checkcast net/minecraft/world/entity/LivingEntity
    //   147: astore #58
    //   149: aload #58
    //   151: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   154: invokevirtual m_5776_ : ()Z
    //   157: ifne -> 180
    //   160: aload #58
    //   162: new net/minecraft/world/effect/MobEffectInstance
    //   165: dup
    //   166: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   169: iconst_2
    //   170: iconst_3
    //   171: iconst_0
    //   172: iconst_0
    //   173: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   176: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   179: pop
    //   180: aload #7
    //   182: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   185: ldc 'Damage'
    //   187: ldc2_w 5.0
    //   190: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   193: aload #7
    //   195: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   198: goto -> 2465
    //   201: aload #7
    //   203: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   206: ldc 'cnt2'
    //   208: aload #7
    //   210: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   213: ldc 'cnt2'
    //   215: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   218: dconst_1
    //   219: dadd
    //   220: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   223: aload #7
    //   225: instanceof net/minecraft/world/entity/LivingEntity
    //   228: ifeq -> 269
    //   231: aload #7
    //   233: checkcast net/minecraft/world/entity/LivingEntity
    //   236: astore #58
    //   238: aload #58
    //   240: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   243: invokevirtual m_5776_ : ()Z
    //   246: ifne -> 269
    //   249: aload #58
    //   251: new net/minecraft/world/effect/MobEffectInstance
    //   254: dup
    //   255: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   258: iconst_2
    //   259: iconst_2
    //   260: iconst_0
    //   261: iconst_0
    //   262: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   265: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   268: pop
    //   269: dconst_1
    //   270: aload #7
    //   272: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   275: ldc 'cnt6'
    //   277: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   280: aload #7
    //   282: instanceof net/minecraft/world/entity/LivingEntity
    //   285: ifeq -> 318
    //   288: aload #7
    //   290: checkcast net/minecraft/world/entity/LivingEntity
    //   293: astore #58
    //   295: aload #58
    //   297: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   300: invokevirtual get : ()Ljava/lang/Object;
    //   303: checkcast net/minecraft/world/effect/MobEffect
    //   306: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   309: ifeq -> 318
    //   312: ldc2_w 0.3
    //   315: goto -> 321
    //   318: ldc2_w 0.2
    //   321: dmul
    //   322: dadd
    //   323: dstore #47
    //   325: aload #7
    //   327: instanceof net/minecraft/world/entity/LivingEntity
    //   330: ifeq -> 365
    //   333: aload #7
    //   335: checkcast net/minecraft/world/entity/LivingEntity
    //   338: astore #58
    //   340: aload #58
    //   342: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   345: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   348: ifeq -> 365
    //   351: aload #58
    //   353: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   356: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   359: invokevirtual m_19564_ : ()I
    //   362: goto -> 366
    //   365: iconst_0
    //   366: bipush #50
    //   368: invokestatic min : (II)I
    //   371: i2d
    //   372: dload #47
    //   374: dmul
    //   375: dstore #25
    //   377: aload #7
    //   379: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   382: dstore #53
    //   384: aload #7
    //   386: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   389: dstore #39
    //   391: aload #7
    //   393: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   396: dstore #27
    //   398: dload #27
    //   400: dload #27
    //   402: dmul
    //   403: dload #53
    //   405: dload #39
    //   407: dmul
    //   408: invokestatic sqrt : (D)D
    //   411: dmul
    //   412: dstore #27
    //   414: aload #7
    //   416: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   419: ldc 'cnt2'
    //   421: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   424: dconst_1
    //   425: dcmpl
    //   426: ifne -> 2424
    //   429: aload #7
    //   431: instanceof net/minecraft/world/entity/LivingEntity
    //   434: ifeq -> 484
    //   437: aload #7
    //   439: checkcast net/minecraft/world/entity/LivingEntity
    //   442: astore #58
    //   444: aload #58
    //   446: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   449: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   452: invokevirtual get : ()Ljava/lang/Object;
    //   455: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   458: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   461: ifeq -> 484
    //   464: aload #58
    //   466: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   469: invokevirtual get : ()Ljava/lang/Object;
    //   472: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   475: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   478: invokevirtual m_22135_ : ()D
    //   481: goto -> 485
    //   484: dconst_0
    //   485: dconst_0
    //   486: dcmpl
    //   487: ifne -> 674
    //   490: aload #7
    //   492: instanceof net/minecraft/world/entity/LivingEntity
    //   495: ifeq -> 543
    //   498: aload #7
    //   500: checkcast net/minecraft/world/entity/LivingEntity
    //   503: astore #59
    //   505: aload #59
    //   507: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   510: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   513: invokevirtual get : ()Ljava/lang/Object;
    //   516: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   519: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   522: ifeq -> 543
    //   525: aload #59
    //   527: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   530: invokevirtual get : ()Ljava/lang/Object;
    //   533: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   536: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   539: dconst_1
    //   540: invokevirtual m_22100_ : (D)V
    //   543: aload #7
    //   545: instanceof net/minecraft/world/entity/LivingEntity
    //   548: ifeq -> 596
    //   551: aload #7
    //   553: checkcast net/minecraft/world/entity/LivingEntity
    //   556: astore #59
    //   558: aload #59
    //   560: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   563: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   566: invokevirtual get : ()Ljava/lang/Object;
    //   569: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   572: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   575: ifeq -> 596
    //   578: aload #59
    //   580: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   583: invokevirtual get : ()Ljava/lang/Object;
    //   586: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   589: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   592: dconst_0
    //   593: invokevirtual m_22100_ : (D)V
    //   596: aload_0
    //   597: aload #7
    //   599: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   602: aload #7
    //   604: instanceof software/bernie/geckolib/animatable/GeoEntity
    //   607: ifeq -> 650
    //   610: aload #7
    //   612: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Ljava/lang/String;
    //   615: ldc 'empty'
    //   617: invokevirtual equals : (Ljava/lang/Object;)Z
    //   620: ifeq -> 674
    //   623: aload #7
    //   625: instanceof net/minecraft/world/entity/LivingEntity
    //   628: ifeq -> 647
    //   631: aload #7
    //   633: checkcast net/minecraft/world/entity/LivingEntity
    //   636: astore #59
    //   638: aload #59
    //   640: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   643: iconst_1
    //   644: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   647: goto -> 674
    //   650: aload #7
    //   652: instanceof net/minecraft/world/entity/LivingEntity
    //   655: ifeq -> 674
    //   658: aload #7
    //   660: checkcast net/minecraft/world/entity/LivingEntity
    //   663: astore #59
    //   665: aload #59
    //   667: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   670: iconst_1
    //   671: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   674: aload #7
    //   676: invokevirtual m_146908_ : ()F
    //   679: ldc 90.0
    //   681: fadd
    //   682: f2d
    //   683: invokestatic toRadians : (D)D
    //   686: dstore #19
    //   688: aload #7
    //   690: invokevirtual m_146909_ : ()F
    //   693: f2d
    //   694: invokestatic toRadians : (D)D
    //   697: dstore #21
    //   699: ldc2_w 2.5
    //   702: dload #27
    //   704: dmul
    //   705: dstore #23
    //   707: aload #7
    //   709: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   712: ldc 'x_pos'
    //   714: aload #7
    //   716: invokevirtual m_20185_ : ()D
    //   719: dload #19
    //   721: invokestatic cos : (D)D
    //   724: dload #21
    //   726: invokestatic cos : (D)D
    //   729: dmul
    //   730: dload #23
    //   732: dmul
    //   733: dadd
    //   734: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   737: aload #7
    //   739: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   742: ldc 'y_pos'
    //   744: aload #7
    //   746: invokevirtual m_20186_ : ()D
    //   749: aload #7
    //   751: invokevirtual m_20206_ : ()F
    //   754: f2d
    //   755: ldc2_w 0.75
    //   758: dmul
    //   759: dadd
    //   760: dload #21
    //   762: invokestatic sin : (D)D
    //   765: ldc2_w -1.0
    //   768: dmul
    //   769: dload #23
    //   771: dmul
    //   772: dadd
    //   773: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   776: aload #7
    //   778: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   781: ldc 'z_pos'
    //   783: aload #7
    //   785: invokevirtual m_20189_ : ()D
    //   788: dload #19
    //   790: invokestatic sin : (D)D
    //   793: dload #21
    //   795: invokestatic cos : (D)D
    //   798: dmul
    //   799: dload #23
    //   801: dmul
    //   802: dadd
    //   803: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   806: aload #7
    //   808: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   811: ldc 'x_pos'
    //   813: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   816: dstore #13
    //   818: aload #7
    //   820: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   823: ldc 'y_pos'
    //   825: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   828: dstore #15
    //   830: aload #7
    //   832: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   835: ldc 'z_pos'
    //   837: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   840: dstore #17
    //   842: aload #7
    //   844: instanceof net/minecraft/world/entity/LivingEntity
    //   847: ifeq -> 865
    //   850: aload #7
    //   852: checkcast net/minecraft/world/entity/LivingEntity
    //   855: astore #58
    //   857: aload #58
    //   859: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   862: goto -> 868
    //   865: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   868: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   871: astore #57
    //   873: aload_0
    //   874: instanceof net/minecraft/server/level/ServerLevel
    //   877: ifeq -> 1482
    //   880: aload_0
    //   881: checkcast net/minecraft/server/level/ServerLevel
    //   884: astore #58
    //   886: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_ATTACK_SLASH : Lnet/minecraftforge/registries/RegistryObject;
    //   889: invokevirtual get : ()Ljava/lang/Object;
    //   892: checkcast net/minecraft/world/entity/EntityType
    //   895: aload #58
    //   897: aconst_null
    //   898: aconst_null
    //   899: dload #13
    //   901: dload #15
    //   903: dload #17
    //   905: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   908: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   911: iconst_0
    //   912: iconst_0
    //   913: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   916: astore #59
    //   918: aload #59
    //   920: ifnull -> 1482
    //   923: aload #59
    //   925: aload_0
    //   926: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   931: invokeinterface m_188501_ : ()F
    //   936: ldc_w 360.0
    //   939: fmul
    //   940: invokevirtual m_146922_ : (F)V
    //   943: aload #7
    //   945: aload #59
    //   947: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   950: aload #59
    //   952: astore #60
    //   954: aload #60
    //   956: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   959: invokevirtual m_5776_ : ()Z
    //   962: ifne -> 1057
    //   965: aload #60
    //   967: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   970: ifnull -> 1057
    //   973: aload #60
    //   975: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   978: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   981: new net/minecraft/commands/CommandSourceStack
    //   984: dup
    //   985: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   988: aload #60
    //   990: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   993: aload #60
    //   995: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   998: aload #60
    //   1000: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1003: instanceof net/minecraft/server/level/ServerLevel
    //   1006: ifeq -> 1020
    //   1009: aload #60
    //   1011: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1014: checkcast net/minecraft/server/level/ServerLevel
    //   1017: goto -> 1021
    //   1020: aconst_null
    //   1021: iconst_4
    //   1022: aload #60
    //   1024: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1027: invokeinterface getString : ()Ljava/lang/String;
    //   1032: aload #60
    //   1034: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1037: aload #60
    //   1039: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1042: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1045: aload #60
    //   1047: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1050: ldc_w 'data merge entity @s {Invulnerable:1b,NoAI:1b}'
    //   1053: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1056: pop
    //   1057: aload #59
    //   1059: astore #60
    //   1061: aload #60
    //   1063: aload #7
    //   1065: invokevirtual m_146908_ : ()F
    //   1068: invokevirtual m_146922_ : (F)V
    //   1071: aload #60
    //   1073: aload #7
    //   1075: invokevirtual m_146909_ : ()F
    //   1078: invokevirtual m_146926_ : (F)V
    //   1081: aload #60
    //   1083: aload #60
    //   1085: invokevirtual m_146908_ : ()F
    //   1088: invokevirtual m_5618_ : (F)V
    //   1091: aload #60
    //   1093: aload #60
    //   1095: invokevirtual m_146908_ : ()F
    //   1098: invokevirtual m_5616_ : (F)V
    //   1101: aload #60
    //   1103: aload #60
    //   1105: invokevirtual m_146908_ : ()F
    //   1108: putfield f_19859_ : F
    //   1111: aload #60
    //   1113: aload #60
    //   1115: invokevirtual m_146909_ : ()F
    //   1118: putfield f_19860_ : F
    //   1121: aload #60
    //   1123: instanceof net/minecraft/world/entity/LivingEntity
    //   1126: ifeq -> 1156
    //   1129: aload #60
    //   1131: checkcast net/minecraft/world/entity/LivingEntity
    //   1134: astore #61
    //   1136: aload #61
    //   1138: aload #61
    //   1140: invokevirtual m_146908_ : ()F
    //   1143: putfield f_20884_ : F
    //   1146: aload #61
    //   1148: aload #61
    //   1150: invokevirtual m_146908_ : ()F
    //   1153: putfield f_20886_ : F
    //   1156: aload #59
    //   1158: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1161: ldc_w 'color3'
    //   1164: aload #57
    //   1166: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1169: ldc_w 'color3'
    //   1172: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1175: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1178: aload #59
    //   1180: instanceof net/mcreator/jujutsucraft/entity/EntityAttackSlashEntity
    //   1183: ifeq -> 1232
    //   1186: aload #59
    //   1188: checkcast net/mcreator/jujutsucraft/entity/EntityAttackSlashEntity
    //   1191: astore #60
    //   1193: aload #60
    //   1195: aload #57
    //   1197: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1200: ldc_w 'slash_color'
    //   1203: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1206: invokevirtual isEmpty : ()Z
    //   1209: ifeq -> 1218
    //   1212: ldc_w 'slash_white'
    //   1215: goto -> 1229
    //   1218: aload #57
    //   1220: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1223: ldc_w 'slash_color'
    //   1226: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1229: invokevirtual setTexture : (Ljava/lang/String;)V
    //   1232: aload #59
    //   1234: instanceof net/mcreator/jujutsucraft/entity/EntityAttackSlashEntity
    //   1237: ifeq -> 1248
    //   1240: aload #59
    //   1242: ldc_w 'idle1'
    //   1245: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   1248: aload #57
    //   1250: new net/minecraft/resources/ResourceLocation
    //   1253: dup
    //   1254: ldc_w 'forge:whip'
    //   1257: invokespecial <init> : (Ljava/lang/String;)V
    //   1260: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1263: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1266: ifeq -> 1346
    //   1269: aload #59
    //   1271: instanceof net/mcreator/jujutsucraft/entity/EntityAttackSlashEntity
    //   1274: ifeq -> 1285
    //   1277: aload #59
    //   1279: ldc_w 'idle1_whip'
    //   1282: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   1285: aload #59
    //   1287: instanceof net/minecraft/world/entity/LivingEntity
    //   1290: ifeq -> 1343
    //   1293: aload #59
    //   1295: checkcast net/minecraft/world/entity/LivingEntity
    //   1298: astore #60
    //   1300: aload #60
    //   1302: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1305: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1308: invokevirtual get : ()Ljava/lang/Object;
    //   1311: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1314: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1317: ifeq -> 1343
    //   1320: aload #60
    //   1322: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1325: invokevirtual get : ()Ljava/lang/Object;
    //   1328: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1331: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1334: ldc2_w 3.0
    //   1337: dload #27
    //   1339: dmul
    //   1340: invokevirtual m_22100_ : (D)V
    //   1343: goto -> 1420
    //   1346: aload #59
    //   1348: instanceof net/mcreator/jujutsucraft/entity/EntityAttackSlashEntity
    //   1351: ifeq -> 1362
    //   1354: aload #59
    //   1356: ldc_w 'idle1'
    //   1359: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   1362: aload #59
    //   1364: instanceof net/minecraft/world/entity/LivingEntity
    //   1367: ifeq -> 1420
    //   1370: aload #59
    //   1372: checkcast net/minecraft/world/entity/LivingEntity
    //   1375: astore #60
    //   1377: aload #60
    //   1379: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1382: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1385: invokevirtual get : ()Ljava/lang/Object;
    //   1388: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1391: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1394: ifeq -> 1420
    //   1397: aload #60
    //   1399: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1402: invokevirtual get : ()Ljava/lang/Object;
    //   1405: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1408: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1411: ldc2_w 3.0
    //   1414: dload #27
    //   1416: dmul
    //   1417: invokevirtual m_22100_ : (D)V
    //   1420: aload #59
    //   1422: astore #60
    //   1424: aload #60
    //   1426: dload #13
    //   1428: dload #15
    //   1430: dload #17
    //   1432: invokevirtual m_6021_ : (DDD)V
    //   1435: aload #60
    //   1437: instanceof net/minecraft/server/level/ServerPlayer
    //   1440: ifeq -> 1474
    //   1443: aload #60
    //   1445: checkcast net/minecraft/server/level/ServerPlayer
    //   1448: astore #61
    //   1450: aload #61
    //   1452: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1455: dload #13
    //   1457: dload #15
    //   1459: dload #17
    //   1461: aload #60
    //   1463: invokevirtual m_146908_ : ()F
    //   1466: aload #60
    //   1468: invokevirtual m_146909_ : ()F
    //   1471: invokevirtual m_9774_ : (DDDFF)V
    //   1474: aload #58
    //   1476: aload #59
    //   1478: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1481: pop
    //   1482: aload_0
    //   1483: instanceof net/minecraft/world/level/Level
    //   1486: ifeq -> 1621
    //   1489: aload_0
    //   1490: checkcast net/minecraft/world/level/Level
    //   1493: astore #58
    //   1495: aload #58
    //   1497: invokevirtual m_5776_ : ()Z
    //   1500: ifne -> 1565
    //   1503: aload #58
    //   1505: aconst_null
    //   1506: dload_1
    //   1507: dload_3
    //   1508: dload #5
    //   1510: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1513: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1516: new net/minecraft/resources/ResourceLocation
    //   1519: dup
    //   1520: ldc_w 'entity.player.attack.sweep'
    //   1523: invokespecial <init> : (Ljava/lang/String;)V
    //   1526: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1531: checkcast net/minecraft/sounds/SoundEvent
    //   1534: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1537: dload #27
    //   1539: dconst_1
    //   1540: dmul
    //   1541: d2f
    //   1542: dconst_1
    //   1543: dload #53
    //   1545: aload #57
    //   1547: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1550: ldc_w 'Power'
    //   1553: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1556: dadd
    //   1557: ddiv
    //   1558: d2f
    //   1559: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1562: goto -> 1621
    //   1565: aload #58
    //   1567: dload_1
    //   1568: dload_3
    //   1569: dload #5
    //   1571: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1574: new net/minecraft/resources/ResourceLocation
    //   1577: dup
    //   1578: ldc_w 'entity.player.attack.sweep'
    //   1581: invokespecial <init> : (Ljava/lang/String;)V
    //   1584: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1589: checkcast net/minecraft/sounds/SoundEvent
    //   1592: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1595: dload #27
    //   1597: dconst_1
    //   1598: dmul
    //   1599: d2f
    //   1600: dconst_1
    //   1601: dload #53
    //   1603: aload #57
    //   1605: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1608: ldc_w 'Power'
    //   1611: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1614: dadd
    //   1615: ddiv
    //   1616: d2f
    //   1617: iconst_0
    //   1618: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1621: aload #57
    //   1623: new net/minecraft/resources/ResourceLocation
    //   1626: dup
    //   1627: ldc_w 'minecraft:swords'
    //   1630: invokespecial <init> : (Ljava/lang/String;)V
    //   1633: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1636: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1639: ifeq -> 1806
    //   1642: aload #57
    //   1644: new net/minecraft/resources/ResourceLocation
    //   1647: dup
    //   1648: ldc_w 'minecraft:pickaxes'
    //   1651: invokespecial <init> : (Ljava/lang/String;)V
    //   1654: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1657: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1660: ifne -> 1806
    //   1663: aload_0
    //   1664: instanceof net/minecraft/world/level/Level
    //   1667: ifeq -> 1806
    //   1670: aload_0
    //   1671: checkcast net/minecraft/world/level/Level
    //   1674: astore #58
    //   1676: aload #58
    //   1678: invokevirtual m_5776_ : ()Z
    //   1681: ifne -> 1748
    //   1684: aload #58
    //   1686: aconst_null
    //   1687: dload_1
    //   1688: dload_3
    //   1689: dload #5
    //   1691: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1694: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1697: new net/minecraft/resources/ResourceLocation
    //   1700: dup
    //   1701: ldc_w 'jujutsucraft:sword_sweep'
    //   1704: invokespecial <init> : (Ljava/lang/String;)V
    //   1707: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1712: checkcast net/minecraft/sounds/SoundEvent
    //   1715: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1718: dload #27
    //   1720: ldc2_w 0.5
    //   1723: dmul
    //   1724: d2f
    //   1725: dconst_1
    //   1726: dload #53
    //   1728: aload #57
    //   1730: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1733: ldc_w 'Power'
    //   1736: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1739: dadd
    //   1740: ddiv
    //   1741: d2f
    //   1742: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1745: goto -> 1806
    //   1748: aload #58
    //   1750: dload_1
    //   1751: dload_3
    //   1752: dload #5
    //   1754: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1757: new net/minecraft/resources/ResourceLocation
    //   1760: dup
    //   1761: ldc_w 'jujutsucraft:sword_sweep'
    //   1764: invokespecial <init> : (Ljava/lang/String;)V
    //   1767: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1772: checkcast net/minecraft/sounds/SoundEvent
    //   1775: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1778: dload #27
    //   1780: ldc2_w 0.5
    //   1783: dmul
    //   1784: d2f
    //   1785: dconst_1
    //   1786: dload #53
    //   1788: aload #57
    //   1790: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1793: ldc_w 'Power'
    //   1796: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1799: dadd
    //   1800: ddiv
    //   1801: d2f
    //   1802: iconst_0
    //   1803: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1806: aload #57
    //   1808: new net/minecraft/resources/ResourceLocation
    //   1811: dup
    //   1812: ldc_w 'forge:metallic'
    //   1815: invokespecial <init> : (Ljava/lang/String;)V
    //   1818: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1821: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1824: ifne -> 1848
    //   1827: aload #57
    //   1829: new net/minecraft/resources/ResourceLocation
    //   1832: dup
    //   1833: ldc_w 'forge:whip'
    //   1836: invokespecial <init> : (Ljava/lang/String;)V
    //   1839: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1842: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1845: ifeq -> 1991
    //   1848: aload_0
    //   1849: instanceof net/minecraft/world/level/Level
    //   1852: ifeq -> 1991
    //   1855: aload_0
    //   1856: checkcast net/minecraft/world/level/Level
    //   1859: astore #58
    //   1861: aload #58
    //   1863: invokevirtual m_5776_ : ()Z
    //   1866: ifne -> 1933
    //   1869: aload #58
    //   1871: aconst_null
    //   1872: dload_1
    //   1873: dload_3
    //   1874: dload #5
    //   1876: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1879: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1882: new net/minecraft/resources/ResourceLocation
    //   1885: dup
    //   1886: ldc_w 'entity.wither.shoot'
    //   1889: invokespecial <init> : (Ljava/lang/String;)V
    //   1892: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1897: checkcast net/minecraft/sounds/SoundEvent
    //   1900: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1903: dload #27
    //   1905: ldc2_w 0.5
    //   1908: dmul
    //   1909: d2f
    //   1910: dconst_1
    //   1911: dload #53
    //   1913: aload #57
    //   1915: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1918: ldc_w 'Power'
    //   1921: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1924: dadd
    //   1925: ddiv
    //   1926: d2f
    //   1927: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1930: goto -> 1991
    //   1933: aload #58
    //   1935: dload_1
    //   1936: dload_3
    //   1937: dload #5
    //   1939: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1942: new net/minecraft/resources/ResourceLocation
    //   1945: dup
    //   1946: ldc_w 'entity.wither.shoot'
    //   1949: invokespecial <init> : (Ljava/lang/String;)V
    //   1952: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1957: checkcast net/minecraft/sounds/SoundEvent
    //   1960: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1963: dload #27
    //   1965: ldc2_w 0.5
    //   1968: dmul
    //   1969: d2f
    //   1970: dconst_1
    //   1971: dload #53
    //   1973: aload #57
    //   1975: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1978: ldc_w 'Power'
    //   1981: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1984: dadd
    //   1985: ddiv
    //   1986: d2f
    //   1987: iconst_0
    //   1988: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1991: aload #7
    //   1993: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1996: ldc 'Damage'
    //   1998: ldc2_w 11.0
    //   2001: dload #47
    //   2003: dmul
    //   2004: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2007: aload #7
    //   2009: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2012: ldc_w 'knockback'
    //   2015: ldc2_w 1.5
    //   2018: dconst_1
    //   2019: aload #7
    //   2021: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2024: ldc 'cnt6'
    //   2026: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2029: ldc2_w 0.1
    //   2032: dmul
    //   2033: dadd
    //   2034: dmul
    //   2035: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2038: aload #7
    //   2040: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2043: ldc_w 'Range'
    //   2046: ldc2_w 6.0
    //   2049: dload #27
    //   2051: dmul
    //   2052: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2055: aload #7
    //   2057: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2060: ldc_w 'effect'
    //   2063: ldc2_w 5.0
    //   2066: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2069: aload #7
    //   2071: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2074: ldc_w 'projectile_type'
    //   2077: dconst_1
    //   2078: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2081: aload #7
    //   2083: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2086: ldc_w 'attack'
    //   2089: iconst_1
    //   2090: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2093: aload_0
    //   2094: dload #13
    //   2096: dload #15
    //   2098: dload #17
    //   2100: aload #7
    //   2102: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2105: aload #7
    //   2107: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2110: new net/minecraft/world/level/ClipContext
    //   2113: dup
    //   2114: aload #7
    //   2116: fconst_1
    //   2117: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2120: aload #7
    //   2122: fconst_1
    //   2123: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2126: aload #7
    //   2128: fconst_1
    //   2129: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2132: dload #23
    //   2134: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2137: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2140: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2143: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2146: aload #7
    //   2148: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2151: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2154: invokevirtual m_6662_ : ()Lnet/minecraft/world/phys/HitResult$Type;
    //   2157: getstatic net/minecraft/world/phys/HitResult$Type.BLOCK : Lnet/minecraft/world/phys/HitResult$Type;
    //   2160: if_acmpne -> 2424
    //   2163: aload #7
    //   2165: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2168: new net/minecraft/world/level/ClipContext
    //   2171: dup
    //   2172: aload #7
    //   2174: fconst_1
    //   2175: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2178: aload #7
    //   2180: fconst_1
    //   2181: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2184: aload #7
    //   2186: fconst_1
    //   2187: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2190: dload #23
    //   2192: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2195: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2198: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2201: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2204: aload #7
    //   2206: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2209: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2212: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2215: invokevirtual m_123341_ : ()I
    //   2218: i2d
    //   2219: dstore #13
    //   2221: aload #7
    //   2223: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2226: new net/minecraft/world/level/ClipContext
    //   2229: dup
    //   2230: aload #7
    //   2232: fconst_1
    //   2233: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2236: aload #7
    //   2238: fconst_1
    //   2239: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2242: aload #7
    //   2244: fconst_1
    //   2245: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2248: dload #23
    //   2250: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2253: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2256: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2259: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2262: aload #7
    //   2264: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2267: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2270: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2273: invokevirtual m_123342_ : ()I
    //   2276: i2d
    //   2277: dstore #15
    //   2279: aload #7
    //   2281: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2284: new net/minecraft/world/level/ClipContext
    //   2287: dup
    //   2288: aload #7
    //   2290: fconst_1
    //   2291: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2294: aload #7
    //   2296: fconst_1
    //   2297: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2300: aload #7
    //   2302: fconst_1
    //   2303: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2306: dload #23
    //   2308: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2311: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2314: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2317: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2320: aload #7
    //   2322: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2325: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2328: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2331: invokevirtual m_123343_ : ()I
    //   2334: i2d
    //   2335: dstore #17
    //   2337: aload #7
    //   2339: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2342: ldc 'Damage'
    //   2344: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2347: invokestatic sqrt : (D)D
    //   2350: dstore #55
    //   2352: aload #7
    //   2354: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2357: ldc_w 'BlockDamage'
    //   2360: ldc2_w 0.1
    //   2363: dload #25
    //   2365: ldc2_w 16.0
    //   2368: ddiv
    //   2369: dadd
    //   2370: dload #55
    //   2372: ldc2_w 0.25
    //   2375: dmul
    //   2376: dconst_1
    //   2377: invokestatic max : (DD)D
    //   2380: dmul
    //   2381: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2384: aload #7
    //   2386: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2389: ldc_w 'BlockRange'
    //   2392: dconst_1
    //   2393: dload #27
    //   2395: dmul
    //   2396: dload #55
    //   2398: ldc2_w 0.5
    //   2401: dmul
    //   2402: dconst_1
    //   2403: invokestatic max : (DD)D
    //   2406: invokestatic max : (DD)D
    //   2409: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2412: aload_0
    //   2413: dload #13
    //   2415: dload #15
    //   2417: dload #17
    //   2419: aload #7
    //   2421: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2424: aload #7
    //   2426: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2429: ldc 'cnt1'
    //   2431: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2434: ldc2_w 17.0
    //   2437: dcmpl
    //   2438: ifle -> 2453
    //   2441: aload #7
    //   2443: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2446: ldc_w 'skill'
    //   2449: dconst_0
    //   2450: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2453: aload #7
    //   2455: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2458: ldc_w 'attack'
    //   2461: iconst_1
    //   2462: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2465: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #34	-> 0
    //   #35	-> 5
    //   #36	-> 6
    //   #37	-> 10
    //   #38	-> 14
    //   #39	-> 18
    //   #40	-> 21
    //   #41	-> 24
    //   #42	-> 27
    //   #43	-> 30
    //   #44	-> 33
    //   #45	-> 36
    //   #46	-> 39
    //   #47	-> 42
    //   #48	-> 45
    //   #49	-> 48
    //   #50	-> 51
    //   #51	-> 54
    //   #52	-> 57
    //   #53	-> 60
    //   #54	-> 63
    //   #55	-> 66
    //   #56	-> 69
    //   #57	-> 72
    //   #58	-> 75
    //   #59	-> 78
    //   #60	-> 81
    //   #61	-> 84
    //   #62	-> 87
    //   #63	-> 90
    //   #64	-> 95
    //   #65	-> 117
    //   #66	-> 134
    //   #67	-> 160
    //   #68	-> 180
    //   #69	-> 193
    //   #71	-> 201
    //   #72	-> 223
    //   #73	-> 249
    //   #74	-> 269
    //   #75	-> 325
    //   #76	-> 377
    //   #77	-> 384
    //   #78	-> 391
    //   #79	-> 398
    //   #80	-> 414
    //   #81	-> 429
    //   #82	-> 464
    //   #83	-> 484
    //   #84	-> 490
    //   #85	-> 525
    //   #86	-> 543
    //   #87	-> 578
    //   #88	-> 596
    //   #89	-> 602
    //   #90	-> 610
    //   #91	-> 623
    //   #92	-> 638
    //   #95	-> 650
    //   #96	-> 665
    //   #99	-> 674
    //   #100	-> 688
    //   #101	-> 699
    //   #102	-> 707
    //   #103	-> 737
    //   #104	-> 776
    //   #105	-> 806
    //   #106	-> 818
    //   #107	-> 830
    //   #108	-> 842
    //   #109	-> 873
    //   #110	-> 886
    //   #111	-> 918
    //   #112	-> 923
    //   #113	-> 943
    //   #115	-> 950
    //   #116	-> 954
    //   #117	-> 973
    //   #118	-> 1024
    //   #117	-> 1053
    //   #122	-> 1057
    //   #123	-> 1061
    //   #124	-> 1071
    //   #125	-> 1081
    //   #126	-> 1091
    //   #127	-> 1101
    //   #128	-> 1111
    //   #129	-> 1121
    //   #130	-> 1136
    //   #131	-> 1146
    //   #134	-> 1156
    //   #135	-> 1178
    //   #136	-> 1193
    //   #137	-> 1232
    //   #138	-> 1240
    //   #140	-> 1248
    //   #141	-> 1269
    //   #142	-> 1277
    //   #144	-> 1285
    //   #145	-> 1320
    //   #147	-> 1346
    //   #148	-> 1354
    //   #150	-> 1362
    //   #151	-> 1397
    //   #154	-> 1420
    //   #155	-> 1424
    //   #156	-> 1435
    //   #157	-> 1450
    //   #159	-> 1474
    //   #162	-> 1482
    //   #163	-> 1495
    //   #164	-> 1503
    //   #165	-> 1547
    //   #164	-> 1559
    //   #167	-> 1565
    //   #168	-> 1605
    //   #167	-> 1618
    //   #171	-> 1621
    //   #172	-> 1663
    //   #173	-> 1676
    //   #174	-> 1684
    //   #175	-> 1730
    //   #174	-> 1742
    //   #177	-> 1748
    //   #178	-> 1790
    //   #177	-> 1803
    //   #182	-> 1806
    //   #183	-> 1848
    //   #184	-> 1861
    //   #185	-> 1869
    //   #186	-> 1915
    //   #185	-> 1927
    //   #188	-> 1933
    //   #189	-> 1975
    //   #188	-> 1988
    //   #193	-> 1991
    //   #194	-> 2007
    //   #195	-> 2038
    //   #196	-> 2055
    //   #197	-> 2069
    //   #198	-> 2081
    //   #199	-> 2093
    //   #200	-> 2105
    //   #201	-> 2163
    //   #202	-> 2221
    //   #203	-> 2279
    //   #204	-> 2337
    //   #205	-> 2352
    //   #206	-> 2384
    //   #207	-> 2412
    //   #210	-> 2424
    //   #211	-> 2441
    //   #213	-> 2453
    //   #215	-> 2465
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   149	31	58	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   238	31	58	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   295	23	58	_livEnt9	Lnet/minecraft/world/entity/LivingEntity;
    //   340	25	58	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   444	40	58	_livingEntity12	Lnet/minecraft/world/entity/LivingEntity;
    //   505	38	59	_livingEntity13	Lnet/minecraft/world/entity/LivingEntity;
    //   558	38	59	_livingEntity14	Lnet/minecraft/world/entity/LivingEntity;
    //   638	9	59	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   665	9	59	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   857	8	58	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   954	103	60	_ent	Lnet/minecraft/world/entity/Entity;
    //   1136	20	61	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1061	95	60	_ent	Lnet/minecraft/world/entity/Entity;
    //   1193	39	60	animatable	Lnet/mcreator/jujutsucraft/entity/EntityAttackSlashEntity;
    //   1300	43	60	_livingEntity51	Lnet/minecraft/world/entity/LivingEntity;
    //   1377	43	60	_livingEntity55	Lnet/minecraft/world/entity/LivingEntity;
    //   1450	24	61	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   1424	50	60	_ent	Lnet/minecraft/world/entity/Entity;
    //   918	564	59	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   886	596	58	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1495	126	58	_level	Lnet/minecraft/world/level/Level;
    //   1676	130	58	_level	Lnet/minecraft/world/level/Level;
    //   1861	130	58	_level	Lnet/minecraft/world/level/Level;
    //   0	2466	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2466	1	x	D
    //   0	2466	3	y	D
    //   0	2466	5	z	D
    //   0	2466	7	entity	Lnet/minecraft/world/entity/Entity;
    //   10	2456	8	color1	Ljava/lang/String;
    //   14	2452	9	color2	Ljava/lang/String;
    //   18	2448	10	color3	Ljava/lang/String;
    //   21	2445	11	logic_a	Z
    //   24	2442	12	whip_type	Z
    //   27	2439	13	x_pos	D
    //   30	2436	15	y_pos	D
    //   33	2433	17	z_pos	D
    //   36	2430	19	yaw	D
    //   39	2427	21	pitch	D
    //   42	2424	23	dis	D
    //   45	2421	25	strength	D
    //   48	2418	27	range	D
    //   51	2415	29	loop_num	D
    //   54	2412	31	dis2	D
    //   57	2409	33	rad_now	D
    //   60	2406	35	yaw_now	D
    //   63	2403	37	dis_start	D
    //   66	2400	39	attack_reach	D
    //   69	2397	41	size	D
    //   72	2394	43	counter	D
    //   75	2391	45	rad	D
    //   78	2388	47	CNT6	D
    //   81	2385	49	count	D
    //   84	2382	51	NUM1	D
    //   87	2379	53	weapon_size	D
    //   90	2376	55	d	D
    //   95	2371	57	item_a	Lnet/minecraft/world/item/ItemStack;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackStrongSwordProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */