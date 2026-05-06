/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class HealCurseSpiritManipulationProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
/* 29 */     if (event.phase == TickEvent.Phase.END) {
/* 30 */       execute((Event)event, (LevelAccessor)event.player.m_9236_(), event.player.m_20185_(), event.player.m_20186_(), event.player.m_20189_(), (Entity)event.player);
/*    */     }
/*    */   }
/*    */   
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 35 */     execute(null, world, x, y, z, entity);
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
/*    */     //   12: dconst_0
/*    */     //   13: dstore #13
/*    */     //   15: dconst_0
/*    */     //   16: dstore #15
/*    */     //   18: aload #8
/*    */     //   20: invokevirtual m_6084_ : ()Z
/*    */     //   23: ifeq -> 562
/*    */     //   26: aload #8
/*    */     //   28: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   31: aconst_null
/*    */     //   32: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   35: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   38: dup
/*    */     //   39: invokespecial <init> : ()V
/*    */     //   42: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   45: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   48: getfield PlayerCurseTechnique : D
/*    */     //   51: ldc2_w 18.0
/*    */     //   54: dcmpl
/*    */     //   55: ifeq -> 90
/*    */     //   58: aload #8
/*    */     //   60: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   63: aconst_null
/*    */     //   64: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   67: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   70: dup
/*    */     //   71: invokespecial <init> : ()V
/*    */     //   74: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   77: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   80: getfield PlayerCurseTechnique2 : D
/*    */     //   83: ldc2_w 18.0
/*    */     //   86: dcmpl
/*    */     //   87: ifne -> 501
/*    */     //   90: aload #8
/*    */     //   92: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   95: ldc 'cnt_cursed_spirit_manipulation'
/*    */     //   97: aload #8
/*    */     //   99: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   102: ldc 'cnt_cursed_spirit_manipulation'
/*    */     //   104: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   107: dconst_1
/*    */     //   108: dadd
/*    */     //   109: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   112: aload #8
/*    */     //   114: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   117: ldc 'cnt_cursed_spirit_manipulation'
/*    */     //   119: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   122: ldc2_w 100.0
/*    */     //   125: dcmpl
/*    */     //   126: ifle -> 501
/*    */     //   129: aload #8
/*    */     //   131: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   134: ldc 'cnt_cursed_spirit_manipulation'
/*    */     //   136: dconst_0
/*    */     //   137: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   140: aload #8
/*    */     //   142: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   145: ldc 'friend_num'
/*    */     //   147: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   150: dconst_0
/*    */     //   151: dcmpl
/*    */     //   152: ifeq -> 501
/*    */     //   155: dconst_0
/*    */     //   156: dstore #9
/*    */     //   158: dconst_0
/*    */     //   159: dstore #11
/*    */     //   161: aload #8
/*    */     //   163: instanceof net/minecraft/world/entity/player/Player
/*    */     //   166: ifeq -> 195
/*    */     //   169: aload #8
/*    */     //   171: checkcast net/minecraft/world/entity/player/Player
/*    */     //   174: astore #17
/*    */     //   176: aload #17
/*    */     //   178: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
/*    */     //   181: getfield f_35937_ : Z
/*    */     //   184: ifeq -> 195
/*    */     //   187: ldc2_w 9999.0
/*    */     //   190: dstore #15
/*    */     //   192: goto -> 200
/*    */     //   195: ldc2_w 5.0
/*    */     //   198: dstore #15
/*    */     //   200: aload_1
/*    */     //   201: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   204: ifeq -> 501
/*    */     //   207: aload_1
/*    */     //   208: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   211: astore #17
/*    */     //   213: aload_1
/*    */     //   214: astore #18
/*    */     //   216: aload #17
/*    */     //   218: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   221: getstatic net/minecraft/core/registries/Registries.f_256858_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   224: new net/minecraft/resources/ResourceLocation
/*    */     //   227: dup
/*    */     //   228: ldc 'jujutsucraft:cursed_spirit_manipulation_dimension'
/*    */     //   230: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   233: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
/*    */     //   236: invokevirtual m_129880_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/server/level/ServerLevel;
/*    */     //   239: astore_1
/*    */     //   240: aload_1
/*    */     //   241: ifnull -> 498
/*    */     //   244: new net/minecraft/world/phys/Vec3
/*    */     //   247: dup
/*    */     //   248: dconst_0
/*    */     //   249: ldc2_w 128.0
/*    */     //   252: dconst_0
/*    */     //   253: invokespecial <init> : (DDD)V
/*    */     //   256: astore #19
/*    */     //   258: aload_1
/*    */     //   259: ldc net/minecraft/world/entity/Entity
/*    */     //   261: new net/minecraft/world/phys/AABB
/*    */     //   264: dup
/*    */     //   265: aload #19
/*    */     //   267: aload #19
/*    */     //   269: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
/*    */     //   272: ldc2_w 128.0
/*    */     //   275: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
/*    */     //   278: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*    */     //   283: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*    */     //   288: astore #20
/*    */     //   290: aload #20
/*    */     //   292: invokeinterface iterator : ()Ljava/util/Iterator;
/*    */     //   297: astore #21
/*    */     //   299: aload #21
/*    */     //   301: invokeinterface hasNext : ()Z
/*    */     //   306: ifeq -> 498
/*    */     //   309: aload #21
/*    */     //   311: invokeinterface next : ()Ljava/lang/Object;
/*    */     //   316: checkcast net/minecraft/world/entity/Entity
/*    */     //   319: astore #22
/*    */     //   321: aload #22
/*    */     //   323: instanceof net/minecraft/world/entity/player/Player
/*    */     //   326: ifne -> 495
/*    */     //   329: aload #22
/*    */     //   331: invokevirtual m_6084_ : ()Z
/*    */     //   334: ifeq -> 495
/*    */     //   337: aload #8
/*    */     //   339: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   342: ldc 'friend_num'
/*    */     //   344: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   347: aload #22
/*    */     //   349: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   352: ldc 'friend_num_worker'
/*    */     //   354: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   357: dcmpl
/*    */     //   358: ifne -> 495
/*    */     //   361: aload #22
/*    */     //   363: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   366: ifeq -> 384
/*    */     //   369: aload #22
/*    */     //   371: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   374: astore #23
/*    */     //   376: aload #23
/*    */     //   378: invokevirtual m_21223_ : ()F
/*    */     //   381: goto -> 386
/*    */     //   384: ldc -1.0
/*    */     //   386: aload #22
/*    */     //   388: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   391: ifeq -> 409
/*    */     //   394: aload #22
/*    */     //   396: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   399: astore #24
/*    */     //   401: aload #24
/*    */     //   403: invokevirtual m_21233_ : ()F
/*    */     //   406: goto -> 411
/*    */     //   409: ldc -1.0
/*    */     //   411: fcmpg
/*    */     //   412: ifge -> 495
/*    */     //   415: aload #22
/*    */     //   417: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   420: ifeq -> 495
/*    */     //   423: aload #22
/*    */     //   425: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   428: astore #25
/*    */     //   430: aload #25
/*    */     //   432: aload #22
/*    */     //   434: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   437: ifeq -> 455
/*    */     //   440: aload #22
/*    */     //   442: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   445: astore #26
/*    */     //   447: aload #26
/*    */     //   449: invokevirtual m_21223_ : ()F
/*    */     //   452: goto -> 457
/*    */     //   455: ldc -1.0
/*    */     //   457: f2d
/*    */     //   458: dload #15
/*    */     //   460: dadd
/*    */     //   461: aload #22
/*    */     //   463: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   466: ifeq -> 485
/*    */     //   469: aload #22
/*    */     //   471: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   474: astore #27
/*    */     //   476: aload #27
/*    */     //   478: invokevirtual m_21233_ : ()F
/*    */     //   481: f2d
/*    */     //   482: goto -> 488
/*    */     //   485: ldc2_w -1.0
/*    */     //   488: invokestatic min : (DD)D
/*    */     //   491: d2f
/*    */     //   492: invokevirtual m_21153_ : (F)V
/*    */     //   495: goto -> 299
/*    */     //   498: aload #18
/*    */     //   500: astore_1
/*    */     //   501: aload #8
/*    */     //   503: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   506: ldc_w 'UpdateSkills'
/*    */     //   509: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   512: ifeq -> 562
/*    */     //   515: aload #8
/*    */     //   517: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   520: ldc_w 'UpdateSkills'
/*    */     //   523: iconst_0
/*    */     //   524: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   527: iconst_1
/*    */     //   528: istore #17
/*    */     //   530: aload #8
/*    */     //   532: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   535: aconst_null
/*    */     //   536: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   539: iload #17
/*    */     //   541: aload #8
/*    */     //   543: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*    */     //   548: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*    */     //   551: aload_1
/*    */     //   552: dload_2
/*    */     //   553: dload #4
/*    */     //   555: dload #6
/*    */     //   557: aload #8
/*    */     //   559: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   562: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #39	-> 0
/*    */     //   #40	-> 5
/*    */     //   #41	-> 6
/*    */     //   #42	-> 9
/*    */     //   #43	-> 12
/*    */     //   #44	-> 15
/*    */     //   #45	-> 18
/*    */     //   #46	-> 26
/*    */     //   #47	-> 64
/*    */     //   #48	-> 90
/*    */     //   #49	-> 112
/*    */     //   #50	-> 129
/*    */     //   #51	-> 140
/*    */     //   #52	-> 155
/*    */     //   #53	-> 158
/*    */     //   #54	-> 161
/*    */     //   #55	-> 187
/*    */     //   #57	-> 195
/*    */     //   #59	-> 200
/*    */     //   #60	-> 213
/*    */     //   #61	-> 216
/*    */     //   #62	-> 240
/*    */     //   #64	-> 244
/*    */     //   #65	-> 258
/*    */     //   #66	-> 290
/*    */     //   #67	-> 321
/*    */     //   #68	-> 337
/*    */     //   #69	-> 361
/*    */     //   #70	-> 415
/*    */     //   #71	-> 430
/*    */     //   #72	-> 461
/*    */     //   #71	-> 488
/*    */     //   #76	-> 495
/*    */     //   #79	-> 498
/*    */     //   #84	-> 501
/*    */     //   #85	-> 515
/*    */     //   #87	-> 527
/*    */     //   #88	-> 530
/*    */     //   #93	-> 551
/*    */     //   #96	-> 562
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   176	19	17	_plr	Lnet/minecraft/world/entity/player/Player;
/*    */     //   376	8	23	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   401	8	24	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   447	8	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   476	9	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   430	65	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   321	174	22	entityiterator	Lnet/minecraft/world/entity/Entity;
/*    */     //   258	240	19	_center	Lnet/minecraft/world/phys/Vec3;
/*    */     //   290	208	20	_entfound	Ljava/util/List;
/*    */     //   216	285	18	_worldorig	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   213	288	17	_origLevel	Lnet/minecraft/server/level/ServerLevel;
/*    */     //   530	21	17	_setval	Z
/*    */     //   0	563	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*    */     //   0	563	1	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	563	2	x	D
/*    */     //   0	563	4	y	D
/*    */     //   0	563	6	z	D
/*    */     //   0	563	8	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   9	554	9	x_pos	D
/*    */     //   12	551	11	z_pos	D
/*    */     //   15	548	13	y_pos	D
/*    */     //   18	545	15	heal_amount	D
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   290	208	20	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\HealCurseSpiritManipulationProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */