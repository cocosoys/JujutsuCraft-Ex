package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillTakabaKickProcedure {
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
    //   60: dconst_0
    //   61: dstore #42
    //   63: dconst_0
    //   64: dstore #44
    //   66: dconst_0
    //   67: dstore #46
    //   69: aload #7
    //   71: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   74: ldc 'cnt1'
    //   76: aload #7
    //   78: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   81: ldc 'cnt1'
    //   83: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   86: dconst_1
    //   87: dadd
    //   88: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   91: dconst_1
    //   92: aload #7
    //   94: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   97: ldc 'cnt6'
    //   99: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   102: ldc2_w 0.1
    //   105: dmul
    //   106: dadd
    //   107: dstore #20
    //   109: aload #7
    //   111: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   114: dstore #40
    //   116: ldc2_w 12.0
    //   119: dstore #46
    //   121: aload #7
    //   123: instanceof net/mcreator/jujutsucraft/entity/CarEntity
    //   126: ifne -> 137
    //   129: aload #7
    //   131: instanceof net/mcreator/jujutsucraft/entity/TruckEntity
    //   134: ifeq -> 142
    //   137: ldc2_w 20.0
    //   140: dstore #46
    //   142: aload #7
    //   144: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   147: ldc 'cnt1'
    //   149: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   152: ldc2_w 5.0
    //   155: dcmpg
    //   156: ifgt -> 807
    //   159: aload #7
    //   161: instanceof net/minecraft/world/entity/LivingEntity
    //   164: ifeq -> 221
    //   167: aload #7
    //   169: checkcast net/minecraft/world/entity/LivingEntity
    //   172: astore #48
    //   174: aload #48
    //   176: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   179: invokevirtual m_5776_ : ()Z
    //   182: ifne -> 221
    //   185: aload #48
    //   187: new net/minecraft/world/effect/MobEffectInstance
    //   190: dup
    //   191: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   194: invokevirtual get : ()Ljava/lang/Object;
    //   197: checkcast net/minecraft/world/effect/MobEffect
    //   200: aload #7
    //   202: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   205: ldc 'COOLDOWN_TICKS'
    //   207: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   210: d2i
    //   211: iconst_0
    //   212: iconst_0
    //   213: iconst_0
    //   214: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   217: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   220: pop
    //   221: aload #7
    //   223: instanceof net/minecraft/world/entity/LivingEntity
    //   226: ifeq -> 267
    //   229: aload #7
    //   231: checkcast net/minecraft/world/entity/LivingEntity
    //   234: astore #48
    //   236: aload #48
    //   238: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   241: invokevirtual m_5776_ : ()Z
    //   244: ifne -> 267
    //   247: aload #48
    //   249: new net/minecraft/world/effect/MobEffectInstance
    //   252: dup
    //   253: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   256: iconst_4
    //   257: iconst_4
    //   258: iconst_0
    //   259: iconst_0
    //   260: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   263: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   266: pop
    //   267: aload #7
    //   269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   272: ldc 'cnt1'
    //   274: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   277: ldc2_w 4.0
    //   280: dcmpl
    //   281: iflt -> 2847
    //   284: aload #7
    //   286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   289: ldc 'cnt1'
    //   291: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   294: ldc2_w 5.0
    //   297: dcmpg
    //   298: ifgt -> 2847
    //   301: aload #7
    //   303: instanceof net/minecraft/world/entity/Mob
    //   306: ifeq -> 324
    //   309: aload #7
    //   311: checkcast net/minecraft/world/entity/Mob
    //   314: astore #48
    //   316: aload #48
    //   318: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   321: goto -> 325
    //   324: aconst_null
    //   325: instanceof net/minecraft/world/entity/LivingEntity
    //   328: ifeq -> 539
    //   331: aload #7
    //   333: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   336: ldc 'PRESS_Z'
    //   338: iconst_0
    //   339: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   342: aload #7
    //   344: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   347: ldc2_w 12.0
    //   350: dcmpl
    //   351: ifle -> 511
    //   354: aload #7
    //   356: instanceof net/minecraft/world/entity/Mob
    //   359: ifeq -> 377
    //   362: aload #7
    //   364: checkcast net/minecraft/world/entity/Mob
    //   367: astore #49
    //   369: aload #49
    //   371: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   374: goto -> 378
    //   377: aconst_null
    //   378: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   381: ldc 'skill'
    //   383: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   386: dconst_0
    //   387: dcmpl
    //   388: ifeq -> 500
    //   391: aload #7
    //   393: instanceof net/minecraft/world/entity/Mob
    //   396: ifeq -> 414
    //   399: aload #7
    //   401: checkcast net/minecraft/world/entity/Mob
    //   404: astore #50
    //   406: aload #50
    //   408: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   411: goto -> 415
    //   414: aconst_null
    //   415: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   418: ldc 'skill'
    //   420: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   423: dconst_0
    //   424: dcmpl
    //   425: ifeq -> 463
    //   428: aload #7
    //   430: instanceof net/minecraft/world/entity/Mob
    //   433: ifeq -> 451
    //   436: aload #7
    //   438: checkcast net/minecraft/world/entity/Mob
    //   441: astore #51
    //   443: aload #51
    //   445: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   448: goto -> 452
    //   451: aconst_null
    //   452: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   455: ldc 'attack'
    //   457: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   460: ifne -> 500
    //   463: aload #7
    //   465: instanceof net/minecraft/world/entity/Mob
    //   468: ifeq -> 486
    //   471: aload #7
    //   473: checkcast net/minecraft/world/entity/Mob
    //   476: astore #52
    //   478: aload #52
    //   480: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   483: goto -> 487
    //   486: aconst_null
    //   487: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   490: ldc 'Damage'
    //   492: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   495: dconst_0
    //   496: dcmpl
    //   497: ifne -> 511
    //   500: aload #7
    //   502: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   505: ldc 'PRESS_Z'
    //   507: iconst_1
    //   508: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   511: aload #7
    //   513: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   516: ldc 'cnt6'
    //   518: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   521: ldc2_w 5.0
    //   524: dcmpl
    //   525: iflt -> 539
    //   528: aload #7
    //   530: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   533: ldc 'PRESS_Z'
    //   535: iconst_0
    //   536: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   539: aload #7
    //   541: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   544: ldc 'PRESS_Z'
    //   546: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   549: ifne -> 561
    //   552: aload_0
    //   553: aload #7
    //   555: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   558: ifne -> 587
    //   561: aload #7
    //   563: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   566: ldc 'cnt1'
    //   568: aload #7
    //   570: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   573: ldc 'cnt1'
    //   575: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   578: ldc2_w 4.0
    //   581: invokestatic min : (DD)D
    //   584: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   587: aload #7
    //   589: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   592: ldc 'cnt6'
    //   594: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   597: ldc2_w 5.0
    //   600: dcmpg
    //   601: ifge -> 691
    //   604: aload #7
    //   606: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   609: ldc 'cnt6'
    //   611: aload #7
    //   613: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   616: ldc 'cnt6'
    //   618: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   621: ldc2_w 0.1
    //   624: dadd
    //   625: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   628: aload #7
    //   630: instanceof net/minecraft/world/entity/player/Player
    //   633: ifeq -> 768
    //   636: aload #7
    //   638: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   641: aconst_null
    //   642: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   645: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   648: dup
    //   649: invokespecial <init> : ()V
    //   652: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   655: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   658: getfield PlayerCursePowerChange : D
    //   661: ldc2_w 2.0
    //   664: dsub
    //   665: dstore #48
    //   667: aload #7
    //   669: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   672: aconst_null
    //   673: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   676: dload #48
    //   678: aload #7
    //   680: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   685: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   688: goto -> 768
    //   691: aload #7
    //   693: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   696: ldc 'cnt6'
    //   698: ldc2_w 5.0
    //   701: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   704: aload #7
    //   706: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   709: ldc 'cnt7'
    //   711: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   714: dconst_0
    //   715: dcmpl
    //   716: ifne -> 768
    //   719: aload #7
    //   721: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   724: ldc 'cnt7'
    //   726: dconst_1
    //   727: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   730: aload_0
    //   731: instanceof net/minecraft/world/level/Level
    //   734: ifeq -> 768
    //   737: aload_0
    //   738: checkcast net/minecraft/world/level/Level
    //   741: astore #48
    //   743: aload #48
    //   745: invokevirtual m_5776_ : ()Z
    //   748: ifne -> 768
    //   751: aload #48
    //   753: aconst_null
    //   754: dload #10
    //   756: dload #12
    //   758: dload #14
    //   760: fconst_0
    //   761: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   764: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   767: pop
    //   768: aload #7
    //   770: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   773: ldc 'cnt6'
    //   775: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   778: ldc2_w 5.0
    //   781: dcmpl
    //   782: iflt -> 797
    //   785: aload_0
    //   786: aload #7
    //   788: ldc2_w 10.0
    //   791: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   794: goto -> 2847
    //   797: aload_0
    //   798: aload #7
    //   800: dconst_0
    //   801: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   804: goto -> 2847
    //   807: aload #7
    //   809: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   812: ldc 'cnt1'
    //   814: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   817: ldc2_w 5.0
    //   820: dcmpl
    //   821: ifle -> 2847
    //   824: aload #7
    //   826: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   829: ldc 'cnt1'
    //   831: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   834: dload #46
    //   836: dcmpg
    //   837: ifgt -> 2421
    //   840: aload #7
    //   842: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   845: ldc 'cnt1'
    //   847: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   850: ldc2_w 6.0
    //   853: dcmpl
    //   854: ifne -> 1276
    //   857: aload_0
    //   858: instanceof net/minecraft/server/level/ServerLevel
    //   861: ifeq -> 919
    //   864: aload_0
    //   865: checkcast net/minecraft/server/level/ServerLevel
    //   868: astore #48
    //   870: aload #48
    //   872: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   875: aload #7
    //   877: invokevirtual m_20185_ : ()D
    //   880: aload #7
    //   882: invokevirtual m_20186_ : ()D
    //   885: aload #7
    //   887: invokevirtual m_20189_ : ()D
    //   890: ldc2_w 10.0
    //   893: dload #40
    //   895: dmul
    //   896: d2i
    //   897: dload #40
    //   899: ldc2_w 0.25
    //   902: dmul
    //   903: ldc2_w 0.1
    //   906: dload #40
    //   908: ldc2_w 0.25
    //   911: dmul
    //   912: ldc2_w 0.5
    //   915: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   918: pop
    //   919: aload_0
    //   920: instanceof net/minecraft/world/level/Level
    //   923: ifeq -> 955
    //   926: aload_0
    //   927: checkcast net/minecraft/world/level/Level
    //   930: astore #48
    //   932: aload #48
    //   934: invokevirtual m_5776_ : ()Z
    //   937: ifne -> 955
    //   940: aload #48
    //   942: aconst_null
    //   943: dload_1
    //   944: dload_3
    //   945: dload #5
    //   947: fconst_0
    //   948: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   951: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   954: pop
    //   955: aload #7
    //   957: instanceof net/minecraft/world/entity/Mob
    //   960: ifeq -> 978
    //   963: aload #7
    //   965: checkcast net/minecraft/world/entity/Mob
    //   968: astore #48
    //   970: aload #48
    //   972: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   975: goto -> 979
    //   978: aconst_null
    //   979: instanceof net/minecraft/world/entity/LivingEntity
    //   982: ifeq -> 1104
    //   985: aload #7
    //   987: instanceof net/minecraft/world/entity/Mob
    //   990: ifeq -> 1008
    //   993: aload #7
    //   995: checkcast net/minecraft/world/entity/Mob
    //   998: astore #49
    //   1000: aload #49
    //   1002: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1005: goto -> 1009
    //   1008: aconst_null
    //   1009: invokevirtual m_20185_ : ()D
    //   1012: aload #7
    //   1014: instanceof net/minecraft/world/entity/Mob
    //   1017: ifeq -> 1035
    //   1020: aload #7
    //   1022: checkcast net/minecraft/world/entity/Mob
    //   1025: astore #50
    //   1027: aload #50
    //   1029: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1032: goto -> 1036
    //   1035: aconst_null
    //   1036: invokevirtual m_20186_ : ()D
    //   1039: aload #7
    //   1041: instanceof net/minecraft/world/entity/Mob
    //   1044: ifeq -> 1062
    //   1047: aload #7
    //   1049: checkcast net/minecraft/world/entity/Mob
    //   1052: astore #49
    //   1054: aload #49
    //   1056: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1059: goto -> 1063
    //   1062: aconst_null
    //   1063: invokevirtual m_20206_ : ()F
    //   1066: f2d
    //   1067: ldc2_w 0.5
    //   1070: dmul
    //   1071: dadd
    //   1072: aload #7
    //   1074: instanceof net/minecraft/world/entity/Mob
    //   1077: ifeq -> 1095
    //   1080: aload #7
    //   1082: checkcast net/minecraft/world/entity/Mob
    //   1085: astore #49
    //   1087: aload #49
    //   1089: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1092: goto -> 1096
    //   1095: aconst_null
    //   1096: invokevirtual m_20189_ : ()D
    //   1099: aload #7
    //   1101: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1104: aload #7
    //   1106: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1109: ldc 'x_power'
    //   1111: aload #7
    //   1113: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1116: getfield f_82479_ : D
    //   1119: ldc2_w 3.0
    //   1122: dmul
    //   1123: dload #20
    //   1125: dmul
    //   1126: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1129: aload #7
    //   1131: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1134: ldc_w 'y_power'
    //   1137: aload #7
    //   1139: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1142: getfield f_82480_ : D
    //   1145: ldc2_w 3.0
    //   1148: dmul
    //   1149: dload #20
    //   1151: dmul
    //   1152: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1155: aload #7
    //   1157: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1160: ldc_w 'z_power'
    //   1163: aload #7
    //   1165: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1168: getfield f_82481_ : D
    //   1171: ldc2_w 3.0
    //   1174: dmul
    //   1175: dload #20
    //   1177: dmul
    //   1178: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1181: aload #7
    //   1183: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1186: ldc_w 'yaw'
    //   1189: aload #7
    //   1191: invokevirtual m_146908_ : ()F
    //   1194: f2d
    //   1195: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1198: aload #7
    //   1200: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1203: ldc_w 'pitch'
    //   1206: aload #7
    //   1208: invokevirtual m_146909_ : ()F
    //   1211: f2d
    //   1212: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1215: aload #7
    //   1217: instanceof net/minecraft/world/entity/LivingEntity
    //   1220: ifeq -> 1270
    //   1223: aload #7
    //   1225: checkcast net/minecraft/world/entity/LivingEntity
    //   1228: astore #48
    //   1230: aload #48
    //   1232: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1235: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1238: invokevirtual get : ()Ljava/lang/Object;
    //   1241: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1244: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1247: ifeq -> 1270
    //   1250: aload #48
    //   1252: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1255: invokevirtual get : ()Ljava/lang/Object;
    //   1258: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1261: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1264: ldc2_w 1706.0
    //   1267: invokevirtual m_22100_ : (D)V
    //   1270: aload_0
    //   1271: aload #7
    //   1273: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1276: aload #7
    //   1278: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1281: ldc 'x_power'
    //   1283: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1286: ldc2_w 2.0
    //   1289: dmul
    //   1290: dstore #24
    //   1292: aload #7
    //   1294: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1297: ldc_w 'y_power'
    //   1300: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1303: ldc2_w 2.0
    //   1306: dmul
    //   1307: dstore #26
    //   1309: aload #7
    //   1311: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1314: ldc_w 'z_power'
    //   1317: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1320: ldc2_w 2.0
    //   1323: dmul
    //   1324: dstore #28
    //   1326: aload #7
    //   1328: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1331: ldc 'cnt1'
    //   1333: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1336: ldc2_w 6.0
    //   1339: dcmpl
    //   1340: ifne -> 1357
    //   1343: aload #7
    //   1345: dload #24
    //   1347: dload #26
    //   1349: dload #28
    //   1351: invokestatic execute : (Lnet/minecraft/world/entity/Entity;DDD)V
    //   1354: goto -> 1375
    //   1357: aload #7
    //   1359: new net/minecraft/world/phys/Vec3
    //   1362: dup
    //   1363: dload #24
    //   1365: dload #26
    //   1367: dload #28
    //   1369: invokespecial <init> : (DDD)V
    //   1372: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1375: aload_0
    //   1376: aload #7
    //   1378: invokevirtual m_20185_ : ()D
    //   1381: aload #7
    //   1383: invokevirtual m_20186_ : ()D
    //   1386: aload #7
    //   1388: invokevirtual m_20189_ : ()D
    //   1391: aload #7
    //   1393: dload #24
    //   1395: dload #26
    //   1397: dload #28
    //   1399: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;DDD)V
    //   1402: dload #24
    //   1404: dload #24
    //   1406: dmul
    //   1407: dload #26
    //   1409: dload #26
    //   1411: dmul
    //   1412: dadd
    //   1413: dload #28
    //   1415: dload #28
    //   1417: dmul
    //   1418: dadd
    //   1419: invokestatic sqrt : (D)D
    //   1422: dstore #30
    //   1424: dload #30
    //   1426: dconst_0
    //   1427: dcmpl
    //   1428: ifeq -> 1452
    //   1431: dload #24
    //   1433: dload #30
    //   1435: ddiv
    //   1436: dstore #24
    //   1438: dload #26
    //   1440: dload #30
    //   1442: ddiv
    //   1443: dstore #26
    //   1445: dload #28
    //   1447: dload #30
    //   1449: ddiv
    //   1450: dstore #28
    //   1452: aload #7
    //   1454: invokevirtual m_20185_ : ()D
    //   1457: dstore #10
    //   1459: aload #7
    //   1461: invokevirtual m_20186_ : ()D
    //   1464: dstore #12
    //   1466: aload #7
    //   1468: invokevirtual m_20189_ : ()D
    //   1471: dstore #14
    //   1473: aload #7
    //   1475: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1478: ldc_w 'x_knockback'
    //   1481: aload #7
    //   1483: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1486: ldc 'x_power'
    //   1488: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1491: dconst_1
    //   1492: dmul
    //   1493: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1496: aload #7
    //   1498: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1501: ldc_w 'y_knockback'
    //   1504: aload #7
    //   1506: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1509: ldc_w 'y_power'
    //   1512: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1515: dconst_1
    //   1516: dmul
    //   1517: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1520: aload #7
    //   1522: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1525: ldc_w 'z_knockback'
    //   1528: aload #7
    //   1530: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1533: ldc_w 'z_power'
    //   1536: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1539: dconst_1
    //   1540: dmul
    //   1541: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1544: iconst_0
    //   1545: istore #48
    //   1547: iload #48
    //   1549: dload #30
    //   1551: dconst_1
    //   1552: invokestatic max : (DD)D
    //   1555: d2i
    //   1556: if_icmpge -> 1920
    //   1559: iload #8
    //   1561: ifne -> 1855
    //   1564: aload #7
    //   1566: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1569: ldc 'Damage'
    //   1571: ldc2_w 15.0
    //   1574: dload #20
    //   1576: dmul
    //   1577: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1580: aload #7
    //   1582: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1585: ldc_w 'Range'
    //   1588: ldc2_w 4.0
    //   1591: dload #40
    //   1593: dmul
    //   1594: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1597: aload #7
    //   1599: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1602: ldc_w 'knockback'
    //   1605: ldc2_w 0.1
    //   1608: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1611: aload #7
    //   1613: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1616: ldc_w 'effect'
    //   1619: ldc2_w 5.0
    //   1622: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1625: aload #7
    //   1627: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1630: ldc 'attack'
    //   1632: iconst_1
    //   1633: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1636: aload_0
    //   1637: dload #10
    //   1639: dload #12
    //   1641: aload #7
    //   1643: invokevirtual m_20206_ : ()F
    //   1646: f2d
    //   1647: ldc2_w 0.5
    //   1650: dmul
    //   1651: dadd
    //   1652: dload #14
    //   1654: aload #7
    //   1656: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1659: aload #7
    //   1661: instanceof net/mcreator/jujutsucraft/entity/CarEntity
    //   1664: ifne -> 1855
    //   1667: aload #7
    //   1669: instanceof net/mcreator/jujutsucraft/entity/TruckEntity
    //   1672: ifne -> 1855
    //   1675: new net/minecraft/world/phys/Vec3
    //   1678: dup
    //   1679: dload #10
    //   1681: dload #12
    //   1683: aload #7
    //   1685: invokevirtual m_20206_ : ()F
    //   1688: f2d
    //   1689: ldc2_w 0.5
    //   1692: dmul
    //   1693: dadd
    //   1694: dload #14
    //   1696: invokespecial <init> : (DDD)V
    //   1699: astore #49
    //   1701: aload_0
    //   1702: ldc net/minecraft/world/entity/Entity
    //   1704: new net/minecraft/world/phys/AABB
    //   1707: dup
    //   1708: aload #49
    //   1710: aload #49
    //   1712: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1715: aload #7
    //   1717: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1720: ldc_w 'Range'
    //   1723: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1726: ldc2_w 2.0
    //   1729: ddiv
    //   1730: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1733: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1738: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1743: astore #50
    //   1745: aload #50
    //   1747: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1752: astore #51
    //   1754: aload #51
    //   1756: invokeinterface hasNext : ()Z
    //   1761: ifeq -> 1855
    //   1764: aload #51
    //   1766: invokeinterface next : ()Ljava/lang/Object;
    //   1771: checkcast net/minecraft/world/entity/Entity
    //   1774: astore #52
    //   1776: aload #7
    //   1778: aload #52
    //   1780: if_acmpeq -> 1852
    //   1783: aload #52
    //   1785: instanceof net/minecraft/world/entity/LivingEntity
    //   1788: ifeq -> 1852
    //   1791: aload #52
    //   1793: invokevirtual m_6084_ : ()Z
    //   1796: ifeq -> 1852
    //   1799: aload #52
    //   1801: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1804: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1807: new net/minecraft/resources/ResourceLocation
    //   1810: dup
    //   1811: ldc_w 'forge:ranged_ammo'
    //   1814: invokespecial <init> : (Ljava/lang/String;)V
    //   1817: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1820: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1823: ifne -> 1852
    //   1826: aload_0
    //   1827: aload #7
    //   1829: aload #52
    //   1831: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1834: ifeq -> 1852
    //   1837: iconst_1
    //   1838: istore #8
    //   1840: aload #7
    //   1842: aload #52
    //   1844: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)D
    //   1847: dstore #38
    //   1849: goto -> 1855
    //   1852: goto -> 1754
    //   1855: iload #8
    //   1857: ifne -> 1920
    //   1860: aload #7
    //   1862: instanceof net/mcreator/jujutsucraft/entity/CarEntity
    //   1865: ifeq -> 1893
    //   1868: aload #7
    //   1870: instanceof net/mcreator/jujutsucraft/entity/TruckEntity
    //   1873: ifeq -> 1893
    //   1876: aload #7
    //   1878: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1881: ldc_w 'Stop'
    //   1884: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1887: ifeq -> 1893
    //   1890: goto -> 1920
    //   1893: dload #10
    //   1895: dload #24
    //   1897: dadd
    //   1898: dstore #10
    //   1900: dload #12
    //   1902: dload #26
    //   1904: dadd
    //   1905: dstore #12
    //   1907: dload #14
    //   1909: dload #28
    //   1911: dadd
    //   1912: dstore #14
    //   1914: iinc #48, 1
    //   1917: goto -> 1547
    //   1920: aload #7
    //   1922: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1925: ldc_w 'x_knockback'
    //   1928: dconst_0
    //   1929: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1932: aload #7
    //   1934: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1937: ldc_w 'y_knockback'
    //   1940: dconst_0
    //   1941: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1944: aload #7
    //   1946: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1949: ldc_w 'z_knockback'
    //   1952: dconst_0
    //   1953: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1956: aload #7
    //   1958: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1961: ldc 'attack'
    //   1963: iconst_1
    //   1964: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1967: iload #8
    //   1969: ifeq -> 2205
    //   1972: dload #38
    //   1974: invokestatic round : (D)J
    //   1977: lconst_1
    //   1978: lcmp
    //   1979: iflt -> 2202
    //   1982: aload #7
    //   1984: invokevirtual m_20185_ : ()D
    //   1987: dstore #10
    //   1989: aload #7
    //   1991: invokevirtual m_20186_ : ()D
    //   1994: dstore #12
    //   1996: aload #7
    //   1998: invokevirtual m_20189_ : ()D
    //   2001: dstore #14
    //   2003: iconst_0
    //   2004: istore #48
    //   2006: iload #48
    //   2008: dload #38
    //   2010: invokestatic round : (D)J
    //   2013: l2i
    //   2014: if_icmpge -> 2148
    //   2017: iconst_1
    //   2018: istore #8
    //   2020: aload_0
    //   2021: dload #10
    //   2023: dload #24
    //   2025: dadd
    //   2026: dload #12
    //   2028: dload #14
    //   2030: aload #7
    //   2032: invokevirtual m_20206_ : ()F
    //   2035: f2d
    //   2036: aload #7
    //   2038: invokevirtual m_20205_ : ()F
    //   2041: f2d
    //   2042: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2045: ifne -> 2058
    //   2048: iconst_0
    //   2049: istore #8
    //   2051: dload #10
    //   2053: dload #24
    //   2055: dadd
    //   2056: dstore #10
    //   2058: aload_0
    //   2059: dload #10
    //   2061: dload #12
    //   2063: dload #26
    //   2065: dadd
    //   2066: dload #14
    //   2068: aload #7
    //   2070: invokevirtual m_20206_ : ()F
    //   2073: f2d
    //   2074: aload #7
    //   2076: invokevirtual m_20205_ : ()F
    //   2079: f2d
    //   2080: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2083: ifne -> 2096
    //   2086: iconst_0
    //   2087: istore #8
    //   2089: dload #12
    //   2091: dload #26
    //   2093: dadd
    //   2094: dstore #12
    //   2096: aload_0
    //   2097: dload #10
    //   2099: dload #12
    //   2101: dload #14
    //   2103: dload #28
    //   2105: dadd
    //   2106: aload #7
    //   2108: invokevirtual m_20206_ : ()F
    //   2111: f2d
    //   2112: aload #7
    //   2114: invokevirtual m_20205_ : ()F
    //   2117: f2d
    //   2118: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2121: ifne -> 2134
    //   2124: iconst_0
    //   2125: istore #8
    //   2127: dload #14
    //   2129: dload #28
    //   2131: dadd
    //   2132: dstore #14
    //   2134: iload #8
    //   2136: ifeq -> 2142
    //   2139: goto -> 2148
    //   2142: iinc #48, 1
    //   2145: goto -> 2006
    //   2148: aload #7
    //   2150: astore #48
    //   2152: aload #48
    //   2154: dload #10
    //   2156: dload #12
    //   2158: dload #14
    //   2160: invokevirtual m_6021_ : (DDD)V
    //   2163: aload #48
    //   2165: instanceof net/minecraft/server/level/ServerPlayer
    //   2168: ifeq -> 2202
    //   2171: aload #48
    //   2173: checkcast net/minecraft/server/level/ServerPlayer
    //   2176: astore #49
    //   2178: aload #49
    //   2180: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2183: dload #10
    //   2185: dload #12
    //   2187: dload #14
    //   2189: aload #48
    //   2191: invokevirtual m_146908_ : ()F
    //   2194: aload #48
    //   2196: invokevirtual m_146909_ : ()F
    //   2199: invokevirtual m_9774_ : (DDDFF)V
    //   2202: iconst_1
    //   2203: istore #8
    //   2205: iload #8
    //   2207: ifne -> 2226
    //   2210: aload #7
    //   2212: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2215: ldc 'cnt1'
    //   2217: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2220: dload #46
    //   2222: dcmpl
    //   2223: iflt -> 2277
    //   2226: aload #7
    //   2228: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2231: ldc 'cnt1'
    //   2233: dload #46
    //   2235: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2238: aload #7
    //   2240: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2243: ldc 'cnt6'
    //   2245: aload #7
    //   2247: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2250: ldc 'cnt6'
    //   2252: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2255: ldc2_w 1.25
    //   2258: dadd
    //   2259: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2262: aload #7
    //   2264: new net/minecraft/world/phys/Vec3
    //   2267: dup
    //   2268: dconst_0
    //   2269: dconst_0
    //   2270: dconst_0
    //   2271: invokespecial <init> : (DDD)V
    //   2274: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2277: aload_0
    //   2278: ldc2_w 36.0
    //   2281: dload #40
    //   2283: dmul
    //   2284: aload #7
    //   2286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2289: ldc_w 'pitch'
    //   2292: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2295: dconst_1
    //   2296: dload #40
    //   2298: dmul
    //   2299: ldc2_w 2.0
    //   2302: dload #40
    //   2304: dmul
    //   2305: ldc2_w 4.0
    //   2308: aload #7
    //   2310: invokevirtual m_20185_ : ()D
    //   2313: aload #7
    //   2315: invokevirtual m_20185_ : ()D
    //   2318: aload #7
    //   2320: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2323: ldc 'x_power'
    //   2325: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2328: dload #40
    //   2330: dmul
    //   2331: dsub
    //   2332: aload #7
    //   2334: invokevirtual m_20186_ : ()D
    //   2337: aload #7
    //   2339: invokevirtual m_20206_ : ()F
    //   2342: f2d
    //   2343: ldc2_w 0.5
    //   2346: dmul
    //   2347: dadd
    //   2348: aload #7
    //   2350: invokevirtual m_20186_ : ()D
    //   2353: aload #7
    //   2355: invokevirtual m_20206_ : ()F
    //   2358: f2d
    //   2359: ldc2_w 0.5
    //   2362: dmul
    //   2363: dadd
    //   2364: aload #7
    //   2366: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2369: ldc_w 'y_power'
    //   2372: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2375: dload #40
    //   2377: dmul
    //   2378: dsub
    //   2379: aload #7
    //   2381: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2384: ldc_w 'yaw'
    //   2387: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2390: aload #7
    //   2392: invokevirtual m_20189_ : ()D
    //   2395: aload #7
    //   2397: invokevirtual m_20189_ : ()D
    //   2400: aload #7
    //   2402: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2405: ldc_w 'z_power'
    //   2408: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2411: dload #40
    //   2413: dmul
    //   2414: dsub
    //   2415: ldc_w 'minecraft:crit'
    //   2418: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2421: aload #7
    //   2423: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2426: ldc 'cnt1'
    //   2428: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2431: dload #46
    //   2433: dcmpl
    //   2434: iflt -> 2847
    //   2437: aload #7
    //   2439: instanceof net/minecraft/world/entity/LivingEntity
    //   2442: ifeq -> 2484
    //   2445: aload #7
    //   2447: checkcast net/minecraft/world/entity/LivingEntity
    //   2450: astore #48
    //   2452: aload #48
    //   2454: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2457: invokevirtual m_5776_ : ()Z
    //   2460: ifne -> 2484
    //   2463: aload #48
    //   2465: new net/minecraft/world/effect/MobEffectInstance
    //   2468: dup
    //   2469: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   2472: iconst_2
    //   2473: bipush #9
    //   2475: iconst_0
    //   2476: iconst_0
    //   2477: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2480: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2483: pop
    //   2484: aload #7
    //   2486: instanceof net/mcreator/jujutsucraft/entity/CarEntity
    //   2489: ifne -> 2816
    //   2492: aload #7
    //   2494: instanceof net/mcreator/jujutsucraft/entity/TruckEntity
    //   2497: ifne -> 2816
    //   2500: aload #7
    //   2502: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2505: ldc 'cnt1'
    //   2507: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2510: dload #46
    //   2512: dconst_1
    //   2513: dadd
    //   2514: dcmpl
    //   2515: ifne -> 2816
    //   2518: aload #7
    //   2520: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2523: ldc 'cnt1'
    //   2525: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2528: dstore #44
    //   2530: aload #7
    //   2532: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2535: ldc_w 'cnt2'
    //   2538: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2541: dstore #42
    //   2543: aload #7
    //   2545: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2548: ldc 'cnt1'
    //   2550: ldc2_w 9.0
    //   2553: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2556: aload #7
    //   2558: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2561: ldc_w 'cnt2'
    //   2564: dconst_0
    //   2565: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2568: aload #7
    //   2570: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2573: ldc_w 'x_knockback'
    //   2576: aload #7
    //   2578: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2581: ldc 'x_power'
    //   2583: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2586: dconst_1
    //   2587: dmul
    //   2588: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2591: aload #7
    //   2593: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2596: ldc_w 'y_knockback'
    //   2599: aload #7
    //   2601: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2604: ldc_w 'y_power'
    //   2607: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2610: dconst_1
    //   2611: dmul
    //   2612: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2615: aload #7
    //   2617: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2620: ldc_w 'z_knockback'
    //   2623: aload #7
    //   2625: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2628: ldc_w 'z_power'
    //   2631: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2634: dconst_1
    //   2635: dmul
    //   2636: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2639: aload #7
    //   2641: instanceof net/minecraft/world/entity/LivingEntity
    //   2644: ifeq -> 2692
    //   2647: aload #7
    //   2649: checkcast net/minecraft/world/entity/LivingEntity
    //   2652: astore #48
    //   2654: aload #48
    //   2656: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2659: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2662: invokevirtual get : ()Ljava/lang/Object;
    //   2665: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2668: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2671: ifeq -> 2692
    //   2674: aload #48
    //   2676: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2679: invokevirtual get : ()Ljava/lang/Object;
    //   2682: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2685: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2688: dconst_1
    //   2689: invokevirtual m_22100_ : (D)V
    //   2692: aload_0
    //   2693: dload_1
    //   2694: dload_3
    //   2695: dload #5
    //   2697: aload #7
    //   2699: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2702: aload #7
    //   2704: instanceof net/minecraft/world/entity/LivingEntity
    //   2707: ifeq -> 2755
    //   2710: aload #7
    //   2712: checkcast net/minecraft/world/entity/LivingEntity
    //   2715: astore #48
    //   2717: aload #48
    //   2719: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2722: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2725: invokevirtual get : ()Ljava/lang/Object;
    //   2728: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2731: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2734: ifeq -> 2755
    //   2737: aload #48
    //   2739: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2742: invokevirtual get : ()Ljava/lang/Object;
    //   2745: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2748: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2751: dconst_0
    //   2752: invokevirtual m_22100_ : (D)V
    //   2755: aload #7
    //   2757: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2760: ldc 'cnt1'
    //   2762: dload #44
    //   2764: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2767: aload #7
    //   2769: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2772: ldc_w 'cnt2'
    //   2775: dload #42
    //   2777: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2780: aload #7
    //   2782: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2785: ldc_w 'x_knockback'
    //   2788: dconst_0
    //   2789: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2792: aload #7
    //   2794: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2797: ldc_w 'y_knockback'
    //   2800: dconst_0
    //   2801: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2804: aload #7
    //   2806: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2809: ldc_w 'z_knockback'
    //   2812: dconst_0
    //   2813: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2816: aload #7
    //   2818: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2821: ldc 'cnt1'
    //   2823: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2826: dload #46
    //   2828: ldc2_w 10.0
    //   2831: dadd
    //   2832: dcmpl
    //   2833: ifle -> 2847
    //   2836: aload #7
    //   2838: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2841: ldc 'skill'
    //   2843: dconst_0
    //   2844: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2847: aload #7
    //   2849: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2852: ldc 'attack'
    //   2854: iconst_1
    //   2855: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2858: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #30	-> 0
    //   #31	-> 5
    //   #32	-> 6
    //   #33	-> 9
    //   #34	-> 12
    //   #35	-> 15
    //   #36	-> 18
    //   #37	-> 21
    //   #38	-> 24
    //   #39	-> 27
    //   #40	-> 30
    //   #41	-> 33
    //   #42	-> 36
    //   #43	-> 39
    //   #44	-> 42
    //   #45	-> 45
    //   #46	-> 48
    //   #47	-> 51
    //   #48	-> 54
    //   #49	-> 57
    //   #50	-> 60
    //   #51	-> 63
    //   #52	-> 66
    //   #53	-> 69
    //   #54	-> 91
    //   #55	-> 109
    //   #56	-> 116
    //   #57	-> 121
    //   #58	-> 137
    //   #60	-> 142
    //   #61	-> 159
    //   #62	-> 185
    //   #63	-> 221
    //   #64	-> 247
    //   #65	-> 267
    //   #66	-> 301
    //   #67	-> 331
    //   #68	-> 342
    //   #69	-> 354
    //   #70	-> 391
    //   #71	-> 428
    //   #72	-> 463
    //   #73	-> 500
    //   #76	-> 511
    //   #77	-> 528
    //   #80	-> 539
    //   #81	-> 561
    //   #83	-> 587
    //   #84	-> 604
    //   #85	-> 628
    //   #87	-> 636
    //   #88	-> 667
    //   #92	-> 688
    //   #95	-> 691
    //   #96	-> 704
    //   #97	-> 719
    //   #98	-> 730
    //   #99	-> 751
    //   #102	-> 768
    //   #103	-> 785
    //   #105	-> 797
    //   #108	-> 807
    //   #109	-> 824
    //   #110	-> 840
    //   #111	-> 857
    //   #112	-> 870
    //   #113	-> 919
    //   #114	-> 940
    //   #115	-> 955
    //   #116	-> 985
    //   #117	-> 1012
    //   #118	-> 1072
    //   #116	-> 1101
    //   #120	-> 1104
    //   #121	-> 1129
    //   #122	-> 1155
    //   #123	-> 1181
    //   #124	-> 1198
    //   #125	-> 1215
    //   #126	-> 1250
    //   #127	-> 1270
    //   #129	-> 1276
    //   #130	-> 1292
    //   #131	-> 1309
    //   #132	-> 1326
    //   #133	-> 1343
    //   #135	-> 1357
    //   #137	-> 1375
    //   #138	-> 1402
    //   #139	-> 1424
    //   #140	-> 1431
    //   #141	-> 1438
    //   #142	-> 1445
    //   #144	-> 1452
    //   #145	-> 1459
    //   #146	-> 1466
    //   #147	-> 1473
    //   #148	-> 1496
    //   #149	-> 1520
    //   #150	-> 1544
    //   #151	-> 1559
    //   #152	-> 1564
    //   #153	-> 1580
    //   #154	-> 1597
    //   #155	-> 1611
    //   #156	-> 1625
    //   #157	-> 1636
    //   #158	-> 1659
    //   #160	-> 1675
    //   #161	-> 1701
    //   #162	-> 1745
    //   #163	-> 1776
    //   #164	-> 1783
    //   #165	-> 1791
    //   #166	-> 1826
    //   #167	-> 1837
    //   #168	-> 1840
    //   #169	-> 1849
    //   #174	-> 1852
    //   #178	-> 1855
    //   #181	-> 1893
    //   #182	-> 1900
    //   #183	-> 1907
    //   #150	-> 1914
    //   #185	-> 1920
    //   #186	-> 1932
    //   #187	-> 1944
    //   #188	-> 1956
    //   #189	-> 1967
    //   #190	-> 1972
    //   #191	-> 1982
    //   #192	-> 1989
    //   #193	-> 1996
    //   #194	-> 2003
    //   #195	-> 2017
    //   #196	-> 2020
    //   #197	-> 2048
    //   #198	-> 2051
    //   #200	-> 2058
    //   #201	-> 2086
    //   #202	-> 2089
    //   #204	-> 2096
    //   #205	-> 2124
    //   #206	-> 2127
    //   #208	-> 2134
    //   #209	-> 2139
    //   #194	-> 2142
    //   #213	-> 2148
    //   #214	-> 2152
    //   #215	-> 2163
    //   #216	-> 2178
    //   #219	-> 2202
    //   #221	-> 2205
    //   #222	-> 2226
    //   #223	-> 2238
    //   #224	-> 2262
    //   #226	-> 2277
    //   #227	-> 2334
    //   #228	-> 2397
    //   #226	-> 2418
    //   #230	-> 2421
    //   #231	-> 2437
    //   #232	-> 2463
    //   #233	-> 2484
    //   #234	-> 2500
    //   #235	-> 2518
    //   #236	-> 2530
    //   #237	-> 2543
    //   #238	-> 2556
    //   #239	-> 2568
    //   #240	-> 2591
    //   #241	-> 2615
    //   #243	-> 2639
    //   #244	-> 2674
    //   #245	-> 2692
    //   #246	-> 2702
    //   #247	-> 2737
    //   #249	-> 2755
    //   #250	-> 2767
    //   #251	-> 2780
    //   #252	-> 2792
    //   #253	-> 2804
    //   #256	-> 2816
    //   #257	-> 2836
    //   #261	-> 2847
    //   #262	-> 2858
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   174	47	48	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   236	31	48	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   316	8	48	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   369	8	49	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   406	8	50	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   443	8	51	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   478	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   667	21	48	_setval	D
    //   743	25	48	_level	Lnet/minecraft/world/level/Level;
    //   870	49	48	_level	Lnet/minecraft/server/level/ServerLevel;
    //   932	23	48	_level	Lnet/minecraft/world/level/Level;
    //   970	8	48	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1000	8	49	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1027	8	50	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1054	8	49	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1087	8	49	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1230	40	48	_livingEntity65	Lnet/minecraft/world/entity/LivingEntity;
    //   1776	76	52	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1701	154	49	_center	Lnet/minecraft/world/phys/Vec3;
    //   1745	110	50	_entfound	Ljava/util/List;
    //   1547	373	48	index0	I
    //   2006	142	48	index1	I
    //   2178	24	49	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2152	50	48	_ent	Lnet/minecraft/world/entity/Entity;
    //   2452	32	48	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2654	38	48	_livingEntity148	Lnet/minecraft/world/entity/LivingEntity;
    //   2717	38	48	_livingEntity149	Lnet/minecraft/world/entity/LivingEntity;
    //   0	2859	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2859	1	x	D
    //   0	2859	3	y	D
    //   0	2859	5	z	D
    //   0	2859	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2850	8	logic_a	Z
    //   12	2847	9	SUCCESS	Z
    //   15	2844	10	x_pos	D
    //   18	2841	12	y_pos	D
    //   21	2838	14	z_pos	D
    //   24	2835	16	yaw	D
    //   27	2832	18	picth	D
    //   30	2829	20	CNT6	D
    //   33	2826	22	tick	D
    //   36	2823	24	x_power	D
    //   39	2820	26	y_power	D
    //   42	2817	28	z_power	D
    //   45	2814	30	dis	D
    //   48	2811	32	HP	D
    //   51	2808	34	rnd	D
    //   54	2805	36	strength	D
    //   57	2802	38	distance	D
    //   60	2799	40	range	D
    //   63	2796	42	old_cnt2	D
    //   66	2793	44	old_cnt1	D
    //   69	2790	46	attack_time	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1745	110	50	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillTakabaKickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */