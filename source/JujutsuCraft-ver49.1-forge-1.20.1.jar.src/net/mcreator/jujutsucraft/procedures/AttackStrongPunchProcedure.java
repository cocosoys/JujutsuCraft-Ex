package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AttackStrongPunchProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: dconst_0
    //   10: dstore #9
    //   12: dconst_0
    //   13: dstore #11
    //   15: dconst_0
    //   16: dstore #13
    //   18: dconst_0
    //   19: dstore #15
    //   21: dconst_0
    //   22: dstore #17
    //   24: dconst_0
    //   25: dstore #19
    //   27: dconst_0
    //   28: dstore #21
    //   30: dconst_0
    //   31: dstore #23
    //   33: dconst_0
    //   34: dstore #25
    //   36: dconst_0
    //   37: dstore #27
    //   39: dconst_0
    //   40: dstore #29
    //   42: dconst_0
    //   43: dstore #31
    //   45: dconst_0
    //   46: dstore #33
    //   48: dconst_0
    //   49: dstore #35
    //   51: dconst_0
    //   52: dstore #37
    //   54: dconst_0
    //   55: dstore #39
    //   57: aload #7
    //   59: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   62: ldc 'cnt1'
    //   64: aload #7
    //   66: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   69: ldc 'cnt1'
    //   71: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   74: dconst_1
    //   75: dadd
    //   76: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   79: dconst_1
    //   80: aload #7
    //   82: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   85: ldc 'cnt6'
    //   87: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   90: aload #7
    //   92: instanceof net/minecraft/world/entity/LivingEntity
    //   95: ifeq -> 128
    //   98: aload #7
    //   100: checkcast net/minecraft/world/entity/LivingEntity
    //   103: astore #41
    //   105: aload #41
    //   107: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   110: invokevirtual get : ()Ljava/lang/Object;
    //   113: checkcast net/minecraft/world/effect/MobEffect
    //   116: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   119: ifeq -> 128
    //   122: ldc2_w 0.3
    //   125: goto -> 131
    //   128: ldc2_w 0.2
    //   131: dmul
    //   132: dadd
    //   133: dstore #29
    //   135: aload #7
    //   137: instanceof net/minecraft/world/entity/LivingEntity
    //   140: ifeq -> 175
    //   143: aload #7
    //   145: checkcast net/minecraft/world/entity/LivingEntity
    //   148: astore #41
    //   150: aload #41
    //   152: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   155: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   158: ifeq -> 175
    //   161: aload #41
    //   163: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   166: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   169: invokevirtual m_19564_ : ()I
    //   172: goto -> 176
    //   175: iconst_0
    //   176: bipush #50
    //   178: invokestatic min : (II)I
    //   181: i2d
    //   182: dload #29
    //   184: dmul
    //   185: dstore #23
    //   187: aload #7
    //   189: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   192: dstore #33
    //   194: aload #7
    //   196: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   199: dstore #35
    //   201: aload #7
    //   203: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   206: dstore #25
    //   208: dload #25
    //   210: dload #25
    //   212: dmul
    //   213: dload #33
    //   215: dmul
    //   216: dstore #25
    //   218: aload #7
    //   220: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   223: ldc 'cnt1'
    //   225: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   228: ldc2_w 8.0
    //   231: dcmpg
    //   232: ifge -> 302
    //   235: aload #7
    //   237: instanceof net/minecraft/world/entity/LivingEntity
    //   240: ifeq -> 281
    //   243: aload #7
    //   245: checkcast net/minecraft/world/entity/LivingEntity
    //   248: astore #41
    //   250: aload #41
    //   252: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   255: invokevirtual m_5776_ : ()Z
    //   258: ifne -> 281
    //   261: aload #41
    //   263: new net/minecraft/world/effect/MobEffectInstance
    //   266: dup
    //   267: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   270: iconst_2
    //   271: iconst_3
    //   272: iconst_0
    //   273: iconst_0
    //   274: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   277: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   280: pop
    //   281: aload #7
    //   283: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   286: ldc 'Damage'
    //   288: ldc2_w 5.0
    //   291: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   294: aload #7
    //   296: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   299: goto -> 2451
    //   302: aload #7
    //   304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   307: ldc 'cnt2'
    //   309: aload #7
    //   311: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   314: ldc 'cnt2'
    //   316: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   319: dconst_1
    //   320: dadd
    //   321: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   324: aload #7
    //   326: instanceof net/minecraft/world/entity/LivingEntity
    //   329: ifeq -> 370
    //   332: aload #7
    //   334: checkcast net/minecraft/world/entity/LivingEntity
    //   337: astore #41
    //   339: aload #41
    //   341: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   344: invokevirtual m_5776_ : ()Z
    //   347: ifne -> 370
    //   350: aload #41
    //   352: new net/minecraft/world/effect/MobEffectInstance
    //   355: dup
    //   356: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   359: iconst_2
    //   360: iconst_2
    //   361: iconst_0
    //   362: iconst_0
    //   363: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   366: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   369: pop
    //   370: aload #7
    //   372: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   375: ldc 'cnt2'
    //   377: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   380: dconst_1
    //   381: dcmpl
    //   382: ifne -> 2422
    //   385: aload #7
    //   387: invokevirtual m_146908_ : ()F
    //   390: ldc 90.0
    //   392: fadd
    //   393: f2d
    //   394: invokestatic toRadians : (D)D
    //   397: dstore #17
    //   399: aload #7
    //   401: invokevirtual m_146909_ : ()F
    //   404: f2d
    //   405: invokestatic toRadians : (D)D
    //   408: dstore #19
    //   410: ldc2_w 2.5
    //   413: dload #25
    //   415: dmul
    //   416: dstore #21
    //   418: aload #7
    //   420: invokevirtual m_20185_ : ()D
    //   423: dload #17
    //   425: invokestatic cos : (D)D
    //   428: dload #19
    //   430: invokestatic cos : (D)D
    //   433: dmul
    //   434: dload #21
    //   436: dmul
    //   437: dadd
    //   438: dstore #9
    //   440: aload #7
    //   442: invokevirtual m_20186_ : ()D
    //   445: aload #7
    //   447: invokevirtual m_20206_ : ()F
    //   450: f2d
    //   451: ldc2_w 0.75
    //   454: dmul
    //   455: dadd
    //   456: dload #19
    //   458: invokestatic sin : (D)D
    //   461: ldc2_w -1.0
    //   464: dmul
    //   465: dload #21
    //   467: dmul
    //   468: dadd
    //   469: dstore #11
    //   471: aload #7
    //   473: invokevirtual m_20189_ : ()D
    //   476: dload #17
    //   478: invokestatic sin : (D)D
    //   481: dload #19
    //   483: invokestatic cos : (D)D
    //   486: dmul
    //   487: dload #21
    //   489: dmul
    //   490: dadd
    //   491: dstore #13
    //   493: aload_0
    //   494: instanceof net/minecraft/server/level/ServerLevel
    //   497: ifeq -> 934
    //   500: aload_0
    //   501: checkcast net/minecraft/server/level/ServerLevel
    //   504: astore #41
    //   506: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_ATTACK_STRIKE : Lnet/minecraftforge/registries/RegistryObject;
    //   509: invokevirtual get : ()Ljava/lang/Object;
    //   512: checkcast net/minecraft/world/entity/EntityType
    //   515: aload #41
    //   517: aconst_null
    //   518: aconst_null
    //   519: dload #9
    //   521: dload #11
    //   523: dload #13
    //   525: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   528: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   531: iconst_0
    //   532: iconst_0
    //   533: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   536: astore #42
    //   538: aload #42
    //   540: ifnull -> 934
    //   543: aload #42
    //   545: aload_0
    //   546: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   551: invokeinterface m_188501_ : ()F
    //   556: ldc 360.0
    //   558: fmul
    //   559: invokevirtual m_146922_ : (F)V
    //   562: aload #7
    //   564: aload #42
    //   566: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   569: aload #42
    //   571: astore #43
    //   573: aload #43
    //   575: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   578: invokevirtual m_5776_ : ()Z
    //   581: ifne -> 676
    //   584: aload #43
    //   586: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   589: ifnull -> 676
    //   592: aload #43
    //   594: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   597: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   600: new net/minecraft/commands/CommandSourceStack
    //   603: dup
    //   604: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   607: aload #43
    //   609: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   612: aload #43
    //   614: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   617: aload #43
    //   619: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   622: instanceof net/minecraft/server/level/ServerLevel
    //   625: ifeq -> 639
    //   628: aload #43
    //   630: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   633: checkcast net/minecraft/server/level/ServerLevel
    //   636: goto -> 640
    //   639: aconst_null
    //   640: iconst_4
    //   641: aload #43
    //   643: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   646: invokeinterface getString : ()Ljava/lang/String;
    //   651: aload #43
    //   653: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   656: aload #43
    //   658: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   661: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   664: aload #43
    //   666: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   669: ldc_w 'data merge entity @s {Invulnerable:1b,NoAI:1b}'
    //   672: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   675: pop
    //   676: aload #42
    //   678: astore #43
    //   680: aload #43
    //   682: dload #9
    //   684: dload #11
    //   686: dload #13
    //   688: invokevirtual m_6021_ : (DDD)V
    //   691: aload #43
    //   693: instanceof net/minecraft/server/level/ServerPlayer
    //   696: ifeq -> 730
    //   699: aload #43
    //   701: checkcast net/minecraft/server/level/ServerPlayer
    //   704: astore #44
    //   706: aload #44
    //   708: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   711: dload #9
    //   713: dload #11
    //   715: dload #13
    //   717: aload #43
    //   719: invokevirtual m_146908_ : ()F
    //   722: aload #43
    //   724: invokevirtual m_146909_ : ()F
    //   727: invokevirtual m_9774_ : (DDDFF)V
    //   730: aload #42
    //   732: astore #43
    //   734: aload #43
    //   736: aload #7
    //   738: invokevirtual m_146908_ : ()F
    //   741: invokevirtual m_146922_ : (F)V
    //   744: aload #43
    //   746: aload #7
    //   748: invokevirtual m_146909_ : ()F
    //   751: invokevirtual m_146926_ : (F)V
    //   754: aload #43
    //   756: aload #43
    //   758: invokevirtual m_146908_ : ()F
    //   761: invokevirtual m_5618_ : (F)V
    //   764: aload #43
    //   766: aload #43
    //   768: invokevirtual m_146908_ : ()F
    //   771: invokevirtual m_5616_ : (F)V
    //   774: aload #43
    //   776: aload #43
    //   778: invokevirtual m_146908_ : ()F
    //   781: putfield f_19859_ : F
    //   784: aload #43
    //   786: aload #43
    //   788: invokevirtual m_146909_ : ()F
    //   791: putfield f_19860_ : F
    //   794: aload #43
    //   796: instanceof net/minecraft/world/entity/LivingEntity
    //   799: ifeq -> 829
    //   802: aload #43
    //   804: checkcast net/minecraft/world/entity/LivingEntity
    //   807: astore #44
    //   809: aload #44
    //   811: aload #44
    //   813: invokevirtual m_146908_ : ()F
    //   816: putfield f_20884_ : F
    //   819: aload #44
    //   821: aload #44
    //   823: invokevirtual m_146908_ : ()F
    //   826: putfield f_20886_ : F
    //   829: aload #42
    //   831: instanceof net/mcreator/jujutsucraft/entity/EntityAttackStrikeEntity
    //   834: ifeq -> 852
    //   837: aload #42
    //   839: checkcast net/mcreator/jujutsucraft/entity/EntityAttackStrikeEntity
    //   842: astore #43
    //   844: aload #43
    //   846: ldc_w 'slash_white'
    //   849: invokevirtual setTexture : (Ljava/lang/String;)V
    //   852: aload #42
    //   854: instanceof net/mcreator/jujutsucraft/entity/EntityAttackStrikeEntity
    //   857: ifeq -> 868
    //   860: aload #42
    //   862: ldc_w 'idle3'
    //   865: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   868: aload #42
    //   870: instanceof net/minecraft/world/entity/LivingEntity
    //   873: ifeq -> 926
    //   876: aload #42
    //   878: checkcast net/minecraft/world/entity/LivingEntity
    //   881: astore #43
    //   883: aload #43
    //   885: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   888: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   891: invokevirtual get : ()Ljava/lang/Object;
    //   894: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   897: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   900: ifeq -> 926
    //   903: aload #43
    //   905: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   908: invokevirtual get : ()Ljava/lang/Object;
    //   911: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   914: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   917: ldc2_w 2.0
    //   920: dload #25
    //   922: dmul
    //   923: invokevirtual m_22100_ : (D)V
    //   926: aload #41
    //   928: aload #42
    //   930: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   933: pop
    //   934: aload #7
    //   936: instanceof net/minecraft/world/entity/LivingEntity
    //   939: ifeq -> 957
    //   942: aload #7
    //   944: checkcast net/minecraft/world/entity/LivingEntity
    //   947: astore #41
    //   949: aload #41
    //   951: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   954: goto -> 960
    //   957: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   960: new net/minecraft/resources/ResourceLocation
    //   963: dup
    //   964: ldc_w 'forge:spear'
    //   967: invokespecial <init> : (Ljava/lang/String;)V
    //   970: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   973: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   976: ifeq -> 1173
    //   979: aload_0
    //   980: instanceof net/minecraft/world/level/Level
    //   983: ifeq -> 1170
    //   986: aload_0
    //   987: checkcast net/minecraft/world/level/Level
    //   990: astore #42
    //   992: aload #42
    //   994: invokevirtual m_5776_ : ()Z
    //   997: ifne -> 1088
    //   1000: aload #42
    //   1002: aconst_null
    //   1003: dload_1
    //   1004: dload_3
    //   1005: dload #5
    //   1007: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1010: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1013: new net/minecraft/resources/ResourceLocation
    //   1016: dup
    //   1017: ldc_w 'entity.player.attack.sweep'
    //   1020: invokespecial <init> : (Ljava/lang/String;)V
    //   1023: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1028: checkcast net/minecraft/sounds/SoundEvent
    //   1031: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1034: dload #25
    //   1036: dconst_1
    //   1037: dmul
    //   1038: d2f
    //   1039: ldc2_w 0.9
    //   1042: dload #33
    //   1044: aload #7
    //   1046: instanceof net/minecraft/world/entity/LivingEntity
    //   1049: ifeq -> 1067
    //   1052: aload #7
    //   1054: checkcast net/minecraft/world/entity/LivingEntity
    //   1057: astore #43
    //   1059: aload #43
    //   1061: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1064: goto -> 1070
    //   1067: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1070: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1073: ldc_w 'Power'
    //   1076: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1079: dadd
    //   1080: ddiv
    //   1081: d2f
    //   1082: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1085: goto -> 1170
    //   1088: aload #42
    //   1090: dload_1
    //   1091: dload_3
    //   1092: dload #5
    //   1094: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1097: new net/minecraft/resources/ResourceLocation
    //   1100: dup
    //   1101: ldc_w 'entity.player.attack.sweep'
    //   1104: invokespecial <init> : (Ljava/lang/String;)V
    //   1107: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1112: checkcast net/minecraft/sounds/SoundEvent
    //   1115: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1118: dload #25
    //   1120: dconst_1
    //   1121: dmul
    //   1122: d2f
    //   1123: ldc2_w 0.9
    //   1126: dload #33
    //   1128: aload #7
    //   1130: instanceof net/minecraft/world/entity/LivingEntity
    //   1133: ifeq -> 1151
    //   1136: aload #7
    //   1138: checkcast net/minecraft/world/entity/LivingEntity
    //   1141: astore #43
    //   1143: aload #43
    //   1145: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1148: goto -> 1154
    //   1151: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1154: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1157: ldc_w 'Power'
    //   1160: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1163: dadd
    //   1164: ddiv
    //   1165: d2f
    //   1166: iconst_0
    //   1167: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1170: goto -> 1368
    //   1173: aload_0
    //   1174: instanceof net/minecraft/world/level/Level
    //   1177: ifeq -> 1368
    //   1180: aload_0
    //   1181: checkcast net/minecraft/world/level/Level
    //   1184: astore #42
    //   1186: aload #42
    //   1188: invokevirtual m_5776_ : ()Z
    //   1191: ifne -> 1284
    //   1194: aload #42
    //   1196: aconst_null
    //   1197: dload_1
    //   1198: dload_3
    //   1199: dload #5
    //   1201: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1204: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1207: new net/minecraft/resources/ResourceLocation
    //   1210: dup
    //   1211: ldc_w 'entity.wither.shoot'
    //   1214: invokespecial <init> : (Ljava/lang/String;)V
    //   1217: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1222: checkcast net/minecraft/sounds/SoundEvent
    //   1225: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1228: dload #25
    //   1230: ldc2_w 0.25
    //   1233: dmul
    //   1234: d2f
    //   1235: ldc2_w 0.9
    //   1238: dload #33
    //   1240: aload #7
    //   1242: instanceof net/minecraft/world/entity/LivingEntity
    //   1245: ifeq -> 1263
    //   1248: aload #7
    //   1250: checkcast net/minecraft/world/entity/LivingEntity
    //   1253: astore #43
    //   1255: aload #43
    //   1257: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1260: goto -> 1266
    //   1263: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1266: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1269: ldc_w 'Power'
    //   1272: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1275: dadd
    //   1276: ddiv
    //   1277: d2f
    //   1278: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1281: goto -> 1368
    //   1284: aload #42
    //   1286: dload_1
    //   1287: dload_3
    //   1288: dload #5
    //   1290: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1293: new net/minecraft/resources/ResourceLocation
    //   1296: dup
    //   1297: ldc_w 'entity.wither.shoot'
    //   1300: invokespecial <init> : (Ljava/lang/String;)V
    //   1303: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1308: checkcast net/minecraft/sounds/SoundEvent
    //   1311: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1314: dload #25
    //   1316: ldc2_w 0.25
    //   1319: dmul
    //   1320: d2f
    //   1321: ldc2_w 0.9
    //   1324: dload #33
    //   1326: aload #7
    //   1328: instanceof net/minecraft/world/entity/LivingEntity
    //   1331: ifeq -> 1349
    //   1334: aload #7
    //   1336: checkcast net/minecraft/world/entity/LivingEntity
    //   1339: astore #43
    //   1341: aload #43
    //   1343: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1346: goto -> 1352
    //   1349: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1352: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1355: ldc_w 'Power'
    //   1358: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1361: dadd
    //   1362: ddiv
    //   1363: d2f
    //   1364: iconst_0
    //   1365: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1368: aload #7
    //   1370: instanceof net/minecraft/world/entity/LivingEntity
    //   1373: ifeq -> 1423
    //   1376: aload #7
    //   1378: checkcast net/minecraft/world/entity/LivingEntity
    //   1381: astore #41
    //   1383: aload #41
    //   1385: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1388: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1391: invokevirtual get : ()Ljava/lang/Object;
    //   1394: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1397: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1400: ifeq -> 1423
    //   1403: aload #41
    //   1405: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1408: invokevirtual get : ()Ljava/lang/Object;
    //   1411: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1414: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1417: invokevirtual m_22115_ : ()D
    //   1420: goto -> 1424
    //   1423: dconst_0
    //   1424: dconst_0
    //   1425: dcmpl
    //   1426: ifne -> 1616
    //   1429: aload #7
    //   1431: instanceof net/minecraft/world/entity/LivingEntity
    //   1434: ifeq -> 1484
    //   1437: aload #7
    //   1439: checkcast net/minecraft/world/entity/LivingEntity
    //   1442: astore #42
    //   1444: aload #42
    //   1446: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1449: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1452: invokevirtual get : ()Ljava/lang/Object;
    //   1455: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1458: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1461: ifeq -> 1484
    //   1464: aload #42
    //   1466: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1469: invokevirtual get : ()Ljava/lang/Object;
    //   1472: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1475: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1478: ldc2_w -6.0
    //   1481: invokevirtual m_22100_ : (D)V
    //   1484: aload #7
    //   1486: instanceof net/minecraft/world/entity/LivingEntity
    //   1489: ifeq -> 1537
    //   1492: aload #7
    //   1494: checkcast net/minecraft/world/entity/LivingEntity
    //   1497: astore #42
    //   1499: aload #42
    //   1501: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1504: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1507: invokevirtual get : ()Ljava/lang/Object;
    //   1510: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1513: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1516: ifeq -> 1537
    //   1519: aload #42
    //   1521: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1524: invokevirtual get : ()Ljava/lang/Object;
    //   1527: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1530: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1533: dconst_0
    //   1534: invokevirtual m_22100_ : (D)V
    //   1537: aload_0
    //   1538: aload #7
    //   1540: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1543: aload #7
    //   1545: instanceof software/bernie/geckolib/animatable/GeoEntity
    //   1548: ifeq -> 1592
    //   1551: aload #7
    //   1553: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Ljava/lang/String;
    //   1556: ldc_w 'empty'
    //   1559: invokevirtual equals : (Ljava/lang/Object;)Z
    //   1562: ifeq -> 1616
    //   1565: aload #7
    //   1567: instanceof net/minecraft/world/entity/LivingEntity
    //   1570: ifeq -> 1589
    //   1573: aload #7
    //   1575: checkcast net/minecraft/world/entity/LivingEntity
    //   1578: astore #42
    //   1580: aload #42
    //   1582: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1585: iconst_1
    //   1586: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1589: goto -> 1616
    //   1592: aload #7
    //   1594: instanceof net/minecraft/world/entity/LivingEntity
    //   1597: ifeq -> 1616
    //   1600: aload #7
    //   1602: checkcast net/minecraft/world/entity/LivingEntity
    //   1605: astore #42
    //   1607: aload #42
    //   1609: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1612: iconst_1
    //   1613: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1616: aload #7
    //   1618: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1621: ldc_w 'x_pos'
    //   1624: dload_1
    //   1625: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1628: aload #7
    //   1630: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1633: ldc_w 'y_pos'
    //   1636: dload_3
    //   1637: aload #7
    //   1639: invokevirtual m_20186_ : ()D
    //   1642: aload #7
    //   1644: invokevirtual m_20206_ : ()F
    //   1647: f2d
    //   1648: ldc2_w 0.75
    //   1651: dmul
    //   1652: dadd
    //   1653: invokestatic max : (DD)D
    //   1656: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1659: aload #7
    //   1661: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1664: ldc_w 'z_pos'
    //   1667: dload #5
    //   1669: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1672: aload #7
    //   1674: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1677: ldc_w 'x_power'
    //   1680: aload #7
    //   1682: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1685: getfield f_82479_ : D
    //   1688: ldc2_w 0.5
    //   1691: dmul
    //   1692: dload #25
    //   1694: dmul
    //   1695: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1698: aload #7
    //   1700: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1703: ldc_w 'y_power'
    //   1706: aload #7
    //   1708: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1711: getfield f_82480_ : D
    //   1714: ldc2_w 0.5
    //   1717: dmul
    //   1718: dload #25
    //   1720: dmul
    //   1721: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1724: aload #7
    //   1726: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1729: ldc_w 'z_power'
    //   1732: aload #7
    //   1734: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1737: getfield f_82481_ : D
    //   1740: ldc2_w 0.5
    //   1743: dmul
    //   1744: dload #25
    //   1746: dmul
    //   1747: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1750: ldc2_w 11.0
    //   1753: dload #35
    //   1755: dmul
    //   1756: dconst_1
    //   1757: invokestatic max : (DD)D
    //   1760: dstore #27
    //   1762: iconst_0
    //   1763: istore #41
    //   1765: iload #41
    //   1767: dload #27
    //   1769: d2i
    //   1770: if_icmpge -> 2034
    //   1773: aload #7
    //   1775: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1778: ldc_w 'x_pos'
    //   1781: aload #7
    //   1783: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1786: ldc_w 'x_pos'
    //   1789: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1792: aload #7
    //   1794: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1797: ldc_w 'x_power'
    //   1800: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1803: dadd
    //   1804: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1807: aload #7
    //   1809: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1812: ldc_w 'y_pos'
    //   1815: aload #7
    //   1817: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1820: ldc_w 'y_pos'
    //   1823: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1826: aload #7
    //   1828: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1831: ldc_w 'y_power'
    //   1834: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1837: dadd
    //   1838: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1841: aload #7
    //   1843: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1846: ldc_w 'z_pos'
    //   1849: aload #7
    //   1851: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1854: ldc_w 'z_pos'
    //   1857: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1860: aload #7
    //   1862: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1865: ldc_w 'z_power'
    //   1868: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1871: dadd
    //   1872: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1875: aload #7
    //   1877: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1880: ldc_w 'x_pos'
    //   1883: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1886: dstore #9
    //   1888: aload #7
    //   1890: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1893: ldc_w 'y_pos'
    //   1896: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1899: dstore #11
    //   1901: aload #7
    //   1903: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1906: ldc_w 'z_pos'
    //   1909: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1912: dstore #13
    //   1914: aload #7
    //   1916: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1919: ldc 'Damage'
    //   1921: ldc2_w 11.0
    //   1924: dload #29
    //   1926: dmul
    //   1927: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1930: aload #7
    //   1932: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1935: ldc_w 'knockback'
    //   1938: ldc2_w 1.5
    //   1941: dconst_1
    //   1942: aload #7
    //   1944: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1947: ldc 'cnt6'
    //   1949: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1952: ldc2_w 0.1
    //   1955: dmul
    //   1956: dadd
    //   1957: dmul
    //   1958: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1961: aload #7
    //   1963: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1966: ldc_w 'Range'
    //   1969: ldc2_w 2.0
    //   1972: dload #25
    //   1974: dmul
    //   1975: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1978: aload #7
    //   1980: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1983: ldc_w 'effect'
    //   1986: ldc2_w 5.0
    //   1989: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1992: aload #7
    //   1994: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1997: ldc_w 'projectile_type'
    //   2000: dconst_1
    //   2001: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2004: aload #7
    //   2006: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2009: ldc_w 'attack'
    //   2012: iconst_1
    //   2013: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2016: aload_0
    //   2017: dload #9
    //   2019: dload #11
    //   2021: dload #13
    //   2023: aload #7
    //   2025: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2028: iinc #41, 1
    //   2031: goto -> 1765
    //   2034: aload #7
    //   2036: invokevirtual m_146908_ : ()F
    //   2039: ldc 90.0
    //   2041: fadd
    //   2042: f2d
    //   2043: invokestatic toRadians : (D)D
    //   2046: dstore #17
    //   2048: aload #7
    //   2050: invokevirtual m_146909_ : ()F
    //   2053: f2d
    //   2054: invokestatic toRadians : (D)D
    //   2057: dstore #19
    //   2059: aload #7
    //   2061: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   2064: dstore #33
    //   2066: aload #7
    //   2068: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   2071: dstore #35
    //   2073: aload #7
    //   2075: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   2078: ldc2_w 2.0
    //   2081: invokestatic pow : (DD)D
    //   2084: dload #33
    //   2086: dload #35
    //   2088: dmul
    //   2089: invokestatic sqrt : (D)D
    //   2092: dmul
    //   2093: dstore #25
    //   2095: ldc2_w 2.5
    //   2098: dload #25
    //   2100: dmul
    //   2101: dstore #21
    //   2103: aload #7
    //   2105: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2108: new net/minecraft/world/level/ClipContext
    //   2111: dup
    //   2112: aload #7
    //   2114: fconst_1
    //   2115: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2118: aload #7
    //   2120: fconst_1
    //   2121: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2124: aload #7
    //   2126: fconst_1
    //   2127: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2130: dload #21
    //   2132: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2135: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2138: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2141: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2144: aload #7
    //   2146: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2149: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2152: invokevirtual m_6662_ : ()Lnet/minecraft/world/phys/HitResult$Type;
    //   2155: getstatic net/minecraft/world/phys/HitResult$Type.BLOCK : Lnet/minecraft/world/phys/HitResult$Type;
    //   2158: if_acmpne -> 2422
    //   2161: aload #7
    //   2163: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2166: new net/minecraft/world/level/ClipContext
    //   2169: dup
    //   2170: aload #7
    //   2172: fconst_1
    //   2173: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2176: aload #7
    //   2178: fconst_1
    //   2179: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2182: aload #7
    //   2184: fconst_1
    //   2185: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2188: dload #21
    //   2190: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2193: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2196: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2199: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2202: aload #7
    //   2204: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2207: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2210: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2213: invokevirtual m_123341_ : ()I
    //   2216: i2d
    //   2217: dstore #9
    //   2219: aload #7
    //   2221: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2224: new net/minecraft/world/level/ClipContext
    //   2227: dup
    //   2228: aload #7
    //   2230: fconst_1
    //   2231: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2234: aload #7
    //   2236: fconst_1
    //   2237: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2240: aload #7
    //   2242: fconst_1
    //   2243: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2246: dload #21
    //   2248: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2251: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2254: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2257: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2260: aload #7
    //   2262: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2265: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2268: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2271: invokevirtual m_123342_ : ()I
    //   2274: i2d
    //   2275: dstore #11
    //   2277: aload #7
    //   2279: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2282: new net/minecraft/world/level/ClipContext
    //   2285: dup
    //   2286: aload #7
    //   2288: fconst_1
    //   2289: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2292: aload #7
    //   2294: fconst_1
    //   2295: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2298: aload #7
    //   2300: fconst_1
    //   2301: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2304: dload #21
    //   2306: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2309: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2312: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2315: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2318: aload #7
    //   2320: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2323: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2326: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2329: invokevirtual m_123343_ : ()I
    //   2332: i2d
    //   2333: dstore #13
    //   2335: aload #7
    //   2337: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2340: ldc 'Damage'
    //   2342: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2345: invokestatic sqrt : (D)D
    //   2348: dstore #37
    //   2350: aload #7
    //   2352: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2355: ldc_w 'BlockDamage'
    //   2358: ldc2_w 0.1
    //   2361: dload #23
    //   2363: ldc2_w 16.0
    //   2366: ddiv
    //   2367: dadd
    //   2368: dload #37
    //   2370: ldc2_w 0.25
    //   2373: dmul
    //   2374: dconst_1
    //   2375: invokestatic max : (DD)D
    //   2378: dmul
    //   2379: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2382: aload #7
    //   2384: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2387: ldc_w 'BlockRange'
    //   2390: dconst_1
    //   2391: dload #25
    //   2393: dmul
    //   2394: dload #37
    //   2396: ldc2_w 0.5
    //   2399: dmul
    //   2400: dconst_1
    //   2401: invokestatic max : (DD)D
    //   2404: invokestatic max : (DD)D
    //   2407: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2410: aload_0
    //   2411: dload #9
    //   2413: dload #11
    //   2415: dload #13
    //   2417: aload #7
    //   2419: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2422: aload #7
    //   2424: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2427: ldc 'cnt1'
    //   2429: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2432: ldc2_w 17.0
    //   2435: dcmpl
    //   2436: ifle -> 2451
    //   2439: aload #7
    //   2441: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2444: ldc_w 'skill'
    //   2447: dconst_0
    //   2448: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2451: aload #7
    //   2453: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2456: ldc_w 'attack'
    //   2459: iconst_1
    //   2460: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2463: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #34	-> 0
    //   #35	-> 5
    //   #36	-> 6
    //   #37	-> 9
    //   #38	-> 12
    //   #39	-> 15
    //   #40	-> 18
    //   #41	-> 21
    //   #42	-> 24
    //   #43	-> 27
    //   #44	-> 30
    //   #45	-> 33
    //   #46	-> 36
    //   #47	-> 39
    //   #48	-> 42
    //   #49	-> 45
    //   #50	-> 48
    //   #51	-> 51
    //   #52	-> 54
    //   #53	-> 57
    //   #54	-> 79
    //   #55	-> 135
    //   #56	-> 187
    //   #57	-> 194
    //   #58	-> 201
    //   #59	-> 208
    //   #60	-> 218
    //   #61	-> 235
    //   #62	-> 261
    //   #63	-> 281
    //   #64	-> 294
    //   #66	-> 302
    //   #67	-> 324
    //   #68	-> 350
    //   #69	-> 370
    //   #71	-> 385
    //   #72	-> 399
    //   #73	-> 410
    //   #74	-> 418
    //   #75	-> 440
    //   #76	-> 471
    //   #77	-> 493
    //   #78	-> 506
    //   #79	-> 538
    //   #80	-> 543
    //   #81	-> 562
    //   #83	-> 569
    //   #84	-> 573
    //   #85	-> 592
    //   #86	-> 643
    //   #85	-> 672
    //   #90	-> 676
    //   #91	-> 680
    //   #92	-> 691
    //   #93	-> 706
    //   #96	-> 730
    //   #97	-> 734
    //   #98	-> 744
    //   #99	-> 754
    //   #100	-> 764
    //   #101	-> 774
    //   #102	-> 784
    //   #103	-> 794
    //   #104	-> 809
    //   #105	-> 819
    //   #108	-> 829
    //   #109	-> 844
    //   #110	-> 852
    //   #111	-> 860
    //   #113	-> 868
    //   #114	-> 903
    //   #115	-> 926
    //   #119	-> 934
    //   #120	-> 979
    //   #121	-> 992
    //   #122	-> 1000
    //   #123	-> 1039
    //   #122	-> 1082
    //   #125	-> 1088
    //   #126	-> 1123
    //   #125	-> 1167
    //   #130	-> 1173
    //   #131	-> 1186
    //   #132	-> 1194
    //   #133	-> 1235
    //   #132	-> 1278
    //   #135	-> 1284
    //   #136	-> 1321
    //   #135	-> 1365
    //   #140	-> 1368
    //   #141	-> 1403
    //   #142	-> 1423
    //   #143	-> 1429
    //   #144	-> 1464
    //   #145	-> 1484
    //   #146	-> 1519
    //   #147	-> 1537
    //   #148	-> 1543
    //   #149	-> 1551
    //   #150	-> 1565
    //   #151	-> 1580
    //   #154	-> 1592
    //   #155	-> 1607
    //   #158	-> 1616
    //   #159	-> 1628
    //   #160	-> 1659
    //   #161	-> 1672
    //   #162	-> 1698
    //   #163	-> 1724
    //   #164	-> 1750
    //   #165	-> 1762
    //   #166	-> 1773
    //   #167	-> 1807
    //   #168	-> 1841
    //   #169	-> 1875
    //   #170	-> 1888
    //   #171	-> 1901
    //   #172	-> 1914
    //   #173	-> 1930
    //   #174	-> 1961
    //   #175	-> 1978
    //   #176	-> 1992
    //   #177	-> 2004
    //   #178	-> 2016
    //   #165	-> 2028
    //   #180	-> 2034
    //   #181	-> 2048
    //   #182	-> 2059
    //   #183	-> 2066
    //   #184	-> 2073
    //   #185	-> 2095
    //   #186	-> 2103
    //   #187	-> 2161
    //   #188	-> 2219
    //   #189	-> 2277
    //   #190	-> 2335
    //   #191	-> 2350
    //   #192	-> 2382
    //   #193	-> 2410
    //   #196	-> 2422
    //   #197	-> 2439
    //   #200	-> 2451
    //   #201	-> 2463
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   105	23	41	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   150	25	41	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   250	31	41	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   339	31	41	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   573	103	43	_ent	Lnet/minecraft/world/entity/Entity;
    //   706	24	44	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   680	50	43	_ent	Lnet/minecraft/world/entity/Entity;
    //   809	20	44	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   734	95	43	_ent	Lnet/minecraft/world/entity/Entity;
    //   844	8	43	animatable	Lnet/mcreator/jujutsucraft/entity/EntityAttackStrikeEntity;
    //   883	43	43	_livingEntity32	Lnet/minecraft/world/entity/LivingEntity;
    //   538	396	42	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   506	428	41	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   949	8	41	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1059	8	43	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1143	8	43	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   992	178	42	_level	Lnet/minecraft/world/level/Level;
    //   1255	8	43	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1341	8	43	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1186	182	42	_level	Lnet/minecraft/world/level/Level;
    //   1383	40	41	_livingEntity42	Lnet/minecraft/world/entity/LivingEntity;
    //   1444	40	42	_livingEntity43	Lnet/minecraft/world/entity/LivingEntity;
    //   1499	38	42	_livingEntity44	Lnet/minecraft/world/entity/LivingEntity;
    //   1580	9	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1607	9	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1765	269	41	index0	I
    //   0	2464	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2464	1	x	D
    //   0	2464	3	y	D
    //   0	2464	5	z	D
    //   0	2464	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2455	8	logic_a	Z
    //   12	2452	9	x_pos	D
    //   15	2449	11	y_pos	D
    //   18	2446	13	z_pos	D
    //   21	2443	15	HP	D
    //   24	2440	17	yaw	D
    //   27	2437	19	pitch	D
    //   30	2434	21	dis	D
    //   33	2431	23	strength	D
    //   36	2428	25	range	D
    //   39	2425	27	loop_num	D
    //   42	2422	29	CNT6	D
    //   45	2419	31	entity_size	D
    //   48	2416	33	weapon_size	D
    //   51	2413	35	attack_reach	D
    //   54	2410	37	d	D
    //   57	2407	39	effectConfirm	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackStrongPunchProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */