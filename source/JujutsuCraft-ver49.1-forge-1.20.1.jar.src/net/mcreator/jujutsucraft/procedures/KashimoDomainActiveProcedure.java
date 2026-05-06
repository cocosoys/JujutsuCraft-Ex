package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class KashimoDomainActiveProcedure {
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
    //   27: dconst_0
    //   28: dstore #16
    //   30: dconst_0
    //   31: dstore #18
    //   33: dconst_0
    //   34: dstore #20
    //   36: dconst_0
    //   37: dstore #22
    //   39: dconst_0
    //   40: dstore #24
    //   42: dconst_0
    //   43: dstore #26
    //   45: dconst_0
    //   46: dstore #28
    //   48: dconst_0
    //   49: dstore #30
    //   51: dconst_0
    //   52: dstore #32
    //   54: dconst_0
    //   55: dstore #34
    //   57: dconst_0
    //   58: dstore #36
    //   60: dconst_0
    //   61: dstore #38
    //   63: dconst_0
    //   64: dstore #40
    //   66: dconst_0
    //   67: dstore #42
    //   69: dconst_0
    //   70: dstore #44
    //   72: dconst_0
    //   73: dstore #46
    //   75: dconst_0
    //   76: dstore #48
    //   78: dconst_0
    //   79: dstore #50
    //   81: aload_0
    //   82: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   85: getfield DomainExpansionRadius : D
    //   88: ldc2_w 2.0
    //   91: dmul
    //   92: dstore #12
    //   94: aload_1
    //   95: instanceof net/minecraft/world/entity/LivingEntity
    //   98: ifeq -> 145
    //   101: aload_1
    //   102: checkcast net/minecraft/world/entity/LivingEntity
    //   105: astore #52
    //   107: aload #52
    //   109: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   112: invokevirtual get : ()Ljava/lang/Object;
    //   115: checkcast net/minecraft/world/effect/MobEffect
    //   118: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   121: ifeq -> 145
    //   124: aload #52
    //   126: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   129: invokevirtual get : ()Ljava/lang/Object;
    //   132: checkcast net/minecraft/world/effect/MobEffect
    //   135: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   138: invokevirtual m_19557_ : ()I
    //   141: i2d
    //   142: goto -> 146
    //   145: dconst_0
    //   146: dstore #42
    //   148: aload_1
    //   149: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   152: ldc 'skill'
    //   154: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   157: dstore #10
    //   159: aload_1
    //   160: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   163: ldc 'Failed'
    //   165: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   168: ifne -> 2154
    //   171: aload_1
    //   172: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   175: ldc 'x_pos_doma'
    //   177: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   180: dstore #14
    //   182: aload_1
    //   183: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   186: ldc 'y_pos_doma'
    //   188: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   191: dstore #28
    //   193: aload_1
    //   194: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   197: ldc 'z_pos_doma'
    //   199: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   202: dstore #44
    //   204: aload_0
    //   205: instanceof net/minecraft/server/level/ServerLevel
    //   208: ifeq -> 262
    //   211: aload_0
    //   212: checkcast net/minecraft/server/level/ServerLevel
    //   215: astore #52
    //   217: aload #52
    //   219: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BIG_SMOKE : Lnet/minecraftforge/registries/RegistryObject;
    //   222: invokevirtual get : ()Ljava/lang/Object;
    //   225: checkcast net/minecraft/core/particles/SimpleParticleType
    //   228: dload #14
    //   230: dload #28
    //   232: ldc2_w 0.75
    //   235: dsub
    //   236: dload #44
    //   238: bipush #15
    //   240: dload #12
    //   242: ldc2_w 0.175
    //   245: dmul
    //   246: ldc2_w 0.1
    //   249: dload #12
    //   251: ldc2_w 0.175
    //   254: dmul
    //   255: ldc2_w 0.05
    //   258: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   261: pop
    //   262: dload #42
    //   264: ldc2_w 20.0
    //   267: drem
    //   268: dconst_0
    //   269: dcmpl
    //   270: ifne -> 2154
    //   273: iconst_0
    //   274: istore_2
    //   275: aload_1
    //   276: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   279: ldc 'skill'
    //   281: ldc2_w 705.0
    //   284: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   287: new net/minecraft/world/phys/Vec3
    //   290: dup
    //   291: dload #14
    //   293: dload #28
    //   295: dload #44
    //   297: invokespecial <init> : (DDD)V
    //   300: astore #52
    //   302: aload_0
    //   303: ldc net/minecraft/world/entity/Entity
    //   305: new net/minecraft/world/phys/AABB
    //   308: dup
    //   309: aload #52
    //   311: aload #52
    //   313: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   316: dload #12
    //   318: ldc2_w 2.0
    //   321: ddiv
    //   322: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   325: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   330: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   335: astore #53
    //   337: aload #53
    //   339: invokeinterface iterator : ()Ljava/util/Iterator;
    //   344: astore #54
    //   346: aload #54
    //   348: invokeinterface hasNext : ()Z
    //   353: ifeq -> 525
    //   356: aload #54
    //   358: invokeinterface next : ()Ljava/lang/Object;
    //   363: checkcast net/minecraft/world/entity/Entity
    //   366: astore #55
    //   368: aload_1
    //   369: aload #55
    //   371: if_acmpeq -> 522
    //   374: aload_0
    //   375: aload_1
    //   376: aload #55
    //   378: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   381: ifeq -> 522
    //   384: aload #55
    //   386: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   389: ldc 'Thunder'
    //   391: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   394: ldc2_w 6.0
    //   397: dcmpl
    //   398: iflt -> 522
    //   401: iconst_1
    //   402: istore_3
    //   403: iconst_1
    //   404: istore_2
    //   405: aload #55
    //   407: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   410: ldc 'Thunder'
    //   412: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   415: ldc2_w 16.0
    //   418: invokestatic min : (DD)D
    //   421: ldc2_w 6.0
    //   424: dsub
    //   425: dstore #30
    //   427: aload #55
    //   429: invokevirtual m_20185_ : ()D
    //   432: dload #14
    //   434: dsub
    //   435: ldc2_w 2.0
    //   438: invokestatic pow : (DD)D
    //   441: aload #55
    //   443: invokevirtual m_20186_ : ()D
    //   446: dload #28
    //   448: dload #12
    //   450: ldc2_w 0.5
    //   453: dmul
    //   454: dadd
    //   455: ldc2_w 2.0
    //   458: dsub
    //   459: dsub
    //   460: ldc2_w 2.0
    //   463: invokestatic pow : (DD)D
    //   466: dadd
    //   467: aload #55
    //   469: invokevirtual m_20189_ : ()D
    //   472: dload #44
    //   474: dsub
    //   475: ldc2_w 2.0
    //   478: invokestatic pow : (DD)D
    //   481: dadd
    //   482: invokestatic sqrt : (D)D
    //   485: dstore #20
    //   487: aload #55
    //   489: invokevirtual m_20185_ : ()D
    //   492: dstore #8
    //   494: aload #55
    //   496: invokevirtual m_20186_ : ()D
    //   499: dstore #16
    //   501: aload #55
    //   503: invokevirtual m_20189_ : ()D
    //   506: dstore #18
    //   508: aload #55
    //   510: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   513: ldc 'Thunder'
    //   515: dconst_0
    //   516: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   519: goto -> 525
    //   522: goto -> 346
    //   525: iload_2
    //   526: ifeq -> 2154
    //   529: dload #28
    //   531: dload #12
    //   533: ldc2_w 0.5
    //   536: dmul
    //   537: dadd
    //   538: ldc2_w 2.0
    //   541: dsub
    //   542: dstore #28
    //   544: dconst_1
    //   545: dload #30
    //   547: ldc2_w 0.05
    //   550: dmul
    //   551: dadd
    //   552: dstore #36
    //   554: dload #20
    //   556: ldc2_w 4.0
    //   559: dmul
    //   560: ldc2_w 4.0
    //   563: dadd
    //   564: invokestatic round : (D)J
    //   567: l2d
    //   568: dstore #4
    //   570: dconst_0
    //   571: dstore #50
    //   573: iconst_0
    //   574: istore #52
    //   576: iload #52
    //   578: dload #4
    //   580: d2i
    //   581: if_icmpge -> 1553
    //   584: dload #50
    //   586: dconst_1
    //   587: dadd
    //   588: invokestatic round : (D)J
    //   591: l2d
    //   592: dstore #50
    //   594: dload #8
    //   596: dload #14
    //   598: dsub
    //   599: dstore #24
    //   601: dload #16
    //   603: dload #28
    //   605: dsub
    //   606: dstore #46
    //   608: dload #18
    //   610: dload #44
    //   612: dsub
    //   613: dstore #48
    //   615: dload #24
    //   617: ldc2_w 2.0
    //   620: invokestatic pow : (DD)D
    //   623: dload #46
    //   625: ldc2_w 2.0
    //   628: invokestatic pow : (DD)D
    //   631: dadd
    //   632: dload #48
    //   634: ldc2_w 2.0
    //   637: invokestatic pow : (DD)D
    //   640: dadd
    //   641: invokestatic sqrt : (D)D
    //   644: dstore #20
    //   646: dload #20
    //   648: dconst_0
    //   649: dcmpl
    //   650: ifeq -> 1031
    //   653: dload #24
    //   655: dload #20
    //   657: ldc2_w 4.0
    //   660: dmul
    //   661: ddiv
    //   662: dstore #24
    //   664: dload #46
    //   666: dload #20
    //   668: ldc2_w 4.0
    //   671: dmul
    //   672: ddiv
    //   673: dstore #46
    //   675: dload #48
    //   677: dload #20
    //   679: ldc2_w 4.0
    //   682: dmul
    //   683: ddiv
    //   684: dstore #48
    //   686: dload #50
    //   688: dload #4
    //   690: dcmpg
    //   691: ifge -> 1031
    //   694: dload #50
    //   696: ldc2_w 4.0
    //   699: drem
    //   700: dconst_1
    //   701: dcmpl
    //   702: ifeq -> 747
    //   705: aload_0
    //   706: dload #14
    //   708: dload #24
    //   710: ldc2_w 2.0
    //   713: dmul
    //   714: dadd
    //   715: dload #28
    //   717: dload #46
    //   719: ldc2_w 2.0
    //   722: dmul
    //   723: dadd
    //   724: dload #44
    //   726: dload #48
    //   728: ldc2_w 2.0
    //   731: dmul
    //   732: dadd
    //   733: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   736: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   741: invokevirtual m_60815_ : ()Z
    //   744: ifeq -> 1019
    //   747: iconst_0
    //   748: istore #53
    //   750: iload #53
    //   752: bipush #32
    //   754: if_icmpge -> 1019
    //   757: invokestatic random : ()D
    //   760: ldc2_w 0.5
    //   763: dsub
    //   764: dload #20
    //   766: dmul
    //   767: ldc2_w 3.0
    //   770: dmul
    //   771: dstore #24
    //   773: invokestatic random : ()D
    //   776: ldc2_w 0.5
    //   779: dsub
    //   780: dload #20
    //   782: dmul
    //   783: ldc2_w 3.0
    //   786: dmul
    //   787: dstore #46
    //   789: invokestatic random : ()D
    //   792: ldc2_w 0.5
    //   795: dsub
    //   796: dload #20
    //   798: dmul
    //   799: ldc2_w 3.0
    //   802: dmul
    //   803: dstore #48
    //   805: dload #8
    //   807: dload #24
    //   809: dadd
    //   810: dstore #24
    //   812: dload #16
    //   814: dload #46
    //   816: dadd
    //   817: dstore #46
    //   819: dload #18
    //   821: dload #48
    //   823: dadd
    //   824: dstore #48
    //   826: dload #24
    //   828: dload #14
    //   830: dsub
    //   831: dstore #26
    //   833: dload #46
    //   835: dload #28
    //   837: dsub
    //   838: dstore #38
    //   840: dload #48
    //   842: dload #44
    //   844: dsub
    //   845: dstore #34
    //   847: dload #26
    //   849: ldc2_w 2.0
    //   852: invokestatic pow : (DD)D
    //   855: dload #38
    //   857: ldc2_w 2.0
    //   860: invokestatic pow : (DD)D
    //   863: dadd
    //   864: dload #34
    //   866: ldc2_w 2.0
    //   869: invokestatic pow : (DD)D
    //   872: dadd
    //   873: invokestatic sqrt : (D)D
    //   876: dstore #32
    //   878: dload #32
    //   880: dconst_0
    //   881: dcmpl
    //   882: ifeq -> 918
    //   885: dload #26
    //   887: dload #32
    //   889: ldc2_w 4.0
    //   892: dmul
    //   893: ddiv
    //   894: dstore #26
    //   896: dload #38
    //   898: dload #32
    //   900: ldc2_w 4.0
    //   903: dmul
    //   904: ddiv
    //   905: dstore #38
    //   907: dload #34
    //   909: dload #32
    //   911: ldc2_w 4.0
    //   914: dmul
    //   915: ddiv
    //   916: dstore #34
    //   918: dload #26
    //   920: dstore #24
    //   922: dload #38
    //   924: dstore #46
    //   926: dload #34
    //   928: dstore #48
    //   930: dload #14
    //   932: dstore #22
    //   934: dload #28
    //   936: dstore #6
    //   938: dload #44
    //   940: dstore #40
    //   942: iconst_1
    //   943: istore_2
    //   944: iconst_0
    //   945: istore #54
    //   947: iload #54
    //   949: iconst_2
    //   950: if_icmpge -> 1006
    //   953: aload_0
    //   954: dload #22
    //   956: dload #6
    //   958: dload #40
    //   960: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   963: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   968: invokevirtual m_60815_ : ()Z
    //   971: ifeq -> 979
    //   974: iconst_0
    //   975: istore_2
    //   976: goto -> 1006
    //   979: dload #22
    //   981: dload #24
    //   983: dadd
    //   984: dstore #22
    //   986: dload #6
    //   988: dload #46
    //   990: dadd
    //   991: dstore #6
    //   993: dload #40
    //   995: dload #48
    //   997: dadd
    //   998: dstore #40
    //   1000: iinc #54, 1
    //   1003: goto -> 947
    //   1006: iload_2
    //   1007: ifeq -> 1013
    //   1010: goto -> 1019
    //   1013: iinc #53, 1
    //   1016: goto -> 750
    //   1019: dload #26
    //   1021: dstore #24
    //   1023: dload #38
    //   1025: dstore #46
    //   1027: dload #34
    //   1029: dstore #48
    //   1031: aload_0
    //   1032: instanceof net/minecraft/server/level/ServerLevel
    //   1035: ifeq -> 1106
    //   1038: aload_0
    //   1039: checkcast net/minecraft/server/level/ServerLevel
    //   1042: astore #53
    //   1044: aload #53
    //   1046: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1049: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1052: new net/minecraft/commands/CommandSourceStack
    //   1055: dup
    //   1056: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1059: new net/minecraft/world/phys/Vec3
    //   1062: dup
    //   1063: dload #14
    //   1065: dload #28
    //   1067: dload #44
    //   1069: invokespecial <init> : (DDD)V
    //   1072: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   1075: aload #53
    //   1077: iconst_4
    //   1078: ldc_w ''
    //   1081: ldc_w ''
    //   1084: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1087: aload #53
    //   1089: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1092: aconst_null
    //   1093: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1096: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   1099: ldc_w 'particle dust 0.973 0.220 1.000 1 ~ ~ ~ 0 0 0 1 1 force'
    //   1102: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1105: pop
    //   1106: dload #50
    //   1108: ldc2_w 2.0
    //   1111: drem
    //   1112: dconst_0
    //   1113: dcmpl
    //   1114: ifne -> 1464
    //   1117: aload_0
    //   1118: instanceof net/minecraft/server/level/ServerLevel
    //   1121: ifeq -> 1162
    //   1124: aload_0
    //   1125: checkcast net/minecraft/server/level/ServerLevel
    //   1128: astore #53
    //   1130: aload #53
    //   1132: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_THUNDER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1135: invokevirtual get : ()Ljava/lang/Object;
    //   1138: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1141: dload #14
    //   1143: dload #28
    //   1145: dload #44
    //   1147: iconst_1
    //   1148: ldc2_w 0.1
    //   1151: ldc2_w 0.1
    //   1154: ldc2_w 0.1
    //   1157: dconst_0
    //   1158: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1161: pop
    //   1162: dload #50
    //   1164: ldc2_w 4.0
    //   1167: drem
    //   1168: dconst_0
    //   1169: dcmpl
    //   1170: ifne -> 1464
    //   1173: aload_0
    //   1174: instanceof net/minecraft/server/level/ServerLevel
    //   1177: ifeq -> 1212
    //   1180: aload_0
    //   1181: checkcast net/minecraft/server/level/ServerLevel
    //   1184: astore #53
    //   1186: aload #53
    //   1188: getstatic net/minecraft/core/particles/ParticleTypes.f_123747_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1191: dload #14
    //   1193: dload #28
    //   1195: dload #44
    //   1197: iconst_1
    //   1198: ldc2_w 0.1
    //   1201: ldc2_w 0.1
    //   1204: ldc2_w 0.1
    //   1207: dconst_0
    //   1208: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1211: pop
    //   1212: aload_1
    //   1213: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1216: ldc_w 'Damage'
    //   1219: ldc2_w 30.0
    //   1222: dload #36
    //   1224: dmul
    //   1225: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1228: aload_1
    //   1229: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1232: ldc_w 'Range'
    //   1235: ldc2_w 5.0
    //   1238: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1241: aload_1
    //   1242: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1245: ldc_w 'knockback'
    //   1248: ldc2_w 0.1
    //   1251: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1254: aload_1
    //   1255: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1258: ldc_w 'projectile_type'
    //   1261: dconst_1
    //   1262: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1265: aload_1
    //   1266: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1269: ldc_w 'effect'
    //   1272: dconst_1
    //   1273: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1276: aload_0
    //   1277: dload #14
    //   1279: dload #28
    //   1281: dload #44
    //   1283: aload_1
    //   1284: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1287: aload_0
    //   1288: dload #14
    //   1290: dload #28
    //   1292: dload #44
    //   1294: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1297: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1302: invokevirtual m_60815_ : ()Z
    //   1305: ifeq -> 1464
    //   1308: aload_0
    //   1309: instanceof net/minecraft/server/level/ServerLevel
    //   1312: ifeq -> 1364
    //   1315: aload_0
    //   1316: checkcast net/minecraft/server/level/ServerLevel
    //   1319: astore #53
    //   1321: aload #53
    //   1323: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_THUNDER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1326: invokevirtual get : ()Ljava/lang/Object;
    //   1329: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1332: dload #14
    //   1334: dload #28
    //   1336: dload #44
    //   1338: ldc2_w 4.0
    //   1341: dload #36
    //   1343: dmul
    //   1344: d2i
    //   1345: ldc2_w 0.25
    //   1348: ldc2_w 0.25
    //   1351: ldc2_w 0.25
    //   1354: ldc2_w 0.5
    //   1357: dload #36
    //   1359: dmul
    //   1360: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1363: pop
    //   1364: aload_0
    //   1365: instanceof net/minecraft/server/level/ServerLevel
    //   1368: ifeq -> 1414
    //   1371: aload_0
    //   1372: checkcast net/minecraft/server/level/ServerLevel
    //   1375: astore #53
    //   1377: aload #53
    //   1379: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1382: dload #14
    //   1384: dload #28
    //   1386: dload #44
    //   1388: ldc2_w 4.0
    //   1391: dload #36
    //   1393: dmul
    //   1394: d2i
    //   1395: ldc2_w 0.25
    //   1398: ldc2_w 0.25
    //   1401: ldc2_w 0.25
    //   1404: ldc2_w 0.5
    //   1407: dload #36
    //   1409: dmul
    //   1410: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1413: pop
    //   1414: aload_0
    //   1415: instanceof net/minecraft/server/level/ServerLevel
    //   1418: ifeq -> 1464
    //   1421: aload_0
    //   1422: checkcast net/minecraft/server/level/ServerLevel
    //   1425: astore #53
    //   1427: aload #53
    //   1429: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1432: dload #14
    //   1434: dload #28
    //   1436: dload #44
    //   1438: ldc2_w 4.0
    //   1441: dload #36
    //   1443: dmul
    //   1444: d2i
    //   1445: ldc2_w 0.25
    //   1448: ldc2_w 0.25
    //   1451: ldc2_w 0.25
    //   1454: ldc2_w 0.5
    //   1457: dload #36
    //   1459: dmul
    //   1460: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1463: pop
    //   1464: dload #50
    //   1466: dconst_1
    //   1467: dadd
    //   1468: dload #4
    //   1470: dcmpl
    //   1471: iflt -> 1526
    //   1474: dload #20
    //   1476: ldc2_w 1.5
    //   1479: dcmpl
    //   1480: ifle -> 1496
    //   1483: dload #4
    //   1485: dconst_1
    //   1486: dadd
    //   1487: invokestatic round : (D)J
    //   1490: l2d
    //   1491: dstore #4
    //   1493: goto -> 1526
    //   1496: dload #50
    //   1498: dload #4
    //   1500: dcmpl
    //   1501: iflt -> 1526
    //   1504: dload #20
    //   1506: ldc2_w 0.3
    //   1509: dcmpg
    //   1510: ifge -> 1516
    //   1513: goto -> 1553
    //   1516: dload #4
    //   1518: dconst_1
    //   1519: dadd
    //   1520: invokestatic round : (D)J
    //   1523: l2d
    //   1524: dstore #4
    //   1526: dload #14
    //   1528: dload #24
    //   1530: dadd
    //   1531: dstore #14
    //   1533: dload #28
    //   1535: dload #46
    //   1537: dadd
    //   1538: dstore #28
    //   1540: dload #44
    //   1542: dload #48
    //   1544: dadd
    //   1545: dstore #44
    //   1547: iinc #52, 1
    //   1550: goto -> 576
    //   1553: aload_0
    //   1554: instanceof net/minecraft/world/level/Level
    //   1557: ifeq -> 1664
    //   1560: aload_0
    //   1561: checkcast net/minecraft/world/level/Level
    //   1564: astore #52
    //   1566: aload #52
    //   1568: invokevirtual m_5776_ : ()Z
    //   1571: ifne -> 1622
    //   1574: aload #52
    //   1576: aconst_null
    //   1577: dload #14
    //   1579: dload #28
    //   1581: dload #44
    //   1583: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1586: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1589: new net/minecraft/resources/ResourceLocation
    //   1592: dup
    //   1593: ldc_w 'jujutsucraft:electric_shock'
    //   1596: invokespecial <init> : (Ljava/lang/String;)V
    //   1599: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1604: checkcast net/minecraft/sounds/SoundEvent
    //   1607: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1610: dload #36
    //   1612: d2f
    //   1613: ldc_w 1.5
    //   1616: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1619: goto -> 1664
    //   1622: aload #52
    //   1624: dload #14
    //   1626: dload #28
    //   1628: dload #44
    //   1630: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1633: new net/minecraft/resources/ResourceLocation
    //   1636: dup
    //   1637: ldc_w 'jujutsucraft:electric_shock'
    //   1640: invokespecial <init> : (Ljava/lang/String;)V
    //   1643: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1648: checkcast net/minecraft/sounds/SoundEvent
    //   1651: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1654: dload #36
    //   1656: d2f
    //   1657: ldc_w 1.5
    //   1660: iconst_0
    //   1661: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1664: aload_0
    //   1665: instanceof net/minecraft/world/level/Level
    //   1668: ifeq -> 1771
    //   1671: aload_0
    //   1672: checkcast net/minecraft/world/level/Level
    //   1675: astore #52
    //   1677: aload #52
    //   1679: invokevirtual m_5776_ : ()Z
    //   1682: ifne -> 1731
    //   1685: aload #52
    //   1687: aconst_null
    //   1688: dload #14
    //   1690: dload #28
    //   1692: dload #44
    //   1694: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1697: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1700: new net/minecraft/resources/ResourceLocation
    //   1703: dup
    //   1704: ldc_w 'entity.lightning_bolt.thunder'
    //   1707: invokespecial <init> : (Ljava/lang/String;)V
    //   1710: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1715: checkcast net/minecraft/sounds/SoundEvent
    //   1718: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1721: dload #36
    //   1723: d2f
    //   1724: fconst_1
    //   1725: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1728: goto -> 1771
    //   1731: aload #52
    //   1733: dload #14
    //   1735: dload #28
    //   1737: dload #44
    //   1739: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1742: new net/minecraft/resources/ResourceLocation
    //   1745: dup
    //   1746: ldc_w 'entity.lightning_bolt.thunder'
    //   1749: invokespecial <init> : (Ljava/lang/String;)V
    //   1752: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1757: checkcast net/minecraft/sounds/SoundEvent
    //   1760: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1763: dload #36
    //   1765: d2f
    //   1766: fconst_1
    //   1767: iconst_0
    //   1768: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1771: aload_0
    //   1772: instanceof net/minecraft/world/level/Level
    //   1775: ifeq -> 1882
    //   1778: aload_0
    //   1779: checkcast net/minecraft/world/level/Level
    //   1782: astore #52
    //   1784: aload #52
    //   1786: invokevirtual m_5776_ : ()Z
    //   1789: ifne -> 1840
    //   1792: aload #52
    //   1794: aconst_null
    //   1795: dload #14
    //   1797: dload #28
    //   1799: dload #44
    //   1801: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1804: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1807: new net/minecraft/resources/ResourceLocation
    //   1810: dup
    //   1811: ldc_w 'entity.lightning_bolt.thunder'
    //   1814: invokespecial <init> : (Ljava/lang/String;)V
    //   1817: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1822: checkcast net/minecraft/sounds/SoundEvent
    //   1825: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1828: dload #36
    //   1830: d2f
    //   1831: ldc_w 0.5
    //   1834: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1837: goto -> 1882
    //   1840: aload #52
    //   1842: dload #14
    //   1844: dload #28
    //   1846: dload #44
    //   1848: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1851: new net/minecraft/resources/ResourceLocation
    //   1854: dup
    //   1855: ldc_w 'entity.lightning_bolt.thunder'
    //   1858: invokespecial <init> : (Ljava/lang/String;)V
    //   1861: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1866: checkcast net/minecraft/sounds/SoundEvent
    //   1869: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1872: dload #36
    //   1874: d2f
    //   1875: ldc_w 0.5
    //   1878: iconst_0
    //   1879: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1882: aload_0
    //   1883: instanceof net/minecraft/world/level/Level
    //   1886: ifeq -> 1989
    //   1889: aload_0
    //   1890: checkcast net/minecraft/world/level/Level
    //   1893: astore #52
    //   1895: aload #52
    //   1897: invokevirtual m_5776_ : ()Z
    //   1900: ifne -> 1949
    //   1903: aload #52
    //   1905: aconst_null
    //   1906: dload #14
    //   1908: dload #28
    //   1910: dload #44
    //   1912: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1915: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1918: new net/minecraft/resources/ResourceLocation
    //   1921: dup
    //   1922: ldc_w 'entity.lightning_bolt.impact'
    //   1925: invokespecial <init> : (Ljava/lang/String;)V
    //   1928: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1933: checkcast net/minecraft/sounds/SoundEvent
    //   1936: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1939: dload #36
    //   1941: d2f
    //   1942: fconst_1
    //   1943: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1946: goto -> 1989
    //   1949: aload #52
    //   1951: dload #14
    //   1953: dload #28
    //   1955: dload #44
    //   1957: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1960: new net/minecraft/resources/ResourceLocation
    //   1963: dup
    //   1964: ldc_w 'entity.lightning_bolt.impact'
    //   1967: invokespecial <init> : (Ljava/lang/String;)V
    //   1970: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1975: checkcast net/minecraft/sounds/SoundEvent
    //   1978: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1981: dload #36
    //   1983: d2f
    //   1984: fconst_1
    //   1985: iconst_0
    //   1986: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1989: aload_0
    //   1990: instanceof net/minecraft/world/level/Level
    //   1993: ifeq -> 2100
    //   1996: aload_0
    //   1997: checkcast net/minecraft/world/level/Level
    //   2000: astore #52
    //   2002: aload #52
    //   2004: invokevirtual m_5776_ : ()Z
    //   2007: ifne -> 2058
    //   2010: aload #52
    //   2012: aconst_null
    //   2013: dload #14
    //   2015: dload #28
    //   2017: dload #44
    //   2019: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2022: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2025: new net/minecraft/resources/ResourceLocation
    //   2028: dup
    //   2029: ldc_w 'entity.lightning_bolt.impact'
    //   2032: invokespecial <init> : (Ljava/lang/String;)V
    //   2035: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2040: checkcast net/minecraft/sounds/SoundEvent
    //   2043: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2046: dload #36
    //   2048: d2f
    //   2049: ldc_w 0.5
    //   2052: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2055: goto -> 2100
    //   2058: aload #52
    //   2060: dload #14
    //   2062: dload #28
    //   2064: dload #44
    //   2066: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2069: new net/minecraft/resources/ResourceLocation
    //   2072: dup
    //   2073: ldc_w 'entity.lightning_bolt.impact'
    //   2076: invokespecial <init> : (Ljava/lang/String;)V
    //   2079: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2084: checkcast net/minecraft/sounds/SoundEvent
    //   2087: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2090: dload #36
    //   2092: d2f
    //   2093: ldc_w 0.5
    //   2096: iconst_0
    //   2097: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2100: aload_0
    //   2101: instanceof net/minecraft/server/level/ServerLevel
    //   2104: ifeq -> 2154
    //   2107: aload_0
    //   2108: checkcast net/minecraft/server/level/ServerLevel
    //   2111: astore #52
    //   2113: aload #52
    //   2115: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_THUNDER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2118: invokevirtual get : ()Ljava/lang/Object;
    //   2121: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2124: dload #14
    //   2126: dload #28
    //   2128: dload #44
    //   2130: ldc2_w 50.0
    //   2133: dload #36
    //   2135: dmul
    //   2136: d2i
    //   2137: ldc2_w 0.5
    //   2140: ldc2_w 0.5
    //   2143: ldc2_w 0.5
    //   2146: dconst_1
    //   2147: dload #36
    //   2149: dmul
    //   2150: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2153: pop
    //   2154: aload_1
    //   2155: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2158: ldc 'x_pos_doma'
    //   2160: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2163: dstore #14
    //   2165: aload_1
    //   2166: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2169: ldc 'y_pos_doma'
    //   2171: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2174: dstore #28
    //   2176: aload_1
    //   2177: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2180: ldc 'z_pos_doma'
    //   2182: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2185: dstore #44
    //   2187: aload_0
    //   2188: instanceof net/minecraft/server/level/ServerLevel
    //   2191: ifeq -> 2251
    //   2194: aload_0
    //   2195: checkcast net/minecraft/server/level/ServerLevel
    //   2198: astore #52
    //   2200: aload #52
    //   2202: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BIG_SMOKE : Lnet/minecraftforge/registries/RegistryObject;
    //   2205: invokevirtual get : ()Ljava/lang/Object;
    //   2208: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2211: dload #14
    //   2213: dload #28
    //   2215: dload #12
    //   2217: ldc2_w 2.0
    //   2220: ddiv
    //   2221: ldc2_w 0.7
    //   2224: dmul
    //   2225: dadd
    //   2226: dload #44
    //   2228: iconst_5
    //   2229: dload #12
    //   2231: ldc2_w 0.125
    //   2234: dmul
    //   2235: ldc2_w 0.1
    //   2238: dload #12
    //   2240: ldc2_w 0.125
    //   2243: dmul
    //   2244: ldc2_w 0.05
    //   2247: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2250: pop
    //   2251: dload #42
    //   2253: ldc2_w 10.0
    //   2256: drem
    //   2257: dconst_0
    //   2258: dcmpl
    //   2259: ifeq -> 2275
    //   2262: aload_1
    //   2263: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2266: ldc_w 'StartDomainAttack'
    //   2269: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2272: ifeq -> 2649
    //   2275: invokestatic random : ()D
    //   2278: ldc2_w 0.5
    //   2281: dcmpg
    //   2282: ifge -> 2516
    //   2285: invokestatic random : ()D
    //   2288: ldc2_w 360.0
    //   2291: dmul
    //   2292: invokestatic toRadians : (D)D
    //   2295: dstore #26
    //   2297: invokestatic random : ()D
    //   2300: dload #12
    //   2302: dmul
    //   2303: dload #12
    //   2305: ldc2_w 2.0
    //   2308: ddiv
    //   2309: dsub
    //   2310: dstore #38
    //   2312: aload_1
    //   2313: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2316: ldc 'x_pos_doma'
    //   2318: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2321: dload #26
    //   2323: invokestatic sin : (D)D
    //   2326: dload #38
    //   2328: dmul
    //   2329: dadd
    //   2330: dstore #14
    //   2332: aload_1
    //   2333: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2336: ldc 'y_pos_doma'
    //   2338: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2341: dstore #28
    //   2343: aload_1
    //   2344: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2347: ldc 'z_pos_doma'
    //   2349: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2352: dload #26
    //   2354: invokestatic cos : (D)D
    //   2357: dload #38
    //   2359: dmul
    //   2360: dadd
    //   2361: dstore #44
    //   2363: aload_0
    //   2364: instanceof net/minecraft/server/level/ServerLevel
    //   2367: ifeq -> 2409
    //   2370: aload_0
    //   2371: checkcast net/minecraft/server/level/ServerLevel
    //   2374: astore #52
    //   2376: aload #52
    //   2378: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_THUNDER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2381: invokevirtual get : ()Ljava/lang/Object;
    //   2384: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2387: dload #14
    //   2389: dload #28
    //   2391: dload #44
    //   2393: bipush #10
    //   2395: ldc2_w 0.25
    //   2398: ldc2_w 4.0
    //   2401: ldc2_w 0.25
    //   2404: dconst_0
    //   2405: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2408: pop
    //   2409: aload_0
    //   2410: instanceof net/minecraft/world/level/Level
    //   2413: ifeq -> 2516
    //   2416: aload_0
    //   2417: checkcast net/minecraft/world/level/Level
    //   2420: astore #52
    //   2422: aload #52
    //   2424: invokevirtual m_5776_ : ()Z
    //   2427: ifne -> 2476
    //   2430: aload #52
    //   2432: aconst_null
    //   2433: dload #14
    //   2435: dload #28
    //   2437: dload #44
    //   2439: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2442: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2445: new net/minecraft/resources/ResourceLocation
    //   2448: dup
    //   2449: ldc_w 'jujutsucraft:electric_shock'
    //   2452: invokespecial <init> : (Ljava/lang/String;)V
    //   2455: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2460: checkcast net/minecraft/sounds/SoundEvent
    //   2463: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2466: ldc_w 0.1
    //   2469: fconst_1
    //   2470: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2473: goto -> 2516
    //   2476: aload #52
    //   2478: dload #14
    //   2480: dload #28
    //   2482: dload #44
    //   2484: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2487: new net/minecraft/resources/ResourceLocation
    //   2490: dup
    //   2491: ldc_w 'jujutsucraft:electric_shock'
    //   2494: invokespecial <init> : (Ljava/lang/String;)V
    //   2497: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2502: checkcast net/minecraft/sounds/SoundEvent
    //   2505: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2508: ldc_w 0.1
    //   2511: fconst_1
    //   2512: iconst_0
    //   2513: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2516: dload #42
    //   2518: ldc2_w 30.0
    //   2521: drem
    //   2522: dconst_0
    //   2523: dcmpl
    //   2524: ifeq -> 2540
    //   2527: aload_1
    //   2528: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2531: ldc_w 'StartDomainAttack'
    //   2534: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2537: ifeq -> 2649
    //   2540: aload_1
    //   2541: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2544: ldc_w 'StartDomainAttack'
    //   2547: iconst_0
    //   2548: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2551: aload_1
    //   2552: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2555: ldc 'skill'
    //   2557: dconst_1
    //   2558: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2561: aload_1
    //   2562: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2565: ldc_w 'Damage'
    //   2568: dconst_1
    //   2569: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2572: aload_1
    //   2573: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2576: ldc_w 'Range'
    //   2579: dload #12
    //   2581: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2584: aload_1
    //   2585: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2588: ldc_w 'swing'
    //   2591: iconst_0
    //   2592: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2595: aload_1
    //   2596: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2599: ldc_w 'attack'
    //   2602: iconst_1
    //   2603: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2606: aload_1
    //   2607: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2610: ldc_w 'DomainAttack'
    //   2613: iconst_1
    //   2614: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2617: aload_0
    //   2618: aload_1
    //   2619: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2622: ldc 'x_pos_doma'
    //   2624: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2627: aload_1
    //   2628: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2631: ldc 'y_pos_doma'
    //   2633: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2636: aload_1
    //   2637: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2640: ldc 'z_pos_doma'
    //   2642: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2645: aload_1
    //   2646: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2649: dload #42
    //   2651: ldc2_w 10.0
    //   2654: drem
    //   2655: dconst_0
    //   2656: dcmpl
    //   2657: ifne -> 2787
    //   2660: invokestatic random : ()D
    //   2663: ldc2_w 720.0
    //   2666: dmul
    //   2667: invokestatic toRadians : (D)D
    //   2670: dstore #26
    //   2672: aload_1
    //   2673: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2676: ldc 'x_pos_doma'
    //   2678: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2681: dload #26
    //   2683: invokestatic sin : (D)D
    //   2686: dload #12
    //   2688: ldc2_w 2.0
    //   2691: ddiv
    //   2692: ldc2_w 5.0
    //   2695: dsub
    //   2696: dmul
    //   2697: dadd
    //   2698: dstore #14
    //   2700: aload_1
    //   2701: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2704: ldc 'y_pos_doma'
    //   2706: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2709: dstore #28
    //   2711: aload_1
    //   2712: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2715: ldc 'z_pos_doma'
    //   2717: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2720: dload #26
    //   2722: invokestatic cos : (D)D
    //   2725: dload #12
    //   2727: ldc2_w 2.0
    //   2730: ddiv
    //   2731: ldc2_w 5.0
    //   2734: dsub
    //   2735: dmul
    //   2736: dadd
    //   2737: dstore #44
    //   2739: aload_0
    //   2740: instanceof net/minecraft/server/level/ServerLevel
    //   2743: ifeq -> 2787
    //   2746: aload_0
    //   2747: checkcast net/minecraft/server/level/ServerLevel
    //   2750: astore #52
    //   2752: aload #52
    //   2754: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_THUNDER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2757: invokevirtual get : ()Ljava/lang/Object;
    //   2760: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2763: dload #14
    //   2765: dload #28
    //   2767: dload #44
    //   2769: bipush #10
    //   2771: ldc2_w 0.1
    //   2774: ldc2_w 4.0
    //   2777: ldc2_w 0.1
    //   2780: ldc2_w 0.1
    //   2783: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2786: pop
    //   2787: aload_1
    //   2788: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2791: ldc_w 'cnt2_forDomain'
    //   2794: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2797: ldc2_w 20.0
    //   2800: dcmpl
    //   2801: ifle -> 2839
    //   2804: aload_1
    //   2805: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2808: ldc_w 'cnt1_forDomain'
    //   2811: invokestatic random : ()D
    //   2814: ldc2_w 0.5
    //   2817: dsub
    //   2818: ldc2_w 360.0
    //   2821: dmul
    //   2822: invokestatic toRadians : (D)D
    //   2825: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2828: aload_1
    //   2829: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2832: ldc_w 'cnt2_forDomain'
    //   2835: dconst_0
    //   2836: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2839: aload_1
    //   2840: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2843: ldc_w 'cnt1_forDomain'
    //   2846: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2849: dstore #26
    //   2851: aload_1
    //   2852: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2855: ldc_w 'cnt2_forDomain'
    //   2858: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2861: dstore #38
    //   2863: iconst_0
    //   2864: istore #52
    //   2866: iload #52
    //   2868: bipush #40
    //   2870: if_icmpge -> 3122
    //   2873: dload #26
    //   2875: dstore #34
    //   2877: aload_1
    //   2878: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2881: ldc 'x_pos_doma'
    //   2883: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2886: dload #26
    //   2888: invokestatic sin : (D)D
    //   2891: dload #38
    //   2893: dmul
    //   2894: dadd
    //   2895: dstore #14
    //   2897: aload_1
    //   2898: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2901: ldc 'y_pos_doma'
    //   2903: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2906: dload #12
    //   2908: ldc2_w 0.5
    //   2911: dmul
    //   2912: dadd
    //   2913: dload #38
    //   2915: dsub
    //   2916: dstore #28
    //   2918: aload_1
    //   2919: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2922: ldc 'z_pos_doma'
    //   2924: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2927: dload #26
    //   2929: invokestatic cos : (D)D
    //   2932: dload #38
    //   2934: dmul
    //   2935: dadd
    //   2936: dstore #44
    //   2938: invokestatic random : ()D
    //   2941: ldc2_w 0.25
    //   2944: dload #38
    //   2946: dload #12
    //   2948: ldc2_w 0.5
    //   2951: dmul
    //   2952: ddiv
    //   2953: dadd
    //   2954: dcmpg
    //   2955: ifge -> 3054
    //   2958: invokestatic random : ()D
    //   2961: ldc2_w 0.3
    //   2964: dcmpg
    //   2965: ifge -> 3009
    //   2968: aload_0
    //   2969: instanceof net/minecraft/server/level/ServerLevel
    //   2972: ifeq -> 3009
    //   2975: aload_0
    //   2976: checkcast net/minecraft/server/level/ServerLevel
    //   2979: astore #53
    //   2981: aload #53
    //   2983: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_THUNDER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2986: invokevirtual get : ()Ljava/lang/Object;
    //   2989: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2992: dload #14
    //   2994: dload #28
    //   2996: dload #44
    //   2998: iconst_1
    //   2999: dconst_0
    //   3000: ldc2_w 0.05
    //   3003: dconst_0
    //   3004: dconst_0
    //   3005: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3008: pop
    //   3009: invokestatic random : ()D
    //   3012: ldc2_w 0.1
    //   3015: dcmpg
    //   3016: ifge -> 3054
    //   3019: aload_0
    //   3020: instanceof net/minecraft/server/level/ServerLevel
    //   3023: ifeq -> 3054
    //   3026: aload_0
    //   3027: checkcast net/minecraft/server/level/ServerLevel
    //   3030: astore #53
    //   3032: aload #53
    //   3034: getstatic net/minecraft/core/particles/ParticleTypes.f_123747_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   3037: dload #14
    //   3039: dload #28
    //   3041: dload #44
    //   3043: iconst_1
    //   3044: dconst_0
    //   3045: ldc2_w 0.05
    //   3048: dconst_0
    //   3049: dconst_0
    //   3050: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3053: pop
    //   3054: dload #34
    //   3056: dstore #26
    //   3058: dload #26
    //   3060: invokestatic random : ()D
    //   3063: ldc2_w 0.5
    //   3066: dsub
    //   3067: ldc2_w 10.0
    //   3070: dmul
    //   3071: invokestatic toRadians : (D)D
    //   3074: dadd
    //   3075: dstore #26
    //   3077: dload #38
    //   3079: ldc2_w 0.1
    //   3082: dadd
    //   3083: dstore #38
    //   3085: dload #38
    //   3087: dload #12
    //   3089: ldc2_w 0.5
    //   3092: dmul
    //   3093: ldc2_w 4.0
    //   3096: dsub
    //   3097: dcmpl
    //   3098: ifle -> 3116
    //   3101: invokestatic random : ()D
    //   3104: ldc2_w 720.0
    //   3107: dmul
    //   3108: invokestatic toRadians : (D)D
    //   3111: dstore #26
    //   3113: dconst_0
    //   3114: dstore #38
    //   3116: iinc #52, 1
    //   3119: goto -> 2866
    //   3122: aload_1
    //   3123: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3126: ldc_w 'cnt1_forDomain'
    //   3129: dload #26
    //   3131: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3134: aload_1
    //   3135: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3138: ldc_w 'cnt2_forDomain'
    //   3141: dload #38
    //   3143: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3146: aload_1
    //   3147: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3150: ldc 'skill'
    //   3152: dload #10
    //   3154: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3157: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #30	-> 0
    //   #31	-> 4
    //   #32	-> 5
    //   #33	-> 7
    //   #34	-> 9
    //   #35	-> 12
    //   #36	-> 15
    //   #37	-> 18
    //   #38	-> 21
    //   #39	-> 24
    //   #40	-> 27
    //   #41	-> 30
    //   #42	-> 33
    //   #43	-> 36
    //   #44	-> 39
    //   #45	-> 42
    //   #46	-> 45
    //   #47	-> 48
    //   #48	-> 51
    //   #49	-> 54
    //   #50	-> 57
    //   #51	-> 60
    //   #52	-> 63
    //   #53	-> 66
    //   #54	-> 69
    //   #55	-> 72
    //   #56	-> 75
    //   #57	-> 78
    //   #58	-> 81
    //   #59	-> 94
    //   #60	-> 148
    //   #61	-> 159
    //   #62	-> 171
    //   #63	-> 182
    //   #64	-> 193
    //   #65	-> 204
    //   #66	-> 217
    //   #67	-> 262
    //   #68	-> 273
    //   #69	-> 275
    //   #71	-> 287
    //   #72	-> 302
    //   #73	-> 337
    //   #74	-> 368
    //   #75	-> 374
    //   #76	-> 401
    //   #77	-> 403
    //   #78	-> 405
    //   #79	-> 427
    //   #80	-> 487
    //   #81	-> 494
    //   #82	-> 501
    //   #83	-> 508
    //   #84	-> 519
    //   #87	-> 522
    //   #89	-> 525
    //   #90	-> 529
    //   #91	-> 544
    //   #92	-> 554
    //   #93	-> 570
    //   #94	-> 573
    //   #95	-> 584
    //   #96	-> 594
    //   #97	-> 601
    //   #98	-> 608
    //   #99	-> 615
    //   #100	-> 646
    //   #101	-> 653
    //   #102	-> 664
    //   #103	-> 675
    //   #104	-> 686
    //   #105	-> 694
    //   #106	-> 747
    //   #107	-> 757
    //   #108	-> 773
    //   #109	-> 789
    //   #110	-> 805
    //   #111	-> 812
    //   #112	-> 819
    //   #113	-> 826
    //   #114	-> 833
    //   #115	-> 840
    //   #116	-> 847
    //   #117	-> 878
    //   #118	-> 885
    //   #119	-> 896
    //   #120	-> 907
    //   #122	-> 918
    //   #123	-> 922
    //   #124	-> 926
    //   #125	-> 930
    //   #126	-> 934
    //   #127	-> 938
    //   #128	-> 942
    //   #129	-> 944
    //   #130	-> 953
    //   #131	-> 974
    //   #132	-> 976
    //   #134	-> 979
    //   #135	-> 986
    //   #136	-> 993
    //   #129	-> 1000
    //   #138	-> 1006
    //   #139	-> 1010
    //   #106	-> 1013
    //   #143	-> 1019
    //   #144	-> 1023
    //   #145	-> 1027
    //   #148	-> 1031
    //   #149	-> 1044
    //   #150	-> 1084
    //   #149	-> 1102
    //   #152	-> 1106
    //   #153	-> 1117
    //   #154	-> 1130
    //   #155	-> 1162
    //   #156	-> 1173
    //   #157	-> 1186
    //   #158	-> 1212
    //   #159	-> 1228
    //   #160	-> 1241
    //   #161	-> 1254
    //   #162	-> 1265
    //   #163	-> 1276
    //   #164	-> 1287
    //   #165	-> 1308
    //   #166	-> 1321
    //   #167	-> 1364
    //   #168	-> 1377
    //   #169	-> 1414
    //   #170	-> 1427
    //   #174	-> 1464
    //   #175	-> 1474
    //   #176	-> 1483
    //   #178	-> 1496
    //   #179	-> 1504
    //   #180	-> 1513
    //   #182	-> 1516
    //   #187	-> 1526
    //   #188	-> 1533
    //   #189	-> 1540
    //   #94	-> 1547
    //   #191	-> 1553
    //   #192	-> 1566
    //   #193	-> 1574
    //   #195	-> 1622
    //   #198	-> 1664
    //   #199	-> 1677
    //   #200	-> 1685
    //   #202	-> 1731
    //   #205	-> 1771
    //   #206	-> 1784
    //   #207	-> 1792
    //   #209	-> 1840
    //   #212	-> 1882
    //   #213	-> 1895
    //   #214	-> 1903
    //   #216	-> 1949
    //   #219	-> 1989
    //   #220	-> 2002
    //   #221	-> 2010
    //   #223	-> 2058
    //   #226	-> 2100
    //   #227	-> 2113
    //   #231	-> 2154
    //   #232	-> 2165
    //   #233	-> 2176
    //   #234	-> 2187
    //   #235	-> 2200
    //   #236	-> 2251
    //   #237	-> 2275
    //   #238	-> 2285
    //   #239	-> 2297
    //   #240	-> 2312
    //   #241	-> 2332
    //   #242	-> 2343
    //   #243	-> 2363
    //   #244	-> 2376
    //   #245	-> 2409
    //   #246	-> 2422
    //   #247	-> 2430
    //   #249	-> 2476
    //   #253	-> 2516
    //   #254	-> 2540
    //   #255	-> 2551
    //   #256	-> 2561
    //   #257	-> 2572
    //   #258	-> 2584
    //   #259	-> 2595
    //   #260	-> 2606
    //   #261	-> 2617
    //   #264	-> 2649
    //   #265	-> 2660
    //   #266	-> 2672
    //   #267	-> 2700
    //   #268	-> 2711
    //   #269	-> 2739
    //   #270	-> 2752
    //   #272	-> 2787
    //   #273	-> 2804
    //   #274	-> 2828
    //   #276	-> 2839
    //   #277	-> 2851
    //   #278	-> 2863
    //   #279	-> 2873
    //   #280	-> 2877
    //   #281	-> 2897
    //   #282	-> 2918
    //   #283	-> 2938
    //   #284	-> 2958
    //   #285	-> 2968
    //   #286	-> 2981
    //   #288	-> 3009
    //   #289	-> 3019
    //   #290	-> 3032
    //   #293	-> 3054
    //   #294	-> 3058
    //   #295	-> 3077
    //   #296	-> 3085
    //   #297	-> 3101
    //   #298	-> 3113
    //   #278	-> 3116
    //   #301	-> 3122
    //   #302	-> 3134
    //   #303	-> 3146
    //   #304	-> 3157
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   107	38	52	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   217	45	52	_level	Lnet/minecraft/server/level/ServerLevel;
    //   368	154	55	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   302	223	52	_center	Lnet/minecraft/world/phys/Vec3;
    //   337	188	53	_entfound	Ljava/util/List;
    //   947	59	54	index2	I
    //   750	269	53	index1	I
    //   1044	62	53	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1130	32	53	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1186	26	53	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1321	43	53	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1377	37	53	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1427	37	53	_level	Lnet/minecraft/server/level/ServerLevel;
    //   576	977	52	index0	I
    //   1566	98	52	_level	Lnet/minecraft/world/level/Level;
    //   1677	94	52	_level	Lnet/minecraft/world/level/Level;
    //   1784	98	52	_level	Lnet/minecraft/world/level/Level;
    //   1895	94	52	_level	Lnet/minecraft/world/level/Level;
    //   2002	98	52	_level	Lnet/minecraft/world/level/Level;
    //   2113	41	52	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2200	51	52	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2376	33	52	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2422	94	52	_level	Lnet/minecraft/world/level/Level;
    //   2752	35	52	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2981	28	53	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3032	22	53	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2866	256	52	index3	I
    //   0	3158	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3158	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	3151	2	logic_attack	Z
    //   9	3149	3	logic_a	Z
    //   12	3146	4	repeat_num	D
    //   15	3143	6	y_pos_test	D
    //   18	3140	8	x_target	D
    //   21	3137	10	old_skill	D
    //   24	3134	12	range	D
    //   27	3131	14	x_pos	D
    //   30	3128	16	y_target	D
    //   33	3125	18	z_target	D
    //   36	3122	20	dis	D
    //   39	3119	22	x_pos_test	D
    //   42	3116	24	x_power	D
    //   45	3113	26	num1	D
    //   48	3110	28	y_pos	D
    //   51	3107	30	power	D
    //   54	3104	32	num4	D
    //   57	3101	34	num3	D
    //   60	3098	36	energy	D
    //   63	3095	38	num2	D
    //   66	3092	40	z_pos_test	D
    //   69	3089	42	tick	D
    //   72	3086	44	z_pos	D
    //   75	3083	46	y_power	D
    //   78	3080	48	z_power	D
    //   81	3077	50	repeat_num_now	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   337	188	53	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\KashimoDomainActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */