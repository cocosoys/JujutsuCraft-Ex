package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIOkkotsuProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   9: astore #8
    //   11: iconst_0
    //   12: istore #9
    //   14: iconst_0
    //   15: istore #10
    //   17: iconst_0
    //   18: istore #11
    //   20: iconst_0
    //   21: istore #12
    //   23: iconst_0
    //   24: istore #13
    //   26: iconst_0
    //   27: istore #14
    //   29: aconst_null
    //   30: astore #15
    //   32: aconst_null
    //   33: astore #16
    //   35: dconst_0
    //   36: dstore #17
    //   38: dconst_0
    //   39: dstore #19
    //   41: dconst_0
    //   42: dstore #21
    //   44: dconst_0
    //   45: dstore #23
    //   47: dconst_0
    //   48: dstore #25
    //   50: aload #7
    //   52: invokevirtual m_6084_ : ()Z
    //   55: ifeq -> 4056
    //   58: aload_0
    //   59: dload_1
    //   60: dload_3
    //   61: dload #5
    //   63: aload #7
    //   65: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   68: aload #7
    //   70: instanceof net/minecraft/world/entity/LivingEntity
    //   73: ifeq -> 94
    //   76: aload #7
    //   78: checkcast net/minecraft/world/entity/LivingEntity
    //   81: astore #27
    //   83: aload #27
    //   85: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   88: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   91: ifne -> 155
    //   94: aload #7
    //   96: instanceof net/minecraft/world/entity/LivingEntity
    //   99: ifeq -> 155
    //   102: aload #7
    //   104: checkcast net/minecraft/world/entity/LivingEntity
    //   107: astore #28
    //   109: aload #28
    //   111: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   114: invokevirtual m_5776_ : ()Z
    //   117: ifne -> 155
    //   120: aload #28
    //   122: new net/minecraft/world/effect/MobEffectInstance
    //   125: dup
    //   126: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   129: ldc 2147483647
    //   131: aload #7
    //   133: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaCullingGameEntity
    //   136: ifeq -> 144
    //   139: bipush #20
    //   141: goto -> 146
    //   144: bipush #18
    //   146: iconst_0
    //   147: iconst_0
    //   148: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   151: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   154: pop
    //   155: aload #7
    //   157: instanceof net/minecraft/world/entity/LivingEntity
    //   160: ifeq -> 181
    //   163: aload #7
    //   165: checkcast net/minecraft/world/entity/LivingEntity
    //   168: astore #27
    //   170: aload #27
    //   172: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   175: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   178: ifne -> 228
    //   181: aload #7
    //   183: instanceof net/minecraft/world/entity/LivingEntity
    //   186: ifeq -> 228
    //   189: aload #7
    //   191: checkcast net/minecraft/world/entity/LivingEntity
    //   194: astore #28
    //   196: aload #28
    //   198: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   201: invokevirtual m_5776_ : ()Z
    //   204: ifne -> 228
    //   207: aload #28
    //   209: new net/minecraft/world/effect/MobEffectInstance
    //   212: dup
    //   213: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   216: ldc 2147483647
    //   218: iconst_3
    //   219: iconst_0
    //   220: iconst_0
    //   221: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   224: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   227: pop
    //   228: aload #7
    //   230: instanceof net/minecraft/world/entity/Mob
    //   233: ifeq -> 251
    //   236: aload #7
    //   238: checkcast net/minecraft/world/entity/Mob
    //   241: astore #27
    //   243: aload #27
    //   245: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   248: goto -> 252
    //   251: aconst_null
    //   252: astore #15
    //   254: aload #15
    //   256: instanceof net/minecraft/world/entity/LivingEntity
    //   259: ifeq -> 3243
    //   262: aload #7
    //   264: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   267: ldc 'cnt_target'
    //   269: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   272: ldc2_w 6.0
    //   275: dcmpl
    //   276: ifle -> 3243
    //   279: aload #7
    //   281: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   284: ldc 'cnt_rika'
    //   286: dconst_0
    //   287: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   290: aload #7
    //   292: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   295: ldc 'cnt_x'
    //   297: aload #7
    //   299: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   302: ldc 'cnt_x'
    //   304: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   307: dconst_1
    //   308: dadd
    //   309: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   312: aload #7
    //   314: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   317: ldc 'cnt_x'
    //   319: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   322: ldc2_w 10.0
    //   325: dcmpl
    //   326: ifle -> 3696
    //   329: aload #7
    //   331: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   334: ldc 'skill'
    //   336: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   339: dconst_0
    //   340: dcmpl
    //   341: ifne -> 3696
    //   344: aload #7
    //   346: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   349: ldc 'cnt_x'
    //   351: dconst_0
    //   352: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   355: aload_0
    //   356: aload #7
    //   358: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   361: istore #14
    //   363: iload #14
    //   365: ifne -> 413
    //   368: aload #7
    //   370: instanceof net/minecraft/world/entity/LivingEntity
    //   373: ifeq -> 417
    //   376: aload #7
    //   378: checkcast net/minecraft/world/entity/LivingEntity
    //   381: astore #27
    //   383: aload #27
    //   385: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   388: invokevirtual get : ()Ljava/lang/Object;
    //   391: checkcast net/minecraft/world/effect/MobEffect
    //   394: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   397: ifeq -> 417
    //   400: aload #7
    //   402: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   405: ldc 'Failed'
    //   407: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   410: ifne -> 417
    //   413: iconst_1
    //   414: goto -> 418
    //   417: iconst_0
    //   418: istore #12
    //   420: aload #7
    //   422: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaCullingGameEntity
    //   425: ifeq -> 668
    //   428: aload #7
    //   430: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   433: ldc 'flag_domain'
    //   435: aload #7
    //   437: instanceof net/minecraft/world/entity/LivingEntity
    //   440: ifeq -> 458
    //   443: aload #7
    //   445: checkcast net/minecraft/world/entity/LivingEntity
    //   448: astore #31
    //   450: aload #31
    //   452: invokevirtual m_21223_ : ()F
    //   455: goto -> 460
    //   458: ldc -1.0
    //   460: f2d
    //   461: aload #7
    //   463: instanceof net/minecraft/world/entity/LivingEntity
    //   466: ifeq -> 484
    //   469: aload #7
    //   471: checkcast net/minecraft/world/entity/LivingEntity
    //   474: astore #30
    //   476: aload #30
    //   478: invokevirtual m_21233_ : ()F
    //   481: goto -> 486
    //   484: ldc -1.0
    //   486: f2d
    //   487: ldc2_w 0.5
    //   490: dmul
    //   491: dcmpg
    //   492: iflt -> 560
    //   495: aload #15
    //   497: instanceof net/mcreator/jujutsucraft/entity/SukunaPerfectEntity
    //   500: ifne -> 511
    //   503: aload #15
    //   505: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   508: ifeq -> 652
    //   511: aload #15
    //   513: instanceof net/minecraft/world/entity/LivingEntity
    //   516: ifeq -> 652
    //   519: aload #15
    //   521: checkcast net/minecraft/world/entity/LivingEntity
    //   524: astore #29
    //   526: aload #29
    //   528: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.BRAIN_DAMAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   531: invokevirtual get : ()Ljava/lang/Object;
    //   534: checkcast net/minecraft/world/effect/MobEffect
    //   537: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   540: ifeq -> 652
    //   543: aload #7
    //   545: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   548: ldc 'cnt_target'
    //   550: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   553: ldc2_w 100.0
    //   556: dcmpl
    //   557: iflt -> 652
    //   560: aload #7
    //   562: instanceof net/minecraft/world/entity/LivingEntity
    //   565: ifeq -> 600
    //   568: aload #7
    //   570: checkcast net/minecraft/world/entity/LivingEntity
    //   573: astore #28
    //   575: aload #28
    //   577: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   580: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   583: ifeq -> 600
    //   586: aload #28
    //   588: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   591: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   594: invokevirtual m_19564_ : ()I
    //   597: goto -> 601
    //   600: iconst_0
    //   601: bipush #10
    //   603: isub
    //   604: aload #15
    //   606: instanceof net/minecraft/world/entity/LivingEntity
    //   609: ifeq -> 644
    //   612: aload #15
    //   614: checkcast net/minecraft/world/entity/LivingEntity
    //   617: astore #27
    //   619: aload #27
    //   621: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   624: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   627: ifeq -> 644
    //   630: aload #27
    //   632: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   635: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   638: invokevirtual m_19564_ : ()I
    //   641: goto -> 645
    //   644: iconst_0
    //   645: if_icmpgt -> 652
    //   648: iconst_1
    //   649: goto -> 653
    //   652: iconst_0
    //   653: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   656: aload_0
    //   657: dload_1
    //   658: dload_3
    //   659: dload #5
    //   661: aload #7
    //   663: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   666: istore #10
    //   668: aload #7
    //   670: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaEntity
    //   673: ifeq -> 824
    //   676: aload_0
    //   677: aload #7
    //   679: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   682: ifeq -> 824
    //   685: aload #7
    //   687: instanceof net/minecraft/world/entity/LivingEntity
    //   690: ifeq -> 708
    //   693: aload #7
    //   695: checkcast net/minecraft/world/entity/LivingEntity
    //   698: astore #28
    //   700: aload #28
    //   702: invokevirtual m_21223_ : ()F
    //   705: goto -> 710
    //   708: ldc -1.0
    //   710: f2d
    //   711: aload #7
    //   713: instanceof net/minecraft/world/entity/LivingEntity
    //   716: ifeq -> 734
    //   719: aload #7
    //   721: checkcast net/minecraft/world/entity/LivingEntity
    //   724: astore #27
    //   726: aload #27
    //   728: invokevirtual m_21233_ : ()F
    //   731: goto -> 736
    //   734: ldc -1.0
    //   736: f2d
    //   737: ldc2_w 0.2
    //   740: dmul
    //   741: dcmpg
    //   742: ifle -> 817
    //   745: aload #15
    //   747: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   750: ldc 'skill'
    //   752: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   755: ldc2_w 100.0
    //   758: drem
    //   759: ldc2_w 15.0
    //   762: dcmpl
    //   763: ifne -> 821
    //   766: aload #15
    //   768: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   771: ldc 'skill'
    //   773: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   776: ldc2_w 1815.0
    //   779: dcmpl
    //   780: ifne -> 817
    //   783: aload #15
    //   785: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   788: ldc 'cnt9'
    //   790: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   793: ldc2_w 20.0
    //   796: dcmpl
    //   797: iflt -> 821
    //   800: aload #15
    //   802: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   805: ldc 'cnt9'
    //   807: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   810: ldc2_w 25.0
    //   813: dcmpg
    //   814: ifgt -> 821
    //   817: iconst_1
    //   818: goto -> 822
    //   821: iconst_0
    //   822: istore #11
    //   824: aload #15
    //   826: instanceof net/minecraft/world/entity/LivingEntity
    //   829: ifeq -> 864
    //   832: aload #15
    //   834: checkcast net/minecraft/world/entity/LivingEntity
    //   837: astore #28
    //   839: aload #28
    //   841: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   844: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   847: ifeq -> 864
    //   850: aload #28
    //   852: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   855: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   858: invokevirtual m_19564_ : ()I
    //   861: goto -> 865
    //   864: iconst_0
    //   865: i2d
    //   866: aload #7
    //   868: instanceof net/minecraft/world/entity/LivingEntity
    //   871: ifeq -> 906
    //   874: aload #7
    //   876: checkcast net/minecraft/world/entity/LivingEntity
    //   879: astore #27
    //   881: aload #27
    //   883: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   886: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   889: ifeq -> 906
    //   892: aload #27
    //   894: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   897: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   900: invokevirtual m_19564_ : ()I
    //   903: goto -> 907
    //   906: iconst_0
    //   907: i2d
    //   908: ldc2_w 0.5
    //   911: dmul
    //   912: dcmpl
    //   913: ifge -> 933
    //   916: aload #7
    //   918: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   921: ldc 'cnt_target'
    //   923: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   926: ldc2_w 600.0
    //   929: dcmpl
    //   930: ifle -> 937
    //   933: iconst_1
    //   934: goto -> 938
    //   937: iconst_0
    //   938: istore #13
    //   940: aload #7
    //   942: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   945: dconst_0
    //   946: dstore #21
    //   948: aload #7
    //   950: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   953: ifne -> 961
    //   956: iload #10
    //   958: ifeq -> 1684
    //   961: iload #10
    //   963: ifeq -> 990
    //   966: aload #7
    //   968: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   971: ldc 'flag_domain'
    //   973: iconst_0
    //   974: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   977: ldc2_w 20.0
    //   980: dstore #21
    //   982: ldc2_w 20.0
    //   985: dstore #23
    //   987: goto -> 1684
    //   990: iload #14
    //   992: ifne -> 1000
    //   995: iload #13
    //   997: ifne -> 1005
    //   1000: iload #11
    //   1002: ifeq -> 1184
    //   1005: aload #7
    //   1007: instanceof net/minecraft/world/entity/LivingEntity
    //   1010: ifeq -> 1053
    //   1013: aload #7
    //   1015: checkcast net/minecraft/world/entity/LivingEntity
    //   1018: astore #27
    //   1020: aload #27
    //   1022: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1025: invokevirtual m_5776_ : ()Z
    //   1028: ifne -> 1053
    //   1031: aload #27
    //   1033: new net/minecraft/world/effect/MobEffectInstance
    //   1036: dup
    //   1037: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1040: bipush #30
    //   1042: bipush #19
    //   1044: iconst_0
    //   1045: iconst_0
    //   1046: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1049: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1052: pop
    //   1053: aload #7
    //   1055: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1058: ldc 'friend_num'
    //   1060: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1063: dconst_0
    //   1064: dcmpl
    //   1065: ifeq -> 1153
    //   1068: aload_0
    //   1069: aload #7
    //   1071: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1074: ldc 'RIKA_UUID'
    //   1076: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1079: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   1082: astore #16
    //   1084: aload #16
    //   1086: instanceof net/mcreator/jujutsucraft/entity/RikaEntity
    //   1089: ifne -> 1100
    //   1092: aload #16
    //   1094: instanceof net/mcreator/jujutsucraft/entity/Rika2Entity
    //   1097: ifeq -> 1153
    //   1100: aload #16
    //   1102: instanceof net/minecraft/world/entity/LivingEntity
    //   1105: ifeq -> 1153
    //   1108: aload #16
    //   1110: checkcast net/minecraft/world/entity/LivingEntity
    //   1113: astore #27
    //   1115: aload #27
    //   1117: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1120: invokevirtual m_5776_ : ()Z
    //   1123: ifne -> 1153
    //   1126: aload #27
    //   1128: new net/minecraft/world/effect/MobEffectInstance
    //   1131: dup
    //   1132: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1135: invokevirtual get : ()Ljava/lang/Object;
    //   1138: checkcast net/minecraft/world/effect/MobEffect
    //   1141: bipush #30
    //   1143: iconst_1
    //   1144: iconst_0
    //   1145: iconst_0
    //   1146: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1149: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1152: pop
    //   1153: iload #11
    //   1155: ifeq -> 1171
    //   1158: ldc2_w 15.0
    //   1161: dstore #21
    //   1163: ldc2_w 500.0
    //   1166: dstore #23
    //   1168: goto -> 1684
    //   1171: ldc2_w 10.0
    //   1174: dstore #21
    //   1176: ldc2_w 75.0
    //   1179: dstore #23
    //   1181: goto -> 1684
    //   1184: invokestatic random : ()D
    //   1187: ldc2_w 0.75
    //   1190: dcmpl
    //   1191: ifle -> 1207
    //   1194: ldc2_w 10.0
    //   1197: dstore #21
    //   1199: ldc2_w 75.0
    //   1202: dstore #23
    //   1204: goto -> 1684
    //   1207: aload_0
    //   1208: dload_1
    //   1209: dload_3
    //   1210: dload #5
    //   1212: aload #7
    //   1214: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   1217: ifne -> 1256
    //   1220: invokestatic random : ()D
    //   1223: ldc2_w 0.95
    //   1226: dcmpl
    //   1227: ifle -> 1256
    //   1230: aload #7
    //   1232: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaCullingGameEntity
    //   1235: ifeq -> 1256
    //   1238: iload #13
    //   1240: ifeq -> 1256
    //   1243: ldc2_w 20.0
    //   1246: dstore #21
    //   1248: ldc2_w 20.0
    //   1251: dstore #23
    //   1253: goto -> 1684
    //   1256: aload #7
    //   1258: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1261: dstore #19
    //   1263: invokestatic random : ()D
    //   1266: ldc2_w 0.8
    //   1269: dcmpl
    //   1270: ifle -> 1481
    //   1273: iconst_0
    //   1274: istore #27
    //   1276: iload #27
    //   1278: sipush #256
    //   1281: if_icmpge -> 1478
    //   1284: invokestatic random : ()D
    //   1287: ldc2_w 10.0
    //   1290: dmul
    //   1291: invokestatic round : (D)J
    //   1294: l2d
    //   1295: dstore #21
    //   1297: dload #21
    //   1299: ldc2_w 3.0
    //   1302: dcmpl
    //   1303: ifne -> 1323
    //   1306: ldc2_w 20.0
    //   1309: dstore #23
    //   1311: dload #19
    //   1313: ldc2_w 6.0
    //   1316: dcmpg
    //   1317: ifge -> 1478
    //   1320: goto -> 1472
    //   1323: dload #21
    //   1325: ldc2_w 5.0
    //   1328: dcmpl
    //   1329: ifne -> 1358
    //   1332: ldc2_w 250.0
    //   1335: dstore #23
    //   1337: iload #12
    //   1339: ifne -> 1345
    //   1342: goto -> 1472
    //   1345: invokestatic random : ()D
    //   1348: ldc2_w 0.5
    //   1351: dcmpg
    //   1352: ifge -> 1478
    //   1355: goto -> 1472
    //   1358: dload #21
    //   1360: ldc2_w 6.0
    //   1363: dcmpl
    //   1364: ifne -> 1403
    //   1367: ldc2_w 150.0
    //   1370: dstore #23
    //   1372: aload #7
    //   1374: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaCullingGameEntity
    //   1377: ifne -> 1383
    //   1380: goto -> 1472
    //   1383: iload #12
    //   1385: ifne -> 1391
    //   1388: goto -> 1472
    //   1391: dload #19
    //   1393: ldc2_w 6.0
    //   1396: dcmpg
    //   1397: ifge -> 1478
    //   1400: goto -> 1472
    //   1403: dload #21
    //   1405: ldc2_w 7.0
    //   1408: dcmpl
    //   1409: ifne -> 1448
    //   1412: ldc2_w 100.0
    //   1415: dstore #23
    //   1417: aload #7
    //   1419: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaCullingGameEntity
    //   1422: ifne -> 1428
    //   1425: goto -> 1472
    //   1428: iload #12
    //   1430: ifne -> 1436
    //   1433: goto -> 1472
    //   1436: dload #19
    //   1438: ldc2_w 6.0
    //   1441: dcmpl
    //   1442: ifle -> 1478
    //   1445: goto -> 1472
    //   1448: dload #21
    //   1450: ldc2_w 10.0
    //   1453: dcmpl
    //   1454: ifne -> 1472
    //   1457: ldc2_w 10.0
    //   1460: dstore #23
    //   1462: invokestatic random : ()D
    //   1465: ldc2_w 0.5
    //   1468: dcmpg
    //   1469: ifge -> 1478
    //   1472: iinc #27, 1
    //   1475: goto -> 1276
    //   1478: goto -> 1684
    //   1481: aload #7
    //   1483: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaCullingGameEntity
    //   1486: ifeq -> 1529
    //   1489: invokestatic random : ()D
    //   1492: ldc2_w 0.8
    //   1495: dcmpl
    //   1496: ifle -> 1529
    //   1499: dload #19
    //   1501: ldc2_w 4.0
    //   1504: dcmpg
    //   1505: ifge -> 1529
    //   1508: iload #12
    //   1510: ifeq -> 1529
    //   1513: iconst_1
    //   1514: istore #9
    //   1516: ldc2_w 106.0
    //   1519: dstore #21
    //   1521: ldc2_w 50.0
    //   1524: dstore #23
    //   1526: goto -> 1684
    //   1529: aload #7
    //   1531: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaEntity
    //   1534: ifeq -> 1545
    //   1537: aload #15
    //   1539: instanceof net/mcreator/jujutsucraft/entity/GetoSuguruCurseUserEntity
    //   1542: ifne -> 1684
    //   1545: iload #12
    //   1547: ifeq -> 1684
    //   1550: iconst_0
    //   1551: istore #9
    //   1553: invokestatic random : ()D
    //   1556: ldc2_w 4.0
    //   1559: dmul
    //   1560: invokestatic floor : (D)D
    //   1563: dstore #17
    //   1565: iconst_0
    //   1566: istore #27
    //   1568: iload #27
    //   1570: iconst_4
    //   1571: if_icmpge -> 1684
    //   1574: aload #7
    //   1576: instanceof net/minecraft/world/entity/LivingEntity
    //   1579: ifeq -> 1606
    //   1582: aload #7
    //   1584: checkcast net/minecraft/world/entity/LivingEntity
    //   1587: astore #28
    //   1589: aload #28
    //   1591: getstatic net/minecraft/world/entity/EquipmentSlot$Type.ARMOR : Lnet/minecraft/world/entity/EquipmentSlot$Type;
    //   1594: dload #17
    //   1596: d2i
    //   1597: invokestatic m_20744_ : (Lnet/minecraft/world/entity/EquipmentSlot$Type;I)Lnet/minecraft/world/entity/EquipmentSlot;
    //   1600: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   1603: goto -> 1609
    //   1606: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1609: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1612: astore #8
    //   1614: aload #8
    //   1616: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1619: ldc 'skill'
    //   1621: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1624: dconst_0
    //   1625: dcmpl
    //   1626: ifle -> 1660
    //   1629: iconst_1
    //   1630: istore #9
    //   1632: aload #8
    //   1634: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1637: ldc 'skill'
    //   1639: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1642: dstore #21
    //   1644: aload #8
    //   1646: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1649: ldc_w 'COOLDOWN_TICKS'
    //   1652: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1655: dstore #23
    //   1657: goto -> 1684
    //   1660: dload #17
    //   1662: dconst_1
    //   1663: dadd
    //   1664: dstore #17
    //   1666: dload #17
    //   1668: ldc2_w 3.0
    //   1671: dcmpl
    //   1672: ifle -> 1678
    //   1675: dconst_0
    //   1676: dstore #17
    //   1678: iinc #27, 1
    //   1681: goto -> 1568
    //   1684: aload #7
    //   1686: instanceof net/minecraft/world/entity/LivingEntity
    //   1689: ifeq -> 1707
    //   1692: aload #7
    //   1694: checkcast net/minecraft/world/entity/LivingEntity
    //   1697: astore #27
    //   1699: aload #27
    //   1701: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1704: goto -> 1710
    //   1707: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1710: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1713: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SWORD_OKKOTSU_YUTA : Lnet/minecraftforge/registries/RegistryObject;
    //   1716: invokevirtual get : ()Ljava/lang/Object;
    //   1719: if_acmpne -> 2213
    //   1722: aload #7
    //   1724: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   1727: ifne -> 2213
    //   1730: aload #7
    //   1732: instanceof net/minecraft/world/entity/LivingEntity
    //   1735: ifeq -> 1753
    //   1738: aload #7
    //   1740: checkcast net/minecraft/world/entity/LivingEntity
    //   1743: astore #28
    //   1745: aload #28
    //   1747: invokevirtual m_21223_ : ()F
    //   1750: goto -> 1755
    //   1753: ldc -1.0
    //   1755: f2d
    //   1756: aload #7
    //   1758: instanceof net/minecraft/world/entity/LivingEntity
    //   1761: ifeq -> 1779
    //   1764: aload #7
    //   1766: checkcast net/minecraft/world/entity/LivingEntity
    //   1769: astore #29
    //   1771: aload #29
    //   1773: invokevirtual m_21233_ : ()F
    //   1776: goto -> 1781
    //   1779: ldc -1.0
    //   1781: f2d
    //   1782: ldc2_w 0.5
    //   1785: dmul
    //   1786: dcmpg
    //   1787: ifgt -> 2201
    //   1790: aload #7
    //   1792: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1795: ldc_w 'flag1'
    //   1798: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1801: ifne -> 2213
    //   1804: aload #7
    //   1806: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1809: ldc_w 'flag1'
    //   1812: iconst_1
    //   1813: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1816: iconst_0
    //   1817: istore #9
    //   1819: ldc2_w 3704.0
    //   1822: dstore #21
    //   1824: dconst_1
    //   1825: dstore #25
    //   1827: ldc2_w 100.0
    //   1830: dstore #23
    //   1832: aload #7
    //   1834: instanceof net/minecraft/world/entity/LivingEntity
    //   1837: ifeq -> 1855
    //   1840: aload #7
    //   1842: checkcast net/minecraft/world/entity/LivingEntity
    //   1845: astore #30
    //   1847: aload #30
    //   1849: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1852: goto -> 1858
    //   1855: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1858: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1861: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1864: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1867: if_acmpne -> 2213
    //   1870: aload #7
    //   1872: instanceof net/minecraft/world/entity/LivingEntity
    //   1875: ifeq -> 1896
    //   1878: aload #7
    //   1880: checkcast net/minecraft/world/entity/LivingEntity
    //   1883: astore #31
    //   1885: aload #31
    //   1887: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   1890: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   1893: goto -> 1899
    //   1896: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1899: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1902: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SWORD_OKKOTSU_YUTA : Lnet/minecraftforge/registries/RegistryObject;
    //   1905: invokevirtual get : ()Ljava/lang/Object;
    //   1908: if_acmpne -> 2213
    //   1911: aload #7
    //   1913: astore #32
    //   1915: aload #32
    //   1917: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1920: invokevirtual m_5776_ : ()Z
    //   1923: ifne -> 2018
    //   1926: aload #32
    //   1928: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1931: ifnull -> 2018
    //   1934: aload #32
    //   1936: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1939: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1942: new net/minecraft/commands/CommandSourceStack
    //   1945: dup
    //   1946: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1949: aload #32
    //   1951: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1954: aload #32
    //   1956: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1959: aload #32
    //   1961: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1964: instanceof net/minecraft/server/level/ServerLevel
    //   1967: ifeq -> 1981
    //   1970: aload #32
    //   1972: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1975: checkcast net/minecraft/server/level/ServerLevel
    //   1978: goto -> 1982
    //   1981: aconst_null
    //   1982: iconst_4
    //   1983: aload #32
    //   1985: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1988: invokeinterface getString : ()Ljava/lang/String;
    //   1993: aload #32
    //   1995: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1998: aload #32
    //   2000: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2003: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2006: aload #32
    //   2008: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2011: ldc_w 'item replace entity @s weapon.mainhand with jujutsucraft:sword_okkotsu_yuta'
    //   2014: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2017: pop
    //   2018: aload #7
    //   2020: instanceof net/minecraft/world/entity/LivingEntity
    //   2023: ifeq -> 2044
    //   2026: aload #7
    //   2028: checkcast net/minecraft/world/entity/LivingEntity
    //   2031: astore #33
    //   2033: aload #33
    //   2035: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2038: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2041: goto -> 2047
    //   2044: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2047: invokevirtual m_41783_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   2050: astore #32
    //   2052: aload #32
    //   2054: ifnull -> 2091
    //   2057: aload #7
    //   2059: instanceof net/minecraft/world/entity/LivingEntity
    //   2062: ifeq -> 2080
    //   2065: aload #7
    //   2067: checkcast net/minecraft/world/entity/LivingEntity
    //   2070: astore #33
    //   2072: aload #33
    //   2074: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2077: goto -> 2083
    //   2080: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2083: aload #32
    //   2085: invokevirtual m_6426_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   2088: invokevirtual m_41751_ : (Lnet/minecraft/nbt/CompoundTag;)V
    //   2091: aload #7
    //   2093: astore #32
    //   2095: aload #32
    //   2097: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2100: invokevirtual m_5776_ : ()Z
    //   2103: ifne -> 2198
    //   2106: aload #32
    //   2108: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2111: ifnull -> 2198
    //   2114: aload #32
    //   2116: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2119: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2122: new net/minecraft/commands/CommandSourceStack
    //   2125: dup
    //   2126: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2129: aload #32
    //   2131: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2134: aload #32
    //   2136: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2139: aload #32
    //   2141: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2144: instanceof net/minecraft/server/level/ServerLevel
    //   2147: ifeq -> 2161
    //   2150: aload #32
    //   2152: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2155: checkcast net/minecraft/server/level/ServerLevel
    //   2158: goto -> 2162
    //   2161: aconst_null
    //   2162: iconst_4
    //   2163: aload #32
    //   2165: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2168: invokeinterface getString : ()Ljava/lang/String;
    //   2173: aload #32
    //   2175: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2178: aload #32
    //   2180: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2183: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2186: aload #32
    //   2188: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2191: ldc_w 'item replace entity @s armor.head with air'
    //   2194: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2197: pop
    //   2198: goto -> 2213
    //   2201: aload #7
    //   2203: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2206: ldc_w 'flag1'
    //   2209: iconst_0
    //   2210: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2213: dload #21
    //   2215: dconst_0
    //   2216: dcmpl
    //   2217: ifeq -> 2799
    //   2220: aload #7
    //   2222: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2225: ldc 'skill'
    //   2227: iload #9
    //   2229: ifeq -> 2237
    //   2232: dload #21
    //   2234: goto -> 2243
    //   2237: ldc2_w 500.0
    //   2240: dload #21
    //   2242: dadd
    //   2243: invokestatic round : (D)J
    //   2246: l2d
    //   2247: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2250: aload #7
    //   2252: instanceof net/minecraft/world/entity/LivingEntity
    //   2255: ifeq -> 2303
    //   2258: aload #7
    //   2260: checkcast net/minecraft/world/entity/LivingEntity
    //   2263: astore #27
    //   2265: aload #27
    //   2267: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2270: invokevirtual m_5776_ : ()Z
    //   2273: ifne -> 2303
    //   2276: aload #27
    //   2278: new net/minecraft/world/effect/MobEffectInstance
    //   2281: dup
    //   2282: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2285: invokevirtual get : ()Ljava/lang/Object;
    //   2288: checkcast net/minecraft/world/effect/MobEffect
    //   2291: ldc 2147483647
    //   2293: iconst_0
    //   2294: iconst_0
    //   2295: iconst_0
    //   2296: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2299: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2302: pop
    //   2303: dload #25
    //   2305: dconst_0
    //   2306: dcmpl
    //   2307: ifle -> 2367
    //   2310: aload #7
    //   2312: instanceof net/minecraft/world/entity/LivingEntity
    //   2315: ifeq -> 2364
    //   2318: aload #7
    //   2320: checkcast net/minecraft/world/entity/LivingEntity
    //   2323: astore #27
    //   2325: aload #27
    //   2327: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2330: invokevirtual m_5776_ : ()Z
    //   2333: ifne -> 2364
    //   2336: aload #27
    //   2338: new net/minecraft/world/effect/MobEffectInstance
    //   2341: dup
    //   2342: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   2345: invokevirtual get : ()Ljava/lang/Object;
    //   2348: checkcast net/minecraft/world/effect/MobEffect
    //   2351: dload #23
    //   2353: d2i
    //   2354: iconst_0
    //   2355: iconst_0
    //   2356: iconst_0
    //   2357: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2360: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2363: pop
    //   2364: goto -> 2421
    //   2367: aload #7
    //   2369: instanceof net/minecraft/world/entity/LivingEntity
    //   2372: ifeq -> 2421
    //   2375: aload #7
    //   2377: checkcast net/minecraft/world/entity/LivingEntity
    //   2380: astore #27
    //   2382: aload #27
    //   2384: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2387: invokevirtual m_5776_ : ()Z
    //   2390: ifne -> 2421
    //   2393: aload #27
    //   2395: new net/minecraft/world/effect/MobEffectInstance
    //   2398: dup
    //   2399: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   2402: invokevirtual get : ()Ljava/lang/Object;
    //   2405: checkcast net/minecraft/world/effect/MobEffect
    //   2408: dload #23
    //   2410: d2i
    //   2411: iconst_0
    //   2412: iconst_0
    //   2413: iconst_0
    //   2414: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2417: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2420: pop
    //   2421: dload #21
    //   2423: ldc2_w 15.0
    //   2426: dcmpl
    //   2427: ifne -> 3696
    //   2430: aload #7
    //   2432: instanceof net/minecraft/world/entity/LivingEntity
    //   2435: ifeq -> 2453
    //   2438: aload #7
    //   2440: checkcast net/minecraft/world/entity/LivingEntity
    //   2443: astore #27
    //   2445: aload #27
    //   2447: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2450: goto -> 2456
    //   2453: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2456: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2459: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SWORD_OKKOTSU_YUTA : Lnet/minecraftforge/registries/RegistryObject;
    //   2462: invokevirtual get : ()Ljava/lang/Object;
    //   2465: if_acmpne -> 3696
    //   2468: aload #7
    //   2470: instanceof net/minecraft/world/entity/LivingEntity
    //   2473: ifeq -> 2494
    //   2476: aload #7
    //   2478: checkcast net/minecraft/world/entity/LivingEntity
    //   2481: astore #28
    //   2483: aload #28
    //   2485: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2488: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2491: goto -> 2497
    //   2494: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2497: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2500: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2503: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2506: if_acmpne -> 3696
    //   2509: aload #7
    //   2511: astore #29
    //   2513: aload #29
    //   2515: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2518: invokevirtual m_5776_ : ()Z
    //   2521: ifne -> 2616
    //   2524: aload #29
    //   2526: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2529: ifnull -> 2616
    //   2532: aload #29
    //   2534: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2537: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2540: new net/minecraft/commands/CommandSourceStack
    //   2543: dup
    //   2544: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2547: aload #29
    //   2549: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2552: aload #29
    //   2554: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2557: aload #29
    //   2559: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2562: instanceof net/minecraft/server/level/ServerLevel
    //   2565: ifeq -> 2579
    //   2568: aload #29
    //   2570: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2573: checkcast net/minecraft/server/level/ServerLevel
    //   2576: goto -> 2580
    //   2579: aconst_null
    //   2580: iconst_4
    //   2581: aload #29
    //   2583: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2586: invokeinterface getString : ()Ljava/lang/String;
    //   2591: aload #29
    //   2593: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2596: aload #29
    //   2598: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2601: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2604: aload #29
    //   2606: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2609: ldc_w 'item replace entity @s armor.head with jujutsucraft:sword_okkotsu_yuta'
    //   2612: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2615: pop
    //   2616: aload #7
    //   2618: instanceof net/minecraft/world/entity/LivingEntity
    //   2621: ifeq -> 2639
    //   2624: aload #7
    //   2626: checkcast net/minecraft/world/entity/LivingEntity
    //   2629: astore #30
    //   2631: aload #30
    //   2633: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2636: goto -> 2642
    //   2639: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2642: invokevirtual m_41783_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   2645: astore #29
    //   2647: aload #29
    //   2649: ifnull -> 2689
    //   2652: aload #7
    //   2654: instanceof net/minecraft/world/entity/LivingEntity
    //   2657: ifeq -> 2678
    //   2660: aload #7
    //   2662: checkcast net/minecraft/world/entity/LivingEntity
    //   2665: astore #30
    //   2667: aload #30
    //   2669: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2672: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2675: goto -> 2681
    //   2678: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2681: aload #29
    //   2683: invokevirtual m_6426_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   2686: invokevirtual m_41751_ : (Lnet/minecraft/nbt/CompoundTag;)V
    //   2689: aload #7
    //   2691: astore #29
    //   2693: aload #29
    //   2695: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2698: invokevirtual m_5776_ : ()Z
    //   2701: ifne -> 2796
    //   2704: aload #29
    //   2706: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2709: ifnull -> 2796
    //   2712: aload #29
    //   2714: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2717: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2720: new net/minecraft/commands/CommandSourceStack
    //   2723: dup
    //   2724: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2727: aload #29
    //   2729: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2732: aload #29
    //   2734: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2737: aload #29
    //   2739: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2742: instanceof net/minecraft/server/level/ServerLevel
    //   2745: ifeq -> 2759
    //   2748: aload #29
    //   2750: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2753: checkcast net/minecraft/server/level/ServerLevel
    //   2756: goto -> 2760
    //   2759: aconst_null
    //   2760: iconst_4
    //   2761: aload #29
    //   2763: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2766: invokeinterface getString : ()Ljava/lang/String;
    //   2771: aload #29
    //   2773: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2776: aload #29
    //   2778: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2781: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2784: aload #29
    //   2786: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2789: ldc_w 'item replace entity @s weapon.mainhand with air'
    //   2792: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2795: pop
    //   2796: goto -> 3696
    //   2799: iload #11
    //   2801: ifeq -> 2868
    //   2804: aload #7
    //   2806: instanceof net/minecraft/world/entity/LivingEntity
    //   2809: ifeq -> 2852
    //   2812: aload #7
    //   2814: checkcast net/minecraft/world/entity/LivingEntity
    //   2817: astore #27
    //   2819: aload #27
    //   2821: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2824: invokevirtual m_5776_ : ()Z
    //   2827: ifne -> 2852
    //   2830: aload #27
    //   2832: new net/minecraft/world/effect/MobEffectInstance
    //   2835: dup
    //   2836: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   2839: bipush #30
    //   2841: bipush #19
    //   2843: iconst_0
    //   2844: iconst_0
    //   2845: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2848: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2851: pop
    //   2852: aload #7
    //   2854: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2857: ldc 'cnt_x'
    //   2859: ldc2_w 5.0
    //   2862: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2865: goto -> 3696
    //   2868: aload_0
    //   2869: aload #7
    //   2871: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2874: aload #7
    //   2876: instanceof net/minecraft/world/entity/LivingEntity
    //   2879: ifeq -> 2897
    //   2882: aload #7
    //   2884: checkcast net/minecraft/world/entity/LivingEntity
    //   2887: astore #27
    //   2889: aload #27
    //   2891: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2894: goto -> 2900
    //   2897: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2900: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2903: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2906: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2909: if_acmpne -> 3696
    //   2912: aload #7
    //   2914: instanceof net/minecraft/world/entity/LivingEntity
    //   2917: ifeq -> 2938
    //   2920: aload #7
    //   2922: checkcast net/minecraft/world/entity/LivingEntity
    //   2925: astore #28
    //   2927: aload #28
    //   2929: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2932: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2935: goto -> 2941
    //   2938: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2941: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2944: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SWORD_OKKOTSU_YUTA : Lnet/minecraftforge/registries/RegistryObject;
    //   2947: invokevirtual get : ()Ljava/lang/Object;
    //   2950: if_acmpne -> 3696
    //   2953: aload #7
    //   2955: astore #29
    //   2957: aload #29
    //   2959: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2962: invokevirtual m_5776_ : ()Z
    //   2965: ifne -> 3060
    //   2968: aload #29
    //   2970: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2973: ifnull -> 3060
    //   2976: aload #29
    //   2978: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2981: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2984: new net/minecraft/commands/CommandSourceStack
    //   2987: dup
    //   2988: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2991: aload #29
    //   2993: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2996: aload #29
    //   2998: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   3001: aload #29
    //   3003: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3006: instanceof net/minecraft/server/level/ServerLevel
    //   3009: ifeq -> 3023
    //   3012: aload #29
    //   3014: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3017: checkcast net/minecraft/server/level/ServerLevel
    //   3020: goto -> 3024
    //   3023: aconst_null
    //   3024: iconst_4
    //   3025: aload #29
    //   3027: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   3030: invokeinterface getString : ()Ljava/lang/String;
    //   3035: aload #29
    //   3037: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   3040: aload #29
    //   3042: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3045: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3048: aload #29
    //   3050: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   3053: ldc_w 'item replace entity @s weapon.mainhand with jujutsucraft:sword_okkotsu_yuta'
    //   3056: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   3059: pop
    //   3060: aload #7
    //   3062: instanceof net/minecraft/world/entity/LivingEntity
    //   3065: ifeq -> 3086
    //   3068: aload #7
    //   3070: checkcast net/minecraft/world/entity/LivingEntity
    //   3073: astore #30
    //   3075: aload #30
    //   3077: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   3080: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   3083: goto -> 3089
    //   3086: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3089: invokevirtual m_41783_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3092: astore #29
    //   3094: aload #29
    //   3096: ifnull -> 3133
    //   3099: aload #7
    //   3101: instanceof net/minecraft/world/entity/LivingEntity
    //   3104: ifeq -> 3122
    //   3107: aload #7
    //   3109: checkcast net/minecraft/world/entity/LivingEntity
    //   3112: astore #30
    //   3114: aload #30
    //   3116: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3119: goto -> 3125
    //   3122: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3125: aload #29
    //   3127: invokevirtual m_6426_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3130: invokevirtual m_41751_ : (Lnet/minecraft/nbt/CompoundTag;)V
    //   3133: aload #7
    //   3135: astore #29
    //   3137: aload #29
    //   3139: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3142: invokevirtual m_5776_ : ()Z
    //   3145: ifne -> 3240
    //   3148: aload #29
    //   3150: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3153: ifnull -> 3240
    //   3156: aload #29
    //   3158: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3161: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   3164: new net/minecraft/commands/CommandSourceStack
    //   3167: dup
    //   3168: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   3171: aload #29
    //   3173: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3176: aload #29
    //   3178: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   3181: aload #29
    //   3183: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3186: instanceof net/minecraft/server/level/ServerLevel
    //   3189: ifeq -> 3203
    //   3192: aload #29
    //   3194: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3197: checkcast net/minecraft/server/level/ServerLevel
    //   3200: goto -> 3204
    //   3203: aconst_null
    //   3204: iconst_4
    //   3205: aload #29
    //   3207: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   3210: invokeinterface getString : ()Ljava/lang/String;
    //   3215: aload #29
    //   3217: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   3220: aload #29
    //   3222: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3225: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3228: aload #29
    //   3230: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   3233: ldc_w 'item replace entity @s armor.head with air'
    //   3236: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   3239: pop
    //   3240: goto -> 3696
    //   3243: aload #7
    //   3245: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3248: ldc 'cnt_x'
    //   3250: dconst_0
    //   3251: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3254: aload #7
    //   3256: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3259: ldc 'cnt_rika'
    //   3261: aload #7
    //   3263: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3266: ldc 'cnt_rika'
    //   3268: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3271: dconst_1
    //   3272: dadd
    //   3273: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3276: aload #7
    //   3278: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3281: ldc 'cnt_rika'
    //   3283: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3286: ldc2_w 200.0
    //   3289: drem
    //   3290: ldc2_w 190.0
    //   3293: dcmpl
    //   3294: ifne -> 3696
    //   3297: aload_0
    //   3298: aload #7
    //   3300: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   3303: ifeq -> 3330
    //   3306: aload #7
    //   3308: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3311: ldc_w 'cnt1'
    //   3314: ldc2_w 20.0
    //   3317: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3320: aload_0
    //   3321: dload_1
    //   3322: dload_3
    //   3323: dload #5
    //   3325: aload #7
    //   3327: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3330: aload #7
    //   3332: instanceof net/minecraft/world/entity/LivingEntity
    //   3335: ifeq -> 3353
    //   3338: aload #7
    //   3340: checkcast net/minecraft/world/entity/LivingEntity
    //   3343: astore #27
    //   3345: aload #27
    //   3347: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3350: goto -> 3356
    //   3353: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3356: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3359: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SWORD_OKKOTSU_YUTA : Lnet/minecraftforge/registries/RegistryObject;
    //   3362: invokevirtual get : ()Ljava/lang/Object;
    //   3365: if_acmpne -> 3696
    //   3368: aload #7
    //   3370: instanceof net/minecraft/world/entity/LivingEntity
    //   3373: ifeq -> 3394
    //   3376: aload #7
    //   3378: checkcast net/minecraft/world/entity/LivingEntity
    //   3381: astore #28
    //   3383: aload #28
    //   3385: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   3388: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   3391: goto -> 3397
    //   3394: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3397: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3400: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3403: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3406: if_acmpne -> 3696
    //   3409: aload #7
    //   3411: astore #29
    //   3413: aload #29
    //   3415: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3418: invokevirtual m_5776_ : ()Z
    //   3421: ifne -> 3516
    //   3424: aload #29
    //   3426: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3429: ifnull -> 3516
    //   3432: aload #29
    //   3434: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3437: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   3440: new net/minecraft/commands/CommandSourceStack
    //   3443: dup
    //   3444: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   3447: aload #29
    //   3449: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3452: aload #29
    //   3454: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   3457: aload #29
    //   3459: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3462: instanceof net/minecraft/server/level/ServerLevel
    //   3465: ifeq -> 3479
    //   3468: aload #29
    //   3470: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3473: checkcast net/minecraft/server/level/ServerLevel
    //   3476: goto -> 3480
    //   3479: aconst_null
    //   3480: iconst_4
    //   3481: aload #29
    //   3483: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   3486: invokeinterface getString : ()Ljava/lang/String;
    //   3491: aload #29
    //   3493: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   3496: aload #29
    //   3498: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3501: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3504: aload #29
    //   3506: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   3509: ldc_w 'item replace entity @s armor.head with jujutsucraft:sword_okkotsu_yuta'
    //   3512: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   3515: pop
    //   3516: aload #7
    //   3518: instanceof net/minecraft/world/entity/LivingEntity
    //   3521: ifeq -> 3539
    //   3524: aload #7
    //   3526: checkcast net/minecraft/world/entity/LivingEntity
    //   3529: astore #30
    //   3531: aload #30
    //   3533: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3536: goto -> 3542
    //   3539: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3542: invokevirtual m_41783_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3545: astore #29
    //   3547: aload #29
    //   3549: ifnull -> 3589
    //   3552: aload #7
    //   3554: instanceof net/minecraft/world/entity/LivingEntity
    //   3557: ifeq -> 3578
    //   3560: aload #7
    //   3562: checkcast net/minecraft/world/entity/LivingEntity
    //   3565: astore #30
    //   3567: aload #30
    //   3569: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   3572: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   3575: goto -> 3581
    //   3578: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3581: aload #29
    //   3583: invokevirtual m_6426_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3586: invokevirtual m_41751_ : (Lnet/minecraft/nbt/CompoundTag;)V
    //   3589: aload #7
    //   3591: astore #29
    //   3593: aload #29
    //   3595: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3598: invokevirtual m_5776_ : ()Z
    //   3601: ifne -> 3696
    //   3604: aload #29
    //   3606: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3609: ifnull -> 3696
    //   3612: aload #29
    //   3614: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3617: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   3620: new net/minecraft/commands/CommandSourceStack
    //   3623: dup
    //   3624: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   3627: aload #29
    //   3629: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3632: aload #29
    //   3634: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   3637: aload #29
    //   3639: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3642: instanceof net/minecraft/server/level/ServerLevel
    //   3645: ifeq -> 3659
    //   3648: aload #29
    //   3650: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3653: checkcast net/minecraft/server/level/ServerLevel
    //   3656: goto -> 3660
    //   3659: aconst_null
    //   3660: iconst_4
    //   3661: aload #29
    //   3663: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   3666: invokeinterface getString : ()Ljava/lang/String;
    //   3671: aload #29
    //   3673: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   3676: aload #29
    //   3678: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3681: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3684: aload #29
    //   3686: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   3689: ldc_w 'item replace entity @s weapon.mainhand with air'
    //   3692: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   3695: pop
    //   3696: aload #7
    //   3698: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3701: ldc 'skill'
    //   3703: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3706: ldc2_w 4204.0
    //   3709: dcmpl
    //   3710: ifne -> 3725
    //   3713: aload #7
    //   3715: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3718: ldc_w 'flag_weapon'
    //   3721: iconst_1
    //   3722: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3725: aload #7
    //   3727: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3730: ldc 'skill'
    //   3732: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3735: dconst_0
    //   3736: dcmpl
    //   3737: ifne -> 4056
    //   3740: aload #7
    //   3742: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3745: ldc_w 'flag_weapon'
    //   3748: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   3751: ifeq -> 3911
    //   3754: aload #7
    //   3756: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3759: ldc_w 'flag_weapon'
    //   3762: iconst_0
    //   3763: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3766: aload #7
    //   3768: instanceof net/minecraft/world/entity/LivingEntity
    //   3771: ifeq -> 3789
    //   3774: aload #7
    //   3776: checkcast net/minecraft/world/entity/LivingEntity
    //   3779: astore #27
    //   3781: aload #27
    //   3783: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3786: goto -> 3792
    //   3789: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3792: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3795: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SWORD_OKKOTSU_YUTA : Lnet/minecraftforge/registries/RegistryObject;
    //   3798: invokevirtual get : ()Ljava/lang/Object;
    //   3801: if_acmpne -> 3911
    //   3804: aload #7
    //   3806: astore #28
    //   3808: aload #28
    //   3810: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3813: invokevirtual m_5776_ : ()Z
    //   3816: ifne -> 3911
    //   3819: aload #28
    //   3821: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3824: ifnull -> 3911
    //   3827: aload #28
    //   3829: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3832: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   3835: new net/minecraft/commands/CommandSourceStack
    //   3838: dup
    //   3839: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   3842: aload #28
    //   3844: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3847: aload #28
    //   3849: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   3852: aload #28
    //   3854: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3857: instanceof net/minecraft/server/level/ServerLevel
    //   3860: ifeq -> 3874
    //   3863: aload #28
    //   3865: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3868: checkcast net/minecraft/server/level/ServerLevel
    //   3871: goto -> 3875
    //   3874: aconst_null
    //   3875: iconst_4
    //   3876: aload #28
    //   3878: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   3881: invokeinterface getString : ()Ljava/lang/String;
    //   3886: aload #28
    //   3888: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   3891: aload #28
    //   3893: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3896: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3899: aload #28
    //   3901: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   3904: ldc_w 'item replace entity @s weapon.mainhand with air'
    //   3907: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   3910: pop
    //   3911: aload #7
    //   3913: instanceof net/minecraft/world/entity/LivingEntity
    //   3916: ifeq -> 3934
    //   3919: aload #7
    //   3921: checkcast net/minecraft/world/entity/LivingEntity
    //   3924: astore #27
    //   3926: aload #27
    //   3928: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   3931: goto -> 3937
    //   3934: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3937: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3940: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.LOUDSPEAKER : Lnet/minecraftforge/registries/RegistryObject;
    //   3943: invokevirtual get : ()Ljava/lang/Object;
    //   3946: if_acmpne -> 4056
    //   3949: aload #7
    //   3951: astore #28
    //   3953: aload #28
    //   3955: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3958: invokevirtual m_5776_ : ()Z
    //   3961: ifne -> 4056
    //   3964: aload #28
    //   3966: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3969: ifnull -> 4056
    //   3972: aload #28
    //   3974: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3977: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   3980: new net/minecraft/commands/CommandSourceStack
    //   3983: dup
    //   3984: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   3987: aload #28
    //   3989: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3992: aload #28
    //   3994: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   3997: aload #28
    //   3999: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4002: instanceof net/minecraft/server/level/ServerLevel
    //   4005: ifeq -> 4019
    //   4008: aload #28
    //   4010: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4013: checkcast net/minecraft/server/level/ServerLevel
    //   4016: goto -> 4020
    //   4019: aconst_null
    //   4020: iconst_4
    //   4021: aload #28
    //   4023: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   4026: invokeinterface getString : ()Ljava/lang/String;
    //   4031: aload #28
    //   4033: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   4036: aload #28
    //   4038: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4041: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   4044: aload #28
    //   4046: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   4049: ldc_w 'item replace entity @s weapon.mainhand with air'
    //   4052: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   4055: pop
    //   4056: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #28	-> 0
    //   #29	-> 5
    //   #30	-> 6
    //   #31	-> 11
    //   #32	-> 14
    //   #33	-> 17
    //   #34	-> 20
    //   #35	-> 23
    //   #36	-> 26
    //   #37	-> 29
    //   #38	-> 32
    //   #39	-> 35
    //   #40	-> 38
    //   #41	-> 41
    //   #42	-> 44
    //   #43	-> 47
    //   #44	-> 50
    //   #45	-> 58
    //   #46	-> 68
    //   #47	-> 94
    //   #48	-> 120
    //   #50	-> 155
    //   #51	-> 181
    //   #52	-> 207
    //   #54	-> 228
    //   #55	-> 254
    //   #56	-> 279
    //   #57	-> 290
    //   #58	-> 312
    //   #59	-> 344
    //   #60	-> 355
    //   #61	-> 363
    //   #62	-> 420
    //   #63	-> 428
    //   #64	-> 435
    //   #66	-> 519
    //   #68	-> 560
    //   #69	-> 604
    //   #63	-> 653
    //   #70	-> 656
    //   #72	-> 668
    //   #73	-> 676
    //   #74	-> 685
    //   #75	-> 747
    //   #76	-> 768
    //   #79	-> 824
    //   #80	-> 850
    //   #81	-> 864
    //   #82	-> 918
    //   #83	-> 940
    //   #84	-> 945
    //   #85	-> 948
    //   #86	-> 961
    //   #87	-> 966
    //   #88	-> 977
    //   #89	-> 982
    //   #91	-> 990
    //   #92	-> 1005
    //   #93	-> 1031
    //   #94	-> 1053
    //   #95	-> 1068
    //   #96	-> 1084
    //   #97	-> 1100
    //   #98	-> 1126
    //   #101	-> 1153
    //   #102	-> 1158
    //   #103	-> 1163
    //   #105	-> 1171
    //   #106	-> 1176
    //   #109	-> 1184
    //   #110	-> 1194
    //   #111	-> 1199
    //   #112	-> 1207
    //   #113	-> 1243
    //   #114	-> 1248
    //   #116	-> 1256
    //   #117	-> 1263
    //   #118	-> 1273
    //   #119	-> 1284
    //   #120	-> 1297
    //   #121	-> 1306
    //   #122	-> 1311
    //   #123	-> 1320
    //   #125	-> 1323
    //   #126	-> 1332
    //   #127	-> 1337
    //   #128	-> 1342
    //   #130	-> 1345
    //   #131	-> 1355
    //   #133	-> 1358
    //   #134	-> 1367
    //   #135	-> 1372
    //   #136	-> 1380
    //   #138	-> 1383
    //   #139	-> 1388
    //   #141	-> 1391
    //   #142	-> 1400
    //   #144	-> 1403
    //   #145	-> 1412
    //   #146	-> 1417
    //   #147	-> 1425
    //   #149	-> 1428
    //   #150	-> 1433
    //   #152	-> 1436
    //   #153	-> 1445
    //   #155	-> 1448
    //   #156	-> 1457
    //   #157	-> 1462
    //   #118	-> 1472
    //   #165	-> 1481
    //   #166	-> 1513
    //   #167	-> 1516
    //   #168	-> 1521
    //   #170	-> 1529
    //   #171	-> 1545
    //   #172	-> 1550
    //   #173	-> 1553
    //   #174	-> 1565
    //   #175	-> 1574
    //   #176	-> 1614
    //   #177	-> 1629
    //   #178	-> 1632
    //   #179	-> 1644
    //   #180	-> 1657
    //   #182	-> 1660
    //   #183	-> 1666
    //   #184	-> 1675
    //   #174	-> 1678
    //   #194	-> 1684
    //   #195	-> 1722
    //   #196	-> 1730
    //   #197	-> 1790
    //   #198	-> 1804
    //   #199	-> 1816
    //   #200	-> 1819
    //   #201	-> 1824
    //   #202	-> 1827
    //   #203	-> 1832
    //   #204	-> 1870
    //   #206	-> 1911
    //   #207	-> 1915
    //   #208	-> 1934
    //   #209	-> 1959
    //   #208	-> 2014
    //   #214	-> 2018
    //   #215	-> 2052
    //   #216	-> 2057
    //   #219	-> 2091
    //   #220	-> 2095
    //   #221	-> 2114
    //   #222	-> 2139
    //   #221	-> 2194
    //   #225	-> 2198
    //   #230	-> 2201
    //   #234	-> 2213
    //   #235	-> 2220
    //   #236	-> 2250
    //   #237	-> 2276
    //   #238	-> 2303
    //   #239	-> 2310
    //   #240	-> 2336
    //   #242	-> 2367
    //   #243	-> 2393
    //   #245	-> 2421
    //   #246	-> 2430
    //   #247	-> 2468
    //   #249	-> 2509
    //   #250	-> 2513
    //   #251	-> 2532
    //   #252	-> 2557
    //   #251	-> 2612
    //   #257	-> 2616
    //   #258	-> 2647
    //   #259	-> 2652
    //   #262	-> 2689
    //   #263	-> 2693
    //   #264	-> 2712
    //   #265	-> 2737
    //   #264	-> 2792
    //   #268	-> 2796
    //   #273	-> 2799
    //   #274	-> 2804
    //   #275	-> 2830
    //   #276	-> 2852
    //   #278	-> 2868
    //   #279	-> 2874
    //   #280	-> 2912
    //   #282	-> 2953
    //   #283	-> 2957
    //   #284	-> 2976
    //   #285	-> 3001
    //   #284	-> 3056
    //   #290	-> 3060
    //   #291	-> 3094
    //   #292	-> 3099
    //   #295	-> 3133
    //   #296	-> 3137
    //   #297	-> 3156
    //   #298	-> 3181
    //   #297	-> 3236
    //   #301	-> 3240
    //   #308	-> 3243
    //   #309	-> 3254
    //   #310	-> 3276
    //   #311	-> 3297
    //   #312	-> 3306
    //   #313	-> 3320
    //   #315	-> 3330
    //   #316	-> 3368
    //   #318	-> 3409
    //   #319	-> 3413
    //   #320	-> 3432
    //   #321	-> 3483
    //   #320	-> 3512
    //   #325	-> 3516
    //   #326	-> 3547
    //   #327	-> 3552
    //   #330	-> 3589
    //   #331	-> 3593
    //   #332	-> 3612
    //   #333	-> 3663
    //   #332	-> 3692
    //   #340	-> 3696
    //   #341	-> 3713
    //   #343	-> 3725
    //   #344	-> 3740
    //   #345	-> 3754
    //   #346	-> 3766
    //   #348	-> 3804
    //   #349	-> 3808
    //   #350	-> 3827
    //   #351	-> 3878
    //   #350	-> 3907
    //   #356	-> 3911
    //   #358	-> 3949
    //   #359	-> 3953
    //   #360	-> 3972
    //   #361	-> 4023
    //   #360	-> 4052
    //   #367	-> 4056
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   83	11	27	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   109	46	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   170	11	27	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   196	32	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   243	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   383	30	27	_livEnt15	Lnet/minecraft/world/entity/LivingEntity;
    //   450	8	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   476	8	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   526	34	29	_livEnt22	Lnet/minecraft/world/entity/LivingEntity;
    //   575	25	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   619	25	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   700	8	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   726	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   839	25	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   881	25	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1020	33	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1115	38	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1276	202	27	index0	I
    //   1589	17	28	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   1568	116	27	index1	I
    //   1699	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1745	8	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1771	8	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1847	8	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1885	11	31	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   1915	103	32	_ent	Lnet/minecraft/world/entity/Entity;
    //   2033	11	33	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2072	8	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2052	39	32	_nbtTag	Lnet/minecraft/nbt/CompoundTag;
    //   2095	103	32	_ent	Lnet/minecraft/world/entity/Entity;
    //   2265	38	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2325	39	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2382	39	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2445	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2483	11	28	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2513	103	29	_ent	Lnet/minecraft/world/entity/Entity;
    //   2631	8	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2667	11	30	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2647	42	29	_nbtTag	Lnet/minecraft/nbt/CompoundTag;
    //   2693	103	29	_ent	Lnet/minecraft/world/entity/Entity;
    //   2819	33	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2889	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2927	11	28	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2957	103	29	_ent	Lnet/minecraft/world/entity/Entity;
    //   3075	11	30	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   3114	8	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3094	39	29	_nbtTag	Lnet/minecraft/nbt/CompoundTag;
    //   3137	103	29	_ent	Lnet/minecraft/world/entity/Entity;
    //   3345	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3383	11	28	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   3413	103	29	_ent	Lnet/minecraft/world/entity/Entity;
    //   3531	8	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3567	11	30	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   3547	42	29	_nbtTag	Lnet/minecraft/nbt/CompoundTag;
    //   3593	103	29	_ent	Lnet/minecraft/world/entity/Entity;
    //   3781	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3808	103	28	_ent	Lnet/minecraft/world/entity/Entity;
    //   3926	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3953	103	28	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	4057	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	4057	1	x	D
    //   0	4057	3	y	D
    //   0	4057	5	z	D
    //   0	4057	7	entity	Lnet/minecraft/world/entity/Entity;
    //   11	4046	8	ITEM1	Lnet/minecraft/world/item/ItemStack;
    //   14	4043	9	use_copy	Z
    //   17	4040	10	domain	Z
    //   20	4037	11	PureLoveCannon	Z
    //   23	4034	12	canUseCopy	Z
    //   26	4031	13	StrongEnemy	Z
    //   29	4028	14	logicLocateRika	Z
    //   32	4025	15	target_entity	Lnet/minecraft/world/entity/Entity;
    //   35	4022	16	entity_rika	Lnet/minecraft/world/entity/Entity;
    //   38	4019	17	NUM_COPY	D
    //   41	4016	19	distance	D
    //   44	4013	21	rnd	D
    //   47	4010	23	tick	D
    //   50	4007	25	level	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIOkkotsuProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */