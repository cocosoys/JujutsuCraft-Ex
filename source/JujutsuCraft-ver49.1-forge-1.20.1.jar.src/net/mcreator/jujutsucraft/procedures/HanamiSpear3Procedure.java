package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class HanamiSpear3Procedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: iconst_0
    //   10: istore #4
    //   12: dconst_0
    //   13: dstore #5
    //   15: dconst_0
    //   16: dstore #7
    //   18: dconst_0
    //   19: dstore #9
    //   21: dconst_0
    //   22: dstore #11
    //   24: dconst_0
    //   25: dstore #13
    //   27: dconst_0
    //   28: dstore #15
    //   30: dconst_0
    //   31: dstore #17
    //   33: dconst_0
    //   34: dstore #19
    //   36: dconst_0
    //   37: dstore #21
    //   39: dconst_0
    //   40: dstore #23
    //   42: dconst_0
    //   43: dstore #25
    //   45: dconst_0
    //   46: dstore #27
    //   48: dconst_0
    //   49: dstore #29
    //   51: dconst_0
    //   52: dstore #31
    //   54: dconst_0
    //   55: dstore #33
    //   57: dconst_0
    //   58: dstore #35
    //   60: dconst_0
    //   61: dstore #37
    //   63: dconst_0
    //   64: dstore #39
    //   66: dconst_0
    //   67: dstore #41
    //   69: aload_1
    //   70: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   73: ldc 'cnt2'
    //   75: aload_1
    //   76: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   79: ldc 'cnt2'
    //   81: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   84: dconst_1
    //   85: dadd
    //   86: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   89: aload_1
    //   90: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   93: ldc 'cnt1'
    //   95: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   98: dconst_0
    //   99: dcmpg
    //   100: ifgt -> 939
    //   103: aload_1
    //   104: instanceof net/minecraft/world/entity/LivingEntity
    //   107: ifeq -> 162
    //   110: aload_1
    //   111: checkcast net/minecraft/world/entity/LivingEntity
    //   114: astore #43
    //   116: aload #43
    //   118: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   121: invokevirtual m_5776_ : ()Z
    //   124: ifne -> 162
    //   127: aload #43
    //   129: new net/minecraft/world/effect/MobEffectInstance
    //   132: dup
    //   133: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   136: invokevirtual get : ()Ljava/lang/Object;
    //   139: checkcast net/minecraft/world/effect/MobEffect
    //   142: aload_1
    //   143: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   146: ldc 'COOLDOWN_TICKS'
    //   148: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   151: d2i
    //   152: iconst_0
    //   153: iconst_0
    //   154: iconst_0
    //   155: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   158: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   161: pop
    //   162: aload_1
    //   163: instanceof net/minecraft/world/entity/LivingEntity
    //   166: ifeq -> 207
    //   169: aload_1
    //   170: checkcast net/minecraft/world/entity/LivingEntity
    //   173: astore #43
    //   175: aload #43
    //   177: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   180: invokevirtual m_5776_ : ()Z
    //   183: ifne -> 207
    //   186: aload #43
    //   188: new net/minecraft/world/effect/MobEffectInstance
    //   191: dup
    //   192: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   195: bipush #10
    //   197: iconst_5
    //   198: iconst_0
    //   199: iconst_0
    //   200: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   203: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   206: pop
    //   207: aload_1
    //   208: invokevirtual m_146908_ : ()F
    //   211: ldc 90.0
    //   213: fadd
    //   214: f2d
    //   215: invokestatic toRadians : (D)D
    //   218: dstore #11
    //   220: aload_1
    //   221: invokevirtual m_146909_ : ()F
    //   224: f2d
    //   225: invokestatic toRadians : (D)D
    //   228: dstore #13
    //   230: aload_1
    //   231: invokevirtual m_20185_ : ()D
    //   234: dload #11
    //   236: invokestatic cos : (D)D
    //   239: dload #13
    //   241: invokestatic cos : (D)D
    //   244: dmul
    //   245: ldc2_w 1.5
    //   248: aload_1
    //   249: invokevirtual m_20205_ : ()F
    //   252: f2d
    //   253: dadd
    //   254: dmul
    //   255: dadd
    //   256: dstore #5
    //   258: aload_1
    //   259: invokevirtual m_20186_ : ()D
    //   262: aload_1
    //   263: invokevirtual m_20206_ : ()F
    //   266: f2d
    //   267: ldc2_w 0.6
    //   270: dmul
    //   271: dadd
    //   272: dload #13
    //   274: invokestatic sin : (D)D
    //   277: ldc2_w -1.0
    //   280: dmul
    //   281: ldc2_w 1.5
    //   284: aload_1
    //   285: invokevirtual m_20205_ : ()F
    //   288: f2d
    //   289: dadd
    //   290: dmul
    //   291: dadd
    //   292: dstore #7
    //   294: aload_1
    //   295: invokevirtual m_20189_ : ()D
    //   298: dload #11
    //   300: invokestatic sin : (D)D
    //   303: dload #13
    //   305: invokestatic cos : (D)D
    //   308: dmul
    //   309: ldc2_w 1.5
    //   312: aload_1
    //   313: invokevirtual m_20205_ : ()F
    //   316: f2d
    //   317: dadd
    //   318: dmul
    //   319: dadd
    //   320: dstore #9
    //   322: aload_1
    //   323: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   326: ldc 'cnt6'
    //   328: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   331: ldc2_w 5.0
    //   334: dcmpl
    //   335: iflt -> 382
    //   338: aload_0
    //   339: instanceof net/minecraft/server/level/ServerLevel
    //   342: ifeq -> 379
    //   345: aload_0
    //   346: checkcast net/minecraft/server/level/ServerLevel
    //   349: astore #43
    //   351: aload #43
    //   353: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   356: dload #5
    //   358: dload #7
    //   360: dload #9
    //   362: iconst_2
    //   363: ldc2_w 0.1
    //   366: ldc2_w 0.1
    //   369: ldc2_w 0.1
    //   372: ldc2_w 0.2
    //   375: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   378: pop
    //   379: goto -> 673
    //   382: aload_1
    //   383: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   386: ldc 'cnt6'
    //   388: aload_1
    //   389: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   392: ldc 'cnt6'
    //   394: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   397: ldc2_w 0.1
    //   400: dadd
    //   401: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   404: aload_1
    //   405: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   408: ldc 'cnt6'
    //   410: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   413: ldc2_w 5.0
    //   416: dcmpl
    //   417: iflt -> 578
    //   420: aload_1
    //   421: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   424: ldc 'cnt6'
    //   426: ldc2_w 5.0
    //   429: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   432: aload_0
    //   433: instanceof net/minecraft/server/level/ServerLevel
    //   436: ifeq -> 474
    //   439: aload_0
    //   440: checkcast net/minecraft/server/level/ServerLevel
    //   443: astore #43
    //   445: aload #43
    //   447: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   450: dload #5
    //   452: dload #7
    //   454: dload #9
    //   456: bipush #10
    //   458: ldc2_w 0.1
    //   461: ldc2_w 0.1
    //   464: ldc2_w 0.1
    //   467: ldc2_w 0.5
    //   470: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   473: pop
    //   474: aload_0
    //   475: instanceof net/minecraft/world/level/Level
    //   478: ifeq -> 575
    //   481: aload_0
    //   482: checkcast net/minecraft/world/level/Level
    //   485: astore #43
    //   487: aload #43
    //   489: invokevirtual m_5776_ : ()Z
    //   492: ifne -> 538
    //   495: aload #43
    //   497: aconst_null
    //   498: dload #5
    //   500: dload #7
    //   502: dload #9
    //   504: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   507: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   510: new net/minecraft/resources/ResourceLocation
    //   513: dup
    //   514: ldc 'entity.generic.explode'
    //   516: invokespecial <init> : (Ljava/lang/String;)V
    //   519: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   524: checkcast net/minecraft/sounds/SoundEvent
    //   527: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   530: fconst_1
    //   531: fconst_1
    //   532: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   535: goto -> 575
    //   538: aload #43
    //   540: dload #5
    //   542: dload #7
    //   544: dload #9
    //   546: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   549: new net/minecraft/resources/ResourceLocation
    //   552: dup
    //   553: ldc 'entity.generic.explode'
    //   555: invokespecial <init> : (Ljava/lang/String;)V
    //   558: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   563: checkcast net/minecraft/sounds/SoundEvent
    //   566: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   569: fconst_1
    //   570: fconst_1
    //   571: iconst_0
    //   572: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   575: goto -> 619
    //   578: aload_0
    //   579: instanceof net/minecraft/server/level/ServerLevel
    //   582: ifeq -> 619
    //   585: aload_0
    //   586: checkcast net/minecraft/server/level/ServerLevel
    //   589: astore #43
    //   591: aload #43
    //   593: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   596: dload #5
    //   598: dload #7
    //   600: dload #9
    //   602: iconst_2
    //   603: ldc2_w 0.1
    //   606: ldc2_w 0.1
    //   609: ldc2_w 0.1
    //   612: ldc2_w 0.1
    //   615: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   618: pop
    //   619: aload_1
    //   620: instanceof net/minecraft/world/entity/player/Player
    //   623: ifeq -> 673
    //   626: aload_1
    //   627: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   630: aconst_null
    //   631: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   634: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   637: dup
    //   638: invokespecial <init> : ()V
    //   641: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   644: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   647: getfield PlayerCursePowerChange : D
    //   650: dconst_1
    //   651: dsub
    //   652: dstore #43
    //   654: aload_1
    //   655: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   658: aconst_null
    //   659: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   662: dload #43
    //   664: aload_1
    //   665: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   670: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   673: aload_1
    //   674: instanceof net/minecraft/world/entity/Mob
    //   677: ifeq -> 694
    //   680: aload_1
    //   681: checkcast net/minecraft/world/entity/Mob
    //   684: astore #43
    //   686: aload #43
    //   688: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   691: goto -> 695
    //   694: aconst_null
    //   695: instanceof net/minecraft/world/entity/LivingEntity
    //   698: ifeq -> 904
    //   701: aload_1
    //   702: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   705: ldc_w 'PRESS_Z'
    //   708: iconst_0
    //   709: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   712: aload_0
    //   713: aload_1
    //   714: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   717: ldc2_w 16.0
    //   720: dcmpg
    //   721: ifge -> 877
    //   724: aload_1
    //   725: instanceof net/minecraft/world/entity/Mob
    //   728: ifeq -> 745
    //   731: aload_1
    //   732: checkcast net/minecraft/world/entity/Mob
    //   735: astore #44
    //   737: aload #44
    //   739: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   742: goto -> 746
    //   745: aconst_null
    //   746: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   749: ldc_w 'skill'
    //   752: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   755: dconst_0
    //   756: dcmpl
    //   757: ifeq -> 866
    //   760: aload_1
    //   761: instanceof net/minecraft/world/entity/Mob
    //   764: ifeq -> 781
    //   767: aload_1
    //   768: checkcast net/minecraft/world/entity/Mob
    //   771: astore #45
    //   773: aload #45
    //   775: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   778: goto -> 782
    //   781: aconst_null
    //   782: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   785: ldc_w 'skill'
    //   788: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   791: dconst_0
    //   792: dcmpl
    //   793: ifeq -> 830
    //   796: aload_1
    //   797: instanceof net/minecraft/world/entity/Mob
    //   800: ifeq -> 817
    //   803: aload_1
    //   804: checkcast net/minecraft/world/entity/Mob
    //   807: astore #46
    //   809: aload #46
    //   811: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   814: goto -> 818
    //   817: aconst_null
    //   818: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   821: ldc_w 'attack'
    //   824: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   827: ifne -> 866
    //   830: aload_1
    //   831: instanceof net/minecraft/world/entity/Mob
    //   834: ifeq -> 851
    //   837: aload_1
    //   838: checkcast net/minecraft/world/entity/Mob
    //   841: astore #47
    //   843: aload #47
    //   845: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   848: goto -> 852
    //   851: aconst_null
    //   852: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   855: ldc_w 'Damage'
    //   858: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   861: dconst_0
    //   862: dcmpl
    //   863: ifne -> 877
    //   866: aload_1
    //   867: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   870: ldc_w 'PRESS_Z'
    //   873: iconst_1
    //   874: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   877: aload_1
    //   878: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   881: ldc 'cnt6'
    //   883: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   886: ldc2_w 5.0
    //   889: dcmpl
    //   890: iflt -> 904
    //   893: aload_1
    //   894: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   897: ldc_w 'PRESS_Z'
    //   900: iconst_0
    //   901: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   904: aload_1
    //   905: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   908: ldc_w 'PRESS_Z'
    //   911: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   914: ifeq -> 939
    //   917: aload_1
    //   918: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   921: ldc 'cnt2'
    //   923: aload_1
    //   924: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   927: ldc 'cnt2'
    //   929: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   932: dconst_0
    //   933: invokestatic min : (DD)D
    //   936: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   939: aload_1
    //   940: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   943: ldc 'cnt2'
    //   945: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   948: dconst_0
    //   949: dcmpl
    //   950: ifle -> 2882
    //   953: aload_1
    //   954: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   957: ldc 'cnt1'
    //   959: aload_1
    //   960: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   963: ldc 'cnt1'
    //   965: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   968: dconst_1
    //   969: dadd
    //   970: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   973: aload_1
    //   974: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   977: ldc 'cnt1'
    //   979: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   982: dconst_1
    //   983: dcmpl
    //   984: ifne -> 1777
    //   987: aload_1
    //   988: instanceof net/minecraft/world/entity/LivingEntity
    //   991: ifeq -> 1009
    //   994: aload_1
    //   995: checkcast net/minecraft/world/entity/LivingEntity
    //   998: astore #43
    //   1000: aload #43
    //   1002: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1005: iconst_1
    //   1006: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1009: aload_1
    //   1010: instanceof net/minecraft/world/entity/Mob
    //   1013: ifeq -> 1030
    //   1016: aload_1
    //   1017: checkcast net/minecraft/world/entity/Mob
    //   1020: astore #43
    //   1022: aload #43
    //   1024: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1027: goto -> 1031
    //   1030: aconst_null
    //   1031: instanceof net/minecraft/world/entity/LivingEntity
    //   1034: ifeq -> 1157
    //   1037: aload_1
    //   1038: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   1041: new net/minecraft/world/phys/Vec3
    //   1044: dup
    //   1045: aload_1
    //   1046: instanceof net/minecraft/world/entity/Mob
    //   1049: ifeq -> 1066
    //   1052: aload_1
    //   1053: checkcast net/minecraft/world/entity/Mob
    //   1056: astore #44
    //   1058: aload #44
    //   1060: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1063: goto -> 1067
    //   1066: aconst_null
    //   1067: invokevirtual m_20185_ : ()D
    //   1070: aload_1
    //   1071: instanceof net/minecraft/world/entity/Mob
    //   1074: ifeq -> 1091
    //   1077: aload_1
    //   1078: checkcast net/minecraft/world/entity/Mob
    //   1081: astore #45
    //   1083: aload #45
    //   1085: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1088: goto -> 1092
    //   1091: aconst_null
    //   1092: invokevirtual m_20186_ : ()D
    //   1095: aload_1
    //   1096: instanceof net/minecraft/world/entity/Mob
    //   1099: ifeq -> 1116
    //   1102: aload_1
    //   1103: checkcast net/minecraft/world/entity/Mob
    //   1106: astore #44
    //   1108: aload #44
    //   1110: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1113: goto -> 1117
    //   1116: aconst_null
    //   1117: invokevirtual m_20206_ : ()F
    //   1120: f2d
    //   1121: ldc2_w 0.5
    //   1124: dmul
    //   1125: dadd
    //   1126: aload_1
    //   1127: instanceof net/minecraft/world/entity/Mob
    //   1130: ifeq -> 1147
    //   1133: aload_1
    //   1134: checkcast net/minecraft/world/entity/Mob
    //   1137: astore #44
    //   1139: aload #44
    //   1141: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1144: goto -> 1148
    //   1147: aconst_null
    //   1148: invokevirtual m_20189_ : ()D
    //   1151: invokespecial <init> : (DDD)V
    //   1154: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   1157: ldc2_w 6.0
    //   1160: dstore #41
    //   1162: iconst_0
    //   1163: istore #43
    //   1165: iload #43
    //   1167: iconst_5
    //   1168: if_icmpge -> 1503
    //   1171: aload_1
    //   1172: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1175: new net/minecraft/world/level/ClipContext
    //   1178: dup
    //   1179: aload_1
    //   1180: fconst_1
    //   1181: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1184: aload_1
    //   1185: fconst_1
    //   1186: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1189: aload_1
    //   1190: fconst_1
    //   1191: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1194: dload #41
    //   1196: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1199: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1202: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   1205: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1208: aload_1
    //   1209: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1212: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1215: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1218: invokevirtual m_123341_ : ()I
    //   1221: i2d
    //   1222: dstore #5
    //   1224: aload_1
    //   1225: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1228: new net/minecraft/world/level/ClipContext
    //   1231: dup
    //   1232: aload_1
    //   1233: fconst_1
    //   1234: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1237: aload_1
    //   1238: fconst_1
    //   1239: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1242: aload_1
    //   1243: fconst_1
    //   1244: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1247: dload #41
    //   1249: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1252: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1255: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   1258: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1261: aload_1
    //   1262: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1265: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1268: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1271: invokevirtual m_123342_ : ()I
    //   1274: i2d
    //   1275: dstore #7
    //   1277: aload_1
    //   1278: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1281: new net/minecraft/world/level/ClipContext
    //   1284: dup
    //   1285: aload_1
    //   1286: fconst_1
    //   1287: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1290: aload_1
    //   1291: fconst_1
    //   1292: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1295: aload_1
    //   1296: fconst_1
    //   1297: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1300: dload #41
    //   1302: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1305: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1308: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   1311: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1314: aload_1
    //   1315: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1318: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1321: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1324: invokevirtual m_123343_ : ()I
    //   1327: i2d
    //   1328: dstore #9
    //   1330: new net/minecraft/world/phys/Vec3
    //   1333: dup
    //   1334: dload #5
    //   1336: dload #7
    //   1338: dload #9
    //   1340: invokespecial <init> : (DDD)V
    //   1343: astore #44
    //   1345: aload_0
    //   1346: ldc net/minecraft/world/entity/Entity
    //   1348: new net/minecraft/world/phys/AABB
    //   1351: dup
    //   1352: aload #44
    //   1354: aload #44
    //   1356: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1359: ldc2_w 6.0
    //   1362: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1365: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1370: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1375: astore #45
    //   1377: aload #45
    //   1379: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1384: astore #46
    //   1386: aload #46
    //   1388: invokeinterface hasNext : ()Z
    //   1393: ifeq -> 1481
    //   1396: aload #46
    //   1398: invokeinterface next : ()Ljava/lang/Object;
    //   1403: checkcast net/minecraft/world/entity/Entity
    //   1406: astore #47
    //   1408: aload_1
    //   1409: aload #47
    //   1411: if_acmpeq -> 1478
    //   1414: aload_0
    //   1415: aload_1
    //   1416: aload #47
    //   1418: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1421: ifeq -> 1478
    //   1424: aload #47
    //   1426: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1429: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1432: new net/minecraft/resources/ResourceLocation
    //   1435: dup
    //   1436: ldc_w 'forge:ranged_ammo'
    //   1439: invokespecial <init> : (Ljava/lang/String;)V
    //   1442: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1445: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1448: ifne -> 1478
    //   1451: iconst_1
    //   1452: istore #4
    //   1454: aload #47
    //   1456: invokevirtual m_20185_ : ()D
    //   1459: dstore #5
    //   1461: aload #47
    //   1463: invokevirtual m_20186_ : ()D
    //   1466: dstore #7
    //   1468: aload #47
    //   1470: invokevirtual m_20189_ : ()D
    //   1473: dstore #9
    //   1475: goto -> 1481
    //   1478: goto -> 1386
    //   1481: iload #4
    //   1483: ifeq -> 1489
    //   1486: goto -> 1503
    //   1489: dload #41
    //   1491: ldc2_w 6.0
    //   1494: dadd
    //   1495: dstore #41
    //   1497: iinc #43, 1
    //   1500: goto -> 1165
    //   1503: aload_0
    //   1504: dload #5
    //   1506: dload #7
    //   1508: dload #9
    //   1510: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1513: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1518: invokevirtual m_60815_ : ()Z
    //   1521: ifne -> 1558
    //   1524: aload_0
    //   1525: dload #5
    //   1527: dload #7
    //   1529: dload #9
    //   1531: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1534: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1539: new net/minecraft/resources/ResourceLocation
    //   1542: dup
    //   1543: ldc_w 'jujutsucraft:barrier'
    //   1546: invokespecial <init> : (Ljava/lang/String;)V
    //   1549: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1552: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1555: ifeq -> 1636
    //   1558: iconst_0
    //   1559: istore #43
    //   1561: iload #43
    //   1563: sipush #255
    //   1566: if_icmpge -> 1636
    //   1569: aload_0
    //   1570: dload #5
    //   1572: dload #7
    //   1574: dload #9
    //   1576: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1579: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1584: invokevirtual m_60815_ : ()Z
    //   1587: ifne -> 1624
    //   1590: aload_0
    //   1591: dload #5
    //   1593: dload #7
    //   1595: dload #9
    //   1597: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1600: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1605: new net/minecraft/resources/ResourceLocation
    //   1608: dup
    //   1609: ldc_w 'jujutsucraft:barrier'
    //   1612: invokespecial <init> : (Ljava/lang/String;)V
    //   1615: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1618: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1621: ifeq -> 1636
    //   1624: dload #7
    //   1626: dconst_1
    //   1627: dadd
    //   1628: dstore #7
    //   1630: iinc #43, 1
    //   1633: goto -> 1561
    //   1636: iconst_0
    //   1637: istore #43
    //   1639: iload #43
    //   1641: sipush #255
    //   1644: if_icmpge -> 1741
    //   1647: aload_0
    //   1648: dload #5
    //   1650: dload #7
    //   1652: dload #9
    //   1654: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1657: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1662: invokevirtual m_60815_ : ()Z
    //   1665: ifne -> 1702
    //   1668: aload_0
    //   1669: dload #5
    //   1671: dload #7
    //   1673: dload #9
    //   1675: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1678: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1683: new net/minecraft/resources/ResourceLocation
    //   1686: dup
    //   1687: ldc_w 'jujutsucraft:barrier'
    //   1690: invokespecial <init> : (Ljava/lang/String;)V
    //   1693: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1696: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1699: ifeq -> 1729
    //   1702: dload #7
    //   1704: ldc2_w 17.0
    //   1707: dconst_1
    //   1708: aload_1
    //   1709: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1712: ldc 'cnt6'
    //   1714: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1717: ldc2_w 0.1
    //   1720: dmul
    //   1721: dadd
    //   1722: dmul
    //   1723: dsub
    //   1724: dstore #7
    //   1726: goto -> 1741
    //   1729: dload #7
    //   1731: dconst_1
    //   1732: dsub
    //   1733: dstore #7
    //   1735: iinc #43, 1
    //   1738: goto -> 1639
    //   1741: aload_1
    //   1742: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1745: ldc_w 'x_pos'
    //   1748: dload #5
    //   1750: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1753: aload_1
    //   1754: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1757: ldc_w 'y_pos'
    //   1760: dload #7
    //   1762: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1765: aload_1
    //   1766: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1769: ldc_w 'z_pos'
    //   1772: dload #9
    //   1774: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1777: aload_1
    //   1778: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1781: ldc_w 'x_pos'
    //   1784: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1787: dstore #5
    //   1789: aload_1
    //   1790: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1793: ldc_w 'y_pos'
    //   1796: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1799: dstore #7
    //   1801: aload_1
    //   1802: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1805: ldc_w 'z_pos'
    //   1808: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1811: dstore #9
    //   1813: aload_1
    //   1814: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1817: ldc 'cnt1'
    //   1819: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1822: ldc2_w 3.0
    //   1825: dcmpg
    //   1826: ifgt -> 1940
    //   1829: aload_0
    //   1830: instanceof net/minecraft/world/level/Level
    //   1833: ifeq -> 1940
    //   1836: aload_0
    //   1837: checkcast net/minecraft/world/level/Level
    //   1840: astore #43
    //   1842: aload #43
    //   1844: invokevirtual m_5776_ : ()Z
    //   1847: ifne -> 1898
    //   1850: aload #43
    //   1852: aconst_null
    //   1853: dload #5
    //   1855: dload #7
    //   1857: dload #9
    //   1859: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1862: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1865: new net/minecraft/resources/ResourceLocation
    //   1868: dup
    //   1869: ldc_w 'entity.zombie.break_wooden_door'
    //   1872: invokespecial <init> : (Ljava/lang/String;)V
    //   1875: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1880: checkcast net/minecraft/sounds/SoundEvent
    //   1883: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1886: ldc_w 4.0
    //   1889: ldc_w 0.5
    //   1892: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1895: goto -> 1940
    //   1898: aload #43
    //   1900: dload #5
    //   1902: dload #7
    //   1904: dload #9
    //   1906: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1909: new net/minecraft/resources/ResourceLocation
    //   1912: dup
    //   1913: ldc_w 'entity.zombie.break_wooden_door'
    //   1916: invokespecial <init> : (Ljava/lang/String;)V
    //   1919: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1924: checkcast net/minecraft/sounds/SoundEvent
    //   1927: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1930: ldc_w 4.0
    //   1933: ldc_w 0.5
    //   1936: iconst_0
    //   1937: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1940: aload_0
    //   1941: instanceof net/minecraft/server/level/ServerLevel
    //   1944: ifeq -> 1988
    //   1947: aload_0
    //   1948: checkcast net/minecraft/server/level/ServerLevel
    //   1951: astore #43
    //   1953: aload #43
    //   1955: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BIG_SMOKE : Lnet/minecraftforge/registries/RegistryObject;
    //   1958: invokevirtual get : ()Ljava/lang/Object;
    //   1961: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1964: dload #5
    //   1966: dload #7
    //   1968: dload #9
    //   1970: bipush #10
    //   1972: ldc2_w 3.0
    //   1975: ldc2_w 0.5
    //   1978: ldc2_w 3.0
    //   1981: ldc2_w 0.5
    //   1984: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1987: pop
    //   1988: aload_0
    //   1989: instanceof net/minecraft/world/level/Level
    //   1992: ifeq -> 2099
    //   1995: aload_0
    //   1996: checkcast net/minecraft/world/level/Level
    //   1999: astore #43
    //   2001: aload #43
    //   2003: invokevirtual m_5776_ : ()Z
    //   2006: ifne -> 2057
    //   2009: aload #43
    //   2011: aconst_null
    //   2012: dload #5
    //   2014: dload #7
    //   2016: dload #9
    //   2018: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2021: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2024: new net/minecraft/resources/ResourceLocation
    //   2027: dup
    //   2028: ldc_w 'block.stone.break'
    //   2031: invokespecial <init> : (Ljava/lang/String;)V
    //   2034: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2039: checkcast net/minecraft/sounds/SoundEvent
    //   2042: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2045: ldc_w 4.0
    //   2048: ldc_w 0.5
    //   2051: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2054: goto -> 2099
    //   2057: aload #43
    //   2059: dload #5
    //   2061: dload #7
    //   2063: dload #9
    //   2065: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2068: new net/minecraft/resources/ResourceLocation
    //   2071: dup
    //   2072: ldc_w 'block.stone.break'
    //   2075: invokespecial <init> : (Ljava/lang/String;)V
    //   2078: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2083: checkcast net/minecraft/sounds/SoundEvent
    //   2086: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2089: ldc_w 4.0
    //   2092: ldc_w 0.5
    //   2095: iconst_0
    //   2096: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2099: aload_1
    //   2100: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2103: ldc 'cnt1'
    //   2105: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2108: ldc2_w 20.0
    //   2111: dcmpl
    //   2112: ifle -> 2882
    //   2115: aload_0
    //   2116: instanceof net/minecraft/server/level/ServerLevel
    //   2119: ifeq -> 2871
    //   2122: aload_0
    //   2123: checkcast net/minecraft/server/level/ServerLevel
    //   2126: astore #43
    //   2128: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.WOODEN_SPEAR_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2131: invokevirtual get : ()Ljava/lang/Object;
    //   2134: checkcast net/minecraft/world/entity/EntityType
    //   2137: aload #43
    //   2139: aconst_null
    //   2140: aconst_null
    //   2141: dload #5
    //   2143: dload #7
    //   2145: dload #9
    //   2147: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2150: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   2153: iconst_0
    //   2154: iconst_0
    //   2155: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   2158: astore #44
    //   2160: aload #44
    //   2162: ifnull -> 2871
    //   2165: aload #44
    //   2167: aload_0
    //   2168: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   2173: invokeinterface m_188501_ : ()F
    //   2178: ldc_w 360.0
    //   2181: fmul
    //   2182: invokevirtual m_146922_ : (F)V
    //   2185: aload_1
    //   2186: aload #44
    //   2188: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   2191: aload #44
    //   2193: astore #45
    //   2195: aload #45
    //   2197: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2200: invokevirtual m_5776_ : ()Z
    //   2203: ifne -> 2298
    //   2206: aload #45
    //   2208: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2211: ifnull -> 2298
    //   2214: aload #45
    //   2216: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2219: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2222: new net/minecraft/commands/CommandSourceStack
    //   2225: dup
    //   2226: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2229: aload #45
    //   2231: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2234: aload #45
    //   2236: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2239: aload #45
    //   2241: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2244: instanceof net/minecraft/server/level/ServerLevel
    //   2247: ifeq -> 2261
    //   2250: aload #45
    //   2252: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2255: checkcast net/minecraft/server/level/ServerLevel
    //   2258: goto -> 2262
    //   2261: aconst_null
    //   2262: iconst_4
    //   2263: aload #45
    //   2265: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2268: invokeinterface getString : ()Ljava/lang/String;
    //   2273: aload #45
    //   2275: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2278: aload #45
    //   2280: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2283: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2286: aload #45
    //   2288: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2291: ldc_w 'data merge entity @s {NoAI:1b}'
    //   2294: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2297: pop
    //   2298: aload #44
    //   2300: astore #45
    //   2302: aload #45
    //   2304: aload_1
    //   2305: invokevirtual m_146908_ : ()F
    //   2308: invokevirtual m_146922_ : (F)V
    //   2311: aload #45
    //   2313: ldc_w -90.0
    //   2316: invokevirtual m_146926_ : (F)V
    //   2319: aload #45
    //   2321: aload #45
    //   2323: invokevirtual m_146908_ : ()F
    //   2326: invokevirtual m_5618_ : (F)V
    //   2329: aload #45
    //   2331: aload #45
    //   2333: invokevirtual m_146908_ : ()F
    //   2336: invokevirtual m_5616_ : (F)V
    //   2339: aload #45
    //   2341: aload #45
    //   2343: invokevirtual m_146908_ : ()F
    //   2346: putfield f_19859_ : F
    //   2349: aload #45
    //   2351: aload #45
    //   2353: invokevirtual m_146909_ : ()F
    //   2356: putfield f_19860_ : F
    //   2359: aload #45
    //   2361: instanceof net/minecraft/world/entity/LivingEntity
    //   2364: ifeq -> 2394
    //   2367: aload #45
    //   2369: checkcast net/minecraft/world/entity/LivingEntity
    //   2372: astore #46
    //   2374: aload #46
    //   2376: aload #46
    //   2378: invokevirtual m_146908_ : ()F
    //   2381: putfield f_20884_ : F
    //   2384: aload #46
    //   2386: aload #46
    //   2388: invokevirtual m_146908_ : ()F
    //   2391: putfield f_20886_ : F
    //   2394: aload #44
    //   2396: instanceof net/minecraft/world/entity/LivingEntity
    //   2399: ifeq -> 2482
    //   2402: aload #44
    //   2404: checkcast net/minecraft/world/entity/LivingEntity
    //   2407: astore #45
    //   2409: aload #45
    //   2411: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2414: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2417: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2420: ifeq -> 2482
    //   2423: aload #45
    //   2425: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2428: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2431: aload #44
    //   2433: instanceof net/minecraft/world/entity/LivingEntity
    //   2436: ifeq -> 2474
    //   2439: aload #44
    //   2441: checkcast net/minecraft/world/entity/LivingEntity
    //   2444: astore #46
    //   2446: aload #46
    //   2448: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2451: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2454: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2457: ifeq -> 2474
    //   2460: aload #46
    //   2462: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2465: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2468: invokevirtual m_22115_ : ()D
    //   2471: goto -> 2475
    //   2474: dconst_0
    //   2475: ldc2_w 5.0
    //   2478: dmul
    //   2479: invokevirtual m_22100_ : (D)V
    //   2482: aload #44
    //   2484: instanceof net/minecraft/world/entity/LivingEntity
    //   2487: ifeq -> 2553
    //   2490: aload #44
    //   2492: checkcast net/minecraft/world/entity/LivingEntity
    //   2495: astore #45
    //   2497: aload #45
    //   2499: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2502: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2505: invokevirtual get : ()Ljava/lang/Object;
    //   2508: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2511: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2514: ifeq -> 2553
    //   2517: aload #45
    //   2519: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2522: invokevirtual get : ()Ljava/lang/Object;
    //   2525: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2528: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2531: ldc2_w 15.0
    //   2534: dconst_1
    //   2535: aload_1
    //   2536: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2539: ldc 'cnt6'
    //   2541: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2544: ldc2_w 0.1
    //   2547: dmul
    //   2548: dadd
    //   2549: dmul
    //   2550: invokevirtual m_22100_ : (D)V
    //   2553: aload #44
    //   2555: instanceof net/minecraft/world/entity/LivingEntity
    //   2558: ifeq -> 2599
    //   2561: aload #44
    //   2563: checkcast net/minecraft/world/entity/LivingEntity
    //   2566: astore #45
    //   2568: aload #45
    //   2570: aload #44
    //   2572: instanceof net/minecraft/world/entity/LivingEntity
    //   2575: ifeq -> 2593
    //   2578: aload #44
    //   2580: checkcast net/minecraft/world/entity/LivingEntity
    //   2583: astore #46
    //   2585: aload #46
    //   2587: invokevirtual m_21233_ : ()F
    //   2590: goto -> 2596
    //   2593: ldc_w -1.0
    //   2596: invokevirtual m_21153_ : (F)V
    //   2599: aload #44
    //   2601: instanceof net/minecraft/world/entity/LivingEntity
    //   2604: ifeq -> 2685
    //   2607: aload #44
    //   2609: checkcast net/minecraft/world/entity/LivingEntity
    //   2612: astore #45
    //   2614: aload #45
    //   2616: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2619: invokevirtual m_5776_ : ()Z
    //   2622: ifne -> 2685
    //   2625: aload #45
    //   2627: new net/minecraft/world/effect/MobEffectInstance
    //   2630: dup
    //   2631: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2634: ldc_w 2147483647
    //   2637: aload_1
    //   2638: instanceof net/minecraft/world/entity/LivingEntity
    //   2641: ifeq -> 2675
    //   2644: aload_1
    //   2645: checkcast net/minecraft/world/entity/LivingEntity
    //   2648: astore #46
    //   2650: aload #46
    //   2652: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2655: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2658: ifeq -> 2675
    //   2661: aload #46
    //   2663: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2666: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2669: invokevirtual m_19564_ : ()I
    //   2672: goto -> 2676
    //   2675: iconst_0
    //   2676: iconst_0
    //   2677: iconst_0
    //   2678: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2681: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2684: pop
    //   2685: aload #44
    //   2687: astore #45
    //   2689: aload #45
    //   2691: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2694: invokevirtual m_5776_ : ()Z
    //   2697: ifne -> 2792
    //   2700: aload #45
    //   2702: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2705: ifnull -> 2792
    //   2708: aload #45
    //   2710: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2713: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2716: new net/minecraft/commands/CommandSourceStack
    //   2719: dup
    //   2720: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2723: aload #45
    //   2725: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2728: aload #45
    //   2730: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2733: aload #45
    //   2735: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2738: instanceof net/minecraft/server/level/ServerLevel
    //   2741: ifeq -> 2755
    //   2744: aload #45
    //   2746: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2749: checkcast net/minecraft/server/level/ServerLevel
    //   2752: goto -> 2756
    //   2755: aconst_null
    //   2756: iconst_4
    //   2757: aload #45
    //   2759: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2762: invokeinterface getString : ()Ljava/lang/String;
    //   2767: aload #45
    //   2769: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2772: aload #45
    //   2774: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2777: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2780: aload #45
    //   2782: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2785: ldc_w 'data merge entity @s {NoAI:1b}'
    //   2788: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2791: pop
    //   2792: aload #44
    //   2794: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2797: ldc 'cnt6'
    //   2799: ldc2_w 8.0
    //   2802: aload_1
    //   2803: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2806: ldc 'cnt6'
    //   2808: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2811: dadd
    //   2812: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2815: aload #44
    //   2817: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2820: ldc_w 'x_power'
    //   2823: dconst_0
    //   2824: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2827: aload #44
    //   2829: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2832: ldc_w 'y_power'
    //   2835: dconst_1
    //   2836: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2839: aload #44
    //   2841: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2844: ldc_w 'z_power'
    //   2847: dconst_0
    //   2848: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2851: aload #44
    //   2853: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2856: ldc_w 'move'
    //   2859: dconst_0
    //   2860: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2863: aload #43
    //   2865: aload #44
    //   2867: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2870: pop
    //   2871: aload_1
    //   2872: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2875: ldc_w 'skill'
    //   2878: dconst_0
    //   2879: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2882: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #42	-> 0
    //   #43	-> 4
    //   #44	-> 5
    //   #45	-> 7
    //   #46	-> 9
    //   #47	-> 12
    //   #48	-> 15
    //   #49	-> 18
    //   #50	-> 21
    //   #51	-> 24
    //   #52	-> 27
    //   #53	-> 30
    //   #54	-> 33
    //   #55	-> 36
    //   #56	-> 39
    //   #57	-> 42
    //   #58	-> 45
    //   #59	-> 48
    //   #60	-> 51
    //   #61	-> 54
    //   #62	-> 57
    //   #63	-> 60
    //   #64	-> 63
    //   #65	-> 66
    //   #66	-> 69
    //   #67	-> 89
    //   #68	-> 103
    //   #69	-> 127
    //   #70	-> 162
    //   #71	-> 186
    //   #72	-> 207
    //   #73	-> 220
    //   #74	-> 230
    //   #75	-> 258
    //   #76	-> 294
    //   #77	-> 322
    //   #78	-> 338
    //   #79	-> 351
    //   #81	-> 382
    //   #82	-> 404
    //   #83	-> 420
    //   #84	-> 432
    //   #85	-> 445
    //   #86	-> 474
    //   #87	-> 487
    //   #88	-> 495
    //   #90	-> 538
    //   #94	-> 578
    //   #95	-> 591
    //   #97	-> 619
    //   #99	-> 626
    //   #100	-> 654
    //   #107	-> 673
    //   #108	-> 701
    //   #109	-> 712
    //   #110	-> 724
    //   #111	-> 760
    //   #112	-> 796
    //   #113	-> 830
    //   #114	-> 866
    //   #117	-> 877
    //   #118	-> 893
    //   #121	-> 904
    //   #122	-> 917
    //   #125	-> 939
    //   #126	-> 953
    //   #127	-> 973
    //   #128	-> 987
    //   #129	-> 1000
    //   #130	-> 1009
    //   #131	-> 1037
    //   #132	-> 1045
    //   #133	-> 1070
    //   #134	-> 1126
    //   #131	-> 1154
    //   #136	-> 1157
    //   #137	-> 1162
    //   #138	-> 1171
    //   #139	-> 1224
    //   #140	-> 1277
    //   #142	-> 1330
    //   #143	-> 1345
    //   #144	-> 1377
    //   #145	-> 1408
    //   #146	-> 1414
    //   #147	-> 1451
    //   #148	-> 1454
    //   #149	-> 1461
    //   #150	-> 1468
    //   #151	-> 1475
    //   #154	-> 1478
    //   #156	-> 1481
    //   #157	-> 1486
    //   #159	-> 1489
    //   #137	-> 1497
    //   #161	-> 1503
    //   #162	-> 1558
    //   #163	-> 1569
    //   #164	-> 1624
    //   #162	-> 1630
    //   #170	-> 1636
    //   #171	-> 1647
    //   #172	-> 1702
    //   #173	-> 1726
    //   #175	-> 1729
    //   #170	-> 1735
    //   #177	-> 1741
    //   #178	-> 1753
    //   #179	-> 1765
    //   #181	-> 1777
    //   #182	-> 1789
    //   #183	-> 1801
    //   #184	-> 1813
    //   #185	-> 1829
    //   #186	-> 1842
    //   #187	-> 1850
    //   #189	-> 1898
    //   #193	-> 1940
    //   #194	-> 1953
    //   #195	-> 1988
    //   #196	-> 2001
    //   #197	-> 2009
    //   #199	-> 2057
    //   #202	-> 2099
    //   #203	-> 2115
    //   #204	-> 2128
    //   #205	-> 2160
    //   #206	-> 2165
    //   #207	-> 2185
    //   #209	-> 2191
    //   #210	-> 2195
    //   #211	-> 2214
    //   #212	-> 2265
    //   #211	-> 2294
    //   #216	-> 2298
    //   #217	-> 2302
    //   #218	-> 2311
    //   #219	-> 2319
    //   #220	-> 2329
    //   #221	-> 2339
    //   #222	-> 2349
    //   #223	-> 2359
    //   #224	-> 2374
    //   #225	-> 2384
    //   #228	-> 2394
    //   #229	-> 2423
    //   #230	-> 2431
    //   #229	-> 2479
    //   #231	-> 2482
    //   #232	-> 2517
    //   #233	-> 2553
    //   #234	-> 2568
    //   #235	-> 2599
    //   #236	-> 2625
    //   #237	-> 2637
    //   #236	-> 2681
    //   #239	-> 2685
    //   #240	-> 2689
    //   #241	-> 2708
    //   #242	-> 2759
    //   #241	-> 2788
    //   #245	-> 2792
    //   #246	-> 2815
    //   #247	-> 2827
    //   #248	-> 2839
    //   #249	-> 2851
    //   #250	-> 2863
    //   #253	-> 2871
    //   #256	-> 2882
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   116	46	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   175	32	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   351	28	43	_level	Lnet/minecraft/server/level/ServerLevel;
    //   445	29	43	_level	Lnet/minecraft/server/level/ServerLevel;
    //   487	88	43	_level	Lnet/minecraft/world/level/Level;
    //   591	28	43	_level	Lnet/minecraft/server/level/ServerLevel;
    //   654	19	43	_setval	D
    //   686	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   737	8	44	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   773	8	45	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   809	8	46	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   843	8	47	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1000	9	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1022	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1058	8	44	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1083	8	45	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1108	8	44	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1139	8	44	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1408	70	47	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1345	136	44	_center	Lnet/minecraft/world/phys/Vec3;
    //   1377	104	45	_entfound	Ljava/util/List;
    //   1165	338	43	index0	I
    //   1561	75	43	index1	I
    //   1639	102	43	index2	I
    //   1842	98	43	_level	Lnet/minecraft/world/level/Level;
    //   1953	35	43	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2001	98	43	_level	Lnet/minecraft/world/level/Level;
    //   2195	103	45	_ent	Lnet/minecraft/world/entity/Entity;
    //   2374	20	46	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2302	92	45	_ent	Lnet/minecraft/world/entity/Entity;
    //   2446	28	46	_livingEntity95	Lnet/minecraft/world/entity/LivingEntity;
    //   2409	73	45	_livingEntity97	Lnet/minecraft/world/entity/LivingEntity;
    //   2497	56	45	_livingEntity100	Lnet/minecraft/world/entity/LivingEntity;
    //   2585	8	46	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2568	31	45	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2650	25	46	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2614	71	45	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2689	103	45	_ent	Lnet/minecraft/world/entity/Entity;
    //   2160	711	44	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   2128	743	43	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	2883	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2883	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2876	2	logic_a	Z
    //   9	2874	3	logic_b	Z
    //   12	2871	4	SUCCESS	Z
    //   15	2868	5	x_pos	D
    //   18	2865	7	y_pos	D
    //   21	2862	9	z_pos	D
    //   24	2859	11	yaw	D
    //   27	2856	13	picth	D
    //   30	2853	15	num1	D
    //   33	2850	17	range	D
    //   36	2847	19	num2	D
    //   39	2844	21	num3	D
    //   42	2841	23	x_target	D
    //   45	2838	25	y_target	D
    //   48	2835	27	z_target	D
    //   51	2832	29	x_power	D
    //   54	2829	31	y_power	D
    //   57	2826	33	z_power	D
    //   60	2823	35	distance	D
    //   63	2820	37	HP	D
    //   66	2817	39	cnt6	D
    //   69	2814	41	dis	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1377	104	45	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\HanamiSpear3Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */