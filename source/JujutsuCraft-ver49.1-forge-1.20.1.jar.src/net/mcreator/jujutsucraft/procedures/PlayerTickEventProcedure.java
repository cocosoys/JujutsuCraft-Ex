/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.event.TickEvent;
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
/*    */ @EventBusSubscriber
/*    */ public class PlayerTickEventProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
/* 23 */     if (event.phase == TickEvent.Phase.END) {
/* 24 */       execute((Event)event, (LevelAccessor)event.player.m_9236_(), event.player.m_20185_(), event.player.m_20186_(), event.player.m_20189_(), (Entity)event.player);
/*    */     }
/*    */   }
/*    */   
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 29 */     execute(null, world, x, y, z, entity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload #8
/*    */     //   2: ifnonnull -> 6
/*    */     //   5: return
/*    */     //   6: dconst_0
/*    */     //   7: dstore #9
/*    */     //   9: dconst_0
/*    */     //   10: dstore #11
/*    */     //   12: aload #8
/*    */     //   14: invokevirtual m_6084_ : ()Z
/*    */     //   17: ifeq -> 626
/*    */     //   20: aload #8
/*    */     //   22: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   25: ifeq -> 621
/*    */     //   28: aload #8
/*    */     //   30: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   33: astore #13
/*    */     //   35: aload #13
/*    */     //   37: getfield f_19797_ : I
/*    */     //   40: bipush #10
/*    */     //   42: irem
/*    */     //   43: ifne -> 621
/*    */     //   46: aload #8
/*    */     //   48: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   51: aconst_null
/*    */     //   52: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   55: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   58: dup
/*    */     //   59: invokespecial <init> : ()V
/*    */     //   62: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   65: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   68: astore #14
/*    */     //   70: aload #14
/*    */     //   72: getfield PlayerCursePowerChange : D
/*    */     //   75: dstore #9
/*    */     //   77: dconst_0
/*    */     //   78: dstore #11
/*    */     //   80: aload #14
/*    */     //   82: getfield PlayerCurseTechnique : D
/*    */     //   85: dconst_0
/*    */     //   86: dcmpl
/*    */     //   87: ifeq -> 564
/*    */     //   90: aload #13
/*    */     //   92: invokevirtual m_7500_ : ()Z
/*    */     //   95: ifeq -> 145
/*    */     //   98: aload #14
/*    */     //   100: getfield PlayerCursePower : D
/*    */     //   103: aload #14
/*    */     //   105: getfield PlayerCursePowerMAX : D
/*    */     //   108: dcmpg
/*    */     //   109: iflt -> 119
/*    */     //   112: dload #9
/*    */     //   114: dconst_0
/*    */     //   115: dcmpl
/*    */     //   116: ifeq -> 564
/*    */     //   119: aload #14
/*    */     //   121: aload #14
/*    */     //   123: getfield PlayerCursePowerMAX : D
/*    */     //   126: putfield PlayerCursePower : D
/*    */     //   129: aload #14
/*    */     //   131: dconst_0
/*    */     //   132: putfield PlayerCursePowerChange : D
/*    */     //   135: aload #14
/*    */     //   137: aload #8
/*    */     //   139: invokevirtual syncPlayerVariables : (Lnet/minecraft/world/entity/Entity;)V
/*    */     //   142: goto -> 564
/*    */     //   145: dload #9
/*    */     //   147: dconst_0
/*    */     //   148: dcmpg
/*    */     //   149: ifge -> 293
/*    */     //   152: aload #8
/*    */     //   154: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   157: ifeq -> 192
/*    */     //   160: aload #8
/*    */     //   162: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   165: astore #15
/*    */     //   167: aload #15
/*    */     //   169: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   172: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   175: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   178: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   181: ifeq -> 192
/*    */     //   184: dload #9
/*    */     //   186: ldc2_w 0.5
/*    */     //   189: dmul
/*    */     //   190: dstore #9
/*    */     //   192: aload #8
/*    */     //   194: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   197: ifeq -> 293
/*    */     //   200: aload #8
/*    */     //   202: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   205: astore #15
/*    */     //   207: aload #15
/*    */     //   209: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIX_EYES : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   212: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   215: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   218: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   221: ifeq -> 293
/*    */     //   224: dload #9
/*    */     //   226: ldc2_w 0.1
/*    */     //   229: aload #8
/*    */     //   231: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   234: ifeq -> 281
/*    */     //   237: aload #8
/*    */     //   239: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   242: astore #16
/*    */     //   244: aload #16
/*    */     //   246: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIX_EYES : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   249: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   252: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   255: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   258: ifeq -> 281
/*    */     //   261: aload #16
/*    */     //   263: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIX_EYES : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   266: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   269: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   272: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   275: invokevirtual m_19564_ : ()I
/*    */     //   278: goto -> 282
/*    */     //   281: iconst_0
/*    */     //   282: iconst_0
/*    */     //   283: invokestatic max : (II)I
/*    */     //   286: iconst_1
/*    */     //   287: iadd
/*    */     //   288: i2d
/*    */     //   289: ddiv
/*    */     //   290: dmul
/*    */     //   291: dstore #9
/*    */     //   293: dconst_1
/*    */     //   294: ldc2_w 2.0
/*    */     //   297: aload #14
/*    */     //   299: getfield PlayerLevel : D
/*    */     //   302: dadd
/*    */     //   303: ldc2_w 1.1
/*    */     //   306: ddiv
/*    */     //   307: ldc2_w 0.2
/*    */     //   310: dmul
/*    */     //   311: dadd
/*    */     //   312: dstore #11
/*    */     //   314: aload #8
/*    */     //   316: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   319: ifeq -> 337
/*    */     //   322: aload #8
/*    */     //   324: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   327: astore #15
/*    */     //   329: aload #15
/*    */     //   331: invokevirtual m_21223_ : ()F
/*    */     //   334: goto -> 339
/*    */     //   337: ldc -1.0
/*    */     //   339: aload #8
/*    */     //   341: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   344: ifeq -> 362
/*    */     //   347: aload #8
/*    */     //   349: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   352: astore #16
/*    */     //   354: aload #16
/*    */     //   356: invokevirtual m_21233_ : ()F
/*    */     //   359: goto -> 364
/*    */     //   362: ldc -1.0
/*    */     //   364: fcmpl
/*    */     //   365: iflt -> 376
/*    */     //   368: dload #11
/*    */     //   370: ldc2_w 2.0
/*    */     //   373: dmul
/*    */     //   374: dstore #11
/*    */     //   376: aload #8
/*    */     //   378: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   381: ifeq -> 416
/*    */     //   384: aload #8
/*    */     //   386: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   389: astore #15
/*    */     //   391: aload #15
/*    */     //   393: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   396: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   399: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   402: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   405: ifeq -> 416
/*    */     //   408: dload #11
/*    */     //   410: ldc2_w 1.2
/*    */     //   413: dmul
/*    */     //   414: dstore #11
/*    */     //   416: dload #9
/*    */     //   418: dload #11
/*    */     //   420: invokestatic round : (D)J
/*    */     //   423: l2d
/*    */     //   424: dadd
/*    */     //   425: dstore #9
/*    */     //   427: dload #9
/*    */     //   429: dconst_0
/*    */     //   430: dcmpl
/*    */     //   431: ifeq -> 564
/*    */     //   434: aload #14
/*    */     //   436: aload #14
/*    */     //   438: getfield PlayerCursePower : D
/*    */     //   441: dload #9
/*    */     //   443: dadd
/*    */     //   444: aload #14
/*    */     //   446: getfield PlayerCursePowerMAX : D
/*    */     //   449: invokestatic min : (DD)D
/*    */     //   452: dconst_0
/*    */     //   453: invokestatic max : (DD)D
/*    */     //   456: invokestatic round : (D)J
/*    */     //   459: l2d
/*    */     //   460: putfield PlayerCursePower : D
/*    */     //   463: aload #14
/*    */     //   465: dconst_0
/*    */     //   466: putfield PlayerCursePowerChange : D
/*    */     //   469: aload #14
/*    */     //   471: aload #8
/*    */     //   473: invokevirtual syncPlayerVariables : (Lnet/minecraft/world/entity/Entity;)V
/*    */     //   476: aload #14
/*    */     //   478: getfield PlayerCursePower : D
/*    */     //   481: dconst_0
/*    */     //   482: dcmpg
/*    */     //   483: ifgt -> 564
/*    */     //   486: aload #8
/*    */     //   488: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   491: ldc 'CursedSpirit'
/*    */     //   493: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   496: ifeq -> 564
/*    */     //   499: aload #8
/*    */     //   501: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   504: ifeq -> 529
/*    */     //   507: aload #8
/*    */     //   509: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   512: astore #15
/*    */     //   514: aload #15
/*    */     //   516: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   519: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   522: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   525: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   528: pop
/*    */     //   529: aload #8
/*    */     //   531: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   534: ifeq -> 559
/*    */     //   537: aload #8
/*    */     //   539: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   542: astore #15
/*    */     //   544: aload #15
/*    */     //   546: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   549: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   552: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   555: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   558: pop
/*    */     //   559: aload #8
/*    */     //   561: invokevirtual m_6074_ : ()V
/*    */     //   564: aload #13
/*    */     //   566: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   569: aload #13
/*    */     //   571: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   574: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   577: new net/minecraft/resources/ResourceLocation
/*    */     //   580: dup
/*    */     //   581: ldc 'jujutsucraft:advancement_insect'
/*    */     //   583: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   586: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   589: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   592: invokevirtual m_8193_ : ()Z
/*    */     //   595: ifeq -> 621
/*    */     //   598: aload #13
/*    */     //   600: invokevirtual m_36324_ : ()Lnet/minecraft/world/food/FoodData;
/*    */     //   603: invokevirtual m_38702_ : ()I
/*    */     //   606: bipush #20
/*    */     //   608: if_icmpge -> 621
/*    */     //   611: aload #13
/*    */     //   613: invokevirtual m_36324_ : ()Lnet/minecraft/world/food/FoodData;
/*    */     //   616: bipush #20
/*    */     //   618: invokevirtual m_38705_ : (I)V
/*    */     //   621: aload #8
/*    */     //   623: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*    */     //   626: aload_1
/*    */     //   627: dload_2
/*    */     //   628: dload #4
/*    */     //   630: dload #6
/*    */     //   632: aload #8
/*    */     //   634: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   637: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #33	-> 0
/*    */     //   #34	-> 5
/*    */     //   #35	-> 6
/*    */     //   #36	-> 9
/*    */     //   #37	-> 12
/*    */     //   #38	-> 20
/*    */     //   #39	-> 46
/*    */     //   #40	-> 70
/*    */     //   #41	-> 77
/*    */     //   #42	-> 80
/*    */     //   #43	-> 90
/*    */     //   #44	-> 98
/*    */     //   #45	-> 119
/*    */     //   #46	-> 129
/*    */     //   #47	-> 135
/*    */     //   #50	-> 145
/*    */     //   #51	-> 152
/*    */     //   #52	-> 184
/*    */     //   #54	-> 192
/*    */     //   #55	-> 224
/*    */     //   #56	-> 229
/*    */     //   #59	-> 293
/*    */     //   #60	-> 314
/*    */     //   #61	-> 368
/*    */     //   #63	-> 376
/*    */     //   #64	-> 408
/*    */     //   #66	-> 416
/*    */     //   #67	-> 427
/*    */     //   #68	-> 434
/*    */     //   #69	-> 463
/*    */     //   #70	-> 469
/*    */     //   #71	-> 476
/*    */     //   #72	-> 486
/*    */     //   #73	-> 499
/*    */     //   #74	-> 514
/*    */     //   #75	-> 529
/*    */     //   #76	-> 544
/*    */     //   #77	-> 559
/*    */     //   #83	-> 564
/*    */     //   #84	-> 598
/*    */     //   #85	-> 611
/*    */     //   #89	-> 621
/*    */     //   #91	-> 626
/*    */     //   #92	-> 637
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   167	25	15	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   244	37	16	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   207	86	15	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   329	8	15	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   354	8	16	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   391	25	15	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   514	15	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   544	15	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   70	551	14	playerVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
/*    */     //   35	586	13	serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   0	638	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*    */     //   0	638	1	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	638	2	x	D
/*    */     //   0	638	4	y	D
/*    */     //   0	638	6	z	D
/*    */     //   0	638	8	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   9	629	9	currentCursePowerChange	D
/*    */     //   12	626	11	healCursePower	D
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\PlayerTickEventProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */