package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueHanakoHand2Procedure {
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
    //   30: aload #7
    //   32: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   35: ldc 'cnt1'
    //   37: aload #7
    //   39: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   42: ldc 'cnt1'
    //   44: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   47: dconst_1
    //   48: dadd
    //   49: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   52: aload #7
    //   54: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   57: ldc 'cnt1'
    //   59: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   62: ldc2_w 5.0
    //   65: dcmpg
    //   66: ifge -> 833
    //   69: aload #7
    //   71: instanceof net/minecraft/world/entity/LivingEntity
    //   74: ifeq -> 115
    //   77: aload #7
    //   79: checkcast net/minecraft/world/entity/LivingEntity
    //   82: astore #23
    //   84: aload #23
    //   86: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   89: invokevirtual m_5776_ : ()Z
    //   92: ifne -> 115
    //   95: aload #23
    //   97: new net/minecraft/world/effect/MobEffectInstance
    //   100: dup
    //   101: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   104: iconst_5
    //   105: iconst_4
    //   106: iconst_0
    //   107: iconst_0
    //   108: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   111: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   114: pop
    //   115: aload #7
    //   117: instanceof net/minecraft/world/entity/LivingEntity
    //   120: ifeq -> 177
    //   123: aload #7
    //   125: checkcast net/minecraft/world/entity/LivingEntity
    //   128: astore #23
    //   130: aload #23
    //   132: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   135: invokevirtual m_5776_ : ()Z
    //   138: ifne -> 177
    //   141: aload #23
    //   143: new net/minecraft/world/effect/MobEffectInstance
    //   146: dup
    //   147: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   150: invokevirtual get : ()Ljava/lang/Object;
    //   153: checkcast net/minecraft/world/effect/MobEffect
    //   156: aload #7
    //   158: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   161: ldc 'COOLDOWN_TICKS'
    //   163: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   166: d2i
    //   167: iconst_0
    //   168: iconst_0
    //   169: iconst_0
    //   170: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   173: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   176: pop
    //   177: aload #7
    //   179: instanceof net/minecraft/world/entity/Mob
    //   182: ifeq -> 200
    //   185: aload #7
    //   187: checkcast net/minecraft/world/entity/Mob
    //   190: astore #23
    //   192: aload #23
    //   194: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   197: goto -> 201
    //   200: aconst_null
    //   201: instanceof net/minecraft/world/entity/LivingEntity
    //   204: ifeq -> 384
    //   207: aload #7
    //   209: instanceof net/minecraft/world/entity/LivingEntity
    //   212: ifeq -> 255
    //   215: aload #7
    //   217: checkcast net/minecraft/world/entity/LivingEntity
    //   220: astore #24
    //   222: aload #24
    //   224: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   227: invokevirtual m_5776_ : ()Z
    //   230: ifne -> 255
    //   233: aload #24
    //   235: new net/minecraft/world/effect/MobEffectInstance
    //   238: dup
    //   239: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   242: bipush #10
    //   244: bipush #9
    //   246: iconst_0
    //   247: iconst_0
    //   248: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   251: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   254: pop
    //   255: aload #7
    //   257: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   260: new net/minecraft/world/phys/Vec3
    //   263: dup
    //   264: aload #7
    //   266: instanceof net/minecraft/world/entity/Mob
    //   269: ifeq -> 287
    //   272: aload #7
    //   274: checkcast net/minecraft/world/entity/Mob
    //   277: astore #24
    //   279: aload #24
    //   281: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   284: goto -> 288
    //   287: aconst_null
    //   288: invokevirtual m_20185_ : ()D
    //   291: aload #7
    //   293: instanceof net/minecraft/world/entity/Mob
    //   296: ifeq -> 314
    //   299: aload #7
    //   301: checkcast net/minecraft/world/entity/Mob
    //   304: astore #25
    //   306: aload #25
    //   308: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   311: goto -> 315
    //   314: aconst_null
    //   315: invokevirtual m_20186_ : ()D
    //   318: aload #7
    //   320: instanceof net/minecraft/world/entity/Mob
    //   323: ifeq -> 341
    //   326: aload #7
    //   328: checkcast net/minecraft/world/entity/Mob
    //   331: astore #24
    //   333: aload #24
    //   335: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   338: goto -> 342
    //   341: aconst_null
    //   342: invokevirtual m_20206_ : ()F
    //   345: f2d
    //   346: ldc2_w 0.5
    //   349: dmul
    //   350: dadd
    //   351: aload #7
    //   353: instanceof net/minecraft/world/entity/Mob
    //   356: ifeq -> 374
    //   359: aload #7
    //   361: checkcast net/minecraft/world/entity/Mob
    //   364: astore #24
    //   366: aload #24
    //   368: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   371: goto -> 375
    //   374: aconst_null
    //   375: invokevirtual m_20189_ : ()D
    //   378: invokespecial <init> : (DDD)V
    //   381: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   384: aload #7
    //   386: instanceof net/minecraft/world/entity/Mob
    //   389: ifeq -> 407
    //   392: aload #7
    //   394: checkcast net/minecraft/world/entity/Mob
    //   397: astore #23
    //   399: aload #23
    //   401: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   404: goto -> 408
    //   407: aconst_null
    //   408: instanceof net/minecraft/world/entity/LivingEntity
    //   411: ifeq -> 595
    //   414: aload #7
    //   416: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   419: ldc 'PRESS_Z'
    //   421: iconst_0
    //   422: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   425: aload_0
    //   426: aload #7
    //   428: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   431: ldc2_w 6.0
    //   434: dcmpl
    //   435: ifle -> 595
    //   438: aload #7
    //   440: instanceof net/minecraft/world/entity/Mob
    //   443: ifeq -> 461
    //   446: aload #7
    //   448: checkcast net/minecraft/world/entity/Mob
    //   451: astore #24
    //   453: aload #24
    //   455: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   458: goto -> 462
    //   461: aconst_null
    //   462: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   465: ldc 'skill'
    //   467: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   470: dconst_0
    //   471: dcmpl
    //   472: ifeq -> 584
    //   475: aload #7
    //   477: instanceof net/minecraft/world/entity/Mob
    //   480: ifeq -> 498
    //   483: aload #7
    //   485: checkcast net/minecraft/world/entity/Mob
    //   488: astore #25
    //   490: aload #25
    //   492: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   495: goto -> 499
    //   498: aconst_null
    //   499: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   502: ldc 'skill'
    //   504: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   507: dconst_0
    //   508: dcmpl
    //   509: ifeq -> 547
    //   512: aload #7
    //   514: instanceof net/minecraft/world/entity/Mob
    //   517: ifeq -> 535
    //   520: aload #7
    //   522: checkcast net/minecraft/world/entity/Mob
    //   525: astore #26
    //   527: aload #26
    //   529: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   532: goto -> 536
    //   535: aconst_null
    //   536: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   539: ldc 'attack'
    //   541: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   544: ifne -> 584
    //   547: aload #7
    //   549: instanceof net/minecraft/world/entity/Mob
    //   552: ifeq -> 570
    //   555: aload #7
    //   557: checkcast net/minecraft/world/entity/Mob
    //   560: astore #27
    //   562: aload #27
    //   564: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   567: goto -> 571
    //   570: aconst_null
    //   571: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   574: ldc 'Damage'
    //   576: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   579: dconst_0
    //   580: dcmpl
    //   581: ifne -> 595
    //   584: aload #7
    //   586: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   589: ldc 'PRESS_Z'
    //   591: iconst_1
    //   592: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   595: aload #7
    //   597: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   600: ldc 'PRESS_Z'
    //   602: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   605: ifeq -> 797
    //   608: aload #7
    //   610: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   613: ldc 'cnt1'
    //   615: aload #7
    //   617: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   620: ldc 'cnt1'
    //   622: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   625: ldc2_w 3.0
    //   628: invokestatic min : (DD)D
    //   631: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   634: aload #7
    //   636: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   639: ldc 'cnt6'
    //   641: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   644: ldc2_w 5.0
    //   647: dcmpg
    //   648: ifge -> 797
    //   651: aload #7
    //   653: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   656: ldc 'cnt6'
    //   658: aload #7
    //   660: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   663: ldc 'cnt6'
    //   665: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   668: ldc2_w 0.1
    //   671: dadd
    //   672: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   675: aload #7
    //   677: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   680: ldc 'cnt6'
    //   682: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   685: ldc2_w 5.0
    //   688: dcmpl
    //   689: iflt -> 739
    //   692: aload_0
    //   693: instanceof net/minecraft/world/level/Level
    //   696: ifeq -> 739
    //   699: aload_0
    //   700: checkcast net/minecraft/world/level/Level
    //   703: astore #23
    //   705: aload #23
    //   707: invokevirtual m_5776_ : ()Z
    //   710: ifne -> 739
    //   713: aload #23
    //   715: aconst_null
    //   716: dload_1
    //   717: dload_3
    //   718: aload #7
    //   720: invokevirtual m_20206_ : ()F
    //   723: f2d
    //   724: ldc2_w 0.5
    //   727: dmul
    //   728: dadd
    //   729: dload #5
    //   731: fconst_0
    //   732: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   735: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   738: pop
    //   739: aload #7
    //   741: instanceof net/minecraft/world/entity/player/Player
    //   744: ifeq -> 797
    //   747: aload #7
    //   749: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   752: aconst_null
    //   753: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   756: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   759: dup
    //   760: invokespecial <init> : ()V
    //   763: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   766: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   769: getfield PlayerCursePowerChange : D
    //   772: dconst_1
    //   773: dsub
    //   774: dstore #23
    //   776: aload #7
    //   778: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   781: aconst_null
    //   782: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   785: dload #23
    //   787: aload #7
    //   789: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   794: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   797: aload #7
    //   799: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   802: ldc 'cnt6'
    //   804: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   807: ldc2_w 5.0
    //   810: dcmpl
    //   811: iflt -> 826
    //   814: aload_0
    //   815: aload #7
    //   817: ldc2_w 10.0
    //   820: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   823: goto -> 833
    //   826: aload_0
    //   827: aload #7
    //   829: dconst_0
    //   830: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   833: aload #7
    //   835: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   838: ldc 'cnt1'
    //   840: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   843: ldc2_w 5.0
    //   846: dcmpl
    //   847: iflt -> 1873
    //   850: aload #7
    //   852: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   855: ldc 'cnt1'
    //   857: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   860: ldc2_w 5.0
    //   863: dcmpl
    //   864: ifne -> 928
    //   867: aload #7
    //   869: instanceof net/minecraft/world/entity/LivingEntity
    //   872: ifeq -> 922
    //   875: aload #7
    //   877: checkcast net/minecraft/world/entity/LivingEntity
    //   880: astore #23
    //   882: aload #23
    //   884: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   887: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   890: invokevirtual get : ()Ljava/lang/Object;
    //   893: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   896: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   899: ifeq -> 922
    //   902: aload #23
    //   904: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   907: invokevirtual get : ()Ljava/lang/Object;
    //   910: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   913: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   916: ldc2_w 4.0
    //   919: invokevirtual m_22100_ : (D)V
    //   922: aload_0
    //   923: aload #7
    //   925: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   928: aload #7
    //   930: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   933: ldc 'cnt1'
    //   935: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   938: ldc2_w 5.0
    //   941: dcmpl
    //   942: ifeq -> 962
    //   945: aload #7
    //   947: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   950: ldc 'cnt1'
    //   952: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   955: ldc2_w 15.0
    //   958: dcmpl
    //   959: ifne -> 1845
    //   962: aload #7
    //   964: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   967: ldc 'cnt1'
    //   969: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   972: ldc2_w 15.0
    //   975: dcmpl
    //   976: ifne -> 1009
    //   979: aload #7
    //   981: invokevirtual m_146908_ : ()F
    //   984: ldc_w 45.0
    //   987: fadd
    //   988: f2d
    //   989: invokestatic toRadians : (D)D
    //   992: dstore #21
    //   994: ldc_w 6.0
    //   997: aload #7
    //   999: invokevirtual m_20205_ : ()F
    //   1002: fadd
    //   1003: f2d
    //   1004: dstore #9
    //   1006: goto -> 1036
    //   1009: aload #7
    //   1011: invokevirtual m_146908_ : ()F
    //   1014: ldc_w 90.0
    //   1017: fadd
    //   1018: f2d
    //   1019: invokestatic toRadians : (D)D
    //   1022: dstore #21
    //   1024: ldc_w 3.0
    //   1027: aload #7
    //   1029: invokevirtual m_20205_ : ()F
    //   1032: fadd
    //   1033: f2d
    //   1034: dstore #9
    //   1036: bipush #40
    //   1038: aload #7
    //   1040: instanceof net/minecraft/world/entity/LivingEntity
    //   1043: ifeq -> 1078
    //   1046: aload #7
    //   1048: checkcast net/minecraft/world/entity/LivingEntity
    //   1051: astore #23
    //   1053: aload #23
    //   1055: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1058: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1061: ifeq -> 1078
    //   1064: aload #23
    //   1066: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1069: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1072: invokevirtual m_19564_ : ()I
    //   1075: goto -> 1079
    //   1078: iconst_0
    //   1079: iconst_4
    //   1080: imul
    //   1081: iadd
    //   1082: i2d
    //   1083: dstore #11
    //   1085: iconst_0
    //   1086: istore #23
    //   1088: iload #23
    //   1090: bipush #8
    //   1092: if_icmpge -> 1845
    //   1095: aload #7
    //   1097: invokevirtual m_20185_ : ()D
    //   1100: dload #21
    //   1102: invokestatic sin : (D)D
    //   1105: dload #9
    //   1107: dmul
    //   1108: dadd
    //   1109: dstore #13
    //   1111: aload #7
    //   1113: invokevirtual m_20186_ : ()D
    //   1116: dstore #15
    //   1118: aload #7
    //   1120: invokevirtual m_20189_ : ()D
    //   1123: dload #21
    //   1125: invokestatic cos : (D)D
    //   1128: dload #9
    //   1130: dmul
    //   1131: dadd
    //   1132: dstore #17
    //   1134: iconst_0
    //   1135: istore #24
    //   1137: iload #24
    //   1139: sipush #255
    //   1142: if_icmpge -> 1293
    //   1145: dload #15
    //   1147: dconst_0
    //   1148: dcmpg
    //   1149: ifge -> 1155
    //   1152: goto -> 1293
    //   1155: aload_0
    //   1156: dload #13
    //   1158: dload #15
    //   1160: dload #17
    //   1162: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1165: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1170: invokevirtual m_60815_ : ()Z
    //   1173: ifne -> 1219
    //   1176: aload_0
    //   1177: dload #13
    //   1179: dload #15
    //   1181: dload #17
    //   1183: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1186: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1191: new net/minecraft/resources/ResourceLocation
    //   1194: dup
    //   1195: ldc_w 'jujutsucraft:barrier'
    //   1198: invokespecial <init> : (Ljava/lang/String;)V
    //   1201: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1204: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1207: ifne -> 1219
    //   1210: dload #15
    //   1212: dconst_1
    //   1213: dsub
    //   1214: dstore #15
    //   1216: goto -> 1287
    //   1219: aload_0
    //   1220: dload #13
    //   1222: dload #15
    //   1224: dconst_1
    //   1225: dadd
    //   1226: dload #17
    //   1228: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1231: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1236: invokevirtual m_60815_ : ()Z
    //   1239: ifne -> 1281
    //   1242: aload_0
    //   1243: dload #13
    //   1245: dload #15
    //   1247: dconst_1
    //   1248: dadd
    //   1249: dload #17
    //   1251: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1254: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1259: new net/minecraft/resources/ResourceLocation
    //   1262: dup
    //   1263: ldc_w 'jujutsucraft:barrier'
    //   1266: invokespecial <init> : (Ljava/lang/String;)V
    //   1269: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1272: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1275: ifne -> 1281
    //   1278: goto -> 1293
    //   1281: dload #15
    //   1283: dconst_1
    //   1284: dadd
    //   1285: dstore #15
    //   1287: iinc #24, 1
    //   1290: goto -> 1137
    //   1293: aload_0
    //   1294: instanceof net/minecraft/server/level/ServerLevel
    //   1297: ifeq -> 1828
    //   1300: aload_0
    //   1301: checkcast net/minecraft/server/level/ServerLevel
    //   1304: astore #24
    //   1306: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.HANAKO_HAND : Lnet/minecraftforge/registries/RegistryObject;
    //   1309: invokevirtual get : ()Ljava/lang/Object;
    //   1312: checkcast net/minecraft/world/entity/EntityType
    //   1315: aload #24
    //   1317: aconst_null
    //   1318: aconst_null
    //   1319: dload #13
    //   1321: dload #15
    //   1323: dload #17
    //   1325: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1328: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1331: iconst_0
    //   1332: iconst_0
    //   1333: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1336: astore #25
    //   1338: aload #25
    //   1340: ifnull -> 1828
    //   1343: aload #25
    //   1345: aload_0
    //   1346: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1351: invokeinterface m_188501_ : ()F
    //   1356: ldc_w 360.0
    //   1359: fmul
    //   1360: invokevirtual m_146922_ : (F)V
    //   1363: aload #7
    //   1365: aload #25
    //   1367: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1370: aload #25
    //   1372: astore #26
    //   1374: aload #26
    //   1376: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1379: invokevirtual m_5776_ : ()Z
    //   1382: ifne -> 1477
    //   1385: aload #26
    //   1387: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1390: ifnull -> 1477
    //   1393: aload #26
    //   1395: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1398: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1401: new net/minecraft/commands/CommandSourceStack
    //   1404: dup
    //   1405: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1408: aload #26
    //   1410: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1413: aload #26
    //   1415: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1418: aload #26
    //   1420: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1423: instanceof net/minecraft/server/level/ServerLevel
    //   1426: ifeq -> 1440
    //   1429: aload #26
    //   1431: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1434: checkcast net/minecraft/server/level/ServerLevel
    //   1437: goto -> 1441
    //   1440: aconst_null
    //   1441: iconst_4
    //   1442: aload #26
    //   1444: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1447: invokeinterface getString : ()Ljava/lang/String;
    //   1452: aload #26
    //   1454: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1457: aload #26
    //   1459: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1462: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1465: aload #26
    //   1467: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1470: ldc_w 'data merge entity @s {NoAI:1b}'
    //   1473: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1476: pop
    //   1477: aload #25
    //   1479: astore #26
    //   1481: aload #26
    //   1483: dload #21
    //   1485: invokestatic toDegrees : (D)D
    //   1488: ldc2_w 90.0
    //   1491: dadd
    //   1492: d2f
    //   1493: invokevirtual m_146922_ : (F)V
    //   1496: aload #26
    //   1498: fconst_0
    //   1499: invokevirtual m_146926_ : (F)V
    //   1502: aload #26
    //   1504: aload #26
    //   1506: invokevirtual m_146908_ : ()F
    //   1509: invokevirtual m_5618_ : (F)V
    //   1512: aload #26
    //   1514: aload #26
    //   1516: invokevirtual m_146908_ : ()F
    //   1519: invokevirtual m_5616_ : (F)V
    //   1522: aload #26
    //   1524: aload #26
    //   1526: invokevirtual m_146908_ : ()F
    //   1529: putfield f_19859_ : F
    //   1532: aload #26
    //   1534: aload #26
    //   1536: invokevirtual m_146909_ : ()F
    //   1539: putfield f_19860_ : F
    //   1542: aload #26
    //   1544: instanceof net/minecraft/world/entity/LivingEntity
    //   1547: ifeq -> 1577
    //   1550: aload #26
    //   1552: checkcast net/minecraft/world/entity/LivingEntity
    //   1555: astore #27
    //   1557: aload #27
    //   1559: aload #27
    //   1561: invokevirtual m_146908_ : ()F
    //   1564: putfield f_20884_ : F
    //   1567: aload #27
    //   1569: aload #27
    //   1571: invokevirtual m_146908_ : ()F
    //   1574: putfield f_20886_ : F
    //   1577: aload #25
    //   1579: instanceof net/minecraft/world/entity/LivingEntity
    //   1582: ifeq -> 1619
    //   1585: aload #25
    //   1587: checkcast net/minecraft/world/entity/LivingEntity
    //   1590: astore #26
    //   1592: aload #26
    //   1594: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1597: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1600: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1603: ifeq -> 1619
    //   1606: aload #26
    //   1608: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1611: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1614: dload #11
    //   1616: invokevirtual m_22100_ : (D)V
    //   1619: aload #25
    //   1621: instanceof net/minecraft/world/entity/LivingEntity
    //   1624: ifeq -> 1642
    //   1627: aload #25
    //   1629: checkcast net/minecraft/world/entity/LivingEntity
    //   1632: astore #26
    //   1634: aload #26
    //   1636: dload #11
    //   1638: d2f
    //   1639: invokevirtual m_21153_ : (F)V
    //   1642: aload #25
    //   1644: instanceof net/minecraft/world/entity/LivingEntity
    //   1647: ifeq -> 1741
    //   1650: aload #25
    //   1652: checkcast net/minecraft/world/entity/LivingEntity
    //   1655: astore #26
    //   1657: aload #26
    //   1659: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1662: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1665: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1668: ifeq -> 1741
    //   1671: aload #26
    //   1673: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1676: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1679: aload #25
    //   1681: instanceof net/minecraft/world/entity/LivingEntity
    //   1684: ifeq -> 1722
    //   1687: aload #25
    //   1689: checkcast net/minecraft/world/entity/LivingEntity
    //   1692: astore #27
    //   1694: aload #27
    //   1696: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1699: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1702: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1705: ifeq -> 1722
    //   1708: aload #27
    //   1710: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1713: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1716: invokevirtual m_22115_ : ()D
    //   1719: goto -> 1723
    //   1722: dconst_0
    //   1723: aload #7
    //   1725: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1728: ldc 'cnt1'
    //   1730: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1733: ldc2_w 0.02
    //   1736: dmul
    //   1737: dadd
    //   1738: invokevirtual m_22100_ : (D)V
    //   1741: aload #25
    //   1743: instanceof net/minecraft/world/entity/LivingEntity
    //   1746: ifeq -> 1796
    //   1749: aload #25
    //   1751: checkcast net/minecraft/world/entity/LivingEntity
    //   1754: astore #26
    //   1756: aload #26
    //   1758: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1761: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1764: invokevirtual get : ()Ljava/lang/Object;
    //   1767: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1770: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1773: ifeq -> 1796
    //   1776: aload #26
    //   1778: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1781: invokevirtual get : ()Ljava/lang/Object;
    //   1784: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1787: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1790: ldc2_w 2.0
    //   1793: invokevirtual m_22100_ : (D)V
    //   1796: aload #25
    //   1798: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1801: ldc 'cnt6'
    //   1803: ldc2_w 6.0
    //   1806: aload #7
    //   1808: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1811: ldc 'cnt6'
    //   1813: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1816: dadd
    //   1817: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1820: aload #24
    //   1822: aload #25
    //   1824: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1827: pop
    //   1828: dload #21
    //   1830: ldc2_w 45.0
    //   1833: invokestatic toRadians : (D)D
    //   1836: dadd
    //   1837: dstore #21
    //   1839: iinc #23, 1
    //   1842: goto -> 1088
    //   1845: aload #7
    //   1847: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1850: ldc 'cnt1'
    //   1852: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1855: ldc2_w 15.0
    //   1858: dcmpl
    //   1859: ifle -> 1873
    //   1862: aload #7
    //   1864: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1867: ldc 'skill'
    //   1869: dconst_0
    //   1870: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1873: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #29	-> 0
    //   #30	-> 5
    //   #31	-> 6
    //   #32	-> 9
    //   #33	-> 12
    //   #34	-> 15
    //   #35	-> 18
    //   #36	-> 21
    //   #37	-> 24
    //   #38	-> 27
    //   #39	-> 30
    //   #40	-> 52
    //   #41	-> 69
    //   #42	-> 95
    //   #43	-> 115
    //   #44	-> 141
    //   #45	-> 177
    //   #46	-> 207
    //   #47	-> 233
    //   #48	-> 255
    //   #49	-> 264
    //   #50	-> 291
    //   #51	-> 351
    //   #48	-> 381
    //   #53	-> 384
    //   #54	-> 414
    //   #55	-> 425
    //   #56	-> 438
    //   #57	-> 475
    //   #58	-> 512
    //   #59	-> 547
    //   #60	-> 584
    //   #64	-> 595
    //   #65	-> 608
    //   #66	-> 634
    //   #67	-> 651
    //   #68	-> 675
    //   #69	-> 692
    //   #70	-> 713
    //   #72	-> 739
    //   #74	-> 747
    //   #75	-> 776
    //   #83	-> 797
    //   #84	-> 814
    //   #86	-> 826
    //   #89	-> 833
    //   #90	-> 850
    //   #91	-> 867
    //   #92	-> 902
    //   #93	-> 922
    //   #95	-> 928
    //   #96	-> 962
    //   #97	-> 979
    //   #98	-> 994
    //   #100	-> 1009
    //   #101	-> 1024
    //   #103	-> 1036
    //   #104	-> 1085
    //   #105	-> 1095
    //   #106	-> 1111
    //   #107	-> 1118
    //   #108	-> 1134
    //   #109	-> 1145
    //   #110	-> 1152
    //   #111	-> 1155
    //   #112	-> 1210
    //   #114	-> 1219
    //   #115	-> 1251
    //   #116	-> 1278
    //   #118	-> 1281
    //   #108	-> 1287
    //   #122	-> 1293
    //   #123	-> 1306
    //   #124	-> 1338
    //   #125	-> 1343
    //   #126	-> 1363
    //   #128	-> 1370
    //   #129	-> 1374
    //   #130	-> 1393
    //   #131	-> 1444
    //   #130	-> 1473
    //   #135	-> 1477
    //   #136	-> 1481
    //   #137	-> 1496
    //   #138	-> 1502
    //   #139	-> 1512
    //   #140	-> 1522
    //   #141	-> 1532
    //   #142	-> 1542
    //   #143	-> 1557
    //   #144	-> 1567
    //   #147	-> 1577
    //   #148	-> 1606
    //   #149	-> 1619
    //   #150	-> 1634
    //   #151	-> 1642
    //   #152	-> 1671
    //   #153	-> 1679
    //   #154	-> 1725
    //   #152	-> 1738
    //   #155	-> 1741
    //   #156	-> 1776
    //   #157	-> 1796
    //   #158	-> 1820
    //   #161	-> 1828
    //   #104	-> 1839
    //   #164	-> 1845
    //   #165	-> 1862
    //   #168	-> 1873
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   84	31	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   130	47	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   192	8	23	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   222	33	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   279	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   306	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   333	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   366	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   399	8	23	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   453	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   490	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   527	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   562	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   705	34	23	_level	Lnet/minecraft/world/level/Level;
    //   776	21	23	_setval	D
    //   882	40	23	_livingEntity43	Lnet/minecraft/world/entity/LivingEntity;
    //   1053	25	23	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1137	156	24	index1	I
    //   1374	103	26	_ent	Lnet/minecraft/world/entity/Entity;
    //   1557	20	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1481	96	26	_ent	Lnet/minecraft/world/entity/Entity;
    //   1592	27	26	_livingEntity67	Lnet/minecraft/world/entity/LivingEntity;
    //   1634	8	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1694	28	27	_livingEntity71	Lnet/minecraft/world/entity/LivingEntity;
    //   1657	84	26	_livingEntity74	Lnet/minecraft/world/entity/LivingEntity;
    //   1756	40	26	_livingEntity76	Lnet/minecraft/world/entity/LivingEntity;
    //   1338	490	25	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1306	522	24	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1088	757	23	index0	I
    //   0	1874	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1874	1	x	D
    //   0	1874	3	y	D
    //   0	1874	5	z	D
    //   0	1874	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1865	8	SUCCESS	Z
    //   12	1862	9	NUM2	D
    //   15	1859	11	HP	D
    //   18	1856	13	x_pos	D
    //   21	1853	15	y_pos	D
    //   24	1850	17	z_pos	D
    //   27	1847	19	dis	D
    //   30	1844	21	NUM1	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueHanakoHand2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */