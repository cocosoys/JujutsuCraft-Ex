/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraftforge.event.entity.player.AdvancementEvent;
/*    */ import net.minecraftforge.eventbus.api.Event;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class CompletedAdvancementCursedTechniqueReversalProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onAdvancement(AdvancementEvent event) {
/* 23 */     execute((Event)event, (Entity)event.getEntity());
/*    */   }
/*    */   
/*    */   public static void execute(Entity entity) {
/* 27 */     execute(null, entity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload_1
/*    */     //   1: ifnonnull -> 5
/*    */     //   4: return
/*    */     //   5: aload_1
/*    */     //   6: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   9: ifeq -> 167
/*    */     //   12: aload_1
/*    */     //   13: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   16: astore_2
/*    */     //   17: aload_2
/*    */     //   18: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   21: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   24: ifeq -> 167
/*    */     //   27: aload_2
/*    */     //   28: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   31: aload_2
/*    */     //   32: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   35: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   38: new net/minecraft/resources/ResourceLocation
/*    */     //   41: dup
/*    */     //   42: ldc 'jujutsucraft:fame_special'
/*    */     //   44: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   47: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   50: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   53: invokevirtual m_8193_ : ()Z
/*    */     //   56: ifeq -> 167
/*    */     //   59: aload_1
/*    */     //   60: astore #6
/*    */     //   62: aload #6
/*    */     //   64: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   67: invokevirtual m_5776_ : ()Z
/*    */     //   70: ifne -> 164
/*    */     //   73: aload #6
/*    */     //   75: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   78: ifnull -> 164
/*    */     //   81: aload #6
/*    */     //   83: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   86: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   89: new net/minecraft/commands/CommandSourceStack
/*    */     //   92: dup
/*    */     //   93: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   96: aload #6
/*    */     //   98: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   101: aload #6
/*    */     //   103: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   106: aload #6
/*    */     //   108: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   111: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   114: ifeq -> 128
/*    */     //   117: aload #6
/*    */     //   119: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   122: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   125: goto -> 129
/*    */     //   128: aconst_null
/*    */     //   129: iconst_4
/*    */     //   130: aload #6
/*    */     //   132: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   135: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   140: aload #6
/*    */     //   142: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   145: aload #6
/*    */     //   147: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   150: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   153: aload #6
/*    */     //   155: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   158: ldc 'advancement grant @s until jujutsucraft:fame_1'
/*    */     //   160: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   163: pop
/*    */     //   164: goto -> 658
/*    */     //   167: aload_1
/*    */     //   168: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   171: ifeq -> 329
/*    */     //   174: aload_1
/*    */     //   175: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   178: astore_3
/*    */     //   179: aload_3
/*    */     //   180: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   183: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   186: ifeq -> 329
/*    */     //   189: aload_3
/*    */     //   190: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   193: aload_3
/*    */     //   194: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   197: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   200: new net/minecraft/resources/ResourceLocation
/*    */     //   203: dup
/*    */     //   204: ldc 'jujutsucraft:fame_1'
/*    */     //   206: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   209: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   212: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   215: invokevirtual m_8193_ : ()Z
/*    */     //   218: ifeq -> 329
/*    */     //   221: aload_1
/*    */     //   222: astore #6
/*    */     //   224: aload #6
/*    */     //   226: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   229: invokevirtual m_5776_ : ()Z
/*    */     //   232: ifne -> 326
/*    */     //   235: aload #6
/*    */     //   237: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   240: ifnull -> 326
/*    */     //   243: aload #6
/*    */     //   245: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   248: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   251: new net/minecraft/commands/CommandSourceStack
/*    */     //   254: dup
/*    */     //   255: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   258: aload #6
/*    */     //   260: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   263: aload #6
/*    */     //   265: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   268: aload #6
/*    */     //   270: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   273: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   276: ifeq -> 290
/*    */     //   279: aload #6
/*    */     //   281: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   284: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   287: goto -> 291
/*    */     //   290: aconst_null
/*    */     //   291: iconst_4
/*    */     //   292: aload #6
/*    */     //   294: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   297: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   302: aload #6
/*    */     //   304: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   307: aload #6
/*    */     //   309: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   312: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   315: aload #6
/*    */     //   317: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   320: ldc 'advancement grant @s until jujutsucraft:fame_2'
/*    */     //   322: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   325: pop
/*    */     //   326: goto -> 658
/*    */     //   329: aload_1
/*    */     //   330: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   333: ifeq -> 495
/*    */     //   336: aload_1
/*    */     //   337: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   340: astore #4
/*    */     //   342: aload #4
/*    */     //   344: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   347: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   350: ifeq -> 495
/*    */     //   353: aload #4
/*    */     //   355: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   358: aload #4
/*    */     //   360: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   363: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   366: new net/minecraft/resources/ResourceLocation
/*    */     //   369: dup
/*    */     //   370: ldc 'jujutsucraft:fame_2'
/*    */     //   372: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   375: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   378: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   381: invokevirtual m_8193_ : ()Z
/*    */     //   384: ifeq -> 495
/*    */     //   387: aload_1
/*    */     //   388: astore #6
/*    */     //   390: aload #6
/*    */     //   392: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   395: invokevirtual m_5776_ : ()Z
/*    */     //   398: ifne -> 492
/*    */     //   401: aload #6
/*    */     //   403: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   406: ifnull -> 492
/*    */     //   409: aload #6
/*    */     //   411: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   414: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   417: new net/minecraft/commands/CommandSourceStack
/*    */     //   420: dup
/*    */     //   421: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   424: aload #6
/*    */     //   426: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   429: aload #6
/*    */     //   431: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   434: aload #6
/*    */     //   436: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   439: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   442: ifeq -> 456
/*    */     //   445: aload #6
/*    */     //   447: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   450: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   453: goto -> 457
/*    */     //   456: aconst_null
/*    */     //   457: iconst_4
/*    */     //   458: aload #6
/*    */     //   460: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   463: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   468: aload #6
/*    */     //   470: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   473: aload #6
/*    */     //   475: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   478: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   481: aload #6
/*    */     //   483: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   486: ldc 'advancement grant @s until jujutsucraft:fame_3'
/*    */     //   488: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   491: pop
/*    */     //   492: goto -> 658
/*    */     //   495: aload_1
/*    */     //   496: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   499: ifeq -> 658
/*    */     //   502: aload_1
/*    */     //   503: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   506: astore #5
/*    */     //   508: aload #5
/*    */     //   510: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   513: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   516: ifeq -> 658
/*    */     //   519: aload #5
/*    */     //   521: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   524: aload #5
/*    */     //   526: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   529: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   532: new net/minecraft/resources/ResourceLocation
/*    */     //   535: dup
/*    */     //   536: ldc 'jujutsucraft:fame_3'
/*    */     //   538: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   541: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   544: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   547: invokevirtual m_8193_ : ()Z
/*    */     //   550: ifeq -> 658
/*    */     //   553: aload_1
/*    */     //   554: astore #6
/*    */     //   556: aload #6
/*    */     //   558: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   561: invokevirtual m_5776_ : ()Z
/*    */     //   564: ifne -> 658
/*    */     //   567: aload #6
/*    */     //   569: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   572: ifnull -> 658
/*    */     //   575: aload #6
/*    */     //   577: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   580: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   583: new net/minecraft/commands/CommandSourceStack
/*    */     //   586: dup
/*    */     //   587: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   590: aload #6
/*    */     //   592: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   595: aload #6
/*    */     //   597: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   600: aload #6
/*    */     //   602: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   605: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   608: ifeq -> 622
/*    */     //   611: aload #6
/*    */     //   613: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   616: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   619: goto -> 623
/*    */     //   622: aconst_null
/*    */     //   623: iconst_4
/*    */     //   624: aload #6
/*    */     //   626: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   629: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   634: aload #6
/*    */     //   636: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   639: aload #6
/*    */     //   641: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   644: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   647: aload #6
/*    */     //   649: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   652: ldc 'advancement grant @s until jujutsucraft:fame_4'
/*    */     //   654: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   657: pop
/*    */     //   658: aload_1
/*    */     //   659: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   662: ifeq -> 813
/*    */     //   665: aload_1
/*    */     //   666: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   669: astore_2
/*    */     //   670: aload_2
/*    */     //   671: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   674: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   677: ifeq -> 813
/*    */     //   680: aload_2
/*    */     //   681: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   684: aload_2
/*    */     //   685: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   688: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   691: new net/minecraft/resources/ResourceLocation
/*    */     //   694: dup
/*    */     //   695: ldc 'jujutsucraft:reverse_cursed_technique_2'
/*    */     //   697: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   700: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   703: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   706: invokevirtual m_8193_ : ()Z
/*    */     //   709: ifeq -> 813
/*    */     //   712: aload_1
/*    */     //   713: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   716: ifeq -> 813
/*    */     //   719: aload_1
/*    */     //   720: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   723: astore_3
/*    */     //   724: aload_3
/*    */     //   725: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   728: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   731: new net/minecraft/resources/ResourceLocation
/*    */     //   734: dup
/*    */     //   735: ldc 'jujutsucraft:reverse_cursed_technique_1'
/*    */     //   737: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   740: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   743: astore #4
/*    */     //   745: aload_3
/*    */     //   746: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   749: aload #4
/*    */     //   751: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   754: astore #5
/*    */     //   756: aload #5
/*    */     //   758: invokevirtual m_8193_ : ()Z
/*    */     //   761: ifne -> 813
/*    */     //   764: aload #5
/*    */     //   766: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
/*    */     //   769: invokeinterface iterator : ()Ljava/util/Iterator;
/*    */     //   774: astore #6
/*    */     //   776: aload #6
/*    */     //   778: invokeinterface hasNext : ()Z
/*    */     //   783: ifeq -> 813
/*    */     //   786: aload #6
/*    */     //   788: invokeinterface next : ()Ljava/lang/Object;
/*    */     //   793: checkcast java/lang/String
/*    */     //   796: astore #7
/*    */     //   798: aload_3
/*    */     //   799: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   802: aload #4
/*    */     //   804: aload #7
/*    */     //   806: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
/*    */     //   809: pop
/*    */     //   810: goto -> 776
/*    */     //   813: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #31	-> 0
/*    */     //   #32	-> 4
/*    */     //   #33	-> 5
/*    */     //   #35	-> 59
/*    */     //   #36	-> 62
/*    */     //   #37	-> 81
/*    */     //   #38	-> 132
/*    */     //   #37	-> 160
/*    */     //   #40	-> 164
/*    */     //   #41	-> 167
/*    */     //   #43	-> 221
/*    */     //   #44	-> 224
/*    */     //   #45	-> 243
/*    */     //   #46	-> 294
/*    */     //   #45	-> 322
/*    */     //   #48	-> 326
/*    */     //   #49	-> 329
/*    */     //   #51	-> 387
/*    */     //   #52	-> 390
/*    */     //   #53	-> 409
/*    */     //   #54	-> 460
/*    */     //   #53	-> 488
/*    */     //   #56	-> 492
/*    */     //   #57	-> 495
/*    */     //   #59	-> 553
/*    */     //   #60	-> 556
/*    */     //   #61	-> 575
/*    */     //   #62	-> 626
/*    */     //   #61	-> 654
/*    */     //   #66	-> 658
/*    */     //   #67	-> 681
/*    */     //   #68	-> 712
/*    */     //   #69	-> 724
/*    */     //   #70	-> 745
/*    */     //   #71	-> 756
/*    */     //   #72	-> 764
/*    */     //   #73	-> 798
/*    */     //   #77	-> 813
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   62	102	6	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   17	150	2	_plr0	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   224	102	6	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   179	150	3	_plr2	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   390	102	6	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   342	153	4	_plr4	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   556	102	6	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   508	150	5	_plr6	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   798	12	7	criteria	Ljava/lang/String;
/*    */     //   745	68	4	_adv	Lnet/minecraft/advancements/Advancement;
/*    */     //   756	57	5	_ap	Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   724	89	3	_player	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   670	143	2	_plr8	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   0	814	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*    */     //   0	814	1	entity	Lnet/minecraft/world/entity/Entity;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CompletedAdvancementCursedTechniqueReversalProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */