/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.world.damagesource.DamageSource;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.event.entity.living.LivingHurtEvent;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class WhenBeforeEntityisHurtNoSourceProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onEntityAttacked(LivingHurtEvent event) {
/* 33 */     if (event != null && event.getEntity() != null) {
/* 34 */       execute((Event)event, (LevelAccessor)event.getEntity().m_9236_(), event.getSource(), (Entity)event.getEntity());
/*    */     }
/*    */   }
/*    */   
/*    */   public static void execute(LevelAccessor world, DamageSource damagesource, Entity entity) {
/* 39 */     execute(null, world, damagesource, entity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, LevelAccessor world, DamageSource damagesource, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload_2
/*    */     //   1: ifnull -> 8
/*    */     //   4: aload_3
/*    */     //   5: ifnonnull -> 9
/*    */     //   8: return
/*    */     //   9: dconst_0
/*    */     //   10: dstore #4
/*    */     //   12: dconst_0
/*    */     //   13: dstore #6
/*    */     //   15: dconst_0
/*    */     //   16: dstore #8
/*    */     //   18: aload_2
/*    */     //   19: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   22: new net/minecraft/resources/ResourceLocation
/*    */     //   25: dup
/*    */     //   26: ldc 'forge:animation'
/*    */     //   28: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   31: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   34: invokevirtual m_269533_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   37: ifne -> 706
/*    */     //   40: aload_2
/*    */     //   41: getstatic net/minecraft/world/damagesource/DamageTypes.f_286979_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   44: invokevirtual m_276093_ : (Lnet/minecraft/resources/ResourceKey;)Z
/*    */     //   47: ifne -> 706
/*    */     //   50: aload_3
/*    */     //   51: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   54: ifeq -> 80
/*    */     //   57: aload_3
/*    */     //   58: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   61: astore #10
/*    */     //   63: aload #10
/*    */     //   65: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.JACKPOT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   68: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   71: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   74: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   77: ifne -> 124
/*    */     //   80: aload_3
/*    */     //   81: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   84: ifeq -> 102
/*    */     //   87: aload_3
/*    */     //   88: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   91: astore #11
/*    */     //   93: aload #11
/*    */     //   95: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   98: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   101: pop
/*    */     //   102: aload_3
/*    */     //   103: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   106: ifeq -> 124
/*    */     //   109: aload_3
/*    */     //   110: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   113: astore #11
/*    */     //   115: aload #11
/*    */     //   117: getstatic net/minecraft/world/effect/MobEffects.f_19603_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   120: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   123: pop
/*    */     //   124: aload_3
/*    */     //   125: instanceof net/minecraft/world/entity/player/Player
/*    */     //   128: ifeq -> 702
/*    */     //   131: aload_1
/*    */     //   132: invokeinterface m_6106_ : ()Lnet/minecraft/world/level/storage/LevelData;
/*    */     //   137: invokeinterface m_5470_ : ()Lnet/minecraft/world/level/GameRules;
/*    */     //   142: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModGameRules.JUJUTSU_GAIN_FAME : Lnet/minecraft/world/level/GameRules$Key;
/*    */     //   145: invokevirtual m_46207_ : (Lnet/minecraft/world/level/GameRules$Key;)Z
/*    */     //   148: ifeq -> 702
/*    */     //   151: aconst_null
/*    */     //   152: astore #10
/*    */     //   154: aload_3
/*    */     //   155: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   158: aconst_null
/*    */     //   159: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   162: aconst_null
/*    */     //   163: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   166: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   169: astore #10
/*    */     //   171: aload #10
/*    */     //   173: getfield PlayerCurseTechnique : D
/*    */     //   176: dstore #6
/*    */     //   178: aload #10
/*    */     //   180: getfield PlayerCurseTechnique2 : D
/*    */     //   183: dstore #8
/*    */     //   185: dload #6
/*    */     //   187: dconst_0
/*    */     //   188: dcmpl
/*    */     //   189: ifgt -> 199
/*    */     //   192: dload #8
/*    */     //   194: dconst_0
/*    */     //   195: dcmpl
/*    */     //   196: ifle -> 702
/*    */     //   199: invokestatic random : ()D
/*    */     //   202: dload #6
/*    */     //   204: ldc2_w 27.0
/*    */     //   207: dcmpl
/*    */     //   208: ifeq -> 220
/*    */     //   211: dload #8
/*    */     //   213: ldc2_w 27.0
/*    */     //   216: dcmpl
/*    */     //   217: ifne -> 226
/*    */     //   220: ldc2_w 0.05
/*    */     //   223: goto -> 229
/*    */     //   226: ldc2_w 0.005
/*    */     //   229: dcmpg
/*    */     //   230: ifge -> 504
/*    */     //   233: aload_3
/*    */     //   234: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   237: ifeq -> 291
/*    */     //   240: aload_3
/*    */     //   241: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   244: astore #11
/*    */     //   246: aload #11
/*    */     //   248: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   251: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   254: ifeq -> 291
/*    */     //   257: aload #11
/*    */     //   259: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   262: aload #11
/*    */     //   264: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   267: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   270: new net/minecraft/resources/ResourceLocation
/*    */     //   273: dup
/*    */     //   274: ldc 'jujutsucraft:reverse_cursed_technique_1'
/*    */     //   276: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   279: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   282: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   285: invokevirtual m_8193_ : ()Z
/*    */     //   288: ifne -> 399
/*    */     //   291: aload_3
/*    */     //   292: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   295: ifeq -> 396
/*    */     //   298: aload_3
/*    */     //   299: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   302: astore #12
/*    */     //   304: aload #12
/*    */     //   306: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   309: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   312: new net/minecraft/resources/ResourceLocation
/*    */     //   315: dup
/*    */     //   316: ldc 'jujutsucraft:reverse_cursed_technique_1'
/*    */     //   318: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   321: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   324: astore #13
/*    */     //   326: aload #12
/*    */     //   328: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   331: aload #13
/*    */     //   333: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   336: astore #14
/*    */     //   338: aload #14
/*    */     //   340: invokevirtual m_8193_ : ()Z
/*    */     //   343: ifne -> 396
/*    */     //   346: aload #14
/*    */     //   348: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
/*    */     //   351: invokeinterface iterator : ()Ljava/util/Iterator;
/*    */     //   356: astore #15
/*    */     //   358: aload #15
/*    */     //   360: invokeinterface hasNext : ()Z
/*    */     //   365: ifeq -> 396
/*    */     //   368: aload #15
/*    */     //   370: invokeinterface next : ()Ljava/lang/Object;
/*    */     //   375: checkcast java/lang/String
/*    */     //   378: astore #16
/*    */     //   380: aload #12
/*    */     //   382: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   385: aload #13
/*    */     //   387: aload #16
/*    */     //   389: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
/*    */     //   392: pop
/*    */     //   393: goto -> 358
/*    */     //   396: goto -> 504
/*    */     //   399: aload_3
/*    */     //   400: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   403: ifeq -> 504
/*    */     //   406: aload_3
/*    */     //   407: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   410: astore #12
/*    */     //   412: aload #12
/*    */     //   414: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   417: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   420: new net/minecraft/resources/ResourceLocation
/*    */     //   423: dup
/*    */     //   424: ldc 'jujutsucraft:reverse_cursed_technique_2'
/*    */     //   426: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   429: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   432: astore #13
/*    */     //   434: aload #12
/*    */     //   436: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   439: aload #13
/*    */     //   441: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   444: astore #14
/*    */     //   446: aload #14
/*    */     //   448: invokevirtual m_8193_ : ()Z
/*    */     //   451: ifne -> 504
/*    */     //   454: aload #14
/*    */     //   456: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
/*    */     //   459: invokeinterface iterator : ()Ljava/util/Iterator;
/*    */     //   464: astore #15
/*    */     //   466: aload #15
/*    */     //   468: invokeinterface hasNext : ()Z
/*    */     //   473: ifeq -> 504
/*    */     //   476: aload #15
/*    */     //   478: invokeinterface next : ()Ljava/lang/Object;
/*    */     //   483: checkcast java/lang/String
/*    */     //   486: astore #16
/*    */     //   488: aload #12
/*    */     //   490: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   493: aload #13
/*    */     //   495: aload #16
/*    */     //   497: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
/*    */     //   500: pop
/*    */     //   501: goto -> 466
/*    */     //   504: aload_3
/*    */     //   505: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   508: ifeq -> 702
/*    */     //   511: aload_3
/*    */     //   512: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   515: astore #11
/*    */     //   517: aload #11
/*    */     //   519: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   522: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   525: ifeq -> 702
/*    */     //   528: aload #11
/*    */     //   530: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   533: aload #11
/*    */     //   535: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   538: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   541: new net/minecraft/resources/ResourceLocation
/*    */     //   544: dup
/*    */     //   545: ldc 'jujutsucraft:mastery_domain_expansion'
/*    */     //   547: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   550: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   553: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   556: invokevirtual m_8193_ : ()Z
/*    */     //   559: ifeq -> 702
/*    */     //   562: invokestatic random : ()D
/*    */     //   565: dload #6
/*    */     //   567: ldc2_w 27.0
/*    */     //   570: dcmpl
/*    */     //   571: ifeq -> 583
/*    */     //   574: dload #8
/*    */     //   576: ldc2_w 27.0
/*    */     //   579: dcmpl
/*    */     //   580: ifne -> 589
/*    */     //   583: ldc2_w 0.05
/*    */     //   586: goto -> 592
/*    */     //   589: ldc2_w 0.005
/*    */     //   592: dcmpg
/*    */     //   593: ifge -> 702
/*    */     //   596: aload_3
/*    */     //   597: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   600: ifeq -> 702
/*    */     //   603: aload_3
/*    */     //   604: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   607: astore #12
/*    */     //   609: aload #12
/*    */     //   611: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   614: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   617: new net/minecraft/resources/ResourceLocation
/*    */     //   620: dup
/*    */     //   621: ldc_w 'jujutsucraft:mastery_domain_amplification'
/*    */     //   624: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   627: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   630: astore #13
/*    */     //   632: aload #12
/*    */     //   634: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   637: aload #13
/*    */     //   639: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   642: astore #14
/*    */     //   644: aload #14
/*    */     //   646: invokevirtual m_8193_ : ()Z
/*    */     //   649: ifne -> 702
/*    */     //   652: aload #14
/*    */     //   654: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
/*    */     //   657: invokeinterface iterator : ()Ljava/util/Iterator;
/*    */     //   662: astore #15
/*    */     //   664: aload #15
/*    */     //   666: invokeinterface hasNext : ()Z
/*    */     //   671: ifeq -> 702
/*    */     //   674: aload #15
/*    */     //   676: invokeinterface next : ()Ljava/lang/Object;
/*    */     //   681: checkcast java/lang/String
/*    */     //   684: astore #16
/*    */     //   686: aload #12
/*    */     //   688: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   691: aload #13
/*    */     //   693: aload #16
/*    */     //   695: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
/*    */     //   698: pop
/*    */     //   699: goto -> 664
/*    */     //   702: aload_3
/*    */     //   703: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*    */     //   706: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #43	-> 0
/*    */     //   #44	-> 8
/*    */     //   #45	-> 9
/*    */     //   #46	-> 12
/*    */     //   #47	-> 15
/*    */     //   #48	-> 18
/*    */     //   #49	-> 50
/*    */     //   #50	-> 80
/*    */     //   #51	-> 93
/*    */     //   #52	-> 102
/*    */     //   #53	-> 115
/*    */     //   #55	-> 124
/*    */     //   #56	-> 131
/*    */     //   #57	-> 151
/*    */     //   #58	-> 154
/*    */     //   #59	-> 171
/*    */     //   #60	-> 178
/*    */     //   #61	-> 185
/*    */     //   #62	-> 199
/*    */     //   #63	-> 233
/*    */     //   #64	-> 259
/*    */     //   #65	-> 291
/*    */     //   #66	-> 304
/*    */     //   #67	-> 326
/*    */     //   #68	-> 338
/*    */     //   #69	-> 346
/*    */     //   #70	-> 380
/*    */     //   #72	-> 396
/*    */     //   #74	-> 399
/*    */     //   #75	-> 412
/*    */     //   #76	-> 434
/*    */     //   #77	-> 446
/*    */     //   #78	-> 454
/*    */     //   #79	-> 488
/*    */     //   #84	-> 504
/*    */     //   #85	-> 530
/*    */     //   #86	-> 562
/*    */     //   #87	-> 596
/*    */     //   #88	-> 609
/*    */     //   #89	-> 632
/*    */     //   #90	-> 644
/*    */     //   #91	-> 652
/*    */     //   #92	-> 686
/*    */     //   #100	-> 702
/*    */     //   #102	-> 706
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   63	17	10	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   93	9	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   115	9	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   246	45	11	_plr7	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   380	13	16	criteria	Ljava/lang/String;
/*    */     //   326	70	13	_adv	Lnet/minecraft/advancements/Advancement;
/*    */     //   338	58	14	_ap	Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   304	92	12	_player	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   488	13	16	criteria	Ljava/lang/String;
/*    */     //   434	70	13	_adv	Lnet/minecraft/advancements/Advancement;
/*    */     //   446	58	14	_ap	Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   412	92	12	_player	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   399	105	11	_plr7	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   686	13	16	criteria	Ljava/lang/String;
/*    */     //   632	70	13	_adv	Lnet/minecraft/advancements/Advancement;
/*    */     //   644	58	14	_ap	Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   609	93	12	_player	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   517	185	11	_plr10	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   154	548	10	pVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
/*    */     //   0	707	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*    */     //   0	707	1	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	707	2	damagesource	Lnet/minecraft/world/damagesource/DamageSource;
/*    */     //   0	707	3	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   12	695	4	damageAmount	D
/*    */     //   15	692	6	T1	D
/*    */     //   18	689	8	T2	D
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WhenBeforeEntityisHurtNoSourceProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */