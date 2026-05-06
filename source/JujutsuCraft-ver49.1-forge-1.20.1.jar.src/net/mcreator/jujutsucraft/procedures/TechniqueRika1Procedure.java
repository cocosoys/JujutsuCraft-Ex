package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueRika1Procedure {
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
    //   12: iconst_0
    //   13: istore #5
    //   15: aconst_null
    //   16: astore #6
    //   18: dconst_0
    //   19: dstore #7
    //   21: dconst_0
    //   22: dstore #9
    //   24: dconst_0
    //   25: dstore #11
    //   27: dconst_0
    //   28: dstore #13
    //   30: dconst_0
    //   31: dstore #15
    //   33: dconst_0
    //   34: dstore #17
    //   36: dconst_0
    //   37: dstore #19
    //   39: dconst_0
    //   40: dstore #21
    //   42: dconst_0
    //   43: dstore #23
    //   45: dconst_0
    //   46: dstore #25
    //   48: dconst_0
    //   49: dstore #27
    //   51: dconst_0
    //   52: dstore #29
    //   54: dconst_0
    //   55: dstore #31
    //   57: aload_1
    //   58: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   61: ldc 'cnt1'
    //   63: aload_1
    //   64: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   67: ldc 'cnt1'
    //   69: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   72: dconst_1
    //   73: dadd
    //   74: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   77: aload_1
    //   78: instanceof net/minecraft/world/entity/player/Player
    //   81: ifeq -> 150
    //   84: aload_1
    //   85: instanceof net/minecraft/server/level/ServerPlayer
    //   88: ifeq -> 142
    //   91: aload_1
    //   92: checkcast net/minecraft/server/level/ServerPlayer
    //   95: astore #34
    //   97: aload #34
    //   99: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   102: instanceof net/minecraft/server/level/ServerLevel
    //   105: ifeq -> 142
    //   108: aload #34
    //   110: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   113: aload #34
    //   115: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   118: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   121: new net/minecraft/resources/ResourceLocation
    //   124: dup
    //   125: ldc 'jujutsucraft:skill_rika_control'
    //   127: invokespecial <init> : (Ljava/lang/String;)V
    //   130: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   133: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   136: invokevirtual m_8193_ : ()Z
    //   139: ifne -> 146
    //   142: iconst_1
    //   143: goto -> 206
    //   146: iconst_0
    //   147: goto -> 206
    //   150: aload_1
    //   151: instanceof net/minecraft/world/entity/player/Player
    //   154: ifne -> 205
    //   157: aload_1
    //   158: instanceof net/minecraft/world/entity/LivingEntity
    //   161: ifeq -> 195
    //   164: aload_1
    //   165: checkcast net/minecraft/world/entity/LivingEntity
    //   168: astore #33
    //   170: aload #33
    //   172: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   175: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   178: ifeq -> 195
    //   181: aload #33
    //   183: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   186: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   189: invokevirtual m_19564_ : ()I
    //   192: goto -> 196
    //   195: iconst_0
    //   196: bipush #10
    //   198: if_icmpge -> 205
    //   201: iconst_1
    //   202: goto -> 206
    //   205: iconst_0
    //   206: istore #5
    //   208: aload_1
    //   209: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   212: ldc 'cnt1'
    //   214: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   217: dconst_1
    //   218: dcmpl
    //   219: ifne -> 1329
    //   222: aload_1
    //   223: instanceof net/minecraft/world/entity/player/Player
    //   226: ifeq -> 290
    //   229: aload_1
    //   230: instanceof net/minecraft/server/level/ServerPlayer
    //   233: ifeq -> 307
    //   236: aload_1
    //   237: checkcast net/minecraft/server/level/ServerPlayer
    //   240: astore #33
    //   242: aload #33
    //   244: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   247: instanceof net/minecraft/server/level/ServerLevel
    //   250: ifeq -> 307
    //   253: aload #33
    //   255: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   258: aload #33
    //   260: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   263: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   266: new net/minecraft/resources/ResourceLocation
    //   269: dup
    //   270: ldc 'jujutsucraft:skill_curseis_lifted'
    //   272: invokespecial <init> : (Ljava/lang/String;)V
    //   275: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   278: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   281: invokevirtual m_8193_ : ()Z
    //   284: ifeq -> 307
    //   287: goto -> 297
    //   290: aload_1
    //   291: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaCullingGameEntity
    //   294: ifeq -> 307
    //   297: aload_1
    //   298: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   301: ldc 'cnt3'
    //   303: dconst_1
    //   304: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   307: aload_0
    //   308: aload_1
    //   309: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   312: ifeq -> 328
    //   315: aload_1
    //   316: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   319: ldc 'cnt4'
    //   321: dconst_1
    //   322: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   325: goto -> 522
    //   328: aload_1
    //   329: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   332: ldc 'cnt4'
    //   334: dconst_0
    //   335: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   338: aload_1
    //   339: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   342: ldc 'cnt2'
    //   344: dconst_1
    //   345: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   348: aload_1
    //   349: instanceof net/minecraft/world/entity/Mob
    //   352: ifeq -> 369
    //   355: aload_1
    //   356: checkcast net/minecraft/world/entity/Mob
    //   359: astore #33
    //   361: aload #33
    //   363: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   366: goto -> 370
    //   369: aconst_null
    //   370: instanceof net/minecraft/world/entity/LivingEntity
    //   373: ifeq -> 500
    //   376: aload_1
    //   377: instanceof net/minecraft/world/entity/Mob
    //   380: ifeq -> 397
    //   383: aload_1
    //   384: checkcast net/minecraft/world/entity/Mob
    //   387: astore #34
    //   389: aload #34
    //   391: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   394: goto -> 398
    //   397: aconst_null
    //   398: astore #37
    //   400: aload #37
    //   402: instanceof net/minecraft/world/entity/LivingEntity
    //   405: ifeq -> 440
    //   408: aload #37
    //   410: checkcast net/minecraft/world/entity/LivingEntity
    //   413: astore #35
    //   415: aload #35
    //   417: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   420: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   423: ifeq -> 440
    //   426: aload #35
    //   428: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   431: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   434: invokevirtual m_19564_ : ()I
    //   437: goto -> 441
    //   440: iconst_0
    //   441: i2d
    //   442: aload_1
    //   443: instanceof net/minecraft/world/entity/LivingEntity
    //   446: ifeq -> 480
    //   449: aload_1
    //   450: checkcast net/minecraft/world/entity/LivingEntity
    //   453: astore #36
    //   455: aload #36
    //   457: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   460: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   463: ifeq -> 480
    //   466: aload #36
    //   468: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   471: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   474: invokevirtual m_19564_ : ()I
    //   477: goto -> 481
    //   480: iconst_0
    //   481: i2d
    //   482: ldc2_w 0.5
    //   485: dmul
    //   486: dcmpg
    //   487: ifgt -> 500
    //   490: aload_1
    //   491: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   494: ldc 'cnt2'
    //   496: dconst_0
    //   497: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   500: iload #5
    //   502: ifne -> 512
    //   505: aload_1
    //   506: invokevirtual m_6144_ : ()Z
    //   509: ifeq -> 522
    //   512: aload_1
    //   513: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   516: ldc 'cnt2'
    //   518: dconst_0
    //   519: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   522: aload_1
    //   523: instanceof net/minecraft/world/entity/Mob
    //   526: ifeq -> 543
    //   529: aload_1
    //   530: checkcast net/minecraft/world/entity/Mob
    //   533: astore #33
    //   535: aload #33
    //   537: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   540: goto -> 544
    //   543: aconst_null
    //   544: instanceof net/minecraft/world/entity/LivingEntity
    //   547: ifeq -> 1086
    //   550: aload_1
    //   551: instanceof net/minecraft/world/entity/Mob
    //   554: ifeq -> 571
    //   557: aload_1
    //   558: checkcast net/minecraft/world/entity/Mob
    //   561: astore #34
    //   563: aload #34
    //   565: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   568: goto -> 572
    //   571: aconst_null
    //   572: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   575: new net/minecraft/world/level/ClipContext
    //   578: dup
    //   579: aload_1
    //   580: instanceof net/minecraft/world/entity/Mob
    //   583: ifeq -> 600
    //   586: aload_1
    //   587: checkcast net/minecraft/world/entity/Mob
    //   590: astore #34
    //   592: aload #34
    //   594: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   597: goto -> 601
    //   600: aconst_null
    //   601: fconst_1
    //   602: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   605: aload_1
    //   606: instanceof net/minecraft/world/entity/Mob
    //   609: ifeq -> 626
    //   612: aload_1
    //   613: checkcast net/minecraft/world/entity/Mob
    //   616: astore #34
    //   618: aload #34
    //   620: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   623: goto -> 627
    //   626: aconst_null
    //   627: fconst_1
    //   628: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   631: aload_1
    //   632: instanceof net/minecraft/world/entity/Mob
    //   635: ifeq -> 652
    //   638: aload_1
    //   639: checkcast net/minecraft/world/entity/Mob
    //   642: astore #34
    //   644: aload #34
    //   646: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   649: goto -> 653
    //   652: aconst_null
    //   653: fconst_1
    //   654: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   657: ldc2_w -5.0
    //   660: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   663: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   666: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   669: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   672: aload_1
    //   673: instanceof net/minecraft/world/entity/Mob
    //   676: ifeq -> 693
    //   679: aload_1
    //   680: checkcast net/minecraft/world/entity/Mob
    //   683: astore #34
    //   685: aload #34
    //   687: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   690: goto -> 694
    //   693: aconst_null
    //   694: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   697: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   700: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   703: invokevirtual m_123341_ : ()I
    //   706: i2d
    //   707: dstore #9
    //   709: aload_1
    //   710: instanceof net/minecraft/world/entity/Mob
    //   713: ifeq -> 730
    //   716: aload_1
    //   717: checkcast net/minecraft/world/entity/Mob
    //   720: astore #34
    //   722: aload #34
    //   724: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   727: goto -> 731
    //   730: aconst_null
    //   731: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   734: new net/minecraft/world/level/ClipContext
    //   737: dup
    //   738: aload_1
    //   739: instanceof net/minecraft/world/entity/Mob
    //   742: ifeq -> 759
    //   745: aload_1
    //   746: checkcast net/minecraft/world/entity/Mob
    //   749: astore #34
    //   751: aload #34
    //   753: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   756: goto -> 760
    //   759: aconst_null
    //   760: fconst_1
    //   761: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   764: aload_1
    //   765: instanceof net/minecraft/world/entity/Mob
    //   768: ifeq -> 785
    //   771: aload_1
    //   772: checkcast net/minecraft/world/entity/Mob
    //   775: astore #34
    //   777: aload #34
    //   779: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   782: goto -> 786
    //   785: aconst_null
    //   786: fconst_1
    //   787: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   790: aload_1
    //   791: instanceof net/minecraft/world/entity/Mob
    //   794: ifeq -> 811
    //   797: aload_1
    //   798: checkcast net/minecraft/world/entity/Mob
    //   801: astore #34
    //   803: aload #34
    //   805: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   808: goto -> 812
    //   811: aconst_null
    //   812: fconst_1
    //   813: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   816: ldc2_w -5.0
    //   819: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   822: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   825: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   828: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   831: aload_1
    //   832: instanceof net/minecraft/world/entity/Mob
    //   835: ifeq -> 852
    //   838: aload_1
    //   839: checkcast net/minecraft/world/entity/Mob
    //   842: astore #34
    //   844: aload #34
    //   846: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   849: goto -> 853
    //   852: aconst_null
    //   853: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   856: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   859: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   862: invokevirtual m_123342_ : ()I
    //   865: i2d
    //   866: dstore #11
    //   868: aload_1
    //   869: instanceof net/minecraft/world/entity/Mob
    //   872: ifeq -> 889
    //   875: aload_1
    //   876: checkcast net/minecraft/world/entity/Mob
    //   879: astore #34
    //   881: aload #34
    //   883: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   886: goto -> 890
    //   889: aconst_null
    //   890: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   893: new net/minecraft/world/level/ClipContext
    //   896: dup
    //   897: aload_1
    //   898: instanceof net/minecraft/world/entity/Mob
    //   901: ifeq -> 918
    //   904: aload_1
    //   905: checkcast net/minecraft/world/entity/Mob
    //   908: astore #34
    //   910: aload #34
    //   912: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   915: goto -> 919
    //   918: aconst_null
    //   919: fconst_1
    //   920: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   923: aload_1
    //   924: instanceof net/minecraft/world/entity/Mob
    //   927: ifeq -> 944
    //   930: aload_1
    //   931: checkcast net/minecraft/world/entity/Mob
    //   934: astore #34
    //   936: aload #34
    //   938: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   941: goto -> 945
    //   944: aconst_null
    //   945: fconst_1
    //   946: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   949: aload_1
    //   950: instanceof net/minecraft/world/entity/Mob
    //   953: ifeq -> 970
    //   956: aload_1
    //   957: checkcast net/minecraft/world/entity/Mob
    //   960: astore #34
    //   962: aload #34
    //   964: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   967: goto -> 971
    //   970: aconst_null
    //   971: fconst_1
    //   972: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   975: ldc2_w -5.0
    //   978: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   981: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   984: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   987: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   990: aload_1
    //   991: instanceof net/minecraft/world/entity/Mob
    //   994: ifeq -> 1011
    //   997: aload_1
    //   998: checkcast net/minecraft/world/entity/Mob
    //   1001: astore #34
    //   1003: aload #34
    //   1005: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1008: goto -> 1012
    //   1011: aconst_null
    //   1012: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1015: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1018: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1021: invokevirtual m_123343_ : ()I
    //   1024: i2d
    //   1025: dstore #13
    //   1027: aload_1
    //   1028: instanceof net/minecraft/world/entity/Mob
    //   1031: ifeq -> 1048
    //   1034: aload_1
    //   1035: checkcast net/minecraft/world/entity/Mob
    //   1038: astore #34
    //   1040: aload #34
    //   1042: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1045: goto -> 1049
    //   1048: aconst_null
    //   1049: invokevirtual m_146908_ : ()F
    //   1052: f2d
    //   1053: dstore #15
    //   1055: aload_1
    //   1056: instanceof net/minecraft/world/entity/Mob
    //   1059: ifeq -> 1076
    //   1062: aload_1
    //   1063: checkcast net/minecraft/world/entity/Mob
    //   1066: astore #34
    //   1068: aload #34
    //   1070: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1073: goto -> 1077
    //   1076: aconst_null
    //   1077: invokevirtual m_146909_ : ()F
    //   1080: f2d
    //   1081: dstore #17
    //   1083: goto -> 1268
    //   1086: aload_1
    //   1087: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1090: new net/minecraft/world/level/ClipContext
    //   1093: dup
    //   1094: aload_1
    //   1095: fconst_1
    //   1096: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1099: aload_1
    //   1100: fconst_1
    //   1101: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1104: aload_1
    //   1105: fconst_1
    //   1106: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1109: ldc2_w 32.0
    //   1112: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1115: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1118: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1121: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1124: aload_1
    //   1125: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1128: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1131: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1134: invokevirtual m_123341_ : ()I
    //   1137: i2d
    //   1138: dstore #9
    //   1140: aload_1
    //   1141: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1144: new net/minecraft/world/level/ClipContext
    //   1147: dup
    //   1148: aload_1
    //   1149: fconst_1
    //   1150: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1153: aload_1
    //   1154: fconst_1
    //   1155: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1158: aload_1
    //   1159: fconst_1
    //   1160: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1163: ldc2_w 32.0
    //   1166: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1169: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1172: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1175: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1178: aload_1
    //   1179: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1182: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1185: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1188: invokevirtual m_123342_ : ()I
    //   1191: i2d
    //   1192: dstore #11
    //   1194: aload_1
    //   1195: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1198: new net/minecraft/world/level/ClipContext
    //   1201: dup
    //   1202: aload_1
    //   1203: fconst_1
    //   1204: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1207: aload_1
    //   1208: fconst_1
    //   1209: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1212: aload_1
    //   1213: fconst_1
    //   1214: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1217: ldc2_w 32.0
    //   1220: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1223: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1226: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1229: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1232: aload_1
    //   1233: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1236: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1239: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1242: invokevirtual m_123343_ : ()I
    //   1245: i2d
    //   1246: dstore #13
    //   1248: aload_1
    //   1249: invokevirtual m_146908_ : ()F
    //   1252: ldc 180.0
    //   1254: fadd
    //   1255: f2d
    //   1256: dstore #15
    //   1258: aload_1
    //   1259: invokevirtual m_146909_ : ()F
    //   1262: ldc -1.0
    //   1264: fmul
    //   1265: f2d
    //   1266: dstore #17
    //   1268: aload_1
    //   1269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1272: ldc 'x_pos'
    //   1274: dload #9
    //   1276: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1279: aload_1
    //   1280: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1283: ldc 'y_pos'
    //   1285: dload #11
    //   1287: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1290: aload_1
    //   1291: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1294: ldc 'z_pos'
    //   1296: dload #13
    //   1298: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1301: aload_1
    //   1302: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1305: ldc 'yaw'
    //   1307: aload_1
    //   1308: invokevirtual m_146908_ : ()F
    //   1311: f2d
    //   1312: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1315: aload_1
    //   1316: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1319: ldc 'pitch'
    //   1321: aload_1
    //   1322: invokevirtual m_146909_ : ()F
    //   1325: f2d
    //   1326: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1329: aload_1
    //   1330: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1333: ldc 'cnt2'
    //   1335: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1338: dconst_1
    //   1339: dcmpl
    //   1340: ifne -> 1347
    //   1343: iconst_1
    //   1344: goto -> 1348
    //   1347: iconst_0
    //   1348: istore #4
    //   1350: aload_1
    //   1351: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1354: ldc 'cnt4'
    //   1356: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1359: dconst_1
    //   1360: dcmpl
    //   1361: ifne -> 1713
    //   1364: aload_1
    //   1365: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1368: ldc 'friend_num'
    //   1370: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1373: dconst_0
    //   1374: dcmpl
    //   1375: ifeq -> 1699
    //   1378: aload_0
    //   1379: aload_1
    //   1380: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1383: ldc 'RIKA_UUID'
    //   1385: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1388: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   1391: astore #6
    //   1393: aload #6
    //   1395: instanceof net/mcreator/jujutsucraft/entity/RikaEntity
    //   1398: ifne -> 1409
    //   1401: aload #6
    //   1403: instanceof net/mcreator/jujutsucraft/entity/Rika2Entity
    //   1406: ifeq -> 1699
    //   1409: aload_1
    //   1410: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1413: ldc 'friend_num'
    //   1415: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1418: aload #6
    //   1420: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1423: ldc 'friend_num'
    //   1425: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1428: dcmpl
    //   1429: ifne -> 1699
    //   1432: aload_1
    //   1433: instanceof net/minecraft/world/entity/player/Player
    //   1436: ifeq -> 1449
    //   1439: aload_1
    //   1440: invokevirtual m_6144_ : ()Z
    //   1443: ifeq -> 1687
    //   1446: goto -> 1459
    //   1449: invokestatic random : ()D
    //   1452: ldc2_w 0.5
    //   1455: dcmpg
    //   1456: ifge -> 1687
    //   1459: aload_0
    //   1460: instanceof net/minecraft/server/level/ServerLevel
    //   1463: ifeq -> 1502
    //   1466: aload_0
    //   1467: checkcast net/minecraft/server/level/ServerLevel
    //   1470: astore #33
    //   1472: aload #33
    //   1474: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1477: aload #6
    //   1479: invokevirtual m_20185_ : ()D
    //   1482: aload #6
    //   1484: invokevirtual m_20186_ : ()D
    //   1487: aload #6
    //   1489: invokevirtual m_20189_ : ()D
    //   1492: bipush #50
    //   1494: dconst_1
    //   1495: dconst_1
    //   1496: dconst_1
    //   1497: dconst_0
    //   1498: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1501: pop
    //   1502: aload #6
    //   1504: astore #33
    //   1506: aload #33
    //   1508: dload #15
    //   1510: d2f
    //   1511: invokevirtual m_146922_ : (F)V
    //   1514: aload #33
    //   1516: dload #17
    //   1518: d2f
    //   1519: invokevirtual m_146926_ : (F)V
    //   1522: aload #33
    //   1524: aload #33
    //   1526: invokevirtual m_146908_ : ()F
    //   1529: invokevirtual m_5618_ : (F)V
    //   1532: aload #33
    //   1534: aload #33
    //   1536: invokevirtual m_146908_ : ()F
    //   1539: invokevirtual m_5616_ : (F)V
    //   1542: aload #33
    //   1544: aload #33
    //   1546: invokevirtual m_146908_ : ()F
    //   1549: putfield f_19859_ : F
    //   1552: aload #33
    //   1554: aload #33
    //   1556: invokevirtual m_146909_ : ()F
    //   1559: putfield f_19860_ : F
    //   1562: aload #33
    //   1564: instanceof net/minecraft/world/entity/LivingEntity
    //   1567: ifeq -> 1597
    //   1570: aload #33
    //   1572: checkcast net/minecraft/world/entity/LivingEntity
    //   1575: astore #34
    //   1577: aload #34
    //   1579: aload #34
    //   1581: invokevirtual m_146908_ : ()F
    //   1584: putfield f_20884_ : F
    //   1587: aload #34
    //   1589: aload #34
    //   1591: invokevirtual m_146908_ : ()F
    //   1594: putfield f_20886_ : F
    //   1597: aload #6
    //   1599: astore #33
    //   1601: aload #33
    //   1603: dload #9
    //   1605: dload #11
    //   1607: dload #13
    //   1609: invokevirtual m_6021_ : (DDD)V
    //   1612: aload #33
    //   1614: instanceof net/minecraft/server/level/ServerPlayer
    //   1617: ifeq -> 1651
    //   1620: aload #33
    //   1622: checkcast net/minecraft/server/level/ServerPlayer
    //   1625: astore #34
    //   1627: aload #34
    //   1629: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1632: dload #9
    //   1634: dload #11
    //   1636: dload #13
    //   1638: aload #33
    //   1640: invokevirtual m_146908_ : ()F
    //   1643: aload #33
    //   1645: invokevirtual m_146909_ : ()F
    //   1648: invokevirtual m_9774_ : (DDDFF)V
    //   1651: aload_0
    //   1652: instanceof net/minecraft/server/level/ServerLevel
    //   1655: ifeq -> 1687
    //   1658: aload_0
    //   1659: checkcast net/minecraft/server/level/ServerLevel
    //   1662: astore #33
    //   1664: aload #33
    //   1666: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1669: dload #9
    //   1671: dload #11
    //   1673: dload #13
    //   1675: bipush #50
    //   1677: dconst_1
    //   1678: dconst_1
    //   1679: dconst_1
    //   1680: ldc2_w 0.25
    //   1683: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1686: pop
    //   1687: aload #6
    //   1689: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1692: ldc_w 'flag_attack'
    //   1695: iconst_1
    //   1696: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1699: aload_1
    //   1700: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1703: ldc_w 'skill'
    //   1706: dconst_0
    //   1707: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1710: goto -> 3453
    //   1713: iload #4
    //   1715: ifeq -> 2117
    //   1718: aload_1
    //   1719: instanceof net/minecraft/world/entity/player/Player
    //   1722: ifeq -> 1760
    //   1725: aload_1
    //   1726: checkcast net/minecraft/world/entity/player/Player
    //   1729: astore #33
    //   1731: aload #33
    //   1733: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1736: invokevirtual m_5776_ : ()Z
    //   1739: ifne -> 1760
    //   1742: aload #33
    //   1744: ldc_w 'jujutsu.technique.rika1'
    //   1747: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1750: invokevirtual getString : ()Ljava/lang/String;
    //   1753: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1756: iconst_1
    //   1757: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   1760: aload_1
    //   1761: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1764: ldc 'cnt1'
    //   1766: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1769: dconst_1
    //   1770: dcmpl
    //   1771: ifne -> 2200
    //   1774: aload_1
    //   1775: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1778: ldc 'x_pos'
    //   1780: aload_1
    //   1781: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1784: new net/minecraft/world/level/ClipContext
    //   1787: dup
    //   1788: aload_1
    //   1789: fconst_1
    //   1790: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1793: aload_1
    //   1794: fconst_1
    //   1795: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1798: aload_1
    //   1799: fconst_1
    //   1800: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1803: ldc2_w -6.0
    //   1806: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1809: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1812: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1815: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1818: aload_1
    //   1819: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1822: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1825: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1828: invokevirtual m_123341_ : ()I
    //   1831: i2d
    //   1832: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1835: aload_1
    //   1836: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1839: ldc 'y_pos'
    //   1841: aload_1
    //   1842: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1845: new net/minecraft/world/level/ClipContext
    //   1848: dup
    //   1849: aload_1
    //   1850: fconst_1
    //   1851: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1854: aload_1
    //   1855: fconst_1
    //   1856: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1859: aload_1
    //   1860: fconst_1
    //   1861: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1864: ldc2_w -6.0
    //   1867: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1870: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1873: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1876: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1879: aload_1
    //   1880: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1883: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1886: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1889: invokevirtual m_123342_ : ()I
    //   1892: i2d
    //   1893: invokestatic random : ()D
    //   1896: ldc2_w 0.1
    //   1899: dmul
    //   1900: dadd
    //   1901: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1904: aload_1
    //   1905: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1908: ldc 'z_pos'
    //   1910: aload_1
    //   1911: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1914: new net/minecraft/world/level/ClipContext
    //   1917: dup
    //   1918: aload_1
    //   1919: fconst_1
    //   1920: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1923: aload_1
    //   1924: fconst_1
    //   1925: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1928: aload_1
    //   1929: fconst_1
    //   1930: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1933: ldc2_w -6.0
    //   1936: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1939: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1942: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1945: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1948: aload_1
    //   1949: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1952: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1955: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1958: invokevirtual m_123343_ : ()I
    //   1961: i2d
    //   1962: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1965: aload_1
    //   1966: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1969: ldc 'yaw'
    //   1971: aload_1
    //   1972: invokevirtual m_146908_ : ()F
    //   1975: f2d
    //   1976: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1979: aload_1
    //   1980: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1983: ldc 'pitch'
    //   1985: dconst_0
    //   1986: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1989: aload_1
    //   1990: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1993: ldc 'cnt3'
    //   1995: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1998: dconst_0
    //   1999: dcmpl
    //   2000: ifne -> 2200
    //   2003: aload_1
    //   2004: instanceof net/minecraft/world/entity/LivingEntity
    //   2007: ifeq -> 2056
    //   2010: aload_1
    //   2011: checkcast net/minecraft/world/entity/LivingEntity
    //   2014: astore #33
    //   2016: aload #33
    //   2018: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2021: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2024: invokevirtual get : ()Ljava/lang/Object;
    //   2027: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2030: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2033: ifeq -> 2056
    //   2036: aload #33
    //   2038: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2041: invokevirtual get : ()Ljava/lang/Object;
    //   2044: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2047: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2050: ldc2_w 4.0
    //   2053: invokevirtual m_22100_ : (D)V
    //   2056: aload_1
    //   2057: instanceof net/minecraft/world/entity/LivingEntity
    //   2060: ifeq -> 2109
    //   2063: aload_1
    //   2064: checkcast net/minecraft/world/entity/LivingEntity
    //   2067: astore #33
    //   2069: aload #33
    //   2071: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2074: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2077: invokevirtual get : ()Ljava/lang/Object;
    //   2080: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2083: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2086: ifeq -> 2109
    //   2089: aload #33
    //   2091: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2094: invokevirtual get : ()Ljava/lang/Object;
    //   2097: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2100: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2103: ldc2_w 4.0
    //   2106: invokevirtual m_22100_ : (D)V
    //   2109: aload_0
    //   2110: aload_1
    //   2111: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2114: goto -> 2200
    //   2117: aload_1
    //   2118: instanceof net/minecraft/world/entity/player/Player
    //   2121: ifeq -> 2176
    //   2124: aload_1
    //   2125: checkcast net/minecraft/world/entity/player/Player
    //   2128: astore #33
    //   2130: aload #33
    //   2132: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2135: invokevirtual m_5776_ : ()Z
    //   2138: ifne -> 2176
    //   2141: aload #33
    //   2143: iload #5
    //   2145: ifeq -> 2160
    //   2148: ldc_w 'jujutsu.technique.rika4'
    //   2151: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2154: invokevirtual getString : ()Ljava/lang/String;
    //   2157: goto -> 2169
    //   2160: ldc_w 'jujutsu.technique.rika3'
    //   2163: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2166: invokevirtual getString : ()Ljava/lang/String;
    //   2169: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2172: iconst_1
    //   2173: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   2176: aload_1
    //   2177: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2180: ldc 'cnt1'
    //   2182: aload_1
    //   2183: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2186: ldc 'cnt1'
    //   2188: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2191: ldc2_w 5.0
    //   2194: invokestatic max : (DD)D
    //   2197: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2200: aload_1
    //   2201: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2204: ldc 'x_pos'
    //   2206: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2209: dstore #9
    //   2211: aload_1
    //   2212: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2215: ldc 'y_pos'
    //   2217: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2220: dstore #11
    //   2222: aload_1
    //   2223: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2226: ldc 'z_pos'
    //   2228: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2231: dstore #13
    //   2233: aload_1
    //   2234: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2237: ldc 'yaw'
    //   2239: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2242: dstore #15
    //   2244: aload_1
    //   2245: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2248: ldc 'pitch'
    //   2250: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2253: dstore #17
    //   2255: aload_1
    //   2256: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2259: ldc 'cnt1'
    //   2261: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2264: ldc2_w 5.0
    //   2267: dcmpg
    //   2268: ifge -> 2310
    //   2271: aload_0
    //   2272: instanceof net/minecraft/server/level/ServerLevel
    //   2275: ifeq -> 2307
    //   2278: aload_0
    //   2279: checkcast net/minecraft/server/level/ServerLevel
    //   2282: astore #33
    //   2284: aload #33
    //   2286: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2289: dload #9
    //   2291: dload #11
    //   2293: dload #13
    //   2295: bipush #25
    //   2297: dconst_1
    //   2298: dconst_1
    //   2299: dconst_1
    //   2300: ldc2_w 0.25
    //   2303: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2306: pop
    //   2307: goto -> 3453
    //   2310: aload_1
    //   2311: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2314: ldc 'cnt1'
    //   2316: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2319: ldc2_w 5.0
    //   2322: dcmpl
    //   2323: ifne -> 3308
    //   2326: aload_1
    //   2327: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2330: ldc 'friend_num'
    //   2332: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2335: dconst_0
    //   2336: dcmpl
    //   2337: ifne -> 2352
    //   2340: aload_1
    //   2341: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2344: ldc 'friend_num'
    //   2346: invokestatic random : ()D
    //   2349: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2352: aload_1
    //   2353: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2356: ldc 'cnt3'
    //   2358: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2361: dconst_0
    //   2362: dcmpl
    //   2363: ifle -> 2819
    //   2366: aload_0
    //   2367: instanceof net/minecraft/server/level/ServerLevel
    //   2370: ifeq -> 2816
    //   2373: aload_0
    //   2374: checkcast net/minecraft/server/level/ServerLevel
    //   2377: astore #33
    //   2379: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.RIKA_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2382: invokevirtual get : ()Ljava/lang/Object;
    //   2385: checkcast net/minecraft/world/entity/EntityType
    //   2388: aload #33
    //   2390: aconst_null
    //   2391: aconst_null
    //   2392: dload #9
    //   2394: dload #11
    //   2396: dload #13
    //   2398: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2401: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   2404: iconst_0
    //   2405: iconst_0
    //   2406: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   2409: astore #34
    //   2411: aload #34
    //   2413: ifnull -> 2816
    //   2416: aload #34
    //   2418: aload_0
    //   2419: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   2424: invokeinterface m_188501_ : ()F
    //   2429: ldc_w 360.0
    //   2432: fmul
    //   2433: invokevirtual m_146922_ : (F)V
    //   2436: aload #34
    //   2438: astore #35
    //   2440: aload #35
    //   2442: dload #15
    //   2444: d2f
    //   2445: invokevirtual m_146922_ : (F)V
    //   2448: aload #35
    //   2450: dload #17
    //   2452: d2f
    //   2453: invokevirtual m_146926_ : (F)V
    //   2456: aload #35
    //   2458: aload #35
    //   2460: invokevirtual m_146908_ : ()F
    //   2463: invokevirtual m_5618_ : (F)V
    //   2466: aload #35
    //   2468: aload #35
    //   2470: invokevirtual m_146908_ : ()F
    //   2473: invokevirtual m_5616_ : (F)V
    //   2476: aload #35
    //   2478: aload #35
    //   2480: invokevirtual m_146908_ : ()F
    //   2483: putfield f_19859_ : F
    //   2486: aload #35
    //   2488: aload #35
    //   2490: invokevirtual m_146909_ : ()F
    //   2493: putfield f_19860_ : F
    //   2496: aload #35
    //   2498: instanceof net/minecraft/world/entity/LivingEntity
    //   2501: ifeq -> 2531
    //   2504: aload #35
    //   2506: checkcast net/minecraft/world/entity/LivingEntity
    //   2509: astore #36
    //   2511: aload #36
    //   2513: aload #36
    //   2515: invokevirtual m_146908_ : ()F
    //   2518: putfield f_20884_ : F
    //   2521: aload #36
    //   2523: aload #36
    //   2525: invokevirtual m_146908_ : ()F
    //   2528: putfield f_20886_ : F
    //   2531: aload_1
    //   2532: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2535: ldc 'RIKA_UUID'
    //   2537: aload #34
    //   2539: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   2542: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   2545: aload #34
    //   2547: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2550: ldc_w 'OWNER_UUID'
    //   2553: aload_1
    //   2554: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   2557: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   2560: aload #34
    //   2562: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2565: ldc 'friend_num'
    //   2567: aload_1
    //   2568: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2571: ldc 'friend_num'
    //   2573: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2576: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2579: aload #34
    //   2581: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2584: ldc_w 'friend_num_worker'
    //   2587: aload_1
    //   2588: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2591: ldc 'friend_num'
    //   2593: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2596: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2599: aload #34
    //   2601: instanceof net/minecraft/world/entity/LivingEntity
    //   2604: ifeq -> 2703
    //   2607: aload #34
    //   2609: checkcast net/minecraft/world/entity/LivingEntity
    //   2612: astore #35
    //   2614: aload #35
    //   2616: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2619: invokevirtual m_5776_ : ()Z
    //   2622: ifne -> 2703
    //   2625: aload #35
    //   2627: new net/minecraft/world/effect/MobEffectInstance
    //   2630: dup
    //   2631: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2634: ldc_w 2147483647
    //   2637: aload_1
    //   2638: instanceof net/minecraft/world/entity/LivingEntity
    //   2641: ifeq -> 2675
    //   2644: aload_1
    //   2645: checkcast net/minecraft/world/entity/LivingEntity
    //   2648: astore #36
    //   2650: aload #36
    //   2652: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2655: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2658: ifeq -> 2675
    //   2661: aload #36
    //   2663: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2666: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2669: invokevirtual m_19564_ : ()I
    //   2672: goto -> 2676
    //   2675: iconst_0
    //   2676: aload #34
    //   2678: instanceof net/mcreator/jujutsucraft/entity/RikaEntity
    //   2681: ifeq -> 2689
    //   2684: bipush #20
    //   2686: goto -> 2691
    //   2689: bipush #16
    //   2691: invokestatic max : (II)I
    //   2694: iconst_0
    //   2695: iconst_0
    //   2696: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2699: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2702: pop
    //   2703: aload #34
    //   2705: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2708: ldc_w 'JujutsuSorcerer'
    //   2711: aload_1
    //   2712: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2715: ldc_w 'JujutsuSorcerer'
    //   2718: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2721: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2724: aload #34
    //   2726: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2729: ldc_w 'CurseUser'
    //   2732: aload_1
    //   2733: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2736: ldc_w 'CurseUser'
    //   2739: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2742: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2745: aload #34
    //   2747: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2750: ldc_w 'Player'
    //   2753: aload_1
    //   2754: instanceof net/minecraft/world/entity/player/Player
    //   2757: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2760: iload #4
    //   2762: ifne -> 2808
    //   2765: aload #34
    //   2767: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2770: ldc_w 'skill'
    //   2773: ldc2_w 11.0
    //   2776: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2779: iload #5
    //   2781: ifeq -> 2790
    //   2784: ldc2_w 3.0
    //   2787: goto -> 2793
    //   2790: ldc2_w 2.0
    //   2793: dstore #7
    //   2795: aload #34
    //   2797: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2800: ldc_w 'despawn_flag'
    //   2803: dload #7
    //   2805: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2808: aload #33
    //   2810: aload #34
    //   2812: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2815: pop
    //   2816: goto -> 3269
    //   2819: aload_0
    //   2820: instanceof net/minecraft/server/level/ServerLevel
    //   2823: ifeq -> 3269
    //   2826: aload_0
    //   2827: checkcast net/minecraft/server/level/ServerLevel
    //   2830: astore #33
    //   2832: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.RIKA : Lnet/minecraftforge/registries/RegistryObject;
    //   2835: invokevirtual get : ()Ljava/lang/Object;
    //   2838: checkcast net/minecraft/world/entity/EntityType
    //   2841: aload #33
    //   2843: aconst_null
    //   2844: aconst_null
    //   2845: dload #9
    //   2847: dload #11
    //   2849: dload #13
    //   2851: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2854: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   2857: iconst_0
    //   2858: iconst_0
    //   2859: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   2862: astore #34
    //   2864: aload #34
    //   2866: ifnull -> 3269
    //   2869: aload #34
    //   2871: aload_0
    //   2872: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   2877: invokeinterface m_188501_ : ()F
    //   2882: ldc_w 360.0
    //   2885: fmul
    //   2886: invokevirtual m_146922_ : (F)V
    //   2889: aload #34
    //   2891: astore #35
    //   2893: aload #35
    //   2895: dload #15
    //   2897: d2f
    //   2898: invokevirtual m_146922_ : (F)V
    //   2901: aload #35
    //   2903: dload #17
    //   2905: d2f
    //   2906: invokevirtual m_146926_ : (F)V
    //   2909: aload #35
    //   2911: aload #35
    //   2913: invokevirtual m_146908_ : ()F
    //   2916: invokevirtual m_5618_ : (F)V
    //   2919: aload #35
    //   2921: aload #35
    //   2923: invokevirtual m_146908_ : ()F
    //   2926: invokevirtual m_5616_ : (F)V
    //   2929: aload #35
    //   2931: aload #35
    //   2933: invokevirtual m_146908_ : ()F
    //   2936: putfield f_19859_ : F
    //   2939: aload #35
    //   2941: aload #35
    //   2943: invokevirtual m_146909_ : ()F
    //   2946: putfield f_19860_ : F
    //   2949: aload #35
    //   2951: instanceof net/minecraft/world/entity/LivingEntity
    //   2954: ifeq -> 2984
    //   2957: aload #35
    //   2959: checkcast net/minecraft/world/entity/LivingEntity
    //   2962: astore #36
    //   2964: aload #36
    //   2966: aload #36
    //   2968: invokevirtual m_146908_ : ()F
    //   2971: putfield f_20884_ : F
    //   2974: aload #36
    //   2976: aload #36
    //   2978: invokevirtual m_146908_ : ()F
    //   2981: putfield f_20886_ : F
    //   2984: aload_1
    //   2985: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2988: ldc 'RIKA_UUID'
    //   2990: aload #34
    //   2992: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   2995: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   2998: aload #34
    //   3000: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3003: ldc_w 'OWNER_UUID'
    //   3006: aload_1
    //   3007: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   3010: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   3013: aload #34
    //   3015: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3018: ldc 'friend_num'
    //   3020: aload_1
    //   3021: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3024: ldc 'friend_num'
    //   3026: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3029: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3032: aload #34
    //   3034: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3037: ldc_w 'friend_num_worker'
    //   3040: aload_1
    //   3041: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3044: ldc 'friend_num'
    //   3046: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3049: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3052: aload #34
    //   3054: instanceof net/minecraft/world/entity/LivingEntity
    //   3057: ifeq -> 3156
    //   3060: aload #34
    //   3062: checkcast net/minecraft/world/entity/LivingEntity
    //   3065: astore #35
    //   3067: aload #35
    //   3069: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3072: invokevirtual m_5776_ : ()Z
    //   3075: ifne -> 3156
    //   3078: aload #35
    //   3080: new net/minecraft/world/effect/MobEffectInstance
    //   3083: dup
    //   3084: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   3087: ldc_w 2147483647
    //   3090: aload_1
    //   3091: instanceof net/minecraft/world/entity/LivingEntity
    //   3094: ifeq -> 3128
    //   3097: aload_1
    //   3098: checkcast net/minecraft/world/entity/LivingEntity
    //   3101: astore #36
    //   3103: aload #36
    //   3105: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   3108: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3111: ifeq -> 3128
    //   3114: aload #36
    //   3116: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   3119: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   3122: invokevirtual m_19564_ : ()I
    //   3125: goto -> 3129
    //   3128: iconst_0
    //   3129: aload #34
    //   3131: instanceof net/mcreator/jujutsucraft/entity/RikaEntity
    //   3134: ifeq -> 3142
    //   3137: bipush #20
    //   3139: goto -> 3144
    //   3142: bipush #16
    //   3144: invokestatic max : (II)I
    //   3147: iconst_0
    //   3148: iconst_0
    //   3149: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   3152: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   3155: pop
    //   3156: aload #34
    //   3158: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3161: ldc_w 'JujutsuSorcerer'
    //   3164: aload_1
    //   3165: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3168: ldc_w 'JujutsuSorcerer'
    //   3171: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   3174: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3177: aload #34
    //   3179: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3182: ldc_w 'CurseUser'
    //   3185: aload_1
    //   3186: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3189: ldc_w 'CurseUser'
    //   3192: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   3195: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3198: aload #34
    //   3200: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3203: ldc_w 'Player'
    //   3206: aload_1
    //   3207: instanceof net/minecraft/world/entity/player/Player
    //   3210: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3213: iload #4
    //   3215: ifne -> 3261
    //   3218: aload #34
    //   3220: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3223: ldc_w 'skill'
    //   3226: ldc2_w 11.0
    //   3229: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3232: iload #5
    //   3234: ifeq -> 3243
    //   3237: ldc2_w 3.0
    //   3240: goto -> 3246
    //   3243: ldc2_w 2.0
    //   3246: dstore #7
    //   3248: aload #34
    //   3250: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3253: ldc_w 'despawn_flag'
    //   3256: dload #7
    //   3258: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3261: aload #33
    //   3263: aload #34
    //   3265: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   3268: pop
    //   3269: aload_0
    //   3270: instanceof net/minecraft/server/level/ServerLevel
    //   3273: ifeq -> 3305
    //   3276: aload_0
    //   3277: checkcast net/minecraft/server/level/ServerLevel
    //   3280: astore #33
    //   3282: aload #33
    //   3284: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   3287: dload #9
    //   3289: dload #11
    //   3291: dload #13
    //   3293: bipush #25
    //   3295: dconst_1
    //   3296: dconst_1
    //   3297: dconst_1
    //   3298: ldc2_w 0.75
    //   3301: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3304: pop
    //   3305: goto -> 3453
    //   3308: aload_1
    //   3309: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3312: ldc 'cnt1'
    //   3314: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3317: ldc2_w 20.0
    //   3320: dcmpg
    //   3321: ifge -> 3442
    //   3324: iload #4
    //   3326: ifeq -> 3428
    //   3329: aload_1
    //   3330: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3333: ldc 'x_pos'
    //   3335: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3338: dstore #9
    //   3340: aload_1
    //   3341: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3344: ldc 'y_pos'
    //   3346: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3349: dstore #11
    //   3351: aload_1
    //   3352: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3355: ldc 'z_pos'
    //   3357: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3360: dstore #13
    //   3362: iconst_0
    //   3363: istore #33
    //   3365: iload #33
    //   3367: bipush #36
    //   3369: if_icmpge -> 3425
    //   3372: aload_0
    //   3373: dconst_1
    //   3374: ldc2_w 90.0
    //   3377: dconst_0
    //   3378: dconst_1
    //   3379: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   3382: dconst_0
    //   3383: ldc2_w 2.0
    //   3386: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   3389: dload #9
    //   3391: dload #9
    //   3393: dload #11
    //   3395: dload #11
    //   3397: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   3400: dconst_0
    //   3401: ldc2_w 0.25
    //   3404: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   3407: dadd
    //   3408: dconst_0
    //   3409: dload #13
    //   3411: dload #13
    //   3413: ldc_w 'minecraft:squid_ink'
    //   3416: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   3419: iinc #33, 1
    //   3422: goto -> 3365
    //   3425: goto -> 3453
    //   3428: aload_1
    //   3429: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3432: ldc_w 'skill'
    //   3435: dconst_0
    //   3436: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3439: goto -> 3453
    //   3442: aload_1
    //   3443: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3446: ldc_w 'skill'
    //   3449: dconst_0
    //   3450: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3453: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #29	-> 0
    //   #30	-> 4
    //   #31	-> 5
    //   #32	-> 7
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
    //   #50	-> 77
    //   #51	-> 84
    //   #52	-> 110
    //   #53	-> 150
    //   #54	-> 208
    //   #55	-> 222
    //   #56	-> 236
    //   #57	-> 255
    //   #59	-> 297
    //   #61	-> 307
    //   #62	-> 315
    //   #64	-> 328
    //   #65	-> 338
    //   #66	-> 348
    //   #67	-> 376
    //   #68	-> 426
    //   #69	-> 440
    //   #70	-> 490
    //   #73	-> 500
    //   #74	-> 512
    //   #77	-> 522
    //   #78	-> 550
    //   #79	-> 579
    //   #80	-> 605
    //   #81	-> 672
    //   #79	-> 697
    //   #82	-> 700
    //   #83	-> 709
    //   #84	-> 738
    //   #85	-> 764
    //   #86	-> 831
    //   #84	-> 856
    //   #87	-> 859
    //   #88	-> 868
    //   #89	-> 897
    //   #90	-> 923
    //   #91	-> 990
    //   #89	-> 1015
    //   #92	-> 1018
    //   #93	-> 1027
    //   #94	-> 1055
    //   #96	-> 1086
    //   #97	-> 1140
    //   #98	-> 1194
    //   #99	-> 1248
    //   #100	-> 1258
    //   #102	-> 1268
    //   #103	-> 1279
    //   #104	-> 1290
    //   #105	-> 1301
    //   #106	-> 1315
    //   #108	-> 1329
    //   #109	-> 1350
    //   #110	-> 1364
    //   #111	-> 1378
    //   #112	-> 1393
    //   #113	-> 1409
    //   #114	-> 1432
    //   #115	-> 1459
    //   #116	-> 1472
    //   #118	-> 1502
    //   #119	-> 1506
    //   #120	-> 1514
    //   #121	-> 1522
    //   #122	-> 1532
    //   #123	-> 1542
    //   #124	-> 1552
    //   #125	-> 1562
    //   #126	-> 1577
    //   #127	-> 1587
    //   #131	-> 1597
    //   #132	-> 1601
    //   #133	-> 1612
    //   #134	-> 1627
    //   #136	-> 1651
    //   #137	-> 1664
    //   #139	-> 1687
    //   #143	-> 1699
    //   #145	-> 1713
    //   #146	-> 1718
    //   #147	-> 1742
    //   #148	-> 1760
    //   #149	-> 1774
    //   #150	-> 1781
    //   #149	-> 1832
    //   #151	-> 1835
    //   #152	-> 1842
    //   #153	-> 1893
    //   #151	-> 1901
    //   #154	-> 1904
    //   #155	-> 1911
    //   #154	-> 1962
    //   #156	-> 1965
    //   #157	-> 1979
    //   #158	-> 1989
    //   #159	-> 2003
    //   #160	-> 2036
    //   #161	-> 2056
    //   #162	-> 2089
    //   #163	-> 2109
    //   #167	-> 2117
    //   #168	-> 2141
    //   #169	-> 2176
    //   #171	-> 2200
    //   #172	-> 2211
    //   #173	-> 2222
    //   #174	-> 2233
    //   #175	-> 2244
    //   #176	-> 2255
    //   #177	-> 2271
    //   #178	-> 2284
    //   #179	-> 2310
    //   #180	-> 2326
    //   #181	-> 2340
    //   #183	-> 2352
    //   #184	-> 2366
    //   #185	-> 2379
    //   #186	-> 2411
    //   #187	-> 2416
    //   #189	-> 2436
    //   #190	-> 2440
    //   #191	-> 2448
    //   #192	-> 2456
    //   #193	-> 2466
    //   #194	-> 2476
    //   #195	-> 2486
    //   #196	-> 2496
    //   #197	-> 2511
    //   #198	-> 2521
    //   #201	-> 2531
    //   #202	-> 2545
    //   #203	-> 2560
    //   #204	-> 2579
    //   #205	-> 2599
    //   #206	-> 2625
    //   #207	-> 2637
    //   #206	-> 2699
    //   #209	-> 2703
    //   #210	-> 2724
    //   #211	-> 2745
    //   #212	-> 2760
    //   #213	-> 2765
    //   #214	-> 2779
    //   #215	-> 2795
    //   #217	-> 2808
    //   #219	-> 2816
    //   #221	-> 2819
    //   #222	-> 2832
    //   #223	-> 2864
    //   #224	-> 2869
    //   #226	-> 2889
    //   #227	-> 2893
    //   #228	-> 2901
    //   #229	-> 2909
    //   #230	-> 2919
    //   #231	-> 2929
    //   #232	-> 2939
    //   #233	-> 2949
    //   #234	-> 2964
    //   #235	-> 2974
    //   #238	-> 2984
    //   #239	-> 2998
    //   #240	-> 3013
    //   #241	-> 3032
    //   #242	-> 3052
    //   #243	-> 3078
    //   #244	-> 3090
    //   #243	-> 3152
    //   #246	-> 3156
    //   #247	-> 3177
    //   #248	-> 3198
    //   #249	-> 3213
    //   #250	-> 3218
    //   #251	-> 3232
    //   #252	-> 3248
    //   #254	-> 3261
    //   #258	-> 3269
    //   #259	-> 3282
    //   #260	-> 3308
    //   #261	-> 3324
    //   #262	-> 3329
    //   #263	-> 3340
    //   #264	-> 3351
    //   #265	-> 3362
    //   #266	-> 3372
    //   #265	-> 3419
    //   #269	-> 3428
    //   #272	-> 3442
    //   #275	-> 3453
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   97	45	34	_plr3	Lnet/minecraft/server/level/ServerPlayer;
    //   146	4	34	_plr3	Lnet/minecraft/server/level/ServerPlayer;
    //   170	25	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   242	48	33	_plr8	Lnet/minecraft/server/level/ServerPlayer;
    //   361	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   389	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   415	25	35	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   455	25	36	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   535	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   563	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   592	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   618	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   644	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   685	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   722	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   751	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   777	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   803	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   844	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   881	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   910	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   936	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   962	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1003	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1040	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1068	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1472	30	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1577	20	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1506	91	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   1627	24	34	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   1601	50	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   1664	23	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1731	29	33	_player	Lnet/minecraft/world/entity/player/Player;
    //   2016	40	33	_livingEntity79	Lnet/minecraft/world/entity/LivingEntity;
    //   2069	40	33	_livingEntity80	Lnet/minecraft/world/entity/LivingEntity;
    //   2130	46	33	_player	Lnet/minecraft/world/entity/player/Player;
    //   2284	23	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2511	20	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2440	91	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   2650	25	36	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2614	89	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2411	405	34	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   2379	437	33	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2964	20	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2893	91	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   3103	25	36	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3067	89	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2864	405	34	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   2832	437	33	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   3282	23	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3365	60	33	index0	I
    //   0	3454	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3454	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	3447	2	logic_a	Z
    //   9	3445	3	pitch	Z
    //   12	3442	4	summon	Z
    //   15	3439	5	noControl	Z
    //   18	3436	6	entity_rika	Lnet/minecraft/world/entity/Entity;
    //   21	3433	7	dis	D
    //   24	3430	9	x_pos	D
    //   27	3427	11	y_pos	D
    //   30	3424	13	z_pos	D
    //   33	3421	15	yaw	D
    //   36	3418	17	picth	D
    //   39	3415	19	yaw2	D
    //   42	3412	21	pitch2	D
    //   45	3409	23	HP	D
    //   48	3406	25	y_power	D
    //   51	3403	27	z_power	D
    //   54	3400	29	x_power	D
    //   57	3397	31	range	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueRika1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */