package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AttackWeakPunchProcedure {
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
    //   51: aload #7
    //   53: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   56: ldc 'cnt1'
    //   58: aload #7
    //   60: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   63: ldc 'cnt1'
    //   65: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   68: dconst_1
    //   69: dadd
    //   70: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   73: aload #7
    //   75: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   78: ldc 'cnt6'
    //   80: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   83: dconst_0
    //   84: dcmpg
    //   85: ifge -> 109
    //   88: dconst_1
    //   89: aload #7
    //   91: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   94: ldc 'cnt6'
    //   96: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   99: ldc2_w 0.1
    //   102: dmul
    //   103: dadd
    //   104: dstore #23
    //   106: goto -> 165
    //   109: dconst_1
    //   110: aload #7
    //   112: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   115: ldc 'cnt6'
    //   117: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   120: aload #7
    //   122: instanceof net/minecraft/world/entity/LivingEntity
    //   125: ifeq -> 158
    //   128: aload #7
    //   130: checkcast net/minecraft/world/entity/LivingEntity
    //   133: astore #37
    //   135: aload #37
    //   137: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   140: invokevirtual get : ()Ljava/lang/Object;
    //   143: checkcast net/minecraft/world/effect/MobEffect
    //   146: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   149: ifeq -> 158
    //   152: ldc2_w 0.3
    //   155: goto -> 161
    //   158: ldc2_w 0.2
    //   161: dmul
    //   162: dadd
    //   163: dstore #23
    //   165: aload #7
    //   167: instanceof net/minecraft/world/entity/LivingEntity
    //   170: ifeq -> 205
    //   173: aload #7
    //   175: checkcast net/minecraft/world/entity/LivingEntity
    //   178: astore #37
    //   180: aload #37
    //   182: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   185: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   188: ifeq -> 205
    //   191: aload #37
    //   193: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   196: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   199: invokevirtual m_19564_ : ()I
    //   202: goto -> 206
    //   205: iconst_0
    //   206: bipush #50
    //   208: invokestatic min : (II)I
    //   211: i2d
    //   212: dload #23
    //   214: dmul
    //   215: dstore #9
    //   217: aload #7
    //   219: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   222: dstore #27
    //   224: aload #7
    //   226: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   229: dstore #31
    //   231: aload #7
    //   233: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   236: dstore #13
    //   238: dload #13
    //   240: dload #13
    //   242: dmul
    //   243: dload #27
    //   245: dload #31
    //   247: dmul
    //   248: invokestatic sqrt : (D)D
    //   251: dmul
    //   252: dstore #13
    //   254: aload #7
    //   256: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   259: ldc 'cnt5'
    //   261: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   264: dconst_0
    //   265: dcmpl
    //   266: ifle -> 290
    //   269: aload #7
    //   271: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   274: ldc 'cnt5'
    //   276: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   279: ldc2_w 100.0
    //   282: dcmpg
    //   283: ifge -> 290
    //   286: iconst_1
    //   287: goto -> 291
    //   290: iconst_0
    //   291: istore #8
    //   293: aload #7
    //   295: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   298: ldc 'cnt1'
    //   300: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   303: ldc2_w 2.0
    //   306: dcmpg
    //   307: ifge -> 377
    //   310: aload #7
    //   312: instanceof net/minecraft/world/entity/LivingEntity
    //   315: ifeq -> 356
    //   318: aload #7
    //   320: checkcast net/minecraft/world/entity/LivingEntity
    //   323: astore #37
    //   325: aload #37
    //   327: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   330: invokevirtual m_5776_ : ()Z
    //   333: ifne -> 356
    //   336: aload #37
    //   338: new net/minecraft/world/effect/MobEffectInstance
    //   341: dup
    //   342: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   345: iconst_2
    //   346: iconst_3
    //   347: iconst_0
    //   348: iconst_0
    //   349: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   352: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   355: pop
    //   356: aload #7
    //   358: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   361: ldc 'Damage'
    //   363: ldc2_w 4.0
    //   366: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   369: aload #7
    //   371: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   374: goto -> 2809
    //   377: aload #7
    //   379: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   382: ldc 'cnt2'
    //   384: aload #7
    //   386: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   389: ldc 'cnt2'
    //   391: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   394: dconst_1
    //   395: dadd
    //   396: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   399: aload #7
    //   401: instanceof net/minecraft/world/entity/LivingEntity
    //   404: ifeq -> 445
    //   407: aload #7
    //   409: checkcast net/minecraft/world/entity/LivingEntity
    //   412: astore #37
    //   414: aload #37
    //   416: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   419: invokevirtual m_5776_ : ()Z
    //   422: ifne -> 445
    //   425: aload #37
    //   427: new net/minecraft/world/effect/MobEffectInstance
    //   430: dup
    //   431: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   434: iconst_2
    //   435: iconst_2
    //   436: iconst_0
    //   437: iconst_0
    //   438: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   441: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   444: pop
    //   445: aload #7
    //   447: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   450: ldc 'cnt2'
    //   452: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   455: dconst_1
    //   456: dcmpl
    //   457: ifne -> 2780
    //   460: iload #8
    //   462: ifne -> 481
    //   465: aload #7
    //   467: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   470: ldc 'cnt4'
    //   472: ldc2_w 3.0
    //   475: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   478: goto -> 500
    //   481: aload #7
    //   483: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   486: ldc 'cnt4'
    //   488: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   491: iconst_1
    //   492: iconst_2
    //   493: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
    //   496: i2d
    //   497: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   500: aload #7
    //   502: invokevirtual m_146908_ : ()F
    //   505: ldc 90.0
    //   507: fadd
    //   508: f2d
    //   509: invokestatic toRadians : (D)D
    //   512: dstore #19
    //   514: aload #7
    //   516: invokevirtual m_146909_ : ()F
    //   519: f2d
    //   520: invokestatic toRadians : (D)D
    //   523: dstore #35
    //   525: ldc2_w 2.5
    //   528: dload #13
    //   530: dmul
    //   531: dstore #21
    //   533: aload #7
    //   535: invokevirtual m_20185_ : ()D
    //   538: dload #19
    //   540: invokestatic cos : (D)D
    //   543: dload #35
    //   545: invokestatic cos : (D)D
    //   548: dmul
    //   549: dload #21
    //   551: dmul
    //   552: dadd
    //   553: dstore #15
    //   555: aload #7
    //   557: invokevirtual m_20186_ : ()D
    //   560: aload #7
    //   562: invokevirtual m_20206_ : ()F
    //   565: f2d
    //   566: ldc2_w 0.75
    //   569: dmul
    //   570: dadd
    //   571: dload #35
    //   573: invokestatic sin : (D)D
    //   576: ldc2_w -1.0
    //   579: dmul
    //   580: dload #21
    //   582: dmul
    //   583: dadd
    //   584: dstore #33
    //   586: aload #7
    //   588: invokevirtual m_20189_ : ()D
    //   591: dload #19
    //   593: invokestatic sin : (D)D
    //   596: dload #35
    //   598: invokestatic cos : (D)D
    //   601: dmul
    //   602: dload #21
    //   604: dmul
    //   605: dadd
    //   606: dstore #17
    //   608: aload_0
    //   609: instanceof net/minecraft/server/level/ServerLevel
    //   612: ifeq -> 1198
    //   615: aload_0
    //   616: checkcast net/minecraft/server/level/ServerLevel
    //   619: astore #37
    //   621: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_ATTACK_STRIKE : Lnet/minecraftforge/registries/RegistryObject;
    //   624: invokevirtual get : ()Ljava/lang/Object;
    //   627: checkcast net/minecraft/world/entity/EntityType
    //   630: aload #37
    //   632: aconst_null
    //   633: aconst_null
    //   634: dload #15
    //   636: dload #33
    //   638: dload #17
    //   640: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   643: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   646: iconst_0
    //   647: iconst_0
    //   648: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   651: astore #38
    //   653: aload #38
    //   655: ifnull -> 1198
    //   658: aload #38
    //   660: aload_0
    //   661: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   666: invokeinterface m_188501_ : ()F
    //   671: ldc 360.0
    //   673: fmul
    //   674: invokevirtual m_146922_ : (F)V
    //   677: aload #7
    //   679: aload #38
    //   681: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   684: aload #38
    //   686: astore #39
    //   688: aload #39
    //   690: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   693: invokevirtual m_5776_ : ()Z
    //   696: ifne -> 791
    //   699: aload #39
    //   701: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   704: ifnull -> 791
    //   707: aload #39
    //   709: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   712: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   715: new net/minecraft/commands/CommandSourceStack
    //   718: dup
    //   719: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   722: aload #39
    //   724: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   727: aload #39
    //   729: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   732: aload #39
    //   734: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   737: instanceof net/minecraft/server/level/ServerLevel
    //   740: ifeq -> 754
    //   743: aload #39
    //   745: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   748: checkcast net/minecraft/server/level/ServerLevel
    //   751: goto -> 755
    //   754: aconst_null
    //   755: iconst_4
    //   756: aload #39
    //   758: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   761: invokeinterface getString : ()Ljava/lang/String;
    //   766: aload #39
    //   768: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   771: aload #39
    //   773: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   776: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   779: aload #39
    //   781: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   784: ldc_w 'data merge entity @s {Invulnerable:1b,NoAI:1b}'
    //   787: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   790: pop
    //   791: aload #38
    //   793: astore #39
    //   795: aload #39
    //   797: dload #15
    //   799: dload #33
    //   801: dload #17
    //   803: invokevirtual m_6021_ : (DDD)V
    //   806: aload #39
    //   808: instanceof net/minecraft/server/level/ServerPlayer
    //   811: ifeq -> 845
    //   814: aload #39
    //   816: checkcast net/minecraft/server/level/ServerPlayer
    //   819: astore #40
    //   821: aload #40
    //   823: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   826: dload #15
    //   828: dload #33
    //   830: dload #17
    //   832: aload #39
    //   834: invokevirtual m_146908_ : ()F
    //   837: aload #39
    //   839: invokevirtual m_146909_ : ()F
    //   842: invokevirtual m_9774_ : (DDDFF)V
    //   845: aload #38
    //   847: astore #39
    //   849: aload #39
    //   851: aload #7
    //   853: invokevirtual m_146908_ : ()F
    //   856: invokevirtual m_146922_ : (F)V
    //   859: aload #39
    //   861: aload #7
    //   863: invokevirtual m_146909_ : ()F
    //   866: invokevirtual m_146926_ : (F)V
    //   869: aload #39
    //   871: aload #39
    //   873: invokevirtual m_146908_ : ()F
    //   876: invokevirtual m_5618_ : (F)V
    //   879: aload #39
    //   881: aload #39
    //   883: invokevirtual m_146908_ : ()F
    //   886: invokevirtual m_5616_ : (F)V
    //   889: aload #39
    //   891: aload #39
    //   893: invokevirtual m_146908_ : ()F
    //   896: putfield f_19859_ : F
    //   899: aload #39
    //   901: aload #39
    //   903: invokevirtual m_146909_ : ()F
    //   906: putfield f_19860_ : F
    //   909: aload #39
    //   911: instanceof net/minecraft/world/entity/LivingEntity
    //   914: ifeq -> 944
    //   917: aload #39
    //   919: checkcast net/minecraft/world/entity/LivingEntity
    //   922: astore #40
    //   924: aload #40
    //   926: aload #40
    //   928: invokevirtual m_146908_ : ()F
    //   931: putfield f_20884_ : F
    //   934: aload #40
    //   936: aload #40
    //   938: invokevirtual m_146908_ : ()F
    //   941: putfield f_20886_ : F
    //   944: aload #38
    //   946: instanceof net/mcreator/jujutsucraft/entity/EntityAttackStrikeEntity
    //   949: ifeq -> 967
    //   952: aload #38
    //   954: checkcast net/mcreator/jujutsucraft/entity/EntityAttackStrikeEntity
    //   957: astore #39
    //   959: aload #39
    //   961: ldc_w 'slash_white'
    //   964: invokevirtual setTexture : (Ljava/lang/String;)V
    //   967: aload #38
    //   969: instanceof net/mcreator/jujutsucraft/entity/EntityAttackStrikeEntity
    //   972: ifeq -> 998
    //   975: aload #38
    //   977: aload #7
    //   979: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   982: ldc 'cnt4'
    //   984: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   987: invokestatic round : (D)J
    //   990: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   995: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   998: aload #38
    //   1000: instanceof net/minecraft/world/entity/LivingEntity
    //   1003: ifeq -> 1056
    //   1006: aload #38
    //   1008: checkcast net/minecraft/world/entity/LivingEntity
    //   1011: astore #39
    //   1013: aload #39
    //   1015: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1018: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1021: invokevirtual get : ()Ljava/lang/Object;
    //   1024: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1027: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1030: ifeq -> 1056
    //   1033: aload #39
    //   1035: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1038: invokevirtual get : ()Ljava/lang/Object;
    //   1041: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1044: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1047: ldc2_w 2.0
    //   1050: dload #13
    //   1052: dmul
    //   1053: invokevirtual m_22100_ : (D)V
    //   1056: iload #8
    //   1058: ifeq -> 1190
    //   1061: aload #38
    //   1063: astore #39
    //   1065: aload #39
    //   1067: aload #7
    //   1069: invokevirtual m_146908_ : ()F
    //   1072: f2d
    //   1073: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1076: ldc2_w -22.5
    //   1079: ldc2_w 22.5
    //   1082: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1085: dadd
    //   1086: d2f
    //   1087: invokevirtual m_146922_ : (F)V
    //   1090: aload #39
    //   1092: aload #7
    //   1094: invokevirtual m_146909_ : ()F
    //   1097: f2d
    //   1098: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1101: ldc2_w -11.25
    //   1104: ldc2_w 11.25
    //   1107: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1110: dadd
    //   1111: d2f
    //   1112: invokevirtual m_146926_ : (F)V
    //   1115: aload #39
    //   1117: aload #39
    //   1119: invokevirtual m_146908_ : ()F
    //   1122: invokevirtual m_5618_ : (F)V
    //   1125: aload #39
    //   1127: aload #39
    //   1129: invokevirtual m_146908_ : ()F
    //   1132: invokevirtual m_5616_ : (F)V
    //   1135: aload #39
    //   1137: aload #39
    //   1139: invokevirtual m_146908_ : ()F
    //   1142: putfield f_19859_ : F
    //   1145: aload #39
    //   1147: aload #39
    //   1149: invokevirtual m_146909_ : ()F
    //   1152: putfield f_19860_ : F
    //   1155: aload #39
    //   1157: instanceof net/minecraft/world/entity/LivingEntity
    //   1160: ifeq -> 1190
    //   1163: aload #39
    //   1165: checkcast net/minecraft/world/entity/LivingEntity
    //   1168: astore #40
    //   1170: aload #40
    //   1172: aload #40
    //   1174: invokevirtual m_146908_ : ()F
    //   1177: putfield f_20884_ : F
    //   1180: aload #40
    //   1182: aload #40
    //   1184: invokevirtual m_146908_ : ()F
    //   1187: putfield f_20886_ : F
    //   1190: aload #37
    //   1192: aload #38
    //   1194: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1197: pop
    //   1198: aload #7
    //   1200: instanceof net/minecraft/world/entity/LivingEntity
    //   1203: ifeq -> 1221
    //   1206: aload #7
    //   1208: checkcast net/minecraft/world/entity/LivingEntity
    //   1211: astore #37
    //   1213: aload #37
    //   1215: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1218: goto -> 1224
    //   1221: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1224: new net/minecraft/resources/ResourceLocation
    //   1227: dup
    //   1228: ldc_w 'forge:spear'
    //   1231: invokespecial <init> : (Ljava/lang/String;)V
    //   1234: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1237: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1240: ifeq -> 1433
    //   1243: aload_0
    //   1244: instanceof net/minecraft/world/level/Level
    //   1247: ifeq -> 1430
    //   1250: aload_0
    //   1251: checkcast net/minecraft/world/level/Level
    //   1254: astore #38
    //   1256: aload #38
    //   1258: invokevirtual m_5776_ : ()Z
    //   1261: ifne -> 1350
    //   1264: aload #38
    //   1266: aconst_null
    //   1267: dload_1
    //   1268: dload_3
    //   1269: dload #5
    //   1271: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1274: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1277: new net/minecraft/resources/ResourceLocation
    //   1280: dup
    //   1281: ldc_w 'entity.player.attack.sweep'
    //   1284: invokespecial <init> : (Ljava/lang/String;)V
    //   1287: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1292: checkcast net/minecraft/sounds/SoundEvent
    //   1295: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1298: dload #13
    //   1300: dconst_1
    //   1301: dmul
    //   1302: d2f
    //   1303: dconst_1
    //   1304: dload #27
    //   1306: aload #7
    //   1308: instanceof net/minecraft/world/entity/LivingEntity
    //   1311: ifeq -> 1329
    //   1314: aload #7
    //   1316: checkcast net/minecraft/world/entity/LivingEntity
    //   1319: astore #39
    //   1321: aload #39
    //   1323: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1326: goto -> 1332
    //   1329: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1332: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1335: ldc_w 'Power'
    //   1338: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1341: dadd
    //   1342: ddiv
    //   1343: d2f
    //   1344: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1347: goto -> 1430
    //   1350: aload #38
    //   1352: dload_1
    //   1353: dload_3
    //   1354: dload #5
    //   1356: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1359: new net/minecraft/resources/ResourceLocation
    //   1362: dup
    //   1363: ldc_w 'entity.player.attack.sweep'
    //   1366: invokespecial <init> : (Ljava/lang/String;)V
    //   1369: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1374: checkcast net/minecraft/sounds/SoundEvent
    //   1377: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1380: dload #13
    //   1382: dconst_1
    //   1383: dmul
    //   1384: d2f
    //   1385: dconst_1
    //   1386: dload #27
    //   1388: aload #7
    //   1390: instanceof net/minecraft/world/entity/LivingEntity
    //   1393: ifeq -> 1411
    //   1396: aload #7
    //   1398: checkcast net/minecraft/world/entity/LivingEntity
    //   1401: astore #39
    //   1403: aload #39
    //   1405: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1408: goto -> 1414
    //   1411: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1414: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1417: ldc_w 'Power'
    //   1420: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1423: dadd
    //   1424: ddiv
    //   1425: d2f
    //   1426: iconst_0
    //   1427: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1430: goto -> 1624
    //   1433: aload_0
    //   1434: instanceof net/minecraft/world/level/Level
    //   1437: ifeq -> 1624
    //   1440: aload_0
    //   1441: checkcast net/minecraft/world/level/Level
    //   1444: astore #38
    //   1446: aload #38
    //   1448: invokevirtual m_5776_ : ()Z
    //   1451: ifne -> 1542
    //   1454: aload #38
    //   1456: aconst_null
    //   1457: dload_1
    //   1458: dload_3
    //   1459: dload #5
    //   1461: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1464: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1467: new net/minecraft/resources/ResourceLocation
    //   1470: dup
    //   1471: ldc_w 'entity.wither.shoot'
    //   1474: invokespecial <init> : (Ljava/lang/String;)V
    //   1477: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1482: checkcast net/minecraft/sounds/SoundEvent
    //   1485: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1488: dload #13
    //   1490: ldc2_w 0.25
    //   1493: dmul
    //   1494: d2f
    //   1495: dconst_1
    //   1496: dload #27
    //   1498: aload #7
    //   1500: instanceof net/minecraft/world/entity/LivingEntity
    //   1503: ifeq -> 1521
    //   1506: aload #7
    //   1508: checkcast net/minecraft/world/entity/LivingEntity
    //   1511: astore #39
    //   1513: aload #39
    //   1515: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1518: goto -> 1524
    //   1521: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1524: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1527: ldc_w 'Power'
    //   1530: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1533: dadd
    //   1534: ddiv
    //   1535: d2f
    //   1536: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1539: goto -> 1624
    //   1542: aload #38
    //   1544: dload_1
    //   1545: dload_3
    //   1546: dload #5
    //   1548: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1551: new net/minecraft/resources/ResourceLocation
    //   1554: dup
    //   1555: ldc_w 'entity.wither.shoot'
    //   1558: invokespecial <init> : (Ljava/lang/String;)V
    //   1561: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1566: checkcast net/minecraft/sounds/SoundEvent
    //   1569: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1572: dload #13
    //   1574: ldc2_w 0.25
    //   1577: dmul
    //   1578: d2f
    //   1579: dconst_1
    //   1580: dload #27
    //   1582: aload #7
    //   1584: instanceof net/minecraft/world/entity/LivingEntity
    //   1587: ifeq -> 1605
    //   1590: aload #7
    //   1592: checkcast net/minecraft/world/entity/LivingEntity
    //   1595: astore #39
    //   1597: aload #39
    //   1599: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1602: goto -> 1608
    //   1605: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1608: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1611: ldc_w 'Power'
    //   1614: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1617: dadd
    //   1618: ddiv
    //   1619: d2f
    //   1620: iconst_0
    //   1621: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1624: aload #7
    //   1626: instanceof net/minecraft/world/entity/LivingEntity
    //   1629: ifeq -> 1679
    //   1632: aload #7
    //   1634: checkcast net/minecraft/world/entity/LivingEntity
    //   1637: astore #37
    //   1639: aload #37
    //   1641: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1644: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1647: invokevirtual get : ()Ljava/lang/Object;
    //   1650: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1653: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1656: ifeq -> 1679
    //   1659: aload #37
    //   1661: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1664: invokevirtual get : ()Ljava/lang/Object;
    //   1667: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1670: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1673: invokevirtual m_22115_ : ()D
    //   1676: goto -> 1680
    //   1679: dconst_0
    //   1680: dconst_0
    //   1681: dcmpl
    //   1682: ifne -> 1881
    //   1685: aload #7
    //   1687: instanceof net/minecraft/world/entity/LivingEntity
    //   1690: ifeq -> 1740
    //   1693: aload #7
    //   1695: checkcast net/minecraft/world/entity/LivingEntity
    //   1698: astore #38
    //   1700: aload #38
    //   1702: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1705: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1708: invokevirtual get : ()Ljava/lang/Object;
    //   1711: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1714: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1717: ifeq -> 1740
    //   1720: aload #38
    //   1722: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1725: invokevirtual get : ()Ljava/lang/Object;
    //   1728: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1731: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1734: ldc2_w 100.0
    //   1737: invokevirtual m_22100_ : (D)V
    //   1740: aload #7
    //   1742: instanceof net/minecraft/world/entity/LivingEntity
    //   1745: ifeq -> 1802
    //   1748: aload #7
    //   1750: checkcast net/minecraft/world/entity/LivingEntity
    //   1753: astore #38
    //   1755: aload #38
    //   1757: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1760: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1763: invokevirtual get : ()Ljava/lang/Object;
    //   1766: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1769: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1772: ifeq -> 1802
    //   1775: aload #38
    //   1777: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1780: invokevirtual get : ()Ljava/lang/Object;
    //   1783: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1786: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1789: aload #7
    //   1791: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1794: ldc 'cnt5'
    //   1796: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1799: invokevirtual m_22100_ : (D)V
    //   1802: aload_0
    //   1803: aload #7
    //   1805: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1808: aload #7
    //   1810: instanceof software/bernie/geckolib/animatable/GeoEntity
    //   1813: ifeq -> 1857
    //   1816: aload #7
    //   1818: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Ljava/lang/String;
    //   1821: ldc_w 'empty'
    //   1824: invokevirtual equals : (Ljava/lang/Object;)Z
    //   1827: ifeq -> 1881
    //   1830: aload #7
    //   1832: instanceof net/minecraft/world/entity/LivingEntity
    //   1835: ifeq -> 1854
    //   1838: aload #7
    //   1840: checkcast net/minecraft/world/entity/LivingEntity
    //   1843: astore #38
    //   1845: aload #38
    //   1847: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1850: iconst_1
    //   1851: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1854: goto -> 1881
    //   1857: aload #7
    //   1859: instanceof net/minecraft/world/entity/LivingEntity
    //   1862: ifeq -> 1881
    //   1865: aload #7
    //   1867: checkcast net/minecraft/world/entity/LivingEntity
    //   1870: astore #38
    //   1872: aload #38
    //   1874: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1877: iconst_1
    //   1878: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1881: aload #7
    //   1883: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1886: ldc_w 'x_pos'
    //   1889: dload_1
    //   1890: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1893: aload #7
    //   1895: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1898: ldc_w 'y_pos'
    //   1901: dload_3
    //   1902: aload #7
    //   1904: invokevirtual m_20186_ : ()D
    //   1907: aload #7
    //   1909: invokevirtual m_20206_ : ()F
    //   1912: f2d
    //   1913: ldc2_w 0.75
    //   1916: dmul
    //   1917: dadd
    //   1918: invokestatic max : (DD)D
    //   1921: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1924: aload #7
    //   1926: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1929: ldc_w 'z_pos'
    //   1932: dload #5
    //   1934: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1937: aload #7
    //   1939: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1942: ldc_w 'x_power'
    //   1945: aload #7
    //   1947: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1950: getfield f_82479_ : D
    //   1953: ldc2_w 0.5
    //   1956: dmul
    //   1957: dload #13
    //   1959: dmul
    //   1960: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1963: aload #7
    //   1965: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1968: ldc_w 'y_power'
    //   1971: aload #7
    //   1973: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1976: getfield f_82480_ : D
    //   1979: ldc2_w 0.5
    //   1982: dmul
    //   1983: dload #13
    //   1985: dmul
    //   1986: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1989: aload #7
    //   1991: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1994: ldc_w 'z_power'
    //   1997: aload #7
    //   1999: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2002: getfield f_82481_ : D
    //   2005: ldc2_w 0.5
    //   2008: dmul
    //   2009: dload #13
    //   2011: dmul
    //   2012: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2015: ldc2_w 11.0
    //   2018: dload #31
    //   2020: dmul
    //   2021: dconst_1
    //   2022: invokestatic max : (DD)D
    //   2025: dstore #29
    //   2027: aload #7
    //   2029: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2032: ldc 'cnt6'
    //   2034: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2037: dstore #25
    //   2039: iload #8
    //   2041: ifeq -> 2057
    //   2044: aload #7
    //   2046: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2049: ldc 'cnt6'
    //   2051: ldc2_w -1.0
    //   2054: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2057: iconst_0
    //   2058: istore #37
    //   2060: iload #37
    //   2062: dload #29
    //   2064: d2i
    //   2065: if_icmpge -> 2344
    //   2068: aload #7
    //   2070: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2073: ldc_w 'x_pos'
    //   2076: aload #7
    //   2078: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2081: ldc_w 'x_pos'
    //   2084: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2087: aload #7
    //   2089: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2092: ldc_w 'x_power'
    //   2095: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2098: dadd
    //   2099: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2102: aload #7
    //   2104: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2107: ldc_w 'y_pos'
    //   2110: aload #7
    //   2112: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2115: ldc_w 'y_pos'
    //   2118: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2121: aload #7
    //   2123: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2126: ldc_w 'y_power'
    //   2129: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2132: dadd
    //   2133: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2136: aload #7
    //   2138: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2141: ldc_w 'z_pos'
    //   2144: aload #7
    //   2146: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2149: ldc_w 'z_pos'
    //   2152: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2155: aload #7
    //   2157: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2160: ldc_w 'z_power'
    //   2163: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2166: dadd
    //   2167: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2170: aload #7
    //   2172: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2175: ldc_w 'x_pos'
    //   2178: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2181: dstore #15
    //   2183: aload #7
    //   2185: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2188: ldc_w 'y_pos'
    //   2191: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2194: dstore #33
    //   2196: aload #7
    //   2198: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2201: ldc_w 'z_pos'
    //   2204: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2207: dstore #17
    //   2209: aload #7
    //   2211: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2214: ldc 'Damage'
    //   2216: ldc2_w 9.0
    //   2219: dload #23
    //   2221: dmul
    //   2222: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2225: aload #7
    //   2227: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2230: ldc_w 'knockback'
    //   2233: iload #8
    //   2235: ifne -> 2265
    //   2238: ldc2_w 0.25
    //   2241: dconst_1
    //   2242: aload #7
    //   2244: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2247: ldc 'cnt6'
    //   2249: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2252: dconst_0
    //   2253: invokestatic max : (DD)D
    //   2256: ldc2_w 0.5
    //   2259: dmul
    //   2260: dadd
    //   2261: dmul
    //   2262: goto -> 2268
    //   2265: ldc2_w 0.01
    //   2268: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2271: aload #7
    //   2273: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2276: ldc_w 'Range'
    //   2279: ldc2_w 2.0
    //   2282: dload #13
    //   2284: dmul
    //   2285: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2288: aload #7
    //   2290: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2293: ldc_w 'effect'
    //   2296: ldc2_w 5.0
    //   2299: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2302: aload #7
    //   2304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2307: ldc_w 'projectile_type'
    //   2310: dconst_1
    //   2311: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2314: aload #7
    //   2316: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2319: ldc_w 'attack'
    //   2322: iconst_1
    //   2323: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2326: aload_0
    //   2327: dload #15
    //   2329: dload #33
    //   2331: dload #17
    //   2333: aload #7
    //   2335: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2338: iinc #37, 1
    //   2341: goto -> 2060
    //   2344: aload #7
    //   2346: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2349: ldc 'cnt6'
    //   2351: dload #25
    //   2353: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2356: aload #7
    //   2358: invokevirtual m_146908_ : ()F
    //   2361: ldc 90.0
    //   2363: fadd
    //   2364: f2d
    //   2365: invokestatic toRadians : (D)D
    //   2368: dstore #19
    //   2370: aload #7
    //   2372: invokevirtual m_146909_ : ()F
    //   2375: f2d
    //   2376: invokestatic toRadians : (D)D
    //   2379: dstore #35
    //   2381: aload #7
    //   2383: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   2386: dstore #27
    //   2388: aload #7
    //   2390: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   2393: dstore #31
    //   2395: aload #7
    //   2397: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   2400: dstore #13
    //   2402: dload #13
    //   2404: dload #13
    //   2406: dmul
    //   2407: dload #27
    //   2409: dload #31
    //   2411: dmul
    //   2412: invokestatic sqrt : (D)D
    //   2415: dmul
    //   2416: dstore #13
    //   2418: ldc2_w 2.5
    //   2421: dload #13
    //   2423: dmul
    //   2424: dstore #21
    //   2426: aload #7
    //   2428: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2431: new net/minecraft/world/level/ClipContext
    //   2434: dup
    //   2435: aload #7
    //   2437: fconst_1
    //   2438: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2441: aload #7
    //   2443: fconst_1
    //   2444: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2447: aload #7
    //   2449: fconst_1
    //   2450: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2453: dload #21
    //   2455: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2458: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2461: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2464: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2467: aload #7
    //   2469: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2472: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2475: invokevirtual m_6662_ : ()Lnet/minecraft/world/phys/HitResult$Type;
    //   2478: getstatic net/minecraft/world/phys/HitResult$Type.BLOCK : Lnet/minecraft/world/phys/HitResult$Type;
    //   2481: if_acmpne -> 2780
    //   2484: aload #7
    //   2486: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2489: new net/minecraft/world/level/ClipContext
    //   2492: dup
    //   2493: aload #7
    //   2495: fconst_1
    //   2496: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2499: aload #7
    //   2501: fconst_1
    //   2502: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2505: aload #7
    //   2507: fconst_1
    //   2508: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2511: dload #21
    //   2513: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2516: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2519: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2522: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2525: aload #7
    //   2527: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2530: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2533: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2536: invokevirtual m_123341_ : ()I
    //   2539: i2d
    //   2540: dstore #15
    //   2542: aload #7
    //   2544: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2547: new net/minecraft/world/level/ClipContext
    //   2550: dup
    //   2551: aload #7
    //   2553: fconst_1
    //   2554: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2557: aload #7
    //   2559: fconst_1
    //   2560: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2563: aload #7
    //   2565: fconst_1
    //   2566: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2569: dload #21
    //   2571: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2574: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2577: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2580: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2583: aload #7
    //   2585: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2588: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2591: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2594: invokevirtual m_123342_ : ()I
    //   2597: i2d
    //   2598: dstore #33
    //   2600: aload #7
    //   2602: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2605: new net/minecraft/world/level/ClipContext
    //   2608: dup
    //   2609: aload #7
    //   2611: fconst_1
    //   2612: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2615: aload #7
    //   2617: fconst_1
    //   2618: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2621: aload #7
    //   2623: fconst_1
    //   2624: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2627: dload #21
    //   2629: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2632: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2635: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2638: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2641: aload #7
    //   2643: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2646: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2649: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2652: invokevirtual m_123343_ : ()I
    //   2655: i2d
    //   2656: dstore #17
    //   2658: aload #7
    //   2660: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2663: ldc 'Damage'
    //   2665: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2668: invokestatic sqrt : (D)D
    //   2671: dstore #11
    //   2673: aload #7
    //   2675: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2678: ldc_w 'BlockDamage'
    //   2681: ldc2_w 0.1
    //   2684: dload #9
    //   2686: ldc2_w 16.0
    //   2689: ddiv
    //   2690: dadd
    //   2691: dload #11
    //   2693: ldc2_w 0.25
    //   2696: dmul
    //   2697: dconst_1
    //   2698: invokestatic max : (DD)D
    //   2701: dmul
    //   2702: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2705: aload #7
    //   2707: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2710: ldc_w 'BlockRange'
    //   2713: dconst_1
    //   2714: dload #13
    //   2716: dmul
    //   2717: dload #11
    //   2719: ldc2_w 0.5
    //   2722: dmul
    //   2723: dconst_1
    //   2724: invokestatic max : (DD)D
    //   2727: invokestatic max : (DD)D
    //   2730: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2733: aload #7
    //   2735: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2738: ldc_w 'knockback'
    //   2741: ldc2_w 0.25
    //   2744: dconst_1
    //   2745: aload #7
    //   2747: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2750: ldc 'cnt6'
    //   2752: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2755: dconst_0
    //   2756: invokestatic max : (DD)D
    //   2759: ldc2_w 0.5
    //   2762: dmul
    //   2763: dadd
    //   2764: dmul
    //   2765: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2768: aload_0
    //   2769: dload #15
    //   2771: dload #33
    //   2773: dload #17
    //   2775: aload #7
    //   2777: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2780: aload #7
    //   2782: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2785: ldc 'cnt2'
    //   2787: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2790: ldc2_w 10.0
    //   2793: dcmpl
    //   2794: iflt -> 2809
    //   2797: aload #7
    //   2799: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2802: ldc_w 'skill'
    //   2805: dconst_0
    //   2806: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2809: aload #7
    //   2811: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2814: ldc_w 'attack'
    //   2817: iconst_1
    //   2818: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2821: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #36	-> 0
    //   #37	-> 5
    //   #38	-> 6
    //   #39	-> 9
    //   #40	-> 12
    //   #41	-> 15
    //   #42	-> 18
    //   #43	-> 21
    //   #44	-> 24
    //   #45	-> 27
    //   #46	-> 30
    //   #47	-> 33
    //   #48	-> 36
    //   #49	-> 39
    //   #50	-> 42
    //   #51	-> 45
    //   #52	-> 48
    //   #53	-> 51
    //   #54	-> 73
    //   #55	-> 88
    //   #57	-> 109
    //   #59	-> 165
    //   #60	-> 217
    //   #61	-> 224
    //   #62	-> 231
    //   #63	-> 238
    //   #64	-> 254
    //   #65	-> 293
    //   #66	-> 310
    //   #67	-> 336
    //   #68	-> 356
    //   #69	-> 369
    //   #71	-> 377
    //   #72	-> 399
    //   #73	-> 425
    //   #74	-> 445
    //   #75	-> 460
    //   #76	-> 465
    //   #78	-> 481
    //   #81	-> 500
    //   #82	-> 514
    //   #83	-> 525
    //   #84	-> 533
    //   #85	-> 555
    //   #86	-> 586
    //   #87	-> 608
    //   #88	-> 621
    //   #89	-> 653
    //   #90	-> 658
    //   #91	-> 677
    //   #93	-> 684
    //   #94	-> 688
    //   #95	-> 707
    //   #96	-> 758
    //   #95	-> 787
    //   #100	-> 791
    //   #101	-> 795
    //   #102	-> 806
    //   #103	-> 821
    //   #106	-> 845
    //   #107	-> 849
    //   #108	-> 859
    //   #109	-> 869
    //   #110	-> 879
    //   #111	-> 889
    //   #112	-> 899
    //   #113	-> 909
    //   #114	-> 924
    //   #115	-> 934
    //   #118	-> 944
    //   #119	-> 959
    //   #120	-> 967
    //   #121	-> 975
    //   #123	-> 998
    //   #124	-> 1033
    //   #125	-> 1056
    //   #127	-> 1061
    //   #128	-> 1065
    //   #129	-> 1090
    //   #130	-> 1115
    //   #131	-> 1125
    //   #132	-> 1135
    //   #133	-> 1145
    //   #134	-> 1155
    //   #135	-> 1170
    //   #136	-> 1180
    //   #140	-> 1190
    //   #144	-> 1198
    //   #145	-> 1243
    //   #146	-> 1256
    //   #147	-> 1264
    //   #148	-> 1303
    //   #147	-> 1344
    //   #150	-> 1350
    //   #151	-> 1385
    //   #150	-> 1427
    //   #155	-> 1433
    //   #156	-> 1446
    //   #157	-> 1454
    //   #158	-> 1495
    //   #157	-> 1536
    //   #160	-> 1542
    //   #161	-> 1579
    //   #160	-> 1621
    //   #165	-> 1624
    //   #166	-> 1659
    //   #167	-> 1679
    //   #168	-> 1685
    //   #169	-> 1720
    //   #170	-> 1740
    //   #171	-> 1775
    //   #172	-> 1802
    //   #173	-> 1808
    //   #174	-> 1816
    //   #175	-> 1830
    //   #176	-> 1845
    //   #179	-> 1857
    //   #180	-> 1872
    //   #183	-> 1881
    //   #184	-> 1893
    //   #185	-> 1924
    //   #186	-> 1937
    //   #187	-> 1963
    //   #188	-> 1989
    //   #189	-> 2015
    //   #190	-> 2027
    //   #191	-> 2039
    //   #192	-> 2044
    //   #194	-> 2057
    //   #195	-> 2068
    //   #196	-> 2102
    //   #197	-> 2136
    //   #198	-> 2170
    //   #199	-> 2183
    //   #200	-> 2196
    //   #201	-> 2209
    //   #202	-> 2225
    //   #203	-> 2271
    //   #204	-> 2288
    //   #205	-> 2302
    //   #206	-> 2314
    //   #207	-> 2326
    //   #194	-> 2338
    //   #209	-> 2344
    //   #210	-> 2356
    //   #211	-> 2370
    //   #212	-> 2381
    //   #213	-> 2388
    //   #214	-> 2395
    //   #215	-> 2402
    //   #216	-> 2418
    //   #217	-> 2426
    //   #218	-> 2484
    //   #219	-> 2542
    //   #220	-> 2600
    //   #221	-> 2658
    //   #222	-> 2673
    //   #223	-> 2705
    //   #224	-> 2733
    //   #225	-> 2768
    //   #228	-> 2780
    //   #229	-> 2797
    //   #232	-> 2809
    //   #233	-> 2821
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   135	23	37	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   180	25	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   325	31	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   414	31	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   688	103	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   821	24	40	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   795	50	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   924	20	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   849	95	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   959	8	39	animatable	Lnet/mcreator/jujutsucraft/entity/EntityAttackStrikeEntity;
    //   1013	43	39	_livingEntity40	Lnet/minecraft/world/entity/LivingEntity;
    //   1170	20	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1065	125	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   653	545	38	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   621	577	37	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1213	8	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1321	8	39	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1403	8	39	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1256	174	38	_level	Lnet/minecraft/world/level/Level;
    //   1513	8	39	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1597	8	39	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1446	178	38	_level	Lnet/minecraft/world/level/Level;
    //   1639	40	37	_livingEntity56	Lnet/minecraft/world/entity/LivingEntity;
    //   1700	40	38	_livingEntity57	Lnet/minecraft/world/entity/LivingEntity;
    //   1755	47	38	_livingEntity59	Lnet/minecraft/world/entity/LivingEntity;
    //   1845	9	38	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1872	9	38	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2060	284	37	index0	I
    //   0	2822	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2822	1	x	D
    //   0	2822	3	y	D
    //   0	2822	5	z	D
    //   0	2822	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2813	8	combo	Z
    //   12	2810	9	strength	D
    //   15	2807	11	d	D
    //   18	2804	13	range	D
    //   21	2801	15	x_pos	D
    //   24	2798	17	z_pos	D
    //   27	2795	19	yaw	D
    //   30	2792	21	dis	D
    //   33	2789	23	CNT6	D
    //   36	2786	25	old_cnt6	D
    //   39	2783	27	weapon_size	D
    //   42	2780	29	loop_num	D
    //   45	2777	31	attack_reach	D
    //   48	2774	33	y_pos	D
    //   51	2771	35	pitch	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackWeakPunchProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */