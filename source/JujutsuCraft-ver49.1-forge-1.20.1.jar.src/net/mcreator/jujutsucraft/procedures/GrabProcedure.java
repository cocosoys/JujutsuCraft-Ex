package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class GrabProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_2
    //   7: dconst_0
    //   8: dstore #4
    //   10: dconst_0
    //   11: dstore #6
    //   13: dconst_0
    //   14: dstore #8
    //   16: dconst_0
    //   17: dstore #10
    //   19: dconst_0
    //   20: dstore #12
    //   22: dconst_0
    //   23: dstore #14
    //   25: dconst_0
    //   26: dstore #16
    //   28: aload_1
    //   29: invokevirtual m_146908_ : ()F
    //   32: ldc 90.0
    //   34: fadd
    //   35: f2d
    //   36: invokestatic toRadians : (D)D
    //   39: dstore #14
    //   41: aload_1
    //   42: invokevirtual m_146909_ : ()F
    //   45: f2d
    //   46: invokestatic toRadians : (D)D
    //   49: dstore #6
    //   51: fconst_2
    //   52: aload_1
    //   53: invokevirtual m_20205_ : ()F
    //   56: fadd
    //   57: f2d
    //   58: dstore_2
    //   59: aload_1
    //   60: invokevirtual m_20185_ : ()D
    //   63: dload #14
    //   65: invokestatic cos : (D)D
    //   68: dload #6
    //   70: invokestatic cos : (D)D
    //   73: dmul
    //   74: dload_2
    //   75: dmul
    //   76: dadd
    //   77: dstore #4
    //   79: aload_1
    //   80: invokevirtual m_20186_ : ()D
    //   83: aload_1
    //   84: invokevirtual m_20206_ : ()F
    //   87: f2d
    //   88: ldc2_w 0.9
    //   91: dmul
    //   92: dadd
    //   93: dload #6
    //   95: invokestatic sin : (D)D
    //   98: ldc2_w -1.0
    //   101: dmul
    //   102: dload_2
    //   103: dmul
    //   104: dadd
    //   105: dstore #8
    //   107: aload_1
    //   108: invokevirtual m_20189_ : ()D
    //   111: dload #14
    //   113: invokestatic sin : (D)D
    //   116: dload #6
    //   118: invokestatic cos : (D)D
    //   121: dmul
    //   122: dload_2
    //   123: dmul
    //   124: dadd
    //   125: dstore #10
    //   127: dconst_1
    //   128: dload_2
    //   129: ldc2_w 2.0
    //   132: dmul
    //   133: dadd
    //   134: dstore #16
    //   136: new net/minecraft/world/phys/Vec3
    //   139: dup
    //   140: dload #4
    //   142: dload #8
    //   144: dload #10
    //   146: invokespecial <init> : (DDD)V
    //   149: astore #18
    //   151: aload_0
    //   152: ldc net/minecraft/world/entity/Entity
    //   154: new net/minecraft/world/phys/AABB
    //   157: dup
    //   158: aload #18
    //   160: aload #18
    //   162: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   165: dload #16
    //   167: ldc2_w 2.0
    //   170: ddiv
    //   171: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   174: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   179: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   184: astore #19
    //   186: aload #19
    //   188: invokeinterface iterator : ()Ljava/util/Iterator;
    //   193: astore #20
    //   195: aload #20
    //   197: invokeinterface hasNext : ()Z
    //   202: ifeq -> 1184
    //   205: aload #20
    //   207: invokeinterface next : ()Ljava/lang/Object;
    //   212: checkcast net/minecraft/world/entity/Entity
    //   215: astore #21
    //   217: aload_1
    //   218: aload #21
    //   220: if_acmpeq -> 1181
    //   223: aload #21
    //   225: invokevirtual m_6084_ : ()Z
    //   228: ifeq -> 1181
    //   231: aload #21
    //   233: instanceof net/minecraft/world/entity/LivingEntity
    //   236: ifeq -> 1181
    //   239: aload #21
    //   241: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   244: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   247: new net/minecraft/resources/ResourceLocation
    //   250: dup
    //   251: ldc 'forge:ranged_ammo'
    //   253: invokespecial <init> : (Ljava/lang/String;)V
    //   256: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   259: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   262: ifne -> 1181
    //   265: aload_0
    //   266: aload_1
    //   267: aload #21
    //   269: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   272: ifeq -> 1181
    //   275: aload_1
    //   276: instanceof net/minecraft/world/entity/LivingEntity
    //   279: ifeq -> 320
    //   282: aload_1
    //   283: checkcast net/minecraft/world/entity/LivingEntity
    //   286: astore #22
    //   288: aload #22
    //   290: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   293: invokevirtual m_5776_ : ()Z
    //   296: ifne -> 320
    //   299: aload #22
    //   301: new net/minecraft/world/effect/MobEffectInstance
    //   304: dup
    //   305: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   308: bipush #10
    //   310: iconst_4
    //   311: iconst_0
    //   312: iconst_0
    //   313: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   316: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   319: pop
    //   320: aload #21
    //   322: instanceof net/minecraft/world/entity/LivingEntity
    //   325: ifeq -> 368
    //   328: aload #21
    //   330: checkcast net/minecraft/world/entity/LivingEntity
    //   333: astore #22
    //   335: aload #22
    //   337: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   340: invokevirtual m_5776_ : ()Z
    //   343: ifne -> 368
    //   346: aload #22
    //   348: new net/minecraft/world/effect/MobEffectInstance
    //   351: dup
    //   352: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   355: bipush #10
    //   357: bipush #9
    //   359: iconst_0
    //   360: iconst_0
    //   361: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   364: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   367: pop
    //   368: aload #21
    //   370: instanceof net/minecraft/world/entity/LivingEntity
    //   373: ifeq -> 420
    //   376: aload #21
    //   378: checkcast net/minecraft/world/entity/LivingEntity
    //   381: astore #22
    //   383: aload #22
    //   385: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   388: invokevirtual m_5776_ : ()Z
    //   391: ifne -> 420
    //   394: aload #22
    //   396: new net/minecraft/world/effect/MobEffectInstance
    //   399: dup
    //   400: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   403: invokevirtual get : ()Ljava/lang/Object;
    //   406: checkcast net/minecraft/world/effect/MobEffect
    //   409: iconst_5
    //   410: iconst_1
    //   411: iconst_0
    //   412: iconst_0
    //   413: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   416: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   419: pop
    //   420: aload #21
    //   422: instanceof net/minecraft/world/entity/LivingEntity
    //   425: ifeq -> 474
    //   428: aload #21
    //   430: checkcast net/minecraft/world/entity/LivingEntity
    //   433: astore #22
    //   435: aload #22
    //   437: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   440: invokevirtual m_5776_ : ()Z
    //   443: ifne -> 474
    //   446: aload #22
    //   448: new net/minecraft/world/effect/MobEffectInstance
    //   451: dup
    //   452: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   455: invokevirtual get : ()Ljava/lang/Object;
    //   458: checkcast net/minecraft/world/effect/MobEffect
    //   461: bipush #10
    //   463: bipush #9
    //   465: iconst_0
    //   466: iconst_0
    //   467: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   470: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   473: pop
    //   474: aload #21
    //   476: instanceof net/minecraft/world/entity/LivingEntity
    //   479: ifeq -> 527
    //   482: aload #21
    //   484: checkcast net/minecraft/world/entity/LivingEntity
    //   487: astore #22
    //   489: aload #22
    //   491: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   494: invokevirtual m_5776_ : ()Z
    //   497: ifne -> 527
    //   500: aload #22
    //   502: new net/minecraft/world/effect/MobEffectInstance
    //   505: dup
    //   506: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   509: invokevirtual get : ()Ljava/lang/Object;
    //   512: checkcast net/minecraft/world/effect/MobEffect
    //   515: bipush #10
    //   517: iconst_0
    //   518: iconst_0
    //   519: iconst_0
    //   520: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   523: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   526: pop
    //   527: aload #21
    //   529: instanceof net/minecraft/world/entity/LivingEntity
    //   532: ifeq -> 579
    //   535: aload #21
    //   537: checkcast net/minecraft/world/entity/LivingEntity
    //   540: astore #22
    //   542: aload #22
    //   544: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   547: invokevirtual get : ()Ljava/lang/Object;
    //   550: checkcast net/minecraft/world/effect/MobEffect
    //   553: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   556: ifeq -> 579
    //   559: aload #22
    //   561: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   564: invokevirtual get : ()Ljava/lang/Object;
    //   567: checkcast net/minecraft/world/effect/MobEffect
    //   570: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   573: invokevirtual m_19564_ : ()I
    //   576: goto -> 580
    //   579: iconst_0
    //   580: ifle -> 723
    //   583: aload #21
    //   585: instanceof net/minecraft/world/entity/LivingEntity
    //   588: ifeq -> 636
    //   591: aload #21
    //   593: checkcast net/minecraft/world/entity/LivingEntity
    //   596: astore #23
    //   598: aload #23
    //   600: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   603: invokevirtual get : ()Ljava/lang/Object;
    //   606: checkcast net/minecraft/world/effect/MobEffect
    //   609: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   612: ifeq -> 636
    //   615: aload #23
    //   617: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   620: invokevirtual get : ()Ljava/lang/Object;
    //   623: checkcast net/minecraft/world/effect/MobEffect
    //   626: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   629: invokevirtual m_19557_ : ()I
    //   632: i2d
    //   633: goto -> 637
    //   636: dconst_0
    //   637: dstore #12
    //   639: aload #21
    //   641: instanceof net/minecraft/world/entity/LivingEntity
    //   644: ifeq -> 669
    //   647: aload #21
    //   649: checkcast net/minecraft/world/entity/LivingEntity
    //   652: astore #23
    //   654: aload #23
    //   656: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   659: invokevirtual get : ()Ljava/lang/Object;
    //   662: checkcast net/minecraft/world/effect/MobEffect
    //   665: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   668: pop
    //   669: aload #21
    //   671: instanceof net/minecraft/world/entity/LivingEntity
    //   674: ifeq -> 723
    //   677: aload #21
    //   679: checkcast net/minecraft/world/entity/LivingEntity
    //   682: astore #23
    //   684: aload #23
    //   686: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   689: invokevirtual m_5776_ : ()Z
    //   692: ifne -> 723
    //   695: aload #23
    //   697: new net/minecraft/world/effect/MobEffectInstance
    //   700: dup
    //   701: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   704: invokevirtual get : ()Ljava/lang/Object;
    //   707: checkcast net/minecraft/world/effect/MobEffect
    //   710: dload #12
    //   712: d2i
    //   713: iconst_0
    //   714: iconst_0
    //   715: iconst_0
    //   716: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   719: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   722: pop
    //   723: aload #21
    //   725: instanceof net/minecraft/world/entity/LivingEntity
    //   728: ifeq -> 753
    //   731: aload #21
    //   733: checkcast net/minecraft/world/entity/LivingEntity
    //   736: astore #22
    //   738: aload #22
    //   740: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FLY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   743: invokevirtual get : ()Ljava/lang/Object;
    //   746: checkcast net/minecraft/world/effect/MobEffect
    //   749: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   752: pop
    //   753: aload #21
    //   755: instanceof net/minecraft/world/entity/LivingEntity
    //   758: ifeq -> 783
    //   761: aload #21
    //   763: checkcast net/minecraft/world/entity/LivingEntity
    //   766: astore #22
    //   768: aload #22
    //   770: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOUBLE_JUMP_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   773: invokevirtual get : ()Ljava/lang/Object;
    //   776: checkcast net/minecraft/world/effect/MobEffect
    //   779: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   782: pop
    //   783: ldc2_w 2.0
    //   786: ldc2_w 0.5
    //   789: aload_1
    //   790: invokevirtual m_20205_ : ()F
    //   793: aload #21
    //   795: invokevirtual m_20205_ : ()F
    //   798: fadd
    //   799: f2d
    //   800: dmul
    //   801: dadd
    //   802: dstore_2
    //   803: aload #21
    //   805: astore #22
    //   807: aload #22
    //   809: aload_1
    //   810: invokevirtual m_20185_ : ()D
    //   813: dload #14
    //   815: invokestatic cos : (D)D
    //   818: dload #6
    //   820: ldc2_w 45.0
    //   823: invokestatic toRadians : (D)D
    //   826: invokestatic min : (DD)D
    //   829: invokestatic cos : (D)D
    //   832: dmul
    //   833: dload_2
    //   834: dmul
    //   835: dadd
    //   836: aload_1
    //   837: invokevirtual m_20186_ : ()D
    //   840: aload_1
    //   841: invokevirtual m_20206_ : ()F
    //   844: f2d
    //   845: ldc2_w 0.9
    //   848: dmul
    //   849: dadd
    //   850: dload #6
    //   852: invokestatic sin : (D)D
    //   855: ldc2_w -1.0
    //   858: dmul
    //   859: dload_2
    //   860: dmul
    //   861: dadd
    //   862: aload #21
    //   864: invokevirtual m_20206_ : ()F
    //   867: f2d
    //   868: ldc2_w 0.9
    //   871: dmul
    //   872: dsub
    //   873: aload_1
    //   874: invokevirtual m_20186_ : ()D
    //   877: invokestatic max : (DD)D
    //   880: aload_1
    //   881: invokevirtual m_20189_ : ()D
    //   884: dload #14
    //   886: invokestatic sin : (D)D
    //   889: dload #6
    //   891: ldc2_w 45.0
    //   894: invokestatic toRadians : (D)D
    //   897: invokestatic min : (DD)D
    //   900: invokestatic cos : (D)D
    //   903: dmul
    //   904: dload_2
    //   905: dmul
    //   906: dadd
    //   907: invokevirtual m_6021_ : (DDD)V
    //   910: aload #22
    //   912: instanceof net/minecraft/server/level/ServerPlayer
    //   915: ifeq -> 1041
    //   918: aload #22
    //   920: checkcast net/minecraft/server/level/ServerPlayer
    //   923: astore #23
    //   925: aload #23
    //   927: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   930: aload_1
    //   931: invokevirtual m_20185_ : ()D
    //   934: dload #14
    //   936: invokestatic cos : (D)D
    //   939: dload #6
    //   941: ldc2_w 45.0
    //   944: invokestatic toRadians : (D)D
    //   947: invokestatic min : (DD)D
    //   950: invokestatic cos : (D)D
    //   953: dmul
    //   954: dload_2
    //   955: dmul
    //   956: dadd
    //   957: aload_1
    //   958: invokevirtual m_20186_ : ()D
    //   961: aload_1
    //   962: invokevirtual m_20206_ : ()F
    //   965: f2d
    //   966: ldc2_w 0.9
    //   969: dmul
    //   970: dadd
    //   971: dload #6
    //   973: invokestatic sin : (D)D
    //   976: ldc2_w -1.0
    //   979: dmul
    //   980: dload_2
    //   981: dmul
    //   982: dadd
    //   983: aload #21
    //   985: invokevirtual m_20206_ : ()F
    //   988: f2d
    //   989: ldc2_w 0.9
    //   992: dmul
    //   993: dsub
    //   994: aload_1
    //   995: invokevirtual m_20186_ : ()D
    //   998: invokestatic max : (DD)D
    //   1001: aload_1
    //   1002: invokevirtual m_20189_ : ()D
    //   1005: dload #14
    //   1007: invokestatic sin : (D)D
    //   1010: dload #6
    //   1012: ldc2_w 45.0
    //   1015: invokestatic toRadians : (D)D
    //   1018: invokestatic min : (DD)D
    //   1021: invokestatic cos : (D)D
    //   1024: dmul
    //   1025: dload_2
    //   1026: dmul
    //   1027: dadd
    //   1028: aload #22
    //   1030: invokevirtual m_146908_ : ()F
    //   1033: aload #22
    //   1035: invokevirtual m_146909_ : ()F
    //   1038: invokevirtual m_9774_ : (DDDFF)V
    //   1041: aload #21
    //   1043: astore #22
    //   1045: aload #22
    //   1047: aload_1
    //   1048: invokevirtual m_146908_ : ()F
    //   1051: ldc 180.0
    //   1053: fadd
    //   1054: invokevirtual m_146922_ : (F)V
    //   1057: aload #22
    //   1059: aload_1
    //   1060: invokevirtual m_146909_ : ()F
    //   1063: ldc_w -1.0
    //   1066: fmul
    //   1067: invokevirtual m_146926_ : (F)V
    //   1070: aload #22
    //   1072: aload #22
    //   1074: invokevirtual m_146908_ : ()F
    //   1077: invokevirtual m_5618_ : (F)V
    //   1080: aload #22
    //   1082: aload #22
    //   1084: invokevirtual m_146908_ : ()F
    //   1087: invokevirtual m_5616_ : (F)V
    //   1090: aload #22
    //   1092: aload #22
    //   1094: invokevirtual m_146908_ : ()F
    //   1097: putfield f_19859_ : F
    //   1100: aload #22
    //   1102: aload #22
    //   1104: invokevirtual m_146909_ : ()F
    //   1107: putfield f_19860_ : F
    //   1110: aload #22
    //   1112: instanceof net/minecraft/world/entity/LivingEntity
    //   1115: ifeq -> 1145
    //   1118: aload #22
    //   1120: checkcast net/minecraft/world/entity/LivingEntity
    //   1123: astore #23
    //   1125: aload #23
    //   1127: aload #23
    //   1129: invokevirtual m_146908_ : ()F
    //   1132: putfield f_20884_ : F
    //   1135: aload #23
    //   1137: aload #23
    //   1139: invokevirtual m_146908_ : ()F
    //   1142: putfield f_20886_ : F
    //   1145: aload #21
    //   1147: new net/minecraft/world/phys/Vec3
    //   1150: dup
    //   1151: aload_1
    //   1152: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1155: invokevirtual m_7096_ : ()D
    //   1158: aload_1
    //   1159: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1162: invokevirtual m_7098_ : ()D
    //   1165: aload_1
    //   1166: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1169: invokevirtual m_7094_ : ()D
    //   1172: invokespecial <init> : (DDD)V
    //   1175: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1178: goto -> 1184
    //   1181: goto -> 195
    //   1184: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #21	-> 0
    //   #22	-> 4
    //   #23	-> 5
    //   #24	-> 7
    //   #25	-> 10
    //   #26	-> 13
    //   #27	-> 16
    //   #28	-> 19
    //   #29	-> 22
    //   #30	-> 25
    //   #31	-> 28
    //   #32	-> 41
    //   #33	-> 51
    //   #34	-> 59
    //   #35	-> 79
    //   #36	-> 107
    //   #37	-> 127
    //   #39	-> 136
    //   #40	-> 151
    //   #41	-> 186
    //   #42	-> 217
    //   #43	-> 223
    //   #44	-> 239
    //   #45	-> 265
    //   #46	-> 275
    //   #47	-> 299
    //   #48	-> 320
    //   #49	-> 346
    //   #50	-> 368
    //   #51	-> 394
    //   #52	-> 420
    //   #53	-> 446
    //   #54	-> 474
    //   #55	-> 500
    //   #56	-> 527
    //   #57	-> 583
    //   #58	-> 639
    //   #59	-> 654
    //   #60	-> 669
    //   #61	-> 695
    //   #63	-> 723
    //   #64	-> 738
    //   #65	-> 753
    //   #66	-> 768
    //   #67	-> 783
    //   #69	-> 803
    //   #70	-> 807
    //   #71	-> 837
    //   #72	-> 881
    //   #70	-> 907
    //   #73	-> 910
    //   #74	-> 925
    //   #75	-> 958
    //   #76	-> 1002
    //   #74	-> 1038
    //   #79	-> 1041
    //   #80	-> 1045
    //   #81	-> 1057
    //   #82	-> 1070
    //   #83	-> 1080
    //   #84	-> 1090
    //   #85	-> 1100
    //   #86	-> 1110
    //   #87	-> 1125
    //   #88	-> 1135
    //   #91	-> 1145
    //   #92	-> 1178
    //   #97	-> 1181
    //   #99	-> 1184
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   288	32	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   335	33	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   383	37	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   435	39	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   489	38	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   542	37	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   598	38	23	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   654	15	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   684	39	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   738	15	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   768	15	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   925	116	23	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   807	234	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   1125	20	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1045	100	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   217	964	21	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   151	1033	18	_center	Lnet/minecraft/world/phys/Vec3;
    //   186	998	19	_entfound	Ljava/util/List;
    //   0	1185	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1185	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1178	2	distance	D
    //   10	1175	4	x_pos	D
    //   13	1172	6	pitch	D
    //   16	1169	8	y_pos	D
    //   19	1166	10	z_pos	D
    //   22	1163	12	old_tick	D
    //   25	1160	14	yaw	D
    //   28	1157	16	range	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   186	998	19	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GrabProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */