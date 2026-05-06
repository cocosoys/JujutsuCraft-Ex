package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpirit3Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: dconst_0
    //   13: dstore #12
    //   15: dconst_0
    //   16: dstore #14
    //   18: aconst_null
    //   19: astore #16
    //   21: aload #7
    //   23: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade39Entity
    //   26: ifeq -> 107
    //   29: aload_0
    //   30: instanceof net/minecraft/server/level/ServerLevel
    //   33: ifeq -> 107
    //   36: aload_0
    //   37: checkcast net/minecraft/server/level/ServerLevel
    //   40: astore #17
    //   42: aload #17
    //   44: getstatic net/minecraft/core/particles/ParticleTypes.f_123746_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   47: dload_1
    //   48: dload_3
    //   49: aload #7
    //   51: invokevirtual m_20206_ : ()F
    //   54: f2d
    //   55: ldc2_w 0.5
    //   58: dmul
    //   59: dadd
    //   60: dload #5
    //   62: dconst_1
    //   63: aload #7
    //   65: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   68: dmul
    //   69: d2i
    //   70: aload #7
    //   72: invokevirtual m_20205_ : ()F
    //   75: f2d
    //   76: ldc2_w 0.25
    //   79: dmul
    //   80: aload #7
    //   82: invokevirtual m_20206_ : ()F
    //   85: f2d
    //   86: ldc2_w 0.5
    //   89: dmul
    //   90: aload #7
    //   92: invokevirtual m_20205_ : ()F
    //   95: f2d
    //   96: ldc2_w 0.25
    //   99: dmul
    //   100: ldc2_w 0.1
    //   103: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   106: pop
    //   107: aload #7
    //   109: invokevirtual m_6084_ : ()Z
    //   112: ifeq -> 940
    //   115: aload_0
    //   116: dload_1
    //   117: dload_3
    //   118: dload #5
    //   120: aload #7
    //   122: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   125: aload #7
    //   127: instanceof net/minecraft/world/entity/LivingEntity
    //   130: ifeq -> 157
    //   133: aload #7
    //   135: checkcast net/minecraft/world/entity/LivingEntity
    //   138: astore #17
    //   140: aload #17
    //   142: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   145: invokevirtual get : ()Ljava/lang/Object;
    //   148: checkcast net/minecraft/world/effect/MobEffect
    //   151: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   154: ifne -> 211
    //   157: aload #7
    //   159: instanceof net/minecraft/world/entity/LivingEntity
    //   162: ifeq -> 211
    //   165: aload #7
    //   167: checkcast net/minecraft/world/entity/LivingEntity
    //   170: astore #18
    //   172: aload #18
    //   174: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   177: invokevirtual m_5776_ : ()Z
    //   180: ifne -> 211
    //   183: aload #18
    //   185: new net/minecraft/world/effect/MobEffectInstance
    //   188: dup
    //   189: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   192: invokevirtual get : ()Ljava/lang/Object;
    //   195: checkcast net/minecraft/world/effect/MobEffect
    //   198: ldc 2147483647
    //   200: bipush #9
    //   202: iconst_0
    //   203: iconst_0
    //   204: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   207: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   210: pop
    //   211: aload #7
    //   213: instanceof net/minecraft/world/entity/LivingEntity
    //   216: ifeq -> 243
    //   219: aload #7
    //   221: checkcast net/minecraft/world/entity/LivingEntity
    //   224: astore #17
    //   226: aload #17
    //   228: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   231: invokevirtual get : ()Ljava/lang/Object;
    //   234: checkcast net/minecraft/world/effect/MobEffect
    //   237: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   240: ifne -> 267
    //   243: aload #7
    //   245: instanceof net/minecraft/world/entity/LivingEntity
    //   248: ifeq -> 267
    //   251: aload #7
    //   253: checkcast net/minecraft/world/entity/LivingEntity
    //   256: astore #18
    //   258: aload #18
    //   260: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   263: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   266: pop
    //   267: aload #7
    //   269: instanceof net/minecraft/world/entity/LivingEntity
    //   272: ifeq -> 293
    //   275: aload #7
    //   277: checkcast net/minecraft/world/entity/LivingEntity
    //   280: astore #17
    //   282: aload #17
    //   284: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   287: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   290: ifne -> 495
    //   293: aload #7
    //   295: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade312Entity
    //   298: ifeq -> 309
    //   301: ldc2_w 4.0
    //   304: dstore #14
    //   306: goto -> 446
    //   309: aload #7
    //   311: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade35Entity
    //   314: ifne -> 333
    //   317: aload #7
    //   319: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade36Entity
    //   322: ifne -> 333
    //   325: aload #7
    //   327: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade313Entity
    //   330: ifeq -> 341
    //   333: ldc2_w 3.0
    //   336: dstore #14
    //   338: goto -> 446
    //   341: aload #7
    //   343: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade31Entity
    //   346: ifne -> 405
    //   349: aload #7
    //   351: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade34Entity
    //   354: ifne -> 405
    //   357: aload #7
    //   359: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade314Entity
    //   362: ifne -> 405
    //   365: aload #7
    //   367: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade318Entity
    //   370: ifne -> 405
    //   373: aload #7
    //   375: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade319Entity
    //   378: ifne -> 405
    //   381: aload #7
    //   383: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade320Entity
    //   386: ifne -> 405
    //   389: aload #7
    //   391: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade322Entity
    //   394: ifne -> 405
    //   397: aload #7
    //   399: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade323Entity
    //   402: ifeq -> 411
    //   405: dconst_1
    //   406: dstore #14
    //   408: goto -> 446
    //   411: aload #7
    //   413: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade33Entity
    //   416: ifne -> 435
    //   419: aload #7
    //   421: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade37Entity
    //   424: ifne -> 435
    //   427: aload #7
    //   429: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade317Entity
    //   432: ifeq -> 441
    //   435: dconst_0
    //   436: dstore #14
    //   438: goto -> 446
    //   441: ldc2_w 2.0
    //   444: dstore #14
    //   446: aload #7
    //   448: instanceof net/minecraft/world/entity/LivingEntity
    //   451: ifeq -> 495
    //   454: aload #7
    //   456: checkcast net/minecraft/world/entity/LivingEntity
    //   459: astore #18
    //   461: aload #18
    //   463: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   466: invokevirtual m_5776_ : ()Z
    //   469: ifne -> 495
    //   472: aload #18
    //   474: new net/minecraft/world/effect/MobEffectInstance
    //   477: dup
    //   478: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   481: ldc 2147483647
    //   483: dload #14
    //   485: d2i
    //   486: iconst_0
    //   487: iconst_0
    //   488: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   491: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   494: pop
    //   495: aload #7
    //   497: instanceof net/minecraft/world/entity/LivingEntity
    //   500: ifeq -> 521
    //   503: aload #7
    //   505: checkcast net/minecraft/world/entity/LivingEntity
    //   508: astore #17
    //   510: aload #17
    //   512: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   515: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   518: ifne -> 568
    //   521: aload #7
    //   523: instanceof net/minecraft/world/entity/LivingEntity
    //   526: ifeq -> 568
    //   529: aload #7
    //   531: checkcast net/minecraft/world/entity/LivingEntity
    //   534: astore #18
    //   536: aload #18
    //   538: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   541: invokevirtual m_5776_ : ()Z
    //   544: ifne -> 568
    //   547: aload #18
    //   549: new net/minecraft/world/effect/MobEffectInstance
    //   552: dup
    //   553: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   556: ldc 2147483647
    //   558: iconst_0
    //   559: iconst_0
    //   560: iconst_0
    //   561: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   564: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   567: pop
    //   568: aload #7
    //   570: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   573: ldc 'skill'
    //   575: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   578: dconst_1
    //   579: dcmpl
    //   580: ifne -> 596
    //   583: aload_0
    //   584: dload_1
    //   585: dload_3
    //   586: dload #5
    //   588: aload #7
    //   590: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   593: goto -> 899
    //   596: aload #7
    //   598: instanceof net/minecraft/world/entity/Mob
    //   601: ifeq -> 619
    //   604: aload #7
    //   606: checkcast net/minecraft/world/entity/Mob
    //   609: astore #17
    //   611: aload #17
    //   613: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   616: goto -> 620
    //   619: aconst_null
    //   620: instanceof net/minecraft/world/entity/LivingEntity
    //   623: ifeq -> 888
    //   626: aload #7
    //   628: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   631: ldc 'cnt_x'
    //   633: aload #7
    //   635: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   638: ldc 'cnt_x'
    //   640: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   643: dconst_1
    //   644: dadd
    //   645: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   648: aload #7
    //   650: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade312Entity
    //   653: ifeq -> 810
    //   656: aload #7
    //   658: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   661: ldc 'cnt_x'
    //   663: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   666: ldc2_w 10.0
    //   669: dcmpl
    //   670: ifle -> 810
    //   673: aload #7
    //   675: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   678: ldc 'skill'
    //   680: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   683: dconst_0
    //   684: dcmpl
    //   685: ifne -> 810
    //   688: aload #7
    //   690: instanceof net/minecraft/world/entity/LivingEntity
    //   693: ifeq -> 720
    //   696: aload #7
    //   698: checkcast net/minecraft/world/entity/LivingEntity
    //   701: astore #18
    //   703: aload #18
    //   705: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   708: invokevirtual get : ()Ljava/lang/Object;
    //   711: checkcast net/minecraft/world/effect/MobEffect
    //   714: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   717: ifne -> 810
    //   720: aload #7
    //   722: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   725: ldc 'cnt_x'
    //   727: ldc2_w -40.0
    //   730: invokestatic random : ()D
    //   733: ldc2_w 40.0
    //   736: dmul
    //   737: dsub
    //   738: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   741: aload #7
    //   743: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   746: aload #7
    //   748: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   751: ldc 'skill'
    //   753: dconst_1
    //   754: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   757: aload #7
    //   759: instanceof net/minecraft/world/entity/LivingEntity
    //   762: ifeq -> 810
    //   765: aload #7
    //   767: checkcast net/minecraft/world/entity/LivingEntity
    //   770: astore #19
    //   772: aload #19
    //   774: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   777: invokevirtual m_5776_ : ()Z
    //   780: ifne -> 810
    //   783: aload #19
    //   785: new net/minecraft/world/effect/MobEffectInstance
    //   788: dup
    //   789: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   792: invokevirtual get : ()Ljava/lang/Object;
    //   795: checkcast net/minecraft/world/effect/MobEffect
    //   798: ldc 2147483647
    //   800: iconst_0
    //   801: iconst_0
    //   802: iconst_0
    //   803: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   806: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   809: pop
    //   810: aload #7
    //   812: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade39Entity
    //   815: ifeq -> 899
    //   818: aload #7
    //   820: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   823: ldc 'Shikigami'
    //   825: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   828: ifeq -> 899
    //   831: aload #7
    //   833: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   836: ldc 'cnt_x'
    //   838: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   841: ldc2_w 10.0
    //   844: dcmpl
    //   845: ifle -> 899
    //   848: aload #7
    //   850: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   853: ldc 'skill'
    //   855: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   858: dconst_0
    //   859: dcmpl
    //   860: ifne -> 899
    //   863: aload #7
    //   865: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   868: ldc 'cnt_x'
    //   870: dconst_0
    //   871: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   874: aload #7
    //   876: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   879: aload_0
    //   880: aload #7
    //   882: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   885: goto -> 899
    //   888: aload #7
    //   890: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   893: ldc 'cnt_x'
    //   895: dconst_0
    //   896: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   899: aload #7
    //   901: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   904: ldc 'friend_num_worker'
    //   906: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   909: dconst_0
    //   910: dcmpl
    //   911: ifeq -> 940
    //   914: aload #7
    //   916: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade36Entity
    //   919: ifne -> 930
    //   922: aload #7
    //   924: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade315Entity
    //   927: ifeq -> 940
    //   930: aload_0
    //   931: dload_1
    //   932: dload_3
    //   933: dload #5
    //   935: aload #7
    //   937: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   940: aload #7
    //   942: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   945: ldc 'Shikigami'
    //   947: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   950: ifeq -> 1202
    //   953: aload_0
    //   954: aload #7
    //   956: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   959: ldc 'OWNER_UUID'
    //   961: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   964: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   967: astore #16
    //   969: aload #16
    //   971: instanceof net/minecraft/world/entity/LivingEntity
    //   974: ifeq -> 1095
    //   977: aload #16
    //   979: invokevirtual m_6084_ : ()Z
    //   982: ifne -> 1202
    //   985: aload #7
    //   987: astore #17
    //   989: aload #17
    //   991: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   994: invokevirtual m_5776_ : ()Z
    //   997: ifne -> 1092
    //   1000: aload #17
    //   1002: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1005: ifnull -> 1092
    //   1008: aload #17
    //   1010: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1013: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1016: new net/minecraft/commands/CommandSourceStack
    //   1019: dup
    //   1020: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1023: aload #17
    //   1025: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1028: aload #17
    //   1030: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1033: aload #17
    //   1035: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1038: instanceof net/minecraft/server/level/ServerLevel
    //   1041: ifeq -> 1055
    //   1044: aload #17
    //   1046: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1049: checkcast net/minecraft/server/level/ServerLevel
    //   1052: goto -> 1056
    //   1055: aconst_null
    //   1056: iconst_4
    //   1057: aload #17
    //   1059: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1062: invokeinterface getString : ()Ljava/lang/String;
    //   1067: aload #17
    //   1069: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1072: aload #17
    //   1074: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1077: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1080: aload #17
    //   1082: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1085: ldc_w 'kill @s'
    //   1088: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1091: pop
    //   1092: goto -> 1202
    //   1095: aload #7
    //   1097: astore #17
    //   1099: aload #17
    //   1101: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1104: invokevirtual m_5776_ : ()Z
    //   1107: ifne -> 1202
    //   1110: aload #17
    //   1112: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1115: ifnull -> 1202
    //   1118: aload #17
    //   1120: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1123: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1126: new net/minecraft/commands/CommandSourceStack
    //   1129: dup
    //   1130: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1133: aload #17
    //   1135: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1138: aload #17
    //   1140: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1143: aload #17
    //   1145: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1148: instanceof net/minecraft/server/level/ServerLevel
    //   1151: ifeq -> 1165
    //   1154: aload #17
    //   1156: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1159: checkcast net/minecraft/server/level/ServerLevel
    //   1162: goto -> 1166
    //   1165: aconst_null
    //   1166: iconst_4
    //   1167: aload #17
    //   1169: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1172: invokeinterface getString : ()Ljava/lang/String;
    //   1177: aload #17
    //   1179: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1182: aload #17
    //   1184: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1187: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1190: aload #17
    //   1192: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1195: ldc_w 'kill @s'
    //   1198: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1201: pop
    //   1202: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #35	-> 0
    //   #36	-> 5
    //   #37	-> 6
    //   #38	-> 9
    //   #39	-> 12
    //   #40	-> 15
    //   #41	-> 18
    //   #42	-> 21
    //   #43	-> 29
    //   #44	-> 42
    //   #46	-> 107
    //   #47	-> 115
    //   #48	-> 125
    //   #49	-> 157
    //   #50	-> 183
    //   #52	-> 211
    //   #53	-> 243
    //   #54	-> 258
    //   #56	-> 267
    //   #57	-> 293
    //   #58	-> 301
    //   #59	-> 309
    //   #60	-> 333
    //   #61	-> 341
    //   #63	-> 405
    //   #64	-> 411
    //   #65	-> 435
    //   #67	-> 441
    //   #69	-> 446
    //   #70	-> 472
    //   #72	-> 495
    //   #73	-> 521
    //   #74	-> 547
    //   #76	-> 568
    //   #77	-> 583
    //   #79	-> 596
    //   #80	-> 626
    //   #81	-> 648
    //   #82	-> 656
    //   #83	-> 696
    //   #84	-> 720
    //   #85	-> 741
    //   #86	-> 746
    //   #87	-> 757
    //   #88	-> 783
    //   #91	-> 810
    //   #92	-> 818
    //   #93	-> 831
    //   #94	-> 863
    //   #95	-> 874
    //   #96	-> 879
    //   #101	-> 888
    //   #104	-> 899
    //   #105	-> 914
    //   #106	-> 930
    //   #110	-> 940
    //   #111	-> 953
    //   #112	-> 969
    //   #113	-> 977
    //   #115	-> 985
    //   #116	-> 989
    //   #117	-> 1008
    //   #118	-> 1059
    //   #117	-> 1088
    //   #120	-> 1092
    //   #124	-> 1095
    //   #125	-> 1099
    //   #126	-> 1118
    //   #127	-> 1169
    //   #126	-> 1198
    //   #132	-> 1202
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   42	65	17	_level	Lnet/minecraft/server/level/ServerLevel;
    //   140	17	17	_livEnt7	Lnet/minecraft/world/entity/LivingEntity;
    //   172	39	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   226	17	17	_livEnt9	Lnet/minecraft/world/entity/LivingEntity;
    //   258	9	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   282	11	17	_livEnt11	Lnet/minecraft/world/entity/LivingEntity;
    //   461	34	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   510	11	17	_livEnt28	Lnet/minecraft/world/entity/LivingEntity;
    //   536	32	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   611	8	17	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   703	17	18	_livEnt38	Lnet/minecraft/world/entity/LivingEntity;
    //   772	38	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   989	103	17	_ent	Lnet/minecraft/world/entity/Entity;
    //   1099	103	17	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	1203	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1203	1	x	D
    //   0	1203	3	y	D
    //   0	1203	5	z	D
    //   0	1203	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1194	8	rnd	D
    //   12	1191	10	speed	D
    //   15	1188	12	lv_df	D
    //   18	1185	14	lv_st	D
    //   21	1182	16	owner_uuid	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpirit3Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */