package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class ChangeTechniqueTestProcedure {
  public static boolean execute(LevelAccessor world, double x, double y, double z, Entity entity, double playerCT, double playerSelect) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 7
    //   5: iconst_0
    //   6: ireturn
    //   7: iconst_0
    //   8: istore #12
    //   10: iconst_0
    //   11: istore #13
    //   13: dconst_0
    //   14: dstore #14
    //   16: dconst_0
    //   17: dstore #16
    //   19: aload #7
    //   21: instanceof net/minecraft/server/level/ServerPlayer
    //   24: ifne -> 29
    //   27: iconst_0
    //   28: ireturn
    //   29: dload #8
    //   31: dstore #16
    //   33: dload #10
    //   35: dstore #14
    //   37: dload #14
    //   39: dconst_0
    //   40: dcmpl
    //   41: iflt -> 55
    //   44: dload #14
    //   46: ldc2_w 2.0
    //   49: dcmpg
    //   50: ifgt -> 55
    //   53: iconst_0
    //   54: ireturn
    //   55: aload #7
    //   57: instanceof net/minecraft/server/level/ServerPlayer
    //   60: ifeq -> 91
    //   63: aload #7
    //   65: checkcast net/minecraft/server/level/ServerPlayer
    //   68: astore #18
    //   70: aload #18
    //   72: getfield f_8941_ : Lnet/minecraft/server/level/ServerPlayerGameMode;
    //   75: invokevirtual m_9290_ : ()Lnet/minecraft/world/level/GameType;
    //   78: getstatic net/minecraft/world/level/GameType.CREATIVE : Lnet/minecraft/world/level/GameType;
    //   81: if_acmpne -> 88
    //   84: iconst_1
    //   85: goto -> 89
    //   88: iconst_0
    //   89: istore #12
    //   91: iload #12
    //   93: ifne -> 4552
    //   96: dload #14
    //   98: ldc2_w 20.0
    //   101: dcmpl
    //   102: ifne -> 200
    //   105: aload #7
    //   107: instanceof net/minecraft/server/level/ServerPlayer
    //   110: ifeq -> 165
    //   113: aload #7
    //   115: checkcast net/minecraft/server/level/ServerPlayer
    //   118: astore #18
    //   120: aload #18
    //   122: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   125: instanceof net/minecraft/server/level/ServerLevel
    //   128: ifeq -> 165
    //   131: aload #18
    //   133: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   136: aload #18
    //   138: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   141: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   144: new net/minecraft/resources/ResourceLocation
    //   147: dup
    //   148: ldc 'jujutsucraft:mastery_domain_expansion'
    //   150: invokespecial <init> : (Ljava/lang/String;)V
    //   153: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   156: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   159: invokevirtual m_8193_ : ()Z
    //   162: ifne -> 200
    //   165: aload #7
    //   167: instanceof net/minecraft/world/entity/LivingEntity
    //   170: ifeq -> 197
    //   173: aload #7
    //   175: checkcast net/minecraft/world/entity/LivingEntity
    //   178: astore #19
    //   180: aload #19
    //   182: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   185: invokevirtual get : ()Ljava/lang/Object;
    //   188: checkcast net/minecraft/world/effect/MobEffect
    //   191: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   194: ifne -> 200
    //   197: iconst_1
    //   198: istore #13
    //   200: dload #16
    //   202: ldc2_w 10.0
    //   205: dcmpg
    //   206: ifge -> 1925
    //   209: dload #16
    //   211: dconst_1
    //   212: dcmpl
    //   213: ifne -> 323
    //   216: aload #7
    //   218: instanceof net/minecraft/world/entity/LivingEntity
    //   221: ifeq -> 248
    //   224: aload #7
    //   226: checkcast net/minecraft/world/entity/LivingEntity
    //   229: astore #18
    //   231: aload #18
    //   233: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   236: invokevirtual get : ()Ljava/lang/Object;
    //   239: checkcast net/minecraft/world/effect/MobEffect
    //   242: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   245: ifne -> 4552
    //   248: dload #14
    //   250: ldc2_w 7.0
    //   253: dcmpl
    //   254: ifne -> 4552
    //   257: aload #7
    //   259: instanceof net/minecraft/server/level/ServerPlayer
    //   262: ifeq -> 317
    //   265: aload #7
    //   267: checkcast net/minecraft/server/level/ServerPlayer
    //   270: astore #19
    //   272: aload #19
    //   274: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   277: instanceof net/minecraft/server/level/ServerLevel
    //   280: ifeq -> 317
    //   283: aload #19
    //   285: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   288: aload #19
    //   290: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   293: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   296: new net/minecraft/resources/ResourceLocation
    //   299: dup
    //   300: ldc 'jujutsucraft:skill_open'
    //   302: invokespecial <init> : (Ljava/lang/String;)V
    //   305: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   308: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   311: invokevirtual m_8193_ : ()Z
    //   314: ifne -> 4552
    //   317: iconst_1
    //   318: istore #13
    //   320: goto -> 4552
    //   323: dload #16
    //   325: ldc2_w 2.0
    //   328: dcmpl
    //   329: ifne -> 545
    //   332: dload #14
    //   334: ldc2_w 5.0
    //   337: dcmpl
    //   338: ifne -> 401
    //   341: aload #7
    //   343: instanceof net/minecraft/server/level/ServerPlayer
    //   346: ifeq -> 539
    //   349: aload #7
    //   351: checkcast net/minecraft/server/level/ServerPlayer
    //   354: astore #18
    //   356: aload #18
    //   358: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   361: instanceof net/minecraft/server/level/ServerLevel
    //   364: ifeq -> 539
    //   367: aload #18
    //   369: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   372: aload #18
    //   374: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   377: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   380: new net/minecraft/resources/ResourceLocation
    //   383: dup
    //   384: ldc 'jujutsucraft:skill_infinity'
    //   386: invokespecial <init> : (Ljava/lang/String;)V
    //   389: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   392: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   395: invokevirtual m_8193_ : ()Z
    //   398: ifeq -> 539
    //   401: dload #14
    //   403: ldc2_w 7.0
    //   406: dcmpl
    //   407: ifne -> 470
    //   410: aload #7
    //   412: instanceof net/minecraft/server/level/ServerPlayer
    //   415: ifeq -> 539
    //   418: aload #7
    //   420: checkcast net/minecraft/server/level/ServerPlayer
    //   423: astore #19
    //   425: aload #19
    //   427: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   430: instanceof net/minecraft/server/level/ServerLevel
    //   433: ifeq -> 539
    //   436: aload #19
    //   438: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   441: aload #19
    //   443: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   446: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   449: new net/minecraft/resources/ResourceLocation
    //   452: dup
    //   453: ldc 'jujutsucraft:skill_cursed_technique_reversal_red'
    //   455: invokespecial <init> : (Ljava/lang/String;)V
    //   458: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   461: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   464: invokevirtual m_8193_ : ()Z
    //   467: ifeq -> 539
    //   470: dload #14
    //   472: ldc2_w 15.0
    //   475: dcmpl
    //   476: ifne -> 4552
    //   479: aload #7
    //   481: instanceof net/minecraft/server/level/ServerPlayer
    //   484: ifeq -> 539
    //   487: aload #7
    //   489: checkcast net/minecraft/server/level/ServerPlayer
    //   492: astore #20
    //   494: aload #20
    //   496: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   499: instanceof net/minecraft/server/level/ServerLevel
    //   502: ifeq -> 539
    //   505: aload #20
    //   507: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   510: aload #20
    //   512: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   515: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   518: new net/minecraft/resources/ResourceLocation
    //   521: dup
    //   522: ldc 'jujutsucraft:skill_hollow_technique_purple'
    //   524: invokespecial <init> : (Ljava/lang/String;)V
    //   527: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   530: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   533: invokevirtual m_8193_ : ()Z
    //   536: ifne -> 4552
    //   539: iconst_1
    //   540: istore #13
    //   542: goto -> 4552
    //   545: dload #16
    //   547: ldc2_w 4.0
    //   550: dcmpl
    //   551: ifne -> 836
    //   554: dload #14
    //   556: ldc2_w 5.0
    //   559: dcmpl
    //   560: ifne -> 623
    //   563: aload #7
    //   565: instanceof net/minecraft/server/level/ServerPlayer
    //   568: ifeq -> 830
    //   571: aload #7
    //   573: checkcast net/minecraft/server/level/ServerPlayer
    //   576: astore #18
    //   578: aload #18
    //   580: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   583: instanceof net/minecraft/server/level/ServerLevel
    //   586: ifeq -> 830
    //   589: aload #18
    //   591: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   594: aload #18
    //   596: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   599: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   602: new net/minecraft/resources/ResourceLocation
    //   605: dup
    //   606: ldc 'jujutsucraft:skill_disaster_flames'
    //   608: invokespecial <init> : (Ljava/lang/String;)V
    //   611: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   614: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   617: invokevirtual m_8193_ : ()Z
    //   620: ifeq -> 830
    //   623: dload #14
    //   625: ldc2_w 8.0
    //   628: dcmpl
    //   629: ifne -> 692
    //   632: aload #7
    //   634: instanceof net/minecraft/server/level/ServerPlayer
    //   637: ifeq -> 830
    //   640: aload #7
    //   642: checkcast net/minecraft/server/level/ServerPlayer
    //   645: astore #19
    //   647: aload #19
    //   649: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   652: instanceof net/minecraft/server/level/ServerLevel
    //   655: ifeq -> 830
    //   658: aload #19
    //   660: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   663: aload #19
    //   665: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   668: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   671: new net/minecraft/resources/ResourceLocation
    //   674: dup
    //   675: ldc 'jujutsucraft:skill_flame_laser'
    //   677: invokespecial <init> : (Ljava/lang/String;)V
    //   680: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   683: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   686: invokevirtual m_8193_ : ()Z
    //   689: ifeq -> 830
    //   692: dload #14
    //   694: ldc2_w 9.0
    //   697: dcmpl
    //   698: ifne -> 761
    //   701: aload #7
    //   703: instanceof net/minecraft/server/level/ServerPlayer
    //   706: ifeq -> 830
    //   709: aload #7
    //   711: checkcast net/minecraft/server/level/ServerPlayer
    //   714: astore #20
    //   716: aload #20
    //   718: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   721: instanceof net/minecraft/server/level/ServerLevel
    //   724: ifeq -> 830
    //   727: aload #20
    //   729: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   732: aload #20
    //   734: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   737: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   740: new net/minecraft/resources/ResourceLocation
    //   743: dup
    //   744: ldc 'jujutsucraft:skill_lava_waves'
    //   746: invokespecial <init> : (Ljava/lang/String;)V
    //   749: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   752: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   755: invokevirtual m_8193_ : ()Z
    //   758: ifeq -> 830
    //   761: dload #14
    //   763: ldc2_w 15.0
    //   766: dcmpl
    //   767: ifne -> 4552
    //   770: aload #7
    //   772: instanceof net/minecraft/server/level/ServerPlayer
    //   775: ifeq -> 830
    //   778: aload #7
    //   780: checkcast net/minecraft/server/level/ServerPlayer
    //   783: astore #21
    //   785: aload #21
    //   787: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   790: instanceof net/minecraft/server/level/ServerLevel
    //   793: ifeq -> 830
    //   796: aload #21
    //   798: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   801: aload #21
    //   803: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   806: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   809: new net/minecraft/resources/ResourceLocation
    //   812: dup
    //   813: ldc 'jujutsucraft:skill_maximum_meteor'
    //   815: invokespecial <init> : (Ljava/lang/String;)V
    //   818: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   821: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   824: invokevirtual m_8193_ : ()Z
    //   827: ifne -> 4552
    //   830: iconst_1
    //   831: istore #13
    //   833: goto -> 4552
    //   836: dload #16
    //   838: ldc2_w 5.0
    //   841: dcmpl
    //   842: ifne -> 1193
    //   845: dload #14
    //   847: ldc2_w 5.0
    //   850: dcmpl
    //   851: ifne -> 962
    //   854: aload #7
    //   856: instanceof net/minecraft/server/level/ServerPlayer
    //   859: ifeq -> 956
    //   862: aload #7
    //   864: checkcast net/minecraft/server/level/ServerPlayer
    //   867: astore #18
    //   869: aload #18
    //   871: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   874: instanceof net/minecraft/server/level/ServerLevel
    //   877: ifeq -> 956
    //   880: aload #18
    //   882: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   885: aload #18
    //   887: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   890: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   893: new net/minecraft/resources/ResourceLocation
    //   896: dup
    //   897: ldc 'jujutsucraft:skill_copy_cursed_speech'
    //   899: invokespecial <init> : (Ljava/lang/String;)V
    //   902: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   905: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   908: invokevirtual m_8193_ : ()Z
    //   911: ifeq -> 956
    //   914: aload #7
    //   916: instanceof net/minecraft/world/entity/player/Player
    //   919: ifeq -> 962
    //   922: aload #7
    //   924: checkcast net/minecraft/world/entity/player/Player
    //   927: astore #19
    //   929: aload #19
    //   931: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   934: new net/minecraft/world/item/ItemStack
    //   937: dup
    //   938: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.LOUDSPEAKER : Lnet/minecraftforge/registries/RegistryObject;
    //   941: invokevirtual get : ()Ljava/lang/Object;
    //   944: checkcast net/minecraft/world/level/ItemLike
    //   947: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   950: invokevirtual m_36063_ : (Lnet/minecraft/world/item/ItemStack;)Z
    //   953: ifeq -> 962
    //   956: iconst_1
    //   957: istore #13
    //   959: goto -> 1109
    //   962: dload #14
    //   964: ldc2_w 6.0
    //   967: dcmpl
    //   968: ifne -> 1037
    //   971: aload #7
    //   973: instanceof net/minecraft/server/level/ServerPlayer
    //   976: ifeq -> 1031
    //   979: aload #7
    //   981: checkcast net/minecraft/server/level/ServerPlayer
    //   984: astore #20
    //   986: aload #20
    //   988: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   991: instanceof net/minecraft/server/level/ServerLevel
    //   994: ifeq -> 1031
    //   997: aload #20
    //   999: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1002: aload #20
    //   1004: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1007: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1010: new net/minecraft/resources/ResourceLocation
    //   1013: dup
    //   1014: ldc 'jujutsucraft:skill_copy_dhruv_lakdawalla'
    //   1016: invokespecial <init> : (Ljava/lang/String;)V
    //   1019: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1022: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1025: invokevirtual m_8193_ : ()Z
    //   1028: ifne -> 1037
    //   1031: iconst_1
    //   1032: istore #13
    //   1034: goto -> 1109
    //   1037: dload #14
    //   1039: ldc2_w 7.0
    //   1042: dcmpl
    //   1043: ifne -> 1109
    //   1046: aload #7
    //   1048: instanceof net/minecraft/server/level/ServerPlayer
    //   1051: ifeq -> 1106
    //   1054: aload #7
    //   1056: checkcast net/minecraft/server/level/ServerPlayer
    //   1059: astore #21
    //   1061: aload #21
    //   1063: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1066: instanceof net/minecraft/server/level/ServerLevel
    //   1069: ifeq -> 1106
    //   1072: aload #21
    //   1074: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1077: aload #21
    //   1079: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1082: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1085: new net/minecraft/resources/ResourceLocation
    //   1088: dup
    //   1089: ldc 'jujutsucraft:skill_copy_takako_uro'
    //   1091: invokespecial <init> : (Ljava/lang/String;)V
    //   1094: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1097: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1100: invokevirtual m_8193_ : ()Z
    //   1103: ifne -> 1109
    //   1106: iconst_1
    //   1107: istore #13
    //   1109: dload #14
    //   1111: ldc2_w 15.0
    //   1114: dcmpl
    //   1115: ifeq -> 1127
    //   1118: dload #14
    //   1120: ldc2_w 19.0
    //   1123: dcmpl
    //   1124: ifne -> 4552
    //   1127: aload #7
    //   1129: instanceof net/minecraft/server/level/ServerPlayer
    //   1132: ifeq -> 1187
    //   1135: aload #7
    //   1137: checkcast net/minecraft/server/level/ServerPlayer
    //   1140: astore #18
    //   1142: aload #18
    //   1144: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1147: instanceof net/minecraft/server/level/ServerLevel
    //   1150: ifeq -> 1187
    //   1153: aload #18
    //   1155: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1158: aload #18
    //   1160: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1163: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1166: new net/minecraft/resources/ResourceLocation
    //   1169: dup
    //   1170: ldc 'jujutsucraft:skill_rika_control'
    //   1172: invokespecial <init> : (Ljava/lang/String;)V
    //   1175: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1178: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1181: invokevirtual m_8193_ : ()Z
    //   1184: ifne -> 4552
    //   1187: iconst_1
    //   1188: istore #13
    //   1190: goto -> 4552
    //   1193: dload #16
    //   1195: ldc2_w 6.0
    //   1198: dcmpl
    //   1199: ifne -> 1563
    //   1202: dload #14
    //   1204: ldc2_w 5.0
    //   1207: dcmpl
    //   1208: iflt -> 4552
    //   1211: dload #14
    //   1213: ldc2_w 20.0
    //   1216: dcmpg
    //   1217: ifge -> 4552
    //   1220: aload #7
    //   1222: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1225: dload #14
    //   1227: ldc2_w 4.0
    //   1230: dsub
    //   1231: invokestatic round : (D)J
    //   1234: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   1239: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1242: dconst_0
    //   1243: dcmpg
    //   1244: ifge -> 1250
    //   1247: iconst_1
    //   1248: istore #13
    //   1250: dload #14
    //   1252: ldc2_w 5.0
    //   1255: dcmpl
    //   1256: ifeq -> 1268
    //   1259: dload #14
    //   1261: ldc2_w 6.0
    //   1264: dcmpl
    //   1265: ifne -> 1289
    //   1268: aload #7
    //   1270: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1273: ldc 'TenShadowsTechnique3'
    //   1275: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1278: dconst_0
    //   1279: dcmpg
    //   1280: ifge -> 1365
    //   1283: iconst_1
    //   1284: istore #13
    //   1286: goto -> 1365
    //   1289: dload #14
    //   1291: ldc2_w 7.0
    //   1294: dcmpl
    //   1295: ifne -> 1365
    //   1298: aload #7
    //   1300: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1303: ldc 'TenShadowsTechnique1'
    //   1305: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1308: ldc2_w -2.0
    //   1311: dcmpl
    //   1312: ifne -> 1330
    //   1315: aload #7
    //   1317: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1320: ldc 'TenShadowsTechnique2'
    //   1322: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1325: dconst_0
    //   1326: dcmpl
    //   1327: ifge -> 1365
    //   1330: aload #7
    //   1332: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1335: ldc 'TenShadowsTechnique1'
    //   1337: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1340: dconst_0
    //   1341: dcmpl
    //   1342: iflt -> 1362
    //   1345: aload #7
    //   1347: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1350: ldc 'TenShadowsTechnique2'
    //   1352: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1355: ldc2_w -2.0
    //   1358: dcmpl
    //   1359: ifeq -> 1365
    //   1362: iconst_1
    //   1363: istore #13
    //   1365: dload #14
    //   1367: ldc2_w 8.0
    //   1370: dcmpl
    //   1371: ifeq -> 1401
    //   1374: dload #14
    //   1376: ldc2_w 9.0
    //   1379: dcmpl
    //   1380: ifeq -> 1401
    //   1383: dload #14
    //   1385: ldc2_w 13.0
    //   1388: dcmpl
    //   1389: ifeq -> 1401
    //   1392: dload #14
    //   1394: ldc2_w 15.0
    //   1397: dcmpl
    //   1398: ifne -> 1422
    //   1401: aload #7
    //   1403: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1406: ldc 'TenShadowsTechnique13'
    //   1408: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1411: dconst_0
    //   1412: dcmpg
    //   1413: ifge -> 4552
    //   1416: iconst_1
    //   1417: istore #13
    //   1419: goto -> 4552
    //   1422: dload #14
    //   1424: ldc2_w 17.0
    //   1427: dcmpl
    //   1428: ifne -> 4552
    //   1431: aload #7
    //   1433: instanceof net/minecraft/server/level/ServerPlayer
    //   1436: ifeq -> 1557
    //   1439: aload #7
    //   1441: checkcast net/minecraft/server/level/ServerPlayer
    //   1444: astore #18
    //   1446: aload #18
    //   1448: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1451: instanceof net/minecraft/server/level/ServerLevel
    //   1454: ifeq -> 1557
    //   1457: aload #18
    //   1459: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1462: aload #18
    //   1464: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1467: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1470: new net/minecraft/resources/ResourceLocation
    //   1473: dup
    //   1474: ldc 'jujutsucraft:skill_nue'
    //   1476: invokespecial <init> : (Ljava/lang/String;)V
    //   1479: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1482: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1485: invokevirtual m_8193_ : ()Z
    //   1488: ifeq -> 1557
    //   1491: aload #7
    //   1493: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1496: ldc 'TenShadowsTechnique4'
    //   1498: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1501: dconst_0
    //   1502: dcmpl
    //   1503: iflt -> 1557
    //   1506: aload #7
    //   1508: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1511: ldc 'TenShadowsTechnique5'
    //   1513: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1516: ldc2_w -2.0
    //   1519: dcmpg
    //   1520: ifgt -> 1557
    //   1523: aload #7
    //   1525: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1528: ldc 'TenShadowsTechnique9'
    //   1530: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1533: ldc2_w -2.0
    //   1536: dcmpg
    //   1537: ifgt -> 1557
    //   1540: aload #7
    //   1542: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1545: ldc 'TenShadowsTechnique11'
    //   1547: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1550: ldc2_w -2.0
    //   1553: dcmpg
    //   1554: ifle -> 4552
    //   1557: iconst_1
    //   1558: istore #13
    //   1560: goto -> 4552
    //   1563: dload #16
    //   1565: ldc2_w 7.0
    //   1568: dcmpl
    //   1569: ifne -> 1619
    //   1572: dload #14
    //   1574: ldc2_w 10.0
    //   1577: dcmpl
    //   1578: ifne -> 1616
    //   1581: aload #7
    //   1583: instanceof net/minecraft/world/entity/LivingEntity
    //   1586: ifeq -> 1616
    //   1589: aload #7
    //   1591: checkcast net/minecraft/world/entity/LivingEntity
    //   1594: astore #18
    //   1596: aload #18
    //   1598: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   1601: invokevirtual get : ()Ljava/lang/Object;
    //   1604: checkcast net/minecraft/world/effect/MobEffect
    //   1607: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1610: ifeq -> 1616
    //   1613: iconst_1
    //   1614: istore #13
    //   1616: goto -> 4552
    //   1619: dload #16
    //   1621: ldc2_w 8.0
    //   1624: dcmpl
    //   1625: ifne -> 1772
    //   1628: dload #14
    //   1630: ldc2_w 9.0
    //   1633: dcmpl
    //   1634: ifne -> 1697
    //   1637: aload #7
    //   1639: instanceof net/minecraft/server/level/ServerPlayer
    //   1642: ifeq -> 1766
    //   1645: aload #7
    //   1647: checkcast net/minecraft/server/level/ServerPlayer
    //   1650: astore #18
    //   1652: aload #18
    //   1654: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1657: instanceof net/minecraft/server/level/ServerLevel
    //   1660: ifeq -> 1766
    //   1663: aload #18
    //   1665: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1668: aload #18
    //   1670: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1673: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1676: new net/minecraft/resources/ResourceLocation
    //   1679: dup
    //   1680: ldc 'jujutsucraft:skill_death_swarm'
    //   1682: invokespecial <init> : (Ljava/lang/String;)V
    //   1685: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1688: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1691: invokevirtual m_8193_ : ()Z
    //   1694: ifeq -> 1766
    //   1697: dload #14
    //   1699: ldc2_w 10.0
    //   1702: dcmpl
    //   1703: ifne -> 4552
    //   1706: aload #7
    //   1708: instanceof net/minecraft/server/level/ServerPlayer
    //   1711: ifeq -> 1766
    //   1714: aload #7
    //   1716: checkcast net/minecraft/server/level/ServerPlayer
    //   1719: astore #19
    //   1721: aload #19
    //   1723: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1726: instanceof net/minecraft/server/level/ServerLevel
    //   1729: ifeq -> 1766
    //   1732: aload #19
    //   1734: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1737: aload #19
    //   1739: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1742: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1745: new net/minecraft/resources/ResourceLocation
    //   1748: dup
    //   1749: ldc 'jujutsucraft:skill_bathynomus_giganteus'
    //   1751: invokespecial <init> : (Ljava/lang/String;)V
    //   1754: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1757: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1760: invokevirtual m_8193_ : ()Z
    //   1763: ifne -> 4552
    //   1766: iconst_1
    //   1767: istore #13
    //   1769: goto -> 4552
    //   1772: dload #16
    //   1774: ldc2_w 9.0
    //   1777: dcmpl
    //   1778: ifne -> 4552
    //   1781: dload #14
    //   1783: ldc2_w 5.0
    //   1786: dcmpl
    //   1787: ifne -> 1850
    //   1790: aload #7
    //   1792: instanceof net/minecraft/server/level/ServerPlayer
    //   1795: ifeq -> 1919
    //   1798: aload #7
    //   1800: checkcast net/minecraft/server/level/ServerPlayer
    //   1803: astore #18
    //   1805: aload #18
    //   1807: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1810: instanceof net/minecraft/server/level/ServerLevel
    //   1813: ifeq -> 1919
    //   1816: aload #18
    //   1818: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1821: aload #18
    //   1823: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1826: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1829: new net/minecraft/resources/ResourceLocation
    //   1832: dup
    //   1833: ldc 'jujutsucraft:skill_garuda_soccer'
    //   1835: invokespecial <init> : (Ljava/lang/String;)V
    //   1838: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1841: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1844: invokevirtual m_8193_ : ()Z
    //   1847: ifeq -> 1919
    //   1850: dload #14
    //   1852: ldc2_w 6.0
    //   1855: dcmpl
    //   1856: ifne -> 4552
    //   1859: aload #7
    //   1861: instanceof net/minecraft/server/level/ServerPlayer
    //   1864: ifeq -> 1919
    //   1867: aload #7
    //   1869: checkcast net/minecraft/server/level/ServerPlayer
    //   1872: astore #19
    //   1874: aload #19
    //   1876: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1879: instanceof net/minecraft/server/level/ServerLevel
    //   1882: ifeq -> 1919
    //   1885: aload #19
    //   1887: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1890: aload #19
    //   1892: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1895: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1898: new net/minecraft/resources/ResourceLocation
    //   1901: dup
    //   1902: ldc 'jujutsucraft:skill_garuda'
    //   1904: invokespecial <init> : (Ljava/lang/String;)V
    //   1907: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1910: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1913: invokevirtual m_8193_ : ()Z
    //   1916: ifne -> 4552
    //   1919: iconst_1
    //   1920: istore #13
    //   1922: goto -> 4552
    //   1925: dload #16
    //   1927: ldc2_w 20.0
    //   1930: dcmpg
    //   1931: ifge -> 3403
    //   1934: dload #16
    //   1936: ldc2_w 10.0
    //   1939: dcmpl
    //   1940: ifne -> 2455
    //   1943: dload #14
    //   1945: ldc2_w 6.0
    //   1948: dcmpl
    //   1949: ifne -> 2018
    //   1952: aload #7
    //   1954: instanceof net/minecraft/server/level/ServerPlayer
    //   1957: ifeq -> 2012
    //   1960: aload #7
    //   1962: checkcast net/minecraft/server/level/ServerPlayer
    //   1965: astore #18
    //   1967: aload #18
    //   1969: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1972: instanceof net/minecraft/server/level/ServerLevel
    //   1975: ifeq -> 2012
    //   1978: aload #18
    //   1980: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1983: aload #18
    //   1985: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1988: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1991: new net/minecraft/resources/ResourceLocation
    //   1994: dup
    //   1995: ldc 'jujutsucraft:skill_convergence'
    //   1997: invokespecial <init> : (Ljava/lang/String;)V
    //   2000: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2003: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2006: invokevirtual m_8193_ : ()Z
    //   2009: ifne -> 2018
    //   2012: iconst_1
    //   2013: istore #13
    //   2015: goto -> 2390
    //   2018: dload #14
    //   2020: ldc2_w 7.0
    //   2023: dcmpl
    //   2024: ifne -> 2093
    //   2027: aload #7
    //   2029: instanceof net/minecraft/server/level/ServerPlayer
    //   2032: ifeq -> 2087
    //   2035: aload #7
    //   2037: checkcast net/minecraft/server/level/ServerPlayer
    //   2040: astore #19
    //   2042: aload #19
    //   2044: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2047: instanceof net/minecraft/server/level/ServerLevel
    //   2050: ifeq -> 2087
    //   2053: aload #19
    //   2055: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2058: aload #19
    //   2060: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2063: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2066: new net/minecraft/resources/ResourceLocation
    //   2069: dup
    //   2070: ldc 'jujutsucraft:skill_piercing_blood'
    //   2072: invokespecial <init> : (Ljava/lang/String;)V
    //   2075: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2078: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2081: invokevirtual m_8193_ : ()Z
    //   2084: ifne -> 2093
    //   2087: iconst_1
    //   2088: istore #13
    //   2090: goto -> 2390
    //   2093: dload #14
    //   2095: ldc2_w 8.0
    //   2098: dcmpl
    //   2099: ifne -> 2168
    //   2102: aload #7
    //   2104: instanceof net/minecraft/server/level/ServerPlayer
    //   2107: ifeq -> 2162
    //   2110: aload #7
    //   2112: checkcast net/minecraft/server/level/ServerPlayer
    //   2115: astore #20
    //   2117: aload #20
    //   2119: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2122: instanceof net/minecraft/server/level/ServerLevel
    //   2125: ifeq -> 2162
    //   2128: aload #20
    //   2130: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2133: aload #20
    //   2135: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2138: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2141: new net/minecraft/resources/ResourceLocation
    //   2144: dup
    //   2145: ldc 'jujutsucraft:skill_supernova'
    //   2147: invokespecial <init> : (Ljava/lang/String;)V
    //   2150: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2153: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2156: invokevirtual m_8193_ : ()Z
    //   2159: ifne -> 2168
    //   2162: iconst_1
    //   2163: istore #13
    //   2165: goto -> 2390
    //   2168: dload #14
    //   2170: ldc2_w 9.0
    //   2173: dcmpl
    //   2174: ifne -> 2243
    //   2177: aload #7
    //   2179: instanceof net/minecraft/server/level/ServerPlayer
    //   2182: ifeq -> 2237
    //   2185: aload #7
    //   2187: checkcast net/minecraft/server/level/ServerPlayer
    //   2190: astore #21
    //   2192: aload #21
    //   2194: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2197: instanceof net/minecraft/server/level/ServerLevel
    //   2200: ifeq -> 2237
    //   2203: aload #21
    //   2205: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2208: aload #21
    //   2210: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2213: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2216: new net/minecraft/resources/ResourceLocation
    //   2219: dup
    //   2220: ldc 'jujutsucraft:skill_flowing_red_scale'
    //   2222: invokespecial <init> : (Ljava/lang/String;)V
    //   2225: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2228: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2231: invokevirtual m_8193_ : ()Z
    //   2234: ifne -> 2243
    //   2237: iconst_1
    //   2238: istore #13
    //   2240: goto -> 2390
    //   2243: dload #14
    //   2245: ldc2_w 16.0
    //   2248: dcmpl
    //   2249: ifne -> 2318
    //   2252: aload #7
    //   2254: instanceof net/minecraft/server/level/ServerPlayer
    //   2257: ifeq -> 2312
    //   2260: aload #7
    //   2262: checkcast net/minecraft/server/level/ServerPlayer
    //   2265: astore #22
    //   2267: aload #22
    //   2269: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2272: instanceof net/minecraft/server/level/ServerLevel
    //   2275: ifeq -> 2312
    //   2278: aload #22
    //   2280: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2283: aload #22
    //   2285: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2288: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2291: new net/minecraft/resources/ResourceLocation
    //   2294: dup
    //   2295: ldc 'jujutsucraft:skill_blood_wave'
    //   2297: invokespecial <init> : (Ljava/lang/String;)V
    //   2300: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2303: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2306: invokevirtual m_8193_ : ()Z
    //   2309: ifne -> 2318
    //   2312: iconst_1
    //   2313: istore #13
    //   2315: goto -> 2390
    //   2318: dload #14
    //   2320: ldc2_w 18.0
    //   2323: dcmpl
    //   2324: ifne -> 2390
    //   2327: aload #7
    //   2329: instanceof net/minecraft/server/level/ServerPlayer
    //   2332: ifeq -> 2387
    //   2335: aload #7
    //   2337: checkcast net/minecraft/server/level/ServerPlayer
    //   2340: astore #23
    //   2342: aload #23
    //   2344: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2347: instanceof net/minecraft/server/level/ServerLevel
    //   2350: ifeq -> 2387
    //   2353: aload #23
    //   2355: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2358: aload #23
    //   2360: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2363: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2366: new net/minecraft/resources/ResourceLocation
    //   2369: dup
    //   2370: ldc 'jujutsucraft:battle_eso'
    //   2372: invokespecial <init> : (Ljava/lang/String;)V
    //   2375: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2378: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2381: invokevirtual m_8193_ : ()Z
    //   2384: ifne -> 2390
    //   2387: iconst_1
    //   2388: istore #13
    //   2390: aload #7
    //   2392: instanceof net/minecraft/world/entity/LivingEntity
    //   2395: ifeq -> 2452
    //   2398: aload #7
    //   2400: checkcast net/minecraft/world/entity/LivingEntity
    //   2403: astore #18
    //   2405: aload #18
    //   2407: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD : Lnet/minecraftforge/registries/RegistryObject;
    //   2410: invokevirtual get : ()Ljava/lang/Object;
    //   2413: checkcast net/minecraft/world/effect/MobEffect
    //   2416: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2419: ifeq -> 2452
    //   2422: dload #14
    //   2424: ldc2_w 9.0
    //   2427: dcmpl
    //   2428: ifeq -> 2452
    //   2431: dload #14
    //   2433: ldc2_w 5.0
    //   2436: dcmpl
    //   2437: iflt -> 2452
    //   2440: dload #14
    //   2442: ldc2_w 20.0
    //   2445: dcmpg
    //   2446: ifge -> 2452
    //   2449: iconst_1
    //   2450: istore #13
    //   2452: goto -> 4552
    //   2455: dload #16
    //   2457: ldc2_w 11.0
    //   2460: dcmpl
    //   2461: ifne -> 2540
    //   2464: dload #14
    //   2466: ldc2_w 5.0
    //   2469: dcmpl
    //   2470: ifne -> 4552
    //   2473: aload #7
    //   2475: instanceof net/minecraft/server/level/ServerPlayer
    //   2478: ifeq -> 2534
    //   2481: aload #7
    //   2483: checkcast net/minecraft/server/level/ServerPlayer
    //   2486: astore #18
    //   2488: aload #18
    //   2490: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2493: instanceof net/minecraft/server/level/ServerLevel
    //   2496: ifeq -> 2534
    //   2499: aload #18
    //   2501: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2504: aload #18
    //   2506: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2509: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2512: new net/minecraft/resources/ResourceLocation
    //   2515: dup
    //   2516: ldc_w 'jujutsucraft:skill_bird_strike'
    //   2519: invokespecial <init> : (Ljava/lang/String;)V
    //   2522: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2525: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2528: invokevirtual m_8193_ : ()Z
    //   2531: ifne -> 4552
    //   2534: iconst_1
    //   2535: istore #13
    //   2537: goto -> 4552
    //   2540: dload #16
    //   2542: ldc2_w 13.0
    //   2545: dcmpl
    //   2546: ifne -> 2625
    //   2549: dload #14
    //   2551: ldc2_w 10.0
    //   2554: dcmpl
    //   2555: ifne -> 4552
    //   2558: aload #7
    //   2560: instanceof net/minecraft/server/level/ServerPlayer
    //   2563: ifeq -> 2619
    //   2566: aload #7
    //   2568: checkcast net/minecraft/server/level/ServerPlayer
    //   2571: astore #18
    //   2573: aload #18
    //   2575: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2578: instanceof net/minecraft/server/level/ServerLevel
    //   2581: ifeq -> 2619
    //   2584: aload #18
    //   2586: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2589: aload #18
    //   2591: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2594: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2597: new net/minecraft/resources/ResourceLocation
    //   2600: dup
    //   2601: ldc_w 'jujutsucraft:skill_collapse'
    //   2604: invokespecial <init> : (Ljava/lang/String;)V
    //   2607: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2610: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2613: invokevirtual m_8193_ : ()Z
    //   2616: ifne -> 4552
    //   2619: iconst_1
    //   2620: istore #13
    //   2622: goto -> 4552
    //   2625: dload #16
    //   2627: ldc2_w 14.0
    //   2630: dcmpl
    //   2631: ifne -> 2710
    //   2634: dload #14
    //   2636: ldc2_w 10.0
    //   2639: dcmpl
    //   2640: ifne -> 4552
    //   2643: aload #7
    //   2645: instanceof net/minecraft/server/level/ServerPlayer
    //   2648: ifeq -> 2704
    //   2651: aload #7
    //   2653: checkcast net/minecraft/server/level/ServerPlayer
    //   2656: astore #18
    //   2658: aload #18
    //   2660: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2663: instanceof net/minecraft/server/level/ServerLevel
    //   2666: ifeq -> 2704
    //   2669: aload #18
    //   2671: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2674: aload #18
    //   2676: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2679: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2682: new net/minecraft/resources/ResourceLocation
    //   2685: dup
    //   2686: ldc_w 'jujutsucraft:skill_huge_roots'
    //   2689: invokespecial <init> : (Ljava/lang/String;)V
    //   2692: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2695: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2698: invokevirtual m_8193_ : ()Z
    //   2701: ifne -> 4552
    //   2704: iconst_1
    //   2705: istore #13
    //   2707: goto -> 4552
    //   2710: dload #16
    //   2712: ldc2_w 15.0
    //   2715: dcmpl
    //   2716: ifne -> 3057
    //   2719: dload #14
    //   2721: ldc2_w 8.0
    //   2724: dcmpl
    //   2725: ifeq -> 2746
    //   2728: dload #14
    //   2730: ldc2_w 9.0
    //   2733: dcmpl
    //   2734: ifeq -> 2746
    //   2737: dload #14
    //   2739: ldc2_w 10.0
    //   2742: dcmpl
    //   2743: ifne -> 2813
    //   2746: aload #7
    //   2748: instanceof net/minecraft/server/level/ServerPlayer
    //   2751: ifeq -> 2807
    //   2754: aload #7
    //   2756: checkcast net/minecraft/server/level/ServerPlayer
    //   2759: astore #18
    //   2761: aload #18
    //   2763: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2766: instanceof net/minecraft/server/level/ServerLevel
    //   2769: ifeq -> 2807
    //   2772: aload #18
    //   2774: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2777: aload #18
    //   2779: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2782: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2785: new net/minecraft/resources/ResourceLocation
    //   2788: dup
    //   2789: ldc_w 'jujutsucraft:skill_soul_multiplicity'
    //   2792: invokespecial <init> : (Ljava/lang/String;)V
    //   2795: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2798: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2801: invokevirtual m_8193_ : ()Z
    //   2804: ifne -> 2813
    //   2807: iconst_1
    //   2808: istore #13
    //   2810: goto -> 2962
    //   2813: dload #14
    //   2815: ldc2_w 10.0
    //   2818: dcmpl
    //   2819: ifne -> 2889
    //   2822: aload #7
    //   2824: instanceof net/minecraft/server/level/ServerPlayer
    //   2827: ifeq -> 2883
    //   2830: aload #7
    //   2832: checkcast net/minecraft/server/level/ServerPlayer
    //   2835: astore #19
    //   2837: aload #19
    //   2839: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2842: instanceof net/minecraft/server/level/ServerLevel
    //   2845: ifeq -> 2883
    //   2848: aload #19
    //   2850: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2853: aload #19
    //   2855: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2858: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2861: new net/minecraft/resources/ResourceLocation
    //   2864: dup
    //   2865: ldc_w 'jujutsucraft:skill_polymorphic_soul_isomer'
    //   2868: invokespecial <init> : (Ljava/lang/String;)V
    //   2871: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2874: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2877: invokevirtual m_8193_ : ()Z
    //   2880: ifne -> 2889
    //   2883: iconst_1
    //   2884: istore #13
    //   2886: goto -> 2962
    //   2889: dload #14
    //   2891: ldc2_w 15.0
    //   2894: dcmpl
    //   2895: ifne -> 2962
    //   2898: aload #7
    //   2900: instanceof net/minecraft/server/level/ServerPlayer
    //   2903: ifeq -> 2959
    //   2906: aload #7
    //   2908: checkcast net/minecraft/server/level/ServerPlayer
    //   2911: astore #20
    //   2913: aload #20
    //   2915: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2918: instanceof net/minecraft/server/level/ServerLevel
    //   2921: ifeq -> 2959
    //   2924: aload #20
    //   2926: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2929: aload #20
    //   2931: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2934: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2937: new net/minecraft/resources/ResourceLocation
    //   2940: dup
    //   2941: ldc_w 'jujutsucraft:skill_instant_spirit_bodyof_distorted_killing'
    //   2944: invokespecial <init> : (Ljava/lang/String;)V
    //   2947: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2950: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2953: invokevirtual m_8193_ : ()Z
    //   2956: ifne -> 2962
    //   2959: iconst_1
    //   2960: istore #13
    //   2962: aload #7
    //   2964: instanceof net/minecraft/world/entity/LivingEntity
    //   2967: ifeq -> 3015
    //   2970: aload #7
    //   2972: checkcast net/minecraft/world/entity/LivingEntity
    //   2975: astore #18
    //   2977: aload #18
    //   2979: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   2982: invokevirtual get : ()Ljava/lang/Object;
    //   2985: checkcast net/minecraft/world/effect/MobEffect
    //   2988: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2991: ifeq -> 3015
    //   2994: dload #14
    //   2996: ldc2_w 6.0
    //   2999: dcmpl
    //   3000: iflt -> 4552
    //   3003: dload #14
    //   3005: ldc2_w 15.0
    //   3008: dcmpg
    //   3009: ifgt -> 4552
    //   3012: goto -> 3051
    //   3015: dload #14
    //   3017: ldc2_w 3.0
    //   3020: dcmpl
    //   3021: iflt -> 3033
    //   3024: dload #14
    //   3026: ldc2_w 4.0
    //   3029: dcmpg
    //   3030: ifle -> 3051
    //   3033: dload #14
    //   3035: ldc2_w 16.0
    //   3038: dcmpl
    //   3039: iflt -> 4552
    //   3042: dload #14
    //   3044: ldc2_w 19.0
    //   3047: dcmpg
    //   3048: ifgt -> 4552
    //   3051: iconst_1
    //   3052: istore #13
    //   3054: goto -> 4552
    //   3057: dload #16
    //   3059: ldc2_w 17.0
    //   3062: dcmpl
    //   3063: ifne -> 3157
    //   3066: dload #14
    //   3068: ldc2_w 10.0
    //   3071: dcmpl
    //   3072: ifne -> 3110
    //   3075: aload #7
    //   3077: instanceof net/minecraft/world/entity/LivingEntity
    //   3080: ifeq -> 3107
    //   3083: aload #7
    //   3085: checkcast net/minecraft/world/entity/LivingEntity
    //   3088: astore #18
    //   3090: aload #18
    //   3092: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   3095: invokevirtual get : ()Ljava/lang/Object;
    //   3098: checkcast net/minecraft/world/effect/MobEffect
    //   3101: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3104: ifne -> 3110
    //   3107: iconst_1
    //   3108: istore #13
    //   3110: dload #14
    //   3112: ldc2_w 15.0
    //   3115: dcmpl
    //   3116: ifne -> 3154
    //   3119: aload #7
    //   3121: instanceof net/minecraft/world/entity/LivingEntity
    //   3124: ifeq -> 3154
    //   3127: aload #7
    //   3129: checkcast net/minecraft/world/entity/LivingEntity
    //   3132: astore #18
    //   3134: aload #18
    //   3136: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   3139: invokevirtual get : ()Ljava/lang/Object;
    //   3142: checkcast net/minecraft/world/effect/MobEffect
    //   3145: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3148: ifeq -> 3154
    //   3151: iconst_1
    //   3152: istore #13
    //   3154: goto -> 4552
    //   3157: dload #16
    //   3159: ldc2_w 18.0
    //   3162: dcmpl
    //   3163: ifne -> 3318
    //   3166: dload #14
    //   3168: ldc2_w 5.0
    //   3171: dcmpl
    //   3172: ifne -> 3242
    //   3175: aload #7
    //   3177: instanceof net/minecraft/server/level/ServerPlayer
    //   3180: ifeq -> 3236
    //   3183: aload #7
    //   3185: checkcast net/minecraft/server/level/ServerPlayer
    //   3188: astore #18
    //   3190: aload #18
    //   3192: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3195: instanceof net/minecraft/server/level/ServerLevel
    //   3198: ifeq -> 3236
    //   3201: aload #18
    //   3203: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   3206: aload #18
    //   3208: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   3211: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   3214: new net/minecraft/resources/ResourceLocation
    //   3217: dup
    //   3218: ldc_w 'jujutsucraft:reverse_cursed_technique_1'
    //   3221: invokespecial <init> : (Ljava/lang/String;)V
    //   3224: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   3227: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   3230: invokevirtual m_8193_ : ()Z
    //   3233: ifne -> 3242
    //   3236: iconst_1
    //   3237: istore #13
    //   3239: goto -> 4552
    //   3242: dload #14
    //   3244: ldc2_w 15.0
    //   3247: dcmpl
    //   3248: ifne -> 4552
    //   3251: aload #7
    //   3253: instanceof net/minecraft/server/level/ServerPlayer
    //   3256: ifeq -> 3312
    //   3259: aload #7
    //   3261: checkcast net/minecraft/server/level/ServerPlayer
    //   3264: astore #19
    //   3266: aload #19
    //   3268: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3271: instanceof net/minecraft/server/level/ServerLevel
    //   3274: ifeq -> 3312
    //   3277: aload #19
    //   3279: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   3282: aload #19
    //   3284: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   3287: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   3290: new net/minecraft/resources/ResourceLocation
    //   3293: dup
    //   3294: ldc_w 'jujutsucraft:skill_maximum_uzumaki'
    //   3297: invokespecial <init> : (Ljava/lang/String;)V
    //   3300: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   3303: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   3306: invokevirtual m_8193_ : ()Z
    //   3309: ifne -> 4552
    //   3312: iconst_1
    //   3313: istore #13
    //   3315: goto -> 4552
    //   3318: dload #16
    //   3320: ldc2_w 19.0
    //   3323: dcmpl
    //   3324: ifne -> 4552
    //   3327: dload #14
    //   3329: ldc2_w 10.0
    //   3332: dcmpl
    //   3333: ifne -> 4552
    //   3336: aload #7
    //   3338: instanceof net/minecraft/server/level/ServerPlayer
    //   3341: ifeq -> 3397
    //   3344: aload #7
    //   3346: checkcast net/minecraft/server/level/ServerPlayer
    //   3349: astore #18
    //   3351: aload #18
    //   3353: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3356: instanceof net/minecraft/server/level/ServerLevel
    //   3359: ifeq -> 3397
    //   3362: aload #18
    //   3364: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   3367: aload #18
    //   3369: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   3372: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   3375: new net/minecraft/resources/ResourceLocation
    //   3378: dup
    //   3379: ldc_w 'jujutsucraft:skill_explodethe_air'
    //   3382: invokespecial <init> : (Ljava/lang/String;)V
    //   3385: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   3388: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   3391: invokevirtual m_8193_ : ()Z
    //   3394: ifne -> 4552
    //   3397: iconst_1
    //   3398: istore #13
    //   3400: goto -> 4552
    //   3403: dload #16
    //   3405: ldc2_w 30.0
    //   3408: dcmpg
    //   3409: ifge -> 4052
    //   3412: dload #16
    //   3414: ldc2_w 20.0
    //   3417: dcmpl
    //   3418: ifne -> 3468
    //   3421: dload #14
    //   3423: ldc2_w 15.0
    //   3426: dcmpl
    //   3427: ifne -> 3465
    //   3430: aload #7
    //   3432: instanceof net/minecraft/world/entity/LivingEntity
    //   3435: ifeq -> 3465
    //   3438: aload #7
    //   3440: checkcast net/minecraft/world/entity/LivingEntity
    //   3443: astore #18
    //   3445: aload #18
    //   3447: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   3450: invokevirtual get : ()Ljava/lang/Object;
    //   3453: checkcast net/minecraft/world/effect/MobEffect
    //   3456: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3459: ifeq -> 3465
    //   3462: iconst_1
    //   3463: istore #13
    //   3465: goto -> 4552
    //   3468: dload #16
    //   3470: ldc2_w 21.0
    //   3473: dcmpl
    //   3474: ifne -> 3891
    //   3477: dload #14
    //   3479: ldc2_w 5.0
    //   3482: dcmpl
    //   3483: ifne -> 3553
    //   3486: aload #7
    //   3488: instanceof net/minecraft/server/level/ServerPlayer
    //   3491: ifeq -> 3547
    //   3494: aload #7
    //   3496: checkcast net/minecraft/server/level/ServerPlayer
    //   3499: astore #18
    //   3501: aload #18
    //   3503: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3506: instanceof net/minecraft/server/level/ServerLevel
    //   3509: ifeq -> 3547
    //   3512: aload #18
    //   3514: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   3517: aload #18
    //   3519: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   3522: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   3525: new net/minecraft/resources/ResourceLocation
    //   3528: dup
    //   3529: ldc_w 'jujutsucraft:skill_divergent_fist'
    //   3532: invokespecial <init> : (Ljava/lang/String;)V
    //   3535: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   3538: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   3541: invokevirtual m_8193_ : ()Z
    //   3544: ifne -> 3553
    //   3547: iconst_1
    //   3548: istore #13
    //   3550: goto -> 4552
    //   3553: dload #14
    //   3555: ldc2_w 8.0
    //   3558: dcmpl
    //   3559: ifne -> 3629
    //   3562: aload #7
    //   3564: instanceof net/minecraft/server/level/ServerPlayer
    //   3567: ifeq -> 3623
    //   3570: aload #7
    //   3572: checkcast net/minecraft/server/level/ServerPlayer
    //   3575: astore #19
    //   3577: aload #19
    //   3579: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3582: instanceof net/minecraft/server/level/ServerLevel
    //   3585: ifeq -> 3623
    //   3588: aload #19
    //   3590: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   3593: aload #19
    //   3595: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   3598: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   3601: new net/minecraft/resources/ResourceLocation
    //   3604: dup
    //   3605: ldc_w 'jujutsucraft:skill_dismantle_itadori'
    //   3608: invokespecial <init> : (Ljava/lang/String;)V
    //   3611: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   3614: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   3617: invokevirtual m_8193_ : ()Z
    //   3620: ifne -> 3629
    //   3623: iconst_1
    //   3624: istore #13
    //   3626: goto -> 4552
    //   3629: dload #14
    //   3631: ldc2_w 13.0
    //   3634: dcmpl
    //   3635: ifne -> 3722
    //   3638: aload #7
    //   3640: instanceof net/minecraft/server/level/ServerPlayer
    //   3643: ifeq -> 3716
    //   3646: aload #7
    //   3648: checkcast net/minecraft/server/level/ServerPlayer
    //   3651: astore #20
    //   3653: aload #20
    //   3655: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3658: instanceof net/minecraft/server/level/ServerLevel
    //   3661: ifeq -> 3716
    //   3664: aload #20
    //   3666: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   3669: aload #20
    //   3671: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   3674: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   3677: new net/minecraft/resources/ResourceLocation
    //   3680: dup
    //   3681: ldc_w 'jujutsucraft:skill_piercing_blood_itadori'
    //   3684: invokespecial <init> : (Ljava/lang/String;)V
    //   3687: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   3690: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   3693: invokevirtual m_8193_ : ()Z
    //   3696: ifeq -> 3716
    //   3699: aload #7
    //   3701: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/item/ItemStack;
    //   3704: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3707: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DEATH_PAINTING : Lnet/minecraftforge/registries/RegistryObject;
    //   3710: invokevirtual get : ()Ljava/lang/Object;
    //   3713: if_acmpeq -> 3722
    //   3716: iconst_1
    //   3717: istore #13
    //   3719: goto -> 4552
    //   3722: dload #14
    //   3724: ldc2_w 14.0
    //   3727: dcmpl
    //   3728: ifne -> 3815
    //   3731: aload #7
    //   3733: instanceof net/minecraft/server/level/ServerPlayer
    //   3736: ifeq -> 3809
    //   3739: aload #7
    //   3741: checkcast net/minecraft/server/level/ServerPlayer
    //   3744: astore #21
    //   3746: aload #21
    //   3748: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3751: instanceof net/minecraft/server/level/ServerLevel
    //   3754: ifeq -> 3809
    //   3757: aload #21
    //   3759: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   3762: aload #21
    //   3764: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   3767: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   3770: new net/minecraft/resources/ResourceLocation
    //   3773: dup
    //   3774: ldc_w 'jujutsucraft:skill_supernova_itadori'
    //   3777: invokespecial <init> : (Ljava/lang/String;)V
    //   3780: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   3783: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   3786: invokevirtual m_8193_ : ()Z
    //   3789: ifeq -> 3809
    //   3792: aload #7
    //   3794: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/item/ItemStack;
    //   3797: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3800: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DEATH_PAINTING : Lnet/minecraftforge/registries/RegistryObject;
    //   3803: invokevirtual get : ()Ljava/lang/Object;
    //   3806: if_acmpeq -> 3815
    //   3809: iconst_1
    //   3810: istore #13
    //   3812: goto -> 4552
    //   3815: dload #14
    //   3817: ldc2_w 18.0
    //   3820: dcmpl
    //   3821: ifne -> 4552
    //   3824: aload #7
    //   3826: instanceof net/minecraft/server/level/ServerPlayer
    //   3829: ifeq -> 3885
    //   3832: aload #7
    //   3834: checkcast net/minecraft/server/level/ServerPlayer
    //   3837: astore #22
    //   3839: aload #22
    //   3841: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3844: instanceof net/minecraft/server/level/ServerLevel
    //   3847: ifeq -> 3885
    //   3850: aload #22
    //   3852: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   3855: aload #22
    //   3857: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   3860: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   3863: new net/minecraft/resources/ResourceLocation
    //   3866: dup
    //   3867: ldc_w 'jujutsucraft:skill_deep_concentration'
    //   3870: invokespecial <init> : (Ljava/lang/String;)V
    //   3873: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   3876: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   3879: invokevirtual m_8193_ : ()Z
    //   3882: ifne -> 4552
    //   3885: iconst_1
    //   3886: istore #13
    //   3888: goto -> 4552
    //   3891: dload #16
    //   3893: ldc2_w 24.0
    //   3896: dcmpl
    //   3897: ifne -> 4552
    //   3900: dload #14
    //   3902: ldc2_w 8.0
    //   3905: dcmpl
    //   3906: ifne -> 3976
    //   3909: aload #7
    //   3911: instanceof net/minecraft/server/level/ServerPlayer
    //   3914: ifeq -> 3970
    //   3917: aload #7
    //   3919: checkcast net/minecraft/server/level/ServerPlayer
    //   3922: astore #18
    //   3924: aload #18
    //   3926: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3929: instanceof net/minecraft/server/level/ServerLevel
    //   3932: ifeq -> 3970
    //   3935: aload #18
    //   3937: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   3940: aload #18
    //   3942: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   3945: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   3948: new net/minecraft/resources/ResourceLocation
    //   3951: dup
    //   3952: ldc_w 'jujutsucraft:skill_frost_calm'
    //   3955: invokespecial <init> : (Ljava/lang/String;)V
    //   3958: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   3961: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   3964: invokevirtual m_8193_ : ()Z
    //   3967: ifne -> 3976
    //   3970: iconst_1
    //   3971: istore #13
    //   3973: goto -> 4552
    //   3976: dload #14
    //   3978: ldc2_w 9.0
    //   3981: dcmpl
    //   3982: ifne -> 4552
    //   3985: aload #7
    //   3987: instanceof net/minecraft/server/level/ServerPlayer
    //   3990: ifeq -> 4046
    //   3993: aload #7
    //   3995: checkcast net/minecraft/server/level/ServerPlayer
    //   3998: astore #19
    //   4000: aload #19
    //   4002: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4005: instanceof net/minecraft/server/level/ServerLevel
    //   4008: ifeq -> 4046
    //   4011: aload #19
    //   4013: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   4016: aload #19
    //   4018: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   4021: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   4024: new net/minecraft/resources/ResourceLocation
    //   4027: dup
    //   4028: ldc_w 'jujutsucraft:skill_icefall'
    //   4031: invokespecial <init> : (Ljava/lang/String;)V
    //   4034: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   4037: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   4040: invokevirtual m_8193_ : ()Z
    //   4043: ifne -> 4552
    //   4046: iconst_1
    //   4047: istore #13
    //   4049: goto -> 4552
    //   4052: dload #16
    //   4054: ldc2_w 40.0
    //   4057: dcmpg
    //   4058: ifge -> 4191
    //   4061: dload #16
    //   4063: ldc2_w 30.0
    //   4066: dcmpl
    //   4067: ifne -> 4117
    //   4070: dload #14
    //   4072: ldc2_w 5.0
    //   4075: dcmpl
    //   4076: ifne -> 4114
    //   4079: aload #7
    //   4081: instanceof net/minecraft/world/entity/LivingEntity
    //   4084: ifeq -> 4114
    //   4087: aload #7
    //   4089: checkcast net/minecraft/world/entity/LivingEntity
    //   4092: astore #18
    //   4094: aload #18
    //   4096: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PRAYER_SONG : Lnet/minecraftforge/registries/RegistryObject;
    //   4099: invokevirtual get : ()Ljava/lang/Object;
    //   4102: checkcast net/minecraft/world/effect/MobEffect
    //   4105: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4108: ifeq -> 4114
    //   4111: iconst_1
    //   4112: istore #13
    //   4114: goto -> 4552
    //   4117: dload #16
    //   4119: ldc2_w 39.0
    //   4122: dcmpl
    //   4123: ifne -> 4552
    //   4126: dload #14
    //   4128: ldc2_w 5.0
    //   4131: dcmpl
    //   4132: ifeq -> 4153
    //   4135: dload #14
    //   4137: ldc2_w 6.0
    //   4140: dcmpl
    //   4141: ifeq -> 4153
    //   4144: dload #14
    //   4146: ldc2_w 7.0
    //   4149: dcmpl
    //   4150: ifne -> 4552
    //   4153: aload #7
    //   4155: instanceof net/minecraft/world/entity/LivingEntity
    //   4158: ifeq -> 4185
    //   4161: aload #7
    //   4163: checkcast net/minecraft/world/entity/LivingEntity
    //   4166: astore #18
    //   4168: aload #18
    //   4170: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSECT_ARMOR_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   4173: invokevirtual get : ()Ljava/lang/Object;
    //   4176: checkcast net/minecraft/world/effect/MobEffect
    //   4179: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4182: ifne -> 4552
    //   4185: iconst_1
    //   4186: istore #13
    //   4188: goto -> 4552
    //   4191: dload #16
    //   4193: ldc2_w 50.0
    //   4196: dcmpg
    //   4197: ifge -> 4552
    //   4200: dload #16
    //   4202: ldc2_w 40.0
    //   4205: dcmpl
    //   4206: ifne -> 4303
    //   4209: dload #14
    //   4211: ldc2_w 6.0
    //   4214: dcmpl
    //   4215: ifne -> 4256
    //   4218: aload #7
    //   4220: instanceof net/minecraft/world/entity/LivingEntity
    //   4223: ifeq -> 4256
    //   4226: aload #7
    //   4228: checkcast net/minecraft/world/entity/LivingEntity
    //   4231: astore #18
    //   4233: aload #18
    //   4235: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.EFFECT_REIKI : Lnet/minecraftforge/registries/RegistryObject;
    //   4238: invokevirtual get : ()Ljava/lang/Object;
    //   4241: checkcast net/minecraft/world/effect/MobEffect
    //   4244: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4247: ifeq -> 4256
    //   4250: iconst_1
    //   4251: istore #13
    //   4253: goto -> 4300
    //   4256: dload #14
    //   4258: ldc2_w 7.0
    //   4261: dcmpl
    //   4262: ifne -> 4300
    //   4265: aload #7
    //   4267: instanceof net/minecraft/world/entity/LivingEntity
    //   4270: ifeq -> 4300
    //   4273: aload #7
    //   4275: checkcast net/minecraft/world/entity/LivingEntity
    //   4278: astore #19
    //   4280: aload #19
    //   4282: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.EFFECT_KIRIN : Lnet/minecraftforge/registries/RegistryObject;
    //   4285: invokevirtual get : ()Ljava/lang/Object;
    //   4288: checkcast net/minecraft/world/effect/MobEffect
    //   4291: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4294: ifeq -> 4300
    //   4297: iconst_1
    //   4298: istore #13
    //   4300: goto -> 4552
    //   4303: dload #16
    //   4305: ldc2_w 41.0
    //   4308: dcmpl
    //   4309: ifne -> 4388
    //   4312: dload #14
    //   4314: ldc2_w 10.0
    //   4317: dcmpl
    //   4318: ifne -> 4552
    //   4321: aload #7
    //   4323: instanceof net/minecraft/server/level/ServerPlayer
    //   4326: ifeq -> 4382
    //   4329: aload #7
    //   4331: checkcast net/minecraft/server/level/ServerPlayer
    //   4334: astore #18
    //   4336: aload #18
    //   4338: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4341: instanceof net/minecraft/server/level/ServerLevel
    //   4344: ifeq -> 4382
    //   4347: aload #18
    //   4349: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   4352: aload #18
    //   4354: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   4357: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   4360: new net/minecraft/resources/ResourceLocation
    //   4363: dup
    //   4364: ldc_w 'jujutsucraft:reverse_cursed_technique_1'
    //   4367: invokespecial <init> : (Ljava/lang/String;)V
    //   4370: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   4373: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   4376: invokevirtual m_8193_ : ()Z
    //   4379: ifne -> 4552
    //   4382: iconst_1
    //   4383: istore #13
    //   4385: goto -> 4552
    //   4388: dload #16
    //   4390: ldc2_w 43.0
    //   4393: dcmpl
    //   4394: ifne -> 4552
    //   4397: dload #14
    //   4399: ldc2_w 7.0
    //   4402: dcmpl
    //   4403: ifne -> 4552
    //   4406: aload #7
    //   4408: instanceof net/minecraft/server/level/ServerPlayer
    //   4411: ifeq -> 4467
    //   4414: aload #7
    //   4416: checkcast net/minecraft/server/level/ServerPlayer
    //   4419: astore #18
    //   4421: aload #18
    //   4423: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4426: instanceof net/minecraft/server/level/ServerLevel
    //   4429: ifeq -> 4467
    //   4432: aload #18
    //   4434: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   4437: aload #18
    //   4439: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   4442: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   4445: new net/minecraft/resources/ResourceLocation
    //   4448: dup
    //   4449: ldc_w 'jujutsucraft:battle_megumi_fushiguro'
    //   4452: invokespecial <init> : (Ljava/lang/String;)V
    //   4455: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   4458: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   4461: invokevirtual m_8193_ : ()Z
    //   4464: ifne -> 4528
    //   4467: aload #7
    //   4469: instanceof net/minecraft/server/level/ServerPlayer
    //   4472: ifeq -> 4549
    //   4475: aload #7
    //   4477: checkcast net/minecraft/server/level/ServerPlayer
    //   4480: astore #19
    //   4482: aload #19
    //   4484: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4487: instanceof net/minecraft/server/level/ServerLevel
    //   4490: ifeq -> 4549
    //   4493: aload #19
    //   4495: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   4498: aload #19
    //   4500: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   4503: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   4506: new net/minecraft/resources/ResourceLocation
    //   4509: dup
    //   4510: ldc_w 'jujutsucraft:battle_megumi_fushiguro_shibuya'
    //   4513: invokespecial <init> : (Ljava/lang/String;)V
    //   4516: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   4519: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   4522: invokevirtual m_8193_ : ()Z
    //   4525: ifeq -> 4549
    //   4528: aload_0
    //   4529: aload #7
    //   4531: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4534: ldc_w 'SHIKIGAMI_ROZETSU_UUID'
    //   4537: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   4540: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   4543: instanceof net/minecraft/world/entity/LivingEntity
    //   4546: ifeq -> 4552
    //   4549: iconst_1
    //   4550: istore #13
    //   4552: iload #13
    //   4554: ifne -> 4574
    //   4557: aload_0
    //   4558: dload_1
    //   4559: dload_3
    //   4560: dload #5
    //   4562: aload #7
    //   4564: dload #16
    //   4566: dload #14
    //   4568: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;DD)Z
    //   4571: ifeq -> 4578
    //   4574: iconst_1
    //   4575: goto -> 4579
    //   4578: iconst_0
    //   4579: istore #13
    //   4581: iload #13
    //   4583: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #18	-> 0
    //   #19	-> 5
    //   #20	-> 7
    //   #21	-> 10
    //   #22	-> 13
    //   #23	-> 16
    //   #24	-> 19
    //   #25	-> 27
    //   #27	-> 29
    //   #28	-> 33
    //   #29	-> 37
    //   #30	-> 53
    //   #32	-> 55
    //   #33	-> 70
    //   #35	-> 91
    //   #36	-> 96
    //   #37	-> 105
    //   #38	-> 133
    //   #39	-> 173
    //   #40	-> 197
    //   #43	-> 200
    //   #44	-> 209
    //   #45	-> 216
    //   #46	-> 248
    //   #47	-> 285
    //   #48	-> 317
    //   #51	-> 323
    //   #52	-> 332
    //   #53	-> 349
    //   #54	-> 369
    //   #55	-> 418
    //   #56	-> 438
    //   #57	-> 487
    //   #58	-> 507
    //   #59	-> 539
    //   #61	-> 545
    //   #62	-> 554
    //   #63	-> 571
    //   #64	-> 591
    //   #65	-> 640
    //   #66	-> 660
    //   #67	-> 709
    //   #68	-> 729
    //   #69	-> 778
    //   #70	-> 798
    //   #71	-> 830
    //   #73	-> 836
    //   #74	-> 845
    //   #75	-> 882
    //   #76	-> 922
    //   #77	-> 956
    //   #78	-> 962
    //   #79	-> 999
    //   #80	-> 1031
    //   #81	-> 1037
    //   #82	-> 1074
    //   #83	-> 1106
    //   #85	-> 1109
    //   #86	-> 1155
    //   #87	-> 1187
    //   #89	-> 1193
    //   #90	-> 1202
    //   #91	-> 1220
    //   #92	-> 1247
    //   #94	-> 1250
    //   #95	-> 1268
    //   #96	-> 1283
    //   #98	-> 1289
    //   #99	-> 1298
    //   #100	-> 1332
    //   #101	-> 1362
    //   #104	-> 1365
    //   #105	-> 1401
    //   #106	-> 1416
    //   #108	-> 1422
    //   #109	-> 1431
    //   #110	-> 1459
    //   #111	-> 1493
    //   #112	-> 1542
    //   #113	-> 1557
    //   #117	-> 1563
    //   #118	-> 1572
    //   #119	-> 1613
    //   #121	-> 1619
    //   #122	-> 1628
    //   #123	-> 1645
    //   #124	-> 1665
    //   #125	-> 1714
    //   #126	-> 1734
    //   #127	-> 1766
    //   #129	-> 1772
    //   #130	-> 1781
    //   #131	-> 1798
    //   #132	-> 1818
    //   #133	-> 1867
    //   #134	-> 1887
    //   #135	-> 1919
    //   #138	-> 1925
    //   #139	-> 1934
    //   #140	-> 1943
    //   #141	-> 1980
    //   #142	-> 2012
    //   #143	-> 2018
    //   #144	-> 2055
    //   #145	-> 2087
    //   #146	-> 2093
    //   #147	-> 2130
    //   #148	-> 2162
    //   #149	-> 2168
    //   #150	-> 2205
    //   #151	-> 2237
    //   #152	-> 2243
    //   #153	-> 2280
    //   #154	-> 2312
    //   #155	-> 2318
    //   #156	-> 2355
    //   #157	-> 2387
    //   #159	-> 2390
    //   #160	-> 2449
    //   #162	-> 2455
    //   #163	-> 2464
    //   #164	-> 2501
    //   #165	-> 2534
    //   #167	-> 2540
    //   #168	-> 2549
    //   #169	-> 2586
    //   #170	-> 2619
    //   #172	-> 2625
    //   #173	-> 2634
    //   #174	-> 2671
    //   #175	-> 2704
    //   #177	-> 2710
    //   #178	-> 2719
    //   #179	-> 2774
    //   #180	-> 2807
    //   #181	-> 2813
    //   #182	-> 2850
    //   #183	-> 2883
    //   #184	-> 2889
    //   #185	-> 2926
    //   #186	-> 2959
    //   #188	-> 2962
    //   #189	-> 3051
    //   #191	-> 3057
    //   #192	-> 3066
    //   #193	-> 3107
    //   #195	-> 3110
    //   #196	-> 3151
    //   #198	-> 3157
    //   #199	-> 3166
    //   #200	-> 3203
    //   #201	-> 3236
    //   #202	-> 3242
    //   #203	-> 3279
    //   #204	-> 3312
    //   #206	-> 3318
    //   #207	-> 3327
    //   #208	-> 3364
    //   #209	-> 3397
    //   #212	-> 3403
    //   #213	-> 3412
    //   #214	-> 3421
    //   #215	-> 3462
    //   #217	-> 3468
    //   #218	-> 3477
    //   #219	-> 3514
    //   #220	-> 3547
    //   #221	-> 3553
    //   #222	-> 3590
    //   #223	-> 3623
    //   #224	-> 3629
    //   #225	-> 3666
    //   #226	-> 3701
    //   #227	-> 3716
    //   #228	-> 3722
    //   #229	-> 3759
    //   #230	-> 3794
    //   #231	-> 3809
    //   #232	-> 3815
    //   #233	-> 3852
    //   #234	-> 3885
    //   #236	-> 3891
    //   #237	-> 3900
    //   #238	-> 3937
    //   #239	-> 3970
    //   #240	-> 3976
    //   #241	-> 4013
    //   #242	-> 4046
    //   #245	-> 4052
    //   #246	-> 4061
    //   #247	-> 4070
    //   #248	-> 4111
    //   #250	-> 4117
    //   #251	-> 4126
    //   #252	-> 4185
    //   #255	-> 4191
    //   #256	-> 4200
    //   #257	-> 4209
    //   #258	-> 4250
    //   #259	-> 4256
    //   #260	-> 4297
    //   #262	-> 4303
    //   #263	-> 4312
    //   #264	-> 4349
    //   #265	-> 4382
    //   #267	-> 4388
    //   #268	-> 4397
    //   #269	-> 4434
    //   #270	-> 4475
    //   #271	-> 4495
    //   #272	-> 4531
    //   #273	-> 4549
    //   #278	-> 4552
    //   #279	-> 4581
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   70	21	18	_servPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   120	45	18	_plr1	Lnet/minecraft/server/level/ServerPlayer;
    //   180	17	19	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   231	17	18	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   272	45	19	_plr4	Lnet/minecraft/server/level/ServerPlayer;
    //   356	45	18	_plr5	Lnet/minecraft/server/level/ServerPlayer;
    //   425	45	19	_plr6	Lnet/minecraft/server/level/ServerPlayer;
    //   494	45	20	_plr7	Lnet/minecraft/server/level/ServerPlayer;
    //   578	45	18	_plr8	Lnet/minecraft/server/level/ServerPlayer;
    //   647	45	19	_plr9	Lnet/minecraft/server/level/ServerPlayer;
    //   716	45	20	_plr10	Lnet/minecraft/server/level/ServerPlayer;
    //   785	45	21	_plr11	Lnet/minecraft/server/level/ServerPlayer;
    //   869	87	18	_plr12	Lnet/minecraft/server/level/ServerPlayer;
    //   929	27	19	_playerHasItem	Lnet/minecraft/world/entity/player/Player;
    //   986	45	20	_plr14	Lnet/minecraft/server/level/ServerPlayer;
    //   1061	45	21	_plr15	Lnet/minecraft/server/level/ServerPlayer;
    //   1142	45	18	_plr16	Lnet/minecraft/server/level/ServerPlayer;
    //   1446	111	18	_plr24	Lnet/minecraft/server/level/ServerPlayer;
    //   1596	20	18	_livEnt29	Lnet/minecraft/world/entity/LivingEntity;
    //   1652	45	18	_plr30	Lnet/minecraft/server/level/ServerPlayer;
    //   1721	45	19	_plr31	Lnet/minecraft/server/level/ServerPlayer;
    //   1805	45	18	_plr32	Lnet/minecraft/server/level/ServerPlayer;
    //   1874	45	19	_plr33	Lnet/minecraft/server/level/ServerPlayer;
    //   1967	45	18	_plr34	Lnet/minecraft/server/level/ServerPlayer;
    //   2042	45	19	_plr35	Lnet/minecraft/server/level/ServerPlayer;
    //   2117	45	20	_plr36	Lnet/minecraft/server/level/ServerPlayer;
    //   2192	45	21	_plr37	Lnet/minecraft/server/level/ServerPlayer;
    //   2267	45	22	_plr38	Lnet/minecraft/server/level/ServerPlayer;
    //   2342	45	23	_plr39	Lnet/minecraft/server/level/ServerPlayer;
    //   2405	47	18	_livEnt40	Lnet/minecraft/world/entity/LivingEntity;
    //   2488	46	18	_plr41	Lnet/minecraft/server/level/ServerPlayer;
    //   2573	46	18	_plr42	Lnet/minecraft/server/level/ServerPlayer;
    //   2658	46	18	_plr43	Lnet/minecraft/server/level/ServerPlayer;
    //   2761	46	18	_plr44	Lnet/minecraft/server/level/ServerPlayer;
    //   2837	46	19	_plr45	Lnet/minecraft/server/level/ServerPlayer;
    //   2913	46	20	_plr46	Lnet/minecraft/server/level/ServerPlayer;
    //   2977	38	18	_livEnt47	Lnet/minecraft/world/entity/LivingEntity;
    //   3090	17	18	_livEnt48	Lnet/minecraft/world/entity/LivingEntity;
    //   3134	20	18	_livEnt49	Lnet/minecraft/world/entity/LivingEntity;
    //   3190	46	18	_plr50	Lnet/minecraft/server/level/ServerPlayer;
    //   3266	46	19	_plr51	Lnet/minecraft/server/level/ServerPlayer;
    //   3351	46	18	_plr52	Lnet/minecraft/server/level/ServerPlayer;
    //   3445	20	18	_livEnt53	Lnet/minecraft/world/entity/LivingEntity;
    //   3501	46	18	_plr54	Lnet/minecraft/server/level/ServerPlayer;
    //   3577	46	19	_plr55	Lnet/minecraft/server/level/ServerPlayer;
    //   3653	63	20	_plr56	Lnet/minecraft/server/level/ServerPlayer;
    //   3746	63	21	_plr58	Lnet/minecraft/server/level/ServerPlayer;
    //   3839	46	22	_plr60	Lnet/minecraft/server/level/ServerPlayer;
    //   3924	46	18	_plr61	Lnet/minecraft/server/level/ServerPlayer;
    //   4000	46	19	_plr62	Lnet/minecraft/server/level/ServerPlayer;
    //   4094	20	18	_livEnt63	Lnet/minecraft/world/entity/LivingEntity;
    //   4168	17	18	_livEnt64	Lnet/minecraft/world/entity/LivingEntity;
    //   4233	23	18	_livEnt65	Lnet/minecraft/world/entity/LivingEntity;
    //   4280	20	19	_livEnt66	Lnet/minecraft/world/entity/LivingEntity;
    //   4336	46	18	_plr67	Lnet/minecraft/server/level/ServerPlayer;
    //   4421	46	18	_plr68	Lnet/minecraft/server/level/ServerPlayer;
    //   4482	46	19	_plr69	Lnet/minecraft/server/level/ServerPlayer;
    //   0	4584	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	4584	1	x	D
    //   0	4584	3	y	D
    //   0	4584	5	z	D
    //   0	4584	7	entity	Lnet/minecraft/world/entity/Entity;
    //   0	4584	8	playerCT	D
    //   0	4584	10	playerSelect	D
    //   10	4574	12	isCreative	Z
    //   13	4571	13	reChange	Z
    //   16	4568	14	NUM2	D
    //   19	4565	16	NUM1	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ChangeTechniqueTestProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */