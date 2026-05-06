package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class LariatProcedure {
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
    //   45: dconst_1
    //   46: aload #7
    //   48: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   51: ldc 'cnt6'
    //   53: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   56: ldc2_w 0.1
    //   59: dmul
    //   60: dadd
    //   61: dstore #23
    //   63: aload #7
    //   65: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   68: dstore #11
    //   70: aload #7
    //   72: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   75: ldc 'cnt1'
    //   77: aload #7
    //   79: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   82: ldc 'cnt1'
    //   84: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   87: dconst_1
    //   88: dadd
    //   89: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   92: aload #7
    //   94: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   97: ldc 'cnt1'
    //   99: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   102: ldc2_w 5.0
    //   105: dcmpg
    //   106: ifgt -> 757
    //   109: aload #7
    //   111: instanceof net/minecraft/world/entity/LivingEntity
    //   114: ifeq -> 171
    //   117: aload #7
    //   119: checkcast net/minecraft/world/entity/LivingEntity
    //   122: astore #33
    //   124: aload #33
    //   126: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   129: invokevirtual m_5776_ : ()Z
    //   132: ifne -> 171
    //   135: aload #33
    //   137: new net/minecraft/world/effect/MobEffectInstance
    //   140: dup
    //   141: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   144: invokevirtual get : ()Ljava/lang/Object;
    //   147: checkcast net/minecraft/world/effect/MobEffect
    //   150: aload #7
    //   152: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   155: ldc 'COOLDOWN_TICKS'
    //   157: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   160: d2i
    //   161: iconst_0
    //   162: iconst_0
    //   163: iconst_0
    //   164: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   167: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   170: pop
    //   171: aload #7
    //   173: instanceof net/minecraft/world/entity/LivingEntity
    //   176: ifeq -> 217
    //   179: aload #7
    //   181: checkcast net/minecraft/world/entity/LivingEntity
    //   184: astore #33
    //   186: aload #33
    //   188: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   191: invokevirtual m_5776_ : ()Z
    //   194: ifne -> 217
    //   197: aload #33
    //   199: new net/minecraft/world/effect/MobEffectInstance
    //   202: dup
    //   203: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   206: iconst_4
    //   207: iconst_4
    //   208: iconst_0
    //   209: iconst_0
    //   210: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   213: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   216: pop
    //   217: aload #7
    //   219: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   222: ldc 'cnt1'
    //   224: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   227: ldc2_w 4.0
    //   230: dcmpl
    //   231: iflt -> 2786
    //   234: aload #7
    //   236: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   239: ldc 'cnt1'
    //   241: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   244: ldc2_w 5.0
    //   247: dcmpg
    //   248: ifgt -> 2786
    //   251: aload #7
    //   253: instanceof net/minecraft/world/entity/Mob
    //   256: ifeq -> 274
    //   259: aload #7
    //   261: checkcast net/minecraft/world/entity/Mob
    //   264: astore #33
    //   266: aload #33
    //   268: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   271: goto -> 275
    //   274: aconst_null
    //   275: instanceof net/minecraft/world/entity/LivingEntity
    //   278: ifeq -> 489
    //   281: aload #7
    //   283: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   286: ldc 'PRESS_Z'
    //   288: iconst_0
    //   289: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   292: aload #7
    //   294: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   297: ldc2_w 12.0
    //   300: dcmpl
    //   301: ifle -> 461
    //   304: aload #7
    //   306: instanceof net/minecraft/world/entity/Mob
    //   309: ifeq -> 327
    //   312: aload #7
    //   314: checkcast net/minecraft/world/entity/Mob
    //   317: astore #34
    //   319: aload #34
    //   321: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   324: goto -> 328
    //   327: aconst_null
    //   328: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   331: ldc 'skill'
    //   333: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   336: dconst_0
    //   337: dcmpl
    //   338: ifeq -> 450
    //   341: aload #7
    //   343: instanceof net/minecraft/world/entity/Mob
    //   346: ifeq -> 364
    //   349: aload #7
    //   351: checkcast net/minecraft/world/entity/Mob
    //   354: astore #35
    //   356: aload #35
    //   358: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   361: goto -> 365
    //   364: aconst_null
    //   365: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   368: ldc 'skill'
    //   370: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   373: dconst_0
    //   374: dcmpl
    //   375: ifeq -> 413
    //   378: aload #7
    //   380: instanceof net/minecraft/world/entity/Mob
    //   383: ifeq -> 401
    //   386: aload #7
    //   388: checkcast net/minecraft/world/entity/Mob
    //   391: astore #36
    //   393: aload #36
    //   395: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   398: goto -> 402
    //   401: aconst_null
    //   402: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   405: ldc 'attack'
    //   407: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   410: ifne -> 450
    //   413: aload #7
    //   415: instanceof net/minecraft/world/entity/Mob
    //   418: ifeq -> 436
    //   421: aload #7
    //   423: checkcast net/minecraft/world/entity/Mob
    //   426: astore #37
    //   428: aload #37
    //   430: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   433: goto -> 437
    //   436: aconst_null
    //   437: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   440: ldc 'Damage'
    //   442: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   445: dconst_0
    //   446: dcmpl
    //   447: ifne -> 461
    //   450: aload #7
    //   452: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   455: ldc 'PRESS_Z'
    //   457: iconst_1
    //   458: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   461: aload #7
    //   463: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   466: ldc 'cnt6'
    //   468: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   471: ldc2_w 5.0
    //   474: dcmpl
    //   475: iflt -> 489
    //   478: aload #7
    //   480: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   483: ldc 'PRESS_Z'
    //   485: iconst_0
    //   486: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   489: aload #7
    //   491: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   494: ldc 'PRESS_Z'
    //   496: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   499: ifne -> 511
    //   502: aload_0
    //   503: aload #7
    //   505: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   508: ifne -> 537
    //   511: aload #7
    //   513: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   516: ldc 'cnt1'
    //   518: aload #7
    //   520: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   523: ldc 'cnt1'
    //   525: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   528: ldc2_w 4.0
    //   531: invokestatic min : (DD)D
    //   534: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   537: aload #7
    //   539: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   542: ldc 'cnt6'
    //   544: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   547: ldc2_w 5.0
    //   550: dcmpg
    //   551: ifge -> 641
    //   554: aload #7
    //   556: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   559: ldc 'cnt6'
    //   561: aload #7
    //   563: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   566: ldc 'cnt6'
    //   568: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   571: ldc2_w 0.1
    //   574: dadd
    //   575: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   578: aload #7
    //   580: instanceof net/minecraft/world/entity/player/Player
    //   583: ifeq -> 718
    //   586: aload #7
    //   588: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   591: aconst_null
    //   592: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   595: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   598: dup
    //   599: invokespecial <init> : ()V
    //   602: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   605: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   608: getfield PlayerCursePowerChange : D
    //   611: ldc2_w 2.0
    //   614: dsub
    //   615: dstore #33
    //   617: aload #7
    //   619: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   622: aconst_null
    //   623: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   626: dload #33
    //   628: aload #7
    //   630: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   635: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   638: goto -> 718
    //   641: aload #7
    //   643: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   646: ldc 'cnt6'
    //   648: ldc2_w 5.0
    //   651: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   654: aload #7
    //   656: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   659: ldc 'cnt7'
    //   661: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   664: dconst_0
    //   665: dcmpl
    //   666: ifne -> 718
    //   669: aload #7
    //   671: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   674: ldc 'cnt7'
    //   676: dconst_1
    //   677: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   680: aload_0
    //   681: instanceof net/minecraft/world/level/Level
    //   684: ifeq -> 718
    //   687: aload_0
    //   688: checkcast net/minecraft/world/level/Level
    //   691: astore #33
    //   693: aload #33
    //   695: invokevirtual m_5776_ : ()Z
    //   698: ifne -> 718
    //   701: aload #33
    //   703: aconst_null
    //   704: dload #13
    //   706: dload #31
    //   708: dload #15
    //   710: fconst_0
    //   711: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   714: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   717: pop
    //   718: aload #7
    //   720: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   723: ldc 'cnt6'
    //   725: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   728: ldc2_w 5.0
    //   731: dcmpl
    //   732: iflt -> 747
    //   735: aload_0
    //   736: aload #7
    //   738: ldc2_w 10.0
    //   741: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   744: goto -> 2786
    //   747: aload_0
    //   748: aload #7
    //   750: dconst_0
    //   751: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   754: goto -> 2786
    //   757: aload #7
    //   759: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   762: ldc 'cnt1'
    //   764: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   767: ldc2_w 5.0
    //   770: dcmpl
    //   771: ifle -> 2786
    //   774: aload #7
    //   776: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   779: ldc 'cnt1'
    //   781: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   784: ldc2_w 12.0
    //   787: dcmpg
    //   788: ifgt -> 2364
    //   791: aload #7
    //   793: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   796: ldc 'cnt1'
    //   798: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   801: ldc2_w 6.0
    //   804: dcmpl
    //   805: ifne -> 1280
    //   808: aload_0
    //   809: instanceof net/minecraft/server/level/ServerLevel
    //   812: ifeq -> 870
    //   815: aload_0
    //   816: checkcast net/minecraft/server/level/ServerLevel
    //   819: astore #33
    //   821: aload #33
    //   823: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   826: aload #7
    //   828: invokevirtual m_20185_ : ()D
    //   831: aload #7
    //   833: invokevirtual m_20186_ : ()D
    //   836: aload #7
    //   838: invokevirtual m_20189_ : ()D
    //   841: ldc2_w 10.0
    //   844: dload #11
    //   846: dmul
    //   847: d2i
    //   848: dload #11
    //   850: ldc2_w 0.25
    //   853: dmul
    //   854: ldc2_w 0.1
    //   857: dload #11
    //   859: ldc2_w 0.25
    //   862: dmul
    //   863: ldc2_w 0.5
    //   866: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   869: pop
    //   870: aload_0
    //   871: instanceof net/minecraft/world/level/Level
    //   874: ifeq -> 906
    //   877: aload_0
    //   878: checkcast net/minecraft/world/level/Level
    //   881: astore #33
    //   883: aload #33
    //   885: invokevirtual m_5776_ : ()Z
    //   888: ifne -> 906
    //   891: aload #33
    //   893: aconst_null
    //   894: dload_1
    //   895: dload_3
    //   896: dload #5
    //   898: fconst_0
    //   899: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   902: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   905: pop
    //   906: aload #7
    //   908: instanceof net/minecraft/world/entity/Mob
    //   911: ifeq -> 929
    //   914: aload #7
    //   916: checkcast net/minecraft/world/entity/Mob
    //   919: astore #33
    //   921: aload #33
    //   923: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   926: goto -> 930
    //   929: aconst_null
    //   930: instanceof net/minecraft/world/entity/LivingEntity
    //   933: ifeq -> 1055
    //   936: aload #7
    //   938: instanceof net/minecraft/world/entity/Mob
    //   941: ifeq -> 959
    //   944: aload #7
    //   946: checkcast net/minecraft/world/entity/Mob
    //   949: astore #34
    //   951: aload #34
    //   953: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   956: goto -> 960
    //   959: aconst_null
    //   960: invokevirtual m_20185_ : ()D
    //   963: aload #7
    //   965: instanceof net/minecraft/world/entity/Mob
    //   968: ifeq -> 986
    //   971: aload #7
    //   973: checkcast net/minecraft/world/entity/Mob
    //   976: astore #35
    //   978: aload #35
    //   980: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   983: goto -> 987
    //   986: aconst_null
    //   987: invokevirtual m_20186_ : ()D
    //   990: aload #7
    //   992: instanceof net/minecraft/world/entity/Mob
    //   995: ifeq -> 1013
    //   998: aload #7
    //   1000: checkcast net/minecraft/world/entity/Mob
    //   1003: astore #34
    //   1005: aload #34
    //   1007: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1010: goto -> 1014
    //   1013: aconst_null
    //   1014: invokevirtual m_20206_ : ()F
    //   1017: f2d
    //   1018: ldc2_w 0.5
    //   1021: dmul
    //   1022: dadd
    //   1023: aload #7
    //   1025: instanceof net/minecraft/world/entity/Mob
    //   1028: ifeq -> 1046
    //   1031: aload #7
    //   1033: checkcast net/minecraft/world/entity/Mob
    //   1036: astore #34
    //   1038: aload #34
    //   1040: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1043: goto -> 1047
    //   1046: aconst_null
    //   1047: invokevirtual m_20189_ : ()D
    //   1050: aload #7
    //   1052: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1055: aload #7
    //   1057: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1060: ldc 'x_power'
    //   1062: aload #7
    //   1064: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1067: getfield f_82479_ : D
    //   1070: ldc2_w 3.0
    //   1073: dmul
    //   1074: dload #23
    //   1076: dmul
    //   1077: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1080: aload #7
    //   1082: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1085: ldc_w 'y_power'
    //   1088: aload #7
    //   1090: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1093: getfield f_82480_ : D
    //   1096: ldc2_w 3.0
    //   1099: dmul
    //   1100: dload #23
    //   1102: dmul
    //   1103: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1106: aload #7
    //   1108: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1111: ldc_w 'z_power'
    //   1114: aload #7
    //   1116: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1119: getfield f_82481_ : D
    //   1122: ldc2_w 3.0
    //   1125: dmul
    //   1126: dload #23
    //   1128: dmul
    //   1129: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1132: aload #7
    //   1134: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1137: ldc_w 'yaw'
    //   1140: aload #7
    //   1142: invokevirtual m_146908_ : ()F
    //   1145: f2d
    //   1146: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1149: aload #7
    //   1151: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1154: ldc_w 'pitch'
    //   1157: aload #7
    //   1159: invokevirtual m_146909_ : ()F
    //   1162: f2d
    //   1163: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1166: aload #7
    //   1168: instanceof net/minecraft/world/entity/LivingEntity
    //   1171: ifeq -> 1221
    //   1174: aload #7
    //   1176: checkcast net/minecraft/world/entity/LivingEntity
    //   1179: astore #33
    //   1181: aload #33
    //   1183: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1186: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1189: invokevirtual get : ()Ljava/lang/Object;
    //   1192: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1195: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1198: ifeq -> 1221
    //   1201: aload #33
    //   1203: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1206: invokevirtual get : ()Ljava/lang/Object;
    //   1209: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1212: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1215: ldc2_w -5.0
    //   1218: invokevirtual m_22100_ : (D)V
    //   1221: aload #7
    //   1223: instanceof net/minecraft/world/entity/LivingEntity
    //   1226: ifeq -> 1274
    //   1229: aload #7
    //   1231: checkcast net/minecraft/world/entity/LivingEntity
    //   1234: astore #33
    //   1236: aload #33
    //   1238: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1241: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1244: invokevirtual get : ()Ljava/lang/Object;
    //   1247: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1250: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1253: ifeq -> 1274
    //   1256: aload #33
    //   1258: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1261: invokevirtual get : ()Ljava/lang/Object;
    //   1264: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1267: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1270: dconst_1
    //   1271: invokevirtual m_22100_ : (D)V
    //   1274: aload_0
    //   1275: aload #7
    //   1277: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1280: aload #7
    //   1282: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1285: ldc 'x_power'
    //   1287: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1290: ldc2_w 2.0
    //   1293: dmul
    //   1294: dstore #29
    //   1296: aload #7
    //   1298: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1301: ldc_w 'y_power'
    //   1304: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1307: ldc2_w 2.0
    //   1310: dmul
    //   1311: dstore #25
    //   1313: aload #7
    //   1315: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1318: ldc_w 'z_power'
    //   1321: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1324: ldc2_w 2.0
    //   1327: dmul
    //   1328: dstore #27
    //   1330: aload #7
    //   1332: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1335: ldc 'cnt1'
    //   1337: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1340: ldc2_w 6.0
    //   1343: dcmpl
    //   1344: ifne -> 1361
    //   1347: aload #7
    //   1349: dload #29
    //   1351: dload #25
    //   1353: dload #27
    //   1355: invokestatic execute : (Lnet/minecraft/world/entity/Entity;DDD)V
    //   1358: goto -> 1379
    //   1361: aload #7
    //   1363: new net/minecraft/world/phys/Vec3
    //   1366: dup
    //   1367: dload #29
    //   1369: dload #25
    //   1371: dload #27
    //   1373: invokespecial <init> : (DDD)V
    //   1376: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1379: aload_0
    //   1380: aload #7
    //   1382: invokevirtual m_20185_ : ()D
    //   1385: aload #7
    //   1387: invokevirtual m_20186_ : ()D
    //   1390: aload #7
    //   1392: invokevirtual m_20189_ : ()D
    //   1395: aload #7
    //   1397: dload #29
    //   1399: dload #25
    //   1401: dload #27
    //   1403: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;DDD)V
    //   1406: dload #29
    //   1408: dload #29
    //   1410: dmul
    //   1411: dload #25
    //   1413: dload #25
    //   1415: dmul
    //   1416: dadd
    //   1417: dload #27
    //   1419: dload #27
    //   1421: dmul
    //   1422: dadd
    //   1423: invokestatic sqrt : (D)D
    //   1426: dstore #17
    //   1428: dload #17
    //   1430: dconst_0
    //   1431: dcmpl
    //   1432: ifeq -> 1456
    //   1435: dload #29
    //   1437: dload #17
    //   1439: ddiv
    //   1440: dstore #29
    //   1442: dload #25
    //   1444: dload #17
    //   1446: ddiv
    //   1447: dstore #25
    //   1449: dload #27
    //   1451: dload #17
    //   1453: ddiv
    //   1454: dstore #27
    //   1456: aload #7
    //   1458: invokevirtual m_20185_ : ()D
    //   1461: dstore #13
    //   1463: aload #7
    //   1465: invokevirtual m_20186_ : ()D
    //   1468: dstore #31
    //   1470: aload #7
    //   1472: invokevirtual m_20189_ : ()D
    //   1475: dstore #15
    //   1477: aload #7
    //   1479: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1482: ldc_w 'x_knockback'
    //   1485: aload #7
    //   1487: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1490: ldc 'x_power'
    //   1492: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1495: dconst_1
    //   1496: dmul
    //   1497: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1500: aload #7
    //   1502: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1505: ldc_w 'y_knockback'
    //   1508: aload #7
    //   1510: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1513: ldc_w 'y_power'
    //   1516: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1519: dconst_1
    //   1520: dmul
    //   1521: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1524: aload #7
    //   1526: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1529: ldc_w 'z_knockback'
    //   1532: aload #7
    //   1534: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1537: ldc_w 'z_power'
    //   1540: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1543: dconst_1
    //   1544: dmul
    //   1545: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1548: iconst_0
    //   1549: istore #33
    //   1551: iload #33
    //   1553: dload #17
    //   1555: dconst_1
    //   1556: invokestatic max : (DD)D
    //   1559: d2i
    //   1560: if_icmpge -> 1876
    //   1563: iload #8
    //   1565: ifne -> 1841
    //   1568: aload #7
    //   1570: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1573: ldc 'Damage'
    //   1575: ldc2_w 15.0
    //   1578: dload #23
    //   1580: dmul
    //   1581: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1584: aload #7
    //   1586: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1589: ldc_w 'Range'
    //   1592: ldc2_w 4.0
    //   1595: dload #11
    //   1597: dmul
    //   1598: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1601: aload #7
    //   1603: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1606: ldc_w 'knockback'
    //   1609: dconst_1
    //   1610: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1613: aload #7
    //   1615: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1618: ldc_w 'effect'
    //   1621: ldc2_w 5.0
    //   1624: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1627: aload #7
    //   1629: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1632: ldc 'attack'
    //   1634: iconst_1
    //   1635: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1638: aload_0
    //   1639: dload #13
    //   1641: dload #31
    //   1643: aload #7
    //   1645: invokevirtual m_20206_ : ()F
    //   1648: f2d
    //   1649: ldc2_w 0.5
    //   1652: dmul
    //   1653: dadd
    //   1654: dload #15
    //   1656: aload #7
    //   1658: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1661: new net/minecraft/world/phys/Vec3
    //   1664: dup
    //   1665: dload #13
    //   1667: dload #31
    //   1669: aload #7
    //   1671: invokevirtual m_20206_ : ()F
    //   1674: f2d
    //   1675: ldc2_w 0.5
    //   1678: dmul
    //   1679: dadd
    //   1680: dload #15
    //   1682: invokespecial <init> : (DDD)V
    //   1685: astore #34
    //   1687: aload_0
    //   1688: ldc net/minecraft/world/entity/Entity
    //   1690: new net/minecraft/world/phys/AABB
    //   1693: dup
    //   1694: aload #34
    //   1696: aload #34
    //   1698: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1701: aload #7
    //   1703: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1706: ldc_w 'Range'
    //   1709: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1712: ldc2_w 2.0
    //   1715: ddiv
    //   1716: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1719: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1724: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1729: astore #35
    //   1731: aload #35
    //   1733: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1738: astore #36
    //   1740: aload #36
    //   1742: invokeinterface hasNext : ()Z
    //   1747: ifeq -> 1841
    //   1750: aload #36
    //   1752: invokeinterface next : ()Ljava/lang/Object;
    //   1757: checkcast net/minecraft/world/entity/Entity
    //   1760: astore #37
    //   1762: aload #7
    //   1764: aload #37
    //   1766: if_acmpeq -> 1838
    //   1769: aload #37
    //   1771: instanceof net/minecraft/world/entity/LivingEntity
    //   1774: ifeq -> 1838
    //   1777: aload #37
    //   1779: invokevirtual m_6084_ : ()Z
    //   1782: ifeq -> 1838
    //   1785: aload #37
    //   1787: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1790: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1793: new net/minecraft/resources/ResourceLocation
    //   1796: dup
    //   1797: ldc_w 'forge:ranged_ammo'
    //   1800: invokespecial <init> : (Ljava/lang/String;)V
    //   1803: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1806: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1809: ifne -> 1838
    //   1812: aload_0
    //   1813: aload #7
    //   1815: aload #37
    //   1817: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1820: ifeq -> 1838
    //   1823: iconst_1
    //   1824: istore #8
    //   1826: aload #7
    //   1828: aload #37
    //   1830: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)D
    //   1833: dstore #9
    //   1835: goto -> 1841
    //   1838: goto -> 1740
    //   1841: iload #8
    //   1843: ifeq -> 1849
    //   1846: goto -> 1876
    //   1849: dload #13
    //   1851: dload #29
    //   1853: dadd
    //   1854: dstore #13
    //   1856: dload #31
    //   1858: dload #25
    //   1860: dadd
    //   1861: dstore #31
    //   1863: dload #15
    //   1865: dload #27
    //   1867: dadd
    //   1868: dstore #15
    //   1870: iinc #33, 1
    //   1873: goto -> 1551
    //   1876: aload #7
    //   1878: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1881: ldc_w 'x_knockback'
    //   1884: dconst_0
    //   1885: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1888: aload #7
    //   1890: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1893: ldc_w 'y_knockback'
    //   1896: dconst_0
    //   1897: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1900: aload #7
    //   1902: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1905: ldc_w 'z_knockback'
    //   1908: dconst_0
    //   1909: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1912: aload #7
    //   1914: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1917: ldc 'attack'
    //   1919: iconst_1
    //   1920: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1923: iload #8
    //   1925: ifeq -> 2161
    //   1928: dload #9
    //   1930: invokestatic round : (D)J
    //   1933: lconst_1
    //   1934: lcmp
    //   1935: iflt -> 2158
    //   1938: aload #7
    //   1940: invokevirtual m_20185_ : ()D
    //   1943: dstore #13
    //   1945: aload #7
    //   1947: invokevirtual m_20186_ : ()D
    //   1950: dstore #31
    //   1952: aload #7
    //   1954: invokevirtual m_20189_ : ()D
    //   1957: dstore #15
    //   1959: iconst_0
    //   1960: istore #33
    //   1962: iload #33
    //   1964: dload #9
    //   1966: invokestatic round : (D)J
    //   1969: l2i
    //   1970: if_icmpge -> 2104
    //   1973: iconst_1
    //   1974: istore #8
    //   1976: aload_0
    //   1977: dload #13
    //   1979: dload #29
    //   1981: dadd
    //   1982: dload #31
    //   1984: dload #15
    //   1986: aload #7
    //   1988: invokevirtual m_20206_ : ()F
    //   1991: f2d
    //   1992: aload #7
    //   1994: invokevirtual m_20205_ : ()F
    //   1997: f2d
    //   1998: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2001: ifne -> 2014
    //   2004: iconst_0
    //   2005: istore #8
    //   2007: dload #13
    //   2009: dload #29
    //   2011: dadd
    //   2012: dstore #13
    //   2014: aload_0
    //   2015: dload #13
    //   2017: dload #31
    //   2019: dload #25
    //   2021: dadd
    //   2022: dload #15
    //   2024: aload #7
    //   2026: invokevirtual m_20206_ : ()F
    //   2029: f2d
    //   2030: aload #7
    //   2032: invokevirtual m_20205_ : ()F
    //   2035: f2d
    //   2036: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2039: ifne -> 2052
    //   2042: iconst_0
    //   2043: istore #8
    //   2045: dload #31
    //   2047: dload #25
    //   2049: dadd
    //   2050: dstore #31
    //   2052: aload_0
    //   2053: dload #13
    //   2055: dload #31
    //   2057: dload #15
    //   2059: dload #27
    //   2061: dadd
    //   2062: aload #7
    //   2064: invokevirtual m_20206_ : ()F
    //   2067: f2d
    //   2068: aload #7
    //   2070: invokevirtual m_20205_ : ()F
    //   2073: f2d
    //   2074: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2077: ifne -> 2090
    //   2080: iconst_0
    //   2081: istore #8
    //   2083: dload #15
    //   2085: dload #27
    //   2087: dadd
    //   2088: dstore #15
    //   2090: iload #8
    //   2092: ifeq -> 2098
    //   2095: goto -> 2104
    //   2098: iinc #33, 1
    //   2101: goto -> 1962
    //   2104: aload #7
    //   2106: astore #33
    //   2108: aload #33
    //   2110: dload #13
    //   2112: dload #31
    //   2114: dload #15
    //   2116: invokevirtual m_6021_ : (DDD)V
    //   2119: aload #33
    //   2121: instanceof net/minecraft/server/level/ServerPlayer
    //   2124: ifeq -> 2158
    //   2127: aload #33
    //   2129: checkcast net/minecraft/server/level/ServerPlayer
    //   2132: astore #34
    //   2134: aload #34
    //   2136: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2139: dload #13
    //   2141: dload #31
    //   2143: dload #15
    //   2145: aload #33
    //   2147: invokevirtual m_146908_ : ()F
    //   2150: aload #33
    //   2152: invokevirtual m_146909_ : ()F
    //   2155: invokevirtual m_9774_ : (DDDFF)V
    //   2158: iconst_1
    //   2159: istore #8
    //   2161: iload #8
    //   2163: ifne -> 2183
    //   2166: aload #7
    //   2168: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2171: ldc 'cnt1'
    //   2173: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2176: ldc2_w 12.0
    //   2179: dcmpl
    //   2180: iflt -> 2220
    //   2183: aload #7
    //   2185: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2188: ldc 'cnt1'
    //   2190: ldc2_w 12.0
    //   2193: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2196: aload #7
    //   2198: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2201: ldc 'cnt6'
    //   2203: aload #7
    //   2205: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2208: ldc 'cnt6'
    //   2210: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2213: ldc2_w 1.25
    //   2216: dadd
    //   2217: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2220: aload_0
    //   2221: ldc2_w 36.0
    //   2224: dload #11
    //   2226: dmul
    //   2227: aload #7
    //   2229: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2232: ldc_w 'pitch'
    //   2235: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2238: dconst_1
    //   2239: dload #11
    //   2241: dmul
    //   2242: ldc2_w 2.0
    //   2245: dload #11
    //   2247: dmul
    //   2248: ldc2_w 4.0
    //   2251: aload #7
    //   2253: invokevirtual m_20185_ : ()D
    //   2256: aload #7
    //   2258: invokevirtual m_20185_ : ()D
    //   2261: aload #7
    //   2263: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2266: ldc 'x_power'
    //   2268: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2271: dload #11
    //   2273: dmul
    //   2274: dsub
    //   2275: aload #7
    //   2277: invokevirtual m_20186_ : ()D
    //   2280: aload #7
    //   2282: invokevirtual m_20206_ : ()F
    //   2285: f2d
    //   2286: ldc2_w 0.5
    //   2289: dmul
    //   2290: dadd
    //   2291: aload #7
    //   2293: invokevirtual m_20186_ : ()D
    //   2296: aload #7
    //   2298: invokevirtual m_20206_ : ()F
    //   2301: f2d
    //   2302: ldc2_w 0.5
    //   2305: dmul
    //   2306: dadd
    //   2307: aload #7
    //   2309: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2312: ldc_w 'y_power'
    //   2315: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2318: dload #11
    //   2320: dmul
    //   2321: dsub
    //   2322: aload #7
    //   2324: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2327: ldc_w 'yaw'
    //   2330: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2333: aload #7
    //   2335: invokevirtual m_20189_ : ()D
    //   2338: aload #7
    //   2340: invokevirtual m_20189_ : ()D
    //   2343: aload #7
    //   2345: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2348: ldc_w 'z_power'
    //   2351: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2354: dload #11
    //   2356: dmul
    //   2357: dsub
    //   2358: ldc_w 'minecraft:crit'
    //   2361: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2364: aload #7
    //   2366: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2369: ldc 'cnt1'
    //   2371: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2374: ldc2_w 12.0
    //   2377: dcmpl
    //   2378: iflt -> 2786
    //   2381: aload #7
    //   2383: instanceof net/minecraft/world/entity/LivingEntity
    //   2386: ifeq -> 2428
    //   2389: aload #7
    //   2391: checkcast net/minecraft/world/entity/LivingEntity
    //   2394: astore #33
    //   2396: aload #33
    //   2398: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2401: invokevirtual m_5776_ : ()Z
    //   2404: ifne -> 2428
    //   2407: aload #33
    //   2409: new net/minecraft/world/effect/MobEffectInstance
    //   2412: dup
    //   2413: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   2416: iconst_2
    //   2417: bipush #9
    //   2419: iconst_0
    //   2420: iconst_0
    //   2421: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2424: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2427: pop
    //   2428: aload #7
    //   2430: new net/minecraft/world/phys/Vec3
    //   2433: dup
    //   2434: dconst_0
    //   2435: dconst_0
    //   2436: dconst_0
    //   2437: invokespecial <init> : (DDD)V
    //   2440: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2443: aload #7
    //   2445: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2448: ldc 'cnt1'
    //   2450: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2453: ldc2_w 13.0
    //   2456: dcmpl
    //   2457: ifne -> 2758
    //   2460: aload #7
    //   2462: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2465: ldc 'cnt1'
    //   2467: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2470: dstore #21
    //   2472: aload #7
    //   2474: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2477: ldc_w 'cnt2'
    //   2480: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2483: dstore #19
    //   2485: aload #7
    //   2487: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2490: ldc 'cnt1'
    //   2492: ldc2_w 9.0
    //   2495: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2498: aload #7
    //   2500: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2503: ldc_w 'cnt2'
    //   2506: dconst_0
    //   2507: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2510: aload #7
    //   2512: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2515: ldc_w 'x_knockback'
    //   2518: aload #7
    //   2520: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2523: ldc 'x_power'
    //   2525: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2528: dconst_1
    //   2529: dmul
    //   2530: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2533: aload #7
    //   2535: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2538: ldc_w 'y_knockback'
    //   2541: aload #7
    //   2543: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2546: ldc_w 'y_power'
    //   2549: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2552: dconst_1
    //   2553: dmul
    //   2554: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2557: aload #7
    //   2559: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2562: ldc_w 'z_knockback'
    //   2565: aload #7
    //   2567: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2570: ldc_w 'z_power'
    //   2573: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2576: dconst_1
    //   2577: dmul
    //   2578: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2581: aload #7
    //   2583: instanceof net/minecraft/world/entity/LivingEntity
    //   2586: ifeq -> 2634
    //   2589: aload #7
    //   2591: checkcast net/minecraft/world/entity/LivingEntity
    //   2594: astore #33
    //   2596: aload #33
    //   2598: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2601: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2604: invokevirtual get : ()Ljava/lang/Object;
    //   2607: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2610: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2613: ifeq -> 2634
    //   2616: aload #33
    //   2618: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2621: invokevirtual get : ()Ljava/lang/Object;
    //   2624: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2627: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2630: dconst_1
    //   2631: invokevirtual m_22100_ : (D)V
    //   2634: aload_0
    //   2635: dload_1
    //   2636: dload_3
    //   2637: dload #5
    //   2639: aload #7
    //   2641: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2644: aload #7
    //   2646: instanceof net/minecraft/world/entity/LivingEntity
    //   2649: ifeq -> 2697
    //   2652: aload #7
    //   2654: checkcast net/minecraft/world/entity/LivingEntity
    //   2657: astore #33
    //   2659: aload #33
    //   2661: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2664: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2667: invokevirtual get : ()Ljava/lang/Object;
    //   2670: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2673: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2676: ifeq -> 2697
    //   2679: aload #33
    //   2681: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2684: invokevirtual get : ()Ljava/lang/Object;
    //   2687: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2690: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2693: dconst_0
    //   2694: invokevirtual m_22100_ : (D)V
    //   2697: aload #7
    //   2699: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2702: ldc 'cnt1'
    //   2704: dload #21
    //   2706: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2709: aload #7
    //   2711: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2714: ldc_w 'cnt2'
    //   2717: dload #19
    //   2719: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2722: aload #7
    //   2724: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2727: ldc_w 'x_knockback'
    //   2730: dconst_0
    //   2731: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2734: aload #7
    //   2736: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2739: ldc_w 'y_knockback'
    //   2742: dconst_0
    //   2743: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2746: aload #7
    //   2748: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2751: ldc_w 'z_knockback'
    //   2754: dconst_0
    //   2755: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2758: aload #7
    //   2760: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2763: ldc 'cnt1'
    //   2765: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2768: ldc2_w 20.0
    //   2771: dcmpl
    //   2772: ifle -> 2786
    //   2775: aload #7
    //   2777: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2780: ldc 'skill'
    //   2782: dconst_0
    //   2783: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2786: aload #7
    //   2788: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2791: ldc 'attack'
    //   2793: iconst_1
    //   2794: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2797: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #28	-> 0
    //   #29	-> 5
    //   #30	-> 6
    //   #31	-> 9
    //   #32	-> 12
    //   #33	-> 15
    //   #34	-> 18
    //   #35	-> 21
    //   #36	-> 24
    //   #37	-> 27
    //   #38	-> 30
    //   #39	-> 33
    //   #40	-> 36
    //   #41	-> 39
    //   #42	-> 42
    //   #43	-> 45
    //   #44	-> 63
    //   #45	-> 70
    //   #46	-> 92
    //   #47	-> 109
    //   #48	-> 135
    //   #49	-> 171
    //   #50	-> 197
    //   #51	-> 217
    //   #52	-> 251
    //   #53	-> 281
    //   #54	-> 292
    //   #55	-> 304
    //   #56	-> 341
    //   #57	-> 378
    //   #58	-> 413
    //   #59	-> 450
    //   #62	-> 461
    //   #63	-> 478
    //   #66	-> 489
    //   #67	-> 511
    //   #69	-> 537
    //   #70	-> 554
    //   #71	-> 578
    //   #73	-> 586
    //   #74	-> 617
    //   #78	-> 638
    //   #81	-> 641
    //   #82	-> 654
    //   #83	-> 669
    //   #84	-> 680
    //   #85	-> 701
    //   #88	-> 718
    //   #89	-> 735
    //   #91	-> 747
    //   #94	-> 757
    //   #95	-> 774
    //   #96	-> 791
    //   #97	-> 808
    //   #98	-> 821
    //   #99	-> 870
    //   #100	-> 891
    //   #101	-> 906
    //   #102	-> 936
    //   #103	-> 963
    //   #104	-> 1023
    //   #102	-> 1052
    //   #106	-> 1055
    //   #107	-> 1080
    //   #108	-> 1106
    //   #109	-> 1132
    //   #110	-> 1149
    //   #111	-> 1166
    //   #112	-> 1201
    //   #113	-> 1221
    //   #114	-> 1256
    //   #115	-> 1274
    //   #117	-> 1280
    //   #118	-> 1296
    //   #119	-> 1313
    //   #120	-> 1330
    //   #121	-> 1347
    //   #123	-> 1361
    //   #125	-> 1379
    //   #126	-> 1406
    //   #127	-> 1428
    //   #128	-> 1435
    //   #129	-> 1442
    //   #130	-> 1449
    //   #132	-> 1456
    //   #133	-> 1463
    //   #134	-> 1470
    //   #135	-> 1477
    //   #136	-> 1500
    //   #137	-> 1524
    //   #138	-> 1548
    //   #139	-> 1563
    //   #140	-> 1568
    //   #141	-> 1584
    //   #142	-> 1601
    //   #143	-> 1613
    //   #144	-> 1627
    //   #145	-> 1638
    //   #147	-> 1661
    //   #148	-> 1687
    //   #149	-> 1731
    //   #150	-> 1762
    //   #151	-> 1769
    //   #152	-> 1777
    //   #153	-> 1812
    //   #154	-> 1823
    //   #155	-> 1826
    //   #156	-> 1835
    //   #161	-> 1838
    //   #164	-> 1841
    //   #165	-> 1846
    //   #167	-> 1849
    //   #168	-> 1856
    //   #169	-> 1863
    //   #138	-> 1870
    //   #171	-> 1876
    //   #172	-> 1888
    //   #173	-> 1900
    //   #174	-> 1912
    //   #175	-> 1923
    //   #176	-> 1928
    //   #177	-> 1938
    //   #178	-> 1945
    //   #179	-> 1952
    //   #180	-> 1959
    //   #181	-> 1973
    //   #182	-> 1976
    //   #183	-> 2004
    //   #184	-> 2007
    //   #186	-> 2014
    //   #187	-> 2042
    //   #188	-> 2045
    //   #190	-> 2052
    //   #191	-> 2080
    //   #192	-> 2083
    //   #194	-> 2090
    //   #195	-> 2095
    //   #180	-> 2098
    //   #199	-> 2104
    //   #200	-> 2108
    //   #201	-> 2119
    //   #202	-> 2134
    //   #205	-> 2158
    //   #207	-> 2161
    //   #208	-> 2183
    //   #209	-> 2196
    //   #211	-> 2220
    //   #212	-> 2277
    //   #213	-> 2340
    //   #211	-> 2361
    //   #215	-> 2364
    //   #216	-> 2381
    //   #217	-> 2407
    //   #218	-> 2428
    //   #219	-> 2443
    //   #220	-> 2460
    //   #221	-> 2472
    //   #222	-> 2485
    //   #223	-> 2498
    //   #224	-> 2510
    //   #225	-> 2533
    //   #226	-> 2557
    //   #228	-> 2581
    //   #229	-> 2616
    //   #230	-> 2634
    //   #231	-> 2644
    //   #232	-> 2679
    //   #234	-> 2697
    //   #235	-> 2709
    //   #236	-> 2722
    //   #237	-> 2734
    //   #238	-> 2746
    //   #240	-> 2758
    //   #241	-> 2775
    //   #245	-> 2786
    //   #246	-> 2797
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   124	47	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   186	31	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   266	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   319	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   356	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   393	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   428	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   617	21	33	_setval	D
    //   693	25	33	_level	Lnet/minecraft/world/level/Level;
    //   821	49	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   883	23	33	_level	Lnet/minecraft/world/level/Level;
    //   921	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   951	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   978	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1005	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1038	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1181	40	33	_livingEntity63	Lnet/minecraft/world/entity/LivingEntity;
    //   1236	38	33	_livingEntity64	Lnet/minecraft/world/entity/LivingEntity;
    //   1762	76	37	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1687	154	34	_center	Lnet/minecraft/world/phys/Vec3;
    //   1731	110	35	_entfound	Ljava/util/List;
    //   1551	325	33	index0	I
    //   1962	142	33	index1	I
    //   2134	24	34	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2108	50	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   2396	32	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2596	38	33	_livingEntity140	Lnet/minecraft/world/entity/LivingEntity;
    //   2659	38	33	_livingEntity141	Lnet/minecraft/world/entity/LivingEntity;
    //   0	2798	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2798	1	x	D
    //   0	2798	3	y	D
    //   0	2798	5	z	D
    //   0	2798	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2789	8	logic_a	Z
    //   12	2786	9	distance	D
    //   15	2783	11	range	D
    //   18	2780	13	x_pos	D
    //   21	2777	15	z_pos	D
    //   24	2774	17	dis	D
    //   27	2771	19	old_cnt2	D
    //   30	2768	21	old_cnt1	D
    //   33	2765	23	CNT6	D
    //   36	2762	25	y_power	D
    //   39	2759	27	z_power	D
    //   42	2756	29	x_power	D
    //   45	2753	31	y_pos	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1731	110	35	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LariatProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */