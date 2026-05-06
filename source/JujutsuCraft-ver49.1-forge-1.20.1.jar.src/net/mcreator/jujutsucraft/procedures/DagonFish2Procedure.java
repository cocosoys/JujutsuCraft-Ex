package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class DagonFish2Procedure {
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
    //   33: aload_1
    //   34: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   37: ldc 'cnt1'
    //   39: aload_1
    //   40: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   43: ldc 'cnt1'
    //   45: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   48: dconst_1
    //   49: dadd
    //   50: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   53: aload_1
    //   54: instanceof net/minecraft/world/entity/LivingEntity
    //   57: ifeq -> 97
    //   60: aload_1
    //   61: checkcast net/minecraft/world/entity/LivingEntity
    //   64: astore #21
    //   66: aload #21
    //   68: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   71: invokevirtual m_5776_ : ()Z
    //   74: ifne -> 97
    //   77: aload #21
    //   79: new net/minecraft/world/effect/MobEffectInstance
    //   82: dup
    //   83: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   86: iconst_5
    //   87: iconst_4
    //   88: iconst_0
    //   89: iconst_0
    //   90: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   93: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   96: pop
    //   97: aload_1
    //   98: instanceof net/minecraft/world/entity/LivingEntity
    //   101: ifeq -> 156
    //   104: aload_1
    //   105: checkcast net/minecraft/world/entity/LivingEntity
    //   108: astore #21
    //   110: aload #21
    //   112: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   115: invokevirtual m_5776_ : ()Z
    //   118: ifne -> 156
    //   121: aload #21
    //   123: new net/minecraft/world/effect/MobEffectInstance
    //   126: dup
    //   127: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   130: invokevirtual get : ()Ljava/lang/Object;
    //   133: checkcast net/minecraft/world/effect/MobEffect
    //   136: aload_1
    //   137: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   140: ldc 'COOLDOWN_TICKS'
    //   142: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   145: d2i
    //   146: iconst_0
    //   147: iconst_0
    //   148: iconst_0
    //   149: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   152: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   155: pop
    //   156: dconst_1
    //   157: aload_1
    //   158: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   161: ldc 'cnt6'
    //   163: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   166: ldc2_w 0.1
    //   169: dmul
    //   170: dadd
    //   171: dstore #19
    //   173: fconst_2
    //   174: aload_1
    //   175: invokevirtual m_20205_ : ()F
    //   178: fadd
    //   179: f2d
    //   180: dstore #17
    //   182: aload_1
    //   183: invokevirtual m_146908_ : ()F
    //   186: ldc 90.0
    //   188: fadd
    //   189: f2d
    //   190: invokestatic toRadians : (D)D
    //   193: dstore #15
    //   195: aload_1
    //   196: invokevirtual m_146909_ : ()F
    //   199: f2d
    //   200: invokestatic toRadians : (D)D
    //   203: dstore #11
    //   205: aload_1
    //   206: invokevirtual m_20185_ : ()D
    //   209: dload #15
    //   211: invokestatic cos : (D)D
    //   214: dload #11
    //   216: invokestatic cos : (D)D
    //   219: dmul
    //   220: dload #17
    //   222: dmul
    //   223: dadd
    //   224: dstore_3
    //   225: aload_1
    //   226: invokevirtual m_20186_ : ()D
    //   229: aload_1
    //   230: invokevirtual m_20206_ : ()F
    //   233: f2d
    //   234: ldc2_w 0.5
    //   237: dmul
    //   238: dadd
    //   239: dload #11
    //   241: invokestatic sin : (D)D
    //   244: ldc2_w -1.0
    //   247: dmul
    //   248: dload #17
    //   250: dmul
    //   251: dadd
    //   252: dstore #5
    //   254: aload_1
    //   255: invokevirtual m_20189_ : ()D
    //   258: dload #15
    //   260: invokestatic sin : (D)D
    //   263: dload #11
    //   265: invokestatic cos : (D)D
    //   268: dmul
    //   269: dload #17
    //   271: dmul
    //   272: dadd
    //   273: dstore #7
    //   275: aload_1
    //   276: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   279: ldc 'cnt1'
    //   281: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   284: dconst_1
    //   285: dcmpg
    //   286: ifgt -> 727
    //   289: aload_1
    //   290: instanceof net/minecraft/world/entity/Mob
    //   293: ifeq -> 310
    //   296: aload_1
    //   297: checkcast net/minecraft/world/entity/Mob
    //   300: astore #21
    //   302: aload #21
    //   304: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   307: goto -> 311
    //   310: aconst_null
    //   311: instanceof net/minecraft/world/entity/LivingEntity
    //   314: ifeq -> 513
    //   317: aload_1
    //   318: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   321: ldc 'PRESS_Z'
    //   323: iconst_0
    //   324: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   327: aload_0
    //   328: aload_1
    //   329: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   332: ldc2_w 8.0
    //   335: dcmpl
    //   336: ifle -> 487
    //   339: aload_1
    //   340: instanceof net/minecraft/world/entity/Mob
    //   343: ifeq -> 360
    //   346: aload_1
    //   347: checkcast net/minecraft/world/entity/Mob
    //   350: astore #22
    //   352: aload #22
    //   354: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   357: goto -> 361
    //   360: aconst_null
    //   361: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   364: ldc 'skill'
    //   366: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   369: dconst_0
    //   370: dcmpl
    //   371: ifeq -> 477
    //   374: aload_1
    //   375: instanceof net/minecraft/world/entity/Mob
    //   378: ifeq -> 395
    //   381: aload_1
    //   382: checkcast net/minecraft/world/entity/Mob
    //   385: astore #23
    //   387: aload #23
    //   389: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   392: goto -> 396
    //   395: aconst_null
    //   396: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   399: ldc 'skill'
    //   401: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   404: dconst_0
    //   405: dcmpl
    //   406: ifeq -> 442
    //   409: aload_1
    //   410: instanceof net/minecraft/world/entity/Mob
    //   413: ifeq -> 430
    //   416: aload_1
    //   417: checkcast net/minecraft/world/entity/Mob
    //   420: astore #24
    //   422: aload #24
    //   424: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   427: goto -> 431
    //   430: aconst_null
    //   431: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   434: ldc 'attack'
    //   436: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   439: ifne -> 477
    //   442: aload_1
    //   443: instanceof net/minecraft/world/entity/Mob
    //   446: ifeq -> 463
    //   449: aload_1
    //   450: checkcast net/minecraft/world/entity/Mob
    //   453: astore #25
    //   455: aload #25
    //   457: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   460: goto -> 464
    //   463: aconst_null
    //   464: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   467: ldc 'Damage'
    //   469: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   472: dconst_0
    //   473: dcmpl
    //   474: ifne -> 487
    //   477: aload_1
    //   478: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   481: ldc 'PRESS_Z'
    //   483: iconst_1
    //   484: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   487: aload_1
    //   488: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   491: ldc 'cnt6'
    //   493: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   496: ldc2_w 5.0
    //   499: dcmpl
    //   500: iflt -> 513
    //   503: aload_1
    //   504: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   507: ldc 'PRESS_Z'
    //   509: iconst_0
    //   510: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   513: aload_1
    //   514: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   517: ldc 'PRESS_Z'
    //   519: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   522: ifeq -> 727
    //   525: aload_1
    //   526: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   529: ldc 'cnt1'
    //   531: aload_1
    //   532: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   535: ldc 'cnt1'
    //   537: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   540: dconst_0
    //   541: invokestatic min : (DD)D
    //   544: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   547: aload_1
    //   548: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   551: ldc 'cnt6'
    //   553: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   556: ldc2_w 5.0
    //   559: dcmpl
    //   560: iflt -> 572
    //   563: aload_0
    //   564: aload_1
    //   565: dconst_1
    //   566: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   569: goto -> 578
    //   572: aload_0
    //   573: aload_1
    //   574: dconst_0
    //   575: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   578: aload_1
    //   579: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   582: ldc 'cnt6'
    //   584: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   587: ldc2_w 5.0
    //   590: dcmpg
    //   591: ifge -> 727
    //   594: aload_1
    //   595: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   598: ldc 'cnt6'
    //   600: aload_1
    //   601: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   604: ldc 'cnt6'
    //   606: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   609: ldc2_w 0.1
    //   612: dadd
    //   613: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   616: aload_1
    //   617: ldc2_w -1.0
    //   620: invokestatic execute : (Lnet/minecraft/world/entity/Entity;D)V
    //   623: aload_1
    //   624: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   627: ldc 'cnt6'
    //   629: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   632: ldc2_w 5.0
    //   635: dcmpl
    //   636: iflt -> 727
    //   639: aload_1
    //   640: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   643: ldc 'cnt6'
    //   645: ldc2_w 5.0
    //   648: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   651: aload_0
    //   652: instanceof net/minecraft/world/level/Level
    //   655: ifeq -> 688
    //   658: aload_0
    //   659: checkcast net/minecraft/world/level/Level
    //   662: astore #21
    //   664: aload #21
    //   666: invokevirtual m_5776_ : ()Z
    //   669: ifne -> 688
    //   672: aload #21
    //   674: aconst_null
    //   675: dload_3
    //   676: dload #5
    //   678: dload #7
    //   680: fconst_0
    //   681: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   684: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   687: pop
    //   688: aload_0
    //   689: instanceof net/minecraft/server/level/ServerLevel
    //   692: ifeq -> 727
    //   695: aload_0
    //   696: checkcast net/minecraft/server/level/ServerLevel
    //   699: astore #21
    //   701: aload #21
    //   703: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   706: dload_3
    //   707: dload #5
    //   709: dload #7
    //   711: bipush #20
    //   713: ldc2_w 0.25
    //   716: ldc2_w 0.25
    //   719: ldc2_w 0.25
    //   722: dconst_1
    //   723: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   726: pop
    //   727: aload_1
    //   728: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   731: ldc 'cnt1'
    //   733: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   736: dconst_0
    //   737: dcmpl
    //   738: ifle -> 1362
    //   741: aload_1
    //   742: instanceof net/minecraft/world/entity/LivingEntity
    //   745: ifeq -> 763
    //   748: aload_1
    //   749: checkcast net/minecraft/world/entity/LivingEntity
    //   752: astore #21
    //   754: aload #21
    //   756: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   759: iconst_1
    //   760: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   763: bipush #20
    //   765: aload_1
    //   766: instanceof net/minecraft/world/entity/LivingEntity
    //   769: ifeq -> 803
    //   772: aload_1
    //   773: checkcast net/minecraft/world/entity/LivingEntity
    //   776: astore #21
    //   778: aload #21
    //   780: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   783: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   786: ifeq -> 803
    //   789: aload #21
    //   791: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   794: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   797: invokevirtual m_19564_ : ()I
    //   800: goto -> 804
    //   803: iconst_0
    //   804: iconst_5
    //   805: imul
    //   806: iadd
    //   807: i2d
    //   808: ldc2_w 1.25
    //   811: dmul
    //   812: dstore #9
    //   814: aload_1
    //   815: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   818: ldc 'NameRanged'
    //   820: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   823: dconst_0
    //   824: dcmpl
    //   825: ifne -> 840
    //   828: aload_1
    //   829: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   832: ldc 'NameRanged'
    //   834: invokestatic random : ()D
    //   837: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   840: aload_1
    //   841: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   844: ldc 'x_power'
    //   846: aload_1
    //   847: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   850: getfield f_82479_ : D
    //   853: ldc2_w 3.0
    //   856: dmul
    //   857: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   860: aload_1
    //   861: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   864: ldc 'y_power'
    //   866: aload_1
    //   867: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   870: getfield f_82480_ : D
    //   873: ldc2_w 3.0
    //   876: dmul
    //   877: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   880: aload_1
    //   881: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   884: ldc 'z_power'
    //   886: aload_1
    //   887: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   890: getfield f_82481_ : D
    //   893: ldc2_w 3.0
    //   896: dmul
    //   897: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   900: aload_0
    //   901: instanceof net/minecraft/server/level/ServerLevel
    //   904: ifeq -> 1352
    //   907: aload_0
    //   908: checkcast net/minecraft/server/level/ServerLevel
    //   911: astore #21
    //   913: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.SEA_SERPENT : Lnet/minecraftforge/registries/RegistryObject;
    //   916: invokevirtual get : ()Ljava/lang/Object;
    //   919: checkcast net/minecraft/world/entity/EntityType
    //   922: aload #21
    //   924: aconst_null
    //   925: aconst_null
    //   926: dload_3
    //   927: dload #5
    //   929: dload #7
    //   931: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   934: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   937: iconst_0
    //   938: iconst_0
    //   939: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   942: astore #22
    //   944: aload #22
    //   946: ifnull -> 1352
    //   949: aload #22
    //   951: aload_0
    //   952: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   957: invokeinterface m_188501_ : ()F
    //   962: ldc_w 360.0
    //   965: fmul
    //   966: invokevirtual m_146922_ : (F)V
    //   969: aload_1
    //   970: aload #22
    //   972: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   975: aload #22
    //   977: astore #23
    //   979: aload #23
    //   981: aload_1
    //   982: invokevirtual m_146908_ : ()F
    //   985: invokevirtual m_146922_ : (F)V
    //   988: aload #23
    //   990: aload_1
    //   991: invokevirtual m_146909_ : ()F
    //   994: invokevirtual m_146926_ : (F)V
    //   997: aload #23
    //   999: aload #23
    //   1001: invokevirtual m_146908_ : ()F
    //   1004: invokevirtual m_5618_ : (F)V
    //   1007: aload #23
    //   1009: aload #23
    //   1011: invokevirtual m_146908_ : ()F
    //   1014: invokevirtual m_5616_ : (F)V
    //   1017: aload #23
    //   1019: aload #23
    //   1021: invokevirtual m_146908_ : ()F
    //   1024: putfield f_19859_ : F
    //   1027: aload #23
    //   1029: aload #23
    //   1031: invokevirtual m_146909_ : ()F
    //   1034: putfield f_19860_ : F
    //   1037: aload #23
    //   1039: instanceof net/minecraft/world/entity/LivingEntity
    //   1042: ifeq -> 1072
    //   1045: aload #23
    //   1047: checkcast net/minecraft/world/entity/LivingEntity
    //   1050: astore #24
    //   1052: aload #24
    //   1054: aload #24
    //   1056: invokevirtual m_146908_ : ()F
    //   1059: putfield f_20884_ : F
    //   1062: aload #24
    //   1064: aload #24
    //   1066: invokevirtual m_146908_ : ()F
    //   1069: putfield f_20886_ : F
    //   1072: aload #22
    //   1074: instanceof net/minecraft/world/entity/LivingEntity
    //   1077: ifeq -> 1114
    //   1080: aload #22
    //   1082: checkcast net/minecraft/world/entity/LivingEntity
    //   1085: astore #23
    //   1087: aload #23
    //   1089: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1092: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1095: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1098: ifeq -> 1114
    //   1101: aload #23
    //   1103: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1106: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1109: dload #9
    //   1111: invokevirtual m_22100_ : (D)V
    //   1114: aload #22
    //   1116: instanceof net/minecraft/world/entity/LivingEntity
    //   1119: ifeq -> 1137
    //   1122: aload #22
    //   1124: checkcast net/minecraft/world/entity/LivingEntity
    //   1127: astore #23
    //   1129: aload #23
    //   1131: dload #9
    //   1133: d2f
    //   1134: invokevirtual m_21153_ : (F)V
    //   1137: aload #22
    //   1139: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1142: ldc_w 'movement'
    //   1145: dconst_1
    //   1146: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1149: aload #22
    //   1151: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1154: ldc 'x_power'
    //   1156: aload_1
    //   1157: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1160: ldc 'x_power'
    //   1162: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1165: ldc2_w 0.5
    //   1168: dmul
    //   1169: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1172: aload #22
    //   1174: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1177: ldc 'y_power'
    //   1179: aload_1
    //   1180: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1183: ldc 'y_power'
    //   1185: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1188: ldc2_w 0.5
    //   1191: dmul
    //   1192: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1195: aload #22
    //   1197: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1200: ldc 'z_power'
    //   1202: aload_1
    //   1203: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1206: ldc 'z_power'
    //   1208: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1211: ldc2_w 0.5
    //   1214: dmul
    //   1215: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1218: aload #22
    //   1220: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1223: ldc_w 'speed'
    //   1226: ldc2_w 0.5
    //   1229: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1232: aload #22
    //   1234: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1237: ldc 'cnt6'
    //   1239: aload_1
    //   1240: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1243: ldc 'cnt6'
    //   1245: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1248: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1251: aload #22
    //   1253: instanceof net/minecraft/world/entity/LivingEntity
    //   1256: ifeq -> 1306
    //   1259: aload #22
    //   1261: checkcast net/minecraft/world/entity/LivingEntity
    //   1264: astore #23
    //   1266: aload #23
    //   1268: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1271: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1274: invokevirtual get : ()Ljava/lang/Object;
    //   1277: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1280: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1283: ifeq -> 1306
    //   1286: aload #23
    //   1288: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1291: invokevirtual get : ()Ljava/lang/Object;
    //   1294: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1297: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1300: ldc2_w 1.75
    //   1303: invokevirtual m_22100_ : (D)V
    //   1306: aload #22
    //   1308: instanceof net/mcreator/jujutsucraft/entity/SeaSerpentEntity
    //   1311: ifeq -> 1344
    //   1314: aload #22
    //   1316: checkcast net/mcreator/jujutsucraft/entity/SeaSerpentEntity
    //   1319: astore #23
    //   1321: aload #23
    //   1323: invokestatic random : ()D
    //   1326: ldc2_w 3.0
    //   1329: dmul
    //   1330: invokestatic ceil : (D)D
    //   1333: invokestatic round : (D)J
    //   1336: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   1341: invokevirtual setTexture : (Ljava/lang/String;)V
    //   1344: aload #21
    //   1346: aload #22
    //   1348: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1351: pop
    //   1352: aload_1
    //   1353: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1356: ldc 'skill'
    //   1358: dconst_0
    //   1359: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1362: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #24	-> 0
    //   #25	-> 4
    //   #26	-> 5
    //   #27	-> 7
    //   #28	-> 9
    //   #29	-> 12
    //   #30	-> 15
    //   #31	-> 18
    //   #32	-> 21
    //   #33	-> 24
    //   #34	-> 27
    //   #35	-> 30
    //   #36	-> 33
    //   #37	-> 53
    //   #38	-> 77
    //   #39	-> 97
    //   #40	-> 121
    //   #41	-> 156
    //   #42	-> 173
    //   #43	-> 182
    //   #44	-> 195
    //   #45	-> 205
    //   #46	-> 225
    //   #47	-> 254
    //   #48	-> 275
    //   #49	-> 289
    //   #50	-> 317
    //   #51	-> 327
    //   #52	-> 339
    //   #53	-> 374
    //   #54	-> 409
    //   #55	-> 442
    //   #56	-> 477
    //   #59	-> 487
    //   #60	-> 503
    //   #63	-> 513
    //   #64	-> 525
    //   #65	-> 547
    //   #66	-> 563
    //   #68	-> 572
    //   #70	-> 578
    //   #71	-> 594
    //   #72	-> 616
    //   #73	-> 623
    //   #74	-> 639
    //   #75	-> 651
    //   #76	-> 672
    //   #77	-> 688
    //   #78	-> 701
    //   #83	-> 727
    //   #84	-> 741
    //   #85	-> 754
    //   #86	-> 763
    //   #87	-> 814
    //   #88	-> 828
    //   #90	-> 840
    //   #91	-> 860
    //   #92	-> 880
    //   #93	-> 900
    //   #94	-> 913
    //   #95	-> 944
    //   #96	-> 949
    //   #97	-> 969
    //   #99	-> 975
    //   #100	-> 979
    //   #101	-> 988
    //   #102	-> 997
    //   #103	-> 1007
    //   #104	-> 1017
    //   #105	-> 1027
    //   #106	-> 1037
    //   #107	-> 1052
    //   #108	-> 1062
    //   #111	-> 1072
    //   #112	-> 1101
    //   #113	-> 1114
    //   #114	-> 1129
    //   #115	-> 1137
    //   #116	-> 1149
    //   #117	-> 1172
    //   #118	-> 1195
    //   #119	-> 1218
    //   #120	-> 1232
    //   #121	-> 1251
    //   #122	-> 1286
    //   #123	-> 1306
    //   #124	-> 1321
    //   #125	-> 1344
    //   #128	-> 1352
    //   #130	-> 1362
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   66	31	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   110	46	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   302	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   352	8	22	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   387	8	23	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   422	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   455	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   664	24	21	_level	Lnet/minecraft/world/level/Level;
    //   701	26	21	_level	Lnet/minecraft/server/level/ServerLevel;
    //   754	9	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   778	25	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1052	20	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   979	93	23	_ent	Lnet/minecraft/world/entity/Entity;
    //   1087	27	23	_livingEntity56	Lnet/minecraft/world/entity/LivingEntity;
    //   1129	8	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1266	40	23	_livingEntity76	Lnet/minecraft/world/entity/LivingEntity;
    //   1321	23	23	animatable	Lnet/mcreator/jujutsucraft/entity/SeaSerpentEntity;
    //   944	408	22	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   913	439	21	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	1363	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1363	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1356	2	logic_a	Z
    //   9	1354	3	x_pos	D
    //   12	1351	5	y_pos	D
    //   15	1348	7	z_pos	D
    //   18	1345	9	HP	D
    //   21	1342	11	pitch	D
    //   24	1339	13	size	D
    //   27	1336	15	yaw	D
    //   30	1333	17	dis	D
    //   33	1330	19	CNT6	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DagonFish2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */