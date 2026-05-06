package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueEnergyWave1Procedure {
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
    //   45: aload #7
    //   47: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   50: ldc 'cnt1'
    //   52: aload #7
    //   54: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   57: ldc 'cnt1'
    //   59: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   62: dconst_1
    //   63: dadd
    //   64: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   67: aload #7
    //   69: instanceof net/minecraft/world/entity/Mob
    //   72: ifeq -> 90
    //   75: aload #7
    //   77: checkcast net/minecraft/world/entity/Mob
    //   80: astore #33
    //   82: aload #33
    //   84: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   87: goto -> 91
    //   90: aconst_null
    //   91: instanceof net/minecraft/world/entity/LivingEntity
    //   94: ifeq -> 263
    //   97: aload #7
    //   99: instanceof net/minecraft/world/entity/LivingEntity
    //   102: ifeq -> 144
    //   105: aload #7
    //   107: checkcast net/minecraft/world/entity/LivingEntity
    //   110: astore #34
    //   112: aload #34
    //   114: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   117: invokevirtual m_5776_ : ()Z
    //   120: ifne -> 144
    //   123: aload #34
    //   125: new net/minecraft/world/effect/MobEffectInstance
    //   128: dup
    //   129: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   132: iconst_2
    //   133: bipush #9
    //   135: iconst_0
    //   136: iconst_0
    //   137: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   140: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   143: pop
    //   144: aload #7
    //   146: instanceof net/minecraft/world/entity/Mob
    //   149: ifeq -> 167
    //   152: aload #7
    //   154: checkcast net/minecraft/world/entity/Mob
    //   157: astore #34
    //   159: aload #34
    //   161: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   164: goto -> 168
    //   167: aconst_null
    //   168: invokevirtual m_20185_ : ()D
    //   171: aload #7
    //   173: instanceof net/minecraft/world/entity/Mob
    //   176: ifeq -> 194
    //   179: aload #7
    //   181: checkcast net/minecraft/world/entity/Mob
    //   184: astore #35
    //   186: aload #35
    //   188: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   191: goto -> 195
    //   194: aconst_null
    //   195: invokevirtual m_20186_ : ()D
    //   198: aload #7
    //   200: instanceof net/minecraft/world/entity/Mob
    //   203: ifeq -> 221
    //   206: aload #7
    //   208: checkcast net/minecraft/world/entity/Mob
    //   211: astore #34
    //   213: aload #34
    //   215: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   218: goto -> 222
    //   221: aconst_null
    //   222: invokevirtual m_20206_ : ()F
    //   225: f2d
    //   226: ldc2_w 0.5
    //   229: dmul
    //   230: dadd
    //   231: aload #7
    //   233: instanceof net/minecraft/world/entity/Mob
    //   236: ifeq -> 254
    //   239: aload #7
    //   241: checkcast net/minecraft/world/entity/Mob
    //   244: astore #34
    //   246: aload #34
    //   248: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   251: goto -> 255
    //   254: aconst_null
    //   255: invokevirtual m_20189_ : ()D
    //   258: aload #7
    //   260: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   263: aload #7
    //   265: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   268: dstore #25
    //   270: aload #7
    //   272: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   275: ldc 'x_power'
    //   277: aload #7
    //   279: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   282: getfield f_82479_ : D
    //   285: ldc2_w 3.0
    //   288: dmul
    //   289: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   292: aload #7
    //   294: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   297: ldc 'y_power'
    //   299: aload #7
    //   301: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   304: getfield f_82480_ : D
    //   307: ldc2_w 3.0
    //   310: dmul
    //   311: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   314: aload #7
    //   316: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   319: ldc 'z_power'
    //   321: aload #7
    //   323: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   326: getfield f_82481_ : D
    //   329: ldc2_w 3.0
    //   332: dmul
    //   333: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   336: aload #7
    //   338: invokevirtual m_146908_ : ()F
    //   341: ldc 90.0
    //   343: fadd
    //   344: f2d
    //   345: invokestatic toRadians : (D)D
    //   348: dstore #17
    //   350: aload #7
    //   352: invokevirtual m_146909_ : ()F
    //   355: f2d
    //   356: invokestatic toRadians : (D)D
    //   359: dstore #19
    //   361: ldc2_w 1.5
    //   364: aload #7
    //   366: invokevirtual m_20205_ : ()F
    //   369: f2d
    //   370: dadd
    //   371: dstore #23
    //   373: aload #7
    //   375: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   378: ldc 'x_pos'
    //   380: aload #7
    //   382: invokevirtual m_20185_ : ()D
    //   385: dload #17
    //   387: invokestatic cos : (D)D
    //   390: dload #19
    //   392: invokestatic cos : (D)D
    //   395: dmul
    //   396: dload #23
    //   398: dmul
    //   399: dadd
    //   400: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   403: aload #7
    //   405: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   408: ldc 'y_pos'
    //   410: aload #7
    //   412: invokevirtual m_20186_ : ()D
    //   415: aload #7
    //   417: invokevirtual m_20206_ : ()F
    //   420: f2d
    //   421: ldc2_w 0.75
    //   424: dmul
    //   425: dadd
    //   426: dload #19
    //   428: invokestatic sin : (D)D
    //   431: ldc2_w -1.0
    //   434: dmul
    //   435: dload #23
    //   437: dmul
    //   438: dadd
    //   439: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   442: aload #7
    //   444: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   447: ldc 'z_pos'
    //   449: aload #7
    //   451: invokevirtual m_20189_ : ()D
    //   454: dload #17
    //   456: invokestatic sin : (D)D
    //   459: dload #19
    //   461: invokestatic cos : (D)D
    //   464: dmul
    //   465: dload #23
    //   467: dmul
    //   468: dadd
    //   469: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   472: aload #7
    //   474: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   477: ldc 'x_pos'
    //   479: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   482: dstore #9
    //   484: aload #7
    //   486: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   489: ldc 'y_pos'
    //   491: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   494: dstore #11
    //   496: aload #7
    //   498: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   501: ldc 'z_pos'
    //   503: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   506: dstore #13
    //   508: aload #7
    //   510: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   513: ldc 'cnt1'
    //   515: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   518: ldc2_w 10.0
    //   521: dcmpg
    //   522: ifgt -> 1461
    //   525: aload #7
    //   527: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   530: ldc 'cnt1'
    //   532: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   535: dconst_1
    //   536: dcmpl
    //   537: ifne -> 673
    //   540: aload_0
    //   541: instanceof net/minecraft/world/level/Level
    //   544: ifeq -> 649
    //   547: aload_0
    //   548: checkcast net/minecraft/world/level/Level
    //   551: astore #33
    //   553: aload #33
    //   555: invokevirtual m_5776_ : ()Z
    //   558: ifne -> 608
    //   561: aload #33
    //   563: aconst_null
    //   564: dload_1
    //   565: dload_3
    //   566: dload #5
    //   568: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   571: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   574: new net/minecraft/resources/ResourceLocation
    //   577: dup
    //   578: ldc 'jujutsucraft:electric_shock'
    //   580: invokespecial <init> : (Ljava/lang/String;)V
    //   583: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   588: checkcast net/minecraft/sounds/SoundEvent
    //   591: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   594: ldc2_w 2.0
    //   597: dload #25
    //   599: dmul
    //   600: d2f
    //   601: fconst_1
    //   602: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   605: goto -> 649
    //   608: aload #33
    //   610: dload_1
    //   611: dload_3
    //   612: dload #5
    //   614: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   617: new net/minecraft/resources/ResourceLocation
    //   620: dup
    //   621: ldc 'jujutsucraft:electric_shock'
    //   623: invokespecial <init> : (Ljava/lang/String;)V
    //   626: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   631: checkcast net/minecraft/sounds/SoundEvent
    //   634: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   637: ldc2_w 2.0
    //   640: dload #25
    //   642: dmul
    //   643: d2f
    //   644: fconst_1
    //   645: iconst_0
    //   646: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   649: aload #7
    //   651: instanceof net/minecraft/world/entity/LivingEntity
    //   654: ifeq -> 673
    //   657: aload #7
    //   659: checkcast net/minecraft/world/entity/LivingEntity
    //   662: astore #33
    //   664: aload #33
    //   666: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   669: iconst_1
    //   670: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   673: aload #7
    //   675: instanceof net/minecraft/world/entity/LivingEntity
    //   678: ifeq -> 735
    //   681: aload #7
    //   683: checkcast net/minecraft/world/entity/LivingEntity
    //   686: astore #33
    //   688: aload #33
    //   690: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   693: invokevirtual m_5776_ : ()Z
    //   696: ifne -> 735
    //   699: aload #33
    //   701: new net/minecraft/world/effect/MobEffectInstance
    //   704: dup
    //   705: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   708: invokevirtual get : ()Ljava/lang/Object;
    //   711: checkcast net/minecraft/world/effect/MobEffect
    //   714: aload #7
    //   716: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   719: ldc 'COOLDOWN_TICKS'
    //   721: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   724: d2i
    //   725: iconst_0
    //   726: iconst_0
    //   727: iconst_0
    //   728: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   731: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   734: pop
    //   735: aload #7
    //   737: instanceof net/minecraft/world/entity/Mob
    //   740: ifeq -> 758
    //   743: aload #7
    //   745: checkcast net/minecraft/world/entity/Mob
    //   748: astore #33
    //   750: aload #33
    //   752: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   755: goto -> 759
    //   758: aconst_null
    //   759: instanceof net/minecraft/world/entity/LivingEntity
    //   762: ifeq -> 976
    //   765: aload #7
    //   767: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   770: ldc 'PRESS_Z'
    //   772: iconst_0
    //   773: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   776: aload_0
    //   777: aload #7
    //   779: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   782: ldc2_w 8.0
    //   785: dcmpl
    //   786: ifle -> 947
    //   789: aload #7
    //   791: instanceof net/minecraft/world/entity/Mob
    //   794: ifeq -> 812
    //   797: aload #7
    //   799: checkcast net/minecraft/world/entity/Mob
    //   802: astore #34
    //   804: aload #34
    //   806: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   809: goto -> 813
    //   812: aconst_null
    //   813: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   816: ldc 'skill'
    //   818: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   821: dconst_0
    //   822: dcmpl
    //   823: ifeq -> 936
    //   826: aload #7
    //   828: instanceof net/minecraft/world/entity/Mob
    //   831: ifeq -> 849
    //   834: aload #7
    //   836: checkcast net/minecraft/world/entity/Mob
    //   839: astore #35
    //   841: aload #35
    //   843: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   846: goto -> 850
    //   849: aconst_null
    //   850: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   853: ldc 'skill'
    //   855: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   858: dconst_0
    //   859: dcmpl
    //   860: ifeq -> 898
    //   863: aload #7
    //   865: instanceof net/minecraft/world/entity/Mob
    //   868: ifeq -> 886
    //   871: aload #7
    //   873: checkcast net/minecraft/world/entity/Mob
    //   876: astore #36
    //   878: aload #36
    //   880: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   883: goto -> 887
    //   886: aconst_null
    //   887: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   890: ldc 'attack'
    //   892: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   895: ifne -> 936
    //   898: aload #7
    //   900: instanceof net/minecraft/world/entity/Mob
    //   903: ifeq -> 921
    //   906: aload #7
    //   908: checkcast net/minecraft/world/entity/Mob
    //   911: astore #37
    //   913: aload #37
    //   915: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   918: goto -> 922
    //   921: aconst_null
    //   922: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   925: ldc_w 'Damage'
    //   928: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   931: dconst_0
    //   932: dcmpl
    //   933: ifne -> 947
    //   936: aload #7
    //   938: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   941: ldc 'PRESS_Z'
    //   943: iconst_1
    //   944: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   947: aload #7
    //   949: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   952: ldc_w 'cnt6'
    //   955: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   958: ldc2_w 5.0
    //   961: dcmpl
    //   962: iflt -> 976
    //   965: aload #7
    //   967: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   970: ldc 'PRESS_Z'
    //   972: iconst_0
    //   973: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   976: aload #7
    //   978: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   981: ldc 'PRESS_Z'
    //   983: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   986: ifeq -> 1187
    //   989: aload #7
    //   991: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   994: ldc 'cnt1'
    //   996: aload #7
    //   998: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1001: ldc 'cnt1'
    //   1003: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1006: ldc2_w 9.0
    //   1009: invokestatic min : (DD)D
    //   1012: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1015: aload #7
    //   1017: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1020: ldc_w 'cnt6'
    //   1023: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1026: ldc2_w 5.0
    //   1029: dcmpg
    //   1030: ifge -> 1187
    //   1033: aload #7
    //   1035: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1038: ldc_w 'cnt6'
    //   1041: aload #7
    //   1043: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1046: ldc_w 'cnt6'
    //   1049: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1052: ldc2_w 0.1
    //   1055: dadd
    //   1056: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1059: aload #7
    //   1061: instanceof net/minecraft/world/entity/player/Player
    //   1064: ifeq -> 1117
    //   1067: aload #7
    //   1069: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1072: aconst_null
    //   1073: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1076: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1079: dup
    //   1080: invokespecial <init> : ()V
    //   1083: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1086: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1089: getfield PlayerCursePowerChange : D
    //   1092: dconst_1
    //   1093: dsub
    //   1094: dstore #33
    //   1096: aload #7
    //   1098: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1101: aconst_null
    //   1102: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1105: dload #33
    //   1107: aload #7
    //   1109: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1114: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1117: aload #7
    //   1119: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1122: ldc_w 'cnt6'
    //   1125: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1128: ldc2_w 5.0
    //   1131: dcmpl
    //   1132: iflt -> 1187
    //   1135: aload #7
    //   1137: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1140: ldc_w 'cnt6'
    //   1143: ldc2_w 5.0
    //   1146: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1149: aload_0
    //   1150: instanceof net/minecraft/world/level/Level
    //   1153: ifeq -> 1187
    //   1156: aload_0
    //   1157: checkcast net/minecraft/world/level/Level
    //   1160: astore #33
    //   1162: aload #33
    //   1164: invokevirtual m_5776_ : ()Z
    //   1167: ifne -> 1187
    //   1170: aload #33
    //   1172: aconst_null
    //   1173: dload #9
    //   1175: dload #11
    //   1177: dload #13
    //   1179: fconst_0
    //   1180: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1183: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1186: pop
    //   1187: aload #7
    //   1189: instanceof net/minecraft/world/entity/LivingEntity
    //   1192: ifeq -> 1242
    //   1195: aload #7
    //   1197: checkcast net/minecraft/world/entity/LivingEntity
    //   1200: astore #33
    //   1202: aload #33
    //   1204: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1207: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1210: invokevirtual get : ()Ljava/lang/Object;
    //   1213: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1216: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1219: ifeq -> 1242
    //   1222: aload #33
    //   1224: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1227: invokevirtual get : ()Ljava/lang/Object;
    //   1230: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1233: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1236: ldc2_w -4.0
    //   1239: invokevirtual m_22100_ : (D)V
    //   1242: aload_0
    //   1243: aload #7
    //   1245: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1248: ldc_w 3.0
    //   1251: aload #7
    //   1253: invokevirtual m_20205_ : ()F
    //   1256: fadd
    //   1257: f2d
    //   1258: dstore #23
    //   1260: iconst_0
    //   1261: istore #33
    //   1263: iload #33
    //   1265: ldc2_w 2.0
    //   1268: dload #25
    //   1270: dmul
    //   1271: d2i
    //   1272: if_icmpge -> 1402
    //   1275: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1278: dconst_0
    //   1279: ldc2_w 360.0
    //   1282: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1285: invokestatic toRadians : (D)D
    //   1288: dstore #17
    //   1290: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1293: dconst_0
    //   1294: ldc2_w 360.0
    //   1297: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1300: invokestatic toRadians : (D)D
    //   1303: dstore #19
    //   1305: aload_0
    //   1306: dconst_0
    //   1307: dconst_1
    //   1308: dconst_0
    //   1309: dload #23
    //   1311: dload #9
    //   1313: dload #17
    //   1315: invokestatic cos : (D)D
    //   1318: dload #19
    //   1320: invokestatic cos : (D)D
    //   1323: dmul
    //   1324: dload #23
    //   1326: dmul
    //   1327: dadd
    //   1328: dload #9
    //   1330: dload #11
    //   1332: dload #19
    //   1334: invokestatic sin : (D)D
    //   1337: ldc2_w -1.0
    //   1340: dmul
    //   1341: dload #23
    //   1343: dmul
    //   1344: dadd
    //   1345: dload #11
    //   1347: dload #13
    //   1349: dload #17
    //   1351: invokestatic sin : (D)D
    //   1354: dload #19
    //   1356: invokestatic cos : (D)D
    //   1359: dmul
    //   1360: dload #23
    //   1362: dmul
    //   1363: dadd
    //   1364: dload #13
    //   1366: aload #7
    //   1368: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1371: ldc_w 'cnt6'
    //   1374: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1377: ldc2_w 5.0
    //   1380: dcmpl
    //   1381: iflt -> 1390
    //   1384: ldc_w 'minecraft:enchanted_hit'
    //   1387: goto -> 1393
    //   1390: ldc_w 'minecraft:crit'
    //   1393: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1396: iinc #33, 1
    //   1399: goto -> 1263
    //   1402: invokestatic random : ()D
    //   1405: ldc2_w 0.2
    //   1408: dcmpg
    //   1409: ifge -> 1461
    //   1412: aload_0
    //   1413: instanceof net/minecraft/server/level/ServerLevel
    //   1416: ifeq -> 1461
    //   1419: aload_0
    //   1420: checkcast net/minecraft/server/level/ServerLevel
    //   1423: astore #33
    //   1425: aload #33
    //   1427: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_THUNDER_BLUE_MINI : Lnet/minecraftforge/registries/RegistryObject;
    //   1430: invokevirtual get : ()Ljava/lang/Object;
    //   1433: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1436: dload #9
    //   1438: dload #11
    //   1440: dload #13
    //   1442: dconst_1
    //   1443: dload #25
    //   1445: dmul
    //   1446: d2i
    //   1447: ldc2_w 0.1
    //   1450: ldc2_w 0.1
    //   1453: ldc2_w 0.1
    //   1456: dconst_0
    //   1457: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1460: pop
    //   1461: aload #7
    //   1463: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1466: ldc 'cnt1'
    //   1468: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1471: ldc2_w 11.0
    //   1474: dcmpl
    //   1475: ifne -> 2225
    //   1478: bipush #100
    //   1480: aload #7
    //   1482: instanceof net/minecraft/world/entity/LivingEntity
    //   1485: ifeq -> 1520
    //   1488: aload #7
    //   1490: checkcast net/minecraft/world/entity/LivingEntity
    //   1493: astore #33
    //   1495: aload #33
    //   1497: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1500: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1503: ifeq -> 1520
    //   1506: aload #33
    //   1508: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1511: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1514: invokevirtual m_19564_ : ()I
    //   1517: goto -> 1521
    //   1520: iconst_0
    //   1521: bipush #10
    //   1523: imul
    //   1524: iadd
    //   1525: i2d
    //   1526: dstore #15
    //   1528: aload_0
    //   1529: instanceof net/minecraft/world/level/Level
    //   1532: ifeq -> 1639
    //   1535: aload_0
    //   1536: checkcast net/minecraft/world/level/Level
    //   1539: astore #33
    //   1541: aload #33
    //   1543: invokevirtual m_5776_ : ()Z
    //   1546: ifne -> 1597
    //   1549: aload #33
    //   1551: aconst_null
    //   1552: dload_1
    //   1553: dload_3
    //   1554: dload #5
    //   1556: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1559: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1562: new net/minecraft/resources/ResourceLocation
    //   1565: dup
    //   1566: ldc_w 'entity.wither.shoot'
    //   1569: invokespecial <init> : (Ljava/lang/String;)V
    //   1572: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1577: checkcast net/minecraft/sounds/SoundEvent
    //   1580: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1583: ldc2_w 2.0
    //   1586: dload #25
    //   1588: dmul
    //   1589: d2f
    //   1590: fconst_1
    //   1591: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1594: goto -> 1639
    //   1597: aload #33
    //   1599: dload_1
    //   1600: dload_3
    //   1601: dload #5
    //   1603: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1606: new net/minecraft/resources/ResourceLocation
    //   1609: dup
    //   1610: ldc_w 'entity.wither.shoot'
    //   1613: invokespecial <init> : (Ljava/lang/String;)V
    //   1616: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1621: checkcast net/minecraft/sounds/SoundEvent
    //   1624: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1627: ldc2_w 2.0
    //   1630: dload #25
    //   1632: dmul
    //   1633: d2f
    //   1634: fconst_1
    //   1635: iconst_0
    //   1636: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1639: aload_0
    //   1640: instanceof net/minecraft/world/level/Level
    //   1643: ifeq -> 1754
    //   1646: aload_0
    //   1647: checkcast net/minecraft/world/level/Level
    //   1650: astore #33
    //   1652: aload #33
    //   1654: invokevirtual m_5776_ : ()Z
    //   1657: ifne -> 1710
    //   1660: aload #33
    //   1662: aconst_null
    //   1663: dload_1
    //   1664: dload_3
    //   1665: dload #5
    //   1667: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1670: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1673: new net/minecraft/resources/ResourceLocation
    //   1676: dup
    //   1677: ldc_w 'entity.wither.shoot'
    //   1680: invokespecial <init> : (Ljava/lang/String;)V
    //   1683: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1688: checkcast net/minecraft/sounds/SoundEvent
    //   1691: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1694: ldc2_w 2.0
    //   1697: dload #25
    //   1699: dmul
    //   1700: d2f
    //   1701: ldc_w 0.75
    //   1704: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1707: goto -> 1754
    //   1710: aload #33
    //   1712: dload_1
    //   1713: dload_3
    //   1714: dload #5
    //   1716: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1719: new net/minecraft/resources/ResourceLocation
    //   1722: dup
    //   1723: ldc_w 'entity.wither.shoot'
    //   1726: invokespecial <init> : (Ljava/lang/String;)V
    //   1729: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1734: checkcast net/minecraft/sounds/SoundEvent
    //   1737: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1740: ldc2_w 2.0
    //   1743: dload #25
    //   1745: dmul
    //   1746: d2f
    //   1747: ldc_w 0.75
    //   1750: iconst_0
    //   1751: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1754: aload_0
    //   1755: instanceof net/minecraft/world/level/Level
    //   1758: ifeq -> 1869
    //   1761: aload_0
    //   1762: checkcast net/minecraft/world/level/Level
    //   1765: astore #33
    //   1767: aload #33
    //   1769: invokevirtual m_5776_ : ()Z
    //   1772: ifne -> 1825
    //   1775: aload #33
    //   1777: aconst_null
    //   1778: dload_1
    //   1779: dload_3
    //   1780: dload #5
    //   1782: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1785: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1788: new net/minecraft/resources/ResourceLocation
    //   1791: dup
    //   1792: ldc_w 'entity.wither.shoot'
    //   1795: invokespecial <init> : (Ljava/lang/String;)V
    //   1798: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1803: checkcast net/minecraft/sounds/SoundEvent
    //   1806: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1809: ldc2_w 2.0
    //   1812: dload #25
    //   1814: dmul
    //   1815: d2f
    //   1816: ldc_w 0.5
    //   1819: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1822: goto -> 1869
    //   1825: aload #33
    //   1827: dload_1
    //   1828: dload_3
    //   1829: dload #5
    //   1831: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1834: new net/minecraft/resources/ResourceLocation
    //   1837: dup
    //   1838: ldc_w 'entity.wither.shoot'
    //   1841: invokespecial <init> : (Ljava/lang/String;)V
    //   1844: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1849: checkcast net/minecraft/sounds/SoundEvent
    //   1852: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1855: ldc2_w 2.0
    //   1858: dload #25
    //   1860: dmul
    //   1861: d2f
    //   1862: ldc_w 0.5
    //   1865: iconst_0
    //   1866: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1869: aload_0
    //   1870: instanceof net/minecraft/server/level/ServerLevel
    //   1873: ifeq -> 2225
    //   1876: aload_0
    //   1877: checkcast net/minecraft/server/level/ServerLevel
    //   1880: astore #33
    //   1882: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENERGY_BALL_WHITE : Lnet/minecraftforge/registries/RegistryObject;
    //   1885: invokevirtual get : ()Ljava/lang/Object;
    //   1888: checkcast net/minecraft/world/entity/EntityType
    //   1891: aload #33
    //   1893: aconst_null
    //   1894: aconst_null
    //   1895: dload #9
    //   1897: dload #11
    //   1899: dload #13
    //   1901: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1904: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1907: iconst_0
    //   1908: iconst_0
    //   1909: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1912: astore #34
    //   1914: aload #34
    //   1916: ifnull -> 2225
    //   1919: aload #34
    //   1921: aload_0
    //   1922: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1927: invokeinterface m_188501_ : ()F
    //   1932: ldc_w 360.0
    //   1935: fmul
    //   1936: invokevirtual m_146922_ : (F)V
    //   1939: aload #7
    //   1941: aload #34
    //   1943: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1946: aload #34
    //   1948: astore #35
    //   1950: aload #35
    //   1952: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1955: invokevirtual m_5776_ : ()Z
    //   1958: ifne -> 2053
    //   1961: aload #35
    //   1963: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1966: ifnull -> 2053
    //   1969: aload #35
    //   1971: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1974: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1977: new net/minecraft/commands/CommandSourceStack
    //   1980: dup
    //   1981: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1984: aload #35
    //   1986: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1989: aload #35
    //   1991: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1994: aload #35
    //   1996: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1999: instanceof net/minecraft/server/level/ServerLevel
    //   2002: ifeq -> 2016
    //   2005: aload #35
    //   2007: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2010: checkcast net/minecraft/server/level/ServerLevel
    //   2013: goto -> 2017
    //   2016: aconst_null
    //   2017: iconst_4
    //   2018: aload #35
    //   2020: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2023: invokeinterface getString : ()Ljava/lang/String;
    //   2028: aload #35
    //   2030: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2033: aload #35
    //   2035: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2038: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2041: aload #35
    //   2043: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2046: ldc_w 'data merge entity @s {NoAI:1b}'
    //   2049: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2052: pop
    //   2053: aload #34
    //   2055: astore #35
    //   2057: aload #35
    //   2059: aload #7
    //   2061: invokevirtual m_146908_ : ()F
    //   2064: invokevirtual m_146922_ : (F)V
    //   2067: aload #35
    //   2069: aload #7
    //   2071: invokevirtual m_146909_ : ()F
    //   2074: invokevirtual m_146926_ : (F)V
    //   2077: aload #35
    //   2079: aload #35
    //   2081: invokevirtual m_146908_ : ()F
    //   2084: invokevirtual m_5618_ : (F)V
    //   2087: aload #35
    //   2089: aload #35
    //   2091: invokevirtual m_146908_ : ()F
    //   2094: invokevirtual m_5616_ : (F)V
    //   2097: aload #35
    //   2099: aload #35
    //   2101: invokevirtual m_146908_ : ()F
    //   2104: putfield f_19859_ : F
    //   2107: aload #35
    //   2109: aload #35
    //   2111: invokevirtual m_146909_ : ()F
    //   2114: putfield f_19860_ : F
    //   2117: aload #35
    //   2119: instanceof net/minecraft/world/entity/LivingEntity
    //   2122: ifeq -> 2152
    //   2125: aload #35
    //   2127: checkcast net/minecraft/world/entity/LivingEntity
    //   2130: astore #36
    //   2132: aload #36
    //   2134: aload #36
    //   2136: invokevirtual m_146908_ : ()F
    //   2139: putfield f_20884_ : F
    //   2142: aload #36
    //   2144: aload #36
    //   2146: invokevirtual m_146908_ : ()F
    //   2149: putfield f_20886_ : F
    //   2152: aload #34
    //   2154: instanceof net/minecraft/world/entity/LivingEntity
    //   2157: ifeq -> 2194
    //   2160: aload #34
    //   2162: checkcast net/minecraft/world/entity/LivingEntity
    //   2165: astore #35
    //   2167: aload #35
    //   2169: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2172: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2175: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2178: ifeq -> 2194
    //   2181: aload #35
    //   2183: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2186: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2189: dload #15
    //   2191: invokevirtual m_22100_ : (D)V
    //   2194: aload #34
    //   2196: instanceof net/minecraft/world/entity/LivingEntity
    //   2199: ifeq -> 2217
    //   2202: aload #34
    //   2204: checkcast net/minecraft/world/entity/LivingEntity
    //   2207: astore #35
    //   2209: aload #35
    //   2211: dload #15
    //   2213: d2f
    //   2214: invokevirtual m_21153_ : (F)V
    //   2217: aload #33
    //   2219: aload #34
    //   2221: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2224: pop
    //   2225: aload #7
    //   2227: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2230: ldc 'cnt1'
    //   2232: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2235: ldc2_w 12.0
    //   2238: dcmpl
    //   2239: iflt -> 2253
    //   2242: aload #7
    //   2244: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2247: ldc 'skill'
    //   2249: dconst_0
    //   2250: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2253: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #34	-> 0
    //   #35	-> 5
    //   #36	-> 6
    //   #37	-> 9
    //   #38	-> 12
    //   #39	-> 15
    //   #40	-> 18
    //   #41	-> 21
    //   #42	-> 24
    //   #43	-> 27
    //   #44	-> 30
    //   #45	-> 33
    //   #46	-> 36
    //   #47	-> 39
    //   #48	-> 42
    //   #49	-> 45
    //   #50	-> 67
    //   #51	-> 97
    //   #52	-> 123
    //   #53	-> 144
    //   #54	-> 171
    //   #55	-> 231
    //   #53	-> 260
    //   #57	-> 263
    //   #58	-> 270
    //   #59	-> 292
    //   #60	-> 314
    //   #61	-> 336
    //   #62	-> 350
    //   #63	-> 361
    //   #64	-> 373
    //   #65	-> 403
    //   #66	-> 442
    //   #67	-> 472
    //   #68	-> 484
    //   #69	-> 496
    //   #70	-> 508
    //   #71	-> 525
    //   #72	-> 540
    //   #73	-> 553
    //   #74	-> 561
    //   #76	-> 608
    //   #79	-> 649
    //   #80	-> 664
    //   #82	-> 673
    //   #83	-> 699
    //   #84	-> 735
    //   #85	-> 765
    //   #86	-> 776
    //   #87	-> 789
    //   #88	-> 826
    //   #89	-> 863
    //   #90	-> 898
    //   #91	-> 936
    //   #94	-> 947
    //   #95	-> 965
    //   #98	-> 976
    //   #99	-> 989
    //   #100	-> 1015
    //   #101	-> 1033
    //   #102	-> 1059
    //   #104	-> 1067
    //   #105	-> 1096
    //   #111	-> 1117
    //   #112	-> 1135
    //   #113	-> 1149
    //   #114	-> 1170
    //   #118	-> 1187
    //   #119	-> 1222
    //   #120	-> 1242
    //   #121	-> 1248
    //   #122	-> 1260
    //   #123	-> 1275
    //   #124	-> 1290
    //   #125	-> 1305
    //   #126	-> 1366
    //   #125	-> 1393
    //   #122	-> 1396
    //   #128	-> 1402
    //   #129	-> 1412
    //   #130	-> 1425
    //   #133	-> 1461
    //   #134	-> 1478
    //   #135	-> 1528
    //   #136	-> 1541
    //   #137	-> 1549
    //   #139	-> 1597
    //   #142	-> 1639
    //   #143	-> 1652
    //   #144	-> 1660
    //   #146	-> 1710
    //   #149	-> 1754
    //   #150	-> 1767
    //   #151	-> 1775
    //   #153	-> 1825
    //   #156	-> 1869
    //   #157	-> 1882
    //   #158	-> 1914
    //   #159	-> 1919
    //   #160	-> 1939
    //   #162	-> 1946
    //   #163	-> 1950
    //   #164	-> 1969
    //   #165	-> 2020
    //   #164	-> 2049
    //   #169	-> 2053
    //   #170	-> 2057
    //   #171	-> 2067
    //   #172	-> 2077
    //   #173	-> 2087
    //   #174	-> 2097
    //   #175	-> 2107
    //   #176	-> 2117
    //   #177	-> 2132
    //   #178	-> 2142
    //   #181	-> 2152
    //   #182	-> 2181
    //   #183	-> 2194
    //   #184	-> 2209
    //   #185	-> 2217
    //   #189	-> 2225
    //   #190	-> 2242
    //   #192	-> 2253
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   82	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   112	32	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   159	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   186	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   213	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   246	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   553	96	33	_level	Lnet/minecraft/world/level/Level;
    //   664	9	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   688	47	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   750	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   804	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   841	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   878	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   913	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1096	21	33	_setval	D
    //   1162	25	33	_level	Lnet/minecraft/world/level/Level;
    //   1202	40	33	_livingEntity62	Lnet/minecraft/world/entity/LivingEntity;
    //   1263	139	33	index0	I
    //   1425	36	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1495	25	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1541	98	33	_level	Lnet/minecraft/world/level/Level;
    //   1652	102	33	_level	Lnet/minecraft/world/level/Level;
    //   1767	102	33	_level	Lnet/minecraft/world/level/Level;
    //   1950	103	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   2132	20	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2057	95	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   2167	27	35	_livingEntity81	Lnet/minecraft/world/entity/LivingEntity;
    //   2209	8	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1914	311	34	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1882	343	33	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	2254	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2254	1	x	D
    //   0	2254	3	y	D
    //   0	2254	5	z	D
    //   0	2254	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2245	8	rotate	Z
    //   12	2242	9	x_pos	D
    //   15	2239	11	y_pos	D
    //   18	2236	13	z_pos	D
    //   21	2233	15	HP	D
    //   24	2230	17	yaw	D
    //   27	2227	19	pitch	D
    //   30	2224	21	CNT6	D
    //   33	2221	23	distance	D
    //   36	2218	25	range	D
    //   39	2215	27	y_power	D
    //   42	2212	29	z_power	D
    //   45	2209	31	x_power	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueEnergyWave1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */