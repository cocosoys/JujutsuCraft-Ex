package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueOgi1Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: dconst_0
    //   13: dstore #10
    //   15: dconst_0
    //   16: dstore #12
    //   18: dconst_0
    //   19: dstore #14
    //   21: dconst_0
    //   22: dstore #16
    //   24: dconst_0
    //   25: dstore #18
    //   27: dconst_0
    //   28: dstore #20
    //   30: dconst_0
    //   31: dstore #22
    //   33: dconst_0
    //   34: dstore #24
    //   36: dconst_0
    //   37: dstore #26
    //   39: dconst_0
    //   40: dstore #28
    //   42: dconst_0
    //   43: dstore #30
    //   45: dconst_0
    //   46: dstore #32
    //   48: dconst_0
    //   49: dstore #34
    //   51: dconst_0
    //   52: dstore #36
    //   54: dconst_0
    //   55: dstore #38
    //   57: dconst_0
    //   58: dstore #40
    //   60: aload #7
    //   62: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   65: ldc 'cnt1'
    //   67: aload #7
    //   69: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   72: ldc 'cnt1'
    //   74: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   77: dconst_1
    //   78: dadd
    //   79: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   82: dconst_1
    //   83: aload #7
    //   85: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   88: ldc 'cnt6'
    //   90: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   93: ldc2_w 0.1
    //   96: dmul
    //   97: dadd
    //   98: dstore #38
    //   100: aload #7
    //   102: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   105: dconst_1
    //   106: aload #7
    //   108: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   111: ldc 'cnt10'
    //   113: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   116: dadd
    //   117: dmul
    //   118: dstore #40
    //   120: aload #7
    //   122: instanceof net/minecraft/world/entity/LivingEntity
    //   125: ifeq -> 182
    //   128: aload #7
    //   130: checkcast net/minecraft/world/entity/LivingEntity
    //   133: astore #42
    //   135: aload #42
    //   137: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   140: invokevirtual m_5776_ : ()Z
    //   143: ifne -> 182
    //   146: aload #42
    //   148: new net/minecraft/world/effect/MobEffectInstance
    //   151: dup
    //   152: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   155: invokevirtual get : ()Ljava/lang/Object;
    //   158: checkcast net/minecraft/world/effect/MobEffect
    //   161: aload #7
    //   163: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   166: ldc 'COOLDOWN_TICKS'
    //   168: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   171: d2i
    //   172: iconst_0
    //   173: iconst_0
    //   174: iconst_0
    //   175: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   178: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   181: pop
    //   182: aload #7
    //   184: fconst_0
    //   185: putfield f_19789_ : F
    //   188: aload #7
    //   190: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   193: ldc 'cnt3'
    //   195: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   198: dconst_0
    //   199: dcmpl
    //   200: ifne -> 1794
    //   203: aload #7
    //   205: invokevirtual m_20185_ : ()D
    //   208: dstore #16
    //   210: aload #7
    //   212: invokevirtual m_20186_ : ()D
    //   215: aload #7
    //   217: invokevirtual m_20206_ : ()F
    //   220: f2d
    //   221: ldc2_w 0.5
    //   224: dmul
    //   225: dadd
    //   226: dstore #18
    //   228: aload #7
    //   230: invokevirtual m_20189_ : ()D
    //   233: dstore #20
    //   235: aload #7
    //   237: instanceof net/minecraft/world/entity/LivingEntity
    //   240: ifeq -> 282
    //   243: aload #7
    //   245: checkcast net/minecraft/world/entity/LivingEntity
    //   248: astore #42
    //   250: aload #42
    //   252: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   255: invokevirtual m_5776_ : ()Z
    //   258: ifne -> 282
    //   261: aload #42
    //   263: new net/minecraft/world/effect/MobEffectInstance
    //   266: dup
    //   267: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   270: bipush #8
    //   272: iconst_4
    //   273: iconst_0
    //   274: iconst_0
    //   275: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   278: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   281: pop
    //   282: aload #7
    //   284: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   287: ldc 'cnt1'
    //   289: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   292: ldc2_w 9.0
    //   295: dcmpl
    //   296: iflt -> 939
    //   299: aload #7
    //   301: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   304: ldc 'cnt1'
    //   306: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   309: ldc2_w 10.0
    //   312: dcmpg
    //   313: ifgt -> 939
    //   316: aload #7
    //   318: instanceof net/minecraft/world/entity/Mob
    //   321: ifeq -> 339
    //   324: aload #7
    //   326: checkcast net/minecraft/world/entity/Mob
    //   329: astore #42
    //   331: aload #42
    //   333: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   336: goto -> 340
    //   339: aconst_null
    //   340: instanceof net/minecraft/world/entity/LivingEntity
    //   343: ifeq -> 554
    //   346: aload #7
    //   348: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   351: ldc 'PRESS_Z'
    //   353: iconst_0
    //   354: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   357: aload #7
    //   359: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   362: ldc2_w 12.0
    //   365: dcmpl
    //   366: ifle -> 526
    //   369: aload #7
    //   371: instanceof net/minecraft/world/entity/Mob
    //   374: ifeq -> 392
    //   377: aload #7
    //   379: checkcast net/minecraft/world/entity/Mob
    //   382: astore #43
    //   384: aload #43
    //   386: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   389: goto -> 393
    //   392: aconst_null
    //   393: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   396: ldc 'skill'
    //   398: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   401: dconst_0
    //   402: dcmpl
    //   403: ifeq -> 515
    //   406: aload #7
    //   408: instanceof net/minecraft/world/entity/Mob
    //   411: ifeq -> 429
    //   414: aload #7
    //   416: checkcast net/minecraft/world/entity/Mob
    //   419: astore #44
    //   421: aload #44
    //   423: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   426: goto -> 430
    //   429: aconst_null
    //   430: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   433: ldc 'skill'
    //   435: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   438: dconst_0
    //   439: dcmpl
    //   440: ifeq -> 478
    //   443: aload #7
    //   445: instanceof net/minecraft/world/entity/Mob
    //   448: ifeq -> 466
    //   451: aload #7
    //   453: checkcast net/minecraft/world/entity/Mob
    //   456: astore #45
    //   458: aload #45
    //   460: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   463: goto -> 467
    //   466: aconst_null
    //   467: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   470: ldc 'attack'
    //   472: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   475: ifne -> 515
    //   478: aload #7
    //   480: instanceof net/minecraft/world/entity/Mob
    //   483: ifeq -> 501
    //   486: aload #7
    //   488: checkcast net/minecraft/world/entity/Mob
    //   491: astore #46
    //   493: aload #46
    //   495: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   498: goto -> 502
    //   501: aconst_null
    //   502: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   505: ldc 'Damage'
    //   507: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   510: dconst_0
    //   511: dcmpl
    //   512: ifne -> 526
    //   515: aload #7
    //   517: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   520: ldc 'PRESS_Z'
    //   522: iconst_1
    //   523: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   526: aload #7
    //   528: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   531: ldc 'cnt6'
    //   533: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   536: ldc2_w 5.0
    //   539: dcmpl
    //   540: iflt -> 554
    //   543: aload #7
    //   545: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   548: ldc 'PRESS_Z'
    //   550: iconst_0
    //   551: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   554: aload #7
    //   556: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   559: ldc 'PRESS_Z'
    //   561: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   564: ifeq -> 593
    //   567: aload #7
    //   569: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   572: ldc 'cnt1'
    //   574: aload #7
    //   576: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   579: ldc 'cnt1'
    //   581: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   584: ldc2_w 9.0
    //   587: invokestatic min : (DD)D
    //   590: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   593: aload #7
    //   595: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   598: ldc 'cnt6'
    //   600: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   603: ldc2_w 5.0
    //   606: dcmpg
    //   607: ifge -> 697
    //   610: aload #7
    //   612: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   615: ldc 'cnt6'
    //   617: aload #7
    //   619: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   622: ldc 'cnt6'
    //   624: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   627: ldc2_w 0.1
    //   630: dadd
    //   631: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   634: aload #7
    //   636: instanceof net/minecraft/world/entity/player/Player
    //   639: ifeq -> 822
    //   642: aload #7
    //   644: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   647: aconst_null
    //   648: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   651: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   654: dup
    //   655: invokespecial <init> : ()V
    //   658: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   661: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   664: getfield PlayerCursePowerChange : D
    //   667: ldc2_w 2.0
    //   670: dsub
    //   671: dstore #42
    //   673: aload #7
    //   675: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   678: aconst_null
    //   679: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   682: dload #42
    //   684: aload #7
    //   686: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   691: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   694: goto -> 822
    //   697: aload #7
    //   699: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   702: ldc 'cnt6'
    //   704: ldc2_w 5.0
    //   707: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   710: aload #7
    //   712: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   715: ldc 'cnt7'
    //   717: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   720: dconst_0
    //   721: dcmpl
    //   722: ifne -> 822
    //   725: aload #7
    //   727: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   730: ldc 'cnt7'
    //   732: dconst_1
    //   733: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   736: aload_0
    //   737: instanceof net/minecraft/world/level/Level
    //   740: ifeq -> 774
    //   743: aload_0
    //   744: checkcast net/minecraft/world/level/Level
    //   747: astore #42
    //   749: aload #42
    //   751: invokevirtual m_5776_ : ()Z
    //   754: ifne -> 774
    //   757: aload #42
    //   759: aconst_null
    //   760: dload #16
    //   762: dload #18
    //   764: dload #20
    //   766: fconst_0
    //   767: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   770: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   773: pop
    //   774: aload_0
    //   775: instanceof net/minecraft/server/level/ServerLevel
    //   778: ifeq -> 822
    //   781: aload_0
    //   782: checkcast net/minecraft/server/level/ServerLevel
    //   785: astore #42
    //   787: aload #42
    //   789: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   792: invokevirtual get : ()Ljava/lang/Object;
    //   795: checkcast net/minecraft/core/particles/SimpleParticleType
    //   798: dload #16
    //   800: dload #18
    //   802: dload #20
    //   804: bipush #20
    //   806: ldc2_w 0.5
    //   809: ldc2_w 0.5
    //   812: ldc2_w 0.5
    //   815: ldc2_w 0.5
    //   818: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   821: pop
    //   822: aload #7
    //   824: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   827: ldc 'cnt6'
    //   829: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   832: ldc2_w 5.0
    //   835: dcmpl
    //   836: iflt -> 939
    //   839: aload_0
    //   840: instanceof net/minecraft/server/level/ServerLevel
    //   843: ifeq -> 889
    //   846: aload_0
    //   847: checkcast net/minecraft/server/level/ServerLevel
    //   850: astore #42
    //   852: aload #42
    //   854: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   857: invokevirtual get : ()Ljava/lang/Object;
    //   860: checkcast net/minecraft/core/particles/SimpleParticleType
    //   863: dload #16
    //   865: aload #7
    //   867: invokevirtual m_20186_ : ()D
    //   870: dload #20
    //   872: iconst_5
    //   873: ldc2_w 0.25
    //   876: ldc2_w 0.1
    //   879: ldc2_w 0.25
    //   882: ldc2_w 0.5
    //   885: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   888: pop
    //   889: aload_0
    //   890: instanceof net/minecraft/server/level/ServerLevel
    //   893: ifeq -> 939
    //   896: aload_0
    //   897: checkcast net/minecraft/server/level/ServerLevel
    //   900: astore #42
    //   902: aload #42
    //   904: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   907: invokevirtual get : ()Ljava/lang/Object;
    //   910: checkcast net/minecraft/core/particles/SimpleParticleType
    //   913: dload #16
    //   915: aload #7
    //   917: invokevirtual m_20186_ : ()D
    //   920: dload #20
    //   922: iconst_2
    //   923: ldc2_w 0.25
    //   926: ldc2_w 0.1
    //   929: ldc2_w 0.25
    //   932: ldc2_w 0.5
    //   935: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   938: pop
    //   939: aload_0
    //   940: instanceof net/minecraft/server/level/ServerLevel
    //   943: ifeq -> 992
    //   946: aload_0
    //   947: checkcast net/minecraft/server/level/ServerLevel
    //   950: astore #42
    //   952: aload #42
    //   954: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   957: invokevirtual get : ()Ljava/lang/Object;
    //   960: checkcast net/minecraft/core/particles/SimpleParticleType
    //   963: dload #16
    //   965: aload #7
    //   967: invokevirtual m_20186_ : ()D
    //   970: dload #20
    //   972: iconst_5
    //   973: ldc2_w 0.25
    //   976: ldc2_w 0.25
    //   979: ldc2_w 0.25
    //   982: dload #38
    //   984: ldc2_w 0.1
    //   987: dmul
    //   988: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   991: pop
    //   992: aload #7
    //   994: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   997: ldc 'cnt1'
    //   999: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1002: ldc2_w 10.0
    //   1005: dcmpl
    //   1006: iflt -> 2600
    //   1009: aload #7
    //   1011: instanceof net/minecraft/world/entity/LivingEntity
    //   1014: ifeq -> 1033
    //   1017: aload #7
    //   1019: checkcast net/minecraft/world/entity/LivingEntity
    //   1022: astore #42
    //   1024: aload #42
    //   1026: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1029: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1032: pop
    //   1033: aload_0
    //   1034: aload #7
    //   1036: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   1039: ifeq -> 1763
    //   1042: aload #7
    //   1044: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1047: ldc 'cnt1'
    //   1049: dconst_0
    //   1050: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1053: aload #7
    //   1055: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1058: ldc 'cnt3'
    //   1060: dconst_1
    //   1061: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1064: aload #7
    //   1066: instanceof net/minecraft/world/entity/Mob
    //   1069: ifeq -> 1087
    //   1072: aload #7
    //   1074: checkcast net/minecraft/world/entity/Mob
    //   1077: astore #42
    //   1079: aload #42
    //   1081: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1084: goto -> 1088
    //   1087: aconst_null
    //   1088: instanceof net/minecraft/world/entity/LivingEntity
    //   1091: ifeq -> 1225
    //   1094: aload #7
    //   1096: instanceof net/minecraft/world/entity/Mob
    //   1099: ifeq -> 1117
    //   1102: aload #7
    //   1104: checkcast net/minecraft/world/entity/Mob
    //   1107: astore #43
    //   1109: aload #43
    //   1111: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1114: goto -> 1118
    //   1117: aconst_null
    //   1118: invokevirtual m_20185_ : ()D
    //   1121: dstore #16
    //   1123: aload #7
    //   1125: instanceof net/minecraft/world/entity/Mob
    //   1128: ifeq -> 1146
    //   1131: aload #7
    //   1133: checkcast net/minecraft/world/entity/Mob
    //   1136: astore #44
    //   1138: aload #44
    //   1140: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1143: goto -> 1147
    //   1146: aconst_null
    //   1147: invokevirtual m_20186_ : ()D
    //   1150: aload #7
    //   1152: instanceof net/minecraft/world/entity/Mob
    //   1155: ifeq -> 1173
    //   1158: aload #7
    //   1160: checkcast net/minecraft/world/entity/Mob
    //   1163: astore #43
    //   1165: aload #43
    //   1167: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1170: goto -> 1174
    //   1173: aconst_null
    //   1174: invokevirtual m_20206_ : ()F
    //   1177: f2d
    //   1178: ldc2_w 0.5
    //   1181: dmul
    //   1182: dadd
    //   1183: dstore #18
    //   1185: aload #7
    //   1187: instanceof net/minecraft/world/entity/Mob
    //   1190: ifeq -> 1208
    //   1193: aload #7
    //   1195: checkcast net/minecraft/world/entity/Mob
    //   1198: astore #43
    //   1200: aload #43
    //   1202: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1205: goto -> 1209
    //   1208: aconst_null
    //   1209: invokevirtual m_20189_ : ()D
    //   1212: dstore #20
    //   1214: dload #16
    //   1216: dload #18
    //   1218: dload #20
    //   1220: aload #7
    //   1222: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1225: aload #7
    //   1227: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1230: ldc 'x_power'
    //   1232: aload #7
    //   1234: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1237: getfield f_82479_ : D
    //   1240: ldc2_w 3.0
    //   1243: dmul
    //   1244: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1247: aload #7
    //   1249: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1252: ldc_w 'y_power'
    //   1255: aload #7
    //   1257: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1260: getfield f_82480_ : D
    //   1263: ldc2_w 3.0
    //   1266: dmul
    //   1267: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1270: aload #7
    //   1272: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1275: ldc_w 'z_power'
    //   1278: aload #7
    //   1280: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1283: getfield f_82481_ : D
    //   1286: ldc2_w 3.0
    //   1289: dmul
    //   1290: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1293: aload #7
    //   1295: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1298: aload_0
    //   1299: instanceof net/minecraft/world/level/Level
    //   1302: ifeq -> 1334
    //   1305: aload_0
    //   1306: checkcast net/minecraft/world/level/Level
    //   1309: astore #42
    //   1311: aload #42
    //   1313: invokevirtual m_5776_ : ()Z
    //   1316: ifne -> 1334
    //   1319: aload #42
    //   1321: aconst_null
    //   1322: dload_1
    //   1323: dload_3
    //   1324: dload #5
    //   1326: fconst_0
    //   1327: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1330: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1333: pop
    //   1334: aload_0
    //   1335: instanceof net/minecraft/world/level/Level
    //   1338: ifeq -> 1437
    //   1341: aload_0
    //   1342: checkcast net/minecraft/world/level/Level
    //   1345: astore #42
    //   1347: aload #42
    //   1349: invokevirtual m_5776_ : ()Z
    //   1352: ifne -> 1399
    //   1355: aload #42
    //   1357: aconst_null
    //   1358: dload_1
    //   1359: dload_3
    //   1360: dload #5
    //   1362: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1365: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1368: new net/minecraft/resources/ResourceLocation
    //   1371: dup
    //   1372: ldc_w 'block.end_gateway.spawn'
    //   1375: invokespecial <init> : (Ljava/lang/String;)V
    //   1378: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1383: checkcast net/minecraft/sounds/SoundEvent
    //   1386: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1389: fconst_1
    //   1390: ldc_w 0.5
    //   1393: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1396: goto -> 1437
    //   1399: aload #42
    //   1401: dload_1
    //   1402: dload_3
    //   1403: dload #5
    //   1405: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1408: new net/minecraft/resources/ResourceLocation
    //   1411: dup
    //   1412: ldc_w 'block.end_gateway.spawn'
    //   1415: invokespecial <init> : (Ljava/lang/String;)V
    //   1418: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1423: checkcast net/minecraft/sounds/SoundEvent
    //   1426: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1429: fconst_1
    //   1430: ldc_w 0.5
    //   1433: iconst_0
    //   1434: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1437: aload_0
    //   1438: instanceof net/minecraft/server/level/ServerLevel
    //   1441: ifeq -> 1491
    //   1444: aload_0
    //   1445: checkcast net/minecraft/server/level/ServerLevel
    //   1448: astore #42
    //   1450: aload #42
    //   1452: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1455: invokevirtual get : ()Ljava/lang/Object;
    //   1458: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1461: dload_1
    //   1462: dload_3
    //   1463: dload #5
    //   1465: dload #38
    //   1467: ldc2_w 10.0
    //   1470: dmul
    //   1471: d2i
    //   1472: ldc2_w 0.1
    //   1475: ldc2_w 0.1
    //   1478: ldc2_w 0.1
    //   1481: dload #38
    //   1483: ldc2_w 0.25
    //   1486: dmul
    //   1487: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1490: pop
    //   1491: aload #7
    //   1493: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1496: ldc 'cnt6'
    //   1498: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1501: ldc2_w 2.5
    //   1504: dcmpl
    //   1505: iflt -> 1610
    //   1508: aload_0
    //   1509: instanceof net/minecraft/server/level/ServerLevel
    //   1512: ifeq -> 1562
    //   1515: aload_0
    //   1516: checkcast net/minecraft/server/level/ServerLevel
    //   1519: astore #42
    //   1521: aload #42
    //   1523: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1526: invokevirtual get : ()Ljava/lang/Object;
    //   1529: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1532: dload_1
    //   1533: dload_3
    //   1534: dload #5
    //   1536: dload #38
    //   1538: ldc2_w 10.0
    //   1541: dmul
    //   1542: d2i
    //   1543: ldc2_w 0.1
    //   1546: ldc2_w 0.1
    //   1549: ldc2_w 0.1
    //   1552: dload #38
    //   1554: ldc2_w 0.25
    //   1557: dmul
    //   1558: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1561: pop
    //   1562: aload_0
    //   1563: instanceof net/minecraft/server/level/ServerLevel
    //   1566: ifeq -> 1610
    //   1569: aload_0
    //   1570: checkcast net/minecraft/server/level/ServerLevel
    //   1573: astore #42
    //   1575: aload #42
    //   1577: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1580: dload_1
    //   1581: dload_3
    //   1582: dload #5
    //   1584: dload #38
    //   1586: ldc2_w 10.0
    //   1589: dmul
    //   1590: d2i
    //   1591: ldc2_w 0.1
    //   1594: ldc2_w 0.1
    //   1597: ldc2_w 0.1
    //   1600: dload #38
    //   1602: ldc2_w 0.25
    //   1605: dmul
    //   1606: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1609: pop
    //   1610: aload #7
    //   1612: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1615: ldc_w 'x_pos'
    //   1618: dload_1
    //   1619: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1622: aload #7
    //   1624: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1627: ldc_w 'y_pos'
    //   1630: dload_3
    //   1631: ldc2_w 0.1
    //   1634: dadd
    //   1635: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1638: aload #7
    //   1640: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1643: ldc_w 'z_pos'
    //   1646: dload #5
    //   1648: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1651: aload #7
    //   1653: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1656: ldc_w 'old_x'
    //   1659: dload_1
    //   1660: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1663: aload #7
    //   1665: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1668: ldc_w 'old_y'
    //   1671: dload_3
    //   1672: aload #7
    //   1674: invokevirtual m_20206_ : ()F
    //   1677: f2d
    //   1678: ldc2_w 0.5
    //   1681: dmul
    //   1682: dadd
    //   1683: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1686: aload #7
    //   1688: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1691: ldc_w 'old_z'
    //   1694: dload #5
    //   1696: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1699: aload #7
    //   1701: instanceof net/minecraft/world/entity/LivingEntity
    //   1704: ifeq -> 1754
    //   1707: aload #7
    //   1709: checkcast net/minecraft/world/entity/LivingEntity
    //   1712: astore #42
    //   1714: aload #42
    //   1716: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1719: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1722: invokevirtual get : ()Ljava/lang/Object;
    //   1725: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1728: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1731: ifeq -> 1754
    //   1734: aload #42
    //   1736: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1739: invokevirtual get : ()Ljava/lang/Object;
    //   1742: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1745: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1748: ldc2_w -5.0
    //   1751: invokevirtual m_22100_ : (D)V
    //   1754: aload_0
    //   1755: aload #7
    //   1757: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1760: goto -> 2600
    //   1763: aload #7
    //   1765: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1768: ldc 'cnt1'
    //   1770: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1773: ldc2_w 120.0
    //   1776: dcmpl
    //   1777: iflt -> 2600
    //   1780: aload #7
    //   1782: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1785: ldc 'skill'
    //   1787: dconst_0
    //   1788: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1791: goto -> 2600
    //   1794: aload #7
    //   1796: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1799: ldc 'cnt1'
    //   1801: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1804: ldc2_w 6.0
    //   1807: dcmpl
    //   1808: iflt -> 1904
    //   1811: aload #7
    //   1813: new net/minecraft/world/phys/Vec3
    //   1816: dup
    //   1817: dconst_0
    //   1818: dconst_0
    //   1819: dconst_0
    //   1820: invokespecial <init> : (DDD)V
    //   1823: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1826: aload #7
    //   1828: instanceof net/minecraft/world/entity/LivingEntity
    //   1831: ifeq -> 1873
    //   1834: aload #7
    //   1836: checkcast net/minecraft/world/entity/LivingEntity
    //   1839: astore #42
    //   1841: aload #42
    //   1843: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1846: invokevirtual m_5776_ : ()Z
    //   1849: ifne -> 1873
    //   1852: aload #42
    //   1854: new net/minecraft/world/effect/MobEffectInstance
    //   1857: dup
    //   1858: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1861: iconst_5
    //   1862: bipush #9
    //   1864: iconst_0
    //   1865: iconst_0
    //   1866: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1869: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1872: pop
    //   1873: aload #7
    //   1875: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1878: ldc 'cnt1'
    //   1880: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1883: ldc2_w 10.0
    //   1886: dcmpl
    //   1887: iflt -> 2600
    //   1890: aload #7
    //   1892: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1895: ldc 'skill'
    //   1897: dconst_0
    //   1898: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1901: goto -> 2600
    //   1904: aload #7
    //   1906: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1909: ldc 'cnt1'
    //   1911: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1914: ldc2_w 4.0
    //   1917: dcmpg
    //   1918: ifgt -> 1986
    //   1921: aload #7
    //   1923: new net/minecraft/world/phys/Vec3
    //   1926: dup
    //   1927: aload #7
    //   1929: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1932: ldc 'x_power'
    //   1934: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1937: ldc2_w 1.2
    //   1940: dmul
    //   1941: dload #38
    //   1943: dmul
    //   1944: aload #7
    //   1946: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1949: ldc_w 'y_power'
    //   1952: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1955: ldc2_w 1.2
    //   1958: dmul
    //   1959: dload #38
    //   1961: dmul
    //   1962: aload #7
    //   1964: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1967: ldc_w 'z_power'
    //   1970: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1973: ldc2_w 1.2
    //   1976: dmul
    //   1977: dload #38
    //   1979: dmul
    //   1980: invokespecial <init> : (DDD)V
    //   1983: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1986: aload #7
    //   1988: invokevirtual m_146908_ : ()F
    //   1991: ldc_w 90.0
    //   1994: fadd
    //   1995: f2d
    //   1996: invokestatic toRadians : (D)D
    //   1999: dstore #28
    //   2001: dload_1
    //   2002: aload #7
    //   2004: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2007: ldc_w 'old_x'
    //   2010: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2013: dsub
    //   2014: dstore #16
    //   2016: dload_3
    //   2017: aload #7
    //   2019: invokevirtual m_20206_ : ()F
    //   2022: f2d
    //   2023: ldc2_w 0.5
    //   2026: dmul
    //   2027: dadd
    //   2028: aload #7
    //   2030: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2033: ldc_w 'old_y'
    //   2036: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2039: dsub
    //   2040: dstore #18
    //   2042: dload #5
    //   2044: aload #7
    //   2046: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2049: ldc_w 'old_z'
    //   2052: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2055: dsub
    //   2056: dstore #20
    //   2058: dload #16
    //   2060: dload #16
    //   2062: dmul
    //   2063: dload #18
    //   2065: dload #18
    //   2067: dmul
    //   2068: dadd
    //   2069: dload #20
    //   2071: dload #20
    //   2073: dmul
    //   2074: dadd
    //   2075: invokestatic sqrt : (D)D
    //   2078: dstore #10
    //   2080: dload #10
    //   2082: dconst_0
    //   2083: dcmpl
    //   2084: ifeq -> 2147
    //   2087: aload #7
    //   2089: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2092: ldc_w 'x_pos'
    //   2095: dload #16
    //   2097: dload #10
    //   2099: ldc2_w 5.0
    //   2102: dmul
    //   2103: ddiv
    //   2104: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2107: aload #7
    //   2109: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2112: ldc_w 'y_pos'
    //   2115: dload #18
    //   2117: dload #10
    //   2119: ldc2_w 5.0
    //   2122: dmul
    //   2123: ddiv
    //   2124: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2127: aload #7
    //   2129: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2132: ldc_w 'z_pos'
    //   2135: dload #20
    //   2137: dload #10
    //   2139: ldc2_w 5.0
    //   2142: dmul
    //   2143: ddiv
    //   2144: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2147: dload_1
    //   2148: dstore #16
    //   2150: dload_3
    //   2151: aload #7
    //   2153: invokevirtual m_20206_ : ()F
    //   2156: f2d
    //   2157: ldc2_w 0.5
    //   2160: dmul
    //   2161: dadd
    //   2162: dstore #18
    //   2164: dload #5
    //   2166: dstore #20
    //   2168: iconst_0
    //   2169: istore #42
    //   2171: iload #42
    //   2173: dload #10
    //   2175: invokestatic round : (D)J
    //   2178: lconst_1
    //   2179: invokestatic max : (JJ)J
    //   2182: l2i
    //   2183: if_icmpge -> 2552
    //   2186: aload #7
    //   2188: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2191: ldc 'Damage'
    //   2193: ldc2_w 15.0
    //   2196: dload #38
    //   2198: dmul
    //   2199: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2202: aload #7
    //   2204: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2207: ldc_w 'Range'
    //   2210: ldc2_w 3.0
    //   2213: dload #40
    //   2215: dmul
    //   2216: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2219: aload #7
    //   2221: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2224: ldc_w 'knockback'
    //   2227: ldc2_w 0.6
    //   2230: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2233: aload #7
    //   2235: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2238: ldc_w 'effect'
    //   2241: ldc2_w 5.0
    //   2244: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2247: aload #7
    //   2249: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2252: ldc_w 'projectile_type'
    //   2255: dconst_1
    //   2256: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2259: aload #7
    //   2261: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2264: ldc_w 'swing'
    //   2267: iconst_1
    //   2268: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2271: aload #7
    //   2273: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2276: ldc 'attack'
    //   2278: iconst_1
    //   2279: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2282: aload_0
    //   2283: dload #16
    //   2285: dload #18
    //   2287: dload #20
    //   2289: aload #7
    //   2291: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2294: iconst_0
    //   2295: istore #43
    //   2297: iload #43
    //   2299: iconst_5
    //   2300: if_icmpge -> 2546
    //   2303: aload #7
    //   2305: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2308: ldc_w 'cnt2'
    //   2311: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2314: invokestatic toRadians : (D)D
    //   2317: dstore #12
    //   2319: iconst_0
    //   2320: istore #44
    //   2322: iload #44
    //   2324: iconst_2
    //   2325: if_icmpge -> 2466
    //   2328: dload #16
    //   2330: dload #28
    //   2332: invokestatic cos : (D)D
    //   2335: dload #12
    //   2337: invokestatic sin : (D)D
    //   2340: dload #28
    //   2342: invokestatic sin : (D)D
    //   2345: dmul
    //   2346: dsub
    //   2347: ldc2_w 1.25
    //   2350: dmul
    //   2351: dload #40
    //   2353: dmul
    //   2354: dadd
    //   2355: dstore #22
    //   2357: dload #18
    //   2359: dstore #24
    //   2361: dload #20
    //   2363: dload #28
    //   2365: invokestatic sin : (D)D
    //   2368: dload #12
    //   2370: invokestatic sin : (D)D
    //   2373: dload #28
    //   2375: invokestatic cos : (D)D
    //   2378: dmul
    //   2379: dadd
    //   2380: ldc2_w 1.25
    //   2383: dmul
    //   2384: dload #40
    //   2386: dmul
    //   2387: dadd
    //   2388: dstore #26
    //   2390: aload_0
    //   2391: instanceof net/minecraft/server/level/ServerLevel
    //   2394: ifeq -> 2449
    //   2397: aload_0
    //   2398: checkcast net/minecraft/server/level/ServerLevel
    //   2401: astore #45
    //   2403: aload #45
    //   2405: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2408: invokevirtual get : ()Ljava/lang/Object;
    //   2411: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2414: dload #22
    //   2416: dload #24
    //   2418: dload #26
    //   2420: iconst_1
    //   2421: ldc2_w 0.1
    //   2424: dload #40
    //   2426: dmul
    //   2427: ldc2_w 0.1
    //   2430: dload #40
    //   2432: dmul
    //   2433: ldc2_w 0.1
    //   2436: dload #40
    //   2438: dmul
    //   2439: ldc2_w 0.1
    //   2442: dload #40
    //   2444: dmul
    //   2445: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2448: pop
    //   2449: dload #12
    //   2451: ldc2_w 180.0
    //   2454: invokestatic toRadians : (D)D
    //   2457: dadd
    //   2458: dstore #12
    //   2460: iinc #44, 1
    //   2463: goto -> 2322
    //   2466: aload #7
    //   2468: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2471: ldc_w 'cnt2'
    //   2474: aload #7
    //   2476: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2479: ldc_w 'cnt2'
    //   2482: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2485: ldc2_w 5.0
    //   2488: dadd
    //   2489: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2492: dload #16
    //   2494: aload #7
    //   2496: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2499: ldc_w 'x_pos'
    //   2502: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2505: dadd
    //   2506: dstore #16
    //   2508: dload #18
    //   2510: aload #7
    //   2512: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2515: ldc_w 'y_pos'
    //   2518: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2521: dadd
    //   2522: dstore #18
    //   2524: dload #20
    //   2526: aload #7
    //   2528: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2531: ldc_w 'z_pos'
    //   2534: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2537: dadd
    //   2538: dstore #20
    //   2540: iinc #43, 1
    //   2543: goto -> 2297
    //   2546: iinc #42, 1
    //   2549: goto -> 2171
    //   2552: aload #7
    //   2554: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2557: ldc_w 'old_x'
    //   2560: dload_1
    //   2561: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2564: aload #7
    //   2566: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2569: ldc_w 'old_y'
    //   2572: dload_3
    //   2573: aload #7
    //   2575: invokevirtual m_20206_ : ()F
    //   2578: f2d
    //   2579: ldc2_w 0.5
    //   2582: dmul
    //   2583: dadd
    //   2584: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2587: aload #7
    //   2589: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2592: ldc_w 'old_z'
    //   2595: dload #5
    //   2597: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2600: aload #7
    //   2602: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2605: ldc 'attack'
    //   2607: iconst_1
    //   2608: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2611: return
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
    //   #44	-> 48
    //   #45	-> 51
    //   #46	-> 54
    //   #47	-> 57
    //   #48	-> 60
    //   #49	-> 82
    //   #50	-> 100
    //   #51	-> 120
    //   #52	-> 146
    //   #53	-> 182
    //   #54	-> 188
    //   #55	-> 203
    //   #56	-> 210
    //   #57	-> 228
    //   #58	-> 235
    //   #59	-> 261
    //   #60	-> 282
    //   #61	-> 316
    //   #62	-> 346
    //   #63	-> 357
    //   #64	-> 369
    //   #65	-> 406
    //   #66	-> 443
    //   #67	-> 478
    //   #68	-> 515
    //   #71	-> 526
    //   #72	-> 543
    //   #75	-> 554
    //   #76	-> 567
    //   #78	-> 593
    //   #79	-> 610
    //   #80	-> 634
    //   #82	-> 642
    //   #83	-> 673
    //   #87	-> 694
    //   #90	-> 697
    //   #91	-> 710
    //   #92	-> 725
    //   #93	-> 736
    //   #94	-> 757
    //   #95	-> 774
    //   #96	-> 787
    //   #99	-> 822
    //   #100	-> 839
    //   #101	-> 852
    //   #102	-> 889
    //   #103	-> 902
    //   #106	-> 939
    //   #107	-> 952
    //   #108	-> 992
    //   #109	-> 1009
    //   #110	-> 1024
    //   #111	-> 1033
    //   #112	-> 1042
    //   #113	-> 1053
    //   #114	-> 1064
    //   #115	-> 1094
    //   #116	-> 1123
    //   #117	-> 1185
    //   #118	-> 1214
    //   #120	-> 1225
    //   #121	-> 1247
    //   #122	-> 1270
    //   #123	-> 1293
    //   #124	-> 1298
    //   #125	-> 1319
    //   #126	-> 1334
    //   #127	-> 1347
    //   #128	-> 1355
    //   #130	-> 1399
    //   #133	-> 1437
    //   #134	-> 1450
    //   #135	-> 1491
    //   #136	-> 1508
    //   #137	-> 1521
    //   #138	-> 1562
    //   #139	-> 1575
    //   #141	-> 1610
    //   #142	-> 1622
    //   #143	-> 1638
    //   #144	-> 1651
    //   #145	-> 1663
    //   #146	-> 1686
    //   #147	-> 1699
    //   #148	-> 1734
    //   #149	-> 1754
    //   #150	-> 1763
    //   #151	-> 1780
    //   #155	-> 1794
    //   #156	-> 1811
    //   #157	-> 1826
    //   #158	-> 1852
    //   #159	-> 1873
    //   #160	-> 1890
    //   #163	-> 1904
    //   #164	-> 1921
    //   #166	-> 1986
    //   #167	-> 2001
    //   #168	-> 2016
    //   #169	-> 2042
    //   #170	-> 2058
    //   #171	-> 2080
    //   #172	-> 2087
    //   #173	-> 2107
    //   #174	-> 2127
    //   #176	-> 2147
    //   #177	-> 2150
    //   #178	-> 2164
    //   #179	-> 2168
    //   #180	-> 2186
    //   #181	-> 2202
    //   #182	-> 2219
    //   #183	-> 2233
    //   #184	-> 2247
    //   #185	-> 2259
    //   #186	-> 2271
    //   #187	-> 2282
    //   #188	-> 2294
    //   #189	-> 2303
    //   #190	-> 2319
    //   #191	-> 2328
    //   #192	-> 2357
    //   #193	-> 2361
    //   #194	-> 2390
    //   #195	-> 2403
    //   #196	-> 2449
    //   #190	-> 2460
    //   #198	-> 2466
    //   #199	-> 2492
    //   #200	-> 2508
    //   #201	-> 2524
    //   #188	-> 2540
    //   #179	-> 2546
    //   #204	-> 2552
    //   #205	-> 2564
    //   #206	-> 2587
    //   #209	-> 2600
    //   #210	-> 2611
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   135	47	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   250	32	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   331	8	42	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   384	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   421	8	44	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   458	8	45	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   493	8	46	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   673	21	42	_setval	D
    //   749	25	42	_level	Lnet/minecraft/world/level/Level;
    //   787	35	42	_level	Lnet/minecraft/server/level/ServerLevel;
    //   852	37	42	_level	Lnet/minecraft/server/level/ServerLevel;
    //   902	37	42	_level	Lnet/minecraft/server/level/ServerLevel;
    //   952	40	42	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1024	9	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1079	8	42	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1109	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1138	8	44	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1165	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1200	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1311	23	42	_level	Lnet/minecraft/world/level/Level;
    //   1347	90	42	_level	Lnet/minecraft/world/level/Level;
    //   1450	41	42	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1521	41	42	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1575	35	42	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1714	40	42	_livingEntity81	Lnet/minecraft/world/entity/LivingEntity;
    //   1841	32	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2403	46	45	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2322	144	44	index2	I
    //   2297	249	43	index1	I
    //   2171	381	42	index0	I
    //   0	2612	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2612	1	x	D
    //   0	2612	3	y	D
    //   0	2612	5	z	D
    //   0	2612	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2603	8	power	Z
    //   12	2600	9	mode_speed	Z
    //   15	2597	10	dis	D
    //   18	2594	12	rad	D
    //   21	2591	14	tsuki7_mode	D
    //   24	2588	16	x_pos	D
    //   27	2585	18	y_pos	D
    //   30	2582	20	z_pos	D
    //   33	2579	22	x_pos2	D
    //   36	2576	24	y_pos2	D
    //   39	2573	26	z_pos2	D
    //   42	2570	28	rad_now	D
    //   45	2567	30	yaw_now	D
    //   48	2564	32	x_center	D
    //   51	2561	34	y_center	D
    //   54	2558	36	z_center	D
    //   57	2555	38	CNT6	D
    //   60	2552	40	range	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueOgi1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */