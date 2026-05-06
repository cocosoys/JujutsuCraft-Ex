package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class FistGunProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: dconst_0
    //   10: dstore #4
    //   12: dconst_0
    //   13: dstore #6
    //   15: dconst_0
    //   16: dstore #8
    //   18: dconst_0
    //   19: dstore #10
    //   21: dconst_0
    //   22: dstore #12
    //   24: dconst_0
    //   25: dstore #14
    //   27: aload_1
    //   28: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   31: ldc 'cnt1'
    //   33: aload_1
    //   34: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   37: ldc 'cnt1'
    //   39: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   42: dconst_1
    //   43: dadd
    //   44: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   47: aload_1
    //   48: instanceof net/minecraft/world/entity/LivingEntity
    //   51: ifeq -> 92
    //   54: aload_1
    //   55: checkcast net/minecraft/world/entity/LivingEntity
    //   58: astore #16
    //   60: aload #16
    //   62: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   65: invokevirtual m_5776_ : ()Z
    //   68: ifne -> 92
    //   71: aload #16
    //   73: new net/minecraft/world/effect/MobEffectInstance
    //   76: dup
    //   77: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   80: bipush #10
    //   82: iconst_4
    //   83: iconst_0
    //   84: iconst_0
    //   85: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   88: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   91: pop
    //   92: bipush #10
    //   94: aload_1
    //   95: instanceof net/minecraft/world/entity/LivingEntity
    //   98: ifeq -> 132
    //   101: aload_1
    //   102: checkcast net/minecraft/world/entity/LivingEntity
    //   105: astore #16
    //   107: aload #16
    //   109: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   112: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   115: ifeq -> 132
    //   118: aload #16
    //   120: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   123: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   126: invokevirtual m_19564_ : ()I
    //   129: goto -> 133
    //   132: iconst_0
    //   133: iconst_2
    //   134: imul
    //   135: iadd
    //   136: i2d
    //   137: dstore #10
    //   139: aload_1
    //   140: instanceof net/minecraft/world/entity/Mob
    //   143: ifeq -> 160
    //   146: aload_1
    //   147: checkcast net/minecraft/world/entity/Mob
    //   150: astore #16
    //   152: aload #16
    //   154: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   157: goto -> 161
    //   160: aconst_null
    //   161: instanceof net/minecraft/world/entity/LivingEntity
    //   164: istore_3
    //   165: iload_3
    //   166: ifeq -> 338
    //   169: aload_1
    //   170: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   173: ldc 'PRESS_Z'
    //   175: iconst_0
    //   176: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   179: aload_1
    //   180: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   183: ldc2_w 8.0
    //   186: dcmpl
    //   187: ifle -> 338
    //   190: aload_1
    //   191: instanceof net/minecraft/world/entity/Mob
    //   194: ifeq -> 211
    //   197: aload_1
    //   198: checkcast net/minecraft/world/entity/Mob
    //   201: astore #16
    //   203: aload #16
    //   205: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   208: goto -> 212
    //   211: aconst_null
    //   212: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   215: ldc 'skill'
    //   217: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   220: dconst_0
    //   221: dcmpl
    //   222: ifeq -> 328
    //   225: aload_1
    //   226: instanceof net/minecraft/world/entity/Mob
    //   229: ifeq -> 246
    //   232: aload_1
    //   233: checkcast net/minecraft/world/entity/Mob
    //   236: astore #17
    //   238: aload #17
    //   240: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   243: goto -> 247
    //   246: aconst_null
    //   247: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   250: ldc 'skill'
    //   252: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   255: dconst_0
    //   256: dcmpl
    //   257: ifeq -> 293
    //   260: aload_1
    //   261: instanceof net/minecraft/world/entity/Mob
    //   264: ifeq -> 281
    //   267: aload_1
    //   268: checkcast net/minecraft/world/entity/Mob
    //   271: astore #18
    //   273: aload #18
    //   275: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   278: goto -> 282
    //   281: aconst_null
    //   282: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   285: ldc 'attack'
    //   287: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   290: ifne -> 328
    //   293: aload_1
    //   294: instanceof net/minecraft/world/entity/Mob
    //   297: ifeq -> 314
    //   300: aload_1
    //   301: checkcast net/minecraft/world/entity/Mob
    //   304: astore #19
    //   306: aload #19
    //   308: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   311: goto -> 315
    //   314: aconst_null
    //   315: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   318: ldc 'Damage'
    //   320: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   323: dconst_0
    //   324: dcmpl
    //   325: ifne -> 338
    //   328: aload_1
    //   329: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   332: ldc 'PRESS_Z'
    //   334: iconst_1
    //   335: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   338: aload_1
    //   339: instanceof net/minecraft/world/entity/LivingEntity
    //   342: ifeq -> 397
    //   345: aload_1
    //   346: checkcast net/minecraft/world/entity/LivingEntity
    //   349: astore #16
    //   351: aload #16
    //   353: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   356: invokevirtual m_5776_ : ()Z
    //   359: ifne -> 397
    //   362: aload #16
    //   364: new net/minecraft/world/effect/MobEffectInstance
    //   367: dup
    //   368: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   371: invokevirtual get : ()Ljava/lang/Object;
    //   374: checkcast net/minecraft/world/effect/MobEffect
    //   377: aload_1
    //   378: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   381: ldc 'COOLDOWN_TICKS'
    //   383: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   386: d2i
    //   387: iconst_0
    //   388: iconst_0
    //   389: iconst_0
    //   390: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   393: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   396: pop
    //   397: aload_1
    //   398: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   401: ldc 'cnt1'
    //   403: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   406: dconst_0
    //   407: dcmpl
    //   408: ifle -> 1258
    //   411: aload_1
    //   412: instanceof net/minecraft/world/entity/LivingEntity
    //   415: ifeq -> 433
    //   418: aload_1
    //   419: checkcast net/minecraft/world/entity/LivingEntity
    //   422: astore #16
    //   424: aload #16
    //   426: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   429: iconst_1
    //   430: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   433: aload_1
    //   434: instanceof net/minecraft/world/entity/LivingEntity
    //   437: ifeq -> 486
    //   440: aload_1
    //   441: checkcast net/minecraft/world/entity/LivingEntity
    //   444: astore #16
    //   446: aload #16
    //   448: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   451: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   454: invokevirtual get : ()Ljava/lang/Object;
    //   457: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   460: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   463: ifeq -> 486
    //   466: aload #16
    //   468: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   471: invokevirtual get : ()Ljava/lang/Object;
    //   474: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   477: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   480: ldc2_w -7.0
    //   483: invokevirtual m_22100_ : (D)V
    //   486: aload_0
    //   487: aload_1
    //   488: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   491: aload_1
    //   492: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   495: ldc 'cnt1'
    //   497: ldc2_w -1.0
    //   500: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   503: aload_1
    //   504: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   507: ldc 'cnt3'
    //   509: aload_1
    //   510: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   513: ldc 'cnt3'
    //   515: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   518: dconst_1
    //   519: dadd
    //   520: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   523: aload_1
    //   524: invokevirtual m_146908_ : ()F
    //   527: ldc 90.0
    //   529: fadd
    //   530: f2d
    //   531: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   534: ldc2_w -45.0
    //   537: ldc2_w 45.0
    //   540: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   543: dadd
    //   544: invokestatic toRadians : (D)D
    //   547: dstore #14
    //   549: aload_1
    //   550: invokevirtual m_146909_ : ()F
    //   553: f2d
    //   554: invokestatic toRadians : (D)D
    //   557: dstore #12
    //   559: aload_1
    //   560: invokevirtual m_20185_ : ()D
    //   563: dload #14
    //   565: invokestatic cos : (D)D
    //   568: dload #12
    //   570: invokestatic cos : (D)D
    //   573: dmul
    //   574: fconst_1
    //   575: aload_1
    //   576: invokevirtual m_20205_ : ()F
    //   579: fadd
    //   580: f2d
    //   581: dmul
    //   582: dadd
    //   583: dstore #4
    //   585: aload_1
    //   586: invokevirtual m_20186_ : ()D
    //   589: aload_1
    //   590: invokevirtual m_20206_ : ()F
    //   593: f2d
    //   594: ldc2_w 0.75
    //   597: dmul
    //   598: dadd
    //   599: dload #12
    //   601: invokestatic sin : (D)D
    //   604: ldc2_w -1.0
    //   607: dmul
    //   608: fconst_1
    //   609: aload_1
    //   610: invokevirtual m_20205_ : ()F
    //   613: fadd
    //   614: f2d
    //   615: dmul
    //   616: dadd
    //   617: dstore #6
    //   619: aload_1
    //   620: invokevirtual m_20189_ : ()D
    //   623: dload #14
    //   625: invokestatic sin : (D)D
    //   628: dload #12
    //   630: invokestatic cos : (D)D
    //   633: dmul
    //   634: fconst_1
    //   635: aload_1
    //   636: invokevirtual m_20205_ : ()F
    //   639: fadd
    //   640: f2d
    //   641: dmul
    //   642: dadd
    //   643: dstore #8
    //   645: aload_0
    //   646: instanceof net/minecraft/server/level/ServerLevel
    //   649: ifeq -> 1081
    //   652: aload_0
    //   653: checkcast net/minecraft/server/level/ServerLevel
    //   656: astore #16
    //   658: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.FIST : Lnet/minecraftforge/registries/RegistryObject;
    //   661: invokevirtual get : ()Ljava/lang/Object;
    //   664: checkcast net/minecraft/world/entity/EntityType
    //   667: aload #16
    //   669: aconst_null
    //   670: aconst_null
    //   671: dload #4
    //   673: dload #6
    //   675: dload #8
    //   677: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   680: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   683: iconst_0
    //   684: iconst_0
    //   685: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   688: astore #17
    //   690: aload #17
    //   692: ifnull -> 1081
    //   695: aload #17
    //   697: aload_0
    //   698: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   703: invokeinterface m_188501_ : ()F
    //   708: ldc_w 360.0
    //   711: fmul
    //   712: invokevirtual m_146922_ : (F)V
    //   715: aload_1
    //   716: aload #17
    //   718: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   721: aload #17
    //   723: astore #18
    //   725: aload #18
    //   727: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   730: invokevirtual m_5776_ : ()Z
    //   733: ifne -> 828
    //   736: aload #18
    //   738: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   741: ifnull -> 828
    //   744: aload #18
    //   746: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   749: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   752: new net/minecraft/commands/CommandSourceStack
    //   755: dup
    //   756: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   759: aload #18
    //   761: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   764: aload #18
    //   766: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   769: aload #18
    //   771: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   774: instanceof net/minecraft/server/level/ServerLevel
    //   777: ifeq -> 791
    //   780: aload #18
    //   782: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   785: checkcast net/minecraft/server/level/ServerLevel
    //   788: goto -> 792
    //   791: aconst_null
    //   792: iconst_4
    //   793: aload #18
    //   795: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   798: invokeinterface getString : ()Ljava/lang/String;
    //   803: aload #18
    //   805: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   808: aload #18
    //   810: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   813: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   816: aload #18
    //   818: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   821: ldc_w 'data merge entity @s {NoAI:1b}'
    //   824: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   827: pop
    //   828: aload #17
    //   830: astore #18
    //   832: aload #18
    //   834: aload_1
    //   835: invokevirtual m_146908_ : ()F
    //   838: invokevirtual m_146922_ : (F)V
    //   841: aload #18
    //   843: aload_1
    //   844: invokevirtual m_146909_ : ()F
    //   847: invokevirtual m_146926_ : (F)V
    //   850: aload #18
    //   852: aload #18
    //   854: invokevirtual m_146908_ : ()F
    //   857: invokevirtual m_5618_ : (F)V
    //   860: aload #18
    //   862: aload #18
    //   864: invokevirtual m_146908_ : ()F
    //   867: invokevirtual m_5616_ : (F)V
    //   870: aload #18
    //   872: aload #18
    //   874: invokevirtual m_146908_ : ()F
    //   877: putfield f_19859_ : F
    //   880: aload #18
    //   882: aload #18
    //   884: invokevirtual m_146909_ : ()F
    //   887: putfield f_19860_ : F
    //   890: aload #18
    //   892: instanceof net/minecraft/world/entity/LivingEntity
    //   895: ifeq -> 925
    //   898: aload #18
    //   900: checkcast net/minecraft/world/entity/LivingEntity
    //   903: astore #19
    //   905: aload #19
    //   907: aload #19
    //   909: invokevirtual m_146908_ : ()F
    //   912: putfield f_20884_ : F
    //   915: aload #19
    //   917: aload #19
    //   919: invokevirtual m_146908_ : ()F
    //   922: putfield f_20886_ : F
    //   925: aload #17
    //   927: instanceof net/minecraft/world/entity/LivingEntity
    //   930: ifeq -> 967
    //   933: aload #17
    //   935: checkcast net/minecraft/world/entity/LivingEntity
    //   938: astore #18
    //   940: aload #18
    //   942: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   945: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   948: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   951: ifeq -> 967
    //   954: aload #18
    //   956: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   959: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   962: dload #10
    //   964: invokevirtual m_22100_ : (D)V
    //   967: aload #17
    //   969: instanceof net/minecraft/world/entity/LivingEntity
    //   972: ifeq -> 990
    //   975: aload #17
    //   977: checkcast net/minecraft/world/entity/LivingEntity
    //   980: astore #18
    //   982: aload #18
    //   984: dload #10
    //   986: d2f
    //   987: invokevirtual m_21153_ : (F)V
    //   990: aload #17
    //   992: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   995: ldc_w 'move'
    //   998: ldc2_w 2.0
    //   1001: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1004: aload #17
    //   1006: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1009: ldc_w 'speed'
    //   1012: ldc2_w 0.6
    //   1015: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1018: aload #17
    //   1020: instanceof net/minecraft/world/entity/LivingEntity
    //   1023: ifeq -> 1073
    //   1026: aload #17
    //   1028: checkcast net/minecraft/world/entity/LivingEntity
    //   1031: astore #18
    //   1033: aload #18
    //   1035: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1038: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1041: invokevirtual get : ()Ljava/lang/Object;
    //   1044: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1047: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1050: ifeq -> 1073
    //   1053: aload #18
    //   1055: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1058: invokevirtual get : ()Ljava/lang/Object;
    //   1061: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1064: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1067: ldc2_w 0.25
    //   1070: invokevirtual m_22100_ : (D)V
    //   1073: aload #16
    //   1075: aload #17
    //   1077: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1080: pop
    //   1081: aload_1
    //   1082: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1085: ldc 'cnt3'
    //   1087: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1090: ldc2_w 6.0
    //   1093: dcmpl
    //   1094: ifle -> 1258
    //   1097: aload_1
    //   1098: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1101: ldc 'PRESS_Z'
    //   1103: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1106: ifeq -> 1248
    //   1109: aload_1
    //   1110: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1113: ldc 'cnt3'
    //   1115: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1118: ldc2_w 15.0
    //   1121: dcmpg
    //   1122: ifge -> 1248
    //   1125: aload_1
    //   1126: instanceof net/minecraft/world/entity/player/Player
    //   1129: ifeq -> 1258
    //   1132: aload_1
    //   1133: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1136: aconst_null
    //   1137: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1140: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1143: dup
    //   1144: invokespecial <init> : ()V
    //   1147: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1150: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1153: getfield PlayerCursePowerChange : D
    //   1156: ldc2_w 5.0
    //   1159: dsub
    //   1160: dstore #16
    //   1162: aload_1
    //   1163: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1166: aconst_null
    //   1167: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1170: dload #16
    //   1172: aload_1
    //   1173: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1178: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1181: aload_1
    //   1182: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1185: aconst_null
    //   1186: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1189: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1192: dup
    //   1193: invokespecial <init> : ()V
    //   1196: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1199: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1202: getfield PlayerCursePower : D
    //   1205: aload_1
    //   1206: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1209: aconst_null
    //   1210: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1213: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1216: dup
    //   1217: invokespecial <init> : ()V
    //   1220: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1223: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1226: getfield PlayerCursePowerChange : D
    //   1229: dadd
    //   1230: dconst_0
    //   1231: dcmpg
    //   1232: ifgt -> 1258
    //   1235: aload_1
    //   1236: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1239: ldc 'skill'
    //   1241: dconst_0
    //   1242: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1245: goto -> 1258
    //   1248: aload_1
    //   1249: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1252: ldc 'skill'
    //   1254: dconst_0
    //   1255: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1258: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #27	-> 0
    //   #28	-> 4
    //   #29	-> 5
    //   #30	-> 7
    //   #31	-> 9
    //   #32	-> 12
    //   #33	-> 15
    //   #34	-> 18
    //   #35	-> 21
    //   #36	-> 24
    //   #37	-> 27
    //   #38	-> 47
    //   #39	-> 71
    //   #40	-> 92
    //   #41	-> 139
    //   #42	-> 165
    //   #43	-> 169
    //   #44	-> 179
    //   #45	-> 190
    //   #46	-> 225
    //   #47	-> 260
    //   #48	-> 293
    //   #49	-> 328
    //   #53	-> 338
    //   #54	-> 362
    //   #55	-> 397
    //   #56	-> 411
    //   #57	-> 424
    //   #58	-> 433
    //   #59	-> 466
    //   #60	-> 486
    //   #61	-> 491
    //   #62	-> 503
    //   #63	-> 523
    //   #64	-> 549
    //   #65	-> 559
    //   #66	-> 585
    //   #67	-> 619
    //   #68	-> 645
    //   #69	-> 658
    //   #70	-> 690
    //   #71	-> 695
    //   #72	-> 715
    //   #74	-> 721
    //   #75	-> 725
    //   #76	-> 744
    //   #77	-> 795
    //   #76	-> 824
    //   #81	-> 828
    //   #82	-> 832
    //   #83	-> 841
    //   #84	-> 850
    //   #85	-> 860
    //   #86	-> 870
    //   #87	-> 880
    //   #88	-> 890
    //   #89	-> 905
    //   #90	-> 915
    //   #93	-> 925
    //   #94	-> 954
    //   #95	-> 967
    //   #96	-> 982
    //   #97	-> 990
    //   #98	-> 1004
    //   #99	-> 1018
    //   #100	-> 1053
    //   #101	-> 1073
    //   #104	-> 1081
    //   #105	-> 1097
    //   #106	-> 1125
    //   #108	-> 1132
    //   #109	-> 1162
    //   #114	-> 1181
    //   #115	-> 1210
    //   #116	-> 1235
    //   #120	-> 1248
    //   #124	-> 1258
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   60	32	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   107	25	16	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   152	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   203	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   238	8	17	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   273	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   306	8	19	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   351	46	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   424	9	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   446	40	16	_livingEntity20	Lnet/minecraft/world/entity/LivingEntity;
    //   725	103	18	_ent	Lnet/minecraft/world/entity/Entity;
    //   905	20	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   832	93	18	_ent	Lnet/minecraft/world/entity/Entity;
    //   940	27	18	_livingEntity42	Lnet/minecraft/world/entity/LivingEntity;
    //   982	8	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1033	40	18	_livingEntity50	Lnet/minecraft/world/entity/LivingEntity;
    //   690	391	17	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   658	423	16	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1162	19	16	_setval	D
    //   0	1259	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1259	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1252	2	logic_a	Z
    //   9	1250	3	target	Z
    //   12	1247	4	x_pos	D
    //   15	1244	6	y_pos	D
    //   18	1241	8	z_pos	D
    //   21	1238	10	HP	D
    //   24	1235	12	pitch	D
    //   27	1232	14	yaw	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\FistGunProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */