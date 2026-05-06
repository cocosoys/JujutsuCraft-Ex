package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillWiFiProcedure {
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
    //   30: aload #7
    //   32: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   35: ldc 'cnt1'
    //   37: aload #7
    //   39: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   42: ldc 'cnt1'
    //   44: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   47: dconst_1
    //   48: dadd
    //   49: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   52: aload #7
    //   54: instanceof net/minecraft/world/entity/LivingEntity
    //   57: ifeq -> 99
    //   60: aload #7
    //   62: checkcast net/minecraft/world/entity/LivingEntity
    //   65: astore #23
    //   67: aload #23
    //   69: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   72: invokevirtual m_5776_ : ()Z
    //   75: ifne -> 99
    //   78: aload #23
    //   80: new net/minecraft/world/effect/MobEffectInstance
    //   83: dup
    //   84: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   87: bipush #10
    //   89: iconst_5
    //   90: iconst_0
    //   91: iconst_0
    //   92: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   95: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   98: pop
    //   99: aload #7
    //   101: invokevirtual m_20185_ : ()D
    //   104: dstore #9
    //   106: aload #7
    //   108: invokevirtual m_20186_ : ()D
    //   111: aload #7
    //   113: invokevirtual m_20206_ : ()F
    //   116: f2d
    //   117: ldc2_w 0.5
    //   120: dmul
    //   121: dadd
    //   122: dstore #11
    //   124: aload #7
    //   126: invokevirtual m_20189_ : ()D
    //   129: dstore #13
    //   131: dconst_1
    //   132: aload #7
    //   134: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   137: ldc 'cnt6'
    //   139: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   142: ldc2_w 0.1
    //   145: dmul
    //   146: dadd
    //   147: dstore #19
    //   149: aload #7
    //   151: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   154: ldc 'cnt1'
    //   156: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   159: ldc2_w 10.0
    //   162: dcmpg
    //   163: ifge -> 1338
    //   166: aload #7
    //   168: instanceof net/minecraft/world/entity/LivingEntity
    //   171: ifeq -> 228
    //   174: aload #7
    //   176: checkcast net/minecraft/world/entity/LivingEntity
    //   179: astore #23
    //   181: aload #23
    //   183: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   186: invokevirtual m_5776_ : ()Z
    //   189: ifne -> 228
    //   192: aload #23
    //   194: new net/minecraft/world/effect/MobEffectInstance
    //   197: dup
    //   198: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   201: invokevirtual get : ()Ljava/lang/Object;
    //   204: checkcast net/minecraft/world/effect/MobEffect
    //   207: aload #7
    //   209: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   212: ldc 'COOLDOWN_TICKS'
    //   214: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   217: d2i
    //   218: iconst_0
    //   219: iconst_0
    //   220: iconst_0
    //   221: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   224: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   227: pop
    //   228: aload #7
    //   230: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   233: ldc 'cnt6'
    //   235: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   238: ldc2_w 5.0
    //   241: dcmpl
    //   242: iflt -> 295
    //   245: aload_0
    //   246: instanceof net/minecraft/server/level/ServerLevel
    //   249: ifeq -> 292
    //   252: aload_0
    //   253: checkcast net/minecraft/server/level/ServerLevel
    //   256: astore #23
    //   258: aload #23
    //   260: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   263: dload #9
    //   265: dload #11
    //   267: dload #13
    //   269: ldc2_w 5.0
    //   272: dload #19
    //   274: dadd
    //   275: d2i
    //   276: ldc2_w 0.5
    //   279: ldc2_w 0.5
    //   282: ldc2_w 0.5
    //   285: ldc2_w 0.05
    //   288: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   291: pop
    //   292: goto -> 342
    //   295: aload_0
    //   296: instanceof net/minecraft/server/level/ServerLevel
    //   299: ifeq -> 342
    //   302: aload_0
    //   303: checkcast net/minecraft/server/level/ServerLevel
    //   306: astore #23
    //   308: aload #23
    //   310: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   313: dload #9
    //   315: dload #11
    //   317: dload #13
    //   319: ldc2_w 5.0
    //   322: dload #19
    //   324: dmul
    //   325: d2i
    //   326: ldc2_w 0.5
    //   329: ldc2_w 0.5
    //   332: ldc2_w 0.5
    //   335: ldc2_w 0.05
    //   338: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   341: pop
    //   342: aload #7
    //   344: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   347: ldc 'cnt1'
    //   349: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   352: ldc2_w 8.0
    //   355: dcmpl
    //   356: iflt -> 805
    //   359: aload #7
    //   361: instanceof net/minecraft/world/entity/Mob
    //   364: ifeq -> 382
    //   367: aload #7
    //   369: checkcast net/minecraft/world/entity/Mob
    //   372: astore #23
    //   374: aload #23
    //   376: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   379: goto -> 383
    //   382: aconst_null
    //   383: instanceof net/minecraft/world/entity/LivingEntity
    //   386: ifeq -> 597
    //   389: aload #7
    //   391: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   394: ldc 'PRESS_Z'
    //   396: iconst_0
    //   397: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   400: aload #7
    //   402: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   405: ldc2_w 8.0
    //   408: dcmpl
    //   409: ifle -> 569
    //   412: aload #7
    //   414: instanceof net/minecraft/world/entity/Mob
    //   417: ifeq -> 435
    //   420: aload #7
    //   422: checkcast net/minecraft/world/entity/Mob
    //   425: astore #24
    //   427: aload #24
    //   429: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   432: goto -> 436
    //   435: aconst_null
    //   436: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   439: ldc 'skill'
    //   441: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   444: dconst_0
    //   445: dcmpl
    //   446: ifeq -> 558
    //   449: aload #7
    //   451: instanceof net/minecraft/world/entity/Mob
    //   454: ifeq -> 472
    //   457: aload #7
    //   459: checkcast net/minecraft/world/entity/Mob
    //   462: astore #25
    //   464: aload #25
    //   466: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   469: goto -> 473
    //   472: aconst_null
    //   473: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   476: ldc 'skill'
    //   478: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   481: dconst_0
    //   482: dcmpl
    //   483: ifeq -> 521
    //   486: aload #7
    //   488: instanceof net/minecraft/world/entity/Mob
    //   491: ifeq -> 509
    //   494: aload #7
    //   496: checkcast net/minecraft/world/entity/Mob
    //   499: astore #26
    //   501: aload #26
    //   503: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   506: goto -> 510
    //   509: aconst_null
    //   510: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   513: ldc 'attack'
    //   515: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   518: ifne -> 558
    //   521: aload #7
    //   523: instanceof net/minecraft/world/entity/Mob
    //   526: ifeq -> 544
    //   529: aload #7
    //   531: checkcast net/minecraft/world/entity/Mob
    //   534: astore #27
    //   536: aload #27
    //   538: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   541: goto -> 545
    //   544: aconst_null
    //   545: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   548: ldc 'Damage'
    //   550: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   553: dconst_0
    //   554: dcmpl
    //   555: ifne -> 569
    //   558: aload #7
    //   560: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   563: ldc 'PRESS_Z'
    //   565: iconst_1
    //   566: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   569: aload #7
    //   571: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   574: ldc 'cnt6'
    //   576: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   579: ldc2_w 5.0
    //   582: dcmpl
    //   583: iflt -> 597
    //   586: aload #7
    //   588: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   591: ldc 'PRESS_Z'
    //   593: iconst_0
    //   594: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   597: aload #7
    //   599: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   602: ldc 'PRESS_Z'
    //   604: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   607: ifeq -> 805
    //   610: aload #7
    //   612: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   615: ldc 'cnt1'
    //   617: aload #7
    //   619: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   622: ldc 'cnt1'
    //   624: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   627: ldc2_w 8.0
    //   630: invokestatic min : (DD)D
    //   633: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   636: aload #7
    //   638: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   641: ldc 'cnt6'
    //   643: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   646: ldc2_w 5.0
    //   649: dcmpl
    //   650: ifle -> 707
    //   653: aload_0
    //   654: instanceof net/minecraft/world/level/Level
    //   657: ifeq -> 691
    //   660: aload_0
    //   661: checkcast net/minecraft/world/level/Level
    //   664: astore #23
    //   666: aload #23
    //   668: invokevirtual m_5776_ : ()Z
    //   671: ifne -> 691
    //   674: aload #23
    //   676: aconst_null
    //   677: dload #9
    //   679: dload #11
    //   681: dload #13
    //   683: fconst_0
    //   684: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   687: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   690: pop
    //   691: aload #7
    //   693: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   696: ldc 'cnt6'
    //   698: ldc2_w 5.0
    //   701: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   704: goto -> 805
    //   707: aload #7
    //   709: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   712: ldc 'cnt6'
    //   714: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   717: ldc2_w 5.0
    //   720: dcmpl
    //   721: ifne -> 740
    //   724: aload #7
    //   726: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   729: ldc 'cnt6'
    //   731: ldc2_w 5.0
    //   734: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   737: goto -> 805
    //   740: aload #7
    //   742: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   745: ldc 'cnt6'
    //   747: aload #7
    //   749: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   752: ldc 'cnt6'
    //   754: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   757: ldc2_w 0.1
    //   760: dadd
    //   761: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   764: aload #7
    //   766: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   769: ldc 'cnt6'
    //   771: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   774: ldc2_w 5.0
    //   777: dcmpl
    //   778: ifne -> 805
    //   781: aload #7
    //   783: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   786: ldc 'cnt6'
    //   788: aload #7
    //   790: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   793: ldc 'cnt6'
    //   795: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   798: ldc2_w 0.01
    //   801: dadd
    //   802: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   805: aload #7
    //   807: instanceof net/minecraft/world/entity/Mob
    //   810: ifeq -> 828
    //   813: aload #7
    //   815: checkcast net/minecraft/world/entity/Mob
    //   818: astore #23
    //   820: aload #23
    //   822: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   825: goto -> 829
    //   828: aconst_null
    //   829: instanceof net/minecraft/world/entity/LivingEntity
    //   832: ifeq -> 3206
    //   835: aload #7
    //   837: instanceof net/minecraft/world/entity/Mob
    //   840: ifeq -> 858
    //   843: aload #7
    //   845: checkcast net/minecraft/world/entity/Mob
    //   848: astore #24
    //   850: aload #24
    //   852: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   855: goto -> 859
    //   858: aconst_null
    //   859: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   862: new net/minecraft/world/level/ClipContext
    //   865: dup
    //   866: aload #7
    //   868: instanceof net/minecraft/world/entity/Mob
    //   871: ifeq -> 889
    //   874: aload #7
    //   876: checkcast net/minecraft/world/entity/Mob
    //   879: astore #24
    //   881: aload #24
    //   883: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   886: goto -> 890
    //   889: aconst_null
    //   890: fconst_1
    //   891: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   894: aload #7
    //   896: instanceof net/minecraft/world/entity/Mob
    //   899: ifeq -> 917
    //   902: aload #7
    //   904: checkcast net/minecraft/world/entity/Mob
    //   907: astore #24
    //   909: aload #24
    //   911: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   914: goto -> 918
    //   917: aconst_null
    //   918: fconst_1
    //   919: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   922: aload #7
    //   924: instanceof net/minecraft/world/entity/Mob
    //   927: ifeq -> 945
    //   930: aload #7
    //   932: checkcast net/minecraft/world/entity/Mob
    //   935: astore #24
    //   937: aload #24
    //   939: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   942: goto -> 946
    //   945: aconst_null
    //   946: fconst_1
    //   947: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   950: dconst_0
    //   951: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   954: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   957: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   960: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   963: aload #7
    //   965: instanceof net/minecraft/world/entity/Mob
    //   968: ifeq -> 986
    //   971: aload #7
    //   973: checkcast net/minecraft/world/entity/Mob
    //   976: astore #24
    //   978: aload #24
    //   980: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   983: goto -> 987
    //   986: aconst_null
    //   987: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   990: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   993: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   996: invokevirtual m_123341_ : ()I
    //   999: i2d
    //   1000: aload #7
    //   1002: instanceof net/minecraft/world/entity/Mob
    //   1005: ifeq -> 1023
    //   1008: aload #7
    //   1010: checkcast net/minecraft/world/entity/Mob
    //   1013: astore #24
    //   1015: aload #24
    //   1017: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1020: goto -> 1024
    //   1023: aconst_null
    //   1024: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1027: new net/minecraft/world/level/ClipContext
    //   1030: dup
    //   1031: aload #7
    //   1033: instanceof net/minecraft/world/entity/Mob
    //   1036: ifeq -> 1054
    //   1039: aload #7
    //   1041: checkcast net/minecraft/world/entity/Mob
    //   1044: astore #24
    //   1046: aload #24
    //   1048: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1051: goto -> 1055
    //   1054: aconst_null
    //   1055: fconst_1
    //   1056: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1059: aload #7
    //   1061: instanceof net/minecraft/world/entity/Mob
    //   1064: ifeq -> 1082
    //   1067: aload #7
    //   1069: checkcast net/minecraft/world/entity/Mob
    //   1072: astore #24
    //   1074: aload #24
    //   1076: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1079: goto -> 1083
    //   1082: aconst_null
    //   1083: fconst_1
    //   1084: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1087: aload #7
    //   1089: instanceof net/minecraft/world/entity/Mob
    //   1092: ifeq -> 1110
    //   1095: aload #7
    //   1097: checkcast net/minecraft/world/entity/Mob
    //   1100: astore #24
    //   1102: aload #24
    //   1104: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1107: goto -> 1111
    //   1110: aconst_null
    //   1111: fconst_1
    //   1112: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1115: dconst_0
    //   1116: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1119: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1122: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1125: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1128: aload #7
    //   1130: instanceof net/minecraft/world/entity/Mob
    //   1133: ifeq -> 1151
    //   1136: aload #7
    //   1138: checkcast net/minecraft/world/entity/Mob
    //   1141: astore #24
    //   1143: aload #24
    //   1145: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1148: goto -> 1152
    //   1151: aconst_null
    //   1152: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1155: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1158: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1161: invokevirtual m_123342_ : ()I
    //   1164: i2d
    //   1165: aload #7
    //   1167: instanceof net/minecraft/world/entity/Mob
    //   1170: ifeq -> 1188
    //   1173: aload #7
    //   1175: checkcast net/minecraft/world/entity/Mob
    //   1178: astore #24
    //   1180: aload #24
    //   1182: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1185: goto -> 1189
    //   1188: aconst_null
    //   1189: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1192: new net/minecraft/world/level/ClipContext
    //   1195: dup
    //   1196: aload #7
    //   1198: instanceof net/minecraft/world/entity/Mob
    //   1201: ifeq -> 1219
    //   1204: aload #7
    //   1206: checkcast net/minecraft/world/entity/Mob
    //   1209: astore #24
    //   1211: aload #24
    //   1213: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1216: goto -> 1220
    //   1219: aconst_null
    //   1220: fconst_1
    //   1221: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1224: aload #7
    //   1226: instanceof net/minecraft/world/entity/Mob
    //   1229: ifeq -> 1247
    //   1232: aload #7
    //   1234: checkcast net/minecraft/world/entity/Mob
    //   1237: astore #24
    //   1239: aload #24
    //   1241: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1244: goto -> 1248
    //   1247: aconst_null
    //   1248: fconst_1
    //   1249: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1252: aload #7
    //   1254: instanceof net/minecraft/world/entity/Mob
    //   1257: ifeq -> 1275
    //   1260: aload #7
    //   1262: checkcast net/minecraft/world/entity/Mob
    //   1265: astore #24
    //   1267: aload #24
    //   1269: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1272: goto -> 1276
    //   1275: aconst_null
    //   1276: fconst_1
    //   1277: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1280: dconst_0
    //   1281: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1284: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1287: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1290: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1293: aload #7
    //   1295: instanceof net/minecraft/world/entity/Mob
    //   1298: ifeq -> 1316
    //   1301: aload #7
    //   1303: checkcast net/minecraft/world/entity/Mob
    //   1306: astore #24
    //   1308: aload #24
    //   1310: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1313: goto -> 1317
    //   1316: aconst_null
    //   1317: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1320: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1323: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1326: invokevirtual m_123343_ : ()I
    //   1329: i2d
    //   1330: aload #7
    //   1332: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1335: goto -> 3206
    //   1338: aload #7
    //   1340: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1343: ldc 'cnt2'
    //   1345: aload #7
    //   1347: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1350: ldc 'cnt2'
    //   1352: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1355: dconst_1
    //   1356: dadd
    //   1357: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1360: aload #7
    //   1362: instanceof net/minecraft/world/entity/LivingEntity
    //   1365: ifeq -> 1408
    //   1368: aload #7
    //   1370: checkcast net/minecraft/world/entity/LivingEntity
    //   1373: astore #23
    //   1375: aload #23
    //   1377: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1380: invokevirtual m_5776_ : ()Z
    //   1383: ifne -> 1408
    //   1386: aload #23
    //   1388: new net/minecraft/world/effect/MobEffectInstance
    //   1391: dup
    //   1392: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1395: bipush #10
    //   1397: bipush #9
    //   1399: iconst_0
    //   1400: iconst_0
    //   1401: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1404: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1407: pop
    //   1408: aload #7
    //   1410: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1413: ldc 'cnt3'
    //   1415: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1418: dconst_0
    //   1419: dcmpl
    //   1420: ifne -> 3079
    //   1423: aload #7
    //   1425: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1428: ldc 'cnt3'
    //   1430: dconst_1
    //   1431: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1434: aload #7
    //   1436: instanceof net/minecraft/world/entity/LivingEntity
    //   1439: ifeq -> 1458
    //   1442: aload #7
    //   1444: checkcast net/minecraft/world/entity/LivingEntity
    //   1447: astore #23
    //   1449: aload #23
    //   1451: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1454: iconst_1
    //   1455: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1458: aload #7
    //   1460: invokevirtual m_146908_ : ()F
    //   1463: f2d
    //   1464: dstore #15
    //   1466: aload #7
    //   1468: invokevirtual m_146909_ : ()F
    //   1471: f2d
    //   1472: dstore #17
    //   1474: aload #7
    //   1476: astore #23
    //   1478: aload #23
    //   1480: dload #15
    //   1482: d2f
    //   1483: invokevirtual m_146922_ : (F)V
    //   1486: aload #23
    //   1488: fconst_0
    //   1489: invokevirtual m_146926_ : (F)V
    //   1492: aload #23
    //   1494: aload #23
    //   1496: invokevirtual m_146908_ : ()F
    //   1499: invokevirtual m_5618_ : (F)V
    //   1502: aload #23
    //   1504: aload #23
    //   1506: invokevirtual m_146908_ : ()F
    //   1509: invokevirtual m_5616_ : (F)V
    //   1512: aload #23
    //   1514: aload #23
    //   1516: invokevirtual m_146908_ : ()F
    //   1519: putfield f_19859_ : F
    //   1522: aload #23
    //   1524: aload #23
    //   1526: invokevirtual m_146909_ : ()F
    //   1529: putfield f_19860_ : F
    //   1532: aload #23
    //   1534: instanceof net/minecraft/world/entity/LivingEntity
    //   1537: ifeq -> 1567
    //   1540: aload #23
    //   1542: checkcast net/minecraft/world/entity/LivingEntity
    //   1545: astore #24
    //   1547: aload #24
    //   1549: aload #24
    //   1551: invokevirtual m_146908_ : ()F
    //   1554: putfield f_20884_ : F
    //   1557: aload #24
    //   1559: aload #24
    //   1561: invokevirtual m_146908_ : ()F
    //   1564: putfield f_20886_ : F
    //   1567: aload #7
    //   1569: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1572: new net/minecraft/world/level/ClipContext
    //   1575: dup
    //   1576: aload #7
    //   1578: fconst_1
    //   1579: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1582: aload #7
    //   1584: fconst_1
    //   1585: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1588: aload #7
    //   1590: fconst_1
    //   1591: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1594: ldc2_w -4.0
    //   1597: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1600: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1603: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1606: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1609: aload #7
    //   1611: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1614: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1617: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1620: invokevirtual m_123341_ : ()I
    //   1623: i2d
    //   1624: dstore #9
    //   1626: aload #7
    //   1628: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1631: new net/minecraft/world/level/ClipContext
    //   1634: dup
    //   1635: aload #7
    //   1637: fconst_1
    //   1638: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1641: aload #7
    //   1643: fconst_1
    //   1644: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1647: aload #7
    //   1649: fconst_1
    //   1650: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1653: ldc2_w -4.0
    //   1656: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1659: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1662: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1665: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1668: aload #7
    //   1670: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1673: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1676: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1679: invokevirtual m_123342_ : ()I
    //   1682: iconst_1
    //   1683: iadd
    //   1684: i2d
    //   1685: dstore #11
    //   1687: aload #7
    //   1689: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1692: new net/minecraft/world/level/ClipContext
    //   1695: dup
    //   1696: aload #7
    //   1698: fconst_1
    //   1699: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1702: aload #7
    //   1704: fconst_1
    //   1705: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1708: aload #7
    //   1710: fconst_1
    //   1711: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1714: ldc2_w -4.0
    //   1717: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1720: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1723: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1726: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1729: aload #7
    //   1731: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1734: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1737: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1740: invokevirtual m_123343_ : ()I
    //   1743: i2d
    //   1744: dstore #13
    //   1746: ldc2_w 80.0
    //   1749: dload #19
    //   1751: dmul
    //   1752: dstore #21
    //   1754: aload #7
    //   1756: instanceof net/minecraft/world/entity/player/Player
    //   1759: ifeq -> 1803
    //   1762: aload #7
    //   1764: checkcast net/minecraft/world/entity/player/Player
    //   1767: astore #23
    //   1769: aload #23
    //   1771: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1774: invokevirtual m_5776_ : ()Z
    //   1777: ifne -> 1803
    //   1780: aload #23
    //   1782: ldc_w 'jujutsu.message.takaba1'
    //   1785: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1788: invokevirtual getString : ()Ljava/lang/String;
    //   1791: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   1796: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1799: iconst_0
    //   1800: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   1803: aload_0
    //   1804: instanceof net/minecraft/server/level/ServerLevel
    //   1807: ifeq -> 1842
    //   1810: aload_0
    //   1811: checkcast net/minecraft/server/level/ServerLevel
    //   1814: astore #23
    //   1816: aload #23
    //   1818: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_WI_FI : Lnet/minecraftforge/registries/RegistryObject;
    //   1821: invokevirtual get : ()Ljava/lang/Object;
    //   1824: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1827: dload #9
    //   1829: dload #11
    //   1831: dload #13
    //   1833: iconst_1
    //   1834: dconst_0
    //   1835: dconst_0
    //   1836: dconst_0
    //   1837: dconst_0
    //   1838: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1841: pop
    //   1842: new net/minecraft/world/phys/Vec3
    //   1845: dup
    //   1846: dload_1
    //   1847: dload_3
    //   1848: dload #5
    //   1850: invokespecial <init> : (DDD)V
    //   1853: astore #23
    //   1855: aload_0
    //   1856: ldc net/minecraft/world/entity/Entity
    //   1858: new net/minecraft/world/phys/AABB
    //   1861: dup
    //   1862: aload #23
    //   1864: aload #23
    //   1866: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1869: ldc2_w 24.0
    //   1872: dload #19
    //   1874: dmul
    //   1875: ldc2_w 2.0
    //   1878: ddiv
    //   1879: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1882: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1887: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1892: astore #24
    //   1894: aload #24
    //   1896: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1901: astore #25
    //   1903: aload #25
    //   1905: invokeinterface hasNext : ()Z
    //   1910: ifeq -> 2682
    //   1913: aload #25
    //   1915: invokeinterface next : ()Ljava/lang/Object;
    //   1920: checkcast net/minecraft/world/entity/Entity
    //   1923: astore #26
    //   1925: aload #7
    //   1927: aload #26
    //   1929: if_acmpeq -> 2679
    //   1932: aload #26
    //   1934: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1937: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1940: new net/minecraft/resources/ResourceLocation
    //   1943: dup
    //   1944: ldc_w 'forge:ranged_ammo'
    //   1947: invokespecial <init> : (Ljava/lang/String;)V
    //   1950: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1953: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1956: ifne -> 2679
    //   1959: aload #26
    //   1961: instanceof net/minecraft/world/entity/LivingEntity
    //   1964: ifeq -> 1989
    //   1967: aload #26
    //   1969: checkcast net/minecraft/world/entity/LivingEntity
    //   1972: astore #27
    //   1974: aload #27
    //   1976: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   1979: invokevirtual get : ()Ljava/lang/Object;
    //   1982: checkcast net/minecraft/world/effect/MobEffect
    //   1985: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1988: pop
    //   1989: aload #26
    //   1991: instanceof net/minecraft/world/entity/LivingEntity
    //   1994: ifeq -> 2019
    //   1997: aload #26
    //   1999: checkcast net/minecraft/world/entity/LivingEntity
    //   2002: astore #27
    //   2004: aload #27
    //   2006: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   2009: invokevirtual get : ()Ljava/lang/Object;
    //   2012: checkcast net/minecraft/world/effect/MobEffect
    //   2015: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2018: pop
    //   2019: aload #26
    //   2021: instanceof net/minecraft/world/entity/LivingEntity
    //   2024: ifeq -> 2049
    //   2027: aload #26
    //   2029: checkcast net/minecraft/world/entity/LivingEntity
    //   2032: astore #27
    //   2034: aload #27
    //   2036: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   2039: invokevirtual get : ()Ljava/lang/Object;
    //   2042: checkcast net/minecraft/world/effect/MobEffect
    //   2045: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2048: pop
    //   2049: aload #26
    //   2051: instanceof net/minecraft/world/entity/LivingEntity
    //   2054: ifeq -> 2079
    //   2057: aload #26
    //   2059: checkcast net/minecraft/world/entity/LivingEntity
    //   2062: astore #27
    //   2064: aload #27
    //   2066: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FALLING_BLOSSOM_EMOTION : Lnet/minecraftforge/registries/RegistryObject;
    //   2069: invokevirtual get : ()Ljava/lang/Object;
    //   2072: checkcast net/minecraft/world/effect/MobEffect
    //   2075: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2078: pop
    //   2079: aload #26
    //   2081: instanceof net/minecraft/world/entity/LivingEntity
    //   2084: ifeq -> 2128
    //   2087: aload #26
    //   2089: checkcast net/minecraft/world/entity/LivingEntity
    //   2092: astore #27
    //   2094: aload #27
    //   2096: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2099: invokevirtual m_5776_ : ()Z
    //   2102: ifne -> 2128
    //   2105: aload #27
    //   2107: new net/minecraft/world/effect/MobEffectInstance
    //   2110: dup
    //   2111: getstatic net/minecraft/world/effect/MobEffects.f_19613_ : Lnet/minecraft/world/effect/MobEffect;
    //   2114: dload #21
    //   2116: d2i
    //   2117: bipush #99
    //   2119: iconst_0
    //   2120: iconst_0
    //   2121: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2124: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2127: pop
    //   2128: aload #26
    //   2130: instanceof net/minecraft/world/entity/LivingEntity
    //   2133: ifeq -> 2177
    //   2136: aload #26
    //   2138: checkcast net/minecraft/world/entity/LivingEntity
    //   2141: astore #27
    //   2143: aload #27
    //   2145: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2148: invokevirtual m_5776_ : ()Z
    //   2151: ifne -> 2177
    //   2154: aload #27
    //   2156: new net/minecraft/world/effect/MobEffectInstance
    //   2159: dup
    //   2160: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   2163: dload #21
    //   2165: d2i
    //   2166: bipush #99
    //   2168: iconst_0
    //   2169: iconst_0
    //   2170: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2173: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2176: pop
    //   2177: aload #26
    //   2179: new net/minecraft/world/phys/Vec3
    //   2182: dup
    //   2183: dconst_0
    //   2184: dconst_0
    //   2185: dconst_0
    //   2186: invokespecial <init> : (DDD)V
    //   2189: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2192: aload #26
    //   2194: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2197: ldc 'skill'
    //   2199: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2202: dconst_0
    //   2203: dcmpl
    //   2204: ifeq -> 2223
    //   2207: aload #26
    //   2209: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2212: ldc_w 'select'
    //   2215: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2218: dconst_0
    //   2219: dcmpl
    //   2220: ifne -> 2428
    //   2223: aload #26
    //   2225: instanceof net/minecraft/world/entity/LivingEntity
    //   2228: ifeq -> 2253
    //   2231: aload #26
    //   2233: checkcast net/minecraft/world/entity/LivingEntity
    //   2236: astore #27
    //   2238: aload #27
    //   2240: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2243: invokevirtual get : ()Ljava/lang/Object;
    //   2246: checkcast net/minecraft/world/effect/MobEffect
    //   2249: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2252: pop
    //   2253: aload #26
    //   2255: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2258: ldc 'skill'
    //   2260: ldc2_w -1000.0
    //   2263: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2266: aload #26
    //   2268: instanceof net/minecraft/world/entity/LivingEntity
    //   2271: ifeq -> 2320
    //   2274: aload #26
    //   2276: checkcast net/minecraft/world/entity/LivingEntity
    //   2279: astore #27
    //   2281: aload #27
    //   2283: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2286: invokevirtual m_5776_ : ()Z
    //   2289: ifne -> 2320
    //   2292: aload #27
    //   2294: new net/minecraft/world/effect/MobEffectInstance
    //   2297: dup
    //   2298: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   2301: invokevirtual get : ()Ljava/lang/Object;
    //   2304: checkcast net/minecraft/world/effect/MobEffect
    //   2307: dload #21
    //   2309: d2i
    //   2310: iconst_0
    //   2311: iconst_0
    //   2312: iconst_0
    //   2313: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2316: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2319: pop
    //   2320: aload #26
    //   2322: instanceof net/minecraft/world/entity/LivingEntity
    //   2325: ifeq -> 2374
    //   2328: aload #26
    //   2330: checkcast net/minecraft/world/entity/LivingEntity
    //   2333: astore #27
    //   2335: aload #27
    //   2337: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2340: invokevirtual m_5776_ : ()Z
    //   2343: ifne -> 2374
    //   2346: aload #27
    //   2348: new net/minecraft/world/effect/MobEffectInstance
    //   2351: dup
    //   2352: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   2355: invokevirtual get : ()Ljava/lang/Object;
    //   2358: checkcast net/minecraft/world/effect/MobEffect
    //   2361: dload #21
    //   2363: d2i
    //   2364: iconst_0
    //   2365: iconst_0
    //   2366: iconst_0
    //   2367: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2370: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2373: pop
    //   2374: aload #26
    //   2376: instanceof net/minecraft/world/entity/LivingEntity
    //   2379: ifeq -> 2428
    //   2382: aload #26
    //   2384: checkcast net/minecraft/world/entity/LivingEntity
    //   2387: astore #27
    //   2389: aload #27
    //   2391: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2394: invokevirtual m_5776_ : ()Z
    //   2397: ifne -> 2428
    //   2400: aload #27
    //   2402: new net/minecraft/world/effect/MobEffectInstance
    //   2405: dup
    //   2406: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2409: invokevirtual get : ()Ljava/lang/Object;
    //   2412: checkcast net/minecraft/world/effect/MobEffect
    //   2415: dload #21
    //   2417: d2i
    //   2418: iconst_0
    //   2419: iconst_0
    //   2420: iconst_0
    //   2421: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2424: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2427: pop
    //   2428: aload #26
    //   2430: instanceof net/minecraft/world/entity/player/Player
    //   2433: ifeq -> 2564
    //   2436: aload #7
    //   2438: astore #27
    //   2440: aload #27
    //   2442: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2445: invokevirtual m_5776_ : ()Z
    //   2448: ifne -> 2564
    //   2451: aload #27
    //   2453: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2456: ifnull -> 2564
    //   2459: aload #27
    //   2461: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2464: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2467: new net/minecraft/commands/CommandSourceStack
    //   2470: dup
    //   2471: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2474: aload #27
    //   2476: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2479: aload #27
    //   2481: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2484: aload #27
    //   2486: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2489: instanceof net/minecraft/server/level/ServerLevel
    //   2492: ifeq -> 2506
    //   2495: aload #27
    //   2497: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2500: checkcast net/minecraft/server/level/ServerLevel
    //   2503: goto -> 2507
    //   2506: aconst_null
    //   2507: iconst_4
    //   2508: aload #27
    //   2510: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2513: invokeinterface getString : ()Ljava/lang/String;
    //   2518: aload #27
    //   2520: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2523: aload #27
    //   2525: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2528: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2531: aload #27
    //   2533: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2536: aload #26
    //   2538: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2541: invokeinterface getString : ()Ljava/lang/String;
    //   2546: ldc_w 'jujutsu.message.takaba1'
    //   2549: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2552: invokevirtual getString : ()Ljava/lang/String;
    //   2555: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   2560: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2563: pop
    //   2564: aload_0
    //   2565: aload #7
    //   2567: aload #26
    //   2569: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   2572: aload #26
    //   2574: astore #27
    //   2576: aload #27
    //   2578: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2581: invokevirtual m_5776_ : ()Z
    //   2584: ifne -> 2679
    //   2587: aload #27
    //   2589: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2592: ifnull -> 2679
    //   2595: aload #27
    //   2597: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2600: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2603: new net/minecraft/commands/CommandSourceStack
    //   2606: dup
    //   2607: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2610: aload #27
    //   2612: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2615: aload #27
    //   2617: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2620: aload #27
    //   2622: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2625: instanceof net/minecraft/server/level/ServerLevel
    //   2628: ifeq -> 2642
    //   2631: aload #27
    //   2633: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2636: checkcast net/minecraft/server/level/ServerLevel
    //   2639: goto -> 2643
    //   2642: aconst_null
    //   2643: iconst_4
    //   2644: aload #27
    //   2646: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2649: invokeinterface getString : ()Ljava/lang/String;
    //   2654: aload #27
    //   2656: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2659: aload #27
    //   2661: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2664: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2667: aload #27
    //   2669: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2672: ldc_w 'stopsound @s'
    //   2675: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2678: pop
    //   2679: goto -> 1903
    //   2682: aload #7
    //   2684: astore #23
    //   2686: aload #23
    //   2688: dload #15
    //   2690: d2f
    //   2691: invokevirtual m_146922_ : (F)V
    //   2694: aload #23
    //   2696: dload #17
    //   2698: d2f
    //   2699: invokevirtual m_146926_ : (F)V
    //   2702: aload #23
    //   2704: aload #23
    //   2706: invokevirtual m_146908_ : ()F
    //   2709: invokevirtual m_5618_ : (F)V
    //   2712: aload #23
    //   2714: aload #23
    //   2716: invokevirtual m_146908_ : ()F
    //   2719: invokevirtual m_5616_ : (F)V
    //   2722: aload #23
    //   2724: aload #23
    //   2726: invokevirtual m_146908_ : ()F
    //   2729: putfield f_19859_ : F
    //   2732: aload #23
    //   2734: aload #23
    //   2736: invokevirtual m_146909_ : ()F
    //   2739: putfield f_19860_ : F
    //   2742: aload #23
    //   2744: instanceof net/minecraft/world/entity/LivingEntity
    //   2747: ifeq -> 2777
    //   2750: aload #23
    //   2752: checkcast net/minecraft/world/entity/LivingEntity
    //   2755: astore #24
    //   2757: aload #24
    //   2759: aload #24
    //   2761: invokevirtual m_146908_ : ()F
    //   2764: putfield f_20884_ : F
    //   2767: aload #24
    //   2769: aload #24
    //   2771: invokevirtual m_146908_ : ()F
    //   2774: putfield f_20886_ : F
    //   2777: aload_0
    //   2778: instanceof net/minecraft/world/level/Level
    //   2781: ifeq -> 2884
    //   2784: aload_0
    //   2785: checkcast net/minecraft/world/level/Level
    //   2788: astore #23
    //   2790: aload #23
    //   2792: invokevirtual m_5776_ : ()Z
    //   2795: ifne -> 2844
    //   2798: aload #23
    //   2800: aconst_null
    //   2801: dload_1
    //   2802: dload_3
    //   2803: dload #5
    //   2805: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2808: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2811: new net/minecraft/resources/ResourceLocation
    //   2814: dup
    //   2815: ldc_w 'entity.experience_orb.pickup'
    //   2818: invokespecial <init> : (Ljava/lang/String;)V
    //   2821: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2826: checkcast net/minecraft/sounds/SoundEvent
    //   2829: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2832: dconst_1
    //   2833: dload #19
    //   2835: dmul
    //   2836: d2f
    //   2837: fconst_1
    //   2838: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2841: goto -> 2884
    //   2844: aload #23
    //   2846: dload_1
    //   2847: dload_3
    //   2848: dload #5
    //   2850: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2853: new net/minecraft/resources/ResourceLocation
    //   2856: dup
    //   2857: ldc_w 'entity.experience_orb.pickup'
    //   2860: invokespecial <init> : (Ljava/lang/String;)V
    //   2863: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2868: checkcast net/minecraft/sounds/SoundEvent
    //   2871: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2874: dconst_1
    //   2875: dload #19
    //   2877: dmul
    //   2878: d2f
    //   2879: fconst_1
    //   2880: iconst_0
    //   2881: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2884: aload_0
    //   2885: instanceof net/minecraft/world/level/Level
    //   2888: ifeq -> 2991
    //   2891: aload_0
    //   2892: checkcast net/minecraft/world/level/Level
    //   2895: astore #23
    //   2897: aload #23
    //   2899: invokevirtual m_5776_ : ()Z
    //   2902: ifne -> 2951
    //   2905: aload #23
    //   2907: aconst_null
    //   2908: dload_1
    //   2909: dload_3
    //   2910: dload #5
    //   2912: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2915: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2918: new net/minecraft/resources/ResourceLocation
    //   2921: dup
    //   2922: ldc_w 'entity.player.levelup'
    //   2925: invokespecial <init> : (Ljava/lang/String;)V
    //   2928: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2933: checkcast net/minecraft/sounds/SoundEvent
    //   2936: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2939: dconst_1
    //   2940: dload #19
    //   2942: dmul
    //   2943: d2f
    //   2944: fconst_1
    //   2945: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2948: goto -> 2991
    //   2951: aload #23
    //   2953: dload_1
    //   2954: dload_3
    //   2955: dload #5
    //   2957: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2960: new net/minecraft/resources/ResourceLocation
    //   2963: dup
    //   2964: ldc_w 'entity.player.levelup'
    //   2967: invokespecial <init> : (Ljava/lang/String;)V
    //   2970: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2975: checkcast net/minecraft/sounds/SoundEvent
    //   2978: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2981: dconst_1
    //   2982: dload #19
    //   2984: dmul
    //   2985: d2f
    //   2986: fconst_1
    //   2987: iconst_0
    //   2988: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2991: aload #7
    //   2993: invokevirtual m_6084_ : ()Z
    //   2996: ifeq -> 3079
    //   2999: aload #7
    //   3001: instanceof net/minecraft/world/entity/LivingEntity
    //   3004: ifeq -> 3079
    //   3007: aload #7
    //   3009: checkcast net/minecraft/world/entity/LivingEntity
    //   3012: astore #23
    //   3014: aload #23
    //   3016: aload #7
    //   3018: instanceof net/minecraft/world/entity/LivingEntity
    //   3021: ifeq -> 3039
    //   3024: aload #7
    //   3026: checkcast net/minecraft/world/entity/LivingEntity
    //   3029: astore #24
    //   3031: aload #24
    //   3033: invokevirtual m_21223_ : ()F
    //   3036: goto -> 3042
    //   3039: ldc_w -1.0
    //   3042: f2d
    //   3043: aload #7
    //   3045: instanceof net/minecraft/world/entity/LivingEntity
    //   3048: ifeq -> 3066
    //   3051: aload #7
    //   3053: checkcast net/minecraft/world/entity/LivingEntity
    //   3056: astore #25
    //   3058: aload #25
    //   3060: invokevirtual m_21233_ : ()F
    //   3063: goto -> 3069
    //   3066: ldc_w -1.0
    //   3069: f2d
    //   3070: ldc2_w 0.5
    //   3073: dmul
    //   3074: dadd
    //   3075: d2f
    //   3076: invokevirtual m_21153_ : (F)V
    //   3079: aload #7
    //   3081: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3084: ldc 'cnt2'
    //   3086: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3089: ldc2_w 10.0
    //   3092: dcmpg
    //   3093: ifge -> 3153
    //   3096: aload_0
    //   3097: instanceof net/minecraft/server/level/ServerLevel
    //   3100: ifeq -> 3153
    //   3103: aload_0
    //   3104: checkcast net/minecraft/server/level/ServerLevel
    //   3107: astore #23
    //   3109: aload #23
    //   3111: getstatic net/minecraft/core/particles/ParticleTypes.f_123815_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   3114: dload_1
    //   3115: dload_3
    //   3116: dload #5
    //   3118: ldc2_w 8.0
    //   3121: dload #19
    //   3123: dmul
    //   3124: d2i
    //   3125: ldc2_w 0.5
    //   3128: dload #19
    //   3130: dmul
    //   3131: ldc2_w 0.5
    //   3134: dload #19
    //   3136: dmul
    //   3137: ldc2_w 0.5
    //   3140: dload #19
    //   3142: dmul
    //   3143: ldc2_w 0.5
    //   3146: dload #19
    //   3148: dmul
    //   3149: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3152: pop
    //   3153: aload #7
    //   3155: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3158: ldc 'cnt2'
    //   3160: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3163: ldc2_w 60.0
    //   3166: dcmpl
    //   3167: ifle -> 3183
    //   3170: aload #7
    //   3172: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3175: ldc 'skill'
    //   3177: ldc2_w 1705.0
    //   3180: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3183: aload #7
    //   3185: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3188: ldc 'cnt2'
    //   3190: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3193: ldc2_w 55.0
    //   3196: dcmpg
    //   3197: ifge -> 3206
    //   3200: aload_0
    //   3201: aload #7
    //   3203: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   3206: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #36	-> 0
    //   #37	-> 5
    //   #38	-> 6
    //   #39	-> 9
    //   #40	-> 12
    //   #41	-> 15
    //   #42	-> 18
    //   #43	-> 21
    //   #44	-> 24
    //   #45	-> 27
    //   #46	-> 30
    //   #47	-> 52
    //   #48	-> 78
    //   #49	-> 99
    //   #50	-> 106
    //   #51	-> 124
    //   #52	-> 131
    //   #53	-> 149
    //   #54	-> 166
    //   #55	-> 192
    //   #56	-> 228
    //   #57	-> 245
    //   #58	-> 258
    //   #60	-> 295
    //   #61	-> 308
    //   #63	-> 342
    //   #64	-> 359
    //   #65	-> 389
    //   #66	-> 400
    //   #67	-> 412
    //   #68	-> 449
    //   #69	-> 486
    //   #70	-> 521
    //   #71	-> 558
    //   #74	-> 569
    //   #75	-> 586
    //   #78	-> 597
    //   #79	-> 610
    //   #80	-> 636
    //   #81	-> 653
    //   #82	-> 674
    //   #83	-> 691
    //   #84	-> 707
    //   #85	-> 724
    //   #87	-> 740
    //   #88	-> 764
    //   #89	-> 781
    //   #94	-> 805
    //   #96	-> 835
    //   #97	-> 866
    //   #98	-> 894
    //   #99	-> 963
    //   #97	-> 990
    //   #100	-> 993
    //   #101	-> 1000
    //   #102	-> 1031
    //   #103	-> 1059
    //   #104	-> 1128
    //   #102	-> 1155
    //   #105	-> 1158
    //   #106	-> 1165
    //   #107	-> 1196
    //   #108	-> 1224
    //   #109	-> 1293
    //   #107	-> 1320
    //   #110	-> 1323
    //   #95	-> 1332
    //   #114	-> 1338
    //   #115	-> 1360
    //   #116	-> 1386
    //   #117	-> 1408
    //   #118	-> 1423
    //   #119	-> 1434
    //   #120	-> 1449
    //   #121	-> 1458
    //   #122	-> 1466
    //   #124	-> 1474
    //   #125	-> 1478
    //   #126	-> 1486
    //   #127	-> 1492
    //   #128	-> 1502
    //   #129	-> 1512
    //   #130	-> 1522
    //   #131	-> 1532
    //   #132	-> 1547
    //   #133	-> 1557
    //   #136	-> 1567
    //   #137	-> 1626
    //   #138	-> 1687
    //   #139	-> 1746
    //   #140	-> 1754
    //   #141	-> 1780
    //   #142	-> 1803
    //   #143	-> 1816
    //   #145	-> 1842
    //   #146	-> 1855
    //   #147	-> 1894
    //   #148	-> 1925
    //   #149	-> 1932
    //   #150	-> 1959
    //   #151	-> 1974
    //   #152	-> 1989
    //   #153	-> 2004
    //   #154	-> 2019
    //   #155	-> 2034
    //   #156	-> 2049
    //   #157	-> 2064
    //   #158	-> 2079
    //   #159	-> 2105
    //   #160	-> 2128
    //   #161	-> 2154
    //   #162	-> 2177
    //   #163	-> 2192
    //   #164	-> 2223
    //   #165	-> 2238
    //   #166	-> 2253
    //   #167	-> 2266
    //   #168	-> 2292
    //   #169	-> 2320
    //   #170	-> 2346
    //   #171	-> 2374
    //   #172	-> 2400
    //   #174	-> 2428
    //   #176	-> 2436
    //   #177	-> 2440
    //   #178	-> 2459
    //   #180	-> 2476
    //   #181	-> 2520
    //   #182	-> 2538
    //   #179	-> 2560
    //   #186	-> 2564
    //   #188	-> 2572
    //   #189	-> 2576
    //   #190	-> 2595
    //   #191	-> 2620
    //   #190	-> 2675
    //   #196	-> 2679
    //   #199	-> 2682
    //   #200	-> 2686
    //   #201	-> 2694
    //   #202	-> 2702
    //   #203	-> 2712
    //   #204	-> 2722
    //   #205	-> 2732
    //   #206	-> 2742
    //   #207	-> 2757
    //   #208	-> 2767
    //   #211	-> 2777
    //   #212	-> 2790
    //   #213	-> 2798
    //   #215	-> 2844
    //   #218	-> 2884
    //   #219	-> 2897
    //   #220	-> 2905
    //   #222	-> 2951
    //   #225	-> 2991
    //   #226	-> 2999
    //   #227	-> 3014
    //   #230	-> 3079
    //   #231	-> 3096
    //   #232	-> 3109
    //   #234	-> 3153
    //   #235	-> 3170
    //   #237	-> 3183
    //   #238	-> 3200
    //   #241	-> 3206
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   67	32	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   181	47	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   258	34	23	_level	Lnet/minecraft/server/level/ServerLevel;
    //   308	34	23	_level	Lnet/minecraft/server/level/ServerLevel;
    //   374	8	23	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   427	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   464	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   501	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   536	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   666	25	23	_level	Lnet/minecraft/world/level/Level;
    //   820	8	23	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   850	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   881	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   909	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   937	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   978	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1015	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1046	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1074	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1102	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1143	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1180	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1211	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1239	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1267	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1308	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1375	33	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1449	9	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1547	20	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1478	89	23	_ent	Lnet/minecraft/world/entity/Entity;
    //   1769	34	23	_player	Lnet/minecraft/world/entity/player/Player;
    //   1816	26	23	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1974	15	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2004	15	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2034	15	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2064	15	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2094	34	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2143	34	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2238	15	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2281	39	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2335	39	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2389	39	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2440	124	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   2576	103	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   1925	754	26	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1855	827	23	_center	Lnet/minecraft/world/phys/Vec3;
    //   1894	788	24	_entfound	Ljava/util/List;
    //   2757	20	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2686	91	23	_ent	Lnet/minecraft/world/entity/Entity;
    //   2790	94	23	_level	Lnet/minecraft/world/level/Level;
    //   2897	94	23	_level	Lnet/minecraft/world/level/Level;
    //   3031	8	24	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3058	8	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3014	65	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3109	44	23	_level	Lnet/minecraft/server/level/ServerLevel;
    //   0	3207	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3207	1	x	D
    //   0	3207	3	y	D
    //   0	3207	5	z	D
    //   0	3207	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	3198	8	logic_a	Z
    //   12	3195	9	x_pos	D
    //   15	3192	11	y_pos	D
    //   18	3189	13	z_pos	D
    //   21	3186	15	yaw	D
    //   24	3183	17	picth	D
    //   27	3180	19	CNT6	D
    //   30	3177	21	tick	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1894	788	24	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillWiFiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */