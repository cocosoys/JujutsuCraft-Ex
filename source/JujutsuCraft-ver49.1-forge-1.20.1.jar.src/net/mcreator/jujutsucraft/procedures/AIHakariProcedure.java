package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIHakariProcedure {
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
    //   18: dconst_0
    //   19: dstore #16
    //   21: dconst_0
    //   22: dstore #18
    //   24: aload #7
    //   26: invokevirtual m_6084_ : ()Z
    //   29: ifeq -> 1438
    //   32: aload #7
    //   34: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   37: ldc 'cnt_break'
    //   39: dconst_0
    //   40: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   43: aload #7
    //   45: instanceof net/minecraft/world/entity/LivingEntity
    //   48: ifeq -> 129
    //   51: aload #7
    //   53: checkcast net/minecraft/world/entity/LivingEntity
    //   56: astore #20
    //   58: aload #20
    //   60: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.JACKPOT : Lnet/minecraftforge/registries/RegistryObject;
    //   63: invokevirtual get : ()Ljava/lang/Object;
    //   66: checkcast net/minecraft/world/effect/MobEffect
    //   69: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   72: ifeq -> 129
    //   75: aload #7
    //   77: instanceof net/minecraft/world/entity/LivingEntity
    //   80: ifeq -> 129
    //   83: aload #7
    //   85: checkcast net/minecraft/world/entity/LivingEntity
    //   88: astore #21
    //   90: aload #21
    //   92: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   95: invokevirtual m_5776_ : ()Z
    //   98: ifne -> 129
    //   101: aload #21
    //   103: new net/minecraft/world/effect/MobEffectInstance
    //   106: dup
    //   107: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   110: invokevirtual get : ()Ljava/lang/Object;
    //   113: checkcast net/minecraft/world/effect/MobEffect
    //   116: bipush #20
    //   118: bipush #9
    //   120: iconst_0
    //   121: iconst_0
    //   122: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   125: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   128: pop
    //   129: aload_0
    //   130: dload_1
    //   131: dload_3
    //   132: dload #5
    //   134: aload #7
    //   136: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   139: aload #7
    //   141: instanceof net/minecraft/world/entity/LivingEntity
    //   144: ifeq -> 165
    //   147: aload #7
    //   149: checkcast net/minecraft/world/entity/LivingEntity
    //   152: astore #20
    //   154: aload #20
    //   156: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   159: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   162: ifne -> 213
    //   165: aload #7
    //   167: instanceof net/minecraft/world/entity/LivingEntity
    //   170: ifeq -> 213
    //   173: aload #7
    //   175: checkcast net/minecraft/world/entity/LivingEntity
    //   178: astore #21
    //   180: aload #21
    //   182: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   185: invokevirtual m_5776_ : ()Z
    //   188: ifne -> 213
    //   191: aload #21
    //   193: new net/minecraft/world/effect/MobEffectInstance
    //   196: dup
    //   197: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   200: ldc 2147483647
    //   202: bipush #11
    //   204: iconst_0
    //   205: iconst_0
    //   206: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   209: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   212: pop
    //   213: aload #7
    //   215: instanceof net/minecraft/world/entity/LivingEntity
    //   218: ifeq -> 239
    //   221: aload #7
    //   223: checkcast net/minecraft/world/entity/LivingEntity
    //   226: astore #20
    //   228: aload #20
    //   230: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   233: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   236: ifne -> 286
    //   239: aload #7
    //   241: instanceof net/minecraft/world/entity/LivingEntity
    //   244: ifeq -> 286
    //   247: aload #7
    //   249: checkcast net/minecraft/world/entity/LivingEntity
    //   252: astore #21
    //   254: aload #21
    //   256: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   259: invokevirtual m_5776_ : ()Z
    //   262: ifne -> 286
    //   265: aload #21
    //   267: new net/minecraft/world/effect/MobEffectInstance
    //   270: dup
    //   271: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   274: ldc 2147483647
    //   276: iconst_3
    //   277: iconst_0
    //   278: iconst_0
    //   279: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   282: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   285: pop
    //   286: aload #7
    //   288: instanceof net/minecraft/world/entity/LivingEntity
    //   291: ifeq -> 312
    //   294: aload #7
    //   296: checkcast net/minecraft/world/entity/LivingEntity
    //   299: astore #20
    //   301: aload #20
    //   303: getstatic net/minecraft/world/effect/MobEffects.f_19621_ : Lnet/minecraft/world/effect/MobEffect;
    //   306: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   309: ifne -> 359
    //   312: aload #7
    //   314: instanceof net/minecraft/world/entity/LivingEntity
    //   317: ifeq -> 359
    //   320: aload #7
    //   322: checkcast net/minecraft/world/entity/LivingEntity
    //   325: astore #21
    //   327: aload #21
    //   329: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   332: invokevirtual m_5776_ : ()Z
    //   335: ifne -> 359
    //   338: aload #21
    //   340: new net/minecraft/world/effect/MobEffectInstance
    //   343: dup
    //   344: getstatic net/minecraft/world/effect/MobEffects.f_19621_ : Lnet/minecraft/world/effect/MobEffect;
    //   347: ldc 2147483647
    //   349: iconst_1
    //   350: iconst_0
    //   351: iconst_0
    //   352: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   355: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   358: pop
    //   359: aload #7
    //   361: instanceof net/minecraft/world/entity/Mob
    //   364: ifeq -> 382
    //   367: aload #7
    //   369: checkcast net/minecraft/world/entity/Mob
    //   372: astore #20
    //   374: aload #20
    //   376: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   379: goto -> 383
    //   382: aconst_null
    //   383: instanceof net/minecraft/world/entity/LivingEntity
    //   386: ifeq -> 1427
    //   389: aload #7
    //   391: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   394: ldc 'cnt_x'
    //   396: aload #7
    //   398: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   401: ldc 'cnt_x'
    //   403: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   406: dconst_1
    //   407: dadd
    //   408: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   411: aload #7
    //   413: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   416: ldc 'cnt_x'
    //   418: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   421: ldc2_w 10.0
    //   424: dcmpl
    //   425: ifle -> 1438
    //   428: aload #7
    //   430: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   433: ldc 'skill'
    //   435: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   438: dconst_0
    //   439: dcmpl
    //   440: ifne -> 1438
    //   443: aload #7
    //   445: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   448: ldc 'cnt_target'
    //   450: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   453: ldc2_w 600.0
    //   456: dcmpl
    //   457: ifle -> 532
    //   460: aload #7
    //   462: astore #21
    //   464: aload #21
    //   466: instanceof net/minecraft/world/entity/player/Player
    //   469: ifeq -> 506
    //   472: aload #21
    //   474: checkcast net/minecraft/world/entity/player/Player
    //   477: astore #22
    //   479: aload #22
    //   481: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   484: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   487: iconst_2
    //   488: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   491: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   494: pop
    //   495: aload #22
    //   497: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   500: invokevirtual m_6596_ : ()V
    //   503: goto -> 532
    //   506: aload #21
    //   508: instanceof net/minecraft/world/entity/LivingEntity
    //   511: ifeq -> 532
    //   514: aload #21
    //   516: checkcast net/minecraft/world/entity/LivingEntity
    //   519: astore #23
    //   521: aload #23
    //   523: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
    //   526: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   529: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   532: aload #7
    //   534: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   537: aload #7
    //   539: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   542: ldc 'cnt_x'
    //   544: dconst_0
    //   545: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   548: aload #7
    //   550: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   553: ifeq -> 812
    //   556: invokestatic random : ()D
    //   559: ldc2_w 0.1
    //   562: dcmpg
    //   563: ifge -> 579
    //   566: aload_0
    //   567: dload_1
    //   568: dload_3
    //   569: dload #5
    //   571: aload #7
    //   573: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   576: ifeq -> 769
    //   579: aload #7
    //   581: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   584: ldc 'cnt_target'
    //   586: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   589: ldc2_w 600.0
    //   592: dcmpl
    //   593: ifgt -> 769
    //   596: aload #7
    //   598: instanceof net/minecraft/world/entity/LivingEntity
    //   601: ifeq -> 619
    //   604: aload #7
    //   606: checkcast net/minecraft/world/entity/LivingEntity
    //   609: astore #21
    //   611: aload #21
    //   613: invokevirtual m_21223_ : ()F
    //   616: goto -> 621
    //   619: ldc -1.0
    //   621: f2d
    //   622: aload #7
    //   624: instanceof net/minecraft/world/entity/LivingEntity
    //   627: ifeq -> 645
    //   630: aload #7
    //   632: checkcast net/minecraft/world/entity/LivingEntity
    //   635: astore #22
    //   637: aload #22
    //   639: invokevirtual m_21233_ : ()F
    //   642: goto -> 647
    //   645: ldc -1.0
    //   647: f2d
    //   648: ldc2_w 0.75
    //   651: dmul
    //   652: dcmpg
    //   653: ifle -> 769
    //   656: aload #7
    //   658: instanceof net/minecraft/world/entity/Mob
    //   661: ifeq -> 679
    //   664: aload #7
    //   666: checkcast net/minecraft/world/entity/Mob
    //   669: astore #23
    //   671: aload #23
    //   673: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   676: goto -> 680
    //   679: aconst_null
    //   680: astore #27
    //   682: aload #27
    //   684: instanceof net/minecraft/world/entity/LivingEntity
    //   687: ifeq -> 722
    //   690: aload #27
    //   692: checkcast net/minecraft/world/entity/LivingEntity
    //   695: astore #24
    //   697: aload #24
    //   699: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   702: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   705: ifeq -> 722
    //   708: aload #24
    //   710: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   713: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   716: invokevirtual m_19564_ : ()I
    //   719: goto -> 723
    //   722: iconst_0
    //   723: aload #7
    //   725: instanceof net/minecraft/world/entity/LivingEntity
    //   728: ifeq -> 763
    //   731: aload #7
    //   733: checkcast net/minecraft/world/entity/LivingEntity
    //   736: astore #25
    //   738: aload #25
    //   740: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   743: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   746: ifeq -> 763
    //   749: aload #25
    //   751: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   754: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   757: invokevirtual m_19564_ : ()I
    //   760: goto -> 764
    //   763: iconst_0
    //   764: iconst_5
    //   765: iadd
    //   766: if_icmplt -> 812
    //   769: aload #7
    //   771: instanceof net/minecraft/world/entity/LivingEntity
    //   774: ifeq -> 801
    //   777: aload #7
    //   779: checkcast net/minecraft/world/entity/LivingEntity
    //   782: astore #26
    //   784: aload #26
    //   786: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.JACKPOT : Lnet/minecraftforge/registries/RegistryObject;
    //   789: invokevirtual get : ()Ljava/lang/Object;
    //   792: checkcast net/minecraft/world/effect/MobEffect
    //   795: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   798: ifne -> 812
    //   801: aload #7
    //   803: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   806: ldc 'flag_domain'
    //   808: iconst_1
    //   809: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   812: aload #7
    //   814: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   817: dstore #16
    //   819: dconst_0
    //   820: dstore #8
    //   822: aload #7
    //   824: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   827: ifeq -> 1070
    //   830: aload #7
    //   832: instanceof net/minecraft/world/entity/LivingEntity
    //   835: ifeq -> 997
    //   838: aload #7
    //   840: checkcast net/minecraft/world/entity/LivingEntity
    //   843: astore #21
    //   845: aload #21
    //   847: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   850: invokevirtual get : ()Ljava/lang/Object;
    //   853: checkcast net/minecraft/world/effect/MobEffect
    //   856: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   859: ifeq -> 997
    //   862: aload #7
    //   864: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   867: ldc 'Failed'
    //   869: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   872: ifne -> 997
    //   875: aload #7
    //   877: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   880: ldc 'Reserve'
    //   882: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   885: dconst_0
    //   886: dcmpl
    //   887: ifne -> 1070
    //   890: aload #7
    //   892: instanceof net/minecraft/world/entity/LivingEntity
    //   895: ifeq -> 913
    //   898: aload #7
    //   900: checkcast net/minecraft/world/entity/LivingEntity
    //   903: astore #22
    //   905: aload #22
    //   907: invokevirtual m_21223_ : ()F
    //   910: goto -> 915
    //   913: ldc -1.0
    //   915: f2d
    //   916: aload #7
    //   918: instanceof net/minecraft/world/entity/LivingEntity
    //   921: ifeq -> 939
    //   924: aload #7
    //   926: checkcast net/minecraft/world/entity/LivingEntity
    //   929: astore #23
    //   931: aload #23
    //   933: invokevirtual m_21233_ : ()F
    //   936: goto -> 941
    //   939: ldc -1.0
    //   941: f2d
    //   942: ldc2_w 0.75
    //   945: dmul
    //   946: dcmpg
    //   947: ifgt -> 981
    //   950: aload #7
    //   952: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   955: ldc 'mode_hakari'
    //   957: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   960: ldc2_w 2.0
    //   963: dcmpl
    //   964: ifne -> 981
    //   967: dconst_0
    //   968: dstore #18
    //   970: ldc2_w 7.0
    //   973: dstore #8
    //   975: dconst_0
    //   976: dstore #14
    //   978: goto -> 1070
    //   981: dconst_0
    //   982: dstore #18
    //   984: ldc2_w 6.0
    //   987: dstore #8
    //   989: ldc2_w 37.0
    //   992: dstore #14
    //   994: goto -> 1070
    //   997: aload #7
    //   999: instanceof net/minecraft/world/entity/LivingEntity
    //   1002: ifeq -> 1029
    //   1005: aload #7
    //   1007: checkcast net/minecraft/world/entity/LivingEntity
    //   1010: astore #22
    //   1012: aload #22
    //   1014: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.JACKPOT : Lnet/minecraftforge/registries/RegistryObject;
    //   1017: invokevirtual get : ()Ljava/lang/Object;
    //   1020: checkcast net/minecraft/world/effect/MobEffect
    //   1023: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1026: ifne -> 1070
    //   1029: dload #16
    //   1031: ldc2_w 6.0
    //   1034: dcmpl
    //   1035: ifle -> 1070
    //   1038: dload #16
    //   1040: ldc2_w 12.0
    //   1043: dcmpg
    //   1044: ifge -> 1070
    //   1047: invokestatic random : ()D
    //   1050: ldc2_w 0.2
    //   1053: dcmpg
    //   1054: ifge -> 1070
    //   1057: dconst_0
    //   1058: dstore #18
    //   1060: ldc2_w 6.0
    //   1063: dstore #8
    //   1065: ldc2_w 37.0
    //   1068: dstore #14
    //   1070: aload #7
    //   1072: instanceof net/minecraft/world/entity/LivingEntity
    //   1075: ifeq -> 1102
    //   1078: aload #7
    //   1080: checkcast net/minecraft/world/entity/LivingEntity
    //   1083: astore #21
    //   1085: aload #21
    //   1087: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1090: invokevirtual get : ()Ljava/lang/Object;
    //   1093: checkcast net/minecraft/world/effect/MobEffect
    //   1096: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1099: ifne -> 1143
    //   1102: dload #16
    //   1104: ldc2_w 6.0
    //   1107: dcmpl
    //   1108: ifle -> 1143
    //   1111: dload #16
    //   1113: ldc2_w 15.0
    //   1116: dcmpg
    //   1117: ifge -> 1143
    //   1120: invokestatic random : ()D
    //   1123: ldc2_w 0.1
    //   1126: dcmpg
    //   1127: ifge -> 1143
    //   1130: dconst_1
    //   1131: dstore #18
    //   1133: ldc2_w 4.0
    //   1136: dstore #8
    //   1138: ldc2_w 50.0
    //   1141: dstore #14
    //   1143: aload_0
    //   1144: dload_1
    //   1145: dload_3
    //   1146: dload #5
    //   1148: aload #7
    //   1150: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   1153: ifeq -> 1201
    //   1156: aload #7
    //   1158: instanceof net/minecraft/world/entity/LivingEntity
    //   1161: ifeq -> 1188
    //   1164: aload #7
    //   1166: checkcast net/minecraft/world/entity/LivingEntity
    //   1169: astore #21
    //   1171: aload #21
    //   1173: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.JACKPOT : Lnet/minecraftforge/registries/RegistryObject;
    //   1176: invokevirtual get : ()Ljava/lang/Object;
    //   1179: checkcast net/minecraft/world/effect/MobEffect
    //   1182: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1185: ifne -> 1201
    //   1188: dconst_0
    //   1189: dstore #18
    //   1191: ldc2_w 20.0
    //   1194: dstore #8
    //   1196: ldc2_w 20.0
    //   1199: dstore #14
    //   1201: dload #8
    //   1203: dconst_0
    //   1204: dcmpl
    //   1205: ifle -> 1418
    //   1208: aload #7
    //   1210: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1213: ldc 'skill'
    //   1215: ldc2_w 2900.0
    //   1218: dload #8
    //   1220: dadd
    //   1221: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1224: aload #7
    //   1226: instanceof net/minecraft/world/entity/LivingEntity
    //   1229: ifeq -> 1277
    //   1232: aload #7
    //   1234: checkcast net/minecraft/world/entity/LivingEntity
    //   1237: astore #21
    //   1239: aload #21
    //   1241: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1244: invokevirtual m_5776_ : ()Z
    //   1247: ifne -> 1277
    //   1250: aload #21
    //   1252: new net/minecraft/world/effect/MobEffectInstance
    //   1255: dup
    //   1256: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1259: invokevirtual get : ()Ljava/lang/Object;
    //   1262: checkcast net/minecraft/world/effect/MobEffect
    //   1265: ldc 2147483647
    //   1267: iconst_0
    //   1268: iconst_0
    //   1269: iconst_0
    //   1270: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1273: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1276: pop
    //   1277: dload #18
    //   1279: dconst_0
    //   1280: dcmpl
    //   1281: ifle -> 1341
    //   1284: aload #7
    //   1286: instanceof net/minecraft/world/entity/LivingEntity
    //   1289: ifeq -> 1338
    //   1292: aload #7
    //   1294: checkcast net/minecraft/world/entity/LivingEntity
    //   1297: astore #21
    //   1299: aload #21
    //   1301: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1304: invokevirtual m_5776_ : ()Z
    //   1307: ifne -> 1338
    //   1310: aload #21
    //   1312: new net/minecraft/world/effect/MobEffectInstance
    //   1315: dup
    //   1316: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1319: invokevirtual get : ()Ljava/lang/Object;
    //   1322: checkcast net/minecraft/world/effect/MobEffect
    //   1325: dload #14
    //   1327: d2i
    //   1328: iconst_0
    //   1329: iconst_0
    //   1330: iconst_0
    //   1331: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1334: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1337: pop
    //   1338: goto -> 1395
    //   1341: aload #7
    //   1343: instanceof net/minecraft/world/entity/LivingEntity
    //   1346: ifeq -> 1395
    //   1349: aload #7
    //   1351: checkcast net/minecraft/world/entity/LivingEntity
    //   1354: astore #21
    //   1356: aload #21
    //   1358: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1361: invokevirtual m_5776_ : ()Z
    //   1364: ifne -> 1395
    //   1367: aload #21
    //   1369: new net/minecraft/world/effect/MobEffectInstance
    //   1372: dup
    //   1373: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1376: invokevirtual get : ()Ljava/lang/Object;
    //   1379: checkcast net/minecraft/world/effect/MobEffect
    //   1382: dload #14
    //   1384: d2i
    //   1385: iconst_0
    //   1386: iconst_0
    //   1387: iconst_0
    //   1388: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1391: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1394: pop
    //   1395: dload #8
    //   1397: ldc2_w 20.0
    //   1400: dcmpl
    //   1401: ifne -> 1438
    //   1404: aload #7
    //   1406: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1409: ldc 'flag_domain'
    //   1411: iconst_0
    //   1412: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1415: goto -> 1438
    //   1418: aload_0
    //   1419: aload #7
    //   1421: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1424: goto -> 1438
    //   1427: aload #7
    //   1429: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1432: ldc 'cnt_x'
    //   1434: dconst_0
    //   1435: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1438: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #17	-> 0
    //   #18	-> 5
    //   #19	-> 6
    //   #20	-> 9
    //   #21	-> 12
    //   #22	-> 15
    //   #23	-> 18
    //   #24	-> 21
    //   #25	-> 24
    //   #26	-> 32
    //   #27	-> 43
    //   #28	-> 75
    //   #29	-> 101
    //   #31	-> 129
    //   #32	-> 139
    //   #33	-> 165
    //   #34	-> 191
    //   #36	-> 213
    //   #37	-> 239
    //   #38	-> 265
    //   #40	-> 286
    //   #41	-> 312
    //   #42	-> 338
    //   #44	-> 359
    //   #45	-> 389
    //   #46	-> 411
    //   #47	-> 443
    //   #49	-> 460
    //   #50	-> 464
    //   #51	-> 479
    //   #52	-> 495
    //   #53	-> 506
    //   #54	-> 521
    //   #58	-> 532
    //   #59	-> 537
    //   #60	-> 548
    //   #61	-> 556
    //   #62	-> 596
    //   #63	-> 656
    //   #64	-> 708
    //   #65	-> 722
    //   #66	-> 777
    //   #67	-> 801
    //   #69	-> 812
    //   #70	-> 819
    //   #71	-> 822
    //   #72	-> 830
    //   #73	-> 875
    //   #74	-> 890
    //   #75	-> 967
    //   #76	-> 970
    //   #77	-> 975
    //   #79	-> 981
    //   #80	-> 984
    //   #81	-> 989
    //   #85	-> 997
    //   #86	-> 1029
    //   #87	-> 1057
    //   #88	-> 1060
    //   #89	-> 1065
    //   #94	-> 1070
    //   #95	-> 1130
    //   #96	-> 1133
    //   #97	-> 1138
    //   #99	-> 1143
    //   #100	-> 1188
    //   #101	-> 1191
    //   #102	-> 1196
    //   #104	-> 1201
    //   #105	-> 1208
    //   #106	-> 1224
    //   #107	-> 1250
    //   #108	-> 1277
    //   #109	-> 1284
    //   #110	-> 1310
    //   #112	-> 1341
    //   #113	-> 1367
    //   #115	-> 1395
    //   #116	-> 1404
    //   #119	-> 1418
    //   #123	-> 1427
    //   #126	-> 1438
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   90	39	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   58	71	20	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   154	11	20	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   180	33	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   228	11	20	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   254	32	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   301	11	20	_livEnt8	Lnet/minecraft/world/entity/LivingEntity;
    //   327	32	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   374	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   479	27	22	_player	Lnet/minecraft/world/entity/player/Player;
    //   521	11	23	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   464	68	21	_entity	Lnet/minecraft/world/entity/Entity;
    //   611	8	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   637	8	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   671	8	23	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   697	25	24	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   738	25	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   784	17	26	_livEnt26	Lnet/minecraft/world/entity/LivingEntity;
    //   905	8	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   931	8	23	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   845	152	21	_livEnt28	Lnet/minecraft/world/entity/LivingEntity;
    //   1012	17	22	_livEnt34	Lnet/minecraft/world/entity/LivingEntity;
    //   1085	17	21	_livEnt35	Lnet/minecraft/world/entity/LivingEntity;
    //   1171	17	21	_livEnt36	Lnet/minecraft/world/entity/LivingEntity;
    //   1239	38	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1299	39	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1356	39	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1439	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1439	1	x	D
    //   0	1439	3	y	D
    //   0	1439	5	z	D
    //   0	1439	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1430	8	rnd	D
    //   12	1427	10	lv_st	D
    //   15	1424	12	lv_df	D
    //   18	1421	14	tick	D
    //   21	1418	16	distance	D
    //   24	1415	18	level	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIHakariProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */