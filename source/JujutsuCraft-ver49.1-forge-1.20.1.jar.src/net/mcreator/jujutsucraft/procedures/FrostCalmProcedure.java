package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class FrostCalmProcedure {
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
    //   45: aload_1
    //   46: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   49: ldc 'cnt1'
    //   51: aload_1
    //   52: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   55: ldc 'cnt1'
    //   57: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   60: dconst_1
    //   61: dadd
    //   62: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   65: aload_1
    //   66: invokevirtual m_146908_ : ()F
    //   69: ldc 90.0
    //   71: fadd
    //   72: f2d
    //   73: invokestatic toRadians : (D)D
    //   76: dstore #10
    //   78: aload_1
    //   79: invokevirtual m_146909_ : ()F
    //   82: f2d
    //   83: invokestatic toRadians : (D)D
    //   86: dstore #12
    //   88: aload_1
    //   89: invokevirtual m_20185_ : ()D
    //   92: dload #10
    //   94: invokestatic cos : (D)D
    //   97: dload #12
    //   99: invokestatic cos : (D)D
    //   102: dmul
    //   103: ldc2_w 1.5
    //   106: aload_1
    //   107: invokevirtual m_20205_ : ()F
    //   110: f2d
    //   111: dadd
    //   112: dmul
    //   113: dadd
    //   114: dstore #4
    //   116: aload_1
    //   117: invokevirtual m_20186_ : ()D
    //   120: aload_1
    //   121: invokevirtual m_20206_ : ()F
    //   124: f2d
    //   125: ldc2_w 0.6
    //   128: dmul
    //   129: dadd
    //   130: dload #12
    //   132: invokestatic sin : (D)D
    //   135: ldc2_w -1.0
    //   138: dmul
    //   139: ldc2_w 1.5
    //   142: aload_1
    //   143: invokevirtual m_20205_ : ()F
    //   146: f2d
    //   147: dadd
    //   148: dmul
    //   149: dadd
    //   150: dstore #6
    //   152: aload_1
    //   153: invokevirtual m_20189_ : ()D
    //   156: dload #10
    //   158: invokestatic sin : (D)D
    //   161: dload #12
    //   163: invokestatic cos : (D)D
    //   166: dmul
    //   167: ldc2_w 1.5
    //   170: aload_1
    //   171: invokevirtual m_20205_ : ()F
    //   174: f2d
    //   175: dadd
    //   176: dmul
    //   177: dadd
    //   178: dstore #8
    //   180: aload_1
    //   181: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   184: ldc 'cnt1'
    //   186: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   189: ldc2_w 10.0
    //   192: dcmpg
    //   193: ifge -> 909
    //   196: aload_1
    //   197: instanceof net/minecraft/world/entity/LivingEntity
    //   200: ifeq -> 241
    //   203: aload_1
    //   204: checkcast net/minecraft/world/entity/LivingEntity
    //   207: astore #28
    //   209: aload #28
    //   211: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   214: invokevirtual m_5776_ : ()Z
    //   217: ifne -> 241
    //   220: aload #28
    //   222: new net/minecraft/world/effect/MobEffectInstance
    //   225: dup
    //   226: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   229: bipush #10
    //   231: iconst_5
    //   232: iconst_0
    //   233: iconst_0
    //   234: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   237: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   240: pop
    //   241: aload_1
    //   242: instanceof net/minecraft/world/entity/LivingEntity
    //   245: ifeq -> 300
    //   248: aload_1
    //   249: checkcast net/minecraft/world/entity/LivingEntity
    //   252: astore #28
    //   254: aload #28
    //   256: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   259: invokevirtual m_5776_ : ()Z
    //   262: ifne -> 300
    //   265: aload #28
    //   267: new net/minecraft/world/effect/MobEffectInstance
    //   270: dup
    //   271: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   274: invokevirtual get : ()Ljava/lang/Object;
    //   277: checkcast net/minecraft/world/effect/MobEffect
    //   280: aload_1
    //   281: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   284: ldc 'COOLDOWN_TICKS'
    //   286: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   289: d2i
    //   290: iconst_0
    //   291: iconst_0
    //   292: iconst_0
    //   293: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   296: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   299: pop
    //   300: aload_1
    //   301: instanceof net/minecraft/world/entity/Mob
    //   304: ifeq -> 321
    //   307: aload_1
    //   308: checkcast net/minecraft/world/entity/Mob
    //   311: astore #28
    //   313: aload #28
    //   315: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   318: goto -> 322
    //   321: aconst_null
    //   322: instanceof net/minecraft/world/entity/LivingEntity
    //   325: ifeq -> 523
    //   328: aload_1
    //   329: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   332: ldc 'PRESS_Z'
    //   334: iconst_0
    //   335: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   338: aload_1
    //   339: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   342: ldc2_w 8.0
    //   345: dcmpl
    //   346: ifle -> 497
    //   349: aload_1
    //   350: instanceof net/minecraft/world/entity/Mob
    //   353: ifeq -> 370
    //   356: aload_1
    //   357: checkcast net/minecraft/world/entity/Mob
    //   360: astore #29
    //   362: aload #29
    //   364: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   367: goto -> 371
    //   370: aconst_null
    //   371: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   374: ldc 'skill'
    //   376: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   379: dconst_0
    //   380: dcmpl
    //   381: ifeq -> 487
    //   384: aload_1
    //   385: instanceof net/minecraft/world/entity/Mob
    //   388: ifeq -> 405
    //   391: aload_1
    //   392: checkcast net/minecraft/world/entity/Mob
    //   395: astore #30
    //   397: aload #30
    //   399: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   402: goto -> 406
    //   405: aconst_null
    //   406: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   409: ldc 'skill'
    //   411: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   414: dconst_0
    //   415: dcmpl
    //   416: ifeq -> 452
    //   419: aload_1
    //   420: instanceof net/minecraft/world/entity/Mob
    //   423: ifeq -> 440
    //   426: aload_1
    //   427: checkcast net/minecraft/world/entity/Mob
    //   430: astore #31
    //   432: aload #31
    //   434: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   437: goto -> 441
    //   440: aconst_null
    //   441: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   444: ldc 'attack'
    //   446: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   449: ifne -> 487
    //   452: aload_1
    //   453: instanceof net/minecraft/world/entity/Mob
    //   456: ifeq -> 473
    //   459: aload_1
    //   460: checkcast net/minecraft/world/entity/Mob
    //   463: astore #32
    //   465: aload #32
    //   467: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   470: goto -> 474
    //   473: aconst_null
    //   474: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   477: ldc 'Damage'
    //   479: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   482: dconst_0
    //   483: dcmpl
    //   484: ifne -> 497
    //   487: aload_1
    //   488: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   491: ldc 'PRESS_Z'
    //   493: iconst_1
    //   494: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   497: aload_1
    //   498: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   501: ldc 'cnt6'
    //   503: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   506: ldc2_w 5.0
    //   509: dcmpl
    //   510: iflt -> 523
    //   513: aload_1
    //   514: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   517: ldc 'PRESS_Z'
    //   519: iconst_0
    //   520: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   523: aload_1
    //   524: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   527: ldc 'PRESS_Z'
    //   529: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   532: ifeq -> 559
    //   535: aload_1
    //   536: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   539: ldc 'cnt1'
    //   541: aload_1
    //   542: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   545: ldc 'cnt1'
    //   547: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   550: ldc2_w 8.0
    //   553: invokestatic min : (DD)D
    //   556: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   559: aload_1
    //   560: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   563: ldc 'cnt1'
    //   565: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   568: ldc2_w 8.0
    //   571: dcmpl
    //   572: iflt -> 909
    //   575: aload_1
    //   576: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   579: ldc 'cnt6'
    //   581: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   584: ldc2_w 5.0
    //   587: dcmpg
    //   588: ifge -> 705
    //   591: aload_1
    //   592: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   595: ldc 'cnt6'
    //   597: aload_1
    //   598: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   601: ldc 'cnt6'
    //   603: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   606: ldc2_w 0.1
    //   609: dadd
    //   610: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   613: aload_1
    //   614: instanceof net/minecraft/world/entity/player/Player
    //   617: ifeq -> 669
    //   620: aload_1
    //   621: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   624: aconst_null
    //   625: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   628: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   631: dup
    //   632: invokespecial <init> : ()V
    //   635: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   638: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   641: getfield PlayerCursePowerChange : D
    //   644: ldc2_w 2.0
    //   647: dsub
    //   648: dstore #28
    //   650: aload_1
    //   651: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   654: aconst_null
    //   655: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   658: dload #28
    //   660: aload_1
    //   661: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   666: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   669: aload_0
    //   670: instanceof net/minecraft/server/level/ServerLevel
    //   673: ifeq -> 702
    //   676: aload_0
    //   677: checkcast net/minecraft/server/level/ServerLevel
    //   680: astore #28
    //   682: aload #28
    //   684: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   687: dload #4
    //   689: dload #6
    //   691: dload #8
    //   693: iconst_1
    //   694: dconst_0
    //   695: dconst_0
    //   696: dconst_0
    //   697: dconst_0
    //   698: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   701: pop
    //   702: goto -> 854
    //   705: aload_1
    //   706: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   709: ldc 'cnt6'
    //   711: ldc2_w 5.0
    //   714: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   717: aload_1
    //   718: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   721: ldc 'cnt7'
    //   723: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   726: dconst_0
    //   727: dcmpl
    //   728: ifne -> 821
    //   731: aload_1
    //   732: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   735: ldc 'cnt7'
    //   737: dconst_1
    //   738: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   741: aload_0
    //   742: instanceof net/minecraft/world/level/Level
    //   745: ifeq -> 779
    //   748: aload_0
    //   749: checkcast net/minecraft/world/level/Level
    //   752: astore #28
    //   754: aload #28
    //   756: invokevirtual m_5776_ : ()Z
    //   759: ifne -> 779
    //   762: aload #28
    //   764: aconst_null
    //   765: dload #4
    //   767: dload #6
    //   769: dload #8
    //   771: fconst_0
    //   772: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   775: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   778: pop
    //   779: aload_0
    //   780: instanceof net/minecraft/server/level/ServerLevel
    //   783: ifeq -> 821
    //   786: aload_0
    //   787: checkcast net/minecraft/server/level/ServerLevel
    //   790: astore #28
    //   792: aload #28
    //   794: getstatic net/minecraft/core/particles/ParticleTypes.f_123815_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   797: dload #4
    //   799: dload #6
    //   801: dload #8
    //   803: bipush #10
    //   805: ldc2_w 0.1
    //   808: ldc2_w 0.1
    //   811: ldc2_w 0.1
    //   814: ldc2_w 0.5
    //   817: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   820: pop
    //   821: aload_0
    //   822: instanceof net/minecraft/server/level/ServerLevel
    //   825: ifeq -> 854
    //   828: aload_0
    //   829: checkcast net/minecraft/server/level/ServerLevel
    //   832: astore #28
    //   834: aload #28
    //   836: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   839: dload #4
    //   841: dload #6
    //   843: dload #8
    //   845: iconst_1
    //   846: dconst_0
    //   847: dconst_0
    //   848: dconst_0
    //   849: dconst_0
    //   850: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   853: pop
    //   854: aload_1
    //   855: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   858: ldc 'cnt6'
    //   860: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   863: ldc2_w 5.0
    //   866: dcmpl
    //   867: iflt -> 909
    //   870: aload_0
    //   871: instanceof net/minecraft/server/level/ServerLevel
    //   874: ifeq -> 909
    //   877: aload_0
    //   878: checkcast net/minecraft/server/level/ServerLevel
    //   881: astore #28
    //   883: aload #28
    //   885: getstatic net/minecraft/core/particles/ParticleTypes.f_123815_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   888: dload #4
    //   890: dload #6
    //   892: dload #8
    //   894: iconst_1
    //   895: ldc2_w 0.1
    //   898: ldc2_w 0.1
    //   901: ldc2_w 0.1
    //   904: dconst_0
    //   905: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   908: pop
    //   909: aload_1
    //   910: instanceof net/minecraft/world/entity/Mob
    //   913: ifeq -> 930
    //   916: aload_1
    //   917: checkcast net/minecraft/world/entity/Mob
    //   920: astore #28
    //   922: aload #28
    //   924: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   927: goto -> 931
    //   930: aconst_null
    //   931: instanceof net/minecraft/world/entity/LivingEntity
    //   934: ifeq -> 1057
    //   937: aload_1
    //   938: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   941: new net/minecraft/world/phys/Vec3
    //   944: dup
    //   945: aload_1
    //   946: instanceof net/minecraft/world/entity/Mob
    //   949: ifeq -> 966
    //   952: aload_1
    //   953: checkcast net/minecraft/world/entity/Mob
    //   956: astore #29
    //   958: aload #29
    //   960: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   963: goto -> 967
    //   966: aconst_null
    //   967: invokevirtual m_20185_ : ()D
    //   970: aload_1
    //   971: instanceof net/minecraft/world/entity/Mob
    //   974: ifeq -> 991
    //   977: aload_1
    //   978: checkcast net/minecraft/world/entity/Mob
    //   981: astore #30
    //   983: aload #30
    //   985: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   988: goto -> 992
    //   991: aconst_null
    //   992: invokevirtual m_20186_ : ()D
    //   995: aload_1
    //   996: instanceof net/minecraft/world/entity/Mob
    //   999: ifeq -> 1016
    //   1002: aload_1
    //   1003: checkcast net/minecraft/world/entity/Mob
    //   1006: astore #29
    //   1008: aload #29
    //   1010: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1013: goto -> 1017
    //   1016: aconst_null
    //   1017: invokevirtual m_20206_ : ()F
    //   1020: f2d
    //   1021: ldc2_w 0.5
    //   1024: dmul
    //   1025: dadd
    //   1026: aload_1
    //   1027: instanceof net/minecraft/world/entity/Mob
    //   1030: ifeq -> 1047
    //   1033: aload_1
    //   1034: checkcast net/minecraft/world/entity/Mob
    //   1037: astore #29
    //   1039: aload #29
    //   1041: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1044: goto -> 1048
    //   1047: aconst_null
    //   1048: invokevirtual m_20189_ : ()D
    //   1051: invokespecial <init> : (DDD)V
    //   1054: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   1057: dconst_1
    //   1058: aload_1
    //   1059: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1062: ldc 'cnt6'
    //   1064: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1067: ldc2_w 0.1
    //   1070: dmul
    //   1071: dadd
    //   1072: dstore #22
    //   1074: aload_1
    //   1075: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1078: ldc 'cnt1'
    //   1080: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1083: ldc2_w 10.0
    //   1086: dcmpl
    //   1087: iflt -> 3231
    //   1090: aload_1
    //   1091: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1094: ldc_w 'cnt2'
    //   1097: aload_1
    //   1098: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1101: ldc_w 'cnt2'
    //   1104: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1107: dconst_1
    //   1108: dadd
    //   1109: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1112: aload_1
    //   1113: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1116: ldc 'cnt1'
    //   1118: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1121: ldc2_w 10.0
    //   1124: dcmpl
    //   1125: ifne -> 1544
    //   1128: aload_1
    //   1129: instanceof net/minecraft/world/entity/LivingEntity
    //   1132: ifeq -> 1150
    //   1135: aload_1
    //   1136: checkcast net/minecraft/world/entity/LivingEntity
    //   1139: astore #28
    //   1141: aload #28
    //   1143: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1146: iconst_1
    //   1147: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1150: aload_1
    //   1151: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1154: ldc 'cnt7'
    //   1156: aload_1
    //   1157: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1160: getfield f_82479_ : D
    //   1163: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1166: aload_1
    //   1167: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1170: ldc_w 'cnt8'
    //   1173: aload_1
    //   1174: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1177: getfield f_82480_ : D
    //   1180: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1183: aload_1
    //   1184: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1187: ldc_w 'cnt9'
    //   1190: aload_1
    //   1191: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1194: getfield f_82481_ : D
    //   1197: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1200: aload_1
    //   1201: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1204: ldc_w 'x_pos'
    //   1207: dload #4
    //   1209: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1212: aload_1
    //   1213: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1216: ldc_w 'y_pos'
    //   1219: dload #6
    //   1221: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1224: aload_1
    //   1225: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1228: ldc_w 'z_pos'
    //   1231: dload #8
    //   1233: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1236: aload_1
    //   1237: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1240: ldc_w 'cnt10'
    //   1243: dload #4
    //   1245: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1248: aload_1
    //   1249: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1252: ldc_w 'cnt4'
    //   1255: dload #6
    //   1257: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1260: aload_1
    //   1261: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1264: ldc_w 'cnt5'
    //   1267: dload #8
    //   1269: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1272: aload_0
    //   1273: instanceof net/minecraft/world/level/Level
    //   1276: ifeq -> 1379
    //   1279: aload_0
    //   1280: checkcast net/minecraft/world/level/Level
    //   1283: astore #28
    //   1285: aload #28
    //   1287: invokevirtual m_5776_ : ()Z
    //   1290: ifne -> 1339
    //   1293: aload #28
    //   1295: aconst_null
    //   1296: dload #4
    //   1298: dload #6
    //   1300: dload #8
    //   1302: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1305: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1308: new net/minecraft/resources/ResourceLocation
    //   1311: dup
    //   1312: ldc_w 'entity.player.attack.sweep'
    //   1315: invokespecial <init> : (Ljava/lang/String;)V
    //   1318: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1323: checkcast net/minecraft/sounds/SoundEvent
    //   1326: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1329: dload #22
    //   1331: d2f
    //   1332: fconst_1
    //   1333: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1336: goto -> 1379
    //   1339: aload #28
    //   1341: dload #4
    //   1343: dload #6
    //   1345: dload #8
    //   1347: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1350: new net/minecraft/resources/ResourceLocation
    //   1353: dup
    //   1354: ldc_w 'entity.player.attack.sweep'
    //   1357: invokespecial <init> : (Ljava/lang/String;)V
    //   1360: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1365: checkcast net/minecraft/sounds/SoundEvent
    //   1368: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1371: dload #22
    //   1373: d2f
    //   1374: fconst_1
    //   1375: iconst_0
    //   1376: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1379: aload_0
    //   1380: instanceof net/minecraft/world/level/Level
    //   1383: ifeq -> 1486
    //   1386: aload_0
    //   1387: checkcast net/minecraft/world/level/Level
    //   1390: astore #28
    //   1392: aload #28
    //   1394: invokevirtual m_5776_ : ()Z
    //   1397: ifne -> 1446
    //   1400: aload #28
    //   1402: aconst_null
    //   1403: dload #4
    //   1405: dload #6
    //   1407: dload #8
    //   1409: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1412: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1415: new net/minecraft/resources/ResourceLocation
    //   1418: dup
    //   1419: ldc_w 'entity.wither.shoot'
    //   1422: invokespecial <init> : (Ljava/lang/String;)V
    //   1425: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1430: checkcast net/minecraft/sounds/SoundEvent
    //   1433: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1436: dload #22
    //   1438: d2f
    //   1439: fconst_1
    //   1440: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1443: goto -> 1486
    //   1446: aload #28
    //   1448: dload #4
    //   1450: dload #6
    //   1452: dload #8
    //   1454: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1457: new net/minecraft/resources/ResourceLocation
    //   1460: dup
    //   1461: ldc_w 'entity.wither.shoot'
    //   1464: invokespecial <init> : (Ljava/lang/String;)V
    //   1467: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1472: checkcast net/minecraft/sounds/SoundEvent
    //   1475: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1478: dload #22
    //   1480: d2f
    //   1481: fconst_1
    //   1482: iconst_0
    //   1483: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1486: aload_1
    //   1487: instanceof net/minecraft/world/entity/LivingEntity
    //   1490: ifeq -> 1539
    //   1493: aload_1
    //   1494: checkcast net/minecraft/world/entity/LivingEntity
    //   1497: astore #28
    //   1499: aload #28
    //   1501: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1504: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1507: invokevirtual get : ()Ljava/lang/Object;
    //   1510: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1513: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1516: ifeq -> 1539
    //   1519: aload #28
    //   1521: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1524: invokevirtual get : ()Ljava/lang/Object;
    //   1527: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1530: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1533: ldc2_w 207.0
    //   1536: invokevirtual m_22100_ : (D)V
    //   1539: aload_0
    //   1540: aload_1
    //   1541: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1544: aload_0
    //   1545: aload_1
    //   1546: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1549: ldc2_w 0.1
    //   1552: dmul
    //   1553: ldc2_w 10.0
    //   1556: aload_1
    //   1557: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1560: dmul
    //   1561: ldc2_w 15.0
    //   1564: ldc2_w 4.0
    //   1567: aload_1
    //   1568: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1571: ldc_w 'cnt10'
    //   1574: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1577: aload_1
    //   1578: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1581: ldc_w 'cnt10'
    //   1584: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1587: aload_1
    //   1588: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1591: ldc 'cnt7'
    //   1593: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1596: dadd
    //   1597: aload_1
    //   1598: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1601: ldc_w 'cnt4'
    //   1604: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1607: aload_1
    //   1608: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1611: ldc_w 'cnt4'
    //   1614: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1617: aload_1
    //   1618: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1621: ldc_w 'cnt8'
    //   1624: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1627: dadd
    //   1628: aload_1
    //   1629: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1632: ldc_w 'cnt5'
    //   1635: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1638: aload_1
    //   1639: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1642: ldc_w 'cnt5'
    //   1645: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1648: aload_1
    //   1649: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1652: ldc_w 'cnt9'
    //   1655: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1658: dadd
    //   1659: ldc_w 'jujutsucraft:particle_ice'
    //   1662: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1665: dconst_1
    //   1666: aload_1
    //   1667: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1670: ldc_w 'cnt2'
    //   1673: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1676: ldc2_w 0.075
    //   1679: dmul
    //   1680: invokestatic min : (DD)D
    //   1683: dstore #16
    //   1685: iconst_0
    //   1686: istore #28
    //   1688: iload #28
    //   1690: iconst_2
    //   1691: if_icmpge -> 3172
    //   1694: aload_1
    //   1695: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1698: ldc_w 'x_pos'
    //   1701: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1704: dstore #4
    //   1706: aload_1
    //   1707: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1710: ldc_w 'y_pos'
    //   1713: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1716: dstore #6
    //   1718: aload_1
    //   1719: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1722: ldc_w 'z_pos'
    //   1725: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1728: dstore #8
    //   1730: aload_0
    //   1731: instanceof net/minecraft/world/level/Level
    //   1734: ifeq -> 1837
    //   1737: aload_0
    //   1738: checkcast net/minecraft/world/level/Level
    //   1741: astore #29
    //   1743: aload #29
    //   1745: invokevirtual m_5776_ : ()Z
    //   1748: ifne -> 1797
    //   1751: aload #29
    //   1753: aconst_null
    //   1754: dload #4
    //   1756: dload #6
    //   1758: dload #8
    //   1760: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1763: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1766: new net/minecraft/resources/ResourceLocation
    //   1769: dup
    //   1770: ldc_w 'block.glass.break'
    //   1773: invokespecial <init> : (Ljava/lang/String;)V
    //   1776: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1781: checkcast net/minecraft/sounds/SoundEvent
    //   1784: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1787: ldc_w 0.2
    //   1790: fconst_1
    //   1791: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1794: goto -> 1837
    //   1797: aload #29
    //   1799: dload #4
    //   1801: dload #6
    //   1803: dload #8
    //   1805: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1808: new net/minecraft/resources/ResourceLocation
    //   1811: dup
    //   1812: ldc_w 'block.glass.break'
    //   1815: invokespecial <init> : (Ljava/lang/String;)V
    //   1818: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1823: checkcast net/minecraft/sounds/SoundEvent
    //   1826: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1829: ldc_w 0.2
    //   1832: fconst_1
    //   1833: iconst_0
    //   1834: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1837: aload_1
    //   1838: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1841: ldc_w 'BlockRange'
    //   1844: ldc2_w 8.0
    //   1847: dload #16
    //   1849: dmul
    //   1850: ldc2_w 3.0
    //   1853: invokestatic max : (DD)D
    //   1856: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1859: aload_0
    //   1860: dload #4
    //   1862: dload #6
    //   1864: dload #8
    //   1866: aload_1
    //   1867: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1870: aload_1
    //   1871: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1874: ldc 'Damage'
    //   1876: ldc2_w 18.0
    //   1879: dload #22
    //   1881: dmul
    //   1882: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1885: aload_1
    //   1886: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1889: ldc_w 'Range'
    //   1892: ldc2_w 16.0
    //   1895: dload #16
    //   1897: dmul
    //   1898: ldc2_w 3.0
    //   1901: invokestatic max : (DD)D
    //   1904: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1907: aload_1
    //   1908: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1911: ldc_w 'knockback'
    //   1914: ldc2_w 0.01
    //   1917: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1920: aload_1
    //   1921: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1924: ldc_w 'effect'
    //   1927: ldc2_w 14.0
    //   1930: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1933: aload_0
    //   1934: dload #4
    //   1936: dload #6
    //   1938: dload #8
    //   1940: aload_1
    //   1941: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1944: iconst_0
    //   1945: istore_2
    //   1946: new net/minecraft/world/phys/Vec3
    //   1949: dup
    //   1950: dload #4
    //   1952: dload #6
    //   1954: dload #8
    //   1956: invokespecial <init> : (DDD)V
    //   1959: astore #29
    //   1961: aload_0
    //   1962: ldc net/minecraft/world/entity/Entity
    //   1964: new net/minecraft/world/phys/AABB
    //   1967: dup
    //   1968: aload #29
    //   1970: aload #29
    //   1972: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1975: ldc2_w 16.0
    //   1978: dload #16
    //   1980: dmul
    //   1981: ldc2_w 3.0
    //   1984: invokestatic max : (DD)D
    //   1987: ldc2_w 2.0
    //   1990: ddiv
    //   1991: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1994: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1999: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   2004: astore #30
    //   2006: aload #30
    //   2008: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2013: astore #31
    //   2015: aload #31
    //   2017: invokeinterface hasNext : ()Z
    //   2022: ifeq -> 2114
    //   2025: aload #31
    //   2027: invokeinterface next : ()Ljava/lang/Object;
    //   2032: checkcast net/minecraft/world/entity/Entity
    //   2035: astore #32
    //   2037: aload #32
    //   2039: invokevirtual m_6084_ : ()Z
    //   2042: ifeq -> 2111
    //   2045: aload_1
    //   2046: aload #32
    //   2048: if_acmpeq -> 2111
    //   2051: aload_0
    //   2052: aload_1
    //   2053: aload #32
    //   2055: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   2058: ifeq -> 2111
    //   2061: iconst_1
    //   2062: istore_2
    //   2063: aload_1
    //   2064: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2067: ldc_w 'x_pos'
    //   2070: aload #32
    //   2072: invokevirtual m_20185_ : ()D
    //   2075: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2078: aload_1
    //   2079: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2082: ldc_w 'y_pos'
    //   2085: aload #32
    //   2087: invokevirtual m_20186_ : ()D
    //   2090: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2093: aload_1
    //   2094: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2097: ldc_w 'z_pos'
    //   2100: aload #32
    //   2102: invokevirtual m_20189_ : ()D
    //   2105: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2108: goto -> 2114
    //   2111: goto -> 2015
    //   2114: aload_0
    //   2115: dload #4
    //   2117: dload #6
    //   2119: dload #8
    //   2121: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2124: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   2129: invokevirtual m_60815_ : ()Z
    //   2132: ifne -> 2139
    //   2135: iload_2
    //   2136: ifeq -> 3074
    //   2139: aload_1
    //   2140: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2143: ldc_w 'cnt3'
    //   2146: aload_1
    //   2147: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2150: ldc_w 'cnt3'
    //   2153: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2156: ldc2_w 12.0
    //   2159: dadd
    //   2160: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2163: aload_1
    //   2164: invokevirtual m_146908_ : ()F
    //   2167: f2d
    //   2168: dstore #10
    //   2170: aload_1
    //   2171: invokevirtual m_146909_ : ()F
    //   2174: f2d
    //   2175: dstore #12
    //   2177: iconst_0
    //   2178: istore #29
    //   2180: iload #29
    //   2182: ldc2_w 12.0
    //   2185: dload #22
    //   2187: dmul
    //   2188: d2i
    //   2189: if_icmpge -> 2977
    //   2192: ldc2_w 6.0
    //   2195: dload #22
    //   2197: dmul
    //   2198: invokestatic random : ()D
    //   2201: dmul
    //   2202: dstore #16
    //   2204: invokestatic random : ()D
    //   2207: ldc2_w 720.0
    //   2210: dmul
    //   2211: invokestatic toRadians : (D)D
    //   2214: dstore #14
    //   2216: aload_1
    //   2217: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2220: ldc_w 'x_pos'
    //   2223: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2226: dload #14
    //   2228: invokestatic cos : (D)D
    //   2231: dload #16
    //   2233: dmul
    //   2234: dadd
    //   2235: dstore #4
    //   2237: aload_1
    //   2238: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2241: ldc_w 'y_pos'
    //   2244: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2247: dstore #6
    //   2249: aload_1
    //   2250: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2253: ldc_w 'z_pos'
    //   2256: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2259: dload #14
    //   2261: invokestatic sin : (D)D
    //   2264: dload #16
    //   2266: dmul
    //   2267: dadd
    //   2268: dstore #8
    //   2270: iconst_0
    //   2271: istore_2
    //   2272: aload_1
    //   2273: astore #30
    //   2275: aload #30
    //   2277: dload #14
    //   2279: invokestatic toDegrees : (D)D
    //   2282: ldc2_w 90.0
    //   2285: dsub
    //   2286: d2f
    //   2287: invokevirtual m_146922_ : (F)V
    //   2290: aload #30
    //   2292: ldc2_w 30.0
    //   2295: dload #16
    //   2297: ldc2_w -8.0
    //   2300: ddiv
    //   2301: dmul
    //   2302: ldc2_w -90.0
    //   2305: dadd
    //   2306: d2f
    //   2307: invokevirtual m_146926_ : (F)V
    //   2310: aload #30
    //   2312: aload #30
    //   2314: invokevirtual m_146908_ : ()F
    //   2317: invokevirtual m_5618_ : (F)V
    //   2320: aload #30
    //   2322: aload #30
    //   2324: invokevirtual m_146908_ : ()F
    //   2327: invokevirtual m_5616_ : (F)V
    //   2330: aload #30
    //   2332: aload #30
    //   2334: invokevirtual m_146908_ : ()F
    //   2337: putfield f_19859_ : F
    //   2340: aload #30
    //   2342: aload #30
    //   2344: invokevirtual m_146909_ : ()F
    //   2347: putfield f_19860_ : F
    //   2350: aload #30
    //   2352: instanceof net/minecraft/world/entity/LivingEntity
    //   2355: ifeq -> 2385
    //   2358: aload #30
    //   2360: checkcast net/minecraft/world/entity/LivingEntity
    //   2363: astore #31
    //   2365: aload #31
    //   2367: aload #31
    //   2369: invokevirtual m_146908_ : ()F
    //   2372: putfield f_20884_ : F
    //   2375: aload #31
    //   2377: aload #31
    //   2379: invokevirtual m_146908_ : ()F
    //   2382: putfield f_20886_ : F
    //   2385: aload_1
    //   2386: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2389: ldc_w 'x_power'
    //   2392: aload_1
    //   2393: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2396: getfield f_82479_ : D
    //   2399: dconst_1
    //   2400: dmul
    //   2401: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2404: aload_1
    //   2405: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2408: ldc_w 'y_power'
    //   2411: aload_1
    //   2412: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2415: getfield f_82480_ : D
    //   2418: dconst_1
    //   2419: dmul
    //   2420: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2423: aload_1
    //   2424: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2427: ldc_w 'z_power'
    //   2430: aload_1
    //   2431: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2434: getfield f_82481_ : D
    //   2437: dconst_1
    //   2438: dmul
    //   2439: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2442: bipush #40
    //   2444: aload_1
    //   2445: instanceof net/minecraft/world/entity/LivingEntity
    //   2448: ifeq -> 2482
    //   2451: aload_1
    //   2452: checkcast net/minecraft/world/entity/LivingEntity
    //   2455: astore #30
    //   2457: aload #30
    //   2459: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2462: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2465: ifeq -> 2482
    //   2468: aload #30
    //   2470: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2473: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2476: invokevirtual m_19564_ : ()I
    //   2479: goto -> 2483
    //   2482: iconst_0
    //   2483: bipush #8
    //   2485: imul
    //   2486: iadd
    //   2487: i2d
    //   2488: dstore #26
    //   2490: aload_0
    //   2491: instanceof net/minecraft/server/level/ServerLevel
    //   2494: ifeq -> 2971
    //   2497: aload_0
    //   2498: checkcast net/minecraft/server/level/ServerLevel
    //   2501: astore #30
    //   2503: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ICE_SPEAR_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2506: invokevirtual get : ()Ljava/lang/Object;
    //   2509: checkcast net/minecraft/world/entity/EntityType
    //   2512: aload #30
    //   2514: aconst_null
    //   2515: aconst_null
    //   2516: dload #4
    //   2518: dload #6
    //   2520: dload #8
    //   2522: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2525: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   2528: iconst_0
    //   2529: iconst_0
    //   2530: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   2533: astore #31
    //   2535: aload #31
    //   2537: ifnull -> 2971
    //   2540: aload #31
    //   2542: aload_0
    //   2543: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   2548: invokeinterface m_188501_ : ()F
    //   2553: ldc_w 360.0
    //   2556: fmul
    //   2557: invokevirtual m_146922_ : (F)V
    //   2560: aload_1
    //   2561: aload #31
    //   2563: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   2566: aload #31
    //   2568: astore #32
    //   2570: aload #32
    //   2572: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2575: invokevirtual m_5776_ : ()Z
    //   2578: ifne -> 2673
    //   2581: aload #32
    //   2583: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2586: ifnull -> 2673
    //   2589: aload #32
    //   2591: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2594: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2597: new net/minecraft/commands/CommandSourceStack
    //   2600: dup
    //   2601: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2604: aload #32
    //   2606: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2609: aload #32
    //   2611: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2614: aload #32
    //   2616: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2619: instanceof net/minecraft/server/level/ServerLevel
    //   2622: ifeq -> 2636
    //   2625: aload #32
    //   2627: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2630: checkcast net/minecraft/server/level/ServerLevel
    //   2633: goto -> 2637
    //   2636: aconst_null
    //   2637: iconst_4
    //   2638: aload #32
    //   2640: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2643: invokeinterface getString : ()Ljava/lang/String;
    //   2648: aload #32
    //   2650: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2653: aload #32
    //   2655: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2658: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2661: aload #32
    //   2663: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2666: ldc_w 'data merge entity @s {NoAI:1b}'
    //   2669: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2672: pop
    //   2673: aload #31
    //   2675: astore #32
    //   2677: aload #32
    //   2679: aload_1
    //   2680: invokevirtual m_146908_ : ()F
    //   2683: invokevirtual m_146922_ : (F)V
    //   2686: aload #32
    //   2688: aload_1
    //   2689: invokevirtual m_146909_ : ()F
    //   2692: invokevirtual m_146926_ : (F)V
    //   2695: aload #32
    //   2697: aload #32
    //   2699: invokevirtual m_146908_ : ()F
    //   2702: invokevirtual m_5618_ : (F)V
    //   2705: aload #32
    //   2707: aload #32
    //   2709: invokevirtual m_146908_ : ()F
    //   2712: invokevirtual m_5616_ : (F)V
    //   2715: aload #32
    //   2717: aload #32
    //   2719: invokevirtual m_146908_ : ()F
    //   2722: putfield f_19859_ : F
    //   2725: aload #32
    //   2727: aload #32
    //   2729: invokevirtual m_146909_ : ()F
    //   2732: putfield f_19860_ : F
    //   2735: aload #32
    //   2737: instanceof net/minecraft/world/entity/LivingEntity
    //   2740: ifeq -> 2770
    //   2743: aload #32
    //   2745: checkcast net/minecraft/world/entity/LivingEntity
    //   2748: astore #33
    //   2750: aload #33
    //   2752: aload #33
    //   2754: invokevirtual m_146908_ : ()F
    //   2757: putfield f_20884_ : F
    //   2760: aload #33
    //   2762: aload #33
    //   2764: invokevirtual m_146908_ : ()F
    //   2767: putfield f_20886_ : F
    //   2770: aload #31
    //   2772: instanceof net/minecraft/world/entity/LivingEntity
    //   2775: ifeq -> 2812
    //   2778: aload #31
    //   2780: checkcast net/minecraft/world/entity/LivingEntity
    //   2783: astore #32
    //   2785: aload #32
    //   2787: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2790: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2793: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2796: ifeq -> 2812
    //   2799: aload #32
    //   2801: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2804: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2807: dload #26
    //   2809: invokevirtual m_22100_ : (D)V
    //   2812: aload #31
    //   2814: instanceof net/minecraft/world/entity/LivingEntity
    //   2817: ifeq -> 2835
    //   2820: aload #31
    //   2822: checkcast net/minecraft/world/entity/LivingEntity
    //   2825: astore #32
    //   2827: aload #32
    //   2829: dload #26
    //   2831: d2f
    //   2832: invokevirtual m_21153_ : (F)V
    //   2835: aload #31
    //   2837: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2840: ldc_w 'x_power'
    //   2843: aload_1
    //   2844: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2847: ldc_w 'x_power'
    //   2850: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2853: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2856: aload #31
    //   2858: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2861: ldc_w 'z_power'
    //   2864: aload_1
    //   2865: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2868: ldc_w 'z_power'
    //   2871: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2874: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2877: aload #31
    //   2879: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2882: ldc_w 'move'
    //   2885: dconst_0
    //   2886: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2889: aload #31
    //   2891: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2894: ldc 'cnt6'
    //   2896: aload_1
    //   2897: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2900: ldc 'cnt6'
    //   2902: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2905: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2908: aload #31
    //   2910: instanceof net/minecraft/world/entity/LivingEntity
    //   2913: ifeq -> 2963
    //   2916: aload #31
    //   2918: checkcast net/minecraft/world/entity/LivingEntity
    //   2921: astore #32
    //   2923: aload #32
    //   2925: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2928: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2931: invokevirtual get : ()Ljava/lang/Object;
    //   2934: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2937: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2940: ifeq -> 2963
    //   2943: aload #32
    //   2945: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2948: invokevirtual get : ()Ljava/lang/Object;
    //   2951: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2954: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2957: ldc2_w 0.1
    //   2960: invokevirtual m_22100_ : (D)V
    //   2963: aload #30
    //   2965: aload #31
    //   2967: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2970: pop
    //   2971: iinc #29, 1
    //   2974: goto -> 2180
    //   2977: aload_1
    //   2978: astore #29
    //   2980: aload #29
    //   2982: dload #10
    //   2984: d2f
    //   2985: invokevirtual m_146922_ : (F)V
    //   2988: aload #29
    //   2990: dload #12
    //   2992: d2f
    //   2993: invokevirtual m_146926_ : (F)V
    //   2996: aload #29
    //   2998: aload #29
    //   3000: invokevirtual m_146908_ : ()F
    //   3003: invokevirtual m_5618_ : (F)V
    //   3006: aload #29
    //   3008: aload #29
    //   3010: invokevirtual m_146908_ : ()F
    //   3013: invokevirtual m_5616_ : (F)V
    //   3016: aload #29
    //   3018: aload #29
    //   3020: invokevirtual m_146908_ : ()F
    //   3023: putfield f_19859_ : F
    //   3026: aload #29
    //   3028: aload #29
    //   3030: invokevirtual m_146909_ : ()F
    //   3033: putfield f_19860_ : F
    //   3036: aload #29
    //   3038: instanceof net/minecraft/world/entity/LivingEntity
    //   3041: ifeq -> 3071
    //   3044: aload #29
    //   3046: checkcast net/minecraft/world/entity/LivingEntity
    //   3049: astore #30
    //   3051: aload #30
    //   3053: aload #30
    //   3055: invokevirtual m_146908_ : ()F
    //   3058: putfield f_20884_ : F
    //   3061: aload #30
    //   3063: aload #30
    //   3065: invokevirtual m_146908_ : ()F
    //   3068: putfield f_20886_ : F
    //   3071: goto -> 3172
    //   3074: aload_1
    //   3075: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3078: ldc_w 'x_pos'
    //   3081: aload_1
    //   3082: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3085: ldc_w 'x_pos'
    //   3088: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3091: aload_1
    //   3092: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3095: ldc 'cnt7'
    //   3097: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3100: dadd
    //   3101: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3104: aload_1
    //   3105: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3108: ldc_w 'y_pos'
    //   3111: aload_1
    //   3112: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3115: ldc_w 'y_pos'
    //   3118: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3121: aload_1
    //   3122: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3125: ldc_w 'cnt8'
    //   3128: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3131: dadd
    //   3132: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3135: aload_1
    //   3136: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3139: ldc_w 'z_pos'
    //   3142: aload_1
    //   3143: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3146: ldc_w 'z_pos'
    //   3149: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3152: aload_1
    //   3153: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3156: ldc_w 'cnt9'
    //   3159: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3162: dadd
    //   3163: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3166: iinc #28, 1
    //   3169: goto -> 1688
    //   3172: aload_1
    //   3173: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3176: ldc_w 'cnt3'
    //   3179: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3182: dconst_0
    //   3183: dcmpl
    //   3184: ifne -> 3204
    //   3187: aload_1
    //   3188: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3191: ldc_w 'cnt2'
    //   3194: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3197: ldc2_w 40.0
    //   3200: dcmpl
    //   3201: ifge -> 3221
    //   3204: aload_1
    //   3205: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3208: ldc_w 'cnt3'
    //   3211: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3214: ldc2_w 12.0
    //   3217: dcmpl
    //   3218: iflt -> 3231
    //   3221: aload_1
    //   3222: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3225: ldc 'skill'
    //   3227: dconst_0
    //   3228: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3231: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #36	-> 0
    //   #37	-> 4
    //   #38	-> 5
    //   #39	-> 7
    //   #40	-> 9
    //   #41	-> 12
    //   #42	-> 15
    //   #43	-> 18
    //   #44	-> 21
    //   #45	-> 24
    //   #46	-> 27
    //   #47	-> 30
    //   #48	-> 33
    //   #49	-> 36
    //   #50	-> 39
    //   #51	-> 42
    //   #52	-> 45
    //   #53	-> 65
    //   #54	-> 78
    //   #55	-> 88
    //   #56	-> 116
    //   #57	-> 152
    //   #58	-> 180
    //   #59	-> 196
    //   #60	-> 220
    //   #61	-> 241
    //   #62	-> 265
    //   #63	-> 300
    //   #64	-> 328
    //   #65	-> 338
    //   #66	-> 349
    //   #67	-> 384
    //   #68	-> 419
    //   #69	-> 452
    //   #70	-> 487
    //   #73	-> 497
    //   #74	-> 513
    //   #77	-> 523
    //   #78	-> 535
    //   #80	-> 559
    //   #81	-> 575
    //   #82	-> 591
    //   #83	-> 613
    //   #85	-> 620
    //   #86	-> 650
    //   #92	-> 669
    //   #93	-> 682
    //   #95	-> 705
    //   #96	-> 717
    //   #97	-> 731
    //   #98	-> 741
    //   #99	-> 762
    //   #100	-> 779
    //   #101	-> 792
    //   #103	-> 821
    //   #104	-> 834
    //   #106	-> 854
    //   #107	-> 870
    //   #108	-> 883
    //   #112	-> 909
    //   #113	-> 937
    //   #114	-> 945
    //   #115	-> 970
    //   #116	-> 1026
    //   #113	-> 1054
    //   #118	-> 1057
    //   #119	-> 1074
    //   #120	-> 1090
    //   #121	-> 1112
    //   #122	-> 1128
    //   #123	-> 1141
    //   #124	-> 1150
    //   #125	-> 1166
    //   #126	-> 1183
    //   #127	-> 1200
    //   #128	-> 1212
    //   #129	-> 1224
    //   #130	-> 1236
    //   #131	-> 1248
    //   #132	-> 1260
    //   #133	-> 1272
    //   #134	-> 1285
    //   #135	-> 1293
    //   #137	-> 1339
    //   #140	-> 1379
    //   #141	-> 1392
    //   #142	-> 1400
    //   #144	-> 1446
    //   #147	-> 1486
    //   #148	-> 1519
    //   #149	-> 1539
    //   #151	-> 1544
    //   #152	-> 1578
    //   #153	-> 1608
    //   #154	-> 1639
    //   #151	-> 1662
    //   #155	-> 1665
    //   #156	-> 1685
    //   #157	-> 1694
    //   #158	-> 1706
    //   #159	-> 1718
    //   #160	-> 1730
    //   #161	-> 1743
    //   #162	-> 1751
    //   #164	-> 1797
    //   #167	-> 1837
    //   #168	-> 1859
    //   #169	-> 1870
    //   #170	-> 1885
    //   #171	-> 1907
    //   #172	-> 1920
    //   #173	-> 1933
    //   #174	-> 1944
    //   #176	-> 1946
    //   #177	-> 1961
    //   #178	-> 2006
    //   #179	-> 2037
    //   #180	-> 2045
    //   #181	-> 2051
    //   #182	-> 2061
    //   #183	-> 2063
    //   #184	-> 2078
    //   #185	-> 2093
    //   #186	-> 2108
    //   #190	-> 2111
    //   #192	-> 2114
    //   #193	-> 2139
    //   #194	-> 2163
    //   #195	-> 2170
    //   #196	-> 2177
    //   #197	-> 2192
    //   #198	-> 2204
    //   #199	-> 2216
    //   #200	-> 2237
    //   #201	-> 2249
    //   #202	-> 2270
    //   #204	-> 2272
    //   #205	-> 2275
    //   #206	-> 2290
    //   #207	-> 2310
    //   #208	-> 2320
    //   #209	-> 2330
    //   #210	-> 2340
    //   #211	-> 2350
    //   #212	-> 2365
    //   #213	-> 2375
    //   #216	-> 2385
    //   #217	-> 2404
    //   #218	-> 2423
    //   #219	-> 2442
    //   #220	-> 2490
    //   #221	-> 2503
    //   #222	-> 2535
    //   #223	-> 2540
    //   #224	-> 2560
    //   #226	-> 2566
    //   #227	-> 2570
    //   #228	-> 2589
    //   #229	-> 2614
    //   #228	-> 2669
    //   #233	-> 2673
    //   #234	-> 2677
    //   #235	-> 2686
    //   #236	-> 2695
    //   #237	-> 2705
    //   #238	-> 2715
    //   #239	-> 2725
    //   #240	-> 2735
    //   #241	-> 2750
    //   #242	-> 2760
    //   #245	-> 2770
    //   #246	-> 2799
    //   #247	-> 2812
    //   #248	-> 2827
    //   #249	-> 2835
    //   #250	-> 2856
    //   #251	-> 2877
    //   #252	-> 2889
    //   #253	-> 2908
    //   #254	-> 2943
    //   #255	-> 2963
    //   #196	-> 2971
    //   #260	-> 2977
    //   #261	-> 2980
    //   #262	-> 2988
    //   #263	-> 2996
    //   #264	-> 3006
    //   #265	-> 3016
    //   #266	-> 3026
    //   #267	-> 3036
    //   #268	-> 3051
    //   #269	-> 3061
    //   #272	-> 3071
    //   #274	-> 3074
    //   #275	-> 3104
    //   #276	-> 3135
    //   #156	-> 3166
    //   #279	-> 3172
    //   #280	-> 3221
    //   #283	-> 3231
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   209	32	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   254	46	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   313	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   362	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   397	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   432	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   465	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   650	19	28	_setval	D
    //   682	20	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   754	25	28	_level	Lnet/minecraft/world/level/Level;
    //   792	29	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   834	20	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   883	26	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   922	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   958	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   983	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1008	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1039	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1141	9	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1285	94	28	_level	Lnet/minecraft/world/level/Level;
    //   1392	94	28	_level	Lnet/minecraft/world/level/Level;
    //   1499	40	28	_livingEntity77	Lnet/minecraft/world/entity/LivingEntity;
    //   1743	94	29	_level	Lnet/minecraft/world/level/Level;
    //   2037	74	32	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1961	153	29	_center	Lnet/minecraft/world/phys/Vec3;
    //   2006	108	30	_entfound	Ljava/util/List;
    //   2365	20	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2275	110	30	_ent	Lnet/minecraft/world/entity/Entity;
    //   2457	25	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2570	103	32	_ent	Lnet/minecraft/world/entity/Entity;
    //   2750	20	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2677	93	32	_ent	Lnet/minecraft/world/entity/Entity;
    //   2785	27	32	_livingEntity130	Lnet/minecraft/world/entity/LivingEntity;
    //   2827	8	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2923	40	32	_livingEntity145	Lnet/minecraft/world/entity/LivingEntity;
    //   2535	436	31	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   2503	468	30	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2180	797	29	index1	I
    //   3051	20	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2980	91	29	_ent	Lnet/minecraft/world/entity/Entity;
    //   1688	1484	28	index0	I
    //   0	3232	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3232	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	3225	2	logic_a	Z
    //   9	3223	3	logic_b	Z
    //   12	3220	4	x_pos	D
    //   15	3217	6	y_pos	D
    //   18	3214	8	z_pos	D
    //   21	3211	10	yaw	D
    //   24	3208	12	picth	D
    //   27	3205	14	num1	D
    //   30	3202	16	range	D
    //   33	3199	18	num2	D
    //   36	3196	20	num3	D
    //   39	3193	22	CNT6	D
    //   42	3190	24	range_2	D
    //   45	3187	26	HP	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   2006	108	30	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\FrostCalmProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */