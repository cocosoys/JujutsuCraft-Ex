package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class UnlimitedVoidActiveProcedure {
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
    //   30: dconst_0
    //   31: dstore #19
    //   33: dconst_0
    //   34: dstore #21
    //   36: dconst_0
    //   37: dstore #23
    //   39: dconst_0
    //   40: dstore #25
    //   42: dconst_0
    //   43: dstore #27
    //   45: dconst_0
    //   46: dstore #29
    //   48: dconst_0
    //   49: dstore #31
    //   51: dconst_0
    //   52: dstore #33
    //   54: dconst_0
    //   55: dstore #35
    //   57: dconst_0
    //   58: dstore #37
    //   60: dconst_0
    //   61: dstore #39
    //   63: aload_0
    //   64: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   67: getfield DomainExpansionRadius : D
    //   70: ldc2_w 2.0
    //   73: dmul
    //   74: dstore #7
    //   76: aload_1
    //   77: instanceof net/minecraft/world/entity/LivingEntity
    //   80: ifeq -> 127
    //   83: aload_1
    //   84: checkcast net/minecraft/world/entity/LivingEntity
    //   87: astore #41
    //   89: aload #41
    //   91: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   94: invokevirtual get : ()Ljava/lang/Object;
    //   97: checkcast net/minecraft/world/effect/MobEffect
    //   100: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   103: ifeq -> 127
    //   106: aload #41
    //   108: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   111: invokevirtual get : ()Ljava/lang/Object;
    //   114: checkcast net/minecraft/world/effect/MobEffect
    //   117: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   120: invokevirtual m_19557_ : ()I
    //   123: i2d
    //   124: goto -> 128
    //   127: dconst_0
    //   128: dstore #5
    //   130: aload_1
    //   131: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   134: ldc 'x_pos_doma'
    //   136: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   139: dstore #29
    //   141: aload_1
    //   142: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   145: ldc 'y_pos_doma'
    //   147: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   150: dstore #31
    //   152: aload_1
    //   153: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   156: ldc 'z_pos_doma'
    //   158: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   161: dstore #33
    //   163: dload #5
    //   165: ldc2_w 5.0
    //   168: drem
    //   169: dconst_0
    //   170: dcmpl
    //   171: ifeq -> 186
    //   174: aload_1
    //   175: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   178: ldc 'StartDomainAttack'
    //   180: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   183: ifeq -> 870
    //   186: aload_1
    //   187: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   190: ldc 'Failed'
    //   192: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   195: ifne -> 870
    //   198: aload_1
    //   199: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   202: ldc 'StartDomainAttack'
    //   204: iconst_0
    //   205: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   208: aload_1
    //   209: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   212: ldc 'onlyLiving'
    //   214: iconst_1
    //   215: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   218: new net/minecraft/world/phys/Vec3
    //   221: dup
    //   222: dload #29
    //   224: dload #31
    //   226: dload #33
    //   228: invokespecial <init> : (DDD)V
    //   231: astore #41
    //   233: aload_0
    //   234: ldc net/minecraft/world/entity/Entity
    //   236: new net/minecraft/world/phys/AABB
    //   239: dup
    //   240: aload #41
    //   242: aload #41
    //   244: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   247: dload #7
    //   249: ldc2_w 2.0
    //   252: ddiv
    //   253: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   256: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   261: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   266: astore #42
    //   268: aload #42
    //   270: invokeinterface iterator : ()Ljava/util/Iterator;
    //   275: astore #43
    //   277: aload #43
    //   279: invokeinterface hasNext : ()Z
    //   284: ifeq -> 752
    //   287: aload #43
    //   289: invokeinterface next : ()Ljava/lang/Object;
    //   294: checkcast net/minecraft/world/entity/Entity
    //   297: astore #44
    //   299: aload_1
    //   300: aload #44
    //   302: if_acmpeq -> 749
    //   305: aload_0
    //   306: aload_1
    //   307: aload #44
    //   309: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   312: ifeq -> 749
    //   315: aload #44
    //   317: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   320: ldc 'CursedSpirit'
    //   322: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   325: ifeq -> 336
    //   328: ldc2_w 150.0
    //   331: dstore #23
    //   333: goto -> 395
    //   336: ldc2_w 350.0
    //   339: dstore #23
    //   341: aload #44
    //   343: instanceof net/minecraft/world/entity/LivingEntity
    //   346: ifeq -> 395
    //   349: aload #44
    //   351: checkcast net/minecraft/world/entity/LivingEntity
    //   354: astore #45
    //   356: aload #45
    //   358: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   361: invokevirtual m_5776_ : ()Z
    //   364: ifne -> 395
    //   367: aload #45
    //   369: new net/minecraft/world/effect/MobEffectInstance
    //   372: dup
    //   373: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.BRAIN_DAMAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   376: invokevirtual get : ()Ljava/lang/Object;
    //   379: checkcast net/minecraft/world/effect/MobEffect
    //   382: sipush #6000
    //   385: iconst_4
    //   386: iconst_0
    //   387: iconst_0
    //   388: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   391: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   394: pop
    //   395: aload #44
    //   397: instanceof net/minecraft/world/entity/LivingEntity
    //   400: ifeq -> 444
    //   403: aload #44
    //   405: checkcast net/minecraft/world/entity/LivingEntity
    //   408: astore #45
    //   410: aload #45
    //   412: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   415: invokevirtual m_5776_ : ()Z
    //   418: ifne -> 444
    //   421: aload #45
    //   423: new net/minecraft/world/effect/MobEffectInstance
    //   426: dup
    //   427: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   430: dload #23
    //   432: d2i
    //   433: bipush #99
    //   435: iconst_0
    //   436: iconst_0
    //   437: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   440: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   443: pop
    //   444: aload #44
    //   446: instanceof net/minecraft/world/entity/LivingEntity
    //   449: ifeq -> 493
    //   452: aload #44
    //   454: checkcast net/minecraft/world/entity/LivingEntity
    //   457: astore #45
    //   459: aload #45
    //   461: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   464: invokevirtual m_5776_ : ()Z
    //   467: ifne -> 493
    //   470: aload #45
    //   472: new net/minecraft/world/effect/MobEffectInstance
    //   475: dup
    //   476: getstatic net/minecraft/world/effect/MobEffects.f_19610_ : Lnet/minecraft/world/effect/MobEffect;
    //   479: dload #23
    //   481: d2i
    //   482: bipush #99
    //   484: iconst_0
    //   485: iconst_0
    //   486: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   489: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   492: pop
    //   493: aload #44
    //   495: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   498: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   501: new net/minecraft/resources/ResourceLocation
    //   504: dup
    //   505: ldc 'jujutsucraft:ranged_ammo'
    //   507: invokespecial <init> : (Ljava/lang/String;)V
    //   510: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   513: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   516: ifne -> 749
    //   519: aload #44
    //   521: instanceof net/minecraft/world/entity/LivingEntity
    //   524: ifeq -> 568
    //   527: aload #44
    //   529: checkcast net/minecraft/world/entity/LivingEntity
    //   532: astore #45
    //   534: aload #45
    //   536: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   539: invokevirtual m_5776_ : ()Z
    //   542: ifne -> 568
    //   545: aload #45
    //   547: new net/minecraft/world/effect/MobEffectInstance
    //   550: dup
    //   551: getstatic net/minecraft/world/effect/MobEffects.f_19613_ : Lnet/minecraft/world/effect/MobEffect;
    //   554: dload #23
    //   556: d2i
    //   557: bipush #99
    //   559: iconst_0
    //   560: iconst_0
    //   561: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   564: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   567: pop
    //   568: aload #44
    //   570: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   573: ldc 'skill'
    //   575: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   578: ldc2_w -999.0
    //   581: dcmpl
    //   582: ifeq -> 615
    //   585: aload #44
    //   587: instanceof net/minecraft/world/entity/LivingEntity
    //   590: ifeq -> 615
    //   593: aload #44
    //   595: checkcast net/minecraft/world/entity/LivingEntity
    //   598: astore #45
    //   600: aload #45
    //   602: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   605: invokevirtual get : ()Ljava/lang/Object;
    //   608: checkcast net/minecraft/world/effect/MobEffect
    //   611: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   614: pop
    //   615: aload #44
    //   617: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   620: ldc 'skill'
    //   622: ldc2_w -999.0
    //   625: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   628: aload #44
    //   630: instanceof net/minecraft/world/entity/LivingEntity
    //   633: ifeq -> 682
    //   636: aload #44
    //   638: checkcast net/minecraft/world/entity/LivingEntity
    //   641: astore #45
    //   643: aload #45
    //   645: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   648: invokevirtual m_5776_ : ()Z
    //   651: ifne -> 682
    //   654: aload #45
    //   656: new net/minecraft/world/effect/MobEffectInstance
    //   659: dup
    //   660: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   663: invokevirtual get : ()Ljava/lang/Object;
    //   666: checkcast net/minecraft/world/effect/MobEffect
    //   669: dload #23
    //   671: d2i
    //   672: iconst_0
    //   673: iconst_0
    //   674: iconst_0
    //   675: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   678: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   681: pop
    //   682: aload #44
    //   684: instanceof net/minecraft/world/entity/LivingEntity
    //   687: ifeq -> 736
    //   690: aload #44
    //   692: checkcast net/minecraft/world/entity/LivingEntity
    //   695: astore #45
    //   697: aload #45
    //   699: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   702: invokevirtual m_5776_ : ()Z
    //   705: ifne -> 736
    //   708: aload #45
    //   710: new net/minecraft/world/effect/MobEffectInstance
    //   713: dup
    //   714: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   717: invokevirtual get : ()Ljava/lang/Object;
    //   720: checkcast net/minecraft/world/effect/MobEffect
    //   723: dload #23
    //   725: d2i
    //   726: iconst_0
    //   727: iconst_0
    //   728: iconst_0
    //   729: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   732: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   735: pop
    //   736: aload #44
    //   738: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   741: ldc 'skill'
    //   743: ldc2_w -999.0
    //   746: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   749: goto -> 277
    //   752: aload_1
    //   753: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   756: ldc 'onlyLiving'
    //   758: iconst_0
    //   759: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   762: invokestatic random : ()D
    //   765: ldc2_w 0.1
    //   768: dcmpg
    //   769: ifge -> 870
    //   772: invokestatic random : ()D
    //   775: ldc2_w 360.0
    //   778: dmul
    //   779: invokestatic toRadians : (D)D
    //   782: dstore #23
    //   784: dload #7
    //   786: ldc2_w 0.5
    //   789: dmul
    //   790: ldc2_w 6.0
    //   793: dsub
    //   794: dstore #27
    //   796: dload #29
    //   798: dload #23
    //   800: invokestatic sin : (D)D
    //   803: dload #27
    //   805: dmul
    //   806: dadd
    //   807: dstore #11
    //   809: dload #31
    //   811: ldc2_w 2.0
    //   814: dadd
    //   815: dstore #25
    //   817: dload #33
    //   819: dload #23
    //   821: invokestatic cos : (D)D
    //   824: dload #27
    //   826: dmul
    //   827: dadd
    //   828: dstore #13
    //   830: aload_0
    //   831: instanceof net/minecraft/server/level/ServerLevel
    //   834: ifeq -> 870
    //   837: aload_0
    //   838: checkcast net/minecraft/server/level/ServerLevel
    //   841: astore #41
    //   843: aload #41
    //   845: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_UNLIMITED_VOID : Lnet/minecraftforge/registries/RegistryObject;
    //   848: invokevirtual get : ()Ljava/lang/Object;
    //   851: checkcast net/minecraft/core/particles/SimpleParticleType
    //   854: dload #11
    //   856: dload #25
    //   858: dload #13
    //   860: bipush #10
    //   862: dconst_1
    //   863: dconst_1
    //   864: dconst_1
    //   865: dconst_0
    //   866: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   869: pop
    //   870: dload #7
    //   872: ldc2_w 0.5
    //   875: dmul
    //   876: ldc2_w 8.0
    //   879: dsub
    //   880: dstore #17
    //   882: invokestatic random : ()D
    //   885: ldc2_w 360.0
    //   888: dmul
    //   889: invokestatic toRadians : (D)D
    //   892: dstore #15
    //   894: invokestatic random : ()D
    //   897: ldc2_w 0.5
    //   900: dsub
    //   901: ldc2_w 180.0
    //   904: dmul
    //   905: invokestatic toRadians : (D)D
    //   908: dstore #21
    //   910: invokestatic random : ()D
    //   913: ldc2_w 0.5
    //   916: dcmpg
    //   917: ifge -> 924
    //   920: iconst_1
    //   921: goto -> 925
    //   924: iconst_0
    //   925: istore_2
    //   926: iconst_0
    //   927: istore #41
    //   929: iload #41
    //   931: bipush #72
    //   933: if_icmpge -> 1227
    //   936: invokestatic random : ()D
    //   939: ldc2_w 0.25
    //   942: dcmpg
    //   943: ifge -> 1206
    //   946: iload_2
    //   947: ifeq -> 1047
    //   950: dload #29
    //   952: dload #19
    //   954: invokestatic cos : (D)D
    //   957: dload #21
    //   959: invokestatic cos : (D)D
    //   962: dload #15
    //   964: invokestatic sin : (D)D
    //   967: dload #21
    //   969: invokestatic sin : (D)D
    //   972: dmul
    //   973: invokestatic abs : (D)D
    //   976: dadd
    //   977: dmul
    //   978: dload #17
    //   980: dmul
    //   981: dadd
    //   982: dstore #11
    //   984: dload #31
    //   986: dload #19
    //   988: invokestatic sin : (D)D
    //   991: dload #21
    //   993: invokestatic sin : (D)D
    //   996: dmul
    //   997: ldc2_w -1.0
    //   1000: dmul
    //   1001: dload #17
    //   1003: dmul
    //   1004: invokestatic abs : (D)D
    //   1007: dadd
    //   1008: dstore #25
    //   1010: dload #33
    //   1012: dload #19
    //   1014: invokestatic sin : (D)D
    //   1017: dload #21
    //   1019: invokestatic cos : (D)D
    //   1022: dload #15
    //   1024: invokestatic cos : (D)D
    //   1027: dload #21
    //   1029: invokestatic sin : (D)D
    //   1032: dmul
    //   1033: invokestatic abs : (D)D
    //   1036: dadd
    //   1037: dmul
    //   1038: dload #17
    //   1040: dmul
    //   1041: dadd
    //   1042: dstore #13
    //   1044: goto -> 1101
    //   1047: dload #29
    //   1049: dload #19
    //   1051: invokestatic cos : (D)D
    //   1054: dload #21
    //   1056: invokestatic cos : (D)D
    //   1059: dmul
    //   1060: dload #17
    //   1062: dmul
    //   1063: dadd
    //   1064: dstore #11
    //   1066: dload #31
    //   1068: dload #19
    //   1070: invokestatic sin : (D)D
    //   1073: dload #17
    //   1075: dmul
    //   1076: invokestatic abs : (D)D
    //   1079: dadd
    //   1080: dstore #25
    //   1082: dload #33
    //   1084: dload #19
    //   1086: invokestatic cos : (D)D
    //   1089: dload #21
    //   1091: invokestatic sin : (D)D
    //   1094: dmul
    //   1095: dload #17
    //   1097: dmul
    //   1098: dadd
    //   1099: dstore #13
    //   1101: aload_1
    //   1102: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1105: ldc 'Failed'
    //   1107: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1110: ifne -> 1163
    //   1113: dload #5
    //   1115: ldc2_w 40.0
    //   1118: drem
    //   1119: dconst_0
    //   1120: dcmpl
    //   1121: ifne -> 1163
    //   1124: aload_0
    //   1125: instanceof net/minecraft/server/level/ServerLevel
    //   1128: ifeq -> 1163
    //   1131: aload_0
    //   1132: checkcast net/minecraft/server/level/ServerLevel
    //   1135: astore #42
    //   1137: aload #42
    //   1139: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_UNLIMITED_VOID : Lnet/minecraftforge/registries/RegistryObject;
    //   1142: invokevirtual get : ()Ljava/lang/Object;
    //   1145: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1148: dload #11
    //   1150: dload #25
    //   1152: dload #13
    //   1154: iconst_1
    //   1155: dconst_1
    //   1156: dconst_1
    //   1157: dconst_1
    //   1158: dconst_0
    //   1159: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1162: pop
    //   1163: invokestatic random : ()D
    //   1166: ldc2_w 0.5
    //   1169: dcmpg
    //   1170: ifge -> 1206
    //   1173: aload_0
    //   1174: instanceof net/minecraft/server/level/ServerLevel
    //   1177: ifeq -> 1206
    //   1180: aload_0
    //   1181: checkcast net/minecraft/server/level/ServerLevel
    //   1184: astore #42
    //   1186: aload #42
    //   1188: getstatic net/minecraft/core/particles/ParticleTypes.f_123810_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1191: dload #11
    //   1193: dload #25
    //   1195: dload #13
    //   1197: iconst_1
    //   1198: dconst_1
    //   1199: dconst_1
    //   1200: dconst_1
    //   1201: dconst_0
    //   1202: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1205: pop
    //   1206: dload #19
    //   1208: ldc2_w 10.0
    //   1211: invokestatic random : ()D
    //   1214: dmul
    //   1215: invokestatic toRadians : (D)D
    //   1218: dadd
    //   1219: dstore #19
    //   1221: iinc #41, 1
    //   1224: goto -> 929
    //   1227: ldc2_w 90.0
    //   1230: dload #5
    //   1232: ldc2_w 4.0
    //   1235: drem
    //   1236: dmul
    //   1237: invokestatic toRadians : (D)D
    //   1240: dstore #9
    //   1242: ldc2_w 4.0
    //   1245: dload #5
    //   1247: dmul
    //   1248: dload #7
    //   1250: ldc2_w 0.5
    //   1253: dmul
    //   1254: ldc2_w 5.0
    //   1257: dsub
    //   1258: drem
    //   1259: dstore_3
    //   1260: iconst_0
    //   1261: istore #41
    //   1263: iload #41
    //   1265: iconst_5
    //   1266: if_icmpge -> 1439
    //   1269: iconst_0
    //   1270: istore #42
    //   1272: iload #42
    //   1274: bipush #72
    //   1276: if_icmpge -> 1429
    //   1279: dload #9
    //   1281: ldc2_w 10.0
    //   1284: invokestatic random : ()D
    //   1287: dmul
    //   1288: invokestatic toRadians : (D)D
    //   1291: dadd
    //   1292: dstore #9
    //   1294: invokestatic random : ()D
    //   1297: ldc2_w 0.025
    //   1300: dcmpg
    //   1301: ifge -> 1423
    //   1304: dload #29
    //   1306: dload #9
    //   1308: invokestatic cos : (D)D
    //   1311: dload_3
    //   1312: dmul
    //   1313: dadd
    //   1314: dstore #11
    //   1316: dload #31
    //   1318: ldc2_w 0.25
    //   1321: dadd
    //   1322: dstore #25
    //   1324: dload #33
    //   1326: dload #9
    //   1328: invokestatic sin : (D)D
    //   1331: dload_3
    //   1332: dmul
    //   1333: dadd
    //   1334: dstore #13
    //   1336: aload_0
    //   1337: ldc2_w 0.5
    //   1340: dconst_1
    //   1341: dconst_0
    //   1342: dconst_1
    //   1343: dconst_1
    //   1344: dload_3
    //   1345: dload #7
    //   1347: ldc2_w 0.5
    //   1350: dmul
    //   1351: ldc2_w 5.0
    //   1354: dsub
    //   1355: ddiv
    //   1356: dsub
    //   1357: dmul
    //   1358: dload #11
    //   1360: dload #29
    //   1362: dload #9
    //   1364: invokestatic cos : (D)D
    //   1367: dload_3
    //   1368: dconst_1
    //   1369: dadd
    //   1370: dmul
    //   1371: dadd
    //   1372: dload #25
    //   1374: dload #31
    //   1376: ldc2_w 0.25
    //   1379: dadd
    //   1380: invokestatic random : ()D
    //   1383: ldc2_w 0.25
    //   1386: dmul
    //   1387: dconst_1
    //   1388: dmul
    //   1389: dload_3
    //   1390: dload #7
    //   1392: ldc2_w 0.5
    //   1395: dmul
    //   1396: ldc2_w 5.0
    //   1399: dsub
    //   1400: ddiv
    //   1401: dmul
    //   1402: dadd
    //   1403: dload #13
    //   1405: dload #33
    //   1407: dload #9
    //   1409: invokestatic sin : (D)D
    //   1412: dload_3
    //   1413: dconst_1
    //   1414: dadd
    //   1415: dmul
    //   1416: dadd
    //   1417: ldc_w 'minecraft:end_rod'
    //   1420: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1423: iinc #42, 1
    //   1426: goto -> 1272
    //   1429: dload_3
    //   1430: dconst_1
    //   1431: dadd
    //   1432: dstore_3
    //   1433: iinc #41, 1
    //   1436: goto -> 1263
    //   1439: return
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
    //   #37	-> 33
    //   #38	-> 36
    //   #39	-> 39
    //   #40	-> 42
    //   #41	-> 45
    //   #42	-> 48
    //   #43	-> 51
    //   #44	-> 54
    //   #45	-> 57
    //   #46	-> 60
    //   #47	-> 63
    //   #48	-> 76
    //   #49	-> 130
    //   #50	-> 141
    //   #51	-> 152
    //   #52	-> 163
    //   #53	-> 198
    //   #54	-> 208
    //   #56	-> 218
    //   #57	-> 233
    //   #58	-> 268
    //   #59	-> 299
    //   #60	-> 305
    //   #61	-> 315
    //   #62	-> 328
    //   #64	-> 336
    //   #65	-> 341
    //   #66	-> 367
    //   #68	-> 395
    //   #69	-> 421
    //   #70	-> 444
    //   #71	-> 470
    //   #72	-> 493
    //   #73	-> 519
    //   #74	-> 545
    //   #75	-> 568
    //   #76	-> 585
    //   #77	-> 600
    //   #79	-> 615
    //   #80	-> 628
    //   #81	-> 654
    //   #82	-> 682
    //   #83	-> 708
    //   #84	-> 736
    //   #88	-> 749
    //   #90	-> 752
    //   #91	-> 762
    //   #92	-> 772
    //   #93	-> 784
    //   #94	-> 796
    //   #95	-> 809
    //   #96	-> 817
    //   #97	-> 830
    //   #98	-> 843
    //   #101	-> 870
    //   #102	-> 882
    //   #103	-> 894
    //   #104	-> 910
    //   #105	-> 926
    //   #106	-> 936
    //   #107	-> 946
    //   #108	-> 950
    //   #109	-> 984
    //   #110	-> 1010
    //   #112	-> 1047
    //   #113	-> 1066
    //   #114	-> 1082
    //   #116	-> 1101
    //   #117	-> 1113
    //   #118	-> 1124
    //   #119	-> 1137
    //   #122	-> 1163
    //   #123	-> 1173
    //   #124	-> 1186
    //   #127	-> 1206
    //   #105	-> 1221
    //   #129	-> 1227
    //   #130	-> 1242
    //   #131	-> 1260
    //   #132	-> 1269
    //   #133	-> 1279
    //   #134	-> 1294
    //   #135	-> 1304
    //   #136	-> 1316
    //   #137	-> 1324
    //   #138	-> 1336
    //   #139	-> 1409
    //   #138	-> 1420
    //   #132	-> 1423
    //   #142	-> 1429
    //   #131	-> 1433
    //   #144	-> 1439
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   89	38	41	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   356	39	45	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   410	34	45	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   459	34	45	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   534	34	45	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   600	15	45	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   643	39	45	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   697	39	45	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   299	450	44	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   233	519	41	_center	Lnet/minecraft/world/phys/Vec3;
    //   268	484	42	_entfound	Ljava/util/List;
    //   843	27	41	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1137	26	42	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1186	20	42	_level	Lnet/minecraft/server/level/ServerLevel;
    //   929	298	41	index0	I
    //   1272	157	42	index2	I
    //   1263	176	41	index1	I
    //   0	1440	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1440	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1433	2	logic_a	Z
    //   9	1431	3	distance	D
    //   12	1428	5	ticks	D
    //   15	1425	7	range	D
    //   18	1422	9	rad1	D
    //   21	1419	11	x_pos	D
    //   24	1416	13	z_pos	D
    //   27	1413	15	yaw	D
    //   30	1410	17	dis	D
    //   33	1407	19	rad	D
    //   36	1404	21	rad_now	D
    //   39	1401	23	num1	D
    //   42	1398	25	y_pos	D
    //   45	1395	27	num2	D
    //   48	1392	29	x_center	D
    //   51	1389	31	y_center	D
    //   54	1386	33	z_center	D
    //   57	1383	35	y_power	D
    //   60	1380	37	z_power	D
    //   63	1377	39	x_power	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   268	484	42	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\UnlimitedVoidActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */