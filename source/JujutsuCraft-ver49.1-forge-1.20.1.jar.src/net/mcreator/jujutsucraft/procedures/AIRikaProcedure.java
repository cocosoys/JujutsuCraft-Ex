package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIRikaProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: aconst_null
    //   13: astore #10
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
    //   33: aload #7
    //   35: invokevirtual m_6084_ : ()Z
    //   38: ifeq -> 2199
    //   41: aload_0
    //   42: dload_1
    //   43: dload_3
    //   44: dload #5
    //   46: aload #7
    //   48: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   51: aload #7
    //   53: instanceof net/mcreator/jujutsucraft/entity/Rika2Entity
    //   56: ifeq -> 81
    //   59: aload #7
    //   61: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   64: ldc 'cnt_connect'
    //   66: aload #7
    //   68: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   71: ldc 'cnt_connect'
    //   73: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   76: dconst_1
    //   77: dadd
    //   78: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   81: aload #7
    //   83: instanceof net/minecraft/world/entity/LivingEntity
    //   86: ifeq -> 107
    //   89: aload #7
    //   91: checkcast net/minecraft/world/entity/LivingEntity
    //   94: astore #23
    //   96: aload #23
    //   98: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   101: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   104: ifne -> 232
    //   107: aload #7
    //   109: aload #7
    //   111: invokevirtual getStepHeight : ()F
    //   114: f2d
    //   115: ldc2_w 2.4
    //   118: invokestatic max : (DD)D
    //   121: d2f
    //   122: invokevirtual m_274367_ : (F)V
    //   125: aload #7
    //   127: instanceof net/mcreator/jujutsucraft/entity/RikaEntity
    //   130: ifeq -> 184
    //   133: aload #7
    //   135: instanceof net/minecraft/world/entity/LivingEntity
    //   138: ifeq -> 181
    //   141: aload #7
    //   143: checkcast net/minecraft/world/entity/LivingEntity
    //   146: astore #24
    //   148: aload #24
    //   150: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   153: invokevirtual m_5776_ : ()Z
    //   156: ifne -> 181
    //   159: aload #24
    //   161: new net/minecraft/world/effect/MobEffectInstance
    //   164: dup
    //   165: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   168: ldc 2147483647
    //   170: bipush #20
    //   172: iconst_0
    //   173: iconst_0
    //   174: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   177: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   180: pop
    //   181: goto -> 232
    //   184: aload #7
    //   186: instanceof net/minecraft/world/entity/LivingEntity
    //   189: ifeq -> 232
    //   192: aload #7
    //   194: checkcast net/minecraft/world/entity/LivingEntity
    //   197: astore #24
    //   199: aload #24
    //   201: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   204: invokevirtual m_5776_ : ()Z
    //   207: ifne -> 232
    //   210: aload #24
    //   212: new net/minecraft/world/effect/MobEffectInstance
    //   215: dup
    //   216: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   219: ldc 2147483647
    //   221: bipush #16
    //   223: iconst_0
    //   224: iconst_0
    //   225: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   228: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   231: pop
    //   232: aload #7
    //   234: instanceof net/minecraft/world/entity/LivingEntity
    //   237: ifeq -> 258
    //   240: aload #7
    //   242: checkcast net/minecraft/world/entity/LivingEntity
    //   245: astore #23
    //   247: aload #23
    //   249: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   252: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   255: ifne -> 305
    //   258: aload #7
    //   260: instanceof net/minecraft/world/entity/LivingEntity
    //   263: ifeq -> 305
    //   266: aload #7
    //   268: checkcast net/minecraft/world/entity/LivingEntity
    //   271: astore #24
    //   273: aload #24
    //   275: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   278: invokevirtual m_5776_ : ()Z
    //   281: ifne -> 305
    //   284: aload #24
    //   286: new net/minecraft/world/effect/MobEffectInstance
    //   289: dup
    //   290: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   293: ldc 2147483647
    //   295: iconst_3
    //   296: iconst_0
    //   297: iconst_0
    //   298: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   301: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   304: pop
    //   305: aload #7
    //   307: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   310: ldc 'skill'
    //   312: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   315: dconst_0
    //   316: dcmpl
    //   317: ifne -> 2087
    //   320: aload #7
    //   322: instanceof net/mcreator/jujutsucraft/entity/Rika2Entity
    //   325: ifeq -> 365
    //   328: aload #7
    //   330: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   333: ldc 'cnt_connect'
    //   335: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   338: ldc2_w 3600.0
    //   341: dcmpl
    //   342: ifle -> 365
    //   345: aload_0
    //   346: aload #7
    //   348: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   351: ifeq -> 365
    //   354: aload #7
    //   356: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   359: ldc 'despawn_flag'
    //   361: dconst_1
    //   362: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   365: aload #7
    //   367: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   370: ldc 'despawn_flag'
    //   372: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   375: dconst_0
    //   376: dcmpl
    //   377: ifle -> 645
    //   380: aload #7
    //   382: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   385: ldc 'friend_num_worker'
    //   387: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   390: dconst_0
    //   391: dcmpl
    //   392: ifeq -> 645
    //   395: aload #7
    //   397: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   400: ldc 'cnt_target'
    //   402: dconst_0
    //   403: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   406: aload #7
    //   408: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   411: ldc 'cnt_die'
    //   413: aload #7
    //   415: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   418: ldc 'cnt_die'
    //   420: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   423: dconst_1
    //   424: dadd
    //   425: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   428: aload_0
    //   429: instanceof net/minecraft/server/level/ServerLevel
    //   432: ifeq -> 506
    //   435: aload_0
    //   436: checkcast net/minecraft/server/level/ServerLevel
    //   439: astore #23
    //   441: aload #23
    //   443: getstatic net/minecraft/core/particles/ParticleTypes.f_123783_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   446: dload_1
    //   447: dload_3
    //   448: aload #7
    //   450: invokevirtual m_20206_ : ()F
    //   453: f2d
    //   454: ldc2_w 0.5
    //   457: dmul
    //   458: dadd
    //   459: dload #5
    //   461: ldc2_w 20.0
    //   464: aload #7
    //   466: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   469: dmul
    //   470: d2i
    //   471: ldc2_w 0.25
    //   474: aload #7
    //   476: invokevirtual m_20205_ : ()F
    //   479: f2d
    //   480: dmul
    //   481: ldc2_w 0.25
    //   484: aload #7
    //   486: invokevirtual m_20206_ : ()F
    //   489: f2d
    //   490: dmul
    //   491: ldc2_w 0.25
    //   494: aload #7
    //   496: invokevirtual m_20205_ : ()F
    //   499: f2d
    //   500: dmul
    //   501: dconst_0
    //   502: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   505: pop
    //   506: aload_0
    //   507: instanceof net/minecraft/server/level/ServerLevel
    //   510: ifeq -> 584
    //   513: aload_0
    //   514: checkcast net/minecraft/server/level/ServerLevel
    //   517: astore #23
    //   519: aload #23
    //   521: getstatic net/minecraft/core/particles/ParticleTypes.f_123755_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   524: dload_1
    //   525: dload_3
    //   526: aload #7
    //   528: invokevirtual m_20206_ : ()F
    //   531: f2d
    //   532: ldc2_w 0.5
    //   535: dmul
    //   536: dadd
    //   537: dload #5
    //   539: ldc2_w 5.0
    //   542: aload #7
    //   544: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   547: dmul
    //   548: d2i
    //   549: ldc2_w 0.25
    //   552: aload #7
    //   554: invokevirtual m_20205_ : ()F
    //   557: f2d
    //   558: dmul
    //   559: ldc2_w 0.25
    //   562: aload #7
    //   564: invokevirtual m_20206_ : ()F
    //   567: f2d
    //   568: dmul
    //   569: ldc2_w 0.25
    //   572: aload #7
    //   574: invokevirtual m_20205_ : ()F
    //   577: f2d
    //   578: dmul
    //   579: dconst_0
    //   580: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   583: pop
    //   584: aload #7
    //   586: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   589: ldc 'cnt_die'
    //   591: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   594: aload #7
    //   596: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   599: ldc 'despawn_flag'
    //   601: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   604: dconst_1
    //   605: dcmpl
    //   606: ifne -> 614
    //   609: bipush #60
    //   611: goto -> 615
    //   614: iconst_5
    //   615: i2d
    //   616: dcmpl
    //   617: ifle -> 2199
    //   620: aload_0
    //   621: aload #7
    //   623: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   626: aload #7
    //   628: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   631: invokevirtual m_5776_ : ()Z
    //   634: ifne -> 2199
    //   637: aload #7
    //   639: invokevirtual m_146870_ : ()V
    //   642: goto -> 2199
    //   645: aload #7
    //   647: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   650: ldc 'flag_attack'
    //   652: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   655: istore #9
    //   657: aload #7
    //   659: instanceof net/minecraft/world/entity/Mob
    //   662: ifeq -> 680
    //   665: aload #7
    //   667: checkcast net/minecraft/world/entity/Mob
    //   670: astore #23
    //   672: aload #23
    //   674: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   677: goto -> 681
    //   680: aconst_null
    //   681: instanceof net/minecraft/world/entity/LivingEntity
    //   684: ifeq -> 704
    //   687: aload #7
    //   689: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   692: ldc 'cnt_target'
    //   694: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   697: ldc2_w 6.0
    //   700: dcmpl
    //   701: ifgt -> 709
    //   704: iload #9
    //   706: ifeq -> 1056
    //   709: aload #7
    //   711: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   714: ldc 'cnt_x'
    //   716: aload #7
    //   718: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   721: ldc 'cnt_x'
    //   723: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   726: dconst_1
    //   727: dadd
    //   728: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   731: aload #7
    //   733: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   736: ldc 'cnt_x'
    //   738: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   741: ldc2_w 10.0
    //   744: dcmpl
    //   745: ifgt -> 753
    //   748: iload #9
    //   750: ifeq -> 1067
    //   753: aload #7
    //   755: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   758: ldc 'flag_attack'
    //   760: iconst_0
    //   761: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   764: iload #9
    //   766: ifne -> 811
    //   769: invokestatic random : ()D
    //   772: ldc2_w 0.2
    //   775: dcmpg
    //   776: ifge -> 1036
    //   779: aload #7
    //   781: instanceof net/minecraft/world/entity/LivingEntity
    //   784: ifeq -> 811
    //   787: aload #7
    //   789: checkcast net/minecraft/world/entity/LivingEntity
    //   792: astore #24
    //   794: aload #24
    //   796: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   799: invokevirtual get : ()Ljava/lang/Object;
    //   802: checkcast net/minecraft/world/effect/MobEffect
    //   805: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   808: ifne -> 1036
    //   811: aload #7
    //   813: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   816: ldc 'cnt_x'
    //   818: dconst_0
    //   819: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   822: aload #7
    //   824: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   827: invokestatic random : ()D
    //   830: ldc2_w 50.0
    //   833: dmul
    //   834: invokestatic round : (D)J
    //   837: aload #7
    //   839: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   842: ldc 'friend_num_worker'
    //   844: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   847: dconst_0
    //   848: dcmpl
    //   849: ifne -> 857
    //   852: bipush #20
    //   854: goto -> 859
    //   857: bipush #100
    //   859: i2l
    //   860: ladd
    //   861: invokestatic abs : (J)J
    //   864: l2d
    //   865: dstore #11
    //   867: aload #7
    //   869: instanceof net/minecraft/world/entity/LivingEntity
    //   872: ifeq -> 924
    //   875: aload #7
    //   877: checkcast net/minecraft/world/entity/LivingEntity
    //   880: astore #25
    //   882: aload #25
    //   884: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   887: invokevirtual m_5776_ : ()Z
    //   890: ifne -> 924
    //   893: aload #25
    //   895: new net/minecraft/world/effect/MobEffectInstance
    //   898: dup
    //   899: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   902: invokevirtual get : ()Ljava/lang/Object;
    //   905: checkcast net/minecraft/world/effect/MobEffect
    //   908: dload #11
    //   910: invokestatic round : (D)J
    //   913: l2i
    //   914: iconst_0
    //   915: iconst_0
    //   916: iconst_0
    //   917: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   920: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   923: pop
    //   924: aload #7
    //   926: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   929: ldc 'friend_num_worker'
    //   931: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   934: dconst_0
    //   935: dcmpl
    //   936: ifne -> 961
    //   939: aload #7
    //   941: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   944: ldc 'skill_num'
    //   946: aload #7
    //   948: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   951: ldc 'skill_num'
    //   953: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   956: dconst_1
    //   957: dadd
    //   958: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   961: aload #7
    //   963: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   966: ldc 'skill_num'
    //   968: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   971: ldc2_w 8.0
    //   974: dcmpg
    //   975: ifge -> 1009
    //   978: aload #7
    //   980: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   983: ldc 'skill'
    //   985: invokestatic random : ()D
    //   988: ldc2_w 0.75
    //   991: dcmpg
    //   992: ifge -> 1000
    //   995: bipush #11
    //   997: goto -> 1002
    //   1000: bipush #13
    //   1002: i2d
    //   1003: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1006: goto -> 1067
    //   1009: aload #7
    //   1011: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1014: ldc 'skill'
    //   1016: ldc2_w 12.0
    //   1019: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1022: aload #7
    //   1024: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1027: ldc 'skill_num'
    //   1029: dconst_0
    //   1030: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1033: goto -> 1067
    //   1036: aload #7
    //   1038: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1041: ldc 'cnt_x'
    //   1043: dconst_0
    //   1044: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1047: aload_0
    //   1048: aload #7
    //   1050: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1053: goto -> 1067
    //   1056: aload #7
    //   1058: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1061: ldc 'cnt_x'
    //   1063: dconst_0
    //   1064: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1067: aload #7
    //   1069: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1072: ldc 'friend_num'
    //   1074: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1077: dconst_0
    //   1078: dcmpl
    //   1079: ifeq -> 2199
    //   1082: aload #7
    //   1084: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1087: invokevirtual m_46472_ : ()Lnet/minecraft/resources/ResourceKey;
    //   1090: getstatic net/minecraft/core/registries/Registries.f_256858_ : Lnet/minecraft/resources/ResourceKey;
    //   1093: new net/minecraft/resources/ResourceLocation
    //   1096: dup
    //   1097: ldc 'jujutsucraft:cursed_spirit_manipulation_dimension'
    //   1099: invokespecial <init> : (Ljava/lang/String;)V
    //   1102: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
    //   1105: if_acmpeq -> 2199
    //   1108: aload_0
    //   1109: aload #7
    //   1111: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   1114: ifeq -> 2048
    //   1117: aload_0
    //   1118: aload #7
    //   1120: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1123: ldc_w 'OWNER_UUID'
    //   1126: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1129: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   1132: astore #10
    //   1134: aload #7
    //   1136: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1139: ldc 'friend_num'
    //   1141: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1144: aload #10
    //   1146: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1149: ldc 'friend_num'
    //   1151: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1154: dcmpl
    //   1155: ifne -> 2199
    //   1158: aload #10
    //   1160: invokevirtual m_6084_ : ()Z
    //   1163: ifeq -> 2009
    //   1166: aload #10
    //   1168: invokevirtual m_20185_ : ()D
    //   1171: aload #7
    //   1173: invokevirtual m_20185_ : ()D
    //   1176: dsub
    //   1177: ldc2_w 2.0
    //   1180: invokestatic pow : (DD)D
    //   1183: aload #10
    //   1185: invokevirtual m_20186_ : ()D
    //   1188: aload #7
    //   1190: invokevirtual m_20186_ : ()D
    //   1193: dsub
    //   1194: ldc2_w 2.0
    //   1197: invokestatic pow : (DD)D
    //   1200: dadd
    //   1201: aload #10
    //   1203: invokevirtual m_20189_ : ()D
    //   1206: aload #7
    //   1208: invokevirtual m_20189_ : ()D
    //   1211: dsub
    //   1212: ldc2_w 2.0
    //   1215: invokestatic pow : (DD)D
    //   1218: dadd
    //   1219: invokestatic sqrt : (D)D
    //   1222: dstore #13
    //   1224: dload #13
    //   1226: ldc2_w 24.0
    //   1229: dcmpl
    //   1230: ifle -> 2199
    //   1233: aload #7
    //   1235: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1238: ldc_w 'canFly'
    //   1241: iconst_1
    //   1242: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1245: aload #10
    //   1247: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1250: new net/minecraft/world/level/ClipContext
    //   1253: dup
    //   1254: aload #10
    //   1256: fconst_1
    //   1257: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1260: aload #10
    //   1262: fconst_1
    //   1263: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1266: aload #10
    //   1268: fconst_1
    //   1269: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1272: ldc2_w -6.0
    //   1275: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1278: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1281: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1284: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1287: aload #10
    //   1289: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1292: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1295: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1298: invokevirtual m_123341_ : ()I
    //   1301: i2d
    //   1302: aload #10
    //   1304: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1307: new net/minecraft/world/level/ClipContext
    //   1310: dup
    //   1311: aload #10
    //   1313: fconst_1
    //   1314: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1317: aload #10
    //   1319: fconst_1
    //   1320: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1323: aload #10
    //   1325: fconst_1
    //   1326: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1329: ldc2_w -6.0
    //   1332: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1335: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1338: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1341: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1344: aload #10
    //   1346: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1349: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1352: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1355: invokevirtual m_123342_ : ()I
    //   1358: i2d
    //   1359: aload #10
    //   1361: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1364: new net/minecraft/world/level/ClipContext
    //   1367: dup
    //   1368: aload #10
    //   1370: fconst_1
    //   1371: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1374: aload #10
    //   1376: fconst_1
    //   1377: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1380: aload #10
    //   1382: fconst_1
    //   1383: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1386: ldc2_w -6.0
    //   1389: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1392: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1395: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1398: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1401: aload #10
    //   1403: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1406: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1409: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1412: invokevirtual m_123343_ : ()I
    //   1415: i2d
    //   1416: aload #7
    //   1418: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1421: aload #7
    //   1423: new net/minecraft/world/phys/Vec3
    //   1426: dup
    //   1427: aload #7
    //   1429: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1432: ldc_w 'x_power'
    //   1435: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1438: ldc2_w 0.5
    //   1441: dmul
    //   1442: aload #7
    //   1444: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1447: ldc_w 'y_power'
    //   1450: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1453: ldc2_w 0.5
    //   1456: dmul
    //   1457: aload #7
    //   1459: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1462: ldc_w 'z_power'
    //   1465: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1468: ldc2_w 0.5
    //   1471: dmul
    //   1472: invokespecial <init> : (DDD)V
    //   1475: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1478: dload #13
    //   1480: ldc2_w 36.0
    //   1483: dcmpl
    //   1484: ifle -> 2199
    //   1487: aload #7
    //   1489: astore #23
    //   1491: aload #23
    //   1493: aload #10
    //   1495: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1498: new net/minecraft/world/level/ClipContext
    //   1501: dup
    //   1502: aload #10
    //   1504: fconst_1
    //   1505: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1508: aload #10
    //   1510: fconst_1
    //   1511: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1514: aload #10
    //   1516: fconst_1
    //   1517: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1520: ldc2_w -6.0
    //   1523: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1526: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1529: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1532: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1535: aload #10
    //   1537: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1540: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1543: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1546: invokevirtual m_123341_ : ()I
    //   1549: i2d
    //   1550: aload #10
    //   1552: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1555: new net/minecraft/world/level/ClipContext
    //   1558: dup
    //   1559: aload #10
    //   1561: fconst_1
    //   1562: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1565: aload #10
    //   1567: fconst_1
    //   1568: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1571: aload #10
    //   1573: fconst_1
    //   1574: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1577: ldc2_w -6.0
    //   1580: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1583: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1586: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1589: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1592: aload #10
    //   1594: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1597: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1600: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1603: invokevirtual m_123342_ : ()I
    //   1606: i2d
    //   1607: aload #10
    //   1609: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1612: new net/minecraft/world/level/ClipContext
    //   1615: dup
    //   1616: aload #10
    //   1618: fconst_1
    //   1619: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1622: aload #10
    //   1624: fconst_1
    //   1625: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1628: aload #10
    //   1630: fconst_1
    //   1631: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1634: ldc2_w -6.0
    //   1637: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1640: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1643: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1646: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1649: aload #10
    //   1651: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1654: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1657: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1660: invokevirtual m_123343_ : ()I
    //   1663: i2d
    //   1664: invokevirtual m_6021_ : (DDD)V
    //   1667: aload #23
    //   1669: instanceof net/minecraft/server/level/ServerPlayer
    //   1672: ifeq -> 1871
    //   1675: aload #23
    //   1677: checkcast net/minecraft/server/level/ServerPlayer
    //   1680: astore #24
    //   1682: aload #24
    //   1684: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1687: aload #10
    //   1689: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1692: new net/minecraft/world/level/ClipContext
    //   1695: dup
    //   1696: aload #10
    //   1698: fconst_1
    //   1699: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1702: aload #10
    //   1704: fconst_1
    //   1705: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1708: aload #10
    //   1710: fconst_1
    //   1711: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1714: ldc2_w -6.0
    //   1717: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1720: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1723: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1726: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1729: aload #10
    //   1731: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1734: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1737: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1740: invokevirtual m_123341_ : ()I
    //   1743: i2d
    //   1744: aload #10
    //   1746: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1749: new net/minecraft/world/level/ClipContext
    //   1752: dup
    //   1753: aload #10
    //   1755: fconst_1
    //   1756: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1759: aload #10
    //   1761: fconst_1
    //   1762: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1765: aload #10
    //   1767: fconst_1
    //   1768: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1771: ldc2_w -6.0
    //   1774: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1777: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1780: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1783: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1786: aload #10
    //   1788: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1791: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1794: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1797: invokevirtual m_123342_ : ()I
    //   1800: i2d
    //   1801: aload #10
    //   1803: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1806: new net/minecraft/world/level/ClipContext
    //   1809: dup
    //   1810: aload #10
    //   1812: fconst_1
    //   1813: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1816: aload #10
    //   1818: fconst_1
    //   1819: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1822: aload #10
    //   1824: fconst_1
    //   1825: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1828: ldc2_w -6.0
    //   1831: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1834: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1837: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1840: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1843: aload #10
    //   1845: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1848: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1851: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1854: invokevirtual m_123343_ : ()I
    //   1857: i2d
    //   1858: aload #23
    //   1860: invokevirtual m_146908_ : ()F
    //   1863: aload #23
    //   1865: invokevirtual m_146909_ : ()F
    //   1868: invokevirtual m_9774_ : (DDDFF)V
    //   1871: aload #7
    //   1873: new net/minecraft/world/phys/Vec3
    //   1876: dup
    //   1877: aload #10
    //   1879: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1882: invokevirtual m_7096_ : ()D
    //   1885: aload #10
    //   1887: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1890: invokevirtual m_7098_ : ()D
    //   1893: aload #10
    //   1895: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1898: invokevirtual m_7094_ : ()D
    //   1901: invokespecial <init> : (DDD)V
    //   1904: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1907: aload #7
    //   1909: astore #23
    //   1911: aload #23
    //   1913: aload #10
    //   1915: invokevirtual m_146908_ : ()F
    //   1918: invokevirtual m_146922_ : (F)V
    //   1921: aload #23
    //   1923: aload #10
    //   1925: invokevirtual m_146909_ : ()F
    //   1928: invokevirtual m_146926_ : (F)V
    //   1931: aload #23
    //   1933: aload #23
    //   1935: invokevirtual m_146908_ : ()F
    //   1938: invokevirtual m_5618_ : (F)V
    //   1941: aload #23
    //   1943: aload #23
    //   1945: invokevirtual m_146908_ : ()F
    //   1948: invokevirtual m_5616_ : (F)V
    //   1951: aload #23
    //   1953: aload #23
    //   1955: invokevirtual m_146908_ : ()F
    //   1958: putfield f_19859_ : F
    //   1961: aload #23
    //   1963: aload #23
    //   1965: invokevirtual m_146909_ : ()F
    //   1968: putfield f_19860_ : F
    //   1971: aload #23
    //   1973: instanceof net/minecraft/world/entity/LivingEntity
    //   1976: ifeq -> 2006
    //   1979: aload #23
    //   1981: checkcast net/minecraft/world/entity/LivingEntity
    //   1984: astore #24
    //   1986: aload #24
    //   1988: aload #24
    //   1990: invokevirtual m_146908_ : ()F
    //   1993: putfield f_20884_ : F
    //   1996: aload #24
    //   1998: aload #24
    //   2000: invokevirtual m_146908_ : ()F
    //   2003: putfield f_20886_ : F
    //   2006: goto -> 2199
    //   2009: aload #7
    //   2011: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2014: ldc 'friend_num'
    //   2016: dconst_0
    //   2017: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2020: aload #7
    //   2022: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2025: ldc 'friend_num_worker'
    //   2027: dconst_0
    //   2028: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2031: aload #7
    //   2033: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2036: ldc_w 'OWNER_UUID'
    //   2039: ldc_w ''
    //   2042: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   2045: goto -> 2199
    //   2048: aload #7
    //   2050: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2053: ldc 'friend_num'
    //   2055: dconst_0
    //   2056: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2059: aload #7
    //   2061: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2064: ldc 'friend_num_worker'
    //   2066: dconst_0
    //   2067: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2070: aload #7
    //   2072: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2075: ldc_w 'OWNER_UUID'
    //   2078: ldc_w ''
    //   2081: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   2084: goto -> 2199
    //   2087: aload #7
    //   2089: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2092: ldc 'skill'
    //   2094: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2097: ldc2_w 11.0
    //   2100: dcmpl
    //   2101: ifne -> 2117
    //   2104: aload_0
    //   2105: dload_1
    //   2106: dload_3
    //   2107: dload #5
    //   2109: aload #7
    //   2111: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2114: goto -> 2174
    //   2117: aload #7
    //   2119: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2122: ldc 'skill'
    //   2124: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2127: ldc2_w 12.0
    //   2130: dcmpl
    //   2131: ifne -> 2147
    //   2134: aload_0
    //   2135: dload_1
    //   2136: dload_3
    //   2137: dload #5
    //   2139: aload #7
    //   2141: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2144: goto -> 2174
    //   2147: aload #7
    //   2149: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2152: ldc 'skill'
    //   2154: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2157: ldc2_w 13.0
    //   2160: dcmpl
    //   2161: ifne -> 2174
    //   2164: aload_0
    //   2165: dload_1
    //   2166: dload_3
    //   2167: dload #5
    //   2169: aload #7
    //   2171: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2174: aload #7
    //   2176: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2179: ldc 'skill'
    //   2181: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2184: dconst_0
    //   2185: dcmpl
    //   2186: ifne -> 2199
    //   2189: aload_0
    //   2190: dload_1
    //   2191: dload_3
    //   2192: dload #5
    //   2194: aload #7
    //   2196: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2199: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #24	-> 0
    //   #25	-> 5
    //   #26	-> 6
    //   #27	-> 9
    //   #28	-> 12
    //   #29	-> 15
    //   #30	-> 18
    //   #31	-> 21
    //   #32	-> 24
    //   #33	-> 27
    //   #34	-> 30
    //   #35	-> 33
    //   #36	-> 41
    //   #37	-> 51
    //   #38	-> 59
    //   #40	-> 81
    //   #41	-> 107
    //   #42	-> 125
    //   #43	-> 133
    //   #44	-> 159
    //   #46	-> 184
    //   #47	-> 210
    //   #50	-> 232
    //   #51	-> 258
    //   #52	-> 284
    //   #54	-> 305
    //   #55	-> 320
    //   #56	-> 328
    //   #57	-> 345
    //   #58	-> 354
    //   #62	-> 365
    //   #63	-> 395
    //   #64	-> 406
    //   #65	-> 428
    //   #66	-> 441
    //   #68	-> 506
    //   #69	-> 519
    //   #70	-> 574
    //   #69	-> 580
    //   #71	-> 584
    //   #72	-> 620
    //   #73	-> 626
    //   #74	-> 637
    //   #77	-> 645
    //   #78	-> 657
    //   #79	-> 709
    //   #80	-> 731
    //   #81	-> 753
    //   #82	-> 764
    //   #83	-> 811
    //   #84	-> 822
    //   #85	-> 827
    //   #86	-> 867
    //   #87	-> 893
    //   #88	-> 924
    //   #89	-> 939
    //   #91	-> 961
    //   #92	-> 978
    //   #94	-> 1009
    //   #95	-> 1022
    //   #98	-> 1036
    //   #99	-> 1047
    //   #103	-> 1056
    //   #105	-> 1067
    //   #106	-> 1082
    //   #107	-> 1108
    //   #108	-> 1117
    //   #109	-> 1134
    //   #110	-> 1158
    //   #111	-> 1166
    //   #112	-> 1224
    //   #113	-> 1233
    //   #114	-> 1245
    //   #116	-> 1247
    //   #117	-> 1257
    //   #119	-> 1295
    //   #120	-> 1304
    //   #122	-> 1314
    //   #121	-> 1349
    //   #123	-> 1352
    //   #124	-> 1361
    //   #125	-> 1371
    //   #124	-> 1406
    //   #126	-> 1409
    //   #115	-> 1418
    //   #128	-> 1421
    //   #129	-> 1478
    //   #131	-> 1487
    //   #132	-> 1491
    //   #133	-> 1495
    //   #134	-> 1505
    //   #136	-> 1543
    //   #137	-> 1552
    //   #138	-> 1562
    //   #140	-> 1600
    //   #141	-> 1609
    //   #142	-> 1619
    //   #141	-> 1654
    //   #143	-> 1657
    //   #132	-> 1664
    //   #144	-> 1667
    //   #145	-> 1682
    //   #146	-> 1689
    //   #147	-> 1699
    //   #149	-> 1737
    //   #150	-> 1746
    //   #151	-> 1756
    //   #153	-> 1794
    //   #154	-> 1803
    //   #155	-> 1851
    //   #156	-> 1860
    //   #145	-> 1868
    //   #158	-> 1871
    //   #160	-> 1907
    //   #161	-> 1911
    //   #162	-> 1921
    //   #163	-> 1931
    //   #164	-> 1941
    //   #165	-> 1951
    //   #166	-> 1961
    //   #167	-> 1971
    //   #168	-> 1986
    //   #169	-> 1996
    //   #171	-> 2006
    //   #175	-> 2009
    //   #176	-> 2020
    //   #177	-> 2031
    //   #181	-> 2048
    //   #182	-> 2059
    //   #183	-> 2070
    //   #189	-> 2087
    //   #190	-> 2104
    //   #191	-> 2117
    //   #192	-> 2134
    //   #193	-> 2147
    //   #194	-> 2164
    //   #196	-> 2174
    //   #197	-> 2189
    //   #201	-> 2199
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   96	11	23	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   148	33	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   199	33	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   247	11	23	_livEnt10	Lnet/minecraft/world/entity/LivingEntity;
    //   273	32	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   441	65	23	_level	Lnet/minecraft/server/level/ServerLevel;
    //   519	65	23	_level	Lnet/minecraft/server/level/ServerLevel;
    //   672	8	23	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   794	17	24	_livEnt42	Lnet/minecraft/world/entity/LivingEntity;
    //   882	42	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1682	189	24	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   1491	380	23	_ent	Lnet/minecraft/world/entity/Entity;
    //   1986	20	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1911	95	23	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	2200	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2200	1	x	D
    //   0	2200	3	y	D
    //   0	2200	5	z	D
    //   0	2200	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2191	8	logic_a	Z
    //   12	2188	9	attack	Z
    //   15	2185	10	entity_a	Lnet/minecraft/world/entity/Entity;
    //   18	2182	11	rnd	D
    //   21	2179	13	dis	D
    //   24	2176	15	distance	D
    //   27	2173	17	level	D
    //   30	2170	19	tick	D
    //   33	2167	21	setItem	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIRikaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */