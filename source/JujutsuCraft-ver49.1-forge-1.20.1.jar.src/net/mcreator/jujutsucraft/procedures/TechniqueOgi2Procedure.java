package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueOgi2Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: iconst_0
    //   13: istore #10
    //   15: dconst_0
    //   16: dstore #11
    //   18: dconst_0
    //   19: dstore #13
    //   21: dconst_0
    //   22: dstore #15
    //   24: dconst_0
    //   25: dstore #17
    //   27: dconst_0
    //   28: dstore #19
    //   30: dconst_0
    //   31: dstore #21
    //   33: dconst_0
    //   34: dstore #23
    //   36: dconst_0
    //   37: dstore #25
    //   39: dconst_0
    //   40: dstore #27
    //   42: dconst_0
    //   43: dstore #29
    //   45: dconst_0
    //   46: dstore #31
    //   48: dconst_0
    //   49: dstore #33
    //   51: dconst_0
    //   52: dstore #35
    //   54: dconst_0
    //   55: dstore #37
    //   57: dconst_0
    //   58: dstore #39
    //   60: dconst_0
    //   61: dstore #41
    //   63: dconst_0
    //   64: dstore #43
    //   66: dconst_0
    //   67: dstore #45
    //   69: dconst_0
    //   70: dstore #47
    //   72: dconst_0
    //   73: dstore #49
    //   75: dconst_0
    //   76: dstore #51
    //   78: dconst_0
    //   79: dstore #53
    //   81: dconst_1
    //   82: aload #7
    //   84: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   87: ldc 'cnt6'
    //   89: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   92: ldc2_w 0.1
    //   95: dmul
    //   96: dadd
    //   97: dstore #39
    //   99: aload #7
    //   101: invokevirtual m_20185_ : ()D
    //   104: dstore #17
    //   106: aload #7
    //   108: invokevirtual m_20186_ : ()D
    //   111: aload #7
    //   113: invokevirtual m_20206_ : ()F
    //   116: f2d
    //   117: ldc2_w 0.5
    //   120: dmul
    //   121: dadd
    //   122: dstore #19
    //   124: aload #7
    //   126: invokevirtual m_20189_ : ()D
    //   129: dstore #21
    //   131: aload #7
    //   133: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   136: dconst_1
    //   137: aload #7
    //   139: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   142: ldc 'cnt10'
    //   144: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   147: dadd
    //   148: dmul
    //   149: dstore #53
    //   151: aload #7
    //   153: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   156: ldc 'cnt1'
    //   158: aload #7
    //   160: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   163: ldc 'cnt1'
    //   165: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   168: dconst_1
    //   169: dadd
    //   170: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   173: aload #7
    //   175: fconst_0
    //   176: putfield f_19789_ : F
    //   179: aload #7
    //   181: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   184: ldc 'cnt1'
    //   186: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   189: dconst_1
    //   190: dcmpg
    //   191: ifgt -> 455
    //   194: aload #7
    //   196: instanceof net/minecraft/world/entity/LivingEntity
    //   199: ifeq -> 240
    //   202: aload #7
    //   204: checkcast net/minecraft/world/entity/LivingEntity
    //   207: astore #55
    //   209: aload #55
    //   211: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   214: invokevirtual m_5776_ : ()Z
    //   217: ifne -> 240
    //   220: aload #55
    //   222: new net/minecraft/world/effect/MobEffectInstance
    //   225: dup
    //   226: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   229: iconst_4
    //   230: iconst_3
    //   231: iconst_0
    //   232: iconst_0
    //   233: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   236: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   239: pop
    //   240: aload #7
    //   242: instanceof net/minecraft/world/entity/Mob
    //   245: ifeq -> 263
    //   248: aload #7
    //   250: checkcast net/minecraft/world/entity/Mob
    //   253: astore #55
    //   255: aload #55
    //   257: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   260: goto -> 264
    //   263: aconst_null
    //   264: instanceof net/minecraft/world/entity/LivingEntity
    //   267: ifeq -> 418
    //   270: aload #7
    //   272: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   275: ldc 'PRESS_Z'
    //   277: iconst_0
    //   278: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   281: aload #7
    //   283: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   286: ldc2_w 2.0
    //   289: dcmpl
    //   290: ifle -> 390
    //   293: aload #7
    //   295: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   298: ldc2_w 5.0
    //   301: dcmpg
    //   302: ifge -> 390
    //   305: aload #7
    //   307: instanceof net/minecraft/world/entity/Mob
    //   310: ifeq -> 328
    //   313: aload #7
    //   315: checkcast net/minecraft/world/entity/Mob
    //   318: astore #56
    //   320: aload #56
    //   322: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   325: goto -> 329
    //   328: aconst_null
    //   329: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   332: ldc 'skill'
    //   334: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   337: dconst_0
    //   338: dcmpl
    //   339: ifeq -> 379
    //   342: aload #7
    //   344: instanceof net/minecraft/world/entity/Mob
    //   347: ifeq -> 365
    //   350: aload #7
    //   352: checkcast net/minecraft/world/entity/Mob
    //   355: astore #57
    //   357: aload #57
    //   359: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   362: goto -> 366
    //   365: aconst_null
    //   366: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   369: ldc 'Damage'
    //   371: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   374: dconst_0
    //   375: dcmpl
    //   376: ifne -> 390
    //   379: aload #7
    //   381: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   384: ldc 'PRESS_Z'
    //   386: iconst_1
    //   387: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   390: aload #7
    //   392: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   395: ldc 'cnt6'
    //   397: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   400: ldc2_w 5.0
    //   403: dcmpl
    //   404: iflt -> 418
    //   407: aload #7
    //   409: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   412: ldc 'PRESS_Z'
    //   414: iconst_0
    //   415: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   418: aload #7
    //   420: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   423: ldc 'PRESS_Z'
    //   425: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   428: ifeq -> 455
    //   431: aload #7
    //   433: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   436: ldc 'cnt1'
    //   438: aload #7
    //   440: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   443: ldc 'cnt1'
    //   445: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   448: dconst_0
    //   449: invokestatic min : (DD)D
    //   452: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   455: aload #7
    //   457: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   460: ldc 'cnt1'
    //   462: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   465: dconst_0
    //   466: dcmpl
    //   467: ifne -> 922
    //   470: aload #7
    //   472: instanceof net/minecraft/world/entity/LivingEntity
    //   475: ifeq -> 532
    //   478: aload #7
    //   480: checkcast net/minecraft/world/entity/LivingEntity
    //   483: astore #55
    //   485: aload #55
    //   487: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   490: invokevirtual m_5776_ : ()Z
    //   493: ifne -> 532
    //   496: aload #55
    //   498: new net/minecraft/world/effect/MobEffectInstance
    //   501: dup
    //   502: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   505: invokevirtual get : ()Ljava/lang/Object;
    //   508: checkcast net/minecraft/world/effect/MobEffect
    //   511: aload #7
    //   513: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   516: ldc 'COOLDOWN_TICKS'
    //   518: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   521: d2i
    //   522: iconst_0
    //   523: iconst_0
    //   524: iconst_0
    //   525: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   528: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   531: pop
    //   532: aload #7
    //   534: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   537: ldc 'cnt6'
    //   539: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   542: ldc2_w 5.0
    //   545: dcmpg
    //   546: ifge -> 636
    //   549: aload #7
    //   551: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   554: ldc 'cnt6'
    //   556: aload #7
    //   558: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   561: ldc 'cnt6'
    //   563: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   566: ldc2_w 0.1
    //   569: dadd
    //   570: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   573: aload #7
    //   575: instanceof net/minecraft/world/entity/player/Player
    //   578: ifeq -> 761
    //   581: aload #7
    //   583: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   586: aconst_null
    //   587: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   590: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   593: dup
    //   594: invokespecial <init> : ()V
    //   597: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   600: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   603: getfield PlayerCursePowerChange : D
    //   606: ldc2_w 2.0
    //   609: dsub
    //   610: dstore #55
    //   612: aload #7
    //   614: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   617: aconst_null
    //   618: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   621: dload #55
    //   623: aload #7
    //   625: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   630: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   633: goto -> 761
    //   636: aload #7
    //   638: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   641: ldc 'cnt6'
    //   643: ldc2_w 5.0
    //   646: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   649: aload #7
    //   651: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   654: ldc 'cnt7'
    //   656: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   659: dconst_0
    //   660: dcmpl
    //   661: ifne -> 761
    //   664: aload #7
    //   666: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   669: ldc 'cnt7'
    //   671: dconst_1
    //   672: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   675: aload_0
    //   676: instanceof net/minecraft/world/level/Level
    //   679: ifeq -> 713
    //   682: aload_0
    //   683: checkcast net/minecraft/world/level/Level
    //   686: astore #55
    //   688: aload #55
    //   690: invokevirtual m_5776_ : ()Z
    //   693: ifne -> 713
    //   696: aload #55
    //   698: aconst_null
    //   699: dload #17
    //   701: dload #19
    //   703: dload #21
    //   705: fconst_0
    //   706: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   709: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   712: pop
    //   713: aload_0
    //   714: instanceof net/minecraft/server/level/ServerLevel
    //   717: ifeq -> 761
    //   720: aload_0
    //   721: checkcast net/minecraft/server/level/ServerLevel
    //   724: astore #55
    //   726: aload #55
    //   728: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   731: invokevirtual get : ()Ljava/lang/Object;
    //   734: checkcast net/minecraft/core/particles/SimpleParticleType
    //   737: dload #17
    //   739: dload #19
    //   741: dload #21
    //   743: bipush #20
    //   745: ldc2_w 0.5
    //   748: ldc2_w 0.5
    //   751: ldc2_w 0.5
    //   754: ldc2_w 0.5
    //   757: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   760: pop
    //   761: aload #7
    //   763: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   766: ldc 'cnt6'
    //   768: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   771: ldc2_w 5.0
    //   774: dcmpl
    //   775: iflt -> 872
    //   778: aload_0
    //   779: instanceof net/minecraft/server/level/ServerLevel
    //   782: ifeq -> 828
    //   785: aload_0
    //   786: checkcast net/minecraft/server/level/ServerLevel
    //   789: astore #55
    //   791: aload #55
    //   793: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   796: invokevirtual get : ()Ljava/lang/Object;
    //   799: checkcast net/minecraft/core/particles/SimpleParticleType
    //   802: dload #17
    //   804: aload #7
    //   806: invokevirtual m_20186_ : ()D
    //   809: dload #21
    //   811: iconst_5
    //   812: ldc2_w 0.25
    //   815: ldc2_w 0.1
    //   818: ldc2_w 0.25
    //   821: ldc2_w 0.5
    //   824: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   827: pop
    //   828: aload_0
    //   829: instanceof net/minecraft/server/level/ServerLevel
    //   832: ifeq -> 872
    //   835: aload_0
    //   836: checkcast net/minecraft/server/level/ServerLevel
    //   839: astore #55
    //   841: aload #55
    //   843: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   846: dload #17
    //   848: aload #7
    //   850: invokevirtual m_20186_ : ()D
    //   853: dload #21
    //   855: iconst_2
    //   856: ldc2_w 0.25
    //   859: ldc2_w 0.1
    //   862: ldc2_w 0.25
    //   865: ldc2_w 0.5
    //   868: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   871: pop
    //   872: aload_0
    //   873: instanceof net/minecraft/server/level/ServerLevel
    //   876: ifeq -> 922
    //   879: aload_0
    //   880: checkcast net/minecraft/server/level/ServerLevel
    //   883: astore #55
    //   885: aload #55
    //   887: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   890: invokevirtual get : ()Ljava/lang/Object;
    //   893: checkcast net/minecraft/core/particles/SimpleParticleType
    //   896: dload #17
    //   898: dload #19
    //   900: dload #21
    //   902: iconst_5
    //   903: ldc2_w 0.25
    //   906: ldc2_w 0.1
    //   909: ldc2_w 0.25
    //   912: dload #39
    //   914: ldc2_w 0.1
    //   917: dmul
    //   918: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   921: pop
    //   922: aload #7
    //   924: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   927: ldc 'cnt1'
    //   929: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   932: dconst_1
    //   933: dcmpl
    //   934: iflt -> 2747
    //   937: aload #7
    //   939: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   942: ldc 'cnt1'
    //   944: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   947: dconst_1
    //   948: dcmpl
    //   949: ifne -> 1901
    //   952: aload #7
    //   954: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   957: ldc 'cnt2'
    //   959: aload #7
    //   961: invokevirtual m_146909_ : ()F
    //   964: ldc 90.0
    //   966: fadd
    //   967: f2d
    //   968: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   971: aload_0
    //   972: instanceof net/minecraft/world/level/Level
    //   975: ifeq -> 1007
    //   978: aload_0
    //   979: checkcast net/minecraft/world/level/Level
    //   982: astore #55
    //   984: aload #55
    //   986: invokevirtual m_5776_ : ()Z
    //   989: ifne -> 1007
    //   992: aload #55
    //   994: aconst_null
    //   995: dload_1
    //   996: dload_3
    //   997: dload #5
    //   999: fconst_0
    //   1000: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1003: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1006: pop
    //   1007: aload_0
    //   1008: instanceof net/minecraft/server/level/ServerLevel
    //   1011: ifeq -> 1055
    //   1014: aload_0
    //   1015: checkcast net/minecraft/server/level/ServerLevel
    //   1018: astore #55
    //   1020: aload #55
    //   1022: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1025: invokevirtual get : ()Ljava/lang/Object;
    //   1028: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1031: dload #17
    //   1033: dload #19
    //   1035: dload #21
    //   1037: bipush #10
    //   1039: ldc2_w 0.25
    //   1042: ldc2_w 0.1
    //   1045: ldc2_w 0.25
    //   1048: ldc2_w 0.5
    //   1051: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1054: pop
    //   1055: aload #7
    //   1057: invokevirtual m_146908_ : ()F
    //   1060: f2d
    //   1061: dstore #43
    //   1063: aload #7
    //   1065: invokevirtual m_146909_ : ()F
    //   1068: f2d
    //   1069: dstore #41
    //   1071: aload #7
    //   1073: astore #55
    //   1075: aload #55
    //   1077: aload #7
    //   1079: invokevirtual m_146908_ : ()F
    //   1082: invokevirtual m_146922_ : (F)V
    //   1085: aload #55
    //   1087: aload #7
    //   1089: invokevirtual m_146909_ : ()F
    //   1092: ldc -45.0
    //   1094: invokestatic min : (FF)F
    //   1097: invokevirtual m_146926_ : (F)V
    //   1100: aload #55
    //   1102: aload #55
    //   1104: invokevirtual m_146908_ : ()F
    //   1107: invokevirtual m_5618_ : (F)V
    //   1110: aload #55
    //   1112: aload #55
    //   1114: invokevirtual m_146908_ : ()F
    //   1117: invokevirtual m_5616_ : (F)V
    //   1120: aload #55
    //   1122: aload #55
    //   1124: invokevirtual m_146908_ : ()F
    //   1127: putfield f_19859_ : F
    //   1130: aload #55
    //   1132: aload #55
    //   1134: invokevirtual m_146909_ : ()F
    //   1137: putfield f_19860_ : F
    //   1140: aload #55
    //   1142: instanceof net/minecraft/world/entity/LivingEntity
    //   1145: ifeq -> 1175
    //   1148: aload #55
    //   1150: checkcast net/minecraft/world/entity/LivingEntity
    //   1153: astore #56
    //   1155: aload #56
    //   1157: aload #56
    //   1159: invokevirtual m_146908_ : ()F
    //   1162: putfield f_20884_ : F
    //   1165: aload #56
    //   1167: aload #56
    //   1169: invokevirtual m_146908_ : ()F
    //   1172: putfield f_20886_ : F
    //   1175: aload #7
    //   1177: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1180: ldc_w 'x_power'
    //   1183: aload #7
    //   1185: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1188: getfield f_82479_ : D
    //   1191: ldc2_w 2.0
    //   1194: dmul
    //   1195: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1198: aload #7
    //   1200: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1203: ldc_w 'y_power'
    //   1206: aload #7
    //   1208: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1211: getfield f_82480_ : D
    //   1214: dconst_1
    //   1215: dmul
    //   1216: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1219: aload #7
    //   1221: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1224: ldc_w 'z_power'
    //   1227: aload #7
    //   1229: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1232: getfield f_82481_ : D
    //   1235: ldc2_w 2.0
    //   1238: dmul
    //   1239: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1242: aload #7
    //   1244: new net/minecraft/world/phys/Vec3
    //   1247: dup
    //   1248: aload #7
    //   1250: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1253: ldc_w 'x_power'
    //   1256: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1259: aload #7
    //   1261: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1264: ldc_w 'y_power'
    //   1267: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1270: aload #7
    //   1272: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1275: ldc_w 'z_power'
    //   1278: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1281: invokespecial <init> : (DDD)V
    //   1284: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1287: aload #7
    //   1289: astore #55
    //   1291: aload #55
    //   1293: dload #43
    //   1295: d2f
    //   1296: invokevirtual m_146922_ : (F)V
    //   1299: aload #55
    //   1301: dload #41
    //   1303: d2f
    //   1304: invokevirtual m_146926_ : (F)V
    //   1307: aload #55
    //   1309: aload #55
    //   1311: invokevirtual m_146908_ : ()F
    //   1314: invokevirtual m_5618_ : (F)V
    //   1317: aload #55
    //   1319: aload #55
    //   1321: invokevirtual m_146908_ : ()F
    //   1324: invokevirtual m_5616_ : (F)V
    //   1327: aload #55
    //   1329: aload #55
    //   1331: invokevirtual m_146908_ : ()F
    //   1334: putfield f_19859_ : F
    //   1337: aload #55
    //   1339: aload #55
    //   1341: invokevirtual m_146909_ : ()F
    //   1344: putfield f_19860_ : F
    //   1347: aload #55
    //   1349: instanceof net/minecraft/world/entity/LivingEntity
    //   1352: ifeq -> 1382
    //   1355: aload #55
    //   1357: checkcast net/minecraft/world/entity/LivingEntity
    //   1360: astore #56
    //   1362: aload #56
    //   1364: aload #56
    //   1366: invokevirtual m_146908_ : ()F
    //   1369: putfield f_20884_ : F
    //   1372: aload #56
    //   1374: aload #56
    //   1376: invokevirtual m_146908_ : ()F
    //   1379: putfield f_20886_ : F
    //   1382: aload_0
    //   1383: instanceof net/minecraft/world/level/Level
    //   1386: ifeq -> 1481
    //   1389: aload_0
    //   1390: checkcast net/minecraft/world/level/Level
    //   1393: astore #55
    //   1395: aload #55
    //   1397: invokevirtual m_5776_ : ()Z
    //   1400: ifne -> 1445
    //   1403: aload #55
    //   1405: aconst_null
    //   1406: dload_1
    //   1407: dload_3
    //   1408: dload #5
    //   1410: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1413: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1416: new net/minecraft/resources/ResourceLocation
    //   1419: dup
    //   1420: ldc_w 'entity.player.attack.sweep'
    //   1423: invokespecial <init> : (Ljava/lang/String;)V
    //   1426: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1431: checkcast net/minecraft/sounds/SoundEvent
    //   1434: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1437: fconst_1
    //   1438: fconst_1
    //   1439: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1442: goto -> 1481
    //   1445: aload #55
    //   1447: dload_1
    //   1448: dload_3
    //   1449: dload #5
    //   1451: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1454: new net/minecraft/resources/ResourceLocation
    //   1457: dup
    //   1458: ldc_w 'entity.player.attack.sweep'
    //   1461: invokespecial <init> : (Ljava/lang/String;)V
    //   1464: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1469: checkcast net/minecraft/sounds/SoundEvent
    //   1472: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1475: fconst_1
    //   1476: fconst_1
    //   1477: iconst_0
    //   1478: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1481: aload_0
    //   1482: instanceof net/minecraft/world/level/Level
    //   1485: ifeq -> 1580
    //   1488: aload_0
    //   1489: checkcast net/minecraft/world/level/Level
    //   1492: astore #55
    //   1494: aload #55
    //   1496: invokevirtual m_5776_ : ()Z
    //   1499: ifne -> 1544
    //   1502: aload #55
    //   1504: aconst_null
    //   1505: dload_1
    //   1506: dload_3
    //   1507: dload #5
    //   1509: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1512: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1515: new net/minecraft/resources/ResourceLocation
    //   1518: dup
    //   1519: ldc_w 'entity.blaze.shoot'
    //   1522: invokespecial <init> : (Ljava/lang/String;)V
    //   1525: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1530: checkcast net/minecraft/sounds/SoundEvent
    //   1533: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1536: fconst_2
    //   1537: fconst_1
    //   1538: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1541: goto -> 1580
    //   1544: aload #55
    //   1546: dload_1
    //   1547: dload_3
    //   1548: dload #5
    //   1550: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1553: new net/minecraft/resources/ResourceLocation
    //   1556: dup
    //   1557: ldc_w 'entity.blaze.shoot'
    //   1560: invokespecial <init> : (Ljava/lang/String;)V
    //   1563: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1568: checkcast net/minecraft/sounds/SoundEvent
    //   1571: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1574: fconst_2
    //   1575: fconst_1
    //   1576: iconst_0
    //   1577: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1580: aload #7
    //   1582: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1585: ldc 'cnt6'
    //   1587: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1590: ldc2_w 2.5
    //   1593: dcmpl
    //   1594: iflt -> 1816
    //   1597: aload_0
    //   1598: instanceof net/minecraft/world/level/Level
    //   1601: ifeq -> 1700
    //   1604: aload_0
    //   1605: checkcast net/minecraft/world/level/Level
    //   1608: astore #55
    //   1610: aload #55
    //   1612: invokevirtual m_5776_ : ()Z
    //   1615: ifne -> 1662
    //   1618: aload #55
    //   1620: aconst_null
    //   1621: dload_1
    //   1622: dload_3
    //   1623: dload #5
    //   1625: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1628: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1631: new net/minecraft/resources/ResourceLocation
    //   1634: dup
    //   1635: ldc_w 'entity.blaze.shoot'
    //   1638: invokespecial <init> : (Ljava/lang/String;)V
    //   1641: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1646: checkcast net/minecraft/sounds/SoundEvent
    //   1649: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1652: fconst_2
    //   1653: ldc_w 0.5
    //   1656: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1659: goto -> 1700
    //   1662: aload #55
    //   1664: dload_1
    //   1665: dload_3
    //   1666: dload #5
    //   1668: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1671: new net/minecraft/resources/ResourceLocation
    //   1674: dup
    //   1675: ldc_w 'entity.blaze.shoot'
    //   1678: invokespecial <init> : (Ljava/lang/String;)V
    //   1681: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1686: checkcast net/minecraft/sounds/SoundEvent
    //   1689: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1692: fconst_2
    //   1693: ldc_w 0.5
    //   1696: iconst_0
    //   1697: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1700: aload #7
    //   1702: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1705: ldc 'cnt6'
    //   1707: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1710: ldc2_w 5.0
    //   1713: dcmpl
    //   1714: iflt -> 1816
    //   1717: aload_0
    //   1718: instanceof net/minecraft/world/level/Level
    //   1721: ifeq -> 1816
    //   1724: aload_0
    //   1725: checkcast net/minecraft/world/level/Level
    //   1728: astore #55
    //   1730: aload #55
    //   1732: invokevirtual m_5776_ : ()Z
    //   1735: ifne -> 1780
    //   1738: aload #55
    //   1740: aconst_null
    //   1741: dload_1
    //   1742: dload_3
    //   1743: dload #5
    //   1745: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1748: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1751: new net/minecraft/resources/ResourceLocation
    //   1754: dup
    //   1755: ldc_w 'jujutsucraft:sword_sweep'
    //   1758: invokespecial <init> : (Ljava/lang/String;)V
    //   1761: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1766: checkcast net/minecraft/sounds/SoundEvent
    //   1769: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1772: fconst_1
    //   1773: fconst_1
    //   1774: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1777: goto -> 1816
    //   1780: aload #55
    //   1782: dload_1
    //   1783: dload_3
    //   1784: dload #5
    //   1786: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1789: new net/minecraft/resources/ResourceLocation
    //   1792: dup
    //   1793: ldc_w 'jujutsucraft:sword_sweep'
    //   1796: invokespecial <init> : (Ljava/lang/String;)V
    //   1799: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1804: checkcast net/minecraft/sounds/SoundEvent
    //   1807: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1810: fconst_1
    //   1811: fconst_1
    //   1812: iconst_0
    //   1813: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1816: aload #7
    //   1818: instanceof net/minecraft/world/entity/LivingEntity
    //   1821: ifeq -> 1840
    //   1824: aload #7
    //   1826: checkcast net/minecraft/world/entity/LivingEntity
    //   1829: astore #55
    //   1831: aload #55
    //   1833: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1836: iconst_1
    //   1837: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1840: aload #7
    //   1842: instanceof net/minecraft/world/entity/LivingEntity
    //   1845: ifeq -> 1895
    //   1848: aload #7
    //   1850: checkcast net/minecraft/world/entity/LivingEntity
    //   1853: astore #55
    //   1855: aload #55
    //   1857: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1860: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1863: invokevirtual get : ()Ljava/lang/Object;
    //   1866: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1869: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1872: ifeq -> 1895
    //   1875: aload #55
    //   1877: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1880: invokevirtual get : ()Ljava/lang/Object;
    //   1883: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1886: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1889: ldc2_w 101.0
    //   1892: invokevirtual m_22100_ : (D)V
    //   1895: aload_0
    //   1896: aload #7
    //   1898: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1901: aload #7
    //   1903: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1906: ldc 'cnt1'
    //   1908: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1911: ldc2_w 8.0
    //   1914: dcmpg
    //   1915: ifgt -> 2707
    //   1918: aload #7
    //   1920: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1923: ldc_w 'x_knockback'
    //   1926: aload #7
    //   1928: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1931: ldc_w 'x_power'
    //   1934: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1937: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1940: aload #7
    //   1942: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1945: ldc_w 'y_knockback'
    //   1948: dconst_1
    //   1949: dload #39
    //   1951: dmul
    //   1952: aload #7
    //   1954: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1957: ldc_w 'y_power'
    //   1960: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1963: invokestatic max : (DD)D
    //   1966: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1969: aload #7
    //   1971: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1974: ldc_w 'z_knockback'
    //   1977: aload #7
    //   1979: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1982: ldc_w 'z_power'
    //   1985: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1988: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1991: iconst_0
    //   1992: istore #55
    //   1994: iload #55
    //   1996: bipush #8
    //   1998: if_icmpge -> 2671
    //   2001: ldc2_w 1.5
    //   2004: dstore #11
    //   2006: aload #7
    //   2008: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2011: ldc 'cnt2'
    //   2013: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2016: invokestatic toRadians : (D)D
    //   2019: dstore #13
    //   2021: aload #7
    //   2023: invokevirtual m_146908_ : ()F
    //   2026: ldc 90.0
    //   2028: fadd
    //   2029: f2d
    //   2030: invokestatic toRadians : (D)D
    //   2033: dstore #29
    //   2035: iconst_0
    //   2036: istore #56
    //   2038: iload #56
    //   2040: ldc2_w 3.0
    //   2043: dload #53
    //   2045: dmul
    //   2046: d2i
    //   2047: if_icmpge -> 2416
    //   2050: iconst_0
    //   2051: istore #57
    //   2053: iload #57
    //   2055: iconst_2
    //   2056: if_icmpge -> 2189
    //   2059: aload #7
    //   2061: invokevirtual m_20185_ : ()D
    //   2064: dload #13
    //   2066: invokestatic cos : (D)D
    //   2069: dload #29
    //   2071: invokestatic cos : (D)D
    //   2074: dmul
    //   2075: dload #11
    //   2077: dmul
    //   2078: dadd
    //   2079: dstore #17
    //   2081: aload #7
    //   2083: invokevirtual m_20186_ : ()D
    //   2086: aload #7
    //   2088: invokevirtual m_20206_ : ()F
    //   2091: f2d
    //   2092: ldc2_w 0.75
    //   2095: dmul
    //   2096: dadd
    //   2097: dload #13
    //   2099: invokestatic sin : (D)D
    //   2102: ldc2_w -1.0
    //   2105: dmul
    //   2106: dload #11
    //   2108: dmul
    //   2109: dadd
    //   2110: dstore #19
    //   2112: aload #7
    //   2114: invokevirtual m_20189_ : ()D
    //   2117: dload #13
    //   2119: invokestatic cos : (D)D
    //   2122: dload #29
    //   2124: invokestatic sin : (D)D
    //   2127: dmul
    //   2128: dload #11
    //   2130: dmul
    //   2131: dadd
    //   2132: dstore #21
    //   2134: aload_0
    //   2135: dload #53
    //   2137: ldc2_w 0.1
    //   2140: dmul
    //   2141: dconst_1
    //   2142: dload #53
    //   2144: dmul
    //   2145: ldc2_w 10.0
    //   2148: ldc2_w 4.0
    //   2151: dload #17
    //   2153: dload #17
    //   2155: dconst_0
    //   2156: dadd
    //   2157: dload #19
    //   2159: dload #19
    //   2161: dconst_1
    //   2162: dadd
    //   2163: dload #21
    //   2165: dload #21
    //   2167: dconst_0
    //   2168: dadd
    //   2169: ldc_w 'jujutsucraft:particle_curse_power_blue'
    //   2172: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   2175: dload #11
    //   2177: ldc2_w 0.6
    //   2180: dadd
    //   2181: dstore #11
    //   2183: iinc #57, 1
    //   2186: goto -> 2053
    //   2189: aload #7
    //   2191: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2194: ldc 'Damage'
    //   2196: ldc2_w 12.5
    //   2199: dload #39
    //   2201: dmul
    //   2202: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2205: aload #7
    //   2207: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2210: ldc_w 'Range'
    //   2213: ldc2_w 3.0
    //   2216: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2219: aload #7
    //   2221: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2224: ldc_w 'knockback'
    //   2227: ldc2_w 0.5
    //   2230: dload #39
    //   2232: dmul
    //   2233: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2236: aload #7
    //   2238: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2241: ldc_w 'effect'
    //   2244: ldc2_w 5.0
    //   2247: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2250: aload #7
    //   2252: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2255: ldc_w 'projectile_type'
    //   2258: dconst_1
    //   2259: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2262: aload #7
    //   2264: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2267: ldc_w 'attack'
    //   2270: iconst_1
    //   2271: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2274: aload_0
    //   2275: dload #17
    //   2277: dload #19
    //   2279: dload #21
    //   2281: aload #7
    //   2283: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2286: aload_0
    //   2287: dload #17
    //   2289: dload #19
    //   2291: dload #21
    //   2293: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2296: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   2301: invokevirtual m_60815_ : ()Z
    //   2304: ifeq -> 2410
    //   2307: aload #7
    //   2309: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2312: ldc_w 'BlockDamage'
    //   2315: ldc2_w 0.25
    //   2318: aload #7
    //   2320: instanceof net/minecraft/world/entity/LivingEntity
    //   2323: ifeq -> 2358
    //   2326: aload #7
    //   2328: checkcast net/minecraft/world/entity/LivingEntity
    //   2331: astore #57
    //   2333: aload #57
    //   2335: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2338: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2341: ifeq -> 2358
    //   2344: aload #57
    //   2346: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2349: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2352: invokevirtual m_19564_ : ()I
    //   2355: goto -> 2359
    //   2358: iconst_0
    //   2359: i2d
    //   2360: ldc2_w 0.5
    //   2363: dmul
    //   2364: dadd
    //   2365: dload #39
    //   2367: dmul
    //   2368: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2371: aload #7
    //   2373: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2376: ldc_w 'BlockRange'
    //   2379: dconst_1
    //   2380: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2383: aload #7
    //   2385: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2388: ldc_w 'noEffect'
    //   2391: iconst_1
    //   2392: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2395: aload_0
    //   2396: dload #17
    //   2398: dload #19
    //   2400: dload #21
    //   2402: aload #7
    //   2404: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2407: iconst_1
    //   2408: istore #10
    //   2410: iinc #56, 1
    //   2413: goto -> 2038
    //   2416: iload #10
    //   2418: ifeq -> 2641
    //   2421: iconst_0
    //   2422: istore #10
    //   2424: aload_0
    //   2425: instanceof net/minecraft/server/level/ServerLevel
    //   2428: ifeq -> 2481
    //   2431: aload_0
    //   2432: checkcast net/minecraft/server/level/ServerLevel
    //   2435: astore #56
    //   2437: aload #56
    //   2439: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2442: invokevirtual get : ()Ljava/lang/Object;
    //   2445: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2448: dload #17
    //   2450: dload #19
    //   2452: dload #21
    //   2454: ldc2_w 15.0
    //   2457: dload #53
    //   2459: dmul
    //   2460: d2i
    //   2461: ldc2_w 0.3
    //   2464: dload #53
    //   2466: dmul
    //   2467: ldc2_w 0.3
    //   2470: ldc2_w 0.3
    //   2473: dload #53
    //   2475: dmul
    //   2476: dconst_1
    //   2477: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2480: pop
    //   2481: aload_0
    //   2482: instanceof net/minecraft/server/level/ServerLevel
    //   2485: ifeq -> 2534
    //   2488: aload_0
    //   2489: checkcast net/minecraft/server/level/ServerLevel
    //   2492: astore #56
    //   2494: aload #56
    //   2496: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2499: dload #17
    //   2501: dload #19
    //   2503: dload #21
    //   2505: ldc2_w 4.0
    //   2508: dload #53
    //   2510: dmul
    //   2511: d2i
    //   2512: ldc2_w 0.3
    //   2515: dload #53
    //   2517: dmul
    //   2518: ldc2_w 0.3
    //   2521: ldc2_w 0.3
    //   2524: dload #53
    //   2526: dmul
    //   2527: ldc2_w 0.5
    //   2530: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2533: pop
    //   2534: aload_0
    //   2535: instanceof net/minecraft/world/level/Level
    //   2538: ifeq -> 2641
    //   2541: aload_0
    //   2542: checkcast net/minecraft/world/level/Level
    //   2545: astore #56
    //   2547: aload #56
    //   2549: invokevirtual m_5776_ : ()Z
    //   2552: ifne -> 2601
    //   2555: aload #56
    //   2557: aconst_null
    //   2558: dload #17
    //   2560: dload #19
    //   2562: dload #21
    //   2564: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2567: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2570: new net/minecraft/resources/ResourceLocation
    //   2573: dup
    //   2574: ldc_w 'block.end_gateway.spawn'
    //   2577: invokespecial <init> : (Ljava/lang/String;)V
    //   2580: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2585: checkcast net/minecraft/sounds/SoundEvent
    //   2588: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2591: ldc_w 0.3
    //   2594: fconst_1
    //   2595: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2598: goto -> 2641
    //   2601: aload #56
    //   2603: dload #17
    //   2605: dload #19
    //   2607: dload #21
    //   2609: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2612: new net/minecraft/resources/ResourceLocation
    //   2615: dup
    //   2616: ldc_w 'block.end_gateway.spawn'
    //   2619: invokespecial <init> : (Ljava/lang/String;)V
    //   2622: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2627: checkcast net/minecraft/sounds/SoundEvent
    //   2630: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2633: ldc_w 0.3
    //   2636: fconst_1
    //   2637: iconst_0
    //   2638: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2641: aload #7
    //   2643: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2646: ldc 'cnt2'
    //   2648: aload #7
    //   2650: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2653: ldc 'cnt2'
    //   2655: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2658: ldc2_w 3.0
    //   2661: dsub
    //   2662: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2665: iinc #55, 1
    //   2668: goto -> 1994
    //   2671: aload #7
    //   2673: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2676: ldc_w 'x_knockback'
    //   2679: dconst_0
    //   2680: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2683: aload #7
    //   2685: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2688: ldc_w 'y_knockback'
    //   2691: dconst_0
    //   2692: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2695: aload #7
    //   2697: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2700: ldc_w 'z_knockback'
    //   2703: dconst_0
    //   2704: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2707: aload #7
    //   2709: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2712: ldc 'cnt1'
    //   2714: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2717: ldc2_w 10.0
    //   2720: dcmpl
    //   2721: ifle -> 2735
    //   2724: aload #7
    //   2726: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2729: ldc 'skill'
    //   2731: dconst_0
    //   2732: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2735: aload #7
    //   2737: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2740: ldc_w 'attack'
    //   2743: iconst_1
    //   2744: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2747: return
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
    //   #40	-> 33
    //   #41	-> 36
    //   #42	-> 39
    //   #43	-> 42
    //   #44	-> 45
    //   #45	-> 48
    //   #46	-> 51
    //   #47	-> 54
    //   #48	-> 57
    //   #49	-> 60
    //   #50	-> 63
    //   #51	-> 66
    //   #52	-> 69
    //   #53	-> 72
    //   #54	-> 75
    //   #55	-> 78
    //   #56	-> 81
    //   #57	-> 99
    //   #58	-> 106
    //   #59	-> 124
    //   #60	-> 131
    //   #61	-> 151
    //   #62	-> 173
    //   #63	-> 179
    //   #64	-> 194
    //   #65	-> 220
    //   #66	-> 240
    //   #67	-> 270
    //   #68	-> 281
    //   #69	-> 305
    //   #70	-> 342
    //   #71	-> 379
    //   #74	-> 390
    //   #75	-> 407
    //   #78	-> 418
    //   #79	-> 431
    //   #82	-> 455
    //   #83	-> 470
    //   #84	-> 496
    //   #85	-> 532
    //   #86	-> 549
    //   #87	-> 573
    //   #89	-> 581
    //   #90	-> 612
    //   #94	-> 633
    //   #97	-> 636
    //   #98	-> 649
    //   #99	-> 664
    //   #100	-> 675
    //   #101	-> 696
    //   #102	-> 713
    //   #103	-> 726
    //   #106	-> 761
    //   #107	-> 778
    //   #108	-> 791
    //   #109	-> 828
    //   #110	-> 841
    //   #112	-> 872
    //   #113	-> 885
    //   #115	-> 922
    //   #116	-> 937
    //   #117	-> 952
    //   #118	-> 971
    //   #119	-> 992
    //   #120	-> 1007
    //   #121	-> 1020
    //   #122	-> 1055
    //   #123	-> 1063
    //   #125	-> 1071
    //   #126	-> 1075
    //   #127	-> 1085
    //   #128	-> 1100
    //   #129	-> 1110
    //   #130	-> 1120
    //   #131	-> 1130
    //   #132	-> 1140
    //   #133	-> 1155
    //   #134	-> 1165
    //   #137	-> 1175
    //   #138	-> 1198
    //   #139	-> 1219
    //   #140	-> 1242
    //   #142	-> 1287
    //   #143	-> 1291
    //   #144	-> 1299
    //   #145	-> 1307
    //   #146	-> 1317
    //   #147	-> 1327
    //   #148	-> 1337
    //   #149	-> 1347
    //   #150	-> 1362
    //   #151	-> 1372
    //   #154	-> 1382
    //   #155	-> 1395
    //   #156	-> 1403
    //   #158	-> 1445
    //   #161	-> 1481
    //   #162	-> 1494
    //   #163	-> 1502
    //   #165	-> 1544
    //   #168	-> 1580
    //   #169	-> 1597
    //   #170	-> 1610
    //   #171	-> 1618
    //   #173	-> 1662
    //   #176	-> 1700
    //   #177	-> 1717
    //   #178	-> 1730
    //   #179	-> 1738
    //   #181	-> 1780
    //   #186	-> 1816
    //   #187	-> 1831
    //   #188	-> 1840
    //   #189	-> 1875
    //   #190	-> 1895
    //   #192	-> 1901
    //   #193	-> 1918
    //   #194	-> 1940
    //   #195	-> 1969
    //   #196	-> 1991
    //   #197	-> 2001
    //   #198	-> 2006
    //   #199	-> 2021
    //   #200	-> 2035
    //   #201	-> 2050
    //   #202	-> 2059
    //   #203	-> 2081
    //   #204	-> 2112
    //   #205	-> 2134
    //   #206	-> 2175
    //   #201	-> 2183
    //   #208	-> 2189
    //   #209	-> 2205
    //   #210	-> 2219
    //   #211	-> 2236
    //   #212	-> 2250
    //   #213	-> 2262
    //   #214	-> 2274
    //   #215	-> 2286
    //   #216	-> 2307
    //   #217	-> 2315
    //   #216	-> 2368
    //   #218	-> 2371
    //   #219	-> 2383
    //   #220	-> 2395
    //   #221	-> 2407
    //   #200	-> 2410
    //   #224	-> 2416
    //   #225	-> 2421
    //   #226	-> 2424
    //   #227	-> 2437
    //   #228	-> 2481
    //   #229	-> 2494
    //   #230	-> 2534
    //   #231	-> 2547
    //   #232	-> 2555
    //   #234	-> 2601
    //   #238	-> 2641
    //   #196	-> 2665
    //   #240	-> 2671
    //   #241	-> 2683
    //   #242	-> 2695
    //   #244	-> 2707
    //   #245	-> 2724
    //   #247	-> 2735
    //   #249	-> 2747
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   209	31	55	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   255	8	55	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   320	8	56	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   357	8	57	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   485	47	55	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   612	21	55	_setval	D
    //   688	25	55	_level	Lnet/minecraft/world/level/Level;
    //   726	35	55	_level	Lnet/minecraft/server/level/ServerLevel;
    //   791	37	55	_level	Lnet/minecraft/server/level/ServerLevel;
    //   841	31	55	_level	Lnet/minecraft/server/level/ServerLevel;
    //   885	37	55	_level	Lnet/minecraft/server/level/ServerLevel;
    //   984	23	55	_level	Lnet/minecraft/world/level/Level;
    //   1020	35	55	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1155	20	56	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1075	100	55	_ent	Lnet/minecraft/world/entity/Entity;
    //   1362	20	56	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1291	91	55	_ent	Lnet/minecraft/world/entity/Entity;
    //   1395	86	55	_level	Lnet/minecraft/world/level/Level;
    //   1494	86	55	_level	Lnet/minecraft/world/level/Level;
    //   1610	90	55	_level	Lnet/minecraft/world/level/Level;
    //   1730	86	55	_level	Lnet/minecraft/world/level/Level;
    //   1831	9	55	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1855	40	55	_livingEntity71	Lnet/minecraft/world/entity/LivingEntity;
    //   2053	136	57	index2	I
    //   2333	25	57	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2038	378	56	index1	I
    //   2437	44	56	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2494	40	56	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2547	94	56	_level	Lnet/minecraft/world/level/Level;
    //   1994	677	55	index0	I
    //   0	2748	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2748	1	x	D
    //   0	2748	3	y	D
    //   0	2748	5	z	D
    //   0	2748	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2739	8	power	Z
    //   12	2736	9	mode_speed	Z
    //   15	2733	10	hitBlock	Z
    //   18	2730	11	dis	D
    //   21	2727	13	rad	D
    //   24	2724	15	tsuki7_mode	D
    //   27	2721	17	x_pos	D
    //   30	2718	19	y_pos	D
    //   33	2715	21	z_pos	D
    //   36	2712	23	x_pos2	D
    //   39	2709	25	y_pos2	D
    //   42	2706	27	z_pos2	D
    //   45	2703	29	rad_now	D
    //   48	2700	31	yaw_now	D
    //   51	2697	33	x_center	D
    //   54	2694	35	y_center	D
    //   57	2691	37	z_center	D
    //   60	2688	39	CNT6	D
    //   63	2685	41	pitch	D
    //   66	2682	43	yaw	D
    //   69	2679	45	distance	D
    //   72	2676	47	y_power	D
    //   75	2673	49	z_power	D
    //   78	2670	51	x_power	D
    //   81	2667	53	range	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueOgi2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */