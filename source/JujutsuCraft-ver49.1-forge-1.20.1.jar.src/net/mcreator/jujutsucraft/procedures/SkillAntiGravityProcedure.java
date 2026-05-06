package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillAntiGravityProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: dconst_0
    //   8: dstore_3
    //   9: dconst_0
    //   10: dstore #5
    //   12: dconst_0
    //   13: dstore #7
    //   15: dconst_0
    //   16: dstore #9
    //   18: dconst_0
    //   19: dstore #11
    //   21: dconst_0
    //   22: dstore #13
    //   24: dconst_0
    //   25: dstore #15
    //   27: dconst_0
    //   28: dstore #17
    //   30: aload_1
    //   31: instanceof net/minecraft/world/entity/LivingEntity
    //   34: ifeq -> 68
    //   37: aload_1
    //   38: checkcast net/minecraft/world/entity/LivingEntity
    //   41: astore #19
    //   43: aload #19
    //   45: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   48: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   51: ifeq -> 68
    //   54: aload #19
    //   56: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   59: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   62: invokevirtual m_19564_ : ()I
    //   65: goto -> 69
    //   68: iconst_0
    //   69: bipush #50
    //   71: invokestatic min : (II)I
    //   74: i2d
    //   75: dstore #5
    //   77: aload_1
    //   78: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   81: dstore #7
    //   83: dconst_1
    //   84: aload_1
    //   85: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   88: ldc 'cnt6'
    //   90: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   93: ldc2_w 0.1
    //   96: dmul
    //   97: dadd
    //   98: dstore_3
    //   99: aload_1
    //   100: invokevirtual m_20205_ : ()F
    //   103: f2d
    //   104: ldc2_w 3.0
    //   107: dload #7
    //   109: dmul
    //   110: dadd
    //   111: dstore #17
    //   113: aload_1
    //   114: invokevirtual m_20185_ : ()D
    //   117: dstore #9
    //   119: aload_1
    //   120: invokevirtual m_20186_ : ()D
    //   123: dstore #11
    //   125: aload_1
    //   126: invokevirtual m_20189_ : ()D
    //   129: dstore #13
    //   131: aload_1
    //   132: instanceof net/minecraft/world/entity/Mob
    //   135: ifeq -> 152
    //   138: aload_1
    //   139: checkcast net/minecraft/world/entity/Mob
    //   142: astore #19
    //   144: aload #19
    //   146: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   149: goto -> 153
    //   152: aconst_null
    //   153: instanceof net/minecraft/world/entity/LivingEntity
    //   156: ifeq -> 269
    //   159: aload_1
    //   160: instanceof net/minecraft/world/entity/Mob
    //   163: ifeq -> 180
    //   166: aload_1
    //   167: checkcast net/minecraft/world/entity/Mob
    //   170: astore #20
    //   172: aload #20
    //   174: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   177: goto -> 181
    //   180: aconst_null
    //   181: invokevirtual m_20185_ : ()D
    //   184: aload_1
    //   185: instanceof net/minecraft/world/entity/Mob
    //   188: ifeq -> 205
    //   191: aload_1
    //   192: checkcast net/minecraft/world/entity/Mob
    //   195: astore #21
    //   197: aload #21
    //   199: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   202: goto -> 206
    //   205: aconst_null
    //   206: invokevirtual m_20186_ : ()D
    //   209: aload_1
    //   210: instanceof net/minecraft/world/entity/Mob
    //   213: ifeq -> 230
    //   216: aload_1
    //   217: checkcast net/minecraft/world/entity/Mob
    //   220: astore #20
    //   222: aload #20
    //   224: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   227: goto -> 231
    //   230: aconst_null
    //   231: invokevirtual m_20206_ : ()F
    //   234: f2d
    //   235: ldc2_w 0.5
    //   238: dmul
    //   239: dadd
    //   240: aload_1
    //   241: instanceof net/minecraft/world/entity/Mob
    //   244: ifeq -> 261
    //   247: aload_1
    //   248: checkcast net/minecraft/world/entity/Mob
    //   251: astore #20
    //   253: aload #20
    //   255: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   258: goto -> 262
    //   261: aconst_null
    //   262: invokevirtual m_20189_ : ()D
    //   265: aload_1
    //   266: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   269: aload_1
    //   270: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   273: ldc 'cnt1'
    //   275: aload_1
    //   276: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   279: ldc 'cnt1'
    //   281: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   284: dconst_1
    //   285: dadd
    //   286: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   289: aload_1
    //   290: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   293: ldc 'cnt2'
    //   295: aload_1
    //   296: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   299: ldc 'cnt2'
    //   301: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   304: dconst_1
    //   305: dadd
    //   306: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   309: aload_1
    //   310: instanceof net/minecraft/world/entity/LivingEntity
    //   313: ifeq -> 368
    //   316: aload_1
    //   317: checkcast net/minecraft/world/entity/LivingEntity
    //   320: astore #19
    //   322: aload #19
    //   324: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   327: invokevirtual m_5776_ : ()Z
    //   330: ifne -> 368
    //   333: aload #19
    //   335: new net/minecraft/world/effect/MobEffectInstance
    //   338: dup
    //   339: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   342: invokevirtual get : ()Ljava/lang/Object;
    //   345: checkcast net/minecraft/world/effect/MobEffect
    //   348: aload_1
    //   349: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   352: ldc 'COOLDOWN_TICKS'
    //   354: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   357: d2i
    //   358: iconst_0
    //   359: iconst_0
    //   360: iconst_0
    //   361: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   364: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   367: pop
    //   368: aload_1
    //   369: new net/minecraft/world/phys/Vec3
    //   372: dup
    //   373: dconst_0
    //   374: aload_1
    //   375: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   378: invokevirtual m_7098_ : ()D
    //   381: dconst_0
    //   382: invokestatic min : (DD)D
    //   385: dconst_0
    //   386: invokespecial <init> : (DDD)V
    //   389: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   392: aload_1
    //   393: instanceof net/minecraft/world/entity/LivingEntity
    //   396: ifeq -> 438
    //   399: aload_1
    //   400: checkcast net/minecraft/world/entity/LivingEntity
    //   403: astore #19
    //   405: aload #19
    //   407: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   410: invokevirtual m_5776_ : ()Z
    //   413: ifne -> 438
    //   416: aload #19
    //   418: new net/minecraft/world/effect/MobEffectInstance
    //   421: dup
    //   422: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   425: bipush #10
    //   427: bipush #9
    //   429: iconst_0
    //   430: iconst_0
    //   431: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   434: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   437: pop
    //   438: aload_1
    //   439: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   442: ldc 'cnt1'
    //   444: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   447: dconst_1
    //   448: dcmpl
    //   449: ifne -> 605
    //   452: aload_0
    //   453: instanceof net/minecraft/world/level/Level
    //   456: ifeq -> 553
    //   459: aload_0
    //   460: checkcast net/minecraft/world/level/Level
    //   463: astore #19
    //   465: aload #19
    //   467: invokevirtual m_5776_ : ()Z
    //   470: ifne -> 516
    //   473: aload #19
    //   475: aconst_null
    //   476: dload #9
    //   478: dload #11
    //   480: dload #13
    //   482: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   485: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   488: new net/minecraft/resources/ResourceLocation
    //   491: dup
    //   492: ldc 'jujutsucraft:gravity'
    //   494: invokespecial <init> : (Ljava/lang/String;)V
    //   497: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   502: checkcast net/minecraft/sounds/SoundEvent
    //   505: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   508: fconst_1
    //   509: fconst_2
    //   510: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   513: goto -> 553
    //   516: aload #19
    //   518: dload #9
    //   520: dload #11
    //   522: dload #13
    //   524: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   527: new net/minecraft/resources/ResourceLocation
    //   530: dup
    //   531: ldc 'jujutsucraft:gravity'
    //   533: invokespecial <init> : (Ljava/lang/String;)V
    //   536: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   541: checkcast net/minecraft/sounds/SoundEvent
    //   544: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   547: fconst_1
    //   548: fconst_2
    //   549: iconst_0
    //   550: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   553: aload_0
    //   554: instanceof net/minecraft/server/level/ServerLevel
    //   557: ifeq -> 605
    //   560: aload_0
    //   561: checkcast net/minecraft/server/level/ServerLevel
    //   564: astore #19
    //   566: aload #19
    //   568: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   571: dload #9
    //   573: dload #11
    //   575: dload #13
    //   577: ldc2_w 20.0
    //   580: dload_3
    //   581: dmul
    //   582: d2i
    //   583: dload #7
    //   585: ldc2_w 2.5
    //   588: dmul
    //   589: ldc2_w 0.1
    //   592: dload #7
    //   594: ldc2_w 2.5
    //   597: dmul
    //   598: ldc2_w 0.6
    //   601: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   604: pop
    //   605: aload_1
    //   606: instanceof net/minecraft/world/entity/Mob
    //   609: ifeq -> 626
    //   612: aload_1
    //   613: checkcast net/minecraft/world/entity/Mob
    //   616: astore #19
    //   618: aload #19
    //   620: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   623: goto -> 627
    //   626: aconst_null
    //   627: instanceof net/minecraft/world/entity/LivingEntity
    //   630: ifeq -> 669
    //   633: aload_1
    //   634: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   637: ldc 'PRESS_Z'
    //   639: iconst_1
    //   640: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   643: aload_0
    //   644: aload_1
    //   645: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   648: dstore #17
    //   650: dload #17
    //   652: ldc2_w 10.0
    //   655: dcmpl
    //   656: ifle -> 669
    //   659: aload_1
    //   660: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   663: ldc 'PRESS_Z'
    //   665: iconst_0
    //   666: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   669: aload_1
    //   670: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   673: ldc 'PRESS_Z'
    //   675: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   678: ifeq -> 705
    //   681: aload_1
    //   682: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   685: ldc 'cnt1'
    //   687: aload_1
    //   688: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   691: ldc 'cnt1'
    //   693: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   696: ldc2_w 20.0
    //   699: invokestatic min : (DD)D
    //   702: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   705: aload_1
    //   706: instanceof net/minecraft/world/entity/player/Player
    //   709: ifeq -> 761
    //   712: aload_1
    //   713: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   716: aconst_null
    //   717: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   720: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   723: dup
    //   724: invokespecial <init> : ()V
    //   727: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   730: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   733: getfield PlayerCursePowerChange : D
    //   736: ldc2_w 2.0
    //   739: dsub
    //   740: dstore #19
    //   742: aload_1
    //   743: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   746: aconst_null
    //   747: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   750: dload #19
    //   752: aload_1
    //   753: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   758: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   761: aload_1
    //   762: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   765: ldc_w 'x_knockback'
    //   768: dconst_0
    //   769: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   772: aload_1
    //   773: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   776: ldc_w 'y_knockback'
    //   779: ldc2_w 0.75
    //   782: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   785: aload_1
    //   786: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   789: ldc_w 'z_knockback'
    //   792: dconst_0
    //   793: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   796: dload #11
    //   798: ldc_w 6.0
    //   801: aload_1
    //   802: invokevirtual m_20205_ : ()F
    //   805: fadd
    //   806: f2d
    //   807: dload #7
    //   809: dmul
    //   810: ldc2_w 1.5
    //   813: dmul
    //   814: dadd
    //   815: dstore #11
    //   817: iconst_0
    //   818: istore #19
    //   820: iload #19
    //   822: bipush #6
    //   824: if_icmpge -> 952
    //   827: aload_1
    //   828: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   831: ldc_w 'Damage'
    //   834: ldc2_w 3.0
    //   837: dload_3
    //   838: dmul
    //   839: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   842: aload_1
    //   843: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   846: ldc_w 'knockback'
    //   849: ldc2_w 0.001
    //   852: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   855: aload_1
    //   856: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   859: ldc_w 'Range'
    //   862: ldc_w 6.0
    //   865: aload_1
    //   866: invokevirtual m_20205_ : ()F
    //   869: fadd
    //   870: f2d
    //   871: dload #7
    //   873: dmul
    //   874: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   877: aload_1
    //   878: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   881: ldc_w 'effect'
    //   884: ldc2_w 17.0
    //   887: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   890: aload_0
    //   891: dload #9
    //   893: dload #11
    //   895: dload #13
    //   897: aload_1
    //   898: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   901: aload_1
    //   902: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   905: ldc_w 'effect'
    //   908: ldc2_w -1.0
    //   911: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   914: aload_0
    //   915: dload #9
    //   917: dload #11
    //   919: dload #13
    //   921: aload_1
    //   922: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   925: dload #11
    //   927: ldc_w 6.0
    //   930: aload_1
    //   931: invokevirtual m_20205_ : ()F
    //   934: fadd
    //   935: f2d
    //   936: dload #7
    //   938: dmul
    //   939: ldc2_w 0.5
    //   942: dmul
    //   943: dsub
    //   944: dstore #11
    //   946: iinc #19, 1
    //   949: goto -> 820
    //   952: aload_0
    //   953: dload #9
    //   955: dload #11
    //   957: dload #13
    //   959: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   962: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   967: invokevirtual m_60815_ : ()Z
    //   970: ifeq -> 1028
    //   973: aload_0
    //   974: instanceof net/minecraft/server/level/ServerLevel
    //   977: ifeq -> 1028
    //   980: aload_0
    //   981: checkcast net/minecraft/server/level/ServerLevel
    //   984: astore #19
    //   986: aload #19
    //   988: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   991: dload #9
    //   993: dload #11
    //   995: dload #13
    //   997: ldc2_w 12.0
    //   1000: dload_3
    //   1001: dmul
    //   1002: d2i
    //   1003: dload #7
    //   1005: ldc2_w 2.5
    //   1008: dmul
    //   1009: dload #7
    //   1011: dconst_0
    //   1012: dmul
    //   1013: dload #7
    //   1015: ldc2_w 2.5
    //   1018: dmul
    //   1019: ldc2_w 0.2
    //   1022: dload_3
    //   1023: dmul
    //   1024: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1027: pop
    //   1028: aload_1
    //   1029: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1032: ldc_w 'x_knockback'
    //   1035: dconst_0
    //   1036: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1039: aload_1
    //   1040: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1043: ldc_w 'y_knockback'
    //   1046: dconst_0
    //   1047: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1050: aload_1
    //   1051: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1054: ldc_w 'z_knockback'
    //   1057: dconst_0
    //   1058: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1061: aload_1
    //   1062: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1065: ldc_w 'Damage'
    //   1068: ldc2_w 9.0
    //   1071: dload_3
    //   1072: dmul
    //   1073: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1076: aload_1
    //   1077: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1080: aload_1
    //   1081: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1084: ldc 'cnt2'
    //   1086: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1089: ldc2_w 120.0
    //   1092: dcmpl
    //   1093: ifgt -> 1112
    //   1096: aload_1
    //   1097: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1100: ldc 'cnt1'
    //   1102: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1105: ldc2_w 20.0
    //   1108: dcmpl
    //   1109: ifle -> 1123
    //   1112: aload_1
    //   1113: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1116: ldc_w 'skill'
    //   1119: dconst_0
    //   1120: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1123: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #25	-> 0
    //   #26	-> 4
    //   #27	-> 5
    //   #28	-> 7
    //   #29	-> 9
    //   #30	-> 12
    //   #31	-> 15
    //   #32	-> 18
    //   #33	-> 21
    //   #34	-> 24
    //   #35	-> 27
    //   #36	-> 30
    //   #37	-> 77
    //   #38	-> 83
    //   #39	-> 99
    //   #40	-> 113
    //   #41	-> 119
    //   #42	-> 125
    //   #43	-> 131
    //   #44	-> 159
    //   #45	-> 184
    //   #46	-> 240
    //   #44	-> 266
    //   #48	-> 269
    //   #49	-> 289
    //   #50	-> 309
    //   #51	-> 333
    //   #52	-> 368
    //   #53	-> 392
    //   #54	-> 416
    //   #55	-> 438
    //   #56	-> 452
    //   #57	-> 465
    //   #58	-> 473
    //   #60	-> 516
    //   #63	-> 553
    //   #64	-> 566
    //   #66	-> 605
    //   #67	-> 633
    //   #68	-> 643
    //   #69	-> 650
    //   #70	-> 659
    //   #73	-> 669
    //   #74	-> 681
    //   #76	-> 705
    //   #78	-> 712
    //   #79	-> 742
    //   #85	-> 761
    //   #86	-> 772
    //   #87	-> 785
    //   #88	-> 796
    //   #89	-> 817
    //   #90	-> 827
    //   #91	-> 842
    //   #92	-> 855
    //   #93	-> 877
    //   #94	-> 890
    //   #95	-> 901
    //   #96	-> 914
    //   #97	-> 925
    //   #89	-> 946
    //   #99	-> 952
    //   #100	-> 973
    //   #101	-> 986
    //   #103	-> 1028
    //   #104	-> 1039
    //   #105	-> 1050
    //   #106	-> 1061
    //   #107	-> 1076
    //   #108	-> 1080
    //   #109	-> 1112
    //   #111	-> 1123
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   43	25	19	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   144	8	19	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   172	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   197	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   222	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   253	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   322	46	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   405	33	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   465	88	19	_level	Lnet/minecraft/world/level/Level;
    //   566	39	19	_level	Lnet/minecraft/server/level/ServerLevel;
    //   618	8	19	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   742	19	19	_setval	D
    //   820	132	19	index0	I
    //   986	42	19	_level	Lnet/minecraft/server/level/ServerLevel;
    //   0	1124	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1124	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1117	2	logic_a	Z
    //   9	1115	3	CNT6	D
    //   12	1112	5	strength	D
    //   15	1109	7	range	D
    //   18	1106	9	x_pos	D
    //   21	1103	11	y_pos	D
    //   24	1100	13	z_pos	D
    //   27	1097	15	yaw	D
    //   30	1094	17	dis	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillAntiGravityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */