package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class DomainExpansionCreateBarrierProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: ldc ''
    //   8: astore #8
    //   10: aconst_null
    //   11: astore #9
    //   13: dconst_0
    //   14: dstore #10
    //   16: dconst_0
    //   17: dstore #12
    //   19: dconst_0
    //   20: dstore #14
    //   22: dconst_0
    //   23: dstore #16
    //   25: dconst_0
    //   26: dstore #18
    //   28: dconst_0
    //   29: dstore #20
    //   31: dconst_0
    //   32: dstore #22
    //   34: dconst_0
    //   35: dstore #24
    //   37: dconst_0
    //   38: dstore #26
    //   40: dconst_0
    //   41: dstore #28
    //   43: dconst_0
    //   44: dstore #30
    //   46: dconst_0
    //   47: dstore #32
    //   49: dconst_0
    //   50: dstore #34
    //   52: iconst_0
    //   53: istore #36
    //   55: iconst_0
    //   56: istore #37
    //   58: iconst_0
    //   59: istore #38
    //   61: aload #7
    //   63: instanceof net/minecraft/world/entity/Mob
    //   66: ifeq -> 84
    //   69: aload #7
    //   71: checkcast net/minecraft/world/entity/Mob
    //   74: astore #39
    //   76: aload #39
    //   78: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   81: goto -> 85
    //   84: aconst_null
    //   85: astore #9
    //   87: aload #7
    //   89: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   92: ldc 'cnt3'
    //   94: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   97: ldc2_w 20.0
    //   100: dcmpg
    //   101: ifge -> 547
    //   104: aload #7
    //   106: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   109: ldc 'select'
    //   111: dconst_0
    //   112: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   115: aload #7
    //   117: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   120: ldc 'cnt3'
    //   122: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   125: dconst_0
    //   126: dcmpl
    //   127: ifne -> 145
    //   130: aload #7
    //   132: aload #7
    //   134: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   137: ldc 'used_technique_cost'
    //   139: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   142: invokestatic execute : (Lnet/minecraft/world/entity/Entity;D)V
    //   145: aload #7
    //   147: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   150: ldc 'cnt3'
    //   152: aload #7
    //   154: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   157: ldc 'cnt3'
    //   159: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   162: aload #7
    //   164: instanceof net/minecraft/world/entity/LivingEntity
    //   167: ifeq -> 194
    //   170: aload #7
    //   172: checkcast net/minecraft/world/entity/LivingEntity
    //   175: astore #40
    //   177: aload #40
    //   179: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   182: invokevirtual get : ()Ljava/lang/Object;
    //   185: checkcast net/minecraft/world/effect/MobEffect
    //   188: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   191: ifne -> 250
    //   194: aload #7
    //   196: instanceof net/minecraft/world/entity/LivingEntity
    //   199: ifeq -> 246
    //   202: aload #7
    //   204: checkcast net/minecraft/world/entity/LivingEntity
    //   207: astore #39
    //   209: aload #39
    //   211: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   214: invokevirtual get : ()Ljava/lang/Object;
    //   217: checkcast net/minecraft/world/effect/MobEffect
    //   220: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   223: ifeq -> 246
    //   226: aload #39
    //   228: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   231: invokevirtual get : ()Ljava/lang/Object;
    //   234: checkcast net/minecraft/world/effect/MobEffect
    //   237: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   240: invokevirtual m_19564_ : ()I
    //   243: goto -> 247
    //   246: iconst_0
    //   247: ifle -> 254
    //   250: iconst_2
    //   251: goto -> 255
    //   254: iconst_1
    //   255: i2d
    //   256: dadd
    //   257: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   260: aload #7
    //   262: instanceof net/minecraft/world/entity/player/Player
    //   265: ifeq -> 497
    //   268: aload #7
    //   270: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   273: ldc 'PRESS_Z'
    //   275: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   278: ifeq -> 435
    //   281: ldc2_w 20.0
    //   284: aload #7
    //   286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   289: ldc 'cnt3'
    //   291: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   294: dsub
    //   295: ldc2_w 0.25
    //   298: dmul
    //   299: invokestatic round : (D)J
    //   302: l2d
    //   303: dstore #28
    //   305: ldc 'jujutsu.message.long_press'
    //   307: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   310: invokevirtual getString : ()Ljava/lang/String;
    //   313: astore #8
    //   315: iconst_0
    //   316: istore #39
    //   318: iload #39
    //   320: dload #28
    //   322: d2i
    //   323: if_icmpge -> 341
    //   326: aload #8
    //   328: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   333: astore #8
    //   335: iinc #39, 1
    //   338: goto -> 318
    //   341: aload #7
    //   343: instanceof net/minecraft/world/entity/player/Player
    //   346: ifeq -> 378
    //   349: aload #7
    //   351: checkcast net/minecraft/world/entity/player/Player
    //   354: astore #39
    //   356: aload #39
    //   358: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   361: invokevirtual m_5776_ : ()Z
    //   364: ifne -> 378
    //   367: aload #39
    //   369: aload #8
    //   371: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   374: iconst_1
    //   375: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   378: aload #7
    //   380: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   383: ldc 'cnt3'
    //   385: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   388: ldc2_w 20.0
    //   391: dcmpl
    //   392: iflt -> 4280
    //   395: aload #7
    //   397: instanceof net/minecraft/world/entity/player/Player
    //   400: ifeq -> 432
    //   403: aload #7
    //   405: checkcast net/minecraft/world/entity/player/Player
    //   408: astore #39
    //   410: aload #39
    //   412: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   415: invokevirtual m_5776_ : ()Z
    //   418: ifne -> 432
    //   421: aload #39
    //   423: ldc ''
    //   425: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   428: iconst_1
    //   429: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   432: goto -> 4280
    //   435: aload #7
    //   437: instanceof net/minecraft/world/entity/player/Player
    //   440: ifeq -> 472
    //   443: aload #7
    //   445: checkcast net/minecraft/world/entity/player/Player
    //   448: astore #39
    //   450: aload #39
    //   452: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   455: invokevirtual m_5776_ : ()Z
    //   458: ifne -> 472
    //   461: aload #39
    //   463: ldc ''
    //   465: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   468: iconst_1
    //   469: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   472: aload #7
    //   474: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   477: ldc 'select'
    //   479: dconst_0
    //   480: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   483: aload #7
    //   485: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   488: ldc 'skill'
    //   490: dconst_0
    //   491: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   494: goto -> 4280
    //   497: aload #7
    //   499: instanceof net/minecraft/world/entity/LivingEntity
    //   502: ifeq -> 544
    //   505: aload #7
    //   507: checkcast net/minecraft/world/entity/LivingEntity
    //   510: astore #39
    //   512: aload #39
    //   514: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   517: invokevirtual m_5776_ : ()Z
    //   520: ifne -> 544
    //   523: aload #39
    //   525: new net/minecraft/world/effect/MobEffectInstance
    //   528: dup
    //   529: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   532: iconst_5
    //   533: bipush #9
    //   535: iconst_0
    //   536: iconst_0
    //   537: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   540: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   543: pop
    //   544: goto -> 4280
    //   547: aload_0
    //   548: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   551: getfield DomainExpansionRadius : D
    //   554: dstore #18
    //   556: aload #7
    //   558: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   561: ldc 'cnt1'
    //   563: aload #7
    //   565: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   568: ldc 'cnt1'
    //   570: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   573: dconst_1
    //   574: dadd
    //   575: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   578: aload #7
    //   580: new net/minecraft/world/phys/Vec3
    //   583: dup
    //   584: dconst_0
    //   585: aload #7
    //   587: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   590: invokevirtual m_7098_ : ()D
    //   593: dconst_0
    //   594: invokestatic min : (DD)D
    //   597: dconst_0
    //   598: invokespecial <init> : (DDD)V
    //   601: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   604: aload #7
    //   606: instanceof net/minecraft/world/entity/LivingEntity
    //   609: ifeq -> 651
    //   612: aload #7
    //   614: checkcast net/minecraft/world/entity/LivingEntity
    //   617: astore #39
    //   619: aload #39
    //   621: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   624: invokevirtual m_5776_ : ()Z
    //   627: ifne -> 651
    //   630: aload #39
    //   632: new net/minecraft/world/effect/MobEffectInstance
    //   635: dup
    //   636: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   639: iconst_5
    //   640: bipush #9
    //   642: iconst_0
    //   643: iconst_0
    //   644: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   647: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   650: pop
    //   651: aload #7
    //   653: instanceof net/minecraft/world/entity/LivingEntity
    //   656: ifeq -> 704
    //   659: aload #7
    //   661: checkcast net/minecraft/world/entity/LivingEntity
    //   664: astore #39
    //   666: aload #39
    //   668: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   671: invokevirtual m_5776_ : ()Z
    //   674: ifne -> 704
    //   677: aload #39
    //   679: new net/minecraft/world/effect/MobEffectInstance
    //   682: dup
    //   683: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ATTACKING : Lnet/minecraftforge/registries/RegistryObject;
    //   686: invokevirtual get : ()Ljava/lang/Object;
    //   689: checkcast net/minecraft/world/effect/MobEffect
    //   692: iconst_5
    //   693: bipush #9
    //   695: iconst_0
    //   696: iconst_0
    //   697: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   700: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   703: pop
    //   704: aload #7
    //   706: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   709: ldc 'cnt7'
    //   711: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   714: dconst_0
    //   715: dcmpl
    //   716: ifne -> 3409
    //   719: aload #7
    //   721: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   724: ldc 'cnt7'
    //   726: dconst_1
    //   727: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   730: aload #7
    //   732: aload #7
    //   734: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   737: ldc 'used_technique_cost'
    //   739: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   742: ldc2_w -1.0
    //   745: dmul
    //   746: invokestatic execute : (Lnet/minecraft/world/entity/Entity;D)V
    //   749: aload #7
    //   751: instanceof net/minecraft/world/entity/player/Player
    //   754: ifeq -> 874
    //   757: invokestatic random : ()D
    //   760: ldc2_w 0.01
    //   763: dcmpg
    //   764: ifge -> 874
    //   767: aload #7
    //   769: instanceof net/minecraft/server/level/ServerPlayer
    //   772: ifeq -> 874
    //   775: aload #7
    //   777: checkcast net/minecraft/server/level/ServerPlayer
    //   780: astore #39
    //   782: aload #39
    //   784: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   787: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   790: new net/minecraft/resources/ResourceLocation
    //   793: dup
    //   794: ldc 'jujutsucraft:mastery_open_barrier_type_domain'
    //   796: invokespecial <init> : (Ljava/lang/String;)V
    //   799: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   802: astore #40
    //   804: aload #39
    //   806: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   809: aload #40
    //   811: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   814: astore #41
    //   816: aload #41
    //   818: invokevirtual m_8193_ : ()Z
    //   821: ifne -> 874
    //   824: aload #41
    //   826: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   829: invokeinterface iterator : ()Ljava/util/Iterator;
    //   834: astore #42
    //   836: aload #42
    //   838: invokeinterface hasNext : ()Z
    //   843: ifeq -> 874
    //   846: aload #42
    //   848: invokeinterface next : ()Ljava/lang/Object;
    //   853: checkcast java/lang/String
    //   856: astore #43
    //   858: aload #39
    //   860: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   863: aload #40
    //   865: aload #43
    //   867: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   870: pop
    //   871: goto -> 836
    //   874: aload #9
    //   876: instanceof net/minecraft/world/entity/LivingEntity
    //   879: ifeq -> 913
    //   882: aload #9
    //   884: invokevirtual m_20185_ : ()D
    //   887: aload #9
    //   889: invokevirtual m_20186_ : ()D
    //   892: aload #9
    //   894: invokevirtual m_20206_ : ()F
    //   897: f2d
    //   898: ldc2_w 0.5
    //   901: dmul
    //   902: dadd
    //   903: aload #9
    //   905: invokevirtual m_20189_ : ()D
    //   908: aload #7
    //   910: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   913: aload #7
    //   915: instanceof net/minecraft/world/entity/LivingEntity
    //   918: ifeq -> 945
    //   921: aload #7
    //   923: checkcast net/minecraft/world/entity/LivingEntity
    //   926: astore #39
    //   928: aload #39
    //   930: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   933: invokevirtual get : ()Ljava/lang/Object;
    //   936: checkcast net/minecraft/world/effect/MobEffect
    //   939: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   942: ifne -> 1299
    //   945: aload #7
    //   947: invokevirtual m_146908_ : ()F
    //   950: f2d
    //   951: dstore #22
    //   953: aload #7
    //   955: invokevirtual m_146909_ : ()F
    //   958: f2d
    //   959: dstore #30
    //   961: aload #7
    //   963: astore #40
    //   965: aload #40
    //   967: aload #7
    //   969: invokevirtual m_146908_ : ()F
    //   972: invokevirtual m_146922_ : (F)V
    //   975: aload #40
    //   977: fconst_0
    //   978: invokevirtual m_146926_ : (F)V
    //   981: aload #40
    //   983: aload #40
    //   985: invokevirtual m_146908_ : ()F
    //   988: invokevirtual m_5618_ : (F)V
    //   991: aload #40
    //   993: aload #40
    //   995: invokevirtual m_146908_ : ()F
    //   998: invokevirtual m_5616_ : (F)V
    //   1001: aload #40
    //   1003: aload #40
    //   1005: invokevirtual m_146908_ : ()F
    //   1008: putfield f_19859_ : F
    //   1011: aload #40
    //   1013: aload #40
    //   1015: invokevirtual m_146909_ : ()F
    //   1018: putfield f_19860_ : F
    //   1021: aload #40
    //   1023: instanceof net/minecraft/world/entity/LivingEntity
    //   1026: ifeq -> 1056
    //   1029: aload #40
    //   1031: checkcast net/minecraft/world/entity/LivingEntity
    //   1034: astore #41
    //   1036: aload #41
    //   1038: aload #41
    //   1040: invokevirtual m_146908_ : ()F
    //   1043: putfield f_20884_ : F
    //   1046: aload #41
    //   1048: aload #41
    //   1050: invokevirtual m_146908_ : ()F
    //   1053: putfield f_20886_ : F
    //   1056: aload #7
    //   1058: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1061: ldc_w 'x_pos_doma'
    //   1064: aload #7
    //   1066: invokevirtual m_20185_ : ()D
    //   1069: aload #7
    //   1071: invokevirtual m_146908_ : ()F
    //   1074: ldc_w 90.0
    //   1077: fadd
    //   1078: f2d
    //   1079: invokestatic toRadians : (D)D
    //   1082: invokestatic cos : (D)D
    //   1085: dconst_0
    //   1086: invokestatic toRadians : (D)D
    //   1089: invokestatic cos : (D)D
    //   1092: dmul
    //   1093: dload #18
    //   1095: dmul
    //   1096: ldc2_w 0.5
    //   1099: dmul
    //   1100: dadd
    //   1101: invokestatic round : (D)J
    //   1104: l2d
    //   1105: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1108: aload #7
    //   1110: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1113: ldc_w 'y_pos_doma'
    //   1116: aload #9
    //   1118: instanceof net/minecraft/world/entity/LivingEntity
    //   1121: ifeq -> 1140
    //   1124: aload #7
    //   1126: invokevirtual m_20186_ : ()D
    //   1129: aload #9
    //   1131: invokevirtual m_20186_ : ()D
    //   1134: invokestatic min : (DD)D
    //   1137: goto -> 1145
    //   1140: aload #7
    //   1142: invokevirtual m_20186_ : ()D
    //   1145: invokestatic round : (D)J
    //   1148: l2d
    //   1149: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1152: aload #7
    //   1154: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1157: ldc_w 'z_pos_doma'
    //   1160: aload #7
    //   1162: invokevirtual m_20189_ : ()D
    //   1165: aload #7
    //   1167: invokevirtual m_146908_ : ()F
    //   1170: ldc_w 90.0
    //   1173: fadd
    //   1174: f2d
    //   1175: invokestatic toRadians : (D)D
    //   1178: invokestatic sin : (D)D
    //   1181: dconst_0
    //   1182: invokestatic toRadians : (D)D
    //   1185: invokestatic cos : (D)D
    //   1188: dmul
    //   1189: dload #18
    //   1191: dmul
    //   1192: ldc2_w 0.5
    //   1195: dmul
    //   1196: dadd
    //   1197: invokestatic round : (D)J
    //   1200: l2d
    //   1201: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1204: aload #7
    //   1206: astore #40
    //   1208: aload #40
    //   1210: dload #22
    //   1212: d2f
    //   1213: invokevirtual m_146922_ : (F)V
    //   1216: aload #40
    //   1218: dload #30
    //   1220: d2f
    //   1221: invokevirtual m_146926_ : (F)V
    //   1224: aload #40
    //   1226: aload #40
    //   1228: invokevirtual m_146908_ : ()F
    //   1231: invokevirtual m_5618_ : (F)V
    //   1234: aload #40
    //   1236: aload #40
    //   1238: invokevirtual m_146908_ : ()F
    //   1241: invokevirtual m_5616_ : (F)V
    //   1244: aload #40
    //   1246: aload #40
    //   1248: invokevirtual m_146908_ : ()F
    //   1251: putfield f_19859_ : F
    //   1254: aload #40
    //   1256: aload #40
    //   1258: invokevirtual m_146909_ : ()F
    //   1261: putfield f_19860_ : F
    //   1264: aload #40
    //   1266: instanceof net/minecraft/world/entity/LivingEntity
    //   1269: ifeq -> 1299
    //   1272: aload #40
    //   1274: checkcast net/minecraft/world/entity/LivingEntity
    //   1277: astore #41
    //   1279: aload #41
    //   1281: aload #41
    //   1283: invokevirtual m_146908_ : ()F
    //   1286: putfield f_20884_ : F
    //   1289: aload #41
    //   1291: aload #41
    //   1293: invokevirtual m_146908_ : ()F
    //   1296: putfield f_20886_ : F
    //   1299: aload #7
    //   1301: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1304: ldc 'select'
    //   1306: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1309: dconst_1
    //   1310: dcmpl
    //   1311: ifeq -> 1331
    //   1314: aload #7
    //   1316: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1319: ldc 'select'
    //   1321: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1324: ldc2_w 18.0
    //   1327: dcmpl
    //   1328: ifne -> 1497
    //   1331: aload #7
    //   1333: instanceof net/minecraft/world/entity/player/Player
    //   1336: ifeq -> 1442
    //   1339: aload #7
    //   1341: instanceof net/minecraft/server/level/ServerPlayer
    //   1344: ifeq -> 1399
    //   1347: aload #7
    //   1349: checkcast net/minecraft/server/level/ServerPlayer
    //   1352: astore #39
    //   1354: aload #39
    //   1356: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1359: instanceof net/minecraft/server/level/ServerLevel
    //   1362: ifeq -> 1399
    //   1365: aload #39
    //   1367: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1370: aload #39
    //   1372: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1375: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1378: new net/minecraft/resources/ResourceLocation
    //   1381: dup
    //   1382: ldc 'jujutsucraft:mastery_open_barrier_type_domain'
    //   1384: invokespecial <init> : (Ljava/lang/String;)V
    //   1387: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1390: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1393: invokevirtual m_8193_ : ()Z
    //   1396: ifne -> 1431
    //   1399: aload #7
    //   1401: instanceof net/minecraft/world/entity/LivingEntity
    //   1404: ifeq -> 1497
    //   1407: aload #7
    //   1409: checkcast net/minecraft/world/entity/LivingEntity
    //   1412: astore #40
    //   1414: aload #40
    //   1416: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1419: invokevirtual get : ()Ljava/lang/Object;
    //   1422: checkcast net/minecraft/world/effect/MobEffect
    //   1425: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1428: ifeq -> 1497
    //   1431: aload #7
    //   1433: invokevirtual m_6144_ : ()Z
    //   1436: ifne -> 1497
    //   1439: goto -> 1482
    //   1442: aload #7
    //   1444: instanceof net/mcreator/jujutsucraft/entity/KenjakuEntity
    //   1447: ifne -> 1482
    //   1450: aload #7
    //   1452: instanceof net/minecraft/world/entity/LivingEntity
    //   1455: ifeq -> 1497
    //   1458: aload #7
    //   1460: checkcast net/minecraft/world/entity/LivingEntity
    //   1463: astore #41
    //   1465: aload #41
    //   1467: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1470: invokevirtual get : ()Ljava/lang/Object;
    //   1473: checkcast net/minecraft/world/effect/MobEffect
    //   1476: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1479: ifeq -> 1497
    //   1482: aload #7
    //   1484: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1487: ldc_w 'cnt2'
    //   1490: dconst_1
    //   1491: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1494: goto -> 1542
    //   1497: aload #7
    //   1499: instanceof net/mcreator/jujutsucraft/entity/FushiguroMegumiEntity
    //   1502: ifne -> 1513
    //   1505: aload #7
    //   1507: instanceof net/mcreator/jujutsucraft/entity/FushiguroMegumiShibuyaEntity
    //   1510: ifeq -> 1530
    //   1513: aload #7
    //   1515: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1518: ldc_w 'cnt2'
    //   1521: ldc2_w -1.0
    //   1524: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1527: goto -> 1542
    //   1530: aload #7
    //   1532: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1535: ldc_w 'cnt2'
    //   1538: dconst_0
    //   1539: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1542: iconst_0
    //   1543: istore #37
    //   1545: iconst_0
    //   1546: istore #38
    //   1548: aload #7
    //   1550: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1553: ldc_w 'Failed'
    //   1556: iconst_0
    //   1557: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1560: aload #7
    //   1562: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1565: ldc_w 'Cover'
    //   1568: iconst_0
    //   1569: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1572: iconst_0
    //   1573: istore #39
    //   1575: iload #39
    //   1577: iconst_2
    //   1578: if_icmpge -> 2945
    //   1581: aload #7
    //   1583: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1586: ldc_w 'x_pos_doma2'
    //   1589: aload #7
    //   1591: invokevirtual m_20185_ : ()D
    //   1594: invokestatic round : (D)J
    //   1597: l2d
    //   1598: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1601: aload #7
    //   1603: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1606: ldc_w 'y_pos_doma2'
    //   1609: aload #7
    //   1611: invokevirtual m_20186_ : ()D
    //   1614: invokestatic round : (D)J
    //   1617: l2d
    //   1618: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1621: aload #7
    //   1623: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1626: ldc_w 'z_pos_doma2'
    //   1629: aload #7
    //   1631: invokevirtual m_20189_ : ()D
    //   1634: invokestatic round : (D)J
    //   1637: l2d
    //   1638: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1641: new net/minecraft/world/phys/Vec3
    //   1644: dup
    //   1645: aload #7
    //   1647: invokevirtual m_20185_ : ()D
    //   1650: aload #7
    //   1652: invokevirtual m_20186_ : ()D
    //   1655: aload #7
    //   1657: invokevirtual m_20189_ : ()D
    //   1660: invokespecial <init> : (DDD)V
    //   1663: astore #40
    //   1665: aload_0
    //   1666: ldc net/minecraft/world/entity/Entity
    //   1668: new net/minecraft/world/phys/AABB
    //   1671: dup
    //   1672: aload #40
    //   1674: aload #40
    //   1676: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1679: dload #18
    //   1681: ldc2_w 2.0
    //   1684: dmul
    //   1685: ldc2_w 2.0
    //   1688: dmul
    //   1689: ldc2_w 2.0
    //   1692: ddiv
    //   1693: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1696: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1701: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1706: astore #41
    //   1708: aload #41
    //   1710: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1715: astore #42
    //   1717: aload #42
    //   1719: invokeinterface hasNext : ()Z
    //   1724: ifeq -> 2816
    //   1727: aload #42
    //   1729: invokeinterface next : ()Ljava/lang/Object;
    //   1734: checkcast net/minecraft/world/entity/Entity
    //   1737: astore #43
    //   1739: aload #7
    //   1741: invokevirtual m_20185_ : ()D
    //   1744: aload #43
    //   1746: invokevirtual m_20185_ : ()D
    //   1749: dsub
    //   1750: dstore #10
    //   1752: aload #7
    //   1754: invokevirtual m_20186_ : ()D
    //   1757: aload #43
    //   1759: invokevirtual m_20186_ : ()D
    //   1762: dsub
    //   1763: dstore #34
    //   1765: aload #7
    //   1767: invokevirtual m_20189_ : ()D
    //   1770: aload #43
    //   1772: invokevirtual m_20189_ : ()D
    //   1775: dsub
    //   1776: dstore #14
    //   1778: dload #10
    //   1780: dload #10
    //   1782: dmul
    //   1783: dload #34
    //   1785: dload #34
    //   1787: dmul
    //   1788: dadd
    //   1789: dload #14
    //   1791: dload #14
    //   1793: dmul
    //   1794: dadd
    //   1795: dstore #24
    //   1797: dload #24
    //   1799: dload #18
    //   1801: dload #18
    //   1803: dmul
    //   1804: dcmpg
    //   1805: ifge -> 1993
    //   1808: aload #7
    //   1810: aload #43
    //   1812: if_acmpeq -> 1870
    //   1815: aload #43
    //   1817: instanceof net/minecraft/world/entity/LivingEntity
    //   1820: ifeq -> 1870
    //   1823: aload #43
    //   1825: checkcast net/minecraft/world/entity/LivingEntity
    //   1828: astore #44
    //   1830: aload #44
    //   1832: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1835: invokevirtual m_5776_ : ()Z
    //   1838: ifne -> 1870
    //   1841: aload #44
    //   1843: new net/minecraft/world/effect/MobEffectInstance
    //   1846: dup
    //   1847: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1850: dload #18
    //   1852: ldc2_w 2.0
    //   1855: dmul
    //   1856: dconst_1
    //   1857: dadd
    //   1858: d2i
    //   1859: bipush #9
    //   1861: iconst_0
    //   1862: iconst_0
    //   1863: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1866: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1869: pop
    //   1870: aload #43
    //   1872: instanceof net/minecraft/world/entity/LivingEntity
    //   1875: ifeq -> 1902
    //   1878: aload #43
    //   1880: checkcast net/minecraft/world/entity/LivingEntity
    //   1883: astore #44
    //   1885: aload #44
    //   1887: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   1890: invokevirtual get : ()Ljava/lang/Object;
    //   1893: checkcast net/minecraft/world/effect/MobEffect
    //   1896: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1899: ifne -> 1993
    //   1902: aload #43
    //   1904: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1907: ldc 'select'
    //   1909: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1912: dconst_0
    //   1913: dcmpl
    //   1914: ifne -> 1993
    //   1917: aload #43
    //   1919: instanceof net/minecraft/world/entity/LivingEntity
    //   1922: ifeq -> 1993
    //   1925: aload #43
    //   1927: checkcast net/minecraft/world/entity/LivingEntity
    //   1930: astore #45
    //   1932: aload #45
    //   1934: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1937: invokevirtual m_5776_ : ()Z
    //   1940: ifne -> 1993
    //   1943: aload #45
    //   1945: new net/minecraft/world/effect/MobEffectInstance
    //   1948: dup
    //   1949: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   1952: invokevirtual get : ()Ljava/lang/Object;
    //   1955: checkcast net/minecraft/world/effect/MobEffect
    //   1958: dload #18
    //   1960: ldc2_w 2.0
    //   1963: dmul
    //   1964: ldc2_w 20.0
    //   1967: dadd
    //   1968: d2i
    //   1969: aload #7
    //   1971: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1974: ldc 'select'
    //   1976: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1979: ldc2_w 10.0
    //   1982: dadd
    //   1983: d2i
    //   1984: iconst_0
    //   1985: iconst_0
    //   1986: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1989: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1992: pop
    //   1993: aload #7
    //   1995: instanceof net/minecraft/world/entity/LivingEntity
    //   1998: ifeq -> 2025
    //   2001: aload #7
    //   2003: checkcast net/minecraft/world/entity/LivingEntity
    //   2006: astore #44
    //   2008: aload #44
    //   2010: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.BRAIN_DAMAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   2013: invokevirtual get : ()Ljava/lang/Object;
    //   2016: checkcast net/minecraft/world/effect/MobEffect
    //   2019: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2022: ifne -> 2813
    //   2025: aload #43
    //   2027: instanceof net/minecraft/world/entity/LivingEntity
    //   2030: ifeq -> 2057
    //   2033: aload #43
    //   2035: checkcast net/minecraft/world/entity/LivingEntity
    //   2038: astore #45
    //   2040: aload #45
    //   2042: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   2045: invokevirtual get : ()Ljava/lang/Object;
    //   2048: checkcast net/minecraft/world/effect/MobEffect
    //   2051: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2054: ifne -> 2072
    //   2057: aload #43
    //   2059: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2062: ldc 'select'
    //   2064: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2067: dconst_0
    //   2068: dcmpl
    //   2069: ifeq -> 2813
    //   2072: aload #7
    //   2074: invokevirtual m_20185_ : ()D
    //   2077: aload #43
    //   2079: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2082: ldc_w 'x_pos_doma'
    //   2085: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2088: dsub
    //   2089: dstore #10
    //   2091: aload #7
    //   2093: invokevirtual m_20186_ : ()D
    //   2096: aload #43
    //   2098: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2101: ldc_w 'y_pos_doma'
    //   2104: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2107: dsub
    //   2108: dstore #34
    //   2110: aload #7
    //   2112: invokevirtual m_20189_ : ()D
    //   2115: aload #43
    //   2117: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2120: ldc_w 'z_pos_doma'
    //   2123: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2126: dsub
    //   2127: dstore #14
    //   2129: dload #10
    //   2131: dload #10
    //   2133: dmul
    //   2134: dload #34
    //   2136: dload #34
    //   2138: dmul
    //   2139: dadd
    //   2140: dload #14
    //   2142: dload #14
    //   2144: dmul
    //   2145: dadd
    //   2146: dstore #24
    //   2148: dload #24
    //   2150: dload #18
    //   2152: dconst_1
    //   2153: dsub
    //   2154: dload #18
    //   2156: dconst_1
    //   2157: dsub
    //   2158: dmul
    //   2159: dcmpg
    //   2160: ifge -> 2618
    //   2163: aload #7
    //   2165: aload #43
    //   2167: if_acmpeq -> 2438
    //   2170: aload #43
    //   2172: instanceof net/minecraft/world/entity/LivingEntity
    //   2175: ifeq -> 2261
    //   2178: aload #43
    //   2180: checkcast net/minecraft/world/entity/LivingEntity
    //   2183: astore #46
    //   2185: aload #46
    //   2187: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   2190: invokevirtual get : ()Ljava/lang/Object;
    //   2193: checkcast net/minecraft/world/effect/MobEffect
    //   2196: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2199: ifeq -> 2261
    //   2202: aload #43
    //   2204: instanceof net/minecraft/world/entity/LivingEntity
    //   2207: ifeq -> 2254
    //   2210: aload #43
    //   2212: checkcast net/minecraft/world/entity/LivingEntity
    //   2215: astore #47
    //   2217: aload #47
    //   2219: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   2222: invokevirtual get : ()Ljava/lang/Object;
    //   2225: checkcast net/minecraft/world/effect/MobEffect
    //   2228: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2231: ifeq -> 2254
    //   2234: aload #47
    //   2236: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   2239: invokevirtual get : ()Ljava/lang/Object;
    //   2242: checkcast net/minecraft/world/effect/MobEffect
    //   2245: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2248: invokevirtual m_19564_ : ()I
    //   2251: goto -> 2255
    //   2254: iconst_0
    //   2255: ifle -> 2369
    //   2258: goto -> 2292
    //   2261: aload #43
    //   2263: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2266: ldc 'select'
    //   2268: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2271: dconst_0
    //   2272: dcmpl
    //   2273: ifeq -> 2369
    //   2276: aload #43
    //   2278: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2281: ldc_w 'cnt2'
    //   2284: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2287: dconst_0
    //   2288: dcmpl
    //   2289: ifle -> 2369
    //   2292: iload #38
    //   2294: ifne -> 2369
    //   2297: aload #43
    //   2299: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2302: ldc_w 'x_pos_doma'
    //   2305: aload #7
    //   2307: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2310: ldc_w 'x_pos_doma'
    //   2313: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2316: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2319: aload #43
    //   2321: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2324: ldc_w 'y_pos_doma'
    //   2327: aload #7
    //   2329: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2332: ldc_w 'y_pos_doma'
    //   2335: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2338: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2341: aload #43
    //   2343: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2346: ldc_w 'z_pos_doma'
    //   2349: aload #7
    //   2351: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2354: ldc_w 'z_pos_doma'
    //   2357: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2360: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2363: iconst_1
    //   2364: istore #38
    //   2366: goto -> 2438
    //   2369: aload #7
    //   2371: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2374: ldc_w 'x_pos_doma'
    //   2377: aload #43
    //   2379: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2382: ldc_w 'x_pos_doma'
    //   2385: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2388: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2391: aload #7
    //   2393: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2396: ldc_w 'y_pos_doma'
    //   2399: aload #43
    //   2401: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2404: ldc_w 'y_pos_doma'
    //   2407: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2410: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2413: aload #7
    //   2415: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2418: ldc_w 'z_pos_doma'
    //   2421: aload #43
    //   2423: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2426: ldc_w 'z_pos_doma'
    //   2429: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2432: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2435: iconst_1
    //   2436: istore #38
    //   2438: aload #7
    //   2440: aload #43
    //   2442: if_acmpeq -> 2813
    //   2445: aload #7
    //   2447: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2450: ldc_w 'Failed'
    //   2453: iconst_1
    //   2454: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2457: aload #43
    //   2459: instanceof net/minecraft/world/entity/LivingEntity
    //   2462: ifeq -> 2557
    //   2465: aload #43
    //   2467: checkcast net/minecraft/world/entity/LivingEntity
    //   2470: astore #46
    //   2472: aload #46
    //   2474: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   2477: invokevirtual get : ()Ljava/lang/Object;
    //   2480: checkcast net/minecraft/world/effect/MobEffect
    //   2483: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2486: ifeq -> 2557
    //   2489: aload #43
    //   2491: instanceof net/minecraft/world/entity/LivingEntity
    //   2494: ifeq -> 2541
    //   2497: aload #43
    //   2499: checkcast net/minecraft/world/entity/LivingEntity
    //   2502: astore #47
    //   2504: aload #47
    //   2506: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   2509: invokevirtual get : ()Ljava/lang/Object;
    //   2512: checkcast net/minecraft/world/effect/MobEffect
    //   2515: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2518: ifeq -> 2541
    //   2521: aload #47
    //   2523: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   2526: invokevirtual get : ()Ljava/lang/Object;
    //   2529: checkcast net/minecraft/world/effect/MobEffect
    //   2532: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2535: invokevirtual m_19564_ : ()I
    //   2538: goto -> 2542
    //   2541: iconst_0
    //   2542: ifne -> 2557
    //   2545: aload #7
    //   2547: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2550: ldc_w 'cnt5'
    //   2553: dconst_1
    //   2554: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2557: aload #43
    //   2559: instanceof net/minecraft/world/entity/LivingEntity
    //   2562: ifeq -> 2615
    //   2565: aload #43
    //   2567: checkcast net/minecraft/world/entity/LivingEntity
    //   2570: astore #46
    //   2572: aload #46
    //   2574: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   2577: invokevirtual get : ()Ljava/lang/Object;
    //   2580: checkcast net/minecraft/world/effect/MobEffect
    //   2583: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2586: ifeq -> 2615
    //   2589: aload #43
    //   2591: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2594: ldc_w 'Cover'
    //   2597: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2600: ifne -> 2615
    //   2603: aload #43
    //   2605: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2608: ldc_w 'Failed'
    //   2611: iconst_1
    //   2612: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2615: goto -> 2813
    //   2618: dload #24
    //   2620: dload #18
    //   2622: ldc2_w 2.0
    //   2625: dmul
    //   2626: dload #18
    //   2628: dmul
    //   2629: ldc2_w 2.0
    //   2632: dmul
    //   2633: dcmpg
    //   2634: ifge -> 2813
    //   2637: iload #37
    //   2639: ifne -> 2813
    //   2642: aload #7
    //   2644: aload #43
    //   2646: if_acmpeq -> 2813
    //   2649: aload #43
    //   2651: instanceof net/minecraft/world/entity/LivingEntity
    //   2654: ifeq -> 2740
    //   2657: aload #43
    //   2659: checkcast net/minecraft/world/entity/LivingEntity
    //   2662: astore #46
    //   2664: aload #46
    //   2666: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   2669: invokevirtual get : ()Ljava/lang/Object;
    //   2672: checkcast net/minecraft/world/effect/MobEffect
    //   2675: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2678: ifeq -> 2740
    //   2681: aload #43
    //   2683: instanceof net/minecraft/world/entity/LivingEntity
    //   2686: ifeq -> 2733
    //   2689: aload #43
    //   2691: checkcast net/minecraft/world/entity/LivingEntity
    //   2694: astore #47
    //   2696: aload #47
    //   2698: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   2701: invokevirtual get : ()Ljava/lang/Object;
    //   2704: checkcast net/minecraft/world/effect/MobEffect
    //   2707: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2710: ifeq -> 2733
    //   2713: aload #47
    //   2715: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   2718: invokevirtual get : ()Ljava/lang/Object;
    //   2721: checkcast net/minecraft/world/effect/MobEffect
    //   2724: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2727: invokevirtual m_19564_ : ()I
    //   2730: goto -> 2734
    //   2733: iconst_0
    //   2734: ifne -> 2813
    //   2737: goto -> 2771
    //   2740: aload #43
    //   2742: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2745: ldc 'select'
    //   2747: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2750: dconst_0
    //   2751: dcmpl
    //   2752: ifeq -> 2813
    //   2755: aload #43
    //   2757: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2760: ldc_w 'cnt2'
    //   2763: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2766: dconst_0
    //   2767: dcmpg
    //   2768: ifgt -> 2813
    //   2771: iconst_1
    //   2772: istore #37
    //   2774: aload #43
    //   2776: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2779: ldc_w 'x_pos_doma'
    //   2782: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2785: dstore #16
    //   2787: aload #43
    //   2789: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2792: ldc_w 'y_pos_doma'
    //   2795: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2798: dstore #32
    //   2800: aload #43
    //   2802: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2805: ldc_w 'z_pos_doma'
    //   2808: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2811: dstore #20
    //   2813: goto -> 1717
    //   2816: iload #37
    //   2818: ifeq -> 2945
    //   2821: aload #7
    //   2823: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2826: ldc_w 'Failed'
    //   2829: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2832: ifne -> 2945
    //   2835: iload #38
    //   2837: ifeq -> 2843
    //   2840: goto -> 2945
    //   2843: aload #7
    //   2845: astore #40
    //   2847: aload #40
    //   2849: dload #16
    //   2851: dload #32
    //   2853: dload #20
    //   2855: invokevirtual m_6021_ : (DDD)V
    //   2858: aload #40
    //   2860: instanceof net/minecraft/server/level/ServerPlayer
    //   2863: ifeq -> 2897
    //   2866: aload #40
    //   2868: checkcast net/minecraft/server/level/ServerPlayer
    //   2871: astore #41
    //   2873: aload #41
    //   2875: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2878: dload #16
    //   2880: dload #32
    //   2882: dload #20
    //   2884: aload #40
    //   2886: invokevirtual m_146908_ : ()F
    //   2889: aload #40
    //   2891: invokevirtual m_146909_ : ()F
    //   2894: invokevirtual m_9774_ : (DDDFF)V
    //   2897: aload #7
    //   2899: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2902: ldc_w 'x_pos_doma'
    //   2905: dload #16
    //   2907: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2910: aload #7
    //   2912: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2915: ldc_w 'y_pos_doma'
    //   2918: dload #32
    //   2920: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2923: aload #7
    //   2925: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2928: ldc_w 'z_pos_doma'
    //   2931: dload #20
    //   2933: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2936: iconst_1
    //   2937: istore #38
    //   2939: iinc #39, 1
    //   2942: goto -> 1575
    //   2945: new net/minecraft/world/phys/Vec3
    //   2948: dup
    //   2949: aload #7
    //   2951: invokevirtual m_20185_ : ()D
    //   2954: aload #7
    //   2956: invokevirtual m_20186_ : ()D
    //   2959: aload #7
    //   2961: invokevirtual m_20189_ : ()D
    //   2964: invokespecial <init> : (DDD)V
    //   2967: astore #39
    //   2969: aload_0
    //   2970: ldc net/minecraft/world/entity/Entity
    //   2972: new net/minecraft/world/phys/AABB
    //   2975: dup
    //   2976: aload #39
    //   2978: aload #39
    //   2980: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   2983: ldc2_w 10.0
    //   2986: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   2989: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   2994: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   2999: astore #40
    //   3001: aload #40
    //   3003: invokeinterface iterator : ()Ljava/util/Iterator;
    //   3008: astore #41
    //   3010: aload #41
    //   3012: invokeinterface hasNext : ()Z
    //   3017: ifeq -> 3409
    //   3020: aload #41
    //   3022: invokeinterface next : ()Ljava/lang/Object;
    //   3027: checkcast net/minecraft/world/entity/Entity
    //   3030: astore #42
    //   3032: aload #7
    //   3034: aload #42
    //   3036: if_acmpeq -> 3406
    //   3039: aload #42
    //   3041: invokevirtual m_20147_ : ()Z
    //   3044: ifne -> 3406
    //   3047: aload #42
    //   3049: invokevirtual m_20185_ : ()D
    //   3052: aload #7
    //   3054: invokevirtual m_20185_ : ()D
    //   3057: dsub
    //   3058: dstore #10
    //   3060: aload #42
    //   3062: invokevirtual m_20186_ : ()D
    //   3065: aload #7
    //   3067: invokevirtual m_20186_ : ()D
    //   3070: dsub
    //   3071: dstore #34
    //   3073: aload #42
    //   3075: invokevirtual m_20189_ : ()D
    //   3078: aload #7
    //   3080: invokevirtual m_20189_ : ()D
    //   3083: dsub
    //   3084: dstore #14
    //   3086: dload #10
    //   3088: dload #10
    //   3090: dmul
    //   3091: dload #14
    //   3093: dload #14
    //   3095: dmul
    //   3096: dadd
    //   3097: dstore #24
    //   3099: dload #24
    //   3101: dconst_0
    //   3102: dcmpl
    //   3103: ifle -> 3406
    //   3106: dload #24
    //   3108: ldc2_w 100.0
    //   3111: dcmpg
    //   3112: ifge -> 3406
    //   3115: dload #10
    //   3117: dload #24
    //   3119: ddiv
    //   3120: dstore #10
    //   3122: dload #34
    //   3124: dload #24
    //   3126: ddiv
    //   3127: dstore #34
    //   3129: dload #14
    //   3131: dload #24
    //   3133: ddiv
    //   3134: dstore #14
    //   3136: aload #42
    //   3138: invokevirtual m_20185_ : ()D
    //   3141: dstore #16
    //   3143: aload #42
    //   3145: invokevirtual m_20186_ : ()D
    //   3148: dstore #32
    //   3150: aload #42
    //   3152: invokevirtual m_20189_ : ()D
    //   3155: dstore #20
    //   3157: ldc2_w 10.0
    //   3160: dload #24
    //   3162: dsub
    //   3163: invokestatic ceil : (D)D
    //   3166: dstore #26
    //   3168: iconst_0
    //   3169: istore #43
    //   3171: iload #43
    //   3173: dload #26
    //   3175: invokestatic round : (D)J
    //   3178: l2i
    //   3179: if_icmpge -> 3352
    //   3182: dload #16
    //   3184: aload #7
    //   3186: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3189: ldc_w 'x_pos_doma'
    //   3192: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3195: dsub
    //   3196: dload #16
    //   3198: aload #7
    //   3200: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3203: ldc_w 'x_pos_doma'
    //   3206: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3209: dsub
    //   3210: dmul
    //   3211: dload #32
    //   3213: aload #7
    //   3215: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3218: ldc_w 'y_pos_doma'
    //   3221: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3224: dsub
    //   3225: dload #32
    //   3227: aload #7
    //   3229: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3232: ldc_w 'y_pos_doma'
    //   3235: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3238: dsub
    //   3239: dmul
    //   3240: dadd
    //   3241: dload #20
    //   3243: aload #7
    //   3245: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3248: ldc_w 'z_pos_doma'
    //   3251: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3254: dsub
    //   3255: dload #20
    //   3257: aload #7
    //   3259: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3262: ldc_w 'z_pos_doma'
    //   3265: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3268: dsub
    //   3269: dmul
    //   3270: dadd
    //   3271: dstore #24
    //   3273: dload #24
    //   3275: aload_0
    //   3276: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   3279: getfield DomainExpansionRadius : D
    //   3282: ldc2_w 3.0
    //   3285: dsub
    //   3286: aload_0
    //   3287: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   3290: getfield DomainExpansionRadius : D
    //   3293: ldc2_w 3.0
    //   3296: dsub
    //   3297: dmul
    //   3298: dcmpl
    //   3299: ifle -> 3305
    //   3302: goto -> 3352
    //   3305: dload #16
    //   3307: dload #10
    //   3309: dadd
    //   3310: dstore #16
    //   3312: dload #20
    //   3314: dload #14
    //   3316: dadd
    //   3317: dstore #20
    //   3319: aload_0
    //   3320: dload #16
    //   3322: dload #32
    //   3324: dload #20
    //   3326: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3329: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   3334: invokevirtual m_60815_ : ()Z
    //   3337: ifeq -> 3346
    //   3340: dload #32
    //   3342: dconst_1
    //   3343: dadd
    //   3344: dstore #32
    //   3346: iinc #43, 1
    //   3349: goto -> 3171
    //   3352: aload #42
    //   3354: astore #43
    //   3356: aload #43
    //   3358: dload #16
    //   3360: dload #32
    //   3362: dload #20
    //   3364: invokevirtual m_6021_ : (DDD)V
    //   3367: aload #43
    //   3369: instanceof net/minecraft/server/level/ServerPlayer
    //   3372: ifeq -> 3406
    //   3375: aload #43
    //   3377: checkcast net/minecraft/server/level/ServerPlayer
    //   3380: astore #44
    //   3382: aload #44
    //   3384: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   3387: dload #16
    //   3389: dload #32
    //   3391: dload #20
    //   3393: aload #43
    //   3395: invokevirtual m_146908_ : ()F
    //   3398: aload #43
    //   3400: invokevirtual m_146909_ : ()F
    //   3403: invokevirtual m_9774_ : (DDDFF)V
    //   3406: goto -> 3010
    //   3409: aload #7
    //   3411: instanceof net/minecraft/world/entity/LivingEntity
    //   3414: ifeq -> 3441
    //   3417: aload #7
    //   3419: checkcast net/minecraft/world/entity/LivingEntity
    //   3422: astore #39
    //   3424: aload #39
    //   3426: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.BRAIN_DAMAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   3429: invokevirtual get : ()Ljava/lang/Object;
    //   3432: checkcast net/minecraft/world/effect/MobEffect
    //   3435: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3438: ifne -> 3876
    //   3441: aload #7
    //   3443: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3446: ldc_w 'Failed'
    //   3449: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   3452: ifeq -> 3538
    //   3455: aload #7
    //   3457: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3460: ldc_w 'cnt5'
    //   3463: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3466: dconst_0
    //   3467: dcmpl
    //   3468: ifle -> 3538
    //   3471: aload #7
    //   3473: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3476: ldc 'cnt1'
    //   3478: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3481: dconst_1
    //   3482: dcmpl
    //   3483: ifle -> 3648
    //   3486: aload #7
    //   3488: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3491: ldc 'cnt1'
    //   3493: aload #7
    //   3495: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3498: ldc 'cnt1'
    //   3500: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3503: ldc2_w 34.0
    //   3506: dcmpg
    //   3507: ifge -> 3516
    //   3510: ldc2_w 34.0
    //   3513: goto -> 3532
    //   3516: ldc2_w 50.0
    //   3519: dload #18
    //   3521: ldc2_w 2.0
    //   3524: dmul
    //   3525: invokestatic max : (DD)D
    //   3528: ldc2_w 5.0
    //   3531: dadd
    //   3532: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3535: goto -> 3648
    //   3538: aload #7
    //   3540: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3543: ldc_w 'Failed'
    //   3546: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   3549: istore #36
    //   3551: aload #7
    //   3553: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3556: ldc_w 'Failed'
    //   3559: iconst_0
    //   3560: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3563: aload #7
    //   3565: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3568: ldc_w 'x_pos_doma'
    //   3571: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3574: dstore #16
    //   3576: aload #7
    //   3578: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3581: ldc_w 'y_pos_doma'
    //   3584: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3587: dstore #32
    //   3589: aload #7
    //   3591: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3594: ldc_w 'z_pos_doma'
    //   3597: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3600: dstore #20
    //   3602: aload #7
    //   3604: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3607: ldc_w 'cnt_cover'
    //   3610: aload #7
    //   3612: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3615: ldc 'cnt1'
    //   3617: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3620: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3623: aload_0
    //   3624: dload #16
    //   3626: dload #32
    //   3628: dload #20
    //   3630: aload #7
    //   3632: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3635: aload #7
    //   3637: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3640: ldc_w 'Failed'
    //   3643: iload #36
    //   3645: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3648: aload #7
    //   3650: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3653: ldc 'cnt1'
    //   3655: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3658: ldc2_w 34.0
    //   3661: dload #18
    //   3663: ldc2_w 2.0
    //   3666: dmul
    //   3667: dconst_1
    //   3668: dadd
    //   3669: invokestatic max : (DD)D
    //   3672: dcmpl
    //   3673: iflt -> 4280
    //   3676: aload #7
    //   3678: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   3681: aconst_null
    //   3682: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   3685: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   3688: dup
    //   3689: invokespecial <init> : ()V
    //   3692: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   3695: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   3698: getfield PlayerCursePowerChange : D
    //   3701: ldc2_w 200.0
    //   3704: dadd
    //   3705: dstore #40
    //   3707: aload #7
    //   3709: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   3712: aconst_null
    //   3713: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   3716: dload #40
    //   3718: aload #7
    //   3720: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   3725: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   3728: aload #7
    //   3730: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3733: ldc_w 'StartDomainAttack'
    //   3736: iconst_1
    //   3737: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3740: aload #7
    //   3742: instanceof net/minecraft/world/entity/LivingEntity
    //   3745: ifeq -> 3828
    //   3748: aload #7
    //   3750: checkcast net/minecraft/world/entity/LivingEntity
    //   3753: astore #40
    //   3755: aload #40
    //   3757: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3760: invokevirtual m_5776_ : ()Z
    //   3763: ifne -> 3828
    //   3766: aload #40
    //   3768: new net/minecraft/world/effect/MobEffectInstance
    //   3771: dup
    //   3772: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   3775: invokevirtual get : ()Ljava/lang/Object;
    //   3778: checkcast net/minecraft/world/effect/MobEffect
    //   3781: aload #7
    //   3783: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3786: ldc 'select'
    //   3788: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3791: ldc2_w 29.0
    //   3794: dcmpl
    //   3795: ifne -> 3804
    //   3798: sipush #3600
    //   3801: goto -> 3807
    //   3804: sipush #1200
    //   3807: aload #7
    //   3809: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3812: ldc_w 'cnt2'
    //   3815: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3818: d2i
    //   3819: iconst_1
    //   3820: iconst_0
    //   3821: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   3824: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   3827: pop
    //   3828: aload #7
    //   3830: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3833: ldc 'skill'
    //   3835: dconst_0
    //   3836: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3839: iconst_1
    //   3840: istore #40
    //   3842: aload #7
    //   3844: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   3847: aconst_null
    //   3848: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   3851: iload #40
    //   3853: aload #7
    //   3855: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   3860: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   3863: aload_0
    //   3864: dload_1
    //   3865: dload_3
    //   3866: dload #5
    //   3868: aload #7
    //   3870: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3873: goto -> 4280
    //   3876: aload #7
    //   3878: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3881: ldc 'cnt1'
    //   3883: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3886: ldc2_w 5.0
    //   3889: dcmpl
    //   3890: iflt -> 4280
    //   3893: aload #7
    //   3895: invokevirtual m_146908_ : ()F
    //   3898: ldc_w 90.0
    //   3901: fadd
    //   3902: f2d
    //   3903: invokestatic toRadians : (D)D
    //   3906: dstore #22
    //   3908: aload #7
    //   3910: invokevirtual m_146909_ : ()F
    //   3913: f2d
    //   3914: invokestatic toRadians : (D)D
    //   3917: dstore #30
    //   3919: ldc2_w 0.5
    //   3922: aload #7
    //   3924: invokevirtual m_20205_ : ()F
    //   3927: f2d
    //   3928: dmul
    //   3929: dstore #12
    //   3931: aload #7
    //   3933: invokevirtual m_20185_ : ()D
    //   3936: dload #22
    //   3938: invokestatic cos : (D)D
    //   3941: dload #30
    //   3943: invokestatic cos : (D)D
    //   3946: dmul
    //   3947: dload #12
    //   3949: dmul
    //   3950: dadd
    //   3951: dstore #16
    //   3953: aload #7
    //   3955: invokevirtual m_20186_ : ()D
    //   3958: aload #7
    //   3960: invokevirtual m_20206_ : ()F
    //   3963: f2d
    //   3964: ldc2_w 0.9
    //   3967: dmul
    //   3968: dadd
    //   3969: dload #30
    //   3971: invokestatic sin : (D)D
    //   3974: ldc2_w -1.0
    //   3977: dmul
    //   3978: dload #12
    //   3980: dmul
    //   3981: dadd
    //   3982: dstore #32
    //   3984: aload #7
    //   3986: invokevirtual m_20189_ : ()D
    //   3989: dload #22
    //   3991: invokestatic sin : (D)D
    //   3994: dload #30
    //   3996: invokestatic cos : (D)D
    //   3999: dmul
    //   4000: dload #12
    //   4002: dmul
    //   4003: dadd
    //   4004: dstore #20
    //   4006: aload_0
    //   4007: instanceof net/minecraft/server/level/ServerLevel
    //   4010: ifeq -> 4068
    //   4013: aload_0
    //   4014: checkcast net/minecraft/server/level/ServerLevel
    //   4017: astore #40
    //   4019: aload #40
    //   4021: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BLOOD_RED : Lnet/minecraftforge/registries/RegistryObject;
    //   4024: invokevirtual get : ()Ljava/lang/Object;
    //   4027: checkcast net/minecraft/core/particles/SimpleParticleType
    //   4030: dload #16
    //   4032: dload #32
    //   4034: dload #20
    //   4036: ldc2_w 2.0
    //   4039: dload #12
    //   4041: dadd
    //   4042: d2i
    //   4043: ldc2_w 0.1
    //   4046: dload #12
    //   4048: dmul
    //   4049: ldc2_w 0.1
    //   4052: dload #12
    //   4054: dmul
    //   4055: ldc2_w 0.1
    //   4058: dload #12
    //   4060: dmul
    //   4061: ldc2_w 0.1
    //   4064: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   4067: pop
    //   4068: aload #7
    //   4070: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4073: ldc 'cnt1'
    //   4075: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4078: ldc2_w 20.0
    //   4081: dcmpl
    //   4082: iflt -> 4280
    //   4085: aload_0
    //   4086: instanceof net/minecraft/world/level/Level
    //   4089: ifeq -> 4204
    //   4092: aload_0
    //   4093: checkcast net/minecraft/world/level/Level
    //   4096: astore #40
    //   4098: aload #40
    //   4100: invokevirtual m_5776_ : ()Z
    //   4103: ifne -> 4158
    //   4106: aload #40
    //   4108: aconst_null
    //   4109: dload_1
    //   4110: dload_3
    //   4111: dload #5
    //   4113: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   4116: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4119: new net/minecraft/resources/ResourceLocation
    //   4122: dup
    //   4123: ldc_w 'jujutsucraft:crush'
    //   4126: invokespecial <init> : (Ljava/lang/String;)V
    //   4129: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4134: checkcast net/minecraft/sounds/SoundEvent
    //   4137: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4140: ldc2_w 0.5
    //   4143: dconst_1
    //   4144: dload #12
    //   4146: dadd
    //   4147: dmul
    //   4148: d2f
    //   4149: ldc_w 1.1
    //   4152: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   4155: goto -> 4204
    //   4158: aload #40
    //   4160: dload_1
    //   4161: dload_3
    //   4162: dload #5
    //   4164: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4167: new net/minecraft/resources/ResourceLocation
    //   4170: dup
    //   4171: ldc_w 'jujutsucraft:crush'
    //   4174: invokespecial <init> : (Ljava/lang/String;)V
    //   4177: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4182: checkcast net/minecraft/sounds/SoundEvent
    //   4185: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4188: ldc2_w 0.5
    //   4191: dconst_1
    //   4192: dload #12
    //   4194: dadd
    //   4195: dmul
    //   4196: d2f
    //   4197: ldc_w 1.1
    //   4200: iconst_0
    //   4201: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   4204: aload #7
    //   4206: instanceof net/minecraft/world/entity/LivingEntity
    //   4209: ifeq -> 4258
    //   4212: aload #7
    //   4214: checkcast net/minecraft/world/entity/LivingEntity
    //   4217: astore #40
    //   4219: aload #40
    //   4221: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4224: invokevirtual m_5776_ : ()Z
    //   4227: ifne -> 4258
    //   4230: aload #40
    //   4232: new net/minecraft/world/effect/MobEffectInstance
    //   4235: dup
    //   4236: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.BRAIN_DAMAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   4239: invokevirtual get : ()Ljava/lang/Object;
    //   4242: checkcast net/minecraft/world/effect/MobEffect
    //   4245: sipush #6000
    //   4248: iconst_2
    //   4249: iconst_0
    //   4250: iconst_0
    //   4251: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   4254: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   4257: pop
    //   4258: aload #7
    //   4260: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4263: ldc 'select'
    //   4265: dconst_0
    //   4266: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4269: aload #7
    //   4271: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4274: ldc 'skill'
    //   4276: dconst_0
    //   4277: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4280: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #36	-> 0
    //   #37	-> 5
    //   #38	-> 6
    //   #39	-> 10
    //   #40	-> 13
    //   #41	-> 16
    //   #42	-> 19
    //   #43	-> 22
    //   #44	-> 25
    //   #45	-> 28
    //   #46	-> 31
    //   #47	-> 34
    //   #48	-> 37
    //   #49	-> 40
    //   #50	-> 43
    //   #51	-> 46
    //   #52	-> 49
    //   #53	-> 52
    //   #54	-> 55
    //   #55	-> 58
    //   #56	-> 61
    //   #57	-> 87
    //   #58	-> 104
    //   #59	-> 115
    //   #60	-> 130
    //   #62	-> 145
    //   #64	-> 152
    //   #65	-> 162
    //   #64	-> 170
    //   #65	-> 194
    //   #66	-> 250
    //   #67	-> 254
    //   #63	-> 257
    //   #68	-> 260
    //   #69	-> 268
    //   #70	-> 281
    //   #71	-> 305
    //   #72	-> 315
    //   #73	-> 326
    //   #72	-> 335
    //   #75	-> 341
    //   #76	-> 367
    //   #77	-> 378
    //   #78	-> 395
    //   #79	-> 421
    //   #82	-> 435
    //   #83	-> 461
    //   #84	-> 472
    //   #85	-> 483
    //   #88	-> 497
    //   #89	-> 523
    //   #92	-> 547
    //   #93	-> 556
    //   #94	-> 578
    //   #95	-> 604
    //   #96	-> 630
    //   #97	-> 651
    //   #98	-> 677
    //   #99	-> 704
    //   #100	-> 719
    //   #101	-> 730
    //   #102	-> 749
    //   #103	-> 757
    //   #104	-> 767
    //   #105	-> 782
    //   #106	-> 804
    //   #107	-> 816
    //   #108	-> 824
    //   #109	-> 858
    //   #114	-> 874
    //   #115	-> 882
    //   #117	-> 913
    //   #118	-> 945
    //   #119	-> 953
    //   #121	-> 961
    //   #122	-> 965
    //   #123	-> 975
    //   #124	-> 981
    //   #125	-> 991
    //   #126	-> 1001
    //   #127	-> 1011
    //   #128	-> 1021
    //   #129	-> 1036
    //   #130	-> 1046
    //   #133	-> 1056
    //   #134	-> 1108
    //   #135	-> 1152
    //   #137	-> 1204
    //   #138	-> 1208
    //   #139	-> 1216
    //   #140	-> 1224
    //   #141	-> 1234
    //   #142	-> 1244
    //   #143	-> 1254
    //   #144	-> 1264
    //   #145	-> 1279
    //   #146	-> 1289
    //   #150	-> 1299
    //   #151	-> 1347
    //   #152	-> 1367
    //   #153	-> 1407
    //   #154	-> 1458
    //   #155	-> 1482
    //   #156	-> 1497
    //   #157	-> 1513
    //   #159	-> 1530
    //   #161	-> 1542
    //   #162	-> 1545
    //   #163	-> 1548
    //   #164	-> 1560
    //   #165	-> 1572
    //   #166	-> 1581
    //   #167	-> 1601
    //   #168	-> 1621
    //   #170	-> 1641
    //   #171	-> 1665
    //   #172	-> 1708
    //   #173	-> 1739
    //   #174	-> 1752
    //   #175	-> 1765
    //   #176	-> 1778
    //   #177	-> 1797
    //   #178	-> 1808
    //   #179	-> 1815
    //   #180	-> 1841
    //   #182	-> 1870
    //   #183	-> 1917
    //   #184	-> 1943
    //   #187	-> 1993
    //   #188	-> 2025
    //   #189	-> 2072
    //   #190	-> 2091
    //   #191	-> 2110
    //   #192	-> 2129
    //   #193	-> 2148
    //   #194	-> 2163
    //   #195	-> 2170
    //   #196	-> 2202
    //   #197	-> 2234
    //   #198	-> 2254
    //   #199	-> 2263
    //   #200	-> 2297
    //   #201	-> 2319
    //   #202	-> 2341
    //   #203	-> 2363
    //   #205	-> 2369
    //   #206	-> 2391
    //   #207	-> 2413
    //   #208	-> 2435
    //   #211	-> 2438
    //   #212	-> 2445
    //   #213	-> 2457
    //   #214	-> 2489
    //   #215	-> 2521
    //   #216	-> 2541
    //   #217	-> 2545
    //   #219	-> 2557
    //   #220	-> 2589
    //   #221	-> 2603
    //   #225	-> 2618
    //   #226	-> 2642
    //   #227	-> 2649
    //   #228	-> 2681
    //   #229	-> 2713
    //   #230	-> 2733
    //   #231	-> 2742
    //   #232	-> 2771
    //   #233	-> 2774
    //   #234	-> 2787
    //   #235	-> 2800
    //   #241	-> 2813
    //   #243	-> 2816
    //   #244	-> 2821
    //   #245	-> 2840
    //   #248	-> 2843
    //   #249	-> 2847
    //   #250	-> 2858
    //   #251	-> 2873
    //   #253	-> 2897
    //   #254	-> 2910
    //   #255	-> 2923
    //   #256	-> 2936
    //   #165	-> 2939
    //   #264	-> 2945
    //   #265	-> 2969
    //   #266	-> 3001
    //   #267	-> 3032
    //   #268	-> 3039
    //   #269	-> 3047
    //   #270	-> 3060
    //   #271	-> 3073
    //   #272	-> 3086
    //   #273	-> 3099
    //   #274	-> 3115
    //   #275	-> 3122
    //   #276	-> 3129
    //   #277	-> 3136
    //   #278	-> 3143
    //   #279	-> 3150
    //   #280	-> 3157
    //   #281	-> 3168
    //   #282	-> 3182
    //   #283	-> 3215
    //   #284	-> 3245
    //   #285	-> 3273
    //   #286	-> 3302
    //   #288	-> 3305
    //   #289	-> 3312
    //   #290	-> 3319
    //   #291	-> 3340
    //   #281	-> 3346
    //   #296	-> 3352
    //   #297	-> 3356
    //   #298	-> 3367
    //   #299	-> 3382
    //   #304	-> 3406
    //   #307	-> 3409
    //   #308	-> 3441
    //   #309	-> 3471
    //   #310	-> 3486
    //   #313	-> 3538
    //   #314	-> 3551
    //   #315	-> 3563
    //   #316	-> 3576
    //   #317	-> 3589
    //   #318	-> 3602
    //   #319	-> 3623
    //   #320	-> 3635
    //   #322	-> 3648
    //   #324	-> 3676
    //   #325	-> 3707
    //   #330	-> 3728
    //   #331	-> 3740
    //   #332	-> 3766
    //   #333	-> 3775
    //   #332	-> 3824
    //   #334	-> 3828
    //   #336	-> 3839
    //   #337	-> 3842
    //   #342	-> 3863
    //   #345	-> 3876
    //   #346	-> 3893
    //   #347	-> 3908
    //   #348	-> 3919
    //   #349	-> 3931
    //   #350	-> 3953
    //   #351	-> 3984
    //   #352	-> 4006
    //   #353	-> 4019
    //   #354	-> 4068
    //   #355	-> 4085
    //   #356	-> 4098
    //   #357	-> 4106
    //   #359	-> 4158
    //   #362	-> 4204
    //   #363	-> 4230
    //   #364	-> 4258
    //   #365	-> 4269
    //   #370	-> 4280
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   76	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   177	17	40	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   209	37	39	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   318	23	39	index0	I
    //   356	22	39	_player	Lnet/minecraft/world/entity/player/Player;
    //   410	22	39	_player	Lnet/minecraft/world/entity/player/Player;
    //   450	22	39	_player	Lnet/minecraft/world/entity/player/Player;
    //   512	32	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   619	32	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   666	38	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   858	13	43	criteria	Ljava/lang/String;
    //   804	70	40	_adv	Lnet/minecraft/advancements/Advancement;
    //   816	58	41	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   782	92	39	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   928	17	39	_livEnt36	Lnet/minecraft/world/entity/LivingEntity;
    //   1036	20	41	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   965	91	40	_ent	Lnet/minecraft/world/entity/Entity;
    //   1279	20	41	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1208	91	40	_ent	Lnet/minecraft/world/entity/Entity;
    //   1354	45	39	_plr56	Lnet/minecraft/server/level/ServerPlayer;
    //   1414	17	40	_livEnt57	Lnet/minecraft/world/entity/LivingEntity;
    //   1465	17	41	_livEnt60	Lnet/minecraft/world/entity/LivingEntity;
    //   1830	40	44	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1885	17	44	_livEnt85	Lnet/minecraft/world/entity/LivingEntity;
    //   1932	61	45	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2008	17	44	_livEnt89	Lnet/minecraft/world/entity/LivingEntity;
    //   2040	17	45	_livEnt90	Lnet/minecraft/world/entity/LivingEntity;
    //   2217	37	47	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2185	76	46	_livEnt99	Lnet/minecraft/world/entity/LivingEntity;
    //   2504	37	47	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2472	85	46	_livEnt117	Lnet/minecraft/world/entity/LivingEntity;
    //   2572	43	46	_livEnt120	Lnet/minecraft/world/entity/LivingEntity;
    //   2696	37	47	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2664	76	46	_livEnt124	Lnet/minecraft/world/entity/LivingEntity;
    //   1739	1074	43	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1665	1151	40	_center	Lnet/minecraft/world/phys/Vec3;
    //   1708	1108	41	_entfound	Ljava/util/List;
    //   2873	24	41	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2847	50	40	_ent	Lnet/minecraft/world/entity/Entity;
    //   1575	1370	39	index1	I
    //   3171	181	43	index2	I
    //   3382	24	44	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   3356	50	43	_ent	Lnet/minecraft/world/entity/Entity;
    //   3032	374	42	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   2969	440	39	_center	Lnet/minecraft/world/phys/Vec3;
    //   3001	408	40	_entfound	Ljava/util/List;
    //   3424	17	39	_livEnt160	Lnet/minecraft/world/entity/LivingEntity;
    //   3707	21	40	_setval	D
    //   3755	73	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3842	21	40	_setval	Z
    //   4019	49	40	_level	Lnet/minecraft/server/level/ServerLevel;
    //   4098	106	40	_level	Lnet/minecraft/world/level/Level;
    //   4219	39	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3876	404	39	_livEnt160	Lnet/minecraft/world/entity/LivingEntity;
    //   0	4281	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	4281	1	x	D
    //   0	4281	3	y	D
    //   0	4281	5	z	D
    //   0	4281	7	entity	Lnet/minecraft/world/entity/Entity;
    //   10	4271	8	STR1	Ljava/lang/String;
    //   13	4268	9	target_entity	Lnet/minecraft/world/entity/Entity;
    //   16	4265	10	x_dis	D
    //   19	4262	12	distance	D
    //   22	4259	14	z_dis	D
    //   25	4256	16	x_pos	D
    //   28	4253	18	domainRadius	D
    //   31	4250	20	z_pos	D
    //   34	4247	22	yaw	D
    //   37	4244	24	dis	D
    //   40	4241	26	loop_num	D
    //   43	4238	28	power	D
    //   46	4235	30	pitch	D
    //   49	4232	32	y_pos	D
    //   52	4229	34	y_dis	D
    //   55	4226	36	old_failed	Z
    //   58	4223	37	reStart	Z
    //   61	4220	38	update_pos	Z
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1708	1108	41	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
    //   3001	408	40	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DomainExpansionCreateBarrierProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */