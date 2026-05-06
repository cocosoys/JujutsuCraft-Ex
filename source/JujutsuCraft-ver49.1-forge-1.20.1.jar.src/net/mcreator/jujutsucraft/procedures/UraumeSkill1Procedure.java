package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class UraumeSkill1Procedure {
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
    //   54: aload_1
    //   55: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   58: ldc 'cnt1'
    //   60: aload_1
    //   61: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   64: ldc 'cnt1'
    //   66: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   69: dconst_1
    //   70: dadd
    //   71: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   74: aload_1
    //   75: invokevirtual m_146908_ : ()F
    //   78: ldc 90.0
    //   80: fadd
    //   81: f2d
    //   82: invokestatic toRadians : (D)D
    //   85: dstore #10
    //   87: aload_1
    //   88: invokevirtual m_146909_ : ()F
    //   91: f2d
    //   92: invokestatic toRadians : (D)D
    //   95: dstore #12
    //   97: aload_1
    //   98: invokevirtual m_20185_ : ()D
    //   101: dload #10
    //   103: invokestatic cos : (D)D
    //   106: dload #12
    //   108: invokestatic cos : (D)D
    //   111: dmul
    //   112: ldc2_w 1.5
    //   115: aload_1
    //   116: invokevirtual m_20205_ : ()F
    //   119: f2d
    //   120: dadd
    //   121: dmul
    //   122: dadd
    //   123: dstore #4
    //   125: aload_1
    //   126: invokevirtual m_20186_ : ()D
    //   129: aload_1
    //   130: invokevirtual m_20206_ : ()F
    //   133: f2d
    //   134: ldc2_w 0.6
    //   137: dmul
    //   138: dadd
    //   139: dload #12
    //   141: invokestatic sin : (D)D
    //   144: ldc2_w -1.0
    //   147: dmul
    //   148: ldc2_w 1.5
    //   151: aload_1
    //   152: invokevirtual m_20205_ : ()F
    //   155: f2d
    //   156: dadd
    //   157: dmul
    //   158: dadd
    //   159: dstore #6
    //   161: aload_1
    //   162: invokevirtual m_20189_ : ()D
    //   165: dload #10
    //   167: invokestatic sin : (D)D
    //   170: dload #12
    //   172: invokestatic cos : (D)D
    //   175: dmul
    //   176: ldc2_w 1.5
    //   179: aload_1
    //   180: invokevirtual m_20205_ : ()F
    //   183: f2d
    //   184: dadd
    //   185: dmul
    //   186: dadd
    //   187: dstore #8
    //   189: aload_1
    //   190: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   193: ldc 'cnt1'
    //   195: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   198: ldc2_w 10.0
    //   201: dcmpg
    //   202: ifge -> 918
    //   205: aload_1
    //   206: instanceof net/minecraft/world/entity/LivingEntity
    //   209: ifeq -> 250
    //   212: aload_1
    //   213: checkcast net/minecraft/world/entity/LivingEntity
    //   216: astore #34
    //   218: aload #34
    //   220: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   223: invokevirtual m_5776_ : ()Z
    //   226: ifne -> 250
    //   229: aload #34
    //   231: new net/minecraft/world/effect/MobEffectInstance
    //   234: dup
    //   235: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   238: bipush #10
    //   240: iconst_4
    //   241: iconst_0
    //   242: iconst_0
    //   243: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   246: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   249: pop
    //   250: aload_1
    //   251: instanceof net/minecraft/world/entity/LivingEntity
    //   254: ifeq -> 309
    //   257: aload_1
    //   258: checkcast net/minecraft/world/entity/LivingEntity
    //   261: astore #34
    //   263: aload #34
    //   265: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   268: invokevirtual m_5776_ : ()Z
    //   271: ifne -> 309
    //   274: aload #34
    //   276: new net/minecraft/world/effect/MobEffectInstance
    //   279: dup
    //   280: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   283: invokevirtual get : ()Ljava/lang/Object;
    //   286: checkcast net/minecraft/world/effect/MobEffect
    //   289: aload_1
    //   290: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   293: ldc 'COOLDOWN_TICKS'
    //   295: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   298: d2i
    //   299: iconst_0
    //   300: iconst_0
    //   301: iconst_0
    //   302: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   305: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   308: pop
    //   309: aload_1
    //   310: instanceof net/minecraft/world/entity/Mob
    //   313: ifeq -> 330
    //   316: aload_1
    //   317: checkcast net/minecraft/world/entity/Mob
    //   320: astore #34
    //   322: aload #34
    //   324: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   327: goto -> 331
    //   330: aconst_null
    //   331: instanceof net/minecraft/world/entity/LivingEntity
    //   334: ifeq -> 532
    //   337: aload_1
    //   338: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   341: ldc 'PRESS_Z'
    //   343: iconst_0
    //   344: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   347: aload_1
    //   348: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   351: ldc2_w 8.0
    //   354: dcmpl
    //   355: ifle -> 506
    //   358: aload_1
    //   359: instanceof net/minecraft/world/entity/Mob
    //   362: ifeq -> 379
    //   365: aload_1
    //   366: checkcast net/minecraft/world/entity/Mob
    //   369: astore #35
    //   371: aload #35
    //   373: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   376: goto -> 380
    //   379: aconst_null
    //   380: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   383: ldc 'skill'
    //   385: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   388: dconst_0
    //   389: dcmpl
    //   390: ifeq -> 496
    //   393: aload_1
    //   394: instanceof net/minecraft/world/entity/Mob
    //   397: ifeq -> 414
    //   400: aload_1
    //   401: checkcast net/minecraft/world/entity/Mob
    //   404: astore #36
    //   406: aload #36
    //   408: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   411: goto -> 415
    //   414: aconst_null
    //   415: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   418: ldc 'skill'
    //   420: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   423: dconst_0
    //   424: dcmpl
    //   425: ifeq -> 461
    //   428: aload_1
    //   429: instanceof net/minecraft/world/entity/Mob
    //   432: ifeq -> 449
    //   435: aload_1
    //   436: checkcast net/minecraft/world/entity/Mob
    //   439: astore #37
    //   441: aload #37
    //   443: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   446: goto -> 450
    //   449: aconst_null
    //   450: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   453: ldc 'attack'
    //   455: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   458: ifne -> 496
    //   461: aload_1
    //   462: instanceof net/minecraft/world/entity/Mob
    //   465: ifeq -> 482
    //   468: aload_1
    //   469: checkcast net/minecraft/world/entity/Mob
    //   472: astore #38
    //   474: aload #38
    //   476: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   479: goto -> 483
    //   482: aconst_null
    //   483: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   486: ldc 'Damage'
    //   488: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   491: dconst_0
    //   492: dcmpl
    //   493: ifne -> 506
    //   496: aload_1
    //   497: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   500: ldc 'PRESS_Z'
    //   502: iconst_1
    //   503: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   506: aload_1
    //   507: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   510: ldc 'cnt6'
    //   512: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   515: ldc2_w 5.0
    //   518: dcmpl
    //   519: iflt -> 532
    //   522: aload_1
    //   523: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   526: ldc 'PRESS_Z'
    //   528: iconst_0
    //   529: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   532: aload_1
    //   533: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   536: ldc 'PRESS_Z'
    //   538: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   541: ifeq -> 568
    //   544: aload_1
    //   545: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   548: ldc 'cnt1'
    //   550: aload_1
    //   551: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   554: ldc 'cnt1'
    //   556: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   559: ldc2_w 8.0
    //   562: invokestatic min : (DD)D
    //   565: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   568: aload_1
    //   569: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   572: ldc 'cnt1'
    //   574: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   577: ldc2_w 8.0
    //   580: dcmpl
    //   581: iflt -> 918
    //   584: aload_1
    //   585: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   588: ldc 'cnt6'
    //   590: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   593: ldc2_w 5.0
    //   596: dcmpg
    //   597: ifge -> 714
    //   600: aload_1
    //   601: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   604: ldc 'cnt6'
    //   606: aload_1
    //   607: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   610: ldc 'cnt6'
    //   612: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   615: ldc2_w 0.1
    //   618: dadd
    //   619: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   622: aload_1
    //   623: instanceof net/minecraft/world/entity/player/Player
    //   626: ifeq -> 678
    //   629: aload_1
    //   630: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   633: aconst_null
    //   634: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   637: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   640: dup
    //   641: invokespecial <init> : ()V
    //   644: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   647: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   650: getfield PlayerCursePowerChange : D
    //   653: ldc2_w 2.0
    //   656: dsub
    //   657: dstore #34
    //   659: aload_1
    //   660: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   663: aconst_null
    //   664: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   667: dload #34
    //   669: aload_1
    //   670: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   675: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   678: aload_0
    //   679: instanceof net/minecraft/server/level/ServerLevel
    //   682: ifeq -> 711
    //   685: aload_0
    //   686: checkcast net/minecraft/server/level/ServerLevel
    //   689: astore #34
    //   691: aload #34
    //   693: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   696: dload #4
    //   698: dload #6
    //   700: dload #8
    //   702: iconst_1
    //   703: dconst_0
    //   704: dconst_0
    //   705: dconst_0
    //   706: dconst_0
    //   707: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   710: pop
    //   711: goto -> 863
    //   714: aload_1
    //   715: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   718: ldc 'cnt6'
    //   720: ldc2_w 5.0
    //   723: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   726: aload_1
    //   727: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   730: ldc 'cnt7'
    //   732: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   735: dconst_0
    //   736: dcmpl
    //   737: ifne -> 830
    //   740: aload_1
    //   741: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   744: ldc 'cnt7'
    //   746: dconst_1
    //   747: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   750: aload_0
    //   751: instanceof net/minecraft/world/level/Level
    //   754: ifeq -> 788
    //   757: aload_0
    //   758: checkcast net/minecraft/world/level/Level
    //   761: astore #34
    //   763: aload #34
    //   765: invokevirtual m_5776_ : ()Z
    //   768: ifne -> 788
    //   771: aload #34
    //   773: aconst_null
    //   774: dload #4
    //   776: dload #6
    //   778: dload #8
    //   780: fconst_0
    //   781: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   784: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   787: pop
    //   788: aload_0
    //   789: instanceof net/minecraft/server/level/ServerLevel
    //   792: ifeq -> 830
    //   795: aload_0
    //   796: checkcast net/minecraft/server/level/ServerLevel
    //   799: astore #34
    //   801: aload #34
    //   803: getstatic net/minecraft/core/particles/ParticleTypes.f_123815_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   806: dload #4
    //   808: dload #6
    //   810: dload #8
    //   812: bipush #10
    //   814: ldc2_w 0.1
    //   817: ldc2_w 0.1
    //   820: ldc2_w 0.1
    //   823: ldc2_w 0.5
    //   826: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   829: pop
    //   830: aload_0
    //   831: instanceof net/minecraft/server/level/ServerLevel
    //   834: ifeq -> 863
    //   837: aload_0
    //   838: checkcast net/minecraft/server/level/ServerLevel
    //   841: astore #34
    //   843: aload #34
    //   845: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   848: dload #4
    //   850: dload #6
    //   852: dload #8
    //   854: iconst_1
    //   855: dconst_0
    //   856: dconst_0
    //   857: dconst_0
    //   858: dconst_0
    //   859: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   862: pop
    //   863: aload_1
    //   864: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   867: ldc 'cnt6'
    //   869: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   872: ldc2_w 5.0
    //   875: dcmpl
    //   876: iflt -> 918
    //   879: aload_0
    //   880: instanceof net/minecraft/server/level/ServerLevel
    //   883: ifeq -> 918
    //   886: aload_0
    //   887: checkcast net/minecraft/server/level/ServerLevel
    //   890: astore #34
    //   892: aload #34
    //   894: getstatic net/minecraft/core/particles/ParticleTypes.f_123815_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   897: dload #4
    //   899: dload #6
    //   901: dload #8
    //   903: iconst_1
    //   904: ldc2_w 0.1
    //   907: ldc2_w 0.1
    //   910: ldc2_w 0.1
    //   913: dconst_0
    //   914: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   917: pop
    //   918: aload_1
    //   919: instanceof net/minecraft/world/entity/Mob
    //   922: ifeq -> 939
    //   925: aload_1
    //   926: checkcast net/minecraft/world/entity/Mob
    //   929: astore #34
    //   931: aload #34
    //   933: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   936: goto -> 940
    //   939: aconst_null
    //   940: instanceof net/minecraft/world/entity/LivingEntity
    //   943: ifeq -> 1112
    //   946: aload_1
    //   947: instanceof net/minecraft/world/entity/LivingEntity
    //   950: ifeq -> 992
    //   953: aload_1
    //   954: checkcast net/minecraft/world/entity/LivingEntity
    //   957: astore #35
    //   959: aload #35
    //   961: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   964: invokevirtual m_5776_ : ()Z
    //   967: ifne -> 992
    //   970: aload #35
    //   972: new net/minecraft/world/effect/MobEffectInstance
    //   975: dup
    //   976: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   979: bipush #10
    //   981: bipush #9
    //   983: iconst_0
    //   984: iconst_0
    //   985: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   988: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   991: pop
    //   992: aload_1
    //   993: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   996: new net/minecraft/world/phys/Vec3
    //   999: dup
    //   1000: aload_1
    //   1001: instanceof net/minecraft/world/entity/Mob
    //   1004: ifeq -> 1021
    //   1007: aload_1
    //   1008: checkcast net/minecraft/world/entity/Mob
    //   1011: astore #35
    //   1013: aload #35
    //   1015: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1018: goto -> 1022
    //   1021: aconst_null
    //   1022: invokevirtual m_20185_ : ()D
    //   1025: aload_1
    //   1026: instanceof net/minecraft/world/entity/Mob
    //   1029: ifeq -> 1046
    //   1032: aload_1
    //   1033: checkcast net/minecraft/world/entity/Mob
    //   1036: astore #36
    //   1038: aload #36
    //   1040: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1043: goto -> 1047
    //   1046: aconst_null
    //   1047: invokevirtual m_20186_ : ()D
    //   1050: aload_1
    //   1051: instanceof net/minecraft/world/entity/Mob
    //   1054: ifeq -> 1071
    //   1057: aload_1
    //   1058: checkcast net/minecraft/world/entity/Mob
    //   1061: astore #35
    //   1063: aload #35
    //   1065: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1068: goto -> 1072
    //   1071: aconst_null
    //   1072: invokevirtual m_20206_ : ()F
    //   1075: f2d
    //   1076: ldc2_w 0.5
    //   1079: dmul
    //   1080: dadd
    //   1081: aload_1
    //   1082: instanceof net/minecraft/world/entity/Mob
    //   1085: ifeq -> 1102
    //   1088: aload_1
    //   1089: checkcast net/minecraft/world/entity/Mob
    //   1092: astore #35
    //   1094: aload #35
    //   1096: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1099: goto -> 1103
    //   1102: aconst_null
    //   1103: invokevirtual m_20189_ : ()D
    //   1106: invokespecial <init> : (DDD)V
    //   1109: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   1112: dconst_1
    //   1113: aload_1
    //   1114: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1117: ldc 'cnt6'
    //   1119: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1122: ldc2_w 0.1
    //   1125: dmul
    //   1126: dadd
    //   1127: dstore #22
    //   1129: aload_1
    //   1130: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1133: ldc 'cnt1'
    //   1135: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1138: ldc2_w 10.0
    //   1141: dcmpl
    //   1142: iflt -> 2533
    //   1145: aload_1
    //   1146: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1149: ldc_w 'cnt2'
    //   1152: aload_1
    //   1153: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1156: ldc_w 'cnt2'
    //   1159: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1162: dconst_1
    //   1163: dadd
    //   1164: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1167: dconst_1
    //   1168: aload_1
    //   1169: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1172: ldc_w 'cnt2'
    //   1175: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1178: ldc2_w 0.15
    //   1181: dmul
    //   1182: ldc2_w 0.25
    //   1185: dadd
    //   1186: invokestatic min : (DD)D
    //   1189: dstore #16
    //   1191: aload_1
    //   1192: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1195: ldc 'cnt1'
    //   1197: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1200: ldc2_w 10.0
    //   1203: dcmpl
    //   1204: ifne -> 1861
    //   1207: aload_1
    //   1208: instanceof net/minecraft/world/entity/LivingEntity
    //   1211: ifeq -> 1229
    //   1214: aload_1
    //   1215: checkcast net/minecraft/world/entity/LivingEntity
    //   1218: astore #34
    //   1220: aload #34
    //   1222: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1225: iconst_1
    //   1226: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1229: aload_1
    //   1230: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1233: ldc 'cnt7'
    //   1235: aload_1
    //   1236: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1239: getfield f_82479_ : D
    //   1242: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1245: aload_1
    //   1246: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1249: ldc_w 'cnt8'
    //   1252: aload_1
    //   1253: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1256: getfield f_82480_ : D
    //   1259: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1262: aload_1
    //   1263: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1266: ldc_w 'cnt9'
    //   1269: aload_1
    //   1270: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1273: getfield f_82481_ : D
    //   1276: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1279: aload_1
    //   1280: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1283: ldc_w 'x_pos'
    //   1286: dload #4
    //   1288: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1291: aload_1
    //   1292: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1295: ldc_w 'y_pos'
    //   1298: dload #6
    //   1300: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1303: aload_1
    //   1304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1307: ldc_w 'z_pos'
    //   1310: dload #8
    //   1312: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1315: aload_1
    //   1316: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1319: ldc_w 'cnt3'
    //   1322: dload #4
    //   1324: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1327: aload_1
    //   1328: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1331: ldc_w 'cnt4'
    //   1334: dload #6
    //   1336: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1339: aload_1
    //   1340: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1343: ldc_w 'cnt5'
    //   1346: dload #8
    //   1348: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1351: aload_1
    //   1352: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1355: ldc_w 'x_pos'
    //   1358: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1361: dstore #4
    //   1363: aload_1
    //   1364: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1367: ldc_w 'y_pos'
    //   1370: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1373: dstore #6
    //   1375: aload_1
    //   1376: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1379: ldc_w 'z_pos'
    //   1382: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1385: dstore #8
    //   1387: aload_1
    //   1388: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1391: ldc_w 'BlockRange'
    //   1394: ldc2_w 6.0
    //   1397: dload #22
    //   1399: dmul
    //   1400: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1403: aload_0
    //   1404: dload #4
    //   1406: dload #6
    //   1408: dload #8
    //   1410: aload_1
    //   1411: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1414: aload_1
    //   1415: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1418: ldc 'Damage'
    //   1420: ldc2_w 12.0
    //   1423: dload #22
    //   1425: dmul
    //   1426: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1429: aload_1
    //   1430: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1433: ldc_w 'Range'
    //   1436: ldc2_w 6.0
    //   1439: dload #22
    //   1441: dmul
    //   1442: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1445: aload_1
    //   1446: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1449: ldc_w 'knockback'
    //   1452: ldc2_w 0.01
    //   1455: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1458: aload_1
    //   1459: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1462: ldc_w 'effect'
    //   1465: ldc2_w 14.0
    //   1468: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1471: aload_0
    //   1472: dload #4
    //   1474: dload #6
    //   1476: dload #8
    //   1478: aload_1
    //   1479: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1482: aload_0
    //   1483: instanceof net/minecraft/world/level/Level
    //   1486: ifeq -> 1589
    //   1489: aload_0
    //   1490: checkcast net/minecraft/world/level/Level
    //   1493: astore #34
    //   1495: aload #34
    //   1497: invokevirtual m_5776_ : ()Z
    //   1500: ifne -> 1549
    //   1503: aload #34
    //   1505: aconst_null
    //   1506: dload #4
    //   1508: dload #6
    //   1510: dload #8
    //   1512: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1515: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1518: new net/minecraft/resources/ResourceLocation
    //   1521: dup
    //   1522: ldc_w 'jujutsucraft:ice_generate'
    //   1525: invokespecial <init> : (Ljava/lang/String;)V
    //   1528: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1533: checkcast net/minecraft/sounds/SoundEvent
    //   1536: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1539: dload #22
    //   1541: d2f
    //   1542: fconst_1
    //   1543: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1546: goto -> 1589
    //   1549: aload #34
    //   1551: dload #4
    //   1553: dload #6
    //   1555: dload #8
    //   1557: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1560: new net/minecraft/resources/ResourceLocation
    //   1563: dup
    //   1564: ldc_w 'jujutsucraft:ice_generate'
    //   1567: invokespecial <init> : (Ljava/lang/String;)V
    //   1570: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1575: checkcast net/minecraft/sounds/SoundEvent
    //   1578: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1581: dload #22
    //   1583: d2f
    //   1584: fconst_1
    //   1585: iconst_0
    //   1586: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1589: aload_0
    //   1590: instanceof net/minecraft/world/level/Level
    //   1593: ifeq -> 1696
    //   1596: aload_0
    //   1597: checkcast net/minecraft/world/level/Level
    //   1600: astore #34
    //   1602: aload #34
    //   1604: invokevirtual m_5776_ : ()Z
    //   1607: ifne -> 1656
    //   1610: aload #34
    //   1612: aconst_null
    //   1613: dload #4
    //   1615: dload #6
    //   1617: dload #8
    //   1619: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1622: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1625: new net/minecraft/resources/ResourceLocation
    //   1628: dup
    //   1629: ldc_w 'entity.player.attack.sweep'
    //   1632: invokespecial <init> : (Ljava/lang/String;)V
    //   1635: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1640: checkcast net/minecraft/sounds/SoundEvent
    //   1643: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1646: dload #22
    //   1648: d2f
    //   1649: fconst_1
    //   1650: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1653: goto -> 1696
    //   1656: aload #34
    //   1658: dload #4
    //   1660: dload #6
    //   1662: dload #8
    //   1664: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1667: new net/minecraft/resources/ResourceLocation
    //   1670: dup
    //   1671: ldc_w 'entity.player.attack.sweep'
    //   1674: invokespecial <init> : (Ljava/lang/String;)V
    //   1677: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1682: checkcast net/minecraft/sounds/SoundEvent
    //   1685: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1688: dload #22
    //   1690: d2f
    //   1691: fconst_1
    //   1692: iconst_0
    //   1693: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1696: aload_0
    //   1697: instanceof net/minecraft/world/level/Level
    //   1700: ifeq -> 1803
    //   1703: aload_0
    //   1704: checkcast net/minecraft/world/level/Level
    //   1707: astore #34
    //   1709: aload #34
    //   1711: invokevirtual m_5776_ : ()Z
    //   1714: ifne -> 1763
    //   1717: aload #34
    //   1719: aconst_null
    //   1720: dload #4
    //   1722: dload #6
    //   1724: dload #8
    //   1726: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1729: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1732: new net/minecraft/resources/ResourceLocation
    //   1735: dup
    //   1736: ldc_w 'entity.wither.shoot'
    //   1739: invokespecial <init> : (Ljava/lang/String;)V
    //   1742: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1747: checkcast net/minecraft/sounds/SoundEvent
    //   1750: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1753: dload #22
    //   1755: d2f
    //   1756: fconst_1
    //   1757: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1760: goto -> 1803
    //   1763: aload #34
    //   1765: dload #4
    //   1767: dload #6
    //   1769: dload #8
    //   1771: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1774: new net/minecraft/resources/ResourceLocation
    //   1777: dup
    //   1778: ldc_w 'entity.wither.shoot'
    //   1781: invokespecial <init> : (Ljava/lang/String;)V
    //   1784: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1789: checkcast net/minecraft/sounds/SoundEvent
    //   1792: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1795: dload #22
    //   1797: d2f
    //   1798: fconst_1
    //   1799: iconst_0
    //   1800: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1803: aload_1
    //   1804: instanceof net/minecraft/world/entity/LivingEntity
    //   1807: ifeq -> 1856
    //   1810: aload_1
    //   1811: checkcast net/minecraft/world/entity/LivingEntity
    //   1814: astore #34
    //   1816: aload #34
    //   1818: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1821: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1824: invokevirtual get : ()Ljava/lang/Object;
    //   1827: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1830: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1833: ifeq -> 1856
    //   1836: aload #34
    //   1838: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1841: invokevirtual get : ()Ljava/lang/Object;
    //   1844: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1847: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1850: ldc2_w 207.0
    //   1853: invokevirtual m_22100_ : (D)V
    //   1856: aload_0
    //   1857: aload_1
    //   1858: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1861: aload_0
    //   1862: aload_1
    //   1863: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1866: ldc2_w 0.1
    //   1869: dmul
    //   1870: ldc2_w 10.0
    //   1873: aload_1
    //   1874: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1877: dmul
    //   1878: ldc2_w 15.0
    //   1881: ldc2_w 4.0
    //   1884: aload_1
    //   1885: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1888: ldc_w 'cnt3'
    //   1891: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1894: aload_1
    //   1895: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1898: ldc_w 'cnt3'
    //   1901: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1904: aload_1
    //   1905: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1908: ldc 'cnt7'
    //   1910: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1913: dadd
    //   1914: aload_1
    //   1915: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1918: ldc_w 'cnt4'
    //   1921: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1924: aload_1
    //   1925: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1928: ldc_w 'cnt4'
    //   1931: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1934: aload_1
    //   1935: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1938: ldc_w 'cnt8'
    //   1941: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1944: dadd
    //   1945: aload_1
    //   1946: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1949: ldc_w 'cnt5'
    //   1952: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1955: aload_1
    //   1956: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1959: ldc_w 'cnt5'
    //   1962: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1965: aload_1
    //   1966: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1969: ldc_w 'cnt9'
    //   1972: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1975: dadd
    //   1976: ldc_w 'jujutsucraft:particle_ice'
    //   1979: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1982: iconst_0
    //   1983: istore #34
    //   1985: iload #34
    //   1987: iconst_3
    //   1988: if_icmpge -> 2506
    //   1991: aload_1
    //   1992: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1995: ldc_w 'x_pos'
    //   1998: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2001: dstore #4
    //   2003: aload_1
    //   2004: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2007: ldc_w 'y_pos'
    //   2010: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2013: dstore #6
    //   2015: aload_1
    //   2016: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2019: ldc_w 'z_pos'
    //   2022: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2025: dstore #8
    //   2027: aload_0
    //   2028: instanceof net/minecraft/world/level/Level
    //   2031: ifeq -> 2134
    //   2034: aload_0
    //   2035: checkcast net/minecraft/world/level/Level
    //   2038: astore #35
    //   2040: aload #35
    //   2042: invokevirtual m_5776_ : ()Z
    //   2045: ifne -> 2094
    //   2048: aload #35
    //   2050: aconst_null
    //   2051: dload #4
    //   2053: dload #6
    //   2055: dload #8
    //   2057: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2060: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2063: new net/minecraft/resources/ResourceLocation
    //   2066: dup
    //   2067: ldc_w 'block.glass.break'
    //   2070: invokespecial <init> : (Ljava/lang/String;)V
    //   2073: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2078: checkcast net/minecraft/sounds/SoundEvent
    //   2081: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2084: ldc_w 0.2
    //   2087: fconst_1
    //   2088: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2091: goto -> 2134
    //   2094: aload #35
    //   2096: dload #4
    //   2098: dload #6
    //   2100: dload #8
    //   2102: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2105: new net/minecraft/resources/ResourceLocation
    //   2108: dup
    //   2109: ldc_w 'block.glass.break'
    //   2112: invokespecial <init> : (Ljava/lang/String;)V
    //   2115: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2120: checkcast net/minecraft/sounds/SoundEvent
    //   2123: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2126: ldc_w 0.2
    //   2129: fconst_1
    //   2130: iconst_0
    //   2131: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2134: aload_1
    //   2135: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2138: ldc_w 'BlockRange'
    //   2141: ldc2_w 8.0
    //   2144: dload #16
    //   2146: dmul
    //   2147: ldc2_w 5.0
    //   2150: invokestatic max : (DD)D
    //   2153: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2156: aload_0
    //   2157: dload #4
    //   2159: dload #6
    //   2161: dload #8
    //   2163: aload_1
    //   2164: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2167: aload_1
    //   2168: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2171: ldc 'Damage'
    //   2173: ldc2_w 12.0
    //   2176: dload #22
    //   2178: dmul
    //   2179: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2182: aload_1
    //   2183: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2186: ldc_w 'Range'
    //   2189: ldc2_w 16.0
    //   2192: dload #16
    //   2194: dmul
    //   2195: ldc2_w 5.0
    //   2198: invokestatic max : (DD)D
    //   2201: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2204: aload_1
    //   2205: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2208: ldc_w 'knockback'
    //   2211: ldc2_w 0.01
    //   2214: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2217: aload_1
    //   2218: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2221: ldc_w 'effect'
    //   2224: ldc2_w 14.0
    //   2227: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2230: aload_0
    //   2231: dload #4
    //   2233: dload #6
    //   2235: dload #8
    //   2237: aload_1
    //   2238: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2241: aload_0
    //   2242: aload_1
    //   2243: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2246: ldc_w 'x_pos'
    //   2249: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2252: aload_1
    //   2253: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2256: ldc 'cnt7'
    //   2258: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2261: dadd
    //   2262: aload_1
    //   2263: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2266: ldc_w 'y_pos'
    //   2269: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2272: aload_1
    //   2273: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2276: ldc_w 'z_pos'
    //   2279: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2282: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2285: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   2290: invokevirtual m_60815_ : ()Z
    //   2293: ifne -> 2326
    //   2296: aload_1
    //   2297: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2300: ldc_w 'x_pos'
    //   2303: aload_1
    //   2304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2307: ldc_w 'x_pos'
    //   2310: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2313: aload_1
    //   2314: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2317: ldc 'cnt7'
    //   2319: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2322: dadd
    //   2323: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2326: aload_0
    //   2327: aload_1
    //   2328: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2331: ldc_w 'x_pos'
    //   2334: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2337: aload_1
    //   2338: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2341: ldc_w 'y_pos'
    //   2344: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2347: aload_1
    //   2348: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2351: ldc_w 'cnt8'
    //   2354: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2357: dadd
    //   2358: aload_1
    //   2359: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2362: ldc_w 'z_pos'
    //   2365: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2368: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2371: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   2376: invokevirtual m_60815_ : ()Z
    //   2379: ifne -> 2413
    //   2382: aload_1
    //   2383: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2386: ldc_w 'y_pos'
    //   2389: aload_1
    //   2390: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2393: ldc_w 'y_pos'
    //   2396: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2399: aload_1
    //   2400: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2403: ldc_w 'cnt8'
    //   2406: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2409: dadd
    //   2410: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2413: aload_0
    //   2414: aload_1
    //   2415: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2418: ldc_w 'x_pos'
    //   2421: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2424: aload_1
    //   2425: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2428: ldc_w 'y_pos'
    //   2431: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2434: aload_1
    //   2435: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2438: ldc_w 'z_pos'
    //   2441: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2444: aload_1
    //   2445: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2448: ldc_w 'cnt9'
    //   2451: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2454: dadd
    //   2455: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2458: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   2463: invokevirtual m_60815_ : ()Z
    //   2466: ifne -> 2500
    //   2469: aload_1
    //   2470: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2473: ldc_w 'z_pos'
    //   2476: aload_1
    //   2477: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2480: ldc_w 'z_pos'
    //   2483: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2486: aload_1
    //   2487: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2490: ldc_w 'cnt9'
    //   2493: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2496: dadd
    //   2497: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2500: iinc #34, 1
    //   2503: goto -> 1985
    //   2506: aload_1
    //   2507: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2510: ldc_w 'cnt2'
    //   2513: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2516: ldc2_w 15.0
    //   2519: dcmpl
    //   2520: iflt -> 2533
    //   2523: aload_1
    //   2524: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2527: ldc 'skill'
    //   2529: dconst_0
    //   2530: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2533: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #28	-> 0
    //   #29	-> 4
    //   #30	-> 5
    //   #31	-> 7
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
    //   #48	-> 74
    //   #49	-> 87
    //   #50	-> 97
    //   #51	-> 125
    //   #52	-> 161
    //   #53	-> 189
    //   #54	-> 205
    //   #55	-> 229
    //   #56	-> 250
    //   #57	-> 274
    //   #58	-> 309
    //   #59	-> 337
    //   #60	-> 347
    //   #61	-> 358
    //   #62	-> 393
    //   #63	-> 428
    //   #64	-> 461
    //   #65	-> 496
    //   #68	-> 506
    //   #69	-> 522
    //   #72	-> 532
    //   #73	-> 544
    //   #75	-> 568
    //   #76	-> 584
    //   #77	-> 600
    //   #78	-> 622
    //   #80	-> 629
    //   #81	-> 659
    //   #87	-> 678
    //   #88	-> 691
    //   #90	-> 714
    //   #91	-> 726
    //   #92	-> 740
    //   #93	-> 750
    //   #94	-> 771
    //   #95	-> 788
    //   #96	-> 801
    //   #98	-> 830
    //   #99	-> 843
    //   #101	-> 863
    //   #102	-> 879
    //   #103	-> 892
    //   #107	-> 918
    //   #108	-> 946
    //   #109	-> 970
    //   #110	-> 992
    //   #111	-> 1000
    //   #112	-> 1025
    //   #113	-> 1081
    //   #110	-> 1109
    //   #115	-> 1112
    //   #116	-> 1129
    //   #117	-> 1145
    //   #118	-> 1167
    //   #119	-> 1191
    //   #120	-> 1207
    //   #121	-> 1220
    //   #122	-> 1229
    //   #123	-> 1245
    //   #124	-> 1262
    //   #125	-> 1279
    //   #126	-> 1291
    //   #127	-> 1303
    //   #128	-> 1315
    //   #129	-> 1327
    //   #130	-> 1339
    //   #131	-> 1351
    //   #132	-> 1363
    //   #133	-> 1375
    //   #134	-> 1387
    //   #135	-> 1403
    //   #136	-> 1414
    //   #137	-> 1429
    //   #138	-> 1445
    //   #139	-> 1458
    //   #140	-> 1471
    //   #141	-> 1482
    //   #142	-> 1495
    //   #143	-> 1503
    //   #145	-> 1549
    //   #148	-> 1589
    //   #149	-> 1602
    //   #150	-> 1610
    //   #152	-> 1656
    //   #155	-> 1696
    //   #156	-> 1709
    //   #157	-> 1717
    //   #159	-> 1763
    //   #162	-> 1803
    //   #163	-> 1836
    //   #164	-> 1856
    //   #166	-> 1861
    //   #167	-> 1895
    //   #168	-> 1925
    //   #169	-> 1956
    //   #166	-> 1979
    //   #170	-> 1982
    //   #171	-> 1991
    //   #172	-> 2003
    //   #173	-> 2015
    //   #174	-> 2027
    //   #175	-> 2040
    //   #176	-> 2048
    //   #178	-> 2094
    //   #181	-> 2134
    //   #182	-> 2156
    //   #183	-> 2167
    //   #184	-> 2182
    //   #185	-> 2204
    //   #186	-> 2217
    //   #187	-> 2230
    //   #188	-> 2241
    //   #189	-> 2290
    //   #190	-> 2296
    //   #192	-> 2326
    //   #193	-> 2376
    //   #194	-> 2382
    //   #196	-> 2413
    //   #197	-> 2463
    //   #198	-> 2469
    //   #170	-> 2500
    //   #201	-> 2506
    //   #202	-> 2523
    //   #205	-> 2533
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   218	32	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   263	46	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   322	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   371	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   406	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   441	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   474	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   659	19	34	_setval	D
    //   691	20	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   763	25	34	_level	Lnet/minecraft/world/level/Level;
    //   801	29	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   843	20	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   892	26	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   931	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   959	33	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1013	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1038	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1063	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1094	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1220	9	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1495	94	34	_level	Lnet/minecraft/world/level/Level;
    //   1602	94	34	_level	Lnet/minecraft/world/level/Level;
    //   1709	94	34	_level	Lnet/minecraft/world/level/Level;
    //   1816	40	34	_livingEntity88	Lnet/minecraft/world/entity/LivingEntity;
    //   2040	94	35	_level	Lnet/minecraft/world/level/Level;
    //   1985	521	34	index0	I
    //   0	2534	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2534	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2527	2	logic_a	Z
    //   9	2525	3	logic_b	Z
    //   12	2522	4	x_pos	D
    //   15	2519	6	y_pos	D
    //   18	2516	8	z_pos	D
    //   21	2513	10	yaw	D
    //   24	2510	12	picth	D
    //   27	2507	14	num1	D
    //   30	2504	16	range	D
    //   33	2501	18	num2	D
    //   36	2498	20	num3	D
    //   39	2495	22	CNT6	D
    //   42	2492	24	range_2	D
    //   45	2489	26	HP	D
    //   48	2486	28	y_power	D
    //   51	2483	30	z_power	D
    //   54	2480	32	x_power	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\UraumeSkill1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */