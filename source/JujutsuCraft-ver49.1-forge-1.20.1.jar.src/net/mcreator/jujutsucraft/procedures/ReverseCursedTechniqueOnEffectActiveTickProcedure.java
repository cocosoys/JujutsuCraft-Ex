package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class ReverseCursedTechniqueOnEffectActiveTickProcedure {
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
    //   36: aload #7
    //   38: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   41: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   44: new net/minecraft/resources/ResourceLocation
    //   47: dup
    //   48: ldc 'forge:not_living'
    //   50: invokespecial <init> : (Ljava/lang/String;)V
    //   53: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   56: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   59: ifeq -> 95
    //   62: aload #7
    //   64: instanceof net/minecraft/world/entity/LivingEntity
    //   67: ifeq -> 92
    //   70: aload #7
    //   72: checkcast net/minecraft/world/entity/LivingEntity
    //   75: astore #25
    //   77: aload #25
    //   79: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   82: invokevirtual get : ()Ljava/lang/Object;
    //   85: checkcast net/minecraft/world/effect/MobEffect
    //   88: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   91: pop
    //   92: goto -> 2019
    //   95: aload #7
    //   97: instanceof net/minecraft/world/entity/player/Player
    //   100: istore #8
    //   102: dconst_1
    //   103: aload #7
    //   105: instanceof net/minecraft/world/entity/LivingEntity
    //   108: ifeq -> 155
    //   111: aload #7
    //   113: checkcast net/minecraft/world/entity/LivingEntity
    //   116: astore #25
    //   118: aload #25
    //   120: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FATIGUE : Lnet/minecraftforge/registries/RegistryObject;
    //   123: invokevirtual get : ()Ljava/lang/Object;
    //   126: checkcast net/minecraft/world/effect/MobEffect
    //   129: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   132: ifeq -> 155
    //   135: aload #25
    //   137: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FATIGUE : Lnet/minecraftforge/registries/RegistryObject;
    //   140: invokevirtual get : ()Ljava/lang/Object;
    //   143: checkcast net/minecraft/world/effect/MobEffect
    //   146: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   149: invokevirtual m_19557_ : ()I
    //   152: goto -> 156
    //   155: iconst_0
    //   156: iconst_0
    //   157: invokestatic max : (II)I
    //   160: sipush #600
    //   163: idiv
    //   164: bipush #10
    //   166: invokestatic min : (II)I
    //   169: i2d
    //   170: ldc2_w 0.4
    //   173: dmul
    //   174: dadd
    //   175: dstore #13
    //   177: aload #7
    //   179: invokevirtual m_6084_ : ()Z
    //   182: ifeq -> 2019
    //   185: aload #7
    //   187: instanceof net/minecraft/world/entity/LivingEntity
    //   190: ifeq -> 238
    //   193: aload #7
    //   195: checkcast net/minecraft/world/entity/LivingEntity
    //   198: astore #25
    //   200: aload #25
    //   202: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   205: invokevirtual get : ()Ljava/lang/Object;
    //   208: checkcast net/minecraft/world/effect/MobEffect
    //   211: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   214: ifeq -> 238
    //   217: aload #25
    //   219: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   222: invokevirtual get : ()Ljava/lang/Object;
    //   225: checkcast net/minecraft/world/effect/MobEffect
    //   228: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   231: invokevirtual m_19564_ : ()I
    //   234: i2d
    //   235: goto -> 239
    //   238: dconst_0
    //   239: dstore #11
    //   241: ldc2_w 12.5
    //   244: dload #11
    //   246: invokestatic abs : (D)D
    //   249: ldc2_w 7.5
    //   252: dmul
    //   253: dadd
    //   254: dstore #19
    //   256: iconst_0
    //   257: istore #9
    //   259: aload #7
    //   261: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   264: ldc 'CursedSpirit'
    //   266: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   269: ifeq -> 287
    //   272: dload #11
    //   274: dconst_0
    //   275: dcmpg
    //   276: ifge -> 283
    //   279: iconst_1
    //   280: goto -> 288
    //   283: iconst_0
    //   284: goto -> 288
    //   287: iconst_1
    //   288: istore #10
    //   290: iload #10
    //   292: ifeq -> 532
    //   295: aload #7
    //   297: instanceof net/minecraft/world/entity/LivingEntity
    //   300: ifeq -> 318
    //   303: aload #7
    //   305: checkcast net/minecraft/world/entity/LivingEntity
    //   308: astore #25
    //   310: aload #25
    //   312: invokevirtual m_21223_ : ()F
    //   315: goto -> 320
    //   318: ldc -1.0
    //   320: aload #7
    //   322: instanceof net/minecraft/world/entity/LivingEntity
    //   325: ifeq -> 343
    //   328: aload #7
    //   330: checkcast net/minecraft/world/entity/LivingEntity
    //   333: astore #26
    //   335: aload #26
    //   337: invokevirtual m_21233_ : ()F
    //   340: goto -> 345
    //   343: ldc -1.0
    //   345: fcmpg
    //   346: ifge -> 781
    //   349: aload #7
    //   351: instanceof net/minecraft/world/entity/LivingEntity
    //   354: ifeq -> 372
    //   357: aload #7
    //   359: checkcast net/minecraft/world/entity/LivingEntity
    //   362: astore #27
    //   364: aload #27
    //   366: invokevirtual m_21233_ : ()F
    //   369: goto -> 374
    //   372: ldc -1.0
    //   374: ldc 160.0
    //   376: fdiv
    //   377: f2d
    //   378: dload #19
    //   380: dmul
    //   381: ldc2_w 0.1
    //   384: dmul
    //   385: dstore #23
    //   387: aload #7
    //   389: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   392: ldc 'PRESS_M'
    //   394: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   397: ifeq -> 407
    //   400: dload #23
    //   402: dload #13
    //   404: ddiv
    //   405: dstore #23
    //   407: aload #7
    //   409: astore #27
    //   411: aload #27
    //   413: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   416: invokevirtual m_5776_ : ()Z
    //   419: ifne -> 526
    //   422: aload #27
    //   424: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   427: ifnull -> 526
    //   430: aload #27
    //   432: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   435: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   438: new net/minecraft/commands/CommandSourceStack
    //   441: dup
    //   442: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   445: aload #27
    //   447: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   450: aload #27
    //   452: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   455: aload #27
    //   457: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   460: instanceof net/minecraft/server/level/ServerLevel
    //   463: ifeq -> 477
    //   466: aload #27
    //   468: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   471: checkcast net/minecraft/server/level/ServerLevel
    //   474: goto -> 478
    //   477: aconst_null
    //   478: iconst_4
    //   479: aload #27
    //   481: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   484: invokeinterface getString : ()Ljava/lang/String;
    //   489: aload #27
    //   491: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   494: aload #27
    //   496: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   499: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   502: aload #27
    //   504: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   507: dload #23
    //   509: invokestatic abs : (D)D
    //   512: aload #7
    //   514: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   517: <illegal opcode> makeConcatWithConstants : (DLjava/lang/String;)Ljava/lang/String;
    //   522: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   525: pop
    //   526: iconst_1
    //   527: istore #9
    //   529: goto -> 781
    //   532: aload #7
    //   534: instanceof net/minecraft/world/entity/LivingEntity
    //   537: ifeq -> 555
    //   540: aload #7
    //   542: checkcast net/minecraft/world/entity/LivingEntity
    //   545: astore #25
    //   547: aload #25
    //   549: invokevirtual m_21233_ : ()F
    //   552: goto -> 557
    //   555: ldc -1.0
    //   557: f2d
    //   558: ldc2_w 0.25
    //   561: dmul
    //   562: dstore #23
    //   564: aload #7
    //   566: new net/minecraft/world/damagesource/DamageSource
    //   569: dup
    //   570: aload_0
    //   571: invokeinterface m_9598_ : ()Lnet/minecraft/core/RegistryAccess;
    //   576: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   579: invokeinterface m_175515_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry;
    //   584: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   587: new net/minecraft/resources/ResourceLocation
    //   590: dup
    //   591: ldc 'jujutsucraft:damage_combat'
    //   593: invokespecial <init> : (Ljava/lang/String;)V
    //   596: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
    //   599: invokeinterface m_246971_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;
    //   604: invokespecial <init> : (Lnet/minecraft/core/Holder;)V
    //   607: dload #23
    //   609: d2f
    //   610: invokevirtual m_6469_ : (Lnet/minecraft/world/damagesource/DamageSource;F)Z
    //   613: pop
    //   614: iconst_1
    //   615: istore #9
    //   617: aload #7
    //   619: invokevirtual m_6084_ : ()Z
    //   622: ifne -> 781
    //   625: aload_0
    //   626: instanceof net/minecraft/server/level/ServerLevel
    //   629: ifeq -> 669
    //   632: aload_0
    //   633: checkcast net/minecraft/server/level/ServerLevel
    //   636: astore #25
    //   638: aload #25
    //   640: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   643: dload_1
    //   644: dload_3
    //   645: aload #7
    //   647: invokevirtual m_20206_ : ()F
    //   650: f2d
    //   651: ldc2_w 0.5
    //   654: dmul
    //   655: dadd
    //   656: dload #5
    //   658: iconst_5
    //   659: dconst_1
    //   660: dconst_1
    //   661: dconst_1
    //   662: ldc2_w 0.5
    //   665: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   668: pop
    //   669: aload_0
    //   670: instanceof net/minecraft/server/level/ServerLevel
    //   673: ifeq -> 713
    //   676: aload_0
    //   677: checkcast net/minecraft/server/level/ServerLevel
    //   680: astore #25
    //   682: aload #25
    //   684: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   687: dload_1
    //   688: dload_3
    //   689: aload #7
    //   691: invokevirtual m_20206_ : ()F
    //   694: f2d
    //   695: ldc2_w 0.5
    //   698: dmul
    //   699: dadd
    //   700: dload #5
    //   702: iconst_5
    //   703: dconst_1
    //   704: dconst_1
    //   705: dconst_1
    //   706: ldc2_w 0.5
    //   709: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   712: pop
    //   713: aload_0
    //   714: instanceof net/minecraft/world/level/Level
    //   717: ifeq -> 760
    //   720: aload_0
    //   721: checkcast net/minecraft/world/level/Level
    //   724: astore #25
    //   726: aload #25
    //   728: invokevirtual m_5776_ : ()Z
    //   731: ifne -> 760
    //   734: aload #25
    //   736: aconst_null
    //   737: dload_1
    //   738: dload_3
    //   739: aload #7
    //   741: invokevirtual m_20206_ : ()F
    //   744: f2d
    //   745: ldc2_w 0.5
    //   748: dmul
    //   749: dadd
    //   750: dload #5
    //   752: fconst_0
    //   753: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   756: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   759: pop
    //   760: iload #8
    //   762: ifne -> 781
    //   765: aload #7
    //   767: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   770: invokevirtual m_5776_ : ()Z
    //   773: ifne -> 781
    //   776: aload #7
    //   778: invokevirtual m_146870_ : ()V
    //   781: iload #9
    //   783: ifeq -> 1680
    //   786: dload #11
    //   788: dconst_0
    //   789: dcmpl
    //   790: iflt -> 881
    //   793: invokestatic random : ()D
    //   796: dconst_1
    //   797: dload #13
    //   799: ddiv
    //   800: dcmpg
    //   801: ifge -> 881
    //   804: aload_0
    //   805: instanceof net/minecraft/server/level/ServerLevel
    //   808: ifeq -> 881
    //   811: aload_0
    //   812: checkcast net/minecraft/server/level/ServerLevel
    //   815: astore #25
    //   817: aload #25
    //   819: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_WHITE : Lnet/minecraftforge/registries/RegistryObject;
    //   822: invokevirtual get : ()Ljava/lang/Object;
    //   825: checkcast net/minecraft/core/particles/SimpleParticleType
    //   828: dload_1
    //   829: dload_3
    //   830: aload #7
    //   832: invokevirtual m_20206_ : ()F
    //   835: f2d
    //   836: ldc2_w 0.5
    //   839: dmul
    //   840: dadd
    //   841: dload #5
    //   843: iconst_1
    //   844: aload #7
    //   846: invokevirtual m_20205_ : ()F
    //   849: f2d
    //   850: ldc2_w 0.25
    //   853: dmul
    //   854: aload #7
    //   856: invokevirtual m_20206_ : ()F
    //   859: f2d
    //   860: ldc2_w 0.25
    //   863: dmul
    //   864: aload #7
    //   866: invokevirtual m_20205_ : ()F
    //   869: f2d
    //   870: ldc2_w 0.25
    //   873: dmul
    //   874: ldc2_w 0.1
    //   877: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   880: pop
    //   881: aload #7
    //   883: instanceof net/minecraft/world/entity/LivingEntity
    //   886: ifeq -> 913
    //   889: aload #7
    //   891: checkcast net/minecraft/world/entity/LivingEntity
    //   894: astore #25
    //   896: aload #25
    //   898: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   901: invokevirtual get : ()Ljava/lang/Object;
    //   904: checkcast net/minecraft/world/effect/MobEffect
    //   907: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   910: ifne -> 1164
    //   913: aload #7
    //   915: instanceof net/minecraft/world/entity/LivingEntity
    //   918: ifeq -> 1164
    //   921: aload #7
    //   923: checkcast net/minecraft/world/entity/LivingEntity
    //   926: astore #26
    //   928: aload #26
    //   930: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   933: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   936: ifeq -> 1164
    //   939: aload #7
    //   941: instanceof net/minecraft/world/entity/LivingEntity
    //   944: ifeq -> 980
    //   947: aload #7
    //   949: checkcast net/minecraft/world/entity/LivingEntity
    //   952: astore #27
    //   954: aload #27
    //   956: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   959: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   962: ifeq -> 980
    //   965: aload #27
    //   967: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   970: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   973: invokevirtual m_19564_ : ()I
    //   976: i2d
    //   977: goto -> 981
    //   980: dconst_0
    //   981: dstore #15
    //   983: aload #7
    //   985: instanceof net/minecraft/world/entity/LivingEntity
    //   988: ifeq -> 1024
    //   991: aload #7
    //   993: checkcast net/minecraft/world/entity/LivingEntity
    //   996: astore #27
    //   998: aload #27
    //   1000: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1003: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1006: ifeq -> 1024
    //   1009: aload #27
    //   1011: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1014: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1017: invokevirtual m_19557_ : ()I
    //   1020: i2d
    //   1021: goto -> 1025
    //   1024: dconst_0
    //   1025: dstore #21
    //   1027: dload #21
    //   1029: ldc2_w 4.0
    //   1032: dload #19
    //   1034: dmul
    //   1035: ldc2_w 0.1
    //   1038: dmul
    //   1039: dcmpl
    //   1040: ifle -> 1061
    //   1043: dload #21
    //   1045: ldc2_w 4.0
    //   1048: dload #19
    //   1050: dmul
    //   1051: ldc2_w 0.1
    //   1054: dmul
    //   1055: dsub
    //   1056: dstore #21
    //   1058: goto -> 1067
    //   1061: dload #15
    //   1063: dconst_1
    //   1064: dsub
    //   1065: dstore #15
    //   1067: aload #7
    //   1069: instanceof net/minecraft/world/entity/LivingEntity
    //   1072: ifeq -> 1091
    //   1075: aload #7
    //   1077: checkcast net/minecraft/world/entity/LivingEntity
    //   1080: astore #27
    //   1082: aload #27
    //   1084: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1087: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1090: pop
    //   1091: dload #21
    //   1093: invokestatic ceil : (D)D
    //   1096: dconst_0
    //   1097: dcmpl
    //   1098: ifle -> 1164
    //   1101: dload #15
    //   1103: dconst_0
    //   1104: dcmpl
    //   1105: iflt -> 1164
    //   1108: aload #7
    //   1110: instanceof net/minecraft/world/entity/LivingEntity
    //   1113: ifeq -> 1164
    //   1116: aload #7
    //   1118: checkcast net/minecraft/world/entity/LivingEntity
    //   1121: astore #27
    //   1123: aload #27
    //   1125: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1128: invokevirtual m_5776_ : ()Z
    //   1131: ifne -> 1164
    //   1134: aload #27
    //   1136: new net/minecraft/world/effect/MobEffectInstance
    //   1139: dup
    //   1140: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1143: dload #21
    //   1145: invokestatic ceil : (D)D
    //   1148: d2i
    //   1149: dload #15
    //   1151: invokestatic round : (D)J
    //   1154: l2i
    //   1155: iconst_0
    //   1156: iconst_0
    //   1157: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1160: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1163: pop
    //   1164: aload #7
    //   1166: instanceof net/minecraft/world/entity/LivingEntity
    //   1169: ifeq -> 1457
    //   1172: aload #7
    //   1174: checkcast net/minecraft/world/entity/LivingEntity
    //   1177: astore #25
    //   1179: aload #25
    //   1181: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STUN : Lnet/minecraftforge/registries/RegistryObject;
    //   1184: invokevirtual get : ()Ljava/lang/Object;
    //   1187: checkcast net/minecraft/world/effect/MobEffect
    //   1190: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1193: ifeq -> 1457
    //   1196: aload #7
    //   1198: instanceof net/minecraft/world/entity/LivingEntity
    //   1201: ifeq -> 1249
    //   1204: aload #7
    //   1206: checkcast net/minecraft/world/entity/LivingEntity
    //   1209: astore #26
    //   1211: aload #26
    //   1213: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STUN : Lnet/minecraftforge/registries/RegistryObject;
    //   1216: invokevirtual get : ()Ljava/lang/Object;
    //   1219: checkcast net/minecraft/world/effect/MobEffect
    //   1222: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1225: ifeq -> 1249
    //   1228: aload #26
    //   1230: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STUN : Lnet/minecraftforge/registries/RegistryObject;
    //   1233: invokevirtual get : ()Ljava/lang/Object;
    //   1236: checkcast net/minecraft/world/effect/MobEffect
    //   1239: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1242: invokevirtual m_19564_ : ()I
    //   1245: i2d
    //   1246: goto -> 1250
    //   1249: dconst_0
    //   1250: dstore #15
    //   1252: aload #7
    //   1254: instanceof net/minecraft/world/entity/LivingEntity
    //   1257: ifeq -> 1305
    //   1260: aload #7
    //   1262: checkcast net/minecraft/world/entity/LivingEntity
    //   1265: astore #26
    //   1267: aload #26
    //   1269: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STUN : Lnet/minecraftforge/registries/RegistryObject;
    //   1272: invokevirtual get : ()Ljava/lang/Object;
    //   1275: checkcast net/minecraft/world/effect/MobEffect
    //   1278: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1281: ifeq -> 1305
    //   1284: aload #26
    //   1286: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STUN : Lnet/minecraftforge/registries/RegistryObject;
    //   1289: invokevirtual get : ()Ljava/lang/Object;
    //   1292: checkcast net/minecraft/world/effect/MobEffect
    //   1295: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1298: invokevirtual m_19557_ : ()I
    //   1301: i2d
    //   1302: goto -> 1306
    //   1305: dconst_0
    //   1306: dstore #21
    //   1308: dload #21
    //   1310: ldc2_w 4.0
    //   1313: dload #19
    //   1315: dmul
    //   1316: ldc2_w 0.1
    //   1319: dmul
    //   1320: dcmpl
    //   1321: ifle -> 1342
    //   1324: dload #21
    //   1326: ldc2_w 4.0
    //   1329: dload #19
    //   1331: dmul
    //   1332: ldc2_w 0.1
    //   1335: dmul
    //   1336: dsub
    //   1337: dstore #21
    //   1339: goto -> 1348
    //   1342: dload #15
    //   1344: dconst_1
    //   1345: dsub
    //   1346: dstore #15
    //   1348: aload #7
    //   1350: instanceof net/minecraft/world/entity/LivingEntity
    //   1353: ifeq -> 1378
    //   1356: aload #7
    //   1358: checkcast net/minecraft/world/entity/LivingEntity
    //   1361: astore #26
    //   1363: aload #26
    //   1365: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STUN : Lnet/minecraftforge/registries/RegistryObject;
    //   1368: invokevirtual get : ()Ljava/lang/Object;
    //   1371: checkcast net/minecraft/world/effect/MobEffect
    //   1374: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1377: pop
    //   1378: dload #21
    //   1380: invokestatic ceil : (D)D
    //   1383: dconst_0
    //   1384: dcmpl
    //   1385: ifle -> 1457
    //   1388: dload #15
    //   1390: dconst_0
    //   1391: dcmpl
    //   1392: iflt -> 1457
    //   1395: aload #7
    //   1397: instanceof net/minecraft/world/entity/LivingEntity
    //   1400: ifeq -> 1457
    //   1403: aload #7
    //   1405: checkcast net/minecraft/world/entity/LivingEntity
    //   1408: astore #26
    //   1410: aload #26
    //   1412: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1415: invokevirtual m_5776_ : ()Z
    //   1418: ifne -> 1457
    //   1421: aload #26
    //   1423: new net/minecraft/world/effect/MobEffectInstance
    //   1426: dup
    //   1427: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STUN : Lnet/minecraftforge/registries/RegistryObject;
    //   1430: invokevirtual get : ()Ljava/lang/Object;
    //   1433: checkcast net/minecraft/world/effect/MobEffect
    //   1436: dload #21
    //   1438: invokestatic ceil : (D)D
    //   1441: d2i
    //   1442: dload #15
    //   1444: invokestatic round : (D)J
    //   1447: l2i
    //   1448: iconst_0
    //   1449: iconst_0
    //   1450: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1453: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1456: pop
    //   1457: aload #7
    //   1459: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1462: ldc 'PRESS_M'
    //   1464: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1467: ifeq -> 1680
    //   1470: iload #8
    //   1472: ifeq -> 1529
    //   1475: aload #7
    //   1477: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1480: ldc 'CursedSpirit'
    //   1482: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1485: ifeq -> 1494
    //   1488: ldc2_w 5.0
    //   1491: goto -> 1497
    //   1494: ldc2_w 10.0
    //   1497: dstore #19
    //   1499: dload #19
    //   1501: dload #13
    //   1503: ddiv
    //   1504: dstore #19
    //   1506: dload #19
    //   1508: dstore #25
    //   1510: aload #7
    //   1512: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1515: aconst_null
    //   1516: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1519: dload #25
    //   1521: <illegal opcode> accept : (D)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1526: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1529: aload #7
    //   1531: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   1534: ifne -> 1567
    //   1537: aload #7
    //   1539: instanceof net/minecraft/world/entity/LivingEntity
    //   1542: ifeq -> 1567
    //   1545: aload #7
    //   1547: checkcast net/minecraft/world/entity/LivingEntity
    //   1550: astore #25
    //   1552: aload #25
    //   1554: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1557: invokevirtual get : ()Ljava/lang/Object;
    //   1560: checkcast net/minecraft/world/effect/MobEffect
    //   1563: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1566: pop
    //   1567: aload #7
    //   1569: instanceof net/minecraft/world/entity/LivingEntity
    //   1572: ifeq -> 1680
    //   1575: aload #7
    //   1577: checkcast net/minecraft/world/entity/LivingEntity
    //   1580: astore #25
    //   1582: aload #25
    //   1584: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1587: invokevirtual m_5776_ : ()Z
    //   1590: ifne -> 1680
    //   1593: aload #25
    //   1595: new net/minecraft/world/effect/MobEffectInstance
    //   1598: dup
    //   1599: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FATIGUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1602: invokevirtual get : ()Ljava/lang/Object;
    //   1605: checkcast net/minecraft/world/effect/MobEffect
    //   1608: aload #7
    //   1610: instanceof net/minecraft/world/entity/LivingEntity
    //   1613: ifeq -> 1660
    //   1616: aload #7
    //   1618: checkcast net/minecraft/world/entity/LivingEntity
    //   1621: astore #26
    //   1623: aload #26
    //   1625: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FATIGUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1628: invokevirtual get : ()Ljava/lang/Object;
    //   1631: checkcast net/minecraft/world/effect/MobEffect
    //   1634: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1637: ifeq -> 1660
    //   1640: aload #26
    //   1642: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FATIGUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1645: invokevirtual get : ()Ljava/lang/Object;
    //   1648: checkcast net/minecraft/world/effect/MobEffect
    //   1651: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1654: invokevirtual m_19557_ : ()I
    //   1657: goto -> 1661
    //   1660: iconst_0
    //   1661: bipush #20
    //   1663: iadd
    //   1664: sipush #6000
    //   1667: invokestatic min : (II)I
    //   1670: iconst_0
    //   1671: iconst_0
    //   1672: iconst_0
    //   1673: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1676: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1679: pop
    //   1680: aload #7
    //   1682: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1685: ldc 'PRESS_M'
    //   1687: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1690: ifeq -> 2019
    //   1693: aload #7
    //   1695: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1698: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1701: new net/minecraft/resources/ResourceLocation
    //   1704: dup
    //   1705: ldc_w 'jujutsucraft:can_use_reverse_cursed_technique_output'
    //   1708: invokespecial <init> : (Ljava/lang/String;)V
    //   1711: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1714: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1717: ifeq -> 2019
    //   1720: aload #7
    //   1722: invokevirtual m_20205_ : ()F
    //   1725: fconst_1
    //   1726: fmul
    //   1727: f2d
    //   1728: dstore #17
    //   1730: new net/minecraft/world/phys/Vec3
    //   1733: dup
    //   1734: aload #7
    //   1736: invokevirtual m_20185_ : ()D
    //   1739: aload #7
    //   1741: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1744: getfield f_82479_ : D
    //   1747: dload #17
    //   1749: dmul
    //   1750: dadd
    //   1751: aload #7
    //   1753: invokevirtual m_20186_ : ()D
    //   1756: aload #7
    //   1758: invokevirtual m_20206_ : ()F
    //   1761: f2d
    //   1762: ldc2_w 0.9
    //   1765: dmul
    //   1766: dadd
    //   1767: aload #7
    //   1769: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1772: getfield f_82480_ : D
    //   1775: dload #17
    //   1777: dmul
    //   1778: dadd
    //   1779: aload #7
    //   1781: invokevirtual m_20189_ : ()D
    //   1784: aload #7
    //   1786: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1789: getfield f_82481_ : D
    //   1792: dload #17
    //   1794: dmul
    //   1795: dadd
    //   1796: invokespecial <init> : (DDD)V
    //   1799: astore #25
    //   1801: aload_0
    //   1802: ldc net/minecraft/world/entity/Entity
    //   1804: new net/minecraft/world/phys/AABB
    //   1807: dup
    //   1808: aload #25
    //   1810: aload #25
    //   1812: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1815: dload #17
    //   1817: ldc2_w 3.0
    //   1820: dmul
    //   1821: ldc2_w 2.0
    //   1824: ddiv
    //   1825: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1828: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1833: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1838: astore #26
    //   1840: aload #26
    //   1842: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1847: astore #27
    //   1849: aload #27
    //   1851: invokeinterface hasNext : ()Z
    //   1856: ifeq -> 2019
    //   1859: aload #27
    //   1861: invokeinterface next : ()Ljava/lang/Object;
    //   1866: checkcast net/minecraft/world/entity/Entity
    //   1869: astore #28
    //   1871: aload #28
    //   1873: instanceof net/minecraft/world/entity/LivingEntity
    //   1876: ifeq -> 2016
    //   1879: aload #28
    //   1881: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1884: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1887: new net/minecraft/resources/ResourceLocation
    //   1890: dup
    //   1891: ldc 'forge:not_living'
    //   1893: invokespecial <init> : (Ljava/lang/String;)V
    //   1896: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1899: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1902: ifne -> 2016
    //   1905: aload #7
    //   1907: aload #28
    //   1909: if_acmpeq -> 2016
    //   1912: iconst_0
    //   1913: istore #9
    //   1915: aload_0
    //   1916: aload #7
    //   1918: aload #28
    //   1920: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1923: ifeq -> 1945
    //   1926: aload #28
    //   1928: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1931: ldc 'CursedSpirit'
    //   1933: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1936: ifeq -> 1961
    //   1939: iconst_1
    //   1940: istore #9
    //   1942: goto -> 1961
    //   1945: aload #28
    //   1947: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1950: ldc 'CursedSpirit'
    //   1952: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1955: ifne -> 1961
    //   1958: iconst_1
    //   1959: istore #9
    //   1961: iload #9
    //   1963: ifeq -> 2016
    //   1966: aload #28
    //   1968: instanceof net/minecraft/world/entity/LivingEntity
    //   1971: ifeq -> 2016
    //   1974: aload #28
    //   1976: checkcast net/minecraft/world/entity/LivingEntity
    //   1979: astore #29
    //   1981: aload #29
    //   1983: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1986: invokevirtual m_5776_ : ()Z
    //   1989: ifne -> 2016
    //   1992: aload #29
    //   1994: new net/minecraft/world/effect/MobEffectInstance
    //   1997: dup
    //   1998: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2001: invokevirtual get : ()Ljava/lang/Object;
    //   2004: checkcast net/minecraft/world/effect/MobEffect
    //   2007: iconst_2
    //   2008: iconst_0
    //   2009: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;II)V
    //   2012: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2015: pop
    //   2016: goto -> 1849
    //   2019: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #31	-> 0
    //   #32	-> 5
    //   #33	-> 6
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
    //   #44	-> 62
    //   #45	-> 77
    //   #47	-> 95
    //   #48	-> 102
    //   #49	-> 177
    //   #50	-> 185
    //   #51	-> 241
    //   #52	-> 256
    //   #53	-> 259
    //   #54	-> 290
    //   #55	-> 295
    //   #56	-> 349
    //   #57	-> 387
    //   #58	-> 400
    //   #61	-> 407
    //   #62	-> 411
    //   #63	-> 430
    //   #64	-> 481
    //   #63	-> 522
    //   #67	-> 526
    //   #70	-> 532
    //   #71	-> 564
    //   #72	-> 614
    //   #73	-> 617
    //   #74	-> 625
    //   #75	-> 638
    //   #76	-> 669
    //   #77	-> 682
    //   #78	-> 713
    //   #79	-> 734
    //   #80	-> 760
    //   #81	-> 765
    //   #82	-> 776
    //   #86	-> 781
    //   #87	-> 786
    //   #88	-> 793
    //   #89	-> 804
    //   #90	-> 817
    //   #91	-> 866
    //   #90	-> 877
    //   #94	-> 881
    //   #95	-> 913
    //   #96	-> 939
    //   #97	-> 983
    //   #98	-> 1027
    //   #99	-> 1043
    //   #101	-> 1061
    //   #103	-> 1067
    //   #104	-> 1082
    //   #105	-> 1091
    //   #106	-> 1108
    //   #107	-> 1134
    //   #111	-> 1164
    //   #112	-> 1196
    //   #113	-> 1252
    //   #114	-> 1308
    //   #115	-> 1324
    //   #117	-> 1342
    //   #119	-> 1348
    //   #120	-> 1363
    //   #121	-> 1378
    //   #122	-> 1395
    //   #123	-> 1421
    //   #126	-> 1457
    //   #127	-> 1470
    //   #128	-> 1475
    //   #129	-> 1499
    //   #130	-> 1506
    //   #131	-> 1510
    //   #135	-> 1529
    //   #136	-> 1537
    //   #137	-> 1552
    //   #139	-> 1567
    //   #140	-> 1593
    //   #141	-> 1608
    //   #140	-> 1676
    //   #145	-> 1680
    //   #146	-> 1693
    //   #147	-> 1720
    //   #149	-> 1730
    //   #150	-> 1801
    //   #151	-> 1840
    //   #152	-> 1871
    //   #153	-> 1905
    //   #154	-> 1912
    //   #155	-> 1915
    //   #156	-> 1926
    //   #157	-> 1939
    //   #160	-> 1945
    //   #161	-> 1958
    //   #164	-> 1961
    //   #165	-> 1966
    //   #166	-> 1992
    //   #170	-> 2016
    //   #176	-> 2019
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   77	15	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   118	37	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   200	38	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   310	8	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   335	8	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   364	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   411	115	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   547	8	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   638	31	25	_level	Lnet/minecraft/server/level/ServerLevel;
    //   682	31	25	_level	Lnet/minecraft/server/level/ServerLevel;
    //   726	34	25	_level	Lnet/minecraft/world/level/Level;
    //   817	64	25	_level	Lnet/minecraft/server/level/ServerLevel;
    //   896	17	25	_livEnt29	Lnet/minecraft/world/entity/LivingEntity;
    //   954	26	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   998	26	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1082	9	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1123	41	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   928	236	26	_livEnt30	Lnet/minecraft/world/entity/LivingEntity;
    //   1211	38	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1267	38	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1363	15	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1410	47	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1179	278	25	_livEnt35	Lnet/minecraft/world/entity/LivingEntity;
    //   1510	19	25	finalAmount	D
    //   1552	15	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1623	37	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1582	98	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1981	35	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1871	145	28	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1801	218	25	_center	Lnet/minecraft/world/phys/Vec3;
    //   1840	179	26	_entfound	Ljava/util/List;
    //   0	2020	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2020	1	x	D
    //   0	2020	3	y	D
    //   0	2020	5	z	D
    //   0	2020	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2011	8	Player	Z
    //   12	2008	9	using	Z
    //   15	2005	10	heal	Z
    //   18	2002	11	effectLevel	D
    //   21	1999	13	fatigue	D
    //   24	1996	15	old_level	D
    //   27	1993	17	distance	D
    //   30	1990	19	Amount	D
    //   33	1987	21	old_tick	D
    //   36	1984	23	NUM1	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1840	179	26	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ReverseCursedTechniqueOnEffectActiveTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */