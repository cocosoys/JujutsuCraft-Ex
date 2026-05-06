package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class MalevolentShrineActiveProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: ldc ''
    //   7: astore_2
    //   8: dconst_0
    //   9: dstore_3
    //   10: dconst_0
    //   11: dstore #5
    //   13: dconst_0
    //   14: dstore #7
    //   16: dconst_0
    //   17: dstore #9
    //   19: dconst_0
    //   20: dstore #11
    //   22: dconst_0
    //   23: dstore #13
    //   25: dconst_0
    //   26: dstore #15
    //   28: dconst_0
    //   29: dstore #17
    //   31: dconst_0
    //   32: dstore #19
    //   34: dconst_0
    //   35: dstore #21
    //   37: dconst_0
    //   38: dstore #23
    //   40: dconst_0
    //   41: dstore #25
    //   43: dconst_0
    //   44: dstore #27
    //   46: dconst_0
    //   47: dstore #29
    //   49: aload_0
    //   50: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   53: getfield DomainExpansionRadius : D
    //   56: aload_1
    //   57: instanceof net/minecraft/world/entity/LivingEntity
    //   60: ifeq -> 106
    //   63: aload_1
    //   64: checkcast net/minecraft/world/entity/LivingEntity
    //   67: astore #31
    //   69: aload #31
    //   71: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   74: invokevirtual get : ()Ljava/lang/Object;
    //   77: checkcast net/minecraft/world/effect/MobEffect
    //   80: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   83: ifeq -> 106
    //   86: aload #31
    //   88: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   91: invokevirtual get : ()Ljava/lang/Object;
    //   94: checkcast net/minecraft/world/effect/MobEffect
    //   97: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   100: invokevirtual m_19564_ : ()I
    //   103: goto -> 107
    //   106: iconst_0
    //   107: ifle -> 115
    //   110: bipush #18
    //   112: goto -> 116
    //   115: iconst_2
    //   116: i2d
    //   117: dmul
    //   118: dstore #9
    //   120: aload_1
    //   121: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   124: ldc 'skill'
    //   126: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   129: dstore_3
    //   130: aload_1
    //   131: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   134: ldc 'COOLDOWN_TICKS'
    //   136: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   139: dstore #11
    //   141: aload_1
    //   142: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   145: ldc 'y_knockback'
    //   147: ldc2_w -0.1
    //   150: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   153: iconst_0
    //   154: istore #31
    //   156: iload #31
    //   158: iconst_4
    //   159: if_icmpge -> 556
    //   162: dload #5
    //   164: ldc2_w 2.0
    //   167: drem
    //   168: dconst_0
    //   169: dcmpl
    //   170: ifne -> 177
    //   173: dconst_1
    //   174: goto -> 180
    //   177: ldc2_w -1.0
    //   180: dstore #25
    //   182: dload #5
    //   184: ldc2_w 4.0
    //   187: drem
    //   188: dconst_1
    //   189: dcmpg
    //   190: ifgt -> 197
    //   193: dconst_1
    //   194: goto -> 200
    //   197: ldc2_w -1.0
    //   200: dstore #29
    //   202: aload_1
    //   203: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   206: ldc 'x_pos_doma'
    //   208: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   211: dload #9
    //   213: ldc2_w 0.25
    //   216: dmul
    //   217: dload #25
    //   219: dmul
    //   220: dadd
    //   221: dstore #13
    //   223: aload_1
    //   224: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   227: ldc 'y_pos_doma'
    //   229: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   232: dload #9
    //   234: ldc2_w 0.25
    //   237: dmul
    //   238: dadd
    //   239: ldc2_w 15.0
    //   242: dsub
    //   243: dstore #27
    //   245: aload_1
    //   246: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   249: ldc 'z_pos_doma'
    //   251: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   254: dload #9
    //   256: ldc2_w 0.25
    //   259: dmul
    //   260: dload #29
    //   262: dmul
    //   263: dadd
    //   264: dstore #15
    //   266: aload_1
    //   267: instanceof net/minecraft/world/entity/LivingEntity
    //   270: ifeq -> 316
    //   273: aload_1
    //   274: checkcast net/minecraft/world/entity/LivingEntity
    //   277: astore #32
    //   279: aload #32
    //   281: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   284: invokevirtual get : ()Ljava/lang/Object;
    //   287: checkcast net/minecraft/world/effect/MobEffect
    //   290: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   293: ifeq -> 316
    //   296: aload #32
    //   298: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   301: invokevirtual get : ()Ljava/lang/Object;
    //   304: checkcast net/minecraft/world/effect/MobEffect
    //   307: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   310: invokevirtual m_19557_ : ()I
    //   313: goto -> 317
    //   316: iconst_0
    //   317: iconst_2
    //   318: irem
    //   319: iconst_1
    //   320: if_icmpne -> 350
    //   323: aload_1
    //   324: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   327: ldc 'skill'
    //   329: ldc2_w 105.0
    //   332: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   335: aload_1
    //   336: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   339: ldc 'COOLDOWN_TICKS'
    //   341: ldc2_w 50.0
    //   344: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   347: goto -> 374
    //   350: aload_1
    //   351: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   354: ldc 'skill'
    //   356: ldc2_w 106.0
    //   359: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   362: aload_1
    //   363: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   366: ldc 'COOLDOWN_TICKS'
    //   368: ldc2_w 100.0
    //   371: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   374: aload_1
    //   375: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   378: ldc 'Damage'
    //   380: ldc2_w 10.5
    //   383: aload_1
    //   384: instanceof net/minecraft/world/entity/LivingEntity
    //   387: ifeq -> 433
    //   390: aload_1
    //   391: checkcast net/minecraft/world/entity/LivingEntity
    //   394: astore #32
    //   396: aload #32
    //   398: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   401: invokevirtual get : ()Ljava/lang/Object;
    //   404: checkcast net/minecraft/world/effect/MobEffect
    //   407: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   410: ifeq -> 433
    //   413: aload #32
    //   415: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   418: invokevirtual get : ()Ljava/lang/Object;
    //   421: checkcast net/minecraft/world/effect/MobEffect
    //   424: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   427: invokevirtual m_19557_ : ()I
    //   430: goto -> 434
    //   433: iconst_0
    //   434: bipush #10
    //   436: irem
    //   437: i2d
    //   438: ldc2_w 0.1
    //   441: dmul
    //   442: dadd
    //   443: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   446: aload_1
    //   447: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   450: ldc 'Range'
    //   452: dload #9
    //   454: ldc2_w 0.5
    //   457: dmul
    //   458: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   461: aload_1
    //   462: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   465: ldc 'effect'
    //   467: dconst_1
    //   468: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   471: aload_1
    //   472: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   475: ldc 'effectConfirm'
    //   477: dconst_1
    //   478: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   481: aload_1
    //   482: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   485: ldc 'knockback'
    //   487: ldc2_w 0.001
    //   490: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   493: aload_1
    //   494: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   497: ldc 'swing'
    //   499: iconst_0
    //   500: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   503: aload_1
    //   504: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   507: ldc 'attack'
    //   509: iconst_0
    //   510: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   513: aload_1
    //   514: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   517: ldc 'DomainAttack'
    //   519: iconst_1
    //   520: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   523: aload_1
    //   524: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   527: ldc 'ExtinctionBlock'
    //   529: iconst_1
    //   530: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   533: aload_0
    //   534: dload #13
    //   536: dload #27
    //   538: dload #15
    //   540: aload_1
    //   541: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   544: dload #5
    //   546: dconst_1
    //   547: dadd
    //   548: dstore #5
    //   550: iinc #31, 1
    //   553: goto -> 156
    //   556: aload_1
    //   557: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   560: ldc 'ExtinctionBlock'
    //   562: iconst_0
    //   563: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   566: aload_1
    //   567: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   570: ldc 'y_knockback'
    //   572: dconst_0
    //   573: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   576: aload_1
    //   577: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   580: ldc 'skill'
    //   582: dload_3
    //   583: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   586: aload_1
    //   587: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   590: ldc 'COOLDOWN_TICKS'
    //   592: dload #11
    //   594: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   597: aload_1
    //   598: instanceof net/minecraft/world/entity/LivingEntity
    //   601: ifeq -> 647
    //   604: aload_1
    //   605: checkcast net/minecraft/world/entity/LivingEntity
    //   608: astore #31
    //   610: aload #31
    //   612: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   615: invokevirtual get : ()Ljava/lang/Object;
    //   618: checkcast net/minecraft/world/effect/MobEffect
    //   621: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   624: ifeq -> 647
    //   627: aload #31
    //   629: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   632: invokevirtual get : ()Ljava/lang/Object;
    //   635: checkcast net/minecraft/world/effect/MobEffect
    //   638: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   641: invokevirtual m_19564_ : ()I
    //   644: goto -> 648
    //   647: iconst_0
    //   648: ifle -> 1627
    //   651: aload_1
    //   652: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   655: ldc 'dust_amount'
    //   657: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   660: dconst_0
    //   661: dcmpg
    //   662: ifgt -> 675
    //   665: aload_1
    //   666: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   669: ldc 'dust_amount'
    //   671: dconst_1
    //   672: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   675: aload_1
    //   676: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   679: ldc 'x_pos_doma'
    //   681: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   684: dstore #23
    //   686: aload_1
    //   687: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   690: ldc 'y_pos_doma'
    //   692: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   695: dstore #17
    //   697: aload_1
    //   698: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   701: ldc 'z_pos_doma'
    //   703: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   706: dstore #7
    //   708: dconst_0
    //   709: dstore #25
    //   711: iconst_0
    //   712: istore #32
    //   714: iload #32
    //   716: sipush #512
    //   719: if_icmpge -> 1021
    //   722: invokestatic random : ()D
    //   725: ldc2_w 360.0
    //   728: dmul
    //   729: invokestatic toRadians : (D)D
    //   732: dstore #5
    //   734: dload #9
    //   736: ldc2_w 0.5
    //   739: dmul
    //   740: invokestatic random : ()D
    //   743: ldc2_w 2.0
    //   746: dmul
    //   747: dconst_1
    //   748: dsub
    //   749: dmul
    //   750: dstore #19
    //   752: dload #23
    //   754: dload #5
    //   756: invokestatic sin : (D)D
    //   759: dload #19
    //   761: dmul
    //   762: dadd
    //   763: dstore #13
    //   765: dload #17
    //   767: invokestatic random : ()D
    //   770: dload #9
    //   772: dmul
    //   773: ldc2_w 0.2
    //   776: dmul
    //   777: dadd
    //   778: dstore #27
    //   780: dload #7
    //   782: dload #5
    //   784: invokestatic cos : (D)D
    //   787: dload #19
    //   789: dmul
    //   790: dadd
    //   791: dstore #15
    //   793: aload_0
    //   794: dload #13
    //   796: dload #27
    //   798: dload #15
    //   800: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   803: invokeinterface m_46859_ : (Lnet/minecraft/core/BlockPos;)Z
    //   808: ifne -> 1009
    //   811: aload_1
    //   812: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   815: ldc 'dust_amount'
    //   817: aload_1
    //   818: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   821: ldc 'dust_amount'
    //   823: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   826: dconst_1
    //   827: dadd
    //   828: ldc2_w 200.0
    //   831: invokestatic min : (DD)D
    //   834: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   837: aload_0
    //   838: instanceof net/minecraft/server/level/ServerLevel
    //   841: ifeq -> 876
    //   844: aload_0
    //   845: checkcast net/minecraft/server/level/ServerLevel
    //   848: astore #33
    //   850: aload #33
    //   852: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   855: dload #13
    //   857: dload #27
    //   859: dload #15
    //   861: iconst_2
    //   862: ldc2_w 1.5
    //   865: ldc2_w 1.5
    //   868: ldc2_w 1.5
    //   871: dconst_0
    //   872: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   875: pop
    //   876: aload_0
    //   877: instanceof net/minecraft/server/level/ServerLevel
    //   880: ifeq -> 917
    //   883: aload_0
    //   884: checkcast net/minecraft/server/level/ServerLevel
    //   887: astore #33
    //   889: aload #33
    //   891: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   894: dload #13
    //   896: dload #27
    //   898: dload #15
    //   900: iconst_2
    //   901: ldc2_w 1.5
    //   904: ldc2_w 1.5
    //   907: ldc2_w 1.5
    //   910: ldc2_w 0.5
    //   913: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   916: pop
    //   917: aload_1
    //   918: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   921: ldc 'noParticle'
    //   923: iconst_1
    //   924: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   927: aload_1
    //   928: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   931: ldc 'ExtinctionBlock'
    //   933: iconst_1
    //   934: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   937: aload_1
    //   938: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   941: ldc 'BlockRange'
    //   943: ldc2_w 16.0
    //   946: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   949: aload_1
    //   950: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   953: ldc 'BlockDamage'
    //   955: ldc2_w 99.0
    //   958: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   961: aload_0
    //   962: dload #13
    //   964: dload #27
    //   966: dload #17
    //   968: ldc2_w 8.0
    //   971: dadd
    //   972: invokestatic max : (DD)D
    //   975: dload #15
    //   977: aload_1
    //   978: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   981: dload #25
    //   983: ldc2_w 32.0
    //   986: dcmpg
    //   987: ifge -> 993
    //   990: goto -> 1021
    //   993: dload #25
    //   995: ldc2_w 512.0
    //   998: ddiv
    //   999: invokestatic random : ()D
    //   1002: dcmpg
    //   1003: ifge -> 1009
    //   1006: goto -> 1021
    //   1009: dload #25
    //   1011: dconst_1
    //   1012: dadd
    //   1013: dstore #25
    //   1015: iinc #32, 1
    //   1018: goto -> 714
    //   1021: aload_1
    //   1022: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1025: ldc 'dust_amount'
    //   1027: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1030: ldc2_w 200.0
    //   1033: ddiv
    //   1034: ldc2_w 10.0
    //   1037: dmul
    //   1038: invokestatic round : (D)J
    //   1041: l2d
    //   1042: dstore #21
    //   1044: aload_1
    //   1045: instanceof net/minecraft/world/entity/player/Player
    //   1048: ifeq -> 1227
    //   1051: aload_1
    //   1052: instanceof net/minecraft/world/entity/LivingEntity
    //   1055: ifeq -> 1101
    //   1058: aload_1
    //   1059: checkcast net/minecraft/world/entity/LivingEntity
    //   1062: astore #32
    //   1064: aload #32
    //   1066: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   1069: invokevirtual get : ()Ljava/lang/Object;
    //   1072: checkcast net/minecraft/world/effect/MobEffect
    //   1075: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1078: ifeq -> 1101
    //   1081: aload #32
    //   1083: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   1086: invokevirtual get : ()Ljava/lang/Object;
    //   1089: checkcast net/minecraft/world/effect/MobEffect
    //   1092: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1095: invokevirtual m_19557_ : ()I
    //   1098: goto -> 1102
    //   1101: iconst_0
    //   1102: bipush #10
    //   1104: irem
    //   1105: ifne -> 1227
    //   1108: ldc 'DUST'
    //   1110: astore #33
    //   1112: aload_1
    //   1113: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1116: aconst_null
    //   1117: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1120: aload #33
    //   1122: aload_1
    //   1123: <illegal opcode> accept : (Ljava/lang/String;Lnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1128: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1131: ldc ''
    //   1133: astore #33
    //   1135: aload_1
    //   1136: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1139: aconst_null
    //   1140: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1143: aload #33
    //   1145: aload_1
    //   1146: <illegal opcode> accept : (Ljava/lang/String;Lnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1151: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1154: ldc_w '§l§4'
    //   1157: astore_2
    //   1158: dconst_0
    //   1159: dstore #25
    //   1161: iconst_0
    //   1162: istore #33
    //   1164: iload #33
    //   1166: bipush #10
    //   1168: if_icmpge -> 1205
    //   1171: dload #25
    //   1173: dload #21
    //   1175: dcmpl
    //   1176: ifne -> 1186
    //   1179: aload_2
    //   1180: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   1185: astore_2
    //   1186: dload #25
    //   1188: dconst_1
    //   1189: dadd
    //   1190: dstore #25
    //   1192: aload_2
    //   1193: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   1198: astore_2
    //   1199: iinc #33, 1
    //   1202: goto -> 1164
    //   1205: aload_2
    //   1206: astore #33
    //   1208: aload_1
    //   1209: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1212: aconst_null
    //   1213: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1216: aload #33
    //   1218: aload_1
    //   1219: <illegal opcode> accept : (Ljava/lang/String;Lnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1224: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1227: aload_1
    //   1228: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1231: ldc 'x_pos_doma'
    //   1233: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1236: dstore #13
    //   1238: aload_1
    //   1239: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1242: ldc 'y_pos_doma'
    //   1244: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1247: dstore #27
    //   1249: aload_1
    //   1250: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1253: ldc 'z_pos_doma'
    //   1255: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1258: dstore #15
    //   1260: aload_1
    //   1261: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1264: ldc 'skill'
    //   1266: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1269: ldc2_w 107.0
    //   1272: dcmpl
    //   1273: ifne -> 1349
    //   1276: iconst_0
    //   1277: istore #32
    //   1279: iload #32
    //   1281: dload #21
    //   1283: dconst_1
    //   1284: dadd
    //   1285: d2i
    //   1286: if_icmpge -> 1346
    //   1289: aload_0
    //   1290: instanceof net/minecraft/server/level/ServerLevel
    //   1293: ifeq -> 1340
    //   1296: aload_0
    //   1297: checkcast net/minecraft/server/level/ServerLevel
    //   1300: astore #33
    //   1302: aload #33
    //   1304: getstatic net/minecraft/core/particles/ParticleTypes.f_123790_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1307: dload #13
    //   1309: dload #27
    //   1311: dload #15
    //   1313: bipush #50
    //   1315: dload #9
    //   1317: ldc2_w 0.25
    //   1320: dmul
    //   1321: dload #9
    //   1323: ldc2_w 0.25
    //   1326: dmul
    //   1327: dload #9
    //   1329: ldc2_w 0.25
    //   1332: dmul
    //   1333: ldc2_w 0.1
    //   1336: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1339: pop
    //   1340: iinc #32, 1
    //   1343: goto -> 1279
    //   1346: goto -> 1419
    //   1349: iconst_0
    //   1350: istore #32
    //   1352: iload #32
    //   1354: dload #21
    //   1356: dconst_1
    //   1357: dadd
    //   1358: d2i
    //   1359: if_icmpge -> 1419
    //   1362: aload_0
    //   1363: instanceof net/minecraft/server/level/ServerLevel
    //   1366: ifeq -> 1413
    //   1369: aload_0
    //   1370: checkcast net/minecraft/server/level/ServerLevel
    //   1373: astore #33
    //   1375: aload #33
    //   1377: getstatic net/minecraft/core/particles/ParticleTypes.f_123783_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1380: dload #13
    //   1382: dload #27
    //   1384: dload #15
    //   1386: bipush #50
    //   1388: dload #9
    //   1390: ldc2_w 0.25
    //   1393: dmul
    //   1394: dload #9
    //   1396: ldc2_w 0.25
    //   1399: dmul
    //   1400: dload #9
    //   1402: ldc2_w 0.25
    //   1405: dmul
    //   1406: ldc2_w 0.1
    //   1409: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1412: pop
    //   1413: iinc #32, 1
    //   1416: goto -> 1352
    //   1419: aload_1
    //   1420: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1423: ldc_w 'Failed'
    //   1426: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1429: ifne -> 1627
    //   1432: new java/util/ArrayList
    //   1435: dup
    //   1436: aload_0
    //   1437: invokeinterface m_6907_ : ()Ljava/util/List;
    //   1442: invokespecial <init> : (Ljava/util/Collection;)V
    //   1445: invokevirtual iterator : ()Ljava/util/Iterator;
    //   1448: astore #32
    //   1450: aload #32
    //   1452: invokeinterface hasNext : ()Z
    //   1457: ifeq -> 1627
    //   1460: aload #32
    //   1462: invokeinterface next : ()Ljava/lang/Object;
    //   1467: checkcast net/minecraft/world/entity/Entity
    //   1470: astore #33
    //   1472: aload_0
    //   1473: aload_1
    //   1474: aload #33
    //   1476: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1479: ifeq -> 1624
    //   1482: aload #33
    //   1484: astore #34
    //   1486: aload #34
    //   1488: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1491: invokevirtual m_5776_ : ()Z
    //   1494: ifne -> 1624
    //   1497: aload #34
    //   1499: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1502: ifnull -> 1624
    //   1505: aload #34
    //   1507: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1510: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1513: new net/minecraft/commands/CommandSourceStack
    //   1516: dup
    //   1517: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1520: aload #34
    //   1522: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1525: aload #34
    //   1527: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1530: aload #34
    //   1532: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1535: instanceof net/minecraft/server/level/ServerLevel
    //   1538: ifeq -> 1552
    //   1541: aload #34
    //   1543: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1546: checkcast net/minecraft/server/level/ServerLevel
    //   1549: goto -> 1553
    //   1552: aconst_null
    //   1553: iconst_4
    //   1554: aload #34
    //   1556: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1559: invokeinterface getString : ()Ljava/lang/String;
    //   1564: aload #34
    //   1566: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1569: aload #34
    //   1571: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1574: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1577: aload #34
    //   1579: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1582: dload #23
    //   1584: dload #17
    //   1586: dload #7
    //   1588: dload #9
    //   1590: ldc2_w 0.25
    //   1593: dmul
    //   1594: dload #9
    //   1596: ldc2_w 0.25
    //   1599: dmul
    //   1600: dload #9
    //   1602: ldc2_w 0.25
    //   1605: dmul
    //   1606: ldc2_w 4.0
    //   1609: dload #9
    //   1611: dmul
    //   1612: invokestatic round : (D)J
    //   1615: <illegal opcode> makeConcatWithConstants : (DDDDDDJ)Ljava/lang/String;
    //   1620: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1623: pop
    //   1624: goto -> 1450
    //   1627: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #20	-> 0
    //   #21	-> 4
    //   #22	-> 5
    //   #23	-> 8
    //   #24	-> 10
    //   #25	-> 13
    //   #26	-> 16
    //   #27	-> 19
    //   #28	-> 22
    //   #29	-> 25
    //   #30	-> 28
    //   #31	-> 31
    //   #32	-> 34
    //   #33	-> 37
    //   #34	-> 40
    //   #35	-> 43
    //   #36	-> 46
    //   #38	-> 49
    //   #37	-> 50
    //   #38	-> 56
    //   #39	-> 120
    //   #40	-> 130
    //   #41	-> 141
    //   #42	-> 153
    //   #43	-> 162
    //   #44	-> 182
    //   #45	-> 202
    //   #46	-> 223
    //   #47	-> 245
    //   #48	-> 266
    //   #49	-> 323
    //   #50	-> 335
    //   #52	-> 350
    //   #53	-> 362
    //   #55	-> 374
    //   #56	-> 380
    //   #55	-> 443
    //   #57	-> 446
    //   #58	-> 461
    //   #59	-> 471
    //   #60	-> 481
    //   #61	-> 493
    //   #62	-> 503
    //   #63	-> 513
    //   #64	-> 523
    //   #65	-> 533
    //   #66	-> 544
    //   #42	-> 550
    //   #68	-> 556
    //   #69	-> 566
    //   #70	-> 576
    //   #71	-> 586
    //   #72	-> 597
    //   #73	-> 651
    //   #74	-> 665
    //   #76	-> 675
    //   #77	-> 686
    //   #78	-> 697
    //   #79	-> 708
    //   #80	-> 711
    //   #81	-> 722
    //   #82	-> 734
    //   #83	-> 752
    //   #84	-> 765
    //   #85	-> 780
    //   #86	-> 793
    //   #87	-> 811
    //   #88	-> 837
    //   #89	-> 850
    //   #90	-> 876
    //   #91	-> 889
    //   #92	-> 917
    //   #93	-> 927
    //   #94	-> 937
    //   #95	-> 949
    //   #96	-> 961
    //   #97	-> 981
    //   #98	-> 990
    //   #100	-> 993
    //   #101	-> 1006
    //   #104	-> 1009
    //   #80	-> 1015
    //   #106	-> 1021
    //   #107	-> 1044
    //   #108	-> 1051
    //   #110	-> 1108
    //   #111	-> 1112
    //   #117	-> 1131
    //   #118	-> 1135
    //   #123	-> 1154
    //   #124	-> 1158
    //   #125	-> 1161
    //   #126	-> 1171
    //   #127	-> 1179
    //   #129	-> 1186
    //   #130	-> 1192
    //   #125	-> 1199
    //   #133	-> 1205
    //   #134	-> 1208
    //   #141	-> 1227
    //   #142	-> 1238
    //   #143	-> 1249
    //   #144	-> 1260
    //   #145	-> 1276
    //   #146	-> 1289
    //   #147	-> 1302
    //   #145	-> 1340
    //   #150	-> 1349
    //   #151	-> 1362
    //   #152	-> 1375
    //   #150	-> 1413
    //   #155	-> 1419
    //   #156	-> 1432
    //   #157	-> 1472
    //   #159	-> 1482
    //   #160	-> 1486
    //   #161	-> 1505
    //   #162	-> 1522
    //   #163	-> 1566
    //   #165	-> 1612
    //   #161	-> 1620
    //   #169	-> 1624
    //   #172	-> 1627
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   69	37	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   279	37	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   396	37	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   156	400	31	index0	I
    //   610	37	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   850	26	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   889	28	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   714	307	32	index1	I
    //   1064	37	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1112	19	33	_setval	Ljava/lang/String;
    //   1135	19	33	_setval	Ljava/lang/String;
    //   1164	41	33	index2	I
    //   1208	19	33	_setval	Ljava/lang/String;
    //   1302	38	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1279	67	32	index3	I
    //   1375	38	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1352	67	32	index4	I
    //   1486	138	34	_ent	Lnet/minecraft/world/entity/Entity;
    //   1472	152	33	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   0	1628	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1628	1	entity	Lnet/minecraft/world/entity/Entity;
    //   8	1620	2	STR1	Ljava/lang/String;
    //   10	1618	3	old_skill	D
    //   13	1615	5	count_A	D
    //   16	1612	7	z_center	D
    //   19	1609	9	range	D
    //   22	1606	11	old_cooldown	D
    //   25	1603	13	x_pos	D
    //   28	1600	15	z_pos	D
    //   31	1597	17	y_center	D
    //   34	1594	19	dis	D
    //   37	1591	21	dust_amount	D
    //   40	1588	23	x_center	D
    //   43	1585	25	num1	D
    //   46	1582	27	y_pos	D
    //   49	1579	29	num2	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\MalevolentShrineActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */