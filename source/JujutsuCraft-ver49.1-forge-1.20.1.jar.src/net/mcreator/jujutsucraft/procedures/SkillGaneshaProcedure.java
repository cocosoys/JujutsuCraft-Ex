package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillGaneshaProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_2
    //   7: dconst_0
    //   8: dstore #4
    //   10: dconst_0
    //   11: dstore #6
    //   13: dconst_0
    //   14: dstore #8
    //   16: dconst_0
    //   17: dstore #10
    //   19: aload_1
    //   20: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   23: ldc 'cnt1'
    //   25: aload_1
    //   26: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   29: ldc 'cnt1'
    //   31: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   34: dconst_1
    //   35: dadd
    //   36: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   39: aload_1
    //   40: instanceof net/minecraft/world/entity/LivingEntity
    //   43: ifeq -> 84
    //   46: aload_1
    //   47: checkcast net/minecraft/world/entity/LivingEntity
    //   50: astore #12
    //   52: aload #12
    //   54: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   57: invokevirtual m_5776_ : ()Z
    //   60: ifne -> 84
    //   63: aload #12
    //   65: new net/minecraft/world/effect/MobEffectInstance
    //   68: dup
    //   69: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   72: bipush #10
    //   74: iconst_5
    //   75: iconst_0
    //   76: iconst_0
    //   77: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   80: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   83: pop
    //   84: aload_1
    //   85: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   88: new net/minecraft/world/level/ClipContext
    //   91: dup
    //   92: aload_1
    //   93: fconst_1
    //   94: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   97: aload_1
    //   98: fconst_1
    //   99: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   102: aload_1
    //   103: fconst_1
    //   104: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   107: ldc2_w 8.0
    //   110: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   113: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   116: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   119: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   122: aload_1
    //   123: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   126: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   129: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   132: invokevirtual m_123341_ : ()I
    //   135: i2d
    //   136: dstore #4
    //   138: aload_1
    //   139: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   142: new net/minecraft/world/level/ClipContext
    //   145: dup
    //   146: aload_1
    //   147: fconst_1
    //   148: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   151: aload_1
    //   152: fconst_1
    //   153: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   156: aload_1
    //   157: fconst_1
    //   158: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   161: ldc2_w 8.0
    //   164: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   167: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   170: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   173: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   176: aload_1
    //   177: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   180: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   183: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   186: invokevirtual m_123342_ : ()I
    //   189: i2d
    //   190: dstore #6
    //   192: aload_1
    //   193: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   196: new net/minecraft/world/level/ClipContext
    //   199: dup
    //   200: aload_1
    //   201: fconst_1
    //   202: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   205: aload_1
    //   206: fconst_1
    //   207: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   210: aload_1
    //   211: fconst_1
    //   212: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   215: ldc2_w 8.0
    //   218: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   221: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   224: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   227: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   230: aload_1
    //   231: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   234: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   237: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   240: invokevirtual m_123343_ : ()I
    //   243: i2d
    //   244: dstore #8
    //   246: aload_1
    //   247: invokevirtual m_20206_ : ()F
    //   250: f2d
    //   251: ldc2_w 0.4
    //   254: dmul
    //   255: dstore #10
    //   257: aload_1
    //   258: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   261: ldc 'cnt1'
    //   263: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   266: ldc2_w 5.0
    //   269: dcmpg
    //   270: ifgt -> 953
    //   273: aload_1
    //   274: instanceof net/minecraft/world/entity/LivingEntity
    //   277: ifeq -> 332
    //   280: aload_1
    //   281: checkcast net/minecraft/world/entity/LivingEntity
    //   284: astore #12
    //   286: aload #12
    //   288: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   291: invokevirtual m_5776_ : ()Z
    //   294: ifne -> 332
    //   297: aload #12
    //   299: new net/minecraft/world/effect/MobEffectInstance
    //   302: dup
    //   303: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   306: invokevirtual get : ()Ljava/lang/Object;
    //   309: checkcast net/minecraft/world/effect/MobEffect
    //   312: aload_1
    //   313: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   316: ldc 'COOLDOWN_TICKS'
    //   318: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   321: d2i
    //   322: iconst_0
    //   323: iconst_0
    //   324: iconst_0
    //   325: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   328: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   331: pop
    //   332: aload_1
    //   333: instanceof net/minecraft/world/entity/Mob
    //   336: ifeq -> 353
    //   339: aload_1
    //   340: checkcast net/minecraft/world/entity/Mob
    //   343: astore #12
    //   345: aload #12
    //   347: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   350: goto -> 354
    //   353: aconst_null
    //   354: instanceof net/minecraft/world/entity/LivingEntity
    //   357: ifeq -> 556
    //   360: aload_1
    //   361: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   364: ldc 'PRESS_Z'
    //   366: iconst_0
    //   367: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   370: aload_0
    //   371: aload_1
    //   372: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   375: ldc2_w 12.0
    //   378: dcmpl
    //   379: ifle -> 530
    //   382: aload_1
    //   383: instanceof net/minecraft/world/entity/Mob
    //   386: ifeq -> 403
    //   389: aload_1
    //   390: checkcast net/minecraft/world/entity/Mob
    //   393: astore #13
    //   395: aload #13
    //   397: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   400: goto -> 404
    //   403: aconst_null
    //   404: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   407: ldc 'skill'
    //   409: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   412: dconst_0
    //   413: dcmpl
    //   414: ifeq -> 520
    //   417: aload_1
    //   418: instanceof net/minecraft/world/entity/Mob
    //   421: ifeq -> 438
    //   424: aload_1
    //   425: checkcast net/minecraft/world/entity/Mob
    //   428: astore #14
    //   430: aload #14
    //   432: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   435: goto -> 439
    //   438: aconst_null
    //   439: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   442: ldc 'skill'
    //   444: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   447: dconst_0
    //   448: dcmpl
    //   449: ifeq -> 485
    //   452: aload_1
    //   453: instanceof net/minecraft/world/entity/Mob
    //   456: ifeq -> 473
    //   459: aload_1
    //   460: checkcast net/minecraft/world/entity/Mob
    //   463: astore #15
    //   465: aload #15
    //   467: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   470: goto -> 474
    //   473: aconst_null
    //   474: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   477: ldc 'attack'
    //   479: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   482: ifne -> 520
    //   485: aload_1
    //   486: instanceof net/minecraft/world/entity/Mob
    //   489: ifeq -> 506
    //   492: aload_1
    //   493: checkcast net/minecraft/world/entity/Mob
    //   496: astore #16
    //   498: aload #16
    //   500: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   503: goto -> 507
    //   506: aconst_null
    //   507: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   510: ldc 'Damage'
    //   512: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   515: dconst_0
    //   516: dcmpl
    //   517: ifne -> 530
    //   520: aload_1
    //   521: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   524: ldc 'PRESS_Z'
    //   526: iconst_1
    //   527: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   530: aload_1
    //   531: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   534: ldc 'cnt6'
    //   536: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   539: ldc2_w 5.0
    //   542: dcmpl
    //   543: iflt -> 556
    //   546: aload_1
    //   547: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   550: ldc 'PRESS_Z'
    //   552: iconst_0
    //   553: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   556: aload_1
    //   557: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   560: ldc 'PRESS_Z'
    //   562: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   565: ifeq -> 592
    //   568: aload_1
    //   569: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   572: ldc 'cnt1'
    //   574: aload_1
    //   575: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   578: ldc 'cnt1'
    //   580: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   583: ldc2_w 4.0
    //   586: invokestatic min : (DD)D
    //   589: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   592: aload_1
    //   593: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   596: ldc 'cnt1'
    //   598: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   601: ldc2_w 4.0
    //   604: dcmpl
    //   605: iflt -> 883
    //   608: aload_1
    //   609: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   612: ldc 'cnt6'
    //   614: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   617: ldc2_w 5.0
    //   620: dcmpg
    //   621: ifge -> 705
    //   624: aload_1
    //   625: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   628: ldc 'cnt6'
    //   630: aload_1
    //   631: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   634: ldc 'cnt6'
    //   636: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   639: ldc2_w 0.1
    //   642: dadd
    //   643: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   646: aload_1
    //   647: instanceof net/minecraft/world/entity/player/Player
    //   650: ifeq -> 823
    //   653: aload_1
    //   654: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   657: aconst_null
    //   658: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   661: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   664: dup
    //   665: invokespecial <init> : ()V
    //   668: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   671: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   674: getfield PlayerCursePowerChange : D
    //   677: ldc2_w 2.0
    //   680: dsub
    //   681: dstore #12
    //   683: aload_1
    //   684: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   687: aconst_null
    //   688: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   691: dload #12
    //   693: aload_1
    //   694: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   699: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   702: goto -> 823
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
    //   728: ifne -> 823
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
    //   752: astore #12
    //   754: aload #12
    //   756: invokevirtual m_5776_ : ()Z
    //   759: ifne -> 779
    //   762: aload #12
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
    //   783: ifeq -> 823
    //   786: aload_0
    //   787: checkcast net/minecraft/server/level/ServerLevel
    //   790: astore #12
    //   792: aload #12
    //   794: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   797: dload #4
    //   799: dload #6
    //   801: dload #8
    //   803: ldc2_w 40.0
    //   806: dload #10
    //   808: dmul
    //   809: d2i
    //   810: dload #10
    //   812: dload #10
    //   814: dload #10
    //   816: ldc2_w 0.5
    //   819: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   822: pop
    //   823: aload_1
    //   824: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   827: ldc 'cnt6'
    //   829: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   832: ldc2_w 5.0
    //   835: dcmpl
    //   836: iflt -> 883
    //   839: aload_0
    //   840: instanceof net/minecraft/server/level/ServerLevel
    //   843: ifeq -> 883
    //   846: aload_0
    //   847: checkcast net/minecraft/server/level/ServerLevel
    //   850: astore #12
    //   852: aload #12
    //   854: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   857: dload #4
    //   859: dload #6
    //   861: dload #8
    //   863: ldc2_w 8.0
    //   866: dload #10
    //   868: dmul
    //   869: d2i
    //   870: dload #10
    //   872: dload #10
    //   874: dload #10
    //   876: ldc2_w 0.1
    //   879: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   882: pop
    //   883: aload_1
    //   884: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   887: ldc 'cnt6'
    //   889: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   892: ldc2_w 5.0
    //   895: dcmpg
    //   896: ifge -> 953
    //   899: aload_0
    //   900: instanceof net/minecraft/server/level/ServerLevel
    //   903: ifeq -> 953
    //   906: aload_0
    //   907: checkcast net/minecraft/server/level/ServerLevel
    //   910: astore #12
    //   912: aload #12
    //   914: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   917: dload #4
    //   919: dload #6
    //   921: dload #8
    //   923: ldc2_w 8.0
    //   926: dload #10
    //   928: dmul
    //   929: d2i
    //   930: dload #10
    //   932: ldc2_w 2.0
    //   935: dmul
    //   936: dload #10
    //   938: ldc2_w 2.0
    //   941: dmul
    //   942: dload #10
    //   944: ldc2_w 2.0
    //   947: dmul
    //   948: dconst_0
    //   949: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   952: pop
    //   953: dconst_1
    //   954: aload_1
    //   955: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   958: ldc 'cnt6'
    //   960: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   963: ldc2_w 0.1
    //   966: dmul
    //   967: dadd
    //   968: dstore_2
    //   969: aload_1
    //   970: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   973: ldc 'cnt1'
    //   975: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   978: ldc2_w 5.0
    //   981: dcmpl
    //   982: ifle -> 2015
    //   985: aload_1
    //   986: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   989: ldc_w 'cnt2'
    //   992: aload_1
    //   993: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   996: ldc_w 'cnt2'
    //   999: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1002: dconst_1
    //   1003: dadd
    //   1004: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1007: aload_1
    //   1008: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1011: ldc_w 'cnt2'
    //   1014: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1017: dconst_1
    //   1018: dcmpl
    //   1019: ifne -> 1240
    //   1022: aload_1
    //   1023: invokevirtual m_20095_ : ()V
    //   1026: aload_0
    //   1027: instanceof net/minecraft/world/level/Level
    //   1030: ifeq -> 1133
    //   1033: aload_0
    //   1034: checkcast net/minecraft/world/level/Level
    //   1037: astore #12
    //   1039: aload #12
    //   1041: invokevirtual m_5776_ : ()Z
    //   1044: ifne -> 1093
    //   1047: aload #12
    //   1049: aconst_null
    //   1050: dload #4
    //   1052: dload #6
    //   1054: dload #8
    //   1056: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1059: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1062: new net/minecraft/resources/ResourceLocation
    //   1065: dup
    //   1066: ldc_w 'jujutsucraft:wind_chime'
    //   1069: invokespecial <init> : (Ljava/lang/String;)V
    //   1072: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1077: checkcast net/minecraft/sounds/SoundEvent
    //   1080: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1083: fconst_2
    //   1084: ldc_w 1.25
    //   1087: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1090: goto -> 1133
    //   1093: aload #12
    //   1095: dload #4
    //   1097: dload #6
    //   1099: dload #8
    //   1101: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1104: new net/minecraft/resources/ResourceLocation
    //   1107: dup
    //   1108: ldc_w 'jujutsucraft:wind_chime'
    //   1111: invokespecial <init> : (Ljava/lang/String;)V
    //   1114: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1119: checkcast net/minecraft/sounds/SoundEvent
    //   1122: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1125: fconst_2
    //   1126: ldc_w 1.25
    //   1129: iconst_0
    //   1130: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1133: aload_0
    //   1134: instanceof net/minecraft/world/level/Level
    //   1137: ifeq -> 1240
    //   1140: aload_0
    //   1141: checkcast net/minecraft/world/level/Level
    //   1144: astore #12
    //   1146: aload #12
    //   1148: invokevirtual m_5776_ : ()Z
    //   1151: ifne -> 1200
    //   1154: aload #12
    //   1156: aconst_null
    //   1157: dload #4
    //   1159: dload #6
    //   1161: dload #8
    //   1163: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1166: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1169: new net/minecraft/resources/ResourceLocation
    //   1172: dup
    //   1173: ldc_w 'jujutsucraft:wind_chime'
    //   1176: invokespecial <init> : (Ljava/lang/String;)V
    //   1179: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1184: checkcast net/minecraft/sounds/SoundEvent
    //   1187: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1190: fconst_2
    //   1191: ldc_w 1.25
    //   1194: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1197: goto -> 1240
    //   1200: aload #12
    //   1202: dload #4
    //   1204: dload #6
    //   1206: dload #8
    //   1208: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1211: new net/minecraft/resources/ResourceLocation
    //   1214: dup
    //   1215: ldc_w 'jujutsucraft:wind_chime'
    //   1218: invokespecial <init> : (Ljava/lang/String;)V
    //   1221: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1226: checkcast net/minecraft/sounds/SoundEvent
    //   1229: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1232: fconst_2
    //   1233: ldc_w 1.25
    //   1236: iconst_0
    //   1237: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1240: aload_0
    //   1241: instanceof net/minecraft/server/level/ServerLevel
    //   1244: ifeq -> 1306
    //   1247: aload_0
    //   1248: checkcast net/minecraft/server/level/ServerLevel
    //   1251: astore #12
    //   1253: aload #12
    //   1255: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1258: dload #4
    //   1260: dload #6
    //   1262: dload #8
    //   1264: ldc2_w 25.0
    //   1267: dload #10
    //   1269: dmul
    //   1270: dload_2
    //   1271: dmul
    //   1272: d2i
    //   1273: ldc2_w 6.0
    //   1276: dload #10
    //   1278: dmul
    //   1279: dload_2
    //   1280: dmul
    //   1281: ldc2_w 6.0
    //   1284: dload #10
    //   1286: dmul
    //   1287: dload_2
    //   1288: dmul
    //   1289: ldc2_w 6.0
    //   1292: dload #10
    //   1294: dmul
    //   1295: dload_2
    //   1296: dmul
    //   1297: ldc2_w 0.5
    //   1300: dload_2
    //   1301: dmul
    //   1302: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1305: pop
    //   1306: aload_1
    //   1307: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1310: ldc 'Damage'
    //   1312: ldc2_w 6.0
    //   1315: aload_1
    //   1316: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1319: ldc_w 'cnt2'
    //   1322: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1325: ldc2_w 0.1
    //   1328: dmul
    //   1329: dadd
    //   1330: dload_2
    //   1331: dmul
    //   1332: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1335: aload_1
    //   1336: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1339: ldc_w 'Range'
    //   1342: ldc2_w 24.0
    //   1345: dload_2
    //   1346: dmul
    //   1347: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1350: aload_1
    //   1351: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1354: ldc_w 'knockback'
    //   1357: ldc2_w 0.1
    //   1360: dload_2
    //   1361: dmul
    //   1362: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1365: aload_1
    //   1366: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1369: ldc_w 'ignore'
    //   1372: iconst_1
    //   1373: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1376: aload_1
    //   1377: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1380: ldc_w 'cnt2'
    //   1383: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1386: ldc2_w 10.0
    //   1389: dcmpg
    //   1390: ifgt -> 1409
    //   1393: aload_1
    //   1394: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1397: ldc_w 'y_knockback'
    //   1400: ldc2_w 2.0
    //   1403: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1406: goto -> 1422
    //   1409: aload_1
    //   1410: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1413: ldc_w 'y_knockback'
    //   1416: ldc2_w -2.0
    //   1419: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1422: aload_0
    //   1423: dload #4
    //   1425: dload #6
    //   1427: dload #8
    //   1429: aload_1
    //   1430: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1433: aload_1
    //   1434: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1437: ldc_w 'cnt2'
    //   1440: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1443: ldc2_w 4.0
    //   1446: drem
    //   1447: dconst_1
    //   1448: dcmpl
    //   1449: ifne -> 1568
    //   1452: aload_1
    //   1453: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1456: ldc_w 'BlockRange'
    //   1459: ldc2_w 12.0
    //   1462: aload_1
    //   1463: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1466: ldc_w 'cnt2'
    //   1469: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1472: ldc2_w 1.5
    //   1475: dmul
    //   1476: invokestatic min : (DD)D
    //   1479: dload_2
    //   1480: dmul
    //   1481: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1484: aload_1
    //   1485: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1488: ldc_w 'BlockDamage'
    //   1491: ldc2_w 2.0
    //   1494: dload_2
    //   1495: dmul
    //   1496: dconst_1
    //   1497: aload_1
    //   1498: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1501: ldc_w 'cnt2'
    //   1504: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1507: ldc2_w 8.0
    //   1510: dload_2
    //   1511: dmul
    //   1512: ddiv
    //   1513: dsub
    //   1514: ldc2_w 0.05
    //   1517: invokestatic max : (DD)D
    //   1520: dmul
    //   1521: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1524: aload_1
    //   1525: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1528: ldc_w 'noParticle'
    //   1531: iconst_1
    //   1532: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1535: aload_1
    //   1536: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1539: ldc_w 'noEffect'
    //   1542: iconst_1
    //   1543: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1546: aload_1
    //   1547: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1550: ldc_w 'ExtinctionBlock'
    //   1553: iconst_1
    //   1554: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1557: aload_0
    //   1558: dload #4
    //   1560: dload #6
    //   1562: dload #8
    //   1564: aload_1
    //   1565: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1568: aload_1
    //   1569: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1572: ldc_w 'cnt2'
    //   1575: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1578: ldc2_w 15.0
    //   1581: dcmpl
    //   1582: ifle -> 2015
    //   1585: aload_1
    //   1586: instanceof net/minecraft/world/entity/LivingEntity
    //   1589: ifeq -> 1613
    //   1592: aload_1
    //   1593: checkcast net/minecraft/world/entity/LivingEntity
    //   1596: astore #12
    //   1598: aload #12
    //   1600: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD : Lnet/minecraftforge/registries/RegistryObject;
    //   1603: invokevirtual get : ()Ljava/lang/Object;
    //   1606: checkcast net/minecraft/world/effect/MobEffect
    //   1609: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1612: pop
    //   1613: aload_1
    //   1614: instanceof net/minecraft/world/entity/LivingEntity
    //   1617: ifeq -> 1641
    //   1620: aload_1
    //   1621: checkcast net/minecraft/world/entity/LivingEntity
    //   1624: astore #12
    //   1626: aload #12
    //   1628: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_POISON : Lnet/minecraftforge/registries/RegistryObject;
    //   1631: invokevirtual get : ()Ljava/lang/Object;
    //   1634: checkcast net/minecraft/world/effect/MobEffect
    //   1637: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1640: pop
    //   1641: aload_1
    //   1642: instanceof net/minecraft/world/entity/LivingEntity
    //   1645: ifeq -> 1663
    //   1648: aload_1
    //   1649: checkcast net/minecraft/world/entity/LivingEntity
    //   1652: astore #12
    //   1654: aload #12
    //   1656: getstatic net/minecraft/world/effect/MobEffects.f_19614_ : Lnet/minecraft/world/effect/MobEffect;
    //   1659: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1662: pop
    //   1663: aload_1
    //   1664: instanceof net/minecraft/world/entity/LivingEntity
    //   1667: ifeq -> 1685
    //   1670: aload_1
    //   1671: checkcast net/minecraft/world/entity/LivingEntity
    //   1674: astore #12
    //   1676: aload #12
    //   1678: getstatic net/minecraft/world/effect/MobEffects.f_19615_ : Lnet/minecraft/world/effect/MobEffect;
    //   1681: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1684: pop
    //   1685: aload_1
    //   1686: instanceof net/minecraft/world/entity/LivingEntity
    //   1689: ifeq -> 1707
    //   1692: aload_1
    //   1693: checkcast net/minecraft/world/entity/LivingEntity
    //   1696: astore #12
    //   1698: aload #12
    //   1700: getstatic net/minecraft/world/effect/MobEffects.f_19613_ : Lnet/minecraft/world/effect/MobEffect;
    //   1703: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1706: pop
    //   1707: aload_1
    //   1708: instanceof net/minecraft/world/entity/LivingEntity
    //   1711: ifeq -> 1729
    //   1714: aload_1
    //   1715: checkcast net/minecraft/world/entity/LivingEntity
    //   1718: astore #12
    //   1720: aload #12
    //   1722: getstatic net/minecraft/world/effect/MobEffects.f_19604_ : Lnet/minecraft/world/effect/MobEffect;
    //   1725: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1728: pop
    //   1729: aload_1
    //   1730: instanceof net/minecraft/world/entity/LivingEntity
    //   1733: ifeq -> 1751
    //   1736: aload_1
    //   1737: checkcast net/minecraft/world/entity/LivingEntity
    //   1740: astore #12
    //   1742: aload #12
    //   1744: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1747: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1750: pop
    //   1751: aload_1
    //   1752: instanceof net/minecraft/world/entity/LivingEntity
    //   1755: ifeq -> 1773
    //   1758: aload_1
    //   1759: checkcast net/minecraft/world/entity/LivingEntity
    //   1762: astore #12
    //   1764: aload #12
    //   1766: getstatic net/minecraft/world/effect/MobEffects.f_19590_ : Lnet/minecraft/world/effect/MobEffect;
    //   1769: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1772: pop
    //   1773: aload_1
    //   1774: instanceof net/minecraft/world/entity/LivingEntity
    //   1777: ifeq -> 1795
    //   1780: aload_1
    //   1781: checkcast net/minecraft/world/entity/LivingEntity
    //   1784: astore #12
    //   1786: aload #12
    //   1788: getstatic net/minecraft/world/effect/MobEffects.f_19610_ : Lnet/minecraft/world/effect/MobEffect;
    //   1791: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1794: pop
    //   1795: aload_1
    //   1796: instanceof net/minecraft/world/entity/LivingEntity
    //   1799: ifeq -> 1817
    //   1802: aload_1
    //   1803: checkcast net/minecraft/world/entity/LivingEntity
    //   1806: astore #12
    //   1808: aload #12
    //   1810: getstatic net/minecraft/world/effect/MobEffects.f_216964_ : Lnet/minecraft/world/effect/MobEffect;
    //   1813: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1816: pop
    //   1817: aload_1
    //   1818: instanceof net/minecraft/world/entity/LivingEntity
    //   1821: ifeq -> 1839
    //   1824: aload_1
    //   1825: checkcast net/minecraft/world/entity/LivingEntity
    //   1828: astore #12
    //   1830: aload #12
    //   1832: getstatic net/minecraft/world/effect/MobEffects.f_19594_ : Lnet/minecraft/world/effect/MobEffect;
    //   1835: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1838: pop
    //   1839: aload_1
    //   1840: instanceof net/minecraft/world/entity/LivingEntity
    //   1843: ifeq -> 1861
    //   1846: aload_1
    //   1847: checkcast net/minecraft/world/entity/LivingEntity
    //   1850: astore #12
    //   1852: aload #12
    //   1854: getstatic net/minecraft/world/effect/MobEffects.f_19612_ : Lnet/minecraft/world/effect/MobEffect;
    //   1857: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1860: pop
    //   1861: aload_1
    //   1862: instanceof net/minecraft/world/entity/LivingEntity
    //   1865: ifeq -> 1883
    //   1868: aload_1
    //   1869: checkcast net/minecraft/world/entity/LivingEntity
    //   1872: astore #12
    //   1874: aload #12
    //   1876: getstatic net/minecraft/world/effect/MobEffects.f_19602_ : Lnet/minecraft/world/effect/MobEffect;
    //   1879: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1882: pop
    //   1883: aload_1
    //   1884: instanceof net/minecraft/world/entity/LivingEntity
    //   1887: ifeq -> 1905
    //   1890: aload_1
    //   1891: checkcast net/minecraft/world/entity/LivingEntity
    //   1894: astore #12
    //   1896: aload #12
    //   1898: getstatic net/minecraft/world/effect/MobEffects.f_19599_ : Lnet/minecraft/world/effect/MobEffect;
    //   1901: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1904: pop
    //   1905: aload_1
    //   1906: iconst_0
    //   1907: invokevirtual m_146917_ : (I)V
    //   1910: aload_1
    //   1911: iconst_0
    //   1912: invokevirtual m_20254_ : (I)V
    //   1915: aload_1
    //   1916: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1919: ldc 'skill'
    //   1921: dconst_0
    //   1922: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1925: aload_1
    //   1926: instanceof net/minecraft/world/entity/LivingEntity
    //   1929: ifeq -> 1970
    //   1932: aload_1
    //   1933: checkcast net/minecraft/world/entity/LivingEntity
    //   1936: astore #12
    //   1938: aload #12
    //   1940: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1943: invokevirtual m_5776_ : ()Z
    //   1946: ifne -> 1970
    //   1949: aload #12
    //   1951: new net/minecraft/world/effect/MobEffectInstance
    //   1954: dup
    //   1955: getstatic net/minecraft/world/effect/MobEffects.f_19605_ : Lnet/minecraft/world/effect/MobEffect;
    //   1958: bipush #100
    //   1960: iconst_1
    //   1961: iconst_0
    //   1962: iconst_0
    //   1963: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1966: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1969: pop
    //   1970: aload_1
    //   1971: instanceof net/minecraft/world/entity/LivingEntity
    //   1974: ifeq -> 2015
    //   1977: aload_1
    //   1978: checkcast net/minecraft/world/entity/LivingEntity
    //   1981: astore #12
    //   1983: aload #12
    //   1985: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1988: invokevirtual m_5776_ : ()Z
    //   1991: ifne -> 2015
    //   1994: aload #12
    //   1996: new net/minecraft/world/effect/MobEffectInstance
    //   1999: dup
    //   2000: getstatic net/minecraft/world/effect/MobEffects.f_19618_ : Lnet/minecraft/world/effect/MobEffect;
    //   2003: bipush #100
    //   2005: iconst_0
    //   2006: iconst_0
    //   2007: iconst_0
    //   2008: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2011: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2014: pop
    //   2015: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #25	-> 0
    //   #26	-> 4
    //   #27	-> 5
    //   #28	-> 7
    //   #29	-> 10
    //   #30	-> 13
    //   #31	-> 16
    //   #32	-> 19
    //   #33	-> 39
    //   #34	-> 63
    //   #35	-> 84
    //   #36	-> 138
    //   #37	-> 192
    //   #38	-> 246
    //   #39	-> 257
    //   #40	-> 273
    //   #41	-> 297
    //   #42	-> 332
    //   #43	-> 360
    //   #44	-> 370
    //   #45	-> 382
    //   #46	-> 417
    //   #47	-> 452
    //   #48	-> 485
    //   #49	-> 520
    //   #52	-> 530
    //   #53	-> 546
    //   #56	-> 556
    //   #57	-> 568
    //   #59	-> 592
    //   #60	-> 608
    //   #61	-> 624
    //   #62	-> 646
    //   #64	-> 653
    //   #65	-> 683
    //   #69	-> 702
    //   #72	-> 705
    //   #73	-> 717
    //   #74	-> 731
    //   #75	-> 741
    //   #76	-> 762
    //   #77	-> 779
    //   #78	-> 792
    //   #81	-> 823
    //   #82	-> 839
    //   #83	-> 852
    //   #86	-> 883
    //   #87	-> 899
    //   #88	-> 912
    //   #91	-> 953
    //   #92	-> 969
    //   #93	-> 985
    //   #94	-> 1007
    //   #95	-> 1022
    //   #96	-> 1026
    //   #97	-> 1039
    //   #98	-> 1047
    //   #100	-> 1093
    //   #103	-> 1133
    //   #104	-> 1146
    //   #105	-> 1154
    //   #107	-> 1200
    //   #111	-> 1240
    //   #112	-> 1253
    //   #113	-> 1306
    //   #114	-> 1335
    //   #115	-> 1350
    //   #116	-> 1365
    //   #117	-> 1376
    //   #118	-> 1393
    //   #120	-> 1409
    //   #122	-> 1422
    //   #123	-> 1433
    //   #124	-> 1452
    //   #125	-> 1484
    //   #126	-> 1524
    //   #127	-> 1535
    //   #128	-> 1546
    //   #129	-> 1557
    //   #131	-> 1568
    //   #132	-> 1585
    //   #133	-> 1598
    //   #134	-> 1613
    //   #135	-> 1626
    //   #136	-> 1641
    //   #137	-> 1654
    //   #138	-> 1663
    //   #139	-> 1676
    //   #140	-> 1685
    //   #141	-> 1698
    //   #142	-> 1707
    //   #143	-> 1720
    //   #144	-> 1729
    //   #145	-> 1742
    //   #146	-> 1751
    //   #147	-> 1764
    //   #148	-> 1773
    //   #149	-> 1786
    //   #150	-> 1795
    //   #151	-> 1808
    //   #152	-> 1817
    //   #153	-> 1830
    //   #154	-> 1839
    //   #155	-> 1852
    //   #156	-> 1861
    //   #157	-> 1874
    //   #158	-> 1883
    //   #159	-> 1896
    //   #160	-> 1905
    //   #161	-> 1910
    //   #162	-> 1915
    //   #163	-> 1925
    //   #164	-> 1949
    //   #165	-> 1970
    //   #166	-> 1994
    //   #169	-> 2015
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   52	32	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   286	46	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   345	8	12	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   395	8	13	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   430	8	14	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   465	8	15	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   498	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   683	19	12	_setval	D
    //   754	25	12	_level	Lnet/minecraft/world/level/Level;
    //   792	31	12	_level	Lnet/minecraft/server/level/ServerLevel;
    //   852	31	12	_level	Lnet/minecraft/server/level/ServerLevel;
    //   912	41	12	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1039	94	12	_level	Lnet/minecraft/world/level/Level;
    //   1146	94	12	_level	Lnet/minecraft/world/level/Level;
    //   1253	53	12	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1598	15	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1626	15	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1654	9	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1676	9	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1698	9	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1720	9	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1742	9	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1764	9	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1786	9	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1808	9	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1830	9	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1852	9	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1874	9	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1896	9	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1938	32	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1983	32	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	2016	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2016	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2009	2	CNT6	D
    //   10	2006	4	x_pos	D
    //   13	2003	6	y_pos	D
    //   16	2000	8	z_pos	D
    //   19	1997	10	range	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillGaneshaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */