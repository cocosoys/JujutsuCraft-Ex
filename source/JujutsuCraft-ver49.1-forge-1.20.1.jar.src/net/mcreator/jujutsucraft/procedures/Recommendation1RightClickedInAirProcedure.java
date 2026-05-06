package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;

public class Recommendation1RightClickedInAirProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #9
    //   9: iconst_0
    //   10: istore #11
    //   12: iconst_1
    //   13: istore #11
    //   15: aload #8
    //   17: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   20: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.RECOMMENDATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   23: invokevirtual get : ()Ljava/lang/Object;
    //   26: if_acmpne -> 265
    //   29: aload #7
    //   31: instanceof net/minecraft/server/level/ServerPlayer
    //   34: ifeq -> 89
    //   37: aload #7
    //   39: checkcast net/minecraft/server/level/ServerPlayer
    //   42: astore #12
    //   44: aload #12
    //   46: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   49: instanceof net/minecraft/server/level/ServerLevel
    //   52: ifeq -> 89
    //   55: aload #12
    //   57: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   60: aload #12
    //   62: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   65: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   68: new net/minecraft/resources/ResourceLocation
    //   71: dup
    //   72: ldc 'jujutsucraft:sorcerer_grade_special'
    //   74: invokespecial <init> : (Ljava/lang/String;)V
    //   77: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   80: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   83: invokevirtual m_8193_ : ()Z
    //   86: ifne -> 259
    //   89: aload #7
    //   91: instanceof net/minecraft/server/level/ServerPlayer
    //   94: ifeq -> 259
    //   97: aload #7
    //   99: checkcast net/minecraft/server/level/ServerPlayer
    //   102: astore #13
    //   104: aload #13
    //   106: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   109: instanceof net/minecraft/server/level/ServerLevel
    //   112: ifeq -> 259
    //   115: aload #13
    //   117: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   120: aload #13
    //   122: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   125: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   128: new net/minecraft/resources/ResourceLocation
    //   131: dup
    //   132: ldc 'jujutsucraft:sorcerer_grade_1'
    //   134: invokespecial <init> : (Ljava/lang/String;)V
    //   137: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   140: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   143: invokevirtual m_8193_ : ()Z
    //   146: ifeq -> 259
    //   149: aload #7
    //   151: instanceof net/minecraft/server/level/ServerPlayer
    //   154: ifeq -> 256
    //   157: aload #7
    //   159: checkcast net/minecraft/server/level/ServerPlayer
    //   162: astore #14
    //   164: aload #14
    //   166: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   169: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   172: new net/minecraft/resources/ResourceLocation
    //   175: dup
    //   176: ldc 'jujutsucraft:sorcerer_grade_special'
    //   178: invokespecial <init> : (Ljava/lang/String;)V
    //   181: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   184: astore #15
    //   186: aload #14
    //   188: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   191: aload #15
    //   193: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   196: astore #16
    //   198: aload #16
    //   200: invokevirtual m_8193_ : ()Z
    //   203: ifne -> 256
    //   206: aload #16
    //   208: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   211: invokeinterface iterator : ()Ljava/util/Iterator;
    //   216: astore #17
    //   218: aload #17
    //   220: invokeinterface hasNext : ()Z
    //   225: ifeq -> 256
    //   228: aload #17
    //   230: invokeinterface next : ()Ljava/lang/Object;
    //   235: checkcast java/lang/String
    //   238: astore #18
    //   240: aload #14
    //   242: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   245: aload #15
    //   247: aload #18
    //   249: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   252: pop
    //   253: goto -> 218
    //   256: goto -> 1288
    //   259: iconst_0
    //   260: istore #11
    //   262: goto -> 1288
    //   265: aload #7
    //   267: instanceof net/minecraft/server/level/ServerPlayer
    //   270: ifeq -> 325
    //   273: aload #7
    //   275: checkcast net/minecraft/server/level/ServerPlayer
    //   278: astore #12
    //   280: aload #12
    //   282: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   285: instanceof net/minecraft/server/level/ServerLevel
    //   288: ifeq -> 325
    //   291: aload #12
    //   293: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   296: aload #12
    //   298: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   301: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   304: new net/minecraft/resources/ResourceLocation
    //   307: dup
    //   308: ldc 'jujutsucraft:sorcerer_grade_4'
    //   310: invokespecial <init> : (Ljava/lang/String;)V
    //   313: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   316: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   319: invokevirtual m_8193_ : ()Z
    //   322: ifne -> 435
    //   325: aload #7
    //   327: instanceof net/minecraft/server/level/ServerPlayer
    //   330: ifeq -> 432
    //   333: aload #7
    //   335: checkcast net/minecraft/server/level/ServerPlayer
    //   338: astore #18
    //   340: aload #18
    //   342: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   345: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   348: new net/minecraft/resources/ResourceLocation
    //   351: dup
    //   352: ldc 'jujutsucraft:sorcerer_grade_4'
    //   354: invokespecial <init> : (Ljava/lang/String;)V
    //   357: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   360: astore #19
    //   362: aload #18
    //   364: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   367: aload #19
    //   369: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   372: astore #20
    //   374: aload #20
    //   376: invokevirtual m_8193_ : ()Z
    //   379: ifne -> 432
    //   382: aload #20
    //   384: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   387: invokeinterface iterator : ()Ljava/util/Iterator;
    //   392: astore #21
    //   394: aload #21
    //   396: invokeinterface hasNext : ()Z
    //   401: ifeq -> 432
    //   404: aload #21
    //   406: invokeinterface next : ()Ljava/lang/Object;
    //   411: checkcast java/lang/String
    //   414: astore #22
    //   416: aload #18
    //   418: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   421: aload #19
    //   423: aload #22
    //   425: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   428: pop
    //   429: goto -> 394
    //   432: goto -> 1288
    //   435: aload #7
    //   437: instanceof net/minecraft/server/level/ServerPlayer
    //   440: ifeq -> 495
    //   443: aload #7
    //   445: checkcast net/minecraft/server/level/ServerPlayer
    //   448: astore #13
    //   450: aload #13
    //   452: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   455: instanceof net/minecraft/server/level/ServerLevel
    //   458: ifeq -> 495
    //   461: aload #13
    //   463: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   466: aload #13
    //   468: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   471: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   474: new net/minecraft/resources/ResourceLocation
    //   477: dup
    //   478: ldc 'jujutsucraft:sorcerer_grade_3'
    //   480: invokespecial <init> : (Ljava/lang/String;)V
    //   483: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   486: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   489: invokevirtual m_8193_ : ()Z
    //   492: ifne -> 605
    //   495: aload #7
    //   497: instanceof net/minecraft/server/level/ServerPlayer
    //   500: ifeq -> 602
    //   503: aload #7
    //   505: checkcast net/minecraft/server/level/ServerPlayer
    //   508: astore #18
    //   510: aload #18
    //   512: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   515: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   518: new net/minecraft/resources/ResourceLocation
    //   521: dup
    //   522: ldc 'jujutsucraft:sorcerer_grade_3'
    //   524: invokespecial <init> : (Ljava/lang/String;)V
    //   527: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   530: astore #19
    //   532: aload #18
    //   534: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   537: aload #19
    //   539: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   542: astore #20
    //   544: aload #20
    //   546: invokevirtual m_8193_ : ()Z
    //   549: ifne -> 602
    //   552: aload #20
    //   554: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   557: invokeinterface iterator : ()Ljava/util/Iterator;
    //   562: astore #21
    //   564: aload #21
    //   566: invokeinterface hasNext : ()Z
    //   571: ifeq -> 602
    //   574: aload #21
    //   576: invokeinterface next : ()Ljava/lang/Object;
    //   581: checkcast java/lang/String
    //   584: astore #22
    //   586: aload #18
    //   588: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   591: aload #19
    //   593: aload #22
    //   595: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   598: pop
    //   599: goto -> 564
    //   602: goto -> 1288
    //   605: aload #7
    //   607: instanceof net/minecraft/server/level/ServerPlayer
    //   610: ifeq -> 665
    //   613: aload #7
    //   615: checkcast net/minecraft/server/level/ServerPlayer
    //   618: astore #14
    //   620: aload #14
    //   622: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   625: instanceof net/minecraft/server/level/ServerLevel
    //   628: ifeq -> 665
    //   631: aload #14
    //   633: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   636: aload #14
    //   638: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   641: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   644: new net/minecraft/resources/ResourceLocation
    //   647: dup
    //   648: ldc 'jujutsucraft:sorcerer_grade_2_semi'
    //   650: invokespecial <init> : (Ljava/lang/String;)V
    //   653: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   656: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   659: invokevirtual m_8193_ : ()Z
    //   662: ifne -> 775
    //   665: aload #7
    //   667: instanceof net/minecraft/server/level/ServerPlayer
    //   670: ifeq -> 772
    //   673: aload #7
    //   675: checkcast net/minecraft/server/level/ServerPlayer
    //   678: astore #18
    //   680: aload #18
    //   682: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   685: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   688: new net/minecraft/resources/ResourceLocation
    //   691: dup
    //   692: ldc 'jujutsucraft:sorcerer_grade_2_semi'
    //   694: invokespecial <init> : (Ljava/lang/String;)V
    //   697: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   700: astore #19
    //   702: aload #18
    //   704: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   707: aload #19
    //   709: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   712: astore #20
    //   714: aload #20
    //   716: invokevirtual m_8193_ : ()Z
    //   719: ifne -> 772
    //   722: aload #20
    //   724: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   727: invokeinterface iterator : ()Ljava/util/Iterator;
    //   732: astore #21
    //   734: aload #21
    //   736: invokeinterface hasNext : ()Z
    //   741: ifeq -> 772
    //   744: aload #21
    //   746: invokeinterface next : ()Ljava/lang/Object;
    //   751: checkcast java/lang/String
    //   754: astore #22
    //   756: aload #18
    //   758: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   761: aload #19
    //   763: aload #22
    //   765: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   768: pop
    //   769: goto -> 734
    //   772: goto -> 1288
    //   775: aload #7
    //   777: instanceof net/minecraft/server/level/ServerPlayer
    //   780: ifeq -> 835
    //   783: aload #7
    //   785: checkcast net/minecraft/server/level/ServerPlayer
    //   788: astore #15
    //   790: aload #15
    //   792: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   795: instanceof net/minecraft/server/level/ServerLevel
    //   798: ifeq -> 835
    //   801: aload #15
    //   803: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   806: aload #15
    //   808: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   811: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   814: new net/minecraft/resources/ResourceLocation
    //   817: dup
    //   818: ldc 'jujutsucraft:sorcerer_grade_2'
    //   820: invokespecial <init> : (Ljava/lang/String;)V
    //   823: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   826: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   829: invokevirtual m_8193_ : ()Z
    //   832: ifne -> 945
    //   835: aload #7
    //   837: instanceof net/minecraft/server/level/ServerPlayer
    //   840: ifeq -> 942
    //   843: aload #7
    //   845: checkcast net/minecraft/server/level/ServerPlayer
    //   848: astore #18
    //   850: aload #18
    //   852: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   855: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   858: new net/minecraft/resources/ResourceLocation
    //   861: dup
    //   862: ldc 'jujutsucraft:sorcerer_grade_2'
    //   864: invokespecial <init> : (Ljava/lang/String;)V
    //   867: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   870: astore #19
    //   872: aload #18
    //   874: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   877: aload #19
    //   879: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   882: astore #20
    //   884: aload #20
    //   886: invokevirtual m_8193_ : ()Z
    //   889: ifne -> 942
    //   892: aload #20
    //   894: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   897: invokeinterface iterator : ()Ljava/util/Iterator;
    //   902: astore #21
    //   904: aload #21
    //   906: invokeinterface hasNext : ()Z
    //   911: ifeq -> 942
    //   914: aload #21
    //   916: invokeinterface next : ()Ljava/lang/Object;
    //   921: checkcast java/lang/String
    //   924: astore #22
    //   926: aload #18
    //   928: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   931: aload #19
    //   933: aload #22
    //   935: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   938: pop
    //   939: goto -> 904
    //   942: goto -> 1288
    //   945: aload #7
    //   947: instanceof net/minecraft/server/level/ServerPlayer
    //   950: ifeq -> 1005
    //   953: aload #7
    //   955: checkcast net/minecraft/server/level/ServerPlayer
    //   958: astore #16
    //   960: aload #16
    //   962: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   965: instanceof net/minecraft/server/level/ServerLevel
    //   968: ifeq -> 1005
    //   971: aload #16
    //   973: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   976: aload #16
    //   978: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   981: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   984: new net/minecraft/resources/ResourceLocation
    //   987: dup
    //   988: ldc 'jujutsucraft:sorcerer_grade_1_semi'
    //   990: invokespecial <init> : (Ljava/lang/String;)V
    //   993: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   996: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   999: invokevirtual m_8193_ : ()Z
    //   1002: ifne -> 1115
    //   1005: aload #7
    //   1007: instanceof net/minecraft/server/level/ServerPlayer
    //   1010: ifeq -> 1112
    //   1013: aload #7
    //   1015: checkcast net/minecraft/server/level/ServerPlayer
    //   1018: astore #18
    //   1020: aload #18
    //   1022: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1025: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1028: new net/minecraft/resources/ResourceLocation
    //   1031: dup
    //   1032: ldc 'jujutsucraft:sorcerer_grade_1_semi'
    //   1034: invokespecial <init> : (Ljava/lang/String;)V
    //   1037: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1040: astore #19
    //   1042: aload #18
    //   1044: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1047: aload #19
    //   1049: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1052: astore #20
    //   1054: aload #20
    //   1056: invokevirtual m_8193_ : ()Z
    //   1059: ifne -> 1112
    //   1062: aload #20
    //   1064: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   1067: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1072: astore #21
    //   1074: aload #21
    //   1076: invokeinterface hasNext : ()Z
    //   1081: ifeq -> 1112
    //   1084: aload #21
    //   1086: invokeinterface next : ()Ljava/lang/Object;
    //   1091: checkcast java/lang/String
    //   1094: astore #22
    //   1096: aload #18
    //   1098: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1101: aload #19
    //   1103: aload #22
    //   1105: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   1108: pop
    //   1109: goto -> 1074
    //   1112: goto -> 1288
    //   1115: aload #7
    //   1117: instanceof net/minecraft/server/level/ServerPlayer
    //   1120: ifeq -> 1175
    //   1123: aload #7
    //   1125: checkcast net/minecraft/server/level/ServerPlayer
    //   1128: astore #17
    //   1130: aload #17
    //   1132: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1135: instanceof net/minecraft/server/level/ServerLevel
    //   1138: ifeq -> 1175
    //   1141: aload #17
    //   1143: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1146: aload #17
    //   1148: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1151: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1154: new net/minecraft/resources/ResourceLocation
    //   1157: dup
    //   1158: ldc 'jujutsucraft:sorcerer_grade_1'
    //   1160: invokespecial <init> : (Ljava/lang/String;)V
    //   1163: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1166: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1169: invokevirtual m_8193_ : ()Z
    //   1172: ifne -> 1285
    //   1175: aload #7
    //   1177: instanceof net/minecraft/server/level/ServerPlayer
    //   1180: ifeq -> 1282
    //   1183: aload #7
    //   1185: checkcast net/minecraft/server/level/ServerPlayer
    //   1188: astore #18
    //   1190: aload #18
    //   1192: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1195: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1198: new net/minecraft/resources/ResourceLocation
    //   1201: dup
    //   1202: ldc 'jujutsucraft:sorcerer_grade_1'
    //   1204: invokespecial <init> : (Ljava/lang/String;)V
    //   1207: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1210: astore #19
    //   1212: aload #18
    //   1214: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1217: aload #19
    //   1219: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1222: astore #20
    //   1224: aload #20
    //   1226: invokevirtual m_8193_ : ()Z
    //   1229: ifne -> 1282
    //   1232: aload #20
    //   1234: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   1237: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1242: astore #21
    //   1244: aload #21
    //   1246: invokeinterface hasNext : ()Z
    //   1251: ifeq -> 1282
    //   1254: aload #21
    //   1256: invokeinterface next : ()Ljava/lang/Object;
    //   1261: checkcast java/lang/String
    //   1264: astore #22
    //   1266: aload #18
    //   1268: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1271: aload #19
    //   1273: aload #22
    //   1275: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   1278: pop
    //   1279: goto -> 1244
    //   1282: goto -> 1288
    //   1285: iconst_0
    //   1286: istore #11
    //   1288: ldc2_w -200.0
    //   1291: invokestatic random : ()D
    //   1294: ldc2_w 20.0
    //   1297: dmul
    //   1298: dsub
    //   1299: dstore #9
    //   1301: iload #11
    //   1303: ifeq -> 1371
    //   1306: aload_0
    //   1307: instanceof net/minecraft/server/level/ServerLevel
    //   1310: ifeq -> 1371
    //   1313: aload_0
    //   1314: checkcast net/minecraft/server/level/ServerLevel
    //   1317: astore #12
    //   1319: getstatic net/minecraft/world/entity/EntityType.f_20549_ : Lnet/minecraft/world/entity/EntityType;
    //   1322: aload #12
    //   1324: aload #7
    //   1326: invokevirtual m_20185_ : ()D
    //   1329: dload #9
    //   1331: aload #7
    //   1333: invokevirtual m_20189_ : ()D
    //   1336: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1339: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1342: invokevirtual m_262496_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;)Lnet/minecraft/world/entity/Entity;
    //   1345: astore #13
    //   1347: aload #13
    //   1349: ifnull -> 1371
    //   1352: aload #13
    //   1354: aload_0
    //   1355: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1360: invokeinterface m_188501_ : ()F
    //   1365: ldc 360.0
    //   1367: fmul
    //   1368: invokevirtual m_146922_ : (F)V
    //   1371: iconst_0
    //   1372: istore #11
    //   1374: new net/minecraft/world/phys/Vec3
    //   1377: dup
    //   1378: aload #7
    //   1380: invokevirtual m_20185_ : ()D
    //   1383: dload #9
    //   1385: aload #7
    //   1387: invokevirtual m_20189_ : ()D
    //   1390: invokespecial <init> : (DDD)V
    //   1393: astore #12
    //   1395: aload_0
    //   1396: ldc net/minecraft/world/entity/Entity
    //   1398: new net/minecraft/world/phys/AABB
    //   1401: dup
    //   1402: aload #12
    //   1404: aload #12
    //   1406: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1409: ldc2_w 0.5
    //   1412: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1415: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1420: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1425: astore #13
    //   1427: aload #13
    //   1429: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1434: astore #14
    //   1436: aload #14
    //   1438: invokeinterface hasNext : ()Z
    //   1443: ifeq -> 1606
    //   1446: aload #14
    //   1448: invokeinterface next : ()Ljava/lang/Object;
    //   1453: checkcast net/minecraft/world/entity/Entity
    //   1456: astore #15
    //   1458: aload #15
    //   1460: instanceof net/minecraft/world/entity/ambient/Bat
    //   1463: ifeq -> 1603
    //   1466: aload #15
    //   1468: invokevirtual m_6084_ : ()Z
    //   1471: ifeq -> 1603
    //   1474: iconst_1
    //   1475: istore #11
    //   1477: aload #15
    //   1479: astore #16
    //   1481: aload #16
    //   1483: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1486: invokevirtual m_5776_ : ()Z
    //   1489: ifne -> 1584
    //   1492: aload #16
    //   1494: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1497: ifnull -> 1584
    //   1500: aload #16
    //   1502: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1505: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1508: new net/minecraft/commands/CommandSourceStack
    //   1511: dup
    //   1512: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1515: aload #16
    //   1517: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1520: aload #16
    //   1522: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1525: aload #16
    //   1527: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1530: instanceof net/minecraft/server/level/ServerLevel
    //   1533: ifeq -> 1547
    //   1536: aload #16
    //   1538: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1541: checkcast net/minecraft/server/level/ServerLevel
    //   1544: goto -> 1548
    //   1547: aconst_null
    //   1548: iconst_4
    //   1549: aload #16
    //   1551: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1554: invokeinterface getString : ()Ljava/lang/String;
    //   1559: aload #16
    //   1561: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1564: aload #16
    //   1566: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1569: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1572: aload #16
    //   1574: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1577: ldc_w 'kill @s'
    //   1580: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1583: pop
    //   1584: aload #15
    //   1586: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1589: invokevirtual m_5776_ : ()Z
    //   1592: ifne -> 1606
    //   1595: aload #15
    //   1597: invokevirtual m_146870_ : ()V
    //   1600: goto -> 1606
    //   1603: goto -> 1436
    //   1606: aload #7
    //   1608: instanceof net/minecraft/world/entity/player/Player
    //   1611: ifeq -> 1635
    //   1614: aload #7
    //   1616: checkcast net/minecraft/world/entity/player/Player
    //   1619: astore #12
    //   1621: aload #12
    //   1623: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   1626: aload #8
    //   1628: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1631: iconst_5
    //   1632: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   1635: iload #11
    //   1637: ifeq -> 1683
    //   1640: aload #7
    //   1642: instanceof net/minecraft/world/entity/LivingEntity
    //   1645: ifeq -> 1664
    //   1648: aload #7
    //   1650: checkcast net/minecraft/world/entity/LivingEntity
    //   1653: astore #12
    //   1655: aload #12
    //   1657: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1660: iconst_1
    //   1661: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1664: aload #8
    //   1666: iconst_1
    //   1667: invokevirtual m_41774_ : (I)V
    //   1670: aload_0
    //   1671: dload_1
    //   1672: dload_3
    //   1673: dload #5
    //   1675: aload #7
    //   1677: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1680: goto -> 1727
    //   1683: aload #7
    //   1685: instanceof net/minecraft/world/entity/player/Player
    //   1688: ifeq -> 1727
    //   1691: aload #7
    //   1693: checkcast net/minecraft/world/entity/player/Player
    //   1696: astore #12
    //   1698: aload #12
    //   1700: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1703: invokevirtual m_5776_ : ()Z
    //   1706: ifne -> 1727
    //   1709: aload #12
    //   1711: ldc_w 'jujutsu.message.dont_use'
    //   1714: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1717: invokevirtual getString : ()Ljava/lang/String;
    //   1720: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1723: iconst_0
    //   1724: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   1727: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #30	-> 0
    //   #31	-> 5
    //   #32	-> 6
    //   #33	-> 9
    //   #34	-> 12
    //   #35	-> 15
    //   #36	-> 29
    //   #37	-> 57
    //   #38	-> 106
    //   #39	-> 149
    //   #40	-> 164
    //   #41	-> 186
    //   #42	-> 198
    //   #43	-> 206
    //   #44	-> 240
    //   #46	-> 256
    //   #48	-> 259
    //   #51	-> 265
    //   #52	-> 293
    //   #53	-> 325
    //   #54	-> 340
    //   #55	-> 362
    //   #56	-> 374
    //   #57	-> 382
    //   #58	-> 416
    //   #60	-> 432
    //   #61	-> 435
    //   #62	-> 463
    //   #63	-> 495
    //   #64	-> 510
    //   #65	-> 532
    //   #66	-> 544
    //   #67	-> 552
    //   #68	-> 586
    //   #70	-> 602
    //   #71	-> 605
    //   #72	-> 633
    //   #73	-> 665
    //   #74	-> 680
    //   #75	-> 702
    //   #76	-> 714
    //   #77	-> 722
    //   #78	-> 756
    //   #80	-> 772
    //   #81	-> 775
    //   #82	-> 803
    //   #83	-> 835
    //   #84	-> 850
    //   #85	-> 872
    //   #86	-> 884
    //   #87	-> 892
    //   #88	-> 926
    //   #90	-> 942
    //   #91	-> 945
    //   #92	-> 973
    //   #93	-> 1005
    //   #94	-> 1020
    //   #95	-> 1042
    //   #96	-> 1054
    //   #97	-> 1062
    //   #98	-> 1096
    //   #100	-> 1112
    //   #101	-> 1115
    //   #102	-> 1143
    //   #103	-> 1175
    //   #104	-> 1190
    //   #105	-> 1212
    //   #106	-> 1224
    //   #107	-> 1232
    //   #108	-> 1266
    //   #110	-> 1282
    //   #112	-> 1285
    //   #115	-> 1288
    //   #116	-> 1301
    //   #117	-> 1306
    //   #118	-> 1319
    //   #119	-> 1347
    //   #120	-> 1352
    //   #124	-> 1371
    //   #126	-> 1374
    //   #127	-> 1395
    //   #128	-> 1427
    //   #129	-> 1458
    //   #130	-> 1466
    //   #131	-> 1474
    //   #133	-> 1477
    //   #134	-> 1481
    //   #135	-> 1500
    //   #136	-> 1551
    //   #135	-> 1580
    //   #139	-> 1584
    //   #140	-> 1595
    //   #144	-> 1603
    //   #146	-> 1606
    //   #147	-> 1621
    //   #148	-> 1635
    //   #149	-> 1640
    //   #150	-> 1655
    //   #151	-> 1664
    //   #152	-> 1670
    //   #154	-> 1683
    //   #155	-> 1709
    //   #157	-> 1727
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   44	45	12	_plr2	Lnet/minecraft/server/level/ServerPlayer;
    //   240	13	18	criteria	Ljava/lang/String;
    //   186	70	15	_adv	Lnet/minecraft/advancements/Advancement;
    //   198	58	16	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   164	92	14	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   104	155	13	_plr3	Lnet/minecraft/server/level/ServerPlayer;
    //   280	45	12	_plr5	Lnet/minecraft/server/level/ServerPlayer;
    //   416	13	22	criteria	Ljava/lang/String;
    //   362	70	19	_adv	Lnet/minecraft/advancements/Advancement;
    //   374	58	20	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   340	92	18	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   450	45	13	_plr7	Lnet/minecraft/server/level/ServerPlayer;
    //   586	13	22	criteria	Ljava/lang/String;
    //   532	70	19	_adv	Lnet/minecraft/advancements/Advancement;
    //   544	58	20	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   510	92	18	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   620	45	14	_plr9	Lnet/minecraft/server/level/ServerPlayer;
    //   756	13	22	criteria	Ljava/lang/String;
    //   702	70	19	_adv	Lnet/minecraft/advancements/Advancement;
    //   714	58	20	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   680	92	18	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   790	45	15	_plr11	Lnet/minecraft/server/level/ServerPlayer;
    //   926	13	22	criteria	Ljava/lang/String;
    //   872	70	19	_adv	Lnet/minecraft/advancements/Advancement;
    //   884	58	20	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   850	92	18	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   960	45	16	_plr13	Lnet/minecraft/server/level/ServerPlayer;
    //   1096	13	22	criteria	Ljava/lang/String;
    //   1042	70	19	_adv	Lnet/minecraft/advancements/Advancement;
    //   1054	58	20	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   1020	92	18	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   1130	45	17	_plr15	Lnet/minecraft/server/level/ServerPlayer;
    //   1266	13	22	criteria	Ljava/lang/String;
    //   1212	70	19	_adv	Lnet/minecraft/advancements/Advancement;
    //   1224	58	20	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   1190	92	18	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   435	853	12	_plr5	Lnet/minecraft/server/level/ServerPlayer;
    //   605	683	13	_plr7	Lnet/minecraft/server/level/ServerPlayer;
    //   775	513	14	_plr9	Lnet/minecraft/server/level/ServerPlayer;
    //   945	343	15	_plr11	Lnet/minecraft/server/level/ServerPlayer;
    //   1115	173	16	_plr13	Lnet/minecraft/server/level/ServerPlayer;
    //   1285	3	17	_plr15	Lnet/minecraft/server/level/ServerPlayer;
    //   1347	24	13	entityToSpawn	Lnet/minecraft/world/entity/Entity;
    //   1319	52	12	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1481	103	16	_ent	Lnet/minecraft/world/entity/Entity;
    //   1458	145	15	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1395	211	12	_center	Lnet/minecraft/world/phys/Vec3;
    //   1427	179	13	_entfound	Ljava/util/List;
    //   1621	14	12	_player	Lnet/minecraft/world/entity/player/Player;
    //   1655	9	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1698	29	12	_player	Lnet/minecraft/world/entity/player/Player;
    //   0	1728	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1728	1	x	D
    //   0	1728	3	y	D
    //   0	1728	5	z	D
    //   0	1728	7	entity	Lnet/minecraft/world/entity/Entity;
    //   0	1728	8	itemstack	Lnet/minecraft/world/item/ItemStack;
    //   9	1719	9	num1	D
    //   12	1716	11	consume	Z
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1427	179	13	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Recommendation1RightClickedInAirProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */