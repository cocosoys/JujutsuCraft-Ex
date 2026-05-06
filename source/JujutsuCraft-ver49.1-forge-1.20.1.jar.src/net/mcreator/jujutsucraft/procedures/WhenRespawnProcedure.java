/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.mcreator.jujutsucraft.entity.CrowEntity;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.event.entity.player.PlayerEvent;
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
/*    */ public class WhenRespawnProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onPlayerRespawned(PlayerEvent.PlayerRespawnEvent event) {
/* 43 */     execute((Event)event, (LevelAccessor)event.getEntity().m_9236_(), event.getEntity().m_20185_(), event.getEntity().m_20186_(), event.getEntity().m_20189_(), (Entity)event.getEntity());
/*    */   }
/*    */   
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 47 */     execute(null, world, x, y, z, entity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload #8
/*    */     //   2: ifnonnull -> 6
/*    */     //   5: return
/*    */     //   6: ldc ''
/*    */     //   8: astore #9
/*    */     //   10: dconst_0
/*    */     //   11: dstore #10
/*    */     //   13: dconst_0
/*    */     //   14: dstore #12
/*    */     //   16: dconst_0
/*    */     //   17: dstore #14
/*    */     //   19: dconst_0
/*    */     //   20: dstore #16
/*    */     //   22: dconst_0
/*    */     //   23: dstore #18
/*    */     //   25: dconst_0
/*    */     //   26: dstore #20
/*    */     //   28: aconst_null
/*    */     //   29: astore #22
/*    */     //   31: aload #8
/*    */     //   33: instanceof net/minecraft/world/entity/player/Player
/*    */     //   36: ifeq -> 57
/*    */     //   39: aload #8
/*    */     //   41: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   44: aconst_null
/*    */     //   45: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   48: aconst_null
/*    */     //   49: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   52: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   55: astore #22
/*    */     //   57: aload #22
/*    */     //   59: getfield PlayerCurseTechnique : D
/*    */     //   62: dstore #18
/*    */     //   64: aload #22
/*    */     //   66: getfield PlayerCurseTechnique2 : D
/*    */     //   69: dstore #20
/*    */     //   71: aload #8
/*    */     //   73: astore #23
/*    */     //   75: aload #23
/*    */     //   77: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   80: invokevirtual m_5776_ : ()Z
/*    */     //   83: ifne -> 177
/*    */     //   86: aload #23
/*    */     //   88: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   91: ifnull -> 177
/*    */     //   94: aload #23
/*    */     //   96: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   99: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   102: new net/minecraft/commands/CommandSourceStack
/*    */     //   105: dup
/*    */     //   106: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   109: aload #23
/*    */     //   111: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   114: aload #23
/*    */     //   116: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   119: aload #23
/*    */     //   121: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   124: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   127: ifeq -> 141
/*    */     //   130: aload #23
/*    */     //   132: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   135: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   138: goto -> 142
/*    */     //   141: aconst_null
/*    */     //   142: iconst_4
/*    */     //   143: aload #23
/*    */     //   145: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   148: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   153: aload #23
/*    */     //   155: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   158: aload #23
/*    */     //   160: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   163: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   166: aload #23
/*    */     //   168: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   171: ldc 'advancement revoke @s only jujutsucraft:update'
/*    */     //   173: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   176: pop
/*    */     //   177: aload #8
/*    */     //   179: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   182: ifeq -> 284
/*    */     //   185: aload #8
/*    */     //   187: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   190: astore #23
/*    */     //   192: aload #23
/*    */     //   194: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   197: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   200: new net/minecraft/resources/ResourceLocation
/*    */     //   203: dup
/*    */     //   204: ldc 'jujutsucraft:update'
/*    */     //   206: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   209: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   212: astore #24
/*    */     //   214: aload #23
/*    */     //   216: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   219: aload #24
/*    */     //   221: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   224: astore #25
/*    */     //   226: aload #25
/*    */     //   228: invokevirtual m_8193_ : ()Z
/*    */     //   231: ifne -> 284
/*    */     //   234: aload #25
/*    */     //   236: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
/*    */     //   239: invokeinterface iterator : ()Ljava/util/Iterator;
/*    */     //   244: astore #26
/*    */     //   246: aload #26
/*    */     //   248: invokeinterface hasNext : ()Z
/*    */     //   253: ifeq -> 284
/*    */     //   256: aload #26
/*    */     //   258: invokeinterface next : ()Ljava/lang/Object;
/*    */     //   263: checkcast java/lang/String
/*    */     //   266: astore #27
/*    */     //   268: aload #23
/*    */     //   270: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   273: aload #24
/*    */     //   275: aload #27
/*    */     //   277: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
/*    */     //   280: pop
/*    */     //   281: goto -> 246
/*    */     //   284: aload #22
/*    */     //   286: getfield friend_num_keep : D
/*    */     //   289: dconst_0
/*    */     //   290: dcmpl
/*    */     //   291: ifeq -> 829
/*    */     //   294: aload #8
/*    */     //   296: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   299: ldc 'friend_num'
/*    */     //   301: aload #22
/*    */     //   303: getfield friend_num_keep : D
/*    */     //   306: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   309: dconst_0
/*    */     //   310: dstore #12
/*    */     //   312: dconst_0
/*    */     //   313: dstore #14
/*    */     //   315: aload #8
/*    */     //   317: astore #23
/*    */     //   319: aload #23
/*    */     //   321: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   324: invokevirtual m_5776_ : ()Z
/*    */     //   327: ifne -> 434
/*    */     //   330: aload #23
/*    */     //   332: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   335: ifnull -> 434
/*    */     //   338: aload #23
/*    */     //   340: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   343: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   346: new net/minecraft/commands/CommandSourceStack
/*    */     //   349: dup
/*    */     //   350: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   353: aload #23
/*    */     //   355: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   358: aload #23
/*    */     //   360: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   363: aload #23
/*    */     //   365: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   368: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   371: ifeq -> 385
/*    */     //   374: aload #23
/*    */     //   376: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   379: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   382: goto -> 386
/*    */     //   385: aconst_null
/*    */     //   386: iconst_4
/*    */     //   387: aload #23
/*    */     //   389: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   392: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   397: aload #23
/*    */     //   399: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   402: aload #23
/*    */     //   404: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   407: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   410: aload #23
/*    */     //   412: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   415: dload #12
/*    */     //   417: invokestatic round : (D)J
/*    */     //   420: dload #14
/*    */     //   422: invokestatic round : (D)J
/*    */     //   425: <illegal opcode> makeConcatWithConstants : (JJ)Ljava/lang/String;
/*    */     //   430: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   433: pop
/*    */     //   434: aload_1
/*    */     //   435: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   438: ifeq -> 823
/*    */     //   441: aload_1
/*    */     //   442: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   445: astore #23
/*    */     //   447: aload_1
/*    */     //   448: astore #24
/*    */     //   450: aload #23
/*    */     //   452: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   455: getstatic net/minecraft/core/registries/Registries.f_256858_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   458: new net/minecraft/resources/ResourceLocation
/*    */     //   461: dup
/*    */     //   462: ldc_w 'jujutsucraft:cursed_spirit_manipulation_dimension'
/*    */     //   465: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   468: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
/*    */     //   471: invokevirtual m_129880_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/server/level/ServerLevel;
/*    */     //   474: astore_1
/*    */     //   475: aload_1
/*    */     //   476: ifnull -> 820
/*    */     //   479: new net/minecraft/world/phys/Vec3
/*    */     //   482: dup
/*    */     //   483: dload #12
/*    */     //   485: ldc2_w 128.0
/*    */     //   488: dload #14
/*    */     //   490: invokespecial <init> : (DDD)V
/*    */     //   493: astore #25
/*    */     //   495: aload_1
/*    */     //   496: ldc net/minecraft/world/entity/Entity
/*    */     //   498: new net/minecraft/world/phys/AABB
/*    */     //   501: dup
/*    */     //   502: aload #25
/*    */     //   504: aload #25
/*    */     //   506: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
/*    */     //   509: ldc2_w 128.0
/*    */     //   512: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
/*    */     //   515: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*    */     //   520: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*    */     //   525: astore #26
/*    */     //   527: aload #26
/*    */     //   529: invokeinterface iterator : ()Ljava/util/Iterator;
/*    */     //   534: astore #27
/*    */     //   536: aload #27
/*    */     //   538: invokeinterface hasNext : ()Z
/*    */     //   543: ifeq -> 820
/*    */     //   546: aload #27
/*    */     //   548: invokeinterface next : ()Ljava/lang/Object;
/*    */     //   553: checkcast net/minecraft/world/entity/Entity
/*    */     //   556: astore #28
/*    */     //   558: aload #8
/*    */     //   560: aload #28
/*    */     //   562: if_acmpeq -> 817
/*    */     //   565: aload #28
/*    */     //   567: invokevirtual m_6084_ : ()Z
/*    */     //   570: ifeq -> 817
/*    */     //   573: aload #8
/*    */     //   575: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   578: ldc 'friend_num'
/*    */     //   580: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   583: aload #28
/*    */     //   585: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   588: ldc_w 'friend_num_worker'
/*    */     //   591: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   594: dcmpl
/*    */     //   595: ifne -> 817
/*    */     //   598: dconst_0
/*    */     //   599: dstore #16
/*    */     //   601: iconst_0
/*    */     //   602: istore #29
/*    */     //   604: iload #29
/*    */     //   606: sipush #10000
/*    */     //   609: if_icmpge -> 776
/*    */     //   612: dload #16
/*    */     //   614: dconst_1
/*    */     //   615: dadd
/*    */     //   616: dstore #16
/*    */     //   618: dload #16
/*    */     //   620: invokestatic round : (D)J
/*    */     //   623: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*    */     //   628: astore #9
/*    */     //   630: aload #8
/*    */     //   632: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   635: aload #9
/*    */     //   637: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   640: dconst_0
/*    */     //   641: dcmpl
/*    */     //   642: ifeq -> 695
/*    */     //   645: aload #8
/*    */     //   647: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   650: aload #9
/*    */     //   652: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   655: aload #28
/*    */     //   657: invokevirtual m_20186_ : ()D
/*    */     //   660: dcmpl
/*    */     //   661: ifeq -> 695
/*    */     //   664: aload #8
/*    */     //   666: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   669: aload #9
/*    */     //   671: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   676: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   679: aload #28
/*    */     //   681: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   684: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   689: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   692: ifeq -> 770
/*    */     //   695: aload #8
/*    */     //   697: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   700: aload #9
/*    */     //   702: aload #28
/*    */     //   704: invokevirtual m_20186_ : ()D
/*    */     //   707: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   710: aload #8
/*    */     //   712: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   715: aload #9
/*    */     //   717: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   722: aload #28
/*    */     //   724: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   727: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   732: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*    */     //   735: aload #8
/*    */     //   737: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   740: aload #9
/*    */     //   742: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   747: aload #8
/*    */     //   749: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   752: aload #9
/*    */     //   754: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   759: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   762: dconst_1
/*    */     //   763: dadd
/*    */     //   764: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   767: goto -> 776
/*    */     //   770: iinc #29, 1
/*    */     //   773: goto -> 604
/*    */     //   776: aload #28
/*    */     //   778: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   781: ldc 'friend_num'
/*    */     //   783: aload #8
/*    */     //   785: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   788: ldc 'friend_num'
/*    */     //   790: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   793: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   796: aload #28
/*    */     //   798: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   801: ldc_w 'friend_num_worker'
/*    */     //   804: aload #8
/*    */     //   806: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   809: ldc 'friend_num'
/*    */     //   811: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   814: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   817: goto -> 536
/*    */     //   820: aload #24
/*    */     //   822: astore_1
/*    */     //   823: aload #22
/*    */     //   825: dconst_0
/*    */     //   826: putfield friend_num_keep : D
/*    */     //   829: dload #18
/*    */     //   831: ldc2_w 11.0
/*    */     //   834: dcmpl
/*    */     //   835: ifeq -> 847
/*    */     //   838: dload #20
/*    */     //   840: ldc2_w 11.0
/*    */     //   843: dcmpl
/*    */     //   844: ifne -> 904
/*    */     //   847: aload_1
/*    */     //   848: ldc_w net/mcreator/jujutsucraft/entity/CrowEntity
/*    */     //   851: new net/minecraft/world/phys/Vec3
/*    */     //   854: dup
/*    */     //   855: dload_2
/*    */     //   856: dload #4
/*    */     //   858: dload #6
/*    */     //   860: invokespecial <init> : (DDD)V
/*    */     //   863: ldc2_w 32.0
/*    */     //   866: ldc2_w 32.0
/*    */     //   869: ldc2_w 32.0
/*    */     //   872: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*    */     //   875: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*    */     //   880: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*    */     //   885: invokeinterface isEmpty : ()Z
/*    */     //   890: ifeq -> 904
/*    */     //   893: aload_1
/*    */     //   894: dload_2
/*    */     //   895: dload #4
/*    */     //   897: dload #6
/*    */     //   899: aload #8
/*    */     //   901: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   904: aload #22
/*    */     //   906: getfield PlayerFlag_A : Z
/*    */     //   909: ifeq -> 1429
/*    */     //   912: aload #22
/*    */     //   914: iconst_0
/*    */     //   915: putfield PlayerFlag_A : Z
/*    */     //   918: aload #22
/*    */     //   920: iconst_0
/*    */     //   921: putfield FlagSixEyes : Z
/*    */     //   924: aload #8
/*    */     //   926: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   929: ifeq -> 965
/*    */     //   932: aload #8
/*    */     //   934: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   937: astore #23
/*    */     //   939: aload #23
/*    */     //   941: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   944: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22284_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
/*    */     //   947: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   950: ifeq -> 965
/*    */     //   953: aload #23
/*    */     //   955: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22284_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
/*    */     //   958: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   961: dconst_0
/*    */     //   962: invokevirtual m_22100_ : (D)V
/*    */     //   965: aload #8
/*    */     //   967: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   970: ifeq -> 1006
/*    */     //   973: aload #8
/*    */     //   975: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   978: astore #23
/*    */     //   980: aload #23
/*    */     //   982: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   985: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22285_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
/*    */     //   988: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   991: ifeq -> 1006
/*    */     //   994: aload #23
/*    */     //   996: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22285_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
/*    */     //   999: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   1002: dconst_0
/*    */     //   1003: invokevirtual m_22100_ : (D)V
/*    */     //   1006: dload #18
/*    */     //   1008: ldc2_w -99.0
/*    */     //   1011: dcmpl
/*    */     //   1012: ifne -> 1032
/*    */     //   1015: aload #22
/*    */     //   1017: dconst_0
/*    */     //   1018: putfield PlayerCurseTechnique : D
/*    */     //   1021: aload #22
/*    */     //   1023: ldc2_w 5.0
/*    */     //   1026: putfield PlayerCursePowerFormer : D
/*    */     //   1029: goto -> 1382
/*    */     //   1032: dload #18
/*    */     //   1034: dconst_0
/*    */     //   1035: dcmpl
/*    */     //   1036: ifne -> 1069
/*    */     //   1039: aload #22
/*    */     //   1041: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*    */     //   1044: iconst_1
/*    */     //   1045: bipush #47
/*    */     //   1047: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
/*    */     //   1050: i2d
/*    */     //   1051: putfield PlayerCurseTechnique : D
/*    */     //   1054: aload #22
/*    */     //   1056: getfield PlayerCurseTechnique : D
/*    */     //   1059: ldc2_w 42.0
/*    */     //   1062: dcmpl
/*    */     //   1063: ifeq -> 1039
/*    */     //   1066: goto -> 1069
/*    */     //   1069: aload #22
/*    */     //   1071: getfield PlayerCurseTechnique : D
/*    */     //   1074: dconst_0
/*    */     //   1075: dcmpg
/*    */     //   1076: ifgt -> 1330
/*    */     //   1079: aload #22
/*    */     //   1081: ldc2_w -1.0
/*    */     //   1084: putfield PlayerCurseTechnique : D
/*    */     //   1087: aload #22
/*    */     //   1089: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*    */     //   1092: iconst_0
/*    */     //   1093: iconst_5
/*    */     //   1094: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
/*    */     //   1097: i2d
/*    */     //   1098: putfield PlayerCursePowerFormer : D
/*    */     //   1101: aload #22
/*    */     //   1103: getfield PlayerCursePowerFormer : D
/*    */     //   1106: dconst_0
/*    */     //   1107: dcmpl
/*    */     //   1108: ifne -> 1356
/*    */     //   1111: aload #8
/*    */     //   1113: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   1116: ifeq -> 1219
/*    */     //   1119: aload #8
/*    */     //   1121: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   1124: astore #23
/*    */     //   1126: aload #23
/*    */     //   1128: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   1131: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   1134: new net/minecraft/resources/ResourceLocation
/*    */     //   1137: dup
/*    */     //   1138: ldc_w 'jujutsucraft:completely_physically_gifted'
/*    */     //   1141: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1144: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   1147: astore #24
/*    */     //   1149: aload #23
/*    */     //   1151: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   1154: aload #24
/*    */     //   1156: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   1159: astore #25
/*    */     //   1161: aload #25
/*    */     //   1163: invokevirtual m_8193_ : ()Z
/*    */     //   1166: ifne -> 1219
/*    */     //   1169: aload #25
/*    */     //   1171: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
/*    */     //   1174: invokeinterface iterator : ()Ljava/util/Iterator;
/*    */     //   1179: astore #26
/*    */     //   1181: aload #26
/*    */     //   1183: invokeinterface hasNext : ()Z
/*    */     //   1188: ifeq -> 1219
/*    */     //   1191: aload #26
/*    */     //   1193: invokeinterface next : ()Ljava/lang/Object;
/*    */     //   1198: checkcast java/lang/String
/*    */     //   1201: astore #27
/*    */     //   1203: aload #23
/*    */     //   1205: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   1208: aload #24
/*    */     //   1210: aload #27
/*    */     //   1212: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
/*    */     //   1215: pop
/*    */     //   1216: goto -> 1181
/*    */     //   1219: aload #8
/*    */     //   1221: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   1224: ifeq -> 1327
/*    */     //   1227: aload #8
/*    */     //   1229: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   1232: astore #23
/*    */     //   1234: aload #23
/*    */     //   1236: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   1239: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   1242: new net/minecraft/resources/ResourceLocation
/*    */     //   1245: dup
/*    */     //   1246: ldc_w 'jujutsucraft:observation_of_the_soul'
/*    */     //   1249: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1252: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   1255: astore #24
/*    */     //   1257: aload #23
/*    */     //   1259: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   1262: aload #24
/*    */     //   1264: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   1267: astore #25
/*    */     //   1269: aload #25
/*    */     //   1271: invokevirtual m_8193_ : ()Z
/*    */     //   1274: ifne -> 1327
/*    */     //   1277: aload #25
/*    */     //   1279: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
/*    */     //   1282: invokeinterface iterator : ()Ljava/util/Iterator;
/*    */     //   1287: astore #26
/*    */     //   1289: aload #26
/*    */     //   1291: invokeinterface hasNext : ()Z
/*    */     //   1296: ifeq -> 1327
/*    */     //   1299: aload #26
/*    */     //   1301: invokeinterface next : ()Ljava/lang/Object;
/*    */     //   1306: checkcast java/lang/String
/*    */     //   1309: astore #27
/*    */     //   1311: aload #23
/*    */     //   1313: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   1316: aload #24
/*    */     //   1318: aload #27
/*    */     //   1320: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
/*    */     //   1323: pop
/*    */     //   1324: goto -> 1289
/*    */     //   1327: goto -> 1356
/*    */     //   1330: aload #22
/*    */     //   1332: aload #22
/*    */     //   1334: getfield PlayerCurseTechnique : D
/*    */     //   1337: ldc2_w 5.0
/*    */     //   1340: dcmpl
/*    */     //   1341: ifne -> 1350
/*    */     //   1344: ldc2_w 400.0
/*    */     //   1347: goto -> 1353
/*    */     //   1350: ldc2_w 200.0
/*    */     //   1353: putfield PlayerCursePowerFormer : D
/*    */     //   1356: aload #22
/*    */     //   1358: getfield PlayerProfession : D
/*    */     //   1361: dconst_0
/*    */     //   1362: dcmpl
/*    */     //   1363: iflt -> 1382
/*    */     //   1366: invokestatic random : ()D
/*    */     //   1369: ldc2_w 0.01
/*    */     //   1372: dcmpg
/*    */     //   1373: ifge -> 1382
/*    */     //   1376: aload #22
/*    */     //   1378: iconst_1
/*    */     //   1379: putfield FlagSixEyes : Z
/*    */     //   1382: aload #22
/*    */     //   1384: aload #22
/*    */     //   1386: getfield PlayerCurseTechnique : D
/*    */     //   1389: putfield PlayerCurseTechnique : D
/*    */     //   1392: aload #22
/*    */     //   1394: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   1397: putfield BodyItem : Lnet/minecraft/world/item/ItemStack;
/*    */     //   1400: aload #22
/*    */     //   1402: iconst_0
/*    */     //   1403: putfield flag_sukuna : Z
/*    */     //   1406: aload #22
/*    */     //   1408: iconst_1
/*    */     //   1409: putfield noChangeTechnique : Z
/*    */     //   1412: aload #22
/*    */     //   1414: iconst_0
/*    */     //   1415: putfield SecondTechnique : Z
/*    */     //   1418: aload_1
/*    */     //   1419: dload_2
/*    */     //   1420: dload #4
/*    */     //   1422: dload #6
/*    */     //   1424: aload #8
/*    */     //   1426: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   1429: aload #22
/*    */     //   1431: aload #22
/*    */     //   1433: getfield PlayerCursePowerFormer : D
/*    */     //   1436: ldc2_w 2.0
/*    */     //   1439: aload #22
/*    */     //   1441: getfield PlayerLevel : D
/*    */     //   1444: dadd
/*    */     //   1445: ldc2_w 1.1
/*    */     //   1448: ddiv
/*    */     //   1449: invokestatic round : (D)J
/*    */     //   1452: l2d
/*    */     //   1453: dmul
/*    */     //   1454: putfield PlayerCursePowerMAX : D
/*    */     //   1457: aload #8
/*    */     //   1459: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1462: ifeq -> 1603
/*    */     //   1465: aload #8
/*    */     //   1467: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1470: astore #23
/*    */     //   1472: aload #23
/*    */     //   1474: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1477: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1480: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1483: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1486: ifeq -> 1603
/*    */     //   1489: aload #8
/*    */     //   1491: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1494: ifeq -> 1541
/*    */     //   1497: aload #8
/*    */     //   1499: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1502: astore #24
/*    */     //   1504: aload #24
/*    */     //   1506: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1509: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1512: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1515: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1518: ifeq -> 1541
/*    */     //   1521: aload #24
/*    */     //   1523: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1526: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1529: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1532: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   1535: invokevirtual m_19564_ : ()I
/*    */     //   1538: goto -> 1542
/*    */     //   1541: iconst_0
/*    */     //   1542: iconst_1
/*    */     //   1543: iadd
/*    */     //   1544: bipush #20
/*    */     //   1546: invokestatic min : (II)I
/*    */     //   1549: i2d
/*    */     //   1550: dstore #10
/*    */     //   1552: aload #22
/*    */     //   1554: aload #22
/*    */     //   1556: getfield PlayerCursePowerMAX : D
/*    */     //   1559: dload #10
/*    */     //   1561: ldc2_w 9.0
/*    */     //   1564: dcmpg
/*    */     //   1565: ifgt -> 1583
/*    */     //   1568: ldc2_w 3000.0
/*    */     //   1571: dload #10
/*    */     //   1573: dconst_1
/*    */     //   1574: dsub
/*    */     //   1575: ldc2_w 300.0
/*    */     //   1578: dmul
/*    */     //   1579: dadd
/*    */     //   1580: goto -> 1597
/*    */     //   1583: ldc2_w 8000.0
/*    */     //   1586: dload #10
/*    */     //   1588: ldc2_w 10.0
/*    */     //   1591: dsub
/*    */     //   1592: ldc2_w 1000.0
/*    */     //   1595: dmul
/*    */     //   1596: dadd
/*    */     //   1597: invokestatic max : (DD)D
/*    */     //   1600: putfield PlayerCursePowerMAX : D
/*    */     //   1603: aload #22
/*    */     //   1605: getfield PlayerFlag_B : Z
/*    */     //   1608: ifne -> 2028
/*    */     //   1611: aload #22
/*    */     //   1613: iconst_1
/*    */     //   1614: putfield PlayerFlag_B : Z
/*    */     //   1617: aload #8
/*    */     //   1619: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1622: ifeq -> 1665
/*    */     //   1625: aload #8
/*    */     //   1627: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1630: astore #23
/*    */     //   1632: aload #23
/*    */     //   1634: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1637: invokevirtual m_5776_ : ()Z
/*    */     //   1640: ifne -> 1665
/*    */     //   1643: aload #23
/*    */     //   1645: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   1648: dup
/*    */     //   1649: getstatic net/minecraft/world/effect/MobEffects.f_19601_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1652: bipush #10
/*    */     //   1654: bipush #10
/*    */     //   1656: iconst_0
/*    */     //   1657: iconst_0
/*    */     //   1658: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   1661: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   1664: pop
/*    */     //   1665: aload #8
/*    */     //   1667: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1670: ifeq -> 1706
/*    */     //   1673: aload #8
/*    */     //   1675: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1678: astore #23
/*    */     //   1680: aload #23
/*    */     //   1682: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   1685: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22284_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
/*    */     //   1688: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   1691: ifeq -> 1706
/*    */     //   1694: aload #23
/*    */     //   1696: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22284_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
/*    */     //   1699: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   1702: dconst_0
/*    */     //   1703: invokevirtual m_22100_ : (D)V
/*    */     //   1706: aload #8
/*    */     //   1708: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1711: ifeq -> 1747
/*    */     //   1714: aload #8
/*    */     //   1716: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1719: astore #23
/*    */     //   1721: aload #23
/*    */     //   1723: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   1726: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22285_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
/*    */     //   1729: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   1732: ifeq -> 1747
/*    */     //   1735: aload #23
/*    */     //   1737: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22285_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
/*    */     //   1740: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   1743: dconst_0
/*    */     //   1744: invokevirtual m_22100_ : (D)V
/*    */     //   1747: aload #22
/*    */     //   1749: aload #22
/*    */     //   1751: getfield PlayerCursePowerMAX : D
/*    */     //   1754: putfield PlayerCursePower : D
/*    */     //   1757: aload #22
/*    */     //   1759: dconst_0
/*    */     //   1760: putfield PlayerSelectCurseTechnique : D
/*    */     //   1763: aload #8
/*    */     //   1765: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1768: ldc_w 'infinity'
/*    */     //   1771: iconst_0
/*    */     //   1772: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   1775: aload #8
/*    */     //   1777: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1780: ldc_w 'brokenBrain'
/*    */     //   1783: dconst_0
/*    */     //   1784: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1787: aload #22
/*    */     //   1789: iconst_1
/*    */     //   1790: putfield noChangeTechnique : Z
/*    */     //   1793: aload #22
/*    */     //   1795: iconst_0
/*    */     //   1796: putfield SecondTechnique : Z
/*    */     //   1799: aload_1
/*    */     //   1800: dload_2
/*    */     //   1801: dload #4
/*    */     //   1803: dload #6
/*    */     //   1805: aload #8
/*    */     //   1807: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   1810: aload #8
/*    */     //   1812: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1815: aload #8
/*    */     //   1817: astore #23
/*    */     //   1819: aload #23
/*    */     //   1821: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1824: invokevirtual m_5776_ : ()Z
/*    */     //   1827: ifne -> 1921
/*    */     //   1830: aload #23
/*    */     //   1832: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1835: ifnull -> 1921
/*    */     //   1838: aload #23
/*    */     //   1840: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1843: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   1846: new net/minecraft/commands/CommandSourceStack
/*    */     //   1849: dup
/*    */     //   1850: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   1853: aload #23
/*    */     //   1855: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   1858: aload #23
/*    */     //   1860: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   1863: aload #23
/*    */     //   1865: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1868: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   1871: ifeq -> 1885
/*    */     //   1874: aload #23
/*    */     //   1876: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1879: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   1882: goto -> 1886
/*    */     //   1885: aconst_null
/*    */     //   1886: iconst_4
/*    */     //   1887: aload #23
/*    */     //   1889: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1892: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1897: aload #23
/*    */     //   1899: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1902: aload #23
/*    */     //   1904: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1907: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1910: aload #23
/*    */     //   1912: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1915: ldc 'advancement revoke @s only jujutsucraft:update'
/*    */     //   1917: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   1920: pop
/*    */     //   1921: aload #8
/*    */     //   1923: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   1926: ifeq -> 2028
/*    */     //   1929: aload #8
/*    */     //   1931: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   1934: astore #23
/*    */     //   1936: aload #23
/*    */     //   1938: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   1941: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   1944: new net/minecraft/resources/ResourceLocation
/*    */     //   1947: dup
/*    */     //   1948: ldc 'jujutsucraft:update'
/*    */     //   1950: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1953: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   1956: astore #24
/*    */     //   1958: aload #23
/*    */     //   1960: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   1963: aload #24
/*    */     //   1965: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   1968: astore #25
/*    */     //   1970: aload #25
/*    */     //   1972: invokevirtual m_8193_ : ()Z
/*    */     //   1975: ifne -> 2028
/*    */     //   1978: aload #25
/*    */     //   1980: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
/*    */     //   1983: invokeinterface iterator : ()Ljava/util/Iterator;
/*    */     //   1988: astore #26
/*    */     //   1990: aload #26
/*    */     //   1992: invokeinterface hasNext : ()Z
/*    */     //   1997: ifeq -> 2028
/*    */     //   2000: aload #26
/*    */     //   2002: invokeinterface next : ()Ljava/lang/Object;
/*    */     //   2007: checkcast java/lang/String
/*    */     //   2010: astore #27
/*    */     //   2012: aload #23
/*    */     //   2014: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   2017: aload #24
/*    */     //   2019: aload #27
/*    */     //   2021: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
/*    */     //   2024: pop
/*    */     //   2025: goto -> 1990
/*    */     //   2028: aload_1
/*    */     //   2029: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*    */     //   2032: getfield BlastGame : Z
/*    */     //   2035: ifeq -> 2146
/*    */     //   2038: aload #8
/*    */     //   2040: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   2043: ifeq -> 2062
/*    */     //   2046: aload #8
/*    */     //   2048: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   2051: astore #23
/*    */     //   2053: aload #23
/*    */     //   2055: getstatic net/minecraft/world/level/GameType.SPECTATOR : Lnet/minecraft/world/level/GameType;
/*    */     //   2058: invokevirtual m_143403_ : (Lnet/minecraft/world/level/GameType;)Z
/*    */     //   2061: pop
/*    */     //   2062: aload #8
/*    */     //   2064: astore #23
/*    */     //   2066: aload #23
/*    */     //   2068: aload_1
/*    */     //   2069: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*    */     //   2072: getfield BlastGameXCenter : D
/*    */     //   2075: aload_1
/*    */     //   2076: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*    */     //   2079: getfield BlastGameYCenter : D
/*    */     //   2082: aload_1
/*    */     //   2083: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*    */     //   2086: getfield BlastGameZCenter : D
/*    */     //   2089: invokevirtual m_6021_ : (DDD)V
/*    */     //   2092: aload #23
/*    */     //   2094: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   2097: ifeq -> 2146
/*    */     //   2100: aload #23
/*    */     //   2102: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   2105: astore #24
/*    */     //   2107: aload #24
/*    */     //   2109: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
/*    */     //   2112: aload_1
/*    */     //   2113: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*    */     //   2116: getfield BlastGameXCenter : D
/*    */     //   2119: aload_1
/*    */     //   2120: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*    */     //   2123: getfield BlastGameYCenter : D
/*    */     //   2126: aload_1
/*    */     //   2127: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*    */     //   2130: getfield BlastGameZCenter : D
/*    */     //   2133: aload #23
/*    */     //   2135: invokevirtual m_146908_ : ()F
/*    */     //   2138: aload #23
/*    */     //   2140: invokevirtual m_146909_ : ()F
/*    */     //   2143: invokevirtual m_9774_ : (DDDFF)V
/*    */     //   2146: aload #22
/*    */     //   2148: aload #8
/*    */     //   2150: invokevirtual syncPlayerVariables : (Lnet/minecraft/world/entity/Entity;)V
/*    */     //   2153: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #51	-> 0
/*    */     //   #52	-> 5
/*    */     //   #53	-> 6
/*    */     //   #54	-> 10
/*    */     //   #55	-> 13
/*    */     //   #56	-> 16
/*    */     //   #57	-> 19
/*    */     //   #58	-> 22
/*    */     //   #59	-> 25
/*    */     //   #60	-> 28
/*    */     //   #61	-> 31
/*    */     //   #62	-> 39
/*    */     //   #64	-> 57
/*    */     //   #65	-> 64
/*    */     //   #67	-> 71
/*    */     //   #68	-> 75
/*    */     //   #69	-> 94
/*    */     //   #70	-> 145
/*    */     //   #69	-> 173
/*    */     //   #73	-> 177
/*    */     //   #74	-> 192
/*    */     //   #75	-> 214
/*    */     //   #76	-> 226
/*    */     //   #77	-> 234
/*    */     //   #78	-> 268
/*    */     //   #81	-> 284
/*    */     //   #82	-> 294
/*    */     //   #83	-> 309
/*    */     //   #84	-> 312
/*    */     //   #86	-> 315
/*    */     //   #87	-> 319
/*    */     //   #88	-> 338
/*    */     //   #89	-> 389
/*    */     //   #90	-> 417
/*    */     //   #88	-> 430
/*    */     //   #93	-> 434
/*    */     //   #94	-> 447
/*    */     //   #95	-> 450
/*    */     //   #96	-> 475
/*    */     //   #98	-> 479
/*    */     //   #99	-> 495
/*    */     //   #100	-> 527
/*    */     //   #101	-> 558
/*    */     //   #102	-> 565
/*    */     //   #103	-> 573
/*    */     //   #104	-> 598
/*    */     //   #105	-> 601
/*    */     //   #106	-> 612
/*    */     //   #107	-> 618
/*    */     //   #108	-> 630
/*    */     //   #109	-> 666
/*    */     //   #110	-> 695
/*    */     //   #111	-> 710
/*    */     //   #112	-> 735
/*    */     //   #113	-> 767
/*    */     //   #105	-> 770
/*    */     //   #116	-> 776
/*    */     //   #117	-> 796
/*    */     //   #121	-> 817
/*    */     //   #124	-> 820
/*    */     //   #126	-> 823
/*    */     //   #128	-> 829
/*    */     //   #129	-> 847
/*    */     //   #130	-> 893
/*    */     //   #133	-> 904
/*    */     //   #134	-> 912
/*    */     //   #135	-> 918
/*    */     //   #136	-> 924
/*    */     //   #137	-> 953
/*    */     //   #138	-> 965
/*    */     //   #139	-> 994
/*    */     //   #140	-> 1006
/*    */     //   #141	-> 1015
/*    */     //   #142	-> 1021
/*    */     //   #144	-> 1032
/*    */     //   #146	-> 1039
/*    */     //   #147	-> 1054
/*    */     //   #148	-> 1066
/*    */     //   #152	-> 1069
/*    */     //   #153	-> 1079
/*    */     //   #154	-> 1087
/*    */     //   #155	-> 1101
/*    */     //   #156	-> 1111
/*    */     //   #157	-> 1126
/*    */     //   #158	-> 1149
/*    */     //   #159	-> 1161
/*    */     //   #160	-> 1169
/*    */     //   #161	-> 1203
/*    */     //   #164	-> 1219
/*    */     //   #165	-> 1234
/*    */     //   #166	-> 1257
/*    */     //   #167	-> 1269
/*    */     //   #168	-> 1277
/*    */     //   #169	-> 1311
/*    */     //   #171	-> 1327
/*    */     //   #174	-> 1330
/*    */     //   #176	-> 1356
/*    */     //   #177	-> 1366
/*    */     //   #178	-> 1376
/*    */     //   #182	-> 1382
/*    */     //   #183	-> 1392
/*    */     //   #184	-> 1400
/*    */     //   #185	-> 1406
/*    */     //   #186	-> 1412
/*    */     //   #187	-> 1418
/*    */     //   #189	-> 1429
/*    */     //   #190	-> 1457
/*    */     //   #191	-> 1489
/*    */     //   #192	-> 1552
/*    */     //   #194	-> 1603
/*    */     //   #195	-> 1611
/*    */     //   #196	-> 1617
/*    */     //   #197	-> 1643
/*    */     //   #198	-> 1665
/*    */     //   #199	-> 1694
/*    */     //   #200	-> 1706
/*    */     //   #201	-> 1735
/*    */     //   #202	-> 1747
/*    */     //   #203	-> 1757
/*    */     //   #204	-> 1763
/*    */     //   #205	-> 1775
/*    */     //   #206	-> 1787
/*    */     //   #207	-> 1793
/*    */     //   #208	-> 1799
/*    */     //   #209	-> 1810
/*    */     //   #211	-> 1815
/*    */     //   #212	-> 1819
/*    */     //   #213	-> 1838
/*    */     //   #214	-> 1889
/*    */     //   #213	-> 1917
/*    */     //   #217	-> 1921
/*    */     //   #218	-> 1936
/*    */     //   #219	-> 1958
/*    */     //   #220	-> 1970
/*    */     //   #221	-> 1978
/*    */     //   #222	-> 2012
/*    */     //   #226	-> 2028
/*    */     //   #227	-> 2038
/*    */     //   #228	-> 2053
/*    */     //   #230	-> 2062
/*    */     //   #231	-> 2066
/*    */     //   #232	-> 2092
/*    */     //   #233	-> 2107
/*    */     //   #234	-> 2127
/*    */     //   #233	-> 2143
/*    */     //   #237	-> 2146
/*    */     //   #238	-> 2153
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   75	102	23	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   268	13	27	criteria	Ljava/lang/String;
/*    */     //   214	70	24	_adv	Lnet/minecraft/advancements/Advancement;
/*    */     //   226	58	25	_ap	Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   192	92	23	_player	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   319	115	23	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   604	172	29	index0	I
/*    */     //   558	259	28	entityiterator	Lnet/minecraft/world/entity/Entity;
/*    */     //   495	325	25	_center	Lnet/minecraft/world/phys/Vec3;
/*    */     //   527	293	26	_entfound	Ljava/util/List;
/*    */     //   450	373	24	_worldorig	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   447	376	23	_origLevel	Lnet/minecraft/server/level/ServerLevel;
/*    */     //   939	26	23	_livingEntity26	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   980	26	23	_livingEntity27	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1203	13	27	criteria	Ljava/lang/String;
/*    */     //   1149	70	24	_adv	Lnet/minecraft/advancements/Advancement;
/*    */     //   1161	58	25	_ap	Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   1126	93	23	_player	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   1311	13	27	criteria	Ljava/lang/String;
/*    */     //   1257	70	24	_adv	Lnet/minecraft/advancements/Advancement;
/*    */     //   1269	58	25	_ap	Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   1234	93	23	_player	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   1504	37	24	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1472	131	23	_livEnt30	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1632	33	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1680	26	23	_livingEntity33	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1721	26	23	_livingEntity34	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1819	102	23	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   2012	13	27	criteria	Ljava/lang/String;
/*    */     //   1958	70	24	_adv	Lnet/minecraft/advancements/Advancement;
/*    */     //   1970	58	25	_ap	Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   1936	92	23	_player	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   2053	9	23	_player	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   2107	39	24	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   2066	80	23	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   0	2154	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*    */     //   0	2154	1	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	2154	2	x	D
/*    */     //   0	2154	4	y	D
/*    */     //   0	2154	6	z	D
/*    */     //   0	2154	8	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   10	2144	9	STR1	Ljava/lang/String;
/*    */     //   13	2141	10	sukuna_level	D
/*    */     //   16	2138	12	x_pos	D
/*    */     //   19	2135	14	z_pos	D
/*    */     //   22	2132	16	NUM1	D
/*    */     //   25	2129	18	T1	D
/*    */     //   28	2126	20	T2	D
/*    */     //   31	2123	22	pVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   527	293	26	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WhenRespawnProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */