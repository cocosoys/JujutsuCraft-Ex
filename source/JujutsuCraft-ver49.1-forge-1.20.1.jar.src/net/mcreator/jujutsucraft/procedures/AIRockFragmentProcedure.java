package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIRockFragmentProcedure {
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
    //   30: dconst_0
    //   31: dstore #23
    //   33: dconst_0
    //   34: dstore #25
    //   36: dconst_0
    //   37: dstore #27
    //   39: dconst_0
    //   40: dstore #29
    //   42: aload #7
    //   44: instanceof net/mcreator/jujutsucraft/entity/EntityCrystalEntity
    //   47: ifeq -> 77
    //   50: aload #7
    //   52: checkcast net/mcreator/jujutsucraft/entity/EntityCrystalEntity
    //   55: astore #31
    //   57: aload #31
    //   59: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   62: getstatic net/mcreator/jujutsucraft/entity/EntityCrystalEntity.DATA_mode : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   65: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   68: checkcast java/lang/Integer
    //   71: invokevirtual intValue : ()I
    //   74: goto -> 78
    //   77: iconst_0
    //   78: iconst_1
    //   79: if_icmpne -> 117
    //   82: aload_0
    //   83: aload #7
    //   85: invokevirtual m_20185_ : ()D
    //   88: aload #7
    //   90: invokevirtual m_20186_ : ()D
    //   93: aload #7
    //   95: invokevirtual m_20206_ : ()F
    //   98: f2d
    //   99: ldc2_w 0.5
    //   102: dmul
    //   103: dadd
    //   104: aload #7
    //   106: invokevirtual m_20189_ : ()D
    //   109: aload #7
    //   111: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   114: goto -> 2470
    //   117: aload #7
    //   119: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   122: dstore #25
    //   124: dconst_1
    //   125: aload #7
    //   127: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   130: ldc 'cnt6'
    //   132: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   135: ldc2_w 0.1
    //   138: dmul
    //   139: dadd
    //   140: dstore #29
    //   142: aload #7
    //   144: instanceof net/mcreator/jujutsucraft/entity/EntityCrystalEntity
    //   147: ifeq -> 348
    //   150: aload #7
    //   152: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   155: ldc 'cnt_life'
    //   157: aload #7
    //   159: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   162: ldc 'cnt_life'
    //   164: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   167: dconst_1
    //   168: dadd
    //   169: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   172: aload #7
    //   174: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   177: ldc 'cnt_life'
    //   179: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   182: ldc2_w 6.0
    //   185: dcmpg
    //   186: ifge -> 218
    //   189: aload #7
    //   191: fconst_0
    //   192: putfield f_19789_ : F
    //   195: aload #7
    //   197: dconst_0
    //   198: dconst_0
    //   199: dconst_0
    //   200: invokevirtual m_5997_ : (DDD)V
    //   203: aload #7
    //   205: new net/minecraft/world/phys/Vec3
    //   208: dup
    //   209: dconst_0
    //   210: dconst_0
    //   211: dconst_0
    //   212: invokespecial <init> : (DDD)V
    //   215: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   218: aload #7
    //   220: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   223: ldc 'cnt_life'
    //   225: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   228: ldc2_w 6.0
    //   231: dcmpl
    //   232: ifne -> 312
    //   235: aload #7
    //   237: aload #7
    //   239: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   242: ldc 'x_power'
    //   244: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   247: aload #7
    //   249: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   252: ldc 'y_power'
    //   254: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   257: aload #7
    //   259: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   262: ldc 'z_power'
    //   264: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   267: invokevirtual m_5997_ : (DDD)V
    //   270: aload #7
    //   272: new net/minecraft/world/phys/Vec3
    //   275: dup
    //   276: aload #7
    //   278: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   281: ldc 'x_power'
    //   283: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   286: aload #7
    //   288: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   291: ldc 'y_power'
    //   293: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   296: aload #7
    //   298: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   301: ldc 'z_power'
    //   303: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   306: invokespecial <init> : (DDD)V
    //   309: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   312: aload #7
    //   314: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   317: ldc 'cnt_life'
    //   319: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   322: ldc2_w 30.0
    //   325: dcmpl
    //   326: ifle -> 374
    //   329: aload #7
    //   331: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   334: invokevirtual m_5776_ : ()Z
    //   337: ifne -> 374
    //   340: aload #7
    //   342: invokevirtual m_146870_ : ()V
    //   345: goto -> 374
    //   348: aload #7
    //   350: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   353: ldc 'cnt_life'
    //   355: aload #7
    //   357: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   360: ldc 'cnt_life'
    //   362: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   365: ldc2_w 20.0
    //   368: invokestatic max : (DD)D
    //   371: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   374: aload #7
    //   376: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   379: ldc 'cnt_life'
    //   381: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   384: ldc2_w 6.0
    //   387: dcmpl
    //   388: iflt -> 2031
    //   391: aload #7
    //   393: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   396: ldc 'skill'
    //   398: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   401: ldc2_w 1706.0
    //   404: dcmpl
    //   405: ifeq -> 2031
    //   408: aload #7
    //   410: instanceof net/mcreator/jujutsucraft/entity/Gravestone3Entity
    //   413: ifeq -> 466
    //   416: aload #7
    //   418: invokevirtual m_20096_ : ()Z
    //   421: ifne -> 466
    //   424: aload #7
    //   426: new net/minecraft/world/phys/Vec3
    //   429: dup
    //   430: aload #7
    //   432: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   435: invokevirtual m_7096_ : ()D
    //   438: aload #7
    //   440: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   443: invokevirtual m_7098_ : ()D
    //   446: ldc2_w -0.25
    //   449: invokestatic min : (DD)D
    //   452: aload #7
    //   454: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   457: invokevirtual m_7094_ : ()D
    //   460: invokespecial <init> : (DDD)V
    //   463: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   466: aload #7
    //   468: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   471: ldc 'cnt1'
    //   473: aload #7
    //   475: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   478: ldc 'cnt1'
    //   480: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   483: dconst_1
    //   484: dadd
    //   485: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   488: aload #7
    //   490: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   493: ldc 'cnt1'
    //   495: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   498: dconst_1
    //   499: dcmpl
    //   500: ifne -> 676
    //   503: aload #7
    //   505: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   508: ldc 'yaw_fix'
    //   510: invokestatic random : ()D
    //   513: ldc2_w 0.5
    //   516: dsub
    //   517: ldc2_w 2.0
    //   520: dmul
    //   521: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   524: aload #7
    //   526: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   529: ldc 'pitch_fix'
    //   531: invokestatic random : ()D
    //   534: ldc2_w 0.5
    //   537: dsub
    //   538: ldc2_w 2.0
    //   541: dmul
    //   542: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   545: aload #7
    //   547: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   550: ldc 'cnt3'
    //   552: ldc2_w 5.0
    //   555: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   558: aload #7
    //   560: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   563: ldc 'skill'
    //   565: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   568: ldc2_w 400.0
    //   571: dcmpl
    //   572: iflt -> 676
    //   575: aload #7
    //   577: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   580: ldc 'skill'
    //   582: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   585: ldc2_w 500.0
    //   588: dcmpg
    //   589: ifge -> 676
    //   592: aload #7
    //   594: instanceof net/mcreator/jujutsucraft/entity/RockFragmentEntity
    //   597: ifeq -> 622
    //   600: aload #7
    //   602: checkcast net/mcreator/jujutsucraft/entity/RockFragmentEntity
    //   605: astore #32
    //   607: aload #32
    //   609: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   612: getstatic net/mcreator/jujutsucraft/entity/RockFragmentEntity.DATA_Magma : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   615: iconst_1
    //   616: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   619: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   622: aload #7
    //   624: instanceof net/minecraft/world/entity/LivingEntity
    //   627: ifeq -> 669
    //   630: aload #7
    //   632: checkcast net/minecraft/world/entity/LivingEntity
    //   635: astore #32
    //   637: aload #32
    //   639: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   642: invokevirtual m_5776_ : ()Z
    //   645: ifne -> 669
    //   648: aload #32
    //   650: new net/minecraft/world/effect/MobEffectInstance
    //   653: dup
    //   654: getstatic net/minecraft/world/effect/MobEffects.f_19607_ : Lnet/minecraft/world/effect/MobEffect;
    //   657: ldc 2147483647
    //   659: iconst_0
    //   660: iconst_0
    //   661: iconst_0
    //   662: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   665: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   668: pop
    //   669: aload #7
    //   671: bipush #30
    //   673: invokevirtual m_20254_ : (I)V
    //   676: aload #7
    //   678: invokevirtual m_20096_ : ()Z
    //   681: ifeq -> 1325
    //   684: aload #7
    //   686: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   689: ldc 'cnt3'
    //   691: aload #7
    //   693: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   696: ldc 'cnt3'
    //   698: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   701: dconst_0
    //   702: dcmpl
    //   703: ifle -> 721
    //   706: aload #7
    //   708: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   711: ldc 'cnt3'
    //   713: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   716: dconst_1
    //   717: dsub
    //   718: goto -> 722
    //   721: dconst_0
    //   722: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   725: aload #7
    //   727: instanceof net/mcreator/jujutsucraft/entity/Gravestone3Entity
    //   730: ifeq -> 849
    //   733: aload #7
    //   735: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   738: ldc 'cnt_rock'
    //   740: aload #7
    //   742: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   745: ldc 'cnt_rock'
    //   747: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   750: dconst_1
    //   751: dadd
    //   752: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   755: aload #7
    //   757: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   760: ldc 'cnt_rock'
    //   762: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   765: ldc2_w 4.0
    //   768: dcmpl
    //   769: ifle -> 849
    //   772: aload #7
    //   774: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   777: ldc 'cnt_rock'
    //   779: dconst_0
    //   780: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   783: aload #7
    //   785: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   788: ldc 'BlockRange'
    //   790: ldc2_w 3.0
    //   793: dload #25
    //   795: dmul
    //   796: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   799: aload #7
    //   801: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   804: ldc 'BlockDamage'
    //   806: aload #7
    //   808: invokevirtual m_20206_ : ()F
    //   811: aload #7
    //   813: invokevirtual m_20205_ : ()F
    //   816: fmul
    //   817: f2d
    //   818: ldc2_w 0.1
    //   821: dmul
    //   822: dload #29
    //   824: dmul
    //   825: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   828: aload #7
    //   830: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   833: ldc 'noParticle'
    //   835: iconst_1
    //   836: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   839: aload_0
    //   840: dload_1
    //   841: dload_3
    //   842: dload #5
    //   844: aload #7
    //   846: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   849: aload #7
    //   851: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   854: ldc 'cnt2'
    //   856: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   859: ldc2_w 8.0
    //   862: dcmpl
    //   863: ifle -> 1299
    //   866: aload_0
    //   867: instanceof net/minecraft/world/level/Level
    //   870: ifeq -> 902
    //   873: aload_0
    //   874: checkcast net/minecraft/world/level/Level
    //   877: astore #32
    //   879: aload #32
    //   881: invokevirtual m_5776_ : ()Z
    //   884: ifne -> 902
    //   887: aload #32
    //   889: aconst_null
    //   890: dload_1
    //   891: dload_3
    //   892: dload #5
    //   894: fconst_0
    //   895: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   898: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   901: pop
    //   902: aload_0
    //   903: instanceof net/minecraft/server/level/ServerLevel
    //   906: ifeq -> 962
    //   909: aload_0
    //   910: checkcast net/minecraft/server/level/ServerLevel
    //   913: astore #32
    //   915: aload #32
    //   917: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   920: dload_1
    //   921: dload_3
    //   922: dload #5
    //   924: ldc2_w 4.0
    //   927: dload #25
    //   929: dmul
    //   930: dload #25
    //   932: dmul
    //   933: d2i
    //   934: ldc2_w 0.25
    //   937: dload #25
    //   939: dmul
    //   940: ldc2_w 0.1
    //   943: dload #25
    //   945: dmul
    //   946: ldc2_w 0.25
    //   949: dload #25
    //   951: dmul
    //   952: ldc2_w 0.1
    //   955: dload #25
    //   957: dmul
    //   958: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   961: pop
    //   962: aload_0
    //   963: instanceof net/minecraft/server/level/ServerLevel
    //   966: ifeq -> 1022
    //   969: aload_0
    //   970: checkcast net/minecraft/server/level/ServerLevel
    //   973: astore #32
    //   975: aload #32
    //   977: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   980: dload_1
    //   981: dload_3
    //   982: dload #5
    //   984: ldc2_w 4.0
    //   987: dload #25
    //   989: dmul
    //   990: dload #25
    //   992: dmul
    //   993: d2i
    //   994: ldc2_w 0.25
    //   997: dload #25
    //   999: dmul
    //   1000: ldc2_w 0.1
    //   1003: dload #25
    //   1005: dmul
    //   1006: ldc2_w 0.25
    //   1009: dload #25
    //   1011: dmul
    //   1012: ldc2_w 0.1
    //   1015: dload #25
    //   1017: dmul
    //   1018: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1021: pop
    //   1022: aload_0
    //   1023: instanceof net/minecraft/server/level/ServerLevel
    //   1026: ifeq -> 1088
    //   1029: aload_0
    //   1030: checkcast net/minecraft/server/level/ServerLevel
    //   1033: astore #32
    //   1035: aload #32
    //   1037: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BIG_SMOKE : Lnet/minecraftforge/registries/RegistryObject;
    //   1040: invokevirtual get : ()Ljava/lang/Object;
    //   1043: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1046: dload_1
    //   1047: dload_3
    //   1048: dload #5
    //   1050: ldc2_w 4.0
    //   1053: dload #25
    //   1055: dmul
    //   1056: dload #25
    //   1058: dmul
    //   1059: d2i
    //   1060: ldc2_w 0.25
    //   1063: dload #25
    //   1065: dmul
    //   1066: ldc2_w 0.1
    //   1069: dload #25
    //   1071: dmul
    //   1072: ldc2_w 0.25
    //   1075: dload #25
    //   1077: dmul
    //   1078: ldc2_w 0.1
    //   1081: dload #25
    //   1083: dmul
    //   1084: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1087: pop
    //   1088: aload #7
    //   1090: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1093: ldc_w 'Damage'
    //   1096: ldc2_w 10.0
    //   1099: dload #25
    //   1101: dmul
    //   1102: dload #29
    //   1104: dmul
    //   1105: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1108: aload #7
    //   1110: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1113: ldc_w 'Range'
    //   1116: ldc2_w 3.0
    //   1119: dload #25
    //   1121: dmul
    //   1122: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1125: aload #7
    //   1127: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1130: ldc_w 'knockback'
    //   1133: ldc2_w 0.2
    //   1136: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1139: aload #7
    //   1141: instanceof net/mcreator/jujutsucraft/entity/RockFragmentEntity
    //   1144: ifeq -> 1188
    //   1147: aload #7
    //   1149: checkcast net/mcreator/jujutsucraft/entity/RockFragmentEntity
    //   1152: astore #32
    //   1154: aload #32
    //   1156: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1159: getstatic net/mcreator/jujutsucraft/entity/RockFragmentEntity.DATA_Magma : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1162: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1165: checkcast java/lang/Boolean
    //   1168: invokevirtual booleanValue : ()Z
    //   1171: ifeq -> 1188
    //   1174: aload #7
    //   1176: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1179: ldc_w 'effect'
    //   1182: ldc2_w 10.0
    //   1185: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1188: aload_0
    //   1189: dload_1
    //   1190: dload_3
    //   1191: dload #5
    //   1193: aload #7
    //   1195: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1198: aload #7
    //   1200: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1203: ldc 'BlockRange'
    //   1205: ldc2_w 3.0
    //   1208: dload #25
    //   1210: dmul
    //   1211: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1214: aload #7
    //   1216: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1219: ldc 'BlockDamage'
    //   1221: ldc2_w 2.0
    //   1224: dload #25
    //   1226: dmul
    //   1227: dload #29
    //   1229: dmul
    //   1230: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1233: aload #7
    //   1235: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1238: ldc 'noParticle'
    //   1240: iconst_1
    //   1241: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1244: aload_0
    //   1245: dload_1
    //   1246: dload_3
    //   1247: dload #5
    //   1249: aload #7
    //   1251: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1254: aload #7
    //   1256: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1259: ldc 'yaw_fix'
    //   1261: invokestatic random : ()D
    //   1264: ldc2_w 0.5
    //   1267: dsub
    //   1268: ldc2_w 2.0
    //   1271: dmul
    //   1272: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1275: aload #7
    //   1277: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1280: ldc 'pitch_fix'
    //   1282: invokestatic random : ()D
    //   1285: ldc2_w 0.5
    //   1288: dsub
    //   1289: ldc2_w 2.0
    //   1292: dmul
    //   1293: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1296: goto -> 1311
    //   1299: aload #7
    //   1301: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1304: ldc_w 'Damage'
    //   1307: dconst_0
    //   1308: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1311: aload #7
    //   1313: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1316: ldc 'cnt2'
    //   1318: dconst_0
    //   1319: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1322: goto -> 2031
    //   1325: aload #7
    //   1327: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1330: ldc 'cnt2'
    //   1332: aload #7
    //   1334: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1337: ldc 'cnt2'
    //   1339: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1342: dconst_1
    //   1343: dadd
    //   1344: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1347: aload #7
    //   1349: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1352: invokevirtual m_7096_ : ()D
    //   1355: aload #7
    //   1357: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1360: invokevirtual m_7096_ : ()D
    //   1363: dmul
    //   1364: aload #7
    //   1366: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1369: invokevirtual m_7094_ : ()D
    //   1372: aload #7
    //   1374: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1377: invokevirtual m_7094_ : ()D
    //   1380: dmul
    //   1381: dadd
    //   1382: aload #7
    //   1384: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1387: invokevirtual m_7098_ : ()D
    //   1390: aload #7
    //   1392: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1395: invokevirtual m_7098_ : ()D
    //   1398: dmul
    //   1399: dadd
    //   1400: invokestatic sqrt : (D)D
    //   1403: dstore #23
    //   1405: aload #7
    //   1407: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1410: ldc 'cnt2'
    //   1412: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1415: ldc2_w 8.0
    //   1418: dcmpl
    //   1419: ifgt -> 1429
    //   1422: dload #23
    //   1424: dconst_1
    //   1425: dcmpl
    //   1426: ifle -> 2019
    //   1429: aload #7
    //   1431: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1434: ldc_w 'Damage'
    //   1437: ldc2_w 10.0
    //   1440: dload #25
    //   1442: dmul
    //   1443: dload #29
    //   1445: dmul
    //   1446: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1449: aload #7
    //   1451: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1454: ldc_w 'Range'
    //   1457: ldc2_w 3.0
    //   1460: dload #25
    //   1462: dmul
    //   1463: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1466: aload #7
    //   1468: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1471: ldc_w 'knockback'
    //   1474: ldc2_w 0.5
    //   1477: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1480: aload #7
    //   1482: instanceof net/mcreator/jujutsucraft/entity/RockFragmentEntity
    //   1485: ifeq -> 1529
    //   1488: aload #7
    //   1490: checkcast net/mcreator/jujutsucraft/entity/RockFragmentEntity
    //   1493: astore #32
    //   1495: aload #32
    //   1497: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1500: getstatic net/mcreator/jujutsucraft/entity/RockFragmentEntity.DATA_Magma : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1503: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1506: checkcast java/lang/Boolean
    //   1509: invokevirtual booleanValue : ()Z
    //   1512: ifeq -> 1529
    //   1515: aload #7
    //   1517: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1520: ldc_w 'effect'
    //   1523: ldc2_w 10.0
    //   1526: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1529: aload_0
    //   1530: aload #7
    //   1532: invokevirtual m_20185_ : ()D
    //   1535: aload #7
    //   1537: invokevirtual m_20186_ : ()D
    //   1540: aload #7
    //   1542: invokevirtual m_20206_ : ()F
    //   1545: f2d
    //   1546: ldc2_w 0.5
    //   1549: dmul
    //   1550: dadd
    //   1551: aload #7
    //   1553: invokevirtual m_20189_ : ()D
    //   1556: aload #7
    //   1558: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1561: dload #23
    //   1563: dconst_1
    //   1564: dcmpl
    //   1565: ifle -> 1765
    //   1568: aload #7
    //   1570: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1573: invokevirtual m_7096_ : ()D
    //   1576: dload #23
    //   1578: ddiv
    //   1579: dstore #17
    //   1581: aload #7
    //   1583: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1586: invokevirtual m_7098_ : ()D
    //   1589: dload #23
    //   1591: ddiv
    //   1592: dstore #19
    //   1594: aload #7
    //   1596: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1599: invokevirtual m_7094_ : ()D
    //   1602: dload #23
    //   1604: ddiv
    //   1605: dstore #21
    //   1607: aload #7
    //   1609: invokevirtual m_20185_ : ()D
    //   1612: dstore #13
    //   1614: aload #7
    //   1616: invokevirtual m_20186_ : ()D
    //   1619: aload #7
    //   1621: invokevirtual m_20206_ : ()F
    //   1624: f2d
    //   1625: ldc2_w 0.5
    //   1628: dmul
    //   1629: dadd
    //   1630: dstore #11
    //   1632: aload #7
    //   1634: invokevirtual m_20189_ : ()D
    //   1637: dstore #9
    //   1639: iconst_0
    //   1640: istore #32
    //   1642: iload #32
    //   1644: dload #23
    //   1646: d2i
    //   1647: if_icmpge -> 1765
    //   1650: aload #7
    //   1652: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1655: ldc_w 'Damage'
    //   1658: ldc2_w 10.0
    //   1661: dload #25
    //   1663: dmul
    //   1664: dconst_1
    //   1665: dload #23
    //   1667: ldc2_w 0.2
    //   1670: dmul
    //   1671: dadd
    //   1672: dmul
    //   1673: ldc2_w 18.0
    //   1676: invokestatic min : (DD)D
    //   1679: dload #29
    //   1681: dmul
    //   1682: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1685: aload #7
    //   1687: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1690: ldc_w 'Range'
    //   1693: ldc2_w 3.0
    //   1696: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1699: aload #7
    //   1701: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1704: ldc_w 'knockback'
    //   1707: ldc2_w 0.6
    //   1710: dload #23
    //   1712: ldc2_w 0.2
    //   1715: dmul
    //   1716: dadd
    //   1717: ldc2_w 1.5
    //   1720: invokestatic min : (DD)D
    //   1723: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1726: aload_0
    //   1727: dload #13
    //   1729: dload #11
    //   1731: dload #9
    //   1733: aload #7
    //   1735: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1738: dload #13
    //   1740: dload #17
    //   1742: dadd
    //   1743: dstore #13
    //   1745: dload #11
    //   1747: dload #19
    //   1749: dadd
    //   1750: dstore #11
    //   1752: dload #9
    //   1754: dload #21
    //   1756: dadd
    //   1757: dstore #9
    //   1759: iinc #32, 1
    //   1762: goto -> 1642
    //   1765: aload #7
    //   1767: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1770: invokevirtual m_7096_ : ()D
    //   1773: aload #7
    //   1775: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1778: invokevirtual m_7096_ : ()D
    //   1781: dmul
    //   1782: aload #7
    //   1784: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1787: invokevirtual m_7094_ : ()D
    //   1790: aload #7
    //   1792: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1795: invokevirtual m_7094_ : ()D
    //   1798: dmul
    //   1799: dadd
    //   1800: invokestatic sqrt : (D)D
    //   1803: dstore #23
    //   1805: aload #7
    //   1807: instanceof net/mcreator/jujutsucraft/entity/RockFragmentEntity
    //   1810: ifeq -> 2031
    //   1813: dload #23
    //   1815: ldc2_w 0.5
    //   1818: dcmpl
    //   1819: ifgt -> 1837
    //   1822: aload #7
    //   1824: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1827: ldc 'cnt3'
    //   1829: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1832: dconst_0
    //   1833: dcmpl
    //   1834: ifle -> 2010
    //   1837: aload #7
    //   1839: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1842: ldc_w 'Stop'
    //   1845: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1848: ifne -> 1995
    //   1851: iconst_0
    //   1852: istore #32
    //   1854: iload #32
    //   1856: bipush #25
    //   1858: if_icmpge -> 1992
    //   1861: aload #7
    //   1863: astore #33
    //   1865: aload #33
    //   1867: aload #7
    //   1869: invokevirtual m_146908_ : ()F
    //   1872: f2d
    //   1873: aload #7
    //   1875: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1878: ldc 'yaw_fix'
    //   1880: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1883: dadd
    //   1884: d2f
    //   1885: invokevirtual m_146922_ : (F)V
    //   1888: aload #33
    //   1890: aload #7
    //   1892: invokevirtual m_146909_ : ()F
    //   1895: f2d
    //   1896: aload #7
    //   1898: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1901: ldc 'pitch_fix'
    //   1903: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1906: dadd
    //   1907: d2f
    //   1908: invokevirtual m_146926_ : (F)V
    //   1911: aload #33
    //   1913: aload #33
    //   1915: invokevirtual m_146908_ : ()F
    //   1918: invokevirtual m_5618_ : (F)V
    //   1921: aload #33
    //   1923: aload #33
    //   1925: invokevirtual m_146908_ : ()F
    //   1928: invokevirtual m_5616_ : (F)V
    //   1931: aload #33
    //   1933: aload #33
    //   1935: invokevirtual m_146908_ : ()F
    //   1938: putfield f_19859_ : F
    //   1941: aload #33
    //   1943: aload #33
    //   1945: invokevirtual m_146909_ : ()F
    //   1948: putfield f_19860_ : F
    //   1951: aload #33
    //   1953: instanceof net/minecraft/world/entity/LivingEntity
    //   1956: ifeq -> 1986
    //   1959: aload #33
    //   1961: checkcast net/minecraft/world/entity/LivingEntity
    //   1964: astore #34
    //   1966: aload #34
    //   1968: aload #34
    //   1970: invokevirtual m_146908_ : ()F
    //   1973: putfield f_20884_ : F
    //   1976: aload #34
    //   1978: aload #34
    //   1980: invokevirtual m_146908_ : ()F
    //   1983: putfield f_20886_ : F
    //   1986: iinc #32, 1
    //   1989: goto -> 1854
    //   1992: goto -> 2031
    //   1995: aload #7
    //   1997: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2000: ldc_w 'Stop'
    //   2003: iconst_0
    //   2004: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2007: goto -> 2031
    //   2010: aload_0
    //   2011: aload #7
    //   2013: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2016: goto -> 2031
    //   2019: aload #7
    //   2021: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2024: ldc_w 'Damage'
    //   2027: dconst_0
    //   2028: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2031: aload #7
    //   2033: invokevirtual m_6084_ : ()Z
    //   2036: ifeq -> 2071
    //   2039: aload #7
    //   2041: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2044: ldc 'cnt1'
    //   2046: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2049: ldc2_w 200.0
    //   2052: dcmpl
    //   2053: ifgt -> 2071
    //   2056: aload #7
    //   2058: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2061: ldc 'skill'
    //   2063: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2066: dconst_0
    //   2067: dcmpl
    //   2068: ifne -> 2470
    //   2071: aload #7
    //   2073: invokevirtual m_20185_ : ()D
    //   2076: dstore #13
    //   2078: aload #7
    //   2080: invokevirtual m_20186_ : ()D
    //   2083: aload #7
    //   2085: invokevirtual m_20206_ : ()F
    //   2088: f2d
    //   2089: ldc2_w 0.5
    //   2092: dmul
    //   2093: dadd
    //   2094: dstore #11
    //   2096: aload #7
    //   2098: invokevirtual m_20189_ : ()D
    //   2101: dstore #9
    //   2103: aload #7
    //   2105: invokevirtual m_6084_ : ()Z
    //   2108: ifne -> 2347
    //   2111: aload #7
    //   2113: instanceof net/mcreator/jujutsucraft/entity/RockFragmentEntity
    //   2116: ifeq -> 2217
    //   2119: aload #7
    //   2121: checkcast net/mcreator/jujutsucraft/entity/RockFragmentEntity
    //   2124: astore #32
    //   2126: aload #32
    //   2128: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   2131: getstatic net/mcreator/jujutsucraft/entity/RockFragmentEntity.DATA_Magma : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   2134: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   2137: checkcast java/lang/Boolean
    //   2140: invokevirtual booleanValue : ()Z
    //   2143: ifeq -> 2217
    //   2146: aload_0
    //   2147: instanceof net/minecraft/server/level/ServerLevel
    //   2150: ifeq -> 2214
    //   2153: aload_0
    //   2154: checkcast net/minecraft/server/level/ServerLevel
    //   2157: astore #33
    //   2159: aload #33
    //   2161: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_MAGMA : Lnet/minecraftforge/registries/RegistryObject;
    //   2164: invokevirtual get : ()Ljava/lang/Object;
    //   2167: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2170: dload #13
    //   2172: dload #11
    //   2174: dload #9
    //   2176: ldc2_w 2.0
    //   2179: dload #25
    //   2181: dmul
    //   2182: dload #25
    //   2184: dmul
    //   2185: d2i
    //   2186: ldc2_w 0.25
    //   2189: dload #25
    //   2191: dmul
    //   2192: ldc2_w 0.25
    //   2195: dload #25
    //   2197: dmul
    //   2198: ldc2_w 0.25
    //   2201: dload #25
    //   2203: dmul
    //   2204: ldc2_w 0.25
    //   2207: dload #25
    //   2209: dmul
    //   2210: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2213: pop
    //   2214: goto -> 2279
    //   2217: aload_0
    //   2218: instanceof net/minecraft/server/level/ServerLevel
    //   2221: ifeq -> 2279
    //   2224: aload_0
    //   2225: checkcast net/minecraft/server/level/ServerLevel
    //   2228: astore #33
    //   2230: aload #33
    //   2232: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2235: dload #13
    //   2237: dload #11
    //   2239: dload #9
    //   2241: ldc2_w 5.0
    //   2244: dload #25
    //   2246: dmul
    //   2247: dload #25
    //   2249: dmul
    //   2250: d2i
    //   2251: ldc2_w 0.25
    //   2254: dload #25
    //   2256: dmul
    //   2257: ldc2_w 0.25
    //   2260: dload #25
    //   2262: dmul
    //   2263: ldc2_w 0.25
    //   2266: dload #25
    //   2268: dmul
    //   2269: ldc2_w 0.25
    //   2272: dload #25
    //   2274: dmul
    //   2275: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2278: pop
    //   2279: aload_0
    //   2280: instanceof net/minecraft/server/level/ServerLevel
    //   2283: ifeq -> 2347
    //   2286: aload_0
    //   2287: checkcast net/minecraft/server/level/ServerLevel
    //   2290: astore #32
    //   2292: aload #32
    //   2294: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BIG_SMOKE : Lnet/minecraftforge/registries/RegistryObject;
    //   2297: invokevirtual get : ()Ljava/lang/Object;
    //   2300: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2303: dload #13
    //   2305: dload #11
    //   2307: dload #9
    //   2309: ldc2_w 2.0
    //   2312: dload #25
    //   2314: dmul
    //   2315: dload #25
    //   2317: dmul
    //   2318: d2i
    //   2319: ldc2_w 0.25
    //   2322: dload #25
    //   2324: dmul
    //   2325: ldc2_w 0.25
    //   2328: dload #25
    //   2330: dmul
    //   2331: ldc2_w 0.25
    //   2334: dload #25
    //   2336: dmul
    //   2337: ldc2_w 0.25
    //   2340: dload #25
    //   2342: dmul
    //   2343: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2346: pop
    //   2347: aload #7
    //   2349: astore #32
    //   2351: aload #32
    //   2353: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2356: invokevirtual m_5776_ : ()Z
    //   2359: ifne -> 2454
    //   2362: aload #32
    //   2364: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2367: ifnull -> 2454
    //   2370: aload #32
    //   2372: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2375: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2378: new net/minecraft/commands/CommandSourceStack
    //   2381: dup
    //   2382: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2385: aload #32
    //   2387: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2390: aload #32
    //   2392: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2395: aload #32
    //   2397: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2400: instanceof net/minecraft/server/level/ServerLevel
    //   2403: ifeq -> 2417
    //   2406: aload #32
    //   2408: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2411: checkcast net/minecraft/server/level/ServerLevel
    //   2414: goto -> 2418
    //   2417: aconst_null
    //   2418: iconst_4
    //   2419: aload #32
    //   2421: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2424: invokeinterface getString : ()Ljava/lang/String;
    //   2429: aload #32
    //   2431: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2434: aload #32
    //   2436: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2439: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2442: aload #32
    //   2444: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2447: ldc_w 'kill @s'
    //   2450: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2453: pop
    //   2454: aload #7
    //   2456: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2459: invokevirtual m_5776_ : ()Z
    //   2462: ifne -> 2470
    //   2465: aload #7
    //   2467: invokevirtual m_146870_ : ()V
    //   2470: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #23	-> 0
    //   #24	-> 5
    //   #25	-> 6
    //   #26	-> 9
    //   #27	-> 12
    //   #28	-> 15
    //   #29	-> 18
    //   #30	-> 21
    //   #31	-> 24
    //   #32	-> 27
    //   #33	-> 30
    //   #34	-> 33
    //   #35	-> 36
    //   #36	-> 39
    //   #37	-> 42
    //   #38	-> 82
    //   #40	-> 117
    //   #41	-> 124
    //   #42	-> 142
    //   #43	-> 150
    //   #44	-> 172
    //   #45	-> 189
    //   #46	-> 195
    //   #47	-> 203
    //   #49	-> 218
    //   #50	-> 235
    //   #51	-> 270
    //   #53	-> 312
    //   #54	-> 329
    //   #55	-> 340
    //   #58	-> 348
    //   #60	-> 374
    //   #61	-> 391
    //   #62	-> 408
    //   #63	-> 416
    //   #64	-> 424
    //   #67	-> 466
    //   #68	-> 488
    //   #69	-> 503
    //   #70	-> 524
    //   #71	-> 545
    //   #72	-> 558
    //   #73	-> 592
    //   #74	-> 607
    //   #75	-> 622
    //   #76	-> 648
    //   #77	-> 669
    //   #80	-> 676
    //   #81	-> 684
    //   #82	-> 725
    //   #83	-> 733
    //   #84	-> 755
    //   #85	-> 772
    //   #86	-> 783
    //   #87	-> 799
    //   #88	-> 828
    //   #89	-> 839
    //   #92	-> 849
    //   #93	-> 866
    //   #94	-> 887
    //   #95	-> 902
    //   #96	-> 915
    //   #97	-> 962
    //   #98	-> 975
    //   #99	-> 1022
    //   #100	-> 1035
    //   #102	-> 1088
    //   #103	-> 1108
    //   #104	-> 1125
    //   #105	-> 1139
    //   #106	-> 1174
    //   #108	-> 1188
    //   #109	-> 1198
    //   #110	-> 1214
    //   #111	-> 1233
    //   #112	-> 1244
    //   #113	-> 1254
    //   #114	-> 1275
    //   #116	-> 1299
    //   #118	-> 1311
    //   #120	-> 1325
    //   #121	-> 1347
    //   #122	-> 1405
    //   #123	-> 1429
    //   #124	-> 1449
    //   #125	-> 1466
    //   #126	-> 1480
    //   #127	-> 1515
    //   #129	-> 1529
    //   #130	-> 1561
    //   #131	-> 1568
    //   #132	-> 1581
    //   #133	-> 1594
    //   #134	-> 1607
    //   #135	-> 1614
    //   #136	-> 1632
    //   #137	-> 1639
    //   #138	-> 1650
    //   #139	-> 1685
    //   #140	-> 1699
    //   #141	-> 1726
    //   #142	-> 1738
    //   #143	-> 1745
    //   #144	-> 1752
    //   #137	-> 1759
    //   #147	-> 1765
    //   #148	-> 1805
    //   #149	-> 1813
    //   #150	-> 1837
    //   #151	-> 1851
    //   #153	-> 1861
    //   #154	-> 1865
    //   #155	-> 1888
    //   #156	-> 1911
    //   #157	-> 1921
    //   #158	-> 1931
    //   #159	-> 1941
    //   #160	-> 1951
    //   #161	-> 1966
    //   #162	-> 1976
    //   #151	-> 1986
    //   #167	-> 1995
    //   #170	-> 2010
    //   #174	-> 2019
    //   #179	-> 2031
    //   #180	-> 2071
    //   #181	-> 2078
    //   #182	-> 2096
    //   #183	-> 2103
    //   #184	-> 2111
    //   #185	-> 2146
    //   #186	-> 2159
    //   #189	-> 2217
    //   #190	-> 2230
    //   #192	-> 2279
    //   #193	-> 2292
    //   #197	-> 2347
    //   #198	-> 2351
    //   #199	-> 2370
    //   #200	-> 2421
    //   #199	-> 2450
    //   #203	-> 2454
    //   #204	-> 2465
    //   #207	-> 2470
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   57	20	31	_datEntI	Lnet/mcreator/jujutsucraft/entity/EntityCrystalEntity;
    //   607	15	32	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/RockFragmentEntity;
    //   637	32	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   879	23	32	_level	Lnet/minecraft/world/level/Level;
    //   915	47	32	_level	Lnet/minecraft/server/level/ServerLevel;
    //   975	47	32	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1035	53	32	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1154	34	32	_datEntL67	Lnet/mcreator/jujutsucraft/entity/RockFragmentEntity;
    //   1495	34	32	_datEntL88	Lnet/mcreator/jujutsucraft/entity/RockFragmentEntity;
    //   1642	123	32	index0	I
    //   1966	20	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1865	121	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   1854	138	32	index1	I
    //   2159	55	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2126	91	32	_datEntL126	Lnet/mcreator/jujutsucraft/entity/RockFragmentEntity;
    //   2230	49	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2292	55	32	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2351	103	32	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	2471	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2471	1	x	D
    //   0	2471	3	y	D
    //   0	2471	5	z	D
    //   0	2471	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2462	8	logic_a	Z
    //   12	2459	9	z_pos	D
    //   15	2456	11	y_pos	D
    //   18	2453	13	x_pos	D
    //   21	2450	15	loop_num	D
    //   24	2447	17	x_power	D
    //   27	2444	19	y_power	D
    //   30	2441	21	z_power	D
    //   33	2438	23	speed	D
    //   36	2435	25	entity_size	D
    //   39	2432	27	dis	D
    //   42	2429	29	CNT6	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIRockFragmentProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */